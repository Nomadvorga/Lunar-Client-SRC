$ErrorActionPreference='Stop'
$root=(Resolve-Path (Join-Path $PSScriptRoot '../../..')).Path
$owned=$PSScriptRoot
$evidence=Join-Path $owned 'evidence'
$prior=Join-Path $root 'decompiled/roundtrip-candidates/apollo-api-v5'
$build=Join-Path $root 'fabric-mod/build/apollo-api-frame-v5-proof'
$original=Join-Path $root 'lunar-original.jar'
$pruner=Join-Path $root 'fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java'
$oracle=Join-Path $root 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'
$java='C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe'
$note=Join-Path $root 'fabric-mod/docs/deobfuscation/roundtrip/apollo-api-frame-v5.md'
$sources=@('com/lunarclient/apollo/module/packetenrichment/PacketEnrichmentImpl.java','com/lunarclient/apollo/network/ApolloNetworkManager.java','com/lunarclient/apollo/version/ApolloVersion.java')
function Hash([string]$path){(Get-FileHash -LiteralPath $path -Algorithm SHA256).Hash.ToLowerInvariant()}
function ByteHash([byte[]]$bytes){[Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($bytes)).ToLowerInvariant()}
function Relative([string]$path){$path.Substring($root.Length+1).Replace('\','/')}
function SaveJson($object,[string]$path){ConvertTo-Json -InputObject $object -Depth 100|Set-Content -LiteralPath $path -Encoding utf8NoBOM}
function AssertUnsealed{if(Test-Path (Join-Path $owned 'inventory.json')){throw 'Terminally sealed follow-up; no writes permitted.'}}
function ReadZipBytes($entry){$stream=$entry.Open();$memory=[IO.MemoryStream]::new();try{$stream.CopyTo($memory);return ,$memory.ToArray()}finally{$stream.Dispose();$memory.Dispose()}}
function FileRecord([string]$path){[ordered]@{path=if($path.StartsWith($root)){Relative $path}else{$path};sha256=(Hash $path);bytes=(Get-Item -LiteralPath $path).Length}}
function ArchiveClasses([string]$directory,[string]$archive){
 if(Test-Path $archive){throw 'Archive exists; inspect rather than overwrite.'}
 [IO.Compression.ZipFile]::CreateFromDirectory($directory,$archive,[IO.Compression.CompressionLevel]::Optimal,$false)
 return FileRecord $archive
}
