# Bytecode-backed source changes

Only the copied texture-alpha utility source was repaired. The render-buffer/UV
utility is byte-identical to its raw CFR source. The color utility is retained
only as a preflight-excluded candidate and was never compiled.

## Texture generic inference before trial 01

The raw `Set<String>` initializer explicitly cast its six leading string
arguments to `Object` and its trailing `String[]` to `Object[]`. Those casts
prevent javac from inferring `String`. Remove precisely those seven casts.
The original `javap` dump identifies CP97 and static-initializer PC485 as
`ImmutableSet.of(Object,Object,Object,Object,Object,Object,Object[])` returning
`ImmutableSet`. Generic inference erases to that same invocation descriptor;
no original implementation bytes are copied. The field's original generic
signature remains `Set<String>`.

## Positive alpha test for trial 02

Replace:

```java
if (n3 >= 200) continue;
return true;
```

with:

```java
if (n3 < 200) {
    return true;
}
```

Original alpha-check instruction facts 33–37 are `if_icmpge` to the common
loop tail, `iconst_1`, `ireturn`, `iinc slot4 -1`, `goto` to the loop head.
The CFR continue representation compiled with an extra branch. The positive
guard reconstructs the original sequence. Width, height, pixel-array creation,
threshold 200 and the return values remain unchanged.

## Compound indexed alpha OR for trial 02

Replace CFR's separate decrement temporary:

```java
int n3 = nArray.length - 1;
while (n3 >= 0) {
    int n4 = n3--;
    nArray[n4] = nArray[n4] | 0xFF000000;
}
```

with:

```java
for (int n3 = nArray.length - 1; n3 >= 0; --n3) {
    nArray[n3] |= 0xFF000000;
}
```

Original alpha-fill instruction facts 23–31 are `aload_3`, `iload slot4`,
`dup2`, `iaload`, `ldc ff000000`, `ior`, `iastore`, `iinc slot4 -1`, `goto`.
The compound indexed assignment produces `dup2` without CFR's extra slot5.
Original limits are `[8,5]`; trial 01 incorrectly emitted `[8,6]`.
Trial 02 has no remaining instruction or limits differences.

## Candidate-only frame stage

The unchanged `PruneDeadFrameLocals.java` receives the complete one-class
trial-02 output and its input snapshot, using uniform `compact` encoding.
It consults no original code, frames or hierarchy. Four frames change and
twelve local slots are pruned. Its internal checks establish unchanged
non-StackMapTable bytes and idempotence. The unchanged external oracle's
before/after gate reports exactly two differing StackMapTable facts and nothing
else; the original-versus-pruned report is a complete strict MATCH. No type,
method-name, field-name, constant-pool insertion or other metadata stage exists.

Raw files are unchanged. Trial-specific compiler source snapshots and every
generated class stage are retained in the durable build-output ZIP. The command
receipts bind source, compiler, dependency and output identities.
