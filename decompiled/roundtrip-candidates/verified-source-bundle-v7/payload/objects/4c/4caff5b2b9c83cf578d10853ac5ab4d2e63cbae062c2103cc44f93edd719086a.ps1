. "$PSScriptRoot/common.ps1"
if (Test-Path "$Own/selection.json") { throw 'Preparation exists; no replay.' }
New-Item -ItemType Directory -Path "$Own/evidence" -Force | Out-Null
$Raw = 'decompiled/render-complete/raw'
$Selected = @('evnt/v1/CharacterType','evnt/v1/GuiType','limb/v1/ArmorPiece','limb/v1/BodyPart','packetenrichment/v1/Direction','player/v1/EmbeddedCheckoutSupport','staffmod/v1/StaffMod','title/v1/TitleType') | ForEach-Object { "com/lunarclient/apollo/$_.java" }
$OrdinaryPath = 'decompiled/roundtrip-candidates/ordinary-cycle-index-v5/ordinary-union-index.json'
$ManualPath = 'decompiled/roundtrip-candidates/ordinary-cycle-index-v5/manual-ordinary-index.json'
$AdaptedPath = 'fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fifth-cycle/adapted-cycle-index/adapted-class-index.json'
$Consumed = @('lunar-original.jar','fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java','fabric-mod/tools/deobfuscation/OriginalRoundtrip.java',$Compiler,$Java,$Javap,$OrdinaryPath,$ManualPath,$AdaptedPath,'decompiled/roundtrip-candidates/cycle-v6-coordination/README.md','fabric-mod/docs/deobfuscation/roundtrip/FIFTH-CYCLE.md','fabric-mod/docs/deobfuscation/roundtrip/apollo-options-v5.md','fabric-mod/docs/deobfuscation/roundtrip/apollo-public-v4.md','decompiled/roundtrip-candidates/apollo-options-v5/prepare.ps1','decompiled/roundtrip-candidates/apollo-options-v5/measure.ps1','decompiled/roundtrip-candidates/apollo-public-v4/prepare.ps1') + @($Selected | ForEach-Object { "$Raw/$_" })
$PriorRoots = @('apollo-public','apollo-public-v2','apollo-public-v3','apollo-public-v4','apollo-api-v5','apollo-options-v5')
$PreviouslyTested = @()
foreach ($p in $PriorRoots) { $d="decompiled/roundtrip-candidates/$p/sources"; if (Test-Path $d) { foreach ($f in (Get-ChildItem $d -Recurse -File -Filter '*.java')) { $Consumed += Rel $f.FullName; $PreviouslyTested += [IO.Path]::GetRelativePath((Resolve-Path $d).Path,$f.FullName).Replace('\','/') } } }
$Before = @($Consumed | Sort-Object -Unique | ForEach-Object { [ordered]@{path=$_;sha256=Hash $_;bytes=(Get-Item -LiteralPath $_).Length} })
Save "$Own/evidence/protected-before.json" $Before
if ((Hash 'lunar-original.jar') -ne '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441') { throw 'Wrong original.' }
if ((Hash 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java') -ne 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991') { throw 'Wrong strict verifier.' }
$Ordinary = @((Get-Content $OrdinaryPath -Raw | ConvertFrom-Json).ordinary_entries)
$Adapted = @((Get-Content $AdaptedPath -Raw | ConvertFrom-Json).classes | ForEach-Object { $_.entry })
if ($Ordinary.Count -ne 192 -or $Adapted.Count -ne 41) { throw 'Baseline count drift.' }
$Zip=[IO.Compression.ZipFile]::OpenRead((Join-Path $Root 'lunar-original.jar'))
$Records=@(); $Originals=@()
try {
    $Historical = @($Zip.Entries | Where-Object { $_.FullName -cmatch '^com/lunarclient/apollo/mods/impl/.*\.class$' } | ForEach-Object { $_.FullName })
    if ($Historical.Count -ne 92) { throw 'Historical holders drift.' }
    foreach ($s in $Selected) {
        if ($PreviouslyTested -ccontains $s) { throw "Previously tested source: $s" }
        $Stem=$s.Substring(0,$s.Length-5)
        $Classes=@($Zip.Entries | Where-Object { $_.FullName -ceq "$Stem.class" -or ($_.FullName.StartsWith($Stem+'$',[StringComparison]::Ordinal) -and $_.FullName.EndsWith('.class',[StringComparison]::Ordinal)) } | Sort-Object FullName)
        if ($Classes.Count -eq 0) { throw "No original source closure $s" }
        $Destination="$Own/sources/$s"
        New-Item -ItemType Directory -Path (Split-Path $Destination) -Force | Out-Null
        Copy-Item -LiteralPath "$Raw/$s" -Destination $Destination
        $Records += [ordered]@{source=$s;raw="$Raw/$s";candidate=$Destination;raw_sha256=Hash "$Raw/$s";candidate_sha256=Hash $Destination;original_entries=@($Classes.FullName)}
        foreach ($c in $Classes) {
            if ($Ordinary -ccontains $c.FullName -or $Adapted -ccontains $c.FullName -or $Historical -ccontains $c.FullName) { throw "Excluded class $($c.FullName)" }
            $Bytes=ZipBytes $c; $Major=256*[int]$Bytes[6]+[int]$Bytes[7]
            if ($Major -ne 52) { throw 'Not an actual JDK8 scope.' }
            $Originals += [ordered]@{entry=$c.FullName;source=$s;sha256=ByteHash $Bytes;bytes=$Bytes.Length;major=$Major}
        }
    }
    foreach ($e in @('com/google/protobuf/ProtocolMessageEnum.class','com/google/protobuf/Internal$EnumLiteMap.class','com/google/protobuf/Descriptors.class')) { if ($null -eq $Zip.GetEntry($e)) { throw "Missing actual dependency $e" } }
} finally { $Zip.Dispose() }
Save "$Own/selection.json" ([ordered]@{schema='apollo-protobuf-v6-selection-v1';source_count=$Records.Count;original_closure_count=$Originals.Count;sources=$Records;originals=$Originals;ordinary_baseline=@{path=$OrdinaryPath;count=192;sha256=Hash $OrdinaryPath};manual_baseline=@{path=$ManualPath;sha256=Hash $ManualPath};adapted_baseline=@{path=$AdaptedPath;count=41;sha256=Hash $AdaptedPath};historical92_entries=$Historical;previous_tested_sources=@($PreviouslyTested | Sort-Object -Unique);ordinary_overlap=@();adapted_overlap=@();historical92_overlap=@();hypothesis='Previously unmeasured standalone protobuf enum source units, including complete anonymous EnumLiteMap and compiler bridge closures, may match ordinary actual JDK8 compilation.';max_experiments=3;max_final_passing_subset=1;source_repairs=@();adaptations=@();serialization_or_runtime_equivalence_claimed=$false})
$Manifest=[ordered]@{schema='original-roundtrip-batch-v1';id='apollo-protobuf-v6-raw-enums';release=8;sourceRoot="$Own/sources";sources=@($Selected);classpath=@('lunar-original.jar')}
Save "$Own/evidence/raw-enums-manifest.json" $Manifest
$Version=& $Compiler -version 2>&1 | Out-String; $VersionExit=$LASTEXITCODE
$Version | Set-Content "$Own/evidence/compiler-version.txt" -Encoding utf8NoBOM
$Names=@($Originals | ForEach-Object {$_.entry.Substring(0,$_.entry.Length-6).Replace('/','.')})
$Args=@('-classpath',(Join-Path $Root 'lunar-original.jar'),'-p','-c','-s','-verbose')+$Names
& $Javap @Args 2>&1 | Set-Content "$Own/evidence/original-jdk8-verbose.txt" -Encoding utf8NoBOM
$Exit=$LASTEXITCODE
Save "$Own/evidence/preparation-invocations.json" ([ordered]@{compiler_version=@{command=@($Compiler,'-version');exit=$VersionExit};disassembly=@{command=@($Javap)+$Args;exit=$Exit};preparation_command="& './$Own/prepare.ps1'";initial_environment_diagnostic=@{command="python --version";exit=1;result='Python alias unavailable; no Python used, installed or downloaded.'};target_compiler_experiments=0;target_classes_loaded_or_executed=$false})
if ($Exit -ne 0 -or $VersionExit -ne 0 -or $Version -notmatch '1.8.0_492') { throw 'Preparation command failed.' }
Write-Output "Prepared $($Records.Count) new source units / $($Originals.Count) original closure entries."
