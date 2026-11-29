/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.adventure.pattern;

import com.lunarclient.adventure.pattern.ComponentPattern;
import com.lunarclient.adventure.pattern.ComponentPatternImpl;
import com.lunarclient.adventure.pattern.StylePattern;
import java.util.function.Predicate;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import lombok.Generated;
import net.kyori.adventure.text.Component;
import net.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class ComponentPatternRegex
extends ComponentPatternImpl {
    @NotNull
    private final Pattern pattern;

    public ComponentPatternRegex(@Nullable StylePattern stylePattern, @Nullable Predicate<Component> predicate, @Nullable ComponentPattern.PatternCondition patternCondition, @Nullable ComponentPattern.TraversalCondition traversalCondition, @NotNull Pattern pattern) {
        super(stylePattern, predicate, patternCondition, traversalCondition);
        this.pattern = pattern;
    }

    @Override
    @NotNull
    public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.of(ExaminableProperty.of("pattern", this.pattern));
    }

    @Override
    @NotNull
    @Generated
    public Pattern getPattern() {
        return this.pattern;
    }
}

