# Apollo common extensions v11 retry — static zero result

## Outcome

**New ordinary: 0. New adapted: 0. New complete source units: 0.** The current admitted baseline remains **622 classes (303 ordinary, 319 adapted)**. This retry is a static eligibility/representability screen, not a successful roundtrip, a compiler failure trial, or an exhaustive proof that no future recovery is possible.

## Scope and findings

The current v11 assignment and reservation snapshot were available and hash-verified. The survey covered all **63** Java owners under `com/lunarclient/apollo/common/**`. It found **38** reserved owner roots, which remained excluded from the actual assessment, and **25** nonreserved owners. Their original nested/anonymous closure comprised **76** classfiles, archived as inspection-only bytes and hash-read back.

The 25 assessed owners fell into these static categories:

- **5** original owners whose classfiles contain type-annotation attributes that the pinned `resolved-class-structure-v1` verifier reports as unresolved/unsupported. No verifier run was substituted or claimed.
- **19** generated protobuf implementation owners in the previously evidenced checked-exception/source-representation failure family. The current source and original closures were inspected; the relevant original implementation closures lack `Exceptions` attributes. No `throws` declarations were invented and no known failure was replayed. This is a static no-retry decision, not a fresh compile result for each owner.
- **1** `ComponentOrBuilder` owner with the previously measured `Deprecated` metadata mismatch. It was not retried.
- **0** unclassified owners.

The source snapshot set is under `sources/`; exact dispositions and original closure hashes are in `source-dispositions.json` and `evidence/outside-reservation-original-closures.zip`. The archive readback verifies all **76** members. No source was changed or promoted to compiler input.

## Validation and execution

- Reservation snapshot, original JAR, current verifier, coordination instructions, official runner/compiler-worker sources, historical failure references, and all **25** nonreserved raw sources are pinned in `evidence/assessment-inputs.json`.
- Static preflight and assessment exited **0**. The assessment invocation, arguments, script copy, stdout/stderr hashes, and timestamps are retained under `evidence/processes/`.
- Source snapshot hashes checked: **25**. Original closure archive members hash checked: **76**. Historical sealed v11 predecessor files independently hash-checked: **14**.
- Official roundtrip/compiler invocations: **0**. Strict verifier invocations: **0**. Adaptations: **0**. Target/client/native executions: **0**. Active peer candidate trees inspected: **0**.
- No Git operations, downloads, delegation, shared-tool edits, guessed stubs, classfile grafting, metadata removal, flag patching, or weakened verification were performed.

## Process qualifications

The first exploratory orientation command failed with a PowerShell `ParserError`; its exact native output was not retained. A corrected orientation command completed, followed by the successful preflight. This is recorded in `evidence/setup-failure-qualification.json`.

**Reservation-boundary qualification:** the initial exploratory preflight computed source and original-closure hash/size metadata for the 38 reserved owners before filtering the displayed eligible list. This exceeded the intended exclusion boundary. Those rows remained reserved, were not copied into `sources/`, were not treated as candidates, and were not compiled or verified. The later assessment checks reservations before reading source contents or closure bytes. The exact qualification is retained at `evidence/reservation-boundary-qualification.json`; the initial inventory is preserved unchanged.

The initial sealed `apollo-common-extensions-v11` tree was not modified. Its inventory and all **14** listed members were hash-verified against the previously recorded inventory digest. Whole-client readiness remains **UNKNOWN**.

The terminal `inventory.json` enumerates every durable artifact in this retry tree except itself. Its SHA-256 is reported in the handoff summary.
The first terminal-seal script attempt exited **1** on a PowerShell boolean-token parsing error. A second bootstrap attempt exited **1** because a helper was referenced before definition; its native output and script snapshot were not retained. The corrected third attempt exited **0**. These non-target failures and the corrected transcript path are recorded in `evidence/seal-attempts.json`; the superseded inventory and invocation are retained under `evidence/processes/05-seal-metadata-repair/`.