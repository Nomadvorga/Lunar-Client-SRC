/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.stats.metadata;

import com.lunarclient.apollo.stats.metadata.PlatformMetadata;

public interface ApolloMetadataManager {
    public PlatformMetadata extract();

    public void clear();
}

