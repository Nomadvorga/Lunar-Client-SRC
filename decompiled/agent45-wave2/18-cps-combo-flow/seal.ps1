$ErrorActionPreference = 'Stop'
$repo = [IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../..'))
$utf8 = [Text.UTF8Encoding]::new($false)
$out = Join-Path $PSScriptRoot 'evidence'
$moduleGuide = 'fabric-mod/docs/MODULE-DEOBFUSCATION.md'
$modulePath = Join-Path $repo $moduleGuide
$lines = [IO.File]::ReadAllLines($modulePath)
$excerpt = @("SOURCE: $moduleGuide") + @(for ($i=113; $i -le 136; $i++) { '{0}: {1}' -f $i,$lines[$i-1] })
[IO.File]::WriteAllLines((Join-Path $out 'guides/module-integration-status.txt'), [string[]]$excerpt, $utf8)
$inputManifestPath = Join-Path $out 'input-manifest.json'
$inputManifest = @(Get-Content -Raw $inputManifestPath | ConvertFrom-Json)
if (-not @($inputManifest | Where-Object { $_.path -eq $moduleGuide }).Count) {
    $inputManifest += [ordered]@{ path=$moduleGuide; bytes=(Get-Item $modulePath).Length; sha256=(Get-FileHash -Algorithm SHA256 $modulePath).Hash.ToLowerInvariant() }
    [IO.File]::WriteAllText($inputManifestPath, ($inputManifest | ConvertTo-Json -Depth 8), $utf8)
}
$verifiedInputs=0
foreach ($inputRecord in $inputManifest) {
    $actual=(Get-FileHash -Algorithm SHA256 (Join-Path $repo $inputRecord.path)).Hash.ToLowerInvariant()
    if ($actual -ne $inputRecord.sha256) { throw "Input changed: $($inputRecord.path)" }
    $verifiedInputs++
}
$capture=Get-Content -Raw (Join-Path $out 'capture-manifest.json') | ConvertFrom-Json
$jarHash=(Get-FileHash -Algorithm SHA256 (Join-Path $repo $capture.originalJar)).Hash.ToLowerInvariant()
if ($jarHash -ne $capture.originalJarSha256) { throw 'Original JAR changed' }
$verification=Get-Content -Raw (Join-Path $out 'verification.json') | ConvertFrom-Json
if ($verification.status -ne 'PASS') { throw 'Local verification did not pass' }
$relativeRoot='decompiled/agent45-wave2/18-cps-combo-flow/'
$existing = @(Get-ChildItem -File -Recurse $PSScriptRoot | ForEach-Object { [IO.Path]::GetRelativePath($PSScriptRoot,$_.FullName).Replace('\','/') })
$relativeFiles = @(@($existing + @('result.json','changed-files.txt','SHA256SUMS')) | Sort-Object -Unique)
$changedFiles=@($relativeFiles | ForEach-Object { $relativeRoot + $_ })
[IO.File]::WriteAllLines((Join-Path $PSScriptRoot 'changed-files.txt'), [string[]]$changedFiles, $utf8)
$result=[ordered]@{
    schemaVersion=1
    task=18
    topic='cps-combo-flow'
    ownedDirectory=$relativeRoot.TrimEnd('/')
    status='PROVEN_STATIC_BOUNDED'
    newProofObtained=$true
    boundedResultCount=1
    result=[ordered]@{
        module='CPS'
        claim='ignoreCancelledClicks selects an item-use-filtered left-history list; a separately delivered cleanup callback removes timestamps strictly older than per-predicate currentTimeMillis()-1000; HUD reads are size-only and do not enforce expiry.'
        confidence='HIGH_STATIC_LOCAL_BYTECODE'
        upstreamInputDeliveryProven=$false
        cleanupCadenceProven=$false
        activationProven=$false
        finalHudValueParityProven=$false
        behavioralReviewCompleted=$false
        proofLedger='evidence/verified-sites.json'
        report='REPORT.md'
    }
    originalJarSha256=$jarHash
    measurements=[ordered]@{
        originalClassesCaptured=$capture.classes.Count
        originalClassMethodsChecked=$verification.indexedMethodDeclarations
        supportingEvidenceGroups=$verification.evidenceGroups
        existingRegistrationJoins=$verification.registrationJoins
        dynamicSitesChecked=$verification.indexedDynamicSites
        staticAssertions=$verification.assertionCount
        interpretedPredicateCases=$verification.boundaryCases
        indexedReferenceRowsScanned=1139661
        selectedReferenceRows=392
        inputHashesRechecked=$verifiedInputs
        targetClassesExecuted=0
        newRecoveredOrAdmittedIdentities=0
    }
    commands=@(
        'python --version [unavailable]',
        "& 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/javap.exe' -version",
        "& './decompiled/agent45-wave2/18-cps-combo-flow/capture.ps1'",
        "& './decompiled/agent45-wave2/18-cps-combo-flow/capture.ps1' -Only handler_record,event_bus",
        "& './decompiled/agent45-wave2/18-cps-combo-flow/collect-index.ps1'",
        "& './decompiled/agent45-wave2/18-cps-combo-flow/verify.ps1'",
        "& './decompiled/agent45-wave2/18-cps-combo-flow/seal.ps1'"
    )
    compiler=[ordered]@{ run=$false; reason='Static flow task; original javap and input/index checks only'; javapVersion=$capture.javapVersion; javapOptions=@('-p','-c','-s','-v','-classpath','lunar-original.jar','<exact original binary name>') }
    limits=@(
        'No direct new/constructor operands for input or cleanup event in supplied main-JAR index; injected, reflective, external, native or generated producers are not ruled out.',
        'The generic bus supplier overload was inspected as available delivery code, not established as the actual input/cleanup producer route.',
        'Missing explicit registration priority resolves locally to 100, not to a runtime ordering or time duration.',
        'The input callback does not read isCancelled; global cancellation/dispatch behavior is not proven.',
        'The player provider is read twice in the filtered-left branch; transient provider/exception behavior was not executed.',
        'Wall-clock predicate runs per element and strict age equality survives; no cleanup cadence or frame-bound expiry guarantee.',
        'HUD raw counts pass through inherited override/default machinery; complete final display equivalence is unproven.',
        'Setting Consumer linkage/body is proven; invocation, resource retention, disable/re-enable history and full lifecycle remain unproven.',
        'No COMBO or COOLDOWNS result, source recovery, admission change, runtime port, native/client execution or whole-client readiness claim.'
    )
    nextAction='Find repository-supplied I/T hook or injection producers, prove constructor/button/state arguments, applicable bus overload, active resource lifecycle and cleanup cadence. Preserve the missing-artifact boundary if absent.'
    safety=[ordered]@{ sharedEdits=$false; networkUsed=$false; nestedAgents=$false; clientExecuted=$false; privateInputsRead=$false; dependenciesInstalled=$false }
    changedFiles=$changedFiles
    artifactHashManifest='SHA256SUMS'
}
[IO.File]::WriteAllText((Join-Path $PSScriptRoot 'result.json'), ($result | ConvertTo-Json -Depth 12), $utf8)
$sums = foreach ($relative in $relativeFiles) {
    if ($relative -eq 'SHA256SUMS') { continue }
    $path=Join-Path $PSScriptRoot $relative
    '{0}  {1}' -f (Get-FileHash -Algorithm SHA256 $path).Hash.ToLowerInvariant(),$relative
}
[IO.File]::WriteAllLines((Join-Path $PSScriptRoot 'SHA256SUMS'), [string[]]$sums, $utf8)
foreach ($entry in $sums) {
    $parts=$entry.Split('  ',2,[StringSplitOptions]::None)
    if ((Get-FileHash -Algorithm SHA256 (Join-Path $PSScriptRoot $parts[1])).Hash.ToLowerInvariant() -ne $parts[0]) { throw "Output seal mismatch: $($parts[1])" }
}
$readBack=Get-Content -Raw (Join-Path $PSScriptRoot 'result.json') | ConvertFrom-Json
if ($readBack.status -ne 'PROVEN_STATIC_BOUNDED' -or $readBack.boundedResultCount -ne 1 -or $readBack.changedFiles.Count -ne $changedFiles.Count) { throw 'Final result read-back mismatch' }
[ordered]@{ status=$readBack.status; boundedResults=$readBack.boundedResultCount; files=$changedFiles.Count; hashesVerified=$sums.Count; inputsVerified=$verifiedInputs; staticAssertions=$verification.assertionCount; originalJarSha256=$jarHash } | ConvertTo-Json
