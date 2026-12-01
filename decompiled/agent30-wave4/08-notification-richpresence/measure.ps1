param()
$ErrorActionPreference = 'Stop'
$task = $PSScriptRoot
$root = (Resolve-Path (Join-Path $task '../../..')).Path
$build = Join-Path $root 'fabric-mod/build/agent30-wave4/08-notification-richpresence'
$run = 'attempt-03'
$sourceRoot = Join-Path $task ('sources/' + $run)
$evidence = Join-Path $task ('evidence/' + $run)
$classes = Join-Path $build ('classes/' + $run)
$logs = Join-Path $build ('logs/' + $run)
$depsJar = Join-Path $build ('dependency-view-' + $run + '.jar')
$originalJar = Join-Path $root 'lunar-original.jar'
$javac = 'C:/Program Files/Eclipse Adoptium/jdk-8.0.492.9-hotspot/bin/javac.exe'
$java = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe'
$currentVerifier = Join-Path $root 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'
$historicalVerifier = Join-Path $root 'decompiled/roundtrip-candidates/verified-source-bundle-v6/payload/evidence/cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991/RecoveredClassVerifier.java'
$owners = @(
    'com/lunarclient/apollo/notification/v1/ResetNotificationsMessageOrBuilder',
    'com/lunarclient/apollo/richpresence/v1/OverrideServerRichPresenceMessageOrBuilder',
    'com/lunarclient/apollo/richpresence/v1/ResetServerRichPresenceMessageOrBuilder'
)
$expectedOriginalSha256 = '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'
$expectedCurrentVerifierSha256 = '89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87'
$expectedHistoricalVerifierSha256 = 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'

foreach ($p in @($sourceRoot, $evidence, $classes, $logs, (Join-Path $build ('empty-sourcepath/' + $run)))) {
    New-Item -ItemType Directory -Force -Path $p | Out-Null
}
if (Test-Path (Join-Path $task 'inventory.json')) { throw 'Owned task tree is already sealed; refusing to overwrite.' }
if (-not (Test-Path $historicalVerifier)) { throw "Historical verifier missing: $historicalVerifier" }

function Get-ShaBytes([byte[]]$bytes) {
    $sha = [Security.Cryptography.SHA256]::Create()
    try { return ([Convert]::ToHexString($sha.ComputeHash($bytes))).ToLowerInvariant() }
    finally { $sha.Dispose() }
}
function Get-ShaFile([string]$path) {
    return (Get-FileHash -Algorithm SHA256 -LiteralPath $path).Hash.ToLowerInvariant()
}
function Get-ZipEntryBytes($entry) {
    $stream = $entry.Open()
    try {
        $memory = [IO.MemoryStream]::new()
        try { $stream.CopyTo($memory); return $memory.ToArray() }
        finally { $memory.Dispose() }
    } finally { $stream.Dispose() }
}
function Quote-Arg([string]$s) {
    return '"' + $s.Replace('"', '\"') + '"'
}
function Invoke-Recorded([string]$name, [string]$exe, [string[]]$arguments, [string]$stdout, [string]$stderr) {
    $quoted = @($arguments | ForEach-Object { Quote-Arg $_ })
    $info = [Diagnostics.ProcessStartInfo]::new()
    $info.FileName = $exe
    $info.Arguments = $quoted -join ' '
    $info.WorkingDirectory = $root
    $info.UseShellExecute = $false
    $info.CreateNoWindow = $true
    $info.RedirectStandardOutput = $true
    $info.RedirectStandardError = $true
    $process = [Diagnostics.Process]::new()
    $process.StartInfo = $info
    $started = [DateTimeOffset]::UtcNow.ToString('o')
    if (-not $process.Start()) { throw "Could not start $name" }
    $outTask = $process.StandardOutput.ReadToEndAsync()
    $errTask = $process.StandardError.ReadToEndAsync()
    $process.WaitForExit()
    $outText = $outTask.GetAwaiter().GetResult()
    $errText = $errTask.GetAwaiter().GetResult()
    [IO.File]::WriteAllText($stdout, $outText, [Text.UTF8Encoding]::new($false))
    [IO.File]::WriteAllText($stderr, $errText, [Text.UTF8Encoding]::new($false))
    $ended = [DateTimeOffset]::UtcNow.ToString('o')
    $receipt = [ordered]@{
        name = $name; executable = $exe; executableSha256 = Get-ShaFile $exe
        workingDirectory = $root; arguments = $arguments; commandLine = $info.FileName + ' ' + $info.Arguments
        startedUtc = $started; endedUtc = $ended; exitCode = $process.ExitCode
        stdout = [IO.Path]::GetRelativePath($root, $stdout).Replace('\','/')
        stderr = [IO.Path]::GetRelativePath($root, $stderr).Replace('\','/')
        stdoutSha256 = Get-ShaFile $stdout; stderrSha256 = Get-ShaFile $stderr
    }
    $process.Dispose()
    return $receipt
}

$originalHash = Get-ShaFile $originalJar
if ($originalHash -ne $expectedOriginalSha256) { throw "Original JAR hash mismatch: $originalHash" }
if ((Get-ShaFile $currentVerifier) -ne $expectedCurrentVerifierSha256) { throw 'Current verifier differs from pinned unchanged source.' }
if ((Get-ShaFile $historicalVerifier) -ne $expectedHistoricalVerifierSha256) { throw 'Historical verifier differs from pinned unchanged source.' }

# Reconstruct the frozen admission chain and inspect its exact contribution
# identities, then check both preserved reservation snapshots before selecting.
$admissionDir = Join-Path $root 'decompiled/roundtrip-candidates/coordinator-admissions-v10'
$admissionReceipts = [Collections.Generic.List[object]]::new()
$admittedEntries = [Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
$priorCounts = @{ordinary=286;adapted=312;union=598}
$priorPath = 'decompiled/roundtrip-candidates/coordinator-admissions-v9/admissions-008.json'
$priorAbsolute = Join-Path $root $priorPath
if (-not (Test-Path $priorAbsolute)) { throw 'Frozen 598-class admission-chain predecessor is missing.' }
$priorHash = Get-ShaFile $priorAbsolute

# Materialize the 598-class predecessor identity set from the pinned v8 class
# index plus every v9 contribution, rather than relying on counts alone.
$v8IndexPath = 'decompiled/roundtrip-candidates/cycle-index-v8/class-index.json'
$v8IndexAbsolute = Join-Path $root $v8IndexPath
$v8Index = Get-Content -Raw -LiteralPath $v8IndexAbsolute | ConvertFrom-Json
$v8Rows = @($v8Index.classes)
if ($v8Rows.Count -ne 502) { throw "Pinned v8 class index row count is $($v8Rows.Count), expected 502." }
foreach ($row in $v8Rows) {
    if ($row.entry -is [string]) { [void]$admittedEntries.Add($row.entry) }
}
$v9Ledger = Get-Content -Raw -LiteralPath $priorAbsolute | ConvertFrom-Json
$v9ContributionPins = [Collections.Generic.List[object]]::new()
$v9ContributionRows = 0
foreach ($v9Contribution in @($v9Ledger.contributions)) {
    $v9ManifestAbsolute = Join-Path $root $v9Contribution.path
    if (-not (Test-Path $v9ManifestAbsolute)) { throw "Pinned v9 contribution missing: $($v9Contribution.path)" }
    $v9Manifest = Get-Content -Raw -LiteralPath $v9ManifestAbsolute | ConvertFrom-Json
    $v9Rows = $null
    foreach ($key in @('classes','accepted','entries','rows')) {
        $property = $v9Manifest.PSObject.Properties[$key]
        if ($property -and $property.Value -is [array]) { $v9Rows = $property.Value; break }
    }
    if ($null -eq $v9Rows) { throw "No rows in pinned v9 contribution: $($v9Contribution.path)" }
    if (@($v9Rows).Count -ne ($v9Contribution.new_ordinary + $v9Contribution.new_adapted)) { throw "Pinned v9 contribution row count disagrees: $($v9Contribution.path)" }
    foreach ($row in $v9Rows) {
        if ($row.entry -is [string]) { [void]$admittedEntries.Add($row.entry); $v9ContributionRows++ }
    }
    $v9ContributionPins.Add([ordered]@{scope=$v9Contribution.scope;path=$v9Contribution.path;sha256=(Get-ShaFile $v9ManifestAbsolute);rows=@($v9Rows).Count;declaredNewUnion=($v9Contribution.new_ordinary + $v9Contribution.new_adapted)})
}
if ($admittedEntries.Count -ne 598) { throw "Pinned v8/v9 predecessor identity set has $($admittedEntries.Count) entries, expected 598." }
for ($i = 1; $i -le 21; $i++) {
    $admissionRelative = 'decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-{0:D3}.json' -f $i
    $admissionAbsolute = Join-Path $root $admissionRelative
    $admission = Get-Content -Raw -LiteralPath $admissionAbsolute | ConvertFrom-Json
    if ($admission.previous.path -ne $priorPath -or $admission.previous.sha256 -ne $priorHash) { throw "Admission chain link $i does not match predecessor bytes." }
    if ($admission.previous.ordinary -ne $priorCounts.ordinary -or $admission.previous.adapted -ne $priorCounts.adapted -or $admission.previous.union -ne $priorCounts.union) { throw "Admission predecessor counts disagree at link $i." }
    $current = $admission.current
    $contribution = $admission.contribution
    if (($priorCounts.ordinary + $contribution.new_ordinary) -ne $current.ordinary -or ($priorCounts.adapted + $contribution.new_adapted) -ne $current.adapted -or ($priorCounts.union + $contribution.new_union) -ne $current.union) { throw "Admission append counts disagree at link $i." }
    $manifestPath = Join-Path $root $contribution.path
    if (-not (Test-Path $manifestPath)) { throw "Admission contribution missing: $($contribution.path)" }
    $manifestHash = Get-ShaFile $manifestPath
    if ($manifestHash -ne $contribution.sha256) { throw "Admission contribution hash mismatch: $($contribution.path)" }
    $contributionManifest = Get-Content -Raw -LiteralPath $manifestPath | ConvertFrom-Json
    $contributionRows = $null
    foreach ($key in @('classes','accepted','entries','rows')) {
        $property = $contributionManifest.PSObject.Properties[$key]
        if ($property -and $property.Value -is [array]) { $contributionRows = $property.Value; break }
    }
    if ($null -eq $contributionRows) { throw "No accepted identity rows in $($contribution.path)" }
    foreach ($row in $contributionRows) {
        $entryProperty = $row.PSObject.Properties['entry']
        if ($entryProperty -and $entryProperty.Value -is [string]) {
            if ($admittedEntries.Contains($entryProperty.Value)) { throw "Duplicate admitted identity at link ${i}: $($entryProperty.Value)" }
            [void]$admittedEntries.Add($entryProperty.Value)
        }
        foreach ($field in @('original_owner_closure','original_closure','owner_closure','emitted_owner_closure','emitted_closure')) {
            $closureProperty = $row.PSObject.Properties[$field]
            if ($closureProperty -and $closureProperty.Value) { foreach ($entry in @($closureProperty.Value)) { if ($entry -is [string]) { [void]$admittedEntries.Add($entry) } } }
        }
    }
    $admissionReceipts.Add([ordered]@{
        admission=$admissionRelative;admissionSha256=Get-ShaFile $admissionAbsolute
        predecessor=$admission.previous.path;predecessorSha256=$admission.previous.sha256
        contribution=$contribution.path;contributionSha256=$manifestHash
        newOrdinary=$contribution.new_ordinary;newAdapted=$contribution.new_adapted;newUnion=$contribution.new_union
        current=$current
    })
    $priorPath = $admissionRelative; $priorHash = Get-ShaFile $admissionAbsolute
    $priorCounts = @{ordinary=$current.ordinary;adapted=$current.adapted;union=$current.union}
}
if ($priorCounts.ordinary -ne 359 -or $priorCounts.adapted -ne 346 -or $priorCounts.union -ne 705) { throw 'Reconstructed append-only chain does not end at the pinned 705-identity baseline.' }
if ($admittedEntries.Count -eq 0) { throw 'No accepted identity entries were reconstructed.' }
$candidateEntries = @($owners | ForEach-Object { $_ + '.class' })
$admittedOverlaps = @($candidateEntries | Where-Object { $admittedEntries.Contains($_) })
if ($admittedOverlaps.Count) { throw "Candidate overlaps admitted entries: $($admittedOverlaps -join ', ')" }

$reservationPaths = @(
    'decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json',
    'decompiled/roundtrip-candidates/cycle-v11-coordination/reserved-inputs.json'
)
$reservationReceipts = [Collections.Generic.List[object]]::new()
$reservedValues = [Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
foreach ($reservationPath in $reservationPaths) {
    $reservationAbsolute = Join-Path $root $reservationPath
    $reservation = Get-Content -Raw -LiteralPath $reservationAbsolute | ConvertFrom-Json
    foreach ($field in @('reserved_owners','reserved_source_owner_roots','reserved_entries','unadmitted_v10_proposal_entries')) {
        $value = $reservation.PSObject.Properties[$field]
        if (-not $value -or -not $value.Value) { continue }
        foreach ($item in @($value.Value)) {
            if ($item -is [string]) { [void]$reservedValues.Add($item) }
            elseif ($item.entry -is [string]) { [void]$reservedValues.Add($item.entry); if ($item.owner -is [string]) { [void]$reservedValues.Add($item.owner) } }
        }
    }
    $reservationReceipts.Add([ordered]@{path=$reservationPath;sha256=Get-ShaFile $reservationAbsolute})
}
$reservedOverlaps = @($owners | Where-Object { $owner=$_; $candidateEntries -contains ($owner+'.class') -and ($reservedValues.Contains($owner) -or $reservedValues.Contains($owner+'.class')) })
if ($reservedOverlaps.Count) { throw "Candidate owner overlaps a preserved reservation: $($reservedOverlaps -join ', ')" }

$priorAttemptFiles = [Collections.Generic.List[object]]::new()
$priorAttemptHits = [Collections.Generic.List[object]]::new()
$reportRoots = @(
    (Join-Path $root 'decompiled/agent45-wave2'),
    (Join-Path $root 'decompiled/agent45-wave3'),
    (Join-Path $root 'decompiled/roundtrip-candidates')
)
$ownerTokens = @($owners | ForEach-Object { ($_ -split '/')[-1] })
foreach ($reportRoot in $reportRoots) {
    foreach ($file in Get-ChildItem -LiteralPath $reportRoot -Recurse -File -ErrorAction SilentlyContinue | Where-Object { $_.Name -in @('REPORT.md','RESULT.md','result.json') -and $_.FullName -notmatch '\\(verified-source-bundle|evidence-members|agent30-wave4)\\' }) {
        $relative = [IO.Path]::GetRelativePath($root,$file.FullName).Replace('\','/')
        $fileHash = Get-ShaFile $file.FullName
        $priorAttemptFiles.Add([ordered]@{path=$relative;sha256=$fileHash;bytes=$file.Length})
        $text = Get-Content -Raw -LiteralPath $file.FullName
        # Do not treat a broad original-JAR inventory embedded in a historical
        # result as an attempted owner. Require a selected-owner/source/entry
        # field (or a prose equivalent) on the same line as the token.
        foreach ($token in $ownerTokens) {
            $tokenPattern = [regex]::Escape($token)
            $selectedEvidence = [regex]::IsMatch($text, '(?im)^.*(?:"(?:owner|selected_owner|source|source_unit|source_input|compiler_input|entry)"\s*:\s*|\b(?:owner|selected owner|selected|source|compiler input)\b\s*[:=]).*' + $tokenPattern + '.*$')
            if ($selectedEvidence) { $priorAttemptHits.Add([ordered]@{path=$relative;sha256=$fileHash;owner=$token}) }
        }
    }
}
if ($priorAttemptHits.Count) { throw "A previous attempt record contains selected owner name(s); review before retrying." }
$eligibility = [ordered]@{
    schema='wave4-task08-owner-eligibility-v1';checkedUtc=[DateTimeOffset]::UtcNow.ToString('o')
    baseline=@{path='decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-021.json';sha256=(Get-ShaFile (Join-Path $root 'decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-021.json'));ordinary=$priorCounts.ordinary;adapted=$priorCounts.adapted;union=$priorCounts.union;admittedEntriesReconstructed=$admittedEntries.Count;v8Index=@{path=$v8IndexPath;sha256=(Get-ShaFile $v8IndexAbsolute);rows=$v8Rows.Count};v9Predecessor=@{path=$priorPath;sha256=$priorHash;contributionRows=$v9ContributionRows;contributions=@($v9ContributionPins)};admissionLinks=@($admissionReceipts)}
    candidateOwners=@($owners);candidateEntries=$candidateEntries;admittedOverlapCount=$admittedOverlaps.Count
    reservations=@($reservationReceipts);reservationOverlapCount=$reservedOverlaps.Count
    priorReports=@{roots=@('decompiled/agent45-wave2','decompiled/agent45-wave3','decompiled/roundtrip-candidates');fileCount=$priorAttemptFiles.Count;filePins=@($priorAttemptFiles);exactOwnerHits=@($priorAttemptHits)}
    conclusion='No admitted identity, listed reservation, or exact selected-owner-name hit in the inspected prior report/result files.'
}
$eligibility | ConvertTo-Json -Depth 100 | Set-Content -LiteralPath (Join-Path $evidence 'eligibility.json') -Encoding utf8

$zip = [IO.Compression.ZipFile]::OpenRead($originalJar)
$originalRows = [Collections.Generic.List[object]]::new()
$removedEntries = [Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
$removedRoots = @($owners | ForEach-Object { $_ + '.class' })
$depsStream = [IO.File]::Open($depsJar, [IO.FileMode]::Create, [IO.FileAccess]::ReadWrite, [IO.FileShare]::None)
$depsArchive = [IO.Compression.ZipArchive]::new($depsStream, [IO.Compression.ZipArchiveMode]::Create, $true)
try {
    foreach ($entry in $zip.Entries) {
        if (-not $entry.FullName.EndsWith('.class', [StringComparison]::Ordinal)) { continue }
        $payload = Get-ZipEntryBytes $entry
        $hash = Get-ShaBytes $payload
        $owner = $null
        foreach ($candidate in $owners) {
            if ($entry.FullName -eq ($candidate + '.class') -or $entry.FullName.StartsWith(($candidate + '$'), [StringComparison]::Ordinal)) { $owner = $candidate; break }
        }
        $row = [ordered]@{ entry = $entry.FullName; bytes = $payload.Length; sha256 = $hash; owner = $owner }
        $originalRows.Add($row)
        if ($owner) { [void]$removedEntries.Add($entry.FullName); continue }
        $copy = $depsArchive.CreateEntry($entry.FullName, [IO.Compression.CompressionLevel]::Optimal)
        $target = $copy.Open()
        try { $target.Write($payload, 0, $payload.Length) } finally { $target.Dispose() }
    }
} finally {
    $depsArchive.Dispose(); $depsStream.Dispose(); $zip.Dispose()
}
if ($removedEntries.Count -ne $owners.Count) { throw "Expected exactly $($owners.Count) excluded original owner classes, found $($removedEntries.Count)." }

$sourceRows = [Collections.Generic.List[object]]::new()
foreach ($owner in $owners) {
    $relative = $owner + '.java'
    $sourcePath = Join-Path $root ('decompiled/render-complete/raw/' + $relative)
    if (-not (Test-Path $sourcePath)) { throw "Missing raw candidate source $relative" }
    $dest = Join-Path $sourceRoot ($relative.Replace('/', '\'))
    New-Item -ItemType Directory -Force -Path (Split-Path $dest -Parent) | Out-Null
    Copy-Item -LiteralPath $sourcePath -Destination $dest
    $sourceRows.Add([ordered]@{
        owner = $owner; entry = $owner + '.class'; sourceInput = [IO.Path]::GetRelativePath($root, $sourcePath).Replace('\','/')
        sourceInputSha256 = Get-ShaFile $sourcePath; sourceInputBytes = (Get-Item $sourcePath).Length
        copiedSource = [IO.Path]::GetRelativePath($root, $dest).Replace('\','/'); copiedSourceSha256 = Get-ShaFile $dest
        originalClosure = @($originalRows | Where-Object { $_.owner -eq $owner } | ForEach-Object { $_.entry })
        originalClassHashes = @($originalRows | Where-Object { $_.owner -eq $owner } | ForEach-Object { [ordered]@{entry=$_.entry;bytes=$_.bytes;sha256=$_.sha256} })
    })
}

$argFile = Join-Path $evidence 'javac.args'
$emptySourcepath = (Join-Path $build ('empty-sourcepath/' + $run)).Replace('\','/')
$argValues = @(
    '-source','8','-target','8','-proc:none','-implicit:none','-encoding','UTF-8','-g:none','-verbose',
    '-sourcepath',$emptySourcepath,'-classpath',$depsJar.Replace('\','/'),'-d',$classes.Replace('\','/')
) + @($sourceRows | ForEach-Object { (Join-Path $root $_.copiedSource).Replace('\','/') })
[IO.File]::WriteAllLines($argFile, @($argValues | ForEach-Object { Quote-Arg $_ }), [Text.UTF8Encoding]::new($false))
$compile = Invoke-Recorded 'javac-jdk8-isolated' $javac @('@' + $argFile) (Join-Path $logs 'javac.stdout.txt') (Join-Path $logs 'javac.stderr.txt')

$strictReceipts = [Collections.Generic.List[object]]::new()
foreach ($v in @(
    [ordered]@{name='current'; source=$currentVerifier},
    [ordered]@{name='historical'; source=$historicalVerifier}
)) {
    $output = Join-Path $evidence ($v.name + '-strict.json')
    $args = @('-Xmx768m',$v.source,'--original',$originalJar,'--recompiled',$classes,'--output',$output)
    $strictReceipts.Add((Invoke-Recorded ('strict-' + $v.name) $java $args (Join-Path $logs ($v.name + '-strict.stdout.txt')) (Join-Path $logs ($v.name + '-strict.stderr.txt'))))
}

$compiledRows = @(Get-ChildItem $classes -Recurse -File -Filter '*.class' | ForEach-Object {
    [ordered]@{ entry = [IO.Path]::GetRelativePath($classes, $_.FullName).Replace('\','/'); bytes = $_.Length; sha256 = Get-ShaFile $_.FullName }
})
$loadedTypes = @()
$javacLog = (Get-Content -Raw (Join-Path $logs 'javac.stdout.txt')) + "`n" + (Get-Content -Raw (Join-Path $logs 'javac.stderr.txt'))
foreach ($match in [regex]::Matches($javacLog, 'dependency-view-' + [regex]::Escape($run) + '\.jar\(([^)]+\.class)\)')) {
    $loadedTypes += $match.Groups[1].Value
}
$loadedTypes = @($loadedTypes | Sort-Object -Unique)
$dependencyRows = [Collections.Generic.List[object]]::new()
$depsRead = [IO.Compression.ZipFile]::OpenRead($depsJar)
try {
    foreach ($name in $loadedTypes) {
        $dep = $depsRead.GetEntry($name)
        if (-not $dep) { throw "Compiler logged a supplier class absent from dependency archive: $name" }
        $bytes = Get-ZipEntryBytes $dep
        $dependencyRows.Add([ordered]@{entry=$name;bytes=$bytes.Length;sha256=(Get-ShaBytes $bytes);supplier='lunar-original.jar exact class bytes; selected source-owner closure excluded'})
    }
} finally { $depsRead.Dispose() }

$strictSummaries = [Collections.Generic.List[object]]::new()
foreach ($r in $strictReceipts) {
    $path = Join-Path $root $r.stdout
    $reportPath = Join-Path $evidence ($r.name.Replace('strict-','') + '-strict.json')
    $report = Get-Content -Raw $reportPath | ConvertFrom-Json
    $strictSummaries.Add([ordered]@{
        verifier = $r.name.Replace('strict-',''); source = if ($r.name -eq 'strict-current') { [IO.Path]::GetRelativePath($root,$currentVerifier).Replace('\','/') } else { [IO.Path]::GetRelativePath($root,$historicalVerifier).Replace('\','/') }
        sourceSha256 = if ($r.name -eq 'strict-current') { Get-ShaFile $currentVerifier } else { Get-ShaFile $historicalVerifier }
        report = [IO.Path]::GetRelativePath($root,$reportPath).Replace('\','/'); reportSha256 = Get-ShaFile $reportPath
        exitCode = $r.exitCode; selected=$report.selected; matched=$report.matched; mismatched=$report.mismatched
        unresolved=$report.unresolved; originalMissing=$report.original_missing; targetClassesLoadedOrExecuted=$report.target_classes_loaded_or_executed
    })
}
$manifest = [ordered]@{
    schema='wave4-task08-static-recovery-measurement-v1'; completedUtc=[DateTimeOffset]::UtcNow.ToString('o')
    scope=@('com/lunarclient/apollo/notification/v1','com/lunarclient/apollo/richpresence/v1')
    baseline=@{admissions='decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-021.json';admittedUnion=705; eligibility=('evidence/' + $run + '/eligibility.json');eligibilitySha256=(Get-ShaFile (Join-Path $evidence 'eligibility.json')); reservations=@($reservationReceipts);pendingAndPriorWaveExclusionsReviewed=$true}
    originalJar=@{path='lunar-original.jar';sha256=$originalHash;classEntries=$originalRows.Count}
    compiler=@{versionReceipt=(Invoke-Recorded 'javac-version-jdk8' $javac @('-version') (Join-Path $logs 'javac-version.stdout.txt') (Join-Path $logs 'javac-version.stderr.txt')); receipt=$compile; argumentFile=[IO.Path]::GetRelativePath($root,$argFile).Replace('\','/'); argumentFileSha256=(Get-ShaFile $argFile); sourcepath='empty task-owned directory'; sourcepathEntryCount=0; classpath=@([ordered]@{path=[IO.Path]::GetRelativePath($root,$depsJar).Replace('\','/');sha256=(Get-ShaFile $depsJar);supplier='filtered exact class-byte view of lunar-original.jar';classEntries=$originalRows.Count - $removedEntries.Count; excludedEntries=@($removedEntries | Sort-Object)})}
    javaRuntimeVersion=(Invoke-Recorded 'java-version-jdk21' $java @('-version') (Join-Path $logs 'java-version.stdout.txt') (Join-Path $logs 'java-version.stderr.txt'))
    verifiers=@(@{name='current';path=[IO.Path]::GetRelativePath($root,$currentVerifier).Replace('\','/');sha256=(Get-ShaFile $currentVerifier)},@{name='historical';path=[IO.Path]::GetRelativePath($root,$historicalVerifier).Replace('\','/');sha256=(Get-ShaFile $historicalVerifier)})
    sources=@($sourceRows); emittedClasses=$compiledRows; dependenciesActuallyLoadedFromOriginal=@($dependencyRows)
    commands=@($compile)+@($strictReceipts); strict=@($strictSummaries)
    rejectedProbes=@(@{attempt='attempt-02';owner='com/lunarclient/apollo/notification/v1/DisplayNotificationMessageOrBuilder';source='sources/attempt-02/com/lunarclient/apollo/notification/v1/DisplayNotificationMessageOrBuilder.java';sourceSha256='b0b353a1917b542ce8436c6039865c69be2e689ed5e7fca42eeec19282280860';originalSha256='c5451e5ff3eb264986878d214bdfbc3e32e55f1719519f67178bed6b04829cd5';recompiledSha256='a74ba4008513bffbf6c6f2f94f158709fcf16f42870f905701474ad6781185b4';current='MISMATCH';historical='MISMATCH';reason='six deprecated method-annotation structure facts emitted by javac are absent in the original interface';reports=@('evidence/attempt-02/current-strict.json','evidence/attempt-02/historical-strict.json');accepted=$false})
    classification=@{rawCompilerOutputCount=$compiledRows.Count; adaptedCount=0; byteIdenticalCount=@($compiledRows | Where-Object { $orig=$_; @($originalRows | Where-Object { $_.entry -eq $orig.entry -and $_.sha256 -eq $orig.sha256 }).Count -gt 0 }).Count; completeOwnerCount=$owners.Count}
    boundaries=@('No target classes were loaded or executed.','Original JAR served only as static input and genuine javac class-byte supplier, with all selected source-owner classes removed from the compiler classpath.','No dependency installation, network, runtime/client/native execution, shared edits, admissions, or Git actions.','No output class is claimed unless all original-dollar closure members are emitted and both unchanged strict verifiers report MATCH.')
}
$manifest | ConvertTo-Json -Depth 100 | Set-Content -LiteralPath (Join-Path $evidence 'measurement.json') -Encoding utf8

$successful = ($strictSummaries.Count -eq 2 -and @($strictSummaries | Where-Object { $_.selected -eq $compiledRows.Count -and $_.matched -eq $compiledRows.Count -and $_.mismatched -eq 0 -and $_.unresolved -eq 0 -and $_.originalMissing -eq 0 }).Count -eq 2 -and $compile.exitCode -eq 0 -and $compiledRows.Count -eq $owners.Count)
$status = if ($successful) { 'DUAL_STRICT_MATCH' } else { 'NO_QUALIFIED_OWNER' }
$result = [ordered]@{
    schema='wave4-task08-result-v1';task='08-notification-richpresence';status=$status
    requestedMaximumOwners=6;selectedOwners=$owners.Count;qualifiedOwners=if($successful){$owners.Count}else{0}
    ordinaryClasses=if($successful){$compiledRows.Count}else{0};adaptedClasses=0;totalQualifiedClasses=if($successful){$compiledRows.Count}else{0}
    owners=@($sourceRows | ForEach-Object {
        $ownerName = $_.owner
        [ordered]@{owner=$ownerName;closure=$_.originalClosure;emitted=@($compiledRows | Where-Object { $_.entry -eq ($ownerName + '.class') } | ForEach-Object {$_.entry});qualified=$successful}
    })
    originalJarSha256=$originalHash;measurement=('evidence/' + $run + '/measurement.json');commandReceipts=@($manifest.commands);strictReports=@($strictSummaries)
    qualification='Static source compilation and dual structural matches are not byte identity, behavioral equivalence, full JVM verification, standalone buildability, or admission.'
    admissionsWritten=0;targetClassesLoadedOrExecuted=$false;wholeClientReadiness='UNKNOWN'
}
$result | ConvertTo-Json -Depth 100 | Set-Content -LiteralPath (Join-Path $task 'result.json') -Encoding utf8
$reportText = @(
    '# Wave4 Task08 — notification and richpresence', '',
    "Status: **$status**. Qualified complete owners: **$(if($successful){$owners.Count}else{0})**; ordinary identities: **$(if($successful){$compiledRows.Count}else{0})**; adapted identities: **0**.", '',
    '## Scope and controls', '',
    'Only the assigned Apollo notification/v1 and richpresence/v1 packages were considered. Three small top-level OrBuilder interface owners were selected from unchanged CFR raw source copies. Each original dollar closure contains only its top-level interface class. Other generated message owners and SchemaProto registry owners were not selected because they are larger generated implementations, not small interface units. The admitted baseline chain and prior reservation snapshots were checked before selection; no admissions or reservations were changed. See `evidence/attempt-03/eligibility.json` for the pinned checks.', '',
    ('Original JAR SHA-256: ' + $originalHash + '.'), '',
    '## Compilation and strict verification', '',
    ('- JDK8 javac exit: **' + $compile.exitCode + '**; emitted classes: **' + $compiledRows.Count + '**.'),
    ('- Current verifier: **' + $strictSummaries[0].matched + '/' + $strictSummaries[0].selected + ' MATCH**, ' + $strictSummaries[0].mismatched + ' MISMATCH, ' + $strictSummaries[0].unresolved + ' unresolved; exit ' + $strictSummaries[0].exitCode + '.'),
    ('- Historical verifier: **' + $strictSummaries[1].matched + '/' + $strictSummaries[1].selected + ' MATCH**, ' + $strictSummaries[1].mismatched + ' MISMATCH, ' + $strictSummaries[1].unresolved + ' unresolved; exit ' + $strictSummaries[1].exitCode + '.'), '',
    ('Exact source/original/output hashes, original closures, genuine supplier origins, command receipts/logs, and both full strict reports are recorded in `evidence/' + $run + '/measurement.json` and the owned build tree. The original JAR was not on the verifier-independent code execution path and no recovered class was loaded or run.'), '',
    '## Rejected probe and limitations', '',
    '`DisplayNotificationMessageOrBuilder` was retained as a rejected probe after both strict verifiers found the same six `Deprecated` annotation differences. It is excluded from this three-owner result; full source, output hashes, and reports remain in `evidence/attempt-02/`.', '',
    'Structural MATCH is not original-byte or source-text identity, complete JVM verification, dependency closure, runtime behavior, or client readiness. No admissions were written.'
)
$reportText | Set-Content -LiteralPath (Join-Path $task 'REPORT.md') -Encoding utf8
Write-Output "Task08 measurement complete: status=$status, owners=$($owners.Count), outputs=$($compiledRows.Count), javac=$($compile.exitCode), current=$($strictSummaries[0].exitCode), historical=$($strictSummaries[1].exitCode)"
