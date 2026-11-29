param(
    [Parameter(Mandatory = $true)][string]$SnapshotDirectory,
    [Parameter(Mandatory = $true)][string]$OutputFile,
    [string[]]$AdditionalIndex = @(),
    [switch]$RequireTracked,
    [string]$WorkspaceRoot = (Join-Path $PSScriptRoot '..\..\..')
)

$ErrorActionPreference = 'Stop'
Set-StrictMode -Version Latest
$workspace = (Resolve-Path -LiteralPath $WorkspaceRoot).Path
$snapshot = (Resolve-Path -LiteralPath $SnapshotDirectory).Path
$output = [IO.Path]::GetFullPath($OutputFile)
$separator = [IO.Path]::DirectorySeparatorChar
function Assert-Child([string]$Path, [string]$Root) {
    if (-not $Path.StartsWith($Root.TrimEnd($separator) + $separator, [StringComparison]::OrdinalIgnoreCase)) { throw "Path escapes its permitted root: $Path" }
    $current = $Path
    while ($current -and $current.Length -ge $Root.Length) {
        if ((Test-Path -LiteralPath $current) -and ((Get-Item -LiteralPath $current -Force).Attributes -band [IO.FileAttributes]::ReparsePoint)) { throw "Reparse point is not permitted: $current" }
        $current = Split-Path -Parent $current
    }
}
function Relative([string]$Path) { return [IO.Path]::GetRelativePath($workspace, $Path).Replace('\', '/') }
function Sha([string]$Path) { return (Get-FileHash -LiteralPath $Path -Algorithm SHA256).Hash.ToLowerInvariant() }
function Resolve-Saved([string]$Name) {
    if ([string]::IsNullOrWhiteSpace($Name) -or $Name -match '[\\:\x00-\x1f*?"<>|]' -or [IO.Path]::IsPathRooted($Name) -or @($Name.Split('/') | Where-Object { $_ -in @('', '.', '..') }).Count) { throw "Invalid saved relative path: $Name" }
    $path = [IO.Path]::GetFullPath((Join-Path $snapshot $Name))
    Assert-Child $path $snapshot
    if (-not (Test-Path -LiteralPath $path -PathType Leaf)) { throw "Missing saved file: $Name" }
    return $path
}
Assert-Child $snapshot (Join-Path $workspace 'fabric-mod/docs/deobfuscation/roundtrip/evidence')
Assert-Child $output (Join-Path $workspace 'fabric-mod/build')
if (Test-Path -LiteralPath $output) { throw 'Choose a new receipt path; existing evidence is never overwritten.' }
if ($AdditionalIndex.Count -gt 16) { throw 'At most 16 supplemental indices are supported.' }
$indexNames = @('index.json') + @($AdditionalIndex)
$indexSet = [Collections.Generic.HashSet[string]]::new([StringComparer]::OrdinalIgnoreCase)
$claims = [Collections.Generic.Dictionary[string,object]]::new([StringComparer]::OrdinalIgnoreCase)
$indices = [Collections.Generic.List[object]]::new()
$historicalTools = [Collections.Generic.List[object]]::new()
$schemas = @('original-roundtrip-evidence-v1', 'third-cycle-evidence-supplement-v1', 'third-cycle-checked-ledger-copies-v1', 'recovery-evidence-supplement-v1')
foreach ($name in $indexNames) { if (-not $indexSet.Add($name)) { throw 'Duplicate index path.' } }
foreach ($name in $indexNames) {
    $path = Resolve-Saved $name
    if ((Get-Item -LiteralPath $path).Length -gt 8MB) { throw 'Index exceeds the bounded metadata size.' }
    $index = Get-Content -LiteralPath $path -Raw | ConvertFrom-Json
    if ($index.schema -cnotin $schemas) { throw "Unsupported index schema: $($index.schema)" }
    if ($name -ceq 'index.json' -and $index.schema -cne 'original-roundtrip-evidence-v1') { throw 'The primary index must use original-roundtrip-evidence-v1.' }
    $indices.Add([pscustomobject]@{ path = $name; sha256 = Sha $path; schema = $index.schema })
    $files = @($index.files)
    if ($files.Count -lt 1 -or $files.Count -gt 10000) { throw 'Invalid saved artifact count.' }
    foreach ($file in $files) {
        $saved = Resolve-Saved $file.path
        if ($indexSet.Contains($file.path) -or $claims.ContainsKey($file.path)) { throw 'A saved path has duplicate or self-referential claims.' }
        $hash = if ($index.schema -ceq 'original-roundtrip-evidence-v1') { $file.saved_sha256 } else { $file.sha256 }
        if ($hash -cnotmatch '^[0-9a-f]{64}$') { throw 'Invalid saved SHA-256.' }
        if ((Sha $saved) -cne $hash) { throw "Saved artifact changed: $($file.path)" }
        $claims.Add($file.path, [pscustomobject]@{ path = $file.path; sha256 = $hash; index = $name })
    }
    if ($index.PSObject.Properties.Name -contains 'tools') {
        foreach ($tool in @($index.tools)) { $historicalTools.Add([pscustomobject]@{ path = $tool.path; recorded_sha256 = $tool.sha256; index = $name }) }
    }
}
$allFiles = [Collections.Generic.List[string]]::new()
$pending = [Collections.Generic.Stack[string]]::new()
$pending.Push($snapshot)
while ($pending.Count -gt 0) {
    foreach ($item in Get-ChildItem -LiteralPath $pending.Pop() -Force) {
        if ($item.Attributes -band [IO.FileAttributes]::ReparsePoint) { throw "Reparse point is not permitted: $($item.FullName)" }
        if ($item.PSIsContainer) { $pending.Push($item.FullName) }
        else {
            $name = [IO.Path]::GetRelativePath($snapshot, $item.FullName).Replace('\', '/')
            if (-not $indexSet.Contains($name) -and -not $claims.ContainsKey($name)) { throw "Saved file has no index claim: $name" }
            $allFiles.Add((Relative $item.FullName))
            if ($allFiles.Count -gt 10017) { throw 'Snapshot inventory exceeds its bound.' }
        }
    }
}
if ($allFiles.Count -ne $claims.Count + $indices.Count) { throw 'Saved file inventory is incomplete.' }
$gitHead = $null
if ($RequireTracked) {
    $gitHead = (git --no-pager -C $workspace rev-parse HEAD).Trim()
    if ($LASTEXITCODE -ne 0) { throw 'Cannot read the repository HEAD.' }
    $scope = Relative $snapshot
    $lines = @(git --no-pager -C $workspace --literal-pathspecs -c core.quotepath=false ls-files --stage -- $scope)
    if ($LASTEXITCODE -ne 0) { throw 'Cannot inspect the Git index.' }
    $objects = [Collections.Generic.Dictionary[string,string]]::new([StringComparer]::Ordinal)
    foreach ($line in $lines) {
        if ($line -notmatch '^100(?:644|755) ([0-9a-f]{40,64}) 0\t(.+)$') { throw 'Unexpected Git index entry or unmerged path.' }
        $objects.Add($Matches[2], $Matches[1])
    }
    $raw = @($allFiles.ToArray() | git --no-pager -C $workspace hash-object --no-filters --stdin-paths)
    if ($LASTEXITCODE -ne 0 -or $raw.Count -ne $allFiles.Count) { throw 'Cannot hash raw saved files for Git comparison.' }
    for ($i = 0; $i -lt $allFiles.Count; $i++) {
        $name = $allFiles[$i]
        if (-not $objects.ContainsKey($name) -or $objects[$name] -cne $raw[$i]) { throw "Saved bytes are untracked or differ from the Git index: $name" }
    }
    if ($objects.Count -ne $allFiles.Count) { throw 'The Git index contains a missing saved file.' }
}
foreach ($entry in $indices) { if ((Sha (Resolve-Saved $entry.path)) -cne $entry.sha256) { throw 'An index changed during verification.' } }
foreach ($entry in $claims.Values) { if ((Sha (Resolve-Saved $entry.path)) -cne $entry.sha256) { throw 'A saved artifact changed during verification.' } }
$receipt = [ordered]@{
    schema = 'recovery-snapshot-integrity-v1'; status = 'SAVED_BYTES_VERIFIED'
    snapshot = Relative $snapshot; verifier_sha256 = Sha $PSCommandPath
    indices = @($indices.ToArray()); verified_saved_files = $claims.Count; total_files = $allFiles.Count
    git_index_bytes_verified = [bool]$RequireTracked; observed_git_head = $gitHead
    historical_tool_records = @($historicalTools.ToArray()); historical_tools_reexecuted = $false
    source_compilation_repeated = $false; oracle_execution_repeated = $false
    strict_match_proven = $false; runtime_tested = $false; whole_client_parity = $false
    limits = 'Checks exact saved bytes against the supplied indices, complete file coverage and optionally current Git-index bytes. Indices are provenance records, not independent authentication. Does not replay compilation, the structural oracle or runtime tests, and does not require historical tool sources to remain unchanged.'
}
$parent = Split-Path -Parent $output
if (-not (Test-Path -LiteralPath $parent)) { [void](New-Item -ItemType Directory -Path $parent -Force) }
$json = ($receipt | ConvertTo-Json -Depth 12) + "`n"
$stream = [IO.File]::Open($output, [IO.FileMode]::CreateNew, [IO.FileAccess]::Write, [IO.FileShare]::None)
try { $bytes = [Text.UTF8Encoding]::new($false).GetBytes($json); $stream.Write($bytes, 0, $bytes.Length) } finally { $stream.Dispose() }
Write-Output "Saved snapshot verified: $($claims.Count) artifacts, $($indices.Count) indices; receipt=$output"
