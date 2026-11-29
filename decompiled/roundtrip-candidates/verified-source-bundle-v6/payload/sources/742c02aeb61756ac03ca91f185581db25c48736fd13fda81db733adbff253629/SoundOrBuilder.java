/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.common.v1;

import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.apollo.common.v1.SimpleResourceLocationSound;
import com.lunarclient.apollo.common.v1.SimpleResourceLocationSoundOrBuilder;
import com.lunarclient.apollo.common.v1.Sound;

public interface SoundOrBuilder
extends MessageOrBuilder {
    public boolean hasSimpleResourceLocation();

    public SimpleResourceLocationSound getSimpleResourceLocation();

    public SimpleResourceLocationSoundOrBuilder getSimpleResourceLocationOrBuilder();

    public Sound.ContentsCase getContentsCase();
}

