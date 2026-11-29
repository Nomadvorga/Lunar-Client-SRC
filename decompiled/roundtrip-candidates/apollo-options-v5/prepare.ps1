$ErrorActionPreference = 'Stop'
Set-StrictMode -Version Latest
$Root = [IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../..'))
Set-Location $Root
$Own = 'decompiled/roundtrip-candidates/apollo-options-v5'
$Evidence = Join-Path $Own 'evidence'
if (Test-Path "$Own/selection.json") { throw 'Preparation is already complete; do not replay.' }
New-Item -ItemType Directory -Path $Evidence -Force | Out-Null
function Hash([string]$Path) { (Get-FileHash -LiteralPath $Path -Algorithm SHA256).Hash.ToLowerInvariant() }
function Save([string]$Path, $Value) { $Value | ConvertTo-Json -Depth 100 | Set-Content -LiteralPath $Path -Encoding utf8NoBOM }
function Rel([string]$Path) { [IO.Path]::GetRelativePath($Root, [IO.Path]::GetFullPath($Path)).Replace('\','/') }
$Compiler = 'C:/Program Files/Eclipse Adoptium/jdk-8.0.492.9-hotspot/bin/javac.exe'
$Java = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe'
$Javap = 'C:/Program Files/Eclipse Adoptium/jdk-8.0.492.9-hotspot/bin/javap.exe'
$Protected = @('lunar-original.jar','fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java','fabric-mod/tools/deobfuscation/OriginalRoundtrip.java', 'decompiled/roundtrip-candidates/events/dependencies/lombok-1.18.30.jar', $Compiler, $Java, $Javap)
$Before = @($Protected | ForEach-Object { [ordered]@{ path = $_; sha256 = Hash $_; bytes = (Get-Item -LiteralPath $_).Length } })
if ($Before[0].sha256 -ne '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441') { throw 'Wrong original JAR' }
if ($Before[1].sha256 -ne 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991') { throw 'Strict oracle changed' }
Save "$Evidence/protected-before.json" $Before
$Raw = 'decompiled/render-complete/raw'
$Selected = @(@(Get-ChildItem "$Raw/com/lunarclient/apollo/common/v1" -File -Filter '*.java' | Where-Object { $_.Name -match '(Proto|OrBuilder)\.java$' } | ForEach-Object { [IO.Path]::GetRelativePath((Resolve-Path $Raw).Path,$_.FullName).Replace('\','/') }) + @('com/lunarclient/apollo/common/icon/Icon.java', 'com/lunarclient/apollo/util/ConfigTarget.java') | Sort-Object)
if ($Selected.Count -ne 31) { throw "Unexpected source scope: $($Selected.Count)" }
$Prior = @('apollo-public','apollo-public-v2','apollo-public-v3','apollo-public-v4')
$PreviouslyTested = @($Prior | ForEach-Object { $p = "decompiled/roundtrip-candidates/$_/sources"; if (Test-Path $p) { Get-ChildItem $p -File -Recurse -Filter '*.java' | ForEach-Object { [IO.Path]::GetRelativePath((Resolve-Path $p).Path,$_.FullName).Replace('\','/') } } } | Sort-Object -Unique)
foreach ($s in $Selected) {
    if ($PreviouslyTested -ccontains $s) { throw "Completed source trial excluded: $s" }
    if ($s -notmatch '^com/lunarclient/apollo/(common/|util/ConfigTarget.java$)') { throw "Not exclusively owned: $s" }
}
$BaselineDir = 'fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fourth-cycle'
$OrdinaryPath = "$BaselineDir/cumulative-ledger.json"
$AdaptedPath = "$BaselineDir/adapted-class-index.json"
$Ordinary = Get-Content $OrdinaryPath -Raw | ConvertFrom-Json
$Adapted = Get-Content $AdaptedPath -Raw | ConvertFrom-Json
$OrdinaryEntries = @($Ordinary.structurally_matched_entries_any_batch)
$AdaptedEntries = @($Adapted.classes | ForEach-Object { $_.entry })
if ($OrdinaryEntries.Count -ne 155 -or $AdaptedEntries.Count -ne 23) { throw 'Baseline count drift' }
$Zip = [IO.Compression.ZipFile]::OpenRead((Join-Path $Root 'lunar-original.jar'))
$SourceRecords = @()
$OriginalRecords = @()
try {
    foreach ($s in $Selected) {
        $Stem = $s.Substring(0,$s.Length-5)
        $Classes = @($Zip.Entries | Where-Object { $_.FullName -ceq "$Stem.class" -or ($_.FullName.StartsWith($Stem+'$', [StringComparison]::Ordinal) -and $_.FullName.EndsWith('.class',[StringComparison]::Ordinal)) } | Sort-Object FullName)
        if ($Classes.Count -eq 0) { throw "No original closure for $s" }
        $Destination = Join-Path "$Own/sources" $s
        New-Item -ItemType Directory -Path (Split-Path $Destination) -Force | Out-Null
        Copy-Item -LiteralPath (Join-Path $Raw $s) -Destination $Destination
        $SourceRecords += [ordered]@{ source = $s; raw = "$Raw/$s"; candidate = $Destination.Replace('\','/'); raw_sha256 = Hash "$Raw/$s"; candidate_sha256 = Hash $Destination; byte_identical_to_raw = ((Hash "$Raw/$s") -eq (Hash $Destination)); original_entries = @($Classes.FullName) }
        foreach ($c in $Classes) {
            if ($OrdinaryEntries -ccontains $c.FullName -or $AdaptedEntries -ccontains $c.FullName) { throw "Already accepted: $($c.FullName)" }
            $Stream = $c.Open(); $Buffer = [IO.MemoryStream]::new()
            try { $Stream.CopyTo($Buffer); $Bytes = $Buffer.ToArray() } finally { $Stream.Dispose(); $Buffer.Dispose() }
            $Major = ([int]$Bytes[6])*256 + [int]$Bytes[7]
            if ($Major -ne 52) { throw "Actual JDK8 scope requires major 52: $($c.FullName)" }
            $Digest = [Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($Bytes)).ToLowerInvariant()
            $OriginalRecords += [ordered]@{ entry=$c.FullName; sha256=$Digest; major=$Major; bytes=$Bytes.Length; source=$s }
        }
    }
    $HasProtobuf = $null -ne $Zip.GetEntry('com/google/protobuf/GeneratedMessageV3.class')
    if (-not $HasProtobuf) { throw 'Actual local protobuf runtime missing' }
} finally { $Zip.Dispose() }
$Manifest = [ordered]@{ schema='original-roundtrip-batch-v1'; id='apollo-options-v5-raw-support'; release=8; sourceRoot="$Own/sources"; sources=$Selected; classpath=@('lunar-original.jar','decompiled/roundtrip-candidates/events/dependencies/lombok-1.18.30.jar') }
Save "$Evidence/raw-support-manifest.json" $Manifest
Save "$Own/selection.json" ([ordered]@{ schema='apollo-options-v5-selection-v1'; source_count=$Selected.Count; original_closure_count=$OriginalRecords.Count; max_exploratory_compiler_experiments=3; max_additional_registered_subset=1; source_scope='Previously untested common protobuf descriptor/support contracts, common Icon base, and ConfigTarget option support enum. No module/API source or historical holder.'; sources=$SourceRecords; originals=$OriginalRecords; prior_tested_source_count=$PreviouslyTested.Count; prior_tested_sources=$PreviouslyTested; previous_annotation_only_failures_retried=0; previous_completed_trials_replayed=0; ordinary_baseline=@{path=$OrdinaryPath;sha256=Hash $OrdinaryPath;count=$OrdinaryEntries.Count}; adapted_baseline=@{path=$AdaptedPath;sha256=Hash $AdaptedPath;count=$AdaptedEntries.Count}; ordinary_overlap=@(); adapted_overlap=@(); historical92_overlap=@(); no_dependency_sources_claimed=$true; candidate_only_adaptations=@(); configurate_boundary='Prior v3/v4 missing actual Configurate dependencies; no Configurate sources selected or retried.' })
$VersionArgs = @('-version')
$Version = & $Compiler @VersionArgs 2>&1 | Out-String
$VersionExit = $LASTEXITCODE
if ($VersionExit -ne 0 -or $Version -notmatch '1.8.0_492') { throw 'Wrong actual compiler' }
$Version | Set-Content "$Evidence/compiler-version.txt" -Encoding utf8NoBOM
$Names = @($OriginalRecords | ForEach-Object { $_.entry.Substring(0,$_.entry.Length-6).Replace('/','.') })
$DisasmArgs = @('-classpath',(Join-Path $Root 'lunar-original.jar'),'-p','-c','-s','-verbose') + $Names
& $Javap @DisasmArgs 2>&1 | Set-Content "$Evidence/original-jdk8-verbose.txt" -Encoding utf8NoBOM
$DisasmExit = $LASTEXITCODE
Save "$Evidence/preparation-invocations.json" ([ordered]@{ compiler_version=@{command=@($Compiler)+$VersionArgs;exit=$VersionExit}; original_disassembly=@{command=@($Javap)+$DisasmArgs;exit=$DisasmExit}; measurements_replayed=$false; target_classes_loaded_or_executed=$false })
if ($DisasmExit -ne 0) { throw 'Original disassembly failed' }
Write-Output "Prepared $($Selected.Count) new source units / $($OriginalRecords.Count) original classes."
