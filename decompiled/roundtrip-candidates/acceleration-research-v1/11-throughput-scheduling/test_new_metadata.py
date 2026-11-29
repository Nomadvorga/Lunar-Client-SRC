"""NEW synthetic tests only; no repository class/fixture/workflow is executed."""
import copy
import json
import unittest
from pathlib import Path

from analyze_saved_metadata import fact_family, normalize, stats
from scheduler_prototype import components, plan


def unit(name, deps=(), cost=2):
    return {"id": name, "dependencies": list(deps), "remaining_cost_seconds": cost,
            "closure_manifest_complete": True, "dependency_evidence_complete": True,
            "attributes_supported": True, "materially_new": True,
            "expected_classes": [name + ".class", name + "$Inner.class"],
            "planned_classes": [name + ".class", name + "$Inner.class"]}


class SyntheticTests(unittest.TestCase):
    def test_scc_keeps_cycle_atomic(self):
        self.assertEqual(components({"a": {"b"}, "b": {"a"}, "c": {"a"}}), [("a", "b"), ("c",)])

    def test_ready_scc_and_direct_unlock_credit(self):
        result = plan([unit("a", ["b"]), unit("b", ["a"]), unit("c", ["a"])])
        self.assertEqual(result[0]["scc"], ["a", "b"])
        self.assertEqual(result[0]["immediately_unlocked_unit_opportunity"], 1)
        self.assertAlmostEqual(result[0]["score_conditional_opportunity_per_second"], 2.25 / 4)
        self.assertFalse(result[1]["ready"])

    def test_removed_owner_blocks_retained_consumer(self):
        result = plan([unit("retained", ["excluded-owner"])])[0]
        self.assertFalse(result["ready"])
        self.assertIn("retained:dependency_not_ready:excluded-owner", result["blocked_reasons"])

    def test_missing_nested_child_blocks(self):
        value = unit("outer")
        value["planned_classes"].pop()
        self.assertFalse(plan([value])[0]["ready"])

    def test_duplicate_planned_nested_child_blocks(self):
        value = unit("outer")
        value["planned_classes"].append(value["planned_classes"][-1])
        self.assertFalse(plan([value])[0]["ready"])

    def test_unknown_cost_is_not_zero_or_estimated_rate(self):
        value = plan([unit("unknown", cost=None)])[0]
        self.assertEqual(value["lane"], "exploration")
        self.assertIsNone(value["remaining_cost_seconds"])
        self.assertIsNone(value["score_conditional_opportunity_per_second"])
        self.assertIsNone(value["expected_accepted_units_per_second"])

    def test_unknown_or_unsupported_attributes_block(self):
        for support in (False, None):
            value = unit("record")
            value["attributes_supported"] = support
            self.assertFalse(plan([value])[0]["ready"])

    def test_cached_complete_unit_is_not_new_opportunity(self):
        result = plan([unit("done")], accepted_units=["done"])[0]
        self.assertFalse(result["ready"])
        self.assertEqual(result["new_complete_unit_opportunity"], 0)

    def test_duplicate_ids_refused(self):
        with self.assertRaises(ValueError):
            plan([unit("a"), unit("a")])

    def test_one_failure_cluster_pilot_at_a_time(self):
        value = unit("a")
        value["failure_cluster"] = "supported-frame-only"
        self.assertFalse(plan([value], inflight_clusters=["supported-frame-only"])[0]["ready"])

    def test_genuine_supplier_must_be_explicitly_qualified(self):
        self.assertTrue(plan([unit("a", ["genuine-supplier"])], external_suppliers=["genuine-supplier"])[0]["ready"])

    def test_no_credit_for_blocked_downstream_scc(self):
        self.assertEqual(plan([unit("a"), unit("b", ["a", "missing"])])[0]["immediately_unlocked_unit_opportunity"], 0)
        duplicate = unit("b", ["a"])
        duplicate["planned_classes"].append(duplicate["planned_classes"][0])
        self.assertEqual(plan([unit("a"), duplicate])[0]["immediately_unlocked_unit_opportunity"], 0)

    def test_invalid_costs_stay_unknown(self):
        for cost in (0, -1, float("nan"), float("inf"), True):
            self.assertIsNone(plan([unit("a", cost=cost)])[0]["remaining_cost_seconds"])

    def test_timestamp_timezone_offsets_and_nonzero_exit(self):
        row = normalize("synthetic", "new-synthetic", "/0", {"startUtc": "2026-11-30T00:00:00+03:00", "endUtc": "2026-11-29T21:00:02Z", "exit": 1})
        self.assertEqual(row["elapsed_seconds"], 2)
        self.assertEqual(stats([row])["numeric_exit_distribution"], {"1": 1})

    def test_absent_start_is_unknown(self):
        row = normalize("synthetic", "new-synthetic", "/0", {"endedAt": "2026-11-29T21:00:02Z", "exit": 0})
        self.assertIsNone(row["elapsed_seconds"])

    def test_fact_family_does_not_group_by_instruction_index(self):
        self.assertEqual(fact_family('method/["foo","()V"]/Code/instruction/00000'), "Code/instruction")

    def test_plan_does_not_modify_supplied_metadata(self):
        data = [unit("a"), unit("b", ["a"])]
        before = copy.deepcopy(data)
        plan(data)
        self.assertEqual(data, before)


if __name__ == "__main__":
    suite = unittest.defaultTestLoader.loadTestsFromTestCase(SyntheticTests)
    result = unittest.TextTestRunner(verbosity=2).run(suite)
    receipt = {"schema": "agent11-new-synthetic-test-receipt-v1", "tests_run": result.testsRun,
               "failures": len(result.failures), "errors": len(result.errors), "passed": result.wasSuccessful(),
               "client_classes_added": 0, "historical_fixtures_rerun": 0,
               "benchmark_or_speedup_measurement": False}
    (Path(__file__).resolve().parent / "synthetic-test-results.json").write_text(json.dumps(receipt, indent=2) + "\n", encoding="utf-8")
    raise SystemExit(0 if result.wasSuccessful() else 1)
