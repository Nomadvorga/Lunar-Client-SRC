/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.ORROHCOIIRHIHRRRICICIHOOCIOIRO;

public final class ICOIIRIRRICCHHCCHRIHCHIROCOOHO
extends Throwable {
    private final String className;

    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO(Throwable throwable, String string, Throwable throwable2) {
        super((String)(string == null ? throwable.getClass().getName() : throwable.getClass().getName() + ": " + string), throwable2);
        this.className = throwable.getClass().getName();
        this.setStackTrace(throwable.getStackTrace());
    }

    @Override
    public String toString() {
        String string = this.getLocalizedMessage();
        return string != null ? string : this.className;
    }
}

