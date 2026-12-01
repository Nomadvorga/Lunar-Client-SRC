$ErrorActionPreference = 'Stop'
$started = [DateTimeOffset]::UtcNow.ToString('o')
$root = 'D:/projects/Lunar-client-crack'
$attempt = Join-Path $root 'decompiled/agent45-wave2/21-titles-flow/attempt-02'
$evidence = Join-Path $attempt 'evidence'
$classes = @(Get-Content -LiteralPath (Join-Path $evidence 'class-inputs.json') -Raw | ConvertFrom-Json)
$eventPrefix = 'com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
$context = 'com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CRIHCRIRROOHHOHCCHOCIICHHIRRHR/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR'
$paintDescriptor = "(L$eventPrefix/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;FFZ)V"
$renderEventDescriptor = "(L$eventPrefix/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;)V"
$switchDescriptor = "(L$eventPrefix/CRIHCRIRROOHHOHCCHOCIICHHIRRHR/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;)V"
$witnesses = [System.Collections.Generic.List[object]]::new()
function Check-Method([string]$id, [string]$label, [string]$name, [string]$descriptor, $expectations) {
    if ($expectations.Count -gt 0 -and $expectations[0] -isnot [array]) { $expectations = ,$expectations }
    $class = @($classes | Where-Object { $_.label -eq $label })[0]
    if ($null -eq $class) { throw "Missing class $label" }
    $lines = @(Get-Content -LiteralPath (Join-Path $attempt $class.disassembly))
    $matches = [System.Collections.Generic.List[int]]::new()
    for ($i = 1; $i -lt $lines.Count; $i++) {
        if ($lines[$i].Trim() -ne "descriptor: $descriptor") { continue }
        $header = $lines[$i - 1]
        if (($name -eq '<clinit>' -and $header.Trim() -eq 'static {};') -or $header.Contains(" $name(")) { $matches.Add($i - 1) }
    }
    if ($matches.Count -ne 1) { throw "Expected one exact method: $label $name $descriptor; found $($matches.Count)" }
    $start = $matches[0]
    $end = $lines.Count
    for ($j = $start + 1; $j -lt $lines.Count; $j++) { if ($lines[$j] -match '^  \S') { $end = $j; break } }
    $methodLines = $lines[$start..($end - 1)]
    $checks = [System.Collections.Generic.List[object]]::new()
    foreach ($expectation in $expectations) {
        $pc = $expectation[0]
        $opcode = $expectation[1]
        $operand = $expectation[2]
        $instruction = @($methodLines | Where-Object { $_ -match "^\s+${pc}:\s+" })
        if ($instruction.Count -ne 1 -or $instruction[0] -notmatch "^\s+${pc}:\s+(\S+)\s*(.*)$") { throw "Missing exact PC: $id $pc" }
        $actualOpcode = $Matches[1]
        $actualOperand = $Matches[2]
        if ($actualOpcode -ne $opcode -or -not $actualOperand.Contains($operand)) { throw "Operand mismatch: $id PC $pc" }
        $checks.Add([ordered]@{ pc = [int]$pc; opcode = $actualOpcode; operand = $actualOperand; checked = $true })
    }
    $witnesses.Add([ordered]@{ id = $id; owner = $class.owner; method = $name; descriptor = $descriptor; evidence = $class.disassembly; evidenceLineStart = $start + 1; evidenceLineEnd = $end; checks = @($checks); confidence = 'HIGH_STATIC_ONLY' })
}
Check-Method 'W01' 'titles-module' 'OIOOIROOHRRCIOHORCRRCCHRHROORI' '()V' @(
    @(67, 'invokestatic', 'net/kyori/adventure/util/Ticks.duration:(J)Ljava/time/Duration;'),
    @(70, 'ldc2_w', 'long 30l'), @(73, 'invokestatic', 'Ticks.duration:'), @(77, 'invokestatic', 'Ticks.duration:'),
    @(80, 'invokestatic', 'Title$Times.times:(Ljava/time/Duration;Ljava/time/Duration;Ljava/time/Duration;)Lnet/kyori/adventure/title/Title$Times;'),
    @(86, 'putfield', 'CHHCOHHIORCHIIIRHOIHRIIOIIIOII:Lnet/kyori/adventure/title/Title;'))
Check-Method 'W02' 'titles-hud' 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC' $paintDescriptor @(
    @(56, 'ifeq', '69'), @(63, 'getfield', 'CHHCOHHIORCHIIIRHOIHRIIOIIIOII:Lnet/kyori/adventure/title/Title;'),
    @(81, 'invokeinterface', 'bridge$getTitle:()Lnet/kyori/adventure/title/Title;'), @(96, 'ifeq', '104'),
    @(99, 'bipush', '30'), @(116, 'invokeinterface', 'bridge$titlesTimer:()I'), @(136, 'invokevirtual', 'Lnet/kyori/adventure/title/Title;IFFZ)V'))
Check-Method 'W03' 'titles-hud' 'CCHCCRIHHCROOCROOIHHOOORCOOHIO' '(Z)Z' @(
    @(9, 'ifeq', '46'), @(34, 'getfield', 'CHHCOHHIORCHIIIRHOIHRIIOIIIOII:Lnet/kyori/adventure/title/Title;'),
    @(58, 'invokeinterface', 'bridge$getTitle:()Lnet/kyori/adventure/title/Title;'), @(82, 'invokeinterface', 'bridge$titlesTimer:()I'), @(89, 'ifle', '96'))
Check-Method 'W04' 'titles-renderer' 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC' "(L$context;Lnet/kyori/adventure/title/Title;IFFFFZZZ)V" @(
    @(35, 'ifne', '161'), @(59, 'ldiv', ''), @(76, 'ldiv', ''), @(93, 'ldiv', ''),
    @(103, 'if_icmple', '132'), @(135, 'if_icmpgt', '150'), @(156, 'invokestatic', 'clamp:(III)I'),
    @(165, 'if_icmple', '697'), @(225, 'ifne', '251'), @(231, 'invokeinterface', 'bridge$getTitle:()Lnet/kyori/adventure/title/Title;'),
    @(239, 'ifeq', '251'), @(244, 'invokeinterface', 'bridge$getTitleScale:()F'))
Check-Method 'W05' 'apollo-title-adapter' 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC' '(Lcom/lunarclient/apollo/title/v1/DisplayTitleMessage;)V' @(
    @(14, 'ifnonnull', '18'), @(30, 'if_acmpne', '37'), @(37, 'aconst_null', ''), @(42, 'if_acmpne', '49'), @(49, 'aconst_null', ''),
    @(54, 'invokestatic', 'NetworkTypes.fromProtobuf:(Lcom/google/protobuf/Duration;)Ljava/time/Duration;'),
    @(61, 'invokestatic', 'NetworkTypes.fromProtobuf:'), @(68, 'invokestatic', 'NetworkTypes.fromProtobuf:'),
    @(71, 'invokestatic', 'Title$Times.times:'), @(75, 'invokevirtual', 'getScale:()F'),
    @(79, 'invokevirtual', 'getInterpolationScale:()F'), @(83, 'invokevirtual', 'getInterpolationRate:()F'),
    @(86, 'invokeinterface', 'bridge$displayTitle:(Lnet/kyori/adventure/text/Component;Lnet/kyori/adventure/text/Component;Lnet/kyori/adventure/title/Title$Times;FFF)V'),
    @(95, 'if_acmpne', '113'), @(104, 'invokedynamic', 'get:(Lnet/kyori/adventure/text/Component;)Ljava/util/function/Supplier;'),
    @(109, 'invokevirtual', 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC:(Ljava/lang/Class;Ljava/util/function/Supplier;)'))
Check-Method 'W06' 'apollo-title-adapter' 'RIOORIHRCOCCOHHHCOHCHCORICIIHR' '()V' @(@(8, 'invokeinterface', 'bridge$clearTitle:()V'))
Check-Method 'W07' 'apollo-title-adapter' 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC' '(Lcom/lunarclient/apollo/title/v1/ResetTitlesMessage;)V' @(@(1, 'invokevirtual', 'RIOORIHRCOCCOHHHCOHCHCORICIIHR:()V'))
Check-Method 'W08' 'apollo-title-adapter' 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC' $switchDescriptor @(
    @(7, 'invokeinterface', 'Options.get:(Lcom/lunarclient/apollo/option/Option;)Ljava/lang/Object;'), @(18, 'ifeq', '25'), @(22, 'invokevirtual', 'RIOORIHRCOCCOHHHCOHCHCORICIIHR:()V'))
Check-Method 'W09' 'title-module-options' '<clinit>' '()V' @(
    @(37, 'iconst_0', ''), @(38, 'invokestatic', 'java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;'),
    @(41, 'invokevirtual', 'defaultValue:(Ljava/lang/Object;)'), @(56, 'putstatic', 'CLEAR_TITLE_ON_SERVER_SWITCH:'))
Check-Method 'W10' 'network-types' 'fromProtobuf' '(Lcom/google/protobuf/Duration;)Ljava/time/Duration;' @(
    @(1, 'invokevirtual', 'Duration.getSeconds:()J'), @(4, 'invokestatic', 'java/time/Duration.ofSeconds:(J)Ljava/time/Duration;'),
    @(8, 'invokevirtual', 'Duration.getNanos:()I'), @(11, 'invokevirtual', 'java/time/Duration.withNanos:(I)Ljava/time/Duration;'))
Check-Method 'W11' 'adventure-ticks' 'duration' '(J)Ljava/time/Duration;' @(@(1, 'ldc2_w', 'long 50l'), @(4, 'lmul', ''), @(5, 'invokestatic', 'java/time/Duration.ofMillis:(J)Ljava/time/Duration;'))
Check-Method 'W12' 'auto-text-actions' 'OOOIOHCCCRHHIIRHHIORRIOIRORICO' $renderEventDescriptor @(
    @(192, 'if_icmple', '323'), @(204, 'invokeinterface', 'bridge$clearTitle:()V'), @(307, 'invokeinterface', 'bridge$drawString:'))
Check-Method 'W13' 'titles-module' 'HIHIOORROORIICRIHCRIIHRRHIRHOR' '(Z)V' @(@(1, 'ifeq', '8'), @(5, 'invokevirtual', 'OIOOIROOHRRCIOHORCRRCCHRHROORI:()V'))
$declarations = @(Import-Csv -LiteralPath (Join-Path $evidence 'bridge-method-declarations.csv'))
$references = @(Import-Csv -LiteralPath (Join-Path $evidence 'bridge-and-preview-references.csv'))
$bridgeClass = @($classes | Where-Object { $_.label -eq 'gui-bridge' })[0].owner
$moduleClass = @($classes | Where-Object { $_.label -eq 'titles-module' })[0].owner
$bridgeDeclarations = @($declarations | Where-Object { $_.class -eq $bridgeClass })
$bridgeReferences = @($references | Where-Object { $_.target_owner -eq $bridgeClass })
$previewReferences = @($references | Where-Object { $_.target_owner -eq $moduleClass -and $_.target_name -eq 'CHHCOHHIORCHIIIRHOIHRIIOIIIOII' })
if ($bridgeDeclarations.Count -ne 6 -or @($bridgeDeclarations | Where-Object { $_.has_code -ne 'false' }).Count -ne 0) { throw 'Unexpected bridge code declaration' }
if (@($bridgeReferences | Where-Object { $_.target_name -eq 'bridge$interpolateTitle' }).Count -ne 0) { throw 'Unexpected interpolation reference' }
$autoText = Get-Content -LiteralPath (Join-Path $evidence 'auto-text-actions.javap.txt') -Raw
if ($autoText.Contains('/HIICRROROOHOHROORCHHCIIRRCIORC/')) { throw 'Unexpected direct TITLES owner reference in Auto Text capture' }
$summary = [ordered]@{ verifiedMethods = $witnesses.Count; verifiedPcOperands = ($witnesses | ForEach-Object { $_.checks.Count } | Measure-Object -Sum).Sum; bridgeDeclarations = $bridgeDeclarations.Count; bridgeDeclarationsWithCode = @($bridgeDeclarations | Where-Object { $_.has_code -eq 'true' }).Count; exactBridgeReferenceRows = $bridgeReferences.Count; exactPreviewFieldReferenceRows = $previewReferences.Count; exactPreviewFieldWrites = @($previewReferences | Where-Object { $_.kind -eq 'field_write' }).Count; interpolateTitleReferenceRows = 0; autoTextDirectTitlesOwnerReference = $false; staticOnly = $true }
[ordered]@{ methods = @($witnesses); indexCorroboration = $summary; limitation = 'Text/operand checks against original-JAR javap captures. No target class loading, bytecode semantic verifier, runtime delivery or dynamic dispatch proof.' } | ConvertTo-Json -Depth 15 | Set-Content -LiteralPath (Join-Path $evidence 'method-witnesses.json') -Encoding utf8
[ordered]@{ command = "& './decompiled/agent45-wave2/21-titles-flow/attempt-02/verify-findings.ps1'"; workdir = $root; scriptSha256 = (Get-FileHash -LiteralPath $PSCommandPath -Algorithm SHA256).Hash.ToLowerInvariant(); startedUtc = $started; endedUtc = [DateTimeOffset]::UtcNow.ToString('o'); completed = $true; checksPassed = $true; result = $summary } | ConvertTo-Json -Depth 10 | Set-Content -LiteralPath (Join-Path $evidence 'findings-verification-receipt.json') -Encoding utf8
$summary | ConvertTo-Json -Depth 8
