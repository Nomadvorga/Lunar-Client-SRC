. "$PSScriptRoot/common.ps1"
if (Test-Path "$Own/inventory.json") { throw 'Already sealed; no writes or replay.' }
$Doc='fabric-mod/docs/deobfuscation/roundtrip/apollo-protobuf-v6.md'
foreach ($p in @("$Own/RESULT.md","$Own/protected-hashes.json","$Own/evidence/evidence.json",$Doc)) { if (-not (Test-Path $p)) { throw "Missing terminal artifact $p" } }
$Protected=Get-Content "$Own/protected-hashes.json" -Raw | ConvertFrom-Json
foreach ($p in $Protected.inputs) { if ((Hash $p.path) -ne $p.before_sha256) { throw "Protected input changed $($p.path)" } }
$Paths=@(@(Get-ChildItem $Own -File -Recurse | ForEach-Object {Rel $_.FullName})+@($Doc) | Sort-Object -Unique)
$Rows=@($Paths | ForEach-Object {[ordered]@{path=$_;bytes=(Get-Item -LiteralPath $_).Length;sha256=Hash $_}})
Save "$Own/inventory.json" ([ordered]@{schema='apollo-protobuf-v6-terminal-inventory-v1';scope=$Own;documentation=$Doc;registered_manifest=$null;manifest_reason='No complete passing source closure; optional registered manifest intentionally absent.';excluded_self="$Own/inventory.json";artifact_count=$Rows.Count;artifacts=$Rows})
$Check=Get-Content "$Own/inventory.json" -Raw | ConvertFrom-Json
foreach ($a in $Check.artifacts) { if ((Hash $a.path) -ne $a.sha256 -or (Get-Item -LiteralPath $a.path).Length -ne $a.bytes) { throw 'Terminal inventory readback mismatch.' } }
$Actual=@(@(Get-ChildItem $Own -File -Recurse | ForEach-Object {Rel $_.FullName} | Where-Object {$_ -ne "$Own/inventory.json"})+@($Doc) | Sort-Object -Unique)
if (@(Compare-Object -ReferenceObject @($Check.artifacts.path) -DifferenceObject $Actual -CaseSensitive).Count -ne 0) { throw 'Terminal inventory coverage mismatch.' }
Write-Output "SEALED artifacts=$($Rows.Count) inventory_sha256=$(Hash "$Own/inventory.json") protected=$($Protected.inputs.Count) new_ordinary=0 new_adapted=0"
