$ErrorActionPreference = 'Stop'
$root = (Resolve-Path (Join-Path $PSScriptRoot '../../..')).Path
$owned = $PSScriptRoot
$evidence = Join-Path $owned 'evidence'
$proof = Join-Path $root 'fabric-mod/build/deobfuscation/roundtrip-agent-apollo-public-v3'
$manifestPath = Join-Path $root 'fabric-mod/tools/deobfuscation/roundtrip-batches/apollo-public-v3.json'
$notePath = Join-Path $root 'fabric-mod/docs/deobfuscation/roundtrip/apollo-public-v3.md'
$java = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe'
$javac = 'C:/Program Files/Eclipse Adoptium/jdk-8.0.492.9-hotspot/bin/javac.exe'
$runner = Join-Path $root 'fabric-mod/tools/deobfuscation/OriginalRoundtrip.java'
$verifier = Join-Path $root 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'
function Hash([string]$path) { (Get-FileHash -Algorithm SHA256 $path).Hash.ToLowerInvariant() }
function Relative([string]$path) { $path.Substring($root.Length + 1).Replace('\', '/') }
function SaveJson($value, [string]$path) { ConvertTo-Json -InputObject $value -Depth 100 | Set-Content -Encoding utf8NoBOM $path }
if ((Test-Path $manifestPath) -or (Test-Path (Join-Path $proof 'registered'))) { throw 'Refusing to overwrite final registered measurement.' }
$prep = Get-Content (Join-Path $evidence 'preparation.json') -Raw | ConvertFrom-Json -Depth 100
$trials = @(Get-ChildItem (Join-Path $evidence 'trials') -Directory | Sort-Object Name | ForEach-Object {
    $trial = Get-Content (Join-Path $_.FullName 'trial.json') -Raw | ConvertFrom-Json -Depth 100
    $comparisonPath = Join-Path $_.FullName 'strict.compact.json'
    [pscustomobject]@{ trial = $trial; comparison = if (Test-Path $comparisonPath) { Get-Content $comparisonPath -Raw | ConvertFrom-Json -Depth 100 } else { $null }; path = $_.FullName }
})
if ($trials.Count -gt 7 -or $trials.Count -lt 1) { throw 'Total trial bound would be exceeded or no evidence.' }
$dispositions = @()
foreach ($source in $prep.sourceEvidence) {
    $currentPath = Join-Path $root $source.candidatePath
    $currentHash = Hash $currentPath
    $sourceTrials = @($trials | Where-Object { $source.source -in $_.trial.sourceStates.source })
    if (-not $sourceTrials.Count) { throw ('Untested selected source: ' + $source.source) }
    $acceptedProof = @($sourceTrials | Where-Object {
        $t = $_
        $state = @($t.trial.sourceStates | Where-Object { $_.source -eq $source.source })[0]
        $closure = @($t.trial.closures | Where-Object { $_.source -eq $source.source })[0]
        $classResults = @($t.comparison.results | Where-Object { $_.entry -in $source.originalClasses.entry })
        $state.sha256 -eq $currentHash -and $closure -and $closure.missingOriginalEntries.Count -eq 0 -and $closure.extraEmittedEntries.Count -eq 0 -and $classResults.Count -eq $source.originalClasses.Count -and @($classResults | Where-Object { $_.status -ne 'MATCH' }).Count -eq 0
    })
    $trialFacts = @($sourceTrials | ForEach-Object {
        $t = $_
        [ordered]@{ trial = $t.trial.name; runnerStatus = $t.trial.runnerResult.status; compileExit = $t.trial.runnerResult.compile_exit; sourceState = @($t.trial.sourceStates | Where-Object { $_.source -eq $source.source })[0]; closure = @($t.trial.closures | Where-Object { $_.source -eq $source.source })[0]; results = @($t.comparison.results | Where-Object { $_.entry -in $source.originalClasses.entry }); diagnostics = Relative (Join-Path $t.path 'compile.log') }
    })
    $dispositions += [ordered]@{ source = $source.source; rawPath = $source.rawPath; candidatePath = $source.candidatePath; rawSha256 = $source.rawSha256; candidateSha256 = $currentHash; byteIdenticalToRaw = $source.rawSha256 -eq $currentHash; originalClasses = $source.originalClasses; status = if ($acceptedProof.Count) { 'MATCH' } else { 'EXCLUDED' }; acceptedProofTrials = @($acceptedProof | ForEach-Object { $_.trial.name }); trials = $trialFacts }
}
$accepted = @($dispositions | Where-Object { $_.status -eq 'MATCH' })
if (-not $accepted.Count) { throw 'No passing source closures.' }
$manifest = [ordered]@{ schema = 'original-roundtrip-batch-v1'; id = 'apollo-public-v3'; release = 8; sourceRoot = 'decompiled/roundtrip-candidates/apollo-public-v3/sources'; sources = @($accepted.source); classpath = @('lunar-original.jar','decompiled/roundtrip-candidates/events/dependencies/lombok-1.18.30.jar') }
SaveJson $manifest $manifestPath
SaveJson $dispositions (Join-Path $evidence 'source-dispositions.json')
$output = Join-Path $proof 'registered'
$runnerArgs = @('-Xmx768m',$runner,'--workspace-root',$root,'--manifest',$manifestPath,'--output',$output,'--javac',$javac,'--timeout-seconds','120')
$runnerLog = @(& $java @runnerArgs 2>&1 | ForEach-Object { $_.ToString() }); $runnerExit = $LASTEXITCODE
$runnerLog | Set-Content -Encoding utf8NoBOM (Join-Path $evidence 'registered-runner.log')
foreach ($file in @('report.json','compiler.args','compile.log','javac-version.log','verifier-compile.log','class-equivalence.log')) { if (Test-Path (Join-Path $output $file)) { Copy-Item (Join-Path $output $file) (Join-Path $evidence ('registered-' + $file)) } }
$result = Get-Content (Join-Path $output 'report.json') -Raw | ConvertFrom-Json -Depth 100
$report = Get-Content (Join-Path $output 'class-equivalence.json') -Raw | ConvertFrom-Json -Depth 100
$report.PSObject.Properties.Remove('original_only')
SaveJson $report (Join-Path $evidence 'strict-registered.compact.json')
$expected = @($accepted | ForEach-Object { $_.originalClasses.entry } | Sort-Object)
$generated = @($result.generated_class_entries | Sort-Object)
$closureDifferences = @(Compare-Object $expected $generated)
$priorReports = @('decompiled/roundtrip-candidates/apollo-public/evidence/strict-accepted.compact.json','decompiled/roundtrip-candidates/apollo-public-v2/evidence/strict-registered.compact.json')
$priorAccepted = @($priorReports | ForEach-Object { (Get-Content (Join-Path $root $_) -Raw | ConvertFrom-Json -Depth 100).results } | Where-Object { $_.status -eq 'MATCH' } | ForEach-Object { $_.entry })
if ($priorAccepted.Count -ne 54) { throw 'Expected exact first13 plus second41 prior matches.' }
$overlap = @($generated | Where-Object { $_ -in $priorAccepted -or $_ -match '^com/lunarclient/apollo/mods/impl/' })
$emittedHashes = @(Get-ChildItem (Join-Path $output 'classes') -Recurse -Filter '*.class' | ForEach-Object { [ordered]@{ entry = $_.FullName.Substring((Join-Path $output 'classes').Length + 1).Replace('\','/'); sha256 = Hash $_.FullName } } | Sort-Object { $_.entry })
$checks = @($prep.tools | ForEach-Object { [ordered]@{ path = $_.path; sha256Before = $_.sha256; sha256After = Hash $_.path; unchanged = $_.sha256 -eq (Hash $_.path) } })
$finalEvidence = [ordered]@{ schema = 'apollo-public-v3-evidence-v1'; measuredAtUtc = [DateTime]::UtcNow.ToString('o'); selectedSourceCount = $prep.selectedSourceCount; trialCountIncludingRegistered = $trials.Count + 1; acceptedSourceCount = $accepted.Count; excludedSourceCount = $dispositions.Count - $accepted.Count; distinctNewMatchedClasses = @($generated | Sort-Object -Unique).Count; priorExactClassesExcluded = $priorAccepted; overlapWithPriorAcceptedOrOptionHolders = $overlap; manifest = Relative $manifestPath; manifestSha256 = Hash $manifestPath; executable = $java; arguments = $runnerArgs; runnerExit = $runnerExit; runnerResult = $result; strictReport = 'decompiled/roundtrip-candidates/apollo-public-v3/evidence/strict-registered.compact.json'; strictFullReport = Relative (Join-Path $output 'class-equivalence.json'); strictFullReportSha256 = Hash (Join-Path $output 'class-equivalence.json'); exactGeneratedClosureMatchesOriginals = $closureDifferences.Count -eq 0; closureDifferences = $closureDifferences; emittedClasses = $emittedHashes; inputChecks = $checks; sourceDispositions = 'decompiled/roundtrip-candidates/apollo-public-v3/evidence/source-dispositions.json'; limitations = @('Strict resolved-class-structure-v1 comparison only, with policy ignored debug attributes and constant-pool layout differences unchanged.', 'Every actual emitted class is compared; final source inclusion requires its complete original/emitted top-level/nested/synthetic entry closure to match.', 'No whole-client parity, source-identity proof, byte-identical classfile claim, runtime execution, JVM type-flow proof, or dependency linkage proof.', 'Untested original-only classes, referenced dependency originals, and prior54 exact Apollo classes plus92 metadata-restored option holders are excluded from the new count.', 'Configurator serializers were inspected but not tested because no local Configurate dependency exists; no network or stubs used.') }
SaveJson $finalEvidence (Join-Path $evidence 'evidence.json')
if ($runnerExit -ne 0 -or $result.status -ne 'STRUCTURAL_MATCH' -or $closureDifferences.Count -or $overlap.Count -or @($checks | Where-Object { -not $_.unchanged }).Count) { throw 'Registered verification or provenance checks failed; evidence preserved.' }
Write-Output ($runnerLog -join "`n")
Write-Output ('selected=' + $report.selected + ' matched=' + $report.matched + ' mismatched=' + $report.mismatched + ' unresolved=' + $report.unresolved + ' acceptedSources=' + $accepted.Count + ' excludedSources=' + ($dispositions.Count - $accepted.Count) + ' trials=' + ($trials.Count + 1))
