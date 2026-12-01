/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.module.border;

import com.lunarclient.apollo.common.cuboid.Cuboid2D;
import java.awt.Color;
import lombok.Generated;
import org.jetbrains.annotations.Range;

public final class Border {
    String id;
    String world;
    boolean cancelEntry;
    boolean cancelExit;
    boolean canShrinkOrExpand;
    Color color;
    Cuboid2D bounds;
    @Range(from=0L, to=0x7FFFFFFFL) int durationTicks;

    @Generated
    Border(String string, String string2, boolean bl, boolean bl2, boolean bl3, Color color, Cuboid2D cuboid2D, int n) {
        super();
        this.id = string;
        this.world = string2;
        this.cancelEntry = bl;
        this.cancelExit = bl2;
        this.canShrinkOrExpand = bl3;
        this.color = color;
        this.bounds = cuboid2D;
        this.durationTicks = n;
    }

    @Generated
    public static BorderBuilder builder() {
        return new BorderBuilder();
    }

    @Generated
    public String getId() {
        return this.id;
    }

    @Generated
    public String getWorld() {
        return this.world;
    }

    @Generated
    public boolean isCancelEntry() {
        return this.cancelEntry;
    }

    @Generated
    public boolean isCancelExit() {
        return this.cancelExit;
    }

    @Generated
    public boolean isCanShrinkOrExpand() {
        return this.canShrinkOrExpand;
    }

    @Generated
    public Color getColor() {
        return this.color;
    }

    @Generated
    public Cuboid2D getBounds() {
        return this.bounds;
    }

    @Generated
    public int getDurationTicks() {
        return this.durationTicks;
    }

    @Generated
    public static class BorderBuilder {
        @Generated
        private String id;
        @Generated
        private String world;
        @Generated
        private boolean cancelEntry;
        @Generated
        private boolean cancelExit;
        @Generated
        private boolean canShrinkOrExpand;
        @Generated
        private Color color;
        @Generated
        private Cuboid2D bounds;
        @Generated
        private int durationTicks;

        @Generated
        BorderBuilder() {
            super();
        }

        @Generated
        public BorderBuilder id(String string) {
            this.id = string;
            return this;
        }

        @Generated
        public BorderBuilder world(String string) {
            this.world = string;
            return this;
        }

        @Generated
        public BorderBuilder cancelEntry(boolean bl) {
            this.cancelEntry = bl;
            return this;
        }

        @Generated
        public BorderBuilder cancelExit(boolean bl) {
            this.cancelExit = bl;
            return this;
        }

        @Generated
        public BorderBuilder canShrinkOrExpand(boolean bl) {
            this.canShrinkOrExpand = bl;
            return this;
        }

        @Generated
        public BorderBuilder color(Color color) {
            this.color = color;
            return this;
        }

        @Generated
        public BorderBuilder bounds(Cuboid2D cuboid2D) {
            this.bounds = cuboid2D;
            return this;
        }

        @Generated
        public BorderBuilder durationTicks(int n) {
            this.durationTicks = n;
            return this;
        }

        @Generated
        public Border build() {
            return new Border(this.id, this.world, this.cancelEntry, this.cancelExit, this.canShrinkOrExpand, this.color, this.bounds, this.durationTicks);
        }

        @Generated
        public String toString() {
            return "Border.BorderBuilder(id=" + this.id + ", world=" + this.world + ", cancelEntry=" + this.cancelEntry + ", cancelExit=" + this.cancelExit + ", canShrinkOrExpand=" + this.canShrinkOrExpand + ", color=" + this.color + ", bounds=" + this.bounds + ", durationTicks=" + this.durationTicks + ")";
        }
    }
}

