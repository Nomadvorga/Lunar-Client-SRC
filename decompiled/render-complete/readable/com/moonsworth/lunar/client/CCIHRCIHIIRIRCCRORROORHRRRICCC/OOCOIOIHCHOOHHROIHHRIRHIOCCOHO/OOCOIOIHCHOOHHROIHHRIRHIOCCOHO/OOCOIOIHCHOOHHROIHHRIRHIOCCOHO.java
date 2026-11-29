/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 */
package com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import lombok.Generated;
import org.joml.Vector3f;
import org.joml.Vector3fc;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    final private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC COIRHHIHCHCIHHRIHOIIIRIOIOHHOO;
    final private int ICOCOORCORIRRCRHRCIICIIIOOCHCI;
    final private int ICHHHOOHRIOCOOOIOCHHICCRHHHIHH;
    final private Vector3f HIHRIHRHCOHRIIRHIOCIICOCHHHCHO;
    final private Vector3f COIOOHCCIICIHOHOHIRRCHHICCICIC;
    final private Vector3f ROHIIORCROIOHHOIIOIROOHCHHRCCI = new Vector3f(0.0f, 0.0f, 1.0f);
    private boolean locked = false;

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, Vector3f vector3f, int n, int n2) {
        super();
        this.COIRHHIHCHCIHHRIHOIIIRIOIOHHOO = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
        this.HIHRIHRHCOHRIIRHIOCIICOCHHHCHO = new Vector3f((Vector3fc)vector3f);
        this.COIOOHCCIICIHOHOHIRRCHHICCICIC = new Vector3f((Vector3fc)vector3f);
        this.ICOCOORCORIRRCRHRCIICIIIOOCHCI = n;
        this.ICHHHOOHRIOCOOOIOCHHICCRHHHIHH = n2;
    }

    public void HRIIORRRCCIIHRRIOHOHHIHROCIOHI(Vector3f vector3f) {
        if (!this.locked) {
            this.HIHRIHRHCOHRIIRHIOCIICOCHHHCHO.add((Vector3fc)vector3f);
        }
    }

    public void CHHHHCHIOOOCICOIIRCORCIHCRCOII(float f) {
        if (this.locked) {
            return;
        }
        Vector3f vector3f = new Vector3f((Vector3fc)this.HIHRIHRHCOHRIIRHIOCIICOCHHHCHO).sub((Vector3fc)this.COIOOHCCIICIHOHOHIRRCHHICCICIC).mul(f);
        Vector3f vector3f2 = new Vector3f((Vector3fc)this.HIHRIHRHCOHRIIRHIOCIICOCHHHCHO);
        this.HIHRIHRHCOHRIIRHIOCIICOCHHHCHO.add((Vector3fc)vector3f);
        this.COIOOHCCIICIHOHOHIRRCHHICCICIC.set((Vector3fc)vector3f2);
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2, boolean bl) {
        Vector3f vector3f = new Vector3f((Vector3fc)oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHHCIIHCOHRIOHCIICOHOOORIRCRRH()).sub((Vector3fc)this.HIHRIHRHCOHRIIRHIOCIICOCHHHCHO);
        Vector3f vector3f2 = new Vector3f((Vector3fc)oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2.OHHCIIHCOHRIOHCIICOHOOORIRCRRH()).sub((Vector3fc)this.HIHRIHRHCOHRIIRHIOCIICOCHHHCHO);
        Vector3f vector3f3 = vector3f2.cross((Vector3fc)vector3f);
        if (bl) {
            vector3f3.negate();
        }
        if (vector3f3.lengthSquared() < 1.0E-6f) {
            vector3f3.set(0.0f, 0.0f, 1.0f);
        }
        this.ROHIIORCROIOHHOIIOIROOHCHHRCCI.set((Vector3fc)vector3f3.normalize());
    }

    public void RCCCHCHRRCIIHRRRHOHHRCHHICRRRI(boolean bl) {
        if (this.locked) {
            return;
        }
        this.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(-0.29f, 0.29f, -1.8f, bl ? 0.11f : 1.8f, -0.3f, -0.016f);
        this.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(-0.35f, 0.35f, -1.5f, -0.5f, -0.15f, 0.15f);
    }

    private void CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(float f, float f2, float f3, float f4, float f5, float f6) {
        if (this.HIHRIHRHCOHRIIRHIOCIICOCHHHCHO.x >= f && this.HIHRIHRHCOHRIIRHIOCIICOCHHHCHO.x <= f2 && this.HIHRIHRHCOHRIIRHIOCIICOCHHHCHO.y >= f3 && this.HIHRIHRHCOHRIIRHIOCIICOCHHHCHO.y <= f4 && this.HIHRIHRHCOHRIIRHIOCIICOCHHHCHO.z >= f5 && this.HIHRIHRHCOHRIIRHIOCIICOCHHHCHO.z <= f6) {
            float f7 = this.HIHRIHRHCOHRIIRHIOCIICOCHHHCHO.x - f;
            float f8 = f2 - this.HIHRIHRHCOHRIIRHIOCIICOCHHHCHO.x;
            float f9 = this.HIHRIHRHCOHRIIRHIOCIICOCHHHCHO.y - f3;
            float f10 = f4 - this.HIHRIHRHCOHRIIRHIOCIICOCHHHCHO.y;
            float f11 = this.HIHRIHRHCOHRIIRHIOCIICOCHHHCHO.z - f5;
            float f12 = f6 - this.HIHRIHRHCOHRIIRHIOCIICOCHHHCHO.z;
            float f13 = f7;
            int n = 0;
            if (f8 < f13) {
                f13 = f8;
                n = 1;
            }
            if (f9 < f13) {
                f13 = f9;
                n = 2;
            }
            if (f10 < f13) {
                f13 = f10;
                n = 3;
            }
            if (f11 < f13) {
                f13 = f11;
                n = 4;
            }
            if (f12 < f13) {
                n = 5;
            }
            switch (n) {
                case 0: {
                    this.HIHRIHRHCOHRIIRHIOCIICOCHHHCHO.x = f;
                    break;
                }
                case 1: {
                    this.HIHRIHRHCOHRIIRHIOCIICOCHHHCHO.x = f2;
                    break;
                }
                case 2: {
                    this.HIHRIHRHCOHRIIRHIOCIICOCHHHCHO.y = f3;
                    break;
                }
                case 3: {
                    this.HIHRIHRHCOHRIIRHIOCIICOCHHHCHO.y = f4;
                    break;
                }
                case 4: {
                    this.HIHRIHRHCOHRIIRHIOCIICOCHHHCHO.z = f5;
                    break;
                }
                case 5: {
                    this.HIHRIHRHCOHRIIRHIOCIICOCHHHCHO.z = f6;
                }
            }
        }
    }

    public void lock() {
        this.locked = true;
    }

    @Generated
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OIOHRROCRIIIOOIIIOCRICCIHCRIOH() {
        return this.COIRHHIHCHCIHHRIHOIIIRIOIOHHOO;
    }

    @Generated
    public int getX() {
        return this.ICOCOORCORIRRCRHRCIICIIIOOCHCI;
    }

    @Generated
    public int getY() {
        return this.ICHHHOOHRIOCOOOIOCHHICCRHHHIHH;
    }

    @Generated
    public Vector3f OHHCIIHCOHRIOHCIICOHOOORIRCRRH() {
        return this.HIHRIHRHCOHRIIRHIOCIICOCHHHCHO;
    }

    @Generated
    public Vector3f HHIIICCICOHHIOROHORROOORHIHCCC() {
        return this.COIOOHCCIICIHOHOHIRRCHHICCICIC;
    }

    @Generated
    public Vector3f OCRIOHCHHRRRCCCROORRCOCHOCOCIH() {
        return this.ROHIIORCROIOHHOIIOIROOHCHHRCCI;
    }

    @Generated
    public boolean IOHICROCCIOCIHOOOOCRIIOOOCICRR() {
        return this.locked;
    }
}

