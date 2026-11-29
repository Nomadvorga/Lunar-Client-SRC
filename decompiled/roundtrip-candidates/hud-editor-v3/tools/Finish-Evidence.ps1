$ErrorActionPreference = 'Stop'
$PSNativeCommandUseErrorActionPreference = $false
$root='D:/projects/Lunar-client-crack'
Set-Location $root
$p='decompiled/roundtrip-candidates/hud-editor-v3'
$w="$p/proof-workspace"
Add-Type -AssemblyName System.IO.Compression.FileSystem
$original=[IO.Compression.ZipFile]::OpenRead((Resolve-Path lunar-original.jar))
try {
  $entries=[Collections.Generic.HashSet[string]]::new()
  $sourceInventory=Get-Content "$p/evidence/source-provenance.json" -Raw | ConvertFrom-Json
  foreach ($s in $sourceInventory) {
    [void]$entries.Add("$($s.owner).class")
    foreach ($e in $original.Entries) {
      if ($e.FullName.StartsWith("$($s.owner)`$",[StringComparison]::Ordinal) -and $e.FullName.EndsWith('.class')) { [void]$entries.Add($e.FullName) }
    }
  }
  $manifest=Get-Content fabric-mod/tools/deobfuscation/roundtrip-batches/hud-editor-v3.json -Raw | ConvertFrom-Json
  foreach ($hidden in $manifest.hiddenClasspathClasses) { [void]$entries.Add($hidden.Replace('.','/')+'.class') }
  $runs=@(Get-ChildItem "$w/fabric-mod/build" -Directory)
  foreach ($run in $runs) {
    $report=Get-Content "$($run.FullName)/report.json" -Raw | ConvertFrom-Json
    foreach ($entry in $report.generated_class_entries) { [void]$entries.Add($entry) }
  }
  $originalInventory=foreach ($entry in @($entries | Sort-Object)) {
    $e=$original.GetEntry($entry)
    if ($null -eq $e) { throw "Original class missing: $entry" }
    $dest="$p/evidence/original-classes/$entry"
    New-Item -ItemType Directory -Force (Split-Path $dest) | Out-Null
    $inputStream=$e.Open()
    $outputStream=[IO.File]::Create([IO.Path]::GetFullPath($dest))
    try { $inputStream.CopyTo($outputStream) } finally { $inputStream.Dispose(); $outputStream.Dispose() }
    [ordered]@{entry=$entry;length=$e.Length;sha256=(Get-FileHash $dest -Algorithm SHA256).Hash.ToLowerInvariant()}
  }
  $originalInventory | ConvertTo-Json -Depth 8 | Set-Content "$p/evidence/original-class-hashes.json" -Encoding utf8
} finally { $original.Dispose() }
$javap='C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javap.exe'
foreach ($run in $runs) {
  $report=Get-Content "$($run.FullName)/report.json" -Raw | ConvertFrom-Json
  foreach ($entry in $report.generated_class_entries) {
    $alias=@($sourceInventory | Where-Object { "$($_.owner).class" -eq $entry })[0].alias
    if (!$alias) { $alias=($entry.Replace('/','_')) }
    & $javap '-J-Xmx256m' -classpath "$($run.FullName)/classes" -v -p -c -s $entry.Substring(0,$entry.Length-6).Replace('/','.') *> "$p/evidence/$($run.Name)/$alias.javap.txt"
    if ($LASTEXITCODE -ne 0) { throw "Rebuilt javap failed: $entry" }
  }
}
& node "$p/tools/Collect-Evidence.mjs"
if ($LASTEXITCODE -ne 0) { throw 'Evidence collection failed' }
$before=Get-Content "$p/evidence/protected-before.json" -Raw | ConvertFrom-Json
$after=@($before | ForEach-Object { [ordered]@{path=$_.path;sha256=(Get-FileHash $_.path -Algorithm SHA256).Hash.ToLowerInvariant();unchanged=($_.sha256 -eq (Get-FileHash $_.path -Algorithm SHA256).Hash.ToLowerInvariant())} })
$after | ConvertTo-Json -Depth 8 | Set-Content "$p/evidence/protected-after.json" -Encoding utf8
if (@($after | Where-Object { !$_.unchanged }).Count -ne 0) { throw 'Guarded inputs drifted; inspect retained hashes' }
$commands=@(
  [ordered]@{file='java.exe';path='C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe'},
  [ordered]@{file='javac.exe';path='C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javac.exe'},
  [ordered]@{file='java.exe';path='C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/java.exe'},
  [ordered]@{file='javap.exe';path=$javap}
)
@($commands | ForEach-Object { [ordered]@{path=$_.path;sha256=(Get-FileHash $_.path -Algorithm SHA256).Hash.ToLowerInvariant()} }) | ConvertTo-Json -Depth 8 | Set-Content "$p/evidence/toolchain-hashes.json" -Encoding utf8
