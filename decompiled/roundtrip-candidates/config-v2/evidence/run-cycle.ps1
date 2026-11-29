param([ValidateSet('baseline','final','contract')][string]$Phase)
$ErrorActionPreference = 'Stop'
$PSNativeCommandUseErrorActionPreference = $false
$root = (Get-Location).Path
$scope = Join-Path $root 'decompiled/roundtrip-candidates/config-v2'
$build = Join-Path $root 'fabric-mod/build/deobfuscation/roundtrip-agent-config-v2'
$java = 'C:\Program Files\Eclipse Adoptium\jdk-21.0.11.10-hotspot\bin\java.exe'
$javac = 'C:\Program Files\Eclipse Adoptium\jdk-17.0.19.10-hotspot\bin\javac.exe'
$javap = 'C:\Program Files\Eclipse Adoptium\jdk-17.0.19.10-hotspot\bin\javap.exe'
$binary = 'com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
$manager = 'com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java'
$contract = 'com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOOIOHCCCRHHIIRHHIORRIOIRORICO.java'
$utf8 = [System.Text.UTF8Encoding]::new($false)
function Write-Json($Path, $Value) {
    [System.IO.File]::WriteAllText($Path, ($Value | ConvertTo-Json -Depth 100) + "`n", $utf8)
}
function Hash-File($Path) {
    [ordered]@{path=$Path; sha256=(Get-FileHash -LiteralPath $Path -Algorithm SHA256).Hash.ToLowerInvariant()}
}
function Invoke-Recorded($Name, $Executable, [string[]]$Arguments, $Directory) {
    $output = @(& $Executable @Arguments 2>&1 | ForEach-Object { $_.ToString() })
    $exitCode = $LASTEXITCODE
    [System.IO.File]::WriteAllText((Join-Path $Directory "$Name.log"), ($output -join "`n") + "`n", $utf8)
    $record = [ordered]@{executable=$Executable; arguments=$Arguments; workingDirectory=$root; exitCode=$exitCode; output=$output}
    Write-Json (Join-Path $Directory "$Name.command.json") $record
    return $record
}
$outputRoot = Join-Path $build $Phase
if (Test-Path -LiteralPath $outputRoot) { throw "Fresh output required: $outputRoot" }
$tmp = Join-Path $build 'tmp'
New-Item -ItemType Directory -Force -Path $tmp | Out-Null
$protected = @(
    'lunar-original.jar',
    'fabric-mod/tools/deobfuscation/OriginalRoundtrip.java',
    'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java',
    'fabric-mod/tools/deobfuscation/OriginalSourceCompiler.java',
    'fabric-mod/tools/deobfuscation/roundtrip-batches/config.json',
    'fabric-mod/docs/deobfuscation/roundtrip/config.md',
    $java, $javac, $javap
) + @(Get-ChildItem -LiteralPath (Join-Path $root 'decompiled/roundtrip-candidates/config') -Recurse -File | ForEach-Object FullName)
$before = @($protected | ForEach-Object { Hash-File $_ })
if ($Phase -eq 'baseline') {
    $manifest = Join-Path $scope 'evidence/baseline-manifest.json'
    $batch = Get-Content -LiteralPath 'fabric-mod/tools/deobfuscation/roundtrip-batches/config-v2.json' -Raw | ConvertFrom-Json
    $batch.id = 'config-v2-baseline'
    $batch.sourceRoot = 'decompiled/roundtrip-candidates/config-v2/baseline/sources'
    Write-Json $manifest $batch
} elseif ($Phase -eq 'contract') {
    $manifest = Join-Path $scope 'evidence/contract-blocker-manifest.json'
    $batch = Get-Content -LiteralPath 'fabric-mod/tools/deobfuscation/roundtrip-batches/config-v2.json' -Raw | ConvertFrom-Json
    $batch.id = 'config-v2-contract-blocker'
    $batch.sources = @($manager, $contract)
    Write-Json $manifest $batch
} else {
    $manifest = Join-Path $root 'fabric-mod/tools/deobfuscation/roundtrip-batches/config-v2.json'
}
New-Item -ItemType Directory -Path $outputRoot | Out-Null
$run = Join-Path $outputRoot 'coordinator'
$invocation = Invoke-Recorded 'coordinator' $java @(
    '-Xmx768m', "-Djava.io.tmpdir=$tmp", 'fabric-mod/tools/deobfuscation/OriginalRoundtrip.java',
    '--workspace-root', $root, '--manifest', $manifest, '--output', $run,
    '--javac', $javac, '--timeout-seconds', '180'
) $outputRoot
$reportPath = Join-Path $run 'report.json'
if (!(Test-Path -LiteralPath $reportPath)) { throw 'Coordinator produced no report' }
$report = Get-Content -LiteralPath $reportPath -Raw | ConvertFrom-Json
$launcher = Invoke-Recorded 'java-version' $java @('-version') $outputRoot
$compiler = Invoke-Recorded 'javac-version' $javac @('-version') $outputRoot
$javapVersion = Invoke-Recorded 'javap-version' $javap @('-version') $outputRoot
$inspection = @()
if ($report.compile_exit -eq 0) {
    $inspection += Invoke-Recorded 'manager.original.javap' $javap @('-classpath', (Join-Path $root 'lunar-original.jar'), '-p', '-c', '-s', '-v', $binary) $outputRoot
    $inspection += Invoke-Recorded 'manager.candidate.javap' $javap @('-classpath', (Join-Path $run 'classes'), '-p', '-c', '-s', '-v', $binary) $outputRoot
    if (@($inspection | Where-Object exitCode -ne 0).Count) { throw 'javap failed' }
}
$strict = $null
if (Test-Path -LiteralPath (Join-Path $run 'class-equivalence.json')) {
    $strict = Get-Content -LiteralPath (Join-Path $run 'class-equivalence.json') -Raw | ConvertFrom-Json
    $strict.PSObject.Properties.Remove('original_only')
}
$checks = @($before | ForEach-Object {
    $after = (Get-FileHash -LiteralPath $_.path -Algorithm SHA256).Hash.ToLowerInvariant()
    [ordered]@{path=$_.path; beforeSha256=$_.sha256; afterSha256=$after; unchanged=($_.sha256 -eq $after)}
})
$generated = @(Get-ChildItem -LiteralPath (Join-Path $run 'classes') -Recurse -File | ForEach-Object { Hash-File $_.FullName })
$evidence = [ordered]@{
    schema='config-v2-cycle-v1'; phase=$Phase; invocation=$invocation;
    launcher=$launcher; compiler=$compiler; javap=$javapVersion;
    report=$report; compilerArgumentFile=(Get-Content -LiteralPath (Join-Path $run 'compiler.args') -Raw);
    compilerDiagnostics=(Get-Content -LiteralPath (Join-Path $run 'compile.log') -Raw);
    strict=$strict; omitted='Only original_only entry names, if present; all strict differences retained exactly as the unchanged verifier reports them, including its first-40 and per-value limits.';
    inspections=@($inspection | ForEach-Object { [ordered]@{executable=$_.executable; arguments=$_.arguments; exitCode=$_.exitCode} }); protectedHashChecks=$checks; generatedFiles=$generated;
    manifestHash=(Hash-File $manifest);
    sourceHashes=@($batchSources = Get-Content -LiteralPath $manifest -Raw | ConvertFrom-Json; $batchSources.sources | ForEach-Object { Hash-File (Join-Path (Join-Path $root $batchSources.sourceRoot) $_) })
}
Write-Json (Join-Path $scope "evidence/$Phase-result.json") $evidence
if (@($checks | Where-Object unchanged -eq $false).Count) { throw 'Protected input changed' }
[ordered]@{phase=$Phase; coordinatorExit=$invocation.exitCode; status=$report.status; compiler=$report.compiler_version; compileExit=$report.compile_exit; verificationExit=$report.verification_exit; selected=$report.selected; matched=$report.matched; mismatched=$report.mismatched; output=$outputRoot} | ConvertTo-Json
