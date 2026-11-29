"""Write reviewed ledgers and final evidence, then seal owned files exactly once.

Reads the completed captures and recorded checker runs. Does not rerun capture,
compiler, strict oracle, or target code. The final write is inventory.json; its
digest is returned to the caller instead of creating a circular checksum file.
"""
import json
from pathlib import Path

from audit import file_sha, read_json, require, safe_path, validate_schema

HERE = Path(__file__).resolve().parent
ROOT = HERE.parents[2]
PREFIX = HERE.relative_to(ROOT).as_posix()
DOC = ROOT / "fabric-mod/docs/deobfuscation/roundtrip/module-behavior-v5.md"
E = HERE / "evidence"


def write_text(path, text):
    require(not path.exists(), "refuse to overwrite final artifact: " + path.name)
    path.write_text(text.rstrip() + "\n", encoding="utf-8")


def write_json(path, value):
    write_text(path, json.dumps(value, indent=2, ensure_ascii=True))


def compact(value):
    return json.dumps(value, ensure_ascii=True, separators=(",", ":"))


def refs(row):
    return ", ".join("`" + s["witnessId"] + "@" + str(s["pc"]) + "`" for s in row["sites"])


def main():
    require(not (HERE / "inventory.json").exists(), "already sealed; no finalization replay")
    for path in [HERE / "RESULT.md", HERE / "settings-ledger.md", HERE / "completion-matrix.md",
                 HERE / "dependency-edges.json", HERE / "protected-hashes.json", DOC,
                 E / "validation-summary.json", E / "finalization-report.json", E / "capture-provenance.json"]:
        require(not path.exists(), "finalization requires new destination: " + path.name)

    c = read_json(HERE / "contract.json")
    validate_schema(c)
    check = read_json(E / "check-2-report.json")
    tests = read_json(E / "self-test-2-report.json")
    require(check["status"] == "PASS_STATIC_WITNESSES" and tests["status"] == "PASS", "validation status")
    require(all(r["passed"] is True for r in tests["checks"]), "self-test failure")
    require(len(check["witnesses"]) == len(c["witnesses"]) and
            all(r["status"] == "PASS" for r in check["witnesses"]), "witness pass coverage")
    unresolved = {r["id"] for r in c["unresolved"]}
    require(all(set(r["unresolvedIds"]) <= unresolved for r in c["completionMatrix"]), "matrix unresolved linkage")
    command_receipts = []
    for path in sorted((E / "commands").glob("*.json")):
        r = read_json(path)
        command_receipts.append({"path":path.relative_to(ROOT).as_posix(), "sha256":file_sha(path),
                                 "stage":r["stage"], "attempt":r["attempt"], "exitCode":r["exitCode"],
                                 "contractSha256":r["contractSha256"], "checkerSha256":r["checkerSha256"]})
    for stage in ["check", "self-test"]:
        latest = max((r for r in command_receipts if r["stage"] == stage), key=lambda r:r["attempt"])
        require(latest["exitCode"] == 0 and latest["contractSha256"] == file_sha(HERE / "contract.json")
                and latest["checkerSha256"] == file_sha(HERE / "audit.py"), "validation artifact drift")

    counts = {k:len(c[k]) for k in ["classes", "inputs", "witnesses", "facts", "dependencies", "settings", "unresolved"]}
    counts["instructions"] = sum(len(w["instructions"]) for w in c["witnesses"])
    counts["selfTestChecks"] = len(tests["checks"])
    counts["negativeControls"] = sum(r["id"].startswith("reject-") for r in tests["checks"])
    require(counts == {"classes":38, "inputs":91, "witnesses":484, "facts":22, "dependencies":24,
                       "settings":63, "unresolved":11, "instructions":12318,
                       "selfTestChecks":48, "negativeControls":40}, "reviewed scope drift")

    before = read_json(E / "protected-before.json")
    protected = []
    for row in before:
        path = safe_path(ROOT, row["path"])
        after = file_sha(path)
        require(after == row["sha256"], "protected input changed: " + row["path"])
        protected.append({"path":row["path"], "bytes":path.stat().st_size,
                          "beforeSha256":row["sha256"], "afterSha256":after, "unchanged":True})
    input_checks = []
    for row in c["inputs"]:
        after = file_sha(safe_path(ROOT, row["path"]))
        require(after == row["sha256"], "pinned input changed: " + row["path"])
        input_checks.append({"path":row["path"], "expectedSha256":row["sha256"],
                             "afterSha256":after, "unchanged":True})
    write_json(HERE / "protected-hashes.json", {"schema":"module-behavior-v5-protected-1",
               "status":"UNCHANGED", "protected":protected, "inputPins":input_checks,
               "boundary":"Only the two explicitly protected files have before-capture measurements here; other rows are checked against their contract capture pins."})

    initial = read_json(E / "catalog.json")
    extended = read_json(E / "catalog-extended.json")
    initial_decoded = read_json(E / "selected-bytecode.json")
    extended_decoded = read_json(E / "selected-bytecode-extended.json")
    capture_rows = []
    for script, catalog, decoded, names in [
        ("prepare.py", initial, initial_decoded, ["catalog.json", "selected-bytecode.json"]),
        ("extend.py", extended, extended_decoded, ["catalog-extended.json", "selected-bytecode-extended.json"]),
    ]:
        capture_rows.append({"script":script, "invocations":1, "replayed":False,
                             "observation":"Successful invocation carried from this workstream's earlier session history; raw capture stdout/exit receipt was not retained. No reconstructed exit code is asserted.",
                             "classes":len(catalog["classes"]), "methods":sum(len(x["methods"]) for x in decoded),
                             "inputPins":len(catalog["inputs"]),
                             "outputs":[{"path":(E / name).relative_to(ROOT).as_posix(), "sha256":file_sha(E / name)} for name in names]})
    write_json(E / "capture-provenance.json", {"schema":"module-behavior-v5-capture-provenance-1", "captures":capture_rows,
               "newCompilerInvocations":0, "newStrictOracleInvocations":0, "targetClassesLoadedOrExecuted":False})
    write_json(E / "validation-summary.json", {"schema":"module-behavior-v5-validation-1", "status":"PASS_STATIC_WITNESSES",
               "counts":counts, "contractSha256":file_sha(HERE / "contract.json"), "checkerSha256":file_sha(HERE / "audit.py"),
               "latestCheckReport":"evidence/check-2-report.json", "latestSelfTestReport":"evidence/self-test-2-report.json",
               "commandReceipts":command_receipts, "allAttemptsRetained":True,
               "initialAssemblyFailure":"assemble-1 exited 1 on an incorrect lifecycle-stage method selector before artifact assembly. Corrected from the captured instructions; failure receipt retained.",
               "models":[r for r in tests["checks"] if "cases" in r],
               "newMatches":{"ordinary":[], "adapted":[]}, "carriedMatches":{"fps":1, "coordinates":3},
               "behaviorComplete":False, "compilerInvoked":False, "strictOracleInvoked":False,
               "targetClassesLoadedOrExecuted":False, "protectedInputStatus":"UNCHANGED"})
    write_json(HERE / "dependency-edges.json", {"schema":"module-behavior-v5-typed-edges-1",
               "contractSha256":file_sha(HERE / "contract.json"), "aliasPolicy":c["aliasPolicy"], "dependencies":c["dependencies"]})

    settings = ["# FPS and Coordinates settings ledger", "", "Contract: `contract.json`; 63 reviewed declarations/routes. Exact owners, methods, descriptors, complete instructions and source excerpt hashes are retained there. Alias method IDs resolve through `witness-index.md`.", "",
                "Native and Apollo namespaces are separate. This selected ledger does not close all global settings or anonymous/virtual HUD factory behavior. Packed Apollo color defaults are checked against captured constructor channel values without Java execution.", "",
                "| Namespace | Key | Type | Default | Bounds | Instruction bindings |", "|---|---|---|---|---|---|"]
    for row in c["settings"]:
        bindings = []
        for b in row["literalBindings"] + row["symbolBindings"]:
            bindings.append("`" + b["witnessId"] + "@" + str(b["pc"]) + "` " + b["property"])
        bounds = compact(row["min"]) + ".." + compact(row["max"]) if "min" in row else "—"
        settings.append("| `" + row["namespace"] + "` | `" + row["key"] + "` | " + row["type"] + " | `" + compact(row["default"]) + "` | " + bounds + " | " + "; ".join(bindings) + " |")
    settings += ["", "## Native options absent from these Apollo holders", "",
                 "The reviewed native Coordinates parent declares `mode` and `copyCoords`; the selected public `ModCoordinates` holder does not declare matching paths for those two options. It does declare `decimal-coordinates` and `move-children-individually`, corresponding to native `decimalCoordinates` and `moveChildrenIndividually`. Child-specific native options and enablement also are not inferred as public holder declarations. Native camelCase names must pass the captured adapter's case conversion rather than being treated as Apollo keys directly.", "",
                 "## Reviewed qualifications", ""]
    for row in c["settings"]:
        if row["note"]:
            settings.append("- `" + row["id"] + "`: " + row["note"])
    write_text(HERE / "settings-ledger.md", "\n".join(settings))

    matrix = ["# Six-category completion matrix", "", "The workstream deliverable is a checked static contract and explicit open-boundary review. Neither module is declared behavior-complete. Every row remains `STATIC_PARTIAL_RUNTIME_OPEN`.", "",
              "| Category | FPS complete | Coordinates complete | Selected witnesses | Open rows |", "|---|---|---|---|---|"]
    for row in c["completionMatrix"]:
        matrix.append("| " + row["id"] + ": " + row["category"] + " | false | false | " + ", ".join("`" + w + "`" for w in row["witnessIds"]) + " | " + ", ".join("`" + i + "`" for i in row["unresolvedIds"]) + " |")
    matrix += ["", "## Open boundaries", ""]
    for row in c["unresolved"]:
        matrix += ["### " + row["id"], "", "Status: `" + row["status"] + "`; modules: " + row["modules"] + ". " + row["reason"], ""]
    write_text(HERE / "completion-matrix.md", "\n".join(matrix))

    facts = {r["id"]:r for r in c["facts"]}
    def fact_lines(ids):
        lines = []
        for identity in ids:
            row = facts[identity]
            lines += [row["statement"], "", "Instruction sites: " + refs(row) + ". See the owned witness index for exact identities and source lines.", ""]
        return lines

    documentation = ["# Module behavior v5: FPS and Coordinates", "", "Workstream 14 — November 29, 2026.", "",
        "Result: `PASS_STATIC_WITNESSES`. The bounded offline checker and its 48 self-test groups pass. The deliverable contains source-backed assertions with bytecode witnesses; all six full-behavior completion categories remain open for both modules.", "",
        "Owned artifacts live in `decompiled/roundtrip-candidates/module-behavior-v5/`. `contract.json` is authoritative for witness identities, statements, settings, typed edges, source references, historical receipts and unresolved rows. `RESULT.md`, `settings-ledger.md`, `completion-matrix.md`, `dependency-edges.json`, and `witness-index.md` are navigation and handoff artifacts.", "",
        "## Scope and evidence rules", "",
        "The original archive is pinned to SHA-256 `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`. The unchanged strict verifier source is pinned to `cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`. The checker reads 38 selected classes from the archive as inert bytes. It verifies 484 complete method witnesses containing 12,318 instructions, 91 input pins, 132 highlighted instruction sites, 143 source-excerpt references and 141 setting/symbol/color consistency checks. The 63 setting records cover selected native defaults and the two public Apollo holders; they are not a claim that the native option graph is closed.", "",
        "The extended capture retains 780 methods and 14,717 instructions across those 38 classes. Its initial 31-class capture is also retained. Capture scripts are not replayed. No target code is loaded or executed, no compiler or historical strict oracle is invoked, and no giant whole-archive semantic index is generated.", "",
        "**Source fact:** reviewed readable-source statement tied to pinned source excerpts and complete original method bytes. **Alias/naming guess:** convenience labels such as NativeBase, Scope or an unnamed context predicate, never a runtime inference. **Static linkage:** original Class/member/bootstrap operands, not observed initialization, subscription or dispatch. **Carried structural equality:** historical MATCH under its recorded structural policy and selected scope. **Completed behavior:** would require closure of the six categories and their external boundaries; it is not asserted here.", "",
        "## Creation, registration and native defaults", ""]
    documentation += fact_lines(["registration", "fps-creation", "coordinates-creation", "fps-value"])
    documentation += ["FPS constructor sites establish disabled native default and `reverseOrder=false`. Coordinates defaults are enabled, show-while-typing/text-shadow/background true; border/individual-children/decimal-coordinates false; thickness 0.5 with bounds 0.5..3; background ARGB `0x6F000000`, border ARGB `0x9F000000` (signed -1627389952), mode VERTICAL and copy key KEY_NONE. Shared HUD scale is 1 with bounds 0.25..5. The generated settings ledger lists all 63 selected records and every default/symbol binding PC, including typed-HUD/child/direction/biome settings and Apollo declarations.", "",
        "Registry allocation/constructor PCs are 38/42 for FPS and 170/174 for Coordinates. Module installation of HUD components is separate from the shared HUD's render subscription sites. Startup execution, module availability, version/feature/provider predicates and all relevant virtual implementations remain open.", "",
        "## Enabled state, initialization and scope lifecycle", ""]
    documentation += fact_lines(["enabled-precedence", "initialization", "scope-transitions"])
    documentation += ["The lifecycle-stage synthetic helper selectors were corrected against original operands during assembly: NativeBase.m65 refers to INITIALIZED, m63 to OPTIONS_INITIALIZED, and m61 to CHILDREN_INITIALIZED. The initial failed assembly is retained. Local enable/disable/listener/child paths are reviewed; full reset, close, resource cleanup and actual dispatch execution remain open.", "",
        "## Render, input and value providers", ""]
    documentation += fact_lines(["hud-static-bindings", "hud-dispatch-paint", "coordinate-gates", "coordinate-providers", "coordinate-numeric-conversion", "copy-input"])
    documentation += ["No module-specific tick execution is established by this selected contract. The biome resource's local declaration and captured methods do not establish external resource/provider updates or live event delivery. The copy callback is a Runnable; the FPS string supplier is a Boolean2ObjectFunction, separate from event Consumers. Complete bootstrap operands and original callback method descriptors are retained where invokedynamic occurs.", "",
        "## Configuration, recording and server overrides", ""]
    documentation += fact_lines(["native-persistence", "setting-backing-versus-effective", "recording-versus-disk-server", "hud-persistence", "bracket-migration", "apollo-namespaces", "apollo-server-overrides", "enabled-override-restoration", "apollo-broadcast-gates"])
    documentation += ["## Typed dependency routes", "",
        "These are reviewed static edges with exact instruction sites, not a runtime execution trace. `dependency-edges.json` preserves the full source references and instruction objects.", "",
        "| Edge | Type | From → to | Selected sites |", "|---|---|---|---|"]
    for row in c["dependencies"]:
        documentation.append("| `" + row["id"] + "` | `" + row["kind"] + "` | " + row["from"] + " → " + row["to"] + " | " + refs(row) + " |")
    documentation += ["", "## Completion matrix", "", "Each cell concerns behavior completion, separately from successful checking of selected static evidence.", "",
        "| Category | FPS | Coordinates | Remaining closure |", "|---|---|---|---|"]
    for row in c["completionMatrix"]:
        documentation.append("| " + row["category"] + " | OPEN | OPEN | " + ", ".join("`" + i + "`" for i in row["unresolvedIds"]) + " |")
    documentation += ["", "The complete machine-readable rows and witness links are in contract.json; `completion-matrix.md` expands all 11 unresolved boundaries. Selected bytecode agreement disambiguates captured operations without proving every decompiler region, unsupported attribute's semantics, virtual target, full migration chain or runtime reachability.", "",
        "## Historical structural evidence: carried, never replayed", "",
        "FPS has a carried adapted selected scope of 1/1 MATCH from `adapted/previous-2.json`, profile `previous-2` / historical `previous-seven` scope. The preserved narrow report's SHA-256 is `c3f452d758359f30682d23189ee232a1e3473596da5411475d648429d096a091`. This supersedes the earlier frame-only mismatch as the latest carried adapted structural observation; it adds no new match identity. The original class SHA-256 is `592ae2bb2c161e73eb61b13353e02e08ee980d104a3ab1ae13b774adcc3cdb61`; adapted class SHA-256 is `9fabe4069ff681730ced3cf4c8511d78b6d296fad3da5a0c072f20ecb352bd7a`.", "",
        "Coordinates has a carried adapted selected scope of 3/3 MATCH in `adapted/coordinates.json`, SHA-256 `a0f416b0c633ee16ccd0ab402707572d74f91086ed8472c457634d6a59fa8a4b`. Nine other Coordinates classes remain outside that historical selected closure. This workstream's byte parsing does not turn those classes into compiled source matches.", "",
        "The preserved report copies, source-report pins, result identities and no-replay flags are in `evidence/historical/` and `evidence/no-replay-receipts.json`. The carried adapted-class index is input-pinned. FPS's old full-report path/hash is retained in the narrow report as provenance only; ignored build outputs and original/adapted class bytes were not copied into this bundle. Neither original archive identity, carried structural scope nor selected static witnesses establishes whole-client or runtime parity.", "",
        "**New ordinary MATCH identities: `[]`. New adapted MATCH identities: `[]`.** No compiler scope was emitted or compared, so there are no new selected compiler/oracle failures to omit. The failed owned contract assembly is recorded separately.", "",
        "## Offline checker and validation", "",
        "`audit.py` uses only the Python standard library. With a local CPython available, run from the repository root:", "", "```text",
        "<python> -B decompiled/roundtrip-candidates/module-behavior-v5/audit.py check --root . --contract decompiled/roundtrip-candidates/module-behavior-v5/contract.json",
        "<python> -B decompiled/roundtrip-candidates/module-behavior-v5/audit.py self-test --root . --contract decompiled/roundtrip-candidates/module-behavior-v5/contract.json", "```", "",
        "Measured interpreter: CPython 3.12.13, executable SHA-256 `88b9e780cfdc38597c7f53e20f7165262befa28d9a5e9470360d349e172ecf37`. `measure.py` retained every new assembly/check/self-test attempt and its exit code, script/contract identities, stdout and stderr. Latest acceptance is `check-2` exit 0 and `self-test-2` exit 0 against the final contract/checker hashes. Earlier passing runs remain historical to their earlier hashes. Assemble attempts: 1 exited 1, 2 and 3 exited 0. No earlier experiment was replayed merely to recover output. Capture invocation summaries are labeled as session-history provenance because raw capture stdout/exit receipts were not retained.", "",
        "The 48 test groups include 40 rejection controls, three parser fixtures, the selected-evidence positive check, and four source-derived model groups. Negative controls include actual in-memory class opcode mutation and constant-pool operand mutation preserving method Code bytes/hash; changed PCs/opcodes/branches/bootstrap/metadata; missing methods/bindings; altered source excerpts/defaults/ARGB packing; inflated carried match counts; and runtime/completion promotion. The models cover 24 effective-enabled combinations, 512 combined-gate combinations, eight child-gate combinations and nine cast/negative-coordinate examples. They check explicit models, not execution or equivalence of target code.", "",
        "The parser/checker bounds include 48 classes, 2 MiB/class, 2,400 members per field/method collection, 4,096 witnesses, 25,000 witness instructions, 160 pins and 12 MiB/JSON. Selected original class hashes, class headers, complete instruction lists, resolved operands, branch targets, Code hashes, method/Code attribute hashes, exception tables and required bootstraps are checked. Unknown attribute payloads are hash-retained rather than interpreted. This is not a JVM verifier, type-flow analysis, decompiler, general CFG proof or runtime interpreter. Source statement meaning and dependency-edge interpretation remain reviewed assertions; the checker validates their exact bindings, not arbitrary natural-language semantics. Run both check and self-test: the acceptance check validates all input pins; the self-test focuses on its fixtures and controls.", "",
        "## Integrity and handoff", "",
        "`protected-hashes.json` records unchanged before/after hashes for both explicitly protected inputs and final agreement for every contract input pin. The workstream writes only its new candidate directory and this uniquely named document. It makes no source changes in FPS, Coordinates, HUD, lifecycle or input scopes, no shared-tool or sealed-evidence edits, and no Git operations or subagent calls.", "",
        "`inventory.json` is the terminal write and enumerates every durable file in the owned candidate directory plus this document, excluding only itself, with repository-relative paths, sizes and SHA-256 hashes. RESULT.md is included. The inventory SHA-256 is emitted after sealing and returned in the final handoff instead of embedding a self-referential checksum. No background writer remains."]
    write_text(DOC, "\n".join(documentation))

    result = ["# Workstream 14 result: module-behavior-v5", "", "Status: **PASS_STATIC_WITNESSES — deliverable complete; module behavior remains OPEN.**", "",
        "The final source/bytecode contract covers FPS and Coordinates registration, selected settings/defaults, lifecycle/subscriptions, shared render and copy-input paths, Apollo boundaries, configuration/migration, recording and SERVER override distinctions. All six behavior-completion rows remain false for both modules and all 11 unresolved rows are retained.", "",
        "| Measure | Final result |", "|---|---|", "| Selected classes | 38 |", "| Complete method witnesses | 484 |",
        "| Witness instructions | 12,318 |", "| Input pins | 91 |", "| Reviewed statements / typed edges | 22 / 24 |",
        "| Setting records / literal-symbol-color checks | 63 / 141 |", "| Highlighted instruction sites / source excerpts | 132 / 143 |",
        "| Checker tests / rejection controls | 48 / 40 PASS |", "| New ordinary MATCH identities | `[]` |",
        "| New adapted MATCH identities | `[]` |", "| Carried adapted scopes, no replay | FPS 1/1; Coordinates 3/3 |",
        "| Compiler / strict-oracle invocations | 0 / 0 |", "| Target code loading / execution | none |",
        "| Explicit protected inputs | both unchanged |", "",
        "## Durable paths", "",
        "- `contract.json`: authoritative contract and exact owner/method/descriptor/PC/instruction witnesses.",
        "- `witness-index.md`: identity and highlighted-instruction navigation.",
        "- `settings-ledger.md`: all 63 reviewed defaults and source/bytecode binding routes.",
        "- `dependency-edges.json`: 24 typed static dependency edges with exact sites.",
        "- `completion-matrix.md`: six categories and 11 explicit unresolved boundaries.",
        "- `audit.py`: bounded, executable standard-library offline checker and self-tests.",
        "- `evidence/check-2-report.json`, `evidence/self-test-2-report.json`: final passes.",
        "- `evidence/validation-summary.json`, `evidence/commands/`: every recorded assembly/check/test attempt, exit code and identity pins.",
        "- `evidence/capture-provenance.json`: two one-time captures, without fabricated retrospective exit receipts.",
        "- `evidence/historical/`, `evidence/no-replay-receipts.json`: hash-bound carried strict selected results.",
        "- `protected-hashes.json`: before/after protected measurements and final input-pin agreement.",
        "- `inventory.json`: terminal inventory of every durable owned artifact except itself, including the unique documentation file.",
        "- `fabric-mod/docs/deobfuscation/roundtrip/module-behavior-v5.md`: full reviewed narrative and typed route tables.", "",
        "## Experiments and failures", "",
        "Prepare and seven-class extension each ran once earlier in this workstream; their durable catalogs and decoded witnesses are retained and never replayed. Capture invocation success is carried from session history; raw capture exit/stdout receipts were not retained, and no exit code is reconstructed.", "",
        "All new measured attempts remain in evidence/commands: assemble-1 exit 1 (incorrect lifecycle-stage method selector, corrected against captured operands); assemble-2 and assemble-3 exit 0; check-1/check-2 exit 0; self-test-1/self-test-2 exit 0. The final accepted hashes are those in check-2/self-test-2 and validation-summary.json. There were no new compiler/oracle scopes, emitted classes or selected structural failures. No giant indexing, old experiment replay, Java target loading/execution, Git operation or subagent call occurred.", "",
        "Source-derived models test 24 enabled-state cases, 512 combined visibility cases, eight individual-child cases and nine numeric examples. They do not establish executed target behavior. An actual in-memory opcode change and an operand-only constant-pool mutation with unchanged Code bytes are rejected. No altered target bytes are saved or executed.", "",
        "## Limits and remaining work", "",
        "Selected static consistency does not close startup/feature/version/server eligibility, real callback production/linkage/dispatch, native provider/resource behavior, all virtual/anonymous settings, full reset/close cleanup, the complete migration chain, replay application, input/clipboard delivery, network transport or visual output. Human-readable aliases and unnamed predicates remain naming aids. Unknown attribute semantics, JVM verification and whole-client/general semantic equivalence are outside this checker. Historical FPS and Coordinates structural scopes remain separate from these new static checks and add no new MATCH identities.", "",
        "## Integrity and terminal seal", "",
        "Both protected before/after SHA-256 pairs are equal: archive `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`; verifier `cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`. All 91 input pins agree at finalization. No neighboring source, shared tool or sealed evidence is changed.", "",
        "The inventory excludes only itself and is written after this result and every other owned artifact. Its SHA-256 is emitted by the terminal seal and supplied in the final handoff response; embedding it in an inventoried RESULT.md would make the checksum circular. Verify the seal with a read-only inventory/hash check. Do not rerun finalize.py or mutate this sealed scope. All writes complete synchronously."]
    write_text(HERE / "RESULT.md", "\n".join(result))

    write_json(E / "finalization-report.json", {"schema":"module-behavior-v5-finalization-1", "status":"PASS_PREFLIGHT",
               "counts":counts, "latestValidationHashesAgree":True, "allPinnedInputsUnchanged":True,
               "protectedInputsUnchanged":True, "unresolvedMatrixLinksValid":True, "allWritesSynchronous":True,
               "newOrdinaryMatchEntries":[], "newAdaptedMatchEntries":[],
               "inventoryPolicy":"Final write; repository-relative files with SHA-256 and size; self excluded; digest emitted externally."})
    files = sorted([p for p in HERE.rglob("*") if p.is_file()] + [DOC], key=lambda p:p.relative_to(ROOT).as_posix())
    require(all(p.suffix not in {".class", ".pyc"} for p in files), "loose target or Python cache file")
    inventory = {"schema":"module-behavior-v5-inventory-1", "workstream":14, "date":"2026-11-29",
                 "pathBase":"repository-root", "excluded":[PREFIX + "/inventory.json"],
                 "files":[{"path":p.relative_to(ROOT).as_posix(), "bytes":p.stat().st_size, "sha256":file_sha(p)} for p in files]}
    # This is the final owned write. All following operations are read-only.
    write_json(HERE / "inventory.json", inventory)
    print(json.dumps({"status":"SEALED", "artifacts":len(files), "inventorySha256":file_sha(HERE / "inventory.json"),
                      "contractSha256":file_sha(HERE / "contract.json"), "protectedInputStatus":"UNCHANGED",
                      "targetClassesLoadedOrExecuted":False, "newOrdinaryMatches":[], "newAdaptedMatches":[]}))


if __name__ == "__main__":
    main()
