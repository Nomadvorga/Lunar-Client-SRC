# w03 bounded original-name roundtrip results

This shard examined 113 hash-pinned source files and selected three previously unreserved class identities for compile-and-verify attempts. All compilation used the bounded invocation helper, the original JAR as the only declared classpath dependency, and the unchanged `resolved-class-structure-v1` verifier. No candidate source was edited, target class was executed, or class file rewritten. Results establish only selected-class structural matches, not whole-client parity or source identity.

## Strict structural matches

| Source | Exact class entry | Result | Target release |
|---|---|---:|---:|
| `com/lunarclient/apollo/glow/v1/ResetGlowEffectsMessageOrBuilder.java` | `com/lunarclient/apollo/glow/v1/ResetGlowEffectsMessageOrBuilder.class` | MATCH | 8 |
| `software/bernie/geckolib3/core/keyframe/AnimationPointQueue.java` | `software/bernie/geckolib3/core/keyframe/AnimationPointQueue.class` | MATCH | 16 |

Each match generated exactly the listed class entry, and the verifier reported `selected=1`, `matched=1`, `mismatched=0`, `unresolved=0`, with no errors. The original JAR and verifier source hashes are recorded in `decompiled/roundtrip-candidates/agent45/w03/evidence/toolchain/toolchain.json`.

## Non-match retained as evidence

`mchorse/emoticons/skin_n_bones/api/bobj/BOBJChannel.java` compiled successfully but did not match its original class. The class-version-targeted retry and a JDK 17 retry also failed strict verification; their complete reports and invocation records are retained. No source transformation was made to force a match.

## Reproducibility evidence

`decompiled/roundtrip-candidates/agent45/w03/evidence/attempts/` retains the manifests, complete runner outputs (including exact compiler arguments, logs, generated class closure, strict verifier JSON and report), and invocation metadata for all six final attempts. `evidence/toolchain/` retains the exact runner/verifier source snapshots, runner compiler output and launcher/tool hashes. `inventory.json` and `inventory-digest.sha256` seal the terminal candidate tree and this document.