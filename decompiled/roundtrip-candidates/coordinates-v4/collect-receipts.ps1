. "$PSScriptRoot/common.ps1"
foreach($p in @("$evidence/capture-tool/protected-after.json","$evidence/protected-after-audit.json","$evidence/selected-audit.json")){
    if(-not (Test-Path $p)){throw "Completion receipt not yet available: $p"}
}
$dir="$evidence/driver-logs"
if(Test-Path $dir){if(@(Get-ChildItem -LiteralPath $dir -Force).Count){throw 'Existing completed/partial receipt collection requires inspection'}}else{Fresh $dir}
$logRoot='C:/Users/PC/.local/share/opencode/shell/03e088bbd2f256ae5e7bf8d254718f8c22bfaede'
$commands=@(
    [ordered]@{id='sh_228139ef9001D8rJ6l7bYt5487';command="& './decompiled/roundtrip-candidates/coordinates-v4/setup.ps1'";role='Completed setup after interrupted empty-directory preparations'},
    [ordered]@{id='sh_228152351001eBGj0ZdHrcvtZJ';command="& './decompiled/roundtrip-candidates/coordinates-v4/run-trial.ps1' -Name 'trial-01-renderer-locals'";role='Completed all trial1 measurements; supplemental javap stopped on variable-name validation'},
    [ordered]@{id='sh_22817063e001g1FzBOD0UBedft';command="& './decompiled/roundtrip-candidates/coordinates-v4/complete-trial.ps1' -Trial 'trial-01-renderer-locals'";role='Only missing javap and trial-result publication; no completed measurement repeated'},
    [ordered]@{id='sh_22817aada001mcmXJ02DAvuO2z';command="& './decompiled/roundtrip-candidates/coordinates-v4/run-trial.ps1' -Name 'trial-02-renderer-sequence'";role='Completed trial2 source compilation and all pre-capture stages'},
    [ordered]@{id='sh_2281b8ad1001Yvs9GsKsMfIl3C';command="& './decompiled/roundtrip-candidates/coordinates-v4/apply-capture.ps1'";role='Restorer tool compiled; driver pin hashing failed before first transformation'},
    [ordered]@{id='sh_2281ce1e80019JER5TPskxhnqK';command="& './decompiled/roundtrip-candidates/coordinates-v4/apply-capture.ps1'";role='Reused compiled restorer and saved mapping; first field transform and final strict gate'},
    [ordered]@{id='sh_2282156000011z08b4HdDQVGQZ';command="& './decompiled/roundtrip-candidates/coordinates-v4/audit-evidence.ps1'";role='Read-only selected artifact gates and original-scope inventory'}
)
$logs=@()
foreach($c in $commands){
    $from="$logRoot/$($c.id).out";$to="$dir/$($c.id).log"
    if(Test-Path $from){
        Copy-Item -LiteralPath $from -Destination $to
        $logs+=[ordered]@{command=$c.command;role=$c.role;hostLogAvailable=$true;hostLog=(Record $from);durableLog=(Record $to)}
    }else{
        $logs+=[ordered]@{command=$c.command;role=$c.role;hostLogAvailable=$false;expiredHostPath=$from;durableExternalProcessDiagnostics='All invoked JDK process stdout/stderr, arguments, hashes and exit receipts were saved synchronously in owned evidence; wrapper completion notifications were additionally observed in session history'}
    }
}
Json "$dir/index.json" ([ordered]@{schema='coordinates-v4-driver-log-index-v1';logs=$logs;collectionRecovery='Initial Copy-Item failed because the host removes transient shell logs after completion delivery. Empty owned collection directory was inspected and reused. No compiler/verifier/transform was rerun.';cancelledPreparations=@([ordered]@{command="& 'decompiled/roundtrip-candidates/coordinates-v4/setup.ps1'";backgroundId='sh_2280e84d9001rubTLwsznH3kwO';state='cancelled by server restart before receipts'},[ordered]@{command="& 'decompiled/roundtrip-candidates/coordinates-v4/setup.ps1'";state='foreground request interrupted by server restart before receipts'});guardOnlyStop=[ordered]@{command="& './decompiled/roundtrip-candidates/coordinates-v4/apply-capture.ps1'";exit=1;diagnostic='Existing mapping or transform state requires explicit inspection';toolInvocations=0};environmentProbe=[ordered]@{python='Unavailable WindowsApps alias; Python was never used for any experiment';shell='PowerShell';networkUsed=$false};completedMeasurementsRepeated=0})
[ordered]@{driverLogs=$logs.Count;index=(Record "$dir/index.json")}|ConvertTo-Json
