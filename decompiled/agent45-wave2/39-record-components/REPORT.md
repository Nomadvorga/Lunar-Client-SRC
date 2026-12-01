# Task 39: exact record-component coverage and opaque-attribute prototype

Status: **completed bounded synthetic verification; isolated prototype passes**. Work is confined to `decompiled/agent45-wave2/39-record-components/` and `fabric-mod/build/agent45-wave2/39-record-components/`. No shared source, generated index, sealed candidate, admission or strict oracle was edited. No network, nested agent, Gradle, target loading or target execution was used.

## Actual coverage already present

`fabric-mod/tools/deobfuscation/RecordStructureAudit.java` is not missing a record-component decoder. Its `attributes()` branch already reads an ordered component list, exact names/descriptors, `Signature`, visible/invisible declaration annotations, and visible/invisible type annotations. Annotation values are recursively decoded. Component type-annotation targets must be `0x13`; all four encoded type-path kinds are structurally checked. `componentIdentities()` separately correlates exact fields/accessors and the component-derived constructor descriptor. Missing `Record` metadata remains `null`; a zero-component `Record` remains an empty list. Bootstrap labels never reconstruct absent components.

The unchanged tool's SHA-256 is `51811db1ee7f3c5a8f149c692bf0f648b7a1a68617f1e12e775f5283d2377e93`.

The following are **persisted evidence findings**, not fresh original-class parses in this task:

* The saved cycle-4 audit has four selected originals with superclass `java/lang/Record` and no `Record` attribute: the two event owners, WebOSR `FileSystem$Payload`, and WebOSR `FunctionBus$MethodInstancePair`. Their component lists are absent, not empty or reconstructed.
* Both saved event generations are `MISSING`, leaving comparison status `UNPROVEN_INPUT`.
* The saved WebOSR generations contain 4 and 11 components respectively, while their originals contain no component metadata; both comparisons remain `MISMATCH`. Payload's generated components have no attributes. MethodInstancePair has two component `Signature` attributes and no component annotation attributes. These generation facts do not supply original annotations.
* The complete persisted member inventory reports 17,432/17,432 parsed classes, zero failed classes, and **no `class.Record` opaque-attribute count**. Inspection of `MemberAnnotationIndex.java` lines 23–30 and 404–439 shows that `Record` is a recognized attribute name and every class-level occurrence is counted, even though its payload is not decoded. Therefore that saved inventory implies **zero class-level Record attributes for its exact original-JAR hash** `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`. This is a new explicit inference from existing evidence, not a fresh whole-JAR parser run or proof of full annotation validation. A class without a `Record` attribute has no record-component attribute tables to decode.
* All four CSV artifact sizes and SHA-256 hashes match the persisted inventory report. An independent count of `member-coverage.csv` has exactly 17,432 rows, all `parsed`. See `evidence/attempt-02/existing-coverage.json` and `measurements.json`.

The global member index itself still excludes record-component payload decoding; its absence count must not be described as positive decoder testing. `TypeAnnotationAudit.java` currently rejects a class-level `Record` attribute at its scope gate. Task 38 owns that separate tool; this task did not alter it. Parameter alignment is outside this task.

## Concrete gap reproduced and closed locally

The shared record auditor applies a blanket `unique.add(attributeName)` check to every attribute table. A component with two opaque `Vendor39` attributes is therefore reported `INVALID`, before component facts can be exported. Its failure report retains the complete raw class, but it cannot expose the two opaque component entries separately.

The isolated copy at `src/RecordStructureAudit.java` changes only this component multiplicity policy: its five standard component attributes remain singleton-checked, known disallowed component attributes remain rejected, and unknown component attributes may repeat. Other attribute-table policies and all strict-oracle code are untouched. This is an opaque preservation policy, not an assertion about an unknown vendor's semantics or JVM verification.

The local fork's SHA-256 is `e087e51d35675463e3f50f3cca71262681e8f8a822fec76dee9a4b57032c3a42`.

Fresh evidence establishes all of the following:

1. Baseline parsing rejects the repeated-name synthetic input with `duplicate attribute component/Vendor39`. `baseline-duplicate-audit.json` reports `INVALID` and preserves the full class hex/hash.
2. The local fork preserves both payloads in order: `0001ff` and the empty payload, including raw hex, SHA-256 and `cp_sensitive:true`; status remains **`UNSUPPORTED`**. A third occurrence repeating the first payload is also retained without deduplication.
3. `patched/duplicate-unknown-ordered-raw.json` also records component/attribute indices, offsets and exact lengths. This explicitly retains source attribute order separately from the auditor's name-sorted canonical comparison facts.
4. Identical unknown-bearing inputs remain **`UNPROVEN_INPUT`**, never supplemental equality. Unknown semantic equivalence remains unproved.
5. Independent static JDK `javap -v -p` displays both same-name unknown attributes and their payloads. It does not define or execute the synthetic class. See `duplicate-unknown-javap.stdout.log`.

No production promotion was made. The shared tool still has the reproduced blanket-uniqueness restriction.

## Fresh bounded tests

JDK: Temurin **21.0.11+10-LTS**. Compiler output: `javac 21.0.11`. All test/tool compilation used `--release 17 -proc:none -implicit:none`; fixtures also used `-g:none`. Parser/test JVMs used `-Xmx256m`. Fixtures were compiled and read as bytes only, never defined, reflected on, initialized or executed.

| Check | Unchanged tool | Local prototype |
| --- | --- | --- |
| Extended record-component probe | 14 passed, 0 failed; records baseline duplicate-opaque rejection | 14 passed, 0 failed; requires preservation |
| Existing cycle-4 self-test, rerun on freshly compiled fixtures | 18 passed, 0 failed | 18 passed, 0 failed |
| All proper prefixes of `ValuesRecord39.class` | 1,703 rejected | 1,703 rejected |
| All proper prefixes of `PathsRecord39.class` | 3,086 rejected | 3,086 rejected |
| Every target byte other than component `0x13` | 255 rejected | 255 rejected |
| Known-disallowed component attribute names in the auditor's set | 25 rejected | 25 rejected |

The prototype probe records **304 named malformed cases**, in addition to the **4,789 proper-prefix cases**. The baseline rejection list also includes the duplicate opaque input being characterized; that item is not mislabeled as proof of malformed vendor semantics. These are bounded synthetic cases, not exhaustive JVMS verification.

Exact fresh annotation/structure coverage:

* All **13 `element_value` tags**: `B C D F I J S Z s e c @ [`. Assertions check exact integer/long/float/double constant-pool bit patterns, negative float zero, a NUL/euro/supplementary-Unicode string, enum symbolic identity, array class descriptor, `void.class`, nested annotations, primitive and nested-annotation arrays, and an empty array. Element and array order are checked.
* Runtime-visible and runtime-invisible declaration annotations are independently checked. SOURCE-retained annotations are absent. Repeatable annotations remain their exact container plus ordered nested values; no flattening or default expansion occurs. Component-only annotations do not appear on the fixture fields.
* Exact generic component Signatures include a parameterized list, wildcard bound, parameterized non-static inner class and type variable. Type-annotation paths cover array element `0`, nested type `1`, wildcard bound `2`, and type argument `3`; both visible and invisible type attributes are checked with exact `0x13` targets.
* Ordered component/member identities, zero-vs-absent metadata, annotation-pair order sensitivity, unknown/empty/repeated opaque attributes and equality refusal are checked explicitly.
* Malformed inputs cover all five singleton component attributes duplicated, illegal names and duplicate component names, method descriptor in a component, zero/wrong CP references, invalid element tag, duplicate annotation element, nested-array truncation, primitive/empty-argument Signature syntax, all noncomponent targets, invalid path kind/argument, truncated path, the auditor's known-disallowed component attributes, oversized Record length, trailing data, excessive annotation depth, truncated opaque input and opaque payload extending beyond its Record envelope.

`fixture-facts.json` and the two `probe.json` reports preserve full decoded facts. `synthetic-javap.stdout.log` independently displays the compiled standard fixture metadata. The existing 18-case self-test also covers normal/zero/nested-generic fixtures, absent Record metadata, independent component rename mismatches, unused-CP extension stability, instruction truncation and unsafe entry paths.

## Commands and one retained failed attempt

From repository root, commands actually run:

```powershell
& './decompiled/agent45-wave2/39-record-components/reproduce.ps1' -Attempt 'attempt-01'
& './decompiled/agent45-wave2/39-record-components/reproduce.ps1' -Attempt 'attempt-02'
& './decompiled/agent45-wave2/39-record-components/supplement.ps1' -Attempt 'attempt-02'
& './decompiled/agent45-wave2/39-record-components/finalize.ps1' -Attempt 'attempt-02'
```

Attempt 01 is retained, not overwritten. It completed compilation, baseline 14/14, baseline self-test 18/18, and prototype compilation. Its prototype probe had 13 passed / 1 failed because the test changed an opaque payload length to 4, which consumed later component bytes and was rejected with `invalid CP index 0`, while the assertion expected `truncated`. This was a test-diagnostic mismatch; no malformed input was accepted. The corrected mutation declares a payload one byte beyond the remaining Record envelope. Attempt 02 uses this corrected harness and expands prefix, target-byte and disallowed-attribute coverage; all commands pass.

The attempt directories contain exact compiler/Java/javap executable hashes, argument arrays, stdout, stderr, exit status, fixture hashes and emitted-class inventories. `reproduce.ps1` refuses existing attempt directories. For a new reproduction choose a new `attempt-NN`; it never invokes an original-JAR regeneration or another scope's script.

Preparation also checked the JDK binaries, copied the shared auditor and the existing 19-line synthetic fixture into this task tree, and hash-compared the initial auditor copy. A `python --version` probe failed because Python is unavailable; Python was not installed or used. One read-only PowerShell summary expression had a pipeline syntax error and was corrected; it made no writes. Coverage/hash aggregation used local PowerShell only. `FILES.json` is the exact created-file inventory, including the failed attempt and task-owned build outputs.

## Boundaries and next action

New proof was obtained for synthetic annotation values/structure, rejection boundaries, unknown-attribute retention and the local multiplicity fix. The original-JAR zero-Record finding is a documented inference from hash-checked persisted evidence. No original/client source or class was recovered, regenerated, admitted or executed; no new strict equivalence or runtime claim is made. The separate WebOSR input is outside the 17,432 main-JAR count.

The auditor remains a supplemental parser, not a full JVM verifier. Generic erasure/type-variable resolution, annotation type-path semantic applicability, annotation-type resolution/default expansion, preview-version semantics, and general bytecode verification remain outside the proof. For example, the enum-value branch checks field-descriptor syntax but does not independently require an object descriptor; this task's malformed corpus is not a claim that every annotation constraint is enforced. Source/debug/StackMapTable comparison is still excluded by the unchanged supplemental policy. Unknown attributes remain CP-sensitive and block equivalence; the canonical facts' sorted attribute order is not a vendor-semantic interpretation.

Before considering integration, review the narrow component-multiplicity rule, port the isolated regression checks to the maintained tool's test suite, and retain `UNSUPPORTED`/`UNPROVEN_INPUT` for opaque inputs. Independently harden any additional annotation constraints that become a required oracle. Do not infer missing original record annotations from the two generated WebOSR records or bootstrap labels. Task 38's Record/type-use scope and Task 40's parameter alignment require their own evidence.
