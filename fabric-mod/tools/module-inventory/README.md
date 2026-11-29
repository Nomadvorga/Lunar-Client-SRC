# Exact decompiled module-option inventory

A standalone **Java 21 source launcher**, using only the JDK's public compiler
tree API. It parses the explicitly supplied sources without resolving imports,
compiling, evaluating expressions, loading client classes, or running their code.
The fixtures are synthetic; no whole decompiled classes or original JARs are
included here.

## Setup, test, run

Run from the `fabric-mod` project root. Use the project's pinned full JDK
**21.0.11+10** (`.java-version` specifies 21.0.11; the existing Dockerfile pins
`eclipse-temurin:21.0.11_10-jdk-jammy`). Put that JDK's `bin` on `PATH`, or invoke
its `java` directly. There are no dependencies to install or resolve, no extra
lockfile. Gradle `check` runs the offline fixtures through `moduleInventoryChecks`;
the launcher can also run independently as shown below.

Command help:

```sh
java tools/module-inventory/ModuleInventory.java --help
```

The single offline test command (no decompiled input needed):

```sh
java tools/module-inventory/ModuleInventory.java --self-test
```

Generate both artifacts from the supplied sibling source tree:

```sh
java tools/module-inventory/ModuleInventory.java --source-root ../decompiled/render-complete/readable/com/lunarclient/apollo/mods/impl --registry ../decompiled/render-complete/readable/com/lunarclient/apollo/mods/Mods.java --csv docs/generated/module-options.csv --json docs/generated/module-options.json
```

These commands also work in PowerShell. All input/output paths are explicit;
substitute your own paths if the read-only inputs are elsewhere. The optional
`--registry` verifies exact equality with `Mods.ALL_MODS` (including duplicate,
missing, and extra class checks). Omitting it inventories the source directory
without making a registry-coverage claim.

Only the two requested output paths are written. Output parents are created
after source validation succeeds. Output locations within the source root or
aliasing the registry are rejected. Symlinks in the source tree are rejected,
and UTF-8 inputs must decode without replacement characters. Argument or input
errors exit with status 2 and a diagnostic; successful extraction and self-tests
exit with status 0. Source-launcher compiler/runtime errors also exit nonzero.

For an independent Linux self-test in a container (image must already be
available to run offline):

```sh
docker run --rm --network none -v "$PWD:/workspace:ro" -w /workspace eclipse-temurin:21.0.11_10-jdk-jammy java tools/module-inventory/ModuleInventory.java --self-test
```

Deployment consists of keeping the CSV/JSON under `docs/generated/`; no client
build or runtime integration is needed. Regeneration requires the separately
provided read-only decompiled inputs. The self-test and consumption of the
generated inventory do not.

## Artifact contract

Each CSV row / JSON `options` entry contains:

| Field | Meaning |
| --- | --- |
| `moduleId`, `node` | Decoded Java string literals from `.node(moduleId, node)`, never inferred from filenames or field names. |
| `moduleIdExpression`, `nodeExpression` | Original source spellings, including Java escape sequences. |
| `moduleClass`, `field` | Declared holder class and option field identifier. |
| `optionKind`, `type` | `SimpleOption` / `NumberOption` and its generic value type, checked against `TypeToken.get(T.class)`. |
| `defaultExpression` | Exact argument to `.defaultValue(...)`; absent call is JSON `null` / empty CSV cell. |
| `minExpression`, `maxExpression` | Exact bound arguments; JSON `null` / empty CSV cell for unbounded `SimpleOption` declarations. |
| `notifyClient` | Whether the builder chain contains a zero-argument `.notifyClient()` call. |
| `source`, `line` | Portable `/`-separated path relative to `--source-root`, and 1-based line where the field's declared option type starts (excluding preceding annotations). |

Expressions are verbatim source slices, including parentheses, constructor
arguments, comments within expressions, escapes, and internal whitespace/line
endings. For example, `new Color(0, 0, 0, 111)` remains that expression; it is
not converted to hex/ARGB. `Float.valueOf(1.0f)`, arithmetic, and symbols remain
uninterpreted. An explicit `.defaultValue(null)` is the **string** `"null"` in
JSON, distinguishable from an absent default expression.

CSV uses a header and standard doubled-quote escaping; multiline expressions
remain quoted fields. JSON escapes control characters. Both files use UTF-8
without a BOM and LF record framing (verbatim expression content may contain
CRLF). JSON also contains per-module counts, total/type counts, findings, and
SHA-256 digests of every input file, including the optional registry. Digests
cover the original bytes, so changing input line endings changes provenance.

Options are sorted lexically by `(moduleId, moduleClass, node, field)` using
Java's locale-independent string ordering. Modules use `(moduleId, moduleClass)`;
source digests use relative path order; type counts use type-name order.
There are no timestamps, absolute input paths, filesystem discovery-order
dependencies, or expected-total constants. Each extraction prints SHA-256 for
both output byte streams. Repeat the generation command with identical inputs
and the pinned JDK: both hashes must match.

## Validation boundaries and offline fixtures

This is deliberately a bounded declaration parser, not a general Java type
checker. Every `.java` file under the source root must contain exactly one
matching `Mod*` class. Every field must be a supported public static final
option declaration. Constructors may be empty or contain `super()`; empty
static blocks are accepted. Inheritance, helper fields, methods, nonempty
initializers, nested classes, unsupported option kinds/types/casts/factories or
builder methods fail explicitly instead of reducing the inventory silently.

Supported value types are Boolean, Integer, Float, Color, Double, Long, and
String. NumberOption requires a numeric type and both bounds. Parentheses,
the decompiler's builder casts, multiline chains, nested method/constructor
arguments, Java comments, ordinary strings, escapes and text blocks are parsed
safely by javac's syntax tree. String literals alone are accepted for module IDs
and nodes: concatenations/computed identities are rejected, even when javac
would fold a constant string addition while parsing.

Missing identity, node, type token, initializer, build/factory or numeric bounds;
type-token mismatches; duplicate field names, nodes, module IDs, classes or
builder calls; wrong call arity; and malformed Java all fail with locations.
Expression *semantics* and bound ordering are not evaluated. A missing
`notifyClient()` is recorded as false. A missing `defaultValue()` is an explicit
source fact: it produces a console `FINDING`, a JSON finding with source/line,
and a null expression, not a guessed runtime default or a skipped option.

The offline self-test currently checks **70 contracts**, including all seven
value types, RGB/RGBA constructors with nested arguments, comments/decoy chain
calls, multiline/CRLF source lines, quoted strings and Unicode/text-block nodes,
min/max, absent vs explicit-null defaults, absence of notifyClient, verbatim
foldable expressions, CSV/JSON escaping, stable sorting, registry coverage, and
representative missing/duplicate/unsupported/malformed inputs. It writes no
fixture files and does not need the decompiled tree.

## Measured local snapshot

The supplied tree produced **92 distinct module classes/IDs** and **1,270 option
declarations**, and matched `Mods.ALL_MODS` exactly. Counts below are measured
results, not enforced expectations:

| Value type | Options |
| --- | ---: |
| Boolean | 820 |
| Integer | 68 |
| Float | 154 |
| Color | 223 |
| Double | 4 |
| Long | 1 |
| **Total** | **1,270** |

All 1,270 declarations explicitly call `.notifyClient()`. No String-valued
option occurs in this snapshot. **29 declarations across 9 modules have no
explicit defaultValue call**:

| Module class | Missing default expressions |
| --- | ---: |
| ModMotionBlur | 1 |
| ModNametag | 1 |
| ModPackDisplay | 3 |
| ModPing | 14 |
| ModScrollableTooltips | 2 |
| ModSkyblock | 1 |
| ModTab | 1 |
| ModUhcOverlay | 5 |
| ModWaypoints | 1 |

The JSON findings identify every affected field and exact source line. These
are declarations, not evidence of a working runtime renderer in the Fabric
port. The inventory does not recover defaults from builder implementations,
inherited state, runtime configuration, or external classes.

Parent overview and current implementation gates: `docs/MODULE-DEOBFUSCATION.md`.
