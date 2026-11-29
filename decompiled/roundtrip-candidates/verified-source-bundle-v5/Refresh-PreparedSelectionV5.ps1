#requires -Version 7.0
<# Refresh only owned helper references before the single freeze. Never changes
   historical source/evidence references or any external protected input. #>
[CmdletBinding()]
param([string]$RepoRoot=(Join-Path $PSScriptRoot '../../..'),[Parameter(Mandatory)][string]$Reason)
Set-StrictMode -Version Latest
$ErrorActionPreference='Stop'
$RepoRoot=[IO.Path]::GetFullPath($RepoRoot)
. (Join-Path $RepoRoot 'fabric-mod/tools/deobfuscation/MaterializeVerifiedSources.ps1') -LibraryOnly
$own='decompiled/roundtrip-candidates/verified-source-bundle-v5'
$full=Join-Path $RepoRoot $own
foreach($p in @('payload','freeze-result.json','inventory.json')){Vsb-Require (-not (Test-Path (Join-Path $full $p))) "cannot refresh after completed freeze: $p"}
$selectionPath=Join-Path $full 'selection.json';$beforePath=Join-Path $full 'protected-inputs-before.json'
$m=Vsb-Json $selectionPath;$before=Vsb-Json $beforePath
$oldSelection=Vsb-Hash $selectionPath
$doc='fabric-mod/docs/deobfuscation/roundtrip/verified-source-bundle-v5.md'
if(Test-Path (Join-Path $full 'tests-result.json')){
    foreach($name in @('MaterializeVerifiedSourcesV5.ps1','Test-VerifiedBundleV5.ps1')){
        $ref=@($m.files|Where-Object path -CEQ "$own/$name")[0]
        [void](Vsb-CheckRef $RepoRoot $ref)
    }
    if(-not (Test-Path (Join-Path $full 'validation/tested-selection.json'))){
        [void][IO.Directory]::CreateDirectory((Join-Path $full 'validation'))
        [IO.File]::Copy($selectionPath,(Join-Path $full 'validation/tested-selection.json'),$false)
        Vsb-NewJson (Join-Path $full 'validation/tested-selection-binding.json') ([ordered]@{
            schema='verified-source-tested-selection-binding-v5';testsReceiptSha256=(Vsb-Hash (Join-Path $full 'tests-result.json'));testedSelectionSha256=$oldSelection
            changesSinceTestsRestrictedToOwnedSupport=$true;testedValidatorUnchanged=$true;testedSourceClassAndProofSelectionsUnchanged=$true
        })
    }
}
$changes=[Collections.Generic.List[object]]::new()
foreach($f in $before.files){
    if(($f.path.StartsWith($own+'/') -and $f.path.EndsWith('.ps1')) -or $f.path -ceq $doc){continue}
    [void](Vsb-CheckRef $RepoRoot $f)
}
foreach($f in $m.files){
    $sha=Vsb-Hash (Vsb-Path $RepoRoot $f.path -MustExist)
    if($sha -ceq $f.sha256){continue}
    Vsb-Require (($f.path.StartsWith($own+'/') -and $f.path.EndsWith('.ps1') -and $f.role -ceq 'tool') -or ($f.path -ceq $doc -and $f.role -ceq 'documentation')) 'refresh is restricted to new owned helpers/documentation'
    $changes.Add([ordered]@{path=$f.path;beforeSha256=$f.sha256;afterSha256=$sha})
    $f.sha256=$sha
}
foreach($name in @('Freeze-VerifiedBundleV5.ps1','Seal-VerifiedBundleV5.ps1','Refresh-PreparedSelectionV5.ps1','Capture-HistoricalDetailsV5.ps1','Test-SupplementalV5.ps1')){
    $p="$own/$name";$sha=Vsb-Hash (Vsb-Path $RepoRoot $p -MustExist)
    if($p -cnotin $m.files.path){$m.files+=@([ordered]@{path=$p;sha256=$sha;role='tool';destination='inputs/'+$p})}
}
foreach($spec in @(
    @{name='event-compiler-arguments.json';role='evidence'},
    @{name='all-preserved-failures.json';role='evidence'},
    @{name='evidence/eventbus-compiler.args';role='command'}
)){
    $p="$own/$($spec.name)";$sha=Vsb-Hash (Vsb-Path $RepoRoot $p -MustExist)
    if($p -cnotin $m.files.path){$m.files+=@([ordered]@{path=$p;sha256=$sha;role=$spec.role;destination='inputs/'+$p})}
}
foreach($f in $before.files){
    if(($f.path.StartsWith($own+'/') -and $f.path.EndsWith('.ps1')) -or $f.path -ceq $doc){$f.sha256=Vsb-Hash (Vsb-Path $RepoRoot $f.path -MustExist)}
}
foreach($f in $m.files){if($f.path -cnotin $before.files.path){$before.files+=@([ordered]@{path=$f.path;sha256=$f.sha256})}}
$m.files=@($m.files|Sort-Object destination -CaseSensitive)
$before.files=@($before.files|Sort-Object path -CaseSensitive)
$encoding=[Text.UTF8Encoding]::new($false)
[IO.File]::WriteAllText($selectionPath,($m|ConvertTo-Json -Depth 100)+"`n",$encoding)
[IO.File]::WriteAllText($beforePath,($before|ConvertTo-Json -Depth 100)+"`n",$encoding)
$sequence=@(Get-ChildItem -LiteralPath $full -Filter 'preflight-refresh-*.json' -File).Count+1
$record=Join-Path $full ('preflight-refresh-{0:d3}.json' -f $sequence)
Vsb-NewJson $record ([ordered]@{schema='verified-source-preflight-refresh-v5';reason=$Reason;oldSelectionSha256=$oldSelection;newSelectionSha256=(Vsb-Hash $selectionPath);ownedHelperChanges=@($changes);historicalInputsUnchanged=$true;sourceAndClassSelectionUnchanged=$true;compilations=0;oracleInvocations=0;materializations=0})
[ordered]@{status='OWNED_HELPER_REFERENCES_REFRESHED';changes=$changes.Count;files=$m.files.Count;selectionSha256=(Vsb-Hash $selectionPath)}|ConvertTo-Json
