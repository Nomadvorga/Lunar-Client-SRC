/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class HHIICHROIRHHCIRCIIOCOOHICCRIOC
extends Record {
    final private String IRRIICRIRCORCHHRICCHRHHCCRIRCH;
    final private HRIIORRRCCIIHRRIOHOHHIHROCIOHI RCOIHHHIIRCICHORRIRCHOHRICOORH;
    final private Object HHRIRHRIRROICHRICOCIICOCOCHOIO;

    public HHIICHROIRHHCIRCIIOCOOHICCRIOC(String string, HRIIORRRCCIIHRRIOHOHHIHROCIOHI hRIIORRRCCIIHRRIOHOHHIHROCIOHI, Object object) {
        super();
        this.IRRIICRIRCORCHHRICCHRHHCCRIRCH = string;
        this.RCOIHHHIIRCICHORRIRCHOHRICOORH = hRIIORRRCCIIHRRIOHOHHIHROCIOHI;
        this.HHRIRHRIRROICHRICOCIICOCOCHOIO = object;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{HHIICHROIRHHCIRCIIOCOOHICCRIOC.class, "id;source;keyObject", "IRRIICRIRCORCHHRICCHRHHCCRIRCH", "RCOIHHHIIRCICHORRIRCHOHRICOORH", "HHRIRHRIRROICHRICOCIICOCOCHOIO"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{HHIICHROIRHHCIRCIIOCOOHICCRIOC.class, "id;source;keyObject", "IRRIICRIRCORCHHRICCHRHHCCRIRCH", "RCOIHHHIIRCICHORRIRCHOHRICOORH", "HHRIRHRIRROICHRICOCIICOCOCHOIO"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{HHIICHROIRHHCIRCIIOCOOHICCRIOC.class, "id;source;keyObject", "IRRIICRIRCORCHHRICCHRHHCCRIRCH", "RCOIHHHIIRCICHORRIRCHOHRICOORH", "HHRIRHRIRROICHRICOCIICOCOCHOIO"}, this, object);
    }

    public String id() {
        return this.IRRIICRIRCORCHHRICCHRHHCCRIRCH;
    }

    public HRIIORRRCCIIHRRIOHOHHIHROCIOHI CHOOCRCHRRHOIIIRIORHOCRROOHORO() {
        return this.RCOIHHHIIRCICHORRIRCHOHRICOORH;
    }

    public Object IOIHOCIICHRHCHCCICRRIHRRHROCHH() {
        return this.HHRIRHRIRROICHRICOCIICOCOCHOIO;
    }
}

