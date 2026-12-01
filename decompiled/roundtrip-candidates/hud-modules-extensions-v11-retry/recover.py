"""Retry continuation: one bounded concrete HUD owner, static compilation only."""
from pathlib import Path
import csv, datetime, difflib, hashlib, json, re, subprocess, sys, time, zipfile

ROOT = Path(__file__).resolve().parents[3]
OWN = Path(__file__).resolve().parent
EV = OWN / "evidence"
BUILD = ROOT / "fabric-mod/build/hud-modules-extensions-v11-retry"
J17 = Path("C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot")
J21 = Path("C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot")
JAVA, JAVAC, JAVAP = J21/"bin/java.exe", J17/"bin/javac.exe", J17/"bin/javap.exe"
RESERVATIONS = ROOT / "decompiled/roundtrip-candidates/cycle-v11-coordination/reserved-inputs.json"
RESERVATION_SHA = "546ffb162d46a0ebc34923ecadccbd43c76afbc7f8557c95ecb7492db69c98fc"
ORIGINAL = ROOT / "lunar-original.jar"
ORIGINAL_SHA = "6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441"
VERIFIER = ROOT / "fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java"
VERIFIER_SHA = "89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87"
POLICY = "resolved-class-structure-v1"
TD = ROOT / "fabric-mod/tools/deobfuscation"
TOOLS = [TD/(n + ".java") for n in ["CompilationNamespaceView", "RecoveredClassVerifier"]]
ASM = [ROOT / "decompiled/roundtrip-candidates/hud-editor-v5/dependencies"/n for n in
       ["asm-9.8.jar", "asm-commons-9.8.jar", "asm-tree-9.8.jar", "asm-analysis-9.8.jar"]]
CP = ";".join(map(str, [BUILD/"tools", *ASM]))
INVENTORY = ROOT / "fabric-mod/docs/generated/native-module-traces.csv"
RAW_ROOT = ROOT / "decompiled/render-complete/raw"
MODULE = "damage-tint"

def utc(): return datetime.datetime.now(datetime.timezone.utc).isoformat()
def hbytes(b): return hashlib.sha256(b).hexdigest()
def hfile(p): return hbytes(Path(p).read_bytes())
def rec(p):
    p = Path(p).resolve()
    return {"path": str(p), "sha256": hfile(p), "length": p.stat().st_size}
def save(path, value):
    path = Path(path); path.parent.mkdir(parents=True, exist_ok=True)
    if path.exists(): raise RuntimeError("Refusing overwrite: " + str(path))
    path.write_text(json.dumps(value, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")
def load(path): return json.loads(Path(path).read_text(encoding="utf-8-sig"))
def pin(path, role="static input", timing="before-use"):
    path = Path(path).resolve(); data = path.read_bytes()
    row = rec(path); row.update(role=role, timing=timing, observedUtc=utc())
    EV.mkdir(parents=True, exist_ok=True)
    with (EV/"pins.jsonl").open("a", encoding="utf-8") as f: f.write(json.dumps(row) + "\n")
    return data
def emitted(root):
    root = Path(root)
    return [{"entry":p.relative_to(root).as_posix(), **rec(p)} for p in sorted(root.rglob("*.class"))]
def checked_zip(path):
    z = zipfile.ZipFile(path); names = z.namelist(); classes = [n for n in names if n.endswith(".class")]
    assert len(names) == len(set(names)), "duplicate ZIP member"
    assert len(classes) == len({n.casefold() for n in classes}), "case-folding class collision"
    assert not any(n.startswith("META-INF/versions/") for n in classes), "multi-release class input"
    assert not any(n.startswith("/") or ".." in n.split("/") or "\\" in n for n in names), "unsafe archive entry"
    return z
def native(label, argv, role, inputs=(), allow=(0,)):
    out = EV/"commands"; out.mkdir(parents=True, exist_ok=True); stem = out/label
    if stem.with_suffix(".json").exists(): raise RuntimeError("No replay allowed: " + label)
    exe = Path(argv[0]); pin(exe, "executable", "before-invocation")
    for p in inputs: pin(p, "invocation input", "before-invocation")
    driver = Path(__file__).read_bytes(); snap = EV/"driver-revisions"/(hbytes(driver)+".py")
    snap.parent.mkdir(parents=True, exist_ok=True)
    if not snap.exists(): snap.write_bytes(driver)
    started = utc(); tick = time.perf_counter()
    proc = subprocess.run([str(a) for a in argv], cwd=ROOT, capture_output=True)
    (stem.with_suffix(".stdout.txt")).write_bytes(proc.stdout)
    (stem.with_suffix(".stderr.txt")).write_bytes(proc.stderr)
    save(stem.with_suffix(".json"), {"label":label,"role":role,"argv":[str(a) for a in argv],"cwd":str(ROOT),
        "startUtc":started,"finishUtc":utc(),"elapsedSeconds":time.perf_counter()-tick,"exitCode":proc.returncode,
        "driver":rec(snap),"stdoutSha256":hbytes(proc.stdout),"stderrSha256":hbytes(proc.stderr),"expandedArgfiles":[]})
    print(json.dumps({"label":label,"exitCode":proc.returncode}), flush=True)
    if proc.returncode not in allow: raise RuntimeError(f"{label}: exit {proc.returncode}")
    return proc
def rows(): return load(EV/"selection-active.json")["selected"]
def class_entries(value):
    if isinstance(value, dict):
        for v in value.values(): yield from class_entries(v)
    elif isinstance(value, list):
        for v in value: yield from class_entries(v)
    elif isinstance(value, str) and value.endswith(".class"):
        yield value
def owner_closure(names, owner):
    return sorted(n for n in names if n == owner+".class" or
                  (n.startswith(owner+"$") and n.endswith(".class")))
def reservation_audit():
    raw = pin(RESERVATIONS, "verified v11 reservation snapshot", "before-selection")
    assert hbytes(raw) == RESERVATION_SHA, "reservation snapshot SHA mismatch"
    d = json.loads(raw.decode("utf-8-sig"))
    assert d["schema"] == "cycle-v11-owner-reservations-v1"
    assert len(d["admitted_entries"]) == 622
    assert len(d["unadmitted_v10_proposal_entries"]) == 43 and d["proposal_only_count"] == 43
    assert len(d["reserved_source_owner_roots"]) == 517
    assert d["original_jar"]["sha256"] == ORIGINAL_SHA and d["original_jar"]["path"] == "lunar-original.jar"
    assert d["verifier"]["sha256"] == VERIFIER_SHA and d["verifier"]["path"].endswith("RecoveredClassVerifier.java")
    assert d["verifier"]["policy"] == POLICY
    assert hfile(ORIGINAL) == ORIGINAL_SHA and hfile(VERIFIER) == VERIFIER_SHA
    assert hfile(RESERVATIONS) == RESERVATION_SHA
    checks=[]
    for item in d["pinned_inputs"]:
        p=ROOT/item["path"]
        actual=rec(p)
        assert actual["sha256"] == item["sha256"] and actual["length"] == item["bytes"], "pinned coordination input drift: "+item["path"]
        checks.append({"path":item["path"],"sha256":actual["sha256"],"length":actual["length"],"verified":True})
    admitted={x["entry"] for x in d["admitted_entries"]}
    proposal={x["entry"] for x in d["unadmitted_v10_proposal_entries"]}
    roots=set(d["reserved_source_owner_roots"])
    assert len(admitted)==622 and len(proposal)==43 and len(roots)==517
    return d, admitted, proposal, roots, checks
def discover(d, admitted, proposal, roots):
    source_rows=list(csv.DictReader(INVENTORY.open(encoding="utf-8-sig", newline="")))
    prefix="com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/"
    outcomes=[]
    with checked_zip(ORIGINAL) as z:
        names={n for n in z.namelist() if n.endswith(".class")}
        for row in source_rows:
            src=row["source"]; owner=src[:-5] if src.endswith(".java") else ""
            if not owner.startswith(prefix): continue
            closure=owner_closure(names,owner)
            if not closure: continue
            clashes=[c for c in closure if c in admitted or c in proposal or
                     any(c==r+".class" or c.startswith(r+"$") for r in roots)]
            p=RAW_ROOT/src
            if clashes: status="RESERVED_IDENTITY_OR_ROOT"
            elif row["status"] != "UNIQUE_CANDIDATE": status="NOT_UNIQUE_CONCRETE_MODULE"
            elif not p.is_file(): status="SOURCE_MISSING"
            else: status="ELIGIBLE_CONCRETE_OWNER"
            entry={"module":row["moduleId"],"owner":owner,"source":src,"sourceExists":p.is_file(),
                   "sourceSha256":hfile(p) if p.is_file() else None,"sourceBytes":p.stat().st_size if p.is_file() else None,
                   "candidateStatus":row["status"],"closure":[{"entry":n,"sha256":hbytes(z.read(n)),"length":len(z.read(n))} for n in closure],
                   "reservedOverlap":clashes,"disposition":status}
            outcomes.append(entry)
    # Keep compact per-candidate provenance; no peer scope is opened.
    save(EV/"candidate-audit.json", {"sourceInventory":rec(INVENTORY),"originalJar":rec(ORIGINAL),
        "reservedRootCount":len(roots),"admittedEntryCount":len(admitted),"unadmittedProposalEntryCount":len(proposal),
        "moduleRowsConsidered":len(outcomes),"eligibleConcreteOwnerCount":sum(x["disposition"]=="ELIGIBLE_CONCRETE_OWNER" for x in outcomes),
        "candidates":outcomes})
    return outcomes
def bootstrap():
    assert not BUILD.exists() and not (EV/"commands").exists()
    BUILD.mkdir(parents=True)
    d,admitted,proposal,roots,checks=reservation_audit()
    outcomes=discover(d,admitted,proposal,roots)
    eligible=[x for x in outcomes if x["disposition"]=="ELIGIBLE_CONCRETE_OWNER"]
    # Continue the previously selected owner only after the new reservation snapshot has verified it.
    candidate=next((x for x in eligible if x["module"]==MODULE),None)
    if candidate is None:
        save(EV/"selection-active.json", {"selected":[],"reason":"The previously selected concrete owner is no longer eligible under the verified v11 reservations.","verifiedSnapshotSha256":RESERVATION_SHA})
        save(EV/"reservation-verification.json", {"snapshot":rec(RESERVATIONS),"expectedSha256":RESERVATION_SHA,
            "admitted":len(admitted),"unadmittedV10Proposals":len(proposal),"ownerRoots":len(roots),"pinnedInputsVerified":checks})
        return
    src=RAW_ROOT/candidate["source"]
    dest=OWN/"source-inputs"/candidate["source"];dest.parent.mkdir(parents=True,exist_ok=True);dest.write_bytes(src.read_bytes())
    selected={**candidate,"snapshot":rec(dest),"sourceReadTiming":"after-first-inventory-preview; preserved snapshot hash verified"}
    save(EV/"selection.json", {"selected":[selected],"reservationSnapshot":rec(RESERVATIONS),
        "verifiedBaseline":d["baseline"],"budget":{"materialHypotheses":3,"optionalSubset":1},
        "excluded":{"admitted":len(admitted),"unadmittedV10ProposalIdentities":len(proposal),"reservedOwnerRoots":len(roots)},
        "scope":"unique concrete HUD modules only; full owner closures; no v9/v10 accepted or failed retry promotion"})
    save(EV/"selection-active.json", {"selected":[selected],"supersedes":"selection.json by identical pinned selection"})
    save(EV/"reservation-verification.json", {"snapshot":rec(RESERVATIONS),"expectedSha256":RESERVATION_SHA,
        "admitted":len(admitted),"unadmittedV10Proposals":len(proposal),"ownerRoots":len(roots),"pinnedInputsVerified":checks})
    # Exact current tool and local toolchain identities are recorded before invoking them.
    for p in [ORIGINAL,VERIFIER,*TOOLS,*ASM,INVENTORY]: pin(p)
    for j in [J17,J21]:
        for part in ["bin/java.exe","bin/javac.exe","bin/javap.exe","lib/modules","lib/ct.sym","release"]: pin(j/part)
    pin(sys.executable,"Python interpreter","after-first-use environment evidence")
    assert hfile(ORIGINAL)==ORIGINAL_SHA and hfile(VERIFIER)==VERIFIER_SHA
    native("01-java-version",[JAVA,"-Xmx256m","-version"],"tool version")
    native("02-javac-version",[JAVAC,"-J-Xmx256m","-version"],"compiler version")
    native("03-helper-compile",[JAVAC,"-J-Xmx512m","--release","17","-proc:none","-implicit:none","-g:none","-encoding","UTF-8","-cp",";".join(map(str,ASM)),"-d",BUILD/"tools",*TOOLS],"unchanged namespace helper and current strict verifier compilation",[ *TOOLS,*ASM])
    row=rows()[0]
    native("04-original-owner-witness",[JAVAP,"-J-Xmx256m","-p","-c","-s","-v","-classpath",ORIGINAL,row["owner"].replace("/",".")],"complete original owner disassembly and metadata preflight",[ORIGINAL])
    witness=(EV/"commands/04-original-owner-witness.stdout.txt").read_bytes().decode("latin-1")
    annotation_lines=[i+1 for i,line in enumerate(witness.splitlines()) if re.match(r"\s*Runtime(?:Invisible|Visible)TypeAnnotations:",line)]
    save(EV/"preflight.json", {"closure":row["closure"],"unsupportedTypeAnnotationHeadingLines":annotation_lines,
        "witness":rec(EV/"commands/04-original-owner-witness.stdout.txt"),"status":"BLOCKED_UNSUPPORTED_METADATA" if annotation_lines else "PASS"})
    if annotation_lines: raise RuntimeError("Unsupported original metadata; stop before candidate compilation")
def prepare():
    row=rows()[0]; raw=Path(row["snapshot"]["path"]).read_text(encoding="utf-8-sig")
    with checked_zip(ORIGINAL) as z:
        owners={n[:-6] for n in z.namelist() if n.endswith(".class")}
        canonical={o.replace("/",".").replace("$","."):o for o in sorted(owners,key=lambda x:("$" in x,x))}
        refs={row["owner"]}
        for token in re.findall(r"com\.(?:[\w$]+\.)*[\w$]+",raw):
            t=token
            while "." in t:
                if t in canonical: refs.add(canonical[t]); break
                t=t.rsplit(".",1)[0]
        aliases=sorted({o for r in refs for o in owners if r.startswith(o+"/")})
        assert row["owner"] not in aliases
        mapping={o:f"recovery/hudmodules/extensions/v11retry/c{i}/{o.rsplit('/',1)[-1]}" for i,o in enumerate(aliases)}
        config={"schemaVersion":1,"originalJarSha256":ORIGINAL_SHA,
            "aliases":[{"original":o,"temporary":mapping[o],"originalClassSha256":hbytes(z.read(o+".class"))} for o in aliases],"visibility":[]}
        save(OWN/"namespace.json",config)
    def replace(m):
        whole=token=m[0]
        while "." in token:
            if token in canonical:
                o=canonical[token]
                return mapping[o].replace("/",".").replace("$",".")+whole[len(token):] if o in mapping else whole
            token=token.rsplit(".",1)[0]
        return whole
    out="\n".join(line if line.lstrip().startswith("package ") else re.sub(r"com\.(?:[\w$]+\.)*[\w$]+",replace,line) for line in raw.split("\n"))
    out=re.sub(r"\((?:Parent|B) ([\w$]+)\)",r"(\1)",out)
    dest=OWN/"sources-01"/(row["owner"]+".java");dest.parent.mkdir(parents=True,exist_ok=True);dest.write_text(out,encoding="utf-8")
    save(EV/"source-bridge-01.json", {"upstream":rec(Path(row["snapshot"]["path"])),"compilerInput":rec(dest),
        "diff":"".join(difflib.unified_diff(raw.splitlines(True),out.splitlines(True),fromfile="upstream",tofile="compiler-input")),
        "basis":"Only reversible compiler lookup aliases for genuine original class/package collisions and removal of CFR Parent placeholders. No body, flag, metadata, bridge, frame, or exception repair."})
    native("05-namespace-view",[JAVA,"-Xmx512m","-cp",CP,"CompilationNamespaceView","build-view","--config",OWN/"namespace.json","--input",ORIGINAL,"--output",BUILD/"namespace","--tool-source",TOOLS[0]],"genuine original lookup namespace view",[OWN/"namespace.json",ORIGINAL,TOOLS[0],*ASM])
    target={c["entry"] for c in row["closure"]}; jar=OWN/"dependencies/original-view.jar"; jar.parent.mkdir(parents=True,exist_ok=True); inv=[]
    with checked_zip(BUILD/"namespace/view.jar") as src,zipfile.ZipFile(jar,"x",compression=zipfile.ZIP_DEFLATED) as dst:
        for n in src.namelist():
            if n in target: continue
            b=src.read(n);dst.writestr(n,b);inv.append({"entry":n,"sha256":hbytes(b),"length":len(b)})
    with checked_zip(jar) as z:
        assert not target&set(z.namelist())
        assert all(hbytes(z.read(x["entry"]))==x["sha256"] for x in inv)
    save(EV/"dependency-view.json", {"originalNamespaceView":rec(BUILD/"namespace/view.jar"),"compilerJar":rec(jar),
        "entries":inv,"excludedSelectedImplementation":sorted(target),"readbackVerified":True,"runtimeClosureClaimed":False})
def strict(label, root):
    report=EV/(label+".strict-full.json"); inv=emitted(root)
    p=native(label+"-strict",[JAVA,"-Xmx512m","-cp",BUILD/"tools","RecoveredClassVerifier","--original",ORIGINAL,"--recompiled",root,"--output",report],
        "unchanged resolved-class-structure-v1",[ORIGINAL,VERIFIER,*[Path(x["path"]) for x in inv]],allow=(0,1))
    data=load(report)
    assert data.get("policy")==POLICY and {x["entry"] for x in inv}=={x["entry"] for x in data["results"]}
    print(label,{k:data.get(k) for k in ["selected","matched","mismatched","unresolved","original_missing"]},flush=True)
    return data
def trial():
    row=rows()[0]; out=BUILD/"trial-01"; assert not out.exists(); (out/"raw").mkdir(parents=True); (out/"empty-sourcepath").mkdir()
    source=OWN/"sources-01"/(row["owner"]+".java")
    compiler_snapshot=EV/"trial-01/compiler-input.java";compiler_snapshot.parent.mkdir(parents=True,exist_ok=True);compiler_snapshot.write_bytes(source.read_bytes())
    dep=OWN/"dependencies/original-view.jar"
    save(EV/"trial-01/hypothesis.json", {"module":MODULE,"selectedClosure":row["closure"],"compilerInput":rec(compiler_snapshot),
        "dependencies":[rec(dep)],"compiler":"Adoptium JDK 17; --release 17; bounded 512 MiB; no processing/implicit sources/debug; empty sourcepath"})
    p=native("trial-01-compile",[JAVAC,"-J-Xmx512m","--release","17","-proc:none","-implicit:none","-g:none","-encoding","UTF-8","-XDdeduplicateLambdas=false","-sourcepath",out/"empty-sourcepath","-cp",dep,"-d",out/"raw",source],
        "material complete-owner compiler hypothesis",[source,dep],allow=(0,1))
    inv=emitted(out/"raw")
    save(EV/"trial-01/emitted.json", {"compilerExit":p.returncode,"classes":inv,"completeSelectedOwnerClosure":{x["entry"] for x in inv}=={c["entry"] for c in row["closure"]}})
    if p.returncode!=0 or not inv: return
    assert {x["entry"] for x in inv}=={c["entry"] for c in row["closure"]},"Never filter or promote partial output"
    strict("trial-01-raw",out/"raw")
    native("trial-01-inverse",[JAVA,"-Xmx512m","-cp",CP,"CompilationNamespaceView","restore","--config",OWN/"namespace.json","--input",out/"raw","--output",out/"inverse","--tool-source",TOOLS[0]],
        "typed namespace inverse; candidate classes only",[OWN/"namespace.json",TOOLS[0],*ASM,*[Path(x["path"]) for x in inv]])
    strict("trial-01-inverse",out/"inverse/classes")
def seal():
    assert not (OWN/"inventory.json").exists()
    accepted=[]; report=EV/"trial-01-inverse.strict-full.json"
    if report.exists():
        d=load(report)
        if d.get("selected")==1 and d.get("matched")==1 and d.get("mismatched")==0 and d.get("unresolved")==0 and d.get("original_missing")==0:
            row=rows()[0];entry=row["closure"][0]["entry"];p=BUILD/"trial-01/inverse/classes"/entry;b=p.read_bytes()
            archive=OWN/"accepted/classes.jar";archive.parent.mkdir(parents=True,exist_ok=True)
            with zipfile.ZipFile(archive,"x",compression=zipfile.ZIP_DEFLATED) as z:z.writestr(entry,b)
            accepted=[{"module":MODULE,"entry":entry,"classification":"adapted","pipeline":"source-derived-adapted",
                "originalJarSha256":ORIGINAL_SHA,"originalClassSha256":row["closure"][0]["sha256"],"candidateSha256":hbytes(b),
                "completeSourceClosure":row["closure"],"compilerInput":rec(EV/"trial-01/compiler-input.java"),
                "strictReport":rec(report),"archive":"accepted/classes.jar","coordinatorAdmissionPending":True}]
    compile_receipt=EV/"commands/trial-01-compile.json"
    compile_error=EV/"commands/trial-01-compile.stderr.txt"
    diagnostic=(compile_error.read_bytes().decode("utf-8",errors="replace") if compile_error.exists() else "")
    bridge_blocker="abstract method RRHOIIORCCIIIOHRICCCOIRCCORIII() in RRHICHRIRRRCORIIIOICHIOIROCCRO"
    result={"scope":"hud-modules-extensions-v11-retry","selectedModules":[r["module"] for r in rows()],
        "newOrdinary":0,"newAdapted":len(accepted),"newClasses":len(accepted),"completeSourceUnits":len(accepted),
        "materialTargetCompilerHypotheses":1 if compile_receipt.exists() else 0,
        "optionalSubsetCompiles":0,"coordinatorAdmissionPending":True,
        "attemptOutcome":"COMPLETE_STRICT_MATCH" if accepted else "BLOCKED_NO_COMPLETE_EMISSION",
        "compilerExit":load(compile_receipt).get("exitCode") if compile_receipt.exists() else None,
        "emittedClasses":len(emitted(BUILD/"trial-01/raw")) if (BUILD/"trial-01/raw").exists() else 0,
        "strictVerifierRun":report.exists(),
        "blocker":None if accepted else {"kind":"genuine abstract bridge method not implemented by candidate source",
            "diagnosticExcerpt":bridge_blocker,"fullDiagnostic":rec(compile_error) if compile_error.exists() else None,
            "otherCompilerError":"Conflicting imported simple name CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.",
            "disposition":"Stopped after one complete-owner hypothesis. No bridge declaration, source implementation, stub, or other repair was introduced; no strict result is claimed."}}
    save(OWN/"accepted-classes.json", {"schema":"hud-modules-extensions-v11-retry-proposal-v1","classes":accepted,
        "newOrdinary":0,"newAdapted":len(accepted),"completeSourceUnits":len(accepted),"coordinatorAdmissionPending":True,
        "emptyReason":None if accepted else "No complete selected owner passed the unchanged strict verifier; unsupported or mismatching outcomes were not bypassed."})
    save(OWN/"result.json",result)
    if accepted:
        text="# HUD module extensions v11 retry\n\n**1 adapted class, 0 ordinary classes; 1 complete source unit.** The complete `damage-tint` owner closure passed the unchanged strict verifier after the recorded candidate-only namespace inverse. Coordinator admission is pending.\n"
    else:
        text="# HUD module extensions v11 retry\n\n**0 new classes; 0 complete accepted source units.** One complete-owner compiler hypothesis exited 1 and emitted no classes. The diagnostic reports an abstract bridge method that the source candidate does not implement, plus a conflicting imported simple name. The bridge outcome was not bypassed or repaired. The strict verifier was not run because the compiler produced no classes. Two material hypotheses and the optional subset slot were unused.\n"
    text += "\nThe reservation snapshot was verified by SHA-256 before source selection; its pinned ledgers and proposal manifests were rechecked. All 622 admitted identities, 43 unadmitted v10 proposal identities, and 517 owner roots (including nested entries) were excluded.\n\n"
    text += "The target was compiled locally with bounded JDK 17 javac and genuine original class declarations, excluding the selected implementation. Target code was not loaded or executed. A strict structural match is not source-text identity, runtime equivalence, full-client readiness, or dependency-runtime closure.\n"
    (OWN/"RESULT.md").write_text(text,encoding="utf-8")
    observations=[json.loads(x) for x in (EV/"pins.jsonl").read_text(encoding="utf-8-sig").splitlines() if x.strip()]
    save(OWN/"protected-hashes.json", {"uniquePaths":len({r["path"].casefold() for r in observations}),"observationCount":len(observations),
        "observations":observations,"qualifications":["Source inventory was previewed before the source snapshot was pinned.","Python interpreter is after-first-use environment evidence.","Current endpoint checks do not establish retrospective pin timing."]})
    files=[p for p in sorted(OWN.rglob("*")) if p.is_file() and p.name!="inventory.json"]
    inventory=[{"path":p.relative_to(ROOT).as_posix(),"sha256":hfile(p),"length":p.stat().st_size} for p in files]
    save(OWN/"inventory.json", {"schema":"hud-modules-extensions-v11-retry-terminal-inventory-v1","files":inventory,
        "excludesOnly":"self inventory.json","writesComplete":True})
    print(json.dumps({"result":result,"inventoryFiles":len(inventory),"inventorySha256":hfile(OWN/"inventory.json")},indent=2))
if __name__=="__main__":
    cmd=sys.argv[1]
    if cmd=="bootstrap": bootstrap()
    elif cmd=="prepare": prepare()
    elif cmd=="trial": trial()
    elif cmd=="seal": seal()
    else: raise ValueError(cmd)
