param([string]$Repository = 'D:/projects/Lunar-client-crack')
$ErrorActionPreference = 'Stop'
$utf8 = [System.Text.UTF8Encoding]::new($false)
$manifest = Get-Content -LiteralPath (Join-Path $PSScriptRoot 'evidence/input-manifest.json') -Raw | ConvertFrom-Json
$checks = [System.Collections.Generic.List[object]]::new()
$methods = [System.Collections.Generic.List[object]]::new()
function Check([string]$Id, [bool]$Passed, $Evidence) {
    $checks.Add([ordered]@{ id = $Id; passed = $Passed; evidence = $Evidence })
}
function Hash([string]$Path) { (Get-FileHash -LiteralPath $Path -Algorithm SHA256).Hash.ToLowerInvariant() }
Check 'original-jar-pinned-to-reviewed-input' ((Hash (Join-Path $Repository $manifest.inputJar)) -ceq '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441') $manifest.inputJar
$archive = [System.IO.Compression.ZipFile]::OpenRead((Join-Path $Repository $manifest.inputJar))
try {
    foreach ($class in $manifest.classes) {
        $entry = $archive.GetEntry($class.originalEntry)
        if ($null -eq $entry) { throw "Missing original entry: $($class.originalEntry)" }
        $stream = $entry.Open()
        try { $actual = [System.Convert]::ToHexString([System.Security.Cryptography.SHA256]::HashData($stream)).ToLowerInvariant() }
        finally { $stream.Dispose() }
        Check ($class.label + '-original-class-hash') ($actual -ceq $class.originalClassSha256) $class.originalEntry
        Check ($class.label + '-source-hash') ((Hash (Join-Path $Repository $class.sourcePath)) -ceq $class.sourceSha256) $class.sourcePath
        Check ($class.label + '-javap-output-hash') ((Hash (Join-Path $PSScriptRoot $class.javapPath)) -ceq $class.javapSha256) $class.javapPath
        if ($class.verbosePath) {
            Check ($class.label + '-verbose-output-hash') ((Hash (Join-Path $PSScriptRoot $class.verbosePath)) -ceq $class.verboseSha256) $class.verbosePath
        }
    }
} finally { $archive.Dispose() }
foreach ($baseline in $manifest.baselines) {
    Check ('baseline-' + $baseline.path) ((Hash (Join-Path $Repository $baseline.path)) -ceq $baseline.sha256) $baseline.path
}
function Get-Method([string]$Label, [string]$Name, [string]$Descriptor) {
    $class = @($manifest.classes | Where-Object label -CEQ $Label)
    if ($class.Count -ne 1) { throw "Non-unique class label: $Label" }
    $text = Get-Content -LiteralPath (Join-Path $PSScriptRoot $class[0].javapPath) -Raw
    $pattern = '(?ms)^  (?<header>[^\r\n]*\([^\r\n]*\);)\r?\n    descriptor: (?<descriptor>[^\r\n]+)\r?\n    Code:\r?\n(?<code>.*?)(?=^  \S|\z)'
    $found = @([regex]::Matches($text, $pattern) | Where-Object {
        $_.Groups['descriptor'].Value -ceq $Descriptor -and $_.Groups['header'].Value -cmatch ('(?:^|\s)' + [regex]::Escape($Name) + '\(')
    })
    if ($found.Count -ne 1) { throw "Expected one method: $Label $Name $Descriptor; found $($found.Count)" }
    $instructions = [ordered]@{}
    foreach ($line in ($found[0].Groups['code'].Value -split "`n")) {
        if ($line -match '^\s*(\d+):\s*(.*)\r?$') { $instructions[$Matches[1]] = $Matches[2].Trim() }
    }
    $method = [ordered]@{
        owner = $class[0].owner
        name = $Name
        descriptor = $Descriptor
        originalClassSha256 = $class[0].originalClassSha256
        javapPath = $class[0].javapPath
        instructions = $instructions
    }
    $methods.Add($method)
    return $method
}
function Steps([string]$Id, $Method, $Expected) {
    $details = @()
    $passed = $true
    foreach ($entry in $Expected.GetEnumerator()) {
        $offset = $entry.Key
        $expectedPattern = [string]$entry.Value
        $actual = [string]$Method.instructions[[string]$offset]
        $matches = $actual -cmatch $expectedPattern
        if (-not $matches) { $passed = $false }
        $details += [ordered]@{ offset = [int]$offset; expectedPattern = $expectedPattern; actual = $actual; passed = $matches }
    }
    Check $Id $passed ([ordered]@{ owner = $Method.owner; name = $Method.name; descriptor = $Method.descriptor; instructions = $details })
}
$prefix = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/'
$outer = $prefix + 'COCRHOOHOCCIIRORRHHCRCHOHHCHCI/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC'
$renderer = $outer + '$CRRRHIIOROHIIOHRHHHRHOHIHCROHC'
$waypoint = $prefix + 'CHRCRHIHIIIHCRIHHOHHCCCHHHICOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
$matrix = 'com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CRIHCRIRROOHHOHCCHOCIICHHIRRHR/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR'
$entity = 'com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/RRHICHRIRRRCORIIIOICHIOIROCCRO/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC'
$font = 'com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO'
$event = 'com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
$mainDesc = '(L' + $event + ';FFZ)V'
$flowDesc = '(L' + $matrix + ';L' + $entity + ';)V'
$predDesc = '(DDFL' + $waypoint + ';)Z'
$consumerDesc = '(DDFL' + $matrix + ';L' + $font + ';ZFL' + $waypoint + ';)V'
$predicateCallsite = '(L' + $renderer + ';DDF)Ljava/util/function/Predicate;'
$consumerCallsite = '(L' + $renderer + ';DDFL' + $matrix + ';L' + $font + ';ZF)Ljava/util/function/Consumer;'
$main = Get-Method 'minimap-renderer' 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC' $mainDesc
$flow = Get-Method 'minimap-renderer' 'OOCOIOIHCHOOHHROIHHRIRHIOCCOHO' $flowDesc
$pred = Get-Method 'minimap-renderer' 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC' $predDesc
$consumer = Get-Method 'minimap-renderer' 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC' $consumerDesc
$inside = Get-Method 'minimap' 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC' '(DDFD)Z'
$scale = Get-Method 'minimap' 'RRHICHRIRRRCORIIIOICHIOIROCCRO' '(III)F'
$constructor = Get-Method 'minimap' ($outer.Replace('/', '.')) '()V'
$originXInt = Get-Method 'minimap-origin' 'IOCOHCHHOICIHCROIRIORHIHCCIORC' '()I'
$originZInt = Get-Method 'minimap-origin' 'IRCHROCOHCIRIHCCROCOHRCCCCOHOC' '()I'
$originXResidual = Get-Method 'minimap-origin' 'ICRCRICOCCRCIROHCIHRRCHHHIOCCO' '()D'
$originZResidual = Get-Method 'minimap-origin' 'RRCHOOHROOCRCHRHOIOOOCHORHCORH' '()D'
Steps 'constructor-identifies-rotation-and-distant-flags-default-true' $constructor ([ordered]@{
    119 = '// String rotateWithPlayer$'; 121 = '^iconst_1$'; 128 = '// Field IOHIIORIRHHRIRIRCHRIRIOIOOCCHC:'
    531 = '// String showDistantWaypoints$'; 533 = '^iconst_1$'; 540 = '// Field CHIOOIROCHIRRROIRHCRRIRIRORCIH:'
})
Steps 'main-render-caller-gates-flow-on-distant-option' $main ([ordered]@{
    649 = '\.CHIOOIROCHIRRROIRHCRRIRIRORCIH:'; 658 = '^ifeq\s+674$'; 662 = '^aload\s+5$'; 664 = '^aload\s+6$'
    666 = ([regex]::Escape('OOCOIOIHCHOOHHROIHHRIRHIOCCOHO:' + $flowDesc) + '$')
})
Steps 'main-render-view-entity-is-local-six' $main ([ordered]@{ 13 = '\.bridge\$getRenderViewEntity:'; 18 = '^astore\s+6$' })
Steps 'flow-yaw-null-fallback-and-double-to-float' $flow ([ordered]@{
    19 = '^aload_2$'; 20 = '^ifnonnull\s+27$'; 23 = '^fconst_0$'; 28 = '\.bridge\$getRotationYaw:\(\)D$'; 33 = '^d2f$'; 34 = '^fstore\s+5$'
})
Steps 'flow-selects-heading-radians-or-float-pi' $flow ([ordered]@{
    100 = '\.IOHIIORIRHHRIRIRCHRIRIOIOOCCHC:'; 109 = '^ifeq\s+124$'; 112 = '^fload\s+5$'; 114 = '^f2d$'
    115 = 'java/lang/Math.toRadians:\(D\)D$'; 118 = '^d2f$'; 119 = '^fstore\s+11$'; 124 = '// float 3\.1415927f$'; 126 = '^fstore\s+11$'
})
Steps 'flow-origin-x-and-z-keep-residuals-as-double' $flow ([ordered]@{
    55 = '\.IOCOHCHHOICIHCROIRIORHIHCCIORC:\(\)I$'; 58 = '^i2d$'; 66 = '\.ICRCRICOCCRCIROHCIHRRCHHHIOCCO:\(\)D$'; 69 = '^dadd$'; 70 = '^dstore\s+7$'
    79 = '\.IRCHROCOHCIRIHCCROCOHRCCCCOHOC:\(\)I$'; 82 = '^i2d$'; 90 = '\.RRCHOOHROOCRCHRHOIOOOCHORHCORH:\(\)D$'; 93 = '^dadd$'; 94 = '^dstore\s+9$'
})
Steps 'predicate-captures-this-origin-x-origin-z-heading' $flow ([ordered]@{
    146 = '^aload_0$'; 147 = '^dload\s+7$'; 149 = '^dload\s+9$'; 151 = '^fload\s+11$'
    153 = ([regex]::Escape('InvokeDynamic #0:test:' + $predicateCallsite) + '$'); 158 = 'java/util/stream/Stream.filter:'
})
Steps 'consumer-captures-same-heading-and-origins' $flow ([ordered]@{
    163 = '^aload_0$'; 164 = '^dload\s+7$'; 166 = '^dload\s+9$'; 168 = '^fload\s+11$'; 170 = '^aload_1$'; 171 = '^aload_3$'; 172 = '^iload\s+4$'; 174 = '^fload\s+6$'
    176 = ([regex]::Escape('InvokeDynamic #1:accept:' + $consumerCallsite) + '$'); 181 = 'java/util/stream/Stream.forEach:'
})
$verbose = Get-Content -LiteralPath (Join-Path $PSScriptRoot 'evidence/minimap-renderer.verbose.txt') -Raw
$bootstrap = ($verbose -split '(?m)^BootstrapMethods:\r?\n', 2)[1]
if (-not $bootstrap) { throw 'Missing BootstrapMethods attribute in original verbose javap.' }
$b0 = [regex]::Match($bootstrap, '(?ms)^  0:.*?(?=^  1:)').Value
$b1 = [regex]::Match($bootstrap, '(?ms)^  1:.*?(?=^InnerClasses:)').Value
$bootstrapDescriptor = '(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;'
Check 'bootstrap-zero-metafactory-exact-predicate-implementation' ($b0.Contains('REF_invokeStatic java/lang/invoke/LambdaMetafactory.metafactory:' + $bootstrapDescriptor) -and $b0.Contains('REF_invokeVirtual ' + $renderer + '.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC:' + $predDesc) -and $b0.Contains('(Ljava/lang/Object;)Z') -and $b0.Contains('(L' + $waypoint + ';)Z')) $b0
Check 'bootstrap-one-metafactory-exact-consumer-implementation' ($b1.Contains('REF_invokeStatic java/lang/invoke/LambdaMetafactory.metafactory:' + $bootstrapDescriptor) -and $b1.Contains('REF_invokeVirtual ' + $renderer + '.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC:' + $consumerDesc) -and $b1.Contains('(Ljava/lang/Object;)V') -and $b1.Contains('(L' + $waypoint + ';)V')) $b1
Steps 'predicate-evaluates-visibility-and-should-render-before-gates' $pred ([ordered]@{
    2 = '\.isVisible:\(\)Z$'; 5 = '^istore\s+7$'; 9 = '\.shouldRender:\(\)Z$'; 12 = '^istore\s+8$'; 16 = '^ifeq\s+71$'; 21 = '^ifeq\s+71$'
})
Steps 'predicate-keeps-double-coordinate-deltas-and-negates-captured-heading' $pred ([ordered]@{
    37 = '\.bridge\$xCoord:\(\)D$'; 42 = '^dload_1$'; 43 = '^dsub$'; 46 = '\.bridge\$zCoord:\(\)D$'; 51 = '^dload_3$'; 52 = '^dsub$'; 53 = '^fload\s+5$'; 55 = '^fneg$'
})
Steps 'predicate-passes-six-as-margin-and-selects-outside' $pred ([ordered]@{
    56 = '// double 6\.0d$'; 59 = ([regex]::Escape($outer + '.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC:(DDFD)Z') + '$')
    62 = '^ifne\s+69$'; 65 = '^iconst_1$'; 66 = '^goto\s+70$'; 69 = '^iconst_0$'; 70 = '^ireturn$'; 71 = '^iconst_0$'; 72 = '^ireturn$'
})
Steps 'consumer-rounds-deltas-to-float-before-angle' $consumer ([ordered]@{
    5 = '\.bridge\$xCoord:\(\)D$'; 10 = '^dload_1$'; 11 = '^dsub$'; 12 = '^d2f$'; 13 = '^fstore\s+11$'
    20 = '\.bridge\$zCoord:\(\)D$'; 25 = '^dload_3$'; 26 = '^dsub$'; 27 = '^d2f$'; 28 = '^fstore\s+12$'
})
Steps 'consumer-angle-subtracts-heading-slot-five-not-delta-x-slot-eleven' $consumer ([ordered]@{
    30 = '^fload\s+12$'; 32 = '^f2d$'; 33 = '^fload\s+11$'; 35 = '^f2d$'; 36 = 'java/lang/Math.atan2:\(DD\)D$'; 39 = '^d2f$'; 40 = '^fload\s+5$'; 42 = '^fsub$'; 43 = '^fstore\s+13$'
})
Steps 'consumer-circle-adds-double-pi-then-rounds-to-float' $consumer ([ordered]@{
    58 = '^if_acmpne\s+103$'; 79 = '^fload\s+13$'; 81 = '^f2d$'; 82 = '// double 3\.141592653589793d$'; 85 = '^dadd$'; 86 = '^d2f$'; 97 = '^invokevirtual\s+#133\s+'
})
Steps 'consumer-square-converts-degrees-and-normalizes-float-sectors' $consumer ([ordered]@{
    106 = 'java/lang/Math.toDegrees:\(D\)D$'; 109 = '^d2f$'; 110 = '// float 90\.0f$'; 112 = '^fsub$'; 117 = '// float 45\.0f$'; 119 = '^fadd$'
    126 = '^frem$'; 129 = '^fadd$'; 132 = '^frem$'; 139 = '^frem$'; 142 = '^fdiv$'; 161 = '^fload\s+14$'; 163 = '^fload\s+13$'; 165 = '^fload\s+9$'; 169 = '^invokevirtual\s+#134\s+'
})
Steps 'inside-helper-adds-margin-to-both-half-extents' $inside ([ordered]@{
    13 = '// Field ROIHCOOHROORIRCORIIORRICIHCOCO:'; 26 = '^fconst_2$'; 27 = '^fdiv$'; 28 = '// float 16\.0f$'; 30 = '^fmul$'; 31 = '^f2d$'; 32 = '^dload\s+6$'; 34 = '^dadd$'; 35 = '^dstore\s+9$'
    38 = '// Field RROHCHOHCCHIOIIIRCRHCHRIROICCC:'; 57 = '^dload\s+6$'; 59 = '^dadd$'; 60 = '^dstore\s+11$'
})
Steps 'inside-helper-scales-deltas-and-rotates-square' $inside ([ordered]@{
    123 = '// Method RRHICHRIRRRCORIIIOICHIOIROCCRO:\(III\)F$'; 132 = '^dmul$'; 138 = '^dmul$'
    145 = '^if_acmpne\s+226$'; 148 = '^fload\s+5$'; 151 = 'java/lang/Math.cos:\(D\)D$'; 156 = '^fload\s+5$'; 159 = 'java/lang/Math.sin:\(D\)D$'; 172 = '^dsub$'; 183 = '^dadd$'
})
Steps 'inside-helper-square-edges-are-inclusive' $inside ([ordered]@{ 192 = '^iflt\s+224$'; 200 = '^ifgt\s+224$'; 209 = '^iflt\s+224$'; 217 = '^ifgt\s+224$'; 220 = '^iconst_1$'; 224 = '^iconst_0$' })
Steps 'inside-helper-circle-uses-inclusive-squared-radius' $inside ([ordered]@{ 228 = '^dmul$'; 231 = '^dmul$'; 232 = '^dadd$'; 237 = '^dmul$'; 239 = '^ifgt\s+246$'; 242 = '^iconst_1$'; 246 = '^iconst_0$' })
Steps 'origin-x-integer-getter' $originXInt ([ordered]@{ 1 = '// Field IHIHROOIOHIRHIHOHCHRHIOROHRHII:I$'; 4 = '^ireturn$' })
Steps 'origin-z-integer-getter' $originZInt ([ordered]@{ 1 = '// Field COOCOCCHOHRIIOIHRIOIRCIOCOIIHH:I$'; 4 = '^ireturn$' })
Steps 'origin-x-residual-is-double-field-minus-same-integer' $originXResidual ([ordered]@{ 1 = '// Field CCCRRCIOOHIORROHHROHORCRIHOROI:D$'; 5 = '// Field IHIHROOIOHIRHIHOHCHRHIOROHRHII:I$'; 8 = '^i2d$'; 9 = '^dsub$' })
Steps 'origin-z-residual-is-double-field-minus-same-integer' $originZResidual ([ordered]@{ 1 = '// Field OOCIRHOIRIHHRRCRROIHCICRORIOHR:D$'; 5 = '// Field COOCOCCHOHRIIOIHRIOIRCIOCOIIHH:I$'; 8 = '^i2d$'; 9 = '^dsub$' })
$sourceRanges = @(
    @{ Label = 'minimap'; Ranges = @(@(52, 79), @(232, 246), @(273, 290), @(473, 485), @(529, 532), @(587, 617)) },
    @{ Label = 'minimap-origin'; Ranges = @(@(124, 132), @(356, 362), @(399, 407)) },
    @{ Label = 'waypoint-model'; Ranges = @(@(54, 60)) }
)
$excerpts = [System.Text.StringBuilder]::new()
foreach ($spec in $sourceRanges) {
    $class = $manifest.classes | Where-Object label -CEQ $spec.Label | Select-Object -First 1
    $lines = [System.IO.File]::ReadAllLines((Join-Path $Repository $class.sourcePath))
    [void]$excerpts.AppendLine('SOURCE: ' + $class.sourcePath)
    [void]$excerpts.AppendLine('SHA256: ' + $class.sourceSha256)
    foreach ($range in $spec.Ranges) {
        for ($lineNumber = $range[0]; $lineNumber -le $range[1]; $lineNumber++) {
            [void]$excerpts.AppendLine(('{0}: {1}' -f $lineNumber, $lines[$lineNumber - 1]))
        }
        [void]$excerpts.AppendLine()
    }
}
[System.IO.File]::WriteAllText((Join-Path $PSScriptRoot 'evidence/source-excerpts.txt'), $excerpts.ToString(), $utf8)
[System.IO.File]::WriteAllText((Join-Path $PSScriptRoot 'evidence/methods.json'), ($methods.ToArray() | ConvertTo-Json -Depth 15) + "`n", $utf8)
$failures = @($checks | Where-Object passed -EQ $false)
$report = [ordered]@{
    schemaVersion = 1
    status = $(if ($failures.Count -eq 0) { 'PASS_STATIC_ASSERTIONS' } else { 'FAIL_STATIC_ASSERTIONS' })
    checks = $checks.Count
    passed = $checks.Count - $failures.Count
    failed = $failures.Count
    selectedMethods = $methods.Count
    runtimeExecuted = $false
    originalJarSha256 = $manifest.inputJarSha256
    assertions = $checks.ToArray()
}
[System.IO.File]::WriteAllText((Join-Path $PSScriptRoot 'evidence/assertions.json'), ($report | ConvertTo-Json -Depth 20) + "`n", $utf8)
[pscustomobject]$report | Select-Object status, checks, passed, failed, selectedMethods
if ($failures.Count -gt 0) { throw ('Static assertion failure(s): ' + (($failures | ForEach-Object id) -join ', ')) }
