"""Preserve the actual failed seal and explicitly qualified source reconstruction."""
from pathlib import Path
import datetime, hashlib, json
OWN=Path(__file__).resolve().parent
EV=OWN/'evidence'
source=(OWN/'finalize.py').read_text(encoding='utf-8')
def reverse(new,old):
    global source
    assert source.count(new)==1,(new[:80],source.count(new))
    source=source.replace(new,old)
reverse("        if current['sha256'] not in old:\n            changed.append(dict(current,recordedSha256=next(iter(old)),observedUtc=now(),\n                attribution='Unknown; this agent did not write this path.'))", "        if current['sha256'] not in old:changed.append(current)")
reverse("    assert next(r for r in unique if Path(r['resolvedPath'])==ROOT/'lunar-original.jar')['sha256']==ORIGINAL", "    assert not changed and not missing,(changed,missing)\n    assert next(r for r in unique if Path(r['resolvedPath'])==ROOT/'lunar-original.jar')['sha256']==ORIGINAL")
reverse("        noGitOperations=True,noPeerActiveTreesScanned=True,noSharedFilesWritten=True,\n        previousTerminalAttempt='The first terminal scan stopped on .gitignore drift before saving this report. Its exception and version are retained separately. This is a new endpoint observation, not a reconstruction of missing prior scan rows.',\n        driftQualification='Ignore-rule drift does not alter the explicit javac inputs or unchanged oracle. It remains a protection exception for coordinator review; no root file is repaired or attributed to another actor.')", "        noGitOperations=True,noPeerActiveTreesScanned=True,noSharedFilesWritten=True)")
reverse("    assert not missing and all(r['path']=='.gitignore' for r in changed), 'Critical protected input drift'\n",'')
reverse("    finish(protect())\n\ndef finish(protection):\n    # Recovery enters here without replaying completed archives, joins, or checks.\n    reservations=dict(confirmed=load(EV/'terminal-reservation-check.json')['confirmedBaseline'])\n    admissions=load(OWN/'accepted-classes.json')['accepted']\n    counts=load(EV/'native-invocation-index.json')['counts']", "    protection=protect()")
reverse("status='SEALED_COMPLETE_PASSING_SUBSET_WITH_PROTECTION_EXCEPTION'", "status='SEALED_COMPLETE_PASSING_SUBSET'")
reverse("        protectedUniqueResolvedPaths=protection['protectedUniqueResolvedPaths'],changedProtectedFiles=len(protection['changedProtectedFiles']),\n        protectionExceptions=protection['changedProtectedFiles'],", "        protectedUniqueResolvedPaths=protection['protectedUniqueResolvedPaths'],changedProtectedFiles=0,")
reverse("            '.gitignore changed between initial and terminal observations. This agent did not modify it; attribution is unknown. The first finalizer stopped with exit 1 and was resumed only at the unfinished protection/document/inventory phase.',\n",'')
new="""`protected-hashes.json` checks {protection['protectedUniqueResolvedPaths']} unique resolved protected inputs against recorded observations. **One protection exception is retained: `.gitignore` drifted from its recorded identity.** This agent did not write that path; attribution is unknown. The first finalizer stopped with exit 1 before saving the protection report. Its finalizer revision and exception are retained, and recovery resumes only the unfinished protection/document/inventory phase. The new endpoint check does not reconstruct missing old scan rows or replay completed compilation, transformation, archives or oracle work. All explicit source/compiler/oracle/dependency inputs remain unchanged; no conflicting aliases were found. Ignore-rule drift cannot change the explicitly enumerated static compiler inputs, but remains a coordinator-review qualification.

Observation counts and unique paths are separate. Mandatory coordination/ignore first reads, selected raw-source previews, the native-version audit preview, and sealed v8 reference-script late pins are explicitly qualified. Endpoint equality does not retroactively prove earlier pin timing. No active peer tree was scanned. Writes were confined to this new tree, the matching Fabric document and this scope's ignored build directory; no Git, delegation, downloads or target/native/render/client execution occurred."""
old="""`protected-hashes.json` verifies {protection['protectedUniqueResolvedPaths']} unique resolved protected inputs against recorded observations, with zero changes or conflicting aliases. Observation counts and unique paths are separate. Mandatory coordination/ignore first reads, selected raw-source previews, the native-version audit preview, and sealed v8 reference-script late pins are explicitly qualified. Endpoint equality does not retroactively prove earlier pin timing. No active peer tree was scanned. Writes were confined to this new tree, the matching Fabric document and this scope's ignored build directory; no Git, delegation, downloads or target/native/render/client execution occurred."""
reverse(new,old)
reverse("if __name__=='__main__':\n    if len(sys.argv)==2 and sys.argv[1]=='resume':\n        assert not (OWN/'inventory.json').exists() and not (OWN/'result.json').exists() and not DOC.exists()\n        assert (EV/'build-archive-inventory.json').is_file() and (OWN/'accepted-classes.json').is_file()\n        finish(protect())\n    else:main()", "if __name__=='__main__':main()")
lines=source.splitlines()
assert len(lines)==346 and lines[104]=='    assert not changed and not missing,(changed,missing)' and lines[256]=='    protection=protect()'
data=source.encode('utf-8');h=hashlib.sha256(data).hexdigest()
dest=EV/'finalizer-revisions'/(h+'.py');dest.parent.mkdir(exist_ok=True)
assert not dest.exists();dest.write_bytes(data)
failure=dict(label='finalizer-initial-protection-stop',exitCode=1,childExitKnown=True,
    recordedUtc=datetime.datetime.now(datetime.timezone.utc).isoformat(),actualExecutionTimestamps='not durably recorded; not reconstructed',
    executable='C:/Users/PC/AppData/Local/Python/pythoncore-3.14-64/python.exe',
    argv=['C:/Users/PC/AppData/Local/Python/pythoncore-3.14-64/python.exe','decompiled/roundtrip-candidates/hud-modules-v9/finalize.py'],
    observedException="AssertionError: ([{'path': '.gitignore', 'sha256': '4dbc0deabe1ce924f9936f9ee0cd576f13da9c1919910f12d2c43214cc7a661b', 'bytes': 1558}], [])",
    tracebackWitness=['finalize.py:346 main()', 'finalize.py:257 protection=protect()', 'finalize.py:105 assert not changed and not missing,(changed,missing)'],
    firstObservedDrift=dict(path='.gitignore',sha256='4dbc0deabe1ce924f9936f9ee0cd576f13da9c1919910f12d2c43214cc7a661b',bytes=1558,attribution='unknown'),
    reconstructedSource=dict(path=dest.relative_to(OWN).as_posix(),sha256=h,bytes=len(data),
        timingCategory='after-only reconstruction from exact session patch delta; no execution-time SHA pin',
        lineChecks='346 lines; traceback lines 105/257/346 agree. Source bytes reconstructed by reversing the only subsequent patch.'),
    completedPhasesNotReplayed=['source/compiler bridges','admission joins','accepted archive','native invocation index','full build archive and expanded readback','cache cleanup'],
    remainingPhases=['new terminal protected-input observation','result documents','inventory'],
    nativeJavaChildCountUnchanged=35,noRootFileRepaired=True,noGit=True)
out=EV/'finalization-failures.json';assert not out.exists();out.write_text(json.dumps(failure,indent=2)+'\n',encoding='utf-8')
print(json.dumps(dict(recordedFailure=failure['label'],reconstructedSourceSha256=h,exitCode=1)))
