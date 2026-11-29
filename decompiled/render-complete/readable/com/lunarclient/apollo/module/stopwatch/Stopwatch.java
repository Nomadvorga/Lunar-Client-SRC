/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.module.stopwatch;

import com.lunarclient.apollo.common.location.HudPosition;
import java.awt.Color;
import lombok.Generated;
import org.jetbrains.annotations.Nullable;

public final class Stopwatch {
    String id;
    String name;
    boolean resetOnStart;
    boolean preventModification;
    boolean hideWhenStopped;
    @Nullable
    String displayFormat;
    @Nullable
    Color textColor;
    @Nullable
    HudPosition hudPosition;

    @Generated
    Stopwatch(String string, String string2, boolean bl, boolean bl2, boolean bl3, @Nullable String string3, @Nullable Color color, @Nullable HudPosition hudPosition) {
        super();
        this.id = string;
        this.name = string2;
        this.resetOnStart = bl;
        this.preventModification = bl2;
        this.hideWhenStopped = bl3;
        this.displayFormat = string3;
        this.textColor = color;
        this.hudPosition = hudPosition;
    }

    @Generated
    public static StopwatchBuilder builder() {
        return new StopwatchBuilder();
    }

    @Generated
    public String getId() {
        return this.id;
    }

    @Generated
    public String getName() {
        return this.name;
    }

    @Generated
    public boolean isResetOnStart() {
        return this.resetOnStart;
    }

    @Generated
    public boolean isPreventModification() {
        return this.preventModification;
    }

    @Generated
    public boolean isHideWhenStopped() {
        return this.hideWhenStopped;
    }

    @Nullable
    @Generated
    public String getDisplayFormat() {
        return this.displayFormat;
    }

    @Nullable
    @Generated
    public Color getTextColor() {
        return this.textColor;
    }

    @Nullable
    @Generated
    public HudPosition getHudPosition() {
        return this.hudPosition;
    }

    @Generated
    public static class StopwatchBuilder {
        @Generated
        private String id;
        @Generated
        private String name;
        @Generated
        private boolean resetOnStart;
        @Generated
        private boolean preventModification;
        @Generated
        private boolean hideWhenStopped;
        @Generated
        private String displayFormat;
        @Generated
        private Color textColor;
        @Generated
        private HudPosition hudPosition;

        @Generated
        StopwatchBuilder() {
            super();
        }

        @Generated
        public StopwatchBuilder id(String string) {
            this.id = string;
            return this;
        }

        @Generated
        public StopwatchBuilder name(String string) {
            this.name = string;
            return this;
        }

        @Generated
        public StopwatchBuilder resetOnStart(boolean bl) {
            this.resetOnStart = bl;
            return this;
        }

        @Generated
        public StopwatchBuilder preventModification(boolean bl) {
            this.preventModification = bl;
            return this;
        }

        @Generated
        public StopwatchBuilder hideWhenStopped(boolean bl) {
            this.hideWhenStopped = bl;
            return this;
        }

        @Generated
        public StopwatchBuilder displayFormat(@Nullable String string) {
            this.displayFormat = string;
            return this;
        }

        @Generated
        public StopwatchBuilder textColor(@Nullable Color color) {
            this.textColor = color;
            return this;
        }

        @Generated
        public StopwatchBuilder hudPosition(@Nullable HudPosition hudPosition) {
            this.hudPosition = hudPosition;
            return this;
        }

        @Generated
        public Stopwatch build() {
            return new Stopwatch(this.id, this.name, this.resetOnStart, this.preventModification, this.hideWhenStopped, this.displayFormat, this.textColor, this.hudPosition);
        }

        @Generated
        public String toString() {
            return "Stopwatch.StopwatchBuilder(id=" + this.id + ", name=" + this.name + ", resetOnStart=" + this.resetOnStart + ", preventModification=" + this.preventModification + ", hideWhenStopped=" + this.hideWhenStopped + ", displayFormat=" + this.displayFormat + ", textColor=" + this.textColor + ", hudPosition=" + this.hudPosition + ")";
        }
    }
}

