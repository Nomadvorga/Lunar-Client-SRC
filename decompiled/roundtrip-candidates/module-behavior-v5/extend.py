"""Capture seven additional, explicitly selected boundary classes as inert data."""
import json
from pathlib import Path
import zipfile
from audit import ClassFile, file_sha, require, MAX_CLASS

HERE = Path(__file__).resolve().parent
ROOT = HERE.parents[2]
P = "com/moonsworth/lunar/client/"
A = "CIOOHHCHIIHOOIIRRIIHHRCOICOIOC"
R = "CRRRHIIOROHIIOHRHHHRHOHIHCROHC"
M = P + "OHICCRROROHOORIOHHOIHIHHIRCOHC/"
EXTRA = {
    "MathHelper":P+"util/COCOIIIHIRCIHIRRROHHRIRIHHOOCR",
    "SettingValue":P+"IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/HHIICHROIRHHCIRCIIOCOOHICCRIOC",
    "BooleanSetting":P+"IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO",
    "OverrideContract":P+"COOCOOOHIOOOOCHRIRIRORHOHIOCHR/"+A+"/"+R,
    "EnabledOverride":M+R+"/COCIOCRRHIIRIROIHICIROOIIHCHIR",
    "ScopeContract":M+"OCOCOCCRHCHOHCCHOROCHRHOIIIIRR",
    "ApolloBroadcast":P+(A+"/")*4+"OOCOIOIHCHOOHHROIHHRIRHIOCCOHO",
}


def main():
    catalog = json.loads((HERE/"evidence/catalog.json").read_text(encoding="utf-8"))
    inspection = json.loads((HERE/"evidence/selected-bytecode.json").read_text(encoding="utf-8"))
    require(not (HERE/"evidence/catalog-extended.json").exists(),"already captured")
    with zipfile.ZipFile(ROOT/"lunar-original.jar") as jar:
        for alias,owner in EXTRA.items():
            info = jar.getinfo(owner+".class")
            require(info.file_size <= MAX_CLASS,"class bound")
            cf = ClassFile(jar.read(info))
            catalog["classes"].append({"alias":alias,"owner":cf.owner,"sha256":cf.sha256,
                                       "major":cf.major,"super":cf.parent,"interfaces":cf.interfaces})
            src = "decompiled/render-complete/readable/"+owner+".java"
            catalog["inputs"].append({"path":src,"sha256":file_sha(ROOT/src)})
            (HERE/"evidence/source"/(alias+".java.txt")).write_bytes((ROOT/src).read_bytes())
            inspection.append({"alias":alias,"owner":cf.owner,"methods":cf.methods,
                               "fields":cf.fields,"bootstraps":cf.bootstraps})
    for path in ["decompiled/roundtrip-candidates/cycle-v5-coordination/README.md",
                 "fabric-mod/docs/deobfuscation/core-system-symbols.csv"]:
        catalog["inputs"].append({"path":path,"sha256":file_sha(ROOT/path)})
    for name,value in [("catalog-extended.json",catalog),("selected-bytecode-extended.json",inspection)]:
        (HERE/"evidence"/name).write_text(json.dumps(value,indent=2,ensure_ascii=True)+"\n",encoding="utf-8")
    print(json.dumps({"classes":len(inspection),"inputs":len(catalog["inputs"]),
                      "additionalClasses":list(EXTRA),"targetClassesLoadedOrExecuted":False}))


if __name__ == "__main__":
    main()
