param(
    [string]$Workspace = 'D:\projects\Lunar-client-crack'
)
$ErrorActionPreference = 'Stop'
$workspacePath = [IO.Path]::GetFullPath($Workspace)
$task = Join-Path $workspacePath 'decompiled/agent45-wave3/17-chat-text-batch'
$jarPath = Join-Path $workspacePath 'lunar-original.jar'
$entries = @(
    'com/lunarclient/apollo/chat/v1/DisplayLiveChatMessageMessageOrBuilder.class',
    'com/lunarclient/apollo/chat/v1/RemoveLiveChatMessageMessageOrBuilder.class',
    'com/lunarclient/apollo/title/v1/DisplayTitleMessageOrBuilder.class',
    'com/lunarclient/apollo/title/v1/ResetTitlesMessageOrBuilder.class',
    'com/lunarclient/websocket/cosmetic/v1/LoadTabLogosRequestOrBuilder.class',
    'com/lunarclient/apollo/mods/impl/ModBossbar.class',
    'com/lunarclient/adventure/utils/ComponentType.class',
    'com/lunarclient/adventure/viewer/ComponentCarry.class'
)
$idToEntry = @{}
foreach ($entry in $entries) { $idToEntry[$entry.Replace('/', '.').Replace('.class', '')] = $entry }
$originalRoot = Join-Path $task 'evidence/original-classes'
$readableRoot = Join-Path $task 'sources/cfr-readable'
$rawRoot = Join-Path $task 'sources/cfr-raw'
$vineflowerInput = Join-Path $task 'evidence/vineflower-input'
$dependencyRoot = Join-Path $task 'evidence/dependencies'
$receiptRoot = Join-Path $task 'commands'
foreach ($path in @($originalRoot, $readableRoot, $rawRoot, $vineflowerInput, $dependencyRoot, $receiptRoot)) {
    [IO.Directory]::CreateDirectory($path) | Out-Null
}

Add-Type -AssemblyName System.IO.Compression
Add-Type -AssemblyName System.IO.Compression.FileSystem
$inputJar = [IO.Compression.ZipFile]::OpenRead($jarPath)
$depPath = Join-Path $dependencyRoot 'original-classpath-excluding-eight-candidates.jar'
$depStream = [IO.File]::Open($depPath, [IO.FileMode]::Create, [IO.FileAccess]::ReadWrite, [IO.FileShare]::None)
$depZip = [IO.Compression.ZipArchive]::new($depStream, [IO.Compression.ZipArchiveMode]::Create, $false)
$selected = @{}
foreach ($entryName in $entries) { $selected[$entryName] = $true }
$classCount = 0
$closureByOwner = @{}
foreach ($entryName in $entries) {
    $owner = $entryName.Substring(0, $entryName.Length - 6)
    $closure = @($inputJar.Entries | Where-Object { $_.FullName -eq $entryName -or ($_.FullName.StartsWith($owner + '$', [StringComparison]::Ordinal) -and $_.FullName.EndsWith('.class', [StringComparison]::Ordinal)) } | ForEach-Object FullName)
    if ($closure.Count -ne 1 -or $closure[0] -ne $entryName) { throw "Non-singleton closure requires explicit scope: $entryName" }
    $closureByOwner[$owner] = $closure
}
try {
    foreach ($entry in $inputJar.Entries) {
        if ($selected.ContainsKey($entry.FullName)) {
            $destination = Join-Path $originalRoot ($entry.FullName.Replace('/', [IO.Path]::DirectorySeparatorChar))
            [IO.Directory]::CreateDirectory([IO.Path]::GetDirectoryName($destination)) | Out-Null
            $inStream = $entry.Open()
            try {
                $outStream = [IO.File]::Create($destination)
                try { $inStream.CopyTo($outStream) } finally { $outStream.Dispose() }
            } finally { $inStream.Dispose() }
        }
        if ($entry.FullName.EndsWith('.class', [StringComparison]::Ordinal)) {
            if ($selected.ContainsKey($entry.FullName)) { continue }
            $depEntry = $depZip.CreateEntry($entry.FullName, [IO.Compression.CompressionLevel]::Optimal)
            $inStream = $entry.Open()
            try {
                $outStream = $depEntry.Open()
                try { $inStream.CopyTo($outStream) } finally { $outStream.Dispose() }
            } finally { $inStream.Dispose() }
            $classCount++
        }
    }
} finally {
    $depZip.Dispose()
    $inputJar.Dispose()
}

$sourceMap = @{
    'com/lunarclient/apollo/chat/v1/DisplayLiveChatMessageMessageOrBuilder.class' = 'com/lunarclient/apollo/chat/v1/DisplayLiveChatMessageMessageOrBuilder.java'
    'com/lunarclient/apollo/chat/v1/RemoveLiveChatMessageMessageOrBuilder.class' = 'com/lunarclient/apollo/chat/v1/RemoveLiveChatMessageMessageOrBuilder.java'
    'com/lunarclient/apollo/title/v1/DisplayTitleMessageOrBuilder.class' = 'com/lunarclient/apollo/title/v1/DisplayTitleMessageOrBuilder.java'
    'com/lunarclient/apollo/title/v1/ResetTitlesMessageOrBuilder.class' = 'com/lunarclient/apollo/title/v1/ResetTitlesMessageOrBuilder.java'
    'com/lunarclient/websocket/cosmetic/v1/LoadTabLogosRequestOrBuilder.class' = 'com/lunarclient/websocket/cosmetic/v1/LoadTabLogosRequestOrBuilder.java'
    'com/lunarclient/apollo/mods/impl/ModBossbar.class' = 'com/lunarclient/apollo/mods/impl/ModBossbar.java'
    'com/lunarclient/adventure/utils/ComponentType.class' = 'com/lunarclient/adventure/utils/ComponentType.java'
    'com/lunarclient/adventure/viewer/ComponentCarry.class' = 'com/lunarclient/adventure/viewer/ComponentCarry.java'
}
$readableBase = Join-Path $workspacePath 'decompiled/render-complete/readable'
foreach ($entryName in $entries) {
    $relative = $sourceMap[$entryName]
    $source = Join-Path $readableBase $relative
    $destination = Join-Path $readableRoot $relative
    [IO.Directory]::CreateDirectory([IO.Path]::GetDirectoryName($destination)) | Out-Null
    Copy-Item -LiteralPath $source -Destination $destination
    $rawSource = Join-Path (Join-Path $workspacePath 'decompiled/render-complete/raw') $relative
    $rawDestination = Join-Path $rawRoot $relative
    [IO.Directory]::CreateDirectory([IO.Path]::GetDirectoryName($rawDestination)) | Out-Null
    Copy-Item -LiteralPath $rawSource -Destination $rawDestination
    $classDestination = Join-Path $vineflowerInput $entryName.Replace('/', [IO.Path]::DirectorySeparatorChar)
    [IO.Directory]::CreateDirectory([IO.Path]::GetDirectoryName($classDestination)) | Out-Null
    Copy-Item -LiteralPath (Join-Path $originalRoot $entryName.Replace('/', [IO.Path]::DirectorySeparatorChar)) -Destination $classDestination
}

$head = Get-Content (Join-Path $workspacePath 'decompiled/agent45-wave2/52-buffered-stream-recovery/admitted-identities-head020.json') -Raw | ConvertFrom-Json
$admitted = @{}
foreach ($row in $head) { $admitted[$row.entry] = $row.pipeline }
$records = foreach ($entryName in $entries) {
    $owner = $entryName.Replace('.class', '')
    $bytes = [IO.File]::ReadAllBytes((Join-Path $originalRoot $entryName.Replace('/', [IO.Path]::DirectorySeparatorChar)))
    $readable = Join-Path $readableRoot $sourceMap[$entryName]
    [pscustomobject]@{
        owner = $owner
        entry = $entryName
        ownerDollarClosureEntries = @($closureByOwner[$owner])
        closureEntryCount = 1
        head020Admission = if ($admitted.ContainsKey($entryName)) { $admitted[$entryName] } else { $null }
        originalClassBytes = $bytes.Length
        originalClassSha256 = [Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($bytes)).ToLowerInvariant()
        cfrReadableSource = [IO.Path]::GetRelativePath($task, $readable).Replace('\', '/')
        cfrReadableSourceSha256 = (Get-FileHash -LiteralPath $readable -Algorithm SHA256).Hash.ToLowerInvariant()
        cfrRawSource = [IO.Path]::GetRelativePath($task, (Join-Path $rawRoot $sourceMap[$entryName])).Replace('\', '/')
        cfrRawSourceSha256 = (Get-FileHash -LiteralPath (Join-Path $rawRoot $sourceMap[$entryName]) -Algorithm SHA256).Hash.ToLowerInvariant()
    }
}
$headHash = (Get-FileHash (Join-Path $workspacePath 'decompiled/agent45-wave2/52-buffered-stream-recovery/admitted-identities-head020.json') -Algorithm SHA256).Hash.ToLowerInvariant()
$depHash = (Get-FileHash $depPath -Algorithm SHA256).Hash.ToLowerInvariant()
$originalJarHash = (Get-FileHash $jarPath -Algorithm SHA256).Hash.ToLowerInvariant()
$manifest = [ordered]@{
    status = 'PREPARED_STATIC_INPUTS'
    originalJar = [ordered]@{ path = [IO.Path]::GetRelativePath($workspacePath, $jarPath).Replace('\', '/'); bytes = (Get-Item $jarPath).Length; sha256 = $originalJarHash }
    head020 = [ordered]@{ path = 'decompiled/agent45-wave2/52-buffered-stream-recovery/admitted-identities-head020.json'; bytes = (Get-Item (Join-Path $workspacePath 'decompiled/agent45-wave2/52-buffered-stream-recovery/admitted-identities-head020.json')).Length; sha256 = $headHash; identityCount = $head.Count; ordinary = @($head | Where-Object pipeline -eq 'ordinary').Count; adapted = @($head | Where-Object pipeline -eq 'adapted').Count }
    candidates = @($records)
    compileClasspathView = [ordered]@{ path = 'evidence/dependencies/original-classpath-excluding-eight-candidates.jar'; classEntryCount = $classCount; selectedOwnerEntriesExcluded = @($entries); bytes = (Get-Item $depPath).Length; sha256 = $depHash }
    targetExecution = $false
}
$manifest | ConvertTo-Json -Depth 8 | Set-Content -Encoding utf8 (Join-Path $task 'evidence/selection-and-inputs.json')
Write-Output "Prepared $($records.Count) exact class entries; $classCount class entries in target-excluded compile view."
