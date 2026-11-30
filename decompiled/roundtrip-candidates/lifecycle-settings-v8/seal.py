"""Read saved measurements, validate all retained bytes, then seal once. No trials."""
from work import *
from collections import Counter
import re

def allzip(p):
    with zipfile.ZipFile(p) as z:
        names=z.namelist()
        assert len(names)==len(set(n.casefold() for n in names))
        assert all(not n.startswith(('/', '\\')) and '..' not in n.split('/') for n in names)
        assert z.testzip() is None
        return {n:dict(sha256=hashlib.sha256(z.read(n)).hexdigest(),bytes=len(z.read(n))) for n in names}

def collect():
    final=read(EV/'trial-03-compact-strict-full.json')
    assert final['selected']==final['matched']==6 and final['mismatched']==final['original_missing']==final['unresolved']==0
    assert not final['errors'] and final['selected_scope_matches']
    selection=read(OWN/'trial-03-selection.json')
    bridges=read(EV/'trial-03-native-identifier-bridges.json')['units']
    entries={r['entry']:r for r in final['results']}
    baseline=read(ROOT/'decompiled/roundtrip-candidates/cycle-index-v7/class-index.json')
    frozen={r['entry'] for r in baseline['classes']}
    assert len(frozen)==449 and not frozen&entries.keys()
    commands=[dict(receipt=pin(p),**read(p)) for p in sorted((EV/'commands').glob('*.json'))]
    counts=Counter(r['role'] for r in commands)
    assert counts['target-source-compiler']==3 and counts['strict-oracle']==5
    assert all(c['status']=='COMPLETED' and type(c['exit_code']) is int for c in commands)
    save(EV/'commands-index.json',dict(commands=commands,counts=dict(counts),total=len(commands),no_background_commands=True))
    archives={}
    build_bindings={}
    for p in sorted((OWN/'archives').glob('*.zip')):
        members=allzip(p); archives[rel(p)]=dict(**pin(p),members=members,fully_readback_verified=True)
    for p in sorted(EV.glob('*-archive.json')):
        receipt=read(p); archive=ROOT/receipt['archive']['path']; assert sha(archive)==receipt['archive']['sha256']
        members=archives[rel(archive)]['members']
        for r in receipt['files']:
            assert members[r['entry']]['sha256']==r['sha256']
            assert sha(ROOT/r['path'])==r['sha256']
            build_bindings[r['path']]=dict(kind='exact-durable-archive-member',archive=rel(archive),member=r['entry'],sha256=r['sha256'])
    for leaf in ('frame-input.tsv','frame-audit.json'):
        p=BUILD/'trial-03'/leaf; durable=EV/('trial-03-'+leaf)
        assert p.read_bytes()==durable.read_bytes()
        build_bindings[rel(p)]=dict(kind='exact-durable-file-copy',durable_path=rel(durable),sha256=sha(p))
    buildfiles={rel(p):p for p in BUILD.rglob('*') if p.is_file()}
    assert set(buildfiles)==set(build_bindings), sorted(set(buildfiles)^set(build_bindings))
    save(EV/'ephemeral-build-preservation.json',dict(build_root=rel(BUILD),all_build_files_preserved=True,files=[dict(path=k,**build_bindings[k]) for k in sorted(build_bindings)]))
    save(EV/'archive-readback.json',dict(at=now(),archives=archives))
    stages=[]
    for label in ('trial-02-raw','trial-02-restored','trial-03-raw','trial-03-restored','trial-03-compact'):
        p=EV/(label+'-strict-full.json'); r=read(p)
        stages.append(dict(stage=label,full_report=pin(p),**{k:r[k] for k in ('selected','matched','mismatched','original_missing','unresolved','errors','limits')}))
    frame=read(EV/'trial-03-frame-audit.json'); assert len(frame['classes'])==6
    assert all(r['idempotent'] and r['only_stackmap_attribute_bytes_and_lengths_changed'] for r in frame['classes'])
    with zipfile.ZipFile(OWN/'archives/trial-03-restored-full.zip') as z:
        inverse=[json.loads(s) for s in z.read('audit.jsonl').decode('utf-8').splitlines()]
    save(EV/'final-inverse-per-class-audit.json',dict(source_archive=pin(OWN/'archives/trial-03-restored-full.zip'),classes=inverse))
    units=[]
    rawreceipts={lab:read(EV/(lab+'-emitted.json')) for lab in ('trial-01','trial-02','trial-03')}
    for u,b in zip(selection['units'],bridges):
        assert u['owner']==b['owner']
        assert len(u['original_closure'])==1
        e=u['original_closure'][0]['entry']; result=entries[e]
        assert result['original_sha256']==u['original_closure'][0]['sha256']
        with zipfile.ZipFile(OWN/'archives/trial-03-compact-full.zip') as z: candidate_sha=hashlib.sha256(z.read(e)).hexdigest()
        assert candidate_sha==result['recompiled_sha256']
        stage_refs=[]
        for label,archive,member in [
            ('trial-02-raw','trial-02-raw-classes.zip',b['emitted_owner']+'.class'),
            ('trial-02-restored','trial-02-restored-full.zip','classes/'+e),
            ('trial-03-raw','trial-03-raw-classes.zip',b['emitted_owner']+'.class'),
            ('trial-03-restored','trial-03-restored-full.zip','classes/'+e),
            ('trial-03-compact','trial-03-compact-full.zip',e),
        ]:
            a=OWN/'archives'/archive
            with zipfile.ZipFile(a) as z: h=hashlib.sha256(z.read(member)).hexdigest()
            rr=read(EV/(label+'-strict-full.json'))
            lookup=b['emitted_owner']+'.class' if label.endswith('-raw') else e
            sr=next(v for v in rr['results'] if v['entry']==lookup)
            assert sr['recompiled_sha256']==h
            stage_refs.append(dict(stage=label,archive=rel(a),member=member,sha256=h,status=sr['status'],strict_report=rel(EV/(label+'-strict-full.json'))))
        units.append(dict(owner=u['owner'],original_closure=u['original_closure'],raw_source=u['raw'],selected_native_source=b['source'],compiler_input=b['compiler_input'],identifier_bridge=b,
            compiler_receipt=pin(EV/'commands/trial-03-target-compiler.json'),compiler_exit=0,full_source_closure_emitted=True,
            classification='source-derived-adapted',complete=True,mixed=False,partial=False,ordinary=False,adapted=True,
            final_entry=e,final_sha256=candidate_sha,stages=stage_refs,
            frame_transform=next(r for r in frame['classes'] if r['entry']==e)))
    save(EV/'source-unit-stage-bindings.json',dict(policy='Each complete source owner emits its entire original closure; all stage bytes and strict results are bound, including no-op frame stages.',units=units))
    prior_roots=['lifecycle','lifecycle-v2','lifecycle-v3','lifecycle-v4','lifecycle-v5','lifecycle-settings-v6','lifecycle-settings-v7']
    selected_owners={u['owner'] for u in units}; historical=[]
    for root in prior_roots:
        for p in (ROOT/'decompiled/roundtrip-candidates'/root).rglob('*.java'):
            s=p.read_text(encoding='utf-8-sig',errors='replace')
            m=re.search(r'^package\s+([\w.]+)\s*;',s,re.M)
            if m:
                owner=m.group(1).replace('.','/')+'/'+p.stem
                if owner in selected_owners: historical.append(dict(owner=owner,source=pin(p)))
    assert not historical
    with zipfile.ZipFile(ROOT/'lunar-original.jar') as z:
        excluded=sorted(n for n in z.namelist() if n.startswith('com/lunarclient/apollo/mods/impl/') and n.endswith('.class'))
    assert not set(excluded)&entries.keys()
    save(EV/'baseline-dedup.json',dict(frozen_commit='f6236bd3d781cfab851946397d3eccfc41320677',frozen_index=pin(ROOT/'decompiled/roundtrip-candidates/cycle-index-v7/class-index.json'),
        frozen_ordinary=251,frozen_adapted_excluding_ordinary=198,frozen_union=449,selected_entries=sorted(entries),frozen_overlap=[],prior_lifecycle_target_source_overlap=historical,
        historical_holder_exclusion=dict(stated_baseline_holders=92,method='Conservative entire original prefix exclusion; do not count any prefix entry',prefix='com/lunarclient/apollo/mods/impl/',original_prefix_class_count=len(excluded),overlap=[]),concurrent_v8_additions_excluded=True))
    native_versions={}
    for base in ('sources','recovered-sources'):
        for p in (OWN/base).rglob('*.java'):
            owner='/'.join(p.parts[p.parts.index(base)+2:])[:-5]
            native_versions[(owner,sha(p))]=rel(p)
    summary=dict(assignment_date='2026-11-30',actual_measurement_utc_dates=sorted({c['started'][:10] for c in commands}),
        clock_note='Assignment date is 2026-11-30. Host receipt UTC clock reads 2026-11-29; actual recorded timestamps are retained without rewriting.',
        new_ordinary=0,new_adapted=6,new_distinct_main_jar_identities=6,new_complete_passing_source_units=6,new_mixed_units=0,new_partial_units=0,individual_only_gains=0,
        newly_accepted_source_byte_versions=6,attempted_distinct_native_source_byte_versions=len(native_versions),attempted_lexical_units=6,
        compiler_hypotheses_used=3,optional_passing_subset_compilations=0,target_compiler_invocations=3,helper_compiler_invocations=1,
        child_invocations=len(commands),invocation_roles=dict(counts),selected_entries=sorted(entries),stages=stages,
        failed_full_compile=dict(label='trial-01',exit=1,emitted=0,compiler_errors=16,not_a_successful_compilation=True),
        completed_full_compiles=['trial-02','trial-03'],final_scope_all_six_pass=True,
        frame_changes=dict(changed_classes=sum(r['input_sha256']!=r['output_sha256'] for r in frame['classes']),changed_frames=sum(r['changed_frames'] for r in frame['classes']),pruned_slots=sum(r['pruned_slots'] for r in frame['classes']),no_op_classes=sum(r['input_sha256']==r['output_sha256'] for r in frame['classes'])),
        limitations=final['limits']+['Six support contracts; no concrete lifecycle-controller implementation, end-to-end settings/save behavior, JVM verification or source-text identity is claimed.'],
        no_background_mutations=True)
    assert summary['attempted_distinct_native_source_byte_versions']==8
    save(EV/'summary.json',summary)
    save(EV/'bootstrap-and-read-limitations.json',dict(
        coordination_read='All 140 coordination README lines read first. This instruction read preceded its initial hash and is explicitly not retroactively protected.',
        bootstrap_shells=[
            dict(role='Create own evidence root; hash original/oracle/index/coordination and all listed sealed input trees; locate Python/JDKs; list root/decompiled directories',exit_code=0),
            dict(role='Hash raw P/Q trees and genuine local dependency/JDK/helper inputs before source discovery and all compiler/tool experiments; query actual Python runtime',exit_code=0),
        ],
        failed_read_only_lookups=[dict(path='decompiled/roundtrip-candidates/lifecycle-v2/RESULT.md',result='File not found; no write or compiler invocation')],
        discovery_scope='Initial P-tree package declaration/marker scan was broader than final target neighborhood; only six Q/OOCO... contracts selected. No cross-assignment source edit or trial.',
        discovery_console='Large console projection automatically truncated; complete discovery.json remains durable. No saved compiler/tool output was recovered by replay.',
        runtime_pin='Actual Python interpreter pinned before discovery body and experiments, after an earlier bootstrap version query. Python/pwsh launchers are separately late/current-only observations.',
        no_git=True,no_delegation=True,no_download=True,no_target_class_execution=True,no_old_or_shared_writes=True))
    print(json.dumps(summary,indent=2))

def protect_final():
    observations=[]
    for p in sorted(EV.glob('protected-before-*.json')):
        r=read(p)
        for row in r.get('records',r.get('files',[])):
            observations.append(dict(receipt=rel(p),receipt_sha256=sha(p),observation=row,receipt_timing=r.get('timing')))
    groups={}
    for r in observations:
        o=r['observation']; p=(ROOT/o['path']).resolve(); key=str(p).casefold()
        groups.setdefault(key,dict(path=rel(p),resolved_path=str(p),observations=[]))['observations'].append(r)
    pairs=[]
    for g in groups.values():
        expected={r['observation']['sha256'] for r in g['observations']}; assert len(expected)==1, g['path']
        p=ROOT/g['path']; after=pin(p); before=next(iter(expected)); assert after['sha256']==before,g['path']
        pairs.append(dict(**g,before_sha256=before,after_sha256=after['sha256'],after_observed_at=now(),unchanged=True))
    roots=['lifecycle','lifecycle-v2','lifecycle-v3','lifecycle-v4','lifecycle-v5','lifecycle-settings-v6','lifecycle-settings-v7','compiler-namespace-view','dependency-inputs-v5']
    membership=[]
    for n in roots:
        root=ROOT/'decompiled/roundtrip-candidates'/n
        before={g['path'].casefold() for g in groups.values() if (ROOT/g['path']).is_relative_to(root)}
        after={rel(p).casefold() for p in root.rglob('*') if p.is_file()}
        assert before==after,n
        membership.append(dict(root=rel(root),before_count=len(before),after_count=len(after),unchanged=True))
    late=[]
    for exe in ('py','pwsh'):
        p=shutil.which(exe)
        if p:
            try: late.append(dict(**pin(p),observed_at=now(),role='after-only current environment observation; no before-execution guarantee'))
            except OSError as e:
                late.append(dict(path=str(Path(p)),observed_at=now(),role='after-only unhashable launcher alias; no before-execution guarantee',sha256=None,error=repr(e)))
    save(OWN/'protected-hashes.json',dict(schema='protected-input-hashes-v8',at=now(),
        timing_disclosures=read(EV/'bootstrap-and-read-limitations.json'),observation_count=len(observations),unique_resolved_windows_paths=len(groups),
        conflicting_alias_expectations=[],consistent_case_slash_aliases_grouped=True,before_after_pairs=sorted(pairs,key=lambda x:x['path'].casefold()),
        sealed_tree_membership=membership,after_only_observations=late,all_genuine_before_after_pairs_unchanged=True))
    print('protected observations',len(observations),'unique paths',len(groups),'late',len(late))

def seal():
    assert (OWN/'RESULT.md').is_file() and DOC.is_file() and (OWN/'protected-hashes.json').is_file()
    assert (OWN/'RESULT.md').read_bytes()==DOC.read_bytes()
    inventory=OWN/'inventory.json'; assert not inventory.exists()
    paths=sorted({p for p in OWN.rglob('*') if p.is_file()}|{DOC})
    assert not any(p.suffix=='.class' for p in paths)
    folded={}; rows=[]
    for p in paths:
        key=str(p.resolve()).casefold(); assert key not in folded; folded[key]=p
        rows.append(pin(p))
    save(inventory,dict(schema='terminal-durable-inventory-v8',sealed_at=now(),assignment='original-cycle-eight-agent7-of15',
        scope=rel(OWN),matching_document=rel(DOC),self_excluded=True,all_other_durable_owned_files_included=True,no_background_mutations=True,
        files=rows))
    back=read(inventory); assert len(back['files'])==len(rows)
    for r in back['files']: assert sha(ROOT/r['path'])==r['sha256']
    assert {rel(p) for p in OWN.rglob('*') if p.is_file() and p!=inventory}|{rel(DOC)}=={r['path'] for r in rows}
    print(json.dumps(dict(inventory=pin(inventory),durable_artifacts=len(rows),new_ordinary=0,new_adapted=6,complete_units=6,mixed_units=0,partial_units=0,no_background_mutations=True),indent=2))

if __name__=='__main__': globals()[sys.argv[1]]()
