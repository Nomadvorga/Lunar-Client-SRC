/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.evnt.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;
import java.util.List;

public interface UpdateCosmeticsMessageOrBuilder
extends MessageOrBuilder {
    public List<String> getModelLocationsList();

    public int getModelLocationsCount();

    public String getModelLocations(int var1);

    public ByteString getModelLocationsBytes(int var1);

    public List<String> getAnimationLocationsList();

    public int getAnimationLocationsCount();

    public String getAnimationLocations(int var1);

    public ByteString getAnimationLocationsBytes(int var1);
}

