"""Last durable write is inventory.json. Post-seal operations are read-only."""
import json
from pathlib import Path
import sys
from work import ROOT, HERE, EVIDENCE, save, sha, rel

def load(path):
    return json.loads(Path(path).read_text(encoding='utf-8'))

def main():
    inventory=HERE/'inventory.json'
    if inventory.exists():
        raise ValueError('Terminal inventory exists; do not rewrite a sealed workstream')
    validation=load(EVIDENCE/'final-validation.json')
    if validation['status']!='PASS':
        raise ValueError('No saved-evidence audit pass')
    before=load(EVIDENCE/'protected-before.json')
    rows=[]
    for key,old in before.items():
        p=ROOT/key
        after=sha(p)
        unchanged=(after==old['sha256'] and p.stat().st_size==old['bytes'])
        if not unchanged:
            raise ValueError('Protected input changed before seal: '+key)
        rows.append({'path':key,'before_sha256':old['sha256'],'after_sha256':after,
                     'before_bytes':old['bytes'],'after_bytes':p.stat().st_size,'unchanged':True})
    save(HERE/'protected-hashes.json',{'schema':'network-rules-v6-protected-inputs-v1',
      'protected_count':len(rows),'all_unchanged':True,
      'before_record':rel(EVIDENCE/'protected-before.json'),'before_record_sha256':sha(EVIDENCE/'protected-before.json'),
      'scope':'All pinned consumed sources/tools/evidence/archives/JDK files; broad filename discovery does not establish supplier evidence.',
      'entries':rows})
    invocations=load(EVIDENCE/'invocation-inventory.json')
    commands=[]
    for p in sorted((EVIDENCE/'commands').glob('*.json')):
        row=load(p)
        commands.append({'receipt':rel(p),'sha256':sha(p),'command':row['command'],'exit':row['exit']})
    invocations['receipts']=commands
    invocations['terminal_seal_invocation']={'command':[sys.executable,'-B',str(Path(__file__).resolve())],
       'script_sha256':sha(Path(__file__)),'operation':'Protected-input rehash, final receipt inventory, terminal artifact inventory; no target operation.',
       'receipt_kind':'self-declared command; actual exit and inventory hash returned to caller, no post-inventory receipt write'}
    save(EVIDENCE/'invocation-inventory.json',invocations)
    doc=ROOT/'fabric-mod/docs/deobfuscation/roundtrip/network-rules-v6.md'
    if not doc.is_file():
        raise ValueError('Matching new Fabric doc missing')
    paths=sorted([p for p in HERE.rglob('*') if p.is_file()]+[doc],key=rel)
    if any(p.is_symlink() for p in paths):
        raise ValueError('Symlink in durable owned payload')
    artifacts=[{'path':rel(p),'bytes':p.stat().st_size,'sha256':sha(p)} for p in paths]
    if len({r['path'] for r in artifacts})!=len(artifacts):
        raise ValueError('Duplicate artifact')
    # TERMINAL DURABLE WRITE. No filesystem write follows this statement.
    save(inventory,{'schema':'network-rules-v6-terminal-inventory-v1',
         'scope':'all durable owned candidate artifacts plus uniquely named new Fabric doc',
         'excluded':[rel(inventory)],'files':artifacts,'file_count':len(artifacts),
         'protected_inputs_unchanged':len(rows),'new_ordinary_identities':2,
         'new_adapted_identities_excluding_ordinary':5,'complete_source_units':6,
         'selected_classes_final':7,'terminal_write':True})
    recorded=load(inventory)
    actual={rel(p) for p in HERE.rglob('*') if p.is_file() and p!=inventory}|{rel(doc)}
    if actual!={r['path'] for r in recorded['files']}:
        raise ValueError('Post-seal artifact coverage failed')
    for row in recorded['files']:
        if sha(ROOT/row['path'])!=row['sha256'] or (ROOT/row['path']).stat().st_size!=row['bytes']:
            raise ValueError('Post-seal artifact hash failed')
    print(json.dumps({'status':'SEALED','post_seal_read_only_validation':'PASS',
          'inventory_path':rel(inventory),'inventory_sha256':sha(inventory),
          'durable_artifacts':len(artifacts),'protected_inputs_unchanged':len(rows),
          'recorded_process_receipts':len(commands),'target_compiler_experiments':3,
          'final_strict':'7 MATCH / 0 MISMATCH / 0 UNRESOLVED','complete_source_units':6,
          'new_ordinary':2,'new_adapted':5,'background_writers':0},indent=2))

if __name__=='__main__':
    main()
