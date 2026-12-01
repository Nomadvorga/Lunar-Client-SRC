# Task29 — FREELOOK/SNAPLOOK release argument and camera-state lifetime

Status: **BOUNDED_NEW_PROOF**. Original-JAR disassembly closes the keyboard input action → key dispatch → release boolean → FREELOOK stop / SNAPLOOK release callback edge. This is static argument/lifetime evidence, not recovered source, an admission, or runtime activation evidence.

The gateway-retry instruction arrived after the initial five disassemblies were captured. Those root artifacts remain intact. Retry work is under `attempt-02/`; its first failed checker and all subsequent runs are preserved. The user supplied admitted baseline **667 identities, record017** as context; this task does not audit or modify that baseline.

## Comparison with existing evidence

Before disassembly, read `decompiled/agent45-wave2/README.md`, `fabric-mod/docs/deobfuscation/README.md`, and the relevant existing guides:

- `fabric-mod/docs/deobfuscation/RESTORED-MODULE-BATCH-02.md:14–43` describes defaults, owner-local start/stop/mouse behavior and says the pure camera model is ported while client wiring remains. It does not identify the producer or meaning of the release callback's boolean.
- `fabric-mod/docs/deobfuscation/REMAINING-MODULE-FLOWS.md:39` explicitly leaves toggle-vs-hold semantics, input priority, camera writes and guaranteed restoration open.
- `fabric-mod/docs/MODULE-DEOBFUSCATION.md:145,196` lists camera/input hook requirements for FREELOOK and SNAPLOOK. The native-module trace provides the exact SNAPLOOK owner; it is navigation evidence, not an execution claim.

**New delta:** the release boolean is the result of a wall-clock duration comparison, not physical key state, module activation, or a camera-provider result. FREELOOK consumes that value and deliberately resets the duration timestamp on an already-active press. SNAPLOOK accepts but never reads the value, and instead queries the opposite key through the input-provider interface. The chain is verified through the exact FREELOOK `stop()V` perspective setter invocation and both SNAPLOOK release setter invocations.

## Frozen inputs and tools

Original `lunar-original.jar`: **58,984,756 bytes**, SHA-256:

```text
6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441
```

`inputs.json` freezes 16 primary inputs: five original class entries, their five navigation sources, the original JAR, the wave instructions, three primary guides, and the existing bytecode-index report. Each has a path, size and SHA-256. The static checker rehashes all 16, including class entry streams directly from the ZIP. Additional navigation reads/searches are identified below; conclusions are established by the five frozen original classes. `verified-inventory.json` hashes every delivered artifact except itself and explicitly inventories itself without a recursive self-hash.

Tool: `C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/javap.exe`, version **21.0.11**. Arguments: `-classpath D:/projects/Lunar-client-crack/lunar-original.jar -c -p -s -v <exact binary class name>`. Full argument arrays, exit codes and output paths are in root `commands.json` and each completed check run's `commands.json`. No compiler was needed; no target class, client, native code or service was executed. No network or private data was accessed.

## Exact owners

The aliases in this report are only reading aids; inventories retain original identities and full descriptors.

| Alias | Original internal owner |
| --- | --- |
| FREELOOK | `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CCIHRCIHIIRIRCCRORROORHRRRICCC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO` |
| SNAPLOOK | `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/HCCROCCCIOOCIORICICOICCCCIIIOI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` |
| Dispatcher | `com/moonsworth/lunar/client/IHRRIHORRHOCOIOROOCIHROHHCOIRH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC` |
| KeyBase | `com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/COIRICIRIIORIRCORHOHICHOHHHRHO` |
| KeySetting | `com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/COOCOOOHIOOOOCHRIRIRORHOHIOCHR` |

Original entry hashes are respectively `4ddeb476374bbc1ad9bcefb4a3d3db70294b4dd556fedb7df85d858fa7b9e176`, `ad1edef38636dfd9528d787aabff0fe65f40a5f595aae8f592447638589d3754`, `3f302c8aec753bc52579ca24de7c046253cadae0c65b8a2ea902ddb48ef56907`, `684325381a819d096805d1546606c39c43b2b5b444ed44840c0def2b2dbc6d93`, and `16e3540dfc60c3da130c55600d6528f6ad22d31db439441900d89f87deb376f3`.

## Closed argument and dispatch chain

### 1. Input action, provider key query, and a distinct latched key flag

Dispatcher method `HRIIORRRCCIIHRRIOHOHHIHROCIOHI` has full descriptor:

```text
(Lcom/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;)V
```

At PCs **35/38**, the method reads the event action and compares it with enum operand `DOWN`; PCs **44/48** supply `iconst_1` / `iconst_0`. PC **49** invokes Dispatcher `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` with full descriptor:

```text
(Lcom/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/HCOOHOOCIIIHOICIOCHCOCCOIIIIIH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;Lcom/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/COIRICIRIIORIRCORHOHICHOHHHRHO;Z)V
```

The helper matches the configured key at PCs **1–11**. Its owner-enabled check is PC **23**, with early returns for owner/screen-related gates through PC **59**. At PC **61**, `KeyBase.isKeyDown()Z` dispatches to KeySetting's override. That override obtains the key enum at PC **10**, obtains the input provider at PC **14**, then at PC **18** invokes:

```text
com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/HCOOHOOCIIIHOICIOCHCOCCOIIIIIH/CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC:
(Lcom/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/HCOOHOOCIIIHOICIOCHCOCCOIIIIIH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;)Z
```

This proves a provider query, not which external implementation supplies its result. Separately, the helper writes `KeyBase.IOHRIORHHRCOHCOROCRCOIIOOOORRC:Z` through `HHHICCOCCOHIICCHRIHIOOOHHHROHH(Z)V`: `true` at PCs **86/87**, `false` at PCs **161/162**. `KeyBase.isDown()Z` reads that same field at PC **1**. It is a dispatch latch, distinct from the provider query and FREELOOK/SNAPLOOK `active:Z`.

Evidence: `dispatcher.javap.txt:345–514`, `keysetting.javap.txt:710–735`, `keybase.javap.txt:836–863`; navigation sources under the exact owner paths above, respectively lines **46–87**, **124–133**, **169–176**.

### 2. The release callback boolean means elapsed <= threshold

In the Dispatcher helper, a permitted DOWN path stores `System.currentTimeMillis()J` at PCs **79/82**, sets the latch, then invokes the press `Runnable.run()V` at PC **133**. The release branch requires a set latch (`isDown()Z`, PC **143**) and a false incoming action boolean (PCs **156/157**); it clears the latch before callbacks.

PCs **165–178** compute `currentTimeMillis - storedTimestamp`, compare against the long-converted integer threshold, and PC **179** is `ifgt 235`. The <= path pushes `iconst_1` at PC **225** and calls `BooleanConsumer.accept(Z)V` at PC **226**. The > path pushes `iconst_0` at PC **278** and calls the same interface member at PC **279**.

The owner-taking KeyBase constructor's full descriptor is:

```text
(Lcom/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC;Ljava/lang/String;Lcom/lunarclient/dfu/serialization/Codec;Ljava/lang/Object;)V
```

Its PCs **33/36** store `sipush 200` into `OHRHCCIHCOOIOROOHIOOHRIIHHRIOI:I`. Therefore **200 ms is the constructor default**, not a claim that public mutation can never change it. The comparison is inclusive at the threshold and uses wall-clock subtraction with **no nonnegative lower-bound check**. Repeated DOWN events can reset the timestamp; the checked press branch does not require the latch to have been false. Actual event repeat/cadence is unknown.

Evidence: `dispatcher.javap.txt:425–514`, `keybase.javap.txt:307–347`; navigation Dispatcher **65–85**, KeyBase **34–41**, **159–166**, **179–186**.

### 3. FREELOOK's callback binding consumes that duration flag

FREELOOK configuration method `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` descriptor:

```text
(Lcom/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;)V
```

PC **57** creates the press Runnable, registered at PC **62**. Bootstrap **5**, handle **#140**, identifies original synthetic target `FREELOOK.RIIIIOOIHRIROOICRROHCHCHOOOCRC()V`. PC **66** creates the BooleanConsumer registered at PC **71**. Bootstrap **6**, handle **#139**, identifies `FREELOOK.IIHCHIIHCOIICRRCIOCOIRHHHHHRHR(Z)V`. KeyBase's registration methods append to their respective lists at PC **5**; the getters used by the dispatcher read those same fields at PC **1**. The linkage is therefore tied to the consumed callback list, not merely an unconnected MethodHandle.

In the press target, PCs **1/4** test `active:Z`. The inactive path invokes `start()V` at PC **8**. The already-active path pushes **`lconst_0` at PC 18**, then calls the key timestamp setter `IOHORHROICOIIHOCIHCRCCIOHHIHRH(J)V` at PC **19**. This occurs after the dispatcher's current-time store and overwrites it.

The release target reads `CIRCHROORICIOCOHIIIRHIHCORHHCC` (`toggleKeyFreelook`) at PC **1**. Branches **10/14** return at PC **17** only when both the option and callback argument are true; otherwise PC **19** invokes `stop()V`.

Consequences, conditional on delivery and passing the dispatch/start gates:

| Option / state | Release behavior |
| --- | --- |
| Toggle off | The callback invokes `stop()V` for either duration flag. |
| Toggle on, new successful activation, elapsed <= sampled threshold | The callback returns without stopping; module activation can outlive the key latch. |
| Toggle on, new activation, elapsed > sampled threshold | The callback invokes `stop()V`; a long hold releases normally. |
| Already active, another permitted press | Timestamp becomes `0L`; the next callback stops when `currentTimeMillis - 0L` exceeds the threshold. No invented immediate press-time stop is needed. |

Evidence: `freelook.javap.txt:986–997,1141–1181,1278–1287`; `keybase.javap.txt:430–458,923–950`; navigation FREELOOK **120–135**, KeyBase **54–61**, **199–206**. The comparison uses the original synthetic names hidden by CFR's lambda rendering.

### 4. The reached camera-setting call and its lifetime limits

FREELOOK `start()V` returns on its null-player guard at PC **6** or replay/helper result at PC **27**. Only the continuation sets `active:Z` at PC **30**, captures yaw/pitch at PCs **43/56**, stores perspective at PC **74** (an emote-related branch may replace it with zero at PC **112**), and invokes the configured perspective setter at PC **137**.

`FREELOOK.stop()V` reads the saved `CIORCHRORCIHICRROHHOORORCHCROC:I` at PC **10** and at PC **13** invokes:

```text
com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.bridge$setThirdPersonView:(I)V
```

It then writes `active=false` at PC **20**, calls `bridge$setNeedsFullRenderChunkUpdate(Z)V` with true at PCs **32/33**, and invokes the shared smoother's `stop()V` at PC **41**. This is the exact symbolic input-to-camera-setting boundary closed here. `stop()` contains no player yaw/pitch setter and no exception/finally cleanup. Because the perspective provider invocation precedes the active-field reset, this body is not proof of restoration if the provider throws. The external implementation of either bridge call remains unknown.

Evidence: `freelook.javap.txt:598–707`; navigation FREELOOK **52–77**. No claim is made here about the existing guide's event naming, event priority, full renderer rotation consumption, or replay helper's broader dispatch semantics.

### 5. SNAPLOOK uses a different release contract

In SNAPLOOK's configuration method (same full configuration descriptor above), BooleanConsumer creation PCs **59/90** and registration PCs **64/95** bind bootstrap **1/#93** to `CCCIIRCCRROOHRROOHRICOCRRIIHOO(Z)V` (THIRD release) and bootstrap **3/#94** to `IIHCHIIHCOIICRRCIOCOIRHHHHHRHR(Z)V` (FORWARD release).

Both original methods **never load argument slot 1**. Each tests `snaplookToggleMode` at PC **10** and returns when it is true. In hold mode, THIRD release reads field `CHRIRHCCROIRROHIHIRRHHROIIHHHI` (the FORWARD key), while FORWARD release reads `OIOIIOCCRHROHICHHRRRCHCOICHOIC` (the THIRD key). Both call that opposite key's `isKeyDown()Z` at PC **17** and return if it is true (PC **20**). Otherwise they clear SNAPLOOK `active:Z` at PC **25**, invoke the saved-perspective setter at PC **41**, request a chunk update at PC **56**, and stop the shared smoother at PC **64**.

Thus SNAPLOOK's release duration flag is ignored; its release retention depends on the opposite input-provider query. This is different from FREELOOK's latched key state and module-active flag. It does not prove any particular two-key runtime event order or camera renderer cadence.

Evidence: `snaplook.javap.txt:430–455,738–868`; navigation SNAPLOOK **35–53**. Confidence in all five bounded findings: **high, original Code operands and LambdaMetafactory handles**, with source used for navigation and setting labels.

## Verification, failures and exact commands

Final `attempt-02/verify.ps1` checks exact owners, full descriptors, selected PCs/opcodes/operands, callback-to-list linkage, original lambda handles, the timestamp reset, bridge arguments and SNAPLOOK's unread boolean. Its machine-readable method inventory retains every instruction in the **19** selected methods. Fresh `javap` text must hash-identically match the preserved root captures. Expected patterns were not weakened after a target mismatch.

- `attempt-02/check-1`: FAIL due to checker whitespace parsing. `\s*` consumed a newline after an operand-free opcode and swallowed the next instruction. Preserved failing checker, fresh dumps and diagnosis: `check-1/verify.failed.ps1`, `check-1/FAILURE.md`. The parser now permits only horizontal whitespace. This was not a target discrepancy.
- `attempt-02/check-2`: PASS, **120** assertions and **14** methods. Its then-current checker is preserved in that directory.
- Added explicit registration-list getter/append checks and start-to-perspective argument checks.
- `attempt-02/check-3` and `check-4`: each PASS, **142** assertions, **19** methods, **16** frozen inputs, **5** byte-identical repeated disassemblies, **0** failures. The two final method-inventory hashes are compared during sealing.

Commands actually issued through the shell, from `D:/projects/Lunar-client-crack`:

```powershell
git status --short; & 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/javap.exe' -version; python --version
& './decompiled/agent45-wave2/29-freelook-flow/capture.ps1'
& './decompiled/agent45-wave2/29-freelook-flow/attempt-02/verify.ps1' -RunId check-1
Copy-Item -LiteralPath './decompiled/agent45-wave2/29-freelook-flow/attempt-02/verify.ps1' -Destination './decompiled/agent45-wave2/29-freelook-flow/attempt-02/check-1/verify.failed.ps1'
& './decompiled/agent45-wave2/29-freelook-flow/attempt-02/verify.ps1' -RunId check-2
Copy-Item -LiteralPath './decompiled/agent45-wave2/29-freelook-flow/attempt-02/verify.ps1' -Destination './decompiled/agent45-wave2/29-freelook-flow/attempt-02/check-2/verify.ps1'
& './decompiled/agent45-wave2/29-freelook-flow/attempt-02/verify.ps1' -RunId check-3
& './decompiled/agent45-wave2/29-freelook-flow/attempt-02/verify.ps1' -RunId check-4
& './decompiled/agent45-wave2/29-freelook-flow/attempt-02/seal.ps1'
```

The first command exited 1 only because Python is unavailable; `javap -version` succeeded. Python was not used for evidence. Capture and final checks used PowerShell/.NET and the JDK already installed. Read/glob/grep tools were also used to locate the existing guides, native trace row, exact five source paths, existing index metadata and exact bytecode excerpts; no full-JAR regeneration occurred.

To reproduce without overwriting prior runs, invoke `attempt-02/verify.ps1 -RunId <new-lowercase-id>`. The checker refuses an existing destination. Root `capture.ps1` is a historical acquisition script that overwrites its fixed output names; **use the retry verifier for reproduction**.

## Changed files, boundaries and next action

All created/modified files are under `decompiled/agent45-wave2/29-freelook-flow/`. `result.json.changed_files` gives the exact list; `verified-inventory.json` gives sizes and hashes, including all preserved failure evidence. Main deliverables are this report, `result.json`, the verified inventory, `inputs.json`, the five root original-JAR disassemblies, and the repeatable checker with its final two runs. No optional build directory was used. No shared source/document, admission, sealed candidate, ZOOM/FOV task27 artifact or other worker tree was modified.

Remaining open boundaries: actual event producer execution/order/repeat cadence; event priority; concrete input-provider and perspective/chunk-update bridge implementations; renderer consumption of FREELOOK rotation fields; module disable/disconnect/reset release delivery; exception-safe cleanup; replay helper defaults and dispatch not proved here. Gates before release dispatch can return without invoking callbacks, so the observed release path is not a guaranteed lifecycle reset. Registration/MethodHandles are not activation evidence. No whole-client readiness or original-source identity claim is made.

Next action: in a separately authorized static task, identify the exact external/version bridge implementation or transformer that consumes the FREELOOK rotation getters and produces input events; alternatively trace a specific disable/disconnect producer to a proven release/reset callback. Keep runtime cadence and external implementation unknown until independently evidenced.
