"""Read completed receipts, check ownership/input pins, and write compact evidence."""
from collections import Counter
from pathlib import Path
import difflib
import hashlib
import json
import runpy
import sys
import zipfile

M = runpy.run_path(str(Path(__file__).with_name('reproduce.py')))
ROOT, OWN, BUILD = (M[x] for x in ('ROOT', 'OWN', 'BUILD'))
SCOPE, CONTROLLER, CONTRACT, ALIAS = (M[x] for x in ('SCOPE', 'CONTROLLER', 'CONTRACT', 'ALIAS'))
save, record, sha = (M[x] for x in ('save', 'record', 'sha'))
EVIDENCE = OWN / 'evidence'

def load(p): return json.loads(p.read_text(encoding='utf-8'))

def main():
    inputs=load(EVIDENCE/'setup/inputs.json')
    for r in inputs['dependencies']+inputs['tools']:
        assert sha(ROOT/r['path'])==r['sha256'],r['path']
    for r in inputs['asm_helper_only']:
        assert sha(ROOT/r['copy'])==r['sha256'],r['copy']
    source_records=[]
    with zipfile.ZipFile(ROOT/'lunar-original.jar') as jar:
        for name in (SCOPE,CONTROLLER):
            current=OWN/'sources'/name;baseline=OWN/'baselines/v2'/name;raw=ROOT/'decompiled/render-complete/raw'/name
            entry=name[:-5]+'.class';original=jar.read(entry)
            source_records.append(dict(source=record(current),v2_baseline=record(baseline),raw=record(raw),
                v2_source=record(M['PREV']/'sources'/name),
                diff_from_v2=''.join(difflib.unified_diff(baseline.read_text().splitlines(True),current.read_text().splitlines(True),fromfile='v2/'+name,tofile='v3/'+name)),
                diff_from_raw=''.join(difflib.unified_diff(raw.read_text().splitlines(True),current.read_text().splitlines(True),fromfile='CFR-raw/'+name,tofile='v3/'+name)),
                original_class=dict(entry=entry,sha256=hashlib.sha256(original).hexdigest(),major_version=int.from_bytes(original[6:8],'big'))))
            assert baseline.read_bytes()==(M['PREV']/'sources'/name).read_bytes()
    save(EVIDENCE/'source-provenance.json',source_records)
    for r in load(EVIDENCE/'setup/provenance.json'):
        if 'previous' in r:assert sha(ROOT/r['previous']['path'])==r['previous']['sha256']
    history=[]
    for folder in sorted((EVIDENCE/'trials').iterdir()):
        if not folder.is_dir():continue
        result=load(folder/'summary.json');receipt=load(folder/'source-compile.json')
        assert result['compile_exit']==receipt['exit']
        for kind in ('raw','restored'):
            classes=BUILD/folder.name/(kind+'-classes')
            if not classes.exists():continue
            files=sorted(classes.rglob('*.class'))
            if not files:continue
            strict=load(folder/(kind+'-strict.json'))
            entries=sorted(x.relative_to(classes).as_posix() for x in files)
            assert entries==sorted(r['entry'] for r in strict['results'])
            assert strict['selected']==len(files) and strict['every_emitted_class_verified']
            for r in strict['results']:assert sha(classes/r['entry'])==r['recompiled_sha256']
            assert strict['policy']=='resolved-class-structure-v1'
        history.append(result)
    assert len(history)==3 and len(list((EVIDENCE/'trials').glob('*/source-compile.json')))==3
    assert history[0]['compile_exit']==1 and not history[0]['emitted']
    assert all(x['compile_exit']==0 and len(x['emitted'])==2 for x in history[1:])
    save(EVIDENCE/'probe-summary.json',history)
    view=load(BUILD/'view-evidence/summary.json')
    assert view['allInverseNormalizedIdentity'] and view['classEntries']==17432 and not view['flagsChanged']
    view['full_inverse_audit_build_artifact']=record(BUILD/'view-evidence/view-classes.jsonl')
    save(EVIDENCE/'compiler-view.json',view)
    before=load(EVIDENCE/'trials/02-alias-subscription-controller/restored-complete-asm-differences.json')
    after=load(EVIDENCE/'trials/03-alias-bytecode-locals/restored-complete-asm-differences.json')
    old={x['fact'] for x in before['results'][0]['allDifferences']};new={x['fact'] for x in after['results'][0]['allDifferences']}
    resolved=sorted(old-new)
    assert len(resolved)==2 and resolved[0].endswith('/instructions') and resolved[1].endswith('/maxLocals') and not new-old
    common=[x for x in after['results'][0]['allDifferences'] if x['original'] is not None and x['recompiled'] is not None]
    differences_by_kind=dict(Counter(x['fact'].rsplit('/',1)[-1] for x in common))
    javap=load(EVIDENCE/'setup/javap-subscription.json')['log']
    anchor='  public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.RRHICHRIRRRCORIIIOICHIOIROCCRO, boolean,'
    start=javap.index(anchor);end=javap.index('\n  private boolean',start)
    save(EVIDENCE/'local-repair-proof.json',dict(original_javap_command=record(EVIDENCE/'setup/javap-subscription.json'),original_method=javap[start:end],
         source=record(OWN/'sources'/SCOPE),edits=['Remove unused duplicate boolean bl5 and declare bl2 only at its actual computation, restoring original local slots 5,6,7.','Spell the child-controller condition as if (controller != null) { call; }, matching original ifnull-to-loop-backedge at PCs 145-162.'],
         newly_identical_diagnostic_facts=resolved,original_maxLocals=11,new_maxLocals=11,strict_certificate=False,
         before_complete_diagnostic_facts=record(EVIDENCE/'trials/02-alias-subscription-controller/restored-complete-asm-differences.json'),
         after_complete_diagnostic_facts=record(EVIDENCE/'trials/03-alias-bytecode-locals/restored-complete-asm-differences.json')))
    annotation_proof={}
    with zipfile.ZipFile(ROOT/'lunar-original.jar') as jar:
        for simple in ('Nullable','TestOnly'):
            entry='org/jetbrains/annotations/'+simple+'.class'
            annotation_proof[simple]=dict(entry=entry,sha256=hashlib.sha256(jar.read(entry)).hexdigest(),javap=record(EVIDENCE/'setup'/('javap-annotation-'+simple+'.json')))
    save(EVIDENCE/'annotation-blockers.json',dict(unchanged_strict_result='UNRESOLVED: unsupported method attribute RuntimeInvisibleTypeAnnotations',
         original_subscription_type_annotation_sections=javap.count('RuntimeInvisibleTypeAnnotations:'),
         original_controller_type_annotation_sections=load(EVIDENCE/'setup/javap-controller.json')['log'].count('RuntimeInvisibleTypeAnnotations:'),
         actual_original_jar_dependencies=annotation_proof,
         Nullable='Bundled annotation has CLASS retention but its Target excludes TYPE_USE, so javac17 omits the original method type annotations.',
         TestOnly='Bundled annotation has SOURCE retention, so javac17 omits the original controller TestOnly binary annotation.',
         no_annotation_dependency_replacement=True))
    strict=load(EVIDENCE/'trials/03-alias-bytecode-locals/restored-strict.json')
    assert strict['selected']==2 and strict['unresolved']==2 and strict['matched']==0
    summary=dict(status='CORE_IMPLEMENTATION_COMPILED_STRICT_UNRESOLVED',source_trials=3,source_trial_limit=5,
         new_core_implementations_compiled=1,new_controller_contracts_compiled=1,new_strict_class_matches=0,v2_six_matches_recounted=0,
         new_implementation=SCOPE[:-5]+'.class',new_controller_contract=CONTROLLER[:-5]+'.class',
         ordinary_manifest=record(ROOT/'fabric-mod/tools/deobfuscation/roundtrip-batches/lifecycle-v3.json'),ordinary_result='COMPILE_FAILED: one required type/package collision',
         final_raw_strict=record(EVIDENCE/'trials/03-alias-bytecode-locals/raw-strict.json'),final_restored_strict=record(EVIDENCE/'trials/03-alias-bytecode-locals/restored-strict.json'),
         final_strict_counts={key:strict[key] for key in ('selected','matched','mismatched','unresolved','original_missing','selected_scope_matches')},
         restored_class_hashes=[dict(entry=r['entry'],sha256=r['recompiledSha256']) for r in after['results']],
         diagnostic_only=dict(subscription_different_facts_before=before['results'][0]['allDifferenceCount'],subscription_different_facts_after=after['results'][0]['allDifferenceCount'],controller_different_facts=after['results'][1]['allDifferenceCount'],subscription_common_method_difference_categories=differences_by_kind,newly_identical_facts=resolved,all_difference_values_saved_unclipped=True,method_names_aligned_or_renamed=False),
         minimal_blockers=['Ordinary javac cannot bind both the required native contract class and its identically named package.','The unchanged strict parser rejects type annotations already present in BOTH original selected classes.','Actual bundled Nullable/TestOnly annotation declarations cannot reproduce the original binary annotation metadata.','Further exact source fidelity remains blocked by nine common-method frame facts, two other control-flow instruction facts, command-registration bootstrap handles and three obfuscated synthetic lambda names.'],
         target_dependencies=[dict(path=r['path'],sha256=r['sha256']) for r in inputs['dependencies']],helper_dependencies=inputs['asm_helper_only'],
         limits=['No strict equivalence certificate for either selected class.','ASM facts and javap diffs are diagnostic supplements only; the strict decision is unchanged.','Alias view is compiler-only; all emitted raw and inverse-restored classes were strictly checked, including every potential nested output. No nested classfiles were emitted.','No original code/frame grafting, generated member renaming or flag restoration was performed.','NativeModuleBase was not recompiled. Its inherited 64-error full-batch report is preserved, not rerun.','No client execution, runtime/behavioral/whole-JAR parity, Gradle, network, git, nested agents, stubs or edits outside assigned outputs.'],
         reproducible_command='& .\\decompiled\\roundtrip-candidates\\lifecycle-v3\\reproduce.ps1 -Run fresh-label',
         shared_tools_and_original_hashes_unchanged=True,prior_v2_provenance_hashes_unchanged=True)
    save(EVIDENCE/'summary.json',summary)
    save(OWN/'alias-experiment/manifest.json',dict(schema='compiler-view-roundtrip-experiment-v1',id='lifecycle-v3-compiler-alias',
         sourceRoot=M['rel'](OWN/'sources'),sources=[SCOPE,CONTROLLER],release=17,compiler='actual javac 17.0.19 in JDK17 worker',launcher='Java21 helper and strict verifier',
         classpath=[r['path'] for r in inputs['dependencies']],hiddenClasspathClasses=M['HIDDEN'],bijection={CONTRACT:ALIAS},
         compilerOnlyDependencyView=True,generatedRestoration='Exact inverse type binding only',strictVerifier=record(M['ORACLE']),
         result='selected=2 matched=0 mismatched=0 unresolved=2',ordinaryManifestKeptSeparate=True))
    save(EVIDENCE/'build-artifact-inventory.json',[record(p) for p in sorted(BUILD.rglob('*')) if p.is_file()])
    inventory=EVIDENCE/'artifact-inventory.json'
    files=[p for p in sorted(OWN.rglob('*')) if p.is_file() and p!=inventory]
    files += [ROOT/'fabric-mod/tools/deobfuscation/roundtrip-batches/lifecycle-v3.json',ROOT/'fabric-mod/docs/deobfuscation/roundtrip/lifecycle-v3.md']
    save(inventory,[record(p) for p in files])
    print(json.dumps(dict(source_trials=3,new_implementation_compiled=1,new_contract_compiled=1,new_matches=0,strict_unresolved=2,durable_files=len(files),diagnostic_facts=summary['diagnostic_only'])))

def refresh():
    """Refresh receipts and inventories only; never repeat completed probes/tests."""
    summary=load(EVIDENCE/'summary.json')
    audit=EVIDENCE/'strong-identity-audit/summary.json'
    if audit.exists():
        result=load(audit)
        summary['strong_read_only_identity_audit']=dict(receipt=record(audit),view_class_entries=result['viewClassEntries'],
            inverse_equals_no_op_serialization=result['inverseEqualsNoOpSerialization'],source_trials_repeated=result['sourceTrialsRepeated'],classfiles_rewritten=result['classfilesRewritten'])
        view=load(EVIDENCE/'compiler-view.json');view['strong_no_op_inverse_audit']=record(audit);save(EVIDENCE/'compiler-view.json',view)
    summary['restart_recovery']=dict(source_trials_repeated=0,strict_verifier_calls_repeated=0,
        interrupted_helper_compile=record(EVIDENCE/'setup/strong-identity-helper-compile.json'),
        completed_helper_recovery=record(EVIDENCE/'setup/strong-identity-helper-after-restart-compile.json'))
    save(EVIDENCE/'summary.json',summary)
    save(EVIDENCE/'build-artifact-inventory.json',[record(p) for p in sorted(BUILD.rglob('*')) if p.is_file()])
    inventory=EVIDENCE/'artifact-inventory.json'
    files=[p for p in sorted(OWN.rglob('*')) if p.is_file() and p!=inventory]
    files += [ROOT/'fabric-mod/tools/deobfuscation/roundtrip-batches/lifecycle-v3.json',ROOT/'fabric-mod/docs/deobfuscation/roundtrip/lifecycle-v3.md']
    save(inventory,[record(p) for p in files])
    print(json.dumps(dict(action='receipt-and-inventory-refresh-only',source_trials=summary['source_trials'],new_matches=summary['new_strict_class_matches'],strict=summary['final_strict_counts'],durable_files=len(files),strong_audit_recorded=audit.exists())))

if __name__=='__main__':
    if len(sys.argv)==2 and sys.argv[1]=='refresh':refresh()
    elif len(sys.argv)==1:main()
    else:raise SystemExit('finalize.py [refresh]')
