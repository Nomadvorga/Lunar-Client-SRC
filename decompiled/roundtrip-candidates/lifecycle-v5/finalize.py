"""Evidence collection/seal only. Never invokes compiler, oracle, or transformer."""
from pathlib import Path
import collections
import hashlib
import json
import sys
import zipfile

OWN = Path(__file__).resolve().parent
ROOT = OWN.parents[2]
EV = OWN / 'evidence'
DOC = ROOT / 'fabric-mod/docs/deobfuscation/roundtrip/lifecycle-v5.md'


def sha(p):
    h = hashlib.sha256()
    with Path(p).open('rb') as f:
        for b in iter(lambda: f.read(1024 * 1024), b''):
            h.update(b)
    return h.hexdigest()


def rel(p):
    p = Path(p).resolve()
    return p.relative_to(ROOT).as_posix() if p.is_relative_to(ROOT) else p.as_posix()


def rec(p):
    return dict(path=rel(p), sha256=sha(p), bytes=Path(p).stat().st_size)


def read(p):
    return json.loads(p.read_text(encoding='utf-8'))


def save(p, obj):
    p.parent.mkdir(parents=True, exist_ok=True)
    with p.open('x', encoding='utf-8', newline='\n') as f:
        json.dump(obj, f, indent=2)
        f.write('\n')


def collect():
    raw = read(EV / 'raw-strict.json')
    adapted = read(EV / 'adapted-strict.json')
    closure = read(EV / 'emitted-source-closure.json')
    baseline = read(EV / 'baseline-dedup.json')
    receipts = sorted((EV / 'commands').glob('*.json'))
    commands = [dict(receipt=rec(p), **{k: read(p)[k] for k in ('role', 'exit_code', 'status')}) for p in receipts]
    assert all(c['status'] == 'COMPLETED' for c in commands)
    counts = dict(collections.Counter(c['role'] for c in commands))
    selected = sorted(r['entry'] for r in closure['emitted'])
    assert selected == sorted(r['entry'] for r in raw['results']) == sorted(r['entry'] for r in adapted['results'])
    assert selected == sorted(baseline['selected_entries'])
    ordinary = set(read(ROOT / baseline['ordinary_ledger']['path'])['structurally_matched_entries_any_batch'])
    adapted_old = {r['entry'] for r in read(ROOT / baseline['adapted_index']['path'])['classes']}
    claims = [r for r in adapted['results'] if r['status'] == 'MATCH' and r['entry'] not in ordinary | adapted_old]
    derivation = []
    for unit in closure['source_units']:
        candidate = ROOT / unit['path']
        suffix = candidate.relative_to(OWN / 'sources')
        raw_source = ROOT / 'decompiled/render-complete/raw' / suffix
        previous = ROOT / 'decompiled/roundtrip-candidates/lifecycle-v2/sources' / suffix
        assert sha(candidate) == unit['sha256'] == sha(raw_source) == sha(previous)
        derivation.append(dict(candidate=rec(candidate), raw_cfr_source=rec(raw_source),
              sealed_v2_source=rec(previous), all_three_byte_identical=True,
              original_source_text_identity_claimed=False))
    save(EV / 'source-derivation.json', dict(complete_units=derivation, new_source_repairs_needed=False,
         reason='All raw strict differences are StackMapTable facts; complete source instructions already agree.'))
    transform = read(EV / 'frame-pruning.json')
    raw_by_entry = {r['entry']: r for r in raw['results']}
    adapted_by_entry = {r['entry']: r for r in adapted['results']}
    assert set(raw_by_entry) == {r['entry'] for r in transform['classes']}
    for r in transform['classes']:
        assert r['input_sha256'] == raw_by_entry[r['entry']]['recompiled_sha256']
        assert r['output_sha256'] == adapted_by_entry[r['entry']]['recompiled_sha256']
        assert r['only_stackmap_attribute_bytes_and_lengths_changed'] and r['idempotent']
    assert all(d['fact'].endswith('/Code/StackMapTable') for r in raw['results'] for d in r['differences'])
    save(EV / 'frame-preservation-proof.json', dict(transform_report=rec(EV / 'frame-pruning.json'),
         raw_strict_report=rec(EV / 'raw-strict.json'), final_strict_report=rec(EV / 'adapted-strict.json'),
         selected_raw_and_output_hashes_linked=True,
         raw_differing_method_frame_facts=sum(len(r['differences']) for r in raw['results']),
         changed_frames=sum(r['changed_frames'] for r in transform['classes']),
         pruned_local_slots=sum(r['pruned_slots'] for r in transform['classes']),
         all_selected_classes_preserve_every_non_stackmap_byte=True,
         annotations_and_instruction_bytes_preserved=True,
         candidate_only_idempotence_and_preservation_checks_passed=True,
         original_code_or_frames_consulted=transform['original_code_or_frames_consulted'],
         compute_frames_or_maxs=transform['compute_frames_or_maxs'],
         classes=[{k: r[k] for k in ('entry', 'input_sha256', 'output_sha256', 'non_stackmap_bytes_sha256',
                   'changed_frames', 'pruned_slots', 'only_stackmap_attribute_bytes_and_lengths_changed', 'idempotent')}
                  for r in transform['classes']]))
    archive = OWN / 'class-and-full-report-proof.zip'
    with zipfile.ZipFile(archive) as z:
        assert z.testzip() is None
        for stage, report in [('raw', raw), ('adapted', adapted)]:
            for r in report['results']:
                assert hashlib.sha256(z.read(stage + '/' + r['entry'])).hexdigest() == r['recompiled_sha256']
            assert hashlib.sha256(z.read(stage + '/strict-full.json')).hexdigest() == report['full_report']['sha256']
    save(EV / 'commands-index.json', dict(commands=commands, invocation_counts_by_role=counts,
         target_source_compiler_invocations=counts.get('target-source-compile', 0),
         helper_compiler_invocations=counts.get('tool-compile', 0),
         strict_oracle_invocations=counts.get('strict-oracle', 0),
         failed_pre_interpreter_setup_launch=rec(OWN / 'launcher-receipt.json'),
         completed_historical_measurements_replayed=0))
    save(EV / 'summary.json', dict(schema='lifecycle-v5-source-proof-v1',
         classification='source-derived-adapted', source_units=closure['source_units'],
         original_jar_sha256=adapted['original_jar_sha256'],
         oracle_source_sha256=sha(ROOT / 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'),
         new_ordinary_match_entries=[], new_adapted_match_entries=[r['entry'] for r in claims],
         new_ordinary_match_count=0, new_adapted_match_count=len(claims),
         baseline_dedup=rec(EV / 'baseline-dedup.json'),
         selected_stages={stage: dict(report=rec(EV / (stage + '-strict.json')),
              **{k: report[k] for k in ('selected', 'matched', 'mismatched', 'unresolved', 'original_missing', 'results')})
              for stage, report in [('raw', raw), ('adapted', adapted)]},
         selected_failures=[dict(stage=stage, **r) for stage, report in [('raw', raw), ('adapted', adapted)]
                            for r in report['results'] if r['status'] != 'MATCH'],
         source_compiler_invocations=counts.get('target-source-compile', 0),
         helper_compiler_invocations=counts.get('tool-compile', 0), oracle_invocations=counts.get('strict-oracle', 0),
         actual_source_experiment_limit=3, optional_final_registered_subset_limit=1,
         candidate_transform_report=rec(EV / 'frame-pruning.json'),
         durable_class_and_full_report_archive=rec(archive),
         complete_source_scope_emitted_and_verified=selected,
         excluded_annotation_blocked_controllers=True, no_annotation_changes=True,
         dependencies_are_recovered_sources=False, target_classes_loaded_or_executed=False,
         whole_client_or_runtime_equivalence_claimed=False, historical_experiments_replayed=False))
    print(json.dumps(dict(new_ordinary=0, new_adapted=len(claims), invocation_counts=counts,
          entries=[r['entry'] for r in claims], archive=rec(archive)), indent=2), flush=True)


def seal():
    assert (OWN / 'RESULT.md').is_file() and DOC.is_file()
    before = read(EV / 'protected-before.json')
    current = []
    for old in before['files']:
        now = rec(ROOT / old['path'])
        assert now['sha256'] == old['sha256'] and now['bytes'] == old['bytes'], old['path']
        current.append(dict(path=old['path'], before_sha256=old['sha256'], after_sha256=now['sha256'], unchanged=True))
    oldroot_members = {r['path'] for r in before['files'] if any(r['path'].startswith(root + '/') for root in before['roots'])}
    nowroot_members = {rel(p) for root in before['roots'] for p in (ROOT / root).rglob('*') if p.is_file()}
    assert oldroot_members == nowroot_members
    save(OWN / 'protected-hashes.json', dict(all_unchanged=True, protected_file_count=len(current),
         sealed_prior_tree_membership_unchanged=True, before_manifest=rec(EV / 'protected-before.json'), files=current,
         original_jar_sha256=sha(ROOT / 'lunar-original.jar'),
         unchanged_oracle_sha256=sha(ROOT / 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java')))
    # Last owned write: terminal inventory covers every durable owned artifact,
    # including this finalizer and the external assigned v5 document, except itself.
    inventory = OWN / 'inventory.json'
    files = sorted([p for p in OWN.rglob('*') if p.is_file() and p != inventory] + [DOC])
    save(inventory, dict(schema='lifecycle-v5-terminal-inventory-v1',
         paths_relative_to='workspace-root', includes_all_owned_durable_artifacts_except_itself=True,
         files=[rec(p) for p in files]))
    # Read-only verification after the terminal write.
    obj = read(inventory)
    for r in obj['files']:
        assert sha(ROOT / r['path']) == r['sha256']
    actual = {rel(p) for p in OWN.rglob('*') if p.is_file() and p != inventory} | {rel(DOC)}
    assert actual == {r['path'] for r in obj['files']}
    summary = read(EV / 'summary.json')
    print(json.dumps(dict(inventory=rec(inventory), protected=rec(OWN / 'protected-hashes.json'),
         result=rec(OWN / 'RESULT.md'), summary=rec(EV / 'summary.json'),
         archive=rec(OWN / 'class-and-full-report-proof.zip'),
         original_jar_sha256=summary['original_jar_sha256'], oracle_sha256=summary['oracle_source_sha256'],
         counts=dict(source_compiler=summary['source_compiler_invocations'], helper_compiler=summary['helper_compiler_invocations'],
                     strict_oracle=summary['oracle_invocations']),
         new_ordinary=summary['new_ordinary_match_entries'], new_adapted=summary['new_adapted_match_entries']), indent=2), flush=True)


if __name__ == '__main__':
    {'collect': collect, 'seal': seal}[sys.argv[1]]()
