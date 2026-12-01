$ErrorActionPreference = 'Stop'

$taskDir = $PSScriptRoot
$repo = (Resolve-Path (Join-Path $taskDir '../../..')).Path
$jar = Join-Path $repo 'lunar-original.jar'
$vineflower = Join-Path $repo 'decompiled/tools/vineflower/vineflower-1.12.0.jar'
$java = 'C:/Program Files/Eclipse Adoptium/jdk-25.0.4.7-hotspot/bin/java.exe'
$javap = 'C:/Program Files/Eclipse Adoptium/jdk-25.0.4.7-hotspot/bin/javap.exe'

$dirs = @('original-classes', 'vineflower-selected', 'javap', 'receipts')
foreach ($dir in $dirs) {
    New-Item -ItemType Directory -Force -Path (Join-Path $taskDir $dir) | Out-Null
}

$targets = @(
    'com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC',
    'com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO',
    'com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/HHIICHROIRHHCIRCIIOCOOHICCRIOC',
    'com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/HRRIHIOIRHRCOCIHRHIRIHRROCOOHI',
    'com/moonsworth/lunar/client/COCRHOOHOCCIIRORRHHCRCHOHHCHCI/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO',
    'com/moonsworth/lunar/client/COCRHOOHOCCIIRORRHHCRCHOHHCHCI/OOCOIOIHCHOOHHROIHHRIRHIOCCOIOC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO',
    'com/moonsworth/lunar/client/COCRHOOHOCCIIRORRHHCRCHOHHCHCI/OOCOIOIHCHOOHHROIHHRIRHIOCCOIOC/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO'
)

# Correct the two long route owners explicitly; keeping the list here avoids any
# classpath discovery or execution.
$targets[5] = 'com/moonsworth/lunar/client/COCRHOOHOCCIIRORRHHCRCHOHHCHCI/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO'
$targets[6] = 'com/moonsworth/lunar/client/COCRHOOHOCCIIRORRHHCRCHOHHCHCI/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO'
$outputNames = @(
    'bridge-interface',
    'bridge-holder',
    'options-screen-interface',
    'parent-screen-interface',
    'main-menu-route',
    'screen-dispatcher',
    'main-menu-navigation'
)

$jarHash = (Get-FileHash -Algorithm SHA256 -LiteralPath $jar).Hash.ToLowerInvariant()
$vfHash = (Get-FileHash -Algorithm SHA256 -LiteralPath $vineflower).Hash.ToLowerInvariant()
$jarSize = (Get-Item -LiteralPath $jar).Length
$vfSize = (Get-Item -LiteralPath $vineflower).Length

$help = & $java '-jar' $vineflower '--help' 2>&1
$helpExit = $LASTEXITCODE
$help | Set-Content -Encoding utf8NoBOM -LiteralPath (Join-Path $taskDir 'receipts/vineflower-help.txt')

Add-Type -AssemblyName System.IO.Compression.FileSystem
$zip = [System.IO.Compression.ZipFile]::OpenRead($jar)
$original = @()
try {
    foreach ($target in $targets) {
        $entryName = "$target.class"
        $entry = $zip.GetEntry($entryName)
        if ($null -eq $entry) { throw "Missing original entry: $entryName" }
        $outPath = Join-Path $taskDir ("original-classes/" + $entryName.Replace('/', '\\'))
        New-Item -ItemType Directory -Force -Path (Split-Path $outPath) | Out-Null
        $inStream = $entry.Open()
        try {
            $outStream = [System.IO.File]::Open($outPath, [System.IO.FileMode]::Create, [System.IO.FileAccess]::Write, [System.IO.FileShare]::None)
            try { $inStream.CopyTo($outStream) }
            finally { $outStream.Dispose() }
        }
        finally { $inStream.Dispose() }
        $original += [ordered]@{
            entry = $entryName
            bytes = $entry.Length
            sha256 = (Get-FileHash -Algorithm SHA256 -LiteralPath $outPath).Hash.ToLowerInvariant()
            extracted_path = (Resolve-Path $outPath).Path
        }
    }
}
finally { $zip.Dispose() }

$javapRecords = @()
$targetIndex = 0
foreach ($target in $targets) {
    $outputName = $outputNames[$targetIndex]
    $targetIndex++
    $outPath = Join-Path $taskDir "javap/$outputName.txt"
    $argsForJavap = @('-p', '-c', '-s', '-v', '-classpath', $jar, $target.Replace('/', '.'))
    $out = & $javap @argsForJavap 2>&1
    $exit = $LASTEXITCODE
    $out | Set-Content -Encoding utf8NoBOM -LiteralPath $outPath
    $javapRecords += [ordered]@{ target = $target; executable = $javap; arguments = $argsForJavap; exit_code = $exit; output = "javap/$outputName.txt"; sha256 = (Get-FileHash -Algorithm SHA256 -LiteralPath $outPath).Hash.ToLowerInvariant() }
    if ($exit -ne 0) { throw "javap failed for $target ($exit)" }
}

# Vineflower is run only against the seven extracted original class files. This
# avoids copying the archive's unrelated resources and keeps each comparison
# input/output inside this task directory. Its output is comparison evidence,
# not source identity.
$vfRecords = @()
for ($i = 0; $i -lt $targets.Count; $i++) {
    $target = $targets[$i]
    $outputName = $outputNames[$i]
    $entryName = "$target.class"
    $inputClass = Join-Path $taskDir ("original-classes/" + $entryName.Replace('/', '\'))
    $outputDir = Join-Path $taskDir ("vineflower-selected/$outputName")
    New-Item -ItemType Directory -Force -Path $outputDir | Out-Null
    $vfArgs = @('--folder', '--silent', '--skip-extra-files=true', '--include-runtime=1', $inputClass, $outputDir)
    $vfReceipt = Join-Path $taskDir "receipts/vineflower-$outputName.txt"
    $vfOutput = & $java '-jar' $vineflower @vfArgs 2>&1
    $vfExit = $LASTEXITCODE
    $vfOutput | Set-Content -Encoding utf8NoBOM -LiteralPath $vfReceipt
    $vfRecords += [ordered]@{ target = $target; input = $inputClass; output_directory = "vineflower-selected/$outputName"; arguments = $vfArgs; exit_code = $vfExit; receipt = "receipts/vineflower-$outputName.txt"; receipt_sha256 = (Get-FileHash -Algorithm SHA256 -LiteralPath $vfReceipt).Hash.ToLowerInvariant() }
    if ($vfExit -ne 0) { throw "Vineflower failed for $target ($vfExit)" }
}

$vfFiles = @()
if (Test-Path (Join-Path $taskDir 'vineflower-selected')) {
    $vfFiles = @(Get-ChildItem -Recurse -File (Join-Path $taskDir 'vineflower-selected') | ForEach-Object {
        [ordered]@{ path = $_.FullName.Substring($taskDir.Length + 1).Replace('\\','/'); bytes = $_.Length; sha256 = (Get-FileHash -Algorithm SHA256 -LiteralPath $_.FullName).Hash.ToLowerInvariant() }
    })
}

$manifest = [ordered]@{
    schema = 'agent45-wave3-task32-settings-route-static-v1'
    task = 32
    operation = 'Static original-byte extraction, JDK javap, and local Vineflower comparison only'
    target_execution = $false
    compiler_invoked = $false
    network_used = $false
    shared_edits = $false
    jar = [ordered]@{ path = 'lunar-original.jar'; bytes = $jarSize; sha256 = $jarHash }
    vineflower = [ordered]@{ path = 'decompiled/tools/vineflower/vineflower-1.12.0.jar'; bytes = $vfSize; sha256 = $vfHash; help_exit = $helpExit; runs = $vfRecords }
    original_classes = $original
    javap = $javapRecords
    vineflower_outputs = $vfFiles
}
$manifest | ConvertTo-Json -Depth 20 | Set-Content -Encoding utf8NoBOM -LiteralPath (Join-Path $taskDir 'static-manifest.json')
if ($vfExit -ne 0) { throw "Vineflower failed ($vfExit)" }
$manifest | ConvertTo-Json -Depth 5
