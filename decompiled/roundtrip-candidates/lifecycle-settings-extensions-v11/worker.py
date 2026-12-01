"""Lifecycle/settings extensions v11: isolated, offline source proof worker."""
from pathlib import Path
import sys,json,hashlib,datetime,subprocess,zipfile,os,shutil

ROOT=Path(__file__).resolve().parents[3]
OWN=Path(__file__).resolve().parent
BUILD=ROOT/'fabric-mod/build/lifecycle-settings-extensions-v11'
RAW=ROOT/'decompiled/render-complete/raw'
Q='com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH'
J17=Path('C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot')
J21=Path('C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot')
def now(): return datetime.datetime.now(datetime.timezone.utc).isoformat()
def sha(b): return hashlib.sha256(b).hexdigest()
def rel(p):
 p=Path(p).resolve()
 try:return p.relative_to(ROOT).as_posix()
 except ValueError:return str(p)
def save(p,x):
 p=Path(p);p.parent.mkdir(parents=True,exist_ok=True);p.write_text(json.dumps(x,indent=2,ensure_ascii=False)+'\n',encoding='utf8')
def pin(p,role,timing='first measured read; initial tool reads may precede pin'):
 p=Path(p); p=p if p.is_absolute() else ROOT/p
 b=p.read_bytes(); r=dict(path=rel(p),resolved_path=str(p.resolve()),sha256=sha(b),bytes=len(b),observed_at=now(),role=role,timing=timing)
 (OWN/'evidence').mkdir(parents=True,exist_ok=True)
 with (OWN/'evidence/input-observations.jsonl').open('a',encoding='utf8') as f:f.write(json.dumps(r,ensure_ascii=False)+'\n')
 return b
def j(p):return json.loads(pin(p,'coordination/reservation/admission evidence').decode('utf-8-sig'))
def filepin(p,role):
 b=pin(p,role);return dict(path=rel(p),sha256=sha(b),bytes=len(b))
def native(label,args):
 d=OWN/'evidence/commands'/label;assert not d.exists();d.mkdir(parents=True)
 args=list(map(str,args)); exe=Path(args[0]); pin(exe,'native executable')
 r=dict(label=label,argv=args,cwd=str(ROOT),started_at=now(),numeric_exit=None,shell=False)
 save(d/'receipt.json',r)
 try:c=subprocess.run(args,cwd=ROOT,capture_output=True,timeout=300)
 except BaseException as e:
  r.update(ended_at=now(),setup_exception=repr(e));save(d/'receipt.json',r);raise
 (d/'stdout.log').write_bytes(c.stdout);(d/'stderr.log').write_bytes(c.stderr)
 r.update(ended_at=now(),numeric_exit=c.returncode,stdout_sha256=sha(c.stdout),stderr_sha256=sha(c.stderr))
 save(d/'receipt.json',r);print(label,c.returncode,flush=True);return c.returncode
def archive(label,items):
 p=OWN/'archives'/(label+'.zip');p.parent.mkdir(parents=True,exist_ok=True);assert not p.exists()
 with zipfile.ZipFile(p,'x',zipfile.ZIP_DEFLATED,compresslevel=9) as z:
  for n,b in sorted(items.items()):z.writestr(n,b)
 rows=[]
 with zipfile.ZipFile(p) as z:
  assert z.testzip() is None and z.namelist()==sorted(items)
  for n,b in sorted(items.items()):
   bb=z.read(n);assert bb==b;rows.append(dict(entry=n,sha256=sha(bb),bytes=len(bb)))
 receipt=dict(path=rel(p),sha256=sha(p.read_bytes()),bytes=p.stat().st_size,full_readback=True,members=rows)
 save(OWN/'evidence/archive-receipts'/(label+'.json'),receipt);return receipt
def folder_archive(label,folder):return archive(label,{p.relative_to(folder).as_posix():p.read_bytes() for p in folder.rglob('*') if p.is_file()})
def discover():
 assert not any(p.exists() for p in [OWN/'inventory.json',BUILD,ROOT/'fabric-mod/docs/deobfuscation/roundtrip/lifecycle-settings-extensions-v11.md'])
 # These mandatory source records were read first with dedicated file reads.
 coordination='decompiled/roundtrip-candidates/cycle-v10-coordination/README.md'
 reservations='decompiled/roundtrip-candidates/lifecycle-settings-v10/reservations.json'
 admission='decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-008.json'
 a=filepin(ROOT/coordination,'latest tenth-cycle coordination (post-read pin)')
 r=filepin(ROOT/reservations,'latest persisted baseline reservations (post-read pin)')
 adm=filepin(ROOT/admission,'latest append-only admission record (post-read pin)')
 priorfiles=['decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-005.json',
 'decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-006.json',
 'decompiled/roundtrip-candidates/lifecycle-settings-v10/accepted-classes.json',
 'decompiled/roundtrip-candidates/lifecycle-settings-v10/selection.json',
 'decompiled/roundtrip-candidates/lifecycle-settings-v9/selection.json',
 'decompiled/roundtrip-candidates/lifecycle-settings-v9/accepted-classes.json',
 'decompiled/roundtrip-candidates/coordinator-admissions-v9/lifecycle-settings-v9/accepted-classes.json']
 snapshots=[]; exclude=set()
 def owners(x):
  if isinstance(x,dict):
   for k,v in x.items():
    if k in ('owner','original_binary_owner') and isinstance(v,str) and v.startswith('com/'):exclude.add(v+'.class')
    if k=='entry' and isinstance(v,str) and v.startswith('com/') and v.endswith('.class'):exclude.add(v)
    owners(v)
  elif isinstance(x,list):
   for v in x:owners(v)
  elif isinstance(x,str) and x.startswith('com/') and x.endswith('.class'):exclude.add(x)
 for path in priorfiles:
  data=pin(ROOT/path,'sealed lifecycle acceptance or reservation'); snapshots.append(dict(path=path,sha256=sha(data),bytes=len(data)))
  owners(json.loads(data.decode('utf8-sig')))
 # Seal the full current reservation ledger and validate its cited source set.
 reserved=pin(ROOT/reservations,'latest lifecycle reservation ledger')
 reserve_doc=json.loads(reserved.decode('utf8-sig'));owners(reserve_doc)
 reservation_sources=[]
 for source_path in reserve_doc['sources']:
  source_bytes=pin(ROOT/source_path,'source cited by latest reservation ledger')
  owners(json.loads(source_bytes.decode('utf8-sig')))
  reservation_sources.append(dict(path=source_path,sha256=sha(source_bytes),bytes=len(source_bytes)))
 # Pin and validate the append-only tenth-cycle admission chain ending at 008.
 admission_chain=[]
 previous_hash=None
 for i in range(1,9):
  path=f'decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-{i:03d}.json'
  content=pin(ROOT/path,'tenth-cycle append-only admission chain')
  doc=json.loads(content.decode('utf8-sig'))
  if previous_hash is not None:
   assert doc['previous']['sha256']==previous_hash
  previous_hash=sha(content)
  owners(doc)
  admission_chain.append(dict(path=path,sha256=previous_hash,bytes=len(content)))
 assert admission_chain[-1]['sha256']==adm['sha256']
 # Config and input domains are not candidate sources even if declarations are
 # otherwise structurally attractive.
 banned_roots=['com/moonsworth/lunar/client/config/','com/moonsworth/lunar/client/input/',
               'com/moonsworth/lunar/client/controls/','com/moonsworth/lunar/client/keybinding/']
 exclusions=dict(latest_coordination=a,latest_reservations=r,latest_admission=adm,latest_admission_chain=admission_chain,
  prior_lifecycle_records=snapshots,
  reservation_sources=reservation_sources,
  reserved_entry_count=len(exclude),reserved_entries=sorted(exclude),banned_roots=banned_roots,
  latest_admission_status=json.loads(pin(ROOT/admission,'latest admission confirmation').decode('utf8-sig'))['status'])
 save(OWN/'reservation-exclusions.json',exclusions)
 owner=Q+'/CRHICOOOCRHRIIHHOHHCRHICHIHROC'
 with zipfile.ZipFile(ROOT/'lunar-original.jar') as z:
   names=z.namelist();closure=sorted(n for n in names if n==owner+'.class' or n.startswith(owner+'$') and n.endswith('.class'))
   if owner+'.class' in exclude or any(owner.startswith(x) for x in banned_roots):raise RuntimeError('candidate reserved or banned')
   assert closure==[owner+'.class']
   original_bytes={n:z.read(n) for n in closure}
   original=archive('selected-original-closure',original_bytes)
 src=RAW/(owner+'.java');source=pin(src,'selected raw CFR source')
 raw=OWN/'sources/raw'/(owner+'.java');raw.parent.mkdir(parents=True,exist_ok=True);raw.write_bytes(source)
 unit=dict(owner=owner,entry=owner+'.class',raw_source=rel(raw),raw_sha256=sha(source),original_closure=[dict(entry=n,sha256=sha(original_bytes[n]),bytes=len(original_bytes[n])) for n in closure],original_archive=original['path'],original_archive_sha256=original['sha256'])
 save(OWN/'discovery.json',dict(schema='lifecycle-settings-v11-candidate-discovery-v1',baseline=622,selected_units=[unit],selection_reason='Standalone setting-label declaration; no config/input scope; not in any accepted or reserved prior lifecycle selection; one original top-level class and complete closure.',rejected_discovered=[]))
 return unit
def setup():
 # Re-establish all consumed coordination/reservation and original inputs.
 unit=discover() if not (OWN/'discovery.json').exists() else j(OWN/'discovery.json')['selected_units'][0]
 owner=unit['owner']
 raw=ROOT/unit['raw_source']
 source=pin(raw,'selected immutable raw CFR compiler source')
 assert sha(source)==unit['raw_sha256']
 assert sha(pin(ROOT/'lunar-original.jar','frozen original archive'))=='6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'
 verifier=ROOT/'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'
 assert sha(pin(verifier,'frozen unchanged strict verifier'))=='cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'
 for v in (J17/'release',J17/'lib/modules',J17/'bin/javac.exe',J17/'bin/java.exe',J17/'bin/jli.dll',J17/'bin/server/jvm.dll',J21/'release',J21/'lib/modules',J21/'bin/java.exe',J21/'bin/jli.dll',J21/'bin/server/jvm.dll',J17/'lib/ct.sym'):
  pin(v,'native compiler/runtime context','pin before any native measurement; Python runtime was already used')
 BUILD.mkdir(parents=True,exist_ok=False);(BUILD/'empty-sourcepath').mkdir();(BUILD/'tools').mkdir()
 helpers=[verifier]
 asm=[ROOT/x for x in ['decompiled/roundtrip-candidates/fps-v2/alias-experiment/dependencies/asm-9.8.jar','decompiled/roundtrip-candidates/fps-v2/alias-experiment/dependencies/asm-commons-9.8.jar','decompiled/roundtrip-candidates/fps-v2/alias-experiment/dependencies/asm-tree-9.8.jar','decompiled/roundtrip-candidates/verified-source-bundle-v4/dependencies/asm-analysis-9.8.jar']]
 for h in helpers: b=pin(h,'unchanged verifier helper source');p=OWN/'helper-sources'/h.name;p.parent.mkdir(exist_ok=True);p.write_bytes(b)
 for p in asm:pin(p,'helper-only ASM dependency')
 assert native('javac-version',[J17/'bin/javac.exe','-version'])==0
 assert native('java-version',[J21/'bin/java.exe','-version'])==0
 assert native('compile-verifier',[J17/'bin/javac.exe','-J-Xmx512m','--release','17','-proc:none','-implicit:none','-g:none','-classpath',os.pathsep.join(map(str,asm)),'-sourcepath',BUILD/'empty-sourcepath','-d',BUILD/'tools',OWN/'helper-sources/RecoveredClassVerifier.java'])==0
 helper_archive=folder_archive('unchanged-verifier-classes',BUILD/'tools')
 # Reuse only the sealed v10 genuine declaration slice; strip any already selected
 # lifecycle implementations and record every original supplier and byte hash.
 dpath=ROOT/'decompiled/roundtrip-candidates/lifecycle-settings-v10/archives/hypothesis-01-genuine-dependencies.zip'
 prior_receipt=json.loads(pin(ROOT/'decompiled/roundtrip-candidates/lifecycle-settings-v10/evidence/archive-receipts/hypothesis-01-genuine-dependencies.json','prior dependency archive member receipt').decode('utf8-sig'))
 dbytes=pin(dpath,'prior sealed genuine declaration archive')
 assert sha(dbytes)==prior_receipt['sha256']
 with zipfile.ZipFile(dpath) as z: deps={n:z.read(n) for n in z.namelist()}
 assert sorted(deps)==[m['entry'] for m in prior_receipt['members']]
 for m in prior_receipt['members']: assert sha(deps[m['entry']])==m['sha256']
 # The compiler is compiling exactly this owner, so selected implementation bytes
 # cannot appear on its classpath. Assert all v9/v10 selected identities absent.
 selected={unit['entry']}
 for path in ['decompiled/roundtrip-candidates/lifecycle-settings-v9/selection.json','decompiled/roundtrip-candidates/lifecycle-settings-v10/selection.json']:
  doc=json.loads(pin(ROOT/path,'prior lifecycle selection exclusion').decode('utf8-sig'))
  def take(x):
   if isinstance(x,dict):
    for k,v in x.items():
     if k=='entry' and isinstance(v,str) and v.startswith('com/') and v.endswith('.class'):selected.add(v)
     if k=='owner' and isinstance(v,str) and v.startswith('com/'):selected.add(v+'.class')
     take(v)
   elif isinstance(x,list):
    for v in x:take(v)
  take(doc)
 reserved_entries=set(json.loads((OWN/'reservation-exclusions.json').read_text(encoding='utf8'))['reserved_entries'])
 filtered={n:b for n,b in deps.items() if n not in selected and n not in reserved_entries}
 dep_archive=archive('genuine-original-declaration-dependencies',filtered)
 lombok_container=ROOT/'decompiled/roundtrip-candidates/events/dependencies/lombok-1.18.30.jar'
 pin(lombok_container,'genuine local Lombok annotation container')
 with zipfile.ZipFile(lombok_container) as z:lombok=archive('genuine-lombok-generated-only',{'lombok/Generated.class':z.read('lombok/Generated.class')})
 deps_audit=[]
 seen_donors=set()
 with zipfile.ZipFile(ROOT/'lunar-original.jar') as original,zipfile.ZipFile(lombok_container) as lz:
  for arc,external in [(dep_archive,None),(lombok,lz)]:
   with zipfile.ZipFile(ROOT/arc['path']) as z:
    assert not set(z.namelist())&selected
    assert not set(z.namelist())&reserved_entries
    for n in z.namelist():
     assert n not in seen_donors
     seen_donors.add(n)
     assert (z.read(n)==(external.read(n) if external is not None else original.read(n)))
     deps_audit.append(dict(entry=n,archive=arc['path'],sha256=sha(z.read(n)),supplier='lombok-1.18.30.jar' if external else 'lunar-original.jar',genuine=True))
 compiler_source=OWN/'compiler-inputs/hypothesis-01'/(owner+'.java');compiler_source.parent.mkdir(parents=True,exist_ok=True);compiler_source.write_bytes(source)
 unit.update(compiler_input=rel(compiler_source),compiler_input_sha256=sha(compiler_source.read_bytes()),source_to_compiler_bridge='NOOP; exact byte identity',selected_implementation_exclusions=sorted(selected),reserved_implementation_exclusions=sorted(reserved_entries),dependency_archive=dep_archive,annotation_archive=lombok)
 assert compiler_source.read_bytes()==raw.read_bytes()
 save(OWN/'compiler-supplier-audit.json',dict(ordered_classpath=[dep_archive['path'],lombok['path']],selected_implementation_overlap=[],reserved_implementation_overlap=[],duplicates=[],count=len(deps_audit),suppliers=deps_audit,source_archive='sealed lifecycle-settings-v10 genuine declaration archive filtered for prior/current selected and every reserved identity',runtime_closure=False))
 save(OWN/'selection.json',dict(at=now(),baseline=622,units=[unit],expected_emission=unit['original_closure'],hypotheses_limit=3,subset_limit=1,selected_implementation_overlap=[]))
 folder_archive('complete-owned-build-precompile',BUILD)
 save(OWN/'setup.json',dict(helper_archive=helper_archive,dependencies=dep_archive,annotation=lombok,classpath=[dep_archive['path'],lombok['path']],genuine_supplier_count=len(deps_audit),selected_exclusions=sorted(selected)))
def compile01():
 selection=j(OWN/'selection.json');u=selection['units'][0]; cp=[ROOT/x for x in j(OWN/'setup.json')['classpath']]
 for p in cp:pin(p,'actual ordered target classpath archive')
 inp=ROOT/u['compiler_input']; pin(inp,'actual javac compiler input')
 out=BUILD/'hypothesis-01/raw';out.mkdir(parents=True)
 args=[J17/'bin/javac.exe','-J-Xmx512m','--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-verbose','-sourcepath',BUILD/'empty-sourcepath','-classpath',os.pathsep.join(map(str,cp)),'-d',out,inp]
 save(OWN/'hypothesis-01-preregistration.json',dict(at=now(),reason='One complete materially new settings-label owner. Raw CFR, official JDK17 release/options, genuine frozen declaration donors filtered against every prior/current selected implementation and reserved identity, no repair/stub/adapter.',argv=list(map(str,args)),selected=[u['owner']],source=rel(inp),source_sha256=sha(inp.read_bytes()),classpath=[filepin(p,'preregistered genuine ordered classpath') for p in cp],expected_closure=u['original_closure']))
 code=native('hypothesis-01-target-compiler',args)
 result=folder_archive('hypothesis-01-emission',out)
 expected=sorted(r['entry'] for r in u['original_closure']); actual=sorted(r['entry'] for r in result['members'])
 save(OWN/'evidence/emissions/hypothesis-01.json',dict(compiler_exit=code,expected=expected,actual=actual,complete_owner_closure=actual==expected,archive=result))
 if actual:
  strict('hypothesis-01-raw',out)
 else:save(OWN/'evidence/reports/hypothesis-01-no-oracle.json',dict(reason='javac emitted no classes',compiler_exit=code,oracle_invoked=False))
def strict(label,folder):
 p=OWN/'evidence/reports'/(label+'-strict-full.json');assert not p.exists()
 verifier=ROOT/'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'
 pin(ROOT/'lunar-original.jar','strict comparison original');pin(verifier,'frozen strict verifier source')
 for f in folder.rglob('*.class'):pin(f,'complete candidate closure')
 code=native(label+'-strict',[J21/'bin/java.exe','-Xmx512m','-cp',BUILD/'tools','RecoveredClassVerifier','--original',ROOT/'lunar-original.jar','--recompiled',folder,'--output',p])
 report=json.loads(p.read_text(encoding='utf8'));print({k:report[k] for k in ('selected','matched','mismatched','unresolved','original_missing')},flush=True)
 return code,report
def finish():
 assert not (OWN/'inventory.json').exists()
 selection=j(OWN/'selection.json');u=selection['units'][0]
 emission=j(OWN/'evidence/emissions/hypothesis-01.json')
 command_files=sorted((OWN/'evidence/commands').glob('*/receipt.json'));commands=[]
 for p in command_files:
  r=json.loads(p.read_text(encoding='utf8')); assert isinstance(r['numeric_exit'],int)
  for name,key in [('stdout.log','stdout_sha256'),('stderr.log','stderr_sha256')]:assert sha((p.parent/name).read_bytes())==r[key]
  commands.append(dict(label=p.parent.name,numeric_exit=r['numeric_exit'],receipt=dict(path=rel(p),sha256=sha(p.read_bytes())),argv=r['argv']))
 rawreport=OWN/'evidence/reports/hypothesis-01-raw-strict-full.json'
 ordinary=adapted=units=0; classes=[]; validation='NO_COMPLETE_SUCCESSFUL_SOURCE_UNIT'
 if rawreport.exists():
  report=json.loads(rawreport.read_text(encoding='utf8'))
  strict_command=next((c for c in commands if c['label']=='hypothesis-01-raw-strict'),None)
  passed=report.get('selected_scope_matches') is True and report.get('selected')==len(u['original_closure']) and report.get('matched')==report.get('selected') and report.get('mismatched')==report.get('unresolved')==report.get('original_missing')==0 and not report.get('errors') and strict_command is not None and strict_command['numeric_exit']==0 and emission['compiler_exit']==0 and emission['complete_owner_closure']
  if passed:
   ordinary=units=1;validation='COMPLETE_RAW_STRICT_MATCH'
   for m in emission['archive']['members']:
    classes.append(dict(entry=m['entry'],owner=u['owner'],pipeline='ordinary',source_unit=u['raw_source'],source_sha256=u['raw_sha256'],compiler_input=u['compiler_input'],compiler_input_sha256=u['compiler_input_sha256'],original_sha256=next(x['sha256'] for x in u['original_closure'] if x['entry']==m['entry']),candidate_sha256=m['sha256'],class_archive=emission['archive']['path'],archive_sha256=emission['archive']['sha256'],member=m['entry'],strict_report=rel(rawreport),complete_source_unit=True,original_closure=u['original_closure']))
  accepted=dict(schema='lifecycle-settings-extensions-v11-accepted-v1',status=validation,baseline=622,new_ordinary=ordinary,new_adapted=adapted,new_complete_source_units=units,classes=classes,reason=None if classes else 'No successful compiler plus complete unchanged strict match. Failed and/or mismatching measurements are retained; no partial owner acceptance.')
 save(OWN/'accepted-classes.json',accepted)
 report_summaries=[]
 for p in sorted((OWN/'evidence/reports').glob('*-strict-full.json')):
  d=json.loads(p.read_text(encoding='utf8'));report_summaries.append(dict(path=rel(p),sha256=sha(p.read_bytes()),selected=d.get('selected'),matched=d.get('matched'),mismatched=d.get('mismatched'),unresolved=d.get('unresolved'),original_missing=d.get('original_missing'),errors=d.get('errors')))
 counts={str(n):sum(r['numeric_exit']==n for r in commands) for n in sorted({r['numeric_exit'] for r in commands})}
 result=dict(schema='lifecycle-settings-extensions-v11-result-v1',scope=OWN.name,baseline=622,ordinary=ordinary,adapted=adapted,complete_source_units=units,attempted_source_units=1,hypotheses_used=1,target_compiler_calls=sum('target-compiler' in c['label'] for c in commands),strict_calls=sum(c['label'].endswith('-strict') for c in commands),native_invocations=len(commands),native_exit_counts=counts,final_validation=validation,emission_complete=emission['complete_owner_closure'],reports=report_summaries,selected_implementation_overlap=[],target_loading=False,downloads=False,git=False,shared_changes=False,whole_client_readiness='UNKNOWN',limits=['No whole-client build, runtime behavior, JVM verification, configuration persistence or input-scope claim.','Structural comparison does not establish original source text or runtime/dependency closure.'])
 save(OWN/'result.json',result)
 if ordinary:
  summary='**1 ordinary, 0 adapted; 1 complete source unit.** The complete untouched raw javac owner closure passed the unchanged strict verifier.'
 else:summary='**0 ordinary, 0 adapted; 0 complete passing source units.** The selected candidate did not qualify as a successful whole-owner compilation and strict match; no partial class is accepted.'
 (OWN/'RESULT.md').write_text(f'''# Lifecycle/settings extensions v11 — sealed source evidence\n\n{summary}\n\nThis is a source-evidence proposal against the latest admitted 622-class coordination baseline. It does not modify admission ledgers. Selected setting-label owner: `{u['owner']}`. Source bytes and exact compiler-input copy are bound in `selection.json`; all original top-level and nested members are checked in the archived original closure. No config persistence or input owner is selected.\n\nThe target compilation uses the actual installed JDK 17, `--release 17 -proc:none -implicit:none -g:none -encoding UTF-8`, empty sourcepath, 512 MiB heap and explicit genuine dependency archives. The original implementation selected for compilation is excluded from the ordered classpath. `compiler-supplier-audit.json` records the checked real original-JAR/Lombok suppliers. The unchanged official `RecoveredClassVerifier.java` SHA-256 is `cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`; frozen original archive SHA-256 is `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.\n\nActual measurements and complete strict reports are in `evidence/`; each native child has its direct argv, numeric exit, stdout/stderr and hashes. Full archives retain all compiler outputs, including failed/mismatching output, and the selected original closure. No stubs, verifier modifications, target execution, downloaded dependencies, shared tools or Git were used. Read-only reservation checks cover the latest coordination/admission records and prior lifecycle accepted/selected owners; config/input domains are excluded.\n\nWhole-client readiness remains unknown. This result does not establish original source text, JVM verification, runtime/dependency closure, persistence semantics, input behavior, or a standalone client build. Hash timing records disclose read-before-pin limitations; current equality is not retrospective proof. `inventory.json` is the final owned-tree write and excludes only itself.\n''',encoding='utf8')
 # Include the entire uniquely owned build directory in the final archive. This is
 # a preservation operation only; no compiler, oracle or transform is repeated.
 build_archive=folder_archive('complete-owned-build',BUILD)
 save(OWN/'build-preservation.json',dict(path=rel(BUILD),archive=build_archive,complete=True,file_count=len(build_archive['members'])))
 observations=[json.loads(x) for x in (OWN/'evidence/input-observations.jsonl').read_text(encoding='utf8').splitlines()]
 first={}
 for x in observations:first.setdefault(x['resolved_path'].casefold(),x)
 protected=[]
 for x in first.values():
  p=Path(x['resolved_path']);current=p.read_bytes();is_owned=p.is_relative_to(OWN) or p.is_relative_to(BUILD);same=sha(current)==x['sha256'];assert same or is_owned
  protected.append(dict(path=x['path'],resolved_path=str(p),role=x['role'],first_observed_at=x['observed_at'],first_sha256=x['sha256'],final_observed_at=now(),final_sha256=sha(current),unchanged=same,owned_mutable=is_owned,timing=x['timing']))
 save(OWN/'protected-hashes.json',dict(schema='first-observation-final-checks-v1',files=protected,claims='Hash equality compares observed snapshots; it does not establish historical execution timing.',qualifications=['Mandatory coordination/admission/reservation and initial raw/verifier reads preceded their measurable pins.','The Python runtime was used to perform discovery before a full executable pin; JDK context was pinned before native child measurements.','No after-only or current hash is represented as proof of historical timing.']))
 # Preserve all archives and verify member-level readback before sealing.
 for p in sorted((OWN/'evidence/archive-receipts').glob('*.json')):
  ar=json.loads(p.read_text(encoding='utf8'));path=ROOT/ar['path'];assert sha(path.read_bytes())==ar['sha256']
  with zipfile.ZipFile(path) as z:
   assert z.testzip() is None and z.namelist()==[x['entry'] for x in ar['members']]
   for x in ar['members']:assert sha(z.read(x['entry']))==x['sha256']
 save(OWN/'terminal-validation.json',dict(at=now(),ordinary=ordinary,adapted=adapted,complete_source_units=units,selected_overlap=[],whole_owner_closure=emission['complete_owner_closure'],strict_reports=report_summaries,all_native_exits_numeric=True,archives_full_readback=True,build_complete=bool(build_archive),target_loading=False,shared_changes=False,background_writes=False))
 # Record any incidental scratch, including compiler outputs, in durable archive.
 records=[]
 for p in sorted(OWN.rglob('*')):
  if p.is_file() and p.name!='inventory.json':records.append(dict(path=rel(p),sha256=sha(p.read_bytes()),bytes=p.stat().st_size))
 inventory=dict(schema='terminal-owned-file-inventory-v1',scope=rel(OWN),created_at=now(),excludes=['inventory.json'],files=records,file_count=len(records),total_bytes=sum(r['bytes'] for r in records),no_background_writes=True)
 save(OWN/'inventory.json',inventory)
 print(json.dumps(dict(ordinary=ordinary,adapted=adapted,complete_source_units=units,inventory_sha256=sha((OWN/'inventory.json').read_bytes()),files=len(records),native_invocations=len(commands),validation=validation)),flush=True)

if __name__=='__main__':
 actions={'discover':discover,'setup':setup,'compile01':compile01,'finish':finish}
 actions[sys.argv[1]]()
