/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.ArrayUtils
 *  org.apache.commons.lang3.Validate
 *  org.joml.Vector3f
 */
package com.moonsworth.lunar.client.CRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.Validate;
import org.joml.Vector3f;

public class ICOIIRIRRICCHHCCHRIHCHIROCOOHO {
    public final Vector3f CRRRHIICICHHIHIOOCCOROHRIOHCRR;
    public float OOHHCHHRHRIIRHRRHCCOHOOIHHHHRC;
    public float OHORHOOOIIRIIIOIHRHRIHIICCIOIH;

    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO(float f, float f2, float f3) {
        super();
        this.CRRRHIICICHHIHIOOCCOROHRIOHCRR = new Vector3f(f, f2, f3);
    }

    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO(double d, double d2, double d3) {
        super();
        this.CRRRHIICICHHIHIOOCCOROHRIOHCRR = new Vector3f((float)d, (float)d2, (float)d3);
    }

    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO RCRCIRCCHIIHOCCRRICHICCCRHRHIH(float f, float f2) {
        return new ICOIIRIRRICCHHCCHRIHCHIROCOOHO(this.CRRRHIICICHHIHIOOCCOROHRIOHCRR, f, f2);
    }

    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO RHRIIIOICIOOICOHOIHHIIRORHORIR(double[] dArray) {
        Validate.validIndex((Object[])ArrayUtils.toObject((double[])dArray), (int)1);
        return new ICOIIRIRRICCHHCCHRIHCHIROCOOHO(this.CRRRHIICICHHIHIOOCCOROHRIOHCRR, (float)dArray[0], (float)dArray[1]);
    }

    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO(Vector3f vector3f, float f, float f2) {
        super();
        this.CRRRHIICICHHIHIOOCCOROHRIOHCRR = vector3f;
        this.OOHHCHHRHRIIRHRRHCCOHOOIHHHHRC = f;
        this.OHORHOOOIIRIIIOIHRHRIHIICCIOIH = f2;
    }
}

