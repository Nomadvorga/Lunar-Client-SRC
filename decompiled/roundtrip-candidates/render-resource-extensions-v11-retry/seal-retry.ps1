$ErrorActionPreference = 'Stop'
Set-StrictMode -Version Latest
Add-Type -AssemblyName System.IO.Compression.FileSystem

$workspace = (Resolve-Path (Join-Path $PSScriptRoot '../../..')).Path
$scope = 'render-resource-extensions-v11-retry'
$candidate = "decompiled/roundtrip-candidates/$scope"
$scratch = "fabric-mod/build/$scope"
$run = "$scratch/original-roundtrip"
$durableRun = "$candidate/evidence/original-roundtrip/run"
$document = "fabric-mod/docs/deobfuscation/roundtrip/$scope.md"
$owner = 'com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'
$parent = 'com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO'
$reservationPath = 'decompiled/roundtrip-candidates/cycle-v11-coordination/reserved-inputs.json'
$originalPath = 'lunar-original.jar'
$verifierPath = 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'
$roundtripPath = 'fabric-mod/tools/deobfuscation/OriginalRoundtrip.java'
$compilerWorkerPath = 'fabric-mod/tools/deobfuscation/OriginalSourceCompiler.java'
$expectedReservation = '546ffb162d46a0ebc34923ecadccbd43c76afbc7f8557c95ecb7492db69c98fc'
$expectedOriginal = '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'
$expectedVerifier = '89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87'
$reservation = $null
$checks = [Collections.Generic.List[object]]::new()

function Abs([string]$Path) { Join-Path $workspace $Path }
function Rel([string]$Path) { [IO.Path]::GetRelativePath($workspace, $Path).Replace('\', '/') }
function Hash([string]$Path) { (Get-FileHash -LiteralPath (Abs $Path) -Algorithm SHA256).Hash.ToLowerInvariant() }
function HashAbsolute([string]$Path) { (Get-FileHash -LiteralPath $Path -Algorithm SHA256).Hash.ToLowerInvariant() }
function Pin([string]$Path) {
    $full = Abs $Path
    [ordered]@{ path = $Path; bytes = (Get-Item -LiteralPath $full).Length; sha256 = Hash $Path }
}
function PinAbsolute([string]$Path) {
    [ordered]@{ path = $Path; bytes = (Get-Item -LiteralPath $Path).Length; sha256 = HashAbsolute $Path }
}
function WriteJson([string]$Path, $Value) {
    $full = Abs $Path
    [IO.Directory]::CreateDirectory([IO.Path]::GetDirectoryName($full)) | Out-Null
    [IO.File]::WriteAllText($full, ($Value | ConvertTo-Json -Depth 100) + "`n", [Text.UTF8Encoding]::new($false))
}
function WriteText([string]$Path, [string]$Value) {
    $full = Abs $Path
    [IO.Directory]::CreateDirectory([IO.Path]::GetDirectoryName($full)) | Out-Null
    [IO.File]::WriteAllText($full, $Value, [Text.UTF8Encoding]::new($false))
}
function ReadJson([string]$Path) { Get-Content -LiteralPath (Abs $Path) -Raw | ConvertFrom-Json }
function Check([string]$Name, [bool]$Pass) {
    $checks.Add([ordered]@{ check = $Name; pass = $Pass })
    if (-not $Pass) { throw "Seal check failed: $Name" }
}
function Files([string]$Root) {
    $full = Abs $Root
    if (-not (Test-Path -LiteralPath $full -PathType Container)) { throw "Missing tree: $Root" }
    @(
        Get-ChildItem -LiteralPath $full -Recurse -File -Force | Where-Object {
            -not ($Root -ceq $candidate -and $_.FullName -ceq (Abs "$candidate/inventory.json"))
        } | Sort-Object FullName | ForEach-Object {
            if ($_.Attributes -band [IO.FileAttributes]::ReparsePoint) { throw "Reparse point: $($_.FullName)" }
            [ordered]@{ path = Rel $_.FullName; bytes = $_.Length; sha256 = HashAbsolute $_.FullName }
        }
    )
}
function EntrySha([IO.Compression.ZipArchiveEntry]$Entry) {
    $sha = [Security.Cryptography.SHA256]::Create()
    $stream = $Entry.Open()
    try { return ([BitConverter]::ToString($sha.ComputeHash($stream))).Replace('-', '').ToLowerInvariant() }
    finally { $stream.Dispose(); $sha.Dispose() }
}
function NewArchive([string]$SourceRoot, [string]$ArchivePath) {
    $sourceFull = Abs $SourceRoot
    $archiveFull = Abs $ArchivePath
    if (Test-Path -LiteralPath $archiveFull) { [IO.File]::Delete($archiveFull) }
    [IO.Directory]::CreateDirectory([IO.Path]::GetDirectoryName($archiveFull)) | Out-Null
    $sourceFiles = @(Get-ChildItem -LiteralPath $sourceFull -Recurse -File -Force | Sort-Object FullName)
    $zip = [IO.Compression.ZipFile]::Open($archiveFull, [IO.Compression.ZipArchiveMode]::Create)
    try {
        foreach ($file in $sourceFiles) {
            $member = [IO.Path]::GetRelativePath($sourceFull, $file.FullName).Replace('\', '/')
            [IO.Compression.ZipFileExtensions]::CreateEntryFromFile($zip, $file.FullName, $member, [IO.Compression.CompressionLevel]::Optimal) | Out-Null
        }
    } finally { $zip.Dispose() }
    $members = [Collections.Generic.List[object]]::new()
    $names = [Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
    $zip = [IO.Compression.ZipFile]::OpenRead($archiveFull)
    try {
        foreach ($entry in $zip.Entries) {
            if (-not $names.Add($entry.FullName)) { throw "Duplicate archive entry: $($entry.FullName)" }
            $memberHash = EntrySha $entry
            $source = $sourceFiles | Where-Object { [IO.Path]::GetRelativePath($sourceFull, $_.FullName).Replace('\', '/') -ceq $entry.FullName }
            if (@($source).Count -ne 1 -or $source.Length -ne $entry.Length -or (HashAbsolute $source.FullName) -cne $memberHash) { throw "Archive member mismatch: $($entry.FullName)" }
            $members.Add([ordered]@{ entry = $entry.FullName; bytes = $entry.Length; sha256 = $memberHash })
        }
    } finally { $zip.Dispose() }
    if ($members.Count -ne $sourceFiles.Count) { throw "Archive incomplete: $ArchivePath" }
    [ordered]@{ archive = Pin $ArchivePath; complete_member_hash_readback = $true; members = @($members.ToArray()) }
}
function JarMember([string]$EntryName) {
    $zip = [IO.Compression.ZipFile]::OpenRead((Abs $originalPath))
    try {
        $entries = @($zip.Entries | Where-Object FullName -CEQ $EntryName)
        if ($entries.Count -ne 1) { throw "Expected exactly one original member: $EntryName" }
        $entry = $entries[0]
        [ordered]@{ entry = $EntryName; bytes = $entry.Length; sha256 = EntrySha $entry; archive = $originalPath; archive_sha256 = $expectedOriginal }
    } finally { $zip.Dispose() }
}
function NormalizeId($Value) {
    if ($Value -is [string]) { return ($Value -replace '\.class$', '') }
    foreach ($property in @('owner', 'root', 'entry')) {
        if ($null -ne $Value.PSObject.Properties[$property]) { return ([string]$Value.$property -replace '\.class$', '') }
    }
    return ''
}
function RootHits([string]$Id) {
    return @($reservation.reserved_source_owner_roots | ForEach-Object { NormalizeId $_ } | Where-Object {
        $Id -eq $_ -or $Id.StartsWith($_ + '$', [StringComparison]::Ordinal) -or $Id.StartsWith($_ + '/', [StringComparison]::Ordinal)
    })
}

# Preserve every byte of the official run and its launcher observation before sealing.
if (-not (Test-Path -LiteralPath (Abs $durableRun))) {
    Copy-Item -LiteralPath (Abs $run) -Destination (Abs $durableRun) -Recurse -Force
    Copy-Item -LiteralPath (Abs "$scratch/original-roundtrip-launcher.log") -Destination (Abs "$durableRun/original-roundtrip-launcher.log") -Force
}

$reservationBytes = [IO.File]::ReadAllBytes((Abs $reservationPath))
$reservationSha = ([BitConverter]::ToString([Security.Cryptography.SHA256]::HashData($reservationBytes))).Replace('-', '').ToLowerInvariant()
Check 'cycle-v11 reservation snapshot SHA-256' ($reservationSha -ceq $expectedReservation)
$reservation = ReadJson $reservationPath
Check 'reservation schema' ($reservation.schema -ceq 'cycle-v11-owner-reservations-v1')
Check 'reservation admitted count' ($reservation.admitted_entries.Count -eq 622)
Check 'reservation proposal-only count' ($reservation.unadmitted_v10_proposal_entries.Count -eq 43)
Check 'reservation owner-root count' ($reservation.reserved_source_owner_roots.Count -eq 517)
Check 'reservation baseline' ($reservation.baseline.union -eq 622 -and $reservation.baseline.ordinary -eq 303 -and $reservation.baseline.adapted -eq 319)
Check 'original JAR SHA-256' ((Hash $originalPath) -ceq $expectedOriginal)
Check 'strict verifier SHA-256' ((Hash $verifierPath) -ceq $expectedVerifier)
Check 'selected owner has no reservation-root hit' (@(RootHits $owner).Count -eq 0)
Check 'direct dependency has no reservation-root hit' (@(RootHits $parent).Count -eq 0)

$report = ReadJson "$durableRun/report.json"
$strict = ReadJson "$durableRun/class-equivalence.json"
$strictRow = @($strict.results | Where-Object { $_.entry -ceq ("$owner" + '.class') })
Check 'roundtrip structural match' ($report.status -ceq 'STRUCTURAL_MATCH' -and $report.errors.Count -eq 0)
Check 'strict result counts' ($strict.selected -eq 1 -and $strict.matched -eq 1 -and $strict.mismatched -eq 0 -and $strict.unresolved -eq 0 -and $strict.original_missing -eq 0)
Check 'strict result owner row' ($strictRow.Count -eq 1 -and $strictRow[0].status -ceq 'MATCH')
Check 'no target execution' ($report.runtime_tested -eq $false -and $strict.target_classes_loaded_or_executed -eq $false)
Check 'one complete emitted class' ($report.generated_class_entries.Count -eq 1 -and $report.generated_class_entries[0] -ceq "$owner.class")

$rawSource = "decompiled/render-complete/raw/$owner.java"
$source = "$candidate/sources/$owner.java"
Check 'source snapshot equals raw source' ((Hash $rawSource) -ceq (Hash $source))
Check 'source snapshot equals report input' ((@($report.inputs | Where-Object { $_.path -ceq $source })[0]).sha256 -ceq (Hash $source))
Check 'report uses pinned verifier' ((@($report.inputs | Where-Object { $_.path -ceq $verifierPath })[0]).sha256 -ceq $expectedVerifier)
Check 'report uses pinned original JAR' ((@($report.inputs | Where-Object { $_.path -ceq $originalPath })[0]).sha256 -ceq $expectedOriginal)

$emitted = "$durableRun/classes/$owner.class"
$emittedHash = Hash $emitted
$originalMember = JarMember "$owner.class"
Check 'strict original member binding' ($strictRow[0].original_sha256 -ceq $originalMember.sha256)
Check 'strict emitted member binding' ($strictRow[0].recompiled_sha256 -ceq $emittedHash)

$toolSourceRoot = "$candidate/evidence/tool-sources"
[IO.Directory]::CreateDirectory((Abs $toolSourceRoot)) | Out-Null
foreach ($path in @($verifierPath, $roundtripPath, $compilerWorkerPath)) {
    $dest = "$toolSourceRoot/$([IO.Path]::GetFileName($path))"
    if (Test-Path -LiteralPath (Abs $dest)) {
        Check "tool snapshot already preserved: $path" ((Hash $path) -ceq (Hash $dest))
    } else {
        Copy-Item -LiteralPath (Abs $path) -Destination (Abs $dest)
    }
    Check "tool snapshot: $path" ((Hash $path) -ceq (Hash $dest))
}

$acceptedArchive = NewArchive "$run/classes" "$candidate/evidence/classes/accepted-complete-scope.zip"
$buildArchive = NewArchive $scratch "$candidate/evidence/classes/complete-build-snapshot.zip"
WriteJson "$candidate/evidence/archives.json" ([ordered]@{
    schema = 'render-resource-extensions-v11-retry-archives-v1'
    accepted = $acceptedArchive
    complete_build = $buildArchive
    source_tree = 'Official OriginalRoundtrip classes output and complete uniquely scoped scratch output; no post-compile class rewriting.'
})

$sourceText = Get-Content -LiteralPath (Abs $source) -Raw
$imports = @($sourceText -split "`r?`n" | Where-Object { $_ -match '^import\s+' } | ForEach-Object { ($_ -replace '^import\s+', '') -replace ';\s*$', '' })
$directSuppliers = [Collections.Generic.List[object]]::new()
foreach ($import in $imports) {
    $binary = $import -replace '\.', '/'
    $member = JarMember "$binary.class"
    $directSuppliers.Add([ordered]@{ import = $import; original_member = $member; role = 'genuine nonselected declaration supplier' })
}
WriteJson "$candidate/evidence/dependencies.json" ([ordered]@{
    schema = 'render-resource-extensions-v11-retry-dependencies-v1'
    source_imports = $imports
    direct_suppliers = @($directSuppliers.ToArray())
    ordered_classpath = @((Pin $originalPath))
    hidden_selected_implementation = $report.hidden_classpath_classes
    hidden_lookup_observed = ((Get-Content -LiteralPath (Abs "$durableRun/compile.log") -Raw) -match 'hidden_classpath_classes_observed=')
    closure = 'Direct import declaration suppliers are recorded. The selected implementation is hidden from classpath lookup. This does not establish transitive runtime or client closure.'
})

$emittedRows = @(Files "$durableRun/classes")
WriteJson "$candidate/evidence/stages.json" ([ordered]@{
    schema = 'render-resource-extensions-v11-retry-stages-v1'
    source = (Pin $source)
    raw_source = (Pin $rawSource)
    compiler_input = (Pin $source)
    source_text_edits = 0
    raw_compile = [ordered]@{ output = $emittedRows; compiler_exit = 0 }
    namespace_stage = 'NOT_INVOKED'
    member_name_stage = 'NOT_INVOKED'
    frame_stage = 'NOT_INVOKED'
    accepted_stage = 'h1-raw'
    original_closure = @("$owner.class")
    emitted_closure = @($emittedRows[0].path.Substring(("$durableRun/classes/").Length))
    nested_original_entries = @()
    nested_emitted_entries = @()
    complete_source_unit = $true
    strict_report = (Pin "$durableRun/class-equivalence.json")
})

$receipt = [ordered]@{
    schema = 'render-resource-extensions-v11-retry-command-receipts-v1'
    target_code_loaded_or_executed = $false
    commands = @(
        [ordered]@{ label = 'java-source-launcher'; executable = (PinAbsolute 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/java.exe'); argv = @('-Xmx512m','fabric-mod/tools/deobfuscation/OriginalRoundtrip.java','--workspace-root',$workspace,'--manifest',(Abs "$candidate/evidence/original-roundtrip.json"),'--output',(Abs $run),'--javac','C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javac.exe','--timeout-seconds','180'); exit = 0; log = (Pin "$durableRun/original-roundtrip-launcher.log") },
        [ordered]@{ label = 'compiler-version'; argv = @('javac','-version'); observed = $report.compiler_version; exit = 0; log = (Pin "$durableRun/javac-version.log") },
        [ordered]@{ label = 'target-compiler-worker'; argv = $report.compiler_command; exit = 0; log = (Pin "$durableRun/compile.log"); arguments = (Pin "$durableRun/compiler-worker.args") },
        [ordered]@{ label = 'strict-verifier'; argv = $report.verifier_command; exit = 0; log = (Pin "$durableRun/class-equivalence.log"); report = (Pin "$durableRun/class-equivalence.json") }
    )
    tool_compile_logs = @((Pin "$durableRun/compiler-worker-build.log"),(Pin "$durableRun/verifier-compile.log"))
    qualification = 'Native child exits and logs retained from the official coordinator output. The coordinator internally compiles the unchanged worker and verifier; those internal compiler exits are represented by their durable logs.'
}
WriteJson "$candidate/evidence/command-receipts.json" $receipt

$classRecord = [ordered]@{
    owner = $owner
    entry = "$owner.class"
    role = 'shader uniform bridge'
    classification = 'ordinary'
    source_unit = "$candidate/sources/$owner.java"
    raw_source = $rawSource
    source_sha256 = Hash $source
    compiler_input = "$candidate/sources/$owner.java"
    compiler_input_sha256 = Hash $source
    source_closure = @("$owner.class")
    original_closure = @("$owner.class")
    emitted_closure = @("$owner.class")
    original_archive = $originalPath
    original_archive_sha256 = $expectedOriginal
    original_member = "$owner.class"
    original_sha256 = $originalMember.sha256
    accepted_sha256 = $emittedHash
    bytes = (Get-Item -LiteralPath (Abs $emitted)).Length
    accepted_stage = 'h1-raw'
    strict_report = "$candidate/evidence/original-roundtrip/run/class-equivalence.json"
    strict_report_sha256 = Hash "$durableRun/class-equivalence.json"
    strict_status = 'MATCH'
    compiler_exit = 0
    complete_source_unit = $true
    nested_original_entries = @()
    nested_emitted_entries = @()
    accepted_archive = "$candidate/evidence/classes/accepted-complete-scope.zip"
    accepted_archive_sha256 = $acceptedArchive.archive.sha256
    accepted_archive_member = "$owner.class"
}
WriteJson "$candidate/accepted-classes.json" ([ordered]@{
    schema = 'render-resource-extensions-v11-retry-accepted-v1'
    status = 'PROPOSED_PENDING_INDEPENDENT_COORDINATOR_REVIEW'
    baseline = 622
    source_units = 1
    classes = 1
    ordinary = 1
    adapted = 0
    archive = $acceptedArchive
    complete_readback = $true
    entries = @($classRecord)
    original_jar_sha256 = $expectedOriginal
    verifier_sha256 = $expectedVerifier
    policy = 'resolved-class-structure-v1'
})

$resultLimitations = @(
    'Structural class-shape recovery only; source comments/text identity, runtime behavior, Fabric linkage, JVM verification, native/GL behavior, pixel parity and whole-client readiness are unproven.',
    'Direct declaration suppliers and selected owner closure are recorded; this does not prove complete transitive runtime closure.',
    'Current hash checks and after-first-read pins do not establish historical before-first-read protection timing.',
    'The candidate is proposed, not coordinator-admitted; global totals are unchanged.',
    'No namespace, member-name or frame adaptation was needed or invoked; the result is ordinary.',
    'No active v11 peer tree was inspected. The authoritative reservation snapshot excludes the admitted and unadmitted v10 identities plus 517 owner roots including nested classes.'
)
WriteJson "$candidate/result.json" ([ordered]@{
    schema = 'render-resource-extensions-v11-retry-result-v1'
    status = 'SEALED_PROPOSED_ADDITION_PENDING_COORDINATOR_REVIEW'
    scope = $scope
    policy = 'resolved-class-structure-v1'
    baseline = [ordered]@{ ordinary = 303; adapted = 319; union = 622; whole_client_readiness = 'UNKNOWN' }
    proposed_additions = [ordered]@{ ordinary = 1; adapted = 0; union = 1 }
    selected = [ordered]@{ source_units = 1; original_classes = 1; emitted_classes = 1; nested_classes = 0; partial_source_units = 0 }
    observed = [ordered]@{ compiler_exit = 0; raw = [ordered]@{ matched = $strict.matched; mismatched = $strict.mismatched; unresolved = $strict.unresolved; strict_exit = 0 }; inverse = $null }
    invocation_counts = [ordered]@{ target_compiler = 1; strict_oracle = 1; namespace_restoration = 0; name_transform = 0; frame_transform = 0; optional_subset_compilations = 0; replayed_historical_jobs = 0 }
    source_and_emission = [ordered]@{ raw_source_sha256 = Hash $source; emitted_class_sha256 = $emittedHash; complete_source_unit = $true; source_text_identity_proven = $false }
    original_jar_sha256 = $expectedOriginal
    verifier_sha256 = $expectedVerifier
    class = $classRecord
    evidence = @('evidence/preflight.json','evidence/reserved-inputs.json','evidence/dependencies.json','evidence/stages.json','evidence/command-receipts.json','evidence/archives.json')
    target_execution = $false
    git_operations = 0
    downloads = 0
    delegation = 0
    global_totals_modified = $false
    whole_client_readiness = 'UNKNOWN'
    limitations = $resultLimitations
    background_writes_remaining = 0
})

$protected = [Collections.Generic.List[object]]::new()
foreach ($path in @($reservationPath,$originalPath,$verifierPath,$roundtripPath,$compilerWorkerPath,$source,$rawSource,"$candidate/evidence/original-roundtrip.json","$candidate/evidence/preflight.json")) { $protected.Add((Pin $path)) }
$protected.Add((PinAbsolute 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/java.exe'))
$protected.Add((PinAbsolute 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javac.exe'))
WriteJson "$candidate/protected-hashes.json" ([ordered]@{
    schema = 'render-resource-extensions-v11-retry-protected-hashes-v1'
    files = @($protected.ToArray())
    timing = 'AFTER_FIRST_READ_AND_USE_CURRENT_ONLY'
    qualification = 'Runner input hashes bind the native run. Additional sealing pins were recorded after first read/use; present equality is not retrospective timing proof.'
    original_jar_sha256 = $expectedOriginal
    verifier_sha256 = $expectedVerifier
    policy = 'resolved-class-structure-v1'
})

$resultMarkdown = @'
# Render/resource extensions v11 retry

**Sealed proposal: 1 ordinary class from 1 complete source unit; 0 adapted classes.** The known baseline remains **622** identities: 303 ordinary and 319 adapted. Whole-client readiness remains unknown. The candidate is pending independent coordinator review; global totals were not changed.

## Selection and reservation

The authoritative v11 reservation snapshot was verified before selection:

- `decompiled/roundtrip-candidates/cycle-v11-coordination/reserved-inputs.json`
- SHA-256: __RESERVATION_SHA__
- 622 admitted entries, 43 unadmitted v10 proposal entries, and 517 reserved owner roots, including nested classes

The selected owner and its direct declaration dependency have no exact admitted/proposal identity or reserved-root hit. No active v11 peer tree was inspected. The prior `render-resource-extensions-v11` output remains separate and was not used as candidate output.

Selected owner: `__OWNER__`

Role: shader uniform bridge. Raw and candidate source SHA-256: `__SOURCE_SHA__`. The source is copied byte-for-byte from the raw CFR output; no source edits were made.

## Official roundtrip and strict verification

The unchanged `OriginalRoundtrip.java` process used JDK 17.0.19, `--release 17`, `-proc:none`, `-implicit:none`, UTF-8, empty sourcepath, the original JAR classpath, and lookup hiding for the selected implementation. Its target compiler exited **0** and emitted exactly one class with no nested closure. The unchanged verifier source pin is `__VERIFIER_SHA__`, policy `resolved-class-structure-v1`.

Strict result: **1 MATCH / 0 MISMATCH / 0 UNRESOLVED / 0 ORIGINAL_MISSING**, verifier exit **0**. The original class SHA-256 is `__ORIGINAL_CLASS_SHA__`; the emitted accepted class SHA-256 is `__EMITTED_CLASS_SHA__`. The complete original roundtrip output, compiler arguments, worker/verifier classes, logs, report and full strict JSON are retained in `evidence/original-roundtrip/run/`.

No namespace restoration, member-name transformation, frame transformation, byte grafting, metadata removal or flag patching was used. The output is ordinary, not adapted. The accepted complete-scope archive and full build snapshot include member SHA-256 readback records.

## Evidence and limitations

Direct imported declaration suppliers, original-member hashes, ordered classpath, selected-class lookup exclusion, source/compiler hashes, command receipts, raw emissions and archives are machine-readable under `evidence/`. The supplied original JAR SHA-256 is `__ORIGINAL_JAR_SHA__`.

This is a structural recovery proposal only. It does not establish original source text/comments, runtime behavior, transitive runtime closure, Fabric linkage, JVM verification, native/GL behavior, pixel parity or whole-client readiness. Hashes and pins recorded after first read/use do not prove historical protection timing. No Git, download, delegation, target/client/native execution, active-peer inspection or shared-tool edit occurred.

`inventory.json` is written last and covers the complete candidate tree, uniquely scoped scratch tree and matching document, excluding only itself.
'@
$resultMarkdown = $resultMarkdown.Replace('__RESERVATION_SHA__', $expectedReservation).
    Replace('__OWNER__', $owner).
    Replace('__SOURCE_SHA__', (Hash $source)).
    Replace('__VERIFIER_SHA__', $expectedVerifier).
    Replace('__ORIGINAL_CLASS_SHA__', $originalMember.sha256).
    Replace('__EMITTED_CLASS_SHA__', $emittedHash).
    Replace('__ORIGINAL_JAR_SHA__', $expectedOriginal)
WriteText "$candidate/RESULT.md" ($resultMarkdown + "`n")
WriteText $document ($resultMarkdown + "`n")

foreach ($p in $protected) {
    $current = if ([IO.Path]::IsPathRooted($p.path)) { HashAbsolute $p.path } else { Hash $p.path }
    Check "protected input unchanged: $($p.path)" ($current -ceq $p.sha256)
}
$validationChecks = @($checks.ToArray())
WriteJson "$candidate/evidence/validation.json" ([ordered]@{
    schema = 'render-resource-extensions-v11-retry-validation-v1'
    status = 'PASS'
    check_count = $validationChecks.Count
    checks = $validationChecks
    structural_acceptance = $true
    coordinator_admission = $false
    target_execution = $false
    background_writes_remaining = 0
    qualification = 'Saved-evidence integrity and completeness checks passed. Coordinator admission and behavioral/runtime claims are not implied.'
})

$allFiles = [Collections.Generic.List[object]]::new()
foreach ($item in (Files $candidate)) { $allFiles.Add($item) }
foreach ($item in (Files $scratch)) { $allFiles.Add($item) }
$allFiles.Add((Pin $document))
$inventory = [ordered]@{
    schema = 'render-resource-extensions-v11-retry-terminal-inventory-v1'
    scope = $scope
    terminal_write = $true
    sealed_utc = [DateTime]::UtcNow.ToString('o')
    owned_paths = @($candidate,$scratch,$document)
    excludes_only = @("$candidate/inventory.json")
    baseline = [ordered]@{ ordinary = 303; adapted = 319; union = 622 }
    new_ordinary = 1
    new_adapted = 0
    new_complete_source_units = 1
    emitted_classes = 1
    accepted_classes = 1
    artifact_count = $allFiles.Count
    background_writes_remaining = 0
    files = @($allFiles | Sort-Object path)
}
WriteJson "$candidate/inventory.json" $inventory
$inventoryHash = Hash "$candidate/inventory.json"
Write-Output (([ordered]@{ inventory = "$candidate/inventory.json"; sha256 = $inventoryHash; artifact_count = $allFiles.Count; new_ordinary = 1; new_adapted = 0; source_units = 1; validation_checks = $validationChecks.Count } | ConvertTo-Json -Compress))
