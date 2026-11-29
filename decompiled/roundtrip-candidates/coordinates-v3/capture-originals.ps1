$ErrorActionPreference='Stop'
$root=(Resolve-Path (Join-Path $PSScriptRoot '../../..')).Path
Set-Location $root
$evidence=Join-Path $PSScriptRoot 'evidence/original'
if(Test-Path $evidence){throw 'Original capture already exists; never overwrite evidence'}
New-Item -ItemType Directory -Path "$evidence/javap" -Force | Out-Null
$javap='C:\Program Files\Eclipse Adoptium\jdk-21.0.11.10-hotspot\bin\javap.exe'
function Hash([string]$path){(Get-FileHash -LiteralPath $path -Algorithm SHA256).Hash.ToLowerInvariant()}
function Record([string]$path){[ordered]@{path=$path.Replace('\','/');sha256=(Hash $path);bytes=(Get-Item -LiteralPath $path).Length}}
function Json([string]$path,$value){$value | ConvertTo-Json -Depth 100 | Set-Content -LiteralPath $path -Encoding utf8NoBOM}
$old=Get-Content -Raw 'decompiled/roundtrip-candidates/coordinates-v2/evidence/result.json' | ConvertFrom-Json
$prefix='com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR/'
$entries=@($old.full_owned_classes.entry)
$dependencies=[ordered]@{
    'boolean-setting'='com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'
    'integer-setting-enum-prefix'='com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/CRRRHIIOROHIIOHRHHHRHOHIHCROHC'
    'category-enum'='com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
    'font-prefix-interface'='com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'
    'font-interface'='com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO'
    'render-context-prefix'='com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
    'render-context'='com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
    'coordinates-package-prefix'='com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC'
    'required-command-prefix'='com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'
    'event-base'='com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
    'event-interface'='com/moonsworth/lunar/client/ORHHHIOORROROCCHCIRHHCIHHHIHRC/RRHICHRIRRRCORIIIOICHIOIROCCRO'
    'settings-builder'='com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'
    'settings-callback'='com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
}
$records=@()
$commands=@()
$zip=[IO.Compression.ZipFile]::OpenRead((Join-Path $root 'lunar-original.jar'))
try {
    $all=@($zip.Entries | Where-Object {$_.FullName.EndsWith('.class')})
    foreach($entry in $entries+@($dependencies.Values | ForEach-Object {$_+'.class'})){
        $item=$zip.GetEntry($entry)
        if(-not $item){throw "Original identity absent: $entry"}
        $stream=$item.Open();$memory=[IO.MemoryStream]::new()
        try{$stream.CopyTo($memory);$bytes=$memory.ToArray()}finally{$stream.Dispose();$memory.Dispose()}
        $sha=[Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($bytes)).ToLowerInvariant()
        $stem=if($entry.StartsWith($prefix)){$entry.Substring($prefix.Length,$entry.Length-$prefix.Length-6)}else{@($dependencies.Keys | Where-Object {$dependencies[$_]+'.class' -ceq $entry})[0]}
        $binary=$entry.Substring(0,$entry.Length-6).Replace('/','.')
        $log=Join-Path $evidence "javap/$stem.txt"
        $parameters=@('-J-Xmx768m','-p','-c','-s','-v','-classpath',(Join-Path $root 'lunar-original.jar'),$binary)
        $output=& $javap @parameters 2>&1
        if($LASTEXITCODE -ne 0){throw "Original javap failed: $binary"}
        $output | Set-Content -LiteralPath $log -Encoding utf8NoBOM
        $records+= [ordered]@{entry=$entry;originalSha256=$sha;bytes=$bytes.Length;major=([int]$bytes[6]*256+[int]$bytes[7]);owned=($entry -in $entries);javap=$log.Substring($root.Length+1).Replace('\','/');javapSha256=(Hash $log)}
        $commands+= [ordered]@{executable=$javap;arguments=$parameters;exit=0;entrySha256=$sha;outputSha256=(Hash $log)}
    }
    Json "$evidence/archive.json" ([ordered]@{jar=(Record 'lunar-original.jar');classEntries=$all.Count;ownedIdentities=$entries.Count;capture='actual original JDK21 javap -p -c -s -v; target classes never loaded or executed'})
} finally {$zip.Dispose()}
Json "$evidence/class-identities.json" $records
Json "$evidence/javap-commands.json" $commands
$protected=@()
foreach($prior in @('decompiled/roundtrip-candidates/coordinates','decompiled/roundtrip-candidates/coordinates-v2')){
    $protected+= @(Get-ChildItem -LiteralPath $prior -Recurse -File | ForEach-Object {Record $_.FullName})
}
$protected+= @('fabric-mod/tools/deobfuscation/roundtrip-batches/coordinates.json','fabric-mod/tools/deobfuscation/roundtrip-batches/coordinates-v2.json','fabric-mod/docs/deobfuscation/roundtrip/coordinates.md','fabric-mod/docs/deobfuscation/roundtrip/coordinates-v2.md','fabric-mod/tools/deobfuscation/OriginalRoundtrip.java','fabric-mod/tools/deobfuscation/OriginalSourceCompiler.java','fabric-mod/tools/deobfuscation/SyntheticApiCompiler.java','fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java','decompiled/roundtrip-candidates/fps-v2/alias-experiment/tools/CompilationAlias.java','decompiled/roundtrip-candidates/fps-v2/alias-experiment/tools/FullStrictFacts.java','decompiled/roundtrip-candidates/fps-v2/alias-experiment/spec.properties') | ForEach-Object {Record $_}
Json "$evidence/protected-inputs.json" $protected
Write-Output "Captured $($records.Count) actual original classes; preserved $($protected.Count) prior/shared input records."
