package dev.renderhud.deobfuscated.communication;

import dev.lunarmodules.modules.audiosubtitles.AudioSubtitles;
import dev.renderhud.deobfuscated.communication.mixin.SubtitleEntryAccess;
import dev.renderhud.deobfuscated.communication.mixin.SubtitleSoundAccess;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.tooltip.TooltipPositioner;
import net.minecraft.client.sound.SoundInstance;
import net.minecraft.client.util.SkinTextures;
import net.minecraft.entity.Entity;
import net.minecraft.text.Text;
import net.minecraft.util.Util;
import java.io.File;
import java.util.*;

/** Narrow public entry points used by required native mixins. No independent render/tick loop. */
public final class CommunicationHooks {
    private static final ThreadLocal<Boolean> local = ThreadLocal.withInitial(() -> false);
    private CommunicationHooks() {}
    public static void localMessage(Text text) {
        boolean before = local.get(); local.set(true);
        try { CommunicationModules.CLIENT.inGameHud.getChatHud().addMessage(text); } finally { local.set(before); }
    }
    public static Text incoming(Text original) {
        if (!CommunicationModules.ready() || local.get()) return original;
        if (CommunicationModules.actions.incoming(original.getString())) return null;
        CommunicationModules.kills.chat(original);
        if (CommunicationModules.nick.chat(original)) return null;
        return CommunicationModules.chat.incoming(original);
    }
    public static String outgoing(String original, boolean command) {
        if (!CommunicationModules.ready()) return original;
        if (command && CommunicationModules.screenshots.command("/" + original)) return null;
        if (CommunicationModules.networkSuppressed()) return null;
        return CommunicationModules.chat.outgoing(original, command);
    }
    public static void pruneChat() { if (CommunicationModules.ready() && !local.get()) CommunicationModules.chat.prune(); }
    public static boolean chatUnlimited() { return CommunicationModules.ready() && CommunicationModules.chat.enabled() && CommunicationModules.chat.model.settings.unlimitedChat; }
    public static boolean chatHidden() { return CommunicationModules.ready() && CommunicationModules.chat.model.hidden(); }
    public static void chatHover(double x, double y) { if (CommunicationModules.ready()) CommunicationModules.chat.hover(x,y); }
    public static void chatPreview(DrawContext draw, int x, int y) { if (CommunicationModules.ready()) CommunicationModules.chat.renderPreview(draw, x, y); }
    public static void chatClosed() { if (CommunicationModules.ready()) CommunicationModules.chat.resetPreview(); }
    public static boolean chatRightClick(int button) { return CommunicationModules.ready() && CommunicationModules.chat.rightClick(button); }
    public static Text name(Text text) { return CommunicationModules.ready() && text != null ? CommunicationModules.nick.text(text) : text; }
    public static SkinTextures skin(UUID id, SkinTextures original) { return CommunicationModules.ready() ? CommunicationModules.nick.skin(id, original) : original; }
    public static float soundFactor(SoundInstance instance) {
        float factor = CommunicationModules.ready() ? CommunicationModules.sounds.factor(instance) : 1;
        CommunicationEvidence.soundFactor(instance, factor); return factor;
    }
    public static void soundReloaded() { if (CommunicationModules.ready()) CommunicationModules.sounds.initialize(); }
    public static void subtitleStart() { if (CommunicationModules.ready()) CommunicationModules.audio.capture(List.of(), 0); }
    public static boolean subtitles(List<?> nativeEntries) {
        if (!CommunicationModules.ready() || !CommunicationModules.audio.enabled()) return false;
        var client = CommunicationModules.CLIENT;
        var origin = client.getSoundManager().getListenerTransform().position();
        List<AudioSubtitles.Subtitle> entries = new ArrayList<>(); int width = 0;
        for (Object object : nativeEntries) {
            var entry = (SubtitleEntryAccess)object;
            // Matches getNearestSound: first entry on ties; comparator uses Vec3d.distanceTo.
            var nearest = entry.communication$sounds().stream().map(sound -> (SubtitleSoundAccess)sound)
                    .min(Comparator.comparingDouble(sound -> sound.communication$location().distanceTo(origin))).orElse(null);
            if (nearest == null) continue;
            Text text = entry.communication$text(); width = Math.max(width, client.textRenderer.getWidth(text));
            long time = nearest.communication$time(); var location = AudioSubtitlesBridge.vector(nearest.communication$location());
            entries.add(new AudioSubtitles.Subtitle() {
                public AudioSubtitles.Text text() { return new AudioSubtitlesBridge.NativeSubtitleText(text); }
                public long aliveTime() { return Util.getMeasuringTimeMs() - time; }
                public AudioSubtitles.Vec3 location() { return location; }
            });
        }
        width += client.textRenderer.getWidth("<") + client.textRenderer.getWidth(" ") + client.textRenderer.getWidth(">") + client.textRenderer.getWidth(" ");
        CommunicationModules.audio.capture(entries, width); return true;
    }
    public static List<Text> tooltipLines(List<Text> lines) { return CommunicationModules.ready() ? CommunicationModules.tooltips.lines(lines) : lines; }
    public static org.joml.Vector2ic tooltipPosition(DrawContext draw, TooltipPositioner positioner, int width, int height, int x, int y, int tooltipWidth, int tooltipHeight) {
        var nativePosition = positioner.getPosition(width,height,x,y,tooltipWidth,tooltipHeight);
        if (!CommunicationModules.ready() || !CommunicationModules.tooltips.enabled()) return nativePosition;
        var result = CommunicationModules.tooltips.positioner((a,b,c,d,e,f) -> nativePosition).getPosition(width,height,x,y,tooltipWidth,tooltipHeight);
        float scale = CommunicationModules.tooltips.scale();
        draw.getMatrices().translate(result.x(), result.y(), 0); draw.getMatrices().scale(scale, scale, 1);
        return new org.joml.Vector2i(0,0);
    }
    public static boolean capture(File directory, Framebuffer framebuffer) {
        var c = CommunicationModules.CLIENT;
        if (!CommunicationModules.ready() || framebuffer != c.getFramebuffer() || !directory.toPath().toAbsolutePath().normalize().equals(c.runDirectory.toPath().toAbsolutePath().normalize())) return false;
        if (!c.isOnThread()) { c.execute(() -> CommunicationModules.screenshots.capture()); return CommunicationModules.screenshots.enabled(); }
        return CommunicationModules.screenshots.capture();
    }
    public static void entityAdded(Entity entity) { if (CommunicationModules.ready()) CommunicationModules.kills.added(entity); }
    public static void entityRemoved(Entity entity) { if (CommunicationModules.ready() && entity != null) CommunicationModules.kills.removed(entity); }
    public static void projectileHit(net.minecraft.entity.projectile.ProjectileEntity projectile, Entity target) { if (CommunicationModules.ready()) CommunicationModules.kills.hit(projectile, target); }
    public static void title(Text title) { if (CommunicationModules.ready() && title != null) CommunicationModules.kills.title(title); }
}
