/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RHOOCIRCIOICHIOOOCHOIHRRROIIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import lombok.Generated;

public enum CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    DOWN(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.Y, -1),
    UP(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.Y, 1),
    NORTH(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.Z, -1),
    SOUTH(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.Z, 1),
    WEST(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.X, -1),
    EAST(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.X, 1);

    static final public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC[] VALUES;
    final private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC axis;
    final private int axisDirection;

    private CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, int n2) {
        this.axis = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
        this.axisDirection = n2;
    }

    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC getOpposite() {
        return switch (this) {
            default -> throw new IncompatibleClassChangeError();
            case UP -> DOWN;
            case DOWN -> UP;
            case NORTH -> SOUTH;
            case SOUTH -> NORTH;
            case EAST -> WEST;
            case WEST -> EAST;
        };
    }

    public int getStepX() {
        return this.axis.choose(1, 0, 0) * this.axisDirection;
    }

    public int getStepY() {
        return this.axis.choose(0, 1, 0) * this.axisDirection;
    }

    public int getStepZ() {
        return this.axis.choose(0, 0, 1) * this.axisDirection;
    }

    @Generated
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC getAxis() {
        return this.axis;
    }

    @Generated
    public int getAxisDirection() {
        return this.axisDirection;
    }

    static {
        VALUES = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.values();
    }

    public static enum CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        X,
        Y,
        Z;

        static final public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC[] VALUES;

        private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        }

        public int choose(int n, int n2, int n3) {
            return switch (this) {
                default -> throw new IncompatibleClassChangeError();
                case X -> n;
                case Y -> n2;
                case Z -> n3;
            };
        }

        public double choose(double d, double d2, double d3) {
            return switch (this) {
                default -> throw new IncompatibleClassChangeError();
                case X -> d;
                case Y -> d2;
                case Z -> d3;
            };
        }

        static {
            VALUES = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.values();
        }
    }
}

