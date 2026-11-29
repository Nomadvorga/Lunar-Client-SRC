# Network rules v6 result

Completed November 29, 2026, workstream 12 of the sixth cycle.

**PASS: 7/7 selected classes, six complete source units. New identities: two
ordinary and five adapted, with no fifth-cycle duplicates.** The final full scope
passes the unchanged strict oracle with exit 0, zero mismatches, zero unresolved
entries, zero missing originals and zero errors. This is a source-output closure,
not a self-contained dependency closure, network test or whole-client proof.

The only target compiler invocations were three bounded experiments. Trial 3 is
already the complete passing full scope; no fourth subset compilation was needed
or performed. Nothing previously measured was replayed to reconstruct old proof.
There is no registered/coordinator report or manifest: these are genuine manual
compiler and oracle measurements with exact receipts.

## Complete source units

All names below are navigation aliases, not recovered original source names.
The exact source paths, source hashes, emitted entry sets, original/candidate
hashes and classifications are machine-readable in
`evidence/source-unit-closures.json` and `evidence/new-identities.json`.

| Source unit | Emitted classes | Final closure | Direct ordinary identities |
| --- | ---: | --- | ---: |
| SystemResolver | 1 | Complete, ordinary | 1 |
| DnsSrvRedirectHandler | 1 | Complete, adapted frame-local pruning | 0 |
| ServerNameResolverGate | 1 | Complete, adapted frame-local pruning | 0 |
| ResolvedServerAddress | 2 | Complete, mixed ordinary outer / adapted anonymous capture | 1 |
| SocketPortHelper | 1 | Complete, explicit source cleanup plus frame-local pruning | 0 |
| ClientChannelDefaults | 1 | Complete, two exact synthetic method names | 0 |

Only SystemResolver is a complete ordinary source unit. The wrapper outer is a
genuine ordinary identity, but its anonymous sibling requires the adapted path.
It is not presented as a complete ordinary wrapper source unit. All six source
units are complete in the final pipeline; all seven emitted identities pass.

## Exact new identities

New ordinary identities:

```text
com/moonsworth/lunar/client/CICIOCIOOCROCIORCRHOHHRRIOOHHI/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.class
com/moonsworth/lunar/client/CICIOCIOOCROCIORCRHOHHRRIOOHHI/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class
```

New adapted identities, excluding those ordinary identities:

```text
com/moonsworth/lunar/client/CCHRCIIOCOOCHICHORRHRRORCHOIOH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class
com/moonsworth/lunar/client/CICIOCIOOCROCIORCRHOHHRRIOOHHI/HRIIORRRCCIIHRRIOHOHHIHROCIOHI.class
com/moonsworth/lunar/client/CICIOCIOOCROCIORCRHOHHRRIOOHHI/ICOIIRIRRICCHHCCHRIHCHIROCOOHO.class
com/moonsworth/lunar/client/CICIOCIOOCROCIORCRHOHHRRIOOHHI/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO$1.class
com/moonsworth/lunar/client/util/OICHOCHRCHHIOORCOHIOROOROHOIOO.class
```

Deduplication reads the sealed v5 ordinary union (192, including manual entries)
and cumulative adapted index (41, excluding ordinary). Their input hashes and
the exact empty intersection are retained. None is an Apollo class or one of the
historical 92 option holders. Dependency classes contribute zero source gains.
This workstream's arithmetic contribution alone would make 194 ordinary plus
46 adapted = 240 in the union; concurrent sixth-cycle work is not aggregated here.

## Experiments and preserved failures

| Experiment | Target compiler exit | Raw strict result | After names | After captured field | After uniform pruning |
| --- | ---: | --- | --- | --- | --- |
| Trial 01, exact untouched selected CFR sources | 1 | No emitted classes; two illegal empty interface static blocks | Not run | Not run | Not run |
| Trial 02, remove just those empty source blocks | 0 | 2 MATCH / 5 MISMATCH | 3 / 4 | 4 / 3 | 6 / 1 |
| Trial 03, explicit socket cleanup source representation | 0 | 2 MATCH / 5 MISMATCH | 3 / 4 | 4 / 3 | **7 / 0, exit 0** |

All eight strict reports have zero UNRESOLVED and zero missing originals.
There are 56 complete selected stage/class observations, including 25 non-MATCH
observations, in `evidence/all-selected-observations.json`. No failed parent
scope is replaced by the later success. Nine safe class ZIPs preserve every
emitted selected class at every stage, including the empty trial-01 archive.
The eight full strict JSON reports are losslessly gzip-preserved; corrected
navigation views are in `evidence/report-views/`. The original navigation views
remain intact with their earlier count/list projection. Full reports are the
authority, and the earlier views' hashes remain bound by the trial-03 hypothesis.

The initial inert inspection failed JSON serialization of raw attribute bytes;
its observed failure summary is retained in `evidence/inspection-failure-01.json`
and the exact traceback is copied from the session tool result into the adjacent
`.stderr.log`; neither is a fabricated successful command receipt.
The correction hash-retains those attributes. It did not invoke a target compiler
or oracle. A broad local dependency filename search also timed out without any
write; no absent supplier is claimed inspected.

## Source and bytecode rationale

Trial 1 preserved the selected decompiler bytes. CFR printed empty static
initializers in SystemResolver and DnsSrvRedirectHandler even though Java
interfaces cannot contain initializer blocks. Trial 2 removes only those empty
source constructs. This is not class metadata removal.

The raw SystemResolver and ResolvedServerAddress outer already match. The
anonymous wrapper has the original exact final-synthetic instance field
`CHICORHICHROIOOCOIICIRRHROOOHR`, while javac emits `val$inetSocketAddress`.
The unchanged captured-field tool restores that one exact owner/name/descriptor
identity, pins every emitted input, and passes its raw and normalized forward
and inverse gates. All nested outputs remain selected.

ClientChannelDefaults keeps the four default plugin channels and the
`worldedit:cui` to `worldeditcui` map entry. Two original private-static-synthetic
overloads named `ICOIIRIRRICCHHCCHRIHCHIROCOOHO` take ArrayList and HashMap;
javac calls them `lambda$static$0` and `lambda$static$1`. The unchanged synthetic
method-name tool restores only these two exact descriptor/access tuples and
their typed references, with its candidate-only inverse audit.

SRV redirect and resolver gate differ only in dead local frame facts. Uniform
candidate-only compact liveness pruning by the unchanged generic tool resolves
them. The socket helper's second method also needs only that pruning.

The first socket helper method in the original assigns the socket to local 0
before an integer result in local 1. Its exception cleanup precedes the normal
close. CFR's try-with-resources reconstruction declares the integer too early
and javac lowers normal cleanup in a different order. Trial 3 expresses the
observed high-level cleanup directly: allocate socket, declare result, nested
try/catch(Throwable), close with suppressed close failure, rethrow the primary
failure, then normal close and return. IOException fallback remains 25564. This
source representation resolves all instruction and exception-table differences;
uniform dead-local pruning then resolves the remaining frames. No original
Code, StackMapTable or other class payload was copied into candidate classes.

`evidence/accepted-original-bytecode.json` retains every complete selected
original method, resolved operands, hashes, handlers and bootstrap identities.
`specs/`, each adapter binding, and all raw/intermediate/final class archives
bind the exact source/compiler/name/field/frame endpoints.

## Inputs and limits

Actual compiler: installed Temurin JDK 17.0.19+10, release 17, UTF-8,
`-proc:none -implicit:none -g:none`, empty source path. The actual compiler
commands, exits, stdout/stderr, source pins and classpaths are retained in
`evidence/commands/` and `evidence/trial-*-inputs.json`. JDK executable, modules,
ct.sym and release pins are included in the protected receipts. No processor or
target class is run. Adaptation tools use only existing ASM 9.8 jars on their own
tool classpath, with exact hashes. They never receive original code/frames.

The target compiler classpath consists of the protected main original archive
as dependency bytes and the existing genuine Lombok 1.18.30 annotation artifact.
No shaded donor archive was placed on a classpath. Duplicate archive entries
and cross-archive class-owner collisions are checked in
`evidence/classpath-audit.json`. No namespace or exact-entry dependency view was
needed by these six selected source units. No downloads, stubs or fake
annotations were introduced.

Unselected address parsing remains a genuine original dependency: its original
HostAndPort.getHostText call is not silently rewritten against modern Guava.
The blocklist's outer/nested same-name source collision and decompiled lazy
object local error are not tried in this bounded scope. All three original
blocklist identities remain dependency-only and uncounted. The inspected server
definition enum, nullable server-brand entry and server record are not compiled
through known unsupported type-annotation/Record metadata. Apollo adapters,
EventBus/events, lifecycle settings, store/dispatcher/migrations, FPS and the
other owned input/HUD/Coordinates/render/resource/value scopes are excluded.

Structural matches do not establish original source text, linking/JVM
verification, DNS/SRV/blocklist behavior, socket/network availability, server
transactions, config integration, runtime initialization or whole-client parity.
No target loading/execution, network access, Git operation, delegation, old/shared
edit, arbitrary attribute stripping or original bytecode/frame graft occurred.

The saved-proof audit passes all source/report/archive/stage checks and eight
metadata rejection controls. It measures 103 unchanged pinned protected inputs.
`protected-hashes.json` seals their before/after agreement.
`inventory.json` is the last durable write and includes every owned
artifact plus the new Fabric document, excluding itself. Its hash is returned
outside the inventory to avoid a circular seal.
