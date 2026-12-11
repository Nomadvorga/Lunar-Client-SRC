[CmdletBinding()]
param(
    [Parameter(Mandatory)][string] $RunTag,
    [string] $JavaHome = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot'
)
$ErrorActionPreference = 'Stop'
Set-StrictMode -Version Latest
$project = [IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../..'))
if ([IO.Path]::GetFullPath((Get-Location).Path) -ne $project) { throw 'Run from the fabric-mod directory.' }
if ($RunTag -notmatch '^[a-z0-9][a-z0-9-]*$') { throw 'RunTag must contain lowercase letters, numbers and hyphens.' }
$report = Join-Path $project "build/0.2.7-$RunTag-offline-checks.json"
$log = [IO.Path]::ChangeExtension($report, '.log')
if ((Test-Path -LiteralPath $report) -or (Test-Path -LiteralPath $log)) { throw 'Choose a fresh RunTag; previous offline evidence is preserved.' }
$env:JAVA_HOME = (Resolve-Path -LiteralPath $JavaHome).Path
$env:GRADLE_USER_HOME = (Resolve-Path -LiteralPath (Join-Path $project '.gradle-user')).Path
function Source-Snapshot {
    $files = @(Get-ChildItem -LiteralPath 'src/main/java','src/client/java','src/test/java' -Filter '*.java' -File -Recurse)
    $files += @(Get-Item -LiteralPath 'build.gradle','gradle.properties','src/main/resources/fabric.mod.json')
    $files += @(Get-ChildItem -LiteralPath 'src/main/resources' -Filter '*mixins.json' -File)
    return @($files | Sort-Object FullName -Unique | ForEach-Object {
        [ordered]@{ path = [IO.Path]::GetRelativePath($project, $_.FullName).Replace('\', '/');
            sha256 = (Get-FileHash -LiteralPath $_.FullName -Algorithm SHA256).Hash.ToLowerInvariant() }
    })
}
$sourcesBefore = Source-Snapshot
$sourceSnapshot = $sourcesBefore | ConvertTo-Json -Depth 3 -Compress
$tasks = @(
    'deliveryAdapterChecks', 'deliveryCheckCosmeticCatalog', 'deliveryCheckCosmeticAtlas',
    'test', 'webModuleSettingsChecks', 'verifyDistribution', 'check',
    'nativeMenuSmoke', 'deliveryCheckLocalLocker', 'deliveryCheckNativeImageSource',
    'deliveryCheckMarkerWheelDrain'
)
& ./gradlew.bat --offline --no-daemon --console=plain -I tools/native-gui-delivery/adapter-checks.init.gradle @tasks *> $log
if ($LASTEXITCODE -ne 0) { Get-Content -LiteralPath $log -Tail 100; throw "Candidate checks failed; inspect $log" }
& node --test tools/cosmetics/import-cosmetics.test.cjs tools/cosmetics/png-lossless.test.cjs src/test/java/dev/renderhud/menu/locker-settings-compat.test.cjs tools/web-restoration-smoke/Tooling.test.cjs *>> $log
if ($LASTEXITCODE -ne 0) { Get-Content -LiteralPath $log -Tail 100; throw "Cosmetic/web tooling checks failed; inspect $log" }
& py -3 tools/cosmetics/test-pixel-verifiers.py *>> $log
if ($LASTEXITCODE -ne 0) { Get-Content -LiteralPath $log -Tail 100; throw "Pixel-verifier fixtures failed; inspect $log" }
if (((Source-Snapshot) | ConvertTo-Json -Depth 3 -Compress) -cne $sourceSnapshot) {
    throw 'Java/build/mixin sources changed during validation. Preserve this run and use a fresh RunTag after sources are stable.'
}
$artifactPath = (Resolve-Path -LiteralPath 'build/libs/render-hud-0.2.7.jar').Path
$hash = (Get-FileHash -LiteralPath $artifactPath -Algorithm SHA256).Hash.ToLowerInvariant()
[ordered]@{
    passed = $true; artifact = $artifactPath; artifactSha256 = $hash;
    bytes = (Get-Item -LiteralPath $artifactPath).Length; log = [IO.Path]::GetFileName($log);
    tasks = $tasks; cosmeticAndWebNodeTests = $true; pixelVerifierFixtures = $true;
    sources = $sourcesBefore;
    scope = 'Project build/test/check, adapters, complete catalog/atlas, web, distribution and original offscreen lifecycle checks; gameplay acceptance remains separate';
    completedAt = (Get-Date).ToString('o')
} | ConvertTo-Json -Depth 4 | Set-Content -LiteralPath $report -Encoding utf8NoBOM
Write-Host "OFFLINE_CHECKS_COMPLETE $report $hash"
