# ADR-004 — Ecosystem-independent model and incremental ecosystem support

- Status: Accepted (functional scope and domain direction)
- Date: 2026-11-29
- Decision owner: Founder, explicit confirmation of option C
- Related: [ADR-001](ADR-001-product-positioning.md), [ADR-003](ADR-003-integrated-acquisition.md), [sector research](../ARCHITECTURE_RESEARCH.md), [bootstrap PR](https://github.com/Intelligenza-Umana/iu-aegis/pull/1)

## Alternatives
- A: Initially support only Java.
- B: Initially support Java and JavaScript/TypeScript with a model limited to those ecosystems.
- C: Design an ecosystem-independent domain model, use standard inventory interchange such as CycloneDX SBOM, and incrementally validate ecosystem-specific adapters.

## Decision
The founder selected C. AEGIS must not bind its core inventory, evidence and decision model to one programming language or package ecosystem. Use standard SBOM interchange as the intended integration approach, with initial validation limited to Maven and npm. Support for other ecosystems is incremental and must be demonstrated, not assumed. This is a domain and scope decision, not approval of a particular adapter implementation, library, schema version or technology stack.

## Proposed design safeguards
Preserve ecosystem-qualified component identifiers, resolved versions, dependency relationships where available, original observations and provenance. Consider Package URL (PURL) identifiers and CycloneDX as candidate interoperability standards; pin supported formats and versions before implementing. Do not equate accepting a document containing an ecosystem with verified vulnerability applicability support for that ecosystem. Use established, ecosystem-aware version matching and scanner outputs rather than a universal string comparison or an assumption that all ecosystems follow SemVer. Unsupported, missing or ambiguous identity/version information must not be interpreted as proof of safety. Maven and npm boundary cases require separate verification.

## Open questions
Exact SBOM formats and versions (including JSON/XML), scanner adapters, component identity resolution, direct/transitive dependency handling, advisory reconciliation, supported version syntax, provenance and retention policies remain open. No Gradle-specific extraction or support for other ecosystems is implied. No runtime tests or compatibility claims exist.

## Proposed verification
Use synthetic inventories with Maven and npm packages, equivalent-looking names in different ecosystems, resolved and unknown versions, vulnerable/non-affected range boundaries, unsupported ecosystems, duplicate reports and conflicting observations. Record the expected and actual outcomes separately, including the limits of each adapter.
