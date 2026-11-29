param(
  [Parameter(Mandatory=$true)][string]$Manifest,
  [Parameter(Mandatory=$true)][string]$Run
)
$ErrorActionPreference = 'Stop'
$PSNativeCommandUseErrorActionPreference = $false
$root = 'D:/projects/Lunar-client-crack'
Set-Location $root
$p = 'decompiled/roundtrip-candidates/hud-editor-v3'
$w = "$p/proof-workspace"
if ($Run -notmatch '^[a-z0-9-]+$') { throw 'Invalid run name' }
$durable = "$p/evidence/$Run"
$output = "$w/fabric-mod/build/$Run"
if (Test-Path $output) { throw 'Run output must be fresh' }
$priorRuns = @(Get-ChildItem "$w/fabric-mod/build" -Directory -ErrorAction SilentlyContinue)
if ($priorRuns.Count -ge 5) { throw 'Five-trial limit reached' }
$batch = Get-Content $Manifest -Raw | ConvertFrom-Json
if ($batch.sources.Count -gt 8) { throw 'Source limit exceeded' }
# Mirror only explicit inputs inside the private workspace. No shared build writes.
$inputs = @($Manifest) + @($batch.sources | ForEach-Object { "$($batch.sourceRoot)/$_" }) + @($batch.classpath | Where-Object { $_ -ne 'lunar-original.jar' })
foreach ($inputFile in $inputs) {
  $dest = "$w/$inputFile"
  New-Item -ItemType Directory -Force (Split-Path $dest) | Out-Null
  Copy-Item $inputFile $dest -Force
}
foreach ($tool in @('OriginalRoundtrip.java','OriginalSourceCompiler.java','RecoveredClassVerifier.java')) {
  $src = "fabric-mod/tools/deobfuscation/$tool"
  if ((Get-FileHash $src).Hash -ne (Get-FileHash "$w/$src").Hash) { throw "Shared tool changed: $tool" }
}
New-Item -ItemType Directory -Force $durable | Out-Null
Copy-Item $Manifest "$durable/manifest.json"
$snap = "$durable/sources"
foreach ($s in $batch.sources) {
  New-Item -ItemType Directory -Force (Split-Path "$snap/$s") | Out-Null
  Copy-Item "$($batch.sourceRoot)/$s" "$snap/$s"
}
$java='C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe'
$javac='C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javac.exe'
$arguments=@('-Xmx768m',"$root/$w/fabric-mod/tools/deobfuscation/OriginalRoundtrip.java",'--workspace-root',"$root/$w",'--manifest',"$root/$w/$Manifest",'--output',"$root/$output",'--javac',$javac,'--timeout-seconds','180')
@{executable=$java;arguments=$arguments;working_directory=$root;private_workspace=$w} | ConvertTo-Json -Depth 12 | Set-Content "$durable/launcher-command.json" -Encoding utf8
& $java @arguments *> "$durable/launcher.log"
$exit=$LASTEXITCODE
@{exit_code=$exit} | ConvertTo-Json | Set-Content "$durable/exit.json" -Encoding utf8
foreach ($name in @('report.json','compile.log','javac-version.log','compiler.args','compiler-worker.args','compiler-worker-build.log','verifier-build.log','verifier.log')) {
  if (Test-Path "$output/$name") { Copy-Item "$output/$name" "$durable/$name" }
}
if (Test-Path "$output/class-equivalence.json") {
  $proof=Get-Content "$output/class-equivalence.json" -Raw | ConvertFrom-Json
  $proof.PSObject.Properties.Remove('original_only')
  $proof | ConvertTo-Json -Depth 90 | Set-Content "$durable/class-equivalence.compact.json" -Encoding utf8
  $report=Get-Content "$output/report.json" -Raw | ConvertFrom-Json
  $generated=@($report.generated_class_entries | Sort-Object)
  $compared=@($proof.results.entry | Sort-Object)
  if (@(Compare-Object $generated $compared).Count -ne 0) { throw 'Not every emitted class was verified' }
  [pscustomobject]@{run=$Run;exit=$exit;status=$report.status;selected=$proof.selected;matched=$proof.matched;mismatched=$proof.mismatched;unresolved=$proof.unresolved;every_generated_class_compared=$true}
} else {
  Get-Content "$durable/launcher.log"
  if (Test-Path "$durable/compile.log") { Get-Content "$durable/compile.log" }
}
