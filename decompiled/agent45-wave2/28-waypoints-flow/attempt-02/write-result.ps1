$ErrorActionPreference = 'Stop'
$utf8 = [System.Text.UTF8Encoding]::new($false)
$manifest = Get-Content -LiteralPath (Join-Path $PSScriptRoot 'evidence/input-manifest.json') -Raw | ConvertFrom-Json
$assertions = Get-Content -LiteralPath (Join-Path $PSScriptRoot 'evidence/assertions.json') -Raw | ConvertFrom-Json
$methods = @(Get-Content -LiteralPath (Join-Path $PSScriptRoot 'evidence/methods.json') -Raw | ConvertFrom-Json)
if ($assertions.status -cne 'PASS_STATIC_ASSERTIONS' -or $assertions.failed -ne 0) { throw 'Passing static evidence required.' }
$rendererClass = $manifest.classes | Where-Object label -CEQ 'minimap-renderer'
$outerClass = $manifest.classes | Where-Object label -CEQ 'minimap'
$waypointClass = $manifest.classes | Where-Object label -CEQ 'waypoint-model'
$flow = $methods | Where-Object { $_.owner -ceq $rendererClass.owner -and $_.name -ceq 'OOCOIOIHCHOOHHROIHHRIRHIOCCOHO' }
$predicate = $methods | Where-Object { $_.owner -ceq $rendererClass.owner -and $_.descriptor.StartsWith('(DDFL') -and $_.descriptor.EndsWith(';)Z') }
$consumer = $methods | Where-Object { $_.owner -ceq $rendererClass.owner -and $_.descriptor.StartsWith('(DDFL') -and $_.descriptor.EndsWith(';)V') }
$main = $methods | Where-Object { $_.owner -ceq $rendererClass.owner -and $_.descriptor.EndsWith(';FFZ)V') }
foreach ($value in @($flow, $predicate, $consumer, $main)) { if ($null -eq $value -or @($value).Count -ne 1) { throw 'Non-unique selected method.' } }
function Identity($Method) { [ordered]@{ owner = $Method.owner; name = $Method.name; descriptor = $Method.descriptor } }
function Artifact([string]$RelativePath) {
    $taskRoot = Split-Path -Parent $PSScriptRoot
    $absolute = Join-Path $taskRoot $RelativePath
    return [ordered]@{ path = $RelativePath; sha256 = (Get-FileHash -LiteralPath $absolute -Algorithm SHA256).Hash.ToLowerInvariant(); bytes = (Get-Item -LiteralPath $absolute).Length }
}
$edges = @()
foreach ($spec in @(
    @{ offset = 153; bootstrap = 0; cp = 193; handle = 196; methodref = 131; sam = 'test'; erased = '(Ljava/lang/Object;)Z'; instantiated = '(L' + $waypointClass.owner + ';)Z'; target = $predicate },
    @{ offset = 176; bootstrap = 1; cp = 194; handle = 195; methodref = 130; sam = 'accept'; erased = '(Ljava/lang/Object;)V'; instantiated = '(L' + $waypointClass.owner + ';)V'; target = $consumer }
)) {
    $instruction = $flow.instructions.([string]$spec.offset)
    $callsite = [regex]::Match($instruction, 'InvokeDynamic #\d+:[^:]+:(.*)$').Groups[1].Value
    if (-not $callsite) { throw 'Missing invokedynamic callsite descriptor.' }
    $edges += [ordered]@{
        caller = (Identity $flow)
        bytecodeOffset = $spec.offset
        invokedynamicConstantPoolIndex = $spec.cp
        callsiteDescriptor = $callsite
        bootstrapIndex = $spec.bootstrap
        bootstrapOwner = 'java/lang/invoke/LambdaMetafactory'
        bootstrapName = 'metafactory'
        bootstrapDescriptor = '(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;'
        implementationHandleConstantPoolIndex = $spec.handle
        implementationMethodrefConstantPoolIndex = $spec.methodref
        implementationHandleKind = 'REF_invokeVirtual'
        implementation = (Identity $spec.target)
        erasedSamDescriptor = $spec.erased
        instantiatedSamDescriptor = $spec.instantiated
        commonCaptureOrder = @(
            @{ source = 'aload_0'; type = 'L' + $rendererClass.owner + ';'; role = 'nested renderer receiver' },
            @{ source = 'dload 7'; type = 'D'; implementationLocal = 1; role = 'map origin X, integer plus residual' },
            @{ source = 'dload 9'; type = 'D'; implementationLocal = 3; role = 'map origin Z, integer plus residual' },
            @{ source = 'fload 11'; type = 'F'; implementationLocal = 5; role = 'heading radians float' }
        )
        runtimeLinkageObserved = $false
        runtimeInvocationObserved = $false
    }
}
$instructionCount = @($assertions.assertions | ForEach-Object { $_.evidence.instructions }).Count
$result = [ordered]@{
    schemaVersion = 1
    task = 28
    topic = 'waypoints-flow'
    attempt = 'attempt-02'
    status = 'NEW_STATIC_ARGUMENT_BOUNDARY_PROVEN'
    newProofObtained = $true
    newBoundaryCount = 1
    boundaryId = 'minimap-distant-waypoint-shared-heading-capture-and-filter-margin'
    summary = 'Both distant-waypoint callbacks capture the same heading float. Consumer fload 5 at offset 40 subtracts that heading, not local-11 X displacement. Predicate passes negative heading and 6.0 bounds margin and selects outside.'
    baseline = @{ admission = 'admission017'; identities = 667; source = 'retry user instruction'; independentlyRemeasured = $false; newAdmissions = 0 }
    guideDelta = @{
        path = 'fabric-mod/docs/deobfuscation/REMAINING-MODULE-FLOWS.md'
        lines = @(55, 96)
        previouslyOpen = 'Minimap marker visibility and coordinate/geometry boundary'
        newlyResolved = 'Exact caller, lambda bootstrap targets, shared D/D/F capture identity, captured-heading versus X-local collision, negative-angle and additive-margin filter argument roles'
        guideModified = $false
    }
    mainCaller = @{ method = (Identity $main); optionReadOffset = 649; bypassBranchOffset = 658; flowCallOffset = 666; matrixLocal = 5; renderViewEntityLocal = 6 }
    flowMethod = (Identity $flow)
    callbackEdges = $edges
    argumentProof = @{
        headingConstructionOffsets = @(96, 100, 109, 112, 114, 115, 118, 119, 124, 126)
        rotateWithPlayerTrue = '(float)Math.toRadians((double)(float)viewEntity.bridge$getRotationYaw())'
        nullViewEntityYawFloat = 0.0
        rotateWithPlayerFalseFloatLiteral = '3.1415927f'
        callerHeadingLocal = 11
        consumerHeadingLocal = 5
        consumerDisplacementXLocal = 11
        consumerDisplacementZLocal = 12
        consumerAngleLocal = 13
        consumerDecisiveOffsets = @(36, 39, 40, 42, 43)
        consumerAngleFormula = '(float)Math.atan2((double)dzFloat,(double)dxFloat) - capturedHeadingFloat'
        predicateNegativeHeadingOffsets = @(53, 55)
        predicateMarginOffset = 56
        predicateMarginDouble = 6.0
        predicateBoundsCallOffset = 59
        boundsMethod = @{ owner = $outerClass.owner; name = 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'; descriptor = '(DDFD)Z' }
        boundsMarginAdditionOffsets = @(32, 34, 57, 59)
        predicateNegatesBoundsResultOffsets = @(62, 65, 66, 69, 70)
        finiteInputInterpretationOnly = $true
        sourceCollisionLines = @(604, 606)
    }
    inputs = @{
        jar = $manifest.inputJar
        jarSha256 = $manifest.inputJarSha256
        originalClasses = $manifest.classes
        baselines = $manifest.baselines
    }
    verification = @{
        status = $assertions.status
        checks = $assertions.checks
        passed = $assertions.passed
        failed = $assertions.failed
        checkedInstructionSites = $instructionCount
        selectedMethods = $assertions.selectedMethods
        originalClassesDisassembled = 4
        authoritativeJavapCalls = 5
        tool = $manifest.javapExecutable
        toolVersion = $manifest.javapVersion
        compilerInvocations = 0
        emittedTargetIdentities = 0
        targetExecutionCount = 0
        assertions = (Artifact 'attempt-02/evidence/assertions.json')
        methods = (Artifact 'attempt-02/evidence/methods.json')
        verboseBootstrapEvidence = (Artifact 'attempt-02/evidence/minimap-renderer.verbose.txt')
        firstVerifierPass = 'FAIL: local PowerShell verifier OrderedDictionary indexer error; original failure evidence and script preserved; corrected by enumerating key/value entries'
        failedFirstPassAssertions = 'attempt-02/evidence/assertions.first-pass-failed.json'
        failedFirstPassScript = 'attempt-02/evidence/verify-static.first-pass.ps1'
    }
    evidenceBoundary = @{
        staticImplementationOwnershipProven = $true
        staticCallerArgumentIdentityProven = $true
        targetLookupAttemptedByWorker = $false
        targetCallAttemptedByWorker = $false
        runtimePathActivated = $null
        runtimeActivationObserved = $false
        runtimeLookupSuccessProven = $false
        runtimeLinkageSuccessProven = $false
        runtimeCallbackSuccessProven = $false
        renderingSuccessProven = $false
        persistenceSuccessProven = $false
        privateProfilesRead = $false
        networkUsed = $false
        nestedAgentsUsed = $false
        sharedEdits = @()
        recoveredSourceIdentityClaimed = $false
    }
    caveats = @(
        'The original class contains symbolic store/stream/bridge calls; the worker did not execute them and no live data or successful lookup is evidenced.',
        'Constructor option defaults do not prove enabled module state or later configuration values.',
        'Map-origin interpolation/update ordering, full waypoint eligibility policy, texture lifecycle and rendered output remain unproven.',
        'Finite-value bounds interpretation does not certify NaN or invalid-provider behavior; raw comparison opcodes are retained.'
    )
    nextAction = 'Trace map-origin update/view-entity interpolation ordering against this renderer, or separately resolve waypoint eligibility, preserving the proven D/D/F captures.'
    authoritativeReport = (Artifact 'attempt-02/REPORT.md')
    authoritativeEvidenceDirectory = 'attempt-02/evidence/'
    exactChangedFiles = 'verified-inventory.json (task-relative paths, lengths, SHA-256; inventory excludes itself)'
    preservedEarlierPartialFiles = @('collect-evidence.ps1', 'evidence/')
}
$json = ($result | ConvertTo-Json -Depth 30) + "`n"
[System.IO.File]::WriteAllText((Join-Path $PSScriptRoot 'result.json'), $json, $utf8)
[System.IO.File]::WriteAllText((Join-Path (Split-Path -Parent $PSScriptRoot) 'result.json'), $json, $utf8)
return [pscustomobject]@{ status = $result.status; callbackEdges = $edges.Count; checks = $assertions.checks; instructionSites = $instructionCount; resultCopies = 2 }
