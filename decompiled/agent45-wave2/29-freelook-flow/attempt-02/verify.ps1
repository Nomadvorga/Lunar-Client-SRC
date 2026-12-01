param([ValidatePattern('^[a-z0-9-]+$')][string]$RunId = 'check-1')
$ErrorActionPreference = 'Stop'
$repo = 'D:/projects/Lunar-client-crack'
$owned = Join-Path $repo 'decompiled/agent45-wave2/29-freelook-flow'
$attempt = Join-Path $owned 'attempt-02'
$run = Join-Path $attempt $RunId
if (Test-Path $run) { throw 'Use a new RunId to preserve prior artifacts.' }
$null = New-Item -ItemType Directory -Path $run
$utf8 = [System.Text.UTF8Encoding]::new($false)
$checks = [System.Collections.Generic.List[object]]::new()
$inventory = [System.Collections.Generic.List[object]]::new()
$commands = [System.Collections.Generic.List[object]]::new()
function Check($id, $condition, $details) {
    $checks.Add([ordered]@{ id = $id; pass = [bool]$condition; details = $details })
    if (-not $condition) { throw ('Static check failed: ' + $id) }
}
function Write-Json($name, $value) {
    [System.IO.File]::WriteAllText((Join-Path $run $name), (ConvertTo-Json -InputObject $value -Depth 12), $utf8)
}
$jar = Join-Path $repo 'lunar-original.jar'
$frozen = @(Get-Content -Raw (Join-Path $owned 'inputs.json') | ConvertFrom-Json)
$javap = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/javap.exe'
$priorCommands = @(Get-Content -Raw (Join-Path $owned 'commands.json') | ConvertFrom-Json)
$owners = @{}
$texts = @{}
Add-Type -AssemblyName System.IO.Compression.FileSystem
$zip = [System.IO.Compression.ZipFile]::OpenRead($jar)
try {
    foreach ($inputRecord in $frozen) {
        if ($inputRecord.kind -eq 'original-class-entry') {
            $entryName = $inputRecord.path.Split('!/', 2)[1]
            $entry = $zip.GetEntry($entryName)
            Check ('class-present:' + $entryName) ($null -ne $entry) $entryName
            $stream = $entry.Open()
            $sha = [System.Security.Cryptography.SHA256]::Create()
            try { $actual = [Convert]::ToHexString($sha.ComputeHash($stream)).ToLowerInvariant() }
            finally { $stream.Dispose(); $sha.Dispose() }
        } else {
            $actual = (Get-FileHash -Algorithm SHA256 (Join-Path $repo $inputRecord.path)).Hash.ToLowerInvariant()
        }
        Check ('frozen-sha256:' + $inputRecord.path) ($actual -ceq $inputRecord.sha256) $actual
    }
} finally { $zip.Dispose() }
foreach ($record in $priorCommands) {
    if (-not $record.output) { continue }
    $fileName = Split-Path -Leaf $record.output
    $alias = $fileName.Replace('.javap.txt', '')
    $arguments = [string[]]$record.arguments
    $output = & $javap @arguments 2>&1 | Out-String -Width 4096
    $exitCode = $LASTEXITCODE
    [System.IO.File]::WriteAllText((Join-Path $run $fileName), $output, $utf8)
    $commands.Add([ordered]@{ executable = $javap; arguments = $arguments; exit_code = $exitCode; output = $fileName })
    Check ('javap-exit:' + $alias) ($exitCode -eq 0) $exitCode
    $priorHash = (Get-FileHash -Algorithm SHA256 (Join-Path $repo $record.output)).Hash
    $freshHash = (Get-FileHash -Algorithm SHA256 (Join-Path $run $fileName)).Hash
    Check ('repeat-disassembly-sha256:' + $alias) ($priorHash -ceq $freshHash) $freshHash.ToLowerInvariant()
    $owners[$alias] = $arguments[-1].Replace('.', '/')
    $texts[$alias] = $output
}
function Method($alias, $name, $descriptor) {
    $pattern = '(?ms)^  [^\r\n]*' + [regex]::Escape($name) + '\([^\r\n]*\);\r?\n    descriptor: ' + [regex]::Escape($descriptor) + '\r?\n(?<body>.*?)(?=^  \S|^}|\z)'
    $matchesFound = [regex]::Matches($texts[$alias], $pattern)
    Check ('unique-method:' + $alias + ':' + $name + $descriptor) ($matchesFound.Count -eq 1) $matchesFound.Count
    $body = $matchesFound[0].Groups['body'].Value
    $instructions = [System.Collections.Generic.List[object]]::new()
    foreach ($match in [regex]::Matches($body, '(?m)^[ \t]+(?<pc>\d+):[ \t]+(?<op>[a-z][a-z0-9_]*)[ \t]*(?<operand>[^\r\n]*)')) {
        $instructions.Add([ordered]@{ pc = [int]$match.Groups['pc'].Value; opcode = $match.Groups['op'].Value; operand = $match.Groups['operand'].Value.Trim() })
    }
    $row = [ordered]@{ alias = $alias; owner = $owners[$alias]; method = $name; descriptor = $descriptor; instructions = $instructions.ToArray(); dump = $alias + '.javap.txt' }
    $inventory.Add($row)
    return $row
}
function At($method, $pc, $opcode, $operandPattern = '') {
    $rows = @($method.instructions | Where-Object { $_.pc -eq $pc })
    $ok = $rows.Count -eq 1 -and $rows[0].opcode -ceq $opcode -and $rows[0].operand -match $operandPattern
    Check ($method.alias + ':' + $method.method + ':pc' + $pc) $ok @($rows)
}
$key = 'com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/HCOOHOOCIIIHOICIOCHCOCCOIIIIIH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'
$base = $owners['keybase']
$keyboardEvent = 'com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'
$config = '(Lcom/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;)V'
$keyboard = Method 'dispatcher' 'HRIIORRRCCIIHRRIOHOHHIHROCIOHI' ('(L' + $keyboardEvent + ';)V')
At $keyboard 38 'getstatic' '\.DOWN:L'
At $keyboard 44 'iconst_1'
At $keyboard 48 'iconst_0'
At $keyboard 49 'invokevirtual' 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC:.*;Z\)V$'
$dispatch = Method 'dispatcher' 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC' ('(L' + $key + ';L' + $base + ';Z)V')
At $dispatch 23 'invokeinterface' '\.isEnabled:\(\)Z$'
At $dispatch 61 'invokevirtual' '\.isKeyDown:\(\)Z$'
At $dispatch 74 'iload_3'
At $dispatch 75 'ifeq' '^142$'
At $dispatch 79 'invokestatic' 'java/lang/System.currentTimeMillis:\(\)J$'
At $dispatch 82 'invokevirtual' '\.IOHORHROICOIIHOCIHCRCCIOHHIHRH:\(J\)V$'
At $dispatch 86 'iconst_1'
At $dispatch 87 'invokevirtual' '\.HHHICCOCCOHIICCHRIHIOOOHHHROHH:\(Z\)V$'
At $dispatch 133 'invokeinterface' 'java/lang/Runnable.run:\(\)V$'
At $dispatch 143 'invokevirtual' '\.isDown:\(\)Z$'
At $dispatch 156 'iload_3'
At $dispatch 157 'ifne' '^287$'
At $dispatch 161 'iconst_0'
At $dispatch 162 'invokevirtual' '\.HHHICCOCCOHIICCHRIHIOOOHHHROHH:\(Z\)V$'
At $dispatch 165 'invokestatic' 'java/lang/System.currentTimeMillis:\(\)J$'
At $dispatch 169 'invokevirtual' '\.HIOHCHOIOIHRCIICRIOHROCCOHORIH:\(\)J$'
At $dispatch 172 'lsub'
At $dispatch 174 'invokevirtual' '\.OIICIIRHCICIHORRCRIOCIORRORCIH:\(\)I$'
At $dispatch 178 'lcmp'
At $dispatch 179 'ifgt' '^235$'
At $dispatch 225 'iconst_1'
At $dispatch 226 'invokeinterface' 'BooleanConsumer.accept:\(Z\)V$'
At $dispatch 278 'iconst_0'
At $dispatch 279 'invokeinterface' 'BooleanConsumer.accept:\(Z\)V$'
$ctor = Method 'keybase' 'COIRICIRIIORIRCORHOHICHOHHHRHO' '(Lcom/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC;Ljava/lang/String;Lcom/lunarclient/dfu/serialization/Codec;Ljava/lang/Object;)V'
$ctor.method = '<init>'
At $ctor 33 'sipush' '^200$'
At $ctor 36 'putfield' 'OHRHCCIHCOOIOROOHIOOHRIIHHRIOI:I$'
$stamp = Method 'keybase' 'IOHORHROICOIIHOCIHCRCCIOHHIHRH' '(J)V'
At $stamp 2 'putfield' 'CHHHCHOCIOOORCRRIHHIHIRCOOHHOR:J$'
$down = Method 'keybase' 'isDown' '()Z'
At $down 1 'getfield' 'IOHRIORHHRCOHCOROCRCOIIOOOORRC:Z$'
$downSetter = Method 'keybase' 'HHHICCOCCOHIICCHRIHIOOOHHHROHH' '(Z)V'
At $downSetter 2 'putfield' 'IOHRIORHHRCOHCOROCRCOIIOOOORRC:Z$'
$physical = Method 'keysetting' 'isKeyDown' '()Z'
At $physical 14 'invokestatic' '\.OOHOHORRHICIRHROHCORROIIOIRICO:\(\)L'
At $physical 18 'invokeinterface' 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC:.*;\)Z$'
$pressRegistration = Method 'keybase' 'COCICIOHOOIIHHHIRCHORHIIHOHRIR' ('(Ljava/lang/Runnable;)L' + $base + ';')
At $pressRegistration 1 'getfield' 'OCHCHCHHRCIOCOIOOHOIRRIHHHRHII:Ljava/util/List;$'
At $pressRegistration 5 'invokeinterface' 'java/util/List.add:\(Ljava/lang/Object;\)Z$'
$releaseRegistration = Method 'keybase' 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC' ('(Lit/unimi/dsi/fastutil/booleans/BooleanConsumer;)L' + $base + ';')
At $releaseRegistration 1 'getfield' 'HICOCCCOIRIRICORCOOCIOCOIOOCRO:Ljava/util/List;$'
At $releaseRegistration 5 'invokeinterface' 'java/util/List.add:\(Ljava/lang/Object;\)Z$'
$pressList = Method 'keybase' 'IORORCHOHIIRCHIHIIOICICIIOCROO' '()Ljava/util/List;'
At $pressList 1 'getfield' 'OCHCHCHHRCIOCOIOOHOIRRIHHHRHII:Ljava/util/List;$'
$releaseList = Method 'keybase' 'RICHRRRCCCOCHOIORHICRORROCHOOI' '()Ljava/util/List;'
At $releaseList 1 'getfield' 'HICOCCCOIRIRICORCOOCIOCOIOOCRO:Ljava/util/List;$'
$freereg = Method 'freelook' 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC' $config
At $freereg 57 'invokedynamic' 'InvokeDynamic #5:run:'
At $freereg 62 'invokevirtual' '\.COCICIOHOOIIHHHIRCHORHIIHOHRIR:\(Ljava/lang/Runnable;\)L'
At $freereg 66 'invokedynamic' 'InvokeDynamic #6:accept:'
At $freereg 71 'invokevirtual' '\.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC:\(Lit/unimi/dsi/fastutil/booleans/BooleanConsumer;\)L'
Check 'freelook-bootstrap5-press-target' ($texts.freelook -match '#140 REF_invokeVirtual [^\r\n]*\.RIIIIOOIHRIROOICRROHCHCHOOOCRC:\(\)V') 'BootstrapMethods[5], method handle #140'
Check 'freelook-bootstrap6-release-target' ($texts.freelook -match '#139 REF_invokeVirtual [^\r\n]*\.IIHCHIIHCOIICRRCIOCOIRHHHHHRHR:\(Z\)V') 'BootstrapMethods[6], method handle #139'
$freepress = Method 'freelook' 'RIIIIOOIHRIROOICRROHCHCHOOOCRC' '()V'
At $freepress 1 'getfield' 'active:Z$'
At $freepress 4 'ifne' '^14$'
At $freepress 8 'invokevirtual' 'start:\(\)V$'
At $freepress 18 'lconst_0'
At $freepress 19 'invokevirtual' '\.IOHORHROICOIIHOCIHCRCCIOHHIHRH:\(J\)V$'
$freerelease = Method 'freelook' 'IIHCHIIHCOIICRRCIOCOIRHHHHHRHR' '(Z)V'
At $freerelease 1 'getfield' 'CIRCHROORICIOCOHIIIRHIHCORHHCC:L'
At $freerelease 10 'ifeq' '^18$'
At $freerelease 13 'iload_1'
At $freerelease 14 'ifeq' '^18$'
At $freerelease 17 'return'
At $freerelease 19 'invokevirtual' 'stop:\(\)V$'
$start = Method 'freelook' 'start' '()V'
At $start 3 'ifnonnull' '^7$'
At $start 24 'ifeq' '^28$'
At $start 30 'putfield' 'active:Z$'
At $start 43 'putfield' 'rotationYaw:F$'
At $start 56 'putfield' 'rotationPitch:F$'
At $start 74 'putfield' 'CIORCHRORCIHICRROHHOORORCHCROC:I$'
At $start 137 'invokeinterface' '\.bridge\$setThirdPersonView:\(I\)V$'
$stop = Method 'freelook' 'stop' '()V'
At $stop 10 'getfield' 'CIORCHRORCIHICRROHHOORORCHCROC:I$'
At $stop 13 'invokeinterface' '\.bridge\$setThirdPersonView:\(I\)V$'
At $stop 20 'putfield' 'active:Z$'
At $stop 33 'invokeinterface' '\.bridge\$setNeedsFullRenderChunkUpdate:\(Z\)V$'
At $stop 41 'invokevirtual' '\.stop:\(\)V$'
$snapreg = Method 'snaplook' 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC' $config
At $snapreg 59 'invokedynamic' 'InvokeDynamic #1:accept:'
At $snapreg 64 'invokevirtual' '\.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC:\(Lit/unimi/dsi/fastutil/booleans/BooleanConsumer;\)L'
At $snapreg 90 'invokedynamic' 'InvokeDynamic #3:accept:'
At $snapreg 95 'invokevirtual' '\.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC:\(Lit/unimi/dsi/fastutil/booleans/BooleanConsumer;\)L'
foreach ($releaseName in @('CCCIIRCCRROOHRROOHRICOCRRIIHOO', 'IIHCHIIHCOIICRRCIOCOIRHHHHHRHR')) {
    $release = Method 'snaplook' $releaseName '(Z)V'
    At $release 10 'ifne' '^67$'
    At $release 17 'invokevirtual' '\.isKeyDown:\(\)Z$'
    At $release 20 'ifne' '^67$'
    At $release 25 'putfield' 'active:Z$'
    At $release 41 'invokeinterface' '\.bridge\$setThirdPersonView:\(I\)V$'
    At $release 56 'invokeinterface' '\.bridge\$setNeedsFullRenderChunkUpdate:\(Z\)V$'
    At $release 64 'invokevirtual' '\.stop:\(\)V$'
    Check ('snaplook-ignores-boolean:' + $releaseName) (@($release.instructions | Where-Object { $_.opcode -match '^iload' }).Count -eq 0) 'No iload instruction; slot 1 is never read.'
}
Check 'snaplook-bootstrap1-third-release-target' ($texts.snaplook -match '#93 REF_invokeVirtual [^\r\n]*\.CCCIIRCCRROOHRROOHRICOCRRIIHOO:\(Z\)V') 'BootstrapMethods[1], method handle #93'
Check 'snaplook-bootstrap3-forward-release-target' ($texts.snaplook -match '#94 REF_invokeVirtual [^\r\n]*\.IIHCHIIHCOIICRRCIOCOIRHHHHHRHR:\(Z\)V') 'BootstrapMethods[3], method handle #94'
$summary = [ordered]@{ schema_version = 1; status = 'PASS'; run_id = $RunId; static_only = $true; target_executed = $false; frozen_inputs = $frozen.Count; repeated_disassemblies = $commands.Count; verified_methods = $inventory.Count; checks = $checks.Count; failed = @($checks | Where-Object { -not $_.pass }).Count }
Write-Json 'checks.json' $checks.ToArray()
Write-Json 'verified-method-inventory.json' $inventory.ToArray()
Write-Json 'commands.json' $commands.ToArray()
Write-Json 'summary.json' $summary
$summary | ConvertTo-Json
