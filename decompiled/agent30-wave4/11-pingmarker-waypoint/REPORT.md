# Wave4 Task 11 — pingmarker/waypoint

Status: **QUALIFIED_COMPLETE_OWNER_RECOVERY_PENDING_COORDINATOR_ADMISSION**.

Recovered six disjoint singleton OrBuilder owners from the bounded Apollo pingmarker and waypoint v1 scopes. Eligibility was checked against admissions-021 (705 identities), the retained admission chain, pending entries and reserved owner roots; selected-entry and selected-owner overlaps were empty.

## Selected owners

- `com/lunarclient/apollo/pingmarker/v1/ResetPingMarkerTypesMessageOrBuilder`
- `com/lunarclient/apollo/pingmarker/v1/ResetPlayerPingMessageOrBuilder`
- `com/lunarclient/apollo/waypoint/v1/ResetWaypointsMessageOrBuilder`
- `com/lunarclient/apollo/pingmarker/v1/RemovePingMarkerTypeMessageOrBuilder`
- `com/lunarclient/apollo/waypoint/v1/RemoveWaypointMessageOrBuilder`
- `com/lunarclient/apollo/pingmarker/v1/SetPingMarkerTypeMessageOrBuilder`

Each owner has a complete singleton original-JAR closure and a complete singleton emitted closure. Existing CFR raw/readable source copies were unchanged; raw/readable hashes agree. Dependencies were supplied from a task-owned extraction of the original JAR with all six selected entries removed. The target original JAR was not on the compiler classpath and sourcepath was empty.

## Gates

- Actual JDK 17 javac compilation, --release 8 -proc:none -implicit:none -g:none, exit **0**, exactly six emitted classes.
- Current unchanged verifier: **see evidence/current-strict.json**; exit **0**.
- Historical unchanged verifier: **see evidence/historical-strict.json**; exit **0**.
- Negative controls were run against both unchanged verifiers and rejected (exits 1 and 1).

Exact selected entries, source/original/output hashes, closure provenance, dependency provenance, command receipts/logs, strict reports and rejected controls are retained under this task tree. inventory.json excludes only itself.

No shared source, tool, dispatch, admission, sealed work, client, target, native code, network, service, installation or nested agent was used or modified. Runtime behavior and whole-client readiness remain unknown.
