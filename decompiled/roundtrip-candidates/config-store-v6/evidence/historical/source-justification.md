# Config-v5 bounded source and compiler changes

The v4 final measurements retain 21 store facts and 26 dispatcher facts. They
are historical inputs, not repeated v5 experiments. Only those two source
owners are selected. The dispatcher necessarily emits its anonymous registry;
that output stays in every complete report and archive, but is already accepted
and is never counted as a new identity. No manager, migration helper or
annotation-blocked context source is selected.

The complete patch from original raw source is `source-from-original.patch`;
the smaller incremental patch from the v4 adapted source is
`source-from-v4.patch`. The v4 builder/factory type bindings and version-local
repair remain explicit inherited changes. The five compiler aliases use the new
`recovery/configv5` prefix and are inverse-restored by the unchanged audited tool.

## Store capture and invocation type

The store collection method's original bytecode constructs `LinkedHashSet`,
stores it in slot 1 at PC 7, invokes `Set.add` at PC 39, and captures `Set` in the
predicate invokedynamic descriptor at PC 48. Its original synthetic helper is
`CRRRHIIOROHIIOHRHHHRHOHIHCROHC(Set, Setting)Z`; it invokes `Set.add`, discards the
boolean and returns false. V4 declared the captured local as raw
`LinkedHashSet`, yielding a concrete receiver and incompatible capture descriptor.

V5 declares `Set<Setting<?>> linkedHashSet = new LinkedHashSet<>()`. Allocation,
iteration, insertion order and callback behavior are unchanged. This gives javac
the original interface invocation and capture type. Synthetic helper names are
restored only through the existing exact-descriptor/access/name transformation;
no method descriptor, body, helper count or access flag is rewritten.

The bytecode evidence is the sealed original store javap at
`evidence/v4-carried-evidence/original-00-javap.log`, especially PCs 0–60 of
`IROOOHHROICCHORCICOCRCORHIRROH` and its synthetic predicate. The exact original
StackMapTable retains `LinkedHashSet`, despite the interface invocation/capture;
the existing candidate-only frame pass prunes dead locals from candidate frames
without accepting original frames or refining live reference types.

## Dispatcher sequencing and control flow

The recursive alternatives method `(String,int,int,BiFunction)List` originally
decrements the version once at PC 10, loads it at PC 13, calls the migration
lookup at PC 14, stores slot 4 at PC 17, reloads slot 4 at PC 19 and tests null at
PC 21. V4's assignment inside the condition introduced `dup; astore 4` instead.
V5 moves the same assignment to a separate statement, retaining the declaration,
single predecrement, call, evaluation order and null-recursion branch.

The same method allocates `ArrayList` at PC 46 but invokes `List.addAll` at PC 96.
The first two V5 experiments give the existing aggregation local the declared
type `List<String>` while preserving its `new ArrayList<String>()` initializer,
loop and returned object. Their exact reports expose a resulting concrete versus
interface frame-type difference. The third experiment restores the original
`ArrayList<String>` local declaration and upcasts only the receiver:
`((List<String>) arrayList).addAll(...)`. The upcast selects `invokeinterface`
without a bytecode `checkcast`, while the concrete local declaration retains the
original frame type. The complete third-experiment dispatcher matches after the
existing name and frame-liveness transformations. The final passing source is
in `sources-trial-03/`, with its exact patch in
`source-final-dispatcher-from-original.patch`.

The first-accepted-name method `(String,int,Predicate,BiFunction)String`
originally tests its predicate at PC 45, branches with `ifeq 56` at PC 50,
returns the accepted string at PCs 53–55, and jumps to iteration at PC 56.
V4's negative guard plus `continue` reversed the condition and branch layout.
V5 uses the equivalent positive `if (predicate.test(string2)) return string2`
block. No new condition or call is introduced.

These exact disassemblies appear in
`evidence/v4-carried-evidence/original-01-javap.log`, lines 575–712 in the sealed
input. Complete v4 uncapped facts and residuals are carried alongside them.

## Two separate constant-true predicates

The original dispatcher has two distinct private static synthetic methods,
`ORROCORIHCOROCHCIHHHHRHCRHIOCH(String)Z` and
`RHCRRCRIHCOCIROOOIIROHCIOROOCI(String)Z`, each `iconst_1; ireturn`, with distinct
typed bootstrap handles at the module and setting call sites. V4 javac merged
both lambdas; the existing name transformer correctly rejected one-to-many
restoration. V5 retains both source lambda expressions unchanged.

The installed actual JDK17 `src.zip` contains
`jdk.compiler/com/sun/tools/javac/comp/LambdaToMethod.java`. Its constructor reads
`options.getBoolean("deduplicateLambdas", true)` and the implementation shares a
lambda method only when that option is true and line/local debug information is
absent. The second and third bounded experiments explicitly pass
`-XDdeduplicateLambdas=false`, retaining `-g:none`. It controls javac's lambda
lowering; no implementation body is added by a bytecode transformer and the
oracle is unchanged. The first experiment uses the unchanged
coordinator's default options, so the effect and remaining failures remain
reviewable. `evidence/compiler-option-evidence.json` pins the installed archive,
entry digest and exact relevant lines.

The direct second and third invocations use the canonical-audited complete namespace view
for lookup, plus the same real local dependency JARs. The original JAR is not
added as a fallback there; the view contains every original class with the five
explicit aliases and unchanged access flags. This permits direct actual javac
use with the option that the unchanged worker's allowlist does not accept. It is
adapted evidence. The original JAR remains the unchanged reference for every
strict comparison. No original code or frames are input to either candidate
transformation.

## Observed remaining store barrier and final source closure

The store's 21 original v4 differing keys are all resolved. One new residual
fact remains: the collection method's StackMapTable carries `Set` in the live
captured local at PC 18 and PC 59, whereas the original carries `LinkedHashSet`.
Every other canonical fact agrees, including the callback name, descriptor,
bootstrap binding, helper code and interface calls. The existing frame tool
only prunes dead slots and preserves live reference types; it does not perform
reference-type refinement. The pinned installed javac implementation emits
local frame types from each local symbol's declared, erased type; the relevant
`Code.java` lines are retained in `evidence/compiler-frame-type-evidence.json`.

The callback captures the very local whose static type determines these frames.
The dispatcher receiver-cast technique therefore does not establish a store
capture repair: making that local concrete reintroduces the incompatible
capture descriptor. No proved source-only repair was demonstrated within the
three experiments, and no original frame types were copied into the candidate.
This is a blocker under the measured compiler and allowed transformations,
not a claim of universal impossibility.

After all three full-scope experiments, a fourth invocation is the expressly
permitted, preregistered final dispatcher-only source subset. It compiles the
unchanged passing dispatcher source from experiment 3, retains its full emitted
two-class closure including `$1`, and achieves 2 MATCH / 0 failures after the
same audited adaptation chain. The store's failing complete three-class reports
and every intermediate output remain retained. No additional source experiment,
fifth target invocation or old experiment replay occurs.
