/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector2i
 *  org.joml.Vector3f
 *  org.joml.Vector3i
 */
package com.moonsworth.lunar.client.util;

import com.google.gson.JsonObject;
import com.google.protobuf.Duration;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Message;
import com.google.protobuf.Struct;
import com.google.protobuf.Timestamp;
import com.google.protobuf.util.JsonFormat;
import com.lunarclient.common.v1.Direction;
import com.lunarclient.common.v1.Uuid;
import com.lunarclient.common.v1.UuidAndUsername;
import com.lunarclient.common.v1.Vector3f;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.util.COIRICIRIIORIRCORHOHICHOHHHRHO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.time.Instant;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import org.joml.Vector2i;
import org.joml.Vector3i;

public final class OCHHHHHRIHRHHOORORCIHOOOIOHIRC {
    public OCHHHHHRIHRHHOORORCIHOOOIOHIRC() {
        super();
    }

    public static UUID CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Uuid uuid) {
        return new UUID(uuid.getHigh64(), uuid.getLow64());
    }

    public static List<UUID> OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(Collection<Uuid> collection) {
        return collection.stream().map(OCHHHHHRIHRHHOORORCIHOOOIOHIRC::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC).collect(Collectors.toList());
    }

    public static Uuid OORHCRIROIRCRHHOHIORRHIIHHOIRH(UUID uUID) {
        return Uuid.newBuilder().setHigh64(uUID.getMostSignificantBits()).setLow64(uUID.getLeastSignificantBits()).build();
    }

    public static List<Uuid> COCIOCRRHIIRIROIHICIROOIIHCHIR(Collection<UUID> collection) {
        return collection.stream().map(OCHHHHHRIHRHHOORORCIHOOOIOHIRC::OORHCRIROIRCRHHOHIORRHIIHHOIRH).collect(Collectors.toList());
    }

    public static Instant CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Timestamp timestamp) {
        return Instant.ofEpochSecond(timestamp.getSeconds(), timestamp.getNanos());
    }

    public static Timestamp OHICCRROROHOORIOHHOIHIHHIRCOHC(Instant instant) {
        return Timestamp.newBuilder().setSeconds(instant.getEpochSecond()).setNanos(instant.getNano()).build();
    }

    public static UuidAndUsername RRHICHRIRRRCORIIIOICHIOIROCCRO(UUID uUID, String string) {
        return UuidAndUsername.newBuilder().setUuid(OCHHHHHRIHRHHOORORCIHOOOIOHIRC.OORHCRIROIRCRHHOHIORRHIIHHOIRH(uUID)).setUsername(string).build();
    }

    public static UuidAndUsername IHIHROICRRHCROCIIIOOHIIHICORIH(CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
        return UuidAndUsername.newBuilder().setUuid(OCHHHHHRIHRHHOORORCIHOOOIOHIRC.OORHCRIROIRCRHHOHIORRHIIHHOIRH(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$getUniqueID())).setUsername(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$getName()).build();
    }

    public static UuidAndUsername RIOIIROHOIICHCORCCOICHROHRCHRC() {
        return OCHHHHHRIHRHHOORORCIHOOOIOHIRC.IHIHROICRRHCROCIIIOOHIIHICORIH(OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH());
    }

    public static Direction OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        return Direction.forNumber(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getId() + 1);
    }

    public static OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Direction direction) {
        return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.byId(direction.getNumber() - 1);
    }

    public static Vector3f OOOIOHCCCRHHIIRHHIORRIOIRORICO(org.joml.Vector3f vector3f) {
        return Vector3f.newBuilder().setX(vector3f.x()).setY(vector3f.y()).setZ(vector3f.z()).build();
    }

    public static org.joml.Vector3f CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Vector3f vector3f) {
        return new org.joml.Vector3f(vector3f.getX(), vector3f.getY(), vector3f.getZ());
    }

    public static Timestamp OCCCRIOCCCOCOHHROCOICRIIHCICIC(long l) {
        return Timestamp.newBuilder().setSeconds(l / 1000L).setNanos((int)(l % 1000L * 1000000L)).build();
    }

    public static long OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Timestamp timestamp) {
        return timestamp.getSeconds() * 1000L + (long)(timestamp.getNanos() / 1000000);
    }

    public static Duration CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(java.time.Duration duration) {
        return Duration.newBuilder().setSeconds(duration.toSeconds()).setNanos(duration.toNanosPart()).build();
    }

    public static com.lunarclient.common.v1.Vector2i CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Vector2i vector2i) {
        return com.lunarclient.common.v1.Vector2i.newBuilder().setX(vector2i.x).setZ(vector2i.y).build();
    }

    public static Vector2i CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.lunarclient.common.v1.Vector2i vector2i) {
        return new Vector2i(vector2i.getX(), vector2i.getZ());
    }

    public static com.lunarclient.common.v1.Vector3i CCIHRCIHIIRIRCCRORROORHRRRICCC(Vector3i vector3i) {
        return com.lunarclient.common.v1.Vector3i.newBuilder().setX(vector3i.x()).setY(vector3i.y()).setZ(vector3i.z()).build();
    }

    public static Vector3i CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.lunarclient.common.v1.Vector3i vector3i) {
        return new Vector3i(vector3i.getX(), vector3i.getY(), vector3i.getZ());
    }

    public static Struct ORHCIRRHIIIOHOCOOIOIRORIOCCICR(JsonObject jsonObject) {
        Struct.Builder builder = Struct.newBuilder();
        try {
            JsonFormat.parser().merge(jsonObject.toString(), (Message.Builder)builder);
        }
        catch (InvalidProtocolBufferException invalidProtocolBufferException) {
            throw new RuntimeException(invalidProtocolBufferException);
        }
        return builder.build();
    }

    public static JsonObject CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Struct struct) {
        try {
            String string = JsonFormat.printer().print(struct);
            return COIRICIRIIORIRCORHOHICHOHHHRHO.HHRIOCCICHIOHOHCRRCIOOCCHCOICI.fromJson(string, JsonObject.class);
        }
        catch (InvalidProtocolBufferException invalidProtocolBufferException) {
            throw new RuntimeException(invalidProtocolBufferException);
        }
    }
}

