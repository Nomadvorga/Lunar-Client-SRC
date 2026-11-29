package dev.renderhud.core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/**
 * Pure editor interaction model shared by the Fabric screen and future native
 * editor adapters. Positions are screen-pixel deltas, while anchor changes use
 * the recovered release-time reanchor operation instead of teleporting a HUD.
 */
public final class HudEditorModel {
    private HudEditorModel() {
    }

    public record Widget(String id, HudAnchor anchor, HudPlacement.Offsets offsets,
                         float width, float height, float scale) {
        public Widget {
            Objects.requireNonNull(id, "id");
            Objects.requireNonNull(anchor, "anchor");
            Objects.requireNonNull(offsets, "offsets");
            if (!Float.isFinite(width) || width < 0 || !Float.isFinite(height) || height < 0
                    || !Float.isFinite(scale) || scale <= 0) {
                throw new IllegalArgumentException("widget geometry must be finite");
            }
        }

        public HudPlacement placement(double viewportWidth, double viewportHeight) {
            return HudPlacement.calculate(anchor, viewportWidth, viewportHeight,
                    width, height, offsets.x(), offsets.y(), scale);
        }
    }

    public record State(Map<String, Widget> widgets, Set<String> selected) {
        public State {
            Objects.requireNonNull(widgets, "widgets");
            Objects.requireNonNull(selected, "selected");
            widgets = Collections.unmodifiableMap(new LinkedHashMap<>(widgets));
            selected = Collections.unmodifiableSet(new LinkedHashSet<>(selected));
            if (!widgets.keySet().containsAll(selected)) throw new IllegalArgumentException("Selected widget is missing");
        }

        public static State of(Widget... widgets) {
            LinkedHashMap<String, Widget> values = new LinkedHashMap<>();
            for (Widget widget : widgets) values.put(widget.id(), widget);
            return new State(values, Set.of());
        }

        public State select(String id, boolean additive) {
            if (!widgets.containsKey(id)) throw new IllegalArgumentException("Unknown widget: " + id);
            java.util.LinkedHashSet<String> next = new java.util.LinkedHashSet<>(additive ? selected : Set.of());
            if (!next.add(id)) next.remove(id);
            return new State(widgets, next);
        }
    }

    /** A full-screen 0.5-unit guide line drawn by the editor; vertical lines sit at an x position. */
    public record Guide(boolean vertical, float position) {
    }

    /**
     * The source editor's grab-time state for one primary drag. Followers are the other
     * selected widgets with their offsets at grab time; guides are the lines produced by
     * the latest frame's edge corrections and snaps.
     */
    public record Drag(State state, String primaryId, HudPlacement.Offsets initialOffsets,
                       double grabX, double grabY, double cachedScreenX, double cachedScreenY,
                       int button, boolean moved, double startMouseX, double startMouseY,
                       Map<String, HudPlacement.Offsets> followers, List<Guide> guides) {
        public Drag {
            Objects.requireNonNull(state, "state");
            Objects.requireNonNull(primaryId, "primaryId");
            Objects.requireNonNull(initialOffsets, "initialOffsets");
            if (!state.widgets().containsKey(primaryId)) throw new IllegalArgumentException("Unknown primary widget");
            if (button != 0 && button != 1) throw new IllegalArgumentException("button must be 0 or 1");
            finite(grabX, "grabX");
            finite(grabY, "grabY");
            finite(cachedScreenX, "cachedScreenX");
            finite(cachedScreenY, "cachedScreenY");
            finite(startMouseX, "startMouseX");
            finite(startMouseY, "startMouseY");
            followers = Collections.unmodifiableMap(new LinkedHashMap<>(followers));
            guides = List.copyOf(guides);
        }

        public Drag(State state, String primaryId, HudPlacement.Offsets initialOffsets,
                    double grabX, double grabY, double cachedScreenX, double cachedScreenY,
                    int button, boolean moved) {
            this(state, primaryId, initialOffsets, grabX, grabY, cachedScreenX, cachedScreenY, button, moved,
                    grabX + cachedScreenX, grabY + cachedScreenY, Map.of(), List.of());
        }
    }

    /** Starts a source-style drag from the cached screen origin, without quantizing it. */
    public static Drag beginDrag(State state, String id, double mouseX, double mouseY, int button,
                                 double viewportWidth, double viewportHeight) {
        return beginDrag(state.select(id, false), id, mouseX, mouseY, button, viewportWidth, viewportHeight, false);
    }

    /**
     * Source press: an already selected HUD keeps the selection (group drag); otherwise Ctrl adds
     * it to the selection and a plain press replaces the selection with it.
     */
    public static Drag beginDrag(State state, String id, double mouseX, double mouseY, int button,
                                 double viewportWidth, double viewportHeight, boolean ctrlDown) {
        Objects.requireNonNull(state, "state");
        Objects.requireNonNull(id, "id");
        validateViewport(viewportWidth, viewportHeight);
        finite(mouseX, "mouseX");
        finite(mouseY, "mouseY");
        if (button != 0 && button != 1) throw new IllegalArgumentException("button must be 0 or 1");
        if (!state.widgets().containsKey(id)) throw new IllegalArgumentException("Unknown widget: " + id);

        State selected = state;
        if (!state.selected().contains(id)) {
            LinkedHashSet<String> next = new LinkedHashSet<>(ctrlDown ? state.selected() : Set.of());
            next.add(id);
            selected = new State(state.widgets(), next);
        }
        Widget widget = selected.widgets().get(id);
        HudPlacement placement = widget.placement(viewportWidth, viewportHeight);
        LinkedHashMap<String, HudPlacement.Offsets> followers = new LinkedHashMap<>();
        for (String other : selected.selected()) {
            if (!other.equals(id)) followers.put(other, selected.widgets().get(other).offsets());
        }
        return new Drag(selected, id, widget.offsets(),
                mouseX - placement.screenX(), mouseY - placement.screenY(),
                placement.screenX(), placement.screenY(), button, false, mouseX, mouseY,
                followers, List.of());
    }

    /**
     * Applies one source-style frame update. The screen receives logical
     * Minecraft pixels, while persisted offsets remain the unrounded raw
     * offsets from the grab frame. Edge corrections intentionally match the
     * recovered asymmetric constants.
     */
    public static Drag updateDrag(Drag drag, double mouseX, double mouseY,
                                  double viewportWidth, double viewportHeight,
                                  boolean secondaryButtonHeld) {
        Objects.requireNonNull(drag, "drag");
        validateViewport(viewportWidth, viewportHeight);
        finite(mouseX, "mouseX");
        finite(mouseY, "mouseY");

        Widget original = drag.state().widgets().get(drag.primaryId());
        double candidateScreenX = mouseX - drag.grabX();
        double candidateScreenY = mouseY - drag.grabY();
        boolean allowXPeerSnap = true;
        boolean allowYPeerSnap = true;
        float scaledWidth = original.width() * original.scale();
        float scaledHeight = original.height() * original.scale();
        List<Guide> guides = new ArrayList<>();

        if (!secondaryButtonHeld) {
            if (candidateScreenX <= 4.0) {
                candidateScreenX += 2.0 - candidateScreenX;
                allowXPeerSnap = false;
                guides.add(new Guide(true, 1.5f));
            } else if (candidateScreenX + scaledWidth >= viewportWidth - 2.0 - 2.0) {
                candidateScreenX += viewportWidth - 2.0 - candidateScreenX - scaledWidth + 0.5;
                allowXPeerSnap = false;
                guides.add(new Guide(true, (float) viewportWidth - 2.0f + 1.0f));
            }
            if (candidateScreenY <= 4.0) {
                candidateScreenY += 2.0 - candidateScreenY;
                allowYPeerSnap = false;
                guides.add(new Guide(false, 1.0f));
            } else if (candidateScreenY + scaledHeight >= viewportHeight - 2.0 - 2.0) {
                candidateScreenY += viewportHeight - 2.0 - candidateScreenY - scaledHeight;
                allowYPeerSnap = false;
                guides.add(new Guide(false, (float) viewportHeight - 2.0f + 0.5f));
            }
        }

        HudPlacement.Offsets offsets = new HudPlacement.Offsets(
                (float) ((double) drag.initialOffsets().x()
                        + candidateScreenX - drag.cachedScreenX()),
                (float) ((double) drag.initialOffsets().y()
                        + candidateScreenY - drag.cachedScreenY()));
        State next = replace(drag.state(), new Widget(original.id(), original.anchor(), offsets,
                original.width(), original.height(), original.scale()));

        // The original snap helper is entered for a single left-button drag.
        // Holding the right button skips edge correction but does not erase
        // the left-button snap gate.
        if (drag.button() == 0 && next.selected().size() == 1) {
            Snapped snapped = snap(next, drag.primaryId(), mouseX, mouseY,
                    viewportWidth, viewportHeight, allowXPeerSnap, allowYPeerSnap);
            next = snapped.state();
            guides.addAll(snapped.guides());
        }
        boolean moved = drag.moved()
                || offsets.x() != drag.initialOffsets().x()
                || offsets.y() != drag.initialOffsets().y();
        if (moved) next = moveFollowers(next, drag, mouseX, mouseY, viewportWidth, viewportHeight,
                secondaryButtonHeld);
        return new Drag(next, drag.primaryId(), drag.initialOffsets(), drag.grabX(), drag.grabY(),
                drag.cachedScreenX(), drag.cachedScreenY(), drag.button(), moved,
                drag.startMouseX(), drag.startMouseY(), drag.followers(), guides);
    }

    /**
     * Source follower path: each other selected HUD takes mouse minus its own grab; unless the
     * right button is held an axis is reverted when the HUD would leave [2, extent].
     */
    private static State moveFollowers(State state, Drag drag, double mouseX, double mouseY,
                                       double viewportWidth, double viewportHeight, boolean secondaryButtonHeld) {
        for (Map.Entry<String, HudPlacement.Offsets> entry : drag.followers().entrySet()) {
            Widget widget = state.widgets().get(entry.getKey());
            if (widget == null) continue;
            float x = (float) (entry.getValue().x() + mouseX - drag.startMouseX());
            float y = (float) (entry.getValue().y() + mouseY - drag.startMouseY());
            HudPlacement placement = widget.placement(viewportWidth, viewportHeight);
            float screenX = (float) ((double) (x - widget.offsets().x()) + placement.screenX());
            float screenY = (float) ((double) (y - widget.offsets().y()) + placement.screenY());
            if (!secondaryButtonHeld) {
                if (screenX < 2.0f || screenX + placement.screenWidth() > viewportWidth) x = widget.offsets().x();
                if (screenY < 2.0f || screenY + placement.screenHeight() > viewportHeight) y = widget.offsets().y();
            }
            state = replace(state, new Widget(widget.id(), widget.anchor(), new HudPlacement.Offsets(x, y),
                    widget.width(), widget.height(), widget.scale()));
        }
        return state;
    }

    /** Applies one continuous drag to every selected widget and then snaps. */
    public static State drag(State state, double deltaX, double deltaY,
                             double viewportWidth, double viewportHeight, double snapDistance) {
        Objects.requireNonNull(state, "state");
        finite(deltaX, "deltaX");
        finite(deltaY, "deltaY");
        if (!Double.isFinite(viewportWidth) || viewportWidth < 0
                || !Double.isFinite(viewportHeight) || viewportHeight < 0
                || !Double.isFinite(snapDistance) || snapDistance < 0) {
            throw new IllegalArgumentException("invalid editor viewport or snap distance");
        }
        LinkedHashMap<String, Widget> next = new LinkedHashMap<>(state.widgets());
        for (String id : state.selected()) {
            Widget widget = next.get(id);
            next.put(id, new Widget(widget.id(), widget.anchor(), widget.offsets().translatedBy(deltaX, deltaY),
                    widget.width(), widget.height(), widget.scale()));
        }
        return snap(new State(next, state.selected()), viewportWidth, viewportHeight, snapDistance);
    }

    /** Center/peer snap uses screen bounds and preserves float offsets. */
    public static State snap(State state, double viewportWidth, double viewportHeight, double distance) {
        Objects.requireNonNull(state, "state");
        if (state.selected().isEmpty()) return state;
        LinkedHashMap<String, Widget> next = new LinkedHashMap<>(state.widgets());
        for (String id : state.selected()) {
            Widget widget = next.get(id);
            HudPlacement placement = widget.placement(viewportWidth, viewportHeight);
            double dx = nearest(placement.screenX() + placement.screenWidth() / 2.0,
                    viewportWidth / 2.0, distance);
            double dy = nearest(placement.screenY() + placement.screenHeight() / 2.0,
                    viewportHeight / 2.0, distance);
            if (dx != 0 || dy != 0) {
                next.put(id, new Widget(widget.id(), widget.anchor(),
                        widget.offsets().translatedBy(dx, dy), widget.width(), widget.height(), widget.scale()));
            }
        }
        return new State(next, state.selected());
    }

    /** Changes anchor without changing the widget's screen origin. */
    public static State changeAnchor(State state, String id, HudAnchor nextAnchor,
                                     double viewportWidth, double viewportHeight) {
        Objects.requireNonNull(state, "state");
        Objects.requireNonNull(nextAnchor, "nextAnchor");
        Widget widget = state.widgets().get(id);
        if (widget == null) throw new IllegalArgumentException("Unknown widget: " + id);
        HudPlacement.Offsets offsets = HudReanchor.reanchorOffsets(widget.anchor(), nextAnchor,
                viewportWidth, viewportHeight, widget.width(), widget.height(), widget.scale(),
                widget.offsets().x(), widget.offsets().y());
        LinkedHashMap<String, Widget> next = new LinkedHashMap<>(state.widgets());
        next.put(id, new Widget(id, nextAnchor, offsets, widget.width(), widget.height(), widget.scale()));
        return new State(next, state.selected());
    }

    /** Release is the explicit save boundary used by adapters. */
    public record Release(State state, boolean save) {
        public Release {
            Objects.requireNonNull(state, "state");
        }
    }

    public static Release release(State state) {
        return new Release(Objects.requireNonNull(state, "state"), true);
    }

    /**
     * Releases a live drag: classify each selected HUD by its cached screen
     * center, preserve its placement across the new anchor, then apply the
     * source's quick-right-release reset when applicable.
     */
    public static Release release(Drag drag, double viewportWidth, double viewportHeight,
                                  long elapsedMillis, boolean shiftDown) {
        Objects.requireNonNull(drag, "drag");
        validateViewport(viewportWidth, viewportHeight);
        if (elapsedMillis < 0) throw new IllegalArgumentException("elapsedMillis must be nonnegative");

        State next = drag.state();
        for (String id : next.selected()) {
            Widget widget = next.widgets().get(id);
            HudPlacement placement = widget.placement(viewportWidth, viewportHeight);
            HudAnchor anchor = HudReanchor.selectRegionAnchor(
                    placement.screenX() + placement.screenWidth() / 2.0,
                    placement.screenY() + placement.screenHeight() / 2.0,
                    viewportWidth, viewportHeight);
            if (anchor != widget.anchor()) {
                next = changeAnchor(next, id, anchor, viewportWidth, viewportHeight);
            }
        }

        if (drag.button() == 1 && elapsedMillis <= 250) {
            Widget widget = next.widgets().get(drag.primaryId());
            float x = widget.offsets().x();
            float y = widget.offsets().y();
            if (shiftDown) {
                x = 0;
                y = 0;
            } else {
                switch (widget.anchor()) {
                    case TOP_CENTER -> x = 0;
                    case BOTTOM_CENTER_L, BOTTOM_CENTER_R -> x = 0;
                    case MIDDLE_LEFT, MIDDLE_RIGHT -> y = 0;
                    default -> {
                        x = 0;
                        y = 0;
                    }
                }
            }
            next = replace(next, new Widget(widget.id(), widget.anchor(),
                    new HudPlacement.Offsets(x, y), widget.width(), widget.height(), widget.scale()));
        }
        return new Release(next, true);
    }

    private static double nearest(double actual, double target, double distance) {
        double delta = target - actual;
        return Math.abs(delta) < distance ? delta : 0;
    }

    /** Applies the recovered two-phase center/peer snap to a moving widget. */
    public static State sourceSnap(State state, String movingId, double mouseX, double mouseY,
                                   double viewportWidth, double viewportHeight,
                                   boolean allowXPeerSnap, boolean allowYPeerSnap) {
        return snap(state, movingId, mouseX, mouseY, viewportWidth, viewportHeight,
                allowXPeerSnap, allowYPeerSnap).state();
    }

    private record Snapped(State state, List<Guide> guides) {
    }

    private static Snapped snap(State state, String movingId, double mouseX, double mouseY,
                                double viewportWidth, double viewportHeight,
                                boolean allowXPeerSnap, boolean allowYPeerSnap) {
        List<Guide> guides = new ArrayList<>();
        Widget moving = state.widgets().get(movingId);
        HudPlacement placement = moving.placement(viewportWidth, viewportHeight);
        HudAnchor mouseRegion = HudReanchor.selectRegionAnchor(mouseX, mouseY,
                viewportWidth, viewportHeight);
        double deltaX = 0;
        double deltaY = 0;
        boolean xAllowed = allowXPeerSnap;
        boolean yAllowed = allowYPeerSnap;

        if (mouseRegion != HudAnchor.BOTTOM_CENTER_L && mouseRegion != HudAnchor.BOTTOM_CENTER_R) {
            double centerX = placement.screenX() + placement.screenWidth() / 2.0;
            double centerY = placement.screenY() + placement.screenHeight() / 2.0;
            if (isMiddleRow(mouseRegion)) {
                double candidate = viewportHeight / 2.0 - centerY;
                if (Math.abs(candidate) < 5.0) {
                    deltaY = candidate;
                    yAllowed = false;
                    guides.add(new Guide(false, (float) viewportHeight / 2.0f));
                }
            }
            if (isMiddleColumn(mouseRegion)) {
                double candidate = viewportWidth / 2.0 - centerX;
                if (Math.abs(candidate) < 5.0) {
                    deltaX = candidate;
                    xAllowed = false;
                    guides.add(new Guide(true, (float) viewportWidth / 2.0f));
                }
            }
        }

        if (deltaX != 0 || deltaY != 0) {
            moving = new Widget(moving.id(), moving.anchor(),
                    moving.offsets().translatedBy(deltaX, deltaY),
                    moving.width(), moving.height(), moving.scale());
            state = replace(state, moving);
        }
        if (xAllowed || yAllowed) {
            state = peerSnap(state, movingId, viewportWidth, viewportHeight, xAllowed, yAllowed, guides);
        }
        return new Snapped(state, guides);
    }

    /** Peer edge priorities: left/left, right/right, right/left, left/right, then the same for Y. */
    private static State peerSnap(State state, String movingId, double viewportWidth,
                                  double viewportHeight, boolean allowX, boolean allowY, List<Guide> guides) {
        if (!allowX && !allowY) return state;
        Widget moving = state.widgets().get(movingId);
        HudPlacement movingPlacement = moving.placement(viewportWidth, viewportHeight);
        List<Widget> peers = new ArrayList<>();
        for (Widget widget : state.widgets().values()) {
            if (!widget.id().equals(movingId) && widget.width() >= 1f && widget.height() >= 1f) {
                peers.add(widget);
            }
        }
        peers.sort(Comparator.comparingDouble(widget -> peerScore(widget, movingPlacement,
                viewportWidth, viewportHeight)));

        double deltaX = 0;
        double deltaY = 0;
        boolean xOpen = allowX;
        boolean yOpen = allowY;
        float movingX = movingPlacement.screenX();
        float movingY = movingPlacement.screenY();
        float movingWidth = movingPlacement.screenWidth();
        float movingHeight = movingPlacement.screenHeight();
        for (Widget peer : peers) {
            HudPlacement peerPlacement = peer.placement(viewportWidth, viewportHeight);
            float peerX = peerPlacement.screenX();
            float peerY = peerPlacement.screenY();
            float peerWidth = peerPlacement.screenWidth();
            float peerHeight = peerPlacement.screenHeight();
            if (xOpen) {
                float[] candidates = {
                        peerX - movingX,
                        peerX + peerWidth - (movingX + movingWidth),
                        peerX - (movingX + movingWidth),
                        peerX + peerWidth - movingX
                };
                float[] lines = {peerX, peerX + peerWidth, peerX, peerX + peerWidth};
                for (int i = 0; i < candidates.length; i++) {
                    if (candidates[i] >= -2f && candidates[i] <= 2f) {
                        deltaX = candidates[i];
                        xOpen = false;
                        guides.add(new Guide(true, lines[i]));
                        break;
                    }
                }
            }
            if (yOpen) {
                float[] candidates = {
                        peerY - movingY,
                        peerY + peerHeight - (movingY + movingHeight),
                        peerY - (movingY + movingHeight),
                        peerY + peerHeight - movingY
                };
                float[] lines = {peerY - 0.5f, peerY + peerHeight, peerY, peerY + peerHeight};
                for (int i = 0; i < candidates.length; i++) {
                    if (candidates[i] >= -2f && candidates[i] <= 2f) {
                        deltaY = candidates[i];
                        yOpen = false;
                        guides.add(new Guide(false, lines[i]));
                        break;
                    }
                }
            }
            if (!xOpen && !yOpen) break;
        }
        if (deltaX == 0 && deltaY == 0) return state;
        Widget adjusted = new Widget(moving.id(), moving.anchor(),
                moving.offsets().translatedBy(deltaX, deltaY),
                moving.width(), moving.height(), moving.scale());
        return replace(state, adjusted);
    }

    private static double peerScore(Widget peer, HudPlacement moving,
                                    double viewportWidth, double viewportHeight) {
        HudPlacement peerPlacement = peer.placement(viewportWidth, viewportHeight);
        int peerX = (int) peerPlacement.screenX();
        int peerY = (int) peerPlacement.screenY();
        int movingX = (int) moving.screenX();
        int movingY = (int) moving.screenY();
        int movingWidth = (int) moving.screenWidth();
        int movingHeight = (int) moving.screenHeight();
        float dx = Math.max(Math.abs(peerX - movingX) - movingWidth / 2, 0);
        float dy = Math.max(Math.abs(peerY - movingY) - movingHeight / 2, 0);
        return (double) dx * dx + (double) dy * dy;
    }

    private static boolean isMiddleRow(HudAnchor anchor) {
        return anchor == HudAnchor.MIDDLE_LEFT || anchor == HudAnchor.MIDDLE_CENTER
                || anchor == HudAnchor.MIDDLE_RIGHT;
    }

    private static boolean isMiddleColumn(HudAnchor anchor) {
        return anchor == HudAnchor.TOP_CENTER || anchor == HudAnchor.MIDDLE_CENTER
                || anchor == HudAnchor.BOTTOM_CENTER_L || anchor == HudAnchor.BOTTOM_CENTER_R;
    }

    private static State replace(State state, Widget widget) {
        LinkedHashMap<String, Widget> next = new LinkedHashMap<>(state.widgets());
        next.put(widget.id(), widget);
        return new State(next, state.selected());
    }

    private static void validateViewport(double width, double height) {
        if (!Double.isFinite(width) || width < 0 || !Double.isFinite(height) || height < 0) {
            throw new IllegalArgumentException("invalid editor viewport");
        }
    }

    private static void finite(double value, String name) {
        if (!Double.isFinite(value)) throw new IllegalArgumentException(name + " must be finite");
    }
}
