package dev.renderhud.core;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class LunarTranslationsTest {
    @AfterEach
    void resetLanguage() {
        LunarTranslations.setMinecraftLanguage("en_us");
    }

    @Test
    void segmentsFollowTheOriginalCachedReplacementBuilder() {
        assertEquals(List.of("", " FPS"), LunarTranslations.segments("$0 FPS"));
        assertEquals(List.of("FPS: "), LunarTranslations.segments("FPS: $0"));
        assertEquals(List.of("a", "b", "c"), LunarTranslations.segments("a$0b%1$sc"));
        assertEquals(List.of("plain"), LunarTranslations.segments("plain"));
        // A bare marker matches the original pattern and is consumed without output.
        assertEquals(List.of("50 off"), LunarTranslations.segments("50% off"));
        assertEquals(List.of("hi null"), LunarTranslations.segments("hi ${player}"));
    }

    @Test
    void argumentsAreAppendedAfterTheirSegmentAndExtrasIgnored() {
        assertEquals("60 FPS", LunarTranslations.apply(List.of("", " FPS"), 60));
        assertEquals("FPS: 60", LunarTranslations.apply(List.of("FPS: "), 60, 70));
        assertEquals(" FPS", LunarTranslations.apply(List.of("", " FPS")));
    }

    @Test
    void bundledOriginalFeatureStringsAreUsed() {
        assertEquals("60 FPS", LunarTranslations.feature("FPS", "fps", 60));
        assertEquals("FPS: 60", LunarTranslations.feature("FPS", "reverse", 60));
        assertEquals("Mem: 75%", LunarTranslations.feature("MEMORY", "memory", "75%"));
        assertEquals("1 Day", LunarTranslations.feature("DAY_COUNTER", "day", 1L));
        assertEquals("3 Days", LunarTranslations.feature("DAY_COUNTER", "days", 3L));
    }

    @Test
    void languageSelectionFallsBackToEnglishAndMissingKeysReturnTheKey() {
        LunarTranslations.setMinecraftLanguage("ru_ru");
        assertEquals("ru_RU", LunarTranslations.language());
        assertEquals("FPS: 5", LunarTranslations.feature("FPS", "reverse", 5));
        LunarTranslations.setMinecraftLanguage("xx_yy");
        assertEquals(LunarTranslations.DEFAULT_LANGUAGE, LunarTranslations.language());
        assertEquals("missing", LunarTranslations.feature("FPS", "missing"));
    }
}
