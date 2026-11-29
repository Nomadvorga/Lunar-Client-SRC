# Non-Apollo network and server gating v6

November 29, 2026 — sixth-cycle workstream 12.

**Final strict result: 7 MATCH / 0 MISMATCH / 0 UNRESOLVED, six complete
source units. New identities: two ordinary plus five adapted.** The complete
passing full scope is trial 3; only three target compiler experiments were used.
No additional subset compilation or historical compiler/oracle replay occurred.

The durable payload is
`decompiled/roundtrip-candidates/network-rules-v6/`. Its `RESULT.md` explains
the source/bytecode rationale and all limits. Exact identities, original and
candidate hashes, baseline exclusions, all failed observations, source-unit
closure states, commands and exit receipts are in `evidence/`. This is manual
evidence, not a fabricated registered coordinator batch.

| Source unit alias | Output count | Complete final source unit | Qualification |
| --- | ---: | --- | --- |
| SystemResolver | 1 | Yes | Ordinary, including original FunctionalInterface annotation and lambda |
| DnsSrvRedirectHandler | 1 | Yes | Adapted only: uniform dead-local frame pruning |
| ServerNameResolverGate | 1 | Yes | Adapted only: uniform dead-local frame pruning |
| ResolvedServerAddress | 2 | Yes | Ordinary outer; anonymous sibling requires exact captured-field identity restoration |
| SocketPortHelper | 1 | Yes | Source-level explicit cleanup ordering and uniform frame pruning |
| ClientChannelDefaults | 1 | Yes | Two exact private-static-synthetic method-name restorations |

Only SystemResolver is a complete ordinary source unit. The wrapper outer is
an individually ordinary-matching identity within a complete mixed source unit.
All anonymous outputs are preserved, compared and accounted for.

The ordinary identities are the following entries under
`com/moonsworth/lunar/client/CICIOCIOOCROCIORCRHOHHRRIOOHHI/`:

```text
CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.class
OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class
```

The five adapted-only identities are exact in
`evidence/new-identities.json`: SRV redirect, resolver gate, the anonymous
resolved-address wrapper, socket helper and client channel defaults. All seven
are absent from the sealed 192-entry ordinary union and 41-entry adapted index,
including manual ordinary proof. No dependency or historical Apollo option
holder is counted. Concurrent sixth-cycle additions are not aggregated here.

## Bounded measurements

| Compiler experiment | Compiler exit | Raw strict MATCH / MISMATCH | Final adapted MATCH / MISMATCH |
| --- | ---: | --- | --- |
| 01: untouched selected CFR bytes | 1 | No outputs; illegal empty interface initializers | Not run |
| 02: remove the two empty source blocks | 0 | 2 / 5 | 6 / 1 |
| 03: explicit socket cleanup source representation | 0 | 2 / 5 | **7 / 0** |

Both successful compiles emit the same seven-entry source closure. Every raw,
method-name, captured-field and pruned stage is archived and strictly compared:
eight complete strict reports, 56 class/stage observations, 25 non-MATCH
observations, nine safe class archives including the empty failed compile.
The failures are retained alongside the passing result. Full reports are
losslessly compressed; `evidence/report-views/` provides bounded views with
ordinary numeric count fields and full-report identities. The initial navigation
views remain intact, including their earlier original-only count projection.

The installed compiler is Temurin JDK 17.0.19+10 with release 17, UTF-8,
`-proc:none -implicit:none -g:none`, an empty source path, the original archive
as dependency-only bytes, and genuine existing Lombok 1.18.30. Actual command
arrays, exits, diagnostics, JDK/source/dependency pins and complete output hashes
are durable. Classpath duplicate entries and conflicting owners are checked;
no shaded donor, stub, fake annotation or download was used.

The unchanged generic adapters restore two exact synthetic lambda names and
one exact final-synthetic captured instance field, then prune dead frame locals
uniformly with compact encoding. Every emitted class is input-pinned at every
stage. Their original code/frame input flags remain false. The strict verifier
and all generic tools are unchanged. No original code/frame graft, metadata
stripping, target loading/execution or network operation occurred.

## Source representation and remaining boundaries

The socket helper's original local order and exception table require an explicit
nested cleanup source representation: socket first, integer result second,
catch Throwable, close with suppression, rethrow primary, then normal close and
return. This resolves all instruction/handler differences. The final generic
pruning resolves frame facts without original frame input. The trial-03 source
snapshot, preregistered hypothesis, full original method witness and every stage
are retained for review.

Address parsing and the three blocklist identities remain unselected original
dependencies. The legacy Guava getHostText method is not replaced with a newer
API. The blocklist's nested-name collision and lazy-object decompiler errors are
not another speculative compiler trial. Known unsupported server Record/type
annotation units are not recompiled. EventBus/events, lifecycle settings,
configuration store/dispatcher/migrations and all other owners remain excluded.

These are complete selected **source-output** closures, not standalone dependency
or runtime closures. Network/DNS/SRV/blocklist/socket behavior, initialization,
linking/JVM verification, server transactions, configuration integration and
whole-client parity remain unproven. The v5 static gate map's runtime boundaries
are not promoted to passes by this structural result.

The protected original archive retains SHA-256
`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`;
the strict oracle retains
`cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`.
The saved-proof audit passes, including eight metadata rejection controls and
103 protected-input agreement checks. `protected-hashes.json` records their
before/after agreement.
`inventory.json`, the terminal durable write, enumerates every owned artifact
plus this document, except itself. No old/shared file, Git state or other
workstream was changed, and no background writer remains.
