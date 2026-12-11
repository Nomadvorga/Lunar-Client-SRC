package dev.renderhud.cosmetics.catalog;

import com.google.gson.JsonObject;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.StringReader;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/** Standalone local asset/integrity checks, runnable without a Minecraft process. */
public final class CosmeticCatalogCheck {
    private static int checks;

    public static void main(String[] args) throws Exception {
        CosmeticCatalog catalog = CosmeticCatalog.load();
        check(catalog.entries().size() == 5860, "all original metadata entries");
        check(catalog.availableEntries().size() == catalog.summary().get("complete").getAsInt(), "complete local dependency closures");
        check(catalog.emotes().size() == 184, "real emote definitions");
        check(catalog.assets().size() == catalog.summary().get("assets").getAsInt(), "original asset inventory");
        Set<Integer> ids = new HashSet<>();
        for (CosmeticCatalog.Entry entry : catalog.entries()) {
            check(ids.add(entry.id()), "unique cosmetic ID " + entry.id());
            if (entry.available()) {
                check(entry.availability().missing().isEmpty(), "no missing dependency on " + entry.id());
                check(catalog.readAsset(entry.resource()).length > 0, "actual primary bytes for " + entry.id());
                for (String dependency : entry.availability().assets()) {
                    check(catalog.readAsset(dependency).length > 0, "actual dependency bytes for " + dependency);
                }
            }
        }
        for (int id : List.of(9433, 7249, 5650, 5596, 5594)) {
            CosmeticCatalog.Entry entry = catalog.entry(id).orElseThrow();
            check(entry.available(), "requested sample has real local assets: " + id);
        }
        check(catalog.entries().stream().filter(entry -> entry.availability().partial()).count()
                == catalog.summary().get("partial").getAsInt(), "partial downloads accurately counted");
        int pngCount = 0;
        for (CosmeticCatalog.Asset asset : catalog.assets()) {
            check(catalog.readAsset(asset.id()).length == asset.bytes(), "all imported original SHA-256 hashes: " + asset.id());
            if (asset.decodedPng() != null) {
                pngCount++;
                byte[] png = catalog.readTexture(asset.id());
                check(png[0] == (byte) 0x89 && png[1] == 'P' && png[2] == 'N' && png[3] == 'G', "decoded PNG signature");
                check(asset.textureResource().startsWith("renderhud:cosmetics/decoded/"), "native texture identifier");
            }
        }
        check(pngCount == catalog.assets().stream().filter(asset -> asset.id().endsWith(".webp")).count(), "all cached WebP textures decoded");
        CosmeticCatalog.Asset purple = catalog.asset("lunar:cosmetics/cloaks/lunarpurp.webp");
        check(purple != null && catalog.asset("lunar-jit:cosmetics/cloaks/lunarpurp.webp") != null, "original and JIT namespaces resolve");
        check(purple.decodedPng().width() == 704 && purple.decodedPng().height() == 5440, "animated cloak atlas preserved");
        check(catalog.asset("lunar:../account") == null && catalog.asset("lunar:/absolute") == null, "unsafe resource lookup rejected");
        check(catalog.asset("https://host/texture.png") == null, "URL lookup rejected");
        check(catalog.entry(-1).isEmpty(), "unknown ID does not create metadata");

        JsonObject snapshot = catalog.snapshot();
        snapshot.getAsJsonArray("cosmetics").get(0).getAsJsonObject().addProperty("name", "modified");
        check(!catalog.entries().getFirst().name().equals("modified"), "snapshot is detached");
        JsonObject entryCopy = catalog.entry(5650).orElseThrow().toJson();
        entryCopy.addProperty("name", "modified");
        check(catalog.entry(5650).orElseThrow().name().equals("Earmuffs (Purple)"), "entry JSON is detached");
        check(!catalog.entry(5650).orElseThrow().metadata().has("availability"), "public metadata excludes importer fields");
        try {
            catalog.availableEntries().clear();
            throw new AssertionError("mutable complete entry list");
        } catch (UnsupportedOperationException expected) { checks++; }
        JsonObject unsafeManifest = catalog.snapshot();
        unsafeManifest.getAsJsonArray("assets").get(0).getAsJsonObject().addProperty("resourcePath", CosmeticCatalog.ROOT + "../private");
        try {
            CosmeticCatalog.read(new StringReader(unsafeManifest.toString()), path -> new ByteArrayInputStream(new byte[0]));
            throw new AssertionError("accepted traversal path");
        } catch (IllegalArgumentException expected) { checks++; }
        CosmeticCatalog tampered = CosmeticCatalog.read(new StringReader(catalog.snapshot().toString()),
                path -> new ByteArrayInputStream(new byte[]{1}));
        try {
            tampered.readAsset("lunar:cosmetics/cloaks/lunarpurp.webp");
            throw new AssertionError("accepted modified bytes");
        } catch (IOException expected) { checks++; }
        System.out.println("CosmeticCatalogCheck passed: " + checks + " checks; "
                + catalog.entries().size() + " records, " + catalog.availableEntries().size() + " complete sets, "
                + catalog.assets().size() + " original assets, " + pngCount + " decoded textures.");
    }

    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
        checks++;
    }
}
