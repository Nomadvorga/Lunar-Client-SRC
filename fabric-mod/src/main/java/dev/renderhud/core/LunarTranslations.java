package dev.renderhud.core;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Render-local port of Lunar's cached feature-translation builder: a bundle
 * pattern such as {@code "$0 FPS"} is split into text segments and the HUD
 * arguments are appended after their segment, exactly like the original
 * replacement builder used by the HUD feature strings.
 */
public final class LunarTranslations {
    public static final String DEFAULT_LANGUAGE = "en_US";

    /** Argument markers that receive a value; bare markers are consumed without output. */
    private static final Pattern MARKERS = Pattern.compile("\\$\\{player\\}|\\$\\d+|%1\\$s|%");

    private static final Map<String, Properties> BUNDLES = new ConcurrentHashMap<>();
    private static volatile String language = DEFAULT_LANGUAGE;

    private LunarTranslations() {
    }

    /** Selects the bundle language the way Lunar maps the Minecraft language id. */
    public static void setMinecraftLanguage(String minecraftLanguage) {
        String normalized = normalize(minecraftLanguage);
        language = normalized;
    }

    public static String language() {
        return language;
    }

    private static String normalize(String minecraftLanguage) {
        if (minecraftLanguage == null) return DEFAULT_LANGUAGE;
        String id = minecraftLanguage.strip();
        int separator = id.indexOf('_');
        if (separator <= 0 || separator == id.length() - 1) return DEFAULT_LANGUAGE;
        String candidate = id.substring(0, separator).toLowerCase(Locale.ROOT)
                + "_" + id.substring(separator + 1).toUpperCase(Locale.ROOT);
        return candidate.equals("en_US") || candidate.equals("ru_RU") ? candidate : DEFAULT_LANGUAGE;
    }

    /**
     * Splits a bundle pattern into its text segments. A bare marker matches the
     * original pattern and is consumed without output; {@code ${player}} renders
     * the same "null" the original builder produces for a missing argument.
     */
    public static List<String> segments(String pattern) {
        List<String> segments = new ArrayList<>();
        if (pattern == null) return List.of("");
        Matcher matcher = MARKERS.matcher(pattern);
        StringBuilder current = new StringBuilder();
        int last = 0;
        while (matcher.find()) {
            current.append(pattern, last, matcher.start());
            String marker = matcher.group();
            last = matcher.end();
            if ("${player}".equals(marker)) {
                current.append("null");
            } else if (!"%".equals(marker)) {
                segments.add(current.toString());
                current.setLength(0);
            }
        }
        current.append(pattern, last, pattern.length());
        if (current.length() > 0 || segments.isEmpty()) {
            segments.add(current.toString());
        }
        return segments;
    }

    /** Appends the arguments after their segment; extras are ignored. */
    public static String apply(List<String> segments, Object... arguments) {
        StringBuilder text = new StringBuilder();
        int index = 0;
        for (String segment : segments) {
            text.append(segment);
            if (index < arguments.length) {
                text.append(arguments[index++]);
            }
        }
        return text.toString();
    }

    /** Translates a bundled feature string; a missing key returns the key itself. */
    public static String feature(String category, String key, Object... arguments) {
        String pattern = pattern(category, key);
        if (pattern == null) return key;
        return apply(segments(pattern), arguments);
    }

    /** Translates a bundled label without arguments; a missing key returns the key itself. */
    public static String translate(String category, String key) {
        return feature(category, key);
    }

    private static String pattern(String category, String key) {
        String id = category.toLowerCase(Locale.ROOT) + "." + key.toLowerCase(Locale.ROOT);
        Properties selected = bundle(language);
        if (selected.containsKey(id)) return selected.getProperty(id);
        return bundle(DEFAULT_LANGUAGE).getProperty(id);
    }

    private static Properties bundle(String languageId) {
        return BUNDLES.computeIfAbsent(languageId, id -> {
            Properties properties = new Properties();
            try (InputStream input = LunarTranslations.class.getResourceAsStream("/assets/renderhud/translations/" + id + ".properties")) {
                if (input != null) {
                    try {
                        properties.load(input);
                    } catch (IOException failure) {
                        throw new IllegalStateException("Broken translation bundle " + id, failure);
                    }
                }
            } catch (IOException openFailure) {
                throw new IllegalStateException("Cannot read translation bundle " + id, openFailure);
            }
            return properties;
        });
    }
}
