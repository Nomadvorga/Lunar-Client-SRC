/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.util;

import java.awt.geom.Line2D;
import java.awt.geom.Point2D;
import java.util.Optional;
import lombok.Generated;

public final class HCRCOOIIRICOIRIOORHHHHIICHIRCC {
    public static double CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Line2D line2D) {
        return (line2D.getY2() - line2D.getY1()) / (line2D.getX2() - line2D.getX1());
    }

    public static double OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Line2D line2D) {
        return line2D.getY1() - HCRCOOIIRICOIRIOORHHHHIICHIRCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(line2D) * line2D.getX1();
    }

    public static Optional<Point2D> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Line2D line2D, Line2D line2D2) {
        if (!line2D.intersectsLine(line2D2)) {
            return Optional.empty();
        }
        double d = HCRCOOIIRICOIRIOORHHHHIICHIRCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(line2D);
        double d2 = HCRCOOIIRICOIRIOORHHHHIICHIRCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(line2D2);
        double d3 = HCRCOOIIRICOIRIOORHHHHIICHIRCC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(line2D);
        double d4 = HCRCOOIIRICOIRIOORHHHHIICHIRCC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(line2D2);
        double d5 = (d4 - d3) / (d - d2);
        double d6 = d * d5 + d3;
        return Optional.of(new Point2D.Double(d5, d6));
    }

    @Generated
    private HCRCOOIIRICOIRIOORHHHHIICHIRCC() {
        super();
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}

