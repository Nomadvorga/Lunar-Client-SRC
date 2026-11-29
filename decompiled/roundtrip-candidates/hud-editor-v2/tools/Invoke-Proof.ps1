param(
    [Parameter(Mandatory=$true)][string]$Manifest,
    [Parameter(Mandatory=$true)][string]$Run
)
$ErrorActionPreference = 'Stop'
$PSNativeCommandUseErrorActionPreference = $false
$root = 'D:/projects/Lunar-client-crack'
Set-Location $root
$candidate = 'decompiled/roundtrip-candidates/hud-editor-v2'
$build = 'fabric-mod/build/deobfuscation/roundtrip-agent-hud-editor-v2'
if ($Run -notmatch '^[a-z0-9-]+$') { throw 'Invalid run ID' }
$output = "$build/$Run"
if (Test-Path $output) { throw 'Run output must be fresh' }
$durable = "$candidate/evidence/$Run"
New-Item -ItemType Directory -Path $durable -Force | Out-Null
$java = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe'
$javac = 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javac.exe'
$arguments = @('-Xmx768m', 'fabric-mod/tools/deobfuscation/OriginalRoundtrip.java',
    '--workspace-root', $root, '--manifest', "$root/$Manifest", '--output', "$root/$output",
    '--javac', $javac, '--timeout-seconds', '180')
@{executable=$java;arguments=$arguments;working_directory=$root} |
    ConvertTo-Json -Depth 20 | Set-Content "$durable/launcher-command.json" -Encoding utf8
& $java @arguments *> "$durable/launcher.log"
$exit = $LASTEXITCODE
@{exit_code=$exit} | ConvertTo-Json | Set-Content "$durable/exit.json" -Encoding utf8
if (Test-Path "$output/report.json") {
    Copy-Item "$output/report.json" "$durable/report.json"
}
foreach ($name in @('compile.log', 'javac-version.log', 'compiler.args', 'compiler-worker-build.log', 'verifier-build.log', 'verifier.log')) {
    if (Test-Path "$output/$name") { Copy-Item "$output/$name" "$durable/$name" }
}
if (Test-Path "$output/class-equivalence.json") {
    $proof = Get-Content "$output/class-equivalence.json" -Raw | ConvertFrom-Json
    $proof.PSObject.Properties.Remove('original_only')
    $proof | ConvertTo-Json -Depth 80 | Set-Content "$durable/class-equivalence.compact.json" -Encoding utf8
    $report = Get-Content "$output/report.json" -Raw | ConvertFrom-Json
    $generated = @($report.generated_class_entries | Sort-Object)
    $compared = @($proof.results.entry | Sort-Object)
    $difference = @(Compare-Object $generated $compared)
    if ($difference.Count -ne 0) { throw 'Generated/compared class scope differs' }
    [pscustomobject]@{run=$Run;exit=$exit;status=$report.status;selected=$proof.selected;matched=$proof.matched;mismatched=$proof.mismatched;unresolved=$proof.unresolved;every_generated_class_compared=$true}
} else {
    Get-Content "$durable/launcher.log"
    if (Test-Path "$durable/compile.log") { Get-Content "$durable/compile.log" }
    Write-Output "Run $Run exit $exit; no verifier report"
}
