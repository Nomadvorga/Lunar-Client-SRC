package dev.renderhud.cosmetics.render;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.renderhud.cosmetics.catalog.CosmeticCatalog;
import dev.renderhud.cosmetics.particle.ParticleMath.Vec3;
import dev.renderhud.cosmetics.particle.ParticleScheme;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.util.math.MatrixStack;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/** Exact cosmetic-morph declarations, independent of Gecko event names or cosmetic display names. */
final class CosmeticParticleResources {
    private static final String INDEX = "lunar:cosmetics/indexes/cosmetic_morphs.json";
    private static final String CONFIGURATION = "lunar:particles/configuration.json";
    private static final Pattern MORPH = Pattern.compile("\\{Scheme:\"([a-zA-Z0-9_-]+)\",Name:\"snowstorm\"}");
    record Effect(String resource, ParticleScheme scheme, String bone, long start, long length,
                  Vec3 translation, Vec3 rotationDegrees, Vec3 scale) {
        boolean active(int cycleTick) { return cycleTick >= start && cycleTick < start + length; }
    }
    record Attachment(String morph, int cycleTicks, List<Effect> effects) {
        Attachment { effects = List.copyOf(effects); }
    }
    private final CosmeticCatalog catalog;
    private JsonObject index, configuration;
    // The source declares ten cosmetic mappings and eight distinct schemes. Bound future additions too.
    private final Map<Integer, Attachment> attachments = new LinkedHashMap<>();
    private final Map<String, ParticleScheme> schemes = new LinkedHashMap<>();

    CosmeticParticleResources(CosmeticCatalog catalog) { this.catalog = java.util.Objects.requireNonNull(catalog); }

    Attachment resolve(int id) throws IOException {
        var retained = attachments.get(id); if (retained != null) return retained;
        if (index == null) index = json(INDEX);
        String key = Integer.toString(id);
        if (!index.has(key)) return null;
        if (configuration == null) configuration = json(CONFIGURATION);
        var declaration = index.getAsJsonObject(key);
        String morph = declaration.get("morph").getAsString();
        int cycle = declaration.get("cycleTimeTicks").getAsInt();
        if (cycle <= 0) throw new IOException("Invalid declared cosmetic morph cycle: " + id);
        if (!configuration.has(morph)) throw new IOException("Missing declared cosmetic morph: " + morph);
        JsonArray definitions = configuration.getAsJsonObject(morph).getAsJsonArray("morphs");
        if (definitions == null || definitions.size() > 64) throw new IOException("Invalid cosmetic morph attachment count: " + id);
        var effects = new java.util.ArrayList<Effect>();
        for (var element : definitions) {
            var value = element.getAsJsonObject();
            var match = MORPH.matcher(value.get("morph").getAsString());
            if (!match.matches()) throw new IOException("Unsupported declared cosmetic morph NBT: " + morph);
            String resource = "lunar:particles/schemes/" + match.group(1) + ".particle.json";
            String bone = value.has("bone") ? value.get("bone").getAsString() : null;
            if (!"body".equals(bone)) throw new IOException("Unrecovered native cosmetic morph attachment: " + bone);
            if (!value.has("target") || !value.get("target").getAsBoolean()
                    || number(value, "fade_in") != 0 || number(value, "fade_out") != 0)
                throw new IOException("Unrecovered cosmetic morph target/fade behavior: " + morph);
            long start = value.get("start").getAsLong(), length = value.get("length").getAsLong();
            if (start < 0 || length < 0 || start > Long.MAX_VALUE - length) throw new IOException("Invalid morph interval: " + morph);
            var scheme = schemes.get(resource);
            if (scheme == null) {
                scheme = ParticleScheme.decode(json(resource));
                if (schemes.size() >= 64) schemes.remove(schemes.keySet().iterator().next());
                schemes.put(resource, scheme);
            }
            effects.add(new Effect(resource, scheme, bone, start, length, vector(value, "translate", Vec3.ZERO),
                    vector(value, "rotation", Vec3.ZERO), vector(value, "scale", new Vec3(1, 1, 1))));
        }
        var result = new Attachment(morph, cycle, effects);
        if (attachments.size() >= 128) attachments.remove(attachments.keySet().iterator().next());
        attachments.put(id, result); return result;
    }

    /** Source native BODY adapter, followed by the morph's translation, X/Y/Z rotations and scale.
     * The caller supplies the actual native model root in its own coordinate space. Emote poses use
     * a different original provider and cannot be substituted with this biped attachment. */
    static Matrix4f bodyTransform(Effect effect, ModelPart body, Matrix4fc root) {
        if (!"body".equals(effect.bone())) throw new IllegalArgumentException("Unsupported native morph bone: " + effect.bone());
        var matrices = new MatrixStack(); matrices.peek().getPositionMatrix().set(root);
        body.rotate(matrices);
        Matrix4f result = new Matrix4f(matrices.peek().getPositionMatrix()).translate(0, .375f, 0).scale(-1, -1, 1);
        Vec3 t = effect.translation(), r = effect.rotationDegrees(), s = effect.scale();
        return result.translate((float) t.x(), (float) t.y(), (float) t.z())
                .rotateX((float) Math.toRadians((float) r.x())).rotateY((float) Math.toRadians((float) r.y()))
                .rotateZ((float) Math.toRadians((float) r.z())).scale((float) s.x(), (float) s.y(), (float) s.z());
    }

    private JsonObject json(String resource) throws IOException {
        return JsonParser.parseString(new String(catalog.readAsset(resource), StandardCharsets.UTF_8)).getAsJsonObject();
    }
    private static float number(JsonObject object, String name) { return object.has(name) ? object.get(name).getAsFloat() : 0; }
    private static Vec3 vector(JsonObject object, String name, Vec3 fallback) throws IOException {
        if (!object.has(name)) return fallback;
        JsonArray value = object.getAsJsonArray(name);
        if (value.size() != 3) throw new IOException("Invalid morph transform: " + name);
        float x = value.get(0).getAsFloat(), y = value.get(1).getAsFloat(), z = value.get(2).getAsFloat();
        if (!Float.isFinite(x) || !Float.isFinite(y) || !Float.isFinite(z)) throw new IOException("Nonfinite morph transform: " + name);
        return new Vec3(x, y, z);
    }
    void clear() { attachments.clear(); schemes.clear(); index = configuration = null; }
}
