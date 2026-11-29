param([Parameter(Mandatory=$true)][string]$Name,[Parameter(Mandatory=$true)][ValidateSet('biome','generic')][string]$Kind,[switch]$ResumeAfterNames)
. "$PSScriptRoot/common.ps1"
$dir="$evidence/$Name";$bd="$build/$Name";$candidateRoot="$bd/types/classes"
if(-not(Test-Path "$dir/result.json")){throw 'Compile and inverse-type receipts required'}
$top=if($Kind -eq 'biome'){$biome}else{$generic};$owner=$prefix+$top
$callback='(Lcom/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;)V'
$rules=if($Kind -eq 'biome'){@(@('lambda$new$0','OOCOIOIHCHOOHHROIHHRIRHIOCCOHO',"(L$($prefix)CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;)Ljava/lang/String;",'100a'),@('lambda$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC$1','CRIHCRIRROOHHOHCCHOCIICHHIRRHR',$callback,'1002'))}else{@(@('lambda$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC$0','HCOOHOOCIIIHOICIOCHCOCCOIIIIIH',$callback,'1002'),@('lambda$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC$1','CRIHCRIRROOHHOHCCHOCIICHHIRRHR',$callback,'1002'),@('lambda$CIHORHRRCHHIHHCRICOCRICHCIHHCH$2','ICOIIRIRRICCHHCCHRIHCHIROCOOHO','(FFI)Z','1002'),@('access$000','CIOOHHCHIIHOOIIRRIIHHRCOICOIOC',"(L$owner;)Lcom/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO;",'1008'))}
if(-not $ResumeAfterNames){
$pins=@(Get-ChildItem -LiteralPath $candidateRoot -Recurse -File -Filter '*.class'|Sort-Object FullName)
$lines=@('synthetic-method-names-v1')
foreach($p in $pins){$entry=$p.FullName.Substring((Abs $candidateRoot).Length+1).Replace('\','/');$lines+=(@('class',$entry.Substring(0,$entry.Length-6),(Hash $p.FullName)) -join "`t")}
foreach($r in $rules){$lines+=(@('method',$owner)+$r) -join "`t"}
Text "$dir/synthetic-method-names.tsv" (($lines -join "`n")+"`n")
[void](Run $dir 'synthetic-names' $j21 @('-Xmx768m','-classpath',$toolcp,'RestoreSyntheticMethodNames',(Abs $candidateRoot),(Abs "$dir/synthetic-method-names.tsv"),(Abs "$bd/names-classes"),(Abs "$dir/synthetic-method-audit.json")) (@("$tools/RestoreSyntheticMethodNames.java","$dir/synthetic-method-names.tsv")+@($pins.FullName)))
$summaries=@(Compare-Stage $Name 'names' "$bd/names-classes")
}else{
    if((Get-Content -Raw "$dir/synthetic-names-result.json"|ConvertFrom-Json).exit -ne 0){throw 'Completed names receipt required'}
    $summaries=@(Get-Content -Raw "$dir/names-summary.json"|ConvertFrom-Json)
    $facts=Get-Content -Raw "$dir/names-full-facts.json"|ConvertFrom-Json
    foreach($p in $facts.results){if((Hash "$bd/names-classes/$($p.entry)") -cne $p.candidateSha256){throw 'Names output drift'}}
    Json "$dir/recovery-after-snapshot-path.json" ([ordered]@{failedInvocation='frame-snapshot';exit=2;reason='Shared tool requires every destination below fabric-mod/build; initial report destination was owned durable evidence';completedNamesTransformOrOracleReplayed=$false;repair='Use new build output destinations, preserve rejected command and logs; snapshot produced no output'})
}
[void](Run $dir 'frame-snapshot-build' $j21 @('-Xmx768m','-classpath',$toolcp,'PruneDeadFrameLocals','--snapshot','--input',(Abs "$bd/names-classes"),'--report',(Abs "$bd/frame-input.tsv")) @("$tools/PruneDeadFrameLocals.java"))
[void](Run $dir 'frame-prune' $j21 @('-Xmx768m','-classpath',$toolcp,'PruneDeadFrameLocals','--input',(Abs "$bd/names-classes"),'--expect-input',(Abs "$bd/frame-input.tsv"),'--source',(Abs "$tools/PruneDeadFrameLocals.java"),'--encoding','compact','--output',(Abs "$bd/pruned-classes"),'--report',(Abs "$bd/frame-prune.json")) @("$tools/PruneDeadFrameLocals.java","$bd/frame-input.tsv"))
Copy-Item -LiteralPath "$bd/frame-input.tsv" -Destination "$dir/frame-input.tsv";Copy-Item -LiteralPath "$bd/frame-prune.json" -Destination "$dir/frame-prune.json"
$summaries+=Compare-Stage $Name 'pruned' "$bd/pruned-classes"
$candidateRoot="$bd/pruned-classes";$pins=@(Get-ChildItem -LiteralPath $candidateRoot -Recurse -File -Filter '*.class'|Sort-Object FullName)
$lines=@('captured-field-names-v1');$classPins=@{}
foreach($p in $pins){$entry=$p.FullName.Substring((Abs $candidateRoot).Length+1).Replace('\','/');$classOwner=$entry.Substring(0,$entry.Length-6);$classPins[$classOwner]=Hash $p.FullName;$lines+=(@('class',$classOwner,$classPins[$classOwner]) -join "`t")}
$fieldRules=if($Kind -eq 'biome'){@(@(($owner+'$1'),'val$string3','ROHRIROOCOORRIIORIIHOHOHOOIICO','Ljava/lang/String;'),@(($owner+'$'+$member),'this$0','OHRRICHROHOOCIIHROICRRHROHHHRH',"L$owner;"))}else{@(@(($owner+'$1'),'this$0','RRHIOHORCRCOIHRHIOOHCHCRRHRICH',"L$owner;"),@(($owner+'$2'),'val$string3','IICCICOIORCIRCOHOCHIOIIIRHHICH','Ljava/lang/String;'),@(($owner+'$'+$member),'this$0','CCOCIHROCHOOHRCCIRRCOCHIOCIORI',"L$owner;"))}
foreach($r in $fieldRules){$lines+=(@('field')+$r+@('1010',$classPins[$r[0]])) -join "`t"}
if($lines -match 'PENDING_'){throw 'Complete original field evidence required before generic restoration'}
Text "$dir/captured-field-names.tsv" (($lines -join "`n")+"`n")
[void](Run $dir 'captured-fields' $j21 @('-Xmx768m','-classpath',$toolcp,'RestoreCapturedFieldNames',(Abs $candidateRoot),(Abs "$dir/captured-field-names.tsv"),(Abs "$bd/captured-classes"),(Abs "$dir/captured-field-audit.json")) (@("$tools/RestoreCapturedFieldNames.java","$dir/captured-field-names.tsv")+@($pins.FullName)))
$summaries+=Compare-Stage $Name 'captured' "$bd/captured-classes"
foreach($stage in @('raw','types','captured')){
    $classes=switch($stage){'raw'{"$bd/raw-classes"};'types'{"$bd/types/classes"};'captured'{"$bd/captured-classes"}}
    foreach($p in @(Get-ChildItem -LiteralPath $classes -Recurse -File -Filter '*.class')){$entry=$p.FullName.Substring((Abs $classes).Length+1).Replace('\','/');[void](Run "$dir/javap-$stage" $p.BaseName $jp21 @('-p','-c','-s','-v','-classpath',(Abs $classes),$entry.Substring(0,$entry.Length-6).Replace('/','.')) @($p.FullName))}
}
Json "$dir/adapt-result.json" ([ordered]@{trial=$Name;stages=$summaries;adapted=$true;ordinary=$false;allEmittedCompared=$true;originalCodeOrFrameGraft=$false;targetExecution=$false})
$summaries|ForEach-Object {[pscustomobject]@{stage=$_.stage;selected=$_.selected;matched=$_.matched;unresolved=$_.unresolved;differences=(@($_.facts|ForEach-Object differentFacts) -join ',')}}|Format-Table
