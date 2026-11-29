/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;

import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import com.moonsworth.lunar.client.util.IHCIOIHHOIIRHHRCCCICOHCCRHOHCI;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import toxi.geom.Circle;

public class CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC() {
        super();
    }

    public static List<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(List<HCOOHOOCIIIHOICIOCHCOCCOIIIIIH> list, float f, float f2, int n) {
        return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(list, 20, 50, f, f2, 1.0, n);
    }

    public static List<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(List<HCOOHOOCIIIHOICIOCHCOCCOIIIIIH> list, int n, int n2, float f, float f2, double d, int n3) {
        ArrayList<HCOOHOOCIIIHOICIOCHCOCCOIIIIIH> arrayList = new ArrayList<HCOOHOOCIIIHOICIOCHCOCCOIIIIIH>(list);
        ArrayList<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> arrayList2 = new ArrayList<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO>();
        int n4 = 0;
        while (n4 < n2 && arrayList.size() >= n3) {
            int n5;
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = null;
            for (int i = 0; i < n; ++i) {
                CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2 = CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(arrayList, f, f2, d, n3);
                if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2 == null || cIOOHHCHIIHOOIIRRIIHHRCOICOIOC != null && !(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HOHIHIOOHCIHRHRRCHOCHHORRHORIC() < cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.HOHIHIOOHCIHRHRRCHOCHHORRHORIC())) continue;
                cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2;
            }
            if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == null) {
                ++n4;
                continue;
            }
            n4 = 0;
            double d2 = 0.0;
            Object object = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HRHHOORRRRCICCHROICRCICORRHIIR().iterator();
            while (object.hasNext()) {
                n5 = object.next();
                d2 += (double)((HCOOHOOCIIIHOICIOCHCOCCOIIIIIH)arrayList.get(n5)).ROHCIOIOOOHRICHIOOIROCHHCIHIRO();
            }
            d2 /= (double)cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HRHHOORRRRCICCHROICRCICORRHIIR().size();
            object = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HRHHOORRRRCICCHROICRCICORRHIIR().iterator();
            while (object.hasNext()) {
                n5 = object.next();
                IHCIOIHHOIIRHHRCCCICOHCCRHOHCI.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(arrayList, n5);
            }
            object = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRHIOHOCIHIHHOHIHRCCHICCCOHIR();
            arrayList2.add(new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(((Circle)object).x, ((Circle)object).y, d2, ((Circle)object).getRadius(), cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HRHHOORRRRCICCHROICRCICORRHIIR().size()));
        }
        return arrayList2;
    }

    @Nullable
    private static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(List<HCOOHOOCIIIHOICIOCHCOCCOIIIIIH> list, float f, float f2, double d, int n) {
        HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH = list.get((int)((double)list.size() * Math.random()));
        HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH2 = list.get((int)((double)list.size() * Math.random()));
        HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH3 = list.get((int)((double)list.size() * Math.random()));
        if (hCOOHOOCIIIHOICIOCHCOCCOIIIIIH == hCOOHOOCIIIHOICIOCHCOCCOIIIIIH2 || hCOOHOOCIIIHOICIOCHCOCCOIIIIIH == hCOOHOOCIIIHOICIOCHCOCCOIIIIIH3 || hCOOHOOCIIIHOICIOCHCOCCOIIIIIH2 == hCOOHOOCIIIHOICIOCHCOCCOIIIIIH3) {
            return null;
        }
        Circle circle = Circle.from3Points(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.RRCCHCCIICORICIICCOHICIHHCCOCC(), hCOOHOOCIIIHOICIOCHCOCCOIIIIIH2.RRCCHCCIICORICIICCOHICIHHCCOCC(), hCOOHOOCIIIHOICIOCHCOCCOIIIIIH3.RRCCHCCIICORICIICCOHICIHHCCOCC());
        if (circle == null) {
            return null;
        }
        float f3 = circle.getRadius();
        if (Float.isNaN(f3) || f3 < f || f3 > f2) {
            return null;
        }
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        double d2 = 0.0;
        for (int i = 0; i < list.size(); ++i) {
            double d3 = Math.abs(circle.distanceTo(list.get(i).RRCCHCCIICORICIICCOHICIHHCCOCC()) - f3);
            if (!(d3 < d)) continue;
            arrayList.add(i);
            d2 += d - d3;
        }
        if (arrayList.size() >= n) {
            Collections.reverse(arrayList);
            return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(d2, circle, arrayList);
        }
        return null;
    }

    private static final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends Record {
        final private double RRICCHIRCROHRRRCOORHOORHIRCOIC;
        final private Circle circle;
        final private ArrayList<Integer> OOCOROOICOHHOHCCHCCCOCCHRCOROO;

        private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(double d, Circle circle, ArrayList<Integer> arrayList) {
            super();
            this.RRICCHIRCROHRRRCOORHOORHIRCOIC = d;
            this.circle = circle;
            this.OOCOROOICOHHOHCCHCCCOCCHRCOROO = arrayList;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "score;circle;removeIndexes", "RRICCHIRCROHRRRCOORHOORHIRCOIC", "circle", "OOCOROOICOHHOHCCHCCCOCCHRCOROO"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "score;circle;removeIndexes", "RRICCHIRCROHRRRCOORHOORHIRCOIC", "circle", "OOCOROOICOHHOHCCHCCCOCCHRCOROO"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "score;circle;removeIndexes", "RRICCHIRCROHRRRCOORHOORHIRCOIC", "circle", "OOCOROOICOHHOHCCHCCCOCCHRCOROO"}, this, object);
        }

        public double HOHIHIOOHCIHRHRRCHOCHHORRHORIC() {
            return this.RRICCHIRCROHRRRCOORHOORHIRCOIC;
        }

        public Circle CRRHIOHOCIHIHHOHIHRCCHICCCOHIR() {
            return this.circle;
        }

        public ArrayList<Integer> HRHHOORRRRCICCHROICRCICORRHIIR() {
            return this.OOCOROOICOHHOHCCHCCCOCCHRCOROO;
        }
    }

    public static final class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
    extends Record {
        final private double HIRORCOCHOROCHOOOHHCIOCIRHORIR;
        final private double RCORCOOCCHRHRRRRCCHOCOCIIHOICO;
        final private double RIIRRCOOHCHIOHHIHROCICRHHOOHCH;
        final private double radius;
        final private int OORORIHCOORCIOCROORIIOCCROCRIR;

        public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(double d, double d2, double d3, double d4, int n) {
            super();
            this.HIRORCOCHOROCHOOOHHCIOCIRHORIR = d;
            this.RCORCOOCCHRHRRRRCCHOCOCIIHOICO = d2;
            this.RIIRRCOOHCHIOHHIHROCICRHHOOHCH = d3;
            this.radius = d4;
            this.OORORIHCOORCIOCROORIIOCCROCRIR = n;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, "centerX;centerZ;worldY;radius;points", "HIRORCOCHOROCHOOOHHCIOCIRHORIR", "RCORCOOCCHRHRRRRCCHOCOCIIHOICO", "RIIRRCOOHCHIOHHIHROCICRHHOOHCH", "radius", "OORORIHCOORCIOCROORIIOCCROCRIR"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, "centerX;centerZ;worldY;radius;points", "HIRORCOCHOROCHOOOHHCIOCIRHORIR", "RCORCOOCCHRHRRRRCCHOCOCIIHOICO", "RIIRRCOOHCHIOHHIHROCICRHHOOHCH", "radius", "OORORIHCOORCIOCROORIIOCCROCRIR"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, "centerX;centerZ;worldY;radius;points", "HIRORCOCHOROCHOOOHHCIOCIRHORIR", "RCORCOOCCHRHRRRRCCHOCOCIIHOICO", "RIIRRCOOHCHIOHHIHROCICRHHOOHCH", "radius", "OORORIHCOORCIOCROORIIOCCROCRIR"}, this, object);
        }

        public double OIHCHHHHIOHRIRCHRCOCROHCRORROH() {
            return this.HIRORCOCHOROCHOOOHHCIOCIRHORIR;
        }

        public double ROOCHOORIRRORCOCHCOCHROOIRHIIH() {
            return this.RCORCOOCCHRHRRRRCCHOCOCIIHOICO;
        }

        public double RRCRRHCHRCHOIIOROHORRRCCRICRRC() {
            return this.RIIRRCOOHCHIOHHIHROCICRHHOOHCH;
        }

        public double HRCOHRCCOCOHIHRIRIOHIHICRCHROR() {
            return this.radius;
        }

        public int RHIIIROORRROHRRCIOIHIRCCRIOIOR() {
            return this.OORORIHCOORCIOCROORIIOCCROCRIR;
        }
    }
}

