# Recovered shader packaging

Minecraft 1.21.4 discovers shader descriptors and post chains at resource reload.
The imported Minecraft namespace includes original JSON from several incompatible
game versions. Publishing those files at their original paths makes the native
loader parse them at startup even when the corresponding module is disabled.

`processResources` now packages all 41 imported shader/post-effect files at
`assets/renderhud/recovered/minecraft/{shaders,post_effect}/...`, preserving their
relative paths and exact bytes. The frozen files and import manifests in
`tools/inventory-pack` are unchanged. The three imported textures stay under
`assets/minecraft/textures/`.

Rebuilding without `clean` is supported: `processResources.doFirst` derives the
old output filenames from the frozen input shader/post-effect trees and removes
only those individual files from its destination directory before copying.
It does not delete directories, other build outputs/evidence, retained textures,
or the native `assets/renderhud/shaders/deobfuscated/` resources. Artifact
verification still rejects any old public shader/post-effect file that remains.

The first incremental rebuild exposed a second stale-output boundary in Loom's
binary remapping: `build/resources` had no public shader copies and
`build/devlibs/render-hud-0.2.4-dev.jar` contained zero public / 41 relocated
files, but the existing `build/libs/render-hud-0.2.4.jar` retained all 41 public
files alongside the 41 relocated files. Remapping into that existing archive
preserved entries removed from its input. Resource cleanup alone cannot remove
those stale final-JAR entries.

`remapJar` and `remapSourcesJar` now delete only their own declared `archiveFile`
in `doFirst`, immediately before remapping. The current sources archives had no
public shader copies; Loom 1.9's source remapper also already deletes an existing
destination before rewriting it. The explicit hook keeps the same output
boundary for both tasks. It leaves the dev input archives, other versions,
checks, evidence, and every other build output intact. It runs only when the
task executes; no `clean` or always-rerun setting is added. Final distribution
verification still checks all old public paths and every relocated byte after
the root-owned rebuild.

The runtime reader path is:

1. `PostProcessingModules.Runtime` supplies `MinecraftPostBackend::bundled` to
   color saturation, motion blur, and menu blur.
2. Their portable `ShaderResources` tables retain every original
   `assets/minecraft/...` path and SHA-256 across all six version profiles.
3. Each portable `GpuPipeline.Asset.read` calls that supplied reader and checks
   its returned bytes before passing the fragment, descriptor, and chain to the
   custom backend. The backend compiles the selected fragment and descriptor
   directly; it does not ask Minecraft to load the imported chains by resource ID.
4. `MinecraftPostBackend.bundled` maps only the original `shaders/` and
   `post_effect/` subtrees to the recovered directory. Missing relocated files
   still fail; there is no fallback to an original classpath path.

The custom backend separately loads `fullscreen.vsh`, `blit.fsh`, and `blit.json`
through Minecraft's resource manager under
`assets/renderhud/shaders/deobfuscated/`. These native 1.21.4 resources stay at
their existing paths, including their resource-pack reload behavior.

From `fabric-mod`, run the actual artifact check after the root-owned build:

```powershell
java tools/VerifyDistribution.java --shader-assets-only build/libs/render-hud-0.2.4.jar
```

The full `verifyDistribution` task includes the same check. It rejects files in
the original Minecraft shader/post-effect discovery trees, then compares every
relocated file, each retained Minecraft texture, and all three native shader
resources against their source SHA-256. Missing, modified, duplicate, and unknown
recovered resources fail verification. No logging configuration is changed.

The JDK-only verifier regression suite accepts a fixture with exact original
bytes and rejects seven artifacts with raw discovery paths, missing/changed
recovered bytes, a missing native shader, a missing retained texture, or an
unknown recovered resource. It can run without Gradle or game classes:

```powershell
$shaderChecks = Join-Path $env:LOCALAPPDATA 'Temp/opencode/shader-packaging-checks'
New-Item -ItemType Directory -Force $shaderChecks | Out-Null
javac --release 21 -d $shaderChecks tools/VerifyDistribution.java tools/shader-packaging/ShaderPackagingChecks.java
java "-Djava.io.tmpdir=$shaderChecks" -cp $shaderChecks ShaderPackagingChecks
```

`BundledShaderResourcesTest` also exercises the actual adapter reader against all
41 imported files on the processed test classpath. The root-owned test run must
pass after rebuilding resources. A real-client startup/resource-reload check
should confirm the reported parser errors are gone, then exercise color,
motion, and menu blur to check native rendering and shader reload.
