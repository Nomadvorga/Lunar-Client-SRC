# Development diagnostics

The first preparation entrypoint invocation stopped with shell exit 1 because
`common.ps1` contained one surplus closing parenthesis in its not-yet-called
comparison helper. The script could not load; no target compiler, transformer,
oracle, protected-input write, evidence-directory creation or build-directory
creation took place. A subsequent read-only parser/preparation preflight confirmed
that neither output directory existed. The local helper was corrected before
preparation. This is a script bootstrap failure, not a source compiler experiment.

The first base entrypoint invocation compiled offline tools and completed the
new one-class snapshot/pruning pass, each with exit 0. Before the first oracle
invocation, PowerShell resolved the helper name `Compare` to its built-in
`Compare-Object` alias, stopping the entrypoint with shell exit 1. The helper was
renamed `CompareScope`. The completed pruning report was read back, its single
published output and receipt were checked, and a separate resume entrypoint ran
only the not-yet-started strict comparisons. No compiler, snapshot or pruning
invocation was replayed. The first resume preflight exposed PowerShell's scalar
unwrapping of a one-element class-path array; indexing it selected its first
character. It stopped with shell exit 1 before any subprocess. The class-list
helper now preserves its array container, and the resume preflight was rerun.

Measured subprocess invocations have individual command/result receipts,
stdout/stderr and input/executable hashes under `evidence/`.
