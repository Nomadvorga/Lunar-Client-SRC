package dev.renderhud.deobfuscated.serverfeatures;

import dev.lunarmodules.modules.hypixelmod.ComponentLogic;
import dev.lunarmodules.modules.teamview.TeamView;
import net.minecraft.text.*;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/** Native component trees keep full Style values, translation payloads and sibling order. */
public final class ServerText implements ComponentLogic.Access {
    private ServerText() {}
    static final ComponentLogic COMPONENTS = new ComponentLogic(new ServerText());
    private static final java.lang.ref.ReferenceQueue<TeamView.Text> COLLECTED = new java.lang.ref.ReferenceQueue<>();
    private static final java.util.Map<Identity, Text> NATIVE = new java.util.HashMap<>();
    private static final class Identity extends java.lang.ref.WeakReference<TeamView.Text> {
        private final int hash;
        Identity(TeamView.Text value) { super(value, COLLECTED); hash = System.identityHashCode(value); }
        @Override public int hashCode() { return hash; }
        @Override public boolean equals(Object other) { return this == other || other instanceof Identity key && get() != null && get() == key.get(); }
    }
    private static void discardCollected() {
        java.lang.ref.Reference<? extends TeamView.Text> key;
        while ((key = COLLECTED.poll()) != null) NATIVE.remove(key);
    }

    public static TeamView.Text team(Text value) {
        Style style = value.getStyle();
        List<TeamView.Text> children = new ArrayList<>();
        // Translation arguments are nested payloads, not siblings. Visit them without flattening styles.
        if (value.getContent() instanceof TranslatableTextContent translated)
            for (Object argument : translated.getArgs())
                if (argument instanceof Text text) children.add(team(text));
        for (Text child : value.getSiblings()) children.add(team(child));
        boolean literal = value.getContent() instanceof PlainTextContent;
        var result = new TeamView.Text(literal ? ((PlainTextContent) value.getContent()).string() : "",
                style.getColor() == null ? null : style.getColor().getRgb(), style, children, literal);
        discardCollected();
        NATIVE.put(new Identity(result), value.copy());
        return result;
    }

    static Text nativeText(TeamView.Text value) {
        discardCollected();
        Text nativeValue = NATIVE.get(new Identity(value));
        if (nativeValue != null) return nativeValue;
        var result = Text.literal(value.content());
        if (value.styleIdentity() instanceof Style style) result.setStyle(style);
        else if (value.color() != null) result.styled(style -> style.withColor(value.color()));
        for (TeamView.Text child : value.children()) result.append(nativeText(child));
        return result;
    }

    @Override public boolean isText(Object node) { return node instanceof Text t && t.getContent() instanceof PlainTextContent; }
    @Override public boolean isTranslatable(Object node) { return node instanceof Text t && t.getContent() instanceof TranslatableTextContent; }
    @Override public String text(Object node) { return node instanceof Text t && t.getContent() instanceof PlainTextContent p ? p.string() : ""; }
    @Override public Integer color(Object node) { return node instanceof Text t && t.getStyle().getColor() != null ? t.getStyle().getColor().getRgb() : null; }
    @Override public List<?> children(Object node) { return node instanceof Text t ? t.getSiblings() : List.of(); }
    @Override public String translatedText(Object node) { return ((Text) node).getString(); }
    @Override public boolean regexMatches(Object node, String regex, int rgb) {
        Pattern pattern = Pattern.compile(regex);
        // Styled visits retain inherited native style for Adventure-like colored run matching.
        return ((Text) node).visit((style, run) -> style.getColor() != null && style.getColor().getRgb() == rgb
                && pattern.matcher(run).find() ? java.util.Optional.of(true) : java.util.Optional.empty(), Style.EMPTY).orElse(false);
    }
    @Override public Object replaceRegex(Object node, String regex, String replacement) {
        return replace((Text) node, Pattern.compile(regex), replacement);
    }
    @Override public Object replaceLiteral(Object node, String text, String replacement) {
        return replace((Text) node, Pattern.compile(Pattern.quote(text)), java.util.regex.Matcher.quoteReplacement(replacement));
    }
    private static Text replace(Text value, Pattern pattern, String replacement) {
        MutableText result;
        if (value.getContent() instanceof PlainTextContent literal)
            result = Text.literal(pattern.matcher(literal.string()).replaceAll(replacement)).setStyle(value.getStyle());
        else if (value.getContent() instanceof TranslatableTextContent translated) {
            Object[] args = translated.getArgs().clone();
            for (int i = 0; i < args.length; i++) if (args[i] instanceof Text child) args[i] = replace(child, pattern, replacement);
            result = MutableText.of(new TranslatableTextContent(translated.getKey(), translated.getFallback(), args)).setStyle(value.getStyle());
        } else result = MutableText.of(value.getContent()).setStyle(value.getStyle());
        for (Text child : value.getSiblings()) result.append(replace(child, pattern, replacement));
        return result;
    }
    @Override public Object levelLine(String prefix, int prefixArgb, String level, int numberArgb) {
        return Text.empty().append(Text.literal(prefix).styled(style -> style.withColor(prefixArgb & 0xffffff)))
                .append(Text.literal(level).styled(style -> style.withColor(numberArgb & 0xffffff)));
    }
}
