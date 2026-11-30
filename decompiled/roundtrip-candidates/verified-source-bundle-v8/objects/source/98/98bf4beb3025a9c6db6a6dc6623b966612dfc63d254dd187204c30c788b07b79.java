/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3f
 */
package com.moonsworth.lunar.client.CRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.client.CRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import java.util.ArrayList;
import java.util.List;
import org.joml.Vector3f;
import software.bernie.geckolib3.core.processor.IBone;
import software.bernie.geckolib3.core.snapshot.BoneSnapshot;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
implements IBone {
    public List<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> HCHCCHOROHCHCHIROIIIICRRCRIHIO = new ArrayList<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>();
    public List<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> COIRRRRORCIHOOCIRCOCORIOCICHOI = new ArrayList<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO>();
    public String name;
    private BoneSnapshot OOHCRHHRRHORCRIOHORRIRHROCRCII;
    public Double ICOROHRIOCIORIOCROOICIRHIIHOII;
    public boolean IIIIRICOHRHCCOCRRCCHCRCRCIOROH;
    private final Vector3f ICIIORHCRCCHHIHCORIOHRIHROIRIC = new Vector3f(1.0f, 1.0f, 1.0f);
    private final Vector3f CIOIRHOCOCCRRCORHHIOROOCIOOCCI = new Vector3f();
    private final Vector3f OCIHRCHCICIOIOICCHRRCIIIRRIICC = new Vector3f();
    private final Vector3f HIORRCICORROICHROOCIHCIOICCIRO = new Vector3f();
    public String HRHRRROOCCICOHCROIOORHROOHHRHC;
    public String HIHRIHHOHORRCOIRHRROIHCRIIIORC;
    public String OHCRHCHCCCCHOORHHICOCCHOHCORHH;
    public String ICRCOHIIIHIOIIOHCHRCRHOICIHCHI;
    public String CRHHHIHIRRHCHHHIIIRHRIICIRRROO;
    public String CCIICRHRCOIICHHHIIIOOOCCHOHCOC;
    public String HIROIHOHRHHIIRICHOIICRCIOOHHHR;
    public String RHIORHHOCCIHHOORORIHIICHOIIHRR;
    public String HCOHOHOICCIIRCRRIRHROHCIRIHCRC;

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super();
    }

    @Override
    public void setModelRendererName(String string) {
        this.name = string;
        this.HRHRRROOCCICOHCROIOORHROOHHRHC = "bone_" + this.name + "_pos_x";
        this.HIHRIHHOHORRCOIRHRROIHCRIIIORC = "bone_" + this.name + "_pos_y";
        this.OHCRHCHCCCCHOORHHICOCCHOHCORHH = "bone_" + this.name + "_pos_z";
        this.ICRCOHIIIHIOIIOHCHRCRHOICIHCHI = "bone_" + this.name + "_rot_x";
        this.CRHHHIHIRRHCHHHIIIRHRIICIRRROO = "bone_" + this.name + "_rot_y";
        this.CCIICRHRCOIICHHHIIIOOOCCHOHCOC = "bone_" + this.name + "_rot_z";
        this.HIROIHOHRHHIIRICHOIICRCIOOHHHR = "bone_" + this.name + "_scale_x";
        this.RHIORHHOCCIHHOORORIHIICHOIIHRR = "bone_" + this.name + "_scale_y";
        this.HCOHOHOICCIIRCRRIRHROHCIRIHCRC = "bone_" + this.name + "_scale_z";
    }

    @Override
    public void saveInitialSnapshot() {
        if (this.OOHCRHHRRHORCRIOHORRIRHROCRCII == null) {
            this.OOHCRHHRRHORCRIOHORRIRHROCRCII = new BoneSnapshot(this, true);
        }
    }

    @Override
    public BoneSnapshot getInitialSnapshot() {
        return this.OOHCRHHRRHORCRIOHORRIRHROCRCII;
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public float getRotationX() {
        return this.HIORRCICORROICHROOCIHCIOICCIRO.x();
    }

    @Override
    public float getRotationY() {
        return this.HIORRCICORROICHROOCIHCIOICCIRO.y();
    }

    @Override
    public float getRotationZ() {
        return this.HIORRCICORROICHROOCIHCIOICCIRO.z();
    }

    @Override
    public float getPositionX() {
        return this.CIOIRHOCOCCRRCORHHIOROOCIOOCCI.x();
    }

    @Override
    public float getPositionY() {
        return this.CIOIRHOCOCCRRCORHHIOROOCIOOCCI.y();
    }

    @Override
    public float getPositionZ() {
        return this.CIOIRHOCOCCRRCORHHIOROOCIOOCCI.z();
    }

    @Override
    public float getScaleX() {
        return this.ICIIORHCRCCHHIHCORIOHRIHROIRIC.x();
    }

    @Override
    public float getScaleY() {
        return this.ICIIORHCRCCHHIHCORIOHRIHROIRIC.y();
    }

    @Override
    public float getScaleZ() {
        return this.ICIIORHCRCCHHIHCORIOHRIHROIRIC.z();
    }

    @Override
    public void setRotationX(float f) {
        this.HIORRCICORROICHROOCIHCIOICCIRO.x = f;
    }

    @Override
    public void setRotationY(float f) {
        this.HIORRCICORROICHROOCIHCIOICCIRO.y = f;
    }

    @Override
    public void setRotationZ(float f) {
        this.HIORRCICORROICHROOCIHCIOICCIRO.z = f;
    }

    @Override
    public void setPositionX(float f) {
        this.CIOIRHOCOCCRRCORHHIOROOCIOOCCI.x = f;
    }

    @Override
    public void setPositionY(float f) {
        this.CIOIRHOCOCCRRCORHHIOROOCIOOCCI.y = f;
    }

    @Override
    public void setPositionZ(float f) {
        this.CIOIRHOCOCCRRCORHHIOROOCIOOCCI.z = f;
    }

    @Override
    public void setScaleX(float f) {
        this.ICIIORHCRCCHHIHCORIOHRIHROIRIC.x = f;
    }

    @Override
    public void setScaleY(float f) {
        this.ICIIORHCRCCHHIHCORIOHRIHROIRIC.y = f;
    }

    @Override
    public void setScaleZ(float f) {
        this.ICIIORHCRCCHHIHCORIOHRIHROIRIC.z = f;
    }

    @Override
    public boolean isHidden() {
        return this.IIIIRICOHRHCCOCRRCCHCRCRCIOROH;
    }

    @Override
    public void setHidden(boolean bl) {
        this.IIIIRICOHRHCCOCRRCCHCRCRCIOROH = bl;
    }

    @Override
    public void setPivotX(float f) {
        this.OCIHRCHCICIOIOICCHRRCIIIRRIICC.x = f;
    }

    @Override
    public void setPivotY(float f) {
        this.OCIHRCHCICIOIOICCHRRCIIIRRIICC.y = f;
    }

    @Override
    public void setPivotZ(float f) {
        this.OCIHRCHCICIOIOICCHRRCIIIRRIICC.z = f;
    }

    @Override
    public float getPivotX() {
        return this.OCIHRCHCICIOIOICCHRRCIIIRRIICC.x;
    }

    @Override
    public float getPivotY() {
        return this.OCIHRCHCICIOIOICCHRRCIIIRRIICC.y;
    }

    @Override
    public float getPivotZ() {
        return this.OCIHRCHCICIOIOICCHRRCIIIRRIICC.z;
    }
}

