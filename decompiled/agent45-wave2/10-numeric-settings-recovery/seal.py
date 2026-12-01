"""Terminal integrity, complete direct-input/stage accounting, and honest result."""
from run import *
from class_headers import header

def file_record(p):
    b=p.read_bytes();return dict(path=rel(p),sha256=sha(b),bytes=len(b))

def main():
    assert not (OWN/'inventory.json').exists()
    numeric=json.loads((OWN/'numeric-qualified-strict.json').read_text())
    mixed=json.loads((OWN/'repaired03-frames-strict.json').read_text())
    assert numeric['selected_scope_matches'] and numeric['selected']==numeric['matched']==1
    assert mixed['selected']==2 and mixed['matched']==1 and mixed['unresolved']==1 and not mixed['mismatched']
    selection=json.loads((OWN/'selection.json').read_text())
    expected=sorted(n+'.class' for n in OWNERS)
    with zipfile.ZipFile(ROOT/'lunar-original.jar') as z:
        names=z.namelist()
        assert len(names)==len(set(names))
        for u in selection['units']:
            actual=sorted(n for n in names if n==u['owner']+'.class' or n.startswith(u['owner']+'$') and n.endswith('.class'))
            assert actual==[x['entry'] for x in u['closure']]
            for r in u['closure']:assert sha(z.read(r['entry']))==r['sha256']
    commands=[]
    for p in sorted((OWN/'commands').glob('*/receipt.json')):
        d=json.loads(p.read_text());assert isinstance(d['numeric_exit'],int)
        for stream in ['stdout','stderr']:assert sha((p.parent/(stream+'.log')).read_bytes())==d[stream+'_sha256']
        commands.append(dict(label=p.parent.name,receipt=rel(p),**d))
    save(OWN/'commands-index.json',dict(count=len(commands),commands=commands,
        shell_orientation_failures=[dict(exit=1,kind='initial read-only inline Python unmatched parenthesis'),dict(exit=1,kind='read-only inline Python assumed list-valued classes; int-valued manifest schema')],
        preparation_failure=dict(exit=1,evidence='preparation-recovery.json'),
        known_tool_read_failure='One lookup used nonexistent decompiled/raw path; corrected to decompiled/render-complete/raw. No write occurred.',
        all_native_measurements_blocking=True,no_completed_measurement_replayed=True))
    experiments=[]
    for label in ['raw','repaired01','repaired02','repaired03']:
        e=json.loads((OWN/(label+'-emissions.json')).read_text())
        if e['compiler_exit']==0:assert e['complete'] and sorted(r['entry'] for r in e['entries'])==expected
        row=dict(label=label,compiler_exit=e['compiler_exit'],emitted=len(e['entries']),complete=e['complete'],spec=rel(OWN/(label+'-spec.json')),
            emissions=rel(OWN/(label+'-emissions.json')),strict_reports=[])
        for suffix in ['strict','restored-strict','frames-strict']:
            p=OWN/(label+'-'+suffix+'.json')
            if p.exists():
                d=json.loads(p.read_text());row['strict_reports'].append(dict(path=rel(p),selected=d['selected'],matched=d['matched'],mismatched=d['mismatched'],unresolved=d['unresolved'],
                    errors=d['errors'],original_only_count=d['original_only_count'],whole_selected_scope_matches=d['selected_scope_matches']))
        experiments.append(row)
    save(OWN/'experiments.json',dict(experiments=experiments,passing_numeric_subset_report=rel(OWN/'numeric-qualified-strict.json'),
        target_compiles=4,successful_target_compiles=2,compiler_failures=2,no_failed_partial_output_qualified=True))
    stages=[]
    for u in selection['units']:
        n=u['owner'];entry=n+'.class';chain=[]
        for stage,folder in [('raw-javac','repaired03/classes'),('namespace-restored','repaired03-namespace-restored/classes'),('identity-restored','repaired03-identity-restored'),('frame-pruned','repaired03-frames')]:
            p=BUILD/folder/entry;b=p.read_bytes(); f=header(b);assert f['owner']==n
            chain.append(dict(stage=stage,**file_record(p),internal_owner=f['owner'],classfile_major=f['major']))
        status=next(r for r in mixed['results'] if r['entry']==entry)
        stages.append(dict(owner=n,entry=entry,raw_source=u['raw_source'],raw_source_sha256=u['raw_sha256'],
            compiler_source=file_record(OWN/'sources/repaired03'/(n+'.java')),original_closure=u['closure'],
            stages=chain,strict_result=status,ordinary=False,adapted_numeric_qualified=(n==OWNERS[0]),
            compiler_source_identity='Class names unchanged; numeric implementation compiles under parent setter name and Boolean implementation under covariant get. Exact source-to-class method mapping is restored with bounded candidate-only rules before strict comparison.'))
    save(OWN/'source-unit-stage-bindings.json',dict(units=stages,all_original_owner_dollar_closures_complete=True,all_successful_emission_sets_complete=True,
        generated_identity_map='repaired03-candidate-map.tsv',namespace_map='namespace-config.json',source_repairs='source-repairs.json',final_source_change='hypothesis03-repairs.json'))
    # Preserve every owned ephemeral build file and re-read every archive entry.
    build_archive=folder_archive('complete-owned-build',BUILD)
    save(OWN/'build-preservation.json',dict(root=rel(BUILD),files=len(build_archive['members']),archive=build_archive,complete=True))
    archives=[]
    for p in sorted((OWN/'archive-receipts').glob('*.json')):
        r=json.loads(p.read_text());zpath=ROOT/r['path'];assert sha(zpath.read_bytes())==r['sha256']
        with zipfile.ZipFile(zpath) as z:
            assert z.namelist()==[m['entry'] for m in r['members']] and z.testzip() is None
            for m in r['members']:assert sha(z.read(m['entry']))==m['sha256']
        archives.append(dict(path=r['path'],sha256=r['sha256'],members=len(r['members']),readback=True))
    save(OWN/'archive-validation.json',dict(archives=archives,all_passed=True))
    # First observations remain honestly timed; terminal hashes are not backdated.
    obs=[json.loads(l) for l in (OWN/'input-observations.jsonl').read_text().splitlines()]
    bypath={}
    for r in obs:bypath.setdefault(r['path'],[]).append(r)
    protected=[]
    for name,rows in sorted(bypath.items()):
        p=Path(name);p=p if p.is_absolute() else ROOT/p
        current=file_record(p); unchanged=all(r['sha256']==current['sha256'] for r in rows)
        protected.append(dict(**current,unchanged_since_first_scripted_pin=unchanged,first=rows[0],observations=len(rows)))
    assert all(r['unchanged_since_first_scripted_pin'] for r in protected)
    save(OWN/'protected-inputs.json',dict(at=now(),unique_paths=len(protected),all_unchanged=True,paths=protected,
        limitations='Orientation reads preceded first scripted pins. Hashes do not establish unrecorded earlier timing. Full OS/environment hermeticity is not claimed. Earlier Python runner development byte versions were not snapshotted; exact child argv, source/compiler inputs and emitted bytes are preserved.'))
    late=[]
    for p in [Path(sys.executable),JDK/'lib/ct.sym']:
        late.append(dict(**file_record(p),timing='terminal only; not asserted pre-execution'))
    current_oracle=ROOT/'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'
    frozen=OWN/'tools/RecoveredClassVerifier.java'
    (OWN/'current-vs-frozen-oracle.patch').write_text(''.join(difflib.unified_diff(frozen.read_text().splitlines(True),current_oracle.read_text().splitlines(True),fromfile='sealed-used-oracle',tofile='current-shared-oracle')),encoding='utf8')
    direct_inputs=dict(schema='task10-complete-direct-input-accounting-v1',
        original=file_record(ROOT/'lunar-original.jar'),
        compiler_spec=file_record(OWN/'repaired03-spec.json'),
        raw_sources=[file_record(OWN/'sources/raw'/(n+'.java')) for n in OWNERS],
        compiler_sources=[file_record(OWN/'sources/repaired03'/(n+'.java')) for n in OWNERS],
        ordered_target_classpath=[file_record(ROOT/p['path']) for p in json.loads((OWN/'repaired03-spec.json').read_text())['classpath']],
        supplier_inventory=file_record(OWN/'compiler-inputs.json'),namespace_configuration=file_record(OWN/'namespace-config.json'),
        parent_method_view=file_record(OWN/'inherited-api-map.tsv'),candidate_method_view=file_record(OWN/'repaired03-candidate-map.tsv'),
        tools=[file_record(p) for p in sorted((OWN/'tools').glob('*.java'))],
        helper_binary_archive='archives/complete-owned-build.zip',
        native_executable_platform_and_asm_pins='protected-inputs.json',commands='commands-index.json',late_only=late,
        identity_qualification='All explicitly supplied source, classpath, mapping, oracle and adapter inputs are enumerated and hashed. JDK modules/platform archives, binaries and local ASM are hash pinned; process/OS environment is not claimed hermetic. Original selected implementations are excluded from all target compiler classpaths. Namespace and two inherited API method names differ only in compiler views, with inverse audits; actual recovered output must pass the unchanged frozen strict oracle.',
        current_oracle_diff='current-vs-frozen-oracle.patch',frozen_oracle_sha256=sha(frozen.read_bytes()))
    save(OWN/'complete-inputs.json',direct_inputs)
    accepted=stages[0]
    save(OWN/'qualified-classes.json',dict(schema='task10-qualified-adapted-source-evidence-v1',status='PROPOSED_NOT_ADMITTED',new_ordinary=0,new_adapted=1,
        complete_source_units=1,classes=[accepted],strict_report=rel(OWN/'numeric-qualified-strict.json'),
        archive=rel(OWN/'archives/numeric-qualified.zip'),excluded_owner=OWNERS[1],excluded_reason='Oracle unsupported RuntimeInvisibleTypeAnnotations; no weakening or metadata removal permitted.'))
    frame=json.loads((OWN/'repaired03-frame-audit.json').read_text()); frame_numeric=next(c for c in frame['classes'] if c['entry']==OWNERS[0]+'.class')
    planned=['REPORT.md','result.json','inventory.json']
    changed=sorted({rel(p) for root in [OWN,BUILD] for p in root.rglob('*') if p.is_file()}|{rel(OWN/x) for x in planned})
    result=dict(schema='agent45-wave2-task10-v1',task='10-numeric-settings-recovery',status='PARTIAL_SUCCESS_ONE_ADAPTED_NUMERIC_ONE_BOOLEAN_UNRESOLVED',
        admission_status='NO_SHARED_ADMISSION_EDITED; coordinator review required',selected_owners=OWNERS,selected_owner_count=2,
        selected_identities=2,complete_original_closures=True,new_ordinary=0,new_adapted_qualified=1,new_admitted=0,complete_qualified_source_units=1,
        admitted_baseline=663,admitted_overlap=[],excluded_tasks=['11 enum/list owners','14 migration slots24/25'],
        numeric=dict(owner=OWNERS[0],status='MATCH_ADAPTED',original_sha256=numeric['results'][0]['original_sha256'],candidate_sha256=numeric['results'][0]['recompiled_sha256'],
            compiler='Eclipse Adoptium javac 17.0.19 --release 17',compiler_exit=0,strict_exit=0,selected=1,matched=1,mismatched=0,unresolved=0,
            changed_frames=frame_numeric['changed_frames'],pruned_slots=frame_numeric['pruned_slots'],
            report=rel(OWN/'numeric-qualified-strict.json'),qualified_ledger=rel(OWN/'qualified-classes.json')),
        boolean=dict(owner=OWNERS[1],status='UNRESOLVED_NOT_QUALIFIED',compiler_exit=0,reason='unsupported field attribute RuntimeInvisibleTypeAnnotations',
            report=rel(OWN/'repaired03-frames-strict.json')),
        full_scope=dict(strict_exit=1,selected=2,matched=1,mismatched=0,unresolved=1,original_only=17430,report=rel(OWN/'repaired03-frames-strict.json')),
        exact_changed_files=changed,commands_index=rel(OWN/'commands-index.json'),command_count=len(commands),experiments=rel(OWN/'experiments.json'),
        inputs=rel(OWN/'complete-inputs.json'),identity_bindings=rel(OWN/'source-unit-stage-bindings.json'),
        protections=dict(all_observed_inputs_unchanged=True,shared_edits=False,sealed_candidate_edits=False,network=False,target_execution=False,nested_agents=False),
        caveats=['Adapted structural equality only; raw javac output is not a match.','Source compiler identities and inherited API declarations require explicit reversible method/namespace views.','Two compiler failures, JDK21 mismatches and the unresolved Boolean result are retained.','No author-source identity, JVM type-flow verification, runtime behavior, standalone build or whole-client readiness claim.','Some orientation reads precede first hash; runner development byte versions are not all retained; exact child compiler inputs/argv/emissions are retained.'],
        next_action='Coordinator independently review the numeric complete singleton and the new bounded identity adapter before admission. Keep Boolean unqualified until a separately reviewed strict oracle supports its type-annotation structures; do not strip annotations.',
        whole_client_readiness='UNKNOWN')
    save(OWN/'result.json',result)
    report=f'''# Task 10: numeric settings recovery

**Partial success: one complete numeric owner qualifies as adapted structural recovery; one Boolean owner remains unresolved. No shared admission was changed.**

## Scope and actual result

The current manifests reconstruct **663 admitted identities**, with no duplicates. Both selected singleton owner-plus-`$` closures are absent from that union and the v11 reservation snapshot. Existing config-values v7/v8/v9 and settings candidates were inspected before compilation. Enum/list owners (including MULTI_NUMBER and grouped Boolean lists) and migration slots24/25 were excluded.

| Owner under `{Q}/` | Source closure | Final status |
| --- | --- | --- |
| `CCIHRCIHIIRIRCCRORROORHRRRICCC` | 1 original / 1 emitted class | **MATCH, adapted** |
| `OOCOIOIHCHOOHHROIHHRIRHIOCCOHO` | 1 original / 1 emitted class | **UNRESOLVED**, unsupported field `RuntimeInvisibleTypeAnnotations` |

The full two-class report remains **FAIL: 1 MATCH, 0 MISMATCH, 1 UNRESOLVED**, actual exit 1. A preregistered singleton copy of exactly the already-matching numeric bytes independently passes strict comparison: **selected 1, matched 1, mismatched 0, unresolved 0, errors 0, exit 0**. This singleton is a complete original closure, not a fragment. It preserves all 17,431 original-only entries. The full report preserves all 17,430. See `numeric-qualified-strict.json`, `repaired03-frames-strict.json` and `qualified-classes.json`.

## Source and original-bytecode repairs

Saved `javap -v -p -c -s` witnesses cover both originals and their genuine parent. The numeric class Signature restores `T extends Number & Comparable<T>` (original witness line 1383). Source fixes restore lost generic casts, qualify a utility shadowed by an inherited nested type, and restore the witnessed branch-local conversion assignments. At conversion offsets **115–119**, the original explicitly casts the Number local through `CHECKCAST Number` before `ARETURN`; the final source preserves that redundant operation rather than deleting it.

The original setter `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Number)V` clamps at offsets **0–55**, conditionally rounds Float at **56–101**, rounds Double at **102–147**, and calls the inherited Object setter. String loading `RROROORHOCIHOHRICIOICCHICCRORH(String)V` at **3–12** parses a Double, converts to the stored numeric kind and calls this setter. `provide()Lcom/google/gson/JsonElement;` retains min/max, forceMin/forceMax, value_type and roundTo. These are static bytecode facts, not runtime tests. Full strict equality includes all remaining class facts supported by the oracle.

Java source cannot directly express the obfuscated synthetic bridge arrangement. The compiler source view names the numeric implementation as the inherited generic setter and the Boolean implementation as covariant `get()`. A bounded candidate-only identity pass restores their original names, the witnessed lambda name, and exactly two compiler bridge access masks **0x1041 -> 0x1001**. Every rule is explicit, hash pinned, collision checked and canonical-inverse checked. The adapter receives no original bytecode or frames. No method body is grafted or invented. These adaptations prohibit an ordinary/raw-javac recovery claim.

## Genuine inputs and required compiler views

`complete-inputs.json` and `compiler-inputs.json` enumerate the exact direct source/classpath/tool/mapping inputs, hashes and supplier identities. The compiler declaration slice contains **548 unchanged genuine original-JAR entries plus the unchanged local Lombok Generated annotation**; both selected implementations are excluded. The raw JAR is pinned to `{numeric['original_jar_sha256']}`.

Compilation additionally requires an explicitly audited namespace view renaming the unrelated listener interface so its same-name annotation package is accessible. Two public synthetic parent bridges are made compiler-visible only. That visibility alone failed: javac did not recognize inherited generic interface implementation after obfuscation. A second reversible compiler-only method-name view maps the parent's two real implementations to the interface method names. Original parent bridges at offsets **5** and **6** witness the exact dispatch tuples (`commands/witness-parent-javap/stdout.log`, lines 3258–3280). It adds no methods, code, fields, signatures or type relationships. Selected target methods do not call those renamed parent tuples. Compiler views are qualified dependencies, not recovered original artifacts. All successful outputs are restored to original namespaces before qualification.

The final target compiler is installed **Eclipse Adoptium javac 17.0.19**, with `--release 17 -g:none -proc:none -implicit:none -encoding UTF-8`, an empty sourcepath and the exact two-entry classpath in `repaired03-spec.json`. All sources for both closures are explicit. JDK21 tool binaries/platform modules and local ASM inputs are pinned. The unchanged historical strict oracle source SHA is `{sha(frozen.read_bytes())}`. The initial preparation assertion caught a different current shared oracle SHA; inspection found only a JSON Unicode-escaping optimization. The failed prepare attempt is retained; the existing sealed oracle copy is used unchanged. `current-vs-frozen-oracle.patch` records that distinction. No comparison rule was changed.

## Measurements and retained failures

| Target compiler input | Compiler exit | Emitted | Selected strict result |
| --- | ---: | ---: | --- |
| raw CFR, JDK21 | 1 | 0 | Not run; no emitted classes |
| repaired01, namespace view only, JDK21 | 1 | 0 | Not run; inherited generic implementation blocker |
| repaired02, complete compiler API view, JDK21 | 0 | 2 | Raw and restored: 0 MATCH / 1 MISMATCH / 1 UNRESOLVED |
| repaired03, witnessed redundant cast, JDK17 | 0 | 2 | Raw/restored failures retained; restored numeric differs only in 7 StackMap facts |
| repaired03, existing candidate-only frame pass | No new compiler | 2 | 1 MATCH / 0 MISMATCH / 1 UNRESOLVED |
| identical numeric singleton | No compiler or transform | 1 | **1 MATCH / 0 MISMATCH / 0 UNRESOLVED** |

JDK17 avoids JDK21's extra synthetic-bridge MethodParameters emission without stripping generated metadata. The existing unchanged `PruneDeadFrameLocals` applies uniform compact candidate-derived liveness pruning. Numeric audit: **{frame_numeric['changed_frames']} changed frames, {frame_numeric['pruned_slots']} pruned slots**. The independent read-only framing audit confirms byte-identical constant pools and all non-frame bytes, with six in-memory controls. It emits no class bytes and does not consult originals. Frames are neither copied from originals nor recomputed with COMPUTE_FRAMES/MAXS.

`commands-index.json` records **{len(commands)} native child commands**, exact argv, stdout/stderr hashes and numeric exits. Wrapper entry points actually run were `run.py prepare` (assertion failure), `run.py resume-prepare`, `run.py compile raw`, `repair.py view`, `repair.py sources`, `run.py compile repaired01`, `repair.py inherited-api`, `run.py compile repaired02`, `repair.py restore repaired02`, `repair.py hypothesis03`, `run.py compile repaired03`, `repair.py restore repaired03`, `repair.py frames repaired03`, `qualify.py` and `seal.py`. Initial read-only inline inspection syntax/schema failures and the incorrect raw-source lookup are separately disclosed. No completed compiler, transform or oracle job was replayed to recover a missing result.

## Evidence integrity and limitations

All **{len(protected)}** directly observed input paths retain their recorded hashes. Earlier orientation reads preceded first scripted hashes; no retrospective timing claim is made. Earlier Python runner development byte versions were not all snapshotted. Exact native argv, compiler source byte versions, mappings, dependency/view bytes, helper sources, emitted class bytes and full strict reports are durable. `build-preservation.json` accounts for every **{len(build_archive['members'])}** owned build file in `archives/complete-owned-build.zip`; every archive member was read back. `source-unit-stage-bindings.json` joins the entire original and successful emission closures through every byte stage. `result.json` contains the exact changed-file list; `inventory.json` seals all owned durable files except itself.

All writes are confined to `decompiled/agent45-wave2/10-numeric-settings-recovery/` and `fabric-mod/build/agent45-wave2/10-numeric-settings-recovery/`. No shared source, ledger, sealed candidate or other worker directory was changed. No Git operation, network, nested agent, target class/client/native execution or service launch occurred. Only compiler, bytecode-disassembler and offline parser/verifier tools executed. All calls were blocking; no background writer remains.

**Next action:** coordinator independently review the complete numeric singleton and the new bounded identity adapter before admission. Keep the Boolean owner unqualified until a separately reviewed strict oracle supports its type-annotation structures; do not remove metadata or weaken comparison. The proof establishes adapted structural equality under `resolved-class-structure-v1`, not author source-text identity, JVM type-flow verification, runtime behavior, standalone dependency closure or whole-client readiness. Whole-client readiness remains **UNKNOWN**.
'''
    (OWN/'REPORT.md').write_text(report,encoding='utf8')
    rows=[file_record(p) for p in sorted(OWN.rglob('*')) if p.is_file() and p.name!='inventory.json']
    save(OWN/'inventory.json',dict(schema='task10-terminal-file-inventory-v1',at=now(),owned_root=rel(OWN),files=rows,
        excludes=['inventory.json (self)'],build_files_preserved_in='archives/complete-owned-build.zip',no_background_writes=True))
    print(json.dumps(dict(status=result['status'],qualified_adapted=1,ordinary=0,boolean='UNRESOLVED',native_commands=len(commands),durable_files=len(rows),
        inventory_sha256=sha((OWN/'inventory.json').read_bytes()),report=rel(OWN/'REPORT.md'),result=rel(OWN/'result.json')),indent=2))

if __name__=='__main__':main()
