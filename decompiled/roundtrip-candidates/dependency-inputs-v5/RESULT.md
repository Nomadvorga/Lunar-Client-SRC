# Dependency inputs v5 result

All five exact v4 MISSING names have genuine local byte suppliers. This is
additional input evidence; the sealed v4 result is unchanged. No client source
was compiled, recovered or accepted in this workstream. New ordinary MATCH
entries: **0**. New adapted MATCH entries: **0**. Selected strict failures:
**none, because no strict scope was invoked**.

The primary machine catalog is `local-supplier-catalog.json`. It records exact
base entries, archive/class SHA-256 pins, portable local path templates,
alternative providers, explicit selection policy and observed collisions.
`supplier-catalog.json` retains the full initial header/member observations;
`closure-assessment.json` contains supplier-group and depth-one closure joins.

## Exact suppliers and version implications

| Exact missing owner | Local result |
| --- | --- |
| `com/mojang/authlib/minecraft/MinecraftSessionService` | 14 paths, six archive hashes, two class hashes. Existing workspace authlib 6.0.57 is one concrete supplier. |
| `com/mojang/authlib/properties/PropertyMap` | 16 paths, seven archive hashes, two class hashes. Existing workspace authlib 6.0.57 supplies the same exact name. |
| `com/moonsworth/lunar/ichor/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO` | One exact hit: downloaded standalone Genesis runtime, class major 61. |
| `io/sentry/Attachment` | Four distinct local archive hashes, identical target class bytes in all four, major 52. |
| `io/sentry/Hint` | Four distinct local archive hashes, identical target class bytes in all four, major 52. |

Concrete existing paths and pins:

- `${WORKSPACE}/fabric-mod/tools/production-smoke/libraries/com/mojang/authlib/6.0.57/authlib-6.0.57.jar`:
  archive `e40ec0926a408aa05faf902f05dcde7e5f6255f6eeeb17f1e7ffb68b369d809a`.
  Session class `9fc430f092efd1f0ad73924b06cbfbab3220921f808a198702d29ec92682ab70`;
  PropertyMap `8613e96fe96c730b7fb5189bfb7dc2ce90c45eb1931527fbc1ac393ad509d4b6`.
- `${USERPROFILE}/Downloads/LunarStandaloneData/runtime/genesis-0.1.0-SNAPSHOT-all.jar`:
  archive `bb49964cb7458e618545b8981a1ee6b2deb81cf44ce8d79e0ce1eb96aeda12c0`.
  Exact ichor annotation `fcd126cc6c68908356f87994467efa06fed5f8b69168a15f46a5b339ac4d7ae5`;
  Attachment `1e792d1d9a24c13b3b3f3946de110e43f6143cb3204ee8353887e303f6e2d3bf`;
  Hint `08a091fbe78fca93805689325210bc2ec44126cf23ddf5cf644e542e97ae0094`.

The selected Genesis manifest implementation version is **9.9**, while its
embedded `io.sentry.BuildConfig.VERSION_NAME` constant is **7.18.1**. The exact
BuildConfig entry is SHA-pinned in `focused-supplier-details.json`. The separate
installed Genesis containers have manifest version 9.10.1; their identical
Attachment/Hint bytes do not prove every bundled SDK class has the same version.
No ichor artifact version or original build dependency version is established.

The observed authlib paths contain versions 4.0.43, 6.0.54, 6.0.57, 6.0.58,
7.0.61, 9.0.75 and 10.0.77. Their manifest/Maven properties do not supply an
artifact version assertion, so those labels remain repository-path provenance.
Authlib 10.0.77 supplies PropertyMap but not the exact MinecraftSessionService
entry. The 4.x session interface uses GameProfile-based join/hasJoined shapes;
6.x+ uses UUID/String/ProfileResult shapes. PropertyMap has a zero-argument
constructor through the observed 6.x line and a Multimap constructor at 7.x+.
The selected bridge only names these classes in return descriptors; neither
that fact nor identical class bytes establish a globally compatible authlib ABI.

## Source closure implications

The original bridge class SHA is
`42f96dfaa571071b8823cabf4dd5004c8107ad5fedad4fa2a8458c4c42cb1642`.
Its exact `bridge$getProfileProperties` and `bridge$getSessionService` return
descriptors are retained in `referrer-members-corrected.json`. It remains a
source-recovery evidence gap. The ichor annotation's actual elements are
`value():int[]`, `min():int`, `max():int`, `inverted():boolean`, and
`onReturn():boolean`; defaults are `[]`, -1, -1, false and false. It is retained
at runtime. Its exact CLASS-retained meta-annotation
`com/moonsworth/lunar/ichor/util/RRHICHRIRRRCORIIIOICHIOIROCCRO` is present in the
same donor, class SHA
`589a1cc8825ad5d9d9960b39b528ab77b45d101aab6a9d0ec82537890bdaef2c`.
These are genuine dependency bytes, not a fabricated replacement annotation.

The original config neighbor class SHA is
`adbf87c3702861e6aab0464645cd73cfc60ca12765f88ce7f902d8945e46d37f`.
Its relevant instructions are `invokespecial Attachment.<init>(String):void`
at offset 30 and `invokestatic Hint.withAttachment(Attachment):Hint` at offset
33. Every observed Sentry supplier declares both required public member shapes.
This establishes these immediate symbolic input shapes, not source parity or
Sentry behavior.

The detailed catalog contains 49 supporting/depth-one symbolic owners and 99
archive metadata records, with 412 admitted base-entry observations across
targets and support. Every measured depth-one class/member/declared-descriptor
name has genuine local or actual-JDK bytes somewhere. PropertyMap requires
separately chosen Guava classes; existing v4 Guava 33.3.1-jre is cataloged.
Sentry JsonSerializable, ReplayRecording and ViewHierarchy are present in the
donor; authlib profile/property/exception neighbors are present in authlib.
Their recursive dependencies, generic/annotation payloads, resources and
runtime behavior are not closed. The focused ichor metadata inspection adds
only its exact meta-annotation and platform annotation references.

**Do not append the entire Genesis donor blindly to a recovery classpath.**
It includes Gson/annotation classes also present byte-identically in the original
JAR. Its embedded Guava Maven record does not supply any of the measured Guava
entries. The compact catalog retains concrete duplicate-name collisions from
this measured subset; it is not a
complete JAR collision audit. A future exact-entry dependency lookup view would
need its own owner, archive/entry hash checks and explicit adaptation record.
No such view, extraction, manifest change or sibling edit was performed here.

## Measurement, validation and correction

The single new supplier search considered **3,664 archive paths** and enumerated
**2,003,336 initial entries**: 3,650 readable ZIP archives, seven non-readable
ZIPs and seven archives above 256 MiB. Initial target/support class parse
failures: **0**; selected duplicate exact-entry and multi-release target
variants: **0**. Distinct paths with identical SHA remain aliases rather than
new artifact versions. Genesis manifests are multi-release, but none of these
five target names has a versioned alternative in the measured archives.

The Java helper's 15 checks passed, including real original parsing, real
supplier identities, corrupt magic, truncation, unsupported class version,
wrong this_class, exact absence, byte-identical duplicate ZIP entries and
multi-release paths. ZIP negative fixtures contain actual original bytes under
deliberately wrong/duplicate paths and are preserved in `fixtures/`; they are
never used as dependencies. The derived assessment passed 85 readback checks.
Additional publication checks, exact counts and assertions are in
`publication-checks.json`; final checks are in `final-validation.json`.

Code review caught an index error in the first helper's original-member export:
it inspected the member-name column as the owner column, producing empty
original typed-code-reference arrays. Supplier searches, hashes, class headers,
declared methods and closure parsing were unaffected. The measured source is
preserved at `source-snapshots/FindRecoveryDependencyInputsV5.measure-01.java`,
SHA `7ddfef5be87d63bf05b35135a48a4643bb9c4b14e6cc689dbdb0a65c094f5b02`.
The corrected helper was compiled into a separate owned build directory and
reread only the two exact original classes with `--referrers-only`.
`referrer-members-corrected.json` supersedes only those erroneous empty arrays;
the original measurement is retained and was not replayed. Derived checks
explicitly require the actual constructor and static-call descriptors.

Completed invocations and exits:

- Helper compilation 01: exit 0; one bounded measurement: exit 0.
- Corrected helper compilation 01: exit 0; two-class-only exporter: exit 0.
- Focused javap for Sentry BuildConfig, exact ichor annotation, and exact ichor
  meta-annotation: all exit 0. Javap reads bytes and does not load target classes.
- Derived assessment ran once. Compact publication attempt 01 exited 1 before
  writing catalog files: its negative check rejected an unsupported assumption
  that embedded Guava Maven metadata implied a measured Guava class collision.
  The failed source/receipt/logs are preserved. Corrected attempt 02 tests the
  observed Gson duplicates and the absence of measured Guava entries instead.
  This is data derivation only; no search or old experiment was repeated.
  Final sealing runs once; outputs/checks and command receipts are retained.
  No old fixture/compiler/
  oracle/frontier experiment was rerun.
- Setup probe `python --version` returned exit 1 because only the uninstalled
  Windows alias was present. No installation/download was attempted; actual
  tooling used the installed JDK and Node.

No compiler was run against client source, no strict oracle was invoked, and
no target class was loaded or executed. Tool compilation alone is not a client
recovery experiment. No Git, delegation, downloads or sibling writes occurred.

## Exact bounds and remaining limits

`search-receipt.json` records every selected path, root, budget, exclusion,
depth-boundary count and archive rejection. Root bounds (depth/files/archives):
workspace 16/250000/3500; Downloads 5/100000/1500; Gradle modules
8/100000/3000; Maven 10/50000/1000; Minecraft libraries 12/100000/3000;
Minecraft versions 3/10000/500; Minecraft ichor 6/10000/500; Lunar offline
6/20000/1000; Lunar ichor 6/10000/500; Lunar cache 4/10000/500; Lunar shared
5/10000/500; Lunar game-cache 4/10000/500. Maven was absent; Lunar ichor existed
but was empty. No file/archive budget was exhausted. Depth boundaries remain at one
workspace subtree, 3,889 Downloads subtrees and two Lunar game-cache subtrees.
Exclusions include build outputs, node_modules, .git, raw/full decompiler trees,
the baseline snapshot, verified source bundles, and this task's own directory.
Junction/symlink traversal is not enabled.

Archive limit: 256 MiB. Per-archive enumeration limit: 200,000 entries. Initial
global entry budget: 8,000,000. Class read limit: 8 MiB. Newly discovered
depth-one owner limit: 800. Parser majors: 45–65. Only `.jar`/`.zip` suffixes
are selected except the two ichor cache roots, where ZIP local-header signatures
are also probed. Nested archives are not traversed or extracted. Non-Java
installed application trees, arbitrary drives and deeper excluded locations
were not searched. These are bounded local findings, not global absence claims.

Actual platform names were checked in the selected installed JDK's jrt image;
`jdk-inputs.json` pins its module image and executable inputs **after** the
measurement. It is not a before/after platform preservation claim or a claim
about another JVM. All found supplier archives were SHA-checked again after
measurement. The original JAR, unchanged verifier and unchanged BytecodeIndex
were SHA-checked before/after measurement and again during finalization.

## Durable inventory and protected inputs

Durable files are exclusively this task directory, the new
`fabric-mod/tools/deobfuscation/FindRecoveryDependencyInputsV5.java`, and the new
`fabric-mod/docs/deobfuscation/roundtrip/dependency-inputs-v5.md`.
Ignored build/tool outputs are not declared durable; selected ZIP fixtures have
preserved copies. `inventory.json` enumerates every durable owned artifact
except itself with workspace-relative paths, byte sizes and SHA-256 values.
The final response supplies the inventory's SHA-256, avoiding a self-hash cycle.
`protected-hashes.json` records measurement preservation and
`final-protected-hashes.json` records the final unchanged protected inputs.

No whole-client, full source-closure, runtime equivalence, original dependency
version or new recovered-source identity claim is made.
