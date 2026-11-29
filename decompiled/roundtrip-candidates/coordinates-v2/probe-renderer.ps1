$ErrorActionPreference = 'Stop'
$workspace = (Resolve-Path (Join-Path $PSScriptRoot '../../..')).Path
$own = Join-Path $workspace 'decompiled/roundtrip-candidates/coordinates-v2'
$package = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR'
$original = [IO.File]::ReadAllText((Join-Path $own "sources/$package/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.java"))
$marker = '    protected class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
$start = $original.IndexOf($marker, [StringComparison]::Ordinal)
if ($start -lt 0) { throw 'Missing exact renderer declaration' }
$body = $original.Substring($start).TrimEnd()
if (!$body.EndsWith("}`n}") -and !$body.EndsWith("}`r`n}")) { throw 'Unexpected source suffix' }
$body = $body.Substring(0, $body.LastIndexOf('}')).TrimEnd()
$body = $body.Replace($marker, 'class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC')
$body = $body.Replace('extends OHICCRROROHOORIOHHOIHIHHIRCOHC<String>', 'extends com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC<String>')
$oldConstructor = 'public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(float f, float f2) {'
$newConstructor = "final OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CCOCIHROCHOOHRCCIRRCOCHIOCIORI;`n        public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO`$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO outer, float f, float f2) {"
$body = $body.Replace($oldConstructor, $newConstructor)
$superCall = 'super(f, f2, com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.TOP_LEFT);'
$body = $body.Replace($superCall, "$superCall`n            this.CCOCIHROCHOOHRCCIRRCOCHIOCIORI = outer;")
$body = $body.Replace('OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.this', 'this.CCOCIHROCHOOHRCCIRRCOCHIOCIORI')
$header = @'
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC.CRHICOOOCRHRIIHHOHHCRHICHIHROC;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import org.jetbrains.annotations.Nullable;
'@
$fileName = 'OOCOIOIHCHOOHHROIHHRIRHIOCCOHO$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java'
$target = Join-Path $own "renderer-probe/$package/$fileName"
New-Item -ItemType Directory (Split-Path $target) -Force | Out-Null
[IO.File]::WriteAllText($target, $header + "`n" + $body + "`n", [Text.UTF8Encoding]::new($false))
$manifest = Get-Content (Join-Path $workspace 'fabric-mod/tools/deobfuscation/roundtrip-batches/coordinates-v2.json') -Raw | ConvertFrom-Json
$manifest.sourceRoot = 'decompiled/roundtrip-candidates/coordinates-v2/renderer-probe'
$manifest.sources = @("$package/$fileName")
$manifest.hiddenClasspathClasses = @(
 'com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC',
 'com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO',
 'com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
)
$evidence = Join-Path $own 'evidence/renderer-probe'
New-Item -ItemType Directory $evidence -Force | Out-Null
$manifestPath = Join-Path $evidence 'manifest.json'
$manifest | ConvertTo-Json -Depth 10 | Set-Content $manifestPath -Encoding utf8
Push-Location $workspace
try {
 & 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe' -Xmx768m 'fabric-mod/tools/deobfuscation/OriginalRoundtrip.java' --workspace-root . --manifest $manifestPath --output 'fabric-mod/build/deobfuscation/roundtrip-agent-coordinates-v2/renderer-probe' --javac 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javac.exe'
 Copy-Item 'fabric-mod/build/deobfuscation/roundtrip-agent-coordinates-v2/renderer-probe/report.json' "$evidence/report.json"
 Copy-Item 'fabric-mod/build/deobfuscation/roundtrip-agent-coordinates-v2/renderer-probe/compile.log' "$evidence/compile.log"
 Get-Content "$evidence/compile.log"
} finally { Pop-Location }
