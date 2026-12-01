$ErrorActionPreference = 'Stop'
$root = 'D:/projects/Lunar-client-crack'
$scope = Join-Path $root 'decompiled/agent45-wave2/21-titles-flow'
$attempt = Join-Path $scope 'attempt-02'
$evidence = Join-Path $attempt 'evidence'
New-Item -ItemType Directory -Path $evidence -Force | Out-Null
$javap = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/javap.exe'
$jar = Join-Path $root 'lunar-original.jar'
$modulePrefix = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC'
$eventPrefix = 'com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
$bridge = 'com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/RHRIIIOICIOOICOHOIHHIIRORHORIR'
$owners = [ordered]@{
    'titles-module' = "$modulePrefix/HIICRROROOHOHROORCHHCIIRRCIORC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO"
    'titles-hud' = "$modulePrefix/HIICRROROOHOHROORCHHCIIRRCIORC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO`$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC"
    'titles-renderer' = "$modulePrefix/HIICRROROOHOHROORCHHCIIRRCIORC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC"
    'gui-bridge' = $bridge
    'apollo-title-adapter' = 'com/moonsworth/lunar/client/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/HRHHIHCRCCIORIOOIIHROOIIRHIOHH'
    'title-notification-event' = "$eventPrefix/CRIHCRIRROOHHOHCCHOCIICHHIRRHR/CCIHRCIHIIRIRCCRORROORHRRRICCC"
    'server-switch-event' = "$eventPrefix/CRIHCRIRROOHHOHCCHOCIICHHIRRHR/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR"
    'auto-text-actions' = "$modulePrefix/HRRIRIIHRHHHCHCRIHCRROCOOCOICI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC"
    'title-module-options' = 'com/lunarclient/apollo/module/title/TitleModule'
    'adventure-ticks' = 'net/kyori/adventure/util/Ticks'
    'network-types' = 'com/lunarclient/apollo/network/NetworkTypes'
}
function Hash-File([string]$path) { (Get-FileHash -LiteralPath $path -Algorithm SHA256).Hash.ToLowerInvariant() }
function File-Fact([string]$path) {
    [ordered]@{ path = [System.IO.Path]::GetRelativePath($root, $path).Replace('\', '/'); size = (Get-Item -LiteralPath $path).Length; sha256 = (Hash-File $path) }
}
$partial = @(Get-ChildItem -LiteralPath $scope -File | ForEach-Object { File-Fact $_.FullName })
$partial += @(Get-ChildItem -LiteralPath (Join-Path $scope 'evidence') -File | ForEach-Object { File-Fact $_.FullName })
$partial | ConvertTo-Json -Depth 8 | Set-Content -LiteralPath (Join-Path $evidence 'partial-attempt-before.json') -Encoding utf8
$frozenInputs = [System.Collections.Generic.List[object]]::new()
$frozenInputs.Add((File-Fact $jar))
$frozenInputs.Add((File-Fact $javap))
$frozenInputs.Add((File-Fact $PSCommandPath))
$sourcePaths = [System.Collections.Generic.HashSet[string]]::new()
foreach ($owner in $owners.Values) {
    $source = 'decompiled/render-complete/readable/' + $owner.Split('$')[0] + '.java'
    if ((Test-Path -LiteralPath (Join-Path $root $source)) -and $sourcePaths.Add($source)) { $frozenInputs.Add((File-Fact (Join-Path $root $source))) }
}
$documentation = @('decompiled/agent45-wave2/README.md', 'fabric-mod/docs/deobfuscation/README.md', 'fabric-mod/docs/deobfuscation/REMAINING-MODULE-FLOWS.md', 'fabric-mod/docs/MODULE-DEOBFUSCATION.md', 'fabric-mod/docs/generated/native-module-traces.csv')
foreach ($path in $documentation) { $frozenInputs.Add((File-Fact (Join-Path $root $path))) }
$frozenInputs | ConvertTo-Json -Depth 8 | Set-Content -LiteralPath (Join-Path $evidence 'inputs-before.json') -Encoding utf8
$receipts = [System.Collections.Generic.List[object]]::new()
$versionStart = [DateTimeOffset]::UtcNow.ToString('o')
$version = @(& $javap -version 2>&1 | ForEach-Object { "$_" })
$receipts.Add([ordered]@{ executable = $javap; arguments = @('-version'); startedUtc = $versionStart; endedUtc = [DateTimeOffset]::UtcNow.ToString('o'); exitCode = $LASTEXITCODE; output = $version })
if ($LASTEXITCODE -ne 0) { throw 'javap -version failed' }
$classes = [System.Collections.Generic.List[object]]::new()
$archive = [System.IO.Compression.ZipFile]::OpenRead($jar)
try {
    foreach ($pair in $owners.GetEnumerator()) {
        $entryPath = $pair.Value + '.class'
        $entry = $archive.GetEntry($entryPath)
        if ($null -eq $entry) { throw "Missing original class: $entryPath" }
        $stream = $entry.Open()
        try { $entryHash = [Convert]::ToHexString([System.Security.Cryptography.SHA256]::HashData($stream)).ToLowerInvariant() } finally { $stream.Dispose() }
        $outputRelative = 'evidence/' + $pair.Key + '.javap.txt'
        $outputPath = Join-Path $attempt $outputRelative
        if (Test-Path -LiteralPath $outputPath) { throw "Preserve existing evidence: $outputPath" }
        $arguments = @('-classpath', $jar, '-p', '-c', '-s', '-v', $pair.Value.Replace('/', '.'))
        $started = [DateTimeOffset]::UtcNow.ToString('o')
        $text = @(& $javap @arguments 2>&1 | ForEach-Object { "$_" })
        $exitCode = $LASTEXITCODE
        $text | Set-Content -LiteralPath $outputPath -Encoding utf8
        $receipts.Add([ordered]@{ executable = $javap; arguments = $arguments; startedUtc = $started; endedUtc = [DateTimeOffset]::UtcNow.ToString('o'); exitCode = $exitCode; output = $outputRelative; outputSha256 = (Hash-File $outputPath) })
        $classes.Add([ordered]@{ label = $pair.Key; owner = $pair.Value; jarEntry = $entryPath; originalSize = $entry.Length; originalSha256 = $entryHash; disassembly = $outputRelative; disassemblySha256 = (Hash-File $outputPath) })
        $receipts | ConvertTo-Json -Depth 10 | Set-Content -LiteralPath (Join-Path $evidence 'command-receipts.json') -Encoding utf8
        if ($exitCode -ne 0) { throw "javap failed: $($pair.Key)" }
    }
} finally { $archive.Dispose() }
$classes | ConvertTo-Json -Depth 8 | Set-Content -LiteralPath (Join-Path $evidence 'class-inputs.json') -Encoding utf8
$methods = Join-Path $root 'fabric-mod/build/deobfuscation/bytecode/methods.csv'
$references = Join-Path $root 'fabric-mod/build/deobfuscation/bytecode/references.csv'
$indexBefore = @((File-Fact $methods), (File-Fact $references))
$indexBefore | ConvertTo-Json -Depth 8 | Set-Content -LiteralPath (Join-Path $evidence 'index-inputs-before.json') -Encoding utf8
$methodNeedles = @(',"bridge$displayTitle",', ',"bridge$clearTitle",', ',"bridge$getTitle",', ',"bridge$titlesTimer",', ',"bridge$interpolateTitle",', ',"bridge$getTitleScale",')
$methodRows = @(Select-String -LiteralPath $methods -SimpleMatch -Pattern $methodNeedles | ForEach-Object { $_.Line })
$methodHeader = [System.IO.File]::ReadLines($methods) | Select-Object -First 1
@($methodHeader) + $methodRows | Set-Content -LiteralPath (Join-Path $evidence 'bridge-method-declarations.csv') -Encoding utf8
$referenceNeedles = @(',"bridge$displayTitle",', ',"bridge$clearTitle",', ',"bridge$getTitle",', ',"bridge$titlesTimer",', ',"bridge$interpolateTitle",', ',"bridge$getTitleScale",', ',"CHHCOHHIORCHIIIRHOIHRIIOIIIOII",')
$referenceRows = @(Select-String -LiteralPath $references -SimpleMatch -Pattern $referenceNeedles | ForEach-Object { $_.Line })
$referenceHeader = [System.IO.File]::ReadLines($references) | Select-Object -First 1
@($referenceHeader) + $referenceRows | Set-Content -LiteralPath (Join-Path $evidence 'bridge-and-preview-references.csv') -Encoding utf8
$indexAfter = @((File-Fact $methods), (File-Fact $references))
$indexChecks = @(for ($i = 0; $i -lt $indexBefore.Count; $i++) { [ordered]@{ path = $indexBefore[$i].path; beforeSha256 = $indexBefore[$i].sha256; afterSha256 = $indexAfter[$i].sha256; unchanged = $indexBefore[$i].sha256 -eq $indexAfter[$i].sha256 } })
$checks = @(foreach ($fact in $frozenInputs) { $current = Hash-File (Join-Path $root $fact.path); [ordered]@{ path = $fact.path; beforeSha256 = $fact.sha256; afterSha256 = $current; unchanged = $fact.sha256 -eq $current } })
$partialChecks = @(foreach ($fact in $partial) { $current = Hash-File (Join-Path $root $fact.path); [ordered]@{ path = $fact.path; beforeSha256 = $fact.sha256; afterSha256 = $current; unchanged = $fact.sha256 -eq $current } })
[ordered]@{ inputs = $checks; indexInputs = $indexChecks; preservedPartialAttempt = $partialChecks; allUnchanged = (@($checks + $indexChecks + $partialChecks | Where-Object { -not $_.unchanged }).Count -eq 0) } | ConvertTo-Json -Depth 10 | Set-Content -LiteralPath (Join-Path $evidence 'preservation-check.json') -Encoding utf8
$summary = [ordered]@{ originalJarSha256 = $frozenInputs[0].sha256; selectedClasses = $classes.Count; javapInvocationsIncludingVersion = $receipts.Count; javapNonzeroExits = @($receipts | Where-Object { $_.exitCode -ne 0 }).Count; methodDeclarationRows = $methodRows.Count; bridgeAndPreviewReferenceRows = $referenceRows.Count; preservedPartialFiles = $partial.Count; targetExecution = $false; network = $false; classfileWrites = 0 }
$summary | ConvertTo-Json -Depth 8 | Set-Content -LiteralPath (Join-Path $evidence 'capture-summary.json') -Encoding utf8
$summary | ConvertTo-Json -Depth 8
