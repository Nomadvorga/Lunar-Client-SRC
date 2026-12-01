# Task 16 — CROSSHAIR generated texture argument flow

Status: **NEW STATIC PROOF; native/runtime boundary remains open.**

One requested path is resolved: the native crosshair child supplies a generated bitmap to its texture helper, which converts that exact `image` field through the bridge factory and passes the resulting texture together with its stable identifier to `bridge$loadTexture`. Original bytecode additionally resolves the main/outline scheduling distinction, reload visibility, and the limited cleanup guard. No target code, client, native library, or service was executed.

## Scope and prior evidence

Read before tracing:

- `decompiled/agent45-wave2/README.md:5-13` — ownership, static-only constraints, flow deliverables.
- `fabric-mod/docs/deobfuscation/README.md:171-207` — behavioral and runtime evidence boundaries.
- `fabric-mod/docs/deobfuscation/REAL-MODULE-FLOWS-BATCH-01.md:7-61,163-169` — existing native options, generated main/outline bitmaps, cleanup, and partial status.
- `fabric-mod/docs/deobfuscation/REMAINING-MODULE-FLOWS.md:36` — existing CROSSHAIR render/classification boundary.
- `fabric-mod/docs/deobfuscation/RESOURCE-LOADING.md:9-16,54-64` — texture-manager/identifier bridge contract.

The old module guide already states that textures are generated and deleted. This report does **not** count that statement again as new proof. The additions are the concrete supplier-to-upload operands and descriptors, the outline worker-to-`bridge$submit` lambda route, the readiness expression during reload, the ignored upload Boolean, and the exact extent of cleanup suppression. Friendly/enemy classification and the Elytra gate were not selected.

Only `decompiled/agent45-wave2/16-crosshair-flow/` was written. The destination did not contain existing work at inspection. No shared source, admission, guide, candidate, or build output was edited.

## Inputs and identities

Original input: `lunar-original.jar`, **58,984,756 bytes**, SHA-256:

```text
6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441
```

For compact reading, the following report-local labels expand to exact JVM owners. They are not recovered original names:

```text
C = com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/HCOOHOOCIIIHOICIOCHCOCCOIIIIIH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
H = com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/HCOOHOOCIIIHOICIOCHCOCCOIIIIIH/ICOIIRIRRICCHHCCHRIHCHIROCOOHO
U = com/moonsworth/lunar/client/util/IOOIRIRICCIHRCHRIRIROHIRHICROH
F = com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
M = com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CRIHCRIRROOHHOHCCHOCIICHHIRRHR/OHICCRROROHOORIOHHOIHIHHIRCOHC/OICHIRCRICRRCCOCCIRIIOCOOHOHCR
I = com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ORRHOCCIOCCOHRHRRCRHRCROROCIOI/HHHIHHHCCHIORIOORIHOICHOORCOOR
```

`evidence/input-manifest.json` records all eight inspected original class entries, byte lengths, original class hashes, navigation source paths/hashes, and javap capture hashes. Important original class hashes:

- H: `27dd1ef7ca1a7f9b9d8918d8c2196a896cbc0ab5136142d2b2341c66f50f656a`
- C: `9f91872fa5d7cbd92254f31ee022e733a1c413d25221c164b17266643f3c6801`
- U: `cbd7cebaecbb3a6170fc14e0734d994a911182455a6a888c5bb2de97a9c29e4b`

Navigation sources are `decompiled/render-complete/readable/<owner>.java`. The original JAR is authoritative for descriptors, offsets and synthetic method identities. Decompiled source line numbers below refer to those navigation files, not the original class LineNumberTable.

## New argument proof

Each row in `evidence/flow-proof.json` contains the **expanded original owner, full JVM method descriptor, source range/hash, capture location, and exact instructions at the stated offsets**. The following is its readable interpretation.

1. **Constructor binds two different policies and suppliers.** In C's private constructor, offsets **441 / 446 / 447** construct H with the bound base supplier and `false`; offsets **468 / 473 / 474** construct the outline helper with the bound outline supplier and `true`. Constructor descriptor:

   ```text
   (Lcom/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/HCOOHOOCIIIHOICIOCHCOCCOIIIIIH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;ZLcom/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/HCOOHOOCIIIHOICIOCHCOCCOIIIIIH/HRIIORRRCCIIHRRIOHOHHIHROCIOHI;)V
   ```

   C bootstrap 0 binds `CRHHCRIHICICCRIOHIRCOHCOIIIHHI()Ljava/awt/image/BufferedImage;`; bootstrap 2 binds `IRHCIOIRCRRORHICHHIHRRRCHIRHOH()Ljava/awt/image/BufferedImage;`. This is actual argument binding, rather than an inference from the settings schema. Source C:62-68; capture `crosshair-child.javap.txt:1297-1320,3620-3633`; proof TEX-01.

2. **The identifier and both upload arguments have concrete sources.** H's constructor `(Ljava/lang/String;Ljava/util/function/Supplier;Z)V` lowercases the child id with `Locale.ROOT` at **35**, combines `custom_crosshair_` at **43**, invokes `I.create(namespace,path)` at **48** with namespace `lunar`, and stores the result at **51**. C's outline id adds `_outline` at **462** with bootstrap recipe `\u0001_outline`. In `H.update()V`, **46** reads that same identifier field, **53** reads `image`, **56** converts the image, and **61** passes identifier plus converted texture to the manager. Source H:25-31,86-102; proofs TEX-01/02/10.

   Exact factory invocation at H.update **56**:

   ```text
   com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC:(Ljava/awt/image/BufferedImage;)Lcom/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CRIHCRIRROOHHOHCCHOCIICHHIRRHR/OHICCRROROHOORIOHHOIHIHHIRCOHC/CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
   ```

   Exact upload invocation at H.update **61**:

   ```text
   com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CRIHCRIRROOHHOHCCHOCIICHHIRRHR/OHICCRROROHOORIOHHOIHIHHIRCOHC/OICHIRCRICRRCCOCCIRIIOCOOHOHCR.bridge$loadTexture:(Lcom/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ORRHOCCIOCCOHRHRRCRHRCROROCIOI/HHHIHHHCCHIORIOORIHOICHOORCOOR;Lcom/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CRIHCRIRROOHHOHCCHOCIICHHIRRHR/OHICCRROROHOORIOHHOIHIHHIRCOHC/CRHICOOOCRHRIIHHOHHCRHICHIHROC;)Z
   ```

   The factory's declared dynamic-texture return interface extends the base texture parameter interface (`dynamic-texture.javap.txt:4`), closing that type boundary. The concrete version-specific factory implementation is not resolved here.

3. **The main supplier executes in the caller; the outline supplier uses a worker then bridge submission.** `H.HOIOHOHORIOIOCCOCHORHCICHRRCRO()Z` chooses on its constructor policy bit at **32**. The false branch invokes `Supplier.get()` at **55**, stores the `BufferedImage` at **63**, and directly calls `update()V` at **67**. The true branch constructs a Runnable at **39** and passes it to `ThreadPoolExecutor.execute` at **44**. H bootstrap 1 binds the original synthetic method `OIOOHRIOICCRRCCROORIHRRRRIRROR()V`; that body invokes the supplier at **5**, stores the image at **13**, binds `this::update` at **17** through bootstrap 2, and passes the Runnable to U at **22**. `U.COCRHOOHOCCIIRORRHHCRCHOHHCHCI(Ljava/lang/Runnable;)V` forwards the unchanged argument at **4** to `bridge$submit(Ljava/lang/Runnable;)V`. Source H:66-83 and U:89-95; proofs TEX-06/07/08/09; bootstrap evidence is retained independently of CFR's reconstructed lambdas. This establishes submission only, not callback execution, a particular thread, or ordering.

4. **The helper's `loaded` flag is not upload-success proof.** `H.update()V` optionally deletes the old identifier at **27**, clears `loaded` at **34**, calls `bridge$loadTexture` at **61**, performs **`pop` at 66**, then stores **`loaded=true` at 69**. A normally returned `false` follows the same state path as `true`. Exception handler range `[8,72)` targets **85**; both the normal path (**74/79**) and exception path (**88/93**) clear the image and in-flight flag. Source H:86-102; proof TEX-10, capture `texture-lifetime.javap.txt:489-541`. A bridge exception is rethrown at **97**. A supplier exception occurs before `update`'s try/finally and is not covered by that handler.

## Reload, visibility and cleanup lifetime

Report-local state labels correspond to original fields as follows:

| Label | H field | Constructor value |
| --- | --- | --- |
| identifier | `HOCHOOIRIHHCCOORROORHHRRHCOIIO` | generated identifier, final |
| policy | `RRORHROHRCHRRIROHRRRHRICCRICOH` | false main / true outline, final |
| dirty | `RHCIIORHCIHCROCHCCROCIRIRHCIRH` | true |
| building | `OOOHHICCCCCICHRHIHCRRHRHOOOHIH` | false |
| pendingTime | `RICCRHHRIOIRRRCCIOIRRRROHHIHRC` | -1 |
| loaded | `loaded` | false |
| image | `image` | null, volatile |

These labels describe local control flow and do not rename the original classes or fields.

| Original method and descriptor | Offsets | Proven operation / condition |
| --- | --- | --- |
| `H.reload()V` | 1,4,8 | Sets pendingTime from `System.currentTimeMillis`, then calls the promotion check. It does not generate, upload or delete a texture. |
| `H.HHORIIOIIHRIHHCRCRRICOOIIOCIRH()V` | 8,15,23,34,38,45,50 | Returns for absent timestamp or building. Otherwise policy=false promotes immediately; policy=true promotes only at elapsed >=500 ms, setting pendingTime=-1 and dirty=true. |
| `H.HOIOHOHORIOIOCCOCHORHCICHRRCRO()Z` | 20,25,70-100 | Consumes dirty, sets building, starts the chosen generation path; returns `loaded && !building && pendingTime == -1`. |
| `H.HHIORIOCRORIROCOIIRRRICCIRICOI()Ljava/util/Optional;` | 1,8,11,15 | Returns the owned identifier only if the readiness expression is true; otherwise `Optional.empty`. |
| `H.RHRRHIRCOOCRIRRCOICHCICIOHHOCH()V` | 4,9,14,19,26,41,48 | Resets pendingTime=-1, dirty=true, building=false, image=null; if loaded, deletes the same identifier then sets loaded=false. |
| `H.update()V` | 1,4,7 | Checks building before its try/finally; if building=false it returns before any upload, deletion, or finally cleanup. |
| `C.HIHIOORROORIICRIHCRIIHRRHIRHOR(Z)V` | 8,15,20;27 | false cleans both helpers and child image cache; true requests reload. |
| `C.OHHRCIHOCRCIOOOOIOCCCRHHHOIIRH()V` | 1,8,15,20 | Calls superclass, then cleans both helpers and child image cache. |
| `C.reload()V` | 4,17,35,42,52 | Always reloads main; reloads outline only when option enabled and thickness>0, otherwise cleans outline. |

Supporting source: H:33-102, C:157-184. Proofs TEX-03 through TEX-14 retain exact operands.

Consequences under the stated local state conditions, inferred from those instructions:

- Starting from a stable loaded outline (`dirty=false`, `building=false`, `pendingTime=-1`), reload makes the getter empty during the <500 ms window. The old registration remains until replacement update or cleanup: getter visibility and texture-manager residency differ. Once promoted, it stays empty while building. This is a poll-driven wall-clock check, not a timer callback.
- This is **not** a universal 500 ms first-load delay: dirty is initially true and the acquisition method does not require pendingTime=-1 before starting a dirty build. First acquisition may start immediately. A reload during a build leaves a timestamp outstanding, and readiness remains false until that timestamp is promoted on a later poll.
- Cleanup suppresses a queued update **only if building is still false when update runs**. It does not cancel the already submitted worker. A worker can still compute/write `image` after cleanup; the early-return path at update **7** does not clear it. This is a static conditional consequence, not an observed leak or race.
- Only `image` is volatile within H; the remaining state fields are plain fields. There is no stored Future, generation counter or generation identity check in this eight-field/eight-method helper. Consequently these instructions do not prove old callbacks safe across a new build after disable/re-enable, or visibility/ordering across arbitrary thread interleavings.

The draw consumer is also explicit: C's native draw method invokes the main getter at **35** and returns at **48** if empty; the outline getter is requested separately at **704**. Full descriptor:

```text
OOCOIOIHCHOOHHROIHHRIRHIOCCOHO:(Lcom/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CRIHCRIRROOHHOHCCHOCIICHHIRRHR/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;FFZ)V
```

Source C:186-247; proof TEX-15. The two image fields have different lifetimes: C's base supplier stores its bitmap in the **child** cache at **407**, then returns it; H stores/clears its own upload image. C's outline supplier reads the child cache at **35**, regenerates base at **46** if needed, and clears the child cache at **53**. Thus `H.update` clearing H.image does not prove the bitmap is no longer retained by C. Source C:251-294,304-339; proofs TEX-16/17.

## Validation and measurements

- Tool: JDK `C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/javap.exe`, reported version **21.0.11**; options **`-classpath <original-jar> -p -s -c -v <owner>`**.
- **8** selected original classes captured and hashed; no full-JAR regeneration.
- **17** proof rows, **101** method/descriptor/offset operand checks, **4** bootstrap implementation-handle checks.
- **113 passed / 0 failed** final checks: 8 capture/class-hash checks + 101 offset checks + 4 bootstrap checks.
- Compiler options, emitted classes and strict recovered-class comparison: **not applicable** to this flow task; no compilation or source recovery was claimed.
- Two verifier development failures remain recorded: CRLF instruction parsing/ordered-dictionary lookup, then an overloaded draw-method ambiguity. The parser was corrected and the full descriptor supplied; final validation passed. No target or shared-file write resulted from either failure.
- Exact javap invocations are in `evidence/commands.txt`; shell entrypoints, diagnostics, and inspection commands are in `evidence/run-log.md`.

`verify-evidence.ps1` checks frozen javap captures and known original class checksums. It is a static evidence consistency check, not a runtime test, independent whole-program proof, or behavior oracle.

## Remaining boundary and next action

**Resolved:** generated bitmap supplier -> helper image field -> factory conversion -> texture-manager upload arguments; stable identifier reuse for replace/delete; local reload/readiness/cleanup state.

**Unresolved:** concrete version-specific factory/texture-manager implementation; actual callback activation, scheduling thread and execution order; native/GPU upload success, texture residency and disposal semantics; generation overlap after a new build; option-listener and module lifecycle invocation order. The ignored bridge Boolean prevents upgrading local `loaded` to native success evidence. No framebuffer parity, Fabric integration, whole-client readiness or original-source identity is claimed. Apollo option declarations were not used as proof of native rendering.

Next static action: inspect original version-provider/mixin implementations behind `F.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(BufferedImage)` and `bridge$submit(Runnable)` to establish implementation ownership and ordering guarantees, then trace whether the caller prevents overlapping helper generations. This task did not launch those implementations.

## Exact created files

All paths below are relative to this owned directory:

1. `REPORT.md`
2. `result.json`
3. `capture.ps1`
4. `verify-evidence.ps1`
5. `evidence/input-manifest.json`
6. `evidence/commands.txt`
7. `evidence/run-log.md`
8. `evidence/flow-proof.json`
9. `evidence/validation.json`
10. `evidence/texture-lifetime.javap.txt`
11. `evidence/crosshair-child.javap.txt`
12. `evidence/dispatch.javap.txt`
13. `evidence/texture-manager.javap.txt`
14. `evidence/texture-factory.javap.txt`
15. `evidence/dynamic-texture.javap.txt`
16. `evidence/identifier.javap.txt`
17. `evidence/bridge-accessor.javap.txt`
