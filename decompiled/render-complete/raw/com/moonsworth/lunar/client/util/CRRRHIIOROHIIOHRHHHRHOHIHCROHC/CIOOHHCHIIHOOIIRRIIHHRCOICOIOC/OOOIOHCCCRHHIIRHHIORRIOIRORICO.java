/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.util.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.client.util.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import java.util.ArrayList;
import java.util.List;
import lombok.Generated;

public class OOOIOHCCCRHHIIRHHIORRIOIRORICO
implements HRIIORRRCCIIHRRIOHOHHIHROCIOHI {
    private final List<String> ICHHCRIOIOROCOIIOOIICCHRRCOIRO;

    @Override
    public String HHIIROHHHRORHCHHIHRIIRIOCRCCIC(int n) {
        StringBuilder stringBuilder = new StringBuilder();
        boolean bl = true;
        for (String string : this.ICHHCRIOIOROCOIIOOIICCHRRCOIRO) {
            if (bl) {
                bl = false;
            } else {
                stringBuilder.append("\n");
            }
            stringBuilder.append(com.moonsworth.lunar.client.util.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OICHIRCRICRRCCOCCIRIIOCOOHOHCR(string, n));
        }
        return stringBuilder.toString();
    }

    public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
        return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cRRRHIIOROHIIOHRHHHRHOHIHCROHC);
    }

    @Generated
    private OOOIOHCCCRHHIIRHHIORRIOIRORICO(List<String> list) {
        super();
        this.ICHHCRIOIOROCOIIOOIICCHRRCOIRO = list;
    }

    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        private final CRRRHIIOROHIIOHRHHHRHOHIHCROHC CORHHORIHIROHCIICROHCIRRORIRRH;
        private final List<String> CIRHIIOIHCOCORICRIRRHHROHHIRRH = new ArrayList<String>();
        private final List<String> OCOICORCOCRHHCOOHCCRICICICRCCO = new ArrayList<String>();

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
            super();
            this.CORHHORIHIROHCIICROHCIRRORIRRH = cRRRHIIOROHIIOHRHHHRHOHIHCROHC;
        }

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HOROHCOCROOCOHHCICIIORIHHRCCHR(String object) {
            if (((String)object).charAt(((String)object).length() - 1) != '.') {
                object = (String)object + ".";
            }
            this.CIRHIIOIHCOCORICRIRRHHROHHIRRH.add(" * " + (String)object);
            return this;
        }

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CCHRCIIOCOOCHICHORRHRRORCHOIOH(String ... stringArray) {
            for (String string : stringArray) {
                this.HOROHCOCROOCOHHCICIIORIHHRCCHR(string);
            }
            return this;
        }

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, String string) {
            if (!oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.validTypes.contains((Object)this.CORHHORIHIROHCIICROHCIRRORIRRH)) {
                throw new RuntimeException("JavaDoc tag cannot be applied to this type: `" + oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.name() + "` -> `" + this.CORHHORIHIROHCIICROHCIRRORIRRH.name() + "`");
            }
            this.OCOICORCOCRHHCOOHCCRICICICRCCO.add(" * @" + oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.name().toLowerCase() + " " + string);
            return this;
        }

        public OOOIOHCCCRHHIIRHHIORRIOIRORICO OIIICHCOCCHORORRCIOOHIICCIRHIO() {
            ArrayList<String> arrayList = new ArrayList<String>();
            arrayList.add("/**");
            if (!this.CIRHIIOIHCOCORICRIRRHHROHHIRRH.isEmpty()) {
                arrayList.addAll(this.CIRHIIOIHCOCORICRIRRHHROHHIRRH);
            } else {
                arrayList.add(" * No documentation available.");
                arrayList.add(" *");
            }
            if (!this.OCOICORCOCRHHCOOHCCRICICICRCCO.isEmpty()) {
                if (!this.CIRHIIOIHCOCORICRIRRHHROHHIRRH.isEmpty()) {
                    arrayList.add(" *");
                }
                arrayList.addAll(this.OCOICORCOCRHHCOOHCCRICICICRCCO);
            }
            arrayList.add(" */");
            return new OOOIOHCCCRHHIIRHHIORRIOIRORICO(arrayList);
        }
    }

    public static enum CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
        CLASS,
        INTERFACE,
        ENUM,
        FIELD,
        METHOD;


        private CRRRHIIOROHIIOHRHHHRHOHIHCROHC() {
        }

        static {
        }
    }

    public static enum OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
        DEPRECATED(CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CLASS, CRRRHIIOROHIIOHRHHHRHOHIHCROHC.INTERFACE, CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ENUM, CRRRHIIOROHIIOHRHHHRHOHIHCROHC.FIELD, CRRRHIIOROHIIOHRHHHRHOHIHCROHC.METHOD),
        SEE(CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CLASS, CRRRHIIOROHIIOHRHHHRHOHIHCROHC.INTERFACE, CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ENUM, CRRRHIIOROHIIOHRHHHRHOHIHCROHC.FIELD, CRRRHIIOROHIIOHRHHHRHOHIHCROHC.METHOD),
        PARAM(CRRRHIIOROHIIOHRHHHRHOHIHCROHC.METHOD),
        RETURN(CRRRHIIOROHIIOHRHHHRHOHIHCROHC.METHOD),
        EXCEPTION(CRRRHIIOROHIIOHRHHHRHOHIHCROHC.METHOD),
        THROWS(CRRRHIIOROHIIOHRHHHRHOHIHCROHC.METHOD),
        AUTHOR(CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CLASS, CRRRHIIOROHIIOHRHHHRHOHIHCROHC.INTERFACE, CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ENUM, CRRRHIIOROHIIOHRHHHRHOHIHCROHC.METHOD),
        VERSION(CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CLASS, CRRRHIIOROHIIOHRHHHRHOHIHCROHC.INTERFACE, CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ENUM),
        SINCE(CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CLASS, CRRRHIIOROHIIOHRHHHRHOHIHCROHC.INTERFACE, CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ENUM, CRRRHIIOROHIIOHRHHHRHOHIHCROHC.FIELD, CRRRHIIOROHIIOHRHHHRHOHIHCROHC.METHOD);

        private final List<CRRRHIIOROHIIOHRHHHRHOHIHCROHC> validTypes;

        private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(CRRRHIIOROHIIOHRHHHRHOHIHCROHC ... cRRRHIIOROHIIOHRHHHRHOHIHCROHCArray) {
            this.validTypes = List.of(cRRRHIIOROHIIOHRHHHRHOHIHCROHCArray);
        }

        @Generated
        public List<CRRRHIIOROHIIOHRHHHRHOHIHCROHC> getValidTypes() {
            return this.validTypes;
        }

        static {
        }
    }
}

