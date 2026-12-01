$ErrorActionPreference = 'Stop'
$repo = [IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../..'))
$out = Join-Path $PSScriptRoot 'evidence'
$utf8 = [Text.UTF8Encoding]::new($false)
$capture = Get-Content -Raw (Join-Path $out 'capture-manifest.json') | ConvertFrom-Json
$ids = Get-Content -Raw (Join-Path $out 'identities.json') | ConvertFrom-Json
$methods = [Collections.Generic.List[object]]::new()
$checks = [Collections.Generic.List[string]]::new()
$proofs = [Collections.Generic.List[object]]::new()
$indexedMethods = @(Import-Csv (Join-Path $out 'indexed-methods.csv'))
$coverage = @(Import-Csv (Join-Path $out 'class-coverage.csv'))

function Assert([bool]$ok, [string]$label) {
    if (-not $ok) { throw "Verification failed: $label" }
    $checks.Add($label)
}

foreach ($class in $capture.classes) {
    $path = Join-Path $PSScriptRoot $class.javapPath
    $lines = [IO.File]::ReadAllLines($path)
    Assert ((Get-FileHash -Algorithm SHA256 $path).Hash.ToLowerInvariant() -eq $class.javapSha256) "javap hash: $($class.id)"
    Assert (($lines -join "`n").Contains('SHA-256 checksum ' + $class.classSha256)) "javap original byte hash: $($class.id)"
    $sourcePath = Join-Path $repo $class.sourcePath
    Assert ((Get-FileHash -Algorithm SHA256 $sourcePath).Hash.ToLowerInvariant() -eq $class.sourceSha256) "source hash: $($class.id)"
    $covered = @($coverage | Where-Object { $_.class -eq $class.owner -or $_.source_class -eq $class.owner })
    Assert ($covered.Count -eq 1) "one indexed class coverage row: $($class.id)"
    Assert (($covered[0].PSObject.Properties.Value -contains $class.classSha256)) "coverage hash: $($class.id)"
    $starts = [Collections.Generic.List[object]]::new()
    for ($i=0; $i -lt $lines.Length-1; $i++) {
        if ($lines[$i+1] -notmatch '^    descriptor: (.+)$') { continue }
        $descriptor = $Matches[1]
        $declaration = $lines[$i]
        if ($declaration -eq '  static {};') { $name = '<clinit>' }
        elseif ($declaration -match '([^\s(]+)\(') {
            $name = $Matches[1]
            if ($name -eq $class.owner.Replace('/','.')) { $name = '<init>' }
        } else { continue }
        $starts.Add([ordered]@{ start=$i; name=$name; descriptor=$descriptor })
    }
    for ($n=0; $n -lt $starts.Count; $n++) {
        $start = $starts[$n]
        $end = if ($n+1 -lt $starts.Count) { $starts[$n+1].start-1 } else { $lines.Length-1 }
        $instructions = [Collections.Generic.List[object]]::new()
        for ($i=$start.start; $i -le $end; $i++) {
            if ($lines[$i] -match '^\s+(\d+):\s+([a-z][a-z0-9_]*)\s*(.*)$') {
                $pc=[int]$Matches[1]; $op=$Matches[2]; $operand=$Matches[3]
                $cp = if ($operand -match '^#(\d+)') { [int]$Matches[1] } else { $null }
                $instructions.Add([ordered]@{pc=$pc; opcode=$op; operand=$operand; cpIndex=$cp; javapLine=$i+1})
            }
        }
        $method = [ordered]@{ id=$class.id; owner=$class.owner; name=$start.name; descriptor=$start.descriptor; javapPath=$class.javapPath; firstLine=$start.start+1; lastLine=$end+1; instructions=$instructions.ToArray(); text=($lines[$start.start..$end] -join "`n") }
        $methods.Add($method)
        $rows = @($indexedMethods | Where-Object { $_.class -eq $class.owner -and $_.name -ceq $method.name -and $_.descriptor -ceq $method.descriptor })
        Assert ($rows.Count -eq 1) "exact indexed method: $($class.id)::$($method.name)$($method.descriptor)"
        Assert ([int]$rows[0].instructions -eq $method.instructions.Count) "instruction count: $($class.id)::$($method.name)$($method.descriptor)"
    }
}
Assert ($methods.Count -eq $indexedMethods.Count) 'all selected method declarations accounted for'

function Find-Method([string]$id, [string]$name, [string]$descriptor) {
    $found = @($methods | Where-Object { $_.id -eq $id -and $_.name -ceq $name -and $_.descriptor -ceq $descriptor })
    if ($found.Count -ne 1) { throw "Expected one javap method: $id :: $name $descriptor, found $($found.Count)" }
    return $found[0]
}

function Proof([string]$label,[string]$id,[string]$name,[string]$descriptor,[int]$sourceStart,[int]$sourceEnd,[string[]]$sites,[string[]]$absent=@()) {
    $method = Find-Method $id $name $descriptor
    $class = @($capture.classes | Where-Object { $_.id -eq $id })[0]
    $verified = [Collections.Generic.List[object]]::new()
    foreach ($site in $sites) {
        $pieces = $site.Split('|',3)
        $instruction = @($method.instructions | Where-Object { $_.pc -eq [int]$pieces[0] })
        Assert ($instruction.Count -eq 1) "$label pc=$($pieces[0]) exists"
        Assert ($instruction[0].opcode -eq $pieces[1] -and $instruction[0].operand.Contains($pieces[2])) "$label pc=$($pieces[0]) opcode/operand"
        $verified.Add($instruction[0])
    }
    foreach ($token in $absent) { Assert (-not $method.text.Contains($token)) "$label absent token: $token" }
    Assert ($sourceStart -ge 1 -and $sourceEnd -le $class.sourceLines -and $sourceEnd -ge $sourceStart) "$label source bounds"
    $proofs.Add([ordered]@{ evidenceId=$label; owner=$method.owner; method=$method.name; descriptor=$method.descriptor; sites=$verified.ToArray(); absentTokens=$absent; originalClassSha256=$class.classSha256; javapPath=$method.javapPath; javapLines=@($method.firstLine,$method.lastLine); sourcePath=$class.sourcePath; sourceLines=@($sourceStart,$sourceEnd); confidence='HIGH_STATIC_LOCAL_BYTECODE'; runtimeExecutionProven=$false })
}

$inputDescriptor = '(L' + $ids.input_event + ';)V'
$cleanupDescriptor = '(L' + $ids.cleanup_event + ';)V'
$stateDescriptor = 'L' + $ids.input_state + ';'
$drawDescriptor = '(Lcom/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CRIHCRIRROOHHOHCCHOCIICHHIRRHR/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;FFZ)V'
$busDescriptor = '(Ljava/lang/Class;Ljava/util/function/Supplier;)Lcom/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;'
Proof 'resource_registration' 'resource' '<init>' '()V' 26 30 @('38|ldc|CCIHRCIHIIRIRCCRORROORHRRRICCC','41|invokedynamic|#0:accept:','46|invokevirtual|handle:(Ljava/lang/Class;Ljava/util/function/Consumer;)V','50|ldc|ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC','53|invokedynamic|#1:accept:','58|invokevirtual|handle:(Ljava/lang/Class;Ljava/util/function/Consumer;)V')
Proof 'resource_input_gates_and_lists' 'resource' 'OOCOIOIHCHOOHHROIHHRIRHIOCCOHO' $inputDescriptor 38 51 @('3|invokeinterface|bridge$getCurrentScreen:','8|ifnonnull|90','12|invokevirtual|CCCHIHHCOHOROHIHOCROOCCOCROOIO:','15|getstatic|DOWN:','18|if_acmpne|90','21|invokestatic|java/lang/System.currentTimeMillis:()J','24|lstore_2|','26|invokevirtual|HHCRHOORHRRCIHIHORIROOIOCCRCRI:()I','29|ifne|71','33|getfield|HOIRHOCICIHOHCRHCIHROCHRROCHRC:','36|lload_2|','37|invokeinterface|LongList.add:(J)Z','46|ifnull|71','52|invokeinterface|bridge$isUsingItem:()Z','57|ifne|71','61|getfield|CICOOORHHHHIRRHCIOHOROCCCHHRRI:','64|lload_2|','65|invokeinterface|LongList.add:(J)Z','72|invokevirtual|HHCRHOORHRRCIHIHORIROOIOCCRCRI:()I','75|iconst_1|','76|if_icmpne|90','80|getfield|HCOIROORHCRCCRHOHCCHIICCOCORCO:','83|lload_2|','84|invokeinterface|LongList.add:(J)Z') @('isCancelled','cancel:','HRRRHIICIIICOCCHCOHIHOIRROCCHO','removeIf')
Proof 'resource_cleanup' 'resource' 'OOCOIOIHCHOOHHROIHHRIRHIOCCOHO' $cleanupDescriptor 32 36 @('1|getfield|HOIRHOCICIHOHCRHCIHROCHRROCHRC:','4|getstatic|HICHORHCIHHCROIOCHHHOOCCOCRIOH:','7|invokeinterface|LongList.removeIf:(Ljava/util/function/LongPredicate;)Z','14|getfield|CICOOORHHHHIRRHCIOHOROCCCHHRRI:','17|getstatic|HICHORHCIHHCROIOCHHHOOCCOCRIOH:','20|invokeinterface|LongList.removeIf:(Ljava/util/function/LongPredicate;)Z','27|getfield|HCOIROORHCRCCRHOHCCHIICCOCORCO:','30|getstatic|HICHORHCIHHCROIOCHHHOOCCOCRIOH:','33|invokeinterface|LongList.removeIf:(Ljava/util/function/LongPredicate;)Z')
Proof 'resource_expiry_predicate' 'resource' 'COCOIIIHIRCIHIRRROHHRIRIHHOOCR' '(J)Z' 24 24 @('0|lload_0|','1|invokestatic|java/lang/System.currentTimeMillis:()J','4|ldc2_w|long 1000l','7|lsub|','8|lcmp|','9|ifge|16','12|iconst_1|','13|goto|17','16|iconst_0|','17|ireturn|')
Proof 'resource_predicate_linkage' 'resource' '<clinit>' '()V' 24 24 @('0|invokedynamic|#2:test:()Ljava/util/function/LongPredicate;','5|putstatic|HICHORHCIHHCROIOCHHHOOCCOCRIOH:')
Proof 'resource_left_selector' 'resource' 'OHRRICRIICRHOHORRHRRRCCOHHROIH' '(Z)I' 61 63 @('0|iload_1|','1|ifeq|16','5|getfield|CICOOORHHHHIRRHCIOHOROCCCHHRRI:','8|invokeinterface|LongList.size:()I','17|getfield|HOIRHOCICIHOHCRHCIHROCHRROCHRC:','20|invokeinterface|LongList.size:()I') @('removeIf','currentTimeMillis')
Proof 'resource_right_getter' 'resource' 'CHCCORRHHHOCRHCORHRIROHRCCCHCH' '()I' 73 75 @('1|getfield|HCOIROORHCRCCRHOHCCHIICCOCORCO:','4|invokeinterface|LongList.size:()I') @('removeIf','currentTimeMillis')
Proof 'resource_right_clear' 'resource' 'ICOCCICOOROOHCRHOIIOIOOOCCORIR' '()V' 69 71 @('1|getfield|HCOIROORHCRCCRHOHCCHIICCOCORCO:','4|invokeinterface|LongList.clear:()V')
Proof 'module_default_and_wiring' 'module' '<init>' '()V' 17 28 @('10|ldc|String rightClick','12|iconst_0|','61|ldc|String ignoreCancelledClicks','63|iconst_0|','67|invokespecial|<init>','70|putfield|IOHIRHOIOIRCHRIROHCOICIHRHHCII:','93|ldc|IHRRIHORRHOCOIOROOCIHROHHCOIRH/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC','95|invokevirtual|COOCOOOHIOOOOCHRIRIRORHOHIOCHR:','101|putfield|CHHHIOHHHCCHHIHIRHHCOICHIOCHRI:','108|new|CIOOHHCHIIHOOIIRRIIHHRCOICOIOC$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC','116|invokevirtual|CIOOHHCHIIHOOIIRRIIHHRCOICOIOC:','121|getfield|HIORICIHIIIOHHRHRRIOCCHOIHCIOC:','125|invokedynamic|#0:accept:','130|invokevirtual|HRIOHIIRHHRHHCRORHHIIIICCRRICC:')
Proof 'module_right_setting_consumer' 'module' 'lambda$new$0' '(Ljava/lang/Boolean;)V' 27 27 @('1|getfield|CHHHIOHHHCCHHIHIRHHCOICHIOCHRI:','4|invokevirtual|ICOCCICOOROOHCRHOIIOIOOOCCORIR:()V') @('aload_1')
Proof 'hud_count_arguments' 'hud' 'ORHCIRRHIIIOHOCOOIOIRORIOCCICR' '(Z)Ljava/lang/String;' 57 71 @('52|ldc|String leftCPS','65|getfield|IOHIRHOIOIRCHRIROHCOICIHRHHCII:','68|invokevirtual|CRROCOHOCHOCHHCOCRCRHCOROOIIIR:()Ljava/lang/Boolean;','71|invokevirtual|java/lang/Boolean.booleanValue:()Z','74|invokevirtual|OHRRICRIICRHOHORRHRRRCCOHHROIH:(Z)I','80|invokestatic|CIOOHHCHIIHOOIIRRIIHHRCOICOIOC:','98|ldc|String rightCPS','107|invokevirtual|CHCCORRHHHOCRHCORHRIROHRCCCHCH:()I','113|invokestatic|OOCOIOIHCHOOHHROIHHRIRHIOCCOHO:','131|getfield|HIORICIHIIIOHHRHRRIOCCHOIHCIOC:','140|ifne|147','143|ldc|String','145|astore|5') @('removeIf','currentTimeMillis','LongList.add')
Proof 'hud_paint_divider_count' 'hud' 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC' $drawDescriptor 74 91 @('4|getfield|HIORICIHIIIOHHRHRRIOCCHOIHCIOC:','13|ifeq|240','20|getfield|IOHIRHOIOIRCHRIROHCOICIHRHHCII:','29|istore|5','37|invokevirtual|ORHCIRRHIIIOHOCOOIOIRORIOCCICR:(Z)Ljava/lang/String;','57|iload|5','59|invokevirtual|OHRRICRIICRHOHORRHRRRCCOHHROIH:(Z)I','237|invokevirtual|CRRRHIIOROHIIOHRHHHRHOHIHCROHC:') @('removeIf','currentTimeMillis','LongList.add')
Proof 'dynamic_default_priority' 'dynamic_base' 'handle' '(Ljava/lang/Class;Ljava/util/function/Consumer;)V' 169 171 @('3|bipush|100','5|invokevirtual|CIOOHHCHIIHOOIIRRIIHHRCOICOIOC:(Ljava/lang/Class;Ljava/util/function/Consumer;I)V')
Proof 'dynamic_handler_argument_order' 'dynamic_base' 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC' '(Ljava/lang/Class;Ljava/util/function/Consumer;I)V' 173 175 @('4|aload_2|','5|iload_3|','6|aload_1|','7|invokevirtual|CIOOHHCHIIHOOIIRRIIHHRCOICOIOC:(Ljava/util/function/Consumer;ILjava/lang/Class;)V')
Proof 'handler_staging' 'handler_store' 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC' '(Ljava/util/function/Consumer;ILjava/lang/Class;)V' 24 26 @('11|invokespecial|<init>','14|invokeinterface|java/util/List.add:(Ljava/lang/Object;)Z') @('Consumer.accept','CHICOCHHHIRRCIRCCRIIHRHRROICOH')
Proof 'dynamic_enable_registers_handlers' 'dynamic_base' 'OOIIOIIHOIIOOCHIHCIOCCCCCCIORO' '()V' 38 43 @('4|invokevirtual|OOICHOCHRCRCHIOROIHIHOCRCOOCCC:()V','23|putfield|enabled:Z')
Proof 'handler_activate' 'handler_store' 'OOICHOCHRCRCHIOROIHIHOCRCOOCCC' '()V' 32 36 @('30|invokevirtual|register:()V')
Proof 'handler_register_bus_boundary' 'handler_record' 'register' '()V' 62 64 @('0|invokestatic|CHICOCHHHIRRCIRCCRIIHRHRROICOH:','4|getfield|CCHRCCCHRCCRHICIROOCRIOOORCIII:','8|getfield|CIHOCHCHRCHCIIROCCOHCCHRHCIROO:','12|getfield|RRIOROCCRORIIIHHHOICOIHHOIICCH:','15|invokevirtual|OOCOIOIHCHOOHHROIHHRIRHIOCCOHO:(Ljava/lang/Class;Ljava/util/function/Consumer;I)V')
Proof 'generic_supplier_delivery_only' 'event_bus' 'OOCOIOIHCHOOHHROIHHRIRHIOCCOHO' $busDescriptor 202 231 @('5|invokevirtual|java/util/HashMap.get:(Ljava/lang/Object;)Ljava/lang/Object;','20|invokeinterface|java/util/function/Supplier.get:()Ljava/lang/Object;','67|invokevirtual|CCOHOHHOORIICIHOICHORCHOHORHOR:()Ljava/util/function/Consumer;','76|invokeinterface|java/util/function/Consumer.accept:(Ljava/lang/Object;)V','121|invokevirtual|CIOOHHCHIIHOOIIRRIIHHRCOICOIOC:') @('isCancelled')
Proof 'input_constructor_arguments' 'input_event' '<init>' ('(II' + $stateDescriptor + ')V') 39 44 @('5|iload_1|','6|putfield|ROICHIRIIROOHOICCRHIRIHOCRRROC:I','10|iload_2|','11|putfield|OCIRHOROCOHIICRCORROCRRHIICICO:I','15|aload_3|','16|putfield|HHOCRIIRIICOOIRIHIOCHHORHOIOOO:')
Proof 'input_button_accessor' 'input_event' 'HHCRHOORHRRCIHIHORIROOIOCCRCRI' '()I' 24 26 @('1|getfield|ROICHIRIIROOHOICCRHIRIHOCRRROC:I')
Proof 'input_state_accessor' 'input_event' 'CCCHIHHCOHOROHIHOCROOCCOCROOIO' ('()' + $stateDescriptor) 34 36 @('1|getfield|HHOCRIIRIICOOIRIHIOCHHORHOIOOO:')

$registrations = @(Import-Csv (Join-Path $out 'registration-sites.csv'))
$lambdas = @(Import-Csv (Join-Path $out 'lambda-sites.csv'))
Assert ($registrations.Count -eq 2) 'two selected registration rows'
foreach ($row in $registrations) {
    Assert ($row.source_class -eq $ids.resource -and $row.dataflow_status -eq 'PROVEN_STATIC_ARGUMENT_BINDING') "resource binding pc=$($row.pc)"
    $constructor = Find-Method 'resource' '<init>' '()V'
    $invocation = @($constructor.instructions | Where-Object { $_.pc -eq [int]$row.pc })[0]
    Assert ($invocation.cpIndex -eq [int]$row.cp_index) "registration CP pc=$($row.pc)"
    $joins = @($lambdas | Where-Object { $_.source_class -eq $row.source_class -and $_.source_method -eq $row.source_method -and $_.offset -eq $row.callback_producer_pc -and $_.cp_index -eq $row.callback_cp_index -and $_.bootstrap_index -eq $row.callback_bootstrap_index -and $_.target_owner -eq $row.implementation_owner -and $_.target_name -eq $row.implementation_name -and $_.target_descriptor -eq $row.implementation_descriptor })
    Assert ($joins.Count -eq 1) "registration lambda join pc=$($row.pc)"
    $target = Find-Method 'resource' $row.implementation_name $row.implementation_descriptor
    Assert ($row.implementation_descriptor -eq ('(L' + $row.class_value + ';)V')) "exact callback event descriptor pc=$($row.pc)"
    Assert ($target.instructions.Count -gt 0) "callback has bytecode pc=$($row.pc)"
}
foreach ($row in $lambdas) {
    $class = @($capture.classes | Where-Object { $_.owner -eq $row.source_class })[0]
    $method = Find-Method $class.id $row.source_method $row.source_descriptor
    $instruction = @($method.instructions | Where-Object { $_.pc -eq [int]$row.offset })[0]
    Assert ($instruction.opcode -eq 'invokedynamic' -and $instruction.cpIndex -eq [int]$row.cp_index) "indexed dynamic site $($class.id) pc=$($row.offset)"
}

$predicate = Find-Method 'resource' 'COCOIIIHIRCIHIRRROHHRIRIHHOOCR' '(J)Z'
function Interpret-Expiry([long]$timestamp,[long]$now) {
    $stack = [Collections.Generic.Stack[long]]::new()
    $pc = 0
    for ($step=0; $step -lt 30; $step++) {
        $instruction = @($predicate.instructions | Where-Object { $_.pc -eq $pc })[0]
        $next = @($predicate.instructions | Where-Object { $_.pc -gt $pc } | Select-Object -First 1)
        $nextPc = if ($next.Count -eq 1) { $next[0].pc } else { -1 }
        switch ($instruction.opcode) {
            'lload_0' { $stack.Push($timestamp) }
            'invokestatic' { $stack.Push($now) }
            'ldc2_w' { $stack.Push(1000) }
            'lsub' { $right=$stack.Pop(); $left=$stack.Pop(); $stack.Push($left-$right) }
            'lcmp' { $right=$stack.Pop(); $left=$stack.Pop(); $stack.Push($left.CompareTo($right)) }
            'ifge' { if ($stack.Pop() -ge 0) { $nextPc=[int]$instruction.operand } }
            'iconst_1' { $stack.Push(1) }
            'iconst_0' { $stack.Push(0) }
            'goto' { $nextPc=[int]$instruction.operand }
            'ireturn' { return ($stack.Pop() -ne 0) }
            default { throw "Unexpected predicate opcode: $($instruction.opcode)" }
        }
        $pc=$nextPc
    }
    throw 'Predicate interpreter step limit'
}
$boundaryCases = foreach ($age in @(-1,0,999,1000,1001,2000)) {
    $actual=Interpret-Expiry (10000-$age) 10000
    Assert ($actual -eq ($age -gt 1000)) "predicate boundary age=$age"
    [ordered]@{ now=10000; timestamp=10000-$age; ageMillis=$age; remove=$actual; evidenceType='LOCAL_INTERPRETATION_OF_CAPTURED_BRANCH_INSTRUCTIONS_NOT_TARGET_EXECUTION' }
}
[IO.File]::WriteAllText((Join-Path $out 'verified-sites.json'), ($proofs.ToArray() | ConvertTo-Json -Depth 12), $utf8)
[IO.File]::WriteAllText((Join-Path $out 'window-boundaries.json'), ($boundaryCases | ConvertTo-Json -Depth 6), $utf8)
$summary = [ordered]@{ status='PASS'; assertionCount=$checks.Count; capturedClasses=$capture.classes.Count; indexedMethodDeclarations=$indexedMethods.Count; parsedJavapMethodDeclarations=$methods.Count; evidenceGroups=$proofs.Count; registrationJoins=$registrations.Count; indexedDynamicSites=$lambdas.Count; boundaryCases=@($boundaryCases).Count; targetClassesExecuted=0; caveat='Static identity/opcode/index checks plus six small interpreted predicate cases, not runtime/client/event-delivery tests.'; checks=$checks.ToArray() }
[IO.File]::WriteAllText((Join-Path $out 'verification.json'), ($summary | ConvertTo-Json -Depth 8), $utf8)
$summary.Remove('checks')
$summary | ConvertTo-Json -Depth 6
