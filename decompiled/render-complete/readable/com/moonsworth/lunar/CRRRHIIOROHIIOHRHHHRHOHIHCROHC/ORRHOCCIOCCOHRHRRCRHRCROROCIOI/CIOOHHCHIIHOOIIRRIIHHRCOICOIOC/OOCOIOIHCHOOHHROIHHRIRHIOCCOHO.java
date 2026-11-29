/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Iterators
 *  lombok.Generated
 *  org.joml.Vector3f
 *  org.joml.Vector3i
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.common.collect.Iterators;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import lombok.Generated;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3f;
import org.joml.Vector3i;

public enum OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    DOWN(0, 1, -1, "down", CRRRHIIOROHIIOHRHHHRHOHIHCROHC.NEGATIVE, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.Y, new Vector3i(0, -1, 0)),
    UP(1, 0, -1, "up", CRRRHIIOROHIIOHRHHHRHOHIHCROHC.POSITIVE, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.Y, new Vector3i(0, 1, 0)),
    NORTH(2, 3, 2, "north", CRRRHIIOROHIIOHRHHHRHOHIHCROHC.NEGATIVE, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.Z, new Vector3i(0, 0, -1)),
    SOUTH(3, 2, 0, "south", CRRRHIIOROHIIOHRHHHRHOHIHCROHC.POSITIVE, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.Z, new Vector3i(0, 0, 1)),
    WEST(4, 5, 1, "west", CRRRHIIOROHIIOHRHHHRHOHIHCROHC.NEGATIVE, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.X, new Vector3i(-1, 0, 0)),
    EAST(5, 4, 3, "east", CRRRHIIOROHIIOHRHHHRHOHIHCROHC.POSITIVE, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.X, new Vector3i(1, 0, 0));

    final private int id;
    final private int idOpposite;
    final private int idHorizontal;
    final private String name;
    final private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC axis;
    final private CRRRHIIOROHIIOHRHHHRHOHIHCROHC direction;
    final private Vector3i vector;
    final static private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO[] ALL;
    final static private Map<String, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> NAME_MAP;
    final static private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO[] VALUES;
    final static private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO[] HORIZONTAL;

    private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(int n2, int n3, int n4, String string2, CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, Vector3i vector3i) {
        this.id = n2;
        this.idHorizontal = n4;
        this.idOpposite = n3;
        this.name = string2;
        this.axis = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
        this.direction = cRRRHIIOROHIIOHRHHHRHOHIHCROHC;
        this.vector = vector3i;
    }

    private static OOCOIOIHCHOOHHROIHHRIRHIOCCOHO[] listClosest(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO3) {
        return new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO[]{oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2, oOCOIOIHCHOOHHROIHHRIRHIOCCOHO3, oOCOIOIHCHOOHHROIHHRIRHIOCCOHO3.getOpposite(), oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2.getOpposite(), oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getOpposite()};
    }

    public int getHorizontal() {
        return this.idHorizontal;
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO getOpposite() {
        return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.byId(this.idOpposite);
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO rotateYClockwise() {
        return switch (this) {
            case NORTH -> EAST;
            case SOUTH -> WEST;
            case WEST -> NORTH;
            case EAST -> SOUTH;
            default -> throw new IllegalStateException("Unable to get Y-rotated facing of " + String.valueOf((Object)this));
        };
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO rotateYCounterclockwise() {
        return switch (this) {
            case NORTH -> WEST;
            case SOUTH -> EAST;
            case WEST -> SOUTH;
            case EAST -> NORTH;
            default -> throw new IllegalStateException("Unable to get CCW facing of " + String.valueOf((Object)this));
        };
    }

    public int getOffsetX() {
        return this.vector.x();
    }

    public int getOffsetY() {
        return this.vector.y();
    }

    public int getOffsetZ() {
        return this.vector.z();
    }

    public Vector3f getUnitVector() {
        return new Vector3f((float)this.getOffsetX(), (float)this.getOffsetY(), (float)this.getOffsetZ());
    }

    public float toYRot() {
        return (this.idHorizontal & 3) * 90;
    }

    public String toString() {
        return this.name;
    }

    public int getId$v1_7() {
        if (this == WEST) {
            return 5;
        }
        if (this == EAST) {
            return 4;
        }
        return this.getId();
    }

    public static OOCOIOIHCHOOHHROIHHRIRHIOCCOHO byName(String string) {
        return string == null ? null : NAME_MAP.get(string.toLowerCase(Locale.ROOT));
    }

    public static OOCOIOIHCHOOHHROIHHRIRHIOCCOHO byId(int n) {
        return VALUES[Math.abs(n % VALUES.length)];
    }

    public static OOCOIOIHCHOOHHROIHHRIRHIOCCOHO fromHorizontal(int n) {
        return HORIZONTAL[Math.abs(n % HORIZONTAL.length)];
    }

    public static OOCOIOIHCHOOHHROIHHRIRHIOCCOHO from(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
        return switch (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
            default -> throw new IncompatibleClassChangeError();
            case CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.X -> {
                if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC == CRRRHIIOROHIIOHRHHHRHOHIHCROHC.POSITIVE) {
                    yield EAST;
                }
                yield WEST;
            }
            case CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.Y -> {
                if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC == CRRRHIIOROHIIOHRHHHRHOHIHCROHC.POSITIVE) {
                    yield UP;
                }
                yield DOWN;
            }
            case CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.Z -> cRRRHIIOROHIIOHRHHHRHOHIHCROHC == CRRRHIIOROHIIOHRHHHRHOHIHCROHC.POSITIVE ? SOUTH : NORTH;
        };
    }

    public static OOCOIOIHCHOOHHROIHHRIRHIOCCOHO getFacing(double d, double d2, double d3) {
        return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getFacing((float)d, (float)d2, (float)d3);
    }

    public static OOCOIOIHCHOOHHROIHHRIRHIOCCOHO getFacing(float f, float f2, float f3) {
        OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = NORTH;
        float f4 = Float.MIN_VALUE;
        for (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2 : ALL) {
            float f5 = f * (float)oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2.vector.x() + f2 * (float)oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2.vector.y() + f3 * (float)oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2.vector.z();
            if (!(f5 > f4)) continue;
            f4 = f5;
            oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2;
        }
        return oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
    }

    public static OOCOIOIHCHOOHHROIHHRIRHIOCCOHO get(CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        for (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO : ALL) {
            if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getDirection() != cRRRHIIOROHIIOHRHHHRHOHIHCROHC || oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getAxis() != cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) continue;
            return oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
        }
        throw new IllegalArgumentException("No such DirectionBridge: " + String.valueOf((Object)cRRRHIIOROHIIOHRHHHRHOHIHCROHC) + " " + String.valueOf(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC));
    }

    public static OOCOIOIHCHOOHHROIHHRIRHIOCCOHO getNearest(double d, double d2, double d3) {
        return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getNearest((float)d, (float)d2, (float)d3);
    }

    public static OOCOIOIHCHOOHHROIHHRIRHIOCCOHO getNearest(float f, float f2, float f3) {
        OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = NORTH;
        float f4 = Float.MIN_VALUE;
        for (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2 : VALUES) {
            float f5 = f * (float)oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2.vector.x() + f2 * (float)oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2.vector.y() + f3 * (float)oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2.vector.z();
            if (!(f5 > f4)) continue;
            f4 = f5;
            oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2;
        }
        return oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
    }

    @Generated
    public int getId() {
        return this.id;
    }

    @Generated
    public String getName() {
        return this.name;
    }

    @Generated
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC getAxis() {
        return this.axis;
    }

    @Generated
    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC getDirection() {
        return this.direction;
    }

    @Generated
    public Vector3i getVector() {
        return this.vector;
    }

    static {
        ALL = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.values();
        NAME_MAP = Arrays.stream(ALL).collect(Collectors.toMap(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO::getName, oOCOIOIHCHOOHHROIHHRIRHIOCCOHO -> oOCOIOIHCHOOHHROIHHRIRHIOCCOHO));
        VALUES = (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO[])Arrays.stream(ALL).sorted(Comparator.comparingInt(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO -> oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.id)).toArray(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO[]::new);
        HORIZONTAL = (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO[])Arrays.stream(ALL).filter(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO -> oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getAxis().isHorizontal()).sorted(Comparator.comparingInt(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO -> oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.idHorizontal)).toArray(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO[]::new);
    }

    public static enum CIOOHHCHIIHOOIIRRIIHHRCOICOIOC implements Predicate<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO>
    {
        X("x", (d, d2, d3) -> d),
        Y("y", (d, d2, d3) -> d2),
        Z("z", (d, d2, d3) -> d3);

        final static private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC[] VALUES;
        final static private Map<String, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> BY_NAME;
        final private String name;
        final private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO chooser;

        private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string2, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
            this.name = string2;
            this.chooser = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
        }

        public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC fromName(String string) {
            return BY_NAME.get(string.toLowerCase(Locale.ROOT));
        }

        public boolean isVertical() {
            return this == Y;
        }

        public boolean isHorizontal() {
            return this == X || this == Z;
        }

        public String toString() {
            return this.name;
        }

        @Override
        public boolean test(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
            return oOCOIOIHCHOOHHROIHHRIRHIOCCOHO != null && oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getAxis() == this;
        }

        public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC getType() {
            return switch (this) {
                default -> throw new IncompatibleClassChangeError();
                case X, Z -> CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HORIZONTAL;
                case Y -> CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.VERTICAL;
            };
        }

        public int choose(int n, int n2, int n3) {
            return (int)this.chooser.choose(n, n2, n3);
        }

        public double choose(double d, double d2, double d3) {
            return this.chooser.choose(d, d2, d3);
        }

        @Generated
        public String getName() {
            return this.name;
        }

        @Override
        public boolean test(Object object) {
            return this.test((OOCOIOIHCHOOHHROIHHRIRHIOCCOHO)((Object)object));
        }

        static {
            VALUES = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.values();
            BY_NAME = Arrays.stream(VALUES).collect(Collectors.toMap(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC::getName, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC -> cIOOHHCHIIHOOIIRRIIHHRCOICOIOC));
        }
    }

    public static enum CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
        POSITIVE(1, "Towards positive"),
        NEGATIVE(-1, "Towards negative");

        final private int offset;
        final private String description;

        private CRRRHIIOROHIIOHRHHHRHOHIHCROHC(int n2, String string2) {
            this.offset = n2;
            this.description = string2;
        }

        public int offset() {
            return this.offset;
        }

        public String toString() {
            return this.description;
        }

        public CRRRHIIOROHIIOHRHHHRHOHIHCROHC getOpposite() {
            return this == POSITIVE ? NEGATIVE : POSITIVE;
        }

        static {
        }
    }

    @FunctionalInterface
    public static interface OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
        public double choose(double var1, double var3, double var5);
    }

    public static enum CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC implements Iterable<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO>,
    Predicate<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO>
    {
        HORIZONTAL(new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO[]{NORTH, EAST, SOUTH, WEST}, new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.X, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.Z}),
        VERTICAL(new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO[]{UP, DOWN}, new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.Y});

        final private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO[] facingArray;
        final private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC[] axisArray;

        private CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO[] oOCOIOIHCHOOHHROIHHRIRHIOCCOHOArray, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC[] cIOOHHCHIIHOOIIRRIIHHRCOICOIOCArray) {
            this.facingArray = oOCOIOIHCHOOHHROIHHRIRHIOCCOHOArray;
            this.axisArray = cIOOHHCHIIHOOIIRRIIHHRCOICOIOCArray;
        }

        @Override
        public boolean test(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
            return oOCOIOIHCHOOHHROIHHRIRHIOCCOHO != null && oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getAxis().getType() == this;
        }

        @Override
        @NotNull
        public Iterator<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> iterator() {
            return Iterators.forArray((Object[])this.facingArray);
        }

        public Stream<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> stream() {
            return Arrays.stream(this.facingArray);
        }

        public int size() {
            return this.facingArray.length;
        }

        @Override
        public boolean test(Object object) {
            return this.test((OOCOIOIHCHOOHHROIHHRIRHIOCCOHO)((Object)object));
        }

        static {
        }
    }
}

