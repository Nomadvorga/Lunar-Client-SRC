. (Join-Path $PSScriptRoot 'common.ps1')
AssertUnsealed
if((Test-Path $sourceRoot) -or (Test-Path $proof) -or (Test-Path $evidence)){throw 'Preparation already started; inspect rather than replay.'}
$moduleSources=@(
 'module/beam/BeamModuleImpl.java','module/border/BorderModuleImpl.java','module/chat/ChatModuleImpl.java',
 'module/coloredfire/ColoredFireModuleImpl.java','module/cooldown/CooldownModuleImpl.java','module/cosmetic/CosmeticModuleImpl.java',
 'module/entity/EntityModuleImpl.java','module/glow/GlowModuleImpl.java','module/hologram/HologramModuleImpl.java',
 'module/limb/LimbModuleImpl.java','module/modsettings/ModSettingModuleImpl.java','module/nametag/NametagModuleImpl.java',
 'module/nickhider/NickHiderModuleImpl.java','module/notification/NotificationModuleImpl.java','module/packetenrichment/PacketEnrichmentImpl.java',
 'module/paynow/PayNowModuleImpl.java','module/richpresence/RichPresenceModuleImpl.java','module/serverlink/ServerLinkModuleImpl.java',
 'module/staffmod/StaffModModuleImpl.java','module/team/TeamModuleImpl.java','module/tebex/TebexModuleImpl.java',
 'module/title/TitleModuleImpl.java','module/tntcountdown/TntCountdownModuleImpl.java','module/vignette/VignetteModuleImpl.java',
 'module/waypoint/WaypointModuleImpl.java')
$supportSources=@('module/packetenrichment/raytrace/MissResult.java','module/packetenrichment/raytrace/RayTraceResult.java',
 'command/type/LunarClientCommand.java','stats/metadata/PlatformMetadata.java','version/ApolloVersion.java',
 'version/ApolloVersionManager.java','network/ApolloNetworkManager.java','api/ApolloHttpManager.java')
$sources=@(($moduleSources+$supportSources) | ForEach-Object {'com/lunarclient/apollo/'+$_})
if($sources.Count -ne 33 -or @($sources|Sort-Object -Unique).Count -ne 33){throw 'Frozen 33-source bound differs.'}
if((Hash $original) -ne '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441' -or (Hash $verifier) -ne 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'){throw 'Protected input differs.'}
$previous=@(foreach($scope in @('apollo-public','apollo-public-v2','apollo-public-v3','apollo-public-v4')){
    $priorRoot=Join-Path $root ('decompiled/roundtrip-candidates/'+$scope+'/sources')
    Get-ChildItem $priorRoot -Recurse -Filter '*.java' | ForEach-Object {$_.FullName.Substring($priorRoot.Length+1).Replace('\','/')}
}) | Sort-Object -Unique
if(@($sources | Where-Object {$_ -in $previous -or $_ -match '/(option|common|math|mods|event)/'}).Count){throw 'Historical retry or exclusive allocation violation.'}
$baselineRoot=Join-Path $root 'fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fourth-cycle'
$ordinaryPath=Join-Path $baselineRoot 'cumulative-ledger.json'
$adaptedPath=Join-Path $baselineRoot 'adapted-class-index.json'
$ordinary=@((Get-Content $ordinaryPath -Raw|ConvertFrom-Json -Depth 100).structurally_matched_entries_any_batch)
$adapted=@((Get-Content $adaptedPath -Raw|ConvertFrom-Json -Depth 100).classes.entry)
if($ordinary.Count -ne 155 -or $adapted.Count -ne 23 -or @($adapted|Where-Object {$_ -in $ordinary}).Count){throw 'Frozen 155/23 baseline differs.'}
New-Item -ItemType Directory -Force $sourceRoot,$proof,$evidence,(Join-Path $evidence 'trials') | Out-Null
SaveJson ([ordered]@{schema='apollo-api-v5-selection-v1';sourceCount=33;compilerExperimentLimit=3;additionalRegisteredSubsetLimit=1;groups=[ordered]@{modules=@($moduleSources|ForEach-Object {'com/lunarclient/apollo/'+$_});support=@($supportSources|ForEach-Object {'com/lunarclient/apollo/'+$_})};previousTestedSources=$previous;ordinaryBaselineEntries=$ordinary;adaptedBaselineEntries=$adapted;selectionReason='New concrete module protobuf packet producers/receivers plus remaining ray-trace, command, metadata, HTTP, network and version API paths. All files are previously untested; exclude option/common/math/event packages and old failures.'}) (Join-Path $owned 'selection.json')
$archive=[IO.Compression.ZipFile]::OpenRead($original)
try {
 $historical=@($archive.Entries|Where-Object {$_.FullName -match '^com/lunarclient/apollo/mods/impl/.*\.class$'}|ForEach-Object {$_.FullName})
 if($historical.Count -ne 92){throw 'Historical holder count differs.'}
 $records=@(foreach($source in $sources){
    $raw=Join-Path $rawRoot $source; $target=Join-Path $sourceRoot $source
    New-Item -ItemType Directory -Force (Split-Path $target)|Out-Null
    Copy-Item -LiteralPath $raw -Destination $target
    $stem=$source.Substring(0,$source.Length-5)
    $classes=@($archive.Entries|Where-Object {$_.FullName -eq ($stem+'.class') -or ($_.FullName.StartsWith($stem+'$') -and $_.FullName.EndsWith('.class'))}|Sort-Object FullName|ForEach-Object {
      $stream=$_.Open();$memory=[IO.MemoryStream]::new()
      try{$stream.CopyTo($memory);$bytes=$memory.ToArray()}finally{$stream.Dispose();$memory.Dispose()}
      $major=[int]$bytes[6]*256+[int]$bytes[7]
      if($major -ne 52){throw ('Actual JDK8 split invalid for '+$_.FullName)}
      [ordered]@{entry=$_.FullName;binaryName=$_.FullName.Substring(0,$_.FullName.Length-6).Replace('/','.');sha256=[Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($bytes)).ToLowerInvariant();major=$major}
    })
    if(-not ($stem+'.class' -in $classes.entry) -or @($classes.entry|Where-Object {$_ -in $ordinary -or $_ -in $adapted -or $_ -in $historical}).Count){throw 'Missing original closure or baseline overlap.'}
    [ordered]@{source=$source;rawPath=(Relative $raw);candidatePath=(Relative $target);rawSha256=(Hash $raw);candidateSha256=(Hash $target);rawUnchanged=(Hash $raw) -eq (Hash $target);originalClasses=$classes}
 })
}finally{$archive.Dispose()}
$inputPaths=@($original,$verifier,$runner,$lombok,$javac,$javap,$java,$ordinaryPath,$adaptedPath)+@($records|ForEach-Object {Join-Path $root $_.rawPath})+@('decompiled/roundtrip-candidates/cycle-v5-coordination/README.md','fabric-mod/docs/deobfuscation/roundtrip/apollo-public.md','fabric-mod/docs/deobfuscation/roundtrip/apollo-public-v2.md','fabric-mod/docs/deobfuscation/roundtrip/apollo-public-v3.md','fabric-mod/docs/deobfuscation/roundtrip/apollo-public-v4.md'|ForEach-Object {Join-Path $root $_})
$protected=@($inputPaths|Sort-Object -Unique|ForEach-Object {[ordered]@{path=if($_.StartsWith($root)){Relative $_}else{$_};sha256=(Hash $_)}})
SaveJson ([ordered]@{schema='apollo-api-v5-preparation-v1';measuredAtUtc=[DateTime]::UtcNow.ToString('o');sourceEvidence=$records;originalClassCount=@($records|ForEach-Object {$_.originalClasses}).Count;protectedInputsBefore=$protected;historicalHolderEntries=$historical;javacVersion=@(& $javac -version 2>&1|ForEach-Object {$_.ToString()});javaVersion=@(& $java -version 2>&1|ForEach-Object {$_.ToString()});readOnlyExplorationFailures=@('One PowerShell foreach pipeline parse failed before any measurement (exit1); corrected read used collected array.','A read-only optional AGENTS.md lookup returned exit1 for absent files; no AGENTS.md found at checked ancestor locations.');limits=@('At most three new compiler experiments plus one complete passing registered subset.','No old compiler/oracle/fixture replay; no original/candidate target code loading or execution.','Only actual JDK8 candidate compilation; JDK21 launches unchanged tools.','No dependencies counted as source recovery; no original attributes removed; no stubs/downloads/hidden classpath/output grafts.')}) (Join-Path $evidence 'preparation.json')
$disassembly=Disassemble $original @($records|ForEach-Object {$_.originalClasses.binaryName}) (Join-Path $evidence 'original-jdk8-verbose.txt')
SaveJson ([ordered]@{schema='apollo-api-v5-original-inspection-v1';command=$disassembly;typeAnnotationLines=@(Select-String -LiteralPath (Join-Path $evidence 'original-jdk8-verbose.txt') -Pattern '^    Runtime(Invisible|Visible)TypeAnnotations:'|ForEach-Object {$_.LineNumber});sourceJustification='Byte-identical CFR0.152 raw source copies; complete original top-level/nested/synthetic closure inventoried and fully disassembled before compilation. No repair applied.'}) (Join-Path $evidence 'original-inspection.json')
Write-Output ('preparedSources='+$sources.Count+' originalClasses='+@($records|ForEach-Object {$_.originalClasses}).Count)
