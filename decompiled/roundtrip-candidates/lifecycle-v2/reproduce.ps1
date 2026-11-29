param(
    [ValidatePattern('^[a-z0-9-]+$')]
    [string]$RunLabel = ('reproduce-' + (Get-Date -Format 'yyyyMMdd-HHmmss') + '-' + [Guid]::NewGuid().ToString('N').Substring(0,8))
)
$ErrorActionPreference = 'Stop'
$PSNativeCommandUseErrorActionPreference = $false
$workspace = [IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../..'))
Set-Location -LiteralPath $workspace
$java21 = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe'
$javac21 = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/javac.exe'
$javac17 = 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javac.exe'
$runRoot = 'fabric-mod/build/deobfuscation/roundtrip-agent-lifecycle-v2/' + $RunLabel
if (Test-Path -LiteralPath $runRoot) { throw 'Output must be fresh: choose another RunLabel.' }
$runner = $runRoot + '/runner-classes'
New-Item -ItemType Directory -Path $runner -Force | Out-Null
& $javac21 -J-Xmx768m -proc:none -implicit:none -encoding UTF-8 -d $runner fabric-mod/tools/deobfuscation/OriginalRoundtrip.java *> ($runRoot + '/runner-compile.log')
if ($LASTEXITCODE -ne 0) { throw ('Runner compilation failed: ' + $runRoot + '/runner-compile.log') }
& $java21 -Xmx768m -cp $runner OriginalRoundtrip --workspace-root $workspace --manifest fabric-mod/tools/deobfuscation/roundtrip-batches/lifecycle-v2.json --output ($runRoot + '/selected') --javac $javac17 --timeout-seconds 180 *> ($runRoot + '/launcher.log')
$runnerExit = $LASTEXITCODE
Get-Content -LiteralPath ($runRoot + '/selected/report.json') -Raw
if ($runnerExit -ne 0) { throw ('OriginalRoundtrip failed, exit ' + $runnerExit + '; see ' + $runRoot) }
