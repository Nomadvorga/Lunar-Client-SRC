/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.RHRIIIOICIOOICOHOIHHIIRORHORIR;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.util.Optional;
import org.jetbrains.annotations.NotNull;

public class RRHICHRIRRRCORIIIOICHIOIROCCRO
implements CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<RHRIIIOICIOOICOHOIHHIIRORHORIR, RHRIIIOICIOOICOHOIHHIIRORHORIR> {
    public RRHICHRIRRRCORIIIOICHIOIROCCRO() {
        super();
    }

    @Override
    @NotNull
    public String IRIIOOCCOIICIHORIOCRCOIIHHCHHI() {
        return "nether_brick";
    }

    public boolean OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(@NotNull RHRIIIOICIOOICOHOIHHIIRORHORIR rHRIIIOICIOOICOHOIHHIIRORHORIR) {
        String string = rHRIIIOICIOOICOHOIHHIIRORHORIR.bridge$getItemRegistryName();
        return "minecraft:nether_bricks".equals(string) || "minecraft:red_nether_bricks".equals(string) || "minecraft:nether_brick".equals(string) || "minecraft:netherbrick".equals(string) || "minecraft:red_nether_brick".equals(string);
    }

    @NotNull
    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC RHRIIIOICIOOICOHOIHHIIRORHORIR(@NotNull RHRIIIOICIOOICOHOIHHIIRORHORIR rHRIIIOICIOOICOHOIHHIIRORHORIR) {
        String string = rHRIIIOICIOOICOHOIHHIIRORHORIR.bridge$getItemRegistryName();
        if ("minecraft:red_nether_bricks".equals(string) || "minecraft:red_nether_brick".equals(string)) {
            return CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.IHRHRICROCIOROHHHOHIIOIIRIRCRI("red");
        }
        if ("minecraft:nether_bricks".equals(string) || OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION <= 5 && "minecraft:nether_brick".equals(string)) {
            return CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.IHRHRICROCIOROHHHOHIIOIIRIRCRI("block");
        }
        if ("minecraft:netherbrick".equals(string) || OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION > 5 && "minecraft:nether_brick".equals(string)) {
            return CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.IHRHRICROCIOROHHHOHIIOIIRIRCRI("item");
        }
        return CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OOCIHOHHCOOOOHCHIIIIRCCOIIRCOR();
    }

    @Override
    public Optional<RHRIIIOICIOOICOHOIHHIIRORHORIR> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(@NotNull CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC) {
        String string = switch (cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OOIRCCIIOCCHHRIICOOIIIOHIHCRIH("block")) {
            case "red" -> {
                if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION > 5) {
                    yield "minecraft:red_nether_bricks";
                }
                yield "minecraft:red_nether_brick";
            }
            case "block" -> {
                if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION > 5) {
                    yield "minecraft:nether_bricks";
                }
                yield "minecraft:nether_brick";
            }
            case "item" -> {
                if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION > 5) {
                    yield "minecraft:nether_brick";
                }
                yield "minecraft:netherbrick";
            }
            default -> "";
        };
        return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RHICOHHOOOORRICHCHCCOICIORCCHO(string);
    }

    @Override
    @NotNull
    public /* synthetic */ CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC HRHHIHCRCCIORIOOIIHROOIIRHIOHH(@NotNull Object object) {
        return this.RHRIIIOICIOOICOHOIHHIIRORHORIR((RHRIIIOICIOOICOHOIHHIIRORHORIR)object);
    }

    @Override
    public /* synthetic */ boolean RCORHCHCCORHIOICHIHCOOHHHOOHHH(@NotNull Object object) {
        return this.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR((RHRIIIOICIOOICOHOIHHIIRORHORIR)object);
    }
}

