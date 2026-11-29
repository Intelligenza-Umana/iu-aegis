# ADR-002 — Development teams as the primary audience

- Status: Accepted (target audience, user needs not yet validated)
- Date: 2026-11-29
- Decision owner: Founder, explicit confirmation of option B
- Related: [ADR-001](ADR-001-product-positioning.md), [sector research](../ARCHITECTURE_RESEARCH.md), [bootstrap PR](https://github.com/Intelligenza-Umana/iu-aegis/pull/1)

## Alternatives
- A: Individual developers and open-source maintainers as the primary audience.
- B: Small and medium development teams, including those without a dedicated security department.
- C: Large enterprise security organizations with advanced compliance and governance.

## Decision
The founder selected B. Design AEGIS primarily for small and medium software development teams that need to understand dependency findings, coordinate responsibilities and record accountable mitigation decisions. Individual use remains possible; enterprise-first complexity is not an initial design goal.

## Consequences and open questions
Multiple projects, collaboration, role boundaries and clear findings are relevant candidate needs, not yet approved feature contracts. Validate the actual pain points, team sizes, current tools and willingness to adopt AEGIS before committing to a broad implementation. Intelligenza Umana is a candidate pilot environment using synthetic data first and explicitly authorized repositories only thereafter; this is not approval to scan repositories, access private inventory or deploy services.

Exact personas, deployment model, tenancy, role policy, integrations, commercial model, MVP and stack remain open. No user interviews, demand estimates or runtime experiments have been completed.
