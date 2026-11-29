/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  org.joml.Vector3i
 *  org.joml.Vector3ic
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.lunarclient.websocket.skyblock.v1.DungeonRoomRotation;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HRIOHIIRHHRHHCRORHHIIIICCRRICC;
import lombok.Generated;
import org.joml.Vector3i;
import org.joml.Vector3ic;

public enum OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    EAST(7, 0),
    SOUTH(30, 7),
    WEST(23, 30),
    NORTH(0, 23);

    static final public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO[] VALUES;
    final private int x;
    final private int z;

    public HRIOHIIRHHRHHCRORHHIIIICCRRICC getCorner(HRIOHIIRHHRHHCRORHHIIIICCRRICC hRIOHIIRHHRHHCRORHHIIIICCRRICC) {
        Vector3i vector3i = switch (this) {
            case SOUTH -> new Vector3i(0, 0, -7);
            case WEST -> new Vector3i(7, 0, 0);
            case NORTH -> new Vector3i(0, 0, 7);
            default -> new Vector3i(-7, 0, 0);
        };
        return hRIOHIIRHHRHHCRORHHIIIICCRRICC.bridge$add((Vector3ic)vector3i);
    }

    public HRIOHIIRHHRHHCRORHHIIIICCRRICC inverseGetCorner(HRIOHIIRHHRHHCRORHHIIIICCRRICC hRIOHIIRHHRHHCRORHHIIIICCRRICC) {
        Vector3i vector3i = switch (this) {
            case SOUTH -> new Vector3i(0, 0, -7);
            case WEST -> new Vector3i(7, 0, 0);
            case NORTH -> new Vector3i(0, 0, 7);
            default -> new Vector3i(-7, 0, 0);
        };
        return hRIOHIIRHHRHHCRORHHIIIICCRRICC.bridge$add((Vector3ic)vector3i.mul(-1));
    }

    public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO asDirectionBridge() {
        return switch (this) {
            default -> throw new IncompatibleClassChangeError();
            case EAST -> com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.EAST;
            case SOUTH -> com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.SOUTH;
            case WEST -> com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.WEST;
            case NORTH -> com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.NORTH;
        };
    }

    public static OOCOIOIHCHOOHHROIHHRIRHIOCCOHO fromProto(DungeonRoomRotation dungeonRoomRotation) {
        return switch (dungeonRoomRotation) {
            case DungeonRoomRotation.DUNGEON_ROOM_ROTATION_EAST -> EAST;
            case DungeonRoomRotation.DUNGEON_ROOM_ROTATION_SOUTH -> SOUTH;
            case DungeonRoomRotation.DUNGEON_ROOM_ROTATION_WEST -> WEST;
            case DungeonRoomRotation.DUNGEON_ROOM_ROTATION_NORTH -> NORTH;
            default -> null;
        };
    }

    public DungeonRoomRotation toProto() {
        return switch (this) {
            default -> throw new IncompatibleClassChangeError();
            case EAST -> DungeonRoomRotation.DUNGEON_ROOM_ROTATION_EAST;
            case SOUTH -> DungeonRoomRotation.DUNGEON_ROOM_ROTATION_SOUTH;
            case WEST -> DungeonRoomRotation.DUNGEON_ROOM_ROTATION_WEST;
            case NORTH -> DungeonRoomRotation.DUNGEON_ROOM_ROTATION_NORTH;
        };
    }

    @Generated
    private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(int n2, int n3) {
        this.x = n2;
        this.z = n3;
    }

    @Generated
    public int getX() {
        return this.x;
    }

    @Generated
    public int getZ() {
        return this.z;
    }

    static {
        VALUES = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.values();
    }
}

