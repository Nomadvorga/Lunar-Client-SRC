/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.util;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import javax.annotation.Nullable;
import lombok.Generated;

public class ORRHOCCIOCCOHRHRRCRHRCROROCIOI
extends Random {
    @Nullable
    private Random OCHHRRHOIHOICCHHHHOOOHHRHCCRCC = null;

    private Random HCORIROHIRHOIRRHRCHHHROHROOHIC() {
        return this.OCHHRRHOIHOICCHHHHOOOHHRHCCRCC == null ? ThreadLocalRandom.current() : this.OCHHRRHOIHOICCHHHHOOOHHRHCCRCC;
    }

    @Override
    public synchronized void setSeed(long l) {
        if (this.OCHHRRHOIHOICCHHHHOOOHHRHCCRCC == null) {
            this.OCHHRRHOIHOICCHHHHOOOHHRHCCRCC = new Random(l);
        } else {
            this.OCHHRRHOIHOICCHHHHOOOHHRHCCRCC.setSeed(l);
        }
    }

    @Override
    public boolean nextBoolean() {
        return this.HCORIROHIRHOIRRHRCHHHROHROOHIC().nextBoolean();
    }

    @Override
    public int nextInt() {
        return this.HCORIROHIRHOIRRHRCHHHROHROOHIC().nextInt();
    }

    @Override
    public int nextInt(int n) {
        return this.HCORIROHIRHOIRRHRCHHHROHROOHIC().nextInt(n);
    }

    @Override
    public int nextInt(int n, int n2) {
        return this.HCORIROHIRHOIRRHRCHHHROHROOHIC().nextInt(n, n2);
    }

    @Override
    public long nextLong() {
        return this.HCORIROHIRHOIRRHRCHHHROHROOHIC().nextLong();
    }

    @Override
    public long nextLong(long l) {
        return this.HCORIROHIRHOIRRHRCHHHROHROOHIC().nextLong(l);
    }

    @Override
    public long nextLong(long l, long l2) {
        return this.HCORIROHIRHOIRRHRCHHHROHROOHIC().nextLong(l, l2);
    }

    @Override
    public float nextFloat() {
        return this.HCORIROHIRHOIRRHRCHHHROHROOHIC().nextFloat();
    }

    @Override
    public float nextFloat(float f) {
        return this.HCORIROHIRHOIRRHRCHHHROHROOHIC().nextFloat(f);
    }

    @Override
    public float nextFloat(float f, float f2) {
        return this.HCORIROHIRHOIRRHRCHHHROHROOHIC().nextFloat(f, f2);
    }

    @Override
    public double nextDouble() {
        return this.HCORIROHIRHOIRRHRCHHHROHROOHIC().nextDouble();
    }

    @Override
    public double nextDouble(double d) {
        return this.HCORIROHIRHOIRRHRCHHHROHROOHIC().nextDouble(d);
    }

    @Override
    public double nextDouble(double d, double d2) {
        return this.HCORIROHIRHOIRRHRCHHHROHROOHIC().nextDouble(d, d2);
    }

    @Override
    public IntStream ints() {
        return this.HCORIROHIRHOIRRHRCHHHROHROOHIC().ints();
    }

    @Override
    public IntStream ints(long l) {
        return this.HCORIROHIRHOIRRHRCHHHROHROOHIC().ints(l);
    }

    @Override
    public IntStream ints(long l, int n, int n2) {
        return this.HCORIROHIRHOIRRHRCHHHROHROOHIC().ints(l, n, n2);
    }

    @Override
    public IntStream ints(int n, int n2) {
        return this.HCORIROHIRHOIRRHRCHHHROHROOHIC().ints(n, n2);
    }

    @Override
    public LongStream longs() {
        return this.HCORIROHIRHOIRRHRCHHHROHROOHIC().longs();
    }

    @Override
    public LongStream longs(long l) {
        return this.HCORIROHIRHOIRRHRCHHHROHROOHIC().longs(l);
    }

    @Override
    public LongStream longs(long l, long l2, long l3) {
        return this.HCORIROHIRHOIRRHRCHHHROHROOHIC().longs(l, l2, l3);
    }

    @Override
    public LongStream longs(long l, long l2) {
        return this.HCORIROHIRHOIRRHRCHHHROHROOHIC().longs(l, l2);
    }

    @Override
    public DoubleStream doubles() {
        return this.HCORIROHIRHOIRRHRCHHHROHROOHIC().doubles();
    }

    @Override
    public DoubleStream doubles(long l) {
        return this.HCORIROHIRHOIRRHRCHHHROHROOHIC().doubles(l);
    }

    @Override
    public DoubleStream doubles(long l, double d, double d2) {
        return this.HCORIROHIRHOIRRHRCHHHROHROOHIC().doubles(l, d, d2);
    }

    @Override
    public DoubleStream doubles(double d, double d2) {
        return this.HCORIROHIRHOIRRHRCHHHROHROOHIC().doubles(d, d2);
    }

    @Generated
    public ORRHOCCIOCCOHRHRRCRHRCROROCIOI() {
        super();
    }
}

