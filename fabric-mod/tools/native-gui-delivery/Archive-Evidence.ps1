[CmdletBinding()]
param(
    [Parameter(Mandatory)][string] $Artifact,
    [Parameter(Mandatory)][string] $Destination,
    # Entries are archive-label=completed-run-directory. Entire game directories are excluded.
    [Parameter(Mandatory)][string[]] $Runs
)
$ErrorActionPreference = 'Stop'
Set-StrictMode -Version Latest
$project = [IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../..'))
$artifactPath = (Resolve-Path -LiteralPath $Artifact).Path
$artifactHash = (Get-FileHash -LiteralPath $artifactPath -Algorithm SHA256).Hash.ToLowerInvariant()
$destinationPath = [IO.Path]::GetFullPath($Destination)
if (Test-Path -LiteralPath $destinationPath) { throw "Choose a new archive directory: $destinationPath" }
$entries = [Collections.Generic.List[object]]::new()
$sources = [Collections.Generic.List[object]]::new()
$labels = [Collections.Generic.HashSet[string]]::new()
$validated = [Collections.Generic.List[object]]::new()
function Copy-Receipt([string] $Source, [string] $Relative) {
    $target = Join-Path $destinationPath $Relative
    [void][IO.Directory]::CreateDirectory([IO.Path]::GetDirectoryName($target))
    Copy-Item -LiteralPath $Source -Destination $target
    $sourceHash = (Get-FileHash -LiteralPath $Source -Algorithm SHA256).Hash.ToLowerInvariant()
    if ((Get-FileHash -LiteralPath $target -Algorithm SHA256).Hash.ToLowerInvariant() -ne $sourceHash) {
        throw "Archive copy differs: $Relative"
    }
    $entries.Add([ordered]@{
        file = $Relative.Replace('\', '/'); source = [IO.Path]::GetRelativePath($project, $Source).Replace('\', '/');
        sha256 = $sourceHash; bytes = (Get-Item -LiteralPath $target).Length
    })
}
foreach ($entry in $Runs) {
    $separator = $entry.IndexOf('=')
    if ($separator -lt 1) { throw 'Runs entries must be label=directory.' }
    $label = $entry.Substring(0, $separator)
    if ($label -notmatch '^[a-z][a-z0-9-]*$' -or -not $labels.Add($label)) { throw "Invalid/duplicate archive label: $label" }
    $run = (Resolve-Path -LiteralPath $entry.Substring($separator + 1)).Path
    $reportPath = Join-Path $run 'result.json'
    if (-not (Test-Path -LiteralPath $reportPath -PathType Leaf)) { $reportPath = Join-Path $run 'evidence/result.json' }
    $report = Get-Content -LiteralPath $reportPath -Raw | ConvertFrom-Json
    if ($report.artifactSha256 -ne $artifactHash) { throw "Run artifact hash differs: $label" }
    $hasAssertions = $report.PSObject.Properties.Name -contains 'assertionsPassed'
    if (($hasAssertions -and (-not $report.finished -or -not $report.assertionsPassed)) -or
        (-not $hasAssertions -and -not $report.passed)) { throw "Run did not pass its checks: $label" }
    if ($hasAssertions -or $report.PSObject.Properties.Name -contains 'plannedSceneCount' -or
            $report.PSObject.Properties.Name -contains 'plannedScenes' -or
            (Test-Path -LiteralPath (Join-Path $run 'process.json'))) {
        $process = Get-Content -LiteralPath (Join-Path $run 'process.json') -Raw | ConvertFrom-Json
        if ($process.artifactSha256 -ne $artifactHash -or $process.timedOut -or $process.exitCode -ne 0) {
            throw "Runtime process did not complete for this artifact: $label"
        }
    } elseif ($report.PSObject.Properties.Name -contains 'timedOut') {
        if ($report.timedOut -or $report.exitCode -ne 0) { throw "Smoke process did not complete: $label" }
    }
    $validated.Add(@{ label = $label; run = $run })
}
# Validate every input before creating a destination or copying any receipts.
foreach ($entry in $validated) {
    $label = $entry.label
    $run = $entry.run
    $sources.Add([ordered]@{ label = $label; directory = [IO.Path]::GetRelativePath($project, $run).Replace('\', '/') })
    foreach ($name in @('launch.json', 'process.json', 'result.json', 'artifact.json', 'transform-result.json')) {
        $file = Join-Path $run $name
        if (Test-Path -LiteralPath $file -PathType Leaf) { Copy-Receipt $file "$label/$name" }
    }
    foreach ($relative in @('evidence', 'game/menu-smoke')) {
        $directory = Join-Path $run $relative
        if (-not (Test-Path -LiteralPath $directory -PathType Container)) { continue }
        foreach ($file in Get-ChildItem -LiteralPath $directory -File -Recurse | Sort-Object FullName) {
            if ($file.Extension -notin @('.json', '.png', '.html', '.sha256', '.txt', '.md')) { continue }
            Copy-Receipt $file.FullName "$label/$relative/$([IO.Path]::GetRelativePath($directory, $file.FullName))"
        }
    }
}
if (-not $entries.Count) { throw 'No evidence receipts were found.' }
$manifest = [ordered]@{
    artifact = [IO.Path]::GetFileName($artifactPath);
    artifactSha256 = $artifactHash;
    bytes = (Get-Item -LiteralPath $artifactPath).Length; archivedAt = (Get-Date).ToString('o');
    runs = $sources; files = $entries
}
$manifest | ConvertTo-Json -Depth 8 | Set-Content -LiteralPath (Join-Path $destinationPath 'archive.json') -Encoding utf8NoBOM
Write-Host "Archived $($entries.Count) byte-verified receipts in $destinationPath"
