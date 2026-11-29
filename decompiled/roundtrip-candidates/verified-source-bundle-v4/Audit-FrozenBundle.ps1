#requires -Version 7.0
<# Independent read-back only: inventories, exact scope and original-byte guard. #>
[CmdletBinding()]
param([string]$RepoRoot = (Join-Path $PSScriptRoot '../../..'))
Set-StrictMode -Version Latest
$ErrorActionPreference = 'Stop'
$RepoRoot = [IO.Path]::GetFullPath($RepoRoot)
. (Join-Path $RepoRoot 'fabric-mod/tools/deobfuscation/MaterializeVerifiedSources.ps1') -LibraryOnly
$own = 'decompiled/roundtrip-candidates/verified-source-bundle-v4'
$target = Join-Path $RepoRoot "$own/frozen-audit.json"
Vsb-Require (-not (Test-Path $target)) 'frozen bundle audit already completed'
$freeze = Vsb-Json (Join-Path $RepoRoot "$own/freeze-result.json")
$out = $freeze.result.output
$bundleManifest = Vsb-Json (Join-Path $RepoRoot "$out/selection.json")
$index = Vsb-Json (Join-Path $RepoRoot "$out/inventory.json")
$allFiles = @(Get-ChildItem -LiteralPath (Join-Path $RepoRoot $out) -File -Recurse)
Vsb-Require ($allFiles.Count -eq ($index.files.Count + 1)) 'unexpected/uninventoried generated files'
foreach ($f in $index.files) { [void](Vsb-CheckRef (Join-Path $RepoRoot $out) $f) }
Vsb-Require (@($allFiles | Where-Object Extension -eq '.class').Count -eq 0) 'classfile leaked into bundle'
$ordinary = @($bundleManifest.classes | Where-Object pipeline -eq ordinary | ForEach-Object entry | Sort-Object -CaseSensitive)
$adapted = @($bundleManifest.classes | Where-Object pipeline -eq adapted | ForEach-Object entry | Sort-Object -CaseSensitive)
$ledger = Vsb-Json (Vsb-CheckRef $RepoRoot $bundleManifest.ordinaryBaseline)
Vsb-Require (($ordinary -join "`n") -ceq (@($ledger.structurally_matched_entries_any_batch | Sort-Object -CaseSensitive) -join "`n")) '139-class ordinary identities changed'
Vsb-Require ($ordinary.Count -eq 139 -and $adapted.Count -eq 7 -and @($ordinary + $adapted | Sort-Object -Unique -CaseSensitive).Count -eq 146) 'class identities overlap or are missing'
$sourceCopies = @($bundleManifest.files | Where-Object role -eq source)
Vsb-Require ($sourceCopies.Count -eq @($bundleManifest.classes.source.path | Sort-Object -Unique -CaseSensitive).Count) 'selected compilation-unit count mismatch'
$jarRows = [Collections.Generic.List[object]]::new()
$originalZip = [IO.Compression.ZipFile]::OpenRead((Vsb-CheckRef $RepoRoot $bundleManifest.originalJar))
try {
    $originalEntries = @{}
    foreach ($entry in $originalZip.Entries) {
        if ($entry.FullName.EndsWith('.class', [StringComparison]::Ordinal)) { $originalEntries[$entry.FullName] = $entry }
    }
    foreach ($dependency in @($bundleManifest.files | Where-Object { $_.role -eq 'dependency' -and $_.path.EndsWith('.jar') })) {
        $p = Vsb-Path (Join-Path $RepoRoot $out) $dependency.destination -MustExist
        Vsb-Require ((Vsb-Hash $p) -ceq $dependency.sha256 -and $dependency.sha256 -cne $bundleManifest.originalJar.sha256) 'dependency mismatch/original JAR copied'
        $zip = [IO.Compression.ZipFile]::OpenRead($p)
        $classCount = 0
        $overlap = 0
        $equalBytes = 0
        try {
            foreach ($entry in $zip.Entries) {
                if (-not $entry.FullName.EndsWith('.class', [StringComparison]::Ordinal)) { continue }
                $classCount++
                if (-not $originalEntries.ContainsKey($entry.FullName)) { continue }
                $overlap++
                $originalStream = $originalEntries[$entry.FullName].Open()
                $dependencyStream = $entry.Open()
                try {
                    $a = [Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($originalStream))
                    $b = [Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($dependencyStream))
                    if ($a -ceq $b) { $equalBytes++ }
                } finally { $originalStream.Dispose(); $dependencyStream.Dispose() }
            }
        } finally { $zip.Dispose() }
        Vsb-Require ($equalBytes -eq 0) "original class bytes found in copied dependency: $($dependency.path)"
        $jarRows.Add([ordered]@{ path = $dependency.destination; sha256 = $dependency.sha256; thirdPartyClassEntries = $classCount; sameNamesAsOriginal = $overlap; byteIdenticalOriginalClasses = $equalBytes })
    }
} finally { $originalZip.Dispose() }
Vsb-NewJson $target ([ordered]@{
    schema = 'verified-source-bundle-independent-readback-v4'; status = 'PASS'
    output = $out; ordinaryClasses = 139; adaptedClasses = 7; distinctIdentities = 146
    sourceUnits = $sourceCopies.Count; exactOrdinaryBaselinePreserved = $true
    everyGeneratedFileInventoriedAndHashed = $true; looseClassFiles = 0
    originalJarExternalOnly = $true; originalClassBytesInCopiedDependencies = 0
    thirdPartyDependencies = @($jarRows); verificationMethod = 'Read-only JSON/hash/class-name inventory and ZIP stream SHA comparison; no JVM, compiler, strict oracle or client execution.'
})
[ordered]@{ status = 'PASS'; sourceUnits = $sourceCopies.Count; thirdPartyJars = $jarRows.Count; receipt = "$own/frozen-audit.json" } | ConvertTo-Json
