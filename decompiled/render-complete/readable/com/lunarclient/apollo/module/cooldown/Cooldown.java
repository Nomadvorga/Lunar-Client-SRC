/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.module.cooldown;

import com.lunarclient.apollo.common.icon.Icon;
import com.lunarclient.apollo.module.cooldown.CooldownStyle;
import java.time.Duration;
import lombok.Generated;
import org.jetbrains.annotations.Nullable;

public final class Cooldown {
    String name;
    Duration duration;
    Icon icon;
    @Nullable
    CooldownStyle style;

    @Generated
    Cooldown(String string, Duration duration, Icon icon, @Nullable CooldownStyle cooldownStyle) {
        super();
        this.name = string;
        this.duration = duration;
        this.icon = icon;
        this.style = cooldownStyle;
    }

    @Generated
    public static CooldownBuilder builder() {
        return new CooldownBuilder();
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
    public Icon getIcon() {
        return this.icon;
    }

    @Nullable
    @Generated
    public CooldownStyle getStyle() {
        return this.style;
    }

    @Generated
    public static class CooldownBuilder {
        @Generated
        private String name;
        @Generated
        private Duration duration;
        @Generated
        private Icon icon;
        @Generated
        private CooldownStyle style;

        @Generated
        CooldownBuilder() {
            super();
        }

        @Generated
        public CooldownBuilder name(String string) {
            this.name = string;
            return this;
        }

        @Generated
        public CooldownBuilder duration(Duration duration) {
            this.duration = duration;
            return this;
        }

        @Generated
        public CooldownBuilder icon(Icon icon) {
            this.icon = icon;
            return this;
        }

        @Generated
        public CooldownBuilder style(@Nullable CooldownStyle cooldownStyle) {
            this.style = cooldownStyle;
            return this;
        }

        @Generated
        public Cooldown build() {
            return new Cooldown(this.name, this.duration, this.icon, this.style);
        }

        @Generated
        public String toString() {
            return "Cooldown.CooldownBuilder(name=" + this.name + ", duration=" + this.duration + ", icon=" + this.icon + ", style=" + this.style + ")";
        }
    }
}

