# Apollo API v5 source justification

The four accepted files and all 29 excluded files are byte-identical copies of
their CFR 0.152 sources under `decompiled/render-complete/raw/`. Exact raw,
candidate and per-trial snapshot hashes are in `evidence/preparation.json`,
`evidence/source-dispositions.json` and each trial's `sourceStates`. There are no
source patches, generic adaptations, annotation changes or output transformations.

The complete original source closures (36 classes for 33 files) were enumerated
from the protected main archive before compilation, with exact entry hashes and
major version 52. `evidence/original-jdk8-verbose.txt` preserves the full original
declarations, bytecode, attributes and nested classes. The raw-supported trial's
full candidate disassembly and unchanged strict selected results supply the
comparison basis. No dependency original is counted as recovered source.

Accepted source paths, relative to `com/lunarclient/apollo/`:

- `module/packetenrichment/raytrace/RayTraceResult.java`: abstract ray-trace API
  base and its public constructor.
- `module/packetenrichment/raytrace/MissResult.java`: concrete miss result with
  the original inheritance and constructor call. Together these complete two
  previously untested source closures; previously accepted hit result classes
  are not recompiled or recounted.
- `command/type/LunarClientCommand.java`: generic command specialization,
  protected constructor and exact `BiConsumer<T, Component>` signature.
- `stats/metadata/PlatformMetadata.java`: abstract platform metadata base and
  public constructor.

These are small API/contract recoveries. The abstract command dependency,
Adventure components, metadata producers and ray-trace packet conversion remain
original binary dependencies and are not part of the recovery claim.

The raw packet-enrichment receiver, network manager, version value and version
manager compile, but fail the unchanged strict oracle. Their exact source copies,
all nine trial class outputs (including the matching version-manager `$1`), every
selected result and full original/candidate disassembly are retained. No failing
source closure is partially registered.

Twenty-four newly inspected module implementation sources plus the HTTP manager
have original `RuntimeInvisibleTypeAnnotations` in their full closures. They were
not compiled after this inspection. `evidence/original-attribute-boundaries.json`
records every observed member and source-disassembly line; these are inspection
boundaries rather than fresh strict `UNRESOLVED` results. The inspection does not
establish that the unsupported metadata is their only obstacle.
