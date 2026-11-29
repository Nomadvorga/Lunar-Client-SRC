$ErrorActionPreference = 'Stop'
$repo = [System.IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../..'))
$proof = Join-Path $repo 'fabric-mod/build/deobfuscation/roundtrip-agent-fps'
$manifestPath = Join-Path $repo 'fabric-mod/tools/deobfuscation/roundtrip-batches/fps.json'
$batch = Get-Content -LiteralPath $manifestPath -Raw | ConvertFrom-Json
if ($batch.schema -ne 'original-roundtrip-batch-v1' -or $batch.id -ne 'fps') {
    throw 'Unexpected FPS manifest.'
}
$classes = Join-Path $proof 'classes'
$sourcepath = Join-Path $proof 'empty-sourcepath'
New-Item -ItemType Directory -Force -Path $proof, $classes, $sourcepath | Out-Null
if (Get-ChildItem -LiteralPath $classes -Recurse -File | Select-Object -First 1) {
    throw 'Proof classes directory must be empty; retain existing results before rerunning.'
}
if (Get-ChildItem -LiteralPath $sourcepath -Force | Select-Object -First 1) {
    throw 'Proof sourcepath must be empty.'
}
$classpath = ($batch.classpath | ForEach-Object {
    $path = Join-Path $repo $_
    if (-not (Test-Path -LiteralPath $path -PathType Leaf)) { throw "Missing classpath JAR: $_" }
    $path
}) -join [System.IO.Path]::PathSeparator
$sources = @($batch.sources | ForEach-Object { Join-Path (Join-Path $repo $batch.sourceRoot) $_ })
$arguments = @('-J-Xmx768m', '--release', [string]$batch.release, '-proc:none', '-implicit:none', '-sourcepath', $sourcepath, '-classpath', $classpath, '-d', $classes) + $sources
$invocation = [ordered]@{ executable = (Get-Command javac).Source; arguments = $arguments }
$invocation | ConvertTo-Json -Depth 8 | Set-Content -LiteralPath (Join-Path $proof 'compile-command.json') -Encoding utf8
& javac @arguments 2>&1 | Set-Content -LiteralPath (Join-Path $proof 'compile.txt') -Encoding utf8
$compileExit = $LASTEXITCODE
$result = [ordered]@{
    compileExitCode = $compileExit
    emittedClasses = @(Get-ChildItem -LiteralPath $classes -Recurse -File -Filter '*.class').Count
    verifierRun = $false
    verifierExitCode = $null
    matched = $false
}
if ($compileExit -eq 0) {
    $verifier = Join-Path $repo 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'
    & java -Xmx768m $verifier --original (Join-Path $repo 'lunar-original.jar') --recompiled $classes --output (Join-Path $proof 'verification.json') 2>&1 | Set-Content -LiteralPath (Join-Path $proof 'verifier.txt') -Encoding utf8
    $result.verifierRun = $true
    $result.verifierExitCode = $LASTEXITCODE
    $result.matched = $result.verifierExitCode -eq 0
}
$result | ConvertTo-Json -Depth 8 | Set-Content -LiteralPath (Join-Path $proof 'result.json') -Encoding utf8
$result | ConvertTo-Json -Compress
exit $compileExit
