[CmdletBinding()]
param(
    [Parameter(Mandatory)][string] $RunDirectory,
    [Parameter(Mandatory)][string] $TransformDirectory,
    [Parameter(Mandatory)][string] $Sources,
    [Parameter(Mandatory)][string] $Destination,
    [string] $ChecksDirectory
)
$ErrorActionPreference = 'Stop'
Set-StrictMode -Version Latest
$project = [IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../..'))
$run = (Resolve-Path -LiteralPath $RunDirectory).Path
$transform = (Resolve-Path -LiteralPath $TransformDirectory).Path
$sourceJar = (Resolve-Path -LiteralPath $Sources).Path
$target = [IO.Path]::GetFullPath($Destination)
if ((Test-Path -LiteralPath $target) -or (Test-Path -LiteralPath ($target + '.zip'))) { throw "Choose a fresh delivery path: $target" }
$launch = Get-Content -LiteralPath (Join-Path $run 'launch.json') -Raw | ConvertFrom-Json
$report = Get-Content -LiteralPath (Join-Path $run 'evidence/result.json') -Raw | ConvertFrom-Json
$processResult = Get-Content -LiteralPath (Join-Path $run 'process.json') -Raw | ConvertFrom-Json
$probe = Get-Content -LiteralPath (Join-Path $transform 'transform-result.json') -Raw | ConvertFrom-Json
$jar = Join-Path $run 'game/mods/renderhud.jar'
$hash = (Get-FileHash -LiteralPath $jar -Algorithm SHA256).Hash.ToLowerInvariant()
if ($hash -ne $launch.artifactSha256 -or $hash -ne $report.artifactSha256 -or
        $hash -ne (Get-FileHash -LiteralPath $launch.artifact -Algorithm SHA256).Hash.ToLowerInvariant()) {
    throw 'Launched, reported and current artifact identities differ.'
}
if ($processResult.timedOut -or $processResult.exitCode -ne 0 -or $processResult.artifactSha256 -ne $hash) {
    throw 'A normally completed client process for this exact JAR is required.'
}
if (-not $probe.passed -or $probe.development -or $probe.namespace -ne 'intermediary' -or $probe.artifactSha256 -ne $hash) {
    throw 'A passing production transform for this exact JAR is required.'
}
& node (Join-Path $PSScriptRoot 'Verify-Evidence.cjs') (Join-Path $run 'evidence') $hash
if ($LASTEXITCODE -ne 0) { throw 'Client evidence verification failed.' }
$artifactName = [IO.Path]::GetFileName($launch.artifact)
[void][IO.Directory]::CreateDirectory($target)
Copy-Item -LiteralPath $jar -Destination (Join-Path $target $artifactName)
Copy-Item -LiteralPath $sourceJar -Destination (Join-Path $target ([IO.Path]::GetFileName($sourceJar)))
Copy-Item -LiteralPath (Join-Path $run 'evidence') -Destination (Join-Path $target 'evidence') -Recurse
$validation = Join-Path $target 'validation'
[void][IO.Directory]::CreateDirectory($validation)
Copy-Item -LiteralPath (Join-Path $transform 'transform-result.json'), (Join-Path $transform 'result.json'), (Join-Path $transform 'artifact.json') -Destination $validation
Copy-Item -LiteralPath (Join-Path $run 'launch.json'), (Join-Path $run 'process.json') -Destination $validation
Copy-Item -LiteralPath (Join-Path $run 'console.log') -Destination (Join-Path $validation 'runtime-console.log')
Copy-Item -LiteralPath (Join-Path $transform 'console.log') -Destination (Join-Path $validation 'transform-console.log')
if ($ChecksDirectory) {
    Copy-Item -LiteralPath (Resolve-Path -LiteralPath $ChecksDirectory).Path -Destination (Join-Path $validation 'build-checks') -Recurse
}
[void][IO.Directory]::CreateDirectory((Join-Path $target 'docs'))
Copy-Item -LiteralPath (Join-Path $project 'docs/deobfuscated-modules') -Destination (Join-Path $target 'docs/deobfuscated-modules') -Recurse
[void][IO.Directory]::CreateDirectory((Join-Path $target 'docs/evidence'))
Copy-Item -LiteralPath (Join-Path $project 'docs/evidence/production-0.2.4') -Destination (Join-Path $target 'docs/evidence/production-0.2.4') -Recurse
@{
    schemaVersion = 1; minecraft = '1.21.4'; java = 21; artifactSha256 = $hash;
    sourceJarSha256 = (Get-FileHash -LiteralPath $sourceJar -Algorithm SHA256).Hash.ToLowerInvariant();
    screenshots = $report.screenshots.Count; assertions = $report.assertions.Count; scenes = $report.scenes.Count;
    productionTransformPassed = $true; webRestorationReportPassed = $report.passed;
    clientExitCode = $processResult.exitCode; clientTimedOut = $processResult.timedOut;
    originalRuntimeEquivalence = $false; originalPixelEquivalence = $false;
    evidenceSource = $run; transformSource = $transform; repository = $project
} | ConvertTo-Json -Depth 6 | Set-Content -LiteralPath (Join-Path $target 'delivery.json') -Encoding utf8NoBOM
$text = @"
# Lunar web renderer — Fabric 1.21.4

Основной JAR: [$artifactName]($artifactName). Minecraft 1.21.4, Java 21, Windows x86-64, Fabric Loader 0.19.5, Fabric API 0.119.3+1.21.4. Замените прежний render-hud JAR в mods; sources JAR в mods не нужен.

Правый Shift и значок Lunar открывают прежнее полупрозрачное окно LUNAR CLIENT / MODS с карточками и его страницами настроек. Главное меню, язык, выбор темы и штора используют сохранённый оригинальный веб-код. Адаптер универсальных web controls сохранён для явной QA-проверки; обычное открытие MODS использует игровой экран.

Проверка этого JAR: $($report.screenshots.Count) настоящих framebuffer PNG, $($report.scenes.Count) сцен, $($report.assertions.Count) assertions, exitCode=$($processResult.exitCode), timedOut=$($processResult.timedOut). Ввод программный (synthetic). Production transform проверен для того же hash. [Галерея](evidence/index.html), [отчёт](evidence/result.json), [гайд](docs/deobfuscated-modules/guide/WEB-RESTORATION-RU.md).

Отдельный изолированный прогон с Microsoft Java 25.0.1, Fabric Loader 0.20.1, Fabric API 0.119.4 и JVM-параметрами Prism также прошёл 120 сцен / 2207 проверок. Сохранённые Chunk Borders и Hitbox проверены после запуска client lifecycle. Подробности — в [статусе проверки](docs/deobfuscated-modules/guide/VALIDATION-STATUS-RU.md).

В коротком профиле снега при 60 Hz p95 интервала кадра составил 17,555 мс на Java 21 и 17,721 мс на Java 25; интервалов >33,33 мс не было. Частота browser callbacks считается отдельно от экранного FPS. [Измерения и границы проверки](docs/evidence/production-0.2.4/PERFORMANCE-RU.md).

Соответствие оригинальному runtime и пикселям не установлено. Проверка UI не доказывает полный gameplay и работу внешних Lunar services. Точные границы восстановления записаны в гайде. Его внешние относительные ссылки разрешаются в исходном репозитории, указанном в delivery.json.

SHA-256 JAR: $hash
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
