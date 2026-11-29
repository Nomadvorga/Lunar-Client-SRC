# Lambda implementation-handle links

Schema 1; JDK 21; completed static CSV join. All runtime proof flags are **false**.

## Counts

| Counter | Count |
| --- | ---: |
|bootstrap_groups|12821|
|bootstrap_groups_without_observed_invokedynamic|0|
|bootstrap_linkage_rows|47198|
|class_rows|17432|
|exact_target_declaration_sites|9236|
|kind_invoke_dynamic_rows|14723|
|malformed_bootstrap_groups|0|
|method_rows|227207|
|module_associated_sites|1104|
|module_trace_rows|92|
|module_unassigned_sites|13619|
|observed_invokedynamic_sites|14723|
|opcode_invokedynamic_rows|14723|
|reference_rows|1139661|
|retained_method_declarations|16196|
|static_implementation_handle_sites|9619|
|unresolved_target_declaration_sites|383|

## All observed invokedynamic families

| Family | Sites |
| --- | ---: |
|LAMBDA_ALT_METAFACTORY|36|
|LAMBDA_METAFACTORY|9583|
|OBJECT_METHODS|1496|
|STRING_CONCAT|3608|

## Target declaration boundaries

| Status | Sites |
| --- | ---: |
|EXACT_PHYSICAL_DECLARATION|9236|
|NOT_APPLICABLE_NO_IMPLEMENTATION_HANDLE|5104|
|UNRESOLVED_OWNER_ABSENT_EXTERNAL_OR_UNINDEXED|383|

## Files and joins

- `invokedynamic-sites.csv`: every observed site, including non-lambda, malformed, missing, and unresolved cases. Key bootstrap joins by `(entry, source_class, bootstrap_index)`; never by global index or simple name.
- `bootstrap-groups.csv`: every static group, including groups with zero observed invokedynamic sites (possibly condy/unused metadata). Counts here are groups, not executed bootstraps.
- `module-summary.csv`: every supplied module candidate/unmatched row, including zero-site candidates. Module association labels only the site's source class.
- `report.json`: all counters, input/data hashes, status histograms, bounds, and interpretation. `SHA256SUMS` also hashes this report.

Sites are sorted lexicographically by their complete input reference row (entry first; numeric fields are decimal strings). Offsets and debug lines are unmodified classfile metadata.

Same-owner targets must declare the exact method in the exact source physical entry. Different-owner targets require exactly one physical owner entry in the supplied classes table. Multiple entries stay ambiguous even if only one declares the signature. No runtime version is selected. Missing exact declarations stay unresolved, including possible inheritance. `target_declaration_count` counts exact rows in the selected context, or all physical contexts for ambiguous owners.

## Limits and interpretation

Static linkage only. No invocation, execution, reachability, event registration, captured-argument values, dynamic dispatch, access/adaptation verification, or runtime ownership. altMetafactory flags/counts are redacted: only the known argument prefix is checked; extension layout and bootstrap success remain unverified. No inherited-method search, external lookup, multi-release overlay, or target-entry guessing. Module labels describe only exact source candidate owners or owner+'$' binary prefixes; inherited support classes stay unassigned. No input classes loaded, bootstrap evaluation, string/numeric literal payloads, timestamps, or host paths. Memory is proportional to bounded classes/bootstrap groups/retained sites/relevant declarations; references.csv is streamed. Headers and CSV framing/UTF-8 are strict; malformed semantic linkage is retained, structural CSV corruption is fatal. Hashes cover the five consumed CSV inputs, not unconsumed upstream reports or the original JAR. SHA256SUMS covers report.json and data/README outputs, excluding itself.

Bounds: CSV cell 1048576 chars; record 4194304 chars; 64 columns; classes 250000; bootstrap groups 250000; linkage rows 1000000; sites 500000; module rows 10000; retained declarations 1000000. Exceeding a bound is fatal, never truncation.

## Reproduce / deploy

Run from `fabric-mod` with the existing pinned full JDK 21.0.11; no dependencies, downloads, Gradle tasks, or installation.

```sh
java -Xmx1200m tools/deobfuscation/LambdaLinks.java --self-test
java -Xmx1200m tools/deobfuscation/LambdaLinks.java --bytecode-dir build/deobfuscation/bytecode --module-traces docs/generated/native-module-traces.csv --output docs/generated/lambda-links
```

Deploy by copying this generated directory. Consumers need no classes or JAR. Verify `SHA256SUMS` (for example `sha256sum -c SHA256SUMS` on Linux). Exit 0 includes unresolved evidence; exit 2 is fatal. Only consume a run with a successfully published report and matching hashes.

## Input SHA-256

| Logical input | Bytes | SHA-256 |
| --- | ---: | --- |
|bootstrap-linkage.csv|23291688|e37cca85c9235bc68e0328aa6d4bbd66dde9d26209961a7d641458c707b1d0ca|
|classes.csv|6758724|35588e3fe4a3c5f09fcb7661ec87a607161d11cdb605811a25939123d0cb3be4|
|methods.csv|70423713|c74df868cf8718d832b0651d31aa0bdc853b4686399e021bfe51a13b148420a5|
|module-traces.csv|75888|55ca54b1667eccad70bdcd8ee65e56d2a26dece9cb96517163eba1952923063e|
|references.csv|569468608|114fd44d2131c45a372fce54b5db68366723a667e517e3adfca572ff5a801d52|

## Data output SHA-256

| Output | Bytes | SHA-256 |
| --- | ---: | --- |
|bootstrap-groups.csv|11566602|4a1ccda078f332abee9ec9e8ef96089539d573ace49d35b5ec6a15207edb2714|
|invokedynamic-sites.csv|20611680|cd82ab333db4085143bd9aa4d38d77755ea8c635745e9da22d69cea060834b09|
|module-summary.csv|28168|d172662986105f25bfe2c53ce30e45c652b9d89ae9c34d762e18660708a83147|
