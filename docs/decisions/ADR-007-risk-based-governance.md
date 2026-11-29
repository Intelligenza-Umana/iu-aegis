# ADR-007 — Risk-based governance and independent authorization

- Status: Accepted (functional policy direction)
- Date: 2026-11-29
- Decision owner: Founder, explicit confirmation of option C
- Related: [ADR-002](ADR-002-primary-audience.md), [ADR-005](ADR-005-evidence-reconciliation.md), [ADR-006](ADR-006-contextual-risk-assessment.md), [bootstrap PR](https://github.com/Intelligenza-Umana/iu-aegis/pull/1)

## Alternatives
- A: One authorized administrator may make every security decision.
- B: Strict separation of duties with distinct people for every decision.
- C: Risk-based governance: authorization and independent review depend on the nature and consequences of the decision.

## Decision
The founder selected C. AEGIS must enforce authorization and review requirements proportionate to decision risk and consequences. Routine analysis and mitigation proposals need not always involve multiple people. Consequential decisions require independent human review when the applicable policy requires it; an administrator, AI agent or alternate account belonging to the same person cannot substitute for that independent reviewer. When required review is unavailable, the decision remains pending rather than being automatically approved. Individual use remains possible within the applicable policy; it does not create an exemption from independent review requirements.

## Proposed role and policy examples
Developer, Project Maintainer, Security Reviewer and Administrator are candidate roles, not an accepted permission matrix. Acceptance of significant residual risk and suppression of critical findings are candidate cases for mandatory independent review. Renewal of security exceptions should be subject to policy. Independent review applies to the actual decision and evidence, not merely a different account or role label. Administrators may manage configuration and permissions but must not implicitly bypass decision rules. Changing a policy or assignment to evade a required review must be considered in the threat model.

## Open questions
Define project and organization scopes, role permissions, policy ownership and change authorization, risk thresholds, independent identity assurance, escalation and revocation, conflict of interest and audit requirements. Exact approval levels and thresholds, exception expiry and reassessment conditions, single-user limitations and implementation mechanisms remain open. No ability to override any specific risk decision or suppress any finding has been approved.

## Proposed verification
Test routine proposals, unauthorized decisions, required independent approval, missing reviewers, same-person alternate accounts, administrator bypass, cross-project access, stale approval and attempted policy or role manipulation. Verify that pending or denied decisions do not acquire an effective approval or suppression. Test that AI recommendations cannot grant permission or approve exceptions. No runtime tests exist.
