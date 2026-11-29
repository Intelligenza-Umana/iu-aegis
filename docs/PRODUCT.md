# Product brief

Status: ten product-direction decisions accepted; detailed requirements and technical design remain open. See the [decision index](decisions/README.md).

## Product positioning (accepted)
An independent evidence-centered security decision platform integrating existing tools rather than recreating a general-purpose scanner. The direction is conditional on validating unmet user needs; existing tools already support related workflows. See [ADR-001](decisions/ADR-001-product-positioning.md).

## Problem
Development teams need to distinguish relevant security advisories from irrelevant or ambiguous alerts and record accountable mitigation decisions.

## Audience (accepted)
Small and medium software development teams, including teams without a dedicated security department, are the primary audience. Individual developers and open-source maintainers remain possible users; enterprise-first complexity is outside the initial target. Specific personas, needs and candidate pilot arrangements require validation. See [ADR-002](decisions/ADR-002-primary-audience.md).

## Acquisition boundary (accepted)
Accept authorized SBOMs and scanner results through manual imports and external REST API/CI/CD integrations. Start with manual imports and add automated ingestion incrementally. Scanner execution and scan scheduling are not part of the accepted initial direction. Specific formats, integration contracts and MVP details remain open. See [ADR-003](decisions/ADR-003-integrated-acquisition.md).

## Ecosystem scope (accepted)
Use an ecosystem-independent core model and standard inventory interchange such as CycloneDX SBOM, with incremental ecosystem-specific adapters. Initial validation is limited to Maven and npm. Unsupported ecosystems or ambiguous versions must not imply safety; format versions, matching contracts and exact adapter implementations remain open. See [ADR-004](decisions/ADR-004-ecosystem-independent-model.md).

## Evidence reconciliation (accepted)
Preserve security observations, their provenance, freshness and scope; evaluate applicability and evidence quality before reconciling them. Distinguish shared upstream sources from independent corroboration. Unresolved conflicts require human review. Missing, stale or unsupported evidence and absent scanner findings must not imply safety. See [ADR-005](decisions/ADR-005-evidence-reconciliation.md).

## Contextual risk assessment (accepted)
Keep technical severity, applicability and organizational risk distinct. Consider exposure, reachability, exploitation evidence, impact and mitigation as candidate contextual dimensions. Use explainable deterministic prioritization and authorized human assessment, retaining uncertainty and provenance. No aggregate risk formula or thresholds are approved. See [ADR-006](decisions/ADR-006-contextual-risk-assessment.md).

## Risk-based governance (accepted)
Authorization and independent review requirements depend on the nature and consequences of each decision. Routine analysis and proposals can be individual when policy permits; consequential decisions requiring independent review cannot be self-approved or bypassed by administrators or AI. Missing required reviewers leave decisions pending. Exact roles, thresholds and policy change controls remain open. See [ADR-007](decisions/ADR-007-risk-based-governance.md).

## Decision reassessment (accepted)
Reassess security decisions at applicable expiry and when material evidence, inventory, exposure or policy changes alter their basis. Preserve previous decisions and their rationale. Expired exceptions cannot silently remain effective; renewed consequential decisions require applicable human authorization. Exact triggers, materiality, expiry rules and invalidation mechanics remain open. See [ADR-008](decisions/ADR-008-decision-reassessment.md).

## Optional AI assistance (accepted)
The full security decision workflow must work without AI or an AI subscription. Optional replaceable AI may explain findings and propose mitigation or further verification; deterministic rules and authorized human decisions remain authoritative. No autonomous scanning, patching or decision approval. External disclosure of sensitive data requires explicit authorization and applicable policy. Local models are a future possibility. See [ADR-009](decisions/ADR-009-optional-ai-assistance.md).

## Proposed workflow
Acquire authorized dependency inventory and advisory data → normalize identifiers and versions → deterministic applicability checks → optionally explain findings with AI → human triage and decision → record mitigation or justified deferral → reassess when evidence changes.

The approved direction is deterministic software for enforceable rules, AI assistance where useful, and explicit human judgment after AI analysis before consequential decisions. Human approval is not proof of truth or safety. No automatic approval if review is unavailable.

## Incremental MVP (accepted)
Start with a narrow manual evidence core, then a complete manual decision workflow, time/event reassessment, external integrations and optional AI. Use synthetic or explicitly authorized inputs and validate Maven/npm first. Evidence-only increments and incomplete exception controls are not production security products. No release dates or version numbers are committed. See [ADR-010](decisions/ADR-010-incremental-vertical-mvp.md).

## Example scenarios (proposed)
- A known affected version produces a traceable candidate finding.
- A non-affected version does not become an active finding.
- Missing or ambiguous version data produces an unknown result rather than a false safe verdict.
- AI recommends mitigation: a reviewer accepts, corrects or rejects it; no automatic patch or scan is performed.

## Initial non-goals (proposed)
No active scanning of third-party systems, exploitation, automatic patching, guaranteed vulnerability coverage, or production integrations in the first experiment.

## Questions for the founder
- Which SBOM format versions, identity rules and adapter contracts should the Maven/npm validation use?
- Which advisory-source policies, version-range rules, evidence quality criteria and reconciliation rules should be adopted?
- Which contextual dimensions, evidence thresholds and prioritization rules should be adopted?
- Which decision categories, authorization scopes and independent review thresholds should policy enforce, and which concrete expiry and invalidation rules should apply?
- Which dependency metadata can be stored, and how is sensitive inventory protected?

Validate user need and existing alternatives before expanding scope. Record answers as decisions; do not treat these examples as approved contracts.
