. "$PSScriptRoot/common.ps1"
$name='trial-02-biome';$dir="$evidence/$name";$bd="$build/$name";$owner=$prefix+$biome;$candidateRoot="$bd/pruned-classes"
if((Get-Content -Raw "$dir/captured-fields-result.json"|ConvertFrom-Json).exit -ne 1){throw 'Expected rejected malformed-map receipt'}
if(Test-Path "$bd/captured-classes"){throw 'Unexpected partial captured output; inspect'}
$facts=Get-Content -Raw "$dir/pruned-full-facts.json"|ConvertFrom-Json
$pins=@(Get-ChildItem -LiteralPath $candidateRoot -Recurse -File -Filter '*.class'|Sort-Object FullName)
if($facts.selected -ne $pins.Count){throw 'Incomplete saved scope'}
foreach($p in $facts.results){if((Hash "$candidateRoot/$($p.entry)") -cne $p.candidateSha256){throw 'Pruned output drift'}}
$lines=@('captured-field-names-v1');$classPins=@{}
foreach($p in $pins){$entry=$p.FullName.Substring((Abs $candidateRoot).Length+1).Replace('\','/');$classOwner=$entry.Substring(0,$entry.Length-6);$classPins[$classOwner]=Hash $p.FullName;$lines+=(@('class',$classOwner,$classPins[$classOwner]) -join "`t")}
$fieldRules=@(@(($owner+'$1'),'val$string3','ROHRIROOCOORRIIORIIHOHOHOOIICO','Ljava/lang/String;'),@(($owner+'$'+$member),'this$0','OHRRICHROHOOCIIHROICRRHROHHHRH',"L$owner;"))
foreach($r in $fieldRules){if($r.Count -ne 4 -or -not $classPins.ContainsKey($r[0])){throw 'Invalid mapping tuple'};$lines+=(@('field')+$r+@('1010',$classPins[$r[0]])) -join "`t"}
Text "$dir/captured-field-names-fixed.tsv" (($lines -join "`n")+"`n")
Json "$dir/recovery-after-field-map.json" ([ordered]@{failedInvocation='captured-fields';exit=1;reason='PowerShell comma/addition precedence flattened field tuple owner expression and left its SHA empty; generic restorer rejected line 5 before writing output';repair='Parenthesize owner expressions and assert tuple length/owner pin; new corrected map and invocation';oldMap=(Record "$dir/captured-field-names.tsv");newMap=(Record "$dir/captured-field-names-fixed.tsv");compiledSourceOrPriorTransformOrOracleReplayed=$false})
[void](Run $dir 'captured-fields-fixed' $j21 @('-Xmx768m','-classpath',$toolcp,'RestoreCapturedFieldNames',(Abs $candidateRoot),(Abs "$dir/captured-field-names-fixed.tsv"),(Abs "$bd/captured-classes"),(Abs "$dir/captured-field-audit.json")) (@("$tools/RestoreCapturedFieldNames.java","$dir/captured-field-names-fixed.tsv")+@($pins.FullName)))
$summary=Compare-Stage $name 'captured' "$bd/captured-classes"
foreach($stage in @('raw','types','captured')){
    $classes=switch($stage){'raw'{"$bd/raw-classes"};'types'{"$bd/types/classes"};'captured'{"$bd/captured-classes"}}
    foreach($p in @(Get-ChildItem -LiteralPath $classes -Recurse -File -Filter '*.class')){$entry=$p.FullName.Substring((Abs $classes).Length+1).Replace('\','/');[void](Run "$dir/javap-$stage" $p.BaseName $jp21 @('-p','-c','-s','-v','-classpath',(Abs $classes),$entry.Substring(0,$entry.Length-6).Replace('/','.')) @($p.FullName))}
}
Json "$dir/adapt-result.json" ([ordered]@{trial=$name;final=$summary;adapted=$true;ordinary=$false;allEmittedCompared=$true;originalCodeOrFrameGraft=$false;targetExecution=$false;sourceCompileCount=1;rejectedWrapperCalls=2})
$summary|ConvertTo-Json -Depth 8
