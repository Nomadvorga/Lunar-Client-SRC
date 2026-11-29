/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

public class HRIIORRRCCIIHRRIOHOHHIHROCIOHI {
    public boolean enabled;
    public long time;
    public long duration;

    public HRIIORRRCCIIHRRIOHOHHIHROCIOHI(long l) {
        super();
        this.duration = l;
    }

    public long getRemaining() {
        return this.time - System.currentTimeMillis();
    }

    public void mark() {
        this.mark(this.duration);
    }

    public void mark(long l) {
        this.enabled = true;
        this.time = System.currentTimeMillis() + l;
    }

    public void reset() {
        this.enabled = false;
    }

    public boolean checkReset() {
        boolean bl = this.check();
        if (bl) {
            this.reset();
        }
        return bl;
    }

    public boolean check() {
        return this.enabled && this.isTime();
    }

    public boolean isTime() {
        return System.currentTimeMillis() >= this.time;
    }

    public boolean checkRepeat() {
        if (!this.enabled) {
            this.mark();
        }
        return this.checkReset();
    }
}

