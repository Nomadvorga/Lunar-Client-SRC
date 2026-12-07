$ErrorActionPreference='Stop'
$project=(Get-Location).Path
$prism='C:/Users/PC/AppData/Roaming/PrismLauncher'
$destination=Join-Path $project 'build/web-restoration-checks-20261207-final/prism-baseline'
if (Test-Path -LiteralPath $destination) { throw 'Prism baseline already exists' }
[void][IO.Directory]::CreateDirectory((Join-Path $destination 'game/mods'))
Copy-Item -LiteralPath "$prism/instances/Моя/minecraft/mods/fabric-api-0.119.4+1.21.4.jar" -Destination "$destination/game/mods/fabric-api.jar"
$base=[Collections.Generic.List[string]]::new()
foreach ($line in [IO.File]::ReadAllLines((Join-Path $project 'tools/production-smoke/run/0.19.5/full/launch.args'))) { if ($line.Trim()) { $base.Add([string]($line|ConvertFrom-Json)) } }
$classpathIndex=$base.IndexOf('-cp')+1
$classpath=@($base[$classpathIndex].Split(';') | ForEach-Object {
    $entry=$_.Replace('\','/')
    $entry=$entry.Replace('D:/projects/mod/fabric-mod/tools/production-smoke/',($project.Replace('\','/')+'/tools/production-smoke/'))
    if ($entry -match '/net/fabricmc/fabric-loader/') { $entry="$prism/libraries/net/fabricmc/fabric-loader/0.20.1/fabric-loader-0.20.1.jar" }
    if ($entry -match '/net/fabricmc/sponge-mixin/') { $entry="$prism/libraries/net/fabricmc/sponge-mixin/0.17.5+mixin.0.8.7/sponge-mixin-0.17.5+mixin.0.8.7.jar" }
    if (-not (Test-Path -LiteralPath $entry)) { throw "Missing baseline dependency: $entry" }
    $entry
})
$base[$classpathIndex]=$classpath -join ';'
$base[$base.IndexOf('--gameDir')+1]=Join-Path $destination 'game'
$base[0]='-Xmx4196M'
$base.InsertRange(1,[string[]]@('-Xms512M','-Duser.language=en','-XX:+UseZGC','-XX:+AlwaysPreTouch','--add-modules','jdk.incubator.vector'))
$file=Join-Path $destination 'launch.args'
[IO.File]::WriteAllLines($file,[string[]]($base|ForEach-Object {'"'+$_.Replace('\','\\').Replace('"','\"')+'"'}))
@{java='Microsoft 25.0.1';loader='0.20.1';mixin='0.17.5+mixin.0.8.7';fabricApi='0.119.4+1.21.4';jvmArgs='-Duser.language=en -XX:+UseZGC -XX:+AlwaysPreTouch --add-modules jdk.incubator.vector';memory='512–4196 MiB';provenance='Offline isolated baseline matching selected Prism components and JVM settings; no user gameDir or account used';apiSha256=(Get-FileHash -LiteralPath "$destination/game/mods/fabric-api.jar" -Algorithm SHA256).Hash.ToLowerInvariant()}|ConvertTo-Json|Set-Content -LiteralPath "$destination/components.json" -Encoding utf8NoBOM
Write-Output $file
