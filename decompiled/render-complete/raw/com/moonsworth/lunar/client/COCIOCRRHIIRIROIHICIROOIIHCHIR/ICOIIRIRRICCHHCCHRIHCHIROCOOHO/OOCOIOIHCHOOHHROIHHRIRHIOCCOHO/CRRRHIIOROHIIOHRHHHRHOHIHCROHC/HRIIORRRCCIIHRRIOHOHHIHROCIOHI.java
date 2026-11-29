/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.lunarclient.dfu.serialization.Codec;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRHHIHCRCCIORIOOIIHROOIIRHIOHH;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import com.moonsworth.lunar.client.util.RRRHHRIRCHOHIRORRCRCHIROOHCHRO;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import lombok.Generated;

public class HRIIORRRCCIIHRRIOHOHHIHROCIOHI
extends CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC<String> {
    private final File CCCOOCCHCCCROCRHOIIHOCOCHIOOOO = new File(OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getMcDataDir(), "resourcepacks");
    private final File OHIRIOIRCIOCCORROIOCIHICIOCCRC = new File(OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getMcDataDir(), "assets");

    public HRIIORRRCCIIHRRIOHOHHIHROCIOHI(@RRRHHRIRCHOHIRORRCRCHIROOHCHRO String string) {
        super(string, Codec.STRING, new ArrayList());
        this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.PACKS);
    }

    public List<File> RIICRCOHCHROCIHOORRCCOOCHHRIIO() {
        return ((List)this.get()).stream().map(string -> {
            File file = new File(this.OHIRIOIRCIOCCORROIOCIHICIOCCRC, (String)string);
            if (file.exists()) {
                return file;
            }
            return new File(this.CCCOOCCHCCCROCRHOIIHOCOCHIOOOO, (String)string);
        }).toList();
    }

    @Override
    public HRHHIHCRCCIORIOOIIHROOIIRHIOHH<?> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        return new OOOIOHCCCRHHIIRHHIORRIOIRORICO(this, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
    }

    @Override
    public void RROROORHOCIHOHRICIOICCHICCRORH(String string) {
        if (this.contains(string)) {
            this.remove(string);
        } else {
            this.HIHHHCIRHCOIOHOHIHROOICROROCCO(string);
        }
    }

    public boolean HIHHHCIRHCOIOHOHIHROOICROROCCO(String string) {
        try {
            ArrayList<String> arrayList = new ArrayList<String>((Collection)this.get());
            arrayList.add(0, string);
            if (this.OCCRRHIICCRHIRRRIRIOHRRCCRCHOI != null) {
                this.OCCRRHIICCRHIRRRIRIOHRRCCRCHOI.accept(string);
            }
            this.HRRIRIIHRHHHCHCRIHCRROCOOCOICI(arrayList);
            return true;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return false;
        }
    }

    protected String HCHOHCHICIOOHIROIIIOCROCRROOCI(String string) {
        String string2 = new File(string).getName();
        String string3 = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getBuiltInPackName(string2);
        if (string3 != null) {
            string2 = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().OIHIOICCCIHOCIHIHHIIOIHICIICCI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("rewind", string3, new Object[0]);
        }
        return string2;
    }

    @Generated
    public File ORIOIOHRHRRIRICRCIHHOCIICHRRIH() {
        return this.CCCOOCCHCCCROCRHOIIHOCOCHIOOOO;
    }

    @Generated
    public File HHROIRCOHROROHHOIOCRROCIHCICII() {
        return this.OHIRIOIRCIOCCORROIOCIHICIOCCRC;
    }

    @Override
    protected /* synthetic */ String CROHIIIHCIROOIIIRHORHOIIHOICHO(Object object) {
        return this.HCHOHCHICIOOHIROIIIOCROCRROOCI((String)object);
    }

    @Override
    public /* synthetic */ boolean add(Object object) {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO((String)object);
    }
}

