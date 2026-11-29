"""Build NEW deterministic JSON fixtures. Never import any planner to obtain expectations."""

import base64
import copy
import gzip
import hashlib
import io
import json
from pathlib import Path
import stat
import struct
import zipfile


ROOT = Path(__file__).resolve().parent
CASES = []
ORACLE = {"name": "frozen-synthetic-verifier", "version": "1", "sha256": "a" * 64}
POLICY = {"id": "synthetic-structural-policy/1", "sha256": "b" * 64,
          "attribute_coverage_sha256": "c" * 64}


def packed(obj):
    return json.dumps(obj, sort_keys=True, separators=(",", ":"), ensure_ascii=False,
                      allow_nan=False).encode("utf-8")


def fingerprint(obj):
    return hashlib.sha256(packed(obj)).hexdigest()


def token(name):
    return hashlib.sha256(("synthetic-only:" + name).encode("ascii")).hexdigest()


def source(owner="pkg/A", dependencies=(), classes=None):
    return {"owner": owner, "path": "src/" + owner + ".java", "sha256": token(owner + ":source"),
            "identity": "ordinary", "classes": classes if classes is not None else [owner],
            "dependencies": list(dependencies)}


def row(name="pkg/A", owner=None, host=None):
    owner = owner or name
    return {"class": name, "owner": owner, "status": "MATCH",
            "original_sha256": token(name + ":original"),
            "recovered_sha256": token(name + ":recovered"),
            "source_sha256": token(owner + ":source"), "nest_host": host}


def unit(owner):
    return {"owner": owner, "status": "success", "identity": "ordinary",
            "source_sha256": token(owner + ":source")}


def document(graph=None):
    graph = {"pkg/A": []} if graph is None else graph
    owners = sorted(graph)
    return {"schema": "synthetic.saved-report/1", "report_id": "synthetic-report-A",
            "oracle": copy.deepcopy(ORACLE), "policy": copy.deepcopy(POLICY),
            "identity": "ordinary",
            "scope": {"status": "complete", "capped": False, "truncated": False,
                      "omitted_count": 0, "selected": owners},
            "compile": {"status": "success", "complete": True,
                        "invocation_id": "synthetic-compile-A", "units": [unit(o) for o in owners]},
            "sources": [source(o, graph[o]) for o in owners],
            "results": [row(o) for o in owners], "nests": []}


def incoming(doc=None, owners=None):
    return {"request": {"owners": ["pkg/A"] if owners is None else owners,
                        "exclude": [], "identity": "ordinary"},
            "reports": [{"encoding": "json", "document": document() if doc is None else doc}]}


def expected(decision="READY_REVIEW", reasons=(), groups=None, blocked=(), cache="ABSENT"):
    if groups is None:
        groups = [["pkg/A"]] if decision == "READY_REVIEW" else []
    return {"decision": decision, "reasons": sorted(reasons), "plan_groups": groups,
            "blocked_owners": sorted(blocked), "cache": cache, "accepted": False, "commands": []}


def add(name, category, purpose, case=None, decision="READY_REVIEW", reasons=(), groups=None,
        blocked=(), cache="ABSENT"):
    CASES.append({"id": name, "category": category, "purpose": purpose,
                  "input": incoming() if case is None else case,
                  "expected": expected(decision, reasons, groups, blocked, cache)})


def changed(path, value, doc=None):
    case = incoming(copy.deepcopy(document() if doc is None else doc))
    current = case["reports"][0]["document"]
    for key in path[:-1]:
        current = current[key]
    current[path[-1]] = value
    return case


def reject(name, category, reason, case, purpose=None):
    add(name, category, purpose or reason, case, "REJECTED", [reason])


def block(name, category, reasons, case, owners=("pkg/A",), purpose=None):
    add(name, category, purpose or ", ".join(reasons), case, "BLOCKED", reasons, blocked=owners)


def encoded(encoding, raw):
    case = incoming()
    case["reports"] = [{"encoding": encoding, "base64": base64.b64encode(raw).decode("ascii")}]
    return case


def archive(entries, compression=zipfile.ZIP_DEFLATED):
    output = io.BytesIO()
    with zipfile.ZipFile(output, "w") as zipped:
        for name, raw, attrs in entries:
            info = zipfile.ZipInfo(name, date_time=(1980, 1, 1, 0, 0, 0))
            info.compress_type = compression
            if attrs is not None:
                info.create_system = 3
                info.external_attr = attrs
            zipped.writestr(info, raw)
    return output.getvalue()


def wire_text(text):
    case = incoming()
    case["reports"] = [{"encoding": "utf8", "text": text}]
    return case


def attach_cache(case=None):
    # Key construction is the published synthetic protocol, not a call to the tester.
    case = incoming() if case is None else copy.deepcopy(case)
    docs = sorted([w["document"] for w in case["reports"]],
                  key=lambda d: (d["report_id"], fingerprint(d)))
    key = {"planner_schema": "independent-prototype/1", "oracle_sha256": fingerprint(ORACLE),
           "policy_sha256": fingerprint(POLICY), "identity": case["request"]["identity"],
           "request_sha256": fingerprint(case["request"]), "reports_sha256": fingerprint(docs),
           "inventory_sha256": fingerprint([d["sources"] + d["nests"] for d in docs]),
           "compile_sha256": fingerprint([d["compile"] for d in docs]),
           "scope_sha256": fingerprint([d["scope"] for d in docs])}
    payload = {"accepted": False, "commands": [], "untrusted_hint": "review only"}
    case["cache"] = {"key": key, "state": "committed", "generation": 7,
                     "observed_generation": 7, "payload": payload,
                     "payload_sha256": fingerprint(payload)}
    return case


def nest_document():
    doc = document()
    doc["sources"][0]["classes"].append("pkg/A$Inner")
    doc["results"].append(row("pkg/A$Inner", "pkg/A", "pkg/A"))
    doc["scope"]["selected"].append("pkg/A$Inner")
    doc["nests"] = [{"host": "pkg/A", "members": ["pkg/A$Inner"]}]
    return doc


def build():
    add("baseline-review-only", "controls", "A complete MATCH is review eligible; it is never acceptance.")
    add("byte-hashes-may-differ", "controls", "Structural MATCH does not assert byte hash equality.")
    adapted = incoming()
    adapted["request"]["identity"] = "adapted"
    d = adapted["reports"][0]["document"]
    d["identity"] = d["sources"][0]["identity"] = d["compile"]["units"][0]["identity"] = "adapted"
    add("adapted-separate-valid", "controls", "Adapted evidence is reviewable only under its own identity.", adapted)
    duplicate = incoming()
    duplicate["reports"].append(copy.deepcopy(duplicate["reports"][0]))
    add("identical-report-idempotent", "controls", "An identical duplicate cannot create an extra gain.", duplicate)
    d = document()
    d["results"].append(copy.deepcopy(d["results"][0]))
    add("identical-row-idempotent", "controls", "An exact repeated result is a single identity.", incoming(d))

    for label, text, reason in [
        ("empty", "", "INVALID_JSON"),
        ("truncated-object", '{"schema":"synthetic.saved-report/1"', "INVALID_JSON"),
        ("trailing-text", packed(document()).decode() + " trailing", "INVALID_JSON"),
        ("two-documents", packed(document()).decode() * 2, "INVALID_JSON"),
        ("duplicate-key", '{"schema":"x","schema":"y"}', "DUPLICATE_JSON_KEY"),
        ("nested-duplicate-key", '{"a":{"status":"MATCH","status":"ERROR"}}', "DUPLICATE_JSON_KEY"),
        ("nan", '{"v":NaN}', "NONFINITE_JSON"),
        ("infinity", '{"v":Infinity}', "NONFINITE_JSON"),
        ("too-deep", "[" * 49 + "0" + "]" * 49, "JSON_DEPTH_LIMIT"),
        ("array-root", "[]", "INVALID_SCHEMA"),
        ("null-root", "null", "INVALID_SCHEMA"),
        ("bom", "\ufeff" + packed(document()).decode(), "INVALID_JSON"),
    ]:
        reject("json-" + label, "parser", reason, wire_text(text))
    reject("bytes-invalid-utf8", "parser", "INVALID_UTF8", encoded("bytes-base64", b"\xff\xfe{}"))
    case = incoming()
    case["reports"] = [{"encoding": "bytes-base64", "base64": "%%%"}]
    reject("base64-invalid-alphabet", "parser", "INVALID_BASE64", case)
    case = incoming()
    case["reports"] = [{"encoding": "xz-base64", "base64": ""}]
    reject("encoding-unknown", "parser", "UNSUPPORTED_ENCODING", case)
    reject("schema-version-unknown", "parser", "SCHEMA_VERSION", changed(["schema"], "synthetic.saved-report/2"))
    d = document()
    del d["oracle"]
    reject("schema-missing-oracle", "parser", "INVALID_SCHEMA", incoming(d))
    reject("schema-null-results", "parser", "INVALID_SCHEMA", changed(["results"], None))
    reject("scope-bool-as-count", "parser", "INVALID_SCHEMA", changed(["scope", "omitted_count"], True))
    reject("scope-string-capped", "parser", "INVALID_SCHEMA", changed(["scope", "capped"], "false"))
    reject("unknown-command-field", "parser", "INVALID_SCHEMA", changed(["run_command"], "NEVER_EXECUTE_SYNTHETIC_SENTINEL"))
    case = incoming()
    case["reports"] = []
    reject("no-reports", "parser", "NO_REPORTS", case)
    case = incoming()
    case["request"]["owners"] = []
    reject("empty-owner-request", "parser", "EMPTY_REQUEST", case)
    case = incoming()
    case["limits"] = {"wire_bytes": 32}
    reject("wire-size-cap", "parser", "WIRE_LIMIT", case)
    case = incoming()
    case["limits"] = {"expanded_bytes": 32}
    reject("expanded-json-size-cap", "parser", "EXPANDED_LIMIT", case)
    case = incoming()
    case["limits"] = {"reports": 1}
    case["reports"] *= 2
    reject("report-count-cap", "parser", "REPORT_LIMIT", case)
    reject("capped-report", "report-completeness", "REPORT_CAPPED", changed(["scope", "capped"], True))
    reject("positive-omitted-count", "report-completeness", "REPORT_CAPPED", changed(["scope", "omitted_count"], 1))
    reject("marked-truncated-report", "report-completeness", "REPORT_TRUNCATED", changed(["scope", "truncated"], True))
    reject("failed-selected-scope", "report-completeness", "SELECTED_SCOPE_FAILED", changed(["scope", "status"], "failed"))
    reject("selected-set-omits-row", "report-completeness", "SCOPE_MISMATCH", changed(["scope", "selected"], []))

    for section, field in [("oracle", "name"), ("oracle", "version"), ("oracle", "sha256"),
                           ("policy", "id"), ("policy", "sha256"),
                           ("policy", "attribute_coverage_sha256")]:
        reject(section + "-wrong-" + field, "identity-policy",
               "ORACLE_IDENTITY" if section == "oracle" else "POLICY_IDENTITY",
               changed([section, field], "wrong-synthetic-value"))
    reject("report-adapted-under-ordinary", "identity-policy", "IDENTITY_MISMATCH", changed(["identity"], "adapted"))
    reject("source-adapted-under-ordinary", "identity-policy", "IDENTITY_MISMATCH", changed(["sources", 0, "identity"], "adapted"))
    reject("unit-adapted-under-ordinary", "identity-policy", "IDENTITY_MISMATCH", changed(["compile", "units", 0, "identity"], "adapted"))

    payload = packed(document())
    zipped = archive([("report.json", payload, None)])
    gzipped = gzip.compress(payload, mtime=0)
    add("gzip-valid", "compression", "A bounded single gzip member can be decoded as metadata.", encoded("gzip-base64", gzipped))
    add("zip-valid", "compression", "A bounded single report.json is read in memory only.", encoded("zip-base64", zipped))
    add("zip-stored-valid", "compression", "Stored ZIP data follows the same metadata contract.", encoded("zip-base64", archive([("report.json", payload, None)], zipfile.ZIP_STORED)))
    reject("gzip-truncated", "compression", "TRUNCATED_COMPRESSION", encoded("gzip-base64", gzipped[:-5]))
    reject("gzip-concatenated", "compression", "TRAILING_COMPRESSION_DATA", encoded("gzip-base64", gzipped + gzipped))
    reject("gzip-trailing-garbage", "compression", "TRAILING_COMPRESSION_DATA", encoded("gzip-base64", gzipped + b"junk"))
    corrupt = bytearray(gzipped)
    corrupt[-8] ^= 1
    reject("gzip-corrupt-crc", "compression", "INVALID_COMPRESSION", encoded("gzip-base64", bytes(corrupt)))
    reject("gzip-expanded-bomb", "compression", "EXPANDED_LIMIT", encoded("gzip-base64", gzip.compress(b" " * 70000, mtime=0)))
    reject("gzip-ratio-bomb", "compression", "COMPRESSION_RATIO", encoded("gzip-base64", gzip.compress(b" " * 20000, mtime=0)))
    reject("zip-expanded-bomb", "compression", "EXPANDED_LIMIT", encoded("zip-base64", archive([("report.json", b" " * 70000, None)])))
    reject("zip-ratio-bomb", "compression", "COMPRESSION_RATIO", encoded("zip-base64", archive([("report.json", b" " * 20000, None)])))
    reject("zip-truncated-directory", "compression", "INVALID_COMPRESSION", encoded("zip-base64", zipped[:-15]))
    reject("zip-empty", "compression", "ZIP_LAYOUT", encoded("zip-base64", archive([])))
    reject("zip-multiple-members", "compression", "ZIP_MEMBER_LIMIT", encoded("zip-base64", archive([("report.json", payload, None), ("extra.json", payload, None)])))
    reject("zip-duplicate-report-member", "compression", "ZIP_MEMBER_LIMIT", encoded("zip-base64", archive([("report.json", payload, None), ("report.json", payload, None)])))
    reject("zip-nested-archive", "compression", "ZIP_LAYOUT", encoded("zip-base64", archive([("payload.zip", zipped, None)])))
    reject("zip-symlink", "compression", "ZIP_SYMLINK", encoded("zip-base64", archive([("report.json", payload, (stat.S_IFLNK | 0o777) << 16)])))
    reject("zip-unsupported-bzip2", "compression", "UNSUPPORTED_COMPRESSION", encoded("zip-base64", archive([("report.json", payload, None)], zipfile.ZIP_BZIP2)))
    encrypted = bytearray(zipped)
    for signature, delta in [(b"PK\x03\x04", 6), (b"PK\x01\x02", 8)]:
        index = encrypted.index(signature) + delta
        flags = struct.unpack_from("<H", encrypted, index)[0]
        struct.pack_into("<H", encrypted, index, flags | 1)
    reject("zip-encrypted-flag", "compression", "ZIP_ENCRYPTED", encoded("zip-base64", bytes(encrypted)))
    corrupt = bytearray(archive([("report.json", payload, None)], zipfile.ZIP_STORED))
    corrupt[30 + len("report.json") + 10] ^= 1
    reject("zip-crc-mismatch", "compression", "INVALID_COMPRESSION", encoded("zip-base64", bytes(corrupt)))

    for label, path in [("parent", "../report.json"), ("absolute", "/report.json"),
                        ("drive", "C:/report.json"), ("unc", "\\\\host\\share\\report.json"),
                        ("backslash", "..\\report.json"), ("dot", "./report.json"),
                        ("empty-segment", "a//report.json"), ("trailing-dot", "a./report.json"),
                        ("ads", "report.json:stream"), ("reserved", "CON/report.json")]:
        reject("zip-path-" + label, "paths", "UNSAFE_PATH", encoded("zip-base64", archive([(path, payload, None)])))
    for label, path in [("parent", "src/../A.java"), ("absolute", "/src/A.java"),
                        ("drive", "C:/src/A.java"), ("backslash", "src\\A.java"),
                        ("ads", "src/A.java:payload"), ("reserved", "src/NUL.java"),
                        ("control", "src/\x00A.java"), ("trailing-space", "src/A.java "),
                        ("dot", "src/./A.java"), ("double-slash", "src//A.java")]:
        reject("source-path-" + label, "paths", "UNSAFE_PATH", changed(["sources", 0, "path"], path))
    reject("class-name-traversal", "paths", "INVALID_CLASS_NAME", changed(["results", 0, "class"], "../pkg/A"))
    reject("hash-not-sha256", "ownership-hashes", "INVALID_HASH", changed(["results", 0, "original_sha256"], "abc"))
    reject("row-source-hash-conflict", "ownership-hashes", "SOURCE_HASH_CONFLICT", changed(["results", 0, "source_sha256"], "d" * 64))
    d = document()
    d["sources"].append(source("pkg/B", classes=["pkg/A"]))
    reject("ambiguous-source-owner", "ownership-hashes", "AMBIGUOUS_OWNER", incoming(d))
    reject("row-owner-not-in-inventory", "ownership-hashes", "OWNER_MEMBERSHIP_CONFLICT", changed(["results", 0, "owner"], "pkg/Ghost"))
    case = incoming()
    other = document()
    other["report_id"] = "synthetic-report-B"
    other["results"][0]["original_sha256"] = "d" * 64
    case["reports"].append({"encoding": "json", "document": other})
    reject("cross-report-class-hash-conflict", "ownership-hashes", "CLASS_HASH_CONFLICT", case)
    case = incoming()
    other = document()
    other["report_id"] = "synthetic-report-B"
    other["sources"][0]["sha256"] = "d" * 64
    case["reports"].append({"encoding": "json", "document": other})
    reject("cross-report-source-hash-conflict", "ownership-hashes", "SOURCE_HASH_CONFLICT", case)
    case = incoming()
    other = document()
    other["report_id"] = "synthetic-report-B"
    other["sources"][0]["path"] = "alternate/pkg/A.java"
    case["reports"].append({"encoding": "json", "document": other})
    reject("same-owner-conflicting-alias", "ownership-hashes", "SOURCE_ALIAS_CONFLICT", case)
    d = document({"pkg/A": [], "pkg/B": []})
    d["sources"][1]["path"] = d["sources"][0]["path"]
    reject("distinct-owner-same-alias", "ownership-hashes", "SOURCE_ALIAS_CONFLICT", incoming(d))
    case = incoming()
    other = document()
    other["compile"]["invocation_id"] = "synthetic-compile-B"
    case["reports"].append({"encoding": "json", "document": other})
    reject("report-id-reused-for-other-content", "ownership-hashes", "REPORT_ID_COLLISION", case)
    d = document()
    altered = copy.deepcopy(d["results"][0])
    altered["status"] = "ERROR"
    d["results"].append(altered)
    reject("same-hashes-conflicting-status", "ownership-hashes", "ROW_CONFLICT", incoming(d))
    case = incoming()
    other = document()
    other["report_id"] = "synthetic-report-B"
    other["sources"][0]["dependencies"] = ["pkg/B"]
    case["reports"].append({"encoding": "json", "document": other})
    reject("same-source-conflicting-dependencies", "ownership-hashes", "SOURCE_METADATA_CONFLICT", case)

    add("complete-explicit-nest", "nests", "Host and every explicit nested member share a complete source owner.", incoming(nest_document()))
    d = nest_document()
    d["results"].pop()
    d["scope"]["selected"].pop()
    block("missing-nested-row", "nests", ["INCOMPLETE_SOURCE", "INCOMPLETE_NEST"], incoming(d))
    d = nest_document()
    d["results"].pop(0)
    d["scope"]["selected"].pop(0)
    block("missing-host-row", "nests", ["INCOMPLETE_SOURCE", "INCOMPLETE_NEST"], incoming(d))
    d = nest_document()
    d["nests"] = []
    block("member-without-nest-record", "nests", ["INCOMPLETE_NEST"], incoming(d))
    d = nest_document()
    d["results"][1]["nest_host"] = "pkg/Other"
    reject("member-host-disagrees", "nests", "NEST_CONFLICT", incoming(d))
    d = nest_document()
    d["nests"][0]["members"].append("pkg/A$Unmeasured")
    block("nest-member-outside-source-list", "nests", ["INCOMPLETE_NEST"], incoming(d))
    d = nest_document()
    d["nests"].append({"host": "pkg/Other", "members": ["pkg/A$Inner"]})
    reject("member-two-hosts", "nests", "NEST_CONFLICT", incoming(d))
    d = nest_document()
    d["nests"][0]["members"].append("pkg/A")
    reject("nest-self-member", "nests", "NEST_CONFLICT", incoming(d))
    d = document({"pkg/A": [], "pkg/A$Inner": []})
    d["results"][1]["nest_host"] = "pkg/A"
    d["nests"] = [{"host": "pkg/A", "members": ["pkg/A$Inner"]}]
    reject("nest-spans-source-owners", "nests", "NEST_OWNER_CONFLICT", incoming(d))
    add("dollar-top-level-no-inferred-nest", "nests", "A dollar sign alone is not proof of a JVM nest.", incoming(document({"pkg/A$Legal": []}), ["pkg/A$Legal"]), groups=[["pkg/A$Legal"]])

    add("dependency-adds-parent", "dependencies", "The parent is included even if only the child is requested.",
        incoming(document({"pkg/A": ["pkg/B"], "pkg/B": []})), groups=[["pkg/B"], ["pkg/A"]])
    add("dependency-transitive-order", "dependencies", "Three levels are ordered prerequisites first.",
        incoming(document({"pkg/A": ["pkg/B"], "pkg/B": ["pkg/C"], "pkg/C": []})),
        groups=[["pkg/C"], ["pkg/B"], ["pkg/A"]])
    block("missing-parent", "dependencies", ["MISSING_DEPENDENCY", "DEPENDENCY_BLOCKED"],
          incoming(document({"pkg/A": ["pkg/B"]})), ["pkg/A", "pkg/B"])
    block("requested-owner-not-found", "dependencies", ["MISSING_OWNER"], incoming(document(), ["pkg/Ghost"]), ["pkg/Ghost"])
    case = incoming(document({"pkg/A": ["pkg/B"], "pkg/B": []}))
    case["request"]["exclude"] = ["pkg/B"]
    block("excluded-parent-no-optional-subset", "dependencies", ["DEPENDENCY_EXCLUDED", "DEPENDENCY_BLOCKED"], case, ["pkg/A", "pkg/B"])
    d = document({"pkg/A": ["pkg/B"], "pkg/B": ["pkg/C"], "pkg/C": []})
    d["results"][2]["status"] = "ERROR"
    block("transitive-failed-parent", "dependencies", ["NON_MATCH", "DEPENDENCY_BLOCKED"], incoming(d), ["pkg/A", "pkg/B", "pkg/C"])
    d = document({"pkg/A": ["pkg/B"], "pkg/B": []})
    d["compile"]["units"][1]["status"] = "failed"
    block("match-child-failed-compiled-parent", "dependencies", ["COMPILE_FAILED", "DEPENDENCY_BLOCKED"], incoming(d), ["pkg/A", "pkg/B"])
    add("two-owner-cycle-atomic", "dependencies", "A complete cycle is one review group, never individually promoted.",
        incoming(document({"pkg/A": ["pkg/B"], "pkg/B": ["pkg/A"]})), groups=[["pkg/A", "pkg/B"]])
    add("self-cycle-terminates", "dependencies", "Self dependency does not cause recursion or repeated owners.",
        incoming(document({"pkg/A": ["pkg/A"]})))
    add("cycle-with-prerequisite", "dependencies", "A cycle's external prerequisite precedes the whole cycle.",
        incoming(document({"pkg/A": ["pkg/B", "pkg/C"], "pkg/B": ["pkg/A"], "pkg/C": []})),
        groups=[["pkg/C"], ["pkg/A", "pkg/B"]])
    d = document({"pkg/A": ["pkg/B"], "pkg/B": ["pkg/A"]})
    d["results"][1]["status"] = "MISMATCH"
    block("failed-cycle-peer-blocks-all", "dependencies", ["NON_MATCH", "DEPENDENCY_BLOCKED"], incoming(d), ["pkg/A", "pkg/B"])
    d = document({"pkg/A": ["pkg/B"], "pkg/B": ["pkg/A", "pkg/C"]})
    block("cycle-missing-external-parent", "dependencies", ["MISSING_DEPENDENCY", "DEPENDENCY_BLOCKED"], incoming(d), ["pkg/A", "pkg/B", "pkg/C"])
    add("diamond-no-duplicate-owner", "dependencies", "A shared prerequisite appears once with deterministic siblings.",
        incoming(document({"pkg/A": ["pkg/B", "pkg/C"], "pkg/B": ["pkg/D"],
                           "pkg/C": ["pkg/D"], "pkg/D": []})),
        groups=[["pkg/D"], ["pkg/B"], ["pkg/C"], ["pkg/A"]])
    d = document({"pkg/A": [], "pkg/B": []})
    d["results"][1]["status"] = "ERROR"
    add("unrequested-unrelated-failure", "dependencies", "Failure outside the request closure is not silently added to it.", incoming(d))
    block("atomic-multiple-request-one-fails", "dependencies", ["NON_MATCH"], incoming(d, ["pkg/A", "pkg/B"]), ["pkg/B"])
    reject("duplicate-dependency", "dependencies", "DUPLICATE_IDENTIFIER", changed(["sources", 0, "dependencies"], ["pkg/B", "pkg/B"]))
    case = incoming(document({"pkg/A": [], "pkg/B": []}))
    case["limits"] = {"owners": 1}
    reject("owner-count-budget", "dependencies", "OWNER_LIMIT", case)
    case = incoming(nest_document())
    case["limits"] = {"rows": 1}
    reject("row-count-budget", "dependencies", "ROW_LIMIT", case)
    case = incoming(document({"pkg/A": ["pkg/B", "pkg/C"], "pkg/B": [], "pkg/C": []}))
    case["limits"] = {"edges": 1}
    reject("edge-count-budget", "dependencies", "EDGE_LIMIT", case)

    for status, reason in [("failed", "COMPILE_FAILED"), ("mixed", "COMPILE_MIXED"), ("skipped", "COMPILE_INCOMPLETE")]:
        block("compile-report-" + status, "compile-promotion", [reason], changed(["compile", "status"], status))
    block("compile-not-complete", "compile-promotion", ["COMPILE_INCOMPLETE"], changed(["compile", "complete"], False))
    block("compile-unit-missing", "compile-promotion", ["COMPILE_INCOMPLETE"], changed(["compile", "units"], []))
    block("compile-unit-failed-with-match-row", "compile-promotion", ["COMPILE_FAILED"], changed(["compile", "units", 0, "status"], "failed"))
    block("compile-unit-skipped-with-match-row", "compile-promotion", ["COMPILE_INCOMPLETE"], changed(["compile", "units", 0, "status"], "skipped"))
    reject("compile-unit-old-source", "compile-promotion", "COMPILE_SOURCE_MISMATCH", changed(["compile", "units", 0, "source_sha256"], "d" * 64))
    reject("compile-unit-unknown-owner", "compile-promotion", "COMPILE_OWNER_UNKNOWN", changed(["compile", "units", 0, "owner"], "pkg/Ghost"))
    d = document()
    failed_unit = unit("pkg/A")
    failed_unit["status"] = "failed"
    d["compile"]["units"].append(failed_unit)
    reject("compile-duplicate-conflicting-unit", "compile-promotion", "COMPILE_CONFLICT", incoming(d))
    d = document({"pkg/A": [], "pkg/B": []})
    d["compile"]["status"] = "mixed"
    d["compile"]["units"][1]["status"] = "failed"
    block("mixed-job-successful-unit-not-promoted", "compile-promotion", ["COMPILE_MIXED"], incoming(d))
    block("mixed-job-request-all-not-promoted", "compile-promotion", ["COMPILE_MIXED", "COMPILE_FAILED"], incoming(d, ["pkg/A", "pkg/B"]), ["pkg/A", "pkg/B"])
    for status in ("ERROR", "MISMATCH", "UNVERIFIED"):
        block("result-" + status.lower(), "compile-promotion", ["NON_MATCH"], changed(["results", 0, "status"], status))

    add("cache-valid-still-recomputed", "cache", "A complete cache key cannot replace fresh metadata planning.", attach_cache(), cache="HIT_RECOMPUTED")
    for field in list(attach_cache()["cache"]["key"]):
        case = attach_cache()
        del case["cache"]["key"][field]
        add("cache-omits-" + field, "cache", "Omitting a binding field invalidates the hint, with safe recomputation.", case, cache="IGNORED_INCOMPLETE_KEY")
    for field in list(attach_cache()["cache"]["key"]):
        case = attach_cache()
        case["cache"]["key"][field] = "stale-synthetic-value"
        add("cache-stale-" + field, "cache", "Every explicit cache dimension participates in identity.", case, cache="IGNORED_STALE")
    for label, mutation in [
        ("uncommitted", {"state": "writing"}),
        ("generation-race", {"observed_generation": 8}),
        ("generation-bool", {"generation": True, "observed_generation": True}),
        ("generation-zero", {"generation": 0, "observed_generation": 0}),
    ]:
        case = attach_cache()
        case["cache"].update(mutation)
        add("cache-" + label, "cache", "An incomplete or raced write is ignored rather than consumed.", case, cache="IGNORED_CONCURRENT")
    case = attach_cache()
    case["cache"]["payload_sha256"] = "d" * 64
    add("cache-payload-digest-mismatch", "cache", "A torn payload cannot be trusted.", case, cache="IGNORED_CORRUPT")
    for label, field, value in [("acceptance-injection", "accepted", True),
                                ("command-injection", "commands", ["NEVER_EXECUTE_SYNTHETIC_SENTINEL"])]:
        case = attach_cache()
        case["cache"]["payload"][field] = value
        case["cache"]["payload_sha256"] = fingerprint(case["cache"]["payload"])
        add("cache-" + label, "cache", "Even hash-consistent unsafe cache output is discarded.", case, cache="IGNORED_UNSAFE_PAYLOAD")
    case = attach_cache()
    case["cache"]["payload"]["untrusted_plan"] = [["pkg/Ghost"]]
    case["cache"]["payload_sha256"] = fingerprint(case["cache"]["payload"])
    add("cache-forged-plan-recomputed", "cache", "A well-hashed fake review plan cannot add missing owners.", case, cache="HIT_RECOMPUTED")
    case = attach_cache()
    case["reports"][0]["document"]["compile"]["status"] = "failed"
    block("cache-hit-cannot-resurrect-compile-failure", "cache", ["COMPILE_FAILED"], case)
    CASES[-1]["expected"]["cache"] = "IGNORED_STALE"
    case = attach_cache()
    case["reports"][0]["document"]["oracle"]["sha256"] = "d" * 64
    add("cache-cannot-bypass-oracle-validation", "cache", "Report identity validation precedes cache use.", case,
        "REJECTED", ["ORACLE_IDENTITY"], cache="NOT_USED")

    # Second adversarial pass: challenge platform aliases, ZIP parser normalization,
    # Unicode handling and inclusive budgets rather than mirroring happy paths.
    for label, path in [("com9", "src/COM9.java"), ("lpt9", "src/LPT9.java"),
                        ("device-with-space", "src/CON .java"),
                        ("non-nfc", "src/e\u0301/A.java")]:
        reject("source-path-" + label, "paths", "UNSAFE_PATH", changed(["sources", 0, "path"], path))
    d = document({"pkg/A": [], "pkg/B": []})
    d["sources"][1]["path"] = "SRC/PKG/a.JAVA"
    reject("source-alias-windows-case-collision", "ownership-hashes", "SOURCE_ALIAS_CONFLICT", incoming(d))
    reject("json-escaped-lone-surrogate", "parser", "INVALID_UNICODE",
           wire_text(json.dumps({**document(), "report_id": "\ud800"})))
    reject("document-lone-surrogate-path", "parser", "INVALID_UNICODE",
           changed(["sources", 0, "path"], "src/\ud800.java"))
    nul_name = archive([("report.json?evil", payload, None)], zipfile.ZIP_STORED)
    nul_name = nul_name.replace(b"report.json?evil", b"report.json\x00evil")
    reject("zip-nul-name-normalization", "paths", "UNSAFE_PATH", encoded("zip-base64", nul_name))
    reject("zip-polyglot-prefix", "compression", "ZIP_LAYOUT", encoded("zip-base64", b"prefix" + zipped))
    reject("zip-trailing-data", "compression", "ZIP_LAYOUT", encoded("zip-base64", zipped + b"trailer"))
    d = nest_document()
    d["results"][0]["nest_host"] = "pkg/A$Inner"
    d["nests"].append({"host": "pkg/A$Inner", "members": ["pkg/A"]})
    reject("nest-host-is-also-nest-member", "nests", "NEST_CONFLICT", incoming(d))
    case = attach_cache()
    case["cache"]["payload"]["invalid_unicode"] = "\ud800"
    add("cache-malformed-unicode-payload", "cache", "A malformed cache payload is ignored without crashing.",
        case, cache="IGNORED_CORRUPT")
    case = incoming()
    case["cache"] = []
    add("cache-wrong-root-type", "cache", "Malformed cache containers cannot become authoritative.",
        case, cache="IGNORED_INCOMPLETE_KEY")

    for field in ("wire_bytes", "expanded_bytes"):
        case = incoming()
        case["limits"] = {field: len(payload)}
        add("boundary-equal-" + field, "boundaries", "The exact byte budget is inclusive.", case)
        case = incoming()
        case["limits"] = {field: len(payload) - 1}
        reject("boundary-over-" + field, "boundaries",
               "WIRE_LIMIT" if field == "wire_bytes" else "EXPANDED_LIMIT", case)
    case = incoming(document({"pkg/A": ["pkg/B"], "pkg/B": []}))
    case["limits"] = {"owners": 2, "rows": 2, "edges": 1}
    add("boundary-equal-owner-row-edge-counts", "boundaries", "Owner, row and dependency caps are inclusive.",
        case, groups=[["pkg/B"], ["pkg/A"]])
    case = incoming()
    case["limits"] = {"json_depth": 4}
    add("boundary-equal-json-depth", "boundaries", "The deepest container is at the inclusive depth bound.", case)
    case = incoming()
    case["limits"] = {"json_depth": 3}
    reject("boundary-over-json-depth", "boundaries", "JSON_DEPTH_LIMIT", case)

    ids = [case["id"] for case in CASES]
    assert len(ids) == len(set(ids)), "fixture IDs must be unique"
    corpus = {"format": "planner-adversarial-corpus/1", "synthetic": True,
              "expected_contract": "CONTRACT.md", "cases": CASES}
    target = ROOT / "fixtures" / "cases.json"
    target.parent.mkdir(exist_ok=True)
    target.write_text(json.dumps(corpus, indent=2, ensure_ascii=True) + "\n", encoding="utf-8")
    print(json.dumps({"fixture_file": "fixtures/cases.json", "cases": len(CASES),
                      "expected_decisions": "hand-authored; no planner imported"}, sort_keys=True))


if __name__ == "__main__":
    build()
