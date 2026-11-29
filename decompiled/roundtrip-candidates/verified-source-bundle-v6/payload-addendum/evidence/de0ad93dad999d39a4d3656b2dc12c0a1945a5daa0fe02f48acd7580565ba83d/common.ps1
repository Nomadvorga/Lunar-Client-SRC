$ErrorActionPreference = 'Stop'
$root = (Resolve-Path (Join-Path $PSScriptRoot '../../..')).Path
$owned = $PSScriptRoot
$evidence = Join-Path $owned 'evidence'
$sourceRoot = Join-Path $owned 'sources'
$rawRoot = Join-Path $root 'decompiled/render-complete/raw'
$proof = Join-Path $root 'fabric-mod/build/apollo-api-v5-measurements'
$original = Join-Path $root 'lunar-original.jar'
$lombok = Join-Path $root 'decompiled/roundtrip-candidates/events/dependencies/lombok-1.18.30.jar'
$runner = Join-Path $root 'fabric-mod/tools/deobfuscation/OriginalRoundtrip.java'
$verifier = Join-Path $root 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'
$javac = 'C:/Program Files/Eclipse Adoptium/jdk-8.0.492.9-hotspot/bin/javac.exe'
$javap = 'C:/Program Files/Eclipse Adoptium/jdk-8.0.492.9-hotspot/bin/javap.exe'
$java = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe'
$registeredManifest = Join-Path $root 'fabric-mod/tools/deobfuscation/roundtrip-batches/apollo-api-v5.json'
$note = Join-Path $root 'fabric-mod/docs/deobfuscation/roundtrip/apollo-api-v5.md'
function Hash([string]$path) { (Get-FileHash -LiteralPath $path -Algorithm SHA256).Hash.ToLowerInvariant() }
function Relative([string]$path) { $path.Substring($root.Length + 1).Replace('\','/') }
function SaveJson($value, [string]$path) { ConvertTo-Json -InputObject $value -Depth 100 | Set-Content -LiteralPath $path -Encoding utf8NoBOM }
function AssertUnsealed { if(Test-Path (Join-Path $owned 'inventory.json')) {throw 'Terminal inventory exists; no further writes permitted.'} }
function Manifest($sources, [string]$id) { [ordered]@{schema='original-roundtrip-batch-v1';id=$id;release=8;sourceRoot=(Relative $sourceRoot);sources=@($sources);classpath=@((Relative $original),(Relative $lombok))} }
function Disassemble([string]$classpath, $names, [string]$destination) {
    if(-not @($names).Count){return $null}
    $arguments=@('-J-Xmx768m','-classpath',$classpath,'-p','-c','-s','-verbose')+@($names)
    & $javap @arguments 2>&1 | ForEach-Object {$_.ToString()} | Set-Content -LiteralPath $destination -Encoding utf8NoBOM
    $exit=$LASTEXITCODE
    $receipt=[ordered]@{executable=$javap;arguments=$arguments;exitCode=$exit;output=(Relative $destination);sha256=(Hash $destination)}
    SaveJson $receipt ($destination+'.receipt.json')
    if($exit -ne 0){throw 'Disassembly failed; inspect durable receipt, do not blindly rerun.'}
    return $receipt
}
