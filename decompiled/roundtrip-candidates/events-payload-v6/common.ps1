$ErrorActionPreference='Stop'
$root=[IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../..'))
$scope=$PSScriptRoot
$evidence=Join-Path $scope 'evidence'
$build=Join-Path $root 'fabric-mod/build/events-payload-v6-proof-01'
$jar=Join-Path $root 'lunar-original.jar'
$java='C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/java.exe'
$javac='C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javac.exe'
$javap='C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javap.exe'
$jdkroot='C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot'
$lombok=Join-Path $root 'decompiled/roundtrip-candidates/events/dependencies/lombok-1.18.30.jar'
$asm=@('asm-9.8.jar','asm-tree-9.8.jar','asm-commons-9.8.jar'|ForEach-Object { Join-Path $root "decompiled/roundtrip-candidates/events-v3/dependencies/$_" })
$tools=Join-Path $build 'tools'
$toolcp=(@($tools)+$asm)-join ';'
$event='com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO'
$payload="$event/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC"
$readable=Join-Path $root "decompiled/render-complete/readable/$payload"
function Hash([string]$p){(Get-FileHash -LiteralPath $p -Algorithm SHA256).Hash.ToLowerInvariant()}
function Rel([string]$p){[IO.Path]::GetRelativePath($root,$p).Replace('\','/')}
function Save([string]$p,$v){$v|ConvertTo-Json -Depth 100|Set-Content -LiteralPath $p -Encoding utf8NoBOM}
function Run([string]$Name,[string]$Exe,[string[]]$ArgList,[string]$WorkingDirectory=$build){
 $base=Join-Path $evidence $Name
 if(Test-Path "$base-command.json"){throw "Completed or uncertain invocation exists: $Name"}
 Save "$base-command.json" ([ordered]@{executable=$Exe;sha256=(Hash $Exe);arguments=$ArgList;workingDirectory=(Rel $WorkingDirectory);startedUtc=[DateTimeOffset]::UtcNow.ToString('o')})
 $pi=[Diagnostics.ProcessStartInfo]::new();$pi.FileName=$Exe;$pi.WorkingDirectory=$WorkingDirectory;$pi.UseShellExecute=$false;$pi.RedirectStandardOutput=$true;$pi.RedirectStandardError=$true
 foreach($a in $ArgList){[void]$pi.ArgumentList.Add($a)}
 $p=[Diagnostics.Process]::new();$p.StartInfo=$pi;[void]$p.Start()
 $stdout=$p.StandardOutput.ReadToEndAsync();$stderr=$p.StandardError.ReadToEndAsync();$p.WaitForExit()
 [IO.File]::WriteAllText("$base-stdout.log",$stdout.GetAwaiter().GetResult(),[Text.UTF8Encoding]::new($false));[IO.File]::WriteAllText("$base-stderr.log",$stderr.GetAwaiter().GetResult(),[Text.UTF8Encoding]::new($false))
 Save "$base-result.json" ([ordered]@{exitCode=$p.ExitCode;finishedUtc=[DateTimeOffset]::UtcNow.ToString('o');stdoutSha256=(Hash "$base-stdout.log");stderrSha256=(Hash "$base-stderr.log")})
 Write-Host "$Name exit=$($p.ExitCode)";return $p.ExitCode
}
function Compare-All([string]$Name,[string]$Dir){
 $files=@(Get-ChildItem -LiteralPath $Dir -Recurse -File -Filter '*.class'|Sort-Object FullName)
 $entries=@($files|ForEach-Object{[IO.Path]::GetRelativePath($Dir,$_.FullName).Replace('\','/')}|Sort-Object)
 Save (Join-Path $evidence "$Name-emitted.json") @($files|ForEach-Object{[ordered]@{entry=[IO.Path]::GetRelativePath($Dir,$_.FullName).Replace('\','/');sha256=(Hash $_.FullName);bytes=$_.Length}})
 if(!$files.Count){Save (Join-Path $evidence "$Name-comparison.json") @{status='NO_EMITTED_CLASSES';selected=0;compared=0};return}
 $full=Join-Path $build "$Name-strict-full.json"
 $exit=Run "$Name-strict" $java @('-Xmx768m','-cp',$tools,'RecoveredClassVerifier','--original',$jar,'--recompiled',$Dir,'--output',$full)
 if($exit -gt 1){throw 'Strict verifier infrastructure failure'}
 $report=Get-Content -LiteralPath $full -Raw|ConvertFrom-Json -AsHashtable
 if(($entries -join "`n") -ne ((@($report.results.entry)|Sort-Object)-join "`n")){throw 'Emitted/reported inventory differs'}
 $report.original_only_count=$report.original_only.Count;$report.Remove('original_only');$report.every_emitted_class_reported=$true
 Save (Join-Path $evidence "$Name-strict.json") $report
 if((Run "$Name-bytecode" $java @('-Xmx768m','-cp',$toolcp,'EventEvidence','evidence',$jar,$Dir,(Join-Path $evidence "$Name-bytecode.json"))) -ne 0){throw 'Evidence export failed'}
}
