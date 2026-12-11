package dev.renderhud.cosmetics.render;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.renderhud.cosmetics.catalog.CosmeticCatalog;

import java.nio.charset.StandardCharsets;

/** Explicit standalone check of actual selected resources and texture timing; no native/game startup. */
public final class CosmeticResourceCheck {
    private static int assertions;
    private CosmeticResourceCheck() {}
    public static void main(String[] args) throws Exception {
        var catalog = CosmeticCatalog.load();
        var resources = new CosmeticResources(catalog);
        check(resources.resolve(9433).format() == CosmeticResources.Format.CLOAK, "Original cloak path");
        for (int id : new int[]{7249, 5650, 5596, 5594}) {
            var resolved = resources.resolve(id);
            check(resolved.format() == CosmeticResources.Format.GECKO, "Gecko format " + id);
            JsonObject definition = resolved.definition();
            var model = definition.get("model");
            if (model.isJsonPrimitive()) check(!resources.gecko(model.getAsString()).bones().isEmpty(), "Actual mesh " + id);
            else for (String name : model.getAsJsonObject().keySet())
                check(!resources.gecko(name).bones().isEmpty(), "Actual conditional mesh " + id);
            var animations = resources.animations(definition.get("animation").getAsString());
            check(!animations.isEmpty(), "Actual animation " + id);
            var asset = catalog.asset(resolved.texture());
            check(asset != null && asset.textureResource() != null, "Original PNG derivative " + id);
            definition.addProperty("texture", "mutated");
            check(!resolved.definition().get("texture").getAsString().equals("mutated"), "Detached definition " + id);
        }
        check(resources.resolve(5650).attachment().equals("HEAD"), "Head attachment");
        check(resources.resolve(5596).attachment().equals("SHOULDER"), "Shoulder attachment");
        var texture = catalog.asset(resources.resolve(9433).texture());
        var metadata = JsonParser.parseString(new String(catalog.readAsset(texture.id() + ".mcmeta"), StandardCharsets.UTF_8)).getAsJsonObject();
        var frames = CosmeticTextureFrames.read(metadata, texture.decodedPng().width(), texture.decodedPng().height());
        check(frames.width() == 704 && frames.height() == 544 && frames.frames().size() == 10, "Original cloak frame dimensions");
        check(frames.frame(0) == 0 && frames.frame(3.99) == 0 && frames.frame(4) == 1, "Original four-tick cloak timing");
        check(frames.frame(39.99) == 9 && frames.frame(40) == 0, "Atlas looping");
        var ordered = CosmeticTextureFrames.read(JsonParser.parseString("{\"animation\":{\"height\":8,\"frametime\":2,\"frames\":[2,{\"index\":0,\"time\":5},1]}}").getAsJsonObject(), 8, 24);
        check(ordered.frame(0) == 2 && ordered.frame(2) == 0 && ordered.frame(7) == 1 && ordered.frame(9) == 2, "Explicit source frame order/timing");
        check(ordered.x(ordered.frame(0)) == 0 && ordered.y(ordered.frame(0)) == 16, "Static first source frame is cropped even without product animation");
        var grid = CosmeticTextureFrames.read(JsonParser.parseString("{\"animation\":{\"width\":4,\"height\":8,\"frametime\":4,\"interpolate\":true,\"frames\":[3,0,1,2]}}").getAsJsonObject(), 8, 16);
        check(grid.width() == 4 && grid.height() == 8 && grid.atlasWidth() == 8 && grid.atlasHeight() == 16, "Independent source cell dimensions");
        check(grid.x(grid.frame(0)) == 4 && grid.y(grid.frame(0)) == 8, "Row-major source frame rectangle");
        check(grid.x(grid.frame(4)) == 0 && grid.y(grid.frame(4)) == 0, "Explicit horizontal-grid frame sequence");
        check(grid.sample(2.5).frame() == 3 && grid.sample(2.5).nextFrame() == 0 && grid.sample(2.5).blend() == .5, "Interpolation follows source frame duration at tick cadence");
        check(grid.frame(16) == 3 && grid.frame(-1) == 2, "Grid animation wraps in both clock directions");
        var horizontal = CosmeticTextureFrames.read(JsonParser.parseString("{\"animation\":{}}").getAsJsonObject(), 24, 8);
        check(horizontal.width() == 8 && horizontal.height() == 8 && horizontal.frames().size() == 3
                && horizontal.x(2) == 16 && horizontal.y(2) == 0, "Default square cells support a horizontal strip");
        var plain = CosmeticTextureFrames.read(null, 24, 8);
        check(plain.width() == 24 && plain.height() == 8 && plain.frames().size() == 1, "Missing metadata preserves the original static image");
        boolean invalid = false;
        try { CosmeticTextureFrames.read(JsonParser.parseString("{\"animation\":{\"height\":7}}").getAsJsonObject(), 8, 24); }
        catch (IllegalArgumentException expected) { invalid = true; }
        check(invalid, "Malformed frame dimensions rejected");
        for (String malformed : new String[]{"{\"width\":0}", "{\"height\":8.5}", "{\"frames\":[0.5]}",
                "{\"frames\":[-1]}", "{\"frames\":[3]}", "{\"frametime\":0}", "{\"frames\":[{\"time\":2}]}",
                "{\"frames\":[{\"index\":0,\"time\":0}]}", "{\"frametime\":2147483648}"}) {
            invalid = false;
            try { CosmeticTextureFrames.read(JsonParser.parseString("{\"animation\":" + malformed + "}").getAsJsonObject(), 8, 24); }
            catch (IllegalArgumentException expected) { invalid = true; }
            check(invalid, "Malformed source frame index/timing rejected: " + malformed);
        }
        int legacy = 0;
        for (var entry : catalog.availableEntries()) {
            if (entry.geckolibCosmetic() || java.util.Set.of("cloak", "wings", "dragon_wings").contains(entry.category())) continue;
            var selected = resources.resolve(entry.id()); legacy++;
            check(selected.format() == CosmeticResources.Format.INDEXED && selected.indexedMesh() != null, "Legacy mesh resolves " + entry.id());
            check(!selected.definition().has("transformations"), "Raw legacy overrides do not manufacture expanded defaults " + entry.id());
            var definition = resources.indexedDefinition(selected);
            check(definition.evidence() == dev.renderhud.cosmetics.indexed.IndexedDefinitions.Evidence.SUPPLEMENTAL_SPARSE
                    && definition.bodyPart().name().equals(selected.attachment()), "Portable sparse definition owns native attachment " + entry.id());
        }
        check(legacy == 1379, "All 1379 legacy entries retain the correct flat index lookup");
        System.out.println("CosmeticResourceCheck: " + assertions + " assertions passed on actual screenshot assets");
    }
    private static void check(boolean condition, String message) { assertions++; if (!condition) throw new AssertionError(message); }
}
