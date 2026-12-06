param(
    [Parameter(Mandatory = $true)][string[]]$Modules,
    [string]$Delivery = 'inventory-pack-20261206',
    [switch]$VerifyOnly,
    [switch]$PrepareFixtures,
    [string]$FixtureRoot
)

# Payloads come from either the exact audited ZIP or a separately pinned accepted source snapshot.
$ErrorActionPreference = 'Stop'
Set-StrictMode -Version Latest
Add-Type -AssemblyName System.IO.Compression
$projectRoot = [IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../..'))
$registry = Get-Content -LiteralPath (Join-Path $PSScriptRoot 'deliveries.json') -Raw | ConvertFrom-Json
$candidates = @($registry.deliveries | Where-Object { $_.id -eq $Delivery })
if ($candidates.Count -ne 1) { throw "Unknown or duplicate audited delivery: $Delivery" }
$definition = $candidates[0]
if ($Delivery -notmatch '^[a-z0-9-]+$') { throw 'Invalid delivery ID' }
$selected = @($Modules | ForEach-Object { $_.Split(',') } | Sort-Object -Unique)
if (-not $selected.Count) { throw 'An explicit module list is required' }
foreach ($module in $selected) {
    if ($module -notmatch '^[a-z0-9-]+$' -or $module -notin $definition.modules) {
        throw "Module is not approved in delivery ${Delivery}: $module"
    }
}
if ($VerifyOnly -and $PrepareFixtures) { throw 'Choose either verification or fixture preparation' }
if ($definition.PSObject.Properties.Name -contains 'type' -and $definition.type -eq 'verified-tree-snapshot') {
    $nodeArguments = @((Join-Path $PSScriptRoot 'Import-VerifiedSnapshot.cjs'), '--delivery', $Delivery, '--modules', ($selected -join ','))
    if ($VerifyOnly) { $nodeArguments += '--verify-only' }
    if ($PrepareFixtures) { $nodeArguments += @('--prepare-fixtures', '--fixture-root', $FixtureRoot) }
    & node @nodeArguments
    if ($LASTEXITCODE -ne 0) { throw "Verified snapshot import failed: $Delivery" }
    return
}

function Hash-Bytes([byte[]]$Bytes) {
    return [Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($Bytes)).ToLowerInvariant()
}
function Read-PinnedFile([string]$Path, [string]$Expected) {
    $bytes = [IO.File]::ReadAllBytes($Path)
    if ((Hash-Bytes $bytes) -ne $Expected) { throw "Pinned input SHA-256 mismatch: $Path" }
    return ,$bytes
}
function Check-RelativePath([string]$Path) {
    if (-not $Path -or $Path.Contains('\') -or $Path.StartsWith('/') -or
        $Path -match '(^|/)\.\.?(/|$)' -or $Path.Contains(':')) {
        throw "Unsafe archive/manifest path: $Path"
    }
}
function Write-Payload([string]$Target, [byte[]]$Bytes) {
    $targetPath = Join-Path $projectRoot $Target
    if (Test-Path -LiteralPath $targetPath) {
        if ((Hash-Bytes ([IO.File]::ReadAllBytes($targetPath))) -ne (Hash-Bytes $Bytes)) {
            throw "Refusing to replace a different existing payload: $Target"
        }
    } elseif ($VerifyOnly) {
        throw "Missing imported payload: $Target"
    } else {
        [IO.Directory]::CreateDirectory([IO.Path]::GetDirectoryName($targetPath)) | Out-Null
        [IO.File]::WriteAllBytes($targetPath, $Bytes)
    }
}

$deliveryRoot = [IO.Path]::GetFullPath((Join-Path $projectRoot $definition.root))
$archivePath = Join-Path $deliveryRoot $definition.archive
$archiveBytes = Read-PinnedFile $archivePath $definition.archiveSha256
$resultBytes = Read-PinnedFile (Join-Path $deliveryRoot $definition.result) $definition.resultSha256
$auditBytes = Read-PinnedFile (Join-Path $projectRoot $definition.finalAudit) $definition.finalAuditSha256
$result = [Text.Encoding]::UTF8.GetString($resultBytes).TrimStart([char]0xfeff) | ConvertFrom-Json
$audit = [Text.Encoding]::UTF8.GetString($auditBytes).TrimStart([char]0xfeff) | ConvertFrom-Json
if ($audit.status -ne $definition.finalAuditStatus -or
    $audit.compositionSha256 -ne $definition.resultSha256 -or
    $audit.archiveSha256 -ne $definition.archiveSha256 -or
    $result.archiveSha256 -ne $definition.archiveSha256 -or
    $result.manifestSha256 -ne $definition.manifestSha256 -or
    $result.originalClassesIncluded -ne $false -or $result.originalClassesExecuted -ne $false) {
    throw 'Delivery/result/final-audit contract mismatch'
}

$memory = [IO.MemoryStream]::new($archiveBytes, $false)
$zip = [IO.Compression.ZipArchive]::new($memory, [IO.Compression.ZipArchiveMode]::Read)
try {
    $entries = [Collections.Generic.Dictionary[string, object]]::new([StringComparer]::Ordinal)
    foreach ($entry in $zip.Entries) {
        Check-RelativePath $entry.FullName
        if ($entry.FullName.EndsWith('/')) { continue }
        if ($entry.FullName -match '(?i)\.(class|jar|zip)$') { throw "Binary payload forbidden: $($entry.FullName)" }
        if ($entries.ContainsKey($entry.FullName)) { throw "Duplicate ZIP entry: $($entry.FullName)" }
        $stream = $entry.Open()
        $buffer = [IO.MemoryStream]::new()
        try { $stream.CopyTo($buffer); $entries.Add($entry.FullName, $buffer.ToArray()) }
        finally { $stream.Dispose(); $buffer.Dispose() }
    }
    if (-not $entries.ContainsKey($definition.manifest)) { throw 'Missing source manifest' }
    $manifestBytes = [byte[]]$entries[$definition.manifest]
    if ((Hash-Bytes $manifestBytes) -ne $definition.manifestSha256) { throw 'Archive manifest SHA-256 mismatch' }
    $manifest = [Text.Encoding]::UTF8.GetString($manifestBytes).TrimStart([char]0xfeff) | ConvertFrom-Json
    $knownPaths = [Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
    foreach ($input in $manifest.files) {
        Check-RelativePath $input.path
        if (-not $knownPaths.Add($input.path)) { throw "Duplicate manifest input: $($input.path)" }
        if (-not $entries.ContainsKey($input.path) -or (Hash-Bytes $entries[$input.path]) -ne $input.sha256) {
            throw "Archive entry SHA-256 mismatch: $($input.path)"
        }
    }
    if ($entries.Count -ne $knownPaths.Count + 1 -or $knownPaths.Count -ne $result.selectedFiles) {
        throw 'ZIP entries are not exactly the audited manifest plus manifest file'
    }
    foreach ($entryPath in $entries.Keys) {
        if ($entryPath -ne $definition.manifest -and -not $knownPaths.Contains($entryPath)) {
            throw "Unmanifested entry: $entryPath"
        }
    }
    if ($PrepareFixtures) {
        if (-not $FixtureRoot) { throw 'FixtureRoot is required for fixture preparation' }
        $fixturePath = [IO.Path]::GetFullPath($(if ([IO.Path]::IsPathRooted($FixtureRoot)) { $FixtureRoot } else { Join-Path $projectRoot $FixtureRoot }))
        $allowedRoot = [IO.Path]::GetFullPath((Join-Path $projectRoot 'build/portable-modules/fixtures')) + [IO.Path]::DirectorySeparatorChar
        if (-not $fixturePath.StartsWith($allowedRoot, [StringComparison]::OrdinalIgnoreCase)) {
            throw 'Fixtures must be prepared beneath build/portable-modules/fixtures/'
        }
        # These source/text authorities are inert fixtures, never a compiler source root.
        foreach ($entryPath in $entries.Keys) {
            $destination = Join-Path $fixturePath $entryPath
            [IO.Directory]::CreateDirectory([IO.Path]::GetDirectoryName($destination)) | Out-Null
            [IO.File]::WriteAllBytes($destination, $entries[$entryPath])
        }
        Write-Output "Prepared $($entries.Count) hash-verified fixture entries: $fixturePath"
        return
    }

    $files = [Collections.Generic.List[object]]::new()
    $suites = [Collections.Generic.List[object]]::new()
    foreach ($input in @($manifest.files | Sort-Object path)) {
        $path = [string]$input.path
        $kind = $null
        $target = $null
        $owner = $null
        if ($path -match '^([^/]+)/src/main/java/(dev/lunarmodules/.+\.java)$' -and $matches[1] -in $definition.sharedRoots) {
            $kind = 'production'; $owner = 'shared'; $target = 'src/main/java/' + $matches[2]
        } elseif ($path -match '^modules/([^/]+)/src/main/java/(dev/lunarmodules/.+\.java)$' -and $matches[1] -in $selected) {
            $kind = 'production'; $owner = $matches[1]; $target = 'src/main/java/' + $matches[2]
        } elseif ($path -match '^([^/]+)/src/test/(.+)$' -and $matches[1] -in $definition.sharedRoots) {
            $kind = 'test'; $owner = 'shared'; $target = "tools/inventory-pack/tests/$Delivery/" + $path
        } elseif ($path -match '^modules/([^/]+)/src/test/(.+)$' -and $matches[1] -in $selected) {
            $kind = 'test'; $owner = $matches[1]; $target = "tools/inventory-pack/tests/$Delivery/" + $path
        } elseif ($path -match '^resources/assets/([^/]+)/(.+)$' -and $matches[1] -in $definition.resourceNamespaces) {
            $kind = 'resource'; $owner = 'shared'
            # Own lunar/conversion directly. Preserve Minecraft namespaced inputs in a separate build input.
            $target = if ($matches[1] -eq 'minecraft') {
                'tools/inventory-pack/resources/' + $path.Substring('resources/'.Length)
            } else { 'src/main/resources/' + $path.Substring('resources/'.Length) }
        }
        if (-not $target) { continue }
        $payload = [byte[]]$entries[$path]
        $files.Add([ordered]@{ source = $path; target = $target; sha256 = $input.sha256; kind = $kind; module = $owner })
        if ($kind -eq 'test' -and $path.EndsWith('.java')) {
            $text = [Text.Encoding]::UTF8.GetString($payload)
            if ($text -match 'public\s+static\s+void\s+main\s*\(') {
                if ($text -notmatch '(?m)^\s*package\s+([\w.]+)\s*;') { throw "Test lacks package: $path" }
                $className = $matches[1] + '.' + [IO.Path]::GetFileNameWithoutExtension($path)
                $workingDirectory = $path.Substring(0, $path.IndexOf('/src/test/'))
                $acceptedTest = @($result.tests | Where-Object { $_.class -eq $className })
                if ($acceptedTest.Count -ne 1) { throw "Test main is not covered by this accepted export: $className" }
                $suites.Add([ordered]@{ className = $className; module = $owner; workingDirectory = $workingDirectory; acceptedChecks = $acceptedTest[0].checks })
            }
        }
    }
    foreach ($module in $selected) {
        if (-not @($files | Where-Object { $_.module -eq $module -and $_.kind -eq 'production' }).Count) {
            throw "No readable production sources selected for module: $module"
        }
    }
    # Preflight every destination before writing anything; differing local work always stops the import.
    foreach ($file in $files) {
        $destination = Join-Path $projectRoot $file.target
        if (Test-Path -LiteralPath $destination) {
            if ((Hash-Bytes ([IO.File]::ReadAllBytes($destination))) -ne $file.sha256) {
                throw "Refusing to replace a different existing payload: $($file.target)"
            }
        } elseif ($VerifyOnly) { throw "Missing imported payload: $($file.target)" }
    }
    foreach ($file in $files) { Write-Payload $file.target $entries[$file.source] }
    $provenance = "tools/inventory-pack/provenance/$Delivery/"
    Write-Payload ($provenance + 'result.json') $resultBytes
    Write-Payload ($provenance + 'final-audit.json') $auditBytes
    Write-Payload ($provenance + 'DELIVERY-INPUTS.json') $manifestBytes
    foreach ($module in $selected) {
        $declarationPath = "modules/$module/LOCAL-GAPS.json"
        if ($entries.ContainsKey($declarationPath)) {
            Write-Payload ($provenance + $module + '-LOCAL-GAPS.json') $entries[$declarationPath]
        }
    }
    $report = [ordered]@{
        schemaVersion = 1
        delivery = $Delivery
        modules = $selected
        archiveSha256 = $definition.archiveSha256
        resultSha256 = $definition.resultSha256
        manifestSha256 = $definition.manifestSha256
        finalAuditSha256 = $definition.finalAuditSha256
        archiveEntriesVerified = $entries.Count
        sourcePayloadsModified = $false
        originalClassesIncluded = $false
        sourceFidelityLimits = 'Accepted portable policies only; consult preserved LOCAL-GAPS declarations. No runtime or pixel parity claim.'
        productionSourceCount = @($files | Where-Object { $_.kind -eq 'production' }).Count
        testJavaSourceCount = @($files | Where-Object { $_.kind -eq 'test' -and $_.target.EndsWith('.java') }).Count
        selectedResourceCount = @($files | Where-Object { $_.kind -eq 'resource' }).Count
        suites = @($suites)
        files = @($files)
    }
    $json = ($report | ConvertTo-Json -Depth 10) + "`n"
    $reportPath = Join-Path $PSScriptRoot ('imports/' + $Delivery + '_' + ($selected -join '_') + '.json')
    if ($VerifyOnly) {
        if (-not (Test-Path -LiteralPath $reportPath) -or [IO.File]::ReadAllText($reportPath) -ne $json) {
            throw 'Import manifest differs from the current audited selection; reimport explicitly'
        }
    } else {
        [IO.Directory]::CreateDirectory([IO.Path]::GetDirectoryName($reportPath)) | Out-Null
        [IO.File]::WriteAllText($reportPath, $json, [Text.UTF8Encoding]::new($false))
    }
    Write-Output "$($report.productionSourceCount) production / $($report.testJavaSourceCount) test Java / $($report.selectedResourceCount) resources / $($suites.Count) suites; $($entries.Count) ZIP entries verified; $($selected -join ', ')"
} finally {
    $zip.Dispose()
    $memory.Dispose()
}
