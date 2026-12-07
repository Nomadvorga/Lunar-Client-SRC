param([int]$Width = 1920, [int]$Height = 1080, [string]$JavaHome = $env:JAVA_HOME)
$ErrorActionPreference = 'Stop'
$project = [IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../..'))
$jdk = if ($JavaHome) { Join-Path $JavaHome 'bin' } else { Split-Path (Get-Command javac).Source }
$output = Join-Path $env:LOCALAPPDATA ('Temp/opencode/frame-performance-' + [Guid]::NewGuid().ToString('N'))
[IO.Directory]::CreateDirectory($output) | Out-Null
$minecraft = Get-ChildItem -Recurse (Join-Path $project '.gradle/loom-cache/minecraftMaven') -Filter '*.jar' |
    Where-Object { $_.Name -match '^minecraft-(clientOnly|common)-' } |
    Select-Object -ExpandProperty FullName
$dependencies = (Get-Content -Raw (Join-Path $project '.gradle/loom-cache/remapClasspath.txt')).Trim()
$natives = @($dependencies -split ';' | Where-Object { $_ -match '[\\/]org.lwjgl[\\/]' } | ForEach-Object {
    Get-ChildItem -Recurse (Split-Path (Split-Path $_)) -Filter '*-natives-windows.jar' | Select-Object -ExpandProperty FullName
})
$classpath = ($minecraft -join ';') + ';' + $dependencies + ';' + ($natives -join ';')
$sources = @(Get-ChildItem (Join-Path $project 'src/client/java/dev/renderhud/client/web') -Filter '*.java' |
    Select-Object -ExpandProperty FullName)
$sources += Join-Path $project 'src/main/java/dev/renderhud/menu/WebFrameColors.java'
$sources += Join-Path $PSScriptRoot 'FramePerformanceChecks.java'
& (Join-Path $jdk 'javac.exe') --release 21 -proc:none -encoding UTF-8 -cp $classpath -d $output @sources
if ($LASTEXITCODE -ne 0) { throw 'Frame performance helper compilation failed' }
& (Join-Path $jdk 'java.exe') '-XX:-CreateCoredumpOnCrash' '-Xmx768m' -cp ($output + ';' + $classpath) dev.renderhud.client.web.FramePerformanceChecks $Width $Height
if ($LASTEXITCODE -ne 0) { throw 'Frame performance checks failed' }
