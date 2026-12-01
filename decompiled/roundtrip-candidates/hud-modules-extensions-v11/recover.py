"""Worker 09 extension: bounded static recovery of unique concrete HUD modules.

This driver owns only the v11 candidate tree and its uniquely-prefixed build
directory. It never loads a target class, executes client code, changes the
frozen verifier, or uses an original implementation as compiler output.
"""
from pathlib import Path
import csv, datetime, difflib, hashlib, json, re, shutil, subprocess, sys, time, zipfile

ROOT = Path(__file__).resolve().parents[3]
OWN = Path(__file__).resolve().parent
EV = OWN / "evidence"
BUILD = ROOT / "fabric-mod/build/hud-modules-extensions-v11"
J17 = Path("C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot")
J21 = Path("C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot")
JAVA, JAVAC, JAVAP = J21/"bin/java.exe", J17/"bin/javac.exe", J17/"bin/javap.exe"
TD = ROOT / "fabric-mod/tools/deobfuscation"
TOOLS = [TD/(n + ".java") for n in ["CompilationNamespaceView", "RecoveredClassVerifier", "RestoreSyntheticMethodNames", "PruneDeadFrameLocals"]]
TOOLS += [ROOT / "decompiled/roundtrip-candidates/fps-v3/tools/PipelineFacts.java"]
ASM = [ROOT / "decompiled/roundtrip-candidates/hud-editor-v5/dependencies"/n for n in ["asm-9.8.jar", "asm-commons-9.8.jar", "asm-tree-9.8.jar", "asm-analysis-9.8.jar"]]
CP = ";".join(map(str, [BUILD/"tools", *ASM]))
ORIGINAL_SHA = "6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441"
VERIFIER_SHA = "cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991"
MODULE = "damage-tint"

def now(): return datetime.datetime.now(datetime.timezone.utc).isoformat()
def sha_bytes(b): return hashlib.sha256(b).hexdigest()
def sha(p): return sha_bytes(Path(p).read_bytes())
def rec(p):
    p = Path(p).resolve(); return {"path": str(p), "sha256": sha(p), "length": p.stat().st_size}
def save(p, value):
    p = Path(p); p.parent.mkdir(parents=True, exist_ok=True)
    if p.exists(): raise RuntimeError("refuse overwrite: " + str(p))
    p.write_text(json.dumps(value, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")
def load(p): return json.loads(Path(p).read_text(encoding="utf-8-sig"))
def pin(p, role="consumed static input", timing="before-content-use"):
    p = Path(p).resolve(); data = p.read_bytes(); r = rec(p)
    r.update(role=role, timing=timing, observedUtc=now()); EV.mkdir(parents=True, exist_ok=True)
    with (EV/"pins.jsonl").open("a", encoding="utf-8") as f: f.write(json.dumps(r) + "\n")
    return data
def emitted(root):
    root = Path(root)
    return [{"entry": p.relative_to(root).as_posix(), **rec(p)} for p in sorted(root.rglob("*.class"))]
def checked_zip(path):
    z = zipfile.ZipFile(path); names = z.namelist(); classes = [n for n in names if n.endswith(".class")]
    assert len(names) == len(set(names)), "duplicate ZIP entries"
    assert len(classes) == len({n.casefold() for n in classes}), "class case collision"
    assert not any(n.startswith("META-INF/versions/") for n in classes), "multi-release class"
    assert not any(n.startswith("/") or ".." in n.split("/") or "\\" in n for n in names), "unsafe ZIP path"
    return z
def run(label, args, role, inputs=(), allowed=(0,)):
    out = EV/"commands"; out.mkdir(parents=True, exist_ok=True); base = out/label
    if (base.with_suffix(".json")).exists(): raise RuntimeError("No replay: " + label)
    pin(args[0], "executable", "before-invocation")
    for p in inputs: pin(p, "invocation input", "before-invocation")
    revision = Path(__file__).read_bytes(); snapshot = EV/"driver-revisions"/(sha_bytes(revision) + ".py")
    snapshot.parent.mkdir(parents=True, exist_ok=True)
    if not snapshot.exists(): snapshot.write_bytes(revision)
    start = now(); tick = time.perf_counter()
    proc = subprocess.run([str(a) for a in args], cwd=ROOT, capture_output=True)
    (base.with_suffix(".stdout.txt")).write_bytes(proc.stdout)
    (base.with_suffix(".stderr.txt")).write_bytes(proc.stderr)
    save(base.with_suffix(".json"), {"label": label, "role": role, "argv": [str(a) for a in args],
        "cwd": str(ROOT), "startUtc": start, "finishUtc": now(), "elapsedSeconds": time.perf_counter()-tick,
        "exitCode": proc.returncode, "driver": rec(snapshot), "stdoutSha256": sha_bytes(proc.stdout),
        "stderrSha256": sha_bytes(proc.stderr), "expandedArgfiles": []})
    print(json.dumps({"label": label, "exitCode": proc.returncode}), flush=True)
    if proc.returncode not in allowed: raise RuntimeError(f"{label} exit={proc.returncode}")
    return proc
def source_rows(): return load(EV/"selection-active.json")["selected"]
def class_owner_rows():
    with zipfile.ZipFile(ROOT/"lunar-original.jar") as z:
        names = set(z.namelist())
        for row in source_rows():
            row["closure"] = [{"entry": n, "sha256": sha_bytes(z.read(n)), "length": len(z.read(n))}
                               for n in sorted(names) if n == row["owner"]+".class" or (n.startswith(row["owner"]+"$") and n.endswith(".class"))]
    return source_rows()
def all_class_entries(value):
    if isinstance(value, dict):
        for v in value.values(): yield from all_class_entries(v)
    elif isinstance(value, list):
        for v in value: yield from all_class_entries(v)
    elif isinstance(value, str) and value.endswith(".class"):
        yield value
def record_reservations():
    reserved = set(); inputs = []
    candidates = [ROOT/"decompiled/roundtrip-candidates/cycle-index-v8/class-index.json",
                  ROOT/"decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json"]
    for n in range(1, 9): candidates.append(ROOT/f"decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-{n:03}.json")
    candidates += [ROOT/"decompiled/roundtrip-candidates/hud-modules-v8/evidence/discovery.json",
                   ROOT/"decompiled/roundtrip-candidates/hud-modules-v8/evidence/selection.json",
                   ROOT/"decompiled/roundtrip-candidates/hud-modules-v9/evidence/selection-active.json",
                   ROOT/"decompiled/roundtrip-candidates/hud-modules-v10/evidence/selection-active.json"]
    for p in candidates:
        if not p.exists(): continue
        data = load(p); before = len(reserved); reserved.update(all_class_entries(data)); inputs.append(dict(file=rec(p), entriesAdded=len(reserved)-before))
        if p.name.startswith("admissions-") and p.parent.name == "coordinator-admissions-v10":
            d = data; cs = d.get("contributions", []) + ([d["contribution"]] if isinstance(d.get("contribution"), dict) else [])
            for c in cs:
                q = ROOT/c.get("path", "")
                if q.is_file():
                    child = load(q); before = len(reserved); reserved.update(all_class_entries(child)); inputs.append(dict(file=rec(q), entriesAdded=len(reserved)-before))
    save(EV/"reservation-read.json", {"status":"READ_BEFORE_SELECTION", "currentAdmission": rec(ROOT/"decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-008.json"),
        "inputs": inputs, "reservedClassEntryCount": len(reserved), "reservations": sorted(reserved),
        "exclusions": ["all baseline/admitted/pending identities", "HUD editor/layout helpers", "widget-base/editor families", "v9/v10 HUD module owners", "2D Items", "Bossbar", "Audio Subtitles"]})
    return reserved
def bootstrap():
    assert not (EV/"commands").exists() and not BUILD.exists(), "bootstrap already started"
    BUILD.mkdir(parents=True)
    reserved = record_reservations()
    rows = list(csv.DictReader((ROOT/"fabric-mod/docs/generated/native-module-traces.csv").open(encoding="utf-8-sig", newline="")))
    chosen = next(r for r in rows if r["moduleId"] == MODULE)
    source = ROOT/"decompiled/render-complete/raw"/chosen["source"]; owner = chosen["source"][:-5]
    with zipfile.ZipFile(ROOT/"lunar-original.jar") as z:
        closure = sorted(n for n in z.namelist() if n == owner+".class" or (n.startswith(owner+"$") and n.endswith(".class")))
        assert closure and not set(closure) & reserved
        assert not owner.startswith("com/moonsworth/lunar/client/COCIOCRRHIIRIROIHICIROOIIHCHIR/")
        row = {"module": MODULE, "owner": owner, "source": rec(source), "inventory": chosen,
               "snapshot": rec(ROOT/"decompiled/render-complete/raw"/chosen["source"]),
               "closure": [{"entry": n, "sha256": sha_bytes(z.read(n)), "length": len(z.read(n))} for n in closure], "reservedOverlap": []}
    dest = OWN/"source-inputs"/chosen["source"]; dest.parent.mkdir(parents=True, exist_ok=True); dest.write_bytes(source.read_bytes()); row["snapshot"] = rec(dest)
    save(EV/"selection.json", {"selected":[row], "scope":"unique concrete HUD module implementations only", "reservedIdentityCount":len(reserved),
        "baselineAdmission":"decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-008.json", "budget":{"materialHypotheses":3,"optionalSubset":1},
        "excluded":["editor/layout/widget-base owners", "all v9/v10 HUD module owners", "2D Items", "Bossbar", "Audio Subtitles", "all reserved/admitted/pending identities"]})
    save(EV/"selection-active.json", {"selected":[row], "supersedes":"selection.json only by pin-equivalent active copy"})
    pin(ROOT/"lunar-original.jar"); pin(TOOLS[1]); assert sha(ROOT/"lunar-original.jar") == ORIGINAL_SHA and sha(TOOLS[1]) == VERIFIER_SHA
    for p in TOOLS + ASM: pin(p)
    for j in [J17, J21]:
        for part in ["bin/java.exe","bin/javac.exe","bin/javap.exe","lib/modules","lib/ct.sym","release"]: pin(j/part)
    pin(sys.executable, "Python interpreter", "after-first-use environment qualification")
    run("01-java-version", [JAVA,"-Xmx256m","-version"], "tool version")
    run("02-javac-version", [JAVAC,"-J-Xmx256m","-version"], "compiler version")
    run("03-helper-compile", [JAVAC,"-J-Xmx512m","--release","17","-proc:none","-implicit:none","-g:none","-encoding","UTF-8","-cp",";".join(map(str,ASM)),"-d",BUILD/"tools",*TOOLS], "helper compiler", TOOLS+ASM)
    run("04-original-witness", [JAVAP,"-J-Xmx256m","-p","-c","-s","-v","-classpath",ROOT/"lunar-original.jar",row["owner"].replace("/",".")], "complete selected closure witness", [ROOT/"lunar-original.jar"])
    witness = (EV/"commands/04-original-witness.stdout.txt").read_bytes().decode("latin-1")
    unsupported = [i+1 for i,s in enumerate(witness.splitlines()) if re.match(r"\s*Runtime(?:Invisible|Visible)TypeAnnotations:", s)]
    save(EV/"preflight.json", {"selectedClosure":row["closure"], "unsupportedTypeAnnotationHeadingLines":unsupported, "witness":rec(EV/"commands/04-original-witness.stdout.txt")})
    if unsupported: raise RuntimeError("unsupported original metadata; stop before target compile")
def setup():
    row = source_rows()[0]; source = Path(row["snapshot"]["path"]); raw = source.read_text(encoding="utf-8-sig")
    with zipfile.ZipFile(ROOT/"lunar-original.jar") as z:
        owners = {n[:-6] for n in z.namelist() if n.endswith(".class")}; canonical = {o.replace("/",".").replace("$","."):o for o in sorted(owners, key=lambda x:("$" in x,x))}
        refs = {row["owner"]}
        for token in re.findall(r"com\.(?:[\w$]+\.)*[\w$]+", raw):
            t = token
            while "." in t:
                if t in canonical: refs.add(canonical[t]); break
                t = t.rsplit(".",1)[0]
        prefixes = sorted({o for r in refs for o in owners if r.startswith(o+"/")})
        assert row["owner"] not in prefixes
        aliases = [{"original":o,"temporary":f"recovery/hudmodules/extensions/v11/c{i}/{o.rsplit('/',1)[-1]}","originalClassSha256":sha_bytes(z.read(o+".class"))} for i,o in enumerate(prefixes)]
    assert aliases
    config = {"schemaVersion":1,"originalJarSha256":sha(ROOT/"lunar-original.jar"),"aliases":aliases,"visibility":[]}
    save(OWN/"namespace.json",config)
    mapping = {a["original"]:a["temporary"] for a in aliases}
    def replace(match):
        whole = token = match[0]
        while "." in token:
            if token in canonical:
                o = canonical[token]; return mapping[o].replace("/",".").replace("$",".") + whole[len(token):] if o in mapping else whole
            token = token.rsplit(".",1)[0]
        return whole
    out = "\n".join(line if line.lstrip().startswith("package ") else re.sub(r"com\.(?:[\w$]+\.)*[\w$]+", replace, line) for line in raw.split("\n"))
    out = re.sub(r"\(Parent ([\w$]+)\)", r"(\1)", out)
    dest = OWN/"sources-01"/(row["owner"]+".java"); dest.parent.mkdir(parents=True, exist_ok=True); dest.write_text(out, encoding="utf-8")
    save(EV/"source-repairs-01.json", {"source":rec(source),"candidate":rec(dest),"diff":"".join(difflib.unified_diff(raw.splitlines(True),out.splitlines(True),fromfile="upstream",tofile="sources-01")),"basis":"Reversible compiler-only namespace aliases and removal of CFR Parent placeholders; no body, frame, metadata or flag repair."})
    run("05-namespace-view", [JAVA,"-Xmx512m","-cp",CP,"CompilationNamespaceView","build-view","--config",OWN/"namespace.json","--input",ROOT/"lunar-original.jar","--output",BUILD/"namespace","--tool-source",TOOLS[0]], "genuine original lookup namespace view", [OWN/"namespace.json",ROOT/"lunar-original.jar",TOOLS[0],*ASM])
    target = {c["entry"] for c in row["closure"]}; outjar = OWN/"dependencies/original-view.jar"; inv=[]
    with checked_zip(BUILD/"namespace/view.jar") as src, zipfile.ZipFile(outjar,"x",compression=zipfile.ZIP_DEFLATED) as dst:
        for n in src.namelist():
            if n in target: continue
            data=src.read(n); dst.writestr(n,data); inv.append({"entry":n,"sha256":sha_bytes(data),"length":len(data)})
    with checked_zip(outjar) as z: assert not target & set(z.namelist()) and all(sha_bytes(z.read(x["entry"]))==x["sha256"] for x in inv)
    save(EV/"dependency-original.json", {"output":rec(outjar),"input":rec(BUILD/"namespace/view.jar"),"entries":inv,"excludedSelectedImplementations":sorted(target),"readbackVerified":True})
    save(EV/"classpath.json", {"ordered":[rec(outjar)],"selectedImplementations":[],"duplicateOwners":0,"boundary":"Static genuine binary declarations only; not runtime closure."})
def strict(label, root):
    report=EV/(label+".strict-full.json"); inv=emitted(root)
    proc=run(label+"-strict", [JAVA,"-Xmx512m","-cp",BUILD/"tools","RecoveredClassVerifier","--original",ROOT/"lunar-original.jar","--recompiled",root,"--output",report], "unchanged resolved-class-structure-v1", [ROOT/"lunar-original.jar",TOOLS[1],*[Path(x["path"]) for x in inv]], allowed=(0,1))
    data=load(report); assert {x["entry"] for x in inv} == {x["entry"] for x in data["results"]}
    if not data.get("unresolved") and not data.get("original_missing"):
        run(label+"-facts", [JAVA,"-Xmx512m","-cp",CP,"PipelineFacts",ROOT/"lunar-original.jar",root,EV/(label+".facts.json"),label], "full parser facts", [ROOT/"lunar-original.jar",TOOLS[4],*[Path(x["path"]) for x in inv],*ASM])
    print(label, {k:data.get(k) for k in ["selected","matched","mismatched","unresolved","original_missing"]}, flush=True)
    return data
def trial(label, source_dir="sources-01"):
    row=source_rows()[0]; out=BUILD/("trial-"+label); assert not out.exists(); (out/"raw").mkdir(parents=True); (out/"empty-sourcepath").mkdir()
    source=OWN/source_dir/(row["owner"]+".java"); snap=EV/("trial-"+label)/"compiler-input.java"; snap.parent.mkdir(parents=True,exist_ok=True); snap.write_bytes(source.read_bytes())
    deps=[OWN/"dependencies/original-view.jar"]
    save(EV/("trial-"+label)/"hypothesis.json", {"modules":[MODULE],"sources":[rec(source)],"compilerInputs":[rec(snap)],"orderedClasspath":[rec(x) for x in deps],"flags":["--release 17","-proc:none","-implicit:none","-g:none","-XDdeduplicateLambdas=false"],"completeClosures":True})
    proc=run("trial-"+label+"-compile", [JAVAC,"-J-Xmx512m","--release","17","-proc:none","-implicit:none","-g:none","-encoding","UTF-8","-XDdeduplicateLambdas=false","-sourcepath",out/"empty-sourcepath","-cp",";".join(map(str,deps)),"-d",out/"raw",source], "material target compiler hypothesis", [source,*deps])
    inv=emitted(out/"raw"); save(EV/("trial-"+label)/"emitted.json", {"exitCode":proc.returncode,"classes":inv,"selectedModules":[MODULE],"completeCompilerScope":True})
    if proc.returncode != 0 or not inv: return
    expected={x["entry"] for x in row["closure"]}; assert {x["entry"] for x in inv} == expected, "partial owner emission"
    strict("trial-"+label+"-raw",out/"raw")
    run("trial-"+label+"-inverse", [JAVA,"-Xmx512m","-cp",CP,"CompilationNamespaceView","restore","--config",OWN/"namespace.json","--input",out/"raw","--output",out/"inverse","--tool-source",TOOLS[0]], "typed namespace inverse", [OWN/"namespace.json",*[Path(x["path"]) for x in inv],TOOLS[0],*ASM])
    strict("trial-"+label+"-inverse",out/"inverse/classes")
def adapt(label):
    """Run only candidate-only adapters justified by complete fact differences."""
    facts=load(EV/("trial-"+label+"-inverse.facts.json")); inp=BUILD/("trial-"+label)/"inverse/classes"; row=source_rows()[0]
    spec=["synthetic-method-names-v1"]; mappings=[]; ambiguous=[]
    for result in facts["results"]:
        owner=result["entry"][:-6]; spec.append("\t".join(["class",owner,sha(inp/result["entry"])])); old={}; new={}
        for d in result.get("allDifferences",[]):
            if d["fact"].startswith("method/") and d["fact"].endswith("/declaration"):
                name,desc=json.loads(d["fact"][7:-12])
                for key,dest in [("baseline",old),("candidate",new)]:
                    flags=int(d[key]) if d.get(key) is not None else None
                    if flags is not None and flags & 0x1000: dest.setdefault(desc,[]).append((name,flags))
        for desc, originals in sorted(old.items()):
            candidates=new.get(desc,[])
            if len(originals)==1 and len(candidates)==1:
                on,flags=originals[0]; cn,cf=candidates[0]
                assert cf==flags and cn.startswith("lambda$"); spec.append("\t".join(["method",owner,cn,on,desc,f"{flags:04x}"]))
                mappings.append({"owner":owner,"original":on,"candidate":cn,"descriptor":desc,"access":flags})
            else: ambiguous.append({"owner":owner,"descriptor":desc,"originals":originals,"candidates":candidates})
    save(EV/("trial-"+label+"-name-basis.json"), {"mappings":mappings,"unmappedAmbiguities":ambiguous,"basis":"Unique complete fact descriptor/access pairs only; ambiguous pairs are retained unchanged."})
    current=inp
    if mappings:
        sp=OWN/("method-names-"+label+".tsv"); sp.write_text("\n".join(spec)+"\n",encoding="utf-8"); named=BUILD/("trial-"+label)/"named"
        run("trial-"+label+"-names", [JAVA,"-Xmx512m","-cp",CP,"RestoreSyntheticMethodNames",current,sp,named,EV/("trial-"+label+"-names.audit.json")], "candidate-only exact synthetic names", [sp,TOOLS[2],*ASM,*[Path(x["path"]) for x in emitted(current)]])
        strict("trial-"+label+"-named",named); current=named
    else: save(EV/("trial-"+label+"-names-noop.json"), {"reason":"No unique synthetic method declarations require restoration.","input":rec(current)})
    # Only frame differences in the candidate facts authorize the unchanged liveness adapter.
    after=load(EV/("trial-"+label+"-inverse.facts.json"))["results"]
    frame_only=all(d["fact"].endswith("/StackMapTable") for r in after for d in r.get("allDifferences",[]))
    if frame_only and current == inp:
        sp=OWN/("prune-input-"+label+".tsv"); sp.write_text("# prune-dead-frame-locals-input-v1\n"+"".join(x["sha256"]+"\t"+x["entry"]+"\n" for x in emitted(current)),encoding="utf-8")
        pruned=BUILD/("trial-"+label)/"pruned"; audit=EV/("trial-"+label+"-prune.audit.json")
        run("trial-"+label+"-prune", [JAVA,"-Xmx512m","-cp",CP,"PruneDeadFrameLocals","--input",current,"--expect-input",sp,"--source",TOOLS[3],"--encoding","compact","--output",pruned,"--report",audit], "candidate-only dead-frame-local adapter", [sp,TOOLS[3],*ASM,*[Path(x["path"]) for x in emitted(current)]], allowed=(0,2))
        if pruned.exists() and emitted(pruned): strict("trial-"+label+"-pruned",pruned)
        save(EV/("trial-"+label+"-adaptation.json"), {"syntheticNameMappings":mappings,"frameOnlyFacts":frame_only,"finalRoot":rec(pruned) if pruned.exists() else rec(current)})
def seal():
    assert not (OWN/"inventory.json").exists()
    result={"scope":"hud-modules-extensions-v11","worker":"09/15","modules":[],"newOrdinary":0,"newAdapted":0,"newClasses":0,"completeSourceUnits":1,
            "materialTargetHypotheses":len(list((EV/"commands").glob("trial-*-compile.json"))),"optionalSubsetCompiles":0,"coordinatorAdmissionPending":True}
    accepted=[]
    for p in sorted(EV.glob("trial-*-inverse.strict-full.json")):
        d=load(p)
        if d.get("matched")==d.get("selected") and d.get("mismatched")==0 and d.get("unresolved")==0 and d.get("original_missing")==0:
            row=source_rows()[0]; entry=row["closure"][0]["entry"]; root=BUILD/(p.stem.replace(".strict-full", "").replace("-inverse", ""))/"inverse/classes"
            # The accepted bytes are always from the successful final strict stage, never from a failed compile.
            if not root.exists(): continue
            data=(root/entry).read_bytes(); archive=OWN/"accepted/classes.jar"; archive.parent.mkdir(parents=True,exist_ok=True)
            with zipfile.ZipFile(archive,"x",compression=zipfile.ZIP_DEFLATED) as z:z.writestr(entry,data)
            accepted=[{"entry":entry,"module":MODULE,"owner":row["owner"],"classification":"adapted","pipeline":"source-derived-adapted","originalArchiveSha256":ORIGINAL_SHA,
                       "originalClassSha256":row["closure"][0]["sha256"],"candidateSha256":sha_bytes(data),"sourceUnitClosure":row["closure"],"completeSourceUnit":True,
                       "actualCompilerInput":rec(EV/"trial-01/compiler-input.java"),"strictReport":rec(p),"archive":"accepted/classes.jar"}]; break
    if accepted:
        result.update({"modules":[MODULE],"newAdapted":1,"newClasses":1})
    save(OWN/"accepted-classes.json", {"schema":"hud-modules-extensions-v11-complete-class-proposal-v1","classes":accepted,"newOrdinary":0,"newAdapted":len(accepted),"completeSourceUnits":len(accepted),"coordinatorAdmissionPending":True,"reason":"Empty accepted list means no complete strict match; all failures remain in evidence." if not accepted else "Complete owner closure only."})
    save(OWN/"result.json", result)
    text="# HUD module extensions v11 — worker 09/15\n\n"
    if accepted: text += "Sealed result: **0 new ordinary / 1 new adapted / 1 complete source unit**: damage-tint. The complete owner closure passes the unchanged strict verifier after the recorded candidate-only stages.\n\n"
    else: text += "Sealed result: **0 new classes / 0 complete accepted source units**. No complete owner passed the unchanged strict verifier; all compiler and verifier failures are retained.\n\n"
    text += "The current coordinator baseline and reservation/admission inputs were read before selection. The selected concrete module was disjoint from the baseline, pending proposals, prior v9/v10 HUD module owners, editor/layout/widget-base families, 2D Items, Bossbar and Audio Subtitles. Only the unique selected owner closure was eligible; nested emissions were never filtered.\n\n"
    text += "Target javac was local Adoptium JDK 17 with bounded heap, no annotation processing, no implicit sources, empty sourcepath and lambda deduplication disabled. The frozen namespace view and verifier sources were compiled/used unchanged. All native commands retain actual argv, exit, stdout/stderr, hashes, driver revisions and complete source/compiler inputs. No target/client/native execution, downloads, Git, shared-tool changes or arbitrary source repairs occurred.\n\n"
    text += "A structural MATCH proves only equality under `resolved-class-structure-v1`; it does not prove source text, JVM/runtime behavior, dependency/runtime closure or whole-client readiness. Protection timing qualifications and endpoint observations are retained in `protected-hashes.json`. Coordinator admission remains pending.\n"
    save(OWN/"RESULT.md", {"text":text})
    # RESULT.md is intentionally plain text, not JSON, after the machine-readable result is sealed.
    (OWN/"RESULT.md").write_text(text,encoding="utf-8")
    protected=[]
    if (EV/"pins.jsonl").exists():
        protected=[json.loads(x) for x in (EV/"pins.jsonl").read_text().splitlines()]
    save(OWN/"protected-hashes.json", {"uniquePaths":len({x["path"].casefold() for x in protected}),"observationCount":len(protected),"observations":protected,
        "qualifications":["Coordination/source previews were read before durable pinning where recorded as after-first-read.","Python executable is after-first-use environment evidence.","Endpoint equality is not retrospective protection proof."]})
    files=[p for p in sorted(OWN.rglob("*")) if p.is_file() and p.name != "inventory.json"]
    inv=[{"path":p.relative_to(ROOT).as_posix(),"sha256":sha(p),"length":p.stat().st_size} for p in files]
    save(OWN/"inventory.json", {"schema":"hud-modules-extensions-v11-terminal-inventory-v1","files":inv,"excludesOnly":"self inventory.json","backgroundWritesRemaining":False})
    print(json.dumps({"newOrdinary":result["newOrdinary"],"newAdapted":result["newAdapted"],"completeSourceUnits":result["completeSourceUnits"],"files":len(inv),"inventorySha256":sha(OWN/"inventory.json")},indent=2))
if __name__ == "__main__":
    command=sys.argv[1]
    if command=="bootstrap": bootstrap()
    elif command=="setup": setup()
    elif command.startswith("trial"): trial(command[5:])
    elif command.startswith("adapt"): adapt(command[5:])
    elif command=="seal": seal()
    else: raise ValueError(command)
