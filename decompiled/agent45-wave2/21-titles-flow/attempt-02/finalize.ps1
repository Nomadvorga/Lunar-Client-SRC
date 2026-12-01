$ErrorActionPreference = 'Stop'
$started = [DateTimeOffset]::UtcNow.ToString('o')
$root = 'D:/projects/Lunar-client-crack'
$attempt = Join-Path $root 'decompiled/agent45-wave2/21-titles-flow/attempt-02'
$evidence = Join-Path $attempt 'evidence'
function Hash-File([string]$path) { (Get-FileHash -LiteralPath $path -Algorithm SHA256).Hash.ToLowerInvariant() }
function Resolve-Input([string]$path) { if ([System.IO.Path]::IsPathRooted($path)) { $path } else { Join-Path $root $path } }
$unchanged = [System.Collections.Generic.List[object]]::new()
foreach ($manifest in @('inputs-before.json', 'index-inputs-before.json', 'partial-attempt-before.json')) {
    $facts = @(Get-Content -LiteralPath (Join-Path $evidence $manifest) -Raw | ConvertFrom-Json)
    foreach ($fact in $facts) {
        $hash = Hash-File (Resolve-Input $fact.path)
        $unchanged.Add([ordered]@{ manifest = $manifest; path = $fact.path; expectedSha256 = $fact.sha256; actualSha256 = $hash; matches = $fact.sha256 -eq $hash })
    }
}
if (@($unchanged | Where-Object { -not $_.matches }).Count -ne 0) { throw 'Frozen input or preserved-partial hash changed' }
$excluded = @('inventory.json', 'inventory-verification.json')
$payloads = [System.Collections.Generic.List[object]]::new()
$jsonParsed = [System.Collections.Generic.List[string]]::new()
foreach ($file in @(Get-ChildItem -LiteralPath $attempt -Recurse -File | Sort-Object FullName)) {
    $relative = [System.IO.Path]::GetRelativePath($attempt, $file.FullName).Replace('\', '/')
    if ($excluded -contains $relative) { continue }
    if ($file.Extension -eq '.json') { $null = Get-Content -LiteralPath $file.FullName -Raw | ConvertFrom-Json; $jsonParsed.Add($relative) }
    $payloads.Add([ordered]@{ path = $relative; size = $file.Length; sha256 = (Hash-File $file.FullName) })
}
$inventoryPath = Join-Path $attempt 'inventory.json'
$createdPaths = @($payloads | ForEach-Object { 'decompiled/agent45-wave2/21-titles-flow/attempt-02/' + $_.path })
$createdPaths += @($excluded | ForEach-Object { 'decompiled/agent45-wave2/21-titles-flow/attempt-02/' + $_ })
[ordered]@{ schemaVersion = 1; scope = 'decompiled/agent45-wave2/21-titles-flow/attempt-02/'; exactCreatedFiles = @($createdPaths | Sort-Object); hashedPayloadFiles = @($payloads); selfHashExclusions = $excluded; reasonForExclusions = 'Avoid recursive self-hashing. inventory-verification.json stores the SHA-256 of inventory.json; neither ledger claims to hash itself.' } | ConvertTo-Json -Depth 10 | Set-Content -LiteralPath $inventoryPath -Encoding utf8
$inventory = Get-Content -LiteralPath $inventoryPath -Raw | ConvertFrom-Json
$mismatches = @($inventory.hashedPayloadFiles | Where-Object { (Hash-File (Join-Path $attempt $_.path)) -ne $_.sha256 })
$missing = @($inventory.exactCreatedFiles | Where-Object { -not (Test-Path -LiteralPath (Join-Path $root $_) -PathType Leaf) -and -not $_.EndsWith('/inventory-verification.json') })
if ($mismatches.Count -ne 0 -or $missing.Count -ne 0) { throw 'Inventory verification failed' }
$result = Get-Content -LiteralPath (Join-Path $attempt 'result.json') -Raw | ConvertFrom-Json
$witnesses = Get-Content -LiteralPath (Join-Path $evidence 'method-witnesses.json') -Raw | ConvertFrom-Json
if ($result.measurements.verifiedMethods -ne $witnesses.indexCorroboration.verifiedMethods -or $result.measurements.verifiedPcOperands -ne $witnesses.indexCorroboration.verifiedPcOperands) { throw 'Result/witness count mismatch' }
$verification = [ordered]@{ command = "& './decompiled/agent45-wave2/21-titles-flow/attempt-02/finalize.ps1'"; workdir = $root; scriptSha256 = (Hash-File $PSCommandPath); startedUtc = $started; endedUtc = [DateTimeOffset]::UtcNow.ToString('o'); inventorySha256 = (Hash-File $inventoryPath); checksPassed = $true; exactCreatedFileCount = $createdPaths.Count; hashedPayloadFileCount = $payloads.Count; payloadHashMismatches = $mismatches.Count; missingPayloadFiles = $missing.Count; jsonPayloadsParsed = @($jsonParsed); frozenInputAndPartialChecks = @($unchanged); frozenHashMismatches = 0; witnessCountsAgreeWithResult = $true; staticOnly = $true }
$verification | ConvertTo-Json -Depth 12 | Set-Content -LiteralPath (Join-Path $attempt 'inventory-verification.json') -Encoding utf8
$null = Get-Content -LiteralPath (Join-Path $attempt 'inventory-verification.json') -Raw | ConvertFrom-Json
$actualPaths = @(Get-ChildItem -LiteralPath $attempt -Recurse -File | ForEach-Object { [System.IO.Path]::GetRelativePath($root, $_.FullName).Replace('\', '/') } | Sort-Object)
if (@(Compare-Object -ReferenceObject @($createdPaths | Sort-Object) -DifferenceObject $actualPaths).Count -ne 0) { throw 'Final path inventory mismatch' }
[ordered]@{ checksPassed = $true; createdFiles = $createdPaths.Count; hashedPayloadFiles = $payloads.Count; frozenInputAndPartialChecks = $unchanged.Count; frozenHashMismatches = 0; payloadHashMismatches = 0; missingFiles = 0; inventorySha256 = $verification.inventorySha256; report = 'decompiled/agent45-wave2/21-titles-flow/attempt-02/REPORT.md'; result = 'decompiled/agent45-wave2/21-titles-flow/attempt-02/result.json' } | ConvertTo-Json -Depth 8
