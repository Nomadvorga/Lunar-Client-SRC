package dev.renderhud.cosmetics.wardrobe;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.renderhud.cosmetics.catalog.CosmeticCatalog;
import dev.renderhud.cosmetics.cloth.CosmeticRenderPolicy;
import dev.renderhud.cosmetics.cloth.CosmeticRenderPolicy.ArmorSlot;
import dev.renderhud.cosmetics.cloth.CosmeticRenderPolicy.OptionFacts;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/** Original category hierarchy and display contracts over complete recovered resource sets. */
public final class LocalCosmeticCatalog {
    private LocalCosmeticCatalog() { }

    /** Source: original CRRRHIIOROHIIOHRHHHRHOHIHCROHC cosmetic-type enum and en_US settings dictionary. */
    private record Type(String id, String label, String parent, String display, String icon, String store) { }
    private static final List<Type> TYPES = List.of(
            type("cloak", "Cloaks", "", "CLOAK", "cloak-40x40", "lunar"),
            type("headwearui", "Headwear", "", "HAT", "hat-40x40", "lunarhats"),
            type("hat", "Hats", "headwearui", "HAT", "hat-40x40", "lunarhats"),
            type("bandanna", "Bandannas", "headwearui", "HAT", "bandana-28x28", "lunarbandannas"),
            type("glasses", "Glasses", "headwearui", "HAT", "glasses-40x40", "lunar"),
            type("mask", "Masks", "headwearui", "HAT", "mask-28x28", "lunarmasks"),
            type("pet", "Pets", "", null, "pet-40x40", "lunar"),
            type("companion", "Companions", "", null, "companion-40x40", "lunar"),
            type("bodywearui", "Bodywear", "", "BUST", "bodywear-40x40", "lunar"),
            type("backpack", "Backpacks", "bodywearui", "CLOAK", "backpack-40x40", "lunar"),
            type("bodywear", "Bodywear", "bodywearui", "BUST", "bodywear-40x40", "lunar"),
            type("neckwear", "Neckwear", "bodywearui", "BUST", "necklace-64x64", "lunar"),
            type("wings", "Wings", "bodywearui", "WING", "wings-40x40", "wings"),
            type("belts", "Belts", "bodywearui", "BELT", "belts-40x40", "lunar"),
            type("shoes", "Shoes", "bodywearui", "SHOES", "shoes-40x40", "lunar"),
            type("wristwear", "Wristwear", "backpack", null, "wristwear-40x40", "lunar"),
            type("shields", "Shields", "backpack", null, "shields-40x40", "lunar"),
            type("auras", "Auras", "", "DEFAULT", "auras-40x40", "lunar"),
            type("suits", "Suits", "", "SUITS", "suits-40x40", "lunar"),
            type("items", "Items", "", "ITEM", "item-40x40", "lunar"),
            type("sword", "Sword", "items", "ITEM", "item-40x40", "lunar"),
            type("pickaxe", "Pickaxe", "items", "ITEM", "item-40x40", "lunar"),
            type("axe", "Axe", "items", "ITEM", "item-40x40", "lunar"),
            type("shovel", "Shovel", "items", "ITEM", "item-40x40", "lunar"),
            type("hoe", "Hoe", "items", "ITEM", "item-40x40", "lunar"),
            type("hand", "Hand", "items", "ITEM", "item-40x40", "lunar"));

    private static Type type(String id, String label, String parent, String display, String icon, String store) {
        return new Type(id, label, parent, display, icon, store);
    }

    private static final class Bundled {
        private static final JsonObject VALUE = from(CosmeticCatalog.load());
    }

    public static JsonObject bundled() { return Bundled.VALUE.deepCopy(); }

    public static JsonObject from(CosmeticCatalog catalog) {
        Map<String, JsonObject> types = new LinkedHashMap<>();
        for (Type type : TYPES) {
            JsonObject value = new JsonObject();
            value.addProperty("id", type.id); value.addProperty("name", type.label);
            value.addProperty("icon", "icons/cosmetics/" + type.icon + ".png");
            value.addProperty("storeLinkName", type.store);
            value.addProperty("hasNewItems", false); value.addProperty("isShown", true);
            if (type.display != null) value.addProperty("display", type.display);
            if (!type.parent.isEmpty()) value.addProperty("parent", type.parent);
            value.add("children", new JsonArray()); types.put(type.id, value);
        }
        JsonArray roots = new JsonArray();
        for (Type type : TYPES) {
            if (type.parent.isEmpty()) roots.add(types.get(type.id));
            else types.get(type.parent).getAsJsonArray("children").add(types.get(type.id));
        }
        JsonArray items = new JsonArray();
        Map<String, JsonObject> indexes = new LinkedHashMap<>();
        for (CosmeticCatalog.Entry entry : catalog.availableEntries()) {
            JsonObject value = entry.metadata();
            JsonObject availability = new JsonObject();
            availability.addProperty("status", entry.availability().status());
            availability.addProperty("complete", entry.available());
            value.add("availability", availability);
            String category = entry.category().equals("dragon_wings") ? "wings" : entry.category();
            value.addProperty("type", category);
            if (List.of("sword", "pickaxe", "axe", "shovel", "hoe", "hand").contains(category))
                value.addProperty("itemType", category.toUpperCase(java.util.Locale.ROOT));
            if (value.has("item_material")) value.add("itemMaterial", value.get("item_material").deepCopy());
            value.addProperty("resourceLocation", entry.resource().substring(entry.resource().indexOf(':') + 1));
            value.addProperty("desiredSkin", "ASTRONAUT_DARK");
            JsonObject type = types.get(category);
            if (type != null && type.has("display")) value.add("display", type.get("display").deepCopy());
            if (!value.has("metadata")) value.add("metadata", new JsonObject());
            value.add("options", options(catalog, entry, value, indexes));
            items.add(value);
        }
        JsonObject result = new JsonObject(); result.add("items", items); result.add("types", roots);
        result.add("availability", catalog.summary()); result.addProperty("localOnly", true);
        return result;
    }

    /** Only the indexed HATS subclass reads heightOffsetRange; Gecko/category guesses are not model facts. */
    private record ModelFacts(boolean hats, JsonObject definition) { }

    private static ModelFacts modelFacts(CosmeticCatalog catalog, CosmeticCatalog.Entry entry,
                                        Map<String, JsonObject> indexes) {
        if (entry.geckolibCosmetic() || entry.resource().endsWith(".gek.json")) return new ModelFacts(false, new JsonObject());
        String mesh = entry.availability().assets().stream().filter(id -> id.endsWith(".obj")).findFirst().orElse("");
        String family = mesh.contains("/models/hats/") ? "hats" : mesh.contains("/models/bodywear/") ? "bodywear" : "";
        if (family.isEmpty()) return new ModelFacts(false, new JsonObject());
        JsonObject index = indexes.computeIfAbsent(family, key -> {
            String resource = "lunar:cosmetics/indexes/" + key + ".json";
            if (catalog.asset(resource) == null) return new JsonObject();
            try {
                return JsonParser.parseString(new String(catalog.readAsset(resource), StandardCharsets.UTF_8)).getAsJsonObject();
            } catch (IOException error) { throw new UncheckedIOException("Cannot read cosmetic model index: " + resource, error); }
        });
        JsonObject source = entry.metadata();
        String name = source.has("indexType") ? source.get("indexType").getAsString() : "";
        JsonElement definition = index.get(name);
        return new ModelFacts(family.equals("hats"), definition != null && definition.isJsonObject()
                ? definition.getAsJsonObject() : new JsonObject());
    }

    private static JsonArray options(CosmeticCatalog catalog, CosmeticCatalog.Entry entry, JsonObject item,
                                     Map<String, JsonObject> indexes) {
        ModelFacts model = modelFacts(catalog, entry, indexes);
        JsonObject definition = model.definition;
        JsonArray height = model.hats && definition.has("heightOffsetRange") && definition.get("heightOffsetRange").isJsonArray()
                ? definition.getAsJsonArray("heightOffsetRange") : new JsonArray();
        boolean hasHeight = height.size() == 2 && Float.isFinite(height.get(0).getAsFloat())
                && Float.isFinite(height.get(1).getAsFloat()) && height.get(0).getAsFloat() < height.get(1).getAsFloat();
        // The original HATS subclass overrides its attachment to HEAD; BODYWEAR uses the declared bodyPart.
        String attachment = model.hats ? "HEAD" : definition.has("bodyPart") ? definition.get("bodyPart").getAsString() : "";
        ArmorSlot armor = switch (attachment) {
            case "HEAD" -> ArmorSlot.HEAD;
            case "BODY" -> ArmorSlot.CHEST;
            case "RIGHT_LEG", "LEFT_LEG" -> ArmorSlot.LEGS;
            default -> null;
        };
        boolean showWithArmor = definition.has("showWithArmor") && definition.get("showWithArmor").getAsBoolean();
        var primary = catalog.asset(entry.resource());
        boolean cloak = entry.category().equals("cloak") && primary != null && primary.kind().equals("texture");
        OptionFacts facts = new OptionFacts(cloak, entry.category().equals("pet"), hasHeight, showWithArmor, armor);
        JsonArray declared = item.has("options") ? item.getAsJsonArray("options") : new JsonArray();
        Set<String> declaredIds = new HashSet<>();
        optionIds(declared, declaredIds);
        JsonArray result = new JsonArray();
        for (String id : CosmeticRenderPolicy.offeredOptions(facts)) {
            if (declaredIds.contains(id)) continue;
            JsonObject option = new JsonObject();
            option.addProperty("id", id);
            option.addProperty("name", switch (id) {
                case "showClothCloaksForOthers" -> "Cloth Cloak";
                case "showHatAboveHelmet" -> "Show Above Helmet";
                case "showOverChestplate" -> "Show Over Chestplate";
                case "showOverLeggings" -> "Show Over Leggings";
                case "showOverBoots" -> "Show Over Boots";
                case "flipArm" -> "Flip Shoulder";
                case "cosmeticHeight" -> "Cosmetic Height";
                default -> throw new IllegalArgumentException("Unrecovered cosmetic option: " + id);
            });
            boolean slider = id.equals("cosmeticHeight");
            option.addProperty("type", slider ? "slider" : "toggle");
            if (slider) {
                option.addProperty("value", 0f); option.addProperty("default", 0f);
                option.addProperty("min", height.get(0).getAsFloat()); option.addProperty("max", height.get(1).getAsFloat());
                option.addProperty("roundTo", 0); option.addProperty("value_type", "Float");
                option.addProperty("forceMin", true); option.addProperty("forceMax", true);
            } else {
                boolean defaults = !id.equals("showClothCloaksForOthers") && !id.equals("flipArm");
                option.addProperty("value", defaults); option.addProperty("default", defaults);
            }
            option.addProperty("isDefault", true); option.addProperty("isHidden", false);
            option.addProperty("enabled", true); option.addProperty("localOnly", true);
            option.add("children", new JsonArray()); option.add("badges", new JsonArray());
            result.add(option);
        }
        for (JsonElement option : declared) result.add(option.deepCopy());
        return result;
    }

    private static void optionIds(JsonArray options, Set<String> result) {
        for (JsonElement value : options) {
            JsonObject option = value.getAsJsonObject();
            result.add(option.get("id").getAsString());
            if (option.has("children")) optionIds(option.getAsJsonArray("children"), result);
        }
    }
}
