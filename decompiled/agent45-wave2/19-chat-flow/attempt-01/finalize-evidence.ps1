$ErrorActionPreference = 'Stop'
$root = 'D:/projects/Lunar-client-crack'
$relative = 'decompiled/agent45-wave2/19-chat-flow/attempt-01'
$out = Join-Path $root $relative
$inputMetadata = Get-Content -LiteralPath (Join-Path $out 'evidence/inputs.json') -Raw | ConvertFrom-Json
$sourceMetadata = @(Get-Content -LiteralPath (Join-Path $out 'evidence/sources.json') -Raw | ConvertFrom-Json)
$commands = @(Get-Content -LiteralPath (Join-Path $out 'evidence/commands.json') -Raw | ConvertFrom-Json)
$nativePackage = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/'
$chatPackage = $nativePackage+'ICOIIRIRRICCHHCCHRIHCHIROCOOHO/'
$P = $chatPackage+'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
$F = $chatPackage+'ICOIIRIRRICCHHCCHRIHCHIROCOOHO'
$E = 'com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC'
$I = $E+'$OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'
$T = 'com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO'
$NC = 'com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC'
$N = $nativePackage+'CROHIIIHCIROOIIIRHORHOIIHOICHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'
$NO = $nativePackage+'CROHIIIHCIROOIIIRHORHOIIHOICHO/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC'
$component = 'Lnet/kyori/adventure/text/Component;'
$incomingDescriptor = '(L'+$I+';)V'
$filterDescriptor = '(L'+$E+';)Z'
$transformDescriptor = '('+$component+'L'+$E+';)'+$component
$checks = [System.Collections.Generic.List[object]]::new()

function Read-Method($file, $member, $descriptor) {
    $lines = [IO.File]::ReadAllLines((Join-Path $out ('evidence/'+$file)))
    $found = [System.Collections.Generic.List[object]]::new()
    for ($i=0; $i -lt $lines.Count; $i++) {
        if ($lines[$i] -notmatch '^  (?:\S.*\(|static \{)') { continue }
        $header = $lines[$i]
        $start=$i
        $end=$lines.Count-1
        for ($j=$i+1; $j -lt $lines.Count; $j++) { if ($lines[$j] -match '^  (?:\S.*\(|static \{)') { $end=$j-1; break } }
        $matchesName = if ($member -eq '<clinit>') { $header -match '^  static \{' } else { $header -match ('(?:\.| )'+[regex]::Escape($member)+'\(') }
        if (-not $matchesName) { continue }
        $text = $lines[$start..$end] -join "`n"
        if ($text.Contains('    descriptor: '+$descriptor+"`n")) { $found.Add(@{header=$header; text=$text; line=$start+1}) }
    }
    if ($found.Count -ne 1) { throw ('Expected one method '+$file+' '+$member+' '+$descriptor+'; found '+$found.Count) }
    return $found[0]
}

function Assert-Instruction($file, $member, $descriptor, $pc, $expected) {
    $method = Read-Method $file $member $descriptor
    $pattern = '(?m)^\s+'+$pc+':\s+[^\r\n]*'+[regex]::Escape($expected)+'[^\r\n]*$'
    if ($method.text -notmatch $pattern) { throw ('Missing instruction '+$file+' '+$member+' PC '+$pc+' '+$expected) }
    $checks.Add(@{kind='original_javap_instruction'; file=('evidence/'+$file); member=$member; descriptor=$descriptor; pc=$pc; expected=$expected; status='PASS'})
}

if ($inputMetadata.jar_sha256 -ne '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441') { throw 'Unexpected original JAR hash' }
if ($inputMetadata.classes.Count -ne 12) { throw 'Expected 12 original classes' }
foreach ($entry in $inputMetadata.classes) {
    if ($entry.original_class_sha256 -notmatch '^[a-f0-9]{64}$' -or $entry.source_sha256 -notmatch '^[a-f0-9]{64}$') { throw 'Missing class/source hash' }
    if (-not (Test-Path -LiteralPath (Join-Path $out $entry.evidence))) { throw 'Missing class evidence' }
}
foreach ($source in $sourceMetadata) {
    $actual = (Get-FileHash -LiteralPath (Join-Path $root $source.path) -Algorithm SHA256).Hash.ToLowerInvariant()
    if ($actual -ne $source.sha256) { throw ('Source changed during review: '+$source.path) }
    if ($source.ranges) {
        $text = Get-Content -LiteralPath (Join-Path $out $source.evidence) -Raw
        foreach ($bounds in $source.ranges) {
            if ($bounds.Count -ne 2 -or $text -notmatch ('(?m)^'+$bounds[0]+': ') -or $text -notmatch ('(?m)^'+$bounds[1]+': ')) { throw ('Invalid/empty source excerpt: '+$source.path) }
        }
    }
}
if (@($commands | Where-Object { $_.exit_code -ne 0 }).Count -ne 0) { throw 'Unsuccessful final javap command' }

$main='ICOIIRIRRICCHHCCHRIHCHIROCOOHO'
$filter='OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'
$inner='CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
$ping='HRIIORRRCCIIHRRIOHOHHIHROCIOHI'
Assert-Instruction 'native-chat.javap.txt' $inner '()V' 900 ('class '+$I)
Assert-Instruction 'native-chat.javap.txt' $inner '()V' 903 'InvokeDynamic #2:accept:'
Assert-Instruction 'native-chat.javap.txt' $inner '()V' 908 'handle:(Ljava/lang/Class;Ljava/util/function/Consumer;)V'
Assert-Instruction 'native-chat.javap.txt' $main $incomingDescriptor 24 'CCRRROIROCHOHCCCHCIIICHRICCCRC:()Ljava/lang/String;'
Assert-Instruction 'native-chat.javap.txt' $main $incomingDescriptor 75 ($F+'.'+$filter+':'+$filterDescriptor)
Assert-Instruction 'native-chat.javap.txt' $main $incomingDescriptor 78 'ifeq          82'
Assert-Instruction 'native-chat.javap.txt' $main $incomingDescriptor 81 'return'
Assert-Instruction 'native-chat.javap.txt' $main $incomingDescriptor 97 'setCancelled:(Z)V'
Assert-Instruction 'native-chat.javap.txt' $main $incomingDescriptor 120 ($ping+':'+$incomingDescriptor)
Assert-Instruction 'native-chat.javap.txt' $main $incomingDescriptor 138 ($inner+':(L'+$E+';)V')
Assert-Instruction 'native-chat.javap.txt' $main $incomingDescriptor 159 'OOOIOHCCCRHHIIRHHIORRIOIRORICO:'
Assert-Instruction 'native-filter.javap.txt' $filter $filterDescriptor 291 ('HICRCRHCRIICORHHIRICCRCOOCOOOH:()'+$component)
Assert-Instruction 'native-filter.javap.txt' $filter $filterDescriptor 295 ($inner+':'+$transformDescriptor)
Assert-Instruction 'native-filter.javap.txt' $filter $filterDescriptor 308 ('ICOIIRIRRICCHHCCHRIHCHIROCOOHO:('+$component+')V')
Assert-Instruction 'native-filter.javap.txt' $filter $filterDescriptor 312 'IROHCCCORIIRICOCIHHROIOCRRRHOO:()Z'
Assert-Instruction 'native-filter.javap.txt' $filter $filterDescriptor 319 'OCICCHCHRHRIORHCOHCCORHOHRRHIH:'
Assert-Instruction 'native-filter.javap.txt' $filter $filterDescriptor 333 'setCancelled:(Z)V'
Assert-Instruction 'native-filter.javap.txt' $filter $filterDescriptor 336 'iconst_1'
Assert-Instruction 'native-filter.javap.txt' $filter $filterDescriptor 337 'ireturn'
Assert-Instruction 'native-filter.javap.txt' $filter $filterDescriptor 338 'iconst_0'
Assert-Instruction 'native-filter.javap.txt' $inner $transformDescriptor 47 'ComponentTransformer.transform:'
Assert-Instruction 'native-filter.javap.txt' $inner $transformDescriptor 56 'java/lang/Object.equals:'
Assert-Instruction 'native-filter.javap.txt' $inner $transformDescriptor 66 'ORIHRCOHCICICRHCIOHIIROOHRHOII:Z'
Assert-Instruction 'native-filter.javap.txt' $inner $transformDescriptor 70 'areturn'
Assert-Instruction 'native-text-event.javap.txt' 'ICOIIRIRRICCHHCCHRIHCHIROCOOHO' ('('+$component+')V') 7 'COORIHORRHCCIHHIIOORRIHRHOORRH:'
Assert-Instruction 'native-text-event.javap.txt' 'ICOIIRIRRICCHHCCHRIHCHIROCOOHO' ('('+$component+')V') 20 'RHRCOHHCRIHCOCOOCROIHOIOCOOORC:'
Assert-Instruction 'native-cancellation.javap.txt' 'setCancelled' '(Z)V' 2 'putfield'
Assert-Instruction 'native-chat.javap.txt' $ping $incomingDescriptor 38 ('HICRCRHCRIICORHHIRICCRCOOCOOOH:()'+$component)
Assert-Instruction 'native-chat.javap.txt' $ping $incomingDescriptor 50 'bridge$getName:()Ljava/lang/String;'
Assert-Instruction 'native-chat.javap.txt' $ping $incomingDescriptor 62 'CICIICHRIOIIOOIORHICORCRORCRRI:()Ljava/lang/String;'
Assert-Instruction 'native-chat.javap.txt' $ping $incomingDescriptor 66 ('doesComponentContainWord:('+$component+'[Ljava/lang/String;)Z')
Assert-Instruction 'native-chat.javap.txt' $ping $incomingDescriptor 74 ('HICRCRHCRIICORHHIRICCRCOOCOOOH:()'+$component)
Assert-Instruction 'native-chat.javap.txt' $ping $incomingDescriptor 102 ('doesComponentContain:('+$component+'[Ljava/lang/String;)Z')
Assert-Instruction 'native-chat.javap.txt' $ping $incomingDescriptor 139 ('doesComponentContain:('+$component+'[Ljava/lang/String;)Z')
Assert-Instruction 'native-chat.javap.txt' $ping $incomingDescriptor 157 'bridge$playSound:'
Assert-Instruction 'nickname-tracker.javap.txt' 'OOCOIOIHCHOOHHROIHHRIRHIOCCOHO' ('(L'+$NO+';)V') 25 'CIOCOOORORRIOOORRROCHHCCOIRCCO:Ljava/lang/String;'
Assert-Instruction 'text-match-helpers.javap.txt' 'doesComponentContainWord' ('('+$component+'[Ljava/lang/String;)Z') 30 'java/util/regex/Pattern.quote:'
Assert-Instruction 'text-match-helpers.javap.txt' 'doesComponentContainWord' ('('+$component+'[Ljava/lang/String;)Z') 33 'InvokeDynamic #0:makeConcatWithConstants:'
Assert-Instruction 'text-match-helpers.javap.txt' 'doesComponentContainWord' ('('+$component+'[Ljava/lang/String;)Z') 38 'ComponentMatcher.regex:'

$defaults = @(
    @{key='chatPingSound'; value=$true; field='IOOOHRCOIIRROOHORIOCROCROCCHCR'; value_pc=378; setting_constructor_pc=382; field_store_pc=385; instruction='iconst_1'},
    @{key='chatPingExactMatch'; value=$false; field='RRRHOCCIHRRRCIRHHCHICIIOIHROOC'; value_pc=395; setting_constructor_pc=399; field_store_pc=402; instruction='iconst_0'},
    @{key='profanity'; value='OFF'; field='HOOIIOHRIRIOOOCICICRCHOCCHIOOI'; value_pc=318; setting_constructor_pc=321; field_store_pc=324; instruction='.OFF:'},
    @{key='stopProfaneMessages'; value=$false; field='RRIHRROIRCRIRRICOCIIIORICOHCIR'; value_pc=334; setting_constructor_pc=338; field_store_pc=341; instruction='iconst_0'},
    @{key='disableChat'; value=$false; field='IOOOIHIICOCHRCCIIHIIRIHOHRCHII'; value_pc=183; setting_constructor_pc=187; field_store_pc=190; instruction='iconst_0'},
    @{key='chatTimestamps'; value=$false; field='IIHCCHIIOIRHOCCIIHOIOHOHCRHCRR'; value_pc=456; setting_constructor_pc=460; field_store_pc=463; instruction='iconst_0'},
    @{key='stackMessages'; value=$false; field='CCRORIIOIRCROICOHIHIIHIORRCOIC'; value_pc=29; setting_constructor_pc=33; field_store_pc=36; instruction='iconst_0'}
)
foreach ($default in $defaults) {
    Assert-Instruction 'native-chat.javap.txt' $inner '()V' $default.value_pc $default.instruction
    Assert-Instruction 'native-chat.javap.txt' $inner '()V' $default.setting_constructor_pc 'invokespecial'
    Assert-Instruction 'native-chat.javap.txt' $inner '()V' $default.field_store_pc $default.field
}
$nativeBootstrap = Get-Content -LiteralPath (Join-Path $out 'evidence/native-chat.bootstrap.txt') -Raw
$helperBootstrap = Get-Content -LiteralPath (Join-Path $out 'evidence/text-match-helpers.bootstrap.txt') -Raw
if (-not $nativeBootstrap.Contains('REF_invokeVirtual '+$P+'.'+$main+':'+$incomingDescriptor)) { throw 'Wrong native bootstrap target' }
if (-not $helperBootstrap.Contains('(^|\\W)\u0001(\\W|$)')) { throw 'Wrong quoted word-regex bootstrap recipe' }
$checks.Add(@{kind='bootstrap_targets_and_recipe'; files=@('evidence/native-chat.bootstrap.txt','evidence/text-match-helpers.bootstrap.txt'); status='PASS'})
$nativeCsv='fabric-mod/docs/generated/native-module-traces.csv'
$nativeCsvLines=[IO.File]::ReadAllLines((Join-Path $root $nativeCsv))
if (-not $nativeCsvLines[9].Contains('"chat"')) { throw 'Unexpected native trace row' }
@('# input: '+$nativeCsv; '# input SHA-256: '+(Get-FileHash -LiteralPath (Join-Path $root $nativeCsv) -Algorithm SHA256).Hash.ToLowerInvariant(); '1: '+$nativeCsvLines[0]; '10: '+$nativeCsvLines[9]) | Set-Content -Encoding utf8 (Join-Path $out 'evidence/existing-native-chat-row.txt')

$methodRecords=@(
    @{id='constructor'; owner=$P; member='<init>'; descriptor='()V'; relevant_pcs=@(900,902,903,908); evidence='evidence/native-chat.javap.txt'},
    @{id='callback'; owner=$P; member=$main; descriptor=$incomingDescriptor; relevant_pcs=@(24,67,71,74,75,78,81,97,100,120,138,159); evidence='evidence/native-chat.javap.txt'},
    @{id='filter'; owner=$F; member=$filter; descriptor=$filterDescriptor; relevant_pcs=@(286,291,294,295,308,312,319,333,336,337,338,339); evidence='evidence/native-filter.javap.txt'},
    @{id='transform'; owner=$F; member=$inner; descriptor=$transformDescriptor; relevant_pcs=@(7,8,47,56,63,66,70); evidence='evidence/native-filter.javap.txt'},
    @{id='event_setter'; owner=$E; member='ICOIIRIRRICCHHCCHRIHCHIROCOOHO'; descriptor=('('+$component+')V'); relevant_pcs=@(2,7,20,23); evidence='evidence/native-text-event.javap.txt'},
    @{id='event_current_component'; owner=$E; member='HICRCRHCRIICORHHIRICCRCOOCOOOH'; descriptor=('()'+$component); relevant_pcs=@(1,4); evidence='evidence/native-text-event.javap.txt'},
    @{id='event_original_plaintext'; owner=$E; member='CCRRROIROCHOHCCCHCIIICHRICCCRC'; descriptor='()Ljava/lang/String;'; relevant_pcs=@(1,4); evidence='evidence/native-text-event.javap.txt'},
    @{id='cancellation'; owner=$NC; member='setCancelled'; descriptor='(Z)V'; relevant_pcs=@(2,5); evidence='evidence/native-cancellation.javap.txt'},
    @{id='ping'; owner=$P; member=$ping; descriptor=$incomingDescriptor; relevant_pcs=@(25,34,38,50,55,59,62,65,66,74,86,91,95,98,101,102,111,120,126,131,136,139,142,157); evidence='evidence/native-chat.javap.txt'},
    @{id='literal_helper'; owner=$T; member='doesComponentContain'; descriptor=('('+$component+'[Ljava/lang/String;)Z'); relevant_pcs=@(22,27,38,42,51,59); evidence='evidence/text-match-helpers.javap.txt'},
    @{id='word_helper'; owner=$T; member='doesComponentContainWord'; descriptor=('('+$component+'[Ljava/lang/String;)Z'); relevant_pcs=@(22,30,33,38,42,51,59); evidence='evidence/text-match-helpers.javap.txt'},
    @{id='nickname'; owner=$N; member='CICIICHRIOIIOOIORHICORCRORCRRI'; descriptor='()Ljava/lang/String;'; relevant_pcs=@(1,4); evidence='evidence/nickname-tracker.javap.txt'},
    @{id='apollo_display'; owner='com/lunarclient/apollo/module/chat/ChatModuleImpl'; member='displayLiveChatMessage'; descriptor=('(Lcom/lunarclient/apollo/recipients/Recipients;'+$component+'I)V'); relevant_pcs=@(32,35,39,42,50,55); evidence='evidence/apollo-chat-network.javap.txt'}
)
foreach ($record in $methodRecords) {
    $methodFile = Split-Path -Leaf $record.evidence
    $lookupMember = if ($record.member -eq '<init>') { $record.owner.Split('/')[-1] } else { $record.member }
    $method = Read-Method $methodFile $lookupMember $record.descriptor
    $ownerLine = '# owner: '+$record.owner
    if (-not ([IO.File]::ReadAllLines((Join-Path $out $record.evidence)) -contains $ownerLine)) { throw ('Method record owner mismatch: '+$record.id) }
    foreach ($pc in $record.relevant_pcs) {
        if ($method.text -notmatch ('(?m)^\s+'+$pc+':\s+')) { throw ('Method record references absent PC '+$pc+': '+$record.id) }
    }
    $checks.Add(@{kind='method_record_pc_inventory'; id=$record.id; file=$record.evidence; owner=$record.owner; member=$record.member; descriptor=$record.descriptor; relevant_pcs=$record.relevant_pcs; status='PASS'})
}
$checkResult=[ordered]@{schema='task19-static-evidence-checks-v1'; status='PASS'; checked_instructions=@($checks | Where-Object { $_.kind -eq 'original_javap_instruction' }).Count; total_checks=$checks.Count; original_classes=$inputMetadata.classes.Count; rehashed_source_inputs=$sourceMetadata.Count; runtime_tests_performed=$false; checks=$checks.ToArray()}
$checkResult | ConvertTo-Json -Depth 12 | Set-Content -Encoding utf8 (Join-Path $out 'evidence/checks.json')
$result=[ordered]@{
    schema='task19-native-chat-flow-v1'
    task=19
    date='2026-12-01'
    attempt='attempt-01'
    status='NEW_STATIC_BOUNDARY_PROVEN'
    new_proof_obtained=$true
    resolved_boundaries_count=1
    confidence='HIGH_FOR_ORIGINAL_CODE_OPERANDS_AND_LOCAL_FLOW'
    summary='Native CHAT filter receives and mutates the callback event; true return cancels/exits before ping; otherwise ping tests the current transformed Component with player-name and cached-nickname operands.'
    owned_directory=$relative
    original_jar_sha256=$inputMetadata.jar_sha256
    classes=$inputMetadata.classes
    source_inputs=$sourceMetadata
    methods=$methodRecords
    bootstrap=@(
        @{owner=$P; method='<init>'; descriptor='()V'; pc=903; constant_pool_index=411; bootstrap_index=2; erased_sam='(Ljava/lang/Object;)V'; capture_descriptor=('(L'+$P+';)Ljava/util/function/Consumer;'); implementation_owner=$P; implementation_member=$main; implementation_descriptor=$incomingDescriptor; handle_kind='REF_invokeVirtual'; instantiated_sam=$incomingDescriptor; evidence='evidence/native-chat.bootstrap.txt'; already_in_existing_index=$true},
        @{owner=$T; method='doesComponentContainWord'; descriptor=('('+$component+'[Ljava/lang/String;)Z'); pc=33; constant_pool_index=126; bootstrap_index=0; bootstrap_owner='java/lang/invoke/StringConcatFactory'; bootstrap_member='makeConcatWithConstants'; recipe=('(^|\W)'+[char]1+'(\W|$)'); evidence='evidence/text-match-helpers.bootstrap.txt'; newly_followed_for_this_flow=$true}
    )
    resolved_boundary=@{
        id='native-chat-post-transform-cancel-ping'
        caller_method='callback'
        call_pc=75
        receiver_origin='P.CIRCCOCOOORHIHORCHCRRHCOOHRHOH, constructed by P.<init>()V PCs 841-849'
        argument_origin='callback local 1, unchanged event reference; upcast I to E'
        callee_method='filter'
        inner_call_pc=295
        inner_arguments=@('event current Component from E.HICRCRHCRIICORHHIRICCRCOOCOOOH() at PC 291','same E reference from local 1 at PC 294')
        changed_return='Inner transform returns final Component only if structurally unequal; sets event ORIHRCOHCICICRHCIOHIIROOHRHOII=true at PC 66; outer filter applies Component using event setter at PC 308.'
        cancellation_predicate='event.IROHCCCORIIRICOCIHHROIOCRRRHOO() && effective stopProfaneMessages'
        cancellation_pcs=@(312,319,322,325,333,336,337)
        caller_consumption='ifeq 82 at PC 78; true falls through to return at PC 81'
        continuation_order=@('disableChat cancellation','ping at PC 120 if !B && chatPingSound','timestamp at PC 138 if configured','stack at PC 159 if configured')
        ping_operand_component='Current mutable event Component at ping PCs 38/74, not original component/plain snapshots'
        ping_name_array=@(@{index=0; producer='player bridge$getName()'; store_pcs=@(55,91)},@{index=1; producer=($NO+'.RHRIOOCROOHCRCOHCROROOCOIIIHOI() -> '+$N+'.CICIICHRIOIIOOIORHICORCRORCRRI()'); store_pcs=@(65,101)})
        bypass='Local 3 B is another native owner isEnabled() && RCHHROCCOHOHOCCIOCRRORRORIRHIH(); skips this filter and ping. Wider predicate meaning unexpanded.'
        preexisting_filter_flag_caveat='Public flag can be set before this filter invocation; setter does not clear it.'
    }
    defaults=@($defaults | ForEach-Object { @{key=$_.key; construction_time_value=$_.value; native_owner=$P; native_field=$_.field; constructor_descriptor='()V'; value_pc=$_.value_pc; setting_constructor_pc=$_.setting_constructor_pc; field_store_pc=$_.field_store_pc; effective_loaded_value_proven=$false} })
    domain_separation=@{native='Local E/I Component transformation, cancellation, ping and sound bridge'; apollo='ChatModuleImpl builds protobuf live-chat messages from Recipients/Component/message ID and sends via AbstractApolloPlayer.sendPacket'; apollo_to_native_wiring_proven=$false; evidence=@('evidence/apollo-chat-network.javap.txt','evidence/apollo-chat-network.bootstrap.txt'); schema_only_used_for_comparison=$true}
    validation=@{status='PASS'; evidence='evidence/checks.json'; static_instruction_checks=$checkResult.checked_instructions; total_checks=$checkResult.total_checks; original_classes=12; final_javap_commands=$commands.Count; target_classes_loaded_or_executed=$false; compiler_run=$false; runtime_tests_performed=$false}
    limits=@('Static binding is not runtime activation or event delivery','No version-specific GUI producer, cross-listener order or lifecycle proven','Effective profile/server setting values and pattern resources unexamined','Complete matcher traversal, split sibling text, translation and Unicode/case edges not certified','Bypass predicate wider meaning and static exclusion-string producers unresolved','Apollo network-to-native event wiring unproven','No original source-text identity or whole-client readiness claim')
    next_boundary=('Trace a native producer of '+$I+'.<init>('+ $component +'I)V through event dispatch, cancellation observation and final component storage, retaining version gate and listener order.')
    runtime_activation_proven=$false
    source_text_identity_proven=$false
    whole_client_readiness_proven=$false
    shared_files_modified=@()
    commands='SESSION-COMMANDS.md and evidence/commands.json'
    evidence_paths=@(Get-ChildItem -LiteralPath (Join-Path $out 'evidence') -File | Sort-Object Name | ForEach-Object { 'evidence/'+$_.Name })
    exact_changed_files=@()
}
$fileList=@(Get-ChildItem -LiteralPath $out -File -Recurse | ForEach-Object { $_.FullName.Substring($out.Length+1).Replace('\','/') })
$result.exact_changed_files=@(@($fileList)+@('REPORT.md','result.json','SHA256SUMS','evidence/artifact-measurements.json') | Sort-Object -Unique | ForEach-Object { $relative+'/'+$_ })
$result | ConvertTo-Json -Depth 20 | Set-Content -Encoding utf8 (Join-Path $out 'result.json')
$measurements=@(Get-ChildItem -LiteralPath (Join-Path $out 'evidence') -File | Where-Object { $_.Name -ne 'artifact-measurements.json' } | Sort-Object Name | ForEach-Object { @{path=('evidence/'+$_.Name); bytes=$_.Length; lines=([IO.File]::ReadAllLines($_.FullName)).Length} })
$measurements | ConvertTo-Json -Depth 5 | Set-Content -Encoding utf8 (Join-Path $out 'evidence/artifact-measurements.json')
$hashLines=@(Get-ChildItem -LiteralPath $out -File -Recurse | Where-Object { $_.Name -ne 'SHA256SUMS' } | Sort-Object FullName | ForEach-Object { (Get-FileHash -LiteralPath $_.FullName -Algorithm SHA256).Hash.ToLowerInvariant()+'  '+$_.FullName.Substring($out.Length+1).Replace('\','/') })
[IO.File]::WriteAllLines((Join-Path $out 'SHA256SUMS'), $hashLines, [Text.UTF8Encoding]::new($false))
foreach ($line in [IO.File]::ReadAllLines((Join-Path $out 'SHA256SUMS'))) {
    if ($line -notmatch '^([a-f0-9]{64})  (.+)$') { throw 'Malformed hash manifest row' }
    $expectedHash = $Matches[1]
    $relativeFile = $Matches[2]
    $actualHash = (Get-FileHash -LiteralPath (Join-Path $out $relativeFile) -Algorithm SHA256).Hash.ToLowerInvariant()
    if ($actualHash -ne $expectedHash) { throw ('Artifact hash read-back mismatch: '+$relativeFile) }
}
$readBack = Get-Content -LiteralPath (Join-Path $out 'result.json') -Raw | ConvertFrom-Json
if ($readBack.status -ne 'NEW_STATIC_BOUNDARY_PROVEN' -or $readBack.exact_changed_files.Count -ne (@(Get-ChildItem -LiteralPath $out -File -Recurse)).Count) { throw 'Result read-back/file inventory mismatch' }
[pscustomobject]@{status=$readBack.status; original_classes=$readBack.classes.Count; checked_instructions=$readBack.validation.static_instruction_checks; total_checks=$readBack.validation.total_checks; final_javap_commands=$readBack.validation.final_javap_commands; artifact_files=$readBack.exact_changed_files.Count; hash_entries=$hashLines.Count} | ConvertTo-Json
