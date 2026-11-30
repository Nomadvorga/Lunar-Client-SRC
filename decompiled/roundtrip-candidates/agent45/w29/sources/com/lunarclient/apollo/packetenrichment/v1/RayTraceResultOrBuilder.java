/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.packetenrichment.v1;

import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.apollo.packetenrichment.v1.BlockHit;
import com.lunarclient.apollo.packetenrichment.v1.BlockHitOrBuilder;
import com.lunarclient.apollo.packetenrichment.v1.EntityHit;
import com.lunarclient.apollo.packetenrichment.v1.EntityHitOrBuilder;
import com.lunarclient.apollo.packetenrichment.v1.Miss;
import com.lunarclient.apollo.packetenrichment.v1.MissOrBuilder;
import com.lunarclient.apollo.packetenrichment.v1.RayTraceResult;

public interface RayTraceResultOrBuilder
extends MessageOrBuilder {
    public boolean hasBlock();

    public BlockHit getBlock();

    public BlockHitOrBuilder getBlockOrBuilder();

    public boolean hasEntity();

    public EntityHit getEntity();

    public EntityHitOrBuilder getEntityOrBuilder();

    public boolean hasMiss();

    public Miss getMiss();

    public MissOrBuilder getMissOrBuilder();

    public RayTraceResult.HitCase getHitCase();
}

