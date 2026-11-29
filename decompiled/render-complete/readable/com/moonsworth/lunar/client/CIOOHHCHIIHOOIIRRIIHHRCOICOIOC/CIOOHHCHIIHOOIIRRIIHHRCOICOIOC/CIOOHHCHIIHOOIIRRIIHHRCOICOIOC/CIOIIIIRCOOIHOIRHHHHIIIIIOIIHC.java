/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.protobuf.Message;
import com.lunarclient.apollo.chat.v1.DisplayLiveChatMessageMessage;
import com.lunarclient.apollo.chat.v1.RemoveLiveChatMessageMessage;
import com.lunarclient.apollo.module.chat.ChatModule;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CCIHRCIHIIRIRCCRORROORHRRRICCC;
import com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.util.Set;
import net.kyori.adventure.text.Component;

public class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
extends CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC() {
        super(ChatModule.class);
    }

    @Override
    public Set<Class<? extends Message>> HCHHOIIRCOHHCCRRICOCOIROCOIHCR() {
        return Set.of(DisplayLiveChatMessageMessage.class, RemoveLiveChatMessageMessage.class);
    }

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.unpack(DisplayLiveChatMessageMessage.class).ifPresent(displayLiveChatMessageMessage -> {
            Component component = com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RCROIRIHIHHHRCHROCHRCCCICCROHR(displayLiveChatMessageMessage.getAdventureJsonLines());
            if (component == null) {
                return;
            }
            CCIHRCIHIIRIRCCRORROORHRRRICCC cCIHRCIHIIRIRCCRORROORHRRRICCC = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getGuiIngame().bridge$getChatGUI();
            int n = displayLiveChatMessageMessage.getMessageId();
            cCIHRCIHIIRIRCCRORROORHRRRICCC.bridge$deleteMessageByLunarId(n, true);
            cCIHRCIHIIRIRCCRORROORHRRRICCC.bridge$addMessageWithLunarId(ICOIIRIRRICCHHCCHRIHCHIROCOOHO.asBridge(component), n, true);
        });
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.unpack(RemoveLiveChatMessageMessage.class).ifPresent(removeLiveChatMessageMessage -> OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getGuiIngame().bridge$getChatGUI().bridge$deleteMessageByLunarId(removeLiveChatMessageMessage.getMessageId(), true));
    }
}

