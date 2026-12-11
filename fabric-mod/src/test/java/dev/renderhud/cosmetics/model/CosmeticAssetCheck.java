package dev.renderhud.cosmetics.model;

import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import dev.renderhud.cosmetics.catalog.CosmeticCatalog;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

/** Decodes the actual packaged corpus; does not claim animation/runtime visual equivalence. */
public final class CosmeticAssetCheck {
    public static void main(String[] args) throws Exception {
        CosmeticCatalog catalog = CosmeticCatalog.load();
        Map<String,Integer> counts = new LinkedHashMap<>();
        JsonArray results = new JsonArray();
        int failures = 0;
        for (var asset : catalog.assets()) {
            String kind = asset.kind();
            if (!kind.equals("geometry") && !kind.equals("animation") && !asset.id().endsWith(".obj")) continue;
            JsonObject result = new JsonObject();
            result.addProperty("id",asset.id()); result.addProperty("sha256",asset.sha256());
            result.addProperty("kind",kind);
            try {
                String text = new String(catalog.readAsset(asset.id()), StandardCharsets.UTF_8);
                if (kind.equals("geometry")) {
                    var model = GeckoModelDecoder.decode(text);
                    result.addProperty("bones",model.bones().size());
                    result.addProperty("cubes",model.bones().values().stream().mapToInt(b->b.cubes().size()).sum());
                    result.addProperty("quads",model.bones().values().stream().flatMap(b->b.cubes().stream()).mapToInt(c->c.quads().size()).sum());
                    result.addProperty("unsupportedFeatures",model.unsupportedFeatures().size());
                } else if (kind.equals("animation")) {
                    var clips = GeckoAnimationDecoder.decode(text);
                    result.addProperty("clips",clips.size());
                    result.addProperty("unsupportedFeatures",clips.values().stream().mapToInt(a->a.unsupportedFeatures().size()).sum());
                } else {
                    var mesh = LegacyObjDecoder.decode(text);
                    result.addProperty("polygons",mesh.polygons().size());
                    result.addProperty("unsupportedFeatures",mesh.unsupportedFeatures().size());
                    var original = LegacyObjDecoder.decodeOriginal(text);
                    result.addProperty("originalTriangles",original.polygons().size());
                }
                counts.merge(kind,1,Integer::sum); result.addProperty("decoded",true);
            } catch (RuntimeException ex) {
                failures++; result.addProperty("decoded",false); result.addProperty("error",ex.toString());
            }
            results.add(result);
        }
        JsonObject report = new JsonObject();
        report.addProperty("scope","actual packaged GEO/animation/OBJ decode; rendering and expression evaluation not validated");
        report.add("decodedCounts",new GsonBuilder().create().toJsonTree(counts));
        report.addProperty("failures",failures); report.add("assets",results);
        if(args.length>0) Files.writeString(Path.of(args[0]),new GsonBuilder().setPrettyPrinting().create().toJson(report)+"\n");
        System.out.println("Actual cosmetic decode counts: "+counts+"; failures="+failures);
        if(failures>0) throw new AssertionError("See actual asset decode report for "+failures+" failures");
    }
}
