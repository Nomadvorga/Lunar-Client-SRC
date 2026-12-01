# Independent coordinates/time proposal audit

**Recommendation: exactly 2 adapted identities, 0 ordinary identities, 0 admissions.**
Both are complete singleton source-owner closures. Fresh isolated compilation and
the existing candidate-only adapters reproduce every retained successful class
hash. Each final class MATCHes independently under both unchanged verifier
versions. No disqualifying issue was found in these two qualified proposals.
This recommendation does not cover the coordinates formatter, the Coordinates
module, the native TIME_CHANGER module/mode, suppliers, or any other proposal.

The audited proposals are precisely:

1. `02-coordinates-recovery/result.json.accepted_proposal[0]`:
   `com/moonsworth/lunar/client/util/COCOIIIHIRCIHIRRROHHRIRIHHOOCR`.
2. `08-time-changer-recovery/result.json.selectedOwner`:
   `com/moonsworth/lunar/client/COCIOCRRHIIRIROIHICIROOIIHCHIR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/HHRORCOIORCORROCIRORIIOROOCOHC`.

## Admission and sealed-input checks

Read the wave README, shared deobfuscation entry point and both workers' retained
evidence. Independently traversed admissions-018 through every v10 predecessor,
the v9 cumulative checkpoints and the frozen v8 class index. Reconstructed
**336 ordinary + 332 adapted = 668 unique identities**, with no duplicate and no
ordinary/adapted overlap. All 668 recorded original member hashes were checked
against `lunar-original.jar`; neither proposed identity is in this set.

Every predecessor, baseline and contribution checksum actually present in those
ledgers was verified. The v9 contribution references have no historical checksum
fields; their current manifests are audit-pinned, not retrospectively
authenticated. The checkpoint's own predecessor and baseline checksums still
verify. This is an explicit provenance limit, not a claim to reaudit the proof of
all prior admissions. Details and all reconstructed entries are in
`evidence/admissions.json`.

Original-JAR enumeration confirms exactly one class and no `$` descendants for
each selected owner. Every successful emitted stage contains exactly that
singleton and no supplier emissions. Original closure, candidate closure and
admitted-set disjointness were checked independently of the worker summaries.

The original archive has SHA-256
`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.
Both worker inventories are complete and hash-correct: **131 files / 6,072,307
bytes** for task02 and **144 files / 7,371,192 bytes** for task08, each excluding
its inventory itself. Their inventory files are additionally pinned by this
audit. No earlier worker/sealed tree was written.

## Source, compiler and genuine dependency lineage

Both target compilers are the retained **Adoptium javac 17.0.19**, with
`--release 17 -proc:none -implicit:none -g:none -encoding UTF-8` and an explicit
empty sourcepath. The time compile also retains `-verbose`. Compiler executables,
platform modules, ct.sym and release files were pinned before reproduction.
**102 historical input observations** from the successful coordinates receipt
and time final recheck still match their recorded hashes. JDK 21.0.11+10 is used
only for offline tool compilation, disassembly and analysis execution.

Coordinates navigation input is the retained **readable** source, not an assumed
raw-tree input. Its 2,927 bytes hash to
`e3de6344e27e77aaa0ec87b406f5556f1fce3433045b1666d0330002b5e8631c`.
The accepted 2,945-byte source hashes to
`d0d6ffe1ed93771ce00ac155a78fde82be8e03f5e764bdd869266a3a4867ef91`.
Independently applying the two recorded replacements reproduces this entire
compiler source exactly: split the float and double modulo assignments from the
following `if` expressions. Fresh original/compiled javap witnesses and the raw
strict reports bind these to original store/load instructions rather than
CFR's `dup`/`dup2` sequence. All 17 methods remain present.

Coordinates' only target-classpath JAR is genuine local Lombok 1.18.30, SHA-256
`14151b47582d570b4de16a147ece3bdbd19ace4aee5bde3a5578c87db9ecb998`.
No Lunar implementation is on this target classpath. Processing is disabled;
`lombok.Generated` supplies a declaration, not a source-generation step.

Time's 5,757-byte source is byte-for-byte the original raw CFR navigation source:
`80d9a7fa4366f7efd3f1c4902ac53c57f68b8dff18db780b789ad29b86b0c8f7`.
There are zero source repairs. Its explicit dependency slices contain 90,
then 143, then **143 + 1 = 144 distinct genuine original class files**. All
members of all three slices were independently compared byte-for-byte with their
exact original JAR entries; selected implementations/descendants are excluded.
The upstream lifecycle-settings dependency archive and its member receipt also
verify against the original JAR. The added final supplier is the genuine overload
base declaration recorded in `dependency-expansion-03.json`.

Time's selection algorithm is retained in the worker driver: original class
constants, declaration descriptors and source imports; one hop of declaration/
signature types, then bounded superclass/interface expansion. Exact classpath
membership and original member hashes, rather than a runtime dependency-closure
claim, are authoritative. These archives contain unchanged original bytecode
used as declaration suppliers. **Zero supplier identities are recommended.**

Neither successful target compile uses a custom compiler worker, a lookup-only
hidden-class filter, namespace/source renaming, or a compiler-view byte rewrite.
Time's explicit original-member slice excludes its selected owner. No dependency
stub was invented. ASM 9.8 appears only on the adapter tool classpath; the three
coordinates worker ASM hashes equal the corresponding audit tool inputs even
though their repository locations differ. See `evidence/lineage.json` and
`evidence/compile-reproduction.json`.

## Reproduced outcomes, including retained failures

All successful class hashes below reproduce the proposals exactly. Both verifier
versions produce identical selected result objects and differing-fact arrays;
JSON object key order is irrelevant. Full raw reports, including their
original-only lists, are retained without filtering.

| Complete singleton stage | Target compile | Strict under each verifier |
| --- | --- | --- |
| Coordinates navigation source | exit 0, one class | MISMATCH, 11 facts |
| Coordinates repaired source | exit 0, one class | MISMATCH, 7 StackMapTable facts |
| Coordinates candidate frame pruning | no new target compile | MATCH, 1/1 selected |
| Time trial01, 90 suppliers | exit 1, 20 errors, no classes | not run |
| Time trial02, 143 suppliers | exit 1, 1 error, no classes | not run |
| Time trial03, 144 suppliers | exit 0, one class | MISMATCH, 40 retained facts (oracle cap) |
| Time synthetic name restored | no new target compile | MISMATCH, 2 StackMapTable facts |
| Time candidate frame pruning | no new target compile | MATCH, 1/1 selected |

The 40-fact raw time report reaches the existing reporting cap; this is not a
claim that there are exactly 40 total discrepancies. No comparison was run on an
empty failed-compile output. There are **12 fresh strict comparisons**: 4 MATCH
and 8 MISMATCH, with 0 UNRESOLVED, 0 missing originals and 0 report errors. Each
final comparison has 1 selected, 1 MATCH and 17,431 retained original-only names.

| Owner/stage | Bytes | SHA-256 |
| --- | ---: | --- |
| Coordinates original | 2,317 | `25b656cf79f0826efc676811fe94e671344f0144b55349d330a910999629e832` |
| Coordinates navigation javac | 1,968 | `51aa147d19956d7a925c6628c675b41792c254b5976a0d2119e2ad79fd7476b3` |
| Coordinates repaired javac | 1,968 | `64d0645ff073f5028f716c39fcfac593758e8a95e129851bb87c8c78e16e10f0` |
| Coordinates final adapted | 2,035 | `2aba89c2efc5e6e792f7f691aefd8f4d1ea57edee0a4fb6765ca594fe4a42e66` |
| Time original | 6,622 | `aafeca65cc7871736113fcd0900959c4f1a271351218808bc13b30369979bf78` |
| Time raw javac | 6,398 | `180a5d4e3c7e62fc03ed83bc6034a5c5ded6c942306ed0faab4353a0a3a5a7f8` |
| Time name-restored | 6,416 | `3e9735ffb71719d6514a0c457fdbdf1cee4bdc3b555e7038c44cc5fe2675cdeb` |
| Time final adapted | 6,424 | `611d60a7ac2ebc708842f4c8cda958a86568717f3cb025ad1c3512aceb767d57` |

## Adapter and nonframe preservation review

The existing unchanged `RestoreSyntheticMethodNames.java` receives only the raw
candidate and the exact pinned mapping. Independently checked the unique original
and javac private synthetic `(FFI)Z` declarations, access `0x1002`, and the single
constructor LambdaMetafactory bootstrap/typed implementation handle. The rule is
`lambda$new$0` to `RHRIIIOICIOOICOHOIHHIIRORHORIR`; no owner, descriptor or flags
are renamed. The tool validates complete emission pins and destination collisions,
then checks a bijective inverse after candidate serialization. ASM may reserialize
the constant pool; byte preservation across this name step is not claimed. The
unchanged strict oracle leaves only the two known frame facts after naming.
Original bodies and frames are never an adapter input.

The unchanged `PruneDeadFrameLocals.java` source hash is
`432f66bdacc0020f0f712e40c72fcb3b8399a9119f7d2e5d7127a6ecccca70b6`.
Reviewed its raw class framing and uniform compact encoding, instruction-local
use/def sets, normal/branch/switch successors, conservative exceptional edges
using pre-store locals, backward fixed-point equations and independent fixed-point
check. Wide values are kept together; NEW and UNINITIALIZED_THIS tokens are
pinned as liveness uses. It checks required frame metadata and ASM BasicVerifier
stack/local categories without loading target classes or resolving a hierarchy.
Dead locals become TOP and trailing TOP entries are trimmed. Existing candidate
stack values/PCs remain; only StackMap payloads and enclosing lengths are patched.
The transformer validates complete input hashes, non-StackMap byte equality,
output reparse and idempotence. It has no original-input option and uses neither
COMPUTE_FRAMES nor COMPUTE_MAXS.

Coordinates pruning reproduces **13 changed frames / 41 removed local slots**.
Time reproduces **3 frames / 6 slots**, in getHeight PCs17/19 and callback PC23.
These are removal counts, not newly recovered identities or runtime results.

Independently compiled and executed the existing unchanged
`apollo-common-v9/AuditFrameBytes.java` on coordinates repaired-raw → final and
time named → final. Both PASS. Constant-pool bytes, raw method instruction bytes,
maxima, handlers, all other attributes and the remaining nonframe class bytes
are identical across each pruning step. Coordinates has 17 methods, with 7 frame
byte changes and 10 completely unchanged method records. Time has 9 methods,
with 2 frame byte changes and 7 completely unchanged method records. This audit
parses raw bytes separately from the adapter and grants no oracle acceptance.

## Unchanged oracles and qualifications

Current source SHA-256:
`89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87`.
Historical source SHA-256:
`cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`.
Both exact files were copied unchanged into owned tool-source paths and compiled
independently. The retained full source diff adds a HEX constant and substitutes
equivalent four-nibble JSON Unicode escaping for String.format. No comparison,
attribute policy, parser, frame handling or acceptance condition differs.

The existing `resolved-class-structure-v1` policy still compares frame facts and
fails closed on unsupported/malformed structures. Its existing debug/CP-numbering/
member-order/encoding exclusions were not extended. MATCH proves selected class
structure under that policy. It does not prove original source text, original
class byte identity, full JVM type-flow/reference assignability, target/native
execution, rendering, time-setting behavior, module activation, resource parity,
standalone buildability or whole-client readiness. The liveness tool explicitly
does not establish full JVM constructor/reference semantics. Both recommendations
therefore remain **adapted**, never ordinary untouched-javac recoveries.

## Preservation, receipts and seal

All **363 before-reproduction protected input pins** match their final endpoint
hashes. Initial read-only exploration preceded these pins; no retrospective
before-first-read timing is claimed. The independent review's three preparatory
driver issues and exploratory command errors are disclosed in
`evidence/driver-recovery.json`. They changed neither verifier and did not erase
or replay any completed native measurement. In particular, a JSON object-key-order
assertion was corrected to object comparison, retaining all keys, values, arrays
and raw files. All existing raw MISMATCH facts reproduce exactly.

There are **36 receipted native invocations**: 35 JDK/static-tool invocations and
one source-only git diff. These include five target compilations, three tool
compilations, twelve strict comparisons, five adapter operations, two independent
byte audits, six javap inspections and two version queries. Exact executable,
argv, cwd, timestamps, exits, protected hashes, driver revisions, stdout and stderr
are under `evidence/commands/`. Analysis-only exploration is not assigned invented
native timing receipts. See `evidence/final-validation.json` for actual checks.

`result.json` contains the two exact recommended identities and final artifact
pins. `inventory.json` lists actual hashes, sizes and counts of the audit-owned
payload; its two declared seal-metadata exclusions are itself and `SEAL.json`.
`SEAL.json` binds the inventory hash. Final readback checks the complete two-root
file set, every listed hash and both metadata files. All output is exclusive to
`decompiled/agent45-wave2/47-coordinates-time-audit/` and the corresponding build
directory. No shared docs/source/admission/reservation, earlier own/worker/sealed
tree, or other task was changed. No network, installs, commits, private-file
access, nested agents, target/client execution or native-library execution was
used. The admitted baseline is unchanged by this audit; coordinator action, if
any, is separate.
