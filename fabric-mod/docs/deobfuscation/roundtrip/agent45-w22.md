# Agent45 w22 coordinator review

## Scope and pins

- Candidate root: `decompiled/roundtrip-candidates/agent45/w22/`.
- The worker's terminal inventory covers 105 files and intentionally excludes
  `evidence/inventory.json`; the coordinator review adds an exhaustive
  repository-relative inventory covering the package and this handoff.
- Original JAR: `lunar-original.jar`, SHA-256
  `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.
- Unchanged strict verifier SHA-256:
  `89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87`;
  policy `resolved-class-structure-v1`.
- The worker's historical baseline was 652, but admission disjointness was
  checked against the current append-only admission-018 total of 660.

## Accepted recovery

The coordinator admits one ordinary singleton source unit:

`com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/RHRIIIOICIOOICOHOIHHIIRORHORIR/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class`

The source snapshot is 228 bytes with SHA-256
`1bf8e6a435214e990f6e505e36cf0d7d0d01b270c257097a2b1713b9389b8e5b` and is
byte-identical to the corresponding `decompiled/render-complete/raw` source.
The JDK 17.0.19 compiler used `--release 17`, `-proc:none`, `-implicit:none`,
an empty sourcepath and only `lunar-original.jar` on the classpath. Compilation
exited 0 and emitted exactly the selected class. The unchanged strict verifier
selected one class and reported one `MATCH`, with zero mismatches, unresolved
classes, missing originals or errors; target classes were not loaded or
executed. The emitted class is 200 bytes with SHA-256
`2fcc575390e8c915e747737c5c8581b1e48512166c9c2bb95820d4b31e105fec`; the
independently read original JAR member is 200 bytes with SHA-256
`d2d0e21e8dd4ffaac56a216495bdbee68b8bc1aba97339924ca98c455b6f65b7`.

## Preserved unresolved owner

The separate `bridge-style` owner was not admitted. Its unfiltered compile
failed on a package/class clash and unresolved authentic bridge return type;
the retained hidden-classpath retry still failed without that source. Both
attempts, manifests, diagnostics and invocation records remain under
`evidence/trial-01/` and `evidence/trial-02/`. No stub or guessed dependency
was introduced.

This is a scoped structural source-recovery admission only. It does not prove
source-text identity, runtime behavior, dependency/runtime closure, standalone
client compilation or whole-client readiness; readiness remains UNKNOWN.
