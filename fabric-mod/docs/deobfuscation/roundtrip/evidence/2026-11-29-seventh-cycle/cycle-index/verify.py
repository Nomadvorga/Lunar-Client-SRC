"""NEW read-only seal verification. Run with -B. No historical helpers or measurements."""
import pathlib,json,hashlib,sys,collections
from checks import context_and_proof,validate
HERE=pathlib.Path(__file__).resolve().parent
ROOT=HERE.parents[2]
REL=HERE.relative_to(ROOT).as_posix()
DOC='fabric-mod/docs/deobfuscation/roundtrip/cycle-index-v7.md'
ORIGINAL='6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'
ORACLE='cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'
def read(p):return json.loads(pathlib.Path(p).read_text('utf-8-sig'))
def must(v,m):
    if not v:raise ValueError(m)
def filehash(p):
    h=hashlib.sha256()
    with pathlib.Path(p).open('rb') as f:
        while b:=f.read(1024*1024):h.update(b)
    return h.hexdigest()
def main():
    pre='--preseal' in sys.argv
    ctx,proof=context_and_proof();validate(ctx,proof)
    ci=read(HERE/'class-index.json');s=ci['summary'];rows=ci['classes'];counts=collections.Counter(c['pipeline'] for c in rows)
    must(s['cumulative_union']==len(rows)==len({c['entry'] for c in rows}),'union')
    must(s['cumulative_ordinary']==counts['ordinary'] and s['cumulative_adapted']==counts['adapted'],'partitions')
    must(s['cumulative_ordinary']==s['cumulative_coordinator_ordinary']+s['cumulative_manual_ordinary'],'ordinary-provenance-split')
    must(s['baseline_union']+s['new_union']==len(rows),'carry')
    cv=read(HERE/'cumulative-source-version-index.json');units=cv['units'];ss=cv['summary'];must(len(units)==ss['selected_source_byte_versions'],'source-versions')
    must(sum(u['complete_source_proof'] for u in units)==ss['complete_source_byte_versions'],'source-completeness')
    must(len({tuple(u['declared_owners']) for u in units})==ss['lexical_source_units'],'lexical-source-units')
    ctrl=read(HERE/'metadata-rejection-controls.json');must(ctrl['positive_authentic_saved_metadata']=='PASS' and ctrl['new_controls']==ctrl['rejected']==len(ctrl['controls']),'new-controls')
    must(all(c['actual']=='REJECT' and c['exception_type']=='ValueError' for c in ctrl['controls']),'controls-reject-deliberate-contract-violations')
    must(ctrl['historical_fixtures_controls_materializers_or_measurements_replayed']==0,'no-replay')
    op=read(HERE/'operation-class-bindings.json');must(len(op['class_links'])==op['summary']['native_audited_links'] and all(x['native_audit_references'] for x in op['class_links']),'operation-native-audits')
    paths=read(HERE/'accepted-compiler-stage-paths.json')['classes'];must({p['entry'] for p in paths}=={c['entry'] for c in rows[s['baseline_union']:]},'accepted-paths')
    must(read(HERE/'reference-resolution-audit.json')['remaining_unresolved']==0,'typed-reference-resolutions')
    sealed=read(HERE/'sealed-scopes.json')['scopes'];pins={p['path']:p for p in read(HERE/'inputs-before.json')['files']}
    must(len(sealed)==15 and all(s['all_hashes_checked'] and s['all_owned_files_covered'] for s in sealed),'canonical-seals')
    terminal={}
    if not pre:
        inv=read(HERE/'inventory.json');files=inv['files'];names=[f['path'] for f in files];must(len(names)==len(set(names)),'inventory-duplicates')
        actual={p.relative_to(ROOT).as_posix() for p in HERE.rglob('*') if p.is_file()}|{DOC};must(set(names)==actual-{REL+'/inventory.json'},'inventory-excludes-only-itself')
        for f in files:
            p=f['path'];must('\\' not in p and not p.startswith(('/','../')) and ':' not in p,'repo-relative-forward-slash-inventory')
            dest=ROOT/p;must(dest.stat().st_size==f['bytes'] and filehash(dest)==f['sha256'],'inventory-byte-drift:'+p)
        receipt=read(HERE/'protected-hashes.json');must(receipt['schema']=='cycle-index-v7-current-before-after-v1','protection-schema')
        rr=receipt['files'];must({r['path'] for r in rr}==set(pins) and len(rr)==len(pins),'protection-pin-coverage')
        for f in rr:
            p=f['path'];must(not p.startswith('.git/') and p not in {'.git','README.md','.gitignore','.gitattributes','SEVENTH-CYCLE.md'},'main-mutable-protection')
            dest=pathlib.Path(p) if len(p)>2 and p[1:3]==':/' else ROOT/p
            must(dest.stat().st_size==f['bytes'] and f['before_sha256']==pins[p]['before_sha256']==f['after_sha256']==filehash(dest),'protected-current-byte-drift:'+p)
        must(receipt['summary']['files']==len(rr) and receipt['summary']['changed']==0 and receipt['summary']['bytes']==sum(f['bytes'] for f in rr),'protection-summary')
        must(pins['lunar-original.jar']['before_sha256']==ORIGINAL and pins['fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java']['before_sha256']==ORACLE,'original-oracle-pins')
        must((HERE/'RESULT.md').read_bytes()==(ROOT/DOC).read_bytes(),'matching-fabric-doc')
        result=read(HERE/'RESULT.json');must(result['status']=='PASS' and result['class_summary']==s and result['source_summary']==ss,'matching-machine-result')
        ledger=read(HERE/'new-helper-invocations.json');must(all(isinstance(r['numeric_exit'],int) for r in ledger['invocations']),'numeric-helper-exits')
        for row in ledger['invocations']:
            must(read(ROOT/row['result'])['exit_code']==row['numeric_exit'],'helper-ledger-correspondence')
        must(result['protected_inputs']['files']==len(rr) and result['new_metadata_controls']==ctrl['rejected'],'result-final-counts')
        terminal={'inventory_path':REL+'/inventory.json','inventory_sha256':filehash(HERE/'inventory.json'),'inventory_entries_excluding_self':len(files),'owned_files_including_inventory':len(files)+1,'protected_schema':receipt['schema'],'protected_files':len(rr),'protected_bytes':receipt['summary']['bytes'],'protected_changed':0,'new_metadata_controls':ctrl['rejected']}
    print(json.dumps({'status':'PASS','mode':'read-only-preseal' if pre else 'read-only-terminal','ordinary':counts['ordinary'],'adapted':counts['adapted'],'union':len(rows),'source_versions':len(units),'complete_source_versions':ss['complete_source_byte_versions'],'new_compiler_oracle_transform_import_fixture_executions':0,**terminal}))
if __name__=='__main__':main()
