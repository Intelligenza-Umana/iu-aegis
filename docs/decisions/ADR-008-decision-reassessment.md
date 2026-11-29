# ADR-008 — Time- and event-driven decision reassessment

- Status: Accepted (functional policy direction)
- Date: 2026-11-29
- Decision owner: Founder, explicit confirmation of option C
- Related: [ADR-005](ADR-005-evidence-reconciliation.md), [ADR-006](ADR-006-contextual-risk-assessment.md), [ADR-007](ADR-007-risk-based-governance.md), [bootstrap PR](https://github.com/Intelligenza-Umana/iu-aegis/pull/1)

## Alternatives
- A: Decisions remain effective until manually changed.
- B: Time-limited exceptions and periodic reassessment.
- C: Reassessment triggered both by time and material changes to evidence or context.

## Decision
The founder selected C. Security decisions must be reassessed when their applicable time limits expire or when material evidence, inventory, exposure or policy changes affect their basis. Preserve previous decisions and their rationale in the historical record. A reassessment trigger is not itself a new authorization, a confirmed remediation or evidence that a component is safe.

Automated detection of reassessment needs is permitted; renewed consequential decisions remain subject to ADR-007 authorization and independent review requirements. An expired exception cannot continue to authorize suppression merely because no reviewer is available. When material changes call decision validity into question, expose that condition and require appropriate reassessment instead of silently carrying forward stale approval.

## Proposed safeguards and open questions
Candidate triggers include changes in resolved component version, relevant advisory or exploitation evidence, deployment exposure, applicable security policy and exception expiry. Consider scoped decision validity, versioned evidence and policy references, explicit expiry, notifications and idempotent reassessment. Not every imported observation necessarily changes a decision's basis. Define materiality, exact invalidation and reopening rules, grace-period policy if any, expiry requirements for different decision categories, scheduling, treatment of late or duplicate events, atomicity and concurrent review before implementation. No event broker, event-sourcing architecture, workflow engine or database is selected.

Distinguish acceptance of residual risk, mitigation planned, mitigation performed and remediation verified. A new component version or absent scanner finding alone is not proof of remediation.

## Proposed verification
Test elapsed expiry, relevant and irrelevant evidence updates, changed component and policy revisions, duplicate and out-of-order notifications, missing reviewers, stale approvals and concurrent renewal or reassessment. Verify historical traceability, effective authorization checks at expiry, no implicit renewal and no automatic assertion of remediation. Record actual outcomes separately from expected scenarios. No runtime tests exist.
