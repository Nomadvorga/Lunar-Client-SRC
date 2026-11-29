$ErrorActionPreference='Stop'
$root=(Resolve-Path (Join-Path $PSScriptRoot '../../..')).Path
$evidence=Join-Path $PSScriptRoot 'evidence/proof-01'
$source=Join-Path $root 'javac.20261129_191744.args'
$dest=Join-Path $evidence 'javac.20261129_191744.args'
$receipt=Join-Path $evidence 'root-crash-diagnostic-preservation.json'
if(Test-Path $receipt){throw 'Already preserved; do not replay.'}
if(-not(Test-Path $source)){throw 'Exact generated root file absent.'}
$before=(Get-FileHash -LiteralPath $source -Algorithm SHA256).Hash.ToLowerInvariant()
if(-not(Test-Path $dest)){[IO.File]::Copy($source,$dest,$false)}
$after=(Get-FileHash -LiteralPath $dest -Algorithm SHA256).Hash.ToLowerInvariant()
if($before -ne $after){throw 'Diagnostic copy hash differs.'}
$text=[IO.File]::ReadAllText($dest)
if($text.Trim().Replace('\\','\') -ne '@D:\projects\Lunar-client-crack\fabric-mod\build\deobfuscation\roundtrip-agent-events-v4\02-adapted-eventbus\compiler.args'){throw 'Diagnostic content not the exact authorized own invocation.'}
Remove-Item -LiteralPath $source
[ordered]@{sourcePath=$source;preservedPath=$dest;sourceSha256=$before;preservedSha256=$after;bytes=(Get-Item $dest).Length;byteIdentical=$true;onlyExactRootFileRemoved=$true;originalRootAbsent=(-not(Test-Path $source));compilerRerun=$false}|ConvertTo-Json|Set-Content -LiteralPath $receipt -Encoding utf8NoBOM
Write-Output "Preserved exact diagnostic, SHA256 $after; removed only its root occurrence."
