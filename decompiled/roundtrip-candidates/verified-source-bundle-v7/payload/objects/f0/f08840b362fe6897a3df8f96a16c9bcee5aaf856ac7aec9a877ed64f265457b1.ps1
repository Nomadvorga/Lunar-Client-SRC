#requires -Version 7.0
<# Read-only historical evidence examination; writes only fresh owned support
   records and the textual event compiler argument-file snapshot. #>
[CmdletBinding()]
param([string]$RepoRoot=(Join-Path $PSScriptRoot '../../..'))
Set-StrictMode -Version Latest
$ErrorActionPreference='Stop'
$requestedRoot=[IO.Path]::GetFullPath($RepoRoot)
. (Join-Path $requestedRoot 'fabric-mod/tools/deobfuscation/MaterializeVerifiedSources.ps1') -LibraryOnly
$RepoRoot=$requestedRoot
$own='decompiled/roundtrip-candidates/verified-source-bundle-v5'
$bundleManifest=Vsb-Json (Join-Path $RepoRoot "$own/selection.json")
$event=@($bundleManifest.classes|Where-Object {$_.Contains('partialCompilationExplicit')})
Vsb-Require ($event.Count -eq 1) 'expected exactly one partial event compilation unit'
$inputsRef=$event[0].compileEvidence
$inputs=Vsb-Json (Vsb-CheckRef $RepoRoot $inputsRef)
$commandRef=@($event[0].provenance|Where-Object {$_.path.EndsWith('/02-adapted-eventbus-compile-command.json')})[0]
$command=Vsb-Json (Vsb-CheckRef $RepoRoot $commandRef)
Vsb-NoLinks $command.executable
Vsb-Require ((Vsb-Hash $command.executable) -ceq $command.sha256) 'historical event compiler changed'
$argPath=$command.arguments[1].Substring(1)
Vsb-NoLinks $argPath
$lines=@([IO.File]::ReadAllLines($argPath)|Where-Object {$_.Trim()}|ForEach-Object {ConvertFrom-Json -InputObject $_})
Vsb-Require (($lines|ConvertTo-Json -Compress) -ceq ($inputs.compilerOptions|ConvertTo-Json -Compress)) 'saved argument options differ from authentic compiler-input record'
$snapshot="$own/evidence/eventbus-compiler.args"
$target=Vsb-Path $RepoRoot $snapshot
Vsb-Require (-not (Test-Path -LiteralPath $target)) 'event argument snapshot already exists'
[void][IO.Directory]::CreateDirectory([IO.Path]::GetDirectoryName($target))
[IO.File]::Copy($argPath,$target,$false)
$sha=Vsb-Hash $argPath
Vsb-Require ((Vsb-Hash $target) -ceq $sha) 'argument snapshot differs'
Vsb-NewJson (Join-Path $RepoRoot "$own/event-compiler-arguments.json") ([ordered]@{
    schema='verified-source-authentic-event-compiler-arguments-v5';authenticInputs=$inputsRef;authenticCommand=$commandRef
    executable=[ordered]@{path=$command.executable;sha256=$command.sha256;externalOnly=$true}
    historicalArgumentsPath=[IO.Path]::GetRelativePath($RepoRoot,$argPath).Replace('\','/');snapshot=[ordered]@{path=$snapshot;sha256=$sha}
    optionCount=$lines.Count;optionValuesIdenticalToAuthenticInputs=$true;argumentByteHashRecordedAtHistoricalCompileTime=$false
    limitation='The historical inputs record pins option values. These exact retained argument-file bytes are hash-pinned now; no historical byte-hash claim is invented.'
    compilationPerformed=$false;commandsReplayed=$false
})
$finalReports=[Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
foreach($row in $bundleManifest.classes){[void]$finalReports.Add($row.verificationReport.path)}
$scopes=[Collections.Generic.List[object]]::new();$failures=[Collections.Generic.List[object]]::new()
foreach($f in @($bundleManifest.files|Where-Object {$_.path.EndsWith('.json')})){
    $j=Vsb-Json (Vsb-CheckRef $RepoRoot $f)
    if($j -isnot [Collections.IDictionary] -or -not $j.Contains('policy') -or $j.policy -cne 'resolved-class-structure-v1' -or -not $j.Contains('results')){continue}
    Vsb-Require ($j.selected -eq $j.results.Count) 'saved strict scope was truncated'
    $bad=@($j.results|Where-Object status -CNE MATCH)
    $scopes.Add([ordered]@{report=[ordered]@{path=$f.path;sha256=$f.sha256};selected=$j.selected;nonMatchObservations=$bad.Count;usedAsFinalSelectedProof=$finalReports.Contains($f.path)})
    foreach($r in $bad){$failures.Add([ordered]@{report=$f.path;reportSha256=$f.sha256;usedAsFinalSelectedProof=$finalReports.Contains($f.path);result=$r})}
}
Vsb-NewJson (Join-Path $RepoRoot "$own/all-preserved-failures.json") ([ordered]@{
    schema='verified-source-all-preserved-strict-scopes-v5';status='COMPLETE';reportFiles=$scopes.Count;failureObservationRows=$failures.Count
    scopes=@($scopes);failures=@($failures);fullReportsPreserved=$true;counting='Observation rows by report file, including intermediate stages and duplicated historical copies; never a unique class-recovery count.'
    compilerInvocations=0;oracleInvocations=0
})
[ordered]@{status='CAPTURED';preservedStrictReportFiles=$scopes.Count;failureObservationRows=$failures.Count;eventCompilerArgumentOptions=$lines.Count;historicalCommandsExecuted=$false}|ConvertTo-Json
