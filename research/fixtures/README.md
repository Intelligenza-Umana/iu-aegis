# Synthetic research fixtures (A1–A3)

Related to #2, ADR-004/005 and the comparison plan. All package names, identifiers, observations and sources are fictional. Do not install these packages, query public advisory services or scan real assets.

- `inventory.json`: synthetic project IDs, ecosystem, package URL-shaped identity and resolved version (null means unknown).
- `advisories.json`: fictional canonical advisory IDs, aliases, ecosystem and package identity, simple version bounds and source revision; observations record tool, upstream lineage, scoped claim, revision and timestamp.
- `expected.json`: separate research oracle with expected outcomes and rationale, not observed test results. Dimensions distinguish range evaluation, identity, support, provenance, freshness and reconciliation.

Use these files as neutral inputs for #3–#6. For each pinned tool version, document how each input was translated (including dropped or unsupported fields), exact commands, observed outcomes and limitations. Do not invent compatibility for these custom research fixtures; they are not CycloneDX or OSV documents. Evaluate those standard mappings separately. Do not equate separate tool names or distinct source labels with proven independent evidence.

The simple numeric ranges intentionally do not establish full ecosystem version support. The time and freshness assumptions are fixture-specific, not a product policy. Do not interpret a missing finding, unsupported ecosystem or scoped not-affected result as project safety.

Verification: JSON serialized and parsed; checked unique IDs and cross-references between inventory, advisory aliases, observations and oracle. No matching engine, scanner, external service or real vulnerability assessment was executed. AI assistance was used to draft the fixtures; independent review welcome.
