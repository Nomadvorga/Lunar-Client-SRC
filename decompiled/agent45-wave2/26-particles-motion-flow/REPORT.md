# Task 26 — particle / motion resource and lifecycle flow

Status: **NEW_BOUNDED_STATIC_PROOF**. The original `MOTION_BLUR` bytecode resolves the option-callback → pending-update → shader-load/exception → uniform boundary, plus the enabled-state dispatch → shader-stop boundary. This is new method-body proof beyond the existing registration index and resource guide. No target code was executed, no network was used, and all writes are inside this task's owned directory.

## Scope and existing evidence

Read the wave README, `fabric-mod/docs/deobfuscation/README.md`, `RESOURCE-LOADING.md`, native-module candidate rows, the existing motion-blur registration row, and the relevant readable CFR sources before collecting original-bytecode evidence. `RESOURCE-LOADING.md:66–70` already limits `default_particles.webp` to an unconfirmed lookup; the registration index already binds the motion event class and constructor callback. Neither establishes the lifecycle behavior below.

Inputs and original per-class/source hashes are in `evidence/input-manifest.json`. The authoritative original-JAR SHA-256 measured here is:

```text
6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441
```

JDK tool: `C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/javap.exe`, reported version `21.0.11`. Options: `-classpath <original-jar> -c -p -s -v <binary-name>`. This is a flow task; no source compilation, emitted classes, strict roundtrip, or source recovery is claimed.

## Exact identity map

Aliases below are report shorthand, not recovered original names. `evidence/method-map.json` records **the complete original owner, member name, full JVM descriptor, instruction offsets/operands, and disassembly line range for all 16 selected methods**.

```text
M = com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/HIHIOORROORIICRIHCRIIHRRHIRHOR/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
T = M$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
E = com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OHICCRROROHOORIOHHOIHIHHIRCOHC
W = com/moonsworth/lunar/client/util/OCCCRIOCCCOCOHHROCOICRIIHCICIC
R = com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CRIHCRIRROOHHOHCCHOCIICHHIRRHR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC
I = com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ORRHOCCIOCCOHRHRRCRHRCROROCIOI/HHHIHHHCCHIORIOORIHOICHOORCOOR
D = com/moonsworth/lunar/client/HRRIHIOIRHRCOCIHRHIRIHRROCOOHI/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO
```

## New lifecycle and argument proof

### 1. Option callbacks set a pending flag; the event can consume it even with a screen open

`M.<init>()V` passes literal defaults `value=5`, bounds `1,10`, and `type=T.V3` at offsets `10–44`. It binds the already-indexed event consumer using `invokedynamic` at `51`, then `handle` at `56`. Constructor presence is not runtime registration/activation proof.

In the option-registration overload `M.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(...)V`, offsets `28/33` register the integer callback, and `42/47` register the type callback. Original bootstrap #2 targets `M.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(Ljava/lang/Integer;)V`; bootstrap #3 targets the enum-argument `M.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(...)V` overload. Both callback bodies:

- write `ROCHOIOCCHHCHOICCRRRIOCIHOCRHO:Z = true` at `1–2`;
- get the current screen at `9`, branch to return if non-null at `14 → 21`;
- otherwise call `IIOIIHIICRCHCIHHRHOROIROCHOCIO()V` at `18`.

The event handler `M.CRIHCRIRROOHHOHCCHOCIICHHIRRHR` has full descriptor:

```text
(Lcom/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO/OICHIRCRICRRCCOCCIRIIOCOOHOHCR;)V
```

It first resolves the current screen (`0–9`) and can replace that local using the replay-related owner chain (`10–43`). Its branches at `44–89` establish this static decision table:

| Pending flag | Resolved screen | Recognized motion shader | Other-effect predicate | Result |
| --- | --- | --- | --- | --- |
| true | any | any | any | Call apply at `86`; apply still checks world availability. |
| false | non-null | any | any | Return at `89`. |
| false | null | true | any | Return at `89`. |
| false | null | false | true | Return at `84`. |
| false | null | false | false | Call apply at `86`. |

The pending branch at `48 → 62`, followed by `66 → 85`, bypasses both the screen/recognized-shader checks and the predicate call at `78`. A screen-open callback therefore defers its *direct* call, but the event handler can consume the pending flag while a screen remains open. This is a control-flow consequence, not a claim that the event actually fires in that situation.

Supporting readable source: `M.java:25–32,39–51,102–117`, relative to `decompiled/render-complete/readable/`. Saved as `evidence/motion-module.source.txt`.

### 2. The world guard precedes clearing the flag; loading failure clears it without updating uniforms

`M.IIOIIHIICRCHCIHHRHOROIROCHOCIO()V`:

1. Calls `W.HIRRCRCOOCOCCIIHOOIOCCIICIRROO` at `0`; if null, returns at `6`, **before** the flag store.
2. Clears the pending flag at `8–9`.
3. Calls shader recognition at `13`; `16 → 65` skips loading if recognition succeeds.
4. Otherwise constructs three identifiers (`28–46`) and makes **one** three-argument `R.bridge$loadPostEffectShader` call at `49`:

   ```text
   minecraft:shaders/post/lunar_motionblur.json
   minecraft:shaders/post/lunar_motionblur_core.json
   minecraft:lunar_motionblur_core
   ```

5. Catches `java/io/IOException` for bytecode interval `[19,54)`, handler `57`; logs `Loading Motion Shader` at `59–61`, and returns at `64`. No second load call, alternate-load branch, flag restoration, or uniform update exists in this exception branch.
6. On normal continuation, computes the factor at `65–151`, checks the group for null at `163/168`, then iterates its shader list at `185–197`.

`W.HIRRCRCOOCOCCIIHOOIOCCIICIRROO` has full descriptor:

```text
()Lcom/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
```

Its original offsets `0–7` return null when `RHHRHCIHOHICCRCRRCIOOCIHOCOCII` is true; otherwise it calls `bridge$getWorld` at `11`. Thus this is a world/reference gate, not evidence of a loaded texture or shader provider.

Failure does not permanently prevent retry: a later eligible event can still take the flag-false / screen-null / unrecognized-shader path. The event predicate and runtime event scheduling remain separate conditions.

Supporting readable source: `M.java:68–99`; `W.java:101–106`. Saved in the corresponding source excerpts.

### 3. Default uniform arguments are `(0.5f, 2.0f, 0.0f)`; archived shader text consumes factor and mode separately

The apply helper starts with `value/10.0f` (`65–82`). V1 replaces it with the original float operation sequence `0.7f + ((float)value / 100.0f) * 3.0f - 0.01f` (`96–122`). V2 caps the initial value at `0.99f` when at least `1.0f`, then subtracts it from `1.0f` (`139–151`). V3 retains the initial quotient.

The shader-list lambda has full descriptor:

```text
(FLcom/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;)V
```

It looks up `Phosphor` at `6–8`, skips a null uniform at `15 → 40`, reads `T.id:I` at `30`, converts it to float at `33`, pushes zero at `34`, then calls `bridge$set(FFF)V` at `35`. `T.<clinit>()V` supplies ids `0,1,2` at offsets `9,25,41` for V1/V2/V3. Combining these **literal constructor defaults**, not persisted settings, gives `(0.5f,2.0f,0.0f)`.

The archived `assets/minecraft/shaders/program/lunar_motionblur_core.fsh:18–28` reads `Phosphor.r` as the factor and chooses branches from `Phosphor.g == 0`, `== 1`, or otherwise. This supplies a bounded on-disk consumer interpretation for the Java tuple. It does not establish which shader variant is selected at runtime or that uniform upload succeeds.

Supporting readable source: `M.java:82–98,129–146`. Actual archive assets are copied byte-for-byte under `evidence/resources/`, with SHA-256 and original paths in `evidence/archive-resources.json`.

### 4. The enabled-state dispatcher invokes the hook after updateEnabled; disabling stops any reported active shader

The shared dispatcher `E.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` has full descriptor:

```text
(Lcom/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC;Z)V
```

When the preceding transition gates reach the mutation block, offset `378` calls `updateEnabled()V`, then `384` loads its boolean local and `385` dispatches `HIHIOORROORIICRIHCRIIHRRHIRHOR(Z)V` on the module. This ties the module override to an actual shared lifecycle caller, rather than inferring lifecycle from the override's name alone.

In `M.HIHIOORROORIICRIHCRIIHRRHIRHOR(Z)V`, `1 → 35` returns for true; for false, `13/18` tests shader-active, and `30` calls `bridge$stopUseShader()V`. There is **no** call to the motion-shader recognition helper, group-name check, or pending-flag clear in this hook. Its Java-side stop request is gated by the boolean and shader-active result only. This does not prove the external renderer actually stops a shader or that a particular transition occurs.

Supporting readable source: `E.java:65–99`, especially `81–88`; `M.java:61–66`.

## Resource presence versus attempted loading / defaults

The original archive has **18,610 entries**. The bounded, case-insensitive entry-name scan `motionblur|default_particles` finds **14 entries**: **13 motion-blur text assets** plus the Apollo motion-blur class. It finds **zero** `default_particles` entries. Exact entry checks and hashes are persisted, not inferred from the decompiler.

- `assets/minecraft/shaders/post/lunar_motionblur.json` and `.../lunar_motionblur_core.json` are present. Their presence supports bundled availability of those exact entries, not successful loading.
- `assets/minecraft/post_effect/lunar_motionblur_core.json` and versioned `_v1_21_5`, `_v1_21_6`, `_v1_21_9` assets are present. The third bridge argument is an identifier, **not** a proven literal archive path; this task does not resolve bridge version selection or identifier-to-post-effect translation.
- Recognition helper `M.RCOHIOORROROIOHCOOIHIRIORCRRII()Z` checks shader-active and a non-null group (`9–35`), then accepts four case-insensitive names (`57,66,75,84`). The fourth string in the original is exactly `minecraft:lunar_motionblur_core_v1_12_5`. The archive instead contains `_v1_21_5`; these spellings are preserved as different facts. No correction or successful association is assumed.
- `R.bridge$loadPostEffectShader` is abstract. Its complete three-identifier descriptor is retained in `evidence/renderer-bridge.javap.txt`. There are no exact direct inheritance-target rows for `R` in the supplied inheritance index. This does not exclude generated, transformed, indirect, or external implementations. In particular, passing three arguments in one call is **not** proof of a sequential fallback algorithm.

For the particle caveat, `D.<clinit>()V` pushes `lunar` and `particles/textures/default_particles.webp` at `10/12`, calls `I.create` at `14`, and stores the result through a setter at `17`. The setter's full descriptor is:

```text
(Lcom/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ORRHOCCIOCCOHRHRRCRHRCROROCIOI/HHHIHHHCCHIORIOORIHOICHOORCOOR;)V
```

That setter merely stores the static default (`1`). `D.<init>()V` copies the static default to `texture` at `18–21`; the clone-like helper also resets texture to this static default (`22–25`, visible in the full disassembly). These stores prove a **default-identifier value**, not fallback-image decoding, registration, a file-open attempt, or a successful texture load. `I.create(String,String)` itself is an annotation-driven stub in the original untransformed bytecode (`new` at `0`, constructor at `4`, `athrow` at `7`), another reason not to execute these classes or equate the symbolic path with a loaded resource.

The exact archive entry `assets/lunar/particles/textures/default_particles.webp` is absent. This preserves and sharpens `RESOURCE-LOADING.md:66–70`: the path is a constructed/default resource identifier and possible downstream lookup; successful loading and any downstream missing-texture fallback remain unproved. This generic particle-definition owner is **not proven linked to `PARTICLE_CHANGER`** by the present evidence. The completed module boundary for this task is `MOTION_BLUR`.

Supporting particle source: `D.java:31–35,51–53,164–168,190–192`; identifier source `I.java:24–27`. No shared guide was edited.

## Measurements and validation

- Seven exact original classes disassembled, with original entry hashes retained; one required nested enum included.
- Sixteen selected methods have complete original identities/descriptors and bounded instruction maps.
- **114 / 114 static evidence checks pass; zero failed.** The verifier checks method-scoped offsets/operands, callback bootstrap targets, exception boundaries, resource hashes, and the archived shader's factor/mode consumer text.
- Thirteen original text assets copied without normalization; 14 matching original archive entry names inventoried.
- Existing motion-event registration binding retained as one supporting row. It is not counted as new proof.
- No compilation or runtime tests: no target classes, supplied client, native libraries, services, or shader programs launched.

`evidence/verification.json` is an assertion report over the saved disassembly and resources. It is not a VM verifier or runtime conformance certificate. Original-JAR bytecode is primary; CFR source line numbers in this report refer to the readable repository files, **not** the class file's `LineNumberTable` values.

## Commands actually run

All commands ran from `D:/projects/Lunar-client-crack`.

1. A Python-only archive inventory attempt: `python -c "import sys,zipfile; print(sys.version); z=zipfile.ZipFile('lunar-original.jar'); paths=[n for n in z.namelist() if 'motionblur' in n.lower() or 'default_particles' in n.lower()]; print('\n'.join(paths)); print('matching_entries='+str(len(paths)))"`. It failed because Python was not installed; no outputs or target execution resulted.
2. `& ./decompiled/agent45-wave2/26-particles-motion-flow/collect-proof.ps1` — three executions as the owned collector was extended/corrected. The first console-only hashtable summary printed nulls; the persisted manifest was populated. Later runs corrected that presentation, added the world helper, asset copies and bounded inheritance evidence. All javap invocations and exit codes are recorded in `evidence/input-manifest.json`.
3. `& ./decompiled/agent45-wave2/26-particles-motion-flow/verify-proof.ps1` — 114 passing static checks. It may be repeated during final packaging; see `result.json` for the final persisted result.
4. `& ./decompiled/agent45-wave2/26-particles-motion-flow/finalize-result.ps1` — packages this report, input metadata, exact changed-file list, measurements and artifact hashes without editing shared files.

Dedicated read/grep/glob calls inspected repository evidence only. No dependency installs, Gradle runs, broad regeneration, credentials/profile reads, Git writes, or network calls occurred.

## Changed files and remaining boundaries

Every created/changed file is under `decompiled/agent45-wave2/26-particles-motion-flow/`; `result.json.changedFiles` lists each exact repository-relative path. Main deliverables: this report, `result.json`, the collector/verifier/finalizer scripts, `evidence/input-manifest.json`, `evidence/method-map.json`, `evidence/archive-resources.json`, `evidence/verification.json`, seven javap dumps, source excerpts, the retained registration/inheritance evidence, and the 13 hashed archive text assets. No shared or other-worker file was changed.

Confidence is high for literal operands, method boundaries and the stated intra-method branches. Remaining unknowns: event firing/enabled gates in a live session, callback resource disposal, external/transformed renderer implementation and its version-selection/fallback policy, actual load/upload success, framebuffer output, and the producer/consumer path for the generic particle default texture. Next action: statically inspect the applicable supplied renderer transformation/provider implementation (if present in a separate repository input) at `bridge$loadPostEffectShader` and `bridge$getShaderGroupName`; independently trace the generic particle texture consumer before attributing that path to `PARTICLE_CHANGER`.
