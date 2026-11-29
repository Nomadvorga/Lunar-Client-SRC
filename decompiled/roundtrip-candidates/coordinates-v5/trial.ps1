param([Parameter(Mandatory=$true)][ValidateSet('trial-01-biome','trial-02-biome','trial-03-generic')][string]$Name)
. "$PSScriptRoot/common.ps1"
$dir="$evidence/$Name";$bd="$build/$Name";Fresh $dir;Fresh $bd;Fresh "$bd/raw-classes";Fresh "$bd/empty-sourcepath"
$top=if($Name -like '*-biome'){$biome}else{$generic}
$seed="decompiled/roundtrip-candidates/coordinates-v2/sources/$prefix$top.java"
$before=[IO.File]::ReadAllText((Abs $seed));$s=$before
$type='com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'
$pattern=[regex]::Escape($type)+'(?=[\s(])';$bindingCount=[regex]::Matches($s,$pattern).Count
$s=[regex]::Replace($s,$pattern,'recovery.compileview.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO')
function Replace-One([string]$a,[string]$b){if([regex]::Matches($script:s,[regex]::Escape($a)).Count -ne 1){throw "Nonunique repair: $a"};$script:s=$script:s.Replace($a,$b)}
if($top -eq $biome){
    Replace-One 'return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(0.0f, 0.0f);' 'return new BiomeRenderer(0.0f, 0.0f);'
    Replace-One 'private class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC' 'private class BiomeRenderer'
    Replace-One 'public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(float f, float f2)' 'public BiomeRenderer(float f, float f2)'
    Replace-One 'super(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.this, f, f2);' 'super(f, f2);'
    $basis='Original biome renderer has implicit outer parameter, captured field assigned before invokespecial(outer,FF). Java member/outer duplicate name is illegal; explicit temporary member binding restored by audited namespace tool. Full source remains.'
    if($Name -eq 'trial-02-biome'){
        $qualified=($prefix+$biome).Replace('/','.')
        Replace-One 'public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(' "public static $qualified CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("
        Replace-One 'return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC, string, string2)' "return new $qualified(cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC, string, string2)"
        $s=$s.Replace('CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.this.',"$qualified.this.")
        $basis+=' Trial 1 proves inherited generic member also shadows the outer simple name: qualify actual biome outer in factory return/allocation and lexical outer references. Names resolve to the same original owners; no behavior change.'
    }
}else{
    Replace-One "        @Override`n        @Nullable`n        public /* synthetic */ Object RHOIROOICIIRHHIHICCHOCCHIOHROO(boolean bl) {`n            return this.ORHCIRRHIIIOHOCOOIOIRORIOCCICR(bl);`n        }`n" ''
    $basis='Complete generic source: exact Boolean type binding resolves class/package collision. Remove CFR explicit synthetic bridge so javac derives the bridge from real String override. Original generic renderer unsupported type annotations remain UNRESOLVED; this is a new complete source closure experiment, not an attribute-only retry.'
}
$source="$scope/sources/$Name/$prefix$top.java";Text $source $s
Text "$dir/source.diff" (("--- $seed`n+++ $source`n")+((Compare-Object ($before -split "`n") ($s -split "`n") -SyncWindow 10|ForEach-Object {"$($_.SideIndicator) $($_.InputObject)"}) -join "`n")+"`n")
Json "$dir/source-change.json" ([ordered]@{seed=(Record $seed);candidate=(Record $source);booleanBindings=$bindingCount;basis=$basis;originalCodeOrFramesCopied=$false;completeEnclosingSource=$true;acceptedDirectionSourceExcluded=$true})
$cp=@((Abs "$build/namespace-view/view.jar"))+@($realDeps|ForEach-Object {Abs $_})
$compilerArgs=@('-proc:none','-implicit:none','-encoding','UTF-8','-g:none','--release','17','-sourcepath',(Abs "$bd/empty-sourcepath"),'-classpath',($cp -join [IO.Path]::PathSeparator),'-d',(Abs "$bd/raw-classes"),(Abs $source))
Text "$dir/compiler-worker.args" ($compilerArgs -join [char]0);Json "$dir/compiler-arguments.json" $compilerArgs
$hidden=@($manifest.hiddenClasspathClasses)
$exit=Run $dir 'source-compile' $j17 @('-Xmx768m','-classpath',(Abs "$build/worker-classes"),'OriginalSourceCompiler','--arguments',(Abs "$dir/compiler-worker.args"),'--source-count','1','--hidden-classes',($hidden -join ',')) (@($source,"$build/namespace-view/view.jar","$dir/compiler-worker.args","$tools/OriginalSourceCompiler.java")+$realDeps) @(0,1)
$emitted=@(Get-ChildItem -LiteralPath "$bd/raw-classes" -Recurse -File -Filter '*.class');$stages=@()
if($emitted.Count){
    $stages+=Compare-Stage $Name 'raw' "$bd/raw-classes"
    [void](Run $dir 'inverse-types' $j21 @('-Xmx768m','-classpath',$toolcp,'CompilationNamespaceView','restore','--config',(Abs "$scope/namespace-config.json"),'--input',(Abs "$bd/raw-classes"),'--output',(Abs "$bd/types"),'--tool-source',(Abs "$tools/CompilationNamespaceView.java")) (@("$scope/namespace-config.json","$tools/CompilationNamespaceView.java")+@($emitted.FullName)))
    Fresh "$dir/types-audit";Get-ChildItem "$bd/types" -File|ForEach-Object {Copy-Item -LiteralPath $_.FullName -Destination "$dir/types-audit/$($_.Name)"}
    $stages+=Compare-Stage $Name 'types' "$bd/types/classes"
}
Json "$dir/result.json" ([ordered]@{trial=$Name;compileExit=$exit;emitted=$emitted.Count;stages=$stages;source=(Record $source);adapted=$true;ordinary=$false;newSourceExperiment=$true})
$stages|ForEach-Object {[pscustomobject]@{stage=$_.stage;selected=$_.selected;matched=$_.matched;unresolved=$_.unresolved;differences=(@($_.facts|ForEach-Object differentFacts) -join ',')}}|Format-Table
