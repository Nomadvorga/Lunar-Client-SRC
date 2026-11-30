. (Join-Path $PSScriptRoot 'Evidence.ps1')
$build=Join-Path $script:Root 'fabric-mod/build/apollo-common-v9'
$j21='C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot'
$inputDir=Join-Path $build 'h1-javac8-classes'
$ordinary=Get-Content -Raw (Join-Path $script:Own 'evidence/h1-ordinary-full-strict.json') | ConvertFrom-Json -AsHashtable
if($ordinary.selected -ne 1 -or $ordinary.mismatched -ne 1 -or $ordinary.unresolved -ne 0 -or $ordinary.errors.Count -ne 0 -or $ordinary.results[0].differences.Count -ne 4) { throw 'H1 preadaptation outcome differs from registered frame-only boundary' }
foreach($d in $ordinary.results[0].differences) { if($d.fact -notmatch '/Code/StackMapTable$') { throw 'Nonframe difference' } }
$deps=@('asm-9.8.jar','asm-tree-9.8.jar','asm-analysis-9.8.jar') | ForEach-Object { (Resolve-Path (Join-Path $script:Root ('decompiled/roundtrip-candidates/events-dependency-v5/dependencies/'+$_))).Path }
$donors=@()
foreach($p in $deps) {
    $pin=Pin-Input $p 'genuine local ASM9.8 tool-only dependency, explicit ordered classpath'
    $z=[IO.Compression.ZipFile]::OpenRead($p)
    try {
        $names=@($z.Entries.FullName)
        if(@($names | Group-Object -CaseSensitive | Where-Object Count -gt 1).Count) { throw 'Duplicate tool donor entry' }
        if(@($names | Where-Object { $_ -match '^META-INF/versions/[0-9]+/.*\.class$' }).Count) { throw 'Multi-release tool donor requires explicit resolution' }
        $members=@()
        foreach($e in $z.Entries) {
            if(!$e.FullName.EndsWith('.class')) { continue }
            $s=$e.Open();$ms=[IO.MemoryStream]::new()
            try { $s.CopyTo($ms);$b=$ms.ToArray() } finally { $s.Dispose();$ms.Dispose() }
            $members+=@{entry=$e.FullName;bytes=$b.Length;sha256=[Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($b)).ToLowerInvariant()}
        }
        $donors+=@{path=$p;sha256=$pin.sha256;class_entries=$members;duplicate_entries=@();multi_release_entries=@();role='tool-only; no target classes on this classpath'}
    } finally { $z.Dispose() }
}
$allEntries=@($donors | ForEach-Object { $_.class_entries } | Where-Object { $_.entry -ne 'module-info.class' } | ForEach-Object { $_.entry })
if(@($allEntries | Group-Object -CaseSensitive | Where-Object Count -gt 1).Count) { throw 'Ambiguous tool donor owner' }
Save-Json @{ordered_classpath=$deps;donors=$donors;class_owner_conflicts=@();module_descriptor_policy='Root module-info.class metadata is retained and hashed but is not a loadable owner on this explicit classpath. No module-path or multi-release resolution is used.';no_client_target_implementation_supplied=$true} (Join-Path $script:Own 'evidence/tool-dependency-entries.json')
$toolOut=Join-Path $build 'frame-tool-classes';New-Item -ItemType Directory -Path $toolOut | Out-Null
$pruner=Join-Path $script:Root 'fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java'
$audit=Join-Path $script:Own 'AuditFrameBytes.java'
$null=Pin-Input $pruner 'unchanged candidate-only pruner before actual invocation'
$null=Pin-Input $audit 'independent framing audit source before compilation'
$r=Invoke-Proof '06-frame-tools-compile' (Join-Path $j21 'bin/javac.exe') @('-proc:none','-implicit:none','-encoding','UTF-8','-g:none','-sourcepath',(Join-Path $build 'empty-path'),'-classpath',($deps -join ';'),'-d',$toolOut,$pruner,$audit) 'unchanged pruner plus independent byte audit tool compilation'
$archive=Save-CheckedArchive $toolOut (Join-Path $script:Own 'evidence/frame-tool-classes.zip')
Save-Json $archive (Join-Path $script:Own 'evidence/frame-tool-emitted-inventory.json')
if($r.numeric_exit -ne 0) { throw 'Frame tool compilation failed' }
$cp=(@($toolOut)+@($deps)) -join ';'
$snapshot=Join-Path $build 'frame-input.tsv'
$r=Invoke-Proof '07-frame-input-snapshot' (Join-Path $j21 'bin/java.exe') @('-cp',$cp,'PruneDeadFrameLocals','--snapshot','--input',$inputDir,'--report',$snapshot) 'native candidate-only input SHA snapshot'
if($r.numeric_exit -ne 0) { throw 'Frame snapshot failed' }
Copy-Item $snapshot (Join-Path $script:Own 'evidence/frame-input.tsv')
$null=Pin-Input $snapshot 'native exact candidate input snapshot before pruning'
$pruned=Join-Path $build 'h1-pruned-classes'
$nativeReport=Join-Path $build 'h1-native-prune-report.json'
$r=Invoke-Proof '08-native-candidate-prune' (Join-Path $j21 'bin/java.exe') @('-cp',$cp,'PruneDeadFrameLocals','--input',$inputDir,'--expect-input',$snapshot,'--source',$pruner,'--encoding','compact','--output',$pruned,'--report',$nativeReport) 'native candidate-only compact liveness adaptation; no original input'
if(Test-Path $nativeReport) { Copy-Item $nativeReport (Join-Path $script:Own 'evidence/h1-native-prune-report.json') }
if($r.numeric_exit -ne 0) { throw 'Native pruning rejected; preserve failure, no strict acceptance' }
$archive=Save-CheckedArchive $pruned (Join-Path $script:Own 'evidence/h1-entire-adapted-output.zip')
Save-Json $archive (Join-Path $script:Own 'evidence/h1-adapted-emitted-inventory.json')
$entry='com/lunarclient/apollo/client/version/MinecraftVersion.class'
$r=Invoke-Proof '09-independent-byte-preservation' (Join-Path $j21 'bin/java.exe') @('-cp',$toolOut,'AuditFrameBytes',(Join-Path $inputDir $entry),(Join-Path $pruned $entry),(Join-Path $script:Own 'evidence/h1-independent-byte-audit.json')) 'independent static CP/instruction/nonframe/method NOOP byte audit'
if($r.numeric_exit -ne 0) { throw 'Independent byte preservation audit failed' }
$strictTools=Join-Path $build 'strict-verifier-tool-classes'
$r=Invoke-Proof '10-adapted-original-full-strict' (Join-Path $j21 'bin/java.exe') @('-cp',$strictTools,'RecoveredClassVerifier','--original',(Join-Path $script:Root 'lunar-original.jar'),'--recompiled',$pruned,'--output',(Join-Path $script:Own 'evidence/h1-adapted-full-strict.json')) 'full original/adapted selected scope unchanged strict gate'
$r | ConvertTo-Json -Depth 10
if($r.numeric_exit -ne 0) { throw 'Adapted scope remains unaccepted' }
$r=Invoke-Proof '11-before-after-preservation-full-strict' (Join-Path $j21 'bin/java.exe') @('-cp',$strictTools,'RecoveredClassVerifier','--original',$inputDir,'--recompiled',$pruned,'--output',(Join-Path $script:Own 'evidence/h1-preservation-full-strict.json')) 'unchanged strict before/after difference isolation; expected exit1'
if($r.numeric_exit -ne 1) { throw 'Unexpected before/after strict exit' }
$final=Get-Content -Raw (Join-Path $script:Own 'evidence/h1-adapted-full-strict.json') | ConvertFrom-Json -AsHashtable
$native=Get-Content -Raw (Join-Path $script:Own 'evidence/h1-native-prune-report.json') | ConvertFrom-Json -AsHashtable
$auditResult=Get-Content -Raw (Join-Path $script:Own 'evidence/h1-independent-byte-audit.json') | ConvertFrom-Json -AsHashtable
Save-Json @{status='MEASURED_COMPLETE_ADAPTED_MATCH_PENDING_COORDINATOR_REVIEW';selected=$final.selected;matched=$final.matched;mismatched=$final.mismatched;unresolved=$final.unresolved;errors=$final.errors;pruned_classes=$native.classes.Count;changed_frames=$native.classes[0].changed_frames;pruned_slots=$native.classes[0].pruned_slots;native_report_methods=$native.classes[0].methods.Count;independent_byte_audit=$auditResult.status;unchanged_methods=$auditResult.unchanged_methods;changed_methods=$auditResult.changed_methods} (Join-Path $script:Own 'evidence/measurement-summary.json')
Get-Content -Raw (Join-Path $script:Own 'evidence/measurement-summary.json')
