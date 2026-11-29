# HUD placement source inventory

`HudOffsetIndex.java` is an independent **full-JDK-21 source launcher**. It makes
an exhaustive **ATTEMPTED**, read-only syntactic inventory using the public
`javax.tools`, `com.sun.source.tree`, and `com.sun.source.util` APIs. It calls
`JavacTask.parse()` only, with `--release 21`, `-proc:none`, and diagnostic limits
of 100,000 per source. It does not attribute, analyze, generate, resolve
dependencies, process annotations, load input classes, or execute input code.

The input trace CSV supplies candidate identities, not proven runtime owners.
**A numeric fact is not an offset. A constructor delegation is not runtime
placement. This inventory does not establish restored runtime HUDs.**

## Setup, test, extraction, and deployment

Run from the `fabric-mod` project root. Use its existing `.java-version` pin,
**Eclipse Temurin 21.0.11+10**, with the full JDK's `bin` on `PATH`.
The existing project Dockerfile already pins
`eclipse-temurin:21.0.11_10-jdk-jammy`. There are no new dependencies, downloads,
dependency lockfiles, or tool-specific installation steps. The bounded
`hudOffsetIndexChecks` Gradle task is part of `check` and launches only the
synthetic self-test with a 1200 MiB maximum heap.

Single project-local, offline fixture command (decompiled sources not needed):

```sh
java -Xmx1200m tools/deobfuscation/HudOffsetIndex.java --self-test
```

Offline Gradle verification, with `JAVA_HOME` pointing to full Temurin
21.0.11+10 and the existing dependency cache populated:

```sh
GRADLE_USER_HOME="$PWD/.gradle-user" ./gradlew --offline --no-daemon hudOffsetIndexChecks
```

PowerShell equivalent:

```powershell
$env:GRADLE_USER_HOME = "$PWD/.gradle-user"
& "$env:JAVA_HOME/bin/java.exe" -Xmx1200m tools/deobfuscation/HudOffsetIndex.java --self-test
.\gradlew.bat --offline --no-daemon hudOffsetIndexChecks
```

No original source tree, trace CSV or JAR is consumed by either fixture command.
Do not run `clean`; it removes the separately generated large bytecode tables.

Help:

```sh
java tools/deobfuscation/HudOffsetIndex.java --help
```

Actual extraction:

```sh
java -Xmx1200m tools/deobfuscation/HudOffsetIndex.java --source-root ../decompiled/render-complete/readable --module-traces docs/generated/native-module-traces.csv --output docs/generated/hud-offsets
```

All three extraction options are mandatory, in any order. Unknown, duplicate,
or incomplete options fail. The output directory must resolve to the project's
literal `docs/generated/hud-offsets/`; arbitrary destinations are rejected.
Exit 0 includes faithfully recorded source syntax/read/scan failures. Invalid
CLI, invalid trace identities, source changes, and extraction/output I/O failures
exit 2. All emitted diagnostics retain codes and locations, not raw messages.

On a clean Linux host with Docker, the pinned JDK can run the offline test
without building the mod or installing anything globally:

```sh
docker run --rm -v "$PWD:/workspace" -w /workspace eclipse-temurin:21.0.11_10-jdk-jammy java -Xmx1200m tools/deobfuscation/HudOffsetIndex.java --self-test
```

For extraction, supply the read-only source directory at the CLI's relative
location, or mount it and pass its container path with `--source-root`.
The trace CSV must also be supplied; it is not reconstructed from a JAR.
Docker execution is a documented setup path, not a recorded verification here.

Deploy the generated directory as static data. Consumers need no JDK or client
runtime. To regenerate, retain this Java file, the pinned full JDK, the trace
CSV, and the separately supplied readable source tree. No original JAR is used.

## Discovery and evidence boundaries

1. Recursively discover every `.java` file, with no preliminary text filter.
   Attempt each compilation unit independently. The one known common anchor
   enum is parsed first to obtain its real constant declarations. All coverage
   and tables are then deterministically ordered by relative source, UTF-16
   start position, and identity. All Java declarations are indexed for syntax
   routes, including declarations outside the module scope.
2. Accept trace candidates only when `candidateClass` exactly equals the
   slash-to-dot spelling of `source` without `.java`. Association additionally
   requires that exact package/top-level class declaration in that exact file.
   Only that declaration and its lexical member, local, and anonymous class
   descendants receive the module ID. Other top-level declarations in the file,
   directory descendants, sibling files, imported types, parents, and renderer
   classes referenced by a module do not acquire ownership.
3. Preserve all 92 input modules, including empty candidate rows. Coverage uses
   `NO_NATIVE_CANDIDATE`, `NO_PLACEMENT_FACTS`, or `PLACEMENT_CANDIDATES`.
   `candidateStatus` separately distinguishes missing source, unresolved
   top-level declaration, and exact declaration found. No recovered tree is
   silently treated as a clean parse. Facts join to `source-coverage` for status.
4. Retain owned constructor declarations, all explicit `super`/`this` calls,
   and all `new` expressions with actual argument vectors and independent
   argument ranges. Retain the broad construction inventory because parse-only
   syntax cannot decide which obfuscated types are movers or renderers; it
   includes setting and other constructors. Type routes retain explicit/FQ,
   same-package, on-demand, static-type-import, and lexical possibilities and
   all known competing declarations. There is no global simple-name alias or
   guessed winning type. All routes remain unattributed.
5. Placement candidates include calls/constructions containing actual declared
   anchor-name tokens, and constructor delegations containing numeric syntax,
   an anchor token, or at least two arguments (including computed arguments).
   Boolean-only `super(false)` remains in constructor facts, not placement
   candidates. Nested class bodies are excluded from the enclosing call's anchor
   search. Anchor tokens inside nested call arguments may produce both enclosing
   and inner call evidence; these are occurrences, not distinct placements.
6. Retain explicit initializers and assignments for fields named `x`, `y`,
   `width`, `height`, or raw obfuscated names matching `[CHIRO]{12,}`.
   Compound assignments and increment/decrement syntax are retained too.
   These **broad raw field facts include configuration and nonnumeric state**.
   `raw-field-facts.csv` and its
   `factFamily=RAW_FIELD_SYNTAX_NO_PLACEMENT_MEANING` retain them without
   promoting them to placement evidence or module placement status.
   Obfuscated names are never relabeled as axes.
   Unqualified assignments require a declared field-name match, with local/
   parameter shadowing explicitly unresolved. Member-select receivers and
   inherited/external fields remain unresolved. Array-element writes and
   arbitrary setters without anchor tokens are not expanded into field facts.
7. Numeric render facts require an actual invocation tree in the **same lexical
   method**, whose selected name starts with `bridge$` or contains `render`
   (case-insensitive). Comments, strings, method names, and method references do
   not qualify. All numeric literals in that method are retained, even when not
   arguments to that call. Nested classes have independent qualification.
   Lambdas remain lexical and are marked. Initializer-only bridge calls do not
   create method numeric facts. Obfuscated render methods without qualifying
   calls remain in method coverage but their numeric literals are not inferred
   to be render facts. There is no transitive call-graph expansion.
8. Numeric facts carry the literal's original spelling, immediate expression,
   ancestor operator kinds/ranges, unary/binary expressions, and enclosing
   invocation names/argument indices. Negative literals can be a single javac
   literal tree; exact source spelling preserves that sign even when there is
   no separate unary tree. An argument index of -1 means receiver/selection
   context, rather than a direct argument. No arithmetic, constant folding,
   parameter substitution, defaults, or positional x/y meanings are inferred.
   Computed expressions and unresolved references have explicit unsupported
   offset status. Declarations are labeled as non-offset syntax.

### Exact source and payload policy

Ranges are zero-based, **UTF-16 `[start,end)`** positions in the original decoded
source, with 1-based line/column and inclusive end-line/end-column. IDs are
`source:start` for classes/methods, and `source:start:kind` for facts. Local and
anonymous display identities contain their start position; they are not claimed
JVM binary names. Method overloads remain distinct by source position. In an
initializer, `methodId` is empty and `method` describes the lexical initializer.

Expressions are source slices, never pretty-printed AST reconstructions, with
no depth, length, or argument-count truncation. Every slice has its own range,
tree kind, `exact` flag, and `valueStatus`. LF normalization, redaction, or an
unavailable recovered-tree range makes it non-exact. The original input remains
available by range and SHA-256 for authorized review.

All string and character literal payloads and comment bodies are redacted,
including identifier-like strings; this tool needs no string-payload allowlist.
Text blocks and malformed/unclosed quotes are handled conservatively. Slices
containing a Unicode escape are suppressed as a whole to avoid pre-tokenization
quote/comment escapes leaking payloads. Compiler diagnostic messages are omitted.
Only source identifiers, paths, numeric/boolean/null syntax, declared enum
constant names, and validated trace identity keys are exported as evidence.

Source paths are relative to `--source-root`. Artifacts contain no timestamps,
absolute machine paths, input code execution results, or guessed runtime owners.
Sources use strict UTF-8 decoding. Original SHA-256 values are recorded before
parsing and verified against a second byte read afterward; the entire source
roster and the trace digest are rechecked before writing. Unavailable before/
after hashes are explicit. Any observed source mutation aborts extraction.

Input/output path components and source-tree entries reject symlinks and
redirected real paths. Output cannot overlap either input. Existing output
files are checked against all Java sources, the trace CSV, this tool, and the
runtime pin with `Files.isSameFile`, and against one another for hard-link
aliases. Writes use exclusive temporary files and atomic replacement where
supported, preventing mutation of an unknown existing hard-link target. A
fallback replacement move is used when atomic move is unsupported. This is
single-process path validation, not a lock against concurrent external writers.

## Output schema, version 1

All artifacts are deterministic UTF-8/LF, with standard doubled-quote CSV
escaping. Nested CSV cells contain compact JSON. `report.json` has one physical
line per table row and embeds every CSV table, plus policy, enum evidence,
trace before/after digest, and complete counts. Empty cells mean inapplicable
or unavailable; explicit status columns distinguish failures.

| File in `docs/generated/hud-offsets/` | Content |
| --- | --- |
| `placement-candidates.csv` | Anchor token references, anchor-bearing call arguments, and candidate numeric/computed delegations. |
| `raw-field-facts.csv` | Explicit named/obfuscated field initializers and assignments, as raw identity and expression evidence only. |
| `constructor-facts.csv` | Owned constructor declarations, explicit delegations, and `new` sites, with expressions, arguments, type routes and unresolved roles. |
| `render-numeric-facts.csv` | Numeric literal occurrences in actual bridge/render-call-bearing methods, with method/call IDs and operator context. |
| `render-call-sites.csv` | Actual qualifying invocation evidence and exact/redacted call slices. |
| `module-coverage.csv` | One row per module/candidate, or one empty-candidate row; candidate status and separate raw-field/anchor/delegation counts. |
| `source-coverage.csv` | Every discovered Java source, before/after SHA-256, preservation, read/parse/scan status and counts. |
| `diagnostics.csv` | Separate parser/read/scan diagnostic codes, kinds, and ranges; no source-bearing messages. |
| `class-declarations.csv` | All discovered class declarations, hierarchy syntax, lexical parent IDs and exact association status. Unassociated declarations have no module IDs. |
| `method-coverage.csv` | Every owned declared method/constructor, parameters, body presence, source bounds, and qualifying call IDs, including methods with no numeric facts. |
| `report.json` | Schema/policy, actual anchor enum declarations, statistics, input digest, and all tables. |

`runtimeOwnershipProven` and `semanticResolution` remain false. A
`NO_PLACEMENT_FACTS` module can still have raw field or render numeric facts.
Use `anchorReferenceFacts`, `delegationCandidateFacts`, `rawFieldFacts`, and each occurrence's `kind`,
`factFamily`, `evidence`, and `valueStatus` to distinguish the evidence.

## Actual anchor names and common-source pointers

The common anchor enum declares **ten**, not nine, constants:

```text
TOP_LEFT, TOP_CENTER, TOP_RIGHT,
MIDDLE_LEFT, MIDDLE_CENTER, MIDDLE_RIGHT,
BOTTOM_LEFT, BOTTOM_CENTER_L, BOTTOM_CENTER_R, BOTTOM_RIGHT
```

No `CENTER_LEFT`, `CENTER`, `CENTER_RIGHT`, or `BOTTOM_CENTER` alias is invented.
References with an observed constant token but no route to the common enum are
explicit `UNRESOLVED_OR_OTHER_ENUM_TOKEN`; competing enum declarations remain
unresolved too. Import routes cannot prove the absence of variable shadowing.

For the following pointers, prepend this literal source-root-relative prefix:

```text
com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/
```

| Source suffix | Useful source locations for the parent implementation |
| --- | --- |
| `ICOIIRIRRICCHHCCHRIHCHIROCOOHO.java` | Enum declaration 13, constants 15–24, horizontal/vertical constructor 49–52. |
| `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java` | Common constructor 45–52; explicit dimensions/position fields 40–43 and setters 113–127; common anchor methods 131–187. |
| `OHICCRROROHOORIOHHOIHIHHIRCOHC.java` | Generic renderer base 38–39; constructor overloads 298–307. |
| `CRRRHIIOROHIIOHRHHHRHOHIHCROHC.java` | Constructor forwarding 22–23; render/cache/dimension handling 41–63; factory overloads 76–119. |
| `HRIIORRRCCIIHRRIOHOHHIHROCIOHI.java` | Mover contract 17–33; x/y accessors 45–47; position/dimension/anchor methods 81–111. |

These are review pointers. Common anchor formulas are not implemented or copied
into this tool's module facts.

Two useful owned examples, under the separate module prefix
`com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/`:

- FPS: `OCOIRIOIHHHOOIRICRIOCRORIIOROI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java:18`
  has the actual factory-call arguments `70.0f`, `46.0f`, and `TOP_LEFT`, plus
  a separately marked bridge-call lambda. This is syntactic factory evidence.
- Coordinates: `OCOCOCCRHCHOHCCHOROCHRHOIIIIRR/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.java:136–155`
  declares a lexical nested renderer, its `super(10.0f, 24.0f, ...TOP_LEFT)`
  at 139, and a separate bridge-call-bearing method at 142–155.

## Recorded verification

The offline fixtures cover nested/member/local/anonymous ownership; unrelated
top-level and directory-sibling exclusion; conflicting mover and enum simple
names; explicit/FQ/static/on-demand imports; computed values; signed/radix and
unary literals; delegation versus placement; actual calls versus strings and
comments; CFR syntax recovery; missing/identity-mismatched candidates and a
missing enum; strict UTF-8 failure; source ranges and preservation; payload
redaction; independent byte determinism; CLI/traversal/output boundaries; and
source/trace/output hard-link alias rejection.

The final offline test passes **63 assertions**, using 11 synthetic Java sources
and eight module rows. Fixture files are created exclusively under
`docs/generated/hud-offsets/.self-test-*/` and removed in `finally`; extraction
artifacts are not replaced by self-test. The fixture's preservation/alias tests
modify only those synthetic inputs.

Integration re-ran the source-launcher fixture using full Temurin 21.0.11+10
with `-Xmx1200m`: **PASS, 63 assertions**. The ten supplied CSV row counts agree
with the embedded report tables/statistics, and all eleven artifact hashes match
the table below. Integration audited these existing artifacts rather than
repeating full-input extraction. Recovered syntax-error sources remain explicit
boundaries; no numeric or raw-field fact was promoted to a runtime offset.

Both final full-input extractions used Temurin **21.0.11+10** and the extraction
command above. All eleven artifact SHA-256 values printed by the two independent
runs were compared for equality.

| Coverage / evidence | Result |
| --- | ---: |
| Trace rows / modules / module-coverage rows | 92 / 92 / 92 |
| Discovered / parse-attempted / tree-returned / scan-completed sources | 5,226 / 5,226 / 5,226 / 5,226 |
| Parsed without errors / with errors | 5,178 / 48 |
| Read failures / fatal parse-or-scan failures | 0 / 0 |
| Separate diagnostic facts | 258 |
| Source SHA-256 before/after matches | 5,226 |
| All discovered class declarations / module-owned declarations | 7,496 / 161 |
| Owned method/constructor declarations | 1,833 |
| Modules with placement-related syntax candidates | 28 |
| Modules with `NO_PLACEMENT_FACTS` | 61 |
| Modules with `NO_NATIVE_CANDIDATE` | 3 |
| Placement candidate occurrences | 78 |
| Anchor-reference / anchor-bearing-call occurrences | 35 / 21 |
| Candidate delegation / anchor-bearing-new occurrences | 21 / 1 |
| Modules with explicit anchor-name references | 27 |
| Raw field initializers / assignments | 1,274 / 346 |
| Broad constructor facts, including non-mover constructors | 1,906 |
| Actual bridge/render call occurrences | 1,117 |
| Numeric facts in those call-bearing methods | 1,612 |
| Candidate occurrences containing unsupported computed-expression syntax | 43 |
| Claimed runtime HUD restorations | **0** |

The three no-candidate modules are **`neu`, `sba`, `uhc-overlay`**. All 89 supplied
native candidate declarations were found at their exact paths/top-level names.
The 61 modules without placement-related syntax are still fully represented,
including constructor, raw field, and qualifying render numeric facts where
present. This is an attempted source inventory, not proof of absence of HUD
placement through external helpers, siblings, inherited behavior, or runtime
computation. The server-address candidate has a syntax-error-bearing source;
its recovered facts are retained with that source's explicit coverage status.

Input trace SHA-256 (identical before and after):

```text
55ca54b1667eccad70bdcd8ee65e56d2a26dece9cb96517163eba1952923063e
```

| Artifact | Bytes | SHA-256 |
| --- | ---: | --- |
| `placement-candidates.csv` | 207,898 | `dedbb8b06e9a0c1136c12c0ce186fdd8660dc772c7c28930395c64f85235ba44` |
| `raw-field-facts.csv` | 2,455,991 | `34e1a45af70ced04cc0d62bedc231a2478cabfd837e275c96892c3f657ca0a50` |
| `constructor-facts.csv` | 4,386,818 | `b9fd457595fe8904b1dda4ee700cdac8afc9c986b63dbb50d834d93fc664b735` |
| `render-numeric-facts.csv` | 5,629,547 | `4249105af42bb22e551f863cdf1bc0feef1114f53c2c71643ac4a7d7fba7b64f` |
| `render-call-sites.csv` | 1,511,620 | `faf5d6ed7bfa9b6c9358dad46ecf305fbf1e6eabd4dd15f8d791e6837c0a5931` |
| `module-coverage.csv` | 61,858 | `46de8d3c367e1ff4cc0db4e975db1c660bbd024b5780bc8ec8de61880db8e956` |
| `source-coverage.csv` | 1,850,216 | `163bb560b8cc31e83f6409278ad8ad9ff28fd8ac8ef7cceeb971db3f2524bb46` |
| `diagnostics.csv` | 70,089 | `8abdeca9dabe11c6c648333ba29caa062c857140084375c3d60245282ecad63b` |
| `class-declarations.csv` | 6,462,515 | `83033505d6fec8225776f90a3e760b58da3a4f346510ed3f68f5f833b78f37d6` |
| `method-coverage.csv` | 2,370,949 | `1d7ef840f6222a7360c81586b35f62e2b1663b50d4333c49bd3b4e11a9fff527` |
| `report.json` | 29,344,716 | `acdd14c430e5063975e4d792aeac73f96c0c6adafc12ebc5e4229aa85796d5a0` |

All original Java source digests and all emitted diagnostics are in their named
tables and in `report.json`. Reproducibility was checked by independent Windows
JDK runs and offline fixtures; the documented Linux/Docker setup was not run in
this environment.
