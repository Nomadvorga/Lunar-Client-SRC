package dev.renderhud.production.smoke;

import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.entrypoint.PreLaunchEntrypoint;

import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.HexFormat;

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

            // No initialization or GL: Knot must still apply and validate every mixin on this class.
            Class<?> minecraft = Class.forName("net.minecraft.class_310", false, getClass().getClassLoader());
            require(minecraft.getClassLoader() == getClass().getClassLoader(), "Minecraft bypassed Knot");
            String handler = Arrays.stream(minecraft.getDeclaredMethods())
                    .map(java.lang.reflect.Method::getName)
                    .filter(name -> name.contains("renderhud$originalMenu"))
                    .findFirst().orElseThrow(() -> new AssertionError("TitleScreenMixin handler was not applied"));
            String json = "{\"passed\":true," + identity + ",\"injectedMethod\":\"" + handler + "\"}\n";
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

    private static void require(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }
}
