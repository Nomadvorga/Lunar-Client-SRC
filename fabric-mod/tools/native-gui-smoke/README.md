# Native GUI evidence runner

Opt-in Minecraft 1.21.4 production evidence for queued RightShift → HUD editor → MODS, global SETTINGS category children, WAYPOINTS CRUD, visibility, validation, identity and page remounts. It uses actual native screen handlers, live registered owners, saved JSON and real framebuffer PNGs. Inputs, the new flat world and waypoint data are explicitly synthetic.

`RenderHudClient` calls this inside the existing `END_CLIENT_TICK` callback, outside the `menus != null` condition:

```java
NativeGuiEvidence.tick(client);
```

The hook is inert unless `-Drenderhud.nativeGuiEvidence=true` is set. The launcher uses a synthetic username within Minecraft's 16-character limit and accepts only a fresh game directory with no existing worlds. Minecraft may create an empty `saves` directory during startup. The launcher does not build the mod.

Run from PowerShell 7 after producing the production JAR:

```powershell
./tools/native-gui-smoke/Invoke-Evidence.ps1 `
  -BaseArguments 'D:/path/to/production-offline-baseline.args.jsonl' `
  -Artifact './build/libs/renderhud.jar' `
  -RunDirectory './tools/native-gui-smoke/run/unique-run'
```

`BaseArguments` must contain one JSON string per line, a production `KnotClient` main class, `--gameDir`, and the synthetic offline `--accessToken 0`. Its game directory supplies only `mods/fabric-api.jar`; its vanilla/Fabric libraries and assets remain referenced by the baseline classpath. The launcher creates a new game directory, installs the specified JAR and Fabric API, removes other evidence properties and quick-play destinations, and writes an artifact/run identity marker. Existing run directories are refused. A graphical Windows desktop, installed Java 21 and Node.js are required.

The client creates its own named flat world through vanilla's Create button and applies synthetic commands there. It queues `KeyBinding.onKeyPressed(InputUtil.fromKeyCode(GLFW_KEY_RIGHT_SHIFT, 0))` and waits for the normal root tick loop to open `HudEditorScreen`; it never substitutes a direct `openHudEditor()` call. HUD movement compares the actual last painted FPS box, its live `FpsModule.Settings.hud` binding and the saved bridge JSON. The evidence also covers global raw input, scale choice arrows, performance slider/toggle persistence and the actual menu key binding; waypoint settings keybind/slider/toggle, staged editor controls including ARGB/SV/hue/alpha, save, visibility, rejected NaN/blank-name/duplicate edits, identity-preserving edit, fresh shell/page remount, deletion cancellation, confirmation and empty remount.

The client snapshots original config files and options before scenarios, restores changed live owners in its finish path and restores exact original file bytes/existence. The launcher repeats filesystem restoration **after Java exits**, so shutdown saves cannot leave fixture config behind. Backups and a hash-bound restoration manifest are retained. The verifier requires both restoration receipts and compares the restored files independently. A timed out or incomplete client run fails even if filesystem cleanup succeeds.

Outputs under `<RunDirectory>/evidence/` include `result.json`, `result.sha256`, `screenshots/`, per-scene `states/`, `restoration-manifest.json`, `originals/`, `post-shutdown-restoration.json`, and a generated `index.html` gallery. The containing run directory retains `launch.json`, `process.json`, launch arguments and console logs. Keep the entire run together for verification:

```powershell
$hash = (Get-FileHash './build/libs/renderhud.jar' -Algorithm SHA256).Hash.ToLowerInvariant()
node ./tools/native-gui-smoke/Verify-Evidence.cjs './tools/native-gui-smoke/run/unique-run/evidence' $hash
```

The verifier checks artifact identity, required scenarios/assertions, state hashes and owner/disk equality, PNG hashes, chunk CRCs, full decompression and row filters, dimensions and sampled image variation, and exact post-shutdown restoration. It generates a local gallery only after all checks pass. Hashes bind the submitted files to the selected artifact and detect inconsistency; they are not a cryptographic attestation of the machine that ran the client.

Tooling checks that do not launch or build Minecraft:

```powershell
node --check ./tools/native-gui-smoke/Verify-Evidence.cjs
node --test ./tools/native-gui-smoke/Tooling.test.cjs
./tools/native-gui-smoke/Tooling.Tests.ps1
```

The Node tests use explicitly synthetic in-memory PNG buffers to check decoding, all five PNG filters, corrupt/truncated/uniform-image rejection, and agreement between Java's planned scenarios and the independent verifier. The PowerShell checks parse the launcher and exercise its restoration function against disposable synthetic files, including empty originals, originally absent files, shutdown rewrites and corrupt-backup rejection before mutation. These checks do not establish that the Java runner compiles or that a client run passes.

Coverage is representative. Page remount uses a fresh shell and fresh pages over the same live owner; it does not restart the process or reload the manager from disk. No physical-input, multiplayer/proxy identity, original-client pixel equivalence or automated visual-fidelity claim is made. Disabled controls without a live owner are not made writable for evidence.
