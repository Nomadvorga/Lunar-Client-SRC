# StackMapTable diagnostic evidence

Tool: `fabric-mod/tools/deobfuscation/StackMapFrameAudit.java`.
Full methodology, limitations, first-cycle findings and CLI examples:
`fabric-mod/docs/deobfuscation/roundtrip/frame-audit.md`.

`evidence/final-01/` is the completed JDK 17.0.19 run: 49 tests passed,
1,719 classfile-prefix truncations rejected, and 10 actual first-cycle classes /
52 methods audited. The three real reports retain 49 different local-state
pairs, 13 equal explicit-frame pairs, no stack differences and no missing frame
positions. All methods aligned. One events method has reindexed raw encoding
with equal resolved encoding and expanded frames; no selected method has a
compression-only difference. No strict or runtime parity is established.

`evidence.json` hashes the source, this directory's capture script, the reports,
logs, and 16 unchanged protected inputs; it records the exact commands and exit
codes. The original-only JAR class list is intentionally omitted. Proof builds,
fixture mutations and full logs are under the assigned ignored build root,
`fabric-mod/build/deobfuscation/roundtrip-agent-frame-audit/`.

`Capture-Evidence.ps1 -RunName <fresh-name>` reproduces the bounded offline run
using JDK-only compilation and the original first-cycle class directories.
It requires fresh output directories and refuses to replace evidence.

All diagnostic reports retain `strict_match_proven: false`,
`whole_client_parity: false`, `runtime_tested: false`, and
`jvm_type_verification_performed: false`. Target classes were never loaded or
executed, and the verifier and candidate classfiles were not changed.
