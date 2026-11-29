param([switch]$ResumeAfterExporterCompile,[switch]$ResumeAfterUnselectedParserFailure)
$ErrorActionPreference='Stop'
$root=(Resolve-Path (Join-Path $PSScriptRoot '../../..')).Path
Set-Location $root
$scope='decompiled/roundtrip-candidates/coordinates-v3'
$trial="$scope/evidence/trial-02-direction-alias"
$build='fabric-mod/build/deobfuscation/roundtrip-agent-coordinates-v3/trial-02-direction-alias'
$inspection="$scope/evidence/inspection"
$j21='C:\Program Files\Eclipse Adoptium\jdk-21.0.11.10-hotspot\bin\java.exe'
$jc21='C:\Program Files\Eclipse Adoptium\jdk-21.0.11.10-hotspot\bin\javac.exe'
$jp21='C:\Program Files\Eclipse Adoptium\jdk-21.0.11.10-hotspot\bin\javap.exe'
$j17='C:\Program Files\Eclipse Adoptium\jdk-17.0.19.10-hotspot\bin\java.exe'
$jc17='C:\Program Files\Eclipse Adoptium\jdk-17.0.19.10-hotspot\bin\javac.exe'
function Abs([string]$path){[IO.Path]::GetFullPath((Join-Path $root $path))}
function Hash([string]$path){(Get-FileHash -LiteralPath $path -Algorithm SHA256).Hash.ToLowerInvariant()}
function Record([string]$path){[ordered]@{path=([IO.Path]::GetRelativePath($root,(Abs $path))).Replace('\','/');sha256=(Hash $path);bytes=(Get-Item -LiteralPath $path).Length}}
function Json([string]$path,$value){$value | ConvertTo-Json -Depth 100 | Set-Content -LiteralPath $path -Encoding utf8NoBOM}
if($ResumeAfterExporterCompile -and $ResumeAfterUnselectedParserFailure){throw 'Choose one verified recovery boundary'}
if((Test-Path $inspection) -and -not ($ResumeAfterExporterCompile -or $ResumeAfterUnselectedParserFailure)){throw 'Read-only inspection already exists; inspect its results rather than replaying.'}
if($ResumeAfterExporterCompile){
    if((Test-Path "$inspection/exact-parser-facts.json") -or (Test-Path "$inspection/commands.json")){throw 'Recovery boundary has already advanced; inspect evidence before continuing'}
    if(-not (Test-Path "$build/verifier-classes/ExportScopeFacts.class")){throw 'Completed exporter compilation missing'}
} elseif($ResumeAfterUnselectedParserFailure){
    if((Test-Path "$inspection/exact-parser-facts.json") -or -not (Test-Path "$inspection/exact-parser-export.log")){throw 'Unselected parser recovery boundary differs from expected'}
} else {New-Item -ItemType Directory -Path "$inspection/javap" -Force | Out-Null}
$commands=@()
function Command([string]$name,[string]$exe,[string[]]$parameters){
    $log="$inspection/$name.log"
    $output=& $exe @parameters 2>&1
    $exit=$LASTEXITCODE
    [IO.File]::WriteAllText((Abs $log),(@($output | ForEach-Object {"$_"}) -join [Environment]::NewLine),[Text.UTF8Encoding]::new($false))
    $script:commands+= [ordered]@{name=$name;executable=(Record $exe);arguments=$parameters;exit=$exit;output=(Record $log)}
    Json "$inspection/commands.json" $script:commands
    if($exit -ne 0){throw "Read-only inspection command failed: $name"}
}
$exporterArguments=@('-J-Xmx768m','-proc:none','-implicit:none','-encoding','UTF-8','-classpath',(Abs "$build/verifier-classes"),'-d',(Abs "$build/verifier-classes"),(Abs "$scope/tools/ExportScopeFacts.java"))
if($ResumeAfterExporterCompile){
    foreach($prior in @(
        @{name='launcher21-version';exe=$j21;parameters=@('-Xmx768m','-version')},
        @{name='compiler17-java-version';exe=$j17;parameters=@('-Xmx768m','-version')},
        @{name='compiler17-javac-version';exe=$jc17;parameters=@('-version')}
    )){
        $commands+= [ordered]@{name=$prior.name;executable=(Record $prior.exe);arguments=$prior.parameters;exit=0;output=(Record "$inspection/$($prior.name).log");recovered_from_completed_initial_invocation=$true}
    }
    $emptyLog="$inspection/read-only-exporter-compile.log"
    if(Test-Path $emptyLog){throw 'Unexpected exporter compilation log at recovery boundary'}
    [IO.File]::WriteAllText((Abs $emptyLog),'',[Text.UTF8Encoding]::new($false))
    $commands+= [ordered]@{name='read-only-exporter-compile';executable=(Record $jc21);arguments=$exporterArguments;exit=0;output=(Record $emptyLog);generated=(Record "$build/verifier-classes/ExportScopeFacts.class");recovered_from_completed_initial_invocation=$true}
    Json "$inspection/log-capture-recovery.json" ([ordered]@{failure='Silent successful exporter compilation produced no pipeline objects; Set-Content did not create an empty log, and subsequent hashing stopped the script.';boundary='Exporter compilation completed; no fact export or generated javap had yet run.';recovery='Verified exporter class exists; recorded empty compiler output and preserved existing version logs; resume from first unexecuted command.';target_source_trials_added=0;completed_commands_replayed=$false})
    Json "$inspection/commands.json" $commands
} elseif($ResumeAfterUnselectedParserFailure){
    $commands=@(Get-Content -Raw "$inspection/commands.json" | ConvertFrom-Json)
    if(@($commands | Where-Object {$_.name -eq 'exact-parser-export-v2'}).Count){throw 'Second fact export already attempted; inspect before proceeding'}
    Json "$inspection/unselected-parser-recovery.json" ([ordered]@{failure='Read-only export reached an unselected original with unsupported method attribute RuntimeInvisibleTypeAnnotations.';oracle_changed=$false;selected_classes_still_require_successful_parse=$true;recovery='Record unsupported parsing on unselected originals; preserve original hashes and actual javap; retain failed export log and command; continue collecting selected raw/restored facts.';target_source_trials_added=0;failed_log=(Record "$inspection/exact-parser-export.log")})
    Command 'read-only-exporter-compile-v2' $jc21 $exporterArguments
} else {
    Command 'launcher21-version' $j21 @('-Xmx768m','-version')
    Command 'compiler17-java-version' $j17 @('-Xmx768m','-version')
    Command 'compiler17-javac-version' $jc17 @('-version')
    Command 'read-only-exporter-compile' $jc21 $exporterArguments
}
Command $(if($ResumeAfterUnselectedParserFailure){'exact-parser-export-v2'}else{'exact-parser-export'}) $j21 @('-Xmx768m','-classpath',(Abs "$build/verifier-classes"),'ExportScopeFacts',(Abs 'lunar-original.jar'),(Abs "$build/raw-classes"),(Abs "$build/restored-classes"),(Abs "$inspection/exact-parser-facts.json"))
foreach($stage in @('raw','restored')){
    foreach($file in Get-ChildItem -LiteralPath "$build/$stage-classes" -Recurse -Filter '*.class' -File){
        $binary=[IO.Path]::GetRelativePath((Abs "$build/$stage-classes"),$file.FullName).Replace('\','.').Replace('/','.').Replace('.class','')
        Command ("javap/$stage-"+$file.BaseName) $jp21 @('-J-Xmx768m','-p','-c','-s','-v','-classpath',(Abs "$build/$stage-classes"),$binary)
    }
}
Json "$inspection/commands.json" $commands
$all=Get-Content -Raw "$inspection/exact-parser-facts.json" | ConvertFrom-Json -AsHashtable
$helper=@($all.results | Where-Object {$_.entry.EndsWith('/CRRRHIIOROHIIOHRHHHRHOHIHCROHC$1.class')})[0]
$a=$helper.originalFacts;$b=$helper.restored.facts
$metadata=foreach($key in @('class/EnclosingMethod','class/InnerClasses','class/NestHost')){
    if(-not $a.ContainsKey($key) -or $a[$key] -cne $b[$key]){throw "Anonymous helper nesting mismatch: $key"}
    [ordered]@{fact=$key;original=$a[$key];restored=$b[$key];equal=$true}
}
$fieldA=@($a.Keys | Where-Object {$_ -like 'field/*/declaration'})
$fieldB=@($b.Keys | Where-Object {$_ -like 'field/*/declaration'})
if($fieldA.Count -ne 1 -or $fieldB.Count -ne 1 -or $a[$fieldA[0]] -ne '4112' -or $b[$fieldB[0]] -ne '4112'){throw 'Expected a final synthetic captured field on both sides'}
$constructA=@($a.Keys | Where-Object {$_.StartsWith('method/["<init>"') -and $_.Contains('/Code/instruction/')} | Sort-Object)
$constructB=@($b.Keys | Where-Object {$_.StartsWith('method/["<init>"') -and $_.Contains('/Code/instruction/')} | Sort-Object)
if($constructA.Count -ne $constructB.Count){throw 'Anonymous constructor instruction counts differ'}
$constructor=for($i=0;$i -lt $constructA.Count;$i++){
    [ordered]@{index=$i;fact=$constructA[$i];original=$a[$constructA[$i]];restored=$b[$constructB[$i]];equal=($a[$constructA[$i]] -ceq $b[$constructB[$i]])}
}
if(-not $constructor[2].original.StartsWith('[181,') -or -not $constructor[2].restored.StartsWith('[181,') -or -not $constructor[7].original.StartsWith('[183,') -or -not $constructor[7].restored.StartsWith('[183,')){throw 'Captured-field assignment is not before super on both sides'}
$full=Get-Content -Raw "$trial/restored-full-facts.json" | ConvertFrom-Json
$helperDiff=@($full.results | Where-Object {$_.entry -ceq $helper.entry})[0]
if($helperDiff.allDifferenceCount -ne 4){throw 'Expected all four literal captured-field identity differences'}
Json "$inspection/anonymous-context-facts.json" ([ordered]@{entry=$helper.entry;originalSha256=$helper.originalSha256;restoredSha256=$helper.restored.sha256;allDifferences=$helperDiff.allDifferences;strictStatus='MISMATCH';strictDifferenceCount=4;originalCapturedField=$fieldA[0];generatedCapturedField=$fieldB[0];originalFieldFlags='0x1010';generatedFieldFlags='0x1010';metadata=$metadata;constructorInstructions=$constructor;constructorPutfieldInstruction=2;constructorSuperInstruction=7;constructorPutfieldBytecodePC=3;constructorSuperBytecodePC=10;fieldWriteBeforeSuper=$true;generatedNameNotRenamed=$true;strictDecisionUnchanged=$true})
$manifest='fabric-mod/tools/deobfuscation/roundtrip-batches/coordinates-v3.json'
$m=Get-Content -Raw $manifest | ConvertFrom-Json
$relative=$m.sources[0]
$seed="$scope/sources/$relative"
$v2="decompiled/roundtrip-candidates/coordinates-v2/sources/$relative"
if((Hash $seed) -cne (Hash $v2)){throw 'Plain v3 direction seed must retain the entire v2 source byte-for-byte'}
$baseline="decompiled/roundtrip-candidates/coordinates-v2/evidence/full-baseline/sources/$relative"
$baseText=[IO.File]::ReadAllText((Abs $baseline))
$old='super(CRRRHIIOROHIIOHRHHHRHOHIHCROHC.this, f, f2);'
$expected=$baseText.Replace($old,'super(f, f2);')
if($expected -cne [IO.File]::ReadAllText((Abs $seed))){throw 'Source differs beyond the inherited bytecode-supported enclosing-constructor repair'}
Json "$inspection/source-integrity.json" ([ordered]@{fullBaseline=(Record $baseline);v2Source=(Record $v2);plainV3=(Record $seed);plainV3EqualsV2=$true;onlyInheritedConstructorRepair=$true;from=$old;to='super(f, f2);';outerFieldsRemoved=0;outerMethodsRemoved=0;sourceBodyRetained=$true;adaptedSourceChange="$trial/source-change.json"})
$protected=Get-Content -Raw "$scope/evidence/original/protected-inputs.json" | ConvertFrom-Json
$checks=foreach($p in $protected){$now=Hash $p.path;if($now -cne $p.sha256){throw "Prior/shared artifact changed: $($p.path)"};[ordered]@{path=$p.path;beforeSha256=$p.sha256;afterSha256=$now;unchanged=$true}}
Json "$scope/evidence/preservation-final.json" $checks
$identities=Get-Content -Raw "$scope/evidence/original/class-identities.json" | ConvertFrom-Json
$strict=Get-Content -Raw "$trial/restored-strict.json" | ConvertFrom-Json
$rawStrict=Get-Content -Raw "$trial/raw-strict.json" | ConvertFrom-Json
$oldResult=Get-Content -Raw 'decompiled/roundtrip-candidates/coordinates-v2/evidence/result.json' | ConvertFrom-Json
$originals=foreach($identity in @($identities | Where-Object owned)){
    $r=@($strict.results | Where-Object {$_.entry -ceq $identity.entry})
    $prior=@($oldResult.full_owned_classes | Where-Object {$_.entry -ceq $identity.entry})[0]
    if($prior.original_sha256 -cne $identity.originalSha256){throw 'Fresh original identity/hash differs from v2'}
    [ordered]@{entry=$identity.entry;original_sha256=$identity.originalSha256;major=$identity.major;v2_status=$prior.current_status;v3_selected=($r.Count -eq 1);v3_status=if($r.Count -eq 1){$r[0].status}else{'NOT_RECOMPILED_IN_V3_DIRECTION_SCOPE'};recompiled_sha256=if($r.Count -eq 1){$r[0].recompiled_sha256}else{$null};strict_comparison_run=($r.Count -eq 1)}
}
$attempts=@()
foreach($name in @('trial-01-direction-real-prefixes','trial-03-plain-exact-prefixes')){
    $dir="$scope/evidence/$name";$r=Get-Content -Raw "$dir/report.json" | ConvertFrom-Json
    $log=Get-Content -Raw "$dir/compile.log"
    $attempts+= [ordered]@{name=$name;pipeline='PLAIN_ORIGINAL_ROUNDTRIP';status=$r.status;compile_exit=$r.compile_exit;error_headings=([regex]::Matches($log,'(?m)^.+: error:')).Count;emitted=$r.generated_class_entries;report=(Record "$dir/report.json");compiler_log=(Record "$dir/compile.log")}
}
$adapt=Get-Content -Raw "$trial/result.json" | ConvertFrom-Json
$attempts+= [ordered]@{name='trial-02-direction-alias';pipeline='SEPARATE_EXISTING_ALIAS_TOOL';status=$adapt.status;compile_exit=$adapt.compileExit;error_headings=0;emitted=$adapt.emitted;raw_selected=$rawStrict.selected;raw_matched=$rawStrict.matched;raw_mismatched=$rawStrict.mismatched;restored_selected=$strict.selected;restored_matched=$strict.matched;restored_mismatched=$strict.mismatched;original_only_count=$strict.original_only_count;raw_strict=(Record "$trial/raw-strict.json");restored_strict=(Record "$trial/restored-strict.json")}
$summaries=foreach($r in $full.results){[ordered]@{entry=$r.entry;equalFacts=$r.equalFactCount;allDifferenceCount=$r.allDifferenceCount;originalSha256=$r.originalSha256;restoredSha256=$r.recompiledSha256}}
$summary=[ordered]@{schema='coordinates-v3-evidence-v1';measured_on='2026-11-29';status='PLAIN_COMPILE_FAILED__ADAPTED_FULL_DIRECTION_STRICT_MISMATCH';plain_manifest=(Record $manifest);source_compile_trials=3;maximum_source_trials=5;plain_error_headings=5;adapted_compile_exit=0;adapted_selected=3;adapted_matched=0;adapted_mismatched=3;adapted_original_missing=0;adapted_unresolved=0;original_only_count=17429;all_generated_target_classes_compared_in_both_stages=$true;source_root_scope='one unchanged complete v2 direction enclosing source; original outer + anonymous $1 + member renderer';attempts=$attempts;all_twelve_original_identities=$originals;restored_full_fact_summary=$summaries;restored_full_difference_count=($full.results | Measure-Object allDifferenceCount -Sum).Sum;anonymous_helper_strict_differences_v2=11;anonymous_helper_strict_differences_v3=4;anonymous_helper_original_nesting_and_pre_super_capture_reproduced=$true;other_two_factory_helpers_not_recovered_in_v3=$true;inherited_full_source_baseline_errors=79;prior_and_shared_preserved_count=$checks.Count;prior_and_shared_unchanged=$true;source_text_identity_proven=$false;runtime_tested=$false;whole_client_parity=$false;frames_recomputed=$false;original_code_or_frames_copied=$false;generated_fields_or_methods_renamed=$false;generated_types_inverse_remapped=$true;plain_classfile_rewriting=$false;adaptation_separate_from_plain_manifest=$true;limits=@('The actual complete direction outer and renderer remain strict MISMATCH; no subset MATCH is promoted.','Compiler-generated val$string3 and this$0 retain their actual names; obfuscated original captured names remain unmatched.','Four outer lambda method identities and stack/local/frame/rendering differences remain in exact original-parser facts.','The other nine original Coordinates identities are explicitly retained as unselected; previous v2 helper mismatches and 79-error baseline remain unchanged.','Compile-view and generated class files are experimental compiler artifacts, never runtime deliverables.','No client execution, Git, Gradle, downloads, nested agents, stubs, verifier changes, original code/frame grafts, or prior input edits.');evidence_rules='Only giant original_only name arrays removed from durable strict reports. All statuses, hashes, counts, returned differences, and uncapped full-parser differing facts retained.'}
Json "$scope/evidence/result.json" $summary
$buildRoot='fabric-mod/build/deobfuscation/roundtrip-agent-coordinates-v3'
Json "$scope/evidence/build-artifact-inventory.json" @(Get-ChildItem -LiteralPath $buildRoot -Recurse -File | Sort-Object FullName | ForEach-Object {Record $_.FullName})
$summary | Select-Object status,source_compile_trials,plain_error_headings,adapted_compile_exit,adapted_selected,adapted_matched,adapted_mismatched,restored_full_difference_count,prior_and_shared_preserved_count | ConvertTo-Json
