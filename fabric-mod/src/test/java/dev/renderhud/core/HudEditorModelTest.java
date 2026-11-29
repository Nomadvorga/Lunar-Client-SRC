package dev.renderhud.core;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class HudEditorModelTest {
    @Test
    void groupDragMovesSelectedWidgetsAndReleaseIsTheSaveBoundary() {
        var state = HudEditorModel.State.of(
                new HudEditorModel.Widget("fps", HudAnchor.TOP_LEFT,
                        new HudPlacement.Offsets(10, 20), 56, 18, 1),
                new HudEditorModel.Widget("coordinates", HudAnchor.TOP_LEFT,
                        new HudPlacement.Offsets(10, 50), 60, 40, 1))
                .select("fps", false).select("coordinates", true);

        var moved = HudEditorModel.drag(state, 5.5, -3.25, 320, 180, 0);
        assertEquals(15.5f, moved.widgets().get("fps").offsets().x());
        assertEquals(46.75f, moved.widgets().get("coordinates").offsets().y());
        assertTrue(HudEditorModel.release(moved).save());
    }

    @Test
    void changingAnchorPreservesScreenOriginAndCenterSnapUsesThreshold() {
        var state = HudEditorModel.State.of(new HudEditorModel.Widget("fps", HudAnchor.TOP_LEFT,
                new HudPlacement.Offsets(149, 71), 20, 10, 1)).select("fps", false);
        var snapped = HudEditorModel.drag(state, 1, 0, 320, 180, 3);
        var before = snapped.widgets().get("fps").placement(320, 180);
        var changed = HudEditorModel.changeAnchor(snapped, "fps", HudAnchor.TOP_RIGHT, 320, 180);
        var after = changed.widgets().get("fps").placement(320, 180);
        assertEquals(before.screenX(), after.screenX(), 0.0001);
        assertEquals(before.screenY(), after.screenY(), 0.0001);
    }

    @Test
    void sourceDragUsesAsymmetricEdgeCorrectionsAndRightButtonSkipsThem() {
        var state = HudEditorModel.State.of(new HudEditorModel.Widget("fps", HudAnchor.TOP_LEFT,
                new HudPlacement.Offsets(20, 20), 10, 10, 1));
        var left = HudEditorModel.beginDrag(state, "fps", 22, 22, 0, 100, 100);

        var corrected = HudEditorModel.updateDrag(left, 90, 90, 100, 100, false)
                .state().widgets().get("fps");
        assertEquals(88.5f, corrected.placement(100, 100).screenX());
        assertEquals(88.0f, corrected.placement(100, 100).screenY());

        var rightDrag = HudEditorModel.beginDrag(state, "fps", 22, 22, 0, 100, 100);
        var uncapped = HudEditorModel.updateDrag(rightDrag, 0, 0, 100, 100, true)
                .state().widgets().get("fps");
        assertEquals(0.0f, uncapped.placement(100, 100).screenX());
        assertEquals(0.0f, uncapped.placement(100, 100).screenY());
    }

    @Test
    void centerSnapUsesStrictFivePixelThreshold() {
        var exactlyFive = HudEditorModel.State.of(new HudEditorModel.Widget("fps", HudAnchor.TOP_LEFT,
                new HudPlacement.Offsets(48, 48), 10, 10, 1)).select("fps", false);
        var nearCenter = HudEditorModel.State.of(new HudEditorModel.Widget("fps", HudAnchor.TOP_LEFT,
                new HudPlacement.Offsets(47, 47), 10, 10, 1)).select("fps", false);

        assertEquals(48.0f, HudEditorModel.snap(exactlyFive, 100, 100, 5)
                .widgets().get("fps").offsets().x());
        assertEquals(43.0f, HudEditorModel.snap(nearCenter, 100, 100, 5)
                .widgets().get("fps").offsets().x());
    }

    @Test
    void peerSnapUsesSourcePriorityAndInclusiveTwoPixelTolerance() {
        var moving = new HudEditorModel.Widget("moving", HudAnchor.TOP_LEFT,
                new HudPlacement.Offsets(18, 18), 10, 10, 1);
        var peer = new HudEditorModel.Widget("peer", HudAnchor.TOP_LEFT,
                new HudPlacement.Offsets(30, 18), 10, 10, 1);
        var state = HudEditorModel.State.of(moving, peer).select("moving", false);

        var snapped = HudEditorModel.sourceSnap(state, "moving", 10, 10,
                100, 100, true, true).widgets().get("moving");
        assertEquals(22.0f, snapped.placement(100, 100).screenX());

        var outside = HudEditorModel.State.of(moving,
                new HudEditorModel.Widget("peer", HudAnchor.TOP_LEFT,
                        new HudPlacement.Offsets(31, 18), 10, 10, 1)).select("moving", false);
        assertEquals(20.0f, HudEditorModel.sourceSnap(outside, "moving", 10, 10,
                100, 100, true, true).widgets().get("moving").placement(100, 100).screenX());
    }

    @Test
    void releaseReanchorsByScreenCenterAndQuickRightReleaseResetsOffsets() {
        var state = HudEditorModel.State.of(new HudEditorModel.Widget("fps", HudAnchor.TOP_LEFT,
                new HudPlacement.Offsets(80, 20), 10, 10, 1));
        var placement = state.widgets().get("fps").placement(100, 100);
        var drag = HudEditorModel.beginDrag(state, "fps", placement.screenX(), placement.screenY(),
                0, 100, 100);
        var before = drag.state().widgets().get("fps").placement(100, 100);
        var release = HudEditorModel.release(drag, 100, 100, 1000, false);
        var after = release.state().widgets().get("fps");

        assertEquals(HudAnchor.TOP_RIGHT, after.anchor());
        assertEquals(before.screenX(), after.placement(100, 100).screenX(), 0.0001);
        assertEquals(before.screenY(), after.placement(100, 100).screenY(), 0.0001);

        var right = HudEditorModel.beginDrag(state, "fps", placement.screenX(), placement.screenY(),
                1, 100, 100);
        var quick = HudEditorModel.release(right, 100, 100, 250, false)
                .state().widgets().get("fps");
        assertEquals(0.0f, quick.offsets().x());
        assertEquals(0.0f, quick.offsets().y());
    }

    @Test
    void pressKeepsAnExistingSelectionAndCtrlAddsToIt() {
        var state = HudEditorModel.State.of(
                new HudEditorModel.Widget("a", HudAnchor.TOP_LEFT, new HudPlacement.Offsets(40, 40), 10, 10, 1),
                new HudEditorModel.Widget("b", HudAnchor.TOP_LEFT, new HudPlacement.Offsets(100, 100), 10, 10, 1))
                .select("a", false);

        assertEquals(java.util.Set.of("b"),
                HudEditorModel.beginDrag(state, "b", 105, 105, 0, 200, 200, false).state().selected());
        assertEquals(java.util.Set.of("a", "b"),
                HudEditorModel.beginDrag(state, "b", 105, 105, 0, 200, 200, true).state().selected());
        assertEquals(java.util.Set.of("a"),
                HudEditorModel.beginDrag(state, "a", 45, 45, 0, 200, 200, false).state().selected());
    }

    @Test
    void followersMoveWithThePrimaryOnceItHasMoved() {
        var state = HudEditorModel.State.of(
                new HudEditorModel.Widget("a", HudAnchor.TOP_LEFT, new HudPlacement.Offsets(40, 40), 10, 10, 1),
                new HudEditorModel.Widget("b", HudAnchor.TOP_LEFT, new HudPlacement.Offsets(100, 100), 10, 10, 1))
                .select("a", false).select("b", true);
        var drag = HudEditorModel.beginDrag(state, "a", 45, 45, 0, 200, 200, false);

        var moved = HudEditorModel.updateDrag(drag, 55, 50, 200, 200, false).state();
        assertEquals(new HudPlacement.Offsets(50, 45), moved.widgets().get("a").offsets());
        assertEquals(new HudPlacement.Offsets(110, 105), moved.widgets().get("b").offsets());
    }

    @Test
    void edgeCorrectionsReportTheSourceGuideLines() {
        var state = HudEditorModel.State.of(new HudEditorModel.Widget("fps", HudAnchor.TOP_LEFT,
                new HudPlacement.Offsets(20, 20), 10, 10, 1));
        var drag = HudEditorModel.beginDrag(state, "fps", 22, 22, 0, 100, 100);

        var guides = HudEditorModel.updateDrag(drag, 90, 90, 100, 100, false).guides();
        assertEquals(java.util.List.of(new HudEditorModel.Guide(true, 99.0f),
                new HudEditorModel.Guide(false, 98.5f)), guides);
    }
}
