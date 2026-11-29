/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.client.version;

import lombok.Generated;

public final class LunarClientVersion {
    String gitBranch;
    String gitCommit;
    String semVer;

    @Generated
    LunarClientVersion(String string, String string2, String string3) {
        super();
        this.gitBranch = string;
        this.gitCommit = string2;
        this.semVer = string3;
    }

    @Generated
    public static LunarClientVersionBuilder builder() {
        return new LunarClientVersionBuilder();
    }

    @Generated
    public String getGitBranch() {
        return this.gitBranch;
    }

    @Generated
    public String getGitCommit() {
        return this.gitCommit;
    }

    @Generated
    public String getSemVer() {
        return this.semVer;
    }

    @Generated
    public static class LunarClientVersionBuilder {
        @Generated
        private String gitBranch;
        @Generated
        private String gitCommit;
        @Generated
        private String semVer;

        @Generated
        LunarClientVersionBuilder() {
            super();
        }

        @Generated
        public LunarClientVersionBuilder gitBranch(String string) {
            this.gitBranch = string;
            return this;
        }

        @Generated
        public LunarClientVersionBuilder gitCommit(String string) {
            this.gitCommit = string;
            return this;
        }

        @Generated
        public LunarClientVersionBuilder semVer(String string) {
            this.semVer = string;
            return this;
        }

        @Generated
        public LunarClientVersion build() {
            return new LunarClientVersion(this.gitBranch, this.gitCommit, this.semVer);
        }

        @Generated
        public String toString() {
            return "LunarClientVersion.LunarClientVersionBuilder(gitBranch=" + this.gitBranch + ", gitCommit=" + this.gitCommit + ", semVer=" + this.semVer + ")";
        }
    }
}

