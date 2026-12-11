param(
    [switch]$Oracle,
    [string]$JavaBin = 'C:\Program Files\Eclipse Adoptium\jdk-21.0.11.10-hotspot\bin',
    [string]$BridgeRoot = 'C:\Users\PC\.lunarclient\offline\multiver'
)
$ErrorActionPreference = 'Stop'
$rigidRoot = (Resolve-Path (Join-Path $PSScriptRoot '../../../../../../../..')).Path
$rigidOut = Join-Path $rigidRoot 'fabric-mod/build/rigid-check/classes'
New-Item -ItemType Directory -Force $rigidOut | Out-Null
$rigidDeps = @(
    'decompiled/roundtrip-candidates/render-math-v11/dependencies/gson-2.11.0.jar',
    'decompiled/roundtrip-candidates/render-math-v11/dependencies/joml-1.10.5.jar',
    'decompiled/agent45-wave2/06-hitbox-recovery/dependencies/asm-9.8.jar',
    'decompiled/agent45-wave2/06-hitbox-recovery/dependencies/asm-tree-9.8.jar',
    'decompiled/agent45-wave2/06-hitbox-recovery/dependencies/asm-commons-9.8.jar'
) | ForEach-Object { Join-Path $rigidRoot $_ }
$rigidClasspath = $rigidDeps -join [IO.Path]::PathSeparator
$rigidSources = @(Get-ChildItem (Join-Path $rigidRoot 'fabric-mod/src/main/java/dev/renderhud/cosmetics/rigid') -Filter '*.java' | ForEach-Object FullName)
$rigidSources += @(Get-ChildItem $PSScriptRoot -Filter '*.java' | ForEach-Object FullName)
& (Join-Path $JavaBin 'javac.exe') --release 21 -proc:none -cp $rigidClasspath -d $rigidOut @rigidSources
if ($LASTEXITCODE -ne 0) { throw 'Rigid compilation failed' }
$rigidClasspath = $rigidOut + [IO.Path]::PathSeparator + $rigidClasspath
& (Join-Path $JavaBin 'java.exe') -cp $rigidClasspath dev.renderhud.cosmetics.rigid.RigidCheck $rigidRoot
if ($LASTEXITCODE -ne 0) { throw 'Rigid API checks failed' }
if ($Oracle) {
    & (Join-Path $JavaBin 'java.exe') '-Djoml.useMathFma=false' -cp $rigidClasspath dev.renderhud.cosmetics.rigid.OriginalRigidOracle $rigidRoot $BridgeRoot
    if ($LASTEXITCODE -ne 0) { throw 'Rigid bytecode oracle failed' }
}
