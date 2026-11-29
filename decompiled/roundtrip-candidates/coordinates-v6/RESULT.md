# Coordinates v6 result

Completed November 29, 2026. **0 new ordinary identities, 0 new adapted identities,
0 newly proven complete source units, and 0 newly proven individual classes.**
The six remaining identities retain unresolved dispositions. There is no new
selected strict-verifier measurement, compiler failure, or passing subset to
report. The frozen baseline remains **192 ordinary + 41 non-overlapping adapted
= 233 identities**; concurrent workstreams are outside this result.

No original-bytecode-backed source/compiler representation satisfying the
unchanged transformation constraints was established for a new trial. The three
target-compilation slots and the additional final complete-subset slot are all
unused. The accepted v4 direction outer/helper/renderer and v5 biome
outer/helper/renderer were excluded; none of their pipelines was replayed.

## New static finding and compilation gate

`evidence/original-byte-audit.json` binds a new read-only byte audit to the exact
original JAR and `audit.ps1`. It reads the six remaining original entries plus
their genuine generic-renderer superclass, without loading target classes,
running javap, invoking a compiler or invoking the strict oracle.

The generic renderer has these original facts:

| Item | Original fact |
| --- | --- |
| Class Signature | Real renderer superclass specialized to `java.lang.String` |
| Abstract superclass method | `RHOIROOICIIRHHIHICCHOCCHIOHROO(Z)Ljava/lang/Object;`, access `0401`, Signature `(Z)TT;` |
| String implementation | `ORHCIRRHIIIOHOCOOIOIRORIOCCICR(Z)Ljava/lang/String;`, access `0001`, body `aconst_null; areturn` |
| Object forwarder | `RHOIROOICIIRHHIHICCHOCCHIOHROO(Z)Ljava/lang/Object;`, access **`1001`**, public synthetic, **no ACC_BRIDGE** |
| Forwarder target | `invokevirtual` of the differently named String implementation in the same renderer |

The missing bridge bit is a further explicit constraint beyond v5's correction
about the different names. Deleting the Object forwarder does not make the
String method override the real abstract method. Renaming the String declaration
would change a nonsynthetic method identity, while compiler bridge flags also
need an explanation. The existing synthetic-name restorer requires an already
synthetic source method and exact access-mask equality; the namespace restorer
does not rename methods or change generated access flags. Neither can supply
those missing facts. Raw/Object superclass specialization changes the original
generic representation and was not compiled as if it established a faithful
closure. This is a bounded investigation result, not a universal impossibility
claim about Java or all compilers.

The byte audit has five passing negative controls: bad magic, truncated input,
wrong `1041` forwarder flags, wrong `0001` forwarder flags, and a same-name target
tuple. These are in-memory byte/tuple controls, not client matches. Original
instruction bytes recorded in the audit are evidence only; no candidate classes
were written and no code/frame graft occurred.

## Remaining complete units

All entries below share this prefix:

```text
com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR/
```

| Unit / entry suffix | Disposition, not a new oracle result |
| --- | --- |
| `OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class` | Complete generic source representation not established |
| `OOCOIOIHCHOOHHROIHHRIRHIOCCOHO$1.class` | Same complete four-class generic source; no isolated promotion |
| `OOCOIOIHCHOOHHROIHHRIRHIOCCOHO$2.class` | Same complete four-class generic source; no isolated promotion |
| `OOCOIOIHCHOOHHROIHHRIRHIOCCOHO$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class` | Historical unsupported `RuntimeInvisibleTypeAnnotations` remains UNRESOLVED; no retry |
| `CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.class` | Historical unsupported `RuntimeInvisibleTypeAnnotations` remains UNRESOLVED; no retry |
| `CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class` | Complete two-class owner context blocked; no isolated promotion |

The new byte audit locates the actual type-annotation attributes in the original
owner and both generic renderer methods. It does not parse their contents or
claim to remove the unchanged strict parser's limitation. The exact historical
parser report remains hash-bound with no oracle replay. The other four entries
are not described as six newly observed strict `UNRESOLVED` results.

## Preservation and command chain

`evidence/historical-carry-no-replay.json` carries the sealed v5 generic trial as
a **historical** exit-1 complete source scope: 40 diagnostics, zero emitted
classes. It pins the actual failed source, exact source changes, compiler argv,
worker argument file, command, exit and raw logs. It also pins the previous
unsupported report and its exact source report. No old report or class archive
was reconstructed or replayed.

New target compiler / final-subset compiler / tool compiler / javap / oracle /
namespace / method-name / frame / capture invocations are all **zero**. New
candidate source changes, compiler/dependency inputs, emitted classes, generated
nested/anonymous outputs, strict reports and class archives are empty. There is
no optional registered manifest because there is no compiler trial or accepted
source. Existing tools and configurations were not modified.

Actual new script commands, each exit 0:

```powershell
pwsh -NoProfile -File decompiled/roundtrip-candidates/coordinates-v6/audit.ps1 -Mode Prepare -Attempt 01
pwsh -NoProfile -File decompiled/roundtrip-candidates/coordinates-v6/audit.ps1 -Mode Analyze -Attempt 01
pwsh -NoProfile -File decompiled/roundtrip-candidates/coordinates-v6/audit.ps1 -Mode Seal -Attempt 01
```

Each command receipt pins the exact script, installed PowerShell executable hash,
arguments and exit; later commands also pin the protected-input snapshot. Two
earlier environment probes are separately disclosed: a successful alias/path
probe and an exit-1 Python Store-alias probe. No Python runtime ran and no install
was attempted. No JDK was invoked or claimed as a compiler input; the only audit
runtime was installed PowerShell/.NET. `evidence/invocations.json` is the terminal
command/output-chain index. No background writes follow handoff.

`protected-hashes.json` compares **854** before/after records, all equal. These
cover the original archive, unchanged strict verifier/shared tools, all v2-v5
Coordinates artifacts, consumed sealed documents, failed generic source and
baseline ledgers. `inventory.json` lists every durable owned artifact except
itself by repository-relative path/SHA-256, including the matching new Fabric
document. Its complete artifact list was read back and hash-verified at sealing.

Original JAR SHA-256:
`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.

Strict verifier SHA-256:
`cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`.

All writes are within this new subtree and
`fabric-mod/docs/deobfuscation/roundtrip/coordinates-v6.md`. No Git operation,
delegation, download, stub, target class loading, original code/frame graft,
arbitrary metadata stripping, accepted-pipeline replay, shared-tool edit or
foreign-scope write occurred. **Ordinary compilation equivalence, original
source identity, full-JVM verification, runtime equivalence and complete
Coordinates/client recovery remain unproven.**
