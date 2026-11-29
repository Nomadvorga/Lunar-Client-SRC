/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import java.util.Map;
import java.util.Objects;

public abstract class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    private Object instance;
    private Boolean RRHOROCHIOOIOIIICCOHHHCHOCOCRH;
    private final String HIHRCOCCIOCIIRIOOIIIRHCCCRHHCI;

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, Boolean bl) {
        super();
        this.HIHRCOCCIOCIIRIOOIIIRHCCCRHHCI = string;
        this.RRHOROCHIOOIOIIICCOHHHCHOCOCRH = bl;
    }

    public abstract Map<String, Class<?>> ICIRHCORRIORIIHIHICIIIHIOROHRC();

    public Object CHROIIOOOOICOOOROICIRHHOOORHHR() {
        return this.instance;
    }

    public void ICOIIRIRRICCHHCCHRIHCHIROCOOHO(Object object) {
        this.instance = object;
    }

    public Object IIHCHIIHCOIICRRCIOCOIRHHHHHRHR() {
        return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this);
    }

    private Object CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CHROIIOOOOICOOOROICIRHHOOORHHR() == null) {
            return null;
        }
        if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CHROIIOOOOICOOOROICIRHHOOORHHR() instanceof CIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
            return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CHROIIOOOOICOOOROICIRHHOOORHHR());
        }
        return cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CHROIIOOOOICOOOROICIRHHOOORHHR();
    }

    public String OCHHHHHRIHRHHOORORCIHOOOIOHIRC() {
        return this.HIHRCOCCIOCIIRIOOIIIRHCCCRHHCI;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("class ").append(this.getClass()).append(" {\n");
        stringBuilder.append("    instance: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.instance)).append("\n");
        stringBuilder.append("    isNullable: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.RRHOROCHIOOIOIIICCOHHHCHOCOCRH)).append("\n");
        stringBuilder.append("    schemaType: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.HIHRCOCCIOCIIRIOOIIIRHCCCRHHCI)).append("\n");
        stringBuilder.append("}");
        return stringBuilder.toString();
    }

    private String HRIIORRRCCIIHRRIOHOHHIHROCIOHI(Object object) {
        if (object == null) {
            return "null";
        }
        return object.toString().replace("\n", "\n    ");
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)object;
        return Objects.equals(this.instance, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.instance) && Objects.equals(this.RRHOROCHIOOIOIIICCOHHHCHOCOCRH, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RRHOROCHIOOIOIIICCOHHHCHOCOCRH) && Objects.equals(this.HIHRCOCCIOCIIRIOOIIIRHCCCRHHCI, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HIHRCOCCIOCIIRIOOIIIRHCCCRHHCI);
    }

    public int hashCode() {
        return Objects.hash(this.instance, this.RRHOROCHIOOIOIIICCOHHHCHOCOCRH, this.HIHRCOCCIOCIIRIOOIIIRHCCCRHHCI);
    }

    public Boolean HCCHCOOHHRCRCCOROCHHCHRIIRCIRR() {
        if (Boolean.TRUE.equals(this.RRHOROCHIOOIOIIICCOHHHCHOCOCRH)) {
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }
}

