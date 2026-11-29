"""Independent read-only terminal verifier. Never writes any file or runs Java."""
import collections
import hashlib
import json
import pathlib
import struct
import sys
import zipfile

ROOT=pathlib.Path(__file__).resolve().parents[3]
OWN=pathlib.Path(__file__).resolve().parent
DOC='fabric-mod/docs/deobfuscation/roundtrip/cycle-index-v6.md'
def read(p):return json.loads(p.read_text(encoding='utf-8-sig'))
def check(ok,why):
    if not ok:raise ValueError(why)
def h(p):
    d=hashlib.sha256()
    with p.open('rb') as f:
        for b in iter(lambda:f.read(4*1024*1024),b''):d.update(b)
    return d.hexdigest()

def owner(raw):
    check(raw[:4]==b'\xca\xfe\xba\xbe','invalid class magic')
    utf={};classes={};i=1;p=10;n=struct.unpack_from('>H',raw,8)[0]
    widths={3:4,4:4,5:8,6:8,8:2,9:4,10:4,11:4,12:4,15:3,16:2,17:4,18:4,19:2,20:2}
    while i<n:
        tag=raw[p];p+=1
        if tag==1:
            k=struct.unpack_from('>H',raw,p)[0];p+=2
            utf[i]=raw[p:p+k].decode('utf-8',errors='surrogateescape');p+=k
        elif tag==7:classes[i]=struct.unpack_from('>H',raw,p)[0];p+=2
        else:
            check(tag in widths,'unsupported constant-pool tag')
            p+=widths[tag]
            if tag in (5,6):i+=1
        i+=1
    return utf[classes[struct.unpack_from('>H',raw,p+2)[0]]]

def main(preflight=False):
    paths=[];protected=[]
    if not preflight:
        inv=read(OWN/'inventory.json');paths=[r['path'] for r in inv['files']]
        check(len(paths)==len(set(paths))==inv['artifact_count'],'duplicate/incomplete terminal inventory')
        actual={p.relative_to(ROOT).as_posix() for p in OWN.rglob('*') if p.is_file() and p!=OWN/'inventory.json'}|{DOC}
        check(actual==set(paths),'owned file coverage differs from terminal seal')
        for r in inv['files']:
            p=ROOT/r['path'];check(p.is_file() and p.stat().st_size==r['bytes'] and h(p)==r['sha256'],'terminal artifact drift: '+r['path'])
        protected=read(OWN/'terminal-protected-hashes.json')['files']
        for r in protected:
            p=ROOT/r['path']
            check(r['path'] not in ('.git/index','.gitignore') and 'head-after' not in r['path'].lower(),'mutable state included')
            check(p.stat().st_size==r['bytes'] and r['before_sha256']==r['after_sha256']==h(p),'protected current input drift: '+r['path'])
        check((OWN/'RESULT.md').read_bytes()==(ROOT/DOC).read_bytes(),'matching document differs')
    sealed=read(OWN/'sealed-scopes.json')['scopes'];check(len(sealed)==15,'missing launched scope')
    for s in sealed:check(h(ROOT/s['inventory']['path'])==s['inventory']['sha256'],'consumed native seal changed')
    bundle=next(s for s in sealed if s['scope']=='verified-source-bundle-v6')
    check(bundle['inventory']['sha256']=='4e7839282255778bbdc1e622a51f7fba04730ba9d75116a19ae068d6ce42e772','immutable bundle changed')
    idx=read(OWN/'class-index.json');rows=idx['classes'];by={r['entry']:r for r in rows}
    check(len(rows)==len(by),'duplicate cumulative identity')
    original=read(OWN/'original-class-index.json')['entries']
    for r in rows:check(r['entry'] in original and r['original_class_sha256']==original[r['entry']]['sha256'],'original identity conflict')
    baseline=read(ROOT/'decompiled/roundtrip-candidates/verified-source-bundle-v6/class-proof-bindings.json')['classes']
    for b in baseline:
        check(b['entry'] in by,'baseline class lost')
        check(all(by[b['entry']].get(k)==v for k,v in b.items()),'frozen baseline record changed')
    authority=read(OWN/'baseline-provenance-audit.json')
    ledger=read(ROOT/authority['coordinator_ledger']['path'])
    frozen_coordinator={r['entry'] for r in rows if r.get('baseline_provenance_group')=='coordinator-ordinary'}
    check(frozen_coordinator==set(ledger['structurally_matched_entries_any_batch'])==set(authority['coordinator_entries']),'authentic baseline coordinator membership differs')
    new=[r for r in rows if r['cycle']=='sixth-cycle-saved'];bc=collections.Counter(r['pipeline'] for r in baseline);nc=collections.Counter(r['pipeline'] for r in new);allc=collections.Counter(r['pipeline'] for r in rows)
    check(bc=={'ordinary':192,'adapted':41},'baseline count changed')
    check(nc=={'ordinary':12,'adapted':85} and allc=={'ordinary':204,'adapted':126},'recomputed identity counts disagree')
    check(len(rows)==330 and len(new)==97,'deduplicated total disagreement')
    manual=[r for r in rows if r['pipeline']=='ordinary' and (r.get('baseline_provenance_group')=='manual-ordinary' or r.get('provenance_kind')=='manual-ordinary-command')]
    coord=[r for r in new if r['provenance_kind']=='authentic-coordinator']
    check(len(manual)==14 and len(coord)==1 and coord[0]['scope']=='fps-neighbors-v6','coordinator/manual provenance discrepancy')
    reps={r['id']:r for r in read(OWN/'saved-strict-reports.json')['reports']}
    archive_bindings={r['report']:r for r in read(OWN/'report-archive-bindings.json')['bindings']}
    archived={}
    def archived_class(ref,entry,digest):
        key=(ref['archive'],ref['member'])
        if key not in archived:
            with zipfile.ZipFile(ROOT/ref['archive']) as z:raw=z.read(ref['member'])
            archived[key]=(hashlib.sha256(raw).hexdigest(),owner(raw))
        check(archived[key]==(digest,entry[:-6]),'archived candidate digest or this_class mismatch: '+entry)
    with zipfile.ZipFile(ROOT/'lunar-original.jar') as jar:
        for r in rows:
            raw=jar.read(r['entry'])
            check(hashlib.sha256(raw).hexdigest()==r['original_class_sha256'] and owner(raw)==r['entry'][:-6],'actual original class bytes differ: '+r['entry'])
    for r in new:
        rp=reps[r['strict_report']];check(rp['comparison_kind']=='original-to-candidate' and not rp['header']['errors'] and r['strict_result'] in rp['results'] and r['strict_result']['status']=='MATCH','accepted strict proof invalid')
        check(r['candidate_sha256']==r['strict_result']['recompiled_sha256'],'class candidate and report digest differ')
        binding=archive_bindings[r['strict_report']]
        candidates=[c for c in binding['classes'] if c['entry']==r['entry']]
        check(len(candidates)==1 and candidates[0]['candidate_sha256']==r['candidate_sha256'] and candidates[0]['archive_pointers'],'accepted class has no archived candidate')
        for pointer in candidates[0]['archive_pointers']:archived_class(pointer,r['entry'],r['candidate_sha256'])
        for b in r['compiler_source_bindings']:
            source=b['source']['compiled_source']
            if 'member' in source:
                with zipfile.ZipFile(ROOT/source['path']) as z:raw=z.read(source['member'])
            else:raw=(ROOT/source['path']).read_bytes()
            check(hashlib.sha256(raw).hexdigest()==source['sha256'],'selected source snapshot bytes differ')
    ccs=read(OWN/'compiler-scopes.json')['scopes'];check(len(ccs)==29 and sum(c['saved_exit_code']!=0 for c in ccs)==7 and sum(c['emitted_count']==0 for c in ccs)==6,'compiler scope omissions')
    closure=read(OWN/'selected-source-closure-audit.json');check(closure['selected_source_versions']==len(closure['units'])==89,'source closure total')
    check(all(u['complete_source_match'] for u in closure['units']),'incomplete accepted source version')
    check(closure['scope_counts']['client-values-v6']['complete_ordinary_source_versions']==6 and closure['scope_counts']['client-values-v6']['complete_source_versions']==10,'client source/class distinction lost')
    source_index=read(OWN/'cumulative-source-version-index.json');versions=source_index['units']
    source_keys=[(tuple(u['declared_owners']),u['source_sha256']) for u in versions]
    base_sources=read(ROOT/'decompiled/roundtrip-candidates/verified-source-bundle-v6/complete-source-unit-closures.json')['units']
    expected_keys={(tuple(u['declared_owners']),u['source_sha256']) for u in base_sources}|{((u['source_owner'],),u['source_sha256']) for u in closure['units']}
    check(len(source_keys)==len(set(source_keys))==265 and set(source_keys)==expected_keys,'cumulative source version deduplication differs')
    check(len({k[0] for k in source_keys})==264 and sum(u['complete_source_proof'] for u in versions)==263,'complete versus lexical cumulative source counts differ')
    check({e for u in versions for e in u['selected_identities']}==set(by),'cumulative source index omits selected identity')
    for u in versions:
        expected=sorted(e for e in original if any(e==o+'.class' or e.startswith(o+'$') for o in u['declared_owners']))
        check(expected==u['expected_original_owner_and_siblings'],'cumulative expected source siblings differ')
    operations=read(OWN/'operation-class-bindings.json')['chains'];links=0;nat=0
    chains={c['id']:c for c in read(OWN/'transformation-chains.json')['chains']}
    for c in operations:
        stages=chains[c['chain']]['stages']
        check(len(c['operations'])==len(stages)-1,'missing whole operation transition')
        for i,op in enumerate(c['operations']):
            a,b=stages[i],stages[i+1]
            check(op['from']==a['label'] and op['to']==b['label'],'operation stage names differ')
            check(set(a['classes'])==set(b['classes'])=={r['entry'] for r in op['classes']},'class/no-op omitted from complete operation scope')
            for r in op['classes']:
                links+=1;nat+=bool(r['native_audit_rows'])
                check(r['byte_identical']==(r['input_sha256']==r['output_sha256']),'false no-op link')
                check(r['native_audit_rows'] or r['byte_identical'],'changed stage without native audit')
                check(r['input_sha256']==a['classes'][r['entry']]['sha256'] and r['output_sha256']==b['classes'][r['entry']]['sha256'],'operation link differs from archived stage')
                archived_class(a['classes'][r['entry']],r['entry'],r['input_sha256'])
                archived_class(b['classes'][r['entry']],r['entry'],r['output_sha256'])
    check(links==215 and nat==214,'operation link omissions')
    controls=read(OWN/'metadata-rejection-controls.json')['controls'];check(len(controls)==12 and all(c['status']=='PASS_REJECTED' for c in controls),'rejection controls incomplete')
    # Check seal one more time after all read-only validation, without adding a receipt.
    if not preflight:check(h(OWN/'inventory.json')==terminal_hash,'terminal inventory changed while verifying')
    print(json.dumps({'status':'PASS_PREFLIGHT' if preflight else 'PASS','identities':len(rows),'ordinary':allc['ordinary'],'adapted':allc['adapted'],'new_identities':len(new),
                      'ordinary_coordinator':190,'ordinary_manual':len(manual),'sealed_scopes':len(sealed),'sealed_artifacts':len(paths),
                      'protected_current_inputs':len(protected),'metadata_rejection_controls':len(controls),'new_complete_source_versions':len(closure['units']),
                      'cumulative_selected_source_versions':len(versions),'cumulative_complete_source_versions':sum(u['complete_source_proof'] for u in versions),
                      'archived_class_streams_independently_read':len(archived),
                      'class_transition_links':links,'new_measurements':0,'read_only_verification':True,'inventory_sha256':terminal_hash}))

if __name__=='__main__':
    preflight=sys.argv[1:]==['--preflight']
    check(not sys.argv[1:] or preflight,'only --preflight is supported')
    terminal_hash=None if preflight else h(OWN/'inventory.json')
    main(preflight)
