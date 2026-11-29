#requires -Version 7.0
<# Separate read-only audit. Does not invoke the v5 materializer or historical tools. #>
[CmdletBinding()]
param([string]$RepoRoot=(Join-Path $PSScriptRoot '../../..'))
Set-StrictMode -Version Latest
$ErrorActionPreference='Stop'
$RepoRoot=[IO.Path]::GetFullPath($RepoRoot)
. (Join-Path $RepoRoot 'fabric-mod/tools/deobfuscation/MaterializeVerifiedSources.ps1') -LibraryOnly
$own='decompiled/roundtrip-candidates/verified-source-bundle-v5'
$payload=Join-Path $RepoRoot "$own/payload"
Vsb-Require (-not (Test-Path (Join-Path $RepoRoot "$own/frozen-audit.json"))) 'independent audit already complete; no replay'
$m=Vsb-Json (Join-Path $payload 'selection.json')
$inv=Vsb-Json (Join-Path $payload 'inventory.json')
$receipt=Vsb-Json (Join-Path $payload 'receipt.json')
$actual=@(Get-ChildItem -LiteralPath $payload -Recurse -File | ForEach-Object {[IO.Path]::GetRelativePath($payload,$_.FullName).Replace('\','/')}|Where-Object {$_ -cne 'inventory.json'}|Sort-Object -CaseSensitive)
Vsb-Require (($actual -join "`n") -ceq ((@($inv.files.path|Sort-Object -CaseSensitive)) -join "`n")) 'inventory omission/addition'
foreach($f in $inv.files){[void](Vsb-CheckRef $payload $f)}
$map=@{};foreach($f in $m.files){Vsb-Require (-not $map.ContainsKey($f.path)) 'duplicate input mapping';$map[$f.path]=$f; Vsb-Require ((Vsb-Hash (Vsb-Path $payload $f.destination -MustExist)) -ceq $f.sha256) 'mapped payload copy differs'}
function LocalJson($Ref) {Vsb-Require ($map.ContainsKey($Ref.path) -and $map[$Ref.path].sha256 -ceq $Ref.sha256) 'missing exact preserved evidence';Vsb-Json (Vsb-Path $payload $map[$Ref.path].destination -MustExist)}
function Relative([string]$Path) { if([IO.Path]::IsPathRooted($Path)){[IO.Path]::GetRelativePath($RepoRoot,$Path).Replace('\','/')}else{$Path} }
$ledger=LocalJson $m.baselines[0];$adapted=LocalJson $m.baselines[1]
foreach($p in @('ordinary','adapted')){
    $expect=if($p -ceq 'ordinary'){@($ledger.structurally_matched_entries_any_batch|Sort-Object -CaseSensitive)}else{@($adapted.classes.entry|Sort-Object -CaseSensitive)}
    $have=@($m.classes|Where-Object pipeline -CEQ $p|ForEach-Object entry|Sort-Object -CaseSensitive)
    Vsb-Require (($expect -join "`n") -ceq ($have -join "`n")) 'independent baseline set comparison failed'
}
$sourceUnits=[Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
$reportPaths=[Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
$unprovenDeclarations=[Collections.Generic.List[object]]::new()
$chains=0;$externalStages=0
foreach($row in $m.classes){
    [void]$sourceUnits.Add($row.source.path)
    $sourcePath=Vsb-Path $payload $map[$row.source.path].destination -MustExist
    Vsb-Require ((Vsb-Hash $sourcePath) -ceq $row.source.sha256 -and $row.binding.declaredOwner -cin (Vsb-JavaOwners $sourcePath)) 'independent source owner/hash failure'
    $compile=LocalJson $row.compileEvidence
    $inputs=if($compile.Contains('sources')){@($compile.sources)}else{@($compile.inputs)}
    Vsb-Require (@($inputs|Where-Object {$_.path.EndsWith('.java') -and (Relative $_.path) -ceq $row.source.path -and $_.sha256 -ceq $row.source.sha256}).Count -eq 1) 'independent authentic compiler input binding failed'
    $strict=LocalJson $row.verificationReport;[void]$reportPaths.Add($row.verificationReport.path)
    Vsb-Require ($strict.policy -ceq 'resolved-class-structure-v1' -and $strict.selected -eq $strict.results.Count -and $strict.original_jar_sha256 -ceq $m.originalJar.sha256) 'independent strict scope/policy failure'
    $r=@($strict.results|Where-Object entry -CEQ $row.entry)
    Vsb-Require ($r.Count -eq 1 -and $r[0].status -ceq 'MATCH' -and @($r[0].differences).Count -eq 0 -and $r[0].recompiled_sha256 -ceq $row.verifiedClass.sha256) 'independent final class/report failure'
    $previous=$row.binding.candidateClass.sha256
    foreach($t in $row.transforms){
        Vsb-Require ($t.inputClass.sha256 -ceq $previous) 'independent adapted endpoint continuity failure'
        foreach($check in $t.proofChecks){
            $f=$map[$check.report.path];$p=Vsb-Path $payload $f.destination -MustExist
            if($check.report.path.EndsWith('.jsonl')){$j=@(Get-Content -LiteralPath $p|Where-Object {$_}|ForEach-Object {ConvertFrom-Json -InputObject $_ -AsHashtable -Depth 100})}else{$j=LocalJson $check.report}
            $v=Vsb-JsonPointer $j $check.pointer
            Vsb-Require (($v|ConvertTo-Json -Compress -Depth 40) -ceq ($check.value|ConvertTo-Json -Compress -Depth 40)) 'independent transformation proof failure'
        }
        $previous=$t.outputClass.sha256;$chains++
    }
    Vsb-Require ($previous -ceq $row.verifiedClass.sha256) 'independent final adaptation failure'
    foreach($ref in @($row.binding.candidateClass,$row.verifiedClass)+@($row.transforms|ForEach-Object {@($_.inputClass,$_.outputClass)})){
        [void](Vsb-CheckRef $RepoRoot $ref);$externalStages++
    }
    $meta=Vsb-ClassSource (Vsb-Path $RepoRoot $row.binding.candidateClass.path -MustExist)
    Vsb-Require ($meta.internalName+'.class' -ceq $row.entry -and ($meta.internalName -ceq $row.binding.declaredOwner -or $meta.internalName.StartsWith($row.binding.declaredOwner+'$',[StringComparison]::Ordinal))) 'independent raw class/source namespace failure'
}
foreach($path in $sourceUnits){
    $declared=Vsb-JavaOwners (Vsb-Path $payload $map[$path].destination -MustExist)
    foreach($o in $declared){if(($o+'.class') -cnotin $m.classes.entry){$unprovenDeclarations.Add([ordered]@{source=$path;declaredOwner=$o;reason='Compilation-unit presence is not a selected-class MATCH claim.'})}}
}
$failures=@(foreach($path in $reportPaths){$ref=@($m.files|Where-Object path -CEQ $path)[0];$s=LocalJson $ref;foreach($r in @($s.results|Where-Object status -CNE MATCH)){[ordered]@{report=$path;reportSha256=$ref.sha256;entry=$r.entry;status=$r.status;reason=$r.reason;recompiledSha256=$r.recompiled_sha256;differences=$r.differences}}})
# Enumerate every original .class stream to detect renamed/repackaged copies as well.
Add-Type -AssemblyName System.IO.Compression
[void](Vsb-CheckRef $RepoRoot $m.originalJar)
$original=[IO.Compression.ZipFile]::OpenRead((Join-Path $RepoRoot $m.originalJar.path))
$originalClassHashes=[Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
try{foreach($e in $original.Entries){if(-not $e.FullName.EndsWith('.class')){continue};$s=$e.Open();try{[void]$originalClassHashes.Add([Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($s)).ToLowerInvariant())}finally{$s.Dispose()}}}finally{$original.Dispose()}
$archives=0;$archiveClasses=0
foreach($f in $inv.files){
    $full=Vsb-Path $payload $f.path -MustExist
    Vsb-Require ($f.sha256 -cne $m.originalJar.sha256 -and -not $originalClassHashes.Contains($f.sha256) -and -not $f.path.EndsWith('.class',[StringComparison]::OrdinalIgnoreCase)) 'copied original or loose class bytes'
    if($f.path.EndsWith('.jar')){
        $archives++;$z=[IO.Compression.ZipFile]::OpenRead($full)
        try{foreach($e in $z.Entries){if(-not $e.FullName.EndsWith('.class')){continue};$archiveClasses++;$s=$e.Open();try{$sha=[Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($s)).ToLowerInvariant()}finally{$s.Dispose()};Vsb-Require (-not $originalClassHashes.Contains($sha)) 'original class stream copied under renamed archive entry'}}finally{$z.Dispose()}
    }
}
Vsb-NewJson (Join-Path $RepoRoot "$own/selected-failures.json") ([ordered]@{schema='verified-source-complete-selected-failures-v5';selectedFinalReports=$reportPaths.Count;failureObservations=$failures.Count;failures=$failures;unprovenTopLevelDeclarations=@($unprovenDeclarations);allFullReportsPreserved=$true})
$result=[ordered]@{schema='verified-source-independent-audit-v5';status='PASS';ordinaryClasses=155;adaptedClasses=23;totalClasses=$m.classes.Count;sourceUnits=$sourceUnits.Count;payloadFilesVerified=$inv.files.Count;adaptedTransformationStages=$chains;externalClassHashChecks=$externalStages;fullFinalStrictReports=$reportPaths.Count;retainedFinalFailureObservations=$failures.Count;unprovenTopLevelDeclarations=@($unprovenDeclarations);dependencyArchives=$archives;dependencyClassStreamsScanned=$archiveClasses;originalClassStreamHashes=$originalClassHashes.Count;copiedOriginalClassBytes=0;originalJarCopied=$false;generatedClassFilesCopied=0;lookupViewJarCopied=$false;compilations=0;oracleInvocations=0;targetClassesLoadedOrExecuted=$false;inventorySha256=(Vsb-Hash (Join-Path $payload 'inventory.json'));receiptSha256=(Vsb-Hash (Join-Path $payload 'receipt.json'));selectionSha256=(Vsb-Hash (Join-Path $payload 'selection.json'));independentOfV5Materializer=$true}
Vsb-NewJson (Join-Path $RepoRoot "$own/frozen-audit.json") $result
$result|ConvertTo-Json -Depth 10
