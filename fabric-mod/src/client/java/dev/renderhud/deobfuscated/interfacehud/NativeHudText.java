package dev.renderhud.deobfuscated.interfacehud;

import dev.lunarmodules.modules.bossbar.Bossbar;
import dev.lunarmodules.modules.scoreboard.Scoreboard;
import dev.lunarmodules.modules.tab.Tab;
import dev.lunarmodules.modules.titles.TitlesModule;
import dev.lunarmodules.modules.tiertagger.TierTagger;
import dev.lunarmodules.modules.totemcounter.TotemCounterModule;
import net.minecraft.text.MutableText;
import net.minecraft.text.PlainTextContent;
import net.minecraft.text.Style;
import net.minecraft.text.Text;

import java.util.List;
import java.util.Objects;
import java.util.function.IntSupplier;
import java.util.regex.Pattern;

/** Retains the original native tree across portable component/composite boundaries. */
public record NativeHudText(Text value) implements Bossbar.Text, Scoreboard.Text, Tab.Text,
        TitlesModule.Component, TotemCounterModule.Component {
    public NativeHudText { Objects.requireNonNull(value); }
    @Override public String plainText() { return value.getString(); }
    @Override public List<NativeHudText> children() { return value.getSiblings().stream().map(NativeHudText::new).toList(); }
    @Override public Integer rootRgb() { return value.getStyle().getColor() == null ? null : value.getStyle().getColor().getRgb(); }

    public static Text unwrap(Object component) {
        if (component instanceof NativeHudText nativeText) return nativeText.value;
        if (component instanceof Bossbar.PlainText text) return Text.literal(text.value());
        if (component instanceof Tab.PlainText text) return Text.literal(text.value());
        if (component instanceof TitlesModule.Text text) {
            MutableText result = Text.literal(text.plainText());
            return text.rootRgb() == null ? result : result.withColor(text.rootRgb());
        }
        if (component instanceof Scoreboard.Component text) {
            MutableText result = Text.literal(text.content()).setStyle(Style.EMPTY.withColor(text.rgb()).withBold(text.bold()));
            text.children().forEach(child -> result.append(unwrap(child)));
            return result;
        }
        if (component instanceof TotemCounterModule.Composite composite) {
            MutableText result = Text.empty();
            composite.children().forEach(child -> result.append(unwrap(child)));
            return result;
        }
        if (component instanceof TotemCounterModule.Text text) {
            MutableText result = Text.empty();
            text.runs().forEach(run -> result.append(Text.literal(run.text()).withColor(run.rgb())));
            return result;
        }
        if (component instanceof TierTagger.Text text) {
            // An untouched native tree stays the same object inside portable joins.
            if (text.nativeStyle() instanceof Text nativeNode && text.rgb() == null && text.children().isEmpty()) return nativeNode;
            MutableText result = text.nativeStyle() instanceof Text nativeNode
                    ? nativeNode.copy() : Text.literal(text.content());
            if (text.rgb() != null) result.setStyle(result.getStyle().withColor(text.rgb()));
            text.children().forEach(child -> result.append(unwrap(child)));
            return result;
        }
        throw new IllegalArgumentException("Unsupported rich HUD component " + component.getClass().getName());
    }

    public static TierTagger.Text tier(Text text) {
        // plain() can inspect the full name; the renderer still receives the opaque rich tree.
        return new TierTagger.Text(text.getString(), null, text, List.of());
    }

    /** Splits only literal content; untouched native content and all sibling styles survive. */
    public static Text replaceColor(Text text, Pattern name, IntSupplier rgb) {
        MutableText result;
        if (text.getContent() instanceof PlainTextContent literal) {
            var match = name.matcher(literal.string());
            result = Text.empty().setStyle(text.getStyle());
            int end = 0;
            while (match.find()) {
                if (match.start() > end) result.append(Text.literal(literal.string().substring(end, match.start())));
                result.append(Text.literal(match.group()).setStyle(text.getStyle().withColor(rgb.getAsInt())));
                end = match.end();
            }
            result.append(Text.literal(literal.string().substring(end)));
        } else result = text.copyContentOnly().setStyle(text.getStyle());
        text.getSiblings().forEach(child -> result.append(replaceColor(child, name, rgb)));
        return result;
    }
}
