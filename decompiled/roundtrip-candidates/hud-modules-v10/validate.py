"""Read-only endpoint checks, no compiler/transform/oracle replay."""
import recover as w
import json,zipfile
def main():
 rows=w.rows();target={c['entry'] for r in rows for c in r['closure']};deps=[w.OWN/'dependencies'/n for n in ['original-view-02.jar','external-view.jar','sentry-exact.jar']];seen={};counts=[]
 for dep in deps:
  with w.checked(dep) as z:
   names={n for n in z.namelist() if n.endswith('.class')};assert not target&names;assert not names&set(seen)
   for n in names:seen[n]=str(dep)
   counts.append(dict(container=w.rec(dep),classCount=len(names)))
 assert len(target)==1 and len(rows)==1
 with w.checked(w.ROOT/'lunar-original.jar') as z:
  for row in rows:
   actual={n for n in z.namelist() if n==row['owner']+'.class' or n.startswith(row['owner']+'$') and n.endswith('.class')};assert actual==target
   assert all(w.sha(z.read(c['entry']))==c['sha256'] for c in row['closure'])
 report=json.loads((w.EV/'trial-03-inverse.strict-full.json').read_text());assert report['selected']==report['matched']==1;assert report['mismatched']==report['unresolved']==report['original_missing']==0
 assert json.loads((w.EV/'commands/trial-03-compile.json').read_text())['exitCode']==0
 assert {r['entry'] for r in w.emitted(w.BUILD/'trial-03/raw')}==target=={r['entry'] for r in w.emitted(w.BUILD/'trial-03/inverse/classes')}
 assert len(list((w.EV/'commands').glob('*-compile.json')))==4 # helper plus three material target hypotheses
 s02=w.OWN/'sources-02'/(rows[0]['owner']+'.java');snapshot=w.EV/'trial-03/compiler-inputs'/(rows[0]['owner']+'.java');assert s02.read_bytes()==snapshot.read_bytes()
 failed=w.emitted(w.BUILD/'trial-02/raw');assert len(failed)==1
 identity=dict(stage='trial02 incidental output versus independently recompiled successful trial03',entries=[dict(entry=r['entry'],trial02Sha256=r['sha256'],trial03Sha256=w.sha((w.BUILD/'trial-03/raw'/r['entry']).read_bytes()),equal=r['sha256']==w.sha((w.BUILD/'trial-03/raw'/r['entry']).read_bytes())) for r in failed],qualification='Failed compiler emission is retained only; accepted payload comes from successful trial03 raw -> inverse.')
 w.save(w.EV/'final-validation.json',dict(status='PASS',completeOriginalClosure=sorted(target),completeEmission=True,selectedImplementationCountOnClasspath=0,duplicateClasspathOwners=0,orderedClasspath=counts,strictReport=w.rec(w.EV/'trial-03-inverse.strict-full.json'),actualCompilerInputSnapshotMatches=True,materialTargetHypotheses=3,optionalSubsetCompiles=0,namesAndFrameAdaptersNotNeeded=True,failedCompilerIncidentalOutput=identity,oracleSourceSha256=w.rec(w.TOOLS[1])['sha256'],originalJarSha256=w.rec(w.ROOT/'lunar-original.jar')['sha256']))
 print('PASS: complete independent source/owner closure, 1 strict MATCH, 0 duplicates/selected implementations; 3 material hypotheses, 0 optional subset.')
if __name__=='__main__':main()
