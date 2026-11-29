"""Retain one receipt per new owned assembly/checker invocation, including failures."""
import argparse
import hashlib
import json
from pathlib import Path
import subprocess
import sys
import time

HERE = Path(__file__).resolve().parent
ROOT = HERE.parents[2]


def digest(path):
    h=hashlib.sha256()
    with path.open("rb") as stream:
        for block in iter(lambda:stream.read(1048576),b""):
            h.update(block)
    return h.hexdigest()


def main():
    parser=argparse.ArgumentParser()
    parser.add_argument("stage",choices=["assemble","check","self-test"])
    args=parser.parse_args()
    directory=HERE/"evidence"/"commands"
    directory.mkdir(parents=True,exist_ok=True)
    number=1
    while (directory/(args.stage+"-"+str(number)+".json")).exists():
        number+=1
    if args.stage=="assemble":
        argv=["build_contract.py"]
        if (HERE/"contract.json").exists():
            argv += ["--replace-contract-sha256",digest(HERE/"contract.json")]
    else:
        argv=["audit.py",args.stage,"--root",ROOT.as_posix(),"--contract",(HERE/"contract.json").as_posix()]
    started=time.perf_counter()
    result=subprocess.run([sys.executable,"-B",*argv],cwd=HERE,capture_output=True,text=True,encoding="utf-8")
    elapsed=round(time.perf_counter()-started,4)
    report=None
    if result.stdout:
        try:
            report=json.loads(result.stdout)
        except json.JSONDecodeError:
            pass
    receipt={"stage":args.stage,"attempt":number,"executable":{"implementation":"CPython","version":sys.version.split()[0],"sha256":digest(Path(sys.executable))},
             "cwd":HERE.relative_to(ROOT).as_posix(),"argv":["<pinned-local-cpython>","-B",*[("<repository-root>" if a==ROOT.as_posix() else "contract.json" if a==(HERE/"contract.json").as_posix() else a) for a in argv]],
             "exitCode":result.returncode,"elapsedSeconds":elapsed,"stdout":result.stdout,"stderr":result.stderr,
             "checkerSha256":digest(HERE/"audit.py"),"builderSha256":digest(HERE/"build_contract.py"),
             "contractSha256":digest(HERE/"contract.json") if (HERE/"contract.json").exists() else None,
             "compilerInvoked":False,"strictOracleInvoked":False,"targetClassesLoadedOrExecuted":False}
    path=directory/(args.stage+"-"+str(number)+".json")
    path.write_text(json.dumps(receipt,indent=2,ensure_ascii=True)+"\n",encoding="utf-8")
    if report is not None:
        (HERE/"evidence"/(args.stage+"-"+str(number)+"-report.json")).write_text(json.dumps(report,indent=2,ensure_ascii=True)+"\n",encoding="utf-8")
    print(json.dumps({"receipt":path.relative_to(ROOT).as_posix(),"exitCode":result.returncode,
                      "status":report.get("status") if isinstance(report,dict) else None,
                      "stderr":result.stderr if result.returncode else ""},ensure_ascii=True))
    return result.returncode


if __name__=="__main__":
    sys.exit(main())
