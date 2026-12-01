"""Seal existing task-05 measurements; do not rerun a compiler or verifier."""
import collections
import json
import sys
import zipfile
from pathlib import Path

import recover as r

BUILD = r.ROOT / 'fabric-mod/build/agent45-wave2/05-armor-recovery'


def read(path):
    return json.loads(path.read_text(encoding='utf-8-sig'))


def relative(path):
    return Path(path).resolve().relative_to(r.ROOT).as_posix()


def check_record(record):
    actual = r.rec(record['path'])
    assert actual['sha256'] == record['sha256'], ('hash drift', record['path'])
    if 'bytes' in record:
        assert actual['bytes'] == record['bytes'], ('size drift', record['path'])
    return actual


def main():
    assert not (r.OWN / 'REPORT.md').exists(), 'Inspect an existing report before any new finalization'
    assert not (r.OWN / 'result.json').exists(), 'Do not overwrite a completed result'
    selection = read(r.EV / 'selection.json')
    expected = {v['entry'] for v in selection['closure']}
    assert len(expected) == 3 and not selection['overlaps']
    assert selection['admissionIdentityCount'] == 663

    commands = []
    endpoints = {}
    for line in (r.EV / 'input-observations.jsonl').read_text().splitlines():
        record = json.loads(line)
        endpoints[(record['path'], record['sha256'])] = record
    for path in sorted((r.EV / 'commands').glob('*.json')):
        command = read(path)
        assert command['targetExecution'] is False
        for record in [*command['inputs'], command['driver'], command['stdout'], command['stderr']]:
            endpoints[(record['path'], record['sha256'])] = record
        commands.append(dict(label=path.stem, receipt=r.rec(path), **command))
    assert len(commands) == 16
    by_label = {v['label']: v for v in commands}
    assert by_label['06-build-compiler-namespace']['exitCode'] == 2
    assert by_label['trial-01-compile']['exitCode'] == 1
    assert by_label['trial-02-compile']['exitCode'] == 0
    checked = [check_record(v) for _, v in sorted(endpoints.items())]
    r.save(r.EV / 'protected-endpoint-check.json', dict(
        generatedUtc=r.now(), observationRows=len((r.EV / 'input-observations.jsonl').read_text().splitlines()),
        uniquePinnedPathHashPairs=len(checked), checked=checked, drift=[],
        qualification='Endpoint equality against durable observations; some orientation reads and the original navigation-source preview preceded the first pin. This does not attest to the entire dirty workspace. Only previously observed compiler/toolchain files outside the repository were opened; inherited supplier donor paths were not opened.'))
    r.save(r.EV / 'command-index.json', dict(
        schema='task05-command-index-v1', measuredNativeInvocations=len(commands), commands=commands,
        qualification='Complete index of saved native measurement receipts, not a reconstruction of every shell inspection or failed orchestration preflight. No native measurement was replayed during finalization.'))

    raw = read(r.EV / 'trial-02-emitted.json')['classes']
    restored = read(r.EV / 'restored-emissions.json')
    for inventory in [raw, restored]:
        assert {v['entry'] for v in inventory} == expected
        for v in inventory:
            check_record(v)
    for v in selection['closure']:
        check_record(v['snapshot'])
    original_dependency = read(r.EV / 'dependency-original.json')
    external = read(r.EV / 'dependency-external.json')
    bridge = read(r.EV / 'bridge-dependency-view-03.json')
    baseline_entries = {v['entry']: v for v in original_dependency['entries']}
    with r.checked_jar(r.OWN / 'dependencies/original-without-child-03.jar') as jar:
        assert set(jar.namelist()) == set(baseline_entries)
        assert not expected.intersection(jar.namelist())
        changed_entries = []
        final_entries = []
        for name in jar.namelist():
            data = jar.read(name)
            digest = r.sha(data)
            final_entries.append(dict(entry=name, sha256=digest, bytes=len(data)))
            if digest != baseline_entries[name]['sha256']:
                changed_entries.append(name)
        assert changed_entries == [bridge['bridge']['owner'] + '.class']
    with r.checked_jar(r.OWN / 'dependencies/external-view.jar') as jar:
        assert not expected.intersection(jar.namelist())
        assert set(jar.namelist()) == {v['entry'] for v in external['entries']}
        for v in external['entries']:
            assert r.sha(jar.read(v['entry'])) == v['sha256']
    r.save(r.EV / 'dependency-final-audit.json', dict(
        input=original_dependency['output'], output=r.rec(r.OWN / 'dependencies/original-without-child-03.jar'),
        entries=final_entries, changedEntriesFromInitialDependencyView=changed_entries,
        external=check_record(external['output']), externalEntryCount=len(external['entries']),
        completeSelectedClosureAbsentFromBothClasspathJars=True, readbackVerified=True,
        bridgeWitness=bridge['bridge'], candidateFlagsEdited=False))

    stricts = {}
    mismatch_summary = {}
    for stage in ['raw', 'restored']:
        strict_path = r.EV / ('trial-02-' + stage + '-strict.json')
        facts_path = r.EV / ('trial-02-' + stage + '-facts.json')
        strict = read(strict_path)
        assert {k: strict[k] for k in ['selected', 'matched', 'mismatched', 'unresolved', 'original_missing']} == dict(
            selected=3, matched=0, mismatched=3, unresolved=0, original_missing=0)
        assert not strict['selected_scope_matches'] and not strict['target_classes_loaded_or_executed']
        stricts[stage] = dict(exit=by_label['trial-02-' + stage + '-strict']['exitCode'],
                             **{k: strict[k] for k in ['policy', 'selected', 'matched', 'mismatched', 'unresolved', 'original_missing', 'selected_scope_matches']},
                             report=r.rec(strict_path), completeFacts=r.rec(facts_path))
        facts = read(facts_path)
        assert {v['entry'] for v in facts['results']} == expected
        assert not facts['targetClassesLoaded'] and not facts['factExporterRenamesAnything']
        rows = []
        for result in facts['results']:
            groups = collections.Counter()
            for difference in result['allDifferences']:
                fact = difference['fact']
                if fact.startswith('method/'):
                    method, _ = json.JSONDecoder().raw_decode(fact[7:])
                    key = 'method/' + json.dumps(method, separators=(',', ':'))
                else:
                    key = fact
                groups[key] += 1
            assert sum(groups.values()) == result['allDifferenceCount']
            rows.append(dict(entry=result['entry'], baselineSha256=result['baselineSha256'],
                             candidateSha256=result['candidateSha256'], allDifferenceCount=result['allDifferenceCount'],
                             groups=dict(groups)))
        mismatch_summary[stage] = dict(totalDifferingFacts=sum(v['allDifferenceCount'] for v in rows), classes=rows)
    assert mismatch_summary['restored']['totalDifferingFacts'] == 211
    r.save(r.EV / 'strict-summary.json', dict(
        schema='task05-strict-summary-v1', strict=stricts, differences=mismatch_summary,
        qualification='Fact differences are structural comparison facts, not counts of independent behavioral defects. Generated member names were not normalized.'))

    archive_path = r.ART / 'build-snapshot.zip'
    assert not archive_path.exists()
    build_files = [dict(entry=p.relative_to(BUILD).as_posix(), **r.rec(p)) for p in sorted(BUILD.rglob('*')) if p.is_file()]
    with zipfile.ZipFile(archive_path, 'x', compression=zipfile.ZIP_DEFLATED) as archive:
        for record in build_files:
            archive.write(record['path'], record['entry'])
    with zipfile.ZipFile(archive_path) as archive:
        assert set(archive.namelist()) == {v['entry'] for v in build_files}
        for record in build_files:
            assert r.sha(archive.read(record['entry'])) == record['sha256']
    r.save(r.EV / 'build-snapshot-inventory.json', dict(
        sourceRoot=str(BUILD), archive=r.rec(archive_path), files=build_files, readbackVerified=True))

    oracle = read(r.EV / 'oracle-version.json')
    compiler_input = read(r.EV / 'trial-02-inputs.json')
    compiler_version = (r.EV / 'commands/02-javac-version.stdout.txt').read_text().strip()
    caveats = [
        'No new strict recovery proof or admission: all three selected identities mismatch both before and after inverse type restoration.',
        'The current unmodified oracle source differs from the historical HUD pin; its actual source and compiled-tool hashes are recorded.',
        'The raw compiler output uses nine reversible dependency type aliases; inverse mapping restores types only, not captured-field/accessor/lambda names, flags, instructions or frames.',
        'One preexisting public synthetic superclass method is exposed to compiler lookup by clearing its ACC_SYNTHETIC bit in a dependency view only. It is not a fabricated bridge and candidate flags were not patched.',
        'The first namespace build failed at atomic directory publication. A distinct output under the owned build root succeeded; the underlying filesystem cause was not established and no tool safeguard was weakened.',
        'The initial dependency view transformed all 17,432 class entries, with resources omitted; only the bridge follow-up was scoped to ten classes. These are compiler views, not a recovered or runtime dependency closure.',
        'External declarations reuse a sealed repository-local dependency artifact with inherited supplier provenance. Historical donor files were not reopened or independently revalidated.',
        'The admission check independently reconstructed the 663-identity admissions-016 baseline. It is a fixed baseline, not a claim about later concurrent coordinator work.',
        'Endpoint input checks cannot prove a before-first-read pin or attest to unrelated dirty-workspace files. Shell-only inspections and early preflight assertion failures have no native command receipts.',
        'Original JAR resource names contain a case-fold collision; class entries are exact-unique and case-fold-unique. Compiler views contain classes only.',
        'No claim of original source-text identity, behavioral/runtime activation, render/pixel/native parity, complete ARMORSTATUS recovery, or whole-client readiness.'
    ]
    next_action = ('Keep this complete closure unadmitted. If continuing, inspect the anonymous renderer source scopes and branch evaluation against original Code/StackMapTable, and review the compiler-generated captured-field, accessor and lambda identities. Retain this unchanged strict oracle and require all three identities to pass; do not turn type restoration or member renaming into an equivalence claim.')
    result = dict(
        schema='agent45-wave2-task05-result-v1', task='05-armor-recovery', module='ARMORSTATUS',
        status='COMPILED_STRICT_MISMATCH', generatedUtc=r.now(),
        new_proof_obtained=False, new_recovery_proof_obtained=False, new_compilation_evidence_obtained=True,
        owner=r.OWNER, complete_source_units=1, original_owned_nested_classes=2,
        selected_closure=selection['closure'], baseline_independently_reconstructed=dict(union=663, selected_overlap=[]),
        proposed_new_ordinary_identities=0, proposed_new_adapted_identities=0, shared_admissions_changed=False,
        original_jar_sha256=selection['originalJar']['sha256'],
        compiler=dict(version=compiler_version, release=17,
                      argv=by_label['trial-02-compile']['argv'], successful_inputs=compiler_input,
                      explicit_source_count=1, empty_sourcepath=True, selected_original_implementation_excluded_from_dependencies=True,
                      dependency_only_type_aliases=9, dependency_visibility_edits=1,
                      attempts=[dict(trial='trial-01', exit=1, emitted_classes=0, errors=2),
                                dict(trial='trial-02', exit=0, emitted_classes=3, stderr_bytes=0)]),
        emitted=dict(raw=raw, inverse_type_restored=restored),
        strict=dict(oracle_source=oracle['current'], historical_oracle_sha256=oracle['historicalHudReportSha256'],
                    oracle_source_modified=False, **stricts, differences=mismatch_summary),
        measurements=dict(saved_native_invocations=len(commands), target_compiler_runs=2, strict_comparisons=2,
                          full_fact_exports=2, protected_input_path_hash_pairs_checked=len(checked),
                          protected_input_drifts=0, archived_build_files=len(build_files), archive_readback_verified=True),
        evidence=dict(report='REPORT.md', selection='evidence/selection.json', commands='evidence/command-index.json',
                      strict_summary='evidence/strict-summary.json', inputs='evidence/trial-02-inputs.json',
                      original_javap='evidence/commands/04-original-complete-child-javap.stdout.txt',
                      original_dependency_javap='evidence/commands/05-original-dependencies-javap.stdout.txt',
                      emitted_javap='evidence/commands/09-compiled-complete-child-javap.stdout.txt',
                      source_repairs=['evidence/source-repair-01.json', 'evidence/source-repair-02.json', 'evidence/source-repair-03.json'],
                      dependency_audit='evidence/dependency-final-audit.json',
                      endpoint_check='evidence/protected-endpoint-check.json', build_archive=r.rec(archive_path),
                      build_archive_inventory='evidence/build-snapshot-inventory.json'),
        changed_files_manifest='inventory.json',
        owned_write_roots=[relative(r.OWN), relative(BUILD)],
        caveats=caveats, next_action=next_action, network_used=False, nested_agents_spawned=False,
        target_or_client_classes_executed=False, shared_sources_or_tools_edited=False,
        finalization=dict(script=r.rec(Path(__file__)), python_version=sys.version,
                          mode='Static readback, hashing, archiving and report generation only; no compiler/oracle reruns.'))

    class_rows = '\n'.join('| `' + v['entry'].rsplit('/', 1)[-1] + '` | `' + v['sha256'] + '` | ' +
                           str(mismatch_summary['raw']['classes'][i]['allDifferenceCount']) + ' | ' +
                           str(mismatch_summary['restored']['classes'][i]['allDifferenceCount']) + ' |'
                           for i, v in enumerate(selection['closure']))
    command_rows = '\n'.join('| `' + c['label'] + '` | ' + str(c['exitCode']) + ' | ' + str(c['stdout']['bytes']) + ' | ' +
                             str(c['stderr']['bytes']) + ' |' for c in commands)
    report = f'''# Task 05 — ARMORSTATUS support/render child recovery

Status: **COMPILED_STRICT_MISMATCH**. One source unit compiled in isolation into its complete three-class original owner/nested closure. The unchanged current strict oracle reports **0 MATCH, 3 MISMATCH, 0 UNRESOLVED, 0 original missing**, both on raw output and after reversible dependency type restoration. **No new recovery proof was obtained; zero ordinary or adapted identities are proposed for admission.** New evidence consists of a successful bounded compilation, bytecode-supported compiler repairs and complete saved mismatch facts.

## Scope and selection

Original owner (JVM internal name):

```text
{r.OWNER}
```

The selected unit is the individual Armor Status element child, including anonymous `$1` renderer and `$2` helper. It is not the aggregate module. The exact original-JAR owner-prefix scan found these three entries and no other nested entries. Selection reconstructed the **663-identity admissions-016 baseline** from baseline/contribution manifests and found **zero overlaps**. Other inventory modules remain task 17's responsibility. Original JAR SHA-256: `{selection['originalJar']['sha256']}`. Source navigation fork, original class snapshots, selection hashes and admission inputs are in `evidence/selection.json`.

| Original class | Original SHA-256 | Raw differing facts | Restored differing facts |
| --- | --- | ---: | ---: |
{class_rows}

The counts are structural fact differences, not independent behavior defects. Full identities, raw/restored hashes, sizes and paths are in `result.json`, `evidence/trial-02-emitted.json` and `evidence/restored-emissions.json`.

## Source and dependency preparation

Previous HUD candidates and the Armor section of `fabric-mod/docs/deobfuscation/HUD-MODULE-OFFSETS.md` were inspected before choosing the closure. The unchanged navigation source was forked from `decompiled/render-complete/raw/` into `source-inputs/`. `sources-01/` is an abandoned initial alias repair; its naive package/name substitution was corrected in `sources-02/` before the first target compiler measurement. Repair diffs for all stages are retained.

The compiler view uses nine reversible, typed dependency aliases in `namespace.json`, including the helper/child simple-name collision and helper's same-name nested enum. Owner class paths remain the three selected original paths. Original descriptor types are restored only in the separately retained inverse view. No descriptor equivalence is claimed for raw alias output.

Trial 01 failed with two compiler errors and emitted zero classes: an inherited implementation hidden by its synthetic flag during compiler lookup, and ambiguous CFR varargs overload syntax. Original `javap -p -c -s -v` supports both bounded repairs:

- `evidence/commands/04-original-complete-child-javap.stdout.txt`, lines 932–953: settings method PCs 6–17 construct a one-element setting array before invoking the array descriptor. `sources-03/` makes that exact array explicit; `evidence/source-repair-03.json` records the sole follow-up source expression change.
- `evidence/commands/05-original-dependencies-javap.stdout.txt`, lines 5346–5356: the genuine superclass already contains public synthetic `RRHOIIORCCIIIOHRICCCOIRCCORIII` with descriptor `()Lcom/moonsworth/lunar/client/ORHHHIOORROROCCHCIRHHCIHHHIHRC/HRIIORRRCCIIHRRIOHOHHIHROCIOHI;`. A ten-class scoped view clears only the dependency method's `ACC_SYNTHETIC` lookup flag. `namespace-bridge-03.json` and `evidence/bridge-dependency-view-03.json` bind its identity/hash. No body or candidate flags were fabricated or patched.

The successful compiler classpath is ordered `dependencies/original-without-child-03.jar`, then `dependencies/external-view.jar`. The former has **{len(final_entries):,}** class entries and excludes the entire selected original closure; the latter has **{len(external['entries']):,}** entries and also excludes it. The external JAR is the existing sealed repository-local HUD dependency view, hash-checked against its audit, with supplier provenance inherited. No historical donor path outside the repository was opened. Complete per-entry final dependency hashes are in `evidence/dependency-final-audit.json`; initial and external manifests remain in `evidence/dependency-original.json` and `evidence/dependency-external.json`.

The first full namespace view failed with exit 2 at atomic directory publication under `artifacts/namespace`. The unchanged tool succeeded with a new measurement label/output under the owned build root. The filesystem cause remains undetermined; no safeguard or shared source was changed. That successful initial view traversed all 17,432 original classes, not just a small dependency closure; only the bridge follow-up was scoped to ten. Resources were omitted. The one case-fold collision in original resource paths does not affect exact/case-fold uniqueness of class entries.

## Compiler and strict measurements

Compiler: **{compiler_version}**, JDK `21.0.11+10` at the recorded installation, target `--release 17`. Flags include `-J-Xmx512m -proc:none -implicit:none -g:none -encoding UTF-8 -XDdeduplicateLambdas=false`, an explicitly empty `-sourcepath`, explicit classpath and output, and exactly one explicit source. Exact argv, executable hashes, toolchain/platform hashes, source hash, ordered inputs, stdout/stderr and immutable driver revision are in the command receipts and `evidence/trial-02-inputs.json`. Trial 02 exit was **0**, stderr **0 bytes**, emitted closure **3/3**.

Current unchanged `RecoveredClassVerifier.java` SHA-256 is `{oracle['current']['sha256']}`; the historical HUD source pin was `{oracle['historicalHudReportSha256']}`. `evidence/oracle-version.json` records this discrepancy. The current tool was compiled locally and used under policy `resolved-class-structure-v1`; historical policy identity is not assumed from its name.

| View | Selected | Match | Mismatch | Unresolved | Original missing | Total differing facts |
| --- | ---: | ---: | ---: | ---: | ---: | ---: |
| Raw compiler output | 3 | 0 | 3 | 0 | 0 | {mismatch_summary['raw']['totalDifferingFacts']} |
| Inverse dependency type restoration | 3 | 0 | 3 | 0 | 0 | {mismatch_summary['restored']['totalDifferingFacts']} |

The inverse tool restores type references and canonical serialization only. Its saved summary states no method-name/flag changes, no original-code/frame grafting and no computed frames. It does not make the closure pass.

Remaining restored differences include `$1`'s synthetic enclosing-instance field (`CCICICRCHIOHCHOCCIICROCIRHIOIH` versus javac `this$0`), `$2`'s captured string field (`HICICCHRIIHRICHHCRCHOCICHRIHHI` versus `val$string`), outer synthetic accessor/lambda names and bootstrap handles, and renderer instruction/stack-map structure. `$1`'s render method alone has 95 differing facts. There was no post-comparison member-name or flag patch to hide these differences. Complete untruncated fact arrays and per-method grouping are saved in `evidence/trial-02-raw-facts.json`, `evidence/trial-02-restored-facts.json` and `evidence/strict-summary.json`. Original and emitted verbose disassembly are retained for future source-level analysis.

## Actual command receipts

Every row below has exact argv, cwd, UTC start/end, numeric exit, input hashes, stdout/stderr hashes and immutable invocation-driver snapshot in `evidence/commands/<label>.json`. `evidence/command-index.json` indexes all **{len(commands)}** saved native invocations. It is not an exhaustive transcript of inspection shell calls. Early `python` Windows-alias failure and two preparation assertions (historical oracle pin and resource case-fold handling) preceded successful measurement setup and do not have native measurement receipts. Those assertions were corrected without weakening the oracle or class-entry uniqueness checks. Completed measurements were not replayed for finalization.

| Label | Exit | Stdout bytes | Stderr bytes |
| --- | ---: | ---: | ---: |
{command_rows}

The recovery driver actions actually completed after preflight were `prepare`, `setup 02`, `compile 01 02`, `repair03`, `compile 02 03 03`, `compare 02` and `final-witness`; `setup` first failed at the recorded namespace publication step. These actions preserve distinct attempt paths and receipts. They must not be blindly rerun over existing outputs. Finalization used `py -3 -B decompiled/agent45-wave2/05-armor-recovery/finalize.py` and performs static readback, hashing, archiving and report generation only.

## Saved outputs and verification

- `result.json`: machine-readable status, exact closure/emissions, measurements, evidence and caveats.
- `inventory.json`: exact repo-relative paths and hashes for every final owned output, with the inventory itself explicitly self-excluded.
- `evidence/command-index.json`, `evidence/strict-summary.json`, `evidence/dependency-final-audit.json`: compact indexes alongside full diagnostics.
- `evidence/protected-endpoint-check.json`: **{len(checked)}** pinned path/hash pairs re-read, **0 drift**. These checks cover directly observed inputs and saved receipts, not unrelated workspace files or time before first pins.
- `artifacts/build-snapshot.zip`: all **{len(build_files)}** files from the owned ignored build root, including namespace audit/manifests and inverse-restored classes; every archive entry was hash-verified after writing. `evidence/build-snapshot-inventory.json` records source paths and hashes. Raw compiler files remain in `artifacts/trial-02/raw/`.

All writes issued by this task are confined to `{relative(r.OWN)}/` and optional `{relative(BUILD)}/`. Existing dirty workspace content was left in place. Shared sources, tools, admissions and other task trees were not edited by this task. No target class/client/native library/service was launched, no nested agent was spawned, and no network or dependency installation was used. Only static compiler, disassembler, namespace and verifier tools ran. These outputs are not a runtime distribution.

## Caveats and next action

{chr(10).join('- ' + item for item in caveats)}

**Next action:** {next_action}
'''
    (r.OWN / 'REPORT.md').write_text(report, encoding='utf-8')
    r.save(r.OWN / 'result.json', result)

    inventory_path = r.OWN / 'inventory.json'
    assert not inventory_path.exists()
    files = [dict(entry=relative(p), **r.rec(p)) for root in [r.OWN, BUILD]
             for p in sorted(root.rglob('*')) if p.is_file() and p != inventory_path]
    r.save(inventory_path, dict(schema='task05-owned-output-inventory-v1', generatedUtc=r.now(),
                              selfExcluded=True, self=relative(inventory_path),
                              ownedRoots=result['owned_write_roots'], files=files))
    for record in read(inventory_path)['files']:
        check_record(record)
    reread = read(r.OWN / 'result.json')
    assert reread['status'] == 'COMPILED_STRICT_MISMATCH'
    assert reread['proposed_new_ordinary_identities'] == reread['proposed_new_adapted_identities'] == 0
    assert 'No new recovery proof was obtained' in (r.OWN / 'REPORT.md').read_text(encoding='utf-8')
    print(json.dumps(dict(status=reread['status'], strict_matches=0, strict_mismatches=3,
                          protected_pairs_checked=len(checked), build_files_archived=len(build_files),
                          owned_files_inventoried=len(files), report=r.rec(r.OWN / 'REPORT.md'),
                          result=r.rec(r.OWN / 'result.json'), inventory=r.rec(inventory_path)), indent=2))


if __name__ == '__main__':
    main()
