/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.common.icon;

import com.lunarclient.apollo.common.icon.Icon;
import lombok.Generated;
import org.jetbrains.annotations.Range;

public final class SimpleResourceLocationIcon
extends Icon {
    String resourceLocation;
    @Range(from=0L, to=0x7FFFFFFFL) int size;

    @Generated
    SimpleResourceLocationIcon(String string, int n) {
        super();
        this.resourceLocation = string;
        this.size = n;
    }

    @Generated
    public static SimpleResourceLocationIconBuilder builder() {
        return new SimpleResourceLocationIconBuilder();
    }

    @Generated
    public String getResourceLocation() {
        return this.resourceLocation;
    }

    @Generated
    public int getSize() {
        return this.size;
    }

    @Generated
    public static class SimpleResourceLocationIconBuilder {
        @Generated
        private String resourceLocation;
        @Generated
        private int size;

        @Generated
        SimpleResourceLocationIconBuilder() {
            super();
        }

        @Generated
        public SimpleResourceLocationIconBuilder resourceLocation(String string) {
            this.resourceLocation = string;
            return this;
        }

        @Generated
        public SimpleResourceLocationIconBuilder size(int n) {
            this.size = n;
            return this;
        }

        @Generated
        public SimpleResourceLocationIcon build() {
            return new SimpleResourceLocationIcon(this.resourceLocation, this.size);
        }

        @Generated
        public String toString() {
            return "SimpleResourceLocationIcon.SimpleResourceLocationIconBuilder(resourceLocation=" + this.resourceLocation + ", size=" + this.size + ")";
        }
    }
}

