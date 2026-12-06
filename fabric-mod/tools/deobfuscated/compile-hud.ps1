param()
$ErrorActionPreference = 'Stop'
$project = (Resolve-Path (Join-Path $PSScriptRoot '../..')).Path
$scratch = 'C:/Users/PC/AppData/Local/Temp/opencode/lunar-hud-compile'
New-Item -ItemType Directory -Force -Path $scratch | Out-Null
$named = Get-ChildItem -LiteralPath "$project/.gradle-user/caches/fabric-loom/minecraftMaven/net/minecraft" -Recurse -File -Filter '*.jar' | Where-Object { $_.FullName -notmatch 'intermediary' }
$fabric = Get-ChildItem -LiteralPath "$project/.gradle/loom-cache/remapped_mods" -Recurse -File -Filter '*.jar' | Where-Object { $_.Name -notmatch 'sources' }
$dependencies = Get-ChildItem -LiteralPath "$project/.gradle-user/caches/modules-2/files-2.1" -Recurse -File -Filter '*.jar' | Where-Object { $_.Name -notmatch '(sources|javadoc)' -and $_.FullName -notmatch 'net.fabricmc.fabric-api' }
$classpath = (@($named.FullName) + @($fabric.FullName) + @($dependencies.FullName) + @("$project/build/classes/java/main")) -join ';'
$sources = @('src/main/java/dev/renderhud/deobfuscated/PortableSettings.java','src/client/java/dev/renderhud/deobfuscated/ModuleBridge.java','src/client/java/dev/renderhud/deobfuscated/PortableModuleRegistry.java','src/client/java/dev/renderhud/inventorypack/render/PortableDrawContext.java','src/client/java/dev/renderhud/inventorypack/render/NativeItemStack.java','src/client/java/dev/renderhud/inventorypack/render/PortableTextures.java') | ForEach-Object { Join-Path $project $_ }
$sources += @(Get-ChildItem -LiteralPath "$project/src/client/java/dev/renderhud/deobfuscated/hud" -Recurse -File -Filter '*.java' | ForEach-Object { $_.FullName })
foreach ($module in @('api','core','render')) {
    $directory = "$project/../modules-deobf/$module/src/main/java"
    if (Test-Path -LiteralPath $directory) { $sources += @(Get-ChildItem -LiteralPath $directory -Recurse -File -Filter '*.java' | ForEach-Object { $_.FullName }) }
}
foreach ($module in @('horse-stats','item-counter','pack-display','potion-effects','saturation','stopwatch','totem-counter','keystrokes','pvp-info','team-view','momentum')) {
    $sources += @(Get-ChildItem -LiteralPath "$project/../modules-deobf/modules/$module/src/main/java" -Recurse -File -Filter '*.java' | ForEach-Object { $_.FullName })
}
$arguments = @('--release','21','-proc:none','-Xmaxerrs','100','-classpath',('"'+$classpath.Replace('\','/')+'"'),'-d',('"'+$scratch+'"')) + @($sources | ForEach-Object { '"'+$_.Replace('\','/')+'"' })
$argPath = Join-Path $scratch 'javac.args'
[System.IO.File]::WriteAllLines($argPath, $arguments)
& 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/javac.exe' ('@'+$argPath)
exit $LASTEXITCODE
