$ErrorActionPreference = 'Stop'
Set-StrictMode -Version Latest
$Root = [IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../..'))
Set-Location $Root
$Own = 'decompiled/roundtrip-candidates/apollo-options-v5'
$FinalManifest = 'fabric-mod/tools/deobfuscation/roundtrip-batches/apollo-options-v5.json'
if (Test-Path $FinalManifest) { throw 'Registered manifest already exists; no overwrite.' }
$Selection = Get-Content "$Own/selection.json" -Raw | ConvertFrom-Json
$Strict = Get-Content "$Own/evidence/trials/raw-support/strict.compact.json" -Raw | ConvertFrom-Json
$Trial = Get-Content "$Own/evidence/trials/raw-support/trial.json" -Raw | ConvertFrom-Json
if (-not $Trial.closure_matches -or $Trial.compile_exit -ne 0 -or @($Strict.errors).Count -ne 0) { throw 'Exploratory closure was incomplete or erroneous' }
$Passing = @()
$Excluded = @()
foreach ($Source in $Selection.sources) {
    $Rows = @($Strict.results | Where-Object {$Source.original_entries -ccontains $_.entry})
    $WholeSourceMatches = ($Rows.Count -eq @($Source.original_entries).Count -and @($Rows | Where-Object {$_.status -cne 'MATCH'}).Count -eq 0)
    if ($WholeSourceMatches) { $Passing += $Source.source } else { $Excluded += [ordered]@{source=$Source.source;original_entries=$Source.original_entries;results=$Rows} }
}
if ($Passing.Count -ne 30 -or $Excluded.Count -ne 1) { throw 'Unexpected supported subset; inspect rather than guessing.' }
$Manifest = [ordered]@{schema='original-roundtrip-batch-v1';id='apollo-options-v5';release=8;sourceRoot="$Own/sources";sources=$Passing;classpath=@('lunar-original.jar','decompiled/roundtrip-candidates/events/dependencies/lombok-1.18.30.jar')}
$Manifest | ConvertTo-Json -Depth 100 | Set-Content -LiteralPath $FinalManifest -Encoding utf8NoBOM
[ordered]@{schema='apollo-options-v5-registration-basis-v1';complete_matching_source_units=$Passing.Count;complete_matching_entries=@($Selection.sources | Where-Object {$Passing -ccontains $_.source} | ForEach-Object {$_.original_entries});ordinary=$true;candidate_only_adaptations=@();excluded=$Excluded;annotation_removed=$false;partial_nested_acceptance=$false;passing_manifest=$FinalManifest;passing_manifest_sha256=(Get-FileHash $FinalManifest -Algorithm SHA256).Hash.ToLowerInvariant();basis_report="$Own/evidence/trials/raw-support/strict.compact.json";basis_report_sha256=(Get-FileHash "$Own/evidence/trials/raw-support/strict.compact.json" -Algorithm SHA256).Hash.ToLowerInvariant()} | ConvertTo-Json -Depth 100 | Set-Content "$Own/evidence/registration-basis.json" -Encoding utf8NoBOM
Write-Output "Registered $($Passing.Count) entire matching source units; one failed source remains excluded."
