param([switch]$ResumeFromSavedArchives)
. (Join-Path $PSScriptRoot 'common.ps1')
if(Test-Path (Join-Path $scope 'RESULT.md')){throw 'Finalization already started'}
$audit=Get-Content (Join-Path $evidence 'saved-byte-audit.json') -Raw|ConvertFrom-Json
if($audit.status -ne 'PASS' -or $audit.newAdapted -ne 46 -or $audit.completeSourceUnits -ne 36){throw 'Saved-byte audit not passing'}
$strict=Get-Content (Join-Path $evidence '03-frames-strict.json') -Raw|ConvertFrom-Json
$physical=Get-Content (Join-Path $evidence '03-frames-bytecode.json') -Raw|ConvertFrom-Json
$selection=Get-Content (Join-Path $evidence 'selection.json') -Raw|ConvertFrom-Json
if($ResumeFromSavedArchives){
 $resume=Get-Content (Join-Path $evidence 'finalization-recovery-before.json') -Raw|ConvertFrom-Json
 foreach($f in $resume.files){if((Hash (Join-Path $root $f.path)) -ne $f.sha256){throw 'Recovery boundary artifact drift'}}
 if((Get-Content (Join-Path $evidence 'finalization-run-result.json') -Raw|ConvertFrom-Json).exitCode -ne 1){throw 'Expected preserved first finalization failure'}
 $archives=@(Get-Content (Join-Path $evidence 'archives.json') -Raw|ConvertFrom-Json)
 foreach($a in $archives){if((Hash (Join-Path $root $a.path)) -ne $a.sha256){throw 'Saved archive drift'}}
 $commands=@(Get-Content (Join-Path $evidence 'invocations.json') -Raw|ConvertFrom-Json)
 foreach($c in $commands){if((Hash (Join-Path $root $c.commandPath)) -ne $c.commandSha256 -or (Hash (Join-Path $root $c.resultPath)) -ne $c.resultSha256){throw 'Saved invocation drift'}}
}else{
Archive $tools (Join-Path $evidence 'compiled-offline-tools.zip')
# Complete lossless archive read-back, including compiler lookup and every failed scope.
$archives=@()
foreach($file in @(Get-ChildItem -LiteralPath $evidence -Filter '*.zip' -File|Sort-Object Name)){
 $z=[IO.Compression.ZipFile]::OpenRead($file.FullName)
 try{
  $seen=[Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal);$rows=@()
  foreach($entry in $z.Entries){if(-not $seen.Add($entry.FullName) -or $entry.FullName -match '(^/|\\|(^|/)\.\.(/|$)|^[A-Za-z]:)'){throw 'Unsafe/duplicate archive entry'};$stream=$entry.Open();try{$digest=(Get-FileHash -InputStream $stream -Algorithm SHA256).Hash.ToLowerInvariant()}finally{$stream.Dispose()};$rows+=@{entry=$entry.FullName;sha256=$digest;bytes=$entry.Length}}
  $receipt="$($file.FullName).entries.json"
  if(Test-Path $receipt){$saved=Get-Content $receipt -Raw|ConvertFrom-Json;if($saved.sha256 -ne (Hash $file.FullName) -or $saved.entries.Count -ne $rows.Count){throw 'Archive receipt count/hash'};$lookup=[Collections.Generic.Dictionary[string,object]]::new([StringComparer]::Ordinal);foreach($r in $saved.entries){if(-not $lookup.TryAdd($r.entry,$r)){throw 'Duplicate receipt entry'}};foreach($r in $rows){if(-not $lookup.ContainsKey($r.entry) -or $lookup[$r.entry].sha256 -ne $r.sha256 -or $lookup[$r.entry].bytes -ne $r.bytes){throw 'Archive receipt mismatch'}}}
  $archives+=@{path=Rel $file.FullName;sha256=Hash $file.FullName;entries=$rows;completeReadback=$true}
 }finally{$z.Dispose()}
}
Save (Join-Path $evidence 'archives.json') $archives
$commands=@()
foreach($f in @(Get-ChildItem -LiteralPath $evidence -Filter '*-command.json' -File|Sort-Object Name)){
 $name=$f.BaseName -replace '-command$','';$result=Join-Path $evidence "$name-result.json"
 if(-not (Test-Path $result)){throw 'Missing invocation exit receipt'}
 $exitReceipt=Get-Content $result -Raw|ConvertFrom-Json
 foreach($stream in @('stdout','stderr')){$log=Join-Path $evidence "$name-$stream.log";if((Hash $log) -ne $exitReceipt."${stream}Sha256"){throw 'Invocation log hash mismatch'}}
 $commands+=@{name=$name;commandPath=Rel $f.FullName;commandSha256=Hash $f.FullName;command=Get-Content $f.FullName -Raw|ConvertFrom-Json;resultPath=Rel $result;resultSha256=Hash $result;result=Get-Content $result -Raw|ConvertFrom-Json}
}
Save (Join-Path $evidence 'invocations.json') $commands
}
Save (Join-Path $evidence 'workflow-invocations.json') @{shell='Client native Windows pwsh shell; all experiment child invocations run synchronously through owned common.ps1 Run wrapper';completedCommands=@("& '$scope/setup.ps1'","& '$scope/select.ps1'; if(`$?){& '$scope/trial.ps1' -Stage 01}","& '$scope/prepare-02.ps1'; if(`$?){& '$scope/trial.ps1' -Stage 02 -Selection '$scope/02-owners.txt'}","& '$scope/adapt.ps1' -Stage 02 -BuildFrameTool","& '$scope/source-receipt.ps1'; if(`$?){& '$scope/trial.ps1' -Stage 03 -Selection '$scope/02-owners.txt'}; if(`$?){& '$scope/adapt.ps1' -Stage 03}","& '$scope/run-audit.ps1'");targetCompilerInvocations=3;optionalFourthUsed=$false;allCompleted=$true;childCommandsAndNumericalExitCodes='evidence/invocations.json';wrapperFailureCount=1;finalizationFailure='evidence/finalization-run-result.json';resumeBoundary='evidence/finalization-recovery-before.json';nonfatalInspectionFailure='Initial shell inspection asked for absent v6 metadata-exclusions.json; later client read asked for nonexistent parent README.md. Both disclosed; no target run repeated.';noGitCommands=$true;noDownloads=$true;noDelegation=$true;noTargetClassExecution=$true}
Save (Join-Path $evidence 'finalization-inspections.json') @{readOnly=$true;targetTrialsRepeated=$false;recoveryInspection=@{operation='Client read tool';path='decompiled/roundtrip-candidates/README.md';result='File not found';resolution='Located and read the actual cycle-v7-coordination/README.md using client glob and read tools';scopeEffect='None; no file was created at the missing path'};notes='This later inspection is additional to the earlier absent v6 metadata-exclusions.json read already disclosed in carry-no-replay.json.'}
$entries=@()
foreach($r in $strict.results){
 $unit=@($audit.closures|Where-Object{$r.entry -in $_.emittedEntries})
 if($unit.Count -ne 1){throw 'Ambiguous class ownership'}
 $chain=@()
 foreach($stage in @('03-raw','03-types','03-frames')){$row=@((Get-Content (Join-Path $evidence "$stage-emitted.json") -Raw|ConvertFrom-Json)|Where-Object entry -eq $r.entry);if($row.Count -ne 1){throw 'Stage association missing'};$chain+=@{stage=$stage;sha256=$row[0].sha256;archive=Rel (Join-Path $evidence "$stage-classes.zip");archiveSha256=Hash (Join-Path $evidence "$stage-classes.zip")}}
 $entries+=@{entry=$r.entry;pipeline='adapted';status='MATCH';originalSha256=$r.original_sha256;candidateSha256=$r.recompiled_sha256;source=$unit[0].source;sourceSha256=$unit[0].sourceSha256;sourceOwner=$unit[0].owner;sourceClosure=$unit[0].emittedEntries;wholeCompilerScopePassed=$true;compilerReceipt=Rel (Join-Path $evidence '03-compile-command.json');compilerReceiptSha256=Hash (Join-Path $evidence '03-compile-command.json');compilerExit=0;sourceInputReceipt=Rel (Join-Path $evidence '03-inputs.json');sourceInputReceiptSha256=Hash (Join-Path $evidence '03-inputs.json');classStages=$chain;strictReport=Rel (Join-Path $evidence '03-frames-strict-full.json');strictReportSha256=Hash (Join-Path $evidence '03-frames-strict-full.json')}
}
$manifest=Join-Path $scope 'accepted-adapted-entries.json'
Save $manifest @{schema='events-payload-v7-new-adapted-entries';baseline=@{ordinary=204;adapted=126;historicalHoldersExcluded=92;overlap=@()};ordinaryEntries=@();adaptedEntries=@($entries.entry);completeSourceUnits=36;individualMatchesFromIncompleteSourceUnits=0;entries=$entries;sourceClosures=$audit.closures;qualification='Complete emitted and original nested/synthetic ownership, passing third whole compiler scope, collision-only compiler namespace lookup, candidate inverse type normalization and uniform candidate-only compact dead-frame-local pruning. Strict structural equality only.'}
$latePaths=@('decompiled/roundtrip-candidates/cycle-index-v6/spec.py','decompiled/roundtrip-candidates/apollo-contracts-v6/verify-evidence.cjs','fabric-mod/docs/deobfuscation/roundtrip/apollo-contracts-v6.md'|ForEach-Object{Join-Path $root $_})
Save (Join-Path $evidence 'late-inspection-pins.json') @{timing='After-only inspection pins; these were inspected for locating the historical exact-holder list or read-only audit methodology, not protected before substantive work';files=@($latePaths|ForEach-Object{@{path=Rel $_;afterOnlySha256=Hash $_}})}
$protection=@();foreach($name in @('protected-before.json','selection-extra-before.json','frame-tool-before.json','audit-tool-before.json')){
 $before=Get-Content (Join-Path $evidence $name) -Raw|ConvertFrom-Json
 foreach($f in $before.files){$path=if([IO.Path]::IsPathRooted($f.path)){$f.path}else{Join-Path $root $f.path};$after=Hash $path;$protection+=@{path=$f.path;beforeSha256=$f.sha256;afterSha256=$after;unchanged=$after -eq $f.sha256;beforeReceipt=Rel (Join-Path $evidence $name);beforeCapturedUtc=$before.capturedUtc;timing=$before.timing;afterCapturedUtc=[DateTimeOffset]::UtcNow.ToString('o')}}
}
if(@($protection|Where-Object{-not $_.unchanged}).Count){throw 'Protected input changed'}
if((Hash (Join-Path $root 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java')) -ne 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'){throw 'Oracle changed'}
Save (Join-Path $scope 'protected-hashes.json') @{schema='events-payload-v7-protected-hashes';allProtectedUnchanged=$true;files=$protection;afterOnlyInspectionPins=Rel (Join-Path $evidence 'late-inspection-pins.json');initialTimingQualification='Initial coordination, v6 dispositions and two prospective source bodies were read before the first broad protection snapshot. All target selection, compiler, helper and transformation work followed the before pins. Later dependency/helper inputs have separately timed before receipts.'}
$buildRows=@(Get-ChildItem -LiteralPath $build -Recurse -File|Sort-Object FullName|ForEach-Object{@{path=Rel $_.FullName;sha256=Hash $_.FullName;bytes=$_.Length}})
Save (Join-Path $evidence 'ignored-build-inventory.json') @{files=$buildRows;note='Ignored transient build bytes; every emitted class and compiler namespace view is also retained in durable safe ZIPs. No background mutation or cleanup remains.'}
$result=[ordered]@{schema='events-payload-v7-result';status='PASS';newOrdinary=0;newAdapted=46;completeSourceUnits=36;emittedNestedClasses=10;individualMatchesFromIncompleteUnits=0;targetCompilerInvocations=3;optionalFourthUsed=$false;finalCompilerExit=0;finalStrict=@{selected=46;matched=46;mismatched=0;unresolved=0;originalMissing=0;exitCode=0;physicalMethods=142;equalFacts=1824};baseline=@{ordinary=204;adapted=126;total=330;historicalHoldersExcluded=92};acceptedEntries=@($entries.entry);acceptedManifest=Rel $manifest;acceptedManifestSha256=Hash $manifest;finalClassesZip=Rel (Join-Path $evidence '03-frames-classes.zip');finalClassesZipSha256=Hash (Join-Path $evidence '03-frames-classes.zip');allProtectedUnchanged=$true;childInvocations=$commands.Count;sourceSnapshots='Every actual compiler input byte bound to complete stage ZIPs';failedScopes=@(@{stage='01';sourceUnits=81;expectedOriginalClasses=107;compilerExit=1;emitted=0;qualification='Failed whole scope retained; 100 displayed /135 total errors; not recovered'});noBackgroundMutationsRemain=$true;noTargetClassExecution=$true}
Save (Join-Path $scope 'RESULT.json') $result
$stageRows=@('| Stage | Sources | Classes | Compiler exit | Strict exit | MATCH | MISMATCH | UNRESOLVED |','| --- | ---: | ---: | ---: | ---: | ---: | ---: | ---: |','| 01 new unchanged payload scope | 81 | 0 | 1 | not invoked | 0 | 0 | 0 |')
foreach($stage in @('02-raw','02-types','02-frames','03-raw','03-types','03-frames')){$r=Get-Content (Join-Path $evidence "$stage-strict.json") -Raw|ConvertFrom-Json;$e=Get-Content (Join-Path $evidence "$stage-strict-result.json") -Raw|ConvertFrom-Json;$compiler=if($stage.EndsWith('-raw')){'0'}else{'no compile'};$stageRows+="| $stage | 36 | 46 | $compiler | $($e.exitCode) | $($r.matched) | $($r.mismatched) | $($r.unresolved) |"}
$short=@($entries.entry|Sort-Object|ForEach-Object{$_.Substring($payload.Length+1)})
$summary=@'
# Seventh-cycle event payload recovery

November 29, 2026. Assignment 6 of exactly fifteen. **46 new adapted class identities,
zero new ordinary identities, and 36 complete Java source units**, including every
one of ten emitted nested classes. The final whole compiler scope exits 0; the
unchanged strict oracle returns **46 MATCH / 0 MISMATCH / 0 UNRESOLVED**, covering
142 physical methods and 1,824 equal strict facts. No individual match from an
incomplete source unit is promoted. No ordinary coordinator report is fabricated
or ordinary batch registered.

The frozen baseline remains **204 ordinary + 126 adapted = 330 identities**, with
92 historical metadata-restored option holders separately excluded. Exact full
330-class and 92-holder lists were checked, with zero overlap. Concurrent seventh
cycle work is not included in those counts. The 58 accepted v6 payload classes,
all 61 previously attempted v6 source units (including eight external-type failures),
old EventBus/result/registration helpers, input enums, reactive/settings framework
sources and feature implementations are excluded from new source recovery. Binary
dependencies in those areas are used only as genuine pinned lookup inputs.

## Actual compiler scopes and all emitted stages

STAGE_TABLE

Exactly three materially new target compiler hypotheses were used. The optional
fourth newly complete subset invocation is unused. No old compiler trial, strict
comparison, transformation or historical fixture suite was replayed.

The read-only original preflight covers 112 previously unattempted payload owners.
Six unsupported original metadata families receive no target compiler attempt.
The initial bounded selector admits complete supported sources up to 4,500
characters with direct non-JDK/non-Lombok type identities present in original
bytes, excluding parent owners that collide with source package names. This is
a dependency hypothesis, not a claim that direct presence guarantees javac ABI
closure. Its 81 complete unchanged source inputs correspond to 107 original
classes. Javac exits 1 and emits no class; its actual complete stderr displays
100 of 135 total errors. Collision prefixes and an enclosing/nested same-name
family defeat that full scope. All sources and the empty output ZIP remain saved.

The second source hypothesis excludes direct-type package collisions and the
same-name family, retaining 36 complete unchanged units. This real compilation
exits 0 and emits the exact 46 expected original owners. It starts with six strict
mismatches; candidate type normalization leaves those results unchanged. Uniform
candidate-only dead-local pruning resolves three class mismatches and leaves
three outer mismatches. Every intermediate emitted class is retained and compared.

The third hypothesis retains all 36 units and repairs exactly three sources.
Reversing their two static subclass declarations produces original ordered
InnerClasses/NestMembers facts through actual javac. In the position/rotation
family, replacing the final Float.compare(...) == 0 expression with an explicit
inequality early false return and final true return reproduces original equals
instructions 56-60: IFEQ, ICONST_0, IRETURN, ICONST_1, IRETURN. Existing method
bodies in the nested classes, fields, constructors, other comparisons and hashCode
remain unchanged. Full paired source snapshots, hashes and unlimited original/
candidate strict and physical witnesses are in evidence/03-source-changes.json.
Edited files use LF; exact earlier input bytes remain in each source snapshot ZIP.

## Genuine inputs and disclosed generic adaptations

The installed compiler/runtime is Eclipse Adoptium Temurin **17.0.19+10**. Actual
target options are --release 17 -proc:none -implicit:none -g:none -encoding UTF-8,
an empty source path and an explicit original-derived namespace view plus genuine
local Lombok **1.18.30**. Annotation processing is disabled. No stubs, fabricated
annotations, replacement originals, dependency downloads or other agents' source
edits supply missing dependencies. The passing closure is compile-complete only
against these declared genuine binary inputs, not a standalone rebuilt client.

The unchanged CompilationNamespaceView uses seven exact package-collision aliases,
zero visibility changes, and retains all **17,432** original classes. Its audit
records **404** typed mapping visits and forward/inverse canonical identity checks.
ASM **9.8** reserializes the entire compiler lookup; resources are intentionally
omitted. This is an adapted compiler pipeline even for selected classes that do
not reference renamed identities. The full lookup is saved as a safe ZIP, with
all entries read back and SHA-pinned.

Candidate inverse type stages process all 46 emitted classes per successful scope,
record zero inverse mapping visits and deterministic byte normalization of all
46 classfiles. All inverse/forward canonical identity checks pass. No synthetic
name or member repair is used. Name/member stages are explicitly not invoked,
because physical emitted member identities already agree.

The unchanged PruneDeadFrameLocals uses compact encoding uniformly on all candidates.
In the final stage, four classfiles change: **13 frames and 24 dead local slots**;
42 classfiles remain byte-identical. All 46 have successful raw non-StackMap byte
preservation and idempotence checks. It does not read original class bytes, import
frames, compute maxima/frames, strip metadata or load target classes. The saved-byte
audit independently parses both actual class stages and confirms the constant
pool, instructions, maxima, handlers and every non-StackMap attribute are unchanged.
Every no-op class stage is retained. The final strict gate accepts the complete scope.

## Proof artifacts, commands and checks

All actual child commands, executable hashes, arguments, working directories,
timestamps, stdout/stderr and numeric exits are in evidence/invocations.json and
their individual command/result receipts. Target compiler input lists and hashes
are in evidence/01-inputs.json through evidence/03-inputs.json. The actual wrapper
commands and no-replay boundaries are in evidence/workflow-invocations.json and
evidence/carry-no-replay.json. One finalization helper failed on a bare PowerShell
true token after completing archive checks and the invocation summary. Its exact
script, stdout/stderr and exit 1 remain saved. The corrected helper resumes from
those pinned completed artifacts; no compiler, oracle, transformation or archive
creation is repeated. No experiment wrapper or helper compilation failed.
An initial read-only inspection referenced a nonexistent v6 metadata-exclusions
file. A later orientation read referenced a nonexistent parent README before
locating the actual coordination README. Both missing-file diagnostics are
disclosed in carry-no-replay.json and evidence/finalization-inspections.json;
no experiment was replayed. The finalization helper invocation, source/interpreter
pins, stream logs and exit are separately recorded under evidence/finalization-run-*.

All seven candidate output archives (including the first empty failed output),
three complete source snapshots, full compiled offline-tool closure and compiler
lookup ZIP are indexed in evidence/archives.json with checked entry read-back.
All six nonempty strict reports retain their complete original-only inventories,
selected results, hashes, failures, errors and differences. Supplemental compact
reports explicitly omit only original-only name lists and retain their count;
their exact relationship to the complete report was independently checked.
All six physical bytecode exports are unabridged. Hash-pinned originals are used
only as inert inspection witnesses, never as candidate replacement code.

The new audit.cjs is an owned saved-byte reader, not a class transformation. Its
installed Node runtime is **v22.22.3**. It checks 276 emitted class observations,
92 independent frame-stage nonframe digests, all 153 actual source input bindings,
complete emitted owner sets, original/candidate/report hashes and all 36 final
closures. Six new negative controls reject omission of an authentic nested class,
mutated candidate bytes, source-hash substitution, nonframe mutation, baseline
identity promotion, and promotion of the actual failed first compiler scope.
They do not execute target classes or replay historical controls.

The new accepted-adapted-entries.json binds each exact class to its source hash,
complete source closure, passing compiler command/exit, source input receipt,
every raw/type/frame stage ZIP and the full strict report. RESULT.json is the
machine-exact summary. Every ignored transient build file is separately pinned
in evidence/ignored-build-inventory.json; all emitted classes also have durable
safe ZIP copies under evidence/. Source/tool/spec/JDK/dependency pins and actual
tool provenance remain explicit in the stage input and command artifacts.

Final selected class archive SHA-256: FINAL_ZIP_SHA.

## Exact new adapted identities

The following complete suffixes share this exact original internal-name prefix:

```text
PAYLOAD_PREFIX/
```

```text
ENTRY_LIST
```

## Qualifications and terminal protection

The source closure covers event payload contracts for protobuf Any unpacking,
option-change values, text Components, command parsing, position/rotation equality
and hashing, offsets/scale, and genuine bridge-object payload fields and mutations,
including complete nested event variants. It does not recover the referenced
reactive/settings framework, feature modules, game bridges, protobuf implementation
or rendering dependencies as source gains.

The failed 81-unit scope remains failed. Forty-five of its source units remain
outside the final 36-unit closure, with all originals and failed inputs preserved.
Other unselected larger, missing-type, parent-collision and metadata-only source
families remain explicit in evidence/selection.json. The first static direct-type
screen is deliberately not represented as a complete dependency resolver.

Strict structural equality does not establish source-text identity, JVM verification,
linking, target execution, runtime behavior, full helper behavior, event integration
or whole-client semantic parity. The compiler-only view, lookup originals and
compiled tool classes are not recovered source gains. No original code/frame/
metadata graft, constant-pool bypass, arbitrary metadata removal, visibility change,
weakened oracle, target class loading, delegation, download or Git command occurs.
Known unavailable historical JSONL streams remain unavailable and unreconstructed.

The original archive remains
6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441;
the unchanged oracle remains
cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991.
protected-hashes.json has exact before/after pairs for all claimed protected inputs
and allProtectedUnchanged=true. Initial orientation reads precede the first broad
snapshot and are explicitly qualified; later consumed dependency/audit inputs have
separately timed before pins. Auxiliary after-only inspection pins are labeled as
such and are not relabeled before protection.

The matching new Fabric document is
fabric-mod/docs/deobfuscation/roundtrip/events-payload-v7.md.
Terminal inventory.json includes every durable owned artifact, this result,
the new document and the adapted manifest, excluding only the inventory itself.
Its SHA-256 is returned separately after a full read-only coverage/hash check.
All work is synchronous and **no background mutations remain**.
'@
$summary=$summary.Replace('STAGE_TABLE',($stageRows-join "`n")).Replace('FINAL_ZIP_SHA',$result.finalClassesZipSha256).Replace('PAYLOAD_PREFIX',$payload).Replace('ENTRY_LIST',($short-join "`n"))
[IO.File]::WriteAllText((Join-Path $scope 'RESULT.md'),$summary+"`n",[Text.UTF8Encoding]::new($false))
$doc=Join-Path $root 'fabric-mod/docs/deobfuscation/roundtrip/events-payload-v7.md'
if(Test-Path $doc){throw 'Matching new document already exists'}
[IO.File]::WriteAllText($doc,$summary+"`n",[Text.UTF8Encoding]::new($false))
Write-Host "Finalized $($entries.Count) identities, childInvocations=$($commands.Count), archives=$($archives.Count)"
