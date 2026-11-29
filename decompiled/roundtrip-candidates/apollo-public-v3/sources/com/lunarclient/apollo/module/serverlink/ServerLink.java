/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.module.serverlink;

import lombok.Generated;
import net.kyori.adventure.text.Component;

public final class ServerLink {
    String id;
    Component displayName;
    String url;

    @Generated
    ServerLink(String string, Component component, String string2) {
        super();
        this.id = string;
        this.displayName = component;
        this.url = string2;
    }

    @Generated
    public static ServerLinkBuilder builder() {
        return new ServerLinkBuilder();
    }

    @Generated
    public String getId() {
        return this.id;
    }

    @Generated
    public Component getDisplayName() {
        return this.displayName;
    }

    @Generated
    public String getUrl() {
        return this.url;
    }

    @Generated
    public static class ServerLinkBuilder {
        @Generated
        private String id;
        @Generated
        private Component displayName;
        @Generated
        private String url;

        @Generated
        ServerLinkBuilder() {
            super();
        }

        @Generated
        public ServerLinkBuilder id(String string) {
            this.id = string;
            return this;
        }

        @Generated
        public ServerLinkBuilder displayName(Component component) {
            this.displayName = component;
            return this;
        }

        @Generated
        public ServerLinkBuilder url(String string) {
            this.url = string;
            return this;
        }

        @Generated
        public ServerLink build() {
            return new ServerLink(this.id, this.displayName, this.url);
        }

        @Generated
        public String toString() {
            return "ServerLink.ServerLinkBuilder(id=" + this.id + ", displayName=" + this.displayName + ", url=" + this.url + ")";
        }
    }
}

