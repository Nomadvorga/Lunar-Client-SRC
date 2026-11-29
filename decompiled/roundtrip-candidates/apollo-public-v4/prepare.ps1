. (Join-Path $PSScriptRoot 'common.ps1')
AssertUnsealed
if ((Test-Path $proof) -or (Test-Path $sourceRoot)) { throw 'Refusing to repeat preparation.' }
$selection=Get-Content (Join-Path $owned 'selection.json') -Raw | ConvertFrom-Json
$sources=@($selection.groups.PSObject.Properties | ForEach-Object {$_.Value} | ForEach-Object {'com/lunarclient/apollo/'+$_})
if ($sources.Count -gt 40 -or $sources.Count -ne @($sources | Sort-Object -Unique).Count) { throw 'Source bound or uniqueness violated.' }
if ((Hash $original) -ne '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441') { throw 'Unexpected original JAR.' }
$priorReports=@('decompiled/roundtrip-candidates/apollo-public/evidence/strict-accepted.compact.json','decompiled/roundtrip-candidates/apollo-public-v2/evidence/strict-registered.compact.json','decompiled/roundtrip-candidates/apollo-public-v3/evidence/strict-registered.compact.json')
$prior=@($priorReports | ForEach-Object {(Get-Content (Join-Path $root $_) -Raw | ConvertFrom-Json -Depth 100).results} | Where-Object {$_.status -eq 'MATCH'} | ForEach-Object {$_.entry})
if ($prior.Count -ne 124 -or @($prior | Sort-Object -Unique).Count -ne 124) { throw 'Prior 13+41+70 ledger differs.' }
$v2Path='decompiled/roundtrip-candidates/apollo-public-v2/evidence/evidence.json'
$v3Path='decompiled/roundtrip-candidates/apollo-public-v3/evidence/preparation.json'
$previousSources=@((Get-Content (Join-Path $root $v2Path) -Raw | ConvertFrom-Json -Depth 100).sourceEvidence.source)+@((Get-Content (Join-Path $root $v3Path) -Raw | ConvertFrom-Json -Depth 100).sourceEvidence.source)+@((Get-Content (Join-Path $root 'fabric-mod/tools/deobfuscation/roundtrip-batches/apollo-public.json') -Raw | ConvertFrom-Json).sources)
if (@($sources | Where-Object {$_ -in $previousSources -or $_ -match '/mods/impl/'}).Count) { throw 'Selected a previously measured source.' }
New-Item -ItemType Directory -Force $proof,$sourceRoot,$evidence,(Join-Path $evidence 'trials') | Out-Null
$archive=[IO.Compression.ZipFile]::OpenRead($original)
try {
    $historical=@($archive.Entries | Where-Object {$_.FullName -match '^com/lunarclient/apollo/mods/impl/.*\.class$'} | Sort-Object FullName | ForEach-Object {$_.FullName})
    if ($historical.Count -ne 92) { throw 'Expected all 92 historical holder entries.' }
    $records=@(foreach($source in $sources) {
        $raw=Join-Path $rawRoot $source; $target=Join-Path $sourceRoot $source
        New-Item -ItemType Directory -Force (Split-Path $target) | Out-Null
        Copy-Item -LiteralPath $raw -Destination $target
        $stem=$source.Substring(0,$source.Length-5)
        $classes=@($archive.Entries | Where-Object {$_.FullName -eq ($stem+'.class') -or ($_.FullName.StartsWith($stem+'$') -and $_.FullName.EndsWith('.class'))} | Sort-Object FullName | ForEach-Object {
            $stream=$_.Open(); $memory=[IO.MemoryStream]::new()
            try {$stream.CopyTo($memory); $bytes=$memory.ToArray()} finally {$stream.Dispose(); $memory.Dispose()}
            $major=[int]$bytes[6]*256+[int]$bytes[7]
            if($major -ne 52){throw ('Explicit JDK split required for '+$_.FullName+' major='+$major)}
            [ordered]@{entry=$_.FullName; binaryName=$_.FullName.Substring(0,$_.FullName.Length-6).Replace('/','.'); major=$major; sha256=[Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($bytes)).ToLowerInvariant()}
        })
        if (-not ($stem+'.class' -in $classes.entry)) { throw ('Missing original '+$stem) }
        if (@($classes.entry | Where-Object {$_ -in $prior -or $_ -in $historical}).Count) { throw 'Prior class overlap.' }
        [ordered]@{source=$source; rawPath=(Relative $raw); candidatePath=(Relative $target); rawSha256=(Hash $raw); copiedSha256=(Hash $target); byteIdenticalAtCopy=(Hash $raw) -eq (Hash $target); originalClasses=$classes}
    })
} finally {$archive.Dispose()}
$inputs=@($runner,$verifier,$javac,$javap,$java,$original,$lombok)+@($priorReports | ForEach-Object {Join-Path $root $_})+@((Join-Path $root $v2Path),(Join-Path $root $v3Path),(Join-Path $root 'fabric-mod/docs/deobfuscation/roundtrip/THIRD-CYCLE.md'),(Join-Path $root 'fabric-mod/docs/deobfuscation/roundtrip/apollo-public-v3.md'))
$tools=@($inputs | Sort-Object -Unique | ForEach-Object {[ordered]@{path=$_;sha256=(Hash $_)}})
$prep=[ordered]@{schema='apollo-public-v4-preparation-v1'; measuredAtUtc=[DateTime]::UtcNow.ToString('o'); sourceCount=$sources.Count; compilerVersion=@(& $javac -version 2>&1 | ForEach-Object {$_.ToString()}); runtimeVersion=@(& $java -version 2>&1 | ForEach-Object {$_.ToString()}); tools=$tools; sourceEvidence=$records; priorOrdinaryClassEntries=$prior; historicalHolderEntries=$historical; previousTestedSources=@($previousSources | Sort-Object -Unique); selectedOverlap=@(); compilerChoice='All selected original majors are52; actual javac1.8.0_492 only. JDK21 launches unchanged tools only; JDK17 compilation unnecessary.'; constraints=@('29 new selected sources, at most40; four compiler batches total including registered.','Original dependencies plus existing Lombok annotations only; no processing, hidden classpath, stubs, output editing, oracle changes or client execution.','No old completed trial replay; no network, Git, Gradle or subagents.'); inspectedNotTested=@([ordered]@{source='com/lunarclient/apollo/stats/ApolloStatsThread.java';reason='Raw heartbeat thread has erased metadata locals and explicit synthetic lambda body; outside bounded API/option/response selection. No scheduler recovery claimed.'},[ordered]@{source='com/lunarclient/apollo/option/ConfigOptions.java';reason='Configurate dependency absent locally as recorded in v3; no stubs/downloads. No attempt.'})}
SaveJson $prep (Join-Path $evidence 'preparation.json')
$disassembly=SaveDisassembly $original @($records | ForEach-Object {$_.originalClasses.binaryName}) (Join-Path $evidence 'original-jdk8-verbose.txt')
SaveJson $disassembly (Join-Path $evidence 'original-disassembly-command.json')
Write-Output ('preparedSources='+$sources.Count+' originalClasses='+@($records | ForEach-Object {$_.originalClasses}).Count+' priorExcluded='+$prior.Count+' historicalExcluded='+$historical.Count)
