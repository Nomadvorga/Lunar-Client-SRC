package dev.lunarmodules.modules.packdisplay;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/** A real Minecraft 1.21.4 resource pack with an unmistakable magenta/cyan pack.png. */
public final class PackDisplayTestResourcePack {
    public static final int MAGENTA = 0xffff00ff, CYAN = 0xff00ffff;
    public static Path write(Path target) throws Exception {
        Files.createDirectories(target.toAbsolutePath().getParent());
        var image = new BufferedImage(64, 64, BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y < 64; y++) for (int x = 0; x < 64; x++)
            image.setRGB(x, y, ((x / 16 + y / 16) & 1) == 0 ? MAGENTA : CYAN);
        var png = new ByteArrayOutputStream(); ImageIO.write(image, "png", png);
        try (var zip = new ZipOutputStream(Files.newOutputStream(target))) {
            zip.putNextEntry(new ZipEntry("pack.mcmeta"));
            zip.write("{\"pack\":{\"pack_format\":46,\"description\":\"Pack Display image regression: magenta and cyan\"}}".getBytes(StandardCharsets.UTF_8));
            zip.closeEntry(); zip.putNextEntry(new ZipEntry("pack.png")); zip.write(png.toByteArray()); zip.closeEntry();
        }
        return target;
    }
    public static void main(String[] args) throws Exception { System.out.println(write(Path.of(args[0]))); }
}
