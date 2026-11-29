# F3 Display original-name roundtrip batch

Status: **blocked at compilation; no MATCH claim**. The five-source batch and
the one-source FPS probe both emit zero class files. The unchanged
`RecoveredClassVerifier.java` therefore has no candidate classes to compare
and was not run.

The manifest is `fabric-mod/tools/deobfuscation/roundtrip-batches/f3.json`.
Its release is **17**, because the original F3 owner and all 23 class entries
beneath its namespace use classfile major version **61**, minor **0**. Java 8
would not represent the supplied originals.

## Scope and ownership

The exact owner, identified by `F3_DISPLAY` in
`fabric-mod/docs/generated/native-module-traces.csv`, is:

```text
com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/
CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CRHICOOOCRHRIIHHOHHCRHICHIHROC/
CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class
```

Line breaks above are for display only. Its `getId()` has `ldc F3_DISPLAY` at
bytecode offset 0 and `areturn` at offset 2. The original owner's `<clinit>`
directly constructs the following five leaf helpers; this is the ownership
evidence for the candidate scope. They live in the owner's
`OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/` subpackage.

| Original helper simple name | Constructor label | Owner `new` offset | Owner `putstatic` offset |
| --- | --- | ---: | ---: |
| `ICOIIRIRRICCHHCCHRIHCHIROCOOHO` | Ping | 0 | 7 |
| `HRIIORRRCCIIHRRIOHOHHIHROCIOHI` | RAM | 10 | 17 |
| `CRRRHIIOROHIIOHRHHHRHOHIHCROHC` | FPS | 20 | 27 |
| `CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC` | GPU | 30 | 37 |
| `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` | Empty string; bandwidth methods | 40 | 47 |

These are the manifest's five sources, under
`decompiled/roundtrip-candidates/f3/sources/`. Candidate text matches the
existing readable source after normalizing line endings and trailing newlines.
No semantic fixes, replacements, guessed providers, or stubs were introduced.

`F3-DISPLAY-BATCH-01.md` was read as navigation guidance. Original owner
bytecode separately confirms the six factory children and their order:
`game_info`, `player_info`, `world_info`, `system_specs`, `target_info`,
`pie_chart`. The source/runtime description in that document was not used as
authority for new original behavior. Shared HUD/base/lifecycle/config sources,
Fabric runtime, original raw/readable/overlay sources, the original JAR,
shared tools, and Git were not edited.

## Actual compilation checks

Toolchain: Temurin `javac 17.0.19`, installed at
`C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/`.
All compilations use `--release 17`, `-proc:none`, `-implicit:none`, UTF-8,
an explicitly empty sourcepath, and only `lunar-original.jar` on the classpath.
Javac heap is capped at 768 MiB; original `javap` inspection uses 512 MiB.
Temporary files and outputs are directed beneath the assigned artifact root.

| Check | Exit | Errors | Emitted classes |
| --- | ---: | ---: | ---: |
| All five candidate helpers | 1 | 10 | 0 |
| FPS helper alone | 1 | 2 | 0 |
| Existing readable owner, read-only diagnostic probe | 1 | 74 total; first 30 logged | 0 |
| Eight original `javap -p -s -c -v` inspections | 0 each | 0 | Inspection only |
| Strict verifier | Not run | Compile gate failed | 0 available |

The first helper diagnostic is:

```text
package ...CRHICOOOCRHRIIHHOHHCRHICHIHROC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO clashes with class of same name
```

The original JAR contains both the F3 selector enum
`.../CRHICOOOCRHRIIHHOHHCRHICHIHROC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class`
and the helper package of the same name. An intermediate original class named
`CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC` also shadows import resolution, producing
`cannot find symbol` for `CRHICOOOCRHRIIHHOHHCRHICHIHROC`. These are original
binary naming collisions, not a reason to invent missing implementations.
The single FPS source reproduces the collision independently of the other
four candidates.

The owner probe also reports at source line 372 that its member class
`CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` is already defined: its simple name is the
same as its enclosing class. The original binary nested name is preserved as
evidence. No renaming or binary-metadata workaround was applied.

## Durable evidence and reproduction

Durable files are in `decompiled/roundtrip-candidates/f3/evidence/`:

- `evidence.json`: original JAR hash/class count, all 23 owned original
  class hashes/versions, candidate/raw/readable source hashes, compiler results,
  unchanged verifier hash, blockers, and limits.
- `selected-results.json`: compact selected scope with each original class
  hash, candidate source hash, null candidate class hash, explicit
  `COMPILATION_FAILED` / `NOT_RUN` status, and null differences. Null differences
  means no comparison occurred; it is not an empty successful diff.
- `commands.json`: exact executable, argv tokens, working directory, exit
  result, and log hashes for every compiler and `javap` invocation.
- `compile-attempt-01.log`, `compile-single-fps.log`, and
  `compile-owner-probe.log`: durable compiler diagnostics.
- `bytecode-refs.json` and `bytecode-excerpts.txt`: original member names,
  offsets, ownership references, and excerpts linked to original `javap` output.
- `checks.json`: final evidence consistency checks, candidate and diagnostic
  hashes, the unchanged manifest hash, zero emitted classes, and 14 protected
  input hashes rechecked without differences.

Full inspection and build artifacts are confined to
`fabric-mod/build/deobfuscation/roundtrip-agent-f3/`, including the original
`javap` files and all three empty class output directories. No giant
`original_only` list is copied into durable evidence.

To replay an exact recorded compile from the repository root, choose the
desired record from `commands.json`, create its recorded empty sourcepath,
output and temporary directories if absent, and invoke its native argv:

```powershell
$record = Get-Content -Raw decompiled/roundtrip-candidates/f3/evidence/commands.json |
    ConvertFrom-Json
$command = ($record.commands | Where-Object id -eq 'compile-single-fps').command
$argv = @($command.arguments)
& $command.executable @argv
```

The narrow safe source subset remains the five directly owned leaf helpers;
even the single FPS source remains blocked with this original-name classpath.
Further compilation work requires a separately authorized solution to the
original Java namespace collisions. Additional dependency JARs alone cannot
remove those collisions. The manifest is retained unchanged for coordinator
integration; `OriginalRoundtrip.java` remains coordinator-owned.

No structural parity, runtime equivalence, lost-original-source identity, or
whole-JAR recovery has been established. No original target classes were
loaded or executed.
