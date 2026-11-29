$ErrorActionPreference='Stop'
Set-StrictMode -Version Latest
$root=(Resolve-Path "$PSScriptRoot/../../..").Path
$scope=$PSScriptRoot
$evidence=Join-Path $scope 'evidence'
$build=Join-Path $root 'fabric-mod/build/resource-render-v6-recovery'
$jdk='C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot'
$java="$jdk/bin/java.exe"
$javac="$jdk/bin/javac.exe"
$javap="$jdk/bin/javap.exe"
$oracle='fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'
function Abs([string]$p) { if([IO.Path]::IsPathRooted($p)) {return $p}; return Join-Path $root $p }
function Rel([string]$p) {return [IO.Path]::GetRelativePath($root,(Abs $p)).Replace('\','/')}
function Hash([string]$p) {return (Get-FileHash (Abs $p) -Algorithm SHA256).Hash.ToLowerInvariant()}
function WriteJson([string]$p,$o) { $o|ConvertTo-Json -Depth 70|Set-Content (Abs $p) -Encoding utf8NoBOM }
function Pin([string[]]$paths) {
 $file=Join-Path $evidence 'protected-additional-before.json'
 $all=@(); if(Test-Path $file){$all=@(Get-Content $file -Raw|ConvertFrom-Json)}
 foreach($p in $paths){$r=Rel $p;if($r -notin @($all|ForEach-Object {$_.path})){$all+= [pscustomobject]@{path=$r;sha256=(Hash $p)}}}
 WriteJson $file $all
}
function InvokeMeasured([string]$id,[string]$exe,[string[]]$arguments,[string[]]$inputs,[int[]]$allowed=@(0)) {
 $result=Join-Path $evidence "$id-result.json"
 if((Test-Path $result) -or (Test-Path (Join-Path $evidence "$id-command.json"))){throw "Refuse replay or uncertain invocation $id"}
 $pins=@(foreach($p in $inputs){[ordered]@{path=(Rel $p);sha256=(Hash $p)}})
 $command=[ordered]@{id=$id;executable=$exe;executable_sha256=(Hash $exe);arguments=$arguments;working_directory=(Rel $root);inputs=$pins;start_utc=[DateTime]::UtcNow.ToString('o')}
 WriteJson (Join-Path $evidence "$id-command.json") $command
 $si=[Diagnostics.ProcessStartInfo]::new();$si.FileName=$exe;$si.WorkingDirectory=$root;$si.UseShellExecute=$false;$si.RedirectStandardOutput=$true;$si.RedirectStandardError=$true
 foreach($a in $arguments){$si.ArgumentList.Add($a)}
 $p=[Diagnostics.Process]::new();$p.StartInfo=$si
 [void]$p.Start();$out=$p.StandardOutput.ReadToEndAsync();$err=$p.StandardError.ReadToEndAsync();$p.WaitForExit()
 [IO.File]::WriteAllText((Join-Path $evidence "$id-stdout.log"),$out.GetAwaiter().GetResult())
 [IO.File]::WriteAllText((Join-Path $evidence "$id-stderr.log"),$err.GetAwaiter().GetResult())
 $exitCode=$p.ExitCode
 WriteJson $result ([ordered]@{id=$id;exit_code=$exitCode;end_utc=[DateTime]::UtcNow.ToString('o');command_sha256=(Hash (Join-Path $evidence "$id-command.json"));stdout_sha256=(Hash (Join-Path $evidence "$id-stdout.log"));stderr_sha256=(Hash (Join-Path $evidence "$id-stderr.log"))})
 Write-Output "$id exit=$exitCode"
 if($exitCode -notin $allowed){throw "$id unexpected exit $exitCode"}
}
function ClassInventory([string]$dir) {
 return @(Get-ChildItem (Abs $dir) -Recurse -Filter '*.class'|Sort-Object FullName|ForEach-Object {[ordered]@{entry=[IO.Path]::GetRelativePath((Abs $dir),$_.FullName).Replace('\','/');sha256=(Hash $_.FullName);bytes=$_.Length}})
}
