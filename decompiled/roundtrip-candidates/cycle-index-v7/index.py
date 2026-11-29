"""New read-only saved-evidence aggregator. Never imports or runs historical code."""
from __future__ import annotations
import sys, json, hashlib, pathlib, datetime, gzip, zipfile, io, struct, re, traceback, time, collections, zlib, shlex

ROOT = pathlib.Path('D:/projects/Lunar-client-crack')
REL = 'decompiled/roundtrip-candidates/cycle-index-v7'
OWN = ROOT / REL
DOC = 'fabric-mod/docs/deobfuscation/roundtrip/cycle-index-v7.md'
COORD = 'decompiled/roundtrip-candidates/cycle-v7-coordination/'
BASE = 'decompiled/roundtrip-candidates/cycle-index-v6/'
FREEZE = 'decompiled/roundtrip-candidates/verified-source-bundle-v7/'
ORIGINAL = '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'
ORACLE = 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'
BASE_SHA = 'c584a0692c5f7619ff26c690ef1709ac473e76283178d31e3f1f95083f4cca29'
PINS = {}
REFS = []

def timestamp(): return datetime.datetime.now(datetime.timezone.utc).isoformat()
def digest(data): return hashlib.sha256(data).hexdigest()
def require(ok, message):
    if not ok: raise ValueError(message)
def canonical(p):
    p = re.sub('/+','/',str(p).replace('\\', '/'))
    root = ROOT.as_posix() + '/'
    if p.lower().startswith(root.lower()): p = p[len(root):]
    return p
def physical(p):
    p = canonical(p)
    return pathlib.Path(p) if re.match(r'^[A-Za-z]:/', p) else ROOT / p
def mutable(p):
    p = canonical(p)
    return p.startswith('.git/') or p in {'.git', '.gitignore', '.gitattributes', 'README.md', 'readme.md'}
def symbolic(p): return any(x in p for x in ['${', '%USER', '<', '>', '*', '?'])
def write(name, value):
    require(not (OWN/'inventory.json').exists(),'sealed index is immutable; no further writes permitted')
    rel = name if name == DOC else REL + '/' + name
    dest = ROOT / rel
    require(rel == DOC or dest.resolve().is_relative_to(OWN.resolve()), 'owned output boundary escape')
    dest.parent.mkdir(parents=True, exist_ok=True)
    if isinstance(value, bytes): dest.write_bytes(value)
    elif isinstance(value, str): dest.write_text(value, encoding='utf-8', newline='\n')
    else: dest.write_text(json.dumps(value, ensure_ascii=True, indent=2) + '\n', encoding='utf-8', newline='\n')
def own(name): return json.loads((OWN/name).read_text('utf-8-sig'))
def load_pins():
    global PINS
    if (OWN/'inputs-before.json').exists(): PINS = {x['path']: x for x in own('inputs-before.json')['files']}
def pin(p, expected=None, role='consumed-input', strict=False):
    p = canonical(p)
    require(not mutable(p), 'current mutable pin forbidden: ' + p)
    require(not symbolic(p), 'symbolic path is not a current pin: ' + p)
    at=timestamp(); data=physical(p).read_bytes(); h=digest(data)
    if strict and expected: require(h == expected, 'sealed input hash drift: ' + p)
    if p in PINS:
        require(PINS[p]['before_sha256']==h, 'input drift after first current pin: '+p)
        if role not in PINS[p]['roles']: PINS[p]['roles'].append(role)
    else: PINS[p]={'path':p,'bytes':len(data),'before_sha256':h,'before_at':at,'roles':[role], 'timing':'Current aggregation pin before parsing/using these file bytes; not historical execution timing.'}
    return data
def read(p):
    p=canonical(p); require(p in PINS, 'input not before-pinned: '+p)
    data=physical(p).read_bytes(); require(digest(data)==PINS[p]['before_sha256'],'current input drift: '+p);return data
def native_json(p): return json.loads(read(p).decode('utf-8-sig'))
def persist_pins(): write('inputs-before.json',{'schema':'cycle-index-v7-current-before-pins','updated_at':timestamp(),'timing':'Coordination and read-only top-level handoff orientation preceded prepare. Each recorded file was hashed before its substantive parsing; late discovery pins keep their actual timestamps. No historical timing is inferred.','files':sorted(PINS.values(),key=lambda x:x['path'])})
def inv_rows(d):
    for key in ['files','artifacts','records','allOwnedDurableArtifacts','entries']:
        if isinstance(d.get(key),list): return d[key]
    raise ValueError('unrecognized sealed inventory schema: '+str(list(d)))
def walk_meta(d, pointer=''):
    yield pointer,d
    if isinstance(d,dict):
        for k,v in d.items(): yield from walk_meta(v,pointer+'/'+str(k).replace('~','~0').replace('/','~1'))
    elif isinstance(d,list):
        for n,v in enumerate(d): yield from walk_meta(v,pointer+'/'+str(n))
def safe_member(name):
    require('\\' not in name and not name.startswith('/') and not re.match(r'^[A-Za-z]:',name),'unsafe ZIP member: '+name)
    require(not any(p in {'.','..'} for p in name.split('/')), 'ZIP traversal: '+name)
def zip_members(data):
    z=zipfile.ZipFile(io.BytesIO(data));seen=set();folded={};total=0
    require(len(z.infolist())<=100000,'ZIP member bound')
    for i in z.infolist():
        safe_member(i.filename);require(i.filename not in seen,'duplicate ZIP member: '+i.filename);seen.add(i.filename)
        require(not i.flag_bits&1,'encrypted ZIP member');require(i.compress_type in {0,8},'unsupported ZIP compression')
        require(i.file_size<=256*1024*1024,'ZIP member size bound');total+=i.file_size
        require(total<=2*1024*1024*1024,'ZIP aggregate expansion bound')
        prior=folded.setdefault(i.filename.casefold(),i.filename)
        require(prior==i.filename or not i.filename.endswith('.class'),'case-colliding class ZIP paths')
        if i.filename.endswith('.class'): require(not i.filename.startswith('META-INF/versions/'),'ambiguous multi-release target archive')
    return z

def prepare():
    require(not (OWN/'sealed-scopes.json').exists(),'prepare already completed')
    launch_data=pin(COORD+'launch-receipt.json',role='canonical-launch')
    launch=json.loads(launch_data); require(len(launch['agents'])==15,'canonical launch must contain exactly fifteen scopes')
    pin(COORD+'README.md',role='coordination-rules')
    pin('lunar-original.jar',ORIGINAL,'original-archive',True)
    pin('fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java',ORACLE,'unchanged-oracle',True)
    pin(BASE+'class-index.json',BASE_SHA,'frozen-baseline',True)
    records=[]
    for a in launch['agents']:
        scope=a['scope']; start='decompiled/roundtrip-candidates/'+scope+'/'
        inv=start+'inventory.json';d=json.loads(pin(inv,role='sealed-terminal-inventory'))
        rows=inv_rows(d);paths=set()
        for f in rows:
            p=canonical(f['path']);require(p.startswith(start) or p=='fabric-mod/docs/deobfuscation/roundtrip/'+scope+'.md' or p.startswith('fabric-mod/tools/deobfuscation/roundtrip-batches/') or (scope=='render-resource-v7' and p.startswith('fabric-mod/build/render-resource-v7-recovery/')),'unexpected sealed inventory ownership: '+p)
            pin(p,f.get('sha256'),'sealed-artifact:'+scope,True);paths.add(p)
        actual={canonical(p) for p in (ROOT/start).rglob('*') if p.is_file()}
        require(actual == {p for p in paths if p.startswith(start)}|{inv},'sealed inventory coverage mismatch: '+scope)
        records.append({'number':a['number'],'scope':scope,'inventory':{'path':inv,'sha256':PINS[inv]['before_sha256']},'artifact_count':len(rows),'all_hashes_checked':True,'all_owned_files_covered':True,'paths':sorted(paths)})
    for p in (ROOT/BASE).iterdir():
        if p.is_file(): pin(canonical(p),role='baseline-index-artifact')
    persist_pins()
    write('sealed-scopes.json',{'launch':{'path':COORD+'launch-receipt.json','sha256':PINS[COORD+'launch-receipt.json']['before_sha256']},'scopes':records})
    write('evidence/prepare.json',{'status':'PASS','scopes':15,'sealed_artifacts':sum(x['artifact_count'] for x in records),'current_pins':len(PINS),'historical_processes_executed':0})
    print(json.dumps({'status':'PASS','phase':'prepare','scopes':15,'sealed_artifacts':sum(x['artifact_count'] for x in records),'pins':len(PINS)}))

def inspect():
    rows=[]
    for sc in own('sealed-scopes.json')['scopes'][:14]:
        docs=[]
        for p in sc['paths']:
            if p.endswith('.json'):
                d=native_json(p); keys=list(d) if isinstance(d,dict) else 'array:'+str(len(d))
                docs.append({'path':p,'keys':keys,'bytes':PINS[p]['bytes']})
        rows.append({'scope':sc['scope'],'documents':docs})
    write('evidence/native-document-schemas.json',{'scopes':rows})
    for r in rows:
        print('\n'+r['scope'])
        for d in r['documents']:
            if any(x in d['path'].lower() for x in ['accept','summary','closure','binding','stages','lineage','source-provenance','compiler','command','trial','ordinary','prun']):print(d['path'],str(d['keys'])[:600],d['bytes'])

def sha_value(x): return isinstance(x,str) and bool(re.fullmatch('[0-9a-fA-F]{64}',x))
def pathlike(x):
    return isinstance(x,str) and len(x)<1200 and ('/' in x or '\\' in x or x in {'lunar-original.jar','README.md','.gitignore','.gitattributes'}) and not any(c in x for c in '\r\n\0') and not x.startswith(('http:','https:'))
def compact_key(k): return re.sub('[^a-z0-9]','',str(k).lower())
def reference_pairs(d):
    for ptr,v in walk_meta(d):
        if not isinstance(v,dict):continue
        norm={compact_key(k):k for k in v}
        # Exact native file reference and historical before/after receipt forms.
        if isinstance(v.get('path'),str):
            for name in ['sha256','beforeSha256','before_sha256','afterSha256','after_sha256']:
                if sha_value(v.get(name)):yield ptr,v['path'],v[name],name
        for k,h in v.items():
            if pathlike(k) and sha_value(h):yield ptr,k,h,'path-key-map'
            if not sha_value(h):continue
            n=compact_key(k)
            if not n.endswith('sha256'):continue
            stem=n[:-6]
            for candidate in [stem,stem+'path',stem+'file',stem+'archive']:
                key=norm.get(candidate)
                if key and pathlike(v[key]):yield ptr,v[key],h,k

def documents():
    for sc in own('sealed-scopes.json')['scopes'][:14]:
        for p in sc['paths']:
            if p.endswith('.json'):
                yield sc['scope'],p,native_json(p)

def native_argv(d):
    exe=d.get('executable')
    if isinstance(exe,dict):exe=exe.get('path')
    if isinstance(exe,str):
        for key in ['arguments','args','argv']:
            if isinstance(d.get(key),list) and all(isinstance(x,str) for x in d[key]):
                a=d[key];return a if a and canonical(a[0])==canonical(exe) else [exe]+a
    for key in ['argv','command']:
        if isinstance(d.get(key),list) and d[key] and all(isinstance(x,str) for x in d[key]):return d[key]
    return None

def discover():
    refs=[];docs=[];commands=[];unhashed_paths=set();scopes=own('sealed-scopes.json')['scopes'][:14]
    for scope,p,d in documents():
        docs.append({'scope':scope,'path':p,'sha256':PINS[p]['before_sha256'],'root_keys':list(d) if isinstance(d,dict) else None})
        for ptr,path,expected,role in reference_pairs(d):
            path=canonical(path); row={'scope':scope,'receipt':p,'pointer':ptr,'path':path,'saved_sha256':expected.lower(),'saved_hash_field':role}
            if mutable(path):
                row['resolution']='EXCLUDED_MAIN_MUTABLE_HISTORY';row['current_sha256_unprotected']=digest(physical(path).read_bytes()) if physical(path).is_file() else None
            elif symbolic(path):row['resolution']='SYMBOLIC_OBSERVATION_NOT_CURRENT_PIN'
            elif physical(path).is_file():
                if path not in PINS:pin(path,role='native-reference:'+scope)
                h=PINS[path]['before_sha256'];row['current_sha256']=h
                row['resolution']='CURRENT_EXACT_PIN' if h==expected.lower() else 'HISTORICAL_VERSION_OR_PATH_REUSE_NEEDS_SNAPSHOT'
            else:row['resolution']='SAVED_REFERENCE_NOT_CURRENT_FILE'
            refs.append(row)
        for ptr,v in walk_meta(d):
            if isinstance(v,str) and pathlike(v) and physical(v.lstrip('@')).is_file() and not mutable(v) and not symbolic(v):
                candidate=canonical(v.lstrip('@'))
                if candidate not in PINS and not candidate.startswith(REL+'/'): unhashed_paths.add(candidate)
        if isinstance(d,dict):
            args=native_argv(d)
            if args:
                commands.append({'scope':scope,'receipt':p,'sha256':PINS[p]['before_sha256'],'argv':args,'native_record':d})
    for p in sorted(unhashed_paths):
        if p not in PINS: pin(p,role='native-path-without-saved-hash')
    # Resolve saved historical versions honestly by exact preserved SHA, never substitute current mutable paths.
    byhash=collections.defaultdict(list)
    for p,f in PINS.items():byhash[f['before_sha256']].append(p)
    for row in refs:
        if row['resolution'] in {'HISTORICAL_VERSION_OR_PATH_REUSE_NEEDS_SNAPSHOT','SAVED_REFERENCE_NOT_CURRENT_FILE'}:
            row['exact_preserved_file_aliases']=byhash.get(row['saved_sha256'],[])
            if row['exact_preserved_file_aliases']: row['resolution']='EXACT_SAVED_BYTE_VERSION_AT_PRESERVED_ALIAS'
    persist_pins()
    write('native-reference-bindings.json',{'schema':'cycle-index-v7-native-references','references':refs,'summary':dict(collections.Counter(x['resolution'] for x in refs))})
    write('native-command-records.json',{'schema':'cycle-index-v7-saved-command-records','records':commands,'executed_by_aggregator':0})
    write('native-documents.json',{'documents':docs})
    print(json.dumps({'phase':'discover','pins':len(PINS),'references':len(refs),'resolutions':dict(collections.Counter(x['resolution'] for x in refs)),'native_command_records':len(commands),'current_additional_files_without_saved_hash':len(unhashed_paths)}))

def class_metadata(data):
    require(len(data)<=16*1024*1024 and data[:4]==b'\xca\xfe\xba\xbe','invalid or oversized class bytes')
    n=0
    def take(k):
        nonlocal n
        require(k>=0 and n+k<=len(data),'truncated class structure');x=data[n:n+k];n+=k;return x
    def u1():return take(1)[0]
    def u2():return struct.unpack('>H',take(2))[0]
    def u4():return struct.unpack('>I',take(4))[0]
    take(4);minor=u2();major=u2();count=u2();cp=[None]*count;i=1
    while i<count:
        t=u1()
        if t==1:cp[i]=take(u2()).decode('utf-8','surrogateescape')
        elif t in {3,4}:take(4)
        elif t in {5,6}:take(8);i+=1
        elif t in {7,8,16,19,20}:cp[i]=(t,u2())
        elif t in {9,10,11,12,17,18}:take(4)
        elif t==15:take(3)
        else:raise ValueError('unknown constant pool tag '+str(t))
        i+=1
    def text(i):require(0<i<count and isinstance(cp[i],str),'invalid UTF8 constant pool reference');return cp[i]
    def owner(i):require(0<i<count and isinstance(cp[i],tuple) and cp[i][0]==7,'invalid class CP reference');return text(cp[i][1])
    flags=u2();this=owner(u2());superidx=u2();supername=owner(superidx) if superidx else None
    take(u2()*2)
    for _ in range(2):
        for j in range(u2()):
            take(6)
            for k in range(u2()):u2();take(u4())
    source=None;inners=[];enclosing=None;attrs=[]
    for j in range(u2()):
        name=text(u2());raw=take(u4());attrs.append(name)
        if name=='SourceFile':require(len(raw)==2,'bad SourceFile');source=text(struct.unpack('>H',raw)[0])
        elif name=='InnerClasses':
            require(len(raw)>=2 and len(raw)==2+8*struct.unpack('>H',raw[:2])[0],'bad InnerClasses')
            for off in range(2,len(raw),8):
                a,b,c,f=struct.unpack('>HHHH',raw[off:off+8]);inners.append({'inner':owner(a) if a else None,'outer':owner(b) if b else None,'inner_name':text(c) if c else None,'flags':f})
        elif name=='EnclosingMethod':require(len(raw)==4,'bad EnclosingMethod');enclosing=owner(struct.unpack('>H',raw[:2])[0])
    require(n==len(data),'class trailing bytes');require(not this.startswith('/') and '..' not in this.split('/'),'unsafe this_class owner')
    return {'this_class':this,'major':major,'minor':minor,'flags':flags,'super':supername,'source_file':source,'inner_classes':inners,'enclosing_class':enclosing,'class_attributes':attrs}

def scan_bytes(data,location,scope,classes,reports,archives,depth=0):
    require(depth<=3,'archive recursion bound')
    if data[:4]==b'\xca\xfe\xba\xbe':
        m=class_metadata(data);entry=m['this_class']+'.class';member=location.get('member',location['path'])
        require(member==entry or member.endswith('/'+entry),'this_class/member mismatch: '+member)
        classes.append({'scope':scope,'location':location,'entry':entry,'sha256':digest(data),'bytes':len(data),'metadata':m});return
    if data[:2]==b'PK':
        z=zip_members(data);members=[];archive_hash=digest(data)
        for i in z.infolist():
            if i.is_dir():continue
            raw=z.read(i);require(len(raw)==i.file_size,'archive size mismatch')
            loc={'path':location['path'],'archive_sha256':archive_hash,'member':(location.get('member','')+'!/' if location.get('member') else '')+i.filename}
            members.append({'entry':i.filename,'sha256':digest(raw),'bytes':len(raw),'crc32':format(i.CRC,'08x')})
            if i.filename.endswith(('.class','.json','.json.gz')):scan_bytes(raw,loc,scope,classes,reports,archives,depth+1)
        archives.append({'scope':scope,'location':location,'sha256':archive_hash,'members':members,'safe_paths_duplicates_crc_sizes_checked':True});return
    gz=False;compressed_hash=None
    if data[:2]==b'\x1f\x8b':
        compressed_hash=digest(data);require(len(data)<128*1024*1024,'gzip compressed bound')
        with gzip.GzipFile(fileobj=io.BytesIO(data)) as g: expanded=g.read(256*1024*1024+1)
        require(len(expanded)<=256*1024*1024,'gzip expansion bound');data=expanded;gz=True
    try:d=json.loads(data.decode('utf-8-sig'))
    except (ValueError,UnicodeError):return
    if isinstance(d,dict) and isinstance(d.get('results'),list) and d.get('policy')=='resolved-class-structure-v1' and 'original_jar_sha256' in d:
        require(d['original_jar_sha256'] in {ORIGINAL,''},'strict report binds unexpected original archive')
        require(d.get('target_classes_loaded_or_executed') is False,'strict report target execution policy drift')
        results=d['results'];entries=[x['entry'] for x in results];require(len(set(entries))==len(entries),'duplicate selected strict results')
        require(d['selected']==len(results),'selected strict result loss')
        statuses=dict(collections.Counter(x['status'] for x in results))
        for name,state in [('matched','MATCH'),('mismatched','MISMATCH'),('unresolved','UNRESOLVED'),('original_missing','ORIGINAL_MISSING')]:
            if name in d:require(d[name]==statuses.get(state,0),'strict status count mismatch '+name)
        meta={k:v for k,v in d.items() if k not in {'results','original_only'}}
        if 'original_only' in d:meta['documented_original_only_omission']={'count':len(d['original_only']),'pointer':'/original_only','full_report_sha256':digest(data),'reason':'Unselected original-only membership; full immutable native report remains source. No selected rows, failures, hashes, errors, differences or limits omitted.'}
        reports.append({'scope':scope,'location':location,'full_source_sha256':digest(data),'full_source_bytes':len(data),'gzip':gz,'compressed_sha256':compressed_hash,'qualifies_main_original_comparison':d['original_jar_sha256']==ORIGINAL,'metadata':meta,'results':results,'statuses':statuses})

def scan():
    classes=[];reports=[];archives=[];paths=set();issues=[]
    for sc in own('sealed-scopes.json')['scopes'][:14]:
        for p in sc['paths']:
            if any(x in p for x in ['/controls/','/fixtures/','/negative-controls/']):
                issues.append({'path':p,'sha256':PINS[p]['before_sha256'],'disposition':'HASH_RETAINED_HISTORICAL_CONTROL_NOT_REPLAYED','qualification':'The first broad parser encountered saved corrupt-crc.zip and rejected its CRC; failure retained. Historical fixture/control inputs are otherwise not parsed or counted as new controls.'});continue
            if p.endswith(('.zip','.jar','.json','.json.gz','.class')):
                scan_bytes(read(p),{'path':p},sc['scope'],classes,reports,archives);paths.add(p)
    # Explicit stage files discovered from saved receipts may remain external ignored outputs.
    for p,f in list(PINS.items()):
        if p in paths or not p.endswith(('.zip','.class')):continue
        scope=next((x['scope'] for x in own('sealed-scopes.json')['scopes'][:14] if x['scope'] in p),None)
        if scope and p.startswith('fabric-mod/build/'):
            scan_bytes(read(p),{'path':p},scope,classes,reports,archives)
    original=zip_members(read('lunar-original.jar'));original_rows=[]
    for i in original.infolist():
        if i.filename.endswith('.class'):
            raw=original.read(i);m=class_metadata(raw);require(i.filename==m['this_class']+'.class','original this_class mismatch')
            original_rows.append({'entry':i.filename,'sha256':digest(raw),'bytes':len(raw),'metadata':m})
    write('class-byte-observations.json',{'schema':'cycle-index-v7-parsed-saved-classes','classes':classes,'target_loading_or_execution':False,'semantic_comparison_performed':False})
    write('original-class-inventory.json',{'archive':'lunar-original.jar','sha256':ORIGINAL,'classes':original_rows,'metadata_only':True})
    write('archive-inventories.json',{'archives':archives,'inventory_claim':'All ZIP members read with CRC, duplicate/case/safe-path/MR and size guards; .class identity parsed, never loaded.'})
    write('strict-report-bindings.json',{'schema':'cycle-index-v7-full-selected-saved-reports','reports':reports,'new_oracle_invocations':0})
    write('historical-fixture-exclusions.json',{'files':issues,'old_test_or_fixture_entrypoints_executed':0,'new_control_count_from_these_files':0})
    print(json.dumps({'phase':'scan','class_byte_observations':len(classes),'archives':len(archives),'reports':len(reports),'gzip_representations':sum(x['gzip'] for x in reports),'original_classes':len(original_rows)}))

def artifact(scope,p):return 'decompiled/roundtrip-candidates/'+scope+'/'+p
def get_artifact(scope,p):return native_json(artifact(scope,p))
def file_ref(p):
    p=canonical(p);require(p in PINS,'unbound file '+p);return {'path':p,'sha256':PINS[p]['before_sha256'],'bytes':PINS[p]['bytes']}
def accepted_proposals():
    proposals=[];unit_claims=[]
    def add(scope,doc,rows,pipeline=None):
        for ptr,row in rows:
            row={'entry':row} if isinstance(row,str) else row
            cls=pipeline or row.get('pipeline') or row.get('classification')
            require(isinstance(cls,str),'no native class classification '+scope)
            cls='ordinary' if 'ordinary' in cls and 'adapted' not in cls else 'adapted'
            proposals.append({'scope':scope,'entry':row['entry'],'pipeline':cls,'native_selection':{'path':artifact(scope,doc),'sha256':PINS[artifact(scope,doc)]['before_sha256'],'pointer':ptr},'native_record':row})
    def unit(scope,doc,ptr,native,entries,source=None,complete=True,owner=None):
        if not entries:return
        owner=owner or entries[0][:-6].split('$')[0]
        s=source if source is not None else native.get('source')
        if isinstance(s,dict):sourcepath=s['path'];sourcehash=s.get('sha256')
        else:sourcepath=s;sourcehash=native.get('sourceSha256') or native.get('source_sha256') or native.get('sha256')
        require(isinstance(sourcepath,str),'missing native unit source '+scope)
        if not sourcepath.startswith(('decompiled/','fabric-mod/','C:','D:')):sourcepath=artifact(scope,sourcepath)
        sourcepath=canonical(sourcepath);require(sourcepath in PINS,'unit source not currently pinned '+sourcepath)
        h=PINS[sourcepath]['before_sha256']
        if sourcehash:require(h==sourcehash,'selected unit source hash differs '+sourcepath)
        unit_claims.append({'scope':scope,'owner':owner,'source':file_ref(sourcepath),'accepted_entries':sorted(entries),'native_complete_claim':complete,'native_closure_record':{'path':artifact(scope,doc),'pointer':ptr,'sha256':PINS[artifact(scope,doc)]['before_sha256']},'native_record':native})
    s='apollo-api-v7';p='accepted-entries.json';d=get_artifact(s,p)
    for kind in ['ordinary','adapted']:add(s,p,[(f'/{kind}/{i}',r) for i,r in enumerate(d[kind])],kind)
    unit(s,p,'/classes',d['ordinary'][0], [r['entry'] for r in d['ordinary']+d['adapted']], d['ordinary'][0]['source'])
    s='apollo-common-v7';p='evidence/outcome.json';d=get_artifact(s,p)
    for i,u in enumerate(d['source_units']):
        add(s,p,[(f'/source_units/{i}/final_results/{j}',r) for j,r in enumerate(u['final_results'])],'adapted')
        unit(s,p,f'/source_units/{i}',u,u['emitted_entries'],'sources/'+u['unit'],u['complete'])
    s='apollo-runtime-v7';p='accepted-adapted-entries.json';d=get_artifact(s,p);add(s,p,[(f'/{i}',r) for i,r in enumerate(d)],'adapted')
    for i,r in enumerate(d):unit(s,p,f'/{i}',r,[r['entry']])
    s='hud-editor-v7';p='evidence/accepted-new-identities.json';d=get_artifact(s,p);add(s,p,[(f'/accepted/{i}',r) for i,r in enumerate(d['accepted'])])
    for i,r in enumerate(d['accepted']):unit(s,p,f'/accepted/{i}',r,r['sourceClosure'])
    s='hud-modules-v7';p='evidence/accepted-new-identities.json';d=get_artifact(s,p);add(s,p,[(f'/entries/{i}',r) for i,r in enumerate(d['entries'])])
    for i,r in enumerate(d['entries']):unit(s,p,f'/entries/{i}',r,r['originalAndEmittedClosure'],r['actualCompilerSnapshot'])
    s='events-payload-v7';p='accepted-adapted-entries.json';d=get_artifact(s,p);add(s,p,[(f'/entries/{i}',r) for i,r in enumerate(d['entries'])])
    for i,r in enumerate(d['sourceClosures']):unit(s,p,f'/sourceClosures/{i}',r,r['emittedEntries'],owner=r['owner'])
    s='lifecycle-settings-v7';p='evidence/source-unit-stage-bindings.json';d=get_artifact(s,p)
    for i,r in enumerate(d['accepted_units']):
        add(s,p,[(f'/accepted_units/{i}/strict_result',dict(r['strict_result'],classification=r['classification']))])
        unit(s,p,f'/accepted_units/{i}',r,r['emitted_entries'],owner=r['owner'])
    s='input-controls-v7';p='evidence/summary.json';d=get_artifact(s,p)
    for i,r in enumerate(d['source_unit_results']):
        result=r['individual_raw_strict_result'] if r['classification']=='ordinary' else r['individual_final_strict_result']
        add(s,p,[(f'/source_unit_results/{i}',dict(r,**result))]);unit(s,p,f'/source_unit_results/{i}',r,r['emitted_source_closure'],owner=r['owner'])
    s='render-resource-v7';p='acceptance.json';d=get_artifact(s,p)
    for kind in ['ordinary','adapted']:add(s,p,[(f'/{kind}/{i}',r) for i,r in enumerate(d[kind])],kind)
    for i,r in enumerate(d['source_units']):
        if r['complete_accepted']:unit(s,p,f'/source_units/{i}',r,r['expected'],complete=True,owner=r['owner'])
    s='render-math-v7';p='evidence/accepted-entries.json';d=get_artifact(s,p);add(s,p,[(f'/entries/{i}',r) for i,r in enumerate(d['entries'])])
    p='evidence/complete-source-closures.json';d=get_artifact(s,p)
    for i,r in enumerate(d['entries']):unit(s,p,f'/entries/{i}',r,r['entries'])
    s='network-rules-v7';p='evidence/new-identities.json';d=get_artifact(s,p)
    add(s,p,[(f'/ordinary_entries/{i}',r) for i,r in enumerate(d['ordinary_entries'])],'ordinary');add(s,p,[(f'/adapted_entries/{i}',r) for i,r in enumerate(d['adapted_entries'])],'adapted')
    p='evidence/source-unit-closures.json';d=get_artifact(s,p)
    for i,r in enumerate(d):
        es=r.get('accepted_entries',r.get('emitted_entries',[]));unit(s,p,f'/{i}',r,es,complete=r['complete'])
    s='client-session-v7';p='accepted-entries.json';d=get_artifact(s,p);add(s,p,[(f'/records/{i}',r) for i,r in enumerate(d['records'])])
    for i,r in enumerate(d['units']):unit(s,p,f'/units/{i}',r,r['entries'],complete=r['complete'])
    s='config-values-v7';p='evidence/accepted-entries.json';d=get_artifact(s,p);add(s,p,[(f'/entries/{i}',r) for i,r in enumerate(d['entries'])])
    for i,r in enumerate(d['entries']):unit(s,p,f'/entries/{i}',r,[r['entry']])
    s='client-values-v7';p='evidence/source-closures.json';d=get_artifact(s,p)
    for i,r in enumerate(d['units']):
        add(s,p,[(f'/units/{i}/entries/{j}',e) for j,e in enumerate(r['entries'])]);unit(s,p,f'/units/{i}',r,[e['entry'] for e in r['entries']],complete=r['complete'])
    return proposals,unit_claims

def command_exit(d):
    for k in ['exit','exit_code','exitCode','code','compile_exit','compilerExit']:
        if isinstance(d.get(k),int):return d[k]
    return None
def expanded_argv(args):
    result=[];argfiles=[]
    for s in args:
        if s.startswith('@'):
            p=canonical(s[1:]);require(p in PINS,'saved argv-file unpinned '+p)
            b=read(p);text=b.decode('utf-16') if b[:2] in {b'\xff\xfe',b'\xfe\xff'} else b.decode('utf-8-sig');text=text.replace('\0','\n')
            result.extend(a or c for a,c in re.findall(r'"([^"]*)"|(\S+)',text));argfiles.append(file_ref(p))
        else:result.append(s)
    return result,argfiles

def commands():
    saved=own('native-command-records.json')['records'];rows=[]
    for cmd in saved:
        d=cmd['native_record'];args=cmd['argv'];p=cmd['receipt'];paired=[];exitcode=command_exit(d)
        for alt in [p.replace('.command.json','.result.json'),p.replace('-command.json','-result.json'),p.replace('.command.json','.invocation.json'),p.replace('.started.json','.json')]:
            if alt!=p and alt in PINS:
                q=native_json(alt);paired.append(file_ref(alt))
                if command_exit(q) is not None:exitcode=command_exit(q)
        if not args:continue
        exe=canonical(args[0]);exe_pin=file_ref(exe) if exe in PINS else None
        full,argfiles=expanded_argv(args)
        sources=[];classpath=[];outdir=None
        for i,a in enumerate(full):
            if a.endswith('.java') and physical(a).is_file():
                pp=canonical(a);sources.append(file_ref(pp) if pp in PINS else {'path':pp,'unbound':True})
            if a in {'-classpath','-cp','--class-path','-processorpath','--processor-path'} and i+1<len(full):
                for pp in full[i+1].split(';'):
                    pp=canonical(pp);classpath.append(file_ref(pp) if pp in PINS else {'path':pp,'kind':'directory-or-unresolved-external-reference'})
            if a=='-d' and i+1<len(full):outdir=canonical(full[i+1])
        exe_name=pathlib.PurePosixPath(exe).name.lower()
        kind='OTHER_SAVED_COMMAND'
        if exe_name=='javac.exe':
            target=any((artifact(cmd['scope'],'') in canonical(x) or ('fabric-mod/build/'+cmd['scope']) in canonical(x)) and x.endswith('.java') for x in full)
            target=target and not any(x in p.lower() for x in ['helper','tool-compile','tools-compile'])
            kind='TARGET_COMPILER' if target else 'HELPER_COMPILER'
        elif 'RecoveredClassVerifier' in args:kind='SAVED_STRICT_ORACLE'
        elif exe_name=='java.exe':kind='SAVED_JAVA_HELPER_OR_INSPECTION'
        if len(args)==2 and args[1] in {'-version','--version'}:kind='VERSION_QUERY'
        rows.append({'scope':cmd['scope'],'receipt':file_ref(p),'paired_results':paired,'kind':kind,'saved_exit':exitcode,'executable':exe_pin or {'path':exe,'not_currently_pinned':True},'argv':args,'expanded_argv':full,'argv_files':argfiles,'current_source_files':sources,'classpath':classpath,'output_directory':outdir,'native_record':d,'executed_by_this_aggregator':False})
    # Nested authentic coordinator compiler/verifier commands are kept as separate saved command bindings.
    for scope,p,d in documents():
        if not isinstance(d,dict) or d.get('schema')!='original-roundtrip-result-v1':continue
        for key,exitkey in [('compiler_command','compile_exit'),('verifier_command','verification_exit')]:
            args=d.get(key)
            if not isinstance(args,list):continue
            full,argfiles=expanded_argv(args)
            rows.append({'scope':scope,'receipt':file_ref(p),'kind':'AUTHENTIC_COORDINATOR_COMPILER' if key=='compiler_command' else 'AUTHENTIC_COORDINATOR_STRICT','saved_exit':d.get(exitkey),'executable':file_ref(canonical(args[0])),'argv':args,'expanded_argv':full,'argv_files':argfiles,'native_record':d,'executed_by_this_aggregator':False})
    write('compiler-command-bindings.json',{'records':rows,'executed_now':0,'warning':'Native command and result representations can be duplicate aliases of one saved invocation. Totals here are record counts, not inferred new or historical invocation counts.'})
    print(json.dumps({'phase':'commands','records':len(rows),'record_kinds':dict(collections.Counter(x['kind'] for x in rows)),'missing_executable_pins':sum(x.get('executable',{}).get('not_currently_pinned',False) for x in rows)}))

def select():
    proposals,claims=accepted_proposals();reports=own('strict-report-bindings.json')['reports'];classes=own('class-byte-observations.json')['classes'];originals={r['entry']:r for r in own('original-class-inventory.json')['classes']}
    byteindex=collections.defaultdict(list);matchindex=collections.defaultdict(list)
    for c in classes:byteindex[c['entry'],c['sha256']].append(c['location'])
    for rep in reports:
        if not rep['qualifies_main_original_comparison']:continue
        for i,r in enumerate(rep['results']):
            if r['status']=='MATCH':matchindex[rep['scope'],r['entry']].append({'report':rep,'result':r,'result_index':i})
    result=[];duplicates=[];conflicts=[]
    for prop in proposals:
        scope,entry=prop['scope'],prop['entry'];native=prop['native_record'];require(entry in originals,'accepted entry outside main original JAR: '+entry)
        hashes=[]
        for k in ['candidate_sha256','candidateSha256','recompiled_sha256','finalClassSha256','adaptedSha256','accepted_sha256']:
            if sha_value(native.get(k)):hashes.append(native[k])
        for k in ['strictResult','strict_result','finalStrict']:
            rr=native.get(k,{});rr=rr.get('result',rr) if isinstance(rr,dict) else {}
            if sha_value(rr.get('recompiled_sha256')):hashes.append(rr['recompiled_sha256'])
        stages=native.get('stages',[])
        if not hashes and stages and isinstance(stages[-1],dict) and sha_value(stages[-1].get('sha256')):hashes.append(stages[-1]['sha256'])
        require(len(set(hashes))<=1,'native final class SHA conflict '+entry)
        matches=[m for m in matchindex[scope,entry] if not hashes or m['result']['recompiled_sha256']==hashes[0]]
        require(matches,'no saved main-original MATCH for selected class '+scope+' '+entry)
        # Prefer the latest explicitly named raw ordinary subset or final adaptation; retain all report representations.
        matches.sort(key=lambda x:('final' in x['report']['location']['path'], 'pruned' in x['report']['location']['path'],x['report']['location']['path']))
        chosen=matches[-1];r=chosen['result'];h=r['recompiled_sha256'];require(r['original_sha256']==originals[entry]['sha256'],'accepted original class hash drift')
        require(byteindex[entry,h],'accepted class bytes have no exact retained archive or file '+scope+' '+entry)
        units=[u for u in claims if u['scope']==scope and entry in u['accepted_entries']];require(len(units)==1,'selected source unit ambiguity '+entry)
        group='authentic-coordinator' if scope=='network-rules-v7' and prop['pipeline']=='ordinary' else 'manual-command' if prop['pipeline']=='ordinary' else 'manual-source-derived-adapted'
        if group=='authentic-coordinator':
            auth=get_artifact(scope,'evidence/final-registered/report.json')
            require(auth['status']=='STRUCTURAL_MATCH' and auth['compile_exit']==0 and auth['verification_exit']==0 and auth['policy']=='resolved-class-structure-v1' and entry in auth['generated_class_entries'] and auth['classfile_rewriting'] is False,'registered manifest without authentic successful coordinator proof')
        row={**prop,'provenance_kind':group,'original_archive_sha256':ORIGINAL,'original_class_sha256':r['original_sha256'],'candidate_sha256':h,'source':units[0]['source'],'original_binary_owner':entry[:-6],'strict_result':r,'strict_report':{'location':chosen['report']['location'],'full_source_sha256':chosen['report']['full_source_sha256'],'result_pointer':'/results/'+str(chosen['result_index'])},'exact_candidate_locations':byteindex[entry,h],'all_saved_matching_representation_links':[{'location':m['report']['location'],'source_sha256':m['report']['full_source_sha256'],'candidate_sha256':m['result']['recompiled_sha256']} for m in matches],'new_class_measurement_by_aggregator':False,'first_accepted_cycle':7}
        result.append(row)
    per_entry=collections.defaultdict(list)
    for r in result:per_entry[r['entry']].append(r)
    for entry,rs in per_entry.items():
        if len(rs)>1:
            duplicates.append({'entry':entry,'scopes':[r['scope'] for r in rs],'pipelines':[r['pipeline'] for r in rs]})
            if len({(r['pipeline'],r['candidate_sha256'],r['source']['sha256']) for r in rs})>1:conflicts.append({'entry':entry,'records':rs})
    require(not conflicts,'conflicting selected native claims; see readback before promotion')
    finalnew=[rs[0] for rs in per_entry.values()];selected={r['entry']:r for r in finalnew};units=[]
    for u in claims:
        owner=u['owner'];original_set=sorted(e for e in originals if e==owner+'.class' or e.startswith(owner+'$'))
        require(original_set,'unit owner absent from original archive '+owner)
        matched=sorted(e for e in u['accepted_entries'] if e in selected and selected[e]['scope']==u['scope'])
        complete=matched==original_set
        require(complete==u['native_complete_claim'],'native completeness differs from full original nesting closure '+owner)
        pipelines=[selected[e]['pipeline'] for e in matched];classification='mixed' if len(set(pipelines))>1 else pipelines[0]
        units.append({**u,'original_complete_nested_anonymous_scope':original_set,'verified_accepted_entries':matched,'complete':complete,'individual_only':not complete,'unit_classification':classification,'missing_or_unaccepted_siblings':sorted(set(original_set)-set(matched)),'all_original_class_shas':{e:originals[e]['sha256'] for e in original_set}})
    baseline=native_json(BASE+'class-index.json')['classes'];require(len(baseline)==330,'baseline class loss')
    baseline_map={c['entry']:c for c in baseline};overlap=sorted(set(baseline_map)&set(selected));require(not overlap,'new native claims overlap frozen baseline; retain conflict for review')
    cumulative=baseline+sorted(finalnew,key=lambda r:r['entry']);ordinary=[r for r in cumulative if r['pipeline']=='ordinary'];adapted=[r for r in cumulative if r['pipeline']=='adapted']
    require(len(cumulative)==len({r['entry'] for r in cumulative}) and not set(r['entry'] for r in ordinary)&set(r['entry'] for r in adapted),'cumulative partition failure')
    summary={'baseline_ordinary':204,'baseline_coordinator':190,'baseline_manual':14,'baseline_adapted':126,'baseline_union':330,'new_ordinary':sum(r['pipeline']=='ordinary' for r in finalnew),'new_adapted':sum(r['pipeline']=='adapted' for r in finalnew),'new_union':len(finalnew),'new_coordinator_ordinary':sum(r['provenance_kind']=='authentic-coordinator' for r in finalnew),'cumulative_ordinary':len(ordinary),'cumulative_adapted':len(adapted),'cumulative_union':len(cumulative),'new_selected_source_units':len(units),'new_complete_source_units':sum(u['complete'] for u in units),'new_individual_only_source_units':sum(u['individual_only'] for u in units),'new_wholly_ordinary_complete_units':sum(u['complete'] and u['unit_classification']=='ordinary' for u in units),'new_mixed_complete_units':sum(u['complete'] and u['unit_classification']=='mixed' for u in units),'new_wholly_adapted_complete_units':sum(u['complete'] and u['unit_classification']=='adapted' for u in units),'new_class_measurements_by_aggregator':0,'proposed_count':len(proposals),'duplicate_selection_identities':len(duplicates),'baseline_overlap':overlap,'conflicts':conflicts}
    summary['cumulative_coordinator_ordinary']=190+summary['new_coordinator_ordinary'];summary['cumulative_manual_ordinary']=len(ordinary)-summary['cumulative_coordinator_ordinary']
    write('new-class-bindings.json',{'summary':summary,'classes':sorted(finalnew,key=lambda r:r['entry'])})
    write('class-index.json',{'schema':'cumulative-saved-class-index-v7','summary':summary,'frozen_baseline':file_ref(BASE+'class-index.json'),'classes':cumulative,'duplicates':duplicates,'baseline_records_preserved_exactly':True,'coordinator_import_or_join_performed':False})
    write('source-unit-closures.json',{'summary':summary,'units':units,'qualifications':'Class-level ordinary classification does not promote a mixed source unit. Complete units are derived by exact original owner/nested membership; command success and whole-scope comparison remain separate qualifications.'})
    write('deduplication-and-conflicts.json',{'selection_proposals':len(proposals),'unique_new_entries':len(finalnew),'duplicates':duplicates,'overlap_with_frozen_baseline':overlap,'conflicts':conflicts,'predicted_claims_are_not_an_acceptance_rule':{'ordinary':47,'adapted':72},'arithmetic_difference':{'ordinary':summary['new_ordinary']-47,'adapted':summary['new_adapted']-72}})
    print(json.dumps({'phase':'select',**summary}))

def scope_key(p):
    q=p.lower()
    if 'final-ordinary' in q:return 'final-ordinary'
    if 'final-registered' in q:return 'final-registered'
    if 'final-subset' in q:return 'final-subset'
    m=re.search(r'trial[-/]?0?(\d+)',q)
    if m:return 'trial-'+m[1]
    m=re.search(r'/trials/0?(\d+)-',q)
    if m:return 'trial-'+m[1]
    m=re.search(r'/0?(\d+)-(?:compile|inputs)',q)
    return 'trial-'+m[1] if m else None
def closure_identity(owner,entries):return sorted(e for e in entries if e==owner+'.class' or e.startswith(owner+'$'))
def saved_file_bytes(loc):
    data=read(loc['path'])
    if 'member' not in loc:return data
    for member in loc['member'].split('!/'):
        with zip_members(data) as z:data=z.read(member)
    return data

def bind():
    classobs=own('class-byte-observations.json')['classes'];reports=own('strict-report-bindings.json')['reports'];archives=own('archive-inventories.json')['archives'];cmds=own('compiler-command-bindings.json')['records'];refs=own('native-reference-bindings.json')['references'];units=own('source-unit-closures.json')['units'];newclasses=own('new-class-bindings.json')['classes']
    classhash=collections.defaultdict(list);classby_scope=collections.defaultdict(list)
    for c in classobs:classhash[c['sha256']].append(c);classby_scope[c['scope']].append(c)
    reporthash=collections.defaultdict(list)
    for rep in reports:reporthash[rep['full_source_sha256']].append(rep)
    reference_checks=[]
    for r in refs:
        if r['resolution']!='SAVED_REFERENCE_NOT_CURRENT_FILE':continue
        h=r['saved_sha256'];matches=classhash.get(h)
        if matches:
            reference_checks.append({**r,'resolved_as':'EXACT_ARCHIVED_CLASS_BYTES_NOT_CONTAINER_FILE_SHA','class_bindings':[{'entry':c['entry'],'location':c['location']} for c in matches]})
        elif h in reporthash:
            reference_checks.append({**r,'resolved_as':'LOSSLESS_COMPLETE_REPORT_GZIP_EXPANSION','report_bindings':[{'location':p['location'],'full_source_sha256':p['full_source_sha256']} for p in reporthash[h]]})
        else:reference_checks.append({**r,'resolved_as':'UNRESOLVED_SAVED_REFERENCE_NOT_PROMOTED'})
    require(not any(r['resolved_as'].startswith('UNRESOLVED') for r in reference_checks),'unresolved selected native reference remains')
    # Pin and parse exact explicitly named target-compiler output directories. Never enumerate another scope.
    compiler_groups=collections.defaultdict(list)
    for c in cmds:
        if c['kind'] in {'TARGET_COMPILER','AUTHENTIC_COORDINATOR_COMPILER'}:
            compiler_groups[c['scope'],tuple(c['expanded_argv'])].append(c)
    compiler_scopes=[];late_classes=[]
    for (scope,argv),representations in compiler_groups.items():
        completed=[c for c in representations if isinstance(c['saved_exit'],int)]
        if not completed:continue
        require(len({c['saved_exit'] for c in completed})==1,'contradictory saved compiler exits')
        c=completed[0];args=list(argv);srcpaths=[canonical(a) for a in args if a.endswith('.java')];outdir=None
        if '-d' in args:outdir=canonical(args[args.index('-d')+1])
        require(srcpaths,'saved target compiler has no expanded source arguments')
        sources=[]
        for p in srcpaths:
            versions=[r for r in refs if r['scope']==scope and r['path']==p and (r['receipt']==c['receipt']['path'] or scope_key(r['receipt'])==scope_key(c['receipt']['path']))]
            sources.append({'compiler_argv_path':p,'current_pin':file_ref(p) if p in PINS else None,'saved_exact_version_references':versions,'timing':'Saved source snapshots and command-bound versions take precedence over a reused current argv path.'})
        emitted=[]
        if outdir and physical(outdir).is_dir():
            require(outdir.startswith('fabric-mod/build/') and (scope in outdir or scope=='apollo-api-v7'),'compiler output ownership guard')
            paths=list(physical(outdir).rglob('*.class'));require(len(paths)<=1000,'target output class-count bound')
            for p in paths:
                q=canonical(p);data=pin(q,role='exact-saved-compiler-output-directory:'+scope);m=class_metadata(data);entry=m['this_class']+'.class';require(q.endswith('/'+entry),'compiler emitted this_class/path mismatch')
                h=digest(data);retained=[x['location'] for x in classhash.get(h,[]) if x['entry']==entry]
                require(retained,'compiler emitted class lacks saved archive byte representation '+q)
                emitted.append({'entry':entry,'sha256':h,'bytes':len(data),'current_path':q,'durable_byte_bindings':retained})
                late_classes.append({'scope':scope,'location':{'path':q},'entry':entry,'sha256':h,'bytes':len(data),'metadata':m})
        else:
            # External directories may have been removed; complete sealed archives remain the authority.
            candidates=[a for a in archives if a['scope']==scope and ('raw' in a['location']['path'] or 'source-derived' in a['location']['path']) and (scope_key(a['location']['path'])==scope_key(c['receipt']['path']) or scope in {'apollo-api-v7','apollo-common-v7','apollo-runtime-v7'})]
            for a in candidates:
                for m in a['members']:
                    if m['entry'].endswith('.class'):
                        found=[x for x in classhash.get(m['sha256'],[]) if x['scope']==scope]
                        if found:emitted.append({'entry':found[0]['entry'],'sha256':m['sha256'],'bytes':m['bytes'],'durable_byte_bindings':[x['location'] for x in found]})
            emitted=list({(x['entry'],x['sha256']):x for x in emitted}.values())
        compiler_scopes.append({'scope':scope,'scope_id':scope_key(c['receipt']['path']) or ('carried-historical-typed-helpers' if scope=='apollo-api-v7' else 'hypothesis-1' if scope=='apollo-runtime-v7' else 'authentic-common-runner'),'saved_exit':c['saved_exit'],'compiler':c['executable'],'argv':args,'argv_files':c['argv_files'],'native_command_representations':[x['receipt'] for x in representations],'source_versions':sources,'current_output_directory':outdir,'complete_emitted_inventory':sorted(emitted,key=lambda x:x['entry']),'emitted_count':len(emitted),'failed':c['saved_exit']!=0,'zero_output':not emitted,'historical_carried_bytes_not_new_compile':scope=='apollo-api-v7','whole_compiler_success':c['saved_exit']==0,'aggregator_compiler_executions':0})
    # Strict results bind both original and candidate bytes, including every non-MATCH row's available endpoints.
    originals={r['entry']:r for r in own('original-class-inventory.json')['classes']};reportchecks=[];selectedfails=[]
    for rep in reports:
        bound=[]
        for idx,r in enumerate(rep['results']):
            entry=r['entry'];og=r.get('original_sha256');candidate=r.get('recompiled_sha256');origok=not rep['qualifies_main_original_comparison'] or not og or (entry in originals and originals[entry]['sha256']==og)
            require(origok,'saved report original class SHA mismatch')
            matches=[c for c in classhash.get(candidate,[]) if c['entry']==entry] if candidate else []
            # The preservation-only comparison uses no main-JAR original; its result is never used for acceptance.
            require(not candidate or matches,'saved selected candidate bytes absent '+rep['location']['path']+' '+entry)
            bound.append({'entry':entry,'candidate_sha256':candidate,'exact_candidate_locations':[c['location'] for c in matches],'original_hash_verified':origok})
            if r['status']!='MATCH':selectedfails.append({'scope':rep['scope'],'report_location':rep['location'],'full_source_sha256':rep['full_source_sha256'],'result_pointer':'/results/'+str(idx),'result':r,'errors':rep['metadata'].get('errors',[]),'limits':rep['metadata'].get('limits',[]),'qualifies_main_original_comparison':rep['qualifies_main_original_comparison']})
        reportchecks.append({'location':rep['location'],'full_source_sha256':rep['full_source_sha256'],'selected':len(rep['results']),'class_hash_joins':bound,'gzip_crc_and_footer_checked':rep['gzip'],'policy':rep['metadata']['policy'],'original_archive_binding':rep['metadata']['original_jar_sha256']})
    # Every gzip full-source receipt must name the actual expanded raw bytes, not a selected projection.
    compression=[]
    for scope,p,d in documents():
        if isinstance(d,dict) and 'compression' in p and sha_value(d.get('original_sha256')):
            h=d['original_sha256'];matches=reporthash.get(h,[]);require(matches,'lossless gzip original full-source SHA missing '+p)
            cp=d.get('compressed_path');compressed=d.get('compressed_sha256')
            require(cp in PINS and PINS[cp]['before_sha256']==compressed,'compressed report container SHA differs')
            require(any(m['gzip'] and m['compressed_sha256']==compressed for m in matches),'gzip receipt not bound to complete lossless report')
            compression.append({'receipt':file_ref(p),'compressed':file_ref(cp),'full_source_sha256':h,'full_source_bytes':matches[0]['full_source_bytes'],'all_selected_rows_preserved':True})
    # Preserve every native chain; validate native per-class input/output SHA endpoints without running transformations.
    links=[];unavailable=[];timing=[];repair_docs=[];emission_joins=[];source_snapshots=[]
    for scope,p,d in documents():
        if any(k in p.lower() for k in ['repair','hypothes','selection','bytecode','source-closure','stage','provenance']):repair_docs.append(file_ref(p))
        if p.endswith('protected-hashes.json'):timing.append({'scope':scope,'receipt':file_ref(p),'native_receipt':d,'claim':'Original timing retained verbatim; current rehashing does not promote late/after-only history.'})
        for ptr,v in walk_meta(d):
            if not isinstance(v,dict):continue
            norm={compact_key(k):k for k in v};entry=v.get('entry') or v.get('class_entry')
            ik=next((norm[k] for k in ['inputsha256','beforesha256'] if k in norm),None);ok=next((norm[k] for k in ['outputsha256','aftersha256'] if k in norm),None)
            if entry and ik and ok and sha_value(v[ik]) and sha_value(v[ok]) and classhash.get(v[ik]) and classhash.get(v[ok]):
                links.append({'scope':scope,'native_receipt':file_ref(p),'pointer':ptr,'entry':entry,'input_sha256':v[ik],'output_sha256':v[ok],'byte_identical':v[ik]==v[ok],'native_operation':v,'input_classes':[{'entry':c['entry'],'location':c['location']} for c in classhash[v[ik]]],'output_classes':[{'entry':c['entry'],'location':c['location']} for c in classhash[v[ok]]]})
    for p,f in PINS.items():
        if p.endswith('.java') and any(artifact(s['scope'],'') in p for s in own('sealed-scopes.json')['scopes'][:14]):source_snapshots.append({'path':p,'sha256':f['before_sha256'],'bytes':f['bytes'],'role':'saved-source-or-tool-snapshot; selected roles separately indexed'})
    # Attach each selected unit to authentic successful compiler evidence. Namespace sources remain explicitly adapted.
    unit_bindings=[]
    for u in units:
        sc=[c for c in compiler_scopes if c['scope']==u['scope'] and c['saved_exit']==0]
        exact=[];owner=[]
        for c in sc:
            if any((s['current_pin'] and s['current_pin']['sha256']==u['source']['sha256']) or any(r['saved_sha256']==u['source']['sha256'] for r in s['saved_exact_version_references']) for s in c['source_versions']):exact.append(c)
            if any(s['compiler_argv_path'].endswith('/'+u['owner']+'.java') for s in c['source_versions']):owner.append(c)
        chosen=exact or owner
        require(chosen,'selected unit has no authentic successful compiler source scope '+u['owner'])
        native_comp=u['native_record'].get('compiler') or u['native_record'].get('compilerCommand') or u['native_record'].get('finalCompilerInvocation')
        if isinstance(native_comp,dict):native_comp=native_comp.get('path')
        if native_comp:
            preferred=[c for c in chosen if any(r['path']==native_comp for r in c['native_command_representations'])]
            if preferred:chosen=preferred
        unit_bindings.append({'scope':u['scope'],'owner':u['owner'],'source':u['source'],'complete':u['complete'],'unit_classification':u['unit_classification'],'source_binding':'EXACT_SOURCE_SHA' if exact else 'EXACT_OWNER_WITH_NATIVE_NAMESPACE_SOURCE_PROVENANCE','successful_compiler_scopes':[{'scope_id':c['scope_id'],'native_commands':c['native_command_representations'],'saved_exit':c['saved_exit'],'emitted_count':c['emitted_count']} for c in chosen],'does_not_imply_whole_strict_scope_success':True,'native_unit_provenance':u['native_closure_record']})
    base_units=native_json(BASE+'cumulative-source-version-index.json')['units'];merged=[];keys=set()
    for b in base_units:
        key=(tuple(b['declared_owners']),b['source_sha256']);require(key not in keys,'baseline version duplicate');keys.add(key);merged.append({**b,'carried_final_sixth_baseline':True})
    version_overlaps=[]
    for u in units:
        key=((u['owner'],),u['source']['sha256'])
        if key in keys:version_overlaps.append({'owner':u['owner'],'sha256':u['source']['sha256']});continue
        keys.add(key);merged.append({'declared_owners':[u['owner']],'source_sha256':u['source']['sha256'],'selected_identities':u['accepted_entries'],'expected_original_owner_and_siblings':u['original_complete_nested_anonymous_scope'],'complete_source_proof':u['complete'],'observations':[u],'carried_final_sixth_baseline':False})
    sourcesummary={'selected_source_byte_versions':len(merged),'lexical_source_units':len({tuple(u['declared_owners']) for u in merged}),'complete_source_byte_versions':sum(u['complete_source_proof'] for u in merged),'individual_only_source_versions':sum(not u['complete_source_proof'] for u in merged),'new_version_overlaps':version_overlaps}
    persist_pins()
    write('reference-resolution-audit.json',{'resolutions':reference_checks,'remaining_unresolved':0})
    write('compiler-scopes.json',{'scopes':compiler_scopes,'summary':{'saved_target_compiler_scopes_in_new_handoffs':len(compiler_scopes),'carried_historical_scopes':sum(c['historical_carried_bytes_not_new_compile'] for c in compiler_scopes),'failed':sum(c['failed'] for c in compiler_scopes),'zero_output':sum(c['zero_output'] for c in compiler_scopes)},'not_new_executions':True})
    write('compiler-output-readback.json',{'classes':late_classes})
    write('report-class-hash-joins.json',{'reports':reportchecks})
    write('all-failed-selected-observations.json',{'observations':selectedfails,'full_errors_hashes_and_saved_capped_differences_preserved':True,'observations_include_duplicate_lossless_representations':True})
    write('lossless-full-report-checks.json',{'checks':compression,'gzip_report_representations':[{'location':r['location'],'compressed_sha256':r['compressed_sha256'],'full_source_sha256':r['full_source_sha256'],'bytes':r['full_source_bytes']} for r in reports if r['gzip']]})
    write('native-transformation-link-bindings.json',{'native_link_references':links,'noops_retained':sum(l['byte_identical'] for l in links),'count_qualification':'Native reference rows can repeat the same audited operation in several sealed documents; these are not a unique operation count. Canonical chain documents and whole archive inventories remain authoritative.','new_transformations':0})
    write('historical-timing-receipts.json',{'receipts':timing,'baseline_timing_sources':[file_ref(FREEZE+'protected-before.json'),file_ref(FREEZE+'supplemental-protected-before.json'),file_ref(FREEZE+'evidence/environment-after-only.json')]})
    write('source-and-bytecode-repair-provenance.json',{'native_documents':repair_docs,'source_snapshots':source_snapshots,'qualification':'Immutable source snapshots, native original-bytecode/disassembly witnesses, repair/spec records and compiler binding are saved evidence. No fresh repair, source/bytecode transformation or semantic equivalence was performed.'})
    write('source-compiler-bindings.json',{'units':unit_bindings})
    write('cumulative-source-version-index.json',{'summary':sourcesummary,'units':merged})
    print(json.dumps({'phase':'bind','native_refs_resolved':len(reference_checks),'target_compiler_scopes':len(compiler_scopes),'failed_compiler_scopes':sum(c['failed'] for c in compiler_scopes),'failed_report_rows':len(selectedfails),'native_link_reference_rows':len(links),'source_compiler_unit_bindings':len(unit_bindings),'cumulative_sources':sourcesummary,'current_pins':len(PINS)}))

def graph():
    obs=own('class-byte-observations.json')['classes'];archives=own('archive-inventories.json')['archives'];reports=own('strict-report-bindings.json')['reports'];nodes=[];edges=[]
    def node(s,label,p,prefix='',kind='target-stage'):
        p=artifact(s,p);aa=[a for a in archives if a['location']['path']==p];require(len(aa)==1,'stage archive missing or ambiguous '+p)
        cls=[c for c in obs if c['location']['path']==p and c['location'].get('member','').startswith(prefix)]
        vals={c['entry']:c['sha256'] for c in cls};require(len(vals)==len(cls),'stage archive has duplicate logical class owners')
        n={'id':s+':'+label,'scope':s,'label':label,'kind':kind,'archive':file_ref(p),'member_prefix':prefix,'complete_class_inventory':[{'entry':c['entry'],'sha256':c['sha256'],'bytes':c['bytes'],'member':c['location']['member']} for c in sorted(cls,key=lambda c:c['entry'])],'class_count':len(vals)}
        nodes.append(n);return n
    def edge(a,b,operation='TRANSFORMATION',renames=None,failed=False):
        before={c['entry']:c for c in a['complete_class_inventory']};after={c['entry']:c for c in b['complete_class_inventory']};renames=renames or {}
        mapped={renames.get(e,e):e for e in before};require(len(mapped)==len(before),'stage owner collision')
        if operation=='TRANSFORMATION' and not failed:require(set(mapped)==set(after),'complete transform scope inventory mismatch '+a['id']+' -> '+b['id'])
        links=[]
        for dst,src in mapped.items():
            if dst in after:links.append({'input_entry':src,'output_entry':dst,'input_sha256':before[src]['sha256'],'output_sha256':after[dst]['sha256'],'byte_identical':before[src]['sha256']==after[dst]['sha256']})
        gates=[]
        if not failed:
            for r in reports:
                if r['scope']!=b['scope'] or not r['qualifies_main_original_comparison']:continue
                rr={x['entry']:x.get('recompiled_sha256') for x in r['results']}
                if rr=={k:v['sha256'] for k,v in after.items()}:gates.append({'location':r['location'],'full_source_sha256':r['full_source_sha256'],'statuses':r['statuses'],'selected_scope_matches':r['metadata']['selected_scope_matches']})
        require(not failed or not gates,'failed transform output must never be oracle gated')
        edges.append({'input':a['id'],'output':b['id'],'scope':a['scope'],'kind':operation,'failed_transform':failed,'input_count':len(before),'output_count':len(after),'complete_join':set(mapped)==set(after),'removed_or_unemitted_entries':sorted(set(mapped)-set(after)),'added_entries':sorted(set(after)-set(mapped)),'class_links':links,'byte_identical_links':sum(x['byte_identical'] for x in links),'saved_strict_scope_bindings':gates,'qualification':'Preserved failed transform output is never treated as a successful transform or oracle-gated scope.' if failed else 'Scope selection/composition and cross-compiler carries remain distinct from actual transformations.'})
    s='apollo-api-v7';historical=node(s,'historical-all50','evidence/carry/historical-complete-50-emitted-classes.zip',kind='historical-complete-compiler-scope');a=node(s,'raw-selected2','evidence/carry/raw-complete-two-class-closure.zip');edge(historical,a,'EXPLICIT_UNIT_SELECTION');b=node(s,'pruned','evidence/adapted/whole-stage-output.zip');edge(a,b)
    s='apollo-common-v7';a=node(s,'raw','evidence/trials/entity-explicit-returns-validated/source-derived-classes.zip');b=node(s,'pruned','evidence/trials/entity-explicit-returns-validated/pruned-classes.zip');edge(a,b)
    s='apollo-runtime-v7';a=node(s,'raw','evidence/trials/hypothesis-1/emitted-classes.zip');b=node(s,'pruned','evidence/adapted/whole-stage-output.zip');edge(a,b)
    s='hud-editor-v7';a=node(s,'raw3','evidence/classes/trial-01-raw.zip');b=node(s,'inverse3','evidence/classes/trial-01-inverse.zip');edge(a,b);c=node(s,'item-inverse','evidence/classes/trial-01-item-inverse.zip');edge(b,c,'EXPLICIT_UNIT_SELECTION');d=node(s,'item-named','evidence/classes/trial-01-item-named.zip');edge(c,d);e=node(s,'item-pruned','evidence/classes/trial-01-item-pruned.zip');edge(d,e);f=node(s,'full-final3','evidence/classes/trial-01-full-final.zip');edge(b,f,'REINTEGRATION_WITH_UNSUPPORTED_CARRIES')
    s='hud-modules-v7';node(s,'trial1-failed-raw','evidence/class-zips/trial-01-raw.zip',kind='failed-compiler-output');st=[node(s,'trial2-'+x,'evidence/class-zips/trial-02-'+x+'.zip') for x in ['raw','inverse','named','pruned']]
    for a,b in zip(st,st[1:]):edge(a,b)
    s='events-payload-v7';node(s,'trial1-failed-raw','evidence/01-raw-classes.zip',kind='failed-compiler-output')
    for t in ['02','03']:
        st=[node(s,t+'-'+x,'evidence/'+t+'-'+x+'-classes.zip') for x in ['raw','types','frames']]
        for a,b in zip(st,st[1:]):edge(a,b)
    s='lifecycle-settings-v7';p='class-and-full-report-proof.zip';node(s,'trial1-raw',p,'trial-01/raw/');zero=get_artifact(s,'evidence/trial-02-emitted.json');require(zero['compiler_exit']==1 and zero['emitted']==[],'zero-output native compiler evidence differs');nodes.append({'id':s+':trial2-failed-zero-output','scope':s,'label':'trial2-failed-zero-output','kind':'failed-compiler-zero-output','native_zero_output_receipt':file_ref(artifact(s,'evidence/trial-02-emitted.json')),'complete_class_inventory':[],'class_count':0});a=node(s,'trial3-failed-raw',p,'trial-03/raw/',kind='failed-compiler-output');b=node(s,'final-subset-raw',p,'final-subset/raw/');edge(a,b,'INDEPENDENT_RECOMPILE_CARRY');c=node(s,'final-subset-restored',p,'final-subset/restored/classes/');edge(b,c);d=node(s,'final-subset-named',p,'final-subset/named/');edge(c,d)
    s='input-controls-v7';a=node(s,'raw','evidence/all-build-outputs.zip','trial-01-raw/');b=node(s,'pruned','evidence/all-build-outputs.zip','trial-01-pruned/');edge(a,b)
    s='render-resource-v7';node(s,'trial1-failed-raw','evidence/classes/trial01-raw.zip',kind='failed-compiler-output');a=node(s,'trial2-raw','evidence/classes/trial02-raw.zip');b=node(s,'trial2-inverse','evidence/classes/trial02-inverse.zip');edge(a,b);c=node(s,'trial2-pruning-input','evidence/classes/trial02-pruning-input.zip');edge(b,c,'EXPLICIT_UNIT_SELECTION');d=node(s,'trial2-pruned','evidence/classes/trial02-pruned.zip');edge(c,d)
    a=node(s,'trial3-raw','evidence/classes/trial03-raw.zip');b=node(s,'trial3-inverse','evidence/classes/trial03-inverse.zip');edge(a,b);c=node(s,'trial3-pruning-input','evidence/classes/trial03-pruning-input.zip');edge(b,c,'BYTE_IDENTICAL_INPUT_SNAPSHOT');d=node(s,'trial3-rejected-pruning-output','evidence/classes/trial03-pruned.zip',kind='failed-transform-output');edge(c,d,failed=True);node(s,'final-ordinary-raw','evidence/classes/final-ordinary-raw.zip')
    s='render-math-v7';node(s,'trial1-raw','evidence/trial-01-all-emitted-and-tool-classes.zip','trial-01-classes/');a=node(s,'trial2-raw','evidence/trial-02-initial-emitted-and-tool-classes.zip','trial-02-raw/');b=node(s,'trial2-restored','evidence/trial-02-restored-stage.zip','classes/');m=get_artifact(s,'evidence/trial-02-class-stage-chains.json');renames={r['raw']['entry']:r['restored']['entry'] for r in m['chains']};edge(a,b,renames=renames);c=node(s,'trial2-pruned','evidence/trial-02-pruned-stage.zip');edge(b,c)
    s='network-rules-v7';node(s,'trial1-failed-raw','evidence/trial-01-raw-classes.zip',kind='failed-compiler-output');st=[node(s,'trial2-'+x,'evidence/trial-02-'+x+'-classes.zip') for x in ['raw','namespace','named','fields','pruned']]
    rename={a['temporary']+'.class':a['original']+'.class' for a in get_artifact(s,'specs/namespace.json')['aliases']}
    for i,(a,b) in enumerate(zip(st,st[1:])):edge(a,b,renames=rename if i==0 else None)
    node(s,'trial3-failed-raw','evidence/trial-03-raw-classes.zip',kind='failed-compiler-output');node(s,'final-registered-raw','evidence/final-registered-raw-classes.zip')
    s='client-session-v7';node(s,'trial1-failed-raw','evidence/trials/01-raw/emitted.zip',kind='failed-compiler-output');a=node(s,'trial2-raw','evidence/trials/02-source-structure/emitted.zip');b=node(s,'pruned','evidence/adapt02/emitted.zip');edge(a,b)
    s='config-values-v7';node(s,'raw','evidence/classes/trial01-raw-compiler.zip')
    s='client-values-v7';node(s,'trial1-raw','evidence/trials/trial01/raw-classes.zip');node(s,'trial2-raw','evidence/trials/trial02/raw-classes.zip');a=node(s,'trial3-raw','evidence/trials/trial03/raw-classes.zip');b=node(s,'named','evidence/adaptations/named-classes.zip');edge(a,b);c=node(s,'pruned','evidence/adaptations/pruned-classes.zip');edge(b,c)
    # Exact archive-set joins back to every compiler output inventory, not merely accepted class projections.
    joins=[]
    for c in own('compiler-scopes.json')['scopes']:
        expected={(x['entry'],x['sha256']) for x in c['complete_emitted_inventory']};possible=[]
        for n in nodes:
            if n['scope']==c['scope'] and {(x['entry'],x['sha256']) for x in n['complete_class_inventory']}==expected:possible.append(n['id'])
        require(possible,'full compiler output inventory has no exact saved stage join '+c['scope']+' '+c['scope_id'])
        joins.append({'scope':c['scope'],'native_commands':c['native_command_representations'],'saved_exit':c['saved_exit'],'emitted_count':c['emitted_count'],'exact_whole_inventory_stage_matches':possible})
    trans=[e for e in edges if e['kind']=='TRANSFORMATION'];success=[e for e in trans if not e['failed_transform']]
    summary={'stage_nodes':len(nodes),'edges_including_scope_carries':len(edges),'actual_transform_transitions':len(trans),'successful_saved_transform_transitions':len(success),'rejected_saved_transform_transitions':sum(e['failed_transform'] for e in trans),'successful_transform_class_links':sum(len(e['class_links']) for e in success),'successful_transform_noop_class_links':sum(e['byte_identical_links'] for e in success),'compiler_whole_inventory_joins':len(joins),'new_transformations_by_aggregator':0}
    write('transformation-chains.json',{'schema':'cycle-index-v7-full-saved-stage-graph','summary':summary,'stages':nodes,'edges':edges,'historical_baseline_stage_graph':file_ref(BASE+'operation-class-bindings.json'),'historical_baseline_counts':{'normalized_chains':12,'transitions':25,'class_links':215,'native_audited':214,'noops':104,'explicit_identical_ApolloModule_carry':1},'all_stage_classes_including_failed_and_noops_retained':True})
    write('complete-emitted-inventory-joins.json',{'joins':joins,'all_saved_target_compiler_outputs_have_exact_whole_saved_inventory_join':True,'zero_output_qualification':'Lifecycle trial2 has an explicit empty native emission receipt, not an invented class archive.'})
    print(json.dumps({'phase':'graph',**summary}))

def audit():
    g=own('transformation-chains.json');obs=own('class-byte-observations.json')['classes'];byhash=collections.defaultdict(list);native=[]
    for c in obs:byhash[c['sha256']].append(c)
    docs=list(documents());archived_refs={}
    for sc in own('sealed-scopes.json')['scopes'][:14]:
        for p in sc['paths']:
            if p.endswith('.jsonl') and not any(x in p for x in ['/controls/','/fixtures/']):
                for i,line in enumerate(read(p).decode('utf-8-sig').splitlines()):
                    if line.strip():docs.append((sc['scope'],p+'#line='+str(i+1),json.loads(line)))
    for a in own('archive-inventories.json')['archives']:
        for m in a['members']:
            if not (m['entry'].endswith('.jsonl') or m['entry'].endswith('.json') and any(k in m['entry'].lower() for k in ['audit','summary'])):continue
            loc={**a['location'],'member':(a['location'].get('member','')+'!/' if a['location'].get('member') else '')+m['entry']};key=loc['path']+'!/'+loc['member'];raw=saved_file_bytes(loc);require(digest(raw)==m['sha256'],'archived native audit member SHA differs')
            archived_refs[key]={**file_ref(loc['path']),'member':loc['member'],'member_sha256':m['sha256']}
            if m['entry'].endswith('.jsonl'):
                for i,line in enumerate(raw.decode('utf-8-sig').splitlines()):
                    if line.strip():docs.append((a['scope'],key+'#line='+str(i+1),json.loads(line)))
            else:docs.append((a['scope'],key,json.loads(raw.decode('utf-8-sig'))))
    for scope,p,d in docs:
        for ptr,v in walk_meta(d):
            if not isinstance(v,dict):continue
            norm={compact_key(k):k for k in v};pair=[]
            for kind in ['input','before','output','after']:
                key=norm.get(kind+'sha256');h=v.get(key) if key else None
                if not h and isinstance(v.get(kind),dict):h=v[kind].get('sha256')
                pair.append(h)
            ih=pair[0] or pair[1] or v.get('candidateSha256');oh=pair[2] or pair[3] or v.get('restoredSha256')
            if not sha_value(ih) or not sha_value(oh) or ih not in byhash or oh not in byhash:continue
            base=p.split('#line=')[0]
            native.append({'scope':scope,'receipt':archived_refs[base] if base in archived_refs else file_ref(base),'pointer':ptr,'line':int(p.split('#line=')[1]) if '#line=' in p else None,'input_sha256':ih,'output_sha256':oh,'native_record':v})
    idx=collections.defaultdict(list)
    for n in native:idx[n['scope'],n['input_sha256'],n['output_sha256']].append(n)
    joins=[];unavailable=[]
    for e in g['edges']:
        if e['kind']!='TRANSFORMATION' or e['failed_transform']:continue
        for l in e['class_links']:
            matches=idx[e['scope'],l['input_sha256'],l['output_sha256']]
            require(matches,'native per-class audit missing for successful transformation '+e['input']+' -> '+e['output']+' '+l['output_entry'])
            joins.append({'input_stage':e['input'],'output_stage':e['output'],**l,'native_audit_references':[{'receipt':m['receipt'],'pointer':m['pointer'],'line':m['line']} for m in matches]})
    # Prove selected source-to-class paths from successful complete compiler emissions through saved endpoints.
    compilers=own('compiler-scopes.json')['scopes'];compjoins=own('complete-emitted-inventory-joins.json')['joins'];ub=own('source-compiler-bindings.json')['units'];units=own('source-unit-closures.json')['units'];classes=own('new-class-bindings.json')['classes'];nodes={n['id']:n for n in g['stages']};paths=[]
    for c in classes:
        u=next(u for u in units if c['entry'] in u['accepted_entries']);binding=next(b for b in ub if b['scope']==c['scope'] and b['owner']==u['owner']);allowed={r['path'] for b in binding['successful_compiler_scopes'] for r in b['native_commands']};starts=[]
        for j in compjoins:
            if j['scope']!=c['scope'] or j['saved_exit']!=0 or not any(r['path'] in allowed for r in j['native_commands']):continue
            for nid in j['exact_whole_inventory_stage_matches']:
                for row in nodes[nid]['complete_class_inventory']:
                    if row['entry']==u['owner']+'.class' or row['entry'].startswith(u['owner']+'$'):starts.append(((nid,row['entry'],row['sha256']),[]))
        todo=collections.deque(starts);seen=set();found=None
        while todo:
            (nid,entry,h),trace=todo.popleft()
            key=(nid,entry,h)
            if key in seen:continue
            seen.add(key)
            if entry==c['entry'] and h==c['candidate_sha256'] and (c['pipeline']=='ordinary' and not trace or c['pipeline']=='adapted' and any(t['kind']=='TRANSFORMATION' for t in trace)):
                found={'compiler_stage':trace[0]['input_stage'] if trace else nid,'final_stage':nid,'class_path':trace};break
            for e in g['edges']:
                if e['input']!=nid or e['failed_transform'] or e['kind']=='INDEPENDENT_RECOMPILE_CARRY':continue
                for l in e['class_links']:
                    if l['input_entry']==entry and l['input_sha256']==h:todo.append(((e['output'],l['output_entry'],l['output_sha256']),trace+[{'input_stage':nid,'output_stage':e['output'],'kind':e['kind'],**l}]))
        require(found,'accepted class lacks exact successful compiler-to-endpoint path '+c['entry'])
        namespace=None
        if binding['source_binding']!='EXACT_SOURCE_SHA':
            ns=u['native_record'].get('namespace_source');require(ns and ns['raw_sha256']==u['source']['sha256'],'source namespace provenance absent')
            require(file_ref(ns['source'])['sha256']==ns['source_sha256'],'compiler namespace source hash drift')
            require(any(s['current_pin'] and s['current_pin']['sha256']==ns['source_sha256'] for cc in compilers if cc['scope']==c['scope'] and any(r['path'] in allowed for r in cc['native_command_representations']) for s in cc['source_versions']),'namespace source not exact compiler input')
            namespace={'selected_source':u['source'],'actual_compiler_source':file_ref(ns['source']),'identifier_changes':ns['namespace_identifier_changes'],'native_source_provenance':u['native_closure_record'],'semantic_source_repairs':ns['semantic_source_repairs']}
        paths.append({'entry':c['entry'],'scope':c['scope'],'pipeline':c['pipeline'],'selected_source':c['source'],'source_binding':binding['source_binding'],'namespace_source_provenance':namespace,'candidate_sha256':c['candidate_sha256'],'strict_report':c['strict_report'],**found})
    write('operation-class-bindings.json',{'class_links':joins,'native_audit_records':native,'summary':{'successful_saved_transform_links':len(joins),'native_audited_links':len(joins),'byte_identical_links':sum(l['byte_identical'] for l in joins),'unavailable_new_operation_audits':0,'new_transforms_or_replays':0},'baseline_unavailable_configuration_audits':4,'baseline_identical_ApolloModule_carry_without_fabricated_operation':1})
    write('accepted-compiler-stage-paths.json',{'classes':paths,'all_119_selected_paths_verified':True,'namespace_selected_source_versions_are_not_the_compiler_input_bytes':sum(p['namespace_source_provenance'] is not None for p in paths)})
    # Preserve scope-specific exclusions, failed preparations and unavailable boundaries as native facts.
    dispositions=[]
    for scope,p,d in documents():
        if any(k in p.lower() for k in ['failure','failed','dispos','remaining','frontier','outcome','scope-results','summary','source-unit-stage-bindings','acceptance.json','accepted-entries.json']):dispositions.append({'scope':scope,'receipt':file_ref(p),'native_record':d})
    write('native-dispositions-and-failures.json',{'documents':dispositions,'carried_baseline_limits':native_json(BASE+'evidence-limits.json'),'carried_baseline_failures':file_ref(BASE+'native-disposition-and-failure-facts.json'),'qualification':'Native exclusions, unsupported scope and unavailable artifacts are not fabricated new UNRESOLVED measurements. Whole native reports remain immutable authoritative sources.'})
    print(json.dumps({'phase':'audit','native_audited_transform_links':len(joins),'noop_links':sum(l['byte_identical'] for l in joins),'accepted_compiler_stage_paths':len(paths),'namespace_source_bridges':sum(p['namespace_source_provenance'] is not None for p in paths),'native_disposition_documents':len(dispositions)}))

def controls():
    from checks import run_controls
    result=run_controls();write('metadata-rejection-controls.json',result)
    print(json.dumps({'phase':'controls','positive_contract':'PASS','new_controls':result['new_controls'],'rejected':result['rejected'],'old_fixture_replays':0}))

def qualify():
    reports=own('strict-report-bindings.json')['reports'];groups=collections.defaultdict(list)
    for r in reports:groups[r['scope'],digest(json.dumps(r['results'],sort_keys=True).encode())].append(r)
    equivalent=[]
    for (scope,h),rs in groups.items():
        for r in rs:
            for other in rs:
                if r is other:continue
                for key in ['policy','original_jar_sha256','target_classes_loaded_or_executed','selected','matched','mismatched','original_missing','unresolved','errors','limits']:
                    require(r['metadata'].get(key)==other['metadata'].get(key),'report representation metadata drift '+key)
        equivalent.append({'scope':scope,'all_selected_results_sha256':h,'selected_rows':len(rs[0]['results']),'representations':[{'location':r['location'],'full_source_sha256':r['full_source_sha256'],'gzip':r['gzip']} for r in rs],'identical_selected_rows_errors_limits_counts_and_policy':True})
    write('report-representation-audit.json',{'groups':equivalent,'groups_with_gzip':sum(any(r['gzip'] for r in g['representations']) for g in equivalent),'no_selected_rows_or_errors_omitted':True,'original_only_projection_qualification':'Only unselected original_only arrays are compacted in the index projection, with full immutable report SHA and JSON pointer. Full source and gzip hashes remain distinct.'})
    commands=own('compiler-command-bindings.json')['records'];deps=[]
    for c in commands:
        full=c['expanded_argv']
        for i,a in enumerate(full):
            if a not in {'-classpath','-cp','--class-path','-processorpath','--processor-path'} or i+1>=len(full):continue
            for p in full[i+1].split(';'):
                p=canonical(p)
                if p in PINS:binding={'kind':'EXACT_CURRENT_FILE','file':file_ref(p)}
                else:
                    entries=[file_ref(x) for x in PINS if x.startswith(p.rstrip('/')+'/')]
                    binding={'kind':'SAVED_DIRECTORY_WITH_PINNED_MEMBERS' if entries else 'SAVED_DIRECTORY_WITHOUT_CURRENT_FILE_PIN','pinned_members':entries,'qualification':'Only exact saved/pinned members are attested. A directory name is not a file hash or an independent dependency-closure proof.'}
                deps.append({'scope':c['scope'],'command_receipt':c['receipt'],'argv_switch':a,'path':p,'binding':binding})
    write('compiler-tool-dependency-bindings.json',{'bindings':deps,'file_bindings':sum(d['binding']['kind']=='EXACT_CURRENT_FILE' for d in deps),'directory_bindings':sum('DIRECTORY' in d['binding']['kind'] for d in deps),'saved_executables':[{'receipt':c['receipt'],'executable':c['executable'],'argv_files':c['argv_files']} for c in commands],'new_jdk_or_dependency_execution':0})
    qualifications={
      'apollo-api-v7':'One ordinary builder and one adapted outer form one MIXED complete source unit. The carried authentic historical 50-output javac scope remains 39 MATCH / 7 MISMATCH / 4 UNRESOLVED. The two-class extraction is a selection from that complete scope, not a new compiler run. Historical 92 Apollo metadata-restored holders remain excluded.',
      'apollo-common-v7':'One complete adapted ApolloEntity unit. The actual runner compiled successfully but returned VERIFICATION_FAILED for its one raw MISMATCH. The later adapted MATCH is manual evidence. The empty-main-original-SHA preservation report is retained only as candidate-preservation evidence.',
      'apollo-runtime-v7':'One complete adapted unit from one saved compiler scope, with emitted synthetic lambda method retained. Wrapper/preparation failures and candidate-only frame pruning remain distinct from target execution.',
      'hud-editor-v7':'One adapted item unit qualifies. The complete combined final scope remains one MATCH and two UNRESOLVED Visibility outer/builder classes. Individual acceptance never promotes that whole compiler/strict scope.',
      'hud-modules-v7':'Two adapted complete units. The initial failed compiler emitted zero; the later successful compiler emitted both units. Inverse, explicit synthetic-name and frame endpoints and no-ops are retained.',
      'events-payload-v7':'46 adapted identities across complete source closures. The initial compiler failed with zero output; both later complete 46-output scopes remain saved, including nested classes, every selected raw failure, inverse serialization, frame steps and no-op links.',
      'lifecycle-settings-v7':'Four ordinary and two adapted identities. The third failed compiler emitted one class that MATCHed individually but is excluded as an acceptance source. That identity independently recurs in the successful preregistered final subset. The actual saved stage order is raw -> namespace-restored -> synthetic-named, including its byte-identical link.',
      'input-controls-v7':'Three complete wholly ordinary one-class units and one complete wholly adapted one-class unit; no new mixed source unit. The shared raw compiler scope is three MATCH/one MISMATCH, and the final pruned four-class scope is four MATCH. All four outputs and all byte-identical copies are retained.',
      'render-resource-v7':'Nine ordinary and five adapted identities. All 16 considered source units remain native evidence; two unaccepted units/three identities are excluded from acceptance. The image-helper pruning rejection and partial failed-transform output are retained without oracle-gating them. Two selected source snapshots differ from the actual compiler namespace inputs; exact source hashes and native identifier-change bridges bind those inputs explicitly.',
      'render-math-v7':'Three complete wholly ordinary one-class units and one complete wholly adapted outer/nested two-class unit; no new mixed source unit. Both successful compiler trials and complete raw/restored/pruned archives remain bound; namespace owner remapping is explicit.',
      'network-rules-v7':'Six ordinary entries use the actual successful original-roundtrip-result-v1 registered report: compile 0, verification 0, six generated and six MATCH, unchanged original/oracle/policy, no class rewriting. Two adapted blocklist identities remain INDIVIDUAL-ONLY in an incomplete source closure because the lazy-holder sibling still MISMATCHes on monitor frames. Namespace, synthetic-method, captured-field and pruning stages occur in that saved order. The legacy getHostText and unsupported Record/type-annotation boundaries are not retried.',
      'client-session-v7':'Five ordinary and one adapted identity. The failed callback compile and all three partial emitted classes remain retained; accepted units independently recur in the later successful six-output compiler. No partial failed compiler is promoted to whole success.',
      'config-values-v7':'Nine ordinary identities with exact successful saved compiler and strict reports. The four unavailable historical configuration inverse plain audits are carried as unavailable; endpoint archives and saved summaries never reconstruct those absent bytes.',
      'client-values-v7':'Seven ordinary and seven adapted identities across eight complete source closures: two wholly ordinary, four wholly adapted and two mixed. Ordinary nested siblings do not make their adapted outers ordinary. All three saved compiler trials exited 0 with complete 14-output scopes; raw strict mismatches and all intermediate failed comparisons remain indexed.',
      'verified-source-bundle-v7':'Immutable carry of the FINAL sixth-cycle baseline: 330 identities, 265 selected byte versions / 264 lexical units, 263 complete versions and two historical individual-only versions. All 3,076 payload objects and its terminal inventory remain unchanged; no payload is materialized, copied or counted as a new class gain.'}
    scoped=[];classes=own('new-class-bindings.json')['classes'];units=own('source-unit-closures.json')['units']
    for s in own('sealed-scopes.json')['scopes']:
        scope=s['scope'];rs=[c for c in classes if c['scope']==scope];uu=[u for u in units if u['scope']==scope]
        scoped.append({'scope':scope,'ordinary':sum(c['pipeline']=='ordinary' for c in rs),'adapted':sum(c['pipeline']=='adapted' for c in rs),'complete_source_versions':sum(u['complete'] for u in uu),'individual_only_versions':sum(not u['complete'] for u in uu),'qualification':qualifications[scope],'native_result':file_ref(artifact(scope,'RESULT.md'))})
    limits=[
      'Structural saved-evidence provenance only: no whole-JAR equivalence, JVM verification, linking, runtime behavior, authentication or independent dependency-closure claim.',
      'Original report first-40-difference display caps and truncated fact strings remain limits, never an exhaustive absence-of-differences claim. Every selected result, failure, original/candidate hash, error and limit remains preserved.',
      'Four baseline configuration inverse plain audit streams remain unavailable. No native audit row is invented. The historical identical ApolloModule carry is distinct from 214 native-audited baseline transformation links.',
      'Two historical individual-only source versions and the baseline HUD exit-1 complete-unit qualification are carried unchanged. Seventh-cycle source completeness and compiler/whole-strict success are separate axes.',
      'Exact saved byte aliases resolve 654 historical path/version observations. Another 24 apparent file references resolve as archived class members or complete lossless gzip source reports, never invented current file hashes.',
      'Native symbolic supplier observations, after-only/late pins and carried timing receipts retain their historical limits. Current before/after rehashing cannot repair past timing.',
      'Main-owned Git state, root README/ignore/attributes, draft SEVENTH-CYCLE.md, base seventeen-file snapshot, and main import/join outputs are outside this agent\'s current protection/ownership claims.',
      'The expected 47 ordinary/72 adapted gains were only a hypothesis; acceptance, overlaps, source closures and counts were derived from native saved bytes and reports.',
      'The original archive has legal case-distinct LICENSE resource names. Exact in-memory ZIP lookup retains them; class case collisions, duplicate members, unsafe paths, multi-release ambiguity, CRC/size errors remain rejected.',
      'An early broad scan incidentally parsed one historical corrupt-CRC control and rejected it before control-path exclusion was added. No historical control entrypoint was executed; that failure is retained and is not counted as a new control.'
    ]
    write('scope-qualifications.json',{'scopes':scoped,'material_limits':limits,'frozen_source_bundle_terminal_inventory':file_ref(FREEZE+'inventory.json'),'frozen_class_index':file_ref(BASE+'class-index.json')})
    write('main-coordination-update.json',{'source':'User coordination update during aggregation; not independently rehashed or replayed by this agent','head_as_reported':'89b5f915d6720615fe1cc699a4a94ed897da2ad0','initial_v7_blocks_reviewed_committed_pushed_as_reported':15,'main_import_join_path_as_reported':'fabric-mod/build/deobfuscation/roundtrip-seventh-cycle-20261129-import-01/{imported,joined}','import_join_executions_as_reported':1,'coordinator_ANY_as_reported':196,'complete_batch_matches_as_reported':192,'gained_as_reported':6,'lost_or_omitted_as_reported':0,'used_to_force_or_establish_class_acceptance':False,'main_outputs_read_hashed_or_modified_by_this_continuation':False,'current_protection_excludes_main_mutable_and_drafts':True})
    # Truthfully after-only for the NEW helper interpreter: no historical timing is retroactively asserted.
    exe=canonical(sys.executable);pin(exe,role='new-aggregator-python-after-only');PINS[exe]['timing']='After-only current Python executable pin, first recorded after earlier aggregation invocations. Not a before-execution or historical executable attestation.';persist_pins()
    write('evidence/new-helper-environment-after-only.json',{'executable':file_ref(exe),'python_version':sys.version,'recorded_at':timestamp(),'timing':'After-only; earlier new-helper invocations record executable paths and contemporaneous script hashes, not this late executable hash.','stdlib_only':True,'historical_helpers_imported_or_executed':False})
    print(json.dumps({'phase':'qualify','scope_qualifications':len(scoped),'report_representation_groups':len(equivalent),'gzip_groups':sum(any(r['gzip'] for r in g['representations']) for g in equivalent),'compiler_dependency_observations':len(deps),'current_pins':len(PINS)}))

def stream_hash(p):
    h=hashlib.sha256();size=0
    with p.open('rb') as f:
        while b:=f.read(1024*1024):h.update(b);size+=len(b)
    return h.hexdigest(),size
def output_ref(name):
    p=ROOT/DOC if name==DOC else OWN/name;h,n=stream_hash(p)
    return {'path':canonical(p),'sha256':h,'bytes':n}
def invocation_records(pending):
    rows=[]
    for p in sorted((OWN/'evidence').glob('invocation-*-start.json')):
        s=json.loads(p.read_text('utf-8-sig'));num=int(p.name.split('-')[1]);rp=p.with_name(p.name.replace('-start','-result'))
        if rp.exists():r=json.loads(rp.read_text('utf-8-sig'));code=r['exit_code']
        else:require(num==pending,'another helper invocation lacks a terminal numeric exit');r={'phase':'seal','exit_code':0,'qualification':'Seal invocation publishes its result before the final inventory; failure before inventory is recorded as a failed attempt instead.'};code=0
        rows.append({'attempt':num,'phase':s['phase'],'start':canonical(p),'result':canonical(rp),'numeric_exit':code,'script_sha256_at_invocation':s['script_sha256'],'executable_path_at_invocation':s['executable'],'native_result':r})
    return rows
def seal(attempt):
    from checks import context_and_proof,validate
    ctx,proof=context_and_proof();validate(ctx,proof)
    require(own('evidence/read-only-preseal-verification-001.json')['numeric_exit']==0,'independent preseal verifier failed')
    require(own('evidence/background-state-before-seal.json')['other_new_index_python_processes']==0,'new index background work remains')
    require(not (ROOT/DOC).exists(),'new matching document unexpectedly exists before publication')
    controls=own('metadata-rejection-controls.json');require(controls['new_controls']==controls['rejected'] and all(x['actual']=='REJECT' for x in controls['controls']),'new metadata rejection controls incomplete')
    # Rehash only this aggregator's recorded consumed inputs, never main's mutable/draft snapshots or import outputs.
    started=timestamp();protected=[]
    for p,b in sorted(PINS.items()):
        require(not mutable(p) and p!='SEVENTH-CYCLE.md' and 'roundtrip-seventh-cycle-20261129-import-01' not in p,'main-owned mutable/import protection forbidden')
        h,n=stream_hash(physical(p));require(h==b['before_sha256'] and n==b['bytes'],'protected input changed '+p)
        protected.append({'path':p,'bytes':n,'before_sha256':b['before_sha256'],'after_sha256':h,'before_at':b['before_at'],'after_at':timestamp(),'roles':b['roles'],'timing':b['timing'],'unchanged':True})
    protectsummary={'files':len(protected),'bytes':sum(f['bytes'] for f in protected),'unchanged':len(protected),'changed':0,'missing':0}
    exclusions=['.git/**','README.md','.gitignore','.gitattributes','SEVENTH-CYCLE.md','main-owned base seventeen-file snapshot','main-owned seventh-cycle import/join outputs']
    write('protected-hashes.json',{'schema':'cycle-index-v7-current-before-after-v1','status':'PASS','started_at':started,'finished_at':timestamp(),'before_receipt':output_ref('inputs-before.json'),'summary':protectsummary,'original_jar_sha256':ORIGINAL,'oracle_source_sha256':ORACLE,'frozen_class_index_sha256':BASE_SHA,'exclusions':exclusions,'timing_qualification':'Each before timestamp is actual current aggregation pin timing. Historical late/after-only receipts and the new helper interpreter after-only pin remain qualified. Earlier read-only orientation is disclosed; current rehashing does not establish historical execution timing.','files':protected})
    invocations=invocation_records(attempt);failures=[x for x in invocations if x['numeric_exit']!=0]
    write('new-helper-invocations.json',{'schema':'cycle-index-v7-new-helper-invocations','invocations':invocations,'summary':{'indexed_aggregator_invocations':len(invocations),'numeric_exit_0':len(invocations)-len(failures),'numeric_exit_1':sum(x['numeric_exit']==1 for x in failures),'nonzero':len(failures),'interrupted_attempts':1},'qualification':'Counts cover this NEW aggregator command ledger, not reconnaissance shell snippets or historical native command-record representations. The separate read-only preseal verification receipt is retained. No native historical command was replayed.'})
    write('new-helper-failures.json',{'failures':failures,'all_numeric_exits_retained':True,'interrupted_attempt':7,'interrupted_process_exit':1,'interruption_receipt':'evidence/scan-interruption-001.json','qualification':'Development guard/schema failures are retained honestly, including the incidental saved CRC-control parse, legal case-distinct resources, namespace owner remapping, empty output evidence, exact native stage ordering, archived audit rows and the historical compiler selection edge. Attempt 007 also retains its exact pre-interruption helper snapshot.'})
    classes=own('class-index.json')['summary'];sources=own('cumulative-source-version-index.json')['summary'];q=own('scope-qualifications.json');graph=own('transformation-chains.json')['summary'];operations=own('operation-class-bindings.json')['summary'];compiler=own('compiler-scopes.json')['summary'];reports=own('strict-report-bindings.json')['reports'];seals=own('sealed-scopes.json')['scopes']
    result={'schema':'cycle-index-v7-final-saved-evidence-result','status':'PASS','class_summary':classes,'source_summary':sources,'saved_scope_summary':{'canonical_handoffs':len(seals),'sealed_artifact_records':sum(x['artifact_count'] for x in seals),'saved_target_compiler_scopes_including_one_carried_historical':compiler['saved_target_compiler_scopes_in_new_handoffs'],'new_cycle_saved_compiler_scopes':compiler['saved_target_compiler_scopes_in_new_handoffs']-compiler['carried_historical_scopes'],'failed_compiler_scopes':compiler['failed'],'zero_output_scopes':compiler['zero_output'],'strict_report_representations':len(reports),'strict_selected_rows_including_representations':sum(len(r['results']) for r in reports),'failed_selected_rows_including_representations':len(own('all-failed-selected-observations.json')['observations']),'gzip_representations':sum(r['gzip'] for r in reports),'reference_observations':len(own('native-reference-bindings.json')['references']),'typed_nonfile_resolutions':24},'new_saved_stage_graph':graph,'native_operation_audit':operations,'protected_inputs':{'schema':'cycle-index-v7-current-before-after-v1',**protectsummary},'new_metadata_controls':controls['new_controls'],'new_helper_ledger':{'invocations':len(invocations),'failures':len(failures),'failure_numeric_exit':1,'interrupted':1},'new_target_compiler_oracle_transform_import_join_execution_count':0,'historical_fixture_or_materializer_entrypoints_replayed':0,'target_loading_or_execution':False,'git_or_delegation':False,'main_coordination_update':output_ref('main-coordination-update.json'),'frozen_source_bundle_inventory':q['frozen_source_bundle_terminal_inventory'],'frozen_class_index':q['frozen_class_index'],'scopes':q['scopes'],'material_limits':q['material_limits'],'owned_tree':REL,'matching_document':DOC,'terminal_inventory':REL+'/inventory.json','terminal_inventory_excludes_only_itself':True,'terminal_inventory_sha_qualification':'Returned after publication and by the read-only verifier; not embedded in an artifact that it hashes.','review_entrypoints':['class-index.json','cumulative-source-version-index.json','accepted-compiler-stage-paths.json','source-compiler-bindings.json','compiler-scopes.json','complete-emitted-inventory-joins.json','transformation-chains.json','operation-class-bindings.json','strict-report-bindings.json','report-representation-audit.json','all-failed-selected-observations.json','native-dispositions-and-failures.json','compiler-tool-dependency-bindings.json','reference-resolution-audit.json','historical-timing-receipts.json','metadata-rejection-controls.json','protected-hashes.json','new-helper-invocations.json','verify.py']}
    write('RESULT.json',result)
    table='\n'.join('| '+s['scope']+' | '+str(s['ordinary'])+' | '+str(s['adapted'])+' | '+str(s['complete_source_versions'])+' | '+str(s['individual_only_versions'])+' |' for s in q['scopes'])
    scope_text='\n\n'.join('**'+s['scope']+'.** '+s['qualification'] for s in q['scopes'])
    limits='\n\n'.join(q['material_limits'])
    entrypoints='\n'.join('- `'+p+'`' for p in result['review_entrypoints'])
    text=f'''# Seventh-cycle cumulative saved-evidence class index

Status: **PASS**. Sealed metadata aggregation from the canonical fifteen handoffs, with the FINAL sixth-cycle class baseline carried unchanged. No new target compilation, oracle measurement, transformation, import/join, target loading, historical fixture or materializer execution was performed by this aggregator. No Git or delegation was used.

The independently derived cumulative union is **{classes['cumulative_union']} identities: {classes['cumulative_ordinary']} ordinary and {classes['cumulative_adapted']} adapted**, with zero ordinary/adapted overlap and no conflicting new selections. The ordinary partition is **{classes['cumulative_coordinator_ordinary']} authentic-coordinator + {classes['cumulative_manual_ordinary']} manual-command identities**. The baseline contains 204 ordinary (190 coordinator + 14 manual) and 126 adapted identities; all 330 native baseline records are carried exactly. The additions are **{classes['new_ordinary']} ordinary + {classes['new_adapted']} adapted = {classes['new_union']}**, with zero baseline overlap. Six new ordinary entries have actual successful registered coordinator evidence; registration metadata alone never qualifies a class.

The 251 / 198 / 449 handoff arithmetic was a hypothesis, not an acceptance rule. Every new accepted identity joins the original class SHA, actual saved candidate bytes and parsed `this_class`, exact selected MATCH report, source version, complete saved compiler output inventory, and its successful compiler-to-final-stage path. Historical 92 metadata-restored Apollo holders and the separate WebOSR archive remain excluded.

## Source versions and canonical scope coverage

The additions span **{classes['new_complete_source_units']} complete source versions plus {classes['new_individual_only_source_units']} individual-only version**. Complete new units comprise {classes['new_wholly_ordinary_complete_units']} wholly ordinary, {classes['new_mixed_complete_units']} mixed and {classes['new_wholly_adapted_complete_units']} wholly adapted units. The three mixed units are ApolloPaginatedResponse and the two client-values outer/nested closures. Input-controls has three wholly ordinary units and one wholly adapted unit; render-math has three wholly ordinary units and one wholly adapted two-class unit. Neither scope is mislabeled as a mixed source unit merely because a shared measurement context contains both pipelines.

Cumulative owner/source-SHA deduplication yields **{sources['selected_source_byte_versions']} selected source byte versions across {sources['lexical_source_units']} lexical units: {sources['complete_source_byte_versions']} complete versions and {sources['individual_only_source_versions']} individual-only versions**. The two historical partial source versions remain partial. The new incomplete blocklist source retains its rejected lazy-holder sibling. Class-level ordinary results never promote a mixed source unit to wholly ordinary.

| Sealed handoff | New ordinary | New adapted | Complete new source versions | Individual-only versions |
| --- | ---: | ---: | ---: | ---: |
{table}

All fifteen terminal inventories and **{result['saved_scope_summary']['sealed_artifact_records']:,} sealed artifact records** were hash-verified, including matching documents. The immutable verified source bundle contributes no new identities; its terminal inventory SHA256 is `{q['frozen_source_bundle_terminal_inventory']['sha256']}`.

## Saved compilers, reports and stage provenance

There are **{result['saved_scope_summary']['new_cycle_saved_compiler_scopes']} seventh-cycle saved target compiler scopes plus one carried historical Apollo API compiler scope**. Eight scopes exited nonzero; six emitted zero classes. All 30 scopes have exact complete output-inventory joins, including the native explicit empty lifecycle trial-2 emission receipt. Failed compiler partial outputs remain retained. The command index contains 442 saved command representations, not 442 newly run commands or a deduplicated historical invocation count. Executables, full/expanded argv, argument files, numeric exits, source snapshots, JDK and classpath dependencies, tool classes, namespace specs and repair/audit receipts retain exact native bindings. The 692 classpath observations distinguish pinned files from directories with only explicitly pinned members.

The index retains **{len(reports)} saved strict report representations**, {result['saved_scope_summary']['strict_selected_rows_including_representations']} selected rows and {result['saved_scope_summary']['failed_selected_rows_including_representations']} non-MATCH rows including duplicate/lossless representations. These are observation counts, not distinct identities or new measurements. Ten gzip representations bind compressed SHA separately from the complete expanded source SHA; 55 report-result groups preserve all selected rows, errors, limits, counts and policies. Only unselected `original_only` arrays are compacted in index projections, with full immutable source SHA and JSON pointer.

The new saved graph contains **{graph['stage_nodes']} stage nodes, {graph['successful_saved_transform_transitions']} successful transformation transitions and one rejected transition**, plus explicit selections/reintegration and an independently recompiled carry. All **{operations['native_audited_links']} successful per-class transformation links have native audit support; {operations['byte_identical_links']} are byte-identical no-ops**. Complete emitted scopes, nested/anonymous owners and synthetic-method-bearing class files remain retained. The rejected image-helper transform output is never oracle-gated. The baseline separately carries 215 historical links / 104 no-ops: 214 native audited links plus the explicit identical ApolloModule carry, with no invented audit row.

All 119 selected identities have exact successful compiler-to-final-byte paths. Two render-resource selected source versions differ from their actual namespace compiler inputs: both selected and compiled SHA256s and native identifier changes are explicit, and their equality is never asserted. Source repairs and original-bytecode/disassembly witnesses remain native saved evidence; no fresh repair or semantic comparison was run.

## Scope qualifications

{scope_text}

## New controls and helper accounting

**{controls['new_controls']} new metadata-only mutation controls all rejected**: missing canonical scope/baseline identity, changed baseline classification, duplicate or overlapping identity, altered original/candidate/source hashes, wrong strict result/policy or report pointer, preservation-only promotion, forged coordinator provenance, missing nested output, mixed/incomplete source-unit promotion, changed compiler numeric exit, omitted failed partial output, omitted no-op, broken stage/namespace endpoint, oracle-gated rejected transform, wrong gzip/full-source correspondence, symbolic/mutable/unsafe or unavailable current reference. The authentic metadata contract passes. Only in-memory NEW metadata copies were mutated; no class bytes or historical fixtures were altered or replayed.

The new aggregator ledger contains **{len(invocations)} indexed invocations, including {len(failures)} nonzero development attempts (numeric exit 1)**. The interrupted scan is retained with exit 1, its exact helper snapshot and the repeated-container-hash performance correction. The original-archive legal case-distinct resource and the incidental historical corrupt-CRC parse are retained honestly. Later schema guards caught namespace remapping, explicit empty emission evidence, archived audit rows and actual native stage ordering before publication. All failures, tracebacks, readbacks and numeric results are included. A separate read-only preseal verification passed; terminal verification is read-only and writes no receipt after sealing.

## Current protection, timing and limits

`protected-hashes.json` uses schema **`cycle-index-v7-current-before-after-v1`**. It checks **{protectsummary['files']:,} current consumed input files / {protectsummary['bytes']:,} bytes**, with **zero changed or missing files**. `inputs-before.json` retains each actual first pin timestamp and roles; the terminal receipt stores before/after SHA256, size, timestamps and timing per file. The new Python interpreter hash is explicitly after-only. Original JAR SHA256: `{ORIGINAL}`. Unchanged oracle source SHA256: `{ORACLE}`. Frozen sixth-cycle class-index SHA256: `{BASE_SHA}`.

{limits}

Main's user-supplied coordination update reports HEAD `89b5f915d6720615fe1cc699a4a94ed897da2ad0`, fifteen reviewed/committed/pushed initial blocks, and one completed six-run network import/join with 196 ANY / 192 complete-batch matches, +6 and no lost/omitted matches. `main-coordination-update.json` labels that information as reported by the user. This aggregator did not read/hash/replay those main-owned outputs or use them to force acceptance. The actual sealed network runner evidence independently establishes the six new coordinator identities.

## Review and terminal seal

{entrypoints}

`inventory.json` is the terminal inventory: every durable file in `decompiled/roundtrip-candidates/cycle-index-v7/` plus the byte-identical matching Fabric document, excluding **only the inventory itself**. Paths are complete repository-relative forward-slash paths with byte sizes and SHA256. Its final hash is returned in the handoff, avoiding a circular self-hash in this document.

Read-only verification: `py -3 -B decompiled/roundtrip-candidates/cycle-index-v7/verify.py`. It checks the complete terminal inventory, protected inputs, exact baseline carry, partitions, source counts, controls, native operation links and numeric invocation ledger. The aggregator refuses writes once its terminal inventory exists. No background work or further writes remain after handoff.
'''
    write('RESULT.md',text);write(DOC,text)
    write('seal-checklist.json',{'status':'PASS','checked_at':timestamp(),'baseline_carried_exactly':True,'canonical_handoffs':15,'accepted_compiler_stage_paths':119,'metadata_controls_rejected':controls['rejected'],'protected_inputs':protectsummary,'matching_document_bytes_equal':(OWN/'RESULT.md').read_bytes()==(ROOT/DOC).read_bytes(),'other_index_background_processes_before_seal':0,'no_more_mutations_after_inventory_publication':True,'inventory_excludes_only_itself':True,'read_only_verifier':'py -3 -B '+REL+'/verify.py'})
    # Complete the invocation BEFORE enumerating and sealing; no receipt is written afterward.
    write(f'evidence/invocation-{attempt:03d}-result.json',{'phase':'seal','exit_code':0,'finished_at':timestamp(),'qualification':'All content/protection checks complete; terminal inventory is the final write.'})
    paths=sorted([canonical(p) for p in OWN.rglob('*') if p.is_file()]+[DOC]);require(len(paths)==len(set(paths)),'duplicate owned terminal path');files=[]
    for p in paths:
        require('\\' not in p and ':' not in p and not p.startswith('/') and '..' not in p.split('/'),'noncanonical terminal path')
        h,n=stream_hash(ROOT/p);files.append({'path':p,'sha256':h,'bytes':n})
    write('inventory.json',{'schema':'cycle-index-v7-terminal-inventory-v1','scope':REL,'matching_document':DOC,'path_base':'repository-relative-forward-slash','excludes':[REL+'/inventory.json'],'file_count':len(files),'bytes_excluding_inventory':sum(f['bytes'] for f in files),'files':files})
    print(json.dumps({'status':'SEALED','ordinary':classes['cumulative_ordinary'],'adapted':classes['cumulative_adapted'],'union':classes['cumulative_union'],'terminal_inventory':output_ref('inventory.json'),'inventory_entries_excluding_self':len(files),'owned_files_including_inventory':len(files)+1,'protected_inputs':protectsummary,'metadata_controls':controls['rejected'],'further_writes':False}))

def main():
    phase=sys.argv[1] if len(sys.argv)>1 else ''
    if (OWN/'inventory.json').exists():
        print('Sealed index is immutable. Use verify.py for read-only verification.',file=sys.stderr);sys.exit(2)
    OWN.mkdir(parents=True,exist_ok=True);load_pins()
    attempt=len(list((OWN/'evidence').glob('invocation-*-start.json')))+1
    start={'phase':phase,'argv':sys.argv,'executable':sys.executable,'script_sha256':digest(pathlib.Path(__file__).read_bytes()),'started_at':timestamp(),'historical_processes_invoked':False}
    write(f'evidence/invocation-{attempt:03d}-start.json',start)
    try:
        if phase=='seal':seal(attempt);return
        {'prepare':prepare,'inspect':inspect,'discover':discover,'scan':scan,'commands':commands,'select':select,'bind':bind,'graph':graph,'audit':audit,'controls':controls,'qualify':qualify}[phase]()
        write(f'evidence/invocation-{attempt:03d}-result.json',{'phase':phase,'exit_code':0,'finished_at':timestamp()})
    except Exception as e:
        if (OWN/'inventory.json').exists():
            print('Terminal inventory exists; refusing all failure-receipt writes. '+traceback.format_exc(),file=sys.stderr);sys.exit(1)
        if PINS: persist_pins()
        error={'phase':phase,'exit_code':1,'finished_at':timestamp(),'message':str(e),'traceback':traceback.format_exc()}
        write(f'evidence/invocation-{attempt:03d}-result.json',error)
        print(error['traceback'],file=sys.stderr);sys.exit(1)
if __name__=='__main__':main()
