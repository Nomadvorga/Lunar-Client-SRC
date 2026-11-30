"""Owned offline cycle-ten lifecycle/settings proof. Never loads target code."""
from pathlib import Path
import sys, os, json, hashlib, datetime, subprocess, zipfile, re, shutil, difflib
ROOT=Path(__file__).resolve().parents[3]
OWN=Path(__file__).resolve().parent
BUILD=ROOT/'fabric-mod/build/lifecycle-settings-v10-proof'
RAW=ROOT/'decompiled/render-complete/raw'
Q='com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH'
J17=Path('C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot')
J21=Path('C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot')
def now(): return datetime.datetime.now(datetime.timezone.utc).isoformat()
def sha(b): return hashlib.sha256(b).hexdigest()
def rel(p):
 p=Path(p).resolve()
 return p.relative_to(ROOT).as_posix() if p.is_relative_to(ROOT) else p.as_posix()
def save(p,v):
 p=Path(p); p.parent.mkdir(parents=True,exist_ok=True); p.write_text(json.dumps(v,indent=2)+'\n',encoding='utf8')
def pin(p,role='input',timing='before-use-in-this-driver; earlier read-tool observations may precede pin'):
 p=Path(p); p=p if p.is_absolute() else ROOT/p
 b=p.read_bytes(); r=dict(path=rel(p),resolved_path=str(p.resolve()),sha256=sha(b),bytes=len(b),at=now(),role=role,timing=timing)
 with (OWN/'observations.jsonl').open('a',encoding='utf8') as f: f.write(json.dumps(r)+'\n')
 return b
def load(p): return json.loads(pin(p).decode('utf-8-sig'))
def native(label,args):
 d=OWN/'evidence/commands'/label; assert not d.exists(); d.mkdir(parents=True)
 args=list(map(str,args)); pin(args[0],'native-executable')
 r=dict(argv=args,cwd=str(ROOT),started=now(),numeric_exit=None,shell=False)
 save(d/'receipt.json',r)
 c=subprocess.run(args,cwd=ROOT,capture_output=True,timeout=240)
 (d/'stdout.log').write_bytes(c.stdout); (d/'stderr.log').write_bytes(c.stderr)
 r.update(ended=now(),numeric_exit=c.returncode,stdout_sha256=sha(c.stdout),stderr_sha256=sha(c.stderr))
 save(d/'receipt.json',r); print(label,c.returncode,flush=True); return c.returncode
def archive(label,payload):
 p=OWN/'archives'/(label+'.zip'); p.parent.mkdir(exist_ok=True); assert not p.exists()
 with zipfile.ZipFile(p,'x',zipfile.ZIP_DEFLATED,compresslevel=9) as z:
  for n,b in sorted(payload.items()): z.writestr(n,b)
 with zipfile.ZipFile(p) as z:
  assert z.testzip() is None and {n:z.read(n) for n in z.namelist()}==payload
 r=dict(path=rel(p),sha256=sha(p.read_bytes()),bytes=p.stat().st_size,full_readback=True,members=[dict(entry=n,sha256=sha(b),bytes=len(b)) for n,b in sorted(payload.items())])
 save(OWN/'evidence/archive-receipts'/(label+'.json'),r); return r
def folder_archive(label,folder): return archive(label,{p.relative_to(folder).as_posix():p.read_bytes() for p in folder.rglob('*') if p.is_file()})
OWNERS=[Q+'/'+x for x in ['CRRRHIIOROHIIOHRHHHRHOHIHCROHC','ORRHOCCIOCCOHRHRRCRHRCROROCIOI','IHRRIHORRHOCOIOROOCIHROHHCOIRH']]
def headers():
 p=OWN/'class_headers.py'
 if not p.exists(): p.write_bytes(pin(ROOT/'decompiled/roundtrip-candidates/lifecycle-settings-v9/class_headers.py','inert original header reader'))
 from class_headers import header
 return header
def prepare():
 assert not (OWN/'selection.json').exists()
 BUILD.mkdir(parents=True,exist_ok=False); (BUILD/'empty-sourcepath').mkdir()
 env=load(ROOT/'decompiled/roundtrip-candidates/lifecycle-settings-v9/native-environment.json')
 for r in env['components']: pin(Path(r['path']),'native context','before all new native measurements; Python driver already started')
 inputs=load(ROOT/'decompiled/roundtrip-candidates/lifecycle-settings-v7/evidence/inputs.json')
 for r in inputs['asm']: pin(ROOT/r['path'],'helper-only ASM')
 tools=[ROOT/'fabric-mod/tools/deobfuscation'/(n+'.java') for n in ['RecoveredClassVerifier','RestoreSyntheticMethodNames','PruneDeadFrameLocals']]
 assert sha(pin(tools[0],'frozen oracle'))=='cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'
 for p in tools:
  b=pin(p,'unchanged helper source'); dst=OWN/'helper-sources'/p.name; dst.parent.mkdir(exist_ok=True); dst.write_bytes(b)
 native('javac-version',[J17/'bin/javac.exe','-version']); native('java-version',[J21/'bin/java.exe','-version'])
 assert native('compile-helpers',[J17/'bin/javac.exe','-J-Xmx512m','--release','17','-proc:none','-implicit:none','-g:none','-classpath',os.pathsep.join(str(ROOT/r['path']) for r in inputs['asm']),'-sourcepath',BUILD/'empty-sourcepath','-d',BUILD/'tools']+[OWN/'helper-sources'/p.name for p in tools])==0
 folder_archive('helpers',BUILD/'tools')
 excluded=set(load(OWN/'reservations.json')['entries']); rows=[]; originals={}; h=headers(); seed=set()
 with zipfile.ZipFile(ROOT/'lunar-original.jar') as z:
  names=set(z.namelist())
  for i,owner in enumerate(OWNERS):
   closure=sorted(n for n in names if n==owner+'.class' or n.startswith(owner+'$') and n.endswith('.class'))
   assert closure==[owner+'.class'] and not set(closure)&excluded
   b=pin(RAW/(owner+'.java'),'selected raw source','after initial raw read; before compilation')
   raw=OWN/'sources/raw'/(owner+'.java'); raw.parent.mkdir(parents=True,exist_ok=True); raw.write_bytes(b)
   originals.update({n:z.read(n) for n in closure})
   for n in closure:
    facts=h(z.read(n)); seed.update(facts['direct_refs']); seed.update(facts['abi_refs'])
   assert native('original-'+str(i)+'-javap',[J17/'bin/javap.exe','-J-Xmx256m','-v','-p','-c','-s','-classpath',ROOT/'lunar-original.jar',owner.replace('/','.')])==0
   rows.append(dict(owner=owner,raw_source=rel(raw),raw_sha256=sha(b),original_closure=[dict(entry=n,sha256=sha(z.read(n)),bytes=len(z.read(n))) for n in closure]))
  # Fresh demand view: previous witnessed genuine declaration slice plus selected
  # constant-pool references and complete superclass/interface declaration ancestry.
  prior=load(ROOT/'decompiled/roundtrip-candidates/lifecycle-settings-v9/compiler-supplier-audit.json')
  seed.update(r['entry'][:-6] for r in prior['suppliers'] if r['container']=='lunar-original.jar')
  ancestry=set(); pending=list(OWNERS)
  while pending:
   n=pending.pop()
   if n in ancestry or n+'.class' not in names: continue
   ancestry.add(n); f=h(z.read(n+'.class')); seed.update(f['abi_refs']); seed.add(n)
   pending.extend([f['parent']]+f['interfaces'])
  selected={n for r in rows for n in [c['entry'] for c in r['original_closure']]}
  donor={n+'.class':z.read(n+'.class') for n in seed if n+'.class' in names and n+'.class' not in selected}
  missing=sorted(n for n in seed if not n.startswith(('java/','javax/')) and n+'.class' not in names)
  dep=archive('hypothesis-01-genuine-dependencies',donor)
 archive('selected-originals',originals)
 lombok=ROOT/next(r['path'] for r in inputs['dependencies'] if 'lombok' in r['path']); pin(lombok,'genuine local annotation container')
 with zipfile.ZipFile(lombok) as z: annotation=archive('genuine-lombok-generated',{'lombok/Generated.class':z.read('lombok/Generated.class')})
 save(OWN/'dependency-plan.json',dict(ancestry=sorted(ancestry),selected_excluded=sorted(selected),missing_not_yet_proven_required=missing,ordered_classpath=[dep['path'],annotation['path']],donors=dep['members'],external_annotation=annotation['members']))
 save(OWN/'selection.json',dict(at=now(),baseline=598,units=rows,maximum_hypotheses=3,maximum_preregistered_subset=1,reserved_overlap=[],material_new_units=True))
 print('selected',len(rows),'donors',len(donor),'missing',len(missing),flush=True)
def verify(label,folder):
 report=OWN/'evidence/reports'/(label+'-strict-full.json'); assert not report.exists()
 pin(ROOT/'lunar-original.jar','oracle original'); pin(OWN/'helper-sources/RecoveredClassVerifier.java','oracle source')
 for p in folder.rglob('*.class'): pin(p,'strict candidate')
 code=native(label+'-strict',[J21/'bin/java.exe','-Xmx512m','-cp',BUILD/'tools','RecoveredClassVerifier','--original',ROOT/'lunar-original.jar','--recompiled',folder,'--output',report])
 r=json.loads(report.read_text(encoding='utf8')); print({k:r[k] for k in ('selected','matched','mismatched','unresolved')},flush=True)
 return r
def compile_trial(label,source_label,classpath,reason,owners=OWNERS):
 sel=load(OWN/'selection.json'); sources=[]; bridges=[]
 for u in sel['units']:
  if u['owner'] not in owners: continue
  p=OWN/'sources'/source_label/(u['owner']+'.java'); b=pin(p,'prepared recovered source')
  dst=OWN/'compiler-inputs'/label/(u['owner']+'.java'); dst.parent.mkdir(parents=True,exist_ok=True); dst.write_bytes(b)
  sources.append(dst); bridges.append(dict(owner=u['owner'],source=rel(p),source_sha256=sha(b),compiler_input=rel(dst),compiler_input_sha256=sha(b),bridge='NOOP; exact bytes'))
 for cp in classpath:
  pin(cp,'ordered compiler classpath')
  with zipfile.ZipFile(cp) as z: assert not set(z.namelist())&{n+'.class' for n in OWNERS}
 out=BUILD/label/'raw'; out.mkdir(parents=True)
 args=[J17/'bin/javac.exe','-J-Xmx512m','--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-verbose','-sourcepath',BUILD/'empty-sourcepath','-classpath',os.pathsep.join(map(str,classpath)),'-d',out]+sources
 save(OWN/(label+'-preregistration.json'),dict(at=now(),hypothesis=reason,source_units=bridges,ordered_classpath=[rel(p) for p in classpath],argv=list(map(str,args)),expected_entries=sorted(n+'.class' for n in owners),whole_original_closures=True))
 code=native(label+'-target-compiler',args); ar=folder_archive(label+'-raw',out)
 save(OWN/'evidence/emissions'/(label+'.json'),dict(compiler_exit=code,archive=ar,expected=sorted(n+'.class' for n in owners),actual=[r['entry'] for r in ar['members']],complete=[r['entry'] for r in ar['members']]==sorted(n+'.class' for n in owners)))
 if ar['members']: verify(label+'-raw',out)
 else: save(OWN/'evidence/reports'/(label+'-no-oracle.json'),dict(reason='No emitted classes',compiler_exit=code,oracle_invoked=False))
def trial01():
 # Witness the inherited member type and renderer descriptor before source repair.
 for label,n in [('base',Q+'/HHIICHROIRHHCIRCIIOCOOHICCRIOC'),('dropdown-renderer','com/moonsworth/lunar/client/COCIOCRRHIIRIROIHICIROOIIHCHIR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/IRIRRICCOHORHCCCIIOHOOCOIIROHI')]:
  assert native('witness-'+label+'-javap',[J17/'bin/javap.exe','-J-Xmx256m','-v','-p','-c','-s','-classpath',ROOT/'lunar-original.jar',n.replace('/','.')])==0
 patches=[]
 for owner in OWNERS:
  raw=OWN/'sources/raw'/(owner+'.java'); b=raw.read_bytes(); text=b.decode('utf8'); s=text
  if owner==OWNERS[2]:
   old='(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC)'
   new='(com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC)'
   assert s.count(old)==1; s=s.replace(old,new)
  p=OWN/'sources/hypothesis-01'/(owner+'.java'); p.parent.mkdir(parents=True,exist_ok=True); p.write_bytes(s.encode('utf8'))
  patches.append(dict(owner=owner,raw_sha256=sha(b),source_sha256=sha(s.encode('utf8')),diff=''.join(difflib.unified_diff(text.splitlines(True),s.splitlines(True))),reason='Fully qualify renderer context shadowed by inherited member type; original descriptor, original renderer constructor and base InnerClasses prove identity. No executable statement changes.' if s!=text else 'Raw CFR retained byte-identically'))
 save(OWN/'source-repairs.json',dict(units=patches))
 plan=load(OWN/'dependency-plan.json')
 compile_trial('hypothesis-01','hypothesis-01',[ROOT/p for p in plan['ordered_classpath']],'Three materially new complete setting owners: chroma-aware cached color, text-color style specialization, generic dropdown. Original-descriptor-backed renderer parameter repair; fresh bounded genuine demand slice excluding every selected implementation. JDK17 unchanged; no known-failure replay.')
def subset():
 assert load(OWN/'evidence/commands/hypothesis-01-target-compiler/receipt.json')['numeric_exit']==1
 # Register owner boundary independently before constructing or compiling inputs.
 save(OWN/'subset-boundary-preregistration.json',dict(at=now(),owners=OWNERS[:2],source_version='hypothesis-01; unchanged raw bytes for both owners',reason='Exclude generic dropdown whose genuine renamed synthetic parent bridges do not satisfy javac generic-interface checks. Retain full independent cached-color and style owner closures. No admitted partial output from failed compiler.',no_later_subset_retry=True,missing_dependency_witness='hypothesis-01 compiler diagnostics: StyleBuilderApplicable, TextFormat'))
 plan=load(OWN/'dependency-plan.json')
 with zipfile.ZipFile(ROOT/plan['ordered_classpath'][0]) as z: donor={n:z.read(n) for n in z.namelist()}
 h=headers(); added=set(); seen=set(); queue=['net/kyori/adventure/text/format/Style','net/kyori/adventure/text/format/NamedTextColor','net/kyori/adventure/text/format/StyleBuilderApplicable','net/kyori/adventure/text/format/TextFormat']
 with zipfile.ZipFile(ROOT/'lunar-original.jar') as z:
  names=set(z.namelist())
  while queue:
   n=queue.pop()
   if n in seen or n+'.class' not in names: continue
   seen.add(n); b=z.read(n+'.class'); donor[n+'.class']=b; added.add(n+'.class')
   facts=h(b)
   queue.extend(x for x in facts['abi_refs'] if x.startswith('net/kyori/'))
 assert not set(donor)&{n+'.class' for n in OWNERS}
 ar=archive('subset-genuine-dependencies',donor)
 save(OWN/'subset-dependency-frontier.json',dict(reason='Recursive genuine Kyori ABI header declarations required by witnessed Style overload selection and subtype conversion',visited=sorted(seen),selected_excluded=[n+'.class' for n in OWNERS],missing=[],source_container='lunar-original.jar',members=ar['members']))
 compile_trial('full-subset','hypothesis-01',[ROOT/ar['path'],ROOT/plan['ordered_classpath'][1]],'Independently preregistered complete cached-color/style subset, unchanged sources/options/JDK, genuinely expanded Kyori ABI declarations; excluded generic dropdown blocker preserved.',owners=OWNERS[:2])
def adapt():
 em=load(OWN/'evidence/emissions/full-subset.json'); assert em['compiler_exit']==0 and em['complete']
 inputs=load(ROOT/'decompiled/roundtrip-candidates/lifecycle-settings-v7/evidence/inputs.json')
 cp=os.pathsep.join([str(BUILD/'tools')]+[str(ROOT/r['path']) for r in inputs['asm']])
 raw=BUILD/'full-subset/raw'; h=headers()
 for i,p in enumerate(sorted(raw.rglob('*.class'))):
  assert native('subset-raw-'+str(i)+'-javap',[J17/'bin/javap.exe','-J-Xmx256m','-v','-p','-c','-s',p])==0
 # Static original/candidate method facts pin the identical ()Z private static
 # synthetic lambda. Transformer receives candidate and mapping only.
 original=OWN/'evidence/commands/original-1-javap/stdout.log'
 assert 'HOORRIIIRORRORHRCIRCRCHROICCCC' in original.read_text(encoding='utf8',errors='replace')
 style=raw/(OWNERS[1]+'.class'); f=h(style.read_bytes())
 lam=[m for m in f['members'] if m['name']=='lambda$new$0' and m['descriptor']=='()Z' and m['access']==0x100a]; assert len(lam)==1
 spec=['synthetic-method-names-v1']+['class\t'+p.relative_to(raw).as_posix()[:-6]+'\t'+sha(p.read_bytes()) for p in sorted(raw.rglob('*.class'))]
 spec+=['method\t'+OWNERS[1]+'\tlambda$new$0\tHOORRIIIRORRORHRCIRCRCHROICCCC\t()Z\t100a']
 mapping=OWN/'evidence/style-synthetic-name-map.tsv'; mapping.write_text('\n'.join(spec)+'\n',encoding='utf8')
 save(OWN/'adaptation-preregistration.json',dict(at=now(),whole_scope=OWNERS[:2],name_rule=dict(owner=OWNERS[1],old='lambda$new$0',new='HOORRIIIRORRORHRCIRCRCHROICCCC',descriptor='()Z',access='100a',witness=rel(original)),frame_rule='Existing unchanged candidate-only uniform compact dead-local pruning, all emitted classes retained; no original code or frames supplied',ordinary_owner=OWNERS[0],conservative_adapted_owner=OWNERS[1]))
 assert native('subset-restore-name',[J21/'bin/java.exe','-Xmx256m','-cp',cp,'RestoreSyntheticMethodNames',raw,mapping,BUILD/'full-subset/named',OWN/'evidence/style-name-audit.json'])==0
 folder_archive('full-subset-named',BUILD/'full-subset/named'); verify('full-subset-named',BUILD/'full-subset/named')
 snapshot=OWN/'evidence/frame-input.tsv'
 assert native('subset-frame-snapshot',[J21/'bin/java.exe','-Xmx256m','-cp',cp,'PruneDeadFrameLocals','--snapshot','--input',BUILD/'full-subset/named','--report',snapshot])==0
 assert native('subset-frame-prune',[J21/'bin/java.exe','-Xmx256m','-cp',cp,'PruneDeadFrameLocals','--input',BUILD/'full-subset/named','--expect-input',snapshot,'--source',OWN/'helper-sources/PruneDeadFrameLocals.java','--encoding','compact','--output',BUILD/'full-subset/final','--report',OWN/'evidence/frame-audit.json'])==0
 folder_archive('full-subset-final',BUILD/'full-subset/final'); verify('full-subset-final',BUILD/'full-subset/final')
def finish_adapter():
 # Previous snapshot was rejected before reading class inputs because the helper
 # confines all outputs to fabric-mod/build. Preserve receipt; correct destination.
 assert load(OWN/'evidence/commands/subset-frame-snapshot/receipt.json')['numeric_exit']==2
 inputs=load(ROOT/'decompiled/roundtrip-candidates/lifecycle-settings-v7/evidence/inputs.json')
 cp=os.pathsep.join([str(BUILD/'tools')]+[str(ROOT/r['path']) for r in inputs['asm']])
 snap=BUILD/'full-subset/frame-input.tsv'; report=BUILD/'full-subset/frame-audit.json'
 save(OWN/'evidence/adapter-destination-correction.json',dict(at=now(),failed_command='subset-frame-snapshot',exit=2,error='destination must be below fabric-mod/build',correction='Use owned BUILD output then preserve exact bytes durably; no completed snapshot measurement replayed',compiler_repeated=False))
 assert native('subset-frame-snapshot-owned-build',[J21/'bin/java.exe','-Xmx256m','-cp',cp,'PruneDeadFrameLocals','--snapshot','--input',BUILD/'full-subset/named','--report',snap])==0
 (OWN/'evidence/frame-input.tsv').write_bytes(snap.read_bytes())
 assert native('subset-frame-prune',[J21/'bin/java.exe','-Xmx256m','-cp',cp,'PruneDeadFrameLocals','--input',BUILD/'full-subset/named','--expect-input',snap,'--source',OWN/'helper-sources/PruneDeadFrameLocals.java','--encoding','compact','--output',BUILD/'full-subset/final','--report',report])==0
 (OWN/'evidence/frame-audit.json').write_bytes(report.read_bytes())
 folder_archive('full-subset-final',BUILD/'full-subset/final'); verify('full-subset-final',BUILD/'full-subset/final')
def seal():
 assert not (OWN/'inventory.json').exists()
 def obj(p): return json.loads(Path(p).read_text(encoding='utf-8-sig'))
 def record(p):
  p=Path(p); b=p.read_bytes(); return dict(path=rel(p),sha256=sha(b),bytes=len(b))
 final=obj(OWN/'evidence/reports/full-subset-final-strict-full.json')
 assert final['selected_scope_matches'] and final['selected']==final['matched']==2 and not final['errors']
 assert final['unresolved']==final['mismatched']==final['original_missing']==0
 em=obj(OWN/'evidence/emissions/full-subset.json'); assert em['compiler_exit']==0 and em['complete']
 sel=obj(OWN/'selection.json'); registration=obj(OWN/'full-subset-preregistration.json')
 # Broaden reservation normalization for owner strings stored directly in arrays.
 # Previous selection already excluded accepted entry records; this independent
 # terminal gate also covers every direct reserved_owners/selected_owners string.
 res=obj(OWN/'reservations.json'); excluded=set(res['entries'])
 def allnames(x):
  if isinstance(x,dict):
   for v in x.values(): allnames(v)
  elif isinstance(x,list):
   for v in x: allnames(v)
  elif isinstance(x,str) and x.startswith('com/'):
   if x.endswith('.class'): excluded.add(x)
   elif not any(c in x for c in '.;[<>() '): excluded.add(x+'.class')
 for p in res['sources']: allnames(json.loads(pin(ROOT/p,'terminal full reservation gate').decode('utf8')))
 assert not excluded&{n+'.class' for n in OWNERS}
 save(OWN/'reservation-terminal-validation.json',dict(at=now(),source_records=res['sources'],reserved_count=len(excluded),selected_overlap=[],normalization='all direct internal owner strings and class entries, including array values',selected=OWNERS))
 # Verify every durable archive and its full member receipt without measurements.
 archives=[]
 for receipt in sorted((OWN/'evidence/archive-receipts').glob('*.json')):
  r=obj(receipt); p=ROOT/r['path']; assert sha(p.read_bytes())==r['sha256']
  with zipfile.ZipFile(p) as z:
   assert z.testzip() is None and z.namelist()==[m['entry'] for m in r['members']]
   for m in r['members']: assert sha(z.read(m['entry']))==m['sha256']
  archives.append(dict(**record(p),members=len(r['members']),readback=True))
 # Check actual ordered donor bytes against authentic containers, not prior prose.
 supplier=[]; selected={n+'.class' for n in OWNERS}
 lombok=ROOT/'decompiled/roundtrip-candidates/events/dependencies/lombok-1.18.30.jar'
 with zipfile.ZipFile(ROOT/'lunar-original.jar') as original,zipfile.ZipFile(lombok) as external:
  for cp in registration['ordered_classpath']:
   with zipfile.ZipFile(ROOT/cp) as z:
    assert not set(z.namelist())&selected
    for n in z.namelist():
     container=external if n.startswith('lombok/') else original
     b=z.read(n); assert b==container.read(n)
     supplier.append(dict(entry=n,classpath_archive=cp,container=rel(lombok) if container is external else 'lunar-original.jar',sha256=sha(b),exact_genuine_bytes=True))
 assert len(supplier)==len({r['entry'] for r in supplier})
 save(OWN/'compiler-supplier-audit.json',dict(ordered_classpath=registration['ordered_classpath'],selected_implementations_excluded=sorted(selected),selected_overlap=[],duplicate_entries=[],supplier_count=len(supplier),suppliers=supplier,global_minimum_claim=False,runtime_closure_claim=False))
 # Preserve every uniquely-owned build file, including failed and helper outputs.
 buildarc=folder_archive('complete-owned-build',BUILD)
 save(OWN/'build-preservation.json',dict(build_root=rel(BUILD),archive=buildarc,complete=True,files=len(buildarc['members'])))
 commands=[]
 for p in sorted((OWN/'evidence/commands').glob('*/receipt.json')):
  r=obj(p); assert isinstance(r['numeric_exit'],int)
  d=p.parent; assert sha((d/'stdout.log').read_bytes())==r['stdout_sha256']; assert sha((d/'stderr.log').read_bytes())==r['stderr_sha256']
  commands.append(dict(label=d.name,receipt=record(p),numeric_exit=r['numeric_exit'],argv=r['argv']))
 save(OWN/'commands-index.json',dict(native_count=len(commands),commands=commands,no_measurements_replayed=True,blocking_subprocesses_only=True))
 frame=obj(OWN/'evidence/frame-audit.json'); names=obj(OWN/'evidence/style-name-audit.json'); classes=[]; units=[]
 rawreport=obj(OWN/'evidence/reports/full-subset-raw-strict-full.json')
 stagepaths=[('raw','full-subset-raw'),('name','full-subset-named'),('frame','full-subset-final')]
 for i,owner in enumerate(OWNERS[:2]):
  unit=next(u for u in sel['units'] if u['owner']==owner); bridge=next(u for u in registration['source_units'] if u['owner']==owner)
  entry=owner+'.class'; strict=next(r for r in final['results'] if r['entry']==entry); assert strict['status']=='MATCH'
  stages=[]
  for stage,label in stagepaths:
   ar=obj(OWN/'evidence/archive-receipts'/(label+'.json')); m=next(m for m in ar['members'] if m['entry']==entry)
   stages.append(dict(stage=stage,archive=ar['path'],archive_sha256=ar['sha256'],member=entry,sha256=m['sha256']))
  if i==0:
   assert len({s['sha256'] for s in stages})==1
   assert next(r for r in rawreport['results'] if r['entry']==entry)['status']=='MATCH'
  assert sha((ROOT/bridge['source']).read_bytes())==unit['raw_sha256']==bridge['compiler_input_sha256']
  row=dict(entry=entry,owner=owner,pipeline='ordinary' if i==0 else 'adapted',source_unit=bridge['source'],source_sha256=bridge['source_sha256'],compiler_source=bridge['compiler_input'],compiler_source_sha256=bridge['compiler_input_sha256'],original_sha256=unit['original_closure'][0]['sha256'],candidate_sha256=strict['recompiled_sha256'],class_archive=stages[-1]['archive'],member=entry,strict_report=rel(OWN/'evidence/reports/full-subset-final-strict-full.json'),complete_source_unit=True,original_closure=unit['original_closure'],stages=stages,compiler_exit=0,acceptance='Source evidence proposed to coordinator; no admission ledger edited')
  classes.append(row); units.append(dict(**unit,bridge=bridge,stages=stages,pipeline=row['pipeline']))
 save(OWN/'accepted-classes.json',dict(schema='lifecycle-settings-v10-source-evidence-v1',status='PROPOSED_TO_COORDINATOR',baseline=598,new_ordinary=1,new_adapted=1,new_complete_source_units=2,policy=final['policy'],original_jar_sha256=final['original_jar_sha256'],oracle_source_sha256='cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991',classes=classes))
 save(OWN/'source-unit-stage-bindings.json',dict(units=units,complete_emissions=em,source_to_compiler_bridge='NOOP all accepted sources; exact raw CFR identity',namespace_stage='NOOP; no namespace view used',name_audit=record(OWN/'evidence/style-name-audit.json'),frame_audit=record(OWN/'evidence/frame-audit.json')))
 # Current final observations, paired with first actual driver observations. Owned
 # mutable files are recorded as such, rather than falsely claimed protected.
 observations=[json.loads(l) for l in (OWN/'observations.jsonl').read_text(encoding='utf8').splitlines()]
 first={}
 for r in observations: first.setdefault(r['resolved_path'].casefold(),r)
 protected=[]
 for r in first.values():
  p=Path(r['resolved_path']); b=p.read_bytes(); owned=p.is_relative_to(OWN) or p.is_relative_to(BUILD)
  same=sha(b)==r['sha256']; assert same or owned
  protected.append(dict(path=r['path'],resolved_path=str(p),role=r['role'],first_observed_at=r['at'],first_sha256=r['sha256'],final_observed_at=now(),final_sha256=sha(b),unchanged=same,owned_mutable=owned,timing_qualification=r['timing']))
 save(OWN/'protected-hashes.json',dict(schema='actual-first-and-final-observations-v1',files=protected,changed_external_files=[],claims='Pairs establish equality of recorded observations, not historical timing or unobserved reads.',qualifications=['Initial coordination/prior/research/index and several exploratory source/tool read-tool observations preceded their pins.','Python executable first pinned after driver discovery had run. PowerShell/Get-Command host context is not fully pinned.','Reference-only read-tool observations not subsequently used as compiler inputs are not exhaustively protected.','JDK executable, module images, release, ct.sym and VM components pinned before new native compiler/tool measurements.','No historic unavailable audit was reconstructed.']))
 report_summaries=[]
 for p in sorted((OWN/'evidence/reports').glob('*-strict-full.json')):
  r=obj(p); report_summaries.append(dict(**record(p),**{k:r[k] for k in ['selected','matched','mismatched','unresolved','original_missing','errors']}))
 changedframes=sum(r['changed_frames'] for r in frame['classes']); slots=sum(r['pruned_slots'] for r in frame['classes'])
 result=dict(schema='lifecycle-settings-v10-result-v1',scope=OWN.name,baseline=598,status='SEALED_PROPOSAL',new_ordinary=1,new_adapted=1,new_complete_source_units=2,mixed_units=0,partial_units=0,attempted_source_units=3,hypotheses_used=1,hypothesis_limit=3,preregistered_subsets_used=1,subset_limit=1,selected_implementation_overlap=[],strict_policy=final['policy'],final=dict(selected=2,matched=2,mismatched=0,unresolved=0,original_missing=0,errors=[],numeric_exit=0),native_invocations=len(commands),native_exit_counts={str(c):sum(r['numeric_exit']==c for r in commands) for c in sorted({r['numeric_exit'] for r in commands})},target_compiler_calls=2,helper_compiler_calls=1,strict_calls=4,changed_frames=changedframes,pruned_dead_local_slots=slots,original_jar_sha256=final['original_jar_sha256'],oracle_source_sha256='cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991',reports=report_summaries,rejected=[dict(owner=OWNERS[2],reason='Original binary parent implements generic interface with obfuscated synthetic bridge names; javac reports missing CCIHRCIHIIRIRCCRORROORHRRRICCC(HHIICHROIRHHCIRCIIOCOOHICCRIOC<?>). No stub, source override or flag patch invented.')],whole_client_readiness='UNKNOWN',target_loading=False,git=False,delegation=False,downloads=False,shared_edits=False,background_writes=False)
 save(OWN/'result.json',result)
 prose=f'''# Lifecycle settings v10 — sealed source evidence

Worker 11/15 supplies **1 new ordinary class, 1 new adapted class, and 2 complete passing source units**, against the immutable 598-class baseline. These are coordinator-review proposals; no shared admission ledger or Git state was changed. Whole-client readiness remains UNKNOWN.

Both complete owners use prefix `{Q}/` and suffix `.class`:

| Owner suffix | Recovered contract | Classification |
| --- | --- | --- |
| `CRRRHIIOROHIIOHRHHHRHOHIHCROHC` | Cached original/opaque color updates, chroma fallback, both constructors and callback | Ordinary, untouched successful javac output |
| `ORRHOCCIOCCOHRHRRCRHRCROROCIOI` | Both text-color setting constructors and adventure Style conversion, including RESET fallback | Adapted, exact synthetic name and candidate-only dead-local-frame pruning |

Both accepted sources are byte-identical to raw CFR. Their actual compiler-input copies are identical too. Each original and emitted closure has exactly one class, with no omitted nested or anonymous class. Full source, compiler, original/candidate, archive-member and ordered stage bindings are in `accepted-classes.json` and `source-unit-stage-bindings.json`.

The initial three-unit hypothesis applies a bytecode-witnessed fully qualified renderer-context parameter only to the rejected generic dropdown (`IHRRIHORRHOCOIOROOCIHROHHCOIRH`). Original method descriptor, renderer constructor and inherited member metadata remain in static javap receipts. Its compiler exits 1 with three errors: two absent Kyori declarations and an inherited generic-interface method conflict. It emits one cached-color class and the full strict report matches that class, but **no class from this failed compilation is admitted**.

An independently preregistered full color/style subset uses identical accepted source versions, compiler and options. Its genuine Kyori ABI declaration expansion resolves the two missing dependencies. Javac exits 0 and emits exactly both original closures. Raw strict comparison gives 1 MATCH / 1 MISMATCH. The unchanged synthetic-name adapter restores only `lambda$new$0()Z` to the bytecode-witnessed original `HOORRIIIRORRORHRCIRCRCHROICCCC`, preserving access 0x100a, with a complete inverse audit and two typed visits. The complete named scope still has one frame mismatch. The unchanged compact dead-local adapter changes **{changedframes} frame / {slots} dead local slot** in style. It verifies non-StackMapTable bytes and candidate-only idempotence. Cached-color stays byte-identical through every stage and is independently MATCH in successful raw compilation.

The final entire closure reports **2 MATCH / 0 MISMATCH / 0 UNRESOLVED / 0 original_missing / errors=[]**, oracle exit 0. Four full strict reports retain all original-only arrays and the oracle's own per-fact truncation. No namespace view, original code/frame graft, metadata stripping, synthetic flag patch or arbitrary frame replacement is used.

Budget: **1/3 material hypotheses + 1/1 preregistered complete subset**; two target compiler calls, one helper compiler call, four strict calls. All **{len(commands)} native invocations** have real numeric exits, direct argv, timestamps, exact stdout/stderr and hashes. One frame snapshot exits 2 because its report destination was outside the helper's required build root; the corrected destination is separately recorded and succeeds. No completed measurement was replayed. Driver assertion traceback/setup details are retained in `evidence/adapter-destination-correction.json` and the original failed child receipt.

Actual target/helper compiler: installed Temurin JDK 17.0.19, `--release 17 -proc:none -implicit:none -g:none -encoding UTF-8`, empty sourcepath, explicit sources and target verbose loading. Target javac heap is 512 MiB; tools use 256–512 MiB. JDK 21.0.11 runs inert tools. The actual ordered target classpath has **{len(supplier)} exact genuine declarations**, original-JAR entries plus one genuine local Lombok Generated annotation. Every selected implementation, including the failed dropdown, is excluded. Full donor hashes/container references and duplicate/overlap checks are retained. Binary parents are compiler dependencies, never gains; the bounded declaration slice is not a minimum or runtime closure claim. ASM is helper-only.

Original JAR SHA-256: `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`. Frozen oracle source SHA-256: `cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`; policy `resolved-class-structure-v1`, unchanged. Read-only reservations cover cycle-index-v8, coordinator-admissions-v9 through admissions-008, every sealed ninth-cycle accepted/pending selection and cycle-v9 reserved inputs. The terminal independent owner-string gate confirms no overlap. Initial reservation normalization omitted standalone owner strings in arrays; the final broader gate explicitly checks them and still finds no overlap.

`archives/` and complete member receipts preserve original closures, genuine dependencies, helpers, every failed/successful emitted class stage, and every file under the uniquely owned build root. Full reports/failures, source repairs and exact compiler-input bridges are durable. `protected-hashes.json` pairs actual first/final observations and discloses late pins: mandatory initial tool reads and some exploratory reads precede pins; Python had already started; host shell context is not fully pinned. Equality now is not historical timing proof. No unavailable historical audit is fabricated.

Structural comparison does not prove original source text/comments, JVM verification, behavior, end-to-end lifecycle/save semantics, runtime dependency closure, whole-client builds, native/network or visual parity. Persistence/input/HUD implementations are outside this scope. No Git, delegation, download, shared edit, target/client/native execution or active peer-tree read occurred. No background mutations remain. `inventory.json` is the terminal write and excludes only itself. Its SHA is returned in the handoff.
'''
 (OWN/'RESULT.md').write_text(prose,encoding='utf8')
 # Validate emitted bytes, accepted hashes, all reports and all existing archives.
 for c in classes:
  with zipfile.ZipFile(ROOT/c['class_archive']) as z: assert sha(z.read(c['member']))==c['candidate_sha256']
 save(OWN/'terminal-validation.json',dict(at=now(),accepted=2,ordinary=1,adapted=1,complete_units=2,archive_readbacks=True,supplier_bytes_verified=True,reserved_overlap=[],commands_have_numeric_exits=True,entire_final_closure_matches=True,build_preserved=True,original_and_oracle_unchanged=True,background_writes=False))
 records=[record(p) for p in sorted(OWN.rglob('*')) if p.is_file() and p.name!='inventory.json']
 inventory=dict(schema='terminal-owned-files-sha256-v1',at=now(),scope=rel(OWN),excludes=['inventory.json'],files=records,files_count=len(records),bytes=sum(r['bytes'] for r in records),no_background_writes=True)
 save(OWN/'inventory.json',inventory)
 print(json.dumps(dict(ordinary=1,adapted=1,complete_source_units=2,inventory_sha256=sha((OWN/'inventory.json').read_bytes()),files=len(records),native_invocations=len(commands),supplier_count=len(supplier),changed_frames=changedframes,pruned_slots=slots)),flush=True)
def discover():
 pin(ROOT/'decompiled/roundtrip-candidates/cycle-v10-coordination/README.md','coordination','after mandatory initial read')
 pin(ROOT/'fabric-mod/docs/deobfuscation/roundtrip/ACCELERATION-RESEARCH.md','research','after mandatory initial read')
 for v in (8,9): pin(ROOT/f'decompiled/roundtrip-candidates/lifecycle-settings-v{v}/RESULT.md','prior sealed domain','after mandatory initial read')
 excluded=set(); sources=[]
 def walk(x):
  if isinstance(x,dict):
   for k,v in x.items():
    if k in ('owner','original_binary_owner') and isinstance(v,str) and v.startswith('com/'): excluded.add(v+'.class')
    walk(v)
  elif isinstance(x,list):
   for v in x: walk(v)
  elif isinstance(x,str) and x.startswith('com/') and x.endswith('.class'): excluded.add(x)
 paths=[ROOT/'decompiled/roundtrip-candidates/cycle-index-v8/class-index.json',ROOT/'decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json',ROOT/'decompiled/roundtrip-candidates/coordinator-admissions-v9/admissions-008.json']
 ledger=load(paths[-1]); paths += [ROOT/x['path'] for x in ledger['contributions']]
 for d in (ROOT/'decompiled/roundtrip-candidates').iterdir():
  if d.is_dir() and d.name.endswith('-v9') and d.name!='coordinator-admissions-v9':
   paths += [p for p in d.iterdir() if p.is_file() and ('selection' in p.name or 'accepted' in p.name) and p.suffix=='.json']
 for p in sorted(set(paths)):
  obj=load(p); walk(obj); sources.append(rel(p))
 save(OWN/'reservations.json',dict(at=now(),baseline=598,sources=sources,entries=sorted(excluded)))
 original=pin(ROOT/'lunar-original.jar','original'); assert sha(original)=='6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'
 rows=[]
 with zipfile.ZipFile(ROOT/'lunar-original.jar') as z:
  names=z.namelist()
  for p in sorted((RAW/Q).rglob('*.java')):
   owner=p.relative_to(RAW).as_posix()[:-5]
   closure=[n for n in names if n==owner+'.class' or n.startswith(owner+'$') and n.endswith('.class')]
   reserved=any(n in excluded or n.split('$')[0]+'.class' in excluded for n in closure)
   markers=sorted({m for n in closure for m in ['RuntimeVisibleTypeAnnotations','RuntimeInvisibleTypeAnnotations','Record'] if m.encode() in z.read(n)})
   b=p.read_bytes()
   row=dict(owner=owner,path=rel(p),bytes=len(b),closure=closure,reserved=reserved,unsupported_markers=markers)
   rows.append(row)
 save(OWN/'discovery.json',dict(units=rows))
 for r in rows:
  if not r['reserved'] and not r['unsupported_markers'] and r['bytes']<16000: print(r['bytes'],len(r['closure']),r['owner'])
if __name__=='__main__': globals()[sys.argv[1]]()
