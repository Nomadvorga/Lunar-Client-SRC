param([string]$RepositoryRoot = 'D:/projects/Lunar-client-crack')
$ErrorActionPreference = 'Stop'
$out = $PSScriptRoot
$manifest = Get-Content -Raw -LiteralPath (Join-Path $out 'evidence/input-manifest.json') | ConvertFrom-Json
$measurements = Get-Content -Raw -LiteralPath (Join-Path $out 'evidence/reference-measurements.json') | ConvertFrom-Json
$indexReport = Get-Content -Raw -LiteralPath (Join-Path $RepositoryRoot 'fabric-mod/build/deobfuscation/bytecode/report.json') | ConvertFrom-Json
$jarInput = @($manifest.inputs | Where-Object path -eq 'lunar-original.jar')[0]
$refInput = @($manifest.inputs | Where-Object path -eq 'fabric-mod/build/deobfuscation/bytecode/references.csv')[0]
if ($jarInput.sha256 -ne $indexReport.input.sha256) { throw 'JAR/index input mismatch' }
if ($refInput.sha256 -ne $indexReport.artifacts.'references.csv'.sha256) { throw 'Reference index hash mismatch' }
if (!$indexReport.complete -or $indexReport.prefixes.Count -ne 0 -or $indexReport.counters.failed -ne 0) { throw 'Whole-JAR index is incomplete' }
$owners = @{}
foreach ($entry in $manifest.classes) { $owners[$entry.label] = $entry.owner }
$methodFacts = [System.Collections.Generic.List[object]]::new()
function Add-MethodFact([string]$label, [string]$name, [string]$descriptor, [int[]]$offsets, [string]$meaning, [int[]]$sourceLines) {
    $text = Get-Content -Raw -LiteralPath (Join-Path $out "evidence/$label.javap.txt")
    $all = [regex]::Matches($text, '(?ms)^  ([^\r\n]+);\r?\n    descriptor: ([^\r\n]+)\r?\n    Code:\r?\n(.*?)(?=^  \S|^\})')
    $matches = @($all | Where-Object {
        $decl = $_.Groups[1].Value
        $methodName = ([regex]::Match($decl, '([^ .(]+)\(')).Groups[1].Value
        if ($decl.Contains($owners[$label].Replace('/','.') + '(')) { $methodName = '<init>' }
        $methodName -eq $name -and $_.Groups[2].Value -eq $descriptor
    })
    if ($matches.Count -ne 1) { throw "Expected one exact method: $label $name $descriptor; got $($matches.Count)" }
    $body = $matches[0].Groups[3].Value.TrimEnd()
    foreach ($offset in $offsets) {
        if ($body -notmatch "(?m)^\s+$($offset):\s") { throw "Missing bytecode offset $label $name $offset" }
    }
    $methodFacts.Add([ordered]@{label=$label;owner=$owners[$label];name=$name;descriptor=$descriptor;offsets=$offsets;meaning=$meaning;source="sources/$label.java.txt";sourceLines=$sourceLines;disassembly="evidence/$label.javap.txt";body=$body})
}
Add-MethodFact 'overlay' 'IHCRRIIOHHHCOROCCORCHHRIIRROIR' '()Z' @(1,4,8,11,17,20,24,25) 'Overlay enabled AND disableDamageOverlay effective Boolean.' @(107,327,328)
Add-MethodFact 'hit_color' 'HIICRROROOHOHROORCHHCIIRRCIORC' '(I)I' @(5,9,16,20,25,28,31,33,40,44,47,51,53,56) 'Input int fallback; Overlay suppression wins before HIT_COLOR enabled guard.' @(42,59)
foreach ($name in @('RCOROIRCCIOOIOHIOICHOHIHCRIRRO','ROOHICICCOOOCHOHCCRCCIRHCHOHCI','RRIRRIHICRHRRHORRCIRIRRCRHHROR','HCIOHOHIHCHRRCORCCHRICCRRHICII')) {
    Add-MethodFact 'hit_color' $name '(F)F' @(9,12,15,16,18,21,24,25,30,31,34) 'Overlay suppression wins; first three helpers return 1f, last returns 0f; otherwise disabled module preserves caller float and enabled uses setting sample 0f.' @(67,105)
}
Add-MethodFact 'hit_color' 'HRRIHOCIICCRHRCOCHCCRHOOCCHCOH' '()I' @(1,4,12,22,29,38,42,47,50) 'Private transformed-color calculation; its disabled fallback is downstream of public enable guard, not public disabled output.' @(61,65)
$eventCallbackDescriptor = '(L' + $owners.glint_event + ';)V'
Add-MethodFact 'hit_color' 'HRIIORRRCCIIHRRIOHOHHIHROCIOHI' $eventCallbackDescriptor @(1,4,7,11,14,18,21,27,34,39,44,48,55,60,63) 'Cancellation requires EQUIPPED_ARMOR, non-null entity, shouldColorArmor and positive hurt/death time. No isEnabled check inside this callback body.' @(30,35)
Add-MethodFact 'hurt_cam' 'IHHORIOHRRIOROCHHRCOICOCHIOHHO' '()F' @(0,11,14,26,29,32,35,38,52,55,61,66) 'Supporting baseline only: intensity defaults to 1f, then enabled-module disable/intensity selection. No explicit caller found in main-JAR index.' @(43,49)
Add-MethodFact 'glint_event' 'COCRRRICRRROHHRROIIHOCRCICIRRH' ('()L' + $owners.glint_kind + ';') @(1,4) 'Reads enum field set from constructor argument 1.' @(31,34)
Add-MethodFact 'glint_event' 'CHIICOIHCROIIOIICRCHCCHORROIIC' '()Lcom/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/RRHICHRIRRRCORIIIOICHIOIROCCRO/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;' @(1,4) 'Reads entity field set from constructor argument 4.' @(47,50)
foreach ($ctor in $measurements.glintEventExplicitConstructors) {
    $label = if ($ctor.source_class -eq $owners.held_cosmetic) { 'held_cosmetic' } else { 'cosmetic' }
    $sourceLines = if ($label -eq 'held_cosmetic') { @(179,191) } elseif ($ctor.source_method -eq 'IROOICRHIOHHCHCHOCCRCROCRRCOHR') { @(167,170) } else { @(269,272) }
    Add-MethodFact $label $ctor.source_method $ctor.source_descriptor @(4,7,8,9,10,11,12,15) 'Concrete event arguments: ITEM, null IntConsumer, null model, null entity, null item-state, supplied matrix/context.' $sourceLines
}
$lambdaRelative = 'fabric-mod/docs/generated/lambda-links/invokedynamic-sites.csv'
$lambdaFile = Join-Path $RepositoryRoot $lambdaRelative
$allLambdas = @(Import-Csv -LiteralPath $lambdaFile)
$chosenLambdas = @($allLambdas | Where-Object {
    $_.source_class -eq $owners.hit_color -or
    ($_.source_class -eq $owners.held_cosmetic -and $_.offset -eq '706') -or
    ($_.source_class -eq $owners.cosmetic -and $_.target_owner -eq $owners.cosmetic -and $_.target_name -in @('IROOICRHIOHHCHCHOCCRCROCRRCOHR','HRIIORRRCCIIHRRIOHOHHIHROCIOHI'))
})
$chosenLambdas | Export-Csv -NoTypeInformation -Encoding utf8 (Join-Path $out 'evidence/selected-lambda-links.csv')
$semanticChecks = [System.Collections.Generic.List[string]]::new()
$factories = @($methodFacts | Where-Object { $_.label -in @('held_cosmetic','cosmetic') })
if ($factories.Count -ne 3) { throw 'Expected exactly three reviewed glint factories' }
foreach ($factory in $factories) {
    if ($factory.body -notmatch '(?m)^\s+4:\s+getstatic[^\r\n]+\.ITEM:') { throw "Factory is not ITEM: $($factory.name)" }
    foreach ($offset in @(7,8,9,10)) {
        if ($factory.body -notmatch "(?m)^\s+$($offset):\s+aconst_null\s*$") { throw "Factory null argument differs: $($factory.name):$offset" }
    }
    $semanticChecks.Add("$($factory.label).$($factory.name): ITEM at 4; null arguments 2-5 at 7-10")
}
$intFact = @($methodFacts | Where-Object name -eq 'HIICRROROOHOHROORCHHCIIRRCIORC')[0]
foreach ($pattern in @('25:\s+invokevirtual[^\r\n]+IHCRRIIOHHHCOROCCORCHHRIIRROIR:\(\)Z','28:\s+ifeq\s+34','31:\s+ldc[^\r\n]+int -16777216','44:\s+invokevirtual[^\r\n]+isEnabled:\(\)Z','47:\s+ifne\s+52','50:\s+iload_0','51:\s+ireturn')) {
    if ($intFact.body -notmatch $pattern) { throw "Int-gate operand check failed: $pattern" }
}
$semanticChecks.Add('Public int helper: Overlay early return precedes HIT_COLOR enabled guard; disabled branch returns caller input')
$callback = @($methodFacts | Where-Object { $_.label -eq 'hit_color' -and $_.name -eq 'HRIIORRRCCIIHRRIOHOHHIHROCIOHI' })[0]
foreach ($pattern in @('7:\s+if_acmpne\s+63','14:\s+ifnull\s+63','27:\s+ifeq\s+63','60:\s+invokevirtual[^\r\n]+setCancelled:\(Z\)V')) {
    if ($callback.body -notmatch $pattern) { throw "Callback operand check failed: $pattern" }
}
$semanticChecks.Add('HIT_COLOR callback: non-armor/null-entity/false-option branches skip cancellation')
if ($chosenLambdas.Count -ne 4 -or @($chosenLambdas | Where-Object target_declaration_status -ne 'EXACT_PHYSICAL_DECLARATION').Count -ne 0) { throw 'Selected lambda links lack exact physical targets' }
$semanticChecks.Add('Four selected lambda implementation handles resolve to exact physical declarations')
$methodFacts | ConvertTo-Json -Depth 8 | Set-Content -Encoding utf8 (Join-Path $out 'evidence/method-facts.json')
$md = [System.Collections.Generic.List[string]]::new()
$md.Add('# Exact original-JAR method evidence')
$md.Add('')
$md.Add('Generated by analyze-evidence.ps1 from retained javap output. Offsets are method-local JVM instruction offsets. Source line numbers refer to unmodified source snapshots and the original paths in input-manifest.json. Aliases are navigation labels only.')
foreach ($m in $methodFacts) {
    $md.Add('')
    $md.Add('## ' + $m.label + ' / ' + $m.name)
    $md.Add('')
    $md.Add('Owner: `' + $m.owner + '`')
    $md.Add('')
    $md.Add('Method: `' + $m.name + $m.descriptor + '`')
    $md.Add('')
    $md.Add('Reviewed offsets: ' + ($m.offsets -join ', ') + '.')
    $md.Add('')
    $md.Add($m.meaning)
    $md.Add('')
    $md.Add('Source: `' + $m.source + '` lines ' + ($m.sourceLines -join ', ') + '; disassembly: `' + $m.disassembly + '`.')
    $md.Add('')
    $md.Add('```text')
    $md.Add($m.body)
    $md.Add('```')
}
$md | Set-Content -Encoding utf8 (Join-Path $out 'evidence/METHODS.md')
[ordered]@{
    status='STATIC_EVIDENCE_VERIFIED'
    jarMatchesWholeJarIndex=$true
    referenceIndexHashMatchesReport=$true
    methodFacts=$methodFacts.Count
    selectedLambdaRows=$chosenLambdas.Count
    semanticOperandChecks=$semanticChecks
    lambdaInput=[ordered]@{path=$lambdaRelative;sha256=(Get-FileHash -LiteralPath $lambdaFile -Algorithm SHA256).Hash.ToLowerInvariant()}
    targetExecution=$false
    network=$false
    interpretation='Method descriptor/offset checks and static deductions only; not runtime tests or class recovery.'
} | ConvertTo-Json -Depth 5 | Set-Content -Encoding utf8 (Join-Path $out 'evidence/verification.json')
Get-Content -Raw -LiteralPath (Join-Path $out 'evidence/verification.json')
