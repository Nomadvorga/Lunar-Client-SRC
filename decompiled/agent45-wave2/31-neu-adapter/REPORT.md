# Task31 — `neu` native registry, adapter, and availability investigation

Status: **COMPLETED_UNRESOLVED**. No new native identity or registration link for Apollo ID `neu` was proved. Keep it `UNMATCHED`. New static evidence closes the registry-ID, option-dispatch, and availability-filter boundaries below; it does not close the external implementation boundary.

The baseline remains 92 Apollo modules, 89 native candidate/construction links, with `neu`, `sba`, and `uhc-overlay` unmatched. Tasks32/33 and all shared outputs were left untouched. Every created artifact is under `decompiled/agent45-wave2/31-neu-adapter/`; `artifact-manifest.json` records the exact file list and hashes, excluding its own hash.

## Inputs and method

Read the wave README, deobfuscation entry guide, module coverage/construction indexes, and existing bytecode reference/declaration tables before inspecting exact targets. The original JAR SHA-256 is `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.

`investigate.mjs` streams existing reference rows, then opens only constructor-derived class entries in the original ZIP. It verifies all 107 selected class hashes against `classes.csv` and recognizes only literal `ldc`/`ldc_w` plus `areturn` bodies for `getId()Ljava/lang/String;`. No target classes are loaded or executed. Original-JAR `javap -p -c -s` independently verifies the 18 constructors outside the prior 89 links. Selected `javap -v` BootstrapMethods blocks confirm the actual predicate/consumer handles.

`owners.json` supplies the complete JVM internal names used by the labels below. Sources are navigation evidence under `decompiled/render-complete/readable/<owner>.java`; exact source paths and hashes are in `source-manifest.json` and `supplemental-manifest.json`. Bytecode evidence is authoritative where CFR output is ambiguous.

| Label | Full JVM owner |
| --- | --- |
| registry | `com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CCIHRCIHIIRIRCCRORROORHRRRICCC` |
| registryBase | `com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` |
| availabilityBuilder | `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/IHRRIHORRHOCOIOROOCIHROHHCOIRH$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` |
| utility | `com/moonsworth/lunar/client/util/OCCCRIOCCCOCOHHROCOICRIIHCICIC` |
| apolloAdapter | `com/moonsworth/lunar/client/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` |

## 1. Schema registration is not native construction

The sole indexed incoming reference to `com/lunarclient/apollo/mods/impl/ModNeu` is the class literal at offset **452**, `ldc`, in `com/lunarclient/apollo/mods/Mods.<clinit>()V`. `index-neuAll.csv` contains that reference and the 16 references inside `ModNeu`; there is no indexed native constructor reference to `ModNeu`.

`ModNeu.<clinit>()V` constructs an Apollo `SimpleOption`: `neu` at offset **9**, `enabled` at **14**, `node([Ljava/lang/String;)Lcom/lunarclient/apollo/option/OptionBuilder;` at **17**, Boolean true at **34–38**, and `notifyClient()Lcom/lunarclient/apollo/option/OptionBuilder;` at **44**. This proves the `neu.enabled` schema declaration, with a declared true default, not a native module implementation. See `javap/neu.txt`, source `com/lunarclient/apollo/mods/impl/ModNeu.java:41–48`.

`com/lunarclient/apollo/mods/ApolloModsManager.loadModOptions()Lcom/lunarclient/apollo/mods/ApolloModsManager$Container;` reads `Mods.ALL_MODS` at **29**, reflects declared fields at **60**, reads a static field at **100**, gets the option key at **119**, clones at **132**, and sets the clone's default field to null at **141**. It builds an option map/list container at **176**; it does not instantiate native modules. Thus the declared true schema default is distinct from the null-default cloned settings option. See `javap/apolloManager.txt:27–112`, source `com/lunarclient/apollo/mods/ApolloModsManager.java:27–49`.

## 2. All registry constructor IDs are accounted for; zero match `neu`

Registry population is `registry.OOOCIICRRROIHORCROOOOOIRIHCHRO()Ljava/util/Set;`. Existing index operands identify **107 constructor sites and 107 distinct owners**, including the prior **89** candidate links and **18** other owners. All 107 declare a direct literal-returning `getId()Ljava/lang/String;` in the original class bytes. All literals contain only uppercase ASCII letters, digits, and underscores, so the adapter's `UPPER_UNDERSCORE -> LOWER_HYPHEN` conversion is represented exactly by lowercasing and replacing underscores with hyphens. **Zero** normalized IDs equal `neu`.

The 18 other constructor sites are below. Offsets refer to `invokespecial <init>` in the registry population method. Full target owners and constructor descriptors are retained in `registry-unlinked-summary.csv`; all literal returns were independently checked with `javap` in `javap/registry-unlinked-getId.txt`.

| Offset | Constructor descriptor | Literal native ID |
| ---: | --- | --- |
| 1320 | `(Z)V` | `PANORAMA_MAKER` |
| 1338 | `()V` | `HUD_DEBUG` |
| 1354 | `(Z)V` | `MC_DEBUG_RENDERER` |
| 1372 | `()V` | `RAYCAST_DEBUG` |
| 1386 | `()V` | `TRANSFORMATION_DEBUG` |
| 1400 | `()V` | `FEATURE_FLAG_DEBUG` |
| 1414 | `()V` | `SETTINGS_OVERRIDE_DEBUG` |
| 1436 | `()V` | `TURBO_RENDERING_DEBUG_MOD` |
| 1451 | `()V` | `BASIC_DEBUG_MOD` |
| 1469 | `()V` | `EVENT_DEBUG_MOD` |
| 1483 | `()V` | `DYNAMICLISTENER_DEBUG_MOD` |
| 1497 | `()V` | `TICK_DEBUG` |
| 1511 | `()V` | `PATHFINDING_DEBUG` |
| 1525 | `()V` | `COSMETIC_DEBUG_MOD` |
| 1539 | `()V` | `SKYBLOCK_DEBUG_MOD` |
| 1582 | `()V` | `MODS_ENABLED_DEBUG_MOD` |
| 1601 | `()V` | `OPTIMIZATION_DEBUG_MOD` |
| 1620 | `()V` | `GECKOLIB_DEBUG_MOD` |

Evidence: `registry-constructors.csv`, `registry-id-bytecode.json`, `registry-id-normalization.json`, `index-registryFactory.csv`, and `javap/registry.txt`; registry source population at lines 130–320. This eliminates those 18 owners as a direct ID match on the observed Apollo dispatch path. It does not assert that the registry can never be mutated elsewhere.

## 3. Exact Apollo option dispatch scans native IDs, with no alias fallback in this method

In `apolloAdapter.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Lcom/lunarclient/apollo/option/Option;Ljava/lang/Object;)V`, offset **1** calls `Option.getPath()[Ljava/lang/String;`; offsets **6–13** take its first two elements. Offsets **18/21** retrieve the native registry and its set, **31** constructs the predicate, **36** filters, **47** constructs the update consumer, and **52** invokes `Stream.forEach`.

Bootstrap **13** at offset 31 is exactly:

```text
apolloAdapter.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
(Ljava/lang/String;Lcom/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC;)Z
```

That predicate calls native `getId()Ljava/lang/String;` at **8**, `CaseFormat.to(Lcom/google/common/base/CaseFormat;Ljava/lang/String;)Ljava/lang/String;` at **13**, then `String.equalsIgnoreCase(Ljava/lang/String;)Z` at **16**. The selected enum operands are `UPPER_UNDERSCORE` and `LOWER_HYPHEN`, at **1/4**. It is the module predicate, distinct from a different lower-camel child-option predicate.

Bootstrap **14** resolves to:

```text
apolloAdapter.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;Lcom/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC;)V
```

Its offset **3** compares the second path element with `ENABLED`; offsets **13/24** dispatch to the enable or property helper. With the 107 constructed IDs observed here, a `neu.enabled` update reaches no matching native object through this predicate. No `neu` alias table, external adapter invocation, or fallback is present in this option-dispatch method. This is a bounded static conclusion, not evidence that no other implementation exists.

The unconditional call at dispatch offset **78** targets `com/moonsworth/lunar/client/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(Ljava/lang/String;Ljava/lang/String;)V`. Its body checks a feature set at **5** and schedules an Optional consumer at **20/25**. The source callback at lines 260–263 constructs a feature-adoption request; its disassembly invokes `ApolloService$Interface.trackFeatureAdoption(Lcom/google/protobuf/RpcController;Lcom/lunarclient/websocket/apollo/v1/TrackFeatureAdoptionRequest;Lcom/google/protobuf/RpcCallback;)V` at **24**. This tail is telemetry, not a demonstrated NEU control bridge. No telemetry or network operation was executed.

Evidence: `javap/apolloAdapter.txt:331–367,579–624`, `javap/selected-bootstrap.txt:1–15`, `index-selected-bootstrap.csv`, `javap/adoption-telemetry.txt`; adapter source lines 165–188 and manager source lines 256–263. Native-to-Apollo status collection also starts from the native registry set, at `apolloStatus.HRIICORHHOOCICCORRHCHCHHIIHCCR()Ljava/util/Map;` offsets **11/14** (`javap/apolloStatus.txt:12–43`); it supplies no additional native owner.

## 4. Availability filters constructed modules; the module-name setter leads to ReplayMod

`registryBase.ROIOOIHCHOICRHIOIICRIIHCOCCORR()Ljava/util/Set;` calls population at **1**, creates bootstrap-0 predicate at **6**, removes rejected entries at **11**, initializes survivors at **24**, and runs the metadata hook at **31**. Bootstrap 0 resolves to:

```text
registryBase.HHOROIOROHOCRHCRCCCHORRCIORIRI
(Lcom/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC;)Z
```

The availability component is looked up at **1/4**; Optional mapping is at **14**, with absent-component default false at **17–21**. The mapper `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Lcom/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/IHRRIHORRHOCOIOROOCIHROHHCOIRH;)Ljava/lang/Boolean;` calls `HROCROHICCOCHIHORIHROHIRCORHCC()Z` at **1** and negates its result at **6–14**. This removes unavailable constructed entries; this filtering step does not supply a missing native implementation.

`availabilityBuilder.OHRHCIIHCCHROROHOHCRROROOOHIHO()Lcom/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/IHRRIHORRHOCOIOROOCIHROHHCOIRH;` has bypass branches at **0–26**. Otherwise it tests the stored predicate and module array, loops over module names, calls `utility.hasModule(Ljava/lang/String;)Z` at **84**, compares to configured polarity at **87**, and builds the availability value at **108**. It accepts any matching name under the selected polarity.

The index has three direct references to the two concrete module-name setter methods. Two are builder bridge delegations at offset **2**. The only ordinary caller is owner `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/COCOIIIHIRCIHIRRROHHRIRIHHOOCR/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`. Its `getId()Ljava/lang/String;` returns `REPLAYMOD` at **0/2**; its callback `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Lcom/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/IHRRIHORRHOCOIOROOCIHROHHCOIRH$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;)V` loads **`replaymod` at 7**, then invokes the positive-polarity setter at **10**. It does not pass `neu`.

Evidence: `javap/registryBase.txt:12–30,321–347`, `javap/availabilityBuilder.txt:143–204`, `javap/selected-bootstrap.txt:17–23`, `javap/replay-availability.txt`, and `index-availabilityModuleCallers.csv`. Supporting source ranges: registryBase 34–39, availability builder 91–109, ReplayMod source callback line 37. This caller count covers the concrete setter operands, not arbitrary reflection or every possible interface dispatch.

## 5. Exact external boundary remains unavailable in the main input

`utility.hasModule(Ljava/lang/String;)Z` tests a static bypass flag at **0/3**, gets the pipeline field at **6**, and calls:

```text
com/moonsworth/lunar/ichor/CRIHCRIRROOHHOHCCHOCIICHHIRRHR.hasModule(Ljava/lang/String;)Z
```

at **10**. The target owner and `com/moonsworth/lunar/ichor/api/IchorAPI` are both absent from the 17,432-row main-JAR class index and original ZIP entries. `external-boundary.json` records both checks. This proves an unavailable target body in the supplied main input, not that an external module named `neu` is installed or activated.

The installed-mod inventory follows a separate route: `apolloAdapter.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Lcom/lunarclient/apollo/modsetting/v1/InstalledModsRequest;)V` calls `IchorAPI.getPipeline(Ljava/lang/Object;)Ljava/util/Optional;` at **2**, then obtains the external module stream. Source lines 82–110 enumerate Ichor records and build response IDs/version fields. Inventory enumeration is not an implementation of `neu.enabled` control.

The original extracted service file `decompiled/original-full/META-INF/services/com.moonsworth.lunar.ichor.OOOIOHCCCRHHIIRHHIORRIOIRORICO` was also inspected; its provider constructs a Lunar extension list and yielded no NEU identity. A `decompiled/genesis/.../ichor/` source tree exists under a different set of obfuscated owners. No exact version/class-hash bridge to the absent target was established, so it was not used to guess an identity.

## Measurements and artifacts

| Measurement | Result |
| --- | ---: |
| Existing reference rows streamed | 1,139,661 |
| Main-JAR classes indexed | 17,432 |
| Registry constructor sites / distinct owners | 107 / 107 |
| Prior linked sites / remaining sites | 89 / 18 |
| Original-byte literal `getId` returns verified against class hashes | 107 |
| Remaining-owner `getId` bodies independently verified by `javap` | 18 |
| Normalized registry IDs matching `neu` | 0 |
| Incoming indexed `ModNeu` references | 1 class literal |
| Concrete module-name setter references / ordinary caller owners | 3 / 1 |
| Original-JAR bootstrap blocks cross-checked | 3 |
| Successful `javap` invocations | 33 (11 initial, 22 follow-up) |
| New `neu` native registration links | 0 |

The exact commands and exit statuses are in `commands.json` and `supplemental-commands.json`. From the repository root, the analysis commands actually run were:

```powershell
& 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/javap.exe' -version
node 'decompiled/agent45-wave2/31-neu-adapter/investigate.mjs'
node 'decompiled/agent45-wave2/31-neu-adapter/complete-evidence.mjs'
node 'decompiled/agent45-wave2/31-neu-adapter/verify-artifacts.mjs'
```

The initial Python attempt was unavailable in this environment; analysis used Node v22.22.3 instead. The first follow-up run stopped before writing because its identifier-shape check excluded leading digits (`3D_SKINS`, `2D_ITEMS`). After inspecting those exact values, the check was corrected to allow digits; the complete rerun succeeded. No original code, IDs, or evidence were altered to pass that check. The JDK reports 21.0.11.

`input-manifest.json` hashes the JAR and principal indexes. `source-manifest.json` hashes inspected source inputs. `supplemental-manifest.json` hashes follow-up excerpts and inputs. Final validation passed all **15 checks**, including **137** manifest-entry comparisons. `validation.json` records those results. `artifact-manifest.json` lists all **48** changed files in this owned directory, including the three analysis/verification scripts, report, result, CSV/JSON evidence, and original-JAR disassembly excerpts; it hashes 47 artifacts and excludes its own hash. The class parser's scope is literal-return extraction, not source recovery or runtime validation.

## Remaining unknowns and next action

Confidence is high for the exact static operands, literal IDs, normalized-ID exclusion, and absent main-JAR targets. **No new proof of a native `neu` owner was obtained.** There is no verified external adapter, installed-module instance, availability result, enable/disable lifecycle, rendering path, or runtime activation for `neu` here. The registry accessor exposes its set; this task did not exhaustively audit subsequent mutations or every external callback. No conclusion about tasks32/33 follows from these results.

Next action: locate a repository-supplied, version-matched Ichor/runtime or NEU adapter artifact, establish its class hashes/ownership against the exact external descriptors above, then trace any explicit `neu` registration and option-control bridge. If that artifact remains absent, keep the three-module baseline unchanged and carry this input boundary forward. No downloads, dependency installation, client execution, service startup, commits, or shared-source changes were performed.
