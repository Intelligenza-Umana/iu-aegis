# ADR-003 — Integrated data acquisition

- Status: Accepted (functional integration boundary)
- Date: 2026-11-29
- Decision owner: Founder, explicit confirmation of option B
- Related: [ADR-001](ADR-001-product-positioning.md), [ADR-002](ADR-002-primary-audience.md), [bootstrap PR](https://github.com/Intelligenza-Umana/iu-aegis/pull/1)

## Alternatives
- A: Passive platform accepting manually imported SBOMs and scanner results.
- B: Integrated platform accepting manual imports and automated inputs through external API and CI/CD integrations.
- C: Security orchestrator also executing and scheduling scans directly.

## Decision
The founder selected B. AEGIS accepts authorized inventories and scanner results manually and through external integrations, including REST API and CI/CD delivery. Begin with manual imports and progressively add automated ingestion. Existing external tools remain responsible for executing scans; direct scanner execution and scan scheduling are outside the accepted initial direction. This is not authorization to access any specific repository, run scans, deploy services or connect production credentials.

## Proposed safeguards and open questions
Treat imported documents and integration payloads as untrusted. Validate supported formats, size, scope, provenance, authentication and authorization; preserve source and observation timestamps. Design duplicate handling, failure reporting and idempotent imports. Do not equate imported scanner or VEX assertions with verified safety or authorization to accept risk. Exact formats, ecosystem, transport, integration authentication, retention, payload limits and MVP sequencing remain to be designed. These are candidate safeguards, not finalized implementation contracts.

## Proposed verification
Test valid and malformed imports, duplicate submissions, unsupported formats, unauthorized project access, conflicting or stale observations and integration outages. Verify that manual ingestion remains possible and that automated imports cannot initiate scans or bypass human decision authority. No implementation or runtime tests exist.
