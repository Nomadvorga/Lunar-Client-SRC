param([Parameter(Mandatory=$true)][ValidateSet('trial-01-renderer-locals','trial-02-renderer-sequence')][string]$Name)
. "$PSScriptRoot/common.ps1"
$dir="$evidence/$Name";$bd="$build/$Name";$source="$scope/adaptation/$Name/sources/$relative"
Fresh $dir;Fresh $bd
if(Test-Path $source){throw 'Do not overwrite a source experiment'}
$before=[IO.File]::ReadAllText((Abs $seed));$s=$before
function Replace-One([string]$a,[string]$b){if([regex]::Matches($script:s,[regex]::Escape($a)).Count -ne 1){throw "Exact source target not unique: $a"};$script:s=$script:s.Replace($a,$b)}
$type='com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'
$pattern=[regex]::Escape($type)+'(?=[\s(])'
if([regex]::Matches($s,$pattern).Count -ne 6){throw 'Expected six exact Boolean type substitutions'}
$s=[regex]::Replace($s,$pattern,'recovery.compileview.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO')
Replace-One "            float f3;`n            float f4;`n" ''
Replace-One 'float f5 = f4 = bl6 ? 4.0f : 2.0f;' 'float f4 = bl6 ? 4.0f : 2.0f;'
Replace-One 'float f9 = f3 = bl2 ?' 'float f3 = bl2 ?'
if($Name -ne 'trial-01-renderer-locals'){
    Replace-One "            f7 += f4;`n            f6 += f4;`n            this.OHICCRROROHOORIOHHOIHIHHIRCOHC(f3 += f4 * 2.0f, f8 += f4 * 2.0f);" "            f3 += f4 * 2.0f;`n            f8 += f4 * 2.0f;`n            f7 += f4;`n            f6 += f4;`n            this.OHICCRROROHOORIOHHOIHIHHIRCOHC(f3, f8);"
}
[IO.Directory]::CreateDirectory((Split-Path (Abs $source)))|Out-Null
[IO.File]::WriteAllText((Abs $source),$s,[Text.UTF8Encoding]::new($false))
Copy-Item -LiteralPath $source -Destination "$dir/source.java"
Write-SourceDiff $before $s $seed $source "$dir/source.diff"
Json "$dir/source-change.json" ([ordered]@{seed=(Record $seed);candidate=(Record $source);newExperiment=$true;priorTrialsRepeated=$false;exactBooleanTypeRebindings=6;removedEarlyFloatDeclarations=2;removedDeadFloatAliasAssignments=2;explicitDimensionStatements=($Name -ne 'trial-01-renderer-locals');justification='Original renderer initializes font in slot5, font height in6, booleans7..12, padding13, strings14..15, positions16..17, height18, width19, render stack20, center21. Original has no dead f5/f9 stores. Second trial restores independently evidenced width/height/padding statement sequence.';fieldsRenamed=$false;codeOrFramesCopied=$false;outerOrRendererBodiesRemoved=$false})
Fresh "$bd/raw-classes";Fresh "$bd/empty-sourcepath"
$cp=@((Abs "$build/namespace-view/view.jar"))+@($realDeps|ForEach-Object {Abs $_})
$compilerArgs=@('-proc:none','-implicit:none','-encoding','UTF-8','-g:none','--release','17','-sourcepath',(Abs "$bd/empty-sourcepath"),'-classpath',($cp -join [IO.Path]::PathSeparator),'-d',(Abs "$bd/raw-classes"),(Abs $source))
[IO.File]::WriteAllText((Abs "$dir/compiler-worker.args"),($compilerArgs -join [char]0),[Text.UTF8Encoding]::new($false))
Json "$dir/compiler-arguments.json" $compilerArgs
$hidden=@($manifest.hiddenClasspathClasses)
Json "$dir/hidden-classes.json" $hidden
$exit=Run $dir '01-source-compile' $j17 @('-Xmx768m','-classpath',(Abs "$build/worker-classes"),'OriginalSourceCompiler','--arguments',(Abs "$dir/compiler-worker.args"),'--source-count','1','--hidden-classes',($hidden -join ',')) (@($source,"$build/namespace-view/view.jar","$dir/compiler-worker.args","$tools/OriginalSourceCompiler.java")+$realDeps) @(0,1)
$emitted=@(Get-ChildItem -LiteralPath "$bd/raw-classes" -File -Recurse -Filter '*.class')
$stages=@()
if($emitted.Count){
    $stages+=Compare-Stage $Name 'raw' "$bd/raw-classes"
    [void](Run $dir '02-inverse-types' $j21 @('-Xmx768m','-classpath',$toolcp,'CompilationNamespaceView','restore','--config',(Abs "$scope/namespace-config.json"),'--input',(Abs "$bd/raw-classes"),'--output',(Abs "$bd/types"),'--tool-source',(Abs "$tools/CompilationNamespaceView.java")) (@("$tools/CompilationNamespaceView.java","$scope/namespace-config.json")+@($emitted.FullName)))
    Fresh "$dir/types-audit";Get-ChildItem -LiteralPath "$bd/types" -File | ForEach-Object {Copy-Item -LiteralPath $_.FullName -Destination "$dir/types-audit/$($_.Name)"}
    $stages+=Compare-Stage $Name 'types' "$bd/types/classes"
    $pins=@(Get-ChildItem -LiteralPath "$bd/types/classes" -File -Recurse -Filter '*.class'|Sort-Object FullName)
    $lines=@('synthetic-method-names-v1')
    foreach($p in $pins){$entry=$p.FullName.Substring((Abs "$bd/types/classes").Length+1).Replace('\','/');$lines+="class`t$($entry.Substring(0,$entry.Length-6))`t$(Hash $p.FullName)"}
    $callback='(Lcom/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;)V'
    $rules=@(@('lambda$new$0','CCIIRHOCCHOOCIIHIIORHIORCIRCRO','()Ljava/lang/String;','100a'),@('lambda$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC$1','CRIHCRIRROOHHOHCCHOCIICHHIRRHR',$callback,'1002'),@('lambda$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC$2','ICHRHIICOIOIOORIORRIIRCRIOHRCO','()Z','1002'),@('lambda$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC$3','ICHHOOIOCRCIROHCCHCCHHOCCIROHH','()Z','1002'))
    foreach($r in $rules){$lines+=(@('method',$owner)+$r) -join "`t"}
    [IO.File]::WriteAllText((Abs "$dir/synthetic-method-names.tsv"),($lines -join "`n")+"`n",[Text.UTF8Encoding]::new($false))
    [void](Run $dir '03-synthetic-names' $j21 @('-Xmx768m','-classpath',$toolcp,'RestoreSyntheticMethodNames',(Abs "$bd/types/classes"),(Abs "$dir/synthetic-method-names.tsv"),(Abs "$bd/names-classes"),(Abs "$dir/synthetic-method-names-audit.json")) (@("$tools/RestoreSyntheticMethodNames.java","$dir/synthetic-method-names.tsv")+@($pins.FullName)))
    $stages+=Compare-Stage $Name 'names' "$bd/names-classes"
    [void](Run $dir '04-frame-snapshot' $j21 @('-Xmx768m','-classpath',$toolcp,'PruneDeadFrameLocals','--snapshot','--input',(Abs "$bd/names-classes"),'--report',(Abs "$bd/frame-input.tsv")) @("$tools/PruneDeadFrameLocals.java"))
    [void](Run $dir '05-frame-prune' $j21 @('-Xmx768m','-classpath',$toolcp,'PruneDeadFrameLocals','--input',(Abs "$bd/names-classes"),'--expect-input',(Abs "$bd/frame-input.tsv"),'--source',(Abs "$tools/PruneDeadFrameLocals.java"),'--encoding','compact','--output',(Abs "$bd/pruned-classes"),'--report',(Abs "$bd/frame-prune.json")) @("$tools/PruneDeadFrameLocals.java","$bd/frame-input.tsv"))
    Copy-Item -LiteralPath "$bd/frame-input.tsv" -Destination "$dir/frame-input.tsv";Copy-Item -LiteralPath "$bd/frame-prune.json" -Destination "$dir/frame-prune.json"
    $stages+=Compare-Stage $Name 'pruned' "$bd/pruned-classes"
    foreach($stage in @('raw','types','names','pruned')){
        $path=($stages|Where-Object stage -eq $stage).classes
        foreach($p in @(Get-ChildItem -LiteralPath $path -Recurse -File -Filter '*.class')){
            $entry=$p.FullName.Substring((Abs $path).Length+1).Replace('\','/');$classLeaf=[IO.Path]::GetFileNameWithoutExtension($p.Name)
            [void](Run "$dir/javap-$stage" $classLeaf $jp21 @('-p','-c','-s','-v','-classpath',(Abs $path),$entry.Substring(0,$entry.Length-6).Replace('/','.')) @($p.FullName))
        }
    }
    $final=$stages[-1]
    Json "$dir/capture-handoff.json" ([ordered]@{candidateDirectory=$final.classes;allEmittedClassPins=$final.facts;originalArchiveSha256=(Hash 'lunar-original.jar');anonymous=[ordered]@{owner=$owner+'$1';old='val$string3';new='OHHHHIOIRHIRORIHOOIOIORHIOOHIO';descriptor='Ljava/lang/String;';accessHex='1010'};renderer=[ordered]@{owner=$owner+'$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC';old='this$0';new='RRRRIHIHRIHHHHIRIIICCCCOHCCHRO';descriptor="L$owner;";accessHex='1010'};adHocRenamePerformed=$false})
}
Json "$dir/result.json" ([ordered]@{trial=$Name;source=(Record $source);compileExit=$exit;emitted=$emitted.Count;adapted=$true;plainOrdinary=$false;stages=$stages;protectedInputsUnchanged=$true;sourceIdentityProven=$false;runtimeTested=$false;fullCoordinatesRecovered=$false})
Json "$dir/protected-after.json" @(Check-Protected)
$stages|ForEach-Object {[pscustomobject]@{stage=$_.stage;matched=$_.matched;differentFacts=(@($_.facts|ForEach-Object differentFacts) -join ',')}}|Format-Table
