# Roadmap

No deadlines or delivery promises. Each milestone needs human review before advancement.

| Milestone | Outcome | Status |
|---|---|---|
| M0 — Bootstrap | Scope, contribution guide, security and decision records | Consolidated in PR #1 |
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

## Initial research backlog

- [#2 — Synthetic Maven/npm fixtures](https://github.com/Intelligenza-Umana/iu-aegis/issues/2)
- [#3 — CycloneDX and OSV comparison](https://github.com/Intelligenza-Umana/iu-aegis/issues/3)
- [#4 — Dependency-Track evaluation](https://github.com/Intelligenza-Umana/iu-aegis/issues/4)
- [#5 — DefectDojo evaluation](https://github.com/Intelligenza-Umana/iu-aegis/issues/5)
- [#6 — OSV-Scanner and Grype adapters](https://github.com/Intelligenza-Umana/iu-aegis/issues/6)
- [#7 — Decision lifecycle domain RFC](https://github.com/Intelligenza-Umana/iu-aegis/issues/7)
- [#8 — Threat model](https://github.com/Intelligenza-Umana/iu-aegis/issues/8)
- [#9 — User need validation](https://github.com/Intelligenza-Umana/iu-aegis/issues/9)

GitHub issues are authoritative for live status. Candidate future task (not yet filed): accessible findings and review queue requirements. Research findings remain proposals pending review.

Coordinate scope in issues and avoid duplicate work. Do not open implementation tasks before prerequisites are understood.
