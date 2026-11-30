/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.util;

import lombok.Generated;
import toxi.math.MathUtils;

public class HIHIOORROORIICRIHCRIIHRRHIRHOR {
    private static final float CHICCICOCOIHOICOHOOCCOIOIIOOHI = 1.5707964f;
    public static final HIHIOORROORIICRIHCRIIHRRHIRHOR ICIORROOHOHHICIHHHOIRCROIIROCC = new HIHIOORROORIICRIHCRIIHRRHIRHOR();
    public static final HIHIOORROORIICRIHCRIIHRRHIRHOR OIOHHCHHROIHRRHIHCIIIHHICCRHRC = new HIHIOORROORIICRIHCRIIHRRHIRHOR(){

        @Override
        public float CIOCIOHIRRRHHHIHCOHRCOIHHCOHHC(float f) {
            return f < 1.0f ? 0.0f : 1.0f;
        }

        @Override
        public double OICHOCHRCHHIOORCOHIOROOROHOIOO(double d) {
            return d < 1.0 ? 0.0 : 1.0;
        }

        @Override
        protected double IROOHRCCORCHIOCIOOHRRCCRIORCOH() {
            return 0.0;
        }
    };
    public static final HIHIOORROORIICRIHCRIIHRRHIRHOR RHCOOCRCICRCHCRIRCOCCRROOOOHCR = new HIHIOORROORIICRIHCRIIHRRHIRHOR(){

        @Override
        public float CIOCIOHIRRRHHHIHCOHRCOIHHCOHHC(float f) {
            return f > 0.0f ? 1.0f : 0.0f;
        }

        @Override
        public double OICHOCHRCHHIOORCOHIOROOROHOIOO(double d) {
            return d > 0.0 ? 1.0 : 0.0;
        }

        @Override
        protected double IROOHRCCORCHIOCIOOHRRCCRIORCOH() {
            return 1.0;
        }
    };
    public static final HIHIOORROORIICRIHCRIIHRRHIRHOR IIHIIIRIHHRIOCCOROROCOOOHOOOCH = new HIHIOORROORIICRIHCRIIHRRHIRHOR(){

        @Override
        public float CIOCIOHIRRRHHHIHCOHRCOIHHCOHHC(float f) {
            return f > 0.5f ? 1.0f : 0.0f;
        }

        @Override
        public double OICHOCHRCHHIOORCOHIOROOROHOIOO(double d) {
            return d > 0.5 ? 1.0 : 0.0;
        }
    };
    public static final HIHIOORROORIICRIHCRIIHRRHIRHOR RIRHCCIIOCHRROCORORIOHRROROROO = new HIHIOORROORIICRIHCRIIHRRHIRHOR(){

        @Override
        public float CIOCIOHIRRRHHHIHCOHRCOIHHCOHHC(float f) {
            return f * f * (3.0f - 2.0f * f);
        }

        @Override
        public double OICHOCHRCHHIOORCOHIOROOROHOIOO(double d) {
            return d * d * (3.0 - 2.0 * d);
        }
    };
    public static final HIHIOORROORIICRIHCRIIHRRHIRHOR OOCRCCHIICOORRCCHCRCHOIRIRROOO = new HIHIOORROORIICRIHCRIIHRRHIRHOR(){

        @Override
        public float CIOCIOHIRRRHHHIHCOHRCOIHHCOHHC(float f) {
            f = f * f * (3.0f - 2.0f * f);
            return f * f * (3.0f - 2.0f * f);
        }

        @Override
        public double OICHOCHRCHHIOORCOHIOROOROHOIOO(double d) {
            d = d * d * (3.0 - 2.0 * d);
            return d * d * (3.0 - 2.0 * d);
        }
    };
    public static final HIHIOORROORIICRIHCRIIHRRHIRHOR HOROHHIICORIHIOICOOCOOHICIICOH = new HIHIOORROORIICRIHCRIIHRRHIRHOR(){

        @Override
        public float CIOCIOHIRRRHHHIHCOHRCOIHHCOHHC(float f) {
            return f * f * f * (f * (f * 6.0f - 15.0f) + 10.0f);
        }

        @Override
        public double OICHOCHRCHHIOORCOHIOROOROHOIOO(double d) {
            return d * d * d * (d * (d * 6.0 - 15.0) + 10.0);
        }
    };
    public static final HIHIOORROORIICRIHCRIIHRRHIRHOR IORHCIOIROIRIIIHRCOOORRRIOOORH = new HIHIOORROORIICRIHCRIIHRRHIRHOR(){

        @Override
        public float CIOCIOHIRRRHHHIHCOHRCOIHHCOHHC(float f) {
            return f * f;
        }

        @Override
        public double OICHOCHRCHHIOORCOHIOROOROHOIOO(double d) {
            return d * d;
        }

        @Override
        protected double IROOHRCCORCHIOCIOOHRRCCRIORCOH() {
            return 0.3333333333333333;
        }
    };
    public static final HIHIOORROORIICRIHCRIIHRRHIRHOR ICRIHORRCRRIROHCIROIOICRHRRIRI = new HIHIOORROORIICRIHCRIIHRRHIRHOR(){

        @Override
        protected float CIOCIOHIRRRHHHIHCOHRCOIHHCOHHC(float f) {
            return 1.0f - (1.0f - f) * (1.0f - f);
        }

        @Override
        protected double OICHOCHRCHHIOORCOHIOROOROHOIOO(double d) {
            return 1.0 - (1.0 - d) * (1.0 - d);
        }

        @Override
        protected double IROOHRCCORCHIOCIOOHRRCCRIORCOH() {
            return 0.6666666666666666;
        }
    };
    public static final HIHIOORROORIICRIHCRIIHRRHIRHOR RRHIHRRHCOCROHCOOIIOOICHOIHCRR = new HIHIOORROORIICRIHCRIIHRRHIRHOR(){

        @Override
        protected float CIOCIOHIRRRHHHIHCOHRCOIHHCOHHC(float f) {
            return (double)f < 0.5 ? 2.0f * f * f : (float)(1.0 - Math.pow(-2.0f * f + 2.0f, 2.0) / 2.0);
        }

        @Override
        protected double OICHOCHRCHHIOORCOHIOROOROHOIOO(double d) {
            return d < 0.5 ? 2.0 * d * d : 1.0 - Math.pow(-2.0 * d + 2.0, 2.0) / 2.0;
        }
    };
    public static final HIHIOORROORIICRIHCRIIHRRHIRHOR OHCOOCIOHRHCCRRCRCHHOOHRCIHRRI = new HIHIOORROORIICRIHCRIIHRRHIRHOR(){

        @Override
        public float CIOCIOHIRRRHHHIHCOHRCOIHHCOHHC(float f) {
            return f * f * f;
        }

        @Override
        public double OICHOCHRCHHIOORCOHIOROOROHOIOO(double d) {
            return d * d * d;
        }

        @Override
        protected double IROOHRCCORCHIOCIOOHRRCCRIORCOH() {
            return 0.25;
        }
    };
    public static final HIHIOORROORIICRIHCRIIHRRHIRHOR CCOIHCHRCROORIOIORRCICCCIRCICH = new HIHIOORROORIICRIHCRIIHRRHIRHOR(){

        @Override
        public float CIOCIOHIRRRHHHIHCOHRCOIHHCOHHC(float f) {
            f -= 1.0f;
            return f * f * f + 1.0f;
        }

        @Override
        public double OICHOCHRCHHIOORCOHIOROOROHOIOO(double d) {
            d -= 1.0;
            return d * d * d + 1.0;
        }

        @Override
        protected double IROOHRCCORCHIOCIOOHRRCCRIORCOH() {
            return 0.75;
        }
    };
    public static final HIHIOORROORIICRIHCRIIHRRHIRHOR RIIHIHOIOIRIIOCIRIHRROHRRCIHIC = new HIHIOORROORIICRIHCRIIHRRHIRHOR(){

        @Override
        protected float CIOCIOHIRRRHHHIHCOHRCOIHHCOHHC(float f) {
            return (double)f < 0.5 ? 4.0f * f * f * f : (float)(1.0 - Math.pow(-2.0f * f + 2.0f, 3.0) / 2.0);
        }

        @Override
        protected double OICHOCHRCHHIOORCOHIOROOROHOIOO(double d) {
            return d < 0.5 ? 4.0 * d * d * d : 1.0 - Math.pow(-2.0 * d + 2.0, 3.0) / 2.0;
        }
    };
    public static final HIHIOORROORIICRIHCRIIHRRHIRHOR IORRHICRHICCRRHIOHHHOOROHRHIRI = new HIHIOORROORIICRIHCRIIHRRHIRHOR(){

        @Override
        public float CIOCIOHIRRRHHHIHCOHRCOIHHCOHHC(float f) {
            return (float)(1.0 - Math.cos(f * 1.5707964f));
        }

        @Override
        public double OICHOCHRCHHIOORCOHIOROOROHOIOO(double d) {
            return 1.0 - Math.cos(d * 1.5707963705062866);
        }

        @Override
        protected double IROOHRCCORCHIOCIOOHRRCCRIORCOH() {
            return 0.3633802276324186;
        }
    };
    public static final HIHIOORROORIICRIHCRIIHRRHIRHOR IHCIOICOOOCIOCOCIIOIHRIICHRRRR = new HIHIOORROORIICRIHCRIIHRRHIRHOR(){

        @Override
        public float CIOCIOHIRRRHHHIHCOHRCOIHHCOHHC(float f) {
            return (float)Math.sin(f * 1.5707964f);
        }

        @Override
        public double OICHOCHRCHHIOORCOHIOROOROHOIOO(double d) {
            return Math.sin(d * 1.5707963705062866);
        }

        @Override
        protected double IROOHRCCORCHIOCIOOHRRCCRIORCOH() {
            return 0.6366197723675814;
        }
    };
    public static final HIHIOORROORIICRIHCRIIHRRHIRHOR CCORCIRRCCIOOCRHOCIHHICOCICCRC = new HIHIOORROORIICRIHCRIIHRRHIRHOR(){

        @Override
        public float CIOCIOHIRRRHHHIHCOHRCOIHHCOHHC(float f) {
            return (float)((1.0 - Math.cos((double)f * Math.PI)) * 0.5);
        }

        @Override
        public double OICHOCHRCHHIOORCOHIOROOROHOIOO(double d) {
            return (1.0 - Math.cos(d * Math.PI)) * 0.5;
        }
    };
    public static final HIHIOORROORIICRIHCRIIHRRHIRHOR OOOOCRRHIRRRCOHCROCRORIRORHCHH = new HIHIOORROORIICRIHCRIIHRRHIRHOR(){

        @Override
        public float CIOCIOHIRRRHHHIHCOHRCOIHHCOHHC(float f) {
            return f == 0.0f ? 0.0f : (float)Math.pow(2.0, 10.0f * f - 10.0f);
        }

        @Override
        public double OICHOCHRCHHIOORCOHIOROOROHOIOO(double d) {
            return d == 0.0 ? 0.0 : Math.pow(2.0, 10.0 * d - 10.0);
        }

        @Override
        protected double IROOHRCCORCHIOCIOOHRRCCRIORCOH() {
            return (1.0 - Math.pow(2.0, -10.0)) / (10.0 * Math.log(2.0));
        }
    };
    public static final HIHIOORROORIICRIHCRIIHRRHIRHOR OOIHRCCIHIOCOHORHHRHHOCICHHCRR = new HIHIOORROORIICRIHCRIIHRRHIRHOR(){

        @Override
        public float CIOCIOHIRRRHHHIHCOHRCOIHHCOHHC(float f) {
            return f == 1.0f ? 1.0f : (float)(1.0 - Math.pow(2.0, -10.0f * f));
        }

        @Override
        public double OICHOCHRCHHIOORCOHIOROOROHOIOO(double d) {
            return d == 1.0 ? 1.0 : 1.0 - Math.pow(2.0, -10.0 * d);
        }

        @Override
        protected double IROOHRCCORCHIOCIOOHRRCCRIORCOH() {
            return 1.0 - (1.0 - Math.pow(2.0, -10.0)) / (10.0 * Math.log(2.0));
        }
    };
    public static final HIHIOORROORIICRIHCRIIHRRHIRHOR RHOHOHIHCIOOORIRIRRORHHRCHRORC = new HIHIOORROORIICRIHCRIIHRRHIRHOR(){

        @Override
        protected float CIOCIOHIRRRHHHIHCOHRCOIHHCOHHC(float f) {
            if (f == 0.0f) {
                return 0.0f;
            }
            if (f == 1.0f) {
                return 1.0f;
            }
            if (f < 0.5f) {
                return (float)(Math.pow(2.0, 20.0f * f - 10.0f) / 2.0);
            }
            return (float)((2.0 - Math.pow(2.0, -20.0f * f + 10.0f)) / 2.0);
        }

        @Override
        protected double OICHOCHRCHHIOORCOHIOROOROHOIOO(double d) {
            if (d == 0.0) {
                return 0.0;
            }
            if (d == 1.0) {
                return 1.0;
            }
            if (d < 0.5) {
                return Math.pow(2.0, 20.0 * d - 10.0) / 2.0;
            }
            return (2.0 - Math.pow(2.0, -20.0 * d + 10.0)) / 2.0;
        }
    };
    public static final HIHIOORROORIICRIHCRIIHRRHIRHOR HRRIRCORCHOIHIRCOOOHICROCHORHR = new HIHIOORROORIICRIHCRIIHRRHIRHOR(){

        @Override
        public float CIOCIOHIRRRHHHIHCOHRCOIHHCOHHC(float f) {
            return 1.0f - (float)Math.sqrt(1.0f - f * f);
        }

        @Override
        public double OICHOCHRCHHIOORCOHIOROOROHOIOO(double d) {
            return 1.0 - Math.sqrt(1.0 - d * d);
        }

        @Override
        protected double IROOHRCCORCHIOCIOOHRRCCRIORCOH() {
            return 0.21460183660255172;
        }
    };
    public static final HIHIOORROORIICRIHCRIIHRRHIRHOR CHRIIROIHHOOCHICCCOCHOROIHOIRH = new HIHIOORROORIICRIHCRIIHRRHIRHOR(){

        @Override
        public float CIOCIOHIRRRHHHIHCOHRCOIHHCOHHC(float f) {
            f -= 1.0f;
            return (float)Math.sqrt(1.0f - f * f);
        }

        @Override
        public double OICHOCHRCHHIOORCOHIOROOROHOIOO(double d) {
            d -= 1.0;
            return Math.sqrt(1.0 - d * d);
        }

        @Override
        protected double IROOHRCCORCHIOCIOOHRRCCRIORCOH() {
            return 0.7853981633974483;
        }
    };
    public static final HIHIOORROORIICRIHCRIIHRRHIRHOR CHCICCOIHHHCHHOOCIHOIHIIHOOROR = new HIHIOORROORIICRIHCRIIHRRHIRHOR(){

        @Override
        public float CIOCIOHIRRRHHHIHCOHRCOIHHCOHHC(float f) {
            f *= 2.0f;
            if (f <= 1.0f) {
                return (1.0f - (float)Math.sqrt(1.0f - f * f)) * 0.5f;
            }
            f -= 2.0f;
            return ((float)Math.sqrt(1.0f - f * f) + 1.0f) * 0.5f;
        }

        @Override
        public double OICHOCHRCHHIOORCOHIOROOROHOIOO(double d) {
            d *= 2.0;
            if (d <= 1.0) {
                return (1.0 - Math.sqrt(1.0 - d * d)) * 0.5;
            }
            d -= 2.0;
            return (Math.sqrt(1.0 - d * d) + 1.0) * 0.5;
        }
    };
    public static final HIHIOORROORIICRIHCRIIHRRHIRHOR OOCHCIHRROOCOHCHRRHIICICIIHRIR = new HIHIOORROORIICRIHCRIIHRRHIRHOR(){

        @Override
        public float CIOCIOHIRRRHHHIHCOHRCOIHHCOHHC(float f) {
            return 2.70158f * f * f * f - 1.70158f * f * f;
        }

        @Override
        public double OICHOCHRCHHIOORCOHIOROOROHOIOO(double d) {
            return 2.70158 * d * d * d - 1.70158 * d * d;
        }

        @Override
        protected double IROOHRCCORCHIOCIOOHRRCCRIORCOH() {
            return 0.108202;
        }
    };
    public static final HIHIOORROORIICRIHCRIIHRRHIRHOR OOCOCHIIICOCHHCIOOCOOHHIRHHCOI = new HIHIOORROORIICRIHCRIIHRRHIRHOR(){

        @Override
        public float CIOCIOHIRRRHHHIHCOHRCOIHHCOHHC(float f) {
            f -= 1.0f;
            return 1.0f + 2.70158f * (f * f * f) + 1.70158f * (f * f);
        }

        @Override
        public double OICHOCHRCHHIOORCOHIOROOROHOIOO(double d) {
            d -= 1.0;
            return 1.0 + 2.70158 * (d * d * d) + 1.70158 * (d * d);
        }

        @Override
        protected double IROOHRCCORCHIOCIOOHRRCCRIORCOH() {
            return 0.891798;
        }
    };
    public static final HIHIOORROORIICRIHCRIIHRRHIRHOR RORIHIIRCHCOCRIRHHHCCOICCOIORI = new HIHIOORROORIICRIHCRIIHRRHIRHOR(){

        @Override
        public float CIOCIOHIRRRHHHIHCOHRCOIHHCOHHC(float f) {
            f *= 2.0f;
            if (f < 1.0f) {
                return f * f * (3.5949094f * f - 2.5949094f) * 0.5f;
            }
            f -= 2.0f;
            return (f * f * (3.5949094f * f + 2.5949094f) + 2.0f) * 0.5f;
        }

        @Override
        public double OICHOCHRCHHIOORCOHIOROOROHOIOO(double d) {
            d *= 2.0;
            if (d < 1.0) {
                return d * d * (3.5949095 * d - 2.5949095) * 0.5;
            }
            d -= 2.0;
            return (d * d * (3.5949095 * d + 2.5949095) + 2.0) * 0.5;
        }
    };
    public static final HIHIOORROORIICRIHCRIIHRRHIRHOR OCRIICIROCOHORCHRCCHRHHCICIRRO = new HIHIOORROORIICRIHCRIIHRRHIRHOR(){

        @Override
        public float CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(float f, float f2, float f3, float f4, float f5) {
            float f6 = f5 * f5;
            float f7 = f6 * f5;
            float[] fArray = new float[]{-f7 + 2.0f * f6 - f5, 3.0f * f7 - 5.0f * f6 + 2.0f, -3.0f * f7 + 4.0f * f6 + f5, f7 - f6};
            return 0.5f * (f * fArray[0] + f2 * fArray[1] + f3 * fArray[2] + f4 * fArray[3]);
        }

        @Override
        public double CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(double d, double d2, double d3, double d4, double d5) {
            double d6 = d5 * d5;
            double d7 = d6 * d5;
            double[] dArray = new double[]{-d7 + 2.0 * d6 - d5, 3.0 * d7 - 5.0 * d6 + 2.0, -3.0 * d7 + 4.0 * d6 + d5, d7 - d6};
            return 0.5 * (d * dArray[0] + d2 * dArray[1] + d3 * dArray[2] + d4 * dArray[3]);
        }
    };
    public static final OOCOIOIHCHOOHHROIHHRIRHIOCCOHO HRHOIRIIOCOIOIROHRICCOOCICIIRO = new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(2.0f, 10.0f, 6, 1.0f);
    public static final CRRRHIIOROHIIOHRHHHRHOHIHCROHC CCIIOCIRIIHORCRHCOHIIRIOCCHRHH = new CRRRHIIOROHIIOHRHHHRHOHIHCROHC(2.0f, 10.0f, 7, 1.0f);
    public static final CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HICRICHIRIHHOOCCOIIIOIOHOCIIIR = new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(2.0f, 10.0f, 7, 1.0f);
    public static final ICOIIRIRRICCHHCCHRIHCHIROCOOHO OIRIORROHOHHOHRHHHCRHIIOIHOCIO = new ICOIIRIRRICCHHCCHRIHCHIROCOOHO(2.0f);
    public static final HRIIORRRCCIIHRRIOHOHHIHROCIOHI OROOIOHOCOHHOCRCCIHOOHHCOIRROR = new HRIIORRRCCIIHRRIOHOHHIHROCIOHI(2.0f);
    public static final CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC OCICHHIHCIIIRHROHHORIHHCHROHHO = new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(1.5f);
    private final double IOHOOCROIIHOHOOHCIOOOIHHCHIORR = this.IROOHRCCORCHIOCIOOHRRCCRIORCOH();

    public HIHIOORROORIICRIHCRIIHRRHIRHOR() {
        super();
    }

    protected float CIOCIOHIRRRHHHIHCOHRCOIHHCOHHC(float f) {
        return f;
    }

    protected double OICHOCHRCHHIOORCOHIOROOROHOIOO(double d) {
        return d;
    }

    public float CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(float f, float f2, float f3, float f4, float f5) {
        return f2 + (f3 - f2) * this.CIOCIOHIRRRHHHIHCOHRCOIHHCOHHC(f5);
    }

    public double CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(double d, double d2, double d3, double d4, double d5) {
        return d2 + (d3 - d2) * this.OICHOCHRCHHIOORCOHIOROOROHOIOO(d5);
    }

    protected double IROOHRCCORCHIOCIOOHRRCCRIORCOH() {
        return 0.5;
    }

    @Generated
    public double HCOCCCROOHROOOCOICOCIHRROCRICO() {
        return this.IOHOOCROIIHOHOOHCIOOOIHHCHIORR;
    }

    static {
    }

    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends HIHIOORROORIICRIHCRIIHRRHIRHOR {
        final float IIOIOCCIRRCHIROHRICROIIROIICRR;
        final float ROHHIHOHIHOCHHHCIOCHHHCROORCHH;
        final float CIRHICRHICICIIHHHOOOIIIRORCHHI;
        final float HIICHHOOIIOHHRRHORRRIOCHICRORR;

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(float f, float f2, int n, float f3) {
            super();
            this.IIOIOCCIRRCHIROHRICROIIROIICRR = f;
            this.ROHHIHOHIHOCHHHCIOCHHHCROORCHH = f2;
            this.CIRHICRHICICIIHHHOOOIIIRORCHHI = f3;
            this.HIICHHOOIIOHHRRHORRRIOCHICRORR = (float)((double)n * Math.PI * (double)(n % 2 == 0 ? 1 : -1));
        }

        @Override
        public float CIOCIOHIRRRHHHIHCOHRCOIHHCOHHC(float f) {
            if (f <= 0.5f) {
                f *= 2.0f;
                return (float)Math.pow(this.IIOIOCCIRRCHIROHRICROIIROIICRR, this.ROHHIHOHIHOCHHHCIOCHHHCROORCHH * (f - 1.0f)) * MathUtils.sin(f * this.HIICHHOOIIOHHRRHORRRIOCHICRORR) * this.CIRHICRHICICIIHHHOOOIIIRORCHHI * 0.5f;
            }
            f = 1.0f - f;
            f *= 2.0f;
            return 1.0f - (float)Math.pow(this.IIOIOCCIRRCHIROHRICROIIROIICRR, this.ROHHIHOHIHOCHHHCIOCHHHCROORCHH * (f - 1.0f)) * MathUtils.sin(f * this.HIICHHOOIIOHHRRHORRRIOCHICRORR) * this.CIRHICRHICICIIHHHOOOIIIRORCHHI * 0.5f;
        }

        @Override
        public double OICHOCHRCHHIOORCOHIOROOROHOIOO(double d) {
            if (d <= 0.5) {
                d *= 2.0;
                return Math.pow(this.IIOIOCCIRRCHIROHRICROIIROIICRR, (double)this.ROHHIHOHIHOCHHHCIOCHHHCROORCHH * (d - 1.0)) * MathUtils.sin(d * (double)this.HIICHHOOIIOHHRRHORRRIOCHICRORR) * (double)this.CIRHICRHICICIIHHHOOOIIIRORCHHI * 0.5;
            }
            d = 1.0 - d;
            d *= 2.0;
            return 1.0 - Math.pow(this.IIOIOCCIRRCHIROHRICROIIROIICRR, (double)this.ROHHIHOHIHOCHHHCIOCHHHCROORCHH * (d - 1.0)) * MathUtils.sin(d * (double)this.HIICHHOOIIOHHRRHORRRIOCHICRORR) * (double)this.CIRHICRHICICIIHHHOOOIIIRORCHHI * 0.5;
        }
    }

    public static class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
    extends CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(float f, float f2, int n, float f3) {
            super(f, f2, n, f3);
        }

        @Override
        public float CIOCIOHIRRRHHHIHCOHRCOIHHCOHHC(float f) {
            if ((double)f >= 0.99) {
                return 1.0f;
            }
            return (float)Math.pow(this.IIOIOCCIRRCHIROHRICROIIROIICRR, this.ROHHIHOHIHOCHHHCIOCHHHCROORCHH * (f - 1.0f)) * MathUtils.sin(f * this.HIICHHOOIIOHHRRHORRRIOCHICRORR) * this.CIRHICRHICICIIHHHOOOIIIRORCHHI;
        }

        @Override
        public double OICHOCHRCHHIOORCOHIOROOROHOIOO(double d) {
            if (d > 0.99) {
                return 1.0;
            }
            return Math.pow(this.IIOIOCCIRRCHIROHRICROIIROIICRR, (double)this.ROHHIHOHIHOCHHHCIOCHHHCROORCHH * (d - 1.0)) * MathUtils.sin(d * (double)this.HIICHHOOIIOHHRRHORRRIOCHICRORR) * (double)this.CIRHICRHICICIIHHHOOOIIIRORCHHI;
        }

        @Override
        protected double IROOHRCCORCHIOCIOOHRRCCRIORCOH() {
            return 0.01;
        }
    }

    public static class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
    extends CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        public CRRRHIIOROHIIOHRHHHRHOHIHCROHC(float f, float f2, int n, float f3) {
            super(f, f2, n, f3);
        }

        @Override
        public float CIOCIOHIRRRHHHIHCOHRCOIHHCOHHC(float f) {
            if (f == 0.0f) {
                return 0.0f;
            }
            f = 1.0f - f;
            return 1.0f - (float)Math.pow(this.IIOIOCCIRRCHIROHRICROIIROIICRR, this.ROHHIHOHIHOCHHHCIOCHHHCROORCHH * (f - 1.0f)) * MathUtils.sin(f * this.HIICHHOOIIOHHRRHORRRIOCHICRORR) * this.CIRHICRHICICIIHHHOOOIIIRORCHHI;
        }

        @Override
        public double OICHOCHRCHHIOORCOHIOROOROHOIOO(double d) {
            if (d == 0.0) {
                return 0.0;
            }
            d = 1.0 - d;
            return 1.0 - Math.pow(this.IIOIOCCIRRCHIROHRICROIIROIICRR, (double)this.ROHHIHOHIHOCHHHCIOCHHHCROORCHH * (d - 1.0)) * MathUtils.sin(d * (double)this.HIICHHOOIIOHHRRHORRRIOCHICRORR) * (double)this.CIRHICRHICICIIHHHOOOIIIRORCHHI;
        }

        @Override
        protected double IROOHRCCORCHIOCIOOHRRCCRIORCOH() {
            return 0.999999;
        }
    }

    public static class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
    extends HIHIOORROORIICRIHCRIIHRRHIRHOR {
        final float OHCHRRRRHHIOIOHOIIOHCIRCORORIH;

        public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(float f) {
            super();
            this.OHCHRRRRHHIOIOHOIIOHCIRCORORIH = f * 2.0f;
        }

        @Override
        public float CIOCIOHIRRRHHHIHCOHRCOIHHCOHHC(float f) {
            f *= 2.0f;
            if (f <= 1.0f) {
                return f * f * ((this.OHCHRRRRHHIOIOHOIIOHCIRCORORIH + 1.0f) * f - this.OHCHRRRRHHIOIOHOIIOHCIRCORORIH) * 0.5f;
            }
            f -= 2.0f;
            return f * f * ((this.OHCHRRRRHHIOIOHOIIOHCIRCORORIH + 1.0f) * f + this.OHCHRRRRHHIOIOHOIIOHCIRCORORIH) * 0.5f + 1.0f;
        }

        @Override
        public double OICHOCHRCHHIOORCOHIOROOROHOIOO(double d) {
            d *= 2.0;
            if (d <= 1.0) {
                return d * d * ((double)(this.OHCHRRRRHHIOIOHOIIOHCIRCORORIH + 1.0f) * d - (double)this.OHCHRRRRHHIOIOHOIIOHCIRCORORIH) * 0.5;
            }
            d -= 2.0;
            return d * d * ((double)(this.OHCHRRRRHHIOIOHOIIOHCIRCORORIH + 1.0f) * d + (double)this.OHCHRRRRHHIOIOHOIIOHCIRCORORIH) * 0.5 + 1.0;
        }
    }

    public static class ICOIIRIRRICCHHCCHRIHCHIROCOOHO
    extends CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
        public ICOIIRIRRICCHHCCHRIHCHIROCOOHO(float f) {
            super(f);
        }

        @Override
        public float CIOCIOHIRRRHHHIHCOHRCOIHHCOHHC(float f) {
            return f * f * ((this.OHCHRRRRHHIOIOHOIIOHCIRCORORIH + 1.0f) * f - this.OHCHRRRRHHIOIOHOIIOHCIRCORORIH);
        }

        @Override
        public double OICHOCHRCHHIOORCOHIOROOROHOIOO(double d) {
            return d * d * ((double)(this.OHCHRRRRHHIOIOHOIIOHCIRCORORIH + 1.0f) * d - (double)this.OHCHRRRRHHIOIOHOIIOHCIRCORORIH);
        }

        @Override
        protected double IROOHRCCORCHIOCIOOHRRCCRIORCOH() {
            return 0.25;
        }
    }

    public static class HRIIORRRCCIIHRRIOHOHHIHROCIOHI
    extends CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
        public HRIIORRRCCIIHRRIOHOHHIHROCIOHI(float f) {
            super(f);
        }

        @Override
        public float CIOCIOHIRRRHHHIHCOHRCOIHHCOHHC(float f) {
            f -= 1.0f;
            return f * f * ((this.OHCHRRRRHHIOIOHOIIOHCIRCORORIH + 1.0f) * f + this.OHCHRRRRHHIOIOHOIIOHCIRCORORIH) + 1.0f;
        }

        @Override
        public double OICHOCHRCHHIOORCOHIOROOROHOIOO(double d) {
            d -= 1.0;
            return d * d * ((double)(this.OHCHRRRRHHIOIOHOIIOHCIRCORORIH + 1.0f) * d + (double)this.OHCHRRRRHHIOIOHOIIOHCIRCORORIH) + 1.0;
        }

        @Override
        protected double IROOHRCCORCHIOCIOOHRRCCRIORCOH() {
            return 0.75;
        }
    }
}

