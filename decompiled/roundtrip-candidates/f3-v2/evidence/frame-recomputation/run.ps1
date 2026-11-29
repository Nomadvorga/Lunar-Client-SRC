param(
    [ValidateSet('Build','SelfTest','FixtureGate','NegativeCli','F3','Check')][string]$Stage,
    [string]$BuildId='tool-build-01',
    [string]$RunId='run-01'
)
$ErrorActionPreference='Stop'
$root='D:\projects\Lunar-client-crack'
$ev=Join-Path $root 'decompiled/roundtrip-candidates/f3-v2/evidence/frame-recomputation'
$build=Join-Path $root 'fabric-mod/build/deobfuscation/roundtrip-agent-f3-v2/frame-recomputation'
$jdk='C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot'
$tool=Join-Path $root 'fabric-mod/tools/deobfuscation/RecomputeStackMaps.java'
$oracle=Join-Path $root 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'
$exports='java.base/jdk.internal.org.objectweb.asm=ALL-UNNAMED'
$classes=Join-Path $build "$BuildId/classes"
function Hash($p){(Get-FileHash -LiteralPath $p -Algorithm SHA256).Hash.ToLowerInvariant()}
function Relative($p){[IO.Path]::GetRelativePath($root,$p).Replace('\','/')}
function SaveJson($p,$value){[IO.File]::WriteAllText($p,(($value | ConvertTo-Json -Depth 100)+"`n"),[Text.UTF8Encoding]::new($false))}
function InvokeRecorded([string]$id,[string]$exe,[string[]]$argv,[int[]]$allowed=@(0)){
    $recordFile=Join-Path $ev "$id.command.json"
    if(Test-Path $recordFile){throw "Command record already exists; choose new run/build ID: $id"}
    $command=@{executable=$exe;arguments=$argv;working_directory=$root;tool_source_sha256=(Hash $tool);oracle_source_sha256=(Hash $oracle)}
    SaveJson $recordFile $command
    $result=& $exe @argv 2>&1
    $exit=$LASTEXITCODE
    $log=Join-Path $ev "$id.log"
    [IO.File]::WriteAllText($log,($result | Out-String),[Text.UTF8Encoding]::new($false))
    $command.exit=$exit;$command.log_sha256=Hash $log;SaveJson $recordFile $command
    if($allowed -notcontains $exit){throw "Command $id failed with exit $exit; see $log"}
    return $exit
}
function Compact([string]$full,[string]$id){
    $r=Get-Content -Raw $full | ConvertFrom-Json
    $r.PSObject.Properties.Remove('original_only')
    SaveJson (Join-Path $ev "$id.selected-results.json") $r
    return $r
}
function AssertGate($report,[int]$count){
    if($report.selected -ne $count -or $report.original_class_entries -ne $count -or $report.original_only_count -ne 0 -or $report.original_missing -ne 0 -or $report.unresolved -ne 0 -or @($report.errors).Count -ne 0){throw 'Raw-versus-recomputed strict gate has missing/new/unresolved classes'}
    foreach($r in $report.results){
        if($r.status -notin @('MATCH','MISMATCH')){throw 'Unexpected raw-versus-recomputed strict status'}
        if(@($r.differences).Count -ge 40){throw 'Strict gate reached display fact cap; cannot prove only frames differ'}
        foreach($d in $r.differences){
            if($d.fact -notlike 'method/*/Code/StackMapTable'){throw "NON-FRAME STRICT DIFFERENCE: $($d.fact)"}
            if($d.original -match '\[truncated\]' -or $d.recompiled -match '\[truncated\]'){throw 'Strict frame evidence truncated'}
        }
    }
}
function RawJar([string]$inputDir,[string]$jar){
    if(Test-Path $jar){throw "Raw JAR already exists: $jar"}
    $stream=[IO.File]::Open($jar,[IO.FileMode]::CreateNew)
    $zip=[IO.Compression.ZipArchive]::new($stream,[IO.Compression.ZipArchiveMode]::Create)
    try {
        foreach($f in (Get-ChildItem $inputDir -File -Recurse -Filter '*.class' | Sort-Object FullName)){
            $entry=[IO.Path]::GetRelativePath($inputDir,$f.FullName).Replace('\','/')
            [IO.Compression.ZipFileExtensions]::CreateEntryFromFile($zip,$f.FullName,$entry,[IO.Compression.CompressionLevel]::Optimal) | Out-Null
        }
    }finally{$zip.Dispose();$stream.Dispose()}
}
New-Item -ItemType Directory -Path $ev,$build -Force | Out-Null
if($Stage -eq 'Build'){
    if(Test-Path (Join-Path $build $BuildId)){throw 'Build output already exists'}
    if(-not(Test-Path (Join-Path $ev 'protected-before.json'))){
        $owned=Join-Path $root 'decompiled/roundtrip-candidates/f3-v2'
        $paths=@(Get-ChildItem $owned -File -Recurse | Where-Object {-not $_.FullName.StartsWith($ev,[StringComparison]::OrdinalIgnoreCase)} | ForEach-Object FullName)
        $paths+=@((Join-Path $root 'fabric-mod/tools/deobfuscation/roundtrip-batches/f3-v2.json'),(Join-Path $root 'fabric-mod/docs/deobfuscation/roundtrip/f3-v2.md'),$oracle,(Join-Path $root 'fabric-mod/tools/deobfuscation/OriginalRoundtrip.java'),(Join-Path $root 'fabric-mod/tools/deobfuscation/OriginalSourceCompiler.java'),(Join-Path $root 'lunar-original.jar'))
        $paths+=@(Get-ChildItem (Join-Path $root 'fabric-mod/build/deobfuscation/roundtrip-agent-f3-v2/run-03-final/classes') -Recurse -File | ForEach-Object FullName)
        SaveJson (Join-Path $ev 'protected-before.json') @($paths | Sort-Object -Unique | ForEach-Object {@{path=(Relative $_);sha256=(Hash $_)}})
        SaveJson (Join-Path $ev 'toolchain.json') @{
            java_path="$jdk/bin/java.exe";java_sha256=(Hash "$jdk/bin/java.exe");java_version=(& "$jdk/bin/java.exe" -version 2>&1 | Out-String).Trim()
            javac_path="$jdk/bin/javac.exe";javac_sha256=(Hash "$jdk/bin/javac.exe");javac_version=(& "$jdk/bin/javac.exe" -version 2>&1 | Out-String).Trim()
            jdk_modules_sha256=(Hash "$jdk/lib/modules");exports=@('--add-exports',$exports);original_jar_sha256=(Hash (Join-Path $root 'lunar-original.jar'));oracle_sha256=(Hash $oracle)
        }
    }
    New-Item -ItemType Directory -Path $classes | Out-Null
    Copy-Item $tool (Join-Path $ev "$BuildId.RecomputeStackMaps.java")
    InvokeRecorded "$BuildId.compile" "$jdk/bin/javac.exe" @('-J-Xmx512m','--add-exports',$exports,'-proc:none','-implicit:none','-encoding','UTF-8','-Xlint:all','-d',$classes,$tool) | Out-Null
    Write-Output "Built $BuildId with actual JDK21 and explicit internal-ASM export."
}
elseif($Stage -eq 'SelfTest'){
    $fixture=Join-Path $build "$RunId-fixtures"
    $report=Join-Path $build "$RunId.self-test.json"
    InvokeRecorded "$RunId.self-test" "$jdk/bin/java.exe" @('-Xmx512m','--add-exports',$exports,'-cp',$classes,'RecomputeStackMaps','--self-test','--output',$fixture,'--report',$report) | Out-Null
    Copy-Item $report (Join-Path $ev "$RunId.self-test.json")
    $r=Get-Content -Raw $report | ConvertFrom-Json
    Write-Output "Self-test $RunId passed $($r.passed) cases."
}
elseif($Stage -eq 'FixtureGate'){
    $fixture=Join-Path $build "$RunId-fixtures"
    $full=Join-Path $build "$RunId.fixture.raw-vs-recomputed.json"
    InvokeRecorded "$RunId.fixture.strict-gate" "$jdk/bin/java.exe" @('-Xmx512m',$oracle,'--original',(Join-Path $fixture 'raw-compiled-fixture.jar'),'--recompiled',(Join-Path $fixture 'recomputed'),'--output',$full) @(0,1) | Out-Null
    $r=Compact $full "$RunId.fixture.raw-vs-recomputed";AssertGate $r 1
    SaveJson (Join-Path $ev "$RunId.fixture.acceptance.json") @{accepted=$true;gate='unchanged strict oracle: only StackMapTable facts';selected=$r.selected;matched=$r.matched;mismatched=$r.mismatched;differences=@($r.results | ForEach-Object {$_.differences}).Count;full_report_sha256=(Hash $full)}
    Write-Output "Fixture strict gate accepted: $(@($r.results | ForEach-Object {$_.differences}).Count) frame-only differing facts."
}
elseif($Stage -eq 'NegativeCli'){
    $fixture=Join-Path $build "$RunId-fixtures"
    $baseArgs=@('-Xmx512m','--add-exports',$exports,'-cp',$classes,'RecomputeStackMaps')
    $cases=@(
        @{id='unreachable';input=(Join-Path $fixture 'unreachable-raw');original=(Join-Path $fixture 'hierarchy-a.jar');out=(Join-Path $build "$RunId-rejected-unreachable");report_expected=$true;error_pattern='non-frame structure changed'},
        @{id='unresolved';input=(Join-Path $fixture 'raw');original=(Join-Path $fixture 'empty-hierarchy.jar');out=(Join-Path $build "$RunId-rejected-unresolved");report_expected=$true;error_pattern='metadata missing'},
        @{id='existing-output';input=(Join-Path $fixture 'raw');original=(Join-Path $fixture 'hierarchy-a.jar');out=(Join-Path $fixture 'raw');report_expected=$false;error_pattern='path already exists'},
        @{id='overlap';input=(Join-Path $fixture 'raw');original=(Join-Path $fixture 'hierarchy-a.jar');out=(Join-Path $fixture 'raw/rejected-nested-output');report_expected=$false;error_pattern='output/input overlap'}
    )
    $results=@(foreach($case in $cases){
        $id="$RunId.negative-$($case.id)";$report=Join-Path $build "$id.json"
        $argv=$baseArgs+@('--input',$case.input,'--original',$case.original,'--output',$case.out,'--report',$report)
        InvokeRecorded $id "$jdk/bin/java.exe" $argv @(2) | Out-Null
        $log=Get-Content -Raw (Join-Path $ev "$id.log")
        if($log -notmatch $case.error_pattern){throw "Unexpected rejection diagnostic for $id"}
        if($case.report_expected){
            $r=Get-Content -Raw $report | ConvertFrom-Json
            if($r.status -ne 'REJECTED' -or (Test-Path $case.out)){throw "Rejected output was committed: $id"}
            Copy-Item $report (Join-Path $ev "$id.report.json")
        }elseif(Test-Path $report){throw "Invalid CLI wrote unexpected report $id"}
        @{case=$case.id;passed=$true;exit=2;rejected_before_output_commit=$true;report_expected=$case.report_expected}
    })
    SaveJson (Join-Path $ev "$RunId.negative-cli.json") $results
    Write-Output "Negative CLI checks: $($results.Count) passed; unreachable rewrites and unresolved metadata commit no output."
}
elseif($Stage -eq 'F3'){
    $raw=Join-Path $root 'fabric-mod/build/deobfuscation/roundtrip-agent-f3-v2/run-03-final/classes'
    $out=Join-Path $build "$RunId-f3-recomputed"
    $report=Join-Path $build "$RunId.f3.recomputation.json"
    InvokeRecorded "$RunId.f3.recompute" "$jdk/bin/java.exe" @('-Xmx768m','--add-exports',$exports,'-cp',$classes,'RecomputeStackMaps','--input',$raw,'--original',(Join-Path $root 'lunar-original.jar'),'--output',$out,'--report',$report) | Out-Null
    Copy-Item $report (Join-Path $ev "$RunId.f3.recomputation.json")
    $rawJar=Join-Path $build "$RunId.f3.raw-compiled.jar";RawJar $raw $rawJar
    $gateFull=Join-Path $build "$RunId.f3.raw-vs-recomputed.json"
    InvokeRecorded "$RunId.f3.raw-vs-recomputed" "$jdk/bin/java.exe" @('-Xmx768m',$oracle,'--original',$rawJar,'--recompiled',$out,'--output',$gateFull) @(0,1) | Out-Null
    $gate=Compact $gateFull "$RunId.f3.raw-vs-recomputed";AssertGate $gate 5
    SaveJson (Join-Path $ev "$RunId.f3.gate.json") @{accepted=$true;only_stackmap_differences=$true;raw_jar_sha256=(Hash $rawJar);full_report_sha256=(Hash $gateFull);selected=$gate.selected;matched=$gate.matched;mismatched=$gate.mismatched}
    $actualFull=Join-Path $build "$RunId.f3.original-vs-recomputed.json"
    InvokeRecorded "$RunId.f3.original-vs-recomputed" "$jdk/bin/java.exe" @('-Xmx768m',$oracle,'--original',(Join-Path $root 'lunar-original.jar'),'--recompiled',$out,'--output',$actualFull) @(0,1) | Out-Null
    $actual=Compact $actualFull "$RunId.f3.original-vs-recomputed"
    $plain=Get-Content -Raw (Join-Path $root 'decompiled/roundtrip-candidates/f3-v2/evidence/run-03-final.selected-results.json') | ConvertFrom-Json
    $summary=@{gate_accepted=$true;raw_classes_jar=(Relative $rawJar);recomputed_classes=(Relative $out);plain_compiled=@{selected=$plain.selected;matched=$plain.matched;mismatched=$plain.mismatched;unresolved=$plain.unresolved;differing_facts=@($plain.results | ForEach-Object {$_.differences}).Count};independently_recomputed=@{selected=$actual.selected;matched=$actual.matched;mismatched=$actual.mismatched;unresolved=$actual.unresolved;original_missing=$actual.original_missing;original_only_count=$actual.original_only_count;differing_facts=@($actual.results | ForEach-Object {$_.differences}).Count};full_original_report_sha256=(Hash $actualFull)}
    SaveJson (Join-Path $ev "$RunId.f3.summary.json") $summary
    Write-Output ($summary | ConvertTo-Json -Depth 10)
}
else{
    $before=Get-Content -Raw (Join-Path $ev 'protected-before.json') | ConvertFrom-Json
    $changed=@($before | ForEach-Object {$now=Hash (Join-Path $root $_.path);if($now -ne $_.sha256){@{path=$_.path;before=$_.sha256;after=$now}}})
    SaveJson (Join-Path $ev 'checks.json') @{protected_inputs=$before.Count;changed_inputs=$changed;tool_sha256=(Hash $tool);oracle_sha256=(Hash $oracle);manifest_sha256=(Hash (Join-Path $root 'fabric-mod/tools/deobfuscation/roundtrip-batches/f3-v2.json'));source_classes_raw_preserved=($changed.Count -eq 0)}
    if($changed.Count -ne 0){throw 'Protected inputs changed; inspect checks.json'}
    Write-Output "Protected-input check: $($before.Count) unchanged."
}
