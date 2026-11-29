# Synthetic API compiler dependency view

`tools/deobfuscation/SyntheticApiCompiler.java` is an independent JDK 8-compatible
JSR199 worker. It preserves the existing worker's exact class/package lookup
exclusions and adds explicitly requested, hash-pinned synthetic-method views on
`StandardLocation.CLASS_PATH` only. Shared tools and the original archive are not
modified. No target class is loaded or executed.

## Integration interface

Build the worker with a full JDK and launch it using the actual desired compiler
JDK's `java` executable. `ToolProvider.getSystemJavaCompiler()` therefore selects
that JDK's compiler. The CLI is:

```text
SyntheticApiCompiler --arguments <UTF8-NUL-file> --source-count <N> --hidden-classes <comma.binary.names> [--visible-synthetic-methods <UTF8-NUL-specfile>]
```

The arguments file contains compiler options followed by exactly `N` explicit
source paths, matching `OriginalSourceCompiler`. Both files use UTF-8 without a
BOM, NUL **between** records, and no trailing NUL. An empty visibility file means
no requests. Omitting the visibility option also disables all dependency views.
An empty hidden-class string is supported. Duplicate exclusions and options are
rejected.

Each visibility record has exactly this schema:

```text
owner#name#descriptor#expectedOriginalClassSha256
```

- `owner` is the **dotted binary name**, with `$` for nested classes. Slash-form
  owners, empty segments, `..`, backslashes, drive paths and URI spellings fail.
- `name` is the explicit original method name. Constructors are unsupported.
- `descriptor` is the entire JVM method descriptor, including its return type.
  Object types inside descriptors use `/`; descriptors are not split or guessed.
- The hash is exactly 64 lowercase hex digits, calculated from the entire
  unmodified original dependency `.class` entry, not from the enclosing JAR.

For example:

```text
dep.Base#api#()Ljava/lang/Object;#cba8e2f5518b2445cb9817b68a3e685ce48348f405fa4e647f989e1284a2c2e7
```

The coordinator may serialize an optional manifest `visibleSyntheticMethods`
string list directly with `String.join("\u0000", list)` and UTF-8. It should hash
the spec and worker source, select this worker only when appropriate, retain its
stdout/stderr and exit status, and continue comparing every emitted class with
the unchanged strict oracle, including partial output after compilation failure.
No coordinator or runner changes are included here.

Annotation processing and implicit source compilation remain disabled with
`-proc:none -implicit:none`. The option allowlist is unchanged:
`-g:none`, `-encoding`, `--release`, `-source`, `-target`, `-sourcepath`,
`-classpath`, `-d`, and the two required guards. Processor/plugin and unsupported
options fail. Options cannot repeat. Existing empty-sourcepath isolation is used
by the reproduction commands.

## Validation and audit

Before returning a view, the worker validates the original SHA-256, parses the
bounded class structure, checks its exact internal owner, rejects duplicate
physical methods, resolves each requested name **and** descriptor uniquely, and
requires `ACC_SYNTHETIC`. Every requested owner is preflighted, including unused
ones, so missing dependencies or methods cannot quietly disappear. An owner
cannot be simultaneously hidden and visible. Duplicate requests and conflicting
per-owner hashes fail.

The only authorized edit is clearing bit `0x1000` of the requested method's
two-byte access flags. A complete byte comparison checks that the sole changed
byte for each method is the high access-flags byte, XOR `0x10`. All other bytes,
including low flags, method bodies, descriptors, metadata and constant-pool
entries, must remain identical. The view is parsed again before it is returned.
Requests never cause methods, stubs, fallbacks or remapping to be generated.
`ACC_BRIDGE` requests are conservatively rejected with an explicit limitation;
the worker never silently clears that bit.

Bounds: 16 MiB per dependency class; 128 MiB total unique dependency-view input;
1 MiB request file; 128 requested owners; 512 requested methods; 128 exclusions;
512 explicit sources. Parsing checks constant-pool tags/references, member
descriptors/uniqueness, attribute boundaries, `Code` lengths and exception-table
bounds. Unknown attribute payloads remain opaque and byte-identical. This is a
bounded structural parser, not a replacement JVM bytecode verifier. javac still
validates the class structures it consumes. No class loader is used to validate
or execute target code.

The audit is line-oriented stdout:

```text
visible_synthetic_method_requested=<exact schema record>
synthetic_api_view={"owner":"dotted.name","originalSha256":"...","viewSha256":"...","classLength":123,"methods":[{"name":"...","descriptor":"...","accessFlagsOffset":42,"changedByteOffset":42,"oldFlags":4097,"newFlags":1}]}
visible_synthetic_method_observed=<exact schema record>
visible_synthetic_method_unused=<exact schema record>
```

Offsets are zero-based byte offsets in the dependency class, not in the archive.
`observed` means javac opened the view's dependency input stream; preflight and
package enumeration alone do not count. It does **not** mean javac invoked the
method or that an inherited blocker was solved. Unread requests are reported
individually as unused, with requested/observed totals. A compilation error
retains exit code 1. Invalid requests fail with a nonzero exception exit.

The summary explicitly separates `dependency_view_rewriting=true` from
`classfile_rewriting=false` / `generated_class_rewriting=false`, and records
`original_class_or_jar_writeback=false`. The former describes in-memory compiler
dependency views; the latter flags describe original/generated output artifacts.
No dependency-view `.class` is written by the worker. Only javac writes its
ordinary generated source outputs.

## Reproduction

From the repository root, using the installed local JDKs:

```powershell
pwsh -NoProfile -File decompiled/roundtrip-candidates/synthetic-api-compiler/reproduce.ps1
```

The script compiles the worker and test harness using actual JDK 8, runs fixtures
on actual JDK 8 and JDK 17, compares generated classes with the unchanged
`RecoveredClassVerifier`, exercises the original-worker/no-flag/empty-spec CLI
controls, checks unused/conflicting requests, and trials an owned copy of FPS
with actual JDK 17 against the unchanged original-name dependencies.
All class outputs are isolated under
`fabric-mod/build/deobfuscation/roundtrip-agent-synthetic-api-compiler/`.
Durable commands, hashes, logs, view deltas and result JSON are retained under
`decompiled/roundtrip-candidates/synthetic-api-compiler/evidence/`.

To repeat only the improved FPS trial after a completed worker proof, use a new
output ID (the recorded completed worker run is `proof-01`):

```powershell
pwsh -NoProfile -File decompiled/roundtrip-candidates/synthetic-api-compiler/fps-v2-trial.ps1 -WorkerRunId proof-01
```

## Measured result, 2026-11-29

**The inherited synthetic implementation blocker is removed. FPS compilation
remains blocked. No recovered FPS class or strict FPS match is claimed.**

The worker compiled with actual `javac 1.8.0_492`. The same worker/harness passed
**56 checks on JDK 8 and 56 on JDK 17**. The fixture's synthetic concrete
implementation was ignored by ordinary javac; requesting its single flag view
allowed the unchanged subclass source to compile. The generated subclass had
only `<init>()V`, no added forwarding implementation, and was byte-identical to
its plain-dependency control. An additional synthetic `spare()` method in the
same dependency was not requested and its bytes remained unchanged.

Both JDKs' view/control/bridge-probe outputs, and all successful CLI trials,
were passed to the unchanged strict verifier: **11 oracle invocations, all exit
0 / selected-scope MATCH**. Negative tests cover hash, absent method, wrong
owner, nonsynthetic method, duplicate physical/spec members, malformed class
structure, unsafe owner/descriptor paths, invalid descriptors, and option
guards. Public CLI tests prove original-worker/no-flag/empty-spec output
identity, hidden-visible rejection, and an unused request reported as requested
1 / observed 0. The no-flag and empty-spec workers report no dependency rewrite.

The fixture bridge probe is deliberately separate: with only `ACC_SYNTHETIC`
cleared and `ACC_BRIDGE` retained, **both tested JDKs compiled it**, with output
identical to the control. This does not demonstrate universal bridge visibility;
bridge requests remain explicitly unsupported by the worker. The actual FPS
implementation is `0x1001` and has no bridge bit.

Actual JDK 17.0.19 trials used the unchanged original JAR plus the existing
Fastutil dependency, release 17, an empty sourcepath and 768 MiB heap limits:

| Owned source copy | No view | With exact view | Emitted FPS classes |
| --- | ---: | ---: | ---: |
| First-cycle FPS, original one-entry hide list | 10 errors | 9 errors | 0 / 0 |
| Completed FPS-v2 source, its two-entry hide list | 3 errors | 2 errors | 0 / 0 |

In each pair, the inherited-method diagnostic disappears and javac reads the
requested view. The remaining FPS-v2 diagnostics are the unresolved settings
parameter through the required Boolean-option class/package collision, and
the associated `void` versus generic `T` return diagnostic. Their independence
is not established. The required Boolean option class was **not hidden**.
The unchanged strict oracle did not run for FPS because both trial pairs emitted
zero classes; per-selected-class differences and recompiled hashes are `null`.

The exact FPS dependency view has length **42,140 bytes** and changes only byte
**40,508**, the high byte of the requested method's access flags:

```text
owner: com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
name: RRHOIIORCCIIIOHRICCCOIRCCORIII
descriptor: ()Lcom/moonsworth/lunar/client/ORHHHIOORROROCCHCIRHHCIHHHIHRC/HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
flags: 0x1001 -> 0x0001
original SHA-256: 63d8d597c90723e02ad1814426594d9b66bc2efaa0faf6e04ed7ac6f6dc4f973
view SHA-256:     435766c7eff818c391a8059a9d6d4bd0a8cd36a1df1e4dfcf82d9dfaf9faba17
worker SHA-256:   143106739fa6b5be3d5c26aaca67fa3c7d76a17fb1757962fb32d58078b8b94a
request-file SHA-256: 3bfa7fe6b3378b5ff2bc22f02361d4726e4c943eaad5957f6d9b416e4ef96e5c
```

The original source copy remains SHA-256
`6920bd0e2dd7a2a10b1903961f1b8a6526943bbb72c75a0ccaaa1cb3074c0d53`;
the improved FPS-v2 copy remains
`f5da77b5cc06ed7bb1cad59bb64ba93dc30ddf21b6a47b59ea14d57b6922af38`.
The original archive remains
`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.
Before/after input hashes match in both proofs.

Durable evidence entry points:

- `decompiled/roundtrip-candidates/synthetic-api-compiler/evidence/proof-01/summary.json`
  and `commands.json`: the completed JDK8/JDK17 fixture, CLI and first-cycle FPS
  proof. The server restart interrupted only final durable-file copying; saved
  command-log hashes were revalidated and the copies/summary completed without
  rerunning any completed test.
- `evidence/proof-01/fixture-jdk{8,17}-view-strict.json`: unchanged-oracle reports,
  exact generated hashes and MATCH results.
- `evidence/proof-01/fps-visible-synthetic.stdout.log`: exact original/view hashes,
  byte offsets, flags, requested/observed method and compiler-output safeguards.
- `evidence/fps-v2-proof-01/results.json`, `commands.json`, and paired
  `baseline.*.log` / `visible-synthetic.*.log`: improved-source trial, actual
  compiler version, exact two remaining diagnostics and protected-input hashes.

No shared compiler/coordinator/runner, original dependency or other agent's
candidate was edited. No target execution, network, download, Gradle, Git command
or additional agent was used.
