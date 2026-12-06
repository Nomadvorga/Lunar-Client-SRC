package dev.renderhud.deobfuscated.navigation;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.WorldSavePath;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

/** Explicit local identity policy; remote proxy/subserver identity is unavailable. */
final class NavigationIdentity {
    private NavigationIdentity() {}

    static String server(MinecraftClient client) {
        if (client.getServer() != null)
            return "sp:" + client.getServer().getSavePath(WorldSavePath.ROOT).toAbsolutePath().normalize();
        var entry = client.getCurrentServerEntry();
        return entry == null ? "" : "mp:" + entry.address.toLowerCase(java.util.Locale.ROOT);
    }

    static int dimension(ClientWorld world) {
        return dimension(world.getRegistryKey().getValue().toString());
    }

    static int dimension(String key) {
        return switch (key) {
            case "minecraft:overworld" -> 0;
            case "minecraft:the_nether" -> -1;
            case "minecraft:the_end" -> 1;
            default -> 2 + (int) (Integer.toUnsignedLong(key.hashCode()) % (Integer.MAX_VALUE - 2L));
        };
    }

    static String directory(String identity) {
        try {
            return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256")
                    .digest(identity.getBytes(StandardCharsets.UTF_8)));
        } catch (NoSuchAlgorithmException impossible) { throw new AssertionError(impossible); }
    }
}
