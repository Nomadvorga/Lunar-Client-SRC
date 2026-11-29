/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.module.hologram;

import com.lunarclient.apollo.common.location.ApolloLocation;
import java.util.List;
import lombok.Generated;
import net.kyori.adventure.text.Component;

public final class Hologram {
    String id;
    ApolloLocation location;
    List<Component> lines;
    boolean showThroughWalls;
    boolean showShadow;
    boolean showBackground;

    @Generated
    Hologram(String string, ApolloLocation apolloLocation, List<Component> list, boolean bl, boolean bl2, boolean bl3) {
        super();
        this.id = string;
        this.location = apolloLocation;
        this.lines = list;
        this.showThroughWalls = bl;
        this.showShadow = bl2;
        this.showBackground = bl3;
    }

    @Generated
    public static HologramBuilder builder() {
        return new HologramBuilder();
    }

    @Generated
    public String getId() {
        return this.id;
    }

    @Generated
    public ApolloLocation getLocation() {
        return this.location;
    }

    @Generated
    public List<Component> getLines() {
        return this.lines;
    }

    @Generated
    public boolean isShowThroughWalls() {
        return this.showThroughWalls;
    }

    @Generated
    public boolean isShowShadow() {
        return this.showShadow;
    }

    @Generated
    public boolean isShowBackground() {
        return this.showBackground;
    }

    @Generated
    public static class HologramBuilder {
        @Generated
        private String id;
        @Generated
        private ApolloLocation location;
        @Generated
        private List<Component> lines;
        @Generated
        private boolean showThroughWalls;
        @Generated
        private boolean showShadow;
        @Generated
        private boolean showBackground;

        @Generated
        HologramBuilder() {
            super();
        }

        @Generated
        public HologramBuilder id(String string) {
            this.id = string;
            return this;
        }

        @Generated
        public HologramBuilder location(ApolloLocation apolloLocation) {
            this.location = apolloLocation;
            return this;
        }

        @Generated
        public HologramBuilder lines(List<Component> list) {
            this.lines = list;
            return this;
        }

        @Generated
        public HologramBuilder showThroughWalls(boolean bl) {
            this.showThroughWalls = bl;
            return this;
        }

        @Generated
        public HologramBuilder showShadow(boolean bl) {
            this.showShadow = bl;
            return this;
        }

        @Generated
        public HologramBuilder showBackground(boolean bl) {
            this.showBackground = bl;
            return this;
        }

        @Generated
        public Hologram build() {
            return new Hologram(this.id, this.location, this.lines, this.showThroughWalls, this.showShadow, this.showBackground);
        }

        @Generated
        public String toString() {
            return "Hologram.HologramBuilder(id=" + this.id + ", location=" + this.location + ", lines=" + this.lines + ", showThroughWalls=" + this.showThroughWalls + ", showShadow=" + this.showShadow + ", showBackground=" + this.showBackground + ")";
        }
    }
}

