# Independent audit — events-payload-v10

**Audit disposition:** `RECOMMEND_ADMISSION_WITH_PRESERVED_QUALIFICATIONS`

The handoff remains **unadmitted**. This audit makes no admission-ledger change and does not modify the candidate tree. The recommendation is based on the sealed evidence and an independent reconciliation with the actual v9/v10 identity sets and admission records.

## Scope and method

This was a read-only audit. I did not run `javac`, the verifier/oracle, any transform or namespace tool, target/client code, native code, or JVM class loading. I inspected the sealed manifests, reports, receipts, archives, source/compiler-input files, original JAR members, prior reservations, and actual admission-ledger contribution manifests. ZIP members and class metadata were read byte-for-byte with a local metadata reader only.

The independent pin set is in [`pins.json`](./pins.json). It contains 305 independently rehashed paths, including all 256 files listed by the candidate terminal inventory plus the original archive, supplier inputs, prior reservation/ledger inputs, contribution manifests, and relevant tool inputs. The candidate inventory itself was rehashed independently as:

`decompiled/roundtrip-candidates/events-payload-v10/inventory.json` — SHA-256 `94e717e37774f817ec2d6bf839eb66e9a3993e69d556518d8dcc64bbedb5c9e2`

## Findings

### Accepted identities and original members

- `accepted-classes.json` contains 11 unique entries: 5 `ordinary` and 6 `adapted`, from exactly two source owners.
- The two independently recomputed original metadata closures contain 5 and 6 entries respectively. Each closure exactly matches the manifest closure; the closures are disjoint and union to all 11 accepted entries.
- `lunar-original.jar` independently hashes to `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd6071816a3a87ceb84e441`.
- Every accepted original member exists in that archive and independently hashes to the `original_class_sha256` recorded in `accepted-classes.json`.
- Both candidate class archives contain the complete 11-entry emission set and have complete readback inventories:
  - H3 raw: `h3-raw-classes.zip`, SHA-256 `dfff608d31c953a6d74dda172652d682cd5c2b2b78fd21fa11fe8c0b792d0429`.
  - H3 namespace-restored: `h3-types-classes.zip`, SHA-256 `be5236146ca705760c4535457d3de481ed283ca2fbb8d650e359d4cbb9a99f72`.
- Each accepted row's selected archive member and candidate hash independently match the corresponding archive inventory. The five ordinary rows select H3 raw members; the six adapted rows select H3 namespace-restored members. The final 11-class restored strict report is a full-scope validation artifact and is not treated as a claim that its ordinary rows have the H3-restored byte hashes selected by the manifest.

### Source and compiler-input identity

- Both H3 source files and both H3 compiler-input files exist and match their recorded hashes.
- The ordinary owner source/compiler input is byte-identical.
- The adapted owner uses the recorded H2 namespace bridge and H3 source repair. Reapplying the eight recorded H2 substitutions at their recorded offsets independently reproduced the H2 compiler-input SHA-256 `aef7f841800b5792f79a12ee277c8f090d083ad0f8feea30b06f6ef3507a9a5d`; the zero-edit ordinary row also reproduced exactly.
- Rechecking the guarded H3 source audit reproduced both source input/output hashes and all recorded block bytes. Each moved declaration block matched its recorded digest, and the recorded prefix/suffix and external-byte preservation checks were consistent.
- The saved source-identity evidence reports exact inverse checks and no identifier-token changes for the ordinary owner; the adapted owner retains the explicitly recorded namespace representation qualification.

### Compilation and structural evidence

The saved direct-child receipts and reports are internally consistent and were not replayed:

| Stage | Saved compiler/strict result | Independent reading |
| --- | --- | --- |
| H1 raw | compiler 1; strict 0 selected | Failed setup retained; not promoted |
| H2 raw | compiler 0; strict 4 MATCH / 7 MISMATCH | Raw intermediate retained |
| H2 namespace-restored | strict 9 MATCH / 2 MISMATCH | Intermediate retained |
| H3 raw | compiler 0; strict 5 MATCH / 6 MISMATCH | Five-class ordinary owner passes raw |
| H3 namespace-restored | namespace tool 0; strict 11 MATCH / 0 MISMATCH | Complete final scope pass |

The final strict report has `selected=11`, `matched=11`, `mismatched=0`, `unresolved=0`, `original_missing=0`, and no errors. Its report states that target classes were not loaded or executed and that the comparison is structural under `resolved-class-structure-v1`. The raw H3 report preserves the six adapted-owner mismatches rather than hiding them.

### Genuine suppliers and exclusions

- The inherited supplier binding in `supplier-inventory.json` matches the sealed v8 input path and SHA-256 `69621aa681eee88929cfb7dc8c17f59715664780a564e4704ff09b9ce1439c49`.
- The filtered supplier archive independently contains 7,622 members and has the recorded SHA-256 `ae0d7e1e3fe621d5fc291ddf1fe787b3744d0fdd8b04526a7dd240fc0e173e60`. Its complete candidate inventory was read back; none of the 11 target entries is present.
- Five selected implementations were actually removed from the inherited supplier view. The other six target entries were absent from that inherited view; the evidence correctly records 11 denied target identities without claiming that all 11 were removed members.
- The Lombok input contains no target entry. No selected target appears in the filtered supplier or Lombok input.

### Admission-ledger and reservation disjointness

The actual v10 append-only ledger was reconciled from `admissions-001.json` through `admissions-014.json`, following each contribution path rather than relying on running totals:

- 14 v10 admission records contain 37 contribution rows, all 37 unique.
- Candidate-vs-v10-ledger overlap: **0**.
- Candidate-vs-v9-admitted entries overlap: **0**.
- Candidate-vs-cycle-index-v8 baseline overlap: **0**.
- Candidate-vs-cycle-v9 confirmed reservations overlap: **0**.
- Candidate-vs-root pending selection/accepted manifests for the inspected v9 domains: **0** exact identity overlap.
- Candidate manifest duplicates: **0**.
- The v10 ledger chain hashes are internally consistent through admission-014. Its current total is 314 ordinary + 321 adapted = 635; the candidate's qualified 5 + 6 additions would project to 646 only if a later coordinator admission is made. No such projection is recorded as an admission here.

Some older pending-work evidence contains candidate identities in dependency views used to compile other owners. Those are dependency references, not accepted rows or reservation identities, and were not counted as collisions. The accepted/reserved identity sets themselves remain disjoint.

## Preserved qualifications and limitations

The recommendation does not erase any handoff qualification:

- H1 failed and H2/raw failures remain part of the evidence history.
- The six-class owner is adapted; the ordinary and adapted sets must remain separately classified.
- Structural equality is not a claim of original source-text identity, behavioral equivalence, runtime ABI closure, JVM verification, standalone client buildability, native/runtime readiness, or whole-client readiness. Whole-client readiness remains `UNKNOWN`.
- Current postflight input hashes are unchanged, but the candidate explicitly qualifies that some orientation/source reads preceded first script pins; they are not retrospective historical timing proof.
- Direct Node helper-wrapper numeric exits were not available; no fabricated wrapper exit status was used. The substantive JDK child receipts do expose numeric exits.
- No event-order repair rerun or target/client execution was performed by this audit.

## Recommendation

**Recommend admission as 5 ordinary + 6 adapted, with all recorded qualifications preserved.** The evidence is independently auditable for identity, complete owner closure, archive membership/hashes, source/compiler-input binding, saved structural outcomes, supplier exclusion, and ledger/reservation disjointness. The coordinator should still perform its normal append-only admission write and preserve the raw failures, adapted classification, timing qualifications, and runtime/readiness limitations above.

Audit writes stopped after this report and `pins.json`; no candidate or shared file was changed.
