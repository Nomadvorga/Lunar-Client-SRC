$ErrorActionPreference = 'Stop'
$root = (Resolve-Path (Join-Path $PSScriptRoot '../../..')).Path
Set-Location $root
$owned = Join-Path $root 'decompiled/roundtrip-candidates/apollo-public-v2'
$proof = Join-Path $root 'fabric-mod/build/deobfuscation/roundtrip-agent-apollo-public-v2'
$sourceRoot = Join-Path $owned 'sources'
$evidence = Join-Path $owned 'evidence'
$javac = 'C:/Program Files/Eclipse Adoptium/jdk-8.0.492.9-hotspot/bin/javac.exe'
$javap = 'C:/Program Files/Eclipse Adoptium/jdk-8.0.492.9-hotspot/bin/javap.exe'
$java = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe'
$original = Join-Path $root 'lunar-original.jar'
$verifier = Join-Path $root 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'
$lombok = Join-Path $root 'decompiled/roundtrip-candidates/events/dependencies/lombok-1.18.30.jar'
if (Test-Path $proof) { throw 'Refusing to overwrite a previous measurement.' }
New-Item -ItemType Directory -Force $proof, $sourceRoot, $evidence, (Join-Path $proof 'empty-sourcepath') | Out-Null
function Hash([string]$path) { (Get-FileHash -Algorithm SHA256 $path).Hash.ToLowerInvariant() }
function Relative([string]$path) { $path.Substring($root.Length + 1).Replace('\', '/') }
function SaveJson($value, [string]$path) { $value | ConvertTo-Json -Depth 80 | Set-Content -Encoding utf8NoBOM $path }
$selected = @(
    'api/ApiRequest.java',
    'async/Future.java',
    'event/ApolloListener.java',
    'event/Listen.java',
    'module/ApolloModuleManager.java',
    'module/ModuleDefinition.java',
    'world/ApolloWorld.java',
    'world/ApolloWorldManager.java',
    'recipients/Recipients.java',
    'recipients/ForwardingRecipients.java',
    'stats/metadata/ApolloMetadataManager.java',
    'stats/ApolloStats.java',
    'player/ApolloPlayerManager.java',
    'player/ApolloPlayer.java',
    'option/Options.java',
    'ApolloPlatform.java',
    'api/response/DownloadFileResponse.java',
    'api/response/ServerHeartbeatResponse.java',
    'api/response/ServerStartResponse.java',
    'api/ApiServiceType.java',
    'api/response/VersionResponse.java',
    'api/request/VersionRequest.java',
    'common/icon/ResourceLocationIcon.java',
    'module/modsetting/InstalledModsRequest.java',
    'module/paynow/PayNowModule.java',
    'module/nickhider/NickHiderModule.java',
    'module/tebex/TebexModule.java',
    'module/chat/ChatModule.java',
    'module/richpresence/RichPresenceModule.java',
    'module/vignette/VignetteModule.java',
    'module/team/TeamModule.java',
    'module/nametag/NametagModule.java',
    'module/beam/BeamModule.java',
    'module/border/BorderModule.java',
    'module/cooldown/CooldownModule.java',
    'module/hologram/HologramModule.java',
    'module/entity/EntityModule.java',
    'module/limb/LimbModule.java',
    'module/staffmod/StaffModModule.java',
    'module/glow/GlowModule.java'
) | ForEach-Object { 'com/lunarclient/apollo/' + $_ }
if ($selected.Count -ne 40) { throw 'Expected exactly 40 additional source files.' }
$prior = Get-Content 'fabric-mod/tools/deobfuscation/roundtrip-batches/apollo-public.json' -Raw | ConvertFrom-Json
if (@($selected | Where-Object { $_ -in $prior.sources -or $_ -match '/mods/impl/' }).Count) { throw 'Prior accepted work must not count as new.' }
$rawRoot = Join-Path $root 'decompiled/render-complete/raw'
$apolloRaw = Join-Path $rawRoot 'com/lunarclient/apollo'
$inventory = @(Get-ChildItem $apolloRaw -Recurse -Filter '*.java' | Where-Object { $_.FullName -notmatch '\\mods\\impl\\|\\v1\\|\\relocate\\|\\internal\\' } | ForEach-Object {
    $text = Get-Content $_.FullName -Raw
    if ($text -match '(?m)^public ') {
        $relative = $_.FullName.Substring($rawRoot.Length + 1).Replace('\', '/')
        [ordered]@{ source = $relative; lines = ($text -split "`n").Count; declaration = [regex]::Match($text, '(?m)^public .*').Value; selected = $relative -in $selected; priorAccepted = $relative -in $prior.sources; sha256 = Hash $_.FullName }
    }
} | Sort-Object { $_.source })
SaveJson ([ordered]@{ scope = 'Public top-level declarations under raw/com/lunarclient/apollo; exclude mods/impl, v1 generated protocol packages, relocate, and internal. Only the explicit 40 source files are selected.'; count = $inventory.Count; sources = $inventory }) (Join-Path $evidence 'inventory.json')
$sourceEvidence = @()
foreach ($relative in $selected) {
    $raw = Join-Path $rawRoot $relative
    $candidate = Join-Path $sourceRoot $relative
    New-Item -ItemType Directory -Force (Split-Path $candidate) | Out-Null
    Copy-Item $raw $candidate
    $sourceEvidence += [ordered]@{ source = $relative; rawSource = Relative $raw; candidateSource = Relative $candidate; rawSha256 = Hash $raw; candidateSha256 = Hash $candidate; byteIdenticalToRaw = (Hash $raw) -eq (Hash $candidate); repairs = @() }
}
$classes = @($selected | ForEach-Object { $_.Substring(0, $_.Length - 5).Replace('/', '.') })
$headerArgs = @('-J-Xmx768m', '-classpath', $original, '-p', '-s') + $classes
$headers = @(& $javap @headerArgs 2>&1 | ForEach-Object { $_.ToString() })
$headersExit = $LASTEXITCODE
$headers | Set-Content -Encoding utf8NoBOM (Join-Path $evidence 'original-jdk8-headers.txt')
if ($headersExit -ne 0) { throw 'Original header inventory failed.' }
$verboseArgs = @('-J-Xmx768m', '-classpath', $original, '-p', '-c', '-s', '-verbose') + $classes
$verbose = @(& $javap @verboseArgs 2>&1 | ForEach-Object { $_.ToString() })
$verboseExit = $LASTEXITCODE
$verbose | Set-Content -Encoding utf8NoBOM (Join-Path $proof 'original-jdk8-verbose.txt')
if ($verboseExit -ne 0) { throw 'Original detailed inventory failed.' }
$commands = @(
    [ordered]@{ executable = $javap; arguments = $headerArgs; exitCode = $headersExit; output = Relative (Join-Path $evidence 'original-jdk8-headers.txt') },
    [ordered]@{ executable = $javap; arguments = $verboseArgs; exitCode = $verboseExit; output = Relative (Join-Path $proof 'original-jdk8-verbose.txt') }
)
$compileResults = @()
$verifierHash = Hash $verifier
$allEmitted = Join-Path $proof 'trial-all-emitted'
New-Item -ItemType Directory $allEmitted | Out-Null
for ($index = 0; $index -lt $selected.Count; $index++) {
    $relative = $selected[$index]
    $trial = Join-Path $proof ('source-' + ($index + 1).ToString('00'))
    $output = Join-Path $trial 'classes'
    New-Item -ItemType Directory -Force $output | Out-Null
    $compilerArgs = @('-J-Xmx768m', '-source', '8', '-target', '8', '-proc:none', '-implicit:none', '-encoding', 'UTF-8', '-sourcepath', (Join-Path $proof 'empty-sourcepath'), '-classpath', ($original + ';' + $lombok), '-d', $output, (Join-Path $sourceRoot $relative))
    $log = @(& $javac @compilerArgs 2>&1 | ForEach-Object { $_.ToString() })
    $exit = $LASTEXITCODE
    $log | Set-Content -Encoding utf8NoBOM (Join-Path $trial 'compile.log')
    $emitted = @(Get-ChildItem $output -Recurse -Filter '*.class' | ForEach-Object {
        $entry = $_.FullName.Substring($output.Length + 1).Replace('\', '/')
        $target = Join-Path $allEmitted $entry
        New-Item -ItemType Directory -Force (Split-Path $target) | Out-Null
        if (Test-Path $target) { throw "Duplicate emitted class: $entry" }
        Copy-Item $_.FullName $target
        [ordered]@{ entry = $entry; sha256 = Hash $_.FullName }
    } | Sort-Object { $_.entry })
    $record = [ordered]@{ source = $relative; executable = $javac; arguments = $compilerArgs; exitCode = $exit; output = $log; emitted = $emitted }
    $compileResults += $record
    Write-Output (("{0:00}/40 exit={1} emitted={2} {3}" -f ($index + 1), $exit, $emitted.Count, $relative))
}
$compareArgs = @('-Xmx768m', $verifier, '--original', $original, '--recompiled', $allEmitted, '--output', (Join-Path $proof 'strict-trial.json'))
$compareLog = @(& $java @compareArgs 2>&1 | ForEach-Object { $_.ToString() })
$compareExit = $LASTEXITCODE
$compareLog | Set-Content -Encoding utf8NoBOM (Join-Path $proof 'strict-trial.log')
$commands += [ordered]@{ executable = $java; arguments = $compareArgs; exitCode = $compareExit; output = $compareLog }
$report = Get-Content (Join-Path $proof 'strict-trial.json') -Raw | ConvertFrom-Json -Depth 100
$report.PSObject.Properties.Remove('original_only')
SaveJson $report (Join-Path $evidence 'strict-trial.compact.json')
$result = [ordered]@{
    schema = 'apollo-public-v2-evidence-v1'; measuredAtUtc = [DateTime]::UtcNow.ToString('o'); selectedSourceCount = $selected.Count
    originalJar = 'lunar-original.jar'; originalJarSha256 = Hash $original
    compiler = [ordered]@{ path = $javac; version = @(& $javac -version 2>&1 | ForEach-Object { $_.ToString() }); sha256 = Hash $javac }
    javap = [ordered]@{ path = $javap; sha256 = Hash $javap }
    toolRuntime = [ordered]@{ path = $java; version = @(& $java -version 2>&1 | ForEach-Object { $_.ToString() }); sha256 = Hash $java }
    verifier = [ordered]@{ source = Relative $verifier; sha256Before = $verifierHash; sha256After = Hash $verifier }
    classpath = @('lunar-original.jar', (Relative $lombok))
    dependencyHashes = @([ordered]@{ path = Relative $lombok; sha256 = Hash $lombok; use = 'Existing local CLASS-retained lombok.Generated and lombok.NonNull annotations; -proc:none prevents generation.' })
    sourceEvidence = $sourceEvidence; compileResults = $compileResults; commands = $commands
    report = [ordered]@{ raw = Relative (Join-Path $proof 'strict-trial.json'); rawSha256 = Hash (Join-Path $proof 'strict-trial.json'); compact = Relative (Join-Path $evidence 'strict-trial.compact.json'); compactSha256 = Hash (Join-Path $evidence 'strict-trial.compact.json') }
    notes = @('Every emitted class from every per-source attempt, including partial output on compilation failure, is included in trial-all-emitted and strictly compared.', 'No candidate classes are executed. Only JDK compiler, disassembler, and unchanged verifier tools run.', 'No first-cycle 13 accepted classes, mods.impl holders, generated protobuf contracts, downloaded dependencies, stubs, metadata stripping, bytecode patches, or shared-tool changes.')
}
SaveJson $result (Join-Path $evidence 'trial-evidence.json')
Write-Output ($compareLog -join "`n")
Write-Output ('compileSuccesses=' + @($compileResults | Where-Object { $_.exitCode -eq 0 }).Count)
if ((Hash $verifier) -ne $verifierHash) { throw 'Verifier changed during measurement.' }
