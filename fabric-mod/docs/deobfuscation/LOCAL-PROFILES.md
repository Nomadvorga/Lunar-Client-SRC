# Local named profiles

Review: 2026-10-18. This note describes the new Fabric-local port in
`dev.renderhud.profiles.LocalProfiles`; it does not inspect or read any real
profile directory.

## API and storage

`new LocalProfiles(root)` treats `root` as a directory owned by this local
store. The public operations are:

```text
isValidName(name) -> boolean
list() -> sorted List<String>
save(name, configBytes) -> void
load(name) -> byte[]
rename(oldName, newName) -> void
delete(name) -> boolean
```

Names are stable ASCII directory names: 1–64 characters, beginning with an
ASCII letter or digit, followed only by ASCII letters, digits, `_`, or `-`.
Dots, whitespace, separators, empty names, `.` and `..` are rejected. The
name is never concatenated with an unchecked path fragment. The root and the
profile path components are checked for symbolic links; profile deletion and
rename also reject symbolic links inside the profile directory.

Each profile is a directory named by the validated profile name, containing
`config.bin`. The file is a **local port envelope**, not `mods.json`: version
1 stores a fixed magic value, format version, payload length, SHA-256 digest,
and the exact caller-supplied bytes. The engine does not parse, merge, rewrite,
or assume UTF-8/JSON for those bytes. A 16 MiB payload limit bounds the local
operation. `load` returns a new byte array, so later caller mutation cannot
change the stored value.

## Failure behavior

Save writes and forces a sibling temporary file before replacement. It uses an
atomic replace when the filesystem supports it. On filesystems without atomic
move support, it moves the old file to a unique rollback sibling, installs the
new file without replacement, and restores the old file if installation or
rollback cleanup fails. Existing config paths and temporary siblings are
never followed when they are symbolic links.

Missing profiles/config files raise `NoSuchFileException`; `delete` returns
`false` when the profile is absent. A malformed, truncated, length-mismatched,
version-mismatched, or digest-mismatched envelope is moved to
`.config.bin.invalid-<uuid>.bin` and `CorruptProfileException` is raised.
Quarantine failure is attached as an exception detail without including
payload bytes. No operation logs configuration data or sends it anywhere.

## Source semantics versus this local port

`CORE-SYSTEMS.md` records that the original manager stores `mods.json` under a
selected profile, reads the default charset, passes only an object to module
loaders, treats a missing file as `false`, and can merge known/unknown root
keys during its non-atomic `FileWriter` save path. Its migration and per-module
state lifecycle are separate concerns.

This port intentionally preserves only the useful local boundary: a caller
must explicitly provide the complete config bytes, and a later load gives back
those exact bytes. It adds a checksum envelope, strict local names, no-follow
path checks, atomic replacement/rollback, and invalid-file quarantine. It does
not claim byte-for-byte original persistence, module migration, config merge,
cloud profiles, server profiles, account sync, or any other Lunar/network
profile support. Parent UI code owns any schema conversion before calling this
API.
