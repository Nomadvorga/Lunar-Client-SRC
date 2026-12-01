# Preserved first verification failure

Command: `& './decompiled/agent45-wave2/29-freelook-flow/attempt-02/verify.ps1' -RunId check-1`

Exit code: 1. Failed assertion: `dispatcher:HRIIORRRCCIIHRRIOHOHHIHROCIOHI:pc49`.

The checker used `\s*` between the instruction opcode and operand. For an operand-free opcode such as `iconst_0` at PC 48, this consumed a newline and swallowed the following PC 49 instruction. The fresh original-JAR disassembly still contains PC 49 with the expected helper invocation. This is a checker parsing defect, not a target bytecode discrepancy.

The failing checker is preserved as `verify.failed.ps1`; the five disassemblies produced before the failure are preserved here. The corrected checker limits separators to spaces/tabs and must run into new directories. No oracle or expected instruction was weakened. No target class ran.
