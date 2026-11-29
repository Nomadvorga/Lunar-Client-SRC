# Events recovery cycle 5 — result event and complete registration interface

November 29, 2026. **Two new ordinary strict matches and one new adapted strict match**, all absent from the frozen 155 ordinary and 23 adapted baseline identity sets. The full dispatcher remains blocked by unavailable real `io.sentry.Hint`; it is not recompiled to repeat the known failure.

Let `E = com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO`.

| Exact new identity | Classification | Complete strict result |
| --- | --- | --- |
| `E/HRIIORRRCCIIHRRIOHOHHIHROCIOHI.class` | Ordinary result event | MATCH; 3 physical methods, 31 equal facts |
| `E/HRIIORRRCCIIHRRIOHOHHIHROCIOHI$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class` | Ordinary ALLOW/DENY/DEFAULT result enum | MATCH; 5 physical methods, 77 equal facts |
| `E/OOOIOHCCCRHHIIRHHIORRIOIRORICO.class` | Adapted complete event registration interface | MATCH; 6 physical methods, 57 equal facts |

All three have zero remaining strict differences. The ordinary manifest is `fabric-mod/tools/deobfuscation/roundtrip-batches/events-v5.json`, selecting only the complete result-event Java unit and both its emitted classes. The adapted interface is separately described by `decompiled/roundtrip-candidates/events-v5/manifests/registration-interface-distinct.json` and is not registered as an ordinary source-only success.

Both source units are exact complete copies of their readable decompiler inputs, with no source edits. Actual JDK17 javac emits two ordinary matches for the result event in one source configuration. The separate registration-interface source scope uses three configurations: first the original JAR plus real local Lombok (exit 1, no output, missing `fastutil.Pair`); then the actual local fastutil 8.5.15 archive (exit 0, one raw MISMATCH, identical lambdas merged); finally the same source/dependencies with installed compiler option `-XDdeduplicateLambdas=false` (exit 0, one raw MISMATCH, both physical helpers now emitted). There are four target compiler invocations across two source scopes, within three configurations per source scope; no extra subset compile or dispatcher compile is used.

The real installed JDK's `LambdaToMethod.java` proves the default deduplication behavior and switch. The existing generic synthetic-name mapper refuses the merged one-to-two case with `Conflicting synthetic mapping`; that failure is preserved. Once javac emits both helpers, the unchanged candidate-only `RestoreSyntheticMethodNames` maps exactly the two existing synthetic method names and typed bootstrap references, anchored in the corresponding original default methods. The masks remain `0x100a`. All-output hash pins, bijection/collision checks and candidate inverse audit pass. No method duplication, frame pass, metadata stripping or original code/frame grafting occurs. The independently rerun unchanged strict gate then accepts the complete interface.

Full original/candidate inventories and all strict facts remain in `events-v5/evidence/*-bytecode.json`. `all-selected-statuses.json` preserves both raw mismatches and their complete differences; the initial compiler failure has an explicit empty-output receipt. Four safe ZIP archives retain every nonempty selected raw/adapted class scope, with per-entry hash verification. There are 19 recorded compiler/tool/version/strict/export invocations, each recorded once with command, executable hash, stdout/stderr and exit status.

The independent local dependency scan inspected **2,786 readable archives**, finding no exact `io/sentry/Hint.class`: 1,059 workspace archives, 1,323 Gradle module-cache archives and 404 Minecraft library archives. Two invalid production-smoke self-test fixtures are separately identified by path, size and SHA; they are not counted as inspected. Concurrent v5 and ignored build output directories are excluded. This bounded negative result is not a whole-machine or nested-archive absence claim. No network, download or fabricated substitute is used.

The sealed v4 missing-Hint diagnostic is referenced by path/hash without replay. Pending-record representation and remaining full-dispatcher generation/code/frame obligations stay unresolved. No unsupported Record/type-annotation-only trial or previously accepted base/cancellable/debugging/dispatcher-phase result is repeated or counted.

Durable root: `decompiled/roundtrip-candidates/events-v5/`. Full exact identities, command stages, adaptations, external blockers and failure evidence are detailed in `RESULT.md`; baseline hashes/dedup are in `evidence/baseline-dedup.json`; protected-input before/after checks are in `protected-hashes.json`. Terminal `inventory.json` enumerates every owned durable artifact except itself, including this doc and the new manifest. Its SHA is returned to the coordinator after the last write and full hash readback. Ignored build root: `fabric-mod/build/events-v5-proof-01/`.

The main JAR stays `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`; unchanged oracle source stays `cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`. No Git, subagents, shared/old-file modifications, target class loading/execution or runtime/whole-client equivalence claims occur.
