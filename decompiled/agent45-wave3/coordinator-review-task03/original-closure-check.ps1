$ErrorActionPreference = 'Stop'
Add-Type -AssemblyName System.IO.Compression.FileSystem
$owners = @(
  'com/moonsworth/lunar/client/util/HRIIORRRCCIIHRRIOHOHHIHROCIOHI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC',
  'com/moonsworth/lunar/client/util/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC',
  'com/moonsworth/lunar/client/util/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC'
)
$zip = [System.IO.Compression.ZipFile]::OpenRead('D:\projects\Lunar-client-crack\lunar-original.jar')
try {
  $rows = @(); $classCount = 0
  foreach ($entry in $zip.Entries) {
    if (!$entry.FullName.EndsWith('.class')) { continue }; $classCount++
    $owner = ($entry.FullName.Split([char]36)[0] -replace '\.class$','')
    if (!($owners -contains $owner)) { continue }
    $stream = $entry.Open(); $hash = [System.Security.Cryptography.SHA256]::Create()
    try { $digest = [Convert]::ToHexString($hash.ComputeHash($stream)).ToLowerInvariant() } finally { $hash.Dispose(); $stream.Dispose() }
    $rows += [ordered]@{entry=$entry.FullName; owner=$owner; bytes=[int64]$entry.Length; sha256=$digest}
  }
  [ordered]@{class_entries=$classCount; rows=@($rows)} | ConvertTo-Json -Depth 5 -Compress
} finally { $zip.Dispose() }
