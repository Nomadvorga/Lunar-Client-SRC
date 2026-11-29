param(
    [Parameter(Mandatory=$true)][ValidatePattern('^trial-0[2-5]-[a-z0-9-]+$')][string]$Name,
    [switch]$ExplicitOriginalArray,
    [switch]$RetainIntegerPrefix
)
$ErrorActionPreference='Stop'
$root=(Resolve-Path (Join-Path $PSScriptRoot '../../..')).Path
Set-Location $root
$scope='decompiled/roundtrip-candidates/coordinates-v3'
$build="fabric-mod/build/deobfuscation/roundtrip-agent-coordinates-v3/$Name"
$evidence="$scope/evidence/$Name"
$sourceRoot="$scope/adaptation/$Name/sources"
$relative='com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR/CRRRHIIOROHIIOHRHHHRHOHIHCROHC.java'
$seed="$scope/sources/$relative"
$source="$sourceRoot/$relative"
$oldScope='decompiled/roundtrip-candidates/fps-v2/alias-experiment'
$helper="$oldScope/tools/CompilationAlias.java"
$facts="$oldScope/tools/FullStrictFacts.java"
$spec="$oldScope/spec.properties"
$worker='fabric-mod/tools/deobfuscation/OriginalSourceCompiler.java'
$oracle='fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'
$j21='C:\Program Files\Eclipse Adoptium\jdk-21.0.11.10-hotspot\bin\java.exe'
$jc21='C:\Program Files\Eclipse Adoptium\jdk-21.0.11.10-hotspot\bin\javac.exe'
$j17='C:\Program Files\Eclipse Adoptium\jdk-17.0.19.10-hotspot\bin\java.exe'
$jc17='C:\Program Files\Eclipse Adoptium\jdk-17.0.19.10-hotspot\bin\javac.exe'
function Abs([string]$path){[IO.Path]::GetFullPath((Join-Path $root $path))}
function Hash([string]$path){(Get-FileHash -LiteralPath $path -Algorithm SHA256).Hash.ToLowerInvariant()}
function Record([string]$path){[ordered]@{path=$path.Replace('\','/');sha256=(Hash $path);bytes=(Get-Item -LiteralPath $path).Length}}
function Json([string]$path,$value){$value | ConvertTo-Json -Depth 100 | Set-Content -LiteralPath $path -Encoding utf8NoBOM}
if((Test-Path $build) -or (Test-Path $evidence) -or (Test-Path $source)){throw 'Fresh trial required; never overwrite a completed/partial trial.'}
New-Item -ItemType Directory -Path $build,$evidence,(Split-Path $source) -Force | Out-Null
function Run([string]$id,[string]$exe,[string[]]$parameters,[string[]]$inputs,[int[]]$allowed=@(0)){
    $records=@($inputs | Select-Object -Unique | ForEach-Object {Record $_})
    Json "$evidence/$id-command.json" ([ordered]@{workingDirectory=$root;executable=(Record $exe);arguments=$parameters;inputs=$records})
    $psi=[Diagnostics.ProcessStartInfo]::new()
    $psi.FileName=$exe;$psi.WorkingDirectory=$root;$psi.UseShellExecute=$false
    $psi.RedirectStandardOutput=$true;$psi.RedirectStandardError=$true
    foreach($p in $parameters){$psi.ArgumentList.Add($p)}
    $process=[Diagnostics.Process]::new();$process.StartInfo=$psi
    $watch=[Diagnostics.Stopwatch]::StartNew()
    if(-not $process.Start()){throw "Cannot start $id"}
    $out=$process.StandardOutput.ReadToEndAsync();$err=$process.StandardError.ReadToEndAsync()
    if(-not $process.WaitForExit(240000)){$process.Kill($true);$process.WaitForExit();throw "Timeout $id; inspect partial outputs before further action"}
    [IO.File]::WriteAllText((Abs "$evidence/$id-stdout.log"),$out.GetAwaiter().GetResult())
    [IO.File]::WriteAllText((Abs "$evidence/$id-stderr.log"),$err.GetAwaiter().GetResult())
    $watch.Stop();$exit=$process.ExitCode
    Json "$evidence/$id-result.json" ([ordered]@{exit=$exit;milliseconds=$watch.ElapsedMilliseconds;stdout=(Record "$evidence/$id-stdout.log");stderr=(Record "$evidence/$id-stderr.log")})
    foreach($r in $records){if((Hash $r.path) -cne $r.sha256){throw "Input changed: $($r.path)"}}
    Write-Host "$id exit=$exit"
    if($exit -notin $allowed){throw "Failed $id; full diagnostics preserved"}
    return $exit
}
$protected=@('lunar-original.jar',$worker,$oracle,$helper,$facts,$spec,$seed,'fabric-mod/tools/deobfuscation/OriginalRoundtrip.java')
$preserved=@($protected | ForEach-Object {Record $_})
Json "$evidence/inputs-before.json" $preserved
if((Hash 'lunar-original.jar') -ne '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'){throw 'Original JAR drift'}
if((Hash $oracle) -ne 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'){throw 'Strict oracle drift'}
$asm=@('asm-9.8.jar','asm-commons-9.8.jar','asm-tree-9.8.jar') | ForEach-Object {"$oldScope/dependencies/$_"}
$asmcp=(@($asm | ForEach-Object {Abs $_}) -join [IO.Path]::PathSeparator)
$manifest=Get-Content -Raw 'fabric-mod/tools/deobfuscation/roundtrip-batches/coordinates-v3.json' | ConvertFrom-Json
$realDeps=@($manifest.classpath | Where-Object {$_ -ne 'lunar-original.jar'})
Json "$evidence/real-dependencies.json" @((@($asm)+$realDeps) | ForEach-Object {Record $_})
$before=[IO.File]::ReadAllText((Abs $seed))
$type='com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'
# Exact type-token boundaries: longer original builder canonical names remain intact.
$pattern=[regex]::Escape($type)+'(?=[\s(])'
$matches=[regex]::Matches($before,$pattern)
if($matches.Count -ne 6){throw 'Expected exactly six Boolean type uses (2 fields, 2 allocations, 2 getters)'}
$adapted=[regex]::Replace($before,$pattern,'recovery.compileview.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO')
if($ExplicitOriginalArray){
    $old='.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(this.COCIHCOOCHHRRHIRIRROCOIIHCRHRC, this.CCCOHROHROCHRCCCHHIICCRROCRIIO)'
    $new='.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(new HHIICHROIRHHCIRCIIOCOOHICCRIOC<?>[]{this.COCIHCOOCHHRRHIRIRROCOIIHCRHRC, this.CCCOHROHROCHRCCCHHIICCRROCRIIO})'
    if([regex]::Matches($adapted,[regex]::Escape($old)).Count -ne 1){throw 'Expected one original two-option array call'}
    $adapted=$adapted.Replace($old,$new)
}
[IO.File]::WriteAllText((Abs $source),$adapted,[Text.UTF8Encoding]::new($false))
Json "$evidence/source-change.json" ([ordered]@{seed=(Record $seed);source=(Record $source);exactBooleanTypeRebindings=6;explicitOriginalArray=[bool]$ExplicitOriginalArray;outerMethodsRemoved=0;outerFieldsRemoved=0;constructorRepair='v2 bytecode-proven super(f,f2) retained';arrayEvidence='original CRIHCRIRROOHHOHCCHOCIICHHIRRHR callback PCs1-19 constructs two-element setting array and calls array-only descriptor';noLongerTypePrefixSubstitution=$true})
foreach($folder in @('helper-classes','worker-classes','raw-classes','empty-sourcepath','verifier-classes')){New-Item -ItemType Directory -Path "$build/$folder" | Out-Null}
[void](Run '01-javac17-version' $jc17 @('-version') @($jc17))
[void](Run '02-helper-compile' $jc17 @('-J-Xmx768m','--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-classpath',$asmcp,'-d',(Abs "$build/helper-classes"),(Abs $helper)) (@($helper,$spec)+$asm))
[void](Run '03-worker-compile' $jc21 @('-J-Xmx768m','--release','8','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-d',(Abs "$build/worker-classes"),(Abs $worker)) @($worker))
$helpercp=(Abs "$build/helper-classes")+[IO.Path]::PathSeparator+$asmcp
[void](Run '04-build-view' $j21 @('-Xmx768m','-classpath',$helpercp,'CompilationAlias','build-view','--spec',(Abs $spec),'--input',(Abs 'lunar-original.jar'),'--output',(Abs "$build/compile-view.jar"),'--evidence',(Abs "$evidence/view")) (@('lunar-original.jar',$helper,$spec)+$asm))
$cp=@((Abs "$build/compile-view.jar"))+@($realDeps | ForEach-Object {Abs $_})
$compilerArgs=@('-proc:none','-implicit:none','-encoding','UTF-8','-g:none','--release','17','-sourcepath',(Abs "$build/empty-sourcepath"),'-classpath',($cp -join [IO.Path]::PathSeparator),'-d',(Abs "$build/raw-classes"),(Abs $source))
[IO.File]::WriteAllText((Abs "$evidence/compiler-worker.args"),($compilerArgs -join [char]0),[Text.UTF8Encoding]::new($false))
Json "$evidence/compiler-arguments.json" $compilerArgs
$hidden=@('com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC','com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO','com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC')
if(-not $RetainIntegerPrefix){$hidden+= 'com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.CRRRHIIOROHIIOHRHHHRHOHIHCROHC'}
Json "$evidence/hidden-classes.json" $hidden
$compileExit=Run '05-source-compile' $j17 @('-Xmx768m','-classpath',(Abs "$build/worker-classes"),'OriginalSourceCompiler','--arguments',(Abs "$evidence/compiler-worker.args"),'--source-count','1','--hidden-classes',($hidden -join ',')) (@($source,"$build/compile-view.jar","$evidence/compiler-worker.args",$worker)+$realDeps) @(0,1)
$raw=@(Get-ChildItem -LiteralPath "$build/raw-classes" -Recurse -File -Filter '*.class')
$strictResults=@()
if($raw.Count -gt 0){
    [void](Run '06-inverse-types' $j21 @('-Xmx768m','-classpath',$helpercp,'CompilationAlias','restore','--spec',(Abs $spec),'--input',(Abs "$build/raw-classes"),'--output',(Abs "$build/restored-classes"),'--evidence',(Abs "$evidence/restore")) (@($helper,$spec)+@($raw.FullName)))
    [void](Run '07-verifier-and-facts-compile' $jc21 @('-J-Xmx768m','-proc:none','-implicit:none','-encoding','UTF-8','-d',(Abs "$build/verifier-classes"),(Abs $oracle),(Abs $facts)) @($oracle,$facts))
    foreach($stage in @('raw','restored')){
        $classes="$build/$stage-classes"
        $selected=@(Get-ChildItem -LiteralPath $classes -Recurse -File -Filter '*.class')
        [void](Run "08-$stage-strict" $j21 @('-Xmx768m','-classpath',(Abs "$build/verifier-classes"),'RecoveredClassVerifier','--original',(Abs 'lunar-original.jar'),'--recompiled',(Abs $classes),'--output',(Abs "$build/$stage-strict-full.json")) (@($oracle,'lunar-original.jar')+@($selected.FullName)) @(0,1))
        $strict=Get-Content -Raw "$build/$stage-strict-full.json" | ConvertFrom-Json -AsHashtable
        if($strict.selected -ne $selected.Count){throw 'Every generated class must be compared'}
        if($strict.original_only.Count -ne $strict.original_only_count){throw 'Original-only count mismatch'}
        $strict.Remove('original_only') | Out-Null
        $strict.original_only_name_list_omitted=$true
        Json "$evidence/$stage-strict.json" $strict
        [void](Run "09-$stage-full-facts" $j21 @('-Xmx768m','-classpath',(Abs "$build/verifier-classes"),'FullStrictFacts',(Abs 'lunar-original.jar'),(Abs $classes),(Abs "$evidence/$stage-full-facts.json"),"coordinates-v3-$Name-$stage") (@($oracle,$facts,'lunar-original.jar')+@($selected.FullName)))
        $strictResults+= [ordered]@{stage=$stage;selected=$strict.selected;matched=$strict.matched;mismatched=$strict.mismatched;unresolved=$strict.unresolved;original_only_count=$strict.original_only_count;allGeneratedCompared=$true}
    }
}
foreach($r in $preserved){if((Hash $r.path) -cne $r.sha256){throw "Protected input drift: $($r.path)"}}
$summary=[ordered]@{schema='coordinates-v3-adaptation-trial-v1';trial=$Name;compileExit=$compileExit;emitted=@($raw | ForEach-Object {$_.FullName.Substring((Abs "$build/raw-classes").Length+1).Replace('\','/')});status=if($compileExit -ne 0){'COMPILE_FAILED'}else{'COMPILED_STRICT_MISMATCH'};strict=$strictResults;plainManifestUnchanged=$true;source_text_identity_proven=$false;runtime_tested=$false;whole_client_parity=$false;original_code_or_frames_copied=$false;compute_frames=$false;generated_method_field_names_renamed=$false;protectedInputsUnchanged=$true}
Json "$evidence/result.json" $summary
$summary | ConvertTo-Json -Depth 20
