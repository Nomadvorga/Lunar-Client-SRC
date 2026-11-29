# Verified source bundle v4 workstream

This directory owns only the v4 selector, its tests, frozen selection and receipts.
The entry point is `fabric-mod/tools/deobfuscation/MaterializeVerifiedSources.ps1`.
The durable guide is `fabric-mod/docs/deobfuscation/roundtrip/verified-source-bundle-v4.md`.

Existing source, tool, original JAR and first/second/third-cycle proof bytes are
read-only inputs. Build outputs must be in a fresh directory under
`fabric-mod/build`. The final inventory excludes only itself; its SHA is the seal
reported to the coordinator. No Git, network, Gradle, client execution, Java
compilation, new oracle run or subagents are part of this workstream.
