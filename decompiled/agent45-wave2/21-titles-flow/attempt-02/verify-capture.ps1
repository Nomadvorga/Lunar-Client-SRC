$ErrorActionPreference = 'Stop'
$started = [DateTimeOffset]::UtcNow.ToString('o')
$root = 'D:/projects/Lunar-client-crack'
$attempt = Join-Path $root 'decompiled/agent45-wave2/21-titles-flow/attempt-02'
$evidence = Join-Path $attempt 'evidence'
function Hash-File([string]$path) { (Get-FileHash -LiteralPath $path -Algorithm SHA256).Hash.ToLowerInvariant() }
function Resolve-Input([string]$path) { if ([System.IO.Path]::IsPathRooted($path)) { $path } else { Join-Path $root $path } }
function Check-Facts($facts) {
    foreach ($fact in $facts) {
        $path = Resolve-Input $fact.path
        $afterHash = Hash-File $path
        [ordered]@{ path = $fact.path; beforeSha256 = $fact.sha256; afterSha256 = $afterHash; unchanged = $fact.sha256 -eq $afterHash }
    }
}
$inputs = @(Get-Content -LiteralPath (Join-Path $evidence 'inputs-before.json') -Raw | ConvertFrom-Json)
$indexes = @(Get-Content -LiteralPath (Join-Path $evidence 'index-inputs-before.json') -Raw | ConvertFrom-Json)
$partial = @(Get-Content -LiteralPath (Join-Path $evidence 'partial-attempt-before.json') -Raw | ConvertFrom-Json)
$classes = @(Get-Content -LiteralPath (Join-Path $evidence 'class-inputs.json') -Raw | ConvertFrom-Json)
$commands = @(Get-Content -LiteralPath (Join-Path $evidence 'command-receipts.json') -Raw | ConvertFrom-Json)
$inputChecks = @(Check-Facts $inputs)
$indexChecks = @(Check-Facts $indexes)
$partialChecks = @(Check-Facts $partial)
$classChecks = [System.Collections.Generic.List[object]]::new()
$archive = [System.IO.Compression.ZipFile]::OpenRead((Join-Path $root 'lunar-original.jar'))
try {
    foreach ($class in $classes) {
        $entry = $archive.GetEntry($class.jarEntry)
        if ($null -eq $entry) { throw "Missing original entry: $($class.jarEntry)" }
        $stream = $entry.Open()
        try { $hash = [Convert]::ToHexString([System.Security.Cryptography.SHA256]::HashData($stream)).ToLowerInvariant() } finally { $stream.Dispose() }
        $outputHash = Hash-File (Join-Path $attempt $class.disassembly)
        $classChecks.Add([ordered]@{ jarEntry = $class.jarEntry; originalBeforeSha256 = $class.originalSha256; originalAfterSha256 = $hash; originalUnchanged = $class.originalSha256 -eq $hash; disassembly = $class.disassembly; disassemblyBeforeSha256 = $class.disassemblySha256; disassemblyAfterSha256 = $outputHash; disassemblyUnchanged = $class.disassemblySha256 -eq $outputHash })
    }
} finally { $archive.Dispose() }
$failures = @($inputChecks + $indexChecks + $partialChecks | Where-Object { -not $_.unchanged }).Count
$failures += @($classChecks | Where-Object { -not $_.originalUnchanged -or -not $_.disassemblyUnchanged }).Count
$nonzero = @($commands | Where-Object { $_.exitCode -ne 0 }).Count
$summary = [ordered]@{ originalJarSha256 = $inputs[0].sha256; selectedClasses = $classes.Count; javapInvocationsIncludingVersion = $commands.Count; javapNonzeroExits = $nonzero; methodDeclarationRows = @(Import-Csv -LiteralPath (Join-Path $evidence 'bridge-method-declarations.csv')).Count; bridgeAndPreviewReferenceRows = @(Import-Csv -LiteralPath (Join-Path $evidence 'bridge-and-preview-references.csv')).Count; frozenInputFiles = $inputs.Count; frozenIndexFiles = $indexes.Count; preservedPartialFiles = $partial.Count; failedPreservationChecks = $failures; targetExecution = $false; network = $false; classfileWrites = 0 }
[ordered]@{ inputs = $inputChecks; indexInputs = $indexChecks; preservedPartialAttempt = $partialChecks; originalClassesAndDisassembly = @($classChecks); allUnchanged = $failures -eq 0 } | ConvertTo-Json -Depth 12 | Set-Content -LiteralPath (Join-Path $evidence 'preservation-check.json') -Encoding utf8
$summary | ConvertTo-Json -Depth 8 | Set-Content -LiteralPath (Join-Path $evidence 'capture-summary.json') -Encoding utf8
[ordered]@{ command = "& './decompiled/agent45-wave2/21-titles-flow/attempt-02/verify-capture.ps1'"; scriptSha256 = (Hash-File $PSCommandPath); workdir = $root; startedUtc = $started; endedUtc = [DateTimeOffset]::UtcNow.ToString('o'); completed = $true; checksPassed = ($failures -eq 0 -and $nonzero -eq 0); result = $summary; note = 'Static file/ZIP hashes only; repairs verification path resolution without rerunning javap or overwriting prior captures.' } | ConvertTo-Json -Depth 12 | Set-Content -LiteralPath (Join-Path $evidence 'verification-receipt.json') -Encoding utf8
if ($failures -ne 0 -or $nonzero -ne 0) { throw 'Frozen evidence verification failed' }
$summary | ConvertTo-Json -Depth 8
