# Preserved failed helper invocation

The first candidate snapshot process exited 2 before writing a snapshot: the
unchanged `PruneDeadFrameLocals` requires every destination below
`fabric-mod/build`, and the initial requested report destination was in durable
evidence. Its complete STARTED/COMPLETED receipt and diagnostic remain in
`commands/trial-02-candidate-snapshot.json`.

The corrected invocation uses a unique build destination and a unique receipt.
The completed helper compilation and all target compilations/oracle checks are
not replayed. Snapshot and transform reports are copied to durable evidence
after successful creation. This is an output-path correction, not a new source
compiler hypothesis or a change to the transform's safety policy.
