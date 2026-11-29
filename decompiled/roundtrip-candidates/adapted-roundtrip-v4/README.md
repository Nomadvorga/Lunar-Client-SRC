# Adapted roundtrip v4 handoff

The contract and limitations are documented in
`fabric-mod/docs/deobfuscation/roundtrip/adapted-roundtrip-v4.md` from the workspace
root. Start with `evidence/handoff-report.json` and
`evidence/protected-hashes.json`, then the archived continuation `tests.json`.

The fixture was compiled once. Ten earlier checks are explicitly carried and four
checks are newly measured. No real-client trial, old v3 transformation, or old
real oracle was executed. The two shared proof adapters and strict verifier remain
unchanged; unrelated shared-workspace drift is recorded separately.

`evidence/build-full-inventory.json` hashes every generated class, including helper
and deliberately tampered negative-fixture classes. It distinguishes archived
text/spec/report bytes from binaries retained only in the measured build tree.
Historical receipt paths are preserved rather than rewritten to archive paths.

`SEAL.json` is the handoff marker. `SHA256SUMS.json` covers every authored durable
file, the two owned scripts, the contract document and the measured build tree,
excluding only itself.
The final inventory is written last. Commit and push are the coordinator's work.
