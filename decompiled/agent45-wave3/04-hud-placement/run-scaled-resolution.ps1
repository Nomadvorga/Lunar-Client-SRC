$ErrorActionPreference = 'Stop'
$root = (Resolve-Path (Join-Path $PSScriptRoot '..\..\..')).Path
$task = (Resolve-Path $PSScriptRoot).Path
$javaHome = 'C:\Program Files\Eclipse Adoptium\jdk-21.0.11.10-hotspot'
$java = Join-Path $javaHome 'bin\java.exe'
$javac = Join-Path $javaHome 'bin\javac.exe'
$source = Join-Path $root 'decompiled/render-complete/readable/com/moonsworth/lunar/client/util/IICICHCOORCHOCOHHHRIICIRCOOROC.java'
$sourceRoot = Join-Path $task 'inputs/scaled-resolution/source'
$sourcePath = Join-Path $sourceRoot 'com/moonsworth/lunar/client/util/IICICHCOORCHOCOHHHRIICIRCOOROC.java'
$toolBuild = Join-Path $task 'evidence/tool-build'
$roundtripClass = Join-Path $toolBuild 'OriginalRoundtrip.class'
$manifest = Join-Path $task 'inputs/scaled-resolution/manifest.json'
$output = Join-Path $root 'fabric-mod/build/agent45-wave3/04-hud-placement/scaled-resolution'
$commands = Join-Path $task 'evidence/commands'
$lombok = Join-Path $root 'decompiled/roundtrip-candidates/hud-editor-v3/dependencies/lombok-1.18.30.jar'

New-Item -ItemType Directory -Force -Path (Split-Path $sourcePath), $toolBuild, $commands | Out-Null
Copy-Item -LiteralPath $source -Destination $sourcePath -Force

$manifestObject = [ordered]@{
    schema = 'original-roundtrip-batch-v1'
    id = 'hud-scaled-resolution'
    release = 8
    sourceRoot = $task.Substring($root.Length + 1).Replace('\', '/') + '/inputs/scaled-resolution/source'
    sources = @('com/moonsworth/lunar/client/util/IICICHCOORCHOCOHHHRIICIRCOOROC.java')
    classpath = @('lunar-original.jar', $lombok.Substring($root.Length + 1).Replace('\', '/'))
}
$manifestObject | ConvertTo-Json -Depth 8 | Set-Content -Encoding utf8 $manifest

& $javac -proc:none -implicit:none -encoding UTF-8 -d $toolBuild (Join-Path $root 'fabric-mod/tools/deobfuscation/OriginalRoundtrip.java')
if ($LASTEXITCODE -ne 0) { throw "OriginalRoundtrip compilation failed: $LASTEXITCODE" }

if (Test-Path -LiteralPath $output) { throw "Output already exists: $output" }
$log = Join-Path $commands 'scaled-resolution-roundtrip.log'
$args = @(
    '-cp', $toolBuild,
    'OriginalRoundtrip',
    '--workspace-root', $root,
    '--manifest', $manifest,
    '--output', $output,
    '--javac', $javac,
    '--timeout-seconds', '180'
)
& $java @args 1> $log 2>&1
$exitCode = $LASTEXITCODE
$receipt = [ordered]@{
    executable = $java
    arguments = $args
    exit = $exitCode
    log = $log.Substring($root.Length + 1).Replace('\', '/')
    log_sha256 = (Get-FileHash -Algorithm SHA256 -LiteralPath $log).Hash.ToLowerInvariant()
    manifest_sha256 = (Get-FileHash -Algorithm SHA256 -LiteralPath $manifest).Hash.ToLowerInvariant()
    source_sha256 = (Get-FileHash -Algorithm SHA256 -LiteralPath $sourcePath).Hash.ToLowerInvariant()
}
$receipt | ConvertTo-Json -Depth 8 | Set-Content -Encoding utf8 (Join-Path $commands 'scaled-resolution-roundtrip.json')
if ($exitCode -ne 0) { throw "OriginalRoundtrip failed: $exitCode" }
Write-Output "Scaled-resolution roundtrip completed: $output"
