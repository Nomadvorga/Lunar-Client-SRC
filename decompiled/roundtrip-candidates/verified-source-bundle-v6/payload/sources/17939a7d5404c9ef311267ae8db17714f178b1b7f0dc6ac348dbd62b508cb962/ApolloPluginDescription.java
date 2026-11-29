/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.stats;

import java.util.List;
import lombok.Generated;

public class ApolloPluginDescription {
    String name;
    String description;
    List<String> authors;
    String version;

    @Generated
    ApolloPluginDescription(String string, String string2, List<String> list, String string3) {
        super();
        this.name = string;
        this.description = string2;
        this.authors = list;
        this.version = string3;
    }

    @Generated
    public static ApolloPluginDescriptionBuilder builder() {
        return new ApolloPluginDescriptionBuilder();
    }

    @Generated
    public String getName() {
        return this.name;
    }

    @Generated
    public String getDescription() {
        return this.description;
    }

    @Generated
    public List<String> getAuthors() {
        return this.authors;
    }

    @Generated
    public String getVersion() {
        return this.version;
    }

    @Generated
    public static class ApolloPluginDescriptionBuilder {
        @Generated
        private String name;
        @Generated
        private String description;
        @Generated
        private List<String> authors;
        @Generated
        private String version;

        @Generated
        ApolloPluginDescriptionBuilder() {
            super();
        }

        @Generated
        public ApolloPluginDescriptionBuilder name(String string) {
            this.name = string;
            return this;
        }

        @Generated
        public ApolloPluginDescriptionBuilder description(String string) {
            this.description = string;
            return this;
        }

        @Generated
        public ApolloPluginDescriptionBuilder authors(List<String> list) {
            this.authors = list;
            return this;
        }

        @Generated
        public ApolloPluginDescriptionBuilder version(String string) {
            this.version = string;
            return this;
        }

        @Generated
        public ApolloPluginDescription build() {
            return new ApolloPluginDescription(this.name, this.description, this.authors, this.version);
        }

        @Generated
        public String toString() {
            return "ApolloPluginDescription.ApolloPluginDescriptionBuilder(name=" + this.name + ", description=" + this.description + ", authors=" + this.authors + ", version=" + this.version + ")";
        }
    }
}

