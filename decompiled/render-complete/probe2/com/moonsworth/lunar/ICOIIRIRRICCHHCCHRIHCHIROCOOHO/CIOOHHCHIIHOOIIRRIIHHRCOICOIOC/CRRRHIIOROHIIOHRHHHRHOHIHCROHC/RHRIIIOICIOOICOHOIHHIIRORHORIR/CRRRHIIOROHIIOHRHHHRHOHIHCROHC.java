/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RHRIIIOICIOOICOHOIHHIIRORHORIR;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RHRIIIOICIOOICOHOIHHIIRORHORIR.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RHRIIIOICIOOICOHOIHHIIRORHORIR.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI;
import java.lang.reflect.Array;
import java.util.HashSet;

public final class CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
    private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC COCHHCCCIOHICHIOCOCCIHCIOROROI = null;
    private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO IOOHCCRHRCRHCRIRRCRCHROHRRCHCO = null;
    private OOOIOHCCCRHHIIRHHIORRIOIRORICO HRRRHROIHRRHRCCRHROHCIOICHIOHH = null;
    private ICOIIRIRRICCHHCCHRIHCHIROCOOHO OHOHRRRHORCCCHORCOOOCICORRIRRR = null;
    private HRIIORRRCCIIHRRIOHOHHIHROCIOHI HOHCRROOHCRHOHRICOHHRROCHIRCHI = null;
    private CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC ORIHRHRIOOHHICOHCORHOORRHRCCOI = null;
    private CRRRHIIOROHIIOHRHHHRHOHIHCROHC CIRCCRIIRIOHHCHICRIORCHCICOCRR = null;

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC() {
        super();
    }

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CICHICHIROHORCOOOHIRCOHCCHHHIR() {
        if (this.COCHHCCCIOHICHIOCOCCIHCIOROROI == null) {
            this.COCHHCCCIOHICHIOCOCCIHCIOROROI = new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC();
        }
        return this.COCHHCCCIOHICHIOCOCCIHCIOROROI;
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO OOIRRRHIICIHOORHCOIIIHHOHRIRII() {
        if (this.IOOHCCRHRCRHCRIRRCRCHROHRRCHCO == null) {
            this.IOOHCCRHRCRHCRIRRCRCHROHRRCHCO = new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO();
        }
        return this.IOOHCCRHRCRHCRIRRCRCHROHRRCHCO;
    }

    public OOOIOHCCCRHHIIRHHIORRIOIRORICO HCOCORCOCRCCRCHHIROOHHRHHCRCHI() {
        if (this.HRRRHROIHRRHRCCRHROHCIOICHIOHH == null) {
            this.HRRRHROIHRRHRCCRHROHCIOICHIOHH = new OOOIOHCCCRHHIIRHHIORRIOIRORICO();
        }
        return this.HRRRHROIHRRHRCCRHROHCIOICHIOHH;
    }

    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO IRHORRIORHHCRRCOHIRHOORRRIRRIC() {
        if (this.OHOHRRRHORCCCHORCOOOCICORRIRRR == null) {
            this.OHOHRRRHORCCCHORCOOOCICORRIRRR = new ICOIIRIRRICCHHCCHRIHCHIROCOOHO();
        }
        return this.OHOHRRRHORCCCHORCOOOCICORRIRRR;
    }

    public HRIIORRRCCIIHRRIOHOHHIHROCIOHI OCHHRHOCCICCCOIIICOOHICHCIIHIO() {
        if (this.HOHCRROOHCRHOHRICOHHRROCHIRCHI == null) {
            this.HOHCRROOHCRHOHRICOHHRROCHIRCHI = new HRIIORRRCCIIHRRIOHOHHIHROCIOHI();
        }
        return this.HOHCRROOHCRHOHRICOHHRROCHIRCHI;
    }

    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC COCIHCHIIOORIICCCHROHCORHCCHIH() {
        if (this.ORIHRHRIOOHHICOHCORHOORRHRCCOI == null) {
            this.ORIHRHRIOOHHICOHCORHOORRHRCCOI = new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC();
        }
        return this.ORIHRHRIOOHHICOHCORHOORRHRCCOI;
    }

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC IOHCCIIOIOOORRICHRHORIHOOCOOHR() {
        if (this.CIRCCRIIRIOHHCHICRIORCHCICOCRR == null) {
            this.CIRCCRIIRIOHHCHICRIORCHCICOCRR = new CRRRHIIOROHIIOHRHHHRHOHIHCROHC();
        }
        return this.CIRCCRIIRIOHHCHICRIORCHCICOCRR;
    }

    public static Object ROIRHRCROROCCCIIIHOIIROHOOIRRR(final Object object) {
        final int n = Array.getLength(object);
        final Class<?> clazz = object.getClass();
        return new Object(){

            public boolean equals(Object object4) {
                if (object4 == this) {
                    return true;
                }
                if (!CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OHICCRROROHOORIOHHOIHIHHIRCOHC(object4, clazz)) {
                    return false;
                }
                if (Array.getLength(object4) != n) {
                    return false;
                }
                for (int i = 0; i < n; ++i) {
                    Object object2;
                    Object object3 = Array.get(object, i);
                    if (object3 == (object2 = Array.get(object4, i)) || object3 == null || object3.equals(object2)) continue;
                    return false;
                }
                return true;
            }
        };
    }

    public static <T> HashSet<T> COCICIOHOOIIHHHIRCHORHIIHOHRIR(T[] TArray) {
        if (TArray != null) {
            int n = TArray.length;
            HashSet<T> hashSet = new HashSet<T>(n);
            for (int i = 0; i < n; ++i) {
                hashSet.add(TArray[i]);
            }
            return hashSet;
        }
        return new HashSet();
    }

    public static <T> T[] CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(T[] TArray, T t2) {
        int n = TArray.length;
        for (int i = 0; i < n; ++i) {
            if (TArray[i] != t2) continue;
            if (i == 0) {
                return TArray;
            }
            Object[] objectArray = (Object[])Array.newInstance(TArray.getClass().getComponentType(), n);
            System.arraycopy(TArray, 0, objectArray, 1, i);
            objectArray[0] = t2;
            int n2 = n - ++i;
            if (n2 > 0) {
                System.arraycopy(TArray, i, objectArray, i, n2);
            }
            return objectArray;
        }
        Object[] objectArray = (Object[])Array.newInstance(TArray.getClass().getComponentType(), n + 1);
        if (n > 0) {
            System.arraycopy(TArray, 0, objectArray, 1, n);
        }
        objectArray[0] = t2;
        return objectArray;
    }

    public static final class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
    extends HRRIHIOIRHRCOCIHRHIRIHRROCOOHI<double[]> {
        public CRRRHIIOROHIIOHRHHHRHOHIHCROHC() {
            super();
        }

        public final double[] IORIOHHOCCIROHIRHIORRRCRRCCHIR(int n) {
            return new double[n];
        }

        @Override
        public /* synthetic */ Object HRCHIRHHRIHRRHHORORRCCCOHCHIIR(int n) {
            return this.IORIOHHOCCIROHIRHIORRRCRRCCHIR(n);
        }
    }

    public static final class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
    extends HRRIHIOIRHRCOCIHRHIRIHRROCOOHI<float[]> {
        public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC() {
            super();
        }

        public final float[] ROCROHHOIHHCCOHCOIIOCHHOOHRIHC(int n) {
            return new float[n];
        }

        @Override
        public /* synthetic */ Object HRCHIRHHRIHRRHHORORRCCCOHCHIIR(int n) {
            return this.ROCROHHOIHHCCOHCOIIOCHHOOHRIHC(n);
        }
    }

    public static final class HRIIORRRCCIIHRRIOHOHHIHROCIOHI
    extends HRRIHIOIRHRCOCIHRHIRIHRROCOOHI<long[]> {
        public HRIIORRRCCIIHRRIOHOHHIHROCIOHI() {
            super();
        }

        public final long[] HRIRIIICCOIHOIIHICIHCCCCOHIIIC(int n) {
            return new long[n];
        }

        @Override
        public /* synthetic */ Object HRCHIRHHRIHRRHHORORRCCCOHCHIIR(int n) {
            return this.HRIRIIICCOIHOIIHICIHCCCCOHIIIC(n);
        }
    }

    public static final class ICOIIRIRRICCHHCCHRIHCHIROCOOHO
    extends HRRIHIOIRHRCOCIHRHIRIHRROCOOHI<int[]> {
        public ICOIIRIRRICCHHCCHRIHCHIROCOOHO() {
            super();
        }

        public final int[] CIHIOCOHIOHIHHRCCOIRIOCOHOOIOH(int n) {
            return new int[n];
        }

        @Override
        public /* synthetic */ Object HRCHIRHHRIHRRHHORORRCCCOHCHIIR(int n) {
            return this.CIHIOCOHIOHIHHRCCOIRIOCOHOOIOH(n);
        }
    }

    public static final class OOOIOHCCCRHHIIRHHIORRIOIRORICO
    extends HRRIHIOIRHRCOCIHRHIRIHRROCOOHI<short[]> {
        public OOOIOHCCCRHHIIRHHIORRIOIRORICO() {
            super();
        }

        public final short[] OCIRHOOCOICOOIIRRHICRICOHIHHHR(int n) {
            return new short[n];
        }

        @Override
        public /* synthetic */ Object HRCHIRHHRIHRRHHORORRCCCOHCHIIR(int n) {
            return this.OCIRHOOCOICOOIIRRHICRICOHIHHHR(n);
        }
    }

    public static final class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
    extends HRRIHIOIRHRCOCIHRHIRIHRROCOOHI<byte[]> {
        public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
            super();
        }

        public final byte[] IIRHIHOIHIOHIRIRCHOICIRHHHCRHR(int n) {
            return new byte[n];
        }

        @Override
        public /* synthetic */ Object HRCHIRHHRIHRRHHORORRCCCOHCHIIR(int n) {
            return this.IIRHIHOIHIOHIRIRCHOICIRHHHCRHR(n);
        }
    }

    public static final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends HRRIHIOIRHRCOCIHRHIRIHRROCOOHI<boolean[]> {
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
            super();
        }

        public final boolean[] RICIHIHORRICCHIOOIORROHIHRRHHI(int n) {
            return new boolean[n];
        }

        @Override
        public /* synthetic */ Object HRCHIRHHRIHRRHHORORRCCCOHCHIIR(int n) {
            return this.RICIHIHORRICCHIOOIORROHIHRRHHI(n);
        }
    }
}

