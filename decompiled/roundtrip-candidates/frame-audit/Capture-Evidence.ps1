param(
    [string]$WorkspaceRoot = (Resolve-Path (Join-Path $PSScriptRoot '../../..')).Path,
    [string]$Jdk = 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot',
    [string]$RunName = 'final-01'
)
$ErrorActionPreference = 'Stop'
Set-StrictMode -Version Latest
if ($RunName -notmatch '^[A-Za-z0-9_-]+$') { throw 'RunName must be a simple fresh directory name' }
$proof = Join-Path $WorkspaceRoot "fabric-mod/build/deobfuscation/roundtrip-agent-frame-audit/$RunName"
$evidence = Join-Path $PSScriptRoot "evidence/$RunName"
if ((Test-Path $proof) -or (Test-Path $evidence)) { throw 'Fresh proof and evidence directories required' }
New-Item -ItemType Directory -Path "$proof/tool-classes","$proof/tmp",$evidence | Out-Null
$source = Join-Path $WorkspaceRoot 'fabric-mod/tools/deobfuscation/StackMapFrameAudit.java'
$original = Join-Path $WorkspaceRoot 'lunar-original.jar'
$firstCycle = Join-Path $WorkspaceRoot 'fabric-mod/build/deobfuscation/original-roundtrip/20261129-163524-2608a754'
$java = Join-Path $Jdk 'bin/java.exe'
$javac = Join-Path $Jdk 'bin/javac.exe'
$protectedPaths = @('lunar-original.jar','fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java',
    'fabric-mod/tools/deobfuscation/OriginalRoundtrip.java','fabric-mod/docs/deobfuscation/roundtrip/f3.md',
    'fabric-mod/docs/deobfuscation/roundtrip/hud-editor.md','fabric-mod/docs/deobfuscation/roundtrip/events.md')
foreach ($batch in @('f3','hud-editor','events')) {
    $protectedPaths += Get-ChildItem -LiteralPath "$firstCycle/$batch/classes" -Filter '*.class' -Recurse -File |
        ForEach-Object { [IO.Path]::GetRelativePath($WorkspaceRoot,$_.FullName).Replace('\','/') }
}
function Hash-Record([string]$Path) {
    $full = if ([IO.Path]::IsPathRooted($Path)) { $Path } else { Join-Path $WorkspaceRoot $Path }
    [ordered]@{path=[IO.Path]::GetRelativePath($WorkspaceRoot,$full).Replace('\','/');sha256=(Get-FileHash -Algorithm SHA256 -LiteralPath $full).Hash.ToLowerInvariant();bytes=(Get-Item -LiteralPath $full).Length}
}
$before = @($protectedPaths | ForEach-Object { Hash-Record $_ })
$commands = [Collections.Generic.List[object]]::new()
function Invoke-Recorded([string]$Id,[string]$Executable,[string[]]$Argv) {
    $logPath = Join-Path $proof "$Id.log"
    & $Executable @Argv *> $logPath
    $exitCode = $LASTEXITCODE
    $commands.Add([ordered]@{id=$Id;executable=$Executable;arguments=$Argv;exit_code=$exitCode;log=(Hash-Record $logPath)})
    if ($exitCode -ne 0) { throw "$Id failed with exit $exitCode; see $logPath" }
}
Invoke-Recorded 'compile' $javac @('--release','17','-proc:none','-implicit:none','-encoding','UTF-8','-d',"$proof/tool-classes",$source)
$common = @('-Xmx512m',"-Djava.io.tmpdir=$proof/tmp",'-cp',"$proof/tool-classes",'StackMapFrameAudit')
Invoke-Recorded 'self-test-jdk17' $java ($common + @('--self-test','--output',"$evidence/self-test.json"))
$summaries = @()
foreach ($batch in @('f3','hud-editor','events')) {
    $report = "$evidence/$batch.json"
    Invoke-Recorded "audit-$batch" $java ($common + @('--original',$original,'--recompiled',"$firstCycle/$batch/classes",'--output',$report))
    $r = Get-Content -Raw -LiteralPath $report | ConvertFrom-Json
    $summaries += [ordered]@{batch=$batch;report=(Hash-Record $report);classes=$r.candidate_class_entries;summary=$r.summary}
}
$after = @($protectedPaths | ForEach-Object { Hash-Record $_ })
if (($before | ConvertTo-Json -Compress) -ne ($after | ConvertTo-Json -Compress)) { throw 'Protected input hash changed during audit' }
$manifest = [ordered]@{
    schema='stack-map-frame-audit-evidence-v1';diagnostic_only=$true;strict_match_proven=$false;whole_client_parity=$false;runtime_tested=$false
    workspace=$WorkspaceRoot;first_cycle_directory=$firstCycle;tool_source=(Hash-Record $source);capture_script=(Hash-Record $PSCommandPath)
    self_test=(Hash-Record "$evidence/self-test.json");self_test_summary=(Get-Content -Raw "$evidence/self-test.json" | ConvertFrom-Json).summary
    protected_inputs_unchanged=$true;protected_inputs=$after;commands=$commands;summaries=$summaries
}
$manifest | ConvertTo-Json -Depth 40 | Set-Content -Encoding utf8NoBOM -LiteralPath "$evidence/evidence.json"
$summaries | ForEach-Object { "{0}: {1}" -f $_.batch,($_.summary | ConvertTo-Json -Depth 10 -Compress) }
