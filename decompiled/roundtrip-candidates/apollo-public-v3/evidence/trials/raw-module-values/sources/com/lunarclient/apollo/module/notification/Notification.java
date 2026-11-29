/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.module.notification;

import java.time.Duration;
import lombok.Generated;
import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.Nullable;

public final class Notification {
    @Deprecated
    String title;
    @Deprecated
    String description;
    Component titleComponent;
    Component descriptionComponent;
    @Nullable
    String resourceLocation;
    Duration displayTime;

    @Generated
    Notification(String string, String string2, Component component, Component component2, @Nullable String string3, Duration duration) {
        super();
        this.title = string;
        this.description = string2;
        this.titleComponent = component;
        this.descriptionComponent = component2;
        this.resourceLocation = string3;
        this.displayTime = duration;
    }

    @Generated
    public static NotificationBuilder builder() {
        return new NotificationBuilder();
    }

    @Deprecated
    @Generated
    public String getTitle() {
        return this.title;
    }

    @Deprecated
    @Generated
    public String getDescription() {
        return this.description;
    }

    @Generated
    public Component getTitleComponent() {
        return this.titleComponent;
    }

    @Generated
    public Component getDescriptionComponent() {
        return this.descriptionComponent;
    }

    @Nullable
    @Generated
    public String getResourceLocation() {
        return this.resourceLocation;
    }

    @Generated
    public Duration getDisplayTime() {
        return this.displayTime;
    }

    @Generated
    public static class NotificationBuilder {
        @Generated
        private String title;
        @Generated
        private String description;
        @Generated
        private Component titleComponent;
        @Generated
        private Component descriptionComponent;
        @Generated
        private String resourceLocation;
        @Generated
        private Duration displayTime;

        @Generated
        NotificationBuilder() {
            super();
        }

        @Deprecated
        @Generated
        public NotificationBuilder title(String string) {
            this.title = string;
            return this;
        }

        @Deprecated
        @Generated
        public NotificationBuilder description(String string) {
            this.description = string;
            return this;
        }

        @Generated
        public NotificationBuilder titleComponent(Component component) {
            this.titleComponent = component;
            return this;
        }

        @Generated
        public NotificationBuilder descriptionComponent(Component component) {
            this.descriptionComponent = component;
            return this;
        }

        @Generated
        public NotificationBuilder resourceLocation(@Nullable String string) {
            this.resourceLocation = string;
            return this;
        }

        @Generated
        public NotificationBuilder displayTime(Duration duration) {
            this.displayTime = duration;
            return this;
        }

        @Generated
        public Notification build() {
            return new Notification(this.title, this.description, this.titleComponent, this.descriptionComponent, this.resourceLocation, this.displayTime);
        }

        @Generated
        public String toString() {
            return "Notification.NotificationBuilder(title=" + this.title + ", description=" + this.description + ", titleComponent=" + this.titleComponent + ", descriptionComponent=" + this.descriptionComponent + ", resourceLocation=" + this.resourceLocation + ", displayTime=" + this.displayTime + ")";
        }
    }
}

