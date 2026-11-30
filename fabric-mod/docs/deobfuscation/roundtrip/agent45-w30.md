# Agent45 w30 recovery review

Coordinator review of `decompiled/roundtrip-candidates/agent45/w30` accepted
three ordinary singleton source units after checking the complete worker
inventory, saved compiler/verifier receipts, full strict reports, emitted
classes, source pins, owner claims, frozen reservation snapshot, and original
JAR entries. Current admission disjointness is separately checked against the
append-only coordinator ledger; the worker's selection snapshot is the older
652-class checkpoint.

| Source unit | Selected class | Source SHA-256 | Strict result |
|---|---|---|---|
| `ModQuickplay` | `com/lunarclient/apollo/mods/impl/ModQuickplay.class` | `650aff81e7d7c6a6b9c498d7fb3b16a703baccb4d56713672c4745ac9ae5a8c6` | 1/1 MATCH |
| `ModSaturation` | `com/lunarclient/apollo/mods/impl/ModSaturation.class` | `cc796498f34014d890531258538b920a1dc14bfce76ad7b4a6720c3c572fc078` | 1/1 MATCH |
| `ModShields` | `com/lunarclient/apollo/mods/impl/ModShields.class` | `9ce7cbd6e175f085f70f21388ab448dea3628dbfb78119b71fbff063c49d1670` | 1/1 MATCH |

All three unchanged sources compiled with Temurin JDK 8 (`javac 1.8.0_492`),
and all three full verifier reports recorded compile and verifier exit 0, no
mismatch, unresolved or missing entries, no errors, and complete one-class
owner emissions. The compiler used a byte-exact original JAR copy for authentic
dependencies while excluding the three selected binary names from classpath
lookup; the strict verifier used the pinned original JAR. The original member
hashes were independently read from the JAR. No target classes were loaded or
executed, and no classfile rewriting occurred.

These are scoped structural matches only. They do not establish original
source-text identity, runtime behavior, external linkage or dependency/runtime
closure, whole-JAR parity, standalone client compilation, or whole-client
readiness; readiness remains UNKNOWN.
