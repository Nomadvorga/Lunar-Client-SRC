/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;

import com.google.gson.annotations.SerializedName;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import java.time.LocalDate;
import lombok.Generated;

public class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
extends OOOIOHCCCRHHIIRHHIORRIOIRORICO {
    @SerializedName(value="date")
    private LocalDate ORIHIHRICHOOOICOHIRROCRHIOOORC = LocalDate.now();

    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC() {
        super();
    }

    @Generated
    public LocalDate IRHORICCCIRICCOIHOORIHOHIIHRRO() {
        return this.ORIHIHRICHOOOICOHIRROCRHIOOORC;
    }

    @Generated
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(LocalDate localDate) {
        this.ORIHIHRICHOOOICOHIRROCRHIOOORC = localDate;
    }
}

