package dev.renderhud.deobfuscated.communication;

import dev.lunarmodules.modules.chat.ChatComponent;
import dev.lunarmodules.modules.nickhider.ComponentText;
import net.minecraft.text.*;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Preserve native payloads/styles; only literal runs and translation arguments enter portable transforms. */
final class NativeText {
    private static final Map<TextContent, java.lang.ref.WeakReference<String>> IDS = new java.util.WeakHashMap<>();
    private static final Map<Style, java.lang.ref.WeakReference<String>> STYLE_IDS = new java.util.WeakHashMap<>();
    // A portable tree owns its token string. Native payloads remain alive exactly while those tokens do.
    private static final Map<String, TextContent> CONTENTS = new java.util.WeakHashMap<>();
    private static final Map<String, Style> STYLES = new java.util.WeakHashMap<>();
    private static long sequence;
    private NativeText() {}
    private static String contentId(TextContent content) {
        var reference = IDS.get(content); String id = reference == null ? null : reference.get();
        if (id == null) { id = Long.toString(sequence++); IDS.put(content, new java.lang.ref.WeakReference<>(id)); CONTENTS.put(id, content); }
        return id;
    }
    private static String styleId(Style style) {
        var reference = STYLE_IDS.get(style); String id = reference == null ? null : reference.get();
        if (id == null) { id = Long.toString(sequence++); STYLE_IDS.put(style, new java.lang.ref.WeakReference<>(id)); STYLES.put(id, style); }
        return id;
    }
    static ChatComponent chat(Text text) {
        TextContent nativeContent = text.getContent();
        ChatComponent.Kind kind = ChatComponent.Kind.TEXT;
        String value;
        Map<String, String> attributes = new LinkedHashMap<>();
        List<Object> args = new ArrayList<>();
        if (nativeContent instanceof PlainTextContent.Literal literal) value = literal.string();
        else if (nativeContent instanceof TranslatableTextContent translated) {
            kind = ChatComponent.Kind.TRANSLATABLE; value = translated.getKey();
            if (translated.getFallback() != null) attributes.put("fallback", translated.getFallback());
            for (Object arg : translated.getArgs()) args.add(arg instanceof Text t ? chat(t) : arg);
        } else {
            kind = ChatComponent.Kind.OBJECT; value = ""; attributes.put("nativeContent", contentId(nativeContent));
        }
        Style s = text.getStyle(); String styleKey = styleId(s);
        Map<ChatComponent.Decoration, Boolean> decorations = new EnumMap<>(ChatComponent.Decoration.class);
        // Carry the actual Style so unset decorations retain their native inheritance.
        ChatComponent hover = null;
        if (s.getHoverEvent() != null) {
            Text hovered = s.getHoverEvent().getValue(HoverEvent.Action.SHOW_TEXT);
            if (hovered != null) hover = chat(hovered);
        }
        ChatComponent.Style style = new ChatComponent.Style(s.getColor() == null ? null : s.getColor().getRgb(),
                decorations, null, null, null, s.getInsertion(), hover, Map.of("nativeStyle", styleKey));
        return new ChatComponent(kind, value, style, text.getSiblings().stream().map(NativeText::chat).toList(), args, attributes);
    }
    static Text chat(ChatComponent node) {
        MutableText result = switch (node.kind()) {
            case TEXT -> Text.literal(node.value());
            case TRANSLATABLE -> Text.translatableWithFallback(node.value(), node.attributes().get("fallback"),
                    node.arguments().stream().map(arg -> arg instanceof ChatComponent c ? chat(c) : arg).toArray());
            default -> MutableText.of(CONTENTS.getOrDefault(node.attributes().get("nativeContent"), PlainTextContent.EMPTY));
        };
        ChatComponent.Style portable = node.style();
        Style style = STYLES.getOrDefault(portable.nativeAttributes().get("nativeStyle"), Style.EMPTY);
        if (portable.rgb() != null) style = style.withColor(portable.rgb());
        for (var decoration : portable.decorations().entrySet()) style = switch (decoration.getKey()) {
            case BOLD -> style.withBold(decoration.getValue()); case ITALIC -> style.withItalic(decoration.getValue());
            case UNDERLINED -> style.withUnderline(decoration.getValue());
            case STRIKETHROUGH -> style.withStrikethrough(decoration.getValue());
            case OBFUSCATED -> style.withObfuscated(decoration.getValue());
        };
        if (portable.hoverText() != null) style = style.withHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, chat(portable.hoverText())));
        else if (style.getHoverEvent() != null && style.getHoverEvent().getValue(HoverEvent.Action.SHOW_TEXT) != null) style = style.withHoverEvent(null);
        result.setStyle(style);
        node.children().forEach(child -> result.append(chat(child))); return result;
    }
    static ComponentText nick(Text text) {
        TextContent content = text.getContent();
        ComponentText.Kind kind = content instanceof PlainTextContent.Literal ? ComponentText.Kind.TEXT
                : content instanceof TranslatableTextContent ? ComponentText.Kind.TRANSLATABLE : ComponentText.Kind.OTHER;
        String value = content instanceof PlainTextContent.Literal l ? l.string()
                : content instanceof TranslatableTextContent t ? t.getKey() : "";
        List<Object> arguments = new ArrayList<>();
        if (content instanceof TranslatableTextContent t) for (Object arg : t.getArgs()) arguments.add(arg instanceof Text n ? nick(n) : arg);
        ComponentText.Hover hover = null;
        if (text.getStyle().getHoverEvent() != null) {
            Text hovered = text.getStyle().getHoverEvent().getValue(HoverEvent.Action.SHOW_TEXT);
            if (hovered != null) hover = new ComponentText.Hover("SHOW_TEXT", text.getStyle().getHoverEvent(), nick(hovered));
        }
        return new ComponentText(kind, value, new ComponentText.Style(Map.of("style", text.getStyle(), "content", content), hover),
                text.getSiblings().stream().map(NativeText::nick).toList(), arguments);
    }
    static Text nick(ComponentText node) {
        TextContent content = (TextContent) node.style().attributes().getOrDefault("content", PlainTextContent.EMPTY);
        MutableText result = switch (node.kind()) {
            case TEXT -> Text.literal(node.value());
            case TRANSLATABLE -> Text.translatableWithFallback(node.value(), content instanceof TranslatableTextContent t ? t.getFallback() : null,
                    node.arguments().stream().map(arg -> arg instanceof ComponentText c ? nick(c) : arg).toArray());
            case OTHER -> MutableText.of(content);
        };
        Style style = (Style) node.style().attributes().getOrDefault("style", Style.EMPTY);
        if (node.style().hover() != null && node.style().hover().text() != null)
            style = style.withHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, nick(node.style().hover().text())));
        else if (style.getHoverEvent() != null && style.getHoverEvent().getValue(HoverEvent.Action.SHOW_TEXT) != null) style = style.withHoverEvent(null);
        result.setStyle(style); node.children().forEach(child -> result.append(nick(child))); return result;
    }
    static void clear() { IDS.clear(); STYLE_IDS.clear(); CONTENTS.clear(); STYLES.clear(); }
}
