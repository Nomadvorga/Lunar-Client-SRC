# Task28 — MINIMAP distant-waypoint captured heading

Status: **NEW_STATIC_ARGUMENT_BOUNDARY_PROVEN**. One previously undocumented MINIMAP coordinate/filter boundary is resolved from the original JAR. The two stream callbacks capture the same heading float; the marker callback subtracts that captured heading, while its X displacement occupies a different local. The predicate supplies the *negative* heading and an additive `6.0` margin to the bounds helper, then selects the complement of the helper's result.

This is static instruction and bootstrap evidence. No lookup, callback, rendering, class initialization, or linkage was attempted in the supplied client. Runtime execution and successful rendering remain unproven.

## Scope and baseline

- All outputs are inside `decompiled/agent45-wave2/28-waypoints-flow/`. The earlier root collector and `evidence/` are preserved as partial work. This `attempt-02/` is authoritative.
- The retry instruction supplies baseline667/admission017. This flow task admits zero identities, compiles zero target classes, and changes no admissions or shared sources. It does not remeasure that baseline. The wave README still describes its older admission016 baseline; that statement is not promoted into a new measurement.
- `fabric-mod/docs/deobfuscation/REMAINING-MODULE-FLOWS.md:55` lists minimap marker visibility and geometry as open; `:96` separately leaves waypoint providers/filtering open. Neither row specifies this pair of callback captures, the bounds-helper argument roles, or the source variable collision resolved here.
- `fabric-mod/docs/generated/native-module-traces.csv:45` identifies the native MINIMAP owner by ID and source. `PROFILE-SETTINGS.md:48` supplies only a waypoint keybind baseline; it does not establish this rendering contract or successful persistence.
- No real waypoint, profile, account, credential, or private configuration files were opened. Repository decompilation, the original JAR, and the named documentation were the only inputs. No network, native execution, target execution, Gradle, nested agents, or shared edits were used.

## Exact owners and source evidence

Paths below are relative to the repository root. `evidence/input-manifest.json` retains every complete source path, original JAR entry, byte length, and SHA-256. `evidence/source-excerpts.txt` contains numbered excerpts; the original sources are unchanged.

```text
MINIMAP owner M:
com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/COCRHOOHOCCIIRORRHHCRCHOHHCHCI/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC

Nested renderer R:
com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/COCRHOOHOCCIIRORRHHCRCHOHHCHCI/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC$CRRRHIIOROHIIOHRHHHRHOHIHCROHC

Map origin/cache owner C:
com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/COCRHOOHOCCIIRORRHHCRCHOHHCHCI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC

Waypoint argument owner W:
com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CHRCRHIHIIIHCRIHHOHHCCCHHHICOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
```

M, R, C, and W are report abbreviations only. No identities were renamed. For an owner above, the readable source path is `decompiled/render-complete/readable/<owner>.java`; R is nested in M's source file.

| Input | Original class SHA-256 | Readable source SHA-256 |
| --- | --- | --- |
| M | `75c675fe3c9d674447ba2863cf598c0874f82537cb958d5801c0f7138d679aa0` | `ed423ec4e4b5ec1d8cd036839ba4ab5045ed1a04c6f23a04d79bf966adb88ba2` |
| R | `c4d23f64b18411f102107f001027475b07f7e8548c0768a0c182318445ea3b5d` | M's source hash above |
| C | `44491cb99c1e5004b78114e3edca444640af0f25b06a387eda00069cdd2cb789` | `4a2392fc2ff39a7fb5536ec01dbe1e2826a6e890ae8140953216f104aa08d9b3` |
| W | `23f9b25efb4a73271f21d5539aae386c5c90cbe19e517dea50f291492c14f0b1` | `ae25eabf5bd9c6cd0585f1b7f77e48ea5e3ba84878fbe7c7f3814898d00ffd6a` |

Original `lunar-original.jar`: 58,984,756 bytes, SHA-256 `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.

## Caller and captured argument identity

The following method descriptors are complete JVM descriptors. Full instructions for all eleven selected methods are also stored in `evidence/methods.json` with exact owners and original class hashes.

**R main HUD render caller**, method `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`:

```text
(Lcom/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;FFZ)V
```

`evidence/minimap-renderer.javap.txt:51-61,360-371`: offsets `1..4` obtain/store the event matrix as local 5; `13..18` obtain/store `bridge$getRenderViewEntity()` as local 6. Offsets `649..658` read `M.CHIOOIROCHIRRROIRHCRRIRIRORCIH` and branch past the distant-waypoint routine when false. Offsets `661,662,664,666` load receiver, matrix local 5, and render-view entity local 6, then call the routine below. Source: M `:473-485,529-532`.

M `<init>()V` identifies the option as `showDistantWaypoints` at offsets `531..540` with `iconst_1` at `533`; it identifies `rotateWithPlayer` at `119..128` with `iconst_1` at `121`. These are constructor option defaults; neither proves module enablement or the value loaded later from configuration. Source: M `:56,78`.

**R distant-waypoint routine**, method `OOCOIOIHCHOOHHROIHHRIRHIOCCOHO`:

```text
(Lcom/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CRIHCRIRROOHHOHCCHOCIICHHIRRHR/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;Lcom/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/RRHICHRIRRRCORIIIOICHIOIROCCRO/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;)V
```

`evidence/minimap-renderer.javap.txt:662-746`, source M `:587-617`:

| Offsets | Exact producer / role |
| --- | --- |
| `19..34` | Entity argument 2 supplies `bridge$getRotationYaw()D`, narrowed to float and stored in local 5; a null entity supplies `0.0f`. |
| `48..70` | Local 7/8 receives `(double) C.IOCOHCHHOICIHCROIRIORHIHCCIORC()I + C.ICRCRICOCCRCIROHCIHRRCHHHIOCCO()D`. |
| `72..94` | Local 9/10 receives `(double) C.IRCHROCOHCIRIHCCROCOHRCCCCOHOC()I + C.RRCHOOHROOCRCHRHOIOOOCHORHCORH()D`. |
| `96..126` | Local 11 receives the heading: when `rotateWithPlayer` is true, `(float) Math.toRadians((double) yawFloat)`; otherwise the literal `3.1415927f`. |
| `128..141` | Code obtains the waypoint set through the client/store accessors and calls `Set.stream()`. This is a static call path, with no observed runtime lookup result. |
| `146..153` | Predicate capture operands: `this`, `dload 7`, `dload 9`, `fload 11`; `invokedynamic #193` uses bootstrap 0. |
| `158` | Symbolic `Stream.filter(Predicate)` call. |
| `163..176` | Consumer capture operands: `this`, `dload 7`, `dload 9`, **the same `fload 11`**, matrix argument 1, font local 3, compass-shadow local 4, usable-height local 6; `invokedynamic #194` uses bootstrap 1. |
| `181` | Symbolic `Stream.forEach(Consumer)` call. |

C getters `IOCOHCHHOICIHCROIRIORHIHCCIORC()I` and `IRCHROCOHCIRIHCCROCOHRCCCCOHOC()I` return their integer fields at offsets `1..4`. C `ICRCRICOCCRCIROHCIHRRCHHHIOCCO()D` and `RRCHOOHROOCRCHRHOIOOOCHORHCORH()D` subtract those same integer fields from their corresponding double fields at offsets `1,5,8,9`. Thus both callbacks receive the same double origin expressions, including residuals. Preserve the original addition/subtraction order rather than assuming exact algebraic cancellation for all floating-point values. Evidence: `minimap-origin.javap.txt:1156-1176,1279-1292`; source C `:356-362,399-407`.

## Bootstrap binding

`evidence/minimap-renderer.verbose.txt:2312-2322` contains the actual class `BootstrapMethods` attribute, not a name-based guess from decompiled lambdas.

Both bootstraps use `REF_invokeStatic java/lang/invoke/LambdaMetafactory.metafactory` with descriptor:

```text
(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;
```

Bootstrap **0** supplies erased SAM `(Ljava/lang/Object;)Z`, implementation **`#196 REF_invokeVirtual`** (methodref `#131`) on R, and instantiated SAM `(LW;)Z` where W is fully expanded in the verbose evidence. Implementation method `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`:

```text
(DDFLcom/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CHRCRHIHIIIHCRIHHOHHCCCHHHICOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;)Z
```

Bootstrap **1** supplies erased SAM `(Ljava/lang/Object;)V`, implementation **`#195 REF_invokeVirtual`** (methodref `#130`) on R, and instantiated SAM `(LW;)V`. Implementation method `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`:

```text
(DDFLcom/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CRIHCRIRROOHHOHCCHOCIICHHIRRHR/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;Lcom/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO;ZFLcom/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CHRCRHIHIIIHCRIHHOHHCCCHHHICOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;)V
```

The callsite capture descriptors, including the captured R receiver, are retained verbatim at routine offsets `153` and `176` in the standard javap file and in the successful assertions. These records establish static implementation ownership and argument order. They do not demonstrate that the JVM linked either callsite or invoked either callback.

## Filter and coordinate semantics resolved

**Predicate implementation** (`minimap-renderer.javap.txt:1260-1296`, source M `:595-603`):

- Slots 1/2 hold origin X, slots 3/4 origin Z, slot 5 heading, and slot 6 waypoint.
- `2` calls `W.isVisible()Z`; `9` calls `W.shouldRender()Z`. Both calls occur before the boolean branches at `16` and `21`; do not infer short-circuit evaluation of those calls from a rewritten expression.
- `37..52` form X/Z displacements as double values. `53` loads the captured heading, `55` negates it, and `56` loads double `6.0`.
- `59` calls **M.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC `(DDFD)Z`** with `(dxDouble, dzDouble, -headingFloat, 6.0d)`.
- `62..70` returns the logical complement of that helper result for an eligible waypoint. Failing either eligibility boolean returns false at `71..72`.

**Bounds helper** (`minimap.javap.txt:970-1109`, source M `:273-290`): the fourth argument is added to both half-extents at offsets `32..35` and `57..60`. It is therefore a margin on map bounds, not a world-distance cutoff. The helper calls the scale method `RRHICHRIRRRCORIIIOICHIOIROCCRO(III)F` at `123` and scales both displacement doubles at `128..139`. In the square branch, it applies `cos/sin` of the supplied angle (`148..184`) and uses inclusive bounds for ordinary finite inputs (`186..225`). The non-square branch tests squared radius inclusively (`226..247`). The predicate selects points outside those expanded bounds. NaN/invalid provider values are outside this finite-value interpretation; the exact `dcmpl/dcmpg` instructions remain preserved for a separate review.

**Marker consumer implementation** (`minimap-renderer.javap.txt:1167-1258`, source M `:603-616`):

| Slot | Role |
| --- | --- |
| `1/2`, `3/4` | Captured origin X/Z doubles |
| `5` | Captured heading float |
| `6`, `7`, `8`, `9` | Matrix, font, compass-shadow boolean, usable-height float |
| `10` | Stream waypoint argument |
| `11`, `12` | Newly computed X/Z displacement floats |
| `13`, `14` | Marker angle float and square-sector fraction float |

At `5..28`, each waypoint displacement is computed in double, then narrowed to float. At `30,32,33,35,36,39,40,42,43`, the consumer computes:

```text
dxF = (float) (waypointX - originX)
dzF = (float) (waypointZ - originZ)
angleF = (float) Math.atan2((double) dzF, (double) dxF) - headingFloat
```

The decisive operand is **`40: fload 5`**, followed by **`42: fsub`**. X displacement is local **11**, not local 5. Readable M `:604` reuses `f3` for the X displacement while `:606` also prints `- f3`; this collision obscures the captured heading. Copying that expression literally would subtract the X displacement from an angle. The original bytecode disambiguates it without editing or claiming to recover the source.

For the circle branch, offsets `79..86` supply `(float) ((double) angleF + Math.PI)` to the marker helper called at `97`. For the square branch, `103..143` convert to degrees, subtract `90.0f`, add `45.0f`, normalize with float remainder to `[0,360)` for ordinary finite values, and derive the sector fraction using remainder/division by `90.0f`. The call at `169` passes that fraction, the normalized angle, and the captured usable height. This preserves the float/double boundaries that the decompiled reused names make easy to miss.

## Verification and diagnostics

Tool: `C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/javap.exe`, version `21.0.11`. No compiler was used, no target identities were emitted, and no strict source-equivalence claim is made.

Authoritative collection: **4 original class entries** (111,696 class bytes), **5 javap calls**, **11 selected exact methods**, and **44/44 passing static assertions**, including **187 explicitly checked instruction sites**. The assertions also pin the original JAR and verify original class, readable-source, baseline-document, and javap-output hashes. This is an exact evidence check, not a runtime unit/integration test.

The first verifier run failed because its PowerShell `OrderedDictionary` numeric keys were accidentally read through the positional indexer. This was a verifier harness defect. The failed assertions and the exact first-pass script are retained as `evidence/assertions.first-pass-failed.json` and `evidence/verify-static.first-pass.ps1`. The corrected script enumerates key/value entries directly. It reran successfully with 44 checks, zero failures; no expected bytecode or target inputs were changed to obtain the pass.

An initial environment command found the Windows `python` app alias unavailable. Collection and verification therefore use PowerShell/.NET and the already provided JDK; nothing was installed. Earlier partial root collection remains intact. Full shell invocation records are in `execution-log.json`; exact javap argument arrays and exit codes are in `evidence/javap-commands.json`.

From `D:/projects/Lunar-client-crack`, reproduce using:

```powershell
& './decompiled/agent45-wave2/28-waypoints-flow/attempt-02/collect-evidence.ps1'
& './decompiled/agent45-wave2/28-waypoints-flow/attempt-02/verify-static.ps1'
& './decompiled/agent45-wave2/28-waypoints-flow/attempt-02/verify-inventory.ps1' -VerifyOnly
```

`verified-inventory.json` at the task root lists every output's task-relative path, byte length, SHA-256, and verification result, excluding the inventory itself to avoid a recursive self-hash. It includes the preserved partial files and failed verifier evidence with their roles distinguished. It is the exact changed-file list for this task-owned tree. Regenerating evidence with identical inputs should retain the verified byte content; the inventory check fails on drift or unlisted additions.

## Remaining unknowns and next action

Confidence is high for the static capture order, implementation owners, local-slot identity, constants, angle conversions, and finite-input bounds polarity. No claim is made about runtime activation, module registration delivery, successful waypoint-store lookup, concrete bridge dispatch, rendered pixels, texture validity/lifetime, threading, or world-transition timing. W's `shouldRender()` remains a called eligibility provider in this result; its complete world/server/dimension policy is not newly certified here. No creation/save/load transaction or user persistence was exercised.

Next bounded step: trace the map origin update call and view-entity interpolation ordering against this renderer, or separately resolve the remaining waypoint eligibility provider. Either should retain the captured float heading and independent double origin arguments established here. Do not treat the symbolic store call, callback handle, or true constructor option as evidence that the target path ran successfully.
