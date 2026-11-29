/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.adventure.matcher;

import com.lunarclient.adventure.matcher.ComponentMatcherImpl;
import com.lunarclient.adventure.matcher.Matchable;
import com.lunarclient.adventure.pattern.ComponentPattern;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import lombok.Generated;
import net.kyori.adventure.text.Component;
import net.kyori.examination.Examinable;
import org.intellij.lang.annotations.RegExp;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

@FunctionalInterface
public interface ComponentMatcher
extends Examinable {
    default public boolean matches(Component component) {
        return this.matches(component, false);
    }

    public boolean matches(Component var1, boolean var2);

    @NotNull
    public static ComponentMatcher matchable(Matchable matchable) {
        return matchable.toMatcher();
    }

    @NotNull
    public static ComponentMatcher literal(String string) {
        return ComponentMatcher.builder().pattern(ComponentPattern.literal(string)).build();
    }

    @NotNull
    public static ComponentMatcher regex(@RegExp String string) {
        return ComponentMatcher.builder().pattern(ComponentPattern.regex(string)).build();
    }

    @NotNull
    public static ComponentMatcher pattern(Pattern pattern) {
        return ComponentMatcher.builder().pattern(ComponentPattern.pattern(pattern)).build();
    }

    @NotNull
    public static ComponentMatcher pattern(ComponentPattern componentPattern) {
        return ComponentMatcher.builder().pattern(componentPattern).build();
    }

    @NotNull
    public static ComponentMatcher patterns(ComponentPattern ... componentPatternArray) {
        return ComponentMatcher.builder().patterns(componentPatternArray).build();
    }

    @NotNull
    public static ComponentMatcher patterns(List<ComponentPattern> list) {
        return ComponentMatcher.builder().patterns(list).build();
    }

    @NotNull
    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private final List<ComponentPattern> patterns = new ArrayList<ComponentPattern>();
        private boolean startsWith = false;
        private boolean endsWith = false;
        private boolean gapsBetween = false;
        private int requiredMatches = -1;

        @Contract(value="-> this")
        @NotNull
        public Builder start() {
            this.startsWith = true;
            return this;
        }

        @Contract(value="-> this")
        @NotNull
        public Builder end() {
            this.endsWith = true;
            return this;
        }

        @Contract(value="-> this")
        @NotNull
        public Builder gapsBetween() {
            this.gapsBetween = true;
            return this;
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder pattern(@NotNull ComponentPattern componentPattern) {
            this.patterns.add(componentPattern);
            return this;
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder patterns(ComponentPattern ... componentPatternArray) {
            this.patterns.addAll(List.of(componentPatternArray));
            return this;
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder patterns(@NotNull List<ComponentPattern> list) {
            this.patterns.addAll(list);
            return this;
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder requiredMatches(int n) {
            this.requiredMatches = n;
            return this;
        }

        public ComponentMatcher build() {
            return new ComponentMatcherImpl(List.copyOf(this.patterns), this.startsWith, this.endsWith, this.gapsBetween, this.requiredMatches == -1 ? this.patterns.size() : this.requiredMatches);
        }

        @Generated
        public Builder() {
            super();
        }
    }
}

