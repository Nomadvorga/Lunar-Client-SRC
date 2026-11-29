# FPS v3: explicit synthetic method-name restoration

This proof continues `decompiled/roundtrip-candidates/fps-v2/alias-experiment/`
from its completed successful second compilation and inverse type restoration.
It is an explicit postbuild transformation proof, separated from ordinary source
selection. No new roundtrip batch manifest is appropriate for this stage.

The full protocol, mapping, source, offline dependency provenance, fixtures,
reproduction script and durable reports live in:

```text
decompiled/roundtrip-candidates/fps-v3/
```

The generic tool is:

```text
fabric-mod/tools/deobfuscation/RestoreSyntheticMethodNames.java
```

It takes only SHA-pinned candidate classes and explicit typed member-name
mappings. It validates synthetic/access/descriptor compatibility and collisions,
maps exact own declarations and typed references across every emitted class,
preserves literals, and audits inverse candidate serialization. No original code,
frames, or flags are copied. The original is used only by a separate read-only
metadata provenance process and the unchanged independent strict oracle.

The measured output for the following frame-only investigation is:

```text
fabric-mod/build/deobfuscation/roundtrip-agent-fps-v3/names-run-01/renamed-classes/
```

One bounded real trial restores the callback identity and bootstrap references.
The unchanged strict oracle still reports **MISMATCH**: differences fall from
**56** before restoration to **1** afterward, with **83/84** facts equal and no
unresolved classes. The one remaining fact is
`method/["CHHOCHRCRRORIOIHOOCCCHIHRIHROC","(Z)Ljava/lang/String;"]/Code/StackMapTable`.
All 23 fixture assertions pass, and the independent fixture oracle matches all
3 emitted fixture classes.

The output class SHA-256 is
`4ca83306877fd809fe0db1fd5930c420672ca4792809d50e3a0a6c27fb0fd00d`.
At callback PCs 19 and 21, candidate frames retain unused local slot 1 (the boolean
parameter, verification type int). Original full frames omit it. The candidate's
first frame is compact type 83; its second is full. Stacks, 23 instruction facts,
and max stack/locals 8/2 agree. Agent 2 can use this output for a separate
candidate-derived dead-local analysis; no frame was changed here.

Authoritative measured results are in
`decompiled/roundtrip-candidates/fps-v3/evidence/names-run-01/summary.json`;
`renamed-original-all-differences.json` exposes every residual fact using the
unchanged verifier parser. `source-pipeline-association.json` ties the exact prior
source and completed compile receipt through inverse type restoration to the
new method-name output. No completed prior trial is rebuilt.

`runtime=false`, `fullclient=false`, `sourceidentity=false`, and
`plainJavacMatchClaim=false`. A postprocessed candidate cannot establish plain
source compilation identity, and no runtime client execution is performed.
