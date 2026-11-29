param()

# Read an already completed bounded attempt. This script never compiles.
$ErrorActionPreference = 'Stop'
$repo = [IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../..'))
$durable = Join-Path $PSScriptRoot 'evidence/lookup-filter-jdk17'
$utf8 = [Text.UTF8Encoding]::new($false)
function Save-Json($name, $value) {
    [IO.File]::WriteAllText((Join-Path $durable $name), (($value | ConvertTo-Json -Depth 25) + "`n"), $utf8)
}
function Hash($path) { (Get-FileHash -LiteralPath $path -Algorithm SHA256).Hash.ToLowerInvariant() }
function Relative($path) { [IO.Path]::GetRelativePath($repo, $path).Replace('\', '/') }

$preflight = Get-Content -LiteralPath (Join-Path $durable 'preflight.json') -Raw | ConvertFrom-Json
$invocation = Get-Content -LiteralPath (Join-Path $durable 'invocation.json') -Raw | ConvertFrom-Json
$history = Get-Content -LiteralPath (Join-Path $PSScriptRoot 'evidence/pre-lookup-filter/coordinates-evidence.json') -Raw | ConvertFrom-Json
$output = Join-Path $repo $preflight.output
$centralPath = Join-Path $output 'report.json'
$central = Get-Content -LiteralPath $centralPath -Raw | ConvertFrom-Json
if ($central.status -ne 'COMPILE_FAILED' -or $central.compile_exit -ne 1) {
    throw 'This collector describes only the recorded failed lookup-filter attempt.'
}
if (-not $invocation.inputs_unchanged) { throw 'Inputs changed during central attempt.' }
foreach ($inputHash in $invocation.inputs_after) {
    if ((Hash (Join-Path $repo $inputHash.path)) -cne $inputHash.sha256) {
        throw ('Input changed after central attempt: ' + $inputHash.path)
    }
}
foreach ($snapshot in $preflight.previous_attempts_preserved) {
    if ((Hash (Join-Path $repo $snapshot.snapshot)) -cne $snapshot.sha256) {
        throw ('Historical snapshot changed: ' + $snapshot.snapshot)
    }
}

$logPath = Join-Path $output 'compile.log'
$lines = @(Get-Content -LiteralPath $logPath)
$diagnostics = @(
    for ($i = 0; $i -lt $lines.Count; $i++) {
        if ($lines[$i] -notmatch '^(?<file>.*\.java):(?<line>\d+): error: (?<message>.*)$') { continue }
        $sourceFile = $Matches.file
        $sourceLine = [int]$Matches.line
        $message = $Matches.message
        $details = @()
        for ($j = $i + 1; $j -lt $lines.Count; $j++) {
            if ($lines[$j] -match '^.*\.java:\d+: error: |^\d+ errors$|^hidden_classpath_classes_') { break }
            if ($lines[$j] -match '^\s*(symbol:|location:|required:|found:|reason:|return type |first method:|second method:)') {
                $details += $lines[$j].Trim()
            }
        }
        [ordered]@{ file = (Relative $sourceFile); line = $sourceLine; message = $message; details = $details; full_log_line = $i + 1 }
    }
)
$summary = @($lines | Where-Object { $_ -match '^\d+ errors$' })
if ($summary.Count -ne 1 -or [int]($summary[0].Split(' ')[0]) -ne $diagnostics.Count) {
    throw 'Diagnostic extraction does not match the real javac error summary.'
}
$observedLine = @($lines | Where-Object { $_.StartsWith('hidden_classpath_classes_observed=[') })
if ($observedLine.Count -ne 1) { throw 'Missing worker exclusion observations.' }
$observed = @($observedLine[0].Substring('hidden_classpath_classes_observed=['.Length).TrimEnd(']').Split(', ') | Where-Object { $_ })
$requested = @($preflight.hidden_classpath_classes.binary_name)
if ((($observed | Sort-Object) -join "`n") -cne (($requested | Sort-Object) -join "`n")) {
    throw 'Worker exclusion observations do not match the exact requested set.'
}
$classesRoot = Join-Path $output 'classes'
$emitted = @(Get-ChildItem -LiteralPath $classesRoot -Filter '*.class' -Recurse -File)
if ($emitted.Count -ne 0 -or @($central.generated_class_entries).Count -ne 0) {
    throw 'This failed attempt unexpectedly emitted target classes; inspect before assigning strict statuses.'
}
if (Test-Path -LiteralPath (Join-Path $output 'class-equivalence.json')) {
    throw 'Unexpected strict report in the compile-failed attempt.'
}

$originalPath = Join-Path $repo 'lunar-original.jar'
if ((Hash $originalPath) -cne $history.original_jar_sha256) { throw 'Original JAR hash drifted.' }
$jar = [IO.Compression.ZipFile]::OpenRead($originalPath)
try {
    $originalCount = @($jar.Entries | Where-Object { $_.FullName.EndsWith('.class', [StringComparison]::Ordinal) }).Count
    $selected = @(
        foreach ($entry in $history.intended_selected_entries) {
            $originalEntry = $jar.GetEntry($entry.entry)
            if ($null -eq $originalEntry) { throw ('Missing selected original: ' + $entry.entry) }
            $stream = $originalEntry.Open()
            try { $hash = [Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($stream)).ToLowerInvariant() }
            finally { $stream.Dispose() }
            if ($hash -cne $entry.original_sha256) { throw ('Selected original hash drifted: ' + $entry.entry) }
            [ordered]@{
                entry = $entry.entry
                original_sha256 = $hash
                original_major = $entry.major
                status = 'NOT_EMITTED_COMPILE_FAILED'
                emitted = $false
                recompiled_sha256 = $null
                strict_comparison_run = $false
                strict_status = 'NOT_RUN_COMPILE_FAILED'
                differences = @()
                differences_assessed = $false
            }
        }
    )
    foreach ($exclusion in $preflight.hidden_classpath_classes) {
        $entry = $jar.GetEntry($exclusion.jar_entry)
        $stream = $entry.Open()
        try { $hash = [Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($stream)).ToLowerInvariant() }
        finally { $stream.Dispose() }
        if ($hash -cne $exclusion.jar_entry_sha256) { throw 'Exclusion JAR-entry hash drifted.' }
    }
}
finally { $jar.Dispose() }
if ($originalCount -ne $history.original_archive_class_count -or $selected.Count -ne 12) {
    throw 'Original class inventory changed.'
}
$historicalHashChecks = @(
    foreach ($item in $history.hashes) {
        if ($item.path -notlike 'decompiled/render-complete/*' -and $item.path -notlike 'decompiled/roundtrip-candidates/coordinates/sources/*') { continue }
        $unchanged = (Hash (Join-Path $repo $item.path)) -ceq $item.sha256
        if (-not $unchanged) { throw ('Historical source drifted: ' + $item.path) }
        [ordered]@{ path = $item.path; sha256 = $item.sha256; unchanged_from_previous_attempt = $unchanged }
    }
)
$artifacts = @(
    Get-ChildItem -LiteralPath $output -Recurse -File | Sort-Object FullName | ForEach-Object {
        [ordered]@{ path = (Relative $_.FullName); size = $_.Length; sha256 = (Hash $_.FullName) }
    }
)
$infrastructure = @(
    Get-ChildItem -LiteralPath (Join-Path $output 'compiler-worker-classes') -Recurse -File -Filter '*.class' | ForEach-Object {
        [ordered]@{ path = (Relative $_.FullName); sha256 = (Hash $_.FullName); status = 'COMPILER_INFRASTRUCTURE_NOT_A_RECOVERED_TARGET'; strict_comparison_run = $false }
    }
)
$counts = @($diagnostics | Group-Object message | Sort-Object Count -Descending | ForEach-Object {
    [ordered]@{ message = $_.Name; count = $_.Count }
})
$argsText = [IO.File]::ReadAllText((Join-Path $output 'compiler-worker.args'))
$options = @($argsText.Split([char]0))
$newManifestHash = (@($central.inputs | Where-Object path -eq 'fabric-mod/tools/deobfuscation/roundtrip-batches/coordinates.json'))[0].sha256
$result = [ordered]@{
    schema = 'coordinates-lookup-filter-result-v1'
    batch = 'coordinates'
    status = $central.status
    compile_exit = $central.compile_exit
    javac_errors = $diagnostics.Count
    source_count = 4
    emitted_target_class_count = 0
    emitted_target_classes = @()
    selected_original_classes = $selected
    original_archive_class_count = $originalCount
    original_jar_sha256 = $history.original_jar_sha256
    compiler_version = $central.compiler_version
    launcher_java_version = 'Temurin OpenJDK 21.0.11+10-LTS'
    max_heap_mb = 768
    release = 17
    compiler_arguments = $options
    empty_sourcepath_verified = (@(Get-ChildItem -LiteralPath (Join-Path $output 'empty-sourcepath') -Force).Count -eq 0)
    annotation_processing = 'none'
    implicit_compilation = 'none'
    debug_info = 'none'
    timeout_seconds_per_process = 180
    exact_requested_exclusions = $requested
    observed_exclusions = $observed
    exclusion_derivation = 'preflight.json'
    lombok = $preflight.lombok
    previous_manifest_sha256 = $preflight.previous_attempts_preserved[0].sha256
    current_manifest_sha256 = $newManifestHash
    source_changes_this_attempt = @()
    source_hash_checks = $historicalHashChecks
    input_hashes = $invocation.inputs_after
    inputs_unchanged_during_attempt = $invocation.inputs_unchanged
    historical_snapshots = $preflight.previous_attempts_preserved
    diagnostic_counts = $counts
    diagnostics = 'diagnostics.json'
    previous_package_clash_diagnostic_present = [bool]($diagnostics.message -match 'clashes with class of same name')
    missing_lombok_diagnostic_present = [bool](($diagnostics | ConvertTo-Json -Depth 6) -match '(package lombok does not exist|class Generated)')
    same_enclosing_name_diagnostic_present = [bool]($diagnostics.message -match '^class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC is already defined')
    remaining_blockers = @(
        [ordered]@{
            kind = 'ORIGINAL_NESTED_SAME_ENCLOSING_NAME'
            source = 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java:50'
            original_nested_simple_name = 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
            original_enclosing_simple_name = 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
            evidence = 'Existing original nested-class javap: NestHost line 146 and InnerClasses line 148 name the identical enclosing/member simple names. Current compile.log line 11 rejects that source declaration.'
            attempted_renaming = $false
        },
        [ordered]@{
            kind = 'RETAINED_SYNTHETIC_ADAPTER_AND_UNRESOLVED_INHERITANCE'
            source = 'OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.java:189-192'
            method = 'RHOIROOICIIRHHIHICCHOCCHIOHROO(Z)Ljava/lang/Object;'
            original_flags = '0x1001 ACC_PUBLIC, ACC_SYNTHETIC; not ACC_BRIDGE'
            original_body = 'aload_0; iload_1; invokevirtual ORHCIRRHIIIOHOCOOIOIRORIOCCICR:(Z)Ljava/lang/String;; areturn'
            evidence = 'Existing original generic-renderer javap lines 727-735; current compile.log line 194 rejects the retained source @Override at line 189. Its renderer superclass also remains unresolved at source line 116.'
            limitation = 'Synthetic adapter and shared inherited contracts remain dependencies of a faithful recovery. No synthetic flag/bridge parity is proven, and the override error is not isolated from the unresolved superclass.'
        },
        [ordered]@{
            kind = 'LOOKUP_EXCLUSION_ALSO_NEEDED_AS_FIELD_TYPE'
            source = 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java:17'
            evidence = 'Current compile.log lines 1-5: the hidden IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO prefix is also the original presetBiomeColor field type.'
        },
        [ordered]@{
            kind = 'OTHER_RETAINED_ATTRIBUTION_FAILURES'
            evidence = 'All 79 diagnostics retained in diagnostics.json, including unresolved mode/GENERAL/COLOR names, inherited RRHOIIORCCIIIOHRICCCOIRCCORIII(), erasure/return-type clashes, enclosing-instance and constructor errors.'
            limitation = 'No claim that the nested-name failure is the only blocker or that these diagnostics are independent semantic defects.'
        }
    )
    exclusion_also_hides_a_required_type = 'com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'
    limitation = 'Lookup-only filtering removes initial class/package lookup conflicts, but the hidden settings prefix is also a required biome-field type; same-enclosing-name nested class and other source attribution/override/constructor errors remain. No source renaming or byte patching attempted.'
    verifier_run = $false
    strict_status = 'NOT_RUN_COMPILE_FAILED'
    strict_match_claims = 0
    runtime_tested = $false
    target_classes_loaded_or_executed = $false
    classfile_rewriting = $false
    dependency_byte_patching = $false
    compiler_infrastructure_classes = $infrastructure
    output = $preflight.output
    full_artifact_hashes = $artifacts
}
Save-Json 'diagnostics.json' $diagnostics
Save-Json 'result.json' $result
Copy-Item -LiteralPath $centralPath -Destination (Join-Path $durable 'central-report.json') -Force
[ordered]@{
    status = $result.status
    errors = $diagnostics.Count
    target_classes = $emitted.Count
    selected_original_hashes_verified = $selected.Count
    original_class_count = $originalCount
    requested_and_observed_exclusions = $observed.Count
    historical_source_hashes_verified = $historicalHashChecks.Count
    infrastructure_classes = $infrastructure.Count
    strict_status = $result.strict_status
    durable = (Relative $durable)
} | ConvertTo-Json
