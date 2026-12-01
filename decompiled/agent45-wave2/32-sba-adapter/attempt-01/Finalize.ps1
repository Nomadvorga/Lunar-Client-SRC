$ErrorActionPreference = 'Stop'
$repo = (Resolve-Path (Join-Path $PSScriptRoot '../../../..')).Path
$e = Join-Path $PSScriptRoot 'evidence'
$owners = Get-Content (Join-Path $e 'owners.json') -Raw | ConvertFrom-Json
$verification = Get-Content (Join-Path $e 'verification.json') -Raw | ConvertFrom-Json
if ($verification.status -ne 'PASS') { throw 'Static verification not passed' }
$probe = Get-Content (Join-Path $e 'probe-02/probe-summary.json') -Raw | ConvertFrom-Json
$supplement = Get-Content (Join-Path $e 'supplement-summary.json') -Raw | ConvertFrom-Json
$resultPath = Join-Path $PSScriptRoot 'result.json'
$inventoryPath = Join-Path $PSScriptRoot 'inventory.json'
$existingFiles = @(Get-ChildItem $PSScriptRoot -File -Recurse | ForEach-Object { [IO.Path]::GetRelativePath($repo,$_.FullName).Replace('\','/') })
$changed = @($existingFiles + [IO.Path]::GetRelativePath($repo,$resultPath).Replace('\','/') + [IO.Path]::GetRelativePath($repo,$inventoryPath).Replace('\','/') | Sort-Object -Unique)
$result = [ordered]@{
    task=32
    scope='sba adapter boundary only; no NEU or UHC flow re-investigation'
    status='STATIC_BOUNDARY_NARROWED_NATIVE_OWNER_UNMATCHED'
    attempt='attempt-01'
    admitted_baseline=[ordered]@{record='record017';identities=667;source='coordinator-provided baseline';independently_reclassified=$false;changed=$false}
    original_jar=[ordered]@{path='lunar-original.jar';bytes=58984756;sha256='6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'}
    original_schema_class_sha256='7c5f02813e28858336388ba637580f88115a6888b0e04133cbd1c07e37f12c46'
    owners=$owners
    nativeOwner=$null
    nativeIdStatus='UNMATCHED'
    new_static_proof_obtained=$true
    new_native_ownership_proof_obtained=$false
    runtimeActivationProven=$false
    runtimeOwnershipProven=$false
    behavioralReviewCompleted=$false
    classes_recovered=0
    identities_admitted=0
    shared_files_edited=@()
    network_used=$false
    private_profiles_accessed=$false
    target_or_native_execution=$false
    nested_agents=$false
    toolchain='Eclipse Temurin OpenJDK 21.0.11+10; inert Java source-launcher classfile reader and javap -p -s -c -l'
    measurements=[ordered]@{probe=$probe;factory_and_references=$supplement;schema_options=90;schema_types=[ordered]@{Boolean=86;Color=3;Float=1};pinned_decisive_inputs=$verification.input_files_verified}
    resolved_boundaries=@(
        [ordered]@{kind='schema';owner=$owners.sba_schema;method='<clinit>';descriptor='()V';pcs=@(9,14,17,34,35,38,44,50,53);finding='Exact [sba,enabled] path, Boolean false default, notifyClient, ENABLED store; all 90 paths remain sba';evidence='evidence/sba_schema.javap.txt'},
        [ordered]@{kind='factory';owner=$owners.native_registry;method='OOOCIICRRROIHORCROOOOOIRIHCHRO';descriptor='()Ljava/util/Set;';constructor_sites=107;literal_getter_resolutions=107;sba_matches=0;constructor_descriptors=[ordered]@{'()V'=105;'(Z)V'=2};false_argument_pcs=@(1319,1353);false_constructor_pcs=@(1320,1354);evidence='evidence/registry-native-id-join.json'},
        [ordered]@{kind='excluded_parent';owner=$owners.skyblock_parent;method='getId';descriptor='()Ljava/lang/String;';pcs=@(0,2);literal='SKYBLOCK';normalized='skyblock';matches_sba=$false;constructor_pc_in_factory=1156;evidence='evidence/skyblock_parent.javap.txt'},
        [ordered]@{kind='native_normalization';owner=$owners.adapter;method='OOCOIOIHCHOOHHROIHHRIRHIOCCOHO';descriptor=('(Ljava/lang/String;L'+$owners.native_base+';)Z');pcs=@(1,4,8,13,16);finding='UPPER_UNDERSCORE -> LOWER_HYPHEN native getId, then equalsIgnoreCase; existing Task33 boundary applied to exact SBA and Skyblock operands';evidence='evidence/adapter.javap.txt'},
        [ordered]@{kind='external_inventory';owner=$owners.adapter;method='CIOOHHCHIIHOOIIRRIIHHRCOICOIOC';descriptor='(Lcom/lunarclient/apollo/modsetting/v1/InstalledModsRequest;)V';pcs=@(0,2,5,8,11,14,94,105,191,200);external_api='com/moonsworth/lunar/ichor/api/IchorAPI.getPipeline(Ljava/lang/Object;)Ljava/util/Optional;';external_cast='com/moonsworth/lunar/ichor/CRIHCRIRROOHHOHCCHOCIICHHIRRHR';external_stream='RIRIRRORIOIRRRRIHORHIIOCRROOCC()Ljava/util/stream/Stream;';finding='External inventory response path; no native constructor or registration in reviewed method';evidence='evidence/adapter.javap.txt'},
        [ordered]@{kind='external_id_serialization';owner=$owners.adapter;method='ICOIIRIRRICCHHCCHRIHCHIROCOOHO';descriptor='(Lcom/moonsworth/lunar/ichor/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC;)Lcom/lunarclient/apollo/modsetting/v1/Mod;';pcs=@(4,7,12,23,28);finding='External getId copied directly to Mod.Builder.setId, not normalized or adapted into native contract';evidence='evidence/adapter.javap.txt'}
    )
    caveats=@(
        'No native owner or option-path rewrite proved; keep sba UNMATCHED.',
        '107 direct factory constructors resolved; this does not exhaust later mutable Set insertion or runtime transformation.',
        '26 nonliteral/no-Code native getters remain outside the 107 direct constructor getter resolutions.',
        'CP/key probes cover exact whitelist and key variants, not computed strings or arbitrary external implementations.',
        'Main JAR has zero com/moonsworth/lunar/ichor implementation classes; separate genesis navigation source not established as exact bytecode supplier.',
        'Superseded root-level prototype native closure/getter results are invalid; accepted results are only in evidence/probe-02/.',
        'No source recovery, strict equivalence, runtime execution, activation, rendering or whole-client-readiness proof.'
    )
    next_action='Trace an exact repository-supplied external artifact implementing the required Ichor identities or an original operand inserting an sba-normalizing native object/path rewrite; preserve input hash provenance and unmatched status until then.'
    verification=[ordered]@{status=$verification.status;evidence='evidence/verification.json';inventory='inventory.json';inventory_self_excluded=$true;inventory_check='VerifyInventory.ps1'}
    evidence_paths=@('REPORT.md','evidence/input-hashes.json','evidence/owners.json','evidence/sba_schema.javap.txt','evidence/apollo_mods.javap.txt','evidence/adapter.javap.txt','evidence/native_registry.javap.txt','evidence/skyblock_parent.javap.txt','evidence/native_base.javap.txt','evidence/registry-constructor-operands.csv','evidence/registry-native-id-join.json','evidence/registry-other-calls.csv','evidence/sba-reference-rows.csv','evidence/sba-external-references.csv','evidence/sba-options.csv','evidence/adapter-bootstrap-rows.csv','evidence/unresolved-native-getters.csv','evidence/probe-02/probe-summary.json','evidence/probe-02/sba-constant-pool.csv','evidence/probe-02/sba-option-key-overlap.csv','evidence/probe-02/native-types.csv','evidence/probe-02/native-id-getters.csv','evidence/verification.json','evidence/commands.txt','evidence/execution-notes.md')
    commands_actually_run=@('& ./decompiled/agent45-wave2/32-sba-adapter/attempt-01/Capture.ps1 (prototype invocation; see execution-notes.md)','& "C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe" ./decompiled/agent45-wave2/32-sba-adapter/attempt-01/SbaStaticProbe.java ./lunar-original.jar ./decompiled/agent45-wave2/32-sba-adapter/attempt-01/evidence/probe-02','& ./decompiled/agent45-wave2/32-sba-adapter/attempt-01/Supplement.ps1','& ./decompiled/agent45-wave2/32-sba-adapter/attempt-01/Verify.ps1','& ./decompiled/agent45-wave2/32-sba-adapter/attempt-01/Finalize.ps1','& ./decompiled/agent45-wave2/32-sba-adapter/attempt-01/VerifyInventory.ps1')
    changed_files=$changed
}
$result | ConvertTo-Json -Depth 18 | Set-Content $resultPath -Encoding utf8
$entries = @(Get-ChildItem $PSScriptRoot -File -Recurse | Where-Object FullName -ne $inventoryPath | Sort-Object FullName | ForEach-Object {
    [ordered]@{path=[IO.Path]::GetRelativePath($PSScriptRoot,$_.FullName).Replace('\','/');bytes=$_.Length;sha256=(Get-FileHash $_.FullName -Algorithm SHA256).Hash.ToLowerInvariant()}
})
[ordered]@{schema='task32-artifact-inventory-v1';self_excluded='inventory.json';files=$entries} | ConvertTo-Json -Depth 6 | Set-Content $inventoryPath -Encoding utf8
$readback = Get-Content $resultPath -Raw | ConvertFrom-Json
if ($readback.nativeIdStatus -ne 'UNMATCHED' -or $readback.runtimeActivationProven) { throw 'Result claim guard failed' }
[ordered]@{status=$readback.status;artifact_count_including_inventory=($entries.Count+1);result_json=$resultPath;inventory_json=$inventoryPath} | ConvertTo-Json
