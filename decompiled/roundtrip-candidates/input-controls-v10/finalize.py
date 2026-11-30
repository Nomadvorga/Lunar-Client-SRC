from support import *
from run import OWNERS,EXPECTED,ORIGINAL,VERIFIER,DEP

assert not (OWN/'inventory.json').exists(), 'Already sealed'
selection=json.loads((OWN/'selection.json').read_text())
report_path=EVID/'06-h1-raw-strict-full.json'
report=json.loads(report_path.read_text())
assert report['policy']=='resolved-class-structure-v1'
assert report['selected']==report['matched']==2
assert report['mismatched']==report['unresolved']==report['original_missing']==0
assert report['errors']==[]
assert sorted(r['entry'] for r in report['results'])==EXPECTED
assert all(r['status']=='MATCH' and not r['differences'] for r in report['results'])
assert report['original_only_count']==17430 and len(report['original_only'])==17430

# Validate every recorded command, streams, current input bytes, compiler scope and archive.
commands=[]
for p in sorted((EVID/'commands').glob('*.json')):
    row=json.loads(p.read_text())
    assert row['status']=='completed' and isinstance(row['exitCode'],int)
    assert row['exitCode']==0
    for key in ['stdout','stderr']:
        stream=row[key]
        data=(ROOT/stream['path']).read_bytes()
        assert len(data)==stream['bytes'] and sha(data)==stream['sha256']
    for item in row['inputs']:
        assert sha(pathlib.Path(item['resolvedPath']).read_bytes())==item['sha256']
    commands.append(dict(path=rel(p),sha256=sha(p.read_bytes()),label=row['label'],exitCode=row['exitCode'],role=row['role']))
assert len(commands)==10
write(EVID/'command-validation.json',dict(commands=commands,allStreamsAndInputsRechecked=True,
      targetCompiles=1,strictRuns=1,transformations=0,clientCodeExecuted=False))

all_outputs=archive(BUILD,OWN/'archives/all-build-outputs.zip')
raw=members(OWN/'archives/h1-all-emitted.jar')
assert sorted(r['entry'] for r in raw)==EXPECTED
raw_by={r['entry']:r for r in raw}
with zipfile.ZipFile(DEP) as z:
    dependencies=json.loads((EVID/'dependency-view.json').read_text())
    assert not set(z.namelist())&set(EXPECTED)
    with zipfile.ZipFile(ORIGINAL) as donor:
        for row in dependencies['entries']:
            data=z.read(row['entry'])
            assert data==donor.read(row['entry']) and sha(data)==row['sha256']

classes=[]
units=[]
stages=[]
for unit in selection['sourceUnits']:
    owner=unit['owner']; entry=owner+'.class'
    source=ROOT/unit['source']; compiler=ROOT/unit['compilerInput']
    assert source.read_bytes()==compiler.read_bytes()
    assert sha(source.read_bytes())==unit['sourceSha256']==unit['compilerInputSha256']
    match=next(r for r in report['results'] if r['entry']==entry)
    original=next(r for r in selection['originalClosures'] if r['entry']==entry)
    assert match['original_sha256']==original['originalSha256']
    assert match['recompiled_sha256']==raw_by[entry]['sha256']
    candidate=(BUILD/'h1-raw'/entry).read_bytes()
    assert sha(candidate)==match['recompiled_sha256']
    row=dict(entry=entry,pipeline='ordinary',sourceOwner=owner,originalSha256=original['originalSha256'],
             candidateSha256=match['recompiled_sha256'],sourceSha256=unit['sourceSha256'],
             sourcePath=unit['source'],compilerInputPath=unit['compilerInput'],compilerInputSha256=unit['compilerInputSha256'],
             archive=rel(OWN/'archives/h1-all-emitted.jar'),archiveSha256=sha((OWN/'archives/h1-all-emitted.jar').read_bytes()),
             member=entry,strictReport=rel(report_path),strictReportSha256=sha(report_path.read_bytes()),
             strictResultPointer='/results/'+str(report['results'].index(match)),completeSourceClosure=[entry],
             classification='unaltered javac emission; no adaptation')
    classes.append(row)
    units.append(dict(owner=owner,source=unit['source'],sourceSha256=unit['sourceSha256'],
          compilerInput=unit['compilerInput'],originalClosure=[entry],emittedClosure=[entry],acceptedClosure=[entry],
          complete=True,pipeline='ordinary',sourceChanges=[]))
    stages.append(dict(entry=entry,rawJavacSha256=row['candidateSha256'],finalSha256=row['candidateSha256'],
          archive=row['archive'],member=entry,strictStatus='MATCH',ordinaryByteIdentity=True,
          namespace='NOT_INVOKED',memberNames='NOT_INVOKED',capturedFields='NOT_INVOKED',frames='NOT_INVOKED'))
write(EVID/'source-unit-closures.json',dict(sourceUnits=units,completeUnits=2,partialUnits=0))
write(EVID/'accepted-stage-paths.json',dict(classes=stages,nativeAdaptationLinks=0,ordinaryByteIdentityLinks=2))

# All immutable input hashes are checked now; no claim of historical pre-read timing.
observations=[json.loads(line) for line in (EVID/'input-observations.jsonl').read_text().splitlines()]
protected={}
for row in observations:
    key=row['resolvedPath'].casefold()
    if key in protected:
        assert protected[key]['sha256']==row['sha256'], 'Conflicting prior pin: '+key
        protected[key]['observations'].append(dict(role=row['role'],timing=row['timing'],observedAtUtc=row['observedAtUtc']))
    else:
        protected[key]=dict(path=row['path'],resolvedPath=row['resolvedPath'],sha256=row['sha256'],bytes=row['bytes'],
          observations=[dict(role=row['role'],timing=row['timing'],observedAtUtc=row['observedAtUtc'])])
for item in protected.values():
    data=pathlib.Path(item['resolvedPath']).read_bytes()
    item.update(terminalSha256=sha(data),terminalBytes=len(data),terminalCheckedAtUtc=now(),unchanged=sha(data)==item['sha256'])
    assert item['unchanged']
assert sha(ORIGINAL.read_bytes())=='6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'
assert sha(VERIFIER.read_bytes())=='cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'

result=dict(schema='input-controls-v10-result-v1',status='TWO_NEW_COMPLETE_ORDINARY_CONTROL_UNITS_MATCH_PENDING_COORDINATOR_ADMISSION',
      baseline=dict(union=598,ordinary=286,adapted=312),new_ordinary=2,new_adapted=0,new_union=2,
      new_complete_source_units=2,partial_source_units=0,individual_only_source_units=0,
      strict=dict(selected=2,matched=2,mismatched=0,unresolved=0,original_missing=0,errors=0,exitCode=0,
                  policy='resolved-class-structure-v1',report=rel(report_path),sha256=sha(report_path.read_bytes())),
      hypotheses=dict(material=1,maximum=3,optionalSubset=0),commands=dict(recordedProofProcesses=len(commands),allExit0=True,
      targetCompiles=1,strictRuns=1,offlineOracleCompile=1,versionChecks=2,staticDisassemblies=5,transformations=0),
      dependencies=dict(entries=len(dependencies['entries']),archive=rel(DEP),sha256=sha(DEP.read_bytes()),targetsExcluded=True),
      archives=dict(raw=dict(path=rel(OWN/'archives/h1-all-emitted.jar'),sha256=sha((OWN/'archives/h1-all-emitted.jar').read_bytes()),members=len(raw)),
                    allBuild=dict(path=rel(OWN/'archives/all-build-outputs.zip'),sha256=sha((OWN/'archives/all-build-outputs.zip').read_bytes()),files=len(all_outputs))),
      protected=dict(uniquePaths=len(protected),observations=len(observations),allUnchanged=True),
      classes=classes,sourceUnits=units,wholeClientReadiness='UNKNOWN',targetClassesLoadedOrExecuted=False,
      limitations=['Structural equality only; no source-text, JVM verification, recursive runtime/dependency closure or behavior claim.',
                   'Initial orientation/source reads preceded pins. Python runtime pins are current-after-execution. JDK files were pinned before Java invocation.',
                   'Setup alias-check assertion exit 1 retained; no compiler was invoked in failed setup. Harness-only exploratory commands lack independent full stream/time capture.',
                   'Mouse synthetic-only wrapper flags are not naturally expressible by javac; deferred without new compiler trial or unsupported flag repair.'])

text=f'''# Input controls v10 result

**2 new ordinary identities, 0 adapted identities, 2 complete source units.**
The unchanged `resolved-class-structure-v1` comparison reports **2 MATCH / 0 MISMATCH /
0 UNRESOLVED / 0 original-missing / 0 errors**, exit 0. This proposal is relative to
the immutable **598** admitted identities (286 ordinary, 312 adapted); coordinator
admission remains separate. Whole-client readiness is unknown.

The exact new original entries are:

```
{EXPECTED[0]}
{EXPECTED[1]}
```

The GUI input interface declares mouse clicks/releases, mouse input, keyboard input,
scrolling, dimensions and small defaults. The Yes/No interface supplies its callback,
parent button identifier and title. Both complete CFR sources are unchanged. Every
original owner-prefix closure and emitted closure contains exactly its one class.
The lambda is an internal synthetic method, not a separate class or source unit.
`selection.json` precedes the target compile and records complete sources, closures,
hashes, dependencies and reservation exclusions. No accepted/pending identity is
recompiled or counted.

One material target hypothesis of at most three was used; no subset compile was
registered or run. Installed Temurin 17.0.19 javac used `-J-Xmx512m -proc:none
-implicit:none -g:none -encoding UTF-8 --release 17`, explicit empty sourcepath,
exact source filenames and a single exact-entry dependency JAR. Its **9** genuine,
unchanged original classes include the declared signature suppliers and recursive
superclass/interface headers. Selected implementations are excluded. No whole donor
JAR, invented stub, annotation replacement or downloaded dependency was used.
Compile-only dependencies contribute zero additions and do not establish runtime
closure.

The target compiler exited 0 and emitted the two expected classes. All raw bytes
are final ordinary endpoints. No namespace, member-name, captured-field or frame
adapter ran. Full strict JSON retains both rows, 17,430 original-only entries,
ignored facts and policy limitations. `evidence/accepted-stage-paths.json` and
`evidence/source-unit-closures.json` join source, compiler input, emission, archive
member and strict result without partial-owner promotion.

There are **10** durable proof subprocess receipts, all exit 0: two version checks,
one offline frozen-oracle compilation, five static javap inspections (including one
deferred owner), one target compile and one strict comparison. Exact executable,
argv, cwd, timestamps, input pins, removed Java environment overrides, full stdout,
stderr and actual exits are under `evidence/commands/`. All recorded streams and
inputs were read back. No completed compiler, oracle or adaptation was replayed.

The first setup wrapper exited 1 before any Java invocation: it applied class-case
alias policy to `META-INF/LICENSE.txt` and `META-INF/license.txt` resources. Its
traceback and rejected empty dependency archive remain retained. The corrected
setup confirms global exact-name uniqueness, class-case uniqueness and exact
selected ownership. This is not a target compiler failure. Early rg discovery
failed because rg is unavailable; exploratory harness calls and two setup wrappers
do not have independent complete stream/timestamp receipts. These retention limits
are explicit and do not substitute for the measured target evidence.

The deferred GLFW mouse owner has an Object-returning wrapper with original access
**0x1001 PUBLIC|SYNTHETIC**, lacking ACC_BRIDGE. An explicit Java declaration loses
synthetic status; natural covariance introduces ACC_BRIDGE. Existing audited tools
do not authorize this flag repair. Original static disassembly is retained, and
zero target trials/additions are claimed for that owner. Other annotation-bearing
input contracts remain deferred; the missing ichor declaration was not exhaustively
searched across local donors. See `evidence/deferred-frontier.json`.

`archives/h1-all-emitted.jar` preserves all 2 target classes, SHA-256
`{result['archives']['raw']['sha256']}`. `archives/all-build-outputs.zip` preserves
all {len(all_outputs)} build files, including every offline-tool and target class,
SHA-256 `{result['archives']['allBuild']['sha256']}`. Expanded member/length/hash
readback agrees with every source build byte. The rejected setup archive is also
retained. No failed target/compiler/strict stage exists to omit.

Protected observations cover **{len(observations)} observations / {len(protected)} unique paths**,
all unchanged at terminal checking. Initial orientation and selected source reads
precede initial owned pins; later observations are not retrospective historical
guarantees. Python executable/DLL pins are current-after-execution. Every installed
JDK file was pinned before the first Java process. Owned runner hashes are final
current snapshots, not independent before-execution attestations. The original JAR
remains `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`;
the frozen oracle remains
`cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`.

No Git, delegation, download, active-worker-tree scan, shared/historical edit,
target/client/native execution or runtime/Fabric modification occurred. Writes are
confined to the new input-controls-v10 candidate and uniquely named build scratch.
No background writes remain. `result.json`, `accepted-classes.json` and
`protected-hashes.json` precede terminal `inventory.json`, which includes every
durable owned file except itself. No artifact is written after the inventory.

Structural equality does not establish original source text/comments, JVM
verification, linkage, input delivery, runtime behavior, native parity, complete
client builds or whole-client equivalence.
'''

(OWN/'RESULT.md').write_text(text,encoding='utf-8')
write(OWN/'result.json',result)
write(OWN/'accepted-classes.json',dict(schema='input-controls-v10-proposed-accepted-classes-v1',
      status='PENDING_COORDINATOR_ADMISSION',baseline=598,new_ordinary=2,new_adapted=0,new_complete_source_units=2,
      policy='resolved-class-structure-v1',original_jar_sha256=sha(ORIGINAL.read_bytes()),oracle_source_sha256=sha(VERIFIER.read_bytes()),
      classes=classes,sourceUnits=units))
write(OWN/'protected-hashes.json',dict(schema='input-controls-v10-qualified-input-protection-v1',
      observations=len(observations),uniquePaths=len(protected),allUnchanged=True,
      timingQualification='Current terminal checks are not historical pre-read proof. Per-observation timing categories preserved.',
      ownedScriptsCurrentOnly=[dict(path=rel(p),sha256=sha(p.read_bytes()),bytes=p.stat().st_size)
                              for p in sorted(OWN.glob('*.py'))],files=sorted(protected.values(),key=lambda r:r['path'])))
inventory=[]
for p in sorted(OWN.rglob('*')):
    if p.is_file():
        data=p.read_bytes()
        inventory.append(dict(path=rel(p),bytes=len(data),sha256=sha(data)))
write(OWN/'inventory.json',dict(schema='input-controls-v10-terminal-inventory-v1',selfExcluded=True,
      terminal=True,backgroundWritesRemaining=False,files=inventory,fileCount=len(inventory)))
print(json.dumps(dict(newOrdinary=2,newAdapted=0,completeSourceUnits=2,proofCommands=len(commands),
      inventoryFiles=len(inventory),inventorySha256=sha((OWN/'inventory.json').read_bytes())),indent=2))
