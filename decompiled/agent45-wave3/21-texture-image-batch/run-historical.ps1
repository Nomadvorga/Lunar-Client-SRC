$ErrorActionPreference = 'Stop'
$root = (Resolve-Path (Join-Path $PSScriptRoot '..\..\..')).Path
$java = 'C:\Program Files\Eclipse Adoptium\jdk-21.0.11.10-hotspot\bin\java.exe'
$javac = 'C:\Program Files\Eclipse Adoptium\jdk-21.0.11.10-hotspot\bin\javac.exe'
$current = Join-Path $root 'fabric-mod\build\agent45-wave3\21-texture-image-batch\current'
$tools = Join-Path $PSScriptRoot 'evidence\historical-tools'
$classes = Join-Path $tools 'classes'
$strict = Join-Path $PSScriptRoot 'evidence\historical-strict.json'
$log = Join-Path $PSScriptRoot 'evidence\run-historical.log'
New-Item -ItemType Directory -Force -Path $classes | Out-Null
& $javac -proc:none -implicit:none -encoding UTF-8 -g:none -d $classes (Join-Path $tools 'RecoveredClassVerifier.java') *> (Join-Path $PSScriptRoot 'evidence\historical-verifier-compile.log')
$compileExit = $LASTEXITCODE
if ($compileExit -ne 0) { @{ status='HISTORICAL_VERIFIER_COMPILE_FAILED'; compile_exit=$compileExit } | ConvertTo-Json | Set-Content -Encoding utf8 $log; exit $compileExit }
& $java -Xmx768m -cp $classes RecoveredClassVerifier --original (Join-Path $root 'lunar-original.jar') --recompiled (Join-Path $current 'classes') --output $strict *> $log
$exit = $LASTEXITCODE
Get-Content $strict | Add-Content -Encoding utf8 $log
exit $exit
