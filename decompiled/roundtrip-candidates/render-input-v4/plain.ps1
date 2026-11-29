$ErrorActionPreference='Stop'
. (Join-Path $PSScriptRoot 'common.ps1')
Protect
$prepared=Get-Content -LiteralPath (Join-Path $evidence 'prepared.json') -Raw | ConvertFrom-Json
$sources=@($prepared.selected | ForEach-Object {$_.owner+'.java'})
$manifest=Join-Path $scope 'plain-manifest.json'
if(-not (Test-Path -LiteralPath $manifest)){
 SaveJson $manifest @{schema='original-roundtrip-batch-v1';id='render-input-v4';release=17;sourceRoot='decompiled/roundtrip-candidates/render-input-v4/sources';sources=$sources;classpath=@('lunar-original.jar','decompiled/roundtrip-candidates/hud-editor-v3/dependencies/lombok-1.18.30.jar','decompiled/roundtrip-candidates/hud-editor-v3/dependencies/guava-33.3.1-jre.jar','decompiled/roundtrip-candidates/hud-editor-v3/dependencies/fastutil-8.5.15.jar')}
}
$tool=Join-Path $workspace 'fabric-mod/tools/deobfuscation/OriginalRoundtrip.java'
$out=Join-Path $build 'experiment-01-plain'
$exit=Stage 'experiment-01-plain' $java @('-Xmx768m',$tool,'--workspace-root',$workspace,'--manifest',$manifest,'--output',$out,'--javac',$javac,'--timeout-seconds','90') (@($tool,$manifest,'lunar-original.jar','fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java')+@($prepared.selected | ForEach-Object {$_.selectedSource})+@((Get-Content -LiteralPath $manifest -Raw | ConvertFrom-Json).classpath)) @(0,1)
$report=Get-Content -LiteralPath (Join-Path $out 'report.json') -Raw | ConvertFrom-Json
foreach($name in @('report.json','compile.log','compiler.args','javac-version.log')){if(Test-Path -LiteralPath (Join-Path $out $name)){[IO.File]::Copy((Join-Path $out $name),(Join-Path $evidence "plain-$name"),$false)}}
if(Test-Path -LiteralPath (Join-Path $out 'class-equivalence.json')){SaveStrict (Join-Path $out 'class-equivalence.json') (Join-Path $evidence 'plain-strict.json') (Join-Path $out 'classes')}
Protect
Write-Output ($report | Select-Object status,compile_exit,generated_class_entries | ConvertTo-Json)
