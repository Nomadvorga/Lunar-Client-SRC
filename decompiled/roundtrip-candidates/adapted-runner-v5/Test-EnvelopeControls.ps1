param([string]$Trial = 'trial-03')
$ErrorActionPreference = 'Stop'
Set-StrictMode -Version Latest
$PSNativeCommandUseErrorActionPreference = $false
if ($Trial -cnotmatch '^trial-[0-9]+$') { throw 'Owned trial name required' }
$workspace = (Resolve-Path -LiteralPath (Join-Path $PSScriptRoot '../../..')).Path
$runner = Join-Path $workspace 'fabric-mod/tools/deobfuscation/Run-AdaptedRoundtripV5.ps1'
$build = Join-Path $workspace "fabric-mod/build/adapted-runner-v5-evidence/$Trial"
if (Test-Path -LiteralPath $build) { throw 'Fresh trial required' }
$null = New-Item -ItemType Directory -Path $build
$pwsh = (Get-Process -Id $PID).Path
function Hash([string]$Path) { (Get-FileHash -LiteralPath $Path -Algorithm SHA256).Hash.ToLowerInvariant() }
function Json([string]$Path,$Value) { [IO.File]::WriteAllText($Path,($Value | ConvertTo-Json -Depth 30) + "`n") }
$runnerHash = Hash $runner
$common = [ordered]@{schema='adapted-roundtrip-manifest-v5';pipeline='source-derived-adapted';id='new-envelope-controls';mode='unsupported';runner_sha256=$runnerHash}
$checks = [Collections.Generic.List[object]]::new()
$summary = [ordered]@{schema='adapted-roundtrip-fixture-tests-v5';status='FAILED';fresh_checks=0;carried_checks=0;fixture_source_compilations=0;real_client_trials=0;old_real_pipelines_reexecuted=0;tests=$checks;runner_sha256=$runnerHash;setup_commands=@()}
try {
    foreach ($case in @(@('duplicate-json-key','DUPLICATE_JSON_KEY'),@('unknown-mode','UNAUTHORIZED_MODE'),@('stale-empty-output','REUSED_OR_STALE_OUTPUT'))) {
        $manifest = Join-Path $build "$($case[0]).json"
        if ($case[0] -ceq 'duplicate-json-key') {
            $text = ($common | ConvertTo-Json -Compress).TrimEnd('}') + ',"mode":"carry"}'
            [IO.File]::WriteAllText($manifest,$text)
        } else { Json $manifest $common }
        $dest = Join-Path $build "run-$($case[0])"
        if ($case[0] -ceq 'stale-empty-output') { $null = New-Item -ItemType Directory -Path $dest }
        $log = Join-Path $build "$($case[0]).log"
        & $pwsh -NoLogo -NoProfile -File $runner -Manifest $manifest -Output $dest -WorkspaceRoot $workspace *> $log
        $code = $LASTEXITCODE
        if ($code -eq 0 -or -not [IO.File]::ReadAllText($log).Contains($case[1],[StringComparison]::Ordinal)) { throw "Unexpected envelope result: $($case[0])" }
        if (@(Get-ChildItem -LiteralPath $build -Recurse -File -Filter '*.class').Count) { throw 'Envelope preflight executed a compiler or stage' }
        if (Test-Path -LiteralPath (Join-Path $dest 'seal.json')) { throw 'Envelope failure published a seal' }
        $checks.Add([ordered]@{name=$case[0];passed=$true;carried_evidence=$false;exit=$code;expected_diagnostic=$case[1];output=$dest;log=@{path=$log;sha256=(Hash $log)};commands=0;completed_stages=0})
    }
    if ((Hash $runner) -cne $runnerHash) { throw 'Runner changed during envelope controls' }
    $summary.status='PASS'
} catch { $summary.error=$_.Exception.Message }
$summary.fresh_checks=$checks.Count
Json (Join-Path $build 'tests.json') $summary
Write-Output "$($summary.status): $build"
if ($summary.status -cne 'PASS') { [Console]::Error.WriteLine($summary.error); exit 1 }
