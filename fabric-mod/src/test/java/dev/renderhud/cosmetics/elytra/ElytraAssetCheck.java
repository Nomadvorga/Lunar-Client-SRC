package dev.renderhud.cosmetics.elytra;

import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.renderhud.cosmetics.catalog.CosmeticCatalog;

import javax.imageio.ImageIO;
import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.HexFormat;

/** Exact local catalog bytes, derivative integrity and every converted pixel of all ten 9433 frames. */
public final class ElytraAssetCheck {
    private static int assertions;

    public static void main(String[] args) throws Exception {
        CosmeticCatalog catalog = CosmeticCatalog.load();
        CosmeticCatalog.Entry entry = catalog.entry(9433).orElseThrow();
        check(entry.category().equals("cloak") && entry.animated() && entry.availability().complete(), "Actual 9433 metadata");
        JsonArray dependencies = new JsonArray();
        for (String id : entry.availability().assets()) {
            CosmeticCatalog.Asset asset = catalog.asset(id);
            byte[] original = catalog.readAsset(id);
            check(original.length == asset.bytes() && digest(original).equals(asset.sha256()), "Original dependency " + id);
            JsonObject dependency = new JsonObject();
            dependency.addProperty("resource", id); dependency.addProperty("sha256", digest(original));
            dependency.addProperty("bytes", original.length); dependencies.add(dependency);
        }
        byte[] webp = catalog.readAsset(entry.resource());
        check(new String(webp, 0, 4, StandardCharsets.US_ASCII).equals("RIFF")
                && new String(webp, 8, 4, StandardCharsets.US_ASCII).equals("WEBP"), "Actual WebP source container");
        byte[] png = catalog.readTexture(entry.resource());
        ElytraImage source = OriginalElytraReference.pixels(ImageIO.read(new ByteArrayInputStream(png)));
        check(source.width() == 704 && source.height() == 5440, "Original atlas dimensions");
        String rgbaHash = digest(source.rgba());
        String recordedRgba = null;
        for (JsonElement value : catalog.snapshot().getAsJsonArray("assets")) {
            JsonObject asset = value.getAsJsonObject();
            if (asset.get("id").getAsString().equals(entry.resource()))
                recordedRgba = asset.getAsJsonObject("decodedPng").get("rgba8Sha256").getAsString();
        }
        check(rgbaHash.equals(recordedRgba), "PNG decode matches the importer's recorded WebP RGBA pixels");
        String mcmeta = new String(catalog.readAsset(entry.resource() + ".mcmeta"), StandardCharsets.UTF_8);
        var metadata = CloakElytraAnimation.decodeVertical(mcmeta, source.width());
        var clock = new CloakElytraAnimation(metadata, source.height());
        check(clock.frameCount() == 10 && metadata.frameHeight() == 544 && metadata.defaultFrameTicks() == 4,
                "Actual metadata has ten 544-pixel frames at four ticks");
        int[] unchanged = source.argb();
        var converted = CloakElytraConverter.convertAnimated(source, clock.frameCount());
        check(Arrays.equals(unchanged, source.argb()), "Actual source pixels are immutable");
        check(converted.sourceScale() == 32 && converted.frameCount() == 10, "Original source scale/count");
        check(converted.image().width() == 704 && converted.image().height() == 3520
                && converted.frameHeight() == 352, "Original LOW postprocess dimensions");
        ElytraImage reference = OriginalElytraReference.pixels(OriginalElytraReference.convert(source, 32, 10, true));
        int[] actualPixels = converted.image().argb(), referencePixels = reference.argb();
        check(actualPixels.length == 2_478_080 && actualPixels.length == referencePixels.length, "All original output pixels included");
        for (int i = 0; i < actualPixels.length; i++) {
            if (actualPixels[i] != referencePixels[i]) throw new AssertionError("9433 output differs at "
                    + i % 704 + "," + i / 704 + ": expected " + Integer.toHexString(referencePixels[i])
                    + ", actual " + Integer.toHexString(actualPixels[i]));
        }
        assertions++;
        check(Arrays.equals(ElytraImage.fromRgba(source.width(), source.height(), source.rgba()).argb(), source.argb()), "Actual RGBA input path");
        check(Arrays.equals(ElytraImage.fromRgba(converted.image().width(), converted.image().height(), converted.image().rgba()).argb(), actualPixels), "Actual RGBA output path");
        JsonArray frames = new JsonArray();
        for (int index = 0; index < 10; index++) {
            ElytraImage frame = converted.frame(index), expected = reference.rows(index * 352, 352);
            check(Arrays.equals(frame.argb(), expected.argb()), "Full pixel reference for actual frame " + index);
            long nontransparent = Arrays.stream(frame.argb()).filter(pixel -> pixel >>> 24 != 0).count();
            check(nontransparent > 0 && nontransparent < (long)frame.width() * frame.height(), "Actual wing mask " + index);
            check(frame.pixel(0, 0) == 0 && frame.pixel(703, 351) == 0, "Blank outside wing regions " + index);
            JsonObject item = new JsonObject();
            item.addProperty("index", index); item.addProperty("sourceFirstRow", index * 544);
            item.addProperty("sourceRgba8Sha256", digest(source.rows(index * 544, 544).rgba()));
            item.addProperty("convertedFirstRow", index * 352); item.addProperty("convertedWidth", 704); item.addProperty("convertedHeight", 352);
            item.addProperty("rgba8Sha256", digest(frame.rgba())); item.addProperty("referenceRgba8Sha256", digest(expected.rgba()));
            item.addProperty("nontransparentPixels", nontransparent); frames.add(item);
        }
        check(!frames.get(0).getAsJsonObject().get("rgba8Sha256").equals(frames.get(1).getAsJsonObject().get("rgba8Sha256")), "Actual consecutive frames differ");
        JsonArray timeline = new JsonArray();
        for (int step = 0; step <= 10; step++) {
            long now = step * 200L;
            int frame = step == 0 ? clock.frame() : clock.update(now);
            check(frame == step % 10, "Actual four-tick frame clock " + step);
            check(Arrays.equals(converted.frame(frame).argb(), reference.rows(frame * 352, 352).argb()), "Clock selects actual converted frame " + step);
            JsonObject sample = new JsonObject(); sample.addProperty("nowMillis", now); sample.addProperty("frame", frame); timeline.add(sample);
        }
        check(clock.update(10000) == 1, "Observed clock discards missed frames");
        var policy = new CloakElytraPolicy.Inputs(true, true, true, true, true, false);
        check(CloakElytraPolicy.action(policy, true) == CloakElytraPolicy.Action.USE_CONVERTED_TEXTURE, "Actual available 9433 eligible with native player visibility inputs");
        JsonObject receipt = new JsonObject();
        receipt.addProperty("scope", "actual-9433-cloak-to-elytra"); receipt.addProperty("cosmeticId", 9433);
        receipt.addProperty("assertions", assertions); receipt.addProperty("pixelsCompared", actualPixels.length);
        receipt.addProperty("gameLaunched", false); receipt.addProperty("originalClassesExecuted", false); receipt.addProperty("renderedFidelityValidated", false);
        receipt.addProperty("reference", "test-only independent inverse-region AWT reconstruction from hashed original source/bytecode");
        receipt.add("dependencies", dependencies); receipt.addProperty("decodedPngSha256", digest(png));
        receipt.addProperty("sourceRgba8Sha256", rgbaHash); receipt.addProperty("sourceWidth", source.width()); receipt.addProperty("sourceHeight", source.height());
        receipt.addProperty("sourceScale", 32); receipt.addProperty("convertedAtlasWidth", 704); receipt.addProperty("convertedAtlasHeight", 3520);
        receipt.addProperty("rgba8Sha256", digest(converted.image().rgba())); receipt.addProperty("referenceRgba8Sha256", digest(reference.rgba()));
        receipt.add("frames", frames); receipt.add("timeline", timeline);
        Files.writeString(Path.of(args[0], "elytra-asset-check.json"), new GsonBuilder().setPrettyPrinting().create().toJson(receipt) + "\n");
        System.out.println("ElytraAssetCheck passed: " + assertions + " assertions; 9433, 10 actual frames, " + actualPixels.length + " exact output pixels");
    }

    private static String digest(byte[] bytes) throws Exception {
        return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(bytes));
    }
    private static void check(boolean condition, String label) { if (!condition) throw new AssertionError(label); assertions++; }
}
