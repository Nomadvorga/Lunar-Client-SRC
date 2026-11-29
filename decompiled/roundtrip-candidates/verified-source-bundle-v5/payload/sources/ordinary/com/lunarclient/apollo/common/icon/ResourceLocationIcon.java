/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.common.icon;

import com.lunarclient.apollo.common.icon.Icon;
import lombok.Generated;

public final class ResourceLocationIcon
extends Icon {
    String resourceLocation;

    @Generated
    ResourceLocationIcon(String string) {
        super();
        this.resourceLocation = string;
    }

    @Generated
    public static ResourceLocationIconBuilder builder() {
        return new ResourceLocationIconBuilder();
    }

    @Generated
    public String getResourceLocation() {
        return this.resourceLocation;
    }

    @Generated
    public static class ResourceLocationIconBuilder {
        @Generated
        private String resourceLocation;

        @Generated
        ResourceLocationIconBuilder() {
            super();
        }

        @Generated
        public ResourceLocationIconBuilder resourceLocation(String string) {
            this.resourceLocation = string;
            return this;
        }

        @Generated
        public ResourceLocationIcon build() {
            return new ResourceLocationIcon(this.resourceLocation);
        }

        @Generated
        public String toString() {
            return "ResourceLocationIcon.ResourceLocationIconBuilder(resourceLocation=" + this.resourceLocation + ")";
        }
    }
}

