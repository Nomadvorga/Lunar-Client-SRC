. (Join-Path $PSScriptRoot 'common.ps1')
$inventory=Join-Path $scope 'inventory.json'
if(Test-Path $inventory){throw 'Already sealed'}
$doc=Join-Path $root 'fabric-mod/docs/deobfuscation/roundtrip/events-payload-v8.md'
if(Test-Path $doc){throw 'Matching NEW document already exists'}
Copy-Item -LiteralPath (Join-Path $scope 'RESULT.md') -Destination $doc
if((Hash $doc) -ne (Hash (Join-Path $scope 'RESULT.md'))){throw 'Matching document differs'}
$beforeFiles=@('protected-before.json','sealed-input-before.json','additional-before.json','more-before.json','compiler-dependency-before.json','tool-source-before.json','compiler-dependency-resume-before.json','tool-source-resume-before.json','bridge-node-before.json','extra-dependencies-before.json','closure-correction-before.json','bridge-node-before-v2.json')
$observations=@()
foreach($n in $beforeFiles){$p=Join-Path $evidence $n;if(-not(Test-Path $p)){throw "Missing before receipt $n"};$v=Get-Content $p -Raw|ConvertFrom-Json;$items=if($v.PSObject.Properties.Name -contains 'entries'){@($v.entries)}else{@($v)}
 foreach($row in $items){
  if(-not $row.path -or -not $row.sha256){throw 'Malformed before pin'}
  $full=if([IO.Path]::IsPathRooted($row.path)) {[IO.Path]::GetFullPath($row.path)} else {[IO.Path]::GetFullPath((Join-Path $root $row.path))}
  if($full.StartsWith($scope+'\',[StringComparison]::OrdinalIgnoreCase) -or $full.StartsWith($build+'\',[StringComparison]::OrdinalIgnoreCase)){continue}
  $observations+=@{path=Rel $full;resolvedPath=(Resolve-Path -LiteralPath $full).Path;beforeSha256=$row.sha256;beforeObservedUtc=$row.observedAtUtc;beforeRole=$row.role;receipt=Rel $p;receiptSha256=Hash $p}
 }
}
$groups=[Collections.Generic.Dictionary[string,object]]::new([StringComparer]::OrdinalIgnoreCase)
foreach($row in $observations){$key=[IO.Path]::GetFullPath($row.resolvedPath).TrimEnd('\');if(-not $groups.ContainsKey($key)){$groups[$key]=@()};$groups[$key]+=$row}
$protected=@()
foreach($key in @($groups.Keys|Sort-Object)){
 $obs=@($groups[$key]);$expected=@($obs.beforeSha256|Sort-Object -Unique);if($expected.Count -ne 1){throw 'Conflicting SHA expectations for same resolved Windows path'}
 $h=Hash $key;if($h -ne $expected[0]){throw "Protected input changed: $key"}
 $protected+=@{path=Rel $key;resolvedPath=$key;aliases=@($obs.path|Sort-Object -Unique);beforeSha256=$expected[0];afterSha256=$h;afterObservedUtc=[DateTimeOffset]::UtcNow.ToString('o');unchanged=$true;beforeObservations=$obs;timingQualification=if($key.EndsWith('cycle-v8-coordination\README.md',[StringComparison]::OrdinalIgnoreCase)){'Required first full orientation read preceded first hash pin. Genuine before/after for subsequent substantive work only.'}else{'Genuine saved observation before consuming the file for the declared substantive role; no retrospective execution guarantee.'}}
}
$currentOnly=@();foreach($p in @((Get-Process -Id $PID).Path,(Join-Path $PSHOME 'pwsh.dll'))){if(Test-Path $p){$currentOnly+=@{path=$p.Replace('\','/');resolvedPath=(Resolve-Path $p).Path;sha256=Hash $p;observedUtc=[DateTimeOffset]::UtcNow.ToString('o');classification='CURRENT_ONLY_HOST_OBSERVATION';qualification='Initial PowerShell host already running before this observation. Per-child command receipts independently pin executables before their recorded starts.'}}}
Save (Join-Path $scope 'protected-hashes.json') @{schema='events-payload-v8-protected-input-pairs-v1';taskDate='2026-11-30';uniqueResolvedProtectedWindowsPaths=$protected.Count;beforeObservationCount=$observations.Count;entries=$protected;afterOnlyObservations=$currentOnly;allProtectedUnchanged=$true;conflictingAliasExpectations=@();originalSha256=Hash $jar;oracleSha256=Hash (Join-Path $root 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java');baselineIndexSha256=Hash (Join-Path $root 'decompiled/roundtrip-candidates/cycle-index-v7/class-index.json');rawJdkCompilerSourceInputsPreserved=$true}
$invocations=@()
foreach($c in @(Get-ChildItem -LiteralPath $evidence -File -Filter '*-command.json'|Sort-Object Name)){
 $stem=$c.Name.Substring(0,$c.Name.Length-13);$rp=Join-Path $evidence ($stem+'-result.json');if(-not(Test-Path $rp)){throw 'Unfinished child process receipt'}
 $cmd=Get-Content $c.FullName -Raw|ConvertFrom-Json;$res=Get-Content $rp -Raw|ConvertFrom-Json
 if($res.stdoutSha256 -ne (Hash (Join-Path $evidence ($stem+'-stdout.log'))) -or $res.stderrSha256 -ne (Hash (Join-Path $evidence ($stem+'-stderr.log')))){throw 'Child streams drifted'}
 $invocations+=@{name=$stem;command=Rel $c.FullName;commandSha256=Hash $c.FullName;executable=$cmd.executable;executableSha256=$cmd.executableSha256;arguments=$cmd.arguments;startedUtc=$cmd.startedUtc;result=Rel $rp;resultSha256=Hash $rp;numericExit=$res.exitCode;finishedUtc=$res.finishedUtc}
}
if($invocations.Count -ne 46){throw 'Unexpected child invocation count'}
Save (Join-Path $evidence 'invocations.json') @{childInvocationCount=$invocations.Count;actualTargetCompilerInvocations=4;materialTargetHypotheses=3;optionalRegisteredSubsetInvocations=1;entries=$invocations;sealing='Terminal seal runs synchronously in the existing PowerShell host; it launches no child and has no post-inventory writer.'}
$result=Get-Content (Join-Path $scope 'RESULT.json') -Raw|ConvertFrom-Json
if($result.newOrdinaryClassCount -ne 0 -or $result.newAdaptedClassCount -ne 0 -or $result.newAcceptedSourceUnitCount -ne 0 -or $result.acceptedEntries.Count -ne 0){throw 'Failure handoff must not promote classes'}
$forbidden=@(Get-ChildItem -LiteralPath $scope -Recurse -Force -File|Where-Object Extension -eq '.class');if($forbidden.Count){throw 'Loose durable classfiles'}
$bridge=Get-Content (Join-Path $evidence 'source-bridge-v2-stdout.log') -Raw|ConvertFrom-Json
if($bridge.changedUnits -ne 1 -or $bridge.identifierEdits -ne 1){throw 'Bridge count text differs'}
Save (Join-Path $evidence 'terminal-checks.json') @{checkedUtc=[DateTimeOffset]::UtcNow.ToString('o');localDate=(Get-Date -Format o);utcDate=[DateTimeOffset]::UtcNow.ToString('o');newOrdinary=0;newAdapted=0;newAcceptedSourceUnits=0;distinctAttemptedSourceUnits=43;distinctAttemptedOriginalClasses=57;ordinaryBatchCreated=$false;matchingDocumentSha256=Hash $doc;resultMarkdownSha256=Hash (Join-Path $scope 'RESULT.md');allProtectedUnchanged=$true;uniqueProtectedPaths=$protected.Count;childInvocationCount=46;wholeSelectedGateRemainsFailed=$true;acceptedEntries=@();allBackgroundProcessesStartedByAgent=0;allInvokedChildrenFinished=$true;backgroundMutationsRemain=$false;sealCommand='In existing host: . common.ps1; . seal.ps1';postInventoryPolicy='Read-only coverage and SHA verification, stdout only; no file writes after inventory.'}
$files=@(Get-ChildItem -LiteralPath $scope -Recurse -Force -File|Where-Object {$_.FullName -ne $inventory})+@(Get-Item -LiteralPath $doc)
$rows=@();$seen=[Collections.Generic.Dictionary[string,string]]::new([StringComparer]::OrdinalIgnoreCase)
foreach($f in @($files|Sort-Object FullName)){$relative=Rel $f.FullName;$h=Hash $f.FullName;if($seen.ContainsKey($relative)){if($seen[$relative] -ne $h){throw 'Conflicting inventory alias'};throw 'Duplicate inventory path'};$seen[$relative]=$h;$rows+=@{path=$relative;sha256=$h;bytes=$f.Length;classification='durable-owned-artifact'}}
Save $inventory @{schema='events-payload-v8-terminal-durable-inventory-v1';createdUtc=[DateTimeOffset]::UtcNow.ToString('o');ownedScope=Rel $scope;matchingDocument=Rel $doc;excludesOnly=Rel $inventory;fileCount=$rows.Count;files=$rows;newOrdinary=0;newAdapted=0;newAcceptedSourceUnits=0;backgroundMutationsRemain=$false}
# No writes below this point.
$readback=Get-Content -LiteralPath $inventory -Raw|ConvertFrom-Json
foreach($row in $readback.files){if((Hash (Join-Path $root $row.path)) -ne $row.sha256){throw 'Terminal inventory hash readback'}}
$actual=@(Get-ChildItem -LiteralPath $scope -Recurse -Force -File|Where-Object {$_.FullName -ne $inventory}|ForEach-Object {Rel $_.FullName})+@(Rel $doc)
if((@($actual|Sort-Object) -join "`n") -cne (@($readback.files.path|Sort-Object) -join "`n")){throw 'Terminal inventory coverage readback'}
if($actual.Count -ne $readback.fileCount){throw 'Terminal inventory count'}
[ordered]@{terminalInventory=Rel $inventory;terminalInventorySha256=Hash $inventory;durableOwnedFileCount=$readback.fileCount;newOrdinary=0;newAdapted=0;newAcceptedSourceUnits=0;distinctAttemptedSourceUnits=43;distinctAttemptedOriginalClasses=57;allProtectedUnchanged=$true;protectedPathCount=$protected.Count;allInventoryHashesAndCoverageVerified=$true;backgroundMutationsRemain=$false}|ConvertTo-Json -Depth 5
