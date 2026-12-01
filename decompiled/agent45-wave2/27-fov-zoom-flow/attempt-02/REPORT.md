# Task 27 retry: original Zoom callback and interpolation argument flow

Status: **PROVEN_STATIC_ARGUMENT_FLOW — runtime delivery remains OPEN.** New proof was obtained. The original event constructor's **second float**, not either hand-FOV float, becomes the third argument of Zoom's clamped `lerp(previous, current, alpha)`. The separate smoothing callback updates the two state fields using the **latched zoom state**, not `active`, with coefficient **0.75f**. Release interpolation and the public factor accessor have different inactive branches.

This is a fresh `attempt-02`. All partial outputs in the parent directory are preserved. Seven successful partial `javap` captures were carried with hashes, without replay; one new verbose original-JAR Zoom disassembly supplies the complete bootstrap records. No shared source, admission, guide, original archive, or other worker tree was edited. The coordinator-provided baseline is 667 identities via admissions-017; this flow task changes it by zero and does not independently recertify that baseline.

## Prior evidence inspected and the actual addition

- `fabric-mod/docs/deobfuscation/README.md`, especially lines 171–206, requires original argument/body evidence and distinguishes static registration from activation.
- `fabric-mod/docs/MODULE-DEOBFUSCATION.md:143,212` leaves camera/input integration open for FOV and Zoom.
- `fabric-mod/docs/generated/native-module-traces.csv:24,93` identifies the native FOV/Zoom owners, eight Zoom option keys and bridge names. It does not establish the interpolation argument chain.
- `fabric-mod/docs/generated/event-registration-flow/registration-sites.csv:380–385` **already proves six Zoom Class/Consumer bindings**, including constructor PCs 218, 242 and 266. Those bindings are prior evidence, not new discoveries claimed here.
- `decompiled/roundtrip-candidates/module-behavior-v5/RESULT.md` and `fabric-mod/docs/deobfuscation/roundtrip/module-behavior-v5.md` were inspected before analysis; that old behavioral candidate covers FPS/Coordinates, not this Zoom argument chain. Bounded searches of old candidate Markdown found no Zoom interpolation/sensitivity proof. This is not an assertion that no related fact exists anywhere in the repository.
- The retry inspected the partial `capture-manifest.json`, disassemblies and source excerpts before continuing. `context-manifest.json` pins the reviewed guide/candidate inputs and retains the six pre-existing registration rows.

**Addition beyond those guides/indexes:** the existing callback binding is continued through exact original field stores/loads, the typed callback body, inherited event accessors, mathematical helper branches, and both active/inactive consumers. This does not claim a new event registration discovery or a recovered source identity.

## Exact native identities

The aliases below are only notation. Full identities/descriptors/PC operands occur in `verification.json` and the disassemblies.

```text
Z = com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/RCRRCRHHHROHIICRIORCORRRHOIHOO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
E = com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
R = com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
S = com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO/CCIHRCIHIIRIRCCRORROORHRRRICCC
M = com/moonsworth/lunar/client/util/COCOIIIHIRCIHIRRROHHRIRIHHOOCR
```

`Z.getId:()Ljava/lang/String;` returns `ZOOM` at PCs 0–2. The inspected sibling returns native ID `FOV`; `FOV_CHANGER` is not substituted for an original member identity. The new semantic proof below is bounded to Zoom.

Relevant original descriptors, written in full:

```text
Z.<init>:()V
Z.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC:(Lcom/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO/CCIHRCIHIIRIRCCRORROORHRRRICCC;)V
Z.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC:(Lcom/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;)V
Z.RIORIROROOCRHROOOHHIOOOHIHOICI:()F
Z.RCIROCCCRORRRCOCCOIRIOIROCIICH:(F)F
E.<init>:(FFFF)V
E.IOHHORRIORIHRHHRIIOOOHHOIOHRCR:()F
E.ORRIRICIRCHIIOCIROCORIOIOIRHIR:()F
E.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH:(F)V
R.<init>:(FFFF)V
M.lerp:(FFF)F
```

## Proof 1: constructor argument 2 reaches interpolation argument 3

| Original location | Exact original operation | Consequence |
| --- | --- | --- |
| `R.<init>:(FFFF)V @1–6` | `fload_1`, `fload_2`, `fload_3`, `fload 4`; `invokespecial E.<init>:(FFFF)V @6` | The subtype forwards all four floats in order. |
| `E.<init>:(FFFF)V @5–11` | `fload_1 @5 → putfield OIHRRRIICIHICCIICCICRICOCRIOOC:F @6`; `fload_2 @10 → putfield IIIHRIICHIRCHHRCRIOIOHHRCICOCO:F @11` | First argument is the mutable FOV value; second argument is the immutable interpolation input. |
| `E.<init>:(FFFF)V @15–22` | Arguments 3 and 4 store to `fovModifierHandPrev:F @16` and `fovModifierHand:F @22` | These are separate fields. No assumption about renderer-side caller argument origins is needed. |
| `E.ORRIRICIRCHIIOCIROCORIOIOIRHIR:()F @1` | `getfield IIIHRIICHIRCHHRCRIOIOHHRCICOCO:F` | Getter returns constructor argument 2. |
| `Z` render callback `@208,212,216,219` | `getfield previous:F`, `getfield current:F`, `invokevirtual R.ORRIRICIRCHIIOCIROCORIOIOIRHIR:()F`, `invokestatic M.lerp:(FFF)F` | Event argument 2 is passed as `lerp` argument 3. |
| Same callback `@222,236` | `fmul`; `invokevirtual R.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH:(F)V` | Multiplied value is written to mutable FOV, not either hand-FOV field. |
| Inactive tail `@324,328,332,335,338,339` | Same previous/current/getter/lerp, then `fmul` and the same setter | Argument mapping is the same on the release path. |

Supporting **readable-source** paths/lines, not JAR LineNumberTable numbering:

- `decompiled/render-complete/readable/` + `E.java:13–16,19–35,39–49,59–63`.
- `decompiled/render-complete/readable/` + `Z.java:91–96,106–109`.
- Full expanded paths, source hashes and line-numbered excerpts are in `capture-manifest.json`, `evidence/fov-event.source.txt`, and `evidence/zoom.source.txt`.

Confidence: **high, static original-Code proof**. Calling argument 2 a live renderer partial tick remains unproven at its external producer; this report establishes its role as the consumed interpolation parameter.

## Proof 2: separate callback computes previous/current from a latch

`Z.<init>:()V` loads event class `S @210`, captures `this @212`, creates Consumer at **PC 213, CP #132, bootstrap #1**, and invokes `handle:(Ljava/lang/Class;Ljava/util/function/Consumer;)V @218`.

Bootstrap #1 uses CP **#149**, `REF_invokeStatic` / kind 6:

```text
java/lang/invoke/LambdaMetafactory.metafactory:
(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;
SAM: #234 (Ljava/lang/Object;)V
implementation: #142 REF_invokeVirtual / kind 5, Z.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC:(LS;)V
instantiated SAM: #233 (LS;)V
```

`LS;` in that display expands to the complete `S` internal identity above; the full unabridged descriptor is in `evidence/zoom.verbose.javap.txt:1353–1357` and the raw-class assertions.

The render callback separately uses **constructor PC 261, CP #136, bootstrap #5**, class `R @258`, implementation handle **#143**, typed MethodType **#231**, and `handle @266`. Bootstrap #3 at constructor PC 237/handle @242 targets the reset callback. All three Class/capture/SAM/implementation/handle chains are independently asserted from original class bytes; their prior indexed status is acknowledged above.

In the smoothing callback:

| PC range | Verified original data flow |
| --- | --- |
| `1–10` | Read `smoothZoom`; false branches to return @59 and leaves both float states untouched. |
| `13–22` | Default target `1.0f`; divisor helper @17; `f2d @20`, `ddiv @21` computes the reciprocal in double. |
| `24–32` | Read `RHCIIIIIIRORCORIRHROCHHRCIIIIC:Z` (latched state), not `active:Z`; if set, narrow the reciprocal with `d2f @31`. |
| `35–38` | Read old `CCHOHOCRHRRIOROOHHHCRIRICRIHHR:F` and store into `IRHHOOOOCCROCCORIOHIRCIOHCOROI:F`. |
| `43–56` | Read current, subtract from target @51, `ldc #4 = 0.75f @52`, `fmul @54`, `fadd @55`, store current @56. |

Thus the exact finite-state arithmetic is `previous = current; current = current + (target - current) * 0.75f`, with each arithmetic operation using JVM float precision. `target` is `1.0f` or `(float)(1.0 / (double)divisor)`. The divisor method `()F @0–36` is integer zoomDivisor converted to float, multiplied by the variable-zoom accumulator only if `variableZoom` is true. Supporting source: `Z.java:53–63,141–143`.

The math helper **clamps by branch**, not by assuming a normalized caller: `M.lerp:(FFF)F @0–27` returns argument 2 when alpha >= 1, argument 1 when alpha <= 0, otherwise `a + (b-a)*alpha`; NaN alpha follows arithmetic and propagates. Exact whole-method Code bytes and branch targets are asserted. Supporting source: `M.java:71–72`.

Confidence: **high for local callback body and static binding**. `S` is called the *step event* only as notation: this work does not prove a 20 Hz cadence, event production, dispatch order, or that the callback executes.

## Release branch and sensitivity limitation

- The render callback gates on `active @60, ifeq @63→242`. It latches entry at `@75`; release clears the latch at `@251`. If smoothing is enabled and current != 1, the release branch still multiplies FOV by interpolation at `@335–339`.
- The public `Z.RCIROCCCRORRRCOCCOIRIOIROCIICH:(F)F` instead starts with factor 1, reads `active @3`, and branches directly to external compensation at `@6→45` when inactive. Therefore this accessor **does not expose the release interpolation tail**. Its three direct callers in the pinned reference slice are renderer/HUD consumers; this alone does not prove a mouse-sensitivity consumer.
- The factor accessor reads the external optional config's `isZooming:()Z @68`; true applies `*4.0f @77–80`, even when inactive. The FOV render active path also separately checks this external config. The provider's runtime meaning/timing is not established.
- The save/restore bridge pair is **Boolean smooth-camera state**, not numeric sensitivity: render callback `bridge$getSmoothCamera:()Z @97 → saved flag:Z @102`; release `saved flag:Z @268 → bridge$setSmoothCamera:(Z)V @271`. Both are guarded by the external `isZooming` condition (save @84; restore @255). This is not evidence of sensitivity save/restore.
- `Z.CCCCRCIOHCIRRORHHCRHRHRCCOCOOR:()F` only returns the `cameraSensitivity` option (source `Z.java:156–158`). The filtered complete static reference index has **zero direct invocation operands** targeting it. Reflective/external injected consumers remain possible. No sensitivity parity claim is made.

The release/entry predicates, exact-current==1 completion test, reset callback and unknown event ordering matter. No runtime startup value, first-frame order, interruption behavior, or cache initialization is inferred from a Fabric implementation. The sibling FOV disassembly is retained as inspected context; its separate time-based interpolation was not promoted into a new proof here.

## Verification, provenance and measurements

- Original JAR: 58,984,756 bytes; SHA-256 `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.
- Original Zoom class: 14,986 bytes; SHA-256 `deb06c39890e711d5a3f0cc42b1f87fac08a7b9229aae340029d8516c1a574f2`.
- JDK `javap` 21.0.11 from `C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/javap.exe`; options `-classpath lunar-original.jar -p -c -s -l`, plus `-v` for the fresh Zoom bootstrap capture. Exact argv, exit codes and stderr are recorded in both capture manifests.
- **104 positive original-byte/operand assertions PASS; 6 in-memory mutation controls rejected; 12 method Code/Code-attribute hashes; 7 original class-entry hashes; 14 original/archive/source/index pins.** `verification.json` retains full per-assertion operands and all 12 method identities/descriptors.
- Mutation controls alter constructor arg2, smoothing coefficient, interpolation getter, inactive-factor branch target, math boundary branch and bootstrap implementation binding. The offline checker rejects each. No altered target bytes are written or executed.
- The existing reference index is pinned at SHA-256 `114fd44d2131c45a372fce54b5db68366723a667e517e3adfca572ff5a801d52`; its **263 retained exact-owner rows** show 0 direct render-event-subtype constructor calls, 0 direct sensitivity-getter calls and 3 direct factor-method calls. This is an index-scoped absence, not an exclusion of reflection/external code.
- Compiler, strict-equivalence oracle, Gradle, target class loading/execution, native loading/execution, network access, nested agents and admission edits: **all zero**.

Commands actually run for this attempt:

```powershell
py -3.14 decompiled/agent45-wave2/27-fov-zoom-flow/attempt-02/capture_retry.py
py -3.14 decompiled/agent45-wave2/27-fov-zoom-flow/attempt-02/verify.py
py -3.14 decompiled/agent45-wave2/27-fov-zoom-flow/attempt-02/finalize.py
py -3.14 decompiled/agent45-wave2/27-fov-zoom-flow/attempt-02/verify.py --inventory
```

The verifier was run once for the 104 original-byte assertions and again after adding capture-output integrity checks. The first attempt's `python` alias failed before execution; `py -0p` located Python 3.14 and the original capture succeeded. These receipts are retained, not relabeled as successful first tries. `capture_retry.py` is a one-time capture, **not** the repeatable check command. Use `verify.py` for a fresh original-byte assertion receipt; it rewrites only `verification.json`. Use `verify.py --inventory` for a read-only final seal check.

`inventory.json` enumerates and hashes every file in this attempt except itself and retains the verified native class and method inventories. It is produced after the report/result. Its SHA-256 is reported outside the inventoried files to avoid circular hashing. Shared inputs are hash-checked; their contents remain unchanged.

## Remaining gaps and next action

1. **Renderer producer boundary remains open:** no direct construction of `R` was found in the pinned main-JAR reference index. Find the separately supplied version adapter/transformer that constructs `(FFFF)V` and consumes the mutated FOV, then prove the real origin of each float and call ordering. Argument 2's *consumer role* is now proven; its real clock/partial-tick provider is not.
2. **Runtime activation remains open:** constructor callback installation is static. Module/parent gating, actual listener registration, dispatch, ordering of step/render/reset/key callbacks, and release on disable/world changes are not observed here.
3. **Numeric sensitivity remains open:** locate an external/reflection/injected caller of `cameraSensitivity` or equivalent mouse bridge and prove save/restore/modification separately. The Boolean smooth-camera flag must not be conflated with it.
4. **FOV sibling interpolation remains open in this task:** exact system-time provider units, freeze predicates, and renderer ordering relative to Zoom require a separate bounded proof. No approximate Fabric behavior was used.

The next bounded step is the missing version-adapter renderer producer, using original adapter bytes if present. This deliverable establishes a static Zoom interpolation input/callback boundary; it does not claim whole-client readiness, runtime parity, new admissions, or original-source identity.
