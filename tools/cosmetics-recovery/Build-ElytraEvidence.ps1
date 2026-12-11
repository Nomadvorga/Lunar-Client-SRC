param([switch]$Disassemble)
$ErrorActionPreference = 'Stop'
$repo = [IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../..'))
$factory = 'com/moonsworth/lunar/client/CCIHRCIHIIRIRCCRORROORHRRRICCC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
$util = 'com/moonsworth/lunar/client/util/HCOOHOOCIIIHOICIOCHCOCCOIIIIIH/'
$bridge = 'com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/'
$manager = 'com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOOIOHCCCRHHIIRHHIORRIOIRORICO/'
$groups = @(
    @{role='elytra-factory'; classes=@($factory,($factory+'$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC')); lines='60-101 eligibility/cache; 109 clear regions; 120-219 conversion'},
    @{role='elytra-load-task'; classes=@(($util+'OHICCRROROHOORIOHHOIHIHHIRCOHC')); lines='36-117 load/quality/format'},
    @{role='elytra-quality'; classes=@(($util+'OOCOIOIHCHOOHHROIHHRIRHIOCCOHO')); lines='20-27,72-87 LOW resize'},
    @{role='elytra-async-texture'; classes=@('com/moonsworth/lunar/client/util/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC'); lines='60-78 readiness/clock; 120-198 frame splitting; 337-347 frame-index modulo'},
    @{role='elytra-image-reader'; classes=@('com/moonsworth/lunar/client/util/RCIHRICOHHRRCHICIICHOHCCIROROH'); lines='35-85 WebP reader; 87-113 ABGR output'},
    @{role='elytra-webp-reader'; classes=@('com/luciad/imageio/webp/WebPReader','com/luciad/imageio/webp/WebP'); lines='decoder color model and decoded image storage'},
    @{role='elytra-animation-clock'; classes=@(($bridge+'COIRICIRIIORIRCORHOHICHOHHHRHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC')); lines='21-60'},
    @{role='elytra-metadata-bridge'; classes=@(($bridge+'ICOIIRIRRICCHHCCHRIHCHIROCOOHO/RRHICHRIRRRCORIIIOICHIOIROCCRO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO')); lines='9-23'},
    @{role='elytra-setting'; classes=@(($manager+'HRIIORRRCCIIHRRIOHOHHIHROCIOHI/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO')); lines='98,723-725 showCloakOnElytra=true'},
    @{role='elytra-cosmetic-manager'; classes=@(($manager+'RRHICHRIRRRCORIIIOICHIOIROCCRO')); lines='worn slot lookup; shader resource map'},
    @{role='elytra-category-policy'; classes=@('com/moonsworth/lunar/client/CCIHRCIHIIRIRCCRORROORHRRRICCC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC'); lines='136-140 category parent visibility'},
    @{role='elytra-shader-resource'; classes=@(($util+'RRHICHRIRRRCORIIIOICHIOIROCCRO')); lines='10-20,38-47 program/renderWidth/renderHeight'}
)
$jarPath = Join-Path $repo 'lunar-original.jar'
$archive = [IO.Compression.ZipFile]::OpenRead($jarPath)
$evidence = @()
try {
    foreach ($group in $groups) {
        $dumpRelative = 'tools/cosmetics-recovery/bytecode/' + $group.role + '.javap.txt'
        $dumpPath = Join-Path $repo $dumpRelative
        if ($Disassemble) {
            $classNames = @($group.classes | ForEach-Object { $_.Replace('/','.') })
            & javap -c -p -classpath $jarPath @classNames | Set-Content -LiteralPath $dumpPath -Encoding utf8
            if ($LASTEXITCODE -ne 0) { throw ('javap failed: ' + $group.role) }
        }
        $links = @()
        foreach ($class in $group.classes) {
            $entry = $archive.GetEntry($class + '.class')
            if (!$entry) { throw ('Missing original class: ' + $class) }
            $stream = $entry.Open()
            try { $digest = [Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($stream)).ToLowerInvariant() }
            finally { $stream.Dispose() }
            $source = 'decompiled/render-complete/readable/' + $class.Split('$')[0] + '.java'
            $link = [ordered]@{
                archiveEntry=$entry.FullName; classBytes=$entry.Length; classSha256=$digest
            }
            if (Test-Path -LiteralPath (Join-Path $repo $source)) {
                $link.source=$source
                $link.sourceSha256=(Get-FileHash -LiteralPath (Join-Path $repo $source) -Algorithm SHA256).Hash.ToLowerInvariant()
                $link.sourceLines=$group.lines
            }
            $links += $link
        }
        $evidence += [ordered]@{
            role=$group.role; classes=$links; disassembly=$dumpRelative
            disassemblySha256=(Get-FileHash -LiteralPath $dumpPath -Algorithm SHA256).Hash.ToLowerInvariant()
        }
    }
} finally { $archive.Dispose() }
[ordered]@{
    archive='lunar-original.jar'; archiveSha256=(Get-FileHash -LiteralPath $jarPath -Algorithm SHA256).Hash.ToLowerInvariant()
    generator=[ordered]@{path='tools/cosmetics-recovery/Build-ElytraEvidence.ps1'; sha256=(Get-FileHash -LiteralPath $PSCommandPath -Algorithm SHA256).Hash.ToLowerInvariant()}
    javapVersion=[string](& javap -version)
    originalClassesExecuted=$false; evidence=$evidence
} | ConvertTo-Json -Depth 8 | Set-Content -LiteralPath (Join-Path $repo 'docs/cosmetics/elytra-source-manifest.json') -Encoding utf8
'Recorded ' + $evidence.Count + ' original elytra evidence groups.'
