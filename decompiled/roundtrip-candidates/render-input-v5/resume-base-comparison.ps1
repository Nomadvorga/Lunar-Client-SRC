$ErrorActionPreference='Stop'
. (Join-Path $PSScriptRoot 'common.ps1')
$receipt=Get-Content -LiteralPath (Join-Path $evidence 'base-new-prune-result.json') -Raw | ConvertFrom-Json
$audit=Get-Content -LiteralPath (Join-Path $evidence 'base-prune-report.json') -Raw | ConvertFrom-Json
$inputDir=Join-Path $build 'base-input'
$output=Join-Path $build 'base-pruned'
$files=ClassFiles $output
if($receipt.exitCode -ne 0 -or $files.Count -ne 1 -or @($audit.classes).Count -ne 1 -or (Hash $files[0]) -cne $audit.classes[0].output_sha256){throw 'No complete successful base output to resume'}
CompareScope 'base-pruned' (Abs 'lunar-original.jar') $output
CompareScope 'base-frame-only-gate' $inputDir $output
$gate=Get-Content -LiteralPath (Join-Path $evidence 'base-frame-only-gate-all-differences.json') -Raw | ConvertFrom-Json
foreach($r in $gate.results){foreach($d in $r.allDifferences){if(-not $d.fact.EndsWith('/Code/StackMapTable')){throw "Non-frame change: $($d.fact)"}}}
Protect
Get-Content -LiteralPath (Join-Path $evidence 'base-pruned-strict.json') -Raw | ConvertFrom-Json | Select-Object selected,matched,mismatched,unresolved,original_missing | ConvertTo-Json
