# Offline StackMapTable frame audit

`fabric-mod/tools/deobfuscation/StackMapFrameAudit.java` is an independent,
JDK-only diagnostic for original-name classfile roundtrips. It reads bytes;
it never loads or executes target classes. It does not modify classfiles,
the strict verifier, candidates, or Fabric code. The prior `f3.md`,
`hud-editor.md`, `events.md`, and the verifier's class-structure implementation
were inspected read-only.

**This is not a new parity oracle.** Every report retains
`strict_match_proven: false`, `whole_client_parity: false`,
`runtime_tested: false`, and `jvm_type_verification_performed: false`, including
reports whose expanded frames agree. `PARSED` means that the audited structures
were decoded; it does not mean that a class or frame passes JVM verification.

## Actual first-cycle results

The retained run is `decompiled/roundtrip-candidates/frame-audit/evidence/final-01/`.
It reads the actual `f3/classes`, `hud-editor/classes`, and `events/classes`
directories under:

```text
fabric-mod/build/deobfuscation/original-roundtrip/20261129-163524-2608a754/
```

These are the specified first-cycle outputs, not later candidate experiments.
The original JAR contains 17,432 class entries and has SHA-256
`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.

| Batch | Classes | Methods | Methods with different expanded frames | Equal explicit frame pairs | Different local-state pairs |
| --- | ---: | ---: | ---: | ---: | ---: |
| F3 | 5 | 24 | 11 | 6 | 41 |
| HUD editor | 2 | 16 | 1 | 2 | 1 |
| Events | 3 | 12 | 3 | 5 | 7 |
| Total | 10 | 52 | 15 | 13 | 49 |

All 52 method instruction streams aligned under the diagnostic's conservative
normalization. There were **zero different stack-state pairs, missing explicit
frame positions, missing methods, unsupported methods, or unavailable methods**
in this selected run. Every differing pair differs in locals, with no
trailing-TOP-only cases. All 62 explicit frame pairs are counted: 13 equal plus
49 different. Implicit method-entry states are separate and excluded from these
frame-pair counts.

Of the remaining 37 methods, 36 have the same raw StackMapTable encoding and
one has equal expanded and resolved encoded frames despite different raw bytes.
**33 methods have no explicit frames on either side** (F3 10, HUD 15, events 8);
those are included in the equal-method totals. These are not 37 independent
proofs about nonempty frame tables. No real selected method was classified as
compression-only equivalent.

The existing strict results remain unchanged: F3 has five mismatched classes;
HUD has one match and one mismatch; events has two matches and one mismatch.
The strict verifier compares a StackMapTable fact per method, whereas this
diagnostic expands each explicit frame. A single different early frame can
affect the locals inherited by several later same/chop frames; thus F3's 11
different method facts expand to 41 different local-state pairs.

### F3 details

The original helper simple names below are exact; aliases only aid navigation.

| Helper | Alias | Different methods | Different local-state pairs |
| --- | --- | ---: | ---: |
| `CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC` | GPU | 1 | 1 |
| `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` | Bandwidth | 4 | 13 |
| `CRRRHIIOROHIIOHRHHHRHOHIHCROHC` | FPS | 2 | 10 |
| `HRIIORRRCCIIHRRIOHOHHIHROCIOHI` | RAM | 3 | 13 |
| `ICOIIRIRRICCHHCCHRIHCHIROCOOHO` | Ping | 1 | 4 |

The differences include retained receiver/parameter types versus original TOP
or omitted locals, not just full/chop/append choices. For example, in bandwidth
`HRRIRIIHRHHHCHCRIHCRROCOOCOICI(I)I`, instruction index 2 / byte PC 2 declares
`[TOP, INTEGER, INTEGER]` in the original and
`[OBJECT:<exact bandwidth owner>, INTEGER, INTEGER]` in javac's output. Its final
frame at index 17 / PC 26 has original locals `[]` and rebuilt locals
`[OBJECT:<exact bandwidth owner>, INTEGER]`.

Long locals are retained as two slots. Bandwidth
`CRHIOOHRROIRHIOCIOCIOCIOHHOOCO()V` at index 48 / PC 84 has original locals `[]`
versus the rebuilt receiver and two LONG values, each with a marked second slot.
Dropping these differences based on presumed liveness would exceed this audit's
scope. All exact owners, descriptors, PCs, tags and local/stack slots are retained
in `f3.json`.

### HUD editor details

The direction enum has no expanded frame differences. The anchor enum's
`fromId(Ljava/lang/String;)L<exact anchor owner>;` differs at instruction index
23 / byte PC 40: the original tag 255/full frame has locals `[]`; javac's tag
248/chop frame retains `[OBJECT:java/lang/String]`. Its other two explicit
frames agree. This is an actual declared local-state difference after expansion,
not a compression-only result.

### Events details

The base and cancellable event classes have no explicit frame differences.
DebuggingEventBus, exact simple name `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`, has:

| Method | Different frame instruction indices | Finding |
| --- | --- | --- |
| `<init>()V` | 12 (PC 25) | Original locals `[]`; rebuilt initialized receiver retained |
| `HRCCCRHOOHHIRRCRHIOIORORHCRHHH()Lit/unimi/dsi/fastutil/objects/Object2IntMap;` | 9, 33, 34 (PCs 21, 80, 83) | Original `Object2IntOpenHashMap` versus rebuilt `Object2IntMap`; final frame also differs in receiver/TOP |
| `RRHICHRIRRRCORIIIOICHIOIROCCRO(Ljava/lang/Class;)Ljava/lang/String;` | 13, 35, 37 (PCs 25, 69, 72) | Original dead-local TOP/omission versus retained receiver, parameters and temporaries |

The separate method `OIHOIRCCRHOIIIRICRRRRCHOHIROOC()V` has five equal expanded
frame pairs. Its raw table SHA-256 values differ, but its resolved encoded-frame
SHA-256 agrees:
`d31065e5e66b4d82208bfaf15e64a31b6cbb7984a2d40163b3760b3fb37a7ce5`.
It is `EXPANDED_EQUAL_REINDEXED_ENCODING`, not a compression change or a new
strict match. The normalized representation preserves frame forms and encoded
type operands while resolving constant-pool indices and instruction offsets.
This explains why raw table bytes alone overstate frame differences; it does
not remove the three strict events failures.

## Decoding and comparison rules

- Match exact class entry and lexical method name/descriptor. Synthetic lambda
  names are never remapped. Missing classes/methods are reported, not substituted.
- Derive implicit locals from the descriptor and access flags: receiver for
  instance methods, `UNINITIALIZED_THIS` for constructors, INTEGER for narrow
  integral parameters, and symbolic object/array names. LONG and DOUBLE each
  occupy two slots.
- Decode all StackMapTable frame forms relative to the preceding declared
  state. Chop and append count verification entries, not physical local slots.
  `<category2-second>` is a presentation marker for the second word of a
  LONG/DOUBLE, not an extra encoded verification entry or an explicit TOP.
- Compute first-frame PC as `offset_delta`, later PCs as
  `previous_pc + offset_delta + 1`. Require actual instruction boundaries before
  comparing frames. `UNINITIALIZED@N` identifies the normalized instruction index
  of an actual `new`, with the complete instruction-stream guard protecting its
  allocation-site identity.
- Count bytecode instructions only; debug tables introduce no labels or indices.
  Resolve pool references, including bootstrap data, symbolically; normalize
  `ldc_w` to `ldc`; normalize branch and allocation offsets to instruction indices.
  Other instruction forms remain conservative: differing streams are unaligned,
  not guessed to correspond. No control-flow matching or lambda remapping occurs.
- Compare exact expanded locals and stack at the union of explicit frame
  positions. Missing frames remain missing. Do not infer a state at an absent
  frame or between frames. Here “expanded/effective” means declared compressed
  frame-state expansion, not dataflow-inferred execution state.
- Preserve exact local-slot extents. Explicit trailing TOP differences are
  separately classified as `TRAILING_TOP_EXTENT_DIFFERENT` and still count as
  differences. Do not pad, truncate, erase dead locals, merge reference types,
  or use presumed assignability to create equality.

Method metadata includes raw-table, resolved-encoding and expanded-frame hashes.
The three comparisons answer different questions:

| Result | Meaning |
| --- | --- |
| `EXPANDED_EQUAL_SAME_ENCODING` | Expanded declarations agree and raw tables agree; presence metadata still distinguishes absent tables |
| `EXPANDED_EQUAL_REINDEXED_ENCODING` | Expanded declarations and resolved encoded forms agree; raw bytes differ through pool/offset representation |
| `EXPANDED_EQUAL_COMPRESSION_DIFFERENT` | Expanded declarations agree but compression forms differ; demonstrated by the fixture compact/full conversion |
| `EXPANDED_EQUAL_TABLE_PRESENCE_DIFFERENT` | Same empty explicit-frame set, but one StackMapTable attribute is absent |
| `EXPANDED_FRAMES_DIFFERENT` | Exact declared locals/stack or frame-position set differs |
| `INSTRUCTION_STREAM_DIFFERENT` | No frame alignment claimed for that method |
| `MISSING_*`, `UNAVAILABLE`, `NO_CODE` | Missing members, failed/unsupported decoding, or native/abstract methods are explicit |

Initial-local, Code-limit, Code-presence and exception-table differences also
have separate statuses. Frame equality is not an equality claim about unrelated
classfile attributes or method behavior.

## Bounds and failure behavior

The parser checks classfile/attribute boundaries and consumes the whole audited
Code and StackMapTable payloads. It rejects reserved frame/type tags, invalid
pool references in audited structures, frame PCs inside operands or outside
Code, uninitialized references not naming `new`, over-chopping, and frame/local
slot counts exceeding Code limits. A failed or unsupported method is unavailable
for comparison; no partial decoded prefix is compared as an equal method.

Bounds are 16 MiB per class, 512 MiB selected input bytes, 100,000 JAR/directory
entries, directory depth 128, one million instructions and one million expanded
frame-state slots per class, constant/bootstrap resolution depth 32, and JSON
depth 64 / output 64 MiB. Outputs use `CREATE_NEW` and refuse replacement.
Supported versions are major 45 through 69 with minor 0, plus historical
45.1–45.3; preview versions, module/package constants and legacy `jsr`/`ret`
subroutines are unsupported.

Unrelated attribute payloads are bounded but opaque. This is not a complete
classfile validator: there is no stack simulation, hierarchy loading,
assignability analysis, liveness analysis, constructor initialization proof,
branch-frame sufficiency check or JVM type verification. A syntactically decoded
but type-invalid frame cannot be pronounced JVM-valid by this tool; no such
validity result exists. Unsupported/invalid audited structures remain explicit
failures. There is no automatic multi-release JAR selection or original-only
method search outside the selected candidate classes.

CLI exit 0 means the requested diagnostic completed, including when frames
differ. Exit 2 means a command/input error, an unavailable class/method, a missing
method or an unaligned instruction stream. A complete diagnostic with different
or missing explicit frames can return 0; it never means strict parity passed.

## Tests, evidence and reproduction

Temurin JDK **17.0.19**, `--release 17`, and a 512 MiB runtime heap produced the
retained final result: **49 tests passed, 0 failed**. The self-test compiles a
real fixture with the JDK compiler and uses disposable byte copies for changed
encodings or malformed inputs. It never loads those fixture classes.

Coverage includes compact/full-frame equivalence, local and stack differences,
missing/absent frames, explicit TOP retention, long/double parameters and stack
slots, append/chop with category-2 locals, implicit constructor locals, objects
and arrays, allocation-site uninitialized types, `ldc` widening with shifted
frame/new byte PCs but identical instruction indices, switch and handler frames,
debug attributes and symbolic bootstrap resolution, and a deliberate duplicate
class-pool reference distinguishing reindexing from compression. Negative tests
include malformed tags/types, bad pool references, invalid/interior frame PCs,
invalid `new` references, over-chop/slot overflow, truncated/trailing frame
payloads, reserved opcodes, legacy subroutines, preview versions, missing methods,
invalid-method comparison refusal, and **all 1,719 proper byte prefixes** of the
1,719-byte compiled fixture. Output replacement refusal is also tested.

Durable `evidence/final-01/` contains:

- `f3.json`, `hud-editor.json`, `events.json`: all selected classes and methods,
  complete returned frame differences, hashes and diagnostic limitations. No
  original-only class dump is copied.
- `self-test.json`: the 49 exact test labels, compiler/runtime version, source
  and class hashes, fixture location, and truncation count.
- `evidence.json`: exact executable/argument arrays and exit codes for tool
  compilation, self-test and the three audits; report/log/source hashes and
  16 protected input hashes verified unchanged across the run.

The three real reports occupy 118,894 bytes total. Full generated tool/fixture
classes and logs are confined to
`fabric-mod/build/deobfuscation/roundtrip-agent-frame-audit/`; the retained final
subdirectory is `final-01/`. Existing exploratory files there are preserved.
The JAR, original verifier, coordinator, three prior docs and ten first-cycle
classfiles were hash-checked unchanged. No network, Gradle, Git operation,
subagent, target-class execution or verifier relaxation was used.

To build and run a new complete evidence capture, choose a fresh name:

```powershell
& ./decompiled/roundtrip-candidates/frame-audit/Capture-Evidence.ps1 -RunName replay-01
```

The capture script refuses existing proof/evidence directories. For the CLI
alone, build the single source with any JDK 17+ and use a new output path:

```powershell
$jdk = 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot'
$proof = Join-Path (Get-Location).Path 'fabric-mod/build/deobfuscation/roundtrip-agent-frame-audit/manual-01'
New-Item -ItemType Directory -Path "$proof/classes", "$proof/tmp" | Out-Null
& "$jdk/bin/javac.exe" --release 17 -proc:none -implicit:none -encoding UTF-8 `
  -d "$proof/classes" fabric-mod/tools/deobfuscation/StackMapFrameAudit.java
& "$jdk/bin/java.exe" -Xmx512m "-Djava.io.tmpdir=$proof/tmp" -cp "$proof/classes" `
  StackMapFrameAudit --original lunar-original.jar `
  --recompiled fabric-mod/build/deobfuscation/original-roundtrip/20261129-163524-2608a754/f3/classes `
  --output "$proof/f3.json"
& "$jdk/bin/java.exe" -Xmx512m "-Djava.io.tmpdir=$proof/tmp" -cp "$proof/classes" `
  StackMapFrameAudit --self-test --output "$proof/self-test.json"
```

`--self-test` also works without `--output`; it prints the summary. Reports
cannot overwrite their inputs or an existing output file. Neither the test
success nor any expanded-frame equality changes the first-cycle strict results.
