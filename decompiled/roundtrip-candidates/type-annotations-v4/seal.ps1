$ErrorActionPreference = 'Stop'
$root = [IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../..'))
Set-Location -LiteralPath $root
$scope = 'decompiled/roundtrip-candidates/type-annotations-v4'
$build = 'fabric-mod/build/deobfuscation/roundtrip-agent-type-annotations-v4'
$manifest = "$scope/SHA256-INVENTORY.json"
if (Test-Path -LiteralPath $manifest) { throw 'Already sealed; no writes permitted. Use verify-seal.ps1.' }
$summary = Get-Content -LiteralPath "$scope/evidence/summary.json" -Raw | ConvertFrom-Json
$tests = Get-Content -LiteralPath "$scope/evidence/tests-summary.json" -Raw | ConvertFrom-Json
if ($summary.selected_real_scopes -ne 2 -or -not $summary.protected_unchanged -or $tests.last_observation_failures -ne 0) { throw 'Measurements are incomplete.' }
if ($summary.strict_match_proven -or $summary.runtime -or $summary.whole) { throw 'Forbidden proof claim.' }
$paths = @('fabric-mod/tools/deobfuscation/TypeAnnotationAudit.java','fabric-mod/docs/deobfuscation/roundtrip/type-annotations-v4.md')
$paths += @(Get-ChildItem -LiteralPath $scope,$build -Recurse -File | ForEach-Object { [IO.Path]::GetRelativePath($root,$_.FullName).Replace('\','/') })
$records = @($paths | Sort-Object -Unique | Where-Object { $_ -ne $manifest } | ForEach-Object {
    [ordered]@{path=$_; sha256=(Get-FileHash -LiteralPath $_ -Algorithm SHA256).Hash.ToLowerInvariant(); bytes=(Get-Item -LiteralPath $_).Length}
})
$value = [ordered]@{
    schema='type-annotations-v4-final-sha256-inventory-and-seal'; sealed=$true;
    inventory_excludes_itself=$true; scope='Only new TypeAnnotationAudit.java, type-annotations-v4 candidate tree, exact type-annotations-v4.md, and dedicated build tree';
    strict_match_proven=$false; runtime=$false; whole=$false;
    no_further_writes_after_this_inventory=$true; files=$records
}
# FINAL WRITE. Everything below this point is read-only, including verification.
[IO.File]::WriteAllText((Join-Path $root $manifest), ($value | ConvertTo-Json -Depth 100) + "`n", [Text.UTF8Encoding]::new($false))
& "$PSScriptRoot/verify-seal.ps1"
if ($LASTEXITCODE -ne 0) { throw 'Seal verification failed.' }
