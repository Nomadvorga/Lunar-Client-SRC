Portable Java 17 implementation of `CROSSHAIR`, `CROSSHAIR_NORMAL`, `CROSSHAIR_FRIENDLY`, and `CROSSHAIR_ENEMY`. [Crosshair.java](src/main/java/dev/lunarmodules/modules/crosshair/Crosshair.java) implements selection, settings, rendering, generated images, and texture lifecycle. [CrosshairBitmap.java](src/main/java/dev/lunarmodules/modules/crosshair/CrosshairBitmap.java) implements the original LCCH codec, fourteen presets, six banned patterns, and matching tolerance.

The authoritative original parent owner is `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/HCOOHOOCIIIHOICIOCHCOCCOIIIIIH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO`, mapped to `com/moonsworth/lunar/client/p_62/p_09/p_28/Crosshair`. Parent and package ledger rows are `VERIFIED`. [provenance.json](reference/provenance.json) records original JAR, mapping, and ledger hashes. Original JAR SHA-256: `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.

The [class mapping](reference/class-mapping.tsv), [member mappings](reference/mapping-extract.tiny), [ledger extract](reference/ledger-extract.tsv), [mapped sources](reference/mapped), and `reference/*.javap.txt` provide package evidence. Static bytecode came from `lunar-original.jar` using `javap -p -c -constants`. The coordinator's [batch manifest](../../reference/batch-01/manifest.json) also records original classfiles and shared helpers. Original/client/native code was not executed.

| Portable behavior | Original mapped evidence |
| --- | --- |
| Parent and child defaults, vanilla-event denial | `Crosshair` constructor, `m_16229`; `C_03158` constructor |
| Visibility and target classification | `Crosshair.m_16230` |
| Modes, scale values, state IDs | `C_03159`, `C_03157`, `C_03160` |
| Setting IDs/defaults/ranges and copy action | `C_03158` fields, `m_14855` |
| Spectator gate, dynamic scale, health color, blend pipeline, quad coordinates | `C_03158.m_16188` |
| Simple/custom images and pixel clipping | `C_03158.m_16189`, `m_16190` |
| Eight-offset outline and source subtraction | `C_03158.m_16191` |
| Disable/reset/reload lifecycle | `C_03158.m_14963`, `m_15199`, `reload`; `C_03161.m_16224` through `m_16227`, `update` |
| Presets, LCCH codec, banned matching | `C_03162.m_16231` through `m_16235` and static constants |
| Saved custom data and child creation | `C_03158.load`, `m_09395`, `m_16192` |

The parent defaults disabled, NORMAL enabled, FRIENDLY/ENEMY disabled. All child settings retain the source defaults. `RANGES` records thickness `1 [1,5]`, width/height `4 [0,16]`, gap `0 [0,8]`, dot `3 [1,15]`, outline thickness `.5 [0,1]`, and health threshold `5 [1,20]`. Scale values are SMALL=1, NORMAL=2, LARGE=3, AUTO=4; AUTO remains the original literal value. Mode IDs use `crosshairModeSimple`, `crosshairModePreset`, and `crosshairModeCustom`.

The simple texture is `111×111`, centered at pixel 55, with source floor/ceil thickness arithmetic and three backing pixels per arm setting unit. Dot size remains in backing pixels. PRESET/CUSTOM use a `37×37` bitmap. Rendering uses the original main quad from `(-18,-18)` with size 37 and outline quad from `(-19,-19)` with size 39. Screen centers round halves as the original does. The push compensates for shared `HudCanvas` scale-before-translate semantics, so dynamic/custom scaling leaves the center fixed.

`CrosshairTest.spacingAudit()` cites [Crosshair.m_16230](reference/mapped/Crosshair.java) and [C_03158.m_16188–m_16191](reference/mapped/C_03158.java). Crosshair has no movable HUD anchor, constructor x/y offset, scalar background padding, icon/text gap, or scalar baseline: its origin is exactly `(round(width/2), round(height/2))`. At `800×600` the main bounds are `(382,282)` through `(419,319)`; at `801×601` the origin is `(401,301)`. The asymmetric `-18/+19` bounds and one-unit outline extension are deliberate. Tests cover all four custom scales, preview GUI/custom divisors, fixed screen center under scaling, and floor/ceil arm/gap pixel bounds. Source translation occurs before local scaling; this is independent of the shared scalar HUD dispatcher's scale-only push.

Outline generation retains Java2D behavior: a `975×975` ARGB image, a source scaled to 925, eight offsets using `outlineThickness * .8 + .2`, and erasure of exactly white pixels in the centered source. Main upload is synchronous. Outline generation uses worker execution, followed by a render-thread upload. Reload requests retain the 500 ms debounce, suppress stale outlines while pending, delete replaced textures, and use stable resource names `lunar:custom_crosshair_crosshair_<state>[_outline]`. Disabling a child resets both slots. Settings that affect pixels require `Child.reload(now)` after direct field changes, matching the original option callbacks. Prefer `setEnabled` for lifecycle changes and call `close()` when disposing the module.

The typed `Frame`, `Player`, `Target`, and `Visibility` inputs preserve game/replay predicates without inventing a game environment. A friendly player wins before the invisibility check; invisible nonfriends do not become ENEMY; other living entities use hostility. Health shift uses strict `<`, takes priority over vanilla inversion, and samples at position zero. Dynamic bow preserves the version-5-and-earlier duration subtraction, and attack scale adds `1 - swingProgress` for nonzero progress. Spectator visibility and original screen/replay/F5 branches are explicit. `denyVanillaCrosshair()` exposes the enabled parent's event decision.

`TextureServices` must upload actual ARGB textures, delete them, draw textured quads with the requested tint and blend pipeline, schedule worker jobs, and schedule render-thread work. `VANILLA_INVERT` means the original `C_00371.f_00732` pipeline; `NORMAL` means `f_00749`. The host must reproduce those blend/sampler/state details from shared batch evidence. No production texture operation is a no-op and no bitmap is approximated by rectangles. The bitmap is generated by this module; bundled static assets do not replace it. `colorEffect`, `outlineEffect`, and `healthShiftEffect` accept actual shared `HudColor` / `ChromaColor` instances, sampled at zero as in the source.

Parent `save()` / `load()` include all three children and enabled flags. Child maps preserve every portable setting plus `customCrosshair`; `copyFromNormal` retains the destination enabled flag and copies the bitmap/options. The portable map flattens the original nested Gson `options` envelope and stores scalar ARGB values. Runtime chroma samplers are supplied separately; a native config adapter must persist/rebuild the source chroma settings. GUI bitmap editing, settings widgets/telemetry, actual friend lookup, entity access, and vanilla event registration remain host integration work. The module retains the source's pending-work flags, including its worker/reset scheduling behavior; jobs must be scheduled with the same render-thread ownership.

[CrosshairTest.java](src/test/java/dev/lunarmodules/modules/crosshair/CrosshairTest.java) is a main-based test derived from the original bitmap constants and branches. It checks all preset round trips, bit packing, malformed codes, the three-difference banned tolerance, backing pixels, outline subtraction, draw dimensions, centered scaling, health boundaries, bow versions, target selection, visibility, debounce, upload/deletion/cancellation, copy semantics, parent/child persistence, and shared color sampling. Tests use command-recording services and headless Java2D; actual GPU blending, native texture sampling, font/UI behavior, and in-game integration are unverified.

Run the offline builder from the repository root:

```powershell
& modules-deobf/tools/build.ps1 -Modules @('keystrokes','crosshair','cooldowns') `
    -OutputRoot modules-deobf/modules/keystrokes/build/verification
```

Unique run directories contain the `--release 17` compile logs, three module main-test logs, shared-test log, portable JAR, hashes, and `result.json`. The latest successful report in the original checkout is referenced by the build pointer `../keystrokes/build/verification/latest.json`. No dependency download or original client execution is needed.
