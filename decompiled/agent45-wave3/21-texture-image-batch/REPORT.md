# Texture and image helper recovery report

## Outcome

**No candidate passed both unchanged strict verifier gates. No class is credited from this task.** The final result is recorded in `result.json`; exact run arguments, exit codes, and output references are in `evidence/commands.json`.

Work remained static: the original JAR was inspected and recompiled outputs were compared structurally. No target class was loaded or executed; no native/GPU code or network was used.

## Admission and source scope

`evidence/admission-reconciliation.json` reconstructs the current admission set as 336 ordinary plus 346 adapted identities (682 total) and records an exact match to the pinned admission-head identity file. Five unadmitted owners were attempted. The alpha-normalization owner was already admitted and is excluded from credit.

## Candidate outcomes

| Candidate | Outcome |
| --- | --- |
| MIME lookup | The retained source fails compilation because `URL(String)` throws an undeclared checked exception. A separate `throws MalformedURLException` repair compiles, but adds an `Exceptions` attribute absent from the original class; current and historical verifiers both reject it. |
| Image resize | Initial compile could not resolve colliding original interface names. With lookup-only exclusions for genuine original types, compilation succeeds, but both verifiers report code/stack-map structural differences. |
| Image decoding and conversion | The decompiled primitive-array switch does not compile as `Object[]`; syntax-only repairs expose additional checked-exception and control-flow issues. The final preserved repair still fails compilation. |
| Downloaded-image helper | Initial manifest had missing local Netty paths. Genuine local Netty and Sentry JARs were then used; compilation still fails on decompiled checked-exception inconsistencies. |
| Cursor lifecycle | The corrected isolated compile emits both the owner and nested enum. The enum matches, but the outer owner differs in instructions/stack maps; both verifiers reject the closure. |

All failed attempts, source variants, compiler logs, verifier JSON, and historical-verifier outputs are retained. The previous full-batch and admitted-alpha attempts remain uncredited.

## Verification and evidence

- Original archive SHA-256: `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.
- Current verifier SHA-256: `89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87`.
- Historical verifier source SHA-256: `cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`.
- Historical verifier was compiled locally and run unchanged on each emitted candidate output (admitted alpha helper, resize, cursor, MIME repair); all four selected scopes failed.
- `evidence/inventory.json` lists every retained task file and every file in the task-owned build output subtree with size and SHA-256. Its own hash is omitted to avoid a self-reference.

## Decision

Do not admit a candidate from this batch. Retain all artifacts and diagnostics; the compile repairs and partial structural matches do not satisfy both verifier gates.
