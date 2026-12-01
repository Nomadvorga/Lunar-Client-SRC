# One-to-one release gates: Fabric 1.21.4 versus `lunarVersion2.22.6-2622`

Status: audit of the evidence present in this repository on 2026-10-18. This is
the release checklist for an **installable, fully working Lunar-like Fabric
1.21.4 JAR**. It is not a parity certificate and it does not promote a source
declaration, static trace, constructor match, pure model, settings adapter, or
test helper into a runtime module.

## Decision rule

The claim under review has two independent parts:

1. **Installable port:** a remapped Fabric 1.21.4 artifact starts in the stated
   supported environment, exposes only implemented capabilities, persists them,
   and survives the required input/render/resource checks.
2. **One-to-one behavior:** the same observable behavior, defaults, gates,
   layout, input, persistence, resources, platform behavior, and services as
   the supplied Lunar version, demonstrated against the original rather than
   inferred from its decompilation.

Every gate below must have a named artifact, exact environment, reproducible
procedure, and result. `OFFLINE` means it can be checked without network,
private configuration, or execution of the original client. `PORT-RUNTIME`
requires the Fabric port and a real Minecraft framebuffer/input path.
`ORIGINAL-COMPARE` requires an executable/reference original client or an
equivalent captured original session. An unavailable original client,
framebuffer, service, or version comparison is an open gate; it is not a pass.

Counts below are inventory/evidence counts only. They are not percentages,
coverage claims, or equivalence scores. Test assertion counts are not parity
evidence.

## Current audit baseline

- `docs/generated/module-options.json` records 92 source modules and 1,270
  option declarations; 29 default expressions are absent and intentionally not
  inferred. The source inventory is not a runtime registry.
- `src/main/java/dev/renderhud/menu/LocalModuleRegistry.java` now exposes FPS,
  Coordinates, Clock, Memory, Day Counter, Armor Status, Playtime, F3 Display and
  Direction HUD and Time Changer to the native-only capability browser. These local modules have
  renderers, persistence, toggles and native settings pages; web settings routes, full editors and
  dedicated in-world framebuffer smoke remain withheld.
- `docs/generated/deobfuscation-links/module-coverage.csv` retains all 92 rows,
  with 89 exact constructor links and three unmatched IDs (`neu`, `sba`,
  `uhc-overlay`); its `behavioralReviewCompleted` field remains false. A
  constructor operand is not activation, rendering, persistence, or parity.
- The generated HUD-offset evidence reports 28 candidates with placement facts,
  61 without placement facts in scope, and three unmatched rows. Numeric facts
  and selected F3/Direction/Armor recovery are not implemented HUDs.
- The repository documents a Windows production smoke for the 0.2.3 artifact,
  but it is menu/native-settings evidence. It does not close the in-world HUD,
  original-editor, original-framebuffer, service, Linux/macOS, or all-module
  gates.

## Six required release areas

### 1. Scale, transform, and high-DPI behavior

**Deliverable proof required**

- Reproduce the original raw and resolved scale modes, including AUTO/OFF/MODS/
  ALL, startup state, version and screen predicates, integer DPI ratio, float
  truncation, absent/nonfinite resolution behavior, and compensation hooks.
- Demonstrate the original scaled-resolution constructor/cache lifecycle, refresh
  ordering, settings callbacks, global render transform, mouse/input transform,
  and the same decisions at the supported window sizes and GUI scales.
- Compare paired original and port framebuffers for scale, anchor, text origin,
  background, border, and hit coordinates; record the exact window, GUI scale,
  DPI, resource pack, fonts, and settings.

**Offline implementation/test gate**

- Keep the pure arithmetic model and adapter tests for the recovered branches,
  rejected inputs, float/int boundaries, matrix order, and position-grid
  behavior. Run the repository's offline test command and retain its report.
- Inspect the built JAR for the intended adapter, mappings/refmap, and config
  schema. These checks can prove the port contract and packaging only.

**Current result and blocker**

`docs/deobfuscation/HUD-SCALE.md` records that runtime persists/resolves AUTO and
high-DPI settings, refreshes its own resolution cache, and uses the resolved
position grid. Production renderers pass `compensateGlobalScale=false`, so the
canvas does not apply the recovered global transform. Native cache/callback
parity and original framebuffer comparison remain open; the implemented adapter
does not close one-to-one scale parity.

### 2. Editor, drag, snap, reanchor, and save

**Deliverable proof required**

- Exercise the real editor entry path and frame lifecycle, not a detached helper:
  hover, selection, left/right/both-button drag, group selection, grab offsets,
  asymmetric viewport corrections, center snap, peer snap order/tolerance,
  keyboard movement, undo/redo, corner resize, release reanchor, quick-right
  behavior, and all relevant module children.
- Prove the exact persistence trigger, profile/file destination, merge behavior,
  reload behavior, migration, and failure handling with a disposable fixture.
- Repeat the same interaction trace in the original and port, including the
  framebuffer and saved state. Do not substitute a port-specific F9 UX for the
  original editor route.

**Offline implementation/test gate**

- Test any owned port editor implementation with boundary fixtures for mixed
  coordinate spaces, strict versus inclusive thresholds, negative/off-screen
  offsets, reanchor casts, serialization, reload, and failed writes.
- Verify that a module is not advertised as editor-ready until its real renderer,
  child movers, settings, and persistence are connected. Static formula tests
  may support this gate but cannot close the runtime gate.

**Current result and blocker**

`docs/deobfuscation/HUD-EDITOR.md` records the original static drag/snap/save
route. The port now has a focused native FPS editor adapter for grab-time
offsets, asymmetric edge correction, strict center/peer snap, release reanchor,
and quick-right reset. This does not close the full gate: original activation,
input delivery, framebuffer equivalence, filesystem success, group selection,
keyboard/undo/resize behavior, and child-module persistence remain unobserved.

### 3. Coordinates module

**Deliverable proof required**

- Implement and test all 11 source options, exact defaults/ranges/reset and
  persistence, with source-versus-port differences recorded. Prove enabled and
  show-while-typing behavior, copy-coordinates input, decimal formatting,
  horizontal/vertical row order and spacing, background/border, scale, and
  individual-child movement.
- Feed real X/Z player position, Y bounding-box minimum, direction/yaw, C/debug
  count, biome, and marker/waypoint dependencies. If a provider is unsupported,
  the UI must expose it as unavailable rather than emit a fabricated value.
- Exercise the native browser/settings route, editor placement, in-world render,
  config round trip, and a real GL framebuffer scenario in the installed JAR.
  Compare the corresponding original scenario when available.

**Offline implementation/test gate**

- Retain model tests for typed lookup/copy/update/reset, numeric bounds, ARGB/
  HSV/opacity conversion, source formatting, and config round trips. Test real
  renderer layout with deterministic Minecraft-state fixtures and explicit
  unavailable-provider behavior.
- Keep modules absent from the browser until their renderer, settings page,
  persistence, and advertised editor contract are all connected and tested
  together. Coordinates is intentionally native-only: its browser card does not
  claim a web settings route or full editor.

**Current result and blocker**

The repository documents source-derived local HUDs, tested detached settings
models, and native cards/settings pages for Coordinates, Clock, Memory, Day
Counter, Armor Status, Playtime, F3 Display, Direction HUD and Time Changer. C and some
Biome/marker providers remain optional, the full web editors are absent,
individual child movement remains separate, and dedicated in-world framebuffer
smoke is still open. These modules are complete only for the
advertised native-local capabilities, not for full original Lunar parity.

### 4. Complete module set and capability registry

**Deliverable proof required**

- For every claimed source module, provide a real local implementation of its
  render/tick/input/network behavior, settings, enable/disable/reset lifecycle,
  child modules, feature/version/server gates, dependencies, resources, and
  config read/write/migration. Exercise both normal and unavailable dependency
  paths.
- Reconcile every source option and default, including the 29 declarations with
  no explicit default expression. A missing source default stays unknown until
  separately proven; it may not be filled by analogy.
- Make the browser registry a capability registry: only a module with a real
  renderer, settings, state, persistence, and required providers receives a
  card. Every advertised card must be exercised through the installed JAR.
- If the deliverable claims the full Lunar-like set, the evidence ledger must
  account for all 92 source IDs, including unmatched IDs, rather than silently
  dropping them or presenting placeholders.

**Offline implementation/test gate**

- Validate the source inventory, exact option nodes/types/expressions, config
  schemas, registry entries, resource packaging, and deterministic unit/model
  tests. Run focused module tests and the single offline project test command.
- Mark source-only, candidate, model-only, and unavailable entries separately
  from `LOCAL_RUNTIME_READY`; do not turn generated coverage rows into cards.

**Current result and blocker**

FPS, native-only Coordinates, Clock, Memory, Day Counter, Armor Status, Playtime,
F3 Display, Direction HUD and Time Changer are in `LocalModuleRegistry`. The source inventory,
native constructor links, placement candidates, and static geometry do not prove
additional local implementations. The remaining modules therefore block a full-set one-to-one release,
independently of the successful FPS production smoke.

### 5. Deobfuscation and behavioral evidence

**Deliverable proof required**

For each module and shared path, close the six evidence categories listed in
`docs/deobfuscation/README.md:149-162`:

1. actual registration, creation paths, feature/version/server gates;
2. native state, defaults, all options, and options absent from Apollo;
3. enable/disable/reset/close, listeners, cleanup, and child propagation;
4. render/tick/input/network call sites, callback targets, and execution guards;
5. read/write/migration behavior and distinctions among user, server, and replay
   state;
6. bytecode checks for ambiguous or syntax-error decompilation regions.

Also close dynamic event/resource argument flow, annotation/default boundaries,
reflection/virtual dispatch, unresolved owners, and the distinction between
static linkage and runtime reachability. Record the exact source/JAR hash and
preserve unresolved rows.

**Offline implementation/test gate**

- Run the eight JDK-only deobfuscation self-tests and deterministic generated
  output checks against fixtures or supplied read-only inputs. Verify exact
  owner/name/descriptor joins, duplicate/unmatched handling, source hashes, and
  report reproducibility without loading target classes.
- Use these results to guide implementation and review; never label a static
  alias, lambda handle, event link, or constructor match as executed behavior.

**Current result and blocker**

The supplied JAR has a documented complete class-file index, but readable-source
parsing retains 48 files with syntax errors; the generated evidence retains
unmatched owners, unresolved dynamic targets/argument paths, and static-only
event/resource links. The module coverage flag is false for behavioral review.
The deobfuscation pass is valuable evidence, not completed behavioral recovery.

### 6. Common systems and shared runtime contracts

**Deliverable proof required**

- Prove module-manager registration/gates, lifecycle stages, effective enabled
  state, parent/child propagation, subscription activation/deactivation and
  listener identity/removal.
- Prove event-bus priority, exact event-class dispatch, reentrant queue behavior,
  cancellation paths, thread guards, dynamic event resources, and callback
  delivery in the Fabric port.
- Prove config read/write/merge/migration/error behavior, profile scope, replay
  differences, keybind modifier order/context guards, screen context, and
  resource/native lifecycle. Compare observable results with the original.
- Prove all provider/backend boundaries: Minecraft state, WebOSR/Ultralight,
  native libraries, clipboard, audio, filesystem, server payloads, accounts,
  profiles, store, and other Lunar services.

**Offline implementation/test gate**

- Test the port's own lifecycle, event, config, input, bridge, cache, resource,
  and failure contracts with offline fixtures. Keep original-system assumptions
  explicit in the fixture names and expected results.
- Run packaging checks for entrypoint/refmap, embedded resources, native lookup,
  font upload/disposal, and honest unavailable-service responses.

**Current result and blocker**

`CORE-SYSTEMS.md` is a reviewed static description of selected original paths;
it states that the original classes were not executed and that Fabric stores are
not byte-for-byte original persistence. The port uses a new Fabric bridge and
does not provide Lunar profiles, account/store/service behavior. Static common
system evidence and bridge tests do not establish original activation or service
equivalence.

## Source-versus-port gap ledger

| Contract | Source evidence | Current port evidence | Gate needed before one-to-one sign-off |
| --- | --- | --- | --- |
| Defaults | 92 modules / 1,270 declarations; 29 default expressions absent | FPS port has a documented enabled-by-default usability choice although source `enabled` is false; Coordinates is source-derived and partial | Per-option source/default ledger, unknowns preserved, first-run and reset comparison in both clients |
| FPS option shape | Source inventory has 16 FPS options; port adds local position state and documents 18 persisted FPS fields | Native FPS settings production-smoked; not evidence that every original version/profile route is identical | Compare option ordering, visibility, values, reset, save, default profile, and all source/native differences |
| Scale policy | Original raw AUTO/resolved mode, high-DPI and cached scaled resolution are documented | Explicit Minecraft GUI factor/grid adapter; original lifecycle is not wired | Original/port transform trace and paired framebuffers across the supported matrix |
| Editor state | Original has mixed coordinate reads, drag/snap/reanchor/history/save route | F9 is a local service editor; no original helper/runtime port | Real original and port interaction trace plus persisted-state and framebuffer comparison |
| Platform | Supplied native libraries support Windows x86-64 only; Linux/macOS fallback behavior is documented | Java artifact is portable, native GUI runtime is not | Declare a supported platform matrix and smoke every claimed platform; do not infer native parity from Java compilation |
| Fabric/Minecraft versions | Project is Fabric 1.21.4; build and production evidence use different documented Loader versions (0.16.10 and 0.19.5) | Production smoke is a port launch check, not Lunar version equivalence | Pin and test the exact supported Loader/Fabric/API/JDK matrix; separately identify any behavior requiring the original client version |
| Fonts | Native GUI uses supplied Roboto TTF/atlas path; FPS HUD uses Minecraft font | Packaging and upload are tested for the native GUI; FPS font and resource-pack effects remain distinct | Same font files, glyph range, metrics, scale, antialiasing and resource pack in paired framebuffer comparison |
| Graphics/resources | Original paths include native icons, TTFs, panorama and web assets | Distribution docs report embedded runtime/resources and byte-exact web JS/CSS; fallback paths remain behaviorally different | Verify the installed JAR contents, extraction/hash behavior, resource resolution and visual outputs on every claimed platform |
| Web/backend | Canonical JS/CSS is local; bridge is a new Fabric integration | Network Lunar services, profiles, account/store operations, source maps/cache identity, and private payloads are unavailable | Either obtain permitted original service/reference evidence or mark those capabilities unavailable; never simulate success |
| Providers | Modules depend on Minecraft, server, replay, marker, biome, audio, external-process and other providers | Only local providers actually connected may be exposed | Per-module provider contract, unavailable-state behavior, and original/port scenario evidence |

## What may be closed offline, and what cannot be closed here

### Offline implementation and test gates

These are valid repository gates when their actual reports are retained:

- source-inventory schema/count/determinism checks, with missing defaults left
  explicit;
- deobfuscation fixture/self-tests, exact descriptor joins, input/output hashes,
  and unresolved-boundary reports;
- pure model and adapter tests for scale, placement, options, config, layout,
  event/bridge wire types, cache integrity, and failure paths;
- JAR distribution checks for Fabric entrypoint, mixin/refmap, version metadata,
  embedded web/resources/fonts, and no unimplemented module cards;
- real port-runtime smoke for every capability actually advertised, including
  in-world HUD and editor scenarios once those are implemented.

These gates prove implementation and reproducibility of the port. They do not
prove that the original made the same choice.

### Unavailable equivalence gates

The following require evidence not present in this audit and cannot be replaced
by offline assertions:

- original-client execution and paired original-vs-port framebuffer/pixel-diff;
- original editor activation, input delivery, frame ordering, file write and
  reload under the same profile;
- original service/account/profile/store/backend behavior and server payloads;
- exact native behavior on platforms whose original libraries are unavailable;
- equivalence across original-client version, Fabric/Minecraft version, loader,
  GUI scale, high-DPI mode, resource pack, font, and profile combinations;
- behavior hidden by unresolved dispatch, reflection, syntax-error recovery,
  external providers, private configuration, or unavailable runtime services.

An offline test suite may be required for the port but cannot close any of these
equivalence gates. A successful menu smoke or a real port framebuffer is not an
original framebuffer comparison.

## Release sign-off checklist

Release is blocked until every applicable item has a linked artifact and an
environment/result record:

- [ ] The supported Fabric 1.21.4 installation matrix is pinned and tested with
      the exact JAR, loader, API, JDK, OS, GUI scale, and native resources.
- [ ] The capability registry contains no source-only, model-only, helper-only,
      or unavailable module as a working module.
- [ ] All claimed modules have completed per-module lifecycle, provider,
      renderer/input, settings/default, persistence, resource, and failure gates.
- [ ] Scale and editor gates are closed in the real installed client, including
      the original comparison where one-to-one is claimed.
- [ ] Coordinates has a real browser/settings/editor/in-world path, or is clearly
      excluded from the claimed feature set; the partial model is not counted.
- [ ] Deobfuscation reports retain unresolved boundaries and no static evidence
      is presented as runtime execution.
- [ ] Common systems and backend/platform behavior are tested or explicitly
      unavailable; no service success is fabricated.
- [ ] Offline tests, distribution checks, port-runtime evidence, and original-
      equivalence evidence are reported as separate results.

## Checks performed for this audit

Read-only inspection covered `README.md`, `docs/FIDELITY.md`,
`docs/VALIDATION.md`, `docs/MODULE-DEOBFUSCATION.md`,
`docs/NATIVE-GUI-EVIDENCE.md`, `docs/deobfuscation/README.md`,
`CORE-SYSTEMS.md`, `HUD-SCALE.md`, `HUD-EDITOR.md`,
`HUD-MODULE-OFFSETS.md`, the generated module-options JSON/CSV, both generated
  module-coverage CSVs, and `LocalModuleRegistry.java`. I compared their stated
  counts, statuses, implementation boundary, and release claims; the registry
  source now shows FPS plus the explicitly native-only Coordinates capability.
  No Gradle,
network, dependency installation, private configuration, original-class
execution, target-client execution, Git operation, or other file edit was
performed by this audit.
