param(
    [string]$Repository = (Resolve-Path (Join-Path $PSScriptRoot '../..')).Path,
    [string]$Java = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe',
    [switch]$SkipDecompile
)
$ErrorActionPreference = 'Stop'
$guiDocs = Join-Path $Repository 'fabric-mod/docs/deobfuscated-modules/native-gui'
$guiGenerated = Join-Path $PSScriptRoot 'generated'
$guiExports = @('--add-exports=java.base/jdk.internal.org.objectweb.asm=ALL-UNNAMED', '--add-exports=java.base/jdk.internal.org.objectweb.asm.commons=ALL-UNNAMED')
& $Java @guiExports (Join-Path $PSScriptRoot 'RecoverNativeGui.java') $Repository
if ($LASTEXITCODE -ne 0) { throw "Evidence extraction failed ($LASTEXITCODE)" }
if ($SkipDecompile) { return }
$guiDecompiler = Join-Path $Repository 'decompiled/tools/vineflower/vineflower-1.12.0.jar'
# Remove only files recorded by our previous export, after checking their hash.
# A manually edited evidence file stops regeneration instead of being overwritten.
$guiOldHashes = Join-Path $guiDocs 'SOURCE-HASHES.tsv'
if (Test-Path $guiOldHashes) {
    $guiPriorSources = Import-Csv -Delimiter "`t" $guiOldHashes
    foreach ($guiPrior in $guiPriorSources) {
        if (!$guiPrior.source_path.StartsWith('source/')) { throw 'Invalid prior source path' }
        $guiPriorFile = Join-Path $guiDocs $guiPrior.source_path
        if ((Test-Path $guiPriorFile) -and (Get-FileHash -Algorithm SHA256 $guiPriorFile).Hash.ToLowerInvariant() -ne $guiPrior.sha256) {
            throw "Evidence was edited; preserve it before regenerating: $guiPriorFile"
        }
    }
    foreach ($guiPrior in $guiPriorSources) {
        $guiPriorFile = Join-Path $guiDocs $guiPrior.source_path
        if (Test-Path $guiPriorFile) { Remove-Item -LiteralPath $guiPriorFile }
    }
}
foreach ($guiVariant in @('original', 'mapped')) {
    $guiDestination = Join-Path $guiDocs "source/$guiVariant"
    New-Item -ItemType Directory -Force -Path $guiDestination | Out-Null
    $guiLog = Join-Path $guiGenerated "$guiVariant-vineflower.log"
    & $Java '-Xmx2G' '-jar' $guiDecompiler '--folder' '-log=WARN' '-thr=4' (Join-Path $guiGenerated "$guiVariant-selected.jar") $guiDestination *> $guiLog
    if ($LASTEXITCODE -ne 0) { throw "Vineflower $guiVariant failed ($LASTEXITCODE), see $guiLog" }
}
$guiJavap = Join-Path (Split-Path $Java) 'javap.exe'
$guiOwners = Import-Csv -Delimiter "`t" (Join-Path $guiDocs 'CLASS-MAPPING.tsv')
foreach ($guiVariant in @('original', 'mapped')) {
    $guiBytecode = Join-Path $guiDocs "bytecode/$guiVariant"
    New-Item -ItemType Directory -Force -Path $guiBytecode | Out-Null
    foreach ($guiOwner in $guiOwners) {
        $guiReadable = $guiOwner.readable_internal_name
        $guiName = if ($guiVariant -eq 'original') { $guiOwner.original_internal_name } else { $guiReadable }
        $guiTarget = Join-Path $guiBytecode ($guiReadable.Replace('recovered/nativegui/', '').Replace('/', '.') + '.javap.txt')
        & $guiJavap '-p' '-s' '-c' '-constants' '-classpath' (Join-Path $guiGenerated "$guiVariant-selected.jar") $guiName.Replace('/', '.') > $guiTarget
        if ($LASTEXITCODE -ne 0) { throw "javap failed for $guiName" }
    }
}
$guiHashes = foreach ($guiSource in Get-ChildItem (Join-Path $guiDocs 'source') -Recurse -File) {
    $guiRelative = [System.IO.Path]::GetRelativePath($guiDocs, $guiSource.FullName).Replace('\', '/')
    "$guiRelative`t$((Get-FileHash -Algorithm SHA256 $guiSource.FullName).Hash.ToLowerInvariant())`t$($guiSource.Length)"
}
@('source_path' + "`tsha256`tbytes") + $guiHashes | Set-Content -Encoding utf8 (Join-Path $guiDocs 'SOURCE-HASHES.tsv')
"Source files hashed: $($guiHashes.Count)"
$guiArtifactHashes = foreach ($guiArtifact in @(
    (Get-Item (Join-Path $PSScriptRoot 'RecoverNativeGui.java')),
    (Get-Item (Join-Path $PSScriptRoot 'Recover.ps1')),
    (Get-Item (Join-Path $PSScriptRoot 'classes.tsv')),
    (Get-Item (Join-Path $PSScriptRoot 'members.tsv')),
    (Get-Item $guiDecompiler)
) + @(Get-ChildItem $guiGenerated -File) + @(Get-ChildItem (Join-Path $guiDocs 'bytecode') -Recurse -File)) {
    $guiRelative = [System.IO.Path]::GetRelativePath($Repository, $guiArtifact.FullName).Replace('\', '/')
    "$guiRelative`t$((Get-FileHash -Algorithm SHA256 $guiArtifact.FullName).Hash.ToLowerInvariant())`t$($guiArtifact.Length)"
}
@('artifact_path' + "`tsha256`tbytes") + $guiArtifactHashes | Set-Content -Encoding utf8 (Join-Path $guiDocs 'ARTIFACT-HASHES.tsv')
