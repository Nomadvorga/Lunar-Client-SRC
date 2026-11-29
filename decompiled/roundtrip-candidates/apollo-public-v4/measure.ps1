param([Parameter(Mandatory=$true)][ValidateSet('raw-api','raw-options','typed-options','registered')][string]$Trial)
. (Join-Path $PSScriptRoot 'common.ps1')
AssertUnsealed
$selection=Get-Content (Join-Path $owned 'selection.json') -Raw | ConvertFrom-Json
$prep=Get-Content (Join-Path $evidence 'preparation.json') -Raw | ConvertFrom-Json -Depth 100
$group=if($Trial -eq 'raw-api'){'module-api'}else{'option-container'}
if ($Trial -eq 'registered') {
    if (Test-Path $registeredManifest) {throw 'Do not repeat registered measurement.'}
    $priorTrials=@(Get-ChildItem (Join-Path $evidence 'trials') -Directory | ForEach-Object {Get-Content (Join-Path $_.FullName 'trial.json') -Raw | ConvertFrom-Json -Depth 100})
    $accepted=@(foreach($source in $prep.sourceEvidence.source){
        $proofs=@($priorTrials | Where-Object {$source -in $_.sourceStates.source} | Sort-Object measuredAtUtc -Descending)
        if(-not $proofs.Count){continue}
        $last=$proofs[0]; $closure=@($last.closures | Where-Object {$_.source -eq $source})[0]
        if(-not $last.strictCompact){continue}
        $strict=Get-Content (Join-Path $root $last.strictCompact) -Raw | ConvertFrom-Json -Depth 100
        $results=@($strict.results | Where-Object {$_.entry -in $closure.expectedOriginalEntries})
        $state=@($last.sourceStates | Where-Object {$_.source -eq $source})[0]
        if(-not $closure.missingOriginalEntries.Count -and -not $closure.extraEmittedEntries.Count -and $results.Count -eq $closure.expectedOriginalEntries.Count -and -not @($results | Where-Object {$_.status -ne 'MATCH'}).Count -and (Hash (Join-Path $sourceRoot $source)) -eq $state.sha256){$source}
    })
    if(-not $accepted.Count){throw 'No complete passing source closure.'}
    $sources=$accepted
    SaveJson (Manifest $sources 'apollo-public-v4') $registeredManifest
    $manifestPath=$registeredManifest
} else {
    $sources=@($selection.groups.$group | ForEach-Object {'com/lunarclient/apollo/'+$_})
    $manifestPath=Join-Path $evidence ('trials/'+$Trial+'/manifest.json')
}
$output=Join-Path $proof $Trial
$durable=Join-Path $evidence ('trials/'+$Trial)
if((Test-Path $output) -or (Test-Path $durable)){throw 'Refusing to overwrite completed/partial measurement; inspect receipts.'}
if(@(Get-ChildItem (Join-Path $evidence 'trials') -Directory).Count -ge 4){throw 'Four-batch bound reached.'}
New-Item -ItemType Directory $durable | Out-Null
if($Trial -ne 'registered'){SaveJson (Manifest $sources ('apollo-public-v4-'+$Trial)) $manifestPath}else{Copy-Item $manifestPath (Join-Path $durable 'manifest.json')}
$states=@(foreach($source in $sources){
    $file=Join-Path $sourceRoot $source; $snapshot=Join-Path $durable ('sources/'+$source)
    New-Item -ItemType Directory -Force (Split-Path $snapshot) | Out-Null
    Copy-Item -LiteralPath $file -Destination $snapshot
    [ordered]@{source=$source;sha256=(Hash $file);rawSha256=(Hash (Join-Path $rawRoot $source));snapshot=(Relative $snapshot)}
})
$runnerBefore=Hash $runner; $verifierBefore=Hash $verifier
$arguments=@('-Xmx768m',$runner,'--workspace-root',$root,'--manifest',$manifestPath,'--output',$output,'--javac',$javac,'--timeout-seconds','120')
SaveJson ([ordered]@{executable=$java;arguments=$arguments;sourceStates=$states;state='about-to-run-do-not-replay'}) (Join-Path $durable 'invocation.json')
& $java @arguments 2>&1 | ForEach-Object {$_.ToString()} | Set-Content -Encoding utf8NoBOM (Join-Path $durable 'runner.log')
$runnerExit=$LASTEXITCODE
$result=Get-Content (Join-Path $output 'report.json') -Raw | ConvertFrom-Json -Depth 100
foreach($f in @('report.json','compiler.args','compile.log','javac-version.log','verifier-compile.log','class-equivalence.log')){if(Test-Path (Join-Path $output $f)){Copy-Item (Join-Path $output $f) (Join-Path $durable $f)}}
$emitted=@(Get-ChildItem (Join-Path $output 'classes') -Recurse -Filter '*.class' | ForEach-Object {[ordered]@{entry=$_.FullName.Substring((Join-Path $output 'classes').Length+1).Replace('\','/');sha256=(Hash $_.FullName)}} | Sort-Object { $_.entry })
if($emitted.Count -ne @($result.generated_class_entries).Count -or @($emitted.entry | Where-Object {$_ -notin $result.generated_class_entries}).Count){throw 'Runner output inventory differs.'}
$compare=Join-Path $output 'class-equivalence.json'; $supplement=$null
if($emitted.Count -and -not (Test-Path $compare)){
    $compare=Join-Path $output 'partial-class-equivalence.json'
    $compareArgs=@('-Xmx768m',$verifier,'--original',$original,'--recompiled',(Join-Path $output 'classes'),'--output',$compare)
    & $java @compareArgs 2>&1 | ForEach-Object {$_.ToString()} | Set-Content -Encoding utf8NoBOM (Join-Path $durable 'partial-class-equivalence.log')
    $supplement=[ordered]@{executable=$java;arguments=$compareArgs;exitCode=$LASTEXITCODE}
}
$comparison=$null; $strictPath=$null
if(Test-Path $compare){
    $comparison=Get-Content $compare -Raw | ConvertFrom-Json -Depth 100
    $comparison.PSObject.Properties.Remove('original_only')
    $strictPath=Join-Path $durable 'strict.compact.json'; SaveJson $comparison $strictPath
    if($comparison.selected -ne $emitted.Count -or @($emitted.entry | Where-Object {$_ -notin $comparison.results.entry}).Count){throw 'Not every emitted class strictly compared.'}
}
$closures=@(foreach($source in $sources){
    $stem=$source.Substring(0,$source.Length-5)
    $expected=@($prep.sourceEvidence | Where-Object {$_.source -eq $source} | ForEach-Object {$_.originalClasses.entry})
    $actual=@($emitted.entry | Where-Object {$_ -eq ($stem+'.class') -or $_.StartsWith($stem+'$')})
    [ordered]@{source=$source;expectedOriginalEntries=$expected;emittedEntries=$actual;missingOriginalEntries=@($expected | Where-Object {$_ -notin $actual});extraEmittedEntries=@($actual | Where-Object {$_ -notin $expected})}
})
$disassembly=SaveDisassembly (Join-Path $output 'classes') @($emitted.entry | ForEach-Object {$_.Substring(0,$_.Length-6).Replace('/','.')}) (Join-Path $durable 'candidate-jdk8-verbose.txt')
$trialRecord=[ordered]@{schema='apollo-public-v4-trial-v1';name=$Trial;measuredAtUtc=[DateTime]::UtcNow.ToString('o');sourceCount=$sources.Count;sourceStates=$states;executable=$java;arguments=$arguments;runnerExit=$runnerExit;runnerResult=$result;supplementalPartialComparison=$supplement;emittedClasses=$emitted;closures=$closures;strictCompact=if($strictPath){Relative $strictPath}else{$null};comparisonPath=if(Test-Path $compare){Relative $compare}else{$null};comparisonSha256=if(Test-Path $compare){Hash $compare}else{$null};candidateDisassembly=$disassembly;runnerSha256Before=$runnerBefore;runnerSha256After=(Hash $runner);verifierSha256Before=$verifierBefore;verifierSha256After=(Hash $verifier)}
SaveJson $trialRecord (Join-Path $durable 'trial.json')
if($runnerBefore -ne (Hash $runner) -or $verifierBefore -ne (Hash $verifier)){throw 'Shared oracle changed.'}
Write-Output ('trial='+$Trial+' status='+$result.status+' compileExit='+$result.compile_exit+' emitted='+$emitted.Count)
if($comparison){Write-Output ('selected='+$comparison.selected+' matched='+$comparison.matched+' mismatched='+$comparison.mismatched+' unresolved='+$comparison.unresolved)}
