# Preserved verified source selections

`fourth-cycle-baseline/` is a byte-exact archive of the one completed v4 source
bundle freeze. Its `inventory.json` identifies every other payload file. The
adjacent `fourth-cycle-baseline-origin.json` records its source and inventory hash.

The selection contains 101 Java compilation units for the previously proven
139 ordinary and seven adapted main-JAR classes. It deliberately preserves that
historical selection. The later fourth-cycle additions remain in
`decompiled/roundtrip-candidates/` and the fourth-cycle progress ledger.

Browse `sources/ordinary/` and `sources/adapted/`. `selection.json` links each
class to its exact source, historical compiler proof and required adaptations.
`inputs/` preserves selected tools, third-party dependencies, specs and reports.
Recorded machine-specific commands require path mapping; this is not a newly
tested standalone client build. The original client JAR is an external,
hash-pinned dependency, and no original or generated loose class files are copied.

This archive is tracked outside `build` so a build cleanup does not remove the
source selection. Never overwrite a sealed bundle; publish a new named selection
with its own inventory when extending coverage.
