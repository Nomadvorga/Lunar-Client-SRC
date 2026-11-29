param([Parameter(Mandatory=$true)][ValidatePattern('^[a-zA-Z0-9_-]+$')][string]$Run)
$ErrorActionPreference = 'Stop'
$root = (Resolve-Path (Join-Path $PSScriptRoot '../../..')).Path
$scope = $PSScriptRoot
$evidence = Join-Path $scope "evidence/$Run"
if (Test-Path $evidence) { throw 'Fresh run label required; completed calls must not be replayed.' }
New-Item -ItemType Directory -Path $evidence | Out-Null
$java17 = 'C:\Program Files\Eclipse Adoptium\jdk-17.0.19.10-hotspot\bin\java.exe'
$javac17 = 'C:\Program Files\Eclipse Adoptium\jdk-17.0.19.10-hotspot\bin\javac.exe'
$javap17 = 'C:\Program Files\Eclipse Adoptium\jdk-17.0.19.10-hotspot\bin\javap.exe'
$java21 = 'C:\Program Files\Eclipse Adoptium\jdk-21.0.11.10-hotspot\bin\java.exe'
$jar = Join-Path $root 'lunar-original.jar'
$toolClasses = Join-Path $evidence 'tool-classes'
$empty = Join-Path $evidence 'empty-sourcepath'
New-Item -ItemType Directory -Path $toolClasses,$empty | Out-Null
function Save-Json($Path, $Value) { $Value | ConvertTo-Json -Depth 100 | Set-Content -LiteralPath $Path -Encoding utf8NoBOM }
function Hash($Path) { (Get-FileHash -LiteralPath $Path -Algorithm SHA256).Hash.ToLowerInvariant() }
function Invoke-Recorded([string]$Name,[string]$Executable,[string[]]$Arguments) {
    $base = Join-Path $evidence $Name
    if (Test-Path "$base-command.json") { throw "Command receipt exists: $Name" }
    Save-Json "$base-command.json" ([ordered]@{ executable=$Executable; executableSha256=(Hash $Executable); arguments=$Arguments; workingDirectory=$root })
    $info = [Diagnostics.ProcessStartInfo]::new()
    $info.FileName=$Executable; $info.WorkingDirectory=$root; $info.UseShellExecute=$false
    $info.RedirectStandardOutput=$true; $info.RedirectStandardError=$true
    foreach ($arg in $Arguments) { [void]$info.ArgumentList.Add($arg) }
    $process = [Diagnostics.Process]::new(); $process.StartInfo=$info
    $started=[DateTimeOffset]::UtcNow; [void]$process.Start()
    $stdout=$process.StandardOutput.ReadToEndAsync(); $stderr=$process.StandardError.ReadToEndAsync()
    $process.WaitForExit()
    $stdoutText=$stdout.GetAwaiter().GetResult(); $stderrText=$stderr.GetAwaiter().GetResult()
    [IO.File]::WriteAllText("$base-stdout.log",$stdoutText,[Text.UTF8Encoding]::new($false))
    [IO.File]::WriteAllText("$base-stderr.log",$stderrText,[Text.UTF8Encoding]::new($false))
    $result=[ordered]@{ exitCode=$process.ExitCode; startedUtc=$started.ToString('o'); finishedUtc=[DateTimeOffset]::UtcNow.ToString('o'); stdoutSha256=(Hash "$base-stdout.log"); stderrSha256=(Hash "$base-stderr.log") }
    Save-Json "$base-result.json" $result
    Write-Host "$Name exit=$($process.ExitCode)"
    return $process.ExitCode
}
function Compare-Every-Class([string]$Name,[string]$Classes) {
    $files=@(Get-ChildItem -LiteralPath $Classes -Recurse -Filter '*.class' -File)
    $entries=@($files | ForEach-Object { [IO.Path]::GetRelativePath($Classes,$_.FullName).Replace('\','/') } | Sort-Object)
    $inventory=@($files | ForEach-Object { [ordered]@{ entry=[IO.Path]::GetRelativePath($Classes,$_.FullName).Replace('\','/'); bytes=$_.Length; sha256=(Hash $_.FullName) } })
    Save-Json (Join-Path $evidence "$Name-emitted.json") $inventory
    if ($files.Count -eq 0) { Save-Json (Join-Path $evidence "$Name-comparison.json") ([ordered]@{ emitted=0; compared=0; strictOracleInvoked=$false; status='NO_EMITTED_CLASSES'; differences=$null }); return }
    $report = Join-Path $evidence "$Name-strict-full.json"
    $exit=Invoke-Recorded "$Name-strict" $java21 @('-Xmx768m','-cp',$toolClasses,'RecoveredClassVerifier','--original',$jar,'--recompiled',$Classes,'--output',$report)
    if ($exit -gt 1) { throw "Strict oracle failed: $Name" }
    $data=Get-Content -LiteralPath $report -Raw | ConvertFrom-Json -AsHashtable
    $reported=@($data.results | ForEach-Object { $_.entry } | Sort-Object)
    if (($entries -join "`n") -ne ($reported -join "`n")) { throw "Emitted/reported class mismatch: $Name" }
    $data.original_only_count=$data.original_only.Count
    $data.Remove('original_only')
    $data.emitted_entries=$entries
    $data.every_emitted_class_reported=$true
    Save-Json (Join-Path $evidence "$Name-strict.json") $data
    Remove-Item -LiteralPath $report
    $exit=Invoke-Recorded "$Name-all-facts" $java21 @('-Xmx768m','-cp',$toolClasses,'FullStrictFacts',$jar,$Classes,(Join-Path $evidence "$Name-all-facts.json"),$Name)
    if ($exit -ne 0) { throw "Full parser supplement failed: $Name" }
    $exit=Invoke-Recorded "$Name-metadata" $java21 @('-Xmx768m','-cp',$toolClasses,'InspectMetadata',$Classes)
    if ($exit -ne 0) { throw "Metadata read failed: $Name" }
}
function Compile-Selected([string]$Name,[hashtable]$Manifest,[string]$SourceRoot,[string[]]$Classpath) {
    $dir=Join-Path $evidence $Name; $classes=Join-Path $dir 'classes'
    New-Item -ItemType Directory -Path $dir,$classes | Out-Null
    $sources=@($Manifest.sources | ForEach-Object { Join-Path $SourceRoot $_ })
    $argsList=@('-proc:none','-implicit:none','-encoding','UTF-8','-g:none','--release','17','-sourcepath',$empty,'-classpath',($Classpath -join ';'),'-d',$classes)+$sources
    $argsPath=Join-Path $dir 'compiler-arguments.nul'
    [IO.File]::WriteAllText($argsPath,($argsList -join [char]0),[Text.UTF8Encoding]::new($false))
    Save-Json (Join-Path $dir 'compiler-arguments.json') $argsList
    Save-Json (Join-Path $dir 'selected-inputs.json') ([ordered]@{ sourceFiles=@($sources | ForEach-Object { [ordered]@{ path=$_; sha256=(Hash $_) } }); dependencies=@($Classpath | ForEach-Object { [ordered]@{path=$_;sha256=(Hash $_)} }); argumentFileSha256=(Hash $argsPath); manifest=$Manifest })
    $hidden=@($Manifest.hiddenClasspathClasses | Where-Object { -not [string]::IsNullOrEmpty($_) })
    if ($hidden.Count -gt 0) {
        $exit=Invoke-Recorded "$Name-compile" $java17 @('-Xmx768m','-cp',$toolClasses,'OriginalSourceCompiler','--arguments',$argsPath,'--source-count',[string]$sources.Count,'--hidden-classes',($hidden -join ','))
    } else {
        $quoted=@($argsList | ForEach-Object { '"'+$_.Replace('\','\\').Replace('"','\"')+'"' })
        $argsText=Join-Path $dir 'compiler.args'; [IO.File]::WriteAllLines($argsText,$quoted,[Text.UTF8Encoding]::new($false))
        $exit=Invoke-Recorded "$Name-compile" $javac17 @('-J-Xmx768m',"@$argsText")
    }
    Compare-Every-Class $Name $classes
    $diagnostics=Get-Content (Join-Path $evidence "$Name-compile-stderr.log") -Raw
    $count=([regex]::Matches($diagnostics,': error:')).Count
    Save-Json (Join-Path $dir 'result.json') ([ordered]@{ exitCode=$exit; reportedErrorDiagnostics=$count; emittedClasses=@(Get-ChildItem $classes -Recurse -File -Filter '*.class').Count; sourceInventoryPreserved=$true })
    return $classes
}

[void](Invoke-Recorded 'javac17-version' $javac17 @('-version'))
[void](Invoke-Recorded 'java17-version' $java17 @('-version'))
[void](Invoke-Recorded 'java21-version' $java21 @('-version'))
$asm=@(Get-ChildItem (Join-Path $scope 'dependencies') -Filter '*.jar' | Sort-Object Name | ForEach-Object FullName)
$tools=@((Join-Path $root 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'),(Join-Path $root 'fabric-mod/tools/deobfuscation/OriginalSourceCompiler.java'))+@(Get-ChildItem (Join-Path $scope 'tools') -Filter '*.java' | Sort-Object Name | ForEach-Object FullName)
Save-Json (Join-Path $evidence 'tool-inputs.json') @($tools+$asm | ForEach-Object { [ordered]@{path=$_;sha256=(Hash $_)} })
$exit=Invoke-Recorded 'build-tools' $javac17 (@('-J-Xmx768m','--release','17','-proc:none','-implicit:none','-cp',($asm -join ';'),'-d',$toolClasses)+$tools)
if ($exit -ne 0) { throw 'Tool compilation failed.' }

$pkg='com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO'
$bus='CRRRHIIOROHIIOHRHHHRHOHIHCROHC'; $pending='CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'; $phase='OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'
$originalEntries=@("$pkg/$bus.class","$pkg/$bus`$$pending.class","$pkg/$bus`$$phase.class","$pkg/ICOIIRIRRICCHHCCHRIHCHIROCOOHO.class",'com/moonsworth/lunar/client/IHRRIHORRHOCOIOROOCIHROHHCOIRH/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.class','com/moonsworth/lunar/client/IHRRIHORRHOCOIOROOCIHROHHCOIRH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class','com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/ICOIIRIRRICCHHCCHRIHCHIROCOOHO.class')
$originals=Join-Path $evidence 'original-inputs'
$zip=[IO.Compression.ZipFile]::OpenRead($jar)
try {
    $index=foreach($entry in $originalEntries) {
        $z=$zip.GetEntry($entry); if($null -eq $z){throw "Missing original: $entry"}
        $dest=Join-Path $originals $entry; New-Item -ItemType Directory -Force -Path (Split-Path $dest) | Out-Null
        $stream=$z.Open(); $file=[IO.File]::Create($dest); try {$stream.CopyTo($file)} finally {$file.Dispose();$stream.Dispose()}
        [ordered]@{entry=$entry;sha256=(Hash $dest);bytes=(Get-Item $dest).Length}
    }
} finally {$zip.Dispose()}
Save-Json (Join-Path $evidence 'original-entry-hashes.json') $index
[void](Invoke-Recorded 'original-metadata' $java21 @('-Xmx768m','-cp',$toolClasses,'InspectMetadata',$originals))
$originalFiles=@($originalEntries | ForEach-Object { Join-Path $originals $_ })
[void](Invoke-Recorded 'original-javap' $javap17 (@('-J-Xmx768m','-p','-v','-c','-s')+$originalFiles))

$manifest=Get-Content (Join-Path $root 'fabric-mod/tools/deobfuscation/roundtrip-batches/events-v3.json') -Raw | ConvertFrom-Json -AsHashtable
$cp=@($manifest.classpath | ForEach-Object { Join-Path $root $_ })
[void](Compile-Selected '01-plain-dispatcher' $manifest (Join-Path $root $manifest.sourceRoot) $cp)

$view=Join-Path $evidence 'compile-view.jar'
$exit=Invoke-Recorded 'build-alias-view' $java21 @('-Xmx768m','-cp',(($toolClasses)+ ';' + ($asm -join ';')),'EventAlias','view',$jar,$view,(Join-Path $evidence 'view-audit'))
if($exit -ne 0){throw 'Alias view construction failed.'}
$aliasRoot=Join-Path $evidence 'adapted-sources'
$source=Join-Path $root ($manifest.sourceRoot+'/'+$manifest.sources[0])
$aliasSource=Join-Path $aliasRoot $manifest.sources[0]
New-Item -ItemType Directory -Force -Path (Split-Path $aliasSource) | Out-Null
$text=[IO.File]::ReadAllText($source)
$from='com.moonsworth.lunar.client.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC'
$to='recovery.eventsv3.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC'
$replacements=@(@("Optional<$from>","Optional<$to>"),@("$from`::","$to`::"),@("$from.OCOIRIOIHHHOOIRICRIOCRORIIOROI(","$to.OCOIRIOIHHHOOIRICRIOCRORIIOROI("))
$replacementCount=0
foreach($pair in $replacements){$replacementCount+=([regex]::Matches($text,[regex]::Escape($pair[0]))).Count;$text=$text.Replace($pair[0],$pair[1])}
if($replacementCount -ne 4){throw "Unexpected alias-source type-use count: $replacementCount"}
[IO.File]::WriteAllText($aliasSource,$text,[Text.UTF8Encoding]::new($false))
$adapted=@{}+$manifest; $adapted.classpath=@($view)+$cp[1..($cp.Count-1)];$adapted.sourceRoot=$aliasRoot;$adapted.id='events-v3-separate-required-type-alias'
Save-Json (Join-Path $evidence 'adapted-experiment.json') ([ordered]@{ kind='COMPILER_ADAPTATION_NOT_ORDINARY_MANIFEST'; originalType=$from;aliasType=$to;rewrittenSourceTypeUses=$replacementCount;methodsRenamed=$false;flagsChanged=$false;manifest=$adapted })
$adaptedClasses=Compile-Selected '02-adapted-dispatcher' $adapted $aliasRoot $adapted.classpath
# Always perform inverse generated-type restoration, including an explicit zero-class receipt.
$restored=Join-Path $evidence '02-restored-classes'
$exit=Invoke-Recorded '02-restore-generated' $java21 @('-Xmx768m','-cp',(($toolClasses)+ ';' + ($asm -join ';')),'EventAlias','restore',$adaptedClasses,$restored,(Join-Path $evidence 'restore-audit'))
if($exit -ne 0){throw 'Generated inverse restoration failed.'}
Compare-Every-Class '02-restored-dispatcher' $restored

$enumManifest=Get-Content (Join-Path $scope 'manifests/enum-subset.json') -Raw | ConvertFrom-Json -AsHashtable
$enumCp=@($enumManifest.classpath | ForEach-Object {Join-Path $root $_})
$enumClasses=Compile-Selected '03-plain-enum-subset' $enumManifest (Join-Path $root $enumManifest.sourceRoot) $enumCp
$emitted=@(Get-ChildItem $enumClasses -Recurse -File -Filter '*.class' | ForEach-Object FullName)
if($emitted.Count -gt 0){[void](Invoke-Recorded '03-plain-enum-javap' $javap17 (@('-J-Xmx768m','-p','-v','-c','-s')+$emitted))}

$toolOutputs=@(Get-ChildItem $toolClasses -Recurse -File | ForEach-Object {[ordered]@{path=[IO.Path]::GetRelativePath($root,$_.FullName).Replace('\','/');sha256=(Hash $_.FullName);bytes=$_.Length}})
Save-Json (Join-Path $evidence 'tool-output-hashes.json') $toolOutputs
Write-Host "Completed exactly three target-source experiments under $evidence"
