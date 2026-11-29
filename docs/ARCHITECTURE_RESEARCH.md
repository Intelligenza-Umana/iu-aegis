# AEGIS — Initial sector and architecture research

Date: 2026-11-29. Status: exploratory; no product identity or technical architecture approved by this survey. Public documentation review only; no installations, source audit, performance tests, user interviews or market validation.

## Existing solutions and overlap

| System and reference | Documented capabilities | Implication |
|---|---|---|
| [OWASP Dependency-Track](https://owasp.github.io/www-project-dependency-track/), [auditing](https://docs.dependencytrack.org/triage/auditing-basics/), [analysis states](https://docs.dependencytrack.org/triage/analysis-states/) | Portfolio-wide component analysis, CycloneDX SBOM/VEX, findings, audit history, analysis permissions and decisions, suppression and policies | Closest direct substitute; basic triage and human audit are NOT novel differentiators. Evaluate actual actor independence, evidence version binding and reassessment in a pinned release. |
| [DefectDojo](https://docs.defectdojo.com/get_started/about/about_defectdojo/), [deduplication](https://docs.defectdojo.com/triage_findings/finding_deduplication/), [open-source risk acceptance](https://docs.defectdojo.com/triage_findings/findings_workflows/os__risk_acceptance/) | Imports heterogeneous tool results, normalizes/deduplicates findings, tracks remediation and supports documented risk acceptance | Reuse or integration candidate; risk acceptance and expiry are not unique. Verify differences between open-source and Pro capabilities and versions. |
| [OSV-Scanner](https://github.com/google/osv-scanner), [supported inputs](https://google.github.io/osv-scanner/supported-languages-and-lockfiles/) | Dependency vulnerability detection, ecosystem-specific extraction, selected call analysis and remediation assistance | Prefer an established scanner or library rather than reimplementing matching across ecosystems. A declared range is not necessarily the installed version. |
| [Grype architecture](https://oss.anchore.com/docs/architecture/grype/) | SBOM-based package preparation, vulnerability matching, normalization and VEX filtering; reuses Syft cataloging | Study reusable scan adapters, matching evidence and safe processing of suppression statements. |
| [GUAC](https://docs.guac.sh/guac/) | Graph-oriented software supply-chain information, relationships and provenance | Study dependency and artifact relationship models; does not justify a graph database for the first slice. |

Dependency-Track [v5 design documentation](https://dependencytrack.github.io/docs/next/concepts/architecture/design/vulnerability-analysis/) describes durable workflows, analyzers exchanging CycloneDX BOM/VDR and concurrency control. This is documentation for the next/v5 line, not a claim that the same internals apply to every stable v4 release. Pin versions before testing.

## Standards and risk signals

- [CycloneDX](https://cyclonedx.org/) SBOM inventories components; VEX communicates applicability/exploitability assertions. Neither is proof of absence of vulnerabilities. Evaluate issuer, scope, revision and trust before using VEX to suppress findings.
- [OSV schema](https://ossf.github.io/osv-schema/) describes affected packages and ranges; ordering is ecosystem-specific. Do not apply generic string sorting or SemVer to every ecosystem. Use resolved versions and validated ecosystem-aware tooling.
- [FIRST CVSS](https://www.first.org/cvss/v4.0/faq) describes vulnerability severity; [EPSS](https://www.first.org/epss/faq.html) estimates likelihood of observed exploitation in the next 30 days, not local business risk. [CISA KEV](https://www.cisa.gov/known-exploited-vulnerabilities-catalog) identifies known exploited vulnerabilities; absence is not proof of safety. Preserve provenance and observation date; do not combine unlike scores into a fabricated probability.
- Separate a scanner observation, package/version applicability, evidence of reachability or exposure, organizational risk, mitigation decision and verification after remediation. Unsupported versions, stale evidence, unavailable sources and conflicting assertions should not silently become safe.

## Product positioning alternatives (not approved)

A. Build a new vulnerability scanner. Technically possible but crowded, expensive to maintain across ecosystems, high false-result responsibility. Useful only if an unmet detection need is demonstrated.
B. Extend/integrate Dependency-Track or DefectDojo to address a specific verified missing capability. Lower duplication, but integration/extension, version compatibility and licensing require evaluation.
C. Independent evidence-centered security decision layer using existing scanners/standards. Candidate value: versioned evidence, inspectable reasoning and policy, human authorization for consequential exceptions, explicit unknowns and evidence-triggered reassessment, optionally AI-assisted explanations. These capabilities are a hypothesis, not unique or proven unmet needs. Compare against existing audit, policy, risk-acceptance and VEX workflows before committing. Target small development teams or maintainers as a candidate segment; audience and pricing are open.

## Candidate architecture strategies (not approved)

| Strategy | Trade-off |
|---|---|
| Existing platform extension | Reuses mature inventory, matching, UI, risk workflows; depends on supported extension points, license and upstream maintenance. |
| Independent modular decision core + adapters | Retains control over evidence, authorization and decision lifecycle, reuses existing scan outputs; needs identity, normalization, storage, reconciliation and secure integration. |
| Full independent scanner and management platform | Maximum control but duplicates matching, feed collection, inventory parsing and many proven features; highest maintenance burden. |

For a hypothetical independent core, candidate boundaries are inventory snapshots, analyzer/advisory adapters, normalized observations, applicability/evidence, risk policies, decision/reassessment, audit, optional AI. Relational storage and a modular deployment are reasonable candidates, not choices. Use deterministic policy for eligibility and authorization. Durable background jobs may later handle ingestion/reanalysis; do not let an external scanner, imported VEX or AI output silently accept risk. Avoid transferring private inventory to an AI or remote service without explicit data policy and authorization. No automatic patching or third-party scanning in the proposed first experiment.

## Comparison plan — proposed, not executed

Use the same fictional dependencies, version ranges, evidence snapshots and synthetic actors across candidate tools. Restrict experiments to local or explicitly authorized assets, no exploitation.

| ID | Scenario / expected property to investigate |
|---|---|
| A1 | Affected resolved version, unaffected boundary version, unknown/unsupported version and package ecosystem mismatch; preserve distinctions. |
| A2 | Multiple advisory aliases and independent scanner observations; deduplicate without losing provenance or conflating distinct affected components. |
| A3 | Missing, stale or conflicting advisory/VEX evidence; do not infer safety from missing data or automatically trust every assertion. |
| A4 | Reviewer records rationale for mitigation or risk acceptance; assess independent approval, scoped permissions and prevention of unauthorized suppression. Exact role policy remains open. |
| A5 | New inventory/advisory revision or expired decision; inspect whether prior acceptance is invalidated or reopened, and how the previous record remains auditable. |
| A6 | Scanner/AI unavailable, malformed input or concurrent decision; manual workflow, explicit failures, no unauthorized acceptance, idempotency and audit consistency. |
| A7 | Sensitive inventory isolation; least-privilege read/write paths, outbound-data controls and redacted logs. |

Record pinned versions/configuration, inputs, commands, observed outcomes, built-in/extension/custom/unverified, limitations, license and maintenance burden. Compare A4–A5 particularly against Dependency-Track and DefectDojo. No scores or feature gaps asserted without evidence. Validate real users' problems before deciding whether a standalone product is justified. Research drafted with AI assistance; human review required.
