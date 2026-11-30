. (Join-Path $PSScriptRoot 'common.ps1')
$control=Join-Path $evidence 'controls';if(Test-Path $control){throw 'Existing control evidence'};New-Item -ItemType Directory -Path $control|Out-Null
$entries=@(Get-Content (Join-Path $scope 'target-entries.txt'))
$z=[IO.Compression.ZipFile]::OpenRead($jar)
try{$e=$z.GetEntry($entries[0]);$stream=$e.Open();$mem=[IO.MemoryStream]::new();try{$stream.CopyTo($mem);$bytes=$mem.ToArray()}finally{$stream.Dispose();$mem.Dispose()}}finally{$z.Dispose()}
$list=Join-Path $control 'one-authentic-target.txt';[IO.File]::WriteAllLines($list,[string[]]@($entries[0]),[Text.UTF8Encoding]::new($false))
$missing=Join-Path $control 'authentic-missing-target.txt';[IO.File]::WriteAllLines($missing,[string[]]@($entries[1]),[Text.UTF8Encoding]::new($false))
$cases=@(@{name='duplicate';names=@($entries[0],$entries[0]);list=$list;reason='duplicate ZIP entry'},@{name='multi-release';names=@($entries[0],('META-INF/versions/17/'+$entries[0]));list=$list;reason='multi-release donor requires explicit policy'},@{name='missing';names=@($entries[0]);list=$missing;reason='missing original target'})
$rows=@()
foreach($c in $cases){
 $inputZip=Join-Path $control ($c.name+'.zip');$zip=[IO.Compression.ZipFile]::Open($inputZip,'Create');try{foreach($n in $c.names){$t=$zip.CreateEntry($n);$s=$t.Open();try{$s.Write($bytes)}finally{$s.Dispose()}}}finally{$zip.Dispose()}
 $out=Join-Path $build ('control-'+$c.name)
 $exit=Run ('control-'+$c.name) $java @('-Xmx768m','-cp',$toolcp,'EventDonorClosure',$inputZip,$c.list,$out)
 $errorText=Get-Content (Join-Path $evidence ('control-'+$c.name+'-stderr.log')) -Raw
 if($exit -eq 0 -or -not $errorText.Contains($c.reason) -or (Test-Path $out)){throw 'Negative donor control did not fail closed'}
 $rows+=@{name=$c.name;passed=$true;numericExit=$exit;expectedDiagnostic=$c.reason;outputCreated=$false;inputSha256=Hash $inputZip;authenticOriginalEntry=$entries[0];authenticClassSha256=[Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($bytes)).ToLowerInvariant();classBytesChanged=$false}
}
$old=Get-Content (Join-Path $evidence 'donors/donor-entries.txt')
$current=Get-Content (Join-Path $evidence 'donors-v2/donor-entries.txt')
foreach($entry in @('javax/annotation/Nullable.class','com/moonsworth/lunar/client/util/OCCCRIOCCCOCOHHROCOICRIIHCICIC.class')){if($entry -notin $current){throw 'Actual code/annotation donor missing after correction'}}
Save (Join-Path $evidence 'new-controls.json') @{negativeControls=$rows;sourceBridgeControls=@((Get-Content (Join-Path $evidence 'source-bridge-v2.json') -Raw|ConvertFrom-Json).controls);actualMissingCodeAndAnnotationDonorsRecovered=$true;donorsV1=$old.Count;donorsV2=$current.Count;newUnchangedDonorEntries=@($current|Where-Object {$_ -notin $old});noTargetBytecodeExecuted=$true;priorCompilerOrTransformTrialsReplayed=$false}
