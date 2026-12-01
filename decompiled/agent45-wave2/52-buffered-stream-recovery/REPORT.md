# Task 52 — buffered rewindable stream source recovery

Date: **December 1, 2026**. Status: **COMPILE_FAILED_CHECKED_IO_NO_RECOVERY**. Qualified recommendation: **0 identities — 0 ordinary, 0 adapted**. This task obtained a new, isolated compiler failure and original-Code/source mappings; it did not recover or admit an implementation.

The sole target is `com/moonsworth/lunar/client/util/CRIHCRIRROOHHOHCCHOCIICHHIRRHR`. All writes are confined to `decompiled/agent45-wave2/52-buffered-stream-recovery/` and the matching `fabric-mod/build/agent45-wave2/52-buffered-stream-recovery/`. Task49 was not reopened or modified. No shared source, sealed evidence, admission or reservation was changed.

## Inputs, history and exact closure

The wave README, main deobfuscation guide, Task41 `ranked-frontier.json` selection **3**, `source-review.json`, `history-screen.json` and `prior-failure-evidence.json` were read before the target compiler trial. Task41's status is static selection only. Its bounded history screen contains no target hits across 110 metadata files and 29 indexed compiler scopes; this is not an exhaustive historical freshness claim. The target does not appear in Task41's preserved prior-failure record. Unrelated historical failures were not retried or credited.

| Input | Bytes | SHA-256 |
| --- | ---: | --- |
| `lunar-original.jar` | 58,984,756 | `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441` |
| Exact target original class | 1,933 | `25d372c1074e008f8bbf2a5bb35c6becc02c0a22f3b0acca495d0b719568d0fb` |
| Raw source and exact owned copy | 3,311 | `7174b975f959bfeb93e070a54ab0e442b5033bdef86e4bb2960041fb39b230b9` |
| Genuine Lombok 1.18.30 JAR | 2,011,339 | `14151b47582d570b4de16a147ece3bdbd19ace4aee5bde3a5578c87db9ecb998` |

The raw source is `decompiled/render-complete/raw/com/moonsworth/lunar/client/util/CRIHCRIRROOHHOHCCHOCIICHHIRRHR.java`; the exact copy is under `sources-raw/` in this owned tree. It remains unmodified.

Independent original-JAR directory enumeration confirms **17,432 class entries** and exactly one entry in this owner/owner-dollar closure: `com/moonsworth/lunar/client/util/CRIHCRIRROOHHOHCCHOCIICHHIRRHR.class`. The selected original is inflated and checked for central-directory size and CRC32 before its SHA-256 is compared. Its evidence snapshot is under `original-classes/`, separate from the empty compiler output directory. It was never supplied as compiler output or placed on the target compiler classpath.

The original class is Java 17 classfile version **61.0**, with **5 fields**, **9 methods**, and **195 instructions** independently counted from fresh `javap` output. Original access flags, synchronization, method descriptors, maxima, Code hashes and exception tables are in `original-methods.json`; the full original disassembly is `commands/javap-original.stdout.txt`.

Admitted identities were reconstructed from the pinned v8/v9 baseline and the v10 contribution chain through **admission 020**: **336 ordinary + 346 adapted = 682**, with no duplicate identities and no target overlap. The final observed head remains 020. `admitted-identities-head020.json`, `disjointness.json` and `latest-disjointness.json` retain the exact provenance and counts. This task wrote no admission and consumed no reservation.

## Original exception and control-flow inspection

All nine original methods have **empty declared Exceptions lists and empty Code exception tables**. The checked-I/O calls in question are direct invocations; no catch, wrap or sneaky-throw helper is present around them. `read()`, `read(byte[],int,int)`, `mark(int)` and `reset()` retain `ACC_SYNCHRONIZED`. No method/member identity, access flag or body was repaired by semantic guess.

The new compiler diagnostics map to these original instructions:

| Raw source line | Original method | PC | Original call |
| ---: | --- | ---: | --- |
| 49 | `read([BII)I` | 83 | `invokevirtual java/io/InputStream.read:([B)I` |
| 54 | `read([BII)I` | 135 | `invokevirtual java/io/InputStream.close:()V` |
| 73 | `available()I` | 22 | `invokevirtual java/io/InputStream.available:()I` |
| 94 | `close()V` | 4 | `invokevirtual java/io/InputStream.close:()V` |
| 95 | `close()V` | 8 | `invokespecial java/io/InputStream.close:()V` |

`compiler-blocker.json` and `source-repair-decision.json` contain these exact mappings. The original parser checks the invocations at those PCs and confirms no original declared exceptions or handlers in the affected methods. Fresh JDK17 platform disassembly confirms the genuine `InputStream` methods declare `IOException`. `ByteArrayOutputStream.write(byte[],int,int)` is not an additional checked-exception cause.

## Isolated actual compiler trial

One target compiler invocation was performed. It used installed **Temurin JDK 17.0.19+10**, the original class's Java release, with exactly one explicit source. JDK executable, module-image, JVM, release metadata and compiler signature archive hashes are recorded. JDK21 **21.0.11+10** was used only for original disassembly and version reporting. `runtime-lineage.json` records the Node runner; pins are not a full inventory of every JDK runtime file.

Exact target options, in order:

```text
-encoding UTF-8 -proc:none -implicit:none -g:none --release 17
-sourcepath <owned empty-sourcepath>
-classpath <repository>/decompiled/roundtrip-candidates/render-math-v11-retry/dependencies/lombok-1.18.30.jar
-d <owned build>/trials/raw-standard-jdk17/classes
<owned>/sources-raw/com/moonsworth/lunar/client/util/CRIHCRIRROOHHOHCCHOCIICHHIRRHR.java
```

The only application compiler classpath entry is the genuine, hash-pinned Lombok JAR. The original JAR and original target are excluded. Annotation processing and implicit source compilation are disabled; the sourcepath is empty. There are no lookup exclusions, package rewrites, permissive stubs or replacement platform binaries. `JAVA_TOOL_OPTIONS`, `JDK_JAVA_OPTIONS` and `CLASSPATH` are explicitly empty in subprocesses; their empty-variable launcher notices remain in saved stderr.

Actual outcome: **javac exit 1; five `unreported exception IOException; must be caught or declared to be thrown` errors; zero emitted files/classes**. The standard compilation failed before it supplied any candidate implementation. The completed compiler trial was not repeated.

Exact executable/argv/timestamps/exit/stdout/stderr are in `commands/compile-raw-standard-jdk17.json` and its two text streams. `arguments/raw-standard-jdk17.nul` retains literal NUL-delimited argv; `trials/raw-standard-jdk17-inputs.json` binds source, compiler and classpath hashes. The complete diagnostics are also retained in `trials/raw-standard-jdk17-summary.json`.

Task41's seven direct typed external dependencies resolve to **six platform owners and genuine `lombok/Generated`**; there are no original owner dependencies. The actual compilation newly confirms no missing supplier diagnostics. `lombok/Generated.class` is independently read from its JAR: **420 bytes**, SHA-256 **c06c360b68ff84263faf2108427b9a76cecac033a274fd5d5472094f32f668d9**, retention `CLASS`. The annotation is not processed. `dependency-lineage.json` retains exact origins; supplier credit is **zero**. This is not transitive dependency-source recovery.

## Repair decision, strict gates and absent outputs

No faithful source-only exception repair was established within this task. Adding `throws IOException` would invent method Exceptions metadata absent from the original. Catch/wrap/sneaky-throw lowering would introduce handler/helper structure not shown in the original. No such edits or experimental replacement dependencies were applied. Forced emission despite source errors was not attempted or credited. This is a measured blocker for the exact trial, not a proof that every possible future source/compiler lowering is impossible.

Both required unchanged verifier sources are pinned and copied byte-for-byte for lineage:

- Current: **89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87**.
- Historical: **cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991**.

Neither verifier was compiled or run: there is **no compiler-emitted candidate**. `strict/not-run.json` is an explicit non-execution record, not a strict comparison report or a pass. A future success must pass both unchanged gates over the complete exact singleton scope.

| Stage | Hash/outcome |
| --- | --- |
| Original class | Pinned 1,933-byte original hash above; evidence only |
| Raw source | Pinned 3,311-byte raw hash above; unchanged |
| Repaired source | Not produced; hash `null` |
| Raw compiler class | Not produced; hash `null` |
| Intermediate class | Not produced; hash `null` |
| Final ordinary/adapted candidate | Not produced; hash `null` |

No candidate-only frame pruning or byte transformation ran. Pruner, frame-audit and other shared source/dependency pins are preparation lineage only. There is no CP/opcode/nonframe preservation claim about an adapted output, no original body/frame copying and no ASM `COMPUTE_FRAMES` or `COMPUTE_MAXS` use.

## Preservation, actual receipts and final inventory

There are **10 native receipts**: **1 target compilation**, **3 static disassemblies** and **6 toolchain version calls**. There are **0 verifier calls**, **0 helper-tool compilations** and **0 frame transformations**. The compiler failure is retained and uncredited. A helper readback assertion also failed because it expected dots where javap prints slashes in the retention descriptor. Its original script and saved native outputs remain intact; `finalize.cjs` verified those already-completed outputs with the correct descriptor, without repeating javap or the compiler. `recovery-log.json` and `wrapper-commands.json` preserve this distinction.

Final review rechecked **120 recorded input pins**, with no changes. The initial orientation reads preceded first pins; current hashes do not retroactively prove historical execution timing. Preservation checks cover recorded inputs, not unrelated concurrent workspace files. Every Task52 write uses the authorized owned destinations; no old worker script was executed and no shared output was overwritten.

`commands.json` indexes every actual native receipt. `result.json` gives the exact 0 recommendation, complete original closure, explicit null output hashes, source/argument/tool/dependency lineage and limitations. `inventory.json` hashes every file in both owned output roots **excluding only itself**; it also records directories, including the empty compiler destination. `seal-checks.json` records final readback. Inventory integrity does not imply recovery or structural acceptance.

## Qualified recommendation

**0 ordinary + 0 adapted; no new recovered identity or complete recovered source unit.** The new evidence is an exact compiler blocker, not parse-only recovery. Whole-client readiness remains **UNKNOWN**.

Any later separately authorized attempt should preserve this failed trial, use a distinct trial only after identifying a faithful source/compiler lowering that preserves the original empty Exceptions/handler structure, then require both unchanged complete-scope verifiers. Re-running the identical compiler command merely to recover its saved diagnostics is unnecessary.
