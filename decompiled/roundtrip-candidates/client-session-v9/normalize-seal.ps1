$ErrorActionPreference = 'Stop'
$scope = Join-Path $PSScriptRoot '.'
$source = Join-Path $scope 'seal.mjs'
$draft = Join-Path $scope 'evidence/seal-draft-nul.bin'
if (Test-Path -LiteralPath $draft) { throw 'Do not replay draft normalization' }
$bytes = [IO.File]::ReadAllBytes($source)
[IO.File]::WriteAllBytes($draft, $bytes)
$text = [Text.Encoding]::UTF8.GetString($bytes)
$count = ($text.ToCharArray() | Where-Object { [int]$_ -eq 0 } | Measure-Object).Count
if ($count -eq 0) { throw 'Expected diagnosed template-literal NUL delimiters absent' }
$text = $text.Replace([string][char]0, '\x60')
[IO.File]::WriteAllText($source, $text, [Text.UTF8Encoding]::new($false))
$receipt = @{
  observedAtUtc = [DateTime]::UtcNow.ToString('o')
  diagnostic = 'File read tool refused the initial unexecuted seal driver as binary because its template literal used NUL delimiters; no JS compiler or child was run.'
  toolReadError = 'Cannot read binary file: decompiled/roundtrip-candidates/client-session-v9/seal.mjs'
  toolReadNumericExit = $null
  change = 'Replaced actual U+0000 delimiters inside the template literal with JavaScript hexadecimal string escapes for a backtick; no report content changed.'
  replacements = $count
  originalDraft = $draft
  originalDraftSha256 = (Get-FileHash -LiteralPath $draft -Algorithm SHA256).Hash.ToLower()
  normalizedDriver = $source
  normalizedDriverSha256 = (Get-FileHash -LiteralPath $source -Algorithm SHA256).Hash.ToLower()
  finalSealDriverNotExecutedYet = $true
}
$json = $receipt | ConvertTo-Json -Depth 5
[IO.File]::WriteAllText((Join-Path $scope 'evidence/seal-draft-normalization.json'), $json + "`n", [Text.UTF8Encoding]::new($false))
$json
