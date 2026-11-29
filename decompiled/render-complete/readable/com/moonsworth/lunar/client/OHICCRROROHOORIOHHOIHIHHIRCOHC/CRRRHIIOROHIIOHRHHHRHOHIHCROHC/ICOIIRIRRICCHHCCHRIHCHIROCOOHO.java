/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.google.gson.JsonObject;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.util.function.Supplier;
import lombok.Generated;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class ICOIIRIRRICCHHCCHRIHCHIROCOOHO
implements com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.CRIHCRIRROOHHOHCCHOCIICHHIRRHR,
CRIHCRIRROOHHOHCCHOCIICHHIRRHR {
    @Nullable
    final private HHHIHHHCCHIORIOORIHOICHOORCOOR RORHOICICRIIHHCOHHCOHOHOCIOHHH;
    @Nullable
    final private HHHIHHHCCHIORIOORIHOICHOORCOOR HOIOCRHRHOHHOHHHICOIHRICHRHCHI;
    @NotNull
    final private @NotNull Supplier<@NotNull String> IHCORIRRHRIRICHHHRIOOOORIHIORO;
    private boolean CCOROROHIIIRHHIIORRHCRCRHIIIIH;
    private long lastModified;

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, float f, float f2, float f3, float f4, float f5, float f6, boolean bl) {
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, this.IHCORIRRHRIRICHHHRIOOOORIHIORO.get(), f, f2, f3, f4);
    }

    protected void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, String string, float f, float f2, float f3, float f4) {
        float f5 = OCCCRIOCCCOCOHHROCOICRIIHCICIC.HCICROIRIRHCCICIHROOIHRHHRCORO().bridge$getStringWidth(string);
        float f6 = f + f3 / 2.0f - f5 / 2.0f;
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.HCICROIRIRHCCICIHROOIHRHHRCORO().bridge$drawString(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, string, f6, f2 + f4 / 2.0f, -1, true);
    }

    @Override
    public void load(JsonObject jsonObject) {
        if (jsonObject.has("seen")) {
            this.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(jsonObject.get("seen").getAsBoolean());
        }
        if (jsonObject.has("lastModified")) {
            this.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(jsonObject.get("lastModified").getAsLong());
        }
    }

    @Override
    public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(JsonObject jsonObject) {
        if (this.OCIRHOROCOHIICRCORROCRRHIICICO()) {
            jsonObject.addProperty("seen", true);
        }
        if (this.getLastModified() != 0L) {
            jsonObject.addProperty("lastModified", this.getLastModified());
        }
    }

    @Override
    @Nullable
    @Generated
    public HHHIHHHCCHIORIOORIHOICHOORCOOR RROOHRRIHCICIORHRHCIRRRIIROICI() {
        return this.RORHOICICRIIHHCOHHCOHOHOCIOHHH;
    }

    @Override
    @Nullable
    @Generated
    public HHHIHHHCCHIORIOORIHOICHOORCOOR ROICHIRIIROOHOICCRHIRIHOCRRROC() {
        return this.HOIOCRHRHOHHOHHHICOIHRICHRHCHI;
    }

    @NotNull
    @Generated
    public @NotNull Supplier<@NotNull String> OHIOHIHCRICIROIHRHORIIRHIRCRII() {
        return this.IHCORIRRHRIRICHHHRIOOOORIHIORO;
    }

    @Override
    @Generated
    public boolean OCIRHOROCOHIICRCORROCRRHIICICO() {
        return this.CCOROROHIIIRHHIIORRHCRCRHIIIIH;
    }

    @Override
    @Generated
    public long getLastModified() {
        return this.lastModified;
    }

    @Generated
    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO(@Nullable HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR, @Nullable HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR2, @NotNull @NotNull Supplier<@NotNull String> supplier, boolean bl, long l) {
        super();
        if (supplier == null) {
            throw new NullPointerException("thumbnailSupplier is marked non-null but is null");
        }
        this.RORHOICICRIIHHCOHHCOHOHOCIOHHH = hHHIHHHCCHIORIOORIHOICHOORCOOR;
        this.HOIOCRHRHOHHOHHHICOIHRICHRHCHI = hHHIHHHCCHIORIOORIHOICHOORCOOR2;
        this.IHCORIRRHRIRICHHHRIOOOORIHIORO = supplier;
        this.CCOROROHIIIRHHIIORRHCRCRHIIIIH = bl;
        this.lastModified = l;
    }

    @Override
    @Generated
    public void RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(boolean bl) {
        this.CCOROROHIIIRHHIIORRHCRCRHIIIIH = bl;
    }

    @Override
    @Generated
    public void OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(long l) {
        this.lastModified = l;
    }
}

