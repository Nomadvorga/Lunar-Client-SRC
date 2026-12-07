import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;

/** JDK-only regression checks for the production artifact verifier. Run from fabric-mod. */
public final class ShaderPackagingChecks {
    public static void main(String[] args) throws Exception {
        Map<String, byte[]> files = new LinkedHashMap<>();
        Path root = Path.of("tools/inventory-pack/resources/assets/minecraft");
        try (var paths = Files.walk(root)) {
            for (Path source : paths.filter(Files::isRegularFile).sorted().toList()) {
                String suffix = root.relativize(source).toString().replace('\\', '/');
                String prefix = suffix.startsWith("shaders/") || suffix.startsWith("post_effect/")
                        ? "assets/renderhud/recovered/minecraft/" : "assets/minecraft/";
                files.put(prefix + suffix, Files.readAllBytes(source));
            }
        }
        Path nativeRoot = Path.of("src/main/resources");
        try (var paths = Files.walk(nativeRoot.resolve("assets/renderhud/shaders/deobfuscated"))) {
            for (Path source : paths.filter(Files::isRegularFile).toList())
                files.put(nativeRoot.relativize(source).toString().replace('\\', '/'), Files.readAllBytes(source));
        }
        Path scratch = Files.createTempDirectory("renderhud-shader-packaging-");
        try {
            verify(scratch.resolve("valid.jar"), files, null);
            String recovered = "assets/renderhud/recovered/minecraft/";
            String shader = "shaders/program/menu_blur.json", chain = "post_effect/menu_blur_core_v1_21_9.json";
            var rawShader = new LinkedHashMap<>(files);
            rawShader.put("assets/minecraft/" + shader, files.get(recovered + shader));
            verify(scratch.resolve("raw-shader.jar"), rawShader, "Recovered shader exposed to native discovery:");
            var rawChain = new LinkedHashMap<>(files);
            rawChain.put("assets/minecraft/" + chain, files.get(recovered + chain));
            verify(scratch.resolve("raw-chain.jar"), rawChain, "Recovered shader exposed to native discovery:");
            var missing = new LinkedHashMap<>(files);
            missing.remove(recovered + shader);
            verify(scratch.resolve("missing-recovered.jar"), missing, "Missing packaged asset:");
            var changed = new LinkedHashMap<>(files);
            changed.put(recovered + shader, new byte[]{0});
            verify(scratch.resolve("changed-recovered.jar"), changed, "Changed packaged asset:");
            var nativeMissing = new LinkedHashMap<>(files);
            nativeMissing.remove("assets/renderhud/shaders/deobfuscated/fullscreen.vsh");
            verify(scratch.resolve("missing-native.jar"), nativeMissing, "Missing packaged asset:");
            var textureMissing = new LinkedHashMap<>(files);
            textureMissing.remove("assets/minecraft/textures/misc/unknown_server.png");
            verify(scratch.resolve("missing-texture.jar"), textureMissing, "Missing packaged asset:");
            var extra = new LinkedHashMap<>(files);
            extra.put(recovered + "shaders/unexpected.json", new byte[]{0});
            verify(scratch.resolve("unknown-recovered.jar"), extra, "Recovered asset has no original:");
            System.out.println("PASS shader packaging verifier: exact fixture accepted; seven invalid artifacts rejected");
        } finally {
            try (var paths = Files.list(scratch)) {
                for (Path path : paths.toList()) Files.delete(path);
            }
            Files.delete(scratch);
        }
    }

    private static void verify(Path artifact, Map<String, byte[]> files, String expectedFailure) throws Exception {
        try (var out = new ZipOutputStream(Files.newOutputStream(artifact))) {
            for (var file : files.entrySet()) {
                out.putNextEntry(new ZipEntry(file.getKey()));
                out.write(file.getValue());
                out.closeEntry();
            }
        }
        try (var zip = new ZipFile(artifact.toFile())) {
            VerifyDistribution.verifyShaderPackaging(zip);
            if (expectedFailure != null) throw new AssertionError("Invalid artifact accepted: " + artifact);
        } catch (IllegalStateException failure) {
            if (expectedFailure == null || !failure.getMessage().startsWith(expectedFailure)) throw failure;
        }
    }
}
