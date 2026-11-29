# Local exact dependency inputs v5

Workstream 9 reads the sealed `dependency-frontier-v4` records and searches
bounded existing local archives for its five exact missing binary owners.
The durable results and SHA-pinned supplier catalog are under
`decompiled/roundtrip-candidates/dependency-inputs-v5/`.

`FindRecoveryDependencyInputsV5.java` reuses the unchanged `BytecodeIndex`
classfile parser, directly, without running the old indexer, old fixture suite,
frontier traversal, compiler experiment, or strict oracle. It reads ZIP central
directories and exact class entries. Target classes are never loaded or run.

Supplier admission requires an unambiguous exact base `owner.class` entry,
valid supported classfile structure, and matching `this_class`. Duplicate exact
entries remain ambiguous, even if identical. Multi-release paths are retained
separately, with an explicit release-policy warning; they are never flattened.
Names, versions and paths alone do not prove compatible original dependency
versions. Archive and class SHA-256 values are authoritative local identities;
manifest and Maven properties are additional provenance only.

The catalog records the selected original bridge's authlib return descriptors
and the original config neighbor's typed Sentry instruction references. Its
depth-one supplier references include constant-pool class/member references and
declared descriptors, including array element types. Such references are
conservative symbolic input requirements, not runtime reachability. Annotation,
generic signature, debug and unknown attribute payloads remain opaque in this
new supplier expansion. Resources, natives, computed reflection, inherited
member search, ABI behavior and recursive source closure are not established.

The search has per-root depth, file and archive limits, a 256 MiB archive limit,
200,000-entry archive limit, 8 MiB class limit and 8,000,000 initial-entry limit.
Exact chosen roots, exclusions, depth boundaries, budget stops, parse failures,
archive counts, and ignored nested archives are recorded in
`search-receipt.json`. One initial central-directory enumeration is followed by
targeted exact lookups for newly discovered supplier references; only newly
relevant archives receive an additional duplicate/multi-release audit.

There are no new ordinary or adapted source MATCH identities in this
workstream. Dependency availability does not certify the bridge, config source,
an entire source closure, the original build version, or runtime equivalence.
See the task's `RESULT.md` for the completed findings, validation, limits and
terminal inventory seal.

The completed measurement examined 3,664 archive paths and enumerated 2,003,336
initial ZIP entries. There were 3,650 readable ZIPs, seven non-readable ZIPs and
seven archives above the explicit size limit. All five requested owners were
found. `local-supplier-catalog.json` is the compact coordinator-facing catalog;
`supplier-catalog.json` preserves the original detailed observations.

The workspace's authlib 6.0.57 JAR supplies both authlib names. Its SHA-256 is
`e40ec0926a408aa05faf902f05dcde7e5f6255f6eeeb17f1e7ffb68b369d809a`.
The exact ichor annotation and both Sentry types are present in
`${USERPROFILE}/Downloads/LunarStandaloneData/runtime/genesis-0.1.0-SNAPSHOT-all.jar`,
SHA-256 `bb49964cb7458e618545b8981a1ee6b2deb81cf44ce8d79e0ce1eb96aeda12c0`.
Its container implementation version is 9.9; its actual
`io.sentry.BuildConfig.VERSION_NAME` constant is 7.18.1. These are different
version claims. No standalone ichor artifact version or original build
dependency version is inferred.

The original config neighbor invokes `Attachment.<init>(String):void` and
static `Hint.withAttachment(Attachment):Hint`. All observed Sentry suppliers
declare those exact public member shapes. The ichor annotation has the exact
`min():int` element, default -1, and runtime retention; its CLASS-retained
ichor meta-annotation is also present and separately hashed. Supplier use still
requires deliberate input selection: the Genesis container includes Gson and
annotation classes also present byte-identically in the original JAR, and
observed collisions are retained explicitly. Its embedded Guava Maven record
does not make it a supplier of the measured Guava entries.

The first measured helper's original-member export used a wrong column index;
its supplier search, headers, declared methods and hashes were unaffected.
The exact measured helper source is preserved under `source-snapshots/`.
`referrer-members-corrected.json` supersedes only the erroneous empty original
typed-code-reference arrays. A separate corrected exporter reread only the two
original classes, and derived checks require the actual constructor/static-call
descriptors. The supplier scan and the historical v4 measurement were not
repeated.
