/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.OOOIOHCCCRHHIIRHHIORRIOIRORICO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HRIOHIIRHHRHHCRORHHIIIICCRRICC;
import lombok.Generated;

public enum CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    NONE(-1, -1.0f, -1, null, ""),
    E(0, 0.3f, 600, null, "Entrance"),
    F1(1, 0.3f, 600, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.pos(-72, 146, -40), "Floor One"),
    F2(2, 0.4f, 600, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.pos(-40, 99, -40), "Floor Two"),
    F3(3, 0.5f, 600, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.pos(-40, 118, -40), "Floor Three"),
    F4(4, 0.6f, 720, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.pos(-40, 112, -40), "Floor Four"),
    F5(5, 0.7f, 600, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.pos(-40, 112, -8), "Floor Five"),
    F6(6, 0.85f, 720, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.pos(-40, 110, -8), "Floor Six"),
    F7(7, 1.0f, 840, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.pos(-8, 254, -8), "Floor Seven"),
    M1(1, 1.0f, 480, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.pos(-72, 146, -40), "Master Floor One"),
    M2(2, 1.0f, 480, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.pos(-40, 99, -40), "Master Floor Two"),
    M3(3, 1.0f, 480, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.pos(-40, 118, -40), "Master Floor Three"),
    M4(4, 1.0f, 480, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.pos(-40, 112, -40), "Master Floor Four"),
    M5(5, 1.0f, 480, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.pos(-40, 112, -8), "Master Floor Five"),
    M6(6, 1.0f, 600, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.pos(-40, 110, -8), "Master Floor Six"),
    M7(7, 1.0f, 840, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.pos(-8, 254, -8), "Master Floor Seven");

    final private int number;
    final private float requiredSecretPercentage;
    final private int timeLimit;
    final private HRIOHIIRHHRHHCRORHHIIIICCRRICC bossRoomPos;
    final private String prettyName;

    private static HRIOHIIRHHRHHCRORHHIIIICCRRICC pos(int n, int n2, int n3) {
        return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(n, n2, n3);
    }

    public static String getBossMessage(int n) {
        return switch (n) {
            case 1 -> "[BOSS] Bonzo: Gratz for making it this far, but I'm basically unbeatable.";
            case 2 -> "[BOSS] Scarf: This is where the journey ends for you, Adventurers.";
            case 3 -> "[BOSS] The Professor: I was burdened with terrible news recently...";
            case 4 -> "[BOSS] Thorn: Welcome Adventurers! I am Thorn, the Spirit! And host of the Vegan Trials!";
            case 5 -> "[BOSS] Livid: Welcome, you've arrived right on time. I am Livid, the Master of Shadows.";
            case 6 -> "[BOSS] Sadan: So you made it all the way here... Now you wish to defy me? Sadan?!";
            case 7 -> "[BOSS] Maxor: WELL! WELL! WELL! LOOK WHO'S HERE!";
            default -> throw new IllegalArgumentException("not a valid floor number");
        };
    }

    @Generated
    public int getNumber() {
        return this.number;
    }

    @Generated
    public float getRequiredSecretPercentage() {
        return this.requiredSecretPercentage;
    }

    @Generated
    public int getTimeLimit() {
        return this.timeLimit;
    }

    @Generated
    public HRIOHIIRHHRHHCRORHHIIIICCRRICC getBossRoomPos() {
        return this.bossRoomPos;
    }

    @Generated
    public String getPrettyName() {
        return this.prettyName;
    }

    @Generated
    private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(int n2, float f, int n3, HRIOHIIRHHRHHCRORHHIIIICCRRICC hRIOHIIRHHRHHCRORHHIIIICCRRICC, String string2) {
        this.number = n2;
        this.requiredSecretPercentage = f;
        this.timeLimit = n3;
        this.bossRoomPos = hRIOHIIRHHRHHCRORHHIIIICCRRICC;
        this.prettyName = string2;
    }

    static {
    }
}

