# Task23 — Bossbar event arguments and entry lifetime

Status: **NEW_STATIC_PROOF; runtime delivery remains unproved.** This retry preserves the partial files in `../` and creates only `attempt-02/`. No migration slot24 work was repeated. The user supplied the current 667-identity admissions-017 context; no recovery/admission decision depends on it and no admission or shared verifier was changed.

The newly resolved ownership boundary is the transfer of **the same mutable boss-entry reference** from the external bridge list into the module's retained list, including the counter decrement **during eligibility evaluation before painting**, and the separate live draw invocation `(matrix, x, rowY + 9, red, green, blue)`. No health/progress argument is assembled by this HUD implementation at that invocation. The concrete entry renderer and the cancellation-event producer remain unresolved.

Here, “decrement”, “age” and “mutation” describe the original code's delivery of `n - 1` to the integer mutator on that same receiver. Whether the concrete implementation stores that value, and whether these calls execute, remain unproved. The object is retained as an interface reference; this is not a proof of its internal state representation.

## Inputs and identities

Original input: `lunar-original.jar`, 58,984,756 bytes, SHA-256:

```text
6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441
```

Original classes were read with JDK `javap 21.0.11`, options `-p -c -s -l -v -classpath <original JAR>`. No target class, native code, client or service was executed; no compiler, dependency installation or network was used. This is a flow analysis, with zero emitted/recovered/admitted target classes and no strict roundtrip claim.

`evidence/owners.json` retains all 12 exact internal names, physical `.class` entries, class SHA-256, full upstream source paths/hashes, forked navigation-source paths, and javap capture hashes. The module and nested display share this source:

```text
decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java
```

Its SHA-256 is `811ba77d96d4bf5cd1344ab9e2cd3727e5950a398c699687586f5390cc3d7b70`. Forked, unchanged copies are `sources/module.java.txt` and `sources/display.java.txt`.

Critical original class hashes:

| Capture alias | Original class SHA-256 |
| --- | --- |
| module | `7592d68e2bcc37fc1d8bfde6d11eab01b8ee9194570930dcecad90e8f2bd9ca6` |
| display | `6a3c451c7b1ed16512aafda8e69576c7d41cbd3805c302f2813e4807e2c97017` |
| entry | `bf80225f8971f60627fba8d6ecad7acba7f57f3c7e1f23f1b380bd14f3347cc2` |
| event | `32daef00136f65de67597578867278538357c57aad70812c36e5c0bd20477110` |

The following aliases are report-local exact-name substitutions. They never rename an original class. Full names/descriptors also appear without substitutions in `evidence/static-assertions.json`.

```text
P = com/moonsworth/lunar/client
B = com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC
H = P/OHICCRROROHOORIOHHOIHIHHIRCOHC
M = H/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
D = M$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
E = P/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOOIOHCCCRHHIIRHHIORRIOIRORICO/RHRIIIOICIOOICOHOIHHIIRORHORIR
R = P/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
K = B/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CRIHCRIRROOHHOHCCHOCIICHHIRRHR/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR
T = B/RRHICHRIRRRCORIIIOICHIOIROCCRO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
I = H/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/HRIIORRRCCIIHRRIOHOHHIHROCIOHI
S = H/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
U = H/CRRRHIIOROHIIOHRHHHRHOHIHCROHC
C = P/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/OOOIOHCCCRHHIIRHHIORRIOIRORICO
F = B/OICHIRCRICRRCCOCCIRIIOCOOHOHCR/CRRRHIIOROHIIOHRHHHRHOHIHCROHC
```

In the method table, `L@D;` means `L` + the complete expanded internal name `D` + `;`; apply the same literal substitution for other `@` tokens. These are exact descriptor templates, not guessed signatures. All offsets are decimal bytecode PCs, and source lines are current readable Java lines, **not original LineNumberTable values**.

## Proven boundaries

| Boundary | Exact member/descriptor template and original PCs | Source navigation |
| --- | --- | --- |
| Owned cancellation callback | `M::<init>()V`: event Class literal 120, captured `this` 122, `invokedynamic #66` 123/bootstrap 0, inherited `handle(Ljava/lang/Class;Ljava/util/function/Consumer;)V` 128. Bootstrap 0 uses `REF_invokeVirtual M::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(L@E;)V`. | `sources/module.java.txt:37–45`; `evidence/module.javap.txt:268–359,500–505` |
| Actual cancellation value | `M::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(L@E;)V` has exactly four instructions: `aload_1` 0, `iconst_1` 1, `E.setCancelled(Z)V` 2, `return` 5. The inherited setter writes `cancelled:Z` at 2. No option read is in this callback. | `sources/module.java.txt:43–45`; `sources/cancellable.java.txt:29–32` |
| Default priority | `H/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC::handle(Ljava/lang/Class;Ljava/util/function/Consumer;)V` pushes 100 at 3 and calls the three-argument overload at 5. This proves the local default, not execution order against other listeners. | `sources/moduleBase.java.txt:224–237` |
| Display ownership | `M::<init>()V` creates `ArrayList` at 93 and assigns the final instance list at 100; creates `D(this)` at 107–112 and attaches it under the HUD key at 115. | `sources/module.java.txt:35,37–40` |
| Eligibility before paint | `S::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(L@R;)V` invokes `I.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(ZL@U;)Z` at 398 and only on success invokes the painter at 411. The contract delegates the same boolean to `CCHCCRIHHCROOCROOIHHOOORCOOHIO(Z)Z` at 34. | `sources/sharedRenderer.java.txt:285–286`; `sources/hudContract.java.txt:37–43` |
| Actual paint arguments | `S::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(L@R;L@I;Z)V` delivers event, computed X and Y getters at 43/49 and the same mode boolean at 54 into `(L@R;FFZ)V` at 55. | `sources/sharedRenderer.java.txt:290–298` |
| Mode branch | `D::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(L@R;FFZ)V` can return through its independent gate at 20. Boolean slot 4 chooses preview at 30 or live paint at 112; the latter receives the event's matrix, X and Y. | `sources/display.java.txt:86–105` |
| Preview bypasses mutation | `D::CCHCCRIHHCROOCROOIHHOOORCOOHIO(Z)Z`: true returns true at 4–5 before clearing, provider access or counter mutation. | `sources/display.java.txt:130–142` |
| Provider-to-retained reference | Same `(Z)Z` method: clears only module list at 13; external facade getter 18; external `IORICCOHRORHOIROROHOCRCORCHORI()Ljava/util/List;` 21; entry is slot 3 at 50; validation 53; decrement helper with `aload_3` 88/call 89; **same** `aload_3` 99/list `add` 100. There is no clone or counter snapshot copy on this path. | `sources/display.java.txt:135–141` |
| Counter acceptance | `D::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(L@T;)Z`: counter read at 1, Optional name at 8; PCs 16/21/25 prove `(namePresent && n == -1) || n > 0`. | `sources/display.java.txt:167–170` |
| Counter mutation | `D::OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(L@T;)V`: rereads counter at 1, compares to `-1` at 9, computes `n - 1` at 13–15 and invokes `T.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH(I)V` at 16; `-1` returns at 21 without a setter. | `sources/display.java.txt:172–177` |
| Live entry draw | `D::CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(L@K;FF)V`: stack PCs 193/195/196/197–200/201/203/205 are retained entry, matrix, X, `rowY + 9`, R, G, B; PC 207 calls `T.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(L@K;FFFFF)V`. The target declaration is abstract. | `sources/display.java.txt:144–154`; `sources/entry.java.txt:10–27` |
| RGB channels | Live method calls `C.RCOROIRCCIOOIOHIOICHOHIHCRIRRO(F)F` 78, `C.ROOHICICCOOOCHOHCCRCCIRHCHOHCI(F)F` 126 and `C.RRIRRIHICRHRRHORRCIRIRRCRHHROR(F)F` 174 with `x + rowY`; stores results in slots 6/7/8. Their original methods extract `(packed >> 16) & 255`, `(packed >> 8) & 255`, `packed & 255`, then divide by `255.0f`. | `sources/display.java.txt:148–152`; `sources/colorSetting.java.txt:257–267` |
| Text is a separate color route | Live method obtains component at 234, optional provider at 253, bootstrap 2 function at 256, white fallback `16777215` at 264. Synthetic `D::CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(L@F;)Ljava/lang/Integer;` passes `16777215` to `F.getBossTextColor(I)I` at 3; default interface method returns its argument at 0–1. Live text draw at 319 receives matrix, component, centered X, rowY, that integer, true; descriptor `(L@K;Lnet/kyori/adventure/text/Component;FFIZ)F`. | `sources/display.java.txt:155–160`; `sources/textColor.java.txt:27–29` |

### Lifetime conclusions and their limits

The eligibility path tests `valid && (renderBar || namePresent)` before aging and retaining a reference. `renderBossText` does not participate in that collection filter. Consequently even an entry whose bar and text will both be skipped can be retained and aged if its name is present. The draw-side gate at PC 20 is also downstream of the shared eligibility call, so a successful refresh can mutate entries even if the subsequent display call returns there. These are conditional static paths; actual settings, provider state and successful virtual dispatch were not observed.

The counter is reread in the decrement helper. **If both reads return 1**, the object is retained after receiving setter value 0, with no subsequent counter revalidation in the live paint loop. A later eligibility call can drop it if the provider still exposes it with counter 0. A named entry whose reads return `-1` is retained without decrement. This establishes mutation per successful non-preview eligibility evaluation, not once per tick, frame, second or network update. Getter stability, aliasing elsewhere and concurrency are not established.

The original loop increases Y by 19 at 329–333 but reports height `size * 16` at 347–356. Both values are preserved as evidence; this work does not repair that difference.

### Health and color delivery boundary

The live bridge descriptor has exactly five floats after the matrix: X, Y and three normalized RGB values. No extra health, progress, alpha or partial-tick float is supplied at PC 207. All 11 original display methods were parsed, yielding seven direct calls to the entry interface; none calls its two float getters `HOROCIIORHOIRHORHHCHOIIRHHHCRH()F`, `ROCIOHROHCRIHOCCHRHCRIRIIRIOII()F` or float setter `RHRIIIOICIOOICOHOIHHIIRORHORIR(F)V`. Their semantic names are not inferred here. Any actual fill/health state is therefore not resolved by this HUD call site and requires the concrete entry implementation.

Preview is independent: `D::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(L@R;FF)V` uses literal width 182 at 113 and `int(1.0f * (182 + 1)) = 183` at 121–129 for the fill call at 207. Its fixed fill is not evidence about live health.

For live drawing, `customBossBar=false` selects RGB components of `M.HCOHCIROHOCOOIIOIOIORHOHIRIRHH:I`; original `<clinit>()V` selects `-898574` for internal `MC_VERSION <= 1`, otherwise `-1`, at 26–39. With custom color enabled, all three channel getters receive `x + rowY` before the draw's added 9; each row's `rowY` has the preceding 19-step increments. No claim of atomic sampling across the three color calls is made.

## Difference from existing guides and unresolved delivery

- `fabric-mod/docs/deobfuscation/HUD-EVENT-FLOWS.md:105–142` establishes the shared HUD route and typed FPS refresh. This report adds Bossbar's concrete entry-reference flow, mutation ordering, sentinel handling and exact live draw operands from original Code.
- `fabric-mod/docs/deobfuscation/roundtrip/hud-modules-v9.md:28–36` records the excluded Bossbar recovery closure. Nothing here changes that exclusion or asserts original-source identity.
- `PROFILE-SETTINGS.md` already owns migration slot24 semantics. That route is excluded from the findings and assertions.
- Retained existing reference-index rows contain **zero direct `new E` sites**; retained inheritance rows contain **zero direct implementors of `T`**. These are scoped, hash-pinned index observations, not proof that transformed/external/reflective code cannot produce an event or implement the bridge. The callback establishes `setCancelled(true)` if called; it does not establish that a game hook emits this event or honors cancellation. No listener-priority race or event-bus inheritance delivery is resolved.

Next action: obtain already-authorized repository evidence for the version adapter/transformation that implements `T` and emits `E`, then bind concrete receiver, health storage/fill arithmetic, event construction and cancellation-consumer checks. Do not infer these missing boundaries from names or this static path.

## Verification, diagnostics, and inventory

Final `verify.ps1` result: **PASS**, 12 original class/capture/source integrity groups, **43 total assertion groups**, **164 exact-PC instruction assertions**, zero failed groups. It checks physical class bytes directly in the original ZIP, javap's embedded class checksum/entry identity, capture hashes, original and copied source hashes, pinned index/guide inputs, method names and full descriptors. It then writes and rereads `verified-inventory.json`, checking every listed file's byte length and SHA-256. The inventory excludes itself to avoid a recursive hash.

Selections retained: 284 reference rows, 4 inheritance rows, 32 method rows, 13 field rows, 24 bootstrap-linkage rows, and 2 existing registration-site rows. Selection is a literal OR of module/entry/event internal names, so these counts include other owners whose operands or descriptors mention the selected types; they are not runtime edge counts.

Two initial local assertion-tool failures are retained: `evidence/static-assertions.failed-01.json` (CRLF instruction-line parsing), and `evidence/static-assertions.failed-02.json` (setter CP expectation #2 instead of original #3). The parser was corrected for CRLF; the field expectation was corrected to exact original CP #3 after inspecting the capture. No original bytecode, shared oracle, acceptance criterion or target behavior was changed. An initial `python --version` probe failed because Python was unavailable; all evidence collection/verification uses PowerShell and javap.

Reproduce from repository root, using PowerShell 7:

```powershell
& './decompiled/agent45-wave2/23-bossbar-flow/attempt-02/collect.ps1'
& './decompiled/agent45-wave2/23-bossbar-flow/attempt-02/verify.ps1'
```

`collect.ps1` uses the preserved, hash-recorded `../evidence/owners.json` for its nine seed identities, adds three explicitly named support owners, and writes only this attempt. `evidence/commands.txt` records the actual javap commands. `COMMANDS.md` records retry execution and diagnostics. `result.json` contains the machine-readable result; `LIMITS.md` is the explicit limits checklist. **`verified-inventory.json` is the exact changed-file list**, including scripts, report, machine result, captures, forked source navigation and preserved failed-check diagnostics. Every listed file is new within this retry directory; parent partials and shared inputs are untouched.
