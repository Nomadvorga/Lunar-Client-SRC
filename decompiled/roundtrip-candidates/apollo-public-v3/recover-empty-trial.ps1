$ErrorActionPreference = 'Stop'
$root = (Resolve-Path (Join-Path $PSScriptRoot '../../..')).Path
$durable = Join-Path $PSScriptRoot 'evidence/trials/raw-helpers'
$output = Join-Path $root 'fabric-mod/build/deobfuscation/roundtrip-agent-apollo-public-v3/raw-helpers'
$record = Join-Path $durable 'trial.json'
if (Test-Path $record) { throw 'Recovery already recorded; do not replay.' }
$manifestPath = Join-Path $durable 'manifest.json'
$manifest = Get-Content $manifestPath -Raw | ConvertFrom-Json
$result = Get-Content (Join-Path $output 'report.json') -Raw | ConvertFrom-Json -Depth 100
$prep = Get-Content (Join-Path $PSScriptRoot 'evidence/preparation.json') -Raw | ConvertFrom-Json -Depth 100
if ($result.status -ne 'COMPILE_FAILED' -or $result.generated_class_entries.Count -ne 0 -or @(Get-ChildItem (Join-Path $output 'classes') -File -Recurse).Count -ne 0) { throw 'Recovery limited to already-observed empty failed compilation.' }
$runner = Join-Path $root 'fabric-mod/tools/deobfuscation/OriginalRoundtrip.java'
$verifier = Join-Path $root 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'
function Hash([string]$path) { (Get-FileHash -Algorithm SHA256 $path).Hash.ToLowerInvariant() }
function Relative([string]$path) { $path.Substring($root.Length + 1).Replace('\','/') }
$states = @($manifest.sources | ForEach-Object {
    $snapshot = Join-Path $durable ('sources/' + $_)
    $raw = Join-Path $root ('decompiled/render-complete/raw/' + $_)
    [ordered]@{ source = $_; sha256 = Hash $snapshot; rawSha256 = Hash $raw; snapshot = Relative $snapshot }
})
$closures = @($manifest.sources | ForEach-Object { $s = $_; $expected = @($prep.sourceEvidence | Where-Object { $_.source -eq $s } | ForEach-Object { $_.originalClasses.entry }); [ordered]@{ source = $s; expectedOriginalEntries = $expected; emittedEntries = @(); missingOriginalEntries = $expected; extraEmittedEntries = @() } })
$trial = [ordered]@{ schema = 'apollo-public-v3-trial-v1'; name = 'raw-helpers'; sourceCount = $manifest.sources.Count; sourceStates = $states; executable = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe'; arguments = @('-Xmx768m',$runner,'--workspace-root',$root,'--manifest',$manifestPath,'--output',$output,'--javac','C:/Program Files/Eclipse Adoptium/jdk-8.0.492.9-hotspot/bin/javac.exe','--timeout-seconds','120'); runnerExit = 1; runnerResult = $result; supplementalPartialComparison = $null; emittedClasses = @(); closures = $closures; candidateDisassembly = $null; comparisonPath = $null; comparisonSha256 = $null; verifierSha256Before = @($prep.tools | Where-Object { $_.path -eq $verifier })[0].sha256; verifierSha256After = Hash $verifier; runnerSha256Before = @($prep.tools | Where-Object { $_.path -eq $runner })[0].sha256; runnerSha256After = Hash $runner; evidenceRecordingFailure = 'OriginalRoundtrip completed once with COMPILE_FAILED, compile_exit=1 and zero emitted classes. measure.ps1 then failed at Compare-Object on empty input before trial.json. This script records that completed run from its existing immutable report, diagnostics, manifests, and source snapshots; no compiler or verifier was replayed. measure.ps1 now guards empty-array comparison.' }
ConvertTo-Json -InputObject $trial -Depth 100 | Set-Content -Encoding utf8NoBOM $record
Write-Output 'Recovered existing raw-helpers evidence: compileExit=1 emitted=0; no tool execution replayed.'
