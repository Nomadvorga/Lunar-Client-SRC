"""METADATA-ONLY PROTOTYPE. No Java compilation, parsing, loading, or execution.

Digest descriptors are caller-supplied metadata, NOT independently established
file provenance. A production collector and trusted commit registry are required.
The cache stores only JSON; no cached executable or verifier result is accepted.
"""
from __future__ import annotations

import hashlib
import json
import os
from pathlib import Path
import re
import shutil
import stat
import tempfile
import time


DOMAIN = b"roundtrip-metadata-cache-prototype-v1\x00"
MAX_JSON = 1024 * 1024
MAX_DEPTH = 48
STAGES = {"tool-build", "compiler-version", "archive-index", "class-parse"}


class Rejected(ValueError):
    pass


class Busy(Rejected):
    pass


class Conflict(Rejected):
    pass


def need(ok, reason):
    if not ok:
        raise Rejected(reason)


def keys(value, fields):
    need(type(value) is dict and set(value) == set(fields.split()), "schema keys")


def digest(value):
    return hashlib.sha256(value).hexdigest()


def sha(value):
    need(type(value) is str and re.fullmatch(r"[0-9a-f]{64}", value), "sha256")


def text(value):
    need(type(value) is str and value and "\x00" not in value, "text")


def integer(value):
    need(type(value) is int and 0 <= value <= (1 << 63) - 1, "integer")


def json_value(value, depth=0):
    need(depth < MAX_DEPTH, "depth")
    if value is None or type(value) in (bool, str):
        return
    if type(value) is int:
        need(-(1 << 63) <= value <= (1 << 63) - 1, "integer range")
        return
    if type(value) is list:
        for child in value:
            json_value(child, depth + 1)
        return
    if type(value) is dict:
        for name, child in value.items():
            need(type(name) is str, "object key")
            json_value(child, depth + 1)
        return
    raise Rejected("non-canonical JSON type")


def canonical(value):
    json_value(value)
    raw = json.dumps(value, ensure_ascii=True, sort_keys=True, separators=(",", ":")).encode("ascii")
    need(len(raw) <= MAX_JSON, "JSON bound")
    return raw


def strict_json(raw):
    need(len(raw) <= MAX_JSON, "JSON bound")

    def pairs(rows):
        out = {}
        for key, value in rows:
            need(key not in out, "duplicate JSON key")
            out[key] = value
        return out

    try:
        value = json.loads(raw.decode("utf-8"), object_pairs_hook=pairs,
                           parse_float=lambda _: (_ for _ in ()).throw(Rejected("float")),
                           parse_constant=lambda _: (_ for _ in ()).throw(Rejected("constant")))
        canonical(value)
        return value
    except (UnicodeError, json.JSONDecodeError, RecursionError) as error:
        raise Rejected("malformed JSON") from error


def file_descriptor(row):
    keys(row, "path sha256 bytes")
    text(row["path"])
    sha(row["sha256"])
    integer(row["bytes"])


def files(rows):
    need(type(rows) is list, "file descriptors")
    for row in rows:
        file_descriptor(row)
    need(len({r["path"] for r in rows}) == len(rows), "duplicate descriptor path")


def request_key(request):
    """Arrays retain order. Only JSON object property order is normalized.

    inventories_sha256 binds the full sorted JDK/dependency tree manifest under
    the protocol in RESULT.md. This prototype does not scan those trees.
    """
    keys(request, "schema stage protocol_sha256 executables jdks tool_sources helper_sources argv classpaths inputs oracle context scope")
    need(request["schema"] == "metadata-cache-request-v1", "request schema")
    need(request["stage"] in STAGES, "stage")
    sha(request["protocol_sha256"])
    need(type(request["executables"]) is list and request["executables"], "executables")
    for executable in request["executables"]:
        keys(executable, "role file jdk_role")
        text(executable["role"])
        text(executable["jdk_role"])
        file_descriptor(executable["file"])
    roles = [r["role"] for r in request["executables"]]
    need(len(set(roles)) == len(roles), "duplicate executable role")
    need(type(request["jdks"]) is list and request["jdks"], "JDKs")
    for jdk in request["jdks"]:
        keys(jdk, "role realpath inventory_sha256 file_count")
        text(jdk["role"])
        text(jdk["realpath"])
        sha(jdk["inventory_sha256"])
        integer(jdk["file_count"])
        need(jdk["file_count"] > 0, "empty JDK closure")
    jdk_roles = [r["role"] for r in request["jdks"]]
    need(len(set(jdk_roles)) == len(jdk_roles), "duplicate JDK role")
    need(all(r["jdk_role"] in jdk_roles for r in request["executables"]), "unknown JDK role")
    files(request["tool_sources"])
    files(request["helper_sources"])
    need(request["tool_sources"], "tool sources required")
    need(not ({r["path"] for r in request["tool_sources"]} &
              {r["path"] for r in request["helper_sources"]}), "source role overlap")
    need(type(request["argv"]) is list, "argv")
    for arg in request["argv"]:
        need(type(arg) is str and "\x00" not in arg, "argv string")
    need(type(request["classpaths"]) is list, "classpaths")
    for cp in request["classpaths"]:
        keys(cp, "role entries")
        text(cp["role"])
        files(cp["entries"])
    cp_roles = [r["role"] for r in request["classpaths"]]
    need(len(set(cp_roles)) == len(cp_roles), "duplicate classpath role")
    files(request["inputs"])
    keys(request["oracle"], "policy verifier_source_sha256 parser_schema limits_sha256")
    text(request["oracle"]["policy"])
    text(request["oracle"]["parser_schema"])
    sha(request["oracle"]["verifier_source_sha256"])
    sha(request["oracle"]["limits_sha256"])
    keys(request["context"], "cwd os arch environment runtime_identity_sha256")
    for field in ("cwd", "os", "arch"):
        text(request["context"][field])
    sha(request["context"]["runtime_identity_sha256"])
    environment = request["context"]["environment"]
    need(type(environment) is dict, "environment")
    for name, value in environment.items():
        text(name)
        need(type(value) is str and "\x00" not in value, "environment value")
    keys(request["scope"], "pipeline manifest_sha256 entries")
    need(request["scope"]["pipeline"] in {"ordinary", "adapted", "synthetic"}, "pipeline")
    sha(request["scope"]["manifest_sha256"])
    need(type(request["scope"]["entries"]) is list, "scope entries")
    for entry in request["scope"]["entries"]:
        text(entry)
    need(len(set(request["scope"]["entries"])) == len(request["scope"]["entries"]), "duplicate scope")
    encoded = canonical(request)
    return digest(DOMAIN + len(encoded).to_bytes(8, "big") + encoded)


def origin_ok(origin):
    keys(origin, "kind run_id receipt_sha256 elapsed_ns")
    need(origin["kind"] in {"fresh-execution", "saved-evidence"}, "origin kind")
    text(origin["run_id"])
    sha(origin["receipt_sha256"])
    if origin["elapsed_ns"] is not None:
        integer(origin["elapsed_ns"])


def no_links(path):
    # Reparse points include Windows junctions. Trust/ACL and race hardening are
    # production prerequisites; this is not an adversarial filesystem sandbox.
    for item in (path, *path.parents):
        try:
            info = item.lstat()
        except FileNotFoundError:
            continue
        need(not stat.S_ISLNK(info.st_mode), "symlink")
        need(not (getattr(info, "st_file_attributes", 0) & 0x400), "reparse point")


class MetadataCache:
    """Single-file JSON envelope committed by same-filesystem directory rename.

    lookup requires a commit digest from OUTSIDE the cache. A self-described
    digest read from entry.json is not a trust anchor. No executable cache API.
    """

    def __init__(self, root):
        self.root = Path(root).absolute()
        no_links(self.root)
        self.root.mkdir(parents=True, exist_ok=True)

    def publish(self, request, payload, origin):
        key = request_key(request)
        origin_ok(origin)
        keys(payload, "schema metadata")
        need(payload["schema"] == "synthetic-metadata-only-v1", "payload schema")
        canonical(payload)
        # Detach caller-owned dictionaries before storing anything.
        envelope = strict_json(canonical({"schema": "metadata-cache-entry-v1", "state": "COMPLETE",
                    "request_key": key, "request": request, "payload": payload,
                    "payload_sha256": digest(canonical(payload)), "origin": origin}))
        raw = canonical(envelope)
        no_links(self.root)
        lock = self.root / (key + ".lock")
        try:
            fd = os.open(lock, os.O_CREAT | os.O_EXCL | os.O_WRONLY, 0o600)
        except FileExistsError as error:
            raise Busy("writer lock; no automatic stale-lock deletion") from error
        staged = None
        try:
            with os.fdopen(fd, "wb") as stream:
                stream.write(canonical({"pid": os.getpid(), "key": key}))
                stream.flush()
                os.fsync(stream.fileno())
            destination = self.root / key
            need(not destination.is_symlink(), "destination symlink")
            if destination.exists():
                raise Conflict("immutable destination already exists")
            staged = Path(tempfile.mkdtemp(prefix=".stage-" + key[:12] + "-", dir=self.root))
            with (staged / "entry.json").open("xb") as stream:
                stream.write(raw)
                stream.flush()
                os.fsync(stream.fileno())
            # Never replace an existing committed entry. One trusted writer per
            # key; production must qualify atomic rename and directory durability.
            os.rename(staged, destination)
            staged = None
            return {"key": key, "commit_sha256": digest(raw)}
        finally:
            if staged is not None:
                shutil.rmtree(staged)  # Only this call's new staging directory.
            lock.unlink()

    def lookup(self, request, trusted_commit_sha256):
        started = time.perf_counter_ns()
        key = request_key(request)
        sha(trusted_commit_sha256)
        directory = self.root / key
        no_links(directory / "entry.json")
        need(directory.is_dir(), "miss")
        need({p.name for p in directory.iterdir()} == {"entry.json"}, "unexpected inventory")
        file = directory / "entry.json"
        need(file.is_file() and file.stat().st_size <= MAX_JSON, "entry bound/type")
        with file.open("rb") as stream:
            raw = stream.read(MAX_JSON + 1)
        need(len(raw) <= MAX_JSON, "entry bound")
        need(digest(raw) == trusted_commit_sha256, "untrusted/tampered commit")
        envelope = strict_json(raw)
        keys(envelope, "schema state request_key request payload payload_sha256 origin")
        need(envelope["schema"] == "metadata-cache-entry-v1" and envelope["state"] == "COMPLETE", "incomplete entry")
        need(envelope["request_key"] == key and request_key(envelope["request"]) == key, "request binding")
        need(canonical(envelope["request"]) == canonical(request), "request collision")
        keys(envelope["payload"], "schema metadata")
        need(envelope["payload"]["schema"] == "synthetic-metadata-only-v1", "payload schema")
        need(digest(canonical(envelope["payload"])) == envelope["payload_sha256"], "payload digest")
        origin_ok(envelope["origin"])
        return {"activity": "cache-hit", "fresh_execution": False, "key": key,
                "commit_sha256": trusted_commit_sha256, "origin": envelope["origin"],
                "payload": envelope["payload"], "lookup_elapsed_ns": time.perf_counter_ns() - started,
                "fresh_compile_elapsed_ns": None, "fresh_verification_elapsed_ns": None,
                "accepted_client_classes_added": 0}
