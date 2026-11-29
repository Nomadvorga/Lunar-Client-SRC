# Source and bytecode basis

All four candidate Java files are byte-identical to raw. No method, annotation, declaration or class bytes were changed. The full original six-class disassembly was captured before target compilation using actual JDK 8 javap; all classfile majors are 52.

- `Serializer.serializer`: original erased descriptor takes `Class` and genuine Configurate `TypeSerializer`, and invokes `Serializers.register`; its generic `<T>` signature is retained. Removing the missing type would change the contract.
- `Serializers`: original static field is `TypeSerializerCollection.Builder`; initialization invokes its static `builder()`, registration invokes the exact `register(Class,TypeSerializer)` descriptor, and retrieval invokes `build()`. The retained null-check strings match original constants. Original parameter type annotations at disassembly lines 563–570 are a separately disclosed parser boundary.
- `CommonSerializers`: original closure contains `CommonSerializers.class`, `$ColorSerializer.class` and synthetic `$1.class`. The constructor creates the private nested implementation through its synthetic access constructor. Color parsing and serialization bodies remain intact. No nested fragment can be accepted independently of this complete source closure.
- `ConfigOptions`: original load/save iterate `Collection<Option<?,?,?>>`, resolve real `CommentedConfigurationNode` children, test virtual nodes, and call generic get/set with option type tokens; catch/print behavior remains intact. Missing Configurate classes cannot be replaced with a stub or renamed original dependency.

One fresh raw compilation failed with 20 diagnostics and zero emitted classes. No strict comparison was run because there were no candidate classfiles. This is neither a class MISMATCH nor an UNRESOLVED observation. No final passing subset exists.
