package dev.renderhud.production.smoke;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.entrypoint.PreLaunchEntrypoint;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AnnotationNode;
import org.objectweb.asm.tree.ClassNode;

import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.HexFormat;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.jar.JarFile;

/** Installed only in the synthetic smoke instance; never shipped in the mod. */
public final class Probe implements PreLaunchEntrypoint {
    @Override
    public void onPreLaunch() {
        Path result = Path.of(System.getProperty("production.smoke.result"));
        try {
            FabricLoader loader = FabricLoader.getInstance();
            require(!loader.isDevelopmentEnvironment(), "Fabric is in development mode");
            String namespace = loader.getMappingResolver().getCurrentRuntimeNamespace();
            require("intermediary".equals(namespace), "Expected intermediary namespace, got " + namespace);
            String loaderVersion = loader.getModContainer("fabricloader").orElseThrow()
                    .getMetadata().getVersion().getFriendlyString();
            require(loaderVersion.equals(System.getProperty("production.smoke.loader")), "Unexpected loader " + loaderVersion);
            var mod = loader.getModContainer("renderhud").orElseThrow();
            Path installed = Path.of(System.getProperty("production.smoke.artifact")).toRealPath();
            require(mod.getOrigin().getPaths().size() == 1
                    && mod.getOrigin().getPaths().getFirst().toRealPath().equals(installed),
                    "renderhud did not originate from the installed artifact");
            String sha256;
            try (var input = Files.newInputStream(installed)) {
                MessageDigest digest = MessageDigest.getInstance("SHA-256");
                byte[] buffer = new byte[65536];
                for (int count; (count = input.read(buffer)) != -1;) digest.update(buffer, 0, count);
                sha256 = HexFormat.of().formatHex(digest.digest());
            }
            require(sha256.equals(System.getProperty("production.smoke.sha256")), "Installed artifact hash changed");
            String identity = "\"development\":false,\"namespace\":\"intermediary\",\"loader\":\""
                    + loaderVersion + "\",\"artifactSha256\":\"" + sha256 + "\"";
            System.out.println("PRODUCTION_RUNTIME {" + identity + "}");

            // Read annotations as bytecode: mixin classes themselves must never be loaded directly.
            Set<String> targets = new LinkedHashSet<>();
            JsonArray configs = new JsonArray();
            try (JarFile jar = new JarFile(installed.toFile())) {
                JsonObject metadata = json(jar, "fabric.mod.json");
                for (var entry : metadata.getAsJsonArray("mixins")) {
                    if (entry.isJsonObject() && entry.getAsJsonObject().has("environment")
                            && !List.of("client", "*").contains(entry.getAsJsonObject().get("environment").getAsString())) continue;
                    String name = entry.isJsonPrimitive() ? entry.getAsString() : entry.getAsJsonObject().get("config").getAsString();
                    JsonObject config = json(jar, name);
                    configs.add(name);
                    JsonObject mappings = config.has("refmap")
                            ? json(jar, config.get("refmap").getAsString()).getAsJsonObject("mappings") : null;
                    String prefix = config.get("package").getAsString().replace('.', '/') + "/";
                    for (String side : List.of("mixins", "client")) {
                        if (!config.has(side)) continue;
                        for (var mixin : config.getAsJsonArray(side)) {
                            String resource = prefix + mixin.getAsString().replace('.', '/') + ".class";
                            var classEntry = jar.getJarEntry(resource);
                            require(classEntry != null, "Missing registered mixin " + resource);
                            ClassNode node = new ClassNode();
                            try (var stream = jar.getInputStream(classEntry)) {
                                new ClassReader(stream).accept(node, ClassReader.SKIP_CODE | ClassReader.SKIP_DEBUG | ClassReader.SKIP_FRAMES);
                            }
                            JsonObject references = mappings != null && mappings.has(node.name)
                                    ? mappings.getAsJsonObject(node.name) : null;
                            collectTargets(node.visibleAnnotations, references, targets);
                            collectTargets(node.invisibleAnnotations, references, targets);
                        }
                    }
                }
            }
            require(!targets.isEmpty(), "No registered mixin targets found");
            JsonArray transformed = new JsonArray();
            for (String target : targets) {
                Class<?> type = Class.forName(target, false, getClass().getClassLoader());
                require(type.getClassLoader() == getClass().getClassLoader(), "Mixin target bypassed Knot: " + target);
                transformed.add(target);
            }
            // No initialization or GL: loading each registered target makes Knot validate its mixins.
            Class<?> minecraft = Class.forName("net.minecraft.class_310", false, getClass().getClassLoader());
            require(minecraft.getClassLoader() == getClass().getClassLoader(), "Minecraft bypassed Knot");
            String handler = Arrays.stream(minecraft.getDeclaredMethods())
                    .map(java.lang.reflect.Method::getName)
                    .filter(name -> name.contains("renderhud$originalMenu"))
                    .findFirst().orElseThrow(() -> new AssertionError("TitleScreenMixin handler was not applied"));
            String json = "{\"passed\":true," + identity + ",\"injectedMethod\":\"" + handler
                    + "\",\"mixinConfigs\":" + configs + ",\"transformedTargets\":" + transformed + "}\n";
            Files.writeString(result, json);
            System.out.println("PRODUCTION_TRANSFORM_SMOKE " + json.strip());
            if ("transform".equals(System.getProperty("production.smoke.mode"))) System.exit(0);
        } catch (Throwable failure) {
            failure.printStackTrace();
            try { Files.writeString(result, "{\"passed\":false,\"stage\":\"production-transform\"}\n"); }
            catch (Exception writeFailure) { failure.addSuppressed(writeFailure); }
            System.exit(1);
        }
    }

    private static JsonObject json(JarFile jar, String resource) throws Exception {
        var entry = jar.getJarEntry(resource);
        require(entry != null, "Missing artifact resource " + resource);
        try (var reader = new InputStreamReader(jar.getInputStream(entry), StandardCharsets.UTF_8)) {
            return JsonParser.parseReader(reader).getAsJsonObject();
        }
    }

    private static void collectTargets(List<AnnotationNode> annotations, JsonObject references, Set<String> targets) {
        if (annotations == null) return;
        for (AnnotationNode annotation : annotations) {
            if (!annotation.desc.equals("Lorg/spongepowered/asm/mixin/Mixin;")) continue;
            for (int i = 0; i < annotation.values.size(); i += 2) {
                String key = (String) annotation.values.get(i);
                if (!key.equals("value") && !key.equals("targets")) continue;
                for (Object value : (List<?>) annotation.values.get(i + 1)) {
                    String target = value instanceof Type type ? type.getClassName() : value.toString();
                    // String targets for private nested classes are remapped by Mixin's refmap at runtime.
                    if (!(value instanceof Type) && references != null && references.has(target))
                        target = references.get(target).getAsString();
                    targets.add(target.replace('/', '.'));
                }
            }
        }
    }

    private static void require(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }
}
