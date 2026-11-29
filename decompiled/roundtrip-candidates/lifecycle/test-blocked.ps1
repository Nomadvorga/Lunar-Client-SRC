$ErrorActionPreference = 'Stop'
$workspace = [IO.Path]::GetFullPath((Join-Path $PSScriptRoot '..\..\..'))
Set-Location -LiteralPath $workspace
$output = 'fabric-mod/build/deobfuscation/roundtrip-agent-lifecycle'
$javac = 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javac.exe'
$manifestPath = 'decompiled/roundtrip-candidates/lifecycle/blocked-batch.json'
$manifest = Get-Content -LiteralPath $manifestPath -Raw | ConvertFrom-Json
New-Item -ItemType Directory -Path ($output + '/blocked-batch-classes'),($output + '/empty-sourcepath') -Force | Out-Null
$sources = @($manifest.sources | ForEach-Object { $manifest.sourceRoot + '/' + $_ })
$compileArgs = @('-J-Xmx768m', '--release', [string]$manifest.release, '-encoding', 'UTF-8', '-proc:none', '-implicit:none', '-sourcepath', ($output + '/empty-sourcepath'), '-classpath', ($manifest.classpath -join ';'), '-d', ($output + '/blocked-batch-classes'), '-Xmaxerrs', '200') + $sources
& $javac @compileArgs 2>&1 | Out-File -LiteralPath ($output + '/blocked-batch-compile.log') -Encoding utf8
$compileExit = $LASTEXITCODE
$quotedCompileArguments = @($compileArgs | ForEach-Object { "'" + $_.Replace("'", "''") + "'" })
$result = [ordered]@{
    manifest = $manifestPath
    command = '& "' + $javac + '" ' + ($quotedCompileArguments -join ' ')
    exitCode = $compileExit
    generatedClassEntries = @(Get-ChildItem -LiteralPath ($output + '/blocked-batch-classes') -Filter '*.class' -Recurse | ForEach-Object { [IO.Path]::GetRelativePath((Join-Path $workspace ($output + '/blocked-batch-classes')), $_.FullName).Replace('\','/') })
    diagnostics = @(Get-Content -LiteralPath ($output + '/blocked-batch-compile.log') | Where-Object { $_ -match ': error:|^error:|^\s+(symbol|location):|^\d+ errors?$|^only showing the first' })
    limitations = @('Real failing original-name batch; no classes or equivalence claimed for these three candidates.')
}
New-Item -ItemType Directory -Path (Join-Path $PSScriptRoot 'evidence') -Force | Out-Null
$result | ConvertTo-Json -Depth 10 | Set-Content -LiteralPath (Join-Path $PSScriptRoot 'evidence/blocked-batch-result.json') -Encoding utf8
Write-Output ('Blocked batch javac exit: ' + $compileExit)
Get-Content -LiteralPath ($output + '/blocked-batch-compile.log') | Select-Object -Last 2
