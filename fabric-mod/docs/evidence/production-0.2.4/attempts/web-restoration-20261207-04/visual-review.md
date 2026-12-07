# Run 04 — NEEDS REVISION

Artifact SHA-256: `d723512332dbea3b66adcf79b100874f8bcb464a92e4ef3c40bb95db9b1242e3`.

All 91 scenes and 2141 recorded assertions passed; 22 real framebuffer PNGs were decoded and all 22 were visually inspected. The client exited with code 0 and all six restoration groups passed.

The expanded `09b-fps-hud-controls.png` reveals red numeric input backgrounds and missing field labels for valid saved values (70.0, 46.0, 1.0, 56 and 18). This is a visual/schema defect despite passing navigation and persistence checks. This run must not be exported as an accepted visual result.

Main menu, seasonal theme, both curtains, two local panorama changes, module/Inventory/Slot Binding navigation, nested toggles and keybind display, language selection, Minecraft Options and resizing were inspected. The narrow 375px clipping is the documented frozen CSS behavior. Remote avatar/Connecting status is not established by this offline run.

All input is programmatic synthetic. The frozen UI remains unchanged. The corrected adapter requires a new JAR, production transform and complete game run; original runtime/pixel equivalence is not established.
