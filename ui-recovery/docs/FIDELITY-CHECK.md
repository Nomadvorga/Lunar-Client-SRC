# Offline UI byte fidelity checker

`scripts/fidelity-check.mjs` compares actual files using SHA-256 and byte counts.
It uses Node builtins only and never imports or executes bundle JavaScript,
browser/client code, Java/native code, or network requests. It does not change
the reference or runtime. No package installation or build is needed.

## Choose the reference explicitly

Both preserved bundle IDs are valid, distinct references:

| ID | Canonical ZIP JavaScript SHA-256 | Known local snapshot JavaScript SHA-256 |
| --- | --- | --- |
| `d2f97c959d3708b00306de66833674d608744c97` | `a51f12a90bd8ddee60c484839df41defdace2185a99b36a7b2b283800fef9ac7` | `b8ec57c6ad5a38fef87798e32132be9b279b2cb781daa470df52ace24427165d` |
| `b6d39b271abae35e95be9bdadf2270e908d59548` | `5dfea0b2b0c331971827d97f4a8ee12b2406d005e9d5e954180ce5db328ac7db` | `054516defca2855b62f5359df1f9a2efc0f4b6b27d4aa308890a74fd9ec1e41b` |

The canonical provenance records `index.html` and `static/index.js` from each
cache-marker-matched ZIP, 48 cache-index-matched assets, and remaining shared
graphics copied from local snapshots. Shared graphics are **not independently
authenticated as vendor originals**. ZIP SHA-1 matching a local cache marker is
not vendor signature verification. The local snapshot JavaScript replaces the
`Unexpected server MOTD type` throw with an empty result. Those are documented
byte variants, not interchangeable originals. The checker classifies a known
variant but still exits 1 when it differs from the selected reference; a
difference is not automatically a defect.

Use an actual `original/` asset root, not `readable/`, `analysis/`, a ZIP, or a
whole runtime package containing native libraries. The deployed root described
in `fabric-mod/tools/web-runtime/README.md` is
`fabric-mod/tools/web-runtime/runtime/ui/`; its nested `ui/` is an asset directory,
not another complete application root.

From the repository root, with an existing output directory:

```powershell
New-Item -ItemType Directory -Force fabric-mod/build/deobfuscation/roundtrip-agent-ui
node ui-recovery/scripts/fidelity-check.mjs --reference ui-recovery/canonical/d2f97c959d3708b00306de66833674d608744c97/original --runtime fabric-mod/tools/web-runtime/runtime/ui --output fabric-mod/build/deobfuscation/roundtrip-agent-ui/canonical-d2-runtime.json
```

The example selects the bundle identified by the deployed `.sha1` marker at the
time this checker was added. A marker alone does not establish byte equality;
the checker reads and hashes the complete selected trees. To check a different
bundle or materialized copy, change the arguments. Reports are created
exclusively: choose a fresh output name for each run. Without `--output`, the
complete JSON report is still written to stdout. Relative CLI paths resolve
against the caller's working directory.

Selecting a preserved local snapshot instead is also explicit:

```powershell
node ui-recovery/scripts/fidelity-check.mjs --reference ui-recovery/snapshots/d2f97c959d3708b00306de66833674d608744c97/original --runtime fabric-mod/tools/web-runtime/runtime/ui --provenance ui-recovery/canonical/d2f97c959d3708b00306de66833674d608744c97/provenance.json
```

The checker automatically reads `manifest.json` and `provenance.json` beside a
reference named `original`. `--provenance` supplies/overrides provenance, allowing
snapshot checks to identify ZIP versus snapshot source hashes. Metadata paths
and SHA-256 hashes are included in the report. A recognized canonical reference
is identified by adjacent provenance, because canonical recovery preserves the
snapshot tool name in `manifest.json`. An explicitly supplied provenance file
does not relabel a snapshot as canonical. A canonical reference requires both
manifests; actual selected reference files are checked against both
its recovery manifest and applicable provenance entries. Missing, additional,
or changed selected reference files invalidate that evidence instead of
silently blessing a modified reference. Supplied metadata remains local
evidence, not an external trust anchor. An arbitrary tree without recovery
metadata is labeled `explicit-unclassified-tree`, never canonical.

## Split directory mappings

When no one-to-one root exists, repeat `--map REFERENCE_SUBROOT=RUNTIME_SUBROOT`.
For example, if a materialization separates source and image directories:

```powershell
node ui-recovery/scripts/fidelity-check.mjs --reference path/to/original --runtime path/to/materialized --map static=bundle/static --map assets=web/assets --map icons=shared/icons
```

Each side of a mapping must be an existing directory. `.` means the selected
root. Mappings must be disjoint on each side; traversal, absolute paths,
backslashes, Windows device/ADS paths and nonportable filenames are rejected.
Each mapping preserves its full relative paths and has its own file results;
two `index.js` basenames in different subroots never collapse into one entry.
Every file inside each mapped directory is compared, including extras. Files
outside mapped directories are explicitly **outside coverage**. Whole-tree
comparison is the default and provides the strongest coverage. Empty directory
presence, metadata such as permissions/timestamps, and filesystem ordering are
not fidelity assertions. An empty reference selection is invalid; an empty
runtime directory reports all selected reference files missing.

## Results and safety

- Exit **0**, `status: "match"`: selected regular-file paths, byte counts and
  SHA-256 hashes match and selected reference evidence is consistent.
- Exit **1**, `status: "different"`: `changed`, `missing` or `extra` file paths.
  A report is still written. Differences are not waived for known variants.
- Exit **2**, `status: "invalid"`: invalid arguments/metadata, unavailable or
  overlapping inputs, reference evidence drift, unsafe paths or I/O failure.
  JSON includes error codes/messages or `referenceIntegrity` details. Unsafe
  output destinations are not written; read the JSON on stdout in that case.

Each mapping contains all selected files, with reference/runtime SHA-256,
byte counts, evidence classification and status. `summary` contains counts;
`referenceIntegrity` identifies disagreements with metadata. Classifications
distinguish `canonical-zip-original`, `known-local-snapshot-variant`,
`cache-index-matched-asset`, `preserved-shared-asset-unverified-origin`,
`preserved-local-snapshot`, and unclassified bytes.

Inputs must be disjoint trees of regular files/directories. Symlinks and Windows
junctions in paths or selected trees are rejected, as are case-colliding paths. Output
must have an existing parent, lie outside **both entire input roots** and all
metadata files, and not already exist. Exclusive creation prevents overwriting
an existing hardlink alias. Output ancestors are checked again before writing.
Do not mutate trees concurrently: the checker detects ordinary file changes
while hashing, but is not an atomic filesystem snapshot or protection against
an adversary racing filesystem changes.

## What matching JavaScript hashes prove

A matching `static/index.js` SHA-256 and size establish byte equality with the
selected file at read time. There is no prettification, newline normalization,
source rewriting, hash allowlist that overrides differences, or semantic
equivalence shortcut. Matching an arbitrary or snapshot reference does not
establish a match with the canonical ZIP version. Matching all selected assets
is stronger than checking the marker or JavaScript alone.

These checks **do not prove Java/native bridge behavior**, payload correctness,
route coverage, rendering/pixel identity, font availability, input handling,
lifecycle stability, native extraction, Minecraft integration, or network
behavior. JavaScript file equality cannot verify separately injected bridge
code or the environment executing it. No behavioral, browser, or native claim
is inferred from a successful byte comparison.

## Recorded repository comparisons

The offline runs against `fabric-mod/tools/web-runtime/runtime/ui` found:

| Selected reference | Matched | Changed | Missing | Extra | Exit |
| --- | ---: | ---: | ---: | ---: | ---: |
| Canonical `d2f97c959d3708b00306de66833674d608744c97/original` | 937 | 0 | 0 | 0 | 0 |
| Snapshot `d2f97c959d3708b00306de66833674d608744c97/original` | 936 | 1 | 0 | 0 | 1 |
| Canonical `b6d39b271abae35e95be9bdadf2270e908d59548/original` | 927 | 3 | 1 | 7 | 1 |

All three selected reference inventories were consistent with their recovery
manifests. The canonical `d2f97...` tree and runtime each contained 937 files,
43,560,380 bytes. The snapshot difference was exactly `static/index.js`:
snapshot SHA-256 `b8ec57c6ad5a38fef87798e32132be9b279b2cb781daa470df52ace24427165d`
versus runtime canonical ZIP SHA-256
`a51f12a90bd8ddee60c484839df41defdace2185a99b36a7b2b283800fef9ac7`.

Against canonical `b6d39...`, changed paths were `.sha1`, `assets/index.css`,
and `static/index.js`; missing was `assets/badlion.png`. Extra runtime paths
were `assets/game.png`, `curtains.png`, `legacy_enchanted_item_glint.png`,
`spirit-leap-map.imgsrc`, `steve-bust.png`, `steve.png`, and
`waypoint-map-texture.imgsrc`. The different bundle IDs remain explicit; no
claim is made that these cross-variant differences are defects.

Full per-file evidence is under
`fabric-mod/build/deobfuscation/roundtrip-agent-ui/` in
`canonical-d2-runtime.json`, `snapshot-d2-runtime.json`, and
`canonical-b6-runtime.json`. These are generated proof outputs, not reference
inputs. The exact commands from the repository root are:

```powershell
node --test ui-recovery/test/fidelity-check.test.mjs
node ui-recovery/scripts/fidelity-check.mjs --reference ui-recovery/canonical/d2f97c959d3708b00306de66833674d608744c97/original --runtime fabric-mod/tools/web-runtime/runtime/ui --output fabric-mod/build/deobfuscation/roundtrip-agent-ui/canonical-d2-runtime.json
node ui-recovery/scripts/fidelity-check.mjs --reference ui-recovery/snapshots/d2f97c959d3708b00306de66833674d608744c97/original --runtime fabric-mod/tools/web-runtime/runtime/ui --output fabric-mod/build/deobfuscation/roundtrip-agent-ui/snapshot-d2-runtime.json --provenance ui-recovery/canonical/d2f97c959d3708b00306de66833674d608744c97/provenance.json
node ui-recovery/scripts/fidelity-check.mjs --reference ui-recovery/canonical/b6d39b271abae35e95be9bdadf2270e908d59548/original --runtime fabric-mod/tools/web-runtime/runtime/ui --output fabric-mod/build/deobfuscation/roundtrip-agent-ui/canonical-b6-runtime.json
```

The recorded fixture run passed all 12 tests on Node v22.22.3. The project
separately pins Node 24.15.0; this check did not install or change Node. For a
rerun, choose new report names because existing reports are never overwritten.

## Fixture tests

```powershell
node --test ui-recovery/test/fidelity-check.test.mjs
```

Tests create/clean isolated directories outside the repository (Windows:
`%LOCALAPPDATA%/Temp/opencode`; other systems: the OS temporary directory). They
exercise byte matches, same-length changes, missing/extra paths, explicit split
subroots, canonical versus snapshot classification, reference evidence drift,
malformed metadata, invalid inputs, overlap/traversal, symlinks/junctions and
hardlink output safety. Tests execute only this checker, never UI/client code.
