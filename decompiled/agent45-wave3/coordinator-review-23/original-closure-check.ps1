$ErrorActionPreference = 'Stop'
Add-Type -AssemblyName System.IO.Compression.FileSystem
$owners = @(
  'com/lunarclient/apollo/chat/v1/DisplayLiveChatMessageMessageOrBuilder',
  'com/lunarclient/apollo/chat/v1/RemoveLiveChatMessageMessageOrBuilder',
  'com/lunarclient/apollo/evnt/v1/CharacterAbilityMessageOrBuilder',
  'com/lunarclient/apollo/evnt/v1/CloseGuiMessageOrBuilder',
  'com/lunarclient/apollo/evnt/v1/EventGameOverviewMessageOrBuilder',
  'com/lunarclient/apollo/evnt/v1/EventOverviewMessageOrBuilder',
  'com/lunarclient/apollo/evnt/v1/EventPlayerMessageOrBuilder',
  'com/lunarclient/apollo/evnt/v1/EventPlayerStatusMessageOrBuilder',
  'com/lunarclient/apollo/evnt/v1/EventStatusOverviewMessageOrBuilder',
  'com/lunarclient/apollo/evnt/v1/EventTeamStatusMessageOrBuilder',
  'com/lunarclient/apollo/evnt/v1/OpenGuiMessageOrBuilder',
  'com/lunarclient/apollo/evnt/v1/OverrideCharacterAbilityMessageOrBuilder',
  'com/lunarclient/apollo/evnt/v1/OverrideCharacterCosmeticMessageOrBuilder',
  'com/lunarclient/apollo/evnt/v1/OverrideCharacterMessageOrBuilder',
  'com/lunarclient/apollo/evnt/v1/OverrideCharacterSuitResourcesMessageOrBuilder',
  'com/lunarclient/apollo/evnt/v1/OverrideCosmeticResourcesMessageOrBuilder',
  'com/lunarclient/apollo/evnt/v1/OverrideHeartTextureMessageOrBuilder',
  'com/lunarclient/apollo/evnt/v1/ResetHeartTextureMessageOrBuilder',
  'com/lunarclient/apollo/evnt/v1/UpdateCosmeticsMessageOrBuilder',
  'com/lunarclient/apollo/mods/impl/ModBossbar',
  'com/lunarclient/apollo/title/v1/ResetTitlesMessageOrBuilder',
  'com/lunarclient/websocket/cosmetic/v1/LoadTabLogosRequestOrBuilder',
  'com/moonsworth/lunar/client/util/HCHOIHIRCROIOHHRHIOIOIOORRRIRC'
)
$zip = [System.IO.Compression.ZipFile]::OpenRead('D:\projects\Lunar-client-crack\lunar-original.jar')
try {
  $rows = @()
  $classCount = 0
  foreach ($entry in $zip.Entries) {
    if (!$entry.FullName.EndsWith('.class')) { continue }
    $classCount++
    $owner = ($entry.FullName.Split([char]36)[0] -replace '\.class$','')
    if (!($owners -contains $owner)) { continue }
    $stream = $entry.Open(); $hash = [System.Security.Cryptography.SHA256]::Create()
    try { $digest = [Convert]::ToHexString($hash.ComputeHash($stream)).ToLowerInvariant() } finally { $hash.Dispose(); $stream.Dispose() }
    $rows += [ordered]@{entry=$entry.FullName; owner=$owner; bytes=[int64]$entry.Length; sha256=$digest}
  }
  [ordered]@{class_entries=$classCount; rows=@($rows)} | ConvertTo-Json -Depth 5 -Compress
} finally { $zip.Dispose() }
