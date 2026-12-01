# Task 32 — SBA option source, native IDs and external inventory boundary

Status: **STATIC_BOUNDARY_NARROWED_NATIVE_OWNER_UNMATCHED**.

New static proof was obtained: **all 107 native constructor sites in the registry factory, including its conditional sites, resolve to original literal `getId()` bodies; none normalize to `sba`**. The main-JAR SBA option-key evidence is confined to `ModSba`. The same Apollo adapter also reports installed external mods through Ichor, but that reviewed response path serializes external IDs rather than constructing or registering native option owners. No SBA native owner or path rewrite was proved. Keep Apollo `sba` **UNMATCHED**.

No supplied client, recovered target class, native library, service or external process was activated. No network, private profiles, nested agents, shared edits, admissions or commits were used. The only Java code executed was the new inert classfile reader and JDK static disassembler. No recovery, behavior-completion, runtime-activation or original-source-identity claim is made.

## Scope and prior evidence

Followed `decompiled/agent45-wave2/README.md` and `fabric-mod/docs/deobfuscation/README.md`. The latter, lines 32–34 and 193–194, preserves `sba` as unmatched and leaves its external/runtime adapter relation open. `CORE-SYSTEMS.md:255` also leaves its exact native registration unresolved. Existing `module-options.csv`, `native-module-traces.csv`, `module-coverage.csv`, `module-constructions.csv` and complete bytecode indexes were inspected before probing the JAR.

Task33's `33-uhc-adapter/REPORT.md` already establishes the shared schema/options → generic adapter → normalized native-ID filter. This task consumes that finding and does not redo the UHC migration, reflection loader, generic registry construction or availability-filter investigation. Its additions are SBA-specific source/operand evidence, the complete factory constructor/ID exclusion, and the distinct external installed-mod reporting boundary. Task31's NEU ownership was not investigated.

The coordinator supplied the newer admission baseline, record017 / 667. This is a flow-only investigation: no identity was selected for recovery, no admission count was independently reclassified, and no admission file was edited.

## Input identity and notation

`lunar-original.jar`: **58,984,756 bytes**, SHA-256:

```text
6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441
```

`evidence/input-hashes.json` pins 20 decisive repository inputs, including the original JAR, complete class/reference/bootstrap indexes, schema/native joins and six readable source units. `Verify.ps1` rechecked every length/hash after analysis. Individual original class hashes occur in the CP/getter/type outputs; all 408 native-interface-closure class hashes agree with the existing complete classes index.

Report aliases below are navigation labels only. Exact internal owners are in `evidence/owners.json` and `result.json`:

| Alias | Original owner |
| --- | --- |
| Schema | `com/lunarclient/apollo/mods/impl/ModSba` |
| Mods | `com/lunarclient/apollo/mods/Mods` |
| A — adapter | `com/moonsworth/lunar/client/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` |
| R — factory owner | `com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CCIHRCIHIIRIRCCRORROORHRRRICCC` |
| N — native contract | `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC` |
| S — separate Skyblock parent | `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/RRRHHRIRCHOHIRORRCRCHIROOHCHRO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC` |

All disassemblies are original-JAR `javap -p -s -c -l`. PCs are method-local original bytecode offsets, not readable source lines. Readable source paths below are relative to `decompiled/render-complete/readable/` and use those exact owners plus `.java`.

## 1. Exact SBA source and constructor/default arguments

`Mods.<clinit>()V` allocates a 92-element Class array at PCs **0–2**, pushes index **4** at **26**, loads **Schema.class** at **27**, and stores it at **29**. The sole external symbolic reference to Schema in the complete reference index is this class literal. There are **1,363** selected reference rows: **1,362** within the schema holder and **1** external; there is no external direct schema constructor or field access in that selection. Reflection is already accounted for by Task33, so absence of direct references is not absence of schema loading.

`Schema.<clinit>()V` constructs the first option using the actual two-element path **`["sba", "enabled"]`**:

| PC | Original operand / argument |
| --- | --- |
| 0 | `SimpleOption.builder()Lcom/lunarclient/apollo/option/SimpleOption$SimpleOptionBuilder;` |
| 3–16 | Two-element String array; `sba` at **9**, `enabled` at **14** |
| 17 | `SimpleOption$SimpleOptionBuilder.node([Ljava/lang/String;)Lcom/lunarclient/apollo/option/OptionBuilder;` |
| 34–38 | `iconst_0`; `Boolean.valueOf(Z)Ljava/lang/Boolean;`; `defaultValue(Ljava/lang/Object;)Lcom/lunarclient/apollo/option/OptionBuilder;` |
| 44 | `notifyClient()Lcom/lunarclient/apollo/option/OptionBuilder;` |
| 50–53 | `build()Lcom/lunarclient/apollo/option/SimpleOption;`; store `ENABLED:Lcom/lunarclient/apollo/option/SimpleOption;` |

The private `Schema.<init>()V` calls only `Object.<init>()V` at **1** and returns at **4**. It is a schema holder, not an evidenced native module constructor.

All **90** option paths load literal `sba`; all 90 static option stores are checked. The schema comprises **86 Boolean**, **3 Color** and **1 Float** declarations. The `enabled=false` value above is a schema default, not a claim about native state or runtime activation. Evidence: `evidence/sba_schema.javap.txt`, `sba-options.csv`, `sba-external-references.csv`; readable Schema `.java:12–103`, Mods `.java:102`.

## 2. Conditional registration cannot supply SBA through any direct factory slot

R's factory is exactly:

```text
OOOCIICRRROIHORCROOOOOIRIHCHRO()Ljava/util/Set;
```

`evidence/registry-constructor-operands.csv` selects its **107** exact `<init>` invocation operands from the pinned full reference index. Each owner/descriptor/PC is independently checked against `evidence/native_registry.javap.txt`. `registry-native-id-join.json` then follows original superclass identities to the declared `getId()Ljava/lang/String;` body. All **107 owners** have an exact `ldc`/`ldc_w` + `areturn` getter. All their IDs are ASCII UPPER_UNDERSCORE, and all normalize to a value other than `sba`.

The enumeration includes the main 88-element array, the environment branch, the nested version branch, the RADIO feature branch, and the final additions. Relevant bounds and constructor arguments:

| Original factory evidence | PCs / result |
| --- | --- |
| Array length 88 | `bipush 88` at **1** |
| Environment gate | field `RIOHICOHHCOICORRHIRICCOOCIICHC:Z` at **1307**; `ifne 1548` at **1310** |
| Panorama constructor | `iconst_0` at **1319** → `(Z)V` at **1320**; actual getter is `PANORAMA_MAKER` |
| Debug-renderer constructor | `iconst_0` at **1353** → `(Z)V` at **1354**; actual getter is `MC_DEBUG_RENDERER` |
| Version sub-branch | `MC_VERSION:I` at **1423**, compare against **8**, `if_icmplt 1445` at **1428** |
| RADIO sub-branch | `RADIO` at **1548**, `isEnabled()Z` at **1551**, `ifeq 1576` at **1554**, constructor `()V` at **1563** |
| Constructor descriptors | **105 `()V`**, **2 `(Z)V`**; neither Boolean argument is an ID |

The remaining non-constructor factory calls are retained in `registry-other-calls.csv`; they are the array-to-LinkedHashSet helper at **1303**, Set additions, and the RADIO predicate. This records the direct factory operand boundary, not a proof that no later code can mutate an exposed Set.

The wider original hierarchy probe follows **both interfaces and superclasses**: **408** native-contract types including N, **385** declared String `getId()` methods, **359** exact literal getters and **26** nonliteral/no-Code getters. The 26 are retained in `unresolved-native-getters.csv`; none is the getter selected for the 107 direct factory owners. This distinction prevents a claim that every possible native identity or dynamically supplied object has been resolved.

## 3. Why the Skyblock parent is not SBA

R constructs S with `new` at **1152** and `S.<init>()V` at **1156**. S's constructor passes **false** to its superclass `(Z)V` at PCs **1–2**. Its own:

```text
getId()Ljava/lang/String;
  0: ldc "SKYBLOCK"
  2: areturn
```

A's already-reviewed native predicate is:

```text
OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
  Ljava/lang/String;
  Lcom/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
)Z
```

It loads `CaseFormat.UPPER_UNDERSCORE` at **1**, `LOWER_HYPHEN` at **4**, invokes `N.getId()Ljava/lang/String;` at **8**, converts at **13**, and calls `String.equalsIgnoreCase(Ljava/lang/String;)Z` at **16**. Applying this exact ASCII format operation to S yields **`skyblock`**, which differs from the schema's **`sba`**. The separate parent must not be substituted. Evidence: `skyblock_parent.javap.txt:580–586,2073–2077`, `adapter.javap.txt:778–788`, join row `constructor_pc=1156`; readable S `.java:284–285`, A `.java:165–176`.

## 4. SBA string/key evidence narrows native ownership

The corrected `SbaStaticProbe.java` reads classfile bytes directly from the pinned original ZIP. It parsed **17,432 classes, zero failures**, without defining or initializing any supplied class. Its narrow name whitelist covers the standalone token `sba`, `skyblock.?addons`, `biscuit`, and Schema's exact internal owner. It emits only **3 CP UTF-8 rows**:

- Schema's internal owner in Schema and Mods.
- Literal `sba` only in Schema.

The probe also derives all **89 multiword** identifier-shaped SBA option keys directly from Schema's original `CONSTANT_String` entries. It searches their hyphenated form, lower-camel form and UPPER_UNDERSCORE form throughout original CP UTF-8 entries. All **176 matching entries** belong to Schema; **zero other class owners** match. The generic single-word `enabled` key is deliberately excluded because it is not an ownership discriminator.

Evidence: `evidence/probe-02/{probe-summary.json,sba-constant-pool.csv,sba-option-key-overlap.csv,native-types.csv,native-id-getters.csv}`. These are bounded exact literal/key observations. They do not exclude computed strings, differently named adapters, reflection, transformed classes or external implementations.

## 5. The external Ichor path reports IDs; it does not prove a settings owner

A also contains:

```text
CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
  Lcom/lunarclient/apollo/modsetting/v1/InstalledModsRequest;
)V
```

At **0** it loads the client Class, at **2** calls **`com/moonsworth/lunar/ichor/api/IchorAPI.getPipeline(Ljava/lang/Object;)Ljava/util/Optional;`**, at **5** calls `orElseThrow()Ljava/lang/Object;`, at **8** casts to **`com/moonsworth/lunar/ichor/CRIHCRIRROOHHOHCCHOCIICHHIRRHR`**, then calls:

```text
RIRIRRORIOIRRRRIHORHIIOCRROOCC()Ljava/util/stream/Stream;
```

at **11** and `Stream.toList()` at **14**. It pages that external list in groups of 100, uses callback factories at **94** (bootstrap #4) and **105** (bootstrap #6), builds `InstalledModsResponse` at **158–183**, and calls `sendPacket(Lcom/google/protobuf/Message;)V` at **191**. The complete reviewed method ends at **200** and contains no native-owner registration.

Bootstrap #6 resolves to A's:

```text
ICOIIRIRRICCHHCCHRIHCHIROCOOHO(
  Lcom/moonsworth/lunar/ichor/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
)Lcom/lunarclient/apollo/modsetting/v1/Mod;
```

That method invokes the **external object's** `getId()Ljava/lang/String;` at **4** and passes it directly to `Mod$Builder.setId(Ljava/lang/String;)Lcom/lunarclient/apollo/modsetting/v1/Mod$Builder;` at **7**. It conditionally copies the version at **12–23** and builds at **28**. There is no CaseFormat operation or conversion to N in this method.

Bootstrap #4 resolves to A's same-external-parameter method returning `ModGroup$Type`. PCs **18/24/35/41** choose Fabric-internal/Fabric-external/Forge-internal/Forge-external enum values using a version predicate and the external object's Boolean method. That is an inventory classification, not a conditional native `sba` constructor or an option bridge.

The original main JAR contains **zero** classes under `com/moonsworth/lunar/ichor/`. Thus the external stream producer and mod-object implementation are exact unresolved symbolic boundaries of this JAR. Repository navigation also found a separate `decompiled/genesis/.../IchorAPI.java` source snapshot; its displayed pipeline type differs from the required cast above. It was not executed, treated as an exact supplier, or substituted for missing original bytecode.

Evidence: `adapter.javap.txt:95–254`, `adapter-bootstrap-rows.csv`; readable A `.java:82–110`. No actual external SBA mod ID, inventory response, native registration, or external setting-consumer implementation was observed. The source establishes where such evidence would have to come from; it does not establish that SBA was installed or active.

## Validation, failure visibility and reproducibility

`Verify.ps1` passed. It verifies all pinned input hashes; independently computes the native closure from `classes.csv`; compares the 408 original class hashes/parents/interfaces; checks all 107 constructor operands and literal getter bodies; checks both false constructor arguments, 90 SBA schema paths/stores, the sole external Schema reference, key confinement, external request/ID serialization anchors and S's exact getter.

An initial superclass-only prototype returned an invalid one-type native closure. This was detected because N is an **interface**. The interface traversal was corrected, and the accepted output was written to **`evidence/probe-02/`**. The initial root-level probe outputs remain inventoried as superseded diagnostic artifacts and are explicitly excluded from the conclusion. `evidence/execution-notes.md` records that failure and commands actually run; `evidence/commands.txt` records the original source-launcher and six javap invocations. No target compilation, recovery or strict equivalence comparison was attempted or claimed.

Repeat from the repository root using the supplied JDK 21.0.11+10:

```powershell
& './decompiled/agent45-wave2/32-sba-adapter/attempt-01/Capture.ps1'
& './decompiled/agent45-wave2/32-sba-adapter/attempt-01/Supplement.ps1'
& './decompiled/agent45-wave2/32-sba-adapter/attempt-01/Verify.ps1'
& './decompiled/agent45-wave2/32-sba-adapter/attempt-01/Finalize.ps1'
& './decompiled/agent45-wave2/32-sba-adapter/attempt-01/VerifyInventory.ps1'
```

All writes are inside this owned attempt. `inventory.json` gives the exact relative file set, lengths and SHA-256 values for every other artifact in the attempt, including `REPORT.md`, `result.json`, scripts, evidence and superseded prototype outputs. It excludes itself to avoid recursive hashing; `VerifyInventory.ps1` checks its entire file set and every hash, all result evidence paths, the exact changed-file list and the unchanged coordinator baseline. `result.json.changed_files` is the exact repository-relative list including the inventory.

## Unknowns and next action

**New ownership proof: none. New static boundary proof: yes.** `nativeOwner=null`, `nativeIdStatus=UNMATCHED`, `runtimeActivationProven=false`, `behavioralReviewCompleted=false`.

What remains unknown is the exact, supplied external artifact whose bytecode implements the required Ichor pipeline stream/mod object and whether any registered object implements N with an ID normalizing to `sba`, or an adapter rewrites the SBA path before native filtering. Later native Set mutation, target transformation and the 26 nonliteral/no-Code getters outside the direct factory-owner join were not exhaustively resolved. Runtime reachability and activation were not tested.

Continue only from exact repository-supplied external class identities/hash provenance or a concrete original operand that inserts an SBA-compatible N object or rewrites `Option.getPath()[0]`. Keep the absent artifact/edge explicit. Do not promote S's `SKYBLOCK` ID, external inventory membership, schema existence or similar names to an SBA native owner.
