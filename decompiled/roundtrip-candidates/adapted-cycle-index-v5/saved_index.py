"""Narrow, metadata-only fifth-cycle adapter. Never executes a saved command.

Authority is the coordinator-authorized immutable inventory set, not a report's
self-description. This module deliberately does not import or change the v5
ledger, and supports only the explicitly declared saved workstream chains.
"""
import copy, gzip, hashlib, io, json, pathlib, re, struct, sys, zipfile
from collections import Counter, defaultdict
from inspect_saved import ROOT, OWN, PINS, digest

PREFIX='decompiled/roundtrip-candidates/'
JAR='lunar-original.jar'
JAR_SHA='6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'
ORACLE='fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'
ORACLE_SHA='cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'
OLD_INDEX='fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fourth-cycle/adapted-class-index.json'
ORDINARY='fabric-mod/build/deobfuscation/roundtrip-fifth-cycle-20261129-import-01/joined/cumulative-ledger.json'
OLD_LEDGER=PREFIX+'adapted-ledger-v5/baseline-ledger.json'

class Rejected(ValueError):pass
def need(ok,code,detail=''):
    if not ok:raise Rejected(code+(' '+str(detail) if detail else ''))
def pairs(rows):
    d={}
    for k,v in rows:
        need(k not in d,'DUPLICATE_JSON_KEY',k);d[k]=v
    return d
def loads(b):return json.loads(b.decode('utf-8-sig') if isinstance(b,bytes) else b,object_pairs_hook=pairs)
def sha(b):return hashlib.sha256(b).hexdigest()
def write(name,v):
    need(not (OWN/'inventory.json').exists(),'SEALED_OUTPUT_IMMUTABLE')
    mutable_outputs=['scope-plan.json','adapted-class-index.json','failures.json','consumed-evidence.json','report-bindings.json','raw-compiler-scopes.json','source-closures.json','metadata-checks.json','supporting-evidence.json','supplemental-consumed-evidence.json']
    mode='w' if '--refresh' in sys.argv and name in mutable_outputs else 'x'
    with (OWN/name).open(mode,encoding='utf-8',newline='\n') as f:json.dump(v,f,indent=2,ensure_ascii=False);f.write('\n')
def norm(p):
    p=re.sub('/+','/',str(p).replace('\\','/'));root=ROOT.as_posix()+'/'
    if p.lower().startswith(root.lower()):p=p[len(root):]
    need('..' not in pathlib.PurePosixPath(p).parts,'UNSAFE_PATH',p)
    return p
def ptr(j,p):
    for k in p.strip('/').split('/'):
        k=k.replace('~1','/').replace('~0','~');j=j[int(k)] if isinstance(j,list) else j[k]
    return j
def records(j):
    if isinstance(j,dict):
        yield j
        for v in j.values():yield from records(v)
    elif isinstance(j,list):
        for v in j:yield from records(v)

class Registry:
    def __init__(self):
        self.before=loads((OWN/'protected-before.json').read_bytes());self.expected={r['path']:r for r in self.before['files']}
        self.byhash=defaultdict(list)
        for r in self.before['files']:self.byhash[r['sha256']].append(r['path'])
        self.used={};self.extra={};self.cache={};self.classcache={};self.fulls=defaultdict(list)
        self.assertions=defaultdict(list)
        # The initial observed before-record is not itself an authority for
        # sealed artifact hashes. Rebind its complete inventory closure to the
        # independent terminal pins before reading any evidence assertions.
        for name,h in PINS.items():
            inv=PREFIX+name+'/inventory.json';b=(ROOT/inv).read_bytes()
            need(sha(b)==h,'INVENTORY_AUTHORITY_DRIFT',name)
            j=loads(b);rows=j.get('artifacts',j.get('files'));need(isinstance(rows,list),'INVALID_TERMINAL_INVENTORY',name)
            seen=set()
            for row in rows:
                p=norm(row['path']);need(p not in seen,'DUPLICATE_INVENTORY_PATH',p);seen.add(p)
                need(p in self.expected and self.expected[p]['sha256']==row['sha256'],'PROTECTED_RECORD_INVENTORY_CONFLICT',p)
        need(self.expected[JAR]['sha256']==JAR_SHA and self.expected[ORACLE]['sha256']==ORACLE_SHA,'PROTECTED_CORE_IDENTITY_CONFLICT')
        # File assertions are read only from immutable real evidence. Synthetic
        # fixture payloads cannot authorize shared tools or additional inputs.
        for p in self.expected:
            if not p.endswith('.json') or '/fixtures/' in p or '/fixtures-' in p:continue
            if '/adapted-ledger-v5/' in p and not p.endswith(('/baseline-selection.json','/baseline-ledger.json')):continue
            if not p.startswith(PREFIX):continue
            j=loads((ROOT/p).read_bytes())
            for q in records(j):
                if isinstance(q.get('path'),str) and isinstance(q.get('sha256'),str):
                    self.assertions[norm(q['path'])].append({'sha256':q['sha256'],'authority':p})
        for n,h in PINS.items():need(self.expected[PREFIX+n+'/inventory.json']['sha256']==h,'INVENTORY_AUTHORITY_DRIFT',n)
    def file(self,p,expected=None):
        p=norm(p);row=self.expected.get(p,self.extra.get(p));need(row is not None,'UNBOUND_FILE',p)
        b=(ROOT/p).read_bytes();h=sha(b);need(h==row['sha256'],'FILE_HASH_DRIFT',p)
        if expected:need(h==expected,'REFERENCED_HASH_CONFLICT',p)
        self.used[p]=row
        return b,{'path':p,'sha256':h,'bytes':len(b)}
    def ref(self,p):
        p=norm(p)
        if p not in self.expected and p not in self.extra:
            pins=self.assertions[p];hashes={q['sha256'] for q in pins};need(len(hashes)==1,'MISSING_OR_CONFLICTING_EXTERNAL_PIN',p)
            self.bind_external(p,next(iter(hashes)))
            self.extra[p]['pin_authorities']=sorted({q['authority'] for q in pins})
        return self.file(p)[1]
    def bind_external(self,p,h):
        p=norm(p);need(re.fullmatch('[0-9a-f]{64}',h) is not None,'INVALID_HASH',p)
        if p not in self.expected and p not in self.extra:
            q=ROOT/p;need(q.is_file(),'MISSING_REFERENCED_FILE',p);need(digest(q)==h,'REFERENCED_HASH_CONFLICT',p)
            self.extra[p]={'path':p,'sha256':h,'bytes':q.stat().st_size}
        return self.file(p,h)[1]
    def data(self,loc):
        if isinstance(loc,str):loc={'path':loc}
        key=json.dumps(loc,sort_keys=True)
        if key in self.cache:return self.cache[key]
        b,r=self.file(loc['path'])
        if loc.get('member') is not None:
            with zipfile.ZipFile(io.BytesIO(b)) as z:
                names=z.namelist();need(len(names)==len(set(names)),'DUPLICATE_ARCHIVE_ENTRY',loc['path'])
                need(loc['member'] in names,'MISSING_ARCHIVE_MEMBER',loc);b=z.read(loc['member'])
            r.update(member=loc['member'],member_sha256=sha(b),member_bytes=len(b))
        if loc.get('gzip',False):b=gzip.decompress(b);r.update(uncompressed_sha256=sha(b),uncompressed_bytes=len(b))
        self.cache[key]=(b,r)
        return b,r
    def json(self,loc):
        b,r=self.data(loc);return loads(b),r
    def source(self,p,h=None):
        p=norm(p);original=p
        if h and (p not in self.expected or self.expected[p]['sha256']!=h):
            candidates=[q for q in self.byhash[h] if q.endswith('.java')]
            need(candidates,'MISSING_SOURCE_SNAPSHOT',p)
            p=sorted(candidates,key=lambda q:(not any(t in q for t in ['/evidence/','/inputs/']),q))[0]
        b,r=self.file(p,h);r['declared_owners']=java_owners(b);r['compiler_input_path']=original
        r['matching_saved_hash_assertions']=sorted({q['authority'] for q in self.assertions[original] if q['sha256']==r['sha256']})
        return r
    def archive(self,p,prefix=''):
        key=(p,prefix)
        if key in self.classcache:return copy.deepcopy(self.classcache[key])
        b,r=self.file(p);out={}
        with zipfile.ZipFile(io.BytesIO(b)) as z:
            names=z.namelist();need(len(names)==len(set(names)),'DUPLICATE_ARCHIVE_ENTRY',p)
            for name in names:
                norm(name)
                if not name.startswith(prefix) or not name.endswith('.class'):continue
                entry=name[len(prefix):];need(entry.startswith(('com/','recovery/')),'UNSCOPED_CLASS_MEMBER',name)
                raw=z.read(name);c=class_info(raw);need(c['this_class']+'.class'==entry,'CLASS_ENTRY_IDENTITY_MISMATCH',name)
                need(entry not in out,'DUPLICATE_CLASS_ENTRY',entry)
                out[entry]={'entry':entry,'sha256':sha(raw),'bytes':len(raw),'this_class':c['this_class'],'source_file_attribute':c['source_file'],'archive_member':name}
        need(out,'EMPTY_ARCHIVE_CLASS_SCOPE',key)
        result={'archive':r,'prefix':prefix,'classes':out};self.classcache[key]=copy.deepcopy(result);return result
    def verify_before(self):
        for p,r in self.expected.items():need(digest(ROOT/p)==r['sha256'],'PROTECTED_FILE_DRIFT',p)
        for p,r in self.extra.items():need(digest(ROOT/p)==r['sha256'],'PROTECTED_FILE_DRIFT',p)

def class_info(b):
    need(len(b)>=10 and b[:4]==b'\xca\xfe\xba\xbe','INVALID_CLASS_MAGIC');pos=8
    def u(n):
        nonlocal pos
        need(pos+n<=len(b),'TRUNCATED_CLASS');v=int.from_bytes(b[pos:pos+n],'big');pos+=n;return v
    count=u(2);cp=[None]*count;i=1
    while i<count:
        tag=u(1)
        if tag==1:
            n=u(2);need(pos+n<=len(b),'TRUNCATED_CLASS');cp[i]=('utf',b[pos:pos+n].decode('utf-8',errors='replace'));pos+=n
        elif tag in (7,8,16,19,20):cp[i]=(tag,u(2))
        elif tag in (3,4,9,10,11,12,17,18):u(4)
        elif tag in (5,6):u(8);i+=1
        elif tag==15:u(3)
        else:raise Rejected('UNKNOWN_CONSTANT_TAG '+str(tag))
        i+=1
    def utf(k):need(0<k<len(cp) and cp[k] and cp[k][0]=='utf','INVALID_UTF_REFERENCE');return cp[k][1]
    u(2);ci=u(2);need(0<ci<len(cp) and cp[ci] and cp[ci][0]==7,'INVALID_THIS_CLASS');name=utf(cp[ci][1]);u(2)
    for _ in range(u(2)):u(2)
    def attributes():
        nonlocal pos
        out=[]
        for _ in range(u(2)):
            n=utf(u(2));size=u(4);need(pos+size<=len(b),'TRUNCATED_ATTRIBUTE');v=b[pos:pos+size];pos+=size;out.append((n,v))
        return out
    for _ in range(2):
        for _ in range(u(2)):u(2);u(2);u(2);attributes()
    attrs=attributes();need(pos==len(b),'TRAILING_CLASS_BYTES');sf=[v for n,v in attrs if n=='SourceFile'];need(len(sf)<=1,'DUPLICATE_SOURCEFILE_ATTRIBUTE')
    source=None
    if sf:need(len(sf[0])==2,'INVALID_SOURCEFILE_ATTRIBUTE');source=utf(int.from_bytes(sf[0],'big'))
    return {'this_class':name,'source_file':source}

def java_owners(b):
    text=b.decode('utf-8-sig');text=re.sub(r'//[^\r\n]*|/\*[\s\S]*?\*/|"""[\s\S]*?"""|"(?:\\.|[^"\\])*"|\x27(?:\\.|[^\x27\\])*\x27',' ',text)
    pkg=re.search(r'\bpackage\s+([\w.]+)\s*;',text);need(pkg,'MISSING_SOURCE_PACKAGE')
    tokens=re.findall(r'[A-Za-z_$][\w$]*|[{}.@]',text);depth=0;owners=[]
    for i,t in enumerate(tokens):
        if t=='{':depth+=1
        elif t=='}':depth-=1
        elif depth==0 and t in ['class','interface','enum','record'] and (i==0 or tokens[i-1]!='.'):
            need(i+1<len(tokens),'INVALID_SOURCE_DECLARATION');owners.append(pkg[1].replace('.','/')+'/'+tokens[i+1])
    need(depth==0 and owners,'UNSUPPORTED_SOURCE_LEXICAL_STRUCTURE');return owners

def bind_owners(classes,sources):
    out={}
    for entry,c in classes.items():
        own=[(s,o) for s in sources for o in s['declared_owners'] if entry==o+'.class' or entry.startswith(o+'$')]
        need(len(own)==1,'MISSING_OR_AMBIGUOUS_SOURCE_OWNER',entry)
        s,o=own[0];sf=c.get('source_file_attribute')
        if sf:need(sf==o.rsplit('/',1)[-1]+'.java','SOURCEFILE_OWNER_CONFLICT',entry)
        out[entry]={'source':s,'top_level_owner':o}
    return out

def check_report(j,classes,originals,entry_count):
    need(j.get('tool')=='RecoveredClassVerifier' and j.get('policy')=='resolved-class-structure-v1','STRICT_POLICY_MISMATCH')
    need(j.get('original_jar_sha256')==JAR_SHA,'ORIGINAL_ARCHIVE_IDENTITY_CONFLICT')
    need(j.get('target_classes_loaded_or_executed') is False and j.get('whole_original_jar_proven') is False,'INVALID_STRICT_DISCLOSURE')
    rs=j.get('results');need(isinstance(rs,list),'MISSING_SELECTED_RESULTS');by={}
    for r in rs:
        e=r.get('entry');need(e not in by,'DUPLICATE_REPORT_ENTRY',e);by[e]=r
    need(set(by)==set(classes),'INCOMPLETE_SELECTED_REPORT',{'report':len(by),'archive':len(classes)})
    count=Counter()
    for e,r in by.items():
        st=r.get('status');need(st in ['MATCH','MISMATCH','UNRESOLVED','ORIGINAL_MISSING'],'INVALID_STRICT_STATUS',st);count[st]+=1
        need(r.get('recompiled_sha256')==classes[e]['sha256'],'CANDIDATE_REPORT_HASH_CONFLICT',e)
        if e in originals:need(r.get('original_sha256')==originals[e],'ORIGINAL_CLASS_HASH_CONFLICT',e);need(st!='ORIGINAL_MISSING','FALSE_ORIGINAL_MISSING',e)
        else:need(st=='ORIGINAL_MISSING' and not r.get('original_sha256'),'UNBOUND_ORIGINAL_CLASS',e)
        need(isinstance(r.get('differences'),list),'MISSING_DIFFERENCE_ARRAY',e)
        if st=='MATCH':need(not r['differences'] and not r.get('reason'),'CONTRADICTORY_MATCH',e)
        elif st=='MISMATCH':need(r['differences'] and r.get('reason'),'MISSING_FAILURE_DETAILS',e)
        else:need(r.get('reason'),'MISSING_FAILURE_REASON',e)
    for k,v in [('selected',len(rs)),('matched',count['MATCH']),('mismatched',count['MISMATCH']),('unresolved',count['UNRESOLVED']),('original_missing',count['ORIGINAL_MISSING'])]:
        need(type(j.get(k)) is int and j[k]==v,'STRICT_COUNTER_CONFLICT',k)
    need(j.get('errors')==[],'STRICT_REPORT_ERRORS')
    need(j.get('original_class_entries')==entry_count,'ORIGINAL_ENTRY_COUNT_CONFLICT')
    need(j.get('original_only_count')==entry_count-sum(e in originals for e in by),'ORIGINAL_ONLY_COUNT_CONFLICT')
    need(j.get('selected_scope_matches') is (len(rs)>0 and count['MATCH']==len(rs)),'SELECTED_SCOPE_FLAG_CONFLICT')
    return by

def projection(a,b,rows):
    """Require a total, bijective class-identity and byte-hash chain."""
    seen_in=set();seen_out=set();links=[]
    for r in rows:
        x,y=r['input_entry'],r['output_entry'];need(x in a and y in b,'UNBOUND_CHAIN_ENTRY',(x,y));need(x not in seen_in and y not in seen_out,'DUPLICATE_CHAIN_BINDING',(x,y))
        need(r['input_sha256']==a[x]['sha256'] and r['output_sha256']==b[y]['sha256'],'CHAIN_HASH_CONFLICT',(x,y))
        seen_in.add(x);seen_out.add(y);links.append(r)
    for e in set(a)-seen_in:
        need(e in b and e not in seen_out and a[e]['sha256']==b[e]['sha256'],'MISSING_CHANGED_CHAIN_LINK',e)
        seen_out.add(e);seen_in.add(e);links.append({'input_entry':e,'output_entry':e,'input_sha256':a[e]['sha256'],'output_sha256':b[e]['sha256'],'byte_identical_passthrough':True})
    need(seen_in==set(a) and seen_out==set(b),'INCOMPLETE_CHAIN_CLOSURE')
    return sorted(links,key=lambda r:r['input_entry'])

def audit_rows(j,kind,a,b):
    if kind=='namespace-summary':
        ins=j['inputFiles'];outs=j['_artifacts']['files'];result=[]
        need(j['classEntries']==len(a)==len(b),'NAMESPACE_SUMMARY_COUNT_CONFLICT')
        need({q['entry'] for q in outs if q['entry'].endswith('.class')}=={'classes/'+e for e in b},'NAMESPACE_ARTIFACT_SCOPE_CONFLICT')
        audit=[q for q in outs if q['entry']=='audit.jsonl'];need(len(audit)==1 and audit[0]['sha256']==j['auditSha256'],'NAMESPACE_AUDIT_REFERENCE_CONFLICT')
        for r in ins:
            path=norm(r['path']);matches=[e for e in a if path.endswith('/'+e)];need(len(matches)==1,'UNBOUND_NAMESPACE_INPUT',path);e=matches[0]
            out=[q for q in outs if q['entry']=='classes/'+e];need(len(out)==1,'MISSING_NAMESPACE_OUTPUT',e)
            result.append({'input_entry':e,'output_entry':e,'input_sha256':r['sha256'],'output_sha256':out[0]['sha256']})
        need(j.get('allInverseForwardCanonicalIdentity') is True,'NAMESPACE_INVERSE_AUDIT_FAILED');return result
    src=j if isinstance(j,list) else j.get('classes');need(isinstance(src,list),'MISSING_TRANSFORM_CLASS_AUDIT',kind);out=[]
    for r in src:
        e=r.get('entry',r.get('owner','')+('.class' if r.get('owner') else ''))
        out.append({'input_entry':r.get('inputEntry',e),'output_entry':r.get('outputEntry',e),'input_sha256':r.get('input_sha256',r.get('inputSha256',r.get('candidateSha256'))),'output_sha256':r.get('output_sha256',r.get('outputSha256',r.get('restoredSha256')))})
    return out

def saved_conflicts(observations):
    seen={}
    for r in observations:
        # ORIGINAL_MISSING is tied to the exact raw alias entry, not its later owner.
        k=(r['entry'],r['candidate_sha256']);s=r['status'];need(k not in seen or seen[k]==s,'CONFLICTING_IDENTICAL_CANDIDATE_STATUS',k);seen[k]=s

def gain_union(baseline,ordinary,obs):
    saved_conflicts(obs);good={r['entry'] for r in obs if r['status']=='MATCH'}
    return sorted(good-set(baseline)-set(ordinary))

def command_sources(r,cmd,result,argument_snapshot=None):
    arr=result.get('compiler_command',cmd.get('command',cmd.get('arguments',[])))
    need(isinstance(arr,list),'INVALID_RECORDED_COMMAND')
    argv=[str(t) for t in arr];expanded=list(argv)
    for i,arg in enumerate(argv):
        fn=arg[1:] if arg.startswith('@') else arg if arg.endswith(('.args','.argfile')) else None
        if fn:
            p=norm(fn)
            # A durable arguments snapshot is located by its recorded SHA when
            # the original build location has been cleaned or changed.
            if argument_snapshot:
                need(pathlib.PurePosixPath(p).name==pathlib.PurePosixPath(argument_snapshot).name,'ARGUMENT_SNAPSHOT_IDENTITY_CONFLICT');raw,_=r.data(argument_snapshot)
            elif p in r.expected:raw,_=r.data(p)
            else:
                pins=r.assertions[p];hashes={q['sha256'] for q in pins};need(len(hashes)==1,'UNBOUND_COMPILER_ARGUMENTS',p)
                options=[q for q in r.byhash[next(iter(hashes))] if q.endswith(('.args','.argfile'))];need(options,'MISSING_COMPILER_ARGUMENTS',p);raw,_=r.data(sorted(options)[0])
            text=raw.decode('utf-8-sig')
            expanded.extend(text.split('\x00') if '\x00' in text else [a or b for a,b in re.findall(r'"([^"\r\n]*)"|([^\s"]+)',text)])
    return sorted({norm(a) for a in expanded if a.endswith('.java') and not norm(a).startswith(TOOLS)})

def validate_compiler_binding(r,p,compilation,sources,raw):
    cmd,_=r.json(p['command']);res,_=r.json(p['result']);declared=command_sources(r,cmd,res,p.get('argument_snapshot'))
    executables=[]
    exe=cmd.get('executable')
    if isinstance(exe,dict):exe=exe['path']
    if exe:executables.append(exe)
    elif isinstance(cmd.get('command'),list):executables.append(cmd['command'][0])
    if isinstance(res.get('compiler_command'),list):executables.append(res['compiler_command'][0])
    compilation['current_executables_match_saved_pins']=[r.ref(e) for e in sorted(set(executables))]
    if p.get('argument_snapshot'):compilation['compiler_argument_snapshot']=r.ref(p['argument_snapshot'])
    expected=sorted(s['compiler_input_path'] for s in sources)
    need(declared==expected,'COMPILER_SOURCE_SET_CONFLICT',{'scope':p['id'],'command_sources':declared,'snapshots':expected})
    inputpins=[q for q in records([cmd.get('inputs',[]),res.get('inputs',[])]) if isinstance(q.get('path'),str) and q['path'].endswith('.java')]
    for s in sources:
        pins=[q for q in inputpins if norm(q['path'])==s['compiler_input_path']]
        if pins:need(all(q['sha256']==s['sha256'] for q in pins),'COMPILER_SOURCE_HASH_CONFLICT',s['compiler_input_path'])
        need(pins or s['matching_saved_hash_assertions'],'UNATTESTED_SOURCE_SNAPSHOT',s['path'])
    compilation['source_argument_set_checked']=True
    compilation['exact_source_snapshot_count']=len(sources)
    if isinstance(res.get('generated_class_entries'),list):
        need(set(res['generated_class_entries'])==set(raw),'COMPILER_EMITTED_SET_CONFLICT',p['id']);compilation['generated_entry_list_checked']=True

def stage(name,archive,prefix='',report=None,transform=None):return {'name':name,'archive':archive,'prefix':prefix,'report':report,'transform':transform}
def transform(tool,audit,kind='audit',spec=None,summary=None,policy=None):return {'tool':tool,'audit':audit,'kind':kind,'spec':spec,'summary':summary,'embedded_policy':policy}
def loc(path,member):return {'path':path,'member':member}
TOOLS='fabric-mod/tools/deobfuscation/'
PRUNE=TOOLS+'PruneDeadFrameLocals.java';NS=TOOLS+'CompilationNamespaceView.java';NAMES=TOOLS+'RestoreSyntheticMethodNames.java';CAPTURE=TOOLS+'RestoreCapturedFieldNames.java'

def scope_plan(r):
    """Explicit finite set; never scans another active workstream."""
    plans=[]
    def p(n,s):return PREFIX+n+'/'+s
    def add(id,group,stages,command=None,result=None,exit_pointer=None,sources=None,source_pins=None,selected=True,carry=None,context=None):
        plans.append(dict(id=id,group=group,stages=stages,command=command,result=result or command,exit_pointer=exit_pointer,sources=sources,source_pins=source_pins,cycle_selection=selected,carry_from=carry,context=context or []))
    n='lifecycle-v5';z=p(n,'class-and-full-report-proof.zip');j,_=r.json(p(n,'evidence/emitted-source-closure.json'))
    add(n,n,[stage('raw',z,'raw/',p(n,'evidence/raw-strict.json')),stage('adapted',z,'adapted/',p(n,'evidence/adapted-strict.json'),transform(PRUNE,p(n,'evidence/frame-pruning.json'),policy='uniform-compact-v1'))],p(n,'evidence/commands/trial-01-two-settings-compile.json'),exit_pointer='/exit_code',source_pins=j['source_units'])
    n='events-v5';j,_=r.json(p(n,'evidence/source-derivation.json'));sp=[{'path':q['candidate'],'sha256':q['candidateSha256']} for q in j if '/OOOIOHCCCRHHIIRHHIORRIOIRORICO.java' in q['candidate']]
    for tag in ['03-registration-interface-fastutil','04-registration-interface-distinct']:
        stages=[stage('raw',p(n,'evidence/'+tag+'-classes.zip'),report=p(n,'evidence/'+tag+'-strict.json'))]
        if tag.startswith('04'):stages.append(stage('restored',p(n,'evidence/04-registration-interface-restored-classes.zip'),report=p(n,'evidence/04-registration-interface-restored-strict.json'),transform=transform(NAMES,p(n,'evidence/distinct-interface-name-restore-audit.json'),spec=p(n,'synthetic-distinct-interface-names.tsv'))))
        add(n+'/'+tag,n,stages,p(n,'evidence/'+tag+'-compile-command.json'),p(n,'evidence/'+tag+'-compile-result.json'),'/exitCode',source_pins=sp,selected=tag.startswith('04'))
    n='hud-editor-v5'
    for trial in ['01','02']:
        base='trial-'+trial;j,_=r.json(p(n,'evidence/'+base+'/compiler-summary.json'))
        stages=[stage('raw',p(n,'evidence/class-archives/'+base+'-raw.zip')),stage('restored',p(n,'evidence/class-archives/'+base+'-restored.zip'),report=p(n,'evidence/'+base+'.selected.json'),transform=transform(NS,p(n,'evidence/'+base+'-namespace-restore-audit.jsonl'),'jsonl',spec=p(n,'namespace.json')))]
        if trial=='02':stages.append(stage('pruned',p(n,'evidence/class-archives/trial-02-pruned.zip'),report=p(n,'evidence/trial-02-pruned.selected.json'),transform=transform(PRUNE,p(n,'evidence/frame-pruning.json'),policy='uniform-compact-v1')))
        add(n+'/'+base,n,stages,p(n,'evidence/commands/'+base+'-compile.command.json'),p(n,'evidence/commands/'+base+'-compile.result.json'),'/exitCode',source_pins=j['sources'])
        if trial=='01':plans[-1]['selection_exclude_layout']=True
    n='hud-switch-field-v5'
    add(n,n,[stage('carried-pruned',p(n,'inputs/trial-02-pruned.zip')),stage('field-restored',p(n,'evidence/archives/real-complete-closure-restored.zip'),report=p(n,'evidence/real-complete-closure.selected.json'),transform=transform(p(n,'tools/RestoreStaticSyntheticIntArrayFieldNamesV5.java'),p(n,'evidence/real-transform-audit.json'),spec=p(n,'mapping.tsv')))],carry='hud-editor-v5/trial-02',context=[p(n,'evidence/extraction-no-replay.json')])
    n='apollo-api-v5';j,_=r.json(p(n,'evidence/trials/raw-supported/trial.json'))
    add(n+'/raw-supported',n,[stage('raw',p(n,'evidence/trials/raw-supported/emitted-classes.zip'),report=p(n,'evidence/trials/raw-supported/strict.compact.json'))],p(n,'evidence/trials/raw-supported/invocation.json'),p(n,'evidence/trials/raw-supported/report.json'),'/compile_exit',source_pins=[{'path':s['snapshot'],'sha256':s['sha256'],'input_path':p(n,'sources/'+s['source'])} for s in j['sourceStates']],selected=False)
    plans[-1]['argument_snapshot']=p(n,'evidence/trials/raw-supported/compiler.args')
    n='apollo-api-frame-v5'
    add(n,n,[stage('carried-raw',p(n,'evidence/raw-three-complete-closures.zip')),stage('pruned',p(n,'evidence/pruned-three-complete-closures.zip'),report=p(n,'evidence/strict.compact.json'),transform=transform(PRUNE,p(n,'evidence/pruning.json'),policy='uniform-compact-v1'))],carry='apollo-api-v5/raw-supported',context=[p(n,'evidence/carry-receipt.json')])
    n='render-input-v5';z=p(n,'evidence/all-build-outputs.zip');j,_=r.json(p(n,'evidence/source-provenance.json'))
    add(n+'/base',n,[stage('carried-named',z,'base-input/'),stage('pruned',z,'base-pruned/',p(n,'evidence/base-pruned-strict.json'),transform(PRUNE,p(n,'evidence/base-prune-report.json'),policy='uniform-compact-v1'))],source_pins=[j['base']['source']],carry='baseline:render-input',context=[p(n,'evidence/historical-no-replay-receipt.json')])
    add(n+'/composite',n,[stage('raw',z,'composite-trial-01/classes/'),stage('types',z,'composite-trial-01/restored/classes/',transform=transform(NS,loc(z,'composite-trial-01/restored/audit.jsonl'),'jsonl',spec=p(n,'namespace.json'))),stage('named',z,'composite-trial-01/named-classes/',p(n,'evidence/composite-trial-01-named-strict.json'),transform(NAMES,p(n,'evidence/composite-trial-01-method-restoration-audit.json'),spec=p(n,'composite-trial-01-synthetic-method-names.tsv')))],p(n,'evidence/composite-trial-01-source-compile-command.json'),p(n,'evidence/composite-trial-01-source-compile-result.json'),'/exitCode',source_pins=[j['composite']['newSource']])
    plans[-1]['source_pins'][0]['input_path']='fabric-mod/build/render-input-v5-recovery/composite-trial-01/source/'+j['composite']['newSource']['path'].split('/sources/',1)[1]
    n='config-v5'
    for trial in ['trial-01','trial-02','trial-03','final-subset']:
        j,_=r.json(p(n,'evidence/'+trial+'-compiler-report.json'));stages=[]
        for tag,suffix in [('raw','raw'),('restored','restored'),('named','named'),('final','final-all-two' if trial=='final-subset' else 'final-all-three')]:
            arc=p(n,'evidence/class-bytes/'+trial+'-'+tag+'-all-'+('two' if trial=='final-subset' else 'three')+'.zip');rep=p(n,'evidence/'+trial+'-strict-'+suffix+'.json')
            tr=None
            if tag=='restored':tr=transform(NS,p(n,'evidence/namespace-audits/'+trial+'/summary.json'),'namespace-summary',p(n,'namespace.json'),summary=p(n,'evidence/namespace-audits/'+trial+'/artifacts.json'))
            elif tag=='named':tr=transform(NAMES,p(n,'evidence/'+trial+'-name-audit.json'),spec=p(n,trial+'/names.tsv'))
            elif tag=='final':tr=transform(PRUNE,p(n,'evidence/'+trial+'-pruning.json'),policy='uniform-compact-v1')
            stages.append(stage(tag,arc,report=rep,transform=tr))
        cmd={'trial-01':'trial-01-sequencing-compile-coordinator.json','trial-02':'trial-02-separate-predicates-compile.json','trial-03':'trial-03-compile.json','final-subset':'final-subset-compile.json'}[trial]
        sources=None
        if trial in ['trial-03','final-subset']:sources=[p(n,'sources-trial-03/'+o+'.java') for o in j['sourceOwners']]
        add(n+'/'+trial,n,stages,p(n,'evidence/commands/'+cmd),p(n,'evidence/'+trial+'-compiler-report.json'),'/compile_exit',sources=sources,selected=trial=='final-subset',context=[p(n,'evidence/source-provenance.json'),p(n,'manifest-'+trial+'.json')])
        if trial=='trial-01':
            plans[-1]['source_pins']=[q for q in j['inputs'] if q['path'].endswith('.java') and '/sources/' in q['path']]
            plans[-1]['argument_snapshot']=p(n,'evidence/compiler/trial-01/compiler-worker.args')
        elif trial=='trial-02':
            aj,ar=r.json(p(n,'evidence/compiler/trial-02-arguments.json'))
            plans[-1]['source_pins']=[q for q in aj['inputFiles'] if q['path'].endswith('.java') and '/sources/' in q['path']]
            plans[-1]['context'].append(ar['path'])
    n='coordinates-v5';z=p(n,'evidence/trial-02-biome/generated-classes.zip');j,_=r.json(p(n,'candidate-manifest.json'));stem='evidence/trial-02-biome/'
    stages=[]
    for tag in ['raw','types','names','pruned','captured']:
        tr=None
        if tag=='types':tr=transform(NS,p(n,stem+'types-audit/audit.jsonl'),'jsonl',p(n,'namespace-config.json'))
        elif tag=='names':tr=transform(NAMES,p(n,stem+'synthetic-method-audit.json'),spec=p(n,stem+'synthetic-method-names.tsv'))
        elif tag=='pruned':tr=transform(PRUNE,p(n,stem+'frame-prune.json'),policy='uniform-compact-v1')
        elif tag=='captured':tr=transform(CAPTURE,p(n,stem+'captured-field-audit.json'),spec=p(n,stem+'captured-field-names-fixed.tsv'))
        stages.append(stage(tag,z,tag+'/',p(n,stem+tag+'-strict.json'),tr))
    add(n,n,stages,p(n,stem+'source-compile-command.json'),p(n,stem+'source-compile-result.json'),'/exit',source_pins=j['sourcePins'],context=[p(n,'candidate-manifest.json')])
    n='events-dependency-v5';stages=[]
    for tag,name in [('01','raw'),('02','types'),('03','names')]:
        tr=transform(NS,p(n,'work/02-types/audit.jsonl'),'jsonl',p(n,'namespace.json')) if tag=='02' else transform(NAMES,p(n,'evidence/03-name-restoration-audit.json'),spec=p(n,'synthetic-names.tsv')) if tag=='03' else None
        stages.append(stage(name,p(n,'evidence/'+tag+'-'+name+'-classes.zip'),report=p(n,'evidence/'+tag+'-'+name+'-strict.json'),transform=tr))
    j,_=r.json(p(n,'evidence/target-inputs.json'))
    sp=[q for q in records(j) if str(q.get('path','')).endswith('.java') and '/sources/' in norm(q['path'])]
    add(n,n,stages,p(n,'evidence/01-target-compile-command.json'),p(n,'evidence/01-target-compile-result.json'),'/exitCode',source_pins=sp)
    return plans

def parse_audit(r,tr,a,b):
    if tr['kind']=='jsonl':
        raw,ref=r.data(tr['audit']);j=[loads(line) for line in raw.decode('utf-8-sig').splitlines() if line.strip()]
    else:
        j,ref=r.json(tr['audit'])
        if tr['kind']=='namespace-summary':j['_artifacts']=r.json(tr['summary'])[0]
    rows=audit_rows(j,tr['kind'],a,b);links=projection(a,b,rows)
    out={'kind':tr['kind'],'tool':r.ref(tr['tool']),'audit':ref,'links':links}
    if isinstance(j,dict) and 'source_sha256' in j:
        need(j['source_sha256']==out['tool']['sha256'] and norm(j['source'])==out['tool']['path'],'TRANSFORM_TOOL_HASH_CONFLICT')
    if tr.get('spec'):
        out['spec']=r.ref(tr['spec'])
        if isinstance(j,dict) and 'mappingSha256' in j:need(j['mappingSha256']==out['spec']['sha256'],'TRANSFORM_SPEC_HASH_CONFLICT',{'audit':tr['audit'],'recorded':j['mappingSha256'],'spec':out['spec']})
    else:
        need(tr.get('embedded_policy'),'MISSING_TRANSFORM_SPEC_OR_POLICY');out['embedded_policy']=tr['embedded_policy']
        need(isinstance(j,dict) and j.get('policy')==tr['embedded_policy'],'TRANSFORM_POLICY_CONFLICT')
    if tr.get('summary'):out['archive_projection']=r.ref(tr['summary'])
    if tr['kind']=='namespace-summary':
        provenance=j['provenance']
        for role,pin in [('config',out['spec']),('toolSource',out['tool'])]:
            need(provenance[role]['sha256']==pin['sha256'] and norm(provenance[role]['path'])==pin['path'],'NAMESPACE_PROVENANCE_PIN_CONFLICT',role)
        summarypins=[q for q in j['_artifacts']['files'] if q['entry']=='summary.json']
        need(len(summarypins)==1 and summarypins[0]['sha256']==ref['sha256'],'NAMESPACE_SUMMARY_REFERENCE_CONFLICT')
        out['per_class_binding_authority']='sealed summary inputFiles joined by exact unchanged entry to sealed artifacts output classes; both archived class byte sets verified'
        out['plain_audit_jsonl']={'available_in_reviewed_inventory':False,'saved_reference_sha256':j['auditSha256'],'bytes_verified':False,'limitation':'The plain per-class inverse audit bytes are not preserved. The saved summary and output inventory bind the stage, but do not substitute for those missing audit bytes.'}
    return out

def original_map(r,entries):
    r.ref(JAR);r.file(ORACLE,ORACLE_SHA)
    with zipfile.ZipFile(ROOT/JAR) as z:
        names=z.namelist();need(len(names)==len(set(names)),'DUPLICATE_ORIGINAL_ARCHIVE_ENTRY')
        class_names={n for n in names if n.endswith('.class')};r.original_entries=class_names
        return {e:sha(z.read(e)) for e in entries if e in class_names},len(class_names)

def run_checks_and_build(r):
    plans=scope_plan(r);need(len({p['id'] for p in plans})==len(plans),'DUPLICATE_SCOPE_ID')
    # Check every reviewed inventory artifact before consuming selected evidence.
    r.verify_before()
    compiler_tools=[r.ref(TOOLS+n) for n in ['OriginalSourceCompiler.java','OriginalRoundtrip.java']]
    old,oldref=r.json(OLD_LEDGER);baseline,baseref=r.json(OLD_INDEX);ordinary,ordinaryref=r.json(ORDINARY)
    expected_baseline={c['entry'] for c in baseline['classes']};need(len(expected_baseline)==23 and expected_baseline==set(old['historical_adapted_entries']),'BASELINE_CARRY_CONFLICT')
    need(old['new_adapted_matches']==0 and old['new_ordinary_matches']==0,'BASELINE_CARRY_NOT_HISTORICAL')
    obs=[];scopes=[];byid={};allentries={c['entry'] for c in baseline['classes']}
    views={}
    for p in plans:
        views[p['id']]=[r.archive(s['archive'],s['prefix']) for s in p['stages']]
        for v in views[p['id']]:allentries.update(v['classes'])
    allentries.update(ordinary['structurally_matched_entries_any_batch'])
    originals,total=original_map(r,allentries)
    need(total==17432,'ORIGINAL_ENTRY_COUNT_CONFLICT')
    for c in baseline['classes']:need(originals.get(c['entry'])==c['original_sha256'],'BASELINE_ORIGINAL_HASH_CONFLICT',c['entry'])
    manual=[]
    for f in [PREFIX+'events-v5/evidence/01-result-event-strict.json',PREFIX+'hud-editor-v5/evidence/trial-03-padding-contract.selected.json']:
        j,ref=r.json(f);entries=[q['entry'] for q in j['results'] if q['status']=='MATCH'];need(len(entries)==j['selected']==j['matched'] and not j['mismatched'] and not j['unresolved'],'INVALID_MANUAL_EXCLUSION_SET')
        manual.append({'report':ref,'entries':entries,'purpose':'exact exclusion only; ordinary compiler/source/archive validation is the main coordinator responsibility'})
    ordset=set(ordinary['structurally_matched_entries_any_batch']);need(len(ordset)==ordinary['unique_structurally_matched_classes_any_batch'],'ORDINARY_LEDGER_SET_CONFLICT')
    need(ordinary['original_jar_sha256']==JAR_SHA and ordinary['oracle_sha256']==ORACLE_SHA,'ORDINARY_IDENTITY_CONFLICT')
    for row in ordinary['classes']:
        if row['entry'] in ordset:need(any(o['status']=='MATCH' and o['original_sha256']==originals[row['entry']] for o in row['observations']),'ORDINARY_EXCLUSION_NOT_BOUND',row['entry'])
    for m in manual:ordset.update(m['entries'])
    for p in plans:
        vs=views[p['id']];sources=[];cmd=None;compilation=None
        if p['source_pins'] is not None:
            for s in p['source_pins']:
                src=r.source(s['path'],s['sha256'])
                if s.get('input_path'):
                    src['compiler_input_path']=s['input_path'];src['matching_saved_hash_assertions']=sorted({q['authority'] for q in r.assertions[s['input_path']] if q['sha256']==s['sha256']})
                sources.append(src)
        elif p['sources'] is not None:sources=[r.source(s) for s in p['sources']]
        if p['command']:
            cmd,cr=r.json(p['command']);res,rr=r.json(p['result']);exitcode=ptr(res,p['exit_pointer']);need(type(exitcode)is int,'MISSING_COMPILER_EXIT',p['id'])
            compilation={'command':cr,'result':rr,'exit_pointer':p['exit_pointer'],'saved_exit_code':exitcode,'recorded_command':cmd,'no_command_executed':True}
        carry=None
        if p['carry_from']:
            upstream=p['carry_from']
            if upstream.startswith('baseline:'):
                name=upstream.split(':')[1];candidates=[o for o in old['observations'] if o['scope']==name and o['stage']=='final-selected-scope']
                for e,c in vs[0]['classes'].items():need(any(o['entry']==e and o['candidate_sha256']==c['sha256'] for o in candidates),'HISTORICAL_CANDIDATE_CARRY_CONFLICT',e)
                carry={'upstream_ledger':oldref,'scope':name,'scope_record':next(s for s in old['scopes'] if s['id']==name),'class_hashes_checked':True,'past_ledger_validation_replayed':False}
                for s in sources:need(any(q.get('sha256')==s['sha256'] or q.get('before_sha256')==s['sha256'] for q in records(carry['scope_record'])),'HISTORICAL_SOURCE_CARRY_UNBOUND',s['path'])
                historical_selection,hsref=r.json(PREFIX+'adapted-ledger-v5/baseline-selection.json')
                carry['upstream_selection']=hsref;carry['complete_saved_chain']=next(s for s in historical_selection['scopes'] if s['id']==name)
                chosen={o for s in sources for o in s['declared_owners']}
                need({q['entry'] for q in carry['scope_record']['bindings'] if q['owner'] in chosen}==set(vs[0]['classes']),'INCOMPLETE_HISTORICAL_SOURCE_CARRY')
                compilation=carry['scope_record']['compilation'];compilation=copy.deepcopy(compilation);compilation['saved_exit_code']=compilation['exit_code']
            else:
                need(upstream in byid,'MISSING_UPSTREAM_SCOPE',upstream);up=byid[upstream];prev=up['stages'][-1]['classes']
                for e,c in vs[0]['classes'].items():need(e in prev and prev[e]['sha256']==c['sha256'],'CARRIED_CLASS_BYTES_CONFLICT',e)
                if not sources:
                    upowners=up['stages'][-1]['source_bindings'];sourcekeys={upowners[e]['source']['sha256'] for e in vs[0]['classes']};sources=[s for s in up['sources'] if s['sha256'] in sourcekeys]
                sourcekeys={s['sha256'] for s in sources}
                need({e for e,q in up['stages'][-1]['source_bindings'].items() if q['source']['sha256'] in sourcekeys}==set(vs[0]['classes']),'INCOMPLETE_SOURCE_CARRY')
                carry={'upstream_scope':upstream,'upstream_stage':up['stages'][-1]['name'],'complete_source_selection_only':True,'hashes_checked':True,'no_replay':True}
                compilation=up['compilation']
        source_limit=None
        need(sources,'MISSING_SOURCE_SNAPSHOT',p['id'])
        if p['command'] and sources:validate_compiler_binding(r,p,compilation,sources,vs[0]['classes'])
        bind=bind_owners(vs[0]['classes'],sources) if sources else {};stages=[]
        for i,(s,v) in enumerate(zip(p['stages'],vs)):
            trans=None
            if i:
                need(s['transform'],'MISSING_TRANSFORMATION_LINK',p['id']);trans=parse_audit(r,s['transform'],vs[i-1]['classes'],v['classes'])
                bind={q['output_entry']:bind[q['input_entry']] for q in trans['links']} if bind else {}
            by={};report=None
            if s['report']:
                j,report=r.json(s['report']);by=check_report(j,v['classes'],originals,total)
                for e,row in by.items():obs.append({'scope':p['id'],'group':p['group'],'stage':s['name'],'report':report,'entry':e,'status':row['status'],'candidate_sha256':row['recompiled_sha256'],'original_sha256':row.get('original_sha256'),'reason':row.get('reason'),'differences':row['differences'],'source_binding':bind.get(e),'is_experiment_endpoint':i==len(vs)-1})
            stages.append({'name':s['name'],'archive':v['archive'],'archive_prefix':v['prefix'],'classes':v['classes'],'source_bindings':copy.deepcopy(bind),'transformation':trans,'strict_report':report,'selected_results':list(by.values()),'unmeasured_raw_scope':s['report'] is None})
        last=stages[-1];need(last['strict_report'] is not None,'MISSING_FINAL_SELECTED_REPORT',p['id'])
        selected=list(last['classes']) if p['cycle_selection'] else []
        if p.get('selection_exclude_layout'):
            selected=[e for e in selected if '$' not in e and 'ICOIIRIRRICCHHCCHRIHCHIROCOOHO.class'!=e.rsplit('/',1)[-1]]
            need(len(selected)==2,'HUD_DISJOINT_SELECTION_CONFLICT')
        unit=[]
        for source in sources:
            es=[e for e,v in last['source_bindings'].items() if v['source']['sha256']==source['sha256']]
            rs={q['entry']:q for q in last['selected_results']}
            # Full physical source closure, including all nested compiler outputs.
            expected_original={e for e in r.original_entries if any(e==o+'.class' or e.startswith(o+'$') for o in source['declared_owners'])}
            complete=bool(es) and set(es)==expected_original and all(e in rs and rs[e]['status']=='MATCH' for e in es) and compilation['saved_exit_code']==0
            unit.append({'source':source,'entries':sorted(es),'expected_original_entries':sorted(expected_original),'all_original_nested_entries_present':set(es)==expected_original,'fully_matching_saved_emitted_closure':complete,'contributes_to_cycle_selection':bool(set(es)&set(selected)),'independent_source_or_runtime_equivalence_proven':False})
        if p['cycle_selection']:
            need(sources and source_limit is None and compilation['saved_exit_code']==0,'UNJUSTIFIED_PROOF_ELIGIBILITY',p['id'])
            need(set(selected)<=set(last['source_bindings']),'UNBOUND_SELECTED_SOURCE',p['id'])
        out={'id':p['id'],'group':p['group'],'compilation':compilation,'sources':sources,'source_snapshot_limitation':source_limit,'carry':carry,'context':[r.ref(x) for x in p['context']],'stages':stages,'cycle_selected_entries':sorted(selected),'source_units':unit}
        scopes.append(out);byid[p['id']]=out
    saved_conflicts(obs)
    cycleobs=[o for o in obs if o['is_experiment_endpoint'] and o['entry'] in byid[o['scope']]['cycle_selected_entries']]
    gains=gain_union(expected_baseline,ordset,cycleobs);currentmatches={o['entry'] for o in cycleobs if o['status']=='MATCH'}
    baseline_nonordinary=expected_baseline-ordset;adapted=sorted(baseline_nonordinary|set(gains));need(not set(adapted)&ordset,'ORDINARY_ADAPTED_OVERLAP')
    groups=[];earlier=set(expected_baseline)|ordset
    for g in ['lifecycle-v5','events-v5','hud-editor-v5','hud-switch-field-v5','apollo-api-frame-v5','render-input-v5','config-v5','coordinates-v5','events-dependency-v5']:
        os=[o for o in cycleobs if o['group']==g];ms={o['entry'] for o in os if o['status']=='MATCH'};delta=sorted(ms-earlier);earlier.update(ms)
        groups.append({'group':g,'selected_observations':len(os),'statuses':dict(Counter(o['status'] for o in os)),'incremental_new_entries':delta,'new_entries_count':len(delta),'earlier_matching_duplicates':sorted(ms-set(delta))})
    index={'schema':'adapted-cycle-saved-index-v5','evidence_kind':'supplemental metadata aggregation of coordinator-reviewed saved evidence; no new measurement','original_jar':r.ref(JAR),'oracle':r.ref(ORACLE),'baseline_carry':{'index':baseref,'ledger':oldref,'entries':sorted(expected_baseline),'current_nonordinary_entries':sorted(baseline_nonordinary),'historical_failures_retained':old['final_selected_failures'],'old_raw_and_final_observations':len(old['observations']),'no_revalidation_or_replay':True},'ordinary_exclusions':{'coordinator_ledger':ordinaryref,'coordinator_count':len(ordinary['structurally_matched_entries_any_batch']),'manual_reports':manual,'union_entries':sorted(ordset),'union_count':len(ordset),'ordinary_measurements_created_or_imported':False,'qualification':'Manual entries are exclusion-only pending main coordinator compiler/source/archive validation.'},'counts':{'historical_adapted':len(baseline_nonordinary),'new_adapted':len(gains),'cumulative_nonordinary_adapted':len(adapted),'ordinary_exclusion_union':len(ordset),'ordinary_plus_adapted_union':len(ordset|set(adapted)),'cycle_selected_observations':len(cycleobs),'cycle_selected_statuses':dict(Counter(o['status'] for o in cycleobs)),'all_new_chain_report_observations':len(obs),'all_new_chain_nonmatches':sum(o['status']!='MATCH' for o in obs)},'new_entries':gains,'cumulative_adapted_entries':adapted,'groups':groups,'scopes':scopes,'observations':obs,'cycle_selected_observations':cycleobs,'limits':['Saved inventory pins bind reviewed bytes, not historical execution or digital signatures.','This new adapter reads metadata/class structures; it never runs compilers, transformations, oracle comparisons or any fixture suite.','Raw scopes without saved strict reports are explicitly unmeasured here; they are not assumed to match.','Individual matches do not imply complete passing source units; source-unit closure flags refer only to all physical emitted outputs.','Unknown attributes, original report truncation and failed scopes are retained. No source semantic, full JVM, runtime or whole-client parity claim.','Historical baseline is carried from the immutable 23-identity ledger, with its protected-set and truncation limitations unchanged.']}
    classrows=[]
    for entry in adapted:
        historical=entry in expected_baseline
        classrows.append({'entry':entry,'original_sha256':originals[entry],'historical_carry':historical,'new_this_index':entry in gains,'ordinary_overlap':False,
            'baseline_class':{'ledger':oldref,'json_pointer':'/classes/'+str(next(i for i,c in enumerate(old['classes']) if c['entry']==entry))} if historical else None,
            'current_match_observations':[{'scope':o['scope'],'stage':o['stage'],'candidate_sha256':o['candidate_sha256'],'report':o['report'],'source_binding':o['source_binding']} for o in cycleobs if o['entry']==entry and o['status']=='MATCH'],
            'all_current_observation_pointers':['/observations/'+str(i) for i,o in enumerate(obs) if o['entry']==entry],
            'complete_current_source_units':[{'scope':s['id'],'source':u['source']} for s in scopes for u in s['source_units'] if entry in u['entries'] and u['contributes_to_cycle_selection'] and u['fully_matching_saved_emitted_closure']]})
    index['classes']=classrows;index['new_ordinary_entries']=[]
    index['unchanged_compiler_helper_sources']=compiler_tools
    index['counts']['duplicate_cycle_matching_observations']=len([o for o in cycleobs if o['status']=='MATCH'])-len(currentmatches)
    index['counts']['historical_overlap_unique_current_matches']=len(currentmatches&expected_baseline)
    index['counts']['complete_current_source_units']=sum(u['contributes_to_cycle_selection'] and u['fully_matching_saved_emitted_closure'] for s in scopes for u in s['source_units'])
    return index,plans

def main():
    r=Registry();index,plans=run_checks_and_build(r)
    if '--check' in sys.argv:
        need(loads((OWN/'adapted-class-index.json').read_bytes())==index,'AGGREGATE_READBACK_CONFLICT')
        print(json.dumps({'status':'METADATA_READBACK_PASS','counts':index['counts']},indent=2));return
    write('scope-plan.json',{'schema':'adapted-cycle-index-v5-finite-scope-plan','scopes':plans})
    write('adapted-class-index.json',index)
    write('failures.json',{'schema':'adapted-cycle-index-v5-preserved-failures','historical_baseline_ledger':r.ref(OLD_LEDGER),'historical_final_failures':index['baseline_carry']['historical_failures_retained'],'new_chain_failure_observations':[o for o in index['observations'] if o['status']!='MATCH'],'disclosure':'Every retained saved selected reason/difference is unchanged. This is not a new oracle report.'})
    write('consumed-evidence.json',{'schema':'adapted-cycle-index-v5-consumed-evidence','files':sorted(r.used.values(),key=lambda q:q['path']),'extra_hash_checked_inputs':sorted(r.extra.values(),key=lambda q:q['path'])})
    print(json.dumps(index['counts'],indent=2))
if __name__=='__main__':main()
