param([ValidatePattern('^[a-z0-9][a-z0-9-]*$')][string]$Run='trial-01')
$ErrorActionPreference='Stop'
$workspace=[IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../../../..'))
Set-Location $workspace
$evidence='decompiled/roundtrip-candidates/fps-v3/evidence/config-handoff/'+$Run
$raw=Get-Content -LiteralPath ($evidence+'/raw-renamed-all-differences.json') -Raw | ConvertFrom-Json
$corr=Get-Content -LiteralPath ($evidence+'/synthetic-helper-correspondence.json') -Raw | ConvertFrom-Json
$residual=Get-Content -LiteralPath ($evidence+'/renamed-original-all-differences.json') -Raw | ConvertFrom-Json
$all=@{};foreach($d in $raw.results[0].allDifferences){$all[$d.fact]=$d}
$consumed=@{};$pairs=@();$changed=@()
foreach($helper in $corr.helpers){
    $count=0
    foreach($d in $raw.results[0].allDifferences){
        if(-not $d.fact.StartsWith($helper.javacFactPrefix,[StringComparison]::Ordinal)){continue}
        $suffix=$d.fact.Substring($helper.javacFactPrefix.Length)
        $destination=$helper.originalFactPrefix+$suffix
        if(-not $all.ContainsKey($destination)){throw ('Missing explicit destination fact '+$destination)}
        $other=$all[$destination]
        if($null -ne $d.candidate -or $null -eq $d.baseline -or $null -ne $other.baseline -or $null -eq $other.candidate){throw 'Unexpected correspondence side'}
        $record=[ordered]@{oldIdentity=$helper.javacFactPrefix;newIdentity=$helper.originalFactPrefix;factSuffix=$suffix;baseline=$d.baseline;candidate=$other.candidate;identical=($d.baseline -ceq $other.candidate)}
        if($record.identical){$pairs+=@($record)}else{
            if($helper.javacName -cne 'lambda$ROIOOIHCHOICRHIOIICRIIHCOCCORR$1' -or $suffix -cne 'Code/instruction/00003'){throw 'Unexpected mapped helper body difference'}
            $changed+=@($record)
        }
        $consumed[$d.fact]=$true;$consumed[$destination]=$true;$count++
    }
    if($count -ne $helper.javacFactCount){throw 'Helper correspondence fact count mismatch'}
}
$outside=@($raw.results[0].allDifferences | Where-Object {-not $consumed.ContainsKey($_.fact)})
if($pairs.Count -ne 41 -or $changed.Count -ne 1 -or $outside.Count -ne 4 -or $raw.results[0].allDifferenceCount -ne 88){throw 'Unexpected raw-to-renamed accounting'}
if($residual.results[0].allDifferenceCount -ne 5 -or @($residual.results[0].allDifferences | Where-Object {-not $_.fact.EndsWith('/Code/StackMapTable',[StringComparison]::Ordinal)}).Count -ne 0){throw 'Residual no longer exactly five frame facts'}
$report=[ordered]@{schema='config-read-only-four-name-delta-accounting-v1';targetClassBytesReadOrWritten=$false;methodBodiesAlignedOnlyForDiagnostic=$true;oracleDecisionChanged=$false;
    everyMappedHelperDeclarationLimitHandlerAndFrameUnchanged=$true;equalHelperFactPairs=$pairs.Count;equalPairs=$pairs;
    nestedBootstrapImplementationHandleInstructionChanged=$changed;onlyOutsideDifferences=$outside;allRawToRenamedDifferences=$raw.results[0].allDifferenceCount;
    remainingOriginalRelativeFrameOnlyFacts=$residual.results[0].allDifferences}
$report | ConvertTo-Json -Depth 80 | Set-Content -LiteralPath ($evidence+'/candidate-name-only-delta-audit.json') -Encoding utf8NoBOM
Write-Output 'Read-only config accounting passed: 41 unchanged helper fact pairs; 1 nested-bootstrap typed reference; 4 outside linkage facts; 5 remaining frame-only facts.'
