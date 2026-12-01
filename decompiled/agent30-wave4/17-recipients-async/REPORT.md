# Wave4 Task17 — recipients / async

## Result

**Qualified complete source owners: 0.** This is a bounded zero-result for the
two requested package groups. No owner is recommended for admission.

The bounded inventory contains five original owners:

| Owner | Original closure | Eligibility/disposition | Task result |
| --- | ---: | --- | --- |
| `com/lunarclient/apollo/recipients/Recipients` | 1 | Excluded by the current admission/reservation baseline | Not attempted |
| `com/lunarclient/apollo/recipients/ForwardingRecipients` | 1 | Carried prior owner with a saved failure; one bounded retry was allowed because the retry hypothesis changed the compiler/JDK environment | Rejected: both verifier gates mismatch |
| `com/lunarclient/apollo/async/Handler` | 1 | Excluded by the current admission/reservation baseline | Not attempted |
| `com/lunarclient/apollo/async/Future` | 1 | Excluded by the current admission/reservation baseline | Not attempted |
| `com/lunarclient/apollo/async/future/UncertainFuture` | 1 | Excluded by the current admission/reservation baseline | Not attempted |

The nested `UncertainFuture` owner is included in the async inventory. No
additional owner outside these package groups was selected.

## Eligibility and reservation evidence

The pinned current admission chain is `decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-021.json`, whose current union is 705. The copied gate inputs preserve the exact records used for this task:

- `evidence/inputs/admissions-021.json`
- `evidence/inputs/reservation-owner-gate.json`
- `evidence/inputs/reserved-inputs.json`
- `evidence/inputs/apollo-api-v9-novelty-gate.json`

The gate identifies `Recipients`, `Handler`, `Future`, and `UncertainFuture` as
accepted/reserved or baseline-excluded. It identifies `ForwardingRecipients`
as `CARRY_PRIOR_OWNER_NO_RETRY` / a prior saved failure, with no current
reservation. The task therefore performed only the bounded retry for that
owner and did not repeat the four excluded owners.

## Bounded retry

The unchanged CFR source was compiled in isolation with an empty sourcepath,
`-proc:none`, `-implicit:none`, UTF-8 encoding, Java 8 source/target, and the
original JAR as the only classpath dependency. Both JDK 8 and JDK 21 `javac`
were tried. Each compilation exited 0 and emitted exactly one owner class.

The concrete retry hypothesis came from the saved Apollo public-batch attempt:
the same raw source was compiled by JDK 8 and mismatched only at the original
`StackMapTable` fact. The retry changed the compiler to JDK 21 while holding the
Java 8 target and isolated inputs fixed. The hypothesis was not supported: JDK
21 emitted a different class digest, but the same structural fact still
mismatched. The previous measured trial is preserved in
`evidence/inputs/apollo-public-v2-trial-evidence.json` and
`evidence/inputs/apollo-public-v2-strict-trial.json`.

The retry did not qualify. Both unchanged verifier sources were run against
both emitted variants, for four negative controls in total:

- current verifier + JDK 8 output: selected 1, matched 0, mismatched 1
- current verifier + JDK 21 output: selected 1, matched 0, mismatched 1
- historical verifier + JDK 8 output: selected 1, matched 0, mismatched 1
- historical verifier + JDK 21 output: selected 1, matched 0, mismatched 1

Every report has `original_missing: 0`, `unresolved: 0`, and no verifier
errors. The retained mismatch is the `forEach(Consumer)` method's
`StackMapTable`. The original class digest is
`144a0c1e5d829d82cceca27f923181500c038aeb476936ec347cc54b62c87529`; the
JDK 8 and JDK 21 emitted digests are respectively
`8b0b0b75ba4f4ec4dc0e1ef317c79bd9a995c20362ed7ee72e7254a303249bd6` and
`8cdbce09eba6a28cf1d728bba813751bcb8c1ea09c8666a955e4c8a315450fdb`.

The complete original owner closure and all command/verifier receipts are
retained under `evidence/original`, `evidence/commands`, and
`evidence/strict`. The rejected retry record is under `evidence/rejected`.

## Provenance and limits

- Original archive: `lunar-original.jar`, SHA-256
  `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.
- Source: unchanged task copy of
  `decompiled/render-complete/raw/com/lunarclient/apollo/recipients/ForwardingRecipients.java`;
  SHA-256 `87f436f2edf20910ad5a100cc314d3b3aad7763ea634b0af4b99209bdc491451`.
- Current verifier source SHA-256:
  `89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87`.
- Historical verifier source SHA-256:
  `cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`.
- Compiler versions: JDK 8 `javac 1.8.0_492` and JDK 21 `javac 21.0.11`;
  executable hashes, supplier details, the JDK 21 verifier runtime hash, and
  the exact dependency/sourcepath provenance are recorded in
  `evidence/compiler-provenance.json`. The unchanged verifiers were launched
  with JDK 21 `java 21.0.11`.
- Classpath dependency was the original JAR only; sourcepath was the task-owned
  empty directory. No dependency installation, network access, target/client
  execution, class initialization, or native execution was used.

This report is a bounded structural-recovery result. It does not claim source
text identity, byte identity, runtime parity, JVM-wide verification, or
whole-client readiness. The coordinator must perform any later admission
review; this task does not modify admissions or shared tools.

## Sealed artifacts

- Task inventory: `inventory.json`
- Build inventory: `fabric-mod/build/agent30-wave4/17-recipients-async/build-inventory.json`
- Machine-readable result: `result.json`

The unchanged `VerifyRecoverySeal.cjs` completed
`INTEGRITY_AND_COMPLETENESS_PASS` for both inventories. The final task seal
contains 55 files / 8,269,945 bytes with inventory SHA-256
`38a737017bb8e2edde54f4e6b94240bc14f275744ff2c397184a84e3f5fa35e7`; the
build seal contains 2 files / 1,911 bytes with inventory SHA-256
`acf49b8a57e27adbd3d10cf50ebccdbc31a459187596384b67fb4461847d1ad5`.
The seal command output was retained outside the task-owned tree to avoid a
self-referential inventory entry.
