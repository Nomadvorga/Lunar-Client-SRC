. './decompiled/roundtrip-candidates/apollo-common-v9/Evidence.ps1'
$build=Join-Path $script:Root 'fabric-mod/build/apollo-common-v9'
if(Test-Path $build) { throw 'Owned build already exists' }
New-Item -ItemType Directory -Path $build | Out-Null
$r=Invoke-Proof '01-original-enum-javap' 'C:/Program Files/Eclipse Adoptium/jdk-8.0.492.9-hotspot/bin/javap.exe' @('-classpath',(Join-Path $script:Root 'lunar-original.jar'),'-p','-v','-c','com.lunarclient.apollo.client.version.MinecraftVersion') 'original enum static inspection only'
$r | ConvertTo-Json -Depth 10
Get-Content (Join-Path $script:Own 'evidence/processes/01-original-enum-javap/stdout.txt') -Tail 230
Get-Command rg | Select-Object -ExpandProperty Source
foreach($p in @('decompiled/roundtrip-candidates/apollo-common-v3','decompiled/roundtrip-candidates/apollo-common-v4','decompiled/roundtrip-candidates/apollo-common-v5','decompiled/roundtrip-candidates/apollo-common-v6','decompiled/roundtrip-candidates/apollo-common-v7')) { if(Test-Path $p) { Get-ChildItem $p -File | Select-Object -ExpandProperty FullName } }
