$ErrorActionPreference='Stop'
$workspace=[IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../..'))
$scope=Join-Path $workspace 'decompiled/roundtrip-candidates/render-input-v4'
$build=Join-Path $workspace 'fabric-mod/build/deobfuscation/roundtrip-agent-render-input-v4'
$evidence=Join-Path $scope 'evidence'
$java='C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe'
$javac='C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javac.exe'
function Abs([string]$p){if([IO.Path]::IsPathRooted($p)){$p}else{Join-Path $workspace $p}}
function Hash([string]$p){(Get-FileHash -LiteralPath (Abs $p) -Algorithm SHA256).Hash.ToLowerInvariant()}
function Rel([string]$p){[IO.Path]::GetRelativePath($workspace,(Abs $p)).Replace('\','/')}
function Record([string]$p){@{path=(Rel $p);sha256=(Hash $p);bytes=(Get-Item -LiteralPath (Abs $p)).Length}}
function SaveJson([string]$p,$v){[IO.File]::WriteAllText((Abs $p),($v | ConvertTo-Json -Depth 90),[Text.UTF8Encoding]::new($false))}
function Stage([string]$id,[string]$exe,[string[]]$arguments,[string[]]$inputs,[int[]]$allowed=@(0)){
 $command=Join-Path $evidence "$id-command.json"; $receipt=Join-Path $evidence "$id-result.json"
 if(Test-Path -LiteralPath $receipt){
  $old=Get-Content -LiteralPath $command -Raw | ConvertFrom-Json
  if(($old.arguments | ConvertTo-Json -Compress) -cne ($arguments | ConvertTo-Json -Compress)){throw "Completed command drift $id"}
  foreach($i in $old.inputs){if((Hash $i.path) -ne $i.sha256){throw "Completed input drift $($i.path)"}}
  $r=Get-Content -LiteralPath $receipt -Raw | ConvertFrom-Json
  if($r.exitCode -notin $allowed){throw "Completed failed stage $id"}
  Write-Host "$id retained, no replay"; return [int]$r.exitCode
 }
 if(Test-Path -LiteralPath $command){throw "Interrupted stage ${id}: inspect saved output; never automatically replay"}
 $records=@($inputs | Sort-Object -Unique | ForEach-Object {Record $_})
 SaveJson $command @{workingDirectory=$workspace;executable=$exe;executableSha256=(Hash $exe);arguments=@($arguments);inputs=$records}
 $psi=[Diagnostics.ProcessStartInfo]::new();$psi.FileName=$exe;$psi.WorkingDirectory=$workspace;$psi.UseShellExecute=$false;$psi.RedirectStandardOutput=$true;$psi.RedirectStandardError=$true
 foreach($arg in $arguments){$psi.ArgumentList.Add($arg)}
 $p=[Diagnostics.Process]::new();$p.StartInfo=$psi;$watch=[Diagnostics.Stopwatch]::StartNew()
 if(-not $p.Start()){throw "Could not start $id"}
 $stdout=$p.StandardOutput.ReadToEndAsync();$stderr=$p.StandardError.ReadToEndAsync()
 if(-not $p.WaitForExit(120000)){$p.Kill($true);$p.WaitForExit();throw "Stage timeout $id"}
 [IO.File]::WriteAllText((Join-Path $evidence "$id-stdout.log"),$stdout.GetAwaiter().GetResult(),[Text.UTF8Encoding]::new($false))
 [IO.File]::WriteAllText((Join-Path $evidence "$id-stderr.log"),$stderr.GetAwaiter().GetResult(),[Text.UTF8Encoding]::new($false));$watch.Stop()
 SaveJson $receipt @{exitCode=$p.ExitCode;elapsedMilliseconds=$watch.ElapsedMilliseconds;stdoutSha256=(Hash (Join-Path $evidence "$id-stdout.log"));stderrSha256=(Hash (Join-Path $evidence "$id-stderr.log"))}
 foreach($i in $records){if((Hash $i.path) -ne $i.sha256){throw "Input changed $($i.path)"}}
 Write-Host "$id exit $($p.ExitCode)"
 if($p.ExitCode -notin $allowed){throw "Stage failed $id; complete diagnostics retained"}
 return [int]$p.ExitCode
}
function Protect {
 $original=Join-Path $workspace 'lunar-original.jar'
 if((Hash $original) -ne '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'){throw 'Original drift'}
 foreach($r in (Get-Content -LiteralPath (Join-Path $evidence 'protected-before.json') -Raw | ConvertFrom-Json)){if((Hash $r.path) -ne $r.sha256){throw "Protected drift $($r.path)"}}
}
function SaveStrict([string]$full,[string]$dest,[string]$classes){
 $strict=Get-Content -LiteralPath $full -Raw | ConvertFrom-Json
 $generated=@(Get-ChildItem -LiteralPath $classes -Recurse -File -Filter '*.class')
 if($strict.selected -ne $generated.Count -or $generated.Count -eq 0){throw 'Strict coverage differs from every emitted class'}
 if(@($strict.original_only).Count -ne $strict.original_only_count){throw 'Original-only count differs'}
 $strict.PSObject.Properties.Remove('original_only')
 $strict | Add-Member -NotePropertyName fullReport -NotePropertyValue (Record $full)
 SaveJson $dest $strict
}
