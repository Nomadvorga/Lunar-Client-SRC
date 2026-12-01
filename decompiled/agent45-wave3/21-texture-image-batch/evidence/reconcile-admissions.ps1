$ErrorActionPreference = 'Stop'

$repo = (Resolve-Path (Join-Path $PSScriptRoot '..\..\..\..')).Path
$task = (Resolve-Path (Join-Path $PSScriptRoot '..')).Path
$v8Path = Join-Path $repo 'decompiled\roundtrip-candidates\cycle-index-v8\class-index.json'
$v9Root = Join-Path $repo 'decompiled\roundtrip-candidates\coordinator-admissions-v9'
$v10Root = Join-Path $repo 'decompiled\roundtrip-candidates\coordinator-admissions-v10'
$headPath = Join-Path $v10Root 'admissions-020.json'
$headIdentitiesPath = Join-Path $task 'evidence\admitted-identities-head020.json'
$jarPath = Join-Path $repo 'lunar-original.jar'
$outputPath = Join-Path $PSScriptRoot 'admission-reconciliation.json'

function Hash-File([string]$path) {
    return (Get-FileHash -Algorithm SHA256 -LiteralPath $path).Hash.ToLowerInvariant()
}

function Rows-FromContribution($document, [string]$path) {
    foreach ($key in @('classes', 'accepted', 'entries', 'rows')) {
        $property = $document.psobject.Properties[$key]
        if ($null -ne $property -and $null -ne $property.Value -and $property.Value -is [System.Collections.IEnumerable] -and -not ($property.Value -is [string])) {
            return ,@($property.Value)
        }
    }
    throw "No identity array in contribution: $path"
}

function Pipeline-Of($row, [string]$path) {
    $label = $null
    foreach ($key in @('pipeline', 'classification', 'class')) {
        $property = $row.psobject.Properties[$key]
        if ($null -ne $property) { $label = [string]$property.Value; break }
    }
    if ($label -match '^ordinary($|-)' -or $label -eq 'ordinary') { return 'ordinary' }
    if ($label -match '^adapted($|-)' -or $label -eq 'adapted') { return 'adapted' }
    throw "Unsupported pipeline '$label' in $path"
}

$identities = @{}
$stageRows = [System.Collections.Generic.List[object]]::new()
$processedContributions = [System.Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)

function Add-Rows($rows, [string]$authority) {
    foreach ($row in $rows) {
        $entryProperty = $row.psobject.Properties['entry']
        if ($null -eq $entryProperty) {
            $ownerProperty = $row.psobject.Properties['owner']
            if ($null -eq $ownerProperty) { throw "Identity row has no entry or owner: $authority; keys=$($row.psobject.Properties.Name -join ',')" }
            $entry = ([string]$ownerProperty.Value) + '.class'
        } else { $entry = [string]$entryProperty.Value }
        if ([string]::IsNullOrWhiteSpace($entry) -or !$entry.EndsWith('.class')) { throw "Invalid identity entry '$entry': $authority" }
        if ($identities.ContainsKey($entry)) { throw "Duplicate identity '$entry' from $authority" }
        $pipeline = Pipeline-Of $row $authority
        $identities[$entry] = [pscustomobject]@{ entry = $entry; pipeline = $pipeline; authority = $authority }
    }
}

function Counts() {
    $ordinary = @($identities.Values | Where-Object pipeline -eq 'ordinary').Count
    $adapted = @($identities.Values | Where-Object pipeline -eq 'adapted').Count
    return [pscustomobject]@{ ordinary = $ordinary; adapted = $adapted; union = $identities.Count }
}

function Record-Stage([string]$name, $record, [string]$newRowsSource) {
    $counts = Counts
    if ($null -ne $record.current) {
        if ($counts.ordinary -ne [int]$record.current.ordinary -or $counts.adapted -ne [int]$record.current.adapted -or $counts.union -ne [int]$record.current.union) {
            throw "Count mismatch after ${name}: got $($counts | ConvertTo-Json -Compress), expected $($record.current | ConvertTo-Json -Compress)"
        }
    }
    $stageRows.Add([pscustomobject]@{ name = $name; new_rows_source = $newRowsSource; counts = $counts })
}

$v8 = Get-Content -Raw -LiteralPath $v8Path | ConvertFrom-Json
Add-Rows @($v8.classes) $v8Path.Substring($repo.Length + 1).Replace('\', '/')
Record-Stage 'cycle-index-v8' ([pscustomobject]@{ current = [pscustomobject]@{ ordinary = $v8.summary.cumulative_ordinary; adapted = $v8.summary.cumulative_adapted; union = $v8.summary.cumulative_union } }) $v8Path.Substring($repo.Length + 1).Replace('\', '/')

$v9Files = @('admissions.json') + @(Get-ChildItem -LiteralPath $v9Root -Filter 'admissions-*.json' | Sort-Object Name | Select-Object -ExpandProperty Name)
foreach ($name in $v9Files) {
    $path = Join-Path $v9Root $name
    $record = Get-Content -Raw -LiteralPath $path | ConvertFrom-Json
    $newSources = [System.Collections.Generic.List[string]]::new()
    foreach ($contribution in @($record.contributions)) {
        $relative = [string]$contribution.path
        if ($processedContributions.Add($relative)) {
            $contributionPath = Join-Path $repo ($relative -replace '/', '\')
            if (!(Test-Path -LiteralPath $contributionPath -PathType Leaf)) { throw "Missing v9 contribution: $relative" }
            $document = Get-Content -Raw -LiteralPath $contributionPath | ConvertFrom-Json
            Add-Rows (Rows-FromContribution $document $relative) $relative
            $newSources.Add($relative)
        }
    }
    Record-Stage "v9/$name" $record ($newSources -join ';')
}

$v10Files = @(Get-ChildItem -LiteralPath $v10Root -Filter 'admissions-*.json' | Sort-Object Name)
foreach ($file in $v10Files) {
    $record = Get-Content -Raw -LiteralPath $file.FullName | ConvertFrom-Json
    $relative = [string]$record.contribution.path
    if (!$processedContributions.Add($relative)) { throw "Contribution reused across v9/v10: $relative" }
    $contributionPath = Join-Path $repo ($relative -replace '/', '\')
    if (!(Test-Path -LiteralPath $contributionPath -PathType Leaf)) { throw "Missing v10 contribution: $relative" }
    $document = Get-Content -Raw -LiteralPath $contributionPath | ConvertFrom-Json
    $rows = Rows-FromContribution $document $relative
    Add-Rows $rows $relative
    Record-Stage "v10/$($file.Name)" $record $relative
}

$head = Get-Content -Raw -LiteralPath $headPath | ConvertFrom-Json
$reconstructed = Counts
if ($reconstructed.ordinary -ne [int]$head.current.ordinary -or $reconstructed.adapted -ne [int]$head.current.adapted -or $reconstructed.union -ne [int]$head.current.union) { throw 'Final reconstruction does not match admissions-020 counts' }

$headIdentityRows = @(Get-Content -Raw -LiteralPath $headIdentitiesPath | ConvertFrom-Json)
$headIdentityMap = @{}
foreach ($row in $headIdentityRows) {
    if ($headIdentityMap.ContainsKey([string]$row.entry)) { throw "Duplicate identity in pinned head file: $($row.entry)" }
    $headIdentityMap[[string]$row.entry] = [string]$row.pipeline
}
$missingFromPinned = @($identities.Keys | Where-Object { !$headIdentityMap.ContainsKey($_) } | Sort-Object)
$extraInPinned = @($headIdentityMap.Keys | Where-Object { !$identities.ContainsKey($_) } | Sort-Object)
$pipelineMismatches = @($identities.Keys | Where-Object { $headIdentityMap.ContainsKey($_) -and $headIdentityMap[$_] -ne $identities[$_].pipeline } | Sort-Object)
if ($missingFromPinned.Count -or $extraInPinned.Count -or $pipelineMismatches.Count) { throw 'Reconstructed identities differ from the pinned head identity file' }

$candidateOwners = @(
    'com/moonsworth/lunar/client/util/RRIRRIHICRHRRHORRCIRIRRCRHHROR',
    'com/moonsworth/lunar/client/util/COCCOICCHCIOHCHHOHOCIHOHOICIIH',
    'com/moonsworth/lunar/client/util/RCIHRICOHHRRCHICIICHOHCCIROROH',
    'com/moonsworth/lunar/client/util/OIOOOOOHIHOOOCOOOIOHCIIRROHIOI',
    'com/moonsworth/lunar/client/util/IHRRIHORRHOCOIOROOCIHROHHCOIRH',
    'com/moonsworth/lunar/client/util/HCOOHOOCIIIHOICIOCHCOCCOIIIIIH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'
)
$zip = [System.IO.Compression.ZipFile]::OpenRead($jarPath)
try {
    $jarEntries = @($zip.Entries | Where-Object { $_.FullName.EndsWith('.class') } | Select-Object -ExpandProperty FullName)
    $candidateResults = foreach ($owner in $candidateOwners) {
        $entry = "$owner.class"
        $closure = @($jarEntries | Where-Object { $_ -eq $entry -or $_.StartsWith("$owner`$") } | Sort-Object)
        if (!$closure.Count) { throw "Candidate is absent from original JAR: $entry" }
        $admittedClosure = @($closure | Where-Object { $identities.ContainsKey($_) })
        $closureHashes = foreach ($closureEntry in $closure) {
            $zipEntry = $zip.GetEntry($closureEntry)
            $stream = $zipEntry.Open()
            try {
                $sha = [Security.Cryptography.SHA256]::Create()
                try { $hash = ([BitConverter]::ToString($sha.ComputeHash($stream))).Replace('-', '').ToLowerInvariant() } finally { $sha.Dispose() }
            } finally { $stream.Dispose() }
            [pscustomobject]@{ entry = $closureEntry; sha256 = $hash; compressed_bytes = $zipEntry.CompressedLength; bytes = $zipEntry.Length }
        }
        $sourcePath = Join-Path $task ("sources\$($owner -replace '/', '\').java")
        $rawPath = Join-Path $repo ("decompiled\render-complete\raw\$($owner -replace '/', '\').java")
        $readablePath = Join-Path $repo ("decompiled\render-complete\readable\$($owner -replace '/', '\').java")
        $ownedSource = if (Test-Path -LiteralPath $sourcePath -PathType Leaf) { [pscustomobject]@{ path = $sourcePath.Substring($repo.Length + 1).Replace('\', '/'); sha256 = Hash-File $sourcePath } } else { $null }
        $rawSource = if (Test-Path -LiteralPath $rawPath -PathType Leaf) { [pscustomobject]@{ path = $rawPath.Substring($repo.Length + 1).Replace('\', '/'); sha256 = Hash-File $rawPath } } else { $null }
        $readableSource = if (Test-Path -LiteralPath $readablePath -PathType Leaf) { [pscustomobject]@{ path = $readablePath.Substring($repo.Length + 1).Replace('\', '/'); sha256 = Hash-File $readablePath } } else { $null }
        [pscustomobject]@{
            owner = $owner.Replace('/', '.')
            entry = $entry
            original_closure = $closure
            closure_count = $closure.Count
            closure_hashes = @($closureHashes)
            admitted_closure = $admittedClosure
            admitted = ($admittedClosure.Count -gt 0)
            source = [pscustomobject]@{
                owned = $ownedSource
                raw = $rawSource
                readable = $readableSource
            }
        }
    }
} finally { $zip.Dispose() }

$temporaryScan = Join-Path $repo 'decompiled\agent45-wave3\21-admission-scan.tmp.json'
$temporaryScanRecord = if (Test-Path -LiteralPath $temporaryScan -PathType Leaf) {
    [pscustomobject]@{ path = $temporaryScan.Substring($repo.Length + 1).Replace('\', '/'); present = $true; bytes = (Get-Item -LiteralPath $temporaryScan).Length; sha256 = Hash-File $temporaryScan; used_for_final_reconciliation = $false }
} else {
    [pscustomobject]@{ path = $temporaryScan.Substring($repo.Length + 1).Replace('\', '/'); present = $false; bytes = $null; sha256 = $null; used_for_final_reconciliation = $false }
}

$output = [ordered]@{
    schema = 'texture-image-admission-reconciliation-v1'
    status = 'PASS'
    original_jar = [ordered]@{ path = 'lunar-original.jar'; bytes = (Get-Item -LiteralPath $jarPath).Length; sha256 = Hash-File $jarPath; class_entries = $jarEntries.Count }
    admission_head = [ordered]@{ path = 'decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-020.json'; sha256 = Hash-File $headPath; ordinary = $head.current.ordinary; adapted = $head.current.adapted; union = $head.current.union }
    reconstruction = [ordered]@{ stages = @($stageRows); final = $reconstructed; unique_contributions = $processedContributions.Count; pinned_head_file = 'decompiled/agent45-wave2/52-buffered-stream-recovery/admitted-identities-head020.json'; pinned_head_file_sha256 = Hash-File $headIdentitiesPath; pinned_head_rows = $headIdentityRows.Count; pinned_head_exact_match = $true }
    candidates = @($candidateResults)
    temporary_prior_scan = $temporaryScanRecord
    writes = [ordered]@{ owned_root = 'decompiled/agent45-wave3/21-texture-image-batch'; admission_ledgers_modified = $false; reservations_consumed = 0 }
}
$output | ConvertTo-Json -Depth 30 | Set-Content -Encoding utf8 -LiteralPath $outputPath
Write-Output ($output | ConvertTo-Json -Depth 8)
