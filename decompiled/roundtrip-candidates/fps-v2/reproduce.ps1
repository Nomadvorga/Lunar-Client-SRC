param(
    [ValidatePattern('^[a-z0-9][a-z0-9-]*$')]
    [string]$Attempt = ('reproduction-' + (Get-Date -Format 'yyyyMMdd-HHmmss-fff')),
    [switch]$Baseline
)
$ErrorActionPreference = 'Stop'
$workspace = [IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../..'))
$launcher = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe'
$javac = 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javac.exe'
$manifest = if ($Baseline) {
    'decompiled/roundtrip-candidates/fps-v2/evidence/baseline-replay-manifest.json'
} else {
    'fabric-mod/tools/deobfuscation/roundtrip-batches/fps-v2.json'
}
$output = 'fabric-mod/build/deobfuscation/roundtrip-agent-fps-v2/' + $Attempt
if (Test-Path -LiteralPath (Join-Path $workspace $output)) {
    throw 'Choose a fresh attempt name; existing evidence will not be overwritten.'
}
Push-Location $workspace
try {
    & $launcher -Xmx768m fabric-mod/tools/deobfuscation/OriginalRoundtrip.java `
        --workspace-root . --manifest $manifest --output $output `
        --javac $javac --timeout-seconds 180
    $coordinatorExit = $LASTEXITCODE
    $reportPath = Join-Path $workspace ($output + '/report.json')
    if (Test-Path -LiteralPath $reportPath) {
        $report = Get-Content -LiteralPath $reportPath -Raw | ConvertFrom-Json
        if ($report.compile_exit -ne 0 -and @($report.generated_class_entries).Count -gt 0) {
            # Preserve the every-emitted-class rule even if a future repair partially compiles.
            & $launcher -Xmx768m fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java `
                --original lunar-original.jar --recompiled ($output + '/classes') `
                --output ($output + '/class-equivalence-after-partial-compile.json')
        }
        Write-Output ('report: ' + $reportPath)
    }
    exit $coordinatorExit
} finally {
    Pop-Location
}
