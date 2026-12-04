import java.time.Instant;
import java.util.List;

final class EvidenceCoreTest {
    private static final Instant NOW = Instant.parse("2026-01-15T12:00:00Z");
    private static final Instant CUTOFF = NOW.minusSeconds(86400);
    private static final EvidenceCore.Scope SCOPE = new EvidenceCore.Scope("p", "s1", "c", "SYN-1", "r1");
    private static EvidenceCore.Observation observation(String id, String lineage, EvidenceCore.Claim claim) {
        return new EvidenceCore.Observation(id, SCOPE, lineage, claim, NOW);
    }
    private static EvidenceCore.Assessment assess(boolean supported, EvidenceCore.Observation... observations) {
        return EvidenceCore.assess(SCOPE, supported, CUTOFF, NOW, List.of(observations));
    }
    private static void check(boolean condition, String name) {
        if (!condition) throw new AssertionError(name);
        System.out.println("PASS " + name);
    }
    public static void main(String[] args) {
        var a = observation("a", "upstream-1", EvidenceCore.Claim.AFFECTED);
        var b = observation("b", "upstream-1", EvidenceCore.Claim.AFFECTED);
        var c = observation("c", "upstream-2", EvidenceCore.Claim.NOT_AFFECTED);
        check(assess(true).status() == EvidenceCore.Status.UNKNOWN, "no evidence remains unknown");
        check(assess(false, a).status() == EvidenceCore.Status.UNKNOWN, "unsupported or unresolved remains unknown");
        check(assess(true, a).status() == EvidenceCore.Status.REPORTED_AFFECTED, "affected claim is reported only");
        check(assess(true, c).status() == EvidenceCore.Status.REPORTED_NOT_AFFECTED, "negative claim is scoped only");
        var shared = assess(true, a, b);
        check(shared.evidence().size() == 2 && shared.currentLineages().size() == 1, "shared lineage retained once");
        check(assess(true, a, b, c).status() == EvidenceCore.Status.REVIEW_REQUIRED, "conflict is not majority vote");
        check(assess(true, a, a).evidence().size() == 1, "exact duplicate is idempotent");
        boolean rejected = false;
        try { assess(true, a, observation("a", "upstream-2", EvidenceCore.Claim.NOT_AFFECTED)); }
        catch (IllegalArgumentException ex) { rejected = true; }
        check(rejected, "conflicting observation ID rejected");
        var stale = new EvidenceCore.Observation("old", SCOPE, "upstream-1", EvidenceCore.Claim.AFFECTED, CUTOFF.minusSeconds(1));
        check(assess(true, stale).status() == EvidenceCore.Status.REVIEW_REQUIRED, "stale evidence needs review");
        var future = new EvidenceCore.Observation("future", SCOPE, "upstream-1", EvidenceCore.Claim.AFFECTED, NOW.plusSeconds(1));
        check(assess(true, future).status() == EvidenceCore.Status.REVIEW_REQUIRED, "future evidence needs review");
        var other = new EvidenceCore.Observation("other", new EvidenceCore.Scope("p", "s2", "c", "SYN-1", "r1"), "upstream-1", EvidenceCore.Claim.AFFECTED, NOW);
        check(assess(true, other).status() == EvidenceCore.Status.UNKNOWN, "different snapshot not reused");
        check(assess(true, a, stale).status() == EvidenceCore.Status.REVIEW_REQUIRED, "stale evidence not silently discarded");
    }
}
