package dev.lunarmodules.modules.tntcountdown;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import static dev.lunarmodules.modules.tntcountdown.TntCountdownModule.*;

public final class TntCountdownModuleTest {
    private static int checks;
    private static void eq(Object expected, Object actual) {
        checks++; if (!expected.equals(actual)) throw new AssertionError(expected + " != " + actual);
    }
    private static final Environment NORMAL = new Environment(1, null, false, SOLID_COLORS);
    private static final class Entity implements TntEntity {
        final UUID uuid = UUID.randomUUID(); final int id;
        int fuse = 10, maximum = 10; boolean removed;
        final List<String> changes = new ArrayList<>();
        Entity(int id) { this.id = id; }
        public EntitySnapshot snapshot() { return new EntitySnapshot(uuid, id, 10, 20, 30, fuse, maximum, removed); }
        public void setMaximumFuse(int value) { maximum = value; changes.add("max:" + value); }
        public void setFuse(int value) { fuse = value; changes.add("fuse:" + value); }
    }
    private static final class Canvas implements WorldCanvas {
        final List<String> calls = new ArrayList<>();
        public float textWidth(List<Span> spans) { return 25; }
        public void normal(float x, float y, float z) { calls.add("normal"); }
        public void push() { calls.add("push"); }
        public void pop() { calls.add("pop"); }
        public void translate(float x, float y, float z) { calls.add("translate:" + x + ":" + y + ":" + z); }
        public void rotate(float degrees, float x, float y, float z) { calls.add("rotate:" + degrees); }
        public void scale(float x, float y, float z) { calls.add("scale:" + x + ":" + z); }
        public void background(float l, float t, float r, float b, float z, float red, float green, float blue, float alpha) {
            calls.add("background:" + l + ":" + t + ":" + r + ":" + b + ":" + z + ":" + alpha);
        }
        public void text(List<Span> text, float x, float y, int argb, boolean shadow) { calls.add("text:" + x + ":" + shadow); }
        public void resetColor() { calls.add("reset"); }
    }
    public static void main(String[] args) {
        Settings settings = new Settings(); AtomicInteger ids = new AtomicInteger();
        TntCountdownModule module = new TntCountdownModule(settings, Locale.US, () -> "label-" + ids.incrementAndGet());
        eq(false, settings.enabled); eq(80, module.defaultFuse());
        Entity first = new Entity(4); eq(null == module.onTntSpawn(first, NORMAL), true);
        module.setEnabled(true);
        String id = module.onTntSpawn(first, NORMAL);
        eq(List.of("max:80", "fuse:80"), first.changes);
        eq("4.00", module.labels().get(id).plainText());
        eq(20.5, module.labels().get(id).y());
        eq(0x00ff00, module.labels().get(id).text().get(1).rgb());
        first.fuse = 40; module.onTick(NORMAL);
        eq("2.00", module.labels().get(id).plainText()); eq(0x7f7f00, module.labels().get(id).text().get(1).rgb());
        settings.adjustFuseTime(80); module.onTick(NORMAL);
        eq("2.00", module.labels().get(id).plainText()); eq(0xbf3f00, module.labels().get(id).text().get(1).rgb());
        settings.adjustFuseTime(-80); module.onTick(NORMAL); eq(0, module.trackedEntityCount());
        // Threshold max(1,maxFuse+offset), raw fuse > 0, <= threshold; no output subtraction.
        first.fuse = 1; module.onTntSpawn(first, NORMAL); first.fuse = 1; module.onTick(NORMAL);
        eq(1, module.trackedEntityCount()); first.fuse = 0; module.onTick(NORMAL); eq(0, module.trackedEntityCount());
        settings.adjustFuseTime(0);
        Entity bedwars = new Entity(8); String bw = module.onTntSpawn(bedwars, new Environment(1, "Bed Wars", true, SOLID_COLORS));
        eq("2.50", module.labels().get(bw).plainText());
        module.onTick(new Environment(1, "Bed Wars", false, SOLID_COLORS)); eq("4.00", module.labels().get(bw).plainText());
        settings.adjustForBedwars = BedwarsAdjustment.ALWAYS;
        module.onTick(new Environment(1, "Bed Wars", false, SOLID_COLORS)); eq("2.50", module.labels().get(bw).plainText());
        module.onTick(new Environment(2, "Bed Wars", true, SOLID_COLORS)); eq("4.00", module.labels().get(bw).plainText());
        module.onTick(new Environment(1, "bed wars", true, SOLID_COLORS)); eq("4.00", module.labels().get(bw).plainText());
        bedwars.fuse = 20; module.onTick(new Environment(1, "Bed Wars", true, SOLID_COLORS));
        eq("0.00", module.labels().get(bw).plainText()); eq(0xfe0000, module.labels().get(bw).text().get(1).rgb());
        settings.adjustForBedwars = BedwarsAdjustment.NEVER;
        module.onTick(new Environment(1, "Bed Wars", true, SOLID_COLORS)); eq("1.00", module.labels().get(bw).plainText());
        settings.staticCountdownColor = true; settings.textPrefix = "TNT ";
        List<Float> colorCoordinates = new ArrayList<>();
        module.onTick(new Environment(1, null, false, (key, base, coordinate) -> {
            colorCoordinates.add(coordinate); return key.equals("color") ? 0x80112233 : 0xffaabbcc;
        }));
        eq(List.of(20f, 20f), colorCoordinates);
        eq("TNT 1.00", module.labels().get(bw).plainText());
        eq(0x112233, module.labels().get(bw).text().get(1).rgb());
        eq(0xaabbcc, module.labels().get(bw).text().get(0).rgb());
        eq(true, module.overrideFuse(5, bedwars.uuid, -999, 0)); eq(0, bedwars.fuse); eq(0, bedwars.maximum);
        module.onTick(NORMAL); eq(0, module.trackedEntityCount());
        module.defaultFuse(-50); eq(1, module.defaultFuse());
        Entity old = new Entity(7); String oldId = module.onTntSpawn(old, NORMAL);
        old.removed = true;
        Entity reused = new Entity(7); String newId = module.onTntSpawn(reused, NORMAL);
        eq(false, oldId.equals(newId)); eq(2, module.trackedEntityCount());
        module.onTick(NORMAL); eq(1, module.trackedEntityCount()); eq(true, module.labels().containsKey(newId));
        eq(true, module.overrideFuse(4, UUID.randomUUID(), 7, 50)); eq(50, reused.fuse);
        eq(false, module.overrideFuse(old.uuid, 2));
        module.onTick(NORMAL);
        Canvas canvas = new Canvas();
        eq(1, module.render(canvas, new Camera(1, 2, 3, 90, 30, true, false), false));
        eq("normal", canvas.calls.get(0)); eq("translate:9.0:19.5:27.0", canvas.calls.get(2));
        eq("rotate:-90.0", canvas.calls.get(3)); eq("rotate:30.0", canvas.calls.get(4));
        eq("background:-13.0:-1.0:13.0:8.0:0.05:0.25", canvas.calls.get(6));
        eq(true, canvas.calls.contains("text:-12.5:false"));
        Canvas shifted = new Canvas(); module.render(shifted, new Camera(1, 2, 3, 0, 0, false, true), false);
        eq("translate:9.0:19.0:27.0", shifted.calls.get(1));
        settings.background = false; module.onTick(NORMAL);
        Canvas noBackground = new Canvas(); module.render(noBackground, new Camera(0, 0, 0, 0, 0, false, false), false);
        eq(false, noBackground.calls.stream().anyMatch(s -> s.startsWith("background")));
        eq(0, module.render(new Canvas(), new Camera(0, 0, 0, 0, 0, false, false), true));
        settings.adjustFuseTime(20); module.onLocalPlayerSpawn(); eq(80, module.defaultFuse()); eq(20, settings.adjustFuseTime()); eq(0, module.trackedEntityCount());
        module.onTntSpawn(new Entity(1), NORMAL); module.setEnabled(false); eq(0, module.labels().size());
        TntCountdownModule german = new TntCountdownModule(new Settings(), Locale.GERMANY, () -> "de");
        eq("1,00", german.countdown(20, 0, 80, SOLID_COLORS).get(1).text());
        System.out.println("TntCountdownModuleTest: " + checks + " checks passed");
    }
}
