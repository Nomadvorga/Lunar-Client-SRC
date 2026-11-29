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
import com.mojang.blaze3d.platform.GlDebugInfo;
import dev.renderhud.client.mixin.WorldRendererEntityCountAccessor;
import dev.renderhud.core.F3DisplayChild;
import dev.renderhud.core.F3DisplayElement;
import dev.renderhud.core.F3DisplayInput;
import dev.renderhud.core.F3DisplayStyle;
import dev.renderhud.core.F3DisplayText;
import dev.renderhud.core.F3DisplayLayout;
import dev.renderhud.core.F3DisplayRenderData;
import dev.renderhud.core.F3DisplayState;
import dev.renderhud.core.HudAnchor;
import dev.renderhud.core.LocalHudLayout;
import dev.renderhud.core.LocalHudPainter;
import dev.renderhud.core.LocalHudRenderData;
import dev.renderhud.core.LocalHudModule;
import dev.renderhud.core.LocalHudSettings;
import dev.renderhud.core.LocalHudState;
import dev.renderhud.core.HudWidgetPlacement;
import dev.renderhud.core.PingHudLayout;
import dev.renderhud.core.PingHudPainter;
import dev.renderhud.core.HudPlacement;
import dev.renderhud.core.HudScalePolicy;
import net.minecraft.SharedConstants;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

import java.time.Instant;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.function.Predicate;

/** Fabric adapters for the pure F3, Direction and Armor render plans. */
final class MinecraftHudModuleRenderer {
    private static final LocalHudPainter LOCAL_HUD_PAINTER = new LocalHudPainter();
    private static final PingHudPainter PING_HUD_PAINTER = new PingHudPainter();
    private static final Map<ArmorStatusSlot, net.minecraft.item.Item> PREVIEW_ARMOR = Map.of(
            ArmorStatusSlot.HELD_ITEM, Items.DIAMOND_SWORD,
            ArmorStatusSlot.HELMET, Items.DIAMOND_HELMET,
            ArmorStatusSlot.CHESTPLATE, Items.DIAMOND_CHESTPLATE,
            ArmorStatusSlot.LEGGINGS, Items.DIAMOND_LEGGINGS,
            ArmorStatusSlot.BOOTS, Items.DIAMOND_BOOTS);

    private MinecraftHudModuleRenderer() {
    }

    static void renderF3(DrawContext context, MinecraftClient client, F3DisplayState state,
                         HudScalePolicy.Decision scale) {
        boolean f3Visible = client.getDebugHud().shouldShowDebugHud();
        F3DisplayInput input = f3Visible ? f3Input(client) : F3DisplayInput.empty(false);
        F3DisplayRenderData data = F3DisplayRenderData.build(state, input,
                new F3DisplayLayout.TextMetrics(value -> client.textRenderer.getWidth(value),
                        client.textRenderer.fontHeight));
        if (!data.visible()) return;
        MinecraftHudCanvas canvas = new MinecraftHudCanvas(context, client.textRenderer, scale, false);
        int fontHeight = client.textRenderer.fontHeight;
        for (F3DisplayRenderData.Child child : data.children()) {
            var configured = child.placement();
            var measured = child.layout();
            HudPlacement placement = HudPlacement.calculate(configured.anchor(),
                    context.getScaledWindowWidth(), context.getScaledWindowHeight(),
                    measured.width(), measured.height(), configured.x(), configured.y(), configured.scale());
            placement = canvas.align(canvas.transform(placement));
            HudEditorFrame.report(HudEditorElements.f3Id(child.child()), placement);
            F3DisplayStyle style = child.child().defaultStyle();
            F3DisplayStyle.Alignment alignment = F3DisplayStyle.autoAlignment(configured.anchor());
            canvas.push(placement.x(), placement.y(), placement.scale());
            try {
                // Background pass first, then text, like the original two-phase child render.
                if (style.background()) {
                    for (F3DisplayLayout.TextLine line : measured.lines()) {
                        int left = (int) (f3LineX(alignment, measured.width(), line.width()) - 1.0f);
                        int top = (int) (line.y() - 1.0f);
                        canvas.fill(left, top, (int) (left + line.width() + 2.0f) - left, fontHeight,
                                style.backgroundColor());
                    }
                }
                for (F3DisplayLayout.TextLine line : measured.lines()) {
                    drawF3Line(canvas, client, line, style,
                            f3LineX(alignment, measured.width(), line.width()));
                }
            } finally {
                canvas.pop();
            }
        }
    }

    private static float f3LineX(F3DisplayStyle.Alignment alignment, float childWidth, float lineWidth) {
        return switch (alignment) {
            case LEFT -> 0.0f;
            case RIGHT -> childWidth - lineWidth;
            case CENTER -> (childWidth - lineWidth) / 2.0f;
        };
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
        HudEditorFrame.report(HudEditorElements.DIRECTION, placement);
        canvas.push(placement.x(), placement.y(), placement.scale());
        try {
            if (layout.style() != DirectionHudLayout.Style.LEGACY && state.settings().background) {
                canvas.fill(0, 0, layout.dimensions().width(), layout.dimensions().height(),
                        state.settings().backgroundColor);
                if (state.settings().border) {
                    drawBorder(canvas, layout.dimensions().width(), layout.dimensions().height(),
                            state.settings().borderThickness, state.settings().borderColor);
                }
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
        renderArmor(context, client, state, scale, false);
    }

    static void renderArmor(DrawContext context, MinecraftClient client, ArmorStatusState state,
                            HudScalePolicy.Decision scale, boolean preview) {
        Map<ArmorStatusSlot, ItemStack> stacks = armorStacks(client);
        if (preview) PREVIEW_ARMOR.forEach((slot, item) -> {
            ItemStack current = stacks.get(slot);
            if (current == null || current.isEmpty()) stacks.put(slot, new ItemStack(item));
        });
        ArmorStatusInput input = armorInput(client, stacks,
                client.currentScreen instanceof net.minecraft.client.gui.screen.ChatScreen);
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
            HudEditorFrame.report(HudEditorElements.ARMOR, placement);
            canvas.push(placement.x(), placement.y(), placement.scale());
            try {
                drawAggregate(context, canvas, aggregate, stacks, state);
            } finally {
                canvas.pop();
            }
        });
        for (ArmorStatusRenderData.IndividualChild child : data.children()) {
            var measured = child.child();
            var configured = child.placement();
            HudPlacement placement = HudPlacement.calculate(configured.anchor(),
                    context.getScaledWindowWidth(), context.getScaledWindowHeight(),
                    measured.width(), measured.height(), configured.x(), configured.y(), configured.scale());
            placement = canvas.align(canvas.transform(placement));
            HudEditorFrame.report(HudEditorElements.armorId(child.slot()), placement);
            canvas.push(placement.x(), placement.y(), placement.scale());
            try {
                drawItem(context, canvas, measured.draw(), stacks.get(child.slot()), state);
            } finally {
                canvas.pop();
            }
        }
    }

    static void renderLocal(DrawContext context, MinecraftClient client, LocalHudState state,
                            HudScalePolicy.Decision scale, long playtimeStartMillis,
                            LocalHudClientRuntime inputs, boolean preview) {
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
            case CPS -> data = LocalHudRenderData.cps(state,
                    inputs.leftCps(state.settings().ignoreCancelledClicks), inputs.rightCps(),
                    metrics, width, height);
            case COMBO -> data = LocalHudRenderData.combo(state, inputs.combo(), metrics, width, height);
            case REACH_DISPLAY -> data = LocalHudRenderData.reach(state, inputs.reach(), metrics, width, height);
            case SERVER_ADDRESS -> data = LocalHudRenderData.serverAddress(state,
                    LocalHudClientRuntime.serverAddress(client, preview), metrics, width, height);
            case PING -> {
                LocalHudSettings settings = state.settings().copy();
                settings.normalize(LocalHudModule.PING);
                HudWidgetPlacement configured = state.placement();
                var layout = PingHudLayout.measure(settings,
                        configured.withScale((float) (configured.scale() * settings.scale)),
                        inputs.ping(settings), inputs.pingSpike(), metrics, width, height);
                var painted = PING_HUD_PAINTER.paint(
                        new MinecraftHudCanvas(context, client.textRenderer, scale, false), settings, layout);
                HudEditorFrame.report(HudEditorElements.localId(state.module()), painted.placement());
                return;
            }
            default -> throw new IllegalStateException("Unhandled local HUD module: " + state.module());
        }
        MinecraftHudCanvas canvas = new MinecraftHudCanvas(context, client.textRenderer, scale, false);
        var painted = LOCAL_HUD_PAINTER.paint(canvas, data);
        if (!data.visible()) return;
        if (painted.iconSize() > 0) {
            HudPlacement placement = painted.placement();
            canvas.push(placement.x(), placement.y(), placement.scale());
            try {
                inputs.drawServerIcon(context, Math.round(painted.iconSize()));
            } finally {
                canvas.pop();
            }
        }
        HudEditorFrame.report(HudEditorElements.localId(state.module()), painted.placement());
    }

    private static void drawAggregate(DrawContext context, MinecraftHudCanvas canvas,
                                      ArmorStatusLayout.Aggregate aggregate,
                                      Map<ArmorStatusSlot, ItemStack> stacks,
                                      ArmorStatusState state) {
        for (ArmorStatusLayout.Draw draw : aggregate.draws()) {
            drawItem(context, canvas, draw, stacks.get(draw.item().slot()), state);
        }
    }

    /** Lunar item helper: icon, z=500 overlay (durability bar, inventory count), name, durability. */
    private static void drawItem(DrawContext context, MinecraftHudCanvas canvas,
                                 ArmorStatusLayout.Draw draw, ItemStack stack,
                                 ArmorStatusState state) {
        if (stack == null || stack.isEmpty()) return;
        ArmorStatusLayout.Item item = draw.item();
        var settings = state.settings();
        context.drawItem(stack, draw.iconX(), draw.iconY());
        context.getMatrices().push();
        try {
            context.getMatrices().translate(0.0f, 0.0f, 500.0f);
            item.bar().ifPresent(bar -> {
                float barX = draw.iconX() + 2.0f;
                float barY = draw.iconY() + 14.0f;
                canvas.fill(barX, barY, 13.0f, 2.0f, 0xFF000000);
                canvas.fill(barX, barY, 12.0f, 1.0f, bar.backgroundColor());
                canvas.fill(barX, barY, bar.width(), 1.0f, bar.color());
            });
            item.count().ifPresent(value -> canvas.text(value, draw.countX(), draw.countY(), -1, true));
        } finally {
            context.getMatrices().pop();
        }
        if (settings.itemName && !item.name().isEmpty()) {
            canvas.text(item.name(), draw.nameX(), draw.nameY(), settings.nameTextColor, settings.textShadow);
        }
        item.durabilityText().ifPresent(value -> canvas.text(value, draw.durabilityX(), draw.durabilityY(),
                item.damageColor(), settings.textShadow));
    }

    private static void drawF3Line(MinecraftHudCanvas canvas, MinecraftClient client,
                                   F3DisplayLayout.TextLine line, F3DisplayStyle style, float x) {
        float offset = 0.0f;
        boolean label = line.line().labelled();
        for (String segment : line.line().segments()) {
            int color = label ? style.labelColor() : style.valueColor();
            canvas.text(segment, (int) (x + offset), (int) line.y(), color, style.textShadow());
            offset += client.textRenderer.getWidth(segment);
            label = !label;
        }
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
            return;
        }
        if (command instanceof DirectionHudRenderPlan.MarkerTriangle triangle) {
            float left = triangle.x() - triangle.size() / 2.0f;
            float right = left + triangle.size();
            float tip = triangle.y() + triangle.size() / 1.5f;
            var matrix = context.getMatrices().peek().getPositionMatrix();
            int color = triangle.color();
            context.draw(consumers -> {
                var vertices = consumers.getBuffer(RenderLayer.getGui());
                vertices.vertex(matrix, triangle.x(), tip, 0).color(color);
                vertices.vertex(matrix, right, triangle.y(), 0).color(color);
                vertices.vertex(matrix, left, triangle.y(), 0).color(color);
                vertices.vertex(matrix, left, triangle.y(), 0).color(color);
            });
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

    private static F3DisplayInput f3Input(MinecraftClient client) {
        boolean reduced = client.hasReducedDebugInfo();
        EnumMap<F3DisplayChild, F3DisplayInput.Content> content = new EnumMap<>(F3DisplayChild.class);
        for (F3DisplayChild child : F3DisplayChild.sourceOrder()) {
            List<F3DisplayInput.Line> lines = new ArrayList<>();
            boolean pieChart = false;
            for (F3DisplayElement element : child.elements()) {
                if (!element.isAllowed(reduced, false)) continue;
                if (element == F3DisplayElement.PIE_CHART) {
                    pieChart = true;
                    continue;
                }
                f3Element(client, element, new F3Lines(lines));
            }
            // The profiler pie chart has no Fabric data source here; it keeps its
            // recovered reservation but draws nothing, like an empty result list.
            content.put(child, pieChart ? F3DisplayInput.Content.chart(F3DisplayInput.Chart.Kind.PIE)
                    : F3DisplayInput.Content.lines(lines));
        }
        return new F3DisplayInput(true, content);
    }

    /** Lunar's line builder: a line with any null segment is skipped. */
    private record F3Lines(List<F3DisplayInput.Line> lines) {
        void labelled(String label, String value) {
            if (label != null && value != null) lines.add(F3DisplayInput.Line.labelled(label, value));
        }

        void value(String value) {
            if (value != null) lines.add(F3DisplayInput.Line.value(value));
        }
    }

    private static void f3Element(MinecraftClient client, F3DisplayElement element, F3Lines out) {
        var player = client.player;
        var world = client.world;
        switch (element) {
            case MINECRAFT_VERSION -> out.labelled("Minecraft ", SharedConstants.getGameVersion().getName());
            case FPS -> out.labelled("FPS: ", "" + client.getCurrentFps());
            case SERVER_INFO -> out.labelled("Server: ", f3Server(client));
            case BIOME -> out.labelled("Biome: ", player == null || world == null ? null
                    : world.getBiome(player.getBlockPos()).getKey()
                    .map(key -> key.getValue().toString()).orElse(null));
            case POSITION -> {
                if (player == null) return;
                out.labelled("XYZ: ", F3DisplayText.position(player.getX(), player.getY(), player.getZ()));
                BlockPos pos = player.getBlockPos();
                out.labelled("Block: ", pos.getX() + " " + pos.getY() + " " + pos.getZ());
                out.labelled("Facing: ", F3DisplayText.facing(player.getYaw(), player.getPitch()));
                if (world != null) out.labelled("World: ", world.getRegistryKey().getValue().toString());
            }
            case LIGHT_LEVEL -> out.labelled("Client Light: ", player == null || world == null ? null
                    : F3DisplayText.light(WorldRenderer.getLightmapCoordinates(world, player.getBlockPos())));
            case CHUNK_POSITION -> {
                if (player == null) return;
                BlockPos pos = player.getBlockPos();
                out.labelled("Chunk: ", F3DisplayText.chunk(pos.getX(), pos.getY(), pos.getZ()));
                out.labelled("Section Relative: ", F3DisplayText.sectionRelative(pos.getX(), pos.getY(), pos.getZ()));
            }
            case ENTITIES -> {
                if (world == null || client.worldRenderer == null) return;
                int total = 0;
                for (Entity ignored : world.getEntities()) total++;
                int rendered = ((WorldRendererEntityCountAccessor) client.worldRenderer)
                        .renderhud$renderedEntitiesCount();
                out.labelled("Entities: ", rendered + "/" + total);
            }
            case PARTICLES -> out.labelled("Particles: ", "" + client.particleManager.getDebugString());
            case DAY -> out.labelled("Day: ", world == null ? null : "" + world.getTimeOfDay() / 24000L);
            case SOUNDS -> out.labelled("Sounds: ", client.getSoundManager().getDebugString());
            case RENDER_DISTANCE -> {
                out.labelled("Render Distance: ", "" + client.options.getViewDistance().getValue());
                out.labelled("Simulation Distance: ", "" + client.options.getSimulationDistance().getValue());
            }
            case GPU_UTILIZATION -> out.labelled("GPU: ",
                    F3DisplayText.gpu((float) client.getGpuUtilizationPercentage()));
            case MEMORY_USAGE -> {
                Runtime runtime = Runtime.getRuntime();
                long used = runtime.totalMemory() - runtime.freeMemory();
                long max = runtime.maxMemory();
                out.labelled("RAM Usage: ", (int) (100L * used / max) + "%");
                out.value(used / 0x100000L + "/" + max / 0x100000L + " MB");
            }
            case HARDWARE_INFO -> {
                out.labelled("Java ", System.getProperty("java.version"));
                out.labelled("CPU: ", GlDebugInfo.getCpuInfo());
                var window = client.getWindow();
                out.labelled("Display: ", window.getFramebufferWidth() + "x" + window.getFramebufferHeight()
                        + " (" + GlDebugInfo.getVendor() + ")");
                out.value(GlDebugInfo.getRenderer());
                out.value(GlDebugInfo.getVersion());
            }
            case TARGET_BLOCK -> f3Target(client, false, out);
            case TARGET_FLUID -> f3Target(client, true, out);
            case TARGET_ENTITY -> {
                Entity target = client.targetedEntity;
                if (player == null || world == null || target == null) return;
                out.labelled("Target Entity: ", EntityType.getId(target.getType()).toString());
            }
            default -> {
                // BANDWIDTH, POST_EFFECT, LUNAR_DEBUG and charts are not default
                // elements and have no local data source in this port.
            }
        }
    }

    private static String f3Server(MinecraftClient client) {
        var handler = client.getNetworkHandler();
        if (handler == null) return null;
        if (client.getServer() != null) return "Integrated Server";
        String brand = handler.getBrand();
        return brand == null || brand.isEmpty() ? null : brand;
    }

    private static void f3Target(MinecraftClient client, boolean fluid, F3Lines out) {
        var player = client.player;
        if (player == null || client.world == null) return;
        HitResult hit = player.raycast(20.0, client.getRenderTickCounter().getTickDelta(true), fluid);
        if (!(hit instanceof BlockHitResult blockHit) || hit.getType() != HitResult.Type.BLOCK) return;
        BlockPos pos = blockHit.getBlockPos();
        String position = pos.getX() + " " + pos.getY() + " " + pos.getZ();
        if (fluid) {
            var state = client.world.getFluidState(pos);
            // showEmpty defaults to false.
            if (state.isEmpty()) return;
            out.labelled("Target Fluid: ", position);
            out.value(Registries.FLUID.getId(state.getFluid()).toString());
            state.getEntries().forEach((property, value) -> out.labelled(property.getName() + ": ", value.toString()));
        } else {
            var state = client.world.getBlockState(pos);
            out.labelled("Target Block: ", position);
            out.value(Registries.BLOCK.getId(state.getBlock()).toString());
            state.getEntries().forEach((property, value) -> out.labelled(property.getName() + ": ", value.toString()));
        }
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

    private static ArmorStatusInput armorInput(MinecraftClient client, Map<ArmorStatusSlot, ItemStack> stacks,
                                               boolean typing) {
        EnumMap<ArmorStatusSlot, Optional<ArmorStatusInput.ItemData>> items = new EnumMap<>(ArmorStatusSlot.class);
        stacks.forEach((slot, stack) -> items.put(slot, stack == null || stack.isEmpty()
                ? Optional.empty() : Optional.of(itemData(client, stack))));
        return new ArmorStatusInput(items, typing);
    }

    private static ArmorStatusInput.ItemData itemData(MinecraftClient client, ItemStack stack) {
        Optional<ArmorStatusInput.Damage> damage = stack.isDamageable()
                ? Optional.of(new ArmorStatusInput.Damage(
                        Math.min(stack.getDamage(), stack.getMaxDamage()), stack.getMaxDamage()))
                : Optional.empty();
        String id = Registries.ITEM.getId(stack.getItem()).toString();
        return new ArmorStatusInput.ItemData(id, Optional.of(stack.getName().getString()),
                inventoryCount(client, stack), damage, stack.isDamageable(),
                stack.contains(DataComponentTypes.UNBREAKABLE));
    }

    /** Lunar's count overlay: matching stacks across main inventory and off hand, or arrows for a bow. */
    private static int inventoryCount(MinecraftClient client, ItemStack stack) {
        if (client.player == null) return 0;
        Predicate<ItemStack> matches;
        if (stack.getMaxCount() > 1) {
            int damage = stack.getDamage();
            matches = other -> other.isOf(stack.getItem()) && other.getDamage() == damage;
        } else if (stack.isOf(Items.BOW)) {
            matches = other -> other.isIn(ItemTags.ARROWS);
        } else {
            return 0;
        }
        var inventory = client.player.getInventory();
        int total = 0;
        for (ItemStack other : inventory.main) {
            if (!other.isEmpty() && matches.test(other)) total += other.getCount();
        }
        ItemStack offHand = inventory.offHand.get(0);
        if (!offHand.isEmpty() && matches.test(offHand)) total += offHand.getCount();
        return total;
    }

}
