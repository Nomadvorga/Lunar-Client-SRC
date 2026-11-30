/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.protobuf.Message;
import com.lunarclient.apollo.common.icon.AdvancedResourceLocationIcon;
import com.lunarclient.apollo.common.icon.Icon;
import com.lunarclient.apollo.common.icon.ItemStackIcon;
import com.lunarclient.apollo.common.icon.SimpleResourceLocationIcon;
import com.lunarclient.apollo.common.profile.Profile;
import com.lunarclient.apollo.cooldown.v1.CooldownStyle;
import com.lunarclient.apollo.cooldown.v1.DisplayCooldownMessage;
import com.lunarclient.apollo.cooldown.v1.RemoveCooldownMessage;
import com.lunarclient.apollo.cooldown.v1.ResetCooldownsMessage;
import com.lunarclient.apollo.module.cooldown.CooldownModule;
import com.lunarclient.apollo.network.NetworkTypes;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.RHRIIIOICIOOICOHOIHHIIRORHORIR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import java.util.Locale;
import java.util.Set;

public class OOOIOHCCCRHHIIRHHIORRIOIRORICO
extends CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    public OOOIOHCCCRHHIIRHHIORRIOIRORICO() {
        super(CooldownModule.class);
    }

    @Override
    public Set<Class<? extends Message>> HCHHOIIRCOHHCCRRICOCOIROCOIHCR() {
        return Set.of(DisplayCooldownMessage.class, RemoveCooldownMessage.class, ResetCooldownsMessage.class);
    }

    @Override
    protected void onEnable() {
        CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IOHHHOCOCIIRIHRHRIRRHOCRHCIHHO();
    }

    @Override
    protected void onDisable() {
        CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IOHHHOCOCIIRIHRHRIRRHOCRHCIHHO();
    }

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.unpack(DisplayCooldownMessage.class).ifPresent(displayCooldownMessage -> {
            if (!displayCooldownMessage.hasIcon()) {
                return;
            }
            String string = displayCooldownMessage.getName();
            long l = NetworkTypes.fromProtobuf(displayCooldownMessage.getDuration()).toMillis();
            Icon icon = NetworkTypes.fromProtobuf(displayCooldownMessage.getIcon());
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string, l, icon, displayCooldownMessage.hasStyle() ? displayCooldownMessage.getStyle() : null);
        });
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.unpack(RemoveCooldownMessage.class).ifPresent(removeCooldownMessage -> CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CHRRHRRRCCCHRCCIHCICCCIHCIRICC(removeCooldownMessage.getName()));
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.unpack(ResetCooldownsMessage.class).ifPresent(resetCooldownsMessage -> CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IOHHHOCOCIIRIHRHRIRRHOCRHCIHHO());
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, long l, Icon icon, CooldownStyle cooldownStyle) {
        HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR;
        if (icon instanceof ItemStackIcon) {
            RHRIIIOICIOOICOHOIHHIIRORHORIR rHRIIIOICIOOICOHOIHHIIRORHORIR;
            ItemStackIcon itemStackIcon = (ItemStackIcon)icon;
            String string2 = itemStackIcon.getItemName();
            RHRIIIOICIOOICOHOIHHIIRORHORIR rHRIIIOICIOOICOHOIHHIIRORHORIR2 = rHRIIIOICIOOICOHOIHHIIRORHORIR = string2.isEmpty() ? CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OCHHHHHRIHRHHOORORCIHOOOIOHIRC(itemStackIcon.getItemId()) : CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRICHRORCCRRRCRIHIRIICHOOORHCI(string2.toLowerCase());
            if (rHRIIIOICIOOICOHOIHHIIRORHORIR == null) {
                com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COOCOOOHIOOOOCHRIRIRORHOHIOCHR(string2.isEmpty() ? Integer.valueOf(itemStackIcon.getItemId()) : string2.toLowerCase(Locale.ENGLISH));
                return;
            }
            rHRIIIOICIOOICOHOIHHIIRORHORIR.bridge$setCustomModelData(itemStackIcon.getCustomModelData());
            Profile profile = itemStackIcon.getProfile();
            if (profile != null && rHRIIIOICIOOICOHOIHHIIRORHORIR.bridge$getItem().bridge$isItemSkull()) {
                rHRIIIOICIOOICOHOIHHIIRORHORIR.bridge$setProfile(profile.getId(), profile.getTexture(), profile.getSignature());
            }
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(string, l, rHRIIIOICIOOICOHOIHHIIRORHORIR, cooldownStyle));
            return;
        }
        String string3 = null;
        if (icon instanceof AdvancedResourceLocationIcon) {
            AdvancedResourceLocationIcon advancedResourceLocationIcon = (AdvancedResourceLocationIcon)icon;
            string3 = advancedResourceLocationIcon.getResourceLocation();
        } else if (icon instanceof SimpleResourceLocationIcon) {
            SimpleResourceLocationIcon simpleResourceLocationIcon = (SimpleResourceLocationIcon)icon;
            string3 = simpleResourceLocationIcon.getResourceLocation();
        }
        if (string3 == null) {
            com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(null, string3);
            return;
        }
        try {
            hHHIHHHCCHIORIOORIHOICHOORCOOR = HHHIHHHCCHIORIOORIHOICHOORCOOR.create(string3);
        }
        catch (Exception exception) {
            com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(exception, string3);
            return;
        }
        CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(new com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string, l, hHHIHHHCCHIORIOORIHOICHOORCOOR, icon, cooldownStyle));
    }
}

