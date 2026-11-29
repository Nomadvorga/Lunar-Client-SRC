param([ValidatePattern('^[a-z0-9][a-z0-9-]*$')][string]$Run='names-run-01')
$ErrorActionPreference='Stop'
$workspace=[IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../..'))
Set-Location $workspace
$evidence='decompiled/roundtrip-candidates/fps-v3/evidence/'+$Run
$raw=Get-Content -LiteralPath ($evidence+'/raw-renamed-all-differences.json') -Raw | ConvertFrom-Json
$residual=Get-Content -LiteralPath ($evidence+'/renamed-original-all-differences.json') -Raw | ConvertFrom-Json
$oldPrefix='method/["lambda$new$0","(Z)Ljava/lang/String;"]/'
$newPrefix='method/["CHHOCHRCRRORIOIHOOCCCHIHRIHROC","(Z)Ljava/lang/String;"]/'
$old=@{};$new=@{};$outside=@()
foreach($d in $raw.results[0].allDifferences){
    if($d.fact.StartsWith($oldPrefix,[StringComparison]::Ordinal)){
        if($null -ne $d.candidate -or $null -eq $d.baseline){throw 'Unexpected old identity fact'}
        $old[$d.fact.Substring($oldPrefix.Length)]=$d.baseline
    }elseif($d.fact.StartsWith($newPrefix,[StringComparison]::Ordinal)){
        if($null -ne $d.baseline -or $null -eq $d.candidate){throw 'Unexpected new identity fact'}
        $new[$d.fact.Substring($newPrefix.Length)]=$d.candidate
    }else{$outside+=@($d)}
}
if($old.Count -ne 27 -or $new.Count -ne 27){throw 'Unexpected callback fact counts'}
$pairs=@(foreach($suffix in @($old.Keys | Sort-Object)){
    if(-not $new.ContainsKey($suffix) -or $old[$suffix] -cne $new[$suffix]){throw ('Candidate callback fact changed '+$suffix)}
    [ordered]@{factSuffix=$suffix;baseline=$old[$suffix];candidate=$new[$suffix];identical=$true}
})
$expected=@('class/bootstrap-methods','method/["<init>","()V"]/Code/instruction/00024')
if($outside.Count -ne 2 -or @($outside | Where-Object {$_.fact -cnotin $expected}).Count -ne 0){throw 'Unexpected non-callback differing fact'}
if($residual.results[0].allDifferenceCount -ne 1 -or $residual.results[0].allDifferences[0].fact -cne ($newPrefix+'Code/StackMapTable')){throw 'Residual no longer exactly the single frame fact'}
$report=[ordered]@{
    schema='read-only-name-delta-accounting-v1';inputReportSha256=(Get-FileHash -LiteralPath ($evidence+'/raw-renamed-all-differences.json') -Algorithm SHA256).Hash.ToLowerInvariant();
    targetBytesReadOrWritten=$false;oracleDecisionChanged=$false;reportedDifferences=$raw.results[0].allDifferenceCount;
    equalCallbackFactPairs=$pairs.Count;callbackOpcodeOperandFacts=@($pairs | Where-Object {$_.factSuffix.StartsWith('Code/instruction/')}).Count;
    everyCandidateCallbackFrameInstructionLimitExceptionDeclarationFactUnchanged=$true;callbackFactPairs=$pairs;onlyOutsideDifferences=$outside;
    renamedOriginalRemainingFacts=$residual.results[0].allDifferences
}
$report | ConvertTo-Json -Depth 80 | Set-Content -LiteralPath ($evidence+'/candidate-name-only-delta-audit.json') -Encoding utf8NoBOM
Write-Output ('Read-only accounting passed: 27 equal candidate callback facts (23 instructions), 2 typed-reference facts, 1 original-relative StackMapTable residual.')
