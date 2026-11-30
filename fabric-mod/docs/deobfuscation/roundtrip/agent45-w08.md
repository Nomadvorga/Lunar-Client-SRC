# Agent45 w08 round-trip candidates

Two complete Java owner candidates are preserved under `decompiled/roundtrip-candidates/agent45/w08/`.

- `IAnimatorFactory.java` — exact original-name source copy; JDK 21 `javac --release 17`; `STRUCTURAL_MATCH`.
- `SoundKeyframeEvent.java` — exact original-name source copy; JDK 21 `javac --release 16`; `STRUCTURAL_MATCH`.

Each candidate has its manifest, exact source copy, complete run evidence, compiler arguments and logs, generated class tree, complete unchanged `class-equivalence.json`, and `report.json`. Both runs used only `lunar-original.jar` as the classpath supplier with an empty source path, `-proc:none`, and `-implicit:none`; the dependency proof records the required imported class entries and their presence in that unchanged JAR.

Both runs compiled with exit 0 and verified with exit 0. Each strict report selected one class and matched one class with zero mismatches, missing classes, or unresolved dependencies under `resolved-class-structure-v1`. No compilation or verification attempt failed; the preflight claim rejections are recorded separately in `attempts.json`.

The original JAR SHA-256 is `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`; the verifier source SHA-256 is `89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87`. No runtime or target execution was performed.