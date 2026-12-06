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
    throw 'A passing production transform for this exact JAR is required.'
}
& node (Join-Path $PSScriptRoot 'Verify-Gallery.cjs') (Join-Path $run 'evidence') $hash
if ($LASTEXITCODE -ne 0) { throw 'Client evidence verification failed.' }
if (-not (Test-Path -LiteralPath $sources -PathType Leaf)) { throw 'The remapped sources JAR is missing.' }
[void][IO.Directory]::CreateDirectory($target)
Copy-Item -LiteralPath $jar -Destination (Join-Path $target 'render-hud-0.2.3-lunar-settings.jar')
Copy-Item -LiteralPath $sources -Destination (Join-Path $target 'render-hud-0.2.3-lunar-settings-sources.jar')
Copy-Item -LiteralPath (Join-Path $run 'evidence') -Destination (Join-Path $target 'evidence') -Recurse
[void][IO.Directory]::CreateDirectory((Join-Path $target 'validation'))
Copy-Item -LiteralPath (Join-Path $transform 'transform-result.json'), (Join-Path $transform 'result.json'), (Join-Path $transform 'artifact.json') -Destination (Join-Path $target 'validation')
Copy-Item -LiteralPath (Join-Path $run 'launch.json'), (Join-Path $run 'process.json') -Destination (Join-Path $target 'validation')
Copy-Item -LiteralPath (Join-Path $run 'console.log') -Destination (Join-Path $target 'validation/runtime-console.log')
Copy-Item -LiteralPath (Join-Path $transform 'console.log') -Destination (Join-Path $target 'validation/transform-console.log')
[void][IO.Directory]::CreateDirectory((Join-Path $target 'docs'))
Copy-Item -LiteralPath (Join-Path $project 'docs/deobfuscated-modules') -Destination (Join-Path $target 'docs/deobfuscated-modules') -Recurse
$details = @{
    schemaVersion = 1; minecraft = '1.21.4'; java = 21; artifactSha256 = $hash;
    sourceJarSha256 = (Get-FileHash -LiteralPath $sources -Algorithm SHA256).Hash.ToLowerInvariant();
    screenshots = $report.screenshots.Count; assertions = $report.assertions.Count;
    productionTransformPassed = $true; lunarSettingsReportPassed = $report.passed;
    clientExitCode = $processResult.exitCode; clientTimedOut = $processResult.timedOut;
    originalRuntimeEquivalence = $false; originalPixelEquivalence = $false;
    evidenceSource = $run; transformSource = $transform; repository = $project
}
$details | ConvertTo-Json -Depth 6 | Set-Content -LiteralPath (Join-Path $target 'delivery.json') -Encoding utf8
$text = @"
# Fabric 1.21.4: настройки модулей в Lunar GUI

Основной JAR: [render-hud-0.2.3-lunar-settings.jar](render-hud-0.2.3-lunar-settings.jar).
Исходники: [sources.jar](render-hud-0.2.3-lunar-settings-sources.jar).

Установка: Minecraft 1.21.4, Java 21, Fabric Loader 0.19.5 (проверенная версия), Fabric API 0.119.3+1.21.4. В mods поместить основной JAR и Fabric API. Использовать один render-hud JAR; sources JAR в mods не нужен.

Правый Shift открывает меню модулей. Карточка модуля открывает его настройки в Lunar GUI. Inventory hotkey и кнопка PO используют тот же GUI. Выбор ресурспаков, карта и HUD editor сохраняют свои canvas.

Проверка нового JAR: $($report.screenshots.Count) настоящих framebuffer PNG, $($report.assertions.Count) assertions; report.passed=$($report.passed). События ввода в проверке программные (synthetic input). Клиент завершился с exitCode=$($processResult.exitCode), timedOut=$($processResult.timedOut). Production transform проверен для этого же SHA-256.

[Галерея](evidence/index.html) · [Отчёт GUI](evidence/result.json) · [Настройки: русский гайд](docs/deobfuscated-modules/guide/LUNAR-SETTINGS-RU.md) · [Общий гайд](docs/deobfuscated-modules/PORTING-GUIDE-RU.md).

Это отдельная проверка GUI. Исторические 254 сцены run09 относятся к прежнему JAR. Оставшиеся ограничения внешних сервисов и runtime описаны в общем гайде; соответствие оригинальным runtime и пикселям не установлено.

Гайд сохранён вместе с приложениями; его внешние относительные ссылки разрешаются в рабочем репозитории, указанном в delivery.json. Исходники поставлены в sources JAR. Целостность файлов: CHECKSUMS.sha256; SHA-256 ZIP записан рядом с архивом.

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
