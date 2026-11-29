"""Collect and seal saved measurements only. Never invokes compiler/oracle/targets."""
from pathlib import Path
import difflib
import json
import sys
import zipfile
from run import OWN, ROOT, EV, BUILD, DOC, NAMES, ORDINARY, ADAPTED, sha, rel, rec, load, save, text, checked

def collect():
    checked(load(EV/'protected-before.json')['files'])
    checked(load(EV/'adaptation-protected-before.json')['files'])
    stages=['trial-01','trial-02','trial-02-pruned']
    strict={s:load(EV/(s+'-strict-selected.json')) for s in stages}
    facts={s:load(EV/(s+'-all-differences.json')) for s in stages}
    expected=sorted(n+'.class' for n in NAMES)
    commands=[]
    for p in sorted((EV/'commands').glob('*.json')):
        c=load(p); assert c['status']=='COMPLETED'; checked(c['inputs'])
        commands.append(dict(receipt=rec(p),role=c['role'],exit_code=c['exit_code'],command=c['command']))
    assert len(commands)==19
    assert sum(c['role']=='target-source-compile' for c in commands)==2
    assert [c['exit_code'] for c in commands if c['role']=='target-source-compile']==[0,0]
    assert all(c['exit_code'] in [0,1,2] for c in commands)
    closures=[]
    for s in stages:
        d=BUILD/(s+'-classes'); files=sorted(d.rglob('*.class'))
        actual=sorted(p.relative_to(d).as_posix() for p in files)
        assert actual==expected
        assert sorted(r['entry'] for r in strict[s]['results'])==expected
        for r in strict[s]['results']:
            assert sha(d/r['entry'])==r['recompiled_sha256']
        closures.append(dict(stage=s,source_units=2,emitted_classes=len(files),entries=actual,
                             every_nested_anonymous_synthetic_output_preserved=True,nested_anonymous_synthetic_classfiles=0,
                             complete_selected_source_closure_matches=strict[s]['selected_scope_matches']))
    assert strict['trial-02-pruned']['matched']==2
    assert all(strict[s]['matched']==0 for s in ['trial-01','trial-02'])
    residual=[d for r in facts['trial-02']['results'] for d in r['allDifferences']]
    assert len(residual)==4 and all(x['fact'].endswith('/Code/StackMapTable') for x in residual)
    assert all(r['allDifferenceCount']==0 for r in facts['trial-02-pruned']['results'])
    audit=load(EV/'trial-02-frame-pruning.json')
    assert audit['protected_inputs_unchanged']
    assert all(r['only_stackmap_attribute_bytes_and_lengths_changed'] and r['idempotent'] for r in audit['classes'])
    save(EV/'frame-preservation-proof.json',dict(raw_all_facts=rec(EV/'trial-02-all-differences.json'),
         adapted_all_facts=rec(EV/'trial-02-pruned-all-differences.json'),transform_audit=rec(EV/'trial-02-frame-pruning.json'),
         original_to_raw_only_four_stackmap_facts=True,original_to_adapted_zero_differences=True,
         non_stackmap_bytes_preserved=True,changed_frames=sum(r['changed_frames'] for r in audit['classes']),
         pruned_slots=sum(r['pruned_slots'] for r in audit['classes']),idempotent=True,
         original_implementation_input_to_transform=False))
    source_provenance=[]
    for n in NAMES:
        raw=ROOT/('decompiled/render-complete/raw/'+n+'.java'); candidate=OWN/'sources'/(n+'.java')
        patch=''.join(difflib.unified_diff(raw.read_text(encoding='utf8').splitlines(True),candidate.read_text(encoding='utf8').splitlines(True),
                       fromfile=rel(raw),tofile=rel(candidate)))
        text(EV/'source-patches'/(n.rsplit('/',1)[1]+'.patch'),patch)
        snapshot=EV/'source-snapshots/trial-02'/(n+'.java')
        assert sha(candidate)==sha(snapshot)
        source_provenance.append(dict(raw=rec(raw),candidate=rec(candidate),measured_trial_02_snapshot=rec(snapshot),
                                      raw_byte_identical=False,repairs='source-rationale.md'))
    save(EV/'final-source-provenance.json',source_provenance)
    save(EV/'invocation-inventory.json',dict(measured_child_invocations=19,target_source_compiler_experiments=2,
         source_trial_budget=3,optional_final_passing_subset_invocations=0,optional_final_passing_subset_budget=1,
         helper_compiler_invocations=2,strict_oracle_invocations=3,all_fact_exports=3,static_javap_invocations=4,
         version_invocations=2,candidate_snapshot_invocations=2,candidate_transform_invocations=1,
         nonzero_child_exits=[dict(receipt=c['receipt'],role=c['role'],exit_code=c['exit_code']) for c in commands if c['exit_code']],
         commands=commands,orchestration_launches=[
             dict(command='py -3 -B decompiled/roundtrip-candidates/input-controls-v6/run.py setup',exit=0),
             dict(command='py -3 -B decompiled/roundtrip-candidates/input-controls-v6/run.py trial 1',exit=0),
             dict(command='py -3 -B decompiled/roundtrip-candidates/input-controls-v6/run.py trial 2',exit=0),
             dict(command='py -3 -B decompiled/roundtrip-candidates/input-controls-v6/run.py adapt',exit=1,
                  reason='Unchanged snapshot helper rejects durable-evidence output path; child exit 2 retained.'),
             dict(command='py -3 -B decompiled/roundtrip-candidates/input-controls-v6/run.py resume-adapt',exit=0)],
         historical_measurements_replayed=0,notes='Exploratory read-only shell/tool inspections are not target compiler/oracle measurements. Orchestration exit receipts are transcribed from actual terminal results, not coordinator reports.'))
    save(EV/'source-closure.json',dict(original_source_unit_classes=load(EV/'original-identities.json'),stages=closures,
         compiler_classpath=[rec(OWN/'dependencies/input-annotations.jar')],binary_target_dependencies=0,
         recursive_client_dependency_source_recovery=False,source_count=2,final_matching_complete_source_units=2,
         meaning='Complete emitted source units and every compiler output, not an end-to-end input/controller lifecycle.'))
    # All build outputs include both failed ordinary scopes, passing adapted scope,
    # helper class closures and the complete rejected-path recovery artifacts.
    files=sorted(p for p in BUILD.rglob('*') if p.is_file())
    archive=EV/'all-build-outputs.zip'; entries=[]
    with zipfile.ZipFile(archive,'x',zipfile.ZIP_DEFLATED) as z:
        for p in files:
            name=p.relative_to(BUILD).as_posix()
            assert not name.startswith('/') and '..' not in Path(name).parts
            info=zipfile.ZipInfo(name,(1980,1,1,0,0,0)); info.compress_type=zipfile.ZIP_DEFLATED
            z.writestr(info,p.read_bytes()); entries.append(dict(entry=name,sha256=sha(p),bytes=p.stat().st_size))
    with zipfile.ZipFile(archive) as z:
        assert z.testzip() is None
        assert len(z.namelist())==len(set(z.namelist()))==len(entries)
        import hashlib
        for e in entries: assert hashlib.sha256(z.read(e['entry'])).hexdigest()==e['sha256']
    save(EV/'class-archive-proof.json',dict(archive=rec(archive),entries=entries,entry_count=len(entries),
         selected_stage_classfiles=6,all_build_classfiles=sum(e['entry'].endswith('.class') for e in entries),
         original_target_classfiles_archived=False,archive_readback_verified=True))
    ordinary=set(load(ORDINARY)['ordinary_entries']); adapted=set(load(ADAPTED)['cumulative_adapted_entries'])
    new=[r['entry'] for r in strict['trial-02-pruned']['results']]
    assert not set(new)&(ordinary|adapted)
    summary=dict(schema='input-controls-v6-result-v1',status='TWO_COMPLETE_NEW_ADAPTED_INPUT_SOURCE_UNITS_MATCH',
         new_ordinary_entries=[],new_adapted_entries=sorted(new),new_ordinary_count=0,new_adapted_count=2,
         baseline_ordinary=192,baseline_adapted_excluding_ordinary=41,baseline_union=233,
         historical_92_added=0,third_party_dependency_classes_counted=0,
         stages={s:{k:strict[s][k] for k in ['selected','matched','mismatched','unresolved','original_missing','selected_scope_matches']} for s in stages},
         source_closure=rec(EV/'source-closure.json'),class_archive=rec(archive),
         source_compilations=2,source_budget=3,optional_final_subset_compilations=0,measured_child_invocations=19,
         prior_candidate_adaptations='Read-only methodology only; no historical generated target bytes carried and no prior measurement replayed.',
         candidate_adaptation='Unchanged PruneDeadFrameLocals --encoding compact; 33 frames, 65 pruned slots; no type/member/name transformations.',
         manifest=None,proof_kind='Manual source-derived adapted strict comparison, not a registered coordinator report.',
         limits=['No original source-text identity or raw class-byte equality.','No target loading/execution or JVM type-flow verification.',
                 'No input event delivery, controller/settings persistence, GUI/HUD rendering, native handling or runtime parity.',
                 'Only these two complete source units; original JAR has 17,430 unselected entries.'])
    save(EV/'summary.json',summary)
    doc='''# Sixth-cycle input controls: two complete adapted source units

November 29, 2026. **0 new ordinary identities; 2 new adapted identities.**
The unchanged strict oracle accepts both complete selected source units after
the unchanged candidate-only compact frame-liveness transform. This manual
proof is not a coordinator report and has no registered batch manifest.

The new scope is `decompiled/roundtrip-candidates/input-controls-v6/`.
No earlier candidate, shared tool, original source or sibling scope is edited.

## Exact new identities and complete source closure

| Class entry | Role | Final original/candidate/equal facts |
| --- | --- | --- |
| `com/moonsworth/lunar/client/util/RRIIHIRHRCOROIRHHIRRIROHCOCRRH.class` | Client KeyVersionPair: key string, input enum and legacy key code, constructor/accessors/equality/hash/text | 202 / 202 / 202 |
| `com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/HCOOHOOCIIIHOICIOCHCOCCOIIIIIH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class` | Client bridge keyboard/mouse key enum: 133 constants, virtual-key values, mouse conversion, platform-aware names and enum synthesis | 1760 / 1760 / 1760 |

Both are original client-owned support implementations, not third-party
dependencies. The pair links modern key strings, the input enum and legacy
integer bindings. The enum supplies keyboard values and all sixteen mouse
button conversions. This is practical static input support; controller delivery
and settings integration are not proven. The caller's lifecycle/settings owners,
Apollo, HUD/editor, Coordinates and accepted render base/composite/callbacks
remain excluded. All emitted selected classes are checked at every stage; these
two source units emit exactly two classfiles and no nested/anonymous/synthetic
classfiles. Enum synthetic methods and fields remain inside the complete enum.

The frozen 192 ordinary + 41 adapted union is checked by exact entry, with no
overlap. The historical 92 `com/lunarclient/apollo/mods/impl/` option holders are
also disjoint and add nothing. No concurrent sixth-cycle result is aggregated.

## Bounded experiments and retained failures

| Stage | Target compiler exit | Selected | MATCH | MISMATCH | UNRESOLVED |
| --- | ---: | ---: | ---: | ---: | ---: |
| Trial 01: byte-identical raw CFR source copies | 0 | 2 | 0 | 2 | 0 |
| Trial 02: bytecode-backed Java expression/branch reconstruction | 0 | 2 | 0 | 2 | 0 |
| Trial 02 plus unchanged compact candidate frame pass | no new compilation | 2 | 2 | 0 | 0 |

Two of the maximum three new source experiments were used. There is no third
compilation and no optional final subset compilation. Both failed complete
ordinary scopes, every emitted class, source snapshot, complete strict report
and full untruncated all-fact export remain durable. Trial 01 has 10 differing
facts in the pair and 42 in the enum. Trial 02 has exactly two StackMapTable
differences per class and no instruction differences. No unsupported original
attribute is present in the measured scopes.

`source-rationale.md` and exact source patches bind the original static javap
witnesses: Object-owned equals/hash invocations, explicit false/true return
tails, and separate enum name-branch stores. The raw decompiler tree is intact.
These Java repairs alone do not pass the strict gate.

One uniform unchanged `PruneDeadFrameLocals --encoding compact` pass processes
the complete two-class output, changes 33 frames and prunes 65 local slots.
Its audit reports idempotence and preservation of every non-StackMapTable byte
apart from enclosing attribute lengths. Candidate inputs and the unchanged
transform source are pinned. No original implementation or original frame is
an input to that transform. There is no namespace view, lookup hiding,
type/member-name restoration, metadata stripping, CP injection or code graft.
Both resulting identities are explicitly **source-derived-adapted**, not ordinary.

## Actual tools, dependencies and invocation record

The target compiler is actual installed Temurin **JDK 17.0.19** javac, with
`--release 17 -proc:none -implicit:none -g:none -encoding UTF-8`, explicit source
filenames and an empty sourcepath. Oracle and offline tools run on installed
Temurin **JDK 21.0.11**. Executables, JVM/module files, release descriptors,
source inputs, tools, commands and exit codes are SHA-256 bound in evidence.

The entire target compiler classpath is a two-entry exact-byte annotation JAR:
original-JAR `org/intellij/lang/annotations/Subst.class` and real locally cached
Lombok 1.18.30 `lombok/Generated.class`. Supplier archive hashes, class hashes,
duplicate checks and multi-release rejection are recorded. No original target
binary is on the compiler classpath. Original dependencies are not recompiled,
adapted or counted as recovered sources. ASM 9.8 is helper-only. No downloads,
installs, stubs, fake annotations or shaded donor classpath shortcuts are used.

There are **19 measured child processes**: two target compilers, two helper
compilers, three strict comparisons, three complete fact exports, four static
javap inspections, two version queries, two snapshot attempts and one transform.
Strict raw checks exit 1 twice; the passing strict check exits 0. One initial
snapshot attempt exits 2 because its report path was outside the helper's
required build root. The full rejected invocation survives. A separately named
corrected destination succeeds; neither helper compilation nor any target
compiler/oracle is replayed. Exact launcher history and all child receipts are
in `evidence/invocation-inventory.json` and `evidence/commands/`.

## Durable evidence and limits

`evidence/summary.json` lists exact new entries and every failed stage.
`source-closure.json`, source provenance/patches/snapshots, complete strict and
all-fact reports, transform audit and `frame-preservation-proof.json` bind the
source-to-compiler-to-adapter-to-oracle chain. `all-build-outputs.zip` retains
all selected raw/adapted classes and every emitted helper class, including its
nested classes, with full read-back entry hashes in `class-archive-proof.json`.
The ZIP contains no original target classfile. Loose generated classes remain
only under ignored `fabric-mod/build/input-controls-v6-proof/`.

`protected-hashes.json` compares before/after original, oracle and consumed
sealed input/tool/dependency identities. Original JAR SHA-256 remains
`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`;
unchanged oracle source remains
`cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`.
Terminal `inventory.json` hashes every durable owned artifact and this new doc,
excluding only itself. No manifest is created. No writes follow terminal seal.

This establishes selected structural equality under `resolved-class-structure-v1`,
not exact original source, raw-byte identity, JVM verification, target execution,
recursive client dependency recovery, event/controller delivery, settings or GUI
integration, native input handling, runtime behavior or whole-client parity.
There are 17,430 original entries outside the selected closure. Historical
adaptations are read-only methodology, with no carried target outputs or replay.
No Git command, delegation or background write is used.
'''
    text(DOC,doc)
    text(OWN/'RESULT.md','''# Input controls v6 result

**TWO_COMPLETE_NEW_ADAPTED_INPUT_SOURCE_UNITS_MATCH**

New ordinary: **0**. New adapted: **2**. Two complete new source units emit two
classes; all emitted classes are retained and compared. Exact entries:

```
'''+ '\n'.join(sorted(new))+'''
```

Trial 01 and Trial 02 ordinary outputs each compile successfully and then fail
strict comparison: 0 MATCH / 2 MISMATCH / 0 UNRESOLVED. Both complete failed
scopes remain preserved. Trial 02 plus unchanged candidate-only compact frame
pruning: **2 MATCH / 0 MISMATCH / 0 UNRESOLVED / 0 missing / 0 errors**.
The source repairs recover the original instruction facts; only frame pruning
produces the final adapted matches. There are 33 changed frames and 65 removed
dead local slots, with non-frame bytes preserved and idempotence confirmed.

Frozen baseline: 192 ordinary + 41 adapted = 233, with zero entry overlap.
The historical 92 option holders and annotation dependencies add zero gains.
Two source compiler hypotheses used of three; optional final subset unused.
19 measured children include two raw oracle exit-1 failures and a preserved
snapshot-path rejection (exit 2), followed by one corrected-path snapshot.
No completed compiler, transformation or strict comparison is replayed.

See `evidence/summary.json`, `invocation-inventory.json`, all complete strict/
all-fact reports, `source-closure.json`, source snapshots/patches, exact dependency
view receipt and `all-build-outputs.zip` with read-back class hashes.
Matching Fabric document:
`fabric-mod/docs/deobfuscation/roundtrip/input-controls-v6.md`.
No registered manifest is created; this is authentic manual adapted evidence.

Original JAR, strict oracle and sealed proof/tool/dependency hashes are verified
before/after in `protected-hashes.json`; terminal `inventory.json` includes this
result, every owned durable artifact and the new Fabric doc, excluding itself.
No original target classes are archived or loaded. The complete selected Java
closure does not establish recursive client sources, controller/event delivery,
settings/HUD/render integration, native behavior, JVM verification, exact source
text or runtime/client equivalence. 17,430 original entries remain unselected.
No old/shared/sibling edits, target loading, stubs, downloads, Git or delegation.
''')
    print(json.dumps(dict(status=summary['status'],archive=rec(archive),doc=rec(DOC)),indent=2))

def seal():
    assert (OWN/'RESULT.md').exists() and DOC.exists() and not (OWN/'inventory.json').exists()
    before=load(EV/'protected-before.json')['files']+load(EV/'adaptation-protected-before.json')['files']
    unique={r['path']:r for r in before}
    checked(list(unique.values()))
    pairs=[]
    for path,r in sorted(unique.items()):
        after=rec(ROOT/path)
        assert r==after
        pairs.append(dict(path=path,before_sha256=r['sha256'],after_sha256=after['sha256'],bytes=r['bytes'],unchanged=True))
    for p in (EV/'commands').glob('*.json'): checked(load(p)['inputs'])
    save(OWN/'protected-hashes.json',dict(schema='input-controls-v6-protected-hashes-v1',all_unchanged=True,
         protected_file_count=len(pairs),files=pairs,
         scope='Original/oracle, actual JDKs, selected raw sources, sealed baseline/docs/methodology and consumed helper dependencies.'))
    files=sorted(p for p in OWN.rglob('*') if p.is_file())+[DOC]
    assert not any(p.suffix=='.class' for p in files)
    inventory=OWN/'inventory.json'
    save(inventory,dict(schema='input-controls-v6-terminal-inventory-v1',
         files=[rec(p) for p in sorted(files)],self_excluded=True,registered_manifest=None,
         scope='All durable files under owned new subtree plus the matching new Fabric document. No writes after this seal.'))
    result=load(inventory)
    assert set(r['path'] for r in result['files'])==set(rel(p) for p in files)
    checked(result['files'])
    print(json.dumps(dict(status='SEALED',inventory=rec(inventory),artifacts=len(result['files']),
                          protected_files=len(pairs),new_ordinary=0,new_adapted=2),indent=2))

if __name__=='__main__':
    if sys.argv[1]=='collect': collect()
    elif sys.argv[1]=='seal': seal()
    else: raise RuntimeError('Unknown operation')
