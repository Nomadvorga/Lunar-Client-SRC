param([string]$GsonJar, [string]$OutputDirectory, [string]$RunTag = 'helpers-queues-20261210-r1')
$ErrorActionPreference = 'Stop'
$repo = [IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../..'))
if ($RunTag -notmatch '^[a-z0-9][a-z0-9-]{0,79}$') { throw 'Invalid run tag.' }
$runDirectory = Join-Path $repo ('docs/cosmetics/runs/' + $RunTag)
if (Test-Path -LiteralPath $runDirectory) { throw ('Run tag already exists; preserve it and select a new tag: ' + $RunTag) }
$baselinePath = Join-Path $repo 'docs/cosmetics/baselines/before-helper-resource-recovery/RUNTIME-CORPUS-COVERAGE.json'
$baselineHash = (Get-FileHash -LiteralPath $baselinePath -Algorithm SHA256).Hash.ToLowerInvariant()
if ($baselineHash -ne '6bf1a960cec5acf59b6985e2df39381554ef81d76ee093ea8e78f32a7363947b') { throw 'Preserved baseline hash mismatch.' }
if (!$GsonJar) {
    $GsonJar = Get-ChildItem (Join-Path $repo 'fabric-mod/.gradle-user/caches/modules-2/files-2.1/com.google.code.gson/gson') -Filter '*.jar' -Recurse |
        Sort-Object FullName -Descending | Select-Object -First 1 -ExpandProperty FullName
}
if (!$GsonJar -or !(Test-Path -LiteralPath $GsonJar)) { throw 'Pass -GsonJar with an existing Gson jar.' }
if (!$OutputDirectory) { $OutputDirectory = Join-Path $env:LOCALAPPDATA ('Temp/opencode/runtime-corpus-' + [guid]::NewGuid().ToString('N')) }
New-Item -ItemType Directory -Path $OutputDirectory -Force | Out-Null
$sources = @(Get-ChildItem (Join-Path $repo 'fabric-mod/src/main/java/dev/renderhud/cosmetics/model') -Filter '*.java' | Select-Object -ExpandProperty FullName)
$catalog = Join-Path $repo 'fabric-mod/src/main/java/dev/renderhud/cosmetics/catalog/CosmeticCatalog.java'
$check = Join-Path $repo 'fabric-mod/src/test/java/dev/renderhud/cosmetics/model/RuntimeCorpusCoverage.java'
$receiptSources = @($sources) + @($catalog, $check, $PSCommandPath,
    (Join-Path $PSScriptRoot 'Verify-RuntimeCorpus.cjs'), (Join-Path $PSScriptRoot 'Build-RuntimeEvidence.ps1'))
$sourceSnapshot = @($receiptSources | ForEach-Object {
    [ordered]@{path=[IO.Path]::GetRelativePath($repo, $_).Replace('\','/'); sha256=(Get-FileHash -LiteralPath $_ -Algorithm SHA256).Hash.ToLowerInvariant()}
})
$catalogPath = Join-Path $repo 'fabric-mod/src/main/resources/assets/renderhud/cosmetics/catalog.json'
$catalogHash = (Get-FileHash -LiteralPath $catalogPath -Algorithm SHA256).Hash.ToLowerInvariant()
& javac --release 21 -encoding UTF-8 -cp $GsonJar -d $OutputDirectory @sources $catalog $check
if ($LASTEXITCODE -ne 0) { throw 'Standalone corpus compilation failed.' }
$resources = Join-Path $repo 'fabric-mod/src/main/resources'
New-Item -ItemType Directory -Path $runDirectory | Out-Null
$output = Join-Path $runDirectory 'RUNTIME-CORPUS-COVERAGE.json'
$startedAt = [DateTimeOffset]::UtcNow.ToString('o')
& java -Xmx1500m -cp ($OutputDirectory + [IO.Path]::PathSeparator + $GsonJar + [IO.Path]::PathSeparator + $resources) dev.renderhud.cosmetics.model.RuntimeCorpusCoverage $output $RunTag
if ($LASTEXITCODE -ne 0) { throw 'Runtime corpus audit failed.' }
foreach ($source in $sourceSnapshot) {
    $after = (Get-FileHash -LiteralPath (Join-Path $repo $source.path) -Algorithm SHA256).Hash.ToLowerInvariant()
    if ($after -ne $source.sha256) { throw ('Source changed during audit; report must be regenerated: ' + $source.path) }
}
if ((Get-FileHash -LiteralPath $catalogPath -Algorithm SHA256).Hash.ToLowerInvariant() -ne $catalogHash) { throw 'Catalog changed during audit.' }
[ordered]@{
    scope='all-catalog-runtime-corpus'; runTag=$RunTag; startedAt=$startedAt; completedAt=[DateTimeOffset]::UtcNow.ToString('o')
    report=[IO.Path]::GetRelativePath($repo, $output).Replace('\','/'); baselineSha256=$baselineHash
    javaRuntime=@(& java --version); javac=@(& javac --version)
    reportSha256=(Get-FileHash -LiteralPath $output -Algorithm SHA256).Hash.ToLowerInvariant()
    catalogSha256=$catalogHash
    gsonSha256=(Get-FileHash -LiteralPath $GsonJar -Algorithm SHA256).Hash.ToLowerInvariant()
    evidenceManifestSha256=(Get-FileHash -LiteralPath (Join-Path $repo 'docs/cosmetics/runtime-source-manifest.json') -Algorithm SHA256).Hash.ToLowerInvariant()
    sourcesUnchangedDuringAudit=$true; sources=$sourceSnapshot
} | ConvertTo-Json -Depth 6 | Set-Content -LiteralPath (Join-Path $runDirectory 'runtime-corpus-check.json') -Encoding utf8
Copy-Item -LiteralPath $output -Destination (Join-Path $repo 'docs/cosmetics/RUNTIME-CORPUS-COVERAGE.json')
Copy-Item -LiteralPath (Join-Path $runDirectory 'runtime-corpus-check.json') -Destination (Join-Path $repo 'docs/cosmetics/runtime-corpus-check.json')
Copy-Item -LiteralPath (Join-Path $repo 'docs/cosmetics/runtime-source-manifest.json') -Destination $runDirectory
