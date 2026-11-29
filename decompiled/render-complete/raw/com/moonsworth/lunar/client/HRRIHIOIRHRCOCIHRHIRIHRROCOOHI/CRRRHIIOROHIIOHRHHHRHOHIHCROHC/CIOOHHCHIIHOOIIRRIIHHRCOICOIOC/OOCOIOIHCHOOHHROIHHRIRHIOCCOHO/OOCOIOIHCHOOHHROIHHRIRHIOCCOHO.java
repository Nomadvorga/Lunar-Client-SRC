/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.client.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import java.util.concurrent.ThreadLocalRandom;
import javax.vecmath.Matrix3f;
import javax.vecmath.SingularMatrixException;
import javax.vecmath.Tuple3f;
import javax.vecmath.Vector3d;
import javax.vecmath.Vector3f;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    public float HIHOHOCOIHHOICIHHCRIOIIORICIRC = ThreadLocalRandom.current().nextFloat();
    public float HRHOCORCCRRIOHHIHOORCRCCHCHHRH = ThreadLocalRandom.current().nextFloat();
    public float HRROHHHOHIIOOCOHCOOHOCHCHRHCHH = ThreadLocalRandom.current().nextFloat();
    public float CRRHHHCHOCRCRROOHRROCHCCHHIIHI = ThreadLocalRandom.current().nextFloat();
    public int CRIORHCCRRCCOOIRICOIHHRRRRHHRH;
    public int lifetime;
    public boolean RHRRORORCRICCRHROICICHOIRHOOCO;
    public boolean OICOHRCIORCORICCRRCCRORIHRHRCR;
    public boolean CROHCOOIOOOIICOORCROHIRCRIOICH;
    public boolean RCIHHHRIRRCRHIRRHRIRHIHIRCOICC;
    public boolean OOOICCRIIIOHIIHOCHOHCRHIHCHOOR;
    public boolean OHCHORRICCOCOCORRCOHOCIHHOIOOC;
    public boolean HHRRRRRCRIIOIHRCICHCCHRHCOOHIO;
    public boolean ICCIOHIIIRRIRROCCHCHHHIICIHRHO;
    public float IHOHOHIOHHOIOCHIHCOORHOIIIICRR;
    public float HICRHCOCCRHCROCCICOHHIOOOOOCIH;
    public boolean HORIHRIOORHROHHORHIROOOIIHOHCC;
    public boolean CCHCRIIORIIRIIOCIRIRICIIRCICRR;
    public boolean IHOCCRHHOCIHRHRRCCCCCIRCOORRCH;
    public boolean COCOCIOHOIRHOOCRROOOROIOCRHIRR;
    public float rotation;
    public float OCROCCHOOIOROOHRRHOOCIIOCOCIRR;
    public float HIOCROCOROORHIIIOROORCIIROICHC;
    public float HHHCCCRIIRHIIHHOIIIORRHIORHCRI;
    public float CIIHHCHHRHIIORCCIORORHIHRRIIHR;
    public float HCRCICCRRICOCRIHOCCORCOHICRHHR;
    public Vector3d CIRRIORIRRIRHORIHCHCRHIRHIRHRC = new Vector3d();
    public Vector3d RIHHOIIHOCICRIRHORCHIOROHIRIIH = new Vector3d();
    public Vector3d CICOCHHIOIOCCOIIRRCCICHRRIHRHR = new Vector3d();
    public Matrix3f RCHHRCHIOOCCIHHOIRHHIRHHHCOCHO = new Matrix3f();
    private boolean HCIOOCIIRRIOROCHROCHHOIHIOCIRH;
    public Vector3f RIHRCCOHIOHCIOCRHRICCHRIROCRIO = new Vector3f();
    public Vector3f IOIHRIRCIRCCCOOOIRHOCOIOIRRRRC = new Vector3f();
    public Vector3f IHIOOOCICOCRIICHOROOOOIIHRRHIO = new Vector3f(1.0f, 1.0f, 1.0f);
    public float RICIIOIROHOIOIRIIIORRIOIOIOCHC = 0.0f;
    public float IHOIRHORCCRHHHOCCHOCIHHCCIHOOC = 0.0f;
    public float RRIOIIOHCHIIRCHIIHOORCOCHHCHHO = 1.0f;
    public float IIHCIIRRHOOIHIROOCHOHROHIOCRIH = 1.0f;
    public float ROCIRHRCCIRCOIIIHOOOICCCRCCIHI = 1.0f;
    public float OHHICHHOHHROCCHHCOROORCOHIRIOI = 1.0f;
    private final Vector3d RIIORCOIHRHHCOOIICIHCRHRCOIHIH = new Vector3d();

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
        super();
        ThreadLocalRandom threadLocalRandom = ThreadLocalRandom.current();
        this.RIHRCCOHIOHCIOCRHRICCHRIROCRIO.set(threadLocalRandom.nextFloat() - 0.5f, threadLocalRandom.nextFloat() - 0.5f, threadLocalRandom.nextFloat() - 0.5f);
        this.RIHRCCOHIOHCIOCRHRICCHRIROCRIO.normalize();
        this.RCHHRCHIOOCCIHHOIRHHIRHHHCOCHO.setIdentity();
    }

    public double RHOCOOHORRIHICOCICCCCIROOOOCOR(float f) {
        return (double)((float)this.CRIORHCCRRCCOOIRICOIHHRRRRHHRH + f) / 20.0;
    }

    public Vector3d CRRRHIIOROHIIOHRHHHRHOHIHCROHC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, this.CIRRIORIRRIRHORIHCHCRHIRHIRHRC);
    }

    public Vector3d CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, Vector3d vector3d) {
        double d = vector3d.x;
        double d2 = vector3d.y;
        double d3 = vector3d.z;
        if (this.OICOHRCIORCORICCRRCCRORIHRHRCR && this.CROHCOOIOOOIICOORCROHIRCRIOICH) {
            Vector3f vector3f = new Vector3f((float)d, (float)d2, (float)d3);
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HHIHHRRRIICOCCRICRCRHOCICRORCO.transform(vector3f);
            d = vector3f.x;
            d2 = vector3f.y;
            d3 = vector3f.z;
            d += cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OCHCCIOOOROCOIOIOCCRCIHCOORHCR.x;
            d2 += cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OCHCCIOOOROCOIOIOCCRCIHCOORHCR.y;
            d3 += cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OCHCCIOOOROCOIOIOCCRCIHCOORHCR.z;
        }
        this.RIIORCOIHRHHCOOIICIHCRHRCOIHIH.set(d, d2, d3);
        return this.RIIORCOIHRHHCOOIICIHCRHRCOIHIH;
    }

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        this.HIOCROCOROORHIIIOROORCIIROICHC = this.rotation;
        this.CICOCHHIOIOCCOIIRRCCICHRRIHRHR.set(this.CIRRIORIRRIRHORIHCHCRHIRHIRHRC);
        this.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        if (!this.CCHCRIIORIIRIIOCIRIRICIIRCICRR) {
            Cloneable cloneable;
            Cloneable cloneable2;
            if (this.ICCIOHIIIRRIRROCCHCHHHIICIHRHO && Math.round(this.RIHRCCOHIOHCIOCRHRICCHRIROCRIO.x * 10000.0f) == 0 && Math.round(this.RIHRCCOHIOHCIOCRHRICCHRIROCRIO.y * 10000.0f) == 0 && Math.round(this.RIHRCCOHIOHCIOCRHRICCHRIROCRIO.z * 10000.0f) == 0) {
                this.IHOIRHORCCRHHHOCCHOCIHHCCIHOOC = 0.0f;
                this.RIHRCCOHIOHCIOCRHRICCHRIROCRIO.scale(0.0f);
            }
            float f = this.CIIHHCHHRHIIORCCIORORHIHRRIIHR / 20.0f - this.HCRCICCRRICOCRIHOCCORCOHICRHHR * this.HHHCCCRIIRHIIHHOIIIORRHIORHCRI;
            this.HHHCCCRIIRHIIHHOIIIORRHIORHCRI += f / 20.0f;
            this.rotation = this.OCROCCHOOIOROOHRRHOOCIIOCOCIRR + this.HHHCCCRIIRHIIHHOIIIORRHIORHCRI * (float)this.CRIORHCCRRCCOOIRICOIHHRRRRHHRH;
            if (this.CRIORHCCRRCCOOIRICOIHHRRRRHHRH == 0) {
                if (this.RCIHHHRIRRCRHIRRHRIRHIHIRCOICC) {
                    cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HHIHHRRRIICOCCRICRCRHOCICRORCO.transform(this.RIHRCCOHIOHCIOCRHRICCHRIROCRIO);
                }
                if (this.IHOHOHIOHHOIOCHIHCOORHOIIIICRR != 0.0f) {
                    cloneable2 = new Vector3f(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OCHCCIOOOROCOIOIOCCRCIHCOORHCR);
                    ((Vector3f)cloneable2).x = (float)((double)((Vector3f)cloneable2).x - cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ORHICCRRHICRHCCHICCIRIOOCRHCIC.x);
                    ((Vector3f)cloneable2).y = (float)((double)((Vector3f)cloneable2).y - cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ORHICCRRHICRHCCHICCIRIOOCRHCIC.y);
                    ((Vector3f)cloneable2).z = (float)((double)((Vector3f)cloneable2).z - cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ORHICCRRHICRHCCHICCIRIOOCRHCIC.z);
                    this.RIHRCCOHIOHCIOCRHRICCHRIROCRIO.x += ((Vector3f)cloneable2).x * this.IHOHOHIOHHOIOCHIHCOORHOIIIICRR;
                    this.RIHRCCOHIOHCIOCRHRICCHRIROCRIO.y += ((Vector3f)cloneable2).y * this.IHOHOHIOHHOIOCHIHCOORHOIIIICRR;
                    this.RIHRCCOHIOHCIOCRHRICCHRIROCRIO.z += ((Vector3f)cloneable2).z * this.IHOHOHIOHHOIOCHIHCOORHOIIIICRR;
                }
                if (this.HICRHCOCCRHCROCCICOHHIOOOOOCIH != 0.0f) {
                    cloneable2 = new Matrix3f(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HHIHHRRRIICOCCRICRCRHOCICRORCO);
                    cloneable = new Matrix3f();
                    cloneable.setIdentity();
                    try {
                        Matrix3f matrix3f = new Matrix3f(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IOHHIRIHRROROHIHRCIICICCOIRIOH);
                        matrix3f.invert();
                        ((Matrix3f)cloneable2).mul(matrix3f);
                        Vector3f vector3f = com.moonsworth.lunar.client.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((Matrix3f)cloneable2);
                        Vector3f vector3f2 = new Vector3f(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ROIIIOOCRRRORCCRRCRIOOIOCOOCHR);
                        vector3f2.x = (float)((double)vector3f2.x + (this.CIRRIORIRRIRHORIHCHCRHIRHIRHRC.x - cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OCHCCIOOOROCOIOIOCCRCIHCOORHCR.x));
                        vector3f2.y = (float)((double)vector3f2.y + (this.CIRRIORIRRIRHORIHCHCRHIRHIRHRC.y - cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OCHCCIOOOROCOIOIOCCRCIHCOORHCR.y));
                        vector3f2.z = (float)((double)vector3f2.z + (this.CIRRIORIRRIRHORIHCHCRHIRHIRHRC.z - cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OCHCCIOOOROCOIOIOCCRCIHCOORHCR.z));
                        Vector3f vector3f3 = new Vector3f();
                        vector3f3.cross(vector3f, vector3f2);
                        this.RIHRCCOHIOHCIOCRHRICCHRIROCRIO.x += vector3f3.x * this.HICRHCOCCRHCROCCICOHHIOOOOOCIH;
                        this.RIHRCCOHIOHCIOCRHRICCHRIROCRIO.y += vector3f3.y * this.HICRHCOCCRHCROCCICOHHIOOOOOCIH;
                        this.RIHRCCOHIOHCIOCRHRICCHRIROCRIO.z += vector3f3.z * this.HICRHCOCCRHCROCCICOHHIOOOOOCIH;
                    }
                    catch (SingularMatrixException singularMatrixException) {
                        // empty catch block
                    }
                }
            }
            if (this.HHRRRRRCRIIOIHRCICHCCHRHCOOHIO) {
                cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HHIHHRRRIICOCCRICRCRHOCICRORCO.transform(this.IOIHRIRCIRCCCOOOIRHOCOIOIRRRRC);
            }
            cloneable2 = new Vector3f(this.RIHRCCOHIOHCIOCRHRICCHRIROCRIO);
            ((Tuple3f)cloneable2).scale(-(this.RICIIOIROHOIOIRIIIORRIOIOIOCHC + this.IHOIRHORCCRHHHOCCHOCIHHCCIHOOC));
            if (this.HORIHRIOORHROHHORHIROOOIIHOHCC) {
                this.IOIHRIRCIRCCCOOOIRHOCOIOIRRRRC.y = (float)((double)this.IOIHRIRCIRCCCOOOIRHOCOIOIRRRRC.y - 9.81);
            }
            this.IOIHRIRCIRCCCOOOIRHOCOIOIRRRRC.add((Tuple3f)cloneable2);
            this.IOIHRIRCIRCCCOOOIRHOCOIOIRRRRC.scale(0.05f);
            this.RIHRCCOHIOHCIOCRHRICCHRIROCRIO.add(this.IOIHRIRCIRCCCOOOIRHOCOIOIRRRRC);
            cloneable = new Vector3f(this.RIHRCCOHIOHCIOCRHRICCHRIROCRIO);
            ((Vector3f)cloneable).x *= this.IHIOOOCICOCRIICHOROOOOIIHRRHIO.x;
            ((Vector3f)cloneable).y *= this.IHIOOOCICOCRIICHOROOOOIIHRRHIO.y;
            ((Vector3f)cloneable).z *= this.IHIOOOCICOCRIICHOROOOOIIHRRHIO.z;
            if (this.OICOHRCIORCORICCRRCCRORIHRHRCR || this.CROHCOOIOOOIICOORCROHIRCRIOICH) {
                this.RCHHRCHIOOCCIHHOIRHHIRHHHCOCHO.transform((Tuple3f)cloneable);
            }
            this.CIRRIORIRRIRHORIHCHCRHIRHIRHRC.x += (double)(((Vector3f)cloneable).x / 20.0f);
            this.CIRRIORIRRIRHORIHCHCRHIRHIRHRC.y += (double)(((Vector3f)cloneable).y / 20.0f);
            this.CIRRIORIRRIRHORIHCHCRHIRHIRHRC.z += (double)(((Vector3f)cloneable).z / 20.0f);
        }
        if (this.lifetime >= 0 && this.CRIORHCCRRCCOOIRICOIHHRRRRHHRH >= this.lifetime) {
            this.RHRRORORCRICCRHROICICHOIRHOOCO = true;
        }
        ++this.CRIORHCCRRCCOOIRICOIHHRRRRHHRH;
    }

    public void CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        if (this.OICOHRCIORCORICCRRCCRORIHRHRCR) {
            if (this.CROHCOOIOOOIICOORCROHIRCRIOICH) {
                this.RCHHRCHIOOCCIHHOIRHHIRHHHCOCHO.setIdentity();
            } else if (!this.HCIOOCIIRRIOROCHROCHHOIHIOCIRH) {
                this.RCHHRCHIOOCCIHHOIRHHIRHHHCOCHO.set(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HHIHHRRRIICOCCRICRCRHOCICRORCO);
                this.HCIOOCIIRRIOROCHROCHHOIHIOCIRH = true;
            }
        } else if (this.CROHCOOIOOOIICOORCROHIRCRIOICH) {
            this.RCHHRCHIOOCCIHHOIRHHIRHHHCOCHO.set(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HHIHHRRRIICOCCRICRCRHOCICRORCO);
        }
    }
}

