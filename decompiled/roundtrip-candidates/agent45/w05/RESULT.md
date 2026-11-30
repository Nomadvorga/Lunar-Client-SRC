# w05 round-trip candidates

Three complete, single-class source units compiled from the exact pinned raw-source bytes and matched under the unchanged strict structural verifier using Temurin JDK 8.0.492. Each successful strict report selects exactly one class, reports one match, zero mismatches, zero unresolved entries and zero verifier errors. This is not whole-client parity or a claim that every original class was recovered.

| Original class entry | Source bytes | Successful emitted SHA-256 | Strict result |
| --- | ---: | --- | --- |
| `com/lunarclient/common/v1/InboundSinglePlayerOrBuilder.class` | 195 | 13a6915d478656db565da88efbdd45b180d0275b116e0cdcb4bc535f6f212b0d | MATCH |
| `com/lunarclient/apollo/waypoint/v1/RemoveWaypointMessageOrBuilder.class` | 313 | 7bd901278204427b7138c94ca741d3efdc31687df69f2a7d78d4539bdaa8f1e4 | MATCH |
| `com/lunarclient/websocket/cosmetic/v2/BiomeTemperatureConditionOrBuilder.class` | 391 | f390bed84abaa195f207387ecc473eca970e288cd8c05c82f93344c5d5c36bdc | MATCH |

## Trials and evidence

Each unit also has a preserved Temurin JDK 17.0.19 compile and full strict report. Those reports are failures solely because the emitted class version is 61 while the original is 52; no source changes were made between trials. Both compiler generations used `-verbose -proc:none -classpath lunar-original.jar` with the one exact source file for the unit. The Java 8 trial output and JDK 17 failed-trial output are both retained. Invocation argument arrays, executable hashes, compiler logs, numeric exits, class bytes, and the full strict JSON reports (including the complete original-only list) are included under `evidence/` and `trials/`.

The three owner roots were claimed before compilation. The original owner-entry list and each successful emitted closure contain exactly the single listed top-level class; there are no nested classes. Full compiler logs record JDK/JAR class suppliers and excluded source compilation. Annotation processing was disabled; no targets were run. The JAR and verifier hashes are pinned in `provenance.json`.

`inventory.json` is the self-excluding SHA-256 seal over every other file in this candidate directory.
