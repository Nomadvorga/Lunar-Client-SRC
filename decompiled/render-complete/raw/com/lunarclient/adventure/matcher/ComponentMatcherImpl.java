/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.adventure.matcher;

import com.lunarclient.adventure.matcher.ComponentMatchPerformerImpl;
import com.lunarclient.adventure.matcher.ComponentMatcher;
import com.lunarclient.adventure.pattern.ComponentPattern;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import lombok.Generated;
import net.kyori.adventure.text.Component;
import net.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;

public class ComponentMatcherImpl
implements ComponentMatcher {
    private final List<ComponentPattern> patterns;
    private final boolean startsWith;
    private final boolean endsWith;
    private final boolean gapsBetween;
    private final int requiredMatches;

    @Override
    public boolean matches(Component component, boolean bl) {
        ComponentMatchPerformerImpl.State state = bl ? new ComponentMatchPerformerImpl.StateInherit(new ArrayList<ComponentPattern>(this.patterns), this.startsWith, this.endsWith, this.gapsBetween, this.requiredMatches) : new ComponentMatchPerformerImpl.State(new ArrayList<ComponentPattern>(this.patterns), this.startsWith, this.endsWith, this.gapsBetween, this.requiredMatches);
        return ComponentMatchPerformerImpl.INSTANCE.matches(component, state);
    }

    @Override
    @NotNull
    public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.of(ExaminableProperty.of("patterns", this.patterns), ExaminableProperty.of("startsWith", this.startsWith), ExaminableProperty.of("endsWith", this.endsWith), ExaminableProperty.of("gapsBetween", this.gapsBetween), ExaminableProperty.of("requiredMatches", this.requiredMatches));
    }

    @Generated
    public ComponentMatcherImpl(List<ComponentPattern> list, boolean bl, boolean bl2, boolean bl3, int n) {
        super();
        this.patterns = list;
        this.startsWith = bl;
        this.endsWith = bl2;
        this.gapsBetween = bl3;
        this.requiredMatches = n;
    }
}

