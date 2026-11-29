# Composite source reconstruction basis

The immutable original disassembly is carried without rerunning `javap` in
`evidence/historical-HRIIORRRCCIIHRRIOHOHHIHROCIOHI.javap.txt`.
Only the composite receives a new source compiler trial. The base source and
complete, previously compiled named class are carried with exact historical
source, report and output hashes. No bytes from v4's rejected pruning staging
directory are used.

The following changes preserve the original operations while reconstructing
source shapes discarded by CFR:

* The three constructor lambdas use positive conditional blocks around their
  successful callback paths. Original callback PCs 52/67/78 (first two) converge
  on the loop-tail goto; the outside-hit callback PCs 52/63 converge on PC68.
  The v4 negated disjunction plus `continue` introduced another goto and reversed
  the last condition's branch.
* `OHCHCIIRRHCIOICIRRHHCRICOHCIOO(I)Z` separates the visible-child guard from the
  child-key result. Original PC43 branches to PC49, PC46 explicitly continues,
  and PC54 branches to the loop-tail PC59. A combined negated guard does not
  compile to that structure.
* The occlusion helper allocates the exclusion list in slot 5 (PC5), result in
  slot 6 (PC18), index in slot 7 (PC31), and child in slot 8 (PC52). Its child
  declaration belongs inside the loop body; the equality test explicitly breaks
  at PC60. The original child-hit test PC110 falls through to result=false and
  break when true. A hoisted child variable and assignment in the loop condition
  produced a `dup`, shifted locals, and different branches.
* The recursive filter uses a source `List<C>` local initialized by
  `new ArrayList<C>()`. Original PCs 53/85 invoke `List.add` and `List.addAll`
  using `invokeinterface`, despite the live verification type being ArrayList.
  A positive `instanceof` block branches directly to the loop tail at PC91;
  CFR's negated guard plus continue inserted an extra goto.
* The screen-height method uses Java 17 pattern variables for its outer screen
  test and its two successive child-screen tests. Original PCs10/22 allocate
  the outer test temporary in slot 3 and the matched screen in slot 2. PCs29/44
  allocate the child test temporary in slot 5 and first matched subtype in slot
  3, while the second matched subtype uses slot 4 at PC74. Reusing an `Object`
  and recasting it in v4 introduced an extra checkcast and different slots.

These are source-derived trials, not claims that the original source text is
known. Exact emitted instructions and remaining strict differences determine
the result. There is no change to original frames, constant pools, flags,
unsupported attributes, or the strict verifier.
