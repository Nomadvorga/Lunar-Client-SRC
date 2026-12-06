# Team View

Portable Java 17 implementation of `TEAM_VIEW`, in
`dev.lunarmodules.modules.teamview`. Membership/rules, remote position tracking,
world-marker geometry and drawing order are implemented locally. The renderer
emits typed native commands and requires an actual version backend.

## Authority and evidence

Mapped owner: `com/moonsworth/lunar/client/p_62/p_09/p_04/TeamView`.
[inventory.csv](evidence/inventory.csv) retains its exact original owner,
constructor offset and authoritative identities/statuses.

| Evidence | SHA-256 |
| --- | --- |
| Original JAR | `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441` |
| Owner original class entry | `e8d943a5a83ebcb2ed9e689f20898594c7bf1e39a91c9206bfdac19910ec2707` |
| Owner Vineflower source | `4a055b06d7ae2bf9248a20f3c859128a3e34c7455c18bbb300931da6d784113c` |

[authority.json](evidence/authority.json) hashes 22 source files and 34 static
class entries. Original and mapped static disassembly, mappings and complete
method descriptors/line locations are in [method-index.tsv](evidence/method-index.tsv),
[original-javap.txt](evidence/original-javap.txt) and
[mapped-javap.txt](evidence/mapped-javap.txt). Captured evidence is never compiled
or executed. Both Direction HUD consumers `C_03100/C_03101` are included.

The owner remains `VERIFIED / UNIQUE_CANDIDATE / vineflower`, with inventory
`NOT_ASSESSED / NOT_CHECKED` for port/visual status. The captured `HypixelLocation`
helper remains `MISMATCH / code-length`; [ledger-exceptions.json](evidence/ledger-exceptions.json)
records that defect. This port consumes typed location facts, without claiming
to resolve the external helper's source-verification result.

## Implemented behavior and method closure

| Original methods | Portable implementation |
| --- | --- |
| `TeamView.<init>()V`, `m_14855`, `m_14963` | Enabled default, options/colors, serialization and membership clearing |
| `TeamView.m_14968`, `m_14969`, `m_14965/6`, `m_14967` | Clear-before-refresh, lazy rules, party/scoreboard membership, complete-style comparison, visibility and de-duplication |
| `C_03034.load`, `m_14952/3/4/5` | Runtime rules with singular/plural/regex selectors, matching precedence and lobby behavior |
| `C_02537.m_12061/2/3` | Injected wall-clock updates, previous/current position and interval fraction |
| `TeamView.m_14964`, `m_14970/1/2/3`; `C_04798.sin/m_26115/m_26116` | Dimension/player/remote routing, float operands, cosine-table look vector, marker and arrow painter |
| `C_00378.m_01408`, `C_00424.m_01491`, `C_00371.f_00734`, `C_00372.m_01379/80/83` | Billboard matrix order, legacy state command, exact pipeline/snippet descriptor |
| `C_00536.m_01714/17/21/26/28` | Native width centering, separate shadow/text passes and Z restoration |

Defaults: enabled; `apolloTeams=true`, `teamviewHypixel=true`, team color
`-13893823`, party color `-604620`. Each membership refresh clears both sets before
checking its gates. Runtime rules load once, including failure. Lobby/party
support is checked before scoreboard inference; a sidebar starting with
`Waiting...` or `Starting in ` suppresses that inference. The first colored node's
whole native style must match, not merely its RGB. If every colored peer matches,
the inferred team is cleared. Public iterators filter self/sneaking/invisibility
and avoid duplicate party/team players; consumers apply enablement externally.

Remote tracking uses the source wall clock, not replay partial ticks. The
fraction is capped above at one and is not clamped below zero. Position clearing
does not reset timestamps. Camera doubles narrow to floats before relative
interpolation. Remote arrows clamp XYZ to `renderDistanceChunks*16.0F` before
adding Y `3.0F`; distance labels and scale use the original unclamped distance.
Loaded players use partial ticks and do not receive that remote distance clamp.

The painter retains billboard translate/rotate/rotate order, scale
`0.016666668F*(1.0F+min(distance,128.0F)*0.15F)`, signed X/Y scale and both quads.
Arrow constants are half-width `6`, Y `-12`, height `8`, alpha `0.75F`; the two
quad submissions retain their vertex order and intermediate transforms.
Only remote markers draw distance at Y `10` and a supplied label at Y `20` when
the look-vector dot product is strictly greater than `0.99`. Text color is
`2030043135`; native widths determine centering. A separate native shadow call
precedes text with Z `-0.5`, restored by `+0.5`. Native font endpoints are returned
by the interface, never replaced with estimated advances.

The `lunar_overlay` descriptor preserves `POSITION_COLOR`, `QUADS`,
`LEQUAL_DEPTH_TEST`, color blend `SRC_ALPHA/ONE`, alpha blend `ONE/ZERO`, depth
writes false, buffer 256 and the three original false flags. Unspecified native
builder defaults remain null. Version-native GUI snippet `C_00372.f_00789` is an
explicit identity. Only the recovered reconstruction branch supplies shader IDs
and `ModelViewMat`, `ProjMat`, `ColorModulator` uniforms. Both shader predicates,
snippet reconstruction and render-context/camera gates are typed input facts;
no release labels or unknown GPU defaults are inferred.

## Integration and resources

`World`, `TeamInputs`, `Remote`, `Frame` and full `Text.styleIdentity` are adapter
snapshots. Provide already formatted sidebar components and the native self tab
entry by identity; an absent scoreboard/display objective is represented by a
null sidebar. Apollo ownership and transport remain external. Both Direction HUD
layouts call `forEachTeam`/`forEachParty`; no portable-module dependency is added.

`Canvas` requires real matrix, vertex/batch, pipeline, font and normalization
operations. Missing canvas/world services fail explicitly after render gates.
Exact original/mapped symbols and descriptors are in
[native-targets.tsv](evidence/native-targets.tsv). Relevant required targets include:

| Target | JVM descriptor / obligation |
| --- | --- |
| `C_00424.translate`, `scale`, `m_01270`, `push/pop` | `(DDD)V`, `(FFF)V`, `(FFFF)V`, `()V`; apply source matrix order |
| `C_00424.m_01248` | `()V`; legacy state action must be bound to the actual version implementation |
| `C_00424.m_01393` | `()Z`; explicit context predicate |
| `C_00334.m_01190/91/97`, `m_01205/06` | Native vertex builder/batched draw; complete descriptors in the target index |
| `C_00675.bridge$normalize` | `()Lcom/moonsworth/lunar/p_23/p_70/C_00675;`; native zero-vector behavior is unresolved and must not be guessed |
| `C_00536.bridge$getStringWidth`, `bridge$drawShadow`, `bridge$drawString` | Native string/component metrics and rendering; preserve returned endpoints and component metadata |

There is no silent native fallback, fake font or synthesized shader. The local
JSON reader implements standard JSON and used coercions, not all Gson leniency.
Full game text conversion, per-version native resource binding, live membership
feeds and visual integration are still coordinator/backend work.

[RESOURCE-REQUEST.json](RESOURCE-REQUEST.json) records exact hashes of both
feature icons. Rules come from
`<injected client data root>/offline/multiver/hypixel/teamview.json` (not bundled);
[data-path-excerpt.txt](evidence/data-path-excerpt.txt) and `C_03034.load` identify
the loader. Shader/snippet dependencies retain exact IDs and an explicit missing
hash for version-owned resources. No shared asset or substitute shader was copied.

## Verification and reproduction

From this module directory:

```powershell
& ./Verify.ps1 -JdkRoot 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot'
```

`TeamViewTest` uses synthetic membership/world/text snapshots and a recording
canvas. It checks defaults, rule precedence and malformed inputs, lazy failure,
complete-style selection, visibility/de-duplication, remote timing, dimensions,
exact clamp/scale/vertices/matrix order, dot threshold, shadow/Z restoration,
native snippet branches, float narrowing, missing services and reset. The module
has only JDK dependencies; its JSON implementation is local. The verifier compiles
only shared `api/core/render` plus this module, using release 17 and an empty
source path, then runs the test with this directory as its working directory.

For the exact-three private build and extracted source verification, run the
commands in [Tier Tagger's README](../tier-tagger/README.md#verification-and-reproduction).
The extracted compiler/test classpath contains only the extracted shared
foundation and this module. Neither original classes nor research paths are used.

Durable receipts: [module-tests.json](verification/module-tests.json),
[private-build.json](verification/private-build.json),
[extracted-source.json](verification/extracted-source.json), associated logs and
[completion.json](verification/completion.json). Build artifact paths in those
receipts are historical plain text; source exports need no generated JARs or
`build/` directories. Passing tests confirm portable policy/commands only.
Runtime and pixel parity have not been checked.
