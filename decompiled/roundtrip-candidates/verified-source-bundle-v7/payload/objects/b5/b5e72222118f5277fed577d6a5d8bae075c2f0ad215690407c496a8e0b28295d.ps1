#requires -Version 7.0
[CmdletBinding()]
param([string]$RepoRoot = (Join-Path $PSScriptRoot '../../..'))
Set-StrictMode -Version Latest
$ErrorActionPreference = 'Stop'
$RepoRoot = [IO.Path]::GetFullPath($RepoRoot)
. (Join-Path $RepoRoot 'fabric-mod/tools/deobfuscation/MaterializeVerifiedSources.ps1') -LibraryOnly
$own = 'decompiled/roundtrip-candidates/verified-source-bundle-v4'
$testReceiptPath = Join-Path $RepoRoot "$own/tests-result.json"
Vsb-Require (-not (Test-Path $testReceiptPath)) 'tests already completed; do not repeat'
$base = 'fabric-mod/build/verified-source-bundle-v4-tests-' + [guid]::NewGuid().ToString('N').Substring(0,12)
$inputDir = "$base/fixture"
$results = [Collections.Generic.List[object]]::new()
function New-TestFile([string]$Relative, [string]$Text) {
    Vsb-NewText (Vsb-Path $RepoRoot $Relative) $Text
    return [ordered]@{ path = $Relative; sha256 = (Vsb-Hash (Join-Path $RepoRoot $Relative)) }
}
function New-MetadataClass([string]$Relative, [string]$Name) {
    # Deliberately tiny classfile metadata fixture, not compiler/oracle evidence.
    $stream = [IO.MemoryStream]::new()
    function PutU1([int]$v) { $stream.WriteByte([byte]$v) }
    function PutU2([int]$v) { PutU1 (($v -shr 8) -band 255); PutU1 ($v -band 255) }
    function PutUtf([string]$v) { PutU1 1; $b = [Text.Encoding]::UTF8.GetBytes($v); PutU2 $b.Length; $stream.Write($b,0,$b.Length) }
    foreach ($b in @(202,254,186,190,0,0,0,61)) { PutU1 $b }
    PutU2 5
    PutUtf $Name
    PutU1 7; PutU2 1
    PutUtf 'SourceFile'
    PutUtf 'A.java'
    PutU2 0; PutU2 2; PutU2 0; PutU2 0; PutU2 0; PutU2 0; PutU2 1
    PutU2 3; PutU2 0; PutU2 2; PutU2 4
    $full = Vsb-Path $RepoRoot $Relative
    [void][IO.Directory]::CreateDirectory([IO.Path]::GetDirectoryName($full))
    Vsb-Require (-not (Test-Path $full)) 'fixture exists'
    [IO.File]::WriteAllBytes($full, $stream.ToArray())
    $stream.Dispose()
    return [ordered]@{ path = $Relative; sha256 = (Vsb-Hash $full) }
}
function Clone($Object) { $Object | ConvertTo-Json -Depth 100 | ConvertFrom-Json -AsHashtable -Depth 100 }
function Save-Case([string]$Name, $Manifest) {
    $p = "$base/cases/$Name.json"
    Vsb-NewJson (Vsb-Path $RepoRoot $p) $Manifest
    return $p
}
function Expect-Failure([string]$Name, [scriptblock]$Action, [string]$Expected, [string]$OutputPath = '') {
    $failed = $false
    $message = ''
    try { & $Action | Out-Null } catch { $message = $_.Exception.Message; $failed = $message -match $Expected }
    Vsb-Require $failed "test $Name expected /$Expected/, got $message"
    if ($OutputPath) { Vsb-Require (-not (Test-Path (Join-Path $RepoRoot $OutputPath))) "failed preflight created output: $Name" }
    $results.Add([ordered]@{ test = $Name; status = 'PASS'; expectedFailure = $message; outputCreated = $false })
}
$source = New-TestFile "$inputDir/p/A.java" 'package p; class A { static class Nested {} }'
$other = New-TestFile "$inputDir/alternative/A.java" 'package p; class A { static class Nested {} int value() { return 2; } }'
$rawA = New-MetadataClass "$inputDir/classes/p/A.class" 'p/A'
$rawNested = New-MetadataClass "$inputDir/classes/p/A`$Nested.class" 'p/A$Nested'
$original = New-TestFile "$inputDir/original-external.jar" 'SYNTHETIC external dependency, never copied'
$compile = [ordered]@{ schema = 'original-roundtrip-result-v1'; compile_exit = 0; classfile_rewriting = $false; inputs = @($source) }
$compileRef = New-TestFile "$inputDir/compile.json" (($compile|ConvertTo-Json -Depth 20) + "`n")
$proof = [ordered]@{ policy = 'resolved-class-structure-v1'; original_jar_sha256 = $original.sha256; results = @(
    [ordered]@{ entry = 'p/A.class'; status = 'MATCH'; differences = @(); recompiled_sha256 = $rawA.sha256 }
    [ordered]@{ entry = 'p/A$Nested.class'; status = 'MATCH'; differences = @(); recompiled_sha256 = $rawNested.sha256 }
) }
$proofRef = New-TestFile "$inputDir/proof.json" (($proof | ConvertTo-Json -Depth 20) + "`n")
$rows = @(
    foreach ($r in @(@{ entry = 'p/A.class'; raw = $rawA }, @{ entry = 'p/A$Nested.class'; raw = $rawNested })) {
        [ordered]@{ entry = $r.entry; pipeline = 'ordinary'; source = $source; sourceChoices = @($source); explicitSourceSha256 = $source.sha256
            sourceRepresentation = 'recorded-compilation-input'; binding = [ordered]@{ kind = 'recorded-input-declared-owner'; candidateClass = $r.raw; internalName = $r.entry.Replace('.class',''); sourceFile = 'A.java'; declaredOwner = 'p/A' }
            compileEvidence = $compileRef; verificationReport = $proofRef; verifiedClass = $r.raw; provenance = @($compileRef); transforms = @() }
    }
)
$m = [ordered]@{ schema = 'verified-source-selection-v4'; originalJar = $original; scope = @{ wholeClientBuild = $false; restIncomplete = $true }; classes = $rows; files = @(
    [ordered]@{ path = $source.path; sha256 = $source.sha256; destination = 'sources/ordinary/p/A.java'; role = 'source' }
    [ordered]@{ path = $compileRef.path; sha256 = $compileRef.sha256; destination = 'evidence/compile.json'; role = 'evidence' }
    [ordered]@{ path = $proofRef.path; sha256 = $proofRef.sha256; destination = 'evidence/proof.json'; role = 'evidence' }
) }
$case = Save-Case 'many-classes-one-source' $m
$out = "$base/multiple-classes"
$ok = Vsb-Materialize $RepoRoot $case $out
Vsb-Require ($ok.sourceUnits -eq 1 -and $ok.ordinaryClasses -eq 2 -and @(Get-ChildItem (Join-Path $RepoRoot "$out/sources") -File -Recurse).Count -eq 1) 'source deduplication failed'
$results.Add(@{ test = 'multiple-classes-one-source'; status = 'PASS'; classes = 2; sourceUnits = 1 })
$receiptBefore = Vsb-Hash (Join-Path $RepoRoot "$out/receipt.json")
Expect-Failure 'reused-destination' { Vsb-Materialize $RepoRoot $case $out } 'destination already exists'
Vsb-Require ((Vsb-Hash (Join-Path $RepoRoot "$out/receipt.json")) -ceq $receiptBefore) 'reused output modified'
$emptyDest = "$base/preexisting-empty"
[void][IO.Directory]::CreateDirectory((Join-Path $RepoRoot $emptyDest))
Expect-Failure 'empty-reused-destination' { Vsb-Materialize $RepoRoot $case $emptyDest } 'destination already exists'
$v = Clone $m
$v.classes[0].sourceChoices = @($source, $other)
$v.classes[0].Remove('explicitSourceSha256')
$conflict = Save-Case 'conflict' $v
$badOut = "$base/conflict-rejected"
Expect-Failure 'conflicting-source-hashes' { Vsb-Materialize $RepoRoot $conflict $badOut } 'explicit SHA choice required' $badOut
$v.classes[0].explicitSourceSha256 = $source.sha256
$explicit = Save-Case 'explicit-choice' $v
$choiceResult = Vsb-Materialize $RepoRoot $explicit "$base/explicit-choice"
Vsb-Require ($choiceResult.sourceUnits -eq 1) 'explicit SHA selection failed'
$results.Add(@{ test = 'explicit-sha-choice'; status = 'PASS' })
$v = Clone $m
$v.classes[0].source.sha256 = '0' * 64
$changed = Save-Case 'changed-source-hash' $v
$badOut = "$base/changed-hash-rejected"
Expect-Failure 'changed-source-hash' { Vsb-Materialize $RepoRoot $changed $badOut } 'changed hash' $badOut
$v = Clone $m
$v.classes[0].verificationReport.sha256 = '0' * 64
$changed = Save-Case 'changed-proof-hash' $v
$badOut = "$base/changed-proof-rejected"
Expect-Failure 'changed-proof-hash' { Vsb-Materialize $RepoRoot $changed $badOut } 'changed hash' $badOut
$v = Clone $m
$v.files[0].destination = '../escape.java'
$traversal = Save-Case 'traversal' $v
$badOut = "$base/traversal-rejected"
Expect-Failure 'destination-traversal' { Vsb-Materialize $RepoRoot $traversal $badOut } 'unsafe path' $badOut
Expect-Failure 'output-outside-build' { Vsb-Materialize $RepoRoot $case "$own/forbidden-output" } 'outputs must be below' "$own/forbidden-output"
$v = Clone $m
$v.classes[0].source.path = '../escape.java'
$traversal = Save-Case 'input-traversal' $v
$badOut = "$base/input-traversal-rejected"
Expect-Failure 'input-traversal' { Vsb-Materialize $RepoRoot $traversal $badOut } 'unsafe path' $badOut
$v = Clone $m
$v.files += [ordered]@{ path = $source.path; sha256 = $source.sha256; destination = 'SOURCES/ORDINARY/P/A.JAVA'; role = 'source' }
$collide = Save-Case 'case-collision' $v
$badOut = "$base/case-collision-rejected"
Expect-Failure 'case-insensitive-output-collision' { Vsb-Materialize $RepoRoot $collide $badOut } 'colliding destination' $badOut
$v = Clone $m
$v.classes[0].pipeline = 'adapted'
$v.classes[0].disclosure = @{ plainJavacMatch = $true; sourceTextIdentity = $true }
$adapted = Save-Case 'undisclosed-adapted' $v
$badOut = "$base/undisclosed-adapted-rejected"
Expect-Failure 'adapted-disclosure-required' { Vsb-Materialize $RepoRoot $adapted $badOut } 'adapted disclosure required' $badOut
$v = Clone $m
$v.files += [ordered]@{ path = $rawA.path; sha256 = $rawA.sha256; destination = 'classes/p/A.class'; role = 'evidence' }
$classCopy = Save-Case 'class-copy' $v
$badOut = "$base/class-copy-rejected"
Expect-Failure 'class-byte-copy-forbidden' { Vsb-Materialize $RepoRoot $classCopy $badOut } 'class files are never copied' $badOut
$v = Clone $m
$v.files += [ordered]@{ path = $original.path; sha256 = $original.sha256; destination = 'dependency/renamed.jar'; role = 'dependency' }
$jarCopy = Save-Case 'original-copy' $v
$badOut = "$base/original-copy-rejected"
Expect-Failure 'original-jar-copy-forbidden' { Vsb-Materialize $RepoRoot $jarCopy $badOut } 'external only' $badOut
$junction = Join-Path $RepoRoot "$base/junction"
[void](New-Item -ItemType Junction -Path $junction -Target (Join-Path $RepoRoot $inputDir))
Expect-Failure 'junction-rejected' { Vsb-Path $RepoRoot "$base/junction/p/A.java" -MustExist } 'symlink/reparse'
$v = Clone $m
$v.classes[0].binding.declaredOwner = 'p/NotDeclared'
$binding = Save-Case 'guessed-binding' $v
$badOut = "$base/guessed-binding-rejected"
Expect-Failure 'guessed-package-owner-rejected' { Vsb-Materialize $RepoRoot $binding $badOut } 'owner is not explicitly declared' $badOut
$v = Clone $m
$v.files += [ordered]@{ path = $other.path; sha256 = $other.sha256; destination = 'sources/unselected/A.java'; role = 'source' }
$unselected = Save-Case 'unselected-source' $v
$badOut = "$base/unselected-source-rejected"
Expect-Failure 'unproven-source-copy-rejected' { Vsb-Materialize $RepoRoot $unselected $badOut } 'unselected/repeated source' $badOut
$afterSource = Vsb-Hash (Join-Path $RepoRoot $source.path)
Vsb-Require ($afterSource -ceq $source.sha256) 'synthetic input changed'
Vsb-NewJson $testReceiptPath ([ordered]@{
    schema = 'verified-source-bundle-tests-v4'; fixtures = 'SYNTHETIC METADATA ONLY; no client correctness claim'
    buildRoot = $base; passed = $results.Count; failed = 0; compilation = $false; oracle = $false; clientExecution = $false
    results = @($results); inputSourceUnchanged = $true; materializerSha256 = (Vsb-Hash (Join-Path $RepoRoot 'fabric-mod/tools/deobfuscation/MaterializeVerifiedSources.ps1'))
})
[ordered]@{ status = 'PASS'; checks = $results.Count; receipt = "$own/tests-result.json"; buildRoot = $base } | ConvertTo-Json
