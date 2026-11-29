param([string]$Run = 'run-01')
$ErrorActionPreference = 'Stop'
Set-StrictMode -Version Latest
if ($Run -notmatch '^[a-z0-9][a-z0-9-]{0,39}$') { throw 'Invalid run name' }
$Root = [IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../../..'))
$Candidate = Join-Path $Root 'decompiled/roundtrip-candidates/hud-math-parity-v4'
$Build = Join-Path $Root 'fabric-mod/build/deobfuscation/roundtrip-agent-hud-math-parity-v4'
$Evidence = Join-Path $Candidate "evidence/$Run"
$Output = Join-Path $Build $Run
$Helper = Join-Path $Build "helper-$Run"
$Java = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe'
$Javac = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/javac.exe'
$Source = Join-Path $Root 'fabric-mod/tools/deobfuscation/PureHudMathParity.java'
foreach ($p in @($Evidence, $Output, $Helper)) { if (Test-Path -LiteralPath $p) { throw "Refusing existing run path: $p" } }
New-Item -ItemType Directory -Path $Evidence, $Helper -Force | Out-Null
function Write-Json($Path, $Value) { $Value | ConvertTo-Json -Depth 30 | Set-Content -LiteralPath $Path -Encoding utf8NoBOM }
function File-Record([string]$Relative) {
    $p = Join-Path $Root $Relative
    [ordered]@{ path=$Relative; bytes=(Get-Item -LiteralPath $p).Length; sha256=(Get-FileHash -LiteralPath $p -Algorithm SHA256).Hash.ToLowerInvariant() }
}
$V = 'com/moonsworth/lunar/client/util/IROHHIRHRCOOHRHIOOCRHCHHIIRRII'
$S = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOOIOHCCCRHHIIRHHIORRIOIRORICO'
$VB = 'decompiled/roundtrip-candidates/hud-editor-v3'
$SB = 'decompiled/roundtrip-candidates/hud-editor-v2'
$Protected = @(
    'lunar-original.jar',
    'fabric-mod/tools/deobfuscation/OriginalRoundtrip.java',
    'fabric-mod/tools/deobfuscation/OriginalSourceCompiler.java',
    'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java',
    'fabric-mod/tools/deobfuscation/roundtrip-batches/hud-editor-v3.json',
    'fabric-mod/tools/deobfuscation/roundtrip-batches/hud-editor-v2.json',
    'fabric-mod/docs/deobfuscation/roundtrip/hud-editor-v3.md',
    'fabric-mod/docs/deobfuscation/roundtrip/hud-editor-v2.md',
    "$VB/sources/$V.java", "$SB/sources/$S.java",
    "$VB/evidence/trial-05-final/report.json", "$SB/evidence/final/report.json",
    "$VB/evidence/trial-05-final/class-equivalence.compact.json", "$SB/evidence/final/class-equivalence.compact.json",
    "$VB/proof-workspace/fabric-mod/build/trial-05-final/classes/$V.class",
    "fabric-mod/build/deobfuscation/roundtrip-agent-hud-editor-v2/final/classes/$S.class"
)
$Before = @($Protected | ForEach-Object { File-Record $_ })
Write-Json (Join-Path $Evidence 'protected-before.json') $Before
$Exited = $false
try {
    # Match saved class hashes against the previous strict reports, without invoking their tools.
    $Links = @(
        [ordered]@{ report="$VB/evidence/trial-05-final/class-equivalence.compact.json"; entry="$V.class"; rebuilt="$VB/proof-workspace/fabric-mod/build/trial-05-final/classes/$V.class"; original='1fef792469d56602d372509793c9f833e463ff62cf43498c17fbd17df0f9fc6b'; expected_status='MATCH' },
        [ordered]@{ report="$SB/evidence/final/class-equivalence.compact.json"; entry="$S.class"; rebuilt="fabric-mod/build/deobfuscation/roundtrip-agent-hud-editor-v2/final/classes/$S.class"; original='6196ff22e89a6d8e6317c19da2cf04aa2bc071fcda17a9c95dc65a047f942bf3'; expected_status='MISMATCH' }
    )
    $Provenance = foreach ($link in $Links) {
        $r = Get-Content -LiteralPath (Join-Path $Root $link.report) -Raw | ConvertFrom-Json
        $selected = @($r.results | Where-Object entry -CEQ $link.entry)
        if ($selected.Count -ne 1) { throw 'Prior strict entry is absent or ambiguous' }
        $item = $selected[0]
        $actual = File-Record $link.rebuilt
        if ($item.recompiled_sha256 -cne $actual.sha256 -or $item.original_sha256 -cne $link.original -or $item.status -cne $link.expected_status) { throw 'Saved strict provenance mismatch' }
        [ordered]@{ previous_report=$link.report; previous_report_sha256=(File-Record $link.report).sha256; entry=$link.entry; original_sha256=$item.original_sha256; saved_generated=$actual; strict_status=$item.status; strict_differences=$item.differences }
    }
    Write-Json (Join-Path $Evidence 'saved-input-provenance.json') @($Provenance)
    $CompileArgs = @('--release','17','-proc:none','-encoding','UTF-8','-g:none','-d',$Helper,$Source)
    $RunArgs = @('-Xint','-Xmx128m','-cp',$Helper,'PureHudMathParity','--root',$Root,'--output',$Output)
    Write-Json (Join-Path $Evidence 'commands.json') ([ordered]@{
        cwd=$Root; compile=[ordered]@{executable=$Javac; arguments=$CompileArgs; purpose='compile only NEW standalone evidence tool, never target classes'};
        evaluate=[ordered]@{executable=$Java; arguments=$RunArgs};
        java_sha256=(Get-FileHash -LiteralPath $Java -Algorithm SHA256).Hash.ToLowerInvariant();
        javac_sha256=(Get-FileHash -LiteralPath $Javac -Algorithm SHA256).Hash.ToLowerInvariant();
        helper_source=(File-Record 'fabric-mod/tools/deobfuscation/PureHudMathParity.java')
    })
    & $Javac @CompileArgs *> (Join-Path $Evidence 'helper-compile.log')
    $CompileExit = $LASTEXITCODE
    Write-Json (Join-Path $Evidence 'compile-exit.json') ([ordered]@{helper_compile_exit=$CompileExit; target_compiles=0})
    if ($CompileExit -ne 0) { throw "Helper compilation failed: $CompileExit" }
    & $Java @RunArgs *> (Join-Path $Evidence 'evaluate.log')
    $EvalExit = $LASTEXITCODE
    Write-Json (Join-Path $Evidence 'evaluate-exit.json') ([ordered]@{evaluation_exit=$EvalExit})
    # Preserve actual reports even when parity fails. Never convert a failed run to a PASS.
    if (Test-Path -LiteralPath $Output) { Get-ChildItem -LiteralPath $Output -File | Copy-Item -Destination $Evidence }
    if ($EvalExit -ne 0) { throw "Evaluation failed: $EvalExit" }
    $r = Get-Content -LiteralPath (Join-Path $Evidence 'report.json') -Raw | ConvertFrom-Json
    if ($r.status -cne 'PASS' -or $r.failures -ne 0 -or $r.JVM_verified -or $r.fullclient) { throw 'Report did not pass bounded checks' }
    $Exited = $true
} finally {
    $After = @($Protected | ForEach-Object { File-Record $_ })
    Write-Json (Join-Path $Evidence 'protected-after.json') $After
    $Drift = @(for ($i=0; $i -lt $Before.Count; $i++) { if ($Before[$i].sha256 -cne $After[$i].sha256) { $Before[$i].path } })
    Write-Json (Join-Path $Evidence 'protected-check.json') ([ordered]@{unchanged=($Drift.Count -eq 0); guarded_files=$Before.Count; changed=$Drift; completed=$Exited})
    if ($Drift.Count -ne 0) { throw "Protected input drift: $($Drift -join ', ')" }
}
Write-Output "PASS $Run; durable evidence: $Evidence"
