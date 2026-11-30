/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.protobuf.Message;
import com.lunarclient.apollo.module.serverlink.ServerLinkModule;
import com.lunarclient.apollo.network.NetworkTypes;
import com.lunarclient.apollo.serverlink.v1.AddServerLinkMessage;
import com.lunarclient.apollo.serverlink.v1.OverrideServerLinkResourceMessage;
import com.lunarclient.apollo.serverlink.v1.RemoveServerLinkMessage;
import com.lunarclient.apollo.serverlink.v1.ResetServerLinkResourceMessage;
import com.lunarclient.apollo.serverlink.v1.ResetServerLinksMessage;
import com.lunarclient.apollo.serverlink.v1.ServerLink;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.net.URI;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import lombok.Generated;
import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.Nullable;

public class CCIHRCIHIIRIRCCRORROORHRRRICCC
extends com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    @Nullable
    private HHHIHHHCCHIORIOORIHOICHOORCOOR HRIHROCIOIHRROIRHHCOHICCRIHCCC;
    private final Map<String, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> OIICICRIOOCIOHHCRIOHCCHRRRIOHO = new LinkedHashMap<String, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>();

    public CCIHRCIHIIRIRCCRORROORHRRRICCC() {
        super(ServerLinkModule.class);
    }

    @Override
    protected void onDisable() {
        this.RIHCICRROHHOIHOICCIOOCRROIHHIH();
        this.HRIHROCIOIHRROIRHHCOHICCRIHCCC = null;
    }

    @Override
    public Set<Class<? extends Message>> HCHHOIIRCOHHCCRRICOCOIROCOIHCR() {
        return Set.of(OverrideServerLinkResourceMessage.class, ResetServerLinkResourceMessage.class, AddServerLinkMessage.class, RemoveServerLinkMessage.class, ResetServerLinksMessage.class);
    }

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.unpack(OverrideServerLinkResourceMessage.class).ifPresent(overrideServerLinkResourceMessage -> {
            if (!overrideServerLinkResourceMessage.hasIcon()) {
                return;
            }
            String string = NetworkTypes.fromProtobuf(overrideServerLinkResourceMessage.getIcon()).getResourceLocation();
            if (string == null) {
                return;
            }
            this.HRIHROCIOIHRROIRHHCOHICCRIHCCC = HHHIHHHCCHIORIOORIHOICHOORCOOR.create(string);
        });
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.unpack(ResetServerLinkResourceMessage.class).ifPresent(resetServerLinkResourceMessage -> {
            this.HRIHROCIOIHRROIRHHCOHICCRIHCCC = null;
        });
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.unpack(AddServerLinkMessage.class).ifPresent(addServerLinkMessage -> addServerLinkMessage.getServerLinksList().stream().map(this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC).forEach(this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC));
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.unpack(RemoveServerLinkMessage.class).ifPresent(removeServerLinkMessage -> removeServerLinkMessage.getServerLinkIdsList().forEach(this::OHHIIRHIHORROIHCOCCRIHCRRHRCHC));
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.unpack(ResetServerLinksMessage.class).ifPresent(resetServerLinksMessage -> this.RIHCICRROHHOIHOICCIOOCRROIHHIH());
    }

    private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ServerLink serverLink) {
        Component component = com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RCROIRIHIHHHRCHROCHRCCCICCROHR(serverLink.getDisplayNameAdventureJsonLines());
        if (component == null) {
            return null;
        }
        URI uRI = com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HOCCCHCIRCORHRCCHCCORIICCROIRO(serverLink.getUrl());
        if (uRI == null) {
            return null;
        }
        return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(serverLink.getId(), component, uRI);
    }

    public Collection<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> COCHCRROIHOCOIICIRHOOOIOCRICHR() {
        return this.OIICICRIOOCIOHHCRIOHCCHRRRIOHO.values();
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        this.OIICICRIOOCIOHHCRIOHCCHRRRIOHO.put(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.id(), cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
    }

    public void OHHIIRHIHORROIHCOCCRIHCRRHRCHC(String string) {
        this.OIICICRIOOCIOHHCRIOHCCHRRRIOHO.remove(string);
    }

    public void RIHCICRROHHOIHOICCIOOCRROIHHIH() {
        this.OIICICRIOOCIOHHCRIOHCCHRRRIOHO.clear();
    }

    @Nullable
    @Generated
    public HHHIHHHCCHIORIOORIHOICHOORCOOR getResource() {
        return this.HRIHROCIOIHRROIRHHCOHICCRIHCCC;
    }

    public static final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends Record {
        private final String IHOHOHCOOOHHOIICCOROHHICORICHI;
        private final Component OHOHHRORHRCROCORCOIOCICOIIRRRC;
        private final URI uri;

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, Component component, URI uRI) {
            super();
            this.IHOHOHCOOOHHOIICCOROHHICORICHI = string;
            this.OHOHHRORHRCROCORCOIOCICOIIRRRC = component;
            this.uri = uRI;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "id;displayName;uri", "IHOHOHCOOOHHOIICCOROHHICORICHI", "OHOHHRORHRCROCORCOIOCICOIIRRRC", "uri"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "id;displayName;uri", "IHOHOHCOOOHHOIICCOROHHICORICHI", "OHOHHRORHRCROCORCOIOCICOIIRRRC", "uri"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "id;displayName;uri", "IHOHOHCOOOHHOIICCOROHHICORICHI", "OHOHHRORHRCROCORCOIOCICOIIRRRC", "uri"}, this, object);
        }

        public String id() {
            return this.IHOHOHCOOOHHOIICCOROHHICORICHI;
        }

        public Component CHIOIRROOIRCOICHOCOOOHHORRCCHR() {
            return this.OHOHHRORHRCROCORCOIOCICOIIRRRC;
        }

        public URI uri() {
            return this.uri;
        }
    }
}

