param([string]$Repository = (Resolve-Path (Join-Path $PSScriptRoot '../..')).Path)
$ErrorActionPreference = 'Stop'
$guiDocs = Join-Path $Repository 'fabric-mod/docs/deobfuscated-modules/native-gui'
$guiManifest = Import-Csv -Delimiter "`t" (Join-Path $guiDocs 'CLASS-MANIFEST.tsv')
$guiMaps = Import-Csv -Delimiter "`t" (Join-Path $guiDocs 'CLASS-MAPPING.tsv')
$guiTraces = Import-Csv -Delimiter "`t" (Join-Path $guiDocs 'INSTRUCTION-TRACES.tsv')
$guiProvenance = @{}
Get-Content (Join-Path $guiDocs 'PROVENANCE.tsv') | ForEach-Object {
    $guiParts = $_.Split("`t", 2); $guiProvenance[$guiParts[0]] = $guiParts[1]
}
function Assert-Gui([bool]$Condition, [string]$Message) {
    if (!$Condition) { throw $Message }
}
function Get-GuiEntryHash($Archive, [string]$Name) {
    $guiEntry = $Archive.GetEntry($Name)
    Assert-Gui ($null -ne $guiEntry) "Missing class entry: $Name"
    $guiStream = $guiEntry.Open()
    try {
        return [Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($guiStream)).ToLowerInvariant()
    } finally { $guiStream.Dispose() }
}
Assert-Gui ((Get-FileHash -Algorithm SHA256 (Join-Path $Repository 'lunar-original.jar')).Hash.ToLowerInvariant() -eq $guiProvenance.original_jar_sha256) 'Original JAR hash mismatch'
$guiOriginal = [IO.Compression.ZipFile]::OpenRead((Join-Path $Repository 'lunar-original.jar'))
$guiSelected = [IO.Compression.ZipFile]::OpenRead((Join-Path $PSScriptRoot 'generated/original-selected.jar'))
$guiMapped = [IO.Compression.ZipFile]::OpenRead((Join-Path $PSScriptRoot 'generated/mapped-selected.jar'))
try {
    foreach ($guiRow in $guiManifest) {
        Assert-Gui ((Get-GuiEntryHash $guiOriginal $guiRow.original_entry) -eq $guiRow.sha256) "Original class hash mismatch: $($guiRow.original_entry)"
        Assert-Gui ((Get-GuiEntryHash $guiSelected $guiRow.original_entry) -eq $guiRow.sha256) "Selected class hash mismatch: $($guiRow.original_entry)"
        Assert-Gui ((Get-GuiEntryHash $guiMapped $guiRow.mapped_entry) -eq $guiRow.mapped_sha256) "Mapped class hash mismatch: $($guiRow.mapped_entry)"
    }
} finally { $guiOriginal.Dispose(); $guiSelected.Dispose(); $guiMapped.Dispose() }
$guiSources = Import-Csv -Delimiter "`t" (Join-Path $guiDocs 'SOURCE-HASHES.tsv')
foreach ($guiRow in $guiSources) {
    Assert-Gui ((Get-FileHash -Algorithm SHA256 (Join-Path $guiDocs $guiRow.source_path)).Hash.ToLowerInvariant() -eq $guiRow.sha256) "Source hash mismatch: $($guiRow.source_path)"
}
foreach ($guiRow in (Import-Csv -Delimiter "`t" (Join-Path $guiDocs 'ARTIFACT-HASHES.tsv'))) {
    Assert-Gui ((Get-FileHash -Algorithm SHA256 (Join-Path $Repository $guiRow.artifact_path)).Hash.ToLowerInvariant() -eq $guiRow.sha256) "Artifact hash mismatch: $($guiRow.artifact_path)"
}
foreach ($guiMap in $guiMaps) {
    $guiJavaPath = Join-Path $guiDocs ('source/mapped/' + $guiMap.readable_internal_name + '.java')
    Assert-Gui (Test-Path $guiJavaPath) "Named source missing: $guiJavaPath"
}
Assert-Gui ($guiManifest.Count -eq [int]$guiProvenance.selected_classes) 'Class count mismatch'
Assert-Gui ($guiMaps.Count -eq [int]$guiProvenance.explicit_class_aliases) 'Class alias count mismatch'
Assert-Gui ($guiTraces.Count -eq [int]$guiProvenance.compared_methods) 'Method trace count mismatch'
Assert-Gui (@($guiTraces | Where-Object comparison -ne 'MATCH').Count -eq 0) 'A method trace did not match'
$guiFailures = @(Get-ChildItem (Join-Path $guiDocs 'source') -Recurse -Filter '*.java' |
    Select-String -Pattern '\$VF:|couldn.t be decompiled|Decompilation failed')
Assert-Gui ($guiFailures.Count -eq 0) 'Decompiler failure markers found'
$guiWarnings = @(Get-ChildItem (Join-Path $PSScriptRoot 'generated') -Filter '*-vineflower.log' |
    Select-String -Pattern '^WARN:').Count
$guiResults = @(
    'Static evidence verification PASS',
    "Original JAR SHA-256: $($guiProvenance.original_jar_sha256)",
    "Class entries verified against original, selected and mapped JARs: $($guiManifest.Count)",
    "Readable owner sources present: $($guiMaps.Count)",
    "Source files hashed and checked: $($guiSources.Count)",
    "Matching method instruction traces: $($guiTraces.Count)",
    "Decompiler failure markers: $($guiFailures.Count)",
    "Decompiler warning lines retained in logs: $guiWarnings",
    'No Gradle, game execution, git commands, production writes or runtime validation.'
)
$guiResults | Set-Content -Encoding utf8 (Join-Path $guiDocs 'VERIFICATION.txt')
$guiResults
