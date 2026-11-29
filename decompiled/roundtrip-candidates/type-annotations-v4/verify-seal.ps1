$ErrorActionPreference = 'Stop'
$root = [IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../..'))
$scope = 'decompiled/roundtrip-candidates/type-annotations-v4'
$manifest = Join-Path $root "$scope/SHA256-INVENTORY.json"
$seal = Get-Content -LiteralPath $manifest -Raw | ConvertFrom-Json
if (-not $seal.sealed -or $seal.strict_match_proven -or $seal.runtime -or $seal.whole) { throw 'Invalid seal flags.' }
foreach ($file in $seal.files) {
    $path = Join-Path $root $file.path
    if ((Get-FileHash -LiteralPath $path -Algorithm SHA256).Hash.ToLowerInvariant() -ne $file.sha256 -or (Get-Item -LiteralPath $path).Length -ne $file.bytes) { throw "Inventory mismatch: $($file.path)" }
}
$protected = Get-Content -LiteralPath (Join-Path $root "$scope/evidence/protected-before.json") -Raw | ConvertFrom-Json
foreach ($file in $protected.files) {
    if ((Get-FileHash -LiteralPath (Join-Path $root $file.path) -Algorithm SHA256).Hash.ToLowerInvariant() -ne $file.sha256) { throw "Protected input changed: $($file.path)" }
}
# Detect any new file after sealing, not only modifications of inventoried files.
$expected = @{}; foreach ($file in $seal.files) { $expected[$file.path] = $true }
foreach ($directory in @($scope,'fabric-mod/build/deobfuscation/roundtrip-agent-type-annotations-v4')) {
    foreach ($file in Get-ChildItem -LiteralPath (Join-Path $root $directory) -File -Recurse) {
        $rel = [IO.Path]::GetRelativePath($root,$file.FullName).Replace('\','/')
        if ($rel -ne "$scope/SHA256-INVENTORY.json" -and -not $expected.ContainsKey($rel)) { throw "New file after seal: $rel" }
    }
}
[ordered]@{seal_path="$scope/SHA256-INVENTORY.json"; sha256=(Get-FileHash -LiteralPath $manifest -Algorithm SHA256).Hash.ToLowerInvariant(); files_verified=$seal.files.Count; protected_verified=$protected.files.Count; further_writes=0} | ConvertTo-Json
exit 0
