# Completed v4 source bundle

The single actual freeze completed at
`fabric-mod/build/verified-source-bundle-v4-freeze-01`.

- 139 ordinary classes, preserving every exact cumulative baseline identity.
- 7 adapted classes, kept separate with explicit transformation hash chains.
- 101 byte-exact Java compilation units; 33 units own multiple selected classes.
- 261 explicitly selected payload files, including authored tools, dependencies,
  specs, historical commands, documentation and unchanged proof reports.
- 20 passed synthetic checks: the original 17 were not repeated; three additional
  adapted-chain/raw-namespace checks were run separately.
- Independent frozen-output audit PASS: 18 third-party dependency JARs examined,
  zero copied original class bytes, zero loose class files, original JAR external.
- No compilation, repeated oracle, client execution, network, Gradle, Git or
  subagent invocation. Existing source/tool/proof files were read-only inputs.
- No omissions from the requested 139 + 7 proven baseline; all remaining client
  code is explicitly incomplete/out of scope. No whole-client build claim.

## Frozen identities

Selection SHA-256:
`c293c2f4c6ff2e239bbead5efdf61ee52be6468886eaeab3f90cdd00c8dac3a7`

Actual bundle receipt SHA-256:
`15faee4643b7d6b01f7743be701bd2a9ea0420d06ee52c4632bd4588dff806ad`

Actual bundle inventory SHA-256:
`84a6d4beb72825493f2c6f3f1a0b866fac65fcaf5002513e705c54f3f7775dbd`

`freeze-result.json`, `bundle-receipt.json`, `bundle-inventory.json`,
`frozen-audit.json`, `tests-result.json` and `adapted-tests-result.json` are the
durable result receipts. The final protection file checks the pre-existing inputs
again before sealing. The terminal `final-sha256-inventory.json` includes all
owned authored files and durable evidence and every actual bundle file; only the
terminal inventory itself is excluded. Its SHA printed by `Seal-Bundle.ps1` is
the coordinator's final seal.

## Resume and provenance notes

Two incomplete read-only selection preparations were stopped before selection
or actual bundle writes: an owned selector proof-pointer correction and a
120-second command timeout. Those events have separate durable records. Completed
tests and materialization were never repeated.

The independent audit initially stopped on a PowerShell variable typing issue:
dot-sourcing the entry point had retained its typed `Selection` parameter. The
audit's local hashtable variable was renamed to `bundleManifest`. Only this owned
audit script changed; the tested materializer, frozen selection, actual bundle,
old proofs and sources did not change. The corrected read-only audit completed.

The guide is
`fabric-mod/docs/deobfuscation/roundtrip/verified-source-bundle-v4.md`.
The entry point is
`fabric-mod/tools/deobfuscation/MaterializeVerifiedSources.ps1`.
After the terminal inventory is written, stop changes. Commit and push belong to
the coordinator, using only this workstream's permitted new paths.
