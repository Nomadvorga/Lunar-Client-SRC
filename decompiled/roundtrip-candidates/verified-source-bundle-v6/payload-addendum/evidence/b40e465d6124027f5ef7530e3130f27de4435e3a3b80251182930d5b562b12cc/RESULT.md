# Workstream 2: Apollo option/common support v5

Completed November 29, 2026: **30 new ordinary MATCH identities**, **0 adapted**,
from **30 complete passing source units**. Zero overlap with the frozen 155
ordinary, 23 adapted and 92 historical-holder identities. No whole-client or
runtime equivalence claim.

Final manifest:
`fabric-mod/tools/deobfuscation/roundtrip-batches/apollo-options-v5.json`

Manifest SHA256:
`68d2a210957d67fdb86c815c426438845c10ba9ac072a43cda1c51029e4b6d3a`

Final unchanged strict result:

```text
selected=30 matched=30 mismatched=0 original_missing=0 unresolved=0 original_only=17402 errors=0 selected_scope=MATCH
```

Exact accepted entries and both original/recompiled SHA256 values:
`evidence/accepted-entries.json` and `evidence/evidence.json` under this directory.
The exact entries are also listed in
`fabric-mod/docs/deobfuscation/roundtrip/apollo-options-v5.md`.

The accepted units comprise 10 common descriptor holders, 18 common accessor
contracts, `common/icon/Icon` and `util/ConfigTarget`. Referenced generated
message implementations and protobuf classes remain original dependencies.
All 31 selected sources remain byte-identical to their raw decompilations;
there were no source repairs or candidate-only adaptations.

One exploratory compiler experiment and one final registered subset were run:

| Trial | Compiler | Runner | Strict | Selected | MATCH | MISMATCH | UNRESOLVED |
| --- | ---: | ---: | ---: | ---: | ---: | ---: | ---: |
| raw-support | 0 | 1 | 1 | 31 | 30 | 1 | 0 |
| registered | 0 | 0 | 0 | 30 | 30 | 0 | 0 |

Complete selected failure:

```text
com/lunarclient/apollo/common/v1/ComponentOrBuilder.class
MISMATCH: class/Deprecated original=<absent>, recompiled=true
original SHA256 255a9aad2382aa99fbb7a95e33bbedaffc88b5c33c4c778255f50a199c0c969b
recompiled SHA256 8d470d54fd00824958797c7b6c38ff1f90c154699ee326539ebe74e9bd043161
```

The failed whole source and annotation are retained, and it was not retried.
No unchanged prior annotation-only or completed math failure was replayed.
The shared limit was three new exploratory compiler experiments plus one new
registered passing subset; usage was one plus one. Every invocation has its
command, arguments, log and exit codes preserved in `evidence/`.

All **61 emitted class observations** and both full strict reports were saved
in durable ZIP archives under `evidence/trials/`, including the excluded class.
`evidence/archive-readback.json` checks every archived class byte hash and the
full-versus-compact reports. No sibling or failure was dropped. No old generated
class bytes were imported. The only original class bytes read were hashed or
disassembled from the unchanged original JAR; target classes were never loaded
or executed.

`protected-hashes.json` verifies before/after stability of the main JAR, strict
oracle, ordinary runner, dependency, actual JDK8 compiler/disassembler and JDK21
launcher. Main JAR remains
`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`;
strict oracle remains
`cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`.

The terminal `inventory.json` enumerates all durable owned files except itself,
including the new manifest and note, by repository-relative path, bytes and
SHA256. Its own final SHA256 is supplied in the workstream's final response.
No subsequent durable writes are required. Ignored outputs at
`fabric-mod/build/apollo-options-v5-{raw-support,registered}` are disposable and
are not represented as durable artifacts.

No Git operations, subagents, downloads, stubs, original/frame grafting,
classfile rewriting, metadata stripping, shared/old file changes, module/API
source changes or historical-holder modifications were performed.
