/*
 * Decompiled with CFR 0.152.
 *
 * Could not load the following classes:
 *  org.joml.Quaternionf
 *  org.joml.Quaternionfc
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 */
package com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import org.joml.Quaternionf;
import org.joml.Quaternionfc;
import org.joml.Vector3f;
import org.joml.Vector3fc;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    public Entry[] ORCOIRCHHCOHICOROOOCRCOROOOROI = new Entry[32];
    public int index = 0;

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super();
        this.ORCOIRCHHCOHICOROOOCRCOROOOROI[0] = new Entry();
    }

    public void push() {
        Entry cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = this.ORCOIRCHHCOHICOROOOCRCOROOOROI[this.index++];
        Entry cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2 = this.ORCOIRCHHCOHICOROOOCRCOROOOROI[this.index];
        if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2 == null) {
            this.ORCOIRCHHCOHICOROOOCRCOROOOROI[this.index] = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2 = new Entry();
        }
        cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
    }

    public void pop() {
        --this.index;
    }

    public Entry HRRRICOCOIRHOHRRICOICRHOOOCCRI() {
        return this.ORCOIRCHHCOHICOROOOCRCOROOOROI[this.index];
    }

    public static class Entry {
        public final Vector3f HRHORRRIHCRICCHIICCOOCOORIRCHO = new Vector3f(1.0f);
        public final Quaternionf CIOOOCHCORHICOIHRHRHIRCIIHIICH = new Quaternionf();
        public final Vector3f CRRIRHHHHROORRCIOHOHRRCRRRIHIR = new Vector3f();
        private final Vector3f IRIRCCROOCOCOOHRCHHORHRIOOORCH = new Vector3f();

        public Entry() {
            super();
        }

        public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Entry cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
            this.HRHORRRIHCRICCHIICCOOCOORIRCHO.set((Vector3fc)cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HRHORRRIHCRICCHIICCOOCOORIRCHO);
            this.CIOOOCHCORHICOIHRHRHIRCIIHIICH.set((Quaternionfc)cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOOCHCORHICOIHRHRHIRCIIHIICH);
            this.CRRIRHHHHROORRCIOHOHRRCRRRIHIR.set((Vector3fc)cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRIRHHHHROORRCIOHOHRRCRRRIHIR);
        }

        public void OHICCRROROHOORIOHHOIHIHHIRCOHC(float f, float f2, float f3) {
            this.IRIRCCROOCOCOOHRCHHORHRIOOORCH.set(f, f2, f3);
            this.IRIRCCROOCOCOOHRCHHORHRIOOORCH.mul((Vector3fc)this.HRHORRRIHCRICCHIICCOOCOORIRCHO);
            this.IRIRCCROOCOCOOHRCHHORHRIOOORCH.rotate((Quaternionfc)this.CIOOOCHCORHICOIHRHRHIRCIIHIICH);
            this.CRRIRHHHHROORRCIOHOHRRCRRRIHIR.add((Vector3fc)this.IRIRCCROOCOCOOHRCHHORHRIOOORCH);
        }
    }
}
