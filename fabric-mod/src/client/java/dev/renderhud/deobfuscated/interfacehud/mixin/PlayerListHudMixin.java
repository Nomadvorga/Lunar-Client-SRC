package dev.renderhud.deobfuscated.interfacehud.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.WrapWithCondition;
import dev.renderhud.deobfuscated.interfacehud.InterfaceHudModules;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.PlayerListHud;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

@Mixin(PlayerListHud.class)
abstract class PlayerListHudMixin {
    @Inject(method = "render(Lnet/minecraft/client/gui/DrawContext;ILnet/minecraft/scoreboard/Scoreboard;Lnet/minecraft/scoreboard/ScoreboardObjective;)V", at = @At("RETURN"))
    private void interfacehud$observed(DrawContext context, int width, Scoreboard board, ScoreboardObjective objective, CallbackInfo ci) {
        if (InterfaceHudModules.installed()) InterfaceHudModules.tab().nativeRenderCompleted();
    }
    @ModifyReturnValue(method = "getPlayerName(Lnet/minecraft/client/network/PlayerListEntry;)Lnet/minecraft/text/Text;", at = @At("RETURN"))
    private Text interfacehud$name(Text original, PlayerListEntry entry) {
        return InterfaceHudModules.installed() ? InterfaceHudModules.tab().playerName(entry, original) : original;
    }
    @Inject(method = "collectPlayerEntries()Ljava/util/List;", at = @At("RETURN"), cancellable = true)
    private void interfacehud$order(CallbackInfoReturnable<List<PlayerListEntry>> cir) {
        if (InterfaceHudModules.installed()) cir.setReturnValue(InterfaceHudModules.tab().entries(cir.getReturnValue()));
    }
    @Inject(method = "renderLatencyIcon(Lnet/minecraft/client/gui/DrawContext;IIILnet/minecraft/client/network/PlayerListEntry;)V", at = @At("HEAD"), cancellable = true)
    private void interfacehud$ping(DrawContext context, int width, int x, int y, PlayerListEntry entry, CallbackInfo ci) {
        if (InterfaceHudModules.installed() && InterfaceHudModules.tab().latency(context, width, x, y, entry)) ci.cancel();
    }
    @ModifyExpressionValue(method = "render", at = @At(value = "FIELD", target = "Lnet/minecraft/client/gui/hud/PlayerListHud;header:Lnet/minecraft/text/Text;"))
    private Text interfacehud$header(Text original) { return InterfaceHudModules.installed() ? InterfaceHudModules.tab().header(original) : original; }
    @ModifyExpressionValue(method = "render", at = @At(value = "FIELD", target = "Lnet/minecraft/client/gui/hud/PlayerListHud;footer:Lnet/minecraft/text/Text;"))
    private Text interfacehud$footer(Text original) { return InterfaceHudModules.installed() ? InterfaceHudModules.tab().footer(original) : original; }
    @ModifyArg(method = "render", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/DrawContext;fill(IIIII)V", ordinal = 0), index = 4)
    private int interfacehud$headerColor(int original) { return color(original, 0); }
    @ModifyArg(method = "render", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/DrawContext;fill(IIIII)V", ordinal = 1), index = 4)
    private int interfacehud$backgroundColor(int original) { return color(original, 1); }
    @ModifyArg(method = "render", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/DrawContext;fill(IIIII)V", ordinal = 2), index = 4)
    private int interfacehud$rowColor(int original) { return color(original, 2); }
    @ModifyArg(method = "render", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/DrawContext;fill(IIIII)V", ordinal = 3), index = 4)
    private int interfacehud$footerColor(int original) { return color(original, 3); }
    private static int color(int original, int pane) { return InterfaceHudModules.installed() ? InterfaceHudModules.tab().paneColor(original, pane) : original; }
    @Redirect(method = "render", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/DrawContext;drawTextWithShadow(Lnet/minecraft/client/font/TextRenderer;Lnet/minecraft/text/Text;III)I"))
    private int interfacehud$nameShadow(DrawContext context, TextRenderer font, Text text, int x, int y, int color) {
        int end = context.drawText(font, text, x, y, color, !InterfaceHudModules.installed() || InterfaceHudModules.tab().nameShadow());
        if (InterfaceHudModules.installed()) InterfaceHudModules.tab().nativeNamePainted(text);
        return end;
    }
    @WrapWithCondition(method = "render", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/PlayerSkinDrawer;draw(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/util/Identifier;IIIZZI)V"))
    private boolean interfacehud$head(DrawContext context, Identifier texture, int x, int y, int size, boolean hat, boolean upsideDown, int color) {
        return !InterfaceHudModules.installed() || InterfaceHudModules.tab().displayHeads();
    }
}
