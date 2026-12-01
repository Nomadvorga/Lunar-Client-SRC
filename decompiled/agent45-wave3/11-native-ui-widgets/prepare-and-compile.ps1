param(
    [string]$RepositoryRoot = [IO.Path]::GetFullPath((Join-Path $PSScriptRoot '..\..\..'))
)

$ErrorActionPreference = 'Stop'
Set-StrictMode -Version Latest
$PSNativeCommandUseErrorActionPreference = $false

function Get-Sha256([byte[]]$Bytes) {
    return [Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($Bytes)).ToLowerInvariant()
}

function Get-FileSha256([string]$Path) {
    return (Get-FileHash -LiteralPath $Path -Algorithm SHA256).Hash.ToLowerInvariant()
}

function Write-Json([string]$Path, $Value) {
    $text = ConvertTo-Json -InputObject $Value -Depth 100
    [IO.File]::WriteAllText($Path, $text + [Environment]::NewLine, [Text.UTF8Encoding]::new($false))
}

function Invoke-Logged([string]$Name, [string]$Executable, [string[]]$Arguments, [string]$WorkingDirectory) {
    $stdoutPath = Join-Path $script:commands "$Name.stdout.txt"
    $stderrPath = Join-Path $script:commands "$Name.stderr.txt"
    $receiptPath = Join-Path $script:commands "$Name.json"
    if (Test-Path -LiteralPath $receiptPath) { throw "Refusing to overwrite existing command receipt: $receiptPath" }
    $start = [DateTime]::UtcNow.ToString('o')
    & $Executable @Arguments 1> $stdoutPath 2> $stderrPath
    $exitCode = $LASTEXITCODE
    $end = [DateTime]::UtcNow.ToString('o')
    Write-Json $receiptPath ([ordered]@{
        name = $Name
        executable = $Executable
        executable_sha256 = Get-FileSha256 $Executable
        argv = @($Executable) + @($Arguments)
        cwd = $WorkingDirectory
        start = $start
        end = $end
        exit = $exitCode
        stdout = [IO.Path]::GetFullPath($stdoutPath)
        stdout_sha256 = Get-FileSha256 $stdoutPath
        stderr = [IO.Path]::GetFullPath($stderrPath)
        stderr_sha256 = Get-FileSha256 $stderrPath
    })
    return $exitCode
}

$repo = [IO.Path]::GetFullPath($RepositoryRoot)
$owned = [IO.Path]::GetFullPath($PSScriptRoot)
$build = Join-Path $repo 'fabric-mod/build/agent45-wave3/11-native-ui-widgets'
$script:commands = Join-Path $owned 'commands'
$sourceRoot = Join-Path $owned 'sources'
$candidateName = 'IROOICRHIOHHCHCHOCCRCROCRRCOHR'
$sourceRelative = 'decompiled/render-complete/readable/com/moonsworth/lunar/client/COCIOCRRHIIRIROIHICIROOIIHCHIR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/IROOICRHIOHHCHCHOCCRCROCRRCOHR.java'
$sourcePath = Join-Path $repo $sourceRelative
$original = Join-Path $repo 'lunar-original.jar'
$admissionDir = Join-Path $repo 'decompiled/roundtrip-candidates/coordinator-admissions-v10'
$baselinePath = Join-Path $repo 'decompiled/roundtrip-candidates/verified-source-bundle-v10/accepted-classes.json'
$reservationPath = Join-Path $repo 'decompiled/roundtrip-candidates/lifecycle-settings-v10/reservation-terminal-validation.json'
$dependencySource = Join-Path $repo 'decompiled/agent45-wave2/11-enum-settings-recovery/dependencies/genuine-declarations.zip'
$dependencyPath = Join-Path $owned 'dependencies/genuine-declarations.zip'
$packagePath = 'com/moonsworth/lunar/client/COCIOCRRHIIRIROIHICIROOIIHCHIR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'
$owner = "$packagePath/$candidateName"
$entry = "$owner.class"
$ownerDirectory = Join-Path $sourceRoot ($packagePath.Replace('/', [IO.Path]::DirectorySeparatorChar))
$compiledRoot = Join-Path $build 'trial-01/classes'
$emptySourcePath = Join-Path $build 'empty-sourcepath'
$javac = 'C:\Program Files\Eclipse Adoptium\jdk-17.0.19.10-hotspot\bin\javac.exe'
$javap = 'C:\Program Files\Eclipse Adoptium\jdk-21.0.11.10-hotspot\bin\javap.exe'

foreach ($path in @($owned, $build, $original, $sourcePath, $admissionDir, $baselinePath, $reservationPath, $dependencySource, $javac, $javap)) {
    if (-not (Test-Path -LiteralPath $path)) { throw "Required input is missing: $path" }
}
if (Test-Path -LiteralPath $compiledRoot) { throw "Refusing to overwrite existing trial output: $compiledRoot" }
New-Item -ItemType Directory -Path $script:commands, $ownerDirectory, $compiledRoot, $emptySourcePath, (Join-Path $owned 'javap'), (Join-Path $owned 'dependencies') -Force | Out-Null

# Reconstruct the admission head from the exact 598-class source-bundle baseline and all 20 append-only contributions.
$baseline = Get-Content -LiteralPath $baselinePath -Raw | ConvertFrom-Json
$admitted = [Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
foreach ($row in $baseline.classes) { [void]$admitted.Add([string]$row.entry) }
if ($admitted.Count -ne 598) { throw "Unexpected baseline class count: $($admitted.Count)" }
$admissionRows = [Collections.Generic.List[object]]::new()
for ($i = 1; $i -le 20; $i++) {
    $admissionPath = Join-Path $admissionDir ('admissions-{0:D3}.json' -f $i)
    $admission = Get-Content -LiteralPath $admissionPath -Raw | ConvertFrom-Json
    $contributionPath = Join-Path $repo ([string]$admission.contribution.path)
    $contributionBytes = [IO.File]::ReadAllBytes($contributionPath)
    $contributionHash = Get-Sha256 $contributionBytes
    if ($contributionHash -cne [string]$admission.contribution.sha256) { throw "Contribution hash mismatch: $contributionPath" }
    $manifest = [Text.Encoding]::UTF8.GetString($contributionBytes) | ConvertFrom-Json
    $rows = $null
    foreach ($key in @('classes', 'accepted_classes', 'accepted', 'entries', 'rows')) {
        $property = $manifest.PSObject.Properties[$key]
        if ($null -ne $property -and $property.Value -is [array]) { $rows = $property.Value; break }
    }
    if ($null -eq $rows) { throw "Unrecognized admission manifest schema: $contributionPath" }
    $newCount = 0
    foreach ($row in $rows) {
        $classEntry = if ($row -is [string]) { [string]$row } else {
            foreach ($key in @('entry', 'class_entry', 'identity')) {
                $p = $row.PSObject.Properties[$key]
                if ($null -ne $p -and $p.Value -is [string]) { [string]$p.Value; break }
            }
        }
        if ([string]::IsNullOrWhiteSpace($classEntry)) { continue }
        $classEntry = $classEntry.TrimStart('/')
        if (-not $classEntry.EndsWith('.class', [StringComparison]::Ordinal)) { $classEntry += '.class' }
        if ($admitted.Add($classEntry)) { $newCount++ }
    }
    if ($newCount -ne [int]$admission.contribution.new_union) {
        throw "Admission contribution $i adds $newCount identities; expected $($admission.contribution.new_union)."
    }
    if ($admitted.Count -ne [int]$admission.current.union) { throw "Admission cumulative count mismatch at ${i}: $($admitted.Count)" }
    $admissionRows.Add([ordered]@{
        admission = [IO.Path]::GetRelativePath($repo, $admissionPath).Replace('\', '/')
        admission_sha256 = Get-FileSha256 $admissionPath
        contribution = [IO.Path]::GetRelativePath($repo, $contributionPath).Replace('\', '/')
        contribution_sha256 = $contributionHash
        new_identities = $newCount
        cumulative_identities = $admitted.Count
    })
}
$reservation = Get-Content -LiteralPath $reservationPath -Raw | ConvertFrom-Json
$reserved = [Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
foreach ($selected in $reservation.selected) { [void]$reserved.Add(([string]$selected).TrimStart('/')) }
if ($admitted.Contains($entry)) { throw "Candidate is already admitted: $entry" }
if ($reserved.Contains($owner) -or $reserved.Contains($entry)) { throw "Candidate collides with selected reservation boundary: $owner" }
if ($admitted.Count -ne 682) { throw "Admission head count is not 682: $($admitted.Count)" }
Write-Json (Join-Path $owned 'admission-check.json') ([ordered]@{
    schema = 'wave3-admission-reconstruction-v1'
    baseline = [IO.Path]::GetRelativePath($repo, $baselinePath).Replace('\', '/')
    baseline_classes = 598
    chain = @($admissionRows.ToArray())
    current = [ordered]@{ ordinary = 336; adapted = 346; union = $admitted.Count }
    candidate_entry = $entry
    candidate_admitted = $admitted.Contains($entry)
    reservation_validation = [IO.Path]::GetRelativePath($repo, $reservationPath).Replace('\', '/')
    reservation_selected_count = @($reservation.selected).Count
    candidate_reservation_overlap = $false
})

# Capture the precise original owner closure from the JAR directory and the full static disassembly.
Add-Type -AssemblyName System.IO.Compression
$archive = [IO.Compression.ZipFile]::OpenRead($original)
try {
    $allEntries = @($archive.Entries | ForEach-Object FullName)
    $closure = @($allEntries | Where-Object { $_ -ceq "$owner.class" -or ($_.StartsWith("$owner`$", [StringComparison]::Ordinal) -and $_.EndsWith('.class', [StringComparison]::Ordinal)) } | Sort-Object -Unique)
    if ($closure.Count -eq 0 -or $closure -cnotcontains $entry) { throw "Original owner closure missing expected entry: $owner" }
    $closureRows = foreach ($closureEntry in $closure) {
        $member = $archive.GetEntry($closureEntry)
        $stream = $member.Open()
        $memory = [IO.MemoryStream]::new()
        try { $stream.CopyTo($memory); $bytes = $memory.ToArray() } finally { $stream.Dispose(); $memory.Dispose() }
        [ordered]@{ entry = $closureEntry; bytes = $bytes.Length; sha256 = Get-Sha256 $bytes }
    }
} finally { $archive.Dispose() }
Write-Json (Join-Path $owned 'owner-closure.json') ([ordered]@{
    schema = 'owner-closure-static-v1'
    owner = $owner
    original_jar = [IO.Path]::GetRelativePath($repo, $original).Replace('\', '/')
    original_jar_sha256 = Get-FileSha256 $original
    entries = @($closureRows)
    closure_count = $closure.Count
    owner_nested_entries = @($closure | Where-Object { $_ -cne $entry })
})
$javapExit = Invoke-Logged 'original-javap-slider-child' $javap @('-classpath', $original, '-p', '-s', '-c', '-v', $owner.Replace('/', '.')) $repo
if ($javapExit -ne 0) { throw "javap failed with exit $javapExit" }
Copy-Item -LiteralPath (Join-Path $script:commands 'original-javap-slider-child.stdout.txt') -Destination (Join-Path $owned 'javap/original-slider-child.txt')
Copy-Item -LiteralPath (Join-Path $script:commands 'original-javap-slider-child.stderr.txt') -Destination (Join-Path $owned 'javap/original-slider-child.stderr.txt')

# Stage exact readable source and unchanged genuine declaration bytes; target implementation is not in the declaration ZIP.
$stagedSource = Join-Path $ownerDirectory "$candidateName.java"
$sourceBytes = [IO.File]::ReadAllBytes($sourcePath)
[IO.File]::WriteAllBytes($stagedSource, $sourceBytes)
Copy-Item -LiteralPath $dependencySource -Destination $dependencyPath
$dependencyHash = Get-FileSha256 $dependencyPath
$dependencyArchive = [IO.Compression.ZipFile]::OpenRead($dependencyPath)
try {
    $dependencyEntries = @($dependencyArchive.Entries | ForEach-Object FullName | Sort-Object -Unique)
    if ($dependencyEntries.Count -ne 380) { throw "Unexpected genuine declaration count: $($dependencyEntries.Count)" }
    if ($dependencyEntries -contains $entry) { throw "Target implementation leaked into compiler declarations: $entry" }
    $missingImports = @()
    $sourceText = [Text.Encoding]::UTF8.GetString($sourceBytes)
    foreach ($match in [regex]::Matches($sourceText, '(?m)^import\s+([^;]+);')) {
        $imported = $match.Groups[1].Value.Replace('.', '/') + '.class'
        if ($imported -notmatch '^(java|javax)/' -and $dependencyEntries -cnotcontains $imported) { $missingImports += $imported }
    }
    if ($missingImports.Count -gt 0) { throw "Genuine declaration slice lacks source imports: $($missingImports -join ', ')" }
} finally { $dependencyArchive.Dispose() }
Write-Json (Join-Path $owned 'source-and-dependency-inputs.json') ([ordered]@{
    source = [IO.Path]::GetRelativePath($repo, $sourcePath).Replace('\', '/')
    source_sha256 = Get-Sha256 $sourceBytes
    staged_source = [IO.Path]::GetRelativePath($repo, $stagedSource).Replace('\', '/')
    staged_source_sha256 = Get-FileSha256 $stagedSource
    dependency_archive = [IO.Path]::GetRelativePath($repo, $dependencyPath).Replace('\', '/')
    dependency_sha256 = $dependencyHash
    dependency_entry_count = $dependencyEntries.Count
    target_entry_excluded = $dependencyEntries -cnotcontains $entry
    unresolved_non_jdk_imports = @($missingImports)
    compiler_options = @('-J-Xmx512m', '--release', '17', '-g:none', '-proc:none', '-implicit:none', '-encoding', 'UTF-8', '-verbose')
})

$versionExit = Invoke-Logged 'javac-version' $javac @('-version') $repo
if ($versionExit -ne 0) { throw "javac version query failed: $versionExit" }
$compileArgs = @('-J-Xmx512m', '--release', '17', '-g:none', '-proc:none', '-implicit:none', '-encoding', 'UTF-8', '-verbose', '-sourcepath', $emptySourcePath, '-classpath', $dependencyPath, '-d', $compiledRoot, $stagedSource)
$compileExit = Invoke-Logged 'compile-slider-child' $javac $compileArgs $repo
$emitted = @(Get-ChildItem -LiteralPath $compiledRoot -Filter '*.class' -File -Recurse | Sort-Object FullName)
$emittedRows = foreach ($classFile in $emitted) {
    [ordered]@{ entry = [IO.Path]::GetRelativePath($compiledRoot, $classFile.FullName).Replace('\', '/'); bytes = $classFile.Length; sha256 = Get-FileSha256 $classFile.FullName }
}
Write-Json (Join-Path $owned 'compile-result.json') ([ordered]@{
    schema = 'isolated-widget-compile-v1'
    exit = $compileExit
    javac = $javac
    source = [IO.Path]::GetRelativePath($repo, $stagedSource).Replace('\', '/')
    output_root = [IO.Path]::GetRelativePath($repo, $compiledRoot).Replace('\', '/')
    emitted = @($emittedRows)
    emitted_count = $emitted.Count
    stdout = 'commands/compile-slider-child.stdout.txt'
    stderr = 'commands/compile-slider-child.stderr.txt'
    receipt = 'commands/compile-slider-child.json'
})
Write-Output "admission=682 closure=$($closure.Count) javac_exit=$compileExit emitted=$($emitted.Count)"
if ($compileExit -ne 0) { Write-Output 'Compilation failed; retain diagnostics and do not invoke strict verifiers.' }
