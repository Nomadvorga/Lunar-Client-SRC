$ErrorActionPreference = 'Stop'
$repo = (Resolve-Path (Join-Path $PSScriptRoot '../../..')).Path
$ownerRoot = Join-Path $repo 'decompiled/agent45-wave2/06-hitbox-recovery'
$buildRoot = Join-Path $repo 'fabric-mod/build/agent45-wave2/06-hitbox-recovery'
$member = 'com/moonsworth/lunar/client/util/RHRCHOOIIHCRHHHOIOHIHRIIIOOCHI.class'
$jarPath = Join-Path $repo 'lunar-original.jar'
$jarHash = (Get-FileHash -LiteralPath $jarPath -Algorithm SHA256).Hash.ToLowerInvariant()
if ($jarHash -ne '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441') { throw 'Original JAR hash mismatch' }
$supplierRoot = Join-Path $ownerRoot 'dependencies/h4-builder/classes'
$destination = Join-Path $supplierRoot $member
if (Test-Path -LiteralPath $destination) { throw 'Refuse to overwrite supplement' }
[IO.Directory]::CreateDirectory([IO.Path]::GetDirectoryName($destination)) | Out-Null
$zip = [IO.Compression.ZipFile]::OpenRead($jarPath)
try {
    $matches = @($zip.Entries | Where-Object { $_.FullName -ceq $member })
    if ($matches.Count -ne 1) { throw 'Missing or duplicated supplier member' }
    $stream = $matches[0].Open()
    $buffer = [IO.MemoryStream]::new()
    try { $stream.CopyTo($buffer); [IO.File]::WriteAllBytes($destination, $buffer.ToArray()) }
    finally { $buffer.Dispose(); $stream.Dispose() }
}
finally { $zip.Dispose() }
$supplierHash = (Get-FileHash -LiteralPath $destination -Algorithm SHA256).Hash.ToLowerInvariant()
$manifest = [ordered]@{
    schema = 'task06-single-builder-supplement-v1'
    originalJar = 'lunar-original.jar'
    originalJarSha256 = $jarHash
    member = $member
    supplierSha256 = $supplierHash
    supplierBytes = (Get-Item -LiteralPath $destination).Length
    reason = 'H3 compiler first fatal diagnostic: missing builder interface from the superclass declaration surface.'
    sourceNavigation = 'decompiled/render-complete/readable/com/moonsworth/lunar/client/util/RHRCHOOIIHCRHHHOIOHIHRIIIOOCHI.java:6-7'
    modifiedSupplierBytes = $false
    targetClassesIncluded = $false
    supplierSourcesRebuilt = $false
}
$manifest | ConvertTo-Json -Depth 8 | Set-Content -LiteralPath (Join-Path $ownerRoot 'evidence/h4-supplier.json') -Encoding utf8NoBOM
$source = (Get-Content -Raw (Join-Path $ownerRoot 'evidence/h3-results.json') | ConvertFrom-Json).source.path
$destinationClasses = Join-Path $buildRoot 'h4-builder-supplement/classes'
[IO.Directory]::CreateDirectory($destinationClasses) | Out-Null
$cp = @(
    (Join-Path $ownerRoot 'namespace/supplier-view/view.jar'),
    $supplierRoot,
    (Join-Path $ownerRoot 'dependencies/lombok-1.18.30.jar'),
    (Join-Path $ownerRoot 'dependencies/guava-33.3.1-jre.jar')
) -join [IO.Path]::PathSeparator
$compilerArgs = @('--release','17','-encoding','UTF-8','-g:none','-proc:none','-implicit:none','-Xmaxerrs','200','-sourcepath',(Join-Path $buildRoot 'empty-sourcepath'),'-classpath',$cp,'-d',$destinationClasses,(Join-Path $repo $source))
& node (Join-Path $ownerRoot 'run-tool.cjs') 'javac-h4-builder-supplement' 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/javac.exe' @compilerArgs
$compilerExit = $LASTEXITCODE
$emitted = @(Get-ChildItem -LiteralPath $destinationClasses -Recurse -File -Filter '*.class' | ForEach-Object { [IO.Path]::GetRelativePath($destinationClasses,$_.FullName).Replace('\','/') })
[ordered]@{ schema='task06-builder-supplement-results-v1'; compilerExit=$compilerExit; emitted=$emitted; strictOracle=if($emitted.Count -eq 0){'NOT_RUN_NO_EMITTED_CLASSES'}else{'REQUIRES_FOLLOWUP'}; source=$source; classpath=$cp.Split([IO.Path]::PathSeparator); supplierCount=58 } | ConvertTo-Json -Depth 8 | Set-Content -LiteralPath (Join-Path $ownerRoot 'evidence/h4-results.json') -Encoding utf8NoBOM
Write-Output "h4 compilerExit=$compilerExit emitted=$($emitted.Count)"
