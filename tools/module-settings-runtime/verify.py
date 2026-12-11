#!/usr/bin/env python3
"""Validate actual matrix receipts. Never launches/builds the game or invents runtime evidence."""
import argparse
import json
from collections import Counter
from decimal import Decimal
from pathlib import Path

TARGET_KINDS = {"COLOR", "NUMBER", "SLIDER", "TOGGLE", "CHOICE"}
NATIVE_IDS = {"inventory-mod", "slot-locking", "slot-binding", "inventory-hud", "inventory-search", "pack-organizer"}


def require(condition, message):
    if not condition:
        raise ValueError(message)


def load(path):
    require(path.is_file(), f"Missing receipt: {path}")
    return json.loads(path.read_text(encoding="utf-8"), parse_float=Decimal)


def hexhash(value):
    return isinstance(value, str) and len(value) == 64 and all(c in "0123456789abcdef" for c in value)


def same_value(left, right):
    if isinstance(left, bool) or isinstance(right, bool):
        return type(left) is type(right) and left == right
    if isinstance(left, (int, Decimal)) and isinstance(right, (int, Decimal)):
        return left == right
    return type(left) is type(right) and left == right


def coverage_key(route, option_id):
    return "/".join(route) + "|" + option_id if "child:selectedItems" in route else option_id


def verify_transaction(transaction, label):
    require(transaction.get("changedOwnerPaths"), f"{label}: owner mutation has no changed paths")
    require(transaction.get("owner"), f"{label}: missing live owner identity")
    for key in ("diskSha256", "ownerPayloadSha256"):
        require(hexhash(transaction.get(key)), f"{label}: missing {key}")
    for key in ("savedEnvelopeVerified", "loadedDiskPayload", "freshPageReadVerified"):
        require(transaction.get(key) is True, f"{label}: missing {key}")
    require("actual" in transaction and "reloaded" in transaction and "contrastingRead" in transaction,
            f"{label}: missing observed values")
    require("expected" in transaction and same_value(transaction["actual"], transaction["expected"]),
            f"{label}: observed result differs from requested value")
    require(same_value(transaction["actual"], transaction["reloaded"]), f"{label}: reload read differs")
    require(not same_value(transaction["actual"], transaction["contrastingRead"]), f"{label}: reload lacked a contrasting read")
    require("failure" not in transaction, f"{label}: transaction recorded failure")


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("result", type=Path, help="Standalone result.json or contributed aggregate result.json")
    parser.add_argument("--expected-union", type=int, default=99)
    parser.add_argument("--require-native", action="store_true", help="Require at least one native control pass per module that has applicable controls")
    parser.add_argument("--require-all-targets", action="store_true", help="Reject any unavailable/unsupported COLOR, NUMBER, SLIDER, TOGGLE or CHOICE")
    parser.add_argument("--allow-partial", action="store_true", help="Inspect a selected single-module report without claiming union completion")
    parser.add_argument("--require-artifact", help="Require the supplied SHA-256 in every per-module runner receipt")
    args = parser.parse_args()
    result_path = args.result.resolve()
    root = load(result_path)
    require(root.get("schemaVersion") == 1, "Unknown receipt schema")
    require(root.get("finished") is True and root.get("passed") is True, "Run did not finish successfully")
    require(root.get("pixelProof") is False, "Settings receipt must not claim pixel proof")
    ids = root.get("registeredIds", [])
    require(ids and len(set(ids)) == len(ids), "Empty or duplicate registered ids")
    require(root.get("registeredUnionCount") == len(ids), "Registered union count differs")
    if not args.allow_partial:
        require(len(ids) == args.expected_union, f"Registered union is {len(ids)}, expected {args.expected_union}")
        require(NATIVE_IDS <= set(ids), "Registered union omits native Inventory/Pack modules")
    reports = []
    if root.get("runner") == "ModuleSettingsRuntimeEvidence.Batch":
        observed_ids = []
        for entry in root.get("modules", []):
            observed_ids.append(entry["id"])
            require(entry.get("passed") is True, f"Aggregate failed module {entry['id']}")
            path = (result_path.parent / entry["file"]).resolve()
            require(result_path.parent in path.parents, "Unsafe aggregate child path")
            report = load(path)
            require(report.get("selectedIds") == [entry["id"]], f"Wrong child identity: {path}")
            reports.append((path, report))
        require(observed_ids == ids, "Aggregate does not account for every registered module in order")
    else:
        reports.append((result_path, root))

    totals, native_totals, kinds = Counter(), Counter(), Counter()
    seen = []
    unavailable = []
    for path, report in reports:
        require(report.get("finished") is True and report.get("passed") is True and report.get("restored") is True,
                f"Incomplete/failed/unrestored child report {path}")
        require(report.get("runner") == "ModuleSettingsRuntimeEvidence", f"Unknown runner at {path}")
        require(report.get("pixelProof") is False and not report.get("failures"), f"Bad child claims at {path}")
        require(report.get("registeredIds") == ids, f"Registered catalog changed between reports: {path}")
        require(report.get("registeredUnionCount") == len(ids), f"Wrong registered count: {path}")
        selected_ids = report.get("selectedIds", [])
        require(len(selected_ids) == len(set(selected_ids)) and set(selected_ids) <= set(ids), f"Invalid selected roots: {path}")
        require(report.get("completedCount") == report.get("selectedCount") == len(report.get("modules", [])),
                f"Child completion counts differ: {path}")
        require([module["id"] for module in report["modules"]] == selected_ids, f"Selected roots differ from completed receipts: {path}")
        if args.require_artifact:
            require(report.get("artifactSha256") == args.require_artifact.lower(), f"Wrong loaded artifact at {path}")
        for module in report.get("modules", []):
            module_id = module["id"]
            seen.append(module_id)
            require(module.get("finished") is True and module.get("passed") is True and module.get("restored") is True,
                    f"{module_id}: failed or incomplete")
            require(not module.get("failures") and module.get("pixelProof") is False, f"{module_id}: failed/non-settings claim")
            options = module.get("options", [])
            require(module.get("plannedOptions") == module.get("accountedOptions") == len(options),
                    f"{module_id}: option coverage count differs")
            require(module.get("pages"), f"{module_id}: no actual page traversal")
            pages = module["pages"]
            require(any(page.get("id") == module_id and page.get("route") == [] for page in pages), f"{module_id}: missing root page")
            page_routes = {tuple(page["route"]) for page in pages}
            require(len(page_routes) == len(pages), f"{module_id}: duplicate page routes")
            declared = set()
            for page in pages:
                page_ids = page.get("declaredOptionIds", [])
                require(len(page_ids) == page.get("declaredOptions") == len(set(page_ids)), f"{module_id}: page declaration count differs")
                require(set(page.get("representedOptionIds", [])) <= set(page_ids), f"{module_id}: native node lacks declared option")
                declared.update(coverage_key(page["route"], option_id) for option_id in page_ids)
            for action in module.get("actions", []):
                if action.get("status") == "traversed-real-childPage":
                    require(any(page["id"] == action.get("childPage") for page in pages), f"{module_id}: a child page was omitted")
                else:
                    require(action.get("status") == "inventoried-not-invoked" and action.get("childPage") is None,
                            f"{module_id}: unknown action disposition")
            require(module.get("restoration"), f"{module_id}: no finally restoration receipts")
            require(any(entry.get("kind") == "installed-owner" for entry in module["restoration"]), f"{module_id}: missing owner restoration")
            require(any(entry.get("kind") == "exact-config-bytes" for entry in module["restoration"]), f"{module_id}: missing file restoration")
            require(any(entry.get("kind") == "persistence-bookkeeping" for entry in module["restoration"]), f"{module_id}: missing scheduler restoration")
            for restoration in module["restoration"]:
                require(restoration.get("passed") is True, f"{module_id}: failed restoration {restoration}")
                if restoration.get("originalExists") is True:
                    require(hexhash(restoration.get("originalSha256")), f"{module_id}: original file hash missing")
            applicable = native_passed = 0
            local, local_native = Counter(), Counter()
            option_keys = []
            for option in options:
                label = f"{module_id}:{'/'.join(option['route'])}:{option['id']}"
                status = option.get("status")
                require(tuple(option["route"]) in page_routes, f"{label}: option route was not traversed")
                key = coverage_key(option["route"], option["id"])
                require(option.get("coverageKey") == key, f"{label}: wrong deduplication identity")
                option_keys.append(key)
                require(status in {"passed", "unavailable", "unsupported"}, f"{label}: failed or invalid status")
                totals[status] += 1
                local[status] += 1
                kinds[option["kind"]] += 1
                if status == "passed":
                    attempts = option.get("direct", [])
                    require(len(attempts) >= 2, f"{label}: fewer than two contrasting update probes")
                    require(len({attempt["requested"] for attempt in attempts}) == len(attempts), f"{label}: duplicate direct probes")
                    if option["kind"] == "CHOICE":
                        require([attempt["requested"] for attempt in attempts] == option.get("choices"), f"{label}: a declared choice was skipped")
                    for attempt in attempts:
                        require(attempt.get("passed") is True, f"{label}: failed direct attempt")
                        verify_transaction(attempt, label)
                    if option["kind"] in TARGET_KINDS:
                        applicable += 1
                else:
                    require(option.get("reason"), f"{label}: skip has no reason")
                    require(not option.get("direct"), f"{label}: skipped direct probes must not appear as passes")
                    unavailable.append((label, status, option["reason"]))
                    if args.require_all_targets:
                        require(option["kind"] not in TARGET_KINDS, f"{label}: targeted setting is {status}")
                native = option.get("native")
                require(native, f"{label}: native control has no disposition")
                if native:
                    native_status = native.get("status")
                    native_totals[native_status] += 1
                    local_native[native_status] += 1
                    require(native_status in {"passed", "unavailable", "unsupported"}, f"{label}: failed native input")
                    if native_status == "passed":
                        require(native.get("synthetic") is True and native.get("input"), f"{label}: native provenance missing")
                        verify_transaction(native, label + ":native")
                        native_passed += 1
                    else:
                        require(native.get("reason"), f"{label}: native skip has no reason")
                        unavailable.append((label + ":native", native_status, native["reason"]))
            require(dict(local) == module.get("counts"), f"{module_id}: direct status totals disagree")
            require(len(option_keys) == len(set(option_keys)) and set(option_keys) == declared,
                    f"{module_id}: declared root/child options differ from accounted controls")
            for status in ("passed", "unavailable", "unsupported", "failed"):
                require(module.get("native" + status.title()) == local_native[status], f"{module_id}: native totals disagree for {status}")
            all_targeted_passed = all(option["status"] == "passed" for option in options if option["kind"] in TARGET_KINDS)
            require(module.get("allTargetedOptionsPassed") is all_targeted_passed, f"{module_id}: targeted coverage claim disagrees")
            if args.require_native and applicable:
                require(native_passed > 0, f"{module_id}: no native control pass")

    require(len(seen) == len(set(seen)), "Duplicate module receipts")
    if not args.allow_partial:
        require(set(seen) == set(ids), "Not every registered root has a completed report")
    print(f"Verified {len(seen)} runtime receipt structures; registered union={len(ids)}; pixel proof=False")
    print("Direct statuses: " + json.dumps(totals, sort_keys=True))
    print("Native statuses: " + json.dumps(native_totals, sort_keys=True))
    print("Kinds: " + json.dumps(kinds, sort_keys=True))
    for label, status, reason in unavailable:
        print(f"{status}: {label}: {reason}")
    print("Unavailable/unsupported rows are accounted for separately and are not option passes.")


if __name__ == "__main__":
    try:
        main()
    except (ValueError, KeyError, TypeError, OSError, json.JSONDecodeError) as error:
        raise SystemExit(f"Receipt verification failed: {error}")
