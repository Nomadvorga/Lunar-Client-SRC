$ErrorActionPreference = 'Stop'
$root = (Resolve-Path (Join-Path $PSScriptRoot '../../..')).Path
$owned = $PSScriptRoot
$proof = Join-Path $root 'fabric-mod/build/deobfuscation/roundtrip-agent-apollo-public-v4'
$evidence = Join-Path $owned 'evidence'
$sourceRoot = Join-Path $owned 'sources'
$rawRoot = Join-Path $root 'decompiled/render-complete/raw'
$original = Join-Path $root 'lunar-original.jar'
$lombok = Join-Path $root 'decompiled/roundtrip-candidates/events/dependencies/lombok-1.18.30.jar'
$javac = 'C:/Program Files/Eclipse Adoptium/jdk-8.0.492.9-hotspot/bin/javac.exe'
$javap = 'C:/Program Files/Eclipse Adoptium/jdk-8.0.492.9-hotspot/bin/javap.exe'
$java = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe'
$runner = Join-Path $root 'fabric-mod/tools/deobfuscation/OriginalRoundtrip.java'
$verifier = Join-Path $root 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'
$registeredManifest = Join-Path $root 'fabric-mod/tools/deobfuscation/roundtrip-batches/apollo-public-v4.json'
$note = Join-Path $root 'fabric-mod/docs/deobfuscation/roundtrip/apollo-public-v4.md'
function Hash([string]$path) { (Get-FileHash -Algorithm SHA256 -LiteralPath $path).Hash.ToLowerInvariant() }
function Relative([string]$path) { $path.Substring($root.Length + 1).Replace('\','/') }
function SaveJson($value, [string]$path) { ConvertTo-Json -InputObject $value -Depth 100 | Set-Content -Encoding utf8NoBOM -LiteralPath $path }
function AssertUnsealed { if (Test-Path (Join-Path $evidence 'artifact-hashes.json')) { throw 'Sealed evidence must not be changed.' } }
function Manifest($sources, [string]$id) { [ordered]@{schema='original-roundtrip-batch-v1'; id=$id; release=8; sourceRoot=(Relative $sourceRoot); sources=@($sources); classpath=@((Relative $original),(Relative $lombok))} }
function SaveDisassembly([string]$classpath, $names, [string]$destination) {
    if (-not @($names).Count) { return $null }
    $arguments=@('-J-Xmx768m','-classpath',$classpath,'-p','-c','-s','-verbose')+@($names)
    & $javap @arguments 2>&1 | ForEach-Object {$_.ToString()} | Set-Content -Encoding utf8NoBOM -LiteralPath $destination
    $exit=$LASTEXITCODE
    $record=[ordered]@{executable=$javap; arguments=$arguments; exitCode=$exit; output=(Relative $destination); sha256=(Hash $destination)}
    if ($exit -ne 0) { SaveJson $record ($destination+'.failure.json'); throw 'Disassembly failed; do not replay measurement.' }
    return $record
}
