param([string]$JavaBin = 'C:\Program Files\Eclipse Adoptium\jdk-21.0.11.10-hotspot\bin')
$ErrorActionPreference = 'Stop'
$optionRoot = (Resolve-Path (Join-Path $PSScriptRoot '../../../../../../..')).Path
$optionOut = Join-Path $optionRoot 'fabric-mod/build/locker-options-check/classes'
New-Item -ItemType Directory -Force $optionOut | Out-Null
$optionGson = Join-Path $optionRoot 'decompiled/roundtrip-candidates/render-math-v11/dependencies/gson-2.11.0.jar'
$optionSources = @(
    'cosmetics/catalog/CosmeticCatalog.java',
    'cosmetics/cloth/CosmeticRenderSettings.java',
    'cosmetics/cloth/CosmeticRenderPolicy.java',
    'cosmetics/wardrobe/LocalCosmeticCatalog.java',
    'cosmetics/wardrobe/LocalWardrobe.java',
    'menu/BridgeJson.java',
    'menu/NativeModuleSettings.java',
    'menu/LunarGlobalSettingsCatalog.java',
    'menu/WebCosmetics.java'
) | ForEach-Object { Join-Path $optionRoot ('fabric-mod/src/main/java/dev/renderhud/' + $_) }
$optionSources += Join-Path $PSScriptRoot 'WebCosmeticsCheck.java'
& (Join-Path $JavaBin 'javac.exe') --release 21 -proc:none -cp $optionGson -d $optionOut @optionSources
if ($LASTEXITCODE -ne 0) { throw 'Cosmetic provider compilation failed' }
$optionClasspath = @($optionOut, $optionGson, (Join-Path $optionRoot 'fabric-mod/src/main/resources')) -join [IO.Path]::PathSeparator
& (Join-Path $JavaBin 'java.exe') '-Djava.io.tmpdir=C:\Users\PC\AppData\Local\Temp\opencode' -cp $optionClasspath dev.renderhud.menu.WebCosmeticsCheck (Join-Path $optionRoot 'fabric-mod/build/locker-options-check/result.json')
if ($LASTEXITCODE -ne 0) { throw 'Cosmetic provider checks failed' }
