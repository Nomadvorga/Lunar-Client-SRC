package dev.renderhud.menu;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.renderhud.cosmetics.catalog.CosmeticCatalog;
import dev.renderhud.cosmetics.wardrobe.LocalCosmeticCatalog;
import dev.renderhud.cosmetics.wardrobe.LocalWardrobe;

import java.io.UncheckedIOException;
import java.io.ByteArrayInputStream;
import java.io.StringReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HexFormat;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static dev.renderhud.menu.BridgeJson.*;

/** Standalone provider/persistence checks; uses real recovered IDs and never starts Minecraft. */
public final class WebCosmeticsCheck {
    private static int checks;

    public static void main(String[] args) throws Exception {
        Path directory = Files.createTempDirectory("renderhud-wardrobe-check-");
        try {
            JsonObject catalog = LocalCosmeticCatalog.bundled();
            check(catalog.getAsJsonArray("items").size() == CosmeticCatalog.load().availableEntries().size(), "only complete resource sets are exposed");
            for (JsonElement value : catalog.getAsJsonArray("items")) {
                JsonObject item = value.getAsJsonObject();
                check(CosmeticCatalog.load().entry(item.get("id").getAsInt()).orElseThrow().available(), "every selectable cosmetic has actual resources");
                check(item.has("slots") && item.has("resourceLocation"), "source slots and resource paths are retained");
            }
            check(findType(catalog.getAsJsonArray("types"), "hat") != null, "original nested categories");
            check(findType(catalog.getAsJsonArray("types"), "wristwear").get("parent").getAsString().equals("backpack"), "original wristwear hierarchy");
            catalogOptionChecks(catalog);
            mappedOptionChecks(directory.resolve("mapped-options.json"), catalog);
            sourceOptionChecks(directory.resolve("source-options.json"));

            // A declared test-only option exercises custom validation alongside recovered production options.
            item(catalog, 9433).getAsJsonArray("options").add(object("id", "testScale", "type", "slider", "min", 0, "max", 1, "value", .5));
            Path path = directory.resolve("wardrobe.json");
            LocalWardrobe wardrobe = new LocalWardrobe(path, () -> catalog);
            int[] opened = {0};
            WebCosmetics web = new WebCosmetics(wardrobe, () -> opened[0]++);
            check(!Files.exists(path), "construction does not persist defaults");
            JsonObject cosmetics = web.payload("cosmetics", "").getAsJsonObject();
            check(cosmetics.get("localOnly").getAsBoolean() && !cosmetics.get("serviceEntitlements").getAsBoolean(), "resource availability remains local");
            check(cosmetics.getAsJsonArray("ownedCosmetics").size() == catalog.getAsJsonArray("items").size(), "original inventory field");
            for (JsonElement value : cosmetics.getAsJsonArray("ownedCosmetics")) {
                JsonObject cosmetic = value.getAsJsonObject();
                for (String field : List.of("tags", "colors", "artistWarnings", "artistErrors", "metadata", "isKnown", "isFavorite"))
                    check(cosmetic.has(field), "original widget field " + field);
            }
            for (String provider : WebCosmetics.PROVIDERS) check(web.payload(provider, "") != null, "mounted provider " + provider);
            check(!web.payload("emotes", "").getAsJsonObject().get("available").getAsBoolean(), "missing emote assets do not imply entitlement");
            check(web.payload("lunarPlus", "").getAsJsonObject().getAsJsonArray("availableColors").isEmpty(), "disconnected Plus color schema");
            check(web.payload("accounts", "") == null && web.payload("cosmetics", "other") == null, "other providers remain owned by host");

            web.action("cosmetics", "toggleCosmetic", array(9433));
            web.action("cosmetics", "toggleCosmetic", array(7249));
            check(ids(wardrobe.equipped()).equals(List.of(9433, 7249)), "non-conflicting cloak and shoes coexist");
            byte[] before = Files.readAllBytes(path);
            JsonObject request = object("active", wardrobe.equipped(), "preview", object("id", 9429, "metadata", object()));
            JsonArray preview = web.action("cosmetics", "previewCosmetics", array(request.toString(), false)).getAsJsonObject().getAsJsonArray("cosmetics");
            check(ids(preview).equals(List.of(7249, 9429)), "preview replaces only conflicting slot");
            check(preview.get(1).getAsJsonObject().get("name").getAsString().equals("Medal (Green)"), "preview tooltip name");
            JsonArray displaced = web.action("cosmetics", "previewCosmetics", array(request.toString(), true)).getAsJsonObject().getAsJsonArray("cosmetics");
            check(ids(displaced).equals(List.of(9433)), "true preview flag returns displaced resources");
            check(java.util.Arrays.equals(before, Files.readAllBytes(path)), "preview does not write the wardrobe");
            check(ids(wardrobe.equipped()).equals(List.of(9433, 7249)), "preview does not equip");
            web.action("cosmetics", "toggleCosmetic", array(9429));
            check(ids(wardrobe.equipped()).equals(List.of(7249, 9429)), "equip uses same slot replacement");
            web.action("cosmetics", "toggleCosmetic", array(9429));
            check(ids(wardrobe.equipped()).equals(List.of(7249)), "toggle removes an equipped resource");
            web.action("cosmetics", "toggleCosmetic", array(5650));
            web.action("cosmetics", "toggleCosmetic", array(5594));
            int suit = catalog.getAsJsonArray("items").asList().stream().map(JsonElement::getAsJsonObject)
                    .filter(value -> value.getAsJsonArray("slots").size() > 3).findFirst().orElseThrow().get("id").getAsInt();
            web.action("cosmetics", "toggleCosmetic", array(suit));
            check(ids(wardrobe.equipped()).equals(List.of(5594, suit)), "multi-slot suit replaces shoes and headwear while retaining the free wrist slot");
            web.action("cosmetics", "unequipAll", array());
            web.action("cosmetics", "toggleCosmetic", array(9433));

            web.action("cosmetics", "setCosmeticFavorite", array(9433, true));
            web.action("cosmetics", "markAsSeen", array(object("seen", array(9433)).toString()));
            check(wardrobe.favorite(9433) && wardrobe.seen(9433), "favorite and seen persist");
            JsonObject data = web.action("cosmetics", "requestData", array(9433)).getAsJsonObject();
            check(data.getAsJsonObject("cosmetic").get("isFavorite").getAsBoolean(), "requestData includes current favorite");
            check(web.action("cosmetics", "getCosmeticData", array("[9433,7249]")).getAsJsonArray().size() == 2, "encoded bulk lookup");
            check(web.action("cosmetics", "getCosmeticData", array("[9433,2000000]")).getAsJsonArray().size() == 1, "bulk lookup skips absent resources like the original callback");
            check(!web.action("cosmetics", "getCosmeticData", array("[9433]")).getAsJsonArray().get(0).getAsJsonObject().get("owned").getAsBoolean(), "bulk rewards lookup does not assert service ownership");
            web.action("cosmetics", "updateCosmeticOption", array(9433, "testScale", ".25"));
            String saved = web.action("outfits", "add", array("Saved outfit")).getAsString();
            web.action("cosmetics", "updateCosmeticOption", array(9433, "testScale", ".75"));
            web.action("outfits", "setDefault", array(saved));
            check(wardrobe.metadata(9433).get("testScale").getAsDouble() == .25, "saved outfit retains independent cosmetic metadata");
            data = web.action("cosmetics", "requestData", array(9433)).getAsJsonObject();
            check(data.getAsJsonObject("cosmetic").getAsJsonObject("metadata").get("testScale").getAsDouble() == .25, "provider follows active outfit metadata");
            web.action("outfits", "rename", array(saved, "Saved rename"));
            web.action("outfits", "setFavorite", array(saved));
            JsonObject state = wardrobe.state();
            JsonObject outfit = state.getAsJsonArray("outfits").get(1).getAsJsonObject();
            check(outfit.get("name").getAsString().equals("Saved rename") && outfit.get("favorite").getAsBoolean(), "outfit rename and favorite");
            reject(() -> web.action("outfits", "delete", array(saved)), IllegalArgumentException.class, "active outfit cannot be deleted");
            web.action("outfits", "setDefault", array("local-default"));
            web.action("outfits", "delete", array(saved));
            check(wardrobe.state().getAsJsonArray("outfits").size() == 1, "inactive outfit deletion");
            web.action("cosmetics", "showCosmeticLocker", array());
            check(opened[0] == 1, "Locker navigation callback");

            JsonObject disk = JsonParser.parseString(Files.readString(path)).getAsJsonObject();
            disk.addProperty("futureRoot", "keep");
            JsonObject diskState = disk.getAsJsonObject("wardrobe");
            diskState.addProperty("futureState", 7);
            diskState.getAsJsonArray("outfits").get(0).getAsJsonObject().addProperty("futureOutfit", true);
            diskState.getAsJsonArray("outfits").get(0).getAsJsonObject().getAsJsonArray("cosmetics").add(object("id", 2000000, "metadata", object("future", true)));
            Files.writeString(path, disk.toString());
            web.action("cosmetics", "setCosmeticFavorite", array(9433, false));
            disk = JsonParser.parseString(Files.readString(path)).getAsJsonObject();
            check(disk.get("futureRoot").getAsString().equals("keep") && disk.getAsJsonObject("wardrobe").get("futureState").getAsInt() == 7, "unknown root and wardrobe fields survive");
            check(disk.getAsJsonObject("wardrobe").getAsJsonArray("outfits").get(0).getAsJsonObject().get("futureOutfit").getAsBoolean(), "unknown outfit fields survive");
            check(ids(wardrobe.equipped()).contains(2000000), "unavailable persisted reference survives unrelated writes");
            check(!ids(wardrobe.preview(wardrobe.equipped(), object("id", 9429))).contains(2000000), "unavailable reference is omitted from transient preview");
            LocalWardrobe reopened = new LocalWardrobe(path, () -> catalog);
            check(reopened.state().equals(wardrobe.state()), "state survives restart");
            before = Files.readAllBytes(path);
            reject(() -> web.action("cosmetics", "toggleCosmetic", array(-1)), IllegalArgumentException.class, "negative ID rejected");
            reject(() -> web.action("cosmetics", "requestData", array("9433")), IllegalArgumentException.class, "string IDs require native transport restoration");
            reject(() -> web.action("cosmetics", "requestData", array(9433.25)), IllegalArgumentException.class, "fractional ID rejected");
            reject(() -> web.action("cosmetics", "toggleCosmetic", array(2000000)), IllegalArgumentException.class, "missing resources cannot be newly equipped");
            reject(() -> web.action("cosmetics", "updateCosmeticOption", array(9433, "undeclared", true)), IllegalArgumentException.class, "undeclared metadata rejected");
            reject(() -> web.action("cosmetics", "updateCosmeticOption", array(9433, "testScale", "NaN")), IllegalArgumentException.class, "nonfinite option rejected");
            reject(() -> web.action("cosmetics", "updateCosmeticOption", array(9433, "testScale", "2")), IllegalArgumentException.class, "out of range option rejected");
            reject(() -> web.action("outfits", "add", array("\n")), IllegalArgumentException.class, "invalid outfit name rejected");
            check(java.util.Arrays.equals(before, Files.readAllBytes(path)), "rejected actions leave persisted bytes unchanged");
            web.action("cosmetics", "markAllAsSeen", array());
            check(wardrobe.state().getAsJsonArray("seen").size() == catalog.getAsJsonArray("items").size(), "entire catalog is marked seen in one batch");
            JsonObject allKnown = web.payload("cosmetics", "").getAsJsonObject();
            check(allKnown.getAsJsonArray("ownedCosmetics").asList().stream().allMatch(value -> value.getAsJsonObject().get("isKnown").getAsBoolean()), "full catalog provider reflects seen flags");
            Files.writeString(path, "{corrupt");
            reject(() -> reopened.favorite(9433, true), UncheckedIOException.class, "corrupt file rejected");
            check(Files.readString(path).equals("{corrupt"), "corrupt file is not overwritten");
            settingsChecks();
            System.out.println("WebCosmeticsCheck passed: " + checks + " checks; " + catalog.getAsJsonArray("items").size() + " real local cosmetics; provider " + allKnown.toString().length() + " JSON characters.");
            Map<String, Integer> optionCounts = new LinkedHashMap<>();
            for (JsonElement value : catalog.getAsJsonArray("items")) for (JsonElement option : value.getAsJsonObject().getAsJsonArray("options"))
                optionCounts.merge(option.getAsJsonObject().get("id").getAsString(), 1, Integer::sum);
            optionCounts.remove("testScale");
            System.out.println("Recovered production options: " + optionCounts);
            if (args.length > 0) Files.writeString(Path.of(args[0]), object("passed", true, "checks", checks,
                    "localCosmetics", catalog.getAsJsonArray("items").size(), "providerCharacters", allKnown.toString().length(),
                    "productionOptionCounts", optionCounts, "sample9433", new WebCosmetics(new LocalWardrobe(directory.resolve("mapped-options.json"), LocalCosmeticCatalog::bundled))
                            .action("cosmetics", "requestData", array(9433))).toString() + "\n");
        } finally {
            try (var files = Files.list(directory)) { for (Path file : files.toList()) Files.deleteIfExists(file); }
            Files.deleteIfExists(directory);
        }
    }

    private static void catalogOptionChecks(JsonObject catalog) {
        JsonArray cloak = item(catalog, 9433).getAsJsonArray("options");
        check(cloak.size() == 1, "actual 9433 offers the recovered cloth control");
        JsonObject option = findType(cloak, "showClothCloaksForOthers");
        check(option != null && option.get("type").getAsString().equals("toggle") && !option.get("value").getAsBoolean(), "9433 cloth defaults off");
        check(option.get("enabled").getAsBoolean() && option.get("localOnly").getAsBoolean()
                && option.getAsJsonArray("badges").isEmpty(), "offline solver available without Plus badge");
        JsonObject height = findType(item(catalog, 9938).getAsJsonArray("options"), "cosmeticHeight");
        check(height != null && height.get("min").getAsFloat() == -1f && height.get("max").getAsFloat() == .5f,
                "actual bandanna uses retained model range");
        check(height.get("roundTo").getAsInt() == 0, "original height control has no invented rounding");
        check(findType(item(catalog, 5650).getAsJsonArray("options"), "cosmeticHeight") == null, "no guessed Gecko hat range");
        check(findType(item(catalog, 9995).getAsJsonArray("options"), "flipArm") != null, "actual PET offers shoulder control");
        check(findType(item(catalog, 5650).getAsJsonArray("options"), "showHatAboveHelmet") == null,
                "headwear category alone does not establish armor eligibility");
        for (JsonElement value : catalog.getAsJsonArray("items")) {
            JsonObject item = value.getAsJsonObject();
            if (item.get("type").getAsString().equals("cloak"))
                check(findType(item.getAsJsonArray("options"), "showClothCloaksForOthers") != null, "complete texture cloak has cloth control");
        }
    }

    private static void mappedOptionChecks(Path path, JsonObject catalog) throws Exception {
        LocalWardrobe wardrobe = new LocalWardrobe(path, () -> catalog);
        WebCosmetics web = new WebCosmetics(wardrobe);
        web.action("cosmetics", "toggleCosmetic", array(9433));
        web.action("cosmetics", "updateCosmeticOption", array(9433, "showClothCloaksForOthers", "true"));
        check(wardrobe.metadata(9433).get("clothCloak").getAsBoolean()
                && !wardrobe.metadata(9433).has("showClothCloaksForOthers"), "cloth writes original metadata key only");
        String outfit = web.action("outfits", "add", array("Cloth enabled")).getAsString();
        web.action("cosmetics", "updateCosmeticOption", array(9433, "showClothCloaksForOthers", false));
        // Unknown fields, even a legacy transport-id field, must survive and cannot override the mapped key.
        wardrobe.updateMetadata(9433, "futureMetadata", object("retained", 42));
        wardrobe.updateMetadata(9433, "showClothCloaksForOthers", new com.google.gson.JsonPrimitive(true));
        LocalWardrobe reopened = new LocalWardrobe(path, () -> catalog);
        WebCosmetics reloaded = new WebCosmetics(reopened);
        JsonObject data = reloaded.action("cosmetics", "requestData", array(9433)).getAsJsonObject();
        check(!findType(data.getAsJsonArray("options"), "showClothCloaksForOthers").get("value").getAsBoolean(), "mapped false survives reopen and stale alias");
        check(!findType(data.getAsJsonObject("cosmetic").getAsJsonArray("options"), "showClothCloaksForOthers").get("value").getAsBoolean(),
                "requestData cosmetic options agree with options result");
        JsonObject inventory = reloaded.payload("cosmetics", "").getAsJsonObject();
        JsonObject inventoryCloak = item(object("items", inventory.getAsJsonArray("ownedCosmetics")), 9433);
        check(!findType(inventoryCloak.getAsJsonArray("options"), "showClothCloaksForOthers").get("value").getAsBoolean(), "inventory options reflect persisted mapped values");
        check(reopened.metadata(9433).get("clothCloak").getAsJsonPrimitive().isBoolean()
                && !reopened.metadata(9433).get("clothCloak").getAsBoolean(), "literal false boolean retained");
        reloaded.action("outfits", "setDefault", array(outfit));
        data = reloaded.action("cosmetics", "requestData", array(9433)).getAsJsonObject();
        check(findType(data.getAsJsonArray("options"), "showClothCloaksForOthers").get("value").getAsBoolean(), "active outfit mapped metadata overrides last used false");
        reloaded.action("cosmetics", "updateCosmeticOption", array(9433, "showClothCloaksForOthers", "false"));
        reloaded.action("outfits", "setDefault", array("local-default"));
        check(reopened.metadata(9433).getAsJsonObject("futureMetadata").get("retained").getAsInt() == 42
                && reopened.metadata(9433).get("showClothCloaksForOthers").getAsBoolean(), "mapped writes preserve unknown active outfit metadata");
        reloaded.action("cosmetics", "updateCosmeticOption", array(9995, "flipArm", "true"));
        check(reopened.metadata(9995).get("flipShoulder").getAsBoolean() && !reopened.metadata(9995).has("flipArm"), "PET writes shoulder metadata key");
        reloaded.action("cosmetics", "updateCosmeticOption", array(9995, "flipArm", "false"));
        JsonObject petData = new WebCosmetics(new LocalWardrobe(path, () -> catalog)).action("cosmetics", "requestData", array(9995)).getAsJsonObject();
        check(!findType(petData.getAsJsonArray("options"), "flipArm").get("value").getAsBoolean()
                && !petData.getAsJsonObject("cosmetic").getAsJsonObject("metadata").get("flipShoulder").getAsBoolean(), "unequipped PET false survives reload");
        reloaded.action("cosmetics", "updateCosmeticOption", array(9938, "cosmeticHeight", "-.625"));
        check(reopened.metadata(9938).get("hatHeightOffset").getAsFloat() == -.625f && !reopened.metadata(9938).has("cosmeticHeight"), "height writes original metadata key");
        data = new WebCosmetics(new LocalWardrobe(path, () -> catalog)).action("cosmetics", "requestData", array(9938)).getAsJsonObject();
        check(findType(data.getAsJsonArray("options"), "cosmeticHeight").get("value").getAsFloat() == -.625f, "height current value restored from mapped key");
        byte[] before = Files.readAllBytes(path);
        reject(() -> reloaded.action("cosmetics", "updateCosmeticOption", array(9938, "cosmeticHeight", "-2")), IllegalArgumentException.class, "actual height range enforced");
        reject(() -> reloaded.action("cosmetics", "updateCosmeticOption", array(9433, "flipCloak", true)), IllegalArgumentException.class, "unrecovered cloak flip stays absent");
        check(java.util.Arrays.equals(before, Files.readAllBytes(path)), "invalid recovered option update does not write");
        check(!reloaded.payload("lunarPlus", "").getAsJsonObject().getAsJsonObject("lunarPlus").get("isLunarPlus").getAsBoolean(), "local cloth does not grant Plus");
    }

    private static void sourceOptionChecks(Path path) throws Exception {
        // Source fixtures change verified index bytes, not production defaults or model/category guesses.
        CosmeticCatalog bundled = CosmeticCatalog.load();
        JsonObject manifest = bundled.snapshot();
        Map<String, byte[]> replacements = new LinkedHashMap<>();
        replacements.put("lunar:cosmetics/indexes/hats.json", object("bandanna",
                object("showWithArmor", true, "bodyPart", "BODY", "heightOffsetRange", array(-1, .5))).toString().getBytes(StandardCharsets.UTF_8));
        replacements.put("lunar:cosmetics/indexes/bodywear.json", object(
                "fabopenguin", object("showWithArmor", true, "bodyPart", "BODY", "heightOffsetRange", array(-9, 9)),
                "lifeguard_backpack", object("showWithArmor", true, "bodyPart", "RIGHT_LEG"),
                "summer_necklace", object("showWithArmor", true, "bodyPart", "LEFT_ARM")).toString().getBytes(StandardCharsets.UTF_8));
        for (JsonElement value : manifest.getAsJsonArray("assets")) {
            JsonObject asset = value.getAsJsonObject();
            byte[] bytes = replacements.get(asset.get("id").getAsString());
            if (bytes == null) continue;
            asset.addProperty("bytes", bytes.length);
            asset.addProperty("sha256", HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(bytes)));
        }
        JsonObject declaredCloth = object("id", "showClothCloaksForOthers", "type", "toggle", "name", "Source cloth label", "value", false, "sourceExtension", 5);
        JsonObject custom = object("id", "customGroup", "type", "category", "children", array(
                object("id", "customToggle", "type", "toggle", "value", true),
                object("id", "showOverBoots", "type", "toggle", "value", true)));
        for (JsonElement value : manifest.getAsJsonArray("cosmetics")) {
            JsonObject entry = value.getAsJsonObject();
            if (entry.get("id").getAsInt() != 9433) continue;
            entry.add("options", array(declaredCloth, custom));
            entry.add("metadata", object("customToggle", true, "futureDefault", 99));
        }
        CosmeticCatalog source = CosmeticCatalog.read(new StringReader(manifest.toString()), resource -> {
            for (var replacement : replacements.entrySet())
                if (bundled.asset(replacement.getKey()).resourcePath().equals(resource)) return new ByteArrayInputStream(replacement.getValue());
            return CosmeticCatalog.class.getClassLoader().getResourceAsStream(resource);
        });
        JsonObject catalog = LocalCosmeticCatalog.from(source);
        JsonArray options = item(catalog, 9433).getAsJsonArray("options");
        check(options.size() == 2 && options.get(0).equals(declaredCloth) && options.get(1).equals(custom), "source declared options retained without duplicate built-in");
        check(item(catalog, 9433).getAsJsonObject("metadata").get("futureDefault").getAsInt() == 99, "source metadata defaults retained");
        check(findType(item(catalog, 9938).getAsJsonArray("options"), "showHatAboveHelmet") != null, "HATS attachment overrides conflicting source bodyPart");
        check(findType(item(catalog, 5902).getAsJsonArray("options"), "showOverChestplate") != null, "explicit indexed body armor fact offers chest control");
        check(findType(item(catalog, 5902).getAsJsonArray("options"), "cosmeticHeight") == null, "BODYWEAR class does not expose HATS-only height range");
        check(findType(item(catalog, 5204).getAsJsonArray("options"), "showOverLeggings") != null, "actual model leg attachment maps armor slot");
        check(item(catalog, 5203).getAsJsonArray("options").isEmpty(), "arm attachment has no armor slot");
        LocalWardrobe wardrobe = new LocalWardrobe(path, () -> catalog);
        WebCosmetics web = new WebCosmetics(wardrobe);
        web.action("cosmetics", "updateCosmeticOption", array(9938, "showHatAboveHelmet", "false"));
        web.action("cosmetics", "updateCosmeticOption", array(5902, "showOverChestplate", false));
        web.action("cosmetics", "updateCosmeticOption", array(5204, "showOverLeggings", "false"));
        web.action("cosmetics", "updateCosmeticOption", array(9433, "showOverBoots", false));
        web.action("cosmetics", "updateCosmeticOption", array(9433, "customToggle", "false"));
        web.action("cosmetics", "updateCosmeticOption", array(9433, "showClothCloaksForOthers", true));
        WebCosmetics reopened = new WebCosmetics(new LocalWardrobe(path, () -> catalog));
        for (var entry : Map.of(9938, "showHatAboveHelmet", 5902, "showOverChestplate", 5204, "showOverLeggings", 9433, "showOverBoots").entrySet()) {
            JsonObject data = reopened.action("cosmetics", "requestData", array(entry.getKey())).getAsJsonObject();
            check(!findType(data.getAsJsonArray("options"), entry.getValue()).get("value").getAsBoolean(), "overlay false persists: " + entry.getValue());
        }
        JsonObject helmet = reopened.wardrobe().metadata(9938);
        check(!helmet.get("showHatsOverHelmet").getAsBoolean() && !helmet.has("showHatAboveHelmet"), "original helmet alias writes mapped key");
        JsonObject data = reopened.action("cosmetics", "requestData", array(9433)).getAsJsonObject();
        check(!findType(data.getAsJsonArray("options"), "customToggle").get("value").getAsBoolean(), "nested custom option keeps its own metadata key");
        check(data.getAsJsonObject("cosmetic").getAsJsonObject("metadata").get("futureDefault").getAsInt() == 99, "source unknown defaults survive mapped edits");
        check(findType(data.getAsJsonArray("options"), "showClothCloaksForOthers").get("sourceExtension").getAsInt() == 5, "custom option fields survive mapping");
    }

    private static void settingsChecks() {
        Map<String, Object> values = new LinkedHashMap<>();
        for (var setting : LunarGlobalSettingsCatalog.settings()) values.put(setting.id(), setting.defaults());
        NativeModuleSettings.Page globals = new NativeModuleSettings.Page() {
            public String id() { return "globals"; }
            public String title() { return "Global settings"; }
            public String description() { return ""; }
            public List<NativeModuleSettings.Option> options() { return List.of(); }
            public Object value(String id) { return values.get(id); }
            public Object defaultValue(String id) { return LunarGlobalSettingsCatalog.setting(id).defaults(); }
            public void update(String id, String encoded) { values.put(id, LunarGlobalSettingsCatalog.setting(id).decode(encoded)); }
            public void reset(String id) { values.put(id, defaultValue(id)); }
            public void resetAll() { }
        };
        JsonObject payload = WebCosmetics.settings(object("general", array(), "features", object()), globals);
        check(payload.getAsJsonArray("general").size() == 4, "all original Locker settings categories");
        check(findType(payload.getAsJsonArray("general"), "cosmeticOptions").getAsJsonArray("children").size() == 9, "real cosmetic settings owner");
        check(WebCosmetics.settingsAction("settings", "update", array("GENERAL", "renderClothCloaks", "false", ""), globals), "Locker global update handled");
        check(values.get("renderClothCloaks").equals(false), "global setting writes live owner");
        check(WebCosmetics.settingsAction("settings", "reset", array("GENERAL", "renderClothCloaks", ""), globals), "Locker reset handled");
        check(values.get("renderClothCloaks").equals(true), "Locker reset uses owner default");
        check(!WebCosmetics.settingsAction("settings", "update", array("FEATURE", "renderClothCloaks", "false", "module"), globals), "FEATURE edits remain with module adapter");
    }

    private static JsonObject item(JsonObject catalog, int id) {
        for (JsonElement value : catalog.getAsJsonArray("items")) if (value.getAsJsonObject().get("id").getAsInt() == id) return value.getAsJsonObject();
        throw new AssertionError("Missing real sample " + id);
    }
    private static JsonObject findType(JsonArray types, String id) {
        for (JsonElement value : types) {
            JsonObject type = value.getAsJsonObject();
            if (type.get("id").getAsString().equals(id)) return type;
            JsonObject found = type.has("children") ? findType(type.getAsJsonArray("children"), id) : null;
            if (found != null) return found;
        }
        return null;
    }
    private static List<Integer> ids(JsonArray references) { List<Integer> result = new ArrayList<>(); for (JsonElement value : references) result.add(value.getAsJsonObject().get("id").getAsInt()); return result; }
    private static void reject(Runnable action, Class<? extends RuntimeException> expected, String message) {
        try { action.run(); throw new AssertionError(message); }
        catch (RuntimeException failure) { if (!expected.isInstance(failure)) throw failure; checks++; }
    }
    private static void check(boolean condition, String message) { if (!condition) throw new AssertionError(message); checks++; }
}
