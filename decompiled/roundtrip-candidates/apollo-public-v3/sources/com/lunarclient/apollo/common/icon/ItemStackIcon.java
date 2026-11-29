/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.common.icon;

import com.lunarclient.apollo.common.icon.Icon;
import com.lunarclient.apollo.common.profile.Profile;
import lombok.Generated;
import org.jetbrains.annotations.Nullable;

public final class ItemStackIcon
extends Icon {
    String itemName;
    int itemId;
    int customModelData;
    @Nullable
    Profile profile;

    @Generated
    ItemStackIcon(String string, int n, int n2, @Nullable Profile profile) {
        super();
        this.itemName = string;
        this.itemId = n;
        this.customModelData = n2;
        this.profile = profile;
    }

    @Generated
    public static ItemStackIconBuilder builder() {
        return new ItemStackIconBuilder();
    }

    @Generated
    public String getItemName() {
        return this.itemName;
    }

    @Generated
    public int getItemId() {
        return this.itemId;
    }

    @Generated
    public int getCustomModelData() {
        return this.customModelData;
    }

    @Nullable
    @Generated
    public Profile getProfile() {
        return this.profile;
    }

    @Generated
    public static class ItemStackIconBuilder {
        @Generated
        private String itemName;
        @Generated
        private int itemId;
        @Generated
        private int customModelData;
        @Generated
        private Profile profile;

        @Generated
        ItemStackIconBuilder() {
            super();
        }

        @Generated
        public ItemStackIconBuilder itemName(String string) {
            this.itemName = string;
            return this;
        }

        @Generated
        public ItemStackIconBuilder itemId(int n) {
            this.itemId = n;
            return this;
        }

        @Generated
        public ItemStackIconBuilder customModelData(int n) {
            this.customModelData = n;
            return this;
        }

        @Generated
        public ItemStackIconBuilder profile(@Nullable Profile profile) {
            this.profile = profile;
            return this;
        }

        @Generated
        public ItemStackIcon build() {
            return new ItemStackIcon(this.itemName, this.itemId, this.customModelData, this.profile);
        }

        @Generated
        public String toString() {
            return "ItemStackIcon.ItemStackIconBuilder(itemName=" + this.itemName + ", itemId=" + this.itemId + ", customModelData=" + this.customModelData + ", profile=" + this.profile + ")";
        }
    }
}

