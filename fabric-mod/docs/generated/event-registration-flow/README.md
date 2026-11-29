# Event registration argument flow

Original JVM Code; normal-CFG invariant static argument evidence only. No class loading or target execution. Every runtime proof flag is false.

Regenerate from fabric-mod with full JDK 21:

```sh
java -Xmx1500m tools/deobfuscation/EventRegistrationFlow.java --jar ../lunar-original.jar --bytecode-dir build/deobfuscation/bytecode --lambda-sites docs/generated/lambda-links/invokedynamic-sites.csv --output docs/generated/event-registration-flow
java tools/deobfuscation/EventRegistrationFlow.java --self-test
```

See tools/deobfuscation/EVENT-REGISTRATION-FLOW.md for schemas, exact APIs, test boundaries and interpretation. Deploy by copying this directory; verify SHA256SUMS on Linux.

registration-sites.csv retains recognized calls and unresolved catalog-shaped hierarchy candidates. api-candidates.csv additionally retains exact unrelated/shadowing declarations. method-coverage.csv and class-coverage.csv cover the entire supplied archive/index, including failures and zero-site methods. boundaries.csv records method and site reasons.

Methods with any exception handler are entirely unresolved. Unknown locals/parameters/fields/arrays/interprocedural returns, differing merges, unsupported operations, frame/iteration bounds, unvisited sites, ambiguous physical hierarchy and external Class literals are never filled by adjacency. Priority is exported only from an exact catalog priority argument; no inferred default. Strings are always unknown/redacted. Lambda identity includes physical source entry, method, producer pc, CP and bootstrap index, cross-checked with the supplied lambda table. Captured values, JVM linkage, runtime overrides, activation and dispatch remain unproven.

Counts:

```json
{"api:DeferredListenerBatch": 1, "api:DynamicResourceBase": 128, "api:EventBus": 85, "api:ModuleSubscriptionScope": 3, "api:NativeModuleBase": 897, "boundary:EXCEPTION_FLOW_UNANALYSED": 4859, "classes_attempted": 17432, "classes_failed": 0, "exact_callback_arguments": 1039, "exact_class_arguments": 1048, "exact_priority_arguments": 36, "index_only_unconfirmed_sites": 0, "instructions_decoded": 3846454, "instructions_with_final_frames": 3548248, "lambda_metadata_sites": 14723, "method:FIXPOINT_COMPLETE": 209514, "method:NO_CODE": 12834, "method:UNRESOLVED_METHOD": 4859, "methods_attempted": 227207, "operation:DEFERRED_ADD": 1, "operation:REGISTER": 1084, "operation:REGISTER_INTERNAL": 2, "operation:REGISTER_RUNNABLE": 12, "operation:UNREGISTER": 13, "operation:UNREGISTER_INTERNAL": 2, "original_only_sites": 0, "proven_api:DynamicResourceBase": 127, "proven_api:EventBus": 45, "proven_api:ModuleSubscriptionScope": 3, "proven_api:NativeModuleBase": 862, "recognized_api_sites": 1114, "reference_rows_streamed": 1139661, "registration_rows": 1228, "site:PROVEN_STATIC_ARGUMENT_BINDING": 1037, "site:UNRESOLVED_API_HIERARCHY": 113, "site:UNRESOLVED_ARGUMENTS": 39, "site:UNRESOLVED_METHOD": 39, "site_reason:CALLBACK:FIELD_VALUE_NOT_TRACKED": 9, "site_reason:CALLBACK:NEW_OBJECT_NOT_LAMBDA": 2, "site_reason:CLASS:FIELD_VALUE_NOT_TRACKED;CALLBACK:FIELD_VALUE_NOT_TRACKED": 4, "site_reason:CLASS:INTERPROCEDURAL_RETURN_UNSUPPORTED;CALLBACK:INTERPROCEDURAL_RETURN_UNSUPPORTED": 11, "site_reason:CLASS:PARAMETER_VALUE_UNKNOWN": 2, "site_reason:CLASS:PARAMETER_VALUE_UNKNOWN;CALLBACK:PARAMETER_VALUE_UNKNOWN": 11, "site_reason:EXCEPTION_FLOW_UNANALYSED": 39, "site_reason:INTERFACE_FALLBACK_UNRESOLVED": 110, "site_reason:INTERFACE_HIERARCHY_UNSUPPORTED": 2, "site_reason:MISSING_OR_AMBIGUOUS_PHYSICAL_OWNER": 1, "unresolved_api_candidates": 114}
```

Input SHA-256:

- `bytecode/classes.csv`: `35588e3fe4a3c5f09fcb7661ec87a607161d11cdb605811a25939123d0cb3be4`
- `bytecode/methods.csv`: `c74df868cf8718d832b0651d31aa0bdc853b4686399e021bfe51a13b148420a5`
- `bytecode/references.csv`: `114fd44d2131c45a372fce54b5db68366723a667e517e3adfca572ff5a801d52`
- `lambda-sites.csv`: `cd82ab333db4085143bd9aa4d38d77755ea8c635745e9da22d69cea060834b09`
- `original.jar`: `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`
