# H2 — complete render-transform stack

H1 compiled successfully and all three selected identities strictly MATCH.
This is a second, materially new target source closure, not an H1 replay.

The new owner is
`com/moonsworth/lunar/client/CCIHRCIHIIRIRCCRORROORHRRRICCC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`.
It has exactly one static nested render-transform state class. Raw CFR uses the
same simple name for outer and nested classes, making the source invalid Java and
misrepresenting unqualified outer references to the nested state.

Original javap (`evidence/stack-original-javap.stdout.log`) establishes that the
array, initial allocation, push locals, current-state return, and copy parameter
are all the nested binary owner. Repair only these source type references and the
nested declaration/constructor to temporary `Entry`, retaining the copy method's
original name and every operation. Compile with actual JDK 17 / release 17. Restore
the single nested type alias using the unchanged generic `CompilationNamespaceView`
read-only. This is an adapted candidate, even if some final bytes happen to match.

The original push continuation has a full frame with dead `this` as TOP and two
live nested locals. Javac is predicted to retain `this`. If strict comparison
confirms only that residual, use the existing unchanged candidate-only generic
`PruneDeadFrameLocals`, with its own candidate snapshot, compact encoding and strict
rejection policy. It must have no access to original code/frames and must not use
any CP insertion workaround. Preserve both classes at raw, inverse-type and pruned
stages including the unchanged nested output, full strict reports and failures.

No new frame algorithm, bytecode graft, annotation removal, missing-CP workaround,
or source dependency fake is introduced. A rejection remains a recorded failure.
No third compiler hypothesis or optional final subset is currently needed.
