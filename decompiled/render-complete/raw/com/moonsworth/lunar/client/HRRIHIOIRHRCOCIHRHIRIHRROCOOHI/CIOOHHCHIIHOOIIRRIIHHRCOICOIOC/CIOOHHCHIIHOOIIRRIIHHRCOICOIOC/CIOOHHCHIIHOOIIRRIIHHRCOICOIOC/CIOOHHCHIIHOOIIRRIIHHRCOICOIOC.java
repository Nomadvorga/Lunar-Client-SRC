/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.client.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

public abstract class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
implements CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
    protected CRRRHIIOROHIIOHRHHHRHOHIHCROHC[] ICOOIRHIOORCOCRICORCCHRRIOHCCI;
    protected String name;
    protected CRRRHIIOROHIIOHRHHHRHOHIHCROHC OIOOCOHCHORHHOROHHCIIORIHRORCC = new com.moonsworth.lunar.client.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(0.0);

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CRRRHIIOROHIIOHRHHHRHOHIHCROHC[] cRRRHIIOROHIIOHRHHHRHOHIHCROHCArray, String string) {
        super();
        if (cRRRHIIOROHIIOHRHHHRHOHIHCROHCArray.length < this.getRequiredArguments()) {
            String string2 = String.format("Function '%s' requires at least %s arguments. %s are given!", this.getName(), this.getRequiredArguments(), cRRRHIIOROHIIOHRHHHRHOHIHCROHCArray.length);
            throw new Exception(string2);
        }
        for (int i = 0; i < cRRRHIIOROHIIOHRHHHRHOHIHCROHCArray.length; ++i) {
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(i, cRRRHIIOROHIIOHRHHHRHOHIHCROHCArray[i]);
        }
        this.ICOOIRHIOORCOCRICORCCHRRIOHCCI = cRRRHIIOROHIIOHRHHHRHOHIHCROHCArray;
        this.name = string;
    }

    protected void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(int n, CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
    }

    @Override
    public void set(double d) {
    }

    @Override
    public void set(String string) {
    }

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC RHRHRRIORRIOHCHIRRCRORCCIRHRHO(int n) {
        if (n < 0 || n >= this.ICOOIRHIOORCOCRICORCCHRRIOHCCI.length) {
            throw new IllegalStateException("Index should be within the argument's length range! Given " + n + ", arguments length: " + this.ICOOIRHIOORCOCRICORCCHRRIOHCCI.length);
        }
        return this.ICOOIRHIOORCOCRICORCCHRRIOHCCI[n].IROCHHOICROCCOCCHOICOICOOORRIH();
    }

    public String toString() {
        Object object = "";
        for (int i = 0; i < this.ICOOIRHIOORCOCRICORCCHRRIOHCCI.length; ++i) {
            object = (String)object + this.ICOOIRHIOORCOCRICORCCHRRIOHCCI[i].toString();
            if (i >= this.ICOOIRHIOORCOCRICORCCHRRIOHCCI.length - 1) continue;
            object = (String)object + ", ";
        }
        return this.getName() + "(" + (String)object + ")";
    }

    public String getName() {
        return this.name;
    }

    public int getRequiredArguments() {
        return 0;
    }
}

