# Candidate-only adaptation registered after H1 inspection

The successful full H1 compile emits exactly four expected classes. The unchanged
strict oracle reports 3 MATCH / 1 MISMATCH / 0 UNRESOLVED / 0 missing / 0 errors.
The full raw scope fails and remains preserved. The complete all-facts export
contains exactly one differing fact, in the keyboard interface method:

`OICROHIICHRROOHCOIHROHOROIHCHH(Ljava/lang/String;)Lcom/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/HCOOHOOCIIIHOICIOCHCOCCOIIIIIH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;`

The original frame at instruction ordinal 7 is full with dead receiver `TOP` and
live `java/lang/String`. The candidate frame is same-frame, retaining the implicit
receiver. All 38 other facts for this class agree; the other three classes have
zero differences (7, 23 and 17 equal facts respectively, as recorded in the
complete exporter report).

Test the unchanged generic `PruneDeadFrameLocals.java` compact encoding on the
entire four-class candidate-only directory. The candidate has the necessary
`java/lang/String` CONSTANT_Class through its `String.startsWith` invocation;
the already saved candidate javap output proves this. No original frame or code
bytes are supplied to the transformer. No CP insertion, class literal workaround,
metadata grafting, method renaming, namespace adaptation or new frame tool is used.

The unchanged tool enforces a candidate hash snapshot, fresh owned build-only
destinations, complete input ownership, no hierarchy lookup/loading, existing CP
frame types, byte preservation outside changed StackMapTable locals, analysis
bounds and idempotence. Every output, including no-op classes, will be archived
and strictly compared. A rejection or failure remains durable and cannot be
replaced by a subset. This is an adapted measurement separate from ordinary
compilation; its success cannot reclassify the keyboard interface as ordinary.

This consumes no further target compiler hypothesis. No second target compiler
trial or final passing-subset compiler run is proposed.
