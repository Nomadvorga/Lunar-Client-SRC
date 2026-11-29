. (Join-Path $PSScriptRoot 'common.ps1')
$destination=Join-Path $evidence 'preseal-checks.json'
if(Test-Path $destination){throw 'Preseal checks already saved; inspect existing receipt'}
$checks=[Collections.Generic.List[string]]::new()
try{
 $result=Get-Content (Join-Path $scope 'RESULT.json') -Raw|ConvertFrom-Json
 $manifest=Get-Content (Join-Path $scope 'accepted-adapted-entries.json') -Raw|ConvertFrom-Json
 $strict=Get-Content (Join-Path $evidence '03-frames-strict-full.json') -Raw|ConvertFrom-Json
 $audit=Get-Content (Join-Path $evidence 'saved-byte-audit.json') -Raw|ConvertFrom-Json
 if($result.status -ne 'PASS' -or $result.newOrdinary -ne 0 -or $result.newAdapted -ne 46 -or $result.completeSourceUnits -ne 36 -or $manifest.ordinaryEntries.Count -ne 0 -or $manifest.entries.Count -ne 46 -or $manifest.sourceClosures.Count -ne 36){throw 'Final count disagreement'}
 if($strict.selected -ne 46 -or $strict.matched -ne 46 -or $strict.mismatched -ne 0 -or $strict.unresolved -ne 0 -or $strict.original_missing -ne 0 -or @($strict.errors).Count -ne 0 -or $audit.status -ne 'PASS'){throw 'Final saved strict/audit disagreement'}
 $checks.Add('All result/manifest/audit/strict counts and complete-source qualifiers agree')
 $entries=[Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
 foreach($row in $manifest.entries){
  if(-not $entries.Add($row.entry) -or $row.status -ne 'MATCH' -or $row.pipeline -ne 'adapted' -or $row.compilerExit -ne 0 -or -not $row.wholeCompilerScopePassed){throw 'Manifest duplicate or invalid qualification'}
  if((Hash (Join-Path $root $row.source)) -ne $row.sourceSha256){throw 'Accepted source drift'}
  $witness=@($strict.results|Where-Object entry -eq $row.entry)
  if($witness.Count -ne 1 -or $witness[0].status -ne 'MATCH' -or $witness[0].original_sha256 -ne $row.originalSha256 -or $witness[0].recompiled_sha256 -ne $row.candidateSha256){throw 'Manifest strict hash mismatch'}
 }
 if(@($manifest.entries|Where-Object {$_.entry.Contains('$')}).Count -ne 10){throw 'Nested count mismatch'}
 $checks.Add('Every accepted source byte and final class/report hash association agrees; all ten nested classes retained')
 $doc=Join-Path $root 'fabric-mod/docs/deobfuscation/roundtrip/events-payload-v7.md'
 $resultPath=Join-Path $scope 'RESULT.md'
 if((Hash $doc) -ne (Hash $resultPath)){throw 'Matching document differs'}
 $text=Get-Content $resultPath -Raw
 $block=[regex]::Match($text,'(?s)## Exact new adapted identities.*?```text\r?\n([^`]+)```.*?```text\r?\n([^`]+)```')
 if(-not $block.Success -or $block.Groups[1].Value.Trim() -ne "$payload/"){throw 'Document identity prefix mismatch'}
 $documentEntries=@($block.Groups[2].Value.Trim() -split '\r?\n'|ForEach-Object{"$payload/$_"}|Sort-Object)
 if(($documentEntries -join "`n") -ne ((@($manifest.entries.entry)|Sort-Object) -join "`n")){throw 'Document exact identity list mismatch'}
 $checks.Add('Both documents are byte-identical and list the exact 46 manifest identities')
 $first=Get-Content (Join-Path $evidence 'finalization-run-result.json') -Raw|ConvertFrom-Json
 $resume=Get-Content (Join-Path $evidence 'finalization-run-resume-result.json') -Raw|ConvertFrom-Json
 if($first.exitCode -ne 1 -or $resume.exitCode -ne 0){throw 'Finalization failure/recovery qualification mismatch'}
 foreach($name in @('finalization-run','finalization-run-resume')){$receipt=Get-Content (Join-Path $evidence "$name-result.json") -Raw|ConvertFrom-Json;foreach($stream in @('stdout','stderr')){if((Hash (Join-Path $evidence "$name-$stream.log")) -ne $receipt."${stream}Sha256"){throw 'Finalization stream drift'}}}
 $checks.Add('Failed finalizer and successful resume have preserved stream hashes and exact exits; no experiment replay')
 $protected=Get-Content (Join-Path $scope 'protected-hashes.json') -Raw|ConvertFrom-Json
 if(-not $protected.allProtectedUnchanged -or @($protected.files|Where-Object {-not $_.unchanged -or $_.beforeSha256 -ne $_.afterSha256}).Count){throw 'Protected report mismatch'}
 $checks.Add('Protected before/after pairs all agree; terminal seal separately rechecks actual bytes')
 Save $destination @{status='PASS';invocation="& '$scope/preseal.ps1'";scriptSha256=Hash $PSCommandPath;completedUtc=[DateTimeOffset]::UtcNow.ToString('o');checks=$checks.ToArray();newOrdinary=0;newAdapted=46;completeSourceUnits=36;emittedNestedClasses=10;protectedPairs=$protected.files.Count;allChecksReadSavedBytesOnly=$true;noCompilerOracleTransformationOrAuditReplay=$true;noTargetExecution=$true;noBackgroundMutationsRemain=$true;resultSha256=Hash $resultPath;matchingDocumentSha256=Hash $doc;sealScriptSha256=Hash (Join-Path $scope 'seal.ps1')}
 Write-Host "Preseal PASS: 46 adapted identities, 36 complete units, protectedPairs=$($protected.files.Count)"
}catch{
 Save $destination @{status='FAIL';invocation="& '$scope/preseal.ps1'";scriptSha256=Hash $PSCommandPath;completedChecks=$checks.ToArray();error=$_.ToString();completedUtc=[DateTimeOffset]::UtcNow.ToString('o')}
 throw
}
