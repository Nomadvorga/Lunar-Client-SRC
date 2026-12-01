$ErrorActionPreference = 'Stop'
$repo = [IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../..'))
$out = Join-Path $PSScriptRoot 'evidence'
$utf8 = [Text.UTF8Encoding]::new($false)
$ids = Get-Content -Raw (Join-Path $out 'identities.json') | ConvertFrom-Json
$hashes = [Collections.Generic.List[object]]::new()
$selections = [Collections.Generic.List[object]]::new()
$primary = @($ids.resource, $ids.module, $ids.hud)
$allOwners = @($ids.PSObject.Properties | ForEach-Object { $_.Value })

function Save-Selection([string]$relative, [string]$name, [string[]]$owners) {
    $inputPath = Join-Path $repo $relative
    $reader = [IO.StreamReader]::new($inputPath)
    $selected = [Collections.Generic.List[string]]::new()
    $lineNumbers = [Collections.Generic.List[int]]::new()
    $quoted = @($owners | ForEach-Object { '"' + $_ + '"' })
    $lineNumber = 1
    try {
        $selected.Add($reader.ReadLine())
        while ($null -ne ($line = $reader.ReadLine())) {
            $lineNumber++
            foreach ($needle in $quoted) {
                if ($line.Contains($needle, [StringComparison]::Ordinal)) {
                    $selected.Add($line)
                    $lineNumbers.Add($lineNumber)
                    break
                }
            }
        }
    } finally { $reader.Dispose() }
    [IO.File]::WriteAllLines((Join-Path $out $name), $selected.ToArray(), $utf8)
    $hashes.Add([ordered]@{ path = $relative; bytes = (Get-Item $inputPath).Length; sha256 = (Get-FileHash -Algorithm SHA256 $inputPath).Hash.ToLowerInvariant() })
    $selections.Add([ordered]@{ input = $relative; output = "evidence/$name"; scannedDataRows = $lineNumber - 1; selectedRows = $selected.Count - 1; originalFileLines = $lineNumbers.ToArray(); exactQuotedOwnerFilter = $owners })
}

Save-Selection 'fabric-mod/build/deobfuscation/bytecode/references.csv' 'references.csv' ($primary + @($ids.input_event, $ids.cleanup_event))
Save-Selection 'fabric-mod/build/deobfuscation/bytecode/methods.csv' 'indexed-methods.csv' $allOwners
Save-Selection 'fabric-mod/docs/generated/event-registration-flow/registration-sites.csv' 'registration-sites.csv' $primary
Save-Selection 'fabric-mod/docs/generated/event-registration-flow/class-coverage.csv' 'class-coverage.csv' $allOwners
Save-Selection 'fabric-mod/docs/generated/lambda-links/invokedynamic-sites.csv' 'lambda-sites.csv' $primary

$guideRanges = @(
    @{ path='decompiled/agent45-wave2/README.md'; start=1; end=15; name='wave2-instructions.txt' },
    @{ path='fabric-mod/docs/deobfuscation/README.md'; start=186; end=207; name='open-boundaries.txt' },
    @{ path='fabric-mod/docs/deobfuscation/HUD-EVENT-FLOWS.md'; start=3; end=14; name='hud-proof-status.txt' },
    @{ path='fabric-mod/docs/deobfuscation/HUD-EVENT-FLOWS.md'; start=88; end=113; name='hud-shared-bindings.txt' },
    @{ path='fabric-mod/docs/deobfuscation/HUD-EVENT-FLOWS.md'; start=204; end=214; name='hud-remaining-unknowns.txt' },
    @{ path='fabric-mod/docs/deobfuscation/REMAINING-MODULE-FLOWS.md'; start=26; end=35; name='module-flow-ledger.txt' },
    @{ path='fabric-mod/docs/MODULE-DEOBFUSCATION.md'; start=113; end=136; name='module-integration-status.txt' },
    @{ path='fabric-mod/docs/generated/native-module-traces.csv'; start=14; end=17; name='module-identities.txt' }
)
[IO.Directory]::CreateDirectory((Join-Path $out 'guides')) | Out-Null
foreach ($range in $guideRanges) {
    $inputPath = Join-Path $repo $range.path
    $lines = [IO.File]::ReadAllLines($inputPath)
    if ($lines.Length -lt $range.end) { throw "Invalid source range: $($range.path)" }
    $excerpt = @("SOURCE: $($range.path)") + @(for ($n=$range.start; $n -le $range.end; $n++) { '{0}: {1}' -f $n,$lines[$n-1] })
    [IO.File]::WriteAllLines((Join-Path $out "guides/$($range.name)"), [string[]]$excerpt, $utf8)
    if (-not ($hashes | Where-Object { $_.path -eq $range.path })) {
        $hashes.Add([ordered]@{ path=$range.path; bytes=(Get-Item $inputPath).Length; sha256=(Get-FileHash -Algorithm SHA256 $inputPath).Hash.ToLowerInvariant() })
    }
}
foreach ($relative in @('fabric-mod/build/deobfuscation/bytecode/report.json','fabric-mod/docs/generated/event-registration-flow/report.json')) {
    $inputPath = Join-Path $repo $relative
    $hashes.Add([ordered]@{ path=$relative; bytes=(Get-Item $inputPath).Length; sha256=(Get-FileHash -Algorithm SHA256 $inputPath).Hash.ToLowerInvariant() })
}
[IO.File]::WriteAllText((Join-Path $out 'input-manifest.json'), ($hashes.ToArray() | ConvertTo-Json -Depth 8), $utf8)
[IO.File]::WriteAllText((Join-Path $out 'index-selections.json'), ($selections.ToArray() | ConvertTo-Json -Depth 8), $utf8)
$refs = @(Import-Csv (Join-Path $out 'references.csv'))
$eventCounts = foreach ($key in @('input_event','cleanup_event')) {
    $owner = $ids.$key
    $incoming = @($refs | Where-Object { $_.target_owner -eq $owner })
    [ordered]@{
        event = $key; exactOwner = $owner
        indexedTargetReferences = $incoming.Count
        indexedNewSites = @($incoming | Where-Object { $_.opcode -eq 'new' }).Count
        indexedConstructorInvocations = @($incoming | Where-Object { $_.opcode -eq 'invokespecial' -and $_.target_name -eq '<init>' }).Count
        limitation = 'Direct symbolic instruction operands in the supplied main-JAR reference index only; excludes injected, reflective, external, native, or runtime-created producers.'
    }
}
[IO.File]::WriteAllText((Join-Path $out 'event-producer-boundary.json'), ($eventCounts | ConvertTo-Json -Depth 6), $utf8)
[ordered]@{ selections = @($selections | ForEach-Object { [ordered]@{ output=$_.output; scannedRows=$_.scannedDataRows; selectedRows=$_.selectedRows } }); eventProducerBoundary=$eventCounts } | ConvertTo-Json -Depth 6
