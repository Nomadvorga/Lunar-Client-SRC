# Setup failure, retained

The first helper launch was `python decompiled/roundtrip-candidates/client-session-v8/audit.py pin lunar-original.jar fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java decompiled/roundtrip-candidates/cycle-index-v7/class-index.json fabric-mod/docs/deobfuscation/roundtrip/SEVENTH-CYCLE.md decompiled/roundtrip-candidates/cycle-v8-coordination/README.md decompiled/roundtrip-candidates/client-session-v7` from the repository root.

The tool reported numeric exit **1** and this output:

```
Python was not found; run without arguments to install from the Microsoft Store, or disable this shortcut from Settings > Apps > Advanced app settings > App execution aliases.
```

No Python helper code executed, no protected input was read by it, and no target compiler hypothesis was consumed. The unused original `audit.py` is retained. The evidence workflow switched to the already installed Node.js executable; nothing was installed or downloaded. The shell's initial original/oracle/index hashes were observed at 2026-11-29T21:18:16Z, before substantive input reads; the durable Node pre-read pins follow. The coordination README was necessarily fully read before either hash observation.
