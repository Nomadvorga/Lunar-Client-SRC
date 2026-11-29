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
    p = str(p).replace('\\', '/')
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
        prior=folded.setdefault(i.filename.casefold(),i.filename);require(prior==i.filename,'case-colliding ZIP paths')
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
            args=None
            for k in ['argv','command','compiler_command','verifier_command']:
                if isinstance(d.get(k),list) and d[k] and all(isinstance(x,str) for x in d[k]):args=d[k];break
            if isinstance(d.get('executable'),str) and isinstance(d.get('arguments'),list):args=[d['executable']]+d['arguments']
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
        z=zip_members(data);members=[]
        for i in z.infolist():
            if i.is_dir():continue
            raw=z.read(i);require(len(raw)==i.file_size,'archive size mismatch')
            loc={'path':location['path'],'archive_sha256':digest(data),'member':(location.get('member','')+'!/' if location.get('member') else '')+i.filename}
            members.append({'entry':i.filename,'sha256':digest(raw),'bytes':len(raw),'crc32':format(i.CRC,'08x')})
            if i.filename.endswith(('.class','.json','.json.gz')):scan_bytes(raw,loc,scope,classes,reports,archives,depth+1)
        archives.append({'scope':scope,'location':location,'sha256':digest(data),'members':members,'safe_paths_duplicates_crc_sizes_checked':True});return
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

def main():
    phase=sys.argv[1] if len(sys.argv)>1 else ''
    OWN.mkdir(parents=True,exist_ok=True);load_pins()
    attempt=len(list((OWN/'evidence').glob('invocation-*-start.json')))+1
    start={'phase':phase,'argv':sys.argv,'executable':sys.executable,'script_sha256':digest(pathlib.Path(__file__).read_bytes()),'started_at':timestamp(),'historical_processes_invoked':False}
    write(f'evidence/invocation-{attempt:03d}-start.json',start)
    try:
        {'prepare':prepare,'inspect':inspect,'discover':discover,'scan':scan}[phase]()
        write(f'evidence/invocation-{attempt:03d}-result.json',{'phase':phase,'exit_code':0,'finished_at':timestamp()})
    except Exception as e:
        if PINS: persist_pins()
        error={'phase':phase,'exit_code':1,'finished_at':timestamp(),'message':str(e),'traceback':traceback.format_exc()}
        write(f'evidence/invocation-{attempt:03d}-result.json',error)
        print(error['traceback'],file=sys.stderr);sys.exit(1)
if __name__=='__main__':main()
