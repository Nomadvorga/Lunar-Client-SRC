# Installed-JAR production smoke

Run from the **project root with the pinned JDK 21** (`.java-version`). This helper
uses only the JDK: no launcher installation, accounts, Node packages, or Gradle
classpath export is required.

## Commands

Offline helper tests (no downloads or Minecraft boot):

```sh
java tools/production-smoke/ProductionSmoke.java --self-test
```

Build the installing artifact with the project's normal `remapJar` task, then
substitute its exact filename below:

```sh
java tools/production-smoke/ProductionSmoke.java --jar build/libs/render-hud-<version>.jar --loader 0.19.5 --mode transform
```

The first invocation provisions inputs. Repeat completely offline after setup:

```sh
java tools/production-smoke/ProductionSmoke.java --jar build/libs/render-hud-<version>.jar --loader 0.19.5 --mode transform --offline
```

The same commands work in PowerShell. Select the JDK through `JAVA_HOME`/`PATH`;
the helper intentionally rejects other Java major versions. To check the
project's original loader too, use `--loader 0.16.10`.

Full graphical menu smoke (Windows x86-64 with a working display/GPU and the
mod's bundled WebOSR backend):

```sh
java tools/production-smoke/ProductionSmoke.java --jar build/libs/render-hud-<version>.jar --loader 0.19.5 --mode full
```

Full mode provisions Minecraft assets as well. Add `--offline` on subsequent
runs. The parent-owned `MenuController` must enable its existing `MenuSmoke`
when `Boolean.getBoolean("renderhud.gameSmoke")` is true, including production.
The launcher sets that property only in full mode. Default timeouts are 120
seconds for transformation and 300 seconds for full mode; override with
`--timeout <seconds>`.
The effective limit is recorded as `timeoutSeconds` in `result.json`.
The project's Gradle task forwards `-PproductionSmokeTimeout=<seconds>`; for a
slow first graphical boot, use:

```sh
./gradlew --offline --no-daemon productionArtifactSmoke -PproductionSmokeMode=full -PproductionSmokeTimeout=600
```

On Windows use `gradlew.bat`. The override must be a positive integer; it changes
only the child-process deadline, not the loader, artifact or success criteria.

## What is checked

* A snapshot of the actual installing JAR goes into a fresh synthetic `mods/`.
  Sources and named/dev mixin bytecode are rejected. The installed SHA-256 is
  recorded, and Fabric's `renderhud` mod origin must be that snapshot.
* `KnotClient` runs with `fabric.development=false`, the **official** Minecraft
  1.21.4 client JAR, intermediary mappings, and production Fabric libraries.
  Fabric remaps Minecraft itself inside the synthetic game directory. Loom
  launch configuration, named game JARs, and remapped development mods are not
  used. The original aggregate Fabric API JAR supplies its own nested modules.
* A generated, test-only pre-launch mod asserts non-development mode, runtime
  namespace `intermediary`, selected loader version, and installed artifact
  identity. It loads `net.minecraft.class_310` through Knot without class
  initialization, then requires the injected `renderhud$originalMenu` handler.
  This executes real Mixin target validation, including string selectors and
  refmaps. Missing/disabled mixins cannot produce a successful result.
* Transform mode exits successfully only after these checks, before GL/window
  startup. This checks production transformation/linking, not UI rendering.
* Full mode continues into Minecraft. Success additionally requires exit code
  zero, the existing `MenuSmoke` result with `passed: true` and nonempty checks,
  and all four nonempty screenshot files. A normal boot, missing dev-gate
  removal, a timeout, or a stale screenshot cannot count as a full smoke pass.

Only the offline synthetic player `MenuSmoke` is supplied, with a deterministic
offline UUID and dummy access token `0`. No external game directory or launcher
account configuration is read. `--offline` controls provisioning. Full mode
also supplies local loopback auth/session endpoints so Mojang key/profile lookups
complete deterministically; the smoke validates the bundled local WebOSR UI
rather than external account/session services.

## Inputs and outputs

`inputs.lock.json` pins Minecraft metadata, intermediary, original Fabric API,
and the libraries from Fabric's **0.19.5** and **0.16.10** launcher profiles.
Sources for the lock are the public endpoints:

* `https://meta.fabricmc.net/v2/versions/loader/1.21.4/<loader>/profile/json`
* `https://maven.fabricmc.net/` (artifact SHA-1 sidecars)
* `https://piston-meta.mojang.com/mc/game/version_manifest_v2.json`

The pinned Minecraft metadata transitively pins each Mojang library and asset
by SHA-1. Downloads use HTTPS and verify the expected digest before installation.
Fabric's ASM versions override Mojang's older ASM rather than adding duplicate
classes. To update inputs, deliberately update the lock from those public
metadata/checksum sources, then rerun both modes.

Matching inputs are first **copied**, with checksum validation, from the
project's `.gradle-user/caches/modules-2/files-2.1` and Fabric Loom Minecraft/
asset caches. Original caches are only read. Missing inputs are downloaded into
`tools/production-smoke/libraries/` or `metadata/`; the project's selected
Fabric dependency is not changed.

All generated files are ignored by this directory's `.gitignore`:

```text
tools/production-smoke/
  libraries/                       checksum-verified production inputs/assets
  metadata/                        pinned official version metadata
  self-test/                       disposable helper-test outputs
  run/<loader>/<transform|full>/
    artifact.json                  source path and tested snapshot SHA-256
    classpath.txt                  one exact production dependency path per line
    launch.args                    exact JVM/game arguments, JDK argfile syntax
    console.log                    combined child stdout/stderr
    transform-result.json          probe's runtime assertions and injected method
    result.json                    overall pass/failure, timeout and exit code
    game/                          recreated synthetic instance on every invocation
      mods/                        installing JAR, original API, test-only probe
      .fabric/                     Fabric's own runtime-remapped Minecraft/cache
      menu-smoke/                  full mode's result.json and four screenshots
```

The helper launches the same JDK that runs it, uses `game/` as the child working
directory, and removes inherited Java-option/classpath environment overrides.
`launch.args` can be inspected or rerun with `java @<path-to-launch.args>` from
that same synthetic `game/` directory. It contains generated absolute paths for
the current checkout; regenerate after moving the checkout or changing JDKs.

## Minimal parent Gradle wiring

No runtime dependency export/task or extra Gradle dependency is necessary.
The parent may add this task to its own `build.gradle`:

```groovy
tasks.register('productionArtifactSmoke', JavaExec) {
    dependsOn 'remapJar'
    javaLauncher = javaToolchains.launcherFor {
        languageVersion = JavaLanguageVersion.of(21)
    }
    workingDir projectDir
    mainClass = 'tools/production-smoke/ProductionSmoke.java'
    args '--jar', tasks.named('remapJar').get().archiveFile.get().asFile.absolutePath,
         '--loader', '0.19.5',
          '--mode', providers.gradleProperty('productionSmokeMode').getOrElse('transform')
    def timeout = providers.gradleProperty('productionSmokeTimeout')
    if (timeout.isPresent()) args '--timeout', timeout.get()
    if (gradle.startParameter.offline) args '--offline'
}
```

Then run `./gradlew productionArtifactSmoke` (or `gradlew.bat` on Windows).
`--offline` uses only previously provisioned inputs. For full mode, add
`-PproductionSmokeMode=full`. Keep the ordinary project's loader selection
independent of this production-runtime test.
