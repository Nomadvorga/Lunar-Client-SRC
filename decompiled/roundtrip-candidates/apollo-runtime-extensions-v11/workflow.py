"""Bounded Apollo dispatch extension recovery. Never loads target code."""
import datetime as dt, hashlib, importlib.util, json, re, shutil, subprocess, sys, zipfile
from pathlib import Path
sys.dont_write_bytecode=True
ROOT=Path(__file__).resolve().parents[3]; OWN=Path(__file__).resolve().parent
BUILD=ROOT/'fabric-mod/build/apollo-runtime-extensions-v11'
J8=Path('C:/Program Files/Eclipse Adoptium/jdk-8.0.492.9-hotspot')
J21=Path('C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot')
ORACLE=ROOT/'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'
def now(): return dt.datetime.now(dt.timezone.utc).isoformat()
def sha(b): return hashlib.sha256(b).hexdigest()
def rel(p):
 p=Path(p).resolve()
 return p.relative_to(ROOT).as_posix() if p.is_relative_to(ROOT) else str(p)
def save(p,v):
 p=Path(p);p.parent.mkdir(parents=True,exist_ok=True);p.write_text(json.dumps(v,indent=2)+'\n',encoding='utf8')
def pin(p,role,timing='before-use'):
 p=Path(p).resolve();f=OWN/'evidence/protected-before.json';rows=json.loads(f.read_text()) if f.exists() else []
 if not any(x['path']==rel(p) for x in rows):
  b=p.read_bytes();rows.append(dict(path=rel(p),role=role,sha256=sha(b),bytes=len(b),observedAtUtc=now(),timing=timing));save(f,rows)
 return p
def parser():
 p=pin(ROOT/'decompiled/roundtrip-candidates/apollo-runtime-v9/workflow.py','sealed static classfile parser')
 spec=importlib.util.spec_from_file_location('v11_prior_parser',p);m=importlib.util.module_from_spec(spec);spec.loader.exec_module(m);return m.classinfo
def entries(x):
 if isinstance(x,str): return {x} if x.endswith('.class') and '/' in x else set()
 if isinstance(x,list): return set().union(*(entries(y) for y in x)) if x else set()
 if isinstance(x,dict): return entries(list(x.values()))
 return set()
def checkedzip(path,items):
 path=Path(path);path.parent.mkdir(parents=True,exist_ok=True)
 with zipfile.ZipFile(path,'x',zipfile.ZIP_DEFLATED) as z:
  for n,b in sorted(items.items()):z.writestr(n,b)
 with zipfile.ZipFile(path) as z: assert len(z.namelist())==len(items) and {n:z.read(n) for n in z.namelist()}==items
 return dict(path=rel(path),sha256=sha(path.read_bytes()),members=[dict(entry=n,sha256=sha(b),bytes=len(b)) for n,b in sorted(items.items())],completeReadback=True)
def run(label,exe,args,ev):
 ev.mkdir(parents=True,exist_ok=True);rec=ev/(label+'.invocation.json');assert not rec.exists()
 pin(exe,'native executable','before-execution')
 r=dict(label=label,executable=str(exe),argv=list(map(str,args)),cwd=str(ROOT),startedAtUtc=now());save(ev/(label+'.started.json'),r)
 p=subprocess.run([str(exe),*map(str,args)],cwd=ROOT,stdout=subprocess.PIPE,stderr=subprocess.PIPE,check=False)
 for name,b in [('stdout',p.stdout),('stderr',p.stderr)]:
  f=ev/(label+'.'+name+'.log');f.write_bytes(b);r[name]=dict(path=rel(f),sha256=sha(b),bytes=len(b))
 r.update(exit=p.returncode,finishedAtUtc=now());save(rec,r);return r
OWNERS=['com/lunarclient/apollo/event/EventBus','com/lunarclient/apollo/event/ApolloListener','com/lunarclient/apollo/event/Listen','com/lunarclient/apollo/event/Event','com/lunarclient/apollo/event/EventCancellable','com/lunarclient/apollo/event/ReflectiveConsumer','com/lunarclient/apollo/command/AbstractApolloCommand','com/lunarclient/apollo/module/ApolloModuleManagerImpl','com/lunarclient/apollo/stats/ApolloStatsManager','com/lunarclient/apollo/version/ApolloVersionManager','com/lunarclient/apollo/recipients/ForwardingRecipients','com/lunarclient/apollo/ApolloManager','com/lunarclient/apollo/async/Handler','com/lunarclient/apollo/async/Future','com/lunarclient/apollo/async/future/UncertainFuture']
def screen():
 assert not (OWN/'inventory.json').exists()
 coord=pin(ROOT/'decompiled/roundtrip-candidates/cycle-v10-coordination/README.md','latest available coordination; no v11 coordination directory was present','after-initial-tool-read-before-experiment')
 ledgerfiles=[ROOT/'decompiled/roundtrip-candidates/cycle-index-v8/class-index.json',ROOT/'decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json',ROOT/'decompiled/roundtrip-candidates/coordinator-admissions-v9/admissions-008.json',ROOT/'decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-008.json']
 reserved=set()
 for p in ledgerfiles: reserved|=entries(json.loads(pin(p,'available reservation/admission record','after-initial-tool-read-before-experiment').read_text(encoding='utf-8-sig')))
 # Admission contribution paths are the only prior candidate references traversed; current/active v11 peer trees are never opened.
 for ver in ['v9','v10']:
  folder=ROOT/f'decompiled/roundtrip-candidates/coordinator-admissions-{ver}'
  for p in sorted(folder.glob('admissions-*.json')):
   ledger=json.loads(pin(p,'sealed admission-chain record','after-initial-tool-read-before-experiment').read_text(encoding='utf-8-sig'))
   refs=[]
   def paths(x):
    if isinstance(x,dict):
     for k,v in x.items():
      if k in ('path','accepted') and isinstance(v,str) and 'accepted-classes.json' in v: refs.append(v)
      else: paths(v)
    elif isinstance(x,list):
     for v in x:paths(v)
   paths(ledger)
   for ref in sorted(set(refs)):
    q=ROOT/ref
    if q.is_file(): reserved|=entries(json.loads(pin(q,'admission-referenced accepted/pending identity list','after-initial-tool-read-before-experiment').read_text(encoding='utf-8-sig')))
 # All completed v10 domain proposals are treated as reserved without walking any files outside their named manifests.
 v10=ROOT/'decompiled/roundtrip-candidates'
 for name in ['apollo-api-v10','apollo-common-v10','apollo-runtime-v10','events-payload-v10','render-resource-v10','lifecycle-settings-v10','input-controls-v10','hud-modules-v10','hud-editor-v10','client-values-v10']:
  p=v10/name/'accepted-classes.json'
  if p.is_file(): reserved|=entries(json.loads(pin(p,'sealed v10 accepted identities','after-initial-tool-read-before-experiment').read_text(encoding='utf-8-sig')))
 # v9 sealed/pending scopes that are not necessarily in the admission current-chain documents.
 for name in ['client-values-v9','network-rules-v9','hud-modules-v9','render-resource-v9','apollo-api-v9','apollo-common-v9','apollo-runtime-v9']:
  for leaf in ['accepted-classes.json','selection.json','accepted-entries.json']:
   p=v10/name/leaf
   if p.is_file(): reserved|=entries(json.loads(pin(p,'sealed or pending v9 identity list','after-initial-tool-read-before-experiment').read_text(encoding='utf-8-sig')))
 # Parse only explicitly bounded internal dispatch/runtime owner closures from original archive.
 archive=pin(ROOT/'lunar-original.jar','immutable source class archive','before-static-screen');assert sha(archive.read_bytes())=='6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'
 classify=parser();rows=[];sources={};originals={};selected_candidates=[]
 with zipfile.ZipFile(archive) as z:
  names=z.namelist()
  for owner in OWNERS:
   closure=sorted(n for n in names if n==owner+'.class' or n.startswith(owner+'$') and n.endswith('.class'))
   infos=[]
   for n in closure:
    b=z.read(n);m=classify(b); infos.append(dict(entry=n,sha256=sha(b),major=m['major'],unsupported=m['unsupported'],attributes=m['attributes']))
   blocked=sorted(set(closure)&reserved)
   source=ROOT/'decompiled/render-complete/raw'/(owner+'.java')
   exists=source.is_file()
   available=exists and not blocked and all(not x['unsupported'] for x in infos)
   rows.append(dict(owner=owner,closure=infos,reservedEntries=blocked,sourceAvailable=exists,eligibleByStaticScreen=available))
   if available:
    pin(source,'official existing raw decompiler source','before-copy');sources[owner+'.java']=source.read_bytes();originals.update({n:z.read(n) for n in closure});selected_candidates.append(owner)
 save(OWN/'evidence/screen.json',dict(atUtc=now(),reservationSources=[rel(p) for p in ledgerfiles],reservationCount=len(reserved),ownerScreen=rows,screenedSourceArchive=checkedzip(OWN/'evidence/screened-sources.zip',sources),staticOriginalArchive=checkedzip(OWN/'evidence/static-original-closures.zip',originals)))
 print(json.dumps([dict(owner=r['owner'],closure=[x['entry'] for x in r['closure']],reserved=bool(r['reservedEntries']),unsupported=[dict(entry=x['entry'],attributes=[a['name'] for a in x['unsupported']]) for x in r['closure'] if x['unsupported']],eligible=r['eligibleByStaticScreen']) for r in rows],indent=2))
def prepare():
 screen=json.loads((OWN/'evidence/screen.json').read_text());eligible=[x for x in screen['ownerScreen'] if x['eligibleByStaticScreen']]
 # All three technically eligible owners have sealed earlier full-target failures;
 # do not repeat a trial without a materially new, bytecode-backed hypothesis.
 known={
  'com/lunarclient/apollo/recipients/ForwardingRecipients': 'decompiled/roundtrip-candidates/apollo-public-v2/evidence/strict-trial.compact.json',
  'com/lunarclient/apollo/stats/ApolloStatsManager': 'decompiled/roundtrip-candidates/apollo-contracts-v6/evidence/trials/experiment-2/strict.compact.json',
  'com/lunarclient/apollo/version/ApolloVersionManager': 'decompiled/roundtrip-candidates/apollo-api-v5/evidence/trials/raw-supported/strict.compact.json'
 }
 if all(x['owner'] in known for x in eligible):
  save(OWN/'evidence/no-candidate.json',dict(status='ZERO_ADDITION_KNOWN_FAILURES',reason='Every unreserved, metadata-supported complete owner in this bounded screen has an existing complete strict failure. No materially new bytecode-backed source hypothesis was found, so no compiler or verifier job was repeated.',eligibleOwners=[x['owner'] for x in eligible],historicalFailureReports=[dict(owner=x['owner'],report=known[x['owner']]) for x in eligible],boundedOwners=len(screen['ownerScreen']),targetCompiles=0,strictInvocations=0))
  return
 chosen=[]
 if not chosen:
  save(OWN/'evidence/no-candidate.json',dict(status='ZERO_ADDITION_STATIC_BLOCK',reason='No eligible candidate with a materially new hypothesis passed the reservation, complete-closure and metadata screens.',eligibleOwners=[x['owner'] for x in eligible],boundedOwners=len(screen['ownerScreen'])))
  return
 selection=[];rawroot=ROOT/'decompiled/render-complete/raw'
 for row in chosen:
  owner=row['owner'];src=OWN/'sources'/(owner+'.java');src.parent.mkdir(parents=True,exist_ok=True);shutil.copyfile(rawroot/(owner+'.java'),src)
  selection.append(dict(owner=owner,source=rel(src),sourceSha256=sha(src.read_bytes()),expectedEntries=[x['entry'] for x in row['closure']],originalClasses=[dict(entry=x['entry'],sha256=x['sha256']) for x in row['closure']]))
 save(OWN/'selection.json',dict(schema='apollo-runtime-extensions-v11-selection-v1',atUtc=now(),hypothesisLimit=3,registeredHypotheses=[dict(id=i+1,owner=x['owner'],reason='Unreserved complete event-dispatch annotation owner with no unsupported attributes; source is the local CFR-produced raw source.') for i,x in enumerate(selection)],optionalSubset=dict(registered=True,owners=[]),sourceUnits=selection))
 save(OWN/'evidence/source-changes.json',dict(changes=[],rawSourceAndCompilerInputIdentical=True))

def finish():
 screen=json.loads((OWN/'evidence/screen.json').read_text(encoding='utf-8'))
 assert len(screen['ownerScreen'])==15
 eligible=[x for x in screen['ownerScreen'] if x['eligibleByStaticScreen']]
 assert {x['owner'] for x in eligible}=={'com/lunarclient/apollo/recipients/ForwardingRecipients','com/lunarclient/apollo/stats/ApolloStatsManager','com/lunarclient/apollo/version/ApolloVersionManager'}
 # Pin every sealed historical failure used for this zero-addition disposition.
 history=[
  (ROOT/'decompiled/roundtrip-candidates/apollo-runtime-v9/RESULT.md','prior runtime/bootstrap result'),
  (ROOT/'decompiled/roundtrip-candidates/apollo-runtime-v10/RESULT.md','prior runtime result'),
  (ROOT/'decompiled/roundtrip-candidates/apollo-runtime-v10/evidence/screen.json','sealed prior runtime static screen'),
  (ROOT/'decompiled/roundtrip-candidates/apollo-public-v2/evidence/strict-trial.compact.json','prior complete ForwardingRecipients strict failure'),
  (ROOT/'decompiled/roundtrip-candidates/apollo-api-v5/evidence/trials/raw-supported/strict.compact.json','prior complete ApolloVersionManager strict failure'),
  (ROOT/'decompiled/roundtrip-candidates/apollo-contracts-v6/evidence/trials/experiment-2/strict.compact.json','prior complete ApolloStatsManager strict failure after source-only reorder'),
  (ROOT/'decompiled/roundtrip-candidates/apollo-contracts-v6/evidence/stats-order-repair.json','prior StatsManager source-only hypothesis'),
  (ROOT/'fabric-mod/docs/deobfuscation/roundtrip/apollo-public-v2.md','prior public API report'),
  (ROOT/'fabric-mod/docs/deobfuscation/roundtrip/apollo-api-v5.md','prior API report'),
  (ROOT/'fabric-mod/docs/deobfuscation/roundtrip/apollo-contracts-v6.md','prior contracts report'),
 ]
 for p,role in history: pin(p,role,'after-experiment-read-before-terminal-validation')
 oracle=pin(ORACLE,'current strict verifier source; not invoked in this zero-trial run','after-experiment-read-before-terminal-validation')
 archive=pin(ROOT/'lunar-original.jar','immutable original class archive','after-experiment-read-before-terminal-validation')
 historical_oracle_sha='cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'
 observed_oracle_sha=sha(oracle.read_bytes())
 assert observed_oracle_sha=='89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87'
 assert sha(archive.read_bytes())=='6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'
 save(OWN/'evidence/verifier-identity-blocker.json',dict(status='BLOCKED_NOT_INVOKED',previously_sealedSha256=historical_oracle_sha,currentlyObservedSha256=observed_oracle_sha,previousSealedReference='decompiled/roundtrip-candidates/apollo-runtime-v10/protected-hashes.json',message='Current verifier bytes do not match the previously sealed verifier identity. No verifier invocation was made; existing historical reports are cited only as saved evidence.'))
 # Preserve exact CFR source bytes for the only three source-complete owners that passed static gates.
 sourcezip=OWN/'evidence/screened-sources.zip'
 with zipfile.ZipFile(sourcezip) as z: srcmembers={n:z.read(n) for n in z.namelist()}
 assert len(srcmembers)==3
 for owner in [x['owner'] for x in eligible]:
  p=ROOT/'decompiled/render-complete/raw'/(owner+'.java'); pin(p,'existing CFR 0.152 raw source for known failed complete owner','after-experiment-read-before-terminal-validation')
  assert srcmembers[owner+'.java']==p.read_bytes()
 # Retain exact report identity and concise, factual failure summaries; no old tool is rerun.
 failure_specs=[
  ('com/lunarclient/apollo/recipients/ForwardingRecipients','decompiled/roundtrip-candidates/apollo-public-v2/evidence/strict-trial.compact.json','com/lunarclient/apollo/recipients/ForwardingRecipients.class'),
  ('com/lunarclient/apollo/stats/ApolloStatsManager','decompiled/roundtrip-candidates/apollo-contracts-v6/evidence/trials/experiment-2/strict.compact.json','com/lunarclient/apollo/stats/ApolloStatsManager.class'),
  ('com/lunarclient/apollo/version/ApolloVersionManager','decompiled/roundtrip-candidates/apollo-api-v5/evidence/trials/raw-supported/strict.compact.json','com/lunarclient/apollo/version/ApolloVersionManager.class'),
 ]
 failures=[]
 for owner,path,entry in failure_specs:
  p=ROOT/path; d=json.loads(p.read_text(encoding='utf-8-sig')); row=next(x for x in d['results'] if x.get('entry')==entry)
  assert row['status']=='MISMATCH'
  failures.append(dict(owner=owner,entry=entry,report=path,reportSha256=sha(p.read_bytes()),scope=dict(selected=d['selected'],matched=d['matched'],mismatched=d['mismatched'],unresolved=d['unresolved'],selected_scope_matches=d['selected_scope_matches']),targetStatus=row['status'],differenceFacts=[x['fact'] for x in row.get('differences',[])],reason=row.get('reason','')))
 save(OWN/'evidence/historical-failures.json',dict(replayed=False,failures=failures))
 save(OWN/'selection.json',dict(schema='apollo-runtime-extensions-v11-selection-v1',createdAtUtc=now(),scope='Apollo internal runtime/dispatch only; API/common and previously accepted or reserved owners excluded',hypothesisLimit=3,registeredHypotheses=[],optionalSubset=dict(registered=True,sourceCompleteOwners=[]),screenedOwners=len(screen['ownerScreen']),staticEligibleOwners=[x['owner'] for x in eligible],excludedFromNewTrials=[dict(owner=x['owner'],reason='Prior complete strict failure; no materially new source hypothesis identified',report=next(f['report'] for f in failures if f['owner']==x['owner'])) for x in eligible],sourceUnits=[],targetCompiles=0,strictInvocations=0))
 accepted=dict(schema='apollo-runtime-extensions-v11-accepted-classes-v1',status='ZERO_ADDITION',ordinary=[],adapted=[],accepted_classes=[],reason='All statically eligible source-complete owners have prior saved complete strict failures; unsupported or reserved owners were not retried or partially harvested.')
 save(OWN/'accepted-classes.json',accepted)
 save(OWN/'result.json',dict(schema='apollo-runtime-extensions-v11-result-v1',status='ZERO_ADDITION_KNOWN_FAILURES',new_ordinary=0,new_adapted=0,new_distinct=0,complete_source_units=0,screened_internal_runtime_dispatch_owners=len(screen['ownerScreen']),statically_eligible_owners=len(eligible),known_failure_owners=len(failures),target_hypotheses_executed=0,target_hypothesis_limit=3,optional_subset_compiles=0,compiler_invocations=0,strict_verifier_invocations=0,adapter_invocations=0,accepted_entries=[],original_jar_sha256=sha(archive.read_bytes()),strict_oracle_sha256=sha(oracle.read_bytes()),historical_failures_replayed=False,limitations=['No v11 coordination/reservation ledger was present; exclusions were assembled from the latest available sealed cycle-index, v9 reservations and v9/v10 admission records.','Screen is explicitly bounded to 15 internal runtime/dispatch owner closures, not all Apollo classes.','Static eligibility is not a compiler result; prior complete failures were retained and not rerun.','No compiler, strict verifier, adapter, target loader, target code or client runtime was invoked.','Zero additions do not establish runtime behavior, dependency linkage or whole-client readiness.']))
 nofile=OWN/'evidence/no-candidate.json'
 save(nofile,dict(status='ZERO_ADDITION_KNOWN_FAILURES',screenedOwners=len(screen['ownerScreen']),staticEligibleOwners=[x['owner'] for x in eligible],historicalFailures=[dict(owner=f['owner'],report=f['report'],reportSha256=f['reportSha256'],targetStatus=f['targetStatus'],differenceFacts=f['differenceFacts']) for f in failures],targetCompiles=0,strictInvocations=0,reason='All statically eligible owners are already known complete strict mismatches. No new complete in-scope owner with a materially new source hypothesis passed the bounded screen.'))
 doc='''# Apollo runtime extensions v11 — bounded zero-addition result\n\n**Result: 0 ordinary, 0 adapted, 0 distinct additions.** This pass screened 15 complete owner closures in internal Apollo runtime/dispatch scope. API/common, accepted identities and available v9/v10 reservations were excluded. The v11-specific coordination reservation file/directory was absent, so the exact boundary is limited to the latest available sealed cycle-index, v9 reservation set and v9/v10 admission records; no active peer candidate tree was inspected.\n\nThree owners passed the bounded static reservation, source-availability and supported-metadata checks: `ForwardingRecipients`, `ApolloStatsManager`, and `ApolloVersionManager`. Each already has a saved complete strict failure: `ForwardingRecipients` has a `forEach(Consumer)` StackMapTable mismatch; `ApolloStatsManager` remains mismatched on `InnerClasses` order and frames after the saved source-only declaration reorder; `ApolloVersionManager`'s complete owner has ordering, instruction/local and frame differences. The exact prior compact reports and their hashes are in `evidence/historical-failures.json`; they were read, not replayed. No new source hypothesis justified another compile.\n\nOther screened owners were either reserved or blocked by unsupported original type-annotation metadata, including EventBus. No nested class was harvested independently. The screened CFR 0.152 source bytes and static original class closures are archived with complete member hashes and checked readback in `evidence/screened-sources.zip` and `evidence/static-original-closures.zip`. **Verifier identity preflight is blocked:** the current verifier SHA-256 is `89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87`, which differs from the previously sealed `cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`. It was not invoked. Historical reports are only cited as saved evidence.\n\nThe accepted manifest is explicitly empty. Target compiles: 0/3; strict verifier invocations: 0; adaptation: 0; target loading/execution: 0. This bounded result does not establish runtime behavior, linkage, source-text identity, JVM verification or whole-client readiness. Full machine result: `result.json`; selection and rationale: `selection.json`; screen and detailed blockers: `evidence/screen.json`; no-candidate gate: `evidence/no-candidate.json`.\n\nOriginal archive SHA-256: `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`. Previously sealed verifier SHA-256: `cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`; current observed file SHA-256: `89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87`.\n'''
 docpath=ROOT/'fabric-mod/docs/deobfuscation/roundtrip/apollo-runtime-extensions-v11.md'
 assert not docpath.exists();docpath.parent.mkdir(parents=True,exist_ok=True);docpath.write_text(doc,encoding='utf-8',newline='\n')
 (OWN/'RESULT.md').write_text(doc.replace('Full machine result:', 'Full machine result:'),encoding='utf-8',newline='\n')
 # Hash every protected external input after use and require exact equality with its observation.
 before=json.loads((OWN/'evidence/protected-before.json').read_text(encoding='utf-8'))
 after=[]
 for x in before:
  p=ROOT/x['path'];b=p.read_bytes();h=sha(b);after.append(dict(path=x['path'],role=x['role'],sha256=h,bytes=len(b),observedAtUtc=now(),unchanged=(h==x['sha256'] and len(b)==x['bytes'])))
 assert all(x['unchanged'] for x in after)
 save(OWN/'protected-hashes.json',dict(schema='apollo-runtime-extensions-v11-protected-hashes-v1',allUnchanged=True,inputs=[dict(before=x,after=next(y for y in after if y['path']==x['path'])) for x in before]))
 # Verify archive member contents and hash bindings before the terminal inventory.
 archive_checks=[]
 for path in [OWN/'evidence/screened-sources.zip',OWN/'evidence/static-original-closures.zip']:
  with zipfile.ZipFile(path) as z:
   assert len(z.namelist())==len(set(z.namelist()))
   members=[dict(entry=n,sha256=sha(z.read(n)),bytes=len(z.read(n))) for n in sorted(z.namelist())]
  archive_checks.append(dict(path=rel(path),sha256=sha(path.read_bytes()),members=members,completeReadback=True))
 save(OWN/'evidence/terminal-validation.json',dict(status='PASS_ZERO_ADDITION_WITH_VERIFIER_IDENTITY_BLOCKER',protectedInputs=len(before),allProtectedInputsUnchanged=True,screenedOwners=len(screen['ownerScreen']),eligibleOwners=len(eligible),knownCompleteFailures=len(failures),targetCompiles=0,strictInvocations=0,adapters=0,acceptedEntries=[],archiveReadbacks=archive_checks,originalArchiveSha256=sha(archive.read_bytes()),previouslySealedOracleSha256=historical_oracle_sha,currentlyObservedOracleSha256=observed_oracle_sha,oracleInvoked=False,noPriorFailureReplayed=True))
 # Inventory every durable owned file and the matching note; inventory excludes itself.
 files=[]
 for p in sorted(OWN.rglob('*')):
  if p.is_file() and p.name!='inventory.json':
   b=p.read_bytes();files.append(dict(path=rel(p),bytes=len(b),sha256=sha(b)))
 b=docpath.read_bytes();files.append(dict(path=rel(docpath),bytes=len(b),sha256=sha(b)))
 save(OWN/'inventory.json',dict(schema='apollo-runtime-extensions-v11-inventory-v1',createdAtUtc=now(),fileCount=len(files),files=files))
 inv=OWN/'inventory.json';print(json.dumps(dict(result='ZERO_ADDITION_KNOWN_FAILURES',durableFiles=len(files),inventorySha256=sha(inv.read_bytes()),protectedInputs=len(before),knownFailures=len(failures)),indent=2))
def compile_run():
 selection=json.loads((OWN/'selection.json').read_text());assert selection['sourceUnits']
 pin(ORACLE,'frozen unchanged strict verifier source');assert sha(ORACLE.read_bytes())=='cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'
 archive=ROOT/'lunar-original.jar';dependencies={};units=selection['sourceUnits'];chosen={n for u in units for n in u['expectedEntries']}
 # Build exact original archive declaration view from referenced original type descriptors; selected classes are excluded.
 refs=set()
 for u in units:
  text=(ROOT/u['source']).read_text(encoding='utf-8')
  refs.update(re.findall(r'\b(?:Event|ApolloListener|Listen)\b',text))
 depnames=[]
 if 'Event' in refs: depnames.append('com/lunarclient/apollo/event/Event.class')
 with zipfile.ZipFile(archive) as z:
  names=z.namelist()
  for n in depnames:
   assert n not in chosen and names.count(n)==1 and not any(x.startswith('META-INF/versions/') and x.endswith('/'+n) for x in names);dependencies[n]=z.read(n)
 view=checkedzip(OWN/'dependencies/genuine-declarations.zip',dependencies);save(OWN/'evidence/declaration-view.json',dict(archive=view,orderedClasspath=[view['path']],donors=[dict(archive='lunar-original.jar',archiveSha256=sha(archive.read_bytes()),entry=n,sha256=sha(b)) for n,b in sorted(dependencies.items())],selectedImplementationExcluded=True,noStubs=True))
 for p in [J8/'release',J8/'lib/tools.jar',J8/'jre/lib/rt.jar',J8/'bin/javac.exe',J8/'bin/javap.exe',J21/'release',J21/'lib/modules',J21/'bin/java.exe']:
  pin(p,'real compiler/verifier context','before-native-measurement')
 for home in [J8,J21]:
  for suffix in ['bin/jli.dll','bin/server/jvm.dll','jre/bin/java.dll','jre/bin/server/jvm.dll','jre/bin/verify.dll','jre/bin/zip.dll']:
   p=home/suffix
   if p.is_file():pin(p,'native compiler/verifier library','before-native-measurement')
 for p in sorted((J8/'jre/lib/ext').glob('*.jar')):pin(p,'JDK default extension','before-native-measurement')
 env=OWN/'evidence/environment';run('javac-version',J8/'bin/javac.exe',['-version'],env);run('java-version',J21/'bin/java.exe',['-version'],env)
 out=BUILD/'raw';out.mkdir(parents=True);empty=BUILD/'empty-sourcepath';empty.mkdir()
 args=['-J-Xmx512m','-source','8','-target','8','-proc:none','-implicit:none','-encoding','UTF-8','-g:none','-sourcepath',empty,'-classpath',OWN/'dependencies/genuine-declarations.zip','-d',out,*[ROOT/u['source'] for u in units]]
 trial=OWN/'evidence/hypothesis-1';cmd=run('javac',J8/'bin/javac.exe',args,trial)
 emitted={p.relative_to(out).as_posix():p.read_bytes() for p in out.rglob('*.class')};archiveout=checkedzip(trial/'emitted-classes.zip',emitted)
 exp={n for u in units for n in u['expectedEntries']};assert set(emitted)<=exp
 report=BUILD/'raw-strict.json';strict=run('strict-raw',J21/'bin/java.exe',['-Xmx512m','-Djava.io.tmpdir='+str(BUILD),ORACLE,'--original',archive,'--recompiled',out,'--output',report],trial)
 rawreport=json.loads(report.read_text()) if report.exists() else None
 if report.exists():
  b=report.read_bytes();(trial/'strict-raw.full.json.gz').write_bytes(__import__('gzip').compress(b,mtime=0));assert __import__('gzip').decompress((trial/'strict-raw.full.json.gz').read_bytes())==b
 save(trial/'trial.json',dict(compiler=cmd,strict=strict,expectedEntries=sorted(exp),emittedEntries=sorted(emitted),missing=sorted(exp-set(emitted)),extra=sorted(set(emitted)-exp),archive=archiveout,reportSummary={k:(rawreport or {}).get(k) for k in ['selected','matched','mismatched','unresolved','selected_scope_matches']}))
 print(json.dumps(dict(compiler=cmd['exit'],strict=strict['exit'],emitted=sorted(emitted),summary=(rawreport or {}).get('results')),indent=2))
if __name__=='__main__':
 action=sys.argv[1] if len(sys.argv)>1 else 'screen'
 {'screen':screen,'prepare':prepare,'compile':compile_run,'finish':finish}[action]()
