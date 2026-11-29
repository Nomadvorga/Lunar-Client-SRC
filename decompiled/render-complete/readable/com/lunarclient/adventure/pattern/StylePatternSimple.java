/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.adventure.pattern;

import com.lunarclient.adventure.pattern.StylePattern;
import java.util.Map;
import java.util.function.Predicate;
import lombok.Generated;
import net.kyori.adventure.text.format.Style;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.text.format.TextDecorationAndState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class StylePatternSimple
implements StylePattern {
    @Nullable
    private final @Nullable Predicate<@Nullable TextColor> colorPredicate;
    @Nullable
    private final Predicate<TextDecorationAndState> decorationPredicate;

    @Override
    public boolean matches(@NotNull Style style) {
        if (this.colorPredicate != null && !this.colorPredicate.test(style.color())) {
            return false;
        }
        if (this.decorationPredicate != null) {
            for (Map.Entry<TextDecoration, TextDecoration.State> entry : style.decorations().entrySet()) {
                TextDecorationAndState textDecorationAndState = entry.getKey().withState(entry.getValue());
                if (this.decorationPredicate.test(textDecorationAndState)) continue;
                return false;
            }
        }
        return true;
    }

    @Generated
    public StylePatternSimple(@Nullable @Nullable Predicate<@Nullable TextColor> predicate, @Nullable Predicate<TextDecorationAndState> predicate2) {
        super();
        this.colorPredicate = predicate;
        this.decorationPredicate = predicate2;
    }
}

