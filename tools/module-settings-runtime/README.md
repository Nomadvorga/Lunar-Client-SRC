# Actual Minecraft settings matrix

`ModuleSettingsRuntimeEvidence` exercises the **installed** registered settings union (99 roots by
default), including the six native Inventory/Pack routes. It is deliberately independent of
`NativeHudEvidence`/`HudStyleRuntimeEvidence`. This matrix never calls owner state a pixel pass.

The Java runner is opt-in and does not change a central initializer. Integrate **one** of these ways:

```java
// Once after module installation, beside the existing evidence installation hooks:
dev.renderhud.client.ModuleSettingsRuntimeEvidence.install();
```

When `ModuleEvidence.enabled()` is true, `install()` automatically registers a contributor. The
contributor discovers roots after the real integrated world has joined, so the delayed Pack Display
bridge is included. It creates `990-settings-runtime-<id>` scenes and a final
`991-settings-runtime-coverage` scene. The root runner's existing tick/ready polling advances a bounded
number of options. No additional evidence tick listener controls the screen in that mode.

Alternatively, from an existing `ModuleEvidence.register` contributor:

```java
dev.renderhud.client.ModuleSettingsRuntimeEvidence.contribute(plan, client);
```

Do not also call `install()` in that case. With no ModuleEvidence runner, `install()` waits for a
joined world and advances independently; set `.requireWorld=false` for an explicitly limited title
screen settings-only run. Standalone does not shut down Minecraft unless `.stop=true` is supplied.

For custom scenes/ticks the public API is:

```java
var runner = ModuleSettingsRuntimeEvidence.start(client, outputPath,
        ModuleSettingsRuntimeEvidence.registeredIds());
runner.tick(); // client thread, repeatedly until finished()
// runner.passed(), runner.report(), runner.resultPath()
runner.close(); // mandatory in caller timeout/cancellation/finally path
```

Both `install()` and `start()` ensure a CLIENT_STOPPING restoration fallback is installed. A custom
integration must also close on its own timeout/cancellation path. The integrated scene restores each
module before the next scene. A root scene timeout closes the unfinished runner before the following
matrix scene begins. An external process kill cannot run Java finally.

Use these JVM arguments with the parent's existing **isolated real Minecraft launcher**:

```text
-Drenderhud.moduleEvidence=true
-Drenderhud.moduleSettingsRuntimeEvidence=true
-Drenderhud.evidence.scenePrefixes=002-runtime-module-owners,990-settings-runtime-,991-settings-runtime-
-Drenderhud.evidence.timeoutSeconds=1800
-Drenderhud.evidence.sceneTimeoutSeconds=960
-Drenderhud.moduleSettingsRuntimeEvidence.timeoutSeconds=900
-Drenderhud.moduleSettingsRuntimeEvidence.output=D:/evidence/settings-matrix-FRESH
```

The registry prefix supplies `runtime-owners.json`, required by the parent launcher's verifier.
The larger per-root allowance covers the full Particle Changer and Item Customizer graphs;
the enclosing scene must allow more time than its root runner. When launching through a shell,
its process limit must also exceed the 1,800-second game limit so it cannot interrupt restoration.
The launcher should also provide `renderhud.evidence.artifactSha256` for the real loaded jar. Reusing
an output containing `result.json` is rejected. To run alongside the parent's visual scenes, include
their scene prefixes in `renderhud.evidence.scenePrefixes`, or omit the prefix filter. These settings
arguments do not launch, build, install, select resource packs, submit text, or contact services.
Leave `renderhud.lunarSettingsEvidence` disabled: that standalone runner independently owns the same
screen and stops the client. The matrix rejects that conflicting combination.

Verification commands, from the repository root:

```powershell
java tools/module-settings-runtime/CheckSource.java
# Optional: compile only the new file against existing compiled classes/cached jars, no Gradle/game:
java tools/module-settings-runtime/CheckSource.java --typecheck
# Compile to a dedicated temp directory and exercise exact disk JSON normalization/rejections:
java tools/module-settings-runtime/CheckSource.java --json-tests
py -3 tools/module-settings-runtime/verify.py D:/evidence/settings-matrix-FRESH/result.json --require-native
# An artifact identity is strongly preferable for a real published-jar run:
py -3 tools/module-settings-runtime/verify.py D:/evidence/settings-matrix-FRESH/result.json --require-native --require-artifact LOADED_JAR_SHA256
# Optional stricter gate: unavailable/unsupported target kinds also fail this invocation:
py -3 tools/module-settings-runtime/verify.py D:/evidence/settings-matrix-FRESH/result.json --require-all-targets
```

The default parse check only uses the compiler parser. Its optional `--typecheck` uses real source
dependencies, existing compiled classes and cached jars, writing only into a dedicated temporary
directory. Neither mode runs Gradle or Minecraft. The Python
verifier only consumes actual runtime receipts and rejects incomplete runs, skipped modules, failed
transactions, missing restoration, absent reload reads and direct/native count inconsistencies. A
single module's `modules/<id>/result.json` can be inspected using `--allow-partial`, without a union
completion claim.

`passed` means every discovered control is accounted for, every attempted transaction succeeded,
and restoration succeeded. Read `counts`, `native*` totals and `allTargetedOptionsPassed` to see which
controls were actually exercised. `--require-all-targets` rejects skips of the five requested setting
kinds; `--require-native` requires at least one native input pass for each module with direct target
passes. Neither flag treats an unavailable row as an option pass. The verifier checks declared option
membership across all traversed pages, every declared CHOICE value, and direct/native count totals.

Every available COLOR, NUMBER, SLIDER and TOGGLE with a nondegenerate domain gets two distinct probes;
CHOICE tries every declared choice when at least two choices exist.
Each probe establishes a contrasting precondition, calls actual `Page.update`, compares the result,
requires an owner snapshot change, flushes the production disk codec, checks the envelope, reloads a
contrasting owner snapshot, loads only the saved disk payload, and reads the option from a newly
resolved live page. Overlaying fields after the saved disk load is deliberately forbidden because it
would mask missing codec members. Changed owner paths and values, owner identity, saved disk/payload
hashes and fresh reload reads are included in the receipt. Synthetic native input adds independent
toggle/choice clicks, numeric/color/text character entry, and key capture checks when reachable.

Disk payloads and owner snapshots use an exact JSON value comparator. Numeric tokens are compared
with `BigDecimal`, so an owner `Float` serialized as `1.9125` equals the parsed JSON decimal `1.9125`
without Gson's binary Float-to-double equality mismatch. Decimal scale/exponent spellings normalize,
but every numeric digit, primitive type, object member and array position is checked. No epsilon or
conversion through `double` is used at this boundary. Requested/actual/contrasting/fresh-page checks
remain separate and unchanged; missing persisted settings still fail their actual reload reads.
The independent Python verifier parses numeric receipt tokens with `Decimal` and compares
them exactly, including requested values and fresh reload reads; it uses no epsilon.
`CheckSource.java --json-tests` reproduces the original Gson mismatch using the runner's actual
comparator, covers the observed FPS/Lighting/Keystrokes fractional values, rejects nearby changed
decimals, adjacent Floats/large integers, type/member/array changes and non-finite numbers, and checks
that wrong numeric, alignment, text and toggle results still fail value validation.

The runner traverses actual groups and childPage actions. It tracks child routes instead of retaining
stale owner-dependent page objects. It bounds graph depth/page count and refuses truncation. It adds
at most two collection rows/selections by default using the real owner actions/page updates. Bounded
source-owner fixtures also cover ItemCounter selected children, Keystrokes custom children and both
Stopwatch timer/stopwatch child families. No clocks are started by those fixture operations. It
traverses existing children as well, and inventories all other actions without executing them.
ItemCustomizer registry membership toggles are all inventoried and attempted. The dynamic held/dropped
child option graph comes from the baseline selected-item fixture; a membership probe can add only one
extra transient selection before the baseline is restored. This does not claim every possible item
has had its entire child option graph checked. Large installed registries may require tuning the
per-scene work budget; a deadline produces a failed/incomplete report rather than a truncated pass.
The defaults can be tuned using `.fixtureRows` (1..4), `.maxDepth`, `.maxPagesPerModule`,
`.maxOptionsPerModule`, `.optionsPerTick` (8), `.workMillis` (20), `.nativeInput` (true) and
`.expectedUnion` (99). All suffixes are under `renderhud.moduleSettingsRuntimeEvidence`.

Original full bridge codec/public-field/enable snapshots, complete native Inventory/Pack profiles,
registry config/staging bytes and browser recency config bytes are restored in the finish path.
Named evidence-only reflection snapshots and restores native `dirty`, `savedSnapshot`, save/snapshot
deadlines, config envelope/writability and profile protection state. The same finish path preserves
Stopwatch's deferred save request count and Time Changer/Lighting save bookkeeping. It runs even if
owner reload fails, before restoring exact original file bytes. An originally pending save remains
pending, as it was before the run. Unavailable owner options,
predicate-hidden native controls, single-value domains and capture-only Page.update boundaries have
separate unavailable/unsupported statuses. Those statuses are not transaction passes.

Page quirks relevant to the visual runner:

* `RecoveredModuleSettingsPages.create` is the 99-union factory. `NativeModuleSettingsPages` is an
  older local page family and does not address the same installed portable owners.
* Portable `options()` may include descendants that the parent's `nodes()` delegates to childPage
  routes. Use real `child:<scope>` actions to reach those nodes. Option ids remain absolute owner
  paths, except item selection registry ids, which need the held/dropped route as part of identity.
* Calling `tick()` invalidates PortablePage bindings after external owner loads. For collection/item
  selection routes, resolve from the root again after reload because old page instances may retain
  previous collection owner references.
* COLOR paths can end in `.value`, `.hex`, or contain escaped `%2E` segments. AARRGGBB text must be
  uppercase/lowercase hex without a decimal sign. Native alpha permissions are exposed as
  `page.value(colorId + ".alphaAllowed")`; the matrix uses opaque probes when metadata is absent.
* `NUMBER` with 0/0 bounds is an unbounded UI sentinel. Continuous recovered ranges still exist in
  `RecoveredSettingsSchema.range(moduleId, optionId)`. Use that schema to choose valid values instead
  of assuming every NUMBER accepts an arbitrary constant. A step of zero means continuous.
* Native Inventory `Page.enabled` includes recovered hidden/criteria gates. Search does not override
  hidden ancestors. A page read/update alone says nothing about visibility or actual HUD drawing.
* Synthetic native edits call `touchModule` and write `renderhud-ui.json`; visual evidence using
  actual screen input also needs to preserve those bytes.
* `TextHudRenderer` samples non-null `*ColorEffect` ahead of scalar colors. Static borders expand
  outward by `borderThickness * 2`, and anchor placement uses the previous frame's measured
  dimensions. Visual scenarios should settle multiple actual frames before sampling.
