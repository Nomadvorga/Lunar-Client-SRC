/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.adventure.pattern;

import com.lunarclient.adventure.pattern.StylePatternSimple;
import java.util.function.Predicate;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.event.HoverEvent;
import net.kyori.adventure.text.format.Style;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.format.TextDecorationAndState;
import net.kyori.adventure.util.ARGBLike;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class StylePatternFull
extends StylePatternSimple {
    @Nullable
    private final @Nullable Predicate<@Nullable ARGBLike> shadowColorPredicate;
    @Nullable
    private final @Nullable Predicate<@Nullable ClickEvent> clickEventPredicate;
    @Nullable
    private final @Nullable Predicate<@Nullable HoverEvent<?>> hoverEventPredicate;
    @Nullable
    private final @Nullable Predicate<@Nullable String> insertionPredicate;

    public StylePatternFull(@Nullable @Nullable Predicate<@Nullable ARGBLike> predicate, @Nullable @Nullable Predicate<@Nullable TextColor> predicate2, @Nullable Predicate<TextDecorationAndState> predicate3, @Nullable @Nullable Predicate<@Nullable ClickEvent> predicate4, @Nullable @Nullable Predicate<@Nullable HoverEvent<?>> predicate5, @Nullable @Nullable Predicate<@Nullable String> predicate6) {
        super(predicate2, predicate3);
        this.shadowColorPredicate = predicate;
        this.clickEventPredicate = predicate4;
        this.hoverEventPredicate = predicate5;
        this.insertionPredicate = predicate6;
    }

    @Override
    public boolean matches(@NotNull Style style) {
        if (super.matches(style)) {
            if (this.shadowColorPredicate != null && !this.shadowColorPredicate.test(style.shadowColor())) {
                return false;
            }
            if (this.clickEventPredicate != null && !this.clickEventPredicate.test(style.clickEvent())) {
                return false;
            }
            if (this.hoverEventPredicate != null && !this.hoverEventPredicate.test(style.hoverEvent())) {
                return false;
            }
            if (this.insertionPredicate != null) {
                return this.insertionPredicate.test(style.insertion());
            }
            return true;
        }
        return false;
    }
}

