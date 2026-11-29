#requires -Version 7.0
<# Three additional synthetic checks; never repeats the completed 17-check run. #>
[CmdletBinding()]
param([string]$RepoRoot = (Join-Path $PSScriptRoot '../../..'))
Set-StrictMode -Version Latest
$ErrorActionPreference = 'Stop'
$RepoRoot = [IO.Path]::GetFullPath($RepoRoot)
. (Join-Path $RepoRoot 'fabric-mod/tools/deobfuscation/MaterializeVerifiedSources.ps1') -LibraryOnly
$own = 'decompiled/roundtrip-candidates/verified-source-bundle-v4'
$receipt = Join-Path $RepoRoot "$own/adapted-tests-result.json"
Vsb-Require (-not (Test-Path $receipt)) 'adapted chain tests already completed'
$old = Vsb-Json (Join-Path $RepoRoot "$own/tests-result.json")
$m = Vsb-Json (Join-Path $RepoRoot "$($old.buildRoot)/cases/many-classes-one-source.json")
$base = 'fabric-mod/build/verified-source-bundle-v4-adapted-tests-' + [guid]::NewGuid().ToString('N').Substring(0,12)
function WriteRef([string]$Relative, [string]$Text) {
    Vsb-NewText (Vsb-Path $RepoRoot $Relative) $Text
    [ordered]@{ path = $Relative; sha256 = (Vsb-Hash (Join-Path $RepoRoot $Relative)) }
}
function Clone($v) { $v | ConvertTo-Json -Depth 100 | ConvertFrom-Json -AsHashtable -Depth 100 }
$source = WriteRef "$base/inputs/raw-namespace/p/A.java" 'package p; import recovery.compileview.Dependency; class A { Dependency field; static class Nested {} }'
$raw = $m.classes[0].binding.candidateClass
$bytes = [IO.File]::ReadAllBytes((Join-Path $RepoRoot $raw.path))
$bytes[7] = 62 # Synthetic metadata change; not a compiler or client result.
$outputPath = "$base/inputs/final/p/A.class"
$fullOutput = Vsb-Path $RepoRoot $outputPath
[void][IO.Directory]::CreateDirectory([IO.Path]::GetDirectoryName($fullOutput))
[IO.File]::WriteAllBytes($fullOutput, $bytes)
$final = [ordered]@{ path = $outputPath; sha256 = (Vsb-Hash $fullOutput) }
$compile = WriteRef "$base/inputs/compile.json" ((@{ schema = 'synthetic-recorded-compile-input'; inputs = @($source) } | ConvertTo-Json -Depth 20) + "`n")
$proof = WriteRef "$base/inputs/proof.json" ((@{ policy = 'resolved-class-structure-v1'; original_jar_sha256 = $m.originalJar.sha256; results = @(@{ entry = 'p/A.class'; status = 'MATCH'; differences = @(); recompiled_sha256 = $final.sha256 }) }|ConvertTo-Json -Depth 20) + "`n")
$transformEvidence = WriteRef "$base/inputs/transform.json" ((@{ synthetic = $true; rawSha256 = $raw.sha256; finalSha256 = $final.sha256 }|ConvertTo-Json) + "`n")
$tool = [ordered]@{ path = "$own/Test-AdaptedChain.ps1"; sha256 = (Vsb-Hash $PSCommandPath) }
$row = $m.classes[0]
$row.pipeline = 'adapted'
$row.source = $source
$row.sourceChoices = @($source)
$row.explicitSourceSha256 = $source.sha256
$row.sourceRepresentation = 'raw-compiler-namespace'
$row.finalClassNamespace = 'original-binary-namespace'
$row.compileEvidence = $compile
$row.verificationReport = $proof
$row.verifiedClass = $final
$row.provenance = @($compile)
$row.disclosure = @{ plainJavacMatch = $false; sourceTextIdentity = $false; namespaceRewriteOfSource = $false }
$row.transforms = @(@{ name = 'synthetic-metadata-test-only'; inputClass = $raw; outputClass = $final; tools = @($tool); specs = @(); evidence = @($transformEvidence); proofChecks = @(
    @{ report = $transformEvidence; pointer = '/rawSha256'; value = $raw.sha256 }
    @{ report = $transformEvidence; pointer = '/finalSha256'; value = $final.sha256 }
) })
$m.classes = @($row)
$m.files = @(
    @{ path = $source.path; sha256 = $source.sha256; role = 'source'; destination = 'sources/adapted/raw-compiler-namespace/p/A.java' }
    @{ path = $compile.path; sha256 = $compile.sha256; role = 'evidence'; destination = 'evidence/compile.json' }
    @{ path = $proof.path; sha256 = $proof.sha256; role = 'evidence'; destination = 'evidence/proof.json' }
    @{ path = $transformEvidence.path; sha256 = $transformEvidence.sha256; role = 'evidence'; destination = 'evidence/transform.json' }
    @{ path = $tool.path; sha256 = $tool.sha256; role = 'tool'; destination = 'tools/Test-AdaptedChain.ps1' }
)
$case = "$base/positive.json"
Vsb-NewJson (Vsb-Path $RepoRoot $case) $m
$result = Vsb-Materialize $RepoRoot $case "$base/accepted"
Vsb-Require ($result.adaptedClasses -eq 1 -and $result.ordinaryClasses -eq 0 -and (Vsb-Hash (Join-Path $RepoRoot "$base/accepted/sources/adapted/raw-compiler-namespace/p/A.java")) -ceq $source.sha256) 'raw namespace source changed or adapted count incorrect'
$v = Clone $m
$v.classes[0].transforms[0].inputClass = $m.classes[0].verifiedClass
$broken = "$base/broken-chain.json"
Vsb-NewJson (Vsb-Path $RepoRoot $broken) $v
$message = ''
try { Vsb-Materialize $RepoRoot $broken "$base/broken-rejected"|Out-Null } catch { $message = $_.Exception.Message }
Vsb-Require ($message -match 'broken/undocumented adapted class hash chain' -and -not (Test-Path (Join-Path $RepoRoot "$base/broken-rejected"))) 'broken adapted chain not rejected in preflight'
$v = Clone $m
$v.classes[0].transforms[0].proofChecks[0].value = '0' * 64
$badProjection = "$base/bad-projection.json"
Vsb-NewJson (Vsb-Path $RepoRoot $badProjection) $v
$message2 = ''
try { Vsb-Materialize $RepoRoot $badProjection "$base/projection-rejected"|Out-Null } catch { $message2 = $_.Exception.Message }
Vsb-Require ($message2 -match 'transform proof projection changed' -and -not (Test-Path (Join-Path $RepoRoot "$base/projection-rejected"))) 'bad proof projection not rejected in preflight'
Vsb-NewJson $receipt ([ordered]@{
    schema = 'verified-source-bundle-additional-adapted-tests-v4'; passed = 3; failed = 0
    tests = @('adapted disclosed raw namespace bytes preserved', 'broken adapted class hash chain refused', 'changed transform proof projection refused')
    fixtures = 'SYNTHETIC METADATA ONLY'; original17ChecksRepeated = $false; buildRoot = $base
    compilation = $false; oracle = $false; clientExecution = $false
    materializerSha256 = (Vsb-Hash (Join-Path $RepoRoot 'fabric-mod/tools/deobfuscation/MaterializeVerifiedSources.ps1'))
})
[ordered]@{ status = 'PASS'; additionalChecks = 3; completedChecksTotal = 20; receipt = "$own/adapted-tests-result.json" } | ConvertTo-Json
