"""Seal saved evidence only; never compile, transform, or replay an oracle."""
from pathlib import Path
import collections
import hashlib
import json
import sys
import zipfile

sys.dont_write_bytecode = True
from run import (OWN, ROOT, EV, BUILD, DOC, ORIGINAL, INDEX, NAMES, INPUT, ENUM,
                 J17, J21, sha, rec, rel, load, save, text, now, checked, protect)


def seal():
    assert not (OWN / 'inventory.json').exists(), 'Already sealed'
    assert not DOC.exists() and not (OWN / 'RESULT.md').exists()
    initial = load(EV / 'protected-before-initial.json')
    checked(initial['files'])
    historical_path = ROOT / 'decompiled/roundtrip-candidates/apollo-public-v4/evidence/preparation.json'
    protect('late-history', [historical_path], 'Late inspection pin: before opening/parsing the exact historical holder list during final deduplication; after all target measurements. Initial selection already used the disjoint namespace-prefix exclusion.')
    historical = load(historical_path)['historicalHolderEntries']
    assert len(historical) == len(set(historical)) == 92
    assert all(n.startswith('com/lunarclient/apollo/mods/impl/') for n in historical)
    selected = sorted(n + '.class' for n in NAMES)
    frozen = load(INDEX)
    baseline = {r['entry'] for r in frozen['classes']}
    assert not set(selected).intersection(baseline | set(historical))
    source_inventory_path = ROOT / 'decompiled/roundtrip-candidates/cycle-index-v6/cumulative-source-version-index.json'
    source_inventory = load(source_inventory_path)
    prior_units = [u for u in source_inventory['units'] if set(u['declared_owners']).intersection(NAMES)]
    assert not prior_units
    save(EV / 'exact-final-deduplication.json', {
        'frozen_index': rec(INDEX), 'historical_holder_list': rec(historical_path),
        'ordinary': 204, 'adapted_excluding_ordinary': 126, 'frozen_union': 330,
        'historical_holders': 92, 'selected': selected,
        'ordinary_adapted_holder_overlap': [], 'prior_source_unit_owner_overlap': [],
        'source_inventory': rec(source_inventory_path),
        'source_versions_inspected': len(source_inventory['units']),
        'selected_before_exact_holder_read': True,
        'initial_namespace_exclusion_confirmed_by_exact_list': True,
        'concurrent_cycle_seven_gains_used': False})

    compiler = load(EV / 'commands/trial-01-compile.json')
    closure = load(EV / 'trial-01-closure.json')
    raw = load(EV / 'trial-01-raw-strict-full.json')
    final = load(EV / 'trial-01-pruned-strict-full.json')
    raw_facts = load(EV / 'trial-01-raw-all-differences.json')
    final_facts = load(EV / 'trial-01-pruned-all-differences.json')
    pruning = load(EV / 'trial-01-pruning.json')
    original_closures = load(EV / 'original-source-closures.json')
    source_provenance = load(EV / 'source-provenance.json')
    assert compiler['exit_code'] == 0 and closure['exact_closure']
    assert (raw['selected'], raw['matched'], raw['mismatched'], raw['unresolved'], raw['original_missing']) == (4, 3, 1, 0, 0)
    assert (final['selected'], final['matched'], final['mismatched'], final['unresolved'], final['original_missing']) == (4, 4, 0, 0, 0)
    assert not raw['errors'] and not final['errors']
    for stage, report in [('trial-01-raw', raw), ('trial-01-pruned', final)]:
        emitted = {p.relative_to(BUILD / stage).as_posix(): p for p in (BUILD / stage).rglob('*.class')}
        assert sorted(emitted) == selected == sorted(r['entry'] for r in report['results'])
        for row in report['results']:
            assert sha(emitted[row['entry']]) == row['recompiled_sha256']
    assert sum(r['allDifferenceCount'] for r in raw_facts['results']) == 1
    assert all(d['fact'].endswith('/Code/StackMapTable') for r in raw_facts['results'] for d in r['allDifferences'])
    assert all(r['allDifferenceCount'] == 0 for r in final_facts['results'])
    assert all(r['only_stackmap_attribute_bytes_and_lengths_changed'] and r['idempotent'] for r in pruning['classes'])
    assert sum(r['changed_frames'] for r in pruning['classes']) == 1
    assert sum(r['pruned_slots'] for r in pruning['classes']) == 1
    assert sum(r['input_sha256'] == r['output_sha256'] for r in pruning['classes']) == 3
    assert pruning['protected_inputs_unchanged'] and not pruning['original_code_or_frames_consulted']
    assert not pruning['target_class_loading_or_execution']
    with zipfile.ZipFile(ORIGINAL) as z:
        for r in original_closures:
            assert r['original_sha256'] == hashlib.sha256(z.read(r['entry'])).hexdigest()
            assert r['closure'] == [r['entry']]
        for r in final['results']:
            assert r['original_sha256'] == hashlib.sha256(z.read(r['entry'])).hexdigest()
    for r in source_provenance:
        assert sha(ROOT / r['raw']['path']) == r['raw']['sha256']
        assert sha(ROOT / r['candidate']['path']) == r['candidate']['sha256'] == r['raw']['sha256']
    ordinary = sorted(r['entry'] for r in raw['results'] if r['status'] == 'MATCH')
    adapted = sorted(r['entry'] for r in final['results'] if r['entry'] not in ordinary)
    assert len(ordinary) == 3 and adapted == [INPUT + 'CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class']

    # Preserve every file from every fresh build stage, including no-op classes.
    all_build_files = sorted(p for p in BUILD.rglob('*') if p.is_file())
    archive = EV / 'all-build-outputs.zip'
    archive_entries = []
    with zipfile.ZipFile(archive, 'x', zipfile.ZIP_DEFLATED) as out:
        for p in all_build_files:
            entry = p.relative_to(BUILD).as_posix()
            assert not entry.startswith('/') and '..' not in entry.split('/')
            info = zipfile.ZipInfo(entry, (1980, 1, 1, 0, 0, 0))
            info.compress_type = zipfile.ZIP_DEFLATED
            data = p.read_bytes()
            out.writestr(info, data)
            archive_entries.append({'entry': entry, 'source': rec(p), 'sha256': hashlib.sha256(data).hexdigest(), 'bytes': len(data)})
    with zipfile.ZipFile(archive) as z:
        assert sorted(z.namelist()) == sorted(r['entry'] for r in archive_entries)
        assert len(z.namelist()) == len(set(z.namelist()))
        for r in archive_entries:
            assert hashlib.sha256(z.read(r['entry'])).hexdigest() == r['sha256']
    save(EV / 'all-build-outputs-inventory.json', {'archive': rec(archive), 'complete_readback_checked': True,
        'every_build_file_included': True, 'entries': archive_entries,
        'target_stages': {'trial-01-raw': 4, 'trial-01-pruned': 4},
        'original_selected_target_classes_archived': False,
        'genuine_unchanged_dependency_classes_retained_separately': 'dependencies/input-exact-entries.jar'})

    commands = []
    for p in sorted((EV / 'commands').glob('*.json')):
        r = load(p)
        assert r['status'] == 'COMPLETED' and not r['timeout']
        checked(r['inputs'])
        for field in ['stdout', 'stderr']:
            assert rec(ROOT / r[field]['path']) == r[field]
        commands.append({'receipt': rec(p), 'role': r['role'], 'argv': r['argv'],
            'exit_code': r['exit_code'], 'stdout': r['stdout'], 'stderr': r['stderr']})
    assert len(commands) == 18
    assert sum(r['role'] == 'target-source-compile' for r in commands) == 1
    assert [r['exit_code'] for r in commands if r['exit_code']] == [1]
    save(EV / 'invocation-inventory.json', {'measured_subprocesses': commands,
        'count': len(commands), 'target_compiler_hypotheses_used': 1,
        'optional_final_subset_compiles_used': 0, 'compiler_scope_failures': 0,
        'failed_raw_strict_scope': 'trial-01-raw-strict',
        'bootstrap_alias_failure': 'bootstrap-receipts.json',
        'old_completed_compiler_oracle_or_transform_replayed': False})

    units = []
    for owner in NAMES:
        entry = owner + '.class'
        rr = next(r for r in raw['results'] if r['entry'] == entry)
        fr = next(r for r in final['results'] if r['entry'] == entry)
        stage = next(r for r in pruning['classes'] if r['entry'] == entry)
        src = next(r for r in source_provenance if r['candidate']['path'].endswith(owner + '.java'))
        units.append({'owner': owner, 'entry': entry, 'classification': 'ordinary' if entry in ordinary else 'adapted',
            'source': src['candidate'], 'raw_source': src['raw'], 'source_repairs': [],
            'original_source_closure': [entry], 'emitted_source_closure': [entry],
            'complete_emitted_closure': True, 'nested_anonymous_additional_synthetic_outputs': [],
            'compiler_exit': 0, 'full_raw_selected_scope_matches': False,
            'individual_raw_strict_result': rr, 'individual_final_strict_result': fr,
            'transformation': stage,
            'archived_stages': [
                {'archive': rel(archive), 'entry': 'trial-01-raw/' + entry, 'sha256': rr['recompiled_sha256']},
                {'archive': rel(archive), 'entry': 'trial-01-pruned/' + entry, 'sha256': fr['recompiled_sha256']}],
            'qualification': 'Individual complete ordinary unit from a successful four-source compiler run whose full raw strict scope fails.' if entry in ordinary else
                'Complete adapted unit; its ordinary raw output remains a strict MISMATCH and cannot be called an ordinary recovery.'})
    summary = {'status': 'FOUR_COMPLETE_NEW_INPUT_SOURCE_UNITS_MATCH_THREE_ORDINARY_ONE_ADAPTED',
        'new_ordinary': 3, 'new_adapted_excluding_ordinary': 1, 'new_union': 4,
        'complete_source_units': 4, 'wholly_ordinary_source_units': 3, 'wholly_adapted_source_units': 1,
        'mixed_source_units': 0, 'incomplete_source_units': 0,
        'ordinary_entries': ordinary, 'adapted_entries': adapted,
        'compiler_hypotheses_used': 1, 'compiler_hypotheses_budget': 3,
        'optional_final_subset_compiles_used': 0,
        'raw_selected_scope': {'selected': 4, 'matched': 3, 'mismatched': 1, 'unresolved': 0, 'missing': 0, 'errors': []},
        'final_selected_scope': {'selected': 4, 'matched': 4, 'mismatched': 0, 'unresolved': 0, 'missing': 0, 'errors': []},
        'changed_frames': 1, 'pruned_slots': 1, 'byte_identical_stage_class_copies_preserved': 3,
        'source_changes': 0, 'source_unit_results': units,
        'registered_coordinator_manifest': None, 'manual_measurement_only': True,
        'original_only_entries_unselected': final['original_only_count'],
        'claims_excluded': ['source text identity', 'JVM verification', 'client loading/linking', 'input delivery',
            'runtime behavior', 'native integration', 'settings/HUD integration', 'whole-client equivalence'],
        'background_writes_remaining': False}
    save(EV / 'summary.json', summary)
    save(EV / 'source-closure.json', {'units': units, 'every_emitted_class_strictly_compared_and_preserved': True,
        'full_failed_raw_scope_retained': True, 'full_failed_compiler_scopes': [],
        'optional_passing_subset_did_not_erase_failure': True})
    save(EV / 'failure-and-boundary-index.json', {
        'failed_strict_scope': {'receipt': rec(EV / 'commands/trial-01-raw-strict.json'),
            'report': rec(EV / 'trial-01-raw-strict-full.json'),
            'all_differences': rec(EV / 'trial-01-raw-all-differences.json'),
            'selected': 4, 'matched': 3, 'mismatched': 1, 'compiler_exit': 0},
        'failed_compiler_scopes': [], 'helper_compiler_failures': [],
        'bootstrap_failure': rec(EV / 'bootstrap-receipts.json'),
        'deferred_missing_real_annotation_owner': rec(EV / 'frontier-dispositions.json'),
        'prior_input_render_receipts_read_only': True, 'old_experiments_replayed': False,
        'render_composite_pruner_rejection_not_retried': True,
        'unsupported_Record_type_annotation_sources_selected': False,
        'unavailable_historical_configuration_JSONL_streams': 'Remain unavailable; not used or reconstructed.'})

    # Differentiate before/after protected external inputs from after-only helper pins.
    before_sets = [load(p) for p in sorted(EV.glob('protected-before-*.json'))]
    pairs = []
    for group in before_sets:
        checked(group['files'])
        for before in group['files']:
            after = rec(ROOT / before['path'])
            pairs.append({'path': before['path'], 'before_sha256': before['sha256'],
                'after_sha256': after['sha256'], 'bytes': after['bytes'], 'unchanged': True,
                'before_captured_utc': group['captured_utc'], 'after_captured_utc': now(),
                'timing': group['timing']})
    save(OWN / 'protected-hashes.json', {'schema': 'input-controls-v7-protected-inputs',
        'all_protected_inputs_unchanged': True, 'files': pairs,
        'after_only_owned_helper_pins': [rec(OWN / 'run.py'), rec(Path(__file__))],
        'after_only_note': 'Owned runner/helper files are pinned in the terminal inventory and here after measurement. These current pins are not relabeled as independent before-measurement pins. The runner was not edited between setup and target measurement.',
        'late_exact_history_pin': 'Exact 92-list validation was after measurement, before parsing that file. Initial selection used the disjoint namespace exclusion.',
        'original_jar_expected_sha256': '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441',
        'oracle_expected_sha256': 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'})

    ordinary_text = '\n'.join(ordinary)
    adapted_text = '\n'.join(adapted)
    result = f'''# Seventh-cycle input controls result

November 29, 2026. Assignment 8 of exactly 15.

**FOUR_COMPLETE_NEW_INPUT_SOURCE_UNITS_MATCH_THREE_ORDINARY_ONE_ADAPTED**

New ordinary: **3**. New adapted excluding ordinary: **1**. New union: **4**.
Complete passing source units: **4** — three wholly ordinary, one wholly adapted,
zero mixed or incomplete. No concurrent-cycle cumulative total is asserted.

## Exact accepted identities

Ordinary:

```text
{ordinary_text}
```

Adapted:

```text
{adapted_text}
```

These recover the input integer constants (1, 3, 22 and 24), mouse movement
delivery contract, keybinding access/clash contract and keyboard lookup/control
contract. The integer constants are not asserted to be modifier masks. Exact
source originals/candidates, class hashes, ordinary/adapted qualification and
complete emitted closures are in `evidence/summary.json` and
`evidence/source-closure.json`.

## Complete measurements and retained failure

One new target compiler hypothesis was run once, with exit **0**, on four
unchanged CFR sources. It emits exactly four expected classes, with no nested,
anonymous or additional separate synthetic outputs. Every class is selected,
archived and strictly compared at both stages.

| Complete scope | MATCH | MISMATCH | UNRESOLVED | Missing | Strict exit |
| --- | ---: | ---: | ---: | ---: | ---: |
| H1 raw ordinary output | 3 | 1 | 0 | 0 | 1 |
| H1 candidate-only compact pruning | 4 | 0 | 0 | 0 | 0 |

The full raw strict scope **fails** and is retained in
`evidence/trial-01-raw-strict-full.json`, with its complete all-differences report,
compiler output and exit receipt. There are no compiler-scope failures. The three
ordinary units are individual complete matches from this successful compiler
run, not a claim that the full raw strict scope passes. No subset compiler run
or report removes the enclosing failed raw scope.

The keyboard interface alone differs in one StackMapTable fact in the default
key-name lookup method. All instruction and other facts agree. The unchanged
candidate-only `PruneDeadFrameLocals` compact stage changes **one frame and one
dead receiver slot**, preserving every non-frame byte and proving idempotence.
The other **three class files are byte-identical no-ops** and are retained in both
stages. The final all-facts report has zero residuals across all four classes.
Frame positions in parser facts are instruction ordinals; the pruning audit's
PC 16 is a bytecode offset. The keyboard interface remains **adapted**, not an
ordinary compiler match.

## Compiler, dependencies, sources and commands

Actual compiler: `C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javac.exe`
(17.0.19). Tool JVM: installed Temurin 21.0.11. Target options:
`-J-Xmx768m --release 17 -proc:none -implicit:none -g:none -encoding UTF-8`,
explicit empty sourcepath, exact-entry dependency JAR, and four explicit source
snapshot filenames. There are **zero source changes**, namespace/name/member
adaptations, CP insertions, original frame grafts or original instruction copies.

The compile-only dependency view retains exactly four unchanged donor entries:
the accepted key enum, genuine clash descriptor record and its source-kind enum,
and local Lombok 1.18.30's Generated annotation. Selected original target code is
absent from the classpath. Donor ownership, duplicates, multi-release ambiguity
and exact byte read-back are checked in `evidence/dependency-view.json`.
The record is only a genuine binary dependency, not a source recovery claim.
ASM 9.8 is used only by unchanged offline tools. No whole donor JAR is appended
to the target classpath. No downloads, stubs or fabricated annotations are used.

`evidence/invocation-inventory.json` records all **18 measured subprocesses**,
exact argv/cwd/input hashes/exits and raw stdout/stderr files. They comprise two
version checks, one unchanged-tool compile, eight static javap inspections, one
target compile, two strict checks, two complete fact exports, one candidate
snapshot and one pruning pass. The raw strict exit 1 is expected failure evidence.
An earlier read-only `python` Store-alias exit 1 and a missing orientation file
read are preserved in `evidence/bootstrap-receipts.json`; neither started a
target compiler, and neither completed target work was replayed.

The actual owned orchestration invocations, all foreground and exit 0, are:

```powershell
& 'C:/Users/PC/.local/bin/python3.12.exe' 'decompiled/roundtrip-candidates/input-controls-v7/run.py' setup
& 'C:/Users/PC/.local/bin/python3.12.exe' 'decompiled/roundtrip-candidates/input-controls-v7/run.py' trial
& 'C:/Users/PC/.local/bin/python3.12.exe' 'decompiled/roundtrip-candidates/input-controls-v7/run.py' adapt
& 'C:/Users/PC/.local/bin/python3.12.exe' 'decompiled/roundtrip-candidates/input-controls-v7/finalize.py'
```

Compiler hypotheses: **1 of at most 3**. Optional complete passing final-subset
compiles: **0 of 1**. No blind compiler/debug sweep was attempted. No registered
coordinator manifest/report is fabricated; this is authentic manual evidence.

## Selection, exclusions and qualifications

The raw source inventory summary and frozen source-version/class inventories
were inspected. Exact final deduplication checks all **204 ordinary + 126 adapted
= 330** frozen identities, all **92 historical holders**, and prior selected
source owners. Overlap is zero. Exact holder-list validation was a late check;
initial selection used the disjoint bridge-vs-Apollo-holder namespace exclusion.
The accepted KeyVersionPair/key enum, old callbacks/base and render composite are
not compiled or counted. The prior composite's fourteen frame residuals and
missing CONSTANT_Class/pruner rejection are carried by read-only disposition;
they are not retried. Other assignments' owners are not edited.

The neighboring mouse-control interface is deferred because its real ichor
annotation is absent from the main original archive. Other local/remote locations
for that annotation were not exhaustively searched. No source annotation was
removed or substituted. No unsupported Record or type-annotation source was
selected. Historical unavailable configuration JSONL remains unavailable and was
not reconstructed. There are {final['original_only_count']:,} unselected original
class entries; this does not close recursive client source dependencies.

## Durable evidence and seal

`evidence/all-build-outputs.zip` preserves every fresh build file, including all
raw and pruned target classes, all unchanged offline-tool compiler outputs,
candidate hash snapshot and audit. Its inventory checks every ZIP entry and
SHA-256 against the build output, including the three no-op stage class copies.
Selected original target class bytes are not archived; genuine dependency bytes
remain separately labeled in the exact-entry dependency view.

`protected-hashes.json` verifies original/oracle, consumed sealed evidence/raw
source/tool/dependency inputs and installed JDK executable/modules/release bytes
with explicit before/after timing. Initial orientation reads precede the first
pins; target measurements follow them. The exact holder list has a separately
labeled late pre-inspection pin. Owned orchestration helper pins are after-only
current pins, not retroactively claimed independent before-measurement pins.

The only written scopes are the NEW `input-controls-v7/` tree, the matching NEW
`fabric-mod/docs/deobfuscation/roundtrip/input-controls-v7.md`, and the unique
ignored `fabric-mod/build/input-controls-v7-proof/` tree. `inventory.json` is the
last durable write: every owned durable artifact and matching document are listed
with repository-relative forward-slash paths and SHA-256, excluding only the
inventory itself. Read-only verification follows. **No background mutations
remain.** No Git command, delegation, network/download, client loading/execution
or old/shared/sibling file modification was performed.

This is unchanged strict structural equality evidence, not source-text identity,
JVM verification, linkage/loading, input delivery, native integration, settings or
HUD integration, runtime behavior, or whole-client equivalence.
'''
    text(OWN / 'RESULT.md', result)
    text(DOC, result)

    # No more writes after this terminal inventory.
    for group in before_sets:
        checked(group['files'])
    durable = sorted(p for p in OWN.rglob('*') if p.is_file()) + [DOC]
    assert not any(p.suffix in ['.class', '.pyc'] for p in durable), 'Loose class/cache must not escape ignored build'
    paths = [rel(p) for p in durable]
    assert len(paths) == len(set(paths))
    save(OWN / 'inventory.json', {'schema': 'input-controls-v7-terminal-inventory',
        'created_utc': now(), 'files': [rec(p) for p in sorted(durable)],
        'exclusions': ['decompiled/roundtrip-candidates/input-controls-v7/inventory.json'],
        'matching_document': rel(DOC), 'registered_manifest': None,
        'ignored_build_outputs_all_archived': rec(archive), 'background_writes_remaining': False})
    inv = load(OWN / 'inventory.json')
    checked(inv['files'])
    assert set(r['path'] for r in inv['files']) == set(
        rel(p) for p in OWN.rglob('*') if p.is_file() and p != OWN / 'inventory.json') | {rel(DOC)}
    print(json.dumps({'status': 'SEALED', 'new_ordinary': 3, 'new_adapted': 1,
        'complete_source_units': 4, 'inventory_sha256': sha(OWN / 'inventory.json'),
        'artifacts': len(inv['files']), 'background_writes_remaining': False}, indent=2), flush=True)


if __name__ == '__main__':
    seal()
