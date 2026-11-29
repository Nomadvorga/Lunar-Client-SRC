param([ValidatePattern('^[a-zA-Z0-9_-]+$')][string]$Run='proof-01')
$ErrorActionPreference='Stop'
$root=(Resolve-Path (Join-Path $PSScriptRoot '../../..')).Path
$ev=Join-Path $PSScriptRoot "evidence/$Run"
$out=Join-Path $ev 'source-analysis'
if(Test-Path $out){throw 'Source analysis already exists; no replay.'}
New-Item -ItemType Directory -Path $out,(Join-Path $out 'classes')|Out-Null
$javac='C:\Program Files\Eclipse Adoptium\jdk-17.0.19.10-hotspot\bin\javac.exe'
$java21='C:\Program Files\Eclipse Adoptium\jdk-21.0.11.10-hotspot\bin\java.exe'
function Hash($p){(Get-FileHash -LiteralPath $p).Hash.ToLowerInvariant()}
function Save($p,$v){$v|ConvertTo-Json -Depth 100|Set-Content -LiteralPath $p -Encoding utf8NoBOM}
function Call($name,$exe,[string[]]$arguments){
    $base=Join-Path $out $name
    Save "$base-command.json" ([ordered]@{executable=$exe;executableSha256=(Hash $exe);arguments=$arguments;workingDirectory=$root})
    $s=[Diagnostics.ProcessStartInfo]::new();$s.FileName=$exe;$s.WorkingDirectory=$root;$s.UseShellExecute=$false;$s.RedirectStandardOutput=$true;$s.RedirectStandardError=$true
    foreach($a in $arguments){[void]$s.ArgumentList.Add($a)}
    $p=[Diagnostics.Process]::new();$p.StartInfo=$s;[void]$p.Start();$a=$p.StandardOutput.ReadToEndAsync();$b=$p.StandardError.ReadToEndAsync();$p.WaitForExit()
    [IO.File]::WriteAllText("$base-stdout.log",$a.GetAwaiter().GetResult(),[Text.UTF8Encoding]::new($false));[IO.File]::WriteAllText("$base-stderr.log",$b.GetAwaiter().GetResult(),[Text.UTF8Encoding]::new($false))
    Save "$base-result.json" ([ordered]@{exitCode=$p.ExitCode;stdoutSha256=(Hash "$base-stdout.log");stderrSha256=(Hash "$base-stderr.log")})
    if($p.ExitCode -ne 0){throw "$name failed"}
}
$source=Join-Path $PSScriptRoot 'tools/SourceInventory.java'
$classes=Join-Path $out 'classes'
$existingTools=Join-Path $ev 'tool-classes'
Call 'build-parser' $javac @('-J-Xmx768m','--release','17','-proc:none','-implicit:none','-cp',$existingTools,'-d',$classes,$source)
$pkg='com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO'
foreach($name in @('CRRRHIIOROHIIOHRHHHRHOHIHCROHC','ICOIIRIRRICCHHCCHRIHCHIROCOOHO')){
    $before=Join-Path $PSScriptRoot "evidence/baseline-sources/$pkg/$name.java"
    $after=Join-Path $PSScriptRoot "sources/$pkg/$name.java"
    Call $name $java21 @('-Xmx768m','-cp',"$classes;$existingTools",'SourceInventory',$before,$after,(Join-Path $out "$name-declarations.json"))
}
$inputs=@($source)+@(Get-ChildItem (Join-Path $PSScriptRoot 'sources') -Recurse -Filter '*.java' -File|ForEach-Object FullName)
Save (Join-Path $out 'inputs.json') @($inputs|ForEach-Object{[ordered]@{path=$_;sha256=(Hash $_)}})
Save (Join-Path $out 'parser-class-hashes.json') @(Get-ChildItem $classes -Recurse -File|ForEach-Object{[ordered]@{path=$_.FullName;sha256=(Hash $_.FullName)}})
Write-Output 'Both baseline/repaired declaration inventories are identical; parsed only, no target generation.'
