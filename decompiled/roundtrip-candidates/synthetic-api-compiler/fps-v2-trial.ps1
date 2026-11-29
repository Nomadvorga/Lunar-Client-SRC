param([string]$WorkerRunId='proof-01',[string]$RunId=('fps-v2-'+(Get-Date -Format 'yyyyMMddTHHmmssfff')))
$ErrorActionPreference='Stop'
if($WorkerRunId -notmatch '^[A-Za-z0-9_-]+$' -or $RunId -notmatch '^[A-Za-z0-9_-]+$') {throw 'Run IDs must be safe path segments'}
$workspace=(Resolve-Path (Join-Path $PSScriptRoot '../../..')).Path
$base=Join-Path $workspace 'fabric-mod/build/deobfuscation/roundtrip-agent-synthetic-api-compiler'
$build=Join-Path $base $RunId
$durable=Join-Path $PSScriptRoot "evidence/$RunId"
if((Test-Path $build) -or (Test-Path $durable)) {throw 'Refusing existing trial output'}
New-Item -ItemType Directory -Path $build,$durable | Out-Null
$utf8=[Text.UTF8Encoding]::new($false)
$java17='C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/java.exe'
$java21='C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe'
$worker=Join-Path $workspace 'fabric-mod/tools/deobfuscation/SyntheticApiCompiler.java'
$classes=Join-Path $base "$WorkerRunId/worker-classes"
$verifier=Join-Path $workspace 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'
$manifestPath=Join-Path $workspace 'fabric-mod/tools/deobfuscation/roundtrip-batches/fps-v2.json'
$manifest=Get-Content -Raw -LiteralPath $manifestPath | ConvertFrom-Json
$blockerPath=Join-Path $workspace 'decompiled/roundtrip-candidates/fps-v2/evidence/synthetic-blocker.json'
$blocker=Get-Content -Raw -LiteralPath $blockerPath | ConvertFrom-Json
function Hash([string]$p) {(Get-FileHash -LiteralPath $p -Algorithm SHA256).Hash.ToLowerInvariant()}
function Json([string]$p,$v) {[IO.File]::WriteAllText($p,(ConvertTo-Json -InputObject $v -Depth 40),$utf8)}
$priorHashes=Get-Content -Raw (Join-Path $PSScriptRoot "evidence/$WorkerRunId/tool-hashes.json") | ConvertFrom-Json
$priorWorker=@($priorHashes | Where-Object {$_.path -eq $worker})
if($priorWorker.Count -ne 1 -or $priorWorker[0].sha256 -ne (Hash $worker)) {throw 'Worker source differs from compiled proof; rebuild first'}
$source=Join-Path (Join-Path $workspace $manifest.sourceRoot) $manifest.sources[0]
$copy=Join-Path $PSScriptRoot ('sources-fps-v2/'+$manifest.sources[0])
if(Test-Path $copy) {if((Hash $copy) -ne (Hash $source)) {throw 'Existing owned improved source copy differs'}}
else {New-Item -ItemType Directory -Force -Path (Split-Path $copy) | Out-Null;Copy-Item -LiteralPath $source -Destination $copy}
if((Hash $source) -ne 'f5da77b5cc06ed7bb1cad59bb64ba93dc30ddf21b6a47b59ea14d57b6922af38') {throw 'Improved source changed from Agent1 completed evidence'}
$classpath=@($manifest.classpath | ForEach-Object {Join-Path $workspace $_})
$protected=@($source,$manifestPath,$blockerPath,$worker,$verifier,(Join-Path $workspace 'fabric-mod/tools/deobfuscation/OriginalSourceCompiler.java'),(Join-Path $workspace 'fabric-mod/tools/deobfuscation/OriginalRoundtrip.java'))+$classpath
$before=@($protected | Sort-Object -Unique | ForEach-Object {[ordered]@{path=$_;sha256=(Hash $_)}})
Json (Join-Path $durable 'input-hashes-before.json') $before
$request=$blocker.implementationOwner.Replace('/','.')+'#'+$blocker.name+'#'+$blocker.descriptor+'#63d8d597c90723e02ad1814426594d9b66bc2efaa0faf6e04ed7ac6f6dc4f973'
$spec=Join-Path $build 'visible-methods.nul'
[IO.File]::WriteAllText($spec,$request,$utf8)
Copy-Item -LiteralPath $spec -Destination (Join-Path $durable 'visible-methods.nul')
$empty=Join-Path $build 'empty-sourcepath'
New-Item -ItemType Directory -Path $empty | Out-Null
$commands=[Collections.Generic.List[object]]::new()
function Run([string]$label,[string]$exe,[string[]]$argv) {
    $si=[Diagnostics.ProcessStartInfo]::new()
    $si.FileName=$exe
    $si.WorkingDirectory=$workspace
    $si.UseShellExecute=$false
    $si.RedirectStandardOutput=$true
    $si.RedirectStandardError=$true
    foreach($a in $argv){[void]$si.ArgumentList.Add($a)}
    $p=[Diagnostics.Process]::new()
    $p.StartInfo=$si
    [void]$p.Start()
    $o=$p.StandardOutput.ReadToEndAsync()
    $e=$p.StandardError.ReadToEndAsync()
    if(-not $p.WaitForExit(180000)){$p.Kill($true);throw "Timeout: $label"}
    $stdout=$o.GetAwaiter().GetResult()
    $stderr=$e.GetAwaiter().GetResult()
    [IO.File]::WriteAllText((Join-Path $durable "$label.stdout.log"),$stdout,$utf8)
    [IO.File]::WriteAllText((Join-Path $durable "$label.stderr.log"),$stderr,$utf8)
    $commands.Add([ordered]@{label=$label;executable=$exe;arguments=$argv;exitCode=$p.ExitCode;stdoutSha256=(Hash (Join-Path $durable "$label.stdout.log"));stderrSha256=(Hash (Join-Path $durable "$label.stderr.log"))})
    $exit=$p.ExitCode
    $p.Dispose()
    Write-Host "$label exit=$exit"
    return [pscustomobject]@{exitCode=$exit;stdout=$stdout;stderr=$stderr}
}
[void](Run 'java17-version' $java17 @('-version'))
[void](Run 'javac17-version' ($java17 -replace 'java.exe$','javac.exe') @('-version'))
$results=@()
foreach($case in @('baseline','visible-synthetic')) {
    $out=Join-Path $build "$case/classes"
    New-Item -ItemType Directory -Force -Path $out | Out-Null
    $argsFile=Join-Path $build "$case.args.nul"
    $javacArgs=@('-proc:none','-implicit:none','-encoding','UTF-8','-g:none','--release','17','-sourcepath',$empty,'-classpath',($classpath -join [IO.Path]::PathSeparator),'-d',$out,$copy)
    [IO.File]::WriteAllText($argsFile,($javacArgs -join [char]0),$utf8)
    Copy-Item -LiteralPath $argsFile -Destination (Join-Path $durable "$case.args.nul")
    $argv=@('-Xmx768m','-cp',$classes,'SyntheticApiCompiler','--arguments',$argsFile,'--source-count','1','--hidden-classes',($manifest.hiddenClasspathClasses -join ','))
    if($case -eq 'visible-synthetic') {$argv+=@('--visible-synthetic-methods',$spec)}
    $r=Run $case $java17 $argv
    $generated=@(Get-ChildItem -LiteralPath $out -Recurse -Filter '*.class' -File | ForEach-Object {[ordered]@{entry=([IO.Path]::GetRelativePath($out,$_.FullName).Replace('\','/'));sha256=(Hash $_.FullName)}})
    $strict=[ordered]@{status='NOT_RUN_COMPILE_BLOCKED';compared=0;matched=0;differences=$null}
    if($generated.Count -gt 0) {
        $report=Join-Path $build "$case-strict.json"
        $verify=Run "$case-strict" $java21 @('-Xmx768m',$verifier,'--original',$classpath[0],'--recompiled',$out,'--output',$report)
        $raw=Get-Content -Raw $report | ConvertFrom-Json
        $strict=[ordered]@{status='MEASURED';exitCode=$verify.exitCode;reportSha256=(Hash $report);report=($raw | Select-Object * -ExcludeProperty original_only)}
    }
    $results+=[ordered]@{case=$case;exitCode=$r.exitCode;errorCount=([regex]::Matches($r.stderr,': error:')).Count;inheritedSyntheticDiagnosticPresent=($r.stderr -match 'does not override abstract method RRHOIIORCCIIIOHRICCCOIRCCORIII');viewObserved=($r.stdout -match 'visible_synthetic_method_observed=');generated=$generated;strict=$strict;recompiledSha256=$null;differences=$null;sourceSha256=(Hash $copy)}
}
$after=@($protected | Sort-Object -Unique | ForEach-Object {[ordered]@{path=$_;sha256=(Hash $_)}})
Json (Join-Path $durable 'input-hashes-after.json') $after
if(($before | ConvertTo-Json -Compress -Depth 5) -cne ($after | ConvertTo-Json -Compress -Depth 5)){throw 'Protected input changed'}
Json (Join-Path $durable 'commands.json') $commands.ToArray()
Json (Join-Path $durable 'results.json') ([ordered]@{schema='synthetic-api-fps-v2-trial-v1';request=$request;specSha256=(Hash $spec);workerSha256=(Hash $worker);scriptSha256=(Hash $PSCommandPath);baselineCompiler='actual javac 17.0.19';selectedOriginalClassSha256='592ae2bb2c161e73eb61b13353e02e08ee980d104a3ab1ae13b774adcc3cdb61';results=$results;protectedInputHashesUnchanged=$true;generatedClassRewriting=$false;originalJarWriteback=$false;targetClassesLoadedOrExecuted=$false;requiredBooleanOptionClassHidden=$false})
Write-Host "Improved FPS proof complete: $durable"
