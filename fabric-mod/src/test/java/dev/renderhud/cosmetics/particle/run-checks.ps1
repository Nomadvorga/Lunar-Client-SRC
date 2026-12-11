param([switch]$Oracle, [switch]$OracleOnly, [switch]$ContextsOnly, [string]$JavaBin = 'C:\Program Files\Eclipse Adoptium\jdk-21.0.11.10-hotspot\bin',
      [string]$ModernJar = 'C:\Users\PC\.lunarclient\offline\multiver\modern-0.1.0-SNAPSHOT-all-nomappings.jar')
$ErrorActionPreference = 'Stop'
$particleRoot = (Resolve-Path (Join-Path $PSScriptRoot '../../../../../../../..')).Path
$particleOut = Join-Path $particleRoot 'fabric-mod/build/particle-check/classes'
New-Item -ItemType Directory -Force $particleOut | Out-Null
$particleDeps = @(
    'decompiled/roundtrip-candidates/render-math-v11/dependencies/gson-2.11.0.jar',
    'decompiled/agent45-wave2/06-hitbox-recovery/dependencies/guava-33.3.1-jre.jar',
    'decompiled/agent45-wave2/06-hitbox-recovery/dependencies/asm-9.8.jar',
    'decompiled/roundtrip-candidates/render-math-v7/dependencies/vecmath-exact.jar'
) | ForEach-Object { Join-Path $particleRoot $_ }
$particleClasspath = $particleDeps -join [IO.Path]::PathSeparator
$particleSources = @(Get-ChildItem (Join-Path $particleRoot 'fabric-mod/src/main/java/dev/renderhud/cosmetics/particle') -Filter '*.java' | ForEach-Object FullName)
$particleSources += @(Get-ChildItem $PSScriptRoot -Filter '*.java' | ForEach-Object FullName)
& (Join-Path $JavaBin 'javac.exe') -encoding UTF-8 -cp $particleClasspath -d $particleOut @particleSources
if ($LASTEXITCODE -ne 0) { throw 'Particle compilation failed' }
$particleRunClasspath = $particleOut + [IO.Path]::PathSeparator + $particleClasspath
if (!$OracleOnly -and !$ContextsOnly) {
    & (Join-Path $JavaBin 'java.exe') -ea -cp $particleRunClasspath dev.renderhud.cosmetics.particle.ParticleCheck $particleRoot
    if ($LASTEXITCODE -ne 0) { throw 'Particle checks failed' }
}
if ($Oracle -or $OracleOnly -or $ContextsOnly) {
    $particleOracleArgs = @($particleRoot, $ModernJar)
    if ($ContextsOnly) { $particleOracleArgs += 'contexts' }
    & (Join-Path $JavaBin 'java.exe') -ea -cp $particleRunClasspath dev.renderhud.cosmetics.particle.OriginalParticleOracleCheck @particleOracleArgs
    if ($LASTEXITCODE -ne 0) { throw 'Particle bytecode oracle failed' }
}
