param([switch]$Disassemble)
$ErrorActionPreference = 'Stop'
$repo = [IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../..'))
$gecko = 'com/moonsworth/lunar/client/CRHICOOOCRHRIIHHOHHCRHICHIHROC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/'
$states = $gecko + 'CRIHCRIRROOHHOHCCHOCIICHHIRRHR/'
$core = 'software/bernie/geckolib3/core/'
$groups = @(
    @{ role='molang-evaluator'; classes=@('com/eliotlash/molang/functions/classic/CosDegrees','com/eliotlash/molang/functions/limit/Clamp','com/eliotlash/molang/ast/Evaluator') },
    @{ role='molang-parser-operators'; classes=@('com/eliotlash/molang/Molang','com/eliotlash/molang/Parser','com/eliotlash/molang/ast/Operator','com/eliotlash/molang/ConstantFunctions','com/eliotlash/molang/variables/VariableFlavor','com/eliotlash/molang/utils/MathUtils') },
    @{ role='molang-functions'; classes=@('com/eliotlash/molang/variables/ExecutionContext','com/eliotlash/molang/functions/classic/SinDegrees') },
    @{ role='molang-corpus-math'; classes=@('com/eliotlash/molang/functions/classic/Abs','com/eliotlash/molang/functions/classic/Pow','com/eliotlash/molang/functions/classic/Mod','com/eliotlash/molang/functions/classic/Asin','com/eliotlash/molang/functions/classic/Atan','com/eliotlash/molang/functions/limit/Max','com/eliotlash/molang/functions/limit/Min','com/eliotlash/molang/functions/rounding/Round','com/eliotlash/molang/functions/rounding/Floor','com/eliotlash/molang/functions/rounding/Ceil','com/eliotlash/molang/functions/rounding/Trunc','com/eliotlash/molang/functions/utility/Lerp','com/eliotlash/molang/functions/utility/LerpRotate','com/eliotlash/molang/functions/utility/Random','com/eliotlash/molang/functions/utility/RandomInteger','com/eliotlash/molang/utils/Interpolations') },
    @{ role='molang-operator-mapping'; classes=@('com/eliotlash/molang/ast/Operator$1') },
    @{ role='gecko-controller'; classes=@($core+'controller/AnimationController'); lines='81-110,171-275,295-345,383-430' },
    @{ role='lunar-corpus-animation-loader'; classes=@($gecko+'OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'); lines='126-139 loop boolean coercion; 140-223 events and tracks; override_previous_animation is never read' },
    @{ role='gecko-processor'; classes=@($core+'processor/AnimationProcessor'); lines='42-166' },
    @{ role='gecko-math-easing'; classes=@(($core+'util/MathUtil'),($core+'easing/EasingManager'),($core+'easing/EasingType')); lines='MathUtil:17-44; EasingManager:23-238' },
    @{ role='gecko-snapshots-clock'; classes=@(($core+'snapshot/BoneSnapshot'),($core+'manager/AnimationData'),($core+'builder/RawAnimation')); lines='AnimationData:18-24' },
    @{ role='lunar-single-state'; classes=@(($states+'OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/HRIIORRRCCIIHRRIOHOHHIHROCIOHI'),($states+'CRRRHIIOROHIIOHRHHHRHOHIHCROHC')); lines='single:19-31; base:19-38' },
    @{ role='lunar-molang-state'; classes=@(($states+'OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC'),($states+'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'),($states+'ICOIIRIRRICCHHCCHRIHCHIROCOOHO'),($states+'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC')); lines='predicate:29-54; DTOs:14-37; state base:21-28 (no weight/default_transition_ticks)' },
    @{ role='lunar-animation-provider'; classes=@(($gecko+'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/HRIIORRRCCIIHRRIOHOHHIHROCIOHI$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'),($gecko+'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/HRIIORRRCCIIHRRIOHOHHIHROCIOHI$OOCOIOIHCHOOHHROIHHRIRHIOCCOHO')); source=$gecko+'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/HRIIORRRCCIIHRRIOHOHHIHROCIOHI.java'; lines='217-245,261-318' },
    @{ role='lunar-resource-provider'; classes=@($gecko+'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CRIHCRIRROOHHOHCCHOCIICHHIRRHR'); lines='35-50,63-87' },
    @{ role='lunar-query-context'; classes=@($gecko+'OOOIOHCCCRHHIIRHHIORRIOIRORICO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'); lines='105-115,119-149,171-369' },
    @{ role='lunar-debug-evaluator'; classes=@($gecko+'OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'); lines='131-276' }
    @{ role='lunar-light-function'; classes=@(($gecko+'HRIIORRRCCIIHRRIOHOHHIHROCIOHI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'),($gecko+'OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC'),'com/eliotlash/molang/utils/MolangUtils'); lines='registration:245; light function:18-34; doubleToBoolean: value != 0' }
    @{ role='lunar-resource-functions'; classes=@(($gecko+'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'),($gecko+'OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/HRIIORRRCCIIHRRIOHOHHIHROCIOHI'),'com/eliotlash/molang/functions/Function','com/eliotlash/molang/functions/classic/Exp','com/eliotlash/molang/functions/classic/Sqrt'); lines='manager:60,112-149,250-255; invoker:30-47; resource functions.molang is a separate catalog-pinned asset, not a jar entry' }
    @{ role='lunar-keyframe-rejection'; classes=@($gecko+'OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'); lines='31-80 builds entire channel; 83-87 requires top-level vector; 98-108 Catmullrom is not an EasingType and throws; outer loader discards whole channel at 176-217; 9824 is catmullrom, not an empty easing asset' }
    @{ role='gecko-queue-builder'; classes=@($core+'builder/AnimationBuilder'); lines='AnimationController:81-109,171-219,301-321,383-394; compares whole builder; queue peek occurs before next observed reset/poll' }
)
$jarPath = Join-Path $repo 'lunar-original.jar'
$archive = [IO.Compression.ZipFile]::OpenRead($jarPath)
$evidence = @()
New-Item -ItemType Directory -Path (Join-Path $repo 'docs/cosmetics') -Force | Out-Null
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
            $entryName = $class + '.class'
            $entry = $archive.GetEntry($entryName)
            if (!$entry) { throw ('Missing original class: ' + $entryName) }
            $stream = $entry.Open()
            try { $classHash = [Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($stream)).ToLowerInvariant() }
            finally { $stream.Dispose() }
            $sourceRelative = 'decompiled/render-complete/readable/' + $(if ($group.source) { $group.source } else { $class.Split('$')[0] + '.java' })
            $sourcePath = Join-Path $repo $sourceRelative
            $row = [ordered]@{ archiveEntry=$entryName; classSha256=$classHash; classBytes=$entry.Length }
            if (Test-Path -LiteralPath $sourcePath) {
                $row.source=$sourceRelative
                $row.sourceSha256=(Get-FileHash -LiteralPath $sourcePath -Algorithm SHA256).Hash.ToLowerInvariant()
                $row.sourceLines=$group.lines
            }
            $links += $row
        }
        $record = [ordered]@{ role=$group.role; classes=$links }
        if (Test-Path -LiteralPath $dumpPath) {
            $record.disassembly=$dumpRelative
            $record.disassemblySha256=(Get-FileHash -LiteralPath $dumpPath -Algorithm SHA256).Hash.ToLowerInvariant()
        }
        $evidence += $record
    }
} finally { $archive.Dispose() }
$catalogPath = Join-Path $repo 'fabric-mod/src/main/resources/assets/renderhud/cosmetics/catalog.json'
$catalogData = Get-Content -LiteralPath $catalogPath -Raw | ConvertFrom-Json
$functionAsset = $catalogData.assets | Where-Object { $_.id -eq 'lunar:cosmetics/functions.molang' } | Select-Object -First 1
if (!$functionAsset) { throw 'Missing catalog function resource.' }
$functionPath = Join-Path $repo ('fabric-mod/src/main/resources/' + $functionAsset.resourcePath)
$functionHash = (Get-FileHash -LiteralPath $functionPath -Algorithm SHA256).Hash.ToLowerInvariant()
if ($functionHash -ne $functionAsset.sha256 -or (Get-Item -LiteralPath $functionPath).Length -ne $functionAsset.bytes) { throw 'Frozen helper resource mismatch.' }
[ordered]@{
    archive='lunar-original.jar'; archiveSha256=(Get-FileHash -LiteralPath $jarPath -Algorithm SHA256).Hash.ToLowerInvariant()
    generator='tools/cosmetics-recovery/Build-RuntimeEvidence.ps1'; generatorSha256=(Get-FileHash -LiteralPath $PSCommandPath -Algorithm SHA256).Hash.ToLowerInvariant()
    resourceFunctions=[ordered]@{resource=$functionAsset.id; path=[IO.Path]::GetRelativePath($repo, $functionPath).Replace('\','/'); sha256=$functionHash; bytes=$functionAsset.bytes; catalogSha256=(Get-FileHash -LiteralPath $catalogPath -Algorithm SHA256).Hash.ToLowerInvariant(); definitions=53; portableBodies=51; externalWriteBodies=@('lunar.linear_wave','lunar.set_tick_step_value'); archiveEntryPresent=$false}
    originalClassesExecuted=$false; evidence=$evidence
} | ConvertTo-Json -Depth 8 | Set-Content -LiteralPath (Join-Path $repo 'docs/cosmetics/runtime-source-manifest.json') -Encoding utf8
'Recorded ' + $evidence.Count + ' original runtime evidence groups.'
