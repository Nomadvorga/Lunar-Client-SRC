"""Seal only this new subtree and its assigned doc; --verify never writes."""
import json, pathlib, sys
from saved_index import ROOT, OWN, PREFIX, PINS, JAR, JAR_SHA, ORACLE, ORACLE_SHA, OLD_LEDGER, ORDINARY, Registry, loads, sha, digest, need, write

DOC='fabric-mod/docs/deobfuscation/roundtrip/adapted-cycle-index-v5.md'
def relative(p):return p.relative_to(ROOT).as_posix()
def artifacts():
    files=sorted(p for p in OWN.rglob('*') if p.is_file() and p!=OWN/'inventory.json')
    need(not any('__pycache__' in p.parts or p.suffix=='.pyc' for p in files),'UNINTENDED_BYTECODE_OUTPUT')
    files.append(ROOT/DOC)
    return sorted([{'path':relative(p),'sha256':digest(p),'bytes':p.stat().st_size} for p in files],key=lambda q:q['path'])

def protection_set():
    before=loads((OWN/'protected-before.json').read_bytes());expected={row['path']:dict(row) for row in before['files']}
    for catalog in ['consumed-evidence.json','supplemental-consumed-evidence.json']:
        j=loads((OWN/catalog).read_bytes())
        for row in j['extra_hash_checked_inputs']:
            p=row['path']
            if p in expected:need(expected[p]['sha256']==row['sha256'],'CONFLICTING_PROTECTION_PIN',p)
            else:expected[p]=dict(row)
    return expected,len(before['files'])

def check_protected(expected):
    rows=[]
    for p,r in sorted(expected.items()):
        q=ROOT/p;h=digest(q);need(h==r['sha256'],'PROTECTED_FILE_DRIFT',p)
        need(q.stat().st_size==r['bytes'],'PROTECTED_SIZE_DRIFT',p)
        rows.append({'path':p,'before_sha256':r['sha256'],'after_sha256':h,'bytes':q.stat().st_size,'unchanged':True,'pin_authorities':r.get('pin_authorities',[])})
    need(expected[JAR]['sha256']==JAR_SHA and expected[ORACLE]['sha256']==ORACLE_SHA,'CORE_IDENTITY_CONFLICT')
    return rows

def check_carries():
    carries=[]
    for origin,target in [(ORDINARY,'ordinary-exclusion-ledger.json'),(OLD_LEDGER,'baseline-ledger-carry.json')]:
        a=ROOT/origin;b=OWN/target;need(a.read_bytes()==b.read_bytes(),'CARRY_SNAPSHOT_DRIFT',target)
        carries.append({'origin_path':origin,'copy_path':relative(b),'sha256':digest(b),'byte_identical':True})
    return carries

def verify():
    inv=OWN/'inventory.json';need(inv.exists(),'MISSING_TERMINAL_INVENTORY')
    Registry().verify_before()
    j=loads(inv.read_bytes());need(j['schema']=='adapted-cycle-index-v5-terminal-inventory' and j['self_excluded'] is True,'INVALID_TERMINAL_INVENTORY')
    actual=artifacts();need(j['artifacts']==actual,'TERMINAL_ARTIFACT_DRIFT')
    need(j['artifact_count']==len(actual),'TERMINAL_COUNT_DRIFT')
    expected,initial=protection_set();rows=check_protected(expected);p=loads((OWN/'protected-hashes.json').read_bytes())
    need(p['files']==rows and p['protected_count']==len(rows) and p['initial_protected_count']==initial,'PROTECTED_READBACK_CONFLICT')
    carries=check_carries();receipt=loads((OWN/'seal-receipt.json').read_bytes())
    need(receipt['exact_byte_carries']==carries,'CARRY_RECEIPT_CONFLICT')
    need(receipt['protected_count']==len(rows) and receipt['initial_protected_count']==initial,'SEAL_PROTECTED_COUNT_CONFLICT')
    need(receipt['reviewed_input_inventory_pins']==PINS,'SEAL_INPUT_PIN_CONFLICT')
    for r in receipt['proof_outputs']:
        need(digest(ROOT/r['path'])==r['sha256'],'SEALED_PROOF_OUTPUT_DRIFT',r['path'])
    return {'status':'SEALED_TERMINAL_INVENTORY_PASS','artifact_count':len(actual),'protected_count':len(rows),'initial_protected_count':initial,'all_protected_unchanged':True,'terminal_inventory':relative(inv),'terminal_inventory_sha256':digest(inv),'read_only_verification':True}

def seal():
    need(not (OWN/'inventory.json').exists(),'SEALED_OUTPUT_IMMUTABLE')
    for name in ['protected-hashes.json','seal-receipt.json']:
        need(not (OWN/name).exists(),'PARTIAL_SEAL_EXISTS',name)
    Registry().verify_before()
    index=loads((OWN/'adapted-class-index.json').read_bytes());summary=loads((OWN/'summary.json').read_bytes());controls=loads((OWN/'metadata-checks.json').read_bytes())
    need(index['counts']==summary['counts'] and controls['failed']==0 and controls['passed']==len(controls['checks']),'INCOMPLETE_SEAL_INPUT')
    need(summary['new_ordinary_entries']==[] and summary['no_new_measurement'] is True,'UNSUPPORTED_NEW_MEASUREMENT_CLAIM')
    for field in ['source_compilations_invoked','transformations_invoked','strict_oracle_invocations','old_fixture_suite_replays','target_loads_or_executions','git_operations','delegated_agents']:
        need(summary[field]==0,'FORBIDDEN_EXECUTION_DISCLOSURE',field)
    expected,initial=protection_set();rows=check_protected(expected);carries=check_carries()
    write('protected-hashes.json',{'schema':'adapted-cycle-index-v5-protected-before-after','initial_before_record':{'path':relative(OWN/'protected-before.json'),'sha256':digest(OWN/'protected-before.json')},'initial_protected_count':initial,'protected_count':len(rows),'all_unchanged':True,'additional_pin_basis':'Exact hashes in immutable reviewed source/compiler/transform receipts, first checked before successful index output. These are not invented pre-task snapshots.','files':rows})
    proof_names=['adapted-class-index.json','scope-plan.json','summary.json','metadata-checks.json','source-closures.json','raw-compiler-scopes.json','report-bindings.json','failures.json','supporting-evidence.json','consumed-evidence.json','supplemental-consumed-evidence.json','protected-hashes.json','RESULT.md']
    proof=[{'path':relative(OWN/name),'sha256':digest(OWN/name)} for name in proof_names]
    proof.append({'path':DOC,'sha256':digest(ROOT/DOC)})
    write('seal-receipt.json',{'schema':'adapted-cycle-index-v5-seal-receipt','counts':index['counts'],'initial_protected_count':initial,'protected_count':len(rows),'all_protected_unchanged':True,'reviewed_input_inventory_pins':PINS,'exact_byte_carries':carries,'proof_outputs':proof,'write_ownership':[relative(OWN)+'/',DOC],'terminal_inventory_self_excluded':True,'terminal_sha_delivery':'Returned after inventory creation; not embedded in any hashed artifact to avoid self-reference.','execution_limits':{field:summary[field] for field in ['source_compilations_invoked','transformations_invoked','strict_oracle_invocations','old_fixture_suite_replays','target_loads_or_executions','git_operations','delegated_agents']},'ordinary_qualification':index['ordinary_exclusions']['qualification'],'trust_boundary':'Metadata aggregation only. Reviewed inventory pins identify preserved bytes; they do not prove historical execution or runtime equivalence.'})
    rows=artifacts()
    write('inventory.json',{'schema':'adapted-cycle-index-v5-terminal-inventory','self_excluded':True,'artifact_count':len(rows),'ownership':[relative(OWN)+'/',DOC],'artifacts':rows})
    return verify()

if __name__=='__main__':
    need(sys.argv[1:] in [[],['--verify']],'INVALID_ARGUMENTS')
    print(json.dumps(verify() if '--verify' in sys.argv else seal(),indent=2))
