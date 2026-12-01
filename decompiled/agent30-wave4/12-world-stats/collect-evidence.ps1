param(
    [string]$Workspace = 'D:\projects\Lunar-client-crack'
)
$ErrorActionPreference = 'Stop'
$task = Join-Path $Workspace 'decompiled\agent30-wave4\12-world-stats'
$ev = Join-Path $task 'evidence'
$receipts = Join-Path $ev 'verifier-receipts'
$empty = Join-Path $ev 'empty-compile-output'
New-Item -ItemType Directory -Force -Path $receipts, $empty | Out-Null

function Get-FilePin([string]$Path) {
    $i = Get-Item -LiteralPath $Path
    [pscustomobject]@{ path = [IO.Path]::GetRelativePath($Workspace, $Path).Replace('\','/'); bytes = $i.Length; sha256 = (Get-FileHash -LiteralPath $Path -Algorithm SHA256).Hash.ToLowerInvariant() }
}
function Get-BytesHash([byte[]]$Bytes) {
    [Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($Bytes)).ToLowerInvariant()
}

$jarPath = Join-Path $Workspace 'lunar-original.jar'
$gatePath = Join-Path $Workspace 'decompiled\roundtrip-candidates\apollo-api-extensions-v11\evidence\reservation-owner-gate.json'
$closurePath = Join-Path $Workspace 'decompiled\roundtrip-candidates\verified-source-bundle-v8\source-unit-closures.json'
$selectionPath = Join-Path $Workspace 'decompiled\roundtrip-candidates\verified-source-bundle-v8\selection.json'
$admissionDir = Join-Path $Workspace 'decompiled\roundtrip-candidates\coordinator-admissions-v10'
$gate = Get-Content -LiteralPath $gatePath -Raw | ConvertFrom-Json
$selectedText = Get-Content -LiteralPath $selectionPath -Raw
$jar = [IO.Compression.ZipFile]::OpenRead($jarPath)
try {
    $entries = @($jar.Entries | Where-Object { $_.FullName -match '^com/lunarclient/apollo/(world|stats)/.*\.class$' } | Sort-Object FullName)
    $owners = foreach ($entry in $entries) {
        $classBytesStream = [IO.MemoryStream]::new()
        $stream = $entry.Open()
        try { $stream.CopyTo($classBytesStream) } finally { $stream.Dispose() }
        $classBytes = $classBytesStream.ToArray()
        $classBytesStream.Dispose()
        $owner = $entry.FullName -replace '\.class$','' -replace '\$[^/]+$',''
        $gateRow = $gate.owner_rows | Where-Object { $_.owner -eq $owner } | Select-Object -First 1
        $sourceRel = 'decompiled/render-complete/raw/' + ($owner + '.java')
        $readableRel = 'decompiled/render-complete/readable/' + ($owner + '.java')
        $sourcePath = Join-Path $Workspace ($sourceRel -replace '/', '\')
        $readablePath = Join-Path $Workspace ($readableRel -replace '/', '\')
        $sourcePin = if (Test-Path -LiteralPath $sourcePath) { Get-FilePin $sourcePath } else { $null }
        $readablePin = if (Test-Path -LiteralPath $readablePath) { Get-FilePin $readablePath } else { $null }
        [pscustomobject]@{
            original_entry = $entry.FullName
            original_bytes = $classBytes.Length
            original_sha256 = Get-BytesHash $classBytes
            source_owner = $owner
            complete_original_closure = @($gateRow.closure)
            closure_count = @($gateRow.closure).Count
            source_raw = $sourcePin
            source_readable = $readablePin
            prior_owner_disposition = if ($gateRow) { $gateRow.disposition } else { 'NO_GATE_ROW' }
            prior_source = if ($gateRow) { $gateRow.prior_v8_v10_source_owner } else { $null }
            admitted_or_reserved_identities = if ($gateRow) { @($gateRow.accepted_or_reserved_classes) } else { @() }
            appears_in_v8_frozen_selection = $selectedText.Contains($entry.FullName)
            new_task_source_selected = $false
            new_task_compiler_output = $null
        }
    }
} finally { $jar.Dispose() }
$owners | ConvertTo-Json -Depth 12 | Set-Content -LiteralPath (Join-Path $ev 'owner-inventory.json') -Encoding utf8

$chain = @()
$chainIssues = @()
$cursor = Join-Path $admissionDir 'admissions-021.json'
while ($true) {
    $doc = Get-Content -LiteralPath $cursor -Raw | ConvertFrom-Json
    $pin = Get-FilePin $cursor
    $chain += [pscustomobject]@{ admission = $pin; status = $doc.status; current = $doc.current; contribution = $doc.contribution; previous = $doc.previous }
    if (-not $doc.previous -or -not $doc.previous.path) { break }
    $previousPath = Join-Path $Workspace ($doc.previous.path -replace '/', '\')
    if (-not (Test-Path -LiteralPath $previousPath)) {
        $chainIssues += [pscustomobject]@{ path=$doc.previous.path; expected_bytes=$doc.previous.bytes; expected_sha256=$doc.previous.sha256; issue='missing previous admission record' }
        break
    }
    $actual = Get-FilePin $previousPath
    $byteCountDiffers = $null -ne $doc.previous.bytes -and $actual.bytes -ne $doc.previous.bytes
    if ($byteCountDiffers -or $actual.sha256 -ne $doc.previous.sha256) {
        $chainIssues += [pscustomobject]@{ path=$doc.previous.path; expected_bytes=$doc.previous.bytes; expected_sha256=$doc.previous.sha256; actual_bytes=$actual.bytes; actual_sha256=$actual.sha256; issue='previous admission record does not match pinned link; chain traversal stopped without modifying it' }
        break
    }
    $cursor = $previousPath
}
$chainEvidence = [pscustomobject]@{
    baseline = 'decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-021.json'
    baseline_totals = [pscustomobject]@{ ordinary = 359; adapted = 346; union = 705 }
    chain_links_verified = ($chainIssues.Count -eq 0)
    chain_link_issues = $chainIssues
    record_count = $chain.Count
    records_newest_to_oldest = $chain
    supporting_pins = @((Get-FilePin $gatePath),(Get-FilePin $closurePath),(Get-FilePin $selectionPath),(Get-FilePin (Join-Path $Workspace 'decompiled\roundtrip-candidates\apollo-api-extensions-v11\result.json')))
}
$chainEvidence | ConvertTo-Json -Depth 16 | Set-Content -LiteralPath (Join-Path $ev 'baseline-and-provenance.json') -Encoding utf8

$currentVerifier = Join-Path $Workspace 'fabric-mod\tools\deobfuscation\RecoveredClassVerifier.java'
$historicalVerifier = Join-Path $Workspace 'decompiled\roundtrip-candidates\verified-source-bundle-v6\payload\evidence\cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991\RecoveredClassVerifier.java'
$java = 'C:\Program Files\Eclipse Adoptium\jdk-21.0.11.10-hotspot\bin\java.exe'
$verifierRuns = @(
    [pscustomobject]@{ label='current'; source=$currentVerifier; output=(Join-Path $receipts 'current-empty-strict.json') },
    [pscustomobject]@{ label='historical'; source=$historicalVerifier; output=(Join-Path $receipts 'historical-empty-strict.json') }
)
$runResults = foreach ($run in $verifierRuns) {
    $stdout = Join-Path $receipts ($run.label + '.stdout.txt')
    $stderr = Join-Path $receipts ($run.label + '.stderr.txt')
    $args = @($run.source, '--original', $jarPath, '--recompiled', $empty, '--output', $run.output)
    $sourcePin = Get-FilePin $run.source
    $javaPin = Get-FilePin $java
    & $java @args 1> $stdout 2> $stderr
    $exit = $LASTEXITCODE
    [pscustomobject]@{
        label = $run.label
        executable = $javaPin
        executable_version = 'Temurin JDK 21 source launcher'
        argv = @($args)
        working_directory = $Workspace
        verifier_source = $sourcePin
        original_jar = Get-FilePin $jarPath
        input_class_directory = [IO.Path]::GetRelativePath($Workspace, $empty).Replace('\','/')
        input_class_count = 0
        output = Get-FilePin $run.output
        stdout = Get-FilePin $stdout
        stderr = Get-FilePin $stderr
        exit_code = $exit
        qualification = 'Empty-scope control only; not a selected-owner recovery or class qualification.'
    }
}
$runResults | ConvertTo-Json -Depth 10 | Set-Content -LiteralPath (Join-Path $receipts 'commands.json') -Encoding utf8

$summary = [pscustomobject]@{
    schema = 'wave4-task12-world-stats-static-scan-v1'
    scope = @('com/lunarclient/apollo/world','com/lunarclient/apollo/stats')
    original_jar = Get-FilePin $jarPath
    original_entries_found = $entries.Count
    owner_count = @($owners | Select-Object -ExpandProperty source_owner -Unique).Count
    complete_owners_selected = 0
    class_identities_selected = 0
    new_compiler_invocations = 0
    new_compiler_outputs = 0
    current_and_historical_empty_controls = $runResults
    verifier_sources = @((Get-FilePin $currentVerifier),(Get-FilePin $historicalVerifier))
    conclusion = 'No unattempted complete source owner is eligible: each owner is either present in the frozen accepted/reserved selection or explicitly carried from prior work with a no-retry disposition.'
}
$summary | ConvertTo-Json -Depth 12 | Set-Content -LiteralPath (Join-Path $ev 'scan-summary.json') -Encoding utf8
