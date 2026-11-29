package dev.renderhud.menu;

import dev.renderhud.menu.ModBrowserLayout.Rect;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;

/**
 * Recovered native shape geometry, in the caller's logical GUI units (before screen scaling).
 *
 * <p>Source aliases, relative to the project directory, for the line references below:
 * <pre>
 * R = ../decompiled/render-complete/raw/com/moonsworth/lunar/
 * C = R/client/COCIOCRRHIIRIROIHICIROOIIHCHIR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/
 * S = C/ICOIIRIRRICCHHCCHRIHCHIROCOOHO.java
 * G = R/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/
 *     CRIHCRIRROOHHOHCCHOCIICHHIRRHR/
 * </pre>
 * S:1233-1258 explicitly halves the filled corner argument; this is not a visual estimate.
 * The boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC overload at S:498-531 and the fixed outline
 * at S:561-577 both build outward outlines with different radius semantics from the fill.
 * None of these paths pushes/scales by .5 or doubles coordinates. That pair belongs to the font renderer,
 * C/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.java:129-139.
 * S:124-132 applies the common screen scale to everything, not an extra shape-only conversion.
 *
 * <p>The arcs are ten chord segments per quadrant, as requested at S:1240/1245/1250/1255
 * and S:569-573 and emitted by S:584-609. They are not ideal circular arcs. Spans sample
 * these polygons at each band's midpoint; bands split at every polygon vertex and are
 * at most .25 units high. The only raster approximation is replacing sloping edges by
 * these tiny steps (plus snapping cardinal trig round-off to zero). Spans are disjoint,
 * including at outline joins, so translucent colors are applied once per covered point.
 * Preserve fractional coordinates when passing them to DrawContext, e.g. with a scaled
 * matrix; rounding each span independently to whole GUI units destroys this property.
 *
 * <p>G/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/
 * ICOIIRIRRICCHHCCHRIHCHIROCOOHO.java:101 selects SMOOTH for the triangles. The base
 * builder's shade-model setter in sibling CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.java:80-83
 * is a no-op; SMOOTH is not evidence of coverage AA or a radius/width adjustment.
 * S:584-609 emits constant-color triangles with no AA fringe or line-width call.
 * This helper does not reproduce driver/framebuffer AA, blending or pixel-identical output.
 *
 * <p>The Quads APIs avoid span stepping: S:602-607 emits
 * (inner[i], inner[i+1], outer[i]), (inner[i+1], outer[i+1], outer[i]) for each chord.
 * Four rounded corners give 80 outline arc triangles plus eight triangles for the four
 * straight strips (S:527-530,688-709,1026-1032). Filled corners use inner radius zero,
 * so their first triangle is degenerate; the second is a fan triangle. The mesh retains
 * these degenerate triangles, float center/strip arithmetic, double LUT arc arithmetic,
 * triangle order and cardinal residues. Each triangle (a,b,c) is a QUADS-compatible
 * (a,b,c,c); submit all four vertices in order, with caller-owned color, matrix and z.
 * Original rectangle/arc/fan winding is retained (negative signed area in GUI XY).
 * Mesh APIs have the documented safety extensions below, not the span rasterization.
 */
public final class LunarShapeGeometry {
    public static final int TOP_LEFT = 1;
    public static final int TOP_RIGHT = 2;
    public static final int BOTTOM_LEFT = 4;
    public static final int BOTTOM_RIGHT = 8;
    public static final int ALL_CORNERS = 15;

    private static final double MAX_SPAN_HEIGHT = .25;
    private static final int ARC_SEGMENTS = 10;
    private static final Point[][] QUARTERS = quarters();

    private LunarShapeGeometry() {}

    public record Vertex(double x, double y) {}

    /** One original source triangle, padded for Minecraft's QUADS index buffer: d equals c. */
    public record Quad(Vertex a, Vertex b, Vertex c, Vertex d) {}

    /** S:1234-1235, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(..., radius, color, TL, TR, BL, BR). */
    public static double roundedRadius(double originalArgument) {
        return nonnegative(originalArgument) / 2;
    }

    /** Outer arc radius of the boolean outline at S:498-531 and fixed outline at S:561-577. */
    public static double outlineRadius(double originalArgument) {
        return nonnegative(originalArgument);
    }

    /** Boolean outline S:499 uses r-1; equivalently, S:562 supplies width 1 to S:566. */
    public static double outlineThickness() {
        return 1;
    }

    /**
     * S:798-807, CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(context, double x, double y, double r, int).
     * Its 30-segment fan multiplies sin/cos by r at line 805: r is already a radius,
     * with no half-scale, diameter conversion or AA expansion. The separate 64-segment
     * circle at S:1085-1102 likewise uses its float argument directly.
     */
    public static double circleRadius(double originalArgument) {
        return nonnegative(originalArgument);
    }

    /**
     * Filled source rounded rectangle, with bits TL=1, TR=2, BL=4, BR=8 (S:1239-1257).
     * S:1234 clamps the argument to min(width,height) BEFORE halving it. Unset corners
     * stay square. Null/nonfinite/nonpositive bounds give no spans; invalid/negative
     * radii become zero (a solid rectangle). Unknown corner bits are ignored.
     */
    public static List<Rect> fill(Rect bounds, double originalRadius, int corners) {
        if (!valid(bounds)) return List.of();
        double radius = Math.min(roundedRadius(originalRadius),
                Math.min(bounds.width(), bounds.height()) / 2);
        return spans(bounds, polygon(0, 0, bounds.width(), bounds.height(), radius, corners), List.of());
    }

    /**
     * Source boolean rounded outline:
     * CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(context, float x, float y, float width, float height,
     * float radius, int color, boolean TL, boolean TR, boolean BL, boolean BR), S:498-531.
     * S:499 sets inner radius r-1; S:504/510/516/522 uses outer radius r with ten chords
     * in sectors BR=0, BL=1, TL=2, TR=3. S:527-530 draws the four outward edge strips.
     * This is the SAME fixed-width geometry as CRRRHIIOROHIIOHRHHHRHOHIHCROHC at S:561-577
     * with all corners rounded, not an inset stroke of {@link #fill}.
     * S:570-573 sets centers at x+r-1 / right-r+1, y+r-1 / bottom-r+1,
     * outer radius r and inner radius r-1. S:574-577 uses horizontal helper
     * CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC (S:703-709: inclusive x end) and vertical helper
     * ICOIIRIRRICCHHCCHRIHCHIROCOOHO (S:1026-1032: y start +1, exclusive y end).
     * Together these are outer bounds expanded by 1, minus the nominal bounds with
     * radius r-1; all arc centers coincide. S:498-530 supplies the same TL,TR,BL,BR
     * corner flags and square fallback joins. No guessed .5 inset is involved.
     *
     * <p>Concrete caller: C/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/
     * IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.java:65-70 fills (x,y+2,30,10) with argument 5,
     * then outlines (x+1,y+3,28,8) with argument 2.5. The outline's OUTER bounds are
     * (x,y+2,30,10), outer radius 2.5, inner radius 1.5; its exterior matches that fill.
     * Pass the literal 2.5 and nominal 28x8 bounds here without another inset or halving.
     *
     * <p>Safety extension outside the source's useful domain: r=0/invalid gives a square
     * outward border; 0&lt;r&lt;1 is promoted to 1 to avoid negative inner radii; oversized
     * r is capped at 1+min(width,height)/2 to avoid crossed corners/reversed edge strips.
     * The source outline itself has no such clamp. Tiny bounds retain their interior
     * hole; the border grows outward rather than filling the entire nominal rectangle.
     */
    public static List<Rect> outline(Rect bounds, double originalRadius, int corners) {
        if (!valid(bounds)) return List.of();
        double radius = outlineRadius(originalRadius);
        if (radius == 0) corners = 0;
        radius = Math.min(Math.max(1, radius), 1 + Math.min(bounds.width(), bounds.height()) / 2);
        List<Point> outer = polygon(-1, -1, bounds.width() + 2, bounds.height() + 2, radius, corners);
        List<Point> inner = polygon(0, 0, bounds.width(), bounds.height(), radius - 1, corners);
        return spans(bounds, outer, inner);
    }

    /**
     * Direct mesh of S:1233-1258, including the source's three-rectangle partition, TL/TR/BL/BR
     * emission order and ten two-triangle arc segments per rounded corner. Inputs first narrow
     * to float, as at the original method boundary; clamp-before-halving and every rectangle
     * endpoint/arc center expression then execute in float before promotion to double.
     * Fully rounded: 86 padded triangles, including 40 zero-area arc triangles.
     *
     * <p>Safety: invalid/empty or float-unrepresentable/collapsed bounds produce an empty list.
     * Invalid/negative radii become zero; finite radii above Float.MAX_VALUE saturate before
     * the source dimension clamp. Zero-width/height source sub-primitives remain degenerate.
     * No trig residues are snapped and no horizontal stepping is used.
     */
    public static List<Quad> fillQuads(Rect bounds, double originalArgument, int corners) {
        FloatBounds f = floatBounds(bounds);
        if (f == null) return List.of();
        float x = f.x, y = f.y, width = f.width, height = f.height;
        float argument = Math.min(floatRadius(originalArgument), Math.min(width, height));
        float r = argument / 2.0f;
        List<Quad> result = new ArrayList<>(86);
        // S:1236-1238; fill rectangle helper S:1073-1076 performs x+width/y+height in float.
        fillRect(result, x + r, y, width - r * 2.0f, height);
        fillRect(result, x, y + r, r, height - r * 2.0f);
        fillRect(result, x + width - r, y + r, r, height - r * 2.0f);
        if ((corners & TOP_LEFT) != 0) arcMesh(result, x + r, y + r, r, 0.0, 2);
        else fillRect(result, x, y, r, r);
        if ((corners & TOP_RIGHT) != 0) arcMesh(result, x + width - r, y + r, r, 0.0, 3);
        else fillRect(result, x + width - r, y, r, r);
        if ((corners & BOTTOM_LEFT) != 0) arcMesh(result, x + r, y + height - r, r, 0.0, 1);
        else fillRect(result, x, y + height - r, r, r);
        if ((corners & BOTTOM_RIGHT) != 0) arcMesh(result, x + width - r, y + height - r, r, 0.0, 0);
        else fillRect(result, x + width - r, y + height - r, r, r);
        return finiteMesh(result);
    }

    /**
     * Direct mesh of the boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC overload, S:498-531.
     * Preserves BR/BL/TL/TR corner submission, both original horizontal/vertical endpoint
     * helpers, then bottom/top/left/right strips. r is not halved; inner r-1 is calculated
     * in float at S:499. Fully rounded, nondegenerate outlines submit 88 padded triangles.
     *
     * <p>Safety: follows {@link #outline}'s radius normalization. If normalization was needed,
     * or a source inclusive horizontal interval would reverse (including a square TR at
     * r below 2), a shared-center disjoint ring is emitted instead of the source's overlapping
     * reversed strips. This fallback uses double endpoints on the narrowed float bounds and
     * honors every corner bit. The ordinary source domain retains literal float expressions.
     * As with fillQuads, invalid or float-unrepresentable bounds/vertices yield no mesh.
     */
    public static List<Quad> outlineQuads(Rect bounds, double originalArgument, int corners) {
        FloatBounds f = floatBounds(bounds);
        if (f == null) return List.of();
        float x = f.x, y = f.y, width = f.width, height = f.height;
        float original = floatRadius(originalArgument);
        if (original == 0) corners = 0;
        float r = Math.min(Math.max(1.0f, original), 1.0f + Math.min(width, height) / 2.0f);
        if (r != original || x + r - 1.0f > x + width - r
                || ((corners & TOP_RIGHT) == 0 && x + width - r + 1.0f > x + width - 1.0f)) {
            return canonicalOutline(f, r, corners);
        }
        double inner = r - 1.0f; // S:499 is float subtraction, THEN double assignment.
        List<Quad> result = new ArrayList<>(88);
        if ((corners & BOTTOM_RIGHT) != 0) {
            arcMesh(result, x + width - r + 1.0f, y + height - r + 1.0f, r, inner, 0);
        } else {
            horizontal(result, x + width - r + 1.0f, x + width, y + height);
            vertical(result, x + width, y + height - r, y + height);
        }
        if ((corners & BOTTOM_LEFT) != 0) {
            arcMesh(result, x + r - 1.0f, y + height - r + 1.0f, r, inner, 1);
        } else {
            vertical(result, x - 1.0f, y + height - r, y + height);
            horizontal(result, x - 1.0f, x + r - 2.0f, y + height);
        }
        if ((corners & TOP_LEFT) != 0) {
            arcMesh(result, x + r - 1.0f, y + r - 1.0f, r, inner, 2);
        } else {
            horizontal(result, x - 1.0f, x + r - 2.0f, y - 1.0f);
            vertical(result, x - 1.0f, y - 1.0f, y + r - 1.0f);
        }
        if ((corners & TOP_RIGHT) != 0) {
            arcMesh(result, x + width - r + 1.0f, y + r - 1.0f, r, inner, 3);
        } else {
            horizontal(result, x + width - r + 1.0f, x + width - 1.0f, y - 1.0f);
            vertical(result, x + width, y - 2.0f, y + r - 1.0f);
        }
        horizontal(result, x + r - 1.0f, x + width - r, y + height);
        horizontal(result, x + r - 1.0f, x + width - r, y - 1.0f);
        vertical(result, x - 1.0f, y + r - 2.0f, y + height - r + 1.0f);
        vertical(result, x + width, y + r - 2.0f, y + height - r + 1.0f);
        return finiteMesh(result);
    }

    /**
     * Source 30-segment triangle fan, S:798-807, with double center/radius (no float narrowing).
     * S:804's accumulated angle loop starts at -2*pi/30; each next perimeter vertex forms a
     * triangle with the center and previous perimeter vertex. Do not add an extra closing
     * wedge: the loop already traverses the circle, with the source LUT's small closure residue.
     * z is caller-owned; the source fan uses different center/perimeter z values (S:801/805).
     * Nonfinite centers, nonpositive/invalid radii or vertices outside finite float GUI range
     * produce an empty list. No AA fringe, radius adjustment, snapping or stepping is applied.
     */
    public static List<Quad> circleQuads(double centerX, double centerY, double radius) {
        if (!Double.isFinite(centerX) || !Double.isFinite(centerY) || circleRadius(radius) == 0) return List.of();
        List<Quad> result = new ArrayList<>(30);
        Vertex center = new Vertex(centerX, centerY), previous = null;
        double tau = Math.PI * 2, step = tau / 30.0;
        for (double angle = -step; angle < tau; angle += step) {
            Vertex next = new Vertex(centerX + radius * sourceCos(-angle),
                    centerY + radius * sourceCos(-angle - Math.PI / 2));
            if (previous != null) triangle(result, center, previous, next);
            previous = next;
        }
        return finiteMesh(result);
    }

    /** Literal S:584-607 angle expressions and two-triangle annulus partition, without snapping. */
    private static void arcMesh(List<Quad> result, double cx, double cy, double outer, double inner, int sector) {
        double start = 360.0 / 4.0 * sector, end = 360.0 / 4.0 * (sector + 1.0);
        for (int i = 0; i < ARC_SEGMENTS; i++) {
            double a = -(start + (end - start) * ((double) i / ARC_SEGMENTS)) * Math.PI / 180.0;
            double b = -(start + (end - start) * ((double) (i + 1) / ARC_SEGMENTS)) * Math.PI / 180.0;
            Vertex innerA = arcVertex(cx, cy, inner, a), innerB = arcVertex(cx, cy, inner, b);
            Vertex outerA = arcVertex(cx, cy, outer, a), outerB = arcVertex(cx, cy, outer, b);
            triangle(result, innerA, innerB, outerA);
            triangle(result, innerB, outerB, outerA);
        }
    }

    private static Vertex arcVertex(double cx, double cy, double radius, double angle) {
        return new Vertex(cx + sourceCos(angle) * radius,
                cy + -sourceCos(angle - Math.PI / 2) * radius);
    }

    private static void triangle(List<Quad> result, Vertex a, Vertex b, Vertex c) {
        result.add(new Quad(a, b, c, c));
    }

    /** Source XYWH rectangle S:1073-1076, including the original diagonal and float additions. */
    private static void fillRect(List<Quad> result, float x, float y, float width, float height) {
        float right = x + width, bottom = y + height;
        Vertex bl = new Vertex(x, bottom), br = new Vertex(right, bottom);
        Vertex tl = new Vertex(x, y), tr = new Vertex(right, y);
        triangle(result, bl, br, tl);
        triangle(result, br, tr, tl);
    }

    /** Source endpoint rectangle S:688-700 sorts endpoints, then submits these two triangles. */
    private static void endpointRect(List<Quad> result, float x1, float y1, float x2, float y2) {
        float left = Math.min(x1, x2), right = Math.max(x1, x2);
        float top = Math.min(y1, y2), bottom = Math.max(y1, y2);
        ringRect(result, left, top, right, bottom);
    }

    private static void horizontal(List<Quad> result, float x1, float x2, float y) {
        // S:703-709 swaps BEFORE adding one to the ending coordinate.
        if (x2 < x1) {
            float swap = x1;
            x1 = x2;
            x2 = swap;
        }
        endpointRect(result, x1, y, x2 + 1.0f, y + 1.0f);
    }

    private static void vertical(List<Quad> result, float x, float y1, float y2) {
        // S:1026-1032 swaps BEFORE adding one to the starting coordinate.
        if (y2 < y1) {
            float swap = y1;
            y1 = y2;
            y2 = swap;
        }
        endpointRect(result, x, y1 + 1.0f, x + 1.0f, y2);
    }

    private static void ringRect(List<Quad> result, double left, double top, double right, double bottom) {
        Vertex tr = new Vertex(right, top), tl = new Vertex(left, top);
        Vertex br = new Vertex(right, bottom), bl = new Vertex(left, bottom);
        triangle(result, tr, tl, br);
        triangle(result, tl, bl, br);
    }

    /** Disjoint safety extension for normalized or reversed source endpoint intervals, not a raster. */
    private static List<Quad> canonicalOutline(FloatBounds f, float radius, int corners) {
        double left = f.x, top = f.y, right = f.x + f.width, bottom = f.y + f.height;
        double r = Math.min(radius, 1 + Math.min(right - left, bottom - top) / 2);
        double lx = left + r - 1, rx = right - r + 1, ty = top + r - 1, by = bottom - r + 1;
        List<Quad> result = new ArrayList<>(88);
        if ((corners & BOTTOM_RIGHT) != 0) arcMesh(result, rx, by, r, r - 1, 0);
        else {
            ringRect(result, rx, bottom, right + 1, bottom + 1);
            ringRect(result, right, by, right + 1, bottom);
        }
        if ((corners & BOTTOM_LEFT) != 0) arcMesh(result, lx, by, r, r - 1, 1);
        else {
            ringRect(result, left - 1, by, left, bottom);
            ringRect(result, left - 1, bottom, lx, bottom + 1);
        }
        if ((corners & TOP_LEFT) != 0) arcMesh(result, lx, ty, r, r - 1, 2);
        else {
            ringRect(result, left - 1, top - 1, lx, top);
            ringRect(result, left - 1, top, left, ty);
        }
        if ((corners & TOP_RIGHT) != 0) arcMesh(result, rx, ty, r, r - 1, 3);
        else {
            ringRect(result, rx, top - 1, right + 1, top);
            ringRect(result, right, top, right + 1, ty);
        }
        ringRect(result, lx, bottom, rx, bottom + 1);
        ringRect(result, lx, top - 1, rx, top);
        ringRect(result, left - 1, ty, left, by);
        ringRect(result, right, ty, right + 1, by);
        return finiteMesh(result);
    }

    private static FloatBounds floatBounds(Rect bounds) {
        if (!valid(bounds)) return null;
        float x = (float) bounds.x(), y = (float) bounds.y();
        float width = (float) bounds.width(), height = (float) bounds.height();
        if (!Float.isFinite(x) || !Float.isFinite(y) || !Float.isFinite(width) || !Float.isFinite(height)
                || !Float.isFinite(x + width) || !Float.isFinite(y + height)
                || !(width > 0 && height > 0 && x + width > x && y + height > y)) return null;
        return new FloatBounds(x, y, width, height);
    }

    private static float floatRadius(double radius) {
        return (float) Math.min(nonnegative(radius), Float.MAX_VALUE);
    }

    private static List<Quad> finiteMesh(List<Quad> result) {
        for (Quad quad : result) {
            if (!finite(quad.a) || !finite(quad.b) || !finite(quad.c)) return List.of();
        }
        return List.copyOf(result);
    }

    private static boolean finite(Vertex v) {
        return Double.isFinite(v.x) && Double.isFinite(v.y)
                && Float.isFinite((float) v.x) && Float.isFinite((float) v.y);
    }

    private record FloatBounds(float x, float y, float width, float height) {}

    private static double nonnegative(double value) {
        return Double.isFinite(value) && value > 0 ? value : 0;
    }

    private static boolean valid(Rect bounds) {
        return bounds != null && Double.isFinite(bounds.x()) && Double.isFinite(bounds.y())
                && Double.isFinite(bounds.width()) && Double.isFinite(bounds.height())
                && bounds.width() > 0 && bounds.height() > 0
                && Double.isFinite(bounds.right() + 1) && Double.isFinite(bounds.bottom() + 1)
                && bounds.right() > bounds.x() && bounds.bottom() > bounds.y();
    }

    private static List<Point> polygon(double x, double y, double width, double height,
                                       double radius, int corners) {
        List<Point> result = new ArrayList<>(4 * (ARC_SEGMENTS + 1));
        // Clockwise in GUI coordinates: TL sector 2, TR sector 3, BR sector 0, BL sector 1.
        corner(result, x, y, radius, corners & TOP_LEFT, 2, 1, 1);
        corner(result, x + width, y, radius, corners & TOP_RIGHT, 3, -1, 1);
        corner(result, x + width, y + height, radius, corners & BOTTOM_RIGHT, 0, -1, -1);
        corner(result, x, y + height, radius, corners & BOTTOM_LEFT, 1, 1, -1);
        return result;
    }

    private static void corner(List<Point> points, double x, double y, double radius,
                               int rounded, int sector, int dx, int dy) {
        if (rounded == 0 || radius == 0) {
            points.add(new Point(x, y));
            return;
        }
        double cx = x + dx * radius, cy = y + dy * radius;
        for (Point unit : QUARTERS[sector]) {
            points.add(new Point(cx + radius * unit.x, cy + radius * unit.y));
        }
    }

    private static List<Rect> spans(Rect bounds, List<Point> outer, List<Point> inner) {
        TreeSet<Double> cuts = new TreeSet<>();
        for (Point point : outer) cuts.add(point.y);
        for (Point point : inner) cuts.add(point.y);
        List<Rect> result = new ArrayList<>();
        Double previous = null;
        for (double bottom : cuts) {
            if (previous != null && bottom > previous) {
                double top = previous;
                double count = Math.ceil((bottom - top) / MAX_SPAN_HEIGHT);
                if (count > Integer.MAX_VALUE) throw new IllegalArgumentException("Shape too tall for GUI spans");
                int bands = (int) count;
                for (int i = 0; i < bands; i++) {
                    double y0 = top + (bottom - top) * ((double) i / bands);
                    double y1 = i + 1 == bands ? bottom : top + (bottom - top) * ((double) (i + 1) / bands);
                    double sample = y0 + (y1 - y0) / 2;
                    Interval outside = intersect(outer, sample);
                    if (outside == null) continue;
                    Interval hole = intersect(inner, sample);
                    if (hole == null) {
                        add(result, bounds, outside.left, outside.right, y0, y1);
                    } else {
                        add(result, bounds, outside.left, Math.min(outside.right, hole.left), y0, y1);
                        add(result, bounds, Math.max(outside.left, hole.right), outside.right, y0, y1);
                    }
                }
            }
            previous = bottom;
        }
        return List.copyOf(result);
    }

    /** Convex polygon's horizontal intersection; horizontal edges use half-open y ownership. */
    private static Interval intersect(List<Point> polygon, double y) {
        double left = Double.POSITIVE_INFINITY, right = Double.NEGATIVE_INFINITY;
        for (int i = 0; i < polygon.size(); i++) {
            Point a = polygon.get(i), b = polygon.get((i + 1) % polygon.size());
            if ((a.y <= y && y < b.y) || (b.y <= y && y < a.y)) {
                double x = a.x + (b.x - a.x) * ((y - a.y) / (b.y - a.y));
                left = Math.min(left, x);
                right = Math.max(right, x);
            }
        }
        return right > left ? new Interval(left, right) : null;
    }

    private static void add(List<Rect> result, Rect bounds, double left, double right, double top, double bottom) {
        if (right > left && bottom > top) {
            result.add(new Rect(bounds.x() + left, bounds.y() + top, right - left, bottom - top));
        }
    }

    private static Point[][] quarters() {
        Point[][] result = new Point[4][ARC_SEGMENTS + 1];
        for (int sector = 0; sector < 4; sector++) {
            for (int i = 0; i <= ARC_SEGMENTS; i++) {
                // Same angle calculation and signs as S:586-601 (d6=4, d7=0, n2=10).
                double angle = -(90.0 * sector + 90.0 * ((double) i / ARC_SEGMENTS)) * Math.PI / 180;
                double x = sourceCos(angle), y = -sourceCos(angle - Math.PI / 2);
                // Cardinal sin/cos residues (~1e-16) must not create almost-zero-height bands.
                result[sector][i] = new Point(Math.abs(x) < 1e-14 ? 0 : x, Math.abs(y) < 1e-14 ? 0 : y);
            }
        }
        return result;
    }

    /** R/client/util/HRHHIHCRCCIORIOOIIHROOIIRHIOHH.java:16-28,47-49: 16384-step cosine LUT. */
    private static double sourceCos(double radians) {
        int index = (int) (radians / (Math.PI * 2) % 1 * 16384);
        if (index < 0) index += 16384;
        double sign = index >= 8192 ? -1 : 1;
        if (index >= 8192) index -= 8192;
        return sign * Math.cos((double) ((float) index / 8192.0f) * Math.PI);
    }

    private record Point(double x, double y) {}
    private record Interval(double left, double right) {}
}
