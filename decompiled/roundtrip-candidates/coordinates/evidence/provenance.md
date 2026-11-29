# Coordinates evidence provenance

Current bounded follow-up: **COMPILE_FAILED**, JDK 17.0.19 through the shared
central lookup-filter worker, **79 errors / zero emitted target classes**.
See `lookup-filter-jdk17/result.json`, `lookup-filter-jdk17/diagnostics.json`
and the updated Coordinates report for current manifest status. Seven exact
exclusions and an existing real Lombok dependency were added only to the
Coordinates manifest. No candidate source changed. Strict status is
`NOT_RUN_COMPILE_FAILED` and no runtime test was performed.

All previous evidence and the old manifest/report/provenance were snapshotted
under `pre-lookup-filter/`. The text and `coordinates-evidence.json` below are
historical first-attempt evidence; their compiler counts and missing-Lombok
description do not describe the updated manifest.

Result: **COMPILE_BLOCKED**. This durable directory is the compact integration
record; full proof artifacts are under
`fabric-mod/build/deobfuscation/roundtrip-agent-coordinates/`.

`coordinates-evidence.json` records actual measurements and hashes, not source
equivalence or runtime claims. The selected original JAR has 17,432 class entries;
all 12 intended Coordinates entries are listed with their SHA-256 hashes,
classfile majors, access flags, `COMPILE_BLOCKED` status and no fabricated
recompiled hashes. Empty `differences` arrays mean comparison was not run.
No archive-wide original-only name list is copied here.

The exact owner is the `id=coordinates` row in
`fabric-mod/docs/generated/native-module-traces.csv`; the four top-level class
roles are corroborated by `fabric-mod/docs/deobfuscation/HUD-EVENT-FLOWS.md`.
Each candidate originated in the corresponding original-name
`decompiled/render-complete/raw/` source. All raw/readable source, JAR,
dependency, trace-document, verifier, candidate, manifest and reproducer hashes
are retained in the JSON. Before/after hashing confirmed no input changed during
verification.

The only applied repairs are the eight decompiler-only `Parent` lambda type
placeholders, one nested lambda local spelling, and one conflicting import/local
type qualification. The JSON preserves the original descriptor/constant-pool
basis for each repair. The reproducer compares complete source text against
these whitelisted transformations, ignoring CRLF/LF and terminal empty lines.
All four comparisons passed. Existing null returns, exceptions, algorithms and
annotations were not replaced or invented.

Real compile outcomes with release 17, a 512 MiB heap, `-proc:none`,
`-implicit:none`, an empty sourcepath, explicit sources and the manifest's real
JAR classpath:

| Attempt | Errors | Emitted classes | Strict verifier |
| --- | ---: | ---: | --- |
| Raw seed, four files | 155 | 0 | Not run |
| Candidates, four files | 146 | 0 | Not run |
| Candidate owner alone | 40 | 0 | Not run |

The manifest release follows measured original major 61 (Java 17), rather than
the proposed release-8 example. The original JAR's class/package-prefix
collisions remain even for the owner alone. The biome helper's original nested
class also shares its enclosing class's simple name. Both fail ordinary javac
source rules. `lombok.Generated` is absent from the chosen original/dependency
classpath while its original annotations are retained. All 12 owned classes
are concrete; there is no real owned enum or interface fallback.

The detailed report is
`fabric-mod/docs/deobfuscation/roundtrip/coordinates.md`. Reproduce from the
repository root with:

```powershell
pwsh -NoProfile -File decompiled/roundtrip-candidates/coordinates/verify.ps1
```

No target class loading, runtime test, shared-source/JAR modification, Git
operation, global Gradle run or nested agent was used.
