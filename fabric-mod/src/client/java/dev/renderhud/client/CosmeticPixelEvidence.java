package dev.renderhud.client;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import dev.renderhud.client.web.WebOsrBackend;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.HashSet;
import java.util.HexFormat;

/** Readback only: observes the production renderer's original image sources without drawing a probe model. */
final class CosmeticPixelEvidence {
    private CosmeticPixelEvidence() { }

    static JsonObject capture(MenuController menus, Path output, String scene, String requiredId) throws Exception {
        JsonObject result = menus.cosmeticSnapshot();
        JsonArray images = new JsonArray();
        result.add("nativeFrames", images);
        Path directory = output.resolve("cosmetic-pixels");
        Files.createDirectories(directory);
        boolean found = false;
        for (String id : menus.web().imageSourceIds()) {
            if (!requiredId.isEmpty() && !requiredId.equals(id)) continue;
            var frame = menus.web().copyImageSource(id).orElseThrow();
            var pixels = frame.bottomUpBgra();
            BufferedImage image = new BufferedImage(frame.width(), frame.height(), BufferedImage.TYPE_INT_ARGB);
            int visible = 0, transparent = 0, purple = 0;
            int minX = frame.width(), minY = frame.height(), maxX = -1, maxY = -1;
            var colors = new HashSet<Integer>();
            for (int y = 0; y < frame.height(); y++) for (int x = 0; x < frame.width(); x++) {
                int offset = ((frame.height() - 1 - y) * frame.width() + x) * 4;
                int b = pixels.get(offset) & 255, g = pixels.get(offset + 1) & 255;
                int r = pixels.get(offset + 2) & 255, a = pixels.get(offset + 3) & 255;
                int argb = a << 24 | r << 16 | g << 8 | b;
                image.setRGB(x, y, argb);
                if (a == 0) transparent++;
                if (a > 16) {
                    visible++; colors.add(argb);
                    minX = Math.min(minX, x); minY = Math.min(minY, y);
                    maxX = Math.max(maxX, x); maxY = Math.max(maxY, y);
                    if (r > 35 && b > 45 && r > g * 1.15 && b > g * 1.25) purple++;
                }
            }
            Path file = directory.resolve(scene + "-" + id + ".png");
            if (!ImageIO.write(image, "PNG", file.toFile())) throw new IllegalStateException("PNG encoder unavailable");
            JsonObject row = new JsonObject();
            row.addProperty("id", id); row.addProperty("width", frame.width()); row.addProperty("height", frame.height());
            row.addProperty("file", output.relativize(file).toString().replace('\\', '/'));
            row.addProperty("sha256", HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(Files.readAllBytes(file))));
            row.addProperty("visiblePixels", visible); row.addProperty("transparentPixels", transparent);
            row.addProperty("purplePixels", purple); row.addProperty("distinctVisibleColors", colors.size());
            row.addProperty("minX", minX); row.addProperty("minY", minY); row.addProperty("maxX", maxX); row.addProperty("maxY", maxY);
            row.addProperty("source", "Production GL framebuffer -> original IMGSRC-V1 image-source buffer, bottom-up BGRA readback");
            row.addProperty("passed", visible >= 16 && transparent > 0 && colors.size() >= 4);
            images.add(row);
            found |= row.get("passed").getAsBoolean();
        }
        result.addProperty("passed", found);
        result.addProperty("requiredSource", requiredId);
        result.addProperty("scope", "Actual native pixels and original model payloads; visual correspondence requires review of these PNGs and the Minecraft screenshot");
        return result;
    }
}
