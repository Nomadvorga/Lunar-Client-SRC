# Task 34 — main-menu SETTINGS bridge boundary

Status: **COMPLETE_SCOPE_LIMITED_ABSENCE**. New original-bytecode proof obtained; concrete runtime implementation **not proven**. Static local review, 2026-12-01. All output belongs to `decompiled/agent45-wave2/34-settings-bridge`.

## Outcome and change from the existing guide

`fabric-mod/docs/deobfuscation/NATIVE-SETTINGS-CONTROLS.md:66-83` stopped at an abstract bridge factory and screen marker. This task pins the route's actual bootstrap and synthetic lambda, proves the null parent passed through the queued display path, follows the getter back to its stored reference, and proves the setter's write/enable ordering in the original JAR. It also replaces an unbounded unknown with an explicit **main-JAR-only absence**: no ordinary implementation class, factory method body, setter caller, or corresponding bootstrap setter handle was found in the complete matching indexes.

The main-menu SETTINGS factory returns a screen interface. `Optional.of("Options")` is that interface's default marker method; it is not the factory return value. The 13 module option controls and the general native settings panel remain separate. No SETTINGS-to-panel association is asserted.

## Exact identities

These are internal JVM names, not semantic renames:

```text
bridge = com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
holder = com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
screen = com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/HHIICHROIRHHCIRCIIOCOOHICCRIOC
parent = com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/HRRIHIOIRHRCOCIHRHIRIHRROCOOHI
route = com/moonsworth/lunar/client/COCRHOOHOCCIIRORRHHCRCHOHHCHCI/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO
dispatcher = com/moonsworth/lunar/client/COCRHOOHOCCIIRORRHHCRCHOHHCHCI/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO
navigation = com/moonsworth/lunar/client/COCRHOOHOCCIIRORRHHCRCHOHHCHCI/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO
```

Exact setter:

```text
com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Lcom/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;)V
```

Exact SETTINGS factory declaration and invocation:

```text
com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(Lcom/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/HRRIHIOIRHRCOCIHRHIRIHRROCOOHI;)Lcom/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/HHIICHROIRHHCIRCIIOCOOHICCRIOC;
```

Exact route lambda:

```text
com/moonsworth/lunar/client/COCRHOOHOCCIIRORRHHCRCHOHHCHCI/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO.lambda$static$3(Lcom/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/HRRIHIOIRHRCOCIHRHIRIHRROCOOHI;)Lcom/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/HRRIHIOIRHRCOCIHRHIRIHRROCOOHI;
```

## Original bytecode boundaries

| Boundary | Exact method/descriptor | Bytecode offsets and result | Saved original evidence |
| --- | --- | --- | --- |
| Main-menu callback | navigation.`ROOCOHOCIIHROCROHHROOHOIIRCOHI()V` | 6 loads route SETTINGS; 9 calls dispatcher. Source: `decompiled/render-complete/readable/com/moonsworth/lunar/client/COCRHOOHOCCIIRORRHHCRCHOHHCHCI/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO.java:54`. | `main-menu-navigation.javap.txt:1473-1484` |
| SETTINGS allocation | route.`<clinit>()V` | 57 allocates enum; 61 literal SETTINGS; 63 ordinal 3; 64 invokedynamic bootstrap **3**; 69 false authentication argument; 70 constructor; 73 stores SETTINGS. | `main-menu-route.javap.txt:458-465,520-524` |
| Route function | route.`lambda$static$3(Lcom/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/HRRIHIOIRHRCOCIHRHIRIHRROCOOHI;)Lcom/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/HRRIHIOIRHRCOCIHRHIRIHRROCOOHI;` | 0 getter; 3 loads supplied parent; **4 invokeinterface exact factory**; 9 returns screen as parent interface. | `main-menu-route.javap.txt:344-354` |
| Factory provider | bridge.`CRRRHIIOROHIIOHRHHHRHOHIHCROHC(Lcom/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/HRRIHIOIRHRCOCIHRHIRIHRROCOOHI;)Lcom/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/HHIICHROIRHHCIRCIIOCOOHICCRIOC;` | `ACC_PUBLIC + ACC_ABSTRACT (0x0401)`; no Code, so **no implementation offset exists**. | `bridge-interface.javap.txt:487-489`; `methods.csv:140732` |
| Stored implementation getter | holder.`HIROCRRRRIOROOOCOHRIHICHCIRRIC()Lcom/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;` | 0 getstatic implementation field; 3 areturn. It does not allocate or choose an implementation. | `bridge-holder.javap.txt:620-628` |
| Implementation setter | holder.`CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Lcom/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;)V` | 0 reads field; 3 branches if null to 16; non-null path throws at 15. 16 loads incoming argument; **17 putstatic**; 24 getClass; 27 getName; 35 println; 38 rereads field; **41 invokeinterface enable()V**; 46 return. Incoming allocation unresolved. | `bridge-holder.javap.txt:497-526`; `references.csv:495602` |
| Queue/display argument | dispatcher.`CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Lcom/moonsworth/lunar/client/COCRHOOHOCCIIRORRHHCRCHOHHCHCI/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO;)V` and synthetic `OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Lcom/moonsworth/lunar/client/COCRHOOHOCCIIRORRHHCRCHOHHCHCI/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO;)V` | Public method: 73 invokedynamic bootstrap 57, 78 Queue.add. Helper: 4 getInitScreen; **7 aconst_null**; 8 Function.apply; 13 screen cast; 16 bridge$displayScreen. This fixes the factory parent argument to null on this route. | `screen-dispatcher.javap.txt:1575-1631,2185-2199,3150-3154` |
| Options marker | screen.`IOCCCCHCCRCROCHROIRCHCHHHRIOHC()Ljava/util/Optional;` | 0 ldc Options; 2 Optional.of(Object); 5 areturn. Generic signature `()Ljava/util/Optional<Ljava/lang/String;>;`. | `options-screen-interface.javap.txt:33-43` |

The implementation field is `com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.IRIRROCOOOIICCOOORRRRRCOHCIOOO:Lcom/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;`. The complete reference table has one write, the setter at offset 17, and no instruction invoking the exact setter. Its log message records the argument's class if executed; the literal message is not a runtime log or proof that an implementation was installed.

Source counterparts: `decompiled/render-complete/readable/com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.java:69-76,107-109`; `decompiled/render-complete/readable/com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java:138`; `decompiled/render-complete/readable/com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/HHIICHROIRHHCIRCIIOCOOHICCRIOC.java:9-14`; `decompiled/render-complete/readable/com/moonsworth/lunar/client/COCRHOOHOCCIIRORRHHCRCHOHHCHCI/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO.java:19,24-29`; `decompiled/render-complete/readable/com/moonsworth/lunar/client/COCRHOOHOCCIIRORRHHCRCHOHHCHCI/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO.java:76-88`. CFR source line numbers differ from class-file LineNumberTable entries; offsets above come from original bytecode.

## Scope-limited absence measurements

All five input index files were streamed in full, with predicates applied per row. SHA-256 of each entire file matches the existing complete `fabric-mod/build/deobfuscation/bytecode/report.json`. Counts: **17,432 classes**, **25,198 inheritance rows**, **227,207 methods**, **1,139,661 Code reference sites**, **47,198 bootstrap rows**. The inheritance check closes both extends/implements edges transitively; the method check also covers the factory's exact parent parameter with any return type.

| Check in original main-JAR indexes | Count |
| --- | ---: |
| bridge_descendants | 0 |
| screen_descendants | 0 |
| exact_setter_invocations | 0 |
| exact_setter_bootstrap_handles | 0 |
| bridge_field_writes | 1 |
| factory_parameter_declarations_any_return | 1 |
| declarations_mentioning_options_screen_type | 1 |
| exact_factory_declarations | 1 |
| exact_factory_code_providers | 0 |
| exact_factory_invocations | 1 |
| screen_allocations | 0 |

The exact factory declaration is the interface's abstract method. The sole invocation is `references.csv:619285` in route.`lambda$static$3` offset 4. No class declaration names the bridge or Options interface as a supertype, directly or transitively. There is therefore no ordinary implementing allocation/provider to follow within this main-JAR scope.

The original `bridge/bridgeConfig.json` has 45 configured bridge names; neither this factory interface nor this Options-screen interface is in that list. The config was inspected as names only and does not supply a concrete implementation.

## Input authenticity and tools

- Original `lunar-original.jar`: **58984756 bytes**, **17432 class entries**, SHA-256 `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`. This equals the complete index report's input hash.
- 7 original class disassemblies produced with JDK 21.0.11 `javap -p -c -s -v -classpath lunar-original.jar <exact-owner>`; all exit 0. Exact executable paths/expanded argv are in `original-bytecode-evidence.json`.
- All seven original ZIP class hashes independently match the retained classes.csv identities. Source counterpart hashes are saved separately; no equivalence between CFR source and original bytecode is assumed.
- Compiler not invoked; no recovered target classes emitted; strict roundtrip comparison not applicable to this flow task.
- Static verification: **24 checks passed, 0 failed**; `validation.json`. This validates saved evidence and claims, not target behavior.

Commands actually used for the proof (run from repository root):

```text
python --version  # exit 1
node decompiled/agent45-wave2/34-settings-bridge/trace-indexes.mjs  # exit 0; 2 runs
& decompiled/agent45-wave2/34-settings-bridge/capture-bytecode.ps1  # exit 0
node decompiled/agent45-wave2/34-settings-bridge/finish-report.mjs  # exit 0
```

The first Python availability probe failed because Python is not installed/available under that command. The trace used the already-installed Node and JDK tools. Additional PowerShell Get-Content/Get-Command/Get-Item/Get-ChildItem, repository-scoped git status, and read/grep/glob operations were inspection only. A lexical check of the differently obfuscated modern source tree returned no exact Options/field/log symbol matches; no modern alias was promoted into this original-JAR result.

## Remaining limits and next action

- Absence is limited to untransformed declarations, Code operands, and bootstrap rows in the supplied 17,432-class main JAR. It is not absence across every version, loader, external archive, native entry point, reflection path, proxy, or runtime-generated/transformed class.
- The setter parameter allocation, concrete bridge class, concrete Options-screen class, and factory body remain unknown.
- Optional.of("Options") is a screen marker; the SETTINGS factory itself returns the exact screen interface, not Optional.
- The 13 module option controls and general native settings panel are a separate subsystem; no main-menu SETTINGS-to-panel edge was established or substituted.
- No runtime registration, callback execution, queue consumption, screen activation, or visual parity was tested.
- No recovery compilation or emitted target identities were attempted; strict recompilation comparison is not applicable to this flow task.

Next action: Inspect an authorized local version/loader bridge archive with a verified identity relationship to this original main JAR; find the setter argument allocation and implementation of the exact factory descriptor before naming a concrete settings screen. Do not transfer aliases from differently obfuscated modern sources without proof.

No network, nested agent, target class/client/native/service execution, dependency installation, shared edit, commit, reset, or clean was performed. All writes are the task-owned files below.

## Exact changed files

- `decompiled/agent45-wave2/34-settings-bridge/REPORT.md`
- `decompiled/agent45-wave2/34-settings-bridge/result.json`
- `decompiled/agent45-wave2/34-settings-bridge/validation.json`
- `decompiled/agent45-wave2/34-settings-bridge/trace-indexes.mjs`
- `decompiled/agent45-wave2/34-settings-bridge/capture-bytecode.ps1`
- `decompiled/agent45-wave2/34-settings-bridge/finish-report.mjs`
- `decompiled/agent45-wave2/34-settings-bridge/index-evidence.json`
- `decompiled/agent45-wave2/34-settings-bridge/original-bytecode-evidence.json`
- `decompiled/agent45-wave2/34-settings-bridge/bridge-interface.javap.txt`
- `decompiled/agent45-wave2/34-settings-bridge/bridge-holder.javap.txt`
- `decompiled/agent45-wave2/34-settings-bridge/options-screen-interface.javap.txt`
- `decompiled/agent45-wave2/34-settings-bridge/parent-screen-interface.javap.txt`
- `decompiled/agent45-wave2/34-settings-bridge/main-menu-route.javap.txt`
- `decompiled/agent45-wave2/34-settings-bridge/screen-dispatcher.javap.txt`
- `decompiled/agent45-wave2/34-settings-bridge/main-menu-navigation.javap.txt`
