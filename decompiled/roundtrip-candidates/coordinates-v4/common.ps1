$ErrorActionPreference='Stop'
$root=[IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../..'))
Set-Location $root
$scope='decompiled/roundtrip-candidates/coordinates-v4'
$build='fabric-mod/build/deobfuscation/roundtrip-agent-coordinates-v4'
$evidence="$scope/evidence"
$relative='com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR/CRRRHIIOROHIIOHRHHHRHOHIHCROHC.java'
$prefix=$relative.Substring(0,$relative.LastIndexOf('/')+1)
$owner=$relative.Substring(0,$relative.Length-5)
$seed="decompiled/roundtrip-candidates/coordinates-v3/sources/$relative"
$tools='fabric-mod/tools/deobfuscation'
$j21='C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe'
$jc21='C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/javac.exe'
$jp21='C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/javap.exe'
$j17='C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/java.exe'
$jc17='C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javac.exe'
$asm=@('asm-9.8.jar','asm-commons-9.8.jar','asm-tree-9.8.jar') | ForEach-Object {"decompiled/roundtrip-candidates/fps-v2/alias-experiment/dependencies/$_"}
$asm+=Join-Path $env:USERPROFILE '.gradle/caches/modules-2/files-2.1/org.ow2.asm/asm-analysis/9.8/b9747a320844b6cb1eacd90d8ecfd260a16c01d3/asm-analysis-9.8.jar'
function Abs([string]$p){if([IO.Path]::IsPathRooted($p)){return [IO.Path]::GetFullPath($p)};[IO.Path]::GetFullPath((Join-Path $root $p))}
function Hash([string]$p){(Get-FileHash -LiteralPath $p -Algorithm SHA256).Hash.ToLowerInvariant()}
function Record([string]$p){[ordered]@{path=$p.Replace('\','/');sha256=(Hash $p);bytes=(Get-Item -LiteralPath $p).Length}}
function Json([string]$p,$v){$parent=Split-Path (Abs $p);[IO.Directory]::CreateDirectory($parent)|Out-Null;[IO.File]::WriteAllText((Abs $p),($v | ConvertTo-Json -Depth 100)+[Environment]::NewLine,[Text.UTF8Encoding]::new($false))}
function Fresh([string]$p){if(Test-Path -LiteralPath $p){throw "Fresh path required: $p"};[IO.Directory]::CreateDirectory((Abs $p))|Out-Null}
function Write-SourceDiff([string]$before,[string]$after,[string]$oldName,[string]$newName,[string]$destination){
    $a=$before.Replace("`r`n","`n").TrimEnd("`n").Split("`n");$b=$after.Replace("`r`n","`n").TrimEnd("`n").Split("`n")
    $dp=[int[,]]::new($a.Length+1,$b.Length+1)
    for($i=$a.Length-1;$i -ge 0;$i--){for($j=$b.Length-1;$j -ge 0;$j--){if($a[$i] -ceq $b[$j]){$dp[$i,$j]=1+$dp[($i+1),($j+1)]}else{$dp[$i,$j]=[Math]::Max($dp[($i+1),$j],$dp[$i,($j+1)])}}}
    $lines=[Collections.Generic.List[string]]::new();$lines.Add("--- $oldName");$lines.Add("+++ $newName");$lines.Add("@@ -1,$($a.Length) +1,$($b.Length) @@")
    $i=0;$j=0
    while($i -lt $a.Length -or $j -lt $b.Length){
        if($i -lt $a.Length -and $j -lt $b.Length -and $a[$i] -ceq $b[$j]){$lines.Add(' '+$a[$i]);$i++;$j++}
        elseif($j -lt $b.Length -and ($i -eq $a.Length -or $dp[$i,($j+1)] -ge $dp[($i+1),$j])){$lines.Add('+'+$b[$j]);$j++}
        else{$lines.Add('-'+$a[$i]);$i++}
    }
    [IO.File]::WriteAllText((Abs $destination),($lines -join "`n")+"`n",[Text.UTF8Encoding]::new($false))
}
function Run([string]$dir,[string]$id,[string]$exe,[string[]]$parameters,[string[]]$inputs=@(),[int[]]$allowed=@(0)){
    [IO.Directory]::CreateDirectory((Abs $dir))|Out-Null
    if(Test-Path "$dir/$id-result.json"){throw "Completed command exists: $dir/$id"}
    $pins=@($inputs | Select-Object -Unique | ForEach-Object {Record $_})
    Json "$dir/$id-command.json" ([ordered]@{workingDirectory=$root;executable=(Record $exe);arguments=$parameters;inputs=$pins;targetClassesExecuted=$false})
    $psi=[Diagnostics.ProcessStartInfo]::new();$psi.FileName=(Abs $exe);$psi.WorkingDirectory=$root;$psi.UseShellExecute=$false
    $psi.RedirectStandardOutput=$true;$psi.RedirectStandardError=$true
    foreach($a in $parameters){$psi.ArgumentList.Add($a)}
    $p=[Diagnostics.Process]::new();$p.StartInfo=$psi;$watch=[Diagnostics.Stopwatch]::StartNew()
    if(-not $p.Start()){throw "Start failed $id"}
    $out=$p.StandardOutput.ReadToEndAsync();$err=$p.StandardError.ReadToEndAsync()
    if(-not $p.WaitForExit(240000)){$p.Kill($true);$p.WaitForExit();throw "Timeout $id; inspect partial state, do not retry blindly"}
    [IO.File]::WriteAllText((Abs "$dir/$id-stdout.log"),$out.GetAwaiter().GetResult())
    [IO.File]::WriteAllText((Abs "$dir/$id-stderr.log"),$err.GetAwaiter().GetResult())
    $watch.Stop();$exit=$p.ExitCode
    Json "$dir/$id-result.json" ([ordered]@{exit=$exit;milliseconds=$watch.ElapsedMilliseconds;stdout=(Record "$dir/$id-stdout.log");stderr=(Record "$dir/$id-stderr.log")})
    foreach($r in $pins){if((Hash $r.path) -cne $r.sha256){throw "Input drift: $($r.path)"}}
    Write-Host "$id exit=$exit"
    if($exit -notin $allowed){throw "Command failed $id; diagnostics retained"}
    return $exit
}
$asmcp=(@($asm | ForEach-Object {Abs $_}) -join [IO.Path]::PathSeparator)
$toolcp=(Abs "$build/tool-classes")+[IO.Path]::PathSeparator+$asmcp
$manifest=Get-Content -Raw "$tools/roundtrip-batches/coordinates-v3.json"|ConvertFrom-Json
$realDeps=@($manifest.classpath | Where-Object {$_ -ne 'lunar-original.jar'})
function Check-Protected {
    $records=Get-Content -Raw "$evidence/protected-before.json"|ConvertFrom-Json
    $checks=@($records | ForEach-Object {[ordered]@{path=$_.path;before=$_.sha256;after=(Hash $_.path);unchanged=($_.sha256 -ceq (Hash $_.path))}})
    if(@($checks|Where-Object {-not $_.unchanged}).Count){throw 'Protected input changed'}
    return $checks
}
function Compare-Stage([string]$trial,[string]$stage,[string]$classes){
    $dir="$evidence/$trial";$bd="$build/$trial";$selected=@(Get-ChildItem -LiteralPath $classes -Recurse -File -Filter '*.class')
    if($selected.Count -eq 0){throw 'Empty strict scope'}
    $full="$bd/$stage-strict-full.json"
    [void](Run $dir "$stage-strict" $j21 @('-Xmx768m','-classpath',(Abs "$build/tool-classes"),'RecoveredClassVerifier','--original',(Abs 'lunar-original.jar'),'--recompiled',(Abs $classes),'--output',(Abs $full)) (@("$tools/RecoveredClassVerifier.java",'lunar-original.jar')+@($selected.FullName)) @(0,1))
    $report=Get-Content -Raw $full|ConvertFrom-Json -AsHashtable
    if($report.selected -ne $selected.Count){throw 'Not all emitted classes compared'}
    if($report.original_only.Count -ne $report.original_only_count){throw 'Original-only count mismatch'}
    $report.Remove('original_only')|Out-Null;$report.original_only_name_list_omitted=$true;$report.fullReport=(Record $full)
    Json "$dir/$stage-strict.json" $report
    [void](Run $dir "$stage-all-facts" $j21 @('-Xmx768m','-classpath',(Abs "$build/tool-classes"),'FullStrictFacts',(Abs 'lunar-original.jar'),(Abs $classes),(Abs "$dir/$stage-full-facts.json"),"coordinates-v4/$trial/$stage") (@('lunar-original.jar')+@($selected.FullName)))
    $facts=Get-Content -Raw "$dir/$stage-full-facts.json"|ConvertFrom-Json
    $summary=[ordered]@{stage=$stage;classes=$classes;selected=$report.selected;matched=$report.matched;mismatched=$report.mismatched;unresolved=$report.unresolved;originalMissing=$report.original_missing;allGeneratedCompared=$true;facts=@($facts.results|ForEach-Object {[ordered]@{entry=$_.entry;originalSha256=$_.originalSha256;candidateSha256=$_.recompiledSha256;equalFacts=$_.equalFactCount;differentFacts=$_.allDifferenceCount}})}
    Json "$dir/$stage-summary.json" $summary
    return $summary
}
