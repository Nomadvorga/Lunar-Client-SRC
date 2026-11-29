"""Read saved operation audits; do not perform any recorded operation."""
import collections
import gzip
import json
import pathlib
import traceback
import zipfile

import assemble
import scan

ROOT,OWN,PREFIX=scan.ROOT,scan.OWN,scan.PREFIX
sha,need,loads=scan.sha,scan.need,scan.loads
def get(n):return loads((OWN/n).read_bytes())

def main():
    need(not (OWN/'operation-summary.json').exists(),'OPERATION_AUDIT_ALREADY_COMPLETE')
    ev=assemble.Evidence()
    for n in ('assembly-inputs.json','audit-inputs.json'):
        for r in get(n)['additional_before_pins']:ev.pins[r['path']]=r
    chains=get('transformation-chains.json')['chains'];pairs=collections.defaultdict(list)
    docs=[];anchors=[];mappingpins=[];renamed=[]
    byhash=collections.defaultdict(list)
    for p,r in ev.pins.items():byhash[r['sha256']].append(r)
    originals=get('original-class-index.json')['entries']
    def consume(scope,ref,j):
        rows=0
        for ptr,row in scan.walk(j):
            e=row.get('entry',row.get('inputEntry',row.get('owner')))
            if not isinstance(e,str):continue
            e=e if e.endswith('.class') else e+'.class'
            for ik,ok in [('input_sha256','output_sha256'),('inputSha256','outputSha256'),('candidateSha256','restoredSha256')]:
                a,b=row.get(ik),row.get(ok)
                if isinstance(a,str) and isinstance(b,str) and scan.HEX.fullmatch(a) and scan.HEX.fullmatch(b):
                    if row.get('outputEntry',e)!=e:
                        renamed.append({'scope':scope,'source':ref,'pointer':ptr,'saved_row':row,'classification':'compiler-view owner mapping; not a same-identity target chain link'})
                        continue
                    pairs[(scope,e,a,b)].append({'source':ref,'pointer':ptr,'saved_class_audit':row})
                    rows+=1
        if isinstance(j,dict):
            for k in ('source_sha256','mappingSha256'):
                h=j.get(k)
                if isinstance(h,str) and scan.HEX.fullmatch(h):
                    anchors_for_hash=[x for x in byhash[h] if x['path'].endswith(('.java','.tsv','.json'))]
                    mappingpins.append({'scope':scope,'source':ref,'field':k,'sha256':h,'current_byte_anchors':anchors_for_hash,
                                        'available':bool(anchors_for_hash)})
            if isinstance(j.get('aliases'),list) and j.get('originalJarSha256'):
                need(j['originalJarSha256']==scan.JAR_SHA,'NAMESPACE_ORIGINAL_JAR')
                aliases=[]
                for a in j['aliases']:
                    e=a['original']+'.class'
                    need(e in originals and originals[e]['sha256']==a['originalClassSha256'],'NAMESPACE_ALIAS_ORIGINAL_HASH',e)
                    aliases.append(dict(a,original_hash_verified=True,dependency_view_owner_does_not_create_gain=True))
                anchors.append({'scope':scope,'source':ref,'aliases':aliases,'visibility_rules':j.get('visibility',[])})
        docs.append({'scope':scope,'source':ref,'input_output_class_audit_rows':rows})
    for m in get('metadata-index.json')['documents']:
        ref=m['location']
        if 'member' in ref:continue
        # Strict rows are bound elsewhere. Operations have per-class input/output digests.
        if m.get('keys') and ('results' in m['keys']):continue
        j=ev.json(ref['path']);consume(m['scope'],ev.ref(ref['path']),j)
    scopes={c['scope'] for c in chains}
    for p in sorted(ev.pins):
        if not p.endswith(('.jsonl','.jsonl.gz')):continue
        scope=next((s for s in scopes if s in p),None)
        if not scope:continue
        raw=ev.raw(p);raw=gzip.decompress(raw) if p.endswith('.gz') else raw
        # Namespace supplier views may contain every original class; their raw
        # saved bytes are pinned, and only relevant class link rows are selected.
        for n,line in enumerate(raw.splitlines()):
            if not line.strip():continue
            consume(scope,dict(ev.ref(p),line=n+1),loads(line))
    # Some inverse audit streams were archived rather than retained loose.
    for a in get('archive-index.json')['archives']:
        names=[m['member'] for m in a['members'] if m['member'].endswith('.jsonl')]
        if not names:continue
        with zipfile.ZipFile(ROOT/a['path']) as z:
            for name in names:
                raw=z.read(name)
                rawsha=sha(raw)
                for n,line in enumerate(raw.splitlines()):
                    if line.strip():consume(a['scope'],{'path':a['path'],'member':name,'line':n+1,'sha256':rawsha},loads(line))
    bindings=[]
    for c in chains:
        ops=[]
        for t in c['transitions']:
            links=[]
            for e,r in t['classes'].items():
                ps=pairs[(c['scope'],e,r['input_sha256'],r['output_sha256'])]
                need(ps or r['byte_identical'],'CHANGED_OPERATION_WITHOUT_NATIVE_AUDIT',(c['id'],t['from'],t['to'],e))
                links.append(dict(r,entry=e,native_audit_rows=ps,
                                  evidence_kind='native per-class operation audit and exact archived endpoints' if ps else 'byte-identical retained class between exact archived endpoints; no fabricated transformer row'))
            ops.append({'from':t['from'],'to':t['to'],'classes':links,'all_class_links_retained':True})
        bindings.append({'chain':c['id'],'operations':ops})
    # Classpath strings are saved command inputs, not automatically accepted source
    # definitions. Pin their exact present bytes without executing a Java launcher.
    deps=[]
    for c in get('compiler-scopes.json')['scopes']:
        argv=c['recorded_compiler_command'][1:]
        for ref in c['argument_files']:
            if 'member' in ref:
                with zipfile.ZipFile(ROOT/ref['path']) as z:raw=z.read(ref['member'])
            else:raw=ev.raw(ref['path'],ref['sha256'])
            argv+=assemble.argument_lines(raw)
        for i,arg in enumerate(argv[:-1]):
            if arg not in ('-cp','-classpath','--class-path','-processorpath'):continue
            for p in argv[i+1].split(';'):
                p=assemble.norm(p)
                if not p.endswith('.jar'):
                    deps.append({'compiler':c['id'],'path':p,'status':'saved class directory; class bytes bound in archives, not a class gain'})
                    continue
                raw=ev.raw(p)
                deps.append({'compiler':c['id'],'dependency':ev.ref(p),'role':'compile-only dependency or namespace view','new_class_gain':False})
    # Every accepted pipeline stage is now tied to exact operation audit bytes.
    scan.write('operation-class-bindings.json',{'chains':bindings,'namespace_specs':anchors,'tool_and_mapping_anchors':mappingpins,'compiler_view_owner_mappings':renamed,
                                               'scope':'Recorded metadata assertions only; no rerun of inverse, names, fields, frame analysis, or verification.'})
    scan.write('compiler-dependency-bindings.json',{'dependencies':deps})
    scan.write('operation-inputs.json',{'files':list(ev.reads.values()),'additional_before_pins':list(ev.newpins.values()),'unavailable':ev.missing})
    summary={'status':'PASS','chains':len(bindings),'transitions':sum(len(c['operations']) for c in bindings),
             'class_transition_links':sum(len(t['classes']) for c in bindings for t in c['operations']),
             'class_links_with_native_audit_rows':sum(bool(r['native_audit_rows']) for c in bindings for t in c['operations'] for r in t['classes']),
             'namespace_specs':len(anchors),'compiler_dependency_observations':len(deps),'additional_input_pins':len(ev.newpins),
             'new_transformations':0,'new_target_measurements':0}
    scan.write('operation-summary.json',summary);print(json.dumps(summary))

if __name__=='__main__':
    try:main()
    except Exception as exc:
        if not (OWN/'inventory.json').exists():scan.write('operation-failure-'+str(len(list(OWN.glob('operation-failure-*.json')))+1).zfill(3)+'.json',{'status':'FAILED','error':str(exc),'traceback':traceback.format_exc(),'new_transformations':0})
        raise
