# Run 05 — QA FAILED, partial visual inspection

Artifact SHA-256: `659bd7db74a57bf70babfe4a6328e063a403e7d1b99776da907c7cc752a08043`.

All 102 scenes completed, with 8 failed scenes in the newly added numeric edit sequence. The first failure was a test schema assumption: it searched for a NUMBER whose `value` was a JSON number, while the original text widget intentionally receives numeric strings. Dependent edit/reload checks then lacked the selected option and its saved file. All six restoration groups passed and the client exited normally with code 0.

The `09b-fps-hud-controls.png` screenshot was inspected: X, Y, Scale and Background Width labels are visible and the saved inputs no longer have the false red background. DOM checks confirm seven labeled mounted NUMBER controls with `aria-invalid=false` and no red error class. Lower controls require a scrolled capture, added to the next plan.

This failed run is not an accepted delivery. Correcting the external QA plan does not change the installed JAR. The next full run must verify numeric string values, actual DOM edits, disk persistence, remount and all screenshots. Input is programmatic synthetic; screenshots are actual Minecraft framebuffer PNGs. Original runtime/pixel equivalence remains unestablished.
