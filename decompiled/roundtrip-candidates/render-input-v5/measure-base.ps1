$ErrorActionPreference='Stop'
. (Join-Path $PSScriptRoot 'common.ps1')
Protect
[IO.Directory]::CreateDirectory($tools) | Out-Null
$toolSources=@($oracle,$prune,$namespace,$restorer,$facts,$provenance)
[void](Stage 'offline-tools-compile' $javac (@('-J-Xmx768m','--release','17','-proc:none','-implicit:none','-g:none','-classpath',(@($deps | ForEach-Object {Abs $_}) -join [IO.Path]::PathSeparator),'-d',$tools)+@($toolSources | ForEach-Object {Abs $_})) ($toolSources+$deps))
$inputDir=Join-Path $build 'base-input'
$snapshot=Join-Path $build 'base-input.tsv'
$output=Join-Path $build 'base-pruned'
$report=Join-Path $build 'base-prune-report.json'
[void](Stage 'base-new-snapshot' $java @('-Xmx768m','-classpath',$cp,'PruneDeadFrameLocals','--snapshot','--input',$inputDir,'--report',$snapshot) (@($prune)+(ClassFiles $inputDir)+$deps))
$exitCode=Stage 'base-new-prune' $java @('-Xmx768m','-classpath',$cp,'PruneDeadFrameLocals','--input',$inputDir,'--expect-input',$snapshot,'--source',(Abs $prune),'--encoding','compact','--output',$output,'--report',$report) (@($prune,$snapshot)+(ClassFiles $inputDir)+$deps) @(0,2)
if(Test-Path -LiteralPath $report){[IO.File]::Copy($report,(Join-Path $evidence 'base-prune-report.json'),$false)}
[IO.File]::Copy($snapshot,(Join-Path $evidence 'base-input.tsv'),$false)
if($exitCode -ne 0 -or -not(Test-Path -LiteralPath $output)){throw 'Complete independent base pass rejected; no strict check of partial output permitted'}
CompareScope 'base-pruned' (Abs 'lunar-original.jar') $output
CompareScope 'base-frame-only-gate' $inputDir $output
$gate=Get-Content -LiteralPath (Join-Path $evidence 'base-frame-only-gate-all-differences.json') -Raw | ConvertFrom-Json
foreach($r in $gate.results){foreach($d in $r.allDifferences){if(-not $d.fact.EndsWith('/Code/StackMapTable')){throw "Non-frame change: $($d.fact)"}}}
Protect
Get-Content -LiteralPath (Join-Path $evidence 'base-pruned-strict.json') -Raw | ConvertFrom-Json | Select-Object selected,matched,mismatched,unresolved,original_missing | ConvertTo-Json
