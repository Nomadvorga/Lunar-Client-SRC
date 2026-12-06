package dev.renderhud.deobfuscated.evidence;

import net.minecraft.client.MinecraftClient;
import net.minecraft.server.command.CommandManager;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/** Deterministic fixtures are real server blocks/items/entities, explicitly identified as synthetic state. */
public final class EvidenceWorld {
    private EvidenceWorld() { }
    public static final BlockPos CHEST = new BlockPos(2, 64, 2);

    public static CompletableFuture<Void> seed(MinecraftClient client) {
        return commands(client, List.of(
                "gamerule doDaylightCycle false", "gamerule doWeatherCycle false", "gamerule doMobSpawning false",
                "gamerule sendCommandFeedback false", "time set 6000", "weather clear",
                "fill -12 63 -12 12 63 16 minecraft:stone_bricks",
                "fill -12 64 -12 12 70 16 minecraft:air",
                "setblock 2 64 2 minecraft:chest[facing=north]",
                "item replace block 2 64 2 container.0 with minecraft:diamond 32",
                "item replace block 2 64 2 container.1 with minecraft:gold_ingot 24",
                "item replace block 2 64 2 container.2 with minecraft:apple 12",
                "item replace block 2 64 2 container.9 with minecraft:diamond_sword",
                "item replace block 2 64 2 container.10 with minecraft:oak_log 64",
                "item replace block 2 64 2 container.18 with minecraft:ender_pearl 16",
                "item replace entity @a hotbar.0 with minecraft:diamond_sword[minecraft:damage=123]",
                "item replace entity @a hotbar.1 with minecraft:bow[minecraft:damage=32]",
                "item replace entity @a hotbar.2 with minecraft:apple 16",
                "item replace entity @a hotbar.3 with minecraft:ender_pearl 8",
                "item replace entity @a inventory.0 with minecraft:diamond 32",
                "item replace entity @a inventory.1 with minecraft:gold_ingot 24",
                "item replace entity @a inventory.2 with minecraft:oak_log 64",
                "item replace entity @a inventory.3 with minecraft:arrow 64",
                "item replace entity @a inventory.9 with minecraft:iron_pickaxe[minecraft:damage=85]",
                "item replace entity @a inventory.10 with minecraft:bread 20",
                "item replace entity @a inventory.18 with minecraft:emerald 12",
                "item replace entity @a inventory.19 with minecraft:cooked_beef 16",
                "item replace entity @a armor.head with minecraft:diamond_helmet[minecraft:damage=50]",
                "item replace entity @a armor.chest with minecraft:diamond_chestplate[minecraft:damage=120]",
                "item replace entity @a armor.legs with minecraft:diamond_leggings[minecraft:damage=85]",
                "item replace entity @a armor.feet with minecraft:diamond_boots[minecraft:damage=30]",
                "item replace entity @a weapon.offhand with minecraft:shield[minecraft:damage=25]",
                "summon minecraft:cow 0.5 64 5.5 {NoAI:1b,Silent:1b,PersistenceRequired:1b,Tags:[\"evidence\"]}",
                "setblock -3 64 7 minecraft:gold_block", "setblock 3 64 7 minecraft:diamond_block",
                "tp @a 0.5 64 0.5 0 2", "gamemode survival @a"));
    }

    public static CompletableFuture<Void> commands(MinecraftClient client, List<String> commands) {
        var server = client.getServer();
        if (server == null) throw new IllegalStateException("Evidence requires the harness's integrated server");
        return server.submit(() -> {
            var manager = server.getCommandManager();
            for (String command : commands) {
                var source = server.getCommandSource().withSilent().withReturnValueConsumer((success, value) -> {
                    if (!success) System.err.println("MODULE_EVIDENCE_COMMAND_FAILED " + command);
                });
                var parsed = manager.getDispatcher().parse(command, source);
                try {
                    // Silent vanilla execution catches parse failures. Reject invalid fixture
                    // syntax here so it cannot masquerade as a native-event timeout.
                    CommandManager.throwException(parsed);
                } catch (com.mojang.brigadier.exceptions.CommandSyntaxException failure) {
                    System.err.println("MODULE_EVIDENCE_COMMAND_SYNTAX " + command + ": " + failure.getMessage());
                    throw new IllegalArgumentException("Invalid evidence fixture command: " + command, failure);
                }
                manager.execute(parsed, command);
            }
        });
    }

    /** Opens the server-backed chest via the actual interaction/network/screen lifecycle. */
    public static void openChest(MinecraftClient client) {
        if (client.player == null || client.interactionManager == null) throw new IllegalStateException("No live player");
        client.setScreen(null);
        client.interactionManager.interactBlock(client.player, Hand.MAIN_HAND,
                new BlockHitResult(Vec3d.ofCenter(CHEST), Direction.NORTH, CHEST, false));
    }

    public static void releaseInputs(MinecraftClient client) {
        if (client.options == null) return;
        client.options.attackKey.setPressed(false); client.options.useKey.setPressed(false);
        client.options.forwardKey.setPressed(false); client.options.sneakKey.setPressed(false);
        client.options.sprintKey.setPressed(false);
        var hud = dev.renderhud.client.RenderHudClient.instance();
        if (hud != null) {
            try { ((net.minecraft.client.option.KeyBinding) OwnCodeAccess.field(hud, "zoomKey")).setPressed(false); }
            catch (Exception failure) { System.err.println("MODULE_EVIDENCE_INPUT_CLEANUP " + failure); }
        }
    }
}
