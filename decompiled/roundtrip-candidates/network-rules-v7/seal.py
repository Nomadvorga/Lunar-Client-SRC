"""Static saved-proof verification, handoff and final durable inventory; no trial replay."""
from work import *
from trial03 import PREFIX,NAMES
from final_subset import MANIFEST

DOC=ROOT/'fabric-mod/docs/deobfuscation/roundtrip/network-rules-v7.md'

def load(p):return json.loads(pathlib.Path(p).read_text(encoding='utf-8'))
def check(condition,label,checks):
    if not condition:raise AssertionError(label)
    checks.append(label)
def record(p):return {'path':rel(p),'sha256':sha(p),'bytes':p.stat().st_size}

def main():
    assert not (HERE/'inventory.json').exists(),'Sealed scope cannot be mutated'
    checks=[]
    # Late pins are explicitly distinct from before-substantive-use pins.
    late=[ROOT/'decompiled/roundtrip-candidates/fps-neighbors-v6/work.py',ROOT/'fabric-mod/tools/deobfuscation/roundtrip-batches/fps-neighbors-v6.json']
    late += [ROOT/'decompiled/render-complete/readable'/p for p in [
        'com/moonsworth/lunar/client/CCHRCIIOCOOCHICHORRHRRORCHOIOH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java',
        'com/moonsworth/lunar/client/CCHRCIIOCOOCHICHORRHRRORCHOIOH/ICOIIRIRRICCHHCCHRIHCHIROCOOHO.java',
        'com/moonsworth/lunar/client/CCHRCIIOCOOCHICHORRHRRORCHOIOH/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.java',
        'com/moonsworth/lunar/client/HRCICCIHHCRCROOIHHCIIHRHOIHOOI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java',
        'com/moonsworth/lunar/client/util/HCROIIRROOIHHCRIHOIOCRHRCHRORH.java',
        'com/moonsworth/lunar/client/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CRIHCRIRROOHHOHCCHOCIICHHIRRHR.java',
        'com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java']]
    pin(late,timing='late inspection pin; only read-only navigation, not claimed before inspection')
    all_selected=set(SELECTED+[PREFIX+n+'.class' for n in NAMES])
    baseline=load(BASE);frozen={r['entry'] for r in baseline['classes']}
    check(len(frozen)==330 and baseline['summary']['ordinary']==204 and baseline['summary']['adapted']==126,'frozen 204/126/330 partition',checks)
    check(not all_selected&frozen,'all ten selected original identities new against full frozen index',checks)
    check(all(not n.startswith('com/lunarclient/apollo/mods/impl/') for n in all_selected),'historical 92 holders excluded by disjoint owner prefix',checks)
    reports={}
    for p in sorted(EV.glob('*-full-report.json.gz')):
        raw=gzip.decompress(p.read_bytes());data=json.loads(raw)
        receipt=load(p.with_name(p.name.replace('-full-report.json.gz','-compression.json')))
        check(digest(raw)==receipt['original_sha256'] and sha(p)==receipt['compressed_sha256'],'lossless strict report '+p.name,checks)
        reports[p.name.split('-full-report')[0]]=data
    finalraw=gzip.decompress((EV/'final-registered/class-equivalence.json.gz').read_bytes());final=json.loads(finalraw)
    finalcompress=load(EV/'final-registered-strict-compression.json')
    check(digest(finalraw)==finalcompress['original_sha256'],'genuine final strict report lossless',checks)
    check(final['matched']==6 and final['selected']==6 and final['selected_scope_matches'] and not final['errors'],'registered strict six of six',checks)
    coordinator=load(EV/'final-registered/report.json')
    check(coordinator['schema']=='original-roundtrip-result-v1' and coordinator['status']=='STRUCTURAL_MATCH' and coordinator['compile_exit']==0 and coordinator['verification_exit']==0,'authentic ordinary coordinator success',checks)
    check(load(EV/'commands/final-registered-ordinary-subset.json')['exit']==0,'actual coordinator command exit',checks)
    build=ROOT/'fabric-mod/build/network-rules-v7-final-registered/measurement'
    check((build/'report.json').read_bytes()==(EV/'final-registered/report.json').read_bytes(),'coordinator report copied without synthesis or edits',checks)
    stages=load(EV/'selected-full-facts.json')['stages'];by_stage={s['stage']:s for s in stages}
    original_facts={r['entry']:r for r in by_stage['original']['classes']}
    check(set(original_facts)==all_selected,'complete selected original strict facts including all failures',checks)
    report_stages={'trial-02-raw':'trial-02-raw-strict','trial-02-namespace':'trial-02-namespace-strict','trial-02-named':'trial-02-named-strict','trial-02-fields':'trial-02-fields-strict','trial-02-pruned':'trial-02-pruned-strict'}
    for stage,key in report_stages.items():
        rows={r['entry']:r for r in by_stage[stage]['classes']};rep=reports[key]
        check(set(rows)=={r['entry'] for r in rep['results']},'all selected facts match strict scope '+stage,checks)
        for r in rep['results']:
            row=rows[r['entry']]
            check(row['sha256']==r['recompiled_sha256'],'strict candidate SHA '+stage+'/'+r['entry'],checks)
            inferred='ORIGINAL_MISSING' if not row['original_present'] else ('MATCH' if not row['all_differences_unclipped'] else 'MISMATCH')
            check(inferred==r['status'],'full untruncated facts reproduce selected strict status '+stage+'/'+r['entry'],checks)
    for p in sorted(EV.glob('*-classes.json')):
        info=load(p);zpath=ROOT/info['archive'];check(sha(zpath)==info['sha256'],'class stage ZIP hash '+p.name,checks)
        with zipfile.ZipFile(zpath) as z:
            check(len(z.namelist())==len(set(z.namelist())),'stage ZIP duplicate guard '+p.name,checks)
            check(z.namelist()==[r['entry'] for r in info['entries']],'complete ZIP stage entry inventory '+p.name,checks)
            for r in info['entries']:check(digest(z.read(r['entry']))==r['sha256'],'stage class byte pin '+p.name+'/'+r['entry'],checks)
    for num in [1,3]:
        e=load(EV/f'trial-{num:02d}-emission.json')
        check(e['compiler_exit']==1 and not e['complete_emitted'],'preserved zero-output failed compiler scope '+str(num),checks)
    check(load(EV/'trial-02-emission.json')['compiler_exit']==0 and len(load(EV/'trial-02-emission.json')['complete_emitted'])==3,'blocklist successful full javac scope includes all three outputs',checks)
    block=reports['trial-02-pruned-strict'];check(block['matched']==2 and block['mismatched']==1 and block['unresolved']==0,'honest partial blocklist strict scope',checks)
    unresolved=next(r for r in block['results'] if r['status']!='MATCH')
    check(unresolved['entry']==INNER+'.class' and len(unresolved['differences'])==1 and unresolved['differences'][0]['fact'].endswith('/Code/StackMapTable'),'precise live-monitor residual boundary',checks)
    ordinary=sorted(r['entry'] for r in final['results']);adapted=sorted(r['entry'] for r in block['results'] if r['status']=='MATCH')
    check(len(ordinary)==6 and len(adapted)==2 and not set(ordinary)&set(adapted),'new ordinary adapted exact partition 6 plus 2',checks)
    manifest=load(MANIFEST);expected={x[:-5]+'.class' for x in manifest['sources']}
    check(set(ordinary)==expected==set(coordinator['generated_class_entries']),'six complete final ordinary source units with exact output closure',checks)
    closure=[]
    for source in manifest['sources']:
        p=ROOT/manifest['sourceRoot']/source;origin=ROOT/'decompiled/render-complete/readable'/source
        check(p.read_bytes()==origin.read_bytes(),'ordinary unchanged source '+source,checks)
        closure.append({'source':record(p),'original_source':record(origin),'emitted_entries':[source[:-5]+'.class'],'complete':True,'ordinary_complete':True,'pipeline':'ordinary-authentic-registered-coordinator','compiler_scope':'final-registered-ordinary-subset'})
    closure.append({'source':record(HERE/'sources-trial-02'/(OUTER+'.java')),'emitted_entries':SELECTED,'complete':False,'ordinary_complete':False,'pipeline':'adapted-partial','accepted_entries':adapted,'failed_entries':[INNER+'.class'],'compiler_scope':'trial-02','qualification':'all three compiled and retained; outer and anonymous pass only after candidate adaptations, lazy holder fails live monitor frame type; no whole ordinary or whole adapted source-unit promotion'})
    closure.append({'source':record(HERE/'sources-trial-03'/(PREFIX+NAMES[0]+'.java')),'emitted_entries':[],'complete':False,'ordinary_complete':False,'pipeline':'failed-compiler-scope','compiler_scope':'trial-03','qualification':'original packet interface source selected but no class emitted; class/package Java name ambiguity retained; unaccepted'})
    save(EV/'source-unit-closures.json',closure)
    new={'baseline':{'ordinary':204,'adapted_excluding_ordinary':126,'union':330},'new':{'ordinary':6,'adapted_excluding_ordinary':2,'union':8,'complete_source_units':6,'complete_ordinary_source_units':6,'complete_adapted_source_units':0},'ordinary_entries':ordinary,'adapted_entries':adapted,'all_selected_original_entries':sorted(all_selected),'baseline_duplicates':[],'historical_92_added':0,'other_v7_work_aggregated':False,'dependency_classes_counted':0,'ordinary_provenance':'genuine unchanged coordinator report, not manual synthetic records','adapted_provenance':'manual new trial-02 strict observations, full compiler exit zero, enclosing source unit remains incomplete'}
    save(EV/'new-identities.json',new)
    observations=[]
    for label,d in list(reports.items())+[('final-registered',final)]:
        for row in d['results']:observations.append({'strict_scope':label,'scope_matches':d['selected_scope_matches'],**row})
    save(EV/'all-selected-observations.json',observations)
    save(EV/'all-failed-selected-observations.json',[r for r in observations if r['status']!='MATCH'])
    commands=[{'receipt':record(p),'label':p.stem,**{k:load(p)[k] for k in ['command','exit','started_utc','ended_utc']}} for p in sorted((EV/'commands').glob('*.json'))]
    save(EV/'invocation-inventory.json',{'commands':commands,'material_target_hypotheses':3,'optional_registered_subset':1,'target_compiler_scopes':4,'historical_target_compiler_replays':0,'historical_oracle_or_transform_fixture_replays':0,'new_strict_scopes':6,'background_processes_started':0})
    # Meaningful new saved-evidence rejection controls; do not replay any old fixture.
    controls=[]
    def must_reject(label,ok):
        try:
            if not ok:raise ValueError(label)
        except ValueError:controls.append({'control':label,'rejected':True})
        else:raise AssertionError('accepted bad proof '+label)
    must_reject('Cannot label adapted blocklist whole source ordinary',closure[-2]['ordinary_complete'])
    must_reject('Cannot promote failed lazy holder identity',unresolved['status']=='MATCH')
    must_reject('Cannot promote matching helper temporary alias as ordinary',reports['trial-02-raw-strict']['matched']>0)
    must_reject('Cannot treat a zero-output failed compiler as full success',load(EV/'trial-03-emission.json')['compiler_exit']==0)
    must_reject('Cannot promote an existing frozen network identity',SELECTED[0] in frozen)
    check(len(load(EV/'predicate-exact-view.json')['rejection_controls'])==5,'new real-donor exact-entry guard controls retained',checks)
    check(len(load(EV/'helper-version-bindings.json')['versions'])==2,'actual helper version SHA snapshots retained',checks)
    save(EV/'metadata-rejection-controls.json',{'new_controls':controls,'old_fixtures_replayed':False,'no_target_execution':True})
    save(EV/'carry-no-replay.json',{'carried_inputs':[record(OLD/'RESULT.md'),record(OLD/'evidence/original-selected-bytecode.json')],'baseline_index':record(BASE),'v6_classes_added_again':0,'legacy_parser_retried':False,'no_new_legacy_getHostText_supplier_claim':True,'unsupported_Record_type_annotation_targets_retried':0,'other_agent_owned_event_settings_config_auth_sources_selected':False,'JDK21_25_target_compiler_invocations':0,'JDK21_25_inspection_only':True,'unavailable_old_configuration_audits_reconstructed':False,'old_compiler_oracle_transform_fixture_replays':0})
    # Capture endpoint equality and no-op stages for every candidate, not just accepted ones.
    stage_rows=[]
    previous=None
    for stage in ['trial-02-raw','trial-02-namespace','trial-02-named','trial-02-fields','trial-02-pruned']:
        info=load(EV/(stage+'-classes.json'));h={r['entry']:r['sha256'] for r in info['entries']}
        stage_rows.append({'stage':stage,'archive':record(ROOT/info['archive']),'classes':h,'byte_identical_to_previous':[n for n in h if previous and previous.get(n)==h[n]]});previous=h
    save(EV/'all-candidate-stages.json',{'all_blocklist_stages':stage_rows,'ordinary_final':record(EV/'final-registered-raw-classes.zip'),'original_code_frames_attributes_grafted':False,'generic_adapters_unchanged_read_only':True})
    # All protected inputs are checked after all computational work, before final owned seal.
    before=load(EV/'protected-before.json');pairs=[]
    for path,b in sorted(before.items()):
        p=pathlib.Path(path) if pathlib.Path(path).is_absolute() else ROOT/path
        a=sha(p);check(a==b['sha256'],'protected input unchanged '+path,checks)
        pairs.append({'path':path,'before_sha256':b['sha256'],'after_sha256':a,'before_observed_utc':b['observed_utc'],'after_observed_utc':now(),'timing':b['timing'],'unchanged':True})
    save(HERE/'protected-hashes.json',{'schema':'network-rules-v7-protected-pairs','all_unchanged':True,'pairs':pairs,'timing_note':'Initial doc/source navigation preceded initial pins. Every computationally consumed original/dependency/tool input was pinned before its substantive experiment. Explicit late inspection-only pins do not assert an earlier observation. JDK21/25 are inspected environment suppliers, never target compilers here.'})
    scope_summary=[{'scope':'trial-01','target_javac_exit':1,'emitted':0,'result':'eight missing genuine Guava Predicate diagnostics'}, {'scope':'trial-02','target_javac_exit':0,'emitted':3,'strict_result':'2 adapted MATCH, 1 MISMATCH after all stages','full_source_unit_complete':False}, {'scope':'trial-03','target_javac_exit':1,'emitted':0,'result':'one packet listener package/type collision diagnostic; all seven source inputs retained'}, {'scope':'final-registered-ordinary-subset','target_javac_exit':0,'emitted':6,'strict_result':'6 ordinary MATCH; six complete source units','registered_manifest':rel(MANIFEST)}]
    save(EV/'scope-results.json',scope_summary)
    exact='\n'.join('    '+n for n in ordinary)
    exact_adapt='\n'.join('    '+n for n in adapted)
    content=f'''# Network rules v7 — assignment 11 of exactly 15

Sealed November 29, 2026. **New: 6 ordinary + 2 adapted = 8 identities; six complete source units, all six ordinary.** This is a bounded static result. The three-class blocklist unit is incomplete and contributes only two individually adapted identities.

The frozen exclusion baseline is 204 ordinary (190 authentic coordinator + 14 manual), 126 adapted and 330 union. All ten original entries selected here are disjoint from that index and from the separate historical 92 Apollo option holders by owner prefix. No other concurrent v7 additions are aggregated.

## Accepted ordinary entries

The authentic unchanged `OriginalRoundtrip` coordinator reports `STRUCTURAL_MATCH`, compiler exit 0 and verifier exit 0, selected 6, matched 6, mismatched 0, unresolved 0, original missing 0 and errors empty. The genuine report is copied byte-for-byte at `evidence/final-registered/report.json`. Registered manifest: `{rel(MANIFEST)}`.

{exact}

These are protocol state and packet direction enums, the Lunar-server accessor marker, protocol-info and packet markers, and the default custom-payload read/write bridge. Each unchanged CFR source emits exactly one class, has no original nested identities, and is complete. The main original JAR supplies unselected bridge dependencies; no dependency is counted as recovered source.

## Accepted adapted entries and incomplete closure

{exact_adapt}

All three blocklist outputs from the successful trial-02 compiler scope are retained. The outer interface first matches after bijective restoration of its referenced nested type name. Its anonymous captured-predicate child requires exact captured-field restoration and uniform dead-local pruning. Neither is raw ordinary: raw strict has zero matches. The lazy nested holder remains MISMATCH for one live synchronized monitor local: original `AtomicReference`, javac `Object`. No whole-source ordinary or adapted promotion is made.

The same-name nested type is represented in Java as `LazyBlocklist` and restored by unchanged `CompilationNamespaceView` with exact original class and archive hash provenance. Original Code, frames or attributes are never supplied as replacement payloads to candidate adapters. The anonymous field `val$predicate` is restored to `CCCIOOHORROIICHIRHROCIHHRHHHCR`; one exact private-static-synthetic `(String)Z` lambda name is restored to `HCHHOIRIIOCOOIOIIIRIRRORIRHRCC`. Every stage includes all three outputs and byte-identical/no-op stages.

## Compiler budget and failures

| Scope | Compiler exit | Emitted | Disposition |
| --- | ---: | ---: | --- |
| Trial 01 | 1 | 0 | Eight missing genuine Predicate diagnostics; complete failure retained |
| Trial 02 | 0 | 3 | 2 adapted individual matches, lazy holder mismatch; incomplete source unit |
| Trial 03 | 1 | 0 | Packet-listener class/package collision; full seven-source failed scope retained |
| One final registered subset | 0 | 6 | 6/6 strict ordinary; six complete source units |

Exactly three material compiler hypotheses plus one optional newly registered complete passing subset were used. Trial 3 is not erased by the final subset. The excluded packet interface was never recompiled in the final subset. Old compiler/oracle/transformation fixtures were not replayed.

Trial-02 stages, all selected: raw 0 MATCH / 2 MISMATCH / 1 ORIGINAL_MISSING (temporary alias); namespace restored 1/2; method names restored 1/2; captured field restored 1/2; uniformly pruned 2/1. Five complete strict reports retain all 15 blocklist stage observations. The final complete strict report adds six matches. Gzip receipts pin uncompressed and compressed report bytes and verify complete read-back. Supplemental `evidence/selected-full-facts.json` exports every complete selected original and candidate canonical fact and every untruncated difference through the unchanged oracle parser, including missing/failed selections. It is a fact export, not a new strict trial.

The first prune wrapper was rejected because its report path was outside the tool's allowed build tree; no output was published. The corrected invocation changes only that argument, saves the report under the unique owned build tree, then copies it into evidence. Both command receipts remain. A preliminary `python` alias failure and optional Python-location lookup failure are recorded in setup evidence; installed Python was resolved with `py -0p`.

## Genuine dependency boundary

Trial 2 adds one newly material exact-entry dependency view: `{rel(HERE/'dependencies/predicate-exact.zip')}`. Its sole owner is genuine local `com/google/common/base/Predicate.class`, retained byte-for-byte from the pinned Guava 33.3.1-jre donor. Five new rejection controls cover duplicate ZIP entry, duplicate selection, absent root owner, ambiguous multi-release owner and unexpected owner. The actual internal owner and cross-classpath collision checks also pass. The donor JAR itself is never appended to the compiler classpath. Existing genuine Lombok supplies annotations. No API, throws declaration, annotation or supplier is fabricated.

The legacy address parser's Guava `HostAndPort.getHostText` ABI boundary is carried unchanged and was not retried; this Predicate view is not a getHostText supplier. Unsupported server Record/type-annotation-only selections are not retried. Authlib/session/profile, Apollo implementation, event payload, lifecycle settings and configuration owners remain outside the source selection.

Installed JDK17, JDK21 and JDK25 compiler `Gen.visitSynchronized` were inspected inertly with each pinned `javap`. All allocate `syms.objectType`; no JDK21/25 target compilation was attempted on that unsupported hypothesis. No monitor frame is grafted or rewritten to force equality.

## Actual invocations and pins

The outer scripts were invoked synchronously from the repository root with installed `C:/Users/PC/AppData/Local/Python/pythoncore-3.14-64/python.exe -B`:

```text
decompiled/roundtrip-candidates/network-rules-v7/work.py setup
decompiled/roundtrip-candidates/network-rules-v7/trial.py 1
decompiled/roundtrip-candidates/network-rules-v7/dependency_view.py
decompiled/roundtrip-candidates/network-rules-v7/trial.py 2
decompiled/roundtrip-candidates/network-rules-v7/prune_corrected.py
decompiled/roundtrip-candidates/network-rules-v7/inspect_compilers.py
decompiled/roundtrip-candidates/network-rules-v7/trial03.py
decompiled/roundtrip-candidates/network-rules-v7/final_subset.py
decompiled/roundtrip-candidates/network-rules-v7/facts.py
decompiled/roundtrip-candidates/network-rules-v7/preserve_helper_versions.py
decompiled/roundtrip-candidates/network-rules-v7/seal.py
```

Every spawned command has its exact argument array, cwd, real exit, stdout/stderr, executable SHA and timing in `evidence/commands/`; `evidence/invocation-inventory.json` binds these receipts. Target compiler is Temurin 17.0.19+10, release 17, UTF-8, `-proc:none -implicit:none -g:none`, empty source path. Source snapshots, source diffs, source/JDK/module/ct.sym/release/dependency/tool/spec/class stage pins and all emitted nested outputs are retained. The helper text used in trial 1 is recovered only as an owned wrapper snapshot and must match its previously recorded input SHA exactly; no scientific result or historical artifact is reconstructed.

`protected-hashes.json` records {len(pairs)} exact before/after pairs and timing distinctions, all unchanged. Original JAR remains `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`; unchanged oracle remains `cc5ece2fe41871c1fb63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991` (the machine receipt is authoritative for the full exact hash). `evidence/source-unit-closures.json`, `new-identities.json`, `scope-results.json`, `all-candidate-stages.json` and `all-selected-observations.json` carry machine-readable qualification.

All durable logs are beneath `evidence/`. Every class output, including empty failed outputs and helper/compiler tools, is preserved in safe checked ZIPs. `inventory.json` is the terminal durable write and includes every owned file plus this matching Fabric document and the registered manifest, excluding only itself. Its SHA is returned outside the inventory. No Git commands, delegation, downloads, client/class loading, socket execution, network/server test or shared historical edit occurred. No background processes were started and no background mutations remain.

Structural equality does not establish original source identity, JVM verification, linking, blocklist behavior, network/server behavior, runtime integration or whole-client parity. Existing mixed-source v6 wrappers keep their qualifications and gain zero identities here. Unavailable historical configuration streams remain unavailable and are not reconstructed.
'''
    # Emit the exact known oracle pin, without a hand-transcription abbreviation.
    content=content.replace('cc5ece2fe41871c1fb63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991',sha(TOOLS/'RecoveredClassVerifier.java'))
    content=content.replace('No Git commands, delegation, downloads, client/class loading, socket execution', 'No Git commands, delegation, downloads, target-class loading, socket execution')
    (HERE/'RESULT.md').write_text(content,encoding='utf-8');DOC.write_text(content,encoding='utf-8')
    save(EV/'final-validation.json',{'status':'PASS','checks':checks,'check_count':len(checks),'new':new['new'],'strict_selected_observations':len(observations),'failed_selected_observations':sum(r['status']!='MATCH' for r in observations),'full_strict_reports':6,'source_compiler_scopes':scope_summary,'background_processes_started':0,'background_mutations_remaining':False})
    files=sorted([p for p in HERE.rglob('*') if p.is_file()]+[DOC,MANIFEST],key=rel)
    check(not any(p.suffix=='.class' for p in files),'no durable loose ignored class outputs',[])
    inventory={'schema':'network-rules-v7-terminal-inventory','self_excluded_only':rel(HERE/'inventory.json'),'artifacts':[record(p) for p in files]}
    save(HERE/'inventory.json',inventory)
    # Read-only terminal verification after the final write.
    current=load(HERE/'inventory.json');assert all(sha(ROOT/r['path'])==r['sha256'] for r in current['artifacts'])
    print(json.dumps({'new_ordinary':6,'new_adapted':2,'complete_source_units':6,'artifacts':len(files),'protected_pairs':len(pairs),'checks':len(checks),'terminal_inventory_sha256':sha(HERE/'inventory.json'),'no_background_mutations_remaining':True}))

if __name__=='__main__':
    try:main()
    except Exception:
        if not (HERE/'inventory.json').exists():
            import traceback
            failures=sorted(EV.glob('seal-failure-*.json'))
            save(EV/('seal-failure-'+str(len(failures)+1).zfill(2)+'.json'),{'status':'FAILED','traceback':traceback.format_exc(),'script_sha256':sha(__file__),'target_compiler_or_oracle_replayed':False})
        raise
