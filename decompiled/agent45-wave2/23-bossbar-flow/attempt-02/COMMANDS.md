# Executed commands and reproduction

All commands ran with working directory `D:/projects/Lunar-client-crack`. Reads/searches used the declared repository file tools and PowerShell; no network tool or target entrypoint was used.

Before the retry request, the retained partial collection ran:

```powershell
Get-Item lunar-original.jar | Select-Object FullName,Length
python --version
& 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/javap.exe' -version
Get-Content fabric-mod/build/deobfuscation/bytecode/inheritance.csv -TotalCount 2
Get-Content fabric-mod/build/deobfuscation/bytecode/references.csv -TotalCount 2
& './decompiled/agent45-wave2/23-bossbar-flow/collect.ps1'
```

Python was unavailable. The partial collection succeeded and is preserved in the parent directory. The retry ran:

```powershell
& './decompiled/agent45-wave2/23-bossbar-flow/attempt-02/collect.ps1'
& './decompiled/agent45-wave2/23-bossbar-flow/attempt-02/verify.ps1'
```

The first verification returned FAIL (24 method groups) because its instruction regex did not accept CRLF endings. Its JSON was copied with `Copy-Item -LiteralPath .../evidence/static-assertions.json -Destination .../evidence/static-assertions.failed-01.json` before correcting the local regex. The next verification returned FAIL (one field-set group); that JSON was preserved as `static-assertions.failed-02.json` with the same command pattern. Direct read of `evidence/cancellable.javap.txt:76–84` showed original `putfield #3`; the local expected CP #2 was corrected to #3.

Subsequent invocations of the same verification command passed: first 40 groups/142 instruction checks, then 43 groups/164 instruction checks after adding preview/text/bootstrap assertions, then 43/164 with strengthened capture-to-original checksum and inventory readback checks. The final verification is repeated after writing REPORT.md, LIMITS.md, this command record and result.json, so the final inventory covers the complete deliverable.

Collection internals and exact per-owner invocations are recorded in `evidence/commands.txt`: JDK `javap -version`, then `javap -p -c -s -l -v -classpath <original JAR> <exact class>` for 12 classes. Both collection and verification use `System.IO.Compression.ZipFile.OpenRead`, SHA-256, `Get-FileHash`, and read-only CSV filtering. The assertion script parses those captures, checks exact original byte offsets/operands, writes owned JSON, and checks its inventory by rereading it.

Additional measurement commands used `Import-Csv` for the owned selected CSVs, `Group-Object target_name,target_descriptor` to inspect selected entry calls, `ConvertFrom-Json`/`Select-Object` for owned manifests/check summaries, and `Get-ChildItem` for owned registration captures. These commands read only repository/owned files. No Gradle task, full-JAR regeneration, compiler, client, native library or service was launched.
