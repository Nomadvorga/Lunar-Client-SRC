$ErrorActionPreference = 'Stop'
$root = (Resolve-Path (Join-Path $PSScriptRoot '../../..')).Path
$scope = $PSScriptRoot
$evidence = Join-Path $scope 'evidence/proof-01'
$build = Join-Path $root 'fabric-mod/build/deobfuscation/roundtrip-agent-events-v4'
foreach ($dir in @($evidence,$build)) {
 if ((Test-Path $dir) -and @(Get-ChildItem -LiteralPath $dir -Force).Count -gt 0) { throw "Fresh empty output required: $dir" }
 New-Item -ItemType Directory -Path $dir -Force | Out-Null
}
function Hash($p) { (Get-FileHash -LiteralPath $p -Algorithm SHA256).Hash.ToLowerInvariant() }
function Save($p,$v) { $v | ConvertTo-Json -Depth 100 | Set-Content -LiteralPath $p -Encoding utf8NoBOM }
function Relative($p) { [IO.Path]::GetRelativePath($root,$p).Replace('\','/') }
$jar = Join-Path $root 'lunar-original.jar'
if ((Hash $jar) -ne '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441') { throw 'Wrong original JAR.' }
$prior = @('decompiled/roundtrip-candidates/events','decompiled/roundtrip-candidates/events-v2','decompiled/roundtrip-candidates/events-v3')
$protected = @($jar)
foreach ($dir in $prior) { $protected += @(Get-ChildItem (Join-Path $root $dir) -Recurse -File | ForEach-Object FullName) }
$protected += @(Get-ChildItem (Join-Path $root 'fabric-mod/tools/deobfuscation') -File | ForEach-Object FullName)
$protected += @('THIRD-CYCLE.md','events.md','events-v2.md','events-v3.md','compiler-namespace-view.md','frame-liveness.md' | ForEach-Object { Join-Path $root "fabric-mod/docs/deobfuscation/roundtrip/$_" } | Where-Object { Test-Path $_ })
$protected += @(Get-ChildItem (Join-Path $root 'fabric-mod/tools/deobfuscation/roundtrip-batches') -Filter 'events*.json' | ForEach-Object FullName)
$deps = @('decompiled/roundtrip-candidates/events/dependencies/lombok-1.18.30.jar','fabric-mod/tools/production-smoke/libraries/it/unimi/dsi/fastutil/8.5.15/fastutil-8.5.15.jar') | ForEach-Object { Join-Path $root $_ }
$asm = @(Get-ChildItem (Join-Path $root 'decompiled/roundtrip-candidates/events-v3/dependencies') -Filter '*.jar' | Sort-Object Name | ForEach-Object FullName)
$asm += 'C:/Users/PC/.gradle/caches/modules-2/files-2.1/org.ow2.asm/asm-analysis/9.8/b9747a320844b6cb1eacd90d8ecfd260a16c01d3/asm-analysis-9.8.jar'
$protected += $deps + $asm
Save (Join-Path $evidence 'protected-before.json') @($protected | Sort-Object -Unique | ForEach-Object { [ordered]@{ path=$_; sha256=(Hash $_); bytes=(Get-Item $_).Length } })
Save (Join-Path $evidence 'paths.json') ([ordered]@{ root=$root; scope=$scope; evidence=$evidence; build=$build; original=$jar; dependencies=@($deps); asm=@($asm) })
$pkg='com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO'
$bus='CRRRHIIOROHIIOHRHHHRHOHIHCROHC'; $listener='ICOIIRIRRICCHHCCHRIHCHIROCOOHO'; $pending='CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
$plain = Join-Path $scope "plain/$pkg"
$adapted = Join-Path $scope "adapted/$pkg"
New-Item -ItemType Directory -Path $plain,$adapted | Out-Null
$listenerSource = @"
package com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO;

import java.util.function.Consumer;

// Native record probe: components name the two EXISTING original accessors.
// Original obfuscated fields/bootstrap labels and absent Record attribute remain unresolved.
public record $listener<T>(int priority, Consumer<T> CCOHOHHOORIICIHOICHORCHOHORHOR) {
}
"@
[IO.File]::WriteAllText((Join-Path $plain "$listener.java"),$listenerSource,[Text.UTF8Encoding]::new($false))
[IO.File]::WriteAllText((Join-Path $adapted "$listener.java"),$listenerSource,[Text.UTF8Encoding]::new($false))
$busInput = Join-Path $root "decompiled/roundtrip-candidates/events-v3/sources/$pkg/$bus.java"
$originalText = [IO.File]::ReadAllText($busInput)
$text = $originalText
$start = $text.IndexOf('    protected static final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<T extends ')
$end = $text.IndexOf('    public static enum OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {',$start)
if ($start -lt 0 -or $end -lt 0) { throw 'Missing exact pending record boundaries.' }
$record = @"
    // Native record representation; no extra component accessors are introduced.
    protected record $pending<T extends com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO>(
            boolean HOIHHHORRROHCRHICCIRIHCOHOCCCR,
            Class<T> HIIOOOHRHIORIOHCIROICORICICCIH,
            Consumer<T> CCOHOHHOORIICIHOICHORCHOHORHOR,
            int priority) {
    }

"@
$text=$text.Substring(0,$start)+$record+$text.Substring($end)
$fields = [ordered]@{
 'ICCICRCIHHHHOICIRCOORHIOOORROO'='HOIHHHORRROHCRHICCIRIHCOHOCCCR'
 'ORIROOCCIOCOHCHRHIIOCRCRHCHHRH'='HIIOOOHRHIORIOHCIROICORICICCIH'
 'HOIOORHRCIIIOIHRRCOIRIRHICCOCR'='CCOHOHHOORIICIHOICHORCHOHORHOR'
 'RHHOIRRHRIIRRHOCOHCHRRRIHRHORH'='priority'
}
$patches = @([ordered]@{ kind='NATIVE_RECORD_REPRESENTATION'; input=(Relative $busInput); originalLineRange='479-524'; addedOriginalMembers=0; componentFieldNamesChanged=$fields; originalRecordAttributeAbsent=$true })
foreach ($old in $fields.Keys) {
 $needle='.'+$old
 $count=([regex]::Matches($text,[regex]::Escape($needle))).Count
 $text=$text.Replace($needle,'.'+$fields[$old])
 $patches+= [ordered]@{kind='PENDING_DIRECT_FIELD_IDENTITY_ADAPTATION';from=$old;to=$fields[$old];typeUseCount=$count;accessChangedToMethodCall=$false}
}
$from='com.moonsworth.lunar.client.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC'
$to='recovery.eventsv4.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC'
$replace=@(@("Optional<$from>","Optional<$to>"),@("$from`::","$to`::"),@("$from.OCOIRIOIHHHOOIRICRIOCRORIIOROI(","$to.OCOIRIOIHHHOOIRICRIOCRORIIOROI("))
$aliasCount=0
foreach($pair in $replace){$aliasCount+=([regex]::Matches($text,[regex]::Escape($pair[0]))).Count;$text=$text.Replace($pair[0],$pair[1])}
if($aliasCount -ne 4){throw "Unexpected dynamic listener type use count: $aliasCount"}
$patches += [ordered]@{kind='EXACT_TYPE_NAMESPACE';from=$from;to=$to;sourceUses=$aliasCount}
$sneaky='    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Throwable throwable, Class<'
if(([regex]::Matches($text,[regex]::Escape($sneaky))).Count -ne 1){throw 'Sneaky target not unique.'}
$text=$text.Replace($sneaky,"    @lombok.SneakyThrows`n"+$sneaky)
$patches += [ordered]@{kind='LOMBOK_SNEAKY_THROWS_PROCESSOR';method='CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Throwable,Class)V';throwsContractChanged=$false;helperAdded=$false;expectedCatchAll='Original javap handler 0..71 -> 74, athrow 76';localDependency=(Relative $deps[0])}
[IO.File]::WriteAllText((Join-Path $adapted "$bus.java"),$text,[Text.UTF8Encoding]::new($false))
Save (Join-Path $evidence 'source-patches.json') $patches
# Explicit textual before/after evidence for all authored Java sources, without Git.
Save (Join-Path $evidence 'source-before-after.json') ([ordered]@{ busInput=[ordered]@{path=(Relative $busInput);sha256=(Hash $busInput);text=$originalText};busOutput=[ordered]@{path=(Relative (Join-Path $adapted "$bus.java"));sha256=(Hash (Join-Path $adapted "$bus.java"));text=$text};listenerInput=[ordered]@{path="decompiled/roundtrip-candidates/events-v3/sources/$pkg/$listener.java";text=[IO.File]::ReadAllText((Join-Path $root "decompiled/roundtrip-candidates/events-v3/sources/$pkg/$listener.java"))};listenerOutput=$listenerSource })
$aliasOriginals=@('com/moonsworth/lunar/client/IHRRIHORRHOCOIOROOCIHROHHCOIRH/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC','com/moonsworth/lunar/client/IHRRIHORRHOCOIOROOCIHROHHCOIRH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC','com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/ICOIIRIRRICCHHCCHRIHCHIROCOOHO')
$aliases=@();$originalInputs=Join-Path $build 'original-inputs';New-Item -ItemType Directory -Path $originalInputs | Out-Null
$selected=@("$pkg/$bus.class","$pkg/$bus`$$pending.class","$pkg/$bus`$OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class","$pkg/$listener.class","$pkg/$pending.class")+@($aliasOriginals|ForEach-Object{"$_.class"})
$zip=[IO.Compression.ZipFile]::OpenRead($jar)
try {
 $entries=foreach($entry in $selected) {
  $z=$zip.GetEntry($entry);if($null -eq $z){throw "Missing entry $entry"}
  $dest=Join-Path $originalInputs $entry;New-Item -ItemType Directory -Path (Split-Path $dest) -Force|Out-Null
  $s=$z.Open();$o=[IO.File]::Create($dest);try{$s.CopyTo($o)}finally{$s.Dispose();$o.Dispose()}
  [ordered]@{entry=$entry;sha256=(Hash $dest);bytes=(Get-Item $dest).Length}
 }
 foreach($owner in $aliasOriginals){$temp='recovery/eventsv4/'+($owner.Split('/')[-1]);$aliases+=[ordered]@{original=$owner;temporary=$temp;originalClassSha256=(Hash (Join-Path $originalInputs "$owner.class"))}}
}finally{$zip.Dispose()}
Save (Join-Path $evidence 'original-entry-hashes.json') @($entries)
Save (Join-Path $scope 'namespace.json') ([ordered]@{schemaVersion=1;originalJarSha256=(Hash $jar);aliases=$aliases})
$manifest=[ordered]@{schema='original-roundtrip-batch-v1';id='events-v4-native-listener-record-probe';release=17;sourceRoot='decompiled/roundtrip-candidates/events-v4/plain';sources=@("$pkg/$listener.java");classpath=@('lunar-original.jar');hiddenClasspathClasses=@()}
Save (Join-Path $root 'fabric-mod/tools/deobfuscation/roundtrip-batches/events-v4.json') $manifest
Save (Join-Path $evidence 'experiment-plan.json') ([ordered]@{maximumNewSourceExperiments=3;planned=@([ordered]@{id='01-plain-listener';sources=1;kind='ORDINARY_JAVAC_NATIVE_RECORD_PROBE';addsOriginalMembers=$false},[ordered]@{id='02-adapted-eventbus';sources=2;kind='NAMESPACE_AND_RECORD_REPRESENTATION_PLUS_LOMBOK_PROCESSOR';addsOriginalMembers=$false});prior24and22ErrorTrialsReplayed=$false;originalClientsExecuted=$false;network=$false;git=$false;gradle=$false})
Write-Output "Initialized $scope and new build root. Protected $($protected.Count) input occurrences."
