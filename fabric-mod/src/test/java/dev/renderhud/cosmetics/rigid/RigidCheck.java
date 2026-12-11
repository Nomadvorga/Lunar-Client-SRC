package dev.renderhud.cosmetics.rigid;

import com.google.gson.JsonParser;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import javax.imageio.ImageIO;

/** Standalone API/resource checks. No game or graphics initialization. */
public final class RigidCheck {
    static int assertions;
    static void check(boolean value, String message) {
        assertions++;
        if (!value) throw new AssertionError(message);
    }
    static void bits(float actual, float expected, String message) {
        check(Float.floatToRawIntBits(actual) == Float.floatToRawIntBits(expected), message + ": " + actual + " != " + expected);
    }
    static void immutable(Runnable mutation) {
        try { mutation.run(); throw new AssertionError("Mutation succeeded"); }
        catch (UnsupportedOperationException expected) { assertions++; }
    }
    public static void main(String[] args) throws Exception {
        Path root = Path.of(args[0]);
        for (var layout : RigidCloak.Layout.values()) {
            var mesh = RigidCloak.mesh(layout);
            check(mesh.quads().size() == 6, "Six cloak faces");
            check(mesh.triangles().size() == 12, "Twelve cloak triangles");
            for (var face : mesh.quads()) for (var v : face.vertices()) {
                check(v.position().x() >= -5 && v.position().x() <= 5, "Cloak x bounds");
                check(v.position().y() >= 0 && v.position().y() <= 16, "Cloak y bounds");
                check(v.position().z() >= -1 && v.position().z() <= 0, "Cloak z bounds");
                check(v.u() >= 0 && v.u() <= 1 && v.v() >= 0 && v.v() <= 1, "Frame UV bounds");
            }
            immutable(() -> mesh.quads().clear());
            immutable(() -> mesh.quads().get(0).vertices().clear());
            immutable(() -> mesh.triangles().clear());
        }
        var compact = RigidCloak.mesh(RigidCloak.Layout.COMPACT_22_17);
        bits(compact.quads().get(3).vertices().get(0).u(), 11.0f / 22.0f, "North U");
        bits(compact.quads().get(3).vertices().get(0).v(), 1.0f / 17.0f, "One-pixel top band");
        bits(compact.quads().get(5).vertices().get(0).u(), 1.0f, "South far U");
        for (long time = -2001; time <= 4001; time += 13) {
            var a = RigidWings.animation(time);
            bits(a.positive().rootX(), a.negative().rootX(), "Paired root X");
            bits(a.positive().rootY(), -a.negative().rootY(), "Paired root Y");
            bits(a.positive().rootZ(), -a.negative().rootZ(), "Paired root Z");
            bits(a.positive().tipZ(), -a.negative().tipZ(), "Paired tip Z");
        }
        var parts = RigidWings.parts(317, RigidWings.WORN_SCALE);
        check(parts.size() == 4, "Four wing parts");
        check(parts.get(0).name().equals("positive") && parts.get(2).name().equals("negative"), "Original pair order");
        immutable(() -> parts.clear());
        immutable(() -> parts.get(0).transform().operations().clear());
        for (var part : parts) {
            check(part.mesh().quads().size() == 12, "Bone plus membrane");
            int zeroArea = 0;
            for (var q : part.mesh().quads()) {
                var a = q.vertices().get(0).position();
                var b = q.vertices().get(1).position();
                var c = q.vertices().get(2).position();
                float nx = (b.y()-a.y())*(c.z()-a.z())-(b.z()-a.z())*(c.y()-a.y());
                float ny = (b.z()-a.z())*(c.x()-a.x())-(b.x()-a.x())*(c.z()-a.z());
                float nz = (b.x()-a.x())*(c.y()-a.y())-(b.y()-a.y())*(c.x()-a.x());
                if (nx == 0 && ny == 0 && nz == 0) zeroArea++;
                for (var v : q.vertices()) {
                    check(Float.isFinite(v.u()) && Float.isFinite(v.v()), "Finite wing UV");
                    var n = v.normal();
                    check(n.x()*n.x()+n.y()*n.y()+n.z()*n.z() == 1, "Unit face normal");
                }
            }
            check(zeroArea == 4, "Four degenerate membrane edge quads retained");
        }
        bits(RigidWings.animation(0).phase(), RigidWings.animation(2000).phase(), "Two-second loop");
        check(RigidCloak.layoutForFrame(704, 544) == RigidCloak.Layout.COMPACT_22_17, "9433 frame layout");
        check(RigidCloak.layoutForFrame(128, 64) == RigidCloak.Layout.CLASSIC_64_32, "Classic scaled layout");
        try { RigidCloak.layoutForFrame(704, 5440); throw new AssertionError("Full atlas accepted as frame"); }
        catch (IllegalArgumentException expected) { assertions++; }
        Path assets = root.resolve("fabric-mod/src/main/resources/assets/renderhud/cosmetics");
        check(sha256(assets.resolve("catalog.json")).equals("13dbc94f32ab20f7024e349ee653be515f0e50f13d55c5401206dca4d26787cd"), "Frozen catalog SHA-256");
        check(sha256(assets.resolve("SHA256SUMS")).equals("86256ce45e361f04d066f038802baaacefb698f4495c78a8352ee988d31f8159"), "Frozen resource manifest SHA-256");
        var metadata = JsonParser.parseString(Files.readString(assets.resolve("original/assets/lunar/cosmetics/cloaks/lunarpurp.webp.mcmeta")))
                .getAsJsonObject().getAsJsonObject("animation");
        check(metadata.get("width").getAsInt() == 704 && metadata.get("height").getAsInt() == 544, "Original 9433 cells");
        check(metadata.get("frametime").getAsInt() == 4, "Original four-tick timing");
        try (var image = ImageIO.createImageInputStream(assets.resolve("decoded/assets/lunar/cosmetics/cloaks/lunarpurp.png").toFile())) {
            var reader = ImageIO.getImageReaders(image).next();
            try {
                reader.setInput(image);
                check(reader.getWidth(0) == 704 && reader.getHeight(0) == 5440, "Actual 9433 full PNG atlas");
            } finally { reader.dispose(); }
        }
        for (int tick = 0; tick < 80; tick++) for (var q : compact.quads()) for (var v : q.vertices()) {
            int frame = (tick % 40) / 4;
            float atlasV = (frame + v.v()) / 10.0f;
            check(atlasV >= frame / 10.0f && atlasV <= (frame + 1) / 10.0f, "9433 single atlas mapping");
        }
        System.out.println("Rigid API/resource checks passed: " + assertions + " assertions");
    }
    private static String sha256(Path path) throws Exception {
        return java.util.HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(Files.readAllBytes(path)));
    }
}
