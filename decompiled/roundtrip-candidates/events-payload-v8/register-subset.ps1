. (Join-Path $PSScriptRoot 'common.ps1')
$sel=Get-Content (Join-Path $evidence 'selection.json') -Raw|ConvertFrom-Json
$old=@(Get-Content (Join-Path $scope 'owners-03.txt'))
$report=Get-Content (Join-Path $evidence '03-frames-strict-full.json') -Raw|ConvertFrom-Json
$ok=@();$fail=@()
foreach($u in @($sel.selected|Where-Object {$_.owner -in $old})){
 $results=@($report.results|Where-Object {$_.entry -in $u.expectedEntries})
 if($results.Count -ne $u.expectedEntries.Count){throw 'Incomplete selected report'}
 if(@($results|Where-Object status -ne 'MATCH').Count){$fail+=@{owner=$u.owner;entries=$u.expectedEntries;failedResults=@($results|Where-Object status -ne 'MATCH')}}else{$ok+=$u}
}
if($ok.Count -ne 35 -or @($ok.expectedEntries).Count -ne 37 -or $fail.Count -ne 6){throw 'Unexpected registered subset counts'}
[IO.File]::WriteAllLines((Join-Path $scope 'owners-04.txt'),[string[]]$ok.owner,[Text.UTF8Encoding]::new($false))
Save (Join-Path $scope 'subset-04-registration.json') @{schema='events-payload-v8-genuine-adapted-complete-subset-registration-v1';status='REGISTERED_BEFORE_COMPILATION_NOT_ACCEPTED_YET';registeredUtc=[DateTimeOffset]::UtcNow.ToString('o');compilerHypothesisOrdinal='optional-fourth-complete-passing-subset';sourceUnitCount=$ok.Count;expectedClassCount=@($ok.expectedEntries).Count;owners=$ok.owner;entries=@($ok.expectedEntries);basisReport='evidence/03-frames-strict-full.json';basisReportSha256=Hash (Join-Path $evidence '03-frames-strict-full.json');allSelectedSourceClosuresComplete=$true;allMembersPreviouslyMatch=$true;excludedFailures=$fail;ordinaryBatchRegistered=$false;ordinaryReason='Compiler namespace view and candidate stages require adapted classification. This genuine owned subset registration does not impersonate the ordinary coordinator.'}
