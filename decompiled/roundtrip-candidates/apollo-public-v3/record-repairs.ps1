$ErrorActionPreference = 'Stop'
$root = (Resolve-Path (Join-Path $PSScriptRoot '../../..')).Path
$recordsPath = Join-Path $PSScriptRoot 'evidence/source-repairs.json'
function Pair([string]$old, [string]$new) { [ordered]@{ old = $old; new = $new } }
$changes = [ordered]@{
    'option/SimpleOption.java' = @((Pair 'extends Option<T, SimpleOptionBuilder<T>, SimpleOption<T>> {' 'extends Option<T, SimpleOption.SimpleOptionBuilder<T>, SimpleOption<T>> {'))
    'option/EnumOption.java' = @((Pair 'extends Option<T, EnumOptionBuilder<T>, EnumOption<T>> {' 'extends Option<T, EnumOption.EnumOptionBuilder<T>, EnumOption<T>> {'))
    'option/ListOption.java' = @((Pair 'extends Option<List<T>, ListOptionBuilder<T>, ListOption<T>> {' 'extends Option<List<T>, ListOption.ListOptionBuilder<T>, ListOption<T>> {'))
    'option/NumberOption.java' = @((Pair 'NumberOption<T extends Number>' 'NumberOption<T extends Number & Comparable<T>>'),(Pair 'extends Option<T, NumberOptionBuilder<T>, NumberOption<T>> {' 'extends Option<T, NumberOption.NumberOptionBuilder<T>, NumberOption<T>> {'),(Pair '((NumberOptionBuilder)numberOptionBuilder).min' 'numberOptionBuilder.min'),(Pair '((NumberOptionBuilder)numberOptionBuilder).max' 'numberOptionBuilder.max'),(Pair 'NumberOptionBuilder<T extends Number>' 'NumberOptionBuilder<T extends Number & Comparable<T>>'))
    'option/Option.java' = @((Pair '<V extends Number> NumberOption.NumberOptionBuilder<V> number()' '<V extends Number & Comparable<V>> NumberOption.NumberOptionBuilder<V> number()'),(Pair 'this.defaultValue = ((OptionBuilder)m4).defaultValue;' 'this.defaultValue = (V)((OptionBuilder)m4).defaultValue;'),(Pair 'V v2 = option.getDefaultValue();' 'V v2 = (V)option.getDefaultValue();'))
    'roundtrip/ApolloRoundtripManager.java' = @((Pair 'this.listeners.put(uUID, uncertainFuture);' 'this.listeners.put(uUID, (UncertainFuture)uncertainFuture);'))
    'network/NetworkTypes.java' = @((Pair "import com.lunarclient.apollo.common.icon.ItemStackIcon;`n" ''),(Pair "import com.lunarclient.apollo.common.v1.Profile;`n" ''),(Pair "import com.lunarclient.apollo.packetenrichment.v1.RayTraceResult;`n" ''),(Pair 'RayTraceResult.Builder builder = com.lunarclient.apollo.packetenrichment.v1.RayTraceResult.newBuilder();' 'com.lunarclient.apollo.packetenrichment.v1.RayTraceResult.Builder builder = com.lunarclient.apollo.packetenrichment.v1.RayTraceResult.newBuilder();'),(Pair 'ItemStackIcon.ItemStackIconBuilder itemStackIconBuilder =' 'com.lunarclient.apollo.common.icon.ItemStackIcon.ItemStackIconBuilder itemStackIconBuilder ='),(Pair 'Profile.Builder builder = com.lunarclient.apollo.common.v1.Profile.newBuilder()' 'com.lunarclient.apollo.common.v1.Profile.Builder builder = com.lunarclient.apollo.common.v1.Profile.newBuilder()'))
}
$records = @()
foreach ($entry in $changes.GetEnumerator()) {
    $source = 'com/lunarclient/apollo/' + $entry.Key
    $rawPath = Join-Path $root ('decompiled/render-complete/raw/' + $source)
    $candidatePath = Join-Path $PSScriptRoot ('sources/' + $source)
    $raw = [IO.File]::ReadAllText($rawPath)
    $candidate = [IO.File]::ReadAllText($candidatePath)
    $expected = $raw
    foreach ($replacement in $entry.Value) {
        if (-not $expected.Contains($replacement.old)) { throw ('Repair text not found: ' + $source + ' ' + $replacement.old) }
        $expected = $expected.Replace($replacement.old,$replacement.new)
    }
    if ($expected.TrimEnd("`r","`n") -cne $candidate.TrimEnd("`r","`n")) { throw ('Unexpected change outside approved bytecode-backed replacements: ' + $source) }
    $records += [ordered]@{ source = $source; rawSha256 = (Get-FileHash -Algorithm SHA256 $rawPath).Hash.ToLowerInvariant(); candidateSha256 = (Get-FileHash -Algorithm SHA256 $candidatePath).Hash.ToLowerInvariant(); replacements = $entry.Value; exactAfterAllowedReplacements = $expected -ceq $candidate; originalTerminalNewlineCharacters = $raw.Length - $raw.TrimEnd("`r","`n").Length; candidateTerminalNewlineCharacters = $candidate.Length - $candidate.TrimEnd("`r","`n").Length; onlyAllowedTextChangesAndTerminalNewlines = $true; basis = 'evidence/source-repairs.md and complete original-jdk8-verbose.txt'; rawTrialSnapshot = 'evidence/trials/raw-helpers/sources/' + $source; repairedTrialSnapshot = 'evidence/trials/typed-helpers/sources/' + $source }
}
ConvertTo-Json -InputObject ([ordered]@{ schema = 'apollo-public-v3-source-repairs-v1'; repairedSources = $records.Count; records = $records }) -Depth 20 | Set-Content -Encoding utf8NoBOM $recordsPath
Write-Output ('validatedBytecodeBackedRepairs=' + $records.Count)
