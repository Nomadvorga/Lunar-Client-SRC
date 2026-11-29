$ErrorActionPreference = 'Stop'
Set-StrictMode -Version Latest
$Root = [IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../../..'))
$Rel = 'decompiled/roundtrip-candidates/hud-math-parity-v4'
$Candidate = Join-Path $Root $Rel
$Destination = Join-Path $Candidate 'inputs'
if (Test-Path -LiteralPath $Destination) { throw 'Frozen input tree already exists' }
New-Item -ItemType Directory -Path $Destination | Out-Null
$V = 'com/moonsworth/lunar/client/util/IROHHIRHRCOOHRHIOOCRHCHHIIRRII'
$S = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOOIOHCCCRHHIIRHHIORRIOIRORICO'
$VB = 'decompiled/roundtrip-candidates/hud-editor-v3'
$SB = 'decompiled/roundtrip-candidates/hud-editor-v2'
$Measured = Get-Content -LiteralPath (Join-Path $Candidate 'evidence/run-01/report.json') -Raw | ConvertFrom-Json
$Records = [Collections.Generic.List[object]]::new()
function Hash([string]$Path) { (Get-FileHash -LiteralPath $Path -Algorithm SHA256).Hash.ToLowerInvariant() }
function Record([string]$Saved,[string]$Origin,[string]$Expected) {
    $Path = Join-Path $Destination $Saved
    $Actual = Hash $Path
    if ($Actual -cne $Expected) { throw "Frozen input does not match measured bytes: $Saved" }
    $Records.Add([ordered]@{path="$Rel/inputs/$Saved";origin=$Origin;sha256=$Actual;bytes=(Get-Item -LiteralPath $Path).Length})
}
$Jar = Join-Path $Root 'lunar-original.jar'
if ((Hash $Jar) -cne '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441') { throw 'Original jar changed' }
$Zip = [IO.Compression.ZipFile]::OpenRead($Jar)
try {
    foreach ($entry in @(
        @($V,'1fef792469d56602d372509793c9f833e463ff62cf43498c17fbd17df0f9fc6b'),
        @($S,'6196ff22e89a6d8e6317c19da2cf04aa2bc071fcda17a9c95dc65a047f942bf3')
    )) {
        $name = "$($entry[0]).class"
        $ze = $Zip.GetEntry($name)
        if ($null -eq $ze -or $ze.Length -gt 65536) { throw 'Missing/oversized original entry' }
        $saved = "original/$name"
        $p = Join-Path $Destination $saved
        New-Item -ItemType Directory -Path (Split-Path -Parent $p) -Force | Out-Null
        $inputStream=$ze.Open()
        $outputStream=[IO.File]::Open($p,[IO.FileMode]::CreateNew)
        try { $inputStream.CopyTo($outputStream) } finally { $outputStream.Dispose(); $inputStream.Dispose() }
        Record $saved "lunar-original.jar!/$name" $entry[1]
    }
} finally { $Zip.Dispose() }
$Copies = @(
    @("$VB/proof-workspace/fabric-mod/build/trial-05-final/classes/$V.class","recovered/$V.class"),
    @("fabric-mod/build/deobfuscation/roundtrip-agent-hud-editor-v2/final/classes/$S.class","recovered/$S.class"),
    @("$VB/sources/$V.java",'sources/vector.java'),
    @("$SB/sources/$S.java",'sources/size.java')
)
foreach ($copy in $Copies) {
    $Pin = @($Measured.inputs | Where-Object { $_.PSObject.Properties['path'] -and $_.path -ceq $copy[0] })
    if ($Pin.Count -ne 1) { throw 'Missing measured input pin' }
    $p = Join-Path $Destination $copy[1]
    New-Item -ItemType Directory -Path (Split-Path -Parent $p) -Force | Out-Null
    Copy-Item -LiteralPath (Join-Path $Root $copy[0]) -Destination $p
    Record $copy[1] $copy[0] $Pin[0].sha256
}
$PriorPins = @(Get-Content -LiteralPath (Join-Path $Candidate 'evidence/run-01/protected-before.json') -Raw | ConvertFrom-Json)
foreach ($copy in @(
    @("$VB/evidence/trial-05-final/class-equivalence.compact.json",'prior/vector-strict.json'),
    @("$SB/evidence/final/class-equivalence.compact.json",'prior/size-strict.json')
)) {
    $Pin = @($PriorPins | Where-Object path -CEQ $copy[0])
    if ($Pin.Count -ne 1) { throw 'Missing protected prior report' }
    $p = Join-Path $Destination $copy[1]
    New-Item -ItemType Directory -Path (Split-Path -Parent $p) -Force | Out-Null
    Copy-Item -LiteralPath (Join-Path $Root $copy[0]) -Destination $p
    Record $copy[1] $copy[0] $Pin[0].sha256
}
[ordered]@{
    schema='hud-math-parity-frozen-inputs-v4';source='measured, pinned v3 vector / v2 size; byte copies only';
    distinct_real_classes=2;real_class_trials_added=0;target_compilations=0;classfiles_rewritten=$false;
    original_jar_sha256=(Hash $Jar);files=@($Records.ToArray());
    command=@('pwsh','-NoProfile','-File',"$Rel/tools/Save-FrozenInputs.ps1")
} | ConvertTo-Json -Depth 20 | Set-Content -LiteralPath (Join-Path $Destination 'manifest.json') -Encoding utf8NoBOM
Write-Output "PASS: froze $($Records.Count) pinned files without evaluation or compilation"
