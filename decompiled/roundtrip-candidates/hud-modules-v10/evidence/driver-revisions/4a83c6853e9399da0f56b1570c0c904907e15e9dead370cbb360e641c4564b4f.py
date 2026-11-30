"""Worker 09: bounded, static, complete HUD feature-owner recovery."""
from pathlib import Path
import hashlib,json,datetime,subprocess,sys,time,zipfile,re,difflib,shutil,importlib.util,csv,io
ROOT=Path(__file__).resolve().parents[3]
OWN=Path(__file__).resolve().parent
EV=OWN/'evidence'
BUILD=ROOT/'fabric-mod/build/hud-modules-v10'
J17=Path('C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot')
J21=Path('C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot')
JAVA=J21/'bin/java.exe';JAVAC=J17/'bin/javac.exe';JAVAP=J17/'bin/javap.exe'
TD=ROOT/'fabric-mod/tools/deobfuscation'
TOOLS=[TD/(n+'.java') for n in ['CompilationNamespaceView','RecoveredClassVerifier','RestoreSyntheticMethodNames','PruneDeadFrameLocals']]+[ROOT/'decompiled/roundtrip-candidates/fps-v3/tools/PipelineFacts.java']
ASM=[ROOT/'decompiled/roundtrip-candidates/hud-editor-v5/dependencies'/n for n in ['asm-9.8.jar','asm-commons-9.8.jar','asm-tree-9.8.jar','asm-analysis-9.8.jar']]
CP=';'.join(map(str,[BUILD/'tools',*ASM]))
MODULES=['pack-organizer','color-saturation','fog']
def now():return datetime.datetime.now(datetime.timezone.utc).isoformat()
def sha(b):return hashlib.sha256(b).hexdigest()
def save(p,v):
 p=Path(p);p.parent.mkdir(parents=True,exist_ok=True);p.write_text(json.dumps(v,indent=2,ensure_ascii=False)+'\n',encoding='utf-8')
def rec(p):
 p=Path(p).resolve();b=p.read_bytes();return dict(path=str(p),sha256=sha(b),length=len(b))
def pin(p,role='consumed static input',timing='before-content-use'):
 p=Path(p);p=p if p.is_absolute() else ROOT/p;b=p.read_bytes();r=rec(p);r.update(role=role,timing=timing,observedUtc=now());EV.mkdir(parents=True,exist_ok=True)
 with (EV/'pins.jsonl').open('a',encoding='utf-8') as f:f.write(json.dumps(r)+'\n')
 return b
def load(p,late=False):return json.loads(pin(p,timing='after-first-read; no historical timing claim' if late else 'before-content-use').decode('utf-8-sig'))
def run(label,args,role,inputs=()):
 d=EV/'commands';d.mkdir(parents=True,exist_ok=True);base=d/label;assert not base.with_suffix('.json').exists(),'No replay'
 pin(args[0],'executable','before-invocation')
 for p in inputs:pin(p,'invocation input','before-invocation')
 revision=Path(__file__).read_bytes();rp=EV/'driver-revisions'/(sha(revision)+'.py');rp.parent.mkdir(exist_ok=True)
 if not rp.exists():rp.write_bytes(revision)
 start=now();tick=time.perf_counter();p=subprocess.run(list(map(str,args)),cwd=ROOT,capture_output=True)
 base.with_suffix('.stdout.txt').write_bytes(p.stdout);base.with_suffix('.stderr.txt').write_bytes(p.stderr)
 save(base.with_suffix('.json'),dict(label=label,role=role,argv=list(map(str,args)),expandedArgfiles=[],cwd=str(ROOT),startUtc=start,finishUtc=now(),elapsedSeconds=time.perf_counter()-tick,exitCode=p.returncode,driver=rec(rp),stdoutSha256=sha(p.stdout),stderrSha256=sha(p.stderr)))
 print(json.dumps(dict(label=label,exitCode=p.returncode)),flush=True);return p
def checked(p):
 z=zipfile.ZipFile(p);ns=z.namelist();cs=[n for n in ns if n.endswith('.class')]
 assert len(ns)==len(set(ns)) and len(cs)==len({n.casefold() for n in cs})
 assert not any(n.startswith('META-INF/versions/') for n in cs)
 assert not any(n.startswith('/') or '..' in n.split('/') or '\\' in n for n in ns)
 return z
def emitted(d):return [dict(entry=p.relative_to(d).as_posix(),**rec(p)) for p in sorted(Path(d).rglob('*.class'))]
def rows():return json.loads((EV/('selection-active.json' if (EV/'selection-active.json').exists() else 'selection.json')).read_text())['selected']
def revise():
 prior=json.loads((EV/'selection.json').read_text());witness=EV/'commands/04-original-witness.stdout.txt';text=witness.read_bytes().decode('latin-1');parts=text.split('Classfile jar:file:')
 blocked=[]
 for r in prior['selected']:
  sections=[p for p in parts if any(c['entry'] in p.split('\n')[0] for c in r['closure'])]
  assert len(sections)==len(r['closure'])
  if any(re.search(r'^\s*Runtime(?:Invisible|Visible)TypeAnnotations:',p,re.M) for p in sections):blocked.append(r)
 assert [r['module'] for r in blocked]==['fog']
 save(EV/'preflight-stop.json',dict(bootstrapWrapperExit=1,nativeWitnessExit=0,blocked=blocked,witness=rec(witness),reason='Fog original outer contains RuntimeInvisibleTypeAnnotations, unsupported by frozen oracle. Stop before target compile; do not retry unchanged.',materialCompilerHypothesesSpent=0))
 prior['selected']=[r for r in prior['selected'] if r['module']!='fog'];prior['supersedes']='selection.json, before any target compiler';save(EV/'selection-active.json',prior)
def bootstrap():
 if not BUILD.exists():BUILD.mkdir(parents=True)
 assert not (EV/'commands').exists(),'bootstrap may resume only before any native measurement'
 late=['decompiled/roundtrip-candidates/cycle-v10-coordination/README.md','fabric-mod/docs/deobfuscation/roundtrip/ACCELERATION-RESEARCH.md','fabric-mod/docs/deobfuscation/roundtrip/hud-modules-v9.md','fabric-mod/docs/deobfuscation/roundtrip/hud-modules-v8.md','decompiled/roundtrip-candidates/hud-modules-v9/recover.py','decompiled/roundtrip-candidates/hud-modules-v9/abi.py','decompiled/roundtrip-candidates/hud-modules-v8/discover.py','decompiled/roundtrip-candidates/hud-modules-v8/evidence/discovery.json','decompiled/roundtrip-candidates/cycle-index-v8/class-index.json','decompiled/roundtrip-candidates/coordinator-admissions-v9/admissions-008.json','decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json','fabric-mod/docs/generated/native-module-traces.csv']
 for p in late:pin(p,timing='after-first-read; endpoint equality does not establish earlier pin timing')
 for p in [ROOT/'.gitignore',ROOT/'lunar-original.jar',*TOOLS,*ASM]:pin(p)
 assert rec(ROOT/'lunar-original.jar')['sha256']=='6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'
 assert rec(TOOLS[1])['sha256']=='cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'
 pin(sys.executable,'Python interpreter','after-first-use environment qualification')
 for j in [J17,J21]:
  for part in ['bin/java.exe','bin/javac.exe','bin/javap.exe','lib/modules','lib/ct.sym','release']:pin(j/part)
 baseline=load(ROOT/'decompiled/roundtrip-candidates/cycle-index-v8/class-index.json');reserved={r['entry'] for r in baseline['classes']}
 adm=load(ROOT/'decompiled/roundtrip-candidates/coordinator-admissions-v9/admissions-008.json')
 def entries(value):
  if isinstance(value,dict):
   for k,v in value.items():
    if k=='entry' and isinstance(v,str) and v.endswith('.class'):reserved.add(v)
    else:entries(v)
  elif isinstance(value,list):
   for v in value:entries(v)
 for c in adm['contributions']:entries(load(ROOT/c['path']))
 r=load(ROOT/'decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json');reserved.update(x['entry'] if isinstance(x,dict) else x for x in r['reserved_entries'])
 for scope,name in [('client-values-v9','accepted-entries.json'),('network-rules-v9','accepted-entries.json'),('hud-modules-v9','accepted-classes.json'),('render-resource-v9','ledger.json')]:entries(load(ROOT/f'decompiled/roundtrip-candidates/{scope}/{name}'))
 inventory=list(csv.DictReader(io.StringIO(pin(ROOT/'fabric-mod/docs/generated/native-module-traces.csv').decode('utf-8-sig'))));selected=[]
 with checked(ROOT/'lunar-original.jar') as z:
  for module in MODULES:
   row=next(r for r in inventory if r['moduleId']==module);owner=row['source'][:-5];closure=sorted(n for n in z.namelist() if n==owner+'.class' or n.startswith(owner+'$') and n.endswith('.class'))
   assert closure and not set(closure)&reserved
   source=ROOT/'decompiled/render-complete/raw'/row['source'];data=pin(source,'exact upstream decompiled source','after-first-preview before-snapshot')
   dest=OWN/'source-inputs'/row['source'];dest.parent.mkdir(parents=True,exist_ok=True);dest.write_bytes(data)
   selected.append(dict(module=module,owner=owner,source=rec(source),snapshot=rec(dest),inventory=row,closure=[dict(entry=n,sha256=sha(z.read(n)),length=len(z.read(n))) for n in closure],reservedOverlap=[]))
 save(EV/'selection.json',dict(selected=selected,reservedIdentityCount=len(reserved),baseline=adm['current'],budget=dict(materialHypotheses=3,preregisteredSubset=1),excluded=['2d-items reserved','Bossbar known failed complete closure','Audio Subtitles unsupported metadata','Clock unsupported metadata','CPS and Day Counter known bridges','all prior admitted/pending identities','editor/layout helper source owners']))
 assert run('01-java-version',[JAVA,'-Xmx256m','-version'],'tool version').returncode==0
 assert run('02-javac-version',[JAVAC,'-J-Xmx256m','-version'],'compiler version').returncode==0
 assert run('03-helper-compile',[JAVAC,'-J-Xmx512m','--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-cp',';'.join(map(str,ASM)),'-d',BUILD/'tools',*TOOLS],'helper compiler',[*TOOLS,*ASM]).returncode==0
 assert run('04-original-witness',[JAVAP,'-J-Xmx256m','-p','-c','-s','-v','-classpath',ROOT/'lunar-original.jar',*[c['entry'][:-6].replace('/','.') for r in selected for c in r['closure']]],'static selected complete closure witness',[ROOT/'lunar-original.jar']).returncode==0
 text=(EV/'commands/04-original-witness.stdout.txt').read_bytes().decode('latin-1')
 save(EV/'preflight.json',dict(typeAnnotationHeadings=re.findall(r'^\s*Runtime(?:Invisible|Visible)TypeAnnotations:',text,re.M),originalClasses=sum(len(r['closure']) for r in selected)))
 assert not re.search(r'^\s*Runtime(?:Invisible|Visible)TypeAnnotations:',text,re.M),'unsupported original metadata; stop before compile'
def setup():
 raw={r['module']:Path(r['snapshot']['path']).read_text(encoding='utf-8-sig') for r in rows()}
 with checked(ROOT/'lunar-original.jar') as z:
  owners={n[:-6] for n in z.namelist() if n.endswith('.class')};canonical={o.replace('/','.').replace('$','.'):o for o in sorted(owners,key=lambda o:('$' in o,o))};refs=set()
  for source in raw.values():
   for token in re.findall(r'com\.(?:[\w$]+\.)*[\w$]+',source):
    while '.' in token:
     if token in canonical:refs.add(canonical[token]);break
     token=token.rsplit('.',1)[0]
  prefixes=sorted({o for r in refs for o in owners if r.startswith(o+'/')});assert not set(prefixes)&{r['owner'] for r in rows()}
  aliases=[dict(original=o,temporary='recovery/hudmodules/v10/c'+str(i)+'/'+o.rsplit('/',1)[-1],originalClassSha256=sha(z.read(o+'.class'))) for i,o in enumerate(prefixes)]
  config=dict(schemaVersion=1,originalJarSha256=rec(ROOT/'lunar-original.jar')['sha256'],aliases=aliases,visibility=[])
  save(OWN/'namespace.json',config);save(EV/'namespace-basis.json',[dict(alias=a,descendantWitnesses=sorted(r for r in refs if r.startswith(a['original']+'/'))) for a in aliases]);mapping={a['original']:a['temporary'] for a in aliases}
  def replace(m):
   whole=token=m[0]
   while '.' in token:
    if token in canonical:
     o=canonical[token];return mapping[o].replace('/','.').replace('$','.')+whole[len(token):] if o in mapping else whole
    token=token.rsplit('.',1)[0]
   return whole
  patches=[]
  for row in rows():
   old=raw[row['module']];out='\n'.join(line if line.lstrip().startswith('package ') else re.sub(r'com\.(?:[\w$]+\.)*[\w$]+',replace,line) for line in old.split('\n'))
   out=re.sub(r'\((?:Parent|B) ([\w$]+)\)',r'(\1)',out)
   if row['module']=='fog':out=re.sub(r'case HRIIORRRCCIIHRRIOHOHHIHROCIOHI\.ICOIIRIRRICCHHCCHRIHCHIROCOOHO\.', 'case ',out)
   dest=OWN/'sources-01'/(row['owner']+'.java');dest.parent.mkdir(parents=True,exist_ok=True);dest.write_text(out,encoding='utf-8')
   patches.append(dict(module=row['module'],upstream=row['source'],compilerInput=rec(dest),diff=''.join(difflib.unified_diff(old.splitlines(True),out.splitlines(True),fromfile='upstream',tofile='sources-01')),basis='Reversible masking-dependency aliases; omit CFR Parent placeholders for genuine generic inference; Java17 enum switch labels use unqualified genuine constants. Complete original disassembly preserved.',witness=rec(EV/'commands/04-original-witness.stdout.txt')))
 save(EV/'source-repairs-01.json',patches)
 assert run('05-namespace-view',[JAVA,'-Xmx512m','-cp',CP,'CompilationNamespaceView','build-view','--config',OWN/'namespace.json','--input',ROOT/'lunar-original.jar','--output',BUILD/'namespace','--tool-source',TOOLS[0]],'genuine original compiler namespace view',[OWN/'namespace.json',ROOT/'lunar-original.jar',TOOLS[0],*ASM]).returncode==0
 target={c['entry'] for r in rows() for c in r['closure']};dest=OWN/'dependencies/original-view.jar';dest.parent.mkdir(parents=True,exist_ok=True);inv=[]
 with checked(BUILD/'namespace/view.jar') as a,zipfile.ZipFile(dest,'x',compression=zipfile.ZIP_DEFLATED) as b:
  for n in a.namelist():
   if n in target:continue
   data=a.read(n);b.writestr(n,data);inv.append(dict(entry=n,sha256=sha(data),length=len(data)))
 with checked(dest) as z:
  assert not target.intersection(z.namelist());assert all(sha(z.read(r['entry']))==r['sha256'] for r in inv)
 save(EV/'dependency-original.json',dict(output=rec(dest),input=rec(BUILD/'namespace/view.jar'),entries=inv,excludedSelectedImplementations=sorted(target),readbackVerified=True))
 # Existing genuine supplier view: authenticate every included byte against its recorded local donor.
 prior=ROOT/'decompiled/roundtrip-candidates/hud-modules-v9';audit=load(prior/'evidence/external-declarations.json');view=prior/'dependencies/external-declarations.jar';pin(view)
 assert rec(view)['sha256']==audit['output']['sha256'];external={};suppliers=[]
 with checked(view) as v:
  for supplier in audit['suppliers']:
   donor=Path(supplier['donor']['path']);pin(donor,'genuine existing local donor');assert rec(donor)['sha256']==supplier['donor']['sha256'];rs=[]
   with zipfile.ZipFile(donor) as d:
    names=d.namelist();assert len(names)==len(set(names))
    for entry in supplier['entries']:
     n=entry['entry'];data=v.read(n);assert sha(data)==entry['sha256'] and data==d.read(n)
     assert sum(x.casefold()==n.casefold() for x in names)==1 and not any(x.startswith('META-INF/versions/') and x.endswith('/'+n) for x in names)
     assert n not in external;external[n]=data;rs.append(dict(entry=n,sha256=sha(data),length=len(data)))
   suppliers.append(dict(donor=rec(donor),entries=rs))
  assert set(external)==set(v.namelist())
 dest=OWN/'dependencies/external-view.jar'
 with zipfile.ZipFile(dest,'x',compression=zipfile.ZIP_DEFLATED) as z:
  for n,b in sorted(external.items()):z.writestr(n,b)
 save(EV/'dependency-external.json',dict(output=rec(dest),suppliers=suppliers,allByteIdenticalDonor=True))
 with checked(OWN/'dependencies/original-view.jar') as a,checked(dest) as b:
  assert not set(a.namelist())&set(b.namelist());assert not target&set(b.namelist())
 save(EV/'classpath.json',dict(ordered=[rec(OWN/'dependencies'/n) for n in ['original-view.jar','external-view.jar']],selectedImplementations=[],duplicateOwners=0,boundary='Static genuine binary declarations, not runtime closure.'))
def strict(label,path):
 report=EV/(label+'.strict-full.json');inv=emitted(path)
 p=run(label+'-strict',[JAVA,'-Xmx512m','-cp',BUILD/'tools','RecoveredClassVerifier','--original',ROOT/'lunar-original.jar','--recompiled',path,'--output',report],'unchanged resolved-class-structure-v1',[ROOT/'lunar-original.jar',TOOLS[1],*[r['path'] for r in inv]])
 assert p.returncode in [0,1];data=json.loads(report.read_text());assert {r['entry'] for r in data['results']}=={r['entry'] for r in inv}
 print(label,{k:data.get(k) for k in ['selected','matched','mismatched','unresolved','original_missing']},flush=True)
 if not data['unresolved'] and not data.get('original_missing',0):
  assert run(label+'-facts',[JAVA,'-Xmx512m','-cp',CP,'PipelineFacts',ROOT/'lunar-original.jar',path,EV/(label+'.facts.json'),label],'full original/candidate facts',[ROOT/'lunar-original.jar',TOOLS[4],*[r['path'] for r in inv]]).returncode==0
 return data
def prepare02():
 config=load(OWN/'namespace.json');prior=load(ROOT/'decompiled/roundtrip-candidates/hud-modules-v9/dependency-namespace-02.json');native=prior['visibility'][0];config['visibility']=[native]
 mask='com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC'
 with checked(ROOT/'lunar-original.jar') as z:config['aliases'].append(dict(original=mask,temporary='recovery/hudmodules/v10/featureid/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC',originalClassSha256=sha(z.read(mask+'.class'))))
 save(OWN/'namespace-02.json',config)
 assert run('06-declaration-witness',[JAVAP,'-J-Xmx256m','-p','-s','-c','-v','-classpath',ROOT/'lunar-original.jar',native['owner'].replace('/','.'),'com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.HHIICHROIRHHCIRCIIOCOOHICCRIOC'],'genuine dependency bridge and consumer signature witness',[ROOT/'lunar-original.jar']).returncode==0
 patches=[]
 for row in rows():
  src=OWN/'sources-01'/(row['owner']+'.java');old=src.read_text();out=old
  if row['module']=='pack-organizer':out=out.replace('CRRRHIIOROHIIOHRHHHRHOHIHCROHC(this.RIOOHOCOOHOOICRRIIHHCIIHRRCOCO)','CRRRHIIOROHIIOHRHHHRHOHIHCROHC(new com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.HHIICHROIRHHCIRCIIOCOOHICCRIOC[]{this.RIOOHOCOOHOOICRRIIHHCIIHRRCOCO})')
  else:out=out.replace('Consumer<Object> consumer =','Consumer consumer =')
  dest=OWN/'sources-02'/(row['owner']+'.java');dest.parent.mkdir(parents=True,exist_ok=True);dest.write_text(out,encoding='utf-8');patches.append(dict(module=row['module'],input=rec(src),output=rec(dest),diff=''.join(difflib.unified_diff(old.splitlines(True),out.splitlines(True),fromfile='sources-01',tofile='sources-02')),basis='Pack original bytecode offsets 1..12 construct a one-element setting array. Shared consumer is erased Consumer with Object lambda parameter (original bootstrap and descriptor); raw local retains that erased operation while allowing genuine Boolean/Float consumers. Namespace aliases only masking feature-id dependency; genuine NativeBase synthetic bridge made visible only in compiler lookup.',witnesses=[rec(EV/'commands/04-original-witness.stdout.txt'),rec(EV/'commands/06-declaration-witness.stdout.txt')]))
 save(EV/'source-repairs-02.json',patches)
 assert run('07-namespace-view-02',[JAVA,'-Xmx512m','-cp',CP,'CompilationNamespaceView','build-view','--config',OWN/'namespace-02.json','--input',ROOT/'lunar-original.jar','--output',BUILD/'namespace-02','--tool-source',TOOLS[0]],'real masking owner and preexisting synthetic bridge visibility',[OWN/'namespace-02.json',ROOT/'lunar-original.jar',TOOLS[0],*ASM]).returncode==0
 target={c['entry'] for r in rows() for c in r['closure']};dest=OWN/'dependencies/original-view-02.jar';inv=[]
 with checked(BUILD/'namespace-02/view.jar') as a,zipfile.ZipFile(dest,'x',compression=zipfile.ZIP_DEFLATED) as b:
  for n in a.namelist():
   if n not in target:
    data=a.read(n);b.writestr(n,data);inv.append(dict(entry=n,sha256=sha(data),length=len(data)))
 with checked(dest) as z:assert not target&set(z.namelist());assert all(sha(z.read(r['entry']))==r['sha256'] for r in inv)
 save(EV/'dependency-original-02.json',dict(output=rec(dest),input=rec(BUILD/'namespace-02/view.jar'),entries=inv,excludedSelectedImplementations=sorted(target),readbackVerified=True))
 audit=load(ROOT/'decompiled/roundtrip-candidates/events-dependency-v5/evidence/sentry-entry-inventory.json');view=ROOT/'decompiled/roundtrip-candidates/events-dependency-v5/dependencies/sentry-exact-package.jar';pin(view);assert rec(view)['sha256']==audit['lookupJarSha256'];donor=Path('C:/Users/PC/Downloads/LunarStandaloneData/runtime/genesis-0.1.0-SNAPSHOT-all.jar');pin(donor);assert rec(donor)['sha256']==audit['donorArchiveSha256']
 with checked(view) as v,zipfile.ZipFile(donor) as d:
  assert set(v.namelist())=={r['lookupEntry'] for r in audit['entries']}
  for r in audit['entries']:assert sha(v.read(r['lookupEntry']))==r['lookupEntrySha256'] and v.read(r['lookupEntry'])==d.read(r['donorEntry'])
 dest=OWN/'dependencies/sentry-exact.jar';shutil.copyfile(view,dest);save(EV/'sentry-authentication.json',dict(output=rec(dest),view=rec(view),donor=rec(donor),entries=audit['entries'],exactReadbackVerified=True,selection='existing genuine io/sentry package declaration supplier; no stub'))
def prepare03():
 selected=rows();blocked=next(r for r in selected if r['module']=='color-saturation');active=next(r for r in selected if r['module']=='pack-organizer')
 renderer='com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC'
 assert run('08-genuine-shader-throws-witness',[JAVAP,'-J-Xmx256m','-p','-s','-v','-classpath',ROOT/'lunar-original.jar',renderer],'genuine original shader bridge checked-exception blocker',[ROOT/'lunar-original.jar']).returncode==0
 w=(EV/'commands/08-genuine-shader-throws-witness.stdout.txt').read_bytes().decode('latin-1');assert 'bridge$loadPostEffectShader' in w
 wsave=dict(blockedModule=blocked,failedCompilerReceipt=rec(EV/'commands/trial-02-compile.json'),compilerDiagnostic=rec(EV/'commands/trial-02-compile.stderr.txt'),declarationWitness=rec(EV/'commands/08-genuine-shader-throws-witness.stdout.txt'),originalHandlerWitness=rec(EV/'commands/04-original-witness.stdout.txt'),reason='Genuine bridge$loadPostEffectShader declaration has no checked IOException throws; original candidate source has a real IOException handler. Java17 rejects this exact handler against that declaration. Do not invent throws, helper declarations, stubs, exception branches or alter candidate handler type.',targetCompilerHypothesesSpent=2,acceptedClasses=0)
 save(EV/'color-saturation-blocker.json',wsave)
 prior=json.loads((EV/'selection-active.json').read_text());save(EV/'selection-before-final.json',prior);prior['selected']=[active];prior['supersedes']='selection-active.json before final complete standalone Pack Organizer hypothesis';save(EV/'selection-active.json',prior)
 save(EV/'trial-03-preregistration.json',dict(registeredUtc=now(),materialHypothesis=3,selectedModules=['pack-organizer'],selectedClosure=active['closure'],source=rec(OWN/'sources-02'/(active['owner']+'.java')),sourceUnchangedFrom02=True,compilerFlagsUnchanged=True,orderedDependencies=[rec(OWN/'dependencies'/n) for n in ['original-view-02.jar','external-view.jar','sentry-exact.jar']],scopeReason='Separate complete compile-ready owner after unsupported genuine checked-exception boundary blocks Color Saturation. Failed trial02 incidental Pack Organizer emissions are not used for admission. No optional subset slot used.',required='Successful independent full owner javac plus complete strict comparison; no partial-owner promotion.'))
def trial(label,sourceDir='sources-01',modules=None):
 assert label in ['01','02','03','04-subset'];out=BUILD/('trial-'+label);assert not out.exists();(out/'raw').mkdir(parents=True);(out/'empty-sourcepath').mkdir()
 if label=='04-subset':assert (EV/'subset-preregistration.json').exists()
 if label!='01' and sourceDir=='sources-01':sourceDir='sources-02'
 config=OWN/('namespace.json' if label=='01' else 'namespace-02.json')
 selected=[r for r in rows() if modules is None or r['module'] in modules];sources=[OWN/sourceDir/(r['owner']+'.java') for r in selected];deps=[OWN/'dependencies'/n for n in (['original-view.jar','external-view.jar'] if label=='01' else ['original-view-02.jar','external-view.jar','sentry-exact.jar'])]
 for s in sources:
  d=EV/('trial-'+label)/'compiler-inputs'/s.relative_to(OWN/sourceDir);d.parent.mkdir(parents=True,exist_ok=True);d.write_bytes(s.read_bytes())
 save(EV/('trial-'+label)/'hypothesis.json',dict(modules=[r['module'] for r in selected],sources=[rec(s) for s in sources],orderedClasspath=[rec(d) for d in deps],flags=['--release 17','-proc:none','-implicit:none','-g:none','-XDdeduplicateLambdas=false'],completeClosures=True))
 p=run('trial-'+label+'-compile',[JAVAC,'-J-Xmx512m','--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-XDdeduplicateLambdas=false','-sourcepath',out/'empty-sourcepath','-cp',';'.join(map(str,deps)),'-d',out/'raw',*sources],'optional preregistered subset compiler' if label=='04-subset' else 'material target compiler hypothesis',[*sources,*deps])
 inv=emitted(out/'raw');save(EV/('trial-'+label)/'emitted.json',dict(exitCode=p.returncode,classes=inv,selectedModules=[r['module'] for r in selected]));assert p.returncode in [0,1]
 if p.returncode or not inv:return
 assert {r['entry'] for r in inv}=={c['entry'] for r in selected for c in r['closure']},'complete emitted owner closure'
 strict('trial-'+label+'-raw',out/'raw')
 assert run('trial-'+label+'-inverse',[JAVA,'-Xmx512m','-cp',CP,'CompilationNamespaceView','restore','--config',config,'--input',out/'raw','--output',out/'inverse','--tool-source',TOOLS[0]],'typed namespace inverse',[config,*[r['path'] for r in inv],TOOLS[0],*ASM]).returncode==0
 strict('trial-'+label+'-inverse',out/'inverse/classes')
def adapt(label):
 facts=json.loads((EV/('trial-'+label+'-inverse.facts.json')).read_text());inp=BUILD/('trial-'+label)/'inverse/classes';spec=['synthetic-method-names-v1'];maps=[];amb=[]
 for row in facts['results']:
  owner=row['entry'][:-6];spec.append('\t'.join(['class',owner,sha((inp/row['entry']).read_bytes())]));old={};new={}
  for d in row['allDifferences']:
   if d['fact'].startswith('method/') and d['fact'].endswith('/declaration'):
    name,desc=json.loads(d['fact'][7:-12])
    for key,dest in [('baseline',old),('candidate',new)]:
     flags=int(d[key]) if d.get(key) is not None else None
     if flags is not None and flags&0x1000:dest.setdefault(desc,[]).append((name,flags))
  for desc,originals in sorted(old.items()):
   candidates=new.get(desc,[])
   if len(originals)!=1 or len(candidates)!=1:amb.append(dict(owner=owner,descriptor=desc,originals=originals,candidates=candidates));continue
   on,flags=originals[0];cn,cf=candidates[0];assert cf==flags and cn.startswith('lambda$')
   spec.append('\t'.join(['method',owner,cn,on,desc,f'{flags:04x}']));maps.append(dict(owner=owner,original=on,candidate=cn,descriptor=desc,access=flags,basis='Unique exact synthetic declaration descriptor/access pair; complete parser facts and original disassembly.'))
 sp=OWN/('method-names-'+label+'.tsv');sp.write_text('\n'.join(spec)+'\n',encoding='utf-8');save(EV/('trial-'+label+'-name-basis.json'),dict(mappings=maps,unmappedAmbiguities=amb))
 named=BUILD/('trial-'+label)/'named'
 assert run('trial-'+label+'-names',[JAVA,'-Xmx512m','-cp',CP,'RestoreSyntheticMethodNames',inp,sp,named,EV/('trial-'+label+'-names.audit.json')],'candidate-only exact synthetic names',[sp,TOOLS[2],*ASM,*[r['path'] for r in emitted(inp)]]).returncode==0
 strict('trial-'+label+'-named',named)
 sp=OWN/('prune-input-'+label+'.tsv');sp.write_text('# prune-dead-frame-locals-input-v1\n'+''.join(r['sha256']+'\t'+r['entry']+'\n' for r in emitted(named)),encoding='utf-8');pruned=BUILD/('trial-'+label)/'pruned';audit=EV/('trial-'+label+'-prune.audit.json')
 p=run('trial-'+label+'-prune',[JAVA,'-Xmx512m','-cp',CP,'PruneDeadFrameLocals','--input',named,'--expect-input',sp,'--source',TOOLS[3],'--encoding','compact','--output',pruned,'--report',audit],'candidate-only dead-local frame adapter',[sp,TOOLS[3],*ASM,*[r['path'] for r in emitted(named)]])
 save(EV/('trial-'+label+'-prune-emitted.json'),dict(exitCode=p.returncode,classes=emitted(pruned)));assert p.returncode in [0,2]
 if emitted(pruned):strict('trial-'+label+'-pruned',pruned)
 if p.returncode==0:
  f=EV/('trial-'+label+'-preservation.facts.json')
  assert run('trial-'+label+'-preservation',[JAVA,'-Xmx512m','-cp',CP,'PipelineFacts',named,pruned,f,'frame-only-preservation'],'independent candidate preservation',[TOOLS[4],*[r['path'] for r in emitted(named)],*[r['path'] for r in emitted(pruned)]]).returncode==0
  assert all(d['fact'].endswith('/StackMapTable') for r in json.loads(f.read_text())['results'] for d in r['allDifferences'])
if __name__=='__main__':
 assert not (OWN/'inventory.json').exists(),'sealed'
 command=sys.argv[1]
 if command=='bootstrap':bootstrap()
 elif command=='revise':revise()
 elif command=='setup':setup()
 elif command=='prepare02':prepare02()
 elif command=='prepare03':prepare03()
 elif command.startswith('trial'):trial(command[5:])
 elif command.startswith('adapt'):adapt(command[5:])
