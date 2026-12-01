param(
    [string]$RepositoryRoot = [IO.Path]::GetFullPath((Join-Path $PSScriptRoot '..\..\..')),
    [string]$OriginalJar = 'lunar-original.jar',
    [string]$EmittedRoot = '',
    [string]$ClosuresManifest = '',
    [string]$CurrentVerifier = 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java',
    [string]$HistoricalVerifier = 'decompiled/agent45-wave2/52-buffered-stream-recovery/tools/historical/RecoveredClassVerifier.java',
    [string]$OutputRoot = 'fabric-mod/build/agent45-wave3/44-batch-verifier-harness',
    [string]$Java = 'java',
    [switch]$SelfTest
)

$ErrorActionPreference = 'Stop'
Set-StrictMode -Version Latest
$PSNativeCommandUseErrorActionPreference = $false

function Get-Sha256([string]$Path) {
    return (Get-FileHash -LiteralPath $Path -Algorithm SHA256).Hash.ToLowerInvariant()
}

function Resolve-InputPath([string]$Path) {
    if ([IO.Path]::IsPathRooted($Path)) { return [IO.Path]::GetFullPath($Path) }
    return [IO.Path]::GetFullPath((Join-Path $script:repo $Path))
}

function Test-PathWithin([string]$Base, [string]$Candidate) {
    $relative = [IO.Path]::GetRelativePath([IO.Path]::GetFullPath($Base), [IO.Path]::GetFullPath($Candidate))
    return ($relative -eq '.' -or (-not [IO.Path]::IsPathRooted($relative) -and $relative -ne '..' -and -not $relative.StartsWith('..' + [IO.Path]::DirectorySeparatorChar, [StringComparison]::Ordinal)))
}

function Write-Json([string]$Path, $Value) {
    $text = ConvertTo-Json -InputObject $Value -Depth 100
    [IO.File]::WriteAllText($Path, $text + [Environment]::NewLine, [Text.UTF8Encoding]::new($false))
}

function Assert-NoReparsePoint([string]$Path, [string]$Description) {
    $item = Get-Item -LiteralPath $Path -Force
    if (($item.Attributes -band [IO.FileAttributes]::ReparsePoint) -ne 0) {
        throw "$Description contains a symbolic link or reparse point: $Path"
    }
}

function Resolve-ClassInput([string]$Root, [string]$Entry) {
    if ([string]::IsNullOrWhiteSpace($Entry) -or $Entry.Contains('\') -or $Entry.StartsWith('/') -or $Entry.Contains(':') -or -not $Entry.EndsWith('.class', [StringComparison]::Ordinal)) {
        throw "Class entry must be a canonical relative slash path ending in .class: $Entry"
    }
    $parts = $Entry.Split('/')
    if ($parts.Count -eq 0 -or @($parts | Where-Object { $_ -eq '' -or $_ -eq '.' -or $_ -eq '..' }).Count -ne 0) {
        throw "Noncanonical class entry: $Entry"
    }
    $path = [IO.Path]::GetFullPath((Join-Path $Root ($Entry.Replace('/', [IO.Path]::DirectorySeparatorChar))))
    if (-not (Test-PathWithin $Root $path) -or $path -eq [IO.Path]::GetFullPath($Root)) { throw "Class path escapes emitted root: $Entry" }
    $cursor = [IO.Path]::GetFullPath($Root)
    Assert-NoReparsePoint $cursor 'Emitted root'
    foreach ($part in $parts) {
        $cursor = Join-Path $cursor $part
        if (-not (Test-Path -LiteralPath $cursor)) { throw "Emitted class file is missing: $Entry" }
        Assert-NoReparsePoint $cursor "Emitted input $Entry"
    }
    if (-not (Test-Path -LiteralPath $path -PathType Leaf)) { throw "Emitted class input is not a file: $Entry" }
    return $path
}

function Invoke-Verifier([string]$JavaExecutable, [string]$VerifierSource, [string]$Original, [string]$Classes, [string]$Report, [string]$StdoutPath, [string]$StderrPath) {
    $arguments = @('-Xmx768m', $VerifierSource, '--original', $Original, '--recompiled', $Classes, '--output', $Report)
    $stdout = & $JavaExecutable @arguments 2> $StderrPath
    $exitCode = $LASTEXITCODE
    if ($null -eq $stdout) { $stdout = @() }
    [IO.File]::WriteAllText($StdoutPath, (($stdout | ForEach-Object { [string]$_ }) -join [Environment]::NewLine) + [Environment]::NewLine, [Text.UTF8Encoding]::new($false))
    return $exitCode
}

function Read-AndCheckReport([string]$ReportPath, [string[]]$ExpectedEntries) {
    if (-not (Test-Path -LiteralPath $ReportPath -PathType Leaf)) { throw 'Verifier did not produce its JSON report.' }
    $report = Get-Content -LiteralPath $ReportPath -Raw | ConvertFrom-Json
    if ($report.tool -cne 'RecoveredClassVerifier' -or $report.policy -cne 'resolved-class-structure-v1') { throw 'Unexpected strict report identity.' }
    if ($report.target_classes_loaded_or_executed -ne $false) { throw 'Strict report does not preserve the no-target-execution qualification.' }
    $actual = @($report.results | ForEach-Object { [string]$_.entry })
    if ($report.selected -ne $ExpectedEntries.Count -or $actual.Count -ne $ExpectedEntries.Count) { throw 'Strict report does not cover the declared emitted closure.' }
    $expectedSet = [Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
    foreach ($entry in $ExpectedEntries) { [void]$expectedSet.Add($entry) }
    $seen = [Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
    foreach ($entry in $actual) {
        if (-not $expectedSet.Contains($entry) -or -not $seen.Add($entry)) { throw "Strict report entry set differs from the declared closure: $entry" }
    }
    return $report
}

function Invoke-Batch([string]$Original, [string]$Emitted, [string]$ManifestPath, [string]$ResultsRoot, [string]$JavaExecutable, [string]$CurrentSource, [string]$HistoricalSource) {
    foreach ($input in @($Original, $Emitted, $ManifestPath, $CurrentSource, $HistoricalSource, $JavaExecutable)) {
        if (-not (Test-Path -LiteralPath $input)) { throw "Required input is missing: $input" }
    }
    if (-not (Test-Path -LiteralPath $Original -PathType Leaf)) { throw 'Original input must be a regular JAR file.' }
    if (-not (Test-Path -LiteralPath $Emitted -PathType Container)) { throw 'Emitted root must be a directory.' }
    if (-not (Test-Path -LiteralPath $ManifestPath -PathType Leaf)) { throw 'Closure manifest must be a JSON file.' }
    Assert-NoReparsePoint $Original 'Original archive'
    Assert-NoReparsePoint $Emitted 'Emitted root'
    Assert-NoReparsePoint $CurrentSource 'Current verifier source'
    Assert-NoReparsePoint $HistoricalSource 'Historical verifier source'

    $originalHash = Get-Sha256 $Original
    $manifestHash = Get-Sha256 $ManifestPath
    $currentHash = Get-Sha256 $CurrentSource
    $historicalHash = Get-Sha256 $HistoricalSource
    $manifest = Get-Content -LiteralPath $ManifestPath -Raw | ConvertFrom-Json
    if ($manifest.schema -cne 'batch-emitted-closures-v1' -or @($manifest.closures).Count -eq 0) {
        throw 'Manifest schema must be batch-emitted-closures-v1 and include at least one closure.'
    }

    $closures = [Collections.Generic.List[object]]::new()
    $ids = [Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
    foreach ($closure in @($manifest.closures)) {
        $id = [string]$closure.id
        if ($id -notmatch '^[A-Za-z0-9][A-Za-z0-9._-]{0,79}$' -or -not $ids.Add($id)) { throw "Invalid or duplicate closure id: $id" }
        if (@($closure.entries).Count -eq 0) { throw "Closure has no entries: $id" }
        $entryNames = [Collections.Generic.List[string]]::new()
        $seenEntries = [Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
        foreach ($member in @($closure.entries)) {
            $entry = [string]$member.entry
            $expectedHash = [string]$member.sha256
            if ($expectedHash -notmatch '^[0-9a-f]{64}$') { throw "Every emitted class requires a lowercase SHA-256 pin: $id / $entry" }
            if (-not $seenEntries.Add($entry)) { throw "Duplicate class entry in closure $id`: $entry" }
            $sourceClass = Resolve-ClassInput $Emitted $entry
            if ((Get-Sha256 $sourceClass) -cne $expectedHash) { throw "Emitted class SHA-256 mismatch: $id / $entry" }
            $entryNames.Add($entry)
        }
        $closures.Add([pscustomobject]@{ id = $id; entries = @($entryNames.ToArray()) })
    }

    $verifiers = @(
        [pscustomobject]@{ name = 'current'; source = $CurrentSource; sha256 = $currentHash },
        [pscustomobject]@{ name = 'historical'; source = $HistoricalSource; sha256 = $historicalHash }
    )
    $rows = [Collections.Generic.List[object]]::new()
    $toolErrors = [Collections.Generic.List[string]]::new()

    foreach ($closure in $closures) {
        foreach ($verifier in $verifiers) {
            $stage = Join-Path (Join-Path $ResultsRoot $closure.id) $verifier.name
            $classes = Join-Path $stage 'classes'
            [void](New-Item -ItemType Directory -Path $classes -Force)
            $reportPath = Join-Path $stage 'strict.json'
            $stdoutPath = Join-Path $stage 'stdout.log'
            $stderrPath = Join-Path $stage 'stderr.log'
            $receiptPath = Join-Path $stage 'invocation.json'
            $copyHashes = [Collections.Generic.List[object]]::new()
            $errorText = $null
            $exitCode = $null
            $report = $null
            try {
                if ((Get-Sha256 $verifier.source) -cne $verifier.sha256) { throw "Verifier source changed before invocation: $($verifier.name)" }
                if ((Get-Sha256 $Original) -cne $originalHash) { throw 'Original JAR changed before invocation.' }
                foreach ($entry in $closure.entries) {
                    $sourceClass = Resolve-ClassInput $Emitted $entry
                    $entryPin = ($manifest.closures | Where-Object { $_.id -ceq $closure.id }).entries | Where-Object { $_.entry -ceq $entry } | Select-Object -First 1
                    $expectedHash = [string]$entryPin.sha256
                    if ((Get-Sha256 $sourceClass) -cne $expectedHash) { throw "Emitted class changed before snapshot: $entry" }
                    $destination = Join-Path $classes ($entry.Replace('/', [IO.Path]::DirectorySeparatorChar))
                    [void](New-Item -ItemType Directory -Path (Split-Path -Parent $destination) -Force)
                    [IO.File]::Copy($sourceClass, $destination, $false)
                    $copiedHash = Get-Sha256 $destination
                    if ($copiedHash -cne $expectedHash) { throw "Isolated class snapshot hash mismatch: $entry" }
                    $copyHashes.Add([pscustomobject]@{ entry = $entry; sha256 = $copiedHash })
                }
                $exitCode = Invoke-Verifier $JavaExecutable $verifier.source $Original $classes $reportPath $stdoutPath $stderrPath
                if ((Get-Sha256 $verifier.source) -cne $verifier.sha256) { throw "Verifier source changed during invocation: $($verifier.name)" }
                if ((Get-Sha256 $Original) -cne $originalHash) { throw 'Original JAR changed during invocation.' }
                $report = Read-AndCheckReport $reportPath $closure.entries
            } catch {
                $errorText = $_.Exception.Message
                $toolErrors.Add("$($closure.id)/$($verifier.name): $errorText")
            }
            $reportHash = if (Test-Path -LiteralPath $reportPath -PathType Leaf) { Get-Sha256 $reportPath } else { $null }
            $receipt = [ordered]@{
                schema = 'batch-verifier-invocation-v1'
                closure_id = $closure.id
                declared_entries = @($closure.entries)
                verifier = $verifier.name
                verifier_source = $verifier.source
                verifier_source_sha256_before = $verifier.sha256
                verifier_source_sha256_after = if ((Test-Path -LiteralPath $verifier.source -PathType Leaf)) { Get-Sha256 $verifier.source } else { $null }
                original_jar = $Original
                original_jar_sha256_before = $originalHash
                original_jar_sha256_after = if ((Test-Path -LiteralPath $Original -PathType Leaf)) { Get-Sha256 $Original } else { $null }
                closure_snapshot = [IO.Path]::GetFullPath($classes)
                snapshot_classes = @($copyHashes.ToArray())
                command = @($JavaExecutable, '-Xmx768m', $verifier.source, '--original', $Original, '--recompiled', $classes, '--output', $reportPath)
                exit_code = $exitCode
                report = if ($reportHash) { [IO.Path]::GetFullPath($reportPath) } else { $null }
                report_sha256 = $reportHash
                selected = if ($null -ne $report) { $report.selected } else { $null }
                matched = if ($null -ne $report) { $report.matched } else { $null }
                mismatched = if ($null -ne $report) { $report.mismatched } else { $null }
                unresolved = if ($null -ne $report) { $report.unresolved } else { $null }
                original_missing = if ($null -ne $report) { $report.original_missing } else { $null }
                selected_scope_matches = if ($null -ne $report) { $report.selected_scope_matches } else { $null }
                tool_error = $errorText
                admission_decision = 'NOT_EVALUATED'
            }
            Write-Json $receiptPath $receipt
            $rows.Add([pscustomobject]@{
                closure_id = $closure.id
                verifier = $verifier.name
                process_exit = $exitCode
                selected = $receipt.selected
                matched = $receipt.matched
                mismatched = $receipt.mismatched
                unresolved = $receipt.unresolved
                original_missing = $receipt.original_missing
                selected_scope_matches = $receipt.selected_scope_matches
                report = $receipt.report
                report_sha256 = $reportHash
                receipt = [IO.Path]::GetFullPath($receiptPath)
                status = if ($errorText) { 'TOOL_ERROR' } elseif ($report.selected_scope_matches -eq $true -and $exitCode -eq 0) { 'MATCH' } else { 'NONMATCH_OR_UNRESOLVED' }
                admission_decision = 'NOT_EVALUATED'
            })
        }
    }

    if ((Get-Sha256 $ManifestPath) -cne $manifestHash) { $toolErrors.Add('Closure manifest changed during the batch.') }
    if ((Get-Sha256 $Original) -cne $originalHash) { $toolErrors.Add('Original JAR changed during the batch.') }
    if ((Get-Sha256 $CurrentSource) -cne $currentHash) { $toolErrors.Add('Current verifier source changed during the batch.') }
    if ((Get-Sha256 $HistoricalSource) -cne $historicalHash) { $toolErrors.Add('Historical verifier source changed during the batch.') }
    foreach ($closure in $closures) {
        foreach ($entry in $closure.entries) {
            $member = $null
            foreach ($sourceClosure in @($manifest.closures)) {
                if ($sourceClosure.id -ceq $closure.id) { $member = @($sourceClosure.entries | Where-Object { $_.entry -ceq $entry })[0]; break }
            }
            $sourceClass = Resolve-ClassInput $Emitted $entry
            if ((Get-Sha256 $sourceClass) -cne [string]$member.sha256) { $toolErrors.Add("Emitted class changed during the batch: $($closure.id) / $entry") }
        }
    }

    $summary = [ordered]@{
        schema = 'batch-verifier-summary-v1'
        status = if ($toolErrors.Count -eq 0) { 'COMPLETED_REPORTS_ONLY' } else { 'COMPLETED_WITH_TOOL_ERRORS' }
        manifest = $ManifestPath
        manifest_sha256 = $manifestHash
        original_jar = $Original
        original_jar_sha256 = $originalHash
        emitted_root = $Emitted
        verifier_sources = @($verifiers | ForEach-Object { [ordered]@{ name = $_.name; source = $_.source; sha256 = $_.sha256 } })
        closure_count = $closures.Count
        invocation_count = $rows.Count
        invocations = @($rows.ToArray())
        tool_errors = @($toolErrors.ToArray())
        target_classes_loaded_or_executed = $false
        oracle_policy_changed = $false
        admission_decision = 'NOT_EVALUATED'
        qualification = 'Isolated invocations of the named verifier sources over the explicitly listed emitted class entries. No admission or closure-completeness decision is made.'
    }
    Write-Json (Join-Path $ResultsRoot 'summary.json') $summary
    return $summary
}

function New-SyntheticFixture([string]$Root, [string]$JavacExecutable) {
    $sourceOriginal = Join-Path $Root 'src-original/fixture'
    $sourceEmitted = Join-Path $Root 'src-emitted/fixture'
    $originalClasses = Join-Path $Root 'original-classes'
    $emittedClasses = Join-Path $Root 'emitted-classes'
    foreach ($directory in @($sourceOriginal, $sourceEmitted, $originalClasses, $emittedClasses)) { [void](New-Item -ItemType Directory -Path $directory -Force) }
    $alpha = @'
package fixture;
public final class Alpha {
    public static int value() { return 7; }
}
'@
    $betaOriginal = @'
package fixture;
public final class Beta {
    public static int value() { return 9; }
}
'@
    $betaMismatch = @'
package fixture;
public final class Beta {
    public static int value() { return 10; }
}
'@
    [IO.File]::WriteAllText((Join-Path $sourceOriginal 'Alpha.java'), $alpha, [Text.UTF8Encoding]::new($false))
    [IO.File]::WriteAllText((Join-Path $sourceOriginal 'Beta.java'), $betaOriginal, [Text.UTF8Encoding]::new($false))
    [IO.File]::WriteAllText((Join-Path $sourceEmitted 'Alpha.java'), $alpha, [Text.UTF8Encoding]::new($false))
    [IO.File]::WriteAllText((Join-Path $sourceEmitted 'Beta.java'), $betaMismatch, [Text.UTF8Encoding]::new($false))
    $originalSources = @(Get-ChildItem -LiteralPath (Join-Path $Root 'src-original') -Filter '*.java' -File -Recurse | ForEach-Object FullName)
    $emittedSources = @(Get-ChildItem -LiteralPath (Join-Path $Root 'src-emitted') -Filter '*.java' -File -Recurse | ForEach-Object FullName)
    & $JavacExecutable '--release' '17' '-g:none' '-proc:none' '-implicit:none' '-encoding' 'UTF-8' '-d' $originalClasses @originalSources
    if ($LASTEXITCODE -ne 0) { throw 'Synthetic original fixture compilation failed.' }
    & $JavacExecutable '--release' '17' '-g:none' '-proc:none' '-implicit:none' '-encoding' 'UTF-8' '-d' $emittedClasses @emittedSources
    if ($LASTEXITCODE -ne 0) { throw 'Synthetic emitted fixture compilation failed.' }
    $jar = Join-Path $Root 'synthetic-original.jar'
    Add-Type -AssemblyName System.IO.Compression.FileSystem
    [IO.Compression.ZipFile]::CreateFromDirectory($originalClasses, $jar, [IO.Compression.CompressionLevel]::Optimal, $false)
    $manifest = [ordered]@{
        schema = 'batch-emitted-closures-v1'
        closures = @(
            [ordered]@{ id = 'alpha-singleton'; entries = @([ordered]@{ entry = 'fixture/Alpha.class'; sha256 = Get-Sha256 (Join-Path $emittedClasses 'fixture/Alpha.class') }) },
            [ordered]@{ id = 'beta-singleton-negative-control'; entries = @([ordered]@{ entry = 'fixture/Beta.class'; sha256 = Get-Sha256 (Join-Path $emittedClasses 'fixture/Beta.class') }) }
        )
    }
    $manifestPath = Join-Path $Root 'closures.json'
    Write-Json $manifestPath $manifest
    return [pscustomobject]@{ original = $jar; emitted = $emittedClasses; manifest = $manifestPath }
}

$script:repo = (Resolve-Path -LiteralPath $RepositoryRoot).Path
$originalPath = Resolve-InputPath $OriginalJar
$currentPath = Resolve-InputPath $CurrentVerifier
$historicalPath = Resolve-InputPath $HistoricalVerifier
$outputPath = Resolve-InputPath $OutputRoot
$javaCommand = if ([IO.Path]::IsPathRooted($Java)) { $null } else { Get-Command $Java -CommandType Application -ErrorAction Stop }
$javaExecutable = if ([IO.Path]::IsPathRooted($Java)) { [IO.Path]::GetFullPath($Java) } else { $javaCommand.Source }
if (-not (Test-Path -LiteralPath $javaExecutable -PathType Leaf)) { throw "Java launcher not found: $javaExecutable" }
foreach ($inputPath in @($originalPath, $currentPath, $historicalPath, $outputPath)) {
    if ((Test-PathWithin $inputPath $outputPath) -or (Test-PathWithin $outputPath $inputPath)) {
        if ($inputPath -ne $outputPath) { throw "Output root overlaps an input path: $inputPath" }
    }
}
if ($EmittedRoot -and $ClosuresManifest) {
    $emittedPath = Resolve-InputPath $EmittedRoot
    $manifestPath = Resolve-InputPath $ClosuresManifest
    foreach ($inputPath in @($emittedPath, $manifestPath)) {
        if ((Test-PathWithin $inputPath $outputPath) -or (Test-PathWithin $outputPath $inputPath)) {
            if ($inputPath -ne $outputPath) { throw "Output root overlaps an input path: $inputPath" }
        }
    }
}
if (Test-Path -LiteralPath $outputPath) { Assert-NoReparsePoint $outputPath 'Output root' }
[void](New-Item -ItemType Directory -Path $outputPath -Force)
$runRoot = Join-Path $outputPath ((Get-Date -Format 'yyyyMMdd-HHmmss') + '-' + [Guid]::NewGuid().ToString('N').Substring(0, 8))
[void](New-Item -ItemType Directory -Path $runRoot)
$resultsRoot = Join-Path $runRoot 'results'
[void](New-Item -ItemType Directory -Path $resultsRoot)

if ($SelfTest) {
    $javaHome = Split-Path -Parent (Split-Path -Parent $javaExecutable)
    $javacExecutable = Join-Path (Join-Path $javaHome 'bin') ('javac' + [IO.Path]::GetExtension($javaExecutable))
    if (-not (Test-Path -LiteralPath $javacExecutable -PathType Leaf)) { throw 'Self-test requires javac from the same installed JDK.' }
    $fixture = New-SyntheticFixture (Join-Path $runRoot 'fixtures') $javacExecutable
    $summary = Invoke-Batch $fixture.original $fixture.emitted $fixture.manifest $resultsRoot $javaExecutable $currentPath $historicalPath
    $checks = [Collections.Generic.List[object]]::new()
    foreach ($name in @('current', 'historical')) {
        $match = @($summary.invocations | Where-Object { $_.closure_id -ceq 'alpha-singleton' -and $_.verifier -ceq $name })[0]
        $mismatch = @($summary.invocations | Where-Object { $_.closure_id -ceq 'beta-singleton-negative-control' -and $_.verifier -ceq $name })[0]
        if ($null -eq $match -or $match.status -cne 'MATCH' -or $match.process_exit -ne 0) { throw "Synthetic matching closure did not match under $name verifier." }
        if ($null -eq $mismatch -or $mismatch.status -cne 'NONMATCH_OR_UNRESOLVED' -or $mismatch.process_exit -ne 1 -or $mismatch.mismatched -ne 1) { throw "Synthetic negative control did not remain a mismatch under $name verifier." }
        $checks.Add([pscustomobject]@{ verifier = $name; matching_fixture = $match.status; negative_control = $mismatch.status; negative_control_mismatched = $mismatch.mismatched })
    }
    $selfTestResult = [ordered]@{
        schema = 'batch-verifier-harness-self-test-v1'
        status = 'PASS_SYNTHETIC_FIXTURES_ONLY'
        checks = @($checks.ToArray())
        current_historical_reports_separate = $true
        target_classes_loaded_or_executed = $false
        admission_decision = 'NOT_EVALUATED'
        summary = [IO.Path]::GetFullPath((Join-Path $resultsRoot 'summary.json'))
    }
    Write-Json (Join-Path $runRoot 'self-test.json') $selfTestResult
    $selfTestResult | ConvertTo-Json -Depth 20
    exit 0
}

if ([string]::IsNullOrWhiteSpace($EmittedRoot) -or [string]::IsNullOrWhiteSpace($ClosuresManifest)) {
    throw 'Supply -EmittedRoot and -ClosuresManifest, or use -SelfTest.'
}
$emittedPath = Resolve-InputPath $EmittedRoot
$manifestPath = Resolve-InputPath $ClosuresManifest
$summaryResult = Invoke-Batch $originalPath $emittedPath $manifestPath $resultsRoot $javaExecutable $currentPath $historicalPath
$summaryResult | ConvertTo-Json -Depth 30
if ($summaryResult.status -ne 'COMPLETED_REPORTS_ONLY') { exit 1 }
