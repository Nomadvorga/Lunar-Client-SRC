# Real-client module evidence harness

This is an opt-in Fabric 1.21.4 walkthrough of actual native screens and a real integrated-server world. It captures the game framebuffer and writes assertions, image hashes, state provenance and coverage blockers. It does not render screenshots itself, use WebOSR, or establish equivalence to the original Lunar runtime or original pixels.

Implementation is confined to `dev.renderhud.deobfuscated.evidence`, `dev.renderhud.inventorypack.evidence`, and `tools/inventory-pack-smoke`. The coordinator owns final compilation, startup wiring and client execution. This worker has not run Gradle or Minecraft, and has produced no runtime screenshots. Standalone compiler and coverage checks are described below.

## Startup integration

After the Inventory runtime, native Inventory hooks, Pack adapter and existing RenderHudClient have initialized, add this call in the owning client initializer:

```java
dev.renderhud.inventorypack.evidence.InventoryPackEvidence.install();
```

The call is idempotent and registers `END_CLIENT_TICK` only when an opt-in flag is enabled. The equivalent core entry is `dev.renderhud.deobfuscated.evidence.ModuleEvidence.install()`. A caller that already owns the tick registration may instead invoke `InventoryPackEvidence.tick(MinecraftClient)` each end tick; choose one integration route.

The harness does not install sibling runtimes or mixins. The initializer must already install InventoryHooks, InventoryPackHud and FabricPackOrganizerScreen/VanillaPackOrganizerAdapter and register their mixin configurations. No new Fabric entrypoint is declared by the harness.

## Properties

| JVM property | Default | Meaning |
| --- | --- | --- |
| `renderhud.moduleEvidence` | `false` | Enable the whole native walkthrough. |
| `renderhud.inventoryPackEvidence` | `false` | Alias; currently runs the same whole walkthrough. |
| `renderhud.evidence.output` | `<gameDir>/module-evidence/<timestamp>-<id>` | Output directory. An existing `result.json` is refused. Use a fresh dedicated launch. |
| `renderhud.evidence.catalog` | unset | Absolute path to `docs/deobfuscated-modules/SOURCE-CATALOG.json`. Missing catalog becomes a coverage blocker. |
| `renderhud.evidence.membership` | unset | Absolute path to `tools/inventory-pack/MODULE-MEMBERSHIP.json`. Its 85 accepted imports define required coverage; excluded catalog rows remain informational. Missing membership becomes a blocker. |
| `renderhud.evidence.artifactSha256` | unset | Optional expected installing JAR hash. The harness independently hashes the loaded Fabric mod origin and refuses a mismatch. |
| `renderhud.evidence.timeoutSeconds` | `480` | Overall deadline, range 60–1800 seconds. |
| `renderhud.evidence.sceneTimeoutSeconds` | `20` | Each scene's deadline, range 3–120 seconds. |
| `renderhud.evidence.settleMillis` | `1200` | Minimum stable ready time before capture, range 250–10000 ms, with at least four ready ticks. |

Remove `-Drenderhud.gameSmoke=true`: the old MenuSmoke also controls screens and stops the client. Simultaneous activation is rejected.

Use a dedicated disposable game directory. The harness creates a new world and writes deliberate configuration changes and two metadata-only pack fixtures there. It refuses to seed an already joined world. It never deletes existing worlds or fixture pack directories.

## Coordinator launch

The supplied PowerShell 7 helper consumes a **previously provisioned** production `tools/production-smoke/.../launch.args`, including its existing classpath, assets and Fabric API. It performs no Gradle build, downloads, or baseline launch. A valid baseline is a prerequisite; the helper reports missing or relocated paths before starting the game.

After wiring the hook and building the installing/remapped JAR, run from `fabric-mod`:

```powershell
pwsh -File tools/inventory-pack-smoke/Invoke-Evidence.ps1 `
  -Java 'C:/path/to/jdk-21/bin/java.exe' `
  -BaseArguments 'tools/production-smoke/run/0.19.5/full/launch.args' `
  -Artifact 'build/libs/<installing-remapped-jar>.jar' `
  -RunDirectory 'tools/inventory-pack-smoke/run/<new-run-id>'
```

`-PrepareOnly` writes a reviewable fresh launch without starting it. If an old baseline embeds a different project location, supply both `-RewritePathFrom 'D:\old\fabric-mod'` and `-RewritePathTo 'D:\current\fabric-mod'` using the exact decoded path spelling in that baseline. The helper checks every classpath entry after replacement.

The helper copies only the selected artifact and baseline Fabric API into a new game directory. It removes legacy MenuSmoke/probe arguments, uses production KnotClient, pins Java 21, clears inherited Java option variables, freezes the current source catalog and source-import membership, passes their paths and the artifact hash, and bounds the external process to the harness deadline plus 120 seconds. It checks the 85 unique accepted imports before preparing a launch. Authentication service URLs point to closed loopback endpoints so this offline integrated-world run does not wait for remote services; network errors from those endpoints may be logged. The prior production probe is not installed in the new game directory.

If no baseline is available, the coordinator can use its existing Fabric client launch with the same flag set, a fresh game directory, the already built mod and Fabric API, and an external process watchdog. A Loom development launch can exercise scenes, but the supplied production verifier requires `development=false` and runtime namespace `intermediary`.

## Planned scenes

Scene IDs become PNG filenames. Counts depend on the actual installed native browser cards and additional contributors.

| IDs | State and checks |
| --- | --- |
| `001-world-fixture` | Vanilla CreateWorldScreen creates a survival flat world with seed `12142026`. Real commands seed a stone platform, chest contents, damaged armor/tools, inventory stacks and a cow. The first scene checks client/server join and inventory synchronization. |
| `010-native-module-browser` | Actual native browser and discovered card IDs. This is registry evidence, not proof of every card's behavior. |
| `020` onward, `<id>-settings` | Public native settings route for every installed module. Registered portable adapters use their actual settings host and enable/restore button; legacy pages use a visible option toggle where available. |
| Matching `<id>-live` | Each recognized legacy module is isolated over the joined world. Includes FPS, coordinates, clock, memory, day counter, armor, playtime, F3 display, direction, time changer, Zoom, lighting, crosshair, chunk borders, cooldowns, hitbox and scalar input/server HUDs. A registered replacement requires its own behavior contributor; old legacy checks are not applied to it. Zoom checks FOV reduction; Time Changer checks the real client world-time hook; Lighting checks its lightmap bridge; CPS checks its actual tracker. |
| `090-all-huds-editor-preview` | Actual native editor and HUD painters. Preview values are explicitly labeled synthetic, including the sample server address. |
| `099-inventory-pack-settings-entry` | Public runtime entry screen and its real buttons. Checks that native and runtime recovered version ordinals agree. |
| `100-inventory-settings`, `101`–`104` | Inventory root plus four expanded child groups; native root enable button is exercised and restored. |
| `110`–`112` | Actual Inventory HUD with vanilla background, flat grid and items-only variants, populated from the live player's inventory through the installed lifecycle. |
| `120-inventory-locked-slot-click` | An InventoryScreen subclass inherits vanilla rendering and exposes its protected native slot action. A PICKUP passes through the real HandledScreen interception. Cursor and stack checks prove a locked diamond stack stayed in place. |
| `121-inventory-bound-quick-move` | Native QUICK_MOVE passes through the installed binding hook and becomes a real hotbar SWAP. Apples/gold and counts are checked. The programmatic slot input is explicitly labeled. |
| `122-inventory-bound-server-confirmation` | A subsequent task on the integrated server independently verifies that its actual player inventory agrees with the swap. |
| `130-chest-live-container` | Real `interactBlock` opens the seeded chest through the network/screen lifecycle. The actual handler contents are checked. |
| `131`–`132` | Container search matching and no-match overlays; diamond and gold follow different overlay policies. |
| `133-inventory-search-native-grid` | The native Search button transfers the real chest handler into its search grid. The actual sync ID and all 63 native slot IDs are retained. |
| `140`–`141` | Actual Pack settings page, enable toggle and native text events into settings search. |
| `150`–`152` | Real vanilla resource-pack lists, with `evidence-compatible` format 46 and deliberately incompatible format 1 metadata-only folders. Inspect actual PackListWidget entries for showing both, hiding incompatible, and bypassing filtering when disabled. No fixture pack is enabled. This filtering is the **new Fabric adapter policy**, not an established original Pack consumer. |
| `160-inventory-pack-final-live-hud` | Return to the actual world HUD, release programmatic input and request configuration save. |

The native browser contains more cards than fit in one viewport; individual page captures provide per-module evidence. The editor overview may overlap HUDs at their existing/default positions. It is not an isolated visibility assertion.

## Artifacts and status semantics

For the helper, the fresh run directory contains:

```text
launch.args                 exact launch, ready for review/replay in a fresh directory
launch.json                 selected artifact, loaded-input hashes, paths and deadline
source-catalog.json         frozen copy of the authority catalog for this launch
module-membership.json      frozen 85-module source-import scope, including exclusion reasons
console.log / error.log     live child output
process.json                child exit code and watchdog result
game/                       dedicated configs, saves, mods, metadata pack fixtures
evidence/result.json        assertions, scene results, catalog coverage and blockers
evidence/<scene-id>.png     actual game framebuffer
evidence/*-failure.png      best-effort screenshot when a scene fails
```

For manual launches, `result.json` and PNGs live under `renderhud.evidence.output`. Constructor failures leave `<gameDir>/module-evidence-startup-failure.json`. A fatal later failure also attempts a framebuffer capture. JSON is rewritten after each completed scene and at finish, so an external crash leaves an incomplete receipt rather than a successful stale report.

Each successful image records its SHA-256, dimensions, sampled color count and screenshot API. An almost uniform or undersized framebuffer fails. These checks detect missing/blank captures; they are not OCR, pixel-diff tests or proof that every expected visual element appeared.

`finished` means the harness stopped. `assertionsPassed` requires every planned scene to finish successfully, every assertion to pass, and no fatal error. `completeCoverage` and `passed` additionally require no blockers. The currently unported catalog entries and multiplayer-only requirements make a fully green all-module report unlikely until those adapters/scenarios exist. A normal process exit alone is insufficient.

The helper invokes `Verify-Evidence.ps1`, which checks production namespace, loaded artifact hash, completed scene count, assertions, each image's SHA-256 and actual PNG dimensions, and coverage. `-AllowIncompleteCoverage` permits a diagnostics run to finish after successful scene/image verification while still printing blockers; it never changes `result.json` or promotes coverage to passed.

Independent verification:

```powershell
pwsh -File tools/inventory-pack-smoke/Verify-Evidence.ps1 `
  -Directory 'tools/inventory-pack-smoke/run/<run-id>/evidence' `
  -ArtifactSha256 '<installed-jar-sha256>' `
  -AllowIncompleteCoverage
```

## Honest blockers and extension API

The full 92-row source catalog remains visible, but only the 85 members of `MODULE-MEMBERSHIP.json` require coverage. The seven excluded rows retain their exclusion reasons and do not create missing-scene or generic missing-behavior blockers. Required rows use the catalog browser ID; `armorstatus` explicitly maps to `armor-status`. Both input hashes and required/excluded counts are recorded in `catalogCoverage`. An imported member missing from the attached catalog creates a blocker. Installed settings-only members also need a real behavior contributor. Existing local-world scenes do not prove remote ping/address updates or player-versus-player combo; idle Reach Display needs an attack/damage interaction scenario. Cooldown messages and CPS/Zoom input are explicit fixtures. Original Apollo transport, remote service integration, original runtime fidelity and original pixel parity are not established by this run.

Add another runtime's scenarios before the first world fixture finishes, normally from its initializer:

```java
ModuleEvidence.register(plan -> {
    plan.scene("200-example-live", List.of("example-module"),
        "server-seeded-fixture-live-module-rendering",
        "Describe the real behavior and every deliberate fixture",
        () -> { /* actual setup on the client thread */ },
        () -> { /* actual readiness predicate; no blocking waits */ return true; },
        () -> plan.assertThat("example-state", true, "Replace with a real observation"));
    // plan.blocked("example-module", "unavailable behavior", "Concrete missing prerequisite");
});
```

Replace the example placeholders with actual setup/readiness/assertions. Use the source catalog's `fabricBrowserId` as the module tag. Scene IDs must be unique lowercase filename-safe strings. Actions and assertions may throw; failures are recorded and the queue continues. Readiness is polled only by normal client ticks and each scene has a deadline. Server work must be enqueued asynchronously; never wait synchronously for the server from the client thread. Additional behavior scenes satisfy the generic missing-behavior requirement for newly installed cards; explicit multiplayer/service blockers remain separate obligations.

Project-owned inaccessible APIs are accessed through `OwnCodeAccess`; Minecraft APIs are invoked directly so Loom can remap them. No Minecraft member names are passed to reflection. The special InventoryScreen subclass only exposes a protected inherited action and supplies no custom renderer.

## Validation and integration obligations

Performed: standalone `javac --release 21 -proc:none` of the owned evidence sources against the available imported portable classes, current native client classes and named Minecraft/Fabric dependencies; JDK compiler-tree parsing using Java 21 source rules; PowerShell parser checks for both scripts; argument quoting round-trip checks for spaces, backslashes and quotes; read-only inspection of Yarn 1.21.4 signatures and current sibling APIs. These checks do not start Minecraft or apply/remap mixins. The parse helper can be repeated with `java tools/inventory-pack-smoke/CheckEvidenceSyntax.java .` from the project directory.

Outstanding coordinator work: wire `install()`, reconcile sibling compile contracts, compile/remap once, provision a valid production baseline, launch the client, inspect the screenshots and report, and address real runtime failures. The earlier ordinal mismatch was resolved by the owning worker: InventoryMinecraftContext now uses `InventoryPackEnvironment.MINECRAFT_1_21_4` (**28**). The `inventory-native-version-domain` assertion remains to detect future drift. The harness does not edit sibling version policies.

The internal timeout depends on client ticks continuing. The supplied external watchdog handles a stalled client. On an orderly finish the harness releases its input states and invokes `MinecraftClient.scheduleStop()`, allowing normal disconnect/configuration lifecycle cleanup.
