# ADR-005 — Evidence-based reconciliation of security observations

- Status: Accepted (functional policy direction)
- Date: 2026-11-29
- Decision owner: Founder, explicit confirmation of option C
- Related: [ADR-003](ADR-003-integrated-acquisition.md), [ADR-004](ADR-004-ecosystem-independent-model.md), [sector research](../ARCHITECTURE_RESEARCH.md), [bootstrap PR](https://github.com/Intelligenza-Umana/iu-aegis/pull/1)

## Alternatives
- A: Designate a primary trusted source whose result prevails.
- B: Determine the result by numerical consensus among sources.
- C: Preserve observations and reconcile using provenance, freshness, applicability and evidence quality; route unresolved conflicts to human review.

## Decision
The founder selected C. AEGIS distinguishes imported observations from its own evidence-supported applicability assessment and subsequent security decisions. Preserve the relevant original observations, provenance and conflicting evidence rather than silently overwrite them with a single verdict. Consider whether sources depend on the same underlying advisory or database: repeated observations do not necessarily constitute independent corroboration. Unresolved contradictions require human review. Neither numerical majority nor the mere identity of a source establishes correctness.

Missing, outdated, unsupported or ambiguous evidence must not silently become proof of safety. Absence of a scanner finding is not equivalent to an explicit, substantiated not-affected assessment. Conflicting observations may concern different versions, artifacts, scope, dates or analysis methods; compare their scope before treating them as contradictory.

## Proposed safeguards and open questions
Use deterministic checks for identity, applicability, freshness and provenance where possible. AI may assist interpretation but cannot silently resolve conflicts or approve consequential decisions. Human assessment should record rationale and evidence; a review is not proof of truth. Candidate model terms include SecurityObservation, EvidenceReference, ApplicabilityAssessment and EvidenceConflict, not approved classes or tables. Exact evidence taxonomy, authoritative-source policy, conflict rules, retention/redaction, reassessment triggers and reviewer authority remain open. No arbitrary confidence score or universal source ranking is approved.

## Proposed verification
Test overlapping advisory aliases, multiple scanners sharing a data source, contradictory explicit assessments, stale observations, mismatched component versions, absent findings, missing evidence and a human-reviewed resolution. Verify that contradictory observations remain traceable and that a missing or unresolved result cannot automatically become safe. Record expected and actual outcomes separately. No runtime tests have been executed.
