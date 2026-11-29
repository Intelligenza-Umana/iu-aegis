# Product brief

Status: product positioning, primary audience and integrated acquisition accepted, remaining detail proposed for founder and community review. This is not a requirements baseline.

## Product positioning (accepted)
An independent evidence-centered security decision platform integrating existing tools rather than recreating a general-purpose scanner. The direction is conditional on validating unmet user needs; existing tools already support related workflows. See [ADR-001](decisions/ADR-001-product-positioning.md).

## Problem
Development teams need to distinguish relevant security advisories from irrelevant or ambiguous alerts and record accountable mitigation decisions.

## Audience (accepted)
Small and medium software development teams, including teams without a dedicated security department, are the primary audience. Individual developers and open-source maintainers remain possible users; enterprise-first complexity is outside the initial target. Specific personas, needs and candidate pilot arrangements require validation. See [ADR-002](decisions/ADR-002-primary-audience.md).

## Acquisition boundary (accepted)
Accept authorized SBOMs and scanner results through manual imports and external REST API/CI/CD integrations. Start with manual imports and add automated ingestion incrementally. Scanner execution and scan scheduling are not part of the accepted initial direction. Specific formats, integration contracts and MVP details remain open. See [ADR-003](decisions/ADR-003-integrated-acquisition.md).

## Proposed workflow
Acquire authorized dependency inventory and advisory data → normalize identifiers and versions → deterministic applicability checks → optionally explain findings with AI → human triage and decision → record mitigation or justified deferral → reassess when evidence changes.

The approved direction is deterministic software for enforceable rules, AI assistance where useful, and explicit human judgment after AI analysis before consequential decisions. Human approval is not proof of truth or safety. No automatic approval if review is unavailable.

## First vertical slice (proposal)
One synthetic dependency inventory and a small set of synthetic or public advisories; match affected versions, distinguish non-applicable and unknown cases, present evidence and require a human decision before recording a mitigation plan.

## Example scenarios (proposed)
- A known affected version produces a traceable candidate finding.
- A non-affected version does not become an active finding.
- Missing or ambiguous version data produces an unknown result rather than a false safe verdict.
- AI recommends mitigation: a reviewer accepts, corrects or rejects it; no automatic patch or scan is performed.

## Initial non-goals (proposed)
No active scanning of third-party systems, exploitation, automatic patching, guaranteed vulnerability coverage, or production integrations in the first experiment.

## Questions for the founder
- Which ecosystem and inventory format should the prototype support first?
- Which advisory sources and version-range rules are authoritative?
- How are applicability, severity, exposure and business risk distinguished?
- Who approves mitigation or risk acceptance, and when must a decision expire?
- Which dependency metadata can be stored, and how is sensitive inventory protected?

Validate user need and existing alternatives before expanding scope. Record answers as decisions; do not treat these examples as approved contracts.
