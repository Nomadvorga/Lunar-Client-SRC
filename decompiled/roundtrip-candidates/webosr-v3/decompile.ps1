param([string]$Cfr = 'C:/Users/PC/Documents/Codex/2026-08-10/c-users-pc-appdata-roaming-prismlauncher/work/tools/cfr.jar')
$ErrorActionPreference = 'Stop'
$repo = (Resolve-Path (Join-Path $PSScriptRoot '../../..')).Path
$jar = Join-Path $repo 'fabric-mod/tools/web-runtime/runtime/webosr.jar'
$out = Join-Path $PSScriptRoot 'raw/cfr'
if (Test-Path $out) { throw 'Raw output already exists; preserve it rather than decompiling again.' }
[void](New-Item $out -ItemType Directory -Force)
$launcher = 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/java.exe'
$argsCfr = @('-Xmx512m','-jar',$Cfr,$jar,'--outputdir',$out,'--silent','true')
@{tool=$Cfr; tool_sha256=(Get-FileHash $Cfr -Algorithm SHA256).Hash.ToLowerInvariant(); launcher=$launcher; arguments=$argsCfr; original_jar=$jar; original_jar_sha256=(Get-FileHash $jar -Algorithm SHA256).Hash.ToLowerInvariant(); reused_sources_found=$false; source_search=@('decompiled/**/com/moonsworth/webosr/**/*.java','ui-recovery/**/com/moonsworth/webosr/**/*.java')} | ConvertTo-Json -Depth 6 | Set-Content (Join-Path $PSScriptRoot 'decompilation-command.json') -Encoding utf8
& $launcher @argsCfr 2>&1 | Set-Content (Join-Path $PSScriptRoot 'raw/cfr.log') -Encoding utf8
$code=$LASTEXITCODE
@{exit_code=$code; java_sources=@(Get-ChildItem $out -Filter '*.java' -Recurse).Count} | ConvertTo-Json | Set-Content (Join-Path $PSScriptRoot 'raw/result.json') -Encoding utf8
if ($code -ne 0) { throw "CFR failed: $code" }
Get-Content (Join-Path $PSScriptRoot 'raw/result.json')
