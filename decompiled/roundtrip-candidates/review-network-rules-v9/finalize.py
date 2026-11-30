"""Close only this review after recording its actual development failure; no historical job replay."""
import hashlib, json, pathlib
from datetime import datetime, timezone

HERE=pathlib.Path(__file__).resolve().parent
ROOT=HERE.parents[2]
def digest(b): return hashlib.sha256(b).hexdigest()
def load(p): return json.loads(p.read_bytes())
def save(p,d): p.write_text(json.dumps(d,indent=2,ensure_ascii=False)+'\n',encoding='utf-8')
def relative(p): return p.relative_to(ROOT).as_posix()

inventory=HERE/'inventory.json'
preliminary=inventory.read_bytes()
assert digest(preliminary)=='3e66f05be101b081fc2499b65ae06d046a1ac4bed60e965c9755667506d65079'
prior=json.loads(preliminary)
intentional={'RESULT.md','result.json'}
for row in prior['files']:
    p=ROOT/row['path']
    if p.name not in intentional:
        assert digest(p.read_bytes())==row['sha256'] and p.stat().st_size==row['bytes']
history=HERE/'evidence/preliminary-inventory.json'
assert not history.exists()
history.write_bytes(preliminary)
protection=load(HERE/'protected-hashes.json')
for row in protection['files']:
    with pathlib.Path(row['resolved_path']).open('rb') as stream:
        assert hashlib.file_digest(stream,'sha256').hexdigest()==row['sha256']
accepted=load(HERE/'accepted-classes.json')
assert len(accepted['classes'])==2 and accepted['new_ordinary']==accepted['new_adapted']==1
assert len(accepted['complete_source_units'])==2 and accepted['baseline']==598
for c in accepted['classes']:
    assert digest((ROOT/c['source_unit']).read_bytes())==c['source_sha256']
    assert digest((ROOT/c['compiler_source']).read_bytes())==c['compiler_source_sha256']
    assert c['strict_report']['status']=='MATCH'
    for field in ['original_archive','raw_archive','class_archive','strict_report','raw_strict_report','compiler']:
        reference=c[field]
        with (ROOT/reference['path']).open('rb') as stream:
            assert hashlib.file_digest(stream,'sha256').hexdigest()==reference['sha256']
files=[]
for p in sorted(HERE.rglob('*')):
    if p.is_file() and p!=inventory:
        files.append(dict(path=relative(p),sha256=digest(p.read_bytes()),bytes=p.stat().st_size))
save(inventory,dict(schema='independent-review-terminal-inventory-v1',sealed_at_utc=datetime.now(timezone.utc).isoformat(),excludes_only=relative(inventory),artifact_count=len(files),files=files,new_ordinary=1,new_adapted=1,complete_source_units=2,background_writes=False,previous_inventory=dict(path=relative(history),sha256=digest(preliminary)),finalization='Recorded review-only corrected failure; original acceptance and seven independent check groups unchanged; protected review inputs rehashed again. This is the terminal owned write.'))
# Read-only final self-check after terminal write.
sealed=load(inventory)
assert {row['path'] for row in sealed['files']}=={relative(p) for p in HERE.rglob('*') if p.is_file() and p!=inventory}
for row in sealed['files']:
    p=ROOT/row['path']; assert digest(p.read_bytes())==row['sha256'] and p.stat().st_size==row['bytes']
print(json.dumps(dict(status='SEALED_AND_READBACK_VERIFIED',ordinary=1,adapted=1,source_units=2,inventory_sha256=digest(inventory.read_bytes()),artifacts=len(files),checks=7,historical_jobs_replayed=0)))
