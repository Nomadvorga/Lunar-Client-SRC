package dev.renderhud.modules;

import dev.renderhud.modules.freelook.FreelookConfigStore;
import dev.renderhud.modules.freelook.FreelookSettings;
import dev.renderhud.modules.nickhider.NickHiderConfigStore;
import dev.renderhud.modules.nickhider.NickHiderSettings;
import dev.renderhud.modules.togglesneak.ToggleSneakConfigStore;
import dev.renderhud.modules.togglesneak.ToggleSneakSettings;
import dev.renderhud.modules.weatherchanger.WeatherChangerConfigStore;
import dev.renderhud.modules.weatherchanger.WeatherChangerSettings;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class Batch02ConfigStoresTest {
    @TempDir
    Path temp;

    @Test
    void freelookRoundTripKeepsRecoveredDefaults() throws IOException {
        FreelookConfigStore store = new FreelookConfigStore(temp.resolve("freelook.json"));
        FreelookSettings loaded = store.load();

        assertTrue(loaded.enabled);
        assertTrue(loaded.smoothCamera);
        assertEquals(FreelookSettingsDefaults.MODE_ID, FreelookModeIds.id(loaded.mode));

        store.save(loaded);
        assertEquals(FreelookModeIds.id(store.load().mode), FreelookModeIds.id(loaded.mode));
    }

    @Test
    void togglesneakNormalizesFlyBoostAmountIntoOwnerRange() throws IOException {
        ToggleSneakConfigStore store = new ToggleSneakConfigStore(temp.resolve("toggle-sneak.json"));
        ToggleSneakSettings settings = store.load();
        settings.flyBoostAmount = 99;
        store.save(settings);

        assertEquals(ToggleSneakSettings.FLY_BOOST_AMOUNT_MAX, store.load().flyBoostAmount);
    }

    @Test
    void weatherchangerClampsRecoveredRanges() throws IOException {
        WeatherChangerConfigStore store = new WeatherChangerConfigStore(temp.resolve("weather-changer.json"));
        WeatherChangerSettings settings = store.load();
        settings.rainStrength = 2.0f;
        settings.lightningFreq = 0.0f;
        settings.lightningRadiusXz = 1_000.0f;
        settings.lightningOffsetY = -500.0f;
        settings.rainColorRgb = 0xFF123456;
        store.save(settings);

        WeatherChangerSettings loaded = store.load();
        assertEquals(WeatherChangerSettings.RAIN_STRENGTH_MAX, loaded.rainStrength);
        assertEquals(WeatherChangerSettings.LIGHTNING_FREQ_MIN, loaded.lightningFreq);
        assertEquals(WeatherChangerSettings.LIGHTNING_RADIUS_XZ_MAX, loaded.lightningRadiusXz);
        assertEquals(WeatherChangerSettings.LIGHTNING_OFFSET_Y_MIN, loaded.lightningOffsetY);
        assertEquals(0x123456, loaded.rainColorRgb);
    }

    @Test
    void nickhiderRecoversWithDefaultsAfterCorruptFile() throws IOException {
        NickHiderConfigStore store = new NickHiderConfigStore(temp.resolve("nick-hider.json"));
        assertTrue(store.load().enabled == false);
        store.save(store.load());

        Files.writeString(temp.resolve("nick-hider.json"), "{ not json");
        NickHiderSettings recovered = store.load();
        assertEquals(new NickHiderSettings().copy(), recovered);
        assertTrue(Files.list(temp).anyMatch(name -> name.getFileName().toString().startsWith("nick-hider.json.invalid-")));
    }

    /** Apollo id of the Freelook default mode, kept as a literal for the doc trail. */
    static final class FreelookSettingsDefaults {
        static final String MODE_ID = "thirdPerson";
    }

    static final class FreelookModeIds {
        static String id(dev.renderhud.modules.freelook.FreelookMode mode) {
            return mode.id;
        }
    }
}
