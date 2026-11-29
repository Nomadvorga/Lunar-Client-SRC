package dev.renderhud.client;

import dev.renderhud.core.ArmorStatusInput;
import dev.renderhud.core.ArmorStatusLayout;
import dev.renderhud.core.ArmorStatusRenderData;
import dev.renderhud.core.ArmorStatusSlot;
import dev.renderhud.core.ArmorStatusState;
import dev.renderhud.core.CoordinatesHudLayout;
import dev.renderhud.core.DirectionHudInput;
import dev.renderhud.core.DirectionHudLayout;
import dev.renderhud.core.DirectionHudRenderData;
import dev.renderhud.core.DirectionHudRenderPlan;
import dev.renderhud.core.DirectionHudState;
import dev.renderhud.core.F3DisplayChild;
import dev.renderhud.core.F3DisplayInput;
import dev.renderhud.core.F3DisplayLayout;
import dev.renderhud.core.F3DisplayRenderData;
import dev.renderhud.core.F3DisplayState;
import dev.renderhud.core.HudAnchor;
import dev.renderhud.core.LocalHudLayout;
import dev.renderhud.core.LocalHudPainter;
import dev.renderhud.core.LocalHudRenderData;
import dev.renderhud.core.LocalHudState;
import dev.renderhud.core.HudPlacement;
import dev.renderhud.core.HudScalePolicy;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.entity.Entity;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

import java.lang.reflect.Method;
import java.time.Instant;
import java.time.ZoneId;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;

/** Fabric adapters for the pure F3, Direction and Armor render plans. */
final class MinecraftHudModuleRenderer {
    private static final LocalHudPainter LOCAL_HUD_PAINTER = new LocalHudPainter();

    private MinecraftHudModuleRenderer() {
    }

    static void renderF3(DrawContext context, MinecraftClient client, F3DisplayState state,
                         HudScalePolicy.Decision scale) {
        F3DisplayInput input = f3Input(client);
        F3DisplayRenderData data = F3DisplayRenderData.build(state, input,
                new F3DisplayLayout.TextMetrics(value -> client.textRenderer.getWidth(value),
                        client.textRenderer.fontHeight));
        if (!data.visible()) return;
        MinecraftHudCanvas canvas = new MinecraftHudCanvas(context, client.textRenderer, scale, false);
        for (F3DisplayRenderData.Child child : data.children()) {
            var configured = child.placement();
            var measured = child.layout();
            HudPlacement placement = HudPlacement.calculate(configured.anchor(),
                    context.getScaledWindowWidth(), context.getScaledWindowHeight(),
                    measured.width(), measured.height(), configured.x(), configured.y(), configured.scale());
            placement = canvas.align(canvas.transform(placement));
            canvas.push(placement.x(), placement.y(), placement.scale());
            try {
                if (state.settings().background) {
                    canvas.fill(0, 0, measured.width(), measured.height(), state.settings().backgroundColor);
                }
                for (F3DisplayLayout.TextLine line : measured.lines()) {
                    drawF3Line(canvas, line, state);
                }
                if (measured.chartKind().isPresent()) {
                    canvas.fill(2, 2, measured.width() - 4, measured.height() - 4,
                            state.settings().backgroundColor | 0x33000000);
                }
            } finally {
                canvas.pop();
            }
        }
    }

    static void renderDirection(DrawContext context, MinecraftClient client, DirectionHudState state,
                                HudScalePolicy.Decision scale) {
        DirectionHudInput input = directionInput(client);
        DirectionHudRenderData data = DirectionHudRenderData.build(state, input);
        if (!data.visible()) return;
        DirectionHudLayout.Layout layout = data.layout();
        var configured = data.placement();
        HudPlacement placement = HudPlacement.calculate(configured.anchor(),
                context.getScaledWindowWidth(), context.getScaledWindowHeight(),
                layout.dimensions().width(), layout.dimensions().height(),
                configured.x(), configured.y(), configured.scale());
        MinecraftHudCanvas canvas = new MinecraftHudCanvas(context, client.textRenderer, scale, false);
        placement = canvas.align(canvas.transform(placement));
        canvas.push(placement.x(), placement.y(), placement.scale());
        try {
            if (state.settings().background) {
                canvas.fill(0, 0, layout.dimensions().width(), layout.dimensions().height(),
                        state.settings().backgroundColor);
            }
            if (state.settings().border) {
                drawBorder(canvas, layout.dimensions().width(), layout.dimensions().height(),
                        state.settings().borderThickness, state.settings().borderColor);
            }
            DirectionHudRenderPlan plan = DirectionHudRenderPlan.build(layout, state.settings(),
                    new DirectionHudRenderPlan.TextMetrics() {
                        @Override
                        public int width(String value) {
                            return client.textRenderer.getWidth(value);
                        }

                        @Override
                        public int height() {
                            return client.textRenderer.fontHeight;
                        }
                    });
            for (DirectionHudRenderPlan.Command command : plan.commands()) {
                drawDirectionCommand(context, canvas, command, client);
            }
        } finally {
            canvas.pop();
        }
    }

    static void renderArmor(DrawContext context, MinecraftClient client, ArmorStatusState state,
                            HudScalePolicy.Decision scale) {
        Map<ArmorStatusSlot, ItemStack> stacks = armorStacks(client);
        ArmorStatusInput input = armorInput(stacks, client.currentScreen != null);
        ArmorStatusRenderData data = ArmorStatusRenderData.build(state, input,
                new ArmorStatusLayout.TextMetrics(value -> client.textRenderer.getWidth(value),
                        client.textRenderer.fontHeight));
        if (!data.visible()) return;
        MinecraftHudCanvas canvas = new MinecraftHudCanvas(context, client.textRenderer, scale, false);
        data.layout().aggregate().ifPresent(aggregate -> {
            var configured = data.aggregatePlacement();
            HudPlacement placement = HudPlacement.calculate(configured.anchor(),
                    context.getScaledWindowWidth(), context.getScaledWindowHeight(),
                    aggregate.width(), aggregate.height(), configured.x(), configured.y(), configured.scale());
            placement = canvas.align(canvas.transform(placement));
            canvas.push(placement.x(), placement.y(), placement.scale());
            try {
                drawAggregate(context, canvas, aggregate, stacks, state);
            } finally {
                canvas.pop();
            }
        });
        for (ArmorStatusRenderData.IndividualChild child : data.children()) {
            var item = child.item();
            var configured = child.placement();
            HudPlacement placement = HudPlacement.calculate(configured.anchor(),
                    context.getScaledWindowWidth(), context.getScaledWindowHeight(),
                    item.width(), item.height(), configured.x(), configured.y(), configured.scale());
            placement = canvas.align(canvas.transform(placement));
            canvas.push(placement.x(), placement.y(), placement.scale());
            try {
                drawItem(context, canvas, item, stacks.get(child.slot()), state);
            } finally {
                canvas.pop();
            }
        }
    }

    static void renderLocal(DrawContext context, MinecraftClient client, LocalHudState state,
                            HudScalePolicy.Decision scale, long playtimeStartMillis) {
        LocalHudLayout.TextMetrics metrics = new LocalHudLayout.TextMetrics(
                value -> client.textRenderer.getWidth(value), client.textRenderer.fontHeight);
        int width = context.getScaledWindowWidth();
        int height = context.getScaledWindowHeight();
        LocalHudRenderData data;
        switch (state.module()) {
            case CLOCK -> data = LocalHudRenderData.clock(state, Instant.now(), ZoneId.systemDefault(),
                    metrics, width, height);
            case MEMORY -> {
                Runtime runtime = Runtime.getRuntime();
                long used = runtime.totalMemory() - runtime.freeMemory();
                data = LocalHudRenderData.memory(state,
                        new LocalHudRenderData.MemorySnapshot(Math.max(0L, used), runtime.maxMemory()),
                        metrics, width, height);
            }
            case DAY_COUNTER -> {
                if (client.world == null) return;
                data = LocalHudRenderData.dayCounter(state,
                        new LocalHudRenderData.WorldTimeSnapshot(client.world.getTimeOfDay(), client.world.getTime()),
                        metrics, width, height);
            }
            case PLAYTIME -> data = LocalHudRenderData.playtime(state,
                    Math.max(0L, System.currentTimeMillis() - playtimeStartMillis),
                    metrics, width, height);
            default -> throw new IllegalStateException("Unhandled local HUD module: " + state.module());
        }
        LOCAL_HUD_PAINTER.paint(new MinecraftHudCanvas(context, client.textRenderer, scale, false), data);
    }

    private static void drawAggregate(DrawContext context, MinecraftHudCanvas canvas,
                                      ArmorStatusLayout.Aggregate aggregate,
                                      Map<ArmorStatusSlot, ItemStack> stacks,
                                      ArmorStatusState state) {
        float cursor = 0;
        for (ArmorStatusLayout.Item item : aggregate.items()) {
            float x = aggregate.mode() == dev.renderhud.core.ArmorStatusSettings.ListMode.HORIZONTAL
                    ? cursor : (aggregate.width() - item.width()) / 2.0f;
            float y = aggregate.mode() == dev.renderhud.core.ArmorStatusSettings.ListMode.HORIZONTAL
                    ? (aggregate.height() - item.height()) / 2.0f : cursor;
            context.getMatrices().push();
            try {
                context.getMatrices().translate(x, y, 0);
                drawItem(context, canvas, item, stacks.get(item.slot()), state);
            } finally {
                context.getMatrices().pop();
            }
            cursor += aggregate.mode() == dev.renderhud.core.ArmorStatusSettings.ListMode.HORIZONTAL
                    ? item.width() : item.height();
        }
    }

    private static void drawItem(DrawContext context, MinecraftHudCanvas canvas,
                                 ArmorStatusLayout.Item item, ItemStack stack,
                                 ArmorStatusState state) {
        if (stack == null || stack.isEmpty()) return;
        context.drawItem(stack, 2, 2);
        item.name().ifPresent(name -> canvas.text(name, 20, 2, state.settings().nameTextColor,
                state.settings().textShadow));
        float durabilityX = switch (state.settings().durabilityPosition) {
            case LEFT -> -clientWidth(canvas, item.durability().orElse(""));
            case RIGHT -> 20.0f;
            case TOP, BOTTOM -> 20.0f;
        };
        float durabilityY = switch (state.settings().durabilityPosition) {
            case TOP -> -2.0f;
            case BOTTOM -> 20.0f;
            case LEFT, RIGHT -> 12.0f;
        };
        item.durability().ifPresent(value -> canvas.text(value, durabilityX, durabilityY,
                item.damageColor().orElse(state.settings().nameTextColor), state.settings().textShadow));
        item.count().ifPresent(value -> canvas.text(value, 12, 12,
                state.settings().nameTextColor, state.settings().textShadow));
        if (state.settings().damageOverlay && stack.isDamageable()
                && !stack.contains(DataComponentTypes.UNBREAKABLE)) {
            float remaining = Math.max(0.0f, 1.0f - (float) stack.getDamage() / stack.getMaxDamage());
            int color = item.damageColor().orElse(state.settings().nameTextColor);
            canvas.fill(2, 19, 16.0f * remaining, 2, color);
        }
    }

    private static void drawF3Line(MinecraftHudCanvas canvas, F3DisplayLayout.TextLine line,
                                   F3DisplayState state) {
        String text = line.text();
        int separator = text.indexOf(": ");
        if (separator < 0) {
            canvas.text(text, 4, line.y() + 2, state.settings().valueColor, state.settings().textShadow);
            return;
        }
        String label = text.substring(0, separator + 1);
        String value = text.substring(separator + 2);
        canvas.text(label, 4, line.y() + 2, state.settings().labelColor, state.settings().textShadow);
        canvas.text(value, 4 + canvas.textWidth(label) + 2, line.y() + 2,
                state.settings().valueColor, state.settings().textShadow);
    }

    private static void drawBorder(MinecraftHudCanvas canvas, float width, float height,
                                   float configuredThickness, int color) {
        float thickness = Math.clamp(Float.isFinite(configuredThickness) ? configuredThickness : 0.5f,
                0.5f, 3.0f);
        canvas.fill(0, 0, width, thickness, color);
        canvas.fill(0, height - thickness, width, thickness, color);
        canvas.fill(0, thickness, thickness, height - 2 * thickness, color);
        canvas.fill(width - thickness, thickness, thickness, height - 2 * thickness, color);
    }

    private static void drawDirectionCommand(DrawContext context, MinecraftHudCanvas canvas,
                                              DirectionHudRenderPlan.Command command,
                                              MinecraftClient client) {
        if (command instanceof DirectionHudRenderPlan.Text text) {
            MutableText value = Text.literal(text.value())
                    .setStyle(Style.EMPTY.withBold(text.bold()));
            context.drawText(client.textRenderer, value, Math.round(text.x()), Math.round(text.y()),
                    text.color(), text.shadow());
            return;
        }
        if (command instanceof DirectionHudRenderPlan.Texture texture) {
            drawTexture(context, texture.asset(), texture.x(), texture.y(), texture.u(), texture.v(),
                    texture.width(), texture.height(),
                    texture.textureWidth(), texture.textureHeight(), texture.color());
            return;
        }
        if (command instanceof DirectionHudRenderPlan.GradientTexture texture) {
            drawGradientTexture(context, texture);
            return;
        }
        if (command instanceof DirectionHudRenderPlan.RotatedTexture texture) {
            int centerX = texture.x() + texture.width() / 2;
            int centerY = texture.y() + texture.height() / 2;
            context.getMatrices().push();
            try {
                context.getMatrices().translate(centerX, centerY, 0);
                context.getMatrices().multiply(RotationAxis.POSITIVE_Z.rotationDegrees(texture.rotationDegrees()));
                context.getMatrices().translate(-centerX, -centerY, 0);
                drawTexture(context, texture.asset(), texture.x(), texture.y(), 0, 0,
                        texture.width(), texture.height(), texture.textureWidth(),
                        texture.textureHeight(), texture.color());
            } finally {
                context.getMatrices().pop();
            }
            return;
        }
        if (command instanceof DirectionHudRenderPlan.MarkerDot marker) {
            canvas.fill(marker.x() - 1.5f, marker.y() - 1.5f, 3.0f, 3.0f, marker.color());
        }
    }

    private static void drawTexture(DrawContext context, String asset, int x, int y,
                                    int u, int v,
                                    int width, int height, int textureWidth, int textureHeight,
                                    int color) {
        Identifier texture = Identifier.of("renderhud", "textures/direction/" + asset);
        context.drawTexture(RenderLayer::getGuiTextured, texture, x, y, u, v,
                width, height, textureWidth, textureHeight, color);
    }

    private static void drawGradientTexture(DrawContext context,
                                             DirectionHudRenderPlan.GradientTexture texture) {
        Identifier id = Identifier.of("renderhud", "textures/direction/" + texture.asset());
        float u0 = (float) texture.u() / texture.textureWidth();
        float u1 = (float) (texture.u() + texture.width()) / texture.textureWidth();
        float v0 = (float) texture.v() / texture.textureHeight();
        float v1 = (float) (texture.v() + texture.height()) / texture.textureHeight();
        var matrix = context.getMatrices().peek().getPositionMatrix();
        context.draw(consumers -> {
            var vertices = consumers.getBuffer(RenderLayer.getGuiTextured(id));
            vertices.vertex(matrix, texture.x(), texture.y() + texture.height(), 0)
                    .color(texture.bottomLeft()).texture(u0, v1);
            vertices.vertex(matrix, texture.x() + texture.width(), texture.y() + texture.height(), 0)
                    .color(texture.bottomRight()).texture(u1, v1);
            vertices.vertex(matrix, texture.x() + texture.width(), texture.y(), 0)
                    .color(texture.topRight()).texture(u1, v0);
            vertices.vertex(matrix, texture.x(), texture.y(), 0)
                    .color(texture.topLeft()).texture(u0, v0);
        });
    }

    private static int clientWidth(MinecraftHudCanvas canvas, String value) {
        return canvas.textWidth(value);
    }

    private static F3DisplayInput f3Input(MinecraftClient client) {
        EnumMap<F3DisplayChild, F3DisplayInput.Content> content = new EnumMap<>(F3DisplayChild.class);
        content.put(F3DisplayChild.GAME_INFO, F3DisplayInput.Content.text(
                "Minecraft: " + client.getGameVersion(),
                "FPS: " + client.getCurrentFps()));
        if (client.player != null) {
            BlockPos playerPos = client.player.getBlockPos();
            content.put(F3DisplayChild.PLAYER_INFO, F3DisplayInput.Content.text(
                    String.format(java.util.Locale.ROOT, "XYZ: %.2f / %.2f / %.2f",
                            client.player.getX(), client.player.getY(), client.player.getZ()),
                    "Block: " + playerPos.getX() + " " + playerPos.getY() + " " + playerPos.getZ(),
                    "Facing: " + client.player.getHorizontalFacing().getName()));
        }
        if (client.world != null) {
            content.put(F3DisplayChild.WORLD_INFO, F3DisplayInput.Content.text(
                    "Dimension: " + client.world.getRegistryKey().getValue(),
                    "Day: " + (client.world.getTimeOfDay() / 24000L),
                    "Render Distance: " + client.options.getViewDistance().getValue()));
        }
        Runtime runtime = Runtime.getRuntime();
        content.put(F3DisplayChild.SYSTEM_SPECS, F3DisplayInput.Content.text(
                "Memory: " + ((runtime.totalMemory() - runtime.freeMemory()) / (1024 * 1024))
                        + "/" + (runtime.maxMemory() / (1024 * 1024)) + " MB",
                "CPU: " + runtime.availableProcessors() + " threads",
                "OS: " + System.getProperty("os.name", "unknown")));
        targetInfo(client).ifPresent(value -> content.put(F3DisplayChild.TARGET_INFO,
                F3DisplayInput.Content.text(value)));
        return new F3DisplayInput(debugVisible(client), content);
    }

    private static Optional<String> targetInfo(MinecraftClient client) {
        HitResult target = client.crosshairTarget;
        if (target == null || target.getType() == HitResult.Type.MISS) return Optional.empty();
        if (target instanceof BlockHitResult block && client.world != null) {
            BlockPos pos = block.getBlockPos();
            String blockName = client.world.getBlockState(pos).getBlock().getName().getString();
            return Optional.of("Block: " + blockName + " @ "
                    + pos.getX() + " " + pos.getY() + " " + pos.getZ());
        }
        if (target instanceof EntityHitResult entityHit) {
            Entity entity = entityHit.getEntity();
            return Optional.of("Entity: " + entity.getName().getString());
        }
        return Optional.empty();
    }

    private static DirectionHudInput directionInput(MinecraftClient client) {
        if (client.player == null) return DirectionHudInput.empty();
        var view = client.getCameraEntity() == null ? client.player : client.getCameraEntity();
        return new DirectionHudInput(OptionalDouble.of(view.getYaw()), client.options.playerListKey.isPressed(),
                Optional.of(new DirectionHudInput.ViewPosition(view.getX(), view.getZ())),
                List.of());
    }

    private static Map<ArmorStatusSlot, ItemStack> armorStacks(MinecraftClient client) {
        EnumMap<ArmorStatusSlot, ItemStack> stacks = new EnumMap<>(ArmorStatusSlot.class);
        if (client.player == null) return stacks;
        var inventory = client.player.getInventory();
        stacks.put(ArmorStatusSlot.HELD_ITEM, client.player.getMainHandStack());
        stacks.put(ArmorStatusSlot.HELMET, inventory.getArmorStack(3));
        stacks.put(ArmorStatusSlot.CHESTPLATE, inventory.getArmorStack(2));
        stacks.put(ArmorStatusSlot.LEGGINGS, inventory.getArmorStack(1));
        stacks.put(ArmorStatusSlot.BOOTS, inventory.getArmorStack(0));
        stacks.put(ArmorStatusSlot.OFF_HAND_HELD_ITEM, client.player.getOffHandStack());
        return stacks;
    }

    private static ArmorStatusInput armorInput(Map<ArmorStatusSlot, ItemStack> stacks, boolean typing) {
        EnumMap<ArmorStatusSlot, Optional<ArmorStatusInput.ItemData>> items = new EnumMap<>(ArmorStatusSlot.class);
        stacks.forEach((slot, stack) -> items.put(slot, stack == null || stack.isEmpty()
                ? Optional.empty() : Optional.of(itemData(stack))));
        return new ArmorStatusInput(items, typing);
    }

    private static ArmorStatusInput.ItemData itemData(ItemStack stack) {
        Optional<ArmorStatusInput.Damage> damage = stack.isDamageable()
                ? Optional.of(new ArmorStatusInput.Damage(stack.getDamage(), stack.getMaxDamage()))
                : Optional.empty();
        String id = Registries.ITEM.getId(stack.getItem()).toString();
        return new ArmorStatusInput.ItemData(id, Optional.of(stack.getName().getString()), stack.getCount(),
                damage, stack.isDamageable(), stack.contains(DataComponentTypes.UNBREAKABLE));
    }

    private static boolean debugVisible(MinecraftClient client) {
        try {
            // Yarn 1.21.4 maps DebugScreenOverlay#method_53536 to showDebugScreen.
            // The old shouldShowDebugHud name never existed on this runtime and
            // made F3 Display permanently invisible.
            Method getter = client.getDebugHud().getClass().getMethod("showDebugScreen");
            Object value = getter.invoke(client.getDebugHud());
            return value instanceof Boolean shown && shown;
        } catch (ReflectiveOperationException | RuntimeException ignored) {
            return false;
        }
    }
}
