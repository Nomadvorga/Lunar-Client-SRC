package dev.lunarmodules.modules.scoreboard;

import dev.lunarmodules.core.Anchor;
import dev.lunarmodules.core.HudPlacement;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.regex.Pattern;

/** Scoreboard plus its original C_03156 renderer, with typed bridge seams. */
public final class Scoreboard {
    public static final String ID = "SCOREBOARD";
    private static final Pattern LOBBY_ID = Pattern.compile("^[0-2][0-9]/[0-3][0-9]/[0-9][0-9] +([LlmM])");

    public static final class Settings {
        public boolean enabled = true;
        /** The source draws the right score when this is FALSE. */
        public boolean numbers = false, hideScoreboard = false, textShadow = false;
        public int backgroundColor = 1342177280, headerColor = 1342177280;
        public boolean border = false;
        public int borderColor = -1627389952;
        public float borderThickness = .5f;
        public static final float MIN_BORDER_THICKNESS = .5f, MAX_BORDER_THICKNESS = 3;
        public float x = 0, y = 0, scale = 1;
        public Anchor anchor = Anchor.MIDDLE_RIGHT;
        public static final float MIN_SCALE = .25f, MAX_SCALE = 5;
    }

    /** Adapter retains component style and children. plainText must be getTextContent-equivalent. */
    public interface Text {
        String plainText();
        List<? extends Text> children();
    }
    public record Component(String content, List<Component> children, int rgb, boolean bold) implements Text {
        public Component { Objects.requireNonNull(content); children = List.copyOf(children); }
        public Component(String content) { this(content, List.of(), -1, false); }
        @Override public String plainText() {
            StringBuilder value = new StringBuilder(content);
            children.forEach(child -> value.append(child.plainText()));
            return value.toString();
        }
    }
    @FunctionalInterface public interface Team { Text format(Text player); }
    public record Score(String playerName, Text playerComponent, Text measuredScore, Text drawnScore) {
        public Score {
            Objects.requireNonNull(playerComponent); Objects.requireNonNull(measuredScore); Objects.requireNonNull(drawnScore);
        }
    }
    public interface Objective {
        Text displayName();
        /** Must preserve bridge$getSortedScores order; the module reverses it geometrically. */
        List<Score> sortedScores();
        Team team(String playerName);
    }
    public interface Board {
        Objective objectiveInDisplaySlot(int slot);
        /** Null means the local player has no team. Negative means a team without a color. */
        Integer localTeamColorIndex();
    }
    @FunctionalInterface public interface PreviewFactory {
        /** Native preview uses zero scores for the Set.of Steve/Alex/Villager/Enderman set. */
        Objective create(String objectiveId, String legacyDisplayName, Set<String> playerSet, int score);
    }
    public record ReplayGate(boolean replayActive, boolean uiRendering, boolean hideEnabled, boolean scoreboard) {
        public boolean allowsRendering() { return !replayActive || !uiRendering || scoreboard != hideEnabled; }
    }
    public record Input(boolean fontAvailable, Board board, boolean specialDisplaySlotVersion,
                        int mcVersion, boolean nickHiderEnabled, boolean hideLobbyID, boolean hypixel,
                        ReplayGate replay, PreviewFactory previewFactory) {
        public Input { Objects.requireNonNull(replay); }
    }
    @FunctionalInterface public interface Provider { Input snapshot(); }
    @FunctionalInterface public interface ColorSource {
        int sample(String key, int configured, float position);
        /** C_02748.m_12807 uses four spatial samples only when the option's chroma is on. */
        default boolean animated(String key) { return false; }
    }
    public static final ColorSource STATIC_COLORS = (key, configured, position) -> configured;

    /** Rich components must be measured/drawn by the same version font bridge. */
    public interface Canvas {
        float textWidth(Text text);
        float textWidth(String text);
        int fontHeight();
        /** C_02046.m_09537, for C_04309.m_21896's pixel alignment. */
        double positionGridFactor();
        /** C_04309.m_24295: render passes (0,0,scale); all emitted coordinates remain absolute and unscaled. */
        void push(float x, float y, float scale);
        void pop();
        void fill(float x, float y, float width, float height, int argb);
        void text(Text text, float x, float y, int argb, boolean shadow);
        void resetColor();
        /** TL,TR,BR,BL colors; triangles must use the TL-BR diagonal as m_09606 does. */
        void gradient(float x, float y, float width, float height, int topLeft, int topRight, int bottomRight, int bottomLeft);
    }
    public record Size(int width, int height) {}
    public record Row(Score score, Text name, float y) {}
    public record Layout(Objective objective, List<Row> rows, Size size, int titleWidth) {
        public Layout { rows = List.copyOf(rows); }
    }
    public record Placement(float x, float y, float scale) {}

    private final Settings settings;
    private Objective selected;
    private Size size = new Size(0, 0);

    public Scoreboard(Settings settings) { this.settings = Objects.requireNonNull(settings); }
    public Settings settings() { return settings; }
    public Size size() { return size; }
    public Objective selectedObjective() { return selected; }

    /** C_03156.m_15193, including the narrowly caught invalid colored-slot case. */
    public boolean prepare(Input input, boolean preview) {
        if (!input.fontAvailable() || settings.hideScoreboard) return false;
        if (preview) return true;
        Board board = Objects.requireNonNull(input.board(), "Live scoreboard requires a board");
        Objective colored = null;
        Integer color = board.localTeamColorIndex();
        if (color != null) {
            if (input.specialDisplaySlotVersion()) colored = board.objectiveInDisplaySlot(1);
            else if (color >= 0) {
                try { colored = board.objectiveInDisplaySlot(3 + color); }
                catch (ArrayIndexOutOfBoundsException ignored) { /* original narrow catch */ }
            }
        }
        Objective objective = colored != null ? colored : board.objectiveInDisplaySlot(1);
        if (objective == null) return false;
        selected = objective;
        return true;
    }

    public Text formatName(Team team, Text player, Input input) {
        Text formatted = team == null ? player : team.format(player);
        if (input.nickHiderEnabled() && input.hideLobbyID() && input.hypixel()) {
            String plain = formatted.plainText().replaceAll("\u00a7[0-9A-FK-ORa-fk-or]", "");
            if (LOBBY_ID.matcher(plain).find()) {
                // Deliberately retain get(0)'s failure for a malformed native component tree.
                formatted = formatted.children().get(0);
                if (input.mcVersion() > 5 && !formatted.children().isEmpty()) formatted = formatted.children().get(0);
            }
        }
        return formatted;
    }

    private Objective renderingObjective(Input input, boolean preview) {
        if (!preview) return Objects.requireNonNull(selected, "Call prepare before painting a live scoreboard");
        Objective existing = input.board() == null ? null : input.board().objectiveInDisplaySlot(1);
        if (existing != null) return existing;
        PreviewFactory factory = Objects.requireNonNull(input.previewFactory(), "A native preview scoreboard factory is required");
        return factory.create("Lunar Client", "\u00a7c\u00a7bLunar\u00a7r \u00a7lClient",
                              Set.of("Steve", "Alex", "Villager", "Enderman"), 0);
    }

    public Layout measure(Canvas canvas, Objective objective, Input input) {
        List<Score> all = objective.sortedScores();
        List<Score> filtered = new ArrayList<>();
        for (Score score : all) if (score.playerName() != null && !score.playerName().startsWith("#")) filtered.add(score);
        // Original uses all.size(), not filtered.size(). This can leave fewer than 15 rows.
        if (filtered.size() > 15) filtered = new ArrayList<>(filtered.subList(Math.min(filtered.size(), all.size() - 15), filtered.size()));
        int titleWidth = (int)canvas.textWidth(objective.displayName());
        int maxWidth = titleWidth;
        List<Text> names = new ArrayList<>();
        float colonWidth = canvas.textWidth(": ");
        for (Score score : filtered) {
            Text name = formatName(objective.team(score.playerName()), score.playerComponent(), input);
            names.add(name);
            float scoreWidth = colonWidth + canvas.textWidth(score.measuredScore());
            maxWidth = (int)Math.max(maxWidth, canvas.textWidth(name) + scoreWidth);
        }
        int width = maxWidth + 2;
        if (settings.numbers && maxWidth > titleWidth) width -= Math.min(maxWidth - titleWidth, 9);
        else if (settings.numbers) width += 4;
        int height = filtered.size() * canvas.fontHeight() + 10;
        List<Row> rows = new ArrayList<>();
        for (int i = 0; i < filtered.size(); i++) rows.add(new Row(filtered.get(i), names.get(i), height - (i + 1) * canvas.fontHeight()));
        return new Layout(objective, rows, new Size(width, height), titleWidth);
    }

    public Placement placement(int viewportWidth, int viewportHeight) {
        HudPlacement placement = HudPlacement.calculate(settings.anchor, viewportWidth, viewportHeight,
                size.width, size.height, settings.x, settings.y, settings.scale);
        return new Placement(placement.x(), placement.y(), placement.scale());
    }

    public Layout render(Canvas canvas, Provider provider, boolean preview, int viewportWidth,
                         int viewportHeight, ColorSource colors) {
        Input input = provider.snapshot();
        if (!settings.enabled || !prepare(input, preview) || !input.replay().allowsRendering()) return null;
        Layout layout = measure(canvas, renderingObjective(input, preview), input);
        // Original anchor uses the size retained by the preceding HUD render.
        Placement p = placement(viewportWidth, viewportHeight);
        HudPlacement aligned = new HudPlacement(p.x, p.y, p.scale, size.width, size.height)
                .pixelAligned(canvas.positionGridFactor());
        canvas.push(0, 0, p.scale);
        try { paint(canvas, layout, aligned.x(), aligned.y(), colors); }
        finally { canvas.pop(); }
        return layout;
    }

    public void paint(Canvas canvas, Layout layout, float x, float y, ColorSource colors) {
        int width = layout.size.width, height = layout.size.height, font = canvas.fontHeight();
        int count = layout.rows.size();
        if (count != 0) {
            float headerY = y + (height - count * font) - font - 1;
            paintBackground(canvas, x, headerY, width, font, "headerColor", settings.headerColor, colors);
            float bodyY = y + (height - count * font) - 1;
            // m_12783(min(175, alpha / 255)) preserves the normalized alpha; it is not a 175/255 cap.
            paintBackground(canvas, x, bodyY, width, height - font, "backgroundColor", settings.backgroundColor, colors);
            if (settings.border) {
                float t = settings.borderThickness;
                // Preserve C_02748.m_12807's float grouping before m_12803 sums the endpoints.
                float left = x - t, top = y - t;
                float right = x + size.width + t, bottom = y + size.height + t;
                int[] corners = colors.animated("borderColor") ? new int[]{
                    colors.sample("borderColor", settings.borderColor, left + bottom),
                    colors.sample("borderColor", settings.borderColor, right + bottom),
                    colors.sample("borderColor", settings.borderColor, right + top),
                    colors.sample("borderColor", settings.borderColor, left + top)
                } : new int[]{settings.borderColor};
                paintBorder(canvas, x, y, width, height, t, corners);
            }
        }
        for (int i = 0; i < count; i++) {
            Row row = layout.rows.get(i);
            canvas.text(row.name, x + 2, y + row.y, -1, settings.textShadow);
            canvas.resetColor();
            if (!settings.numbers) {
                Text score = row.score.drawnScore();
                canvas.text(score, x + width - canvas.textWidth(score), y + row.y, -1, settings.textShadow);
            }
            if (i + 1 == count) canvas.text(layout.objective.displayName(), x + width / 2f - layout.titleWidth / 2f,
                                           y + row.y - font, -1, settings.textShadow);
        }
        size = layout.size;
    }

    /** C_02748.m_12801/m_12802: two calls, with width used for both endpoint offsets. */
    private static void paintBackground(Canvas canvas, float x, float y, float width, float height,
                                        String key, int configured, ColorSource colors) {
        int left = colors.sample(key, configured, (x + width) + y);
        int right = colors.sample(key, configured, x + (y + width));
        canvas.gradient(x, y, width, height, left, right, right, left);
    }

    /** C_02046.m_09606: border thickness is doubled, extends outwards, and owns its corners. */
    public static void paintBorder(Canvas canvas, float x, float y, float width, float height,
                                   float thickness, int[] colors) {
        float outside = thickness * 2;
        borderQuad(canvas, x, y, width, height, colors, x - outside, y - outside, x + width + outside, y);
        borderQuad(canvas, x, y, width, height, colors, x - outside, y + height, x + width + outside, y + height + outside);
        borderQuad(canvas, x, y, width, height, colors, x - outside, y, x, y + height);
        borderQuad(canvas, x, y, width, height, colors, x + width, y, x + width + outside, y + height);
    }
    private static void borderQuad(Canvas canvas, float x, float y, float w, float h, int[] colors,
                                   float left, float top, float right, float bottom) {
        canvas.gradient(left, top, right - left, bottom - top,
                colorAt(x, y, w, h, colors, left, top), colorAt(x, y, w, h, colors, right, top),
                colorAt(x, y, w, h, colors, right, bottom), colorAt(x, y, w, h, colors, left, bottom));
    }
    /** Original two-stage integer color interpolation, including its clamped outer vertices. */
    public static int colorAt(float x, float y, float w, float h, int[] colors, float sampleX, float sampleY) {
        if (colors.length == 1) return colors[0];
        float horizontal = (sampleX - x) / w;
        if (colors.length == 2) return lerpColor(colors[0], colors[1], horizontal);
        if (colors.length != 4) throw new IllegalArgumentException("Requires one, two or four colors");
        return lerpColor(lerpColor(colors[0], colors[1], horizontal),
                         lerpColor(colors[3], colors[2], horizontal), (sampleY - y) / h);
    }
    private static int lerpColor(int first, int second, float progress) {
        int result = 0;
        for (int shift : new int[]{24, 16, 8, 0}) {
            float a = (first >> shift & 255) * .003921569f;
            float b = (second >> shift & 255) * .003921569f;
            float value = progress >= 1 ? b : progress <= 0 ? a : a + (b - a) * progress;
            result |= ((int)(value * 255 + .5f) & 255) << shift;
        }
        return result;
    }
}
