param([switch]$Disassemble)
$ErrorActionPreference = 'Stop'
$repo = [IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../..'))
$client = 'com/moonsworth/lunar/client/'
$gecko = $client + 'CRHICOOOCRHRIIHHOHHCRHICHIHROC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/'
$geometry = $gecko + 'ICOIIRIRRICCHHCCHRIHCHIROCOOHO/'
$legacy = $client + 'ICOIIRIRRICCHHCCHRIHCHIROCOOHO/'
$manager = $client + 'OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOOIOHCCCRHHIIRHHIORRIOIRORICO/'
$sources = @(
    @{ role='legacy-index'; path=$legacy+'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java'; lines='31-59,122-185' },
    @{ role='cosmetic-settings'; path=$legacy+'CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.java'; lines='13-73' },
    @{ role='player-attachment'; path=$legacy+'OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.java'; lines='18-95' },
    @{ role='indexed-renderer'; path=$legacy+'CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java'; lines='152-210' },
    @{ role='raw-hierarchy'; path=$geometry+'OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC.java'; lines='27-63' },
    @{ role='bone-builder'; path=$geometry+'CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java'; lines='37-69' },
    @{ role='cube-builder'; path=$geometry+'CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.java'; lines='34-108' },
    @{ role='quad-uv-builder'; path=$geometry+'CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.java'; lines='18-46' },
    @{ role='animation-document'; path=$gecko+'OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java'; lines='48-96,126-234' },
    @{ role='animation-keyframes'; path=$gecko+'OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.java'; lines='31-80,127-143' },
    @{ role='matrix-stack'; path=$gecko+'OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.java'; lines='62-106' },
    @{ role='renderer-transform-order'; path=$client+'CCIHRCIHIIRIRCCRORROORHRRRICCC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ROHRORIOICHORHHHCRCIIRRHCCCOIR.java'; lines='413-434,459-473' },
    @{ role='resource-and-cloth-policy'; path=$manager+'RRHICHRIRRRCORIIIOICHIOIROCCRO.java'; lines='775-830' },
    @{ role='original-mesh-loader-call'; path=$manager+'CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/OOOIOHCCCRHHIIRHHIORRIOIRORICO.java'; lines='25-38' },
    @{ role='texture-atlas-split'; path=$manager+'CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/HRIIORRRCCIIHRRIOHOHHIHROCIOHI.java'; lines='104-120,145-149,204-209' },
    @{ role='legacy-obj-bobj-parser'; path='mchorse/emoticons/skin_n_bones/api/bobj/BOBJLoader.java'; lines='65-176,226-255,351-379' },
    @{ role='conditional-transforms'; path=$client+'util/RIHOOHIRHCIOROHICIIRRRHOICHOCC.java'; lines='207-267,280-729' }
)
$jarPath = Join-Path $repo 'lunar-original.jar'
$archive = [IO.Compression.ZipFile]::OpenRead($jarPath)
$evidence = @()
try {
    foreach ($item in $sources) {
        $sourceRelative = 'decompiled/render-complete/readable/' + $item.path
        $sourcePath = Join-Path $repo $sourceRelative
        $entryName = $item.path.Replace('.java','.class')
        $entry = $archive.GetEntry($entryName)
        if (!$entry) { throw ('Missing original archive entry: ' + $entryName) }
        $stream = $entry.Open()
        try { $classHash = [Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($stream)).ToLowerInvariant() }
        finally { $stream.Dispose() }
        $originalFull = 'decompiled/original-full/' + $item.path
        $row = [ordered]@{
            role=$item.role; source=$sourceRelative; lines=$item.lines;
            sourceSha256=(Get-FileHash -LiteralPath $sourcePath -Algorithm SHA256).Hash.ToLowerInvariant();
            archiveEntry=$entryName; classSha256=$classHash; classBytes=$entry.Length;
            originalFullSourcePresent=(Test-Path -LiteralPath (Join-Path $repo $originalFull))
        }
        if ($Disassemble -and $item.role -in @('cube-builder','animation-keyframes','legacy-obj-bobj-parser','renderer-transform-order')) {
            $dumpRelative = 'tools/cosmetics-recovery/bytecode/' + $item.role + '.javap.txt'
            $dumpPath = Join-Path $repo $dumpRelative
            New-Item -ItemType Directory -Path (Split-Path -Parent $dumpPath) -Force | Out-Null
            & javap -c -p -classpath $jarPath $entryName.Replace('/','.').Replace('.class','') | Set-Content -LiteralPath $dumpPath -Encoding utf8
            if ($LASTEXITCODE -ne 0) { throw ('javap failed: ' + $entryName) }
            $row.disassembly=$dumpRelative
            $row.disassemblySha256=(Get-FileHash -LiteralPath $dumpPath -Algorithm SHA256).Hash.ToLowerInvariant()
        }
        $evidence += $row
    }
} finally { $archive.Dispose() }
[ordered]@{
    archive='lunar-original.jar'; archiveSha256=(Get-FileHash -LiteralPath $jarPath -Algorithm SHA256).Hash.ToLowerInvariant();
    originalClassesExecuted=$false; evidence=$evidence
} | ConvertTo-Json -Depth 6 | Set-Content -LiteralPath (Join-Path $repo 'docs/cosmetics/source-manifest.json') -Encoding utf8
'Recorded ' + $evidence.Count + ' source/archive evidence links.'
