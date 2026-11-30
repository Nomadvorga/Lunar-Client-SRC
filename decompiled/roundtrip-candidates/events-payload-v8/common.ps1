$ErrorActionPreference='Stop'
$root=[IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../..'))
$scope=$PSScriptRoot
$evidence=Join-Path $scope 'evidence'
$build=Join-Path $root 'fabric-mod/build/events-payload-v8-proof'
$jar=Join-Path $root 'lunar-original.jar'
$jdk='C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot'
$java=Join-Path $jdk 'bin/java.exe'
$javac=Join-Path $jdk 'bin/javac.exe'
$lombok=Join-Path $root 'decompiled/roundtrip-candidates/events/dependencies/lombok-1.18.30.jar'
$asm=@('asm-9.8.jar','asm-tree-9.8.jar','asm-commons-9.8.jar'|ForEach-Object{Join-Path $root "decompiled/roundtrip-candidates/events-v3/dependencies/$_"})
$asm+=Join-Path $root 'decompiled/roundtrip-candidates/events-dependency-v5/dependencies/asm-analysis-9.8.jar'
$tools=Join-Path $build 'tools'
$toolcp=(@($tools)+$asm)-join ';'
function Hash([string]$p){(Get-FileHash -LiteralPath $p -Algorithm SHA256).Hash.ToLowerInvariant()}
function Rel([string]$p){if($p.StartsWith($root,[StringComparison]::OrdinalIgnoreCase)){[IO.Path]::GetRelativePath($root,$p).Replace('\','/')}else{$p.Replace('\','/')}}
function Save([string]$p,$value){$value|ConvertTo-Json -Depth 100|Set-Content -LiteralPath $p -Encoding utf8NoBOM}
function Pin([string]$name,[string[]]$paths,[string]$role='before-inspection-and-use'){
 Save (Join-Path $evidence "$name.json") @($paths|Sort-Object -Unique|ForEach-Object{@{path=Rel $_;resolvedPath=(Resolve-Path -LiteralPath $_).Path;role=$role;observedAtUtc=[DateTimeOffset]::UtcNow.ToString('o');sha256=Hash $_}})
}
function Run([string]$name,[string]$exe,[string[]]$argv){
 $b=Join-Path $evidence $name
 if(Test-Path "$b-command.json"){throw "Existing command: $name"}
 Save "$b-command.json" @{executable=Rel $exe;executableSha256=Hash $exe;arguments=@($argv);workingDirectory=Rel $root;startedUtc=[DateTimeOffset]::UtcNow.ToString('o')}
 $si=[Diagnostics.ProcessStartInfo]::new();$si.FileName=$exe;$si.WorkingDirectory=$root;$si.UseShellExecute=$false;$si.RedirectStandardOutput=$true;$si.RedirectStandardError=$true
 foreach($a in $argv){[void]$si.ArgumentList.Add($a)}
 $p=[Diagnostics.Process]::new();$p.StartInfo=$si;[void]$p.Start();$so=$p.StandardOutput.ReadToEndAsync();$se=$p.StandardError.ReadToEndAsync();$p.WaitForExit()
 [IO.File]::WriteAllText("$b-stdout.log",$so.GetAwaiter().GetResult(),[Text.UTF8Encoding]::new($false));[IO.File]::WriteAllText("$b-stderr.log",$se.GetAwaiter().GetResult(),[Text.UTF8Encoding]::new($false))
 Save "$b-result.json" @{exitCode=$p.ExitCode;finishedUtc=[DateTimeOffset]::UtcNow.ToString('o');stdoutSha256=Hash "$b-stdout.log";stderrSha256=Hash "$b-stderr.log"}
 Write-Host "$name exit=$($p.ExitCode)";return $p.ExitCode
}
function Archive([string]$dir,[string]$destination){
 if(Test-Path $destination){throw "Archive already exists $destination"}
 $files=@(Get-ChildItem -LiteralPath $dir -Recurse -File|Sort-Object FullName)
 $z=[IO.Compression.ZipFile]::Open($destination,'Create');try{foreach($f in $files){[void][IO.Compression.ZipFileExtensions]::CreateEntryFromFile($z,$f.FullName,[IO.Path]::GetRelativePath($dir,$f.FullName).Replace('\','/'),'Optimal')}}finally{$z.Dispose()}
 $z=[IO.Compression.ZipFile]::OpenRead($destination);$rows=@();try{if($z.Entries.Count -ne $files.Count){throw 'Archive count'};foreach($e in $z.Entries){$s=$e.Open();try{$h=(Get-FileHash -InputStream $s -Algorithm SHA256).Hash.ToLowerInvariant()}finally{$s.Dispose()};if($h -ne (Hash (Join-Path $dir $e.FullName))){throw 'Archive bytes'};$rows+=@{entry=$e.FullName;sha256=$h;bytes=$e.Length}}}finally{$z.Dispose()}
 Save "$destination.entries.json" @{archive=Rel $destination;sha256=Hash $destination;entries=$rows;completeReadback=$true}
}
function Compare-All([string]$stage,[string]$dir){
 Archive $dir (Join-Path $evidence "$stage-classes.zip")
 $code=Run "$stage-strict" $java @('-Xmx768m','-cp',$tools,'RecoveredClassVerifier','--original',$jar,'--recompiled',$dir,'--output',(Join-Path $evidence "$stage-strict-full.json"))
 if($code -gt 1){throw 'Oracle fatal error'}
}
