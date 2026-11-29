/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  io.netty.handler.codec.DecoderException
 */
package com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.google.common.collect.Maps;
import com.google.protobuf.ByteString;
import com.google.protobuf.Message;
import com.google.protobuf.ProtocolStringList;
import com.lunarclient.apollo.module.transfer.TransferModule;
import com.lunarclient.apollo.transfer.v1.PingData;
import com.lunarclient.apollo.transfer.v1.PingRequest;
import com.lunarclient.apollo.transfer.v1.PingResponse;
import com.lunarclient.apollo.transfer.v1.TransferRequest;
import com.lunarclient.apollo.transfer.v1.TransferResponse;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI;
import com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.COIRICIRIIORIRCORHOHICHOHHHRHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RRHICHRIRRRCORIIIOICHIOIROCCRO.CCIHRCIHIIRIRCCRORROORHRRRICCC;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RRHICHRIRRRCORIIIOICHIOIROCCRO.OICHIRCRICRRCCOCCIRIIOCOOHOHCR;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import io.netty.handler.codec.DecoderException;
import java.net.InetAddress;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ForkJoinPool;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
extends CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
implements CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    private static final ExecutorService CROHCIIICHIRICIHORRHHCICHOHHRR = Executors.newSingleThreadExecutor();
    private final Map<ByteString, Map<String, CRRRHIIOROHIIOHRHHHRHOHIHCROHC>> RHOIOCIROICIOCIROOOOIHRROOHRCO = Maps.newConcurrentMap();
    private ICOIIRIRRICCHHCCHRIHCHIROCOOHO RHRHOIHRIROHCHCIOIRHOHHIRIROCH;

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
        super(TransferModule.class);
        this.handle(OICHIRCRICRRCCOCCIRIIOCOOHOHCR.class, this::CRRRHIIOROHIIOHRHHHRHOHIHCROHC);
        if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION >= 7) {
            this.handle(CCIHRCIHIIRIRCCRORROORHRRRICCC.class, this::CRRRHIIOROHIIOHRHHHRHOHIHCROHC);
        }
    }

    @Override
    public Set<Class<? extends Message>> HCHHOIIRCOHHCCRRICOCOIROCOIHCR() {
        return Set.of(TransferRequest.class, PingRequest.class);
    }

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI().ICHORIOHHRRRHHHICOIRHCIOHHIIHH().HIHOORCRIIHRIRIOCOCCOCIHIICCIC()) {
            return;
        }
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.unpack(TransferRequest.class).ifPresent(transferRequest -> {
            String string = transferRequest.getServerIp();
            com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getCurrentServerData();
            if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().RCORCIHOIIRIHOIROIOCCCCHHOCHHC().IHHRIHHRIROIICHHCHHRHRHCRRICIR().HRROIRCHCIOIIHROORHIRCHRCOCHOH().CRROCOHOCHOCHHCOCRCRHCOROOIIIR().booleanValue()) {
                com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(string, set -> {
                    if (set == null || set.isEmpty()) {
                        OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$submit(() -> OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$displayScreen(this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((TransferRequest)transferRequest, string)));
                        return;
                    }
                    if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC != null) {
                        if (set.stream().anyMatch(string -> com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RRHICHRIRRRCORIIIOICHIOIROCCRO(string, cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$serverIP()))) {
                            OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$submit(() -> {
                                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((TransferRequest)transferRequest, TransferResponse.Status.STATUS_ACCEPTED);
                                this.ICCOICHROCRHRICRIIHRRHRIOOOIRO(string);
                            });
                        } else {
                            OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$submit(() -> OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$displayScreen(this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((TransferRequest)transferRequest, string)));
                        }
                    }
                });
            } else {
                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((TransferRequest)transferRequest, TransferResponse.Status.STATUS_ACCEPTED);
                this.ICCOICHROCRHRICRIIHRRHRIOOOIRO(string);
            }
        });
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.unpack(PingRequest.class).ifPresent(pingRequest -> {
            com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC();
            ProtocolStringList protocolStringList = pingRequest.getServerIpsList();
            if (protocolStringList.size() > 10) {
                throw new DecoderException("Too many servers received.");
            }
            if (this.RHRHOIHRIROHCHCIOIRHOHHIRIROCH == null) {
                this.RHRHOIHRIROHCHCIOIRHOHHIRIROCH = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OCCCHRCICRIRCCOCCRHHIHHCRICHRI();
            }
            CROHCIIICHIRICIHORRHHCICHOHHRR.submit(() -> {
                HashMap hashMap = new HashMap();
                for (String string : protocolStringList) {
                    OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$resolveAddress(string).ifPresent(inetSocketAddress -> {
                        if (this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(inetSocketAddress.getAddress())) {
                            return;
                        }
                        com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(inetSocketAddress.getHostName(), inetSocketAddress.getHostString() + ":" + inetSocketAddress.getPort(), false);
                        cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$setPingCallback(l -> ((CRRRHIIOROHIIOHRHHHRHOHIHCROHC)hashMap.get(string)).RCORHCHCCORHIOICHIHCOOHHHOOHHH(true));
                        CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC2 = new CRRRHIIOROHIIOHRHHHRHOHIHCROHC(false, false, System.currentTimeMillis() + 5000L, cRRRHIIOROHIIOHRHHHRHOHIHCROHC);
                        hashMap.put(string, cRRRHIIOROHIIOHRHHHRHOHIHCROHC2);
                        ForkJoinPool.commonPool().submit(() -> {
                            try {
                                this.RHRHOIHRIROHCHCIOIRHOHHIRIROCH.bridge$ping(cRRRHIIOROHIIOHRHHHRHOHIHCROHC);
                            }
                            catch (Exception exception) {
                                // empty catch block
                            }
                        });
                    });
                }
                this.RHOIOCIROICIOCIROOOOIHRROOHRCO.put(pingRequest.getRequestId(), hashMap);
            });
        });
    }

    private void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(CCIHRCIHIIRIRCCRORROORHRRRICCC cCIHRCIHIIRIRCCRORROORHRRRICCC) {
        if (this.RHRHOIHRIROHCHCIOIRHOHHIRIROCH != null) {
            this.RHRHOIHRIROHCHCIOIRHOHHIRIROCH.bridge$tick();
        }
    }

    private void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(OICHIRCRICRRCCOCCIRIIOCOOHOHCR oICHIRCRICRRCCOCCIRIIOCOOHOHCR) {
        for (Map.Entry<ByteString, Map<String, CRRRHIIOROHIIOHRHHHRHOHIHCROHC>> entry : this.RHOIOCIROICIOCIROOOOIHRROOHRCO.entrySet()) {
            boolean bl = false;
            ByteString byteString = entry.getKey();
            Map<String, CRRRHIIOROHIIOHRHHHRHOHIHCROHC> map = entry.getValue();
            for (CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC : map.values()) {
                if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC.CCOHRCIOHCCRHCHHCCICCICHIIIOOI() || cRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOROOIRROIRRCCOHICICCCHHIRHHHH()) continue;
                if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICCORRIRHHORRICCHCIORCRRRORIOH() < System.currentTimeMillis()) {
                    cRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRHHIHCRCCIORIOOIIHROOIIRHIOHH(true);
                    continue;
                }
                bl = true;
            }
            if (bl) continue;
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(byteString, map);
            this.RHOIOCIROICIOCIROOOOIHRROOHRCO.remove(byteString);
        }
    }

    private HRRIHIOIRHRCOCIHRHIRIHRROCOOHI CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(TransferRequest transferRequest, String string) {
        HRRIHIOIRHRCOCIHRHIRIHRROCOOHI hRRIHIOIRHRCOCIHRHIRIHRROCOOHI = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getCurrentScreen();
        String string2 = this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO("message", string);
        String string3 = string2.substring(0, string2.length() / 2);
        String string4 = string2.substring(string2.length() / 2);
        com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = new com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(() -> new String[]{this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO("header", new Object[0]), string3, string4}, this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO("cancel", new Object[0]), this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO("confirm", new Object[0]), bl -> {
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(transferRequest, bl != false ? TransferResponse.Status.STATUS_ACCEPTED : TransferResponse.Status.STATUS_REJECTED);
            if (bl.booleanValue()) {
                this.ICCOICHROCRHRICRIIHRRHRIOOOIRO(string);
            } else {
                OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$displayScreen(hRRIHIOIRHRCOCIHRHIRIHRROCOOHI);
            }
        });
        return com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
    }

    private void ICCOICHROCRHRICRIIHRRHRIOOOIRO(String string) {
        com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRRIOCCRRHOHIRHCIHIRHHHRIORRCR().bridge$submit(() -> {
            this.COIIHORHHROIOOCOHRCIICIOCIOIOR();
            this.ORROIOIIHCCHIRHCOOHIOHICRHHROH(string);
        });
    }

    private void COIIHORHHROIOOCOHRCIICIOCIOIOR() {
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.HHHRICHHRRHCHOHCOCORCHIRCHOCHO().bridge$transferQuit();
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$loadWorld(null);
    }

    private void ORROIOIIHCCHIRHCOOHIOHICRHHROH(String string) {
        com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string, string, false);
        com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRRIOCCRRHOHIRHCIHIRHHHRIORRCR().bridge$connect(cRRRHIIOROHIIOHRHHHRHOHIHCROHC, null);
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(TransferRequest transferRequest, TransferResponse.Status status) {
        TransferResponse transferResponse = TransferResponse.newBuilder().setRequestId(transferRequest.getRequestId()).setStatus(status).build();
        this.sendPacket(transferResponse);
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ByteString byteString, Map<String, CRRRHIIOROHIIOHRHHHRHOHIHCROHC> map) {
        List<PingData> list = map.entrySet().stream().map(entry -> {
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC = (CRRRHIIOROHIIOHRHHHRHOHIHCROHC)entry.getValue();
            int n = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOROOIRROIRRCCOHICICCCHHIRHHHH() ? 0 : (int)cRRRHIIOROHIIOHRHHHRHOHIHCROHC.IOOHOHOORIHHCICOHHHCCHIOORICRH().bridge$getPingToServer();
            PingData.Status status = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOROOIRROIRRCCOHICICCCHHIRHHHH() ? PingData.Status.STATUS_TIMED_OUT : PingData.Status.STATUS_SUCCESS;
            return PingData.newBuilder().setServerIp((String)entry.getKey()).setStatus(status).setPing(n).build();
        }).toList();
        PingResponse pingResponse = PingResponse.newBuilder().setRequestId(byteString).addAllPingData(list).build();
        this.sendPacket(pingResponse);
    }

    private boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(InetAddress inetAddress) {
        return inetAddress.isLoopbackAddress() || inetAddress.isSiteLocalAddress();
    }

    @Override
    public String getLanguagePath() {
        return "gui.transfer";
    }

    static {
    }
}

