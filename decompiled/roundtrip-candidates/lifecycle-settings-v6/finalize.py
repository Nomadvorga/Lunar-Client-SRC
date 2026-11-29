"""Collect and seal saved v6 evidence; never invoke a compiler, oracle or target."""
from pathlib import Path
from collections import Counter
import hashlib, json, sys, zipfile

OWN=Path(__file__).resolve().parent
ROOT=OWN.parents[2]
EV=OWN/'evidence'
BUILD=ROOT/'fabric-mod/build/lifecycle-settings-v6-proof'
DOC=ROOT/'fabric-mod/docs/deobfuscation/roundtrip/lifecycle-settings-v6.md'
MANIFEST=ROOT/'fabric-mod/tools/deobfuscation/roundtrip-batches/lifecycle-settings-v6.json'

def sha(p):
    h=hashlib.sha256()
    with Path(p).open('rb') as f:
        for b in iter(lambda:f.read(1048576),b''):h.update(b)
    return h.hexdigest()

def rel(p):
    p=Path(p).resolve()
    return p.relative_to(ROOT).as_posix() if p.is_relative_to(ROOT) else p.as_posix()

def pin(p):return dict(path=rel(p),sha256=sha(p),bytes=Path(p).stat().st_size)
def read(p):return json.loads(Path(p).read_text(encoding='utf-8'))
def save(p,data):
    Path(p).parent.mkdir(parents=True,exist_ok=True)
    with Path(p).open('x',encoding='utf-8',newline='\n') as f:json.dump(data,f,indent=2);f.write('\n')

def collect():
    stages={name:read(EV/('trial-01-'+name+'-strict.json')) for name in ('raw','restored','named','pruned')}
    entries=sorted(read(OWN/'selection.json')['selectedEntries'])
    units=read(OWN/'selection.json')['sources']
    assert len(entries)==len(units)==4
    expected_counts={'raw':(1,3),'restored':(3,1),'named':(3,1),'pruned':(4,0)}
    for stage,r in stages.items():
        assert r['selected']==4 and sorted(x['entry'] for x in r['results'])==entries
        assert (r['matched'],r['mismatched'])==expected_counts[stage] and not r['unresolved'] and not r['original_missing'] and not r['errors']
        assert r['policy']=='resolved-class-structure-v1'
    ordinary=read(ROOT/'decompiled/roundtrip-candidates/ordinary-cycle-index-v5/ordinary-union-index.json')
    manual=read(ROOT/'decompiled/roundtrip-candidates/ordinary-cycle-index-v5/manual-ordinary-index.json')
    prior=read(ROOT/'fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fifth-cycle/adapted-cycle-index/adapted-class-index.json')
    os_=set(ordinary['ordinary_entries']); ad_={r['entry'] for r in prior['classes']}
    manuals={r['entry'] for scope in manual['scopes'] for r in scope['results'] if r['status']=='MATCH'}
    assert len(os_)==192 and len(ad_)==41 and len(manuals)==3 and manuals<=os_ and not os_&ad_
    assert not set(entries)&(os_|ad_)
    save(EV/'baseline-dedup.json',dict(baseline_ordinary=192,baseline_adapted_excluding_ordinary=41,baseline_union=233,
        manual_ordinary_entries_checked=sorted(manuals),selected_entries=entries,ordinary_overlaps=[],adapted_overlaps=[],
        new_ordinary_match_entries=[],new_adapted_match_entries=entries,all_four_new=True,
        scoped_addition_only=dict(ordinary=192,adapted=45,union=237),other_concurrent_v6_work_not_aggregated=True))
    transformation=read(EV/'trial-01-frame-pruning.json')
    named={r['entry']:r for r in stages['named']['results']}; final={r['entry']:r for r in stages['pruned']['results']}
    assert sorted(c['entry'] for c in transformation['classes'])==entries
    for c in transformation['classes']:
        assert c['input_sha256']==named[c['entry']]['recompiled_sha256']
        assert c['output_sha256']==final[c['entry']]['recompiled_sha256']
        assert c['only_stackmap_attribute_bytes_and_lengths_changed'] and c['idempotent']
    diffs=[d for r in stages['named']['results'] for d in r['differences']]
    assert len(diffs)==3 and all(d['fact'].endswith('/Code/StackMapTable') for d in diffs)
    save(EV/'frame-preservation-proof.json',dict(report=pin(EV/'trial-01-frame-pruning.json'),
        differing_method_frame_facts=3,changed_frames=sum(c['changed_frames'] for c in transformation['classes']),
        pruned_slots=sum(c['pruned_slots'] for c in transformation['classes']),all_non_stackmap_bytes_preserved=True,
        idempotence=True,no_original_code_or_frames=True,no_frame_or_max_computation=True,classes=transformation['classes']))
    archive=OWN/'class-and-full-report-proof.zip'; members=read(EV/'proof-archive-members.json')
    prefix='fabric-mod/build/lifecycle-settings-v6-proof/'
    paths={'raw':'trial-01/raw/','restored':'trial-01/restoration/classes/','named':'trial-01/named/','pruned':'trial-01/pruned/'}
    archive_files={r['archive_entry']:r for r in members['files']}
    with zipfile.ZipFile(archive) as z:
        assert z.testzip() is None and len(z.namelist())==len(set(z.namelist()))
        assert set(z.namelist())==set(archive_files)
        for n,r in archive_files.items():
            assert not n.startswith('/') and ':' not in n and '..' not in n.split('/')
            assert hashlib.sha256(z.read(n)).hexdigest()==r['sha256']
        for stage,r in stages.items():
            for c in r['results']:
                assert hashlib.sha256(z.read(paths[stage]+c['entry'])).hexdigest()==c['recompiled_sha256']
            n='reports/'+Path(r['full_report']['path']).name
            assert hashlib.sha256(z.read(n)).hexdigest()==r['full_report']['sha256']
            full=json.loads(z.read(n)); narrow=dict(full); narrow.pop('original_only',None)
            stored={k:v for k,v in r.items() if k not in ('full_report','every_emitted_class_selected')}
            assert stored==narrow
        for c in read(EV/'helper-class-inventory.json'):
            n='helper-tool-classes/'+c['path'].removeprefix(prefix+'tools/')
            assert hashlib.sha256(z.read(n)).hexdigest()==c['sha256']
    commands=[]
    for p in sorted((EV/'commands').glob('*.json')):
        r=read(p); assert r['status']=='COMPLETED'
        for i in r['inputs']:assert sha(ROOT/i['path'])==i['sha256']
        commands.append(dict(receipt=pin(p),role=r['role'],exit_code=r['exit_code'],command=r['command']))
    counts=dict(Counter(c['role'] for c in commands))
    assert counts['target-source-compile']==1 and counts['strict-oracle']==4 and counts['helper-compile']==1
    assert len([c for c in commands if c['exit_code'] not in (0,1)])==1
    save(EV/'commands-index.json',dict(commands=commands,counts_by_role=counts,new_target_compiler_trials=1,
        maximum_new_target_compiler_trials=3,final_new_subset_compilations=0,maximum_final_new_subset_compilations=1,
        historical_compiler_oracle_transform_fixture_runs_replayed=0,
        snapshot_destination_rejection=dict(exit_code=2,receipt=pin(EV/'commands/trial-01-frame-snapshot.json'))))
    namespace=read(EV/'namespace-summary.json')
    assert namespace['allForwardInverseCanonicalIdentity'] and namespace['classEntries']==17432 and namespace['singleBitFlagChanges']==0
    with zipfile.ZipFile(OWN/'namespace-audit.zip') as z:
        assert z.testzip() is None and z.namelist()==['audit.jsonl']
        assert hashlib.sha256(z.read('audit.jsonl')).hexdigest()==namespace['auditSha256']
        audit=[json.loads(line) for line in z.read('audit.jsonl').splitlines()]
        transformed=[r for r in audit if r['status']=='TRANSFORMED']
        assert len(transformed)==17432 and all(r['forwardInverseCanonicalIdentity'] for r in transformed)
    bystage={stage:{r['entry']:r for r in report['results']} for stage,report in stages.items()}
    source_by_entry={r['source']['path'].removeprefix(rel(OWN)+'/sources/')[:-5]+'.class':r for r in read(EV/'source-provenance.json')}
    raw_inventory=read(EV/'trial-01-emitted.json')
    assert sorted(r['entry'] for r in raw_inventory['emitted'])==entries
    closure=[]
    for e in entries:
        src=source_by_entry[e]
        assert sha(ROOT/src['source']['path'])==src['source']['sha256']==sha(ROOT/src['raw']['path'])
        assert sha(ROOT/src['compiler_source']['path'])==src['compiler_source']['sha256']
        closure.append(dict(source=src['source'],compiler_source=src['compiler_source'],raw_source=src['raw'],
            emitted_entries=[e],all_emitted_entries_included=True,complete_source_unit_strict_match=True,
            original_sha256=final[e]['original_sha256'],
            stages=[dict(stage=stage,entry=e,status=bystage[stage][e]['status'],sha256=bystage[stage][e]['recompiled_sha256'],
                archive_entry=paths[stage]+e,report=pin(EV/('trial-01-'+stage+'-strict.json'))) for stage in stages]))
    save(EV/'source-unit-stage-bindings.json',dict(units=closure,complete_unit_count=4,total_target_classes_per_stage=4,
        target_class_observations=16,extra_nested_anonymous_synthetic_classfiles=0,synthetic_methods_retained=3,
        helper_binary_archive_prefix='helper-tool-classes/',helper_classes_are_targets_or_new_gains=False))
    save(EV/'build-artifact-inventory.json',dict(files=[pin(p) for p in sorted(BUILD.rglob('*')) if p.is_file()],
        durable_target_class_and_full_report_archive=pin(archive),compiler_namespace_view_is_dependency_only=True))
    failures=[dict(stage=stage,**r) for stage,report in stages.items() for r in report['results'] if r['status']!='MATCH']
    save(EV/'summary.json',dict(schema='lifecycle-settings-v6-summary-v1',classification='source-derived-adapted',
        new_ordinary_match_entries=[],new_adapted_match_entries=entries,new_ordinary_matches=0,new_adapted_matches=4,
        complete_passing_source_units=4,individual_only_match_identities=0,new_complete_selected_closure=True,
        ordinary_baseline=192,adapted_baseline=41,baseline_union=233,manual_ordinary_entries_checked=3,
        target_compiler_trials=1,final_subset_compilations=0,helper_compiler_invocations=1,strict_oracle_invocations=4,
        stages={s:dict(report=pin(EV/('trial-01-'+s+'-strict.json')),**{k:r[k] for k in ('selected','matched','mismatched','unresolved','original_missing','errors')}) for s,r in stages.items()},
        selected_nonmatch_observations=failures,final_selected_failures=[],proof_archive=pin(archive),
        source_unit_stage_bindings=pin(EV/'source-unit-stage-bindings.json'),commands_index=pin(EV/'commands-index.json'),
        protected_before=pin(EV/'protected-before.json'),new_target_classes_loaded=False,
        source_executable_edits=0,exact_import_rebindings=sum(len(r['changes']) for r in read(EV/'source-provenance.json')),
        synthetic_method_renames=2,changed_frames=5,pruned_slots=10,
        no_original_code_or_frame_grafting=True,no_stubs_downloads_or_metadata_stripping=True,
        no_native_or_client_runtime_proof=True,no_whole_client_proof=True,no_ordinary_manifest_created=True,
        failed_snapshot_destination_exit=2,historical_runs_replayed=0))
    print(json.dumps(dict(new_ordinary=0,new_adapted=4,whole_source_units=4,strict_stages=expected_counts,commands=counts,archive=pin(archive)),indent=2))

def seal():
    assert DOC.is_file() and (OWN/'RESULT.md').is_file() and not MANIFEST.exists()
    before=read(EV/'protected-before.json'); extra=read(EV/'protected-extra-before.json')
    pins=before['files']+extra['files']; current=[]
    assert len({p['path'] for p in pins})==len(pins)
    for r in pins:
        now=pin(ROOT/r['path']); assert now['sha256']==r['sha256'] and now['bytes']==r['bytes'],r['path']
        current.append(dict(path=r['path'],bytes=r['bytes'],before_sha256=r['sha256'],after_sha256=now['sha256'],unchanged=True))
    expected={p['path'] for p in before['files'] if any(p['path'].startswith(r+'/') for r in before['roots'])}
    actual={rel(p) for r in before['roots'] for p in (ROOT/r).rglob('*') if p.is_file()}
    assert expected==actual
    save(OWN/'protected-hashes.json',dict(all_unchanged=True,protected_file_count=len(current),files=current,
        sealed_prior_tree_membership_unchanged=True,original_jar_sha256=sha(ROOT/'lunar-original.jar'),
        strict_oracle_sha256=sha(ROOT/'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'),
        before_manifests=[pin(EV/'protected-before.json'),pin(EV/'protected-extra-before.json')]))
    inventory=OWN/'inventory.json'
    files=sorted([p for p in OWN.rglob('*') if p.is_file() and p!=inventory]+[DOC])
    save(inventory,dict(schema='lifecycle-settings-v6-terminal-inventory-v1',paths_relative_to='workspace-root',
        includes_every_durable_owned_artifact_except_itself=True,manifest_created=False,files=[pin(p) for p in files]))
    # Read-only after terminal write.
    r=read(inventory)
    for p in r['files']:assert sha(ROOT/p['path'])==p['sha256']
    assert {p['path'] for p in r['files']}=={rel(p) for p in OWN.rglob('*') if p.is_file() and p!=inventory}|{rel(DOC)}
    print(json.dumps(dict(inventory=pin(inventory),protected=pin(OWN/'protected-hashes.json'),summary=pin(EV/'summary.json'),
        doc=pin(DOC),result=pin(OWN/'RESULT.md'),archive=pin(OWN/'class-and-full-report-proof.zip'),
        protected_files=len(current),durable_files_excluding_terminal_inventory=len(files),new_ordinary=0,new_adapted=4,
        new_adapted_entries=read(EV/'summary.json')['new_adapted_match_entries']),indent=2))

if __name__=='__main__':{'collect':collect,'seal':seal}[sys.argv[1]]()
