. "$PSScriptRoot/common.ps1"
if(Test-Path (Join-Path $evidence 'selection.json')){throw 'Selection exists'}
New-Item -ItemType Directory -Force $build,(Join-Path $build 'tools'),(Join-Path $build 'empty-sourcepath')|Out-Null
$names=@('COCCOICCHCIOHCHHOHOCIHOHOICIIH','RRHIROCICOCCHRIIOHHIIIOIHIRRHC','ROHRORIOICHORHHHCRCIIRRHCCCOIR')
$deps=@(
 'decompiled/roundtrip-candidates/hud-editor-v3/dependencies/lombok-1.18.30.jar',
 'decompiled/roundtrip-candidates/hud-editor-v3/dependencies/guava-33.3.1-jre.jar',
 'fabric-mod/tools/production-smoke/libraries/org/apache/commons/commons-lang3/3.17.0/commons-lang3-3.17.0.jar',
 'fabric-mod/tools/production-smoke/libraries/org/joml/joml/1.10.8/joml-1.10.8.jar',
 'fabric-mod/tools/production-smoke/libraries/org/lwjgl/lwjgl/3.3.3/lwjgl-3.3.3.jar',
 'fabric-mod/tools/production-smoke/libraries/org/lwjgl/lwjgl-opengl/3.3.3/lwjgl-opengl-3.3.3.jar'
)
$extra=@('decompiled/roundtrip-candidates/render-input-v5/evidence/composite-trial-01-source-compile-command.json','decompiled/roundtrip-candidates/render-input-v5/common.ps1','decompiled/roundtrip-candidates/fps-v3/tools/PipelineFacts.java')
$extra+=@("$jdk/bin/java.exe","$jdk/bin/javac.exe","$jdk/bin/javap.exe","$jdk/lib/modules","$jdk/release")
Pin ($deps+$extra)
$ordinary=Get-Content (Abs 'decompiled/roundtrip-candidates/ordinary-cycle-index-v5/ordinary-union-index.json') -Raw|ConvertFrom-Json
$adapted=Get-Content (Abs 'fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fifth-cycle/adapted-cycle-index/adapted-class-index.json') -Raw|ConvertFrom-Json
$baseline=@($ordinary.ordinary_entries)+@($adapted.baseline_carry.entries)
# Include every class-entry string anywhere in the complete adapted index.
$adaptedText=Get-Content (Abs 'fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fifth-cycle/adapted-cycle-index/adapted-class-index.json') -Raw
$baseline+=@([regex]::Matches($adaptedText,'"([^"\r\n]+\.class)"')|ForEach-Object {$_.Groups[1].Value})
$z=[IO.Compression.ZipFile]::OpenRead((Abs 'lunar-original.jar'))
try{
 $selected=foreach($n in $names){
  $owner="com/moonsworth/lunar/client/util/$n"
  $entries=@($z.Entries|Where-Object {$_.FullName -eq "$owner.class" -or $_.FullName.StartsWith($owner+'$')})
  if($entries.Count -eq 0){throw "Missing original $owner"}
  foreach($e in $entries){if($e.FullName -in $baseline){throw "Already accepted $($e.FullName)"}}
  $raw="decompiled/render-complete/raw/$owner.java";$dest="decompiled/roundtrip-candidates/resource-render-v6/sources/$owner.java"
  New-Item -ItemType Directory -Force ([IO.Path]::GetDirectoryName((Abs $dest)))|Out-Null
  Copy-Item (Abs $raw) (Abs $dest)
  [ordered]@{owner=$owner;source=$dest;raw_source=$raw;raw_sha256=(Hash $raw);source_sha256=(Hash $dest);original_closure=@($entries.FullName);baseline_overlap=@()}
 }
 WriteJson (Join-Path $evidence 'selection.json') ([ordered]@{schema='resource-render-selection-v6';baseline_ordinary_count=192;baseline_adapted_count=41;selected=@($selected);dependencies=$deps;hypothesis='Fresh supported complete texture-alpha, render-buffer/UV and color utility units; ordinary javac17 with genuine local dependencies. No metadata-only retry.';exclusions='Apollo; HUD/editor; all Coordinates; keyboard/input; render base/composite; accepted callbacks; third-party sources; accepted ordinary/adapted identities'})
 $owners=@('net/kyori/adventure/text/format/NamedTextColor.class','org/jetbrains/annotations/Nullable.class')
 WriteJson (Join-Path $evidence 'original-dependency-presence.json') @($owners|ForEach-Object {[ordered]@{entry=$_;count=@($z.Entries|Where-Object FullName -eq $_).Count}})
}finally{$z.Dispose()}
foreach($n in $names){InvokeMeasured "inspect-original-$n" $javap @('-classpath',(Abs 'lunar-original.jar'),'-c','-p','-s','-v',"com.moonsworth.lunar.client.util.$n") @('lunar-original.jar')}
InvokeMeasured 'compiler-version' $javac @('-version') @("$jdk/release","$jdk/lib/modules")
InvokeMeasured 'runtime-version' $java @('-version') @("$jdk/release","$jdk/lib/modules")
Write-Output ($selected|ConvertTo-Json -Depth 8)
