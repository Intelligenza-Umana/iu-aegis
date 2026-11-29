# ADR-009 — Optional and replaceable AI assistance

- Status: Accepted (functional policy direction)
- Date: 2026-11-29
- Decision owner: Founder, explicit confirmation of option C
- Related: [ADR-005](ADR-005-evidence-reconciliation.md), [ADR-006](ADR-006-contextual-risk-assessment.md), [ADR-007](ADR-007-risk-based-governance.md), [ADR-008](ADR-008-decision-reassessment.md), [bootstrap PR](https://github.com/Intelligenza-Umana/iu-aegis/pull/1)

## Alternatives
- A: Deterministic processing and human assessment only.
- B: AI-first vulnerability analysis and recommendations.
- C: An independently functional deterministic core with optional, replaceable AI assistance.

## Decision
The founder selected C. AEGIS must remain usable for the complete security decision workflow without an AI provider or AI subscription. Deterministic software owns validation, applicable rules, authorization, effective decision validity and audit integrity; authorized humans own consequential decisions according to ADR-007. AI may assist with explanations, evidence interpretation, mitigation proposals, contradiction detection and suggestions for further verification. AI output is a proposal, not proof of applicability, remediation or approval.

AI integration is optional and replaceable. Local models are a possible future option, not a compatibility commitment. Sensitive inventory or other confidential information must not be sent automatically to external providers without explicit authorization and an applicable data policy. AI cannot execute scans, autonomously patch code, change effective security decisions, grant permissions or bypass independent review. An unavailable or disabled AI service must leave the manual workflow available.

## Proposed safeguards and open questions
Treat imported content and AI output as untrusted; consider prompt injection, misleading advice, unsupported claims, data leakage, provider failure, bounded requests and traceable provenance. Design data minimization, redaction, scoped outbound authorization and cost controls before any provider integration. Determine provider contracts, model choices, local execution requirements, retained analysis metadata, approval rules for data export and exact fallback behavior. No provider, model, subscription, integration or technology stack is selected.

## Proposed verification
Test the complete manual path with AI disabled and unavailable, malformed and unsupported suggestions, adversarial imported content, unauthorized outbound-data requests, attempted AI approval or modification of effective decisions, and independent human rejection or correction. Verify that deterministic rules, provenance and approval controls remain effective. No AI integrations or runtime tests exist.
