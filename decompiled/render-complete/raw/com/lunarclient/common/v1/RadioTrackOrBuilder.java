/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.common.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;
import java.util.List;

public interface RadioTrackOrBuilder
extends MessageOrBuilder {
    public String getTitle();

    public ByteString getTitleBytes();

    public List<String> getArtistNamesList();

    public int getArtistNamesCount();

    public String getArtistNames(int var1);

    public ByteString getArtistNamesBytes(int var1);

    public int getDuration();

    public int getProgress();

    public boolean getPaused();

    public String getImageUrl();

    public ByteString getImageUrlBytes();
}

