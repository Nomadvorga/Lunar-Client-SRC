"""Collect existing lifecycle-v4 evidence and seal it. No compiler/verifier execution."""
from pathlib import Path
import collections
import difflib
import hashlib
import json
import sys
import zipfile

OWN=Path(__file__).resolve().parent
ROOT=OWN.parents[2]
EV=OWN/'evidence'
BUILD=ROOT/'fabric-mod/build/deobfuscation/roundtrip-agent-lifecycle-v4'
DOC=ROOT/'fabric-mod/docs/deobfuscation/roundtrip/lifecycle-v4.md'
MANIFEST=ROOT/'fabric-mod/tools/deobfuscation/roundtrip-batches/lifecycle-v4.json'
OLD=ROOT/'decompiled/roundtrip-candidates/lifecycle-v3'
PKG='com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC'
SUB=PKG+'/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/OHICCRROROHOORIOHHOIHIHHIRCOHC.class'
CTRL=PKG+'/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.class'
ENTRIES=sorted([SUB,CTRL])
INVENTORY=EV/'SHA256-INVENTORY.json'

def load(p): return json.loads(p.read_text(encoding='utf-8'))

def sha(p):
    d=hashlib.sha256()
    with p.open('rb') as f:
        for b in iter(lambda:f.read(1024*1024),b''): d.update(b)
    return d.hexdigest()

def rel(p):
    p=p.resolve()
    return p.relative_to(ROOT).as_posix() if p.is_relative_to(ROOT) else p.as_posix()

def rec(p): return dict(path=rel(p),sha256=sha(p),bytes=p.stat().st_size)

def save(p,v):
    p.parent.mkdir(parents=True,exist_ok=True)
    with p.open('x',encoding='utf-8',newline='\n') as f: json.dump(v,f,indent=2);f.write('\n')

def pin(r):
    p=ROOT/r['path']
    assert p.is_file() and sha(p)==r['sha256'], 'Input drift: '+r['path']
    if 'bytes' in r: assert p.stat().st_size==r['bytes']

def classes(directory): return {p.relative_to(directory).as_posix():rec(p) for p in sorted(directory.rglob('*.class'))}

def protection():
    before=load(EV/'protected-before.json')
    for r in before['files']: pin(r)
    expected={r['path'] for r in before['files']}
    for root in before['roots']:
        actual={rel(p) for p in (ROOT/root).rglob('*') if p.is_file()}
        assert actual=={p for p in expected if p.startswith(root+'/')}, 'Prior input membership changed: '+root
    return dict(protected_files=len(before['files']),all_hashes_unchanged=True,prior_tree_membership_unchanged=True,
                baseline=rec(EV/'protected-before.json'),measurement_reexecution=False)

def collect():
    assert not INVENTORY.exists(), 'Already sealed'
    protect=protection()
    commands=[]
    for p in sorted(EV.rglob('*.json')):
        obj=load(p)
        if not isinstance(obj,dict) or 'command' not in obj: continue
        assert obj.get('status')=='COMPLETED',rel(p)
        for r in obj['inputs']: pin(r)
        commands.append(dict(receipt=rec(p),exit=obj['exit'],executable=obj['command'][0],entrypoint=obj['command'][1:]))
    compilations=[c for c in commands if c['receipt']['path'].endswith('/source-compile.json')]
    assert len(compilations)==3
    assert all(c['executable'].replace('\\','/').endswith('/jdk-17.0.19.10-hotspot/bin/javac.exe') for c in compilations)
    summaries=[]; stage_index=[]
    for folder in sorted((EV/'trials').iterdir()):
        summary=load(folder/'summary.json'); summaries.append(summary)
        out=BUILD/folder.name
        assert summary['trial']==folder.name
        generated=classes(out/'classes')
        assert len(generated)==summary['emitted']
        if summary['ordinary_source_only']:
            assert summary['compile_exit']==1 and generated=={} and summary['stages']=={}
            continue
        assert summary['compile_exit']==0 and sorted(generated)==ENTRIES
        for stage,subdir in [('raw','classes'),('restored','restored/classes'),('named','named'),('pruned','pruned')]:
            emitted=classes(out/subdir); assert sorted(emitted)==ENTRIES
            compact=load(folder/(stage+'-strict-result.json'))
            assert sorted(r['entry'] for r in compact['results'])==ENTRIES
            assert compact['selected']==2 and compact['matched']==0 and compact['unresolved']==2
            assert compact['mismatched']==compact['original_missing']==0 and not compact['selected_scope_matches']
            assert compact['policy']=='resolved-class-structure-v1' and compact['all_emitted_classes_verified']
            assert compact['original_jar_sha256']=='6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'
            pin(compact['full_build_report'])
            full=load(ROOT/compact['full_build_report']['path'])
            assert full['results']==compact['results']
            assert len(full['original_only'])==full['original_only_count']==17430
            for r in compact['results']:
                assert r['recompiled_sha256']==emitted[r['entry']]['sha256']
                assert r['reason']=='unsupported method attribute RuntimeInvisibleTypeAnnotations'
            diag=load(folder/(stage+'-complete-diagnostic.json'))
            assert diag['selected']==2 and diag['allDifferencesUnclipped']
            assert sorted(r['entry'] for r in diag['results'])==ENTRIES
            for r in diag['results']:
                assert r['recompiledSha256']==emitted[r['entry']]['sha256']
                assert r['allDifferenceCount']==len(r['allDifferences'])
            stage_index.append(dict(trial=folder.name,stage=stage,strict_report=rec(folder/(stage+'-strict-result.json')),
               diagnostic=rec(folder/(stage+'-complete-diagnostic.json')),all_emitted_entries=emitted,
               strict=dict(selected=2,matched=0,mismatched=0,unresolved=2,original_missing=0),
               diagnostic_differences={r['entry']:r['allDifferenceCount'] for r in diag['results']}))
        name_audit=load(folder/'names-audit.json')
        assert name_audit['mappingCount']==3 and name_audit['selected']==2 and name_audit['allEmittedClassesRetained']
        assert name_audit['originalReadByTransformer']==False and name_audit['codeFrameFlagsGrafted']==False
        assert all(r['candidateInverseSerializationEqual'] for r in name_audit['classes'])
        prune=load(folder/'prune-report.json')
        assert prune['status']=='PRUNED_PENDING_EXTERNAL_STRICT_GATE' and prune['protected_inputs_unchanged']
        assert prune['original_code_or_frames_consulted']==False and prune['target_class_loading_or_execution']==False
        assert sorted(c['entry'] for c in prune['classes'])==ENTRIES
        for c in prune['classes']:
            assert c['idempotent'] and c['only_stackmap_attribute_bytes_and_lengths_changed']
            assert classes(out/'named')[c['entry']]['sha256']==c['input_sha256']
            assert classes(out/'pruned')[c['entry']]['sha256']==c['output_sha256']
    assert [s['compile_exit'] for s in summaries]==[1,0,0]
    view=load(EV/'setup/namespace-summary.json')
    assert view['classEntries']==17432 and view['singleBitFlagChanges']==0 and view['allForwardInverseCanonicalIdentity']
    assert sha(BUILD/'namespace-view/view.jar')==view['viewJarSha256']
    assert sha(BUILD/'namespace-view/audit.jsonl')==view['auditSha256']
    aliases=load(OWN/'namespace-view.json')['aliases']; alias_owners={a['original'] for a in aliases}
    typed=0; selected=[]; audit_count=0
    with (BUILD/'namespace-view/audit.jsonl').open(encoding='utf-8') as f:
        for line in f:
            r=json.loads(line); audit_count+=1
            if r['status']!='TRANSFORMED': continue
            assert r['forwardInverseCanonicalIdentity'] and r['flagChanges']==[]
            typed+=int(r['typeMapVisits']>0)
            if r['inputEntry'][:-6] in alias_owners: selected.append(r)
    assert len(selected)==3
    save(EV/'namespace-selected-audit.json',dict(source_audit=rec(BUILD/'namespace-view/audit.jsonl'),
         all_physical_entries_audited=audit_count,type_reference_classes=typed,selected_alias_definitions=selected,
         classes_canonically_inverse_audited=17432,flag_changes=0,aliases=aliases))
    finalfolder=EV/'trials/03-view-callback-guards'
    finaldiag=load(finalfolder/'pruned-complete-diagnostic.json')
    remaining=[dict(entry=r['entry'],**d) for r in finaldiag['results'] for d in r['allDifferences']]
    assert len(remaining)==5
    assert all(x['fact'].endswith(('/invisibleTypeAnnotations','/invisibleAnnotations')) for x in remaining)
    olddiag=OLD/'evidence/trials/03-alias-bytecode-locals/restored-complete-asm-differences.json'
    old=load(olddiag)
    save(EV/'diagnostic-progress.json',dict(role='Diagnostic facts only; never a strict match',
        historical=dict(report=rec(olddiag),reexecuted=False,differences={r['entry']:r['allDifferenceCount'] for r in old['results']}),
        new_stages=stage_index,final_remaining_facts=remaining,final_instruction_fact_differences=0,
        final_frame_fact_differences=0,strict_match_gain=0,ordinary_source_only_match_gain=0))
    original_access={d['fact']:d['original'] for r in old['results'] if r['entry']==SUB for d in r['allDifferences']}
    name_audit=load(finalfolder/'names-audit.json')
    rules=[]
    for r in name_audit['rules']:
        key='method/'+r['newName']+r['descriptor']+'/access'
        assert int(original_access[key])==r['access']==0x1002
        rules.append(dict(mapping=r,original_access_evidence=dict(report=rec(olddiag),fact=key,value=original_access[key]),
            relation='Unique callback descriptor; registration bootstrap names and callback source preserved. Final diagnostic includes full bodies and frames and leaves only annotation differences.'))
    save(EV/'synthetic-name-provenance.json',dict(original_code_or_frames_given_to_transformer=False,
         candidate_only_transformer='RestoreSyntheticMethodNames',mapping=rec(finalfolder/'synthetic-names.tsv'),rules=rules))
    annotation=OLD/'evidence/annotation-blockers.json'
    save(EV/'annotation-blockers.json',dict(inherited_report=rec(annotation),inherited_not_reexecuted=True,
        inherited_data=load(annotation),final_remaining_facts=remaining,strict_oracle_unchanged=True,
        annotation_dependencies_replaced=False,type_annotations_stripped=False,
        narrative_correction='The saved v3 annotation-blockers.json and complete diagnostics identify three subscription method sections and one controller method section, rather than the four/two stated in v3 prose. Seven plus two individual Nullable type-annotation nodes; one additional missing TestOnly binary annotation.'))
    ordinary=load(MANIFEST)
    assert ordinary['sourceRoot']=='decompiled/roundtrip-candidates/lifecycle-v4/sources'
    for name in ordinary['sources']:
        assert (OWN/'sources'/name).read_bytes()==(EV/'trials/01-ordinary-child-guards/sources'/name).read_bytes()
    save(OWN/'adapted-selection.json',dict(schema='lifecycle-v4-adapted-source-selection-v1',
         ordinary_batch=False,sourceRoot=rel(OWN/'final-sources'),sources=ordinary['sources'],
         namespace_config=rec(OWN/'namespace-view.json'),source_import_rebinding='Exactly one native-contract import per source; exact inverse type remapping of every emitted class.',
         dependency_flags_changed=False,annotation_dependency_replacement=False,
         transforms=['CompilationNamespaceView restore','RestoreSyntheticMethodNames exact three mappings','PruneDeadFrameLocals uniform compact'],
         measured_trial='03-view-callback-guards',strict_outcome='UNRESOLVED',strict_matches=0))
    patch_text=[]
    for name in ordinary['sources']:
        before=OLD/'sources'/name; after=OWN/'final-sources'/name
        patch_text.extend(difflib.unified_diff(before.read_text().splitlines(True),after.read_text().splitlines(True),fromfile=rel(before),tofile=rel(after)))
    with (EV/'selected-source.patch').open('x',encoding='utf-8',newline='\n') as f:f.writelines(patch_text)
    save(EV/'commands-index.json',dict(completed_commands=commands,source_compilations=3,strict_oracle_invocations=8,
         prior_measurements_reexecuted=0,command_receipt_reuse_is_read_only=True))
    finalprune=load(finalfolder/'prune-report.json')
    save(EV/'summary.json',dict(schema='lifecycle-v4-final-summary-v1',source_experiments=3,source_experiment_limit=3,
        ordinary_source_only=dict(manifest=rec(MANIFEST),trial='01-ordinary-child-guards',compile_exit=1,diagnostics=7,emitted=0,match_gain=0),
        adapted=dict(selected_trial='03-view-callback-guards',emitted=2,all_nested_and_synthetic_class_entries_included=True,
            strict_selected=2,strict_matched=0,strict_mismatched=0,strict_unresolved=2,strict_original_missing=0,
            strict_reason='unsupported method attribute RuntimeInvisibleTypeAnnotations',strict_match_gain=0,
            synthetic_names_restored=3,changed_frames=sum(c['changed_frames'] for c in finalprune['classes']),
            pruned_slots=sum(c['pruned_slots'] for c in finalprune['classes']),
            diagnostic_remaining_facts=5,diagnostic_instruction_differences=0,diagnostic_frame_differences=0),
        protection=protect,compiler=rec(Path('C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javac.exe')),
        tools_launcher=rec(Path('C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe')),
        original_jar=rec(ROOT/'lunar-original.jar'),unchanged_oracle=rec(ROOT/'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'),
        no_git=True,no_network=True,no_gradle=True,no_nested_agents=True,no_target_loading_or_execution=True,
        original_code_or_frames_grafted=False,annotation_dependencies_replaced=False,strict_parser_modified=False,
        full_jvm_verification=False,runtime_equivalence_proven=False,source_identity_proven=False))
    save(EV/'build-artifact-inventory.json',dict(root=rel(BUILD),files=[rec(p) for p in sorted(BUILD.rglob('*')) if p.is_file()]))
    print(json.dumps(dict(status='COLLECTED_EXISTING_MEASUREMENTS',source_experiments=3,new_strict_matches=0,
         remaining_annotation_facts=5,protected_old_files=protect['protected_files'],changed_frames=36,pruned_slots=86)))

def seal():
    assert not INVENTORY.exists(), 'Already sealed: refuse subsequent writes'
    assert DOC.is_file() and MANIFEST.is_file()
    protection()
    summary=load(EV/'summary.json')
    assert summary['source_experiments']==3 and summary['adapted']['strict_matched']==0
    for r in load(EV/'build-artifact-inventory.json')['files']: pin(r)
    for c in load(EV/'commands-index.json')['completed_commands']:
        pin(c['receipt'])
        for r in load(ROOT/c['receipt']['path'])['inputs']:pin(r)
    authored=sorted({p for p in OWN.rglob('*') if p.is_file()}|{DOC,MANIFEST})
    assert INVENTORY not in authored
    assert all(p.suffix not in ('.class','.jar','.pyc') for p in authored)
    inventory=dict(schema='lifecycle-v4-sealed-sha256-inventory-v1',status='SEALED',
         scope=[rel(OWN)+'/**',rel(DOC),rel(MANIFEST)],self_excluded=rel(INVENTORY),
         final_step='This inventory is the last file written. No files may be changed after this seal.',
         authored_files=len(authored),files=[rec(p) for p in authored],
         protected_old_inputs=rec(EV/'protected-before.json'),protection='All protected old input hashes and prior tree membership rechecked immediately before sealing.',
         build_outputs_inventory=rec(EV/'build-artifact-inventory.json'),strict_match_gain=0)
    save(INVENTORY,inventory)
    print(json.dumps(dict(status='SEALED',inventory=rel(INVENTORY),sha256=sha(INVENTORY),files=len(authored))))

if __name__=='__main__':
    if sys.argv[1:]==['collect']:collect()
    elif sys.argv[1:]==['seal']:seal()
    else:raise SystemExit('collect | seal (neither command runs compiler, transforms or verifier)')
