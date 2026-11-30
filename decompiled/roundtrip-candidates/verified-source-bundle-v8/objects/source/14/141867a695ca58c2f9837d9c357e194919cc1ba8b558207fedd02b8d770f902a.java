/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.zip.Inflater;

public class CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
    private static final String[] OCHIOIOHIIORRHCHCRHOHCCIHIRRRO = new String[]{"Waypoint", "Unnamed group", "mc.hypixel.net", "SKYBLOCK", "Singleplayer", "Multiplayer", "Supplies", "Build Ballista", "Fuel Ballista", "Killed", "P5", "BLOOD_OPEN", "BLOOD_CLEAR", "F1_BONZO_1_KILLED", "F1_BONZO_2_KILLED", "F2_SCARF_FREED", "F2_SCARF_KILLED", "F3_BOSS_ENTERED", "F3_PROFESSOR_FREED", "F3_PROFESSOR_1_KILLED", "F3_PROFESSOR_2_KILLED", "F4_THORN_ENTERED", "F4_THORN_KILLED", "F5_LIVID_ENTERED", "F5_LIVID_KILLED", "F6_ENTRY", "F6_TERRACOTTA", "F6_GIANTS", "F6_SADAN", "F7_ENTRY", "F7_PHASE1", "F7_PHASE2", "F7_PHASE3", "F7_PHASE4", "F7_PHASE5"};
    private static final String CCIHOIIOIOIHCOOICOCHROOHHRICCC = String.join((CharSequence)"", OCHIOIOHIIORRHCHCRHOHCCIHIRRRO);
    private final CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OOHIIHICRIROIIOIHRCCIORRHRCOHR;
    private final String string;

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        super();
        this.OOHIIHICRIROIIOIHRCCIORRHRCOHR = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
        boolean bl = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.readBool();
        int n = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.readInt();
        byte[] byArray = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RHCOROCOCRHCCOHCOHOROIIIRIHCII(n);
        this.string = bl ? this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(byArray) : StandardCharsets.UTF_8.decode(ByteBuffer.wrap(byArray)).toString();
    }

    private String ICOIIRIRRICCHHCCHRIHCHIROCOOHO(byte[] byArray) {
        int n;
        Inflater inflater = new Inflater();
        inflater.setInput(byArray);
        byte[] byArray2 = new byte[1024];
        byte[] byArray3 = new byte[]{};
        do {
            n = inflater.inflate(byArray2, 0, byArray2.length);
            byArray3 = Arrays.copyOf(byArray3, byArray3.length + n);
            System.arraycopy(byArray2, 0, byArray3, byArray3.length - n, n);
        } while (n >= byArray2.length);
        return StandardCharsets.UTF_8.decode(ByteBuffer.wrap(byArray3)).toString();
    }

    public String readString() {
        boolean bl = this.OOHIIHICRIROIIOIHRCCIORRHRCOHR.readBool();
        long l = this.OOHIIHICRIROIIOIHRCCIORRHRCOHR.HRRHCOCRHRHHOCOOIOCCROOHIHIRCO();
        long l2 = this.OOHIIHICRIROIIOIHRCCIORRHRCOHR.HRRHCOCRHRHHOCOOIOCCROOHIHIRCO();
        if (bl) {
            return CCIHOIIOIOIHCOOICOCHROOHHRICCC.substring((int)l, (int)(l + l2));
        }
        return this.string.substring((int)l, (int)(l + l2));
    }

    static {
    }
}

