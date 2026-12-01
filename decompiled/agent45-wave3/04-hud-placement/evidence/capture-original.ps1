$ErrorActionPreference = 'Stop'
$root = (Resolve-Path (Join-Path $PSScriptRoot '..\..\..\..')).Path
$task = (Resolve-Path (Join-Path $PSScriptRoot '..')).Path
$jar = Join-Path $root 'lunar-original.jar'
$headPath = Join-Path $root 'decompiled/agent45-wave2/52-buffered-stream-recovery/admitted-identities-head020.json'
$javaHome = 'C:\Program Files\Eclipse Adoptium\jdk-21.0.11.10-hotspot'
$javap = Join-Path $javaHome 'bin\javap.exe'
$evidence = Join-Path $task 'evidence'
$commands = Join-Path $evidence 'commands'
$bytecode = Join-Path $evidence 'original-javap'
New-Item -ItemType Directory -Force -Path $commands, $bytecode | Out-Null

$owners = @(
    @{ key = 'placement-base'; owner = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC' },
    @{ key = 'placement-contract'; owner = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/HRIIORRRCCIIHRRIOHOHHIHROCIOHI' },
    @{ key = 'placement-render-subclass'; owner = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC' },
    @{ key = 'placement-anchor-enum'; owner = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO' },
    @{ key = 'scale-owner'; owner = 'com/moonsworth/lunar/client/COCIOCRRHIIRIROIHICIROOIIHCHIR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO' },
    @{ key = 'scale-settings'; owner = 'com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOOIOHCCCRHHIIRHHIORRIOIRORICO/HRIIORRRCCIIHRRIOHOHHIHROCIOHI/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO' },
    @{ key = 'scale-ratio'; owner = 'com/moonsworth/lunar/client/COCRHOOHOCCIIRORRHHCRCHOHHCHCI/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO' },
    @{ key = 'scale-utility'; owner = 'com/moonsworth/lunar/client/util/OCCCRIOCCCOCOHHROCOICRIIHCICIC' },
    @{ key = 'scaled-resolution'; owner = 'com/moonsworth/lunar/client/util/IICICHCOORCHOCOHHHRIICIRCOOROC' }
)

function Get-Sha256([byte[]] $Bytes) {
    return [Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($Bytes)).ToLowerInvariant()
}
function Get-FileSha256([string] $Path) {
    return (Get-FileHash -Algorithm SHA256 -LiteralPath $Path).Hash.ToLowerInvariant()
}

$jarHash = Get-FileSha256 $jar
$head = Get-Content -Raw -LiteralPath $headPath | ConvertFrom-Json
$headMap = @{}
foreach ($item in $head) { $headMap[$item.entry] = $item.pipeline }
$headCounts = @{
    total = $head.Count
    ordinary = @($head | Where-Object pipeline -eq 'ordinary').Count
    adapted = @($head | Where-Object pipeline -eq 'adapted').Count
}

$javaVersionOut = Join-Path $commands 'java-version.stdout.txt'
$javaVersionErr = Join-Path $commands 'java-version.stderr.txt'
& (Join-Path $javaHome 'bin\java.exe') -version 1> $javaVersionOut 2> $javaVersionErr
$javaExit = $LASTEXITCODE
$javacVersionOut = Join-Path $commands 'javac-version.stdout.txt'
$javacVersionErr = Join-Path $commands 'javac-version.stderr.txt'
& (Join-Path $javaHome 'bin\javac.exe') -version 1> $javacVersionOut 2> $javacVersionErr
$javacExit = $LASTEXITCODE
$versionReceipt = [ordered]@{
    java = [ordered]@{ executable = (Join-Path $javaHome 'bin\java.exe'); args = @('-version'); exit = $javaExit; stdout_sha256 = (Get-FileSha256 $javaVersionOut); stderr_sha256 = (Get-FileSha256 $javaVersionErr) }
    javac = [ordered]@{ executable = (Join-Path $javaHome 'bin\javac.exe'); args = @('-version'); exit = $javacExit; stdout_sha256 = (Get-FileSha256 $javacVersionOut); stderr_sha256 = (Get-FileSha256 $javacVersionErr) }
}
$versionReceipt | ConvertTo-Json -Depth 8 | Set-Content -Encoding utf8 (Join-Path $commands 'tool-versions.json')

$zip = [System.IO.Compression.ZipFile]::OpenRead($jar)
try {
    $inventory = foreach ($item in $owners) {
        $internal = $item.owner
        $all = @($zip.Entries | Where-Object { $_.FullName -eq "$internal.class" -or $_.FullName.StartsWith("$internal`$", [StringComparison]::Ordinal) -and $_.FullName.EndsWith('.class', [StringComparison]::Ordinal) } | Sort-Object FullName)
        $closure = foreach ($entry in $all) {
            $stream = $entry.Open()
            try {
                $memory = [System.IO.MemoryStream]::new()
                try {
                    $stream.CopyTo($memory)
                    $bytes = $memory.ToArray()
                    $entryName = $entry.FullName
                    [ordered]@{
                        entry = $entryName
                        sha256 = (Get-Sha256 $bytes)
                        admitted_pipeline = $(if ($headMap.ContainsKey($entryName)) { $headMap[$entryName] } else { $null })
                    }
                } finally { $memory.Dispose() }
            } finally { $stream.Dispose() }
        }
        $binary = $internal.Replace('/', '.')
        $out = Join-Path $bytecode ($item.key + '.javap.txt')
        $err = Join-Path $commands ($item.key + '.stderr.txt')
        & $javap -classpath $jar -c -p -s $binary 1> $out 2> $err
        $exitCode = $LASTEXITCODE
        $receipt = [ordered]@{
            key = $item.key
            executable = $javap
            arguments = @('-classpath', 'lunar-original.jar', '-c', '-p', '-s', $binary)
            original_jar_sha256 = $jarHash
            exit = $exitCode
            stdout_path = (Resolve-Path $out).Path.Substring($root.Length + 1).Replace('\', '/')
            stdout_sha256 = (Get-FileSha256 $out)
            stderr_path = (Resolve-Path $err).Path.Substring($root.Length + 1).Replace('\', '/')
            stderr_sha256 = (Get-FileSha256 $err)
        }
        $receiptPath = Join-Path $commands ($item.key + '.json')
        $receipt | ConvertTo-Json -Depth 8 | Set-Content -Encoding utf8 $receiptPath
        [ordered]@{
            key = $item.key
            owner = $internal
            original_entry = "$internal.class"
            closure_class_count = @($closure).Count
            original_closure = @($closure)
            head020_overlap = @($closure | Where-Object { $_.admitted_pipeline -ne $null }).Count
            javap_exit = $exitCode
            javap_receipt = (Resolve-Path $receiptPath).Path.Substring($root.Length + 1).Replace('\', '/')
            javap_stdout_sha256 = $receipt.stdout_sha256
        }
    }
} finally { $zip.Dispose() }

$report = [ordered]@{
    schema = 'agent45-wave3-hud-placement-original-evidence-v1'
    original_jar = [ordered]@{ path = 'lunar-original.jar'; sha256 = $jarHash }
    admission_baseline = [ordered]@{ path = 'decompiled/agent45-wave2/52-buffered-stream-recovery/admitted-identities-head020.json'; sha256 = (Get-FileSha256 $headPath); counts = $headCounts }
    java = $versionReceipt
    owners = @($inventory)
}
$report | ConvertTo-Json -Depth 16 | Set-Content -Encoding utf8 (Join-Path $evidence 'original-closure-inventory.json')
Write-Output "Captured $($owners.Count) javap outputs; original JAR $jarHash; head020 $($headCounts.total) ($($headCounts.ordinary) ordinary / $($headCounts.adapted) adapted)."
