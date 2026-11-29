"""Assemble the owned contract from the completed, bounded inert capture.

This does not recapture classes, compile sources, invoke an oracle, or execute Java.
Source descriptions and typed dependency meanings are reviewed assertions, not
automatically recovered semantics. Instruction and excerpt bindings are checked.
"""
import argparse
import copy
import json
from pathlib import Path
from audit import file_sha, require, sha, validate_schema, MAX_JSON

HERE = Path(__file__).resolve().parent
ROOT = HERE.parents[2]
PREFIX = HERE.relative_to(ROOT).as_posix()
E = HERE / "evidence"
CATALOG = json.loads((E / "catalog-extended.json").read_text(encoding="utf-8"))
CLASSES = {c["alias"]:c for c in json.loads((E / "selected-bytecode-extended.json").read_text(encoding="utf-8"))}
INPUTS = copy.deepcopy(CATALOG["inputs"])
parser=argparse.ArgumentParser()
parser.add_argument("--replace-contract-sha256")
ARGS=parser.parse_args()
if ARGS.replace_contract_sha256:
    require((HERE/"contract.json").is_file() and file_sha(HERE/"contract.json")==ARGS.replace_contract_sha256,
            "owned assembly changed before refresh")


def save(relative, value):
    path = HERE / relative
    require(not path.exists() or ARGS.replace_contract_sha256,
            "refuse to overwrite assembled artifact without measured refresh: " + relative)
    path.parent.mkdir(parents=True,exist_ok=True)
    text = json.dumps(value,indent=2,ensure_ascii=True) + "\n"
    require(len(text.encode()) <= MAX_JSON,"assembled JSON size bound")
    path.write_text(text,encoding="utf-8")


def pin(path):
    name = path.relative_to(ROOT).as_posix()
    if not any(i["path"] == name for i in INPUTS):
        INPUTS.append({"path":name,"sha256":file_sha(path)})
    return name


def source(alias, needle, count=1):
    # Nested/synthetic methods retain their top-level source snapshot.
    alias = {"Combined":"Coordinates","ChildPaint":"CoordinateChild",
             "MigrationRegistry":"Migration"}.get(alias,alias)
    path = E / "source" / (alias + ".java.txt")
    lines = path.read_text(encoding="utf-8").splitlines()
    hits = [n for n,line in enumerate(lines) if needle in line]
    require(hits, "source anchor absent: " + alias + " " + needle)
    lo = hits[0]
    hi = min(lo+count,len(lines))
    return {"path":pin(path),"startLine":lo+1,"endLine":hi,
            "textSha256":sha(("\n".join(lines[lo:hi])+"\n").encode("utf-8"))}


def wid(alias,index):
    return alias + ".m" + str(index).zfill(2)


# Whole methods, including the large combined painter and registry constructor set.
# Ordinals are only stable assembly selectors; identity is owner/name/descriptor/hash.
SELECTION = {
    "FPS":"all", "Coordinates":"all", "Combined":"all",
    "CoordinateChild":"all", "ChildPaint":"all", "BiomeChild":"all", "DirectionChild":"all",
    "HudRenderer":"all", "TypedHud":"all", "HudContract":"all", "SizeLimits":"all", "Anchor":[2,3,9],
    "NativeBase":[0,1,3,4,5,6,7,9,10,11,12,13,14,15,16,17,18,19,20,22,26,27,28,29,30,31,59,60,61,62,63,64,65,66,67,68,69,70],
    "NativeContract":"all", "EnabledContract":"all", "EnabledStorage":"all", "Scope":"all",
    "LifecycleStage":"all", "BiomeResource":"all", "Keybind":"all", "KeyValue":[0,4,13,14,15],
    "EventBus":[0,1,2,3,5,6,7,11,12,18,19,23,24,26,30,31,32,33,34,35,36,37],
    "Migration":[0,1,2,3,4,12,17], "MigrationRegistry":"all", "BracketMigration":"all",
    "ApolloAdapter":"all", "ApolloFps":[1], "ApolloCoordinates":[1], "Registry":list(range(12)),
    "Manager":"all", "Store":"all", "MathHelper":[5,9],
    "SettingValue":[0,1,11,26,29,30,32,33,34,40,41,42,55,72], "BooleanSetting":"all",
    "OverrideContract":"all", "EnabledOverride":"all", "ScopeContract":"all", "ApolloBroadcast":"all",
}
WITNESSES = []
for alias,selection in SELECTION.items():
    c = CLASSES[alias]
    for index in range(len(c["methods"])) if selection == "all" else selection:
        m = c["methods"][index]
        if not m.get("instructions"):
            continue
        w = {"id":wid(alias,index),"owner":c["owner"],"method":m["name"],
             "descriptor":m["descriptor"],"fullMethod":True,"codeSha256":m["codeSha256"],
             "methodFacts":{k:m[k] for k in ["access","maxStack","maxLocals","handlers","attributes","codeAttributes"]},
             "instructions":m["instructions"]}
        if any(i["op"] == "invokedynamic" or i.get("operand",{}).get("kind") == "dynamicConstant"
               for i in m["instructions"]):
            w["bootstraps"] = c["bootstraps"]
        WITNESSES.append(w)
BY_ID = {w["id"]:w for w in WITNESSES}


def site(alias,index,pc=None,match=None,op=None):
    w = BY_ID[wid(alias,index)]
    hits = [i for i in w["instructions"]
            if (pc is None or i["pc"] == pc) and (op is None or i["op"] == op)
            and (match is None or match in json.dumps(i,ensure_ascii=True))]
    require(hits,"instruction site absent: " + w["id"] + " " + str((pc,match,op)))
    ins = hits[0]
    return {"witnessId":w["id"],"pc":ins["pc"],"instruction":ins}


FACTS = []
EDGES = []


def fact(identity,text,sites,refs,extra=()):
    FACTS.append({"id":identity,"statement":text,"evidence":"STATIC",
                  "witnessIds":list(dict.fromkeys([s["witnessId"] for s in sites]+list(extra))),
                  "sites":sites,"sourceRefs":refs,"runtimeProven":False})


def edge(identity,kind,from_,to,text,sites,refs):
    EDGES.append({"id":identity,"kind":kind,"from":from_,"to":to,"statement":text,
                  "evidence":"STATIC","witnessIds":list(dict.fromkeys(s["witnessId"] for s in sites)),
                  "sites":sites,"sourceRefs":refs,"runtimeProven":False})


fact("registration","Registry set assembly contains FPS and Coordinates construction; returned set and manager filtering/initialization are static paths, not startup execution.",
     [site("Registry",1,38),site("Registry",1,42),site("Registry",1,170),site("Registry",1,174),site("Manager",2,op="invokevirtual")],
     [source("Registry","OOOCIICRRROIHORCROOOOOIRIHCHRO()",6),source("Manager","set.removeIf",4)])
fact("fps-creation","FPS calls NativeBase(false), installs reverseOrder=false, returns ID FPS, attaches a typed HUD at (70,46) TOP_LEFT with size tuple (10,18,22,50,56,62) and a Boolean2ObjectFunction string callback.",
     [site("FPS",0,1),site("FPS",0,12),site("FPS",0,26),site("FPS",0,30),site("FPS",1,0),site("FPS",0,op="invokedynamic")],
     [source("FPS","super(false)",3),source("FPS",'return "FPS"')],extra=[wid("FPS",3)])
fact("fps-value","FPS string callback (Z)Ljava/lang/String; reads bridge$getDebugFPS and formats reverse order; it is not a Consumer event callback. Preview argument alone does not establish a fixed FPS sample.",
     [site("FPS",3,match="bridge$getDebugFPS"),site("FPS",0,op="invokedynamic")],
     [source("FPS","bridge$getDebugFPS",2)])
fact("coordinates-creation","Coordinates calls NativeBase(true), returns COORDINATES, attaches Combined at (10,24) TOP_LEFT, and acquires a biome resource. Constructors create X,Y,Z,C,Biome,Direction; declared child list is X,Y,Z,C,Direction,Biome.",
     [site("Coordinates",0,1),site("Coordinates",0,292),site("Coordinates",0,304),site("Coordinates",2,op="invokestatic"),site("Combined",0,op="ldc")],
     [source("Coordinates","super(true)",3),source("Coordinates","return List.of"),source("Combined","super(10.0f, 24.0f")])
fact("enabled-precedence","NativeBase caches effective enabled: disabled parent wins, then context/provider eligibility, then present enabled override, then NativeContract configured/default state. Scope activation is a separate transition.",
     [site("NativeBase",5,match="isEnabled"),site("NativeBase",5,match="IHOORRIHIRHRHOIOOOICHRCOIHIIRH"),site("NativeContract",1,op="invokeinterface")],
     [source("NativeBase","public final void updateEnabled()",24),source("Scope","boolean bl5 =",11)])
fact("initialization","NativeBase initialization advances INITIALIZED, OPTIONS_INITIALIZED and (for nonempty children) CHILDREN_INITIALIZED; initializes option state, keybind hooks and child resources. Constructor stage is CONSTRUCTOR.",
     [site("NativeBase",0,match="CONSTRUCTOR"),site("NativeBase",7,op="invokedynamic"),site("NativeBase",65,match="INITIALIZED"),site("NativeBase",63,match="OPTIONS_INITIALIZED"),site("NativeBase",61,match="CHILDREN_INITIALIZED")],
     [source("NativeBase","public void IIHCOCOHCHCHRHIROHOOORIROOORRH()",27)])
fact("scope-transitions","Scope changes active state only when requested enabled, local condition and ancestor scope permit it; activation starts resources, subscribes callbacks, runs enable and one-time hooks; deactivation stops resources and unregisters callbacks, with child propagation.",
     [site("Scope",3,match="RIRHHOCHICIOROCRROOOHROROOHOIC"),site("Scope",3,match="OIOHHCOCCIIHCCCOIOIIRCRHICCHCO"),site("Scope",7,match="OOCOIOIHCHOOHHROIHHRIRHIOCCOHO"),site("Scope",8,op="invokevirtual")],
     [source("Scope","boolean bl5 =",17),source("Scope","protected void RIRHHOCHICIOROCRROOOHROROOHOIC()",20)])
fact("hud-static-bindings","HudRenderer <clinit> contains two event Class/Consumer bindings to the same static render callback. Neither FPS nor Coordinates adds direct render-event bindings here. Linkage, registration execution and actual dispatch remain open.",
     [site("HudRenderer",33,op="invokedynamic"),site("HudRenderer",33,op="invokestatic"),site("HudRenderer",24,match="isEnabled")],
     [source("HudRenderer","static {",4)])
fact("hud-dispatch-paint","Shared render callback checks debug/context/editor/world/replay state, enabled modules and children, component/event-layer predicates; paint helper orders push, scale, position from event dimensions, component paint, pop. No exception-safe pop is inferred.",
     [site("HudRenderer",24,match="isEnabled"),site("HudRenderer",31,match="isEnabled"),site("HudRenderer",25,match='"name": "push"'),site("HudRenderer",25,match='"name": "scale"'),site("HudRenderer",25,match='"name": "pop"')],
     [source("HudRenderer","private static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC",13),source("HudRenderer","oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.push()",5)])
fact("coordinate-gates","Combined rejects individual mode and disallowed chat visibility, then accepts any enabled child; when no child is enabled it writes dimensions (0,0). ChildPaint requires individual mode and allowed chat visibility. Shared HUD/module gates still apply.",
     [site("Combined",3,op="ifeq"),site("Combined",3,match="OHICCRROROHOORIOHHOIHIHHIRCOHC"),site("ChildPaint",1,op="ifne")],
     [source("Coordinates","public boolean CCHCCRIHHCROOCROOIHHOOORCOOHIO(boolean bl)",13),source("CoordinateChild","public boolean CCHCCRIHHCROOCROOIHHOOORCOOHIO(boolean bl)",10)])
fact("coordinate-providers","Display X/Z use player positions, display Y uses bounding-box minY, C is unculled/maximum renderer counts. Combined yaw reads render-view entity with player fallback; individual Direction uses player yaw. Preview constants are fixtures, not observed game values.",
     [site("Combined",1,match="bridge$getMinY"),site("Combined",1,match="bridge$getRenderViewEntity"),site("Coordinates",16,match="bridge$getUnculledRenderCount"),site("Coordinates",18,match="bridge$getMinY"),site("DirectionChild",11,match="bridge$getRotationYaw")],
     [source("Coordinates","bridge$getBoundingBox().bridge$getMinY()"),source("Coordinates","double d6 =",2),source("DirectionChild","bridge$getRotationYaw"),source("Coordinates","int n2 = this.mc",2)])
fact("coordinate-numeric-conversion","Decimal display is Java (int)(d*100.0)/100.0 then String.valueOf; integer helper casts and conditionally subtracts one. Do not generalize to mathematical floor for extreme/nonfinite inputs. Yaw wraps then indexes eight compass directions after offset/remainder/division.",
     [site("Coordinates",6,op="d2i"),site("Coordinates",6,op="ddiv"),site("MathHelper",5,op="d2i"),site("Coordinates",7,op="drem"),site("MathHelper",9,op="frem")],
     [source("Coordinates","int n = (int)(d * 100.0)",4),source("MathHelper","public static int ORHCIRRHIIIOHOCOOIOIRORIOCCICR",4),source("Coordinates",'String[] stringArray =',5)])
fact("copy-input","copyCoords defaults KEY_NONE, installs a Runnable after two key flags; callback returns on an unnamed context predicate or absent world helper. Copies position X/Y/Z with Java int casts using X: %s Y: %s Z: %s and emits a success notification. Platform clipboard and input delivery remain unresolved.",
     [site("Coordinates",0,175),site("Coordinates",3,op="invokedynamic"),site("Coordinates",11,match="bridge$getPosY"),site("Coordinates",11,op="d2i"),site("Coordinates",11,match="Copied coordinates")],
     [source("Coordinates",'"copyCoords"'),source("Coordinates","this.RROHRRRCCORHOHCRROIORORHCORCIO.HOICCCCOIRIRROHOIIRIICOICROOIO",10)])
fact("native-persistence","NativeBase loads/saves priority-ordered configurable resources. Manager migrates before module load, defaults absent root version to zero, catches per-module exceptions and records LOADED_CONFIG; changed migration triggers force-save. Outer load completion covers parents/children even when no file exists. close requests save.",
     [site("Manager",10,op="invokestatic"),site("Manager",10,match="LOADED_CONFIG"),site("Manager",12,op="invokevirtual"),site("NativeBase",29,op="invokevirtual"),site("NativeBase",28,op="invokevirtual"),site("Store",4,match="exists")],
     [source("Manager","public void load(JsonObject",23),source("Manager","boolean bl = OOOIOHCCCRHHIIRHHIORRIOIRORICO.super",6),source("Manager","public void close()",3),source("NativeBase","public void load(JsonObject",4)])
fact("setting-backing-versus-effective","SettingValue.get reads an optional effective override with backing value fallback. Serialization and isDefault compare the backing value against getDefaultValue, while missing/null load and reset pass the default into the setter. Codec and generated serializer callback behavior remains outside the closed contract.",
     [site("SettingValue",26,match="IHOORRIHIRHRHOIOOOICHRCOIHIIRH"),site("SettingValue",29,match='"name": "value"'),site("SettingValue",30,match="getDefaultValue"),site("SettingValue",33,match="getDefaultValue"),site("SettingValue",34,match='"name": "value"')],
     [source("SettingValue","public T get()",4),source("SettingValue","if (!Objects.equals(this.value",3),source("SettingValue","public void reset()",7),source("SettingValue","public void load(JsonObject",5)])
fact("recording-versus-disk-server","NativeBase setting listener records a serialized module snapshot plus version into the recording map only behind eligibility/client/isRecording guards. Input/action hook records module ID, setting ID and two flags. Store has a separate unnamed-context write suppression branch with an explicit store exception. These recording hooks are distinct from disk save and SERVER overrides; replay application is unresolved.",
     [site("NativeBase",9,match="isRecording"),site("NativeBase",9,match='"string": "version"'),site("NativeBase",9,match='"name": "put"'),site("NativeBase",10,match="isRecording"),site("Store",6,match="HIHOORCRIIHRIRIOCOCCOCIHIICCIC")],
     [source("NativeBase","private void RHRIIIOICIOOICOHOIHHIIRORHORIR(Object object)",16),source("NativeBase","private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(COIRICIRIIORIRCORHOHICHOHHHRHO",16),source("Store","default public void RCCCHHOIROHHRCCHROIRHCOCCCOICO",9)])
fact("hud-persistence","Disk HUD x/y are raw floats; absent/null x/y load as zero and absent/unrecognized position falls back to constructor anchor. Metadata export uses x/y multiplied by two. Scale is an independently persisted option.",
     [site("HudRenderer",20,op="fmul"),site("HudRenderer",21,match='"string": "x"'),site("HudRenderer",22,match="fromId")],
     [source("HudRenderer","jsonObject.addProperty(\"x\", Float.valueOf(this.getX() * 2.0f))",2),source("HudRenderer","public void load(JsonObject",5),source("HudRenderer",'jsonObject.addProperty("x", Float.valueOf(this.x))',5)])
fact("bracket-migration","Selected migration adds missing bracketColor from nonnull options.labelColor for CoordinateChild, otherwise options.textColor for a native module with typed HUD. Existing bracketColor wins; getAsJsonObject is retained rather than generalized to arbitrary JSON values. Full version chain remains open.",
     [site("BracketMigration",1,match='"string": "labelColor"'),site("BracketMigration",1,match='"string": "textColor"'),site("BracketMigration",1,match='"string": "bracketColor"'),site("BracketMigration",1,match="getAsJsonObject")],
     [source("BracketMigration","if (object instanceof",8)])
fact("apollo-namespaces","Apollo module selection compares UPPER_UNDERSCORE to LOWER_HYPHEN; setting IDs map LOWER_CAMEL to LOWER_HYPHEN. Native key copyCoords/mode and child settings are not automatically exported option declarations; the two holders define the exact reviewed public path set.",
     [site("ApolloAdapter",25,match="UPPER_UNDERSCORE"),site("ApolloAdapter",20,match="LOWER_CAMEL"),site("SettingValue",11,match="LOWER_HYPHEN"),site("ApolloFps",1,match='"string": "reverse-order"')],
     [source("ApolloAdapter","string.equalsIgnoreCase(CaseFormat.UPPER_UNDERSCORE"),source("ApolloAdapter","String string2 = CaseFormat.LOWER_CAMEL"),source("SettingValue","CaseFormat.LOWER_CAMEL")])
fact("apollo-server-overrides","Incoming enabled options route to SERVER enabled override; other options traverse children/settings, skip the explicit exclusion predicate, clear SERVER on null, otherwise parse to Optional and apply only if present. This is an inbound local path, not a proven network transaction.",
     [site("ApolloAdapter",12,match="SERVER"),site("ApolloAdapter",14,match="SERVER"),site("ApolloAdapter",14,match="ifPresent"),site("ApolloAdapter",20,match="OOCCOOOHIOORRRIICRHCIHCRHOCOHC")],
     [source("ApolloAdapter","private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Object object,",9),source("ApolloAdapter","if (string2.equalsIgnoreCase(\"ENABLED\"))",5)])
fact("enabled-override-restoration","EnabledOverride saves prior configured state on first override, chooses effective map entry, calls setEnabled for active override, restores saved state when cleared, then updates module and child enabled state. Enum-map priority and external predicates are not runtime-proven. An override can touch configured enabled state.",
     [site("EnabledOverride",1,match="setEnabled"),site("EnabledOverride",1,match="IROOROOICIHOORROOORCCORIIHHHHC"),site("EnabledOverride",2,match="updateEnabled")],
     [source("EnabledOverride","if (this.IROOROOICIHOORROOORCCORIIHHHHC == null)",4),source("EnabledOverride","if (bl2 ==",10)])
fact("apollo-broadcast-gates","Outbound status requires nonnull world/client/module ID/option container, connection eligibility, an unnamed context gate and a declared status option. wrapValue ClassCastException is logged; successful local construction sends ConfigurableSettings for mod_setting. Full status export filters defaults and unsupported settings. Transport/async option loading remain open.",
     [site("ApolloBroadcast",3,match="wrapValue"),site("ApolloBroadcast",3,match="sendPacket"),site("ApolloBroadcast",4,match="isDefault"),site("ApolloBroadcast",12,op="invokedynamic")],
     [source("ApolloBroadcast","Value value;",38),source("ApolloBroadcast",'setApolloModule("mod_setting")',2),source("ApolloBroadcast","static {",4)])

edge("registry-fps","constructs","Registry","FPS","Registry construction call site, not startup proof.",[site("Registry",1,42)],[source("FPS","super(false)")])
edge("registry-coordinates","constructs","Registry","Coordinates","Registry construction call site, not startup proof.",[site("Registry",1,174)],[source("Coordinates","super(true)")])
for alias in ["FPS","Coordinates"]:
    edge(alias.lower()+"-base","inherits",alias,"NativeBase","Selected constructor invokes native superclass initializer.",[site(alias,0,op="invokespecial")],[source(alias,"super(")])
    edge(alias.lower()+"-hud","attaches",alias,"TypedHud" if alias == "FPS" else "Combined","Module installs the HUD component under its component key.",[site(alias,0,match="OIRHRHHCOOIOCRHOOCIHOOOROCHOIO")],[source(alias,"this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CRHICOOOCRHRIIHHOHHCRHICHIHROC.OIRHRHHCOOIOCRHOOCIHOOOROCHOIO")])
edge("coordinate-child-creation","constructs","Coordinates","CoordinateChild/BiomeChild/DirectionChild","Six child factories and separate declared order.",[site("Coordinates",0,220),site("Coordinates",0,292),site("Coordinates",0,304)],[source("Coordinates",'"X", () ->',10)])
edge("biome-resource","declaresResource","Coordinates","BiomeResource","Resource acquisition is recorded; provider initialization is not proven.",[site("Coordinates",0,match=CLASSES["BiomeResource"]["owner"]),site("NativeBase",22,op="invokestatic")],[source("Coordinates","ICCHIHHHIIOCIIHRICHICHHHCCRHOI =")])
edge("hud-render-subscriptions","registersCallback","HudRenderer","EventBus","Two static Class/lambda render bindings.",[site("HudRenderer",33,op="invokedynamic"),site("HudRenderer",33,op="invokevirtual")],[source("HudRenderer","static {",4)])
edge("scope-subscriptions","registersCallback","Scope","EventBus","Scope activation adds its stored event consumers; deactivation unregisters.",[site("Scope",7,match="priority"),site("Scope",8,op="invokevirtual")],[source("Scope","protected void RIRHHOCHICIOROCRROOOHROROOHOIC()",20)])
edge("effective-state","guards","NativeBase","FPS/Coordinates/children","Parent/context/override/configured precedence.",[site("NativeBase",5,match="isEnabled")],[source("NativeBase","public final void updateEnabled()",24)])
edge("scope-lifecycle","transitions","EnabledContract","Scope","Configured enabled transition updates module and scope.",[site("EnabledContract",6,match="updateEnabled")],[source("Manager","public static void HRIOHIIRHHRHHCRORHHIIIICCRRICC",13)])
edge("combined-mode-gate","guards","Combined","Coordinates combined paint","Individual/chat/any-child predicate.",[site("Combined",3,op="ifeq")],[source("Coordinates","public boolean CCHCCRIHHCROOCROOIHHOOORCOOHIO(boolean bl)",13)])
edge("child-mode-gate","guards","ChildPaint","Coordinates individual paint","Opposite mode predicate and chat guard.",[site("ChildPaint",1,op="ifne")],[source("CoordinateChild","public boolean CCHCCRIHHCROOCROOIHHOOORCOOHIO(boolean bl)",10)])
edge("render-providers","readsProvider","FPS/Combined/DirectionChild","Minecraft bridges","Debug FPS, bounding-box Y and yaw/count call boundaries.",[site("FPS",3,match="bridge$getDebugFPS"),site("Combined",1,match="bridge$getMinY"),site("DirectionChild",11,match="bridge$getRotationYaw")],[source("Coordinates","double d6 ="),source("FPS","bridge$getDebugFPS")])
edge("copy-input-gate","guards","Keybind/Coordinates","clipboard callback","Selected input helpers and callback body; full dispatcher is outside scope.",[site("Coordinates",11,op="ifeq"),site("Keybind",18,op="invokevirtual")],[source("Coordinates","this.RROHRRRCCORHOHCRROIORORHCORCIO.HOICCCCOIRIRROHOIIRIICOICROOIO",10)])
edge("config-resources","persists","NativeBase","priority-ordered configurable resources","Module serialization/load delegates to resources.",[site("NativeBase",28,op="invokevirtual"),site("NativeBase",29,op="invokevirtual")],[source("NativeBase","public void load(JsonObject",4)])
edge("recording-snapshots","persists","NativeBase","recording map/action recorder","Guarded recording snapshots and input records, separate from disk and SERVER overrides.",[site("NativeBase",9,match="isRecording"),site("NativeBase",10,match="isRecording")],[source("NativeBase","private void RHRIIIOICIOOICOHOIHHIIRORHORIR(Object object)",16)])
edge("config-store","persists","Manager","Store","Manager calls file loader and save-on-close.",[site("Manager",7,match="IOHICCCIICRHRCRRRHROIHCOCIOICI"),site("Manager",12,op="invokevirtual")],[source("Manager","public void close()",3)])
edge("config-migration","migrates","Manager/Migration","BracketMigration","Migration-before-load and selected bracket-color transformation; full chain is unresolved.",[site("Manager",10,op="invokestatic"),site("BracketMigration",1,match='"string": "bracketColor"')],[source("Manager","public void load(JsonObject",4),source("BracketMigration","if (object instanceof",8)])
edge("hud-config","persists","HudRenderer","JSON HUD layout","Raw disk coordinates and separate doubled metadata export.",[site("HudRenderer",20,op="fmul"),site("HudRenderer",21,match='"string": "x"')],[source("HudRenderer",'jsonObject.addProperty("x", Float.valueOf(this.x))',5)])
edge("server-setting-override","overrides","ApolloAdapter","setting/child SERVER overrides","Null-clear or parse-and-apply.",[site("ApolloAdapter",14,match="SERVER")],[source("ApolloAdapter","private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Object object,",9)])
edge("server-enabled-override","overrides","ApolloAdapter","EnabledOverride","Enabled override can temporarily mutate configured enabled and restore prior value.",[site("ApolloAdapter",12,match="SERVER"),site("EnabledOverride",1,match="setEnabled")],[source("EnabledOverride","if (bl2 ==",10)])
edge("status-broadcast","broadcasts","ApolloBroadcast","ConfigurableSettings sendPacket boundary","Guarded local send call; no transport delivery claim.",[site("ApolloBroadcast",3,match="sendPacket")],[source("ApolloBroadcast",'setApolloModule("mod_setting")',2)])

SETTINGS = []


def setting(identity,namespace,key,type_,default,refs,bindings=(),symbols=(),extra=(),note="",**properties):
    ws = list(dict.fromkeys([b["witnessId"] for b in list(bindings)+list(symbols)] + list(extra)))
    SETTINGS.append({"id":identity,"namespace":namespace,"key":key,"type":type_,"default":default,
                     **properties,"evidence":"SOURCE_AND_PINNED_BYTECODE","witnessIds":ws,
                     "literalBindings":list(bindings),"symbolBindings":list(symbols),"sourceRefs":refs,
                     "note":note})


def bind(alias,index,pc,prop="default"):
    return {"witnessId":wid(alias,index),"pc":pc,"property":prop}


def symbol(alias,index,pc,prop,operand_prop):
    return {**bind(alias,index,pc,prop),"operandProperty":operand_prop}


setting("native.fps.enabled","native.FPS","enabled","Boolean",False,[source("FPS","super(false)")],
        [bind("FPS",0,1)],extra=[wid("EnabledStorage",0)],note="Constructor argument flows into enabled storage; effective cache has additional gates.")
setting("native.fps.reverseOrder","native.FPS","reverseOrder","Boolean",False,[source("FPS",'"reverseOrder"')],
        [bind("FPS",0,12)],symbols=[symbol("FPS",0,10,"key","string")])
setting("native.coordinates.enabled","native.COORDINATES","enabled","Boolean",True,[source("Coordinates","super(true)")],
        [bind("Coordinates",0,1)],extra=[wid("EnabledStorage",0)])
for key,pc,value in [("showWhileTyping",25,True),("textShadow",42,True),("background",59,True),("border",76,False),
                     ("moveChildrenIndividually",191,False),("decimalCoordinates",208,False)]:
    setting("native.coordinates."+key,"native.COORDINATES",key,"Boolean",value,[source("Coordinates",'"'+key+'"')],
            [bind("Coordinates",0,pc)],symbols=[symbol("Coordinates",0,pc-2,"key","string")])
setting("native.coordinates.borderThickness","native.COORDINATES","borderThickness","Float",0.5,
        [source("Coordinates",'"borderThickness"')],[bind("Coordinates",0,93),bind("Coordinates",0,98,"min"),bind("Coordinates",0,103,"max")],min=0.5,max=3.0)
for key,pc,value in [("backgroundColor",122,0x6F000000),("borderColor",140,-1627389952)]:
    setting("native.coordinates."+key,"native.COORDINATES",key,"ARGB",value,[source("Coordinates",'"'+key+'"')],[bind("Coordinates",0,pc)])
for key,pc,type_,value in [("mode",158,"Enum","VERTICAL"),("copyCoords",175,"Keybind","KEY_NONE")]:
    setting("native.coordinates."+key,"native.COORDINATES",key,type_,value,[source("Coordinates",'"'+key+'"')],
            symbols=[symbol("Coordinates",0,pc,"default","name")],note="Native-only key in these two Apollo holders.")
setting("native.hud.scale","native.sharedHUD","scale","Float",1.0,[source("HudRenderer",'"scale"')],
        [bind("HudRenderer",0,11),bind("HudRenderer",0,15,"min"),bind("HudRenderer",0,20,"max")],min=0.25,max=5.0)
for key,index,value in [("background",8,True),("brackets",9,True),("staticBackgroundWidth",10,True),("staticBackgroundHeight",11,True)]:
    setting("native.typedHud."+key,"native.TypedHUD",key,"Boolean",value,[source("TypedHud",'"'+key+'"')],
            [bind("TypedHud",index,0)],extra=[wid("TypedHud",2)],note="Virtual default method for the reviewed FPS/ordinary child HUD route; unselected subclass overrides remain open.")
for key,type_,value,pc in [("border","Boolean",False,182),("textShadow","Boolean",True,199),
                         ("textColor","ARGB",-1,216),("bracketColor","ARGB",-1,233),
                         ("backgroundColor","ARGB",0x6F000000,250),("borderColor","ARGB",-1627389952,268)]:
    setting("native.typedHud."+key,"native.TypedHUD",key,type_,value,[source("TypedHud",'"'+key+'"')],[bind("TypedHud",2,pc)])
setting("native.typedHud.borderThickness","native.TypedHUD","borderThickness","Float",0.5,
        [source("TypedHud",'"borderThickness"')],[bind("TypedHud",2,286),bind("TypedHud",2,291,"min"),bind("TypedHud",2,296,"max")],min=0.5,max=3.0)
for key,default,minimum,maximum,pcs in [("backgroundWidth",56,50,62,[41,39,43]),("backgroundHeight",18,10,22,[35,33,37])]:
    setting("native.fps."+key,"native.FPS",key,"Integer",default,[source("FPS","super(false)",3),source("TypedHud",'"'+key+'"')],
            [bind("FPS",0,pcs[0]),bind("FPS",0,pcs[1],"min"),bind("FPS",0,pcs[2],"max")],
            extra=[wid("TypedHud",2),wid("SizeLimits",14)],min=minimum,max=maximum,
            note="Derived through SizeLimits tuple/factory/accessors, not directly from adjacent constructor literals.")
for key,type_,value,pc in [("showLabel","Boolean",True,12),("labelColor","ARGB",-1,30)]:
    setting("native.child."+key,"native.CoordinatesChild",key,type_,value,[source("CoordinateChild",'"'+key+'"')],[bind("CoordinateChild",0,pc)])
setting("native.child.enabled","native.CoordinatesChild","enabled","Boolean",True,[source("CoordinateChild","super(true)")],[bind("CoordinateChild",0,1)])
for key,type_,value,pc in [("cardinalDirection","Boolean",True,19),("directionAffect","Boolean",True,36),
                         ("directionAffectXColor","ARGB",-1,53),("directionAffectZColor","ARGB",-1,70)]:
    setting("native.direction."+key,"native.DirectionChild",key,type_,value,[source("DirectionChild",'"'+key+'"')],[bind("DirectionChild",0,pc)])
biome_ins=next(i for i in BY_ID[wid("BiomeChild",0)]["instructions"] if i["op"]=="iconst_1")
setting("native.biome.presetBiomeColor","native.BiomeChild","presetBiomeColor","Boolean",True,[source("BiomeChild",'"presetBiomeColor"')],[bind("BiomeChild",0,biome_ins["pc"])])

# Holder declarations have precise public keys; types/defaults are kept distinct
# from native storage and are not assumed to enable every native option remotely.
for alias,module in [("ApolloFps","fps"),("ApolloCoordinates","coordinates")]:
    lines=(E/"source"/(alias+".java.txt")).read_text(encoding="utf-8").splitlines()
    instructions=BY_ID[wid(alias,1)]["instructions"]
    previous=-1
    for end,ins in enumerate(instructions):
        o=ins.get("operand",{})
        if ins["op"] != "putstatic" or o.get("owner") != CLASSES[alias]["owner"]:
            continue
        block=instructions[previous+1:end+1]; previous=end
        keys=[i for i in block if "string" in i.get("operand",{})]
        mod_i=next(n for n,i in enumerate(keys) if i["operand"]["string"] == module)
        key_ins=keys[mod_i+1]; key=key_ins["operand"]["string"]
        line=next(line for line in lines if " "+o["name"]+" =" in line)
        default_call=next(n for n,i in enumerate(block) if i.get("operand",{}).get("name")=="defaultValue")
        types=[]; bindings=[]; symbols=[symbol(alias,1,key_ins["pc"],"key","string")]; props={}
        if "SimpleOption<Boolean>" in line:
            d=next(i for i in reversed(block[:default_call]) if i["op"] in ["iconst_0","iconst_1"])
            type_,value="Boolean",d["op"]=="iconst_1"; bindings=[bind(alias,1,d["pc"])]
        elif "NumberOption<" in line:
            type_="Float" if "NumberOption<Float>" in line else "Integer"
            vals={}
            for prop,call in [("min","min"),("max","max"),("default","defaultValue")]:
                pos=next(n for n,i in enumerate(block) if i.get("operand",{}).get("name")==call)
                # All reviewed NumberOption values are boxed immediate literals.
                lit=block[pos-2]
                from audit import literal
                vals[prop]=literal(lit)
                bindings.append(bind(alias,1,lit["pc"],prop))
            value=vals.pop("default"); props=vals
        elif "SimpleOption<Color>" in line:
            type_="ARGB"
            value=-1 if key in ["text-color","bracket-color"] else 0x6F000000 if key=="background-color" else -1627389952
            # Color components remain explicit channel bindings, not a claimed JVM evaluation.
            ctor=next(n for n,i in enumerate(block) if i.get("operand",{}).get("owner")=="java/awt/Color" and i.get("operand",{}).get("name")=="<init>")
            from audit import literal
            channels=block[ctor-(4 if key in ["background-color","border-color"] else 3):ctor]
            for channel,lit in zip(["red","green","blue","alpha"],channels):
                props[channel]=literal(lit); bindings.append(bind(alias,1,lit["pc"],channel))
            props["colorModel"]="java.awt.Color constructor channels; checked signed ARGB packing, no Java execution"
        else:
            raise ValueError("unsupported holder declaration: "+line)
        setting("apollo."+module+"."+key,"apollo."+module,key,type_,value,
                [source(alias," "+o["name"]+" =")],bindings,symbols,note="Public option declaration; notifyClient is a declaration, not observed delivery.",**props)

UNRESOLVED = [
    ("startup-registration","Both","Actual singleton/class initialization, registry invocation, feature/version/server availability and active runtime module set remain unobserved."),
    ("dispatch-bootstrap","Both","Static Class/lambda bindings do not establish lambda linkage, event production, thread order, live subscription/dispatch, reflection or virtual target selection."),
    ("external-providers","Both","Minecraft bridge implementations, context predicates, renderer/GL state, fonts, biome/resource provider lifecycle and platform behavior remain external."),
    ("full-native-option-closure","Both","Captured classes are not a closed native option/resource graph. Anonymous typed-HUD factories, child painter subclasses, global HUD settings and absent Apollo paths require separate closure."),
    ("lifecycle-reset-close","Both","Selected enable/disable/subscription propagation and save-on-close are source paths; complete reset/close/cleanup behavior and all delegated resource implementations are not proven."),
    ("config-migration-chain","Both","Manager ordering and one bracket-color migration are captured; every version transform, malformed JSON outcome, nested dynamic resource serializer and user/server/replay interaction are not closed."),
    ("input-delivery","Coordinates","Copy callback is pinned but complete native input dispatcher, modifier/platform mapping, clipboard write and notification delivery are not executed or proven."),
    ("network-transport","Both","Inbound/outbound adapter branches and option declarations stop at Apollo/container/codec/connection calls; serialization, transport, remote application, ordering and replay interactions remain open."),
    ("numeric-formatting-pixels","Both","Models do not establish Java String/locale behavior, floating point formatting, font metrics, draw order under all contexts or pixel output."),
    ("source-ambiguity","Both","Readable aliases are editorial labels. Captured whole-method bytes disambiguate selected statements but do not solve all malformed decompilation, unknown attribute semantics, stack-map verification or JVM type-flow."),
    ("structural-vs-behavior","Both","Carried adapted matches prove only the historical selected structural policy: FPS 1 class, Coordinates 3 classes; nine other Coordinates classes were outside that historical closure. No runtime or whole-client parity."),
]
UNRESOLVED=[{"id":i,"modules":m,"status":"OPEN","reason":r} for i,m,r in UNRESOLVED]
MATRIX=[]
for identity,title,witnesses,open_ids in [
    ("creation","Actual registration, creation and feature/version/server gates",[wid("Registry",1),wid("Manager",2),wid("FPS",0),wid("Coordinates",0)],["startup-registration","external-providers"]),
    ("state","Native state/defaults, options and Apollo absences",[wid("FPS",0),wid("Coordinates",0),wid("TypedHud",2),wid("ApolloFps",1),wid("ApolloCoordinates",1)],["full-native-option-closure","external-providers"]),
    ("lifecycle","Enable/disable/reset/close/listeners/cleanup/children",[wid("NativeBase",5),wid("NativeBase",7),wid("EnabledContract",6),wid("Scope",7),wid("Scope",8),wid("Manager",12)],["lifecycle-reset-close","dispatch-bootstrap"]),
    ("callbacks","Render/tick/input/network sites, targets and guards",[wid("HudRenderer",33),wid("HudRenderer",24),wid("HudRenderer",25),wid("Combined",3),wid("ChildPaint",1),wid("Coordinates",11),wid("ApolloAdapter",14),wid("ApolloBroadcast",3)],["dispatch-bootstrap","input-delivery","network-transport","numeric-formatting-pixels"]),
    ("persistence","Read/write/migration and user/server/replay distinctions",[wid("Manager",10),wid("Store",6),wid("BracketMigration",1),wid("HudRenderer",21),wid("EnabledOverride",1),wid("NativeBase",9),wid("NativeBase",10),wid("SettingValue",29)],["config-migration-chain","lifecycle-reset-close","network-transport"]),
    ("ambiguity","Bytecode checks of ambiguous/decompiler regions",[wid("Combined",4),wid("Coordinates",6),wid("MathHelper",5),wid("EnabledOverride",1),wid("BracketMigration",1)],["source-ambiguity","structural-vs-behavior","numeric-formatting-pixels"]),
]:
    MATRIX.append({"id":identity,"category":title,"status":"STATIC_PARTIAL_RUNTIME_OPEN",
                   "fpsComplete":False,"coordinatesComplete":False,"witnessIds":witnesses,"unresolvedIds":open_ids})

HISTORICAL=[]
for identity,name in [("fps-carried-adapted","previous-2.json"),("coordinates-carried-adapted","coordinates.json")]:
    original=ROOT/"fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fourth-cycle/adapted"/name
    report=json.loads(original.read_text(encoding="utf-8"))
    dest=E/"historical"/name
    require(not dest.exists() or (ARGS.replace_contract_sha256 and dest.read_bytes()==original.read_bytes()),
            "historical copy already exists or drifted")
    dest.parent.mkdir(parents=True,exist_ok=True)
    if not dest.exists():
        dest.write_bytes(original.read_bytes())
    HISTORICAL.append({"id":identity,"path":pin(dest),"sha256":file_sha(dest),
                       "sourcePath":pin(original),"sourceSha256":file_sha(original),
                       **{k:report[k] for k in ["selected","matched","mismatched","unresolved","results"]},
                       "replayed":False,"strictOracleInvoked":False,"claim":"CARRIED_ADAPTED_STRUCTURAL_ONLY"})
pin(ROOT/"fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fourth-cycle/adapted-class-index.json")
for path in sorted((E/"source").glob("*.txt")):
    pin(path)
for name in ["catalog-extended.json","selected-bytecode-extended.json"]:
    pin(E/name)

CONTRACT={
    "schema":"module-behavior-v5-contract-1","workstream":14,"date":"2026-11-29",
    "claim":"PINNED_STATIC_WITNESSES_ONLY","behaviorComplete":False,"targetExecution":False,
    "originalJarSha256":"6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441",
    "method":"Bounded byte parsing plus reviewed source assertions; no target imports, Java execution, compiler or strict oracle.",
    "aliasPolicy":"Convenience aliases only; exact owners/methods/descriptors/PCs are authoritative. No name guess is promoted to a fact.",
    "classes":CATALOG["classes"],"inputs":INPUTS,"witnesses":WITNESSES,
    "facts":FACTS,"dependencies":EDGES,"settings":SETTINGS,"unresolved":UNRESOLVED,"completionMatrix":MATRIX,
    "historical":{"replayed":False,"receipts":HISTORICAL,
                  "fpsEarlierFrameMismatchSupersededByCarriedAdaptedMatch":True,
                  "coordinatesHistoricalOutsideSelectedClasses":9},
    "newMatches":{"ordinary":[],"adapted":[]},
    "limits":{"maxClasses":48,"maxClassBytes":2097152,"maxJsonBytes":MAX_JSON,"maxInstructions":25000,
              "doesNotProve":["JVM verification","runtime reachability","general semantic equivalence","full option closure","full migration closure","pixels or transport","whole original archive"]},
}
validate_schema(CONTRACT)
save("contract.json",CONTRACT)
save("evidence/no-replay-receipts.json",CONTRACT["historical"])

# Human-readable identity/PC navigation, generated from the same literal records.
out=["# Module behavior v5 witness index", "", "Aliases below are navigation aids; exact identities and complete instructions are in contract.json.", ""]
for c in CATALOG["classes"]:
    out += ["## "+c["alias"],"", "Owner: `"+c["owner"]+"`", "", "Class SHA-256: `"+c["sha256"]+"`", ""]
    for w in WITNESSES:
        if w["owner"] == c["owner"]:
            out += ["- `"+w["id"]+"`: `"+w["method"]+w["descriptor"]+"`; "+str(len(w["instructions"]))+" instructions, PC 0.."+str(w["instructions"][-1]["pc"])+"; Code SHA-256 `"+w["codeSha256"]+"`."]
    out.append("")
out += ["## Reviewed statements and highlighted sites",""]
for row in FACTS+EDGES:
    out += ["### "+row["id"],"",row["statement"],""]
    for s in row["sites"]:
        i=s["instruction"]
        out.append("- `"+s["witnessId"]+"` PC "+str(s["pc"])+": `"+i["op"]+"` `"+json.dumps(i.get("operand",{k:v for k,v in i.items() if k not in ["pc","op"]}),ensure_ascii=True)+"`.")
    for r in row["sourceRefs"]:
        out.append("- Source: `"+r["path"]+"` lines "+str(r["startLine"])+"–"+str(r["endLine"])+".")
    out.append("")
(HERE/"witness-index.md").write_text("\n".join(out)+"\n",encoding="utf-8")
print(json.dumps({"status":"ASSEMBLED","classes":len(CONTRACT["classes"]),"witnesses":len(WITNESSES),
                  "instructions":sum(len(w["instructions"]) for w in WITNESSES),"settings":len(SETTINGS),
                  "facts":len(FACTS),"typedDependencies":len(EDGES),"inputs":len(INPUTS),"targetExecution":False}))
