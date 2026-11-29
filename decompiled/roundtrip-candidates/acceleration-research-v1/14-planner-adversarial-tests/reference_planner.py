"""Independent, synthetic, metadata-only planner prototype; never an acceptance oracle.

Only Python's standard library is imported. Input is an in-memory synthetic case.
There is no file extraction, subprocess, compiler, target import, or report discovery.
The contract is deliberately independent of the coordinator's eventual wire schema.
"""

import base64
import binascii
import hashlib
import io
import json
import re
import stat
import unicodedata
import zipfile
import zlib
from collections import defaultdict


SCHEMA = "synthetic.saved-report/1"
ORACLE = {"name": "frozen-synthetic-verifier", "version": "1", "sha256": "a" * 64}
POLICY = {"id": "synthetic-structural-policy/1", "sha256": "b" * 64,
          "attribute_coverage_sha256": "c" * 64}
LIMITS = {"wire_bytes": 131072, "expanded_bytes": 65536, "ratio": 100,
          "zip_members": 1, "json_depth": 48, "owners": 128,
          "rows": 512, "edges": 1024, "reports": 16}
CACHE_FIELDS = ("planner_schema", "oracle_sha256", "policy_sha256", "identity",
                "request_sha256", "reports_sha256", "inventory_sha256",
                "compile_sha256", "scope_sha256")
HASH = re.compile(r"[0-9a-f]{64}\Z")
CLASS = re.compile(r"[A-Za-z_$][A-Za-z0-9_$]*(?:/[A-Za-z_$][A-Za-z0-9_$]*)*\Z")
DEVICES = {"CON", "PRN", "AUX", "NUL", "CLOCK$"} | {
    prefix + str(number) for prefix in ("COM", "LPT") for number in range(1, 10)}


class Reject(Exception):
    pass


def canonical(value):
    return json.dumps(value, sort_keys=True, separators=(",", ":"),
                      ensure_ascii=False, allow_nan=False).encode("utf-8")


def digest(value):
    return hashlib.sha256(canonical(value)).hexdigest()


def require(condition, reason="INVALID_SCHEMA"):
    if not condition:
        raise Reject(reason)


def exact_keys(obj, names):
    require(type(obj) is dict and set(obj) == set(names))


def strings(value):
    require(type(value) is list and all(type(x) is str for x in value))
    require(len(value) == len(set(value)), "DUPLICATE_IDENTIFIER")
    return value


def identifier(value):
    require(type(value) is str and CLASS.fullmatch(value) is not None,
            "INVALID_CLASS_NAME")


def sha(value):
    require(type(value) is str and HASH.fullmatch(value) is not None, "INVALID_HASH")


def safe_path(value):
    require(type(value) is str and bool(value), "UNSAFE_PATH")
    require(not any(ord(c) < 32 for c in value), "UNSAFE_PATH")
    require("\\" not in value and ":" not in value and not value.startswith("/"),
            "UNSAFE_PATH")
    require(unicodedata.normalize("NFC", value) == value, "UNSAFE_PATH")
    parts = value.split("/")
    require(all(p not in ("", ".", "..") and not p.endswith((" ", "."))
                and p.split(".")[0].rstrip(" ").upper() not in DEVICES for p in parts),
            "UNSAFE_PATH")


def unicode_scalars(value):
    pending = [value]
    while pending:
        item = pending.pop()
        if type(item) is str:
            try:
                item.encode("utf-8", errors="strict")
            except UnicodeEncodeError:
                raise Reject("INVALID_UNICODE")
        elif type(item) is dict:
            pending.extend(item)
            pending.extend(item.values())
        elif type(item) is list:
            pending.extend(item)


def strict_json(raw, limits):
    require(len(raw) <= limits["expanded_bytes"], "EXPANDED_LIMIT")
    try:
        text = raw.decode("utf-8", errors="strict")
    except UnicodeDecodeError:
        raise Reject("INVALID_UTF8")
    depth = 0
    quoted = escaped = False
    for char in text:
        if quoted:
            if escaped:
                escaped = False
            elif char == "\\":
                escaped = True
            elif char == '"':
                quoted = False
        elif char == '"':
            quoted = True
        elif char in "[{":
            depth += 1
            require(depth <= limits["json_depth"], "JSON_DEPTH_LIMIT")
        elif char in "]}":
            depth -= 1

    def pairs(items):
        obj = {}
        for key, value in items:
            require(key not in obj, "DUPLICATE_JSON_KEY")
            obj[key] = value
        return obj

    def constant(_):
        raise Reject("NONFINITE_JSON")

    try:
        parsed = json.loads(text, object_pairs_hook=pairs, parse_constant=constant)
    except (ValueError, RecursionError):
        raise Reject("INVALID_JSON")
    unicode_scalars(parsed)
    return parsed


def decode(wire, limits):
    require(type(wire) is dict and type(wire.get("encoding")) is str)
    encoding = wire["encoding"]
    if encoding == "json":
        exact_keys(wire, ("encoding", "document"))
        try:
            raw = canonical(wire["document"])
        except UnicodeEncodeError:
            raise Reject("INVALID_UNICODE")
        except (ValueError, TypeError, RecursionError):
            raise Reject("INVALID_JSON")
        require(len(raw) <= limits["wire_bytes"], "WIRE_LIMIT")
        return strict_json(raw, limits)
    if encoding == "utf8":
        exact_keys(wire, ("encoding", "text"))
        require(type(wire["text"]) is str)
        try:
            raw = wire["text"].encode("utf-8", errors="strict")
        except UnicodeEncodeError:
            raise Reject("INVALID_UTF8")
    elif encoding in ("bytes-base64", "gzip-base64", "zip-base64"):
        exact_keys(wire, ("encoding", "base64"))
        require(type(wire["base64"]) is str)
        require(len(wire["base64"]) <= 4 * ((limits["wire_bytes"] + 2) // 3),
                "WIRE_LIMIT")
        try:
            raw = base64.b64decode(wire["base64"], validate=True)
        except (ValueError, binascii.Error):
            raise Reject("INVALID_BASE64")
    else:
        raise Reject("UNSUPPORTED_ENCODING")
    require(len(raw) <= limits["wire_bytes"], "WIRE_LIMIT")
    if encoding == "gzip-base64":
        try:
            stream = zlib.decompressobj(16 + zlib.MAX_WBITS)
            expanded = stream.decompress(raw, limits["expanded_bytes"] + 1)
            require(len(expanded) <= limits["expanded_bytes"] and not stream.unconsumed_tail,
                    "EXPANDED_LIMIT")
            require(stream.eof, "TRUNCATED_COMPRESSION")
            require(not stream.unused_data, "TRAILING_COMPRESSION_DATA")
            require(len(expanded) <= max(1, len(raw)) * limits["ratio"], "COMPRESSION_RATIO")
            raw = expanded
        except zlib.error:
            raise Reject("INVALID_COMPRESSION")
    elif encoding == "zip-base64":
        try:
            with zipfile.ZipFile(io.BytesIO(raw)) as archive:
                members = archive.infolist()
                require(len(members) <= limits["zip_members"], "ZIP_MEMBER_LIMIT")
                require(len(members) == 1, "ZIP_LAYOUT")
                member = members[0]
                safe_path(member.orig_filename)
                safe_path(member.filename)
                require(member.filename == "report.json", "ZIP_LAYOUT")
                require(member.header_offset == 0 and not archive.comment and
                        raw[-22:-18] == b"PK\x05\x06" and raw[-2:] == b"\x00\x00", "ZIP_LAYOUT")
                require(not member.is_dir(), "ZIP_LAYOUT")
                require(not stat.S_ISLNK(member.external_attr >> 16), "ZIP_SYMLINK")
                require(not member.flag_bits & 1, "ZIP_ENCRYPTED")
                require(member.compress_type in (zipfile.ZIP_STORED, zipfile.ZIP_DEFLATED),
                        "UNSUPPORTED_COMPRESSION")
                require(member.file_size <= limits["expanded_bytes"], "EXPANDED_LIMIT")
                require(member.file_size <= max(1, member.compress_size) * limits["ratio"],
                        "COMPRESSION_RATIO")
                with archive.open(member) as source:
                    expanded = source.read(limits["expanded_bytes"] + 1)
                require(len(expanded) <= limits["expanded_bytes"], "EXPANDED_LIMIT")
                require(len(expanded) == member.file_size, "ZIP_SIZE_MISMATCH")
                raw = expanded
        except (zipfile.BadZipFile, EOFError, RuntimeError, zlib.error, NotImplementedError):
            raise Reject("INVALID_COMPRESSION")
    return strict_json(raw, limits)


def validate(doc, request, limits):
    exact_keys(doc, ("schema", "report_id", "oracle", "policy", "identity", "scope",
                     "compile", "sources", "results", "nests"))
    require(doc["schema"] == SCHEMA, "SCHEMA_VERSION")
    require(type(doc["report_id"]) is str and bool(doc["report_id"]))
    require(doc["oracle"] == ORACLE, "ORACLE_IDENTITY")
    require(doc["policy"] == POLICY, "POLICY_IDENTITY")
    require(doc["identity"] == request["identity"], "IDENTITY_MISMATCH")
    scope = doc["scope"]
    exact_keys(scope, ("status", "capped", "truncated", "omitted_count", "selected"))
    require(type(scope["capped"]) is bool and type(scope["truncated"]) is bool
            and type(scope["omitted_count"]) is int)
    require(scope["omitted_count"] >= 0)
    require(not scope["capped"] and scope["omitted_count"] == 0, "REPORT_CAPPED")
    require(not scope["truncated"], "REPORT_TRUNCATED")
    require(scope["status"] == "complete", "SELECTED_SCOPE_FAILED")
    for name in strings(scope["selected"]):
        identifier(name)
    require(type(doc["sources"]) is list and type(doc["results"]) is list
            and type(doc["nests"]) is list)
    require(len(doc["sources"]) <= limits["owners"], "OWNER_LIMIT")
    require(len(doc["results"]) <= limits["rows"], "ROW_LIMIT")
    edges = 0
    for source in doc["sources"]:
        exact_keys(source, ("owner", "path", "sha256", "identity", "classes", "dependencies"))
        identifier(source["owner"])
        safe_path(source["path"])
        sha(source["sha256"])
        require(source["identity"] == request["identity"], "IDENTITY_MISMATCH")
        require(bool(strings(source["classes"])))
        for name in source["classes"] + strings(source["dependencies"]):
            identifier(name)
        edges += len(source["dependencies"])
    require(edges <= limits["edges"], "EDGE_LIMIT")
    row_names = []
    for row in doc["results"]:
        exact_keys(row, ("class", "owner", "status", "original_sha256", "recovered_sha256",
                         "source_sha256", "nest_host"))
        identifier(row["class"])
        identifier(row["owner"])
        require(row["status"] in ("MATCH", "MISMATCH", "ERROR", "UNVERIFIED"))
        for field in ("original_sha256", "recovered_sha256", "source_sha256"):
            sha(row[field])
        if row["nest_host"] is not None:
            identifier(row["nest_host"])
        row_names.append(row["class"])
    require(set(scope["selected"]) == set(row_names), "SCOPE_MISMATCH")
    compile_info = doc["compile"]
    exact_keys(compile_info, ("status", "complete", "invocation_id", "units"))
    require(compile_info["status"] in ("success", "failed", "mixed", "skipped"))
    require(type(compile_info["complete"]) is bool and
            type(compile_info["invocation_id"]) is str and bool(compile_info["invocation_id"]))
    require(type(compile_info["units"]) is list)
    for unit in compile_info["units"]:
        exact_keys(unit, ("owner", "status", "identity", "source_sha256"))
        identifier(unit["owner"])
        require(unit["identity"] == request["identity"], "IDENTITY_MISMATCH")
        require(unit["status"] in ("success", "failed", "skipped"))
        sha(unit["source_sha256"])
    for nest in doc["nests"]:
        exact_keys(nest, ("host", "members"))
        identifier(nest["host"])
        for name in strings(nest["members"]):
            identifier(name)
        require(nest["host"] not in nest["members"], "NEST_CONFLICT")


def cache_key(case, docs):
    # Redundant explicit dimensions make omissions visible during integration.
    ordered = sorted(docs, key=lambda d: (d["report_id"], digest(d)))
    return {"planner_schema": "independent-prototype/1", "oracle_sha256": digest(ORACLE),
            "policy_sha256": digest(POLICY), "identity": case["request"]["identity"],
            "request_sha256": digest(case["request"]), "reports_sha256": digest(ordered),
            "inventory_sha256": digest([d["sources"] + d["nests"] for d in ordered]),
            "compile_sha256": digest([d["compile"] for d in ordered]),
            "scope_sha256": digest([d["scope"] for d in ordered])}


def inspect_cache(case, docs):
    entry = case.get("cache")
    if entry is None:
        return "ABSENT"
    if type(entry) is not dict or type(entry.get("key")) is not dict:
        return "IGNORED_INCOMPLETE_KEY"
    if set(entry["key"]) != set(CACHE_FIELDS):
        return "IGNORED_INCOMPLETE_KEY"
    if entry["key"] != cache_key(case, docs):
        return "IGNORED_STALE"
    if entry.get("state") != "committed" or type(entry.get("generation")) is not int or \
            type(entry.get("observed_generation")) is not int or \
            entry["generation"] < 1 or entry["generation"] != entry["observed_generation"]:
        return "IGNORED_CONCURRENT"
    payload = entry.get("payload")
    try:
        payload_digest = digest(payload)
    except (ValueError, TypeError, RecursionError):
        return "IGNORED_CORRUPT"
    if type(payload) is not dict or entry.get("payload_sha256") != payload_digest:
        return "IGNORED_CORRUPT"
    if payload.get("accepted") is not False or payload.get("commands") != []:
        return "IGNORED_UNSAFE_PAYLOAD"
    # Even this is only an integrity hint. The planner always recomputes the plan.
    return "HIT_RECOMPUTED"


def output(decision, reasons=(), groups=(), blocked=(), cache="ABSENT"):
    return {"decision": decision, "reasons": sorted(set(reasons)),
            "plan_groups": [list(g) for g in groups], "blocked_owners": sorted(set(blocked)),
            "cache": cache, "accepted": False, "commands": []}


def plan(case):
    docs = []
    try:
        require(type(case) is dict)
        request = case.get("request")
        exact_keys(request, ("owners", "exclude", "identity"))
        require(request["identity"] in ("ordinary", "adapted"), "IDENTITY_MISMATCH")
        require(bool(strings(request["owners"])), "EMPTY_REQUEST")
        for name in request["owners"] + strings(request["exclude"]):
            identifier(name)
        limits = dict(LIMITS)
        overrides = case.get("limits", {})
        require(type(overrides) is dict and set(overrides) <= set(LIMITS))
        require(all(type(v) is int and v > 0 for v in overrides.values()))
        limits.update(overrides)
        wires = case.get("reports")
        require(type(wires) is list and bool(wires), "NO_REPORTS")
        require(len(wires) <= limits["reports"], "REPORT_LIMIT")
        for wire in wires:
            doc = decode(wire, limits)
            validate(doc, request, limits)
            docs.append(doc)
        sources, paths, rows, nests, report_ids = {}, {}, {}, {}, {}
        source_claims = defaultdict(set)
        compiled = defaultdict(list)
        for doc in docs:
            prior = report_ids.setdefault(doc["report_id"], digest(doc))
            require(prior == digest(doc), "REPORT_ID_COLLISION")
            for source in doc["sources"]:
                owner = source["owner"]
                if owner in sources:
                    require(sources[owner]["sha256"] == source["sha256"], "SOURCE_HASH_CONFLICT")
                    require(sources[owner]["path"] == source["path"], "SOURCE_ALIAS_CONFLICT")
                    require(canonical(sources[owner]) == canonical(source), "SOURCE_METADATA_CONFLICT")
                sources[owner] = source
                path_key = source["path"].casefold()
                if path_key in paths:
                    require(paths[path_key] == owner, "SOURCE_ALIAS_CONFLICT")
                paths[path_key] = owner
                for name in source["classes"]:
                    source_claims[name].add(owner)
                compiled[owner].append(doc["compile"])
            for row in doc["results"]:
                name = row["class"]
                if name in rows:
                    require(rows[name]["original_sha256"] == row["original_sha256"] and
                            rows[name]["recovered_sha256"] == row["recovered_sha256"],
                            "CLASS_HASH_CONFLICT")
                    require(canonical(rows[name]) == canonical(row), "ROW_CONFLICT")
                rows[name] = row
            for nest in doc["nests"]:
                host = nest["host"]
                members = sorted(nest["members"])
                if host in nests:
                    require(nests[host] == members, "NEST_CONFLICT")
                nests[host] = members
        require(len(sources) <= limits["owners"], "OWNER_LIMIT")
        require(len(rows) <= limits["rows"], "ROW_LIMIT")
        require(sum(len(s["dependencies"]) for s in sources.values()) <= limits["edges"],
                "EDGE_LIMIT")
        require(all(len(owners) == 1 for owners in source_claims.values()), "AMBIGUOUS_OWNER")
        for name, row in rows.items():
            require(row["owner"] in sources and source_claims.get(name) == {row["owner"]},
                    "OWNER_MEMBERSHIP_CONFLICT")
            require(row["source_sha256"] == sources[row["owner"]]["sha256"],
                    "SOURCE_HASH_CONFLICT")
        for owner, compilations in compiled.items():
            for compile_info in compilations:
                seen = {}
                for unit in compile_info["units"]:
                    if unit["owner"] in seen:
                        require(seen[unit["owner"]] == unit, "COMPILE_CONFLICT")
                    seen[unit["owner"]] = unit
                    require(unit["owner"] in sources, "COMPILE_OWNER_UNKNOWN")
                    require(unit["source_sha256"] == sources[unit["owner"]]["sha256"],
                            "COMPILE_SOURCE_MISMATCH")

        bad = defaultdict(set)
        for owner, source in sources.items():
            if any(name not in rows for name in source["classes"]):
                bad[owner].add("INCOMPLETE_SOURCE")
            if any(rows[name]["status"] != "MATCH" for name in source["classes"] if name in rows):
                bad[owner].add("NON_MATCH")
            for compile_info in compiled[owner]:
                if compile_info["status"] != "success":
                    bad[owner].add({"failed": "COMPILE_FAILED", "mixed": "COMPILE_MIXED",
                                    "skipped": "COMPILE_INCOMPLETE"}[compile_info["status"]])
                if not compile_info["complete"]:
                    bad[owner].add("COMPILE_INCOMPLETE")
                units = [u for u in compile_info["units"] if u["owner"] == owner]
                if not units:
                    bad[owner].add("COMPILE_INCOMPLETE")
                if any(u["status"] == "failed" for u in units):
                    bad[owner].add("COMPILE_FAILED")
                if any(u["status"] == "skipped" for u in units):
                    bad[owner].add("COMPILE_INCOMPLETE")
        member_hosts = {}
        for host, members in nests.items():
            if host in rows:
                require(rows[host]["nest_host"] is None, "NEST_CONFLICT")
            if host not in rows:
                for member in members:
                    if member in rows:
                        bad[rows[member]["owner"]].add("INCOMPLETE_NEST")
            for member in members:
                require(member not in member_hosts or member_hosts[member] == host, "NEST_CONFLICT")
                member_hosts[member] = host
                if host in rows and member not in rows:
                    bad[rows[host]["owner"]].add("INCOMPLETE_NEST")
                if host in rows and member in rows:
                    require(rows[host]["owner"] == rows[member]["owner"], "NEST_OWNER_CONFLICT")
                    require(rows[member]["nest_host"] == host, "NEST_CONFLICT")
        for name, row in rows.items():
            if row["nest_host"] is not None and member_hosts.get(name) != row["nest_host"]:
                bad[row["owner"]].add("INCOMPLETE_NEST")

        closure = set(request["owners"])
        todo = sorted(closure)
        while todo:
            owner = todo.pop()
            if owner not in sources:
                bad[owner].add("MISSING_DEPENDENCY" if owner not in request["owners"] else "MISSING_OWNER")
                continue
            if owner in request["exclude"]:
                bad[owner].add("DEPENDENCY_EXCLUDED")
            for dependency in sources[owner]["dependencies"]:
                if dependency not in closure:
                    closure.add(dependency)
                    todo.append(dependency)
        changed = True
        while changed:
            changed = False
            for owner in sorted(closure):
                if any(bad[d] for d in sources.get(owner, {}).get("dependencies", [])):
                    if "DEPENDENCY_BLOCKED" not in bad[owner]:
                        bad[owner].add("DEPENDENCY_BLOCKED")
                        changed = True
        cache = inspect_cache(case, docs)
        blocked = sorted(o for o in closure if bad[o])
        if blocked:
            return output("BLOCKED", [r for o in blocked for r in bad[o]], blocked=blocked, cache=cache)

        # Mutual reachability defines SCCs independently of a Tarjan-style main planner.
        reachable = {}
        for start in sorted(closure):
            reached, pending = {start}, [start]
            while pending:
                for dependency in sources[pending.pop()]["dependencies"]:
                    if dependency not in reached:
                        reached.add(dependency)
                        pending.append(dependency)
            reachable[start] = reached
        remaining, components = set(closure), []
        while remaining:
            first = min(remaining)
            component = sorted(x for x in remaining if x in reachable[first] and first in reachable[x])
            components.append(component)
            remaining.difference_update(component)
        groups, emitted = [], set()
        while len(emitted) < len(closure):
            ready = [g for g in components if not set(g) <= emitted and
                     all(d in emitted or d in g for o in g for d in sources[o]["dependencies"])]
            require(bool(ready), "INTERNAL_GRAPH_FAILURE")
            group = min(ready)
            groups.append(group)
            emitted.update(group)
        return output("READY_REVIEW", groups=groups, cache=cache)
    except Reject as error:
        return output("REJECTED", [str(error)],
                      cache="NOT_USED" if type(case) is dict and case.get("cache") else "ABSENT")
