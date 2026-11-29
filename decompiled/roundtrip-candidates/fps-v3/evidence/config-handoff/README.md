# Config handoff: one additional bounded name-restoration trial

**RENAMED_STRICT_MISMATCH.** This is the single additional config trial authorized
after the main FPS proof. The stable tool was reused without changing or
recompiling it. Total real name-restoration trials for agent 1: **2** (FPS 1,
config 1). No config-v3 source, evidence, manifest, or completed output is edited,
and no config compilation is rerun.

| Comparison | Selected | Matches | Mismatches | Unresolved | Uncapped differing facts |
| --- | ---: | ---: | ---: | ---: | ---: |
| Config raw vs original | 1 | 0 | 1 | 0 | 92 |
| Config raw vs renamed | 1 | 0 | 1 | 0 | 88 |
| Config renamed vs original | 1 | 0 | 1 | 0 | **5** |

After restoration **336/341** facts agree under the unchanged strict oracle
parser. All five residuals are `Code/StackMapTable`, in these methods:

1. `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(IHRRIHORRHOCOIOROOCIHROHHCOIRH)Boolean`
   (the first restored static synthetic helper; exact descriptor in the mapping).
2. `CRRRHIIOROHIIOHRHHHRHOHIHCROHC(com.google.gson.JsonObject)V`.
3. `HRIOHIIRHHRHHCRORHHIIIICCRRICC(CRRRHIIOROHIIOHRHHHRHOHIHCROHC)V`.
4. `IOHICCCIICRHRCRRRHROIHCOCIOICI()Z`.
5. `load(com.google.gson.JsonObject)V`.

These are readable abbreviated method signatures only; every exact descriptor
and the full original/candidate residual values are retained in
`trial-01/renamed-original-all-differences.json`. The strict decision remains
MISMATCH. No frame or instruction is copied from the original, and no frame
computation is requested.

Input class SHA-256:
`ad5f6417082888c555c031c54af3951d8c1052b6b1f84aeb232f7981756a7c3a`.

Output class SHA-256:
`fe2a4974285b8bbf46ba1c7ca8901f982d68199c8bb6dbe078ddd05e4ea1a722`.

Stable tool source SHA-256:
`8bcea0fb3a6e982c4dde21fa4e8377d45aac8af96b4a2843560c020085fbc922`.

Exact mapping SHA-256:
`b66fda8692fd7b339789acd3ce9b7959378ee8d3c7dce799332f9953001236c2`.

Every mapping is taken from the provided
`config-v3/evidence/synthetic-helper-correspondence.json` identity fields only:

| Generated name | Restored name | Exact descriptor locator |
| --- | --- | --- |
| `lambda$ROIOOIHCHOICRHIOIICRIIHCOCCORR$0` | `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` | `trial-01/method-names.tsv`, first method row |
| `lambda$ROIOOIHCHOICRHIOIICRIIHCOCCORR$1` | `HHOROIOROHOCRHCRCCCHORRCIORIRI` | second method row |
| `lambda$IOHICCCIICRHRCRRRHROIHCOCIOICI$2` | `CRIHCRIRROOHHOHCCHOCIICHHIRRHR` | third method row |
| `lambda$HRIOHIIRHHRHHCRORHHIIIICCRRICC$3` | `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` | fourth method row |

All four exact declaration/access masks are `0x100a` (private/static/synthetic).
Two destination names are equal but their complete descriptors differ; this
real input therefore validates descriptor-specific overload handling. The
restored helper 1's invokedynamic references helper 0; that nested bootstrap
implementation handle is also restored. Each rule has exactly two mapped visits:
one declaration and one typed method handle. Candidate inverse serialization
audits pass for all emitted classes.

`audit-name-only-delta.ps1` accounts for all 88 raw-to-renamed differing facts
without reading or writing target bytes. Across the four explicit helper keys,
41 fact pairs are unchanged, including all helper frames, flags, exception tables
and limits. Only helper 1's nested-bootstrap implementation-handle instruction
differs within those bodies; the four outside differences are typed linkage facts.

The transformer takes no original-JAR argument. Its exact completed CLI and all
hashed inputs are retained in
`trial-01/02-restore-four-names-trial-01-command.json`. The invocation below is the
same command expressed from the workspace root using relative paths. It is
recorded for inspection; the already populated output paths deliberately cannot
be reused.

```powershell
$scope = 'decompiled/roundtrip-candidates/fps-v3'
$toolClasses = 'fabric-mod/build/deobfuscation/roundtrip-agent-fps-v3/names-run-01/tool-classes'
$cp = @($toolClasses, "$scope/dependencies/asm-9.8.jar", "$scope/dependencies/asm-commons-9.8.jar", "$scope/dependencies/asm-tree-9.8.jar") -join ';'
& 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe' -Xmx768m -classpath $cp RestoreSyntheticMethodNames `
  'fabric-mod/build/deobfuscation/roundtrip-agent-config-v3/trial-01/coordinator/classes' `
  "$scope/evidence/config-handoff/trial-01/method-names.tsv" `
  'fabric-mod/build/deobfuscation/roundtrip-agent-fps-v3/config-handoff/trial-01/renamed-classes' `
  "$scope/evidence/config-handoff/trial-01/transformation-audit.json"
```

The new class directory for agent 2 is exactly:

```text
fabric-mod/build/deobfuscation/roundtrip-agent-fps-v3/config-handoff/trial-01/renamed-classes/
```

Read-only metadata provenance independently validates all four original and
candidate synthetic declarations/flags/descriptors. Original code/frame bytes
never enter transformation output. All emitted classes remain under the new
ignored build path; complete class and toolchain inventories are retained. All
**78** protected config and tool/original artifacts retain their prior SHA-256.
Full strict reports retain all 17,431 original-only names in build; durable copies
omit only that giant name list and retain exact counts and full-report hashes.

For a separately authorized reproduction with a new run label:

```powershell
pwsh -NoProfile -File decompiled/roundtrip-candidates/fps-v3/evidence/config-handoff/reproduce.ps1 -Run trial-reproduction-01
pwsh -NoProfile -File decompiled/roundtrip-candidates/fps-v3/evidence/config-handoff/audit-name-only-delta.ps1 -Run trial-reproduction-01
```

`runtime=false`, `fullclient=false`, `sourceidentity=false`, and
`plainJavacMatchClaim=false`. Postbuild proof stays separate from the valid
ordinary config-v3 source selection manifest, which is read only for association.
