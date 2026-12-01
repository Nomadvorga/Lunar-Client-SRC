$ErrorActionPreference='Stop'
Add-Type -AssemblyName System.IO.Compression.FileSystem
$audioBase='D:\projects\Lunar-client-crack\decompiled\agent45-wave2\46-coordinator-audio'
$audioOwner='com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/ICIRHCORRIORIIHIHICIIIHIOROHRC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'
$audioZip=[System.IO.Compression.ZipFile]::OpenRead('D:\projects\Lunar-client-crack\lunar-original.jar')
$audioOut=[System.IO.Compression.ZipFile]::Open([System.IO.Path]::Combine($audioBase,'provider-input.jar'),[System.IO.Compression.ZipArchiveMode]::Create)
try {
 $audioRows=@();$audioCount=0
 foreach($audioEntry in $audioZip.Entries){
  if($audioEntry.FullName.EndsWith('.class')){$audioCount++}
  $audioSelected=($audioEntry.FullName -eq ($audioOwner+'.class')) -or ($audioEntry.FullName.StartsWith($audioOwner+'$') -and $audioEntry.FullName.EndsWith('.class'))
  $audioResource=$audioEntry.FullName -eq 'assets/lunar/sound_mod/sound_mappings.json'
  if(!$audioSelected -and !$audioResource){continue}
  $audioStream=$audioEntry.Open();$audioMemory=[System.IO.MemoryStream]::new()
  try{$audioStream.CopyTo($audioMemory);$audioBytes=$audioMemory.ToArray()}finally{$audioStream.Dispose();$audioMemory.Dispose()}
  $audioHasher=[System.Security.Cryptography.SHA256]::Create()
  try{$audioDigest=[Convert]::ToHexString($audioHasher.ComputeHash($audioBytes)).ToLowerInvariant()}finally{$audioHasher.Dispose()}
  $audioRows+=@{entry=$audioEntry.FullName;bytes=$audioBytes.Length;sha256=$audioDigest;kind=$(if($audioSelected){'class'}else{'resource'})}
  if($audioSelected){$audioDestination=$audioOut.CreateEntry($audioEntry.FullName);$audioWrite=$audioDestination.Open();try{$audioWrite.Write($audioBytes,0,$audioBytes.Length)}finally{$audioWrite.Dispose()}}
  else{[System.IO.File]::WriteAllBytes([System.IO.Path]::Combine($audioBase,'sound_mappings.json'),$audioBytes)}
 }
 @{class_entries=$audioCount;selected=@($audioRows)}|ConvertTo-Json -Depth 8 -Compress
}finally{$audioOut.Dispose();$audioZip.Dispose()}
