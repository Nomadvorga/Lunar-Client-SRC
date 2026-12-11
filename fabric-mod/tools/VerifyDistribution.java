import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.HexFormat;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;

/** Checks the actual production artifact, without running Minecraft or third-party code. */
public final class VerifyDistribution {
    public static void main(String[] args) throws Exception {
        if (args.length == 2 && args[0].equals("--shader-assets-only")) {
            try (ZipFile zip = new ZipFile(args[1])) { verifyShaderPackaging(zip); }
            return;
        }
        if (args.length != 2) throw new IllegalArgumentException("Expected <jar> <version> or --shader-assets-only <jar>");
        Path jar = Path.of(args[0]);
        try (ZipFile zip = new ZipFile(jar.toFile())) {
            verifyShaderPackaging(zip);
            verifyBrowserIcons(zip);
            verifyCosmeticPackaging(zip);
            for (String entry : Set.of("fabric.mod.json", "renderhud.client.mixins.json", "renderhud.refmap.json",
                    "dev/renderhud/client/RenderHudClient.class", "dev/renderhud/client/LunarModsScreen.class",
                    "dev/renderhud/client/LunarGlobalSettingsPage.class",
                    "dev/renderhud/cosmetics/render/CosmeticRenderRuntime.class",
                    "dev/renderhud/cosmetics/wardrobe/LocalWardrobe.class",
                    "dev/renderhud/menu/WebCosmetics.class",
                    "dev/renderhud/deobfuscated/navigation/LunarWaypointPages.class",
                    "dev/renderhud/deobfuscated/DeobfuscatedModulesClient.class",
                    "dev/renderhud/deobfuscated/PortableModuleRegistry.class",
                    "dev/renderhud/inventorypack/InventoryPackClient.class",
                    "dev/renderhud/client/mixin/TitleScreenMixin.class", "assets/renderhud/web/bridge.js",
                    "dev/renderhud/menu/NativeFpsSettings.class", "dev/renderhud/menu/NativeFpsSettingsLayout.class",
                    "dev/renderhud/menu/LunarShapeGeometry.class", "dev/renderhud/menu/HomeThemeCatalog.class",
                    "dev/renderhud/client/WebModuleSettings.class", "assets/renderhud/web/settings-compat.js",
                    "assets/renderhud/sounds/menu/transition.ogg",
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
            Set<String> configs = new LinkedHashSet<>();
            var declarations = Pattern.compile("\"config\"\\s*:\\s*\"([^\"]+mixins\\.json)\"").matcher(metadata);
            int registeredMixins = 0;
            while (declarations.find()) {
                String name = declarations.group(1);
                if (!configs.add(name)) throw new IllegalStateException("Duplicate mixin config: " + name);
                var entry = zip.getEntry(name);
                if (entry == null) throw new IllegalStateException("Missing mixin config: " + name);
                String contents;
                try (var in = zip.getInputStream(entry)) { contents = new String(in.readAllBytes(), java.nio.charset.StandardCharsets.UTF_8); }
                if (!Pattern.compile("\"refmap\"\\s*:\\s*\"renderhud\\.refmap\\.json\"").matcher(contents).find())
                    throw new IllegalStateException("Mixin config has no production refmap: " + name);
                var namespace = Pattern.compile("\"package\"\\s*:\\s*\"([^\"]+)\"").matcher(contents);
                if (!namespace.find()) throw new IllegalStateException("Mixin config has no package: " + name);
                // Mixin reserves the entire configured package, including its children.
                // Runtime bridges there pass target transformation but fail when the game loads them.
                if (!namespace.group(1).endsWith(".mixin"))
                    throw new IllegalStateException("Mixin package must be isolated from runtime adapters: " + name);
                String prefix = namespace.group(1).replace('.', '/') + "/";
                var lists = Pattern.compile("\"(?:client|mixins)\"\\s*:\\s*\\[([^]]*)]", Pattern.DOTALL).matcher(contents);
                while (lists.find()) {
                    var classes = Pattern.compile("\"([^\"]+)\"").matcher(lists.group(1));
                    while (classes.find()) {
                        String resource = prefix + classes.group(1).replace('.', '/') + ".class";
                        if (zip.getEntry(resource) == null) throw new IllegalStateException("Missing registered mixin: " + resource);
                        registeredMixins++;
                    }
                }
            }
            for (String name : Set.of("deobfuscated.hud.mixins.json", "deobfuscated.legacy.mixins.json",
                    "deobfuscated.model.mixins.json", "cosmetic-render.mixins.json", "deobfuscated.movement.mixins.json", "deobfuscated.visual.mixins.json",
                    "deobfuscated.navigation.mixins.json", "deobfuscated.communication.mixins.json",
                    "deobfuscated.interfacehud.mixins.json", "deobfuscated.serverfeatures.mixins.json",
                    "deobfuscated.postprocessing.mixins.json", "deobfuscated.postprocessing.world.mixins.json",
                    "inventorypack.client.mixins.json", "inventorypack.pack.mixins.json", "renderhud.client.mixins.json"))
                if (!configs.contains(name)) throw new IllegalStateException("Unregistered native adapter config: " + name);
            System.out.println("PASS " + configs.size() + " production mixin configs + refmaps, " + registeredMixins + " registered mixin classes");
            int count = 0;
            boolean nativeFound = false, jsFound = false, cssFound = false;
            Set<String> originalResources = new LinkedHashSet<>();
            Path runtimeRoot = Path.of("tools/web-runtime/runtime");
            try (var nested = new ZipInputStream(zip.getInputStream(zip.getEntry("assets/renderhud/web/runtime.zip")))) {
                for (var entry = nested.getNextEntry(); entry != null; entry = nested.getNextEntry()) {
                    if (entry.isDirectory()) continue;
                    count++;
                    String name = entry.getName();
                    if (!originalResources.add(name)) throw new IllegalStateException("Duplicate embedded runtime file: " + name);
                    Path original = runtimeRoot.resolve(name).normalize();
                    if (!original.startsWith(runtimeRoot) || !Files.isRegularFile(original))
                        throw new IllegalStateException("Embedded runtime file has no original: " + name);
                    String actual = hash(nested);
                    try (var expected = Files.newInputStream(original)) {
                        if (!actual.equals(hash(expected))) throw new IllegalStateException("Changed original runtime file: " + name);
                    }
                    if (name.equals("natives/WebOSR-Binding.dll")) nativeFound = true;
                    if (name.equals("ui/static/index.js") || name.equals("ui/assets/index.css")) {
                        if (name.endsWith("index.js")) jsFound = true; else cssFound = true;
                    }
                }
            }
            if (!nativeFound || !jsFound || !cssFound || count < 950) throw new IllegalStateException("Incomplete embedded runtime");
            for (String original : Set.of("ui/index.html", "ui/curtains.png", "ui/assets/curtains.png", "ui/assets/transition.ogg",
                    "ui/fonts/roboto-bold.ttf", "ui/fonts/roboto-light.ttf",
                    "ui/backgrounds/panorama_0.png", "ui/backgrounds/panorama_1.png", "ui/backgrounds/panorama_2.png",
                    "ui/backgrounds/panorama_3.png", "ui/backgrounds/panorama_4.png", "ui/backgrounds/panorama_5.png"))
                if (!originalResources.contains(original)) throw new IllegalStateException("Missing original presentation resource: " + original);
            int panoramaFaces = 0;
            for (String theme : Set.of("", "classic", "bedrock", "spring", "japan", "lunarlion", "new_year", "christmas")) {
                String directory = theme.isEmpty() ? "" : theme + "/";
                for (int face = 0; face < 6; face++) {
                    String relative = directory + "panorama_" + face + ".png";
                    var panorama = zip.getEntry("assets/renderhud/textures/menu/" + relative);
                    if (panorama == null) throw new IllegalStateException("Missing selectable panorama face: " + relative);
                    try (var actual = zip.getInputStream(panorama);
                         var original = Files.newInputStream(runtimeRoot.resolve("ui/backgrounds/" + relative))) {
                        if (!hash(actual).equals(hash(original))) throw new IllegalStateException("Changed selectable panorama face: " + relative);
                    }
                    panoramaFaces++;
                }
            }
            try (var actual = zip.getInputStream(zip.getEntry("assets/renderhud/sounds/menu/transition.ogg"));
                 var original = Files.newInputStream(runtimeRoot.resolve("ui/assets/transition.ogg"))) {
                if (!hash(actual).equals(hash(original))) throw new IllegalStateException("Changed original curtain transition sound");
            }
            System.out.println("PASS " + panoramaFaces + " original panorama faces across eight local texture sets and exact curtain audio");
            System.out.println("PASS production entrypoint, client mixin + refmap, fonts, panorama, curtain and byte-exact embedded runtime (" + count + " files)");
        }
        try (var in = Files.newInputStream(jar)) { System.out.println("SHA-256 " + hash(in)); }
        System.out.println("Artifact " + jar + " (" + Files.size(jar) + " bytes)");
    }
    private static void verifyBrowserIcons(ZipFile zip) throws Exception {
        Path root = Path.of("tools/web-runtime/runtime/ui");
        int count = 0;
        for (String directory : Set.of("icons/features", "icons/sort_icons")) {
            try (var files = Files.walk(root.resolve(directory))) {
                for (Path original : files.filter(Files::isRegularFile).toList()) {
                    String path = root.relativize(original).toString().replace('\\', '/');
                    var entry = zip.getEntry("assets/renderhud/lunar-ui/" + path);
                    if (entry == null) throw new IllegalStateException("Missing native browser icon: " + path);
                    try (var actual = zip.getInputStream(entry); var expected = Files.newInputStream(original)) {
                        if (!hash(actual).equals(hash(expected))) throw new IllegalStateException("Changed native browser icon: " + path);
                    }
                    count++;
                }
            }
        }
        if (count < 215) throw new IllegalStateException("Incomplete original browser icon inputs: " + count);
        System.out.println("PASS " + count + " byte-exact original feature and sort icons exposed to the native browser");
    }

    /** Check the actual delivered catalog and every recorded original/decoded asset. */
    private static void verifyCosmeticPackaging(ZipFile zip) throws Exception {
        String prefix = "assets/renderhud/cosmetics/";
        Path originalRoot = Path.of("src/main/resources").resolve(prefix);
        var inventory = zip.getEntry(prefix + "SHA256SUMS");
        var catalog = zip.getEntry(prefix + "catalog.json");
        if (inventory == null || catalog == null) throw new IllegalStateException("Missing local cosmetic catalog/inventory");
        for (String name : Set.of("catalog.json", "SHA256SUMS")) {
            try (var actual = zip.getInputStream(zip.getEntry(prefix + name));
                 var expected = Files.newInputStream(originalRoot.resolve(name))) {
                if (!hash(actual).equals(hash(expected))) throw new IllegalStateException("Changed cosmetic catalog/inventory: " + name);
            }
        }
        String sums;
        try (var input = zip.getInputStream(inventory)) { sums = new String(input.readAllBytes(), java.nio.charset.StandardCharsets.UTF_8); }
        Set<String> recorded = new LinkedHashSet<>();
        long bytes = 0;
        int originals = 0, decoded = 0;
        for (String line : sums.lines().filter(value -> !value.isBlank()).toList()) {
            if (line.length() < 67 || !line.substring(0, 64).matches("[0-9a-f]{64}") || !line.substring(64, 66).equals("  "))
                throw new IllegalStateException("Malformed cosmetic asset inventory");
            String expected = line.substring(0, 64), path = line.substring(66);
            if ((!path.startsWith("original/") && !path.startsWith("decoded/")) || path.contains("\\")
                    || java.util.Arrays.stream(path.split("/", -1)).anyMatch(part -> part.isEmpty() || part.equals(".") || part.equals("..")))
                throw new IllegalStateException("Unsafe cosmetic asset inventory path: " + path);
            if (!recorded.add(prefix + path)) throw new IllegalStateException("Duplicate cosmetic inventory asset: " + path);
            var entry = zip.getEntry(prefix + path);
            if (entry == null || entry.isDirectory()) throw new IllegalStateException("Missing packaged cosmetic asset: " + path);
            try (var input = zip.getInputStream(entry)) {
                if (!hash(input).equals(expected)) throw new IllegalStateException("Changed packaged cosmetic asset: " + path);
            }
            bytes += entry.getSize();
            if (path.startsWith("original/")) originals++; else decoded++;
        }
        var entries = zip.entries();
        while (entries.hasMoreElements()) {
            var entry = entries.nextElement();
            if (entry.isDirectory()) continue;
            String name = entry.getName();
            if ((name.startsWith(prefix + "original/") || name.startsWith(prefix + "decoded/")) && !recorded.contains(name))
                throw new IllegalStateException("Unrecorded packaged cosmetic asset: " + name);
        }
        if (originals == 0 || decoded == 0) throw new IllegalStateException("Incomplete offline cosmetic assets");
        if (zip.getEntry("dev/renderhud/cosmetics/catalog/CosmeticCatalog.class") == null)
            throw new IllegalStateException("Missing local cosmetic catalog reader");
        System.out.println("PASS byte-exact cosmetic catalog/inventory, " + originals + " original files + " + decoded
                + " decoded textures (" + bytes + " uncompressed bytes), no unrecorded assets");
    }

    /** Also callable by the standalone packaging regression checks, without loading game classes. */
    static void verifyShaderPackaging(ZipFile zip) throws Exception {
        String minecraft = "assets/minecraft/", recovered = "assets/renderhud/recovered/minecraft/";
        Path originals = Path.of("tools/inventory-pack/resources");
        Map<String, Path> expected = new LinkedHashMap<>();
        int relocated = 0, nativeShaders = 0;
        try (var files = Files.walk(originals.resolve(minecraft))) {
            for (Path original : files.filter(Files::isRegularFile).sorted().toList()) {
                String path = originals.relativize(original).toString().replace('\\', '/');
                if (path.startsWith(minecraft + "shaders/") || path.startsWith(minecraft + "post_effect/")) {
                    path = recovered + path.substring(minecraft.length());
                    relocated++;
                }
                expected.put(path, original);
            }
        }
        Path nativeRoot = Path.of("src/main/resources/assets/renderhud/shaders/deobfuscated");
        try (var files = Files.walk(nativeRoot)) {
            for (Path original : files.filter(Files::isRegularFile).sorted().toList()) {
                expected.put("assets/renderhud/shaders/deobfuscated/" + nativeRoot.relativize(original).toString().replace('\\', '/'), original);
                nativeShaders++;
            }
        }
        if (relocated == 0 || nativeShaders == 0) throw new IllegalStateException("Missing shader verification inputs");
        Set<String> seen = new LinkedHashSet<>();
        var entries = zip.entries();
        while (entries.hasMoreElements()) {
            var entry = entries.nextElement();
            if (entry.isDirectory()) continue;
            String path = entry.getName();
            if (path.startsWith(minecraft + "shaders/") || path.startsWith(minecraft + "post_effect/"))
                throw new IllegalStateException("Recovered shader exposed to native discovery: " + path);
            if (path.startsWith(recovered) && !expected.containsKey(path))
                throw new IllegalStateException("Recovered asset has no original: " + path);
            Path original = expected.get(path);
            if (original == null) continue;
            if (!seen.add(path)) throw new IllegalStateException("Duplicate packaged asset: " + path);
            try (var actual = zip.getInputStream(entry); var source = Files.newInputStream(original)) {
                if (!hash(actual).equals(hash(source))) throw new IllegalStateException("Changed packaged asset: " + path);
            }
        }
        for (String path : expected.keySet())
            if (!seen.contains(path)) throw new IllegalStateException("Missing packaged asset: " + path);
        System.out.println("PASS " + relocated + " byte-exact recovered shader assets outside native discovery, "
                + nativeShaders + " native shader resources, " + (expected.size() - relocated - nativeShaders) + " Minecraft resources retained");
    }

    private static String hash(InputStream in) throws Exception {
        var digest = MessageDigest.getInstance("SHA-256"); byte[] bytes = new byte[65536];
        for (int n; (n = in.read(bytes)) != -1;) digest.update(bytes, 0, n);
        return HexFormat.of().formatHex(digest.digest());
    }
}
