/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.CORCRIRHROCICICHRHCIRCIHRHCIIO;

import com.google.common.collect.ImmutableList;
import com.google.gson.JsonArray;
import com.google.gson.JsonParser;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.util.JsonFormat;
import com.lunarclient.gameipc.promotion.v1.PromotionType;
import com.lunarclient.websocket.promotion.v1.PendingReward;
import com.lunarclient.websocket.promotion.v1.PendingRewardType;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import lombok.Generated;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
extends OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<PromotionType>
implements CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    private final CRRRHIIOROHIIOHRHHHRHOHIHCROHC RCRRCIHRCHOCICOOHHROHIRICICHIH = new CRRRHIIOROHIIOHRHHHRHOHIHCROHC();
    private List<PendingReward> CICHCHHCCCCIOCOHCCROORHRICRCHR = ImmutableList.of();
    private List<PromotionType> HRCRRCHOORORRHRCHICICRHCCCHRIO = ImmutableList.of();

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super();
    }

    @Override
    protected Set<PromotionType> ROIOOIHCHOICRHIOIICRIIHCOCCORR() {
        return new HashSet<PromotionType>();
    }

    public void CHHHHCHIOOOCICOIIRCORCIHCRCOII(List<PendingReward> list) {
        if (!com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.PENDING_REWARDS.isEnabled()) {
            return;
        }
        this.CICHCHHCCCCIOCOHCCROORHRICRCHR = list;
        JsonArray jsonArray = new JsonArray();
        JsonFormat.Printer printer = JsonFormat.printer();
        for (PendingReward pendingReward : list) {
            try {
                String string = printer.print(pendingReward);
                jsonArray.add(JsonParser.parseString(string));
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw new RuntimeException(invalidProtocolBufferException);
            }
        }
        this.RCRRCIHRCHOCICOOHHROHIRICICHIH.CRIHCRIRROOHHOHCCHOCIICHHIRRHR("pendingRewards", jsonArray);
    }

    public void IICCRHRCRICCROHHHHHIOHIHICHCRH(List<PromotionType> list) {
        this.HRCRRCHOORORRHRCHICICRHCCCHRIO.forEach(this.IROOOHHROICCHORCICOCRCORHIRROH()::remove);
        this.HRCRRCHOORORRHRCHICICRHCCCHRIO = list;
        this.HRCRRCHOORORRHRCHICICRHCCCHRIO.forEach(this.IROOOHHROICCHORCICOCRCORHIRROH()::add);
        this.ORIHCRHORHRROOIIOOHRHRCOCOOORI();
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(PendingRewardType pendingRewardType) {
        ArrayList<PendingReward> arrayList = new ArrayList<PendingReward>(List.copyOf(this.CICHCHHCCCCIOCOHCCROORHRICRCHR));
        arrayList.removeIf(pendingReward -> pendingReward.getType() == pendingRewardType);
        this.CHHHHCHIOOOCICOIIRCORCIHCRCOII(arrayList);
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(PromotionType promotionType) {
        if (!com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.GAME_PROMOTION_CTA.isEnabled()) {
            return;
        }
        this.IROOOHHROICCHORCICOCRCORHIRROH().add(promotionType);
        this.ORIHCRHORHRROOIIOOHRHRCOCOOORI();
    }

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(PromotionType promotionType) {
        this.IROOOHHROICCHORCICOCRCORHIRROH().remove(promotionType);
        this.ORIHCRHORHRROOIIOOHRHRCOCOOORI();
    }

    private void ORIHCRHORHRROOIIOOHRHRCOCOOORI() {
        JsonArray jsonArray = new JsonArray();
        for (PromotionType promotionType : this.IROOOHHROICCHORCICOCRCORHIRROH()) {
            jsonArray.add(promotionType.name());
        }
        this.RCRRCIHRCHOCICOOHHROHIRICICHIH.CRIHCRIRROOHHOHCCHOCIICHHIRRHR("promotions", jsonArray);
    }

    @Override
    @Generated
    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC OIHORHCRHIIHROHCIHIIIICCRIOORI() {
        return this.RCRRCIHRCHOCICOOHHROHIRICICHIH;
    }

    @Generated
    public List<PendingReward> COHCIRRRROHRHOOCCHRCIOOICICOCC() {
        return this.CICHCHHCCCCIOCOHCCROORHRICRCHR;
    }
}

