# Local Locker, chat previews, pack content and navigation — 0.2.7

This candidate builds on the preserved 0.2.6 baseline. Final acceptance and Prism
installation require fresh completed runtime evidence for the exact candidate
hash. Passing Java tests do not establish original-client rendering equivalence.

## Original behavior and Fabric integration

| Feature | Recovered behavior | Fabric integration / unresolved boundary |
| --- | --- | --- |
| Chat images | `HoverImagePreview` URL selection, cache, Ctrl cycling, geometry and animation | Native wrapped-message hover lookup, daemon HTTP worker, decoding, GPU texture upload/disposal. Host transport uses five-second deadlines, an 8 MiB/16-megapixel bound and rejects redirects. Evidence transport supplies generated PNG bytes only. |
| Chat text/input | Recovered option predicates and message policy | Minecraft 1.21.4 supplies native text layout/input. Original `C_00505`/`C_00540` version implementations, wrapping, smooth scrolling and input compositor remain unavailable; see `modules-deobf/modules/chat/NATIVE-BOUNDARIES.md`. |
| Resource-pack content | Original Pack Organizer controls remain available | The separate Blocks/Items/Armor texture browser is an authorized addition. It reads the selected pack without applying it. Recovered block/item/armor model rendering has not been established. Native toggles immediately update enabled profiles; Preview preserves that staged selection and the loaded resource stack. |
| Compass | All four recovered painters, original textures, waypoint projections, category gates and marker positions | Live Waypoints/local markers provide state. Visible native scoreboard teammates are an explicit host policy; Lunar friends, party membership, advertised remote positions and Apollo Team View remain unavailable. |
| Marker wheel | Frozen `/marker_wheel` React component, original four icons/order, forced click and release cleanup; recovered `MarkerWheel` key-token policy | Physical GLFW key release drives unmount. Session ownership prevents cancelled/stale cleanup from placing markers. Re-entry drains the prior component before activating callbacks. Native four-flag fallback remains available. |
| TAB / nametags | Recovered settings, predicates and available render hooks | Native Minecraft compositors remain in use. Original TAB layout and nametag compositor/cache `C_00231`/`C_00239` are missing from the supplied class census. Remote cosmetic services and account ownership remain unavailable; the separate local Locker uses bundled resources and local persistence. |
| Glint / BedWars / Hitbox | Existing recovered equations, model policies, classifier/distance/stipple/settings contracts | Original version draw implementations are incomplete. Host graphics checks establish visible effects only; they do not recover missing native state or model geometry. Glint's source `MISMATCH` remains. |

The native GUI render layer culls back faces. `LegacyCanvas` faces portable
triangles toward that camera without changing their positions; this also applies
to the recovered compass's 30-segment waypoint disks and marker triangle.

## Evidence status

- Historical candidate `m` is 72,413,083 bytes, SHA-256
  `682578b917518c39754e1fe2a478cbad2ed6bdc013198b9028283fbb6f9b2f58`.
  `build/0.2.7-candidate-m-offline-checks.json` records passing project
  build/test/check, adapters, all 44 web assertions, distribution and offscreen
  original home/settings. The separate 48-session cleanup regression passed.
  Exact-artifact runtime validation used RunTag `m-final`; a server restart
  interrupted its settings matrix. `build/0.2.7-candidate-m-interrupted-status.json`
  records the retained stages: navigation 39 scenes/102 assertions, native GUI
  24/394, visual 221/739 and both production transform/full smoke completed with
  exit zero and no timeout. Navigation and visual assertion sets passed; their
  global `passed` flags remain false for the recorded unavailable providers.
  Native GUI and production smoke report `passed=true`. The settings matrix
  stopped after 45 scenes with `finished=false` and no completed process receipt.
  This run is not final acceptance and did not install into Prism.
  A separate verified recovery ZIP preserves 677 runtime receipt/framebuffer files:
  `C:/Users/PC/AppData/Local/Temp/opencode/renderhud-m-interrupted-runtime-20261210-144857.zip`,
  SHA-256 `c8bf4c9426692107be461fef2038be292a7f8d88794e6b0c444aebd39972afde`.
  `build/0.2.7-candidate-m-interrupted-archive.json` records its identity.
  The 2,056-file byte-verified source/candidate/offline recovery archive is
  `C:/Users/PC/AppData/Local/Temp/opencode/renderhud-0.2.7-candidate-m-20261209-015941.zip`,
  SHA-256 `a28b87d641ce137ed4f8e152a912d94fd53f9ed3e2f37977a444650b2f7f471e`.
  It is a recovery snapshot, not an accepted runtime archive.
- Candidate `l` completed project build/test/check, adapter checks, all 44 web
  assertions, distribution verification and offscreen original home/settings.
  Its JAR is 72,413,062 bytes, SHA-256
  `9402bdfe01ba27554b1869b0dc0bbb709ad4de2345fcb9d3d52798d064867162`.
  `build/0.2.7-candidate-l-offline-checks.json` records the completed logs; JUnit
  reports 860 cases, zero failures/errors and one skipped case. The initial `l`
  build was interrupted before producing the final JAR, then resumed successfully.
  Both subsequent diagnostic launch attempts stopped at the running-game guard;
  no `wheel-diagnostic-l` client or graphical result exists yet. The active games
  belonged to the separate `Laby-Mod-Crack` workspace and were left running.
  A byte-verified recovery copy of this candidate, its logs and JUnit XML reports
  is saved as `C:/Users/PC/AppData/Local/Temp/opencode/renderhud-0.2.7-candidate-l-20261209-014942.zip`,
  SHA-256 `66a9f84e693940643f07bf09cddb8092443f9bf9a2d5bc5c9a35127a32e758f5`.
  This candidate is now rejected by the offscreen lifecycle diagnostic below;
  its passing offline receipt does not authorize delivery of newer workspace code.
- Earlier complete offline checks before wheel diagnostics cover a
  72,411,602-byte candidate, SHA-256
  `d3cd1bbac549134872b3f8e9407949a535af75328693a40616906b7e17faed4c`.
  `build/0.2.7-candidate-i-offline-checks.json` binds that artifact to the completed
  adapter, Java, web, distribution, project and offscreen native-menu checks.
  JUnit reports 860 cases, zero failures/errors and one skipped case. The web
  engine opened both the original home and populated settings pages; all 44 web
  settings contract assertions passed. This artifact's distribution audit also
  retained 158 registered mixin classes in 14 configurations with refmaps and
  954 byte-exact embedded runtime files.
- The accepted 0.2.6 artifact/source/686 receipts remain archived separately under
  `build/porting-baselines/0.2.6-c067534b-20261208/`.
- Java 21 `deliveryAdapterChecks test webModuleSettingsChecks verifyDistribution
  check` passed with `tools/native-gui-delivery/adapter-checks.init.gradle` before
  the latest navigation corrections. Distribution retained 220 exact icons,
  41 recovered shaders, 48 panorama faces, 954 embedded runtime files and all
  158 registered mixins/14 configurations and refmaps.
- `evidence-0.2.7-navigation-pack-c` completed and exited zero, but failed compass
  pixels and wheel lifecycle scenes. It remains diagnostic and is excluded from
  acceptance. Its copied artifact hash was
  `028ae1c0319c44eaa508149674b516a6d2026f588e83f8774c945b058567439a`.
- `evidence-0.2.7-navigation-pack-d` completed with corrected waypoint/avatar
  pixels and passing chat/pack scenes, but failed the local flag's assumed
  raycast position and several wheel input/parent lifecycle checks. It is diagnostic.
- `evidence-0.2.7-navigation-pack-e` completed all non-wheel scenes, including
  the flag sampled at the actual live raycast's recovered projection. Global
  Robot input lost focus and inherited a chat caller, so wheel checks failed;
  this run is diagnostic and cannot validate delivery.
- `evidence-0.2.7-navigation-pack-f` replaces global Robot input with synthetic
  Win32 messages addressed to this process's verified GLFW HWND. Its real GLFW
  state and normal 200 ms hold dispatcher open the wheel. Native WebOSR receives
  pointer input without warping the desktop cursor. The process exited zero
  before completing its first wheel scene (`finished=false`); the reason for
  that early exit is unresolved. This run is diagnostic and cannot validate delivery.
- The current candidate additionally saves the local flag's full framebuffer
  and projected-position receipt. The independent verifier checks that PNG
  against the scene's recorded framebuffer, reads the original icon from the
  copied JAR and recounts the opaque texels at a 10×10 physical-pixel extent.
  The wheel fixture now also restores the original caller independently of its
  in-game test parent. These changes still require runtime verification.
- The wheel-only `g` attempt stopped at preflight because another Minecraft
  process was active. No test client was started. A Prism game process was
  confirmed; it was left running and the real Prism files remain unchanged.
- `navigation-0.2.7-5478b8be858e-h` completed all 39 scenes and exited zero
  without timeout. It passed 37 scenes, including the saved local flag (37/38
  opaque texels), click, release, Escape cancellation, untouched-center release
  and native fallback. Reopening immediately after cancellation and the
  repeated-session assertion failed; the whole run is excluded from acceptance.
  A missing observed release tick was a hypothesis, not an established cause.
- `navigation-0.2.7-d3cd1bbac549-i` also completed and exited zero without timeout,
  but the fixture's 150 ms release interval did not resolve the lifecycle failure.
  Five scenes failed: reopening for release, release selection, reopening for
  Escape, repeated-session selection and release without hover. Both native key
  dispatch and web component remount need further diagnosis; this run is excluded.
  Opt-in `renderhud.evidence.wheelTrace` now records input state transitions,
  route/session lifecycle and mark callbacks without changing production policy.
- `wheel-diagnostic-j` completed 15 selected world/owner/wheel scenes and exited
  zero without timeout. All native key transitions and openings passed; three
  selection assertions failed (release selection, repeated session and untouched
  center). Recorded captures show a different hovered segment from the intended
  synthetic pointer. Diagnostic `k` adds fixture-scoped desktop pointer isolation
  while preserving explicit WebOSR input and normal non-fixture input. It still
  needs a completed passing runtime result and does not validate delivery.
- `wheel-diagnostic-k` passed 13 of 15 selected scenes, including Danger release
  and untouched-center release. After Escape, the trace shows `activate` followed
  by the old `INFO,false` callback while the new host is already active. The old
  cleanup closes the new session. Candidate `l` waits across two animation frames
  plus deferred timer tasks after DOM removal to allow deferred cleanup before
  reactivation. This barrier remains a hypothesis until verified at runtime.
  The frozen hook binding is `m=D7()`; `D7()` exports React 18.3.1. The bundled
  scheduler selects `setImmediate`, `MessageChannel` or a timer. The earlier source
  comment attributing animation-frame scheduling to Preact was incorrect.
- The real-WebOSR offscreen diagnostic reproduces the remaining `l` race without
  Minecraft. `build/0.2.7-wheel-l-offscreen-drain-d.log` shows sessions 0–5 passing,
  then session 6's `INFO,false` arriving after the drain barrier (`atBarrier=6`,
  `after=7`). The transport reports `polling`. Earlier `a`/`b` attempts omitted
  polling dispatch in the test harness and do not diagnose production behavior;
  `c` added the same polling dispatch used by `MenuController` and also failed.
  The next source revision keeps advancing WebOSR and servicing commands while
  waiting for `renderhudBridge.pendingCount` to reach zero after DOM removal and
  deferred browser tasks. A 48-session regression extracts the actual drain
  JavaScript from `MenuController` and checks native pointer selection, callback
  ownership, completion ordering and late duplicates. Revision `m` passed all
  48 sessions and exited zero (`build/0.2.7-wheel-m-offscreen-drain.log` and
  `build/wheel-drain-offscreen/result.json`). Its results remain separate from
  GLFW/game/framebuffer acceptance and require a new built artifact.

The wheel no-selection case keeps the cursor at its initial center without a
native movement event. The original `fullScreenHover` hit areas include the
center and the frozen component retains its last selected segment after leaving
it. Synthesizing a center move on every render would therefore select a segment.
The host consumes a held key through Escape/click until its physical release,
and drains actual component removal plus deferred browser tasks on re-entry.

Selected suites require `finished=true`, `assertionsPassed=true`, exit zero,
no timeout, restored owners/files/fixtures and matching runtime/process/JAR hashes.
Their global `passed` can remain false because unrelated catalog providers are
unavailable. Use `tools/chat-pack-navigation-runtime/verify.py` to independently
recount saved PNG samples and waypoint disk dimensions after a completed run.

Final delivery also requires the current candidate's full visual/settings/native
GUI suites, production transform/full smoke, archive verification and guarded
installer fixtures. Preserve Prism configuration bytes and unrelated mods,
including the user's Laby installation. Earlier sessions recorded
`laby-gui-fabric-1.21.4-0.2.0.jar` with SHA-256
`ee0950d27d011caf541a35ab4a35af0bb118c17b654d7f9952c0572bb5d42845`.
The read-only preflight for `m` found that JAR already absent; no Laby JAR was
removed or restored by this task. `build/0.2.7-prism-preserved-state-before-m.json`
records the current 47 mod files and 717 configuration/instance/options files.
The installer must preserve the actual current state, including changes made
outside this workspace, rather than recreate the older inventory.
Do not terminate another Minecraft process or bypass the installer's running-game
guard.

## Local cosmetic recovery and integration

The frozen original Locker now has offline cosmetics/outfits providers and atomic
wardrobe persistence. The home Locker button retains the original icon and route.
The inventory contains 5,860 records in 20 categories: 5,856 complete resource sets
and four explicitly partial products. Original assets and lossless PNG derivatives
are frozen separately from renderer support. The catalog SHA-256 is
`13dbc94f32ab20f7024e349ee653be515f0e50f13d55c5401206dca4d26787cd`;
the asset `SHA256SUMS` SHA-256 is
`86256ce45e361f04d066f038802baaacefb698f4495c78a8352ee988d31f8159`.

Completed checks before production renderer acceptance:

- `build/locker-integration-check-20261210-e/result.json`: 28 real-WebOSR
  assertions, including native pointer equip/unequip and reopen persistence for
  9433 Lunar Purple, 7249 Purple Shoes, 5650 Earmuffs (Purple),
  5596 Small Particles (Purple), and 5594 Flame Hands (Purple). This isolated UI
  harness acknowledges void model callbacks but supplies no model images or
  readiness events. It establishes UI/persistence only.
- `build/native-image-source-20261210-c/result.json`: 11 original image-source
  pixel/lifecycle assertions, including BGRA row order, CSS Y flip, resize,
  update, disposal/recreation, translucent premultiplied pixels and transparency.
- `build/locker-root-checks-20261210-a/result.json`: 35 passing focused JUnit
  tests for model callback transport, bootstrap, image-source headers and buffers.
- `build/locker-options-check/result.json`: 55,560 provider/persistence checks.
  Recovered option IDs map to the actual metadata fields, including persisted
  false booleans and independent outfit values. Height sliders use retained
  original bounds. No account or Plus entitlement is asserted.
- `build/cosmetics-integrated-main-20261210-a.log`: integrated `compileJava`
  passed with the recovered catalog, wardrobe, cloth, Molang/model and BOBJ APIs.
- `build/cosmetic-atlas-check/result.json`: the production frame-layout/timing
  decoder passed 105,983 checks over all 6,493 recorded PNG textures and 2,394
  original `.mcmeta` files. There are 6,492 valid layouts. The 493 atlases larger
  than 4,096 pixels reduce to frames at most 2,048 by 3,264, with no individual
  frame larger than 4,096. Original product 5381 remains explicitly unsupported:
  its 80 by 160 atlas declares 64 by 64 cells. This check uses recorded PNG
  dimensions and hash-verified metadata; native upload still requires gameplay
  evidence.

Portable recovery has separate provenance/corpus reports under `docs/cosmetics`
at the repository root. Cloth trajectories/meshes were compared with original
bytecode. GEO/OBJ/animation decoders have zero corpus decode failures. BOBJ
compiled attributes/channel samples match original execution; IK remains
unsupported. These results do not establish native rendering fidelity.

The rigid cloak/wings handoff in `../../../../docs/cosmetics/RIGID-API.md`
adds the default non-cloth path for 9433 without changing its metadata. Its
4,378 API/resource assertions and 108,763 bytecode comparisons establish the
documented modern geometry and math. Concrete helper geometry comes from a
supplemental installed bridge and Minecraft 1.21.4; equivalence to unidentified
concrete implementations in the primary original JAR is unproved. Native
dispatch, attachments and actual screenshots remain separate acceptance work.

The portable particle package decoded and exercised all 79 imported schemes in
both null-world and world contexts, passing 2,228,751 corpus assertions and
244,196,596 original-bytecode assertions. Fifteen require actual native world
identities, loaded-state checks and ordered collision boxes through `WorldQuery`;
64 do not require a query. Original collision math preserves its same-object
world early return. The native renderer must preserve tick/render/post-phase
ordering and provide actual owner/camera state. Live morph first-attachment
history and native scheduling remain separate integration work. Products 5596
and 5594 declare no Bedrock particle attachments; their effects use Gecko
models/animations. See
`src/main/java/dev/renderhud/cosmetics/particle/PARTICLE-API.md` for the phase
contract and native query requirements.

The refreshed Gecko runtime inventory is preserved under
`../../../../docs/cosmetics/runs/helpers-queues-20261210-r1/` and independently
reconciled against the raw catalog. All 1,516 products are accounted for: 1,394
execute complete controllers and 1,393 also pass every isolated declared-state
probe under the documented synthetic inputs. There are 51 runtime blocks, one
definition block and 70 companion-simulation blocks. Product 5551 passes its
effective complete controller but fails an isolated replaced declaration, so
the unsupported index contains 123 IDs. Only 694 products pass the minimal
GUI/wide probe; the other 700 complete-controller successes require additional
inputs. These counts establish portable execution coverage, not native input
sufficiency, naturally reachable states or visual correspondence.

The preserved pre-helper baseline remains byte-identical at
`../../../../docs/cosmetics/baselines/before-helper-resource-recovery/`:
1,255 complete-controller successes and 261 blocked products. Exact resource
helper recovery and queue support gained 139 complete-controller successes with
zero regressions. All 53 helper definitions are preserved, 51 bodies execute,
and two still require writes to caller-owned context. The refreshed report
SHA-256 is `fe33d92a8f2ae9c429c771b85d5a49b08f659617f73dcacd68416a7869770844`.
It records 21,733 compiled expressions, 2,216,766 passing evaluations and
191,784 passing runtime frames, with unsupported construction counted separately.
Focused checks still match current sources: 109 decoder, 203 runtime and
1,542 actual-asset assertions. See
`../../../../docs/cosmetics/RUNTIME-HANDOFF.md` for native inputs and boundaries.
Fairy Dust 9824 uses source easing `catmullrom`; an empty adapter diagnostic
previously concealed that name. The primary original loader discards the
affected channels. No interpolation substitute has been introduced.

The indexed handoff accounts for all 1,379 entries and 270 OBJ resources with
11,320 corpus/resource and 568,205 original-bytecode assertions. The original
retained indexes are sparse; procedural placement comes from the supplemental
installed client and is explicitly labeled `SUPPLEMENTAL_SPARSE`. Main-JAR
per-entry expanded-transform equivalence remains unestablished. See
`../../../../docs/cosmetics/INDEXED-API.md` for the native attachment/condition
contract, coordinate units and arithmetic operation order.

Root integration uses the original `IMGSRC-V1` / `TexturedImageSource` channel;
the native renderer owns depth-tested framebuffers and forwards them into the
existing React widgets. `tools/cosmetics/Build-LockerPlan.cjs` generates a native
pointer/keyboard plan that records all five items, source buffers and Minecraft
framebuffer screenshots. `tools/cosmetics/verify-locker.py` independently checks
the saved source pixels against the actual image widgets. The opt-in
`renderhud.cosmeticWorldEvidence=true` suite contributes `cosmetics-world-`
scenes for the ordinary third-person native player feature, with exact wardrobe,
global settings, camera/options and server equipment restoration. Its 20 cosmetic
observations include rigid and cloth 9433, plus actual elytra equipment with
cloak texture disabled, enabled and unequipped. Six generated verifier fixtures
pass, including rejection of inverted/frozen Locker sources, cosmetics retained
after unequip, and cloak textures retained when the elytra option is disabled.
These fixtures exercise the independent analyzers only. The new
graphical suites still require completed runs on a fresh packaged artifact.

Artifact hashing in the runtime evidence runners now streams the JAR through
a bounded buffer; the complete local asset bundle is never copied into a single
byte array solely to identify the loaded artifact. The first integrated client
compilation was interrupted by a server restart and loss of access to the project
drive. Its receipt is not a passing compilation; validation continues under a
fresh log after the drive became available.

`build/cosmetics-integrated-client-20261210-c.log` and
`build/cosmetics-focused-20261210-d.log` record passing integrated main/client
compilation. Their overall runs failed at test compilation: first the original
particle oracle needed its existing standalone vecmath dependency on the test
compile classpath; then indexed oracle sources changed after main compilation.
The test-only dependency is now explicit. Neither failed run supplies a complete
passing native/test receipt. Workers were asked to pause source mutations for the
next coherent candidate build. A second server restart occurred after these completed
builds, without interrupting an active Gradle process.

The frozen portable snapshot subsequently passed integrated `compileJava` in
`build/cosmetics-frozen-main-20261210-e.log`. The native worker completed its
limited indexed-placement and queue-program changes and froze native Java again;
its isolated checks passed 4,184 resource and 5,966 geometry/adapter assertions.
`build/cosmetics-frozen-client-20261210-f.log` then passed integrated
`compileClientJava` with main compilation up to date. The complete test build,
packaged candidate and executed mixin/GL acceptance remain separate checks.
World restoration readiness
now waits for all captured equipment slots on the actual client after the server
task completes, before comparing configuration, options and equipment.

`build/cosmetics-frozen-distribution-20261210-g.log` records the first full-bundle
packaging failure: `remapJar` exhausted the former 2 GiB Gradle heap. Main/client
compilation remained up to date, but no passing distribution receipt was produced.
The build heap is now 6 GiB for remapping the retained 1.7 GB offline resource
corpus. Assets, production code and validation requirements are unchanged; a
fresh packaging/check run must establish the resulting artifact.

A subsequent read-only native audit identified two pre-acceptance preview
blockers: ordinary entity layers bind Minecraft's main framebuffer during
submission, and raw VAO restoration leaves `BufferRenderer`'s binding cache
stale between consecutive targets. The native worker has a limited exception
to correct those two paths and then freeze again. Packaging run `h` started
before these fixes; even if its distribution audit passes, its artifact cannot
be used as the final graphical candidate.

Run `h` completed successfully in
`build/cosmetics-frozen-distribution-20261210-h.log`: 1,698,142,934 bytes,
SHA-256 `72bea63a82e9c80a42f7839c05ab5bb2abe12d7fd7cfe2f59f28d4b56911e392`.
The actual remapped JAR contains the byte-exact catalog/inventory and all
13,773 original plus 6,493 decoded files (1,737,528,051 uncompressed bytes),
15 registered mixin configs/refmaps and 162 mixin classes. The original 954
embedded runtime files, 220 browser icons, 48 panorama faces and recovered
shader assets also passed distribution checks. This establishes full-bundle
packaging with the 6 GiB heap; the pre-fix preview limitations above still apply.

The two preview fixes are now complete and native Java is frozen again.
`CosmeticPreviewBuffers` supplies per-preview framebuffer target callbacks for
native skin, loadouts and every cosmetic mesh adapter, including intermediate
texture flushes. Ordinary wear retains vanilla layers. `PreviewRenderState`
uses the public `BufferRenderer.resetCurrentVertexBuffer()` on entry and before
raw VAO restoration. No mixin/config or host API change was required. Fresh
isolated checks passed 4,184 resource, 5,966 geometry, 24 model-contract and
47 compiled-routing/cached-API assertions. These are static/isolated checks,
not executed GL evidence. Root's full `cosmetics-20261210-i` check run follows
this freeze; acceptance requires its own finished receipt and artifact hash.

The `cosmetics-20261210-i` run passed integrated main/client/test compilation,
all native adapter checks, 58,576 catalog checks and 105,983 atlas checks. JUnit
then failed before executing tests: discovery inspects the standalone particle
oracle's public signatures, which reference `javax.vecmath.Tuple3d`. The local
vecmath JAR was compile-only, so its test-runtime types were missing. It is now
a test-only implementation dependency, without adding production dependencies
or skipping test discovery. Run `i` remains failed; a fresh tag is required.

`cosmetics-20261210-j` completed the full offline candidate checks. Its JAR is
1,698,147,938 bytes, SHA-256
`ab744f71770e36aa7a908fc755458a652ced116fbaa3b808be17f7790f953afc`.
`build/0.2.7-cosmetics-20261210-j-offline-checks.json` binds the passing
compilation, adapters, catalog/atlas, distribution, project checks, original
WebOSR lifecycle checks, Node tests and pixel-verifier fixtures to unchanged
Java/build/mixin sources. JUnit reports 79 suites, 867 cases, zero failures,
zero errors and one skip. A byte-verified candidate copy, passing receipt/log
and JUnit XML files are preserved under
`build/candidate-snapshots/cosmetics-20261210-j/`.
The matching offline receipt, log and JUnit XML reports are also retained for
source control under `evidence/cosmetics-20261210-j/` beside this document.
Its `workspace-source.zip` preserves 1,491 source/resource/tool files; every
archived entry was independently rehashed against the source, including all
source identities pinned by the offline receipt. The separate source manifest
does not claim runtime acceptance. Original/decoded cosmetic bytes remain in
the frozen JAR rather than being duplicated in the source ZIP.

The next graphical preflight found Minecraft PID 21924, creation time
`2026-12-10T23:31:29.989969+03:00`. No Locker/world test client was launched
and Prism was not modified. The candidate remains offline-validated only;
use the frozen copy and its matching receipt when the running-game guard clears.

## Continue exact-artifact runtime verification

Cosmetics development now changes this workspace. The `m` receipts apply only
to the hash above; a rebuilt JAR requires a new offline receipt and a new run tag.
Keep the interrupted `m-final` settings directory intact. From `fabric-mod`, use
the new candidate's matching paths and hash after the running game is closed:

```powershell
./tools/native-gui-delivery/Check-Candidate.ps1 -RunTag <new-candidate>
$checks = Get-Content build/0.2.7-<new-candidate>-offline-checks.json -Raw | ConvertFrom-Json
./tools/native-gui-delivery/Validate-Candidate.ps1 `
  -Artifact build/libs/render-hud-0.2.7.jar `
  -ExpectedSha256 $checks.artifactSha256 `
  -OfflineChecks build/0.2.7-<new-candidate>-offline-checks.json -RunTag <new-run-tag>
```

The script checks the running-game guard before each launch and executes one
client at a time. It stops on failed scenes or independent verification, preserves
all diagnostics, and skips only completed passing stages with matching artifact
and process receipts on re-entry. Failed or interrupted stages require inspection
and a new run tag. Final archive files are rehashed before `validation.json` is
written. The script does not install into Prism; installation still requires the
six installer fixtures and the existing guarded installer after all evidence
has been reviewed. The installer checks the selected previous JAR's actual
`fabric.mod.json` identity as well as duplicate identities; an unrelated mod
whose filename matches `render-hud-*.jar` is rejected before any backup or
active-mod change. The added fixture and exact-artifact installation remain
pending for the new candidate. All six fixtures passed against the preserved
0.2.6 JAR and its matching native/transform receipts in
`build/installer-fixtures-4a96d5c15d5a4a1c97a002311656aea5/result.json`;
`build/installer-identity-fixtures-20261210-a.log` records the run. This verifies
installer behavior on synthetic instances, without touching the real Prism
target or establishing installation acceptance for a rebuilt 0.2.7 JAR.
