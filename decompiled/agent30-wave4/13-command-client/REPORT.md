# Wave4 Task13 — command/client

## Result

**Qualified new owners: 0.** No source owner is recommended for admission. Scope was bounded to com/lunarclient/apollo/command and com/lunarclient/apollo/client; no shared source, verifier, admission ledger, or sealed worker tree was edited.

Six complete source-owner closures were inspected and probed in isolation:

| owner | closure | disposition |
| --- | --- | --- |
| com/lunarclient/apollo/command/AbstractApolloCommand | 1 class | unsupported RuntimeInvisibleTypeAnnotations; retained rejected |
| com/lunarclient/apollo/command/type/ApolloCommand | 1 class | unsupported RuntimeInvisibleTypeAnnotations; retained rejected |
| com/lunarclient/apollo/command/type/LunarClientCommand | 1 class | exact 705-baseline owner; excluded |
| com/lunarclient/apollo/client/mod/LunarClientMod | 2 classes | unsupported type-use metadata in the complete closure; retained rejected |
| com/lunarclient/apollo/client/version/LunarClientVersion | 2 classes | exact 705-baseline closure; excluded |
| com/lunarclient/apollo/client/version/MinecraftVersion | 1 class | exact baseline/reservation owner; pending/reserved exclusion |

The full original and emitted closure rows, source hashes, JAR member hashes, dependency provenance, compiler receipts, and verifier summaries are in esult.json. The complete task-owned file inventory is in inventory.json (the inventory file itself is intentionally excluded from its file list).

## Gates

- JDK 8 javac was invoked with -proc:none -implicit:none -sourcepath "" -source 8 -target 8, using only the genuine pinned lunar-original.jar as ABI classpath. The resulting classes are probes only and are not an admission proposal.
- Current unchanged verifier: vidence/strict/current-strict.json.
- Historical unchanged verifier: vidence/strict/historical-strict.json.
- Empty-directory negative controls: vidence/strict/negative-empty-current.json and vidence/strict/negative-empty-historical.json.
- All verifier invocations were offline and target classes were not loaded or executed.

## Boundary

No adaptation, byte substitution, stubs, sourcepath lookup, target/client/native execution, network, installation, shared-file edit, admission, or destructive Git operation was performed. Existing baseline/reservation and prior unsupported-metadata evidence remain authoritative.
