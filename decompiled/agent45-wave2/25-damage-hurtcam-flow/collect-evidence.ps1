param(
    [string]$RepositoryRoot = 'D:/projects/Lunar-client-crack',
    [string]$Jdk = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot'
)
$ErrorActionPreference = 'Stop'
$out = $PSScriptRoot
$jar = Join-Path $RepositoryRoot 'lunar-original.jar'
$prefix = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC'
$eventOwner = 'com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOOIOHCCCRHHIIRHHIORRIOIRORICO/OCOIRIOIHHHOOIRICRIOCRORIIOROI'
$owners = [ordered]@{
    hit_color = "$prefix/HRRIHIOIRHRCOCIHRHIRIHRROCOOHI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC"
    overlay = "$prefix/HHRORCOIORCORROCIRORIIOROOCOHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC"
    hurt_cam = "$prefix/RRIIHIRHRCOROIRHHIRRIROHCOCRRH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC"
    damage_tint = "$prefix/ROHRORIOICHORHHHCRCIIRRHCCCOIR/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC"
    glint_event = $eventOwner
    glint_kind = $eventOwner + '$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
    old_glint = "$prefix/HCHOIHIRCROIOHHRHIOIOIOORRRIRC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC"
    held_cosmetic = 'com/moonsworth/lunar/client/CCIHRCIHIIRIRCCRORROORHRRRICCC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC'
    cosmetic = 'com/moonsworth/lunar/client/CCIHRCIHIIRIRCCRORROORHRRRICCC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC'
    registry = 'com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CCIHRCIHIIRIRCCRORROORHRRRICCC'
}
New-Item -ItemType Directory -Force -Path (Join-Path $out 'evidence'),(Join-Path $out 'sources') | Out-Null
$commands = [System.Collections.Generic.List[string]]::new()
$commands.Add('Static evidence only; no target class, client, native library, or service is executed.')
$commands.Add("& '$Jdk/bin/javap.exe' -version")
$version = (& "$Jdk/bin/javap.exe" -version 2>&1 | Out-String).Trim()
if ($LASTEXITCODE -ne 0) { throw 'javap version failed' }
$classFacts = [System.Collections.Generic.List[object]]::new()
$sourceFacts = [System.Collections.Generic.List[object]]::new()
$zip = [System.IO.Compression.ZipFile]::OpenRead($jar)
try {
    foreach ($item in $owners.GetEnumerator()) {
        $owner = [string]$item.Value
        $entry = $zip.GetEntry($owner + '.class')
        if ($null -eq $entry) { throw "Missing original class: $owner" }
        $stream = $entry.Open()
        try { $hash = [Convert]::ToHexString([System.Security.Cryptography.SHA256]::HashData($stream)).ToLowerInvariant() }
        finally { $stream.Dispose() }
        $classFacts.Add([ordered]@{label=$item.Key;owner=$owner;entry=$entry.FullName;bytes=$entry.Length;sha256=$hash})
        $commands.Add("& '$Jdk/bin/javap.exe' -classpath lunar-original.jar -p -s -c '$owner' > evidence/$($item.Key).javap.txt")
        $disassembly = & "$Jdk/bin/javap.exe" -classpath $jar -p -s -c $owner 2>&1
        if ($LASTEXITCODE -ne 0) { throw "javap failed: $owner" }
        $disassembly | Set-Content -Encoding utf8 (Join-Path $out "evidence/$($item.Key).javap.txt")
        if ($item.Key -ne 'glint_kind') {
            $relative = 'decompiled/render-complete/readable/' + $owner + '.java'
            $source = Join-Path $RepositoryRoot $relative
            if (Test-Path -LiteralPath $source) {
                $copy = "sources/$($item.Key).java.txt"
                Copy-Item -LiteralPath $source -Destination (Join-Path $out $copy)
                $sourceFacts.Add([ordered]@{label=$item.Key;source=$relative;sha256=(Get-FileHash -LiteralPath $source -Algorithm SHA256).Hash.ToLowerInvariant();snapshot=$copy;lines=[System.IO.File]::ReadAllLines($source).Length})
            }
        }
    }
} finally { $zip.Dispose() }
$referenceRelative = 'fabric-mod/build/deobfuscation/bytecode/references.csv'
$referenceFile = Join-Path $RepositoryRoot $referenceRelative
$commands.Add('Read references.csv header and stream all rows through exact selected-owner patterns; retain matching source or target owners with original CSV line numbers.')
$patterns = @($owners.Values | ForEach-Object { '"' + [string]$_ + '",' })
$matches = @(Select-String -LiteralPath $referenceFile -SimpleMatch -Pattern $patterns)
$header = Get-Content -LiteralPath $referenceFile -TotalCount 1
$selected = @(@($header) + @($matches | ForEach-Object { $_.Line }) | ConvertFrom-Csv)
$selected | Export-Csv -NoTypeInformation -Encoding utf8 (Join-Path $out 'evidence/selected-references.csv')
@($matches | ForEach-Object { [ordered]@{line=$_.LineNumber;csv=$_.Line} }) | ConvertTo-Json -Depth 4 | Set-Content -Encoding utf8 (Join-Path $out 'evidence/selected-reference-locations.json')
$hit = $owners.hit_color
$hurt = $owners.hurt_cam
$externalHitCalls = @($selected | Where-Object { $_.target_owner -eq $hit -and $_.source_class -ne $hit -and $_.kind -eq 'invoke' })
$hurtIntensityCallers = @($selected | Where-Object { $_.target_owner -eq $hurt -and $_.target_name -eq 'IHHORIOHRRIOROCHHRCOICOCHIOHHO' -and $_.target_descriptor -eq '()F' -and $_.kind -eq 'invoke' })
$eventConstructors = @($selected | Where-Object { $_.target_owner -eq $eventOwner -and $_.target_name -eq '<init>' })
$measurement = [ordered]@{
    selectedReferenceRows=$selected.Count
    hitColorExternalInvocationCount=$externalHitCalls.Count
    hitColorExternalInvocations=$externalHitCalls
    hurtIntensityExplicitInvocationCount=$hurtIntensityCallers.Count
    hurtIntensityExplicitInvocations=$hurtIntensityCallers
    glintEventExplicitConstructorCount=$eventConstructors.Count
    glintEventExplicitConstructors=$eventConstructors
    scope='Exact symbolic owners in existing whole-main-JAR references.csv; virtual dispatch, reflection, generated transforms and other JARs remain outside this measurement.'
}
$measurement | ConvertTo-Json -Depth 7 | Set-Content -Encoding utf8 (Join-Path $out 'evidence/reference-measurements.json')
$inputs = @('lunar-original.jar',$referenceRelative,'fabric-mod/build/deobfuscation/bytecode/report.json','decompiled/agent45-wave2/README.md','fabric-mod/docs/deobfuscation/README.md','fabric-mod/docs/deobfuscation/REMAINING-MODULE-FLOWS.md','fabric-mod/docs/deobfuscation/roundtrip/hud-modules-v8.md','fabric-mod/docs/generated/native-module-traces.csv')
$inputFacts = @($inputs | ForEach-Object { $p = Join-Path $RepositoryRoot $_; [ordered]@{path=$_;bytes=(Get-Item -LiteralPath $p).Length;sha256=(Get-FileHash -LiteralPath $p -Algorithm SHA256).Hash.ToLowerInvariant()} })
[ordered]@{tool='javap';version=$version;options=@('-classpath','lunar-original.jar','-p','-s','-c');classes=$classFacts;sources=$sourceFacts;inputs=$inputFacts} | ConvertTo-Json -Depth 7 | Set-Content -Encoding utf8 (Join-Path $out 'evidence/input-manifest.json')
$commands | Set-Content -Encoding utf8 (Join-Path $out 'evidence/commands.txt')
[pscustomobject]$measurement | Select-Object selectedReferenceRows,hitColorExternalInvocationCount,hurtIntensityExplicitInvocationCount,glintEventExplicitConstructorCount | ConvertTo-Json
