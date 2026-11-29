/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.module.nametag;

import java.util.List;
import lombok.Generated;
import net.kyori.adventure.text.Component;

public final class Nametag {
    List<Component> lines;

    @Generated
    Nametag(List<Component> list) {
        super();
        this.lines = list;
    }

    @Generated
    public static NametagBuilder builder() {
        return new NametagBuilder();
    }

    @Generated
    public List<Component> getLines() {
        return this.lines;
    }

    @Generated
    public static class NametagBuilder {
        @Generated
        private List<Component> lines;

        @Generated
        NametagBuilder() {
            super();
        }

        @Generated
        public NametagBuilder lines(List<Component> list) {
            this.lines = list;
            return this;
        }

        @Generated
        public Nametag build() {
            return new Nametag(this.lines);
        }

        @Generated
        public String toString() {
            return "Nametag.NametagBuilder(lines=" + this.lines + ")";
        }
    }
}

