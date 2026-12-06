package dev.renderhud.deobfuscated.communication.mixin;
import net.minecraft.client.gui.hud.ChatHud;
import net.minecraft.client.gui.hud.ChatHudLine;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;
import java.util.List;
@Mixin(ChatHud.class)
public interface ChatHudAccess {
    @Accessor("messages") List<ChatHudLine> communication$messages();
    @Accessor("visibleMessages") List<ChatHudLine.Visible> communication$visible();
    @Invoker("refresh") void communication$refresh();
    @Invoker("toChatLineX") double communication$x(double x);
    @Invoker("toChatLineY") double communication$y(double y);
    @Invoker("getMessageIndex") int communication$index(double x, double y);
}
