/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.lunarclient.websocket.badge.v1.OwnedBadge;
import com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRHICOOOCRHRIIHHOHHCRHICHIHROC;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import com.moonsworth.lunar.client.util.OCHHHHHRIHRHHOORORCIHOOOIOHIRC;
import com.moonsworth.lunar.client.util.OCOIRIOIHHHOOIRICRIOCRORIIOROI;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Optional;
import org.jetbrains.annotations.NotNull;

public final class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
extends Record
implements OOOIOHCCCRHHIIRHHIORRIOIRORICO {
    @NotNull
    private final com.moonsworth.lunar.client.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CIRRHCIIIHCIIICROIIIRRHIOCIIRC;
    private final Instant OCICIIHRHOOROHIHOCROHRHCHIOIIO;
    private final Instant IHIIOCHOCORICCCCRCHOHCICRCCHRO;
    private final OwnedBadge.ExpirationReason OOCCIRCCRHOHCIOIIRIOHHIRRIIHHC;
    private final boolean CHOICIIHCRRIHHIRRRRCIHORHHRICH;

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(@NotNull com.moonsworth.lunar.client.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, Instant instant, Instant instant2, OwnedBadge.ExpirationReason expirationReason, boolean bl) {
        super();
        this.CIRRHCIIIHCIIICROIIIRRHIOCIIRC = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
        this.OCICIIHRHOOROHIHOCROHRHCHIOIIO = instant;
        this.IHIIOCHOCORICCCCRCHOHCICRCCHRO = instant2;
        this.OOCCIRCCRHOHCIOIIRIOHHIRRIIHHC = expirationReason;
        this.CHOICIIHCRRIHHIRRRRCIHORHHRICH = bl;
    }

    private String CHCROIHOIOCIHOOICCRCHIOHHRIOHC() {
        int n;
        int n2;
        CRHICOOOCRHRIIHHOHHCRHICHIHROC cRHICOOOCRHRIIHHOHHCRHICHIHROC = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC().OIHIOICCCIHOCIHIHHIIOIHICIICCI();
        String string = this.IHIIOCHOCORICCCCRCHOHCICRCCHRO.isBefore(Instant.now()) ? cRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("gui.emotes", (n2 = (int)((Instant.now().toEpochMilli() - this.IHIIOCHOCORICCCCRCHOHCICRCCHRO.toEpochMilli()) / 86400000L)) > 1 ? "expired_plural" : "expired_singular", n2) : cRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("gui.emotes", (n = (int)((this.IHIIOCHOCORICCCCRCHOHCICRCCHRO.toEpochMilli() - Instant.now().toEpochMilli()) / 86400000L)) > 1 ? "expired_plural" : "expires_in_singular", n);
        return string;
    }

    @Override
    public JsonElement provide() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.add("badge", this.CIRRHCIIIHCIIICROIIIRRHIOCIIRC.provide());
        if (this.IHIIOCHOCORICCCCRCHOHCICRCCHRO != null && this.IHIIOCHOCORICCCCRCHOHCICRCCHRO.toEpochMilli() > 0L) {
            jsonObject.addProperty("expiresAt", this.IHIIOCHOCORICCCCRCHOHCICRCCHRO.toEpochMilli());
            jsonObject.addProperty("expiresIn", this.CHCROIHOIOCIHOOICCRCHIOHHRIOHC());
        }
        if (this.OCICIIHRHOOROHIHOCROHRHCHIOIIO != null) {
            LocalDateTime localDateTime = LocalDateTime.ofInstant(this.OCICIIHRHOOROHIHOCROHRHCHIOIIO, ZoneId.systemDefault());
            jsonObject.addProperty("grantedAt", this.OCICIIHRHOOROHIHOCROHRHCHIOIIO.getEpochSecond());
            jsonObject.addProperty("grantedAtReadable", localDateTime.format(OCOIRIOIHHHOOIRICRIOCRORIIOROI.ROOCOROCOIRRRHRCRICHIRRCRROCIH));
        } else {
            jsonObject.addProperty("grantedAt", 0);
            jsonObject.addProperty("grantedAtReadable", "Unknown");
        }
        if (this.OOCCIRCCRHOHCIOIIRIOHHIRRIIHHC != null) {
            jsonObject.addProperty("expirationReason", this.OOCCIRCCRHOHCIOIIRIOHHIRRIIHHC.name());
        }
        jsonObject.addProperty("isLunarPlus", this.CHOICIIHCRRIHHIRRRRCIHORHHRICH);
        return jsonObject;
    }

    public static Optional<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OwnedBadge ownedBadge) {
        com.moonsworth.lunar.client.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = (com.moonsworth.lunar.client.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().CCOIOICOHIRHIOOCRRCHHIHROCCIHR().HCCHHCIIRHOOIHCHRIHIOOIOOIHOII().get(ownedBadge.getBadgeId());
        if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == null) {
            return Optional.empty();
        }
        return Optional.of(new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ownedBadge.getGrantedAt()), OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ownedBadge.getExpiresAt()), ownedBadge.getExpirationReason(), ownedBadge.getIsLunarPlus()));
    }

    public static OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        return new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, null, null, null, false);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, "badge;grantedAt;expiresAt;expirationReason;isLunarPlus", "CIRRHCIIIHCIIICROIIIRRHIOCIIRC", "OCICIIHRHOOROHIHOCROHRHCHIOIIO", "IHIIOCHOCORICCCCRCHOHCICRCCHRO", "OOCCIRCCRHOHCIOIIRIOHHIRRIIHHC", "CHOICIIHCRRIHHIRRRRCIHORHHRICH"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, "badge;grantedAt;expiresAt;expirationReason;isLunarPlus", "CIRRHCIIIHCIIICROIIIRRHIOCIIRC", "OCICIIHRHOOROHIHOCROHRHCHIOIIO", "IHIIOCHOCORICCCCRCHOHCICRCCHRO", "OOCCIRCCRHOHCIOIIRIOHHIRRIIHHC", "CHOICIIHCRRIHHIRRRRCIHORHHRICH"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, "badge;grantedAt;expiresAt;expirationReason;isLunarPlus", "CIRRHCIIIHCIIICROIIIRRHIOCIIRC", "OCICIIHRHOOROHIHOCROHRHCHIOIIO", "IHIIOCHOCORICCCCRCHOHCICRCCHRO", "OOCCIRCCRHOHCIOIIRIOHHIRRIIHHC", "CHOICIIHCRRIHHIRRRRCIHORHHRICH"}, this, object);
    }

    @NotNull
    public com.moonsworth.lunar.client.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CHHIRCHRCRIORHHOIIHIOOOOHHRIIC() {
        return this.CIRRHCIIIHCIIICROIIIRRHIOCIIRC;
    }

    public Instant OICIORHIRHOICIHRHCOCHHORIORIII() {
        return this.OCICIIHRHOOROHIHOCROHRHCHIOIIO;
    }

    public Instant IIIHRORCHHRHCOOHICIICICHRRHHIH() {
        return this.IHIIOCHOCORICCCCRCHOHCICRCCHRO;
    }

    public OwnedBadge.ExpirationReason HRORCIIIIRIOIIOCRICCOICCIHCICH() {
        return this.OOCCIRCCRHOHCIOIIRIOHHIRRIIHHC;
    }

    public boolean IOHOOROCIIRIHCOHHHRHIIIRORHHRH() {
        return this.CHOICIIHCRRIHHIRRRRCIHORHHRICH;
    }
}

