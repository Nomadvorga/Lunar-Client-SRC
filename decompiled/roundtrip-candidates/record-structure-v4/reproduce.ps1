param([switch]$Seal)
$ErrorActionPreference = 'Stop'
$repo = (Resolve-Path (Join-Path $PSScriptRoot '../../..')).Path
$scope = $PSScriptRoot
$build = Join-Path $repo 'fabric-mod/build/deobfuscation/roundtrip-agent-record-structure-v4'
$tool = Join-Path $repo 'fabric-mod/tools/deobfuscation/RecordStructureAudit.java'
$doc = Join-Path $repo 'fabric-mod/docs/deobfuscation/roundtrip/record-structure-v4.md'
$javac = 'C:\Program Files\Eclipse Adoptium\jdk-17.0.19.10-hotspot\bin\javac.exe'
$java = 'C:\Program Files\Eclipse Adoptium\jdk-21.0.11.10-hotspot\bin\java.exe'
$javap = 'C:\Program Files\Eclipse Adoptium\jdk-21.0.11.10-hotspot\bin\javap.exe'
$evidence = Join-Path $scope 'evidence'
function Write-Json($Path, $Value) {
    $Value | ConvertTo-Json -Depth 100 | Set-Content -LiteralPath $Path -Encoding utf8NoBOM
}
function Hash-Fact($Path) {
    $item = Get-Item -LiteralPath $Path
    [ordered]@{ path = [IO.Path]::GetRelativePath($repo, $item.FullName).Replace('\','/'); bytes = $item.Length; sha256 = (Get-FileHash -LiteralPath $Path -Algorithm SHA256).Hash.ToLowerInvariant() }
}
if ($Seal) {
    if (Test-Path (Join-Path $scope 'FINAL-SHA256.json')) { throw 'Seal already exists; do not rewrite a sealed scope.' }
    if (!(Test-Path $doc)) { throw 'Documentation is required before sealing.' }
    $paths = @($tool, $doc) + @(Get-ChildItem $scope -File -Recurse | ForEach-Object FullName)
    $facts = @($paths | Sort-Object -Unique | ForEach-Object { Hash-Fact $_ })
    $sealPath = Join-Path $scope 'FINAL-SHA256.json'
    Write-Json $sealPath ([ordered]@{
        schema_version = 1; policy = 'authored-tool-doc-scope-except-inventory-itself';
        strict_match_proven = $false; runtime = $false; whole = $false;
        exclusions = @('This inventory itself; its SHA-256 is returned separately', 'Ephemeral build tree; output hashes are bound by evidence/build-outputs.json');
        files = $facts
    })
    # Final write above. Do not edit any authored artifact after this point.
    Hash-Fact $sealPath | ConvertTo-Json
    exit 0
}
if (Test-Path (Join-Path $scope 'FINAL-SHA256.json')) { throw 'Scope is sealed. Reproduce only in a separate copy.' }
New-Item -ItemType Directory -Force $build, $evidence | Out-Null
$protected = @(
    (Join-Path $repo 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'),
    (Join-Path $repo 'lunar-original.jar'),
    (Join-Path $repo 'fabric-mod/tools/web-runtime/runtime/webosr.jar')
)
$before = @($protected | ForEach-Object { Hash-Fact $_ })
Write-Json (Join-Path $evidence 'protected-before.json') $before
function Run-Saved($Name, $Executable, [string[]]$Arguments) {
    $result = Join-Path $evidence "$Name.result.json"
    if (Test-Path $result) {
        $existing = Get-Content $result -Raw | ConvertFrom-Json
        if ($existing.exit_code -eq 0) { Write-Host "Preserved completed $Name"; return }
        throw "Prior $Name failed; inspect persisted evidence before retrying."
    }
    Write-Json (Join-Path $evidence "$Name.command.json") ([ordered]@{
        executable = $Executable; executable_sha256 = (Get-FileHash $Executable -Algorithm SHA256).Hash.ToLowerInvariant();
        arguments = @($Arguments); working_directory = $repo;
        purpose = 'Offline auditor or synthetic fixtures only. Never defines or executes original/generated client classes.'
    })
    $out = Join-Path $evidence "$Name.stdout.log"
    $err = Join-Path $evidence "$Name.stderr.log"
    & $Executable @Arguments 1> $out 2> $err
    $code = $LASTEXITCODE
    Write-Json $result ([ordered]@{ exit_code = $code; stdout_sha256 = (Get-FileHash $out -Algorithm SHA256).Hash.ToLowerInvariant(); stderr_sha256 = (Get-FileHash $err -Algorithm SHA256).Hash.ToLowerInvariant() })
    if ($code -ne 0) { throw "$Name failed with $code; see $err" }
}
Push-Location $repo
try {
    Run-Saved 'javac17-version' $javac @('-version')
    Run-Saved 'java21-version' $java @('-version')
    $toolClasses = Join-Path $build 'tool-classes'
    $fixtureClasses = Join-Path $build 'fixture-classes'
    New-Item -ItemType Directory -Force $toolClasses, $fixtureClasses | Out-Null
    Run-Saved 'compile-tool' $javac @('-J-Xmx512m','--release','17','-proc:none','-implicit:none','-d',$toolClasses,$tool)
    Run-Saved 'compile-fixtures' $javac @('-J-Xmx512m','--release','17','-proc:none','-implicit:none','-parameters','-d',$fixtureClasses,(Join-Path $scope 'tests/Fixtures.java'))
    Run-Saved 'selftest' $java @('-Xmx512m','-cp',$toolClasses,'RecordStructureAudit','selftest',$fixtureClasses,(Join-Path $evidence 'selftest.json'))
    Run-Saved 'fixture-full-facts' $java @('-Xmx512m','-cp',$toolClasses,'RecordStructureAudit','inspect',(Join-Path $evidence 'fixture-full-facts.json'),(Join-Path $fixtureClasses 'Normal.class'),(Join-Path $fixtureClasses 'Zero.class'),(Join-Path $fixtureClasses 'Fixtures$Generic.class'))
    $eventEntries = @(
        'com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO.class',
        'com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class'
    )
    $eventOriginal = Join-Path $repo 'decompiled/roundtrip-candidates/events-v3/evidence/proof-01/original-inputs'
    $eventGeneration = Join-Path $repo 'fabric-mod/build/deobfuscation/roundtrip-agent-events-v2/raw-listener/classes'
    Run-Saved 'events-saved-comparison' $java (@('-Xmx512m','-cp',$toolClasses,'RecordStructureAudit','compare',(Join-Path $evidence 'events-saved-comparison.json'),$eventOriginal,$eventGeneration) + $eventEntries)
    $webEntries = @('com/moonsworth/webosr/handler/FileSystem$Payload.class','com/moonsworth/webosr/javascript/FunctionBus$MethodInstancePair.class')
    $webOriginal = Join-Path $repo 'decompiled/roundtrip-candidates/webosr-v3/build/inventory/original-classes'
    $webGeneration = Join-Path $repo 'decompiled/roundtrip-candidates/webosr-v3/build/trial-02-overlay/all-classes'
    Run-Saved 'webosr-saved-comparison' $java (@('-Xmx512m','-cp',$toolClasses,'RecordStructureAudit','compare',(Join-Path $evidence 'webosr-saved-comparison.json'),$webOriginal,$webGeneration) + $webEntries)
    Run-Saved 'events-original-javap' $javap (@('-p','-v','-c') + @($eventEntries | ForEach-Object { Join-Path $eventOriginal $_ }))
    Run-Saved 'webosr-original-javap' $javap (@('-p','-v','-c') + @($webEntries | ForEach-Object { Join-Path $webOriginal $_ }))
    $inputFacts = @()
    foreach ($entry in $eventEntries) { $inputFacts += Hash-Fact (Join-Path $eventOriginal $entry); $gen = Join-Path $eventGeneration $entry; if (Test-Path $gen) { $inputFacts += Hash-Fact $gen } else { $inputFacts += [ordered]@{ path = [IO.Path]::GetRelativePath($repo,$gen).Replace('\','/'); status = 'MISSING_SAVED_GENERATION'; sha256 = $null } } }
    foreach ($entry in $webEntries) { $inputFacts += Hash-Fact (Join-Path $webOriginal $entry); $inputFacts += Hash-Fact (Join-Path $webGeneration $entry) }
    Write-Json (Join-Path $evidence 'selected-inputs.json') $inputFacts
    Write-Json (Join-Path $evidence 'build-outputs.json') @(Get-ChildItem $build -Recurse -File | Sort-Object FullName | ForEach-Object { Hash-Fact $_.FullName })
    $after = @($protected | ForEach-Object { Hash-Fact $_ })
    Write-Json (Join-Path $evidence 'protected-after.json') $after
    if (($before | ConvertTo-Json -Depth 10 -Compress) -ne ($after | ConvertTo-Json -Depth 10 -Compress)) { throw 'Protected inputs changed.' }
} finally { Pop-Location }
