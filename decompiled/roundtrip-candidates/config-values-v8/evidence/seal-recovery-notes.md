# Seal recovery

The first `py -3 -B .../seal.py` invocation exited 1 at the helper ZIP
inventory-order assertion. The original script is retained byte-for-byte as
`helper-snapshots/seal-attempt01.py`, with its initial started receipt unchanged.
`seal-attempt01-failure.json` records an actual after-failure UTC observation,
the numeric exit, and complete read-only archive-name diagnostics. The stderr
file transcribes the tool-returned traceback; it is labeled a transcript copy,
not a retrospectively captured process stream. That invocation returned no stdout.
No RESULT, matching document, inventory or terminal seal existed at failure.

The first attempted repair patch also failed closed because an unrelated context
line did not match. A targeted grep confirmed the original three edit targets
were unchanged before the corrected patch. Tool diagnostic:

    patch verification failed: Failed to find expected lines in .../seal.py:
    No coordinator report or ordinary manifest is invented.

The actual line included a preceding sentence. The corrected patch omitted that
unneeded context. The functional fix compares ZIP archive order directly to the
inventory's stored order, then hashes every entry. It does not weaken class-byte
checks. The second seal attempt uses a separate started receipt. No completed
compiler, oracle, transform or fixture is replayed by this recovery.

The second seal invocation passed archive and preservation controls, then exited
1 because its compiler-process count included the `javac -version` probe. The
actual command receipts show four compilations (two target, two helper), plus
one javac version probe. The script and traceback are retained as
`helper-snapshots/seal-attempt02.py` and `seal-attempt02.stderr.log`. The stderr
file is a tool-transcript copy, not a retrospective captured process stream;
that invocation returned no stdout. Its three emitted evidence files were moved
unchanged into `seal-attempt02-partial/` and SHA-pinned in the failure receipt.
No RESULT, matching document or terminal inventory yet existed. The third seal
uses a new receipt, filters version probes out of compiler counts, and reruns
read-only audit checks only. The earlier partial auditor SHA binds to the
preserved second-attempt script snapshot, not the current `seal.py` bytes.
