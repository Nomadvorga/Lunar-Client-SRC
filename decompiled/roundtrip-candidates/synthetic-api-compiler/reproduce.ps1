param([string]$RunId = ('proof-' + (Get-Date -Format 'yyyyMMddTHHmmssfff')))
$ErrorActionPreference = 'Stop'
$workspace = (Resolve-Path (Join-Path $PSScriptRoot '../../..')).Path
$candidate = $PSScriptRoot
if ($RunId -notmatch '^[A-Za-z0-9_-]+$') { throw 'RunId must be one safe path segment' }
$build = Join-Path $workspace "fabric-mod/build/deobfuscation/roundtrip-agent-synthetic-api-compiler/$RunId"
if (Test-Path $build) { throw "Refusing existing output: $build" }
$durable = Join-Path $candidate "evidence/$RunId"
if (Test-Path $durable) { throw "Refusing existing evidence: $durable" }
New-Item -ItemType Directory -Path $build,$durable | Out-Null
$utf8 = [Text.UTF8Encoding]::new($false)
$jdk8 = 'C:/Program Files/Eclipse Adoptium/jdk-8.0.492.9-hotspot/bin'
$jdk17 = 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin'
$jdk21 = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin'
$worker = Join-Path $workspace 'fabric-mod/tools/deobfuscation/SyntheticApiCompiler.java'
$oldWorker = Join-Path $workspace 'fabric-mod/tools/deobfuscation/OriginalSourceCompiler.java'
$verifier = Join-Path $workspace 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'
$jar = Join-Path $workspace 'lunar-original.jar'
$commands = [Collections.Generic.List[object]]::new()
function Hash([string]$path) { (Get-FileHash -LiteralPath $path -Algorithm SHA256).Hash.ToLowerInvariant() }
function Json([string]$path, $value) { [IO.File]::WriteAllText($path, (ConvertTo-Json -InputObject $value -Depth 40), $utf8) }
function Nul([string]$path, [string[]]$values) { [IO.File]::WriteAllText($path,($values -join [char]0),$utf8) }
function Invoke-Logged([string]$name,[string]$exe,[string[]]$arguments) {
    $si=[Diagnostics.ProcessStartInfo]::new()
    $si.FileName=$exe
    $si.WorkingDirectory=$workspace
    $si.UseShellExecute=$false
    $si.RedirectStandardOutput=$true
    $si.RedirectStandardError=$true
    foreach($value in $arguments) { [void]$si.ArgumentList.Add($value) }
    $p=[Diagnostics.Process]::new()
    $p.StartInfo=$si
    [void]$p.Start()
    $stdout=$p.StandardOutput.ReadToEndAsync()
    $stderr=$p.StandardError.ReadToEndAsync()
    if(-not $p.WaitForExit(180000)) { $p.Kill($true); throw "Timeout: $name" }
    $o=$stdout.GetAwaiter().GetResult()
    $e=$stderr.GetAwaiter().GetResult()
    [IO.File]::WriteAllText((Join-Path $build "$name.stdout.log"),$o,$utf8)
    [IO.File]::WriteAllText((Join-Path $build "$name.stderr.log"),$e,$utf8)
    $entry=[ordered]@{name=$name; executable=$exe; arguments=$arguments; exitCode=$p.ExitCode; stdoutSha256=(Hash (Join-Path $build "$name.stdout.log")); stderrSha256=(Hash (Join-Path $build "$name.stderr.log"))}
    $commands.Add($entry)
    $exit=$p.ExitCode
    $p.Dispose()
    Write-Host "$name exit=$exit"
    return [pscustomobject]@{exitCode=$exit;stdout=$o;stderr=$e}
}
function Must($result,[string]$message) { if($result.exitCode -ne 0) { throw "$message`n$($result.stderr)`n$($result.stdout)" } }
function Inventory([string]$directory) {
    $list=@()
    if(Test-Path $directory) { foreach($file in Get-ChildItem -LiteralPath $directory -Recurse -Filter '*.class' -File) {
        $list+= [ordered]@{entry=([IO.Path]::GetRelativePath($directory,$file.FullName).Replace('\','/'));sha256=(Hash $file.FullName)}
    }}
    return ,$list
}
function Strict([string]$name,[string]$original,[string]$classes) {
    $inventory=Inventory $classes
    if($inventory.Count -eq 0) { return [ordered]@{status='NOT_RUN_NO_EMITTED_CLASSES';generated=@();report=$null} }
    $output=Join-Path $build "$name-strict.json"
    $result=Invoke-Logged "$name-strict" "$jdk21/java.exe" @('-Xmx768m',$verifier,'--original',$original,'--recompiled',$classes,'--output',$output)
    $report=Get-Content -Raw -LiteralPath $output | ConvertFrom-Json
    # Preserve the unchanged strict oracle's decisions without archive-wide original-only names.
    $compact=[ordered]@{oracleExitCode=$result.exitCode;original=$original;generated=$inventory;reportSha256=(Hash $output);report=($report | Select-Object * -ExcludeProperty original_only,originalOnly)}
    # See report schema: each existing top-level property is retained except original-only inventories.
    Json (Join-Path $durable "$name-strict.json") $compact
    return [ordered]@{status='MEASURED';oracleExitCode=$result.exitCode;generated=$inventory;report=("$name-strict.json");reportSha256=(Hash $output)}
}
$protected=@($jar,$oldWorker,$verifier,(Join-Path $workspace 'fabric-mod/tools/deobfuscation/OriginalRoundtrip.java'))
$manifest=Get-Content -Raw (Join-Path $workspace 'fabric-mod/tools/deobfuscation/roundtrip-batches/fps.json') | ConvertFrom-Json
$fpsOriginal=Join-Path (Join-Path $workspace $manifest.sourceRoot) $manifest.sources[0]
$protected+=$fpsOriginal
$classpath=@($manifest.classpath | ForEach-Object {Join-Path $workspace $_})
$protected+=$classpath
$before=@($protected | Sort-Object -Unique | ForEach-Object {[ordered]@{path=$_;sha256=(Hash $_)}})
Json (Join-Path $durable 'input-hashes-before.json') $before
$classes=Join-Path $build 'worker-classes'
New-Item -ItemType Directory -Path $classes | Out-Null
Must (Invoke-Logged 'compile-worker-jdk8' "$jdk8/javac.exe" @('-proc:none','-implicit:none','-encoding','UTF-8','-g:none','-d',$classes,$worker,(Join-Path $candidate 'SyntheticApiCompilerTest.java'),$oldWorker)) 'Worker must compile with actual JDK8'
foreach($jdk in @('8','17')) {
    $java=if($jdk -eq '8') {"$jdk8/java.exe"} else {"$jdk17/java.exe"}
    $fixture=Join-Path $build "selftest-jdk$jdk"
    Must (Invoke-Logged "selftest-jdk$jdk" $java @('-Xmx768m','-cp',$classes,'SyntheticApiCompilerTest',$fixture)) "JDK$jdk fixture failed"
    [void](Strict "fixture-jdk$jdk-view" (Join-Path $fixture 'control/classes') (Join-Path $fixture 'view/classes'))
    [void](Strict "fixture-jdk$jdk-control" (Join-Path $fixture 'control/classes') (Join-Path $fixture 'control/classes'))
    if((Inventory (Join-Path $fixture 'bridge-only/classes')).Count -gt 0) {
        [void](Strict "fixture-jdk$jdk-bridge-probe" (Join-Path $fixture 'control/classes') (Join-Path $fixture 'bridge-only/classes'))
    }
}
# Public CLI/no-flag compatibility tests against the original worker, same fixture input.
$fixture=Join-Path $build 'selftest-jdk17'
$empty=Join-Path $build 'empty-sourcepath'
New-Item -ItemType Directory -Path $empty | Out-Null
$emptySpec=Join-Path $build 'empty-spec.nul'
Nul $emptySpec @()
$cli=@()
foreach($case in @('original-standard','new-no-flag','new-empty-spec','new-view','new-unused','new-hidden-visible')) {
    $out=Join-Path $build "$case/classes"
    New-Item -ItemType Directory -Path $out -Force | Out-Null
    $arguments=Join-Path $build "$case.args.nul"
    $cp=if($case -eq 'new-unused') {Join-Path $fixture 'synthetic-dependencies'} else {Join-Path $fixture 'plain-dependencies'}
    if($case -in @('new-view','new-hidden-visible')) { $cp=Join-Path $fixture 'synthetic-dependencies' }
    $source=Join-Path $fixture 'child-src/use/Child.java'
    if($case -eq 'new-unused') {
        $source=Join-Path $build 'Unrelated.java'
        [IO.File]::WriteAllText($source,'final class Unrelated { }',$utf8)
    }
    Nul $arguments @('-proc:none','-implicit:none','-encoding','UTF-8','-g:none','--release','17','-sourcepath',$empty,'-classpath',$cp,'-d',$out,$source)
    $workerName=if($case -eq 'original-standard') {'OriginalSourceCompiler'} else {'SyntheticApiCompiler'}
    $hidden=if($case -eq 'new-hidden-visible') {'dep.Base'} else {'unused.ExactHidden'}
    $argv=@('-Xmx768m','-cp',$classes,$workerName,'--arguments',$arguments,'--source-count','1','--hidden-classes',$hidden)
    if($case -eq 'new-empty-spec') { $argv+=@('--visible-synthetic-methods',$emptySpec) }
    if($case -in @('new-view','new-unused','new-hidden-visible')) { $argv+=@('--visible-synthetic-methods',(Join-Path $fixture 'valid-spec.nul')) }
    $result=Invoke-Logged $case "$jdk17/java.exe" $argv
    if($case -eq 'new-hidden-visible') {if($result.exitCode -eq 0 -or $result.stderr -notmatch 'also hidden') {throw 'hidden-visible conflict did not reject'}} else {Must $result "CLI test $case failed"}
    if($case -eq 'new-unused' -and ($result.stdout -notmatch 'visible_synthetic_methods_observed=0' -or $result.stdout -notmatch 'visible_synthetic_method_unused=')) {throw 'unused request falsely counted as observed'}
    if($case -in @('new-no-flag','new-empty-spec') -and $result.stdout -notmatch 'dependency_view_rewriting=false') {throw 'no-flag/empty worker claimed a view'}
    $cli+= [ordered]@{case=$case;exitCode=$result.exitCode;generated=(Inventory $out)}
    if($case -ne 'new-hidden-visible') {
        $oracle=if($case -eq 'new-unused') {$out} else {Join-Path $build 'original-standard/classes'}
        [void](Strict $case $oracle $out)
    }
}
Json (Join-Path $durable 'cli-tests.json') $cli
# Read-only original archive inspection; only the unchanged source copy enters the trial.
Add-Type -AssemblyName System.IO.Compression.FileSystem
$owner='com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
$method='RRHOIIORCCIIIOHRICCCOIRCCORIII'
$descriptor='()Lcom/moonsworth/lunar/client/ORHHHIOORROROCCHCIRHHCIHHHIHRC/HRIIORRRCCIIHRRIOHOHHIHROCIOHI;'
$archive=[IO.Compression.ZipFile]::OpenRead($jar)
try {
    $entry=$archive.GetEntry("$owner.class")
    if($null -eq $entry) { throw 'Original FPS superclass missing' }
    $memory=[IO.MemoryStream]::new()
    $stream=$entry.Open()
    try {$stream.CopyTo($memory)} finally {$stream.Dispose()}
    $digest=[Security.Cryptography.SHA256]::Create()
    try {$ownerHash=([BitConverter]::ToString($digest.ComputeHash($memory.ToArray()))).Replace('-','').ToLowerInvariant()} finally {$digest.Dispose();$memory.Dispose()}
    $originalEntry=$archive.GetEntry(($manifest.sources[0] -replace '\.java$','.class'))
    $s=$originalEntry.Open();$m=[IO.MemoryStream]::new()
    try {$s.CopyTo($m);$d=[Security.Cryptography.SHA256]::Create();try {$fpsClassHash=([BitConverter]::ToString($d.ComputeHash($m.ToArray()))).Replace('-','').ToLowerInvariant()}finally{$d.Dispose()}} finally {$s.Dispose();$m.Dispose()}
} finally {$archive.Dispose()}
if($ownerHash -ne '63d8d597c90723e02ad1814426594d9b66bc2efaa0faf6e04ed7ac6f6dc4f973') {throw 'FPS superclass hash differs from prior evidence'}
$request=$owner.Replace('/','.')+'#'+$method+'#'+$descriptor+'#'+$ownerHash
$spec=Join-Path $build 'fps-visible-methods.nul'
Nul $spec @($request)
Copy-Item -LiteralPath $spec -Destination (Join-Path $durable 'fps-visible-methods.nul')
$sourceCopy=Join-Path $candidate ('sources/'+$manifest.sources[0])
if(Test-Path $sourceCopy) { if((Hash $sourceCopy) -ne (Hash $fpsOriginal)) {throw 'Existing owned FPS source copy differs; refusing overwrite'} }
else {New-Item -ItemType Directory -Force -Path (Split-Path $sourceCopy) | Out-Null;Copy-Item -LiteralPath $fpsOriginal -Destination $sourceCopy}
$jv=Invoke-Logged 'fps-original-superclass-javap' "$jdk17/javap.exe" @('-classpath',$jar,'-p','-s','-c','-v',$owner.Replace('/','.'))
Must $jv 'Superclass javap failed'
# Preserve compact original javap context rather than copying the full superclass dump.
$lines=$jv.stdout -split '\r?\n'
$excerpt=[Collections.Generic.List[string]]::new()
for($n=0;$n -lt $lines.Count;$n++) {if($lines[$n] -match ('\s'+$method+'\(\)')) {for($k=[Math]::Max(0,$n-1);$k -lt [Math]::Min($lines.Count,$n+17);$k++){$excerpt.Add($lines[$k])}}}
[IO.File]::WriteAllLines((Join-Path $durable 'fps-original-synthetic-javap.txt'),$excerpt,$utf8)
$fps=@()
foreach($case in @('baseline','visible-synthetic')) {
    $out=Join-Path $build "fps-$case/classes"
    New-Item -ItemType Directory -Path $out -Force | Out-Null
    $arguments=Join-Path $build "fps-$case.args.nul"
    Nul $arguments @('-proc:none','-implicit:none','-encoding','UTF-8','-g:none','--release','17','-sourcepath',$empty,'-classpath',($classpath -join [IO.Path]::PathSeparator),'-d',$out,$sourceCopy)
    $argv=@('-Xmx768m','-cp',$classes,'SyntheticApiCompiler','--arguments',$arguments,'--source-count','1','--hidden-classes',($manifest.hiddenClasspathClasses -join ','))
    if($case -eq 'visible-synthetic') {$argv+=@('--visible-synthetic-methods',$spec)}
    $result=Invoke-Logged "fps-$case" "$jdk17/java.exe" $argv
    $oracle=Strict "fps-$case" $jar $out
    $fps+=[ordered]@{case=$case;exitCode=$result.exitCode;errorCount=([regex]::Matches($result.stderr,': error:')).Count;generated=(Inventory $out);strict=$oracle;inheritedSyntheticDiagnosticPresent=($result.stderr -match 'does not override abstract method RRHOIIORCCIIIOHRICCCOIRCCORIII');observed=($result.stdout -match 'visible_synthetic_method_observed=');sourceSha256=(Hash $sourceCopy);selectedOriginalClassSha256=$fpsClassHash;recompiledSha256=$null;differences=$null}
}
$after=@($protected | Sort-Object -Unique | ForEach-Object {[ordered]@{path=$_;sha256=(Hash $_)}})
Json (Join-Path $durable 'input-hashes-after.json') $after
if(($before | ConvertTo-Json -Depth 5 -Compress) -cne ($after | ConvertTo-Json -Depth 5 -Compress)) {throw 'Protected input changed during proof'}
Json (Join-Path $durable 'fps-results.json') $fps
Json (Join-Path $durable 'commands.json') $commands.ToArray()
$toolFiles=@($worker,(Join-Path $candidate 'SyntheticApiCompilerTest.java'),$PSCommandPath,"$jdk8/javac.exe","$jdk8/java.exe","$jdk17/java.exe","$jdk17/javac.exe","$jdk17/javap.exe","$jdk21/java.exe")
Json (Join-Path $durable 'tool-hashes.json') @($toolFiles | ForEach-Object {[ordered]@{path=$_;sha256=(Hash $_)}})
Copy-Item -Path (Join-Path $build '*.stdout.log'),(Join-Path $build '*.stderr.log') -Destination $durable
foreach($jdk in @('8','17')) {Copy-Item -LiteralPath (Join-Path $build "selftest-jdk$jdk/fixture-view.json") -Destination (Join-Path $durable "fixture-jdk$jdk-view-delta.json");Copy-Item -LiteralPath (Join-Path $build "selftest-jdk$jdk/bridge-visibility.txt") -Destination (Join-Path $durable "fixture-jdk$jdk-bridge-visibility.txt")}
Json (Join-Path $durable 'summary.json') ([ordered]@{schema='synthetic-api-compiler-proof-v1';runId=$RunId;buildDirectory=$build;workerBuiltBy='javac 1.8.0_492';fixtureRuntimeJdks=@('1.8.0_492','17.0.19');fpsCompiler='javac 17.0.19';request=$request;fps=$fps;protectedInputHashesUnchanged=$true;targetClassesLoadedOrExecuted=$false;originalJarWriteback=$false;generatedClassfileRewriting=$false;sharedToolsChanged=$false;wholeClientParity=$false})
Write-Host "Proof complete: $durable"
