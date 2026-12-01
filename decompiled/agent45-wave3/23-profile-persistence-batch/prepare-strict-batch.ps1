param()

$ErrorActionPreference = 'Stop'
Set-StrictMode -Version Latest
$repo = [IO.Path]::GetFullPath((Join-Path $PSScriptRoot '..\..\..'))
$task = $PSScriptRoot
$build = Join-Path $repo 'fabric-mod/build/agent45-wave3/23-profile-persistence-batch'
$probePath = Join-Path $task 'evidence/individual-probes.json'
$inputPinsPath = Join-Path $task 'evidence/input-pins.json'
$jarPath = Join-Path $repo 'lunar-original.jar'
$emittedRoot = Join-Path $build 'eligible-plain/classes'
$manifestPath = Join-Path $task 'evidence/strict-closures.json'
[void][Reflection.Assembly]::LoadWithPartialName('System.IO.Compression.FileSystem')
$zip = [IO.Compression.ZipFile]::OpenRead($jarPath)
try {
    $probe = Get-Content -LiteralPath $probePath -Raw | ConvertFrom-Json
    $inputPins = Get-Content -LiteralPath $inputPinsPath -Raw | ConvertFrom-Json
    $sourceBySlot = @{}
    foreach ($source in $inputPins.sourceCopies) { $sourceBySlot[[int]$source.slot] = $source }
    $eligible = @($probe.rows | Where-Object { $_.compileExit -eq 0 -and @($_.emitted).Count -eq 1 })
    if ($eligible.Count -eq 0) { throw 'No complete individual candidate emits are available.' }
    $manifestClosures = [Collections.Generic.List[object]]::new()
    $closureChecks = [Collections.Generic.List[object]]::new()

    foreach ($row in $eligible) {
        $owner = [string]$row.owner
        $entry = "$owner.class"
        $matches = @($row.emitted | Where-Object { $_.entry -ceq $entry })
        if ($matches.Count -ne 1) { throw "Slot $($row.slot) did not emit its exact expected owner entry." }
        $originalOwnerSet = @($zip.Entries | Where-Object {
            $_.FullName -ceq $entry -or $_.FullName.StartsWith("$owner`$", [StringComparison]::Ordinal) -and $_.FullName.EndsWith('.class', [StringComparison]::Ordinal)
        } | ForEach-Object { $_.FullName } | Sort-Object)
        if ($originalOwnerSet.Count -ne 1 -or $originalOwnerSet[0] -cne $entry) {
            throw "Slot $($row.slot) original owner closure is not a singleton: $($originalOwnerSet -join ', ')"
        }
        $sourceClass = Join-Path $repo ([string]$matches[0].buildPath)
        $actualHash = (Get-FileHash -LiteralPath $sourceClass -Algorithm SHA256).Hash.ToLowerInvariant()
        if ($actualHash -cne [string]$matches[0].sha256) { throw "Slot $($row.slot) emitted hash drift." }
        $destination = Join-Path $emittedRoot ($entry.Replace('/', [IO.Path]::DirectorySeparatorChar))
        if (Test-Path -LiteralPath $destination) { throw "Refusing overwrite: $destination" }
        [void](New-Item -ItemType Directory -Path (Split-Path -Parent $destination) -Force)
        [IO.File]::Copy($sourceClass, $destination, $false)
        $manifestClosures.Add([pscustomobject]@{
            id = ('migration-slot-{0:D2}' -f [int]$row.slot)
            entries = @([pscustomobject]@{ entry = $entry; sha256 = $actualHash })
        })
        $closureChecks.Add([pscustomobject]@{ slot = [int]$row.slot; entry = $entry; originalOwnerClosure = $originalOwnerSet; emittedEntry = $matches[0].entry; emittedBytes = [int]$matches[0].bytes; emittedSha256 = $actualHash; source = [string]$row.source })
    }

    $manifest = [pscustomobject]@{ schema = 'batch-emitted-closures-v1'; closures = @($manifestClosures.ToArray()) }
    [IO.File]::WriteAllText($manifestPath, (ConvertTo-Json -InputObject $manifest -Depth 20) + [Environment]::NewLine, [Text.UTF8Encoding]::new($false))
    $closureReport = [pscustomobject]@{
        schema = 'profile-persistence-original-closure-check-v1'
        originalJar = 'lunar-original.jar'
        originalJarSha256 = (Get-FileHash -LiteralPath $jarPath -Algorithm SHA256).Hash.ToLowerInvariant()
        status = 'ALL_SELECTED_OWNER_CLOSURES_COMPLETE'
        selected = $closureChecks.ToArray()
    }
    $closureReport | ConvertTo-Json -Depth 20 | Set-Content -LiteralPath (Join-Path $task 'evidence/original-owner-closures.json') -Encoding utf8
    [pscustomobject]@{ selected = $closureChecks.Count; manifest = 'decompiled/agent45-wave3/23-profile-persistence-batch/evidence/strict-closures.json'; closures = $closureChecks.ToArray() } | ConvertTo-Json -Depth 20
}
finally { $zip.Dispose() }
