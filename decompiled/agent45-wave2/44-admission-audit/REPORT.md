# Task 44 — admissions-016 / events-payload-v10 audit

**Disposition: QUALIFIED_PASS_WITH_DOCUMENTATION_DISCREPANCY.** The bounded admission audit passed 1,593 assertions. The candidate's complete 256-file seal and all 305 independent-review pins match their current bytes. Admission-016 adds exactly 11 unique identities, classified as 5 ordinary and 6 adapted, in two complete source-owner closures. One nonblocking digest typo exists in the sealed review's prose; its underlying machine-readable evidence is consistent.

The authoritative successful measurements are `attempt-02/measurements.json`. Every one of the 313 distinct rehashed repository paths is recorded with its exact byte count and SHA-256 in `attempt-02/checked-hashes.json`. Per-class original, raw, restored and selected hashes are in `checks.closures.originalAndSelectedEmissionHashes` in the successful measurements.

## Admission boundary and actual current total

- Rehashed admission-015 to `0e0124eeeefe21e0a7af4bd14e2330f67db9cf079f050f861605284e3988c45b` (3,945 bytes), exactly matching admission-016's predecessor reference.
- Rehashed the contribution manifest to `9fd7a821ecf525408990a4c732768a7bd068c3fc14e2b08529baac8b86e515ea` (41,348 bytes), exactly matching admission-016.
- Independently counted 11 manifest rows, 11 distinct identities, 5 ordinary, 6 adapted and 2 owners; the declared contribution counters agree.
- The hashed predecessor records 326 ordinary + 326 adapted = 652. The checked append gives **331 ordinary + 332 adapted = 663**, exactly matching admission-016. Directory inspection confirms admission-016 is the terminal numbered admission currently present.
- The 11 events identities have zero overlap with the 17 identities in the intervening admission-015 contribution, whose referenced manifest hash also matches.

This task did not reconstruct admissions-001 through 015 or independently establish the entire 652-identity prior set. That work belongs to Task42. The checked 663 total is the actual terminal record and a verified immediate-append calculation, not a new whole-chain disjointness certification. The older review's 635 baseline / 646 projection is historical text from its admission-014 cutoff; it is not the current admitted total.

## Seal and review integrity

The existing `VerifyRecoverySeal.cjs` was reused read-only with the candidate's explicit two owned paths. It confirmed **256 files, 35,126,721 bytes**, with no missing, extra, size-mismatched or hash-mismatched files. The inventory itself hashes to `94e717e37774f817ec2d6bf839eb66e9a3993e69d556518d8dcc64bbedb5c9e2`.

All **305 distinct paths** in the pinned independent-review manifest were rehashed successfully, including the original JAR. Every candidate seal row is included among those review pins. The admission's two review references also match their exact hashes and byte counts.

## Complete owners and original/emitted identities

The existing candidate ZIP/metadata reader was reused only for static data inspection. The original JAR contains 17,432 class entries and hashes to the correct digest shown below. The two closure roots are:

1. Ordinary, 5 classes: `com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO`
2. Adapted, 6 classes: `com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CRHICOOOCRHRIIHHOHHCRHICHIHROC`

Original `NestMembers` and owned `InnerClasses` metadata were traversed, and those closures were cross-checked against every owner-prefixed original ZIP member. The resulting disjoint 5- and 6-class sets exactly equal the manifest owner closures and union to all 11 accepted identities. Both H3 archives contain exactly those 11 entries. Member CRC/size/digests, class internal names, original member hashes, selected candidate hashes and strict-report row bindings all check out. Both raw and restored owner metadata preserve the original ordered `NestMembers` and `InnerClasses` tuples.

All current source/compiler-input hashes match. The ordinary source and compiler input are byte-identical. A separate read-only textual comparison inverted exactly eight recorded namespace tokens in the adapted H3 compiler input and reproduced its complete H3 source; the ordinary comparison required zero tokens. No source-order repair or namespace adapter tool was rerun.

## Namespace and saved structural qualification

| Stage | Selected | MATCH | MISMATCH | UNRESOLVED | Saved strict exit |
| --- | ---: | ---: | ---: | ---: | ---: |
| H1 raw | 0 | 0 | 0 | 0 | 1 |
| H2 raw | 11 | 4 | 7 | 0 | 1 |
| H2 restored | 11 | 9 | 2 | 0 | 1 |
| H3 raw | 11 | 5 | 6 | 0 | 1 |
| H3 restored | 11 | 11 | 0 | 0 | 0 |

Saved compiler receipts preserve H1 exit 1, H2 exit 0 and H3 exit 0. The H3 namespace tool receipt records exit 0. The saved compiler command lists the two complete H3 compiler-input source files, uses JDK 17 with `--release 17`, and retains its exact options in the successful measurements. These are historical receipts, not newly executed compilation or comparison results.

Every ordinary accepted row selects its passing H3 **raw** archive member. Every adapted accepted row selects its passing H3 **restored** archive member. Raw adapted metadata contains temporary compiler namespace references; original and restored metadata contain none of the configured temporary names. Restored field/method declaration identities match the original for all 11 classes.

The saved adapter audit binds all 11 raw/restored input/output digests, records **15 type-map visits and 11 byte-changed classes**, and retains inverse-forward canonical identities and no flag changes. All five ordinary outputs were also reserialized and have restored hashes different from their accepted raw hashes. Therefore the complete restored 11/11 strict result must not be used as a claim that those ordinary selected raw bytes equal the restored bytes. The admission preserves this distinction correctly.

## Discrepancy

`decompiled/roundtrip-candidates/review-events-payload-v10-independent/AUDIT.md:21` prints this **63-character** purported JAR digest:

```text
6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd6071816a3a87ceb84e441
```

The actual rehashed JAR and its machine-readable pins, accepted rows and H3 strict reports agree on the correct **64-character** digest:

```text
6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441
```

This is a nonblocking prose typo, not an archive or pin mismatch. The pinned review was left unchanged. A coordinator may cite this report as an external erratum without altering the sealed evidence.

## Exact checked hashes

| Input | SHA-256 |
| --- | --- |
| admission-016 | `06f504203e1337499b140a8fcb1720fe2086888f4fc1ef6aeb5ac00307642d90` |
| admission-015 | `0e0124eeeefe21e0a7af4bd14e2330f67db9cf079f050f861605284e3988c45b` |
| events accepted manifest | `9fd7a821ecf525408990a4c732768a7bd068c3fc14e2b08529baac8b86e515ea` |
| events inventory | `94e717e37774f817ec2d6bf839eb66e9a3993e69d556518d8dcc64bbedb5c9e2` |
| review AUDIT.md | `e0d50cef4f103c8398d97eeffb286ed5fb9425a5d59a0f1daba1cd2d0e4abccc` |
| review pins.json | `7811e12d03d7cbebc520b29c97a0e1214f5da6738e7f5325777063a45e3f910c` |
| original JAR | `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441` |
| H3 raw archive | `dfff608d31c953a6d74dda172652d682cd5c2b2b78fd21fa11fe8c0b792d0429` |
| H3 restored archive | `be5236146ca705760c4535457d3de481ed283ca2fbb8d650e359d4cbb9a99f72` |
| H3 raw strict report | `59911642e18af8194ad3790c3473fd8599f7b7cda0113018f64b924700dd691c` |
| H3 restored strict report | `326a176042b6f8599e55b35b35a8cea73a9660bff082ef8d1ce46b61dd5cff30` |

Successful output hashes: `attempt-02/measurements.json` = `79dece819098502724b49fb7ef75bea2d0b6156217622d82a4ced49e2a399411`; `attempt-02/checked-hashes.json` = `37f1c498cf2dbeef5ab2aac00f907a1f30e2037bef517a0f896172a2fdc03fe2`.

## Execution record and limits

The principal command, run from the repository root, was `node decompiled/agent45-wave2/44-admission-audit/audit.cjs`. Its first run exited 1 after 1,515 completed assertions because this audit wrapper passed a JSONL string to a parser requiring bytes. The error was corrected in the owned wrapper. The first attempt's root `measurements.json` and `checked-hashes.json` remain preserved. The corrected command exited 0 and wrote separate successful `attempt-02` outputs. Additional Node stdin commands only inspected input summaries, compared complete H3 namespace source text and read back/hash-checked owned output files; no compiler, verifier or adapter process was started.

New proof obtained: current seal completeness and file integrity, immediate predecessor/contribution hash binding, manifest counts, complete original/emitted owner identity closures, selected-byte-to-saved-MATCH bindings, and current source/compiler namespace binding. No new structural oracle measurement, historical timing proof or runtime proof was obtained. Late first-read protection and missing separate Node helper-wrapper numeric exits remain qualified. Structural equality does not prove original source-text identity, JVM verification, behavioral equivalence, standalone buildability or whole-client readiness. Whole-client readiness remains **UNKNOWN**.

Exact created/changed files, all under the owned directory: `audit.cjs`, `checked-hashes.json`, `measurements.json`, `attempt-02/checked-hashes.json`, `attempt-02/measurements.json`, `REPORT.md`, and `result.json`. No candidate, admission or shared evidence file was written. No nested agents, network access or target execution occurred.

Next action: combine this bounded qualified pass with Task42's full ledger reconstruction, retaining the review typo erratum and all existing namespace, historical and readiness qualifications.
