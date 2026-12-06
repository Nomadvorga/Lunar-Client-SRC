[CmdletBinding()]
param(
    [Parameter(Mandatory)][string] $RunDirectory,
    [Parameter(Mandatory)][string] $TransformDirectory,
    [Parameter(Mandatory)][string] $Destination
)
$ErrorActionPreference = 'Stop'
Set-StrictMode -Version Latest
$project = [IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../..'))
$run = (Resolve-Path -LiteralPath $RunDirectory).Path
$transform = (Resolve-Path -LiteralPath $TransformDirectory).Path
$target = [IO.Path]::GetFullPath($Destination)
if ((Test-Path -LiteralPath $target) -or (Test-Path -LiteralPath ($target + '.zip'))) { throw "Choose a fresh delivery path: $target" }
$launch = Get-Content -LiteralPath (Join-Path $run 'launch.json') -Raw | ConvertFrom-Json
$report = Get-Content -LiteralPath (Join-Path $run 'evidence/result.json') -Raw | ConvertFrom-Json
$processResult = Get-Content -LiteralPath (Join-Path $run 'process.json') -Raw | ConvertFrom-Json
$probe = Get-Content -LiteralPath (Join-Path $transform 'transform-result.json') -Raw | ConvertFrom-Json
$jar = Join-Path $run 'game/mods/renderhud.jar'
$currentJar = Join-Path $project 'build/libs/render-hud-0.2.3.jar'
$sources = Join-Path $project 'build/libs/render-hud-0.2.3-sources.jar'
$hash = (Get-FileHash -LiteralPath $jar -Algorithm SHA256).Hash.ToLowerInvariant()
if ($hash -ne $launch.artifactSha256 -or $hash -ne $report.artifactSha256 -or
        $hash -ne (Get-FileHash -LiteralPath $currentJar -Algorithm SHA256).Hash.ToLowerInvariant()) {
    throw 'Launched, reported and current build artifact identities differ.'
}
if ($processResult.timedOut -or $processResult.exitCode -ne 0 -or $processResult.artifactSha256 -ne $hash) {
    throw 'A normally completed client process for this exact JAR is required.'
}
if (-not $probe.passed -or $probe.development -or $probe.namespace -ne 'intermediary' -or $probe.artifactSha256 -ne $hash) {
    throw 'A passing production all-target transform for this exact JAR is required.'
}
& (Join-Path $PSScriptRoot 'Verify-Evidence.ps1') -Directory (Join-Path $run 'evidence') -ArtifactSha256 $hash -MembershipSha256 $launch.membershipSha256 -AllowIncompleteCoverage
& node (Join-Path $PSScriptRoot 'Build-Gallery.cjs') (Join-Path $run 'evidence')
if ($LASTEXITCODE -ne 0) { throw 'Gallery verification failed.' }
if (-not (Test-Path -LiteralPath $sources -PathType Leaf)) { throw 'The remapped sources JAR is missing.' }
[void][IO.Directory]::CreateDirectory($target)
Copy-Item -LiteralPath $jar -Destination (Join-Path $target 'render-hud-0.2.3.jar')
Copy-Item -LiteralPath $sources -Destination (Join-Path $target 'render-hud-0.2.3-sources.jar')
Copy-Item -LiteralPath (Join-Path $run 'evidence') -Destination (Join-Path $target 'evidence') -Recurse
Copy-Item -LiteralPath (Join-Path $run 'source-catalog.json'), (Join-Path $run 'module-membership.json') -Destination $target
[void][IO.Directory]::CreateDirectory((Join-Path $target 'validation'))
Copy-Item -LiteralPath (Join-Path $transform 'transform-result.json'), (Join-Path $transform 'result.json') -Destination (Join-Path $target 'validation')
Copy-Item -LiteralPath (Join-Path $run 'launch.json'), (Join-Path $run 'process.json') -Destination (Join-Path $target 'validation')
Copy-Item -LiteralPath (Join-Path $transform 'artifact.json') -Destination (Join-Path $target 'validation')
Copy-Item -LiteralPath (Join-Path $run 'console.log') -Destination (Join-Path $target 'validation/runtime-console.log')
Copy-Item -LiteralPath (Join-Path $transform 'console.log') -Destination (Join-Path $target 'validation/transform-console.log')
$guideDirectory = Join-Path $project 'docs/deobfuscated-modules'
$guide = Join-Path $guideDirectory 'PORTING-GUIDE-RU.md'
[void][IO.Directory]::CreateDirectory((Join-Path $target 'docs'))
Copy-Item -LiteralPath $guideDirectory -Destination (Join-Path $target 'docs/deobfuscated-modules') -Recurse
$owners = Get-Content -LiteralPath (Join-Path $target 'evidence/runtime-owners.json') -Raw | ConvertFrom-Json
$details = @{
    schemaVersion = 1; minecraft = '1.21.4'; java = 21; artifactSha256 = $hash;
    sourceJarSha256 = (Get-FileHash -LiteralPath $sources -Algorithm SHA256).Hash.ToLowerInvariant();
    importedOwners = $owners.importedOwners; nativeOwners = $owners.nativeOwners;
    scenes = $report.scenes.Count; assertions = $report.assertions.Count; blockers = $report.blockers.Count;
    productionTransformPassed = $true; assertionsPassed = $report.assertionsPassed; completeCoverage = $report.completeCoverage;
    runtimeScenesPassed = $true; clientExitCode = $processResult.exitCode; clientTimedOut = $processResult.timedOut;
    reportPassed = $report.passed; coverageBlockers = @($report.blockers);
    originalRuntimeEquivalence = $false; originalPixelEquivalence = $false;
    evidenceSource = $run; transformSource = $transform; guideSource = $guide
}
$details | ConvertTo-Json -Depth 8 | Set-Content -LiteralPath (Join-Path $target 'delivery.json') -Encoding utf8
$text = @"
# Fabric 1.21.4: восстановленные модули

JAR: [render-hud-0.2.3.jar](render-hud-0.2.3.jar). Читаемые исходники: [sources.jar](render-hud-0.2.3-sources.jar).

Установка: Minecraft 1.21.4, Java 21, Fabric Loader 0.19.5 (проверенная версия), Fabric API 0.119.3+1.21.4. Поместить основной JAR и Fabric API в папку mods клиентского профиля. Sources JAR в mods не нужен.

Правый Shift открывает меню модулей. I открывает настройки Inventory/Pack. Привязки меняются в настройках управления Minecraft.

Фактические владельцы: $($owners.importedOwners)/85 основных, $($owners.nativeOwners) вместе с дочерними. Пройдено $($report.scenes.Count) сцен и $($report.assertions.Count) проверок. Все зарегистрированные mixin targets прошли production-transform этого JAR.

Клиент завершился штатно: exitCode=$($processResult.exitCode), timedOut=$($processResult.timedOut). Проверка сцен/assertions/процесса PASS с неполным покрытием. Строгий флаг report.passed=$($report.passed), completeCoverage=$($report.completeCoverage): ограничения не сняты и не преобразованы в полный PASS.

[Настоящие игровые снимки](evidence/index.html) · [Подробный отчёт](evidence/result.json) · [Русский гайд](docs/deobfuscated-modules/PORTING-GUIDE-RU.md) · [Карта миксинов](docs/deobfuscated-modules/MIXIN-MAP.md).

Runtime и transform receipts вместе с исходными console logs находятся в validation. Целостность файлов указана в CHECKSUMS.sha256; рядом с ZIP сохранён его SHA-256.

Гайд и его приложения включены в архив. Ссылки гайда на исходные материалы, инструменты и исторические receipts за пределами docs/deobfuscated-modules разрешаются в рабочем репозитории; путь к нему записан в delivery.json. Текущие Java-исходники поставлены в sources JAR.

Ограничений покрытия: $($report.blockers.Count); completeCoverage=$($report.completeCoverage). Мир и часть входных данных намеренно подготовлены сценарием; происхождение отмечено у каждого PNG. Внешние сервисы описаны в отчёте. Совпадение с оригинальным runtime и его пикселями не установлено. Исторические MISMATCH не сняты.

SHA-256 основного JAR: $hash
"@
[IO.File]::WriteAllText((Join-Path $target 'README-RU.md'), $text)
$checksums = Get-ChildItem -LiteralPath $target -Recurse -File | Sort-Object FullName | ForEach-Object {
    (Get-FileHash -LiteralPath $_.FullName -Algorithm SHA256).Hash.ToLowerInvariant() + '  ' + [IO.Path]::GetRelativePath($target, $_.FullName).Replace('\', '/')
}
[IO.File]::WriteAllLines((Join-Path $target 'CHECKSUMS.sha256'), [string[]]$checksums)
Compress-Archive -LiteralPath $target -DestinationPath ($target + '.zip')
$archiveHash = (Get-FileHash -LiteralPath ($target + '.zip') -Algorithm SHA256).Hash.ToLowerInvariant()
[IO.File]::WriteAllText(($target + '.zip.sha256'), $archiveHash + '  ' + [IO.Path]::GetFileName($target + '.zip') + [Environment]::NewLine)
Write-Host "Delivery: $target"
Write-Host "Archive: $target.zip"
Write-Host "Archive SHA-256: $archiveHash"
