/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.protobuf.Message;
import com.lunarclient.apollo.common.location.ApolloLocation;
import com.lunarclient.apollo.module.team.TeamModule;
import com.lunarclient.apollo.network.NetworkTypes;
import com.lunarclient.apollo.team.v1.ResetTeamMembersMessage;
import com.lunarclient.apollo.team.v1.TeamMember;
import com.lunarclient.apollo.team.v1.UpdateTeamMembersMessage;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.COCRHOOHOCCIIRORRHHCRCHOHHCHCI;
import com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.HRIOHIIRHHRHHCRORHHIIIICCRRICC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.IROOICRHIOHHCHCHOCCRCROCRRCOHR;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import net.kyori.adventure.text.Component;

public class HRRIHIOIRHRCOCIHRHIRIHRROCOOHI
extends com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    public HRRIHIOIRHRCOCIHRHIRIHRROCOOHI() {
        super(TeamModule.class);
    }

    @Override
    public Set<Class<? extends Message>> HCHHOIIRCOHHCCRRICOCOIROCOIHCR() {
        return Set.of(UpdateTeamMembersMessage.class);
    }

    @Override
    protected void onEnable() {
        this.HRRHIHOHHOOCICCRRRHCOOHCIIRCIR();
    }

    @Override
    protected void onDisable() {
        this.HRRHIHOHHOOCICCRRRHCOOHCIIRCIR();
    }

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.unpack(UpdateTeamMembersMessage.class).ifPresent(updateTeamMembersMessage -> {
            if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH() == null) {
                return;
            }
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC();
            IROOICRHIOHHCHCHOCCRCROCRRCOHR iROOICRHIOHHCHCHOCCRCROCRRCOHR = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RHOHRROIRIOIIRHHROHHCCHIOORIHO();
            Map map = iROOICRHIOHHCHCHOCCRCROCRRCOHR.HCCHHCIIRHOOIHCHRIHIOOIOOIHOII();
            List<TeamMember> list = updateTeamMembersMessage.getMembersList();
            HashSet<UUID> hashSet = new HashSet<UUID>(list.size());
            UUID uUID = OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH().bridge$getUniqueID();
            for (TeamMember teamMember : list) {
                Object object;
                String string;
                if (!teamMember.hasPlayerUuid()) continue;
                UUID uUID2 = NetworkTypes.fromProtobuf(teamMember.getPlayerUuid());
                OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO)map.get(uUID2);
                if (uUID2.equals(uUID)) {
                    oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OHRIIIRRHCIHROHICRHROCHRRORRRI();
                }
                if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO == null) {
                    oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(uUID2);
                    iROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO);
                }
                if (!(string = teamMember.getAdventureJsonPlayerName()).isEmpty() && (object = com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RCROIRIHIHHHRCHROCHRCCCICCROHR(string)) != null) {
                    oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HHIICHROIRHHCIRCIIOCOOHICCRIOC((Component)object);
                }
                if (teamMember.hasMarkerColor()) {
                    oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(teamMember.getMarkerColor().getColor());
                }
                if (teamMember.hasLocation()) {
                    object = NetworkTypes.fromProtobuf(teamMember.getLocation());
                    COCRHOOHOCCIIRORRHHCRCHOHHCHCI cOCRHOOHOCCIIRORRHHCRCHOHHCHCI = COCRHOOHOCCIIRORRHHCRCHOHHCHCI.COOCOOOHIOOOOCHRIRIRORHOHIOCHR(((ApolloLocation)object).getX(), ((ApolloLocation)object).getY(), ((ApolloLocation)object).getZ());
                    oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.IHCORIRCHCIHRIRHRCCORCIOROORHO(((ApolloLocation)object).getWorld());
                    oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRHICOOOCRHRIIHHOHHCRHICHIHROC(cOCRHOOHOCCIIRORRHHCRCHOHHCHCI);
                } else {
                    oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ORIHHHHHCIIRHCICCRORCRRHRRIRCC();
                }
                hashSet.add(uUID2);
            }
            map.entrySet().stream().filter(entry -> !hashSet.contains(entry.getKey())).forEach(entry -> map.remove(entry.getKey()));
        });
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.unpack(ResetTeamMembersMessage.class).ifPresent(resetTeamMembersMessage -> this.HRRHIHOHHOOCICCRRRHCOOHCIIRCIR());
    }

    private void HRRHIHOHHOOCICCRRRHCOOHCIIRCIR() {
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC().RHOHRROIRIOIIRHHROHHCCHIOORIHO().clear();
    }
}

