$ErrorActionPreference = 'Stop'
$workspace = [IO.Path]::GetFullPath((Join-Path $PSScriptRoot '..\..\..'))
Set-Location -LiteralPath $workspace
$outputRelative = 'fabric-mod/build/deobfuscation/roundtrip-agent-lifecycle'
$output = Join-Path $workspace $outputRelative
$jdk = 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot'
$javac = Join-Path $jdk 'bin/javac.exe'
$javap = Join-Path $jdk 'bin/javap.exe'
New-Item -ItemType Directory -Path $output -Force | Out-Null
New-Item -ItemType Directory -Path (Join-Path $output 'empty-sourcepath') -Force | Out-Null
$prefix = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/'
$selected = @(
    @{ alias = 'ModuleLifecycleStage'; relative = $prefix + 'COOCOOOHIOOOOCHRIRIRORHOHIOCHR.java' },
    @{ alias = 'NativeModuleContract'; relative = $prefix + 'CRRRHIIOROHIIOHRHHHRHOHIHCROHC.java' },
    @{ alias = 'ModuleSubscriptionScope'; relative = $prefix + 'CRRRHIIOROHIIOHRHHHRHOHIHCROHC/OHICCRROROHOORIOHHOIHIHHIRCOHC.java' },
    @{ alias = 'NativeModuleBase'; relative = $prefix + 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java' }
)
$results = foreach ($selection in $selected) {
    $original = 'decompiled/render-complete/raw/' + $selection.relative
    $candidate = 'decompiled/roundtrip-candidates/lifecycle/sources/' + $selection.relative
    New-Item -ItemType Directory -Path (Split-Path -Parent $candidate) -Force | Out-Null
    if (-not (Test-Path -LiteralPath $candidate)) {
        [IO.File]::Copy((Join-Path $workspace $original), (Join-Path $workspace $candidate))
    }
    $classOutput = $outputRelative + '/probe-' + $selection.alias
    New-Item -ItemType Directory -Path $classOutput -Force | Out-Null
    $probeSource = $(if ($selection.alias -eq 'ModuleSubscriptionScope') { $original } else { $candidate })
    $arguments = @('-J-Xmx768m', '--release', '17', '-encoding', 'UTF-8', '-proc:none', '-implicit:none', '-sourcepath', ($outputRelative + '/empty-sourcepath'), '-classpath', 'lunar-original.jar', '-d', $classOutput, '-Xmaxerrs', '100', $probeSource)
    $logRelative = $outputRelative + '/compile-' + $selection.alias + '.log'
    & $javac @arguments 2>&1 | Out-File -LiteralPath $logRelative -Encoding utf8
    $exitCode = $LASTEXITCODE
    $className = ($selection.relative -replace '\.java$', '') -replace '/', '.'
    $originalArguments = @('-J-Xmx768m', '-classpath', 'lunar-original.jar', '-p', '-c', '-s', $className)
    $originalLog = $outputRelative + '/original-' + $selection.alias + '.javap.txt'
    & $javap @originalArguments 2>&1 | Out-File -LiteralPath $originalLog -Encoding utf8
    $javapExit = $LASTEXITCODE
    $generated = @(Get-ChildItem -LiteralPath $classOutput -Filter '*.class' -Recurse | ForEach-Object { [IO.Path]::GetRelativePath((Join-Path $workspace $classOutput), $_.FullName).Replace('\', '/') })
    [pscustomobject]@{
        alias = $selection.alias
        originalSource = $original
        originalSourceSha256 = (Get-FileHash -LiteralPath $original -Algorithm SHA256).Hash.ToLowerInvariant()
        candidateSource = $candidate
        candidateSourceSha256 = (Get-FileHash -LiteralPath $candidate -Algorithm SHA256).Hash.ToLowerInvariant()
        compiledSource = $probeSource
        compiledSourceSha256 = (Get-FileHash -LiteralPath $probeSource -Algorithm SHA256).Hash.ToLowerInvariant()
        command = '& "' + $javac + '" ' + ($arguments -join ' ')
        exitCode = $exitCode
        diagnostics = $logRelative
        generatedClassEntries = $generated
        originalJavapCommand = '& "' + $javap + '" ' + ($originalArguments -join ' ')
        originalJavapExitCode = $javapExit
        originalJavap = $originalLog
    }
}
[pscustomobject]@{
    schema = 'lifecycle-compilation-probes-v1'
    release = 17
    classpath = @('lunar-original.jar')
    compiler = $javac
    results = @($results)
} | ConvertTo-Json -Depth 8 | Set-Content -LiteralPath (Join-Path $output 'compile-probes.json') -Encoding utf8
$results | Select-Object alias,exitCode,generatedClassEntries | Format-Table -AutoSize
$scopeSource = 'decompiled/roundtrip-candidates/lifecycle/sources/' + $prefix + 'CRRRHIIOROHIIOHRHHHRHOHIHCROHC/OHICCRROROHOORIOHHOIHIHHIRCOHC.java'
$scopeOutput = $outputRelative + '/probe-ModuleSubscriptionScope-repaired'
New-Item -ItemType Directory -Path $scopeOutput -Force | Out-Null
$scopeArguments = @('-J-Xmx768m', '--release', '17', '-encoding', 'UTF-8', '-proc:none', '-implicit:none', '-sourcepath', ($outputRelative + '/empty-sourcepath'), '-classpath', 'lunar-original.jar', '-d', $scopeOutput, '-Xmaxerrs', '100', $scopeSource)
& $javac @scopeArguments 2>&1 | Out-File -LiteralPath ($outputRelative + '/compile-ModuleSubscriptionScope-repaired.log') -Encoding utf8
$scopeExit = $LASTEXITCODE
[ordered]@{
    command = '& "' + $javac + '" ' + ($scopeArguments -join ' ')
    exitCode = $scopeExit
    source = $scopeSource
    sha256 = (Get-FileHash -LiteralPath $scopeSource -Algorithm SHA256).Hash.ToLowerInvariant()
    generatedClasses = @(Get-ChildItem -LiteralPath $scopeOutput -Filter '*.class' -Recurse | ForEach-Object { [IO.Path]::GetRelativePath((Join-Path $workspace $scopeOutput), $_.FullName).Replace('\','/') })
    diagnostics = $outputRelative + '/compile-ModuleSubscriptionScope-repaired.log'
} | ConvertTo-Json -Depth 6 | Set-Content -LiteralPath (Join-Path $output 'repaired-scope-result.json') -Encoding utf8
Write-Output ('Current ModuleSubscriptionScope candidate javac exit: ' + $scopeExit)
