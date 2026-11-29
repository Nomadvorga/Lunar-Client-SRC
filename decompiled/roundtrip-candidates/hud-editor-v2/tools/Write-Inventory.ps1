$ErrorActionPreference = 'Stop'
$root = 'D:/projects/Lunar-client-crack'
Set-Location $root
$candidate = 'decompiled/roundtrip-candidates/hud-editor-v2'
$build = 'fabric-mod/build/deobfuscation/roundtrip-agent-hud-editor-v2'
$java21 = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe'
$java17 = 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/java.exe'
$javac17 = 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javac.exe'
$javap17 = 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javap.exe'
$toolchain = @()
foreach ($tool in @(@{executable=$java21;arguments=@('-version')},@{executable=$java17;arguments=@('-version')},@{executable=$javac17;arguments=@('-version')},@{executable=$javap17;arguments=@('-version')})) {
    $toolArgs = $tool.arguments
    $text = & $tool.executable @toolArgs 2>&1
    $exit = $LASTEXITCODE
    $toolchain += @{executable=$tool.executable;arguments=$tool.arguments;exit=$exit;output=($text -join "`n");sha256=(Get-FileHash $tool.executable -Algorithm SHA256).Hash.ToLower()}
    if ($exit -ne 0) { throw "Tool version failed: $($tool.executable)" }
}
@{tools=$toolchain;node_version=(& node --version);powershell_version=$PSVersionTable.PSVersion.ToString();target_execution=$false} |
    ConvertTo-Json -Depth 15 | Set-Content "$candidate/evidence/toolchain.json" -Encoding utf8
$commands = @(
    '& decompiled/roundtrip-candidates/hud-editor-v2/tools/Invoke-Proof.ps1 -Manifest decompiled/roundtrip-candidates/hud-editor-v2/experiments/scoped-loop/manifest.json -Run scoped-loop',
    '& decompiled/roundtrip-candidates/hud-editor-v2/tools/Invoke-Proof.ps1 -Manifest fabric-mod/tools/deobfuscation/roundtrip-batches/hud-editor-v2.json -Run final',
    '& decompiled/roundtrip-candidates/hud-editor-v2/tools/Invoke-Proof.ps1 -Manifest decompiled/roundtrip-candidates/hud-editor-v2/matched-units.json -Run matched-units',
    '& decompiled/roundtrip-candidates/hud-editor-v2/tools/Inspect-Inputs.ps1',
    'node decompiled/roundtrip-candidates/hud-editor-v2/tools/Collect-Evidence.mjs',
    '& decompiled/roundtrip-candidates/hud-editor-v2/tools/Write-Inventory.ps1')
@{working_directory=$root;commands=$commands;generated_javap_commands="$candidate/evidence/recompiled-javap-commands.json"} |
    ConvertTo-Json -Depth 10 | Set-Content "$candidate/evidence/reproduction-commands.json" -Encoding utf8
$files = @(Get-ChildItem $candidate -File -Recurse | Where-Object {$_.Name -ne 'artifact-hashes.json'}) + @(
    Get-Item fabric-mod/tools/deobfuscation/roundtrip-batches/hud-editor-v2.json,fabric-mod/docs/deobfuscation/roundtrip/hud-editor-v2.md
)
$records = @($files | Sort-Object FullName -Unique | ForEach-Object {
    @{path=$_.FullName.Substring($root.Length+1).Replace('\','/');size=$_.Length;sha256=(Get-FileHash $_.FullName -Algorithm SHA256).Hash.ToLower()}
})
$buildFiles = @(Get-ChildItem $build -File -Recurse | Where-Object {$_.Name -in @('report.json','class-equivalence.json','compiler.args','compile.log') -or $_.FullName -match '\\classes\\.*\.class$'})
$buildRecords = @($buildFiles | Sort-Object FullName | ForEach-Object {
    @{path=$_.FullName.Substring($root.Length+1).Replace('\','/');size=$_.Length;sha256=(Get-FileHash $_.FullName -Algorithm SHA256).Hash.ToLower()}
})
@{schema='hud-editor-v2-artifact-hashes-v1';algorithm='SHA-256';self_excluded=$true;durable=$records;build_artifacts=$buildRecords} |
    ConvertTo-Json -Depth 15 | Set-Content "$candidate/evidence/artifact-hashes.json" -Encoding utf8
Write-Output "Inventoried $($records.Count) durable files and $($buildRecords.Count) build proof artifacts"
