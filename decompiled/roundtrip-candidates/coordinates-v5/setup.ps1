. "$PSScriptRoot/common.ps1"
Fresh $build;Fresh $evidence;Fresh "$build/tool-classes";Fresh "$build/worker-classes"
$shared=@('OriginalSourceCompiler','RecoveredClassVerifier','CompilationNamespaceView','RestoreSyntheticMethodNames','RestoreCapturedFieldNames','PruneDeadFrameLocals')|ForEach-Object {"$tools/$_.java"}
$prior=@('docs/deobfuscation/roundtrip/coordinates-v4.md','fabric-mod/docs/deobfuscation/roundtrip/coordinates-v3.md',"$tools/roundtrip-batches/coordinates-v3.json")
foreach($priorRoot in @('decompiled/roundtrip-candidates/coordinates-v2','decompiled/roundtrip-candidates/coordinates-v3','decompiled/roundtrip-candidates/coordinates-v4')){$prior+=@(Get-ChildItem -LiteralPath $priorRoot -Recurse -File|ForEach-Object FullName)}
$protected=@('lunar-original.jar')+$shared+$prior+$asm+$realDeps+@($j17,$jc17,$j21,$jc21,$jp21,'decompiled/roundtrip-candidates/fps-v2/alias-experiment/tools/FullStrictFacts.java')
Json "$evidence/protected-before.json" @($protected|Select-Object -Unique|ForEach-Object {Record $_})
if((Hash 'lunar-original.jar') -cne '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'){throw 'Original drift'}
if((Hash "$tools/RecoveredClassVerifier.java") -cne 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'){throw 'Oracle drift'}
$compileTools=@($shared|Where-Object {$_ -notlike '*OriginalSourceCompiler*'})+@('decompiled/roundtrip-candidates/fps-v2/alias-experiment/tools/FullStrictFacts.java',"$scope/CandidateFactsV5.java")
[void](Run "$evidence/setup" 'tools-compile' $jc21 (@('--release','21','-proc:none','-implicit:none','-encoding','UTF-8','-g:none','-classpath',$asmcp,'-d',(Abs "$build/tool-classes"))+@($compileTools|ForEach-Object {Abs $_})) ($compileTools+$asm))
[void](Run "$evidence/setup" 'worker-compile' $jc21 @('--release','8','-proc:none','-implicit:none','-encoding','UTF-8','-g:none','-d',(Abs "$build/worker-classes"),(Abs "$tools/OriginalSourceCompiler.java")) @("$tools/OriginalSourceCompiler.java"))
$config=Get-Content -Raw 'decompiled/roundtrip-candidates/coordinates-v4/namespace-config.json'|ConvertFrom-Json
$identities=Get-Content -Raw 'decompiled/roundtrip-candidates/coordinates-v3/evidence/original/class-identities.json'|ConvertFrom-Json
$original=$prefix+$biome+'$'+$member
$config.aliases+= [pscustomobject]@{original=$original;temporary=($prefix+$biome+'$BiomeRenderer');originalClassSha256=($identities|Where-Object entry -eq "$original.class").originalSha256}
Json "$scope/namespace-config.json" $config
[void](Run "$evidence/setup" 'namespace-view' $j21 @('-Xmx1024m','-classpath',$toolcp,'CompilationNamespaceView','build-view','--config',(Abs "$scope/namespace-config.json"),'--input',(Abs 'lunar-original.jar'),'--output',(Abs "$build/namespace-view"),'--tool-source',(Abs "$tools/CompilationNamespaceView.java")) @("$scope/namespace-config.json","$tools/CompilationNamespaceView.java",'lunar-original.jar'))
Fresh "$evidence/namespace-view"
Get-ChildItem -LiteralPath "$build/namespace-view" -File|Where-Object Extension -ne '.jar'|ForEach-Object {Copy-Item -LiteralPath $_.FullName -Destination "$evidence/namespace-view/$($_.Name)"}
Json "$evidence/historical-no-replay.json" ([ordered]@{acceptedV4Excluded=@(($prefix+'CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class'),($prefix+'CRRRHIIOROHIIOHRHHHRHOHIHCROHC$1.class'),($prefix+'CRRRHIIOROHIIOHRHHHRHOHIHCROHC$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class'));oldCompilerExperimentsReplayed=0;oldOracleInvocationsReplayed=0;originalJavap='Read historical v3 byte-pinned original javap rather than replaying';sourceScope='Biome complete outer/anonymous/member closure first; generic complete source if budget permits';maximumNewSourceExperiments=3;namespaceView='New material configuration adds exact biome member type binding; no original code/frame input to candidate transforms'})
Json "$evidence/setup/result.json" ([ordered]@{ready=$true;view=(Record "$build/namespace-view/view.jar");compiler=17;toolJdk=21;protectedCount=$protected.Count})
