$ErrorActionPreference = 'Stop'
$workspace = [IO.Path]::GetFullPath((Join-Path $PSScriptRoot '..\..\..'))
Set-Location -LiteralPath $workspace
$output = 'fabric-mod/build/deobfuscation/roundtrip-agent-lifecycle'
$jdk = 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot'
$javac = Join-Path $jdk 'bin/javac.exe'
$java = Join-Path $jdk 'bin/java.exe'
$manifestPath = 'fabric-mod/tools/deobfuscation/roundtrip-batches/lifecycle.json'
$manifest = Get-Content -LiteralPath $manifestPath -Raw | ConvertFrom-Json
New-Item -ItemType Directory -Path ($output + '/classes'),($output + '/verifier-tool'),($output + '/empty-sourcepath') -Force | Out-Null
$sources = @($manifest.sources | ForEach-Object { $manifest.sourceRoot + '/' + $_ })
$compileArgs = @('-J-Xmx768m', '--release', [string]$manifest.release, '-encoding', 'UTF-8', '-proc:none', '-implicit:none', '-sourcepath', ($output + '/empty-sourcepath'), '-classpath', ($manifest.classpath -join ';'), '-d', ($output + '/classes')) + $sources
& $javac @compileArgs 2>&1 | Out-File -LiteralPath ($output + '/selected-compile.log') -Encoding utf8
$compileExit = $LASTEXITCODE
if ($compileExit -ne 0) { throw "Selected compilation failed: $compileExit" }
$toolCompileArgs = @('-J-Xmx768m', '--release', '17', '-proc:none', '-implicit:none', '-sourcepath', ($output + '/empty-sourcepath'), '-d', ($output + '/verifier-tool'), 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java')
& $javac @toolCompileArgs 2>&1 | Out-File -LiteralPath ($output + '/verifier-compile.log') -Encoding utf8
$toolCompileExit = $LASTEXITCODE
if ($toolCompileExit -ne 0) { throw "Existing verifier compilation failed: $toolCompileExit" }
$verifyArgs = @('-Xmx768m', '-classpath', ($output + '/verifier-tool'), 'RecoveredClassVerifier', '--original', 'lunar-original.jar', '--recompiled', ($output + '/classes'), '--output', ($output + '/selected-equivalence.json'))
& $java @verifyArgs 2>&1 | Out-File -LiteralPath ($output + '/selected-verifier.log') -Encoding utf8
$verifyExit = $LASTEXITCODE
$result = [pscustomobject]@{
    manifest = $manifestPath
    compileCommand = '& "' + $javac + '" ' + ($compileArgs -join ' ')
    compileExitCode = $compileExit
    verifierCompileCommand = '& "' + $javac + '" ' + ($toolCompileArgs -join ' ')
    verifierCompileExitCode = $toolCompileExit
    verifierCommand = '& "' + $java + '" ' + ($verifyArgs -join ' ')
    verifierExitCode = $verifyExit
}
$result | ConvertTo-Json -Depth 5 | Set-Content -LiteralPath ($output + '/selected-commands.json') -Encoding utf8
$result | Format-List
Get-Content -LiteralPath ($output + '/selected-verifier.log')
