"""NEW metadata-only selection prototype. Does not execute or accept any work.

Inputs below are metadata contracts supplied by a future coordinator. A True
flag is not independently verified by this prototype. Quality gates downstream
remain mandatory. Cost/opportunity scores are NOT acceptance probabilities.
"""
import math


def components(graph):
    """Deterministic Tarjan SCCs. Edges point from consumer to dependency."""
    index, stack, onstack, indices, low, result = 0, [], set(), {}, {}, []

    def visit(node):
        nonlocal index
        indices[node] = low[node] = index
        index += 1
        stack.append(node)
        onstack.add(node)
        for dep in sorted(graph[node]):
            if dep not in indices:
                visit(dep)
                low[node] = min(low[node], low[dep])
            elif dep in onstack:
                low[node] = min(low[node], indices[dep])
        if low[node] == indices[node]:
            group = []
            while True:
                other = stack.pop()
                onstack.remove(other)
                group.append(other)
                if other == node:
                    break
            result.append(tuple(sorted(group)))

    for node in sorted(graph):
        if node not in indices:
            visit(node)
    return sorted(result)


def plan(units, accepted_units=(), external_suppliers=(), inflight_clusters=()):
    """Return decisions only. Unknown fields block or enter the exploration lane.

    Units are source owners with independently witnessed complete nested closure.
    external_suppliers must already be policy-qualified genuine suppliers, never
    an excluded target original, stub, or implicitly supplied dependency.
    """
    records = {u["id"]: u for u in units}
    if len(records) != len(units):
        raise ValueError("duplicate unit ID")
    accepted, external = set(accepted_units), set(external_suppliers)
    graph = {name: {d for d in u.get("dependencies", []) if d in records}
             for name, u in records.items()}
    sccs = components(graph)
    decisions = []
    for comp in sccs:
        selected = [records[name] for name in comp]
        reasons = []
        if set(comp) <= accepted:
            reasons.append("already_accepted_complete_scc")
        for unit in selected:
            for flag in ("closure_manifest_complete", "dependency_evidence_complete", "attributes_supported", "materially_new"):
                if unit.get(flag) is not True:
                    reasons.append(unit["id"] + ":" + flag + "_not_proven_true")
            expected, planned = unit.get("expected_classes"), unit.get("planned_classes")
            if not expected or not isinstance(expected, list) or not isinstance(planned, list) or len(set(expected)) != len(expected) or len(set(planned)) != len(planned) or set(expected) != set(planned):
                reasons.append(unit["id"] + ":incomplete_or_duplicate_nested_closure")
            for dep in unit.get("dependencies", []):
                if dep not in comp and dep not in accepted and dep not in external:
                    reasons.append(unit["id"] + ":dependency_not_ready:" + dep)
        clusters = sorted({u.get("failure_cluster") for u in selected if u.get("failure_cluster")})
        if set(clusters) & set(inflight_clusters):
            reasons.append("correlated_failure_cluster_already_inflight")
        # Direct, immediately unblocked units only. Every dependency of their SCC
        # must be satisfied after accepting this component. No transitive credit.
        unlock = set()
        after = accepted | set(comp)
        for other in sccs:
            if other == comp or set(other) <= accepted:
                continue
            deps = {d for name in other for d in records[name].get("dependencies", []) if d not in other}
            if deps & set(comp) and deps <= after | external:
                # Do not inflate benefit with already-known invalid dependents.
                eligible = all(all(records[name].get(flag) is True for flag in
                               ("closure_manifest_complete", "dependency_evidence_complete", "attributes_supported", "materially_new"))
                               and set(records[name].get("expected_classes", [])) == set(records[name].get("planned_classes", []))
                               and len(set(records[name].get("expected_classes", []))) == len(records[name].get("expected_classes", []))
                               and len(set(records[name].get("planned_classes", []))) == len(records[name].get("planned_classes", []))
                               and bool(records[name].get("expected_classes")) for name in other)
                if eligible:
                    unlock.update(set(other) - accepted)
        costs = [u.get("remaining_cost_seconds") for u in selected]
        cost_known = all(type(c) in (int, float) and math.isfinite(c) and c > 0 for c in costs)
        cost = sum(costs) if cost_known else None
        gain = len(set(comp) - accepted)
        score = (gain + .25 * len(unlock)) / cost if cost is not None and not reasons else None
        decisions.append({"scc": list(comp), "ready": not reasons, "blocked_reasons": sorted(set(reasons)),
                          "new_complete_unit_opportunity": gain, "immediately_unlocked_unit_opportunity": len(unlock),
                          "remaining_cost_seconds": cost, "cost_status": "supplied_estimate" if cost_known else "unknown",
                          "score_conditional_opportunity_per_second": score, "success_probability": None,
                          "expected_accepted_units_per_second": None,
                          "lane": "blocked" if reasons else "costed" if cost_known else "exploration",
                          "failure_clusters": clusters})
    return sorted(decisions, key=lambda d: (not d["ready"], d["score_conditional_opportunity_per_second"] is None,
                                           -(d["score_conditional_opportunity_per_second"] or 0), d["scc"]))
