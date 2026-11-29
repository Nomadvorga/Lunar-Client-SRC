"""Bounded class-file evidence checker. Reads bytes; never imports target code.

This is deliberately not a verifier, decompiler, CFG proof, or JVM interpreter.
Unknown attributes are retained by hash, not interpreted or discarded for equality.
"""
import argparse
import copy
import hashlib
import json
import math
from pathlib import Path
import struct
import sys
import zipfile

MAX_CLASS = 2 * 1024 * 1024
MAX_CLASSES = 48
MAX_METHODS = 2400
MAX_WITNESSES = 4096
MAX_JSON = 12 * 1024 * 1024
JAR_SHA = "6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441"
VERIFIER_SHA = "cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991"


def require(test, message):
    if not test:
        raise ValueError(message)


def sha(data):
    return hashlib.sha256(data).hexdigest()


def file_sha(path):
    h = hashlib.sha256()
    with open(path, "rb") as stream:
        for block in iter(lambda: stream.read(1024 * 1024), b""):
            h.update(block)
    return h.hexdigest()


def read_json(path):
    require(path.stat().st_size <= MAX_JSON, "JSON size bound")
    def pairs(items):
        out = {}
        for key, value in items:
            require(key not in out, "duplicate JSON key")
            out[key] = value
        return out
    def constant(value):
        raise ValueError("non-JSON numeric constant: " + value)
    return json.loads(path.read_text(encoding="utf-8"), object_pairs_hook=pairs,
                      parse_constant=constant)


class Reader:
    def __init__(self, data):
        self.data, self.pos = data, 0

    def take(self, size):
        require(0 <= size <= len(self.data) - self.pos, "truncated input")
        value = self.data[self.pos:self.pos + size]
        self.pos += size
        return value

    def u1(self):
        return self.take(1)[0]

    def u2(self):
        return int.from_bytes(self.take(2), "big")

    def u4(self):
        return int.from_bytes(self.take(4), "big")

    def end(self):
        require(self.pos == len(self.data), "trailing bytes")


NAMES = ("nop aconst_null iconst_m1 iconst_0 iconst_1 iconst_2 iconst_3 iconst_4 iconst_5 "
         "lconst_0 lconst_1 fconst_0 fconst_1 fconst_2 dconst_0 dconst_1 bipush sipush ldc ldc_w ldc2_w "
         "iload lload fload dload aload iload_0 iload_1 iload_2 iload_3 lload_0 lload_1 lload_2 lload_3 "
         "fload_0 fload_1 fload_2 fload_3 dload_0 dload_1 dload_2 dload_3 aload_0 aload_1 aload_2 aload_3 "
         "iaload laload faload daload aaload baload caload saload istore lstore fstore dstore astore "
         "istore_0 istore_1 istore_2 istore_3 lstore_0 lstore_1 lstore_2 lstore_3 fstore_0 fstore_1 fstore_2 fstore_3 "
         "dstore_0 dstore_1 dstore_2 dstore_3 astore_0 astore_1 astore_2 astore_3 iastore lastore fastore dastore "
         "aastore bastore castore sastore pop pop2 dup dup_x1 dup_x2 dup2 dup2_x1 dup2_x2 swap "
         "iadd ladd fadd dadd isub lsub fsub dsub imul lmul fmul dmul idiv ldiv fdiv ddiv irem lrem frem drem "
         "ineg lneg fneg dneg ishl lshl ishr lshr iushr lushr iand land ior lor ixor lxor iinc "
         "i2l i2f i2d l2i l2f l2d f2i f2l f2d d2i d2l d2f i2b i2c i2s lcmp fcmpl fcmpg dcmpl dcmpg "
         "ifeq ifne iflt ifge ifgt ifle if_icmpeq if_icmpne if_icmplt if_icmpge if_icmpgt if_icmple "
         "if_acmpeq if_acmpne goto jsr ret tableswitch lookupswitch ireturn lreturn freturn dreturn areturn return "
         "getstatic putstatic getfield putfield invokevirtual invokespecial invokestatic invokeinterface invokedynamic "
         "new newarray anewarray arraylength athrow checkcast instanceof monitorenter monitorexit wide multianewarray "
         "ifnull ifnonnull goto_w jsr_w").split()
require(len(NAMES) == 202, "internal opcode table")
SIZES = [1] * 202
for op in [16,18,*range(21,26),*range(54,59),169,188]:
    SIZES[op] = 2
for op in [17,19,20,132,*range(153,169),*range(178,185),187,189,192,193,198,199]:
    SIZES[op] = 3
for op in [185,186,200,201]:
    SIZES[op] = 5
SIZES[197] = 4
CP_OPS = {18,19,20,*range(178,188),189,192,193,197}


class ClassFile:
    def __init__(self, data):
        require(len(data) <= MAX_CLASS, "class size bound")
        self.sha256 = sha(data)
        r = Reader(data)
        require(r.u4() == 0xCAFEBABE, "bad class magic")
        self.minor, self.major = r.u2(), r.u2()
        require(45 <= self.major <= 70, "unsupported class major")
        count = r.u2()
        self.cp = [None] * count
        i = 1
        while i < count:
            tag = r.u1()
            if tag == 1:
                raw = r.take(r.u2())
                # JVM modified UTF-8: surrogate pairs remain reversible in Python.
                value = raw.replace(b"\xc0\x80", b"\x00").decode("utf-8", "surrogatepass")
            elif tag in (3,4):
                value = r.take(4).hex()
            elif tag in (5,6):
                value = r.take(8).hex()
            elif tag in (7,8,16,19,20):
                value = r.u2()
            elif tag in (9,10,11,12,17,18):
                value = [r.u2(), r.u2()]
            elif tag == 15:
                value = [r.u1(), r.u2()]
            else:
                raise ValueError("unsupported constant-pool tag: " + str(tag))
            self.cp[i] = (tag, value)
            i += 2 if tag in (5,6) else 1
        self.access, this, parent = r.u2(), r.u2(), r.u2()
        self.owner = self.symbol(this)["class"]
        self.parent = self.symbol(parent)["class"] if parent else None
        self.interfaces = [self.symbol(r.u2())["class"] for _ in range(r.u2())]
        self.fields = self.members(r, False)
        self.methods = self.members(r, True)
        self.attributes = self.attrs(r)
        self.bootstraps = []
        for name, raw in self.attributes:
            if name == "BootstrapMethods":
                br = Reader(raw)
                self.bootstraps = [{"handle":self.symbol(br.u2()),
                                    "arguments":[self.symbol(br.u2()) for _ in range(br.u2())]}
                                   for _ in range(br.u2())]
                br.end()
        r.end()

    def symbol(self, index, depth=0):
        require(depth < 12 and 0 < index < len(self.cp) and self.cp[index] is not None,
                "constant-pool index/depth")
        tag, value = self.cp[index]
        def sub(n):
            return self.symbol(n, depth + 1)
        if tag == 1:
            return value
        if tag in (3,4,5,6):
            return {"kind":{3:"int",4:"float",5:"long",6:"double"}[tag], "bits":value}
        if tag == 7:
            return {"class":sub(value)}
        if tag == 8:
            return {"string":sub(value)}
        if tag == 12:
            return {"name":sub(value[0]),"descriptor":sub(value[1])}
        if tag in (9,10,11):
            return {"kind":{9:"field",10:"method",11:"interfaceMethod"}[tag],
                    "owner":sub(value[0])["class"], **sub(value[1])}
        if tag == 15:
            return {"referenceKind":value[0],"reference":sub(value[1])}
        if tag == 16:
            return {"methodType":sub(value)}
        if tag in (17,18):
            return {"kind":"dynamicConstant" if tag == 17 else "invokeDynamic",
                    "bootstrap":value[0],**sub(value[1])}
        return {"kind":"module" if tag == 19 else "package", "name":sub(value)}

    def attrs(self, r):
        return [(self.symbol(r.u2()), r.take(r.u4())) for _ in range(r.u2())]

    def members(self, r, methods):
        result = []
        count = r.u2()
        require(count <= MAX_METHODS, "member count bound")
        for _ in range(count):
            access, name, desc = r.u2(), self.symbol(r.u2()), self.symbol(r.u2())
            attrs = self.attrs(r)
            item = {"name":name,"descriptor":desc,"access":access,
                    "attributes":[{"name":n,"sha256":sha(v)} for n,v in attrs]}
            if methods:
                codes = [v for n,v in attrs if n == "Code"]
                require(len(codes) <= 1, "duplicate Code")
                if codes:
                    cr = Reader(codes[0])
                    item["maxStack"], item["maxLocals"] = cr.u2(), cr.u2()
                    length = cr.u4()
                    require(0 < length <= 65535, "Code length bound")
                    code = cr.take(length)
                    item["codeSha256"] = sha(code)
                    item["instructions"] = self.decode(code)
                    item["handlers"] = [[cr.u2(),cr.u2(),cr.u2(),cr.u2()] for _ in range(cr.u2())]
                    item["codeAttributes"] = [{"name":n,"sha256":sha(v)} for n,v in self.attrs(cr)]
                    cr.end()
            result.append(item)
        keys = [(m["name"],m["descriptor"]) for m in result]
        require(len(keys) == len(set(keys)), "duplicate member")
        return result

    def decode(self, code):
        result, pc = [], 0
        while pc < len(code):
            op = code[pc]
            require(op < len(NAMES), "reserved/unsupported opcode")
            size, extra = SIZES[op], {}
            if op == 196:
                require(pc + 1 < len(code), "truncated wide")
                require(code[pc+1] in [*range(21,26),*range(54,59),132,169], "invalid wide")
                size = 6 if code[pc+1] == 132 else 4
            elif op in (170,171):
                start = pc + 1 + ((-pc-1) % 4)
                sr = Reader(code[start:])
                default = int.from_bytes(sr.take(4),"big",signed=True)
                if op == 170:
                    low = int.from_bytes(sr.take(4),"big",signed=True)
                    high = int.from_bytes(sr.take(4),"big",signed=True)
                    require(1 <= high-low+1 <= 16384,"tableswitch bound")
                    offsets = [int.from_bytes(sr.take(4),"big",signed=True) for _ in range(high-low+1)]
                    extra = {"low":low,"targets":[pc+n for n in offsets],"default":pc+default}
                else:
                    count = sr.u4()
                    require(count <= 8192,"lookupswitch bound")
                    pairs = [[int.from_bytes(sr.take(4),"big",signed=True),
                              pc+int.from_bytes(sr.take(4),"big",signed=True)] for _ in range(count)]
                    require([p[0] for p in pairs] == sorted(set(p[0] for p in pairs)),"switch keys")
                    extra = {"pairs":pairs,"default":pc+default}
                size = start-pc+sr.pos
            require(pc + size <= len(code), "truncated instruction")
            item = {"pc":pc,"op":NAMES[op],"bytes":code[pc:pc+size].hex(),**extra}
            if op in CP_OPS:
                cpindex = code[pc+1] if op == 18 else int.from_bytes(code[pc+1:pc+3],"big")
                item["operand"] = self.symbol(cpindex)
            if op in [*range(153,169),198,199,200,201]:
                item["target"] = pc + int.from_bytes(code[pc+1:pc+size],"big",signed=True)
            result.append(item)
            pc += size
        starts = {i["pc"] for i in result}
        for item in result:
            targets = ([item["target"]] if "target" in item else []) + item.get("targets", [])
            targets += [p[1] for p in item.get("pairs",[])]
            if "default" in item:
                targets.append(item["default"])
            require(all(n in starts for n in targets),"branch into non-instruction")
        return result


def safe_path(root, relative):
    require(isinstance(relative,str) and "\\" not in relative,"portable relative path required")
    path = (root / relative).resolve()
    require(path.is_relative_to(root.resolve()), "path escape")
    return path


def validate_schema(contract):
    require(contract["schema"] == "module-behavior-v5-contract-1", "contract schema")
    require(contract["claim"] == "PINNED_STATIC_WITNESSES_ONLY", "claim boundary")
    require(contract["behaviorComplete"] is False and contract["targetExecution"] is False,
            "no behavior/runtime promotion")
    require(0 < len(contract["classes"]) <= MAX_CLASSES, "class scope bound")
    require(len({c["owner"] for c in contract["classes"]}) == len(contract["classes"]),"duplicate owner")
    require(0 < len(contract["witnesses"]) <= MAX_WITNESSES,"witness bound")
    ids = {w["id"] for w in contract["witnesses"]}
    require(len(ids) == len(contract["witnesses"]),"duplicate witness id")
    owners = {c["owner"] for c in contract["classes"]}
    require(all(w["owner"] in owners for w in contract["witnesses"]),"unselected witness owner")
    require(sum(len(w["instructions"]) for w in contract["witnesses"]) <= 25000,
            "instruction witness bound")
    require(contract["unresolved"] and all(r["status"] == "OPEN" for r in contract["unresolved"]),
            "unresolved boundary removed")
    require({r["id"] for r in contract["completionMatrix"]} == {"creation","state","lifecycle","callbacks","persistence","ambiguity"},"six completion categories")
    require(all(r["fpsComplete"] is False and r["coordinatesComplete"] is False
                for r in contract["completionMatrix"]),"completion promotion")
    require(all(set(r["witnessIds"]) <= ids for r in contract["completionMatrix"]),"unknown matrix witness")
    require(all(e["witnessIds"] and set(e["witnessIds"]) <= ids for e in contract["dependencies"]),"unknown edge witness")
    require(all(e["kind"] in {"constructs","inherits","attaches","declaresResource","registersCallback",
                             "guards","readsProvider","transitions","persists","migrates","overrides","broadcasts"}
                and e["evidence"] == "STATIC" for e in contract["dependencies"]),"edge type/boundary")
    require(all(s["type"] in {"Boolean","Float","Integer","ARGB","Enum","Keybind"}
                and s["evidence"] == "SOURCE_AND_PINNED_BYTECODE"
                and s["witnessIds"] and set(s["witnessIds"]) <= ids
                for s in contract["settings"]),"setting type/boundary")
    require(contract["historical"]["replayed"] is False,"historical replay promotion")
    require(contract["newMatches"] == {"ordinary":[],"adapted":[]},"new match promotion")
    for key in ["completionMatrix","dependencies","settings","facts","unresolved"]:
        rows = contract[key]
        require(rows and len(rows) <= 4096 and len({r["id"] for r in rows}) == len(rows),
                "empty/duplicate/oversized " + key)
    require(len(contract["completionMatrix"]) == 6,"exactly six completion rows")
    require(0 < len(contract["inputs"]) <= 160,"input scope bound")
    require(len({r["path"] for r in contract["inputs"]}) == len(contract["inputs"]),"duplicate input")
    for row in contract["facts"] + contract["dependencies"]:
        require(row["evidence"] == "STATIC" and row["witnessIds"]
                and set(row["witnessIds"]) <= ids and row["sites"],"unbacked fact/edge")
    for setting in contract["settings"]:
        require("default" in setting and setting["sourceRefs"]
                and (setting.get("literalBindings") or setting.get("symbolBindings")),
                "unbacked setting")
        default = setting["default"]
        require((setting["type"] == "Boolean" and type(default) is bool)
                or (setting["type"] in {"Integer","ARGB"} and type(default) is int)
                or (setting["type"] == "Float" and type(default) in {int,float} and math.isfinite(default))
                or (setting["type"] in {"Enum","Keybind"} and type(default) is str),
                "setting default type")
        for binding in setting.get("literalBindings",[]) + setting.get("symbolBindings",[]):
            require(binding["witnessId"] in setting["witnessIds"],"unlinked setting binding")
    require(all(w["fullMethod"] is True and w["instructions"] for w in contract["witnesses"]),
            "whole nonempty methods required")


def verify_identity(cf, expected):
    require(cf.owner == expected["owner"] and cf.sha256 == expected["sha256"],"class identity")
    require(cf.major == expected["major"] and cf.parent == expected["super"]
            and cf.interfaces == expected["interfaces"],"class header identity")


def load_classes(root, expected_classes):
    classes = {}
    with zipfile.ZipFile(root / "lunar-original.jar") as jar:
        names = jar.namelist()
        for expected in expected_classes:
            entry = expected["owner"] + ".class"
            require(names.count(entry) == 1,"missing/duplicate archive entry")
            require(jar.getinfo(entry).file_size <= MAX_CLASS,"class size bound")
            cf = ClassFile(jar.read(entry))
            verify_identity(cf, expected)
            classes[cf.owner] = cf
    return classes


def verify_witnesses(classes, witnesses):
    checked = []
    for witness in witnesses:
        cf = classes[witness["owner"]]
        methods = [m for m in cf.methods if m["name"] == witness["method"] and m["descriptor"] == witness["descriptor"]]
        require(len(methods) == 1,"method identity: " + witness["id"])
        method = methods[0]
        require(method.get("codeSha256") == witness["codeSha256"],"method Code drift")
        by_pc = {i["pc"]:i for i in method.get("instructions",[])}
        require(witness["instructions"] and len({i["pc"] for i in witness["instructions"]}) == len(witness["instructions"])
                and all(by_pc.get(i["pc"]) == i for i in witness["instructions"]),
                "instruction witness mismatch: " + witness["id"])
        require(witness["fullMethod"] is True and method["instructions"] == witness["instructions"],
                "incomplete method witness")
        require({k:method[k] for k in ["access","maxStack","maxLocals","handlers","attributes","codeAttributes"]}
                == witness["methodFacts"],"method metadata witness")
        if any(i["op"] == "invokedynamic" or i.get("operand",{}).get("kind") == "dynamicConstant"
               for i in method["instructions"]):
            require("bootstraps" in witness,"missing bootstrap witness")
        if "bootstraps" in witness:
            require(cf.bootstraps == witness["bootstraps"],"bootstrap witness drift")
        checked.append({"id":witness["id"],"instructions":len(witness["instructions"]),"status":"PASS"})
    return checked


def literal(ins):
    op = ins["op"]
    if op.startswith("iconst_"):
        return -1 if op == "iconst_m1" else int(op[-1])
    if op.startswith(("fconst_","dconst_")):
        return float(op[-1])
    if op in ["bipush","sipush"]:
        return int.from_bytes(bytes.fromhex(ins["bytes"])[1:],"big",signed=True)
    operand = ins.get("operand",{})
    if operand.get("kind") in ["int","float","double"]:
        raw = bytes.fromhex(operand["bits"])
        return int.from_bytes(raw,"big",signed=True) if operand["kind"] == "int" else struct.unpack(
            ">f" if operand["kind"] == "float" else ">d",raw)[0]
    raise ValueError("not a supported literal")


def verify_settings(contract):
    witnesses = {w["id"]:w for w in contract["witnesses"]}
    checked = 0
    for setting in contract["settings"]:
        if setting.get("colorModel"):
            require(all(type(setting[channel]) is int and 0 <= setting[channel] <= 255
                        for channel in ["red","green","blue"]),"color channel range")
            require(type(setting.get("alpha",255)) is int and 0 <= setting.get("alpha",255) <= 255,"alpha range")
            packed = (setting.get("alpha",255)<<24) | (setting["red"]<<16) | (setting["green"]<<8) | setting["blue"]
            require(setting["default"] == (packed if packed < 2**31 else packed-2**32),"packed ARGB mismatch")
            checked += 1
        for binding in setting.get("literalBindings",[]):
            w = witnesses[binding["witnessId"]]
            instructions = {i["pc"]:i for i in w["instructions"]}
            require(literal(instructions[binding["pc"]]) == setting[binding["property"]],
                    "setting literal mismatch: " + setting["key"])
            checked += 1
        for binding in setting.get("symbolBindings",[]):
            w = witnesses[binding["witnessId"]]
            ins = next(i for i in w["instructions"] if i["pc"] == binding["pc"])
            require(ins["operand"][binding["operandProperty"]] == setting[binding["property"]],
                    "setting symbol mismatch: " + setting["key"])
            checked += 1
    return checked


def verify_references(root, contract):
    witnesses = {w["id"]:w for w in contract["witnesses"]}
    inputs = {i["path"] for i in contract["inputs"]}
    sites, sources = 0, 0
    for row in contract["facts"] + contract["dependencies"]:
        for site in row["sites"]:
            require(site["witnessId"] in row["witnessIds"],"unlinked instruction site")
            w = witnesses[site["witnessId"]]
            ins = next((i for i in w["instructions"] if i["pc"] == site["pc"]),None)
            require(ins == site["instruction"],"instruction site drift")
            sites += 1
    for row in contract["facts"] + contract["settings"] + contract["dependencies"]:
        require(row.get("sourceRefs"),"missing source reference")
        for ref in row["sourceRefs"]:
            require(ref["path"] in inputs,"unpinned source reference")
            lines = safe_path(root,ref["path"]).read_text(encoding="utf-8").splitlines()
            lo,hi = ref["startLine"],ref["endLine"]
            require(1 <= lo <= hi <= len(lines),"source range bound")
            text = "\n".join(lines[lo-1:hi]) + "\n"
            require(sha(text.encode("utf-8")) == ref["textSha256"],"source excerpt drift")
            sources += 1
    return {"instructionSites":sites,"sourceReferences":sources}


def verify_historical(root, contract):
    checked = []
    inputs = {i["path"]:i["sha256"] for i in contract["inputs"]}
    for receipt in contract["historical"]["receipts"]:
        path = safe_path(root,receipt["path"])
        require(inputs.get(receipt["path"]) == receipt["sha256"] == file_sha(path),"historical report pin")
        report = read_json(path)
        require(report["policy"] == "resolved-class-structure-v1"
                and report["original_jar_sha256"] == JAR_SHA
                and report["target_classes_loaded_or_executed"] is False
                and report["whole_original_jar_proven"] is False,"historical report boundary")
        require([report[k] for k in ["selected","matched","mismatched","unresolved"]]
                == [receipt[k] for k in ["selected","matched","mismatched","unresolved"]],
                "historical counts")
        require(report["results"] == receipt["results"],"historical result identities")
        checked.append({"id":receipt["id"],"matched":report["matched"],"replayed":False})
    return checked


def verify(root, contract):
    validate_schema(contract)
    require(contract["originalJarSha256"] == JAR_SHA,"archive authorization pin")
    require(file_sha(root / "lunar-original.jar") == JAR_SHA,"original archive hash")
    require(file_sha(root / "fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java") == VERIFIER_SHA,
            "protected verifier hash")
    for source in contract["inputs"]:
        require(file_sha(safe_path(root,source["path"])) == source["sha256"], "input drift: " + source["path"])
    classes = load_classes(root, contract["classes"])
    checked = verify_witnesses(classes, contract["witnesses"])
    bindings = verify_settings(contract)
    references = verify_references(root,contract)
    historical = verify_historical(root,contract)
    return {"status":"PASS_STATIC_WITNESSES", "classes":len(classes), "witnesses":checked,
             "inputs":len(contract["inputs"]),"settingLiteralBindings":bindings,
             **references,"historicalReceipts":historical,
            "behaviorComplete":False,"targetClassesLoadedOrExecuted":False,
            "newOrdinaryMatches":[],"newAdaptedMatches":[],"strictOracleInvoked":False}


def model_effective(parent_enabled, context_ok, override, configured):
    return False if not parent_enabled or not context_ok else configured if override is None else override


def model_combined(individual, show_while_typing, chat_open, child_states):
    return not individual and (show_while_typing or not chat_open) and any(child_states)


def model_child(individual, show_while_typing, chat_open):
    return individual and (show_while_typing or not chat_open)


def model_java_d2i(value):
    if math.isnan(value):
        return 0
    if value >= 2147483647:
        return 2147483647
    if value <= -2147483648:
        return -2147483648
    return int(value)


def self_test(root, contract):
    """New checks of this checker and explicit models; no historical suite replay."""
    rows = []
    validate_schema(contract)
    classes = load_classes(root,contract["classes"])
    verify_witnesses(classes,contract["witnesses"])
    verify_settings(contract)
    verify_references(root,contract)
    verify_historical(root,contract)
    rows.append({"id":"positive-selected-witnesses-and-literals","passed":True})
    def reject(label, action):
        try:
            action()
        except (ValueError,KeyError,IndexError,UnicodeError,struct.error,zipfile.BadZipFile):
            rows.append({"id":label,"passed":True})
            return
        raise AssertionError("negative control accepted: " + label)
    for label,mutate in [
        ("reject-behavior-promotion",lambda c:c.update(behaviorComplete=True)),
        ("reject-runtime-promotion",lambda c:c.update(targetExecution=True)),
        ("reject-erased-open-boundaries",lambda c:c.update(unresolved=[])),
        ("reject-duplicate-witness",lambda c:c["witnesses"].append(c["witnesses"][0])),
        ("reject-unknown-edge-witness",lambda c:c["dependencies"][0].update(witnessIds=["missing"])),
        ("reject-missing-completion-category",lambda c:c["completionMatrix"].pop()),
        ("reject-category-promotion",lambda c:c["completionMatrix"][0].update(fpsComplete=True)),
        ("reject-new-match-promotion",lambda c:c["newMatches"]["adapted"].append("invented")),
        ("reject-duplicate-matrix-row",lambda c:c["completionMatrix"].append(c["completionMatrix"][0])),
        ("reject-missing-setting-bindings",lambda c:c["settings"][0].update(literalBindings=[],symbolBindings=[]))]:
        altered = copy.deepcopy(contract)
        mutate(altered)
        reject(label,lambda:validate_schema(altered))
    reject("reject-path-escape",lambda:safe_path(root,"../escape"))
    reject("reject-bad-magic",lambda:ClassFile(b"invalid"))
    with zipfile.ZipFile(root / "lunar-original.jar") as jar:
        data = jar.read(contract["classes"][0]["owner"] + ".class")
    reject("reject-truncated-class",lambda:ClassFile(data[:-1]))
    reject("reject-class-size-bound",lambda:ClassFile(b"0"*(MAX_CLASS+1)))
    cf = ClassFile(data)
    reject("reject-reserved-opcode",lambda:cf.decode(b"\xff"))
    reject("reject-truncated-cp-instruction",lambda:cf.decode(b"\xb6\x00"))
    reject("reject-branch-to-middle",lambda:cf.decode(b"\xa7\x00\x01\xb1"))
    reject("reject-negative-table-range",lambda:cf.decode(bytes.fromhex("aa000000000000000000000500000003")))
    reject("reject-empty-table-range",lambda:cf.decode(bytes.fromhex("aa000000000000000000000500000004")))
    for label,mutate in [
        ("reject-wrong-method-descriptor",lambda w:w.update(descriptor="()Z")),
        ("reject-wrong-code-hash",lambda w:w.update(codeSha256="0"*64)),
        ("reject-wrong-instruction-pc",lambda w:w["instructions"][0].update(pc=65535)),
        ("reject-wrong-opcode-witness",lambda w:w["instructions"][0].update(op="nop")),
        ("reject-incomplete-method",lambda w:w["instructions"].pop()),
        ("reject-metadata-drift",lambda w:w["methodFacts"].update(maxStack=65535))]:
        altered = copy.deepcopy(contract["witnesses"][0])
        mutate(altered)
        reject(label,lambda:verify_witnesses(classes,[altered]))
    branch_w = next(w for w in contract["witnesses"] if any("target" in i for i in w["instructions"]))
    altered = copy.deepcopy(branch_w)
    next(i for i in altered["instructions"] if "target" in i)["target"] = 65535
    reject("reject-wrong-branch-target",lambda:verify_witnesses(classes,[altered]))
    bootstrap_w = next(w for w in contract["witnesses"] if w.get("bootstraps"))
    altered = copy.deepcopy(bootstrap_w)
    altered["bootstraps"].pop()
    reject("reject-bootstrap-drift",lambda:verify_witnesses(classes,[altered]))
    altered = copy.deepcopy(bootstrap_w)
    del altered["bootstraps"]
    reject("reject-missing-bootstrap-witness",lambda:verify_witnesses(classes,[altered]))
    operand_w = next(w for w in contract["witnesses"] if any("operand" in i for i in w["instructions"]))
    altered = copy.deepcopy(operand_w)
    next(i for i in altered["instructions"] if "operand" in i)["operand"] = {"string":"tampered"}
    reject("reject-resolved-operand-drift",lambda:verify_witnesses(classes,[altered]))
    altered = copy.deepcopy(operand_w)
    altered["instructions"][0]["bytes"] = "00"
    reject("reject-instruction-byte-drift",lambda:verify_witnesses(classes,[altered]))
    # Change actual, in-memory class bytes. No mutated bytes are written or loaded by a JVM.
    fps = next(c for c in contract["classes"] if c["alias"] == "FPS")
    with zipfile.ZipFile(root / "lunar-original.jar") as jar:
        raw = jar.read(fps["owner"] + ".class")
    fps_w = next(w for w in contract["witnesses"] if w["owner"] == fps["owner"] and w["method"] == "<init>")
    code = b"".join(bytes.fromhex(i["bytes"]) for i in fps_w["instructions"])
    require(raw.count(code) == 1 and code[0] != 0,"unique mutation code anchor")
    offset = raw.index(code)
    changed = ClassFile(raw[:offset]+b"\x00"+raw[offset+1:])
    reject("reject-actual-opcode-byte-class-identity",lambda:verify_identity(changed,fps))
    altered_classes = dict(classes)
    altered_classes[fps["owner"]] = changed
    reject("reject-actual-opcode-byte-witness",lambda:verify_witnesses(altered_classes,[fps_w]))
    require(raw.count(b"reverseOrder") == 1,"unique CP mutation anchor")
    changed = ClassFile(raw.replace(b"reverseOrder",b"reverseOrdEr",1))
    altered_classes[fps["owner"]] = changed
    require(next(m for m in changed.methods if m["name"] == "<init>")["codeSha256"] == fps_w["codeSha256"],
            "CP-only mutation must preserve Code bytes")
    reject("reject-actual-cp-operand-with-unchanged-code-hash",lambda:verify_witnesses(altered_classes,[fps_w]))
    expected = copy.deepcopy(contract["classes"][0])
    expected["sha256"] = "0"*64
    reject("reject-class-hash-drift",lambda:verify_identity(classes[expected["owner"]],expected))
    altered = copy.deepcopy(contract)
    s = next(s for s in altered["settings"] if s.get("literalBindings") and s["type"] == "Boolean")
    s["default"] = not s["default"]
    reject("reject-falsified-setting-default",lambda:verify_settings(altered))
    altered = copy.deepcopy(contract)
    next(s for s in altered["settings"] if s["type"] == "Enum")["default"] = "INVENTED"
    reject("reject-falsified-enum-default",lambda:verify_settings(altered))
    altered = copy.deepcopy(contract)
    next(s for s in altered["settings"] if s.get("colorModel"))["default"] = 0
    reject("reject-falsified-packed-color-default",lambda:verify_settings(altered))
    altered = copy.deepcopy(contract)
    altered["facts"][0]["sites"][0]["pc"] = 65535
    reject("reject-fact-site-drift",lambda:verify_references(root,altered))
    altered = copy.deepcopy(contract)
    altered["settings"][0]["sourceRefs"][0]["textSha256"] = "0"*64
    reject("reject-source-excerpt-drift",lambda:verify_references(root,altered))
    altered = copy.deepcopy(contract)
    altered["historical"]["receipts"][0]["matched"] += 1
    reject("reject-carried-match-count-inflation",lambda:verify_historical(root,altered))
    for label,code,expected_op in [
        ("positive-tableswitch",b"\xaa\0\0\0"+struct.pack(">iiii",20,0,0,20)+b"\xb1","tableswitch"),
        ("positive-lookupswitch",b"\xab\0\0\0"+struct.pack(">iiii",20,1,7,20)+b"\xb1","lookupswitch"),
        ("positive-wide",bytes.fromhex("c4150100b1"),"wide")]:
        require(cf.decode(code)[0]["op"] == expected_op,"parser fixture: " + label)
        rows.append({"id":label,"passed":True})
    # All boolean cases and optional-override cases; independent required consequences.
    cases = 0
    for parent in [False,True]:
        for context in [False,True]:
            for override in [None,False,True]:
                for configured in [False,True]:
                    actual = model_effective(parent,context,override,configured)
                    require(actual == (parent and context and (configured if override is None else override)),"effective-enabled model")
                    cases += 1
    rows.append({"id":"effective-enabled-precedence-table","passed":True,"cases":cases})
    cases = 0
    for mask in range(512):
        individual, show, chat = [bool(mask & (1<<n)) for n in range(3)]
        children = [bool(mask & (1<<n)) for n in range(3,9)]
        actual = model_combined(individual,show,chat,children)
        expected = False if individual or (chat and not show) else sum(children)>0
        require(actual == expected,"combined model")
        cases += 1
    rows.append({"id":"coordinates-combined-gate-table","passed":True,"cases":cases})
    for mask in range(8):
        individual,show,chat = [bool(mask & (1<<n)) for n in range(3)]
        require(model_child(individual,show,chat) == (False if not individual or (chat and not show) else True),"child model")
    rows.append({"id":"coordinates-child-gate-table","passed":True,"cases":8})
    cast_cases = [(-1.239,-1),(-0.019,0),(1.239,1),(0.0,0),
                  (float("nan"),0),(float("inf"),2147483647),(float("-inf"),-2147483648)]
    for value,expected in cast_cases:
        require(model_java_d2i(value) == expected,"cast model")
    require(model_java_d2i(-1.239*100.0)/100.0 == -1.23,"decimal truncation model")
    require(math.floor(-1.239) == -2 and model_java_d2i(-1.239) == -1,"cast/floor distinction")
    rows.append({"id":"source-model-cast-and-negative-coordinate-distinction","passed":True,
                 "cases":len(cast_cases)+2,"javaStringFormattingChecked":False})
    return {"status":"PASS", "checks":rows, "checkerOnly":True,
            "modelsAreSourceDerivedNotExecutedTarget":True}


def main():
    parser = argparse.ArgumentParser()
    parser.add_argument("mode",choices=["check","self-test"])
    parser.add_argument("--root",type=Path,required=True)
    parser.add_argument("--contract",type=Path,required=True)
    args = parser.parse_args()
    try:
        contract = read_json(args.contract)
        result = verify(args.root,contract) if args.mode == "check" else self_test(args.root,contract)
        print(json.dumps(result,indent=2,ensure_ascii=True))
    except Exception as error:
        print(json.dumps({"status":"FAIL_CLOSED","error":type(error).__name__ + ": " + str(error),
                          "behaviorComplete":False,"targetClassesLoadedOrExecuted":False},indent=2))
        return 1
    return 0


if __name__ == "__main__":
    sys.exit(main())
