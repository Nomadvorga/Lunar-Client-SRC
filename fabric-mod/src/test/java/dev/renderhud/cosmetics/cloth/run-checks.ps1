param([switch]$Oracle, [string]$JavaBin = 'C:\Program Files\Eclipse Adoptium\jdk-21.0.11.10-hotspot\bin')
$ErrorActionPreference = 'Stop'
$clothRoot = (Resolve-Path (Join-Path $PSScriptRoot '../../../../../../../..')).Path
$clothJava = $JavaBin
$clothOut = Join-Path $clothRoot 'fabric-mod/build/cloth-check/classes'
New-Item -ItemType Directory -Force $clothOut | Out-Null
$clothDeps = @(
    'decompiled/roundtrip-candidates/render-math-v11/dependencies/gson-2.11.0.jar',
    'decompiled/roundtrip-candidates/render-math-v11-retry/dependencies/joml-1.10.5.jar',
    'decompiled/agent45-wave2/06-hitbox-recovery/dependencies/guava-33.3.1-jre.jar',
    'decompiled/agent45-wave2/06-hitbox-recovery/dependencies/asm-9.8.jar'
) | ForEach-Object { Join-Path $clothRoot $_ }
$clothClasspath = $clothDeps -join [IO.Path]::PathSeparator
$clothSources = @(Get-ChildItem (Join-Path $clothRoot 'fabric-mod/src/main/java/dev/renderhud/cosmetics/cloth') -Filter '*.java' | ForEach-Object FullName)
$clothSources += @(Get-ChildItem $PSScriptRoot -Filter '*.java' | ForEach-Object FullName)
& (Join-Path $clothJava 'javac.exe') --release 21 -proc:none -cp $clothClasspath -d $clothOut @clothSources
if ($LASTEXITCODE -ne 0) { throw 'Cloth compilation failed' }
$clothClasspath = $clothOut + [IO.Path]::PathSeparator + $clothClasspath
& (Join-Path $clothJava 'java.exe') -cp $clothClasspath dev.renderhud.cosmetics.cloth.ClothCloakCheck $clothRoot
if ($LASTEXITCODE -ne 0) { throw 'Cloth API checks failed' }
if ($Oracle) {
    & (Join-Path $clothJava 'java.exe') '-Djoml.useMathFma=false' -cp $clothClasspath dev.renderhud.cosmetics.cloth.OriginalClothOracleCheck (Join-Path $clothRoot 'lunar-original.jar')
    if ($LASTEXITCODE -ne 0) { throw 'Original bytecode oracle failed' }
    & (Join-Path $clothJava 'java.exe') -cp $clothClasspath dev.renderhud.cosmetics.cloth.OriginalClothEvidence (Join-Path $clothRoot 'lunar-original.jar') (Join-Path $clothRoot 'fabric-mod/build/cloth-check/original-bytecode-evidence.json')
    if ($LASTEXITCODE -ne 0) { throw 'Original cloth evidence scan failed' }
}
