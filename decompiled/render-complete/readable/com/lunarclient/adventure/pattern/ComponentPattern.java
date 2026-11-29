/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.adventure.pattern;

import com.lunarclient.adventure.matcher.ComponentMatcher;
import com.lunarclient.adventure.matcher.Matchable;
import com.lunarclient.adventure.pattern.ComponentPatternImpl;
import com.lunarclient.adventure.pattern.ComponentPatternRegex;
import com.lunarclient.adventure.pattern.ComponentPatternResult;
import com.lunarclient.adventure.pattern.StylePattern;
import java.util.function.Predicate;
import java.util.regex.MatchResult;
import java.util.regex.Pattern;
import lombok.Generated;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.examination.Examinable;
import org.intellij.lang.annotations.RegExp;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@FunctionalInterface
public interface ComponentPattern
extends Matchable,
Examinable {
    static public final ComponentPattern WILDCARD = component -> true;
    static public final ComponentPattern HAS_STYLING = Component::hasStyling;
    static public final ComponentPattern HAS_COLOR = component -> component.color() != null;
    static public final ComponentPattern HAS_SHADOW_COLOR = component -> component.shadowColor() != null;
    static public final ComponentPattern HAS_CLICK_EVENT = component -> component.clickEvent() != null;
    static public final ComponentPattern HAS_HOVER_EVENT = component -> component.hoverEvent() != null;
    static public final ComponentPattern HAS_INSERTION = component -> component.insertion() != null && !component.insertion().isEmpty();
    static public final ComponentPattern IS_TEXT_COMPONENT = component -> component instanceof TextComponent;
    static public final ComponentPattern IS_EMPTY = component -> component.equals(Component.empty());

    default public ComponentPatternResult shouldMatch(@Nullable MatchResult matchResult, int n, int n2, int n3) {
        return ComponentPatternResult.RUN;
    }

    default public ComponentPatternResult shouldTraverse(int n, int n2, int n3) {
        return ComponentPatternResult.RUN;
    }

    public boolean matches(@NotNull Component var1);

    @Nullable
    default public Pattern getPattern() {
        return null;
    }

    @Nullable
    default public Pattern getIgnorePattern() {
        return null;
    }

    @Override
    default public ComponentMatcher toMatcher() {
        return ComponentMatcher.pattern(this);
    }

    @NotNull
    public static ComponentPattern literal(@NotNull String string) {
        return ComponentPattern.builder().literal(string).build();
    }

    @NotNull
    public static ComponentPattern regex(@NotNull @RegExp String string) {
        return ComponentPattern.builder().regex(string).build();
    }

    @NotNull
    public static ComponentPattern pattern(@NotNull Pattern pattern) {
        return ComponentPattern.builder().pattern(pattern).build();
    }

    @NotNull
    public static ComponentPattern literal(@NotNull String string, @NotNull StylePattern stylePattern) {
        return ComponentPattern.builder().literal(string).style(stylePattern).build();
    }

    @NotNull
    public static ComponentPattern regex(@NotNull @RegExp String string, @NotNull StylePattern stylePattern) {
        return ComponentPattern.builder().regex(string).style(stylePattern).build();
    }

    @NotNull
    public static ComponentPattern pattern(@NotNull Pattern pattern, @NotNull StylePattern stylePattern) {
        return ComponentPattern.builder().pattern(pattern).style(stylePattern).build();
    }

    @NotNull
    public static ComponentPattern literal(@NotNull String string, @NotNull StylePattern.Builder builder) {
        return ComponentPattern.builder().literal(string).style(builder).build();
    }

    @NotNull
    public static ComponentPattern regex(@NotNull @RegExp String string, @NotNull StylePattern.Builder builder) {
        return ComponentPattern.builder().regex(string).style(builder).build();
    }

    @NotNull
    public static ComponentPattern pattern(@NotNull Pattern pattern, @NotNull StylePattern.Builder builder) {
        return ComponentPattern.builder().pattern(pattern).style(builder).build();
    }

    @NotNull
    public static ComponentPattern literal(@NotNull String string, @NotNull TextColor textColor) {
        return ComponentPattern.builder().literal(string).style(StylePattern.color(textColor)).build();
    }

    @NotNull
    public static ComponentPattern regex(@NotNull @RegExp String string, @NotNull TextColor textColor) {
        return ComponentPattern.builder().regex(string).style(StylePattern.color(textColor)).build();
    }

    @NotNull
    public static ComponentPattern pattern(@NotNull Pattern pattern, @NotNull TextColor textColor) {
        return ComponentPattern.builder().pattern(pattern).style(StylePattern.color(textColor)).build();
    }

    @NotNull
    public static Builder builder() {
        return new Builder();
    }

    static {
    }

    public static class Builder {
        @Nullable
        private Pattern pattern = null;
        @Nullable
        private Pattern ignorePattern = null;
        @Nullable
        private StylePattern stylePattern = null;
        @Nullable
        private Predicate<Component> componentPredicate = null;
        @Nullable
        private PatternCondition patternCondition = null;
        @Nullable
        private TraversalCondition traversalCondition = null;

        @Contract(value="_ -> this")
        @NotNull
        public Builder componentPredicate(@NotNull Predicate<Component> predicate) {
            this.checkState(this.componentPredicate);
            this.componentPredicate = predicate;
            return this;
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder style(@NotNull StylePattern stylePattern) {
            this.stylePattern = stylePattern;
            return this;
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder style(@NotNull StylePattern.Builder builder) {
            this.stylePattern = builder.build();
            return this;
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder literal(@NotNull String string) {
            this.checkState(this.pattern);
            this.pattern = Pattern.compile(string, 16);
            return this;
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder regex(@NotNull @RegExp String string) {
            this.checkState(this.pattern);
            this.pattern = Pattern.compile(string);
            return this;
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder pattern(@NotNull Pattern pattern) {
            this.checkState(this.pattern);
            this.pattern = pattern;
            return this;
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder ignoreLiteral(@NotNull String string) {
            this.checkState(this.ignorePattern);
            this.ignorePattern = Pattern.compile(string, 16);
            return this;
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder ignoreRegex(@NotNull @RegExp String string) {
            this.checkState(this.ignorePattern);
            this.ignorePattern = Pattern.compile(string);
            return this;
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder ignorePattern(@NotNull Pattern pattern) {
            this.checkState(this.ignorePattern);
            this.ignorePattern = pattern;
            return this;
        }

        @Contract(value="-> this")
        @NotNull
        public Builder once() {
            return this.times(1);
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder times(int n) {
            this.addPatternCondition((matchResult, n2, n3, n4) -> n3 < n ? ComponentPatternResult.NEXT_COMPONENT : ComponentPatternResult.SOFT_STOP);
            return this;
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder startDepth(int n) {
            this.addTraversalCondition((n2, n3, n4) -> n4 >= n ? ComponentPatternResult.RUN : ComponentPatternResult.BREAK);
            return this;
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder maxDepth(int n) {
            this.addTraversalCondition((n2, n3, n4) -> n4 <= n ? ComponentPatternResult.RUN : ComponentPatternResult.BREAK_NO_CHILDREN);
            return this;
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder depth(int n) {
            this.addTraversalCondition((n2, n3, n4) -> n4 == n ? ComponentPatternResult.RUN : ComponentPatternResult.BREAK);
            return this;
        }

        @Contract(value="-> this")
        @NotNull
        public Builder everyOther() {
            return this.everyN(2);
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder everyN(int n) {
            this.addPatternCondition((matchResult, n2, n3, n4) -> n2 % n == 1 ? ComponentPatternResult.RUN : ComponentPatternResult.CONTINUE);
            return this;
        }

        @Contract(value="_,_ -> this")
        @NotNull
        public Builder everyN(int n, int n2) {
            this.addPatternCondition((matchResult, n3, n4, n5) -> (n3 + n2) % n == 0 ? ComponentPatternResult.RUN : ComponentPatternResult.CONTINUE);
            return this;
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder traversalCondition(@NotNull TraversalCondition traversalCondition) {
            this.addTraversalCondition(traversalCondition);
            return this;
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder patternCondition(@NotNull PatternCondition patternCondition) {
            this.addPatternCondition(patternCondition);
            return this;
        }

        @NotNull
        public ComponentPattern build() {
            if (this.pattern != null) {
                return new ComponentPatternRegex(this.stylePattern, this.componentPredicate, this.patternCondition, this.traversalCondition, this.pattern);
            }
            return new ComponentPatternImpl(this.stylePattern, this.componentPredicate, this.patternCondition, this.traversalCondition);
        }

        private void addPatternCondition(@NotNull PatternCondition patternCondition) {
            this.patternCondition = this.patternCondition == null ? patternCondition : this.patternCondition.and(patternCondition);
        }

        private void addTraversalCondition(@NotNull TraversalCondition traversalCondition) {
            this.traversalCondition = this.traversalCondition == null ? traversalCondition : this.traversalCondition.and(traversalCondition);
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

    @FunctionalInterface
    public static interface TraversalCondition {
        @NotNull
        public ComponentPatternResult shouldMatch(int var1, int var2, int var3);

        @Contract(value="_ -> new")
        @NotNull
        default public TraversalCondition and(@NotNull TraversalCondition traversalCondition) {
            return (n, n2, n3) -> this.shouldMatch(n, n2, n3).and(() -> traversalCondition.shouldMatch(n, n2, n3));
        }
    }

    @FunctionalInterface
    public static interface PatternCondition {
        @NotNull
        public ComponentPatternResult shouldMatch(@Nullable MatchResult var1, int var2, int var3, int var4);

        @Contract(value="_ -> new")
        @NotNull
        default public PatternCondition and(@NotNull PatternCondition patternCondition) {
            return (matchResult, n, n2, n3) -> this.shouldMatch(matchResult, n, n2, n3).and(() -> patternCondition.shouldMatch(matchResult, n, n2, n3));
        }
    }
}

