# Coordinates v6: original forwarder shape blocks an unjustified trial

Completed November 29, 2026. **0 new ordinary identities; 0 new adapted identities;
0 newly proven whole source units; 0 newly proven individual classes.** No target
compilation or strict-verifier invocation was performed. The six remaining
Coordinates identities have unresolved dispositions, not six new selected
oracle results. The previous three v4 direction and three v5 biome matches were
excluded and their pipelines were not replayed.

Durable result and evidence:
`decompiled/roundtrip-candidates/coordinates-v6/RESULT.md` and its adjacent
`evidence/` directory. There is no registered manifest because no candidate
compilation qualified for a trial. All three target slots and the additional
final passing complete-subset slot remain unused.

## Why the prior bridge hypothesis was not retried

The sealed v5 complete generic source failed with **40 diagnostics and zero
emitted classes**. Its genuine failed source, source diff, compiler argument
files, command/exit receipts and unabridged diagnostics are preserved at the
sealed v5 paths and hash-bound by
`evidence/historical-carry-no-replay.json`. That failed measurement is carried
as historical evidence, not recompiled or converted into a new result.

The new bounded `audit.ps1` reads actual original class bytes without class
loading or execution. `evidence/original-byte-audit.json` binds those bytes to
the original JAR and records the generic renderer's exact method flags,
descriptors, generic signatures, attribute offsets/hashes and forwarder target:

| Original declaration | Access / representation |
| --- | --- |
| Real superclass `RHOIROOICIIRHHIHICCHOCCHIOHROO(Z)Ljava/lang/Object;` | `0401`, public abstract, Signature `(Z)TT;` |
| Renderer class | Specializes that superclass to `java.lang.String` |
| Renderer `ORHCIRRHIIIOHOCOOIOIRORIOCCICR(Z)Ljava/lang/String;` | `0001`, public nonsynthetic, returns null |
| Renderer `RHOIROOICIIRHHIHICCHOCCHIOHROO(Z)Ljava/lang/Object;` | **`1001`**, public synthetic, **ACC_BRIDGE absent**; forwards to the differently named String method |

The absent bridge bit is an additional explicit constraint beyond the v5
different-name correction. Removing the Object forwarder cannot by itself make
the String method implement the abstract declaration. Renaming the String
source declaration leaves both its nonsynthetic name restoration and generated
bridge access flags unexplained. The unchanged name tool only maps already
synthetic methods with an exact access mask; the namespace tool changes neither
method names nor generated access flags. A raw/Object superclass declaration
would change the original String generic Signature. No permitted inverse for a
faithful complete source closure was established, so these ideas did not become
compiler trials. This conclusion is limited to the investigated representations
and current tool invariants; it is not a universal claim about all compilers.

The saved v5 package-prefix collisions and lexical owner shadowing are genuine
lookup problems. Fixing those alone would not supply the missing generic method
representation. No old namespace view or compiler pipeline was regenerated just
to rediscover those failures. No incomplete enclosing source, helper extraction,
stub or original bytecode/frame graft was used to manufacture a class gain.

The offline audit includes five negative controls, all rejected as expected:
bad magic, truncation, two wrong forwarder access tuples (`1041` and `0001`) and
a same-name target tuple. These controls are synthetic in-memory bytes/tuples,
not compilations, client matches or a replacement strict oracle. It records
original instruction bytes only as evidence and writes no candidate class.

## Entire source units versus individual classes

All suffixes below share this internal prefix:

```text
com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR/
```

| Complete source unit | Preserved unresolved scope |
| --- | --- |
| Generic child | `OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class`, `$1.class`, `$2.class`, and `$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class`: no new complete representation or individual-class proof |
| Coordinates owner | `CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.class` and its `$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class`: known enclosing-owner metadata blocker; no individual member promotion |

The generic renderer and Coordinates owner retain the historical strict
`RuntimeInvisibleTypeAnnotations` UNRESOLVED limitation. The new byte audit
locates those attributes in the owner method
`RCIHRICOHHRRCHICIICHOHCCIROROH(F)Ljava/lang/String;` and both renderer return
methods. The exact old parser-report hash is checked without replaying that
parser. Attribute bodies were not stripped, reinterpreted as strict support or
used to authorize a metadata-only compile retry. Other scope dispositions are
explicitly separated from these two historical parser outcomes.

`evidence/dispositions-and-dedup.json` records all six exact remaining internal
names and original class hashes, both complete source-unit memberships, the six
excluded accepted names, and empty new ordinary/adapted entry arrays. It checks
the **192 ordinary / 41 adapted / 233 union** fifth-cycle baseline, including the
manual ordinary index, with zero ordinary/adapted overlap. Each remaining entry
is absent from both accepted sets. No dependency is counted as source recovery.

## Commands, preservation and limits

Exactly three new PowerShell audit-script invocations (`Prepare`, `Analyze`,
`Seal`) exit 0, with command/argument/script/runtime/input/exit receipts under
`evidence/commands/`. The two preceding environment probes are disclosed in
`evidence/environment-probes.json`; the Python Store-alias probe exited 1 before
any Python execution and no installation was attempted. There are **zero** new
JDK/tool/target compilations, final-subset compilations, javap invocations, oracle
runs or namespace/name/frame/capture passes. No JDK or dependency classpath is
claimed as an input to an invocation that never occurred.

`evidence/invocations.json` inventories the actual command chain and explicitly
empty source changes, compiler inputs, output classes, generated nested/anonymous
outputs, strict reports and class archives. There are no new failed compiler
scopes to omit; the complete v5 generic failure remains linked. No synthetic
coordinator report, source closure or class archive was fabricated.

`protected-hashes.json` records **854 equal before/after protected hashes**, and
the terminal self-excluding `inventory.json` includes all durable owned files
plus this matching new document. The optional manifest is explicitly absent.
Every inventory member was read back and hash-verified at sealing. All writes
are confined to the new Coordinates v6 subtree and this new Fabric document;
there are no background writes after handoff.

Original JAR SHA-256:
`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.
Unchanged `RecoveredClassVerifier.java` SHA-256:
`cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`.

No Git operation, delegation, download, fabricated dependency, target loading,
code/frame graft, metadata stripping, shared-tool change or foreign-scope edit
occurred. Future work needs a genuinely new original-backed compiler/source
representation within the permitted invariants and supported strict metadata
handling for complete owner/renderer proofs. Runtime equivalence, original
source-text identity, full-JVM verification and complete Coordinates/client
recovery remain unproven.
