param([ValidateSet('baseline','trial-01')][string]$Phase)
$ErrorActionPreference = 'Stop'
$PSNativeCommandUseErrorActionPreference = $false
$root = (Get-Location).Path
$scope = Join-Path $root 'decompiled/roundtrip-candidates/config-v3'
$build = Join-Path $root 'fabric-mod/build/deobfuscation/roundtrip-agent-config-v3'
$java = 'C:\Program Files\Eclipse Adoptium\jdk-21.0.11.10-hotspot\bin\java.exe'
$javac = 'C:\Program Files\Eclipse Adoptium\jdk-17.0.19.10-hotspot\bin\javac.exe'
$javap = 'C:\Program Files\Eclipse Adoptium\jdk-17.0.19.10-hotspot\bin\javap.exe'
$binary = 'com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
$utf8 = [Text.UTF8Encoding]::new($false)
function Write-Json($Path, $Value) { [IO.File]::WriteAllText($Path, ($Value | ConvertTo-Json -Depth 100) + "`n", $utf8) }
function Hash-File($Path) { [ordered]@{path=$Path;sha256=(Get-FileHash -LiteralPath $Path -Algorithm SHA256).Hash.ToLowerInvariant()} }
function Invoke-Recorded($Name, $Executable, [string[]]$Arguments, $Directory) {
    $output = @(& $Executable @Arguments 2>&1 | ForEach-Object { $_.ToString() })
    $exitCode = $LASTEXITCODE
    [IO.File]::WriteAllText((Join-Path $Directory "$Name.log"), ($output -join "`n")+"`n", $utf8)
    $record = [ordered]@{executable=$Executable;arguments=$Arguments;workingDirectory=$root;exitCode=$exitCode;output=$output}
    Write-Json (Join-Path $Directory "$Name.command.json") $record
    return $record
}
$outputRoot = Join-Path $build $Phase
if(Test-Path -LiteralPath $outputRoot) { throw "Fresh output required: $outputRoot" }
$manifest = Join-Path $root 'fabric-mod/tools/deobfuscation/roundtrip-batches/config-v3.json'
if($Phase -eq 'baseline') {
    $batch = Get-Content -LiteralPath $manifest -Raw | ConvertFrom-Json
    $batch.id = 'config-v3-baseline-v2'
    $batch.sourceRoot = 'decompiled/roundtrip-candidates/config-v3/baseline/sources'
    $manifest = Join-Path $scope 'evidence/baseline-manifest.json'
    Write-Json $manifest $batch
}
$batch = Get-Content -LiteralPath $manifest -Raw | ConvertFrom-Json
New-Item -ItemType Directory -Path $outputRoot | Out-Null
$tmp = Join-Path $build 'tmp'
New-Item -ItemType Directory -Force -Path $tmp | Out-Null
$run = Join-Path $outputRoot 'coordinator'
$invocation = Invoke-Recorded 'coordinator' $java @('-Xmx768m', "-Djava.io.tmpdir=$tmp", 'fabric-mod/tools/deobfuscation/OriginalRoundtrip.java', '--workspace-root', $root, '--manifest', $manifest, '--output', $run, '--javac', $javac, '--timeout-seconds', '180') $outputRoot
if(!(Test-Path -LiteralPath (Join-Path $run 'report.json'))) { throw 'Coordinator produced no report' }
$report = Get-Content -LiteralPath (Join-Path $run 'report.json') -Raw | ConvertFrom-Json
$versions = [ordered]@{
    launcher=(Invoke-Recorded 'java-version' $java @('-version') $outputRoot)
    compiler=(Invoke-Recorded 'javac-version' $javac @('-version') $outputRoot)
    javap=(Invoke-Recorded 'javap-version' $javap @('-version') $outputRoot)
}
$inspections = @()
if($report.compile_exit -eq 0) {
    $inspections += Invoke-Recorded 'manager.original.javap' $javap @('-classpath', (Join-Path $root 'lunar-original.jar'), '-p','-c','-s','-v',$binary) $outputRoot
    $inspections += Invoke-Recorded 'manager.candidate.javap' $javap @('-classpath', (Join-Path $run 'classes'), '-p','-c','-s','-v',$binary) $outputRoot
    if(@($inspections | Where-Object exitCode -ne 0).Count) { throw 'javap failed' }
}
$strict = $null
if(Test-Path -LiteralPath (Join-Path $run 'class-equivalence.json')) {
    $strict = Get-Content -LiteralPath (Join-Path $run 'class-equivalence.json') -Raw | ConvertFrom-Json
    $strict.PSObject.Properties.Remove('original_only')
}
$checks = @(Get-Content -LiteralPath (Join-Path $scope 'evidence/protected-before.json') -Raw | ConvertFrom-Json | ForEach-Object {
    $after = (Get-FileHash -LiteralPath $_.path -Algorithm SHA256).Hash.ToLowerInvariant()
    [ordered]@{path=$_.path;beforeSha256=$_.sha256;afterSha256=$after;unchanged=($_.sha256 -ceq $after)}
})
$classes = @()
if(Test-Path -LiteralPath (Join-Path $run 'classes')) { $classes=@(Get-ChildItem -LiteralPath (Join-Path $run 'classes') -Recurse -File | ForEach-Object { Hash-File $_.FullName }) }
$evidence = [ordered]@{
    schema='config-v3-run-v1';phase=$Phase;invocation=$invocation;versions=$versions;report=$report
    compilerArgumentFile=(Get-Content -LiteralPath (Join-Path $run 'compiler.args') -Raw)
    compilerDiagnostics=(Get-Content -LiteralPath (Join-Path $run 'compile.log') -Raw)
    strict=$strict;omitted='Only original_only entry-name list; unchanged strict capped differences retained. Full report remains at raw output.'
    inspections=@($inspections | ForEach-Object {[ordered]@{executable=$_.executable;arguments=$_.arguments;exitCode=$_.exitCode}})
    protectedHashChecks=$checks;generatedFiles=$classes;manifestHash=(Hash-File $manifest)
    sourceHashes=@($batch.sources | ForEach-Object { Hash-File (Join-Path (Join-Path $root $batch.sourceRoot) $_) })
    dependencyHashes=@($batch.classpath | ForEach-Object { Hash-File (Join-Path $root $_) })
}
Write-Json (Join-Path $scope "evidence/$Phase-result.json") $evidence
if(@($checks | Where-Object unchanged -eq $false).Count) { throw 'Protected input changed' }
[ordered]@{phase=$Phase;coordinatorExit=$invocation.exitCode;status=$report.status;compiler=$report.compiler_version;compileExit=$report.compile_exit;verificationExit=$report.verification_exit;selected=$report.selected;matched=$report.matched;mismatched=$report.mismatched;generated=$classes.Count;output=$outputRoot} | ConvertTo-Json
