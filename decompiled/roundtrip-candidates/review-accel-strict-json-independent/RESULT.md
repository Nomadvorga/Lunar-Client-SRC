# Independent strict-json audit — 2026-11-30

## Result

**PASS_WITH_BENCHMARK_CAVEAT**. The published parser matched the frozen differential behavior corpus and all explicit boundary probes. No parser semantic divergence was found.

## Correctness
- `node --test fabric-mod/tools/deobfuscation/acceleration/strict-json.test.cjs`: 19/19 subtests passed.
- The test compared optimized behavior to the frozen pre-optimization scanner on saved JSON inputs, generated 5k/25k manifests, malformed UTF-8, duplicate decoded keys, malformed escapes, syntax failures, bounds, nonfinite numbers, valid values, and 512 deterministic grammar-noise samples.
- An independent 21-case probe covering BOMs, escaped lone/pair surrogates, decoded surrogate-key duplicates, invalid UTF-8 sequences, exact/exceeded limits, numeric extremes, and valid values passed 21/21.

## Benchmark limits and observations
- Frozen test limits: 100 iterations for inputs at or below 1,000,000 bytes; 3 iterations for larger inputs. Its synthetic manifests are 5,000 and 25,000 records.
- The saved verified-source inventory is 2,475,130 bytes, so it was measured at only 3 iterations.
- Frozen test benchmark optimized speedups: 5.15x, 1.54x, 1.21x, 0.69x, 1.47x, and 1.25x for its six inputs in listed order. The 2.48 MB verified-source input was slower under the optimized parser in this run.
- Separate parser-only worker used 2,000 generated records and 5 warm iterations; output digests remained stable across cold and warm samples. It was not a comparison against the baseline and is not a campaign throughput result.

## Safety
No compiler, oracle, target/class execution, Git, download, or shared edit was performed. Artifacts are limited to this fresh directory.

See `result.json`, `pins.json`, `strict-json.test.tap`, and `strict-json-synthetic-benchmark.json` for machine-readable receipts.
