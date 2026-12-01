$ErrorActionPreference = 'Stop'
$root = (Resolve-Path (Join-Path $PSScriptRoot '../../..')).Path
$out = Join-Path $PSScriptRoot 'evidence'
if (Test-Path $out) { throw 'Fresh evidence destination required.' }
[IO.Directory]::CreateDirectory($out) | Out-Null
$jar = Join-Path $root 'lunar-original.jar'
$jdk = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot'
$javap = Join-Path $jdk 'bin/javap.exe'
$commands = [Collections.Generic.List[object]]::new()
$owners = [ordered]@{
    coordinator = 'com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
    module = 'com.moonsworth.lunar.client.ROHRORIOICHORHHHCRCIIRRHCCCOIR.CRIHCRIRROOHHOHCCHOCIICHHIRRHR'
    plugin = 'com.moonsworth.lunar.client.ROHRORIOICHORHHHCRCIIRRHCCCOIR.OOOIOHCCCRHHIIRHHIORRIOIRORICO'
    mixin_hook = 'com.moonsworth.lunar.client.ROHRORIOICHORHHHCRCIIRRHCCCOIR.OOOIOHCCCRHHIIRHHIORRIOIRORICO$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
    class_transform = 'com.moonsworth.lunar.client.ROHRORIOICHORHHHCRCIIRRHCCCOIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
}
foreach ($pair in $owners.GetEnumerator()) {
    $argv = @('-classpath', $jar, '-v', '-p', '-c', '-s', $pair.Value)
    $started = [DateTime]::UtcNow.ToString('o')
    $text = & $javap @argv 2>&1
    $exit = $LASTEXITCODE
    $dest = Join-Path $out ($pair.Key + '.javap.txt')
    $text | Set-Content -LiteralPath $dest -Encoding utf8
    $commands.Add([ordered]@{ executable = $javap; arguments = $argv; working_directory = $root; started_utc = $started; exit_code = $exit; output = $dest; output_sha256 = (Get-FileHash $dest -Algorithm SHA256).Hash.ToLower() })
    if ($exit -ne 0) { throw "javap failed: $($pair.Key)" }
}
$archive = [IO.Compression.ZipFile]::OpenRead($jar)
try {
    $entries = @($archive.Entries)
    $manifestNames = @('META-INF/MANIFEST.MF', 'META-INF/services/com.moonsworth.lunar.ichor.OOOIOHCCCRHHIIRHHIORRIOIRORICO')
    $resources = foreach ($name in $manifestNames) {
        $entry = $archive.GetEntry($name)
        if (-not $entry) { throw "Missing expected resource: $name" }
        $reader = [IO.StreamReader]::new($entry.Open())
        try { $content = $reader.ReadToEnd() } finally { $reader.Dispose() }
        [ordered]@{ entry = $name; content = $content; length = $entry.Length }
    }
    $originalClasses = foreach ($pair in $owners.GetEnumerator()) {
        $name = $pair.Value.Replace('.', '/') + '.class'
        $entry = $archive.GetEntry($name)
        $stream = $entry.Open()
        try { $sha = [Security.Cryptography.SHA256]::HashData($stream) } finally { $stream.Dispose() }
        [ordered]@{ label=$pair.Key; entry=$name; length=$entry.Length; sha256=[Convert]::ToHexString($sha).ToLower() }
    }
    [ordered]@{
        jar = 'lunar-original.jar'
        sha256 = (Get-FileHash $jar -Algorithm SHA256).Hash.ToLower()
        entry_count = $entries.Count
        class_count = @($entries | Where-Object FullName -like '*.class').Count
        classes = @($originalClasses)
        resources = @($resources)
        mixin_resources = @($entries | Where-Object { $_.FullName -match '(?i)mixin' -and $_.FullName -notlike '*.class' } | ForEach-Object FullName)
        minecraft_classes = @($entries | Where-Object { $_.FullName -like 'net/minecraft/*.class' } | ForEach-Object FullName)
        genesis_classes = @($entries | Where-Object { $_.FullName -like 'com/moonsworth/lunar/genesis/*.class' } | ForEach-Object FullName)
        versioned_mapping_resources = @($entries | Where-Object { $_.FullName -match '(?i)(\.kin$|mixin.*\.json$)' } | ForEach-Object FullName)
        older_coordinator_present = ($null -ne $archive.GetEntry('com/moonsworth/lunar/client/RHCIRCIHHHIORORHORCHCOIHCRHRHR.class'))
        old_modern_mixin_present = ($null -ne $archive.GetEntry('com/moonsworth/lunar/RCOORCCHCORROOCRICIICHHOIOROOI/CIHOHRHCCIIHROIICOIICCHCHRHHOH/ORHIICHHOORORCHROCCICIIICCRHHI/IROORICIORORHHCIRCHOCRHIOOCHHR.class'))
        ichor_pipeline_present = ($null -ne $archive.GetEntry('com/moonsworth/lunar/ichor/CRIHCRIRROOHHOHCCHOCIICHHIRRHR.class'))
        mixin_hook_base_present = ($null -ne $archive.GetEntry('com/moonsworth/lunar/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class'))
    } | ConvertTo-Json -Depth 12 | Set-Content -LiteralPath (Join-Path $out 'original-archive.json') -Encoding utf8
} finally { $archive.Dispose() }
$commands | ConvertTo-Json -Depth 10 | Set-Content -LiteralPath (Join-Path $out 'javap-commands.json') -Encoding utf8
Write-Output ([ordered]@{ javap_invocations = $commands.Count; evidence_directory=$out; original_sha256=(Get-FileHash $jar -Algorithm SHA256).Hash.ToLower() } | ConvertTo-Json)
