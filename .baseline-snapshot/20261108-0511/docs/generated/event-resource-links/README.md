# Event → resource evidence

Static explicit annotation and indexed hierarchy/declaration evidence only. No annotation defaults or inheritance expansion, runtime dispatch, activation, callback argument flow, access/type adaptation or target execution. java/lang/Object terminates hierarchy search; missing/ambiguous/cyclic parents remain unknown. Physical entries are never overlaid; cross-owner hierarchy steps require exactly one physical definition. References to event owners are symbolic operands, not proven registrations/producers. Resource method lookup follows class superclasses only, excludes interface-default resolution, and does not inherit constructors. A handle inside a selected method does not prove which event argument it handles. Sources, original classes, account/profile data and annotation literal payloads are not read or executed by this join.

## Counts

- `annotation_coverage_parsed`: **17432**.
- `classes_with_unresolved_marker_search`: **6221**.
- `distinct_event_owners`: **40**.
- `distinct_explicit_resource_owners`: **19**.
- `dynamic_rows_scanned`: **14723**.
- `event_kind_ABSTRACT_CLASS`: **7**.
- `event_kind_CONCRETE_CLASS`: **33**.
- `event_owner_reference_sites`: **393**.
- `event_rows`: **40**.
- `event_status_EXPLICIT_RUNTIME_ANNOTATION_AND_INDEXED_HIERARCHY`: **33**.
- `event_status_UNANNOTATED_ABSTRACT_MARKER_BASE`: **7**.
- `method_rows_scanned`: **227207**.
- `physical_classes_fingerprint_verified`: **17432**.
- `reference_rows_scanned`: **1139661**.
- `resource_method_reference_sites`: **454**.
- `resource_method_status_EXACT_DECLARATION`: **35**.
- `resource_method_status_INDEXED_SUPERCLASS_DECLARATION`: **41**.
- `selected_resource_callback_handles`: **68**.

## Input SHA-256

| Input | SHA-256 |
| --- | --- |
| `bytecode/classes.csv` | `35588e3fe4a3c5f09fcb7661ec87a607161d11cdb605811a25939123d0cb3be4` |
| `bytecode/methods.csv` | `c74df868cf8718d832b0651d31aa0bdc853b4686399e021bfe51a13b148420a5` |
| `bytecode/references.csv` | `114fd44d2131c45a372fce54b5db68366723a667e517e3adfca572ff5a801d52` |
| `annotations/coverage.csv` | `eb669fd5c623656fac45cce579f0ee17e96de00dcd45c4ca05fcaee91134f3ad` |
| `annotations/annotations.csv` | `b7d47e5eef61f30306698a35122304d4281f52998fefdff8af93045bddac3354` |
| `annotations/annotation-values.csv` | `91f1c6b65b44883112c4b0d3577cb5abe4866be6317a13af5eaba20a8715343c` |
| `lambda/invokedynamic-sites.csv` | `cd82ab333db4085143bd9aa4d38d77755ea8c635745e9da22d69cea060834b09` |

## Output SHA-256

| Table | SHA-256 |
| --- | --- |
| `events.csv` | `934fa4a9d5cd9ca90f01983aa0cd2ef1d8e673f4fb8f0690c1406153eb0de80a` |
| `resource-methods.csv` | `ef9a8d4c7be7c4aecae435d37bcc1def7971e1606ee20ad3c57ff31804675eab` |
| `reference-sites.csv` | `13ed70ca7369dc92b5b5369f82a84081a4f83f114ffd79459cf8eb79456cffee` |
| `callback-handles.csv` | `a77629ac351d92c9ec1d9829821414cff0aadfb4880117b437221494524a73f4` |
