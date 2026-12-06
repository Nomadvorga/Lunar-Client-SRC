package dev.renderhud.deobfuscated.serverfeatures.mixin;

import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import dev.renderhud.deobfuscated.serverfeatures.ServerFeatureModules;
import net.minecraft.client.gui.screen.ChatInputSuggestor;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.TextFieldWidget;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.concurrent.CompletableFuture;

/** A missing party/resource provider leaves vanilla completion intact. */
@Mixin(ChatInputSuggestor.class)
abstract class AutocompleteMixin {
    @Shadow @Final private Screen owner;
    @Shadow @Final private TextFieldWidget textField;
    @Shadow private boolean completingSuggestions;
    @Shadow private CompletableFuture<Suggestions> pendingSuggestions;
    @Shadow protected abstract void showCommandSuggestions();

    @Inject(method = "refresh", at = @At("TAIL"))
    private void renderhud$completion(CallbackInfo callback) {
        if (!(owner instanceof ChatScreen) || completingSuggestions) return;
        String input = textField.getText().substring(0, textField.getCursor());
        String[] values = ServerFeatureModules.autocomplete(input);
        if (values == null) return;
        var builder = new SuggestionsBuilder(input, input.lastIndexOf(' ') + 1);
        for (String value : values) builder.suggest(value);
        pendingSuggestions = builder.buildFuture();
        showCommandSuggestions();
    }
}
