# Linked deobfuscation evidence

Static instruction operands, not a resolved runtime call graph. Human aliases are descriptive labels, not recovered original names.

- Module/candidate rows: **92**.
- Native candidates present in class metadata: **89**.
- Modules with exact registry-constructor operands: **89**.
- Module constructor operands (all callers): **89**.
- Reviewed semantic aliases with one bytecode declaration each: **53**.
- Core-system reference rows: **1053**.
- Input instruction-reference rows scanned: **1139661**.

## Input SHA-256

| Input | SHA-256 |
| --- | --- |
| `native-module-traces.csv` | `55ca54b1667eccad70bdcd8ee65e56d2a26dece9cb96517163eba1952923063e` |
| `core-system-symbols.csv` | `01ea986bce4b872a5d74f8767d60a5308eb61da4e5be29bbea002961c8720c50` |
| `classes.csv` | `35588e3fe4a3c5f09fcb7661ec87a607161d11cdb605811a25939123d0cb3be4` |
| `methods.csv` | `c74df868cf8718d832b0651d31aa0bdc853b4686399e021bfe51a13b148420a5` |
| `fields.csv` | `c913380ee58806668d8ef24e9dfc92d0c464cd2cec49d5690c24ca283a414ce4` |
| `references.csv` | `114fd44d2131c45a372fce54b5db68366723a667e517e3adfca572ff5a801d52` |

## Boundaries

Constructor operands can occur in gated or unreachable paths; they do not prove activation. Registry matching uses its exact owner, method and descriptor. Other constructor sites remain separate. Source ranges were manually reviewed; the machine check validates exact class/member/descriptor declarations, not those meanings. A unique ID candidate and construction evidence are not complete behavioral deobfuscation. Runtime dispatch, reflection, native code and unmatched source IDs remain unresolved.
