[CmdletBinding()]
param(
    [Parameter(Mandatory)][string] $Artifact,
    [Parameter(Mandatory)][string] $ExpectedSha256,
    [Parameter(Mandatory)][string] $OfflineChecks,
    [Parameter(Mandatory)][string] $RunTag,
    [string] $BaseArguments = 'tools/production-smoke/run/0.19.5/full-0.2.5-20261207-b/launch.args',
    [string] $Java = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe'
)
$ErrorActionPreference = 'Stop'
Set-StrictMode -Version Latest
$project = [IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../..'))
if ([IO.Path]::GetFullPath((Get-Location).Path) -ne $project) { throw 'Run from the fabric-mod directory.' }
if ($RunTag -notmatch '^[a-z0-9][a-z0-9-]*$') { throw 'RunTag must contain lowercase letters, numbers and hyphens.' }
$artifactPath = (Resolve-Path -LiteralPath $Artifact).Path
$hash = (Get-FileHash -LiteralPath $artifactPath -Algorithm SHA256).Hash.ToLowerInvariant()
if ($ExpectedSha256 -notmatch '^[0-9a-f]{64}$' -or $hash -ne $ExpectedSha256) { throw 'Candidate hash differs.' }
$checks = Get-Content -LiteralPath $OfflineChecks -Raw | ConvertFrom-Json
if (-not $checks.passed -or $checks.artifactSha256 -ne $hash) { throw 'Passing offline checks for this exact artifact are required.' }
$baseline = (Resolve-Path -LiteralPath $BaseArguments).Path
$tag = '0.2.7-' + $hash.Substring(0, 12) + '-' + $RunTag
$navigation = "build/navigation-$tag"
$locker = "build/locker-$tag"
$cosmeticWorld = "build/cosmetic-world-$tag"
$delivery = [IO.Path]::GetFullPath("build/delivery-$tag")

function Assert-Exit([string] $Stage) {
    if ($LASTEXITCODE -ne 0) { throw "$Stage exited $LASTEXITCODE" }
}
function Assert-Artifact {
    if ((Get-FileHash -LiteralPath $artifactPath -Algorithm SHA256).Hash.ToLowerInvariant() -ne $hash) {
        throw 'Artifact changed after offline checks.'
    }
}
function Assert-NoMinecraft {
    $clients = @(Get-CimInstance Win32_Process | Where-Object {
        $_.Name -match '^javaw?\.exe$' -and $_.CommandLine -match 'KnotClient|net\.minecraft|org\.prismlauncher\.EntryPoint'
    })
    if ($clients.Count) { throw 'Minecraft is already running. Close it before starting sequential evidence.' }
}
function Completed([string] $Run) {
    if (-not (Test-Path -LiteralPath $Run)) { return $false }
    $reportFile = Join-Path $Run 'evidence/result.json'
    if (-not (Test-Path -LiteralPath $reportFile)) { $reportFile = Join-Path $Run 'result.json' }
    $report = Get-Content -LiteralPath $reportFile -Raw | ConvertFrom-Json
    if ($report.artifactSha256 -ne $hash) { throw "Existing run has another artifact: $Run" }
    if ($report.PSObject.Properties.Name -contains 'assertionsPassed') {
        $passed = $report.finished -and $report.assertionsPassed
    } else { $passed = $report.passed }
    if (-not $passed) { throw "Existing run did not pass; inspect it and choose a new RunTag: $Run" }
    $processFile = Join-Path $Run 'process.json'
    if (Test-Path -LiteralPath $processFile) {
        $process = Get-Content -LiteralPath $processFile -Raw | ConvertFrom-Json
        if ($process.artifactSha256 -ne $hash -or $process.timedOut -or $process.exitCode -ne 0) { throw "Process did not pass: $Run" }
    } elseif ($report.timedOut -or $report.exitCode -ne 0) { throw "Smoke did not exit cleanly: $Run" }
    return $true
}

Assert-NoMinecraft
if (-not (Completed $locker)) {
    $lockerPlan = "build/locker-plan-$tag.json"
    & node ./tools/cosmetics/Build-LockerPlan.cjs $lockerPlan
    Assert-Exit 'Original Locker native render plan'
    & ./tools/web-restoration-smoke/Invoke-Evidence.ps1 -BaseArguments $baseline -Artifact $artifactPath -RunDirectory $locker -Java $Java -Plan $lockerPlan -TimeoutSeconds 600
}
& py -3 ./tools/cosmetics/verify-locker.py "$locker/evidence" --require-artifact $hash --output "$locker/evidence/locker-independent-verification.json"
Assert-Exit 'Original Locker native/framebuffer pixels'
Assert-NoMinecraft
if (-not (Completed $cosmeticWorld)) {
    & ./tools/inventory-pack-smoke/Invoke-Evidence.ps1 -BaseArguments $baseline -Artifact $artifactPath -Java $Java -RunDirectory $cosmeticWorld -ScenePrefixes '002-runtime-module-owners,cosmetics-world-' -JvmArguments @('-Drenderhud.cosmeticWorldEvidence=true', '-Drenderhud.evidence.settleMillis=5000') -TimeoutSeconds 900 -AllowIncompleteCoverage
}
& py -3 ./tools/cosmetics/verify-world.py "$cosmeticWorld/evidence" --require-artifact $hash --output "$cosmeticWorld/evidence/cosmetic-world-independent-verification.json"
Assert-Exit 'Ordinary native player cosmetic pixels'
Assert-NoMinecraft
if (-not (Completed $navigation)) {
    & ./tools/inventory-pack-smoke/Invoke-Evidence.ps1 -BaseArguments $baseline -Artifact $artifactPath -Java $Java -RunDirectory $navigation -ScenePrefixes '002-runtime-module-owners,chat-image-,pack-content-,compass-,wheel-' -JvmArguments @('-Drenderhud.evidence.settleMillis=5000') -TimeoutSeconds 900 -AllowIncompleteCoverage
}
& py -3 ../tools/chat-pack-navigation-runtime/verify.py $navigation --require-artifact $hash --output "$navigation/evidence/navigation-independent-verification.json"
Assert-Exit 'Navigation saved-PNG verification'
Assert-Artifact
[void][IO.Directory]::CreateDirectory($delivery)
$candidate = Join-Path $delivery 'render-hud-0.2.7.jar'
if (Test-Path -LiteralPath $candidate) {
    if ((Get-FileHash -LiteralPath $candidate -Algorithm SHA256).Hash.ToLowerInvariant() -ne $hash) { throw 'Existing frozen candidate differs.' }
} else { Copy-Item -LiteralPath $artifactPath -Destination $candidate }
if ((Get-FileHash -LiteralPath $candidate -Algorithm SHA256).Hash.ToLowerInvariant() -ne $hash) { throw 'Frozen candidate differs.' }
Copy-Item -LiteralPath $OfflineChecks -Destination (Join-Path $delivery 'offline-checks.json')
$checksLog = Join-Path (Split-Path -Parent $OfflineChecks) $checks.log
Copy-Item -LiteralPath $checksLog -Destination (Join-Path $delivery 'project-checks.log')

$transform = "tools/production-smoke/run/0.19.5/transform-$tag"
$full = "tools/production-smoke/run/0.19.5/full-$tag"
$native = "build/native-$tag"
$visual = "build/visual-$tag"
$settings = "build/settings-$tag"
Write-Host "VALIDATION_STAGE transform $hash"
if (-not (Completed $transform)) {
    Assert-NoMinecraft
    & $Java tools/production-smoke/ProductionSmoke.java --jar $candidate --loader 0.19.5 --mode transform --offline --run-directory $transform *> (Join-Path $delivery 'transform.log')
    Assert-Exit 'Production transformation'
}
Write-Host 'VALIDATION_STAGE native-gui'
if (-not (Completed $native)) {
    Assert-NoMinecraft
    & ./tools/native-gui-smoke/Invoke-Evidence.ps1 -BaseArguments $baseline -Artifact $candidate -RunDirectory $native -Java $Java -TimeoutSeconds 600
}
& node ./tools/native-gui-smoke/Verify-Evidence.cjs "$native/evidence" $hash > "$native/evidence/native-independent-verification.json"
Assert-Exit 'Independent native GUI verification'
Write-Host 'VALIDATION_STAGE production-full'
if (-not (Completed $full)) {
    Assert-NoMinecraft
    & $Java tools/production-smoke/ProductionSmoke.java --jar $candidate --loader 0.19.5 --mode full --offline --timeout 600 --run-directory $full *> (Join-Path $delivery 'production-full.log')
    Assert-Exit 'Production full smoke'
}
Write-Host 'VALIDATION_STAGE visual-world-waypoints-packs-potions'
if (-not (Completed $visual)) {
    Assert-NoMinecraft
    & ./tools/inventory-pack-smoke/Invoke-Evidence.ps1 -BaseArguments $baseline -Artifact $candidate -Java $Java -RunDirectory $visual -TimeoutSeconds 1800 -ScenePrefixes '002-runtime-module-owners,style-hud-,style-world-,waypoint-web-,pack-preview-,visual-potion-,visual-fixture-cleanup' -JvmArguments @('-Drenderhud.evidence.sceneTimeoutSeconds=120', '-Drenderhud.evidence.settleMillis=5000') -AllowIncompleteCoverage
}
& py -3 ../tools/hud-style-runtime/verify.py "$visual/evidence" --require-artifact $hash --output "$visual/evidence/hud-independent-verification.json"
Assert-Exit 'Independent HUD pixels'
& py -3 ../tools/hud-style-runtime/verify-world.py "$visual/evidence" --require-artifact $hash --output "$visual/evidence/world-independent-verification.json"
Assert-Exit 'Independent world pixels'
& py -3 ../tools/pack-preview-runtime/verify.py "$visual/evidence" --require-artifact $hash --output "$visual/evidence/pack-independent-verification.json"
Assert-Exit 'Independent pack display pixels'
Write-Host 'VALIDATION_STAGE complete-settings-matrix'
if (-not (Completed $settings)) {
    Assert-NoMinecraft
    & ./tools/inventory-pack-smoke/Invoke-Evidence.ps1 -BaseArguments $baseline -Artifact $candidate -Java $Java -RunDirectory $settings -TimeoutSeconds 1800 -ScenePrefixes '002-runtime-module-owners,990-settings-runtime-,991-settings-runtime-' -JvmArguments @('-Drenderhud.moduleSettingsRuntimeEvidence=true', '-Drenderhud.moduleSettingsRuntimeEvidence.timeoutSeconds=900', '-Drenderhud.evidence.sceneTimeoutSeconds=960') -AllowIncompleteCoverage
}
& py -3 ../tools/module-settings-runtime/verify.py "$settings/evidence/module-settings-runtime/result.json" --require-native --require-artifact $hash *> "$settings/evidence/settings-independent-verification.txt"
Assert-Exit 'Independent exact-decimal settings verification'
Assert-Artifact
$archivePath = Join-Path $delivery 'accepted-runtime-archive'
if (-not (Test-Path -LiteralPath $archivePath)) {
    & ./tools/native-gui-delivery/Archive-Evidence.ps1 -Artifact $candidate -Destination $archivePath -Runs @("locker=$locker", "cosmetic-world=$cosmeticWorld", "navigation=$navigation", "native=$native", "transform=$transform", "production-full=$full", "visual=$visual", "settings=$settings")
}
$manifest = Get-Content -LiteralPath (Join-Path $archivePath 'archive.json') -Raw | ConvertFrom-Json
if ($manifest.artifactSha256 -ne $hash) { throw 'Archive artifact differs.' }
foreach ($entry in $manifest.files) {
    $file = Join-Path $archivePath $entry.file
    if ((Get-FileHash -LiteralPath $file -Algorithm SHA256).Hash.ToLowerInvariant() -ne $entry.sha256 -or (Get-Item -LiteralPath $file).Length -ne $entry.bytes) { throw "Archive receipt differs: $($entry.file)" }
}
[ordered]@{
    passed = $true; artifact = $candidate; artifactSha256 = $hash; bytes = (Get-Item -LiteralPath $candidate).Length;
    navigation = [IO.Path]::GetFullPath($navigation); native = [IO.Path]::GetFullPath($native);
    locker = [IO.Path]::GetFullPath($locker); cosmeticWorld = [IO.Path]::GetFullPath($cosmeticWorld);
    transform = [IO.Path]::GetFullPath($transform); productionFull = [IO.Path]::GetFullPath($full);
    visual = [IO.Path]::GetFullPath($visual); settings = [IO.Path]::GetFullPath($settings);
    installed = $false; completedAt = (Get-Date).ToString('o')
} | ConvertTo-Json -Depth 4 | Set-Content -LiteralPath (Join-Path $delivery 'validation.json') -Encoding utf8NoBOM
Write-Host "VALIDATION_COMPLETE $delivery $hash"
