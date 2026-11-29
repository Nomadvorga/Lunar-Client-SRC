$ErrorActionPreference = 'Stop'
Set-StrictMode -Version Latest
$Root = [IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../..'))
Set-Location $Root
$Own = 'decompiled/roundtrip-candidates/apollo-options-v5'
$InventoryPath = "$Own/inventory.json"
if (Test-Path $InventoryPath) { throw 'Final inventory already exists; evidence is sealed.' }
function Hash([string]$Path) { (Get-FileHash -LiteralPath $Path -Algorithm SHA256).Hash.ToLowerInvariant() }
function Rel([string]$Path) { [IO.Path]::GetRelativePath($Root,[IO.Path]::GetFullPath($Path)).Replace('\','/') }
$Evidence = Get-Content "$Own/evidence/evidence.json" -Raw | ConvertFrom-Json
if ($Evidence.new_ordinary_count -ne 30 -or $Evidence.new_adapted_count -ne 0 -or -not $Evidence.protected_inputs_unchanged) { throw 'Evidence precondition failed.' }
$AcceptedPath = "$Own/evidence/accepted-entries.json"
if (Test-Path $AcceptedPath) { throw 'Unexpected pre-existing accepted-entry seal artifact.' }
[ordered]@{schema='apollo-options-v5-accepted-entries-v1';ordinary_count=30;adapted_count=0;ordinary=$Evidence.accepted_entries;adapted=@();manifest=$Evidence.manifest;manifest_sha256=$Evidence.manifest_sha256;complete_source_closures=$true;ordinary_baseline_overlap=@();adapted_baseline_overlap=@();historical_holder_overlap=@()} | ConvertTo-Json -Depth 100 | Set-Content $AcceptedPath -Encoding utf8NoBOM
$Protected = Get-Content "$Own/protected-hashes.json" -Raw | ConvertFrom-Json
foreach ($Input in $Protected.inputs) { if ((Hash $Input.path) -ne $Input.before_sha256) { throw "Protected input changed at seal: $($Input.path)" } }
foreach ($Trial in $Evidence.trials) {
    if ((Hash $Trial.strict_report) -ne $Trial.strict_report_sha256 -or (Hash $Trial.classes_archive) -ne $Trial.classes_archive_sha256) { throw 'Trial payload changed before seal.' }
}
$Additional = @('fabric-mod/tools/deobfuscation/roundtrip-batches/apollo-options-v5.json','fabric-mod/docs/deobfuscation/roundtrip/apollo-options-v5.md')
$Paths = @(@(Get-ChildItem $Own -Recurse -File | ForEach-Object {Rel $_.FullName}) + $Additional | Sort-Object -Unique)
if (@($Paths | Where-Object {$_ -match '/build/|\.class$'}).Count -gt 0) { throw 'Loose class or ignored build path in durable inventory.' }
$Artifacts = @($Paths | ForEach-Object {[ordered]@{path=$_;sha256=Hash $_;bytes=(Get-Item -LiteralPath $_).Length}})
[ordered]@{schema='apollo-options-v5-terminal-inventory-v1';date='2026-11-29';root=$Own;self_excluded=$InventoryPath;artifact_count=$Artifacts.Count;artifacts=$Artifacts;protected_inputs_unchanged=$true;durable_write_scope=@($Own)+$Additional;sealed=$true} | ConvertTo-Json -Depth 100 | Set-Content $InventoryPath -Encoding utf8NoBOM
$Readback = Get-Content $InventoryPath -Raw | ConvertFrom-Json
foreach ($Artifact in $Readback.artifacts) { if ((Hash $Artifact.path) -ne $Artifact.sha256 -or (Get-Item $Artifact.path).Length -ne $Artifact.bytes) { throw "Inventory readback mismatch: $($Artifact.path)" } }
Write-Output "Sealed and read back $($Readback.artifact_count) durable artifacts."
Write-Output "inventory.json SHA256 $(Hash $InventoryPath)"
Write-Output "accepted-entries.json SHA256 $(Hash $AcceptedPath)"
Write-Output "RESULT.md SHA256 $(Hash "$Own/RESULT.md")"
Write-Output "protected-hashes.json SHA256 $(Hash "$Own/protected-hashes.json")"
