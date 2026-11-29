$ErrorActionPreference = 'Stop'
$root = (Resolve-Path (Join-Path $PSScriptRoot '../../..')).Path
$specs = @(
    [ordered]@{ source = 'roundtrip/ApolloResponse.java'; originalOrder = @('ApolloResponseBuilderImpl','ApolloResponseBuilder'); candidateOrder = @('ApolloResponseBuilder','ApolloResponseBuilderImpl') },
    [ordered]@{ source = 'module/modsetting/InstalledModsResponse.java'; originalOrder = @('InstalledModsResponseBuilderImpl','InstalledModsResponseBuilder'); candidateOrder = @('InstalledModsResponseBuilder','InstalledModsResponseBuilderImpl') },
    [ordered]@{ source = 'module/transfer/TransferResponse.java'; originalOrder = @('TransferResponseBuilderImpl','TransferResponseBuilder','Status'); candidateOrder = @('Status','TransferResponseBuilder','TransferResponseBuilderImpl') }
)
function Block([string]$text, [string]$name) {
    $marker = if ($name -eq 'Status') { '    public static enum Status {' } elseif ($name.EndsWith('Impl')) { "    @Generated`n    private static final class " + $name + "`n" } else { "    @Generated`n    public static abstract class " + $name + '<' }
    $start = $text.IndexOf($marker,[StringComparison]::Ordinal)
    if ($start -lt 0) { throw ('Declaration not found: ' + $name) }
    $end = $text.IndexOf("`n    }",$start,[StringComparison]::Ordinal) + 6
    if ($end -le $start) { throw ('Declaration end not found: ' + $name) }
    [pscustomobject]@{ start = $start; end = $end; text = $text.Substring($start,$end - $start) }
}
$records = @()
foreach ($spec in $specs) {
    $source = 'com/lunarclient/apollo/' + $spec.source
    $rawPath = Join-Path $root ('decompiled/render-complete/raw/' + $source)
    $candidatePath = Join-Path $PSScriptRoot ('sources/' + $source)
    $raw = [IO.File]::ReadAllText($rawPath)
    $candidate = [IO.File]::ReadAllText($candidatePath)
    $blocks = @{}
    foreach ($name in $spec.originalOrder) { $blocks[$name] = Block $raw $name }
    $prefix = $raw.Substring(0,$blocks[$spec.originalOrder[0]].start)
    $suffix = $raw.Substring($blocks[$spec.originalOrder[-1]].end)
    $expected = $prefix + [String]::Join("`n`n", @($spec.candidateOrder | ForEach-Object { $blocks[$_].text })) + $suffix
    if ($expected.TrimEnd("`r","`n") -cne $candidate.TrimEnd("`r","`n")) { throw ('Declaration reorder changed other text: ' + $source) }
    $records += [ordered]@{ source = $source; rawSha256 = (Get-FileHash -Algorithm SHA256 $rawPath).Hash.ToLowerInvariant(); candidateSha256 = (Get-FileHash -Algorithm SHA256 $candidatePath).Hash.ToLowerInvariant(); originalDeclarationOrder = $spec.originalOrder; candidateDeclarationOrder = $spec.candidateOrder; unchangedBlockSha256 = @($spec.originalOrder | ForEach-Object { [ordered]@{ name = $_; sha256 = [Convert]::ToHexString([Security.Cryptography.SHA256]::HashData([Text.Encoding]::UTF8.GetBytes($blocks[$_].text))).ToLowerInvariant() } }); allBlocksAndSurroundingTextUnchangedExceptTerminalNewlines = $true; originalTerminalNewlineCharacters = $raw.Length - $raw.TrimEnd("`r","`n").Length; candidateTerminalNewlineCharacters = $candidate.Length - $candidate.TrimEnd("`r","`n").Length; exactAfterAllowedReorder = $expected -ceq $candidate; originalInnerClassesOrder = 'evidence/original-jdk8-verbose.txt'; rejectedCandidateDisassembly = 'evidence/trials/typed-helpers/candidate-jdk8-verbose.txt'; rejectedStrictComparison = 'evidence/trials/typed-helpers/strict.compact.json'; passingStrictComparison = 'evidence/trials/declaration-order/strict.compact.json'; rationale = 'Actual JDK8 emits listed nested declarations in reverse source declaration order. Reorder whole unchanged source blocks to reproduce original InnerClasses entry order; no attributes or compiler outputs are patched.' }
}
ConvertTo-Json -InputObject ([ordered]@{ schema = 'apollo-public-v3-declaration-repair-v1'; records = $records }) -Depth 20 | Set-Content -Encoding utf8NoBOM (Join-Path $PSScriptRoot 'evidence/declaration-repairs.json')
Write-Output ('validatedUnchangedDeclarationReorders=' + $records.Count)
