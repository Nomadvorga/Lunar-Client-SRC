$ErrorActionPreference = 'Stop'
$owned = [IO.Path]::GetFullPath($PSScriptRoot)
$evidence = Join-Path $owned 'evidence'
$encoding = [Text.UTF8Encoding]::new($false)
$manifest = Get-Content -LiteralPath (Join-Path $evidence 'input-manifest.json') -Raw | ConvertFrom-Json
$resources = Get-Content -LiteralPath (Join-Path $evidence 'archive-resources.json') -Raw | ConvertFrom-Json
$checks = [Collections.Generic.List[object]]::new()
$selected = [Collections.Generic.List[object]]::new()
function Add-Check([string]$Id, [bool]$Passed, [string]$Detail) {
    $checks.Add([ordered]@{ id = $Id; passed = $Passed; detail = $Detail })
}
function Get-Method([string]$Role, [string]$Name, [string]$Descriptor) {
    $original = @($manifest.originalClasses | Where-Object { $_.role -eq $Role })
    if ($original.Count -ne 1) { throw "Expected exactly one class for $Role" }
    $owner = $original[0].owner
    $lines = [IO.File]::ReadAllLines((Join-Path $evidence ($Role + '.javap.txt')))
    for ($i = 0; $i -lt $lines.Length - 1; $i++) {
        $header = $lines[$i]
        if ($header -notmatch '^  (public|private|protected) .*\(' -and $header -ne '  static {};') { continue }
        if ($lines[$i + 1] -ne ('    descriptor: ' + $Descriptor)) { continue }
        if ($header -eq '  static {};') { $foundName = '<clinit>' }
        else {
            $match = [regex]::Match($header, '([^\s(]+)\(')
            $foundName = $match.Groups[1].Value
            if ($foundName -eq $owner.Replace('/', '.')) { $foundName = '<init>' }
        }
        if ($foundName -ne $Name) { continue }
        $end = $i + 2
        while ($end -lt $lines.Length) {
            if ($lines[$end] -match '^  (public|private|protected) .*\(' -or $lines[$end] -eq '  static {};' -or $lines[$end] -eq '}') { break }
            $end++
        }
        $block = $lines[$i..($end - 1)]
        $instructions = @($block | ForEach-Object {
            $instruction = [regex]::Match($_, '^\s+(\d+): ([a-z][a-z0-9_]*)(?:\s+(.*))?$')
            if ($instruction.Success) {
                [ordered]@{ offset = [int]$instruction.Groups[1].Value; opcode = $instruction.Groups[2].Value; operands = $instruction.Groups[3].Value }
            }
        })
        $method = [ordered]@{ role = $Role; owner = $owner; name = $Name; descriptor = $Descriptor; evidence = ('evidence/' + $Role + '.javap.txt'); evidenceFirstLine = $i + 1; evidenceLastLine = $end; instructions = $instructions; text = ($block -join "`n") }
        $selected.Add($method)
        return $method
    }
    throw "Method not found: $Role $Name$Descriptor"
}
function At([object]$Method, [int]$Offset, [string]$Opcode, [string]$Operand = '') {
    $instruction = @($Method.instructions | Where-Object { $_.offset -eq $Offset })
    $passed = $instruction.Count -eq 1 -and $instruction[0].opcode -ceq $Opcode -and $instruction[0].operands.Contains($Operand)
    Add-Check ($Method.role + ':' + $Method.name + '@' + $Offset) $passed ($Opcode + ' ' + $Operand)
}
$classByRole = @{}
foreach ($original in $manifest.originalClasses) { $classByRole[$original.role] = $original.owner }
$identifier = $classByRole['identifier-bridge']
$event = 'com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO/OICHIRCRICRRCCOCCIRIIOCOOHOHCR'
$stage = 'com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'
$options = 'com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'
$world = 'com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO'
$base = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC'
$ctor = Get-Method 'motion-module' '<init>' '()V'
$onEvent = Get-Method 'motion-module' 'CRIHCRIRROOHHOHCCHOCIICHHIRRHR' ('(L' + $event + ';)V')
$recognized = Get-Method 'motion-module' 'RCOHIOORROROIOHCOOIHIRIORCRRII' '()Z'
$disable = Get-Method 'motion-module' 'HIHIOORROORIICRIHCRIIHRRHIRHOR' '(Z)V'
$apply = Get-Method 'motion-module' 'IIOIIHIICRCHCIHHRHOROIROCHOCIO' '()V'
$optionBinding = Get-Method 'motion-module' 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC' ('(L' + $options + ';)V')
$onValue = Get-Method 'motion-module' 'OCOCOCCRHCHOHCCHOROCHRHOIIIIRR' '(Ljava/lang/Integer;)V'
$onType = Get-Method 'motion-module' 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC' ('(L' + $classByRole['motion-type'] + ';)V')
$uniform = Get-Method 'motion-module' 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC' ('(FL' + $stage + ';)V')
$types = Get-Method 'motion-type' '<clinit>' '()V'
$dispatch = Get-Method 'enabled-dispatch' 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC' ('(L' + $base + ';Z)V')
$worldRef = Get-Method 'world-reference' 'HIRRCRCOOCOCCIIHOOIOCCIICIRROO' ('()L' + $world + ';')
$particleCtor = Get-Method 'particle-definition' '<init>' '()V'
$particleStatic = Get-Method 'particle-definition' '<clinit>' '()V'
$particleSetter = Get-Method 'particle-definition' 'CHHOCHRCRRORIOIHOOCCCHIHRIHROC' ('(L' + $identifier + ';)V')
$identifierFactory = Get-Method 'identifier-bridge' 'create' ('(Ljava/lang/String;Ljava/lang/String;)L' + $identifier + ';')

At $ctor 12 'iconst_5'
At $ctor 16 'iconst_1'
At $ctor 20 'bipush' '10'
At $ctor 38 'getstatic' '.V3:'
At $ctor 51 'invokedynamic' 'InvokeDynamic #0:accept:'
At $ctor 56 'invokevirtual' 'handle:(Ljava/lang/Class;Ljava/util/function/Consumer;)V'
At $onValue 1 'iconst_1'
At $onValue 2 'putfield' 'ROCHOIOCCHHCHOICCRRRIOCIHOCRHO:Z'
At $onValue 9 'invokeinterface' 'bridge$getCurrentScreen:'
At $onValue 14 'ifnonnull' '21'
At $onValue 18 'invokevirtual' 'IIOIIHIICRCHCIHHRHOROIROCHOCIO:()V'
At $onType 1 'iconst_1'
At $onType 2 'putfield' 'ROCHOIOCCHHCHOICCRRRIOCIHOCRHO:Z'
At $onType 14 'ifnonnull' '21'
At $onType 18 'invokevirtual' 'IIOIIHIICRCHCIHHRHOROIROCHOCIO:()V'
At $optionBinding 28 'invokedynamic' 'InvokeDynamic #2:accept:'
At $optionBinding 33 'invokevirtual' 'HRIOHIIRHHRHHCRORHHIIIICCRRICC:'
At $optionBinding 42 'invokedynamic' 'InvokeDynamic #3:accept:'
At $optionBinding 47 'invokevirtual' 'HRIOHIIRHHRHHCRORHHIIIICCRRICC:'
At $onEvent 45 'getfield' 'ROCHOIOCCHHCHOICCRRRIOCIHOCRHO:Z'
At $onEvent 48 'ifne' '62'
At $onEvent 52 'ifnonnull' '89'
At $onEvent 56 'invokevirtual' 'RCOHIOORROROIOHCOOIHIRIORCRRII:()Z'
At $onEvent 59 'ifne' '89'
At $onEvent 66 'ifne' '85'
At $onEvent 78 'invokevirtual' 'HRHHOCROHHIOHRRHIHRICRIOORICRO:()Z'
At $onEvent 81 'ifeq' '85'
At $onEvent 84 'return'
At $onEvent 86 'invokevirtual' 'IIOIIHIICRCHCIHHRHOROIROCHOCIO:()V'
At $apply 0 'invokestatic' 'HIRRCRCOOCOCCIIHOOIOCCIICIRROO:'
At $apply 3 'ifnonnull' '7'
At $apply 6 'return'
At $apply 8 'iconst_0'
At $apply 9 'putfield' 'ROCHOIOCCHHCHOICCRRRIOCIHOCRHO:Z'
At $apply 13 'invokevirtual' 'RCOHIOORROROIOHCOOIHIRIORCRRII:()Z'
At $apply 16 'ifne' '65'
At $apply 30 'ldc' 'shaders/post/lunar_motionblur.json'
At $apply 37 'ldc' 'shaders/post/lunar_motionblur_core.json'
At $apply 44 'ldc' 'lunar_motionblur_core'
At $apply 49 'invokeinterface' 'bridge$loadPostEffectShader:'
At $apply 59 'ldc' 'Loading Motion Shader'
At $apply 64 'return'
At $apply 81 'fdiv'
At $apply 90 'getstatic' '.V1:'
At $apply 112 'ldc' '100.0f'
At $apply 115 'ldc' '3.0f'
At $apply 119 'ldc' '0.01f'
At $apply 133 'getstatic' '.V2:'
At $apply 145 'ldc' '0.99f'
At $apply 150 'fsub'
At $apply 168 'ifnull' '202'
At $apply 185 'invokeinterface' 'bridge$listShaders:()Ljava/util/List;'
At $apply 192 'invokedynamic' 'InvokeDynamic #1:accept:'
At $apply 197 'invokeinterface' 'java/util/List.forEach:'
Add-Check 'ioexception-range' ($apply.text -match '\s19\s+54\s+57\s+Class java/io/IOException') 'Exception handler covers [19,54), target 57; handler returns at 64.'
At $recognized 9 'invokeinterface' 'bridge$isShaderActive:()Z'
At $recognized 31 'ifnonnull' '36'
At $recognized 57 'ldc' 'minecraft:shaders/post/lunar_motionblur.json'
At $recognized 66 'ldc' 'minecraft:shaders/post/lunar_motionblur_core.json'
At $recognized 75 'ldc' 'minecraft:lunar_motionblur_core'
At $recognized 84 'ldc' 'minecraft:lunar_motionblur_core_v1_12_5'
At $disable 1 'ifne' '35'
At $disable 13 'invokeinterface' 'bridge$isShaderActive:()Z'
At $disable 18 'ifeq' '35'
At $disable 30 'invokeinterface' 'bridge$stopUseShader:()V'
Add-Check 'disable-no-owner-check' ($disable.text -notmatch 'RCOHIOORROROIOHCOOIHIRIORCRRII|bridge\$getShaderGroupName|bridge\$getShaderGroup:') 'Disable hook has only boolean and shader-active gates; no recognized-name call.'
At $dispatch 321 'ifeq' '524'
At $dispatch 378 'invokeinterface' 'updateEnabled:()V'
At $dispatch 384 'iload_2'
At $dispatch 385 'invokeinterface' 'HIHIOORROORIICRIHCRIIHRRHIRHOR:(Z)V'
At $worldRef 0 'getstatic' 'RHHRHCIHOHICCRCRRCIOOCIHOCOCII:Z'
At $worldRef 3 'ifeq' '8'
At $worldRef 6 'aconst_null'
At $worldRef 11 'invokeinterface' 'bridge$getWorld:'
At $uniform 6 'ldc' 'Phosphor'
At $uniform 8 'invokeinterface' 'bridge$getShaderUniform:'
At $uniform 15 'ifnull' '40'
At $uniform 30 'getfield' '.id:I'
At $uniform 33 'i2f'
At $uniform 34 'fconst_0'
At $uniform 35 'invokeinterface' 'bridge$set:(FFF)V'
At $types 9 'iconst_0'
At $types 25 'iconst_1'
At $types 41 'iconst_2'
At $particleCtor 18 'getstatic' 'CHRIHCCHOCHCOIHROOCHOOIIRHRIOR:'
At $particleCtor 21 'putfield' 'texture:'
At $particleStatic 10 'ldc' 'String lunar'
At $particleStatic 12 'ldc' 'particles/textures/default_particles.webp'
At $particleStatic 14 'invokestatic' 'create:(Ljava/lang/String;Ljava/lang/String;)'
At $particleStatic 17 'invokestatic' 'CHHOCHRCRRORIOIHOOCCCHIHRIHROC:'
At $particleSetter 1 'putstatic' 'CHRIHCCHOCHCOIHROOCHOOIIRHRIOR:'
Add-Check 'particle-setter-store-only' ($particleSetter.instructions.Count -eq 3) 'Default setter consists of aload_0, putstatic, return.'
At $identifierFactory 0 'new'
At $identifierFactory 4 'invokespecial'
At $identifierFactory 7 'athrow'

$moduleText = Get-Content -LiteralPath (Join-Path $evidence 'motion-module.javap.txt') -Raw
Add-Check 'value-bootstrap-target' ($moduleText.Contains('REF_invokeVirtual ' + $classByRole['motion-module'] + '.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR:(Ljava/lang/Integer;)V')) 'Bootstrap #2 implementation handle binds the value callback.'
Add-Check 'type-bootstrap-target' ($moduleText.Contains('REF_invokeVirtual ' + $classByRole['motion-module'] + '.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC:(L' + $classByRole['motion-type'] + ';)V')) 'Bootstrap #3 implementation handle binds the type callback.'
Add-Check 'particle-default-archive-absent' (@($resources.exactChecks | Where-Object { $_.entry -eq 'assets/lunar/particles/textures/default_particles.webp' -and -not $_.present }).Count -eq 1) 'Exact requested particle asset absent in original archive.'
Add-Check 'archive-motion-text-resource-count' ($resources.copiedTextResources.Count -eq 13) '13 original motion-blur text resources copied byte-for-byte.'
foreach ($resource in $resources.copiedTextResources) {
    $actual = (Get-FileHash -LiteralPath (Join-Path $owned $resource.output) -Algorithm SHA256).Hash.ToLowerInvariant()
    Add-Check ('resource-hash:' + $resource.entry) ($actual -ceq $resource.sha256) $resource.sha256
}
$post = Get-Content -LiteralPath (Join-Path $evidence 'resources/assets/minecraft/shaders/post/lunar_motionblur.json') -Raw | ConvertFrom-Json
Add-Check 'legacy-post-first-program' ($post.passes[0].name -ceq 'lunar_motionblur') 'Legacy post resource names the archived lunar_motionblur program.'
$shader = Get-Content -LiteralPath (Join-Path $evidence 'resources/assets/minecraft/shaders/program/lunar_motionblur_core.fsh') -Raw
Add-Check 'archived-shader-mode-branches' ($shader.Contains('Phosphor.g == 0') -and $shader.Contains('Phosphor.g == 1') -and $shader.Contains('float factor = Phosphor.r')) 'Archived core fragment program consumes first component as factor, second as mode.'

$methodMap = @($selected | ForEach-Object {
    [ordered]@{ role = $_.role; owner = $_.owner; name = $_.name; descriptor = $_.descriptor; evidence = $_.evidence; evidenceFirstLine = $_.evidenceFirstLine; evidenceLastLine = $_.evidenceLastLine; instructions = $_.instructions }
})
[IO.File]::WriteAllText((Join-Path $evidence 'method-map.json'), (($methodMap | ConvertTo-Json -Depth 10) + "`n"), $encoding)
$failed = @($checks | Where-Object { -not $_.passed })
$result = [ordered]@{ kind = 'static-saved-disassembly-assertions'; selectedMethods = $selected.Count; totalChecks = $checks.Count; passed = $checks.Count - $failed.Count; failed = $failed.Count; targetExecuted = $false; caveat = 'Assertions validate saved original-bytecode offsets/operands and resource evidence. They do not execute the client, verify provider transformations, or certify runtime activation.'; checks = @($checks.ToArray()) }
[IO.File]::WriteAllText((Join-Path $evidence 'verification.json'), (($result | ConvertTo-Json -Depth 10) + "`n"), $encoding)
Write-Output ([pscustomobject]$result | Select-Object kind, selectedMethods, totalChecks, passed, failed, targetExecuted | ConvertTo-Json)
if ($failed.Count -ne 0) { throw ('Static evidence checks failed: ' + (($failed | ForEach-Object { $_.id }) -join ', ')) }
