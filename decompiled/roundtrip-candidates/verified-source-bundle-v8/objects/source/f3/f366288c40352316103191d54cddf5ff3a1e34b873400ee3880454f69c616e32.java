/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  com.mojang.authlib.exceptions.AuthenticationException
 *  com.mojang.authlib.exceptions.AuthenticationUnavailableException
 *  com.mojang.authlib.exceptions.InvalidCredentialsException
 */
package com.moonsworth.lunar.client.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.google.protobuf.ByteString;
import com.google.protobuf.InvalidProtocolBufferException;
import com.lunarclient.authenticator.v1.AuthSuccessMessage;
import com.lunarclient.authenticator.v1.ClientboundWebSocketMessage;
import com.lunarclient.authenticator.v1.EncryptionFailMessage;
import com.lunarclient.authenticator.v1.EncryptionRequestMessage;
import com.lunarclient.authenticator.v1.EncryptionResponseMessage;
import com.lunarclient.authenticator.v1.HelloMessage;
import com.lunarclient.authenticator.v1.ServerboundWebSocketMessage;
import com.lunarclient.common.v1.UuidAndUsername;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.exceptions.AuthenticationException;
import com.mojang.authlib.exceptions.AuthenticationUnavailableException;
import com.mojang.authlib.exceptions.InvalidCredentialsException;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.OHICCRROROHOORIOHHOIHIHHIRCOHC;
import com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.OHICCRROROHOORIOHHOIHIHHIRCOHC.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRHICOOOCRHRIIHHOHHCRHICHIHROC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RHRIIIOICIOOICOHOIHHIIRORHORIR.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import com.moonsworth.lunar.client.util.CCCIIRCCRROOHRROOHRICOCRRIIHOO;
import com.moonsworth.lunar.client.util.CCIHRCIHIIRIRCCRORROORHRRRICCC;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.lang.reflect.InvocationTargetException;
import java.math.BigInteger;
import java.net.URI;
import java.nio.ByteBuffer;
import java.security.PublicKey;
import java.util.Map;
import java.util.function.Consumer;
import javax.crypto.SecretKey;
import org.java_websocket.client.WebSocketClient;
import org.java_websocket.drafts.Draft_6455;
import org.java_websocket.handshake.ServerHandshake;

public final class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
extends WebSocketClient {
    private final UuidAndUsername HHIHRHIRIRRCHHHOCIRCIRCHIHHRHR;
    private final String CORCHHCCHRROROCOHROOORCHCIOOCC;
    private final Consumer<String> CHOCCIHOIHRRIOHIIIIIIOHRIHIHRH;
    private boolean success = false;

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(UuidAndUsername uuidAndUsername, String string, Consumer<String> consumer) {
        super(URI.create(CCIHRCIHIIRIRCCRORROORHRRRICCC.ORHIHRCIHHOCCOIIOICIIHOCHCOOIR() + "/game"), new Draft_6455(), Map.of("Accept", "application/x-protobuf", "sentry-trace", CCCIIRCCRROOHRROOHRICOCRRIIHOO.IHIRRRCHHIHIHRCHICOICCIIHIIOHH, "User-Agent", "Lunar Client " + CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CHICICIIIHIRCRIIIIHHROHHOIOORR(), "X-Initiator", string), 30000);
        this.HHIHRHIRIRRCHHHOCIRCIRCHIHHRHR = uuidAndUsername;
        this.CORCHHCCHRROROCOHROOORCHCIOOCC = string;
        this.CHOCCIHOIHRRIOHIIIIIIOHRIHIHRH = consumer;
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("Authentication", (Object)"Instantiate", new Object[0]);
    }

    @Override
    public void onOpen(ServerHandshake serverHandshake) {
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ServerboundWebSocketMessage.newBuilder().setHello(HelloMessage.newBuilder().setIdentity(this.HHIHRHIRIRRCHHHOCIRCIRCHIHHRHR).setInitiator(this.CORCHHCCHRROROCOHROOORCHCIOOCC).build()).build());
    }

    @Override
    public void onMessage(String string) {
    }

    @Override
    public void onMessage(ByteBuffer byteBuffer) {
        ClientboundWebSocketMessage clientboundWebSocketMessage;
        try {
            clientboundWebSocketMessage = ClientboundWebSocketMessage.parseFrom(byteBuffer);
        }
        catch (InvalidProtocolBufferException invalidProtocolBufferException) {
            throw new RuntimeException(invalidProtocolBufferException);
        }
        switch (clientboundWebSocketMessage.getContentsCase()) {
            case ENCRYPTION_REQUEST: {
                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(clientboundWebSocketMessage.getEncryptionRequest());
                break;
            }
            case AUTH_SUCCESS: {
                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(clientboundWebSocketMessage.getAuthSuccess());
                break;
            }
            case CONTENTS_NOT_SET: {
                throw new IllegalStateException("Invalid websocket message from server");
            }
        }
    }

    @Override
    public void onClose(int n, String string, boolean bl) {
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("Auth", (Object)"Connection closed (%d, \"%s\")", n, string);
        if (!this.success) {
            this.CHOCCIHOIHRRIOHIIIIIIOHRIHIHRH.accept(null);
        }
    }

    @Override
    public void onError(Exception exception) {
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("Auth", (Object)"Error Connection", new Object[0]);
        exception.printStackTrace();
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Exception exception, String string, String string2) {
        if (string2 == null || string2.isEmpty()) {
            string2 = "An unknown error occurred.";
        }
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().CHHCCRHIOIIHOHIOHRHIIHHRIRICOI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RRHICHRIRRRCORIIIOICHIOIROCCRO.ERROR, string, string2);
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("Auth", (Object)string, new Object[0]);
        exception.printStackTrace();
        this.IHIRCRCOOHRCORIHRRHHHIICIRRCOI(string + " (" + exception.getClass().getSimpleName() + ")");
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Exception exception) {
        Object object;
        if (exception instanceof InvocationTargetException && (object = ((InvocationTargetException)exception).getTargetException()) instanceof Exception) {
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((Exception)object);
            return;
        }
        object = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().OIHIOICCCIHOCIHIHHIIOIHICIICCI();
        if (exception instanceof AuthenticationUnavailableException) {
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(exception, "Servers Unavailable", ((CRHICOOOCRHRIIHHOHHCRHICHIHROC)object).CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("popups.auth", "servers_unavailable", new Object[0]));
        } else if (exception instanceof InvalidCredentialsException) {
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(exception, "Invalid Session", ((CRHICOOOCRHRIIHHOHHCRHICHIHROC)object).CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("popups.auth", "invalid_session", new Object[0]));
        } else if (exception instanceof AuthenticationException) {
            String string = exception.getClass().getSimpleName();
            if (string.equals("InsufficientPrivilegesException")) {
                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(exception, "Insufficient Privileges", ((CRHICOOOCRHRIIHHOHHCRHICHIHROC)object).CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("popups.auth", "insufficient_privileges", new Object[0]));
                return;
            }
            if (string.equals("ForcedUsernameChangeException") || string.equals("UserBannedException")) {
                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(exception, "User Banned", ((CRHICOOOCRHRIIHHOHHCRHICHIHROC)object).CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("popups.auth", "user_banned", new Object[0]));
                return;
            }
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(exception, "Authentication Error", exception.getMessage());
        } else {
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(exception, "Internal Error", exception.getMessage());
        }
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(EncryptionRequestMessage encryptionRequestMessage) {
        Object object;
        Object object2;
        PublicKey publicKey = OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(encryptionRequestMessage.getPublicKey().toByteArray());
        byte[] byArray = encryptionRequestMessage.getRandomBytes().toByteArray();
        SecretKey secretKey = OHICCRROROHOORIOHHOIHIHHIRCOHC.ORCHCIRCIROIIOICCICOIIOOOIIOOO();
        byte[] byArray2 = OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("", publicKey, secretKey);
        if (byArray2 == null) {
            this.IHIRCRCOOHRCORIHRRHHHIICIRRCOI("No Hash (NullPointerException)");
            return;
        }
        String string = new BigInteger(byArray2).toString(16);
        try {
            object2 = CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OHROHHCOOOHRHHOHIRIRCHHHHHHHHH().createMinecraftSessionService();
            object = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getSession().bridge$getToken();
            GameProfile gameProfile = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getSession().bridge$getProfile();
            if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION >= 19) {
                object2.joinServer(gameProfile.getId(), (String)object, string);
            } else {
                object2.getClass().getDeclaredMethod("joinServer", GameProfile.class, String.class, String.class).invoke(object2, gameProfile, object, string);
            }
        }
        catch (Exception exception) {
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(exception);
            return;
        }
        object2 = OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(publicKey, secretKey.getEncoded());
        object = OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(publicKey, byArray);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ServerboundWebSocketMessage.newBuilder().setEncryptionResponse(EncryptionResponseMessage.newBuilder().setPublicKey(ByteString.copyFrom((byte[])object)).setSecretKey(ByteString.copyFrom((byte[])object2)).build()).build());
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(AuthSuccessMessage authSuccessMessage) {
        this.success = true;
        this.CHOCCIHOIHRRIOHIIIIIIOHRIHIHRH.accept(authSuccessMessage.getJwt());
    }

    private void IHIRCRCOOHRCORIHRRHHHIICIRRCOI(String string) {
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ServerboundWebSocketMessage.newBuilder().setEncryptionFail(EncryptionFailMessage.newBuilder().setReason(string).build()).build());
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ServerboundWebSocketMessage serverboundWebSocketMessage) {
        this.send(serverboundWebSocketMessage.toByteArray());
        if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ASSET_SERVER)) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("Auth", (Object)"Sent: %s", serverboundWebSocketMessage.getClass().getSimpleName());
        }
    }
}

