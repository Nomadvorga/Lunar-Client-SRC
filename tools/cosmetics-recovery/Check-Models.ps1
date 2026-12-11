param([string]$GsonJar, [string]$OutputDirectory, [switch]$ActualAssets)
$ErrorActionPreference = 'Stop'
$repo = [IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../..'))
if (!$GsonJar) {
    $GsonJar = Get-ChildItem (Join-Path $repo 'fabric-mod/.gradle-user/caches/modules-2/files-2.1/com.google.code.gson/gson') -Filter '*.jar' -Recurse |
        Sort-Object FullName -Descending | Select-Object -First 1 -ExpandProperty FullName
}
if (!$GsonJar -or !(Test-Path -LiteralPath $GsonJar)) { throw 'Pass -GsonJar with an existing Gson 2.10+ jar.' }
if (!$OutputDirectory) { $OutputDirectory = Join-Path $env:LOCALAPPDATA ('Temp/opencode/cosmetic-model-check-' + [guid]::NewGuid().ToString('N')) }
New-Item -ItemType Directory -Path $OutputDirectory -Force | Out-Null
$sources = @(Get-ChildItem (Join-Path $repo 'fabric-mod/src/main/java/dev/renderhud/cosmetics/model') -Filter '*.java' | Select-Object -ExpandProperty FullName)
$check = Join-Path $repo 'fabric-mod/src/test/java/dev/renderhud/cosmetics/model/CosmeticModelCheck.java'
$runtimeCheck = Join-Path $repo 'fabric-mod/src/test/java/dev/renderhud/cosmetics/model/MolangRuntimeCheck.java'
& javac --release 21 -encoding UTF-8 -cp $GsonJar -d $OutputDirectory @sources $check $runtimeCheck
if ($LASTEXITCODE -ne 0) { throw 'Standalone model compilation failed.' }
$result = & java -cp ($OutputDirectory + [IO.Path]::PathSeparator + $GsonJar) dev.renderhud.cosmetics.model.CosmeticModelCheck
if ($LASTEXITCODE -ne 0) { throw 'Standalone model checks failed.' }
$result
$runtimeResult = & java -cp ($OutputDirectory + [IO.Path]::PathSeparator + $GsonJar) dev.renderhud.cosmetics.model.MolangRuntimeCheck
if ($LASTEXITCODE -ne 0) { throw 'Standalone runtime checks failed.' }
$runtimeResult
$runtimeSources = @($sources) + @($runtimeCheck)
if ($ActualAssets) {
    $catalogSource = Join-Path $repo 'fabric-mod/src/main/java/dev/renderhud/cosmetics/catalog/CosmeticCatalog.java'
    $assetCheck = Join-Path $repo 'fabric-mod/src/test/java/dev/renderhud/cosmetics/model/CosmeticAssetCheck.java'
    $runtimeAssetCheck = Join-Path $repo 'fabric-mod/src/test/java/dev/renderhud/cosmetics/model/CosmeticRuntimeAssetCheck.java'
    & javac --release 21 -encoding UTF-8 -cp ($OutputDirectory + [IO.Path]::PathSeparator + $GsonJar) -d $OutputDirectory $catalogSource $assetCheck $runtimeAssetCheck
    if ($LASTEXITCODE -ne 0) { throw 'Actual asset check compilation failed.' }
    $resources = Join-Path $repo 'fabric-mod/src/main/resources'
    & java -Xmx1g -cp ($OutputDirectory + [IO.Path]::PathSeparator + $GsonJar + [IO.Path]::PathSeparator + $resources) dev.renderhud.cosmetics.model.CosmeticAssetCheck (Join-Path $repo 'docs/cosmetics/asset-decode-check.json')
    if ($LASTEXITCODE -ne 0) { throw 'Actual asset decode checks failed.' }
    & java -Xmx1g -cp ($OutputDirectory + [IO.Path]::PathSeparator + $GsonJar + [IO.Path]::PathSeparator + $resources) dev.renderhud.cosmetics.model.CosmeticRuntimeAssetCheck (Join-Path $repo 'docs/cosmetics/runtime-asset-check.json')
    if ($LASTEXITCODE -ne 0) { throw 'Actual runtime asset checks failed.' }
    $runtimeSources += @($catalogSource, $runtimeAssetCheck)
}
$receipt = [ordered]@{
    scope = 'portable-model-only'; validation = 'standalone javac --release 21 and synthetic pure fixtures';
    gameLaunched = $false; realCosmeticValidated = $false; result = [string]$result;
    gsonSha256 = (Get-FileHash -LiteralPath $GsonJar -Algorithm SHA256).Hash.ToLowerInvariant();
    sources = @(@($sources) + @($check) | ForEach-Object {
        [ordered]@{ path = [IO.Path]::GetRelativePath($repo, $_).Replace('\','/'); sha256 = (Get-FileHash -LiteralPath $_ -Algorithm SHA256).Hash.ToLowerInvariant() }
    })
}
$receipt | ConvertTo-Json -Depth 5 | Set-Content -LiteralPath (Join-Path $repo 'docs/cosmetics/model-check.json') -Encoding utf8
[ordered]@{
    scope = 'portable-molang-controller'; validation = 'standalone javac --release 21 and independent pure runtime expectations';
    gameLaunched = $false; originalClassesExecuted = $false; renderedFidelityValidated = $false; result = [string]$runtimeResult;
    actualTargetAssetsChecked = [bool]$ActualAssets;
    gsonSha256 = $receipt.gsonSha256;
    sources = @($runtimeSources | ForEach-Object {
        [ordered]@{ path = [IO.Path]::GetRelativePath($repo, $_).Replace('\','/'); sha256 = (Get-FileHash -LiteralPath $_ -Algorithm SHA256).Hash.ToLowerInvariant() }
    })
} | ConvertTo-Json -Depth 5 | Set-Content -LiteralPath (Join-Path $repo 'docs/cosmetics/runtime-check.json') -Encoding utf8
