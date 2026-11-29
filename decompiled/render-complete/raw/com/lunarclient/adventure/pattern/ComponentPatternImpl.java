/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.adventure.pattern;

import com.lunarclient.adventure.pattern.ComponentPattern;
import com.lunarclient.adventure.pattern.ComponentPatternResult;
import com.lunarclient.adventure.pattern.StylePattern;
import java.util.function.Predicate;
import java.util.regex.MatchResult;
import lombok.Generated;
import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class ComponentPatternImpl
implements ComponentPattern {
    @Nullable
    private final StylePattern stylePattern;
    @Nullable
    private final Predicate<Component> componentPredicate;
    @Nullable
    private final ComponentPattern.PatternCondition patternCondition;
    @Nullable
    private final ComponentPattern.TraversalCondition traversalCondition;

    @Override
    public ComponentPatternResult shouldMatch(@Nullable MatchResult matchResult, int n, int n2, int n3) {
        if (this.patternCondition == null) {
            return ComponentPatternResult.RUN;
        }
        return this.patternCondition.shouldMatch(matchResult, n, n2, n3);
    }

    @Override
    public ComponentPatternResult shouldTraverse(int n, int n2, int n3) {
        if (this.traversalCondition == null) {
            return ComponentPatternResult.RUN;
        }
        return this.traversalCondition.shouldMatch(n, n2, n3);
    }

    @Override
    public boolean matches(@NotNull Component component) {
        if (this.stylePattern != null && !this.stylePattern.matches(component.style())) {
            return false;
        }
        if (this.componentPredicate == null) {
            return true;
        }
        return this.componentPredicate.test(component);
    }

    @Generated
    public ComponentPatternImpl(@Nullable StylePattern stylePattern, @Nullable Predicate<Component> predicate, @Nullable ComponentPattern.PatternCondition patternCondition, @Nullable ComponentPattern.TraversalCondition traversalCondition) {
        super();
        this.stylePattern = stylePattern;
        this.componentPredicate = predicate;
        this.patternCondition = patternCondition;
        this.traversalCondition = traversalCondition;
    }
}

