# Wave4 Task 14 — PayNow/Tebex

Status: **QUALIFIED_COMPLETE_OWNER_RECOVERY_PENDING_COORDINATOR_ADMISSION**.

Recovered two disjoint singleton OrBuilder owners from the bounded Apollo PayNow and Tebex API scopes. Eligibility was checked against admissions-021 (705 identities), the retained admission chain, pending/proposal entries and historical reservation roots; selected-entry and selected-owner overlaps were empty.

## Selected owners

- `com/lunarclient/apollo/paynow/v1/OpenPayNowEmbeddedCheckoutMessageOrBuilder`
- `com/lunarclient/apollo/tebex/v1/OpenTebexEmbeddedCheckoutMessageOrBuilder`

Each owner has a complete singleton original-JAR closure and a complete singleton emitted closure. Existing CFR raw/readable source copies were unchanged; source hashes and original class hashes are retained. Genuine protobuf dependency classes were extracted into a task-owned supplier with the selected entries excluded. The original JAR was not on the compiler classpath and sourcepath was empty.

## Gates

- Actual JDK 17 javac compilation, --release 8 -proc:none -implicit:none -g:none, exit **0**, exactly two emitted classes.
- Current unchanged verifier: **selected=2 matched=2 mismatched=0 unresolved=0**, exit **0**.
- Historical unchanged verifier: **selected=2 matched=2 mismatched=0 unresolved=0**, exit **0**.
- Negative controls were run against both unchanged verifiers and rejected (exits 1 and 1).

Exact selected entries, source/original/output hashes, closure provenance, dependency provenance, command receipts/logs, strict reports and rejected controls are retained under this task tree. inventory.json excludes only itself.

No shared source, tool, dispatch, admission, sealed work, client, target, native code, network, service, installation or nested agent was used or modified. Runtime behavior and whole-client readiness remain unknown.
