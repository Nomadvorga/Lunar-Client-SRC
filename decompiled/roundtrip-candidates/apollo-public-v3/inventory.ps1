$ErrorActionPreference = 'Stop'
$root = (Resolve-Path (Join-Path $PSScriptRoot '../../..')).Path
$inventory = Join-Path $PSScriptRoot 'evidence/artifact-hashes.json'
$paths = @(Get-ChildItem $PSScriptRoot -File -Recurse | Where-Object { $_.FullName -ne $inventory } | ForEach-Object { $_.FullName }) + @((Join-Path $root 'fabric-mod/tools/deobfuscation/roundtrip-batches/apollo-public-v3.json'),(Join-Path $root 'fabric-mod/docs/deobfuscation/roundtrip/apollo-public-v3.md'))
$records = @($paths | Sort-Object | ForEach-Object { if (-not (Test-Path $_)) { throw ('Required owned artifact missing: ' + $_) }; [ordered]@{ path = $_.Substring($root.Length + 1).Replace('\','/'); bytes = (Get-Item $_).Length; sha256 = (Get-FileHash -Algorithm SHA256 $_).Hash.ToLowerInvariant() } })
ConvertTo-Json -InputObject ([ordered]@{ schema = 'apollo-public-v3-artifact-inventory-v1'; excludes = @('This self-referential hash inventory only.','Disposable fabric-mod/build outputs are recorded in trial and final evidence rather than copied here.'); artifactCount = $records.Count; artifacts = $records }) -Depth 10 | Set-Content -Encoding utf8NoBOM $inventory
Write-Output ('inventoriedArtifacts=' + $records.Count)
