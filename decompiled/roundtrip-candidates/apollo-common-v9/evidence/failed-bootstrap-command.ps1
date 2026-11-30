$ErrorActionPreference = 'Stop'
Get-Command python,python3,javac,java -ErrorAction SilentlyContinue | ForEach-Object { [pscustomobject]@{name=$_.Name; source=$_.Source} } | ConvertTo-Json
@'
import sys,json
from pathlib import Path
sys.path.insert(0,str(Path('decompiled/roundtrip-candidates/apollo-common-v9').resolve()))
from evidence import pin
for name in ['decompiled/roundtrip-candidates/cycle-v9-coordination/README.md','decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json']:
 print(json.dumps(pin(name,'mandatory coordination','late-first-read-pin')))
p='fabric-mod/docs/deobfuscation/roundtrip/ACCELERATION-RESEARCH.md'
print(json.dumps(pin(p,'research synthesis')))
print(Path(p).read_text())
r=json.loads(Path('decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json').read_text())
print('RESERVATION KEYS',list(r))
for k,v in r.items():
 if k != 'confirmed_entries': print(k,json.dumps(v,indent=2))
for p in [Path('D:/AGENTS.md'),Path('D:/projects/AGENTS.md')]:
 if p.is_file():
  print(json.dumps(pin(p,'ancestor instructions')));print(p.read_text())
'@ | python -
