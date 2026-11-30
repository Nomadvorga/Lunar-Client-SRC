# Agent45 w06 structural recovery handoff

The coordinator reviewed the sealed w06 package at
`decompiled/roundtrip-candidates/agent45/w06/`. Three ordinary singleton
Apollo contract interfaces passed the saved strict structural comparison:

- `com/lunarclient/apollo/nametag/v1/ResetNametagMessageOrBuilder.class`
- `com/lunarclient/apollo/stopwatch/v1/ResetStopwatchMessageOrBuilder.class`
- `com/lunarclient/apollo/transfer/v1/TransferResponseOrBuilder.class`

Each candidate source copy is byte-identical to the corresponding pinned raw
source. The successful Java 8 compilation exited 0 and emitted exactly these
three classes; the unchanged strict verifier exited 0 with three selected
matches, no mismatches, unresolved or missing classes, and no errors. The
worker retained the initial failed compilation: Windows backslash escapes in
the first Java argument file were corrected by using forward-slash paths.
The worker inventory covers 25 files / 1,798,862 bytes; the coordinator's
normalized inventory also includes the inventory and this handoff document.

The evidence is scoped to these three classes. The original-only classes were
not verified, emitted bytes are not claimed to be byte-identical to originals,
and no target execution, runtime equivalence, complete dependency/runtime
closure, standalone client build, or whole-client readiness is established.
Whole-client readiness remains UNKNOWN.
