"""Collect only saved v7 measurements; seal writes inventory last. No measurements replayed."""
from work import *
import difflib, shutil

def bundle():
    assert not (OWN/'class-and-full-report-proof.zip').exists()
    files=[]
    for p in sorted(BUILD.rglob('*.class')):
        files.append((p,p.relative_to(BUILD).as_posix()))
    for p in sorted(BUILD.glob('*-strict-full.json')): files.append((p,'full-reports/'+p.name))
    for p in (BUILD/'namespace').glob('*'):
        if p.is_file() and p.name!='view.jar': files.append((p,'compiler-namespace/'+p.name))
    target=OWN/'class-and-full-report-proof.zip'
    members=[]
    with zipfile.ZipFile(target,'x',compression=zipfile.ZIP_DEFLATED,compresslevel=9) as z:
        for p,n in files:
            z.write(p,n); members.append(dict(archive_entry=n,**pin(p)))
        selections=[read(OWN/(label+'-selection.json')) for label in ('trial-01','trial-02','trial-03')]
        entries=sorted({x['entry'] for s in selections for u in s['units'] for x in u['originals']})
        with zipfile.ZipFile(ROOT/'lunar-original.jar') as original:
            for e in entries:
                b=original.read(e); n='original-selected/'+e; z.writestr(n,b)
                members.append(dict(archive_entry=n,original_archive=pin(ROOT/'lunar-original.jar'),entry=e,sha256=hashlib.sha256(b).hexdigest(),bytes=len(b)))
    with zipfile.ZipFile(target) as z:
        assert len(z.namelist())==len(set(z.namelist()))==len(members)
        assert z.testzip() is None
        for m in members: assert hashlib.sha256(z.read(m['archive_entry'])).hexdigest()==m['sha256']
    save(EV/'proof-archive-members.json',dict(archive=pin(target),complete_checked_readback=True,members=members))
    # Retain the exact compiler namespace dependency as a safe ZIP, without regeneration.
    dst=OWN/'compiler-namespace-view.zip'; assert not dst.exists(); shutil.copyfile(BUILD/'namespace/view.jar',dst)
    assert sha(dst)==sha(BUILD/'namespace/view.jar')
    with zipfile.ZipFile(dst) as z:
        assert z.testzip() is None and len(z.namelist())==len(set(z.namelist()))
        assert len(z.namelist())==17432 and all(n.endswith('.class') for n in z.namelist())
    save(EV/'compiler-view-durable.json',dict(build_input=pin(BUILD/'namespace/view.jar'),durable_zip=pin(dst),byte_identical=True,class_entries=17432,dependency_only=True,counted_as_gains=False,complete_checked_readback=True))
    print('Archived',len(members),'proof members and exact 17432-entry dependency view')

def collect():
    assert not (EV/'summary.json').exists()
    ordinary_report=read(EV/'trial-01-raw-strict.json'); final_report=read(EV/'final-subset-named-strict.json')
    assert final_report['matched']==2 and final_report['mismatched']==final_report['unresolved']==0
    ordinary=[r for r in ordinary_report['results'] if r['status']=='MATCH']
    adapted=final_report['results']
    assert len(ordinary)==4
    frozen=read(ROOT/'decompiled/roundtrip-candidates/cycle-index-v6/class-index.json')
    accepted={x['entry'] for x in frozen['classes']}
    assert len(accepted)==330 and sum(x['pipeline']=='ordinary' for x in frozen['classes'])==204
    discovery=read(EV/'discovery.json'); holders=discovery['historical92_safe_superset']['entries']; assert len(holders)==92
    selected={x['entry'] for x in ordinary+adapted}
    assert len(selected)==6 and not selected&accepted and not selected&set(holders)
    with zipfile.ZipFile(ROOT/'lunar-original.jar') as original:
        hist=[dict(entry=e,sha256=hashlib.sha256(original.read(e)).hexdigest()) for e in holders]
    save(EV/'baseline-dedup.json',dict(frozen_index=pin(ROOT/'decompiled/roundtrip-candidates/cycle-index-v6/class-index.json'),ordinary=204,adapted=126,union=330,historical92=hist,new_entries=sorted(selected),ordinary_overlap=[],adapted_overlap=[],historical92_overlap=[],concurrent_v7_not_baseline=True))
    commands=[dict(receipt=pin(p),**read(p)) for p in sorted((EV/'commands').glob('*.json'))]
    assert all(r['status']=='COMPLETED' for r in commands)
    compilers=[r for r in commands if r['role']=='target-source-compiler']; assert len(compilers)==4
    assert sum(r['role']=='strict-oracle' for r in commands)==5
    save(EV/'commands-index.json',commands)
    units=[]
    for r in ordinary:
        u=next(u for u in read(OWN/'trial-01-selection.json')['units'] if u['owner']+'.class'==r['entry'])
        units.append(dict(owner=u['owner'],classification='ordinary-manual-command',source=u['source'],compiler=pin(EV/'commands/trial-01-target-compiler.json'),compiler_exit=0,original_entries=u['originals'],emitted_entries=[r['entry']],complete_source_unit=True,strict_result=r))
    for r in adapted:
        u=next(u for u in read(OWN/'final-subset-selection.json')['units'] if u['owner']+'.class'==r['entry'])
        src=OWN/'compiler-sources/trial-03'/(u['owner']+'.java')
        units.append(dict(owner=u['owner'],classification='source-derived-adapted-conservative-compiler-view',source=pin(src),raw_source=u['raw'],compiler=pin(EV/'commands/final-subset-target-compiler.json'),compiler_exit=0,original_entries=u['originals'],emitted_entries=[r['entry']],complete_source_unit=True,strict_result=r))
    stages=[]
    for label,path in [('trial-01-raw',BUILD/'trial-01/raw'),('trial-03-raw',BUILD/'trial-03/raw'),('final-subset-raw',BUILD/'final-subset/raw'),('final-subset-restored',BUILD/'final-subset/restored/classes'),('final-subset-named',BUILD/'final-subset/named')]:
        report=read(EV/(label+'-strict.json'))
        classes=[dict(entry=p.relative_to(path).as_posix(),**pin(p)) for p in sorted(path.rglob('*.class'))]
        assert sorted(r['entry'] for r in report['results'])==sorted(p['entry'] for p in classes)
        assert all(next(p['sha256'] for p in classes if p['entry']==r['entry'])==r['recompiled_sha256'] for r in report['results'])
        stages.append(dict(label=label,classes=classes,report=pin(EV/(label+'-strict.json')),counts={k:report[k] for k in ('selected','matched','mismatched','unresolved')},strict_exit=read(EV/'commands'/(label+'-strict.json'))['exit_code']))
    links=[]
    for a,b in [('trial-03-raw','final-subset-raw'),('final-subset-raw','final-subset-restored'),('final-subset-restored','final-subset-named')]:
        left=next(x for x in stages if x['label']==a); right=next(x for x in stages if x['label']==b)
        for old in left['classes']:
            new=next((x for x in right['classes'] if x['entry']==old['entry']),None)
            if new: links.append(dict(entry=old['entry'],input_stage=a,output_stage=b,input_sha256=old['sha256'],output_sha256=new['sha256'],byte_identical=old['sha256']==new['sha256']))
    failures=[]
    for label in ('trial-01','trial-02','trial-03','final-subset'):
        emitted=read(EV/(label+'-emitted.json'))
        report=read(EV/(label+'-raw-strict.json')) if (EV/(label+'-raw-strict.json')).exists() else None
        failures.append(dict(scope=label,compiler_exit=emitted['compiler_exit'],expected_entries=emitted['expected_original_closure'],emitted=emitted['emitted'],missing_outputs=sorted(set(emitted['expected_original_closure'])-{x['entry'] for x in emitted['emitted']}),complete_output_set=emitted['complete_output_set'],strict_report=report,qualification='Failed compiler: no emitted identity qualifies' if emitted['compiler_exit'] else 'Compiler successful; full source-unit results govern qualification.'))
    save(EV/'source-unit-stage-bindings.json',dict(accepted_units=units,stages=stages,byte_links=links,failed_and_raw_scopes=failures,emitted_class_observations=sum(len(s['classes']) for s in stages),all_emitted_classes_compared=True,selected_original_nested_sets_complete=True))
    # Exact source diffs, including every failed variant, are collected without compilation.
    patches=[]
    for label in ('trial-01','trial-02','trial-03'):
        sel=read(OWN/(label+'-selection.json'))
        for u in sel['units']:
            raw=ROOT/u['raw']['path']; actual=OWN/'compiler-sources'/label/(u['owner']+'.java')
            if not actual.exists(): actual=ROOT/u['source']['path']
            patches.extend(difflib.unified_diff(raw.read_text(encoding='utf-8').splitlines(True),actual.read_text(encoding='utf-8').splitlines(True),fromfile=rel(raw),tofile=rel(actual)))
    text(EV/'all-source-changes.patch',''.join(patches))
    prior=[]
    for name in ('lifecycle','lifecycle-v2','lifecycle-v3','lifecycle-v4','lifecycle-v5','lifecycle-settings-v6'):
        doc=ROOT/('fabric-mod/docs/deobfuscation/roundtrip/'+name+'.md')
        prior.append(dict(scope=name,document=pin(doc),read=True,compiler_replayed=False,oracle_replayed=False,transform_replayed=False,fixture_replayed=False))
    save(EV/'historical-carry-no-replay.json',dict(prior_dispositions=prior,excluded=['accepted subscriptions and v5 two settings units and v6 four lifecycle settings units','annotation-blocked subscription/controller','live Set/LinkedHashSet store frame','generic Coordinates','Record-only and type-annotation-only barriers','per-feature HUD module settings','storage/config-value package','event payloads'],carried_results_only=True,old_missing_configuration_audit_jsonl='Remains unavailable; neither reconstructed nor relabeled verified.'))
    save(EV/'authoring-and-discovery-incidents.json',dict(target_helper_wrapper_failures=[],read_only_shell_incidents=[dict(command="rg -l 'java.util.function.(Consumer|Supplier)|Subscription' decompiled/render-complete/raw/com/moonsworth/lunar/client/util --glob '*.java'",result='rg command unavailable; no scan performed, no writes'),dict(command='Get-Content decompiled/roundtrip-candidates/cycle-v7-coordination/launch-receipt.json -TotalCount 170',result='File absent; no receipt read or inferred; same read-only shell invocation exit 1'),dict(command='grep apollo-contracts-v6/work.py',result='Path absent, read-only lookup failed; no experiment')],all_actual_child_measurement_exits_retained=True,background_processes_started=0))
    save(EV/'summary.json',dict(schema='lifecycle-settings-v7-result',new_ordinary=4,new_adapted=2,new_complete_source_units=6,individual_only_from_incomplete_units=0,
        ordinary_entries=[x['entry'] for x in ordinary],adapted_entries=[x['entry'] for x in adapted],complete_passing_subset_entries=[x['entry'] for x in adapted],
        source_compiler_hypotheses=3,optional_complete_subset_compiles=1,helper_compiles=1,strict_calls=5,namespace_view_builds=1,inverse_type_restorations=1,synthetic_name_restorations=1,frame_pruning_calls=0,
        target_loading_or_execution=False,ordinary_coordinator_records_fabricated=False,ordinary_manifest_created=False,
        limitations=['Only unchanged resolved-class-structure-v1 selected structure; not original source text, JVM verification, runtime integration, behavior or end-to-end settings/save lifecycle.',
          'Four ordinary complete units qualify within successful trial01 compiler despite its category strict mismatch. All full-scope failures remain.',
          'Trial03 category MATCH came from failed compiler and is excluded; category is counted only from successful final subset.',
          'Final category and reactive label are conservatively adapted because of compile namespace view. Selected outputs contain no mapped type references; inverse stage changes both byte hashes through deterministic ASM reserialization, with canonical inverse/forward identity proved.',
          'No search of new dependency locations or native/client execution; genuine original/Guava/fastutil/Lombok dependencies only; ASM helper-only.',
          'Discovery unsupported-marker search is conservative triage, not a class attribute parser or alternative oracle.'],
        archive=pin(OWN/'class-and-full-report-proof.zip'),compiler_view=pin(OWN/'compiler-namespace-view.zip')))
    print('Collected: ordinary=4 adapted=2 complete_units=6; four target compiler calls, five strict calls')

def seal():
    assert not (OWN/'inventory.json').exists() and DOC.is_file() and (OWN/'RESULT.md').is_file()
    allpins={}
    for name in ('protected-before.json','protected-extra-before.json'):
        for p in read(EV/name)['files']: allpins[p['path']]=p
    after=[]
    for n,b in sorted(allpins.items()):
        actual=sha(ROOT/n)
        assert actual==b['sha256'],n
        after.append(dict(path=n,before_sha256=b['sha256'],after_sha256=actual,unchanged=True,bytes=b['bytes']))
    before=read(EV/'protected-before.json')
    membership=[]
    for r in before['roots']:
        expected={p['path'] for p in before['files'] if p['path'].startswith(r+'/')}
        actual={rel(p) for p in (ROOT/r).rglob('*') if p.is_file()}
        assert expected==actual,r
        membership.append(dict(root=r,files=len(actual),unchanged=True))
    save(OWN/'protected-hashes.json',dict(before_timing=before['timing'],before_at=before['at'],extra_timing=read(EV/'protected-extra-before.json')['timing'],after_at=now(),all_unchanged=True,files=after,protected_tree_membership=membership))
    # Independent readback of every retained ZIP, target stage hash and report binding.
    archive=read(EV/'proof-archive-members.json')
    with zipfile.ZipFile(ROOT/archive['archive']['path']) as z:
        assert z.testzip() is None
        for m in archive['members']: assert hashlib.sha256(z.read(m['archive_entry'])).hexdigest()==m['sha256']
    namespace=read(EV/'namespace-summary.json'); restoration=read(EV/'final-subset-restored-summary.json'); names=read(EV/'final-synthetic-name-audit.json')
    assert namespace['allForwardInverseCanonicalIdentity'] and namespace['classEntries']==17432
    assert restoration['allInverseForwardCanonicalIdentity'] and restoration['classEntries']==2
    assert names['allEmittedClassesRetained'] and names['mappingCount']==2
    save(EV/'terminal-validation.json',dict(at=now(),status='PASS',source_units=6,ordinary=4,adapted=2,all_protected_inputs_unchanged=True,all_zip_member_hashes_read_back=True,namespace_audit_pass=True,name_restoration_pass=True,no_target_loading_or_execution=True,no_background_tasks_started=True,all_child_invocations_completed=True,inventory_is_next_and_last_owned_write=True))
    files=[p for p in OWN.rglob('*') if p.is_file()]+[DOC]
    assert not any(p.suffix=='.class' for p in files),'Loose durable class forbidden'
    inv=dict(schema='lifecycle-settings-v7-terminal-inventory',excluded_only=rel(OWN/'inventory.json'),files=[pin(p) for p in sorted(files)])
    save(OWN/'inventory.json',inv)
    digest=sha(OWN/'inventory.json')
    # Read-only verification after terminal write.
    assert all(sha(ROOT/p['path'])==p['sha256'] for p in inv['files'])
    print(json.dumps(dict(new_ordinary=4,new_adapted=2,complete_units=6,artifacts=len(files),terminal_inventory=rel(OWN/'inventory.json'),terminal_sha256=digest,no_background_mutations=True)))

if __name__=='__main__': globals()[sys.argv[1]]()
