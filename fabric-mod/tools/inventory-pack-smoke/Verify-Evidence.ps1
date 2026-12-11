[CmdletBinding()]
param(
    [Parameter(Mandatory)][string] $Directory,
    [Parameter(Mandatory)][ValidatePattern('^[0-9a-f]{64}$')][string] $ArtifactSha256,
    [ValidatePattern('^[0-9a-f]{64}$')][string] $MembershipSha256,
    [switch] $AllowIncompleteCoverage
)
$ErrorActionPreference = 'Stop'
Set-StrictMode -Version Latest
$directoryPath = (Resolve-Path -LiteralPath $Directory).Path
$report = Get-Content -LiteralPath (Join-Path $directoryPath 'result.json') -Raw | ConvertFrom-Json
if (-not $report.finished -or -not $report.assertionsPassed) { throw 'Evidence did not complete all planned scenes and assertions.' }
if ($report.development -or $report.runtimeNamespace -ne 'intermediary') { throw 'Expected a production intermediary Fabric client.' }
if ($report.artifactSha256 -ne $ArtifactSha256) { throw 'Report artifact identity differs from the launched artifact.' }
if (-not $report.catalogCoverage.loaded) { throw 'No source catalog was attached to this run.' }
if ($report.catalogCoverage.requiredModules -ne 85 -or $report.catalogCoverage.membershipSha256 -notmatch '^[0-9a-f]{64}$') { throw 'Expected the accepted 85-module source-import scope and its membership hash.' }
if ($MembershipSha256 -and $report.catalogCoverage.membershipSha256 -ne $MembershipSha256) { throw 'Report source-import membership differs from the frozen launch input.' }
if (@($report.catalogCoverage.modules | Where-Object { $_.required }).Count -ne 85) { throw 'Required catalog rows differ from accepted source-import scope.' }
$owners = Get-Content -LiteralPath (Join-Path $directoryPath 'runtime-owners.json') -Raw | ConvertFrom-Json
if ($owners.required -ne 85 -or $owners.importedOwners -ne 85 -or $owners.nativeOwners -ne 99) { throw 'Expected 85 actual imported owners plus 14 native children.' }
if (@($owners.missing).Count -or @($owners.unexpected).Count -or @($owners.duplicate).Count) { throw 'Native registry contains missing, unexpected or duplicate owners.' }
if (@($owners.owners | Where-Object { $_.id -eq 'armor-status' }).Count -ne 1 -or @($owners.owners | Where-Object { $_.id -eq 'armorstatus' }).Count) { throw 'Expected one canonical armor-status owner.' }
if ($report.scenes.Count -ne $report.plannedScenes -or $report.scenes.Count -lt 1) { throw 'Planned scene count differs from the completed scene count.' }
$seen = [Collections.Generic.HashSet[string]]::new()
foreach ($scene in $report.scenes) {
    if ($scene.status -ne 'passed' -or -not $seen.Add($scene.id)) { throw "Failed or duplicate scene: $($scene.id)" }
    $shot = $scene.screenshot
    if ($shot.file -notmatch '^[a-z0-9][a-z0-9-]*\.png$') { throw "Unsafe screenshot filename: $($shot.file)" }
    $image = Join-Path $directoryPath $shot.file
    if ((Get-FileHash -LiteralPath $image -Algorithm SHA256).Hash.ToLowerInvariant() -ne $shot.sha256) { throw "Screenshot hash differs: $image" }
    $bytes = [IO.File]::ReadAllBytes($image)
    if ($bytes.Length -lt 24 -or [Convert]::ToHexString($bytes[0..7]) -ne '89504E470D0A1A0A') { throw "Invalid PNG: $image" }
    $widthBytes = [byte[]]$bytes[16..19]; $heightBytes = [byte[]]$bytes[20..23]
    [Array]::Reverse($widthBytes); [Array]::Reverse($heightBytes)
    $width = [BitConverter]::ToInt32($widthBytes, 0); $height = [BitConverter]::ToInt32($heightBytes, 0)
    $controlledHud = $shot.PSObject.Properties.Name -contains 'controlledHudBackdrop' -and $shot.controlledHudBackdrop
    $validControlledHud = ($scene.id -like 'style-hud-*' -and $scene.screen -eq 'dev.renderhud.client.HudStyleRuntimeEvidence$ProbeScreen') -or
        ($scene.id -like 'pack-preview-*' -and $scene.screen -eq 'dev.renderhud.client.PackPreviewRuntimeEvidence$ProbeScreen')
    if ($controlledHud -and -not $validControlledHud) {
        throw "Unexpected controlled HUD backdrop: $image"
    }
    $minimumColors = if ($controlledHud) { 2 } else { 8 }
    if ($width -ne $shot.width -or $height -ne $shot.height -or $width -lt 320 -or $height -lt 200 -or $shot.sampledColors -lt $minimumColors) { throw "Invalid framebuffer dimensions/colors: $image" }
}
if (@($report.assertions | Where-Object { -not $_.passed }).Count) { throw 'Report contains a failed assertion.' }
Write-Host "Verified $($report.scenes.Count) real-framebuffer PNG receipts and $($report.assertions.Count) assertions."
if ($report.blockers.Count) {
    Write-Host "Coverage remains blocked in $($report.blockers.Count) recorded cases; completeCoverage=$($report.completeCoverage)."
    if (-not $AllowIncompleteCoverage) { throw "Incomplete all-module coverage; inspect $(Join-Path $directoryPath 'result.json')." }
} elseif (-not $report.passed -or -not $report.completeCoverage) { throw 'Report has no blockers but does not claim completed coverage.' }
