# Task 35 — bootstrap-to-runtime bridge

Status: **PARTIAL_STATIC_PROOF; END_TO_END_BRIDGE_UNRESOLVED**.

New original-bytecode proof was obtained for the Lunar module factory, the guarded installation of its mixin hook, the hook's guarded registration call, and the coordinator's singleton-publication/start sequence. The complete `Genesis -> reflective Minecraft main -> canonical coordinator construction` chain is **not proven**. The missing part crosses separately obfuscated, incompletely supplied archives. No target code was executed.

All paths below are relative to the repository unless explicitly relative to this report. All bytecode offsets are JVM instruction offsets within the named method, not source line numbers. Descriptors for original-bytecode findings are copied from original-JAR `javap`; source-only witnesses have no verified original descriptor/offset.

## Original input and evidence levels

- Original archive: `lunar-original.jar`, SHA-256 `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`, freshly verified. It contains 18,610 entries and 17,432 class entries.
- Five selected original classes were disassembled with JDK 21 `javap -v -p -c -s`. Exact commands, exit codes, timestamps and output hashes are in `evidence/javap-commands.json`; individual class hashes and raw manifest/service contents are in `evidence/original-archive.json`.
- `evidence/original-constant-pool-scan.json` independently inventories every original class constant pool without class loading. `evidence/existing-reference-index-query.json` records the query against the existing 1,139,661-row instruction-reference index.
- Nineteen initial source/resource inputs are byte-pinned in `evidence/source-inputs.json` and copied to `evidence/source-snapshots/`. Additional source-only Ichor witnesses and task15's prior scan are pinned by `evidence/supplemental-inputs.json`. These snapshots preserve navigation evidence; they do not certify original source identity.
- **Original Code** proves a local instruction operand and its surrounding gate. **Archive metadata** proves a declaration/resource is present. **Source-only** supports navigation in a separately supplied decompilation. None alone proves runtime activation or that different archive versions link together.

## Exact identities

Aliases in this report are only shorthand:

| Alias | JVM internal owner |
| --- | --- |
| `Coordinator` | `com/moonsworth/lunar/client/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` |
| `Module` | `com/moonsworth/lunar/client/ROHRORIOICHORHHHCRCIIRRHCCCOIR/CRIHCRIRROOHHOHCCHOCIICHHIRRHR` |
| `Plugin` | `com/moonsworth/lunar/client/ROHRORIOICHORHHHCRCIIRRHCCCOIR/OOOIOHCCCRHHIIRHHIORRIOIRORICO` |
| `MixinHook` | `com/moonsworth/lunar/client/ROHRORIOICHORHHHCRCIIRRHCCCOIR/OOOIOHCCCRHHIIRHHIORRIOIRORICO$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` |
| `OldCoordinatorReference` | `com/moonsworth/lunar/client/RHCIRCIHHHIORORHORCHCOIHCRHRHR` |
| `ModernMinecraftMixin` | `com/moonsworth/lunar/RCOORCCHCORROOCRICIICHHOIOROOI/CIHOHRHCCIIHROIICOIICCHCHRHHOH/ORHIICHHOORORCHROCCICIIICCRHHI/IROORICIORORHHCIRCHOCRHIOOCHHR` |

## Proven canonical-archive segments

### 1. Declarative provider -> factory -> Plugin construction

`META-INF/services/com.moonsworth.lunar.ichor.OOOIOHCCCRHHIIRHHIORRIOIRORICO` names `Module` using its dotted binary name. This is declarative provider metadata; the matching canonical service-discovery implementation is not supplied by this archive.

`Module.CRRRHIIOROHIIOHRHHHRHOHIHCROHC` has descriptor:

```text
(Lcom/moonsworth/lunar/ichor/CRIHCRIRROOHHOHCCHOCIICHHIRRHR;)Ljava/util/List;
```

At BCI **0** it allocates `Plugin`, at **4** invokes `Plugin.<init>()V`, at **7** calls `List.of(Object)`, and at **10** returns the list. Its constructor passes the module identifier `"lunar"` to its superclass at BCI **3**. Evidence: `evidence/module.javap.txt:38–66`; navigation source `decompiled/render-complete/readable/com/moonsworth/lunar/client/ROHRORIOICHORHHHCRCIIRRHCCCOIR/CRIHCRIRROOHHOHCCHOCIICHHIRRHR.java:10–23`.

### 2. Plugin.loadIchor -> guarded hook installation

`Plugin.loadIchor` has descriptor:

```text
(Lcom/moonsworth/lunar/ichor/ICOIIRIRRICCHHCCHRIHCHIROCOOHO;)V
```

BCI **9/12** loads `INIT` and tests stage-list membership; **17** branches to BCI 21 when present, while **20** returns when absent. On the continuing path it derives a version object from the pipeline argument map at **22–33** and reads `bridge/bridgeConfig.json` through the plugin class loader at **40–53**. Hook installation is therefore conditional on this earlier work completing successfully.

BCI **192** obtains the hook list, **195** allocates `MixinHook`, **200** invokes its constructor with descriptor `(Lcom/moonsworth/lunar/RHRIIIOICIOOICOHOIHHIIRORHORIR/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;)V`, and **203** calls `List.add(Object)Z`. Evidence: `evidence/plugin.javap.txt:459–554`; matching navigation source `.../ROHRORIOICHORHHHCRCIIRRHCCCOIR/OOOIOHCCCRHHIIRHHIORRIOIRORICO.java:60–79`.

This proves where the hook is installed if `loadIchor` is reached with suitable inputs. It does not prove a supplied Genesis version can call that method or that the hook dispatcher invokes it.

### 3. MixinHook callback -> guarded registerMixins(List)

`MixinHook.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` has descriptor:

```text
(Lcom/moonsworth/lunar/ichor/RRHICHRIRRRCORIIIOICHIOIROCCRO;Lcom/moonsworth/lunar/ichor/HRIIORRRCCIIHRRIOHOHHIHROCIOHI/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;Lcom/moonsworth/lunar/ichor/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;)V
```

BCI **1/4/7** compares the first argument with `MIXIN` and returns on mismatch. On the matching path it builds a list using inherited naming helpers, including `"lunar"` at **44/46**, `"bridge_combined"` at **50/52**, `"bridge_" + version.getId()` at **57–68**, `"lunar_combined"` at **72/74**, and `"lunar_" + version.getId()` at **79–90**. The first list entry comes from `RIIHRRRCIOOOCICIOHCOIOHICRHHCO()Ljava/lang/String;` at **40**. `ichor.testing` is read with default `"false"` at **18–30**; additional test configurations are appended only when true. BCI **152** invokes `registerMixins(Ljava/util/List;)V` on the second argument.

Evidence: `evidence/mixin_hook.javap.txt:166–262`, with string-concatenation recipes at `:274–283`; navigation source `.../ROHRORIOICHORHHHCRCIIRRHCCCOIR/OOOIOHCCCRHHIIRHHIORRIOIRORICO.java:133–149`.

The inherited helper owner `com/moonsworth/lunar/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` is absent from the original archive. Consequently the canonical bytes prove the labels passed to its naming helpers, **not** that their output equals the particular `mixins.modern_*.json` resources in the separate `modern` tree.

### 4. Coordinator construction -> early singleton publication -> start()

`Coordinator.<init>()V` calls the static setter `Coordinator.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` at BCI **58**, descriptor:

```text
(Lcom/moonsworth/lunar/client/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;)V
```

The setter reads the singleton field at **0**, branches to **16** if null, otherwise throws `IllegalStateException("Lunar is already initialized")` at **6–15**, and writes the passed instance to `RIIOROOCRHOICHIRCOHRCOCHCOOICI` at **17**. The constructor later invokes **its own private** `start()V` at BCI **1536** (`invokevirtual #538`). This is distinct from the earlier helper object's `start()V` at BCI **110**.

Evidence: `evidence/coordinator.javap.txt:2816–2867`, `:3598–3599`, `:3854–3859`, `:5549–5568`; navigation source `decompiled/render-complete/readable/com/moonsworth/lunar/client/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java:190–203,379,856–862` (use the bytecode for identity/offset authority).

Publication occurs before constructor completion. A non-null singleton therefore does not by itself prove `start()` was reached or completed. Exceptions and earlier setup may prevent it. This local lifecycle ordering is proven; its launcher reachability is not.

## The missing construction edge: bounded negative evidence

The independent original-class constant-pool scan parsed **17,432/17,432** class entries, **0 failures**, and found:

- **0** `Methodref`/`InterfaceMethodref` entries to `Coordinator.<init>`; this also rules out a method handle backed by such a reference in this archive.
- **1** constant-pool reference to `Coordinator.start()V`, in the coordinator itself (`#538`).
- **0** exact dotted/slashed coordinator-name `CONSTANT_String` values for either coordinator name examined; this does not exclude computed reflective names or class literals used reflectively.
- **0** method references to `OldCoordinatorReference` and **505** `CONSTANT_Class` entries referencing the canonical coordinator across class files. These are inventory counts, not executions.

The existing instruction index independently reports **0** coordinator constructor calls, **0** `new Coordinator` instructions, and **1** call to its `start()V`: `Coordinator.<init>()V` BCI 1536, CSV physical line 581509. This narrows the construction gap to external/transformed/reflection paths; it does **not** prove which such path runs or that no reflective construction exists.

`evidence/original-archive.json` also records **0** `net/minecraft/*.class` entries, **0** Genesis class entries, **0** non-class mixin-named resources and **0** `.kin`/mixin-JSON mapping-resource matches. The main manifest is only `Manifest-Version: 1.0` plus `Multi-Release: true`, with no `Main-Class` attribute. No claim is made about the contents of recursively nested archives or arbitrary non-matching resource names.

## Source-only launch and injection witnesses

### Genesis -> reflective Minecraft main

The repository Genesis manifest declares `Main-Class: com.moonsworth.lunar.genesis.Genesis` and `Implementation-Version: 9.10.1`; this is the separately supplied extracted resource, not the canonical main-JAR manifest.

`decompiled/genesis/com/moonsworth/lunar/genesis/Genesis.java:176–181` creates the `"Game"` bootstrap loader, sets the context class loader and passes `ClientGameBootstrap.class` and its argument record to the loader helper. `.../genesis/OROIHROHIRIOOOCCICOOOICHRCOCHI.java:29–45` reloads those types, constructs the bootstrap, reconstructs the argument record and reflectively invokes `apply`.

`.../genesis/ClientGameBootstrap.java:70–92` constructs its Ichor pipeline with all declared inject stages; `:118–119` creates the game class loader and installs it as the context loader. At `:196–198` it performs `Class.forName(version.RIRIIHHIHIRCCOCCROIICRRRCOOHOH(), true, gameLoader)` and retrieves `main(String[])`; at `:239` it invokes that method with the built argument array.

The version owner `decompiled/genesis/com/moonsworth/lunar/CIORRIHHOHCOOOHRIIRORCORIIOIRH/OROIHROHIRIOOOCCICOOOICHRCOCHI.java:155` reads `.launch-class`, its builder at `:1151–1154` stores that value, the build call at `:1278` passes it to construction at `:660`, and the getter at `:713–715` returns it. `decompiled/genesis/versions.conf:9–19` supplies default `net.minecraft.client.main.Main`; the pinned file has one `launch-class` occurrence. This resolves the default reflective target **within this source/config witness**, not the selected version/overrides in a real launch.

The game loader's `findClass` source at `.../genesis/CIHOHRHCCIIHROIICOIICCHCHRHHOH.java:89–131` feeds uncached bytes through its Ichor pipeline and defines the returned class bytes/name. Cached bytes may skip or resume some stages (`:99–117`); exclusion and already-loaded branches also exist. This supports a transformation route rather than an unconditional fresh transformation of every class.

### Source-only Ichor dispatch and the namespace mismatch

The Genesis Ichor pipeline source `.../ichor/CRRCORCHIOCRROCCCHRORCOORCCRCI.java:92–121` uses `ServiceLoader.load(RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.class, loader)`, calls module `init(this)`, collects returned loaders and invokes their `loadIchor(...)`. Its service owner is `com/moonsworth/lunar/ichor/RHHIHCHCOHORHOCHRHCIIHRCIRIOOR`, whereas the canonical archive's provider resource uses `com.moonsworth.lunar.ichor.OOOIOHCCCRHHIIRHHIORRIOIRORICO`. The matching API types, module method names and descriptors have **not** been equated by bytecode or mappings.

Further source-only mechanism is visible in:

- `.../ichor/CCCRIROROCORHRRIIOCIOHRCROIOHH.java:100–155`: create/initialize per-stage Mixin runtimes, register hooks, then enter default phase.
- `.../ichor/OROIHROHIRIOOOCCICOOOICHRCOCHI.java:77–122`: reflectively bootstrap Mixin and iterate setup callbacks.
- `.../ichor/CCCRIROROCORHRRIIOCIOHRCROIOHH.java:307–326`: conditional `transformClassNode(...)` dispatch.
- `.../RORCHCRHRCIRHCHROIRCOCCICRHOIR/ORHIICHHOORORCHROCCICIIICCRHHI/RHCIRCIHHHIORORHORCHCOIHCRHRHR.java:9–18`: analogous helpers generate `mixins.<version-module>_<label>.json` and metadata names. Their names/owner differ from the canonical hook's missing superclass.

These witnesses explain how an Ichor/Mixin bridge can be structured. They do not close the canonical provider-to-Genesis linkage.

### Modern Minecraft initialization -> a different coordinator reference

`ModernMinecraftMixin` is annotated `@Mixin({Minecraft.class})` at source lines **201–202**. Its entry `ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR` is actually present at zero-based mixin-array index **49** in `decompiled/modern/mixins.modern_bridge_combined.json`; the package plus entry reconstructs the full mixin owner. The resource says `required: true`, `compatibilityLevel: JAVA_17`, and injector default `defaultRequire: 1` (`evidence/source-inputs.json`). These are configuration declarations, not evidence that the selected mixin was applied.

At source lines **562–571**, an ordinal-range annotation with `max = 39` accompanies `@Inject(method = {"run"}, at = @At("HEAD"))`; callback `impl$run(CallbackInfo)` calls `impl$init()`. At **547–560**, an ordinal-range annotation with `min = 40` accompanies an injection into `<init>(Lnet/minecraft/client/main/GameConfig;)V` at the `Minecraft.framebufferSizeChanged$v26_2()V` invocation; callback `impl$init$end(GameConfig, CallbackInfo)` stores the config and calls the same `impl$init()`.

`impl$init()` at **574–595** performs bridge/render setup, then source line **595** constructs `new com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR()`. This is `OldCoordinatorReference`, **not** the canonical `Coordinator` identity. It is absent from the canonical archive. The mixin class itself is absent there too. No matching original modern classfile, matching main-JAR donor or mapping was found for this equivalence. The ordinal annotation interpreter and successful injection into actual Minecraft bytes remain unverified. Do not relabel either branch as a guaranteed runtime invocation, and do not translate these ordinal values into Minecraft versions without separate evidence.

## Comparison with the existing guide

The pinned `fabric-mod/docs/deobfuscation/README.md:10–30,171–184` correctly separates operand coverage, behavioral review and runtime activation. The inspected `CORE-SYSTEMS.md` does not document `Genesis`, `ClientGameBootstrap`, this module-to-hook chain or the coordinator constructor call at BCI 1536. This task adds exact factory/registration gates, singleton-before-start ordering, an independent archive-wide no-constructor-reference result, the source/config reflective default, and a precise source-only Minecraft injection candidate with the cross-archive identity gap retained. It makes no claim that these findings were absent from every other repository artifact.

Task15 independently reports its repository Genesis search in `decompiled/agent45-wave2/15-bootstrap-recovery/result.json` and `evidence/scan-summary.json`: 2,464 archive paths, 2,376 readable, 88 errors, no selected Genesis loader/base-Genesis hits. That is reused evidence with qualified negatives (malformed/disappearing inputs, no recursive nested archive scan or prefixed snapshot-entry scan), not a scan rerun by task35. Task35 also found no loose `Genesis.class` via repository glob. The historical external Genesis donor was not accessed; its old documented hash is not treated as a current input hash.

## Remaining edges and next action

1. Stage authorized, hash-pinned **matching** original Genesis/Ichor, version/modern and Minecraft archives inside repository inputs. Task15's missing bootstrap bytecode remains its recovery scope.
2. Prove the actual canonical service type/loader consumes this provider and calls its factory/`loadIchor` with compatible descriptors. Resolve the observed service-owner divergence before drawing a cross-archive call edge.
3. Obtain the canonical naming-helper superclass and hook dispatcher. Resolve exact configuration filenames, class-loader resource provenance, stage order, exclusions/cache branches and version-annotation selection from original bytes.
4. Inspect matching original mixin and Minecraft `main`, constructor and `run` bytecode. Prove both the launch-to-target path and injected callback membership/target descriptors, recording original offsets and the transformed insertion when available.
5. Supply a bytecode/mapping proof equating the modern `OldCoordinatorReference` with the canonical `Coordinator`, or retain them as separate builds. Only then can the external construction edge be joined to proven `Coordinator.<init>()V -> start()V` BCI 1536.

Runtime activation remains untested even after a complete static chain. No compile/recovery/strict-match/admission claim is made: recovered identities **0**, main-JAR metric delta **0**.

## Commands, outputs and verification

Commands actually executed for this task, from `D:/projects/Lunar-client-crack`:

```powershell
& './decompiled/agent45-wave2/35-bootstrap-bridge/inspect-original.ps1'
node ./decompiled/agent45-wave2/35-bootstrap-bridge/scan-static.cjs
node ./decompiled/agent45-wave2/35-bootstrap-bridge/finalize.cjs
```

The first script ran five targeted `javap` invocations, all exit 0; their full argument arrays are retained in `evidence/javap-commands.json`. Finalization records `javap -version`, the running Node version, command receipts, input/index hashes, additional source snapshots and validations. Earlier orientation used read/grep/glob tools and a read-only `.NET ZipFile` resource inspection; no reconstructed command string is presented as an exact receipt for that orientation.

Only `decompiled/agent45-wave2/35-bootstrap-bridge/` was written. The exact file list is `result.json.changed_files` and `inventory.json`; the inventory records hashes for every non-self/non-verification output. `evidence/final-verification.json` hashes the finished report/result/inventory and records local assertions. Original archives, navigation sources, shared documentation, task15 outputs and existing indexes were not modified. No network, target/client/native execution, nested agents, Git operations, compilation, dependency installation or shared-output regeneration occurred.
