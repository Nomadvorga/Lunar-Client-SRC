/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.limb.v1;

import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.apollo.common.v1.Uuid;
import com.lunarclient.apollo.common.v1.UuidOrBuilder;
import com.lunarclient.apollo.limb.v1.BodyPart;
import java.util.List;

public interface ResetBodyPartMessageOrBuilder
extends MessageOrBuilder {
    public boolean hasPlayerUuid();

    public Uuid getPlayerUuid();

    public UuidOrBuilder getPlayerUuidOrBuilder();

    public List<BodyPart> getBodyPartsList();

    public int getBodyPartsCount();

    public BodyPart getBodyParts(int var1);

    public List<Integer> getBodyPartsValueList();

    public int getBodyPartsValue(int var1);
}

