package dev.lunarmodules.modules.itemphysics;

import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HexFormat;
import java.util.List;
import java.util.Optional;

public final class ItemPhysicsTest {
    private static int checks;
    private static void check(boolean value, String message) { checks++; if (!value) throw new AssertionError(message); }
    private static void eq(double actual, double expected, String message) { check(Double.doubleToLongBits(actual) == Double.doubleToLongBits(expected), message + ": " + actual + " != " + expected); }
    private static final class Entity implements ItemPhysics.Entity {
        int id = 7; double x, y, z, mx = 1, my, mz; boolean ground;
        public int entityId() { return id; } public double x() { return x; } public double y() { return y; } public double z() { return z; }
        public boolean onGround() { return ground; } public double motionX() { return mx; } public double motionY() { return my; } public double motionZ() { return mz; }
    }
    private static final class Event implements ItemPhysics.RotationEvent {
        final List<String> order = new ArrayList<>(); final List<float[]> rotations = new ArrayList<>();
        int id = 7; double yaw = 33.125; float partial = 0.5F;
        public int entityId() { return id; } public double yaw() { return yaw; } public float partialTicks() { return partial; }
        public ItemPhysics.EulerMatrix matrix() { return (x,y,z) -> { order.add("rotate"); rotations.add(new float[]{x,y,z}); }; }
        public void cancelVanillaRotation() { order.add("cancel"); }
    }
    private static void evidence() throws Exception {
        String inventory = Files.readString(Path.of("evidence/inventory.json"));
        check(inventory.contains("\"unitStatus\": \"VERIFIED\""), "original status retained");
        String source = Files.readString(Path.of("evidence/com_moonsworth_lunar_client_p_62_p_09_p_65_ItemPhysics.java"));
        check(source.contains("Math.min(var13 * 100.0, 30.0)") && source.contains("var15 += 0.8 * var2.f_09591"), "source-derived speed fixture");
        for (String line : Files.readAllLines(Path.of("evidence/manifest.sha256"))) {
            String[] parts = line.split("\t", 2);
            check(HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(Files.readAllBytes(Path.of("evidence", parts[1])))).equals(parts[0]), "local evidence hash " + parts[1]);
        }
    }
    public static void main(String[] args) throws Exception {
        evidence();
        int[] clears = {0};
        ItemPhysics.EntityCache cache = new ItemPhysics.EntityCache() { public boolean hasEntityMode() { return true; } public void clear() { clears[0]++; } };
        ItemPhysics p = new ItemPhysics(8, cache);
        check(p.save().equals(ItemPhysics.Configuration.defaults()), "constructor defaults");
        eq(ItemPhysics.MIN_SPEED, (double) 0.1F, "minimum metadata"); eq(ItemPhysics.MAX_SPEED, 4, "maximum metadata");
        Entity entity = new Entity(); Event disabled = new Event(); p.rotate(disabled, null); check(disabled.order.isEmpty(), "disabled leaves event untouched");
        eq(p.heightOffset(7, false, true, true, 9), 9, "disabled offset");
        p.setEnabled(true); check(clears[0] == 1, "enable invalidates turbo entity cache >=8");
        Event first = new Event(); p.rotate(first, id -> Optional.of(entity));
        check(first.order.equals(List.of("cancel", "rotate", "rotate", "rotate")), "cancel precedes exact Euler calls");
        eq(first.rotations.get(0)[0], 90, "first X90"); eq(first.rotations.get(1)[2], 33.125, "second Z yaw"); eq(first.rotations.get(2)[0], 0, "new state zero");
        p.tick(true, false); var state = p.rotation(7).orElseThrow(); eq(state.current(), 3, "tick one angle"); eq(state.previous(), 0, "tick one previous"); eq(state.smoothedSpeed(), 6, "speed cap then smoothing");
        p.tick(true, false); state = p.rotation(7).orElseThrow(); eq(state.current(), 3.0 + (6.0 + 0.8 * 6.0) * 0.5F, "second tick recurrence");
        Event second = new Event(); p.rotate(second, null); eq(second.rotations.get(2)[0], (double) (float) (3.0 + (state.current() - 3.0) * 0.5), "unclamped partial interpolation");
        second = new Event(); second.partial = 2; p.rotate(second, null); eq(second.rotations.get(2)[0], (double) (float) (3 + (state.current()-3)*2), "partial outside unit interval retained");
        var frozen = p.rotation(7); p.tick(true, true); check(p.rotation(7).equals(frozen), "paused freezes");
        entity.x = Double.NaN; p.tick(true, false); check(p.rotation(7).equals(frozen), "NaN X retains state"); entity.x = 0;
        entity.y = Double.NaN; p.tick(true, false); check(p.rotation(7).equals(frozen), "NaN Y retains state"); entity.y = 0;
        entity.z = Double.NaN; p.tick(true, false); check(p.rotation(7).equals(frozen), "NaN Z retains state"); entity.z = 0;
        entity.ground = true; p.tick(true, false); state = p.rotation(7).orElseThrow(); eq(state.current(), 0, "settled angle"); eq(state.previous(), 0, "ground resets previous"); eq(state.smoothedSpeed(), 0, "ground resets speed");
        double[] angles = {-720, -1, 0, 90, Math.nextUp(90.0), 180, Math.nextDown(270.0), 270, 360, 540, Double.POSITIVE_INFINITY, Double.NaN};
        double[] rests = {0,0,0,0,180,180,180,0,0,0,0,0};
        for (int i=0;i<angles.length;i++) eq(ItemPhysics.restingAngle(angles[i]), rests[i], "strict non-modulo resting boundary " + angles[i]);
        // java.util.Random(7).nextFloat() = 0.730699; fixture from JDK algorithm, no original execution.
        eq(p.heightOffset(7,false,false,true,0), (double) (0.035F + 0.730699F * 0.01F), "seeded normal offset");
        eq(p.heightOffset(7,true,true,true,0), (double) ((-0.08F + 0.730699F * 0.01F) + 0.125F), "exact enum and block lift");
        eq(p.heightOffset(7,true,true,false,0), (double) (-0.08F + 0.730699F * 0.01F), "non-special block");
        var model = p.modelParameters(123, 0.3F, 987); check(model.seed()==987, "model seed >1"); eq(model.spread(), (double)(0.3F*0.5F), "half spread");
        p.tick(false, true); check(p.trackedEntityCount()==0, "world loss wins over paused");
        Event absent = new Event(); p.rotate(absent, id -> Optional.empty()); check(absent.rotations.size()==2, "missing native entity only base rotations");
        boolean failed=false; try { p.rotate(new Event(), null); } catch (NullPointerException expected) { failed=true; } check(failed,"missing required world fails explicitly");
        p.rotate(new Event(), id -> Optional.of(entity)); p.setEnabled(false); check(p.trackedEntityCount()==0 && clears[0]==2, "disable clears state and entity cache");
        p.setEnabled(false); check(clears[0]==2,"unchanged enable state no lifecycle callback");
        ItemPhysics old = new ItemPhysics(1, cache); old.setEnabled(true); check(old.modelParameters(123,2,987).seed()==123,"version1 seed unchanged"); check(clears[0]==2,"version1 no turbo cache");
        old.setRotationSpeed(4); var saved=old.save(); old.resetConfiguration(); old.load(saved); check(old.save().equals(saved),"typed load/save roundtrip");
        p.sourceEnablementCallback(false);check(clears[0]==3,"forced same-value source callback invalidates cache");
        ItemPhysics noCache=new ItemPhysics(8,null);noCache.setEnabled(true);noCache.sourceEnablementCallback(false);check(!noCache.save().enabled(),"absent optional cache supported");
        ItemPhysics slow=new ItemPhysics(7,cache);slow.setEnabled(true);Entity slowEntity=new Entity();slowEntity.mx=0.01;slowEntity.my=0.02;slowEntity.mz=-0.01;
        slow.rotate(new Event(),id->Optional.of(slowEntity));slow.tick(true,false);
        double motion=Math.sqrt(0.01*0.01+0.02*0.02+-0.01*-0.01);eq(slow.rotation(7).orElseThrow().smoothedSpeed(),Math.min(motion*100,30)*0.2,"uncapped all-axis speed");check(clears[0]==3,"version7 no turbo invalidation");
        // Clear the new portable object's WeakReference deterministically instead of relying on GC timing.
        var statesField=ItemPhysics.class.getDeclaredField("states");statesField.setAccessible(true);var states=(java.util.Map<?,?>)statesField.get(slow);
        Object entry=states.get(7);var entityField=entry.getClass().getDeclaredField("entity");entityField.setAccessible(true);((java.lang.ref.WeakReference<?>)entityField.get(entry)).clear();
        slow.tick(true,false);check(slow.trackedEntityCount()==0,"cleared weak target removed on tick");
        System.out.println("ItemPhysicsTest PASS " + checks + " checks; source-derived tick/rotation/random/lifecycle boundaries");
    }
}
