$ErrorActionPreference='Stop'
$root=[IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../..'))
$scope=$PSScriptRoot
$evidence=Join-Path $scope 'evidence'
$build=Join-Path $root 'fabric-mod/build/events-payload-v7-proof'
$jar=Join-Path $root 'lunar-original.jar'
$jdk='C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot'
$java=Join-Path $jdk 'bin/java.exe'
$javac=Join-Path $jdk 'bin/javac.exe'
$javap=Join-Path $jdk 'bin/javap.exe'
$old=Join-Path $root 'decompiled/roundtrip-candidates/events-payload-v6'
$event='com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO'
$payload="$event/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC"
$lombok=Join-Path $root 'decompiled/roundtrip-candidates/events/dependencies/lombok-1.18.30.jar'
$asm=@('asm-9.8.jar','asm-tree-9.8.jar','asm-commons-9.8.jar'|ForEach-Object{Join-Path $root "decompiled/roundtrip-candidates/events-v3/dependencies/$_"})
$tools=Join-Path $build 'tools'
$toolcp=(@($tools)+$asm)-join ';'
function Hash([string]$p){(Get-FileHash -LiteralPath $p -Algorithm SHA256).Hash.ToLowerInvariant()}
function Rel([string]$p){if($p.StartsWith($root,[StringComparison]::OrdinalIgnoreCase)){[IO.Path]::GetRelativePath($root,$p).Replace('\','/')}else{$p.Replace('\','/')}}
function Save([string]$p,$v){$v|ConvertTo-Json -Depth 100|Set-Content -LiteralPath $p -Encoding utf8NoBOM}
function Run([string]$Name,[string]$Exe,[string[]]$ArgList){
 $base=Join-Path $evidence $Name
 if(Test-Path "$base-command.json"){throw "Existing invocation $Name"}
 Save "$base-command.json" @{executable=Rel $Exe;sha256=Hash $Exe;arguments=$ArgList;workingDirectory=Rel $root;startedUtc=[DateTimeOffset]::UtcNow.ToString('o')}
 $pi=[Diagnostics.ProcessStartInfo]::new();$pi.FileName=$Exe;$pi.WorkingDirectory=$root;$pi.UseShellExecute=$false;$pi.RedirectStandardOutput=$true;$pi.RedirectStandardError=$true
 foreach($a in $ArgList){[void]$pi.ArgumentList.Add($a)}
 $p=[Diagnostics.Process]::new();$p.StartInfo=$pi;[void]$p.Start();$out=$p.StandardOutput.ReadToEndAsync();$err=$p.StandardError.ReadToEndAsync();$p.WaitForExit()
 [IO.File]::WriteAllText("$base-stdout.log",$out.GetAwaiter().GetResult(),[Text.UTF8Encoding]::new($false));[IO.File]::WriteAllText("$base-stderr.log",$err.GetAwaiter().GetResult(),[Text.UTF8Encoding]::new($false))
 Save "$base-result.json" @{exitCode=$p.ExitCode;finishedUtc=[DateTimeOffset]::UtcNow.ToString('o');stdoutSha256=Hash "$base-stdout.log";stderrSha256=Hash "$base-stderr.log"}
 Write-Host "$Name exit=$($p.ExitCode)";return $p.ExitCode
}
function Archive([string]$dir,[string]$destination){
 if(Test-Path $destination){throw 'Archive already exists'}
 $items=@(Get-ChildItem -LiteralPath $dir -Recurse -File|Sort-Object FullName)
 $z=[IO.Compression.ZipFile]::Open($destination,'Create');try{foreach($f in $items){[void][IO.Compression.ZipFileExtensions]::CreateEntryFromFile($z,$f.FullName,[IO.Path]::GetRelativePath($dir,$f.FullName).Replace('\','/'),'Optimal')}}finally{$z.Dispose()}
 $z=[IO.Compression.ZipFile]::OpenRead($destination);try{if($z.Entries.Count -ne $items.Count){throw 'ZIP count'};$rows=@();foreach($e in $z.Entries){$s=$e.Open();try{$h=(Get-FileHash -InputStream $s -Algorithm SHA256).Hash.ToLowerInvariant()}finally{$s.Dispose()};$f=Join-Path $dir $e.FullName;if((Hash $f) -ne $h){throw 'ZIP readback'};$rows+=@{entry=$e.FullName;sha256=$h;bytes=$e.Length}}}finally{$z.Dispose()}
 Save "$destination.entries.json" @{archive=Rel $destination;sha256=Hash $destination;entries=$rows;completeReadback=$true}
}
