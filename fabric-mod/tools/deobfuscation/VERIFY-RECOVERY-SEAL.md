# Recovery seal integrity

Run only after a worker has handed off a terminal inventory and stopped writes:

```powershell
node fabric-mod/tools/deobfuscation/VerifyRecoverySeal.cjs . decompiled/roundtrip-candidates/SCOPE/inventory.json decompiled/roundtrip-candidates/SCOPE fabric-mod/docs/deobfuscation/roundtrip/SCOPE.md
```

Pass the exact owned directory and any matching external document explicitly.
The input inventory must have an exhaustive `files`, `rows`, or `durable_files` array containing repository-relative slash
`path`, a nonnegative exact byte count (`bytes` or the existing equivalent
`length` spelling), and lowercase `sha256`. If both count fields appear, they
must agree. If both arrays appear, they must be identical. The checker does not
infer path bases or other field meanings.

The checker reads current bytes, validates strict JSON, rejects duplicate paths,
noncanonical paths and symbolic links, checks every hash and length, and verifies
complete membership of the explicitly supplied ownership set. The inventory
itself is the only excluded file. Optional `fileCount` and `totalBytes` must agree.
It prints a receipt with the inventory's current SHA-256 without mutating inputs.

This is an integrity gate, not a class admission. Compiler provenance, original
class identity, complete source/nested closure, saved strict reports, adaptation
audits, reservations and historical timing qualifications still require review.
The checker does not establish an atomic filesystem snapshot; workers must stop
writes before handoff, and the reviewed inventory hash must remain pinned through
publication. Any subsequent byte changes require another integrity check.

```powershell
node --test fabric-mod/tools/deobfuscation/VerifyRecoverySeal.test.cjs
```

The eight tests cover successful exact-byte sealing, the alternate byte-length
spelling and conflicting counts, equal-length corruption, omitted/outside files,
duplicate/self paths and counts, traversal and duplicate decoded JSON keys, and
symbolic links (directory junctions on Windows), plus the alternate exhaustive
`rows` property. A terminal package may additionally provide `ignored_build_files`; these rows are
checked too and require the corresponding build directory to be included in the explicit owned paths.
