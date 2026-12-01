# Task28 result

**NEW_STATIC_ARGUMENT_BOUNDARY_PROVEN** in [attempt-02/REPORT.md](attempt-02/REPORT.md).

The MINIMAP distant-waypoint predicate and consumer capture the same heading float. Original bytecode proves the consumer subtracts argument slot 5, while X displacement is local 11; this resolves a reused-variable ambiguity in the readable source. The predicate passes negative heading and an additive `6.0` bounds margin, then selects the complement of the inside-bounds helper.

Authoritative evidence and reproducible scripts are in `attempt-02/`. Earlier root collection files are preserved as partial work. Validation: 44/44 static assertions across 187 instruction sites and eleven exact methods, with original-JAR/bootstrap/source/output hashes. The initial verifier harness indexing error is preserved and explained in the detailed report.

Machine-readable outcome: [result.json](result.json). Exact output paths, lengths, and SHA-256 values: [verified-inventory.json](verified-inventory.json).

This is a static ownership/argument result. Runtime lookup, linkage, callback execution, activation, rendering, and persistence success remain unproven. No real profiles/accounts/waypoint files, network, target/native execution, nested agents, shared edits, or admissions were used. The retry's baseline667/admission017 is unchanged, not remeasured.
