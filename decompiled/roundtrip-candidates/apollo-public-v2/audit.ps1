$ErrorActionPreference = 'Stop'
$root = (Resolve-Path (Join-Path $PSScriptRoot '../../..')).Path
Set-Location $root
$owned = Join-Path $root 'decompiled/roundtrip-candidates/apollo-public-v2'
$evidenceRoot = Join-Path $owned 'evidence'
$proof = Join-Path $root 'fabric-mod/build/deobfuscation/roundtrip-agent-apollo-public-v2'
function Hash([string]$path) { (Get-FileHash -Algorithm SHA256 $path).Hash.ToLowerInvariant() }
function Relative([string]$path) { $path.Substring($root.Length + 1).Replace('\', '/') }
function SaveJson($value, [string]$path) { $value | ConvertTo-Json -Depth 90 | Set-Content -Encoding utf8NoBOM $path }
function Require([bool]$condition, [string]$message) { if (-not $condition) { throw $message } }
$e = Get-Content (Join-Path $evidenceRoot 'evidence.json') -Raw | ConvertFrom-Json -Depth 100
$manifest = Get-Content (Join-Path $root $e.manifest) -Raw | ConvertFrom-Json -Depth 100
$strict = Get-Content (Join-Path $evidenceRoot 'strict-registered.compact.json') -Raw | ConvertFrom-Json -Depth 100
$trial = Get-Content (Join-Path $evidenceRoot 'trial-evidence.json') -Raw | ConvertFrom-Json -Depth 100
Require ($e.manifestStatus -eq 'STRUCTURAL_MATCH' -and $e.registeredResult.status -eq 'STRUCTURAL_MATCH') 'Registered status drifted.'
Require ($e.selectedSourceCount -eq 40 -and $manifest.sources.Count -eq 35 -and $strict.selected -eq 41 -and $strict.matched -eq 41 -and $e.trulyNewDistinctClassCount -eq 41) 'Measured counts drifted.'
Require ($strict.mismatched -eq 0 -and $strict.unresolved -eq 0 -and $strict.original_missing -eq 0 -and $strict.errors.Count -eq 0 -and $strict.selected_scope_matches) 'Final strict report is not entirely MATCH.'
Require ((Hash (Join-Path $root $e.manifest)) -eq $e.manifestSha256) 'Manifest hash drifted.'
Require ((Hash (Join-Path $root $e.originalJar)) -eq $e.originalJarSha256) 'Original JAR hash drifted.'
Require ($e.sourceEvidence.Count -eq 40 -and $e.selectedSourceStatuses.Count -eq 40 -and $trial.compileResults.Count -eq 40) 'Selected evidence is incomplete.'
Require (@($trial.compileResults | Where-Object { $_.exitCode -ne 0 }).Count -eq 0) 'A selected raw source failed compilation.'
$unchanged = 0
foreach ($source in $e.sourceEvidence) {
    Require ((Hash (Join-Path $root $source.rawSource)) -eq $source.rawSha256) ('Raw source changed: ' + $source.source)
    Require ((Hash (Join-Path $root $source.candidateSource)) -eq $source.candidateSha256) ('Candidate source changed: ' + $source.source)
    if ($source.byteIdenticalToRaw) { Require ($source.rawSha256 -eq $source.candidateSha256) 'False raw-identity claim.'; $unchanged++ }
}
Require ($unchanged -eq 39) 'Expected exactly 39 unchanged raw candidates and one repair.'
$acceptedStatuses = @($e.selectedSourceStatuses | Where-Object { $_.includedInManifest })
$excludedStatuses = @($e.selectedSourceStatuses | Where-Object { -not $_.includedInManifest })
Require ($acceptedStatuses.Count -eq 35 -and $excludedStatuses.Count -eq 5) 'Selected dispositions incomplete.'
Require (@(Compare-Object @($acceptedStatuses.source | Sort-Object) @($manifest.sources | Sort-Object)).Count -eq 0) 'Manifest differs from the explicit verified source subset.'
foreach ($status in $acceptedStatuses) {
    Require ($status.status -eq 'MATCH' -and $status.originalNotEmitted.Count -eq 0 -and $status.unexpectedEmitted.Count -eq 0) ('Class closure is not verified: ' + $status.source)
}
$prior = Get-Content 'fabric-mod/tools/deobfuscation/roundtrip-batches/apollo-public.json' -Raw | ConvertFrom-Json
Require (@($manifest.sources | Where-Object { $_ -in $prior.sources -or $_ -match '/mods/impl/' }).Count -eq 0) 'Prior classes were recounted.'
$registeredClasses = Join-Path $proof 'registered/classes'
$actual = @(Get-ChildItem $registeredClasses -Recurse -Filter '*.class' | ForEach-Object { $_.FullName.Substring($registeredClasses.Length + 1).Replace('\', '/') } | Sort-Object)
Require ($actual.Count -eq 41 -and @(Compare-Object $actual @($strict.results.entry | Sort-Object)).Count -eq 0) 'Any final emitted class escaped strict comparison.'
foreach ($item in $strict.results) { Require ((Hash (Join-Path $registeredClasses $item.entry)) -eq $item.recompiled_sha256) ('Emitted bytes drifted: ' + $item.entry) }
$reportPairs = @(
    @((Join-Path $proof 'strict-trial.json'), (Join-Path $evidenceRoot 'strict-trial.compact.json')),
    @((Join-Path $proof 'repair-platform-2/strict-repair.json'), (Join-Path $evidenceRoot 'strict-repair.compact.json')),
    @((Join-Path $proof 'registered/class-equivalence.json'), (Join-Path $evidenceRoot 'strict-registered.compact.json'))
)
foreach ($pair in $reportPairs) {
    $raw = Get-Content $pair[0] -Raw | ConvertFrom-Json -Depth 100
    $compact = Get-Content $pair[1] -Raw | ConvertFrom-Json -Depth 100
    Require ($raw.original_only.Count -eq $raw.original_only_count) 'Original-only count is incorrect.'
    $raw.PSObject.Properties.Remove('original_only')
    Require (($raw | ConvertTo-Json -Depth 90 -Compress) -ceq ($compact | ConvertTo-Json -Depth 90 -Compress)) ('Compact report dropped or altered facts: ' + $pair[1])
}
Require ((Hash (Join-Path $proof 'registered/report.json')) -eq (Hash (Join-Path $evidenceRoot 'registered-result.json'))) 'Durable runner result is not a byte copy.'
Require ((Hash (Join-Path $proof 'registered/compiler.args')) -eq (Hash (Join-Path $evidenceRoot 'registered-compiler.args'))) 'Durable compiler arguments are not a byte copy.'
foreach ($tool in $e.unchangedTools) { Require ($tool.before -eq $tool.after -and (Hash (Join-Path $root $tool.source)) -eq $tool.before) ('Shared tool drifted: ' + $tool.source) }
foreach ($dependency in $e.dependencies) { Require ((Hash (Join-Path $root $dependency.path)) -eq $dependency.sha256) 'Local dependency drifted.' }
$notePath = Join-Path $root 'fabric-mod/docs/deobfuscation/roundtrip/apollo-public-v2.md'
$note = Get-Content $notePath -Raw
Require (([regex]::Matches($note, '(?m)^\| `[^`]+\.java` \|')).Count -eq 40) 'Note does not list all 40 selected source dispositions.'
Require ($note.Contains($e.manifestSha256) -and $note.Contains('selected=41 matched=41 mismatched=0')) 'Note does not reflect the measured registered manifest.'
$overlap = @()
foreach ($otherPath in (Get-ChildItem 'fabric-mod/tools/deobfuscation/roundtrip-batches' -Filter '*.json')) {
    if ($otherPath.Name -eq 'apollo-public-v2.json') { continue }
    $other = Get-Content $otherPath.FullName -Raw | ConvertFrom-Json
    $common = @($other.sources | Where-Object { $_ -in $manifest.sources })
    if ($common.Count) { $overlap += [ordered]@{ manifest = Relative $otherPath.FullName; commonSources = $common } }
}
$audit = [ordered]@{
    schema = 'apollo-public-v2-audit-v1'; measuredAtUtc = [DateTime]::UtcNow.ToString('o'); status = 'PASS'
    selectedSources = 40; registeredSources = 35; excludedSources = 5; unchangedRawCandidates = 39; bytecodeBackedRepairedSources = 1
    finalEmittedClasses = 41; trulyNewDistinctClasses = 41; candidateClassesExecuted = $false
    everyFinalEmittedHashMatchesReport = $true; compactReportsOnlyOmitOriginalOnlyNames = $true; durableRunnerResultAndCompilerArgsAreByteCopies = $true
    otherManifestSourceOverlap = $overlap; rawAndCandidateSourceHashesVerified = $true; originalJarAndDependenciesAndSharedToolHashesVerified = $true
    noteMatchesManifest = $true; command = "& './decompiled/roundtrip-candidates/apollo-public-v2/audit.ps1'"
}
SaveJson $audit (Join-Path $evidenceRoot 'audit.json')
$hashPath = Join-Path $evidenceRoot 'artifact-hashes.json'
$paths = @(Get-ChildItem $owned -Recurse -File | Where-Object { $_.FullName -ne $hashPath } | Select-Object -ExpandProperty FullName) + @((Join-Path $root $e.manifest), $notePath)
$hashes = @($paths | Sort-Object -Unique | ForEach-Object { [ordered]@{ path = Relative $_; sha256 = Hash $_; bytes = (Get-Item $_).Length } })
SaveJson ([ordered]@{ schema = 'apollo-public-v2-artifact-hashes-v1'; excludedSelf = Relative $hashPath; files = $hashes }) $hashPath
Write-Output ('AUDIT PASS: sources=40 registeredSources=35 newDistinctClasses=41 excluded=5 hashInventoryFiles=' + $hashes.Count + ' otherManifestSourceOverlaps=' + $overlap.Count)
Write-Output ('MANIFEST ' + $e.manifestStatus + ' ' + $e.manifestSha256)
foreach ($item in $overlap) { Write-Output ('OVERLAP ' + $item.manifest + ': ' + ($item.commonSources -join ', ')) }
