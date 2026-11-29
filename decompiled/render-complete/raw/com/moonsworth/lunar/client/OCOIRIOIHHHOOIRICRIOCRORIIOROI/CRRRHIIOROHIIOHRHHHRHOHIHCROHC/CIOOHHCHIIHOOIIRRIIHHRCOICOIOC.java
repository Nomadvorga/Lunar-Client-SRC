/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.longs.LongArrayList
 *  it.unimi.dsi.fastutil.longs.LongIterator
 *  it.unimi.dsi.fastutil.longs.LongList
 */
package com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.lunarclient.websocket.performance.v1.RecordPerfSnapshotRequest;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongList;
import jdk.jfr.consumer.RecordingStream;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    private static final CIOOHHCHIIHOOIIRRIIHHRCOICOIOC COHIRHIOCIICRCRHCRROHRCRIRRHRI = new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC();
    private final LongList CCRCCOCRICIOICICRICCRRHCOIRHHO = new LongArrayList();

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super();
    }

    public void init() {
        RecordingStream recordingStream = new RecordingStream();
        recordingStream.enable("jdk.GarbageCollection");
        recordingStream.onEvent("jdk.GarbageCollection", recordedEvent -> {
            long l = recordedEvent.getDuration("sumOfPauses").toNanos() / 1000L;
            this.CCRCCOCRICIOICICRICCRRHCOIRHHO.add(l);
        });
        recordingStream.startAsync();
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RecordPerfSnapshotRequest.Builder builder) {
        long l;
        if (this.CCRCCOCRICIOICICRICCRRHCOIRHHO.isEmpty()) {
            return;
        }
        long l2 = Long.MIN_VALUE;
        long l3 = Long.MAX_VALUE;
        long l4 = 0L;
        LongIterator longIterator = this.CCRCCOCRICIOICICRICCRRHCOIRHHO.longIterator();
        while (longIterator.hasNext()) {
            l = longIterator.nextLong();
            l2 = Math.max(l2, l);
            l3 = Math.min(l3, l);
            l4 += l;
        }
        l = this.CCRCCOCRICIOICICRICCRRHCOIRHHO.getLong(this.CCRCCOCRICIOICICRICCRRHCOIRHHO.size() / 2);
        builder.setGcCycles(this.CCRCCOCRICIOICICRICCRRHCOIRHHO.size());
        builder.setLongestGcMicro((int)l2);
        builder.setShortestGcMicro((int)l3);
        builder.setAvgGcMicro((int)(l4 / (long)this.CCRCCOCRICIOICICRICCRRHCOIRHHO.size()));
        builder.setMedianGcMicro((int)l);
        this.CCRCCOCRICIOICICRICCRRHCOIRHHO.clear();
    }

    public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC ORRHOROROCIRRCICHIIIRCCHCICORI() {
        return COHIRHIOCIICRCRHCRROHRCRIRRHRI;
    }

    static {
    }
}

