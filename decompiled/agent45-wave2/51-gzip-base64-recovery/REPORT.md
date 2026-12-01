# Task51 — GZIP/Base64 singleton recovery

**Status: PINNED_COMPILER_BLOCKER. Recommendation: 0 (0 ordinary, 0 adapted, 0 admissions).**

The one fresh, pinned raw-source trial failed with five checked IOException diagnostics and emitted no files. No recovery or equivalence proof was obtained. The target was not executed.

## Scope and baseline

`com/moonsworth/lunar/client/util/HOCHCCRHOCCRIIRHHOCHOOCRIHOIHH` is the entire selected owner-plus-$ closure: one original class, zero fields and three methods, major version 61. The complete original JAR directory was enumerated (17,432 class entries); the extracted original is evidence only and was excluded from compiler lookup.

The independently reconstructed admissions-020 baseline is **336 ordinary + 346 adapted = 682 disjoint identities**. Reconstruction starts from the v8 identity index, incorporates all ten v9 checkpoint contributions, and follows all twenty v10 hash-linked predecessors and their exact accepted manifests. The singleton has zero admission or reservation overlap. No ledger or reservation was edited. See `evidence/admissions020-disjointness.json`.

## Prior evidence and trial selection

Task41 selection 2, its source review, bounded history screen and prior-failure evidence were inspected before selecting the trial. The recorded screen covers 110 candidate metadata files and 29 compiler scopes; the referenced failed-native index contains 76 rows. No selected-source compiler trial was found in this bounded evidence. This does not establish freshness across all archives. Task41 had already identified checked I/O without declarations.

The actual new trial used javac 17.0.19 with --release 17, matching original major 61; -g:none, -proc:none and -implicit:none; an explicitly empty sourcepath; and only the genuine supplied Lombok 1.18.30 JAR on classpath. The source clone is byte-identical to the raw navigation source. No source repair, new throws declaration, helper, exception handler, dependency stub, compiler dependency view or class adaptation was applied. `commands-index.json` and `commands/raw-jdk17-compiler/receipt.json` retain actual argv, exit, stdout and stderr.

## Compiler blocker tied to original bytecode

| Method (both public static methods have descriptor `(Ljava/lang/String;)Ljava/lang/String;`) | Raw line | Original PC | Call |
| --- | ---: | ---: | --- |
| `RHHOHRCHRIOIHCHRICCRHRICIOHIIO` | 23 | 13 | `GZIPOutputStream.<init>(Ljava/io/OutputStream;)V` |
| `RHHOHRCHRIOIHCHRICCRHRICIOHIIO` | 24 | 25 | `GZIPOutputStream.write([B)V` |
| `RHHOHRCHRIOIHCHRICCRHRICIOHIIO` | 25 | 29 | `GZIPOutputStream.close()V` |
| `IROICCIOOIIIRCIRICHOOOHCHCORIC` | 31 | 21 | `GZIPInputStream.<init>(Ljava/io/InputStream;)V` |
| `IROICCIOOIIIRCIRICHOOOHCHCORIC` | 34 | 53 | `BufferedReader.readLine()Ljava/lang/String;` |

All five diagnostics are “unreported exception IOException; must be caught or declared to be thrown.” The original class parser and full javap inspection cover all three methods, including the private `()V` constructor. Every method lacks an Exceptions attribute and has an empty exception-handler table. The final byte audit independently resolves each listed invoke operand against the original constant pool. Adding `throws IOException` would add unsupported metadata; adding a wrapper/handler or extra helper would require a separately justified recovery. No compliant repair was established in this task. This is a bounded compiler blocker, not a proof that every possible approach is impossible.

## Dependency and strict-gate provenance

The original has 19 external typed owners: 18 platform owners and the supplied `lombok/Generated`. The actual compiler verbose log witnesses every dependency from the pinned installed JDK17 image or genuine supplied JAR, with only one nonplatform load (the annotation). The original JAR and extracted target evidence are absent from the compiler classpath, and no selected original implementation was loaded. Dependencies earn zero recovery or admission credit. See `evidence/compiler-inputs.json` and `evidence/actual-lookup-audit.json`.

Both required verifier sources retain their specified hashes. Neither was compiled or run because no successful candidate exists; required scope remains the complete singleton and actual eligible scope is empty. No selected/matched counts or verifier exits are fabricated. No adaptation or frame pruning occurred, so candidate CP/opcode/non-frame preservation auditing is inapplicable. Original bytecode was used only as static evidence. MATCH and admission are not claimed.

## Identities

| Input/output | Bytes | SHA-256 |
| --- | ---: | --- |
| Original selected class | 1,936 | `42bf871308d05483d353f8ecce8b62960bb2e0b65ee6c5ad7844000264494b7a` |
| Raw navigation source and exact trial clone | 1,768 | `4d7d27970f2e92f00b05bf6b7e2f84de249300ea779382acff5a34fa9bc098a9` |
| Final repaired source / raw class / final candidate | — | Absent: no repair and compiler emitted zero files |
| Current unchanged verifier source | — | `89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87` |
| Historical unchanged verifier source | — | `cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991` |

## Integrity, receipts and limitations

Final recheck: **90 / 90 recorded inputs unchanged**. Existing Task48 seal passes with 242 artifacts / 241 sealed hashes and inventory SHA-256 `a519d2de1a8d1734ca4ccf3fbe271bd7585c6a508db872bac065c5f3da79b807`. Existing Task18 seal passes with 52 artifacts / 51 sealed hashes. Their controllers were never invoked. All task writes are confined to this new Task51 root; the optional build root remains absent.

Five actual native receipts are retained: original javap (0), JDK17 javac version (0), JDK21 java version (0), platform javap declarations (0), and the only selected-source compiler trial (1). The initial javap child completed successfully, but its inline wrapper failed while copying stdout to a not-yet-created evidence directory. The retained stdout was materialized after creating that directory; the child was not rerun. Later native invocations retain exact controller snapshots. Initial inline controller text and initial javap timestamps are not fully archived. A read-only finalization lookup initially requested Task18 inventory.json; its actual seal is SHA256SUMS. This did not modify prior work.

Initial orientation reads precede the first scripted pins and are disclosed in `evidence-input-pins.json`; pre-read pinning is not claimed. There is no workspace-wide start/end snapshot: integrity claims are bounded to recorded inputs and existing seals. No network, installation, Git mutation, private-profile access, nested agents, target/client/native-library execution or service launch occurred. Runtime behavior, full JVM type-flow, equivalence and whole-client readiness remain unproven.

`result.json` contains the exact changed-file set; `changed-files.txt` repeats it. `inventory.json` hashes every Task51 artifact except itself and records empty directories separately. The seal is verified by read-only `node .../verify-final.cjs`; no Task51 controller should be rerun to write after sealing.

## Next action

Defer this singleton until a bytecode-grounded source/compiler approach can address checked exceptions while preserving the original member closure, Exceptions attributes and handler tables. Do not repeat this raw trial or invent throws metadata.
