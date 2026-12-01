"""Check evidence operands/descriptors and emit a bounded handoff; target is never run."""
import hashlib
import json
from pathlib import Path
import re

OUT = Path(__file__).resolve().parent
EVIDENCE = OUT / "evidence"

def load(name):
    return json.loads((EVIDENCE / name).read_text(encoding="utf-8"))

inputs = load("inputs.json")
owners = inputs["owners"]
refs = load("selected-references.json")
methods = load("selected-methods.json")
audit = load("original-jar-audit.json")

def d(label):
    return "L" + owners[label] + ";"

def javap_methods(label):
    result = {}
    header = None
    current = None
    for number, line in enumerate((EVIDENCE / (label + ".javap.txt")).read_text(encoding="utf-8").splitlines(), 1):
        if re.match(r"^  \S.*[;{]$", line) and ("(" in line or "static {};" in line):
            header = line.strip()
            current = None
        desc = re.match(r"^    descriptor: (.+)$", line)
        if desc and header:
            name = header.split("(")[0].split()[-1]
            current = {"owner": owners[label], "name": name, "descriptor": desc[1], "header_line": number - 1, "instructions": {}}
            result[(name, desc[1])] = current
        instruction = re.match(r"^\s+(\d+):\s+([a-z][a-z0-9_]*)(.*)$", line)
        if instruction and current:
            current["instructions"][int(instruction[1])] = {"opcode": instruction[2], "operands": instruction[3].strip(), "line": number}
    return result

parsed = {k: javap_methods(k) for k in owners}
checks = []
sites = []

def site(label, name, descriptor, offset, opcode, operand_fragment, claim):
    method = parsed[label][(name, descriptor)]
    instruction = method["instructions"].get(offset)
    assert instruction, (label, name, descriptor, offset)
    assert instruction["opcode"] == opcode, instruction
    assert operand_fragment in instruction["operands"], instruction
    item = {"owner": owners[label], "method": name, "descriptor": descriptor, "offset": offset, "opcode": opcode, "operands": instruction["operands"], "evidence": f"evidence/{label}.javap.txt", "evidence_line": instruction["line"], "claim": claim}
    sites.append(item)
    checks.append({"check": f"{label}.{name}{descriptor}@{offset}", "passed": True})

enable = "HIHIOORROORIICRIHCRIIHRRHIRHOR"
cb = "CIOOHHCHIIHOOIIRRIIHHRCOICOIOC"
legacy_mapper = "(" + d("config-provider") + ")Ljava/lang/Boolean;"
external_mapper = "(" + d("external-shader") + ")Ljava/lang/Boolean;"
site("lighting", enable, "(Z)V", 4, "invokestatic", "OHHIIRHIHORROIHCOCCRIHCRRHRCHC:()Ljava/util/Optional;", "path A lookup")
site("lighting", enable, "(Z)V", 7, "invokedynamic", "#1:apply", "bootstrap 1 binds path A mapper")
site("lighting", enable, "(Z)V", 15, "iconst_0", "", "path A absent fallback false, boxed at 16 and orElse at 19")
site("lighting", enable, "(Z)V", 19, "invokevirtual", "java/util/Optional.orElse:", "path A absent fallback")
site("lighting", enable, "(Z)V", 31, "invokestatic", "ROHRORIOICHORHHHCRCIIRRHCCCOIR:(Ljava/lang/Class;)Ljava/util/Optional;", "path B exact-key lookup")
site("lighting", enable, "(Z)V", 34, "invokedynamic", "#2:apply", "bootstrap 2 binds path B mapper")
site("lighting", enable, "(Z)V", 42, "iconst_0", "", "path B absent fallback false")
site("lighting", enable, "(Z)V", 46, "invokevirtual", "java/util/Optional.orElse:", "path B absent fallback")
site("lighting", enable, "(Z)V", 57, "ifne", "64", "either true selects confirmation")
site("lighting", enable, "(Z)V", 61, "ifeq", "98", "both false selects direct apply boundary")
site("lighting", "CRIHCRIRROOHHOHCCHOCIICHHIRRHR", legacy_mapper, 1, "invokeinterface", "getConfig:()" + d("config"), "path A config getter")
site("lighting", "CRIHCRIRROOHHOHCCHOCIICHHIRRHR", legacy_mapper, 6, "invokeinterface", "hasShaders:()Z", "path A predicate")
site("lighting", "OOCOIOIHCHOOHHROIHHRIRHIOCCOHO", external_mapper, 1, "invokeinterface", "lunar$areShadersEnabledInConfig:()Z", "path B predicate begins with enabled-in-config")
site("lighting", "OOCOIOIHCHOOHHROIHHRIRHIOCCOHO", external_mapper, 6, "ifeq", "27", "disabled config short circuits pack query")
site("lighting", "OOCOIOIHCHOOHHROIHHRIRHIOCCOHO", external_mapper, 9, "ldc", "String (off)", "exact off sentinel")
site("lighting", "OOCOIOIHCHOOHHROIHHRIRHIOCCOHO", external_mapper, 12, "invokeinterface", "lunar$getShaderPack:()Ljava/lang/String;", "pack query")
site("lighting", "OOCOIOIHCHOOHHROIHHRIRHIOCCOHO", external_mapper, 17, "invokevirtual", "java/lang/String.equals:(Ljava/lang/Object;)Z", "literal receiver gives case-sensitive and null-safe comparison")
site("lighting", cb, "(ZLjava/lang/Boolean;)V", 32, "ifeq", "50", "captured path A wins if both predicates were true")
site("lighting", cb, "(ZLjava/lang/Boolean;)V", 35, "invokestatic", "OHHIIRHIHORROIHCOCCRIHCRRHRCHC", "path A provider is looked up again")
site("lighting", cb, "(ZLjava/lang/Boolean;)V", 46, "pop", "", "mapped disable boolean discarded")
site("lighting", cb, "(ZLjava/lang/Boolean;)V", 60, "invokevirtual", "java/util/Optional.ifPresent:", "path B absent at acceptance gives no-op disable")
site("lighting", cb, "(ZLjava/lang/Boolean;)V", 64, "invokevirtual", "ICHHHOIHICHIIICRIRCORHRCIIROOC:()V", "both success and absence proceed to apply helper on normal return")
site("lighting", "OOOIOHCCCRHHIIRHHIORRIOIRORICO", legacy_mapper, 6, "ldc", "String OFF", "path A disable sentinel differs from path B pack sentinel")
site("lighting", "OOOIOHCCCRHHIIRHHIORRIOIRORICO", legacy_mapper, 8, "invokeinterface", "setShaderPack:(Ljava/lang/String;)Z", "disable result boxed then discarded by caller")
site("lighting", cb, "(" + d("external-shader") + ")V", 2, "invokeinterface", "lunar$toggleShaders:(Z)V", "path B disable with iconst_0 at 1")
site("bridge-facade", "OHHIIRHIHORROIHCOCCRIHCRRHRCHC", "()Ljava/util/Optional;", 3, "invokestatic", "java/util/Optional.ofNullable:", "nullable field is presence source")
site("bridge-facade", cb, "(" + d("config-provider") + ")V", 1, "putstatic", "OHIHHCRIHHOROCHIIICHCRIRROORII:", "provider setter has no guard")
site("external-registry", cb, "(" + d("external-marker") + ")V", 6, "invokevirtual", "java/lang/Class.getInterfaces:", "register enumerates direct interfaces")
site("external-registry", cb, "(" + d("external-marker") + ")V", 40, "astore_1", "", "last matching direct interface retained")
site("external-registry", cb, "(" + d("external-marker") + ")V", 104, "invokeinterface", "java/util/Map.put:", "registration replaces value under selected exact interface key")
site("external-registry", "ROHRORIOICHORHHHCRCIIRRHCCCOIR", "(Ljava/lang/Class;)Ljava/util/Optional;", 4, "invokeinterface", "java/util/Map.get:", "lookup uses exact key")
site("external-registry", "ROHRORIOICHORHHHCRCIIRRHCCCOIR", "(Ljava/lang/Class;)Ljava/util/Optional;", 12, "invokestatic", "java/util/Optional.ofNullable:", "absent key gives empty Optional")
site("gecko-gate", "HCORIIHCICCOCIHRCIIHRRCHIOOORH", "()Z", 20, "invokeinterface", "lunar$areShadersEnabledInConfig:()Z", "visual helper uses same external predicate")
site("gecko-gate", "HCORIIHCICCOCIHRCIIHRRCHIOOORH", "()Z", 37, "invokeinterface", "lunar$getShaderPack:()Ljava/lang/String;", "visual helper applies exact off sentinel check")
render_desc = "(L" + owners["gecko-gate"].rsplit("/", 1)[0] + "/OOOIOHCCCRHHIIRHHIORRIOIRORICO;Lcom/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/OOOIOHCCCRHHIIRHHIORRIOIRORICO/HRIIORRRCCIIHRRIOHOHHIHROCIOHI;)L" + owners["gecko-gate"] + "$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;"
site("gecko-gate", cb, render_desc, 14, "invokestatic", "HCORIIHCICCOCIHRCIIHRRCHIOOORH:()Z", "external-active blocks compute branch at 17")
site("visual-gate-rrh", "IHHCRIICIIOHOROIIHOIIHHIOORIRI", "()Z", 100, "invokeinterface", "hasShaders:()Z", "config-active blocks inner compute capability tail")
site("visual-gate-cri", "IHHCRIICIIOHOROIIHOIIHHIOORIRI", "()Z", 81, "invokeinterface", "hasShaders:()Z", "sibling visual gate also uses config shader check")
guard_desc = "(Ljava/lang/Runnable;Ljava/lang/Runnable;Lcom/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/HRRIHIOIRHRCOCIHRHIRIHRROCOOHI;)Z"
site("external-shader", cb, guard_desc, 102, "invokeinterface", "java/lang/Runnable.run:()V", "server-rule branch runs first callback immediately")
site("external-shader", cb, guard_desc, 108, "ireturn", "", "server-rule branch returns true (intercepted)")
site("external-shader", cb, guard_desc, 207, "invokeinterface", "java/lang/Runnable.run:()V", "Lighting branch runs first callback immediately")
site("external-shader", cb, guard_desc, 213, "ireturn", "", "Lighting branch returns true (intercepted)")
site("external-shader", cb, guard_desc, 214, "iconst_0", "", "unblocked path returns false at 215")
site("external-shader", "lunar$isRenderingLevel", "()Z", 0, "iconst_1", "", "unrelated rendering-level default true is not a shader-enabled default")
site("worldedit-cui", "IHRRIHORRHOCOIOROOCIHROHHCOIRH", "(" + d("config-provider") + ")V", 6, "invokeinterface", "hasShaders:()Z", "WorldEdit CUI push helper checks only config provider")
site("worldedit-cui", "IHRRIHORRHOCOIOROOCIHROHHCOIRH", "(" + d("config-provider") + ")V", 28, "invokeinterface", "pushUseProgram:", "WorldEdit CUI program push boundary")
site("worldedit-cui", "CRHICOOOCRHRIIHHOHHCRHICHIHROC", "(" + d("config-provider") + ")V", 6, "invokeinterface", "hasShaders:()Z", "WorldEdit CUI pop helper checks only config provider")
site("worldedit-cui", "CRHICOOOCRHRIIHHOHHCRHICHIHROC", "(" + d("config-provider") + ")V", 22, "invokeinterface", "popProgram:()V", "WorldEdit CUI program pop boundary")

lighting_text = (EVIDENCE / "lighting.javap.txt").read_text(encoding="utf-8")
bootstrap_section = lighting_text.split("\nBootstrapMethods:\n", 1)[1].split("\nInnerClasses:", 1)[0]
bootstrap_expectations = {
    1: "CRIHCRIRROOHHOHCCHOCIICHHIRRHR:" + legacy_mapper,
    2: "OOCOIOIHCHOOHHROIHHRIRHIOCCOHO:" + external_mapper,
    3: cb + ":(ZLjava/lang/Boolean;)V",
    10: "OOOIOHCCCRHHIIRHHIORRIOIRORICO:" + legacy_mapper,
    11: cb + ":(" + d("external-shader") + ")V",
}
for number, expected in bootstrap_expectations.items():
    match = re.search(rf"^  {number}: .*?(?=^  \d+: |\Z)", bootstrap_section, re.MULTILINE | re.DOTALL)
    assert match and expected in match[0], (number, expected)
    checks.append({"check": f"Lighting bootstrap {number} exact implementation method handle", "passed": True})

registration = [r for r in refs if (r["target_owner"] == owners["bridge-facade"] and r["target_name"] == cb and r["target_descriptor"] == "(" + d("config-provider") + ")V") or (r["target_owner"] == owners["external-registry"] and r["target_name"] == cb and r["target_descriptor"] == "(" + d("external-marker") + ")V")]
assert registration == [], registration
checks.append({"check": "zero indexed invocation/handle operands to either provider registration method", "passed": True})
assert audit["class_count"] == 17432 and not audit["parse_failures"]
assert all(not entry["transitive_subtypes"] for entry in audit["interfaces"].values())
assert len(audit["shader_method_declarations"]) == 5
assert all(m["access"] == "0x0401" and not m["has_code"] for m in audit["shader_method_declarations"])
checks.append({"check": "all original class headers: four provider interface closures empty; five relevant named methods abstract with no Code", "passed": True})

decls = [m for m in methods if m["class"] in [owners[k] for k in ("config-provider", "config", "shader-commands", "external-shader")] and m["name"] in {"getConfig", "getShaders", "hasShaders", "setShaderPack", "lunar$areShadersEnabledInConfig", "lunar$getShaderPack", "lunar$toggleShaders", "lunar$setShaderPack"}]
for m in decls:
    assert m["has_code"] == "false", m
checks.append({"check": "relevant indexed bridge declarations have no default implementation", "passed": True})

summary = {"sites": sites, "declarations": decls, "provider_registration_operands": registration, "checks": checks, "passed": len(checks), "failed": 0}
(EVIDENCE / "verified-boundaries.json").write_text(json.dumps(summary, indent=2) + "\n", encoding="utf-8")

def boundary(label, name, descriptor, offsets):
    method = parsed[label][(name, descriptor)]
    assert all(offset in method["instructions"] for offset in offsets)
    return {"owner": owners[label], "method": name, "descriptor": descriptor, "offsets": offsets, "evidence": f"evidence/{label}.javap.txt"}

claims = [
    {"id": "two-original-predicates", "statement": "Lighting evaluates both paths before OR. Path A reads config.hasShaders; path B requires enabledInConfig and a pack unequal to exact (off). Both absence defaults are false; backend errors are not caught by these consumers.", "confidence": "HIGH_STATIC_CODE", "boundaries": [boundary("lighting", enable, "(Z)V", [4, 7, 12, 15, 19, 28, 29, 31, 34, 39, 42, 46, 55, 57, 61]), boundary("lighting", "CRIHCRIRROOHHOHCCHOCIICHHIRRHR", legacy_mapper, [1, 6, 11, 14]), boundary("lighting", "OOCOIOIHCHOOHHROIHHRIRHIOCCOHO", external_mapper, [1, 6, 9, 12, 17, 20, 27, 28, 31])], "source": {"path": "decompiled/render-complete/readable/" + owners["lighting"] + ".java", "lines": [47, 51]}},
    {"id": "nullable-config-provider", "statement": "Path A presence is a nullable static field, externally replaceable or clearable by an unguarded setter. The shader status has no interface default body.", "confidence": "HIGH_STATIC_CODE_AND_DECLARATIONS", "boundaries": [boundary("bridge-facade", "OHHIIRHIHORROIHCOCCRIHCRRHRCHC", "()Ljava/util/Optional;", [0, 3, 6]), boundary("bridge-facade", cb, "(" + d("config-provider") + ")V", [0, 1, 4])]},
    {"id": "external-key-registration", "statement": "External registration selects the last marker-compatible direct interface and stores under that exact Class key. Lighting's X.class lookup is Map.get followed by Optional.ofNullable; it does not discover classes or search assignable values.", "confidence": "HIGH_STATIC_CODE", "boundaries": [boundary("external-registry", cb, "(" + d("external-marker") + ")V", [6, 32, 40, 48, 70, 104]), boundary("external-registry", "ROHRORIOICHORHHHCRCIIRRHCCCOIR", "(Ljava/lang/Class;)Ljava/util/Optional;", [4, 9, 12, 15])]},
    {"id": "disable-priority-and-return", "statement": "Confirmation captures only A. A true wins over B and relooks up A, sets pack OFF, and discards the boolean result. Otherwise X is relooked up and toggled false through a void API. Empty lookup is a skipped disable; either normal branch continues to the existing apply helper. There is no cross-provider fallback or success recheck.", "confidence": "HIGH_STATIC_CODE_AND_BOOTSTRAPS", "boundaries": [boundary("lighting", enable, "(Z)V", [78, 79]), boundary("lighting", cb, "(ZLjava/lang/Boolean;)V", [32, 35, 43, 46, 47, 50, 52, 60, 64]), boundary("lighting", "OOOIOHCCCRHHIIRHHIORRIOIRORICO", legacy_mapper, [1, 6, 8, 13, 16]), boundary("lighting", cb, "(" + d("external-shader") + ")V", [1, 2, 7])]},
    {"id": "inverse-guard-return", "statement": "The external default conflict guard checks DISABLE_SHADERS before Lighting; true means intercepted/handled, with first Runnable invoked, while no conflict returns false. It is not a shader-status query. Concrete provider dispatch to this default remains unproved.", "confidence": "HIGH_STATIC_DEFAULT_CODE_ONLY", "boundaries": [boundary("external-shader", cb, guard_desc, [43, 51, 54, 61, 102, 107, 108, 111, 207, 212, 213, 214, 215])]},
    {"id": "visual-gate-consumers", "statement": "Gecko compute selection separately excludes X's config-plus-pack predicate and a nested capability gate's config-provider hasShaders predicate. WorldEdit CUI gates shader program operations through config-provider hasShaders alone.", "confidence": "HIGH_STATIC_CODE_NOT_ACTIVATION", "boundaries": [boundary("gecko-gate", "HCORIIHCICCOCIHRCIIHRRCHIOOORH", "()Z", [7, 20, 37, 42, 52, 53]), boundary("gecko-gate", cb, render_desc, [8, 14, 17, 44, 47, 48]), boundary("visual-gate-rrh", "IHHCRIICIIOHOROIIHOIIHHIOORIRI", "()Z", [77, 80, 83, 95, 100, 105, 108, 112, 113]), boundary("worldedit-cui", "IHRRIHORRHOCOIOROOCIHROHHCOIRH", "(" + d("config-provider") + ")V", [6, 11, 23, 28]), boundary("worldedit-cui", "CRHICOOOCRHRIIHHOHHCRHICHIHROC", "(" + d("config-provider") + ")V", [6, 11, 22])]},
    {"id": "backend-implementation-not-in-original-jar", "statement": "All 17432 original class headers parsed without failure. No original transitive subtype of config-provider, config, shader-commands or external-shader exists. Five relevant shader-method names have only public abstract declarations with no Code. No indexed symbolic invocation/handle operand calls either provider setter/registration method. Runtime transforms/reflection/additional artifacts are outside this claim.", "confidence": "HIGH_BOUNDED_ORIGINAL_JAR_AUDIT", "evidence": ["evidence/original-jar-audit.json", "evidence/selected-methods.json", "evidence/selected-references.json", "evidence/selected-inheritance.json", "evidence/verified-boundaries.json"]},
]
changed = sorted({p.relative_to(OUT).as_posix() for p in OUT.rglob("*") if p.is_file()} | {"result.json", "evidence/output-hashes.json"})
result = {
    "task": 37,
    "topic": "shader-bridge",
    "status": "STATIC_FLOW_RESOLVED_BACKEND_UNRESOLVED",
    "new_proof_obtained": True,
    "runtime_proof": False,
    "source_recovery_attempted": False,
    "admitted_identities_added": 0,
    "scope": "decompiled/agent45-wave2/37-shader-bridge/ only; original provider and consumer flow, excluding Task09 gamma/source helper implementation",
    "original_jar": {"path": "lunar-original.jar", "sha256": audit["jar_sha256"]},
    "claims": claims,
    "resolved_defaults": {"config_provider_absent": False, "external_provider_absent": False, "external_disabled_config": False, "external_enabled_exact_off_pack": False, "external_enabled_null_pack": True, "config_backend_disable_boolean": "ignored, including false", "external_disable_return_descriptor": "V", "both_predicates_true_disable_route": "config provider only", "provider_exception_to_false": False, "inverse_enable_guard_no_conflict": False, "inverse_enable_guard_handled_conflict": True},
    "unresolved_edges": [{"edge": "external or version-specific registration/transformation -> concrete config-provider/config/shader-commands/external-shader implementations", "methods": [{"owner": owners["config"], "name": "hasShaders", "descriptor": "()Z"}, {"owner": owners["external-shader"], "name": "lunar$areShadersEnabledInConfig", "descriptor": "()Z"}, {"owner": owners["external-shader"], "name": "lunar$getShaderPack", "descriptor": "()Ljava/lang/String;"}, {"owner": owners["shader-commands"], "name": "setShaderPack", "descriptor": "(Ljava/lang/String;)Z"}, {"owner": owners["external-shader"], "name": "lunar$toggleShaders", "descriptor": "(Z)V"}], "unknowns": ["concrete classes and backend brand/version", "backend field read and timing semantics", "actual boolean return values and exceptions", "toggle or pack change reload/save/lifecycle effects", "runtime wiring and default-method activation"], "next_action": "Inspect a supplied repository version-adapter/transform artifact that populates the exact setter/registration entry points; identify concrete Code before claiming Iris/OptiFine equivalence."}],
    "fabric_comparison": {"path": "fabric-mod/src/client/java/dev/renderhud/modules/lighting/LightingShaderIntegration.java", "active_lines": [13, 21], "disable_lines": [29, 37], "finding": "Single reflected IrisApi.isShaderPackInUse query and best-effort setter probes do not establish equivalence to the two original config/provider paths; original consumer errors are not converted to false.", "modified": False},
    "measurements": {"original_class_headers_parsed": audit["class_count"], "original_header_parse_failures": len(audit["parse_failures"]), "provider_interfaces_audited": len(audit["interfaces"]), "original_provider_subtypes": 0, "named_shader_method_declarations": len(audit["shader_method_declarations"]), "named_shader_method_code_bodies": 0, "indexed_registration_operands": len(registration), "retained_methods": len(methods), "retained_references": len(refs), "retained_inheritance": len(load("selected-inheritance.json")), "javap_owners": len(owners), "static_checks_passed": len(checks), "static_checks_failed": 0, "instruction_sites_checked": len(sites), "bootstrap_handles_checked": len(bootstrap_expectations), "changed_files": len(changed)},
    "validation": {"kind": "static evidence consistency only", "command": "py decompiled/agent45-wave2/37-shader-bridge/verify_evidence.py", "details": "evidence/verified-boundaries.json", "target_executed": False, "compiler_invoked": False, "strict_roundtrip": "not attempted"},
    "commands": {"cwd": "D:/projects/Lunar-client-crack", "successful_main": ["py --version", "py decompiled/agent45-wave2/37-shader-bridge/gather_evidence.py", "py decompiled/agent45-wave2/37-shader-bridge/verify_evidence.py"], "gather_passes": 2, "javap_argv_and_exit_codes": "evidence/commands.json", "initial_failed_launcher": {"command": "python decompiled/agent45-wave2/37-shader-bridge/gather_evidence.py", "exit_code": 1, "reason": "unconfigured Windows Store python alias; py launcher used successfully"}},
    "tools": {"python": inputs["python"], **inputs["versions"]},
    "input_manifest": "evidence/inputs.json",
    "output_manifest": "evidence/output-hashes.json",
    "changed_files": ["decompiled/agent45-wave2/37-shader-bridge/" + name for name in changed],
    "shared_edits": False,
    "network_used": False,
    "nested_agents_used": False,
    "caveats": ["Static original-bytecode facts do not establish runtime reachability, transformed hierarchy or GPU behavior.", "No concrete external/version adapter body was recovered; no brand/version-equivalence claim is made.", "Only repository research inputs were read; no client, native library, service, credentials or real profile data was executed or accessed.", "Task09 gamma ownership/restoration and confirmation-screen lifecycle were not implemented or duplicated."]
}
(OUT / "result.json").write_text(json.dumps(result, indent=2) + "\n", encoding="utf-8")
output_hashes = [{"path": p.relative_to(OUT).as_posix(), "sha256": hashlib.sha256(p.read_bytes()).hexdigest(), "bytes": p.stat().st_size} for p in sorted(OUT.rglob("*")) if p.is_file() and p.name != "output-hashes.json"]
(EVIDENCE / "output-hashes.json").write_text(json.dumps(output_hashes, indent=2) + "\n", encoding="utf-8")
print(json.dumps({"passed": len(checks), "failed": 0, "checked_instruction_sites": len(sites), "bootstrap_handles_checked": len(bootstrap_expectations), "registration_operands": len(registration), "abstract_declarations": len(decls), "changed_files": len(changed), "result": str(OUT / "result.json")}, indent=2))
