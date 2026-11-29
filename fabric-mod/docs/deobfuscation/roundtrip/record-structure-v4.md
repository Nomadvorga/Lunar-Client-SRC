# Supplemental record structure audit, cycle 4

This is an independent, JDK-only, offline audit of selected class-file facts. It does not modify or replace `fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java`. Every audit report states `strict_match_proven:false`, `runtime:false`, `whole:false`, and `target_classes_loaded_or_executed:false`. A parsed class is not a verified or executed class. No original/client classes were defined, reflected on, initialized, or executed.

Authored source: `fabric-mod/tools/deobfuscation/RecordStructureAudit.java`. Durable scope: `decompiled/roundtrip-candidates/record-structure-v4/`. Ephemeral build: `fabric-mod/build/deobfuscation/roundtrip-agent-record-structure-v4/`. This document's path follows the coordinator's corrected instruction. No Git, network, Gradle, agents, previous-trial compilation, oracle changes, or writes into previous scopes were used.

## Main finding: the originals do not contain Record attributes

All four selected originals have superclass `java/lang/Record` and no class-level `Record` attribute. The two event classes have class-file version **61.0**; the two WebOSR classes have version **60.0**. Therefore the exact `Record` component list is **absent**, not an empty list and not a list reconstructed from bootstrap strings. There are no original record-component Signature/annotation/unknown-attribute values to recover. Field, method, constructor, class Signature, nesting, bytecode and bootstrap facts remain independently observable.

The original inputs are saved files from existing scopes. `evidence/original-container-binding.json` binds each selected original's complete SHA-256 to its entry in the unchanged original container. The full reports retain selected canonical facts without string truncation; `evidence/*-original-javap.stdout.log` supplies independent offline JDK disassembly. Durable copies of all six present selected class files are under `evidence/selected-inputs/`; they are evidence bytes only, never classpath inputs for execution.

| Friendly description | Exact class entry suffix | Original SHA-256 |
| --- | --- | --- |
| EventListener | `OOOIOHCCCRHHIIRHHIORRIOIRORICO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO.class` | `77f603cb0bb1f133bb69c14966fca16d1eceeff1ad5b3853c785253b728b7ed6` |
| PendingChange | `OOOIOHCCCRHHIIRHHIORRIOIRORICO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class` | `d7294b5e2ea897f7e7aa620b0f238acf7957faf2ffe3f2bc384869636c3c2c25` |
| WebOSR FileSystem.Payload | `com/moonsworth/webosr/handler/FileSystem$Payload.class` | `aafad285e050677cd3a22ef27cf3184f877f78d8bc128cee6cb6f4a8d16aecd4` |
| WebOSR FunctionBus.MethodInstancePair | `com/moonsworth/webosr/javascript/FunctionBus$MethodInstancePair.class` | `c472ba205b9f023ac760081ca95bc4203794946307e6f75e9de8bd15fe49cfa3` |

The first two entry suffixes have prefix `com/moonsworth/lunar/client/`. Friendly descriptions are not recovered binary names or record components.

## Exact original member and recipe identities

All listed backing fields are access `0x0012` (private final instance). All listed getter methods are access `0x0001`, and each has exactly `aload_0; getfield <exact owner/name/descriptor>; <typed return>` with no exception handlers. A getter's identity is established by these instructions, independently of the bootstrap label and field name. No missing accessor is added for javac.

EventListener has access `0x0031`; class Signature is `<T:Ljava/lang/Object;>Ljava/lang/Record;`. Constructor identity is public `<init>(ILjava/util/function/Consumer;)V`, with Signature `(ILjava/util/function/Consumer<TT;>;)V`. Its ordered ObjectMethods string is `priority;consumer`:

| Ordinal / bootstrap label | Exact field | Descriptor | Exact getter |
| --- | --- | --- | --- |
| 0 / priority | `CIRRHHCOHOCOIOHHOOCOCHRICHCRHH` | `I` | `priority()I` |
| 1 / consumer | `IOCICCCIHRCOIRHRIIHCOHOIHRRORR` | `Ljava/util/function/Consumer;` | `CCOHOHHOORIICIHOICHORCHOHORHOR()Ljava/util/function/Consumer;` |

The consumer field Signature is `Ljava/util/function/Consumer<TT;>;`, and the getter Signature is `()Ljava/util/function/Consumer<TT;>;`. Constructor stores occur at offsets 6 and 11, adjacent to `this` and parameter loads from slots 1 and 2.

PendingChange has access `0x0031`; class Signature is `<T:Lcom/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;>Ljava/lang/Record;`. Constructor identity is protected `<init>(ZLjava/lang/Class;Ljava/util/function/Consumer;I)V`, with Signature `(ZLjava/lang/Class<TT;>;Ljava/util/function/Consumer<TT;>;I)V`. It has NestHost equal to the containing `CRRRHIIOROHIIOHRHHHRHOHIHCROHC` class. The ordered ObjectMethods string is `register;event;consumer;priority`:

| Ordinal / bootstrap label | Exact field | Descriptor | Exact getter |
| --- | --- | --- | --- |
| 0 / register | `ICCICRCIHHHHOICIRCOORHIOOORROO` | `Z` | `HOIHHHORRROHCRHICCIRIHCOHOCCCR()Z` |
| 1 / event | `ORIROOCCIOCOHCHRHIIOCRCRHCHHRH` | `Ljava/lang/Class;` | `HIIOOOHRHIORIOHCIROICORICICCIH()Ljava/lang/Class;` |
| 2 / consumer | `HOIOORHRCIIIOIHRRCOIRIRHICCOCR` | `Ljava/util/function/Consumer;` | `CCOHOHHOORIICIHOICHORCHOHORHOR()Ljava/util/function/Consumer;` |
| 3 / priority | `RHHOIRRHRIIRRHOCOHCHRRRIHRHORH` | `I` | `priority()I` |

The event field/getter Signatures are `Ljava/lang/Class<TT;>;` / `()Ljava/lang/Class<TT;>;`; consumer has the analogous `Consumer<TT;>` Signatures. Constructor stores are at 6, 11, 16, 22, adjacent to slots 1, 2, 3, 4. Nest/InnerClasses identities and access flags are retained in full JSON and javap evidence.

FileSystem.Payload's ordered labels, fields and getter names all agree lexically, but remain independent evidence:

| Ordinal / label and field | Descriptor | Getter descriptor |
| --- | --- | --- |
| 0 / buffer | `Ljava/nio/ByteBuffer;` | `()Ljava/nio/ByteBuffer;` |
| 1 / length | `I` | `()I` |
| 2 / mimeType | `Ljava/lang/String;` | `()Ljava/lang/String;` |
| 3 / statusCode | `I` | `()I` |

Its public constructor is `(Ljava/nio/ByteBuffer;ILjava/lang/String;I)V`. Stores at 6, 11, 16, 22 are adjacent to slots 1..4. NestHost is `com/moonsworth/webosr/handler/FileSystem`; its own InnerClasses flags are `0x0019`. The original constructor has no MethodParameters attribute.

FunctionBus.MethodInstancePair's ordered labels equal the following exact field/getter names. Getter descriptors are `()` followed by the field descriptor:

| Ordinal / label and field | Descriptor |
| --- | --- |
| 0 / instance | `Ljava/lang/Object;` |
| 1 / method | `Ljava/lang/invoke/MethodHandle;` |
| 2 / async | `Z` |
| 3 / passInstance | `Z` |
| 4 / params | `[Ljava/lang/reflect/Parameter;` |
| 5 / returnType | `Ljava/lang/Class;` |
| 6 / hasBrowser | `Z` |
| 7 / hasPromiseJS | `Z` |
| 8 / promiseValueType | `Ljava/lang/Class;` |
| 9 / hasStringArray | `Z` |
| 10 / requiredJsArgCount | `I` |

The two `Class` fields have Signature `Ljava/lang/Class<*>;`, and their getters have Signature `()Ljava/lang/Class<*>;`. Protected constructor descriptor is `(Ljava/lang/Object;Ljava/lang/invoke/MethodHandle;ZZ[Ljava/lang/reflect/Parameter;Ljava/lang/Class;ZZLjava/lang/Class;ZI)V`; its Signature substitutes `Ljava/lang/Class<*>;` for each `Class`. Stores at 6, 11, 16, 22, 28, 34, 40, 46, 52, 58, 64 are adjacent to slots 1..11. NestHost is `com/moonsworth/webosr/javascript/FunctionBus`; its own InnerClasses flags are `0x001c`. The original constructor has no MethodParameters attribute.

For every selected original there is one ObjectMethods bootstrap. The exact handle is `REF_invokeStatic` (6), Methodref `java/lang/runtime/ObjectMethods.bootstrap`, descriptor:

```text
(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;
```

Arguments are the exact owner Class, the ordered semicolon string above, then ordered `REF_getField` (1) handles to the exact fields above. Each recipe correlates without ambiguous or mismatching handles in these four inputs. `toString` and `hashCode` invokedynamic uses are at bytecode offset 1; `equals` is at 2. Dynamic descriptors are respectively `(L<exact-owner>;)Ljava/lang/String;`, `(L<exact-owner>;)I`, `(L<exact-owner>;Ljava/lang/Object;)Z`. Full resolved handles and instructions are preserved, not replaced by a hypothetical source call to `ObjectMethods.bootstrap`.

## Exactly two saved scopes; no prior trials recompiled

`evidence/events-saved-comparison.json` selects only the two event entries, reading originals from `events-v3/evidence/proof-01/original-inputs` and checking the existing `fabric-mod/build/deobfuscation/roundtrip-agent-events-v2/raw-listener/classes` generation. Neither requested generated class is present. Both comparisons are `UNPROVEN_INPUT`, with generation `MISSING`; an empty differences list here means **no comparison was possible**, not equality. No alternative trial was compiled or substituted.

`evidence/webosr-saved-comparison.json` reads originals from `webosr-v3/build/inventory/original-classes` and the existing `webosr-v3/build/trial-02-overlay/all-classes`. Both parse, and both comparisons are `MISMATCH`:

| Saved generation | SHA-256 | Difference leaves |
| --- | --- | --- |
| FileSystem.Payload | `546dcf08df38075dba8e3885aebe93c78a523a427152a51308bb6b3d69987795` | 4 |
| FunctionBus.MethodInstancePair | `1ada1da4a9d6b94eaf5ee211048d744cf9452854afc00c36704225021bc2eff5` | 6 |

Both generations have a Record attribute and ordered components, unlike their originals, and MethodParameters on the constructor. Payload's components have no attributes. MethodInstancePair's `returnType` and `promiseValueType` components each have Signature `Ljava/lang/Class<*>;`; other components have no attributes. These are **generation facts only**. Difference leaves are structural tree differences, not a count of independent semantic defects: sorted attribute-list insertion shifts subsequent Signature positions. No other supplemental fact differences were observed in these two pairs; excluded debug/frame facts and the strict oracle were not remeasured.

## What the auditor checks and refuses to infer

The tool reads class files or explicit `JAR!entry.class` byte streams using only the JDK. It resolves constant-pool references, bootstrap handles/arguments, fields and methods into canonical JSON. Fields/methods sort by exact name+descriptor; attributes sort by name; component order, annotation element order, type paths, recipes, bootstrap order, offsets, opcode widths, max stack/locals and exception handlers remain conservative facts. An unused constant-pool UTF entry does not change canonical facts. No type is loaded from audited inputs.

Record parsing retains the exact ordered component name and descriptor, nullable-vs-empty Record distinction, Signature, runtime visible/invisible annotations and type annotations. Component Signature syntax is checked as a field-type signature; component annotation targets must be `0x13`. Known attributes illegal on components are rejected. Unknown attributes retain complete raw hex, SHA-256 and an explicit CP-sensitive marker and make the input `UNSUPPORTED`; even identical unknown payloads cannot earn supplemental equality. Malformed input yields `INVALID`, an error, raw class bytes and SHA-256. Missing bytes yield `MISSING`. Structural equality is only named `SUPPLEMENTAL_FACTS_EQUAL` and never upgrades the three false proof claims.

Component correlations demand exact name+descriptor field/accessor identities and the component-derived constructor descriptor. For ObjectMethods, labels, owner, handle kind/owner/name/descriptor, arity, duplicate labels/fields and dynamic call signatures are checked independently. A non-field getter recipe is reported `AMBIGUOUS` and not translated into a guessed field. Conflicting identities report `MISMATCH`. Field getter candidates are an explicit list, not a choice made by type or ordinal. Constructor writes report exact instructions and adjacent parameter slots only; this is not control-flow/dataflow equivalence. Bootstrap strings are never promoted to missing Record metadata.

Bounds: 8 MiB per input class, 1..32 selected inputs, 200,000 ZIP directory entries, constant-pool/index/count constraints, Code length <=65,535, nesting <=64 and a fact-token budget. Parsing rejects incomplete reads, oversized declared lengths, duplicate attributes/members/components, bad CP tags/indices, annotation tags/targets/paths, unsupported versions, truncated instruction operands and invalid branch boundaries. Supported class major versions are 45..65; this audit accepts Record only at >=60 and does not claim preview-version support. The 128 MiB output-length guard runs after serialization; use the saved `-Xmx512m` launcher bound for untrusted inputs. The parser is deliberately bounded and conservative, not a complete JVM verifier.

Limitations: field/method/class generic Signatures are retained, but only component field-Signature syntax is checked; type-variable resolution/erasure compatibility and annotation type-path semantic applicability are unproven. SourceFile, source/debug attributes, local tables and StackMapTable are excluded from supplemental comparison. Full byte hashes bind them, and the existing strict oracle remains responsible for strict comparison. Nontrivial accessor bodies are retained as instructions without asserted getter equivalence. General bytecode verification, runtime behavior, native code, callers, other classes, all-jar coverage and source equivalence remain unproven. JSON list diffs can be noisy after member/attribute insertions.

## Source representability blockers and next exact evidence

An ordinary javac record declaration emits Record metadata and component-named backing fields/accessors. The originals have no Record attribute, and the obfuscated event classes additionally have three independent naming systems: ObjectMethods labels, backing fields, and getter methods. Choosing labels for source components would invent metadata and often accessor identities; choosing field names would create different accessors. The saved WebOSR generations demonstrate the metadata mismatch even with matching lexical names. An ordinary class declaration explicitly extending `java.lang.Record` is not a Java-source substitute, and the decompiled pseudo `ObjectMethods.bootstrap` calls are not evidence of source representability.

No transform, Record stripping, renamed field/accessor reconstruction, missing-method addition, compiler stub, or original execution was invented or performed. Next exact evidence is: (1) a saved emitted EventListener/PendingChange class with source/compiler command/provenance, since the selected generation is absent; (2) any proposed classfile-emission pipeline's actual output and byte-level provenance for preserving absent Record metadata and independently named members; (3) unchanged strict-oracle results for those exact output bytes, including frames, annotations, flags, nesting and bootstrap/instruction structure. These are evidence requirements, not a claimed working transform. Runtime and whole-jar proof remain separate and absent.

## Tests, commands and preservation

The actual compiler was `javac 17.0.19` at `C:\Program Files\Eclipse Adoptium\jdk-17.0.19.10-hotspot\bin\javac.exe`, with `--release 17 -proc:none -implicit:none`. The actual launcher was Temurin `java 21.0.11+10-LTS` at the corresponding JDK 21 `bin\java.exe`; the auditor and synthetic tests used `-Xmx512m`. Command JSON files retain exact argument arrays and executable SHA-256; saved version logs retain actual output. Only the new tool and new synthetic fixtures were compiled. Original disassembly used JDK 21 javap, never client execution.

`evidence/selftest.json`: **18 passed, 0 failed**, including normal record, zero components, nested generic record, visible/invisible component and type annotations, every strict byte prefix of the normal fixture, trailing data, invalid magic, oversized length, illegal component Code, raw unknown attributes, malformed Signature/annotation index, illegal type-annotation target, duplicate Signature, absent Record, independent component rename, unused-CP canonical stability, malformed instruction operands/illegal wide and path traversal rejection. The component rename test demands mismatch without renaming the field or accessor. `evidence/fixture-full-facts.json` preserves full selected fixture facts. No synthetic fixture class was defined or executed; tests manipulate bytes.

Fresh-copy reproduction from repository root (the sealed scope refuses to run in place):

```powershell
# In a separate unsealed copy with the recorded saved input paths available:
& './decompiled/roundtrip-candidates/record-structure-v4/reproduce.ps1'
& './decompiled/roundtrip-candidates/record-structure-v4/finish-proof.ps1'
```

`reproduce.ps1` records a result for each command and preserves successful completed commands on resume rather than replaying them. Inspect any failed result before an intentional retry; the script refuses blind retries. Saved audit commands can instead be copied verbatim from their `.command.json`, replacing only the output destination in a separate directory. CLI forms:

```text
java -Xmx512m -cp <new-tool-classes> RecordStructureAudit inspect <out.json> <classfile-or-jar!entry.class> ...
java -Xmx512m -cp <new-tool-classes> RecordStructureAudit compare <out.json> <original-directory-or-jar> <generation-directory-or-jar> <exact-entry.class> ...
java -Xmx512m -cp <new-tool-classes> RecordStructureAudit selftest <new-fixture-classes> <out.json>
```

The process exit code reports command completion, not structural equality: read report statuses. `finish-proof.ps1` only copies/hash-binds already measured bytes, validates saved results/logs, and checks protected inputs. It never repeats tests, comparisons, compilation or disassembly. See `completion-proof.json`, `durable-selected-inputs.json`, `original-container-binding.json`, `selected-inputs.json`, `build-outputs.json`, and full reports.

The before/after protected hashes agree: strict oracle `cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`; `lunar-original.jar` `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`; `webosr.jar` `9e327094bbb1b96b5d064e6b69abcbeb186f2bb38aa469a63883f2b7c6895392`. This is explicit hash protection for those three inputs, not a Git-wide assertion about concurrent work.

Final action is `reproduce.ps1 -Seal`: it inventories the authored Java tool, this document, and every file in the new scope except the inventory itself into `decompiled/roundtrip-candidates/record-structure-v4/FINAL-SHA256.json`. Its SHA-256 is returned separately to the coordinator. No authored files are written after sealing. Commit and push belong to the coordinator.
