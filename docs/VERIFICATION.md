# Verification strategy (proposal)

No application or runnable test suite exists. Use synthetic fixtures before connecting external data. For the agreed vertical slice, specify expected and actual results, commands, versions and limitations.

- MVP gates: verify the manual evidence/decision workflow before adding external integrations or AI. Incomplete reassessment or authorization controls prohibit real risk-exception use; demonstrate with synthetic data (ADR-010).
- Domain tests: normal, invalid, duplicate, contradictory and unknown cases as relevant.
- Integration tests: persistence, atomic transitions, retries, rollback and idempotency; authorize before reading or writing.
- Acquisition: propose manual and automated import cases, malformed/unsupported input, duplicate deliveries, scoped authorization, stale/conflicting observations and integration failures. No automated scan execution or decision bypass (ADR-003).
- Ecosystem compatibility: propose separate Maven and npm fixtures, version-boundary and identity collision cases, unsupported ecosystems, missing resolved versions and contradictory observations. Distinguish parse support from verified applicability support (ADR-004).
- Evidence reconciliation: propose shared upstream-source, advisory alias, contradictory assessment, mismatched scope/version, stale evidence, absent finding and reviewed resolution cases. Verify provenance retention and no automatic safe verdict for unresolved or missing evidence (ADR-005).
- Contextual risk: propose identical-severity/different-context cases, unknown or stale evidence, reproducibility under a pinned policy, unauthorized overrides and changed risk context; preserve original observations and uncertainty (ADR-006).
- AI boundary: propose complete manual workflow with AI disabled/unavailable, malformed or adversarial inputs/outputs, unauthorized external disclosure, attempted autonomous action or approval, and human rejection/correction. Deterministic rules and applicable human review cannot be bypassed (ADR-009).
- Workflow tests: unauthorized approval denied; rejected and pending items cannot be published or executed; changes to approved evidence require appropriate re-review.
- Governance: propose tests for scoped permissions, required independent review, missing reviewers, same-person alternate accounts, admin/AI bypass, policy and role manipulation, stale approvals and cross-project access (ADR-007).
- Decision reassessment: propose expiry, material and irrelevant evidence updates, changed inventory and policy, duplicate/out-of-order triggers, missing reviewers, stale approvals and concurrent renewal tests. Verify historical traceability, no implicit renewal and no automatic remediation assertion (ADR-008).
- Accessibility: keyboard-only use, clear labels and focus, error messages, contrast and responsive behavior; test when UI exists.
- Security: threat model, dependency review, data minimization, secret handling and private reporting. High-risk changes need independent review before stable release.
- Performance: baseline representative data sizes and timings before targets are set.

Record actual evidence and gaps. No metrics, coverage or reliability are claimed yet.
