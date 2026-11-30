/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.CaseFormat
 *  com.google.common.collect.ImmutableMap
 *  com.google.common.collect.ImmutableMap$Builder
 *  it.unimi.dsi.fastutil.booleans.BooleanConsumer
 *  lombok.Generated
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.system.MemoryUtil
 */
package com.moonsworth.lunar.client.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;

import com.google.common.base.CaseFormat;
import com.google.common.collect.ImmutableMap;
import it.unimi.dsi.fastutil.booleans.BooleanConsumer;
import java.lang.reflect.Array;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.DoubleBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.IntConsumer;
import java.util.function.IntFunction;
import lombok.Generated;
import org.jetbrains.annotations.TestOnly;
import org.lwjgl.actually3.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.system.MemoryUtil;

@TestOnly
public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    private static int OIHHIRRORHIRORIHIOIRIICIIHHRII = -1;
    private static final HRIIORRRCCIIHRRIOHOHHIHROCIOHI[] ICCHORORHCCCIHOHRHIIIRIORCHHHI = new HRIIORRRCCIIHRRIOHOHHIHROCIOHI[3];
    private static HRIIORRRCCIIHRRIOHOHHIHROCIOHI CCHIROHHICCHOCCRRCHHRHROOCORIR = null;
    private ICOIIRIRRICCHHCCHRIHCHIROCOOHO CHHRRCICRIIHICHHHHHRROHOOHCOIC = null;
    private boolean CHIHRRCRRCIRCIIRHRIIOOCIHRCHCH = true;
    private boolean RRRRHCRIRCHIHIIRCIORCOHCHIORIH = true;
    private boolean CHOHHRIIOCIOCCHIRHIOCCCIIOIIRC = true;
    private boolean RCIIRHRIHRHRIORCHHCRHCHOIIOCHI = true;
    private boolean OHIICRICICCRRRIICOIIRROHRIOOHR = true;

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
        super();
        if (OIHHIRRORHIRORIHIOIRIICIIHHRII == -1) {
            OIHHIRRORHIRORIHIOIRIICIIHHRII = GL11.glGetInteger((int)33307);
        }
        for (int i = 0; i < Math.min(ICCHORORHCCCIHOHRHIIIRIORCHHHI.length, OIHHIRRORHIRORIHIOIRIICIIHHRII); ++i) {
            if (ICCHORORHCCCIHOHRHIIIRIORCHHHI[i] != null) continue;
            OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICCHORORHCCCIHOHRHIIIRIORCHHHI[i] = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CHHRICCRCCOORIRCOOCOHRRHRRROCO(i);
        }
        if (CCHIROHHICCHOCCRRCHHRHROOCORIR == null) {
            ImmutableMap.Builder builder = new ImmutableMap.Builder();
            ImmutableMap.Builder builder2 = new ImmutableMap.Builder();
            ImmutableMap.Builder builder3 = new ImmutableMap.Builder();
            ImmutableMap.Builder builder4 = new ImmutableMap.Builder();
            for (HRIIORRRCCIIHRRIOHOHHIHROCIOHI hRIIORRRCCIIHRRIOHOHHIHROCIOHI : ICCHORORHCCCIHOHRHIIIRIORCHHHI) {
                if (hRIIORRRCCIIHRRIOHOHHIHROCIOHI == null) continue;
                builder.putAll(hRIIORRRCCIIHRRIOHOHHIHROCIOHI.RRCIROICIICOCHRHHHIRRRHCHRIROO);
                builder2.putAll(hRIIORRRCCIIHRRIOHOHHIHROCIOHI.HOOHCRICOHRHHHHIHHOOOHCROCOIHC);
                builder3.putAll(hRIIORRRCCIIHRRIOHOHHIHROCIOHI.HICRCHCRHIOCOHICOCORRIHHHICHCI);
                builder4.putAll(hRIIORRRCCIIHRRIOHOHHIHROCIOHI.CRCCOCIHOHRRIHCRROORCCCIICCHCR);
            }
            CCHIROHHICCHOCCRRCHHRHROOCORIR = new HRIIORRRCCIIHRRIOHOHHIHROCIOHI((Map<Integer, CRRRHIIOROHIIOHRHHHRHOHIHCROHC>)builder.build(), (Map<Integer, String>)builder2.build(), (Map<Integer, String>)builder3.build(), (Map<Integer, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>)builder4.build());
        }
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO IHIRCRCOOHRCORIHRRHHHIICIRRCOI(boolean bl) {
        this.CHIHRRCRRCIRCIIRHRIIOOCIHRCHCH = bl;
        return this;
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO ROHRCOCIOHCROOHCICRRCRHIHHOIOI(boolean bl) {
        this.RRRRHCRIRCHIHIIRCIORCOHCHIORIH = bl;
        return this;
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO COICOHIIRHIHIRRICCROCCIHCHRCOI(boolean bl) {
        this.CHOHHRIIOCIOCCHIRHIOCCCIIOIIRC = bl;
        return this;
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO ICICIOOORCCCCHCCRHRCHIOOHOOROR(boolean bl) {
        this.RCIIRHRIHRHRIORCHHCRHCHOIIOCHI = bl;
        return this;
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO OICHCOHRIHROHHICHRHIIOOHCIIOIH(boolean bl) {
        this.OHIICRICICCRRRIICOIIRROHRIOOHR = bl;
        return this;
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(int n, int n2, IntConsumer intConsumer) {
        int n3 = GL11.glGetInteger((int)n);
        if (n3 != n2) {
            intConsumer.accept(n3);
            if (this.OHIICRICICCRRRIICOIIRROHRIOOHR) {
                System.exit(0);
            }
        }
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(int n, boolean bl, BooleanConsumer booleanConsumer) {
        boolean bl2 = GL11.glIsEnabled((int)n);
        if (bl2 != bl) {
            booleanConsumer.accept(bl2);
            if (this.OHIICRICICCRRRIICOIIRROHRIOOHR) {
                System.exit(0);
            }
        }
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(int n, int n2, Object object, Consumer<Object> consumer) {
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CCHIROHHICCHOCCRRCHHRHROOCORIR.CRCCOCIHOHRRIHCRROORCCCIICCHCR.get(n);
        if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == null) {
            throw new RuntimeException("GLAnalyser does not contain array information for: " + n);
        }
        OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IRIHIICOHIOHRHHRHHCROCCIOOICOI;
        Buffer buffer = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.createBuffer.apply(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.objectSize * cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CCIORCCRHIHCHHCIOCHORORCIRIHHO);
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getData.accept(n, buffer);
        Object object2 = BufferUtils.toArray(buffer);
        Object object3 = Array.get(object2, n2);
        MemoryUtil.memFree((Buffer)buffer);
        if (object3 != object) {
            consumer.accept(object3);
            if (this.OHIICRICICCRRRIICOIIRROHRIOOHR) {
                System.exit(0);
            }
        }
    }

    public void start() {
        ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO = new ICOIIRIRRICCHHCCHRIHCHIROCOOHO();
        if (this.CHIHRRCRRCIRCIIRHRIIOOCIHRCHCH) {
            for (Integer object : OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CCHIROHHICCHOCCRRCHHRHROOCORIR.RRCIROICIICOCHRHHHIRRRHCHRIROO.keySet()) {
                iCOIIRIRRICCHHCCHRIHCHIROCOOHO.CHHCRHIHRRHIOCOIRORCRICHIHIOOH.put(object, GL11.glGetInteger((int)object));
            }
        }
        if (this.RRRRHCRIRCHIHIIRCIORCOHCHIORIH) {
            for (Integer n : OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CCHIROHHICCHOCCRRCHHRHROOCORIR.HOOHCRICOHRHHHHIHHOOOHCROCOIHC.keySet()) {
                iCOIIRIRRICCHHCCHRIHCHIROCOOHO.HHOCRHOCHRRHORHCICORCRCRHOCHIC.put(n, GL11.glIsEnabled((int)n));
            }
        }
        if (this.CHOHHRIIOCIOCCHIRHIOCCCIIOIIRC) {
            for (Integer n : OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CCHIROHHICCHOCCRRCHHRHROOCORIR.HICRCHCRHIOCOHICOCORRIHHHICHCI.keySet()) {
                iCOIIRIRRICCHHCCHRIHCHIROCOOHO.CIHHIRIHOHROHRHHIIHHCRICICIRHH.put(n, GL11.glGetInteger((int)n));
            }
        }
        if (this.RCIIRHRIHRHRIORCHHCRHCHOIIOCHI) {
            for (Map.Entry entry : OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CCHIROHHICCHOCCRRCHHRHROOCORIR.CRCCOCIHOHRRIHCRROORCCCIICCHCR.entrySet()) {
                Integer n = (Integer)entry.getKey();
                CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)entry.getValue();
                OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IRIHIICOHIOHRHHRHHCROCCIOOICOI;
                Buffer buffer = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.createBuffer.apply(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.objectSize * cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CCIORCCRHIHCHHCIOCHORORCIRIHHO);
                oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getData.accept(n, buffer);
                iCOIIRIRRICCHHCCHRIHCHIROCOOHO.RHCOIOOIHCROHROROHIIRIHROOCOIO.put(n, BufferUtils.toArray(buffer));
                MemoryUtil.memFree((Buffer)buffer);
            }
        }
        this.CHHRRCICRIIHICHHHHHRROHOOHCOIC = iCOIIRIRRICCHHCCHRIHCHIROCOOHO;
    }

    public void CHOORCHOOIOROOHROHHHHORHCIRHRI() {
        if (this.CHHRRCICRIIHICHHHHHRROHOOHCOIC == null) {
            throw new Exception("GlAnalyser requires you to run start() before analyse()!");
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("\nOpenGl: ").append(GL11.glGetString((int)7938)).append(" - Major Version: ").append(OIHHIRRORHIRORIHIOIRIICIIHHRII).append("\n========================= GL Analysis =========================\n");
        StringBuilder stringBuilder2 = new StringBuilder();
        StringBuilder stringBuilder3 = new StringBuilder();
        if (this.CHIHRRCRRCIRCIIRHRIIOOCIHRCHCH) {
            OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(stringBuilder2, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CCHIROHHICCHOCCRRCHHRHROOCORIR.RRCIROICIICOCHRHHHIRRRHCHRIROO, this.CHHRRCICRIIHICHHHHHRROHOOHCOIC.CHHCRHIHRRHIOCOIRORCRICHIHIOOH, "s");
        }
        if (this.RRRRHCRIRCHIHIIRCIORCOHCHIORIH) {
            OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(stringBuilder2, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CCHIROHHICCHOCCRRCHHRHROOCORIR.HOOHCRICOHRHHHHIHHOOOHCROCOIHC, this.CHHRRCICRIIHICHHHHHRROHOOHCOIC.HHOCRHOCHRRHORHCICORCRCRHOCHIC, "c");
        }
        if (this.CHOHHRIIOCIOCCHIRHIOCCCIIOIIRC) {
            OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(stringBuilder2, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CCHIROHHICCHOCCRRCHHRHROOCORIR.HICRCHCRHIOCOHICOCORRIHHHICHCI, this.CHHRRCICRIIHICHHHHHRROHOOHCOIC.CIHHIRIHOHROHRHHIIHHCRICICIRHH, "p");
        }
        if (this.RCIIRHRIHRHRIORCHHCRHCHOIIOCHI) {
            OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(stringBuilder3, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CCHIROHHICCHOCCRRCHHRHROOCORIR.CRCCOCIHOHRRIHCRROORCCCIICCHCR, this.CHHRRCICRIIHICHHHHHRROHOOHCOIC.RHCOIOOIHCROHROROHIIRIHROOCOIO, "a");
        }
        if (stringBuilder2.isEmpty() && stringBuilder3.isEmpty()) {
            stringBuilder.append("\n\nNo changes where found between points!");
        } else {
            if (!stringBuilder2.isEmpty()) {
                stringBuilder.append("\n ++++ Single State Changes ++++\n").append("%-3s%-30s%-20s%-45s%-45s%n".formatted("ID", "Name", "Change", "Get Method", "Set Method")).append((CharSequence)stringBuilder2);
                stringBuilder.append("\nExample:\n---------------------------------------------------------------\n").append("var lastValue = <GetMethod>;\n**Run Code Here**\n<SetMethod>;\n---------------------------------------------------------------\n");
            }
            if (!stringBuilder3.isEmpty()) {
                if (!stringBuilder2.isEmpty()) {
                    stringBuilder.append("\n===============================================================\n");
                }
                stringBuilder.append("\n ++++ Array State Changes ++++\n").append("%-3s%-20s%-30s%-72s%-80s%n".formatted("ID", "Name", "Create Buffer", "Get Method", "Change")).append((CharSequence)stringBuilder3);
                stringBuilder.append("\nExample:\n---------------------------------------------------------------\n").append("var buffer = <CreateBufferMethod>; \n<GetMethod>;\n# Access the buffer object, changes are reflected.\n# Use `BufferUtils.toArray()` to get it as an array!\n---------------------------------------------------------------");
            }
            stringBuilder.append("\n\n===============================================================\n\n");
        }
        System.out.println(stringBuilder);
        if (this.OHIICRICICCRRRIICOIIRROHRIOOHR) {
            System.exit(0);
        }
    }

    public void dump() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("\n ===================================\n ======= Dumping OpenGL Info =======\n ===================================\n");
        if (this.CHIHRRCRRCIRCIIRHRIIOOCIHRCHCH) {
            stringBuilder.append("\n ========== Single States ==========\n");
            OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(stringBuilder, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CCHIROHHICCHOCCRRCHHRHROOCORIR.RRCIROICIICOCHRHHHIRRRHCHRIROO, "s");
        }
        if (this.RRRRHCRIRCHIHIIRCIORCOHCHIORIH) {
            stringBuilder.append("\n ========== Capabilities ===========\n");
            OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(stringBuilder, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CCHIROHHICCHOCCRRCHHRHROOCORIR.HOOHCRICOHRHHHHIHHOOOHCROCOIHC, "c");
        }
        if (this.CHOHHRIIOCIOCCHIRHIOCCCIIOIIRC) {
            stringBuilder.append("\n ========== Pixel Stores ===========\n");
            OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(stringBuilder, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CCHIROHHICCHOCCRRCHHRHROOCORIR.HICRCHCRHIOCOHICOCORRIHHHICHCI, "p");
        }
        if (this.RCIIRHRIHRHRIORCHHCRHCHOIIOCHI) {
            stringBuilder.append("\n ============= Arrays ==============\n");
            OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(stringBuilder, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CCHIROHHICCHOCCRRCHHRHROOCORIR.CRCCOCIHOHRRIHCRROORCCCIICCHCR, "a");
        }
        stringBuilder.append("\n ===================================\n");
        System.out.println(stringBuilder);
        if (this.OHIICRICICCRRRIICOIIRROHRIOOHR) {
            System.exit(0);
        }
    }

    private static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(StringBuilder stringBuilder, Map<Integer, CRRRHIIOROHIIOHRHHHRHOHIHCROHC> map, Map<Integer, Integer> map2, String string) {
        for (Map.Entry<Integer, CRRRHIIOROHIIOHRHHHRHOHIHCROHC> entry : map.entrySet()) {
            int n;
            int n2 = entry.getKey();
            int n3 = map2.get(n2);
            if (n3 == (n = GL11.glGetInteger((int)n2))) continue;
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC = entry.getValue();
            stringBuilder.append("%-3s%-30s%-20s%-45s%-45s%n".formatted(string, cRRRHIIOROHIIOHRHHHRHOHIHCROHC.CCCIRORHOCHHCICRHRIRIHCHCOHIOH, n3 + " -> " + n, cRRRHIIOROHIIOHRHHHRHOHIHCROHC.COIICHRHOHIIOCCOCCHOOOCRIOOIIR.getMethod().formatted(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.CCCIRORHOCHHCICRHRIRIHCHCOHIOH), cRRRHIIOROHIIOHRHHHRHOHIHCROHC.RCRRCOIRIOHOICRHCIRHIORCOROOII.formatted("lastValue")));
        }
    }

    private static void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(StringBuilder stringBuilder, Map<Integer, String> map, Map<Integer, Integer> map2, String string) {
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            int n;
            int n2 = entry.getKey();
            int n3 = map2.get(n2);
            if (n3 == (n = GL11.glGetInteger((int)n2))) continue;
            String string2 = entry.getValue();
            stringBuilder.append("%-3s%-30s%-20s%-45s%-45s%n".formatted(string, string2, n3 + " -> " + n, "glGetInteger(" + string2 + ")", "glPixelStorei(lastValue)"));
        }
    }

    private static void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(StringBuilder stringBuilder, Map<Integer, String> map, Map<Integer, Boolean> map2, String string) {
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            boolean bl;
            int n = entry.getKey();
            boolean bl2 = map2.get(n);
            if (bl2 == (bl = GL11.glIsEnabled((int)n))) continue;
            String string2 = entry.getValue();
            stringBuilder.append("%-3s%-30s%-20s%-45s%-45s%n".formatted(string, string2, bl2 + " -> " + bl, "glIsEnabled(" + string2 + ")", (bl2 ? "glEnable(" : "glDisable(") + string2 + ")"));
        }
    }

    private static void CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(StringBuilder stringBuilder, Map<Integer, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> map, Map<Integer, Object> map2, String string) {
        for (Map.Entry<Integer, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> entry : map.entrySet()) {
            int n = entry.getKey();
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = entry.getValue();
            Object object = map2.get(n);
            OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IRIHIICOHIOHRHHRHHCROCCIOOICOI;
            Buffer buffer = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.createBuffer.apply(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.objectSize * cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CCIORCCRHIHCHHCIOCHORORCIRIHHO);
            oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getData.accept(n, buffer);
            Object object2 = BufferUtils.toArray(buffer);
            MemoryUtil.memFree((Buffer)buffer);
            if (com.moonsworth.lunar.client.util.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(object, object2)) continue;
            stringBuilder.append("%-3s%-20s%-30s%-72s%-80s%n".formatted(string, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HIORCIORHORIORIRHIORHROROHRIOI, oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.method.formatted(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.objectSize * cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CCIORCCRHIHCHHCIOCHORORCIRIHHO), "BridgeManager.getGlHelper().bridge$glGet" + CaseFormat.UPPER_UNDERSCORE.to(CaseFormat.UPPER_CAMEL, oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.name()) + "v(" + cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HIORCIORHORIORIRHIORHROROHRIOI + ", buffer)", com.moonsworth.lunar.client.util.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RHOOCIRCIOICHIOOOCHOIHRRROIIOC(object) + " -> " + com.moonsworth.lunar.client.util.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RHOOCIRCIOICHIOOOCHOIHRRROIIOC(object2)));
            return;
        }
    }

    private static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(StringBuilder stringBuilder, Map<Integer, CRRRHIIOROHIIOHRHHHRHOHIHCROHC> map, String string) {
        for (Map.Entry<Integer, CRRRHIIOROHIIOHRHHHRHOHIHCROHC> entry : map.entrySet()) {
            int n = entry.getKey();
            int n2 = GL11.glGetInteger((int)n);
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC = entry.getValue();
            stringBuilder.append("%-3s%-30s%-40s%n".formatted(string, cRRRHIIOROHIIOHRHHHRHOHIHCROHC.CCCIRORHOCHHCICRHRIRIHCHCOHIOH, n2));
        }
    }

    private static void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(StringBuilder stringBuilder, Map<Integer, String> map, String string) {
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            int n = entry.getKey();
            int n2 = GL11.glGetInteger((int)n);
            String string2 = entry.getValue();
            stringBuilder.append("%-3s%-30s%-40s%n".formatted(string, string2, n2));
        }
    }

    private static void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(StringBuilder stringBuilder, Map<Integer, String> map, String string) {
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            int n = entry.getKey();
            boolean bl = GL11.glIsEnabled((int)n);
            String string2 = entry.getValue();
            stringBuilder.append("%-3s%-30s%-40s%n".formatted(string, string2, bl));
        }
    }

    private static void CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(StringBuilder stringBuilder, Map<Integer, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> map, String string) {
        for (Map.Entry<Integer, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> entry : map.entrySet()) {
            int n = entry.getKey();
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = entry.getValue();
            OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IRIHIICOHIOHRHHRHHCROCCIOOICOI;
            Buffer buffer = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.createBuffer.apply(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.objectSize * cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CCIORCCRHIHCHHCIOCHORORCIRIHHO);
            oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getData.accept(n, buffer);
            Object object = BufferUtils.toArray(buffer);
            MemoryUtil.memFree((Buffer)buffer);
            stringBuilder.append("%-3s%-20s%-80s%n".formatted(string, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HIORCIORHORIORIRHIORHROROHRIOI, com.moonsworth.lunar.client.util.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RHOOCIRCIOICHIOOOCHOIHRRROIIOC(object)));
        }
    }

    private static HRIIORRRCCIIHRRIOHOHHIHROCIOHI CHHRICCRCCOORIRCOOCOHRRHRRROCO(int n) {
        return switch (n) {
            case 1 -> {
                ImmutableMap.Builder var1_1 = ImmutableMap.builder();
                var1_1.put((Object)32873, (Object)CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("GL_TEXTURE_BINDING_2D", CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.INTEGER, "GL11.glBindTexture(GL_TEXTURE_2D, %s)")).put((Object)34016, (Object)CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("GL_ACTIVE_TEXTURE", CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.INTEGER, "GL13.glActiveTexture(%s)")).put((Object)34964, (Object)CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("GL_ARRAY_BUFFER_BINDING", CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.INTEGER, "GL15.glBindBuffer(GL_ARRAY_BUFFER, %s)")).put((Object)32969, (Object)CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("GL_BLEND_SRC_RGB", CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.INTEGER, "GL14.glBlendFuncSeparate(%s, blendDst, blendSrcAlpha, blendDstAlpha)")).put((Object)32968, (Object)CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("GL_BLEND_DST_RGB", CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.INTEGER, "GL14.glBlendFuncSeparate(blendSrc, %s, blendSrcAlpha, blendDstAlpha)")).put((Object)32971, (Object)CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("GL_BLEND_SRC_ALPHA", CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.INTEGER, "GL14.glBlendFuncSeparate(blendSrc, blendDst, %s, blendDstAlpha)")).put((Object)32970, (Object)CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("GL_BLEND_DST_ALPHA", CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.INTEGER, "GL14.glBlendFuncSeparate(blendSrc, blendDst, blendSrcAlpha, %s)"));
                ImmutableMap.Builder var2_4 = ImmutableMap.builder();
                var2_4.put((Object)3042, (Object)"GL_BLEND").put((Object)3058, (Object)"GL_COLOR_LOGIC_OP").put((Object)2884, (Object)"GL_CULL_FACE").put((Object)2929, (Object)"GL_DEPTH_TEST").put((Object)3024, (Object)"GL_DITHER").put((Object)2848, (Object)"GL_LINE_SMOOTH").put((Object)32823, (Object)"GL_POLYGON_OFFSET_FILL").put((Object)10754, (Object)"GL_POLYGON_OFFSET_LINE").put((Object)10753, (Object)"GL_POLYGON_OFFSET_POINT").put((Object)2881, (Object)"GL_POLYGON_SMOOTH").put((Object)3089, (Object)"GL_SCISSOR_TEST").put((Object)2960, (Object)"GL_STENCIL_TEST").put((Object)32925, (Object)"GL_MULTISAMPLE").put((Object)32926, (Object)"GL_SAMPLE_ALPHA_TO_COVERAGE").put((Object)32927, (Object)"GL_SAMPLE_ALPHA_TO_ONE").put((Object)32928, (Object)"GL_SAMPLE_COVERAGE");
                ImmutableMap.Builder var3_6 = ImmutableMap.builder();
                var3_6.put((Object)3328, (Object)"GL_PACK_SWAP_BYTES").put((Object)3329, (Object)"GL_PACK_LSB_FIRST").put((Object)3330, (Object)"GL_PACK_ROW_LENGTH").put((Object)32876, (Object)"GL_PACK_IMAGE_HEIGHT").put((Object)3332, (Object)"GL_PACK_SKIP_PIXELS").put((Object)3331, (Object)"GL_PACK_SKIP_ROWS").put((Object)32875, (Object)"GL_PACK_SKIP_IMAGES").put((Object)3333, (Object)"GL_PACK_ALIGNMENT").put((Object)3312, (Object)"GL_UNPACK_SWAP_BYTES").put((Object)3313, (Object)"GL_UNPACK_LSB_FIRST").put((Object)3314, (Object)"GL_UNPACK_ROW_LENGTH").put((Object)32878, (Object)"GL_UNPACK_IMAGE_HEIGHT").put((Object)3316, (Object)"GL_UNPACK_SKIP_PIXELS").put((Object)3315, (Object)"GL_UNPACK_SKIP_ROWS").put((Object)32877, (Object)"GL_UNPACK_SKIP_IMAGES").put((Object)3317, (Object)"GL_UNPACK_ALIGNMENT");
                ImmutableMap.Builder var4_7 = ImmutableMap.builder();
                var4_7.put((Object)2978, (Object)CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("GL_VIEWPORT", OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.INTEGER, 4)).put((Object)3088, (Object)CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("GL_SCISSOR_BOX", OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.INTEGER, 4));
                yield new HRIIORRRCCIIHRRIOHOHHIHROCIOHI((Map<Integer, CRRRHIIOROHIIOHRHHHRHOHIHCROHC>)var1_1.build(), (Map<Integer, String>)var2_4.build(), (Map<Integer, String>)var3_6.build(), (Map<Integer, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>)var4_7.build());
            }
            case 2 -> {
                ImmutableMap.Builder var1_2 = ImmutableMap.builder();
                var1_2.put((Object)35725, (Object)CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("GL_CURRENT_PROGRAM", CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.INTEGER, "GL20.glUseProgram(%s)")).put((Object)32777, (Object)CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("GL_BLEND_EQUATION_RGB", CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.INTEGER, "GL20.glBlendEquationSeparate(%s, blendEquationAlpha)")).put((Object)34877, (Object)CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("GL_BLEND_EQUATION_ALPHA", CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.INTEGER, "GL20.glBlendEquationSeparate(blendEquationRgb, %s)"));
                yield new HRIIORRRCCIIHRRIOHOHHIHROCIOHI((Map<Integer, CRRRHIIOROHIIOHRHHHRHOHIHCROHC>)var1_2.build(), Map.of(), Map.of(), Map.of());
            }
            case 3 -> {
                ImmutableMap.Builder var1_3 = ImmutableMap.builder();
                var1_3.put((Object)35097, (Object)CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("GL_SAMPLER_BINDING", CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.INTEGER, "GL33.glBindSampler(0, %s)")).put((Object)34229, (Object)CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("GL_VERTEX_ARRAY_BINDING", CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.INTEGER, "GL30.glBindVertexArray(%s)"));
                ImmutableMap.Builder var2_5 = ImmutableMap.builder();
                var2_5.put((Object)34383, (Object)"GL_DEPTH_CLAMP").put((Object)36281, (Object)"GL_FRAMEBUFFER_SRGB").put((Object)34370, (Object)"GL_PROGRAM_POINT_SIZE").put((Object)35977, (Object)"GL_RASTERIZER_DISCARD").put((Object)36433, (Object)"GL_SAMPLE_MASK");
                yield new HRIIORRRCCIIHRRIOHOHHIHROCIOHI((Map<Integer, CRRRHIIOROHIIOHRHHHRHOHIHCROHC>)var1_3.build(), (Map<Integer, String>)var2_5.build(), Map.of(), Map.of());
            }
            default -> null;
        };
    }

    static {
    }

    static class ICOIIRIRRICCHHCCHRIHCHIROCOOHO {
        private final Map<Integer, Integer> CHHCRHIHRRHIOCOIRORCRICHIHIOOH = new HashMap<Integer, Integer>();
        private final Map<Integer, Boolean> HHOCRHOCHRRHORHCICORCRCRHOCHIC = new HashMap<Integer, Boolean>();
        private final Map<Integer, Integer> CIHHIRIHOHROHRHHIIHHCRICICIRHH = new HashMap<Integer, Integer>();
        private final Map<Integer, Object> RHCOIOOIHCROHROROHIIRIHROOCOIO = new HashMap<Integer, Object>();

        ICOIIRIRRICCHHCCHRIHCHIROCOOHO() {
            super();
        }
    }

    static class HRIIORRRCCIIHRRIOHOHHIHROCIOHI {
        private final Map<Integer, CRRRHIIOROHIIOHRHHHRHOHIHCROHC> RRCIROICIICOCHRHHHIRRRHCHRIROO;
        private final Map<Integer, String> HOOHCRICOHRHHHHIHHOOOHCROCOIHC;
        private final Map<Integer, String> HICRCHCRHIOCOHICOCORRIHHHICHCI;
        private final Map<Integer, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> CRCCOCIHOHRRIHCRROORCCCIICCHCR;

        @Generated
        public HRIIORRRCCIIHRRIOHOHHIHROCIOHI(Map<Integer, CRRRHIIOROHIIOHRHHHRHOHIHCROHC> map, Map<Integer, String> map2, Map<Integer, String> map3, Map<Integer, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> map4) {
            super();
            this.RRCIROICIICOCHRHHHIRRRHCHRIROO = map;
            this.HOOHCRICOHRHHHHIHHOOOHCROCOIHC = map2;
            this.HICRCHCRHIOCOHICOCORRIHHHICHCI = map3;
            this.CRCCOCIHOHRRIHCRROORCCCIICCHCR = map4;
        }
    }

    static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        private final String HIORCIORHORIORIRHIORHROROHRIOI;
        private final OOCOIOIHCHOOHHROIHHRIRHIOCCOHO IRIHIICOHIOHRHHRHHCROCCIOOICOI;
        private final int CCIORCCRHIHCHHCIOCHORORCIRIHHO;

        public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, int n) {
            return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string, oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, n);
        }

        @Generated
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, int n) {
            super();
            this.HIORCIORHORIORIRHIORHROROHRIOI = string;
            this.IRIHIICOHIOHRHHRHHCROCCIOOICOI = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
            this.CCIORCCRHIHCHHCIOCHORORCIRIHHO = n;
        }
    }

    static enum OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
        BOOLEAN("MemoryUtil.memAlloc(%s)", 1, MemoryUtil::memAlloc, (n, buffer) -> com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RCRCOHOIRHIIRIIIOOOHIIHOCIICRI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((int)n, (ByteBuffer)buffer)),
        INTEGER("MemoryUtil.memAllocInt(%s)", 4, MemoryUtil::memAllocInt, (n, buffer) -> com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RCRCOHOIRHIIRIIIOOOHIIHOCIICRI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((int)n, (IntBuffer)buffer)),
        FLOAT("MemoryUtil.memAllocFloat(%s)", 4, MemoryUtil::memAllocFloat, (n, buffer) -> com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RCRCOHOIRHIIRIIIOOOHIIHOCIICRI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((int)n, (FloatBuffer)buffer)),
        DOUBLE("MemoryUtil.memAllocDouble(%s)", 8, MemoryUtil::memAllocDouble, (n, buffer) -> com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RCRCOHOIRHIIRIIIOOOHIIHOCIICRI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((int)n, (DoubleBuffer)buffer));

        private final String method;
        private final int objectSize;
        private final IntFunction<Buffer> createBuffer;
        private final BiConsumer<Integer, Buffer> getData;

        @Generated
        public String getMethod() {
            return this.method;
        }

        @Generated
        public int getObjectSize() {
            return this.objectSize;
        }

        @Generated
        public IntFunction<Buffer> getCreateBuffer() {
            return this.createBuffer;
        }

        @Generated
        public BiConsumer<Integer, Buffer> getGetData() {
            return this.getData;
        }

        @Generated
        private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string2, int n2, IntFunction<Buffer> intFunction, BiConsumer<Integer, Buffer> biConsumer) {
            this.method = string2;
            this.objectSize = n2;
            this.createBuffer = intFunction;
            this.getData = biConsumer;
        }

        static {
        }
    }

    static class CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
        private final String CCCIRORHOCHHCICRHRIRIHCHCOHIOH;
        private final CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC COIICHRHOHIIOCCOCCHOOOCRIOOIIR;
        private final String RCRRCOIRIOHOICRHCIRHIORCOROOII;

        public static CRRRHIIOROHIIOHRHHHRHOHIHCROHC CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC, String string2) {
            return new CRRRHIIOROHIIOHRHHHRHOHIHCROHC(string, cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC, string2);
        }

        @Generated
        public CRRRHIIOROHIIOHRHHHRHOHIHCROHC(String string, CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC, String string2) {
            super();
            this.CCCIRORHOCHHCICRHRIRIHCHCOHIOH = string;
            this.COIICHRHOHIIOCCOCCHOOOCRIOOIIR = cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
            this.RCRRCOIRIOHOICRHCIRHIORCOROOII = string2;
        }
    }

    static enum CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
        BOOLEAN("GL11.glGetBoolean(%s)"),
        INTEGER("GL11.glGetInteger(%s)"),
        DOUBLE("GL11.glGetDouble(%s)"),
        FLOAT("GL11.glGetFloat(%s)"),
        POINTER("GL11.glGetPointer(%s)"),
        STRING("GL11.glGetString(%s)");

        private final String method;

        @Generated
        public String getMethod() {
            return this.method;
        }

        @Generated
        private CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(String string2) {
            this.method = string2;
        }

        static {
        }
    }
}

