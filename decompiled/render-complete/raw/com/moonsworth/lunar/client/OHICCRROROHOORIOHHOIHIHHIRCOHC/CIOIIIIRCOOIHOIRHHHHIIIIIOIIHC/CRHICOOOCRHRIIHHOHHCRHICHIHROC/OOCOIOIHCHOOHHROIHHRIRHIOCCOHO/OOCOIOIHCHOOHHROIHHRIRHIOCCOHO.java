/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.util.function.Consumer;

public abstract class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    public static final int HOIOOHRRROHOCOHHCICOOOHRHIRHHO = 242;
    public static final int IHRIIIIIOCHCHHRRRCHCCOCOHIIHIC = 52;
    private final int[] values;
    private final String label;
    protected int OIHOHROHCHOIORRICOCRCHRIIHRIHI = 0;
    protected int COCHICOCROHCRIOOIRHOOHICHOCCCR = 0;
    protected String CIHIIIIRCOIIHHCRRRRCOIOOOCOOII;
    private long OHROIOIIICCRICCIRRICCRIIOCCCCH = 0L;
    private int valueIndex = -1;
    private boolean CHOOCIHCIOHICRCIHIIHOICICCHCHC = false;

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(int n, String string) {
        super();
        this.values = new int[n];
        this.label = string;
    }

    public void IOCOORCOORCOHCRHIHHROCCCIRHHOR() {
        this.valueIndex = -1;
        this.CHOOCIHCIOHICRCIHIIHOICICCHCHC = false;
        this.COCHICOCROHCRIOOIRHOOHICHOCCCR = 0;
        this.OHROIOIIICCRICCIRRICCRIIOCCCCH = 0L;
    }

    public void forEach(Consumer<Integer> consumer) {
        int n;
        for (n = this.valueIndex; n >= 0; --n) {
            consumer.accept(this.values[n]);
        }
        if (this.CHOOCIHCIOHICRCIHIIHOICICCHCHC) {
            for (n = this.values.length - 1; n > this.valueIndex; --n) {
                consumer.accept(this.values[n]);
            }
        }
    }

    public void RCOICIHIROCHHIHOICCIIOOIRHOHII(int n) {
        ++this.valueIndex;
        if (this.valueIndex >= this.values.length) {
            this.valueIndex = 0;
            this.CHOOCIHCIOHICRCIHIIHOICICCHCHC = true;
        }
        if (this.CHOOCIHCIOHICRCIHIIHOICICCHCHC) {
            int n2 = this.values[this.valueIndex];
            this.OHROIOIIICCRICCIRRICCRIIOCCCCH -= (long)n2;
            if (n2 == this.COCHICOCROHCRIOOIRHOOHICHOCCCR && n < this.COCHICOCROHCRIOOIRHOOHICHOCCCR) {
                this.OCCCRIOCCCOCOHHROCOICRIIHCICIC(this.valueIndex);
            }
        }
        this.values[this.valueIndex] = n;
        this.OHROIOIIICCRICCIRRICCRIIOCCCCH += (long)n;
        if (n > this.COCHICOCROHCRIOOIRHOOHICHOCCCR) {
            this.COCHICOCROHCRIOOIRHOOHICHOCCCR = n;
        }
    }

    protected void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(int n, String string) {
        if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION < n) {
            this.CIHIIIIRCOIIHHCRRRRCOIOOOCOOII = string;
        }
    }

    private void OCCCRIOCCCOCOHHROCOICRIIHCICIC(int n) {
        int n2 = 0;
        for (int i = 0; i < this.values.length; ++i) {
            if (i == n || this.values[i] <= n2) continue;
            n2 = this.values[i];
        }
        this.COCHICOCROHCRIOOIRHOOHICHOCCCR = n2;
    }

    public int ROCRIIOOOOIOCOCCIRCCCOHOHOHCHC() {
        if (this.CHOOCIHCIOHICRCIHIIHOICICCHCHC) {
            return this.values.length;
        }
        return this.valueIndex + 1;
    }

    public double IROOHRCCORCHIOCIOOHRRCCRIORCOH() {
        int n = this.ROCRIIOOOOIOCOCCIRCCCOHOHOHCHC();
        if (n == 0) {
            return 0.0;
        }
        return (double)this.OHROIOIIICCRICCIRRICCRIIOCCCCH / (double)n;
    }

    public int IHCHOCHIICCRRCHHOORCCCRRCOHCOR() {
        if (this.valueIndex == -1) {
            return 0;
        }
        return this.values[this.valueIndex];
    }

    protected int[] ROCIORCCCCHRRRORROICROOIHRRHCH() {
        return null;
    }

    public int IROIIROCIRCRHROROORHCCOIOIORIO() {
        return Math.max(this.COCHICOCROHCRIOOIRHOOHICHOCCCR, this.OIHOHROHCHOIORRICOCRCHRIIHRIHI);
    }

    public boolean RCIHOROHHIROIOCCOHHOICHRRCHCOI() {
        return this.CIHIIIIRCOIIHHCRRRRCOIOOOCOOII != null;
    }

    public abstract String HCCHCOOHHRCRCCOROCHHCHRIIRCIRR(int var1);

    protected int CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(int n, CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
        return cRRRHIIOROHIIOHRHHHRHOHIHCROHC.OHRIRHOOCRICCHOOOCHIHIRRHORRIO().RHRHIOOOHHROIRHRIRCOHROOCRRRHH.HHOOHHCICIICOHRRCORRHIOOCORHII(0.0f);
    }

    public boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC, CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC2, float f, float f2, boolean bl) {
        boolean bl2;
        Object object;
        if (this.RCIHOROHHIROIOCCOHHOICHRRCHCOI() && !bl) {
            return false;
        }
        int n = 50;
        int n2 = 240;
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = cRRRHIIOROHIIOHRHHHRHOHIHCROHC2.OHRIRHOOCRICCHOOOCHIHIRRHORRIO();
        int n3 = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RHICRCORHIROOOCHIHRIRROOROHOCH.HHOOHHCICIICOHRRCORRHIOOCORHII(0.0f);
        int n4 = cRRRHIIOROHIIOHRHHHRHOHIHCROHC2.OHRIRHOOCRICCHOOOCHIHIRRHORRIO().RHRHIOOOHHROIRHRIRCOHROOCRRRHH.HHOOHHCICIICOHRRCORRHIOOCORHII(0.0f);
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2 = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOCOROHIIRHCROOICOOIHCOIICCRI();
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2, (int)(f += 1.0f) - 1, (int)(f2 += 1.0f) - 1, n2 + 2, n + 2, n3);
        int n5 = n2 / this.values.length;
        int n6 = this.IROIIROCIRCRHROROORHCCOIOIORIO();
        if (!this.RCIHOROHHIROIOCCOHHOICHRRCHCOI()) {
            int n7;
            object = new int[this.ROCRIIOOOOIOCOCCIRCCCOHOHOHCHC()];
            bl2 = ((Object)object).length;
            for (n7 = this.valueIndex; n7 >= 0; --n7) {
                object[bl2 -= 1] = this.values[n7];
            }
            if (this.CHOOCIHCIOHICRCIHIIHOICICCHCHC) {
                for (n7 = this.values.length - 1; n7 > this.valueIndex; --n7) {
                    object[bl2 -= 1] = this.values[n7];
                }
            }
            n7 = (int)(f + (float)n2 - (float)(((Object)object).length * n5));
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(n7, f2, n5, n, n4, (int[])object, n6);
        }
        object = OCCCRIOCCCOCOHHROCOICRIIHCICIC.HCICROIRIRHCCICIHROOIHRHHRCORO();
        bl2 = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IRCCRORROHCHHOIICRHHHRRIOCCROO.CRROCOHOCHOCHHCOCRCRHCOROOIIIR();
        if (this.label != null && !this.label.isEmpty()) {
            float f3 = object.bridge$getStringWidth(this.label);
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((ICOIIRIRRICCHHCCHRIHCHIROCOOHO)object, this.label, (int)(f + (float)n2 - f3 - 1.0f), (int)(f2 + 1.0f), n3, bl2);
        }
        if (this.RCIHOROHHIROIOCCOHHOICHRRCHCOI()) {
            f2 += 26.0f;
            String string = "This chart is not available for";
            String string2 = "versions lower than " + this.CIHIIIIRCOIIHHCRRRRCOIOOOCOOII;
            int n8 = object.HRORHRCOCCRRRCOOCICOOIIHHOIORO();
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.CRRRHIIOROHIIOHRHHHRHOHIHCROHC((ICOIIRIRRICCHHCCHRIHCHIROCOOHO)object, string, (int)(f += 121.0f), (int)(f2 -= (float)n8 / 2.0f + 1.0f), -43691, bl2);
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.CRRRHIIOROHIIOHRHHHRHOHIHCROHC((ICOIIRIRRICCHHCCHRIHCHIROCOOHO)object, string2, (int)f, (int)(f2 += (float)n8), -43691, bl2);
            return true;
        }
        String string = this.HCCHCOOHHRCRCCOROCHHCHRIIRCIRR(n6);
        cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((ICOIIRIRRICCHHCCHRIHCHIROCOOHO)object, string, (int)f + 1, (int)f2 + 1, n3, bl2);
        int[] nArray = this.ROCIORCCCCHRRRORROICROOIHRRHCH();
        if (nArray == null) {
            return true;
        }
        for (int n9 : nArray) {
            double d = (double)n9 / (double)n6;
            float f4 = (float)((double)(f2 + (float)n) - d * (double)n);
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((int)f, (int)f4, (int)(f + (float)n2), (int)(f4 + 1.0f), n3);
            String string3 = this.HCCHCOOHHRCRCCOROCHHCHRIIRCIRR(n9);
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((ICOIIRIRRICCHHCCHRIHCHIROCOOHO)object, string3, (int)f + 1, (int)f4 + 2, n3, bl2);
        }
        return true;
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, int n, int n2, int n3, int n4, int n5) {
        cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(n, n2, n + n3, n2 + 1, n5);
        cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(n, n2, n + 1, n2 + n4, n5);
        cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(n + n3 - 1, n2, n + n3, n2 + n4, n5);
        cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(n, n2 + n4 - 1, n + n3, n2 + n4, n5);
    }
}

