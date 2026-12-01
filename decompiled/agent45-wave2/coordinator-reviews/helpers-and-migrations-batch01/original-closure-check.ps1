$ErrorActionPreference='Stop'
Add-Type -AssemblyName System.IO.Compression.FileSystem
$rootOwners=[System.Collections.Generic.HashSet[string]]::new([System.StringComparer]::Ordinal)
[void]$rootOwners.Add('com/moonsworth/lunar/client/util/COCOIIIHIRCIHIRRROHHRIRIHHOOCR')
[void]$rootOwners.Add('com/moonsworth/lunar/client/COCIOCRRHIIRIROIHICIROOIIHCHIR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/HHRORCOIORCORROCIRORIIOROOCOHC')
[void]$rootOwners.Add('com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/CCIHRCIHIIRIRCCRORROORHRRRICCC')
[void]$rootOwners.Add('com/moonsworth/lunar/client/IROOICRHIOHHCHCHOCCRCROCRRCOHR/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC')
[void]$rootOwners.Add('com/moonsworth/lunar/client/IROOICRHIOHHCHCHOCCRCROCRRCOHR/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CCIHRCIHIIRIRCCRORROORHRRRICCC')
$rootZip=[System.IO.Compression.ZipFile]::OpenRead('D:\projects\Lunar-client-crack\lunar-original.jar')
try {
$rootRows=@();$rootCount=0
foreach($rootEntry in $rootZip.Entries){if(!$rootEntry.FullName.EndsWith('.class')){continue};$rootCount++;$rootOwner=$rootEntry.FullName.Split([char]36)[0] -replace '\.class$','';if(!$rootOwners.Contains($rootOwner)){continue};$rootStream=$rootEntry.Open();$rootHasher=[System.Security.Cryptography.SHA256]::Create();try{$rootDigest=[Convert]::ToHexString($rootHasher.ComputeHash($rootStream)).ToLowerInvariant()}finally{$rootHasher.Dispose();$rootStream.Dispose()};$rootRows+=@{entry=$rootEntry.FullName;bytes=$rootEntry.Length;sha256=$rootDigest}}
@{class_entries=$rootCount;rows=@($rootRows)}|ConvertTo-Json -Depth 8 -Compress
}finally{$rootZip.Dispose()}
