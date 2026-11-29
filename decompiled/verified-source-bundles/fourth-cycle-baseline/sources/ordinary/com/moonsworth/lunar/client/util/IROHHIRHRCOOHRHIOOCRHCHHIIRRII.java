/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.util;

public class IROHHIRHRCOOHRHIOOCRHCHHIIRRII {
    public float x;
    public float y;

    public IROHHIRHRCOOHRHIOOCRHCHHIIRRII() {
        super();
    }

    public IROHHIRHRCOOHRHIOOCRHCHHIIRRII(float f, float f2) {
        super();
        this.x = f;
        this.y = f2;
    }

    public void set(float f, float f2) {
        this.x = f;
        this.y = f2;
    }

    public IROHHIRHRCOOHRHIOOCRHCHHIIRRII OCHCCCRIRRRHHCOHHRCOIORRHHHROO() {
        {
        float f = this.x * this.x + this.y * this.y;
        if (f > 0.0f) {
            f = 1.0f / (float)Math.sqrt(f);
            this.x *= f;
            this.y *= f;
        }
        }
        return this;
    }
}
