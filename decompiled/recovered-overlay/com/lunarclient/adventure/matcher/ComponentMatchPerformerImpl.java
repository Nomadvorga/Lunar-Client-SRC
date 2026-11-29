/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Iterators
 *  com.google.common.collect.PeekingIterator
 *  lombok.Generated
 */
package com.lunarclient.adventure.matcher;

import com.google.common.collect.Iterators;
import com.google.common.collect.PeekingIterator;
import com.lunarclient.adventure.matcher.ComponentMatchPerformer;
import com.lunarclient.adventure.pattern.ComponentPattern;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import lombok.Generated;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.format.Style;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class ComponentMatchPerformerImpl<S extends State>
implements ComponentMatchPerformer<S> {
    protected static final ComponentMatchPerformerImpl<State> INSTANCE = new ComponentMatchPerformerImpl();

    public ComponentMatchPerformerImpl() {
        super();
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public boolean matches(@NotNull Component var1_1, @NotNull S var2_2) {
        ++var2_2.depth;
        var var3_3 = var2_2.getStyleDeque();
        if (var3_3 != null) {
            var var4_4 = new StyleFrame();
            if (!var3_3.isEmpty()) {
                var4_4.set(var3_3.getLast());
            }
            var4_4.apply(var1_1.style());
            var3_3.push(var4_4);
        }
        boolean var4_5 = false;
        block15: while (var2_2.patternIterator.hasNext()) {
            block40: {
                block39: {
                    var var5_6 = (ComponentPattern)var2_2.patternIterator.peek();
                    boolean var6_7 = false;
                    if (var3_3 != null) {
                        var1_1 = var1_1.style(var3_3.getLast().applyTo(var1_1.style()));
                    }
                    if (!var5_6.matches(var1_1)) break block39;
                    boolean var7_8 = false;
                    var var8_10 = var5_6.shouldTraverse(++var2_2.matchCount, var2_2.singlePatternCount + 1, var2_2.depth);
                    switch (var8_10) {
                        case NEXT_COMPONENT: {
                            var6_7 = true;
                            break;
                        }
                        case BREAK: {
                            var7_8 = true;
                            break;
                        }
                        case BREAK_NO_CHILDREN: {
                            var4_5 = true;
                            var7_8 = true;
                            break;
                        }
                        case SOFT_STOP: {
                            var2_2.patternIterator.next();
                            ++var2_2.successfulMatches;
                            continue block15;
                        }
                        case STOP: {
                            var2_2.patternIterator.next();
                            var2_2.running = false;
                            break block15;
                        }
                        default: {
                            break;
                        }
                    }
                    {
                            if (!var7_8 && !var6_7) {
                                if (var1_1 instanceof TextComponent) {
                                    var var9_12 = (TextComponent)var1_1;
                                    var var10_14 = var9_12.content();
                                    var var11_15 = var5_6.getIgnorePattern();
                                    if (var11_15 != null && var11_15.matcher((CharSequence)var10_14).find()) {
                                        var2_2.running = false;
                                        return false;
                                    }
                                    var var12_16 = var5_6.getPattern();
                                    if (var12_16 != null) {
                                        var var13_17 = var12_16.matcher((CharSequence)var10_14);
                                        block16: while (var13_17.find()) {
                                            var var14_18 = var5_6.shouldMatch(var13_17, var2_2.matchCount, var2_2.singlePatternCount + 1, var2_2.depth);
                                            switch (var14_18) {
                                                case CONTINUE: {
                                                    continue block16;
                                                }
                                                case NEXT_COMPONENT: {
                                                    ++var2_2.singlePatternCount;
                                                    var6_7 = true;
                                                    break block16;
                                                }
                                                case BREAK: {
                                                    break block16;
                                                }
                                                case BREAK_NO_CHILDREN: {
                                                    var4_5 = true;
                                                    break block16;
                                                }
                                                case SOFT_STOP: {
                                                    var2_2.patternIterator.next();
                                                    ++var2_2.successfulMatches;
                                                    continue block15;
                                                }
                                                case STOP: {
                                                    var2_2.patternIterator.next();
                                                    var2_2.running = false;
                                                    break block15;
                                                }
                                                default: {
                                                    if (!(var2_2.successfulMatches <= 0 || var2_2.gapsBetween || var13_17.start() == 0 && var13_17.end() == var10_14.length())) {
                                                        var2_2.running = false;
                                                        break block15;
                                                    }
                                                    ++var2_2.singlePatternCount;
                                                    ++var2_2.successfulMatches;
                                                    continue block16;
                                                }
                                            }
                                        }
                                        if (!var6_7) {
                                            if (var2_2.singlePatternCount > 0) {
                                                var2_2.singlePatternCount = 0;
                                                var2_2.patternIterator.next();
                                                var2_2.firstMatch = false;
                                            } else if (var2_2.successfulMatches > 0 && !var2_2.gapsBetween) {
                                                var2_2.running = false;
                                                return false;
                                            }
                                        }
                                    } else {
                                        var2_2.patternIterator.next();
                                        ++var2_2.successfulMatches;
                                    }
                                } else {
                                    var2_2.patternIterator.next();
                                    ++var2_2.successfulMatches;
                                }
                                if (var2_2.firstMatch && var2_2.startsWith) {
                                    var2_2.running = false;
                                    return false;
                                }
                                if (var2_2.successfulMatches == var2_2.requiredMatches) {
                                    return true;
                                }
                            }
                            break block40;
                        }
                }
                if (var2_2.firstMatch != false && var2_2.startsWith != false || var2_2.successfulMatches > 0 && var2_2.gapsBetween == false || var2_2.singlePatternCount > 0) {
                    var2_2.running = false;
                    return false;
                }
            }
            var2_2.firstMatch = false;
            if (var4_5 || !var2_2.running) break;
            var var7_9 = var1_1.children();
            int var8_11 = var7_9.size();
            for (int var9_13 = 0; var9_13 < var8_11; ++var9_13) {
                var var10_14 = var7_9.get(var9_13);
                if (this.matches((Component)var10_14, var2_2)) {
                    if (var2_2.endsWith && (var2_2.patternIterator.hasNext() || var9_13 != var8_11 - 1)) {
                        var2_2.running = false;
                        return false;
                    }
                    return true;
                }
                if (!var2_2.running) break block15;
            }
            break;
        }
        if (!(!var2_2.running || var2_2.successfulMatches != var2_2.requiredMatches || var2_2.endsWith && var2_2.patternIterator.hasNext())) {
            return true;
        }
        if (var2_2.getStyleDeque() != null) {
            var2_2.getStyleDeque().pop();
        }
        --var2_2.depth;
        return false;
    }

    @Override
    public boolean matches(@NotNull Component component, @NotNull Object object) {
        return this.matches(component, (S)((State)object));
    }

    static {
    }

    public static class State {
        final PeekingIterator<ComponentPattern> patternIterator;
        final boolean startsWith;
        final boolean endsWith;
        final boolean gapsBetween;
        final int requiredMatches;
        boolean running = true;
        boolean firstMatch = true;
        int singlePatternCount = 0;
        int matchCount = 0;
        int successfulMatches = 0;
        int depth = -1;

        public State(List<ComponentPattern> list, boolean bl, boolean bl2, boolean bl3, int n) {
            super();
            this.patternIterator = Iterators.peekingIterator(list.iterator());
            this.startsWith = bl;
            this.endsWith = bl2;
            this.gapsBetween = bl3;
            this.requiredMatches = n;
        }

        public State(PeekingIterator<ComponentPattern> peekingIterator, boolean bl, boolean bl2, boolean bl3, int n) {
            super();
            this.patternIterator = peekingIterator;
            this.startsWith = bl;
            this.endsWith = bl2;
            this.gapsBetween = bl3;
            this.requiredMatches = n;
        }

        @Nullable
        public Deque<StyleFrame> getStyleDeque() {
            return null;
        }
    }

    protected static final class StyleFrame {
        private int color = -1;
        private int style = 0;

        void set(@NotNull StyleFrame styleFrame) {
            this.color = styleFrame.color;
            this.style = styleFrame.style;
        }

        public Style applyTo(@NotNull Style style) {
            Style style2 = style;
            if (this.color != -1) {
                style2 = style2.color(TextColor.color(this.color));
            }
            for (TextDecoration textDecoration : TextDecoration.values()) {
                if ((this.style & textDecoration.ordinal() * 2) == 0) continue;
                style2 = style2.decoration(textDecoration, true);
            }
            return style2;
        }

        public void apply(@NotNull Style style) {
            this.applyColor(style);
            for (TextDecoration textDecoration : TextDecoration.values()) {
                this.applyDecoration(style, textDecoration);
            }
        }

        private void applyColor(Style style) {
            TextColor textColor = style.color();
            if (textColor != null) {
                this.color = textColor.value();
            }
        }

        private void applyDecoration(Style style, TextDecoration textDecoration) {
            switch (style.decoration(textDecoration)) {
                case TRUE: {
                    this.style |= textDecoration.ordinal() * 2;
                    break;
                }
                case FALSE: {
                    this.style &= ~(textDecoration.ordinal() * 2);
                }
            }
        }

        @Generated
        public StyleFrame() {
            super();
        }
    }

    public static class StateInherit
    extends State {
        private final Deque<StyleFrame> styleDeque = new ArrayDeque<StyleFrame>();

        public StateInherit(List<ComponentPattern> list, boolean bl, boolean bl2, boolean bl3, int n) {
            super(list, bl, bl2, bl3, n);
        }

        @Override
        @Generated
        public Deque<StyleFrame> getStyleDeque() {
            return this.styleDeque;
        }
    }
}
