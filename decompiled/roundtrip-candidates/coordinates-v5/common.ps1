$ErrorActionPreference='Stop'
$root=[IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../..'))
Set-Location $root
$scope='decompiled/roundtrip-candidates/coordinates-v5'
$build='fabric-mod/build/coordinates-v5-recovery'
$evidence="$scope/evidence"
$prefix='com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR/'
$biome='CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
$generic='OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'
$member='CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
$tools='fabric-mod/tools/deobfuscation'
$jdk='C:/Program Files/Eclipse Adoptium'
$j21="$jdk/jdk-21.0.11.10-hotspot/bin/java.exe"
$jc21="$jdk/jdk-21.0.11.10-hotspot/bin/javac.exe"
$jp21="$jdk/jdk-21.0.11.10-hotspot/bin/javap.exe"
$j17="$jdk/jdk-17.0.19.10-hotspot/bin/java.exe"
$jc17="$jdk/jdk-17.0.19.10-hotspot/bin/javac.exe"
$asm=@('asm-9.8.jar','asm-commons-9.8.jar','asm-tree-9.8.jar')|ForEach-Object {"decompiled/roundtrip-candidates/fps-v2/alias-experiment/dependencies/$_"}
$asm+='decompiled/roundtrip-candidates/verified-source-bundle-v4/dependencies/asm-analysis-9.8.jar'
$manifest=Get-Content -Raw "$tools/roundtrip-batches/coordinates-v3.json"|ConvertFrom-Json
$realDeps=@($manifest.classpath|Where-Object {$_ -ne 'lunar-original.jar'})
function Abs([string]$p){if([IO.Path]::IsPathRooted($p)){return [IO.Path]::GetFullPath($p)};[IO.Path]::GetFullPath((Join-Path $root $p))}
function Hash([string]$p){(Get-FileHash -LiteralPath (Abs $p) -Algorithm SHA256).Hash.ToLowerInvariant()}
function Record([string]$p){$a=Abs $p;$label=if($a.StartsWith($root,[StringComparison]::OrdinalIgnoreCase)){$a.Substring($root.Length+1).Replace('\','/')}else{$a.Replace('\','/')};[ordered]@{path=$label;sha256=(Hash $p);bytes=(Get-Item -LiteralPath $a).Length}}
function Json([string]$p,$v){[IO.Directory]::CreateDirectory((Split-Path (Abs $p)))|Out-Null;[IO.File]::WriteAllText((Abs $p),($v|ConvertTo-Json -Depth 100)+"`n",[Text.UTF8Encoding]::new($false))}
function Text([string]$p,[string]$v){[IO.Directory]::CreateDirectory((Split-Path (Abs $p)))|Out-Null;[IO.File]::WriteAllText((Abs $p),$v,[Text.UTF8Encoding]::new($false))}
function Fresh([string]$p){if(Test-Path -LiteralPath (Abs $p)){throw "Fresh path required: $p"};[IO.Directory]::CreateDirectory((Abs $p))|Out-Null}
function Run([string]$dir,[string]$id,[string]$exe,[string[]]$parameters,[string[]]$pins=@(),[int[]]$allowed=@(0)){
    [IO.Directory]::CreateDirectory((Abs $dir))|Out-Null
    if(Test-Path "$dir/$id-command.json"){throw "Existing invocation, inspect rather than replay: $id"}
    $inputs=@($pins|Select-Object -Unique|ForEach-Object {Record $_})
    Json "$dir/$id-command.json" ([ordered]@{workingDirectory=$root;executable=(Record $exe);arguments=$parameters;inputs=$inputs;targetClassesExecuted=$false})
    $psi=[Diagnostics.ProcessStartInfo]::new();$psi.FileName=(Abs $exe);$psi.WorkingDirectory=$root;$psi.UseShellExecute=$false;$psi.RedirectStandardOutput=$true;$psi.RedirectStandardError=$true
    foreach($a in $parameters){$psi.ArgumentList.Add($a)}
    $process=[Diagnostics.Process]::new();$process.StartInfo=$psi;$watch=[Diagnostics.Stopwatch]::StartNew()
    if(-not $process.Start()){throw 'Process start failure'}
    $stdout=$process.StandardOutput.ReadToEndAsync();$stderr=$process.StandardError.ReadToEndAsync()
    if(-not $process.WaitForExit(240000)){$process.Kill($true);$process.WaitForExit();throw 'Timeout; inspect partial state'}
    Text "$dir/$id-stdout.log" $stdout.GetAwaiter().GetResult();Text "$dir/$id-stderr.log" $stderr.GetAwaiter().GetResult();$watch.Stop()
    $exit=$process.ExitCode
    Json "$dir/$id-result.json" ([ordered]@{exit=$exit;milliseconds=$watch.ElapsedMilliseconds;stdout=(Record "$dir/$id-stdout.log");stderr=(Record "$dir/$id-stderr.log")})
    foreach($pin in $inputs){if((Hash $pin.path) -cne $pin.sha256){throw "Input changed: $($pin.path)"}}
    Write-Host "$id exit=$exit"
    if($exit -notin $allowed){throw "Command failed: $id; logs retained"};return $exit
}
$asmcp=(@($asm|ForEach-Object {Abs $_}) -join [IO.Path]::PathSeparator)
$toolcp=(Abs "$build/tool-classes")+[IO.Path]::PathSeparator+$asmcp
function Compare-Stage([string]$trial,[string]$stage,[string]$classes){
    $dir="$evidence/$trial";$bd="$build/$trial";$selected=@(Get-ChildItem -LiteralPath (Abs $classes) -Recurse -File -Filter '*.class')
    if(-not $selected.Count){throw 'Empty strict selection'}
    $reportPath="$dir/$stage-strict-full.json"
    [void](Run $dir "$stage-strict" $j21 @('-Xmx768m','-classpath',(Abs "$build/tool-classes"),'RecoveredClassVerifier','--original',(Abs 'lunar-original.jar'),'--recompiled',(Abs $classes),'--output',(Abs $reportPath)) (@('lunar-original.jar',"$tools/RecoveredClassVerifier.java")+@($selected.FullName)) @(0,1))
    $report=Get-Content -Raw $reportPath|ConvertFrom-Json
    if($report.selected -ne $selected.Count){throw 'Strict report omits emitted classes'}
    [void](Run $dir "$stage-full-facts" $j21 @('-Xmx768m','-classpath',(Abs "$build/tool-classes"),'CandidateFactsV5',(Abs 'lunar-original.jar'),(Abs $classes),(Abs "$dir/$stage-full-facts.json")) (@('lunar-original.jar')+@($selected.FullName)))
    $facts=Get-Content -Raw "$dir/$stage-full-facts.json"|ConvertFrom-Json
    $summary=[ordered]@{stage=$stage;classes=$classes;selected=$report.selected;matched=$report.matched;mismatched=$report.mismatched;unresolved=$report.unresolved;originalMissing=$report.original_missing;allEmittedSelected=$true;facts=@($facts.results|ForEach-Object {[ordered]@{entry=$_.entry;status=$_.status;equalFacts=$_.equalFactCount;differentFacts=$_.allDifferenceCount;error=$_.error}})}
    Json "$dir/$stage-summary.json" $summary
    return $summary
}
