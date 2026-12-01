$ErrorActionPreference = 'Stop'
$root = (Resolve-Path (Join-Path $PSScriptRoot '..\..\..')).Path
$java = 'C:\Program Files\Eclipse Adoptium\jdk-21.0.11.10-hotspot\bin\java.exe'
$javac = 'C:\Program Files\Eclipse Adoptium\jdk-17.0.19.10-hotspot\bin\javac.exe'
$manifest = Join-Path $PSScriptRoot 'batch.json'
$output = Join-Path $root 'fabric-mod\build\agent45-wave3\21-texture-image-batch\current'
$tool = Join-Path $root 'fabric-mod\tools\deobfuscation\OriginalRoundtrip.java'
$log = Join-Path $PSScriptRoot 'evidence\run-current.log'
& $java -Xmx768m $tool --workspace-root $root --manifest $manifest --output $output --javac $javac --timeout-seconds 300 *>&1 | Tee-Object -FilePath $log
exit $LASTEXITCODE
