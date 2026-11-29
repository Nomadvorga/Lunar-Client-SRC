/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.module.stopwatch;

import com.lunarclient.apollo.common.location.HudPosition;
import java.awt.Color;
import java.time.Duration;
import lombok.Generated;
import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.Nullable;

public final class Timer {
    String id;
    String name;
    Duration duration;
    boolean loop;
    boolean preventModification;
    boolean hideWhenStopped;
    @Nullable
    String displayFormat;
    @Nullable
    Component titleText;
    boolean inGameNotification;
    @Nullable
    Color textColor;
    @Nullable
    HudPosition hudPosition;

    @Generated
    Timer(String string, String string2, Duration duration, boolean bl, boolean bl2, boolean bl3, @Nullable String string3, @Nullable Component component, boolean bl4, @Nullable Color color, @Nullable HudPosition hudPosition) {
        super();
        this.id = string;
        this.name = string2;
        this.duration = duration;
        this.loop = bl;
        this.preventModification = bl2;
        this.hideWhenStopped = bl3;
        this.displayFormat = string3;
        this.titleText = component;
        this.inGameNotification = bl4;
        this.textColor = color;
        this.hudPosition = hudPosition;
    }

    @Generated
    public static TimerBuilder builder() {
        return new TimerBuilder();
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
    public Duration getDuration() {
        return this.duration;
    }

    @Generated
    public boolean isLoop() {
        return this.loop;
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
    public Component getTitleText() {
        return this.titleText;
    }

    @Generated
    public boolean isInGameNotification() {
        return this.inGameNotification;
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
    public static class TimerBuilder {
        @Generated
        private String id;
        @Generated
        private String name;
        @Generated
        private Duration duration;
        @Generated
        private boolean loop;
        @Generated
        private boolean preventModification;
        @Generated
        private boolean hideWhenStopped;
        @Generated
        private String displayFormat;
        @Generated
        private Component titleText;
        @Generated
        private boolean inGameNotification;
        @Generated
        private Color textColor;
        @Generated
        private HudPosition hudPosition;

        @Generated
        TimerBuilder() {
            super();
        }

        @Generated
        public TimerBuilder id(String string) {
            this.id = string;
            return this;
        }

        @Generated
        public TimerBuilder name(String string) {
            this.name = string;
            return this;
        }

        @Generated
        public TimerBuilder duration(Duration duration) {
            this.duration = duration;
            return this;
        }

        @Generated
        public TimerBuilder loop(boolean bl) {
            this.loop = bl;
            return this;
        }

        @Generated
        public TimerBuilder preventModification(boolean bl) {
            this.preventModification = bl;
            return this;
        }

        @Generated
        public TimerBuilder hideWhenStopped(boolean bl) {
            this.hideWhenStopped = bl;
            return this;
        }

        @Generated
        public TimerBuilder displayFormat(@Nullable String string) {
            this.displayFormat = string;
            return this;
        }

        @Generated
        public TimerBuilder titleText(@Nullable Component component) {
            this.titleText = component;
            return this;
        }

        @Generated
        public TimerBuilder inGameNotification(boolean bl) {
            this.inGameNotification = bl;
            return this;
        }

        @Generated
        public TimerBuilder textColor(@Nullable Color color) {
            this.textColor = color;
            return this;
        }

        @Generated
        public TimerBuilder hudPosition(@Nullable HudPosition hudPosition) {
            this.hudPosition = hudPosition;
            return this;
        }

        @Generated
        public Timer build() {
            return new Timer(this.id, this.name, this.duration, this.loop, this.preventModification, this.hideWhenStopped, this.displayFormat, this.titleText, this.inGameNotification, this.textColor, this.hudPosition);
        }

        @Generated
        public String toString() {
            return "Timer.TimerBuilder(id=" + this.id + ", name=" + this.name + ", duration=" + this.duration + ", loop=" + this.loop + ", preventModification=" + this.preventModification + ", hideWhenStopped=" + this.hideWhenStopped + ", displayFormat=" + this.displayFormat + ", titleText=" + this.titleText + ", inGameNotification=" + this.inGameNotification + ", textColor=" + this.textColor + ", hudPosition=" + this.hudPosition + ")";
        }
    }
}

