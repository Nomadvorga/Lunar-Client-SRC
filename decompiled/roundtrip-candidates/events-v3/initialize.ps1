$ErrorActionPreference = 'Stop'
$root = (Resolve-Path (Join-Path $PSScriptRoot '../../..')).Path
$scope = $PSScriptRoot
$ev = Join-Path $scope 'evidence'
if (Test-Path (Join-Path $ev 'protected-before.json')) { throw 'Initialization already completed; do not replay.' }
New-Item -ItemType Directory -Force -Path $ev | Out-Null
function Relative($path) { [IO.Path]::GetRelativePath($root, $path).Replace('\','/') }
$protected = @()
foreach ($rel in @('decompiled/roundtrip-candidates/events','decompiled/roundtrip-candidates/events-v2','decompiled/roundtrip-candidates/fps-v2/alias-experiment','fabric-mod/tools/deobfuscation')) {
    $protected += Get-ChildItem (Join-Path $root $rel) -Recurse -File | Where-Object { $_.Name -ne 'events-v3.json' } | ForEach-Object {
        [ordered]@{ path = Relative $_.FullName; bytes = $_.Length; sha256 = (Get-FileHash $_.FullName -Algorithm SHA256).Hash.ToLowerInvariant() }
    }
}
foreach ($rel in @('lunar-original.jar','fabric-mod/docs/deobfuscation/roundtrip/events.md','fabric-mod/docs/deobfuscation/roundtrip/events-v2.md')) {
    $p = Join-Path $root $rel
    $protected += [ordered]@{ path = $rel; bytes = (Get-Item $p).Length; sha256 = (Get-FileHash $p -Algorithm SHA256).Hash.ToLowerInvariant() }
}
$protected | ConvertTo-Json -Depth 8 | Set-Content (Join-Path $ev 'protected-before.json') -Encoding utf8NoBOM
$pkg = 'com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO'
foreach ($name in @('CRRRHIIOROHIIOHRHHHRHOHIHCROHC','ICOIIRIRRICCHHCCHRIHCHIROCOOHO')) {
    $src = Join-Path $root "decompiled/roundtrip-candidates/events-v2/blocked/$pkg/$name.java"
    foreach ($destRoot in @('sources','evidence/baseline-sources')) {
        $dest = Join-Path $scope "$destRoot/$pkg/$name.java"
        New-Item -ItemType Directory -Force -Path (Split-Path $dest) | Out-Null
        Copy-Item -LiteralPath $src -Destination $dest
    }
}
New-Item -ItemType Directory -Force -Path (Join-Path $scope 'tools'),(Join-Path $scope 'dependencies') | Out-Null
$copies = @(
    @('decompiled/roundtrip-candidates/fps-v2/alias-experiment/tools/FullStrictFacts.java','tools/FullStrictFacts.java'),
    @('decompiled/roundtrip-candidates/events-v2/evidence/InspectMetadata.java','tools/InspectMetadata.java'),
    @('decompiled/roundtrip-candidates/fps-v2/alias-experiment/dependencies/asm-9.8.jar','dependencies/asm-9.8.jar'),
    @('decompiled/roundtrip-candidates/fps-v2/alias-experiment/dependencies/asm-commons-9.8.jar','dependencies/asm-commons-9.8.jar'),
    @('decompiled/roundtrip-candidates/fps-v2/alias-experiment/dependencies/asm-tree-9.8.jar','dependencies/asm-tree-9.8.jar')
)
$copyEvidence = foreach ($binding in $copies) {
    $from = Join-Path $root $binding[0]
    $to = Join-Path $scope $binding[1]
    Copy-Item -LiteralPath $from -Destination $to
    $a = (Get-FileHash $from).Hash.ToLowerInvariant()
    $b = (Get-FileHash $to).Hash.ToLowerInvariant()
    if ($a -ne $b) { throw 'Copy hash mismatch' }
    [ordered]@{ original = $binding[0]; copy = Relative $to; sha256 = $a; byteIdentical = $true }
}
$copyEvidence | ConvertTo-Json -Depth 8 | Set-Content (Join-Path $ev 'copied-tools-dependencies.json') -Encoding utf8NoBOM
$guidance = [ordered]@{
    checked = @('D:/AGENTS.md','D:/projects/AGENTS.md','D:/projects/Lunar-client-crack/AGENTS.md','workspace recursive **/AGENTS.md')
    found = @()
    priorNotesRead = @('fabric-mod/docs/deobfuscation/roundtrip/events.md','fabric-mod/docs/deobfuscation/roundtrip/events-v2.md','decompiled/roundtrip-candidates/fps-v2/alias-experiment/README.md')
    requestedStandaloneSyntheticApiCompilerFound = $false
    actualAvailableWorker = 'fabric-mod/tools/deobfuscation/SyntheticApiCompiler.java'
    workerNotNeededForCurrentSelectedMethods = $true
}
$guidance | ConvertTo-Json -Depth 8 | Set-Content (Join-Path $ev 'guidance.json') -Encoding utf8NoBOM
Write-Output "Initialized only $scope; protected $($protected.Count) preexisting file occurrences."
