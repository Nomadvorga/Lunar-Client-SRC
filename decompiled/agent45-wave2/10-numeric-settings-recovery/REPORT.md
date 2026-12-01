# Task 10: numeric settings recovery

**Partial success: one complete numeric owner qualifies as adapted structural recovery; one Boolean owner remains unresolved. No shared admission was changed.**

## Scope and actual result

The current manifests reconstruct **663 admitted identities**, with no duplicates. Both selected singleton owner-plus-`$` closures are absent from that union and the v11 reservation snapshot. Existing config-values v7/v8/v9 and settings candidates were inspected before compilation. Enum/list owners (including MULTI_NUMBER and grouped Boolean lists) and migration slots24/25 were excluded.

| Owner under `com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/` | Source closure | Final status |
| --- | --- | --- |
| `CCIHRCIHIIRIRCCRORROORHRRRICCC` | 1 original / 1 emitted class | **MATCH, adapted** |
| `OOCOIOIHCHOOHHROIHHRIRHIOCCOHO` | 1 original / 1 emitted class | **UNRESOLVED**, unsupported field `RuntimeInvisibleTypeAnnotations` |

The full two-class report remains **FAIL: 1 MATCH, 0 MISMATCH, 1 UNRESOLVED**, actual exit 1. A preregistered singleton copy of exactly the already-matching numeric bytes independently passes strict comparison: **selected 1, matched 1, mismatched 0, unresolved 0, errors 0, exit 0**. This singleton is a complete original closure, not a fragment. It preserves all 17,431 original-only entries. The full report preserves all 17,430. See `numeric-qualified-strict.json`, `repaired03-frames-strict.json` and `qualified-classes.json`.

## Source and original-bytecode repairs

Saved `javap -v -p -c -s` witnesses cover both originals and their genuine parent. The numeric class Signature restores `T extends Number & Comparable<T>` (original witness line 1383). Source fixes restore lost generic casts, qualify a utility shadowed by an inherited nested type, and restore the witnessed branch-local conversion assignments. At conversion offsets **115–119**, the original explicitly casts the Number local through `CHECKCAST Number` before `ARETURN`; the final source preserves that redundant operation rather than deleting it.

The original setter `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Number)V` clamps at offsets **0–55**, conditionally rounds Float at **56–101**, rounds Double at **102–147**, and calls the inherited Object setter. String loading `RROROORHOCIHOHRICIOICCHICCRORH(String)V` at **3–12** parses a Double, converts to the stored numeric kind and calls this setter. `provide()Lcom/google/gson/JsonElement;` retains min/max, forceMin/forceMax, value_type and roundTo. These are static bytecode facts, not runtime tests. Full strict equality includes all remaining class facts supported by the oracle.

Java source cannot directly express the obfuscated synthetic bridge arrangement. The compiler source view names the numeric implementation as the inherited generic setter and the Boolean implementation as covariant `get()`. A bounded candidate-only identity pass restores their original names, the witnessed lambda name, and exactly two compiler bridge access masks **0x1041 -> 0x1001**. Every rule is explicit, hash pinned, collision checked and canonical-inverse checked. The adapter receives no original bytecode or frames. No method body is grafted or invented. These adaptations prohibit an ordinary/raw-javac recovery claim.

## Genuine inputs and required compiler views

`complete-inputs.json` and `compiler-inputs.json` enumerate the exact direct source/classpath/tool/mapping inputs, hashes and supplier identities. The compiler declaration slice contains **548 unchanged genuine original-JAR entries plus the unchanged local Lombok Generated annotation**; both selected implementations are excluded. The raw JAR is pinned to `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.

Compilation additionally requires an explicitly audited namespace view renaming the unrelated listener interface so its same-name annotation package is accessible. Two public synthetic parent bridges are made compiler-visible only. That visibility alone failed: javac did not recognize inherited generic interface implementation after obfuscation. A second reversible compiler-only method-name view maps the parent's two real implementations to the interface method names. Original parent bridges at offsets **5** and **6** witness the exact dispatch tuples (`commands/witness-parent-javap/stdout.log`, lines 3258–3280). It adds no methods, code, fields, signatures or type relationships. Selected target methods do not call those renamed parent tuples. Compiler views are qualified dependencies, not recovered original artifacts. All successful outputs are restored to original namespaces before qualification.

The final target compiler is installed **Eclipse Adoptium javac 17.0.19**, with `--release 17 -g:none -proc:none -implicit:none -encoding UTF-8`, an empty sourcepath and the exact two-entry classpath in `repaired03-spec.json`. All sources for both closures are explicit. JDK21 tool binaries/platform modules and local ASM inputs are pinned. The unchanged historical strict oracle source SHA is `cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`. The initial preparation assertion caught a different current shared oracle SHA; inspection found only a JSON Unicode-escaping optimization. The failed prepare attempt is retained; the existing sealed oracle copy is used unchanged. `current-vs-frozen-oracle.patch` records that distinction. No comparison rule was changed.

## Measurements and retained failures

| Target compiler input | Compiler exit | Emitted | Selected strict result |
| --- | ---: | ---: | --- |
| raw CFR, JDK21 | 1 | 0 | Not run; no emitted classes |
| repaired01, namespace view only, JDK21 | 1 | 0 | Not run; inherited generic implementation blocker |
| repaired02, complete compiler API view, JDK21 | 0 | 2 | Raw and restored: 0 MATCH / 1 MISMATCH / 1 UNRESOLVED |
| repaired03, witnessed redundant cast, JDK17 | 0 | 2 | Raw/restored failures retained; restored numeric differs only in 7 StackMap facts |
| repaired03, existing candidate-only frame pass | No new compiler | 2 | 1 MATCH / 0 MISMATCH / 1 UNRESOLVED |
| identical numeric singleton | No compiler or transform | 1 | **1 MATCH / 0 MISMATCH / 0 UNRESOLVED** |

JDK17 avoids JDK21's extra synthetic-bridge MethodParameters emission without stripping generated metadata. The existing unchanged `PruneDeadFrameLocals` applies uniform compact candidate-derived liveness pruning. Numeric audit: **18 changed frames, 30 pruned slots**. The independent read-only framing audit confirms byte-identical constant pools and all non-frame bytes, with six in-memory controls. It emits no class bytes and does not consult originals. Frames are neither copied from originals nor recomputed with COMPUTE_FRAMES/MAXS.

`commands-index.json` records **27 native child commands**, exact argv, stdout/stderr hashes and numeric exits. Wrapper entry points actually run were `run.py prepare` (assertion failure), `run.py resume-prepare`, `run.py compile raw`, `repair.py view`, `repair.py sources`, `run.py compile repaired01`, `repair.py inherited-api`, `run.py compile repaired02`, `repair.py restore repaired02`, `repair.py hypothesis03`, `run.py compile repaired03`, `repair.py restore repaired03`, `repair.py frames repaired03`, `qualify.py` and `seal.py`. Initial read-only inline inspection syntax/schema failures and the incorrect raw-source lookup are separately disclosed. No completed compiler, transform or oracle job was replayed to recover a missing result.

## Evidence integrity and limitations

All **94** directly observed input paths retain their recorded hashes. Earlier orientation reads preceded first scripted hashes; no retrospective timing claim is made. Earlier Python runner development byte versions were not all snapshotted. Exact native argv, compiler source byte versions, mappings, dependency/view bytes, helper sources, emitted class bytes and full strict reports are durable. `build-preservation.json` accounts for every **67** owned build file in `archives/complete-owned-build.zip`; every archive member was read back. `source-unit-stage-bindings.json` joins the entire original and successful emission closures through every byte stage. `result.json` contains the exact changed-file list; `inventory.json` seals all owned durable files except itself.

All writes are confined to `decompiled/agent45-wave2/10-numeric-settings-recovery/` and `fabric-mod/build/agent45-wave2/10-numeric-settings-recovery/`. No shared source, ledger, sealed candidate or other worker directory was changed. No Git operation, network, nested agent, target class/client/native execution or service launch occurred. Only compiler, bytecode-disassembler and offline parser/verifier tools executed. All calls were blocking; no background writer remains.

**Next action:** coordinator independently review the complete numeric singleton and the new bounded identity adapter before admission. Keep the Boolean owner unqualified until a separately reviewed strict oracle supports its type-annotation structures; do not remove metadata or weaken comparison. The proof establishes adapted structural equality under `resolved-class-structure-v1`, not author source-text identity, JVM type-flow verification, runtime behavior, standalone dependency closure or whole-client readiness. Whole-client readiness remains **UNKNOWN**.
