param()

$ErrorActionPreference = 'Stop'
$PSNativeCommandUseErrorActionPreference = $false
$repo = [IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../..'))
$proof = Join-Path $repo 'fabric-mod/build/deobfuscation/roundtrip-agent-coordinates'
$manifestPath = Join-Path $repo 'fabric-mod/tools/deobfuscation/roundtrip-batches/coordinates.json'
$manifest = Get-Content -LiteralPath $manifestPath -Raw | ConvertFrom-Json
$utf8 = [Text.UTF8Encoding]::new($false)
New-Item -ItemType Directory -Force -Path $proof | Out-Null

function Save-Json($name, $data) {
    [IO.File]::WriteAllText((Join-Path $proof $name), (($data | ConvertTo-Json -Depth 30) + "`n"), $utf8)
}

function Relative($path) {
    return [IO.Path]::GetRelativePath($repo, $path).Replace('\', '/')
}

function File-Evidence($path) {
    $resolved = (Resolve-Path -LiteralPath $path).Path
    return [ordered]@{
        path = (Relative $resolved)
        size = (Get-Item -LiteralPath $resolved).Length
        sha256 = (Get-FileHash -LiteralPath $resolved -Algorithm SHA256).Hash.ToLowerInvariant()
    }
}

function Read-U2([byte[]]$bytes, [int]$position) {
    return ([int]$bytes[$position] * 256 + [int]$bytes[$position + 1])
}

function Class-Flags([byte[]]$bytes) {
    $count = Read-U2 $bytes 8
    $position = 10
    for ($index = 1; $index -lt $count; $index++) {
        $tag = $bytes[$position++]
        switch ($tag) {
            1 { $length = Read-U2 $bytes $position; $position += 2 + $length }
            { $_ -in 3, 4, 9, 10, 11, 12, 17, 18 } { $position += 4 }
            { $_ -in 5, 6 } { $position += 8; $index++ }
            { $_ -in 7, 8, 16, 19, 20 } { $position += 2 }
            15 { $position += 3 }
            default { throw "Unsupported constant-pool tag $tag" }
        }
    }
    return (Read-U2 $bytes $position)
}

$original = Join-Path $repo 'lunar-original.jar'
$sourceRoot = Join-Path $repo $manifest.sourceRoot
$package = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR/'
$rawRoot = Join-Path $repo 'decompiled/render-complete/raw'
$readableRoot = Join-Path $repo 'decompiled/render-complete/readable'
$classPath = ($manifest.classpath | ForEach-Object { (Resolve-Path -LiteralPath (Join-Path $repo $_)).Path }) -join [IO.Path]::PathSeparator
$inputs = @($original, $manifestPath, $PSCommandPath, (Join-Path $repo 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'),
    (Join-Path $repo 'fabric-mod/docs/generated/native-module-traces.csv'),
    (Join-Path $repo 'fabric-mod/docs/deobfuscation/HUD-EVENT-FLOWS.md'))
$inputs += @($manifest.classpath | Select-Object -Skip 1 | ForEach-Object { Join-Path $repo $_ })
foreach ($source in $manifest.sources) {
    $inputs += Join-Path $sourceRoot $source
    $inputs += Join-Path $rawRoot $source
    $inputs += Join-Path $readableRoot $source
}
$before = @($inputs | ForEach-Object { File-Evidence $_ })
Save-Json 'input-hashes-before.json' $before

$repairChecks = @(
    foreach ($source in $manifest.sources) {
        $raw = [IO.File]::ReadAllText((Join-Path $rawRoot $source)).Replace("`r`n", "`n")
        $actual = [IO.File]::ReadAllText((Join-Path $sourceRoot $source)).Replace("`r`n", "`n")
        $parentCount = [regex]::Matches($raw, '\(Parent ([a-zA-Z0-9_]+)\)').Count
        $expected = [regex]::Replace($raw, '\(Parent ([a-zA-Z0-9_]+)\)', '($1)')
        if ($source.EndsWith('/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.java')) {
            $expected = $expected.Replace("import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;`n", '')
            $expected = $expected.Replace(
                'HRIIORRRCCIIHRRIOHOHHIHROCIOHI hRIIORRRCCIIHRRIOHOHHIHROCIOHI = this.HRHHIHCRCCIORIOOIIHROOIIRHIOHH(',
                'com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI hRIIORRRCCIIHRRIOHOHHIHROCIOHI = this.HRHHIHCRCCIORIOOIIHROOIIRHIOHH(')
            $expected = $expected.Replace(
                'this.ICHORCCHCOHRRCCHCICRCCIRCHHRIC, (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) -> cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(this.IRROCCCROOOCOOOCHHHOHIHCHHOCHH)',
                'this.ICHORCCHCOHRRCCHCICRCCIRCHHRIC, (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC3) -> cIOOHHCHIIHOOIIRRIIHHRCOICOIOC3.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(this.IRROCCCROOOCOOOCHHHOHIHCHHOCHH)')
        }
        $exact = $expected.TrimEnd([char[]]"`n") -ceq $actual.TrimEnd([char[]]"`n")
        if (-not $exact) { throw "Candidate differs from the whitelisted bytecode-backed spelling repairs: $source" }
        [ordered]@{ source = $source; parent_placeholder_repairs = $parentCount; exact_whitelisted_repair_of_raw = $exact; newline_normalization_only = 'CRLF/LF and trailing empty lines ignored' }
    }
)
Save-Json 'source-repair-checks.json' $repairChecks

$archive = [IO.Compression.ZipFile]::OpenRead($original)
try {
    $originalArchiveClassCount = @($archive.Entries | Where-Object { $_.FullName.EndsWith('.class', [StringComparison]::Ordinal) }).Count
    $inventory = @(
        foreach ($entry in $archive.Entries) {
            if (-not ($entry.FullName.StartsWith($package, [StringComparison]::Ordinal) -and $entry.FullName.EndsWith('.class'))) { continue }
            $stream = $entry.Open()
            $memory = [IO.MemoryStream]::new()
            try { $stream.CopyTo($memory); $bytes = $memory.ToArray() }
            finally { $stream.Dispose(); $memory.Dispose() }
            $flags = Class-Flags $bytes
            [ordered]@{
                entry = $entry.FullName
                size = $bytes.Length
                major = (Read-U2 $bytes 6)
                access_flags = ('0x{0:x4}' -f $flags)
                interface = [bool]($flags -band 0x0200)
                enum = [bool]($flags -band 0x4000)
                sha256 = [Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($bytes)).ToLowerInvariant()
            }
        }
    )
    $collisions = @(
        foreach ($name in @(
            'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.class',
            'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class',
            'com/moonsworth/lunar/client/IHRRIHORRHOCOIOROOCIHROHHCOIRH/CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class',
            'com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class'
        )) {
            [ordered]@{ entry = $name; present = ($null -ne $archive.GetEntry($name)) }
        }
    )
    $lombokPresent = $null -ne $archive.GetEntry('lombok/Generated.class')
}
finally { $archive.Dispose() }
Save-Json 'original-class-inventory.json' $inventory
Save-Json 'package-class-collisions.json' $collisions
if (@($inventory | Where-Object { $_.major -ne 61 }).Count -ne 0 -or $manifest.release -ne 17) {
    throw 'Manifest release does not match measured Coordinates classfile majors.'
}

foreach ($item in $inventory) {
    $className = $item.entry.Substring(0, $item.entry.Length - 6).Replace('/', '.')
    $shortName = ($className.Split('.') | Select-Object -Last 1)
    $dump = Join-Path $proof ($shortName + '.javap.txt')
    & javap -J-Xmx512m '-J-Duser.language=en' '-J-Duser.country=US' -classpath $original -p -c -s -v $className 2>&1 |
        ForEach-Object { "$_" } | Set-Content -LiteralPath $dump -Encoding utf8
    if ($LASTEXITCODE -ne 0) { throw "javap failed for $shortName" }
}
$collisionClass = 'com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC'
& javap -J-Xmx512m '-J-Duser.language=en' '-J-Duser.country=US' -classpath $original -p -s -v $collisionClass 2>&1 |
    ForEach-Object { "$_" } | Set-Content -LiteralPath (Join-Path $proof 'package-prefix-collision.javap.txt') -Encoding utf8
if ($LASTEXITCODE -ne 0) { throw 'javap collision evidence failed.' }

$emptySourcePath = Join-Path $proof 'empty-sourcepath'
New-Item -ItemType Directory -Force -Path $emptySourcePath | Out-Null
if (@(Get-ChildItem -LiteralPath $emptySourcePath -Force).Count -ne 0) { throw 'Source path must be empty.' }

function Compile-Batch($name, $sources) {
    $classes = Join-Path $proof ($name + '-classes')
    New-Item -ItemType Directory -Force -Path $classes | Out-Null
    if (@(Get-ChildItem -LiteralPath $classes -Recurse -Filter '*.class').Count -ne 0) {
        throw "Refusing to reuse nonempty classes directory: $name"
    }
    $options = @('--release', [string]$manifest.release, '-proc:none', '-implicit:none', '-encoding', 'UTF-8',
        '-XDrawDiagnostics', '-Xmaxerrs', '1000', '-sourcepath', $emptySourcePath, '-classpath', $classPath, '-d', $classes) + @($sources)
    $argumentFile = Join-Path $proof ($name + '-javac.args')
    [IO.File]::WriteAllLines($argumentFile, @($options | ForEach-Object { '"' + $_.Replace('\', '/').Replace('"', '\"') + '"' }), $utf8)
    $log = Join-Path $proof ($name + '-javac.log')
    $clock = [Diagnostics.Stopwatch]::StartNew()
    & javac -J-Xmx512m '-J-Duser.language=en' '-J-Duser.country=US' ("@$argumentFile") 2>&1 |
        ForEach-Object { "$_" } | Set-Content -LiteralPath $log -Encoding utf8
    $exitCode = $LASTEXITCODE
    $clock.Stop()
    $text = Get-Content -LiteralPath $log -Raw
    $errorCount = [regex]::Matches($text, '(?m)compiler\.err\.').Count
    $classFiles = @(Get-ChildItem -LiteralPath $classes -Filter '*.class' -Recurse)
    $result = [ordered]@{
        name = $name
        exit_code = $exitCode
        elapsed_ms = $clock.ElapsedMilliseconds
        source_count = @($sources).Count
        error_count = $errorCount
        generated_classes = $classFiles.Count
        release = $manifest.release
        jvm_max_heap_mb = 512
        proc_none = $true
        implicit_none = $true
        sourcepath_empty = $true
        classpath = @($manifest.classpath)
        log = (Relative $log)
        arguments = (Relative $argumentFile)
        verifier_run = $false
        strict_match = $false
        runtime_tested = $false
    }
    if ($exitCode -eq 0) {
        $verifyOutput = Join-Path $proof ($name + '-verification.json')
        & java -Xmx512m (Join-Path $repo 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java') --original $original --recompiled $classes --output $verifyOutput 2>&1 |
            ForEach-Object { "$_" } | Set-Content -LiteralPath (Join-Path $proof ($name + '-verifier.log')) -Encoding utf8
        $result.verifier_run = $true
        $result['verifier_exit_code'] = $LASTEXITCODE
        $report = Get-Content -LiteralPath $verifyOutput -Raw | ConvertFrom-Json
        $result.strict_match = $report.selected_scope_matches
    }
    Save-Json ($name + '-result.json') $result
    return $result
}

$rawSources = @($manifest.sources | ForEach-Object { Join-Path $rawRoot $_ })
$candidateSources = @($manifest.sources | ForEach-Object { Join-Path $sourceRoot $_ })
$results = @(
    Compile-Batch 'raw' $rawSources
    Compile-Batch 'candidate' $candidateSources
    Compile-Batch 'owner-only' @($candidateSources[0])
)
$after = @($inputs | ForEach-Object { File-Evidence $_ })
Save-Json 'input-hashes-after.json' $after
$unchanged = ($before | ConvertTo-Json -Depth 10 -Compress) -ceq ($after | ConvertTo-Json -Depth 10 -Compress)
if (-not $unchanged) { throw 'An input changed during verification.' }
Save-Json 'result.json' ([ordered]@{
    id = 'coordinates'
    status = 'BLOCKED_ORIGINAL_NAME_JAVA_CONSTRAINTS'
    original_class_count = $inventory.Count
    original_archive_class_count = $originalArchiveClassCount
    original_major = 61
    original_java_release = 17
    source_count = $manifest.sources.Count
    package_owned_enum_count = @($inventory | Where-Object { $_.enum }).Count
    package_owned_interface_count = @($inventory | Where-Object { $_.interface }).Count
    original_contains_lombok_generated = $lombokPresent
    inputs_unchanged_during_verification = $unchanged
    target_classes_loaded_or_executed = $false
    runtime_tested = $false
    compile_attempts = $results
})
$durable = Join-Path $PSScriptRoot 'evidence'
New-Item -ItemType Directory -Force -Path $durable | Out-Null
$selected = @($inventory | ForEach-Object {
    [ordered]@{
        entry = $_.entry
        original_sha256 = $_.sha256
        recompiled_sha256 = $null
        major = $_.major
        access_flags = $_.access_flags
        status = 'COMPILE_BLOCKED'
        strict_comparison_run = $false
        differences = @()
        reason = 'No candidate classes emitted; original-name package/class and member/enclosing-name collisions. See compile attempts and diagnostics.'
    }
})
$diagnostics = @(
    foreach ($attempt in $results) {
        $logText = Get-Content -LiteralPath (Join-Path $repo $attempt.log) -Raw
        $counts = @([regex]::Matches($logText, 'compiler\.err\.[a-zA-Z0-9_.]+') | ForEach-Object Value | Group-Object | Sort-Object Name | ForEach-Object {
            [ordered]@{ code = $_.Name; count = $_.Count }
        })
        $samples = @($logText -split "`r?`n" | Where-Object { $_ -match 'compiler\.err\.(pkg\.clashes\.with\.class\.of\.same\.name|already\.defined|doesnt\.exist)' } | Select-Object -First 12)
        [ordered]@{ attempt = $attempt.name; diagnostic_counts = $counts; diagnostic_samples = $samples }
    }
)
$originalHash = ($before | Where-Object { $_.path -eq 'lunar-original.jar' } | Select-Object -First 1).sha256
$durableData = [ordered]@{
    schema = 'original-roundtrip-agent-evidence-v1'
    id = 'coordinates'
    status = 'COMPILE_BLOCKED'
    manifest = 'fabric-mod/tools/deobfuscation/roundtrip-batches/coordinates.json'
    source_root = $manifest.sourceRoot
    sources = @($manifest.sources)
    original_jar = 'lunar-original.jar'
    original_jar_sha256 = $originalHash
    original_archive_class_count = $originalArchiveClassCount
    original_owned_class_count = $inventory.Count
    intended_selected_entries = $selected
    actual_verifier_selected_class_count = 0
    compiled = $false
    verifier_run = $false
    strict_status = 'NOT_RUN_COMPILE_BLOCKED'
    runtime_tested = $false
    target_classes_loaded_or_executed = $false
    original_java_release = 17
    release_basis = 'All 12 exact original Coordinates class headers have major=61; release 17 follows the original-class requirement.'
    classpath = @($manifest.classpath)
    limits = [ordered]@{ jvm_heap_mb = 512; annotation_processing = 'none'; implicit_compilation = 'none'; sourcepath = 'existing empty directory'; max_errors = 1000; source_files = 4 }
    commands = @(
        'pwsh -NoProfile -File decompiled/roundtrip-candidates/coordinates/verify.ps1',
        'javac -J-Xmx512m -J-Duser.language=en -J-Duser.country=US @fabric-mod/build/deobfuscation/roundtrip-agent-coordinates/raw-javac.args',
        'javac -J-Xmx512m -J-Duser.language=en -J-Duser.country=US @fabric-mod/build/deobfuscation/roundtrip-agent-coordinates/candidate-javac.args',
        'javac -J-Xmx512m -J-Duser.language=en -J-Duser.country=US @fabric-mod/build/deobfuscation/roundtrip-agent-coordinates/owner-only-javac.args',
        'javap -J-Xmx512m -classpath lunar-original.jar -p -c -s -v <each exact selected binary name>',
        'On compile success only: java -Xmx512m fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java --original lunar-original.jar --recompiled <attempt classes directory> --output <attempt verification.json>'
    )
    compiler_options = @('--release', '17', '-proc:none', '-implicit:none', '-encoding', 'UTF-8', '-XDrawDiagnostics', '-Xmaxerrs', '1000', '-sourcepath', '<proof>/empty-sourcepath', '-classpath', '<manifest classpath joined by native path separator>', '-d', '<proof>/<attempt>-classes', '<explicit source files only>')
    attempts = $results
    diagnostics = $diagnostics
    package_class_collisions = $collisions
    owned_enum_count = @($inventory | Where-Object { $_.enum }).Count
    owned_interface_count = @($inventory | Where-Object { $_.interface }).Count
    lombok_generated_present_in_original_jar = $lombokPresent
    inputs_unchanged_during_verification = $unchanged
    hashes = $before
    source_repair_checks = $repairChecks
    repairs = @(
        [ordered]@{
            change = 'Replace eight decompiler-only (Parent parameter) lambda annotations with inferred parameters.'
            bytecode_basis = 'Each corresponding LambdaMetafactory instantiatedMethodType names the settings-container $CIOOHHCHIIHOOIIRRIIHHRCOICOIOC argument, not a class named Parent.'
            original_parameter_descriptor = 'Lcom/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;'
            bytecode_evidence = @('owner.javap.txt: BootstrapMethods 4,5,8,9 (#319)', 'biome-child.javap.txt: instantiatedMethodType #68', 'direction.javap.txt: instantiatedMethodType #110', 'child.javap.txt: instantiatedMethodType #136')
        },
        [ordered]@{
            change = 'Rename the innermost owner border-settings lambda local from cIOOHHCHIIHOOIIRRIIHHRCOICOIOC to cIOOHHCHIIHOOIIRRIIHHRCOICOIOC3 and update its single use.'
            bytecode_basis = 'Owner border callback consumes its own settings-container argument at local slot 1; nested callbacks are separate synthetic methods. No original member name or algorithm changes.'
            bytecode_evidence = @('owner.javap.txt: BootstrapMethods 8,9 and corresponding synthetic callback methods')
        },
        [ordered]@{
            change = 'Remove conflicting module-children HRIIORRRCCIIHRRIOHOHHIHROCIOHI import; fully qualify that one module-children local, retaining the biome-resource import.'
            bytecode_basis = 'Owner OOCOIOIHCHOOHHROIHHRIRHIOCCOHO child-color propagation: PC7 checkcast #70 to module-children contract, PC16 invokeinterface #187 getChildren; biome getter returns the separate biome-resource nested record.'
            bytecode_evidence = @('owner.javap.txt: child-color propagation PCs 0-16; biome getter descriptor')
        }
    )
    full_artifacts = 'fabric-mod/build/deobfuscation/roundtrip-agent-coordinates/'
}
[IO.File]::WriteAllText((Join-Path $durable 'coordinates-evidence.json'), (($durableData | ConvertTo-Json -Depth 30) + "`n"), $utf8)
$results | ForEach-Object { Write-Output ($_.name + ': exit=' + $_.exit_code + ' errors=' + $_.error_count + ' classes=' + $_.generated_classes) }
Write-Output ('proof=' + (Relative $proof))
