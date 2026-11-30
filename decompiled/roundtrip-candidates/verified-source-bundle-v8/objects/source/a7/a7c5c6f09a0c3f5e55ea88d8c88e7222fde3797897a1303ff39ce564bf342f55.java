/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.module.cooldown;

import java.awt.Color;
import lombok.Generated;
import org.jetbrains.annotations.Nullable;

public final class CooldownStyle {
    @Nullable
    Color circleStartColor;
    @Nullable
    Color circleEndColor;
    @Nullable
    Color circleEdgeColor;
    @Nullable
    Color textColor;

    @Generated
    CooldownStyle(@Nullable Color color, @Nullable Color color2, @Nullable Color color3, @Nullable Color color4) {
        super();
        this.circleStartColor = color;
        this.circleEndColor = color2;
        this.circleEdgeColor = color3;
        this.textColor = color4;
    }

    @Generated
    public static CooldownStyleBuilder builder() {
        return new CooldownStyleBuilder();
    }

    @Nullable
    @Generated
    public Color getCircleStartColor() {
        return this.circleStartColor;
    }

    @Nullable
    @Generated
    public Color getCircleEndColor() {
        return this.circleEndColor;
    }

    @Nullable
    @Generated
    public Color getCircleEdgeColor() {
        return this.circleEdgeColor;
    }

    @Nullable
    @Generated
    public Color getTextColor() {
        return this.textColor;
    }

    @Generated
    public static class CooldownStyleBuilder {
        @Generated
        private Color circleStartColor;
        @Generated
        private Color circleEndColor;
        @Generated
        private Color circleEdgeColor;
        @Generated
        private Color textColor;

        @Generated
        CooldownStyleBuilder() {
            super();
        }

        @Generated
        public CooldownStyleBuilder circleStartColor(@Nullable Color color) {
            this.circleStartColor = color;
            return this;
        }

        @Generated
        public CooldownStyleBuilder circleEndColor(@Nullable Color color) {
            this.circleEndColor = color;
            return this;
        }

        @Generated
        public CooldownStyleBuilder circleEdgeColor(@Nullable Color color) {
            this.circleEdgeColor = color;
            return this;
        }

        @Generated
        public CooldownStyleBuilder textColor(@Nullable Color color) {
            this.textColor = color;
            return this;
        }

        @Generated
        public CooldownStyle build() {
            return new CooldownStyle(this.circleStartColor, this.circleEndColor, this.circleEdgeColor, this.textColor);
        }

        @Generated
        public String toString() {
            return "CooldownStyle.CooldownStyleBuilder(circleStartColor=" + this.circleStartColor + ", circleEndColor=" + this.circleEndColor + ", circleEdgeColor=" + this.circleEdgeColor + ", textColor=" + this.textColor + ")";
        }
    }
}

