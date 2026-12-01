# Task 13 — World/render API batch

## Outcome

Five complete, disjoint one-class API helper units pass the unchanged strict structural verifier:

- `com/lunarclient/apollo/beam/v1/ResetBeaconBeamsMessageOrBuilder`
- `com/lunarclient/apollo/border/v1/ResetBordersMessageOrBuilder`
- `com/lunarclient/apollo/hologram/v1/ResetHologramsMessageOrBuilder`
- `com/lunarclient/apollo/nametag/v1/ResetNametagsMessageOrBuilder`
- `com/lunarclient/apollo/vignette/v1/ResetVignetteMessageOrBuilder`

Each is a single `.class` source closure with no nested classes. The final source files are exact readable/raw copies. The current status is a five-identity adapted-source proposal; the shared admission ledger was not edited.

## Verification and provenance

- Admission head: `admissions-020.json` (336 ordinary + 346 adapted = 682).
- Reconstructed identity and reservation check: `evidence/identity-ledger-final.json` (682 identities; zero candidate overlap).
- Original class extraction and hashes: `evidence/original-protocol-closure.json`.
- Original-JAR `javap -private -s -v` output and command receipt: `evidence/javap-final-protocol-command-r2.json` and `evidence/javap/`.
- Source hashes and readable/raw equality: `evidence/source-inventory-final.json`.
- JDK 17 and JDK 21 both compiled the five exact final sources with `--release 8` (exit 0); see the `javac-jdk*-final-protocol-release8.json` receipts.
- Unchanged strict verifier: 5/5 MATCH, 0 mismatch, 0 unresolved on each JDK; see `evidence/strict-jdk17-final-protocol-release8.json` and `evidence/strict-jdk21-final-protocol-release8.json` with command receipts.

## Rejected candidate evidence retained

The earlier Beam/Border/Hologram/Nametag/Waypoint model trial was not carried into the final result: four owners overlap the frozen baseline, while Border is unresolved by the unchanged verifier because of its type-annotation attribute. A second annotated-model probe was also excluded (8/10 unresolved). A module-implementation probe was not qualified because CFR-rendered protobuf builder method names do not resolve against the original JAR API. All sources, outputs, failed attempts and diagnostics remain in this task directory; see `result.json` for the exact evidence pointers.

## Limitations

The strict result establishes structural equality only for the five selected class entries under `resolved-class-structure-v1`. It does not prove original source text, byte-for-byte classfile identity, runtime behavior, complete dependencies, module completion, or whole-client readiness. Original JAR use was read-only for static inspection and compilation; target/client code was not run. Coordinator admission remains pending.

`result.json` is the machine-readable status. `inventory.json` lists all task-owned files except itself.
