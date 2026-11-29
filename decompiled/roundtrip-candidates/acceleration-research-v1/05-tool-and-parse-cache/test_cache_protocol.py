"""New synthetic metadata checks only; never runs repository Java tools/tests."""
from concurrent.futures import ThreadPoolExecutor
from copy import deepcopy
import json
from pathlib import Path
import platform
import tempfile
import threading
import unittest

from cache_protocol import (Busy, Conflict, MetadataCache, Rejected, canonical,
                            digest, request_key, strict_json)


HERE = Path(__file__).resolve().parent


def descriptor(path, body):
    raw = body.encode("utf-8")
    return {"path": path, "sha256": digest(raw), "bytes": len(raw)}


def request():
    # All Java/JDK/archive names and hashes below represent invented byte strings.
    # No original archive, compiler, source closure, or target class is opened.
    return {"schema": "metadata-cache-request-v1", "stage": "tool-build",
            "protocol_sha256": digest(b"synthetic protocol"),
            "executables": [{"role": "host-javac", "file": descriptor("X:/jdk/bin/javac.exe", "launcher"), "jdk_role": "host"}],
            "jdks": [{"role": "host", "realpath": "X:/jdk", "inventory_sha256": digest(b"complete synthetic JDK tree"), "file_count": 6}],
            "tool_sources": [descriptor("X:/src/Verifier.java", "verifier synthetic source")],
            "helper_sources": [descriptor("X:/src/Helper.java", "helper synthetic source")],
            "argv": ["-proc:none", "-implicit:none", "-encoding", "UTF-8", "-d", "X:/stable/out", "X:/src/Verifier.java", "X:/src/Helper.java"],
            "classpaths": [{"role": "compiler", "entries": [descriptor("X:/deps/a.jar", "a"), descriptor("X:/deps/b.jar", "b")]}],
            "inputs": [descriptor("X:/original.jar", "invented archive bytes")],
            "oracle": {"policy": "resolved-class-structure-v1", "verifier_source_sha256": digest(b"verifier synthetic source"),
                       "parser_schema": "frozen-snapshot-v1", "limits_sha256": digest(b"64MiB;depth128")},
            "context": {"cwd": "X:/workspace", "os": "synthetic-windows", "arch": "synthetic-amd64",
                        "environment": {"LANG": "C", "TZ": "UTC"}, "runtime_identity_sha256": digest(b"synthetic runtime/os libraries")},
            "scope": {"pipeline": "ordinary", "manifest_sha256": digest(b"manifest"), "entries": ["a/A.class", "b/B.class"]}}


def origin(kind="fresh-execution"):
    return {"kind": kind, "run_id": "synthetic-origin-only", "receipt_sha256": digest(b"synthetic origin receipt"), "elapsed_ns": 12345}


def payload():
    return {"schema": "synthetic-metadata-only-v1", "metadata": {"invented_count": 2, "no_target_classes": True}}


def changed(value, path, replacement):
    result = deepcopy(value)
    cursor = result
    for part in path[:-1]:
        cursor = cursor[part]
    cursor[path[-1]] = replacement
    return result


class KeyTests(unittest.TestCase):
    def test_dictionary_order_is_canonical_but_array_order_is_not(self):
        req = request()
        self.assertEqual(request_key(req), request_key(dict(reversed(list(req.items())))))
        reordered = deepcopy(req)
        reordered["classpaths"][0]["entries"].reverse()
        self.assertNotEqual(request_key(req), request_key(reordered))

    def test_invalidation_matrix(self):
        req = request()
        other_sha = digest(b"changed bytes")
        mutations = [
            (("stage",), "class-parse"),
            (("protocol_sha256",), other_sha),
            (("executables", 0, "file", "sha256"), other_sha),
            (("executables", 0, "file", "path"), "Y:/jdk/bin/javac.exe"),
            (("jdks", 0, "inventory_sha256"), other_sha),
            (("jdks", 0, "realpath"), "Y:/jdk"),
            (("jdks", 0, "file_count"), 7),
            (("tool_sources", 0, "sha256"), other_sha),
            (("helper_sources", 0, "sha256"), other_sha),
            (("helper_sources",), []),
            (("argv", 0), "-proc:only"),
            (("argv",), list(reversed(req["argv"]))),
            (("classpaths", 0, "entries", 0, "sha256"), other_sha),
            (("classpaths", 0, "entries"), list(reversed(req["classpaths"][0]["entries"]))),
            (("inputs", 0, "sha256"), other_sha),
            (("oracle", "policy"), "separately-versioned-policy"),
            (("oracle", "verifier_source_sha256"), other_sha),
            (("oracle", "parser_schema"), "different-snapshot-schema"),
            (("oracle", "limits_sha256"), other_sha),
            (("context", "environment", "LANG"), "different"),
            (("context", "cwd"), "Y:/workspace"),
            (("context", "os"), "other-os"),
            (("context", "arch"), "other-arch"),
            (("context", "runtime_identity_sha256"), other_sha),
            (("scope", "pipeline"), "adapted"),
            (("scope", "manifest_sha256"), other_sha),
            (("scope", "entries"), list(reversed(req["scope"]["entries"]))),
        ]
        for path, replacement in mutations:
            with self.subTest(path=path):
                self.assertNotEqual(request_key(req), request_key(changed(req, path, replacement)))
        self.assertEqual(len(mutations), 27)

    def test_incomplete_or_ambiguous_descriptors_rejected(self):
        req = request()
        for name in req:
            broken = deepcopy(req)
            del broken[name]
            with self.subTest(missing=name), self.assertRaises(Rejected):
                request_key(broken)
        for path, value in [(("unexpected",), True), (("jdks",), []),
                            (("jdks", 0, "file_count"), 0), (("jdks", 0, "inventory_sha256"), "mtime-only"),
                            (("executables", 0, "jdk_role"), "unknown"), (("inputs", 0, "bytes"), True),
                            (("context", "environment", "JAVA_TOOL_OPTIONS"), None),
                            (("scope", "entries"), ["duplicate", "duplicate"]),
                            (("stage",), "target-compile")]:
            with self.subTest(path=path), self.assertRaises(Rejected):
                request_key(changed(req, path, value))

    def test_json_fail_closed(self):
        for raw in [b'{"a":null,"a":1}', b'{"a":NaN}', b'{"a":1.0}', b'{"a":1} trailing', b'\xff']:
            with self.subTest(raw=raw), self.assertRaises(Rejected):
                strict_json(raw)
        with self.assertRaises(Rejected):
            canonical({"nan": float("nan")})
        with self.assertRaises(Rejected):
            strict_json(b" " * (1024 * 1024 + 1))


class ProtocolTests(unittest.TestCase):
    def setUp(self):
        self.temp = tempfile.TemporaryDirectory(prefix="synthetic-cache-", dir=HERE)
        self.addCleanup(self.temp.cleanup)
        self.cache = MetadataCache(Path(self.temp.name) / "objects")
        self.req = request()

    def publish(self, kind="fresh-execution"):
        return self.cache.publish(self.req, payload(), origin(kind))

    def test_hit_preserves_fresh_origin_without_fresh_measurement(self):
        pin = self.publish()
        hit = self.cache.lookup(self.req, pin["commit_sha256"])
        self.assertEqual(hit["origin"], origin())
        self.assertFalse(hit["fresh_execution"])
        self.assertIsNone(hit["fresh_compile_elapsed_ns"])
        self.assertIsNone(hit["fresh_verification_elapsed_ns"])
        self.assertEqual(hit["accepted_client_classes_added"], 0)
        self.assertGreaterEqual(hit["lookup_elapsed_ns"], 0)

    def test_saved_origin_never_becomes_fresh(self):
        pin = self.publish("saved-evidence")
        hit = self.cache.lookup(self.req, pin["commit_sha256"])
        self.assertEqual(hit["origin"]["kind"], "saved-evidence")
        self.assertEqual(hit["origin"]["elapsed_ns"], 12345)
        self.assertFalse(hit["fresh_execution"])

    def test_external_trust_pin_required(self):
        pin = self.publish()
        for bad in [None, "", digest(b"untrusted")]:
            with self.subTest(pin=bad), self.assertRaises(Rejected):
                self.cache.lookup(self.req, bad)
        self.assertEqual(pin["key"], request_key(self.req))

    def test_poisoned_payload_and_recomputed_self_digest_rejected(self):
        pin = self.publish()
        file = self.cache.root / pin["key"] / "entry.json"
        entry = strict_json(file.read_bytes())
        entry["payload"]["metadata"]["invented_count"] = 999
        entry["payload_sha256"] = digest(canonical(entry["payload"]))
        file.write_bytes(canonical(entry))
        with self.assertRaisesRegex(Rejected, "untrusted/tampered"):
            self.cache.lookup(self.req, pin["commit_sha256"])

    def test_wrong_request_or_changed_dependency_misses(self):
        pin = self.publish()
        altered = changed(self.req, ("classpaths", 0, "entries", 0, "sha256"), digest(b"same-path-new-jar"))
        with self.assertRaises(Rejected):
            self.cache.lookup(altered, pin["commit_sha256"])

    def test_unexpected_extra_file_rejected(self):
        pin = self.publish()
        (self.cache.root / pin["key"] / "unexpected.class").write_text("synthetic text only", encoding="utf-8")
        with self.assertRaisesRegex(Rejected, "inventory"):
            self.cache.lookup(self.req, pin["commit_sha256"])

    def test_no_overwrite_and_original_pin_still_works(self):
        pin = self.publish()
        with self.assertRaises(Conflict):
            self.publish()
        self.cache.lookup(self.req, pin["commit_sha256"])

    def test_partial_stage_is_not_a_hit(self):
        stage = self.cache.root / ".stage-interrupted"
        stage.mkdir()
        (stage / "entry.json").write_text("partial", encoding="utf-8")
        with self.assertRaises(Rejected):
            self.cache.lookup(self.req, digest(b"partial"))

    def test_stale_lock_fails_closed_and_is_not_deleted(self):
        lock = self.cache.root / (request_key(self.req) + ".lock")
        lock.write_text("synthetic dead writer", encoding="utf-8")
        with self.assertRaises(Busy):
            self.publish()
        self.assertTrue(lock.exists())

    def test_concurrent_writers_publish_exactly_one_complete_object(self):
        barrier = threading.Barrier(8)

        def writer(index):
            barrier.wait(timeout=10)
            try:
                producer = origin()
                producer["run_id"] = "synthetic-writer-" + str(index)
                return {"published": self.cache.publish(self.req, payload(), producer)}
            except (Busy, Conflict) as error:
                return {"rejected": type(error).__name__}

        with ThreadPoolExecutor(max_workers=8) as pool:
            outcomes = list(pool.map(writer, range(8)))
        winners = [r["published"] for r in outcomes if "published" in r]
        self.assertEqual(len(winners), 1)
        self.assertEqual(len([r for r in outcomes if "rejected" in r]), 7)
        hit = self.cache.lookup(self.req, winners[0]["commit_sha256"])
        self.assertEqual(hit["payload"], payload())
        self.assertFalse(any(p.name.startswith(".stage-") or p.name.endswith(".lock") for p in self.cache.root.iterdir()))

    def test_incomplete_entry_rejected_even_with_test_pin(self):
        pin = self.publish()
        file = self.cache.root / pin["key"] / "entry.json"
        entry = strict_json(file.read_bytes())
        entry["state"] = "WRITING"
        raw = canonical(entry)
        file.write_bytes(raw)
        with self.assertRaisesRegex(Rejected, "incomplete"):
            self.cache.lookup(self.req, digest(raw))


if __name__ == "__main__":
    suite = unittest.defaultTestLoader.loadTestsFromModule(__import__(__name__))
    result = unittest.TextTestRunner(verbosity=2).run(suite)
    report = {"schema": "tool-and-parse-cache-synthetic-tests-v1", "prototype_only": True,
              "python": platform.python_version(), "tests_run": result.testsRun,
              "failures": len(result.failures), "errors": len(result.errors),
              "skipped": len(result.skipped), "successful": result.wasSuccessful(),
              "invalidation_mutations": 27, "concurrent_writers": 8,
              "measured_speedup": None, "target_compilation_performed": False,
              "repository_old_tests_run": False, "accepted_client_classes_added": 0}
    (HERE / "synthetic-test-results.json").write_text(json.dumps(report, indent=2) + "\n", encoding="utf-8")
    raise SystemExit(0 if result.wasSuccessful() else 1)
