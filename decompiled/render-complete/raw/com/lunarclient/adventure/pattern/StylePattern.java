/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.adventure.pattern;

import com.lunarclient.adventure.matcher.ComponentMatcher;
import com.lunarclient.adventure.matcher.Matchable;
import com.lunarclient.adventure.pattern.ComponentPattern;
import com.lunarclient.adventure.pattern.StylePatternFull;
import com.lunarclient.adventure.pattern.StylePatternSimple;
import java.util.Objects;
import java.util.function.Predicate;
import lombok.Generated;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.event.HoverEvent;
import net.kyori.adventure.text.format.Style;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.text.format.TextDecorationAndState;
import net.kyori.adventure.util.ARGBLike;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@FunctionalInterface
public interface StylePattern
extends Matchable {
    public static final StylePattern IS_EMPTY = Style::isEmpty;
    public static final StylePattern NOT_EMPTY = style -> !style.isEmpty();
    public static final StylePattern HAS_COLOR = style -> style.color() != null;
    public static final StylePattern HAS_SHADOW_COLOR = style -> style.shadowColor() != null;
    public static final StylePattern HAS_CLICK_EVENT = style -> style.clickEvent() != null;
    public static final StylePattern HAS_HOVER_EVENT = style -> style.hoverEvent() != null;
    public static final StylePattern HAS_INSERTION = style -> style.insertion() != null && !style.insertion().isEmpty();

    public boolean matches(@NotNull Style var1);

    @Override
    default public ComponentMatcher toMatcher() {
        return ComponentMatcher.pattern(ComponentPattern.builder().style(this).build());
    }

    @NotNull
    public static StylePattern createEquals(Style style) {
        return style2 -> style2.equals(style);
    }

    @NotNull
    public static StylePattern createNotEquals(Style style) {
        return style2 -> !style2.equals(style);
    }

    @NotNull
    public static StylePattern color(@Nullable TextColor textColor) {
        return StylePattern.builder().color(textColor).build();
    }

    @NotNull
    public static StylePattern shadowColor(@Nullable ARGBLike aRGBLike) {
        return StylePattern.builder().shadowColor(aRGBLike).build();
    }

    @NotNull
    public static StylePattern decoration(TextDecoration textDecoration) {
        return StylePattern.builder().decoration(textDecoration).build();
    }

    @NotNull
    public static StylePattern clickEvent(@Nullable ClickEvent clickEvent) {
        return StylePattern.builder().clickEvent(clickEvent).build();
    }

    @NotNull
    public static StylePattern hoverEvent(@Nullable HoverEvent<?> hoverEvent) {
        return StylePattern.builder().hoverEvent(hoverEvent).build();
    }

    @NotNull
    public static StylePattern insertion(@Nullable String string) {
        return StylePattern.builder().insertion(string).build();
    }

    @NotNull
    public static Builder builder() {
        return new Builder();
    }

    static {
    }

    public static class Builder {
        @Nullable
        private @Nullable Predicate<@Nullable TextColor> colorPredicate = null;
        @Nullable
        private @Nullable Predicate<@Nullable ARGBLike> shadowColorPredicate = null;
        @Nullable
        private Predicate<TextDecorationAndState> decorationPredicate = null;
        @Nullable
        private @Nullable Predicate<@Nullable ClickEvent> clickEventPredicate = null;
        @Nullable
        private @Nullable Predicate<@Nullable HoverEvent<?>> hoverEventPredicate = null;
        @Nullable
        private @Nullable Predicate<@Nullable String> insertionPredicate = null;

        @Contract(value="_ -> this")
        @NotNull
        public Builder colorPredicate(@NotNull Predicate<@Nullable TextColor> predicate) {
            this.checkState(this.colorPredicate);
            this.colorPredicate = predicate;
            return this;
        }

        @Contract(value="-> this")
        @NotNull
        public Builder noColor() {
            this.checkState(this.colorPredicate);
            this.colorPredicate = Objects::isNull;
            return this;
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder color(@Nullable TextColor textColor) {
            this.checkState(this.colorPredicate);
            this.colorPredicate = textColor2 -> Objects.equals(textColor2, textColor);
            return this;
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder oneOfColor(TextColor ... textColorArray) {
            this.checkState(this.colorPredicate);
            this.colorPredicate = textColor -> {
                for (TextColor textColor2 : textColorArray) {
                    if (!Objects.equals(textColor, textColor2)) continue;
                    return true;
                }
                return false;
            };
            return this;
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder notColor(@Nullable TextColor textColor) {
            this.checkState(this.colorPredicate);
            this.colorPredicate = textColor2 -> !Objects.equals(textColor2, textColor);
            return this;
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder noneOfColor(TextColor ... textColorArray) {
            this.checkState(this.colorPredicate);
            this.colorPredicate = textColor -> {
                for (TextColor textColor2 : textColorArray) {
                    if (!Objects.equals(textColor, textColor2)) continue;
                    return false;
                }
                return true;
            };
            return this;
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder shadowColorPredicate(@NotNull Predicate<@Nullable ARGBLike> predicate) {
            this.checkState(this.shadowColorPredicate);
            this.shadowColorPredicate = predicate;
            return this;
        }

        @Contract(value="-> this")
        @NotNull
        public Builder noShadowColor() {
            this.checkState(this.shadowColorPredicate);
            this.shadowColorPredicate = Objects::isNull;
            return this;
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder shadowColor(@Nullable ARGBLike aRGBLike) {
            this.checkState(this.shadowColorPredicate);
            this.shadowColorPredicate = aRGBLike2 -> Objects.equals(aRGBLike2, aRGBLike);
            return this;
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder oneOfShadowColor(ARGBLike ... aRGBLikeArray) {
            this.checkState(this.shadowColorPredicate);
            this.shadowColorPredicate = aRGBLike -> {
                for (ARGBLike aRGBLike2 : aRGBLikeArray) {
                    if (!Objects.equals(aRGBLike, aRGBLike2)) continue;
                    return true;
                }
                return false;
            };
            return this;
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder notShadowColor(@Nullable ARGBLike aRGBLike) {
            this.checkState(this.shadowColorPredicate);
            this.shadowColorPredicate = aRGBLike2 -> !Objects.equals(aRGBLike2, aRGBLike);
            return this;
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder noneOfShadowColor(ARGBLike ... aRGBLikeArray) {
            this.checkState(this.shadowColorPredicate);
            this.shadowColorPredicate = aRGBLike -> {
                for (ARGBLike aRGBLike2 : aRGBLikeArray) {
                    if (!Objects.equals(aRGBLike, aRGBLike2)) continue;
                    return false;
                }
                return true;
            };
            return this;
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder decorationPredicate(@NotNull Predicate<TextDecorationAndState> predicate) {
            this.checkState(this.decorationPredicate);
            this.decorationPredicate = predicate;
            return this;
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder decoration(@NotNull TextDecoration textDecoration) {
            return this.decoration(textDecoration, TextDecoration.State.TRUE);
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder decoration(@NotNull TextDecorationAndState textDecorationAndState) {
            this.checkState(this.decorationPredicate);
            this.decorationPredicate = textDecorationAndState::equals;
            return this;
        }

        @Contract(value="_,_ -> this")
        @NotNull
        public Builder decoration(@NotNull TextDecoration textDecoration, @NotNull TextDecoration.State state) {
            this.checkState(this.decorationPredicate);
            this.decorationPredicate = textDecorationAndState -> {
                if (textDecorationAndState.decoration().equals(textDecoration)) {
                    return textDecorationAndState.state() == state;
                }
                return true;
            };
            return this;
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder oneOfDecoration(TextDecoration ... textDecorationArray) {
            this.checkState(this.decorationPredicate);
            this.decorationPredicate = textDecorationAndState -> {
                for (TextDecoration textDecoration : textDecorationArray) {
                    if (!textDecorationAndState.decoration().equals(textDecoration)) continue;
                    return textDecorationAndState.state() == TextDecoration.State.TRUE;
                }
                return false;
            };
            return this;
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder notDecoration(@NotNull TextDecoration textDecoration) {
            this.checkState(this.decorationPredicate);
            this.decorationPredicate = textDecorationAndState -> {
                if (textDecorationAndState.decoration().equals(textDecoration)) {
                    return textDecorationAndState.state() != TextDecoration.State.TRUE;
                }
                return true;
            };
            return this;
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder noneOfDecoration(TextDecoration ... textDecorationArray) {
            this.checkState(this.decorationPredicate);
            this.decorationPredicate = textDecorationAndState -> {
                for (TextDecoration textDecoration : textDecorationArray) {
                    if (!textDecorationAndState.decoration().equals(textDecoration)) continue;
                    return textDecorationAndState.state() != TextDecoration.State.TRUE;
                }
                return true;
            };
            return this;
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder anyDecorations(TextDecorationAndState ... textDecorationAndStateArray) {
            this.checkState(this.decorationPredicate);
            this.decorationPredicate = textDecorationAndState -> {
                for (TextDecorationAndState textDecorationAndState2 : textDecorationAndStateArray) {
                    if (!textDecorationAndState.decoration().equals(textDecorationAndState2.decoration())) continue;
                    return textDecorationAndState.state() == textDecorationAndState2.state();
                }
                return true;
            };
            return this;
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder noneOfDecoration(TextDecorationAndState ... textDecorationAndStateArray) {
            this.checkState(this.decorationPredicate);
            this.decorationPredicate = textDecorationAndState -> {
                for (TextDecorationAndState textDecorationAndState2 : textDecorationAndStateArray) {
                    if (!textDecorationAndState.decoration().equals(textDecorationAndState2.decoration())) continue;
                    return textDecorationAndState.state() != textDecorationAndState2.state();
                }
                return true;
            };
            return this;
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder clickEventPredicate(@NotNull Predicate<@Nullable ClickEvent> predicate) {
            this.checkState(this.clickEventPredicate);
            this.clickEventPredicate = predicate;
            return this;
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder clickEvent(@Nullable ClickEvent clickEvent) {
            this.checkState(this.clickEventPredicate);
            this.clickEventPredicate = clickEvent2 -> Objects.equals(clickEvent2, clickEvent);
            return this;
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder notClickEvent(@Nullable ClickEvent clickEvent) {
            this.checkState(this.clickEventPredicate);
            this.clickEventPredicate = clickEvent2 -> !Objects.equals(clickEvent2, clickEvent);
            return this;
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder hoverEventPredicate(@NotNull Predicate<@Nullable HoverEvent<?>> predicate) {
            this.checkState(this.hoverEventPredicate);
            this.hoverEventPredicate = predicate;
            return this;
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder hoverEvent(@Nullable HoverEvent<?> hoverEvent) {
            this.checkState(this.hoverEventPredicate);
            this.hoverEventPredicate = hoverEvent2 -> Objects.equals(hoverEvent2, hoverEvent);
            return this;
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder notHoverEvent(@Nullable HoverEvent<?> hoverEvent) {
            this.checkState(this.hoverEventPredicate);
            this.hoverEventPredicate = hoverEvent2 -> !Objects.equals(hoverEvent2, hoverEvent);
            return this;
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder insertionPredicate(@NotNull Predicate<@Nullable String> predicate) {
            this.checkState(this.insertionPredicate);
            this.insertionPredicate = predicate;
            return this;
        }

        @Contract(value="-> this")
        @NotNull
        public Builder emptyInsertion() {
            this.checkState(this.insertionPredicate);
            this.insertionPredicate = string -> string == null || string.isEmpty();
            return this;
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder insertion(@Nullable String string) {
            this.checkState(this.insertionPredicate);
            this.insertionPredicate = string2 -> Objects.equals(string2, string);
            return this;
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder notInsertion(@Nullable String string) {
            this.checkState(this.insertionPredicate);
            this.insertionPredicate = string2 -> !Objects.equals(string2, string);
            return this;
        }

        @NotNull
        public StylePattern build() {
            if (this.clickEventPredicate == null && this.hoverEventPredicate == null && this.insertionPredicate == null && this.shadowColorPredicate == null) {
                if (this.colorPredicate == null && this.decorationPredicate == null) {
                    throw new IllegalStateException("StylePattern with no conditions was made!");
                }
                return new StylePatternSimple(this.colorPredicate, this.decorationPredicate);
            }
            return new StylePatternFull(this.shadowColorPredicate, this.colorPredicate, this.decorationPredicate, this.clickEventPredicate, this.hoverEventPredicate, this.insertionPredicate);
        }

        private void checkState(@Nullable Object object) {
            if (object != null) {
                throw new IllegalStateException("This state has already been set, you can only have a single condition per style type!");
            }
        }

        @Generated
        public Builder() {
            super();
        }
    }
}

