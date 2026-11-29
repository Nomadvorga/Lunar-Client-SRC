/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package com.lunarclient.apollo.module.notification;

import com.lunarclient.apollo.common.ApolloComponent;
import com.lunarclient.apollo.module.notification.Notification;
import com.lunarclient.apollo.module.notification.NotificationModule;
import com.lunarclient.apollo.network.NetworkTypes;
import com.lunarclient.apollo.notification.v1.DisplayNotificationMessage;
import com.lunarclient.apollo.notification.v1.ResetNotificationsMessage;
import com.lunarclient.apollo.player.AbstractApolloPlayer;
import com.lunarclient.apollo.recipients.Recipients;
import lombok.NonNull;
import net.kyori.adventure.text.Component;

public final class NotificationModuleImpl
extends NotificationModule {
    public NotificationModuleImpl() {
        super();
    }

    @Override
    public void displayNotification(@NonNull Recipients recipients2, @NonNull Notification notification) {
        String string;
        Component component;
        Component component2;
        String string2;
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        if (notification == null) {
            throw new NullPointerException("notification is marked non-null but is null");
        }
        DisplayNotificationMessage.Builder builder = DisplayNotificationMessage.newBuilder().setDisplayTime(NetworkTypes.toProtobuf(notification.getDisplayTime()));
        String string3 = notification.getTitle();
        if (string3 != null) {
            builder.setTitle(string3);
        }
        if ((string2 = notification.getDescription()) != null) {
            builder.setDescription(string2);
        }
        if ((component2 = notification.getTitleComponent()) != null) {
            builder.setTitleAdventureJsonLines(ApolloComponent.toJson(component2));
        }
        if ((component = notification.getDescriptionComponent()) != null) {
            builder.setDescriptionAdventureJsonLines(ApolloComponent.toJson(component));
        }
        if ((string = notification.getResourceLocation()) != null) {
            builder.setResourceLocation(string);
        }
        DisplayNotificationMessage displayNotificationMessage = builder.com_lunarclient_apollo_notification_v1_DisplayNotificationMessage_build();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(displayNotificationMessage));
    }

    @Override
    public void resetNotifications(@NonNull Recipients recipients2) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        ResetNotificationsMessage resetNotificationsMessage = ResetNotificationsMessage.getDefaultInstance();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(resetNotificationsMessage));
    }
}

