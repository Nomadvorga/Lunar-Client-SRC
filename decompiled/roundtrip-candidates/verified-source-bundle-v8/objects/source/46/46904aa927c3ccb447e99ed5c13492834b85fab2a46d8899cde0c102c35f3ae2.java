/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.BiMap
 *  com.google.common.collect.ImmutableBiMap$Builder
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.google.common.collect.BiMap;
import com.google.common.collect.ImmutableBiMap;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.RHRIIIOICIOOICOHOIHHIIRORHORIR;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.util.Optional;
import org.jetbrains.annotations.NotNull;

public class COOCOOOHIOOOOCHRIRIRORHOHIOCHR
implements CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<RHRIIIOICIOOICOHOIHHIIRORHORIR, RHRIIIOICIOOICOHOIHHIIRORHORIR> {
    private static final BiMap<Integer, String> CCCHIRHHICIOORRORHCHHCOCHRHCIH = new ImmutableBiMap.Builder().put((Object)1, (Object)"item").put((Object)2, (Object)"experience_orb").put((Object)3, (Object)"area_effect_cloud").put((Object)4, (Object)"elder_guardian").put((Object)5, (Object)"wither_skeleton").put((Object)6, (Object)"stray").put((Object)7, (Object)"egg").put((Object)8, (Object)"leash_knot").put((Object)9, (Object)"painting").put((Object)10, (Object)"arrow").put((Object)11, (Object)"snowball").put((Object)12, (Object)"fireball").put((Object)13, (Object)"small_fireball").put((Object)14, (Object)"ender_pearl").put((Object)15, (Object)"eye_of_ender").put((Object)16, (Object)"potion").put((Object)17, (Object)"experience_bottle").put((Object)18, (Object)"item_frame").put((Object)19, (Object)"wither_skull").put((Object)20, (Object)"tnt").put((Object)21, (Object)"falling_block").put((Object)22, (Object)"firework_rocket").put((Object)23, (Object)"husk").put((Object)24, (Object)"spectral_arrow").put((Object)25, (Object)"shulker_bullet").put((Object)26, (Object)"dragon_fireball").put((Object)27, (Object)"zombie_villager").put((Object)28, (Object)"skeleton_horse").put((Object)29, (Object)"zombie_horse").put((Object)30, (Object)"armor_stand").put((Object)31, (Object)"donkey").put((Object)32, (Object)"mule").put((Object)33, (Object)"evoker_fangs").put((Object)34, (Object)"evoker").put((Object)35, (Object)"vex").put((Object)36, (Object)"vindicator").put((Object)37, (Object)"illusioner").put((Object)40, (Object)"command_block_minecart").put((Object)41, (Object)"null").put((Object)42, (Object)"minecart").put((Object)43, (Object)"chest_minecart").put((Object)44, (Object)"furnace_minecart").put((Object)45, (Object)"tnt_minecart").put((Object)46, (Object)"hopper_minecart").put((Object)47, (Object)"spawner_minecart").put((Object)50, (Object)"creeper").put((Object)51, (Object)"skeleton").put((Object)52, (Object)"spider").put((Object)53, (Object)"giant").put((Object)54, (Object)"zombie").put((Object)55, (Object)"slime").put((Object)56, (Object)"ghast").put((Object)57, (Object)"zombified_piglin").put((Object)58, (Object)"enderman").put((Object)59, (Object)"cave_spider").put((Object)60, (Object)"silverfish").put((Object)61, (Object)"blaze").put((Object)62, (Object)"magma_cube").put((Object)63, (Object)"ender_dragon").put((Object)64, (Object)"wither").put((Object)65, (Object)"bat").put((Object)66, (Object)"witch").put((Object)67, (Object)"endermite").put((Object)68, (Object)"guardian").put((Object)69, (Object)"shulker").put((Object)90, (Object)"pig").put((Object)91, (Object)"sheep").put((Object)92, (Object)"cow").put((Object)93, (Object)"chicken").put((Object)94, (Object)"squid").put((Object)95, (Object)"wolf").put((Object)96, (Object)"mooshroom").put((Object)97, (Object)"snow_golem").put((Object)98, (Object)"ocelot").put((Object)99, (Object)"iron_golem").put((Object)100, (Object)"horse").put((Object)101, (Object)"rabbit").put((Object)102, (Object)"polar_bear").put((Object)103, (Object)"llama").put((Object)104, (Object)"llama_spit").put((Object)105, (Object)"parrot").put((Object)120, (Object)"villager").put((Object)200, (Object)"end_crystal").build();

    public COOCOOOHIOOOOCHRIRIRORHOHIOCHR() {
        super();
    }

    @Override
    @NotNull
    public String IRIIOOCCOIICIHORIOCRCOIIHHCHHI() {
        return "spawn_eggs";
    }

    public boolean OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(@NotNull RHRIIIOICIOOICOHOIHHIIRORHORIR rHRIIIOICIOOICOHOIHHIIRORHORIR) {
        String string = rHRIIIOICIOOICOHOIHHIIRORHORIR.bridge$getItemRegistryName();
        return "minecraft:spawn_egg".equals(string) || "minecraft:monster_egg".equals(string) || string.endsWith("_spawn_egg");
    }

    @NotNull
    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC RHRIIIOICIOOICOHOIHHIIRORHORIR(@NotNull RHRIIIOICIOOICOHOIHHIIRORHORIR rHRIIIOICIOOICOHOIHHIIRORHORIR) {
        if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION > 5) {
            return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(rHRIIIOICIOOICOHOIHHIIRORHORIR).map(string -> CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.IHRHRICROCIOROHHHOHIIOIIRIRCRI(string.replace("_spawn_egg", ""))).orElse(CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OOCIHOHHCOOOOHCHIIIIRCCOIIRCOR());
        }
        if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION == 5) {
            String string2;
            com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = rHRIIIOICIOOICOHOIHHIIRORHORIR.bridge$getTagCompound();
            if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO != null && oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.bridge$contains("EntityTag", 10) && (string2 = (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.bridge$getCompoundTag("EntityTag")).bridge$getString("id")) != null) {
                int n = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHRHCHRCRHRRHICOCRRCOROHIOCHOO().bridge$getEntityId(string2);
                return CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.IHRHRICROCIOROHHHOHIIOIIRIRCRI((String)CCCHIRHHICIOORRORHCHHCOCHRHCIH.get((Object)n));
            }
        } else {
            int n = rHRIIIOICIOOICOHOIHHIIRORHORIR.bridge$getItemDamage();
            return CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.IHRHRICROCIOROHHHOHIIOIIRIRCRI((String)CCCHIRHHICIOORRORHCHHCOCHRHCIH.get((Object)n));
        }
        return CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OOCIHOHHCOOOOHCHIIIIRCCOIIRCOR();
    }

    @Override
    public Optional<RHRIIIOICIOOICOHOIHHIIRORHORIR> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(@NotNull CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC) {
        if (cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.isEmpty()) {
            return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RHICOHHOOOORRICHCHCCOICIORCCHO("minecraft:spawn_egg");
        }
        if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION > 5) {
            return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RHICOHHOOOORRICHCHCCOICIORCCHO("minecraft:" + cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.value() + "_spawn_egg");
        }
        RHRIIIOICIOOICOHOIHHIIRORHORIR rHRIIIOICIOOICOHOIHHIIRORHORIR = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.IOORCIHOHCHHHIIIIHHIHRHORICOCR("minecraft:spawn_egg");
        if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION == 5) {
            com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().CROCIIIIHCOHCRHOOCIHCOCRIOHOIR();
            com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2 = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().CROCIIIIHCOHCRHOOCIHCOCRIOHOIR();
            oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2.bridge$putString("id", "minecraft:" + cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.value());
            oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.bridge$putCompound("EntityTag", oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2);
            rHRIIIOICIOOICOHOIHHIIRORHORIR.bridge$setTagCompound(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO);
        } else {
            Integer n = (Integer)CCCHIRHHICIOORRORHCHHCOCHRHCIH.inverse().get((Object)cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.value());
            if (n != null) {
                rHRIIIOICIOOICOHOIHHIIRORHORIR.bridge$setItemDamage(n);
            }
        }
        return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.COOCOOOHIOOOOCHRIRIRORHOHIOCHR(rHRIIIOICIOOICOHOIHHIIRORHORIR);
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

    static {
    }
}

