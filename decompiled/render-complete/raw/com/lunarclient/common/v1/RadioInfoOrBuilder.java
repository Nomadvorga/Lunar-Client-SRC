/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.common.v1;

import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.common.v1.RadioStation;
import com.lunarclient.common.v1.RadioStationOrBuilder;
import com.lunarclient.common.v1.RadioTrack;
import com.lunarclient.common.v1.RadioTrackOrBuilder;

public interface RadioInfoOrBuilder
extends MessageOrBuilder {
    public boolean hasTrack();

    public RadioTrack getTrack();

    public RadioTrackOrBuilder getTrackOrBuilder();

    public boolean hasStation();

    public RadioStation getStation();

    public RadioStationOrBuilder getStationOrBuilder();
}

