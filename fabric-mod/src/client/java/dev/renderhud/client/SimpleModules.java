package dev.renderhud.client;

import dev.renderhud.core.LunarTranslations;
import dev.renderhud.menu.LocalModuleRegistry;
import dev.renderhud.menu.ModBrowserLayout.Category;
import dev.renderhud.menu.NativeModuleSettings;
import dev.renderhud.menu.NativeModuleSettingsLayout;
import dev.renderhud.modules.SimpleModuleSettings;
import dev.renderhud.modules.SimpleModuleStore;
import dev.renderhud.modules.damagetint.DamageTintSettings;
import dev.renderhud.modules.hurtcam.HurtCamSettings;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Predicate;
import java.util.function.Supplier;

/**
 * Registry of small Lunar modules that only need a settings object: each gets a JSON store,
 * a mods-browser card, the on/off toggle and a structured settings page from its definition.
 */
public final class SimpleModules {
    private static final Logger LOGGER = LoggerFactory.getLogger("renderhud");

    public record Definition<T extends SimpleModuleSettings>(String id, String lunarId, Set<Category> categories,
                                                              List<String> keywords, Class<T> type,
                                                              Supplier<T> defaults,
                                                              List<NativeModuleSettings.Option> options,
                                                              List<NativeModuleSettings.Node> nodes) {
        public String name() {
            return LunarTranslations.translate("features." + lunarId + ".details", "name");
        }

        public String description() {
            return LunarTranslations.translate("features." + lunarId + ".details", "description");
        }
    }

    private static final Map<String, Definition<?>> DEFINITIONS = new LinkedHashMap<>();
    private static final Map<Class<?>, SimpleModuleSettings> CURRENT = new ConcurrentHashMap<>();
    private static final Map<String, SimpleModuleStore<?>> STORES = new ConcurrentHashMap<>();

    static {
        hurtCam();
        damageTint();
    }

    private SimpleModules() {
    }

    private static void hurtCam() {
        var disable = toggle("disableHurtCam");
        var intensity = slider("hurtShakingIntensity", 0, 2, .05);
        var oldTilt = toggle("oldCameraTilt");
        register(new Definition<>("hurt-cam", "HURT_CAM", Set.of(Category.MECHANIC),
                List.of("hurt", "camera", "shake", "nohurtcam"), HurtCamSettings.class, HurtCamSettings::new,
                List.of(disable, intensity, oldTilt),
                List.of(category("generalOptions", List.of(new NativeModuleSettings.Item(disable),
                        new NativeModuleSettings.Item(intensity, whenFalse("disableHurtCam")),
                        new NativeModuleSettings.Item(oldTilt))))));
    }

    private static void damageTint() {
        var color = color("vignetteColor");
        var intensity = slider("vignetteIntensity", 0, 1, .01);
        var below = slider("showVignetteBelow", 0, 100, 1);
        var heartbeat = toggle("heartbeatAudio");
        var volume = slider("heartbeatAudioVolume", 0, 1, .01);
        register(new Definition<>("damage-tint", "DAMAGE_TINT", Set.of(Category.MECHANIC),
                List.of("damage", "vignette", "health", "tint"), DamageTintSettings.class, DamageTintSettings::new,
                List.of(color, intensity, below, heartbeat, volume),
                List.of(category("generalOptions", List.of(new NativeModuleSettings.Item(color),
                        new NativeModuleSettings.Item(intensity), new NativeModuleSettings.Item(below),
                        new NativeModuleSettings.Item(heartbeat), new NativeModuleSettings.Item(volume))))));
    }

    private static void register(Definition<?> definition) {
        DEFINITIONS.put(definition.id(), definition);
        LocalModuleRegistry.registerExtra(new LocalModuleRegistry.Entry(definition.id(), definition.name(),
                definition.categories(), definition.keywords(), false));
    }

    /** Loads every store from {@code configDir}; failures keep in-memory defaults. */
    static void load(Path configDir) {
        for (Definition<?> definition : DEFINITIONS.values()) load(configDir, definition);
    }

    private static <T extends SimpleModuleSettings> void load(Path configDir, Definition<T> definition) {
        var store = new SimpleModuleStore<>(configDir.resolve("renderhud-" + definition.id() + ".json"),
                definition.type(), definition.defaults());
        STORES.put(definition.id(), store);
        try {
            CURRENT.put(definition.type(), store.load());
        } catch (IOException failure) {
            LOGGER.error("Cannot read renderhud-{}.json; using defaults", definition.id(), failure);
        }
    }

    /** Live settings for mixins and runtimes; defaults until loaded. */
    public static <T extends SimpleModuleSettings> T settings(Class<T> type) {
        SimpleModuleSettings current = CURRENT.get(type);
        if (current == null) {
            Definition<?> definition = DEFINITIONS.values().stream().filter(def -> def.type() == type)
                    .findFirst().orElseThrow();
            current = definition.defaults().get();
            CURRENT.putIfAbsent(type, current);
        }
        return type.cast(current);
    }

    static Set<String> ids() {
        return DEFINITIONS.keySet();
    }

    static Optional<Definition<?>> find(String id) {
        return Optional.ofNullable(DEFINITIONS.get(id));
    }

    static boolean enabled(String id) {
        return find(id).map(definition -> settings(definition.type()).enabled).orElse(false);
    }

    static SimpleModuleSettings copy(Definition<?> definition) {
        return copyOf(definition);
    }

    private static <T extends SimpleModuleSettings> T copyOf(Definition<T> definition) {
        return SimpleModuleStore.copy(settings(definition.type()), definition.type());
    }

    static void apply(Definition<?> definition, SimpleModuleSettings next) {
        applyTyped(definition, next);
    }

    private static <T extends SimpleModuleSettings> void applyTyped(Definition<T> definition, SimpleModuleSettings next) {
        T typed = SimpleModuleStore.copy(definition.type().cast(next), definition.type());
        typed.normalize();
        @SuppressWarnings("unchecked")
        SimpleModuleStore<T> store = (SimpleModuleStore<T>) STORES.get(definition.id());
        try {
            if (store != null) store.save(typed);
        } catch (IOException failure) {
            throw new UncheckedIOException(failure);
        }
        CURRENT.put(definition.type(), typed);
    }

    static void toggleEnabled(String id) {
        Definition<?> definition = find(id).orElseThrow();
        SimpleModuleSettings next = copy(definition);
        next.enabled = !next.enabled;
        apply(definition, next);
    }

    static Map<String, Boolean> enabledMap() {
        Map<String, Boolean> enabled = new LinkedHashMap<>();
        for (String id : DEFINITIONS.keySet()) enabled.put(id, enabled(id));
        return enabled;
    }

    private static NativeModuleSettings.Option toggle(String id) {
        return NativeModuleSettings.Option.toggle(id, label(id));
    }

    private static NativeModuleSettings.Option slider(String id, double min, double max, double step) {
        return NativeModuleSettings.Option.slider(id, label(id), min, max, step);
    }

    private static NativeModuleSettings.Option color(String id) {
        return NativeModuleSettings.Option.color(id, label(id));
    }

    private static NativeModuleSettings.Option choice(String id, List<String> choices) {
        return NativeModuleSettings.Option.choice(id, label(id), choices);
    }

    private static String label(String id) {
        return LunarTranslations.translate("settings", id);
    }

    private static NativeModuleSettings.Group category(String lunarName, List<NativeModuleSettings.Node> children) {
        String label = LunarTranslations.translate("settings.labels", lunarName).toUpperCase(Locale.ROOT);
        return new NativeModuleSettings.Group(NativeModuleSettingsLayout.SECTION_PREFIX + lunarName, label,
                new ArrayList<>(children), false);
    }

    private static Predicate<NativeModuleSettings.Page> whenFalse(String id) {
        return page -> !Boolean.TRUE.equals(page.value(id));
    }

    private static Predicate<NativeModuleSettings.Page> whenTrue(String id) {
        return page -> Boolean.TRUE.equals(page.value(id));
    }

    static <E extends Enum<E>> List<String> names(Class<E> type) {
        List<String> names = new ArrayList<>();
        for (E value : type.getEnumConstants()) names.add(value.name());
        return names;
    }
}
