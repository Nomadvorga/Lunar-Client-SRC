$ErrorActionPreference = 'Stop'
$owned = [IO.Path]::GetFullPath($PSScriptRoot)
$repository = [IO.Path]::GetFullPath((Join-Path $owned '../../..'))
$prefix = 'decompiled/agent45-wave2/26-particles-motion-flow/'
$encoding = [Text.UTF8Encoding]::new($false)
$manifest = Get-Content -LiteralPath (Join-Path $owned 'evidence/input-manifest.json') -Raw | ConvertFrom-Json
$verification = Get-Content -LiteralPath (Join-Path $owned 'evidence/verification.json') -Raw | ConvertFrom-Json
$resources = Get-Content -LiteralPath (Join-Path $owned 'evidence/archive-resources.json') -Raw | ConvertFrom-Json
$methods = @(Get-Content -LiteralPath (Join-Path $owned 'evidence/method-map.json') -Raw | ConvertFrom-Json)
if ($verification.failed -ne 0) { throw 'Cannot finalize a failed evidence check.' }
$relatedPaths = @(
    'decompiled/agent45-wave2/README.md',
    'fabric-mod/docs/deobfuscation/README.md',
    'fabric-mod/docs/deobfuscation/RESOURCE-LOADING.md',
    'fabric-mod/docs/generated/native-module-traces.csv',
    'fabric-mod/docs/generated/event-registration-flow/registration-sites.csv',
    'fabric-mod/build/deobfuscation/bytecode/inheritance.csv'
)
$relatedInputs = @($relatedPaths | ForEach-Object {
    $file = Get-Item -LiteralPath (Join-Path $repository $_)
    [ordered]@{ path = $_; bytes = $file.Length; sha256 = (Get-FileHash -LiteralPath $file.FullName -Algorithm SHA256).Hash.ToLowerInvariant() }
})
[IO.File]::WriteAllText((Join-Path $owned 'evidence/related-inputs.json'), (($relatedInputs | ConvertTo-Json -Depth 6) + "`n"), $encoding)
function Select-Methods([string[]]$Roles, [string[]]$Names) {
    return @($methods | Where-Object { $_.role -in $Roles -and $_.name -in $Names } | ForEach-Object {
        [ordered]@{ owner = $_.owner; name = $_.name; descriptor = $_.descriptor; evidence = $_.evidence; evidenceFirstLine = $_.evidenceFirstLine; evidenceLastLine = $_.evidenceLastLine }
    })
}
$boundaries = @(
    [ordered]@{
        id = 'MOTION_BLUR_PENDING_UPDATE_SCREEN_AND_WORLD_GATES'
        newProof = $true
        confidence = 'HIGH_STATIC'
        finding = 'Both setting callbacks set the pending flag; the event pending path bypasses screen/other-effect checks. The apply world guard returns before clearing the flag.'
        offsets = @{ optionCallbacks = @(1,2,9,14,18,21); event = @(45,48,52,56,59,66,78,81,84,86,89); applyWorld = @(0,3,6,8,9) }
        methods = (Select-Methods @('motion-module','world-reference') @('OCOCOCCRHCHOHCCHOROCHRHOIIIIRR','CIOOHHCHIIHOOIIRRIIHHRCOICOIOC','CRIHCRIRROOHHOHCCHOCIICHHIRRHR','IIOIIHIICRCHCIHHRHOROIROCHOCIO','HIRRCRCOOCOCCIIHOOIOCCIICIRROO'))
    },
    [ordered]@{
        id = 'MOTION_BLUR_SINGLE_LOAD_CALL_AND_IOEXCEPTION_EXIT'
        newProof = $true
        confidence = 'HIGH_STATIC'
        finding = 'Pending flag clears before one three-identifier bridge load; IOException from [19,54) branches to 57, logs, and returns at 64 without uniform updates or local retry. Provider fallback policy remains unknown.'
        offsets = @(9,13,16,30,32,37,39,44,46,49,57,59,61,64)
        methods = (Select-Methods @('motion-module') @('IIOIIHIICRCHCIHHRHOROIROCHOCIO'))
    },
    [ordered]@{
        id = 'MOTION_BLUR_DEFAULT_UNIFORM_FACTOR_MODE_TUPLE'
        newProof = $true
        confidence = 'HIGH_STATIC'
        finding = 'Literal value=5 and type=V3 produce Phosphor (0.5f,2.0f,0.0f); the archived core fragment shader consumes factor from r and mode from g. Persisted settings and runtime variant are not proved.'
        defaultTuple = @(0.5,2.0,0.0)
        offsets = @{ constructor = @(12,16,20,38); factor = @(65,81,90,112,115,119,133,145,150); setter = @(6,8,15,30,33,34,35); enumIds = @(9,25,41) }
        methods = (Select-Methods @('motion-module','motion-type') @('<init>','<clinit>','IIOIIHIICRCHCIHHRHOROIROCHOCIO','CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'))
        resourceEvidence = 'evidence/resources/assets/minecraft/shaders/program/lunar_motionblur_core.fsh'
    },
    [ordered]@{
        id = 'MOTION_BLUR_ENABLED_DISPATCH_TO_UNOWNED_SHADER_STOP'
        newProof = $true
        confidence = 'HIGH_STATIC'
        finding = 'Shared enabled dispatcher invokes updateEnabled before the override. False plus shader-active triggers stopUseShader without motion-owner/name check.'
        offsets = @{ dispatcher = @(321,378,384,385); hook = @(1,13,18,30,35) }
        methods = (Select-Methods @('enabled-dispatch','motion-module') @('HIHIOORROORIICRIHCRIIHRRHIRHOR','CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'))
    },
    [ordered]@{
        id = 'PARTICLE_DEFAULT_IDENTIFIER_NOT_SUCCESSFUL_TEXTURE_LOAD'
        newProof = $true
        confidence = 'HIGH_STATIC_BOUNDED'
        finding = 'Generic particle definition constructs/stores a default identifier; constructor copies it to texture. Original archive has no default_particles entry. No file-read, successful load, downstream missing-texture fallback, or linkage to PARTICLE_CHANGER is proved.'
        offsets = @{ initializer = @(10,12,14,17); constructor = @(18,21); staticSetter = @(1); untransformedIdentifierFactory = @(0,4,7) }
        methods = (Select-Methods @('particle-definition','identifier-bridge') @('<init>','<clinit>','CHHOCHRCRRORIOIHOOCCCHIHRIHROC','create'))
        successfulLoadProven = $false
        downstreamFallbackProven = $false
        particleChangerLinkProven = $false
    }
)
$files = @(Get-ChildItem -LiteralPath $owned -File -Recurse | Sort-Object FullName | ForEach-Object {
    [ordered]@{ path = ($prefix + [IO.Path]::GetRelativePath($owned, $_.FullName).Replace('\','/')); bytes = $_.Length; sha256 = (Get-FileHash -LiteralPath $_.FullName -Algorithm SHA256).Hash.ToLowerInvariant() }
})
$files = @($files | Where-Object { $_.path -ne ($prefix + 'result.json') })
$changed = @($files | ForEach-Object { $_.path }) + @($prefix + 'result.json')
$result = [ordered]@{
    task = 26
    ownerDirectory = $prefix.TrimEnd('/')
    status = 'NEW_BOUNDED_STATIC_PROOF'
    newProofObtained = $true
    primaryModule = 'MOTION_BLUR'
    originalJarSha256 = $manifest.originalJarSha256
    boundaries = $boundaries
    measurements = [ordered]@{ originalClassesDisassembled = $manifest.originalClasses.Count; selectedMethods = $verification.selectedMethods; staticChecks = $verification.totalChecks; staticChecksPassed = $verification.passed; staticChecksFailed = $verification.failed; originalArchiveEntries = $resources.entryCount; matchingArchiveEntries = $resources.matchingEntryCount; copiedMotionTextResources = $resources.copiedTextResources.Count; defaultParticleArchiveMatches = 0; existingRegistrationRows = $manifest.existingRegistration.matchingRows; exactDirectRendererInheritanceRows = $manifest.rendererDirectImplementations.matchingRows; artifactBytesExcludingResult = ($files | ForEach-Object { [long]$_.bytes } | Measure-Object -Sum).Sum }
    evidence = @('REPORT.md','evidence/input-manifest.json','evidence/related-inputs.json','evidence/method-map.json','evidence/archive-resources.json','evidence/verification.json','evidence/existing-registration.txt','evidence/renderer-direct-implementations.txt')
    commandsActuallyRun = @(
        @{ command = 'python -c <bounded original archive inventory; exact source recorded in REPORT.md>'; outcome = 'FAILED: Python not installed; no target code executed' },
        @{ command = '& ./decompiled/agent45-wave2/26-particles-motion-flow/collect-proof.ps1'; executions = 3; outcome = 'SUCCESS; seven javap commands and exit codes in final input-manifest.json' },
        @{ command = '& ./decompiled/agent45-wave2/26-particles-motion-flow/verify-proof.ps1'; outcome = 'SUCCESS: 114/114 saved static evidence checks' },
        @{ command = '& ./decompiled/agent45-wave2/26-particles-motion-flow/finalize-result.ps1'; outcome = 'Creates this result only after validating saved proof results and artifact paths' }
    )
    limitations = @('Static call/argument/control-flow proof is not runtime activation.', 'Three load identifiers are arguments of one abstract bridge call; selection and fallback implementation unresolved.', 'Identifier factory contains an untransformed throw stub.', 'Bundled shader presence is not load/upload success.', 'Particle default texture consumer/fallback and linkage to PARTICLE_CHANGER unresolved.', 'No source recovery, emitted class comparison, runtime, framebuffer, or whole-client readiness claim.')
    nextAction = 'Inspect the applicable supplied renderer transformation/provider for bridge$loadPostEffectShader and bridge$getShaderGroupName, if available; independently trace the generic particle texture consumer.'
    safety = @{ targetExecuted = $false; networkUsed = $false; nestedAgentsUsed = $false; sharedFilesEdited = $false; gitWrites = $false; dependenciesInstalled = $false }
    changedFiles = $changed
    artifactHashes = $files
    selfHashOmitted = $true
}
foreach ($file in $files) {
    if (-not $file.path.StartsWith($prefix)) { throw 'Owned-path boundary violation.' }
}
[IO.File]::WriteAllText((Join-Path $owned 'result.json'), (($result | ConvertTo-Json -Depth 18) + "`n"), $encoding)
$readback = Get-Content -LiteralPath (Join-Path $owned 'result.json') -Raw | ConvertFrom-Json
if ($readback.status -ne 'NEW_BOUNDED_STATIC_PROOF' -or $readback.measurements.staticChecksFailed -ne 0) { throw 'Result read-back failed.' }
Write-Output ([pscustomobject]@{ status = $readback.status; boundaryCount = $readback.boundaries.Count; changedFileCount = $readback.changedFiles.Count; measurements = $readback.measurements; result = ($prefix + 'result.json') } | ConvertTo-Json -Depth 5)
