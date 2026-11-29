# Apollo API v5 result

Four new ordinary complete source closures; zero new adapted identities.
The registered manifest is
`fabric-mod/tools/deobfuscation/roundtrip-batches/apollo-api-v5.json`.

Exact new ordinary entries:

```text
com/lunarclient/apollo/command/type/LunarClientCommand.class
com/lunarclient/apollo/module/packetenrichment/raytrace/MissResult.class
com/lunarclient/apollo/module/packetenrichment/raytrace/RayTraceResult.class
com/lunarclient/apollo/stats/metadata/PlatformMetadata.class
```

Exact new adapted entries: none.

The final subset has `selected=4 matched=4 mismatched=0 original_missing=0
unresolved=0 original_only=17428 errors=0 selected_scope=MATCH`; runner, actual
JDK8 compiler and unchanged strict verifier each exit 0. The four accepted files
remain byte-identical to raw. The frozen baseline 155 ordinary, 23 adapted and
92 historical option-holder identities have zero overlap with these additions.

Exactly two new candidate compiler experiments and two strict invocations:

| Experiment | Sources | Compiler exit | Emitted | MATCH | MISMATCH | UNRESOLVED | Runner/verifier exits |
| --- | ---: | ---: | ---: | ---: | ---: | ---: | --- |
| `raw-supported` | 8 | 0 | 9 | 5 | 4 | 0 | 1 / 1 |
| `registered` | 4 | 0 | 4 | 4 | 0 | 0 | 0 / 0 |

Budget: at most three exploratory compiler experiments plus one final complete
passing subset; used one exploratory plus one registered. No old experiment,
oracle invocation or fixture suite was replayed. Preparation and evidence
readback do not compile or run target classes.

All four selected failed source closures stay excluded:

- `module/packetenrichment/PacketEnrichmentImpl.java`: six StackMapTable
  differences, in the receiver and five event-consumer lambdas.
- `network/ApolloNetworkManager.java`: three StackMapTable differences, in send,
  receive and the UUID receive lambda.
- `version/ApolloVersion.java`: two StackMapTable differences, in construction
  and update comparison.
- `version/ApolloVersionManager.java`: InnerClasses ordering, local-slot/code and
  frame differences (23 differing facts retained). Its matching `$1.class` is
  archived but not accepted or counted.

All 33 source closures were previously untested, with 36 original classes fully
inventoried and disassembled. Twenty-five source closures were not compiled
because original metadata inspection found unsupported type annotations. They
have no fresh strict result and no recovery claim. Every class emitted by both
actual compiler experiments is in a durable ZIP, including failures and the
nested matching fragment; no loose generated classes are durable.

Durable root: `decompiled/roundtrip-candidates/apollo-api-v5/`.

- `selection.json`, `source-justification.md`, `evidence/preparation.json` and
  `evidence/original-attribute-boundaries.json`: scope, no-retry/baseline guards,
  original closure identities, source basis and untouched metadata boundaries.
- `evidence/trials/{raw-supported,registered}/`: exact invocation, compiler
  arguments/logs, source snapshots, full selected strict facts, runner reports,
  full candidate disassembly, complete output hashes and emitted-class ZIPs.
- `evidence/source-dispositions.json`: all 33 dispositions, full selected
  failures and nested-class treatment.
- `evidence/evidence.json` and `evidence/evidence-readback.json`: metrics, exact
  identity additions, source/report/archive/original-byte readback and limits.
- `protected-hashes.json`: before/after hashes for every protected input.
- `inventory.json`: terminal SHA256/length inventory of every durable owned file,
  the new manifest and own doc, except the inventory itself. Its SHA256 is
  reported to the coordinator after sealing; no circular self-hash is embedded.

Own documentation: `fabric-mod/docs/deobfuscation/roundtrip/apollo-api-v5.md`.
Disposable output: `fabric-mod/build/apollo-api-v5-measurements/`.

Protected main JAR SHA256:
`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.
Protected strict oracle SHA256:
`cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`.
Protected ordinary runner SHA256:
`63d7507081512b07ef3a75ca6e31990f6dda38d5fc3199b2fc398333a0cc6a0a`.
Actual javac 1.8.0_492 SHA256:
`37bd5f9042329bf7f4e8988f44c8b24dc1902d4f3799b9cd7638691fc7773a30`.

Strict `resolved-class-structure-v1` equality is not raw class-byte identity,
whole-client parity, runtime equivalence, dependency linkage or JVM type-flow
proof. Original-only dependencies were not verified. No Git, delegation,
network, downloads, target execution, source/output grafting, annotation
stripping, lookup views or verifier changes were used.
