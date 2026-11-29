# HUD math v4: bounded offline numerical parity

One real-class trial passes **9,376 original/recovered comparisons** across an explicit
allowlist of **18 methods in two real classes**. There are **656 vector cases, 184 size
cases, zero mismatches, 46 main fixtures and 13 supplemental synthetic fixtures**.
All comparisons include return value or exception type and the complete isolated
receiver state; floats use raw bits. The 16 protected files remain unchanged.

`partial_puremethod_parity: true` (also emitted as `partialpuremethodparity`) applies
only to those methods and the finite input set. **`JVM_verified: false`, `fullclient: false`,
`whole_client_parity: false`.** These measurements supplement the unchanged strict
structural evidence. They do not promote a structural mismatch to a match.

## Exact scope and saved inputs

All paths are relative to the repository root. Define:

```text
V = com/moonsworth/lunar/client/util/IROHHIRHRCOOHRHIOOCRHCHHIIRRII
S = com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOOIOHCCCRHHIIRHHIORRIOIRORICO
P = decompiled/roundtrip-candidates/hud-math-parity-v4
B = fabric-mod/build/deobfuscation/roundtrip-agent-hud-math-parity-v4
```

Original entries come directly from the read-only `lunar-original.jar`, SHA-256
`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.
Recovered bytecode is the **saved generated output**, without a target compilation:

| Class | Saved generated location | Prior strict result |
| --- | --- | --- |
| V | `decompiled/roundtrip-candidates/hud-editor-v3/proof-workspace/fabric-mod/build/trial-05-final/classes/V.class`, expanding V | MATCH |
| S | `fabric-mod/build/deobfuscation/roundtrip-agent-hud-editor-v2/final/classes/S.class`, expanding S | MISMATCH; `equals` StackMapTable remains different |

The wrapper checks the selected entry and both original/recovered hashes against
the saved prior strict reports. It never invokes or modifies the shared verifier.
`P/inputs/` retains byte-identical original/recovered class snapshots, the two prior
candidate source files and both prior strict reports. `inputs/manifest.json` records
their measured hashes and origins. Those source snapshots are evidence, not compiler inputs.

| Input | SHA-256 |
| --- | --- |
| Original V class | `1fef792469d56602d372509793c9f833e463ff62cf43498c17fbd17df0f9fc6b` |
| Saved recovered V class | `5b2b88eef628ccd7a12eeb7df2a4866fccc348156bad5253dec064486fbb8d9e` |
| Original S class | `6196ff22e89a6d8e6317c19da2cf04aa2bc071fcda17a9c95dc65a047f942bf3` |
| Saved recovered S class | `181d1e879fa344f667966c286e9285e5c401e395c17eab7e1da56453b15df853` |
| V candidate source | `537280c40fd242205ecc1b66c1e089fe0ad28fd5b5c6976a95c7bb8229b88b46` |
| S candidate source | `72fe15bd828112d740884edf696b27532cf2c13b5b33f4c242060d604964af03` |

The source-backed prior work is documented in `hud-editor-v3.md` and
`hud-editor-v2.md` in this directory. This cycle adds no recovered client class.

## Explicit method allowlist

V includes exactly:

```text
<init>()V
<init>(FF)V
set(FF)V
OCHCCCRIRRRHHCOHHRCOIORRHHHROO()LV;
```

Expand `LV;` to `L` + the exact slash-separated V owner + `;`.
The normalizer computes float `x*x + y*y`, compares it with float zero, and, only
when positive, multiplies both fields by `1.0f / (float)Math.sqrt((double)sum)`.
It returns the same isolated receiver token.

S includes its six-int constructor, six getters, six setters and `hashCode()I`:

| Field (constructor order) | Getter `()I` | Setter `(I)V` |
| --- | --- | --- |
| `CRCIHCHCCCHOOOOOIOCHIHOHCCOOCO` | `IRIIRCHIRCRHHOHOIRROCIOHIRHOCR` | `RIHCHRHCOIHIIOIRIHOROCOCCCROHH` |
| `height` | `getHeight` | `setHeight` |
| `ROOIHORICHHCHCHHIRCRHCCCCCCCOC` | `HOICRHCCRIHCIRCRRHRRHCRHIOIOIC` | `COCOIIIHIRCIHIRRROHHRIRIHHOOCR` |
| `minWidth` | `COOHOHORCCRRCRHIHCIIRIRCOIORII` | `setMinWidth` |
| `width` | `getWidth` | `setWidth` |
| `maxWidth` | `getMaxWidth` | `setMaxWidth` |

The constructor descriptor is `(IIIIII)V`. Hashing starts at 1 and performs six
prime-59 multiply/add steps in that order, including Java int wraparound.
Negative dimensions and inconsistent bounds are tested; no clamping is inferred.

S's allocating factory, `equals`, `canEqual` and `toString` are explicitly
`UNSUPPORTED_NOT_EVALUATED`. Anchor enum initialization/fromId, arrays, String
dispatch, resolution and layout/client helpers are also excluded. The two-class
cap is respected. There is no anchor numerical-parity claim.

## Closed interpreter and preflight

The new standalone source is `fabric-mod/tools/deobfuscation/PureHudMathParity.java`.
It reads classfiles as data with a small independent constant-pool/Code parser.
It never defines, loads, resolves or instantiates any original/recovered class.

Before any evaluation, **all 36 selected method bodies** (18 per side) pass
preflight. Every instruction is decoded and every field/invoke operand is checked,
including unreachable instructions. A bounded typed control-flow pass then checks
stack/local categories, double-width slots, branch boundaries, return types,
initialized locals and equal type states at merges. Unreachable code and
nonidentical type-state merges are refused. Exception handlers are unsupported.
This deliberately restricted analysis does not validate StackMapTable or claim JVM verification.

The runtime has one abstract receiver token with the exact two float or six int
fields. Reference parameters, other receivers, subclasses, inheritance dispatch,
static storage, allocation, arrays, reflection, invokedynamic, monitors and
external calls are not available. Field owners, descriptors and access must match
the selected class's exact inventory. No reference from outside can enter the machine.

Only three invocation forms are admitted:

1. `invokespecial java/lang/Object.<init>()V` exactly at PC1 after `aload_0`, exactly
   once, in a selected constructor with no branches. This consumes the token;
   **no host Object constructor is invoked on behalf of target bytecode**.
2. `invokestatic java/lang/Math.sqrt(D)D` as a fixed host mathematical intrinsic.
3. Selected same-owner S getters, each constrained to the exact three-instruction
   `aload_0 / getfield / ireturn` grammar and separately preflighted. They execute
   inside the interpreter on the same receiver and shared instruction budget.

All other invocation forms fail closed. The implemented numeric
subset covers I/F/D loads, constants, arithmetic, comparisons, casts, primitive
returns and integer conditional/goto branches; long and general reference
semantics and instructions outside this subset are unsupported. Decoded selected instructions and resolved operands
are retained in `preflight.json` rather than inferred from Java source text.

| Resource | Hard maximum | Observed in real comparisons |
| --- | --- | --- |
| Classfile bytes / constant-pool slots | 65,536 / 512 | Both original classes fit |
| Code bytes per selected method / preflight states | 512 / 512 | All pass |
| Local slots / operand stack words | 16 / 16 | All pass; double counts as two |
| Isolated receiver fields | 6 | 2 or 6 |
| Steps per entry, including getter callees | 256 | 66 |
| Completed writes per entry | 64 | 6 |
| Call depth | 4 | Only selected getter calls |

Budget exhaustion and preflight/internal failures abort the proof. They never
count as an equal pair of target exceptions. A write beyond the cap is rejected
before changing the field. Infinite backward loops are supported only within
these budgets; constructor control flow is rejected before evaluation.

## Numerical cases, independent controls and determinism

V has 400 Cartesian edge pairs from 20 raw float patterns plus 256 seeded pairs.
Edges include both zero signs, ordinary values and 3/4, subnormal/normal boundaries,
largest finite magnitudes, infinities and several signed quiet NaN payloads.
Each case checks default/value constructors, set from unrelated nonzero state,
normalization, repeated normalization, set after normalization and normalization
after the second set: **4,592 comparisons**.

S has eight uniform edge tuples, 48 single-field edge tuples and 128 seeded
six-int tuples. Each checks construction, six getters, initial hash, and each
setter followed by its getter and hash: **4,784 comparisons**.

Java 17+ always-strict expressions preserve float rounding at each JVM operation,
double intermediates, signed zero, infinity, NaN comparison rules, narrowing-cast
saturation/truncation and int overflow. Int and float operations do not pass
through a double accumulator. Float/double results use raw bits; NaNs are not
canonicalized by the comparator. The normalizer uses `fcmpl`, so NaN squared
length takes the unchanged-state path.

The main fixtures test both NaN comparison variants, zero equality, NaN payload
and signed-zero mismatch detection, narrowing NaN/infinity/negative casts,
round-to-even, subnormal widening, infinity, int overflow, integer divide by zero
and `MIN_VALUE / -1`. Actual real-method exception outcomes are all null; the
synthetic divide-by-zero fixture verifies `java/lang/ArithmeticException` reporting.
No claim of real-method exceptional-path coverage is made.

The completion script independently checks known raw-bit outcomes in the saved
comparison records: `(3,4)` becomes `3f19999a/3f4ccccd`; negative zeros survive;
`minSubnormal,0` remains unchanged after squared-length underflow; largest-finite
with zero becomes zeros after squared-length overflow; infinity produces NaN;
and quiet NaN payload `7fc12345` survives unchanged. It also recomputes every
comparison and method count from the recorded JSONL outputs, without evaluating
the target bytecode again.

Main fixtures reject unsupported invocations even after an otherwise valid
write or in unreachable code, allocation, invokedynamic, monitors, putstatic,
invalid branches, truncation, type errors, handlers and resource excess.
Constructor fixtures reject missing/duplicate Object initialization, constructor
math calls and backedges, and Object initialization from an ordinary method.
An infinite goto stops at the 257th attempted step (256 completed); a writing
backedge stops at the 65th attempted write (64 completed).

Thirteen supplemental **synthetic-only** checks explicitly reject clock, random,
native/client/network call owners, foreign field owners and foreign/wrong
Object constructor references. They also compare 128 pairs of repeated evaluations
of a tiny synthetic float/int expression, with identical outcomes. They do not
read or evaluate any target class and add no real-class trial.

All seeds are fixed (`4855444d41544834` for V; XOR `53495a45` for S). Ordered output
collections and a fixed input schedule are used. Selected invocation closure has
no time, entropy, thread, native/client or network access. There is **one** measured
real-class trial; it was not replayed after a server restart. Determinism testing
is synthetic repetition plus the closed deterministic invocation policy, not a
claim of a second real-class replay.

Seeded NaNs are quieted at input generation. Raw arithmetic NaN payloads describe
the recorded JDK/architecture; JVM-wide portable identity of NaN payload/sign,
signaling NaN transport and behavior on another platform are not asserted.

## Actual commands and durable evidence

The existing local JDK21.0.11 tools compile **only the new evidence helpers** with
`--release 17 -proc:none -g:none`. Target bytecode is never compiled or rewritten.
The measured interpreter runs with `-Xint -Xmx128m`, on an isolated classpath
containing the evidence helper classes only. Java/Javac executable hashes, exact
argument arrays and exits are retained in the run commands and logs.

The actual commands, from the repository root, are:

```powershell
& ./decompiled/roundtrip-candidates/hud-math-parity-v4/tools/Invoke-Parity.ps1 -Run run-01
& ./decompiled/roundtrip-candidates/hud-math-parity-v4/tools/Complete-Evidence.ps1 -Run run-01
& ./decompiled/roundtrip-candidates/hud-math-parity-v4/tools/Save-FrozenInputs.ps1
& ./decompiled/roundtrip-candidates/hud-math-parity-v4/tools/Seal-Evidence.ps1
```

These are historical commands. Run/output paths and completion/seal paths must
be fresh, and wrappers refuse existing paths. Do not rerun them over the sealed
result. A separately authorized future reproduction needs a fresh owned workspace,
the pinned original JAR and the saved generated files at the recorded paths; the
frozen inputs retain those exact class/source bytes if older build outputs are
later removed. No target recompilation is needed or authorized by this evidence.

| Durable path beneath P | Contents |
| --- | --- |
| `inputs/manifest.json`, `inputs/{original,recovered,sources,prior}/` | Pinned byte copies and provenance |
| `evidence/run-01/commands.json`, `*-exit.json`, `*.log` | Actual tool compilation/evaluation commands, diagnostics and exits |
| `evidence/run-01/saved-input-provenance.json` | Links to prior strict reports, hashes and retained differences |
| `evidence/run-01/preflight.json` | Every selected instruction/member reference on both sides |
| `evidence/run-01/comparisons.jsonl` | All 9,376 inputs, initial states, results/exceptions, final states, controls and counters |
| `evidence/run-01/fixture-checks.json` | 46 main checks with literal bytecode, expected/actual values or refusal reasons |
| `evidence/run-01/report.json`, `report.sha256.json` | Actual scope, counts, exclusions, source/input/evidence hashes and report hash |
| `evidence/run-01/protected-*.json` | Before/after hashes for 16 protected files |
| `evidence/completion/` | Independent evidence checks, 13 synthetic checks, commands, exits and final protected hashes |
| `evidence/seal.json` | Final scope, document/report/tool hashes and protected-file guard |
| `evidence/artifact-inventory.json` | Final SHA-256 and length of every authored file, including B, tool and this document; excludes only itself |

The exact measured helper source hash is
`895f093fb3ed2ef55fda382154caa05f944b712eae627d00220329ee63efd574`.
The measured report hash is
`2caf48342a2de224ba2faa5fe47431d172b4d7a814ce8011653544695dd15f74`.
The supplemental fixture report hash is
`8c5acea27967a0e5d7f8714b4947904036552f46da5c4d0c5c520276d55ed77b`.
`report.json` additionally hashes JSONL, preflight and main fixtures. The final
inventory covers the document and all evidence/scripts/classes; its own hash is
reported by the sealing command, avoiding a circular self-hash.

Writes are confined to the new tool, P, this document and the requested B subtree.
The original JAR, prior v2/v3 class/source/report/manifest/document inputs and the
three shared Java tools are guarded. No shared tool invocation/change, original
or prior candidate write, Git operation, Gradle invocation, network request,
subagent or original/client class loading occurred. Commit and push remain with
the coordinator. The sealing script writes the inventory last and stops.
