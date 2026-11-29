import java.time.Instant;
import java.util.*;

// Disposable synthetic research spike. Not a vulnerability matcher.
final class EvidenceCore {
    enum Claim { AFFECTED, NOT_AFFECTED }
    enum Status { UNKNOWN, REPORTED_AFFECTED, REPORTED_NOT_AFFECTED, REVIEW_REQUIRED }
    record Scope(String project, String snapshot, String component, String advisory, String revision) {
        Scope {
            for (String value : List.of(project, snapshot, component, advisory, revision)) {
                if (value.isBlank()) throw new IllegalArgumentException("Blank scope field");
            }
        }
    }
    record Observation(String id, Scope scope, String lineage, Claim claim, Instant observedAt) {
        Observation {
            if (id.isBlank() || lineage.isBlank()) throw new IllegalArgumentException("Blank evidence field");
            Objects.requireNonNull(scope);
            Objects.requireNonNull(claim);
            Objects.requireNonNull(observedAt);
        }
    }
    record Assessment(Status status, List<Observation> evidence, Set<String> currentLineages) {
        Assessment {
            evidence = List.copyOf(evidence);
            currentLineages = Set.copyOf(currentLineages);
        }
    }

    static Assessment assess(Scope scope, boolean supportedResolvedComponent,
                             Instant cutoff, Instant asOf, List<Observation> input) {
        Objects.requireNonNull(scope);
        if (cutoff.isAfter(asOf)) throw new IllegalArgumentException("Invalid time window");
        Map<String, Observation> byId = new LinkedHashMap<>();
        for (Observation o : input) {
            Observation previous = byId.putIfAbsent(o.id(), o);
            if (previous != null && !previous.equals(o)) {
                throw new IllegalArgumentException("Conflicting observation ID: " + o.id());
            }
        }
        List<Observation> evidence = byId.values().stream().filter(o -> o.scope().equals(scope)).toList();
        EnumSet<Claim> claims = EnumSet.noneOf(Claim.class);
        Set<String> lineages = new HashSet<>();
        boolean unusable = false;
        for (Observation o : evidence) {
            if (o.observedAt().isBefore(cutoff) || o.observedAt().isAfter(asOf)) {
                unusable = true;
                continue;
            }
            claims.add(o.claim());
            lineages.add(o.lineage());
        }
        Status status;
        if (!supportedResolvedComponent || evidence.isEmpty()) status = Status.UNKNOWN;
        else if (unusable || claims.size() != 1) status = Status.REVIEW_REQUIRED;
        else if (claims.contains(Claim.AFFECTED)) status = Status.REPORTED_AFFECTED;
        else status = Status.REPORTED_NOT_AFFECTED;
        return new Assessment(status, evidence, lineages);
    }
}
