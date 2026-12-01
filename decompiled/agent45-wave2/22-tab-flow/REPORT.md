# Task22 — TAB keybind and native helper flow

## Result and proof boundary

**New static proof obtained.** The native TAB keybind is bound to Minecraft's existing player-list key object. Original bytecode links its press/release lambdas to the generic key dispatcher, whose default short-release threshold is **200 ms**. This establishes the local state gate beyond ID/resource mapping. A separate replay consumer reads `TAB.isActive()` when TAB is enabled and the vanilla player-list key otherwise.

The original TAB class also contains real ping-font and UUID icon draw calls, plus a Hypixel location-state read. These are **local helper implementations**. The external native player-list render hook that invokes them, applies header/footer settings, or uses `active` to display the list is **not resolved**. The replay consumer is evidence of recording consumption, not proof of display rendering. Apollo declarations and generic setting delivery are reported separately below.

Status: `STATIC_KEYBIND_GATE_RESOLVED_PARTIAL_RENDER_ROUTE`. Runtime activation and full native display routing remain unproved.

## Evidence conventions and integrity

- `S.<alias>:a–b` means the exact **readable-source** lines in the source table below. Frozen excerpts, complete paths, and source SHA-256 values are in `evidence/source-proof.json`.
- `B.<method>@pc` means an instruction offset in the **original class**, not a source line. `evidence/method-proof.json` supplies the full original owner, method name, descriptor, disassembly line range, instructions, and 125 checked instruction sites for 35 selected methods. Complete `javap -p -s -c -v` dumps remain in `evidence/`.
- Original `LineNumberTable` numbers differ from readable-source lines; they are not substituted for the source citations here.
- Original JAR: `lunar-original.jar`, 58,984,756 bytes, SHA-256 `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`. Its before, after, and final verification hashes agree. Nine original-class disassemblies exited 0 using `javap 21.0.11`; class hashes and exact commands are retained in `evidence/original-manifest.json`.
- Analysis was static. No target classes/application were executed, no network was accessed, and no nested agents or git operations were used. All task writes are under `decompiled/agent45-wave2/22-tab-flow/`; shared sources and indexes were read only.

## 1. Keybind registration, timing, and state

### Binding and callback identity

`S.tab:52–54` creates `tabKeybind` with `KEY_TAB`, binds it to `mc.bridge$getGameSettings().bridge$keyBindPlayerList()`, and initializes `toggleKeyTab` to false. In `B.tab_init` (`<init>()V`), PC 446 reads `KEY_TAB`, PC 461 calls `bridge$keyBindPlayerList`, PC 466 calls the binding method, and PC 469 stores the resulting keybind. The native binding implementation stores the passed object at PC 2 and inserts the same pair in a `HashBiMap` at PC 10 (`B.keybind_bind_vanilla`; `S.keybind:64–68`). This is stronger than matching a setting name to a key label.

The keybind base constructor stores the owning module at PC 63 and registers the keybind with the dispatcher at PC 67 (`B.keybind_base_init`; `S.keybindBase:43–46`). The base initializes the short-release threshold to 200 at PCs 33/36 (`S.keybindBase:38`). This is a default: the base exposes a threshold setter (`S.keybindBase:179–186`); no claim is made that every runtime instance always retains 200.

In the TAB settings-initialization method, the original instructions are:

| Site | Original binding |
| --- | --- |
| `B.tab_configure@82` | `invokedynamic #4:run`, then press registration at PC 87 |
| TAB `BootstrapMethods[4]` | `REF_invokeVirtual TAB.IOHOIIIRIHIICHRRHORRRCIRRRORRI:()V` |
| `B.tab_configure@91` | `invokedynamic #5:accept`, then release registration at PC 96 |
| TAB `BootstrapMethods[5]` | `REF_invokeVirtual TAB.CHHRICCRCCOORIRCOOCOHRRHRRROCO:(Z)V` |
| `B.tab_configure@104–105` | passes false to `RCOHCIHCCCHCRORRCRIIIRHRRHORIR` |

The corresponding source is `S.tab:87–101`. The base registration methods append the Runnable and BooleanConsumer to distinct lists (`B.press_register@1,5`, `B.release_register@1,5`; `S.keybindBase:54–66`). Thus the lambdas are tied to the exact state-changing original methods, not inferred from decompiler lambda names alone. Raw bootstrap evidence is `tab.javap.txt:2470–2479`.

Full original descriptor of `B.tab_configure`:

```text
(Lcom/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;)V
```

### Dispatcher gates and elapsed-time classification

`S.keybindDispatcher:46–48` iterates registered keybinds and passes the keyboard-event key plus `eventState == DOWN` to the common dispatcher. Its original method is `B.dispatch`, named `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`, descriptor:

```text
(Lcom/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/HCOOHOOCIIIHOICIOCHCOCCOIIIIIH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;Lcom/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/COIRICIRIIORIRCORHOHICHOHHHRHO;Z)V
```

The dispatcher first checks key equality (PC 5), a non-null owning module's `isEnabled()` (PC 23), the optional screen restriction (PCs 33–45), and a second optional restriction (PCs 47–59). TAB sets the screen-restriction flag false; its press callback still checks for no current screen. The second flag defaults false (`S.keybindBase:34–35`, `S.keybindDispatcher:52–64`). The screen utility returns null when `bridge$getCurrentScreen()` is null; otherwise it derives a class from the current screen, unwrapping known screen wrappers (`S.screenUtil:116–135`). This utility implementation is source-reviewed; the original TAB/dispatcher invocation sites are bytecode-verified.

For an eligible down event, the dispatcher requires physical `isKeyDown()`, the keybind readiness predicate, and `DOWN`; then it stores `System.currentTimeMillis()` at PCs 79/82, sets `down=true` at PC 87, and invokes press Runnables at PC 133. The concrete keybind readiness method returns true (`B.keybind_ready@0`; `S.keybind:125–137`). Source: `S.keybindDispatcher:65–72`.

For an eligible release, it requires prior `isDown()`, readiness, and `!DOWN`; then it clears `down` at PC 162. It computes `now - storedTimestamp` at PCs 165–172 and compares it with the threshold at PCs 174–179. **`ifgt 235` means equality belongs to the short branch.** It calls `BooleanConsumer.accept(true)` at PCs 225/226 for elapsed time `<= threshold`, and `accept(false)` at PCs 278/279 otherwise (`S.keybindDispatcher:74–85`).

### TAB state transitions

`B.tab_press = IOHOIIIRIHIICHRRHORRRCIRRRORRI()V`: PC 0 calls the screen utility and PC 3 exits if non-null. With no screen, an inactive TAB becomes active at PC 15. If already active, PC 26 stores timestamp `0L` in the same keybind instead (`S.tab:87–94`).

`B.tab_release = CHHRICCRCCOORIRCOOCOHRRHRRROCO(Z)V`: it returns without changing `active` only if **both** `toggleKeyTab` and the dispatcher boolean are true (PCs 10, 14, 17); otherwise PC 20 writes `active=false` (`S.tab:95–100`). `B.tab_active = isActive()Z` returns that field at PCs 1/4 (`S.tab:357–359`).

| Eligible event sequence, initially inactive | Derived local `active` outcome |
| --- | --- |
| No-screen press | true while held |
| Release with toggle off | false |
| Release with toggle on and elapsed `<= threshold` | retains true |
| Release with toggle on and elapsed `> threshold` | false |
| Another no-screen press while active, then release | press resets timestamp to zero; release clears active when `now - 0 > threshold` |
| Press while a screen class is present | press callback leaves active unchanged; release may still clear it |

These are static path deductions, not observed runtime events. The timestamp-zero behavior depends on the subsequent clock comparison. The dispatcher also has no `!isDown()` guard in its down branch, so duplicate/repeat down delivery could affect the sequence; event repeat delivery was not established. Module-disabled dispatch returns before callbacks, so no automatic active reset on disable is claimed.

### Proven external state consumer

`S.replayKeySnapshot:27–33` obtains TAB and chooses `tab.isEnabled() ? tab.isActive() : vanillaPlayerListKey.bridge$isKeyDown()`. In `B.replay_consumer`, PCs 32/40 are the exact TAB calls and PC 48 is the vanilla fallback. It records a TAB state packet on forced snapshot or changed state (PCs 56–98). This proves replay-state recording consumption, not native player-list visibility.

The full original consumer descriptor and owner are preserved under `replay_consumer` in `evidence/method-proof.json`; the source's unrelated zoom/F1 decompiler local-variable artifacts are not used as evidence.

## 2. Direct native ping consumption

`B.ping_draw`, method `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`, has full original descriptor:

```text
(Lcom/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CRIHCRIRROOHHOHCCHOCIICHHIRRHR/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;IFF)Z
```

It returns false unless TAB is enabled and `displayPingAsNumber` is true (PCs 1–21). It converts the **supplied int argument** to text at PC 27, selects fixed `pingNumberColor` versus dynamic color at PCs 35–68, reads `pingNumberShadow` at PC 71, and calls font draw overloads at PCs 106 and 137. Both subtract measured string width from the supplied x coordinate (PCs 95–98 and 125–128). It balances push/pop and returns true on completion (`S.tab:168–181`). The integer's player/network producer remains unknown.

The draw method does **not** call the ping-filter helper. Their invocation order and the caller's interpretation of each boolean are not established.

`B.ping_filter = ICHOCHCHOIORIOCHHCOROIIRICICIC(I)Z` computes exactly:

```text
(ping < 0)
|| (skyblockPredicate("skyblock") && ping == 1)
|| (isEnabled() && hidePing)
|| (ping <= 0)
|| (ping > 500 && hidePingIfOver500)
```

Source: `S.tab:184–191`; original PCs 1–20 handle negative/Skyblock cases, PCs 22–38 handle enabled+hidePing, PC 42 branches on nonpositive values, and PCs 46–62 handle `>500`. The module-enabled check gates only `hidePing`, **not** the nonpositive or over-500 branches. This establishes the predicate, not that a renderer suppresses an entry when it returns true.

`B.ping_color = IHOROIOOICOOHOCCRCOHHRCHICICHC(I)I` selects fixed color for `<0`, low for `0..64`, medium for `65..119`, high for `120..249`, and extreme for `>=250`. Original boundaries are PCs 1, 17/19, 35/37, 53/56, with extreme color loaded at PC 72 (`S.tab:194–207`).

## 3. UUID icon draws and right-icon state

Both instance wrappers take render context, x, y, and UUID with original descriptor:

```text
(Lcom/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CRIHCRIRROOHHOHCCHOCIICHHIRRHR/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;FFLjava/util/UUID;)Z
```

- `B.logo_wrapper`, named `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`, checks global `tabLogo` through its getter at PC 9, then calls the static helper with size 8 at PC 30 (`S.tab:109–113`).
- `B.badge_wrapper`, named `OOCOIOIHCHOOHHROIHHRIRHIOCCOHO`, checks global `tabBadge` at PC 9, adds 1 to x at PC 26, and calls its static helper with size 8 at PC 32 (`S.tab:116–120`). Global field/getter identity is confirmed by `S.generalSettings:73–74,598–604` and original getter bytecode.

The two static helper descriptors add a third float:

```text
(Lcom/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CRIHCRIRROOHHOHCCHOCIICHHIRRHR/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;FFFLjava/util/UUID;)Z
```

`B.logo_draw` obtains the icon-manager record for the **supplied UUID** at PC 8 and returns false for null (PCs 15–19). It selects a texture using rounded GUI scale times `size/8`, then calls the image utility at PC 123 with the record's color. A nonzero secondary color triggers another image draw at PC 174 (`S.tab:123–147`).

`B.badge_draw` obtains the same kind of UUID record at PC 8, requires its image object to be non-null (PCs 15–27), and passes that object, x/y/size/size, and `-1` to another image helper at PC 51 (`S.tab:150–165`). These prove native Java calls into rendering helpers with record-derived data; no GPU/runtime output is asserted. Neither static helper nor either wrapper itself checks TAB enabled or `showLunarIconsOnRight`.

`B.right_icon_gate = HOOCRHIRCRIHHRRCIHRICIOIRORORC()Z` returns `isEnabled() && showLunarIconsOnRight` (PCs 1/8; `S.tab:218–219`). The external general-settings method `B.global_icon_gate = RRHCCRHIIRRRRIHIOOIRIIHOOOOOOH()Z` calls it at PC 9 and computes:

```text
(tabRightIconGate && globalTabLogo) || globalTabBadge
```

The global logo and badge loads are PCs 16 and 29 (`S.generalSettings:359–360`). The badge branch can make this predicate true independently of TAB's right-icon setting. This method is a proven external predicate consumer; its eventual layout/render caller is not resolved.

## 4. Resource consumption and header/footer boundary

TAB retains a `HypixelLocationParsingResource`-type reference in its constructor (`S.tab:27`; `B.tab_init@9,15`). More specifically, `B.hide_npc_gate = IHIHRRROROHRIRIIROOROOHCRICCII()Z` does not load that retained instance field: it loads the resource's **static singleton** at PC 20, gets current state at PC 23, and calls the location-state predicate at PC 26. It combines these with `isEnabled()` and `hideNPC` (`S.tab:210–211`).

The resource state getter reads its observable `get()` at PC 4 (`B.location_getter`; `S.locationResource:165–166`). `B.location_lobby_gate = IICHRCOIHRHIIOORROHOIHCOCCCHHC()Z` checks whether the serialized `lobbyname` field is non-null at PCs 1/4 (`S.locationState:31–33,48–49`). Therefore the local condition is **enabled AND hideNPC AND lobbyname-present**. It accepts no player argument and contains no per-player NPC classifier; actual NPC filtering is still unknown.

This resource is distinct from the `TabDisplayNameSnapshotResource` described in `S.eventResourceDoc:141–147`, which snapshots nonempty display-name components from `bridge$getPlayerInfoList()`. No snapshot-to-TAB draw-consumption chain was proved. Retention of a resource alone is not treated as rendering consumption.

Header/footer settings are native option fields (`S.tab:29–30,35–36`), exposed by these original getters:

| Meaning | Original method | Descriptor | Evidence |
| --- | --- | --- | --- |
| header color option | `CROHCOCCRHIRCCOCHCRCIHOHIHCHOC` | `()Lcom/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/OOOIOHCCCRHHIIRHHIORRIOIRORICO;` | field load PC 1; `S.tab:232–234` |
| footer color option | `RRORHIICIRRCCORHOIOHCIOIIHRIOC` | `()Lcom/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/OOOIOHCCCRHHIIRHHIORRIOIRORICO;` | field load PC 1; `S.tab:237–239` |
| disable header option | `RCORCRCOHCICCICORORIIOCCHOOOHC` | `()Lcom/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;` | field load PC 1; `S.tab:262–264` |
| disable footer option | `IRRIIOORRCHHIOOCIOOOHRORIOHICH` | `()Lcom/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;` | field load PC 1; `S.tab:267–269` |

These return option objects, not header/footer text or resolved color values. No external direct caller of these four getters was found in the supplied owner-qualified index. Header/footer text acquisition, hiding, background coloring, and final composition remain unproved.

## 5. Apollo delivery is a different layer

`S.apolloModTab:11–38` declares `tab.*` options and notify-client metadata, including `toggle-key-tab`, `disable-header`, `disable-footer`, ping options, colors, right icons, and deprecated `tab-logo`. Those declarations do not call a native renderer.

The separately inspected generic client setting route reads an option and value, conditionally rejects it when the client-options lookup is empty, and forwards it (`S.apolloRoute:113–122`). It uses `option.getPath()`, converts native module IDs from upper-underscore to lower-hyphen, handles `enabled`, and matches native setting IDs via lower-camel to lower-hyphen (`S.apolloRoute:165–205`), then applies a `SERVER` override with null handling/type conversion (`S.apolloRoute:207–216`). **This route is source-reviewed corroboration only** in this task; its original bytecode and on-wire delivery were not independently traced here. The original `ModTab` dump proves declarations; it does not close transport, override-to-render, or actual player-list callsites.

## 6. Complete-index callsite audit and explicit unknowns

The supplied index reports all 17,432 class entries parsed, zero failures, no prefix filter, and the same JAR hash (`fabric-mod/build/deobfuscation/bytecode/report.json`). The selected inventory contains 365 reference rows, 52 method rows, 1 class row, and 42 bootstrap rows. **Only 51 of the 52 selected method rows are TAB methods**; the other is the registry getter returning TAB. The TAB class has 28 fields and 51 methods.

Exactly four external direct calls name the TAB owner (`tab-index-evidence.json`; audited in `evidence/callsite-audit.json`):

| Caller | Original method and descriptor | PC | TAB target | `references.csv` line |
| --- | --- | --- | --- | --- |
| module registry | `OOOCIICRRROIHORCROOOOOIRIHCHRO()Ljava/util/Set;` | 378 | `<init>()V` | 660649 |
| general settings | `RRHCCRHIIRRRRIHIOOIRIIHOOOOOOH()Z` | 9 | `HOOCRHIRCRIHHRRCIHRICIOIRORORC()Z` | 670124 |
| replay snapshot | `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` (full descriptor in machine evidence) | 32 | `isEnabled()Z` | 756934 |
| replay snapshot | same method | 40 | `isActive()Z` | 756935 |

There are zero external bootstrap-handle rows targeting this owner in the selected complete-index linkage data. This is a bounded absence statement for explicit owner-qualified references in the supplied JAR. It does not exclude reflective, inherited/interface-dispatched, transformed, generated, native, external Minecraft/version-adapter, or otherwise unindexed runtime callers.

Remaining unknowns:

1. The actual native player-list display hook and whether/how it chooses `TAB.active` versus vanilla key state.
2. Header/footer component input and consumption of disable/color options during composition.
3. The render caller supplying player ping/UUID/coordinates, filter return semantics, and filter-before-draw ordering.
4. The external caller consuming right-icon layout state, and actual per-player NPC classification/filtering.
5. Any display-name snapshot resource contribution to TAB rendering.
6. Actual key-repeat delivery, behavior during module disable/reenable, clock anomalies, and runtime threshold overrides.
7. End-to-end Apollo transport, override activation, rendering, GPU effects, and version-adapter dispatch.

The next useful static target is a player-list version adapter/transformer or original caller outside this JAR's direct TAB references. None is invented to fill the gap.

## Reproduction, measurements, and artifacts

From the repository root, the evidence-producing commands used were:

```powershell
node 'decompiled/agent45-wave2/22-tab-flow/collect-index.cjs'
& './decompiled/agent45-wave2/22-tab-flow/collect-original.ps1'
node 'decompiled/agent45-wave2/22-tab-flow/collect-proof.cjs'
node 'decompiled/agent45-wave2/22-tab-flow/finalize.cjs'
```

The first two commands produced the saved index selection and nine original dumps. `collect-proof.cjs` checks 125 original instruction sites, both callback bootstrap bindings, source hashes, JAR identity, index completeness, and TAB method counts. It parses static files only. `finalize.cjs` writes the machine report and records JSON/hash/ownership checks; it does not rerun target code or repeat the disassembly. Complete command strings for each original class are in the original manifest.

Artifacts:

- `REPORT.md` and `result.json`: findings, proof boundaries, source locations, measurements, and explicit unknowns.
- `tab-index-evidence.json`: selected original index rows, retaining exact descriptors, PCs, and index line numbers.
- `evidence/original-manifest.json`: original JAR/class hashes, source hashes, tool version, and javap commands/exits.
- `evidence/*.javap.txt` and `*.javap.stderr.txt`: nine complete original-class dumps and stderr sidecars.
- `evidence/method-proof.json`: 35 exact original method bodies, 125 asserted sites, and two bootstrap bindings.
- `evidence/source-proof.json`: 12 source/document files with hashes and exact numbered excerpts.
- `evidence/callsite-audit.json`: complete-index scope, measurements, four external calls, and bounded negative searches.
- `evidence/validation.json` and `evidence/artifact-manifest.json`: final checks and nonrecursive artifact SHA-256 inventory. The manifest excludes its own hash; `result.json` contains the complete owned output-file list.

No recovered Java source was edited or compiled. A strict class roundtrip and runtime test are not applicable to these static-analysis artifacts.

## Exact readable-source paths

All paths are relative to the repository root. Evidence aliases above resolve to these exact files, whose frozen numbered excerpts are in `evidence/source-proof.json`.

| Alias | Path |
| --- | --- |
| `tab` | `decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/HCCHCOOHHRCRCCOROCHHCHRIIRCIRR/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java` |
| `keybind` | `decompiled/render-complete/readable/com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/COOCOOOHIOOOOCHRIRIRORHOHIOCHR.java` |
| `keybindBase` | `decompiled/render-complete/readable/com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/COIRICIRIIORIRCORHOHICHOHHHRHO.java` |
| `keybindDispatcher` | `decompiled/render-complete/readable/com/moonsworth/lunar/client/IHRRIHORRHOCOIOROOCIHROHHCOIRH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.java` |
| `replayKeySnapshot` | `decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/ROOHICICCOOOCHOHCCRCCIRHCHOHCI/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.java` |
| `generalSettings` | `decompiled/render-complete/readable/com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOOIOHCCCRHHIIRHHIORRIOIRORICO/HRIIORRRCCIIHRRIOHOHHIHROCIOHI/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.java` |
| `locationResource` | `decompiled/render-complete/readable/com/moonsworth/lunar/client/IHRRIHORRHOCOIOROOCIHROHHCOIRH/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC.java` |
| `locationState` | `decompiled/render-complete/readable/com/moonsworth/lunar/client/IHRRIHORRHOCOIOROOCIHROHHCOIRH/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java` |
| `apolloModTab` | `decompiled/render-complete/readable/com/lunarclient/apollo/mods/impl/ModTab.java` |
| `apolloRoute` | `decompiled/render-complete/readable/com/moonsworth/lunar/client/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java` |
| `screenUtil` | `decompiled/render-complete/readable/com/moonsworth/lunar/client/util/OCCCRIOCCCOCOHHROCOICRIIHCICIC.java` |
| `eventResourceDoc` | `fabric-mod/docs/deobfuscation/EVENT-RESOURCES.md` |
