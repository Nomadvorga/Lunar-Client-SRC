/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.module.beam;

import com.lunarclient.apollo.common.location.ApolloBlockLocation;
import java.awt.Color;
import lombok.Generated;

public final class Beam {
    String id;
    Color color;
    ApolloBlockLocation location;

    @Generated
    Beam(String string, Color color, ApolloBlockLocation apolloBlockLocation) {
        super();
        this.id = string;
        this.color = color;
        this.location = apolloBlockLocation;
    }

    @Generated
    public static BeamBuilder builder() {
        return new BeamBuilder();
    }

    @Generated
    public String getId() {
        return this.id;
    }

    @Generated
    public Color getColor() {
        return this.color;
    }

    @Generated
    public ApolloBlockLocation getLocation() {
        return this.location;
    }

    @Generated
    public static class BeamBuilder {
        @Generated
        private String id;
        @Generated
        private Color color;
        @Generated
        private ApolloBlockLocation location;

        @Generated
        BeamBuilder() {
            super();
        }

        @Generated
        public BeamBuilder id(String string) {
            this.id = string;
            return this;
        }

        @Generated
        public BeamBuilder color(Color color) {
            this.color = color;
            return this;
        }

        @Generated
        public BeamBuilder location(ApolloBlockLocation apolloBlockLocation) {
            this.location = apolloBlockLocation;
            return this;
        }

        @Generated
        public Beam build() {
            return new Beam(this.id, this.color, this.location);
        }

        @Generated
        public String toString() {
            return "Beam.BeamBuilder(id=" + this.id + ", color=" + this.color + ", location=" + this.location + ")";
        }
    }
}

