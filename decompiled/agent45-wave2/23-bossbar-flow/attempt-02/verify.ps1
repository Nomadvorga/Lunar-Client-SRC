param([string]$Repository = 'D:/projects/Lunar-client-crack')
$ErrorActionPreference = 'Stop'
$out = $PSScriptRoot
$jar = Join-Path $Repository 'lunar-original.jar'
$expectedJar = '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'
if ((Get-FileHash $jar -Algorithm SHA256).Hash.ToLowerInvariant() -cne $expectedJar) { throw 'Original JAR hash mismatch' }
$owners = @(Get-Content (Join-Path $out 'evidence/owners.json') -Raw | ConvertFrom-Json)
$byAlias = @{}
$methodSets = @{}
$checks = [Collections.Generic.List[object]]::new()
function Q([string]$value) { [regex]::Escape($value) }
Add-Type -AssemblyName System.IO.Compression.FileSystem
$zip = [IO.Compression.ZipFile]::OpenRead($jar)
try {
    foreach ($item in $owners) {
        $byAlias[$item.alias] = $item
        $entry = $zip.GetEntry($item.entry)
        if ($null -eq $entry) { throw "Missing original class: $($item.entry)" }
        $stream = $entry.Open()
        try { $actual = [Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($stream)).ToLowerInvariant() } finally { $stream.Dispose() }
        $classPass = $actual -ceq $item.classSha256
        $text = Get-Content (Join-Path $out $item.javap) -Raw
        $capturePass = (Get-FileHash (Join-Path $out $item.javap) -Algorithm SHA256).Hash.ToLowerInvariant() -ceq $item.javapSha256
        $capturePass = $capturePass -and $text.Contains('SHA-256 checksum ' + $actual) -and $text.Contains('Classfile jar:file:///D:/projects/Lunar-client-crack/lunar-original.jar!/' + $item.entry)
        $sourcePass = (Get-FileHash (Join-Path $out $item.sourceCapture) -Algorithm SHA256).Hash.ToLowerInvariant() -ceq $item.sourceSha256
        $sourcePass = $sourcePass -and (Get-FileHash (Join-Path $Repository $item.source) -Algorithm SHA256).Hash.ToLowerInvariant() -ceq $item.sourceSha256
        $checks.Add([ordered]@{id="hash-$($item.alias)";kind='original-entry-and-captures';passed=($classPass -and $capturePass -and $sourcePass);owner=$item.owner;classSha256=$actual;javap=$item.javap;source=$item.source})
        if (!($classPass -and $capturePass -and $sourcePass)) { throw "Capture integrity failed: $($item.alias)" }
        $parsed = @()
        foreach ($match in [regex]::Matches($text, '(?ms)^  (?<signature>[^\r\n]+)\r?\n    descriptor: (?<descriptor>[^\r\n]+)\r?\n(?<body>.*?)(?=^  \S|^\})')) {
            $descriptor = $match.Groups['descriptor'].Value
            if (!$descriptor.StartsWith('(')) { continue }
            $signature = $match.Groups['signature'].Value
            if ($signature -eq 'static {};') { $member = '<clinit>' }
            else {
                $member = [regex]::Match($signature, '([^\s(]+)\(').Groups[1].Value
                if ($member -ceq $item.owner.Replace('/','.')) { $member = '<init>' }
            }
            $instructions = @([regex]::Matches($match.Groups['body'].Value, '(?m)^\s+(?<pc>\d+): (?<instruction>[a-z][^\r\n]*)\r?$') | ForEach-Object { [ordered]@{pc=[int]$_.Groups['pc'].Value;instruction=$_.Groups['instruction'].Value} })
            $parsed += [ordered]@{member=$member;descriptor=$descriptor;signature=$signature;instructions=$instructions;body=$match.Groups['body'].Value}
        }
        if ($parsed.Count -eq 0) { throw "No methods parsed for $($item.alias)" }
        $methodSets[$item.alias] = $parsed
    }
} finally { $zip.Dispose() }
function Get-Method([string]$alias, [string]$member, [string]$descriptor) {
    $found = @($methodSets[$alias] | Where-Object { $_.member -ceq $member -and $_.descriptor -ceq $descriptor })
    if ($found.Count -ne 1) { throw "Expected one method: $alias $member $descriptor; found $($found.Count)" }
    return $found[0]
}
function Check([string]$id, [string]$alias, [string]$member, [string]$descriptor, [string[]]$requirements, [int]$sourceStart, [int]$sourceEnd) {
    $method = Get-Method $alias $member $descriptor
    $observations = @()
    foreach ($requirement in $requirements) {
        $parts = $requirement.Split('|',2)
        $pc = [int]$parts[0]
        $found = @($method.instructions | Where-Object pc -eq $pc)
        $pass = $found.Count -eq 1 -and $found[0].instruction -cmatch ('^' + $parts[1] + '$')
        $observations += [ordered]@{pc=$pc;pattern=$parts[1];actual=if($found.Count -eq 1){$found[0].instruction}else{$null};passed=$pass}
    }
    $checks.Add([ordered]@{id=$id;kind='method-instructions';passed=(@($observations | Where-Object passed -eq $false).Count -eq 0);owner=$byAlias[$alias].owner;member=$member;descriptor=$descriptor;classSha256=$byAlias[$alias].classSha256;javap=$byAlias[$alias].javap;source=$byAlias[$alias].source;sourceStart=$sourceStart;sourceEnd=$sourceEnd;instructions=$observations})
}
$module = $byAlias.module.owner
$entryOwner = $byAlias.entry.owner
$eventOwner = $byAlias.event.owner
$matrix = 'com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CRIHCRIRROOHHOHCCHOCIICHHIRRHR/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR'
$renderEvent = 'com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
$moduleContract = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC'
$hud = $byAlias.hudContract.owner
$name = 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
$renderDescriptor = "(L$renderEvent;FFZ)V"
$liveDescriptor = "(L$matrix;FF)V"
$entryArg = "(L$entryOwner;)"
$paintDescriptor = "(L$renderEvent;L$hud;Z)V"
Check 'module-registers-own-receiver' module '<init>' '()V' @('120|ldc\s+#24\s+// class ' + (Q $eventOwner);'122|aload_0';'123|invokedynamic\s+#66,\s+0\s+// ' + (Q "InvokeDynamic #0:accept:(L$module;)Ljava/util/function/Consumer;");'128|invokevirtual\s+#53\s+// Method handle:\(Ljava/lang/Class;Ljava/util/function/Consumer;\)V') 37 45
Check 'cancel-true-without-option-reads' module $name "(L$eventOwner;)V" @('0|aload_1';'1|iconst_1';'2|invokevirtual\s+#58\s+// Method ' + (Q "$eventOwner.setCancelled:(Z)V");'5|return') 43 45
Check 'cancel-field-set' cancellable 'setCancelled' '(Z)V' @('0|aload_0';'1|iload_1';'2|putfield\s+#3\s+// Field cancelled:Z';'5|return') 29 32
Check 'default-registration-priority-100' moduleBase 'handle' '(Ljava/lang/Class;Ljava/util/function/Consumer;)V' @('0|aload_0';'1|aload_1';'2|aload_2';'3|bipush\s+100';'5|invokevirtual\s+#\d+\s+// Method CIOOHHCHIIHOOIIRRIIHHRCOICOIOC:\(Ljava/lang/Class;Ljava/util/function/Consumer;I\)V') 224 227
Check 'per-instance-retained-list' module '<init>' '()V' @('93|new\s+#32\s+// class java/util/ArrayList';'97|invokespecial\s+#62\s+// Method java/util/ArrayList\."<init>":\(\)V';'100|putfield\s+#41\s+// Field OCOHIOOORIHIHCHCOCOOOOORICIOHR:Ljava/util/List;') 35 41
Check 'preview-does-not-refresh-or-age' display 'CCHCCRIHHCROOCROOIHHOOORCOOHIO' '(Z)Z' @('0|iload_1';'1|ifeq\s+6';'4|iconst_1';'5|ireturn') 130 142
Check 'refresh-clears-local-list-and-gets-external-entries' display 'CCHCCRIHHCROOCROOIHHOOORCOOHIO' '(Z)Z' @('13|invokeinterface\s+#115,\s+1\s+// InterfaceMethod java/util/List.clear:\(\)V';'18|invokestatic\s+#65\s+// Method ' + (Q "$($byAlias.facade.owner).HIROCRRRRIOROOOCOHRIHICHCIRRIC:()L$($byAlias.clientBridge.owner);");'21|invokeinterface\s+#102,\s+1\s+// InterfaceMethod ' + (Q "$($byAlias.clientBridge.owner).IORICCOHRORHOIROROHOCRCORCHORI:()Ljava/util/List;")) 135 141
Check 'accept-before-aging-and-retain-same-reference' display 'CCHCCRIHHCROOCROOIHHOOORCOOHIO' '(Z)Z' @('50|astore_3';'52|aload_3';'53|invokevirtual\s+#78\s+// Method ' + (Q "$name`:$entryArg`Z");'56|ifeq\s+106';'72|ifne\s+87';'76|invokeinterface\s+#110,\s+1\s+// InterfaceMethod ' + (Q "$entryOwner.CRHHHCOHROORHROHRIRHHRIRORRHCR:()Ljava/util/Optional;");'84|ifeq\s+106';'88|aload_3';'89|invokevirtual\s+#84\s+// Method ' + (Q "OOCOIOIHCHOOHHROIHHRIRHIOCCOHO:$entryArg`V");'99|aload_3';'100|invokeinterface\s+#114,\s+2\s+// InterfaceMethod java/util/List.add:\(Ljava/lang/Object;\)Z') 135 141
Check 'counter-acceptance-predicate' display $name ($entryArg + 'Z') @('1|invokeinterface\s+#108,\s+1\s+// InterfaceMethod ' + (Q "$entryOwner.CIOIOOIIOCRRHHOOHRCOOHCIIOHIII:()I");'8|invokeinterface\s+#110,\s+1\s+// InterfaceMethod ' + (Q "$entryOwner.CRHHHCOHROORHROHRIRHHRIRORRHCR:()Ljava/util/Optional;");'16|ifeq\s+24';'20|iconst_m1';'21|if_icmpeq\s+28';'25|ifle\s+32';'28|iconst_1';'32|iconst_0') 167 170
Check 'counter-minus-one-sentinel-preserved' display 'OOCOIOIHCHOOHHROIHHRIRHIOCCOHO' ($entryArg + 'V') @('1|invokeinterface\s+#108,\s+1\s+// InterfaceMethod ' + (Q "$entryOwner.CIOIOOIIOCRRHHOOHRCOOHCIIOHIII:()I");'8|iconst_m1';'9|if_icmpeq\s+21';'12|aload_1';'13|iload_2';'14|iconst_1';'15|isub';'16|invokeinterface\s+#111,\s+2\s+// InterfaceMethod ' + (Q "$entryOwner.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH:(I)V");'21|return') 172 177
Check 'shared-renderer-eligibility-precedes-paint' sharedRenderer $name "(L$renderEvent;)V" @('398|invokeinterface\s+#163,\s+3\s+// InterfaceMethod ' + (Q "$hud.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO:(ZL$moduleContract;)Z");'403|ifeq\s+414';'411|invokestatic\s+#118\s+// Method ' + (Q "$name`:$paintDescriptor")) 285 286
Check 'hud-contract-delegates-boolean-unchanged' hudContract 'OOCOIOIHCHOOHHROIHHRIRHIOCCOHO' "(ZL$moduleContract;)Z" @('32|aload_0';'33|iload_1';'34|invokeinterface\s+#19,\s+2\s+// InterfaceMethod CCHCCRIHHCROOCROOIHHOOORCOOHIO:\(Z\)Z';'39|ireturn') 37 43
Check 'shared-renderer-delivers-event-and-computed-xy-mode' sharedRenderer $name $paintDescriptor @('41|aload_0';'43|invokeinterface\s+#165,\s+1\s+// InterfaceMethod ' + (Q "$hud.ROOHHORCHIRCOOIICHICRRHORORROI:()F");'49|invokeinterface\s+#162,\s+1\s+// InterfaceMethod ' + (Q "$hud.HORHICIIHOOROHORCHOICHCRRIHOCO:()F");'54|iload_2';'55|invokeinterface\s+#161,\s+5\s+// InterfaceMethod ' + (Q "$hud.$name`:$renderDescriptor")) 290 298
Check 'display-mode-selects-preview-or-live' display $name $renderDescriptor @('17|ifeq\s+21';'20|return';'21|iload\s+4';'23|ifeq\s+34';'30|invokevirtual\s+#79\s+// Method ' + (Q "$name`:(L$renderEvent;FF)V");'33|return';'112|invokevirtual\s+#76\s+// Method ' + (Q "CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC:$liveDescriptor")) 86 105
Check 'live-rgb-read-at-current-x-plus-row-y' display 'CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC' $liveDescriptor @('49|ifeq\s+216';'65|ifeq\s+84';'75|fload_2';'76|fload_3';'77|fadd';'78|invokevirtual\s+#72\s+// Method ' + (Q "$($byAlias.colorSetting.owner).RCOROIRCCIOOIOHIOICHOHIHCRIRRO:(F)F");'98|fstore\s+6';'125|fadd';'126|invokevirtual\s+#73\s+// Method ' + (Q "$($byAlias.colorSetting.owner).ROOHICICCOOOCHOHCCRCCIRHCHOHCI:(F)F");'146|fstore\s+7';'173|fadd';'174|invokevirtual\s+#74\s+// Method ' + (Q "$($byAlias.colorSetting.owner).RRIRRIHICRHRRHORRCIRIRRCRHHROR:(F)F");'191|fstore\s+8') 148 154
Check 'live-entry-draw-is-matrix-x-yplus9-rgb' display 'CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC' $liveDescriptor @('193|aload\s+5';'195|aload_1';'196|fload_2';'197|fload_3';'198|ldc\s+#4\s+// float 9.0f';'200|fadd';'201|fload\s+6';'203|fload\s+7';'205|fload\s+8';'207|invokeinterface\s+#109,\s+7\s+// InterfaceMethod ' + (Q "$entryOwner.$name`:(L$matrix;FFFFF)V")) 148 154
Check 'red-channel-normalized' colorSetting 'RCOROIRCCIOOIOHIOICHOHIHCRIRRO' '(F)F' @('8|bipush\s+16';'10|ishr';'11|sipush\s+255';'14|iand';'15|i2f';'16|ldc\s+#6\s+// float 255.0f';'18|fdiv') 257 259
Check 'green-channel-normalized' colorSetting 'ROOHICICCOOOCHOHCCRCCIRHCHOHCI' '(F)F' @('8|bipush\s+8';'10|ishr';'11|sipush\s+255';'14|iand';'15|i2f';'16|ldc\s+#6\s+// float 255.0f';'18|fdiv') 261 263
Check 'blue-channel-normalized' colorSetting 'RRIRRIHICRHRRHORRCIRIRRCRHHROR' '(F)F' @('8|sipush\s+255';'11|iand';'12|i2f';'13|ldc\s+#6\s+// float 255.0f';'15|fdiv') 265 267
Check 'row-step-and-height-retain-original-difference' display 'CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC' $liveDescriptor @('329|fload_3';'330|ldc\s+#7\s+// float 19.0f';'332|fadd';'333|fstore_3';'347|invokeinterface\s+#118,\s+1\s+// InterfaceMethod java/util/List.size:\(\)I';'353|ldc\s+#5\s+// float 16.0f';'355|fmul';'356|invokevirtual\s+#83\s+// Method OHICCRROROHOORIOHHOIHIHHIRCOHC:\(FF\)V') 162 165
Check 'text-color-separate-optional-provider' display 'CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC' $liveDescriptor @('234|invokeinterface\s+#110,\s+1\s+// InterfaceMethod ' + (Q "$entryOwner.CRHHHCOHROORHROHRIRHHRIRORRHCR:()Ljava/util/Optional;");'250|ifnull\s+329';'253|invokestatic\s+#66\s+// Method ' + (Q "$($byAlias.facade.owner).OHHIIRHIHORROIHCOCCRIHCRRHRCHC:()Ljava/util/Optional;");'256|invokedynamic\s+#121,\s+0\s+// InvokeDynamic #2:apply:\(\)Ljava/util/function/Function;';'264|ldc\s+#1\s+// int 16777215';'318|iconst_1') 155 160
Check 'text-provider-receives-white-default' display 'CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC' "(L$($byAlias.textColor.owner);)Ljava/lang/Integer;" @('0|aload_0';'1|ldc\s+#1\s+// int 16777215';'3|invokeinterface\s+#107,\s+2\s+// InterfaceMethod ' + (Q "$($byAlias.textColor.owner).getBossTextColor:(I)I");'8|invokestatic\s+#97\s+// Method java/lang/Integer.valueOf:\(I\)Ljava/lang/Integer;';'11|areturn') 155 159
Check 'default-text-provider-passthrough' textColor 'getBossTextColor' '(I)I' @('0|iload_1';'1|ireturn') 27 29
Check 'version-color-default' module '<clinit>' '()V' @('29|iconst_1';'30|if_icmpgt\s+38';'33|ldc\s+#1\s+// int -898574';'38|iconst_m1';'39|putstatic\s+#36\s+// Field HCOHCIROHOCOOIIOIOIORHOHIRIRHH:I') 28 29
Check 'preview-full-fill-is-constant-not-live-health' display $name "(L$renderEvent;FF)V" @('113|sipush\s+182';'116|istore\s+7';'121|fconst_1';'122|iload\s+7';'124|iconst_1';'125|iadd';'126|i2f';'127|fmul';'128|f2i';'129|istore\s+9';'200|bipush\s+79';'202|iload\s+9';'204|iconst_5';'205|iload\s+5';'207|invokestatic\s+#68\s+// Method .*CIOOHHCHIIHOOIIRRIIHHRCOICOIOC:.*;FFIIIII\)V') 107 128
$fontOwner = 'com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO'
Check 'live-text-bridge-receives-component-centeredxy-color-shadow' display 'CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC' $liveDescriptor @('310|aload_1';'311|aload\s+6';'313|fload\s+9';'315|fload_3';'316|iload\s+7';'318|iconst_1';'319|invokeinterface\s+#103,\s+7\s+// InterfaceMethod ' + (Q "$fontOwner.$name`:(L$matrix;Lnet/kyori/adventure/text/Component;FFIZ)F")) 155 160
$callback = Get-Method module $name "(L$eventOwner;)V"
$moduleText = Get-Content (Join-Path $out 'evidence/module.javap.txt') -Raw
$bootstrapHandle = '#68 REF_invokeVirtual ' + $module + '.' + $name + ':(L' + $eventOwner + ';)V'
$checks.Add([ordered]@{id='callback-shape-and-original-bootstrap-handle';kind='method-shape';passed=($callback.instructions.Count -eq 4 -and $moduleText.Contains($bootstrapHandle));owner=$module;member=$name;descriptor="(L$eventOwner;)V";instructionCount=$callback.instructions.Count;bootstrapIndex=0;bootstrapHandle=$bootstrapHandle;source=$byAlias.module.source;sourceStart=40;sourceEnd=45})
$entryMethods = $methodSets.entry
$checks.Add([ordered]@{id='entry-draw-is-abstract-no-health-parameter';kind='method-shape';passed=([bool]((Get-Method entry $name "(L$matrix;FFFFF)V").body -cmatch 'ACC_ABSTRACT') -and (Get-Method entry $name "(L$matrix;FFFFF)V").instructions.Count -eq 0);owner=$entryOwner;member=$name;descriptor="(L$matrix;FFFFF)V";source=$byAlias.entry.source;sourceStart=10;sourceEnd=27})
$directEntryCalls = @($methodSets.display | ForEach-Object { $_.instructions } | Where-Object { $_.instruction -cmatch ('// InterfaceMethod ' + (Q ($entryOwner + '.'))) })
$healthNames = @('HOROCIIORHOIRHORHHCHOIIRHHHCRH','ROCIOHROHCRIHOCCHRHCRIRIIRIOII','RHRIIIOICIOOICOHOIHHIIRORHORIR')
$healthCalls = @($directEntryCalls | Where-Object { $instruction = $_.instruction; @($healthNames | Where-Object { $instruction.Contains($entryOwner + '.' + $_ + ':') }).Count -gt 0 })
$checks.Add([ordered]@{id='display-does-not-call-entry-float-accessors';kind='bounded-absence';passed=($healthCalls.Count -eq 0 -and $methodSets.display.Count -eq 11 -and $directEntryCalls.Count -eq 7);owner=$byAlias.display.owner;parsedMethodCount=$methodSets.display.Count;directEntryCallCount=$directEntryCalls.Count;scope='all 11 captured display methods, seven direct entry interface calls only';matchingCalls=$healthCalls;notProven='Meaning of float accessors, bridge implementation health calculation, reflective/external dispatch'})
$references = @(Import-Csv (Join-Path $out 'evidence/references.selected.csv'))
$eventNews = @($references | Where-Object { $_.target_owner -ceq $eventOwner -and $_.opcode -eq 'new' })
$entryImplementors = @(Import-Csv (Join-Path $out 'evidence/inheritance.selected.csv') | Where-Object { $_.target -ceq $entryOwner -and $_.kind -eq 'implements' })
$checks.Add([ordered]@{id='retained-index-boundaries';kind='index-observation';passed=($eventNews.Count -eq 0 -and $entryImplementors.Count -eq 0);directEventNewSites=$eventNews.Count;directEntryImplementors=$entryImplementors.Count;scope='hash-pinned complete existing reference/inheritance indexes; not reflective, injected, transformed or external code'})
$manifestInputs = @(Get-Content (Join-Path $out 'evidence/input-manifest.json') -Raw | ConvertFrom-Json)
$inputChecks = foreach ($item in $manifestInputs) { [ordered]@{path=$item.path;passed=((Get-FileHash $item.path -Algorithm SHA256).Hash.ToLowerInvariant() -ceq $item.sha256)} }
$checks.Add([ordered]@{id='input-manifest-still-matches';kind='input-integrity';passed=(@($inputChecks | Where-Object passed -eq $false).Count -eq 0);inputs=@($inputChecks)})
$failures = @($checks | Where-Object passed -eq $false)
$instructionChecks = @($checks | Where-Object kind -eq 'method-instructions' | ForEach-Object { $_.instructions })
$summary = [ordered]@{status=if($failures.Count -eq 0){'PASS'}else{'FAIL'};originalJarSha256=$expectedJar;ownerCount=$owners.Count;assertionGroups=$checks.Count;instructionAssertions=$instructionChecks.Count;failedGroups=$failures.Count;runtimeActivationProven=$false;targetExecution=$false;checks=@($checks)}
$summary | ConvertTo-Json -Depth 12 | Set-Content -Encoding utf8 (Join-Path $out 'evidence/static-assertions.json')
$inventory = @(Get-ChildItem -LiteralPath $out -Recurse -File | Where-Object { $_.FullName -ne (Join-Path $out 'verified-inventory.json') } | Sort-Object FullName | ForEach-Object { [ordered]@{path=[IO.Path]::GetRelativePath($out,$_.FullName).Replace('\','/');bytes=$_.Length;sha256=(Get-FileHash -LiteralPath $_.FullName -Algorithm SHA256).Hash.ToLowerInvariant()} })
$totalBytes = 0L
foreach ($fileRow in $inventory) { $totalBytes += [long]$fileRow.bytes }
[ordered]@{status=$summary.status;scope='attempt-02 only; inventory excludes itself';fileCount=$inventory.Count;totalBytes=$totalBytes;files=$inventory} | ConvertTo-Json -Depth 5 | Set-Content -Encoding utf8 (Join-Path $out 'verified-inventory.json')
$readBack = Get-Content (Join-Path $out 'verified-inventory.json') -Raw | ConvertFrom-Json
foreach ($fileRow in $readBack.files) {
    $path = Join-Path $out $fileRow.path
    if ((Get-Item $path).Length -ne $fileRow.bytes -or (Get-FileHash $path -Algorithm SHA256).Hash.ToLowerInvariant() -cne $fileRow.sha256) { throw "Inventory read-back failed: $($fileRow.path)" }
}
[ordered]@{status=$summary.status;ownerCount=$owners.Count;assertionGroups=$checks.Count;instructionAssertions=$instructionChecks.Count;failedGroups=$failures.Count;inventoryFiles=$inventory.Count;inventoryReadBackVerified=$true;failedIds=@($failures | ForEach-Object { $_.id })} | ConvertTo-Json
if ($failures.Count -gt 0) { throw "Static verification failed: $($failures.id -join ', ')" }
