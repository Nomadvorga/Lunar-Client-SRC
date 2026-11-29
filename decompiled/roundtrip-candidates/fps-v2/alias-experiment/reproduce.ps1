param(
    [ValidatePattern('^[a-z0-9][a-z0-9-]*$')][string]$Run = 'alias-run-01',
    [ValidateSet(1,2)][int]$SourceExperiment = 2
)
$ErrorActionPreference = 'Stop'
$workspace = [IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../../..'))
Set-Location $workspace
$scope = 'decompiled/roundtrip-candidates/fps-v2/alias-experiment'
$durable = $scope + '/evidence/' + $Run
$build = 'fabric-mod/build/deobfuscation/roundtrip-agent-fps-v2/alias-experiment/' + $Run
$java21 = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe'
$javac21 = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/javac.exe'
$java17 = 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/java.exe'
$javac17 = 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javac.exe'
$sourceRel = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OCOIRIOIHHHOOIRICRIOCRORIIOROI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java'
$source = $scope + '/sources/' + $sourceRel
if($SourceExperiment -eq 2){$source=$scope+'/experiments/02/sources/'+$sourceRel}
$suffix=if($SourceExperiment -eq 1){''}else{'-02'}
$v2source = 'decompiled/roundtrip-candidates/fps-v2/sources/' + $sourceRel
$spec = $scope + '/spec.properties'
$helper = $scope + '/tools/CompilationAlias.java'
$worker = 'fabric-mod/tools/deobfuscation/OriginalSourceCompiler.java'
$oracle = 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'
$fastutil = 'fabric-mod/tools/production-smoke/libraries/it/unimi/dsi/fastutil/8.5.15/fastutil-8.5.15.jar'
$view = $build + '/compile-view.jar'
$raw = $build + '/raw-classes' + $suffix
$restored = $build + '/restored-classes' + $suffix
$helperClasses = $build + '/helper-classes'
$workerClasses = $build + '/worker-classes'
function Abs([string]$path) { [IO.Path]::GetFullPath((Join-Path $workspace $path)) }
function Hash([string]$path) { (Get-FileHash -LiteralPath $path -Algorithm SHA256).Hash.ToLowerInvariant() }
function FileRecord([string]$path) { [ordered]@{path=$path.Replace('\','/');sha256=(Hash $path);bytes=(Get-Item -LiteralPath $path).Length} }
function SaveJson([string]$path,$value) { $value | ConvertTo-Json -Depth 60 | Set-Content -LiteralPath $path -Encoding utf8NoBOM }
New-Item -ItemType Directory -Path $durable,$build -Force | Out-Null

# A completed receipt is never replayed. Missing receipts with an existing command
# record are intentionally blocked so an interrupted process cannot be duplicated.
function InvokeRecorded([string]$id,[string]$executable,[string[]]$parameters,[string[]]$inputs,[int[]]$allowedExit=@(0)) {
    $commandPath = $durable + '/' + $id + '-command.json'
    $receiptPath = $durable + '/' + $id + '-result.json'
    $inputRecords = @($inputs | ForEach-Object { FileRecord $_ })
    $record = [ordered]@{workingDirectory=$workspace;executable=$executable;arguments=@($parameters);inputs=$inputRecords}
    if (Test-Path -LiteralPath $receiptPath) {
        $old = Get-Content -LiteralPath $commandPath -Raw | ConvertFrom-Json
        if (($old.arguments | ConvertTo-Json -Compress) -cne ($parameters | ConvertTo-Json -Compress)) { throw ('Changed completed command: '+$id) }
        foreach ($i in $old.inputs) { if ((Hash $i.path) -ne $i.sha256) { throw ('Completed input drift: '+$i.path) } }
        $receipt = Get-Content -LiteralPath $receiptPath -Raw | ConvertFrom-Json
        if ($receipt.exitCode -notin $allowedExit) { throw ('Previously failed stage: '+$id) }
        Write-Host ($id+': retained completed exit '+$receipt.exitCode)
        return $receipt.exitCode
    }
    if (Test-Path -LiteralPath $commandPath) { throw ('Interrupted stage requires inspection, will not replay: '+$id) }
    SaveJson $commandPath $record
    $psi = [Diagnostics.ProcessStartInfo]::new()
    $psi.FileName=$executable; $psi.WorkingDirectory=$workspace; $psi.UseShellExecute=$false
    $psi.RedirectStandardOutput=$true; $psi.RedirectStandardError=$true
    foreach($p in $parameters){$psi.ArgumentList.Add($p)}
    $process=[Diagnostics.Process]::new(); $process.StartInfo=$psi
    $watch=[Diagnostics.Stopwatch]::StartNew()
    if(-not $process.Start()){throw ('Could not start '+$id)}
    $stdout=$process.StandardOutput.ReadToEndAsync(); $stderr=$process.StandardError.ReadToEndAsync()
    if(-not $process.WaitForExit(240000)){$process.Kill($true);$process.WaitForExit();throw ('Stage timed out: '+$id)}
    $out=$stdout.GetAwaiter().GetResult(); $err=$stderr.GetAwaiter().GetResult(); $watch.Stop()
    [IO.File]::WriteAllText((Abs ($durable+'/'+$id+'-stdout.log')),$out,[Text.UTF8Encoding]::new($false))
    [IO.File]::WriteAllText((Abs ($durable+'/'+$id+'-stderr.log')),$err,[Text.UTF8Encoding]::new($false))
    $exitCode=$process.ExitCode
    SaveJson $receiptPath ([ordered]@{exitCode=$exitCode;elapsedMilliseconds=$watch.ElapsedMilliseconds;stdoutSha256=(Hash ($durable+'/'+$id+'-stdout.log'));stderrSha256=(Hash ($durable+'/'+$id+'-stderr.log'))})
    foreach($i in $inputRecords){if((Hash $i.path) -ne $i.sha256){throw ('Input changed during stage: '+$i.path)}}
    Write-Host ($id+': exit '+$exitCode)
    if($exitCode -notin $allowedExit){throw ('Stage failed: '+$id+'; see saved stderr')}
    return $exitCode
}

$expectedOriginal = '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'
$expectedOracle = 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'
if((Hash 'lunar-original.jar') -ne $expectedOriginal -or (Hash $oracle) -ne $expectedOracle){throw 'Original/oracle differ from measured v2 inputs'}
$depRecords=Get-Content -LiteralPath ($scope+'/evidence/dependencies.json') -Raw | ConvertFrom-Json
foreach($d in $depRecords){if((Hash $d.copy) -ne $d.sha256){throw ('ASM dependency drift: '+$d.copy)}}
$asmPaths=@($depRecords | ForEach-Object { Abs $_.copy })
$asmClasspath=$asmPaths -join [IO.Path]::PathSeparator

# v2 has no Boolean-option import: change exactly its two qualified type uses.
# Crucially, never replace that owner's text as a prefix inside the settings type.
$from='com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'
$to='recovery.compileview.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'
$originalSource=[IO.File]::ReadAllText((Abs $v2source))
$fieldType=$from+' OORHHRHRRHCRROICOOCICIORCHOHHI'
$constructor='new '+$from+'('
if(([regex]::Matches($originalSource,[regex]::Escape($fieldType))).Count -ne 1 -or ([regex]::Matches($originalSource,[regex]::Escape($constructor))).Count -ne 1){throw 'Option type-use anchors are not exact'}
$aliasedSource=$originalSource.Replace($fieldType,$to+' OORHHRHRRHCRROICOOCICIORCHOHHI').Replace($constructor,'new '+$to+'(')
if($SourceExperiment -eq 2){
    $oldCall='oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(this.OORHHRHRRHCRROICOOCICIORCHOHHI);'
    $newCall='oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(new com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.HHIICHROIRHHCIRCIIOCOOHICCRIOC<?>[]{this.OORHHRHRRHCRROICOOCICIORCHOHHI});'
    if(([regex]::Matches($aliasedSource,[regex]::Escape($oldCall))).Count -ne 1){throw 'Original array-overload source anchor is not exact'}
    $aliasedSource=$aliasedSource.Replace($oldCall,$newCall)
}
$settingsLine=@($originalSource.Split("`n") | Where-Object { $_ -match '^    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC\(' })[0]
if(-not $aliasedSource.Contains($settingsLine)){throw 'Settings canonical type changed'}
if(Test-Path -LiteralPath $source){if([IO.File]::ReadAllText((Abs $source)) -cne $aliasedSource){throw 'Existing alias source differs; do not overwrite an experiment'}}
else{New-Item -ItemType Directory -Path (Split-Path -Parent $source) -Force | Out-Null;[IO.File]::WriteAllText((Abs $source),$aliasedSource,[Text.UTF8Encoding]::new($false))}
SaveJson ($durable+'/source-change'+$suffix+'.json') ([ordered]@{experiment=$SourceExperiment;v2Source=(FileRecord $v2source);aliasSource=(FileRecord $source);changedTypeUses=2;from=$from;to=$to;settingsMethodLinePreserved=$settingsLine;explicitOriginalArrayOverload=($SourceExperiment -eq 2);arrayJustification=if($SourceExperiment -eq 2){'Original FPS settings method PCs 1-11 creates a one-element HHIICHROIRHHCIRCIIOCOOHICCRIOC[]; PC12/CP30 calls exactly the array-only overload. CFR single-argument varargs spelling is ambiguous once its types resolve. Experiment 2 makes that original array construction explicit; no absent method, guessed behavior, package-prefix change, or dependency stub.'}else{$null};note='v2 has no Option import. Only the two qualified Option type uses are rebound to the alias. The longer settings-group canonical type is byte-for-byte unchanged.'})
New-Item -ItemType Directory -Path $helperClasses,$workerClasses -Force | Out-Null
[void](InvokeRecorded '01-javac-version' $javac17 @('-version') @($javac17))
[void](InvokeRecorded '02-helper-compile' $javac17 @('-J-Xmx768m','--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-classpath',$asmClasspath,'-d',(Abs $helperClasses),(Abs $helper)) (@($helper,$spec,$javac17)+@($depRecords | ForEach-Object copy)))
[void](InvokeRecorded '03-worker-compile' $javac21 @('-J-Xmx768m','--release','8','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-d',(Abs $workerClasses),(Abs $worker)) @($worker,$javac21))
$helperClasspath=(Abs $helperClasses)+[IO.Path]::PathSeparator+$asmClasspath
[void](InvokeRecorded '04-build-view' $java21 @('-Xmx768m','-classpath',$helperClasspath,'CompilationAlias','build-view','--spec',(Abs $spec),'--input',(Abs 'lunar-original.jar'),'--output',(Abs $view),'--evidence',(Abs ($durable+'/view'))) @('lunar-original.jar',$spec,$helper))
New-Item -ItemType Directory -Path $raw,($build+'/empty-sourcepath') -Force | Out-Null
$compilerArguments=@('-proc:none','-implicit:none','-encoding','UTF-8','-g:none','--release','17','-sourcepath',(Abs ($build+'/empty-sourcepath')),'-classpath',((Abs $view)+[IO.Path]::PathSeparator+(Abs $fastutil)),'-d',(Abs $raw),(Abs $source))
$argumentFile=$durable+'/compiler-worker'+$suffix+'.args'
$argumentBytes=[Text.Encoding]::UTF8.GetBytes(($compilerArguments -join [char]0))
if(Test-Path -LiteralPath $argumentFile){if([Convert]::ToHexString([IO.File]::ReadAllBytes((Abs $argumentFile))) -cne [Convert]::ToHexString($argumentBytes)){throw 'Compiler argument drift'}}else{[IO.File]::WriteAllBytes((Abs $argumentFile),$argumentBytes)}
SaveJson ($durable+'/javac-arguments'+$suffix+'.json') $compilerArguments
$hidden='com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC,com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'
$compileExit=InvokeRecorded ('05-source-compile'+$suffix) $java17 @('-Xmx768m','-classpath',(Abs $workerClasses),'OriginalSourceCompiler','--arguments',(Abs $argumentFile),'--source-count','1','--hidden-classes',$hidden) @($source,$view,$fastutil,$argumentFile,$worker,$java17) @(0,1)
$rawClasses=@(Get-ChildItem -LiteralPath $raw -Recurse -File -Filter '*.class')
if($rawClasses.Count -eq 0){throw ('No target class emitted; compile exit '+$compileExit+'; source experiment '+$SourceExperiment+' retained')}
[void](InvokeRecorded ('06-restore-types'+$suffix) $java21 @('-Xmx768m','-classpath',$helperClasspath,'CompilationAlias','restore','--spec',(Abs $spec),'--input',(Abs $raw),'--output',(Abs $restored),'--evidence',(Abs ($durable+'/restore'+$suffix))) (@($spec,$helper)+@($rawClasses | ForEach-Object FullName)))
foreach($kind in @('raw','restored')){
    $classes=if($kind -eq 'raw'){$raw}else{$restored}
    $comparison=$build+'/'+$kind+$suffix+'-strict-full.json'
    $stage=if($kind -eq 'raw'){'07-oracle-raw'+$suffix}else{'08-oracle-restored'+$suffix}
    $classInputs=@(Get-ChildItem -LiteralPath $classes -Recurse -File -Filter '*.class' | ForEach-Object FullName)
    [void](InvokeRecorded $stage $java21 @('-Xmx768m',(Abs $oracle),'--original',(Abs 'lunar-original.jar'),'--recompiled',(Abs $classes),'--output',(Abs $comparison)) (@($oracle,'lunar-original.jar')+$classInputs) @(0,1))
    $strict=Get-Content -LiteralPath $comparison -Raw | ConvertFrom-Json
    if($strict.selected -ne $classInputs.Count){throw 'Oracle did not compare every emitted class'}
    if(@($strict.original_only).Count -ne $strict.original_only_count){throw 'Original-only list count inconsistent'}
    $strict.PSObject.Properties.Remove('original_only')
    $strict | Add-Member -NotePropertyName original_only_list_omitted -NotePropertyValue $true
    SaveJson ($durable+'/'+$kind+$suffix+'-strict.json') $strict
}
$rawStrict=Get-Content -LiteralPath ($durable+'/raw'+$suffix+'-strict.json') -Raw | ConvertFrom-Json
$restoredStrict=Get-Content -LiteralPath ($durable+'/restored'+$suffix+'-strict.json') -Raw | ConvertFrom-Json
$preserved=Get-Content -LiteralPath ($scope+'/evidence/preserved-v2-before.json') -Raw | ConvertFrom-Json
$preservation=foreach($p in $preserved){$h=Hash $p.path;if($h -ne $p.sha256){throw ('Preexisting v2 artifact changed: '+$p.path)};[ordered]@{path=$p.path;beforeSha256=$p.sha256;afterSha256=$h;unchanged=$true}}
SaveJson ($durable+'/preservation.json') $preservation
if((Hash 'lunar-original.jar') -ne $expectedOriginal -or (Hash $oracle) -ne $expectedOracle){throw 'Protected original/oracle changed'}
$allInputPaths=@('lunar-original.jar',$oracle,$worker,$v2source,$source,$spec,$helper,$fastutil,$java21,$javac21,$java17,$javac17)+@($depRecords | ForEach-Object copy)
SaveJson ($durable+'/inputs.json') @($allInputPaths | ForEach-Object {FileRecord $_})
$buildFiles=@(Get-ChildItem -LiteralPath $build -Recurse -File)
SaveJson ($durable+'/build-outputs.json') @($buildFiles | ForEach-Object {FileRecord $_.FullName})
$summary=[ordered]@{schema='fps-compiler-adaptation-proof-v1';status='COMPILED_RESTORED_MEASURED';plainOriginalNameJavacMatchClaim=$false;sourceExperiments=$SourceExperiment;compileExit=$compileExit;rawSelected=$rawStrict.selected;rawMatched=$rawStrict.matched;rawMismatched=$rawStrict.mismatched;rawUnresolved=$rawStrict.unresolved;restoredSelected=$restoredStrict.selected;restoredMatched=$restoredStrict.matched;restoredMismatched=$restoredStrict.mismatched;restoredUnresolved=$restoredStrict.unresolved;restoredSelectedScopeMatches=$restoredStrict.selected_scope_matches;originalJarSha256=(Hash 'lunar-original.jar');viewJar=(FileRecord $view);source=(FileRecord $source);allPreexistingV2ArtifactsUnchanged=$true;preservedArtifactCount=$preserved.Count;oracle=(FileRecord $oracle);build=$build;rawDifferences=$rawStrict.results;restoredDifferences=$restoredStrict.results;limits=@('Compile-only class view is never a runtime artifact.','Generated types are restored with only the inverse type binding; no method names, flags, code or frames are copied from the original.','Every raw and restored class is compared by the same unchanged strict oracle against lunar-original.jar.','The oracle retains at most its existing first 40 differing facts per class; it was not weakened.','Only original_only names are omitted from durable strict reports; exact counts and full-build report hashes remain.')}
SaveJson ($durable+'/summary.json') $summary
Write-Output ('Saved '+$durable+'/summary.json; compile='+$compileExit+'; raw='+$rawStrict.selected+' selected/'+$rawStrict.matched+' matched; restored='+$restoredStrict.selected+' selected/'+$restoredStrict.matched+' matched.')
