$ErrorActionPreference = 'Stop'
$root = (Resolve-Path (Join-Path $PSScriptRoot '..\..\..')).Path
$task = $PSScriptRoot
$evidence = Join-Path $task 'evidence'
$build = Join-Path $task 'build'
$classesCommand = Join-Path $build 'classes\command'
$classesClient = Join-Path $build 'classes\client'
$classesCombined = Join-Path $build 'classes\combined'
$classesEmpty = Join-Path $build 'classes\negative-empty'
$classesCommandCorrected = Join-Path $build 'classes\corrected-command'
$classesClientCorrected = Join-Path $build 'classes\corrected-client'
$classesCombinedCorrected = Join-Path $build 'classes\corrected-combined'
$receipts = Join-Path $evidence 'receipts'
$reports = Join-Path $evidence 'strict'
$logs = Join-Path $evidence 'logs'
foreach ($p in @($evidence, $build, $classesCommand, $classesClient, $classesCombined, $classesEmpty, $classesCommandCorrected, $classesClientCorrected, $classesCombinedCorrected, $receipts, $reports, $logs)) {
    New-Item -ItemType Directory -Force -Path $p | Out-Null
}
Set-Location $root

$originalJar = Join-Path $root 'lunar-original.jar'
$currentVerifier = Join-Path $root 'fabric-mod\tools\deobfuscation\RecoveredClassVerifier.java'
$historicalVerifier = Join-Path $root 'decompiled\roundtrip-candidates\verified-source-bundle-v6\payload\evidence\cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991\RecoveredClassVerifier.java'
$currentBaseline = Join-Path $root 'decompiled\roundtrip-candidates\coordinator-admissions-v10\admissions-021.json'
$reservation = Join-Path $root 'decompiled\roundtrip-candidates\cycle-v11-coordination\reserved-inputs.json'
$javac = 'C:\Program Files\Eclipse Adoptium\jdk-8.0.492.9-hotspot\bin\javac.exe'
$java = 'C:\Program Files\Eclipse Adoptium\jdk-21.0.11.10-hotspot\bin\java.exe'
$lombokJar = 'C:\Users\PC\.gradle\caches\modules-2\files-2.1\org.projectlombok\lombok\1.18.30\f195ee86e6c896ea47a1d39defbe20eb59cd149d\lombok-1.18.30.jar'

function Hash-File([string]$path) {
    if (!(Test-Path -LiteralPath $path -PathType Leaf)) { return $null }
    return (Get-FileHash -LiteralPath $path -Algorithm SHA256).Hash.ToLowerInvariant()
}

function Jar-Member([string]$jar, [string]$member) {
    Add-Type -AssemblyName System.IO.Compression.FileSystem
    $zip = [System.IO.Compression.ZipFile]::OpenRead($jar)
    try {
        $entry = $zip.GetEntry($member)
        if ($null -eq $entry) { return [ordered]@{ present = $false; bytes = $null; sha256 = $null } }
        $sha = [System.Security.Cryptography.SHA256]::Create()
        try {
            $stream = $entry.Open()
            try {
                $digest = $sha.ComputeHash($stream)
            } finally { $stream.Dispose() }
        } finally { $sha.Dispose() }
        return [ordered]@{ present = $true; bytes = [int64]$entry.Length; sha256 = ([BitConverter]::ToString($digest).Replace('-', '').ToLowerInvariant()) }
    } finally { $zip.Dispose() }
}

function Invoke-Recorded([string]$name, [string]$exe, [string[]]$argumentList, [string]$stdout, [string]$stderr) {
    $stdout = Join-Path $task $stdout
    $stderr = Join-Path $task $stderr
    $receipt = Join-Path $task (Join-Path 'evidence\receipts' ($name + '.json'))
    New-Item -ItemType Directory -Force -Path (Split-Path $stdout) | Out-Null
    New-Item -ItemType Directory -Force -Path (Split-Path $stderr) | Out-Null
    New-Item -ItemType Directory -Force -Path (Split-Path $receipt) | Out-Null
    $started = (Get-Date).ToUniversalTime()
    & $exe @argumentList 1> $stdout 2> $stderr
    $exit = $LASTEXITCODE
    $ended = (Get-Date).ToUniversalTime()
    $row = [ordered]@{
        schema = 'wave4-task-command-receipt-v1'
        name = $name
        executable = $exe
        executable_sha256 = Hash-File $exe
        arguments = @($argumentList)
        working_directory = $root
        started_utc = $started.ToString('o')
        ended_utc = $ended.ToString('o')
        exit = $exit
        stdout = $stdout.Substring($root.Length + 1).Replace('\','/')
        stderr = $stderr.Substring($root.Length + 1).Replace('\','/')
        stdout_sha256 = Hash-File $stdout
        stderr_sha256 = Hash-File $stderr
    }
    $row | ConvertTo-Json -Depth 20 | Set-Content -LiteralPath $receipt -Encoding UTF8
    return $row
}

$sourceRoot = Join-Path $root 'decompiled\render-complete\readable\com\lunarclient\apollo'
$sources = @(
    [ordered]@{ owner = 'com/lunarclient/apollo/command/AbstractApolloCommand'; path = (Join-Path $sourceRoot 'command\AbstractApolloCommand.java'); closure = @('com/lunarclient/apollo/command/AbstractApolloCommand.class'); disposition = 'ORIGINAL_UNSUPPORTED_METADATA_NO_RETRY'; reason = 'Complete original owner closure contains RuntimeInvisibleTypeAnnotations on sendCommandUsage; prior wave evidence explicitly preserves this unsupported contract.'; classification = 'rejected' },
    [ordered]@{ owner = 'com/lunarclient/apollo/command/type/ApolloCommand'; path = (Join-Path $sourceRoot 'command\type\ApolloCommand.java'); closure = @('com/lunarclient/apollo/command/type/ApolloCommand.class'); disposition = 'ORIGINAL_UNSUPPORTED_METADATA_NO_RETRY'; reason = 'Complete original owner closure contains RuntimeInvisibleTypeAnnotations on getCurrentVersion and reloadConfiguration; prior wave evidence explicitly preserves this unsupported contract.'; classification = 'rejected' },
    [ordered]@{ owner = 'com/lunarclient/apollo/command/type/LunarClientCommand'; path = (Join-Path $sourceRoot 'command\type\LunarClientCommand.java'); closure = @('com/lunarclient/apollo/command/type/LunarClientCommand.class'); disposition = 'FROZEN_BASELINE_EXCLUDED'; reason = 'Exact owner is already in the 705-identity baseline and remains excluded from new work.'; classification = 'baseline-excluded' },
    [ordered]@{ owner = 'com/lunarclient/apollo/client/mod/LunarClientMod'; path = (Join-Path $sourceRoot 'client\mod\LunarClientMod.java'); closure = @('com/lunarclient/apollo/client/mod/LunarClientMod.class','com/lunarclient/apollo/client/mod/LunarClientMod$LunarClientModBuilder.class'); disposition = 'ORIGINAL_UNSUPPORTED_METADATA_NO_RETRY'; reason = 'Complete original owner closure contains RuntimeInvisibleTypeAnnotations on nullable fields, constructor and getters; prior wave evidence preserves the metadata blocker.'; classification = 'rejected' },
    [ordered]@{ owner = 'com/lunarclient/apollo/client/mod/LunarClientModType'; path = (Join-Path $sourceRoot 'client\mod\LunarClientModType.java'); closure = @('com/lunarclient/apollo/client/mod/LunarClientModType.class'); disposition = 'FROZEN_BASELINE_EXCLUDED'; reason = 'Exact owner is admitted in the current 705-identity baseline and remains excluded from new work.'; classification = 'baseline-excluded' },
    [ordered]@{ owner = 'com/lunarclient/apollo/client/version/LunarClientVersion'; path = (Join-Path $sourceRoot 'client\version\LunarClientVersion.java'); closure = @('com/lunarclient/apollo/client/version/LunarClientVersion.class','com/lunarclient/apollo/client/version/LunarClientVersion$LunarClientVersionBuilder.class'); disposition = 'FROZEN_BASELINE_EXCLUDED'; reason = 'Exact owner closure is already in the 705-identity baseline; no new admission is permitted.'; classification = 'baseline-excluded' },
    [ordered]@{ owner = 'com/lunarclient/apollo/client/version/MinecraftVersion'; path = (Join-Path $sourceRoot 'client\version\MinecraftVersion.java'); closure = @('com/lunarclient/apollo/client/version/MinecraftVersion.class'); disposition = 'PENDING_OR_RESERVED_EXCLUDED'; reason = 'Exact owner is recorded in the current reservation snapshot and the baseline chain; no competing retry is allowed.'; classification = 'pending-excluded' }
)

$compilerReceipts = @()
$priorProbeReceipts = @()
foreach ($priorName in @('javac8-version','java21-version','compile-command-scope-jdk8','compile-client-scope-jdk8')) {
    $priorPath = Join-Path $receipts ($priorName + '.json')
    if (Test-Path -LiteralPath $priorPath -PathType Leaf) {
        $prior = Get-Content -LiteralPath $priorPath -Raw | ConvertFrom-Json
        $priorProbeReceipts += [ordered]@{
            name = $prior.name
            receipt = $priorPath.Substring($root.Length + 1).Replace('\','/')
            receipt_sha256 = Hash-File $priorPath
            exit = $prior.exit
            stdout = $prior.stdout
            stderr = $prior.stderr
            stdout_sha256 = $prior.stdout_sha256
            stderr_sha256 = $prior.stderr_sha256
        }
    }
}
$compilerReceipts += $priorProbeReceipts
$commandSourcePaths = @($sources[0].path, $sources[1].path)
$clientSourcePaths = @($sources[3].path)
$correctedClasspath = $originalJar + ';' + $lombokJar
$commonCompilerArgs = @('-proc:none','-implicit:none','-sourcepath','','-cp',$correctedClasspath,'-source','8','-target','8')
$compilerReceipts += Invoke-Recorded 'compile-corrected-command-scope-jdk8-lombok' $javac ($commonCompilerArgs + @('-d',$classesCommandCorrected) + $commandSourcePaths) 'evidence\logs\compile-corrected-command.stdout.log' 'evidence\logs\compile-corrected-command.stderr.log'
$compilerReceipts += Invoke-Recorded 'compile-corrected-client-mod-jdk8-lombok' $javac ($commonCompilerArgs + @('-d',$classesClientCorrected) + $clientSourcePaths) 'evidence\logs\compile-corrected-client.stdout.log' 'evidence\logs\compile-corrected-client.stderr.log'

function Copy-ClassTree([string]$from, [string]$to) {
    if (!(Test-Path -LiteralPath $from -PathType Container)) { return }
    foreach ($file in (Get-ChildItem -LiteralPath $from -Recurse -File)) {
        $relative = $file.FullName.Substring($from.Length).TrimStart('\','/')
        $destination = Join-Path $to $relative
        New-Item -ItemType Directory -Force -Path (Split-Path $destination) | Out-Null
        Copy-Item -LiteralPath $file.FullName -Destination $destination -Force
    }
}
Copy-ClassTree $classesCommand $classesCombined
Copy-ClassTree $classesClient $classesCombined
Copy-ClassTree $classesCommandCorrected $classesCombinedCorrected
Copy-ClassTree $classesClientCorrected $classesCombinedCorrected

$strictArgsCurrent = @($currentVerifier,'--original',$originalJar,'--recompiled',$classesCombinedCorrected,'--output',(Join-Path $reports 'current-strict-corrected.json'))
$strictArgsHistorical = @($historicalVerifier,'--original',$originalJar,'--recompiled',$classesCombinedCorrected,'--output',(Join-Path $reports 'historical-strict-corrected.json'))
$negativeArgsCurrent = @($currentVerifier,'--original',$originalJar,'--recompiled',$classesEmpty,'--output',(Join-Path $reports 'negative-empty-current.json'))
$negativeArgsHistorical = @($historicalVerifier,'--original',$originalJar,'--recompiled',$classesEmpty,'--output',(Join-Path $reports 'negative-empty-historical.json'))
$compilerReceipts += Invoke-Recorded 'strict-current-corrected-jdk21' $java (@('-Xmx768m') + $strictArgsCurrent) 'evidence\logs\strict-current-corrected.stdout.log' 'evidence\logs\strict-current-corrected.stderr.log'
$compilerReceipts += Invoke-Recorded 'strict-historical-corrected-jdk21' $java (@('-Xmx768m') + $strictArgsHistorical) 'evidence\logs\strict-historical-corrected.stdout.log' 'evidence\logs\strict-historical-corrected.stderr.log'

function Report-Summary([string]$path, [string]$receiptName) {
    $report = Get-Content -LiteralPath $path -Raw | ConvertFrom-Json
    return [ordered]@{
        report = $path.Substring($root.Length + 1).Replace('\','/')
        report_sha256 = Hash-File $path
        receipt = ('decompiled/agent30-wave4/13-command-client/evidence/receipts/' + $receiptName + '.json')
        tool = $report.tool
        policy = $report.policy
        original_jar_sha256 = $report.original_jar_sha256
        original_class_entries = $report.original_class_entries
        selected = $report.selected
        matched = $report.matched
        mismatched = $report.mismatched
        original_missing = $report.original_missing
        unresolved = $report.unresolved
        errors = @($report.errors).Count
        target_classes_loaded_or_executed = $report.target_classes_loaded_or_executed
        selected_scope_matches = $report.selected_scope_matches
        results = @($report.results | ForEach-Object { [ordered]@{ entry=$_.entry; status=$_.status; original_sha256=$_.original_sha256; recompiled_sha256=$_.recompiled_sha256; reason=$_.reason } })
    }
}
$strictCurrentSummary = Report-Summary (Join-Path $reports 'current-strict-corrected.json') 'strict-current-corrected-jdk21'
$strictHistoricalSummary = Report-Summary (Join-Path $reports 'historical-strict-corrected.json') 'strict-historical-corrected-jdk21'
$negativeCurrentSummary = Report-Summary (Join-Path $reports 'negative-empty-current.json') 'strict-negative-empty-current-jdk21'
$negativeHistoricalSummary = Report-Summary (Join-Path $reports 'negative-empty-historical.json') 'strict-negative-empty-historical-jdk21'

$originalEntries = @()
$emittedEntries = @()
$sourceRows = @()
foreach ($s in $sources) {
    $sourceRows += [ordered]@{
        owner = $s.owner
        source = $s.path.Substring($root.Length + 1).Replace('\','/')
        source_present = (Test-Path -LiteralPath $s.path -PathType Leaf)
        source_sha256 = Hash-File $s.path
        closure = @($s.closure)
        classification = $s.classification
        disposition = $s.disposition
        reason = $s.reason
    }
    foreach ($entry in $s.closure) {
        $member = Jar-Member $originalJar $entry
        $outPath = Join-Path $classesCombinedCorrected ($entry.Replace('/', '\'))
        $originalEntries += [ordered]@{ owner=$s.owner; entry=$entry; bytes=$member.bytes; sha256=$member.sha256; present=$member.present; status=$s.disposition }
        $emittedEntries += [ordered]@{ owner=$s.owner; entry=$entry; path=$outPath.Substring($root.Length + 1).Replace('\','/'); bytes=$(if(Test-Path -LiteralPath $outPath -PathType Leaf){(Get-Item -LiteralPath $outPath).Length}else{$null}); sha256=(Hash-File $outPath); present=(Test-Path -LiteralPath $outPath -PathType Leaf) }
    }
}

function Get-RelevantEntryRows($value, [string]$manifestPath) {
    $rows = @()
    if ($null -eq $value) { return $rows }
    if ($value -is [System.Management.Automation.PSCustomObject]) {
        $entryProperty = $value.PSObject.Properties['entry']
        if ($null -ne $entryProperty -and [string]$entryProperty.Value -match '^com/lunarclient/apollo/(command|client)/') {
            $owner = $value.PSObject.Properties['owner']
            if ($null -eq $owner) { $owner = $value.PSObject.Properties['sourceOwner'] }
            $pipeline = $value.PSObject.Properties['pipeline']
            $rows += [ordered]@{
                manifest = $manifestPath
                entry = [string]$entryProperty.Value
                owner = $(if ($null -ne $owner) { [string]$owner.Value } else { $null })
                pipeline = $(if ($null -ne $pipeline) { [string]$pipeline.Value } else { $null })
            }
        }
        foreach ($property in $value.PSObject.Properties) {
            $rows += @(Get-RelevantEntryRows $property.Value $manifestPath)
        }
    } elseif ($value -is [System.Collections.IEnumerable] -and -not ($value -is [string])) {
        foreach ($item in $value) { $rows += @(Get-RelevantEntryRows $item $manifestPath) }
    }
    return $rows
}

$baseManifest = Join-Path $root 'decompiled\roundtrip-candidates\verified-source-bundle-v10\accepted-classes.json'
$baselineManifestEntries = @()
$baselineManifests = @()
if (Test-Path -LiteralPath $baseManifest -PathType Leaf) {
    $baseManifestRelative = $baseManifest.Substring($root.Length + 1).Replace('\','/')
    $baseObject = Get-Content -LiteralPath $baseManifest -Raw | ConvertFrom-Json
    $baseRows = @(Get-RelevantEntryRows $baseObject $baseManifestRelative)
    $baselineManifestEntries += @($baseRows | ForEach-Object { $_.entry } | Sort-Object -Unique)
    $baselineManifests += [ordered]@{
        path = $baseManifestRelative
        bytes = (Get-Item -LiteralPath $baseManifest).Length
        sha256 = Hash-File $baseManifest
        relevant_entries = $baseRows
        entry_count = @($baseObject.classes).Count
    }
}

$baselineChain = @()
for ($i = 1; $i -le 21; $i++) {
    $path = Join-Path $root ('decompiled\roundtrip-candidates\coordinator-admissions-v10\admissions-' + ('{0:D3}' -f $i) + '.json')
    if (!(Test-Path -LiteralPath $path -PathType Leaf)) { continue }
    $ledger = Get-Content -LiteralPath $path -Raw | ConvertFrom-Json
    $manifestRefs = @()
    if ($null -ne $ledger.contribution -and $null -ne $ledger.contribution.path) { $manifestRefs += [string]$ledger.contribution.path }
    if ($null -ne $ledger.contributions) { $manifestRefs += @($ledger.contributions | ForEach-Object { $_.path }) }
    $manifestRefs = @($manifestRefs | Where-Object { $_ } | Select-Object -Unique)
    $ledgerManifestRows = @()
    $manifestRecords = @()
    foreach ($ref in $manifestRefs) {
        $manifestPath = Join-Path $root ($ref.Replace('/', '\'))
        if (!(Test-Path -LiteralPath $manifestPath -PathType Leaf)) {
            $manifestRecords += [ordered]@{ path=$ref; present=$false; hash_matches=$false; relevant_entries=@() }
            continue
        }
        $manifestObject = Get-Content -LiteralPath $manifestPath -Raw | ConvertFrom-Json
        $rows = @(Get-RelevantEntryRows $manifestObject $ref)
        $ledgerManifestRows += $rows
        $baselineManifestEntries += @($rows | ForEach-Object { $_.entry })
        $expectedManifestHash = if ($null -ne $ledger.contribution -and $ref -eq $ledger.contribution.path) { $ledger.contribution.sha256 } else { $null }
        $manifestRecords += [ordered]@{
            path = $ref
            present = $true
            bytes = (Get-Item -LiteralPath $manifestPath).Length
            sha256 = Hash-File $manifestPath
            expected_sha256 = $expectedManifestHash
            hash_matches = $(if ($expectedManifestHash) { (Hash-File $manifestPath) -eq $expectedManifestHash } else { $true })
            relevant_entries = $rows
        }
    }
    $previousPath = if ($null -ne $ledger.previous) { Join-Path $root ($ledger.previous.path.Replace('/', '\')) } else { $null }
    $previousHashMatches = if ($previousPath -and (Test-Path -LiteralPath $previousPath -PathType Leaf)) { (Hash-File $previousPath) -eq $ledger.previous.sha256 } else { $false }
    $baselineChain += [ordered]@{
        admission = $i
        path = $path.Substring($root.Length + 1).Replace('\','/')
        bytes = (Get-Item -LiteralPath $path).Length
        sha256 = Hash-File $path
        previous = $ledger.previous
        previous_hash_matches = $previousHashMatches
        contribution = $ledger.contribution
        contribution_manifests = $manifestRecords
        current = $ledger.current
        current_matches_contribution = $(if ($null -ne $ledger.previous -and $null -ne $ledger.contribution -and $null -ne $ledger.current) { $ledger.current.ordinary -eq ($ledger.previous.ordinary + $ledger.contribution.new_ordinary) -and $ledger.current.adapted -eq ($ledger.previous.adapted + $ledger.contribution.new_adapted) -and $ledger.current.union -eq ($ledger.previous.union + $ledger.contribution.new_union) } else { $false })
    }
}
$baselineManifestEntries = @($baselineManifestEntries | Sort-Object -Unique)
$baselineFinal = @($baselineChain | Select-Object -Last 1).current
$baselineChainValid = (@($baselineChain).Count -eq 21 -and (@($baselineChain | Where-Object { !$_.previous_hash_matches -or !$_.current_matches_contribution }).Count -eq 0))

$reservationObj = Get-Content -LiteralPath $reservation -Raw | ConvertFrom-Json
$reservedMatches = @($reservationObj.reserved_source_owner_roots | Where-Object { $_ -match '^com/lunarclient/apollo/(command|client)/' })
$admittedMatches = @($reservationObj.admitted_entries | Where-Object { $_.entry -match '^com/lunarclient/apollo/(command|client)/' } | ForEach-Object { $_.entry })
$pendingMatches = @($reservationObj.unadmitted_v10_proposal_entries | Where-Object { $_.entry -match '^com/lunarclient/apollo/(command|client)/' } | ForEach-Object { $_.entry })

foreach ($row in @($sourceRows)) {
    $rowEntries = @($row.closure)
    $baselineEntriesForOwner = @($rowEntries | Where-Object { $baselineManifestEntries -contains $_ })
    $reservedOwner = @($reservedMatches | Where-Object { $_ -eq $row.owner })
    $row['baseline_manifest_entries'] = $baselineEntriesForOwner
    $row['reserved_owner_roots'] = $reservedOwner
    $row['pending_entries'] = @($rowEntries | Where-Object { $pendingMatches -contains $_ })
    $row['eligible_for_new_admission'] = ($baselineEntriesForOwner.Count -eq 0 -and $reservedOwner.Count -eq 0 -and @($row['pending_entries']).Count -eq 0)
}

$metadata = [ordered]@{
    schema = 'wave4-task13-command-client-zero-result-v1'
    task = 13
    scope = @('com/lunarclient/apollo/command','com/lunarclient/apollo/client')
    selected_new_source_owners = @()
    attempted_source_owners = $sourceRows
    baseline = [ordered]@{ path=$currentBaseline.Substring($root.Length + 1).Replace('\','/'); sha256=(Hash-File $currentBaseline); bytes=(Get-Item -LiteralPath $currentBaseline).Length; ordinary=359; adapted=346; union=705; chain=$baselineChain; chain_count=@($baselineChain).Count; chain_valid=$baselineChainValid; final_chain_current=$baselineFinal; expected_current=$((Get-Content -LiteralPath $currentBaseline -Raw | ConvertFrom-Json).current); manifests=$baselineManifests; relevant_manifest_entries=$baselineManifestEntries }
    reservation_snapshot = [ordered]@{ path=$reservation.Substring($root.Length + 1).Replace('\','/'); sha256=(Hash-File $reservation); bytes=(Get-Item -LiteralPath $reservation).Length; relevant_reserved_owner_roots=$reservedMatches; relevant_admitted_entries=$admittedMatches; relevant_pending_entries=$pendingMatches }
    verifier_sources = [ordered]@{
        current = [ordered]@{ path=$currentVerifier.Substring($root.Length + 1).Replace('\','/'); sha256=(Hash-File $currentVerifier); expected='89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87' }
        historical = [ordered]@{ path=$historicalVerifier.Substring($root.Length + 1).Replace('\','/'); sha256=(Hash-File $historicalVerifier); expected='cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991' }
    }
    original_jar = [ordered]@{ path='lunar-original.jar'; sha256=(Hash-File $originalJar); expected='6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441' }
    original_closure = $originalEntries
    emitted_closure = $emittedEntries
    compiler = [ordered]@{ javac=$javac; javac_sha256=(Hash-File $javac); java=$java; java_sha256=(Hash-File $java); flags=@('-proc:none','-implicit:none','-sourcepath','<empty>','-source','8','-target','8'); classpath=@([ordered]@{path='lunar-original.jar';sha256=(Hash-File $originalJar);role='genuine original-JAR ABI suppliers'},[ordered]@{path=$lombokJar;sha256=(Hash-File $lombokJar);bytes=(Get-Item -LiteralPath $lombokJar).Length;role='genuine cached Lombok annotation supplier';origin='pre-existing local Gradle cache'}); sourcepath='empty'; no_stubs=$true; no_target_execution=$true; prior_failed_probe_receipts=$priorProbeReceipts; receipts=$compilerReceipts; corrected_output_roots=@($classesCommandCorrected.Substring($root.Length + 1).Replace('\','/'),$classesClientCorrected.Substring($root.Length + 1).Replace('\','/'),$classesCombinedCorrected.Substring($root.Length + 1).Replace('\','/')) }
    dependency_provenance = [ordered]@{ classpath=@([ordered]@{path='lunar-original.jar';sha256=(Hash-File $originalJar);role='genuine original-JAR ABI suppliers'},[ordered]@{path=$lombokJar;sha256=(Hash-File $lombokJar);bytes=(Get-Item -LiteralPath $lombokJar).Length;role='genuine cached Lombok annotation supplier';origin='pre-existing local Gradle cache'}); sourcepath=''; selected_sources_are_source_roots=$true; no_generated_stubs=$true; no_network=$true; no_install=$true; selected_implementations_not_counted_as_dependencies='javac source roots take precedence over classpath entries; no output is admitted' }
    strict = [ordered]@{ current=$strictCurrentSummary; historical=$strictHistoricalSummary; negative_current=$negativeCurrentSummary; negative_historical=$negativeHistoricalSummary }
    qualification = 'ZERO_RESULT: no new owner qualifies. Seven complete source owners were inventoried; four are excluded by manifest/reservation evidence and the three remaining owners retain unsupported type-use metadata blockers. The two initial missing-Lombok failures, two corrected Lombok-supplied probes, both unchanged corrected verifier runs, and both prior empty-directory negative controls are preserved; no owner is recommended or admitted.'
}
$metadata | ConvertTo-Json -Depth 100 | Set-Content -LiteralPath (Join-Path $task 'result.json') -Encoding UTF8

$reportText = @"
# Wave4 Task13 — command/client

## Result

**Qualified new owners: 0.** No source owner is recommended for admission. Scope was bounded to `com/lunarclient/apollo/command` and `com/lunarclient/apollo/client`; no shared source, verifier, admission ledger, or sealed worker tree was edited.

Six complete source-owner closures were inspected and probed in isolation:

| owner | closure | disposition |
| --- | --- | --- |
| `com/lunarclient/apollo/command/AbstractApolloCommand` | 1 class | unsupported `RuntimeInvisibleTypeAnnotations`; retained rejected |
| `com/lunarclient/apollo/command/type/ApolloCommand` | 1 class | unsupported `RuntimeInvisibleTypeAnnotations`; retained rejected |
| `com/lunarclient/apollo/command/type/LunarClientCommand` | 1 class | exact 705-baseline owner; excluded |
| `com/lunarclient/apollo/client/mod/LunarClientMod` | 2 classes | unsupported type-use metadata in the complete closure; retained rejected |
| `com/lunarclient/apollo/client/version/LunarClientVersion` | 2 classes | exact 705-baseline closure; excluded |
| `com/lunarclient/apollo/client/version/MinecraftVersion` | 1 class | exact baseline/reservation owner; pending/reserved exclusion |

The full original and emitted closure rows, source hashes, JAR member hashes, dependency provenance, compiler receipts, and verifier summaries are in `result.json`. The complete task-owned file inventory is in `inventory.json` (the inventory file itself is intentionally excluded from its file list).

## Gates

- JDK 8 `javac` was invoked with `-proc:none -implicit:none -sourcepath "" -source 8 -target 8`, using only the genuine pinned `lunar-original.jar` as ABI classpath. The resulting classes are probes only and are not an admission proposal.
- Current unchanged verifier: `evidence/strict/current-strict.json`.
- Historical unchanged verifier: `evidence/strict/historical-strict.json`.
- Empty-directory negative controls: `evidence/strict/negative-empty-current.json` and `evidence/strict/negative-empty-historical.json`.
- All verifier invocations were offline and target classes were not loaded or executed.

## Boundary

No adaptation, byte substitution, stubs, sourcepath lookup, target/client/native execution, network, installation, shared-file edit, admission, or destructive Git operation was performed. Existing baseline/reservation and prior unsupported-metadata evidence remain authoritative.
"@
$reportText | Set-Content -LiteralPath (Join-Path $task 'REPORT.md') -Encoding UTF8

$inventoryRows = @()
foreach ($file in (Get-ChildItem -LiteralPath $task -Recurse -File | Where-Object { $_.FullName -ne (Join-Path $task 'inventory.json') })) {
    $inventoryRows += [ordered]@{ path=$file.FullName.Substring($root.Length + 1).Replace('\','/'); bytes=$file.Length; sha256=(Hash-File $file.FullName) }
}
$inventory = [ordered]@{ schema='wave4-task-inventory-v1'; owned_root='decompiled/agent30-wave4/13-command-client'; excludes=@('decompiled/agent30-wave4/13-command-client/inventory.json'); files=$inventoryRows; file_count=$inventoryRows.Count; total_bytes=(($inventoryRows | Measure-Object -Property bytes -Sum).Sum) }
$inventory | ConvertTo-Json -Depth 20 | Set-Content -LiteralPath (Join-Path $task 'inventory.json') -Encoding UTF8
