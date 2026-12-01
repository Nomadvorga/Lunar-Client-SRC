"""Read-only original class-byte assertions. Target classes are never executed.

Run: py -3.14 decompiled/agent45-wave2/27-fov-zoom-flow/attempt-02/verify.py
Writes only this attempt's verification receipts. --inventory checks the final seal.
"""
from pathlib import Path
import copy
import csv
import hashlib
import json
import struct
import sys
import zipfile

OUT = Path(__file__).resolve().parent
ROOT = OUT.parents[3]
P = "com/moonsworth/lunar/client/"
ZOOM = P + "OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/RCRRCRHHHROHIICRIORCORRRHOIHOO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC"
EVENT = P + "OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC"
RENDER_EVENT = EVENT + "$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC"
STEP_EVENT = P + "OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO/CCIHRCIHIIRIRCCRORROORHRRRICCC"
RESET_EVENT = P + "OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC"
MATH = P + "util/COCOIIIHIRCIHIRRROHHRIRIHHOOCR"
OPTION = P + "IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO"
SETTINGS = "com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC"
SMOOTH = ("CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC", f"(L{STEP_EVENT};)V")
RENDER = ("CIOOHHCHIIHOOIIRRIIHHRCOICOIOC", f"(L{RENDER_EVENT};)V")
FACTOR = ("RCIROCCCRORRRCOCCOIRIOIROCIICH", "(F)F")
DIVISOR = ("RIORIROROOCRHROOOHHIOOOHIHOICI", "()F")
RESET = ("CRIHCRIRROOHHOHCCHOCIICHHIRRHR", f"(L{RESET_EVENT};)V")
FOV_GET = "IOHHORRIORIHRHHRIIOOOHHOIOHRCR"
ALPHA_GET = "ORRIRICIRCHIIOCIROCORIOIOIRHIR"
FOV_SET = "IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH"
PREVIOUS = "IRHHOOOOCCROCCORIOHIRCIOHCOROI"
CURRENT = "CCHOHOCRHRRIOROOHHHCRIRICRIHHR"
LATCH = "RHCIIIIIIRORCORIRHROCHHRCIIIIC"
LAMBDA_DESC = "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;"


def digest(data):
    return hashlib.sha256(data).hexdigest()


def file_sha(path):
    with path.open("rb") as stream:
        return hashlib.file_digest(stream, "sha256").hexdigest()


class Reader:
    def __init__(self, data):
        self.data, self.pos = data, 0

    def take(self, count):
        result = self.data[self.pos:self.pos + count]
        if len(result) != count:
            raise ValueError("Truncated class input")
        self.pos += count
        return result

    def u1(self):
        return self.take(1)[0]

    def u2(self):
        return int.from_bytes(self.take(2), "big")

    def u4(self):
        return int.from_bytes(self.take(4), "big")


class ClassFile:
    def __init__(self, data):
        self.data = data
        r = Reader(data)
        if r.u4() != 0xCAFEBABE:
            raise ValueError("Not a class")
        self.minor, self.major = r.u2(), r.u2()
        self.cp = [None] * r.u2()
        index = 1
        while index < len(self.cp):
            tag = r.u1()
            if tag == 1:
                value = r.take(r.u2()).decode("utf-8", errors="strict")
            elif tag in (3, 4):
                raw = r.take(4)
                value = struct.unpack(">i" if tag == 3 else ">f", raw)[0]
            elif tag in (5, 6):
                raw = r.take(8)
                value = struct.unpack(">q" if tag == 5 else ">d", raw)[0]
            elif tag in (7, 8, 16, 19, 20):
                value = r.u2()
            elif tag in (9, 10, 11, 12, 17, 18):
                value = (r.u2(), r.u2())
            elif tag == 15:
                value = (r.u1(), r.u2())
            else:
                raise ValueError(f"Unhandled CP tag {tag}")
            self.cp[index] = (tag, value)
            index += 2 if tag in (5, 6) else 1
        self.access = r.u2()
        self.owner = self.resolve(r.u2())
        self.super_owner = self.resolve(r.u2())
        for _ in range(r.u2()):
            r.u2()
        self.fields = self.members(r)
        self.methods = self.members(r)
        self.attrs = self.attributes(r)
        if r.pos != len(data):
            raise ValueError("Class trailing bytes")
        self.bootstraps = []
        if "BootstrapMethods" in self.attrs:
            b = Reader(self.attrs["BootstrapMethods"])
            for _ in range(b.u2()):
                handle = b.u2()
                arguments = [b.u2() for _ in range(b.u2())]
                self.bootstraps.append({"handle": handle, "arguments": arguments})

    def resolve(self, index):
        if index == 0:
            return None
        tag, value = self.cp[index]
        if tag in (1, 3, 4, 5, 6):
            return value
        if tag in (7, 8, 16, 19, 20):
            return self.resolve(value)
        if tag == 12:
            return f"{self.resolve(value[0])}:{self.resolve(value[1])}"
        if tag in (9, 10, 11):
            return f"{self.resolve(value[0])}.{self.resolve(value[1])}"
        if tag == 15:
            return {"kind": value[0], "member": self.resolve(value[1])}
        if tag in (17, 18):
            return {"bootstrap": value[0], "name_and_type": self.resolve(value[1])}
        raise ValueError(tag)

    def attributes(self, r):
        result = {}
        for _ in range(r.u2()):
            name = self.resolve(r.u2())
            result[name] = r.take(r.u4())
        return result

    def members(self, r):
        result = {}
        for _ in range(r.u2()):
            access, name, desc = r.u2(), self.resolve(r.u2()), self.resolve(r.u2())
            attrs = self.attributes(r)
            member = {"access": access, "attributes": attrs}
            if "Code" in attrs:
                c = Reader(attrs["Code"])
                member["max_stack"], member["max_locals"] = c.u2(), c.u2()
                member["code"] = c.take(c.u4())
            result[(name, desc)] = member
        return result


def check(classes):
    assertions = []

    def require(label, actual, expected):
        if actual != expected:
            raise AssertionError(f"{label}: expected {expected!r}, got {actual!r}")
        assertions.append({"label": label, "actual": actual, "expected": expected})

    def raw(owner, method, pc, expected):
        code = classes[owner].methods[method]["code"]
        wanted = bytes.fromhex(expected)
        require(f"{owner}.{method[0]}:{method[1]}@{pc} bytes", code[pc:pc+len(wanted)].hex(), wanted.hex())

    def ref(owner, method, pc, opcode, expected):
        cls = classes[owner]
        code = cls.methods[method]["code"]
        require(f"{owner}.{method[0]}:{method[1]}@{pc} opcode", code[pc], opcode)
        index = int.from_bytes(code[pc+1:pc+(2 if opcode == 18 else 3)], "big")
        require(f"{owner}.{method[0]}:{method[1]}@{pc} operand", cls.resolve(index), expected)

    z = classes[ZOOM]
    for pc, event_owner, bootstrap, callback in [
        (210, STEP_EVENT, 1, SMOOTH),
        (234, RESET_EVENT, 3, RESET),
        (258, RENDER_EVENT, 5, RENDER),
    ]:
        ref(ZOOM, ("<init>", "()V"), pc, 18, event_owner)
        code = z.methods[("<init>", "()V")]["code"]
        indy_pc = pc + 3
        require(f"constructor capture this @{pc+2}", code[pc+2], 42)
        require(f"invokedynamic opcode @{indy_pc}", code[indy_pc], 186)
        operand = z.resolve(int.from_bytes(code[indy_pc+1:indy_pc+3], "big"))
        require(f"invokedynamic @{indy_pc}", operand,
                {"bootstrap": bootstrap, "name_and_type": f"accept:(L{ZOOM};)Ljava/util/function/Consumer;"})
        b = z.bootstraps[bootstrap]
        require(f"bootstrap {bootstrap} factory", z.resolve(b["handle"]),
                {"kind": 6, "member": "java/lang/invoke/LambdaMetafactory.metafactory:" + LAMBDA_DESC})
        require(f"bootstrap {bootstrap} erased SAM", z.resolve(b["arguments"][0]), "(Ljava/lang/Object;)V")
        require(f"bootstrap {bootstrap} impl", z.resolve(b["arguments"][1]),
                {"kind": 5, "member": f"{ZOOM}.{callback[0]}:{callback[1]}"})
        require(f"bootstrap {bootstrap} instantiated SAM", z.resolve(b["arguments"][2]), callback[1])
        ref(ZOOM, ("<init>", "()V"), pc+8, 182, f"{ZOOM}.handle:(Ljava/lang/Class;Ljava/util/function/Consumer;)V")
    raw(ZOOM, SMOOTH, 10, "990031")  # smoothZoom=false -> return @59
    ref(ZOOM, SMOOTH, 17, 182, f"{ZOOM}.{DIVISOR[0]}:()F")
    raw(ZOOM, SMOOTH, 15, "0f")
    raw(ZOOM, SMOOTH, 20, "8d6f")  # f2d, ddiv: reciprocal is computed in double
    ref(ZOOM, SMOOTH, 24, 180, f"{ZOOM}.{LATCH}:Z")
    raw(ZOOM, SMOOTH, 27, "990006")
    raw(ZOOM, SMOOTH, 30, "299045")  # dload_3, d2f, fstore_2
    ref(ZOOM, SMOOTH, 35, 180, f"{ZOOM}.{CURRENT}:F")
    ref(ZOOM, SMOOTH, 38, 181, f"{ZOOM}.{PREVIOUS}:F")
    ref(ZOOM, SMOOTH, 43, 180, f"{ZOOM}.{CURRENT}:F")
    ref(ZOOM, SMOOTH, 48, 180, f"{ZOOM}.{CURRENT}:F")
    raw(ZOOM, SMOOTH, 51, "66")
    ref(ZOOM, SMOOTH, 52, 18, 0.75)
    raw(ZOOM, SMOOTH, 54, "6a62")
    ref(ZOOM, SMOOTH, 56, 181, f"{ZOOM}.{CURRENT}:F")
    raw(EVENT, ("<init>", "(FFFF)V"), 5, "23")
    ref(EVENT, ("<init>", "(FFFF)V"), 6, 181, f"{EVENT}.OIHRRRIICIHICCIICCICRICOCRIOOC:F")
    raw(EVENT, ("<init>", "(FFFF)V"), 10, "24")
    ref(EVENT, ("<init>", "(FFFF)V"), 11, 181, f"{EVENT}.IIIHRIICHIRCHHRCRIOIOHHRCICOCO:F")
    ref(EVENT, (ALPHA_GET, "()F"), 1, 180, f"{EVENT}.IIIHRIICHIRCHHRCRIOIOHHRCICOCO:F")
    ref(EVENT, (FOV_SET, "(F)V"), 2, 181, f"{EVENT}.OIHRRRIICIHICCIICCICRICOCRIOOC:F")
    raw(RENDER_EVENT, ("<init>", "(FFFF)V"), 1, "2324251704")
    ref(RENDER_EVENT, ("<init>", "(FFFF)V"), 6, 183, f"{EVENT}.<init>:(FFFF)V")
    for previous_pc, current_pc, getter_pc, lerp_pc in [(208, 212, 216, 219), (324, 328, 332, 335)]:
        ref(ZOOM, RENDER, previous_pc, 180, f"{ZOOM}.{PREVIOUS}:F")
        ref(ZOOM, RENDER, current_pc, 180, f"{ZOOM}.{CURRENT}:F")
        ref(ZOOM, RENDER, getter_pc, 182, f"{RENDER_EVENT}.{ALPHA_GET}:()F")
        ref(ZOOM, RENDER, lerp_pc, 184, f"{MATH}.lerp:(FFF)F")
    ref(ZOOM, RENDER, 236, 182, f"{RENDER_EVENT}.{FOV_SET}:(F)V")
    ref(ZOOM, RENDER, 339, 182, f"{RENDER_EVENT}.{FOV_SET}:(F)V")
    ref(ZOOM, RENDER, 97, 185, f"{SETTINGS}.bridge$getSmoothCamera:()Z")
    ref(ZOOM, RENDER, 102, 181, f"{ZOOM}.RCCRRROCCIIIROIIOOOROIHHCHCCIC:Z")
    ref(ZOOM, RENDER, 268, 180, f"{ZOOM}.RCCRRROCCIIIROIIOOOROIHHCHCCIC:Z")
    ref(ZOOM, RENDER, 271, 185, f"{SETTINGS}.bridge$setSmoothCamera:(Z)V")
    ref(ZOOM, FACTOR, 3, 180, f"{ZOOM}.active:Z")
    raw(ZOOM, FACTOR, 6, "990027")  # inactive skips interpolation to compensation @45
    ref(ZOOM, FACTOR, 31, 184, f"{MATH}.lerp:(FFF)F")
    raw(ZOOM, FACTOR, 77, "12056a45")  # external isZooming compensation: *4
    raw(MATH, ("lerp", "(FFF)F"), 0,
        "240c959b000723a70014240b969d000722a7000a22232266246a62ae")
    return assertions


def main():
    if "--inventory" in sys.argv:
        inventory = json.loads((OUT / "inventory.json").read_text(encoding="utf-8"))
        actual_paths = {p.relative_to(OUT).as_posix() for p in OUT.rglob("*") if p.is_file() and p.name != "inventory.json"}
        expected_paths = {item["path"] for item in inventory["files"]}
        assert actual_paths == expected_paths, "Inventory path-set mismatch"
        for item in inventory["files"]:
            assert file_sha(OUT / item["path"]) == item["sha256"], item["path"]
        print(json.dumps({"inventory": "PASS", "files": len(expected_paths),
                          "inventory_sha256": file_sha(OUT / "inventory.json")}, indent=2))
        return
    manifest = json.loads((OUT / "capture-manifest.json").read_text(encoding="utf-8"))
    capture_output_pins = []
    for item in manifest["carried_evidence"]:
        for path in [ROOT / item["source"], OUT / item["destination"]]:
            assert file_sha(path) == item["sha256"], str(path)
            capture_output_pins.append(str(path.relative_to(ROOT)))
    for item in manifest["new_commands"]:
        assert file_sha(OUT / item["output"]) == item["output_sha256"]
        capture_output_pins.append(item["output"])
    partial = manifest["partial_manifest"]
    assert file_sha(ROOT / partial["path"]) == partial["sha256"]
    capture_output_pins.append(partial["path"])
    verified_pins = []
    with zipfile.ZipFile(ROOT / "lunar-original.jar") as jar:
        classes = {}
        for pin in manifest["inputs"]:
            if "jar_entry" in pin:
                data = jar.read(pin["jar_entry"])
                actual = digest(data)
                cls = ClassFile(data)
                classes[cls.owner] = cls
            else:
                actual = file_sha(ROOT / pin["path"])
            assert actual == pin["sha256"], pin
            verified_pins.append({"input": pin.get("path", pin.get("jar_entry")), "sha256": actual})
    assertions = check(classes)
    mutations = []
    for label, owner, method, pc, replacement in [
        ("reject event arg2 changed to arg3", EVENT, ("<init>", "(FFFF)V"), 10, b"\x25"),
        ("reject smoothing coefficient .75 changed to .25", ZOOM, SMOOTH, 53, b"\x03"),
        ("reject interpolation getter replaced with FOV getter", ZOOM, RENDER, 218, b"\x67"),
        ("reject inactive factor branch target change", ZOOM, FACTOR, 8, b"\x26"),
        ("reject clamped lerp boundary branch change", MATH, ("lerp", "(FFF)F"), 3, b"\x9e"),
    ]:
        altered = copy.deepcopy(classes)
        method_data = altered[owner].methods[method]
        code = bytearray(method_data["code"])
        code[pc:pc+len(replacement)] = replacement
        method_data["code"] = bytes(code)
        try:
            check(altered)
        except AssertionError as error:
            mutations.append({"label": label, "status": "REJECTED", "reason": str(error)})
        else:
            raise AssertionError(f"Mutation was accepted: {label}")
    altered = copy.deepcopy(classes)
    altered[ZOOM].bootstraps[5]["arguments"][1] = altered[ZOOM].bootstraps[3]["arguments"][1]
    try:
        check(altered)
    except AssertionError as error:
        mutations.append({"label": "reject render callback rebound to reset callback", "status": "REJECTED", "reason": str(error)})
    else:
        raise AssertionError("Bootstrap mutation accepted")
    method_inventory = []
    for owner, method in [(ZOOM, ("<init>", "()V")), (ZOOM, SMOOTH), (ZOOM, RENDER),
                          (ZOOM, FACTOR), (ZOOM, DIVISOR), (ZOOM, RESET),
                          (EVENT, ("<init>", "(FFFF)V")), (EVENT, (FOV_GET, "()F")),
                          (EVENT, (ALPHA_GET, "()F")), (EVENT, (FOV_SET, "(F)V")),
                          (RENDER_EVENT, ("<init>", "(FFFF)V")), (MATH, ("lerp", "(FFF)F"))]:
        member = classes[owner].methods[method]
        method_inventory.append({"owner": owner, "name": method[0], "descriptor": method[1],
                                 "code_bytes": len(member["code"]), "code_sha256": digest(member["code"]),
                                 "code_attribute_sha256": digest(member["attributes"]["Code"]),
                                 "access": member["access"]})
    with (OUT / "evidence/zoom-event-reference-rows.csv").open(newline="", encoding="utf-8") as stream:
        rows = list(csv.DictReader(stream))
    reference_summary = {
        "selected_rows": len(rows),
        "direct_nested_render_event_constructor_callers": [row for row in rows if row["kind"] == "invoke" and row["target_owner"] == RENDER_EVENT and row["target_name"] == "<init>"],
        "direct_camera_sensitivity_getter_callers": [row for row in rows if row["kind"] == "invoke" and row["target_owner"] == ZOOM and row["target_name"] == "CCCCRCIOHCIRRORHHCRHRHRCCOCOOR"],
        "direct_zoom_factor_callers": [row for row in rows if row["kind"] == "invoke" and row["target_owner"] == ZOOM and row["target_name"] == FACTOR[0]],
        "scope": "existing complete static reference index filtered by exact owner; excludes reflection/external injection/runtime dispatch",
    }
    output = {"status": "PASS_STATIC_ORIGINAL_BYTE_ASSERTIONS", "positive_assertions": len(assertions),
              "negative_controls_rejected": len(mutations), "verified_input_pins": verified_pins,
              "verified_capture_output_paths": capture_output_pins,
              "assertions": assertions, "negative_controls": mutations, "method_inventory": method_inventory,
              "reference_summary": reference_summary, "target_execution": False, "network_used": False}
    (OUT / "verification.json").write_text(json.dumps(output, indent=2) + "\n", encoding="utf-8")
    print(json.dumps({"status": output["status"], "positive_assertions": len(assertions),
                      "negative_controls_rejected": len(mutations), "method_inventory": len(method_inventory),
                      "direct_nested_render_event_constructor_callers": len(reference_summary["direct_nested_render_event_constructor_callers"]),
                      "direct_camera_sensitivity_getter_callers": len(reference_summary["direct_camera_sensitivity_getter_callers"]),
                      "direct_zoom_factor_callers": len(reference_summary["direct_zoom_factor_callers"])}, indent=2))


if __name__ == "__main__":
    main()
