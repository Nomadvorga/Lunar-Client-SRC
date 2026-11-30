/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.HHHIHHHCCHIORIOORIHOICHOORCOOR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.List;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    @SerializedName(value="normal")
    @Expose
    private List<String> CICRHHORIOROCIRRHCORORROHICHRO = null;
    @SerializedName(value="high")
    @Expose
    private List<String> CHHIIHHCCHRRIHOHRICICHIOORIRHC = null;

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
        super();
    }

    public List<String> HHHRIRCCRRICIOCICIIRHOCCHOHOHI() {
        return this.CICRHHORIOROCIRRHCORORROHICHRO;
    }

    public void OROIHHRCRICIRHHHCOIHRRCIICIHOO(List<String> list) {
        this.CICRHHORIOROCIRRHCORORROHICHRO = list;
    }

    public List<String> ICCICIIIRICRORCHCRICHCRICCHICI() {
        return this.CHHIIHHCCHRRIHOHRICICHIOORIRHC;
    }

    public void HHOOHHCICIICOHRRCORRHIOOCORHII(List<String> list) {
        this.CHHIIHHCCHRRIHOHRICICHIOORIRHC = list;
    }
}

