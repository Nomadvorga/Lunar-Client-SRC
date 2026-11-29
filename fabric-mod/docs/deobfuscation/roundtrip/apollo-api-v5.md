# Apollo API v5: four new complete source closures

November 29, 2026. The new ordinary manifest
`fabric-mod/tools/deobfuscation/roundtrip-batches/apollo-api-v5.json` selects four
previously untested sources, each emitting exactly one original class:

```text
com/lunarclient/apollo/command/type/LunarClientCommand.class
com/lunarclient/apollo/module/packetenrichment/raytrace/MissResult.class
com/lunarclient/apollo/module/packetenrichment/raytrace/RayTraceResult.class
com/lunarclient/apollo/stats/metadata/PlatformMetadata.class
```

All four independently MATCH under the unchanged strict verifier. The final
registered subset has `selected=4 matched=4 mismatched=0 original_missing=0
unresolved=0 original_only=17428 errors=0 selected_scope=MATCH`. Its runner,
compiler and verifier exit codes are all 0. These are four new ordinary
identities and zero adapted identities, with no overlap against the frozen
155 ordinary + 23 adapted baseline or 92 historical metadata-restored holders.
Manifest SHA256: `b1ec470a1a49760852c1990b07a32c0eac772031601cfcf650484f93dee186c1`.

This recovers the ray-trace abstract base and concrete miss result, a generic
Lunar Client command specialization, and the platform metadata base. These are
small API/contract closures: no new packet handling, networking, updater or
metadata producer implementation is accepted. Each accepted source is a
byte-identical copy of its CFR raw source. No adaptation or source patch was
needed, and dependency originals are not counted.

The coordinator's v5 instructions and all four earlier Apollo scope reports
were read first. All previously attempted Apollo sources were excluded, including
unchanged real differences and original annotation blockers. The bounded new
selection inventories 33 source closures and 36 original classes, all major 52.
Complete original verbose disassembly preceded compilation. Original metadata
inspection found type-annotation boundaries in 24 concrete module implementation
sources and the HTTP manager; those 25 files were not compiled. They have no
fresh strict result, and the inspection does not prove metadata is their only
obstacle. The waypoint implementation's anonymous class and nested serializer
remain in this original inventory without partial acceptance.

Actual installed JDK8 compiled the eight remaining sources using unchanged
`OriginalRoundtrip.java`: `-source 8 -target 8 -proc:none -implicit:none -g:none`,
UTF-8, an empty sourcepath and 768 MB heap. The explicit classpath contains only
the protected original JAR and the existing local Lombok 1.18.30 annotation JAR,
with processing disabled. JDK21 launches the runner and strict verifier; it does
not emulate JDK8 compilation. No local dependency was replaced or downloaded.

| New compiler experiment | Sources | Compiler exit | Emitted/strictly compared | MATCH | MISMATCH | UNRESOLVED | Runner result |
| --- | ---: | ---: | ---: | ---: | ---: | ---: | --- |
| `raw-supported` | 8 | 0 | 9 | 5 | 4 | 0 | `VERIFICATION_FAILED` |
| `registered` | 4 | 0 | 4 | 4 | 0 | 0 | `STRUCTURAL_MATCH` |

The budget was three exploratory experiments plus one registered complete
passing subset; only one exploratory experiment and the final registered subset
were needed. Exactly two strict invocations occurred. No completed historical
compiler/oracle/fixture run was repeated. The evidence readback checks existing
saved results and bytes only.

All selected failures remain durable and excluded:

| Source, relative to `com/lunarclient/apollo/` | Complete retained failure |
| --- | --- |
| `module/packetenrichment/PacketEnrichmentImpl.java` | Six StackMapTable differences: receiver plus five event lambdas. |
| `network/ApolloNetworkManager.java` | Three StackMapTable differences: send, receive and UUID receive lambda. |
| `version/ApolloVersion.java` | Constructor and update-comparison StackMapTable differences. |
| `version/ApolloVersionManager.java` | InnerClasses ordering, local-slot/instruction and frame differences; 23 strict facts retained. Its matching synthetic `$1` is not accepted independently. |

The raw-supported archive retains all nine emitted classes, and the registered
archive all four final outputs. Full original/candidate verbose disassemblies
preserve details beyond abbreviated canonical diagnostic strings. No failed
closure, nested fragment or original dependency increases the accepted count.

Durable root: `decompiled/roundtrip-candidates/apollo-api-v5/`. Read `RESULT.md`
for the exact entries, commands, limits and artifact map. `source-justification.md`
explains each accepted closure. `evidence/source-dispositions.json` enumerates
all 33 sources; `evidence/trials/` preserves source snapshots, commands, compiler
arguments/logs, exact selected reports, complete emitted class archives and
disassemblies. `evidence/evidence-readback.json` checks all original selected
class bytes, archived outputs and compact/full report correspondence, retaining
every full-report property except the original-only name array and preserving
its exact count. `protected-hashes.json` records before/after input identity.
`inventory.json` enumerates all owned durable artifacts, this note and the new
manifest, excluding itself only; its terminal SHA256 is returned to the
coordinator after readback. No ignored build path is counted as durable without
its copied evidence.

Reproduction requires a fresh disposable output directory and actual JDK8;
the completed measurement must not be replayed to recover its results. The
recorded final invocation, expressed from the repository root, is:

```powershell
$root = (Get-Location).Path
& 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe' `
 '-Xmx768m' (Join-Path $root 'fabric-mod/tools/deobfuscation/OriginalRoundtrip.java') `
 '--workspace-root' $root `
 '--manifest' (Join-Path $root 'fabric-mod/tools/deobfuscation/roundtrip-batches/apollo-api-v5.json') `
 '--output' (Join-Path $root 'fabric-mod/build/apollo-api-v5-measurements/registered') `
 '--javac' 'C:/Program Files/Eclipse Adoptium/jdk-8.0.492.9-hotspot/bin/javac.exe' `
 '--timeout-seconds' '120'
```

Protected main JAR SHA256:
`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.
Unchanged strict oracle SHA256:
`cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`.
Unchanged runner SHA256:
`63d7507081512b07ef3a75ca6e31990f6dda38d5fc3199b2fc398333a0cc6a0a`.
Actual javac 1.8.0_492 SHA256:
`37bd5f9042329bf7f4e8988f44c8b24dc1902d4f3799b9cd7638691fc7773a30`.
Lombok JAR SHA256:
`14151b47582d570b4de16a147ece3bdbd19ace4aee5bde3a5578c87db9ecb998`.

Acceptance establishes only unchanged `resolved-class-structure-v1` equality
under its existing debug/constant-pool policy. It is not byte identity, source
identity, JVM type-flow verification, external linkage, whole-client parity or
runtime equivalence. Writes stayed within the exclusive new candidate directory,
manifest, this note and `fabric-mod/build/apollo-api-v5-measurements/`. Old
sources, shared tools, recovery overlays, runtime code and protected archives
were untouched. No Git command, sibling agent, target execution, network,
download, fabricated dependency, source/output graft, metadata stripping,
lookup-view adaptation or oracle relaxation was used.
