# Domain and architecture exploration

Status: open, no implementation contract. See [sector and architecture research](ARCHITECTURE_RESEARCH.md) for existing solutions, product alternatives and proposed comparison scenarios; no architecture selected.

The accepted product direction is an independent security decision layer integrating established detection tools ([ADR-001](decisions/ADR-001-product-positioning.md)); concrete boundaries, adapters and deployment architecture remain open.

The integrated acquisition boundary is accepted ([ADR-003](decisions/ADR-003-integrated-acquisition.md)): manual inputs first, followed by external API and CI/CD integrations, without direct scanner execution or scheduling. Design authorization, input validation, provenance, deduplication and failure handling; exact contracts remain open.

An ecosystem-independent core with incremental ecosystem-specific validation is accepted ([ADR-004](decisions/ADR-004-ecosystem-independent-model.md)). Start by validating Maven and npm; separate inventory parsing from demonstrated applicability support. Evaluate standard SBOM and component identifiers, resolved versions, provenance and ecosystem-aware matching; do not assume common version semantics. Exact schemas and adapters remain open.

Evidence-based reconciliation is accepted ([ADR-005](decisions/ADR-005-evidence-reconciliation.md)): preserve distinct observations and provenance, assess their scope and applicability, identify shared upstream evidence and route unresolved conflicts to human review. Separate observations, assessments and decisions; exact entities and rules remain open.

Contextual risk assessment is accepted ([ADR-006](decisions/ADR-006-contextual-risk-assessment.md)): separate technical severity, applicability, context and risk decisions. Preserve dimension-level unknowns and evidence; consider versioned deterministic prioritization rules and reasoned human assessments. Exact dimensions, rules and authorization remain open.

Risk-based governance is accepted ([ADR-007](decisions/ADR-007-risk-based-governance.md)): enforce scoped authorization and policy-dependent independent human review, with no administrator or AI bypass. Consider identity assurance, policy change controls and pending decisions when required reviewers are missing. Exact role matrix and policy mechanisms remain open.

Time- and event-driven reassessment is accepted ([ADR-008](decisions/ADR-008-decision-reassessment.md)): preserve decision history, evaluate expiry and material changes, and distinguish reassessment from renewed authorization or verified remediation. Consider versioned evidence and policy references, idempotency and concurrent renewal checks; exact lifecycle states, scheduling and technical mechanisms remain open.

Optional, replaceable AI assistance is accepted ([ADR-009](decisions/ADR-009-optional-ai-assistance.md)). Preserve a complete manual workflow and deterministic enforcement; isolate any provider integration, treat outputs as untrusted proposals, and design data minimization and authorized outbound access. Provider and adapter contracts remain open.

The incremental MVP direction is accepted ([ADR-010](decisions/ADR-010-incremental-vertical-mvp.md)): evidence, decisions, reassessment, external ingestion and optional AI. First establish a complete isolated manual workflow; unfinished decision validity controls cannot authorize real risk exceptions. Domain model and technology selection remain open pending comparative evidence.

Candidate domain vocabulary: ProjectInventory, Dependency, Advisory, ApplicabilityFinding, Evidence, AnalysisRun, ReviewDecision, MitigationPlan. These are discussion terms, not approved entities, tables or classes.

Explore the relationships, ownership, identifiers, provenance, lifecycle transitions, authorization boundaries and business invariants before defining database tables. Separate proposed, approved and rejected states; design explicit error and correction paths. Consider a modular monolith versus alternatives; compare maintainability, operational cost, transactions and failure isolation. Candidate stack from brainstorming: Java/Spring Boot, PostgreSQL, Angular, REST/OpenAPI and Docker; none selected yet. AI integration must remain optional and replaceable if implemented.

Risks: Sensitive inventory exposure; incorrect package/version matching; stale or conflicting advisories; false reassurance; prompt injection; unauthorized scans or changes. Use synthetic fixtures and authorized assets only.

Before implementation, document API inputs/errors, idempotency, concurrency, persistence migrations and rollback, accessibility, threat model, privacy and retention. Use [decision template](decisions/TEMPLATE.md) to record trade-offs and approval.
