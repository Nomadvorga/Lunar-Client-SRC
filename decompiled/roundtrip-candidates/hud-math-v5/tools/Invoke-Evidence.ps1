$ErrorActionPreference = 'Stop'
Set-StrictMode -Version Latest
$root = [IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../../..'))
$own = Join-Path $root 'decompiled/roundtrip-candidates/hud-math-v5'
$build = Join-Path $root 'fabric-mod/build/hud-math-v5-measurement'
$tool = Join-Path $root 'fabric-mod/tools/deobfuscation/PureHudMathParityV5.java'
$old = Join-Path $root 'fabric-mod/tools/deobfuscation/PureHudMathParity.java'
$jdk = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin'
$h = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/'
$s = $h + 'OOOIOHCCCRHHIIRHHIORRIOIRORICO'
$c = $h + 'HRIIORRRCCIIHRRIOHOHHIHROCIOHI'
$v2 = Join-Path $root 'fabric-mod/build/deobfuscation/roundtrip-agent-hud-editor-v2/final'
$v3 = Join-Path $root 'decompiled/roundtrip-candidates/hud-editor-v3/proof-workspace/fabric-mod/build/trial-05-final'
$source2 = Join-Path $root "decompiled/roundtrip-candidates/hud-editor-v2/sources/$s.java"
$source3 = Join-Path $root "decompiled/roundtrip-candidates/hud-editor-v3/sources/$c.java"
$evidence = Join-Path $own 'evidence/run-01'
$utf8 = [Text.UTF8Encoding]::new($false)

function Save-Json([string]$Path, $Value) {
    if (Test-Path -LiteralPath $Path) { throw "Refusing existing file: $Path" }
    [IO.File]::WriteAllText($Path, (ConvertTo-Json -InputObject $Value -Depth 80) + "`n", $utf8)
}
function Hash-File([string]$Path) { (Get-FileHash -LiteralPath $Path -Algorithm SHA256).Hash.ToLowerInvariant() }
function Hash-Bytes([byte[]]$Bytes) { [Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($Bytes)).ToLowerInvariant() }
function Relative([string]$Path) {
    $p = [IO.Path]::GetFullPath($Path)
    if ($p.StartsWith($root + [IO.Path]::DirectorySeparatorChar)) { return [IO.Path]::GetRelativePath($root, $p).Replace('\','/') }
    return $p.Replace('\','/')
}
function Identify([string]$Path) { [ordered]@{ path = Relative $Path; sha256 = Hash-File $Path; bytes = (Get-Item -LiteralPath $Path).Length } }
function Run-Command([string]$Label, [string]$Exe, [string[]]$Arguments) {
    Save-Json "$evidence/$Label-command.json" ([ordered]@{ argv = @($Exe) + $Arguments; cwd = '.'; executable_sha256 = Hash-File $Exe })
    & $Exe @Arguments *> "$evidence/$Label.log"
    $exit = $LASTEXITCODE
    Save-Json "$evidence/$Label-exit.json" @{ exit_code = $exit }
    if ($exit -ne 0) { throw "$Label exited $exit" }
}
function Read-Entry($Archive, [string]$Name) {
    $entry = $Archive.GetEntry($Name)
    if ($null -eq $entry) { throw "Missing archive entry: $Name" }
    $input = $entry.Open(); $output = [IO.MemoryStream]::new()
    try { $input.CopyTo($output); return ,$output.ToArray() } finally { $input.Dispose(); $output.Dispose() }
}
function Add-Bytes($Archive, [string]$Name, [byte[]]$Bytes) {
    $entry = $Archive.CreateEntry($Name, [IO.Compression.CompressionLevel]::Optimal)
    $out = $entry.Open(); try { $out.Write($Bytes,0,$Bytes.Length) } finally { $out.Dispose() }
}

foreach ($path in @($evidence, "$own/inputs", $build)) { if (Test-Path -LiteralPath $path) { throw "Fresh owned paths required: $path" } }
$null = New-Item -ItemType Directory -Path $evidence, "$own/inputs", $build
$protected = @(
    "$root/lunar-original.jar", $old, "$root/fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java",
    "$root/fabric-mod/docs/deobfuscation/roundtrip/hud-math-parity-v4.md",
    "$root/fabric-mod/docs/deobfuscation/roundtrip/hud-editor-v2.md", "$root/fabric-mod/docs/deobfuscation/roundtrip/hud-editor-v3.md",
    "$root/decompiled/roundtrip-candidates/cycle-v5-coordination/README.md",
    "$root/decompiled/roundtrip-candidates/hud-math-parity-v4/inputs/manifest.json", $source2, $source3,
    "$v2/classes/$s.class", "$v3/classes/$c.class", "$v2/report.json", "$v3/report.json",
    "$v2/class-equivalence.json", "$v3/class-equivalence.json", "$jdk/java.exe", "$jdk/javac.exe")
$before = @($protected | ForEach-Object { Identify $_ })
Save-Json "$evidence/protected-before.json" $before
if ($before[0].sha256 -ne '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441') { throw 'Original archive identity' }
if ($before[1].sha256 -ne '895f093fb3ed2ef55fda382154caa05f944b712eae627d00220329ee63efd574') { throw 'Original parser identity' }
if ($before[2].sha256 -ne 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991') { throw 'Strict oracle identity' }
$provenance = [ordered]@{ schema = 'hud-math-v5-input-provenance'; original_archive = $before[0]; target_compilations = 0;
    historical_measurements_replayed = $false; selection = @(); tool_sources = @((Identify $tool), (Identify $old)) }
try {
    $priorPath = "$own/inputs/prior-reports.zip"; $targetPath = "$own/inputs/target-inputs.zip"
    $prior = [IO.Compression.ZipFile]::Open($priorPath, [IO.Compression.ZipArchiveMode]::Create)
    $targets = [IO.Compression.ZipFile]::Open($targetPath, [IO.Compression.ZipArchiveMode]::Create)
    $original = [IO.Compression.ZipFile]::OpenRead("$root/lunar-original.jar")
    try {
        foreach ($selection in @(
            @{ alias='size'; owner=$s; source=$source2; batch=$v2; source_sha='72fe15bd828112d740884edf696b27532cf2c13b5b33f4c242060d604964af03' },
            @{ alias='contract'; owner=$c; source=$source3; batch=$v3; source_sha='7d5987b778332b314a48e5133405f76dd9c9e62ea42e329127f2163bba73903e' })) {
            $alias=$selection.alias; $owner=$selection.owner; $source=$selection.source; $batch=$selection.batch
            $compiler=Get-Content -LiteralPath "$batch/report.json" -Raw | ConvertFrom-Json
            $strict=Get-Content -LiteralPath "$batch/class-equivalence.json" -Raw | ConvertFrom-Json -AsHashtable
            $rows=@($strict.results | Where-Object { $_.entry -eq "$owner.class" })
            if ($rows.Count -ne 1) { throw 'Unique historical selected report required' }
            $row=$rows[0]; $candidatePath="$batch/classes/$owner.class"
            [byte[]]$candidate=[IO.File]::ReadAllBytes($candidatePath); [byte[]]$originalBytes=Read-Entry $original "$owner.class"
            if ((Hash-Bytes $candidate) -ne $row.recompiled_sha256 -or (Hash-Bytes $originalBytes) -ne $row.original_sha256) { throw 'Historical class SHA mismatch' }
            if ((Hash-File $source) -ne $selection.source_sha) { throw 'Historical source SHA mismatch' }
            $sourceRelative=Relative $source
            $sourceReceipt=@($compiler.inputs | Where-Object { $_.path.Replace('\','/') -eq $sourceRelative })
            if ($sourceReceipt.Count -ne 1 -or $sourceReceipt[0].sha256 -ne $selection.source_sha -or $compiler.compile_exit -ne 0) { throw 'Source/compiler provenance chain failed' }
            Add-Bytes $targets "original/$owner.class" $originalBytes; Add-Bytes $targets "candidate/$owner.class" $candidate
            $snapshot="$own/inputs/$alias-source.java.txt"; [IO.File]::WriteAllBytes($snapshot, [IO.File]::ReadAllBytes($source))
            foreach ($report in @('report.json','class-equivalence.json')) { $null=[IO.Compression.ZipFileExtensions]::CreateEntryFromFile($prior,"$batch/$report","$alias/$report") }
            $compact=[ordered]@{}; foreach ($key in $strict.Keys) { if ($key -ne 'original_only') { $compact[$key]=$strict[$key] } }
            $compact.omitted_original_only_list_count=$strict.original_only.Count
            Save-Json "$own/inputs/$alias-strict-selected-complete.json" $compact
            $provenance.selection += [ordered]@{ alias=$alias; owner=$owner; original_jar_entry="$owner.class"; original_sha256=(Hash-Bytes $originalBytes);
                saved_candidate=(Identify $candidatePath); candidate_source=(Identify $source); frozen_source=(Identify $snapshot);
                source_in_compiler_report=$sourceReceipt[0]; historical_compiler_report=(Identify "$batch/report.json");
                historical_strict_report=(Identify "$batch/class-equivalence.json"); selected_historical_strict_result=$row;
                carry_receipt='Exact saved source-derived output copied by SHA. Prior compilation and strict proof not rerun. Strict status remains historical; no new class recovery.' }
        }
    } finally { $prior.Dispose(); $targets.Dispose(); $original.Dispose() }
    $provenance.frozen_archives=@((Identify $targetPath),(Identify $priorPath))
    Save-Json "$own/inputs/provenance.json" $provenance
    $classes="$build/helper-classes"; $null=New-Item -ItemType Directory -Path $classes
    Run-Command 'compile-helper' "$jdk/javac.exe" @('--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-d',$classes,$old,$tool)
    Run-Command 'evaluate-new-methods' "$jdk/java.exe" @('-Xint','-Xmx128m','-cp',$classes,'PureHudMathParityV5','--root',$root,'--output',"$build/run-01")
    Get-ChildItem -LiteralPath "$build/run-01" -File | ForEach-Object { [IO.File]::Copy($_.FullName, "$evidence/$($_.Name)", $false) }
    [IO.Compression.ZipFile]::CreateFromDirectory($classes, "$evidence/evidence-helper-classes.zip", [IO.Compression.CompressionLevel]::Optimal, $false)
    $generated=@(Get-ChildItem -LiteralPath $classes -Filter '*.class' -Recurse -File | Sort-Object FullName | ForEach-Object { Identify $_.FullName })
    Save-Json "$evidence/generated-helper-inventory.json" $generated
} finally {
    $after=@($protected | ForEach-Object { Identify $_ }); Save-Json "$evidence/protected-after.json" $after
    $changed=@(); for ($i=0;$i -lt $before.Count;$i++) { if ($before[$i].sha256 -ne $after[$i].sha256) { $changed+=$before[$i].path } }
    Save-Json "$evidence/protected-check.json" @{ unchanged=($changed.Count -eq 0); protected_count=$before.Count; changed=$changed }
    if ($changed.Count -ne 0) { throw 'Protected input changed' }
}
Write-Output (ConvertTo-Json -Compress @{ status='PASS'; report='decompiled/roundtrip-candidates/hud-math-v5/evidence/run-01/report.json'; report_sha256=(Hash-File "$evidence/report.json"); protected=$before.Count })
