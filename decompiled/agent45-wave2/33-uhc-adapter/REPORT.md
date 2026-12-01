# Task 33 — Apollo `uhc-overlay` adapter and availability boundary

Status: **BOUNDARY_CLOSED_NATIVE_OWNER_UNRESOLVED**. Static investigation only; no target classes, client, native library, service, or network were executed. All new files are under `decompiled/agent45-wave2/33-uhc-adapter/`.

The newly closed boundary is the distinction between **schema registration**, **native availability**, and **native setting dispatch**. The supplied original JAR retains all six deprecated UHC Apollo options and feeds them into the generic mod-setting adapter without checking whether a matching native module is available. Applying an option later requires a normalized native `getId()` match. The reviewed adapter contains no alias or migration from `uhc-overlay` to Item Customizer. Therefore this investigation does **not** assign a native owner or change the existing `UNMATCHED` status.

## Baseline and improvement over the current guides

Read `decompiled/agent45-wave2/README.md` and `fabric-mod/docs/deobfuscation/README.md`. The latter, lines 32–34 and 193–194, leaves the ID unmatched and asks for current Apollo routing. `CORE-SYSTEMS.md:234–255` already describes migration of disk JSON from `UHC_OVERLAY` to `ITEM_CUSTOMIZER/CUSTOM_DROPPED_ITEMS`; it explicitly leaves the current mod-setting route open. `native-module-traces.csv:88` and `deobfuscation-links/module-coverage.csv:88` report `UNMATCHED` / `NO_CONSTRUCTION_LINK`.

This report adds original-Code arguments and offsets for the actual Apollo adapter construction, full-option collection wiring, the inbound key-membership check, the later native-ID predicate, and the filtered native collection used by that predicate. It also distinguishes the exact `UhcOverlay` search keyword from a module identity and supplies a complete, narrowly filtered constant-pool probe of the main JAR.

## Input identity and method notation

Original JAR: `lunar-original.jar`, 58,984,756 bytes, SHA-256 `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.

The aliases below are report notation only, not recovered names. Owners are JVM internal names. Disassemblies are original-JAR `javap -p -s -c -l` output; bytecode offsets are method-local. Readable source line numbers differ from the original class LineNumberTable; they are not interchangeable.

| Report alias | Exact owner / readable source path below `decompiled/render-complete/readable/` | Evidence |
| --- | --- | --- |
| A — adapter | `com/moonsworth/lunar/client/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` | `evidence/runtime_adapter.javap.txt`; source `.java:55–65,113–121,165–204` |
| M — Apollo runtime manager | `com/moonsworth/lunar/client/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO` | `evidence/runtime_manager.javap.txt`; source `.java:153–200,312–341` |
| B — Apollo runtime base | `com/moonsworth/lunar/client/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` | `evidence/runtime_base.javap.txt`; source `.java:38–43,59–70` |
| H — status helper | `com/moonsworth/lunar/client/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO` | `evidence/status_helper.javap.txt`; source `.java:34–41,69–85,110–133` |
| O — client options | `com/moonsworth/lunar/client/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` | `evidence/client_options.javap.txt`; source `.java:21–27,75–82` |
| R — native registry | `com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CCIHRCIHIIRIRCCRORROORHRRRICCC` | `evidence/native_registry.javap.txt`; source `.java:129–321` |
| C — configured native manager | `com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` | `evidence/configured_manager.javap.txt`; source `.java:33–39` |
| S — native set holder | `com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO` | `evidence/native_manager_base.javap.txt`; source `.java` |
| I — Item Customizer | `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/COCICIOHOOIIHHHIRCHORHIIHOHRIR/CRRRHIIOROHIIOHRHHHRHOHIHCROHC` | `evidence/item_customizer.javap.txt`; source `.java:32–48` |

All complete descriptors, including the long native-module parameter descriptors, are retained verbatim in `result.json` and in the disassemblies.

## 1. UHC schema is retained independently of native availability

`com/lunarclient/apollo/mods/Mods.<clinit>()V` builds its Class array with length 92. Index 91 is loaded immediately before `ldc ModUhcOverlay` at **548**; `Arrays.asList([Ljava/lang/Object;)Ljava/util/List;` at **551** supplies `ALL_MODS`, stored at **554**. This is the only external symbolic bytecode reference to `ModUhcOverlay` in the existing complete reference index. Evidence: `evidence/apollo_mods.javap.txt`, `evidence/uhc-reference-rows.csv`; readable `com/lunarclient/apollo/mods/Mods.java:102`.

`com/lunarclient/apollo/mods/impl/ModUhcOverlay.<clinit>()V` gives the first option the actual array arguments `["uhc-overlay", "enabled"]`: strings at **9**, **14**, builder `node([Ljava/lang/String;)Lcom/lunarclient/apollo/option/OptionBuilder;` at **17**. Boolean false is boxed at **35**, passed as `defaultValue(Object)` at **38**, and `ENABLED` is assigned at **53**. The five scale options repeat the same module path; each has min 1 and max 5 but no explicit defaultValue call. These schema limits are not recovered renderer defaults. Evidence: `evidence/uhc_schema.javap.txt`; readable schema `.java:10–23`.

Original verbose output confirms `@Deprecated` on the class and all six fields. The current annotation indexes agree: one class annotation and six member annotations. Deprecation does not remove these fields from this loader.

`com/lunarclient/apollo/mods/ApolloModsManager.loadModOptions()Lcom/lunarclient/apollo/mods/ApolloModsManager$Container;`:

- **29** reads `Mods.ALL_MODS`; **60** calls `Class.getDeclaredFields()`; **100** reads each field with argument `null` (static field access).
- **110** skips a null option. **124** inserts `(option.getKey(), option)` into a status map.
- **132** clones the option; **137–141** set that clone's `defaultValue` field to **null**; **147** appends the clone to the settings list.
- **170–176** construct `Container(Map,List)` with those two exact local collections. There is no native-module, version, server, feature-availability, or Deprecated predicate in this method.

Evidence: `evidence/apollo_loader.javap.txt:32–120`; readable `com/lunarclient/apollo/mods/ApolloModsManager.java:27–49`. An exception across **16–162** goes to **165**, logs, and still returns the accumulated collections: completion of all 92 holders is conditional on successful reflection. No runtime success is asserted.

## 2. Actual runtime registration and options constructor arguments

`M.RCRROOHROIHRCRIOHRRIRICOCHIHRI()Ljava/util/Map;` creates **A** with `new` at **185**, calls `A.<init>()V` at **189**, then calls its map-registration helper at **192**. The helper's complete descriptor is in `result.json`; it obtains the runtime module's `getId()` at **1** and inserts `(id, instance)` into the supplied Map at **8**. This is runtime-adapter construction evidence, not an A instance being executed.

`A.<init>()V` passes **`com/lunarclient/apollo/module/modsetting/ModSettingModule.class`**, loaded at **1**, into `B.<init>(Ljava/lang/Class;)V` at **3**. This is the generic `mod_setting` module contract, not `ModUhcOverlay.class`. Readable contract: `com/lunarclient/apollo/module/modsetting/ModSettingModule.java:23` (`@ModuleDefinition(id="mod_setting", ...)`). A also constructs H at **17** and registers its options-change listener with `handle(Class,Consumer)` at **32** (event Class at **24**, callback factory at **27**).

`A.RCCICCOIIHRHROCOOCHCRIIHHORIRC()Ljava/util/Collection;` returns `H.COICRCHIHROOOIIHCHOOIICOOHIOCR.getModSettingsOptions()` at **0–6**. `B.enable()V` retrieves that exact collection at **14**, checks only `Collection.isEmpty()` at **19**, and passes it into `O.<init>(Ljava/util/Collection;)V` at **33**. O passes **null ApolloModule**, then the supplied collection, to `OptionsImpl.<init>(Lcom/lunarclient/apollo/module/ApolloModule;Ljava/util/Collection;)V`. OptionsImpl iterates the collection at **48–92** and performs `registry.put(option.getKey(),option)` at **86** with no native-availability filter. Evidence: `evidence/runtime_base.javap.txt`, `evidence/client_options.javap.txt`, `evidence/options_impl.javap.txt:14–57`.

H's `<clinit>()V` submits a Runnable to the client executor at **8** and discards its Future at **13**. Its exact callback `lambda$static$0()V` calls the loader at **0** and stores the returned Container at **3**. These are scheduling/publication sites only; the analysis does not prove executor completion or initialization order before enable.

## 3. Key membership accepts a schema key; native dispatch has a later gate

`M.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Lcom/google/protobuf/Any;)V` selects an Apollo runtime module using packet `getApolloModule()` at **94** and lookup `(String,false)` at **97–98**; missing module skips at **105–111**. It enables/disables at **134/142**, checks enabled at **147**, looks up each property key in O's registry at **233**, and invokes its callback only when present (**250**). The callback unwraps the value at **17** and calls `O.set(Option,Object)` at **27**. No UHC-to-Item-Customizer substitution occurs in the reviewed method/callback.

The A options-change handler's full event descriptor is in `result.json`. It performs **`option.getKey()` -> O registry Optional** at **34–40** and returns at **46** only if missing; **50** calls A's `(Option,Object)V` dispatch. Thus this is membership in the schema-derived options registry, not proof of an available native module.

`A.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Lcom/lunarclient/apollo/option/Option;Ljava/lang/Object;)V` takes `getPath()[0]` as the module ID (**1–8**) and `[1]` as the setting ID (**10–13**). It reads R's native module set at **21**, creates a predicate capturing the first path component at **31**, applies `Stream.filter` at **36**, and invokes the setting consumer at **52**. Its bootstrap #13 resolves exactly to:

```text
A.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
  Ljava/lang/String;
  Lcom/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
)Z
```

That method's offsets **1,4,8,13,16** implement `apolloPath0.equalsIgnoreCase(CaseFormat.UPPER_UNDERSCORE.to(LOWER_HYPHEN, nativeModule.getId()))`. No alias table, legacy config converter, or case-insensitive contains comparison is used. The actual consumer (bootstrap #14) tests the second path component against `ENABLED` at **1–3**, calls the native enabled helper at **13**, or the native setting helper at **24**. Child and ordinary setting traversal occur **after** the parent ID match, not as a fallback for an unmatched first path component. Evidence: `evidence/runtime_adapter.javap.txt:426–553,737–790`; exact bootstrap target identities in `evidence/selected-bootstrap-rows.csv`.

## 4. Native availability filtering cannot supply an alias

`C.ROIOOIHCHOICRHIOIICRIIHCOCCORR()Ljava/util/Set;` calls R's `OOOCIICRRROIHORCROOOOOIRIHCHRO()Ljava/util/Set;` at **1**, applies `Set.removeIf(Predicate)` at **11**, initializes remaining entries at **24**, then invokes the additional set hook at **31**. The exact predicate is `C.HHOROIOROHOCRHCRCCCHORRCIORIRI(nativeModule)Z` (descriptor in result JSON). It asks for optional component `HOORORIIHHIHOORRCIICCCOCOOCRRI` at **1–4**, maps a callback at **9–14**, and uses **false** when absent at **17–21**. The mapped callback invokes `IHRRIHORRHOCOIOROOCIHROHHCOIRH.HROCROHICCOCHIHORIHROHIRCORHCC()Z` at **1** and negates it at **6–14**. Present/unavailable entries are removed; absent components are retained. Bootstrap #0 and #5 are preserved in the selected index extract.

`S.<init>()V` stores the returned filtered set at **25–28**. `S.IROOOHHROICCHORCICOCRCORHIRROH()Ljava/util/Set;` returns the stored field at **1–4**, which is the accessor A calls at **21**. This closes which collection supplies the native-ID predicate. It does not recover concrete environment predicates or guarantee survival of any given module.

R also has constructor-time environment/version/feature gates (existing guide). Item Customizer itself is constructed in R's main array at **1168/1172**, before the environment branch at **1307**; its constructor is `I.<init>()V`, whose superclass call is `(Z)V` with **false** at **1–2**. It is not a `UHC_OVERLAY` constructor.

`I.getId()Ljava/lang/String;` returns **`ITEM_CUSTOMIZER`** at **0–2**. Its metadata method `HHIIRCIRHHCHRCOIOOIORCIROOOCHH()Lcom/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOOIOHCCCRHHIIRHHIORRIOIRORICO;` instead loads **`UhcOverlay`** at **15** into a seven-keyword String array supplied to the metadata builder. Readable I `.java:37–43` and original disassembly agree. Consequently A's predicate normalizes this object's ID to `item-customizer`, which cannot equal `uhc-overlay`; search-keyword similarity cannot establish this binding.

## 5. Migration evidence stays a separate contract

The existing disk migration was checked in the original JAR, without treating it as an adapter:

- Owner `com/moonsworth/lunar/client/IROOICRHIOHHCHCHOCCRCROCRRCOHR/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CRIHCRIRROOHHOHCCHOCIICHHIRRHR`, method `RHOIROOICIIRHHIHICCHOCCHIOHROO(Lcom/google/gson/JsonObject;)V`: checks object-valued `UHC_OVERLAY` at **1–18**, removes that key at **25**. Its three-JsonObject callback uses `ITEM_CUSTOMIZER` at **2**, `CUSTOM_DROPPED_ITEMS` at **12**, and `options` at **64**, then transfers selected items and primitive Scale suffix keys. Evidence: `evidence/migration_move.javap.txt:189–221,296–384`; readable migration `.java:95–117`.
- The second scale converter remains captured in `evidence/migration_scales.javap.txt` and indexed by the constant-pool probe; its readable source is the sibling `HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.java:25–43`.

No reviewed Apollo dispatch method calls either converter. A disk-root JSON migration does not change `Option.getPath()[0]` in an Apollo packet.

## Measurements and validation

`ConstantPoolProbe.java` reads ZIP entries and the JVM constant pool using `DataInputStream`; it never defines a supplied class. It parsed **17,432 class entries, 0 failures**, and emitted **11 whitelisted UTF-8 matches in 5 classes**:

- `uhc-overlay` occurs as an exact UTF-8 constant only in `ModUhcOverlay`.
- `UHC_OVERLAY` occurs as an exact UTF-8 constant only in the two disk migration owners above.
- `UhcOverlay` occurs as an exact UTF-8 constant only in Item Customizer metadata.
- The `ModUhcOverlay` internal owner occurs only in itself and `Mods`.

The complete reference-index selection has **97 rows**: **96** from the schema holder itself, **1** external `Mods.<clinit>()V @548` class literal, **0** external `ModUhcOverlay` field accesses or constructor calls. This is a symbolic-reference count; reflective schema access is explicitly accounted for by the loader and is not denied by the count. No computed strings, dynamically injected classes, or external/native implementation can be excluded by this probe.

Captured **19 original-JAR disassemblies** (18 normal, 1 additional verbose), **132 selected bootstrap rows**, **6 member annotation rows**, **1 class annotation row**, and SHA-256/length for **30 input files**. The verbose schema SHA-256 matches the independently read ZIP entry and the existing member annotation coverage.

`FinalizeEvidence.ps1` checks the retained measurements, exact key bytecode anchors, bootstrap target, the original JAR hash, JSON readability and the unresolved ownership flags; its output is `evidence/verification.json`. This validates the evidence bundle, not original runtime behavior. No recovery/admission/strict-comparison claim is made.

## Commands actually run

All repository commands used `D:/projects/Lunar-client-crack` as working directory. The shell discovery ran `Get-Item 'lunar-original.jar' | Select-Object FullName,Length`, `python --version` (Python unavailable; no dependency installed), and JDK `javap.exe -version` (**21.0.11**). Subsequent work used only the supplied JDK and PowerShell.

```powershell
& './decompiled/agent45-wave2/33-uhc-adapter/CaptureEvidence.ps1'
& './decompiled/agent45-wave2/33-uhc-adapter/SupplementEvidence.ps1'
& './decompiled/agent45-wave2/33-uhc-adapter/FinalizeEvidence.ps1'
```

`evidence/commands.txt` enumerates the Java source-launcher and each original-JAR javap invocation with its arguments, plus static index selection. Dedicated read/grep/glob tools inspected the listed guides, indexes, readable source, and owned evidence. A PowerShell measurement command counted the 97 reference rows, 1 external row, 11 constant-pool rows, 5 matching classes and 30 hashes; `git status --short --untracked-files=no` observed the dirty shared workspace. No shared file was modified by this task.

## Files changed

New files only: `REPORT.md`, `result.json`, `ConstantPoolProbe.java`, `CaptureEvidence.ps1`, `SupplementEvidence.ps1`, `FinalizeEvidence.ps1`, and the exact 30 evidence output names listed in `result.json.changed_files`. `evidence/artifact-manifest.json` records relative names, lengths, and SHA-256 for every other file in this owned bundle; it excludes itself to avoid a recursive hash. No admissions, shared guide, shared index, source tree, original JAR, or other worker's output was edited.

## Remaining boundary and next action

**New proof was obtained for schema-to-adapter collection wiring and the later availability/ID gate. No new native ownership or runtime activation proof was obtained.** Keep `uhc-overlay` **UNMATCHED**, `runtimeOwnershipProven=false`, `behavioralReviewCompleted=false`.

The precise remaining requirement is an implementation whose actual registered/native `getId()` normalizes to `uhc-overlay`, or an exact code path that rewrites that Apollo module path to a different native ID before A's predicate. Neither appears in the reviewed adapter and symbolic references. A future static continuation should trace writes/mutations to S's exposed module Set and any external/runtime adapter inputs, if present among supplied repository artifacts, using exact call arguments. It must not substitute Item Customizer's migration/search keyword as that missing edge. Converter ordering and Item Customizer rendering are separate work and were not reclassified here.
