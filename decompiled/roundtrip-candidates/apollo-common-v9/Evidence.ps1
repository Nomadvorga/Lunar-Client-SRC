$ErrorActionPreference = 'Stop'
$script:Own = $PSScriptRoot
$script:Root = (Resolve-Path (Join-Path $PSScriptRoot '../../..')).Path
function Save-Json($Object, [string]$Path) {
    $Object | ConvertTo-Json -Depth 60 | Set-Content -LiteralPath $Path -Encoding utf8NoBOM
}
function Pin-Input([string]$Path, [string]$Role, [string]$Timing = 'before-substantive-read') {
    $resolved = (Resolve-Path -LiteralPath $Path).Path
    $pinPath = Join-Path $script:Own 'protected-hashes.json'
    if (Test-Path -LiteralPath $pinPath) { $data = Get-Content -Raw -LiteralPath $pinPath | ConvertFrom-Json -AsHashtable }
    else { $data = @{schema='protected-hashes-v1';created_utc=[DateTime]::UtcNow.ToString('o');observations=@();unavailable_environment_paths=@();timing_caveat='Current pins do not establish historical execution timing.'} }
    $hash = (Get-FileHash -LiteralPath $resolved -Algorithm SHA256).Hash.ToLowerInvariant()
    $existing = @($data.observations | Where-Object { $_.resolved_path -ieq $resolved })
    if ($existing.Count) {
        if ($existing[0].sha256 -ne $hash) { throw "Protected input changed: $resolved" }
        return $existing[0]
    }
    $item = Get-Item -LiteralPath $resolved
    $record = @{observed_path=$Path;resolved_path=$resolved;role=$Role;timing=$Timing;sha256=$hash;bytes=$item.Length;pin_utc=[DateTime]::UtcNow.ToString('o');file_mtime_utc=$item.LastWriteTimeUtc.ToString('o')}
    $data.observations += $record
    Save-Json $data $pinPath
    return $record
}
function Invoke-Proof([string]$Name, [string]$Executable, [string[]]$Argv, [string]$Role) {
    $dir=Join-Path $script:Own ('evidence/processes/'+$Name)
    if(Test-Path $dir) { throw "Invocation already exists: $Name" }
    New-Item -ItemType Directory -Path $dir -Force | Out-Null
    $exe=(Resolve-Path -LiteralPath $Executable).Path
    $null=Pin-Input $exe $Role
    $info=[System.Diagnostics.ProcessStartInfo]::new()
    $info.FileName=$exe
    $info.WorkingDirectory=$script:Root
    $info.UseShellExecute=$false
    $info.RedirectStandardOutput=$true
    $info.RedirectStandardError=$true
    foreach($a in $Argv) { $info.ArgumentList.Add($a) }
    foreach($k in @('JAVA_TOOL_OPTIONS','_JAVA_OPTIONS','JDK_JAVA_OPTIONS','CLASSPATH')) { $info.Environment.Remove($k) | Out-Null }
    $record=[ordered]@{name=$Name;role=$Role;executable=$exe;argv=$Argv;working_directory=$script:Root;start_utc=[DateTime]::UtcNow.ToString('o');removed_environment_keys=@('JAVA_TOOL_OPTIONS','_JAVA_OPTIONS','JDK_JAVA_OPTIONS','CLASSPATH');numeric_exit=$null}
    Save-Json $record (Join-Path $dir 'invocation.json')
    $p=[System.Diagnostics.Process]::new();$p.StartInfo=$info
    $null=$p.Start()
    $outTask=$p.StandardOutput.ReadToEndAsync();$errTask=$p.StandardError.ReadToEndAsync()
    $p.WaitForExit()
    [IO.File]::WriteAllText((Join-Path $dir 'stdout.txt'),$outTask.GetAwaiter().GetResult(),[Text.UTF8Encoding]::new($false))
    [IO.File]::WriteAllText((Join-Path $dir 'stderr.txt'),$errTask.GetAwaiter().GetResult(),[Text.UTF8Encoding]::new($false))
    $record.numeric_exit=$p.ExitCode;$record.end_utc=[DateTime]::UtcNow.ToString('o')
    $record.stdout_sha256=(Get-FileHash (Join-Path $dir 'stdout.txt')).Hash.ToLowerInvariant()
    $record.stderr_sha256=(Get-FileHash (Join-Path $dir 'stderr.txt')).Hash.ToLowerInvariant()
    Save-Json $record (Join-Path $dir 'invocation.json')
    return $record
}
function Save-CheckedArchive([string]$SourceDirectory,[string]$ArchivePath) {
    if(Test-Path $ArchivePath) { throw "Archive exists: $ArchivePath" }
    $base=(Resolve-Path $SourceDirectory).Path
    $files=@(Get-ChildItem -LiteralPath $base -Recurse -File | Sort-Object FullName)
    $expected=@{}
    $z=[IO.Compression.ZipFile]::Open($ArchivePath,[IO.Compression.ZipArchiveMode]::Create)
    try {
        foreach($f in $files) {
            $n=[IO.Path]::GetRelativePath($base,$f.FullName).Replace('\','/')
            $expected[$n]=@{entry=$n;sha256=(Get-FileHash $f.FullName).Hash.ToLowerInvariant();bytes=$f.Length}
            $null=[IO.Compression.ZipFileExtensions]::CreateEntryFromFile($z,$f.FullName,$n,[IO.Compression.CompressionLevel]::Optimal)
        }
    } finally { $z.Dispose() }
    $z=[IO.Compression.ZipFile]::OpenRead($ArchivePath)
    try {
        if($z.Entries.Count -ne $expected.Count) { throw 'Archive count mismatch' }
        foreach($entry in $z.Entries) {
            $s=$entry.Open();$ms=[IO.MemoryStream]::new()
            try { $s.CopyTo($ms);$bytes=$ms.ToArray() } finally { $s.Dispose();$ms.Dispose() }
            $hash=[Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($bytes)).ToLowerInvariant()
            if($hash -ne $expected[$entry.FullName].sha256 -or $bytes.Length -ne $expected[$entry.FullName].bytes) { throw 'Archive readback mismatch' }
        }
    } finally { $z.Dispose() }
    return @{path=$ArchivePath;sha256=(Get-FileHash $ArchivePath).Hash.ToLowerInvariant();bytes=(Get-Item $ArchivePath).Length;entries=@($expected.Values | Sort-Object entry);full_expanded_readback=$true}
}
