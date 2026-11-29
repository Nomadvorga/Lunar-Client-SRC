/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.notification.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.Duration;
import com.google.protobuf.DurationOrBuilder;
import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.apollo.common.v1.Icon;
import com.lunarclient.apollo.common.v1.IconOrBuilder;

public interface DisplayNotificationMessageOrBuilder
extends MessageOrBuilder {
    @Deprecated
    public String getTitle();

    @Deprecated
    public ByteString getTitleBytes();

    @Deprecated
    public String getDescription();

    @Deprecated
    public ByteString getDescriptionBytes();

    @Deprecated
    public String getResourceLocation();

    @Deprecated
    public ByteString getResourceLocationBytes();

    public boolean hasDisplayTime();

    public Duration getDisplayTime();

    public DurationOrBuilder getDisplayTimeOrBuilder();

    public String getTitleAdventureJsonLines();

    public ByteString getTitleAdventureJsonLinesBytes();

    public String getDescriptionAdventureJsonLines();

    public ByteString getDescriptionAdventureJsonLinesBytes();

    public boolean hasIcon();

    public Icon getIcon();

    public IconOrBuilder getIconOrBuilder();
}

