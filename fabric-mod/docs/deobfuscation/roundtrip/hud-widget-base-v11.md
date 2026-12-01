# HUD widget/base v11 recovery result

The `hud-widget-base-v11-retry` proposal ended **blocked with zero accepted additions**. One complete class was emitted by the final compiler attempt, but the existing reversible namespace restorer rejected it, so no original-name class output was available for acceptance verification.

The candidate-specific report, full attempt history and artifact map are maintained in [`decompiled/roundtrip-candidates/hud-widget-base-v11-retry/RESULT.md`](../../../../decompiled/roundtrip-candidates/hud-widget-base-v11-retry/RESULT.md). The machine-readable terminal status is in `result.json`; `accepted-classes.json` contains no classes.

The final `javac` invocation exited 0 and emitted the complete one-class raw closure. Restore exited 2 with `REJECTED: inverse/forward generated canonical identity failed`. The unchanged strict verifier was then run on the raw temporary-namespace output only as a diagnostic (selected 1, matched 0, mismatched 1, unresolved 0, original-missing 0, exit 1). Because those temporary type names had not been restored, this is **not** a candidate acceptance result. The restored-candidate strict check remains blocked.

The original JAR, verifier and authoritative v11 reservation snapshot pins are recorded in the candidate result. No shared-tool edits, target execution, downloads or Git operations occurred. The proposal contributes zero classes and does not change the admitted baseline or whole-client readiness.
