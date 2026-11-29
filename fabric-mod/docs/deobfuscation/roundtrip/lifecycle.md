# Original-name lifecycle recovery

The registered `lifecycle` batch selects one small, dependency-free lifecycle
contract: `ModuleLifecycleStage`, whose original name is
`com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/COOCOOOHIOOOOCHRIRIRORHOHIOCHR`.
The exact-name source compiles against `lunar-original.jar` and passes the
unmodified `RecoveredClassVerifier` under `resolved-class-structure-v1`:
**selected=1, matched=1, mismatched=0, unresolved=0, errors=0**.
The original JAR contains 17,432 class entries; 17,431 entries are outside this
selected proof. This result does not establish whole-client parity.

## Scope and inputs

- Symbol selection: `fabric-mod/docs/deobfuscation/core-system-symbols.csv`,
  specifically ModuleLifecycleStage, NativeModuleContract,
  ModuleSubscriptionScope and NativeModuleBase.
- Original decompiler inputs:
  `decompiled/render-complete/raw/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/`.
- Candidates: `decompiled/roundtrip-candidates/lifecycle/sources/`, preserving
  every original package, class and member name.
- Registered manifest:
  `fabric-mod/tools/deobfuscation/roundtrip-batches/lifecycle.json`.
- Actual target: Java 17 (`major_version=61` for all four original classes),
  compiled with `C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot`.
- All compiler invocations use `-J-Xmx768m`, `-proc:none`, `-implicit:none`, and
  the empty source directory
  `fabric-mod/build/deobfuscation/roundtrip-agent-lifecycle/empty-sourcepath`.
  The only required classpath entry for the successful enum is the original JAR.

The enum candidate is a byte-for-byte copy of the raw decompiler source. Its
seven constants retain their names and order: CONSTRUCTOR, INITIALIZED,
OPTIONS_INITIALIZED, CHILDREN_INITIALIZED, LOADING_CONFIG, LOADED_CONFIG,
COMPLETE. No synthetic methods or implementation stubs were added by hand.

## Bounded decompiler repair

The unselected `ModuleSubscriptionScope` candidate has one reviewed repair in
`CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(NativeModuleContract, boolean, boolean)`.
CFR merged a logging string and a module-component reference into one `Object`
local, then emitted a method invocation directly on that `Object`. The candidate
retains the local name `object` in two non-overlapping scopes, declaring the
logging value as `String` and the component as the original
`RRHICHRIRRRCORIIIOICHIOIROCCRO` interface.

Original bytecode evidence: slot 4 stores the enabled/disabled string at offset
23; the concatenation at offset 36 consumes `(String,String)`. Later, offset 58
casts to `RRHICHRIRRRCORIIIOICHIOIROCCRO`, offset 61 stores that component in
slot 4, and offset 71 invokes its
`CROHIIIHCIROOIIIRHORHOIIHOICHO(boolean)` method. The control flow and original
member names are unchanged. The exact method excerpt is persisted at
`decompiled/roundtrip-candidates/lifecycle/evidence/subscription-local-type-bytecode.txt`.

Actual independent `javac` diagnostics fell from 16 to 15 errors; the invalid
`Object.CROHIIIHCIROOIIIRHORHOIIHOICHO` diagnostic disappeared. Whole-class
compilation remains blocked, so this repair has no compiled-class equivalence
certificate and is excluded from the successful manifest.

## Retained failures

| Candidate | Original-JAR-only probe | Confirmed source blockers |
| --- | --- | --- |
| NativeModuleContract | `javac` exit 1 | The original parameter type is beneath an `OOCOIOIHCHOOHHROIHHRIRHIOCCOHO` package prefix that also names a top-level class. `javac` resolves that prefix as a class and rejects the original import. |
| ModuleSubscriptionScope | `javac` exit 1 after the reviewed repair | Package `CRRRHIIOROHIIOHRHHHRHOHIHCROHC` clashes with the existing original class of that name; event imports have similar collisions; map generics and lambda local names also fail. |
| NativeModuleBase | `javac` exit 1 | Package/class name collisions, invalid decompiled generic `T` lambda annotations, duplicate lambda local names and calls through `Object`. |

`decompiled/roundtrip-candidates/lifecycle/blocked-batch.json` retains the three
unresolved sources as a separate, real failing batch. The original-JAR-only
batch returned exit 1 with **97 errors and no generated classes**. The final
dependency-backed batch returned exit 1 with **70 errors and no generated
classes**. Exact final compiler errors and its full command are retained in
`evidence/blocked-batch-result.json` within the lifecycle candidate directory.
The earlier baseline is retained in
`evidence/original-only-blocked-batch-result.json`.
The registered successful manifest lists only the enum explicitly; other `.java`
files below its source root must not be discovered or compiled implicitly.

The original JAR contains Gson and JetBrains annotations but not
`com/google/common/cache/Cache.class`, `lombok/Generated.class`, or
`it/unimi/dsi/fastutil/Pair.class` as diagnosed by the larger candidates. A
repository scan found the following real dependencies, which the final failing
batch explicitly uses:

- Guava 33.3.1-jre:
  `fabric-mod/tools/production-smoke/libraries/com/google/guava/guava/33.3.1-jre/guava-33.3.1-jre.jar`.
- fastutil 8.5.15:
  `fabric-mod/tools/production-smoke/libraries/it/unimi/dsi/fastutil/8.5.15/fastutil-8.5.15.jar`.
- Lombok 1.18.30:
  `decompiled/roundtrip-candidates/events/dependencies/lombok-1.18.30.jar`.

These JARs remove the corresponding missing-dependency errors, but the source
and original namespace defects remain. Dependency SHA-256 hashes are persisted
in `evidence/dependency-hashes.json`; the compact scan retains only relevant
matching JARs, not the full generated-fixture inventory. No dependency was
modified, and no source-name remapping, made-up dependency classes or verifier
exceptions were introduced.

## Reproduce and retained evidence

Run from the repository root in PowerShell:

```powershell
& .\decompiled\roundtrip-candidates\lifecycle\inspect-original.ps1
& .\decompiled\roundtrip-candidates\lifecycle\recover-and-compile.ps1
& .\decompiled\roundtrip-candidates\lifecycle\verify-selected.ps1
& .\decompiled\roundtrip-candidates\lifecycle\test-blocked.ps1
& .\decompiled\roundtrip-candidates\lifecycle\write-evidence.ps1
```

`recover-and-compile.ps1` copies a candidate only if it is absent, so it preserves
the reviewed scope repair. It explicitly probes the raw scope source for the
16-error baseline and separately probes the repaired candidate for the current
15 errors. The persisted evidence distinguishes raw compiled-source hashes from
current candidate-source hashes and records both compilation results.

The exact selected compilation and verifier commands, exit codes, original JAR
SHA-256, original class SHA-256, raw and candidate source SHA-256, policy,
ignored metadata, original class count, exact selected differences/errors and
limitations survive deletion of `fabric-mod/build/` in:

- `decompiled/roundtrip-candidates/lifecycle/evidence/evidence.json`
- `decompiled/roundtrip-candidates/lifecycle/evidence/strict-result.json`
- `decompiled/roundtrip-candidates/lifecycle/evidence/blockers.json`
- `decompiled/roundtrip-candidates/lifecycle/evidence/blocked-batch-result.json`
- `decompiled/roundtrip-candidates/lifecycle/evidence/subscription-before-errors.json`
- `decompiled/roundtrip-candidates/lifecycle/evidence/dependency-hashes.json`
- `decompiled/roundtrip-candidates/lifecycle/evidence/dependency-jar-scan.json`

Full disassemblies, compiler logs, extracted original classes, generated classes,
and the verifier's full original-only list remain exclusively below
`fabric-mod/build/deobfuscation/roundtrip-agent-lifecycle/`. No original client
class was loaded or executed. Original JAR/decompiler trees, shared verification
tools and Fabric runtime sources were not changed by this batch.
