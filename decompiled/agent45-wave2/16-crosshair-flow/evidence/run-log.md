# Shell commands and diagnostics

All shell invocations used working directory `D:/projects/Lunar-client-crack` and a 120000 ms timeout. Dedicated read/grep/glob tools were also used to read the task instructions, existing module/resource guides, exact navigation sources, and the owned captures. No network or target execution occurred.

## Original capture — successful

```powershell
& './decompiled/agent45-wave2/16-crosshair-flow/capture.ps1'
```

Output: 8 captured classes; javap 21.0.11; original-JAR SHA-256 `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`. The exact nine internal javap commands (version and eight class captures) are in `commands.txt`. Class bytes were hashed from ZIP entry streams without loading or executing classes. Navigation source and capture SHA-256 values are in `input-manifest.json`.

## Verifier development — first failure

```powershell
& './decompiled/agent45-wave2/16-crosshair-flow/verify-evidence.ps1'
```

Exit 1: `Operand mismatch: crosshair-child <init> @ 441; expected , actual`. The initial CRLF-sensitive instruction regex matched no instructions, and integer indexing of the ordered expected-value dictionary selected by index instead of key. No evidence JSON had been written at this point.

## Static parser inspection — successful reads

```powershell
$text = [IO.File]::ReadAllText((Join-Path (Get-Location) 'decompiled/agent45-wave2/16-crosshair-flow/evidence/crosshair-child.javap.txt'))
$methodMatches = [regex]::Matches($text, '(?m)^  (?<signature>(?:public|private|protected).+\));\r?\n    descriptor: (?<descriptor>[^\r\n]+)')
$first = $methodMatches[0]
$block = $text.Substring($first.Index, $methodMatches[1].Index - $first.Index)
$instructionMatches = [regex]::Matches($block, '(?m)^\s{6,}(?<offset>[0-9]+): (?<instruction>[a-z][a-z0-9_]*\b[^\r\n]*)$')
[ordered]@{signature=$first.Groups['signature'].Value; methodCount=$methodMatches.Count; instructionCount=$instructionMatches.Count; offset441=@($instructionMatches | Where-Object { $_.Groups['offset'].Value -eq '441' } | ForEach-Object { $_.Groups['instruction'].Value })} | ConvertTo-Json
```

Output: the expected constructor signature, 45 methods, zero instruction matches.

```powershell
$text = [IO.File]::ReadAllText((Join-Path (Get-Location) 'decompiled/agent45-wave2/16-crosshair-flow/evidence/crosshair-child.javap.txt'))
$methodMatches = [regex]::Matches($text, '(?m)^  (?<signature>(?:public|private|protected).+\));\r?\n    descriptor: (?<descriptor>[^\r\n]+)')
$methodMatches[0].Index
$methodMatches[1].Index
$text.Substring($methodMatches[0].Index, 1400)
```

Output: positions 156680 and 180753, plus the constructor header and initial instructions. Changed the owned verifier to accept CRLF and enumerate expected dictionary entries.

## Verifier development — second failure

```powershell
& './decompiled/agent45-wave2/16-crosshair-flow/verify-evidence.ps1'
```

Exit 1: `Expected unique method: crosshair-child OOCOIOIHCHOOHHROIHHRIRHIOCCOHO ; found 4`. Supplied the full original draw descriptor in the owned verifier instead of selecting by obfuscated method name alone. No evidence JSON had been written at this point.

## Final evidence verification — successful

```powershell
& './decompiled/agent45-wave2/16-crosshair-flow/verify-evidence.ps1'
```

Output: `PASS_STATIC_EVIDENCE_CHECKS`; 8 captures; 17 proof rows; 101 offset checks; 4 bootstrap checks; 113 checks passed. Wrote `flow-proof.json` and `validation.json` only under this task's owned directory.

## Final artifact/input audit

```powershell
$owned = 'decompiled/agent45-wave2/16-crosshair-flow'
$result = Get-Content -LiteralPath "$owned/result.json" -Raw | ConvertFrom-Json
$manifest = Get-Content -LiteralPath "$owned/evidence/input-manifest.json" -Raw | ConvertFrom-Json
$proof = Get-Content -LiteralPath "$owned/evidence/flow-proof.json" -Raw | ConvertFrom-Json
$validation = Get-Content -LiteralPath "$owned/evidence/validation.json" -Raw | ConvertFrom-Json
foreach ($file in $result.changed_files) { if (!(Test-Path -LiteralPath $file -PathType Leaf)) { throw "Missing artifact: $file" } }
$actual = @(Get-ChildItem -LiteralPath $owned -Recurse -File | ForEach-Object { [IO.Path]::GetRelativePath((Get-Location).Path, $_.FullName).Replace('\', '/') })
if (@(Compare-Object ($result.changed_files | Sort-Object) ($actual | Sort-Object)).Count -ne 0) { throw 'Changed-file manifest differs from owned tree' }
foreach ($record in $manifest.records) {
    if ((Get-FileHash -LiteralPath $record.navigation_source -Algorithm SHA256).Hash.ToLowerInvariant() -ne $record.navigation_source_sha256) { throw 'Navigation source changed' }
    if ((Get-FileHash -LiteralPath "$owned/$($record.capture)" -Algorithm SHA256).Hash.ToLowerInvariant() -ne $record.capture_sha256) { throw 'Capture changed' }
}
if ((Get-FileHash -LiteralPath $manifest.original_jar -Algorithm SHA256).Hash.ToLowerInvariant() -ne $manifest.original_jar_sha256) { throw 'Original JAR changed' }
if ($proof.proofs.Count -ne 17 -or $validation.checks_passed -ne 113 -or $validation.checks_failed -ne 0) { throw 'Unexpected proof/validation totals' }
[ordered]@{status='PASS_FINAL_ARTIFACT_AND_INPUT_AUDIT'; files=$actual.Count; proof_rows=$proof.proofs.Count; checks_passed=$validation.checks_passed; original_and_navigation_hashes_unchanged=$true; scope=$owned} | ConvertTo-Json
```

This audit reads files and hashes only; it performs no target execution or document/source mutation.
