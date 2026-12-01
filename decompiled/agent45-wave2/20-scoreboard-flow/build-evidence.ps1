$ErrorActionPreference = 'Stop'
$repo = 'D:/projects/Lunar-client-crack'
$owned = Join-Path $repo 'decompiled/agent45-wave2/20-scoreboard-flow'
$manifest = Get-Content -Raw (Join-Path $owned 'input-manifest.json') | ConvertFrom-Json
if ($manifest.jar_sha256 -ne '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441') { throw 'Unexpected original JAR hash' }

function Read-Methods($class) {
    $lines = Get-Content (Join-Path $owned $class.evidence)
    $result = @()
    $current = $null
    $inCode = $false
    for ($i=0; $i -lt $lines.Length; $i++) {
        $line = $lines[$i]
        if ($line -match '^  (?!  )(.+)\(.*\);$') {
            $declaration = $line.Trim()
            $name = ($declaration.Split('(')[0] -split '\s+')[-1]
            if ($name -eq $class.owner.Replace('/', '.')) { $name = '<init>' }
            $current = [ordered]@{ owner=$class.owner; name=$name; descriptor=$null; declaration=$declaration; evidence=$class.evidence; declaration_line=$i+1; instructions=@() }
            $result += $current
            $inCode = $false
        } elseif ($line -match '^  static \{\};$') {
            $current = $null
            $inCode = $false
        } elseif ($null -ne $current -and $line -match '^    descriptor: (.+)$') {
            $current.descriptor = $Matches[1]
        } elseif ($line -match '^    Code:$') {
            $inCode = $true
        } elseif ($line -match '^    (LineNumberTable|Exception table|LocalVariableTable|LocalVariableTypeTable):$') {
            $inCode = $false
        } elseif ($inCode -and $null -ne $current -and $line -match '^\s+(\d+):\s+([a-z][a-z0-9_]*)(?:\s+(.*))?$') {
            $current.instructions += [ordered]@{ pc=[int]$Matches[1]; opcode=$Matches[2]; operand=$Matches[3]; evidence_line=$i+1 }
        }
    }
    return $result
}

$catalog = @{}
foreach ($class in $manifest.classes) { $catalog[$class.label] = @(Read-Methods $class) }
function Pick($label, $name, $descriptorPattern) {
    $foundMethods = @($catalog[$label] | Where-Object { $_.name -eq $name -and $_.descriptor -match $descriptorPattern })
    if ($foundMethods.Length -ne 1) { throw "Expected unique method: $label $name $descriptorPattern; count=$($foundMethods.Length)" }
    return $foundMethods[0]
}
$methods = [ordered]@{
    candidate_init = Pick 'candidate' '<init>' '^\(\)V$'
    candidate_id = Pick 'candidate' 'getId' '^\(\)Ljava/lang/String;$'
    candidate_mc_accessor_1 = Pick 'candidate' 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC' '^\(L.*HCIOHOHIHCHRRCORCCHRICCRRHICII/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;\)L.*;$'
    candidate_mc_accessor_2 = Pick 'candidate' 'OOCOIOIHCHOOHHROIHHRIRHIOCCOHO' '^\(L.*;$'
    candidate_mc_accessor_3 = Pick 'candidate' 'CRRRHIIOROHIIOHRHHHRHOHIHCROHC' '^\(L.*;$'
    candidate_mc_accessor_4 = Pick 'candidate' 'CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC' '^\(L.*;$'
    renderer_gate = Pick 'renderer' 'CCHCCRIHHCROOCROOIHHOOORCOOHIO' '^\(Z\)Z$'
    renderer_render = Pick 'renderer' 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC' ';FFZ\)V$'
    hud_dispatch = Pick 'hud_base' 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC' '^\(Lcom/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/[^;]+;\)V$'
    hud_draw = Pick 'hud_base' 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC' '^\(L[^;]+;L[^;]+;Z\)V$'
    hud_gate = Pick 'hud_interface' 'OOCOIOIHCHOOHHROIHHRIRHIOCCOHO' '^\(ZL.*\)Z$'
    snapshot_extract = Pick 'snapshot_resource' 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC' '^\(L.*\)Lcom/google/common/collect/ImmutableList;$'
    score_default = Pick 'score_bridge' 'bridge$getScoreComponent' '^\(L.*\)Lnet/kyori/adventure/text/Component;$'
}
$checks = @()
function Check($methodKey, $pc, $opcode, $operandFragment) {
    $method = $methods[$methodKey]
    $sites = @($method.instructions | Where-Object { $_.pc -eq $pc })
    if ($sites.Length -ne 1 -or $sites[0].opcode -ne $opcode -or ($operandFragment -and -not $sites[0].operand.Contains($operandFragment))) { throw "Instruction mismatch: $methodKey PC=$pc expected $opcode $operandFragment" }
    $script:checks += [ordered]@{ method=$methodKey; pc=$pc; opcode=$opcode; operand=$sites[0].operand; evidence_line=$sites[0].evidence_line; passed=$true }
}
Check 'candidate_id' 0 'ldc' 'String SCOREBOARD'
Check 'candidate_init' 156 'getstatic' 'OIRHRHHCOOIOCRHOOCIHOOOROCHOIO:'
Check 'candidate_init' 159 'new' '$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
Check 'candidate_init' 164 'invokespecial' '"<init>":'
Check 'candidate_init' 167 'invokevirtual' '(Lcom/moonsworth/lunar/client/ORHHHIOORROROCCHCIRHHCIHHHIHRC/RHRIIIOICIOOICOHOIHHIIRORHORIR;Ljava/lang/Object;)Ljava/lang/Object;'
foreach ($key in @('candidate_mc_accessor_1','candidate_mc_accessor_2','candidate_mc_accessor_3','candidate_mc_accessor_4')) { Check $key 1 'getfield' 'mc:' }
Check 'hud_dispatch' 149 'istore' '4'
Check 'hud_dispatch' 355 'invokeinterface' 'HRHHIHCRCCIORIOOIIHROOIIRHIOHH:'
Check 'hud_dispatch' 398 'invokeinterface' 'OOCOIOIHCHOOHHROIHHRIRHIOCCOHO:(ZL'
Check 'hud_dispatch' 403 'ifeq' '414'
Check 'hud_dispatch' 409 'iload' '4'
Check 'hud_dispatch' 411 'invokestatic' 'HRIIORRRCCIIHRRIOHOHHIHROCIOHI;Z)V'
Check 'hud_gate' 33 'iload_1' ''
Check 'hud_gate' 34 'invokeinterface' 'CCHCCRIHHCROOCROOIHHOOORCOOHIO:(Z)Z'
Check 'hud_draw' 54 'iload_2' ''
Check 'hud_draw' 55 'invokeinterface' ';FFZ)V'
Check 'renderer_gate' 12 'getfield' 'HHICHHICCCIHRHHROCHCHORCICCIHI:'
Check 'renderer_gate' 27 'ifeq' '32'
Check 'renderer_gate' 30 'iconst_1' ''
Check 'renderer_gate' 44 'invokeinterface' 'bridge$getScoreboard:'
Check 'renderer_gate' 70 'invokeinterface' 'bridge$getPlayersTeam:'
Check 'renderer_gate' 89 'invokevirtual' 'getColorIndex:()I'
Check 'renderer_gate' 97 'getstatic' 'IOOHHIHIRCOIRRCRROCHIOHIHHRCCH:'
Check 'renderer_gate' 105 'invokeinterface' 'bridge$getObjectiveInDisplaySlot:'
Check 'renderer_gate' 116 'iflt' '135'
Check 'renderer_gate' 120 'iconst_3' ''
Check 'renderer_gate' 123 'iadd' ''
Check 'renderer_gate' 124 'invokeinterface' 'bridge$getObjectiveInDisplaySlot:'
Check 'renderer_gate' 145 'invokeinterface' 'bridge$getObjectiveInDisplaySlot:'
Check 'renderer_gate' 160 'putfield' 'RRCCORORCROHROHHCRCCROCICIOORR:'
Check 'renderer_gate' 164 'ireturn' ''
Check 'renderer_render' 21 'iload' '4'
Check 'renderer_render' 23 'ifeq' '218'
Check 'renderer_render' 50 'invokeinterface' 'bridge$getObjectiveInDisplaySlot:'
Check 'renderer_render' 61 'invokeinterface' 'ICHOCHCHOIORIOCHHCOROIIRICICIC:'
Check 'renderer_render' 75 'invokeinterface' 'Ljava/lang/String;)Lcom/moonsworth/lunar/'
Check 'renderer_render' 80 'astore' '5'
Check 'renderer_render' 164 'invokeinterface' 'bridge$getValueFromObjective:'
Check 'renderer_render' 179 'invokeinterface' 'bridge$setScorePoints:(I)V'
Check 'renderer_render' 208 'invokeinterface' 'bridge$getObjectiveInDisplaySlot:'
Check 'renderer_render' 219 'getfield' 'RRCCORORCROHROHHCRCCROCICIOORR:'
Check 'renderer_render' 222 'astore' '5'
Check 'renderer_render' 255 'aload' '5'
Check 'renderer_render' 257 'invokeinterface' 'bridge$getScoreboard:'
Check 'renderer_render' 266 'aload' '5'
Check 'renderer_render' 268 'invokeinterface' 'bridge$getSortedScores:'
Check 'renderer_render' 484 'invokeinterface' 'bridge$getPlayersTeam:'
Check 'renderer_render' 497 'aload' '5'
Check 'renderer_render' 499 'invokeinterface' 'bridge$getScoreComponent:'
Check 'renderer_render' 914 'ifne' '973'
Check 'renderer_render' 919 'aload' '5'
Check 'renderer_render' 921 'invokeinterface' 'bridge$getScoreComponentBridge:'
Check 'snapshot_extract' 9 'iconst_1' ''
Check 'snapshot_extract' 10 'invokeinterface' 'bridge$getObjectiveInDisplaySlot:'
Check 'snapshot_extract' 18 'invokeinterface' 'bridge$getSortedScores:'
Check 'snapshot_extract' 75 'ifnonnull' '81'
Check 'snapshot_extract' 84 'invokeinterface' 'bridge$getPrefixAndSuffix:'
Check 'snapshot_extract' 99 'invokestatic' 'Collections.reverse:'
Check 'score_default' 1 'invokeinterface' 'bridge$getScorePoints:()I'
if (@($methods.score_default.instructions | Where-Object { $_.opcode -eq 'aload_1' }).Length -ne 0) { throw 'Default formatter unexpectedly loads its objective argument' }
$resourceOwner = ($manifest.classes | Where-Object { $_.label -eq 'snapshot_resource' }).owner
foreach ($label in @('candidate','renderer')) {
    $text = Get-Content -Raw (Join-Path $owned ($label + '.javap.txt'))
    if ($text.Contains($resourceOwner)) { throw "Unexpected direct snapshot-resource operand: $label" }
}
$rendererText = Get-Content -Raw (Join-Path $owned 'renderer.javap.txt')
if ($rendererText -notmatch '(?m)^\s+119\s+130\s+133\s+Class java/lang/ArrayIndexOutOfBoundsException\s*$') { throw 'Missing bounded objective-slot exception handler' }

$inputPaths = @(
    'decompiled/agent45-wave2/README.md',
    'fabric-mod/docs/deobfuscation/README.md',
    'fabric-mod/docs/deobfuscation/EVENT-RESOURCES.md',
    'fabric-mod/docs/deobfuscation/event-system-symbols.csv',
    'fabric-mod/docs/generated/native-module-traces.csv',
    'decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/HCIOHOHIHCHRRCORCCHRICCRRHICII/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java',
    'decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java',
    'decompiled/render-complete/readable/com/moonsworth/lunar/client/IHRRIHORRHOCOIOROOCIHROHHCOIRH/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/OOOIOHCCCRHHIIRHHIORRIOIRORICO.java'
)
$inputHashes = @($inputPaths | ForEach-Object { [ordered]@{ path=$_; sha256=(Get-FileHash (Join-Path $repo $_) -Algorithm SHA256).Hash.ToLowerInvariant() } })
$outputHashes = @($manifest.classes | ForEach-Object { [ordered]@{ path=$_.evidence; sha256=(Get-FileHash (Join-Path $owned $_.evidence) -Algorithm SHA256).Hash.ToLowerInvariant(); lines=@(Get-Content (Join-Path $owned $_.evidence)).Length } })
$proof = [ordered]@{ schema_version=1; method_catalog=$methods; checked_sites=$checks; check_count=$checks.Length; exception_handler=[ordered]@{ method='renderer_gate'; from_inclusive=119; to_exclusive=130; handler_pc=133; catch_type='java/lang/ArrayIndexOutOfBoundsException' }; bounded_negative_checks=[ordered]@{ direct_resource_member_operand_in_candidate_or_renderer=$false; checked_classes=@('candidate','renderer'); transitive_absence_proven=$false; score_default_loads_objective_local_1=$false }; inputs=$inputHashes; disassemblies=$outputHashes }
$proof | ConvertTo-Json -Depth 18 | Set-Content -Encoding utf8 (Join-Path $owned 'proof-sites.json')
$result = [ordered]@{
    task=20
    topic='scoreboard-flow'
    status='STATIC_BOUNDARY_RESOLVED_PARTIAL_MODULE'
    new_proof_obtained=$true
    confidence='HIGH for original bytecode operands, intraprocedural local/stack bindings, and ordinary direct HUD route; runtime remains unproved'
    summary='Bound SCOREBOARD to its nested HUD renderer; resolved true-preview versus false-real objective selection and exact objective arguments passed to score collection/formatting bridge calls. The snapshot resource is a distinct path; no candidate-to-resource consumption proof is claimed.'
    owned_directory='decompiled/agent45-wave2/20-scoreboard-flow'
    original_jar_sha256=$manifest.jar_sha256
    source_files=[ordered]@{
        candidate_and_nested_renderer=[ordered]@{ path=$inputPaths[5]; lines=@('43-50','95-133','154-167','173-220') }
        common_hud=[ordered]@{ path=$inputPaths[6]; lines=@('247-297') }
        snapshot_resource=[ordered]@{ path=$inputPaths[7]; lines=@('30-73') }
    }
    runtime_activation_proven=$false
    target_execution_performed=$false
    network_accessed=$false
    shared_edits=$false
    nested_agents_used=$false
    compilation_or_strict_roundtrip='not applicable: static flow analysis; no recovered class emitted'
    measurements=[ordered]@{ original_classes_disassembled=$manifest.classes.Length; original_class_bytes=($manifest.classes | Measure-Object bytes -Sum).Sum; selected_method_bodies=$methods.Count; checked_original_instruction_sites=$checks.Length; snapshot_resource_paths_statically_compared=1 }
    findings=@(
        [ordered]@{ id='F1'; status='PROVED_STATIC'; claim='SCOREBOARD constructor binds a new exact nested renderer to OIRHRHHCOOIOCRHOOCIHOOOROCHOIO; common HUD dispatch retrieves the same key.'; methods=@('candidate_init','candidate_id','hud_dispatch'); offsets=[ordered]@{ candidate_init=@(156,159,164,167); candidate_id=@(0); hud_dispatch=@(352,355,360,398,403,411) }; source='candidate Java lines 43-50; HUD base Java lines 265-286' },
        [ordered]@{ id='F2'; status='PROVED_STATIC'; claim='The same common HUD boolean reaches the gate and render callback. True permits preview without objective-cache assignment; false selects team-colored objective or slot 1 and stores only non-null results in RRCCORORCROHROHHCRCCROCICIOORR.'; methods=@('hud_dispatch','hud_gate','hud_draw','renderer_gate'); offsets=[ordered]@{ hud_dispatch=@(97,100,144,148,149,394,398,403,409,411); hud_gate=@(32,33,34); hud_draw=@(54,55); renderer_gate=@(26,27,30,31,70,89,97,100,105,116,120,123,124,145,160,164) }; source='candidate Java lines 173-205; HUD base Java lines 259, 279-296' },
        [ordered]@{ id='F3'; status='PROVED_STATIC'; claim='True-preview render chooses current world slot 1 when available; otherwise it obtains scoreboard/objective factory results and configures sample display text and scores. Factory allocation/isolation is not proved. False-real render loads the gate-cached objective. All branches join in local 5.'; methods=@('renderer_render'); offsets=[ordered]@{ renderer_render=@(21,23,26,50,55,61,66,75,80,164,179,208,213,219,222,224) }; source='candidate Java lines 95-110' },
        [ordered]@{ id='F4'; status='PROVED_STATIC_ARGUMENT_BINDING'; claim='Objective local 5 is receiver of getScoreboard, argument to getSortedScores, and argument to both score-component APIs. Score receiver objects come from that selected collection after filtering/list copying. This proves Java bridge call bindings, not backend adapter dispatch or objective-sensitive formatting.'; methods=@('renderer_render','score_default'); offsets=[ordered]@{ renderer_render=@(255,257,262,264,266,268,273,310,313,344,355,382,385,470,473,484,495,497,499,831,836,839,914,917,919,921,926,932,968); score_default=@(0,1,6,12,17) }; source='candidate Java lines 113-133, 154-167' },
        [ordered]@{ id='F5'; status='PROVED_STATIC_DISTINCTION'; claim='Snapshot resource independently takes slot 1, excludes scores without teams, and snapshots reversed team prefix/suffix Components. The inspected candidate and nested renderer have no direct member operand targeting this resource. No transitive absence is claimed.'; methods=@('snapshot_extract','renderer_gate','renderer_render'); offsets=[ordered]@{ snapshot_extract=@(9,10,18,66,75,84,99,103) }; source='EVENT-RESOURCES.md lines 149-155; resource Java lines 48-59; candidate Java lines 95-133' }
    )
    remaining_boundaries=@(
        'Candidate-to-ScoreboardTeamTextSnapshotResource consumption is not proved; this report proves an independent direct objective/score bridge route.',
        'Concrete game-version scoreboard/objective/score bridge implementation and virtual dispatch remain unresolved; the score interface default ignores its objective parameter.',
        'Preview factory allocation and object isolation from the live world scoreboard are not proved; only factory-result bindings and confinement of sample mutations to that control-flow branch are established.',
        'All actual runtime activation, feature/module gates, callbacks delivered, game-version loading and framebuffer behavior remain unproved.',
        'The special MinecraftVersion enum constant IOOHHIHIRCOIRRCRROCHIOHIHHRCCH is preserved symbolically; its friendly version label is not assigned.',
        'Real objective cache is not cleared on a failed gate; direct callers that bypass the normal successful gate and cache/world lifecycle safety are not established.'
    )
    next_action='Use existing exact interface-implementation/reference tables to select concrete score and scoreboard bridge adapters for the supplied game version; inspect their original methods before claiming native objective consumption. Separately check direct HUD callers and cache reset/world transitions.'
    evidence=@('REPORT.md','input-manifest.json','proof-sites.json','candidate.javap.txt','renderer.javap.txt','hud_base.javap.txt','hud_interface.javap.txt','snapshot_resource.javap.txt','scoreboard_bridge.javap.txt','objective_bridge.javap.txt','score_bridge.javap.txt')
    commands_run=@("& './decompiled/agent45-wave2/20-scoreboard-flow/capture.ps1'", "& './decompiled/agent45-wave2/20-scoreboard-flow/build-evidence.ps1'")
    command_details='capture.ps1 records the exact eight javap -classpath lunar-original.jar -p -c -s -l owner invocations; only JDK javap and repository-file hashing/parsing ran. build-evidence.ps1 was rerun after correcting two manually recorded receiver-loop offsets from 834/837 to 831/836/839 and adding validation of all finding offsets. Read/grep/glob tools inspected the cited local inputs and owned outputs.'
    changed_files=@('REPORT.md','result.json','capture.ps1','build-evidence.ps1','input-manifest.json','proof-sites.json','candidate.javap.txt','renderer.javap.txt','hud_base.javap.txt','hud_interface.javap.txt','snapshot_resource.javap.txt','scoreboard_bridge.javap.txt','objective_bridge.javap.txt','score_bridge.javap.txt')
}
foreach ($finding in $result.findings) {
    foreach ($entry in $finding.offsets.GetEnumerator()) {
        foreach ($pc in $entry.Value) {
            if (@($methods[$entry.Key].instructions | Where-Object { $_.pc -eq $pc }).Length -ne 1) { throw "Invalid finding PC: $($finding.id) $($entry.Key) $pc" }
        }
    }
}
$result | ConvertTo-Json -Depth 12 | Set-Content -Encoding utf8 (Join-Path $owned 'result.json')
[pscustomobject]@{ status=$result.status; classes=$manifest.classes.Length; methods=$methods.Count; instruction_checks=$checks.Length; result='result.json'; proof='proof-sites.json' } | ConvertTo-Json
