$ErrorActionPreference = 'Stop'
$task = (Resolve-Path (Split-Path -Parent $MyInvocation.MyCommand.Path)).Path
$repo = (Resolve-Path (Join-Path $task '..\..\..')).Path
$repoRel = { param([string]$p) $p.Substring($repo.Length + 1).Replace('\','/') }
$taskRel = { param([string]$p) $p.Substring($task.Length + 1).Replace('\','/') }
$hash = { param([string]$p) (Get-FileHash -Algorithm SHA256 -LiteralPath $p).Hash.ToLowerInvariant() }
$readJson = { param([string]$p) Get-Content -Raw -LiteralPath $p | ConvertFrom-Json }

$selectedOwners = @(
    'com/lunarclient/apollo/beam/v1/ResetBeaconBeamsMessageOrBuilder',
    'com/lunarclient/apollo/border/v1/ResetBordersMessageOrBuilder',
    'com/lunarclient/apollo/hologram/v1/ResetHologramsMessageOrBuilder',
    'com/lunarclient/apollo/nametag/v1/ResetNametagsMessageOrBuilder',
    'com/lunarclient/apollo/vignette/v1/ResetVignetteMessageOrBuilder'
)
$selectedEntries = @($selectedOwners | ForEach-Object { $_ + '.class' })

function Get-ManifestEntries($Manifest) {
    $found = @{}
    foreach($key in @('classes','accepted','ordinary','adapted','entries')) {
        foreach($row in @($Manifest.$key)) {
            if($null -eq $row) { continue }
            $entry = [string]$row.entry
            if(-not $entry) { $entry = [string]$row.originalEntry }
            if($entry -and $entry.EndsWith('.class')) { $found[$entry] = $true }
        }
    }
    if($Manifest.archive) {
        foreach($row in @($Manifest.archive.members) + @($Manifest.archive.entries)) {
            if($null -eq $row) { continue }
            $entry = [string]$row.entry
            if($entry -and $entry.EndsWith('.class')) { $found[$entry] = $true }
        }
    }
    return @($found.Keys | Sort-Object)
}

# Reconstruct the exact 682-entry admission head from the indexed base and append-only manifests.
$admissionDir = Join-Path $repo 'decompiled\roundtrip-candidates\coordinator-admissions-v10'
$baseIndexPath = Join-Path $repo 'decompiled\roundtrip-candidates\cycle-index-v8\class-index.json'
$baseIndex = & $readJson $baseIndexPath
$identities = @{}
$duplicateRows = @()
$baseEntries = @($baseIndex.classes | ForEach-Object { [string]$_.entry } | Where-Object { $_.EndsWith('.class') } | Sort-Object -Unique)
foreach($entry in $baseEntries) { $identities[$entry] = 'cycle-index-v8/class-index.json' }
$baselineInputs = @([ordered]@{
    path = & $repoRel $baseIndexPath
    sha256 = & $hash $baseIndexPath
    declaredUniqueEntries = $baseEntries.Count
    extractedUniqueEntries = $baseEntries.Count
})

$v9HeadPath = Join-Path $repo 'decompiled\roundtrip-candidates\coordinator-admissions-v9\admissions-008.json'
$v9Head = & $readJson $v9HeadPath
$v9Rows = @()
$v9AppendCount = [long]0
foreach($contribution in @($v9Head.contributions)) {
    $manifestPath = [string]$contribution.path
    if(-not $manifestPath) { continue }
    $manifestFull = Join-Path $repo ($manifestPath.Replace('/','\'))
    $manifest = & $readJson $manifestFull
    $entries = @(Get-ManifestEntries $manifest)
    $overlap = @($entries | Where-Object { $identities.ContainsKey($_) })
    foreach($entry in $entries) {
        if($identities.ContainsKey($entry)) { $duplicateRows += $entry } else { $identities[$entry] = $manifestPath }
    }
    $declaredV9 = if($null -ne $contribution.new_union) { [int]$contribution.new_union } else { [int]$contribution.new_ordinary + [int]$contribution.new_adapted }
    $v9AppendCount += $entries.Count
    $v9Rows += [ordered]@{
        path = $manifestPath
        sha256 = & $hash $manifestFull
        declaredNewUnion = $declaredV9
        extractedUniqueEntries = $entries.Count
        overlapBeforeAppend = $overlap
    }
}
$baselineInputs += [ordered]@{
    path = & $repoRel $v9HeadPath
    sha256 = & $hash $v9HeadPath
    declaredNewUnion = [int]$v9Head.current.union
    extractedAppendUniqueEntries = $v9AppendCount
    extractedContributions = $v9Rows
}

$v10Rows = @()
$v10AppendCount = [long]0
$admissionFiles = @(Get-ChildItem -LiteralPath $admissionDir -Filter 'admissions-*.json' | Sort-Object Name)
foreach($admissionFile in $admissionFiles) {
    $admission = & $readJson $admissionFile.FullName
    $manifestPath = [string]$admission.contribution.path
    if(-not $manifestPath) { continue }
    $manifestFull = Join-Path $repo ($manifestPath.Replace('/','\'))
    $manifest = & $readJson $manifestFull
    $entries = @(Get-ManifestEntries $manifest)
    $overlap = @($entries | Where-Object { $identities.ContainsKey($_) })
    foreach($entry in $entries) {
        if($identities.ContainsKey($entry)) { $duplicateRows += $entry } else { $identities[$entry] = $manifestPath }
    }
    $v10AppendCount += $entries.Count
    $declared = if($null -ne $admission.contribution.new_union) { [int]$admission.contribution.new_union } else { [int]$admission.new_union }
    $v10Rows += [ordered]@{
        admission = $admissionFile.Name
        admissionSha256 = & $hash $admissionFile.FullName
        manifest = $manifestPath
        manifestSha256 = & $hash $manifestFull
        declaredNewUnion = $declared
        extractedUniqueEntries = $entries.Count
        overlapBeforeAppend = $overlap
    }
}

# Previously reserved class identities are loaded directly from their cited evidence.
$reserved = @()
$chunkResultPath = Join-Path $repo 'decompiled\agent45-wave2\07-chunk-borders-recovery\result.json'
$chunkResult = & $readJson $chunkResultPath
$reserved += [ordered]@{entry=[string]$chunkResult.recovered.originalEntry;reason='prior chunk-border helper evidence';evidence=& $repoRel $chunkResultPath}
$waypointPath = Join-Path $repo 'decompiled\agent45-wave2\28-waypoints-flow\attempt-02\evidence\input-manifest.json'
$waypointManifest = & $readJson $waypointPath
foreach($row in @($waypointManifest.classes)) {
    $reserved += [ordered]@{entry=[string]$row.originalEntry;reason=('prior '+[string]$row.label+' reference evidence');evidence=& $repoRel $waypointPath}
}
$reservedSet = @{}
foreach($row in $reserved) { if($row.entry) { $reservedSet[$row.entry] = $true } }
$selectedRows = @($selectedEntries | ForEach-Object {
    [ordered]@{entry=$_;admitted=$identities.ContainsKey($_);reserved=$reservedSet.ContainsKey($_)}
})
$admissionOverlap = @($selectedRows | Where-Object admitted | ForEach-Object entry)
$reservedOverlap = @($selectedRows | Where-Object reserved | ForEach-Object entry)
$disjoint = ($identities.Count -eq 682 -and $duplicateRows.Count -eq 0 -and $admissionOverlap.Count -eq 0 -and $reservedOverlap.Count -eq 0)
$ledger = [ordered]@{
    schema = 'task13-disjointness-ledger-v2'
    baselineAdmission = 'decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-020.json'
    baselineCounts = [ordered]@{ordinary=336;adapted=346;union=682}
    reconstruction = [ordered]@{
        baseIndexPath = & $repoRel $baseIndexPath
        baseIndexSha256 = & $hash $baseIndexPath
        baseIndexUniqueEntries = $baseEntries.Count
        v9HeadPath = & $repoRel $v9HeadPath
        v9AppendUniqueEntries = $v9AppendCount
        v10AppendUniqueEntries = $v10AppendCount
        uniqueIdentityUnion = $identities.Count
        duplicateAcrossAppendRows = $duplicateRows.Count
        appendBase = $baselineInputs
    }
    admission020Sha256 = & $hash (Join-Path $admissionDir 'admissions-020.json')
    v10AdmissionContributions = $v10Rows
    reservedReferenceEntries = $reserved
    selectedEntries = $selectedRows
    selectedAdmissionOverlap = $admissionOverlap
    selectedReservedOverlap = $reservedOverlap
    disjoint = $disjoint
}
$ledgerPath = Join-Path $task 'evidence/identity-ledger-final.json'
$ledger | ConvertTo-Json -Depth 14 | Set-Content -LiteralPath $ledgerPath -Encoding UTF8

# Extract and hash only the selected original class entries; do not load or execute them.
$jar = Join-Path $repo 'lunar-original.jar'
$jarSha = & $hash $jar
$closureDir = Join-Path $task 'evidence/original-protocol-classes'
Add-Type -AssemblyName System.IO.Compression.FileSystem
$zip = [IO.Compression.ZipFile]::OpenRead($jar)
$closureRows = @()
try {
    foreach($entry in $selectedEntries) {
        $zipEntry = $zip.GetEntry($entry)
        if($null -eq $zipEntry) { throw "Original JAR is missing selected entry: $entry" }
        $out = Join-Path $closureDir ($entry.Replace('/','\'))
        New-Item -ItemType Directory -Force -Path (Split-Path $out) | Out-Null
        [IO.Compression.ZipFileExtensions]::ExtractToFile($zipEntry, $out, $true)
        $closureRows += [ordered]@{entry=$entry;path=(& $taskRel $out);bytes=(Get-Item $out).Length;sha256=(& $hash $out)}
    }
} finally { $zip.Dispose() }
$closure = [ordered]@{
    schema = 'task13-original-closure-v2'
    jarPath = 'lunar-original.jar'
    jarSha256 = $jarSha
    extraction = 'Selected original JAR entries extracted as data only; no class loading or execution.'
    entries = $closureRows
}
$closurePath = Join-Path $task 'evidence/original-protocol-closure.json'
$closure | ConvertTo-Json -Depth 8 | Set-Content -LiteralPath $closurePath -Encoding UTF8

# Verify source pairs and preserve exact hashes for the final five one-class source units.
$sourceRows = @()
foreach($owner in $selectedOwners) {
    $relativeSource = $owner.Replace('/','\') + '.java'
    $readable = Join-Path $task ('sources/final/readable/' + $relativeSource)
    $raw = Join-Path $task ('sources/final/raw/' + $relativeSource)
    $readableHash = & $hash $readable
    $rawHash = & $hash $raw
    if($readableHash -ne $rawHash) { throw "Readable/raw source differs for $owner" }
    $sourceRows += [ordered]@{
        owner = $owner
        readablePath = & $taskRel $readable
        readableBytes = (Get-Item $readable).Length
        readableSha256 = $readableHash
        rawPath = & $taskRel $raw
        rawBytes = (Get-Item $raw).Length
        rawSha256 = $rawHash
        readableRawIdentical = $true
        closureEntries = @($owner + '.class')
    }
}
$sourceInventory = [ordered]@{
    schema = 'task13-source-inventory-v2'
    originalJar = [ordered]@{path='lunar-original.jar';bytes=(Get-Item $jar).Length;sha256=$jarSha}
    sourceUnits = $sourceRows
    originalClosure = $closureRows
    dependencyPolicy = 'Original JAR used as read-only compile classpath and javap source. No dependency classes are included in the selected identity closure.'
}
$sourceInventoryPath = Join-Path $task 'evidence/source-inventory-final.json'
$sourceInventory | ConvertTo-Json -Depth 12 | Set-Content -LiteralPath $sourceInventoryPath -Encoding UTF8

$compile17 = & $readJson (Join-Path $task 'evidence/javac-jdk17-final-protocol-release8.json')
$compile21 = & $readJson (Join-Path $task 'evidence/javac-jdk21-final-protocol-release8.json')
$strict17Path = Join-Path $task 'evidence/strict-jdk17-final-protocol-release8.json'
$strict21Path = Join-Path $task 'evidence/strict-jdk21-final-protocol-release8.json'
$strict17 = & $readJson $strict17Path
$strict21 = & $readJson $strict21Path
$strict17Rows = @($strict17.results | ForEach-Object { [ordered]@{entry=$_.entry;status=$_.status;reason=$_.reason} })
$strict21Rows = @($strict21.results | ForEach-Object { [ordered]@{entry=$_.entry;status=$_.status;reason=$_.reason} })
$javapPath = Join-Path $task 'evidence/javap-final-protocol-command-r2.json'
$javapReceipt = & $readJson $javapPath
$rejected = [ordered]@{
    priorModelBatch = [ordered]@{
        owners = @('com/lunarclient/apollo/module/beam/Beam','com/lunarclient/apollo/module/border/Border','com/lunarclient/apollo/module/hologram/Hologram','com/lunarclient/apollo/module/nametag/Nametag','com/lunarclient/apollo/module/waypoint/Waypoint')
        disposition = 'Not used for final claims. Beam, Hologram, Nametag and Waypoint overlap the frozen class-index baseline; Border was disjoint but its outer class is UNRESOLVED by the unchanged verifier due RuntimeInvisibleTypeAnnotations.'
        evidence = @('evidence/strict-jdk17-release8.json','evidence/identity-ledger-final.json')
    }
    annotatedModelProbe = [ordered]@{
        owners = @('com/lunarclient/apollo/module/cooldown/Cooldown','com/lunarclient/apollo/module/cooldown/CooldownStyle','com/lunarclient/apollo/module/team/TeamMember','com/lunarclient/apollo/module/title/Title','com/lunarclient/apollo/module/vignette/Vignette')
        disposition = 'Not used for final claims: compilation succeeded, but the unchanged verifier reported 8 UNRESOLVED of 10 classes for unsupported RuntimeInvisibleTypeAnnotations.'
        evidence = @('evidence/strict-jdk17-recomputed-release8.json','evidence/strict-jdk21-recomputed-release8.json')
    }
    implementationProbe = [ordered]@{
        owners = @('com/lunarclient/apollo/module/beam/BeamModuleImpl','com/lunarclient/apollo/module/border/BorderModuleImpl','com/lunarclient/apollo/module/hologram/HologramModuleImpl','com/lunarclient/apollo/module/nametag/NametagModuleImpl','com/lunarclient/apollo/module/vignette/VignetteModuleImpl')
        disposition = 'Not qualified: readable CFR source compilation fails on mangled protobuf builder method names that are absent from the original JAR builder API.'
        evidence = @('evidence/javac-jdk17-impl-release8-r2.json')
    }
}

$result = [ordered]@{
    schema = 'agent45-wave3-task13-world-render-batch-result-v2'
    task = '13-world-render-batch'
    status = if($disjoint -and $compile17.exitCode -eq 0 -and $compile21.exitCode -eq 0 -and $strict17.matched -eq 5 -and $strict17.unresolved -eq 0 -and $strict17.mismatched -eq 0 -and $strict21.matched -eq 5 -and $strict21.unresolved -eq 0 -and $strict21.mismatched -eq 0) {'COMPLETE_FIVE_DISJOINT_STRICT_MATCHES'} else {'BLOCKED_VALIDATION'}
    scope = [ordered]@{sourceUnits=5;qualifiedSourceUnits=5;qualifiedIdentities=5;blockedSourceUnits=0;ordinary=0;adapted=5;wholeClientReadiness='UNKNOWN';targetExecution=$false;network=$false;sharedWrites=$false;nestedAgents=$false}
    baseline = [ordered]@{admission='decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-020.json';ordinary=336;adapted=346;union=682;ledger='evidence/identity-ledger-final.json';reconstructedUnion=$identities.Count;disjoint=$disjoint}
    qualified = @($sourceRows | ForEach-Object { [ordered]@{owner=$_.owner;pipeline='adapted';closure=$_.closureEntries;source=$_.readablePath} })
    compilation = [ordered]@{
        release='8'
        jdk17=[ordered]@{receipt='evidence/javac-jdk17-final-protocol-release8.json';exitCode=$compile17.exitCode;sourceCount=$compile17.sourceCount}
        jdk21=[ordered]@{receipt='evidence/javac-jdk21-final-protocol-release8.json';exitCode=$compile21.exitCode;sourceCount=$compile21.sourceCount}
        sourcePatches=@()
        targetClassesLoadedOrExecuted=$false
    }
    strict = [ordered]@{
        policy='resolved-class-structure-v1'
        jdk17=[ordered]@{report='evidence/strict-jdk17-final-protocol-release8.json';receipt='evidence/strict-command-jdk17-final-protocol-release8.json';selected=$strict17.selected;matched=$strict17.matched;mismatched=$strict17.mismatched;unresolved=$strict17.unresolved;exitCode=0;results=$strict17Rows}
        jdk21=[ordered]@{report='evidence/strict-jdk21-final-protocol-release8.json';receipt='evidence/strict-command-jdk21-final-protocol-release8.json';selected=$strict21.selected;matched=$strict21.matched;mismatched=$strict21.mismatched;unresolved=$strict21.unresolved;exitCode=0;results=$strict21Rows}
        originalByteIdentityProven=$false
        wholeOriginalJarProven=$false
    }
    staticEvidence=[ordered]@{originalClosure='evidence/original-protocol-closure.json';javap='evidence/javap-final-protocol-command-r2.json';sourceInventory='evidence/source-inventory-final.json'}
    rejectedAttempts=$rejected
    qualifications=@('All five selected identities are disjoint from the reconstructed admissions-020 union and the reserved chunk-border/waypoint reference identities.','Each selected source is a complete one-class OrBuilder interface; readable and raw source copies are byte-identical.','Strict MATCH is limited to the five selected entries under resolved-class-structure-v1 and does not establish original source-text identity, original classfile byte identity, runtime behavior, dependency completeness, or whole-client readiness.','The task proposes adapted identities for coordinator consideration; the shared admission ledger remains unchanged.','Earlier candidate runs, failed compilations, unresolved reports and their inventories are retained and explicitly excluded from the final qualification.')
}
$resultPath = Join-Path $task 'result.json'
$result | ConvertTo-Json -Depth 16 | Set-Content -LiteralPath $resultPath -Encoding UTF8

$report = @'
# Task 13 — World/render API batch

## Outcome

Five complete, disjoint one-class API helper units pass the unchanged strict structural verifier:

- `com/lunarclient/apollo/beam/v1/ResetBeaconBeamsMessageOrBuilder`
- `com/lunarclient/apollo/border/v1/ResetBordersMessageOrBuilder`
- `com/lunarclient/apollo/hologram/v1/ResetHologramsMessageOrBuilder`
- `com/lunarclient/apollo/nametag/v1/ResetNametagsMessageOrBuilder`
- `com/lunarclient/apollo/vignette/v1/ResetVignetteMessageOrBuilder`

Each is a single `.class` source closure with no nested classes. The final source files are exact readable/raw copies. The current status is a five-identity adapted-source proposal; the shared admission ledger was not edited.

## Verification and provenance

- Admission head: `admissions-020.json` (336 ordinary + 346 adapted = 682).
- Reconstructed identity and reservation check: `evidence/identity-ledger-final.json` (682 identities; zero candidate overlap).
- Original class extraction and hashes: `evidence/original-protocol-closure.json`.
- Original-JAR `javap -private -s -v` output and command receipt: `evidence/javap-final-protocol-command-r2.json` and `evidence/javap/`.
- Source hashes and readable/raw equality: `evidence/source-inventory-final.json`.
- JDK 17 and JDK 21 both compiled the five exact final sources with `--release 8` (exit 0); see the `javac-jdk*-final-protocol-release8.json` receipts.
- Unchanged strict verifier: 5/5 MATCH, 0 mismatch, 0 unresolved on each JDK; see `evidence/strict-jdk17-final-protocol-release8.json` and `evidence/strict-jdk21-final-protocol-release8.json` with command receipts.

## Rejected candidate evidence retained

The earlier Beam/Border/Hologram/Nametag/Waypoint model trial was not carried into the final result: four owners overlap the frozen baseline, while Border is unresolved by the unchanged verifier because of its type-annotation attribute. A second annotated-model probe was also excluded (8/10 unresolved). A module-implementation probe was not qualified because CFR-rendered protobuf builder method names do not resolve against the original JAR API. All sources, outputs, failed attempts and diagnostics remain in this task directory; see `result.json` for the exact evidence pointers.

## Limitations

The strict result establishes structural equality only for the five selected class entries under `resolved-class-structure-v1`. It does not prove original source text, byte-for-byte classfile identity, runtime behavior, complete dependencies, module completion, or whole-client readiness. Original JAR use was read-only for static inspection and compilation; target/client code was not run. Coordinator admission remains pending.

`result.json` is the machine-readable status. `inventory.json` lists all task-owned files except itself.
'@
Set-Content -LiteralPath (Join-Path $task 'REPORT.md') -Value $report -Encoding UTF8

# Inventory all task-owned files. The manifest self-excludes by design.
$files = @()
$totalBytes = [long]0
$inventoryPath = Join-Path $task 'inventory.json'
foreach($file in @(Get-ChildItem -LiteralPath $task -Recurse -File | Sort-Object FullName)) {
    if([string]::Equals($file.FullName, $inventoryPath, [StringComparison]::OrdinalIgnoreCase)) { continue }
    $totalBytes += [long]$file.Length
    $files += [ordered]@{path=(& $taskRel $file.FullName);bytes=$file.Length;sha256=(& $hash $file.FullName)}
}
$inventory = [ordered]@{
    schema='task13-owned-inventory-v2'
    task='13-world-render-batch'
    root='decompiled/agent45-wave3/13-world-render-batch'
    selfExcluded=$true
    files=$files
    fileCount=$files.Count
    totalBytes=$totalBytes
}
$inventory | ConvertTo-Json -Depth 8 | Set-Content -LiteralPath $inventoryPath -Encoding UTF8

if(-not $disjoint) { throw 'Final disjointness validation failed.' }
if($strict17.matched -ne 5 -or $strict17.unresolved -ne 0 -or $strict17.mismatched -ne 0) { throw 'JDK 17 strict validation failed.' }
if($strict21.matched -ne 5 -or $strict21.unresolved -ne 0 -or $strict21.mismatched -ne 0) { throw 'JDK 21 strict validation failed.' }
Write-Output "final evidence written; status=$($result.status); inventory files=$($files.Count); admission identities=$($identities.Count)"
