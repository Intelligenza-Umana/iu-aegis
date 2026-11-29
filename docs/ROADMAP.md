# Roadmap

No deadlines or delivery promises. Each milestone needs human review before advancement.

| Milestone | Outcome | Status |
|---|---|---|
| M0 — Bootstrap | Scope, contribution guide, security and decision records | Proposed in bootstrap PR |
| M1 — Requirements | Select users and problem, compare alternatives, agree use cases and non-goals | Open |
| M2 — Domain and design | Agree invariants, workflow, threat model, architecture and test plan | Not started |
| M3a — Evidence core | Manual synthetic imports, inventory, provenance and applicability | Not started |
| M3b — Decision core | Complete isolated manual workflow, scoped authorization and decision history | Not started |
| M3c — Reassessment | Expiry, material changes, review and invalidation | Not started |
| M3d — Integrations | Authorized API/CI/CD input | Not started |
| M3e — Optional AI | Replaceable assistance, manual fallback | Not started |
| M4 — Evaluation | Reproducible checks, accessibility, security, operational limits and feedback | Not started |
| M5 — Release decision | Human approval with evidence, install instructions and supported versions | Not started |

M3 increments follow [ADR-010](decisions/ADR-010-incremental-vertical-mvp.md). They are not release commitments; an incomplete prototype must not authorize real risk exceptions. Compare existing tools and validate user need before choosing architecture.

## Candidate contribution tasks (not yet filed)
- Compare candidate public advisory formats and document licensing and limitations.
- Create synthetic dependency/version-range fixtures including unknown cases.
- Draft acceptance, rejection and reassessment scenarios.
- Propose accessible findings and review queue requirements.

Coordinate scope in issues and avoid duplicate work. Do not open implementation tasks before prerequisites are understood.
