# Fifth recovery cycle coordination

Baseline: main `e60009ab414a6405b5ef29ec4e0282ceef3a165b`, November 29, 2026.
The user explicitly requested continuation with exactly fifteen subagents.
Only the coordinator writes Git. Subagents must not spawn other agents.

## Mandatory operating rules for every workstream

Read this file and your v4/v3 scope documentation before work. All historical
cycles are sealed: do not replay completed experiments, oracle invocations or
fixture suites merely to recover their results. New, materially changed trials
are allowed. Default budget is three new compiler experiments per source scope;
one additional final registered subset is allowed when it preserves a genuinely
new complete passing source closure. Record each invocation once with exit codes.

Write only your assigned new candidate directory, your uniquely named new v5
documentation, new explicitly assigned v5 tools/manifests, and a unique ignored
`fabric-mod/build/<workstream>-v5-*` output directory. Do not modify old files,
other agents' files, shared scripts, root README, ignore/attribute rules, runtime
code, original JARs, raw/readable decompiler outputs, recovery overlays or strict
oracle. Do not change any existing working file to repair a neighboring task.

Main JAR SHA256:
`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.
Unchanged RecoveredClassVerifier.java SHA256:
`cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`.
Hash these protected inputs before and after your measurements. Use real local
dependencies and installed actual JDKs. No stubs, fabricated annotations,
downloads, target class execution/loading, original code/frame grafting, arbitrary
metadata stripping or weakening of strict acceptance. Compiler lookup views and
candidate-only generic transformations must remain explicit adapted evidence.
Unsupported original attributes remain UNRESOLVED. Do not retry unchanged classes
whose sole blocker is unsupported type annotations or Record metadata.

Read existing tools and reuse them unchanged where appropriate. Every emitted
selected class, including nested/anonymous/synthetic classes, must be retained and
strictly compared, including outputs of unsuccessful scopes when they exist.
Do not drop failures from full-scope reports or claim dependencies as recovered
sources. New ordinary and adapted identities must be checked against the baseline
155 ordinary and 23 non-overlapping adapted identities saved in
`fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fourth-cycle/`.
Historical 92 metadata-restored option-holder proofs are separate and not new.
WebOSR uses a different original archive and is always counted separately.

Keep readable evidence small: retain exact selected reports, command/compiler
logs, source patches with bytecode justification, compiler/tool/dependency/input
identities, failure facts and class outputs in safe non-loose-class archive form
where needed for durable evidence. Old generated class bytes may only be carried
with exact source/report hashes and an explicit no-replay receipt. Do not place
new claims in old sealed inventories. Use a terminal inventory.json enumerating
all durable owned artifacts except itself, with relative path + sha256, and a
protected-hashes.json file. Do not enumerate ignored build outputs as durable
without a preserved copy. No secrets or environment/user personal information.

Complete implementation and validation within your scope. End with RESULT.md,
exact new MATCH entries split ordinary/adapted, complete selected failures,
durable paths, all experiments and limits, inventory SHA256, protected-input
status and no claims of whole-client/runtime equivalence. Finish all writes before
returning; do not leave a background write running after your final result.
Do not commit, stage, push, reset, remove other work, or call a sibling agent.

## Exclusive allocations

1. `apollo-api-v5`: new Apollo contracts/module APIs; excludes option/common and
   math utility packages owned by workstream 2, and already attempted unchanged
   failures. New manifest `apollo-api-v5.json`, doc `apollo-api-v5.md`.
2. `apollo-options-v5`: Apollo option/common/math pure/support types only;
   excludes all module/API sources owned by 1 and historical option holders.
   Manifest `apollo-options-v5.json`, doc `apollo-options-v5.md`.
3. `hud-editor-v5`: new HUD layout/visibility/editor dependencies beyond the five
   accepted v4 helper classes; no Coordinates classes. Doc `hud-editor-v5.md`.
4. `coordinates-v5`: nine remaining Coordinates classes and directly necessary
   source closure; do not replay the three accepted v4 classes. Doc
   `coordinates-v5.md` under Fabric roundtrip docs.
5. `config-v5`: real store/dispatcher code and frame differences retained by v4;
   do not repeat accepted migration helpers/manager. Doc `config-v5.md`.
6. `events-v5`: full event bus/dispatcher and supported unaccepted event helpers;
   no record-only or annotation-only retries. Doc `events-v5.md`.
7. `lifecycle-v5`: supported lifecycle/subscription/settings neighbors beyond the
   two annotation-blocked controllers, with source-derived proof. Doc
   `lifecycle-v5.md`.
8. `render-input-v5`: v4 base/composite real differences and new supported input
   helpers; exclude Coordinates/HUD-owned classes. Doc `render-input-v5.md`.
9. `dependency-inputs-v5`: local-only exact missing dependency search, class and
   version provenance, usable closure catalog and no fabricated substitute.
   Optional new tool `FindRecoveryDependencyInputsV5.java`; doc
   `dependency-inputs-v5.md`. Read other workstreams only; do not repair them.
10. `webosr-contract-v5`: Java-to-JNI call/return/callback/ownership contracts and
    one source-backed functional slice beyond existing declarations inventory;
    no native/client execution, no repeat of unsupported records. Optional new
    audit `WebOsrContractAuditV5.java`; doc `webosr-contract-v5.md`.
11. `hud-math-v5`: extend finite pure-method validation to genuinely new methods
    or classes with fail-closed preflight and negative controls. New tool
    `PureHudMathParityV5.java`; doc `hud-math-v5.md`. Existing interpreter is read-only.
12. `verified-source-bundle-v5`: materialize all baseline 178 main-JAR identities
    (155 ordinary +23 adapted) with real source ownership and exact complete
    adaptation chains; deduplicate units, preserve payload outside build in own
    candidate directory, no original class bytes. Existing materializer unchanged.
    New wrapper/helper only if necessary, doc `verified-source-bundle-v5.md`.
    This frozen baseline excludes concurrent cycle-v5 additions by design.
13. `adapted-runner-v5`: add pinned namespace-view and captured-field stages to a
    NEW `Run-AdaptedRoundtripV5.ps1` with NEW `Test-AdaptedRoundtripV5.ps1`;
    preserve generic raw/inverse guards and add meaningful negative controls.
    Existing runner/tools unchanged; no replay of old real pipelines. Doc
    `adapted-runner-v5.md`.
14. `module-behavior-v5`: source/bytecode-backed end-to-end FPS + Coordinates
    settings/defaults/registration/lifecycle/events/render/network/config path
    review. Clearly mark exact evidence and unresolved branches; derive a bounded
    executable offline contract checker if supported, never execute target code.
    New unique audit `ModuleBehaviorAuditV5.java` if useful. No source changes in
    scopes owned by 3/4/7/8. Doc `module-behavior-v5.md`.
15. `adapted-ledger-v5`: reusable NEW `New-AdaptedRoundtripLedgerV5.ps1` and own
    fixture script: hash-bound authentic strict reports/complete selected scopes,
    ordinary/adapted dedup, all failure observations retained, owner/source/
    transformation identity links and honest historical carry receipts. Validate
    the stable 23-class v4 baseline without replaying compilers/oracle. Doc
    `adapted-ledger-v5.md`. Do not edit coordinator's ordinary ledger tools.

Docs live in `fabric-mod/docs/deobfuscation/roundtrip/`; assigned new tools and
manifests live under `fabric-mod/tools/deobfuscation/`. All other durable work goes
under `decompiled/roundtrip-candidates/<workstream>/`.
