# Agent45 w02 round-trip handoff

## Scope and pins

- Worktree: `C:\Users\PC\AppData\Local\Temp\opencode\Lunar-client-crack-45` only.
- Reservation snapshot: 652 admitted entries; snapshot SHA-256 `af37d322c8a5b8e2261497c0d062dde77fb491685804393e9dd592e066bee288`.
- Original JAR: `lunar-original.jar`, SHA-256 `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.
- Unchanged strict verifier: SHA-256 `89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87`; policy `resolved-class-structure-v1`.
- Shard is pinned by `agent45-control.cjs list w02`. Compiler: `javac 25.0.4`, invoked via the bounded `agent45-control.cjs run w02` helper (slot 1/4); compiler launcher SHA-256 `a41dbdf0740275e6941129959bb3f95fe30244694b92d7406cb87ad66523d85c`.
- Each batch compiled one exact shard source at Java release 8, with `lunar-original.jar` as the sole classpath entry, annotation processing and implicit compilation disabled, and no source edits or classfile rewriting. Full manifests, reports, logs, exact source copies, and all generated files are retained in the corresponding unit's `evidence/` directory.

## Results

| Source owner / batch | Source SHA-256 | Compile exit | Verifier exit | Strict result |
| --- | --- | ---: | ---: | --- |
| `com/lunarclient/apollo/evnt/v1/OpenGuiMessageOrBuilder.class` / `w02-open-gui-contract` | `c586f20920052360d1b8f228f1c51c3bec4285f48ebfd2abe09e1095a2a11027` | 0 | 0 | `STRUCTURAL_MATCH`; selected 1, matched 1, mismatched 0, original_missing 0, unresolved 0, errors empty. |
| `com/lunarclient/apollo/beam/v1/RemoveBeaconBeamMessageOrBuilder.class` / `w02-remove-beacon-contract` | `61d203a99272579d644db934246066e6f46877e2e74ef72535485e053863b8f9` | 0 | 0 | `STRUCTURAL_MATCH`; selected 1, matched 1, mismatched 0, original_missing 0, unresolved 0, errors empty. |
| `com/lunarclient/apollo/stats/ApolloStats.class` / `w02-apollo-stats-contract` | `e6a0a6b14a6fff753b207387cc5bcfa393ee54fd93712d1bd81d04624f81753b` | 0 | 1 | `VERIFICATION_FAILED`; selected 1, matched 0, mismatched 0, original_missing 0, unresolved 1, errors empty. The unchanged verifier reports `unsupported method attribute RuntimeInvisibleTypeAnnotations`. This remains unresolved, not accepted. |

The full, unchanged verifier JSON is kept at each unit's `evidence/roundtrip/class-equivalence.json` (including results and retained original-only entries). The wrapper's complete `report.json`, compiler argv file and log, compiler-version log, verifier compile log, verifier log, and complete generated output tree are alongside it. The successful strict reports each retain the full original-only count of 17,431; a one-class selected-scope match does not establish whole-JAR parity, runtime behavior, or source-text identity.

## All controlled-run attempts and exits

Three attempted subprocess launches/runs failed before the successful runs; none is hidden:

1. Exit 1: the first helper invocation passed an unquoted Windows executable path, so process creation failed with `spawn C:\Program\Files\Eclipse\Adoptium\jdk-25.0.4.7-hotspot\bin\java.exe ENOENT`. No compiler or verifier ran.
2. Exit 1: after quoting the executable path, `OriginalRoundtrip` returned `missing or escaping path` for the initially staged manifest. No compiler or verifier ran.
3. Exit 1: the ApolloStats run compiled successfully, then the strict verifier exited 1 with the unresolved type-annotation attribute recorded above.

The three effective successful-launch commands used the helper with the same Java and javac launchers and `OriginalRoundtrip.java`, passing respectively `manifest.json` → `roundtrip`, `beam-manifest.json` → `beam-roundtrip`, and `stats-manifest.json` → `stats-roundtrip` under `fabric-mod/build/recovery-45/w02/`. All exact effective manifests and their complete run artifacts are included in this handoff's candidate evidence.

## Owned files

- `decompiled/roundtrip-candidates/agent45/w02/open-gui-message-or-builder/`
- `decompiled/roundtrip-candidates/agent45/w02/remove-beacon-beam-message-or-builder/`
- `decompiled/roundtrip-candidates/agent45/w02/apollo-stats/`
- This handoff document.

Only the two `STRUCTURAL_MATCH` units are candidate recoveries. ApolloStats is included solely as a transparent failed/unresolved trial with its complete report.
