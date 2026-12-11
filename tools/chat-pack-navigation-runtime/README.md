# Saved chat, pack and navigation framebuffers

Run after the owned client has finished its assertions, restored its fixtures and
exited. Python 3 and Pillow are required. From the repository root:

```powershell
$jar = 'fabric-mod/build/libs/render-hud-0.2.7.jar'
$hash = (Get-FileHash $jar -Algorithm SHA256).Hash.ToLowerInvariant()
$run = 'fabric-mod/build/unique-navigation-run'
py -3 tools/chat-pack-navigation-runtime/verify.py $run --require-artifact $hash --output "$run/evidence/navigation-independent-verification.json"
```

The verifier requires all 39 world/owner/chat/pack/compass/wheel scenes. It checks
the copied JAR, launch/runtime/process hashes, completed passing assertions,
zero process exit without timeout, each scene PNG's recorded hash and dimensions,
and all four restoration reports. It independently reads 56 saved pixel samples
(12 chat image quadrants, 28 pack content tiles, 16 compass positions/gates), then
checks the area and diameter of the waypoint disks at GUI scale two. A failed or
interrupted run cannot produce a passing independent report.

The local compass flag has a separate full-frame PNG and projected-position
receipt. The verifier checks that this PNG equals the recorded scene framebuffer,
reads the original `danger.png` from the exact copied JAR, and independently
recounts opaque texels at its 10×10 physical-pixel extent.
It also rereads all four wheel icons from that JAR and checks their colored
framebuffer texels at the recovered small-wheel positions and 32px dimensions.
Source sampling accounts for bilinear filtering and each icon's alpha over the
world. These saved-pixel checks accompany the native input/lifecycle assertions.

The original wheel has full-screen segment hit areas and remembers the last
hovered segment. Its no-selection case requires opening/releasing without moving
away from the initial center. Key evidence uses synthetic Windows messages sent
to this process's verified GLFW HWND. GLFW key state and the normal 200 ms hold
dispatcher drive the wheel; WebOSR receives native pointer events. This exercises
the native message path without global desktop keyboard injection. It does not
establish physical hardware input or original-client pixel equivalence.
Each opening waits for 150 ms of released GLFW state before posting a new key
press so the normal tick dispatcher can observe the release between sessions.
While this fixture owns the wheel, its screen ignores desktop mouse movement
and buttons; explicit native WebOSR pointer events remain enabled. This isolates
the recorded scene from the user's shared pointer without moving or capturing
that pointer. Restoration releases the fixture's ownership. Normal wheel input
outside the opt-in evidence runner uses the usual screen event handlers.

The component's React passive cleanup can enqueue a mark after DOM removal.
The host waits across animation frames/deferred tasks and for pending bridge
commands to settle before activating a replacement session. The real-WebOSR
regression can be run without Minecraft from `fabric-mod`:

```powershell
./gradlew.bat -I tools/native-gui-delivery/adapter-checks.init.gradle deliveryCheckMarkerWheelDrain --offline --console=plain --max-workers=2
```

It extracts the current production drain expression, exercises 48 native pointer
selections and alternating cancellation/release ownership, and records callback
ordering in `build/wheel-drain-offscreen/result.json`. It reports its actual
bridge transport and does not replace GLFW/game or exact-artifact pixel evidence.

Selected module suites retain their catalog blockers and can report global
`passed=false` / `completeCoverage=false`. Their selected checks must still have
`finished=true` and `assertionsPassed=true`. The native GUI suite and production
transformation/full smoke supply separate exact-artifact delivery requirements.
