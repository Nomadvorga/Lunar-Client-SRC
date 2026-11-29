param([Parameter(Mandatory=$true)][string]$Trial,[ValidateSet('modules','support','registered','explicit')][string]$Group,[string[]]$ExplicitSources)
. (Join-Path $PSScriptRoot 'common.ps1')
AssertUnsealed
if($Trial -notmatch '^[a-z][a-z0-9-]+$'){throw 'Invalid trial name.'}
$selection=Get-Content (Join-Path $owned 'selection.json') -Raw|ConvertFrom-Json -Depth 100
$prep=Get-Content (Join-Path $evidence 'preparation.json') -Raw|ConvertFrom-Json -Depth 100
$existing=@(Get-ChildItem (Join-Path $evidence 'trials') -Directory)
if($Group -eq 'registered'){
 if(Test-Path $registeredManifest){throw 'Registered manifest already exists; do not replay.'}
 $trials=@($existing|ForEach-Object {Get-Content (Join-Path $_.FullName 'trial.json') -Raw|ConvertFrom-Json -Depth 100})
 $sources=@(foreach($source in $prep.sourceEvidence.source){
  $last=@($trials|Where-Object {$source -in $_.sourceStates.source}|Sort-Object measuredAtUtc -Descending)[0]
  if(-not $last -or -not $last.strictCompact){continue}
  $closure=@($last.closures|Where-Object {$_.source -eq $source})[0]
  $strict=Get-Content (Join-Path $root $last.strictCompact) -Raw|ConvertFrom-Json -Depth 100
  $selected=@($strict.results|Where-Object {$_.entry -in $closure.expectedOriginalEntries})
  $state=@($last.sourceStates|Where-Object {$_.source -eq $source})[0]
  if(-not $closure.missingOriginalEntries.Count -and -not $closure.extraEmittedEntries.Count -and $selected.Count -eq $closure.expectedOriginalEntries.Count -and -not @($selected|Where-Object {$_.status -ne 'MATCH'}).Count -and (Hash (Join-Path $sourceRoot $source)) -eq $state.sha256){$source}
 })
 if(-not $sources.Count){throw 'No full passing subset earned.'}
 if($existing.Count -gt 3){throw 'Experiment budget exceeded.'}
}else{
 if($existing.Count -ge 3){throw 'Three-experiment budget exhausted.'}
 $sources=if($Group -eq 'explicit'){@($ExplicitSources)}else{@($selection.groups.$Group)}
}
if(-not $sources.Count -or @($sources|Where-Object {$_ -notin $prep.sourceEvidence.source}).Count){throw 'Source selection escapes frozen scope.'}
$durable=Join-Path $evidence ('trials/'+$Trial)
$output=Join-Path $proof $Trial
if((Test-Path $durable) -or (Test-Path $output)){throw 'Existing complete/partial trial must not be replayed.'}
New-Item -ItemType Directory $durable|Out-Null
$manifestPath=Join-Path $durable 'manifest.json'
SaveJson (Manifest $sources ('apollo-api-v5-'+$Trial)) $manifestPath
if($Group -eq 'registered'){SaveJson (Manifest $sources 'apollo-api-v5') $registeredManifest;Copy-Item $registeredManifest $manifestPath;$manifestPath=$registeredManifest}
$states=@(foreach($source in $sources){
 $file=Join-Path $sourceRoot $source;$snapshot=Join-Path $durable ('sources/'+$source)
 New-Item -ItemType Directory -Force (Split-Path $snapshot)|Out-Null
 Copy-Item -LiteralPath $file -Destination $snapshot
 [ordered]@{source=$source;sha256=(Hash $file);rawSha256=(Hash (Join-Path $rawRoot $source));snapshot=(Relative $snapshot)}
})
$arguments=@('-Xmx768m',$runner,'--workspace-root',$root,'--manifest',$manifestPath,'--output',$output,'--javac',$javac,'--timeout-seconds','120')
SaveJson ([ordered]@{state='about-to-run-do-not-replay';executable=$java;arguments=$arguments;sourceStates=$states;protectedBefore=@($original,$runner,$verifier|ForEach-Object {[ordered]@{path=(Relative $_);sha256=(Hash $_)}})}) (Join-Path $durable 'invocation.json')
& $java @arguments 2>&1|ForEach-Object {$_.ToString()}|Set-Content -LiteralPath (Join-Path $durable 'runner.log') -Encoding utf8NoBOM
$runnerExit=$LASTEXITCODE
$result=Get-Content (Join-Path $output 'report.json') -Raw|ConvertFrom-Json -Depth 100
foreach($name in @('report.json','compiler.args','compile.log','javac-version.log','verifier-compile.log','class-equivalence.log')){if(Test-Path (Join-Path $output $name)){Copy-Item (Join-Path $output $name) (Join-Path $durable $name)}}
$classes=Join-Path $output 'classes'
$emitted=@(Get-ChildItem $classes -Recurse -Filter '*.class'|ForEach-Object {[ordered]@{entry=$_.FullName.Substring($classes.Length+1).Replace('\','/');sha256=(Hash $_.FullName)}}|Sort-Object {$_.entry})
if($emitted.Count -ne @($result.generated_class_entries).Count -or @($emitted.entry|Where-Object {$_ -notin $result.generated_class_entries}).Count){throw 'Runner emitted inventory differs.'}
$comparisonPath=Join-Path $output 'class-equivalence.json';$supplement=$null
if($emitted.Count -and -not (Test-Path $comparisonPath)){
 $comparisonPath=Join-Path $output 'partial-class-equivalence.json'
 $compareArgs=@('-Xmx768m',$verifier,'--original',$original,'--recompiled',$classes,'--output',$comparisonPath)
 SaveJson ([ordered]@{state='about-to-run-do-not-replay';executable=$java;arguments=$compareArgs}) (Join-Path $durable 'partial-verifier-invocation.json')
 & $java @compareArgs 2>&1|ForEach-Object {$_.ToString()}|Set-Content -LiteralPath (Join-Path $durable 'partial-class-equivalence.log') -Encoding utf8NoBOM
 $supplement=[ordered]@{executable=$java;arguments=$compareArgs;exitCode=$LASTEXITCODE}
}
$comparison=$null;$strictPath=$null
if(Test-Path $comparisonPath){
 $comparison=Get-Content $comparisonPath -Raw|ConvertFrom-Json -Depth 100
 $comparison.PSObject.Properties.Remove('original_only')
 $strictPath=Join-Path $durable 'strict.compact.json';SaveJson $comparison $strictPath
 if($comparison.selected -ne $emitted.Count -or @($emitted.entry|Where-Object {$_ -notin $comparison.results.entry}).Count){throw 'Selected strict comparison omitted emitted classes.'}
}
$closures=@(foreach($source in $sources){
 $stem=$source.Substring(0,$source.Length-5)
 $expected=@($prep.sourceEvidence|Where-Object {$_.source -eq $source}|ForEach-Object {$_.originalClasses.entry})
 $actual=@($emitted.entry|Where-Object {$_ -eq ($stem+'.class') -or $_.StartsWith($stem+'$')})
 [ordered]@{source=$source;expectedOriginalEntries=$expected;emittedEntries=$actual;missingOriginalEntries=@($expected|Where-Object {$_ -notin $actual});extraEmittedEntries=@($actual|Where-Object {$_ -notin $expected})}
})
$classArchive=$null;$disassembly=$null
if($emitted.Count){
 $classArchive=Join-Path $durable 'emitted-classes.zip'
 [IO.Compression.ZipFile]::CreateFromDirectory($classes,$classArchive,[IO.Compression.CompressionLevel]::Optimal,$false)
 $disassembly=Disassemble $classes @($emitted.entry|ForEach-Object {$_.Substring(0,$_.Length-6).Replace('/','.')}) (Join-Path $durable 'candidate-jdk8-verbose.txt')
}
$record=[ordered]@{schema='apollo-api-v5-trial-v1';name=$Trial;group=$Group;measuredAtUtc=[DateTime]::UtcNow.ToString('o');sourceCount=$sources.Count;sourceStates=$states;runnerExit=$runnerExit;runnerResult=$result;executable=$java;arguments=$arguments;supplementalPartialComparison=$supplement;emittedClasses=$emitted;closures=$closures;strictCompact=if($strictPath){Relative $strictPath}else{$null};fullComparisonSha256=if(Test-Path $comparisonPath){Hash $comparisonPath}else{$null};classArchive=if($classArchive){Relative $classArchive}else{$null};classArchiveSha256=if($classArchive){Hash $classArchive}else{$null};disassembly=$disassembly;protectedAfter=@($original,$runner,$verifier|ForEach-Object {[ordered]@{path=(Relative $_);sha256=(Hash $_)}})}
SaveJson $record (Join-Path $durable 'trial.json')
Write-Output ('trial='+$Trial+' runnerExit='+$runnerExit+' status='+$result.status+' compileExit='+$result.compile_exit+' emitted='+$emitted.Count)
if($comparison){Write-Output ('selected='+$comparison.selected+' matched='+$comparison.matched+' mismatched='+$comparison.mismatched+' unresolved='+$comparison.unresolved)}
