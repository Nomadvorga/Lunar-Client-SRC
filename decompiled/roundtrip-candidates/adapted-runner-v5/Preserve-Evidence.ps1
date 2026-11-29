param([Parameter(Mandatory)][string[]]$Trials)
$ErrorActionPreference = 'Stop'
Set-StrictMode -Version Latest
$workspace = (Resolve-Path -LiteralPath (Join-Path $PSScriptRoot '../../..')).Path
$buildRoot = Join-Path $workspace 'fabric-mod/build/adapted-runner-v5-evidence'
$evidence = Join-Path $PSScriptRoot 'evidence'
if (Test-Path -LiteralPath $evidence) { throw 'Evidence destination must be new' }
$null = New-Item -ItemType Directory -Path $evidence
function Hash([string]$Path) { (Get-FileHash -LiteralPath $Path -Algorithm SHA256).Hash.ToLowerInvariant() }
function Json([string]$Path,$Value) { [IO.File]::WriteAllText($Path,($Value | ConvertTo-Json -Depth 80) + "`n") }
$members = [Collections.Generic.List[object]]::new()
$trialRecords = [Collections.Generic.List[object]]::new()
$zipPath = Join-Path $evidence 'trials.zip'
$stream = [IO.File]::Open($zipPath,[IO.FileMode]::CreateNew)
$zip = [IO.Compression.ZipArchive]::new($stream,[IO.Compression.ZipArchiveMode]::Create,$false)
try {
    foreach ($name in $Trials) {
        if ($name -cnotmatch '^trial-[0-9]+$') { throw 'Only explicitly named owned trial directories are accepted' }
        $root = Join-Path $buildRoot $name
        $testPath = Join-Path $root 'tests.json'
        $tests = ConvertFrom-Json -InputObject ([IO.File]::ReadAllText($testPath)) -AsHashtable -Depth 80
        Copy-Item -LiteralPath $testPath -Destination (Join-Path $evidence "$name-tests.json")
        $trialRecords.Add([ordered]@{name=$name;status=$tests.status;fresh_checks=$tests.fresh_checks;carried_checks=$tests.carried_checks;fixture_source_compilations=$tests.fixture_source_compilations;tests_sha256=(Hash $testPath);original_build_root=$root;archive_prefix="$name/"})
        foreach ($f in (Get-ChildItem -LiteralPath $root -Recurse -Force | Sort-Object FullName)) {
            if (($f.Attributes -band [IO.FileAttributes]::ReparsePoint) -ne 0) { throw 'Reparse evidence path' }
            if ($f.PSIsContainer) { continue }
            $entry = $name + '/' + [IO.Path]::GetRelativePath($root,$f.FullName).Replace('\','/')
            $before = Hash $f.FullName
            $member = $zip.CreateEntry($entry,[IO.Compression.CompressionLevel]::Optimal)
            $member.LastWriteTime = [DateTimeOffset]::new(2000,1,1,0,0,0,[TimeSpan]::Zero)
            $src = [IO.File]::OpenRead($f.FullName); $dst = $member.Open()
            try { $src.CopyTo($dst) } finally { $src.Dispose(); $dst.Dispose() }
            if ((Hash $f.FullName) -cne $before) { throw 'Evidence changed while archiving' }
            $members.Add([ordered]@{entry=$entry;sha256=$before;bytes=$f.Length})
        }
    }
} finally { $zip.Dispose(); $stream.Dispose() }
$verify = [IO.Compression.ZipFile]::OpenRead($zipPath)
try {
    if ($verify.Entries.Count -ne $members.Count) { throw 'Archive inventory count mismatch' }
    $map = @{}; foreach ($r in $members) { $map[$r.entry] = $r }
    foreach ($e in $verify.Entries) {
        if (-not $map.ContainsKey($e.FullName)) { throw 'Unexpected archive entry' }
        $s = $e.Open()
        try { $actual = [Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($s)).ToLowerInvariant() } finally { $s.Dispose() }
        if ($actual -cne $map[$e.FullName].sha256) { throw 'Archive member SHA mismatch' }
    }
} finally { $verify.Dispose() }
Json (Join-Path $evidence 'archive-members.json') ([ordered]@{schema='adapted-runner-v5-archive-inventory';archive='trials.zip';archive_sha256=(Hash $zipPath);all_members_rehashed=$true;member_count=$members.Count;class_member_count=@($members | Where-Object { $_.entry.EndsWith('.class',[StringComparison]::Ordinal) }).Count;files=@($members.ToArray())})
Json (Join-Path $evidence 'trials.json') ([ordered]@{schema='adapted-runner-v5-trial-index';trials=@($trialRecords.ToArray());recorded_paths_are_original_build_paths=$true;relocated_archive_is_not_a_reexecution=$true;real_client_trials=0;new_ordinary_match_entries=@();new_adapted_client_match_entries=@()})
$baseline = ConvertFrom-Json -InputObject ([IO.File]::ReadAllText((Join-Path $PSScriptRoot 'protected-baseline.json'))) -AsHashtable
$protectedRows = @($baseline.files | ForEach-Object { $after=Hash (Join-Path $workspace $_.path); [ordered]@{path=$_.path;before=$_.sha256;after=$after;unchanged=($after -ceq $_.sha256)} })
Json (Join-Path $PSScriptRoot 'protected-hashes.json') ([ordered]@{schema='adapted-runner-v5-protected-hashes';all_unchanged=(@($protectedRows | Where-Object { -not $_.unchanged }).Count -eq 0);files=$protectedRows})
if (@($protectedRows | Where-Object { -not $_.unchanged }).Count) { throw 'Protected inputs changed' }
Write-Output "Preserved $($members.Count) files; every archived SHA-256 verified."
