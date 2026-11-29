# Handoff — 2026-11-29

Owner requested a documentation-first bootstrap. Initial main contained README and Apache-2.0 LICENSE; no application code. This proposed bootstrap defines product intent, candidate scenarios, design questions, contribution and review process. At initial bootstrap no stack, schema, public deployment or detailed business rules had been approved; later entries record accepted functional directions. No runtime tests apply. Earlier entries record historical status; consult the latest entry and actual Git state. Do not describe this as a released product.

## Initial sector research — 2026-11-29
Compared Dependency-Track, DefectDojo, OSV-Scanner, Grype and GUAC using public documentation. Added ARCHITECTURE_RESEARCH.md with standards, three product/architecture alternatives and proposed A1–A7 evaluation scenarios. Existing audit, triage and risk acceptance capabilities overlap substantially with AEGIS; evidence-centered decision layer is a hypothesis, not a confirmed gap. No product option, stack, role policy or architecture approved. No tools installed or tests run, no issues created. PR #1 remains open. Next: founder reviews product positioning, then targeted comparative trials.

## Product decision 001
Founder selected C: independent security decision platform integrating existing tools, conditional on validating unmet user needs. Recorded ADR-001 and aligned README, product brief, design and decision index. Audience, scope, integrations, authorization policy and architecture remain open. No runtime tests apply. PR #1 remains open. Next: identify the initial target user and concrete problem to validate.

## Product decision 002
Founder selected B: small and medium development teams as the primary audience, without excluding individual use. Recorded ADR-002 and aligned README, product brief and decision index. Specific needs, personas, tenancy, authorization and MVP remain open. IU is a candidate pilot, not authorized for live scanning or deployment. No demand validation or runtime tests performed. PR #1 remains open. Next: define the initial input/integration boundary.

## Product decision 003
Founder selected B: integrated platform, manual imports first and progressively external REST API and CI/CD ingestion. Direct scanner execution and scan scheduling are outside the initial direction. Recorded ADR-003 and aligned product brief, design, decision index and verification. Specific formats, ecosystems, connectors, authentication and MVP details remain open. No live integrations or tests executed. PR #1 remains open. Next: choose the first supported input format and ecosystem.

## Product decision 004
Founder selected C: ecosystem-independent domain and standard inventory interchange with incremental adapters, initial validation limited to Maven and npm. Recorded ADR-004 and aligned product brief, design, decision index and verification. Exact formats, versions, package identity rules, matching libraries and adapters remain open. No runtime or compatibility tests executed. PR #1 remains open. Next: define the authority and reconciliation of vulnerability observations.

## Product decision 005
Founder selected C: evidence-based reconciliation preserving observations and provenance, accounting for shared upstream sources and requiring human review of unresolved conflicts. Recorded ADR-005 and aligned product brief, design, decision index and verification. Exact source authority, evidence taxonomy, conflict resolution and review rules remain open. No runtime tests executed. PR #1 remains open. Next: define the separation between applicability, exposure, severity and organizational risk.

## Product decision 006
Founder selected C: contextual risk assessment, distinct risk dimensions, explainable deterministic prioritization and reasoned authorized human assessment. Recorded ADR-006 and aligned product brief, design, decision index and verification. Exact dimensions, thresholds, policies and override authority remain open. No scoring model calibrated or runtime tests executed. PR #1 remains open. Next: define risk-decision authority and independence proportionate to team size and consequence.

## Product decision 007
Founder selected C: risk-based governance with policy-dependent independent human review, no administrator or AI bypass, and pending decisions when required review is unavailable. Recorded ADR-007 and aligned product brief, design, decision index and verification. Candidate roles and review examples are not a finalized permission matrix. Exact risk thresholds, policy ownership, identity assurance and exception lifecycle remain open. No runtime tests executed. PR #1 remains open. Next: define the lifecycle and reassessment of risk acceptance and mitigation decisions.

## Product decision 008
Founder selected C: time- and event-driven reassessment, retaining decision history and requiring applicable human authorization for renewal. Recorded ADR-008 and aligned product brief, design, decision index and verification. Materiality, lifecycle states, expiry rules, invalidation and scheduling remain open. No event infrastructure selected or runtime tests executed. PR #1 remains open. Next: define the optional AI boundary and the smallest independently useful vertical slice.

## Product decision 009
Founder selected C: optional, replaceable AI assistance with complete independent deterministic/manual workflow, no autonomous scans, patches or approvals, and explicitly authorized sensitive-data disclosure only. Recorded ADR-009 and aligned product brief, design, decision index and verification. No provider, local model support, data policy details or integration selected. No runtime tests executed. PR #1 remains open. Next: define the smallest independently useful vertical slice and defer implementation choices until comparative validation.

## Product decision 010
Founder authorized proceeding with incremental MVP option B and consolidation/research. Recorded ADR-010 and aligned product brief, design, roadmap, decision index and verification. Evidence core, isolated manual decision workflow, reassessment, integrations and optional AI are sequential planning increments, not releases. No production exceptions until required safeguards are verified. No architecture, stack or runtime tests. Next: consolidate documentation and publish scoped community research issues; validate comparative evidence before implementation.

## Bootstrap consolidation check
Founder authorized consolidation and community research. Before this entry, PR #1 patch checked: documentation-only changes in 28 paths, 78 added relative Markdown link targets resolved, license blob identical to main. No submitted independent review or reported commit statuses at the checked head; external research links not exhaustively audited. No application or runtime suite. No release, live scanning or architecture approval. Next: consolidate through the PR and open research tasks.

## Research backlog established
PR #1 merged via squash into main at fda71fdedfae0e5f9d6b2d157394f1a2135ef82a. Issues #2–#9 created after checking the repository-wide backlog; #2 and #3 are good first issues. No assignments, experiments or architecture approval. Earlier entries retain historical status. Next: shared synthetic fixtures and pinned comparisons A1–A5, user-need validation and domain/threat model proposals. No runtime tests apply.

## Evidence-core research baseline (proposed)

Prepared fictional Maven/npm inventories, advisory observations, and a separate A1–A3 oracle; checked unique IDs and references. Added a readiness proposal mapping the first M3a slice to existing M1/M2 issues. No scanner, matching implementation, application, user validation, architecture selection or real security assessment performed. Next: review fixtures and run pinned comparisons; validate needs and domain/threat model before authorizing product implementation.
