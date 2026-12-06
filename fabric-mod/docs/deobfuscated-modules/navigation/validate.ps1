param([string] $Project = (Resolve-Path "$PSScriptRoot/../../..").Path,
      [string] $HostClasses = (Join-Path $env:LOCALAPPDATA 'Temp/opencode/lunar-hud-compile'))
$ErrorActionPreference = 'Stop'
$validation = Join-Path $env:LOCALAPPDATA 'Temp/opencode/navigation-validation'
[IO.Directory]::CreateDirectory($validation) | Out-Null
$cache = Join-Path $env:USERPROFILE '.gradle/caches'
$minecraft = @(Get-ChildItem "$Project/.gradle/loom-cache/minecraftMaven" -Recurse -File -Filter '*.jar' | ForEach-Object FullName)
$api = @(Get-ChildItem "$Project/.gradle/loom-cache/remapped_mods" -Recurse -File -Filter '*.jar' | Where-Object Name -NotMatch 'sources|javadoc' | ForEach-Object FullName)
$libraries = @(Get-ChildItem "$cache/modules-2/files-2.1" -Recurse -File -Filter '*.jar' | Where-Object Name -NotMatch 'sources|javadoc' | ForEach-Object FullName)
$manifest = Get-Content "$cache/fabric-loom/1.21.4/mojang_minecraft_info.json" -Raw | ConvertFrom-Json
$pinned = @($manifest.libraries | ForEach-Object {
    $coordinate = $_.name.Split(':')
    $root = "$cache/modules-2/files-2.1/" + $coordinate[0] + '/' + $coordinate[1] + '/' + $coordinate[2]
    Get-ChildItem $root -Recurse -File -Filter '*.jar' -ErrorAction SilentlyContinue | Where-Object Name -NotMatch 'sources|javadoc' | ForEach-Object FullName
})
if (!(Test-Path "$HostClasses/dev/renderhud/deobfuscated/evidence/ModuleEvidence.class")) {
    throw 'Pass -HostClasses pointing to the actual combined native javac output for the root evidence harness; no stand-ins are generated.'
}
$classpath = ($minecraft + $api + @($HostClasses) + $pinned + $libraries) -join ';'
$sources = @(Get-ChildItem "$Project/src/client/java/dev/renderhud/deobfuscated/navigation" -Recurse -File -Filter '*.java' | ForEach-Object FullName)
foreach ($portable in @('api', 'core', 'modules/minimap', 'modules/waypoints', 'modules/markers', 'modules/worldeditcui', 'modules/waila', 'modules/itemtracker', 'modules/tntcountdown')) {
    $sources += @(Get-ChildItem "$Project/src/main/java/dev/lunarmodules/$portable" -Recurse -File -Filter '*.java' | ForEach-Object FullName)
}
foreach ($relative in @('src/client/java/dev/renderhud/deobfuscated/ModuleBridge.java', 'src/client/java/dev/renderhud/deobfuscated/PortableModuleRegistry.java', 'src/main/java/dev/renderhud/deobfuscated/PortableSettings.java', 'src/client/java/dev/renderhud/inventorypack/render/PortableDrawContext.java', 'src/client/java/dev/renderhud/inventorypack/render/PortableTextures.java', 'src/client/java/dev/renderhud/inventorypack/render/NativeItemStack.java', 'src/main/java/dev/renderhud/menu/LunarShapeGeometry.java', 'src/main/java/dev/renderhud/menu/ModBrowserLayout.java', 'src/main/java/dev/renderhud/menu/LocalModuleRegistry.java')) { $sources += "$Project/$relative" }
$sources += "$PSScriptRoot/NavigationAdapterCheck.java", "$PSScriptRoot/NavigationRuntimePrep.java"
$sources += "$Project/src/client/java/dev/renderhud/deobfuscated/evidence/ModuleEvidence.java", "$Project/src/client/java/dev/renderhud/deobfuscated/evidence/EvidenceWorld.java"
function Write-Argfile([string] $File, [string[]] $Arguments) {
    $escaped = $Arguments | ForEach-Object { '"' + $_.Replace('\', '/').Replace('"', '\"') + '"' }
    [IO.File]::WriteAllLines($File, $escaped)
}
Write-Argfile "$validation/javac.args" (@('--release', '21', '-encoding', 'UTF-8', '-proc:none', '-classpath', $classpath, '-d', "$validation/classes") + $sources)
& javac "@$validation/javac.args"
if ($LASTEXITCODE -ne 0) { throw "Navigation javac failed: $LASTEXITCODE" }
Write-Output "Navigation isolated javac PASS ($($sources.Count) sources, no Gradle or client launch)."
Write-Argfile "$validation/prepare.args" (@('-classpath', "$validation/classes;$classpath", 'dev.renderhud.deobfuscated.navigation.NavigationRuntimePrep', "$validation/runtime-minecraft") + $minecraft)
& java "@$validation/prepare.args"
if ($LASTEXITCODE -ne 0) { throw "Named runtime preparation failed: $LASTEXITCODE" }
$runtimeMinecraft = @($minecraft | ForEach-Object { Join-Path "$validation/runtime-minecraft" ([IO.Path]::GetFileName($_)) })
$runtime = (@("$validation/classes") + $runtimeMinecraft + $api + @($HostClasses) + $pinned + $libraries) -join ';'
Write-Argfile "$validation/java.args" @('-classpath', $runtime, 'dev.renderhud.deobfuscated.navigation.NavigationAdapterCheck')
& java "@$validation/java.args"
if ($LASTEXITCODE -ne 0) { throw "Navigation adapter checks failed: $LASTEXITCODE" }
