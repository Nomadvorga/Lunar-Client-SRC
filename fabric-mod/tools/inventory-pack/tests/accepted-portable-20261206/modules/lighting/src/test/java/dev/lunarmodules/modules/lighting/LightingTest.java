package dev.lunarmodules.modules.lighting;

import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HexFormat;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import static dev.lunarmodules.modules.lighting.Lighting.*;

public final class LightingTest {
    private static int checks;
    private static void check(boolean value, String message) { checks++; if (!value) throw new AssertionError(message); }
    private static void eq(float expected, float actual, String message) { check(Float.floatToIntBits(expected) == Float.floatToIntBits(actual), message + ": " + expected + " != " + actual); }
    private static Context context(boolean world, boolean version, boolean replay, boolean notifications) {
        return new Context(world, new VersionPredicates(version), replay, notifications);
    }
    private static final Context MENU = context(false, false, false, true);
    private static final Context WORLD = context(true, true, false, true);
    private static final class Backend implements GammaOverrides, Shaders, UserInterface {
        final List<String> calls = new ArrayList<>();
        float underlyingGamma = .37f;
        Float override;
        Optional<Boolean> external = Optional.empty();
        Optional<ShaderPackState> integration = Optional.empty();
        boolean nullNotification;
        Lighting module;
        float visibleGamma() { return override == null ? underlyingGamma : override; }
        public void setGammaOverride(float value) { calls.add("gamma:" + value); override = value; }
        public void removeGammaOverride() { calls.add("remove"); override = null; }
        public Optional<Boolean> externalHasShaders() { calls.add("external?"); return external; }
        public Optional<ShaderPackState> integrationState() { calls.add("integration?"); return integration; }
        public void setExternalShaderPack(String pack) { calls.add("external:" + pack); }
        public void toggleIntegrationShaders(boolean value) { calls.add("integration:" + value); }
        public void displayLightingConfirmation(Confirmation confirmation) { calls.add("confirm:" + confirmation.target()); }
        public void closeScreen() { calls.add("close"); }
        public Notification notify(Message message) {
            calls.add("notify:" + message.translationKey);
            return nullNotification ? null : duration -> calls.add("duration:" + duration);
        }
        Lighting create() { module = new Lighting(new NativeServices(this, this, this)); return module; }
    }
    private static void lifecycleAndRestoration() {
        Backend b = new Backend(); Lighting m = b.create();
        check(m.isEnabled() && m.fullBright() && m.isFullBrightActive(), "source super(true), fullBright=true");
        eq(1, m.brightnessBoost(), "boost default"); check(m.fullBrightToggle().equals(KeyBinding.DEFAULT), "no key/modifiers");
        check(b.calls.isEmpty(), "constructor registers event; no invented gamma write");
        m.initializeOptions(); check(b.calls.equals(List.of("gamma:100.0", "gamma:100.0")), "two immediate callbacks");
        b.calls.clear(); m.onGameSettingsEvent(); check(b.calls.equals(List.of("gamma:100.0")), "tick refresh");
        m.setEventDeliveryAllowed(false); b.calls.clear(); m.onGameSettingsEvent(); check(b.calls.isEmpty(), "event gate");
        check(m.isFullBrightActive(), "query independent of delivery gate"); m.setEventDeliveryAllowed(true);
        m.setBrightnessBoost(2.34567f); eq(2.34567f, m.brightnessBoost(), "unrounded float option"); eq(100, b.visibleGamma(), "fullBright takes priority");
        m.setFullBright(false, MENU); eq(2.34567f, b.visibleGamma(), "boost used when fullBright off");
        m.setBrightnessBoost(-100); eq(1, b.visibleGamma(), "boost lower bound"); m.setBrightnessBoost(100); eq(10, b.visibleGamma(), "boost upper bound");
        b.underlyingGamma = .81f; b.calls.clear(); m.onEnablementChanged(false, MENU);
        check(b.calls.equals(List.of("remove")), "disable removes override"); eq(.81f, b.visibleGamma(), "restores current underlying value, not a saved guess");
        b.calls.clear(); m.onGameSettingsEvent(); m.setBrightnessBoost(4); m.setFullBright(true, MENU);
        check(b.calls.isEmpty() && !m.isFullBrightActive(), "disabled settings event and callbacks do not write gamma");
        m.onEnablementChanged(true, MENU); eq(100, b.visibleGamma(), "reenable refreshes");
        check(b.calls.equals(List.of("external?", "integration?", "gamma:100.0")), "enable query order");
    }
    private static void confirmations() {
        for (boolean external : new boolean[]{false, true}) {
            Backend b = new Backend(); Lighting m = b.create();
            b.external = Optional.of(external); b.integration = Optional.of(new ShaderPackState(true, "a-pack"));
            Confirmation c = m.onEnablementChanged(true, MENU).orElseThrow();
            check(c.target() == (external ? ShaderTarget.EXTERNAL_CONFIG : ShaderTarget.SHADER_INTEGRATION), "external shader priority");
            check(c.translationPath().equals("gui.lightingConfirm"), "native confirmation translation");
            check(b.override == null, "conflict waits before gamma refresh"); b.calls.clear();
            m.answerConfirmation(c, true, MENU);
            check(b.calls.equals(List.of(external ? "external:OFF" : "integration:false", "gamma:100.0", "close")), "accept shader write then gamma then close");
            check(m.isEnabled() && m.pendingConfirmation().isEmpty(), "answered close resets pending");
        }
        for (String pack : new String[]{"(off)", "OFF", "", null}) {
            Backend b = new Backend(); Lighting m = b.create(); b.integration = Optional.of(new ShaderPackState(true, pack));
            check(m.onEnablementChanged(true, MENU).isPresent() == !"(off)".equals(pack), "exact off sentinel, pack=" + pack);
        }
        Backend disabled = new Backend(); Lighting md = disabled.create(); disabled.integration = Optional.of(new ShaderPackState(false, "pack"));
        check(md.onEnablementChanged(true, MENU).isEmpty(), "disabled integration does not conflict");
        Backend deny = new Backend(); Lighting m = deny.create(); deny.external = Optional.of(true);
        Confirmation c = m.onEnablementChanged(true, MENU).orElseThrow(); deny.calls.clear();
        m.answerConfirmation(c, false, MENU); check(deny.calls.equals(List.of("remove", "close")), "deny disables before close");
        check(!m.isEnabled() && m.pendingConfirmation().isEmpty(), "deny lifecycle");
        c = m.onEnablementChanged(true, MENU).orElseThrow(); deny.calls.clear(); m.onConfirmationClosed(c, MENU);
        check(deny.calls.equals(List.of("remove")) && !m.isEnabled(), "escape without answer disables");
        c = m.onEnablementChanged(true, MENU).orElseThrow(); deny.calls.clear(); m.answerConfirmation(c, true, MENU);
        check(m.isEnabled() && !deny.calls.contains("remove"), "answer flag was reset after prior close");
        try { m.answerConfirmation(c, true, MENU); throw new AssertionError("stale confirmation accepted"); }
        catch (IllegalStateException expected) { check(true, "stale native callback rejected"); }
    }
    private static void warningGates() {
        for (boolean world : new boolean[]{false, true}) for (boolean version : new boolean[]{false, true})
            for (boolean replay : new boolean[]{false, true}) for (boolean notifications : new boolean[]{false, true}) {
                Context ctx = context(world, version, replay, notifications);
                Backend b = new Backend(); Lighting m = b.create(); m.setFullBright(false, ctx);
                boolean warn = world && version && !replay && notifications;
                check(b.calls.contains("notify:disable_full_bright_in_world_warning") == warn, "fullBright warning gate " + ctx);
                check(b.calls.contains("duration:5000") == warn, "fullBright warning duration");
                if (warn) check(b.calls.indexOf("duration:5000") < b.calls.indexOf("gamma:1.0"), "warning before refresh");
                b = new Backend(); m = b.create(); m.onEnablementChanged(false, ctx);
                warn = world && version;
                check(b.calls.contains("notify:disable_in_world_warning") == warn, "disable warning deliberately independent of replay/manager gate");
                check(b.calls.get(b.calls.size() - 1).equals("remove"), "warning before override removal");
            }
        Backend b = new Backend(); Lighting m = b.create(); m.setFullBright(false, MENU); b.calls.clear(); m.onEnablementChanged(false, WORLD);
        check(b.calls.equals(List.of("remove")), "no disable warning when fullBright false");
        b = new Backend(); m = b.create(); m.onAutomaticDisableRequested(context(true, true, true, true));
        check(m.isEnabled() && b.calls.isEmpty(), "automatic disable suppressed in replay");
        m.onAutomaticDisableRequested(WORLD);
        check(b.calls.equals(List.of("notify:disabled_automatically", "duration:3000", "notify:disable_in_world_warning", "duration:5000", "remove")), "automatic warning and regular disable order");
        b.calls.clear(); m.onAutomaticDisableRequested(MENU); check(b.calls.isEmpty(), "already disabled avoids warning/transition");
        b = new Backend(); m = b.create(); b.nullNotification = true; m.onAutomaticDisableRequested(MENU);
        check(!m.isEnabled() && b.calls.equals(List.of("notify:disabled_automatically", "remove")), "automatic path accepts null notification");
        b = new Backend(); m = b.create(); b.nullNotification = true;
        try { m.setFullBright(false, WORLD); throw new AssertionError("required notification silently skipped"); }
        catch (NullPointerException expected) { check(!m.fullBright(), "required service failure explicit after option mutation"); }
    }
    private static KeyInput key(Key key, boolean pressed, boolean down, boolean shift, boolean control, boolean alt, boolean screen, long time) {
        return new KeyInput(key, pressed, down, shift, control, alt, screen, time);
    }
    private static void inputAndConfig() {
        Backend b = new Backend(); Lighting m = b.create();
        check(m.saveOptions().isEmpty(), "default option omission");
        m.setFullBrightToggle(new KeyBinding(Key.KEY_K, true, true, true));
        check(!m.onKeyInput(key(Key.KEY_J, true, true, true, true, true, false, 0)), "unrelated key");
        check(!m.onKeyInput(key(Key.KEY_K, true, true, true, true, true, true, 0)), "screen blocks input");
        check(!m.onKeyInput(key(Key.KEY_K, true, false, true, true, true, false, 0)), "native isKeyDown gate");
        check(!m.onKeyInput(key(Key.KEY_K, true, true, false, true, true, false, 0)), "shift required");
        check(!m.onKeyInput(key(Key.KEY_K, true, true, true, false, true, false, 0)), "control required");
        check(!m.onKeyInput(key(Key.KEY_K, true, true, true, true, false, false, 0)), "alt required");
        check(m.onKeyInput(key(Key.KEY_K, true, true, true, true, true, false, 1000)), "matching key fires");
        check(!m.fullBright() && b.calls.equals(List.of("gamma:1.0")), "key bypasses warning callback");
        m.onKeyInput(key(Key.KEY_K, false, false, true, true, true, false, 1200));
        check(!m.keyState().down() && m.keyState().lastShortRelease().orElseThrow(), "200ms inclusive release");
        m.onKeyInput(key(Key.KEY_K, true, true, true, true, true, false, 1300));
        m.onKeyInput(key(Key.KEY_K, false, false, true, true, true, false, 1501));
        check(!m.keyState().lastShortRelease().orElseThrow(), "201ms long release");
        m.onEnablementChanged(false, MENU); b.calls.clear(); m.onFullBrightTogglePressed(); check(!m.fullBright() && b.calls.isEmpty(), "silent key option works while disabled");
        m.setBrightnessBoost(3.14159f); Map<String, Object> saved = m.saveOptions();
        Backend copy = new Backend(); Lighting n = copy.create(); n.loadOptions(saved, MENU); check(n.saveOptions().equals(saved), "current schema round trip");
        Map<?, ?> binding = (Map<?, ?>) saved.get("fullBrightToggle"); check(binding.get("value").equals("KEY_K") && Boolean.TRUE.equals(binding.get("alt")), "original key identity codec");
        n.resetOptions(MENU); check(n.saveOptions().isEmpty(), "option reset");
        Map<String, Object> legacy = migrateLegacyFullBrightKey(Map.of("fullBright", "KEY_F", "fullBrightShift", true, "fullBrightControl", false, "fullBrightAlt", true));
        check(legacy.get("fullBrightToggle").equals("KEY_F") && legacy.get("fullBrightToggleShift").equals(true) && !legacy.containsKey("fullBright"), "legacy enum migration");
        check(migrateLegacyFullBrightKey(Map.of("fullBright", false)).equals(Map.of("fullBright", false)), "boolean is not key migration");
        check(migrateLegacyFullBrightKey(Map.of("fullBright", "invalid")).containsKey("fullBright"), "invalid key preserved for coordinator error handling");
        check(m.snapshot().fullBrightToggle().value() == Key.KEY_K, "typed configuration snapshot");
        try { new NativeServices(null, b, b); throw new AssertionError("missing gamma accepted"); }
        catch (NullPointerException expected) { check(true, "gamma native service required"); }
    }
    private static void evidence() throws Exception {
        Path root = Path.of("reference");
        byte[] source = Files.readAllBytes(root.resolve("client_p_62_p_09_p_33_Lighting.java.txt"));
        check(HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(source)).equals("c4525ff42bcaccaf3106c74a3f8cee30bfe0e0063b893bffdc59ede99ca00be8"), "authoritative source SHA-256");
        check(Files.readString(root.resolve("client_p_62_p_09_p_33_Lighting.javap.txt")).contains("bridge$removeGammaOverride"), "original cleanup invocation");
        check(Files.readString(root.resolve("client_p_62_p_09_p_33_Lighting-1.javap.txt")).contains("close"), "anonymous confirmation close bytecode");
        String keys = Files.readString(root.resolve("p_23_p_28_C_00306.java.txt"));
        java.util.Set<String> recovered = new java.util.HashSet<>();
        java.util.regex.Matcher matcher = java.util.regex.Pattern.compile("\\b(KEY_[A-Z0-9_]+)\\(").matcher(keys);
        while (matcher.find()) recovered.add(matcher.group(1));
        check(recovered.equals(java.util.Arrays.stream(Key.values()).map(Enum::name).collect(java.util.stream.Collectors.toSet())), "all original key enum identities");
        check(Files.readString(root.resolve("mapping-extract.tiny")).contains("m_16355"), "method mapping");
    }
    public static void main(String[] args) throws Exception {
        lifecycleAndRestoration(); confirmations(); warningGates(); inputAndConfig(); evidence();
        System.out.println("LightingTest PASS: " + checks + " checks; gamma lifecycle/restoration, shader confirmation, warning/replay gates, input/config, portable evidence");
    }
}
