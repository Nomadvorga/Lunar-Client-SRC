# Native module source traces

`NativeModuleTrace.java` is an independent **full-JDK-21, parse-only** source
indexer. It connects the 92-module Apollo option inventory to native literal-ID
implementation **candidates**, retaining source locations, nested implementation
classes, hierarchy evidence, declarations, state shapes, and bridge invocations.

**All 5,226 supplied Java files were attempted; 48 have syntax errors retained
in the output. No module is automatically certified as behaviorally complete.**
`ID_LITERAL_MATCH` is a candidate
relationship, not proof of runtime ownership, activation, equivalence, or a
finished module implementation. An option holder alone supplies no such proof.

## Setup, offline test, extraction, deployment

Use the existing project runtime pin: full Eclipse Temurin **21.0.11+10**.
Put its `bin` on `PATH`, or invoke that JDK's `java` executable directly. The
tool uses only public JDK compiler/tree APIs. No installation, dependencies,
additional lockfile, or client build is needed. Run from the `fabric-mod` root.

Single offline test command, requiring no decompiled inputs:

```sh
java tools/deobfuscation/NativeModuleTrace.java --self-test
```

The 46 assertions cover inventory/CSV boundaries; ID normalization, collisions,
and unmatched modules; named/member/local identities and same-line local
declarations; separate nested renderer attribution; method/return/call source
lines; bridge invocations versus comments, strings, imports, and lambdas;
Apollo explicit/FQ/static/on-demand references and declaration-file exclusion;
constructor imports/FQ/same-package/nested/ambiguous routes; native setting
constructor keys and explicit state; recovered malformed trees and diagnostics;
comment classification/line endings/text-block continuations; string redaction,
JSON escaping and CSV width; deterministic independent extractions; and input
overwrite/hard-link guards. Temporary synthetic fixtures are deleted afterward.
Fixtures are created under project-local `build/deobfuscation/native-self-test/`.

Help:

```sh
java tools/deobfuscation/NativeModuleTrace.java --help
```

Generate both artifacts:

```sh
java -Xmx1200m tools/deobfuscation/NativeModuleTrace.java --source-root ../decompiled/render-complete/readable --options-csv docs/generated/module-options.csv --json docs/generated/native-module-traces.json --csv docs/generated/native-module-traces.csv
```

These are source-launcher commands, also usable in PowerShell. All four
extraction arguments are required; duplicates and unknown arguments are errors.
Inputs are read-only. Output paths must be distinct, outside the source tree,
and cannot alias the inventory or a source through symlinks/hard links.
Symlinks inside the input tree are rejected. UTF-8 decoding is strict.
Only the explicitly selected JSON and CSV outputs are written by extraction.
Exit 0 includes successfully recorded source syntax failures; invalid CLI,
invalid inventory, or extraction/output I/O errors exit 2.

Deployment is the two files under `docs/generated/`; consumers can read them
without the decompiled tree. Regeneration requires the separately supplied
read-only sources and option CSV. The offline self-test does not. The existing
JDK-pinned project container can also run this source launcher; container
execution was not part of the recorded checks below.

## Extraction and evidence rules

1. Recursively discover **every `.java` file**, sorted by portable relative
   path. There is **no preliminary lexical parse filter**. Each file gets a
   SHA-256 digest, byte/line counts, scan/parse/tree-scan status, declaration and
   new-expression counts, parser diagnostics, and classified comment metadata.
2. Use `JavacTask.parse()` with `--release 21`, `-proc:none`, and diagnostic
   limits of 100,000 per unit. Never invoke `analyze()` or `generate()`, resolve
   dependencies, process annotations, load input classes, or run input code.
   Only one compilation unit's parser/AST is live in the extraction routine at
   a time. Compact symbols, facts, import contexts, and new-expression records
   accumulate; memory use is not claimed to be constant.
3. A native literal-ID class has a package equal to `com.moonsworth` or under
   `com.moonsworth.*`, and a **declared zero-argument** `getId()` with the
   syntactic return type `String` or `java.lang.String`, whose body is exactly
   one direct `return` of a string-literal tree. Inherited, computed, variable,
   concatenated, parenthesized, overloaded-with-arguments, or multi-statement
   returns are not expanded into inferred IDs. All supported literal-ID
   classes are retained, including ones outside the inventory.
4. Compare inventory IDs and literal IDs after removing ASCII `-` and `_` and
   lowercasing with `Locale.ROOT`. Preserve **all** matching classes. A module
   is `UNMATCHED`, `UNIQUE_CANDIDATE`, or `AMBIGUOUS`; even a unique candidate
   remains `ID_LITERAL_MATCH`, with `runtimeOwnershipProven: false`.
5. Retain detailed facts for all native literal-ID classes, their lexical
   implementation descendants, and recursively reachable **syntactic** native
   superclass/interface candidates and their descendants. Selected support
   files are reparsed for details, after checking their original source hash.
   These detail reparses do not inflate the main input-file coverage totals.
6. Methods belong to their exact lexical class, not their outer class.
   Invocation trees whose selected name starts with `bridge$` are recorded
   with source lines and receiver/argument-count shapes. Lambdas are explicitly
   marked and remain associated with the enclosing method or field initializer.
   Method-reference expressions are not method invocations. There is no
   transitive call graph, dispatch, overload, reachability, or execution claim.
7. State facts are explicit field initializer shapes, constructor `super`/`this`
   delegation arguments, and syntactic assignments to declared field names in
   constructor bodies, including marked lambdas. Conditional assignments,
   delayed callbacks, and unqualified-name shadowing remain possible. In
   particular, `super(false)` is **not interpreted as an enabled-state result**.
8. Native key candidates come from direct field constructions, fluent chains
   rooted in them, or constructor field assignments. The constructed type must
   have a syntax route into the observed namespace
   `com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.*`.
   Accept a direct identifier-shaped string argument at index 0, or index 1
   following `this` (including parentheses/casts). Record the key, its line,
   argument index, all argument shapes and namespace routes as
   `KEYED_FIELD_CONSTRUCTION_SYNTAX`; `settingSemanticsProven` stays false.
   Other factory/assignment patterns remain visible through declaration
   locations and shapes rather than invented setting semantics.
9. Apollo links require an **actual AST field reference** to an inventory
   holder/field via FQ syntax, explicit/same-package/on-demand type imports, or
   explicit/on-demand static imports. Record exact file, field-token line,
   field, holder, module ID and lexical owner. Skip import trees and entire
   option-holder declaration files. Mere `Mod*` token coincidence is not a
   link. References lexically owned by a detailed class are cross-linked there
   and can corroborate ownership; the references still have
   `semanticResolution: false` because attribution/shadowing is unresolved.
10. All new-class expressions are counted. Persist sites with candidate-class
    syntax routes through FQ names, imports, same package, or enclosing types.
    Preserve every candidate route and competing known declaration, including
    noncandidate declarations. No global simple-name aliases or guessed winner
    are introduced. `SINGLE_DECLARATION_SYNTAX_ROUTE` is still not semantic
    runtime resolution. Unrelated/unresolved new expressions contribute to the
    per-source/total counts without a wholesale all-source expression dump.

### Failure and privacy handling

`PARSED` means no parser errors, **not a successful Java compilation**.
`PARSED_WITH_ERRORS` retains javac's recovered trees and all emitted error
codes/locations. `PARSE_FAILED` means the parser/visitor did not finish;
`READ_FAILED` means reading/strict UTF-8 decoding failed. No source is repaired,
substituted, silently skipped, or claimed to have a clean parse after recovery.
Every detailed class carries `sourceParseStatus`; all other evidence can join
its `source` to `sourceCoverage`.

Diagnostics retain kind, stable javac code, 1-based line/column, and a generic
diagnosis. Raw source-bearing diagnostic messages are deliberately omitted.
Comments are separately scanned as **physical comment spans**, retaining only
locations and CFR/missing-class/warning/failure/exception/synthetic marker
categories. Missing dependencies are not labeled decompilation failure.
Comment metadata performs no Unicode-escape preprocessing; javac's actual AST
parse does follow Java's lexical rules. Marker classification is comment-only
evidence, never executable behavior or a confirmed call edge.

Only identifier-shaped `getId` literals and supported native setting key
strings are emitted. Other string/character contents and comment bodies are
not copied. Non-identifier `getId` values retain a digest and redaction flag.
Expression **shapes** use parsed numeric/boolean/null values and identifiers,
not verbatim source slices: literals can lose radix/suffix spelling. Shapes
are bounded to depth 4 / 384 characters, with kind/omission markers; nested
argument lists over 8 elements get a count marker. Type spellings are
syntactically erased of generic arguments/type annotations. Input paths are
portable and relative; artifacts contain no machine paths or timestamps.

## Schema version 1

JSON is UTF-8, LF-framed, with physical record breaks. It contains:

| Top-level field | Contract |
| --- | --- |
| `schemaVersion`, `tool`, `javaFeatureVersion` | Format/tool/runtime-feature identity. |
| `analysis` | Parse, normalization, resolution, privacy, state and failure policies. |
| `inventory` | Logical inventory filename and digest of the original CSV bytes. |
| `stats` | Complete input, parse, match, detail and evidence counts. |
| `matchedModuleIds`, `unmatchedModuleIds`, `ambiguousModuleIds` | Explicit inventory status rosters. |
| `modules[]` | Inventory ID, holder, option declaration evidence/count, status, candidate class IDs, Apollo reference IDs, and unproven ownership/behavioral-review flags. |
| `classes[]` | Detailed native literal-ID, nested implementation and hierarchy-support facts. |
| `nativeLiteralIdClasses[]` | All supported native literal-ID class IDs, referencing `classes[]`, without duplicating their facts. |
| `apolloReferences[]` | Syntactic inventory option-field reference occurrences and resolution routes. |
| `constructorSites[]` | Source/line/new type syntax, enclosing class/method, argument shapes, candidate routes, competing declarations and unproven runtime-resolution flag. |
| `sourceCoverage[]` | One row per discovered input source, including every failure and its diagnostics. |

`classId` is `source:line:column` at the declaration start. `name` is the full
lexical identity; named member nesting uses dots. `binaryStyleName` uses `$`
for named member nesting, as a display convention rather than a verified JVM
name. Anonymous/local identities include declaration line/column; their binary
names are null. No semantic name is invented for an unresolved obfuscated type.

Class details include `parentClassId`, source bounds, kind, modifiers, ID
literal/normalized/digest/return-line facts, superclass/interfaces and all known
syntax links, `fields`, `methods`, `keyedFieldConstructions`,
`initializerBridgeCalls`, `constructorSiteIds`, and
`ownedApolloReferenceIds`. Role values distinguish `INVENTORY_ID_CANDIDATE`,
`OTHER_NATIVE_LITERAL_ID_CLASS`, `LEXICAL_NESTED_IMPLEMENTATION`, and
`SYNTACTIC_HIERARCHY_SUPPORT`. Hierarchy links may point to an indexed
declaration whose details are outside the native support closure.

Method facts include name (`<init>` for constructors), declaration/end lines,
erased return/parameter type syntax, modifiers, body presence, bridge calls,
constructor delegations and constructor field assignments. Declaration starts
include preceding annotations. Bridge/reference `line` points to the selected
method/field token; `expressionLine` separately preserves the expression start.

CSV has one row per **module/candidate pair**, and one empty-candidate row for
each unmatched module. It is an overview, with the module status, inventory
count, native identity/source/getId lines/parse status, hierarchy spellings,
declared-method count, bridge-name set, `key@line` entries, constructor/reference
counts and ownership flag. It never collapses ambiguous candidates. Detailed
occurrences and failures live in JSON. Standard doubled-quote CSV escaping is
used; booleans are textual `true`/`false`. Full options/default expressions from
the input inventory are not duplicated.

Ordering is deterministic: sorted source paths; AST declaration/occurrence
order within units; inventory ID/holder and option field order; sorted class
IDs, candidate IDs and competing declaration IDs. JSON map ordering is
explicit. The output includes no run metadata dependent on time or machine.

## Recorded full-source results

Both final independent extractions used Temurin 21.0.11+10 and the command
above. Their JSON and CSV SHA-256 values were compared and equal.

| Coverage | Result |
| --- | ---: |
| Inventory modules / declarations | 92 / 1,270 |
| Discovered / scanned / parse-attempted Java sources | 5,226 / 5,226 / 5,226 |
| Returned trees / completed tree scans | 5,226 / 5,226 |
| Parsed without errors | 5,178 |
| Parsed with errors, recovered trees retained | 48 |
| Fatal parse/visitor failures / read failures / lexical-filter skips | 0 / 0 / 0 |
| Parser diagnostics (all errors) | 258 |
| Classified comment-evidence blocks | 2,102 |
| Class declarations counted | 7,496 |

| Trace facts | Result |
| --- | ---: |
| Native literal-ID classes | 359 |
| Unique inventory candidates / ambiguous IDs / unmatched IDs | 89 / 0 / 3 |
| Distinct inventory candidate classes / other literal-ID classes | 89 / 270 |
| Hierarchy support classes / nested implementation classes | 90 / 305 |
| Detailed classes / methods | 754 / 6,431 |
| Support detail file reparses | 90 |
| Detailed bridge invocation occurrences | 3,474 |
| Native setting-family keyed constructions | 1,751 |
| Apollo inventory field references | **0** |
| All new-class expressions counted | 26,537 |
| Candidate constructor sites | 176 |
| Constructor sites with competing syntax declarations | 89 |
| Completed behavioral deobfuscations | **0** |

The zero Apollo field-reference result is an actual scan result. Dynamic
ID-based Apollo traffic and `ModSettingModule` integration require separate
behavior review. They do not supply a fabricated `Mod*.FIELD` corroboration.

**Unmatched IDs:** `neu`, `sba`, `uhc-overlay`.
**Ambiguous ID matches:** none. These are ID matches; constructor-route
ambiguities are counted separately above.

**Matched IDs (all 89):**

```text
2d-items, 3d-skins, armorstatus, audio-subtitles, auto-text-actions,
auto-text-hotkey, block-outline, bossbar, chat, chunk-borders, clock,
color-saturation, combo, cooldowns, coordinates, cps, crosshair, damage-tint,
day-counter, direction-hud, f3-display, fog, fov, fps, freelook, glint-colorizer,
hit-color, hitbox, horse-stats, hurt-cam, hypixel-bedwars, hypixel-mod,
inventory-mod, item-counter, item-customizer, item-physics, item-tracker,
keystrokes, kill-sounds, lighting, markers, memory, menu-blur, minimap,
mob-size, momentum, motion-blur, mumble-link, nametag, nick-hider,
one-seven-visuals, overlay-mod, pack-display, pack-organizer, particle-changer,
ping, playtime, potion-effects, pvp-info, quickplay, radio, reach-display,
replaymod, rewind, saturation, scoreboard, screenshot, scrollable-tooltips,
server-address, shields, shiny-pots, shulker-preview, skyblock, snaplook,
sound-changer, stopwatch, tab, team-view, tier-tagger, time-changer, titles,
tnt-countdown, toggle-sneak, totem-counter, waila, waypoints, weather-changer,
worldedit-cui, zoom
```

Artifacts:

| File | Bytes | SHA-256 |
| --- | ---: | --- |
| `docs/generated/native-module-traces.json` | 9,444,771 | `2d12ee7ddf2629dd1b43f00ec9fa62f8afa50c8270c85eaa15f6097ba660d78f` |
| `docs/generated/native-module-traces.csv` | 75,888 | `55ca54b1667eccad70bdcd8ee65e56d2a26dece9cb96517163eba1952923063e` |

Input inventory digest:
`2322d2c28d7bd1821126429641a0f9ae8d6ca91f0398d2c0a1c5a85e577d2938`.
Every Java input's digest is recorded in `sourceCoverage`.

### Parse failures to inspect

All **48 error-bearing source paths and all 258 line/column diagnostics** are
in `sourceCoverage`; no diagnostic-bearing file is removed from that array.
Examples, relative to the source root:

| Source | Diagnosis |
| --- | --- |
| `com/lunarclient/adventure/matcher/ComponentMatchPerformerImpl.java:65:29` | `compiler.err.illegal.start.of.expr` |
| `com/lunarclient/adventure/pattern/ComponentPattern.java:132:12` | `compiler.err.initializer.not.allowed` |
| `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OHICCRROROHOORIOHHOIHIHHIRCOHC.java:384:22` | `compiler.err.illegal.start.of.expr` |

## Core-system source evidence for follow-up review

Paths below are relative to `--source-root`. For the first five table entries,
prepend this **literal path prefix** to the suffix:

```text
com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/
```

| Inventory ID | Native source suffix | Inspectable evidence |
| --- | --- | --- |
| `fps` | `OCOIRIOIHHHOOIRICRIOCRORIIOROI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java` | Key `reverseOrder` at 14; constructor 16, `super(false)` 17; lambda invocation `bridge$getDebugFPS` at 18; literal `FPS` return 23. |
| `coordinates` | `OCOCOCCRHCHOHCCHOROCHRHOIIIIRR/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.java` | Keys 30–40, cast-`this` key `copyCoords` 38; initializer bridge invocations 41–46; constructor 52/53; literal return 59. Separate nested renderer declaration 136 and method 142: X, bounding-box minimum Y, Z, renderer counts and yaw calls 150–155. |
| `freelook` | `CCIHRCIHIIRIRCCRORROORHRRRICCC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.java` | Keys 22–27; constructor 34/35; literal return 43; `start` 52 and `stop` 72, bridge camera/view/renderer calls 60–75. |
| `zoom` | `RCRRCRHHHROHIICRIORCORRRHOIHOO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java` | Explicit state 23–28, key constructions 29–36; constructor 39/40 and its marked callbacks; bridge camera/renderer/key calls 50, 72, 84–111; literal return 121. |
| `toggle-sneak` | `COCCOICCHCIOHCHHOHOCIHOHOICIIH/CRRRHIIOROHIIOHRHHHRHOHIHCROHC.java` | `toggleSprint`/`toggleSneak` and related keys 26–35; constructor 46/47 and assignment 48; literal return 60; sprint/sneak key state 70–74, flight capability/speed/motion calls 79–107. |

The common source containing exact FQ new-class sites is:

```text
com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CCIHRCIHIIRIRCCRORROORHRRRICCC.java
```

Its method declaration starts at annotation line 129. Native construction sites
are FPS **136** (`new:2`), toggle-sneak **138** (`new:4`), zoom **140**
(`new:5`), coordinates **152** (`new:11`), and freelook **236** (`new:60`).
These are exact constructor syntax evidence in a collection-building method,
not a claim that this method runs or these modules activate in a given client.

Common hierarchy/state source:

```text
com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java
```

The constructor is at **70**, a boolean is passed onward at **76**,
`isEnabled` is at annotation/declaration **108–110**, and `updateEnabled`
starts at **113–114**, with state changes through **135**. Its details are
included through superclass syntax links. This gives the next reviewer the
actual state-processing source instead of guessing from a constructor boolean.

The observed setting family has directly inspectable constructor evidence in:

```text
com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.java
```

At **31–37**, constructors accept a string and Boolean and forward them to a
superclass with `Codec.BOOL`. This supports the explicit namespace-based key
extraction boundary; no individual obfuscated type is renamed semantically.

### Optional artifact-reader queries

These `jq` examples are for inspection; `jq` is not a tool dependency or a
recorded test. Run them from the project root:

```sh
# Complete coverage, match rosters, and all parse-failure diagnostics.
jq '.stats, .matchedModuleIds, .unmatchedModuleIds, .ambiguousModuleIds' docs/generated/native-module-traces.json
jq '.sourceCoverage[] | select(.status != "PARSED") | {source,status,diagnostics}' docs/generated/native-module-traces.json

# Follow one module to native class facts and exact constructor sites.
jq --arg id fps '. as $t | .modules[] | select(.moduleId == $id) | .candidateClassIds[] as $c | {moduleId,class:($t.classes[] | select(.classId == $c)),sites:[$t.constructorSites[] | select(any(.candidateLinks[]; .classId == $c))]}' docs/generated/native-module-traces.json

# Separate nested implementation facts; preserve ambiguous constructor routes.
jq '.classes[] | select(.role == "LEXICAL_NESTED_IMPLEMENTATION") | {classId,parentClassId,name,methods}' docs/generated/native-module-traces.json
jq '.constructorSites[] | select(.status == "AMBIGUOUS_SYNTAX_ROUTES")' docs/generated/native-module-traces.json
```

Recorded checks were the pinned JDK version/help commands, the offline test
command (**46 assertions passed**), and two final independent full extraction
commands with explicit comparison of both printed artifact hashes. The
generated CSV contains 92 data rows plus its header; all 92 module records and
all 1,270 declaration records remain in JSON. Actual module behavior still
requires source-by-source review beyond this syntactic index.
