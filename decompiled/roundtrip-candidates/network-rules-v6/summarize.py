"""Freeze observed results and provenance without rerunning any target operation."""
import gzip
import importlib.util
import json
import sys
import zipfile
from work import ROOT, HERE, EVIDENCE, pin, save, sha, rel
from trial01 import SOURCES, NET, LOMBOK

def load(path):
    return json.loads(Path(path).read_text(encoding='utf-8'))

def main():
    parser=ROOT/'decompiled/roundtrip-candidates/module-behavior-v5/audit.py'
    pin([parser,ROOT/'decompiled/roundtrip-candidates/config-v5/RESULT.md',
         ROOT/'fabric-mod/docs/deobfuscation/REMAINING-MODULE-FLOWS.md'])
    spec=importlib.util.spec_from_file_location('inert_parser',parser)
    module=importlib.util.module_from_spec(spec)
    spec.loader.exec_module(module)
    observations=[]
    reports=[]
    for path in sorted(EVIDENCE.glob('*-full-report.json.gz')):
        data=json.loads(gzip.decompress(path.read_bytes()))
        label=path.name.removesuffix('-full-report.json.gz')
        view={k:v for k,v in data.items() if k!='original_only'}
        view['original_only_omitted_navigation']={'full_report':rel(path),'sha256':sha(path),
            'uncompressed_sha256':module.sha(gzip.decompress(path.read_bytes())),
            'omitted_entries':len(data['original_only'])}
        save(EVIDENCE/'report-views'/(label+'.json'),view)
        observations.extend({'scope':label,**r} for r in data['results'])
        reports.append({'scope':label,'path':rel(path),'sha256':sha(path),
                        'selected':data['selected'],'matched':data['matched'],
                        'mismatched':data['mismatched'],'unresolved':data['unresolved'],
                        'original_missing':data['original_missing'],'errors':data['errors'],
                        'selected_scope_matches':data['selected_scope_matches']})
    save(EVIDENCE/'all-selected-observations.json',observations)
    save(EVIDENCE/'all-failed-selected-observations.json',[o for o in observations if o['status']!='MATCH'])
    save(EVIDENCE/'scope-results.json',reports)
    raw=json.loads(gzip.decompress((EVIDENCE/'trial-03-raw-strict-full-report.json.gz').read_bytes()))
    final=json.loads(gzip.decompress((EVIDENCE/'trial-03-pruned-strict-full-report.json.gz').read_bytes()))
    ordinary=set(r['entry'] for r in raw['results'] if r['status']=='MATCH')
    accepted=set(r['entry'] for r in final['results'] if r['status']=='MATCH')
    ordinary_index=ROOT/'decompiled/roundtrip-candidates/ordinary-cycle-index-v5/ordinary-union-index.json'
    adapted_index=ROOT/'fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fifth-cycle/adapted-cycle-index/adapted-class-index.json'
    pin([ordinary_index,adapted_index])
    old_ordinary=set(json.loads(ordinary_index.read_text())['ordinary_entries'])
    old_adapted=set(json.loads(adapted_index.read_text())['cumulative_adapted_entries'])
    assert len(old_ordinary)==192 and len(old_adapted)==41
    assert not old_ordinary & old_adapted
    assert not accepted & (old_ordinary|old_adapted)
    assert len(accepted)==7 and final['selected_scope_matches']
    gains={'baseline_ordinary':192,'baseline_adapted_excluding_ordinary':41,
           'baseline_union':233,'baseline_inputs':[{'path':rel(p),'sha256':sha(p)} for p in [ordinary_index,adapted_index]],
           'new_ordinary_entries':sorted(ordinary),'new_adapted_entries':sorted(accepted-ordinary),
           'new_union_entries':sorted(accepted),'new_ordinary_count':len(ordinary),
           'new_adapted_count':len(accepted-ordinary),'new_union_count':len(accepted),
           'baseline_duplicates':[],'historic_92_option_holders_selected':False,
           'dependency_classes_counted':0,'ordinary_evidence':'trial-03 raw; same ordinary identities in trial-02',
           'adapted_evidence':'trial-03 full emitted source scope after name/field/prune stages'}
    save(EVIDENCE/'new-identities.json',gains)
    source_rows=[]
    aliases=['SystemResolver','DnsSrvRedirectHandler','ServerNameResolverGate','ResolvedServerAddress',
             'SocketPortHelper','ClientChannelDefaults']
    for owner,alias in zip(SOURCES,aliases):
        entries=sorted(n for n in accepted if n==owner+'.class' or n.startswith(owner+'$'))
        raw_matches=sorted(set(entries)&ordinary)
        source=HERE/'sources-trial-03'/(owner+'.java')
        source_rows.append({'owner':owner,'alias':alias,'source':rel(source),'source_sha256':sha(source),
          'emitted_entries':entries,'all_emitted_selected':True,'complete_final_source_unit':True,
          'ordinary_matching_entries':raw_matches,'adapted_only_matching_entries':sorted(set(entries)-ordinary),
          'complete_ordinary_source_unit':set(entries)<=ordinary,
          'complete_source_unit_pipeline':'ordinary' if set(entries)<=ordinary else 'adapted/mixed',
          'dependency_closure_or_runtime_proven':False})
    save(EVIDENCE/'source-unit-closures.json',source_rows)
    with zipfile.ZipFile(ROOT/'lunar-original.jar') as jar:
        selected=[]
        for n in sorted(accepted):
            cf=module.ClassFile(jar.read(n))
            selected.append({'entry':n,'sha256':cf.sha256,'major':cf.major,'fields':cf.fields,'methods':cf.methods,
              'attributes':[{'name':a,'sha256':module.sha(b)} for a,b in cf.attributes],
              'bootstraps':cf.bootstraps})
        save(EVIDENCE/'accepted-original-bytecode.json',selected)
    classpaths=[]
    for path in [ROOT/'lunar-original.jar',LOMBOK]:
        with zipfile.ZipFile(path) as jar:
            names=[x.filename for x in jar.infolist() if x.filename.endswith('.class')]
            duplicates=sorted(set(n for n in names if names.count(n)>1))
            assert not duplicates
            classpaths.append({'path':rel(path),'sha256':sha(path),'entries':set(names),
                               'duplicate_exact_entries':duplicates,
                               'multi_release_class_entries':[n for n in names if n.startswith('META-INF/versions/')]})
    collisions=sorted(classpaths[0]['entries']&classpaths[1]['entries'])
    assert not collisions
    for row in classpaths:
        row['class_entry_count']=len(row.pop('entries'))
    save(EVIDENCE/'classpath-audit.json',{'archives':classpaths,'duplicate_owners_between_archives':collisions,
      'annotation_processing':False,'implicit_source_compilation':False,
      'whole_shaded_donor_used':False,'genuine_annotation_jar_only':True,
      'target_original_archive_is_compile_time_dependency_only':True,
      'no_classpath_namespace_or_exact_entry_view_required':True,
      'transitive_linkability_claimed':False})
    print(json.dumps({'complete_source_units':len(source_rows),'gains':gains,'strict_reports':len(reports),
                      'observations':len(observations),'nonmatch_observations':sum(r['status']!='MATCH' for r in observations)},indent=2))

if __name__=='__main__':
    main()
