# Execution record and prototype caveat

All shell commands used `D:/projects/Lunar-client-crack` as their working directory. Dedicated read/grep/glob calls inspected the wave README, the deobfuscation README/guides and existing schema/native/reference indexes before original-JAR probing. No network, nested agent, Gradle build, target class, native library, service or supplied client was executed.

Executed commands, in order:

1. Read-only shell discovery: `Get-Item 'lunar-original.jar' | Select-Object FullName,Length`, supplied JDK `java.exe -version`, and `Get-ChildItem 'decompiled/agent45-wave2/32-sba-adapter' -ErrorAction SilentlyContinue`. The directory did not exist; the combined command ended with exit 1 from that existence check. No existing Task32 artifacts were overwritten. This fresh run owns `attempt-01/`.
2. `& './decompiled/agent45-wave2/32-sba-adapter/attempt-01/Capture.ps1'` completed with exit 0. At that time the prototype probe followed superclasses only. Its root-level `evidence/probe-summary.json`, `native-types.csv`, `native-id-getters.csv`, `sba-constant-pool.csv`, `sba-option-key-overlap.csv`, `probe-stdout.txt` are retained. The native closure/getter counts in that prototype are **invalid** because the native contract is an interface. They are not evidence for the final conclusion.
3. After correcting the probe to traverse interfaces and superclasses, executed:

   ```powershell
   & 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe' './decompiled/agent45-wave2/32-sba-adapter/attempt-01/SbaStaticProbe.java' './lunar-original.jar' './decompiled/agent45-wave2/32-sba-adapter/attempt-01/evidence/probe-02'
   ```

   Exit 0; authoritative results are exclusively under `evidence/probe-02/`. The current `Capture.ps1` now targets that corrected output directory on a future repeat.
4. `& './decompiled/agent45-wave2/32-sba-adapter/attempt-01/Supplement.ps1'`, exit 0, selected the existing registry/reference/bootstrap rows and joined all 107 original constructor operands to exact original getter bodies.
5. Read-only PowerShell projections examined nonliteral getters, option-key owner groups, constructor descriptor groups, Boolean/Color/Float schema counts and bootstrap #4/#6/#13 targets. Another bounded projection exported `evidence/registry-other-calls.csv`; the same operation is now included in `Supplement.ps1` for reproducibility.
6. `& './decompiled/agent45-wave2/32-sba-adapter/attempt-01/Verify.ps1'`, exit 0, independently recomputed the interface closure from the pre-existing complete classes index and verified all pinned input hashes and listed operand checks.

The capture's initial exact Java/javap arguments are retained in `commands.txt`. Tool source after the interface correction, the scripts, reports and all outputs are included in the final hashed inventory. The initial prototype source itself was edited in place; it is **not** offered as a reproducible or accepted result. The retained prototype outputs make the failed superclass-only hypothesis explicit.

Reproduction of the accepted analysis uses the current `Capture.ps1`, then `Supplement.ps1`, then `Verify.ps1`. These scripts write only within this owned attempt directory. `Finalize.ps1` writes the result and artifact inventory after the report exists. The final `VerifyInventory.ps1` shell invocation checks every inventory file's hash/length, exact file-set equality, result evidence paths and the unchanged 667 (record017) baseline without producing another artifact.

During finalization, `Supplement.ps1` was made safe to repeat: an existing bootstrap input pin is checked and reused instead of appended again. The updated script, including its retained non-constructor-call export, was rerun before the final `Verify.ps1`, `Finalize.ps1` and `VerifyInventory.ps1` invocations.
