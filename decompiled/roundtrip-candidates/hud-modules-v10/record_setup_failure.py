from pathlib import Path
import json,hashlib
p=Path(__file__).parent
b=(p/'recover.py').read_bytes()
dest=p/'evidence/driver-revisions'/(hashlib.sha256(b).hexdigest()+'.py')
dest.parent.mkdir(parents=True,exist_ok=True);dest.write_bytes(b)
(p/'evidence/setup-failure-01.json').write_text(json.dumps(dict(exitCode=1,phase='bootstrap reservation input discovery',nativeInvocations=0,reason='FileNotFoundError: client-values-v9/accepted-classes.json does not exist; sealed proposal uses accepted-entries.json. network-rules-v9 also uses accepted-entries.json; render-resource-v9 uses ledger.json.',revision=str(dest),timing='Actual full traceback retained in session tool response; this is a contemporaneous failure description, not a fabricated native receipt.',recovery='Resume bootstrap before first native invocation using actual sealed proposal filenames; no compiler/transform/oracle measurement replay.'),indent=2)+'\n')
