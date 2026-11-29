# ADR-010 — Incremental vertical MVP

- Status: Accepted (scope and delivery direction)
- Date: 2026-11-29
- Decision owner: Founder, authorization to proceed with option B and consolidation
- Related: [ADR-001](ADR-001-product-positioning.md), [ADR-003](ADR-003-integrated-acquisition.md), [ADR-004](ADR-004-ecosystem-independent-model.md), [ADR-007](ADR-007-risk-based-governance.md), [ADR-008](ADR-008-decision-reassessment.md), [ADR-009](ADR-009-optional-ai-assistance.md), [bootstrap PR](https://github.com/Intelligenza-Umana/iu-aegis/pull/1)

## Alternatives
- A: Implement the complete feature set at once.
- B: Deliver an incremental, independently useful manual workflow, then progressively add capabilities.
- C: Build only an isolated research engine without an end-user workflow.

## Decision
Proceed with B. Build the first complete manual workflow without AI or external integrations, using synthetic or explicitly authorized imported dependency and advisory data. Distinguish affected, not affected and unknown assessments, retain evidence, require applicable human authorization, and record a reasoned decision. Begin with a narrow evidence slice, then add decision management, reassessment, external ingestion and optional AI assistance. Initial validation targets Maven and npm under ADR-004.

## Incremental plan
1. Evidence core: manual imports, component inventory, observations, provenance and applicability. An isolated research milestone, not a production security product.
2. Decision core: project-scoped authorization, human review, decision history and a complete manual demonstration.
3. Reassessment: time limits and material evidence changes, historical traceability, invalidation and renewed authorization.
4. Integrations: authorized external API/CI/CD ingestion; no direct scan execution.
5. Optional AI: explanations and suggestions; complete manual path remains available.

The sequence is an approved planning direction, not release numbers or dates. Earlier increments must not represent unimplemented policy controls as effective. If reassessment is not implemented, no production risk exception may be treated as valid or durable; use isolated synthetic decisions only. Production use and release require demonstrated authorization, evidence integrity, expiry/reassessment and other applicable safeguards. No stack, schema, deployment, provider or integration contract is selected.

## Verification and next steps
Validate user need and compare existing platforms before architecture selection. Use the same synthetic evidence/decision scenarios A1–A7, prioritize A1–A5, record actual results and limitations, and design a threat model and explicit business invariants before implementation. Community proposals can challenge technical assumptions. No runtime tests have been executed.
