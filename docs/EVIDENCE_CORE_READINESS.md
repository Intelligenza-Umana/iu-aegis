# First evidence-core increment — readiness proposal

Status: proposed M1/M2 working plan, not an accepted implementation contract. Follows ADR-010 and the existing research backlog; does not supersede #2–#9.

## First demonstrable outcome (M3a candidate)

From a disposable local workspace, import synthetic inventory and advisory observations, preserve the original source/revision, report advisory-scoped applicability or unknown, and surface conflicts for manual review. Repeat an identical import without duplicating logical observations or losing provenance. No risk acceptance, authentication integration, scanner execution, live feed, public deployment or AI provider is in this increment.

## Gates before product implementation

| Gate | Evidence to review | Existing issue |
|---|---|---|
| Shared inputs and oracle | Synthetic A1–A3 fixtures and limitations | #2 |
| Interchange contract | Pinned CycloneDX/OSV mappings and Maven/npm version semantics | #3 |
| Alternatives and user need | Pinned Dependency-Track/DefectDojo comparisons; actual unmet need or explicit decision to narrow/integrate | #4, #5, #9 |
| Integration feasibility | Imported observation mappings, failure and source provenance | #6 |
| Domain and security boundaries | IDs, immutable observations, snapshot-specific assessments, explicit unknowns, trust boundaries, bounded import and negative tests | #7, #8 |

The shared inputs can be used immediately for research and isolated disposable technical spikes. Such spikes are not product architecture or production code and should record their commands/results, dependencies and limitations. Do not close gates based on documentation alone if an actual tool or user test is required.

## Candidate design decisions to review

Consider a small standalone domain core with ports for import and persistence versus an extension of an existing platform. If the independent direction remains justified, compare a modular monolith with Java/Spring Boot and relational storage against simpler local approaches for the first slice. Angular, public API, Docker deployment, database engine and exact package/version matching libraries remain candidates, not decisions. Avoid adding frameworks until the minimum runnable contract is agreed.

Proposed acceptance tests: reject malformed/oversized input; retain unknown versions and unsupported ecosystems; do not conflate package identities; retain alias provenance and conflicting claims; do not infer safety from missing or stale evidence; repeat imports without unintended duplication. Authorization and decision workflows must be reviewed separately before any real risk exception.

## Exit criteria

A human-reviewed M1 outcome and M2 design proposal, a defined input contract and verification plan, and a scoped implementation issue referencing the agreed decisions. If comparative evidence or user feedback does not support a standalone product, revisit ADR-001 instead of treating code volume as validation.
