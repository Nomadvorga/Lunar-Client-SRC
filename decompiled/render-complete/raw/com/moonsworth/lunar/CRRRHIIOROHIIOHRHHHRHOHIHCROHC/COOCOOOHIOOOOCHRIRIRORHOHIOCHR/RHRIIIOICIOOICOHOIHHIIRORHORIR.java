/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COOCOOOHIOOOOCHRIRIRORHOHIOCHR;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.CRHICOOOCRHRIIHHOHHCRHICHIHROC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.function.BiPredicate;
import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.Nullable;

public interface RHRIIIOICIOOICOHOIHHIIRORHORIR
extends com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    public String bridge$getRawDisplayName();

    public boolean bridge$hasCustomLore();

    public OOOIOHCCCRHHIIRHHIORRIOIRORICO bridge$getItem();

    public void bridge$setStackSize(int var1);

    public int bridge$getMaxDamage();

    public boolean bridge$isItemDamaged();

    public int bridge$getItemDamage();

    @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=6)
    public double bridge$getAttackDamage();

    public void bridge$setCustomModelData(int var1);

    public int bridge$getCustomModelData();

    public int bridge$getStackSize();

    public int bridge$getMaxStackSize();

    public boolean bridge$isItemStackDamageableNoUnbr();

    public int bridge$getRepairCost();

    public boolean bridge$hasDisplayName();

    public boolean bridge$isItemStackDamageable();

    public void bridge$clearCustomName();

    public void bridge$setItemDamage(int var1);

    public void bridge$setStackDisplayName(Component var1);

    @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=5)
    public void bridge$setLore(List<Component> var1);

    public RHRIIIOICIOOICOHOIHHIIRORHORIR bridge$copy();

    public void bridge$setRepairCost(int var1);

    public Map<com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC, Integer> bridge$getEnchantments();

    public void bridge$setEnchantments(Map<com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC, Integer> var1);

    public void bridge$setProfile(@Nullable UUID var1, String var2, String var3);

    @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=6)
    public void bridge$setPotionEffects(List<com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> var1);

    @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=5)
    public void bridge$setArmorColor(int var1);

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC bridge$getItemUseAction();

    public int bridge$getMaxItemUseDuration();

    public boolean bridge$areItemsEqual(RHRIIIOICIOOICOHOIHHIIRORHORIR var1);

    public boolean bridge$areItemsEqual(RHRIIIOICIOOICOHOIHHIIRORHORIR var1, BiPredicate<RHRIIIOICIOOICOHOIHHIIRORHORIR, RHRIIIOICIOOICOHOIHHIIRORHORIR> var2);

    public String bridge$getUnlocalizedName();

    public List<String> bridge$getTooltip(CRRRHIIOROHIIOHRHHHRHOHIHCROHC var1, boolean var2);

    public List<Component> bridge$getTooltipComponents(CRRRHIIOROHIIOHRHHHRHOHIHCROHC var1, boolean var2);

    public void bridge$setTagCompound(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var1);

    public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO bridge$getTagCompound();

    public Optional<com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> bridge$saveTagCompound();

    @Nullable
    default public <T> T bridge$getDataComponent(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<T> oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        return oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.bridge$get(this);
    }

    public boolean bridge$isItemEnchanted();

    public boolean bridge$hasFoil();

    public Optional<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> bridge$getFood();

    @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(max=25)
    public Optional<CRHICOOOCRHRIIHHOHHCRHICHIHROC> bridge$getMaterial();

    public Optional<String> bridge$getBannerColor();

    @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=1, max=5)
    public void bridge$setBannerColor(String var1);

    public boolean bridge$isItemEqual(RHRIIIOICIOOICOHOIHHIIRORHORIR var1);

    @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=33)
    public void bridge$setSkyBlockExtraAttributes(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var1);

    @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=33)
    public void bridge$sbHideTooltipComponents();

    public boolean bridge$isItemCubeBlock();

    public boolean bridge$isItemSplashPotion();

    public static enum CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        NONE,
        EAT,
        DRINK,
        BLOCK,
        BOW,
        SPEAR,
        CROSSBOW,
        SPYGLASS,
        TOOT_HORN,
        BRUSH,
        BUNDLE,
        TRIDENT;


        private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        }

        static {
        }
    }
}

