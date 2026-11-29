$ErrorActionPreference = 'Stop'
$workspace = [IO.Path]::GetFullPath((Join-Path $PSScriptRoot '..\..\..'))
Set-Location -LiteralPath $workspace
$output = 'fabric-mod/build/deobfuscation/roundtrip-agent-lifecycle'
$probes = Get-Content -LiteralPath ($output + '/compile-probes.json') -Raw | ConvertFrom-Json
$inventory = Get-Content -LiteralPath ($output + '/original-inventory.json') -Raw | ConvertFrom-Json
$commands = Get-Content -LiteralPath ($output + '/selected-commands.json') -Raw | ConvertFrom-Json
$comparison = Get-Content -LiteralPath ($output + '/selected-equivalence.json') -Raw | ConvertFrom-Json
$scopeResult = Get-Content -LiteralPath ($output + '/repaired-scope-result.json') -Raw | ConvertFrom-Json
$evidenceDirectory = Join-Path $PSScriptRoot 'evidence'
New-Item -ItemType Directory -Path $evidenceDirectory -Force | Out-Null
$files = foreach ($probe in $probes.results) {
    $selected = $probe.alias -eq 'ModuleLifecycleStage'
    $scope = $probe.alias -eq 'ModuleSubscriptionScope'
    $relativeClass = $probe.originalSource.Substring('decompiled/render-complete/raw/'.Length) -replace '\.java$', '.class'
    $originalClass = @($inventory.classes | Where-Object entry -EQ $relativeClass)[0]
    [ordered]@{
        alias = $probe.alias
        selectedInSuccessfulBatch = $selected
        originalSource = $probe.originalSource
        originalSourceSha256 = (Get-FileHash -LiteralPath $probe.originalSource -Algorithm SHA256).Hash.ToLowerInvariant()
        candidateSource = $probe.candidateSource
        candidateSourceSha256 = (Get-FileHash -LiteralPath $probe.candidateSource -Algorithm SHA256).Hash.ToLowerInvariant()
        originalClassEntry = $originalClass.entry
        originalClassSha256 = $originalClass.sha256
        originalClassMajorVersion = $originalClass.majorVersion
        initialCompilation = $probe
        currentCompilation = $(if ($scope) { $scopeResult } elseif ($selected) { $commands } else { $probe })
        status = $(if ($selected) { 'COMPILED_STRUCTURAL_MATCH' } elseif ($scope) { 'REPAIRED_BUT_COMPILATION_BLOCKED' } else { 'UNMODIFIED_COMPILATION_BLOCKED' })
        repairs = @(& { if ($scope) {
            [ordered]@{
                description = 'Split the decompiler-merged Object local into block-scoped String object and RRHICHRIRRRCORIIIOICHIOIROCCRO object, retaining local and original member names and all control flow.'
                evidence = @(
                    'Original CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(NativeModuleContract, boolean, boolean), descriptor (Lcom/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC;ZZ)V.',
                    'Offsets 16/21 load enabled/disabled string, 23 stores slot 4; offset 36 string concat consumes (String,String).',
                    'Offset 58 checkcast RRHICHRIRRRCORIIIOICHIOIROCCRO, offset 61 stores slot 4, offset 71 invokes its CROHIIIHCIROOIIIRHORHOIIHOICHO(boolean) method.',
                    'Initial javac emitted 16 errors including Object.CROHIIIHCIROOIIIRHORHOIIHOICHO; after this repair javac emitted 15 errors, with that diagnostic absent.'
                )
                limitations = @('Whole-class compilation is still blocked; this repair has no compiled-class equivalence certificate.')
            }
        } })
        limitations = @($(if ($selected) {
            'Strict existing verifier structural match only; raw class bytes may differ in ignored debug/constant-pool metadata.'
        } elseif ($scope) {
            'Package CRRRHIIOROHIIOHRHHHRHOHIHCROHC clashes with the original class of the same name.'
            'Original-JAR-only probes also diagnose missing lombok.Generated and fastutil.Pair; the final dependency-backed batch resolves those types but retains unresolved event-class imports, invariant map generic put errors and decompiler lambda local-name collisions.'
        } elseif ($probe.alias -eq 'NativeModuleContract') {
            'Original parameter class is below a package prefix that also names a top-level class; javac resolves the prefix as a class and rejects the unchanged original-name import.'
        } else {
            'Original-JAR-only probes diagnose missing Guava and lombok classes; the final dependency-backed batch resolves those types but retains numerous original package/class collisions, unresolved generic T lambda annotations, lambda local-name collisions and Object-typed calls.'
        }))
    }
}
$evidence = [ordered]@{
    schema = 'lifecycle-roundtrip-evidence-v1'
    batchManifest = 'fabric-mod/tools/deobfuscation/roundtrip-batches/lifecycle.json'
    manifestSha256 = (Get-FileHash -LiteralPath 'fabric-mod/tools/deobfuscation/roundtrip-batches/lifecycle.json' -Algorithm SHA256).Hash.ToLowerInvariant()
    symbolMap = 'fabric-mod/docs/deobfuscation/core-system-symbols.csv'
    symbolMapSha256 = (Get-FileHash -LiteralPath 'fabric-mod/docs/deobfuscation/core-system-symbols.csv' -Algorithm SHA256).Hash.ToLowerInvariant()
    originalJar = 'lunar-original.jar'
    originalJarSha256 = $comparison.original_jar_sha256
    release = 17
    commands = $commands
    verifierTool = 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'
    verifierToolSha256 = (Get-FileHash -LiteralPath 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java' -Algorithm SHA256).Hash.ToLowerInvariant()
    verifierPolicy = $comparison.policy
    verification = [ordered]@{
        selected = $comparison.selected
        matched = $comparison.matched
        mismatched = $comparison.mismatched
        unresolved = $comparison.unresolved
        originalOnly = $comparison.original_only_count
        originalClassEntries = $comparison.original_class_entries
        targetClassesLoadedOrExecuted = $comparison.target_classes_loaded_or_executed
        wholeOriginalJarProven = $comparison.whole_original_jar_proven
        results = $comparison.results
        ignored = $comparison.ignored
        limits = $comparison.limits
        fullReport = $output + '/selected-equivalence.json'
    }
    files = @($files)
    dependencyJarScan = 'decompiled/roundtrip-candidates/lifecycle/evidence/dependency-jar-scan.json'
    dependencyBackedBlockedBatchResult = 'decompiled/roundtrip-candidates/lifecycle/evidence/blocked-batch-result.json'
    originalDependencyClasses = $inventory.dependencyClasses
    originalNamespaceCollisions = $inventory.namespaceCollisions
    limitations = @(
        'Only the lifecycle-stage enum is selected by lifecycle.json; the three larger candidates are explicitly excluded and retained as failing probes.',
        'Original JAR and decompiler raw/readable trees were not modified; no source-name remapping, dependency stubs, verifier relaxation or runtime changes were applied.',
        'No claim of whole-client parity, Java source identity or JVM execution equivalence.'
    )
}
$evidence | ConvertTo-Json -Depth 18 | Set-Content -LiteralPath (Join-Path $evidenceDirectory 'evidence.json') -Encoding utf8
$compactBlockers = foreach ($probe in $probes.results | Where-Object alias -NE 'ModuleLifecycleStage') {
    $log = $(if ($probe.alias -eq 'ModuleSubscriptionScope') { $scopeResult.diagnostics } else { $probe.diagnostics })
    $errors = @(Get-Content -LiteralPath $log | Where-Object { $_ -match ': error:|^error:|^\s+(symbol|location):|^\d+ errors?$|^only showing the first' })
    [ordered]@{
        alias = $probe.alias
        classpath = @('lunar-original.jar')
        diagnosticLog = $log
        exitCode = 1
        errors = $errors
        generatedClassEntries = @()
    }
}
$compactBlockers | ConvertTo-Json -Depth 8 | Set-Content -LiteralPath (Join-Path $evidenceDirectory 'blockers.json') -Encoding utf8
if (Test-Path -LiteralPath ($output + '/dependency-jar-scan.json')) {
    $dependencyScan = Get-Content -LiteralPath ($output + '/dependency-jar-scan.json') -Raw | ConvertFrom-Json
    [ordered]@{
        recordedJarCount = @($dependencyScan).Count
        matchingJars = @($dependencyScan | Where-Object { @($_.matchingClasses).Count -gt 0 })
        limitations = @('Class presence lookup only; generated fixtures and malformed test JARs are not dependency candidates. No JAR was loaded or executed.')
    } | ConvertTo-Json -Depth 8 | Set-Content -LiteralPath (Join-Path $evidenceDirectory 'dependency-jar-scan.json') -Encoding utf8
}
$blockedManifest = Get-Content -LiteralPath (Join-Path $PSScriptRoot 'blocked-batch.json') -Raw | ConvertFrom-Json
$dependencyHashes = @($blockedManifest.classpath | ForEach-Object {
    [ordered]@{
        path = $_
        sha256 = $(if ($_ -eq 'lunar-original.jar') { $comparison.original_jar_sha256 } else { (Get-FileHash -LiteralPath $_ -Algorithm SHA256).Hash.ToLowerInvariant() })
    }
})
$dependencyHashes | ConvertTo-Json -Depth 5 | Set-Content -LiteralPath (Join-Path $evidenceDirectory 'dependency-hashes.json') -Encoding utf8
$compactStrict = [ordered]@{
    schema = 'lifecycle-strict-result-v1'
    original_jar_sha256 = $comparison.original_jar_sha256
    original_count = $comparison.original_class_entries
    selected = $comparison.selected
    matched = $comparison.matched
    mismatched = $comparison.mismatched
    unresolved = $comparison.unresolved
    original_missing = $comparison.original_missing
    original_only_count = $comparison.original_only_count
    selected_scope_matches = $comparison.selected_scope_matches
    whole_original_jar_proven = $comparison.whole_original_jar_proven
    errors = $comparison.errors
    results = $comparison.results
    policy = $comparison.policy
    commands = $commands
    ignored = $comparison.ignored
    limitations = $comparison.limits
}
$compactStrict | ConvertTo-Json -Depth 10 | Set-Content -LiteralPath (Join-Path $evidenceDirectory 'strict-result.json') -Encoding utf8
$scopeDisassembly = Get-Content -LiteralPath ($output + '/original-ModuleSubscriptionScope.javap.txt')
$scopeDisassembly[82..128] | Set-Content -LiteralPath (Join-Path $evidenceDirectory 'subscription-local-type-bytecode.txt') -Encoding utf8
$beforeErrors = @(Get-Content -LiteralPath ($output + '/compile-ModuleSubscriptionScope.log') | Where-Object { $_ -match ': error:|^error:|^\s+(symbol|location):|^\d+ errors?$|^only showing the first' })
$beforeErrors | ConvertTo-Json -Depth 4 | Set-Content -LiteralPath (Join-Path $evidenceDirectory 'subscription-before-errors.json') -Encoding utf8
Write-Output ('Wrote lifecycle evidence for ' + $files.Count + ' original-name candidates.')
