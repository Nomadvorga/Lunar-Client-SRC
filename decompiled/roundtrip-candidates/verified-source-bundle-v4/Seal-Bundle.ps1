#requires -Version 7.0
<# Terminal operation. Emits inventory SHA to stdout and does not write again. #>
[CmdletBinding()]
param([string]$RepoRoot = (Join-Path $PSScriptRoot '../../..'))
Set-StrictMode -Version Latest
$ErrorActionPreference = 'Stop'
$RepoRoot = [IO.Path]::GetFullPath($RepoRoot)
. (Join-Path $RepoRoot 'fabric-mod/tools/deobfuscation/MaterializeVerifiedSources.ps1') -LibraryOnly
$own = 'decompiled/roundtrip-candidates/verified-source-bundle-v4'
$inventoryRelative = "$own/final-sha256-inventory.json"
$inventoryPath = Join-Path $RepoRoot $inventoryRelative
Vsb-Require (-not (Test-Path $inventoryPath)) 'already sealed; stop without rewriting'
$freeze = Vsb-Json (Join-Path $RepoRoot "$own/freeze-result.json")
Vsb-Require ($freeze.status -ceq 'FROZEN') 'completed actual freeze required'
$audit = Vsb-Json (Join-Path $RepoRoot "$own/frozen-audit.json")
Vsb-Require ($audit.status -ceq 'PASS' -and $audit.originalClassBytesInCopiedDependencies -eq 0) 'completed independent bundle audit required'
$before = Vsb-Json (Join-Path $RepoRoot "$own/protected-inputs-before.json")
$protection = @(
    foreach ($r in $before.files) {
        [void](Vsb-CheckRef $RepoRoot $r)
        [ordered]@{ path = $r.path; beforeSha256 = $r.sha256; afterSha256 = $r.sha256; unchanged = $true }
    }
)
Vsb-NewJson (Join-Path $RepoRoot "$own/protected-inputs-final.json") ([ordered]@{ schema = 'verified-source-bundle-final-protection-v4'; allUnchanged = $true; files = $protection })
$out = $freeze.result.output
$outputInventory = Vsb-Json (Join-Path $RepoRoot "$out/inventory.json")
Vsb-Require ((Vsb-Hash (Join-Path $RepoRoot "$out/inventory.json")) -ceq $freeze.result.inventorySha256) 'frozen output inventory changed'
foreach ($f in $outputInventory.files) {
    [void](Vsb-CheckRef (Join-Path $RepoRoot $out) ([ordered]@{ path = $f.path; sha256 = $f.sha256 }))
}
$all = [Collections.Generic.List[string]]::new()
foreach ($f in (Get-ChildItem -LiteralPath (Join-Path $RepoRoot $own) -File -Recurse)) { $all.Add($f.FullName) }
$all.Add((Join-Path $RepoRoot 'fabric-mod/tools/deobfuscation/MaterializeVerifiedSources.ps1'))
$all.Add((Join-Path $RepoRoot 'fabric-mod/docs/deobfuscation/roundtrip/verified-source-bundle-v4.md'))
foreach ($f in (Get-ChildItem -LiteralPath (Join-Path $RepoRoot $out) -File -Recurse)) { $all.Add($f.FullName) }
$files = @(
    foreach ($p in @($all | Sort-Object -Unique -CaseSensitive)) {
        Vsb-NoLinks $p
        [ordered]@{ path = [IO.Path]::GetRelativePath($RepoRoot, $p).Replace('\','/'); sha256 = (Vsb-Hash $p); bytes = [IO.FileInfo]::new($p).Length }
    }
)
Vsb-NewJson $inventoryPath ([ordered]@{
    schema = 'verified-source-bundle-terminal-seal-v4'; status = 'SEALED_STOP'
    excludesOnly = @($inventoryRelative); files = $files
    covers = @('All owned authored scripts, docs, selection, dependency snapshots and durable evidence.', 'Every actual frozen source-bundle file, including its own inner inventory.')
    syntheticFixtureBuildRoot = (Vsb-Json (Join-Path $RepoRoot "$own/tests-result.json")).buildRoot
    syntheticFixtureFiles = 'Disposable fixtures only; durable tests-result.json is included. No fixture is a client verification result.'
    ordinaryClasses = 139; adaptedClasses = 7; originalJarExternalOnly = $true
    compilationPerformed = $false; oracleReexecuted = $false; clientExecuted = $false; gitInvoked = $false; networkUsed = $false
})
# Read-back the terminal inventory and verify it covers the exact enumerated files.
$sealed = Vsb-Json $inventoryPath
Vsb-Require ($sealed.files.Count -eq $files.Count) 'seal inventory read-back count mismatch'
foreach ($f in $sealed.files) { [void](Vsb-CheckRef $RepoRoot $f) }
[ordered]@{ status = 'SEALED_STOP'; inventory = $inventoryRelative; sha256 = (Vsb-Hash $inventoryPath); files = $files.Count; ordinaryClasses = 139; adaptedClasses = 7; output = $out } | ConvertTo-Json
