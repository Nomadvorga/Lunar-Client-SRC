. "$PSScriptRoot/common.ps1"
if (Test-Path "$Own/implementation-selection.json") { throw 'Implementation preparation exists.' }
$Raw='decompiled/render-complete/raw'
$Selected=@('packetenrichment/v1/Miss','title/v1/ResetTitlesMessage','cosmetic/v1/ResetSpraysMessage','stopwatch/v1/ResetTimersMessage') | ForEach-Object { "com/lunarclient/apollo/$_.java" }
$Old=Get-Content "$Own/selection.json" -Raw | ConvertFrom-Json
$Before=@($Selected | ForEach-Object { $p="$Raw/$_"; [ordered]@{path=$p;sha256=Hash $p;bytes=(Get-Item $p).Length} })
Save "$Own/evidence/implementation-protected-before.json" $Before
$Ordinary=@((Get-Content $Old.ordinary_baseline.path -Raw | ConvertFrom-Json).ordinary_entries)
$Adapted=@((Get-Content $Old.adapted_baseline.path -Raw | ConvertFrom-Json).classes | ForEach-Object {$_.entry})
$Zip=[IO.Compression.ZipFile]::OpenRead((Join-Path $Root 'lunar-original.jar'))
$Records=@();$Originals=@()
try {
    foreach ($s in $Selected) {
        if ($Old.previous_tested_sources -ccontains $s) { throw 'Old tested source.' }
        $Stem=$s.Substring(0,$s.Length-5)
        $Classes=@($Zip.Entries | Where-Object { $_.FullName -ceq "$Stem.class" -or ($_.FullName.StartsWith($Stem+'$',[StringComparison]::Ordinal) -and $_.FullName.EndsWith('.class',[StringComparison]::Ordinal)) } | Sort-Object FullName)
        if ($Classes.Count -eq 0) { throw 'Missing source closure.' }
        $Destination="$Own/sources/$s"; New-Item -ItemType Directory -Path (Split-Path $Destination) -Force | Out-Null
        Copy-Item -LiteralPath "$Raw/$s" -Destination $Destination
        $Records += [ordered]@{source=$s;raw="$Raw/$s";candidate=$Destination;raw_sha256=Hash "$Raw/$s";initial_candidate_sha256=Hash $Destination;original_entries=@($Classes.FullName)}
        foreach ($c in $Classes) {
            if ($Ordinary -ccontains $c.FullName -or $Adapted -ccontains $c.FullName -or $Old.historical92_entries -ccontains $c.FullName) { throw 'Baseline overlap.' }
            $Bytes=ZipBytes $c; $Major=256*[int]$Bytes[6]+[int]$Bytes[7]
            if ($Major -ne 52) { throw 'Not JDK8 scope.' }
            $Originals += [ordered]@{entry=$c.FullName;source=$s;sha256=ByteHash $Bytes;bytes=$Bytes.Length;major=$Major}
        }
    }
} finally { $Zip.Dispose() }
$Names=@($Originals | ForEach-Object {$_.entry.Substring(0,$_.entry.Length-6).Replace('/','.')})
$DArgs=@('-classpath',(Join-Path $Root 'lunar-original.jar'),'-p','-c','-s','-verbose')+$Names
& $Javap @DArgs 2>&1 | Set-Content "$Own/evidence/original-implementations-jdk8-verbose.txt" -Encoding utf8NoBOM
$Exit=$LASTEXITCODE
Save "$Own/evidence/implementation-preparation-invocations.json" @{disassembly=@{command=@($Javap)+$DArgs;exit=$Exit};target_compiler_invocations=0;hypothesis='Four previously untested no-field protobuf messages have no Deprecated annotations; bytecode-declared checked exceptions lost by CFR can be restored in source before actual JDK8 compilation.'}
if ($Exit -ne 0) { throw 'Implementation disassembly failed.' }
Save "$Own/implementation-selection.json" ([ordered]@{schema='apollo-protobuf-v6-implementation-selection-v1';source_count=$Records.Count;original_closure_count=$Originals.Count;sources=$Records;originals=$Originals;ordinary_overlap=@();adapted_overlap=@();historical92_overlap=@();hypothesis='Recover small no-field generated message implementations with exact bytecode-backed checked-exception declarations.';source_repairs_pending_original_disassembly_review=$true})
Write-Output "Prepared $($Records.Count) implementation units / $($Originals.Count) original classes."
