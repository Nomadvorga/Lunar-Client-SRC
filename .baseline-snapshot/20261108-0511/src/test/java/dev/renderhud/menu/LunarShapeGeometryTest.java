package dev.renderhud.menu;

import dev.renderhud.menu.ModBrowserLayout.Rect;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.ArrayList;
import java.util.List;

import static dev.renderhud.menu.LunarShapeGeometry.*;
import static org.junit.jupiter.api.Assertions.*;

class LunarShapeGeometryTest {
    private static final double EPSILON = 1e-9;
    // Independent ideal-trig reference for the source's TEN chords, not a circular-area formula.
    private static final double QUARTER_CUTOUT = 1 - 5 * Math.sin(Math.PI / 20);

    @ParameterizedTest
    @CsvSource({"0,0", "0.5,0.25", "2,1", "4,2", "5,2.5", "6,3", "8,4", "9,4.5"})
    void sourceFillArgumentIsADiameterButOutlineAndCircleArgumentsAreRadii(double argument, double fillRadius) {
        assertEquals(fillRadius, roundedRadius(argument), EPSILON);
        assertEquals(argument, outlineRadius(argument), EPSILON);
        assertEquals(argument, circleRadius(argument), EPSILON);
        assertEquals(1, outlineThickness(), EPSILON);
    }

    @ParameterizedTest
    @ValueSource(doubles = {-1, -100, Double.NaN, Double.NEGATIVE_INFINITY, Double.POSITIVE_INFINITY})
    void invalidRadiusConversionsAreFiniteAndZero(double value) {
        assertEquals(0, roundedRadius(value));
        assertEquals(0, outlineRadius(value));
        assertEquals(0, circleRadius(value));
    }

    @Test void cornerBitsFollowSourceBooleanOrderRatherThanClockwiseBitOrder() {
        assertEquals(1, TOP_LEFT);
        assertEquals(2, TOP_RIGHT);
        assertEquals(4, BOTTOM_LEFT);
        assertEquals(8, BOTTOM_RIGHT);
        assertEquals(15, ALL_CORNERS);
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15})
    void fillPreservesEveryCornerMaskBoundsAreaAndSingleAlphaCoverage(int mask) {
        Rect bounds = new Rect(10.125, -4.375, 20, 12);
        List<Rect> fill = fill(bounds, 8, mask); // Source literal 8 -> effective radius 4.
        assertSpans(fill, bounds);
        assertEquals(240 - Integer.bitCount(mask) * QUARTER_CUTOUT * 16, area(fill), .015);
        assertCornerCoverage(fill, bounds, mask, .01);
        assertTrue(covers(fill, bounds.x() + 10, bounds.y() + .01));
        assertTrue(covers(fill, bounds.x() + .01, bounds.y() + 6));
        assertEquals(fill, fill(bounds, 8, mask));
        assertEquals(fill, fill(bounds, 8, mask | 0x700));
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15})
    void outlinePreservesEveryCornerMaskAndUsesConcentricOutwardGeometry(int mask) {
        Rect bounds = new Rect(-3.125, 9.375, 20, 12);
        Rect expanded = new Rect(bounds.x() - 1, bounds.y() - 1, 22, 14);
        List<Rect> border = outline(bounds, 5, mask);
        assertSpans(border, expanded);
        // Outer radius 5 on expanded bounds; inner radius 4 on nominal bounds. No inset stroke.
        double expected = 22 * 14 - 240 - Integer.bitCount(mask) * QUARTER_CUTOUT * (25 - 16);
        assertEquals(expected, area(border), .015);
        assertCornerCoverage(border, expanded, mask, .01);
        assertFalse(covers(border, bounds.x() + 10, bounds.y() + 6));
        assertEquals(border, outline(bounds, 5, mask));
        assertEquals(border, outline(bounds, 5, mask | 0x700));
    }

    @ParameterizedTest
    @CsvSource({"28,30,0", "18,20,0", "18,20,10"})
    void booleanWidgetCioOutlineMatchesItsActualNominalBoundsAndThePrecedingFillExterior(
            double nominalWidth, double outerWidth, double travel) {
        // Source widget IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.java:65-70:
        // OOCO...(x+travel,y+2,outerWidth,10,5,color,true,true,true,true), then
        // CIOO...(x+1+travel,y+3,nominalWidth,8,2.5,0x35FFFFFF,true,true,true,true).
        double x = 100.125 + travel, y = 40.375;
        Rect track = new Rect(x, y + 2, outerWidth, 10);
        Rect nominal = new Rect(x + 1, y + 3, nominalWidth, 8);
        List<Rect> highlight = outline(nominal, 2.5, ALL_CORNERS);
        List<Rect> background = fill(track, 5, ALL_CORNERS);
        assertSpans(highlight, track);
        assertEquals(2.5, outlineRadius(2.5), EPSILON);
        assertEquals(2.5, roundedRadius(5), EPSILON);
        assertEquals(track.x(), highlight.stream().mapToDouble(Rect::x).min().orElseThrow(), EPSILON);
        assertEquals(track.y(), highlight.stream().mapToDouble(Rect::y).min().orElseThrow(), EPSILON);
        assertEquals(track.right(), highlight.stream().mapToDouble(Rect::right).max().orElseThrow(), EPSILON);
        assertEquals(track.bottom(), highlight.stream().mapToDouble(Rect::bottom).max().orElseThrow(), EPSILON);

        // Outer radius = 2.5, inner = 1.5, not 1.25/.25 and not an inset one-unit stroke.
        assertEquals(outerWidth * 10 - nominalWidth * 8
                - 4 * QUARTER_CUTOUT * (2.5 * 2.5 - 1.5 * 1.5), area(highlight), .005);
        List<Rect> middle = row(highlight, y + 7);
        assertEquals(2, middle.size());
        assertEquals(x, middle.getFirst().x(), EPSILON);
        assertEquals(x + 1, middle.getFirst().right(), EPSILON);
        assertEquals(x + outerWidth - 1, middle.getLast().x(), EPSILON);
        assertEquals(x + outerWidth, middle.getLast().right(), EPSILON);
        assertEquals(1, verticalCoverage(highlight, x + outerWidth / 2, y + 1, y + 3), EPSILON);
        assertEquals(1, verticalCoverage(highlight, x + outerWidth / 2, y + 11, y + 13), EPSILON);

        Rect nearTop = highlight.stream().filter(s -> s.x() < x + 2.5
                && s.y() > track.y() + .06 && s.bottom() < track.y() + .3).findFirst().orElseThrow();
        double sample = nearTop.y() + nearTop.height() / 2;
        assertEquals(x + referenceTopLeftX(2.5, sample - track.y()), nearTop.x(), .002);
        assertTrue(covers(highlight, x + 1, y + 3));
        assertTrue(covers(background, x + 1, y + 3));
        assertFalse(covers(highlight, x + 2.5, y + 4.5)); // Shared TL center lies in the hole.
        assertFalse(covers(highlight, x + outerWidth / 2, y + 7));
    }

    @Test void originalEndpointAdjustmentsMakeAllFourStraightBordersExactlyOneUnitOutside() {
        Rect bounds = new Rect(10, 20, 24, 16);
        List<Rect> border = outline(bounds, 5, ALL_CORNERS);
        assertEquals(9, border.stream().mapToDouble(Rect::x).min().orElseThrow(), EPSILON);
        assertEquals(19, border.stream().mapToDouble(Rect::y).min().orElseThrow(), EPSILON);
        assertEquals(35, border.stream().mapToDouble(Rect::right).max().orElseThrow(), EPSILON);
        assertEquals(37, border.stream().mapToDouble(Rect::bottom).max().orElseThrow(), EPSILON);
        for (double y : new double[]{25, 28, 31}) {
            List<Rect> row = row(border, y);
            assertEquals(2, row.size());
            assertEquals(9, row.getFirst().x(), EPSILON);
            assertEquals(10, row.getFirst().right(), EPSILON);
            assertEquals(34, row.getLast().x(), EPSILON);
            assertEquals(35, row.getLast().right(), EPSILON);
        }
        assertEquals(1, verticalCoverage(border, 22, 18, 21), EPSILON);
        assertEquals(1, verticalCoverage(border, 22, 35, 38), EPSILON);
        assertFalse(covers(border, 22, 20.001));
        assertFalse(covers(border, 22, 35.999));
    }

    @Test void curvedBorderUsesRadiusRMinusOneAtTheSameCenterNotHalfTheLiteral() {
        List<Rect> border = outline(new Rect(0, 0, 24, 16), 5, ALL_CORNERS);
        // TL center is (4,4); the source annulus is radially between 4 and 5.
        assertTrue(covers(border, 4 - 4.5 / Math.sqrt(2), 4 - 4.5 / Math.sqrt(2)));
        assertFalse(covers(border, 4 - 3.5 / Math.sqrt(2), 4 - 3.5 / Math.sqrt(2)));
        assertFalse(covers(border, 4 - 5.5 / Math.sqrt(2), 4 - 5.5 / Math.sqrt(2)));
        // The curved stroke legitimately enters nominal bounds near the corners.
        assertTrue(covers(border, .8, .8));
        assertFalse(covers(border, .8, 8));
    }

    @Test void scanlinesFollowTenSourceChordsRatherThanAnIdealCircle() {
        List<Rect> shape = fill(new Rect(0, 0, 40, 30), 20, ALL_CORNERS);
        // At a y between 18 and 27 degrees from the top, use the line between vertices.
        Rect band = shape.stream().filter(s -> s.y() > .6 && s.bottom() < 1.2).findFirst().orElseThrow();
        double y = band.y() + band.height() / 2;
        double chordX = referenceTopLeftX(10, y);
        assertEquals(chordX, band.x(), .005); // Source LUT differs from ideal trig by < .004 here.
        double circularX = 10 - Math.sqrt(100 - (10 - y) * (10 - y));
        assertTrue(band.x() - circularX > .01, "A perfect-circle replacement loses the source's faceting");
    }

    @Test void fillClampHappensBeforeHalvingAndDoesNotClampToAFullGuiRadius() {
        Rect bounds = new Rect(0, 0, 20, 4);
        assertEquals(fill(bounds, 4, ALL_CORNERS), fill(bounds, 100, ALL_CORNERS));
        assertEquals(80 - 4 * QUARTER_CUTOUT * 4, area(fill(bounds, 100, ALL_CORNERS)), .005);
        assertTrue(covers(fill(bounds, 4, BOTTOM_LEFT | BOTTOM_RIGHT), .01, .01));
        assertFalse(covers(fill(bounds, 4, BOTTOM_LEFT | BOTTOM_RIGHT), .01, 3.99));
    }

    @Test void squaredAndZeroRadiusFillsAreSolidRectanglesWithoutSeamsOrDoubleCoverage() {
        Rect bounds = new Rect(.1, -.3, 9.7, 3.35);
        for (List<Rect> shape : List.of(fill(bounds, 0, ALL_CORNERS), fill(bounds, 8, 0),
                fill(bounds, -1, ALL_CORNERS), fill(bounds, Double.NaN, ALL_CORNERS))) {
            assertSpans(shape, bounds);
            assertEquals(bounds.width() * bounds.height(), area(shape), EPSILON);
            for (Rect span : shape) {
                assertEquals(bounds.x(), span.x(), EPSILON);
                assertEquals(bounds.width(), span.width(), EPSILON);
            }
            assertTrue(covers(shape, bounds.x() + .001, bounds.y() + .001));
            assertFalse(covers(shape, bounds.right(), bounds.y() + 1));
        }
    }

    @Test void squaredAndZeroRadiusOutlinesRetainTheirHoleAndRectangularCornerJoins() {
        Rect bounds = new Rect(0, 0, 10, 6);
        for (List<Rect> border : List.of(outline(bounds, 0, ALL_CORNERS), outline(bounds, 3, 0),
                outline(bounds, -1, ALL_CORNERS), outline(bounds, Double.NaN, ALL_CORNERS))) {
            assertSpans(border, new Rect(-1, -1, 12, 8));
            assertEquals(36, area(border), EPSILON);
            assertTrue(covers(border, -.9, -.9));
            assertTrue(covers(border, 10.9, -.9));
            assertTrue(covers(border, -.9, 6.9));
            assertTrue(covers(border, 10.9, 6.9));
            assertFalse(covers(border, .001, .001));
            assertFalse(covers(border, 9.999, 5.999));
        }
    }

    @Test void tinyBoundsAndArgumentsStayFiniteAndDoNotTurnAnOutwardBorderIntoASolidBox() {
        Rect bounds = new Rect(.125, .375, .01, .02);
        List<Rect> filled = fill(bounds, .001, ALL_CORNERS);
        assertSpans(filled, bounds);
        assertTrue(area(filled) > 0 && area(filled) <= .0002);
        for (double radius : new double[]{0, .001, 1, 8, Double.MAX_VALUE}) {
            List<Rect> border = outline(bounds, radius, ALL_CORNERS);
            assertSpans(border, new Rect(bounds.x() - 1, bounds.y() - 1, 2.01, 2.02));
            assertFalse(covers(border, .13, .385));
        }
        assertEquals(outline(bounds, 1, ALL_CORNERS), outline(bounds, .001, ALL_CORNERS));
        assertEquals(outline(bounds, 1.005, ALL_CORNERS), outline(bounds, 8, ALL_CORNERS));
        Rect subBand = new Rect(0, 0, .00001, .00002);
        assertEquals(.0000000002, area(fill(subBand, 0, 0)), 1e-20);
    }

    @Test void nullEmptyReversedNonfiniteAndOverflowingBoundsHaveNoGeometry() {
        Rect[] invalid = {null, new Rect(0, 0, 0, 1), new Rect(0, 0, 1, 0),
                new Rect(0, 0, -1, 2), new Rect(0, 0, 2, -1),
                new Rect(Double.NaN, 0, 10, 10), new Rect(0, Double.POSITIVE_INFINITY, 10, 10),
                new Rect(0, 0, Double.NaN, 10), new Rect(0, 0, 10, Double.NEGATIVE_INFINITY),
                new Rect(Double.MAX_VALUE, 0, Double.MAX_VALUE, 1)};
        for (Rect bounds : invalid) {
            assertTrue(fill(bounds, 4, ALL_CORNERS).isEmpty());
            assertTrue(outline(bounds, 4, ALL_CORNERS).isEmpty());
        }
    }

    @Test void resultsAreImmutableAndStableUnderTranslation() {
        Rect bounds = new Rect(0, 0, 12, 9);
        List<Rect> base = fill(bounds, 4, ALL_CORNERS);
        List<Rect> shifted = fill(new Rect(20.25, -30.5, 12, 9), 4, ALL_CORNERS);
        assertEquals(base.size(), shifted.size());
        for (int i = 0; i < base.size(); i++) {
            assertEquals(base.get(i).x() + 20.25, shifted.get(i).x(), EPSILON);
            assertEquals(base.get(i).y() - 30.5, shifted.get(i).y(), EPSILON);
            assertEquals(base.get(i).width(), shifted.get(i).width(), EPSILON);
            assertEquals(base.get(i).height(), shifted.get(i).height(), EPSILON);
        }
        assertThrows(UnsupportedOperationException.class, () -> base.clear());
        assertThrows(UnsupportedOperationException.class, () -> outline(bounds, 4, 15).clear());
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15})
    void sourceMeshesRetainEveryCornerFlagPartitionAreaWindingAndSingleAlphaCoverage(int mask) {
        Rect bounds = new Rect(.125, -.375, 20, 12);
        List<Quad> filled = fillQuads(bounds, 8, mask);
        List<Quad> border = outlineQuads(bounds, 5, mask);
        int rounded = Integer.bitCount(mask);
        assertEquals(14 + 18 * rounded, filled.size()); // Three rectangles; square=2, rounded=20 triangles.
        assertEquals(24 + 16 * rounded, border.size()); // Four strips; square=4, rounded=20 triangles.
        assertMesh(filled, bounds);
        assertMesh(border, new Rect(bounds.x() - 1, bounds.y() - 1, 22, 14));
        assertEquals(240 - rounded * QUARTER_CUTOUT * 16, meshArea(filled), .015);
        assertEquals(68 - rounded * QUARTER_CUTOUT * 9, meshArea(border), .015);
        assertEquals(area(fill(bounds, 8, mask)), meshArea(filled), EPSILON);
        assertEquals(area(outline(bounds, 5, mask)), meshArea(border), EPSILON);
        assertNoTriangleOverlap(filled);
        assertNoTriangleOverlap(border);
        assertFalse(meshCovers(border, 10, 6));
        double[] xs = {.145, 20.105, .145, 20.105};
        double[] ys = {-.355, -.355, 11.605, 11.605};
        for (int i = 0; i < 4; i++) assertEquals((mask & (1 << i)) == 0, meshCovers(filled, xs[i], ys[i]));
        assertEquals(filled, fillQuads(bounds, 8, mask | 0x700));
        assertEquals(border, outlineQuads(bounds, 5, mask | 0x700));
    }

    @Test void meshFillPreservesRawFloatRectangleArithmeticAndOriginalSubmissionOrder() {
        Rect bounds = new Rect(.100000001, .200000003, 20.2000003, 12.3000005);
        List<Quad> mesh = fillQuads(bounds, 5.0000001, ALL_CORNERS);
        float x = (float) bounds.x(), y = (float) bounds.y();
        float width = (float) bounds.width(), height = (float) bounds.height();
        float r = 2.5f, start = x + r, end = start + (width - r * 2.0f), bottom = y + height;
        assertEquals(86, mesh.size());
        assertEquals(new Quad(new Vertex(start, bottom), new Vertex(end, bottom),
                new Vertex(start, y), new Vertex(start, y)), mesh.getFirst());
        assertEquals(new Quad(new Vertex(end, bottom), new Vertex(end, y),
                new Vertex(start, y), new Vertex(start, y)), mesh.get(1));
        assertEquals(new Vertex(x + r, y + r), mesh.get(6).a()); // TL, after the three rectangles.
        assertEquals(new Vertex(x + width - r, y + r), mesh.get(26).a()); // TR.
        assertEquals(new Vertex(x + r, y + height - r), mesh.get(46).a()); // BL.
        assertEquals(new Vertex(x + width - r, y + height - r), mesh.get(66).a()); // BR.
        assertNotEquals(bounds.x() + 2.5, mesh.getFirst().a().x());
    }

    @Test void meshDoesNotSnapSourceTrigResiduesOrDiscardSourceDegenerateFanTriangles() {
        List<Quad> mesh = fillQuads(new Rect(-2, -2, 20, 12), 4, ALL_CORNERS);
        Quad firstArc = mesh.get(6), secondArc = mesh.get(7);
        assertEquals(new Vertex(0, 0), firstArc.a());
        assertEquals(firstArc.a(), firstArc.b()); // Source inner radius zero, first triangle degenerate.
        assertEquals(-2, firstArc.c().x());
        assertEquals(-Math.cos(Math.PI / 2) * 2, firstArc.c().y());
        assertNotEquals(0, firstArc.c().y());
        assertEquals(firstArc.b(), secondArc.a());
        assertEquals(firstArc.c(), secondArc.c());
        assertEquals(40, mesh.stream().filter(q -> signedTwiceArea(q.a(), q.b(), q.c()) == 0).count());
    }

    @Test void booleanOutlineMeshUsesLiteralArcRadiiLutWindingAndStraightEndpointTriangles() {
        List<Quad> mesh = outlineQuads(new Rect(1, 3, 28, 8), 2.5, ALL_CORNERS);
        assertEquals(88, mesh.size());
        Quad first = mesh.getFirst(), second = mesh.get(1);
        assertEquals(new Vertex(29, 9.5), first.a()); // BR center (27.5,9.5), inner r=1.5.
        assertEquals(new Vertex(30, 9.5), first.c()); // Outer r=2.5, not 1.25.
        // At 9 degrees, source LUT indices resolve to -cos(7783*pi/8192), -cos(3687*pi/8192).
        double cos9 = -Math.cos((7783.0f / 8192.0f) * Math.PI);
        double sin9 = Math.cos((3687.0f / 8192.0f) * Math.PI);
        assertEquals(new Vertex(27.5 + cos9 * 1.5, 9.5 + sin9 * 1.5), first.b());
        assertEquals(first.b(), second.a());
        assertEquals(new Vertex(27.5 + cos9 * 2.5, 9.5 + sin9 * 2.5), second.b());
        assertEquals(first.c(), second.c());
        // S:527/703-709/688-700: bottom strip endpoints [2.5,27.5] x [11,12].
        assertEquals(new Quad(new Vertex(27.5, 11), new Vertex(2.5, 11),
                new Vertex(27.5, 12), new Vertex(27.5, 12)), mesh.get(80));
        assertMesh(mesh, new Rect(0, 2, 30, 10));
        assertNoTriangleOverlap(mesh);
        assertTrue(meshCovers(mesh, 1, 3));
        assertFalse(meshCovers(mesh, 2.5, 4.5));
        assertFalse(meshCovers(mesh, 15, 7));
        assertEquals(area(outline(new Rect(1, 3, 28, 8), 2.5, 15)), meshArea(mesh), EPSILON);
    }

    @Test void meshFillClampZeroRadiusAndSquaredPathsRetainSourceRectangularPartitions() {
        Rect bounds = new Rect(0, 0, 20, 4);
        assertEquals(fillQuads(bounds, 4, 15), fillQuads(bounds, 100, 15));
        assertEquals(fillQuads(bounds, 4, 15), fillQuads(bounds, Double.MAX_VALUE, 15));
        for (List<Quad> mesh : List.of(fillQuads(bounds, 0, 15), fillQuads(bounds, 4, 0),
                fillQuads(bounds, -1, 15), fillQuads(bounds, Double.NaN, 15))) {
            assertMesh(mesh, bounds);
            assertNoTriangleOverlap(mesh);
            assertEquals(80, meshArea(mesh), EPSILON);
            assertTrue(meshCovers(mesh, .01, .01));
            assertTrue(meshCovers(mesh, 19.99, 3.99));
        }
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15})
    void meshOutlineSafetyExtensionAvoidsReversedEndpointOverlapsAndRetainsTinyHoles(int mask) {
        Rect tiny = new Rect(.125, .375, .01, .02);
        for (double radius : new double[]{0, .001, 1, 1.5, 8, Double.NaN, Double.MAX_VALUE}) {
            List<Quad> mesh = outlineQuads(tiny, radius, mask);
            assertMesh(mesh, new Rect(-.875, -.625, 2.01, 2.02));
            assertNoTriangleOverlap(mesh);
            assertFalse(meshCovers(mesh, .13, .385));
        }
        // The source's square-TR r=1.5 path reverses its inclusive horizontal interval.
        Rect bounds = new Rect(0, 0, 20, 12);
        List<Quad> small = outlineQuads(bounds, 1.5, mask);
        assertMesh(small, new Rect(-1, -1, 22, 14));
        assertNoTriangleOverlap(small);
        assertEquals(area(outline(bounds, 1.5, mask)), meshArea(small), EPSILON);
        // At r=3, nominal width=4 makes the source's common horizontal interval reverse.
        List<Quad> oversized = outlineQuads(new Rect(0, 0, 4, 8), 100, mask);
        assertMesh(oversized, new Rect(-1, -1, 6, 10));
        assertNoTriangleOverlap(oversized);
        assertFalse(meshCovers(oversized, 2, 4));
    }

    @Test void circleMeshUsesSourceThirtySegmentFanPhaseDoubleCenterAndLutRadius() {
        double cx = .10000000000001, cy = -.30000000000001, radius = 3;
        List<Quad> mesh = circleQuads(cx, cy, radius);
        assertEquals(30, mesh.size());
        assertMesh(mesh, new Rect(cx - radius, cy - radius, 2 * radius, 2 * radius));
        assertNoTriangleOverlap(mesh);
        assertEquals(15 * radius * radius * Math.sin(Math.PI * 2 / 30), meshArea(mesh), .015);
        for (Quad quad : mesh) {
            assertEquals(new Vertex(cx, cy), quad.a());
            assertEquals(radius, Math.hypot(quad.b().x() - cx, quad.b().y() - cy), .0015);
            assertEquals(radius, Math.hypot(quad.c().x() - cx, quad.c().y() - cy), .0015);
        }
        // S:804 begins at -step, so the first perimeter vertex is +12 degrees in GUI XY.
        assertEquals(cx + radius * Math.cos((546.0f / 8192.0f) * Math.PI), mesh.getFirst().b().x());
        assertEquals(cy - radius * Math.cos((4643.0f / 8192.0f) * Math.PI), mesh.getFirst().b().y());
        assertEquals(cx + radius, mesh.getFirst().c().x());
        assertTrue(meshCovers(mesh, cx + .1, cy + .1));
        assertFalse(meshCovers(mesh, cx + 3.01, cy));
        assertNotEquals(mesh.getFirst().b(), mesh.getLast().c()); // Preserve the LUT's closure residue.
        assertThrows(UnsupportedOperationException.class, () -> mesh.clear());
    }

    @Test void meshesRejectInvalidFloatCollapsedOrOverflowingInputsAndAreImmutable() {
        Rect[] invalid = {null, new Rect(0, 0, 0, 1), new Rect(0, 0, -1, 2),
                new Rect(Double.NaN, 0, 10, 10), new Rect(0, 0, 10, Double.POSITIVE_INFINITY),
                new Rect(0, 0, Double.MIN_VALUE, 1), new Rect(1e40, 0, 1e35, 1),
                new Rect(Float.MAX_VALUE / 2, 0, Float.MAX_VALUE, 1)};
        for (Rect bounds : invalid) {
            assertTrue(fillQuads(bounds, 4, 15).isEmpty());
            assertTrue(outlineQuads(bounds, 4, 15).isEmpty());
        }
        for (double radius : new double[]{0, -1, Double.NaN, Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY}) {
            assertTrue(circleQuads(0, 0, radius).isEmpty());
        }
        assertTrue(circleQuads(Double.NaN, 0, 1).isEmpty());
        assertTrue(circleQuads(0, Double.POSITIVE_INFINITY, 1).isEmpty());
        assertTrue(circleQuads(0, 0, Double.MAX_VALUE).isEmpty());
        Rect bounds = new Rect(0, 0, 20, 12);
        assertThrows(UnsupportedOperationException.class, () -> fillQuads(bounds, 4, 15).clear());
        assertThrows(UnsupportedOperationException.class, () -> outlineQuads(bounds, 4, 15).clear());
        assertEquals(fillQuads(bounds, 4, 15), fillQuads(bounds, 4, 15));
        assertEquals(outlineQuads(bounds, 4, 15), outlineQuads(bounds, 4, 15));
        assertEquals(circleQuads(1, 2, 3), circleQuads(1, 2, 3));
    }

    private static void assertCornerCoverage(List<Rect> spans, Rect bounds, int mask, double inset) {
        double[] xs = {bounds.x() + inset, bounds.right() - inset, bounds.x() + inset, bounds.right() - inset};
        double[] ys = {bounds.y() + inset, bounds.y() + inset, bounds.bottom() - inset, bounds.bottom() - inset};
        for (int i = 0; i < 4; i++) assertEquals((mask & (1 << i)) == 0, covers(spans, xs[i], ys[i]));
    }

    private static void assertSpans(List<Rect> spans, Rect bounds) {
        assertFalse(spans.isEmpty());
        for (int i = 0; i < spans.size(); i++) {
            Rect a = spans.get(i);
            assertTrue(Double.isFinite(a.x()) && Double.isFinite(a.y())
                    && Double.isFinite(a.width()) && Double.isFinite(a.height()));
            assertTrue(a.width() > 0 && a.height() > 0 && a.height() <= .25 + EPSILON);
            assertTrue(a.x() >= bounds.x() - EPSILON && a.y() >= bounds.y() - EPSILON);
            assertTrue(a.right() <= bounds.right() + EPSILON && a.bottom() <= bounds.bottom() + EPSILON);
            if (i > 0) assertTrue(a.y() >= spans.get(i - 1).y());
            for (int j = 0; j < i; j++) {
                Rect b = spans.get(j);
                double overlapX = Math.min(a.right(), b.right()) - Math.max(a.x(), b.x());
                double overlapY = Math.min(a.bottom(), b.bottom()) - Math.max(a.y(), b.y());
                assertTrue(overlapX <= EPSILON || overlapY <= EPSILON, "Translucent spans overlap");
            }
        }
    }

    private static double area(List<Rect> spans) {
        return spans.stream().mapToDouble(r -> r.width() * r.height()).sum();
    }

    private static boolean covers(List<Rect> spans, double x, double y) {
        return spans.stream().anyMatch(s -> s.contains(x, y));
    }

    private static List<Rect> row(List<Rect> spans, double y) {
        return spans.stream().filter(s -> s.y() <= y && y < s.bottom()).toList();
    }

    private static double verticalCoverage(List<Rect> spans, double x, double top, double bottom) {
        return spans.stream().filter(s -> s.x() <= x && x < s.right())
                .mapToDouble(s -> Math.max(0, Math.min(bottom, s.bottom()) - Math.max(top, s.y()))).sum();
    }

    private static double referenceTopLeftX(double radius, double y) {
        for (int i = 0; i < 10; i++) {
            double a = Math.toRadians(i * 9), b = Math.toRadians((i + 1) * 9);
            double ya = radius * (1 - Math.cos(a)), yb = radius * (1 - Math.cos(b));
            if (ya <= y && y <= yb) {
                double xa = radius * (1 - Math.sin(a)), xb = radius * (1 - Math.sin(b));
                return xa + (xb - xa) * (y - ya) / (yb - ya);
            }
        }
        throw new AssertionError("Reference y outside top-left quarter");
    }

    private static void assertMesh(List<Quad> mesh, Rect bounds) {
        assertFalse(mesh.isEmpty());
        for (Quad quad : mesh) {
            assertEquals(quad.c(), quad.d(), "Every source triangle must pad its last vertex for QUADS");
            for (Vertex vertex : List.of(quad.a(), quad.b(), quad.c(), quad.d())) {
                assertTrue(Double.isFinite(vertex.x()) && Double.isFinite(vertex.y()));
                assertTrue(Float.isFinite((float) vertex.x()) && Float.isFinite((float) vertex.y()));
                assertTrue(vertex.x() >= bounds.x() - 1e-7 && vertex.x() <= bounds.right() + 1e-7);
                assertTrue(vertex.y() >= bounds.y() - 1e-7 && vertex.y() <= bounds.bottom() + 1e-7);
            }
            assertTrue(signedTwiceArea(quad.a(), quad.b(), quad.c()) <= EPSILON,
                    "Source winding must be retained in GUI XY");
        }
    }

    private static double signedTwiceArea(Vertex a, Vertex b, Vertex c) {
        return (b.x() - a.x()) * (c.y() - a.y()) - (b.y() - a.y()) * (c.x() - a.x());
    }

    private static double meshArea(List<Quad> mesh) {
        return mesh.stream().mapToDouble(q -> Math.abs(signedTwiceArea(q.a(), q.b(), q.c())) / 2).sum();
    }

    private static boolean meshCovers(List<Quad> mesh, double x, double y) {
        Vertex p = new Vertex(x, y);
        for (Quad q : mesh) {
            if (Math.abs(signedTwiceArea(q.a(), q.b(), q.c())) < 1e-14) continue;
            if (signedTwiceArea(q.a(), q.b(), p) <= 1e-12
                    && signedTwiceArea(q.b(), q.c(), p) <= 1e-12
                    && signedTwiceArea(q.c(), q.a(), p) <= 1e-12) return true;
        }
        return false;
    }

    /** Independent convex clipping measures actual overlap area, rather than sampling a pixel grid. */
    private static void assertNoTriangleOverlap(List<Quad> mesh) {
        for (int i = 0; i < mesh.size(); i++) {
            Quad a = mesh.get(i);
            if (Math.abs(signedTwiceArea(a.a(), a.b(), a.c())) < 1e-14) continue;
            for (int j = 0; j < i; j++) {
                Quad b = mesh.get(j);
                if (Math.abs(signedTwiceArea(b.a(), b.b(), b.c())) < 1e-14) continue;
                List<Vertex> clipped = List.of(a.a(), a.b(), a.c());
                Vertex[] edges = {b.a(), b.b(), b.c()};
                for (int edge = 0; edge < 3 && !clipped.isEmpty(); edge++) {
                    clipped = clipClockwise(clipped, edges[edge], edges[(edge + 1) % 3]);
                }
                double twiceArea = 0;
                for (int k = 1; k + 1 < clipped.size(); k++) {
                    twiceArea += signedTwiceArea(clipped.getFirst(), clipped.get(k), clipped.get(k + 1));
                }
                assertTrue(Math.abs(twiceArea) / 2 < 1e-8,
                        "Translucent triangles overlap: " + i + "/" + j + " area=" + Math.abs(twiceArea) / 2);
            }
        }
    }

    private static List<Vertex> clipClockwise(List<Vertex> polygon, Vertex edgeA, Vertex edgeB) {
        List<Vertex> result = new ArrayList<>();
        Vertex previous = polygon.getLast();
        double previousDistance = signedTwiceArea(edgeA, edgeB, previous);
        for (Vertex current : polygon) {
            double distance = signedTwiceArea(edgeA, edgeB, current);
            if ((distance <= 0) != (previousDistance <= 0)) {
                double t = previousDistance / (previousDistance - distance);
                result.add(new Vertex(previous.x() + (current.x() - previous.x()) * t,
                        previous.y() + (current.y() - previous.y()) * t));
            }
            if (distance <= 0) result.add(current);
            previous = current;
            previousDistance = distance;
        }
        return result;
    }
}
