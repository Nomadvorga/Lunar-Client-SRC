$ErrorActionPreference='Stop'
$workspace=[IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../..'))
$scope=Join-Path $workspace 'decompiled/roundtrip-candidates/render-input-v5'
$build=Join-Path $workspace 'fabric-mod/build/render-input-v5-recovery'
$evidence=Join-Path $scope 'evidence'
$old=Join-Path $workspace 'decompiled/roundtrip-candidates/render-input-v4'
$oldBuild=Join-Path $workspace 'fabric-mod/build/deobfuscation/roundtrip-agent-render-input-v4'
$java='C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe'
$javac='C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javac.exe'
$gui='com/moonsworth/lunar/client/COCIOCRRHIIRIROIHICIROOIIHCHIR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO'
$base=$gui+'/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
$composite=$gui+'/HRIIORRRCCIIHRRIOHOHHIHROCIOHI'
$oracle='fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'
$prune='fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java'
$namespace='fabric-mod/tools/deobfuscation/CompilationNamespaceView.java'
$restorer='fabric-mod/tools/deobfuscation/RestoreSyntheticMethodNames.java'
$facts='decompiled/roundtrip-candidates/fps-v3/tools/PipelineFacts.java'
$provenance='decompiled/roundtrip-candidates/fps-v3/tools/MethodNameProvenance.java'
$deps=@('decompiled/roundtrip-candidates/compiler-namespace-view/dependencies/asm-9.8.jar','decompiled/roundtrip-candidates/compiler-namespace-view/dependencies/asm-commons-9.8.jar','decompiled/roundtrip-candidates/compiler-namespace-view/dependencies/asm-tree-9.8.jar','C:/Users/PC/.gradle/caches/modules-2/files-2.1/org.ow2.asm/asm-analysis/9.8/b9747a320844b6cb1eacd90d8ecfd260a16c01d3/asm-analysis-9.8.jar')
$targetDeps=@('decompiled/roundtrip-candidates/hud-editor-v3/dependencies/lombok-1.18.30.jar','decompiled/roundtrip-candidates/hud-editor-v3/dependencies/guava-33.3.1-jre.jar','decompiled/roundtrip-candidates/hud-editor-v3/dependencies/fastutil-8.5.15.jar')
$tools=Join-Path $build 'offline-tools'
function Abs([string]$p){if([IO.Path]::IsPathRooted($p)){$p}else{Join-Path $workspace $p}}
function Rel([string]$p){[IO.Path]::GetRelativePath($workspace,(Abs $p)).Replace('\','/')}
function Hash([string]$p){(Get-FileHash -LiteralPath (Abs $p) -Algorithm SHA256).Hash.ToLowerInvariant()}
function Record([string]$p){@{path=(Rel $p);sha256=(Hash $p);bytes=(Get-Item -LiteralPath (Abs $p)).Length}}
function SaveJson([string]$p,$v){[IO.File]::WriteAllText((Abs $p),($v | ConvertTo-Json -Depth 95),[Text.UTF8Encoding]::new($false))}
$cp=$tools+[IO.Path]::PathSeparator+(@($deps | ForEach-Object {Abs $_}) -join [IO.Path]::PathSeparator)
function Protect {
 foreach($r in (Get-Content -LiteralPath (Join-Path $evidence 'protected-before.json') -Raw | ConvertFrom-Json)){
  if((Hash $r.path) -cne $r.sha256){throw "Protected input changed: $($r.path)"}
 }
}
function Stage([string]$id,[string]$exe,[string[]]$arguments,[string[]]$inputs,[int[]]$allowed=@(0)){
 $command=Join-Path $evidence "$id-command.json";$result=Join-Path $evidence "$id-result.json"
 if((Test-Path -LiteralPath $command) -or (Test-Path -LiteralPath $result)){throw "Refuse replay or interrupted retry: $id"}
 $pins=@($inputs | Sort-Object -Unique | ForEach-Object {Record $_})
 SaveJson $command @{workingDirectory='repository root';executable=$exe;executableSha256=(Hash $exe);arguments=@($arguments);inputs=$pins}
 $psi=[Diagnostics.ProcessStartInfo]::new();$psi.FileName=$exe;$psi.WorkingDirectory=$workspace;$psi.UseShellExecute=$false;$psi.RedirectStandardOutput=$true;$psi.RedirectStandardError=$true
 foreach($arg in $arguments){$psi.ArgumentList.Add($arg)}
 $process=[Diagnostics.Process]::new();$process.StartInfo=$psi;$watch=[Diagnostics.Stopwatch]::StartNew()
 if(-not $process.Start()){throw "Could not start $id"}
 $stdout=$process.StandardOutput.ReadToEndAsync();$stderr=$process.StandardError.ReadToEndAsync()
 $timedOut=-not $process.WaitForExit(120000)
 if($timedOut){$process.Kill($true);$process.WaitForExit()}
 [IO.File]::WriteAllText((Join-Path $evidence "$id-stdout.log"),$stdout.GetAwaiter().GetResult(),[Text.UTF8Encoding]::new($false))
 [IO.File]::WriteAllText((Join-Path $evidence "$id-stderr.log"),$stderr.GetAwaiter().GetResult(),[Text.UTF8Encoding]::new($false));$watch.Stop()
 SaveJson $result @{exitCode=$process.ExitCode;timedOut=$timedOut;elapsedMilliseconds=$watch.ElapsedMilliseconds;stdoutSha256=(Hash (Join-Path $evidence "$id-stdout.log"));stderrSha256=(Hash (Join-Path $evidence "$id-stderr.log"))}
 foreach($pin in $pins){if((Hash $pin.path) -cne $pin.sha256){throw "Input drift: $($pin.path)"}}
 Write-Host "$id exit $($process.ExitCode)"
 if($timedOut -or $process.ExitCode -notin $allowed){throw "Failed stage: $id; retained diagnostics"}
 return [int]$process.ExitCode
}
function ClassFiles([string]$root){,@(Get-ChildItem -LiteralPath $root -File -Recurse -Filter '*.class' | Sort-Object FullName | ForEach-Object FullName)}
function CompareScope([string]$id,[string]$baseline,[string]$candidate){
 $inputs=if(Test-Path -LiteralPath $baseline -PathType Container){ClassFiles $baseline}else{@($baseline)}
 $generated=ClassFiles $candidate
 if($generated.Count -eq 0){throw 'Empty comparison forbidden'}
 $full=Join-Path $evidence "$id-strict-full.json"
 [void](Stage "$id-strict" $java @('-Xmx768m','-classpath',$tools,'RecoveredClassVerifier','--original',$baseline,'--recompiled',$candidate,'--output',$full) (@($oracle)+$inputs+$generated) @(0,1))
 $report=Get-Content -LiteralPath $full -Raw | ConvertFrom-Json
 if($report.selected -ne $generated.Count){throw 'Incomplete emitted-class coverage'}
 $report.PSObject.Properties.Remove('original_only')
 $report | Add-Member -NotePropertyName fullReport -NotePropertyValue (Record $full)
 SaveJson (Join-Path $evidence "$id-strict.json") $report
 [void](Stage "$id-facts" $java @('-Xmx768m','-classpath',$cp,'PipelineFacts',$baseline,$candidate,(Join-Path $evidence "$id-all-differences.json"),$id) (@($oracle,$facts,$restorer)+$inputs+$generated+$deps))
}
