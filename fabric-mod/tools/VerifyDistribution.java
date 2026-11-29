import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.HexFormat;
import java.util.Set;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;

/** Checks the actual production artifact, without running Minecraft or third-party code. */
public final class VerifyDistribution {
    public static void main(String[] args) throws Exception {
        Path jar = Path.of(args[0]);
        try (ZipFile zip = new ZipFile(jar.toFile())) {
            for (String entry : Set.of("fabric.mod.json", "renderhud.client.mixins.json", "renderhud.refmap.json",
                    "dev/renderhud/client/RenderHudClient.class", "dev/renderhud/client/LunarModsScreen.class",
                    "dev/renderhud/client/mixin/TitleScreenMixin.class", "assets/renderhud/web/bridge.js",
                    "dev/renderhud/menu/NativeFpsSettings.class", "dev/renderhud/menu/NativeFpsSettingsLayout.class",
                    "dev/renderhud/menu/LunarShapeGeometry.class",
                    "assets/renderhud/lunar-ui/icons/settings/arrow-left-32x32.png",
                    "assets/renderhud/lunar-ui/icons/settings/reset-16x16.png",
                    "assets/renderhud/lunar-ui/icons/settings/arrow-right-18x18.png",
                    "assets/renderhud/lunar-ui/ui/components/hue_selector.png", "assets/renderhud/lunar-ui/ui/components/alpha_selector.png",
                    "assets/renderhud/lunar-ui/icons/reset-position-24x24.png", "assets/renderhud/lunar-ui/icons/reset-settings-24x24.png",
                    "assets/renderhud/lunar-ui/fonts/roboto-bold.ttf", "assets/renderhud/textures/menu/panorama_0.png"))
                if (zip.getEntry(entry) == null) throw new IllegalStateException("Missing production entry: " + entry);
            String metadata;
            try (var in = zip.getInputStream(zip.getEntry("fabric.mod.json"))) { metadata = new String(in.readAllBytes(), java.nio.charset.StandardCharsets.UTF_8); }
            if (args.length < 2 || !metadata.contains("\"version\": \"" + args[1] + "\"") || !metadata.contains("\"environment\": \"client\""))
                throw new IllegalStateException("Unexpected production metadata");
            String config;
            try (var in = zip.getInputStream(zip.getEntry("renderhud.client.mixins.json"))) { config = new String(in.readAllBytes(), java.nio.charset.StandardCharsets.UTF_8); }
            if (!config.contains("\"refmap\": \"renderhud.refmap.json\"")) throw new IllegalStateException("Mixin has no production refmap reference");
            String refmap;
            try (var in = zip.getInputStream(zip.getEntry("renderhud.refmap.json"))) { refmap = new String(in.readAllBytes(), java.nio.charset.StandardCharsets.UTF_8); }
            if (!refmap.contains("dev/renderhud/client/mixin/TitleScreenMixin")
                    || !refmap.contains("setScreen(Lnet/minecraft/client/gui/screen/Screen;)V")
                    || !refmap.contains("Lnet/minecraft/class_310;method_1507(Lnet/minecraft/class_437;)V"))
                throw new IllegalStateException("Missing setScreen intermediary mapping in production refmap");
            int count = 0;
            boolean nativeFound = false, jsFound = false, cssFound = false;
            try (var nested = new ZipInputStream(zip.getInputStream(zip.getEntry("assets/renderhud/web/runtime.zip")))) {
                for (var entry = nested.getNextEntry(); entry != null; entry = nested.getNextEntry()) {
                    if (entry.isDirectory()) continue;
                    count++;
                    String name = entry.getName();
                    if (name.equals("natives/WebOSR-Binding.dll")) nativeFound = true;
                    if (name.equals("ui/static/index.js") || name.equals("ui/assets/index.css")) {
                        String actual = hash(nested);
                        try (var expected = Files.newInputStream(Path.of("tools/web-runtime/runtime").resolve(name))) {
                            if (!actual.equals(hash(expected))) throw new IllegalStateException("Changed original bundle: " + name);
                        }
                        if (name.endsWith("index.js")) jsFound = true; else cssFound = true;
                    }
                }
            }
            if (!nativeFound || !jsFound || !cssFound || count < 950) throw new IllegalStateException("Incomplete embedded runtime");
            System.out.println("PASS production entrypoint, client mixin + refmap, fonts, panorama, embedded runtime and byte-exact JS/CSS (" + count + " files)");
        }
        try (var in = Files.newInputStream(jar)) { System.out.println("SHA-256 " + hash(in)); }
        System.out.println("Artifact " + jar + " (" + Files.size(jar) + " bytes)");
    }
    private static String hash(InputStream in) throws Exception {
        var digest = MessageDigest.getInstance("SHA-256"); byte[] bytes = new byte[65536];
        for (int n; (n = in.read(bytes)) != -1;) digest.update(bytes, 0, n);
        return HexFormat.of().formatHex(digest.digest());
    }
}
