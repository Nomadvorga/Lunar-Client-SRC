. "$PSScriptRoot/common.ps1"
foreach($p in @($build,$evidence)){
    if(Test-Path $p){if(@(Get-ChildItem -LiteralPath $p -Force).Count){throw "Nonempty setup state requires receipt-driven continuation: $p"}}
    else{Fresh $p}
}
$protected=@('lunar-original.jar',"$tools/OriginalSourceCompiler.java","$tools/OriginalRoundtrip.java","$tools/RecoveredClassVerifier.java","$tools/CompilationNamespaceView.java","$tools/RestoreSyntheticMethodNames.java","$tools/PruneDeadFrameLocals.java","$tools/roundtrip-batches/coordinates-v3.json",'decompiled/roundtrip-candidates/fps-v2/alias-experiment/tools/FullStrictFacts.java','fabric-mod/docs/deobfuscation/roundtrip/THIRD-CYCLE.md','fabric-mod/docs/deobfuscation/roundtrip/coordinates-v3.md')+$asm+$realDeps+@($j17,$jc17,$j21,$jc21,$jp21)
$protected+=@(Get-ChildItem -LiteralPath 'decompiled/roundtrip-candidates/coordinates-v3' -File -Recurse | ForEach-Object FullName)
Json "$evidence/protected-before.json" @($protected|Select-Object -Unique|ForEach-Object {Record $_})
Json "$evidence/restart-receipt.json" ([ordered]@{cancelledCommand="& 'decompiled/roundtrip-candidates/coordinates-v4/setup.ps1'";backgroundId='sh_2280e84d9001rubTLwsznH3kwO';state='cancelled by server restart';observedState='Only empty build/evidence directories existed; no command receipts, compiled tools, view or source trials';completedMeasurementsRepeated=0;recovery='Continue preparation from the empty directories; no completed process repeated'})
if((Hash 'lunar-original.jar') -cne '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'){throw 'Original drift'}
if((Hash "$tools/RecoveredClassVerifier.java") -cne 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'){throw 'Oracle drift'}
Fresh "$build/tool-classes";Fresh "$build/worker-classes"
[void](Run "$evidence/setup" '01-javac17-version' $jc17 @('-version'))
[void](Run "$evidence/setup" '02-java17-version' $j17 @('-version'))
[void](Run "$evidence/setup" '03-java21-version' $j21 @('-version'))
$shared=@("$tools/CompilationNamespaceView.java","$tools/RestoreSyntheticMethodNames.java","$tools/PruneDeadFrameLocals.java","$tools/RecoveredClassVerifier.java",'decompiled/roundtrip-candidates/fps-v2/alias-experiment/tools/FullStrictFacts.java')
[void](Run "$evidence/setup" '04-tools-compile' $jc21 (@('-J-Xmx768m','--release','21','-proc:none','-implicit:none','-encoding','UTF-8','-g:none','-classpath',$asmcp,'-d',(Abs "$build/tool-classes"))+@($shared|ForEach-Object {Abs $_})) ($shared+$asm))
[void](Run "$evidence/setup" '05-worker-compile' $jc21 @('--release','8','-proc:none','-implicit:none','-encoding','UTF-8','-g:none','-d',(Abs "$build/worker-classes"),(Abs "$tools/OriginalSourceCompiler.java")) @("$tools/OriginalSourceCompiler.java"))
$identities=Get-Content -Raw 'decompiled/roundtrip-candidates/coordinates-v3/evidence/original/class-identities.json'|ConvertFrom-Json
$alias='com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'
$visibility='com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
$config=[ordered]@{schemaVersion=1;originalJarSha256=(Hash 'lunar-original.jar');aliases=@([ordered]@{original=$alias;temporary='recovery/compileview/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO';originalClassSha256=($identities|Where-Object entry -eq "$alias.class").originalSha256});visibility=@([ordered]@{owner=$visibility;name='RRHOIIORCCIIIOHRICCCOIRCCORIII';descriptor='()Lcom/moonsworth/lunar/client/ORHHHIOORROROCCHCIRHHCIHHHIHRC/HRIIORRRCCIIHRRIOHOHHIHROCIOHI;';expectedOriginalClassSha256=($identities|Where-Object entry -eq "$visibility.class").originalSha256})}
Json "$scope/namespace-config.json" $config
[void](Run "$evidence/setup" '06-namespace-view' $j21 @('-Xmx1024m','-classpath',$toolcp,'CompilationNamespaceView','build-view','--config',(Abs "$scope/namespace-config.json"),'--input',(Abs 'lunar-original.jar'),'--output',(Abs "$build/namespace-view"),'--tool-source',(Abs "$tools/CompilationNamespaceView.java")) @("$scope/namespace-config.json","$tools/CompilationNamespaceView.java",'lunar-original.jar'))
Fresh "$evidence/namespace-view"
Get-ChildItem -LiteralPath "$build/namespace-view" -File | Where-Object Extension -ne '.jar' | ForEach-Object {Copy-Item -LiteralPath $_.FullName -Destination "$evidence/namespace-view/$($_.Name)"}
Fresh "$evidence/original-javap"
foreach($r in @($identities|Where-Object {$_.entry -like "$prefix*"})){
    $name=[IO.Path]::GetFileNameWithoutExtension($r.entry)
    [void](Run "$evidence/original-javap" $name $jp21 @('-p','-c','-s','-v','-classpath',(Abs 'lunar-original.jar'),$r.entry.Substring(0,$r.entry.Length-6).Replace('/','.')) @('lunar-original.jar'))
}
Json "$evidence/original-identities.json" $identities
Json "$evidence/setup-result.json" ([ordered]@{status='SETUP_READY';actualCompiler=17;actualLauncher=21;originalSha256=(Hash 'lunar-original.jar');view=(Record "$build/namespace-view/view.jar");sharedSourcesModified=$false;namespace=(Get-Content -Raw "$build/namespace-view/summary.json"|ConvertFrom-Json)})
Json "$evidence/protected-after-setup.json" @(Check-Protected)
