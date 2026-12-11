param([string]$GsonJar, [string]$OutputDirectory, [switch]$ActualAssets)
$ErrorActionPreference = 'Stop'
$repo = [IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../..'))
if (!$GsonJar) {
    $GsonJar = Get-ChildItem (Join-Path $repo 'fabric-mod/.gradle-user/caches/modules-2/files-2.1/com.google.code.gson/gson') -Filter '*.jar' -Recurse |
        Sort-Object FullName -Descending | Select-Object -First 1 -ExpandProperty FullName
}
if (!$GsonJar -or !(Test-Path -LiteralPath $GsonJar)) { throw 'Pass -GsonJar with an existing Gson 2.10+ jar.' }
if (!$OutputDirectory) { $OutputDirectory = Join-Path $env:LOCALAPPDATA ('Temp/opencode/cosmetic-elytra-check-' + [guid]::NewGuid().ToString('N')) }
New-Item -ItemType Directory -Path $OutputDirectory -Force | Out-Null
$sources = @(Get-ChildItem (Join-Path $repo 'fabric-mod/src/main/java/dev/renderhud/cosmetics/elytra') -Filter '*.java' | Select-Object -ExpandProperty FullName)
$tests = @('OriginalElytraReference.java','ElytraFactoryCheck.java' | ForEach-Object { Join-Path $repo ('fabric-mod/src/test/java/dev/renderhud/cosmetics/elytra/' + $_) })
& javac --release 21 -encoding UTF-8 -cp $GsonJar -d $OutputDirectory @sources @tests
if ($LASTEXITCODE -ne 0) { throw 'Standalone elytra compilation failed.' }
$classpath = $OutputDirectory + [IO.Path]::PathSeparator + $GsonJar
$result = & java '-Djava.awt.headless=true' -Xmx1g -cp $classpath dev.renderhud.cosmetics.elytra.ElytraFactoryCheck
if ($LASTEXITCODE -ne 0) { throw 'Standalone elytra checks failed.' }
$result
if ($ActualAssets) {
    $catalog = Join-Path $repo 'fabric-mod/src/main/java/dev/renderhud/cosmetics/catalog/CosmeticCatalog.java'
    $assetTest = Join-Path $repo 'fabric-mod/src/test/java/dev/renderhud/cosmetics/elytra/ElytraAssetCheck.java'
    & javac --release 21 -encoding UTF-8 -cp $classpath -d $OutputDirectory $catalog $assetTest
    if ($LASTEXITCODE -ne 0) { throw 'Actual elytra asset check compilation failed.' }
    $tests += @($catalog, $assetTest)
    $resources = Join-Path $repo 'fabric-mod/src/main/resources'
    & java '-Djava.awt.headless=true' -Xmx1g -cp ($classpath + [IO.Path]::PathSeparator + $resources) dev.renderhud.cosmetics.elytra.ElytraAssetCheck (Join-Path $repo 'docs/cosmetics')
    if ($LASTEXITCODE -ne 0) { throw 'Actual elytra asset checks failed.' }
}
[ordered]@{
    scope='portable-cloak-to-elytra'; validation='standalone javac --release 21; reconstructed test-only AWT reference'
    gameLaunched=$false; originalClassesExecuted=$false; renderedFidelityValidated=$false; actual9433Checked=[bool]$ActualAssets
    result=[string]$result; gsonSha256=(Get-FileHash -LiteralPath $GsonJar -Algorithm SHA256).Hash.ToLowerInvariant()
    javaRuntime=@(& java --version); javac=@(& javac --version)
    sources=@(@($sources) + @($tests) + @($PSCommandPath) | ForEach-Object {
        [ordered]@{path=[IO.Path]::GetRelativePath($repo, $_).Replace('\','/'); sha256=(Get-FileHash -LiteralPath $_ -Algorithm SHA256).Hash.ToLowerInvariant()}
    })
} | ConvertTo-Json -Depth 5 | Set-Content -LiteralPath (Join-Path $repo 'docs/cosmetics/elytra-check.json') -Encoding utf8
