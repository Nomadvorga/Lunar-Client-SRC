# Type annotation audit v4 — supplemental offline evidence

The new standalone `fabric-mod/tools/deobfuscation/TypeAnnotationAudit.java` parses and compares selected `RuntimeVisibleTypeAnnotations` and `RuntimeInvisibleTypeAnnotations` inventories without loading client classes. It uses only the JDK. It does not call, modify, or replace `RecoveredClassVerifier.java`.

Two saved lifecycle-v3 trial-03 classes were measured, once each, with selection `all`. Both supplemental results are **ANNOTATION_DIFFERENT**, `annotation_equal:false`. The saved strict results remain **UNRESOLVED**. Every report carries `strict_match_proven:false`, `runtime:false`, and `whole:false`; supplemental annotation equality never grants strict MATCH.

## Files and allowed scope

- New tool: `fabric-mod/tools/deobfuscation/TypeAnnotationAudit.java`.
- New sources, tests, scripts and durable evidence: `decompiled/roundtrip-candidates/type-annotations-v4/`.
- This document: `fabric-mod/docs/deobfuscation/roundtrip/type-annotations-v4.md`.
- Dedicated generated build output: `fabric-mod/build/deobfuscation/roundtrip-agent-type-annotations-v4/`.

No Git, network, Gradle, delegated agents, target execution, client loading, original modifications, shared-tool modifications, or edits to other candidate scopes were used. Commit and push are left to the coordinator. Twenty protected existing files have before/after SHA-256 receipts, including the original JAR, strict verifier, shared tooling, old strict report, saved generated class files, and relevant foreign source/compilation provenance. The protection check is of those twenty files, not an assertion that every unrelated file in the repository was inventoried.

## Selection and comparison contract

The CLI requires an exact internal class owner and exact original JAR entry `<owner>.class`. A duplicate exact entry is rejected. It reads the existing JAR entry and existing generated class as bytes; neither is rewritten or recompiled. `--source` identifies the existing compiler-input alias source **for provenance only**. It is hashed, never compiled by a real trial. Each real report includes the original JAR SHA, both input class SHAs, exact owner/entry/selection, the final tool-source SHA, and SHAs of every running `TypeAnnotationAudit*.class` binary. Saved strict-report paths and hashes are also recorded.

Selections are case-sensitive:

| Selection | Meaning |
| --- | --- |
| `all` | Class plus every declared field, method and nested Code scope in the exact class. |
| `CLASS` | The exact class's type-annotation attributes. |
| `FIELD <name> <descriptor>` | One exact field. |
| `METHOD <name> <descriptor>` | One exact method's attributes, excluding Code's attributes. |
| `CODE <name> <descriptor>` | That exact method's nested Code attributes. |

There are no wildcards, owner aliases, method-name restoration, constant-pool-index identities, source matching, or guessed Code alignments. A missing exact selection is UNRESOLVED. `all` retains every member/Code scope, even when it has no type annotations, so an inventory change involving an unannotated synthetic method remains a conservative difference.

`annotation_equal:true` is possible only after both complete selected inventories have been parsed successfully and compared equal. An absent attribute, an explicitly empty attribute, and a missing scope are distinct. Visibility is never merged. Annotation-array order and local-range order are retained. Element-name/value pairs are compared by name; duplicate names are rejected. Annotation defaults are not expanded. Empty inventories can compare equal, and the report explicitly marks `both_selected_attribute_inventories_empty:true`. That empty result proves nothing beyond the stated inventory.

All class/field/method/Code type-annotation payloads in an input are parsed, including those outside an exact selection; a malformed unselected payload prevents a positive result. Non-type attributes are bounded by their declared lengths and skipped unless needed for this audit (`Signature`, `Exceptions`, `Code`, `BootstrapMethods`). Their names are listed in each parsed inventory. They are not verified for full class parity. No runtime annotation implementation or declaration class is loaded.

## Supported target encodings

All 22 JVMS type-annotation `target_type` values are supported. Illegal/reserved values, illegal containing contexts, truncated target information and structurally invalid target references fail closed.

| Values | Context | Parsed target information and validation |
| --- | --- | --- |
| `00`, `01` | Class, method respectively | Type-parameter ordinal bounded against the corresponding parsed generic Signature. |
| `10` | Class | Superclass sentinel 65535 or a declared-interface ordinal; rejects nonexistent interfaces and superclass targets on interfaces. |
| `11`, `12` | Class, method respectively | Type parameter and actual bound ordinal. Missing class-bound slot zero is not silently assigned to the first interface bound. |
| `13` | Field | Empty target information. |
| `14` | Method | Return target, excluding `<clinit>`. Constructor result targets are retained. |
| `15` | Method | Instance receiver; a static receiver is rejected. |
| `16` | Method | Formal-parameter ordinal bounded against descriptor parameter count, not local-slot count. |
| `17` | Method | Throws ordinal bounded against the Exceptions table. |
| `40`, `41` | Code | Every local/resource-variable range: start instruction, end instruction or code-end sentinel, local slot. Validates arithmetic, boundaries, table truncation and `max_locals`. Empty tables and zero-length ranges at valid instruction starts are retained. |
| `42` | Code | Exception-table ordinal plus that entry's canonical start, end, handler and symbolic catch type. Duplicate exception-table entries remain distinguishable by ordinal. |
| `43`–`46` | Code | Offset of instanceof/new/constructor-reference/method-reference target. Validates instruction boundaries and the applicable direct opcode family. Array allocation opcodes are supported for new targets. |
| `47`–`4b` | Code | Canonical instruction index plus the unsigned type-argument/intersection ordinal. Boundary validation; invocation-expression starts and erased casts are not reduced to invoke/checkcast opcodes. |

For `type_path`, every step is retained: array element (0), inner type (1), wildcard bound (2), type argument (3). Kind must be 0–3 and the argument byte must be zero for kinds 0–2. Path order and kind-3 argument bytes are preserved.

The parser checks type-path **encoding**, not whether the path is semantically inhabitable in an externally resolved generic type. It does not resolve external generic arities, cast-intersection ordinals, explicit-invocation type-argument counts, annotation element declaration types, retention policies, or type-flow. Those are outside the supplemental equality claim. Identical structurally encoded paths are compared as recorded, without a claim of JVM semantic validity.

## Code and constant-pool canonicalization

Code is decoded into a bounded instruction list before offsets are used. Annotation offsets, local-range endpoints, branches, switch targets and exception-table entries become instruction indices. The code-end sentinel is permitted for range ends only. An offset inside an operand or outside Code is rejected.

`ldc`/`ldc_w`, `goto`/`goto_w`, compact/ordinary/wide local instructions, and wide `iinc` normalize to the same instruction identity. Switch padding is decoded and validated, and is not part of canonical instruction identity. Lookup keys must be ordered and unique. Actual `nop` instructions are retained. Code annotations require equal complete symbolic instruction streams, equal exception tables and equal `max_locals`; a changed stream is a difference rather than an inferred offset remapping.

The synthetic javac17 fixture demonstrates two important valid layouts: `this.<@A T>m()` can target `aload_0` before the invocation, and `new <@A T>Resource()` can target `new`. A bound method-reference type argument can likewise target qualifier evaluation before `invokedynamic`. The final parser supports these layouts; it does not assume that targets `47`–`4b` must point at the final invoke/checkcast instruction.

CP identities use symbolic UTF strings, class/member names and descriptors, reference kinds, method handles, method types and recursive bootstrap contents rather than CP indices. Dynamic-constant/bootstrap cycles and invalid CP tags/indices are rejected, even when unused. The bounded generic-signature parser accepts recursive F-bounds without expanding type variables. Annotation strings reference `CONSTANT_Utf8`, as required by JVMS, rather than `CONSTANT_String`.

All `element_value` forms are recursive: `B C D F I J S Z s e c @ [`. Enum descriptor/name, class-literal descriptor (including `V`), nested annotation descriptor/pairs, array length/order and scalar element tags remain distinct. Integers/longs are exact bits; floats/doubles are compared by raw CP bits, retaining signed zeros and NaN payloads. Modified UTF-8 validates continuation bytes, overlong encodings, encoded NUL and UTF-16 surrogate code units. No floating-point conversion or NaN canonicalization is used.

## Bounds and failure policy

Configured limits are class size 16 MiB, individual attribute size 8 MiB, Code length 65,535 bytes, 250,000 parser/comparison nodes, recursion/dependency depth 64, individual expanded CP symbol 1 MiB and aggregate cached CP symbols 16 MiB. The measurement launcher additionally uses `-Xmx512m`. Readers check remaining bytes before slicing, and reject trailing payload bytes. Attribute counts, nested element lengths, malformed descriptors/signatures, duplicate relevant attributes, malformed CP references, invalid target contexts/indices/ranges and unsupported opcodes fail closed.

Only non-preview class versions 52–65 are accepted. Module classes/attributes, Record scopes, legacy jsr/ret (including wide forms), reserved opcodes and exceeded budgets are unsupported and cannot establish equality. Unknown non-type attribute contents are not verified. This is not a full classfile legality checker, dependency linker, bytecode type-flow verifier or runtime test. In particular, an annotation on a retained catch-all entry is represented structurally; Java-source catch legality is not inferred.

The CLI emits UNRESOLVED for caught parse/input failures. A process-level resource failure or an error before complete provenance can be gathered exits unsuccessfully; the runner requires successful completion and never converts that into equality. There is no separate serialized-JSON-output byte cap. Repeated large symbolic values can expand report output beyond the input/symbol-cache bounds; the heap/process bound remains the outer resource limit. No equality report is authorized after an unsuccessful process.

## Tests and recorded execution

The actual compiler was `C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javac.exe`, version **17.0.19**, with `--release 17`. The actual launcher was `C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe`, version **21.0.11**. Compilation was limited to this tool, test harness and synthetic fixture sources. Real lifecycle sources/classes were not compiled or loaded.

`tests/JavacTargets.java` generates all 22 target types, all four path kinds and both visibilities in class/field/method/Code contexts. It includes local/resource/catch annotations, nested generic types, a wildcard bound, invocation/reference type arguments and every recursive element tag. `tests/TypeAnnotationAuditTest.java` also constructs class bytes directly, so malformed inputs are tested without ever asking the JVM to define them.

The recorded suite has **174 unique cases with successful last observations**:

- Initial complete batch: 171 passed, three javac fixture checks failed on an overly narrow reference-opcode guard.
- After that guard was corrected, only those three failed checks were repeated; all three passed. They parse the fixture containing every supported target type/path/element form with the final binary.
- No already-passing case was repeated. The 171 initial successes predate the final guard relaxation. Consequently `all_cases_run_on_final_binary:false` is deliberately retained; the evidence does not claim a complete final-binary rerun.

Negative tests cover every target's illegal containing context; target/bound/formal/throws/supertype indices; absent class-bound slot zero; malformed paths; bad ranges/slots/handlers; every prefix truncation of two synthetic class files; array/nested counts; descriptor/signature grammar and nesting; CP tags, wrong scalar CP types, modified UTF-8, direct/mutual bootstrap cycles, unsupported versions/records/modules/jsr/ret, branch/switch boundaries, numeric range limits and resource/node budgets. Positive/difference tests cover CP renumbering, all scalar types, exact NaN/signed-zero bits, strings/enums/class literals/nesting/arrays, absent versus empty attributes, exact selections, visibility, recursive F-bounds and normalized bytecode widths/padding.

Durable receipts are `evidence/tests-initial.json`, `evidence/tests-fixture-recheck.json`, `evidence/tests-summary.json`, `evidence/development-commands.json`, `evidence/environment.json`, and `evidence/commands/trial-*.json`. The historical first test batch is not relabeled as a run of the final source. Final source/binary hashes are taken after the last source edits and appear in `evidence/final-inputs.json`, `evidence/build-artifacts.json`, and both selected reports.

## Two real saved-class scopes

Common original JAR: `lunar-original.jar`, SHA-256 `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.

Common generated directory: `fabric-mod/build/deobfuscation/roundtrip-agent-lifecycle-v3/03-alias-bytecode-locals/restored-classes/`.

Common existing strict report: `decompiled/roundtrip-candidates/lifecycle-v3/evidence/trials/03-alias-bytecode-locals/restored-strict.json`, SHA-256 `96116836f0c57efb89839c67649ab3d184c6c185ea9f6338cbeafcdc708cf063`. Both entries are UNRESOLVED with reason `unsupported method attribute RuntimeInvisibleTypeAnnotations`; this report was read and copied, not rerun or edited.

| Trial and exact owner | Original class SHA-256 | Generated class SHA-256 | Original / generated inventory | Result |
| --- | --- | --- | --- | --- |
| `01-lifecycle-controller`; `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/OHICCRROROHOORIOHHOIHIHHIRCOHC` | `22c2cdf8e5d4d832ad845d0ff1c8aff61fe0353c1e5f5faa4d9ecaf72bc87b49` | `fb3bf85a7a12009e2e695d5dfb014753d3d60cb3cbe8ab7fd7e3168708a91a20` | Attributes 3 / 0; annotations 7 / 0 | ANNOTATION_DIFFERENT; 15 retained differences. |
| `02-lifecycle-subscription`; `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR` | `53776902aeb665f5a2ebcef091c93a6061fa0589ac5af8ba3fc95ffb348399d6` | `50a6b7d26aab2fc57a69b18eea3b9dbc8ca03a105d817a817fc6695234551d5b` | Attributes 1 / 0; annotations 2 / 0 | ANNOTATION_DIFFERENT; one retained difference. |

Both entire selected type-annotation inventories were parsed, with no parser errors. The absent annotations are `Lorg/jetbrains/annotations/Nullable;` formal-parameter targets (`0x16`). The controller also retains twelve inventory differences from three original synthetic method names versus three saved generated `lambda$...` names, each present as a method scope and a Code scope. No aliasing or attribute suppression was applied to hide them. The real scopes do not contain Code type annotations; Code normalization is demonstrated by synthetic tests, not claimed as a real-client measurement.

The selected JSON reports preserve every canonical annotation, full selected inventories, complete differences, symbolic payloads, provenance and limitations:

- `decompiled/roundtrip-candidates/type-annotations-v4/evidence/selected-reports/01-lifecycle-controller.json`
- `decompiled/roundtrip-candidates/type-annotations-v4/evidence/selected-reports/02-lifecycle-subscription.json`

## Commands and seal

The complete development commands and their known exit results are stored in `evidence/development-commands.json`. Actual trial argument arrays/output/exit codes are in `evidence/commands/`. `reproduce.ps1` offers bounded phases `Protect`, `Tests`, `Trials`, `Collect`, and the default read-only `Verify`. It resumes from saved test/trial receipts rather than repeating completed measurements. It does not rebuild real classes. If no test receipts exist in an unsealed independent copy, its Tests phase compiles only tool/tests/synthetic fixture sources and executes the JDK-only suite.

```powershell
# Actual compiler/launcher paths are explicit in reproduce.ps1 and environment.json.
pwsh -NoProfile -File decompiled/roundtrip-candidates/type-annotations-v4/reproduce.ps1 -Phase Protect
pwsh -NoProfile -File decompiled/roundtrip-candidates/type-annotations-v4/reproduce.ps1 -Phase Tests
pwsh -NoProfile -File decompiled/roundtrip-candidates/type-annotations-v4/reproduce.ps1 -Phase Trials
pwsh -NoProfile -File decompiled/roundtrip-candidates/type-annotations-v4/reproduce.ps1 -Phase Collect

# FINAL WRITE, after all source/script/doc/evidence edits:
pwsh -NoProfile -File decompiled/roundtrip-candidates/type-annotations-v4/seal.ps1

# After sealing, verification only; no files are written:
pwsh -NoProfile -File decompiled/roundtrip-candidates/type-annotations-v4/verify-seal.ps1
```

`SHA256-INVENTORY.json` is both the final inventory and the seal. It hashes every authored source/script/document/evidence file in the allowed paths and every dedicated build artifact, excluding itself to avoid a circular hash. Its own SHA is printed by the final read-only verification and returned to the coordinator, rather than embedded back into a file. `seal.ps1` writes that inventory as its last write. The verifier checks all listed hashes, the twenty protected inputs, and unexpected new files in the candidate/build trees. No subsequent writes are authorized in this scope. Mutation phases refuse to run once sealed.
