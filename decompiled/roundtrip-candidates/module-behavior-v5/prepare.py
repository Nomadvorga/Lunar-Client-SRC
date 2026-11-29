"""One bounded evidence capture, not a compiler/oracle or whole-JAR index."""
import csv
import json
from pathlib import Path
import sys
import zipfile
from audit import ClassFile, file_sha, require, JAR_SHA, VERIFIER_SHA

ROOT = Path(__file__).resolve().parents[3]
HERE = Path(__file__).resolve().parent
P = "com/moonsworth/lunar/client/"
M = P + "OHICCRROROHOORIOHHOIHIHHIRCOHC/"
H = M + "OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/"
CROOT = M + "CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR/"
A = "CIOOHHCHIIHOOIIRRIIHHRCOICOIOC"
O = "OOCOIOIHCHOOHHROIHHRIRHIOCCOHO"
R = "CRRRHIIOROHIIOHRHHHRHOHIHCROHC"
I = "CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC"
N = "OHICCRROROHOORIOHHOIHIHHIRCOHC"
S = P + "IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/"
G = P + "IROOICRHIOHHCHCHOCCRCROCRRCOHR/" + A + "/"
ALIASES = {
    "FPS":M+I+"/OCOIRIOIHHHOOIRICRIOCRORIIOROI/"+A,
    "Coordinates":CROOT+I,
    "Combined":CROOT+I+"$"+A,
    "CoordinateChild":CROOT+O,
    "ChildPaint":CROOT+O+"$"+A,
    "BiomeChild":CROOT+A,
    "DirectionChild":CROOT+R,
    "HudRenderer":H+A,
    "TypedHud":H+N,
    "HudContract":H+"HRIIORRRCCIIHRRIOHOHHIHROCIOHI",
    "SizeLimits":H+"OOOIOHCCCRHHIIRHHIORRIOIRORICO",
    "Anchor":H+"ICOIIRIRRICCHHCCHRIHCHIROCOOHO",
    "NativeBase":M+A,
    "NativeContract":M+R,
    "EnabledContract":M+N,
    "EnabledStorage":M+R+"/OOOIOHCCCRHHIIRHHIORRIOIRORICO",
    "Scope":M+R+"/"+N,
    "LifecycleStage":M+"COOCOOOHIOOOOCHRIRIRORHOHIOCHR",
    "BiomeResource":P+"IHRRIHORRHOCOIOROOCIHROHHCOIRH/"+R+"/HRIIORRRCCIIHRRIOHOHHIHROCIOHI",
    "Keybind":S+"ROHRORIOICHORHHHCRCIIRRHCCCOIR",
    "KeyValue":S+"HCOOHOOCIIIHOICIOCHCOCCOIIIIIH",
    "EventBus":P+"OOOIOHCCCRHHIIRHHIORRIOIRORICO/"+R,
    "Migration":G+"ICOIIRIRRICCHHCCHRIHCHIROCOOHO",
    "MigrationRegistry":G+"ICOIIRIRRICCHHCCHRIHCHIROCOOHO$1",
    "BracketMigration":G+A+"/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR",
    "ApolloAdapter":P+(A+"/")*4+A,
    "ApolloFps":"com/lunarclient/apollo/mods/impl/ModFps",
    "ApolloCoordinates":"com/lunarclient/apollo/mods/impl/ModCoordinates",
}
symbols = list(csv.DictReader((ROOT/"fabric-mod/docs/deobfuscation/core-system-symbols.csv").open(encoding="utf-8")))
for alias, old in [("Registry","NativeModuleRegistry"),("Manager","ConfiguredModuleManager"),("Store","JsonConfigStoreContract")]:
    ALIASES[alias] = next(r["owner"] for r in symbols if r["kind"] == "class" and r["alias"] == old)


def save(path, value):
    path.parent.mkdir(parents=True,exist_ok=True)
    require(not path.exists(),"capture already exists: " + path.name)
    path.write_text(json.dumps(value,indent=2,ensure_ascii=True)+"\n",encoding="utf-8")


def main():
    protected = [{"path":p,"sha256":file_sha(ROOT/p)} for p in
                 ["lunar-original.jar","fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java"]]
    require(protected[0]["sha256"] == JAR_SHA and protected[1]["sha256"] == VERIFIER_SHA,"protected input pin")
    save(HERE/"evidence/protected-before.json",protected)
    classes, inputs, inspection = [], [], []
    require(len(ALIASES) <= 48,"scope bound")
    with zipfile.ZipFile(ROOT/"lunar-original.jar") as jar:
        for alias,owner in ALIASES.items():
            info = jar.getinfo(owner+".class")
            require(info.file_size <= 2*1024*1024,"entry bound")
            cf = ClassFile(jar.read(info))
            classes.append({"alias":alias,"owner":cf.owner,"sha256":cf.sha256,
                            "major":cf.major,"super":cf.parent,"interfaces":cf.interfaces})
            top = owner.split("$")[0]
            src = "decompiled/render-complete/readable/"+top+".java"
            if not any(x["path"] == src for x in inputs):
                p = ROOT/src
                require(p.is_file(),"source absent: " + src)
                pin = {"path":src,"sha256":file_sha(p)}
                inputs.append(pin)
                dest = HERE/"evidence/source"/(alias+".java.txt")
                dest.parent.mkdir(parents=True,exist_ok=True)
                require(not dest.exists(),"source snapshot collision")
                dest.write_bytes(p.read_bytes())
            inspection.append({"alias":alias,"owner":cf.owner,"methods":cf.methods,
                               "fields":cf.fields,"bootstraps":cf.bootstraps})
    docs = ["README.md","ONE-TO-ONE-GATES.md","CORE-SYSTEMS.md","HUD-EVENT-FLOWS.md",
            "roundtrip/fps-v3.md","roundtrip/coordinates-v3.md","roundtrip/FOURTH-CYCLE.md",
            "roundtrip/captured-fields-v4.md","roundtrip/frame-recomputation.md",
            "roundtrip/config-v4.md","roundtrip/lifecycle-v4.md","roundtrip/render-input-v4.md"]
    for doc in docs:
        path = "fabric-mod/docs/deobfuscation/"+doc
        inputs.append({"path":path,"sha256":file_sha(ROOT/path)})
    for name in ["coordinates.json","fps.json"]:
        path = "fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fourth-cycle/adapted/"+name
        if (ROOT/path).is_file():
            inputs.append({"path":path,"sha256":file_sha(ROOT/path)})
    save(HERE/"evidence/catalog.json",{"classes":classes,"inputs":inputs})
    save(HERE/"evidence/selected-bytecode.json",inspection)
    text = []
    for entry in inspection:
        text.append("\n## "+entry["alias"]+" "+entry["owner"])
        for method in entry["methods"]:
            text.append("\n"+method["name"]+method["descriptor"])
            for ins in method.get("instructions",[]):
                if "operand" in ins or "target" in ins or ins["op"] in ["iconst_0","iconst_1","d2i","ddiv","dmul","drem","ireturn","areturn"]:
                    text.append("  "+str(ins["pc"])+" "+ins["op"]+" "+json.dumps(ins.get("operand",ins.get("target","")),ensure_ascii=True))
    dest = HERE/"evidence/inspection.txt"
    require(not dest.exists(),"inspection exists")
    dest.write_text("\n".join(text)+"\n",encoding="utf-8")
    print(json.dumps({"classes":len(classes),"inputs":len(inputs),"methods":sum(len(c["methods"]) for c in inspection),
                      "targetClassesLoadedOrExecuted":False,"output":"evidence/selected-bytecode.json"}))


if __name__ == "__main__":
    main()
