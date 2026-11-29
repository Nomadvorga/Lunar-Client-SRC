param(
    [Parameter(Mandatory=$true)][ValidatePattern('^[a-z][a-z0-9-]+$')][string]$Name,
    [switch]$AdaptSynthetic,
    [string]$Manifest = 'fabric-mod/tools/deobfuscation/roundtrip-batches/coordinates-v3.json'
)
$ErrorActionPreference = 'Stop'
$root = (Resolve-Path (Join-Path $PSScriptRoot '../../..')).Path
Set-Location $root
$java21 = 'C:\Program Files\Eclipse Adoptium\jdk-21.0.11.10-hotspot\bin\java.exe'
$javac21 = 'C:\Program Files\Eclipse Adoptium\jdk-21.0.11.10-hotspot\bin\javac.exe'
$java17 = 'C:\Program Files\Eclipse Adoptium\jdk-17.0.19.10-hotspot\bin\java.exe'
$javac17 = 'C:\Program Files\Eclipse Adoptium\jdk-17.0.19.10-hotspot\bin\javac.exe'
$output = Join-Path $root "fabric-mod/build/deobfuscation/roundtrip-agent-coordinates-v3/$Name"
$durable = Join-Path $PSScriptRoot "evidence/$Name"
if ((Test-Path $output) -or (Test-Path $durable)) { throw 'Choose a fresh trial name; old outputs are immutable.' }
$manifestPath = (Resolve-Path $Manifest).Path
$batch = Get-Content -Raw $manifestPath | ConvertFrom-Json
New-Item -ItemType Directory -Path $durable -Force | Out-Null
Copy-Item $manifestPath (Join-Path $durable 'manifest.json')
foreach ($source in $batch.sources) {
    $target = Join-Path $durable "sources/$source"
    New-Item -ItemType Directory -Path (Split-Path $target) -Force | Out-Null
    Copy-Item (Join-Path (Join-Path $root $batch.sourceRoot) $source) $target
}
$command = @($java21, '-Xmx768m', 'fabric-mod/tools/deobfuscation/OriginalRoundtrip.java', '--workspace-root', '.', '--manifest', $Manifest, '--output', $output, '--javac', $javac17)
if (-not $AdaptSynthetic) {
    & $command[0] $command[1..($command.Count - 1)]
    $exit = $LASTEXITCODE
    $command | ConvertTo-Json | Set-Content -Encoding utf8NoBOM (Join-Path $durable 'coordinator-command.json')
} else {
    throw 'Synthetic adaptation must be separately defined and hash-pinned; never silently adapt the plain manifest.'
}
foreach ($file in @('report.json', 'compiler.args', 'compile.log', 'javac-version.log', 'class-equivalence.log', 'compiler-worker-build.log', 'compiler-worker.args')) {
    $path = Join-Path $output $file
    if (Test-Path $path) { Copy-Item $path (Join-Path $durable $file) }
}
$comparison = Join-Path $output 'class-equivalence.json'
if (Test-Path $comparison) {
    $strict = Get-Content -Raw $comparison | ConvertFrom-Json -AsHashtable
    $strict.Remove('original_only') | Out-Null
    $strict.original_only_name_list_omitted = $true
    $strict | ConvertTo-Json -Depth 100 | Set-Content -Encoding utf8NoBOM (Join-Path $durable 'strict-selected.json')
}
$report = Get-Content -Raw (Join-Path $output 'report.json') | ConvertFrom-Json
[ordered]@{ name=$Name; coordinator_exit=$exit; status=$report.status; compile_exit=$report.compile_exit; selected=$report.selected; matched=$report.matched; mismatched=$report.mismatched; generated=$report.generated_class_entries; output=$output } | ConvertTo-Json -Depth 20
