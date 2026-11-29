param(
    [ValidateSet('Setup','Run','Check')][string]$Mode = 'Check',
    [string]$RunId = 'run-01-baseline',
    [string]$Reason = ''
)
$ErrorActionPreference = 'Stop'
$root = 'D:\projects\Lunar-client-crack'
$scope = Join-Path $root 'decompiled/roundtrip-candidates/f3-v2'
$evidence = Join-Path $scope 'evidence'
$build = Join-Path $root 'fabric-mod/build/deobfuscation/roundtrip-agent-f3-v2'
$manifestPath = Join-Path $root 'fabric-mod/tools/deobfuscation/roundtrip-batches/f3-v2.json'
$prior = Join-Path $root 'decompiled/roundtrip-candidates/f3'
$jdk17 = 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot'
$jdk21 = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot'
function WriteJson($path, $value) {
    [IO.File]::WriteAllText($path, (($value | ConvertTo-Json -Depth 100) + "`n"), [Text.UTF8Encoding]::new($false))
}
function Hash($path) { (Get-FileHash -Algorithm SHA256 -LiteralPath $path).Hash.ToLowerInvariant() }
function Relative($path) { [IO.Path]::GetRelativePath($root, $path).Replace('\','/') }
if ($Mode -eq 'Setup') {
    if (Test-Path (Join-Path $scope 'sources')) { throw 'Refusing to overwrite existing copied sources' }
    New-Item -ItemType Directory -Path $evidence,$build -Force | Out-Null
    Copy-Item -LiteralPath (Join-Path $prior 'sources') -Destination (Join-Path $scope 'sources') -Recurse
    Copy-Item -LiteralPath (Join-Path $prior 'sources') -Destination (Join-Path $evidence 'baseline-sources') -Recurse
    $paths = @((Get-ChildItem $prior -File -Recurse).FullName) + @(
        (Join-Path $root 'fabric-mod/docs/deobfuscation/roundtrip/f3.md'),
        (Join-Path $root 'fabric-mod/tools/deobfuscation/roundtrip-batches/f3.json'),
        (Join-Path $root 'fabric-mod/tools/deobfuscation/OriginalRoundtrip.java'),
        (Join-Path $root 'fabric-mod/tools/deobfuscation/OriginalSourceCompiler.java'),
        (Join-Path $root 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'),
        (Join-Path $root 'lunar-original.jar')
    )
    WriteJson (Join-Path $evidence 'protected-inputs-before.json') @($paths | Sort-Object -Unique | ForEach-Object { @{path=(Relative $_);sha256=(Hash $_)} })
    $m = Get-Content -Raw (Join-Path $root 'fabric-mod/tools/deobfuscation/roundtrip-batches/f3.json') | ConvertFrom-Json
    $m.id = 'f3-v2'
    $m.sourceRoot = 'decompiled/roundtrip-candidates/f3-v2/sources'
    WriteJson $manifestPath $m
    foreach ($name in @('run-02.selected-results.json','run-02.report.json','run-02.compile.log','source-recovery.json','ancestor-collisions.json')) {
        Copy-Item (Join-Path $prior "evidence/hidden-classpath-v2/$name") (Join-Path $evidence "previous-$name")
    }
    WriteJson (Join-Path $evidence 'toolchain.json') @{
        java21=@{path="$jdk21/bin/java.exe";sha256=(Hash "$jdk21/bin/java.exe");version=(& "$jdk21/bin/java.exe" -version 2>&1 | Out-String).Trim()}
        javac17=@{path="$jdk17/bin/javac.exe";sha256=(Hash "$jdk17/bin/javac.exe");version=(& "$jdk17/bin/javac.exe" -version 2>&1 | Out-String).Trim()}
        java17=@{path="$jdk17/bin/java.exe";sha256=(Hash "$jdk17/bin/java.exe")}
        javac17_sources=@{path="$jdk17/lib/src.zip";sha256=(Hash "$jdk17/lib/src.zip")}
    }
    Write-Output 'Copied five prior sources; created owned manifest and protected-input baseline.'
}
elseif ($Mode -eq 'Run') {
    $output = Join-Path $build $RunId
    if (Test-Path $output) { throw "Output already exists: $output" }
    $snapshot = Join-Path $evidence "$RunId-sources"
    if (Test-Path $snapshot) { throw "Snapshot already exists: $snapshot" }
    Copy-Item (Join-Path $scope 'sources') $snapshot -Recurse
    Copy-Item $manifestPath (Join-Path $evidence "$RunId.manifest.json")
    $tmp = Join-Path $build 'tmp'
    New-Item -ItemType Directory -Path $tmp -Force | Out-Null
    $argv = @('-Xmx768m',"-Djava.io.tmpdir=$tmp",(Join-Path $root 'fabric-mod/tools/deobfuscation/OriginalRoundtrip.java'),'--workspace-root',$root,'--manifest',$manifestPath,'--output',$output,'--javac',"$jdk17/bin/javac.exe",'--timeout-seconds','180')
    $record = @{executable="$jdk21/bin/java.exe";arguments=$argv;working_directory=$root;reason=$Reason;target_classes_loaded_or_executed=$false}
    WriteJson (Join-Path $evidence "$RunId.command.json") $record
    $log = & "$jdk21/bin/java.exe" @argv 2>&1
    $exit = $LASTEXITCODE
    [IO.File]::WriteAllText((Join-Path $evidence "$RunId.launch.log"), ($log | Out-String), [Text.UTF8Encoding]::new($false))
    $record.launch_exit = $exit
    WriteJson (Join-Path $evidence "$RunId.command.json") $record
    foreach ($file in @('report.json','compile.log','compiler.args','javac-version.log','class-equivalence.log','compiler-worker-build.log','verifier-compile.log')) {
        $src = Join-Path $output $file
        if (Test-Path $src) { Copy-Item $src (Join-Path $evidence "$RunId.$file") }
    }
    $strictPath = Join-Path $output 'class-equivalence.json'
    if (Test-Path $strictPath) {
        $strict = Get-Content -Raw $strictPath | ConvertFrom-Json
        $strict.PSObject.Properties.Remove('original_only')
        WriteJson (Join-Path $evidence "$RunId.selected-results.json") $strict
        Write-Output ([pscustomobject]@{run=$RunId;launch_exit=$exit;selected=$strict.selected;matched=$strict.matched;mismatched=$strict.mismatched;facts=@($strict.results | ForEach-Object {$_.differences}).Count} | ConvertTo-Json -Compress)
    } else { Write-Output "No strict report; launcher exit $exit; see logs" }
}
else {
    $before = Get-Content -Raw (Join-Path $evidence 'protected-inputs-before.json') | ConvertFrom-Json
    $changes = @($before | ForEach-Object { $now=Hash (Join-Path $root $_.path); if ($now -ne $_.sha256) { @{path=$_.path;before=$_.sha256;after=$now} } })
    $priorManifest = Get-Content -Raw (Join-Path $root 'fabric-mod/tools/deobfuscation/roundtrip-batches/f3.json') | ConvertFrom-Json
    $currentManifest = Get-Content -Raw $manifestPath | ConvertFrom-Json
    $runs = @(Get-ChildItem $evidence -Filter 'run-*.report.json' | ForEach-Object {
        $r=Get-Content -Raw $_.FullName | ConvertFrom-Json
        @{report=$_.Name;sha256=(Hash $_.FullName);status=$r.status;compile_exit=$r.compile_exit;emitted=@($r.generated_class_entries).Count;selected=$r.selected;matched=$r.matched;mismatched=$r.mismatched;unresolved=$r.unresolved;original_missing=$r.original_missing;original_only_count=$r.original_only_count}
    })
    $check = @{protected_input_count=$before.Count;protected_input_changes=$changes;hidden_classpath_classes_identical=(($priorManifest.hiddenClasspathClasses | ConvertTo-Json -Compress) -eq ($currentManifest.hiddenClasspathClasses | ConvertTo-Json -Compress));classpath_identical=(($priorManifest.classpath | ConvertTo-Json -Compress) -eq ($currentManifest.classpath | ConvertTo-Json -Compress));source_list_identical=(($priorManifest.sources | ConvertTo-Json -Compress) -eq ($currentManifest.sources | ConvertTo-Json -Compress));final_manifest_sha256=(Hash $manifestPath);final_sources=@(Get-ChildItem (Join-Path $scope 'sources') -File -Recurse | ForEach-Object {@{path=(Relative $_.FullName);sha256=(Hash $_.FullName)}});runs=$runs}
    WriteJson (Join-Path $evidence 'checks.json') $check
    Write-Output ($check | ConvertTo-Json -Depth 10)
    if ($changes.Count -ne 0) { throw 'Protected inputs changed externally; inspect evidence' }
}
