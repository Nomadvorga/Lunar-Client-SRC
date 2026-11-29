$ErrorActionPreference = 'Stop'
$root = 'D:/projects/Lunar-client-crack'
Set-Location $root
$candidate = 'decompiled/roundtrip-candidates/hud-editor-v2'
$manifest = Get-Content fabric-mod/tools/deobfuscation/roundtrip-batches/hud-editor-v2.json -Raw | ConvertFrom-Json
$h = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'
$javap = 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javap.exe'
$entries = @($manifest.sources | ForEach-Object { $_ -replace '\.java$','.class' }) + @(
    "$h.class", "$h/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class",
    "$h/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class",
    "$h/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class",
    'com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/COCIOCRRHIIRIROIHICIROOIIHCHIR.class')
$zip = [IO.Compression.ZipFile]::OpenRead("$root/lunar-original.jar")
$classes = @()
try {
    foreach ($entryName in $entries) {
        $entry = $zip.GetEntry($entryName)
        if (-not $entry) { throw "Missing original entry $entryName" }
        $stream = $entry.Open()
        $memory = [IO.MemoryStream]::new()
        try { $stream.CopyTo($memory); $bytes=$memory.ToArray() } finally { $stream.Dispose(); $memory.Dispose() }
        $hash = [Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($bytes)).ToLower()
        $label = if ($entryName -eq "$h.class") {'hidden-package-owner'} elseif ($entryName -eq "$h/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class") {'hidden-renderer'} elseif ($entryName -eq "$h/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class") {'rejected-generic-delegate'} elseif ($entryName -like '*/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/*') {'component-'+[IO.Path]::GetFileNameWithoutExtension($entryName)} else {[IO.Path]::GetFileNameWithoutExtension($entryName)}
        $args = @('-J-Xmx256m','-classpath',"$root/lunar-original.jar",'-v','-p','-c','-s',(($entryName -replace '\.class$','').Replace('/','.')))
        $file = "$candidate/evidence/original-$label.javap.txt"
        & $javap @args *> $file
        if ($LASTEXITCODE -ne 0) { throw "javap failed for $entryName" }
        $classes += @{entry=$entryName;size=$bytes.Length;sha256=$hash;minor=($bytes[4]*256+$bytes[5]);major=($bytes[6]*256+$bytes[7]);javap=@{executable=$javap;arguments=$args;output=$file;exit=0}}
    }
} finally { $zip.Dispose() }
$classes | ConvertTo-Json -Depth 15 | Set-Content "$candidate/evidence/original-classes.json" -Encoding utf8
$sourceZip = 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/lib/src.zip'
$zip = [IO.Compression.ZipFile]::OpenRead($sourceZip)
try {
    foreach ($name in @('Code','Gen')) {
        $entryName = "jdk.compiler/com/sun/tools/javac/jvm/$name.java"
        $reader = [IO.StreamReader]::new($zip.GetEntry($entryName).Open())
        try { $text=$reader.ReadToEnd() } finally { $reader.Dispose() }
        $lines = $text -split '\r?\n'
        $selected = [Collections.Generic.SortedSet[int]]::new()
        for ($i=0;$i -lt $lines.Count;$i++) {
            if ($lines[$i] -match 'void endScopes|void undefineLocal|int newLocal|void setDefined|for \(List<JCVariableDecl>|newLocal\(.*sym|code\.setDefined|limit = code\.nextreg|class State|defined = defined\.dup|lvar\[.*adr') {
                for ($j=[Math]::Max(0,$i-5);$j -le [Math]::Min($lines.Count-1,$i+14);$j++) { [void]$selected.Add($j) }
            }
        }
        $snippets = @("Local installed JDK17 source: $sourceZip!/$entryName",'Source lines are 1-based.') + @($selected | ForEach-Object { '{0}: {1}' -f ($_+1),$lines[$_] })
        $snippets | Set-Content "$candidate/evidence/javac17-$name-snippets.txt" -Encoding utf8
    }
} finally { $zip.Dispose() }
@{path=$sourceZip;sha256=(Get-FileHash $sourceZip -Algorithm SHA256).Hash.ToLower();network=$false} | ConvertTo-Json | Set-Content "$candidate/evidence/javac-source-provenance.json" -Encoding utf8
Write-Output "Inspected $($classes.Count) original classfiles; no target execution"
