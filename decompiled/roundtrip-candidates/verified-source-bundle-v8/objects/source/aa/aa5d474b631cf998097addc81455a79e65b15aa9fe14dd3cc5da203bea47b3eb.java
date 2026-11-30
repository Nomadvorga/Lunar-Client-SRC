/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.CCHRCIIOCOOCHICHORRHRRORCHOIOH;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import java.util.ArrayList;
import java.util.List;
import lombok.Generated;
import org.jetbrains.annotations.Nullable;

public class ICOIIRIRRICCHHCCHRIHCHIROCOOHO {
    final private List<String> RCIOHHORRICIRCRCCRROICCOHCOICC = new ArrayList<String>();
    @Nullable
    private HHHIHHHCCHIORIOORIHOICHOORCOOR HRIHROCIOIHRROIRHHCOHICCRIHCCC;

    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO(String string, String string2) {
        super();
        this.RCIOHHORRICIRCRCCRROICCOHCOICC.add(string);
        if (string.startsWith("*.")) {
            this.RCIOHHORRICIRCRCCRROICCOHCOICC.add(string.substring(2));
        }
        if (string2 != null) {
            try {
                this.HRIHROCIOIHRROIRHHCOHICCRIHCCC = HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", string2);
            }
            catch (Exception exception) {
                this.HRIHROCIOIHRROIRHHCOHICCRIHCCC = null;
            }
        }
        if (this.HRIHROCIOIHRROIRHHCOHICCRIHCCC == null) {
            this.HRIHROCIOIHRROIRHHCOHICCRIHCCC = com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.HROOIHOORROOCCOICIRRHOCHOICIRH;
        }
    }

    @Generated
    public List<String> HRHOIHROOHRHCHIRIRHRCICIOOORHC() {
        return this.RCIOHHORRICIRCRCCRROICCOHCOICC;
    }

    @Nullable
    @Generated
    public HHHIHHHCCHIORIOORIHOICHOORCOOR getResource() {
        return this.HRIHROCIOIHRROIRHHCOHICCRIHCCC;
    }
}

