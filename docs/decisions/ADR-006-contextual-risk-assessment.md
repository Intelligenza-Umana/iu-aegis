# ADR-006 — Contextual risk assessment

- Status: Accepted (functional policy direction)
- Date: 2026-11-29
- Decision owner: Founder, explicit confirmation of option C
- Related: [ADR-005](ADR-005-evidence-reconciliation.md), [sector research](../ARCHITECTURE_RESEARCH.md), [bootstrap PR](https://github.com/Intelligenza-Umana/iu-aegis/pull/1)

## Alternatives
- A: Prioritize primarily by technical vulnerability severity.
- B: Calculate an aggregate automated risk score using weighted factors.
- C: Keep risk dimensions distinct, apply explainable deterministic prioritization rules and allow reasoned human assessment.

## Decision
The founder selected C. AEGIS must distinguish technical severity, applicability, exposure, reachability, exploitation evidence or likelihood, organizational impact and mitigation context, rather than equate any single indicator with actual organizational risk. These dimensions are illustrative; their exact definitions and required evidence remain open. Deterministic prioritization is permitted if its rules, inputs and limitations are inspectable. An authorized human can assess the context and record a reasoned decision within applicable policy; AI suggestions cannot replace authorization or suppress evidence.

Preserve uncertainty and provenance for each dimension. Missing evidence, including missing reachability information, must not automatically lower risk or establish non-applicability. A severity score such as CVSS, an exploitation probability such as EPSS, and known exploitation evidence are distinct signals with different meanings. Do not combine them into an unsupported probability of compromise. Risk acceptance does not change the underlying vulnerability evidence or constitute remediation.

## Proposed safeguards and open questions
Consider versioned policies, traceable priority explanations, source timestamps, explicit unknown values, review rationale and reassessment when material context changes. Determine the actual dimensions, priority categories, rules, overrides, escalation conditions, reviewer authority and evidence thresholds before implementation. No numerical weights, universal scoring formula, risk thresholds or exact authorization matrix are approved.

## Proposed verification
Use synthetic cases sharing a technical severity but differing in exposure, reachability, impact and mitigation evidence. Test unknown context, stale or conflicting evidence, changed policy, attempted unauthorized override and changes to risk context. Verify that prioritization is reproducible with the same inputs and policy and does not erase uncertainty or original evidence. No risk model has been calibrated and no runtime tests have been executed.
