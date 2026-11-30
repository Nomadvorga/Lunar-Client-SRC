# w45 bounded roundtrip handoff

## Result

Three explicitly claimed raw interface source units compiled successfully under the w45 reservation snapshot. The unchanged RecoveredClassVerifier report shows **3 selected / 3 matched / 0 mismatched / 0 original-missing / 0 unresolved / 0 errors**. This is a bounded structural match only; it is not an admission or whole-JAR parity claim. No target class was loaded or executed.

## Exact scope

| Source | Exact class entry | Result |
| --- | --- | --- |
| com/lunarclient/websocket/cosmetic/v2/DeleteOutfitResponseOrBuilder.java | com/lunarclient/websocket/cosmetic/v2/DeleteOutfitResponseOrBuilder.class | MATCH |
| com/lunarclient/websocket/cosmetic/v2/FavoriteCosmeticResponseOrBuilder.java | com/lunarclient/websocket/cosmetic/v2/FavoriteCosmeticResponseOrBuilder.class | MATCH |
| com/lunarclient/websocket/cosmetic/v2/UnfavoriteCosmeticRequestOrBuilder.java | com/lunarclient/websocket/cosmetic/v2/UnfavoriteCosmeticRequestOrBuilder.class | MATCH |

The exact three unmodified files are carried in this candidate source tree. The source byte lengths and SHA-256 values are in `evidence/input-snapshot.json`; the original raw-source bytes were checked against the assigned shard pins before compilation. The complete generated closure is exactly the three listed top-level classes; no nested classfiles were emitted.

## Compiler and dependencies

The actual compiler was javac 25.0.4 (launcher SHA-256 a41dbdf0740275e6941129959bb3f95fe30244694b92d7406cb87ad66523d85c), targeting Java 8 using --release 8. The original JAR is the only classpath archive and is pinned to 6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441. Annotation processing and implicit compilation were disabled, and the source path was an empty dedicated directory. `evidence/toolchain.json` records the helper invocation, selected slot, actual toolchain paths and hashes, argv, numeric exits, dependency suppliers, and exclusions. `evidence/classpath-supplier-entries.txt` records the exact original-JAR entries available for the interface parents and referenced response/request types. No separate dependency JAR or source supplier was added.

## Preserved reports and scope limits

- `evidence/native-run/report.json` is the complete runner report, including the compiler command, generated entries, and input pins.
- `evidence/native-run/class-equivalence.json` is the full unchanged strict report, including all three result rows and the complete list of 17,429 original-only entries.
- Complete stdout/stderr logs, compiler argument file, compiler version, compiled classes, and the complete verifier class closure are preserved under `evidence/native-run/`.
- No compile or strict-verification failures occurred. The javac option warnings are preserved in `compile.log`. No failed trial or mismatch was omitted.
- `evidence/inventory.json` covers all files in this candidate subtree except the inventory file itself; `evidence/terminal-candidate.json` binds the exact scope and outcome.

The pinned snapshot contains 652 prior accepted entries. These three claims were checked as unreserved under the supplied snapshot before compilation. No shared tools or verifier sources were modified.
