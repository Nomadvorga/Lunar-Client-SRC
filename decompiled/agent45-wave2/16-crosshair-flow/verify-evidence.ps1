$ErrorActionPreference = 'Stop'
$utf8 = [Text.UTF8Encoding]::new($false)
$evidence = Join-Path $PSScriptRoot 'evidence'
$manifest = Get-Content -LiteralPath (Join-Path $evidence 'input-manifest.json') -Raw | ConvertFrom-Json
$captures = @{}
$checks = [Collections.Generic.List[object]]::new()
$proofs = [Collections.Generic.List[object]]::new()
foreach ($record in $manifest.records) {
    $file = Join-Path $PSScriptRoot $record.capture
    $hash = (Get-FileHash -LiteralPath $file -Algorithm SHA256).Hash.ToLowerInvariant()
    if ($hash -ne $record.capture_sha256) { throw "Capture hash mismatch: $file" }
    $text = [IO.File]::ReadAllText($file)
    if (-not $text.Contains('SHA-256 checksum ' + $record.original_class_sha256)) { throw "Class hash mismatch: $file" }
    $matches = [regex]::Matches($text, '(?m)^  (?<signature>(?:public|private|protected).+\));\r?\n    descriptor: (?<descriptor>[^\r\n]+)')
    $methods = @()
    for ($i = 0; $i -lt $matches.Count; $i++) {
        $match = $matches[$i]
        $end = if ($i + 1 -lt $matches.Count) { $matches[$i + 1].Index } else { $text.Length }
        $block = $text.Substring($match.Index, $end - $match.Index)
        $instructions = @{}
        foreach ($instruction in [regex]::Matches($block, '(?m)^\s{6,}(?<offset>[0-9]+): (?<instruction>[a-z][a-z0-9_]*\b[^\r\n]*)\r?$')) {
            $instructions[[int]$instruction.Groups['offset'].Value] = $instruction.Groups['instruction'].Value
        }
        $methods += [pscustomobject]@{
            signature = $match.Groups['signature'].Value
            descriptor = $match.Groups['descriptor'].Value
            capture_line = ([regex]::Matches($text.Substring(0, $match.Index), '\n')).Count + 1
            instructions = $instructions
        }
    }
    $captures[$record.label] = [pscustomobject]@{ record = $record; text = $text; methods = $methods }
    $checks.Add([ordered]@{ check = 'capture_and_original_class_hash'; label = $record.label; passed = $true })
}

function Add-Proof([string]$Label, [string]$Name, [string]$Descriptor, [int]$SourceFrom, [int]$SourceTo, [string]$Finding, [System.Collections.IDictionary]$Expect) {
    $capture = $captures[$Label]
    $needle = if ($Name -eq '<init>') { $capture.record.owner.Replace('/', '.') + '(' } else { ' ' + $Name + '(' }
    $method = @($capture.methods | Where-Object { $_.signature.Contains($needle) -and (!$Descriptor -or $_.descriptor -eq $Descriptor) })
    if ($method.Count -ne 1) { throw "Expected unique method: $Label $Name $Descriptor; found $($method.Count)" }
    $method = $method[0]
    $offsetProofs = @()
    foreach ($entry in $Expect.GetEnumerator()) {
        $offset = [int]$entry.Key
        $expected = [string]$entry.Value
        $actual = $method.instructions[[int]$offset]
        if (!$actual -or !$actual.Contains($expected)) { throw "Operand mismatch: $Label $Name @ $offset; expected $expected, actual $actual" }
        $checks.Add([ordered]@{ check = 'exact_method_descriptor_and_offset_operand'; label = $Label; method = $Name; descriptor = $method.descriptor; offset = [int]$offset; passed = $true })
        $offsetProofs += [ordered]@{ offset = [int]$offset; instruction = $actual }
    }
    $proofs.Add([ordered]@{
        id = ('TEX-' + ($proofs.Count + 1).ToString('00'))
        owner = $capture.record.owner
        method = $Name
        descriptor = $method.descriptor
        finding = $Finding
        confidence = 'HIGH_STATIC_BYTECODE'
        capture = $capture.record.capture
        capture_method_line = $method.capture_line
        source = [ordered]@{ path = $capture.record.navigation_source; line_start = $SourceFrom; line_end = $SourceTo; sha256 = $capture.record.navigation_source_sha256 }
        offsets = $offsetProofs
    })
}

Add-Proof 'crosshair-child' '<init>' '' 62 68 'The base helper captures the base-image supplier with policy=false; the outline helper captures the outline supplier with policy=true.' ([ordered]@{ 441='InvokeDynamic #0:get:'; 446='iconst_0'; 447='(Ljava/lang/String;Ljava/util/function/Supplier;Z)V'; 462='InvokeDynamic #1:makeConcatWithConstants:'; 468='InvokeDynamic #2:get:'; 473='iconst_1'; 474='(Ljava/lang/String;Ljava/util/function/Supplier;Z)V' })
Add-Proof 'texture-lifetime' '<init>' '' 19 31 'The helper begins dirty, not loaded and not building; it owns a stable lowercased generated identifier, the supplier, and its policy bit.' ([ordered]@{ 11='loaded:Z'; 16='RHCIIORHCIHCROCHCCROCIRIRHCIRH:Z'; 21='OOOHHICCCCCICHRHIHCRRHRHOOOHIH:Z'; 28='RICCRHHRIOIRRRCCIOIRRRROHHIHRC:J'; 35='toLowerCase:'; 43='InvokeDynamic #0:makeConcatWithConstants:'; 48='create:(Ljava/lang/String;Ljava/lang/String;)'; 51='HOCHOOIRIHHCCOORROORHHRRHCOIIO:'; 56='OOCIRHIOHIIOROIRHRIRCHOIRCCHOC:'; 61='RRORHROHRCHRRIROHRRRHRICCRICOH:Z' })
Add-Proof 'texture-lifetime' 'reload' '()V' 33 36 'reload records the current time then invokes the pending-reload promotion check; it does not itself upload or delete.' ([ordered]@{ 1='currentTimeMillis:()J'; 4='RICCRHHRIOIRRRCCIOIRRRROHHIHRC:J'; 8='HHORIIOIIHRIHHCRCRRICOOIIOCIRH:()V' })
Add-Proof 'texture-lifetime' 'HHORIIOIIHRIHHCRCRRICOOIIOCIRH' '()V' 49 57 'Promotion skips an absent timestamp or an in-flight build. Policy=false promotes immediately; policy=true requires elapsed time >= 500 ms, then clears the timestamp and marks dirty.' ([ordered]@{ 8='ifeq'; 15='ifeq'; 23='ifeq          41'; 34='long 500l'; 38='iflt          53'; 45='RICCRHHRIOIRRRCCIOIRRRROHHIHRC:J'; 50='RHCIIORHCIHCROCHCCROCIRIRHCIRH:Z' })
Add-Proof 'texture-lifetime' 'HHIORIOCRORIROCOIIRRRICCIRICOI' '()Ljava/util/Optional;' 59 64 'The public getter returns its stable identifier only when the private readiness/acquisition method is true.' ([ordered]@{ 1='HOIOHOHORIOIOCCOCHORHCICHRRCRO:()Z'; 8='HOCHOOIRIHHCCOORROORHHRRHCOIIO:'; 11='Optional.of:'; 15='Optional.empty:' })
Add-Proof 'texture-lifetime' 'HOIOHOHORIOIOCCOCHORHCICHRRCRO' '()Z' 66 84 'Acquisition starts a dirty build once, chooses the worker path for policy=true, and otherwise invokes Supplier.get and update synchronously. Readiness is loaded && !building && timestamp == -1.' ([ordered]@{ 4='ifne          70'; 8='HHORIIOIIHRIHHCRCRRICOOIIOCIRH:()V'; 20='RHCIIORHCIHCROCHCCROCIRIRHCIRH:Z'; 25='OOOHHICCCCCICHRHIHCRRHRHOOOHIH:Z'; 32='ifeq          50'; 39='InvokeDynamic #1:run:'; 44='ThreadPoolExecutor.execute:'; 55='Supplier.get:()Ljava/lang/Object;'; 63='image:Ljava/awt/image/BufferedImage;'; 67='update:()V'; 74='ifeq          99'; 81='ifne          99'; 92='ifne          99' })
Add-Proof 'texture-lifetime' 'OIOOHRIOICCRRCCROORIHRRRRIRROR' '()V' 73 76 'The worker lambda writes the supplier result into the volatile image field, creates this::update, and forwards it to the dispatch utility.' ([ordered]@{ 5='Supplier.get:()Ljava/lang/Object;'; 13='image:Ljava/awt/image/BufferedImage;'; 17='InvokeDynamic #2:run:'; 22='COCRHOOHOCCIIRORRHHCRCHOHHCHCI:(Ljava/lang/Runnable;)V' })
Add-Proof 'dispatch' 'COIRRRROHOIIRRIRCCRHIOIOCOHIHR' '()Ljava/util/concurrent/ThreadPoolExecutor;' 89 91 'The helper worker route uses the shared ThreadPoolExecutor field.' ([ordered]@{ 0='HIIIHOIORCRHCIHCROCRIHHIHRIOIH:Ljava/util/concurrent/ThreadPoolExecutor;'; 3='areturn' })
Add-Proof 'dispatch' 'COCRHOOHOCCIIRORRHHCRCHOHHCHCI' '(Ljava/lang/Runnable;)V' 93 95 'The update Runnable is the unchanged argument to the Minecraft bridge submit operation; execution timing/thread identity remain outside this proof.' ([ordered]@{ 3='aload_0'; 4='bridge$submit:(Ljava/lang/Runnable;)V' })
Add-Proof 'texture-lifetime' 'update' '()V' 86 102 'update returns if building=false. Otherwise it deletes an old registration by the stable identifier, converts the current image through the factory, passes identifier plus resulting texture into bridge$loadTexture, discards its boolean, sets loaded=true, and clears image/building on success or exception.' ([ordered]@{ 4='ifne          8'; 7='return'; 27='bridge$deleteTexture:'; 34='loaded:Z'; 46='HOCHOOIRIHHCCOORROORHHRRHCOIIO:'; 53='image:Ljava/awt/image/BufferedImage;'; 56='(Ljava/awt/image/BufferedImage;)'; 61='bridge$loadTexture:'; 66='pop'; 69='loaded:Z'; 74='image:Ljava/awt/image/BufferedImage;'; 79='OOOHHICCCCCICHRHIHCRRHRHOOOHIH:Z'; 88='image:Ljava/awt/image/BufferedImage;'; 93='OOOHHICCCCCICHRHIHCRRHRHOOOHIH:Z'; 97='athrow' })
Add-Proof 'texture-lifetime' 'RHRRHIRCOOCRIRRCOICHCICIOHHOCH' '()V' 38 47 'Cleanup clears pending time, marks dirty, clears building/image, and conditionally deletes the same identifier if loaded. It does not cancel a Future or compare a generation token.' ([ordered]@{ 4='RICCRHHRIOIRRRCCIOIRRRROHHIHRC:J'; 9='RHCIIORHCIHCROCHCCROCIRIRHCIRH:Z'; 14='OOOHHICCCCCICHRHIHCRRHRHOOOHIH:Z'; 19='image:Ljava/awt/image/BufferedImage;'; 26='ifeq          51'; 38='HOCHOOIRIHHCCOORROORHHRRHCOIIO:'; 41='bridge$deleteTexture:'; 48='loaded:Z' })
Add-Proof 'crosshair-child' 'HIHIOORROORIICRIHCRIIHRRHIRHOR' '(Z)V' 157 166 'The child false branch cleans up both helpers and the child base-image cache; the true branch requests reload.' ([ordered]@{ 1='ifne          26'; 8='RHRRHIRCOOCRIRRCOICHCICIOHHOCH:()V'; 15='RHRRHIRCOOCRIRRCOICHCICIOHHOCH:()V'; 20='OIHCCHOIIHRHRORIORHCHIRROOHCHI:'; 27='reload:()V' })
Add-Proof 'crosshair-child' 'OHHRCIHOCRCIOOOOIOCCCRHHHOIIRH' '()V' 168 174 'The child teardown override calls its superclass then cleans up both helpers and the child image cache.' ([ordered]@{ 1='OHHRCIHOCRCIOOOOIOCCCRHHHOIIRH:()V'; 8='RHRRHIRCOOCRIRRCOICHCICIOHHOCH:()V'; 15='RHRRHIRCOOCRIRRCOICHCICIOHHOCH:()V'; 20='OIHCCHOIIHRHRORIORHCHIRROOHCHI:' })
Add-Proof 'crosshair-child' 'reload' '()V' 176 184 'Child reload always requests the base helper reload; the outline reload is gated on the outline option and positive thickness, otherwise it is cleaned up.' ([ordered]@{ 4='reload:()V'; 17='ifeq          48'; 35='ifle          48'; 42='reload:()V'; 52='RHRRHIRCOOCRIRRCOICHCICIOHHOCH:()V'; 57='OIHCCHOIIHRHRORIORHCHIRROOHCHI:' })
Add-Proof 'crosshair-child' 'OOCOIOIHCHOOHHROIHHRIRHIOCCOHO' '(Lcom/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CRIHCRIRROOHHOHCCHOCIICHHIRRHR/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;FFZ)V' 186 247 'The draw method first requests the base identifier and returns on empty. Its later outline branch independently requests the outline identifier.' ([ordered]@{ 35='HHIORIOCRORIROCOIIRRRICCIRICOI:()Ljava/util/Optional;'; 42='Optional.isEmpty:()Z'; 48='return'; 704='HHIORIOCRORIROCOIIRRRICCIRICOI:()Ljava/util/Optional;' })
Add-Proof 'crosshair-child' 'CRHHCRIHICICCRIOHIRCOHCOIIIHHI' '()Ljava/awt/image/BufferedImage;' 251 294 'The base supplier stores its generated bitmap in a separate volatile child field before returning the same bitmap to the texture helper.' ([ordered]@{ 407='OIHCCHOIIHRHRORIORHCHIRROOHCHI:Ljava/awt/image/BufferedImage;'; 410='aload_1'; 411='areturn' })
Add-Proof 'crosshair-child' 'IRHCIOIRCRRORHICHHIHRRRCHIRHOH' '()Ljava/awt/image/BufferedImage;' 304 339 'The outline supplier consumes the child base-image cache, regenerates the base image if absent, and clears that cache before using the bitmap for outline generation.' ([ordered]@{ 35='OIHCCHOIIHRHRORIORHCHIRROOHCHI:Ljava/awt/image/BufferedImage;'; 42='ifnonnull     51'; 46='CRHHCRIHICICCRIOHIRCOHCOIIIHHI:()Ljava/awt/image/BufferedImage;'; 53='OIHCCHOIIHRHRORIORHCHIRROOHCHI:Ljava/awt/image/BufferedImage;' })

$bootstrapChecks = @(
    @('crosshair-child', '#336 REF_invokeVirtual', 'CRHHCRIHICICCRIOHIRCOHCOIIIHHI:()Ljava/awt/image/BufferedImage;'),
    @('crosshair-child', '#345 REF_invokeVirtual', 'IRHCIOIRCRRORHICHHIHRRRCHIRHOH:()Ljava/awt/image/BufferedImage;'),
    @('texture-lifetime', '#62 REF_invokeVirtual', 'OIOOHRIOICCRRCCROORIHRRRRIRROR:()V'),
    @('texture-lifetime', '#63 REF_invokeVirtual', 'update:()V')
)
$bootstraps = @()
foreach ($item in $bootstrapChecks) {
    $section = ($captures[$item[0]].text -split '(?m)^BootstrapMethods:', 2)[1]
    $line = @($section -split '\r?\n' | Where-Object { $_.Contains($item[1]) -and $_.Contains($item[2]) })
    if ($line.Count -ne 1) { throw "Expected unique bootstrap implementation: $item" }
    $bootstraps += [ordered]@{ capture = $captures[$item[0]].record.capture; implementation_handle = $line[0].Trim() }
    $checks.Add([ordered]@{ check='bootstrap_implementation_handle'; label=$item[0]; target=$item[2]; passed=$true })
}

$flow = [ordered]@{
    schema_version = 1
    scope = 'CROSSHAIR generated texture bridge argument path and lifetime'
    evidence_kind = 'STATIC_BYTECODE_ONLY'
    original_jar_sha256 = $manifest.original_jar_sha256
    proofs = $proofs.ToArray()
    bootstrap_implementation_handles = $bootstraps
    runtime_activation_proven = $false
    native_upload_success_proven = $false
    generation_safe_cancellation_proven = $false
}
[IO.File]::WriteAllText((Join-Path $evidence 'flow-proof.json'), ($flow | ConvertTo-Json -Depth 16), $utf8)
$validation = [ordered]@{
    status = 'PASS_STATIC_EVIDENCE_CHECKS'
    capture_count = $manifest.records.Count
    proof_rows = $proofs.Count
    offset_checks = @($checks | Where-Object { $_.check -eq 'exact_method_descriptor_and_offset_operand' }).Count
    bootstrap_checks = $bootstraps.Count
    checks_passed = $checks.Count
    checks_failed = 0
    target_execution = $false
    checks = $checks.ToArray()
}
[IO.File]::WriteAllText((Join-Path $evidence 'validation.json'), ($validation | ConvertTo-Json -Depth 12), $utf8)
[ordered]@{ status=$validation.status; captures=$validation.capture_count; proof_rows=$validation.proof_rows; offset_checks=$validation.offset_checks; bootstrap_checks=$validation.bootstrap_checks; checks_passed=$validation.checks_passed } | ConvertTo-Json
