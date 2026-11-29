# ADR-001 — Independent security decision platform

- Status: Accepted (product positioning, subject to validation of user need)
- Date: 2026-11-29
- Decision owner: Founder, explicit confirmation of option C
- Related: [sector research](../ARCHITECTURE_RESEARCH.md), [bootstrap PR](https://github.com/Intelligenza-Umana/iu-aegis/pull/1)

## Alternatives
- A: Develop a new independent vulnerability scanner.
- B: Extend an existing vulnerability management platform such as Dependency-Track or DefectDojo.
- C: Develop an independent security decision platform that integrates existing tools.

## Decision
The founder selected C as the product direction. AEGIS should own the evidence-centered security decision workflow, integrating established detection and inventory tools rather than recreating a general-purpose scanner. Deterministic software enforces applicable rules and authorization; optional AI assists interpretation, while authorized humans retain responsibility for consequential decisions.

This is conditional on establishing a meaningful user need that existing tools do not adequately meet. Existing audit, triage, risk acceptance and VEX workflows overlap with the proposal; no uniqueness or market demand has been demonstrated. Extension of an existing platform remains a comparison baseline and may warrant revisiting this decision.

## Implications and open questions
Explore versioned evidence, traceable decisions, explicit unknowns and evidence-triggered reassessment. These are candidate differentiators, not approved detailed requirements. Initial integrations, audience, threat model, authorization policy, data retention, architecture, stack and MVP scope remain open. No live scanning, deployment or automated remediation authorized by this decision. Use synthetic or explicitly authorized data for evaluation. No candidate product tests have been executed.
