$ErrorActionPreference = 'Stop'
Set-StrictMode -Version Latest
Add-Type -AssemblyName System.IO.Compression
Add-Type -AssemblyName System.IO.Compression.FileSystem

$Root = [IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../..'))
$Own = $PSScriptRoot
$Build = Join-Path $Root 'fabric-mod/build/input-controls-extensions-v11-retry-proof'
$Evidence = Join-Path $Own 'evidence'
$Commands = Join-Path $Evidence 'commands'
$Archives = Join-Path $Own 'archives'
$Jdk = 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot'
$Java = Join-Path $Jdk 'bin/java.exe'
$Javac = Join-Path $Jdk 'bin/javac.exe'
$Javap = Join-Path $Jdk 'bin/javap.exe'
$Owner = 'com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ORRHOCCIOCCOHRHRRCRHRCROROCIOI/HRIIORRRCCIIHRRIOHOHHIHROCIOHI'
$Entry = $Owner + '.class'
$BinaryOwner = $Owner.Replace('/', '.')
$RawSource = Join-Path $Root ('decompiled/render-complete/raw/' + $Owner + '.java')
$Neighbor = Join-Path $Root 'decompiled/render-complete/raw/com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ORRHOCCIOCCOHRHRRCRHRCROROCIOI/HHIICHROIRHHCIRCIIOCOOHICCRIOC.java'
$Source = Join-Path $Own ('sources/' + $Owner + '.java')
$Original = Join-Path $Root 'lunar-original.jar'
$Verifier = Join-Path $Root 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'
$RoundtripRunner = Join-Path $Root 'fabric-mod/tools/deobfuscation/OriginalRoundtrip.java'
$CompilerWorker = Join-Path $Root 'fabric-mod/tools/deobfuscation/OriginalSourceCompiler.java'
$Acceleration = Join-Path $Root 'fabric-mod/docs/deobfuscation/roundtrip/ACCELERATION-RESEARCH.md'
$Cycle9Coord = Join-Path $Root 'decompiled/roundtrip-candidates/cycle-v9-coordination'
$Cycle10Coord = Join-Path $Root 'decompiled/roundtrip-candidates/cycle-v10-coordination'
$CycleIndex = Join-Path $Root 'decompiled/roundtrip-candidates/cycle-index-v8/class-index.json'
$Admissions9 = Join-Path $Root 'decompiled/roundtrip-candidates/coordinator-admissions-v9'
$Admissions10 = Join-Path $Root 'decompiled/roundtrip-candidates/coordinator-admissions-v10'
$Cycle11Coord = Join-Path $Root 'decompiled/roundtrip-candidates/cycle-v11-coordination'
$Reservations11 = Join-Path $Cycle11Coord 'reserved-inputs.json'
$Controls6 = Join-Path $Root 'decompiled/roundtrip-candidates/input-controls-v6'
$Controls7 = Join-Path $Root 'decompiled/roundtrip-candidates/input-controls-v7'
$Controls8 = Join-Path $Root 'decompiled/roundtrip-candidates/input-controls-v8'
$Controls9 = Join-Path $Root 'decompiled/roundtrip-candidates/input-controls-v9'
$Controls10 = Join-Path $Root 'decompiled/roundtrip-candidates/input-controls-v10'
$LatestAdmission = Join-Path $Admissions10 'admissions-009.json'

function Get-Sha256([string]$Path) {
    (Get-FileHash -LiteralPath $Path -Algorithm SHA256).Hash.ToLowerInvariant()
}

function Write-Json([string]$Path, $Value) {
    $Text = ConvertTo-Json -InputObject $Value -Depth 30
    [IO.File]::WriteAllText($Path, $Text + [Environment]::NewLine, [Text.UTF8Encoding]::new($false))
}

function Get-Relative([string]$Path) {
    [IO.Path]::GetRelativePath($Root, (Resolve-Path -LiteralPath $Path).Path).Replace('\', '/')
}

function Get-FileObservation([string]$Path, [string]$Role, [string]$Timing) {
    $Resolved = (Resolve-Path -LiteralPath $Path).Path
    [pscustomobject]@{
        path = [IO.Path]::GetRelativePath($Root, $Resolved).Replace('\', '/')
        resolvedPath = $Resolved
        role = $Role
        timing = $Timing
        bytes = (Get-Item -LiteralPath $Resolved).Length
        sha256 = Get-Sha256 $Resolved
    }
}

function Invoke-Recorded([string]$Label, [string]$Executable, [string[]]$Arguments, [string[]]$Inputs, [int]$TimeoutSeconds = 240) {
    $StdoutPath = Join-Path $Commands ($Label + '.stdout.txt')
    $StderrPath = Join-Path $Commands ($Label + '.stderr.txt')
    $ReceiptPath = Join-Path $Commands ($Label + '.json')
    if (Test-Path -LiteralPath $ReceiptPath) { throw "Refusing to replay an existing command receipt: $Label" }

    $Info = [Diagnostics.ProcessStartInfo]::new()
    $Info.FileName = (Resolve-Path -LiteralPath $Executable).Path
    $Info.WorkingDirectory = $Root
    $Info.UseShellExecute = $false
    $Info.CreateNoWindow = $true
    $Info.RedirectStandardOutput = $true
    $Info.RedirectStandardError = $true
    foreach ($Argument in $Arguments) { [void]$Info.ArgumentList.Add([string]$Argument) }
    $Removed = [Collections.Generic.List[object]]::new()
    foreach ($Name in @('JAVA_TOOL_OPTIONS', 'JDK_JAVA_OPTIONS', '_JAVA_OPTIONS', 'CLASSPATH', 'JDK_JAVAC_OPTIONS')) {
        if ($Info.Environment.ContainsKey($Name)) {
            $Value = $Info.Environment[$Name]
            $ValueHash = [Convert]::ToHexString([Security.Cryptography.SHA256]::HashData([Text.Encoding]::UTF8.GetBytes($Value))).ToLowerInvariant()
            $Removed.Add([pscustomobject]@{ name = $Name; valueSha256 = $ValueHash })
            [void]$Info.Environment.Remove($Name)
        }
    }
    $InputRows = @($Inputs | Sort-Object -Unique | ForEach-Object { Get-FileObservation $_ ('command input: ' + $Label) 'immediately-before-process-start' })
    $Started = [DateTimeOffset]::UtcNow.ToString('o')
    $Process = [Diagnostics.Process]::new()
    $Process.StartInfo = $Info
    $Stdout = ''
    $Stderr = ''
    $StdoutTask = $null
    $StderrTask = $null
    $Failure = $null
    $TimedOut = $false
    $ExitCode = $null
    try {
        if (-not $Process.Start()) { throw "Could not start process: $Label" }
        $StdoutTask = $Process.StandardOutput.ReadToEndAsync()
        $StderrTask = $Process.StandardError.ReadToEndAsync()
        if (-not $Process.WaitForExit($TimeoutSeconds * 1000)) {
            $TimedOut = $true
            $Process.Kill($true)
            $Process.WaitForExit()
        }
        $Process.WaitForExit()
        $Stdout = $StdoutTask.GetAwaiter().GetResult()
        $Stderr = $StderrTask.GetAwaiter().GetResult()
        $ExitCode = $Process.ExitCode
    } catch {
        $Failure = $_.Exception.Message
        if ($Process -and -not $Process.HasExited) { try { $Process.Kill($true); $Process.WaitForExit() } catch { } }
        if ($null -ne $StdoutTask -and $StdoutTask.IsCompleted) { try { $Stdout = $StdoutTask.GetAwaiter().GetResult() } catch { } }
        if ($null -ne $StderrTask -and $StderrTask.IsCompleted) { try { $Stderr = $StderrTask.GetAwaiter().GetResult() } catch { } }
        if ($Process -and $Process.HasExited) { try { $ExitCode = $Process.ExitCode } catch { } }
    }
    [IO.File]::WriteAllText($StdoutPath, $Stdout, [Text.UTF8Encoding]::new($false))
    [IO.File]::WriteAllText($StderrPath, $Stderr, [Text.UTF8Encoding]::new($false))
    $Receipt = [pscustomobject]@{
        schema = 'input-controls-v11-command-receipt-v1'
        label = $Label
        argv = @($Info.FileName) + $Arguments
        cwd = $Root
        startedAtUtc = $Started
        endedAtUtc = [DateTimeOffset]::UtcNow.ToString('o')
        timeoutSeconds = $TimeoutSeconds
        inputs = $InputRows
        removedJavaEnvironmentOverrides = @($Removed.ToArray())
        status = if ($TimedOut) { 'timed-out' } elseif ($null -ne $Failure) { 'wrapper-failed' } else { 'completed' }
        timedOut = $TimedOut
        wrapperError = $Failure
        exitCode = $ExitCode
        stdout = [pscustomobject]@{ path = [IO.Path]::GetRelativePath($Root, $StdoutPath).Replace('\', '/'); bytes = ([IO.File]::ReadAllBytes($StdoutPath)).Length; sha256 = Get-Sha256 $StdoutPath }
        stderr = [pscustomobject]@{ path = [IO.Path]::GetRelativePath($Root, $StderrPath).Replace('\', '/'); bytes = ([IO.File]::ReadAllBytes($StderrPath)).Length; sha256 = Get-Sha256 $StderrPath }
    }
    Write-Json $ReceiptPath $Receipt
    $Receipt
}

function Add-ClassIdentities($Value, [Collections.Generic.HashSet[string]]$Entries, [Collections.Generic.HashSet[string]]$Owners) {
    if ($null -eq $Value) { return }
    if ($Value -is [string]) {
        $Text = [string]$Value
        if ($Text.EndsWith('.class', [StringComparison]::Ordinal)) { [void]$Entries.Add($Text) }
        if ($Text -eq $Owner -or $Text -eq $BinaryOwner -or $Text -eq ($Owner + '.java')) { [void]$Owners.Add($Text) }
        return
    }
    if ($Value -is [Collections.IDictionary]) {
        foreach ($Item in $Value.Values) { Add-ClassIdentities $Item $Entries $Owners }
        return
    }
    if ($Value -is [System.Collections.IEnumerable]) {
        foreach ($Item in $Value) { Add-ClassIdentities $Item $Entries $Owners }
        return
    }
    if ($Value -is [ValueType]) { return }
    foreach ($Property in $Value.PSObject.Properties) { Add-ClassIdentities $Property.Value $Entries $Owners }
}

function Read-ZipMember([IO.Compression.ZipArchiveEntry]$Member) {
    $Stream = $Member.Open()
    try {
        $Memory = [IO.MemoryStream]::new()
        $Stream.CopyTo($Memory)
        $Bytes = $Memory.ToArray()
        $Memory.Dispose()
        return ,$Bytes
    } finally { $Stream.Dispose() }
}

function Get-ZipMembers([string]$Path) {
    $Archive = [IO.Compression.ZipFile]::OpenRead($Path)
    try {
        $Rows = @($Archive.Entries | Sort-Object FullName | ForEach-Object {
            $Bytes = Read-ZipMember $_
            [ordered]@{ entry = $_.FullName; bytes = $Bytes.Length; sha256 = [Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($Bytes)).ToLowerInvariant() }
        })
        return $Rows
    } finally { $Archive.Dispose() }
}

if (Test-Path -LiteralPath $Build) { throw "Refusing to overwrite existing build scratch: $Build" }
if (Test-Path -LiteralPath (Join-Path $Own 'inventory.json')) { throw 'Terminal inventory exists; refusing to rerun.' }
foreach ($Path in @($Java, $Javac, $Javap, $RawSource, $Neighbor, $Original, $Verifier, $RoundtripRunner, $CompilerWorker, $Acceleration, $CycleIndex, $LatestAdmission, $Reservations11)) {
    if (-not (Test-Path -LiteralPath $Path -PathType Leaf)) { throw "Required input is missing: $Path" }
}

$ExpectedSnapshotSha = '546ffb162d46a0ebc34923ecadccbd43c76afbc7f8557c95ecb7492db69c98fc'
if ((Get-Sha256 $Reservations11) -ne $ExpectedSnapshotSha) { throw 'Published v11 reservation snapshot SHA-256 does not match the supplied pin.' }
$ReservationSnapshot = Get-Content -Raw -LiteralPath $Reservations11 | ConvertFrom-Json
if ($ReservationSnapshot.baseline.union -ne 622 -or $ReservationSnapshot.admitted_entries.Count -ne 622 -or $ReservationSnapshot.proposal_only_count -ne 43 -or $ReservationSnapshot.unadmitted_v10_proposal_entries.Count -ne 43 -or $ReservationSnapshot.reserved_source_owner_roots.Count -ne 517) { throw 'Published v11 reservation snapshot counts do not match the supplied scope.' }
if ($ReservationSnapshot.verifier.sha256 -ne '89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87' -or $ReservationSnapshot.original_jar.sha256 -ne '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441' -or $ReservationSnapshot.verifier.policy -ne 'resolved-class-structure-v1') { throw 'Published snapshot does not carry the supplied verifier/original-JAR/policy pins.' }
if ((Get-Sha256 $Original) -ne $ReservationSnapshot.original_jar.sha256 -or (Get-Sha256 $Verifier) -ne $ReservationSnapshot.verifier.sha256) { throw 'Original JAR or unchanged strict verifier differs from the supplied pin.' }

$AdmissionFiles = @(Get-ChildItem -LiteralPath $Admissions9 -Filter 'admissions-*.json' -File | Sort-Object Name | ForEach-Object FullName)
$AdmissionFiles += @(Get-ChildItem -LiteralPath $Admissions10 -Filter 'admissions-*.json' -File | Sort-Object Name | ForEach-Object FullName)
if ($AdmissionFiles.Count -eq 0 -or $AdmissionFiles[-1] -ne $LatestAdmission) { throw 'Latest coordinator admission is not the terminal v10 admission record.' }

$HistoricalFiles = @(
    (Join-Path $Cycle9Coord 'README.md'), (Join-Path $Cycle9Coord 'reserved-inputs.json'),
    (Join-Path $Cycle10Coord 'README.md'), (Join-Path $Cycle10Coord 'launch-receipt.json'),
    $Reservations11,
    $CycleIndex, (Join-Path $Admissions9 'admissions-008.json'), $LatestAdmission,
    (Join-Path $Controls9 'accepted-entries.json'), (Join-Path $Controls9 'selection.json'), (Join-Path $Controls9 'RESULT.md'),
    (Join-Path $Controls8 'evidence/selection-and-deduplication.json'), (Join-Path $Controls8 'RESULT.md'),
    (Join-Path $Controls7 'selection.json'), (Join-Path $Controls7 'RESULT.md'),
    (Join-Path $Controls6 'RESULT.md'),
    (Join-Path $Controls10 'selection.json'), (Join-Path $Controls10 'accepted-classes.json'), (Join-Path $Controls10 'result.json'),
    (Join-Path $Controls10 'RESULT.md'), (Join-Path $Controls10 'evidence/reservation-check.json'),
    (Join-Path $Controls10 'evidence/unreserved-input-survey.json'), (Join-Path $Controls10 'evidence/deferred-frontier.json'),
    (Join-Path $Root 'fabric-mod/tools/deobfuscation/OriginalRoundtrip.java'),
    (Join-Path $Root 'fabric-mod/tools/deobfuscation/OriginalSourceCompiler.java'),
    (Join-Path $Root 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'),
    (Join-Path $Root 'fabric-mod/docs/deobfuscation/roundtrip/ACCELERATION-RESEARCH.md'),
    (Join-Path $Root ('decompiled/render-complete/raw/' + $Owner + '.java')),
    $Neighbor, $Original
)
$HistoricalFiles += $AdmissionFiles
$HistoricalFiles = @($HistoricalFiles | Sort-Object -Unique)
foreach ($Path in $HistoricalFiles) { if (-not (Test-Path -LiteralPath $Path -PathType Leaf)) { throw "Required sealed coordination/prior evidence is missing: $Path" } }

# The initial orientation reads preceded this owned run. These are fresh identity pins,
# not claims about when the prior reads first occurred.
$ProtectedBefore = @($HistoricalFiles | ForEach-Object { Get-FileObservation $_ 'sealed coordination, baseline, prior input result, source, archive, or unchanged tool' 'current-pin-after-prior-orientation-reads-before-new-measurement' })
$AdmissionDocuments = @($AdmissionFiles | ForEach-Object { Get-Content -Raw -LiteralPath $_ | ConvertFrom-Json })
$AdmissionContributionRelativePaths = @($AdmissionDocuments | ForEach-Object { if ($_.PSObject.Properties.Name -contains 'contribution' -and $_.contribution -and $_.contribution.PSObject.Properties.Name -contains 'path') { $_.contribution.path } } | Where-Object { $_ } | Sort-Object -Unique)
$AdmissionContributionPaths = @($AdmissionContributionRelativePaths | ForEach-Object { Join-Path $Root $_ })
foreach ($Path in $AdmissionContributionPaths) { if (-not (Test-Path -LiteralPath $Path -PathType Leaf)) { throw "A sealed admission contribution manifest is missing: $Path" } }
$ProtectedBefore += @($AdmissionContributionPaths | ForEach-Object { Get-FileObservation $_ 'sealed coordinator admission contribution accepted manifest' 'current-pin-after-admission-record-read-before-reservation-check' })
$SnapshotPinnedInputs = @($ReservationSnapshot.pinned_inputs | ForEach-Object { Join-Path $Root $_.path })
foreach ($Path in $SnapshotPinnedInputs) { if (-not (Test-Path -LiteralPath $Path -PathType Leaf)) { throw "Published reservation snapshot input is missing: $Path" } }
$ProtectedBefore += @($SnapshotPinnedInputs | ForEach-Object { Get-FileObservation $_ 'published cycle v11 reservation snapshot referenced input' 'current-pin-before-source-selection-and-measurement' })
$SnapshotMismatches = @()
foreach ($Pin in $ReservationSnapshot.pinned_inputs) {
    $Absolute = Join-Path $Root $Pin.path
    $ObservedHash = Get-Sha256 $Absolute
    $ObservedBytes = (Get-Item -LiteralPath $Absolute).Length
    if ($ObservedHash -ne $Pin.sha256 -or $ObservedBytes -ne $Pin.bytes) { $SnapshotMismatches += $Pin.path }
}
if ($SnapshotMismatches.Count -gt 0) { throw "Published snapshot referenced inputs differ from their sealed hashes: $($SnapshotMismatches -join ', ')" }
$JdkFiles = @(Get-ChildItem -LiteralPath $Jdk -Recurse -File | Sort-Object FullName | ForEach-Object FullName)
if (-not ($JdkFiles -contains (Resolve-Path -LiteralPath $Java).Path) -or -not ($JdkFiles -contains (Resolve-Path -LiteralPath $Javac).Path) -or -not ($JdkFiles -contains (Resolve-Path -LiteralPath $Javap).Path)) { throw 'Pinned JDK inventory does not include every required launcher.' }
$JdkObservations = @($JdkFiles | ForEach-Object { Get-FileObservation $_ 'installed Temurin JDK 17 toolchain' 'before-first-Java-or-javac-process' })

$Reservations = Get-Content -Raw -LiteralPath (Join-Path $Cycle9Coord 'reserved-inputs.json') | ConvertFrom-Json
$BaselineIndex = Get-Content -Raw -LiteralPath $CycleIndex | ConvertFrom-Json
$Admission9 = Get-Content -Raw -LiteralPath (Join-Path $Admissions9 'admissions-008.json') | ConvertFrom-Json
$Admission10 = Get-Content -Raw -LiteralPath $LatestAdmission | ConvertFrom-Json
if ($Admission10.previous.path -ne 'decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-008.json') { throw 'Latest v10 admission does not extend the admission frozen in the published v11 snapshot.' }
$PreviousAdmissionPin = @($ReservationSnapshot.pinned_inputs | Where-Object { $_.path -eq $Admission10.previous.path }) | Select-Object -First 1
if ($null -eq $PreviousAdmissionPin -or $Admission10.previous.sha256 -ne $PreviousAdmissionPin.sha256) { throw 'Latest v10 admission previous-record hash does not match the published snapshot.' }
$V10ReservationCheck = Get-Content -Raw -LiteralPath (Join-Path $Controls10 'evidence/reservation-check.json') | ConvertFrom-Json
$EntrySet = [Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
$OwnerSet = [Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
foreach ($Document in @($Reservations, $BaselineIndex, $Admission9, $Admission10, $V10ReservationCheck,
        (Get-Content -Raw -LiteralPath (Join-Path $Controls9 'accepted-entries.json') | ConvertFrom-Json),
        (Get-Content -Raw -LiteralPath (Join-Path $Controls10 'accepted-classes.json') | ConvertFrom-Json),
        (Get-Content -Raw -LiteralPath (Join-Path $Controls10 'selection.json') | ConvertFrom-Json))) {
    Add-ClassIdentities $Document $EntrySet $OwnerSet
}
foreach ($AdmissionPath in $AdmissionFiles) {
    $Document = Get-Content -Raw -LiteralPath $AdmissionPath | ConvertFrom-Json
    Add-ClassIdentities $Document $EntrySet $OwnerSet
}
foreach ($ContributionPath in $AdmissionContributionPaths) {
    $Document = Get-Content -Raw -LiteralPath $ContributionPath | ConvertFrom-Json
    Add-ClassIdentities $Document $EntrySet $OwnerSet
}
$V11AdmittedEntries = [Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
foreach ($Row in $ReservationSnapshot.admitted_entries) { [void]$V11AdmittedEntries.Add([string]$Row.entry) }
$V11ProposalEntries = [Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
foreach ($Row in $ReservationSnapshot.unadmitted_v10_proposal_entries) { [void]$V11ProposalEntries.Add([string]$Row.entry) }
$V11OwnerRoots = [Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
foreach ($RootOwner in $ReservationSnapshot.reserved_source_owner_roots) { [void]$V11OwnerRoots.Add([string]$RootOwner) }
$V11RootIntersections = @($V11OwnerRoots | Where-Object { $Owner -eq $_ -or $Owner.StartsWith($_ + '$', [StringComparison]::Ordinal) -or $_.StartsWith($Owner + '$', [StringComparison]::Ordinal) -or $Owner.StartsWith($_ + '/', [StringComparison]::Ordinal) -or $_.StartsWith($Owner + '/', [StringComparison]::Ordinal) })
$V11NestedEntryIntersections = @(@($V11AdmittedEntries) + @($V11ProposalEntries) | Where-Object { $_.StartsWith($Owner + '$', [StringComparison]::Ordinal) -or $_ -eq $Entry })
$CandidateIntersection = [ordered]@{
    exactEntry = $EntrySet.Contains($Entry)
    nestedEntryPrefix = @($EntrySet | Where-Object { $_.StartsWith($Owner + '$', [StringComparison]::Ordinal) })
    exactOwner = $OwnerSet.Contains($Owner) -or $OwnerSet.Contains($BinaryOwner)
    cycleV11AdmittedExact = $V11AdmittedEntries.Contains($Entry)
    cycleV11ProposalExact = $V11ProposalEntries.Contains($Entry)
    cycleV11RootIntersections = $V11RootIntersections
    cycleV11NestedEntryIntersections = $V11NestedEntryIntersections
}
if ($CandidateIntersection.exactEntry -or $CandidateIntersection.exactOwner -or $CandidateIntersection.nestedEntryPrefix.Count -gt 0 -or $V11AdmittedEntries.Contains($Entry) -or $V11ProposalEntries.Contains($Entry) -or $V11RootIntersections.Count -gt 0 -or $V11NestedEntryIntersections.Count -gt 0) {
    throw "Candidate owner is already present in a frozen reservation, prior selection, accepted manifest, or admission: $Owner"
}

$Jar = [IO.Compression.ZipFile]::OpenRead($Original)
try {
    $Names = @($Jar.Entries | ForEach-Object FullName)
    if (($Names | Select-Object -Unique).Count -ne $Names.Count) { throw 'Original archive contains duplicate central-directory names.' }
    $ClassNames = @($Names | Where-Object { $_.EndsWith('.class', [StringComparison]::Ordinal) })
    $CaseAliases = @($ClassNames | Group-Object { $_.ToLowerInvariant() } | Where-Object Count -gt 1)
    if ($CaseAliases.Count -gt 0) { throw 'Original archive has class-entry case aliases; refusing ambiguous selection.' }
    $Closure = @($Jar.Entries | Where-Object { $_.FullName -eq $Entry -or $_.FullName.StartsWith($Owner + '$', [StringComparison]::Ordinal) })
    $MultiRelease = @($Jar.Entries | Where-Object { $_.FullName -match '^META-INF/versions/[^/]+/' -and ($_.FullName.EndsWith('/' + $Entry, [StringComparison]::Ordinal) -or $_.FullName.Contains('/' + $Owner + '$')) })
    if ($Closure.Count -ne 1 -or $Closure[0].FullName -ne $Entry -or $MultiRelease.Count -gt 0) { throw "Original class owner closure is not a unique standalone class: closure=$($Closure.Count), multiRelease=$($MultiRelease.Count)." }
    $OriginalClassBytes = Read-ZipMember $Closure[0]
} finally { $Jar.Dispose() }
$OriginalClassHash = [Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($OriginalClassBytes)).ToLowerInvariant()
$Major = ([int]$OriginalClassBytes[6] * 256) + [int]$OriginalClassBytes[7]
if ($Major -ne 61) { throw "Pinned JDK --release 17 target does not match original class major: $Major" }

$CurrentAdmission = $Admission10.current
if ($CurrentAdmission.ordinary -ne 303 -or $CurrentAdmission.adapted -ne 320 -or $CurrentAdmission.union -ne 623) { throw 'Unexpected latest admitted baseline; refresh coordination review before selection.' }
$SourceText = [IO.File]::ReadAllText($RawSource)
$NeighborText = [IO.File]::ReadAllText($Neighbor)
if ($SourceText -notmatch 'enum HRIIORRRCCIIHRRIOHOHHIHROCIOHI\s*\{\s*MINECRAFT\s*,\s*LUNAR\s*;') { throw 'Candidate source no longer has the reviewed input-source enum shape.' }
if ($NeighborText -notmatch 'private final HRIIORRRCCIIHRRIOHOHHIHROCIOHI\s+\w+;') { throw 'Adjacent key-source record no longer declares the candidate enum as a field.' }

$SourceDirectory = Split-Path -Parent $Source
[void](New-Item -ItemType Directory -Path $SourceDirectory -Force)
if (Test-Path -LiteralPath $Source) { throw 'Compiler source already exists; refusing to overwrite.' }
[IO.File]::WriteAllBytes($Source, [IO.File]::ReadAllBytes($RawSource))
$SourceHash = Get-Sha256 $Source
$RawHash = Get-Sha256 $RawSource
if ($SourceHash -ne $RawHash) { throw 'Selected compiler source copy is not byte-identical to the raw CFR source.' }

[void](New-Item -ItemType Directory -Path $Evidence -Force)
[void](New-Item -ItemType Directory -Path $Commands -Force)
[void](New-Item -ItemType Directory -Path $Archives -Force)
[void](New-Item -ItemType Directory -Path $Build -Force)
$EmptySourcepath = Join-Path $Build 'empty-sourcepath'
$EmptyClasspath = Join-Path $Build 'empty-classpath'
$ToolClasses = Join-Path $Build 'tools'
$TargetClasses = Join-Path $Build 'target-classes'
foreach ($Path in @($EmptySourcepath, $EmptyClasspath, $ToolClasses, $TargetClasses)) { [void](New-Item -ItemType Directory -Path $Path -Force) }

$PriorEvidencePins = @($ProtectedBefore | ForEach-Object { [ordered]@{ path = $_.path; bytes = $_.bytes; sha256 = $_.sha256; role = $_.role; timing = $_.timing } })
$Selection = [ordered]@{
    schema = 'input-controls-v11-preregistration-v1'
    registeredAtUtc = [DateTimeOffset]::UtcNow.ToString('o')
    campaign = 'input-controls-extensions-v11'
    retryScope = 'input-controls-extensions-v11-retry'
    publishedReservation = [ordered]@{ path = Get-Relative $Reservations11; sha256 = $ExpectedSnapshotSha; suppliedCommit = '5defbe95798e1349e06e7b616173cf1699357d62'; commitQualification = 'User-supplied provenance; no Git command was used.'; admittedEntries = $V11AdmittedEntries.Count; proposalOnlyEntries = $V11ProposalEntries.Count; reservedOwnerRoots = $V11OwnerRoots.Count; pinnedInputsVerified = $SnapshotPinnedInputs.Count }
    baseline = [ordered]@{ path = (Get-Relative $LatestAdmission); sha256 = Get-Sha256 $LatestAdmission; ordinary = $CurrentAdmission.ordinary; adapted = $CurrentAdmission.adapted; union = $CurrentAdmission.union; publishedV11SnapshotUnion = $ReservationSnapshot.baseline.union }
    policy = 'resolved-class-structure-v1 unchanged'
    hypothesis = 'H1: compile one unchanged input-source enum with Temurin javac 17 --release 17; verify its complete standalone original owner closure.'
    sourceWitness = 'This two-value MINECRAFT/LUNAR enum is the source field type in the adjacent key-source record; it is a narrow keybinding/input model dependency, not a lifecycle or UI implementation.'
    sourceUnits = @([ordered]@{ owner = $Owner; rawSource = (Get-Relative $RawSource); source = [IO.Path]::GetRelativePath($Root, $Source).Replace('\', '/'); rawSha256 = $RawHash; sourceSha256 = $SourceHash; changes = @() })
    sourceContextWitness = [ordered]@{ adjacentRecord = (Get-Relative $Neighbor); adjacentRecordSha256 = Get-Sha256 $Neighbor; relation = 'The neighboring input key-source record declares this enum as its source component.' }
    expectedEntries = @($Entry)
    originalClosures = @([ordered]@{ owner = $Owner; entry = $Entry; originalSha256 = $OriginalClassHash; bytes = $OriginalClassBytes.Length; major = $Major; complete = $true })
    classpath = @([ordered]@{ path = 'lunar-original.jar'; role = 'OriginalRoundtrip protocol requirement; selected target owner is excluded from javac lookup by the unchanged compiler worker'; sha256 = Get-Sha256 $Original })
    targetOwnerHiddenFromClasspath = $true
    sourcepath = 'explicit empty directory'
    compilerRelease = 17
    dependencyClosure = [ordered]@{ targetReferencedClientTypes = @(); javaBaseSupplier = 'java.lang.Enum'; noStubs = $true; noDownloads = $true; noSourceChanges = $true }
    reservationChecks = [ordered]@{ candidateIntersection = $CandidateIntersection; currentAdmissionDisjoint = $true; checkedEvidence = $PriorEvidencePins }
    maximumMaterialHypotheses = 3
    materialHypothesesRegistered = 1
    optionalSubsetCompilesRegistered = 0
    noTargetExecution = $true
}
Write-Json (Join-Path $Own 'selection.json') $Selection

$BatchPath = Join-Path $Own 'roundtrip-batch.json'
$Batch = [ordered]@{
    schema = 'original-roundtrip-batch-v1'
    id = 'input-controls-extensions-v11-retry'
    release = 17
    sourceRoot = 'decompiled/roundtrip-candidates/input-controls-extensions-v11-retry/sources'
    sources = @($Owner + '.java')
    classpath = @('lunar-original.jar')
    hiddenClasspathClasses = @($BinaryOwner)
}
Write-Json $BatchPath $Batch

Write-Json (Join-Path $Evidence 'input-observations.json') ([ordered]@{
    schema = 'input-controls-v11-input-observations-v1'
    observedAtUtc = [DateTimeOffset]::UtcNow.ToString('o')
    historicalInputs = $ProtectedBefore
    installedJdkFiles = $JdkObservations
    sourceCompilerInput = Get-FileObservation $Source 'unchanged candidate compiler source' 'after-historical-source-read-before-target-compile'
    adjacentInputRecord = Get-FileObservation $Neighbor 'scope witness only; not a compiler input' 'after-historical-context-read-before-target-compile'
    originalClass = [ordered]@{ entry = $Entry; sha256 = $OriginalClassHash; bytes = $OriginalClassBytes.Length; major = $Major }
})

$JavacVersion = Invoke-Recorded '01-javac17-version' $Javac @('-version') @($Javac)
$JavaVersion = Invoke-Recorded '02-java17-version' $Java @('-version') @($Java)
$JavapVersion = Invoke-Recorded '03-javap17-version' $Javap @('-version') @($Javap)
$OriginalJavap = Invoke-Recorded '04-original-static-javap' $Javap @('-J-Xmx256m', '-v', '-p', '-c', '-s', '-classpath', $Original, $BinaryOwner) @($Javap, $Original)
if ($JavacVersion.exitCode -ne 0 -or $JavaVersion.exitCode -ne 0 -or $JavapVersion.exitCode -ne 0 -or $OriginalJavap.exitCode -ne 0) { throw 'Tool identity or original static-inspection command failed; retained receipts are incomplete evidence only.' }

$RunnerSnapshot = Join-Path $Build 'OriginalRoundtrip-source-reference.java'
$WorkerSnapshot = Join-Path $Build 'OriginalSourceCompiler-source-reference.java'
$VerifierSnapshot = Join-Path $Build 'RecoveredClassVerifier-source-reference.java'
[IO.File]::WriteAllBytes($RunnerSnapshot, [IO.File]::ReadAllBytes($RoundtripRunner))
[IO.File]::WriteAllBytes($WorkerSnapshot, [IO.File]::ReadAllBytes($CompilerWorker))
[IO.File]::WriteAllBytes($VerifierSnapshot, [IO.File]::ReadAllBytes($Verifier))
$RunnerCompile = Invoke-Recorded '05-compile-unchanged-roundtrip-runner' $Javac @('-J-Xmx512m', '-proc:none', '-implicit:none', '-g:none', '--release', '17', '-sourcepath', $EmptySourcepath, '-classpath', $EmptyClasspath, '-d', $ToolClasses, $RoundtripRunner) @($Javac, $RoundtripRunner)
if ($RunnerCompile.exitCode -ne 0) { throw 'Existing roundtrip runner did not compile unchanged; no target hypothesis was run.' }

$RoundtripOutput = Join-Path $Build 'roundtrip'
$RoundtripArgs = @('-Xmx512m', '-cp', $ToolClasses, 'OriginalRoundtrip', '--workspace-root', $Root, '--manifest', $BatchPath, '--output', $RoundtripOutput, '--javac', $Javac, '--timeout-seconds', '240')
$RoundtripReceipt = Invoke-Recorded '06-existing-roundtrip-runner' $Java $RoundtripArgs @($Java, $Original, $RoundtripRunner, $CompilerWorker, $Verifier, $BatchPath, $Source, $Javac) 300
$RunnerReportPath = Join-Path $RoundtripOutput 'report.json'
if (-not (Test-Path -LiteralPath $RunnerReportPath -PathType Leaf)) { throw 'Existing roundtrip runner produced no durable report; preserving the failing stage.' }
$RunnerReport = Get-Content -Raw -LiteralPath $RunnerReportPath | ConvertFrom-Json
$EmittedEntries = @($RunnerReport.generated_class_entries)
$ExactClosure = ($EmittedEntries.Count -eq 1 -and $EmittedEntries[0] -eq $Entry)
$StrictBuildReport = Join-Path $RoundtripOutput 'class-equivalence.json'
$StrictReportPath = Join-Path $Evidence 'strict-full.json'
$Strict = $null
if (Test-Path -LiteralPath $StrictBuildReport -PathType Leaf) {
    [IO.File]::WriteAllBytes($StrictReportPath, [IO.File]::ReadAllBytes($StrictBuildReport))
    $Strict = Get-Content -Raw -LiteralPath $StrictReportPath | ConvertFrom-Json
}
if ($RunnerReport.status -eq 'STRUCTURAL_MATCH' -and -not $ExactClosure) { throw 'Roundtrip runner passed a non-exact emitted scope; retaining evidence without promotion.' }

$CandidateClass = Join-Path $RoundtripOutput ('classes/' + $Entry.Replace('/', '\'))
$CandidateHash = if (Test-Path -LiteralPath $CandidateClass -PathType Leaf) { Get-Sha256 $CandidateClass } else { $null }
$CandidateJavap = $null
if ($null -ne $CandidateHash -and (Test-Path -LiteralPath (Join-Path $RoundtripOutput 'classes')) -and $RoundtripReceipt.exitCode -eq 0 -and $RunnerReport.compile_exit -eq 0 -and $RunnerReport.verification_exit -eq 0) {
    $CandidateJavap = Invoke-Recorded '07-candidate-static-javap' $Javap @('-J-Xmx256m', '-v', '-p', '-c', '-s', '-classpath', (Join-Path $RoundtripOutput 'classes'), $BinaryOwner) @($Javap, $CandidateClass)
}
$StrictRow = $null
if ($null -ne $Strict -and $Strict.results) { $StrictRow = @($Strict.results | Where-Object { $_.entry -eq $Entry }) | Select-Object -First 1 }
$Matched = ($RoundtripReceipt.exitCode -eq 0 -and $RunnerReport.status -eq 'STRUCTURAL_MATCH' -and $RunnerReport.compile_exit -eq 0 -and $RunnerReport.verification_exit -eq 0 -and $ExactClosure -and $null -ne $StrictRow -and $StrictRow.status -eq 'MATCH' -and $Strict.policy -eq 'resolved-class-structure-v1' -and $Strict.selected -eq 1 -and $Strict.matched -eq 1 -and $Strict.mismatched -eq 0 -and $Strict.unresolved -eq 0 -and $Strict.original_missing -eq 0 -and $Strict.errors.Count -eq 0 -and $Strict.original_jar_sha256 -eq (Get-Sha256 $Original))
$NewOrdinary = if ($Matched) { 1 } else { 0 }
$Status = if ($Matched) { 'ONE_COMPLETE_ORDINARY_INPUT_SOURCE_UNIT_MATCH_PENDING_COORDINATOR_ADMISSION' } elseif ($null -eq $Strict) { 'NO_ADDITION_ROUNDTRIP_OR_STRICT_STAGE_INCOMPLETE' } else { 'NO_ADDITION_STRICT_RESULT_NOT_MATCH' }

$EmittedRows = @()
if (Test-Path -LiteralPath (Join-Path $RoundtripOutput 'classes')) {
    $EmittedRows = @(Get-ChildItem -LiteralPath (Join-Path $RoundtripOutput 'classes') -Recurse -File -Filter '*.class' | Sort-Object FullName | ForEach-Object {
        $Relative = [IO.Path]::GetRelativePath((Join-Path $RoundtripOutput 'classes'), $_.FullName).Replace('\', '/')
        [ordered]@{ entry = $Relative; bytes = $_.Length; sha256 = Get-Sha256 $_.FullName }
    })
}
Write-Json (Join-Path $Evidence 'emissions.json') ([ordered]@{ schema = 'input-controls-v11-emissions-v1'; runnerStatus = $RunnerReport.status; compilerExit = $RunnerReport.compile_exit; verifierExit = $RunnerReport.verification_exit; expectedEntries = @($Entry); reportedEntries = $EmittedEntries; completeArchiveReadback = $EmittedRows; exactCompleteClosure = $ExactClosure })
[IO.File]::WriteAllBytes((Join-Path $Evidence 'roundtrip-report.json'), [IO.File]::ReadAllBytes($RunnerReportPath))

$ClassArchivePath = Join-Path $Archives 'h1-all-emitted.jar'
if (Test-Path -LiteralPath $ClassArchivePath) { throw 'Target class archive already exists; refusing to overwrite.' }
$OutputFiles = @()
if (Test-Path -LiteralPath (Join-Path $RoundtripOutput 'classes')) { $OutputFiles = @(Get-ChildItem -LiteralPath (Join-Path $RoundtripOutput 'classes') -Recurse -File -Filter '*.class' | Sort-Object FullName) }
$Zip = [IO.Compression.ZipFile]::Open($ClassArchivePath, [IO.Compression.ZipArchiveMode]::Create)
try {
    foreach ($File in $OutputFiles) {
        $Relative = [IO.Path]::GetRelativePath((Join-Path $RoundtripOutput 'classes'), $File.FullName).Replace('\', '/')
        $Member = $Zip.CreateEntry($Relative, [IO.Compression.CompressionLevel]::Optimal)
        $Input = [IO.File]::OpenRead($File.FullName)
        try { $Output = $Member.Open(); try { $Input.CopyTo($Output) } finally { $Output.Dispose() } } finally { $Input.Dispose() }
    }
} finally { $Zip.Dispose() }
$ClassArchiveMembers = @(Get-ZipMembers $ClassArchivePath)
if (($ClassArchiveMembers.entry -join '|') -ne ($EmittedRows.entry -join '|')) { throw 'Emitted class archive member closure differs from the complete compiler output.' }
foreach ($Row in $EmittedRows) { $Archived = @($ClassArchiveMembers | Where-Object { $_.entry -eq $Row.entry }); if ($Archived.Count -ne 1 -or $Archived[0].sha256 -ne $Row.sha256 -or $Archived[0].bytes -ne $Row.bytes) { throw 'Emitted archive member bytes differ from compiler output.' } }
Write-Json (Join-Path $Evidence 'emitted-archive-readback.json') ([ordered]@{ schema = 'input-controls-v11-emitted-archive-readback-v1'; path = Get-Relative $ClassArchivePath; bytes = (Get-Item -LiteralPath $ClassArchivePath).Length; sha256 = Get-Sha256 $ClassArchivePath; memberCount = $ClassArchiveMembers.Count; members = $ClassArchiveMembers; sourceDirectoryMatches = $true })
$AcceptedRows = @()
if ($Matched) {
    $AcceptedRows = @([ordered]@{ entry = $Entry; pipeline = 'ordinary'; sourceOwner = $Owner; originalSha256 = $OriginalClassHash; candidateSha256 = $CandidateHash; sourceSha256 = $SourceHash; sourcePath = [IO.Path]::GetRelativePath($Root, $Source).Replace('\', '/'); compilerInputPath = [IO.Path]::GetRelativePath($Root, $Source).Replace('\', '/'); compilerInputSha256 = $SourceHash; emittedArchive = 'archives/h1-all-emitted.jar'; emittedArchiveSha256 = Get-Sha256 $ClassArchivePath; emittedArchiveMember = $Entry; emittedMemberSha256 = $ClassArchiveMembers[0].sha256; strictReport = 'evidence/strict-full.json'; strictReportSha256 = Get-Sha256 $StrictReportPath; strictResultPointer = '/results/0'; completeSourceClosure = @($Entry); completeEmittedClosure = @($Entry); complete = $true; compilerInputChanges = @() })
}
$AcceptedStatus = if ($Matched) { 'PENDING_COORDINATOR_ADMISSION' } else { 'NO_ADDITIONS' }
$NoAdditionReason = if ($Matched) { $null } else { 'No complete class identity passed the unchanged full-scope strict check.' }
Write-Json (Join-Path $Own 'accepted-classes.json') ([ordered]@{ schema = 'input-controls-v11-proposed-accepted-classes-v1'; status = $AcceptedStatus; reason = $NoAdditionReason; baseline = $CurrentAdmission.union; new_ordinary = $NewOrdinary; new_adapted = 0; new_union = $NewOrdinary; complete_source_units = $NewOrdinary; classes = $AcceptedRows; noPartialOwnerPromotion = $true })

$ProtectedAfter = @($ProtectedBefore | ForEach-Object {
    $Absolute = $_.resolvedPath
    $AfterHash = Get-Sha256 $Absolute
    [ordered]@{ path = $_.path; bytesBefore = $_.bytes; beforeSha256 = $_.sha256; afterSha256 = $AfterHash; unchanged = ($_.sha256 -eq $AfterHash) }
})
$JdkAfter = @($JdkObservations | ForEach-Object {
    $Absolute = $_.resolvedPath
    $AfterHash = Get-Sha256 $Absolute
    [ordered]@{ path = $_.path; bytesBefore = $_.bytes; beforeSha256 = $_.sha256; afterSha256 = $AfterHash; unchanged = ($_.sha256 -eq $AfterHash) }
})
$ProtectedOk = -not [bool]($ProtectedAfter | Where-Object { -not $_.unchanged }) -and -not [bool]($JdkAfter | Where-Object { -not $_.unchanged })
Write-Json (Join-Path $Own 'protected-hashes.json') ([ordered]@{ schema = 'input-controls-v11-protected-hashes-v1'; priorEvidence = $ProtectedAfter; installedJdk = $JdkAfter; allUnchanged = $ProtectedOk; timingQualification = 'Prior orientation/source reads preceded these fresh pins; this check is not a retrospective guarantee. JDK files were pinned before the first Java/javac process and compared again at terminal readback.' })
Write-Json (Join-Path $Evidence 'protected-readback.json') ([ordered]@{ schema = 'input-controls-v11-protected-readback-v1'; checkedAtUtc = [DateTimeOffset]::UtcNow.ToString('o'); allProtectedInputsUnchanged = $ProtectedOk; priorEvidenceCount = $ProtectedAfter.Count; jdkFileCount = $JdkAfter.Count; changedPriorEvidence = @($ProtectedAfter | Where-Object { -not $_.unchanged }); changedJdkFiles = @($JdkAfter | Where-Object { -not $_.unchanged }) })

$ArchivePath = Join-Path $Archives 'all-build-outputs.zip'
if (Test-Path -LiteralPath $ArchivePath) { throw 'Build-output archive already exists; refusing to overwrite.' }
[IO.Compression.ZipFile]::CreateFromDirectory($Build, $ArchivePath, [IO.Compression.CompressionLevel]::Optimal, $false)
$BuildArchiveMembers = @(Get-ZipMembers $ArchivePath)
Write-Json (Join-Path $Evidence 'archive-readback.json') ([ordered]@{ schema = 'input-controls-v11-build-archive-readback-v1'; path = Get-Relative $ArchivePath; bytes = (Get-Item -LiteralPath $ArchivePath).Length; sha256 = Get-Sha256 $ArchivePath; buildDirectory = [IO.Path]::GetRelativePath($Root, $Build).Replace('\', '/'); memberCount = $BuildArchiveMembers.Count; members = $BuildArchiveMembers })

$StrictSummary = if ($null -ne $Strict) { [ordered]@{ policy = $Strict.policy; selected = $Strict.selected; matched = $Strict.matched; mismatched = $Strict.mismatched; unresolved = $Strict.unresolved; original_missing = $Strict.original_missing; errors = $Strict.errors.Count; selected_scope_matches = $Strict.selected_scope_matches; exitCode = $RunnerReport.verification_exit; report = 'evidence/strict-full.json'; sha256 = Get-Sha256 $StrictReportPath } } else { $null }
$PolicyName = if ($null -ne $Strict) { $Strict.policy } else { 'resolved-class-structure-v1' }
$Result = [ordered]@{
    schema = 'input-controls-v11-result-v1'
    status = $Status
    baseline = $CurrentAdmission
    new_ordinary = $NewOrdinary
    new_adapted = 0
    new_union = $NewOrdinary
    complete_source_units = $NewOrdinary
    wholly_ordinary_source_units = $NewOrdinary
    wholly_adapted_source_units = 0
    mixed_source_units = 0
    incomplete_source_units = 0
    expected_entries = @($Entry)
    emitted_entries = @($EmittedRows | ForEach-Object entry)
    roundtrip = [ordered]@{ commandReceipt = 'evidence/commands/06-existing-roundtrip-runner.json'; runnerStatus = $RunnerReport.status; compileExit = $RunnerReport.compile_exit; verificationExit = $RunnerReport.verification_exit; generatedClassEntries = $EmittedEntries }
    strict = $StrictSummary
    sourceSha256 = $SourceHash
    candidateSha256 = $CandidateHash
    originalSha256 = $OriginalClassHash
    originalJarSha256 = Get-Sha256 $Original
    frozenVerifierSha256 = Get-Sha256 $Verifier
    roundtripRunnerSha256 = Get-Sha256 $RoundtripRunner
    originalSourceCompilerSha256 = Get-Sha256 $CompilerWorker
    protectedInputsUnchanged = $ProtectedOk
    noAdapters = $true
    noTargetExecution = $true
    wholeClientReadiness = 'UNKNOWN'
    archives = [ordered]@{ emitted = [ordered]@{ path = 'archives/h1-all-emitted.jar'; sha256 = Get-Sha256 $ClassArchivePath; members = $ClassArchiveMembers.Count }; build = [ordered]@{ path = 'archives/all-build-outputs.zip'; sha256 = Get-Sha256 $ArchivePath; members = $BuildArchiveMembers.Count } }
}
Write-Json (Join-Path $Own 'result.json') $Result

$SummaryLine = if ($null -ne $Strict) { "$($Strict.matched) MATCH / $($Strict.mismatched) MISMATCH / $($Strict.unresolved) UNRESOLVED / $($Strict.original_missing) original-missing / $($Strict.errors.Count) errors" } else { 'Strict verification did not complete.' }
$ResultText = @"
# Input controls extensions v11 retry result

**$NewOrdinary new ordinary identities, 0 adapted identities, $NewOrdinary complete source units.**

The existing `OriginalRoundtrip` pipeline reports **$SummaryLine** under the unchanged `$PolicyName` policy. The proposal is measured against the latest sealed admission baseline of **$($CurrentAdmission.union)** identities ($($CurrentAdmission.ordinary) ordinary, $($CurrentAdmission.adapted) adapted); the published reservation snapshot separately froze 622 admitted identities and excluded all 43 v10 proposal-only entries and 517 owner roots. Coordinator admission remains separate. Whole-client readiness is unknown.

The selected unchanged source is `$Owner`, an input-source enum referenced by an adjacent key-source record. Its complete original owner closure and compiler emission closure were each exactly one class: `$Entry`. Temurin 17 `--release 17` compiled the unchanged CFR source with the existing roundtrip runner. The runner's required original-JAR classpath excludes the selected implementation using its unchanged lookup filter; the source has no external client-type references, and its only superclass is `java.lang.Enum`. No stubs, downloads, source edits, adapters or flag changes were used.

The full strict JSON and runner report are retained in `evidence/`. The emitted class archive and complete build-output archive include member hashes verified on readback. The published v11 reservation snapshot was verified against SHA-256 `$ExpectedSnapshotSha`; all 622 snapshot-admitted entries, 43 v10 proposal-only entries, and 517 owner roots including nested identities were excluded. All 46 snapshot input pins were checked. I also checked the newer sealed admission record and its contribution (current union: $($CurrentAdmission.union)); none matched this owner. Terminal protected-input readback: **$ProtectedOk**. No Git operations, downloads, shared-tool edits, active peer-tree scans or target/client/native execution occurred.

This is a single standalone key-source enum, not complete keybinding or input support. Structural equality does not establish source-text identity, linkage, runtime behavior, full-client compilation or whole-client equivalence.
"@
[IO.File]::WriteAllText((Join-Path $Own 'RESULT.md'), $ResultText, [Text.UTF8Encoding]::new($false))

$InventoryFiles = @(Get-ChildItem -LiteralPath $Own -Recurse -File | Where-Object { $_.FullName -ne (Join-Path $Own 'inventory.json') } | Sort-Object { [IO.Path]::GetRelativePath($Root, $_.FullName).Replace('\', '/') } | ForEach-Object {
    [ordered]@{ path = [IO.Path]::GetRelativePath($Root, $_.FullName).Replace('\', '/'); bytes = $_.Length; sha256 = Get-Sha256 $_.FullName }
})
$Inventory = [ordered]@{ schema = 'input-controls-v11-terminal-inventory-v1'; selfExcluded = $true; terminal = $true; backgroundWritesRemaining = $false; files = $InventoryFiles; fileCount = $InventoryFiles.Count }
Write-Json (Join-Path $Own 'inventory.json') $Inventory
$InventorySha = Get-Sha256 (Join-Path $Own 'inventory.json')
Write-Output "v11 status: $Status"
Write-Output "v11 counts: ordinary=$NewOrdinary adapted=0 completeUnits=$NewOrdinary"
Write-Output "v11 strict: $SummaryLine"
Write-Output "v11 inventory files: $($InventoryFiles.Count)"
Write-Output "v11 inventory SHA-256: $InventorySha"
