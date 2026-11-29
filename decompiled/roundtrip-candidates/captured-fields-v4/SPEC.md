# Captured field identity contract v1

The transformer takes exactly four arguments: a class-only candidate directory,
an explicit TSV authorization, a new output directory and a new audit JSON path.
No original archive, hierarchy classpath, target source or target class loader is an
input. It uses ASM 9.8 from the byte-identical local copies listed in
`dependencies.json`. The selected closure consists of every class enumerated from
the input directory (bounded walk depth 32, at most 4,096 classes, 8 MiB/class,
128 MiB total). Every selected entry must have exactly one SHA pin and the exact
`owner.class` relative path. The candidate directory must contain only classes.

```text
captured-field-names-v1
class<TAB>owner<TAB>candidateSHA256
field<TAB>owner<TAB>oldName<TAB>newName<TAB>fieldDescriptor<TAB>exactFlagsHex<TAB>candidateSHA256
```

Class lines cover the entire emitted closure, including unchanged outer/member
classes. Field lines authorize individual captured-field identities; they do not
implicitly authorize other synthetic fields. Each rule SHA must agree with its
owner class pin. Names must differ, descriptors must be field descriptors, access
must exactly equal the candidate declaration, and the field must be final,
synthetic and non-static. The mapping is explicit authorization, not automatic
semantic inference that every final synthetic field is a source-language capture.
There is no wildcard, access repair, descriptor repair, method rename or ordering
repair. An empty rule set is rejected.

The identity key is the exact symbolic `(owner, name, descriptor)`. Different
descriptors can use the same source or destination name; identical destination
identities cannot collide. Duplicate class pins, duplicate sources, duplicate
destinations, existing destination declarations and pre-existing destination
Fieldrefs are rejected. Missing declarations, wrong flags, omitted/extra class
pins and wrong hashes are rejected before output creation. Existing output/audit
paths and output overlap are rejected.

The raw output algorithm appends only a needed new UTF8 field name and needed
NameAndType entries. It changes the declaration's `name_index` and only matching
CONSTANT_Fieldref `name_and_type_index` values. It never edits an existing UTF8 or
NameAndType entry. Therefore a String, method reference, annotation string,
invokedynamic call-site name or condy name sharing spelling/CP storage stays
unchanged. GETFIELD/PUTFIELD references, field handles and field handles inside
recursive dynamic constants share these exact typed Fieldrefs. Mapped instance
fields used through static instructions/handles are rejected. Other static fields
remain outside the rule's exact identity.

There is no virtual-method assumption and no inherited-owner rename. For selected
classes, resolution is used only to *reject* a subclass-symbolic reference that
would require an inherited-owner policy. An exact reference naming the declaring
owner is authorized normally. A hidden field with the same name and descriptor
stays separate, as does a field with the same name and a different descriptor.
Unknown external hierarchy is never loaded or guessed; closure-wide external
linkage/runtime equivalence is outside the proof.

All selected classes pass all gates before the first output write:

1. Raw authorized-difference gate: every old CP entry is byte-identical except an
   exact authorized Fieldref link. Every appended CP entry must be explained by a
   changed identity. The entire post-pool class body is byte-identical except
   exact field-declaration name indices. This includes flags, access, ordering,
   instructions, exception ranges, frames, maxima, attributes and literal data.
2. Full normalized forward identity: ASM normalization of raw output equals an
   independent ASM visitor's exact field-only transformation of the raw input.
3. Full normalized inverse identity: inverse rules applied by the ASM visitor
   restore the normalized input.
4. Raw inverse normalized identity and inverse/forward normalized identity.

The ASM visitor uses `ClassWriter(0)`. It recursively visits handles/condy without
mapping strings, method names, class names or descriptors. No COMPUTE flags,
original code, original frames, target loading or target execution is used.
Unknown attributes are rejected in class, field, method, Code and record-component
contexts by both the bounded structure reader and visitor callbacks. Unsupported
versions/CP tags, truncated payloads, trailing bytes and malformed tested inputs
fail closed. This is a bounded structural transformer, not a complete JVM verifier.
Output creation is not a filesystem transaction if the operating system fails
during writing; validation failures tested here produce neither output nor audit.

The independent unchanged-oracle gate is deliberately outside the transformer.
`OracleBridge.java` reflects only into the tooling class
`RecoveredClassVerifier$Parser`, never a target class. It predicts *all* canonical
facts by renaming field-declaration key prefixes and exact typed CP Fieldref nodes.
Bootstrap facts have an additional sorted JSON-string envelope, decoded explicitly.
No unconstrained string replacement is used. Every actual output fact must equal
the complete expected fact map. Negative sensitivity tests change literal/code
facts and require rejection by both the raw gate and unchanged oracle.

This contract says nothing about source-text identity, execution or whole-client
parity. A helper's strict MATCH cannot promote a mismatching enclosing closure.
