package dev.renderhud.menu;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.Month;
import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;

import static dev.renderhud.menu.BridgeJson.*;

/**
 * Recovered home-theme policy backed by complete local panoramas.
 * The bridge persists returned UI state only after a successful host write.
 */
public final class HomeThemeCatalog {
    private static final String THEME_STATE = "homeTheme";
    private static final String SCORE_STATE = "balloonHighscore";
    private static final String AUTOMATIC_STATE = "homeThemeAutomatic";
    private static final Theme LUNAR = new Theme("lunar", "Lunar", "", date -> true, false, List.of());
    // Source CRRRHIIOROHIIOHRHHHRHOHIHCROHC: order determines automatic priority.
    // Tournament needs external tournament state. Vanilla uses Minecraft's own
    // panorama, whose six faces are not in this recovered web runtime catalog.
    private static final List<Theme> THEMES = List.of(
            LUNAR,
            new Theme("halloween", "Spooky", "new_year", date -> inWindow(date, "2025-10-24", "2025-11-03"), false, List.of()),
            new Theme("new_year", "New Year", "new_year", date -> inWindow(date, "2025-12-31", "2026-01-07"), false,
                    List.of("fireworks", "countdown")),
            new Theme("christmas", "Christmas", "christmas", date -> date.getMonth() == Month.DECEMBER, false,
                    List.of("santaHat", "snow")),
            new Theme("anniversary", "Anniversary", "spring", date -> date.getMonth() == Month.APRIL && date.getDayOfMonth() == 6,
                    false, List.of()),
            new Theme("spring", "Spring", "spring", date -> monthBetween(date, Month.MARCH, Month.JUNE), false, List.of()),
            new Theme("japan", "Japan", "japan", date -> date.getMonth() == Month.JULY, false, List.of("cherry-blossom")),
            new Theme("summer", "Summer", "spring", date -> monthBetween(date, Month.JULY, Month.SEPTEMBER), false, List.of()),
            new Theme("classic", "Classic", "classic", date -> true, false, List.of()),
            // These complete asset sets were not registered in the recovered Java catalog.
            new Theme("bedrock", "Bedrock (Local)", "bedrock", date -> true, true, List.of()),
            new Theme("lunarlion", "Lunar Lion (Local)", "lunarlion", date -> true, true, List.of()));

    private record Theme(String id, String name, String assetId, Predicate<LocalDate> available,
                         boolean localOnly, List<String> additions) {
        String directory() { return "/backgrounds/" + (assetId.isEmpty() ? "" : assetId + "/"); }
        String splash() { return directory() + "panorama"; }
        String background() { return directory() + "splash.png"; }

        JsonArray panorama() {
            JsonArray faces = new JsonArray();
            for (int i = 0; i < 6; i++) faces.add(splash() + "_" + i + ".png");
            return faces;
        }

        JsonObject payload(boolean selected) {
            // Original VD2 renders `${theme.splash}_0.png`: splash is a prefix.
            return object("id", id, "name", name, "splash", splash(), "isSelected", selected,
                    "additions", json(additions), "background", background(), "panorama", panorama(), "localOnly", localOnly);
        }
    }

    private HomeThemeCatalog() {}

    /**
     * Original homeTheme provider shape, with local background URLs for the host.
     * Uses original internal theme IDs and display names. OC/FT incorrectly match
     * localized row.name against internal theme; active presentation additions are
     * also in the global additions slot so the frozen bundle renders them reliably.
     */
    public static JsonObject payload(JsonObject uiState) {
        return payload(uiState, LocalDate.now());
    }

    /** Deterministic date overload; the source's fixed 2025/2026 windows do not recur. */
    public static JsonObject payload(JsonObject uiState, LocalDate date) {
        Objects.requireNonNull(date, "date");
        Theme automatic = automatic(date);
        String preference = preference(uiState, date, automatic);
        Theme selected = preference.isEmpty() ? automatic : find(preference);
        JsonArray themes = new JsonArray();
        for (Theme theme : THEMES) if (theme.available.test(date)) themes.add(theme.payload(theme == selected));
        return object("themes", themes, "theme", selected.id, "additions", json(selected.additions),
                "year", date.getYear() - (date.getMonthValue() <= 2 ? 1 : 0), "balloonHighscore", highscore(uiState),
                "themeId", selected.id, "background", selected.background(), "panorama", selected.panorama(),
                "selection", preference, "automatic", preference.isEmpty(), "automaticTheme", automatic.id);
    }

    /**
     * Applies the original local state operations to a detached UI state snapshot.
     * Null means unhandled; sounds and account/service operations belong to the host.
     * Arguments exclude the operation name. Invalid handled calls throw before mutation.
     */
    public static JsonObject apply(JsonObject uiState, String operation, JsonArray args) {
        return apply(uiState, operation, args, LocalDate.now());
    }

    public static JsonObject apply(JsonObject uiState, String operation, JsonArray args, LocalDate date) {
        if (operation == null) return null;
        return switch (operation) {
            case "selectTheme" -> {
                arguments(args, 1);
                yield select(uiState, string(args, 0), date);
            }
            case "selectDefaultTheme" -> {
                arguments(args, 0);
                yield select(uiState, "", date);
            }
            case "setBalloonHighscore" -> {
                arguments(args, 1);
                yield setBalloonHighscore(uiState, score(args.get(0)));
            }
            default -> null;
        };
    }

    /** Empty resets to the automatic seasonal resolver, not a permanent Lunar override. */
    public static JsonObject select(JsonObject uiState, String themeId) {
        return select(uiState, themeId, LocalDate.now());
    }

    public static JsonObject select(JsonObject uiState, String themeId, LocalDate date) {
        Objects.requireNonNull(date, "date");
        Theme theme = find(themeId);
        if (!"".equals(themeId) && (theme == null || !theme.available.test(date)))
            throw invalid("Home theme is not locally available for this date");
        JsonObject next = copy(uiState);
        next.addProperty(THEME_STATE, themeId);
        next.addProperty(AUTOMATIC_STATE, automatic(date).id);
        return next;
    }

    /** Native compositor mapping includes source aliases that share complete face sets. */
    public static String panoramaResource(String themeId) {
        Theme theme = "".equals(themeId) ? LUNAR : find(themeId);
        if (theme == null) throw invalid("Unknown local home theme");
        return "renderhud:textures/menu/" + (theme.assetId.isEmpty() ? "" : theme.assetId + "/") + "panorama";
    }

    /**
     * Bridge startup/refresh should persist this snapshot when it differs from UI state.
     * This records automatic-season transitions even when no selector action occurs,
     * preventing an old manual override from returning when the same season recurs.
     */
    public static JsonObject normalize(JsonObject uiState) {
        return normalize(uiState, LocalDate.now());
    }

    public static JsonObject normalize(JsonObject uiState, LocalDate date) {
        Objects.requireNonNull(date, "date");
        Theme automatic = automatic(date);
        JsonObject next = copy(uiState);
        next.addProperty(THEME_STATE, preference(uiState, date, automatic));
        next.addProperty(AUTOMATIC_STATE, automatic.id);
        return next;
    }

    /** The original balloon interaction only advances the locally stored high score. */
    public static JsonObject setBalloonHighscore(JsonObject uiState, int score) {
        if (score < 0) throw invalid("Expected a nonnegative high score");
        JsonObject next = copy(uiState);
        next.addProperty(SCORE_STATE, Math.max(highscore(uiState), score));
        return next;
    }

    private static JsonObject copy(JsonObject uiState) {
        return uiState == null ? new JsonObject() : uiState.deepCopy();
    }

    private static Theme find(String id) {
        for (Theme theme : THEMES) if (theme.id.equals(id)) return theme;
        return null;
    }

    private static Theme automatic(LocalDate date) {
        for (Theme theme : THEMES) {
            if (theme == LUNAR || theme.localOnly || theme.id.equals("classic")) continue;
            if (theme.available.test(date)) return theme;
        }
        return LUNAR;
    }

    private static String preference(JsonObject state, LocalDate date, Theme automatic) {
        String previousAutomatic = stateString(state, AUTOMATIC_STATE);
        // Original preference manager resets selected whenever automatic.name changes.
        if (previousAutomatic != null && !previousAutomatic.equals(automatic.id)) return "";
        String id = stateString(state, THEME_STATE);
        Theme theme = find(id);
        return theme != null && theme.available.test(date) ? theme.id : "";
    }

    private static String stateString(JsonObject state, String key) {
        JsonElement value = state == null ? null : state.get(key);
        return value != null && value.isJsonPrimitive() && value.getAsJsonPrimitive().isString() ? value.getAsString() : null;
    }

    private static boolean inWindow(LocalDate date, String start, String end) {
        return !date.isBefore(LocalDate.parse(start)) && date.isBefore(LocalDate.parse(end));
    }

    private static boolean monthBetween(LocalDate date, Month first, Month last) {
        return date.getMonthValue() >= first.getValue() && date.getMonthValue() <= last.getValue();
    }

    private static int highscore(JsonObject uiState) {
        JsonElement value = uiState == null ? null : uiState.get(SCORE_STATE);
        if (value != null) {
            try { return score(value); }
            catch (IllegalArgumentException invalidState) { /* Restore the safe local default. */ }
        }
        return 0;
    }

    private static int score(JsonElement value) {
        if (value == null || !value.isJsonPrimitive()
                || value.getAsJsonPrimitive().isBoolean()) throw invalid("Expected a nonnegative integer high score");
        String encoded = value.getAsString();
        // JNI passes scalar arguments as strings. Accept its decimal integer form as well.
        if (encoded.length() > 32 || value.getAsJsonPrimitive().isString() && !encoded.matches("[0-9]+"))
            throw invalid("Expected a nonnegative integer high score");
        try {
            int score = new BigDecimal(encoded).intValueExact();
            if (score < 0) throw invalid("Expected a nonnegative high score");
            return score;
        } catch (ArithmeticException | NumberFormatException invalidScore) {
            throw invalid("Expected a nonnegative integer high score");
        }
    }

    private static void arguments(JsonArray args, int count) {
        if (args == null) throw invalid("Expected home theme arguments");
        arity(args, count);
    }
}
