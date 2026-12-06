"""Read-only contract checks against cached named Minecraft jars. Does not compile or launch.

Run from the repository root:
    py -3 fabric-mod/docs/deobfuscated-modules/communication/verify-native-contracts.py
"""
from pathlib import Path
import json
import hashlib
import os
import re
import subprocess

ROOT = Path(__file__).resolve().parents[4]
MOD = ROOT / "fabric-mod"
PACKAGE = MOD / "src/client/java/dev/renderhud/deobfuscated/communication"
CONFIG = MOD / "src/main/resources/deobfuscated.communication.mixins.json"
jars = sorted((MOD / ".gradle/loom-cache/minecraftMaven/net/minecraft").rglob("*.jar"))
assert jars, "Native named Minecraft jars are required for descriptor verification"
classpath = os.pathsep.join(map(str, jars))
config = json.loads(CONFIG.read_text(encoding="utf-8"))
assert config["required"] is True
assert config["injectors"]["defaultRequire"] == 1
cache = {}
checks = []

def native(owner):
    if owner not in cache:
        result = subprocess.run(["javap", "-p", "-s", "-classpath", classpath, owner],
                                text=True, capture_output=True, check=True)
        members = []
        for signature, descriptor in re.findall(r"^\s+([^\n]+);\r?\n\s+descriptor: (\S+)", result.stdout, re.M):
            name = signature.split("(", 1)[0].split()[-1]
            members.append((name, descriptor))
        cache[owner] = members
    return cache[owner]

def match(owner, member):
    name, descriptor = (member.split("(", 1)[0], "(" + member.split("(", 1)[1]) if "(" in member else (member, None)
    found = [(n, d) for n, d in native(owner) if n == name and (descriptor is None or d == descriptor)]
    assert found, f"Missing native member {owner}.{member}"
    checks.append(f"{owner}.{member}")

accessors = {
    "SubtitleEntryAccess": {"text": "Lnet/minecraft/text/Text;", "sounds": "Ljava/util/List;"},
    "SubtitleSoundAccess": {"location": "Lnet/minecraft/util/math/Vec3d;", "time": "J"},
    "HandledScreenAccess": {"focusedSlot": "Lnet/minecraft/screen/slot/Slot;"},
    "SoundManagerAccess": {"soundSystem": "Lnet/minecraft/client/sound/SoundSystem;"},
    "SoundSystemAccess": {"sources": "Ljava/util/Map;"},
    "ChatHudAccess": {"messages": "Ljava/util/List;", "visibleMessages": "Ljava/util/List;"},
}
invokers = {
    "SoundSystemAccess": {"getAdjustedVolume": "(FLnet/minecraft/sound/SoundCategory;)F"},
    "ChatHudAccess": {"refresh": "()V", "toChatLineX": "(D)D", "toChatLineY": "(D)D", "getMessageIndex": "(DD)I"},
}

for name in config["client"]:
    path = PACKAGE / "mixin" / f"{name}.java"
    source = path.read_text(encoding="utf-8")
    assert not re.search(r"require\s*=\s*0", source), path
    explicit = re.search(r'@Mixin\(targets\s*=\s*"([^"]+)"\)', source)
    if explicit:
        owner = explicit.group(1)
    else:
        simple = re.search(r"@Mixin\((\w+)\.class\)", source).group(1)
        imported = re.search(r"import ([\w.]+\." + simple + r");", source)
        if imported:
            owner = imported.group(1)
        else:
            candidates = [package + "." + simple for package in re.findall(r"import ([\w.]+)\.\*;", source)]
            owners = [candidate for candidate in candidates if subprocess.run(
                ["javap", "-p", "-classpath", classpath, candidate], capture_output=True).returncode == 0]
            assert len(owners) == 1, f"Cannot resolve mixin owner for {path}: {candidates}"
            owner = owners[0]
    for name_field, descriptor in accessors.get(name, {}).items():
        assert (name_field, descriptor) in native(owner), f"Accessor mismatch: {owner}.{name_field} {descriptor}"
        checks.append(f"{owner}.{name_field}:{descriptor}")
    for method, descriptor in invokers.get(name, {}).items():
        match(owner, method + descriptor)
    for method_list in re.findall(r'\bmethod\s*=\s*(\{[^}]+\}|"[^"]+")', source):
        for method in re.findall(r'"([^"]+)"', method_list):
            match(owner, method)
    for target in re.findall(r'\btarget\s*=\s*"L([^;]+);([^"]+)"', source):
        match(target[0].replace("/", "."), target[1])

entry = (PACKAGE / "mixin/SubtitleEntryAccess.java").read_text(encoding="utf-8")
assert "@Invoker" not in entry and 'Accessor("sounds")' in entry
modules = (PACKAGE / "CommunicationModules.java").read_text(encoding="utf-8")
assert "radio = new RadioBridge(" in modules
assert "ClientTickEvents" not in modules and "HudRenderCallback" not in modules
for source in PACKAGE.rglob("*.java"):
    assert not re.search(r"require\s*=\s*0", source.read_text(encoding="utf-8")), source

# Public native adapter surfaces used by the new real-input evidence and Radio images.
# These checks still do not establish Java type attribution or mixin application.
adapter_contracts = {
    "net.minecraft.client.option.GameOptions": [
        "getSoundVolume(Lnet/minecraft/sound/SoundCategory;)F",
        "getSoundVolumeOption(Lnet/minecraft/sound/SoundCategory;)Lnet/minecraft/client/option/SimpleOption;"],
    "net.minecraft.client.sound.PositionedSoundInstance": [
        "net.minecraft.client.sound.PositionedSoundInstance(Lnet/minecraft/util/Identifier;Lnet/minecraft/sound/SoundCategory;FFLnet/minecraft/util/math/random/Random;ZILnet/minecraft/client/sound/SoundInstance$AttenuationType;DDDZ)V"],
    "net.minecraft.client.sound.WeightedSoundSet": ["getSubtitle()Lnet/minecraft/text/Text;"],
    "net.minecraft.screen.GenericContainerScreenHandler": [
        "createGeneric9x3(ILnet/minecraft/entity/player/PlayerInventory;Lnet/minecraft/inventory/Inventory;)Lnet/minecraft/screen/GenericContainerScreenHandler;"],
    "net.minecraft.component.type.LoreComponent": ["net.minecraft.component.type.LoreComponent(Ljava/util/List;)V"],
    "net.minecraft.client.texture.NativeImageBackedTexture": [
        "net.minecraft.client.texture.NativeImageBackedTexture(Lnet/minecraft/client/texture/NativeImage;)V", "upload()V"],
    "net.minecraft.client.texture.TextureManager": [
        "registerTexture(Lnet/minecraft/util/Identifier;Lnet/minecraft/client/texture/AbstractTexture;)V",
        "destroyTexture(Lnet/minecraft/util/Identifier;)V"],
}
for owner, members in adapter_contracts.items():
    for member in members:
        match(owner, member)
print(json.dumps({"status": "PASS", "mixinClasses": len(config["client"]),
                  "nativeClasses": len(cache), "memberChecks": len(checks),
                  "mixinConfigSha256": hashlib.sha256(CONFIG.read_bytes()).hexdigest(),
                  "nativeJars": [{"path": str(path.relative_to(MOD)), "sha256": hashlib.sha256(path.read_bytes()).hexdigest()} for path in jars],
                  "sourceSha256": {str(path.relative_to(PACKAGE)): hashlib.sha256(path.read_bytes()).hexdigest() for path in sorted(PACKAGE.rglob("*.java"))},
                  "checks": checks,
                  "limits": "Static member/descriptors only; root owns javac/AP, mixin transformation, and client verification."}, indent=2))
