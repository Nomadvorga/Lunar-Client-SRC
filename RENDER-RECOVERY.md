# Render/HUD recovery

This workspace contains a reproducible, evidence-preserving reconstruction of
the HUD and 3D rendering dependency graph from `lunar-original.jar`.

The result is **decompiled Java**, not the original source repository. The raw
pass keeps obfuscated bytecode names and is the behavioral reference. The
readable pass enables CFR's conservative variable/member recovery where it can
do so without inventing semantic names.

## Output

| Path | Contents |
| --- | --- |
| `decompiled/render-complete/raw/` | 5,226 source files with original bytecode names preserved |
| `decompiled/render-complete/readable/` | 5,226 CFR-readable source files |
| `decompiled/render-complete/bytecode/` | `javap -c -p -v` fallback for classes CFR could not fully structure |
| `decompiled/render-complete/verification.json` | Counts and completeness checks from the last verification |
| `decompiled/render-assets/` | 957 original assets, settings, textures, shaders and post-effects |
| `render-name-map.json` | Evidence-only navigation labels; it does not rewrite source names |

The source scope includes:

- HUD layout, typed HUD components, crosshair and overlays;
- world/entity rendering, models, items, armor, particles, nametags and
  waypoints;
- render contexts, bridge/context adapters, projection and render state;
- shader hooks, framebuffers, outlines, glow, motion blur, chroma and other
  post-processing;
- Apollo module state and generated messages used by these render paths;
- cosmetic/emote model paths that participate in player/entity rendering.

No visual constants, shader source, textures or settings were invented. Assets
are copied from the JAR and source output is generated directly from the
class files.

## Reproduce

The CFR executable is supplied as an argument so no machine-specific path is
stored in the project:

```powershell
$cfr = 'C:\path\to\cfr.jar'

pwsh -File .\extract-render-assets.ps1 `
  -Jar .\lunar-original.jar `
  -Output .\decompiled\render-assets

pwsh -File .\decompile-render.ps1 `
  -Full -Resilient -CleanSummaries `
  -CfrJar $cfr `
  -Jar .\lunar-original.jar `
  -Output .\decompiled\render-complete\raw

pwsh -File .\decompile-render.ps1 `
  -Full -Resilient -CleanSummaries -Readable `
  -CfrJar $cfr `
  -Jar .\lunar-original.jar `
  -Output .\decompiled\render-complete\readable

pwsh -File .\dump-render-bytecode.ps1 `
  -Jar .\lunar-original.jar `
  -Summary .\decompiled\render-complete\raw\.cfr-summaries `
  -Output .\decompiled\render-complete\bytecode

pwsh -File .\verify-render-recovery.ps1 `
  -Jar .\lunar-original.jar `
  -Root .\decompiled\render-complete `
  -Assets .\decompiled\render-assets
```

`-Resilient` splits the graph into bounded CFR passes. This is required for
the large obfuscated packages; a single whole-JAR CFR invocation can exhaust
the Java heap. `-CleanSummaries` removes only the generated per-pass summary
directory before rebuilding it.

## Verification result

The latest local verification recorded in `verification.json` reports:

- 5,226 selected top-level class files;
- 5,226 raw Java files;
- 5,226 readable Java files;
- 7,695 class entries including inner classes;
- 58 successful CFR passes and 0 failed passes;
- 10 bytecode fallback files for CFR recovery warnings;
- 957 extracted resources;
- all expected HUD/world shader, settings and bridge resources present.

`lunarBuildData.txt` identifies this JAR as Lunar Client `2.22.6-2622`.

## Fidelity limits

The JAR does not contain the original source repository or complete mappings.
Therefore it is not possible to guarantee original comments, formatting,
pre-obfuscation class/member names, compiler structure or exact source
algorithms. CFR can also fail to structure some valid bytecode; those cases
are not silently repaired with invented code. The corresponding `javap`
output in `decompiled/render-complete/bytecode/` remains the authoritative
fallback.

The decompiled source is not expected to compile standalone because the JAR
references Minecraft runtime classes and bridge dependencies that are not
bundled as source here.
