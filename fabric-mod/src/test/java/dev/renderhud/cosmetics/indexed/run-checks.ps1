param(
    [switch]$Oracle,
    [string]$JavaBin = 'C:\Program Files\Eclipse Adoptium\jdk-21.0.11.10-hotspot\bin',
    [string]$SupplementalJar = 'C:\Users\PC\.lunarclient\offline\multiver\lunar.jar'
)
$ErrorActionPreference = 'Stop'
$indexedRoot = (Resolve-Path (Join-Path $PSScriptRoot '../../../../../../../..')).Path
$indexedOut = Join-Path $indexedRoot 'fabric-mod/build/indexed-check/classes'
New-Item -ItemType Directory -Force $indexedOut | Out-Null
$indexedDeps = @(
    'decompiled/roundtrip-candidates/render-math-v11/dependencies/gson-2.11.0.jar',
    'decompiled/roundtrip-candidates/render-math-v11/dependencies/joml-1.10.5.jar',
    'decompiled/roundtrip-candidates/hud-editor-v3/dependencies/guava-33.3.1-jre.jar',
    'decompiled/agent45-wave2/06-hitbox-recovery/dependencies/asm-9.8.jar',
    'decompiled/agent45-wave2/06-hitbox-recovery/dependencies/asm-tree-9.8.jar',
    'decompiled/agent45-wave2/06-hitbox-recovery/dependencies/asm-commons-9.8.jar'
) | ForEach-Object { Join-Path $indexedRoot $_ }
$indexedClasspath = $indexedDeps -join [IO.Path]::PathSeparator
$indexedSources = @(Get-ChildItem (Join-Path $indexedRoot 'fabric-mod/src/main/java/dev/renderhud/cosmetics/indexed') -Filter '*.java' | ForEach-Object FullName)
$indexedSources += @(Get-ChildItem $PSScriptRoot -Filter '*.java' | ForEach-Object FullName)
& (Join-Path $JavaBin 'javac.exe') --release 21 -proc:none -cp $indexedClasspath -d $indexedOut @indexedSources
if ($LASTEXITCODE -ne 0) { throw 'Indexed compilation failed' }
$indexedClasspath = $indexedOut + [IO.Path]::PathSeparator + $indexedClasspath
& (Join-Path $JavaBin 'java.exe') -cp $indexedClasspath dev.renderhud.cosmetics.indexed.IndexedCheck $indexedRoot
if ($LASTEXITCODE -ne 0) { throw 'Indexed corpus checks failed' }
if ($Oracle) {
    & (Join-Path $JavaBin 'java.exe') '-Djoml.useMathFma=false' -cp $indexedClasspath dev.renderhud.cosmetics.indexed.IndexedBytecodeOracle $indexedRoot $SupplementalJar
    if ($LASTEXITCODE -ne 0) { throw 'Indexed bytecode oracle failed' }
}
