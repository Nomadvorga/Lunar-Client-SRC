# Source backup and restoration

This repository preserves the Fabric mod, UI recovery workspace, decompiled
source trees, reviewed source overlays, evidence, original render assets, and
the scripts needed to repeat the recovery steps. The original input JAR and
the WebOSR runtime needed by the current build are included. Earlier source
versions in `.baseline-snapshot/` are preserved for comparison and recovery.

## Restore a checkout

Install Git LFS before cloning, or run the following in an existing checkout:

```sh
git lfs install
git lfs pull
git lfs fsck
```

Git LFS stores `lunar-original.jar`, the bundled native DLLs, and the large
generated event-registration method coverage CSV. Keep those objects together
with the Git history when making another backup.

For the Fabric mod, use the pinned Java version in `fabric-mod/.java-version`
and follow `fabric-mod/README.md`. Use the Gradle wrapper in that directory.
For the UI workspace, use the pinned Node version in `ui-recovery/.nvmrc`,
run `npm ci` from `ui-recovery/`, and follow its README.

The original UI snapshots are intentionally included alongside `canonical/`
and `inputs/`: they preserve local variants and shared graphics used during
recovery. Raw decompiler output and reviewed overlays remain separate.

## Deliberately excluded

- Gradle/npm caches, downloaded production-smoke libraries and Minecraft assets.
- Build outputs, local game directories, logs, browser profiles, and IDE state.
- Agent session directories.
- Generated `ui-recovery/recovered/` output, as configured by its existing ignore rules.
- Local environment secrets, private SSH keys, and signing keystores.

Production-smoke dependencies are provisioned by the helper documented in
`fabric-mod/tools/production-smoke/README.md`. Other excluded generated outputs
can be recreated using their corresponding project instructions. This is a
source and recovery-material backup, not a byte-for-byte image of the workspace.

Keep a second independent copy of irreplaceable inputs and Git LFS objects.
Preservation here does not change the provenance or fidelity limits documented
in `README.md` and `RENDER-RECOVERY.md`.
