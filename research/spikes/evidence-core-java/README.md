# Evidence Core — disposable Java research spike

Status: proposed experiment; not application architecture, production code, a scanner, or an approved product contract. Related to #7 (partial evidence-model exploration), #2 and the independent synthetic fixture proposal #11. No dependency on that unmerged PR. ADR-010 gates remain in force.

## Candidate domain

```text
Scope (project + snapshot + component + advisory + revision)
  1 <-- N Observation (immutable scoped claim + provenance + time)
  1 <-- N Assessment (derived state + retained observations)
```

A future InventorySnapshot would own resolved component identity and support status; advisory normalization would bind aliases and revisions before assessment. This spike accepts those values as pre-normalized synthetic inputs. An observation is a claim, not verified applicability. A lineage label is not proof of independence. An assessment is a derived view, not a risk decision, mitigation, verified remediation or safety verdict. A future decision aggregate would bind approved evidence and policy versions and require scoped authorization, independent review where necessary, and reassessment; those rules are outside this spike.

## Proposed invariants exercised

- No evidence or unsupported/unresolved component: UNKNOWN.
- Single kind of current reported claim: REPORTED_AFFECTED or REPORTED_NOT_AFFECTED; neither is independent verification.
- Conflicting, stale or future-dated scoped evidence: REVIEW_REQUIRED (unless support is unknown).
- Preserve distinct observations, count unique declared lineages without using votes.
- Exact duplicate IDs with identical content are idempotent within a batch; conflicting duplicate IDs fail before any result is returned.
- Evidence from another scope is not reused.

## Reproduce

From this directory, with Java 21 installed:

```sh
javac --release 21 -d out EvidenceCore.java EvidenceCoreTest.java
java -cp out EvidenceCoreTest
```

The dependency-free test harness throws on failure. Observed locally with OpenJDK 21.0.12.1: compilation succeeded and all twelve checks printed PASS. No Maven/JUnit available in the execution environment; no external services or real packages used. These are isolated synthetic checks, not the complete A1–A7 comparison suite.

## Limits and open decisions

No parser, actual package/version matching, alias normalization, persistent deduplication, source authentication, revision reassessment, identity/authorization, or policy approval. Scope and support flag are trusted synthetic inputs; accepting arbitrary external values would be unsafe. Freshness cutoff is supplied to the function, not an accepted production policy; previous revisions must be reconciled separately. Cross-project filtering is not an authorization boundary. The assessment only returns evidence matching the exact scope. The model has no stateful aggregate lifecycle yet.

Compare extending existing platforms versus an independent core before selecting architecture; if independent, compare immutable append-only evidence and derived assessments in relational storage versus event sourcing, especially transaction consistency, query complexity and operational burden. This spike establishes neither choice. Full #7 decision RFC, #8 threat model, #3–#6 interoperability/comparisons and #9 user validation remain open. No product implementation or deployment is authorized by this experiment. AI-assisted draft and implementation; independent review welcome.
