package dev.renderhud.cosmetics.render;

import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.renderhud.cosmetics.catalog.CosmeticCatalog;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashSet;

/** Executes the production cell/timing decoder over the complete frozen texture metadata corpus. */
public final class CosmeticAtlasCheck {
    private static int assertions;

    public static void main(String[] args) throws Exception {
        var catalog = CosmeticCatalog.load();
        var invalid = new JsonArray();
        var invalidIds = new LinkedHashSet<Integer>();
        int textures = 0, animated = 0, valid = 0, largeAtlases = 0, largeFrames = 0;
        int maxFrameWidth = 0, maxFrameHeight = 0;
        for (var asset : catalog.assets()) {
            var png = asset.decodedPng();
            if (png == null) continue;
            textures++;
            if (png.width() > 4096 || png.height() > 4096) largeAtlases++;
            JsonObject metadata = catalog.asset(asset.id() + ".mcmeta") == null ? null
                    : JsonParser.parseString(new String(catalog.readAsset(asset.id() + ".mcmeta"), StandardCharsets.UTF_8)).getAsJsonObject();
            if (metadata != null) animated++;
            final CosmeticTextureFrames frames;
            try { frames = CosmeticTextureFrames.read(metadata, png.width(), png.height()); }
            catch (IllegalArgumentException unsupported) {
                JsonObject row = new JsonObject();
                row.addProperty("resource", asset.id()); row.addProperty("width", png.width()); row.addProperty("height", png.height());
                row.addProperty("reason", unsupported.getCause() == null ? unsupported.toString() : unsupported.getCause().toString());
                row.add("metadata", metadata);
                JsonArray owners = new JsonArray();
                for (var entry : catalog.entries()) if (entry.availability().assets().stream().anyMatch(
                        id -> catalog.asset(id) != null && catalog.asset(id).id().equals(asset.id()))) {
                    owners.add(entry.id()); invalidIds.add(entry.id());
                }
                row.add("cosmeticIds", owners); invalid.add(row); continue;
            }
            valid++;
            if (frames.width() > 4096 || frames.height() > 4096) largeFrames++;
            maxFrameWidth = Math.max(maxFrameWidth, frames.width());
            maxFrameHeight = Math.max(maxFrameHeight, frames.height());
            long elapsed = 0;
            for (var frame : frames.frames()) {
                int x = frames.x(frame.index()), y = frames.y(frame.index());
                check(x >= 0 && y >= 0 && x + frames.width() <= png.width() && y + frames.height() <= png.height(), "Source frame escaped atlas: " + asset.id());
                check(frames.frame(elapsed) == frame.index(), "Source sequence boundary differs: " + asset.id());
                check(frames.frame(elapsed + frame.ticks() - .25) == frame.index(), "Source duration differs: " + asset.id());
                elapsed += frame.ticks();
            }
            check(elapsed == frames.duration() && frames.frame(elapsed) == frames.frames().getFirst().index(), "Source loop duration differs: " + asset.id());
            check(frames.frame(-.25) == frames.frames().getLast().index(), "Source negative time differs: " + asset.id());
        }
        check(textures == 6493, "Frozen texture corpus changed");
        check(invalid.size() == 1 && invalidIds.equals(java.util.Set.of(5381)), "Unexpected unsupported atlas metadata: " + invalid);
        JsonObject report = new JsonObject();
        report.addProperty("checksPassed", true); report.addProperty("assertions", assertions);
        report.addProperty("textures", textures); report.addProperty("metadataFiles", animated);
        report.addProperty("validLayouts", valid); report.addProperty("atlasesOver4096", largeAtlases);
        report.addProperty("framesOver4096", largeFrames); report.addProperty("maxFrameWidth", maxFrameWidth); report.addProperty("maxFrameHeight", maxFrameHeight);
        report.add("unsupportedOriginalMetadata", invalid);
        report.addProperty("scope", "Production frame decoder, hash-verified original mcmeta, recorded PNG dimensions; no GPU or rendering acceptance");
        String json = new GsonBuilder().setPrettyPrinting().create().toJson(report) + "\n";
        if (args.length == 1) { Path output = Path.of(args[0]); Files.createDirectories(output.toAbsolutePath().getParent()); Files.writeString(output, json); }
        System.out.println(json);
    }

    private static void check(boolean condition, String message) {
        assertions++;
        if (!condition) throw new AssertionError(message);
    }
}
