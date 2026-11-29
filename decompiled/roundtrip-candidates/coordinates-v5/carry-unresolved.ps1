. "$PSScriptRoot/common.ps1"
$prior='decompiled/roundtrip-candidates/coordinates-v3/evidence/inspection/exact-parser-facts.json'
$report=Get-Content -Raw $prior|ConvertFrom-Json
$rows=@($report.results|Where-Object originalParserStatus -eq 'UNSUPPORTED_UNSELECTED_ORIGINAL'|ForEach-Object {[ordered]@{entry=$_.entry;originalSha256=$_.originalSha256;status='UNRESOLVED';reason=$_.originalParserError;sourceStatus='Unselected or compile-blocked in v5; no new emitted class';historicalStatus=$_.originalParserStatus;newOracleInvocation=$false;attributesStripped=$false}})
if($rows.Count -ne 2){throw 'Unexpected carried unsupported-original count'}
Json "$evidence/unsupported-originals-carried.json" ([ordered]@{sourceReport=(Record $prior);noReplayReceipt=$true;onlyHistoricalParseLimitCarried=$true;notNewSelectedUnresolvedObservations=$true;count=2;results=$rows})
Write-Host 'Two unsupported-original parsing limitations carried as UNRESOLVED without replay.'
