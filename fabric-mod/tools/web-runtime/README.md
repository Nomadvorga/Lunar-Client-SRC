# Original WebOSR / Ultralight backend

**Fabric integration 0.2.1:** the normal Gradle build now embeds this directory's
allowlisted runtime and `ui/` into the mod. `BundledWebRuntime` extracts it to a
content-addressed game-instance cache. The sidecar deployment described below
is an alternative low-level wrapper contract, not an extra install requirement
for `render-hud-0.2.1.jar`. `MenuController` uses Minecraft's texture upload path,
schema-aware `MenuBridge` dispatch and process-lifetime engine ownership.

The integrated Minecraft lifecycle intentionally does **not** call native
`close()` at client shutdown: that path was observed to fail-fast with a live
page in Minecraft. Standalone isolated checks still exercise explicit close.
Native access violations on the initial raw-GL upload path were removed by using
`NativeImageBackedTexture.upload()`. See `docs/VALIDATION.md` for actual game checks.

JDK **21.0.11**, matching the project's `.java-version`. No downloaded Java
dependencies are needed by the wrapper or these helpers. The implementation is
in `src/client/java/dev/renderhud/client/web/` and compiles in the existing
Fabric client source set without changes to Gradle.

## Extract the runtime

From the project root, set `LUNAR_PUBLIC_MULTIVER` to the authorized public
application-archive directory, containing `lunar.jar`, `ul-natives-x86-win.zip`,
`ul-resources.zip`, and `webosr-natives-x86-win.zip`. Run:

```powershell
java tools/web-runtime/ExtractRuntime.java "$env:LUNAR_PUBLIC_MULTIVER" tools/web-runtime/runtime
```

Equivalent Linux extraction, given copies of those same public archives:

```sh
java tools/web-runtime/ExtractRuntime.java "$LUNAR_PUBLIC_MULTIVER" tools/web-runtime/runtime
```

The helper reads only those four named inputs. It extracts exactly **37 original
`com.moonsworth.webosr` class files** into a deterministic `webosr.jar`; there are
no Lunar client classes in that JAR. `jdeps --multi-release 21` established that
their dependencies are only those classes and `java.base`.

The checked-in/extracted `runtime/` layout is:

```text
webosr.jar
SHA256SUMS
natives/
  WebOSR-Binding.dll
  UltralightCore.dll
  WebCore.dll
  Ultralight.dll
  msvcp140.dll
  msvcp140_2.dll
  msvcp140_atomic_wait.dll
  msvcp140_codecvt_ids.dll
  vcruntime140.dll
  vcruntime140_1.dll
resources/
  cacert.pem
  icudt67l.dat
  mediaControls.css
  mediaControls.js
  mediaControlsLocalizedStrings.js
```

`SHA256SUMS` records the original archive hashes and output hashes. Entry order,
JAR timestamps and manifest line endings are deterministic. The helper rejects
unexpected native/resource entries and a changed class count. Original inputs
are opened read-only. No account/configuration directory is read or copied.

The **10-DLL** package is the non-system PE import dependency closure. The unused
archive extra `msvcp140_1.dll` is omitted. Audit the machine type and imports with:

```sh
java tools/web-runtime/InspectNatives.java tools/web-runtime/runtime/natives
jdeps --multi-release 21 -s tools/web-runtime/runtime/webosr.jar
```

Optionally copy the canonical UI **byte-for-byte** into the deployment package:

```powershell
java tools/web-runtime/ExtractRuntime.java "$env:LUNAR_PUBLIC_MULTIVER" tools/web-runtime/runtime "$env:UI_CANONICAL_ROOT"
```

Set `UI_CANONICAL_ROOT` to the canonical `original/` asset root (the directory
with `index.html` and `static/index.js`). This creates `runtime/ui/`; it rejects
symlinks. The wrapper can also use that original root directly without copying.
The bridge JavaScript is supplied separately as a string and does not modify
canonical files.

## Exact host API

Public class: `dev.renderhud.client.web.WebOsrBackend implements AutoCloseable`.

```java
static WebOsrBackend initialize(Path runtimeRoot, Path uiRoot, String bridgeJs,
                               int width, int height, MessageListener listener)
        throws IOException;

void update();
Optional<PixelFrame> copyFrame();
boolean isReady();
Optional<String> loadError();
void resize(int width, int height);
void setDeviceScaleFactor(double scale);
void setFocus(boolean focused);

void mouseMove(int x, int y, int glfwModifiers);
void mouseButton(MouseButton button, boolean pressed, int x, int y, int glfwModifiers);
void mouseWheel(int deltaX, int deltaY, int x, int y, int glfwModifiers);
void key(int glfwKey, int scanCode, int glfwAction, int glfwModifiers);
void character(int codePoint, int glfwModifiers);

void mouseEvent(MouseButton button, MouseAction action, int x, int y, int webOsrModifiers);
void keyEvent(String text, int nativeKeyCode, String unmodifiedText,
              int virtualKeyCode, KeyAction action, int webOsrModifiers);

CompletableFuture<String> evaluate(String javascript);
void evaluateNoResult(String javascript);
void dispatchEvent(String name, String json);
void close();
```

- `MouseButton`: `LEFT`, `RIGHT`, `MIDDLE`, `NONE`.
- `MouseAction`: `DOWN`, `UP`, `MOVED`.
- `KeyAction`: `DOWN`, `UP`, `CHAR`, `RAW_DOWN`.
- High-level input accepts GLFW constants, with no LWJGL compile dependency.
  `key` translates them to Windows VK codes, including navigation, punctuation,
  function keys and keypad. GLFW actions are release=0, press=1, repeat=2.
  Enter/tab receive character events as well as key events.
- Mouse coordinates are browser-local coordinates, tested at device scale 1.
  Wheel deltas are **pixels**, so the host converts GLFW notches to its desired
  pixel scroll speed. Low-level input accepts the original WebOSR modifier mask.
- Sizes must be positive, with at most 16,777,216 pixels.
- `PixelFrame` accessors: `width()`, `height()`, `rowBytes()`, `sequence()`,
  `ByteBuffer bgra()`, and `int argb(int x, int y)`. The buffer is a read-only,
  independent, top-down **premultiplied BGRA8** snapshot. Sequence changes on
  native uploads; compare it to avoid uploading unchanged frames. `argb` packs
  those same premultiplied channels into an ARGB integer. The host must match
  premultiplied blending or unpremultiply before using straight-alpha blending.
  Native texture numbers are software-handler IDs, not OpenGL texture names.
- `evaluate` is asynchronous; keep calling `update()` and never join its future
  on the owner thread. Result semantics are `String(value)`, with undefined
  mapped to Java null; promises are awaited and JS errors reject the future.
  `dispatchEvent` parses the provided JSON and calls `lunarInternalAccept`.
- `initialize`, frame access, input, evaluation, resize and `close` run on the
  **same owner/render thread**. Call `update()` once per rendered game frame.
   Native rendering has a 120 FPS cap so a 60 Hz host receives a fresh surface on
   each frame; the old 60 FPS cap produced alternating 17/33 ms animation steps
   on Windows. Original Ultralight animation/scroll timer defaults are retained.
   This cap does not establish presentation at 120 Hz. `isReady` means document readiness,
  not successful completion of the game's payload/provider setup.
- Initialize **once per client lifetime**, keep the backend across screens, and
  close it at client shutdown. `close()` is idempotent. A second engine is
  rejected before entering the unsafe native recreation path.

### Game-action callback contract

```java
@FunctionalInterface
interface MessageListener {
    String onMessage(String name, List<String> arguments) throws Exception;
    default void onLog(String level, String message) {}
    default void onLoad(boolean ready, String url, String error) {}
    default void onCursor(String cursor) {}
}
```

The backend binds the original native `FunctionJS` as `lunarInternalInvoke`.
`window.lunar.onClick("button-id")` becomes
`listener.onMessage("onClick", List.of("button-id"))` during `update()` on the
owner thread. The native `String[]` arguments are preserved as strings; numbers
are coerced by the original bridge (`123` arrives as `"123"`). A listener return
string resolves the real JS promise to that string; return JSON text for a
payload. Java null resolves to undefined. Throwing rejects the JS promise.

For example, the host may implement:

```java
WebOsrBackend web = WebOsrBackend.initialize(runtimeRoot, uiRoot, bridgeJs,
        width, height, (name, arguments) -> gameBridge.invoke(name, arguments));
// In the render loop:
web.update();
web.copyFrame().ifPresent(frame -> uploadBgraSnapshot(frame));
```

`gameBridge` and `uploadBgraSnapshot` in this example are the host's integration
points. Payload schemas, game actions, screen navigation and texture upload
remain host responsibilities. The backend supplies the original-compatible
event-bus/bootstrap and runs `bridgeJs` once per document before/at document
readiness. Empty `bridgeJs` is supported. Only local `file:///` requests are
allowed; they map to `uiRoot`, with a separate reserved prefix for Ultralight's
five resources. No HTTP server is required.

## Offline tests and native smoke

Single command, from the project root, using only the installed JDK:

```sh
java tools/web-runtime/CheckRuntime.java
```

This compiles the real wrapper with `--release 21` and checks dirty rectangles,
row padding, premultiplied channels, frame lifetime and GLFW/VK translation.

Windows x86-64 native smoke, optionally including the canonical UI:

```powershell
java tools/web-runtime/CheckRuntime.java tools/web-runtime/runtime "$env:UI_CANONICAL_ROOT"
```

The runner uses separate child JVMs with `-Xcheck:jni`, disables crash core dumps,
and places native working/error files under the system temp `omnirush/` folder.
That temp parent must already exist. Its synthetic test document and compiled
check classes are generated under this tools directory, outside the runtime
package. A JVM failure is a failed command, including native process failures.

Checks actually passed on Windows x86-64 / JDK 21.0.11:

- Original DLL loading, Ultralight 1.4.0 / WebKit 615.1.18.100.1 initialization,
  filesystem/ICU loading with no game window or GL context.
- Original native `FunctionJS` callback and `PromiseJS._resolve` round trip.
- Injected JS, actual string/undefined/promise results, JS-error rejection,
  Java-to-JS event dispatch.
- Native red `ffff0000`, half-alpha blue `80000080`, clear `00000000`, confirming
  channel order and premultiplication rather than assuming them.
- Mouse move/click/wheel calls; key press/release; ASCII and Cyrillic character
  insertion; Escape VK mapping; 160x128 -> 200x150 resize; focus and shutdown.
- Canonical local module/CSS document load, software surface, native payload
  requests for `metadata`, `language`, `accounts`, `mods`, `settings`, `skyblock`,
  `waypoints`, `assetsClient`, `friends`, `conversations`, `hostedWorlds`,
  `colors`, `uiState`, `notification`, and `setActiveRoute("/")`.
- Existing Fabric check: `gradlew --offline --no-daemon compileClientJava test`.

The canonical check supplies no invented game payloads; it establishes actual
document/module execution and transport, not a complete populated menu or
Minecraft rendering integration. Minecraft was not started.

### Confirmed original-native limitations

1. `Browser.eval` returns a completed `NativeFuture`, but both `get()` and timed
   `get(...)` returned null for a string literal. The wrapper uses the tested
   `evalNoResult` + a second native `FunctionJS` binding, `__renderHudEval`, to
   return genuine evaluation results. It does not expose the broken future API.
2. Destroying and recreating the engine in one JVM caused native exit
   `0xC0000409` during the second initialization. The lifetime guard prevents
   this; reuse the same backend across screens.
3. A supplementary Unicode character event (U+1F600) was silently ignored by the
   original JNI binding. `character` explicitly rejects code points above
   U+FFFF. BMP characters were tested. No IME/composition API is present.
4. The supplied archives contain Windows x86-64 DLLs. Native startup on Linux
   and macOS is rejected; matching authorized native builds would be required.
   Portable Java compilation/pure checks have a Linux Docker recipe, but Linux
   Docker execution has not been tested here.

## Deployment / clean Linux Java verification

Build the mod through the existing Gradle build. Ship `runtime/webosr.jar`, all
10 DLLs, the five resources, and the canonical UI tree as a **sidecar directory**
in the game instance, for example `renderhud-web/` with `ui/` under it. Pass
those paths to `initialize`. The runtime JAR is intentionally not a Fabric mod
and should not be dropped into `mods/`: the wrapper loads it with a dedicated
URL class loader and resolves its DLLs by absolute path. No `java.library.path`
or full Lunar runtime is required. `SHA256SUMS` is useful for package auditing.

Minimal clean-Linux verification using the pinned JDK image, project root as
the build context, and no remote Java dependencies:

```sh
docker build -f tools/web-runtime/Dockerfile -t renderhud-web-check .
docker run --rm --network none renderhud-web-check
```

The image compiles/tests the wrapper, not Windows native rendering. The main
project Dockerfile/README continue to describe the complete Fabric build.
