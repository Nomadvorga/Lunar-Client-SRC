"""Copy exact already-produced harness wrapper output, never rerun measurements."""
import recover as w
from pathlib import Path
base=Path('C:/Users/PC/.local/share/opencode/shell/03e088bbd2f256ae5e7bf8d254718f8c22bfaede')
rows=[('sh_22b948f09001f6qvMdBWObxhXS',1,'bootstrap initial filename discovery'),('sh_22b9677b70013uJcpsZf3BnoQX',1,'bootstrap resumes before native measurements; unsupported Fog metadata stop'),('sh_22b9914d2001ALjz5NQt6Tr5fa',0,'setup'),('sh_22b9a41cf001kxBtlhwhjC92I8',0,'trial01 driver; target child exits 1'),('sh_22b9c9cca001KIzZYp645g8GgZ',0,'prepare02'),('sh_22b9e1c840010VQSwvjjIO3yvF',0,'trial02 driver; target child exits 1'),('sh_22b9ed6b9001ERWu7oHsAq6697',0,'trial03 driver success')]
receipts=[]
for ident,exitcode,role in rows:
 p=base/(ident+'.out');data=p.read_bytes();dest=w.EV/'orchestration'/(ident+'.stdout-stderr.txt');dest.parent.mkdir(exist_ok=True);dest.write_bytes(data)
 receipts.append(dict(harnessShellId=ident,actualWrapperExitCode=exitcode,role=role,output=w.rec(dest),sourcePath=str(p),timing='Copied existing complete harness output after completion; times not reconstructed. Wrapper exit from actual harness completion event.',notANewNativeMeasurement=True))
w.save(w.EV/'orchestration-receipts.json',receipts)
print('Preserved seven completed wrapper outputs and actual exit codes; no measurement replay.')
