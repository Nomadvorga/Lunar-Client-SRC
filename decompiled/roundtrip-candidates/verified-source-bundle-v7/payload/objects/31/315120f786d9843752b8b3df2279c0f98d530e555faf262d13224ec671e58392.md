Before target experiments, `plain.ps1` could not parse the common receipt helper:
PowerShell interpreted `$id:` inside an interpolated string as an invalid variable
reference. The helper was corrected to `${id}:`, and the caller now sets
ErrorActionPreference=Stop before dot-sourcing it. No manifest, target compile,
strict check or process receipt was produced by that failed helper load.

Earlier read-only broad source searches were cancelled by harness/server restarts;
the initial `rg` command was unavailable. None was a source experiment.

The first offline tool build failed with six missing-symbol diagnostics because
the unchanged PipelineFacts helper depends on RestoreSyntheticMethodNames for
JSON/hash utilities. Its complete command and stderr are retained under
offline-tool-compile-*. The corrected tool build selects that existing source
and the existing frame pruner explicitly; it has a different receipt ID. No
target adapted compilation or namespace transformation had started.

The next offline tool build also failed, with 15 diagnostics, because the frame
pruner requires ASM's analysis JAR as well as core/tree/commons. The exact locally
cached analysis dependency from frame-liveness/reproduce.ps1 is now explicit.
The final helper-build receipt is offline-tool-compile-with-analysis; neither
failed helper command is replayed. These are tool bootstrap failures, not new
target source trials.

After successful experiment-03 compilation/type restoration, the first all-facts
export failed to load ASM ClassVisitor: PipelineFacts calls static utilities on
RestoreSyntheticMethodNames, whose class linkage needs ASM. The raw strict check
had completed successfully as a measurement (exit 1 for actual mismatches). The
export alone was relaunched under a distinct `*-all-facts-with-asm` receipt with
the already-built tools and explicit ASM runtime classpath. No target compilation
or completed strict comparison is replayed.

Experiment 01 produced **24 errors**, as recorded in the last line of
plain-compile.log; an earlier conversational update incorrectly said 25.
Experiment 02 produced one error and no class files. Experiment 03 compiled
successfully and emitted exactly four classes. These are the three target
source experiments; helper bootstrap failures and metadata exports are recorded
separately and are not additional source compilations.

One read-only PowerShell command intended to print difference keys failed to
parse because a foreach statement was piped without an enclosing array or
scriptblock. The corrected read used an array expression. It wrote no files and
ran no compiler, transformer or oracle.

The sole frame transformation was rejected with exit 2 because a required
candidate CONSTANT_Class entry was absent for full/append-frame encoding. The
unchanged tool retained its rejection report and private staging diagnostics,
but published no pruned-classes directory. Staged per-class hashes in that report
are partial diagnostics, not a completed transformed batch or strict proof.
The pass is not retried, no safety guard is weakened, and no frame-only strict
gate is claimed. The named stage remains the last complete measured candidate.

Pre-seal read-only validation found that the earlier copied-composite repair
also removed one terminal empty source line. The finalizer's initial assumption
of identical source line counts was therefore too strict. Its patch export now
records that saved blank-line deletion in a full unified diff, alongside the
actual source changes. The compiled sources were not altered or recompiled;
neither finalization nor sealing had run when the preflight stopped.
