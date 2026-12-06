package dev.lunarmodules.modules.threedskins;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Properties;

/** Persistent options from C_03402; wire names are unmodified. */
public final class SkinSettings {
    public boolean enabled;
    public boolean enableHat = true, enableJacket = true, enableLeftSleeve = true, enableRightSleeve = true;
    public boolean enableLeftPants = true, enableRightPants = true, enableSkulls = true, enableSkullsItems = true, showOthers = true;
    public final FloatOption baseVoxelSize = new FloatOption(1.15F, 1.001F, 1.4F);
    public final FloatOption bodyVoxelWidthSize = new FloatOption(1.05F, 1.001F, 1.4F);
    public final FloatOption headVoxelSize = new FloatOption(1.18F, 1.001F, 1.25F);
    public final FloatOption firstPersonVoxelSize = new FloatOption(1.1F, 1.001F, 1.3F);
    public final FloatOption skullVoxelSize = new FloatOption(1.1F, 1.001F, 1.2F);
    private int renderDistanceLod = 14;
    public int renderDistanceLod() { return renderDistanceLod; }
    public void renderDistanceLod(int value) { renderDistanceLod = Math.max(5, Math.min(40, value)); }
    public int distanceSquared() { int distance = renderDistanceLod; return distance * distance; }
    public static final class FloatOption {
        public final float defaultValue, min, max;
        private float value;
        FloatOption(float value, float min, float max) { this.defaultValue = this.value = value; this.min = min; this.max = max; }
        public float get() { return value; }
        public void set(float value) {
            // C_02697 uses Comparable<Float>, so NaN clamps to max, unlike Math.min.
            if (Float.compare(value, min) < 0) value = min;
            if (Float.compare(value, max) > 0) value = max;
            this.value = value;
        }
        public void reset() { value = defaultValue; }
    }
    private Map<String, FloatOption> numeric() {
        LinkedHashMap<String, FloatOption> values = new LinkedHashMap<>();
        values.put("baseVoxelSize", baseVoxelSize); values.put("bodyVoxelWidthSize", bodyVoxelWidthSize);
        values.put("headVoxelSize", headVoxelSize); values.put("firstPersonVoxelSize", firstPersonVoxelSize); values.put("skullVoxelSize", skullVoxelSize);
        return values;
    }
    /** Portable properties codec; Gson/Apollo transport remains adapter-owned. Missing keys preserve current values. */
    public Properties save() {
        Properties p = new Properties();
        p.setProperty("enabled", Boolean.toString(enabled));
        p.setProperty("enableHat", Boolean.toString(enableHat)); p.setProperty("enableJacket", Boolean.toString(enableJacket));
        p.setProperty("enableLeftSleeve", Boolean.toString(enableLeftSleeve)); p.setProperty("enableRightSleeve", Boolean.toString(enableRightSleeve));
        p.setProperty("enableLeftPants", Boolean.toString(enableLeftPants)); p.setProperty("enableRightPants", Boolean.toString(enableRightPants));
        p.setProperty("enableSkulls", Boolean.toString(enableSkulls)); p.setProperty("enableSkullsItems", Boolean.toString(enableSkullsItems)); p.setProperty("showOthers", Boolean.toString(showOthers));
        p.setProperty("renderDistanceLod", Integer.toString(renderDistanceLod));
        numeric().forEach((key, value) -> p.setProperty(key, Float.toString(value.get())));
        return p;
    }
    public void load(Properties p) {
        enabled = bool(p, "enabled", enabled);
        enableHat = bool(p, "enableHat", enableHat); enableJacket = bool(p, "enableJacket", enableJacket);
        enableLeftSleeve = bool(p, "enableLeftSleeve", enableLeftSleeve); enableRightSleeve = bool(p, "enableRightSleeve", enableRightSleeve);
        enableLeftPants = bool(p, "enableLeftPants", enableLeftPants); enableRightPants = bool(p, "enableRightPants", enableRightPants);
        enableSkulls = bool(p, "enableSkulls", enableSkulls); enableSkullsItems = bool(p, "enableSkullsItems", enableSkullsItems); showOthers = bool(p, "showOthers", showOthers);
        if (p.containsKey("renderDistanceLod")) renderDistanceLod(Integer.parseInt(p.getProperty("renderDistanceLod")));
        numeric().forEach((key, value) -> { if (p.containsKey(key)) value.set(Float.parseFloat(p.getProperty(key))); });
    }
    private static boolean bool(Properties p, String key, boolean fallback) { return p.containsKey(key) ? Boolean.parseBoolean(p.getProperty(key)) : fallback; }
    public void reset() { load(new SkinSettings().save()); }
}
