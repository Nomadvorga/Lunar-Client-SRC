package dev.renderhud.cosmetics.particle;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/** Immutable description and compiled expressions. Decoding never starts an emitter or loads a texture. */
public final class ParticleScheme {
    public enum Material { OPAQUE, ALPHA, BLEND }
    public record Diagnostic(String path, String reason) { }
    public record Curve(String name, boolean hermite, ParticleExpression input, ParticleExpression range,
                        List<ParticleExpression> nodes) {
        public Curve { nodes=List.copyOf(nodes); }
        double sample(ParticleExpression.Context context) {
            int n=nodes.size(); if(n==0)return 0; if(n==1)return nodes.get(0).evaluate(context);
            double d=input.evaluate(context)/range.evaluate(context);
            if(d<0)d=-(1+d);
            d=d<0?0:d>1?1:d;
            if(hermite) {
                if(n<=3)return nodes.get(n-2).evaluate(context);
                d*=n-3; int i=(int)d+1;
                return ParticleMath.hermite(node(i-1,context),node(i,context),node(i+1,context),node(i+2,context),d%1);
            }
            d*=n-1; int i=(int)d;
            return ParticleMath.lerp(node(i,context),node(i+1,context),d%1);
        }
        private double node(int i,ParticleExpression.Context c) { return nodes.get(Math.max(0,Math.min(i,nodes.size()-1))).evaluate(c); }
    }
    public static final class Component {
        private final String id;
        private final JsonElement source;
        private final Map<String,ParticleExpression> expressions;
        private Component(String id,JsonElement source,Map<String,ParticleExpression> expressions) {
            this.id=id; this.source=source.deepCopy(); this.expressions=Map.copyOf(expressions);
        }
        public String id() { return id; }
        public JsonElement source() { return source.deepCopy(); }
        public Map<String,ParticleExpression> expressions() { return expressions; }
        double eval(String path,double fallback,ParticleExpression.Context c) {
            ParticleExpression e=expressions.get(path); return e==null?fallback:e.evaluate(c);
        }
        JsonElement raw(String path) {
            JsonElement e=source;
            if(path.isEmpty())return e;
            for(String part:path.split("/")) {
                if(e==null)return null;
                if(e.isJsonObject())e=e.getAsJsonObject().get(part);
                else if(e.isJsonArray()&&part.matches("[0-9]+")) {
                    int i=Integer.parseInt(part);e=i<e.getAsJsonArray().size()?e.getAsJsonArray().get(i):null;
                } else return null;
            }
            return e;
        }
        boolean flag(String path,boolean fallback) { JsonElement e=raw(path); return e==null?fallback:e.getAsBoolean(); }
        String text(String path,String fallback) { JsonElement e=raw(path); return e==null?fallback:e.getAsString(); }
    }
    private final String identifier,texture,modernTexture,bone;
    private final Material material;
    private final List<Component> components;
    private final List<Curve> curves;
    private final List<Diagnostic> unsupported;
    private final List<String> ignoredComponents;
    private final JsonObject source;
    private ParticleScheme(JsonObject root) {
        source=root.deepCopy();
        JsonObject effect=required(root,"particle_effect"), description=required(effect,"description");
        JsonObject render=required(description,"basic_render_parameters");
        identifier=text(description,"identifier",""); bone=text(render,"bone",null);
        String image=text(render,"texture","textures/particle/particles");
        texture=image.equals("textures/particle/particles")?"lunar:particles/textures/default_particles.webp":image;
        modernTexture=text(render,"modern_texture",null);
        material=switch(text(render,"material","particles_opaque")) { case "particles_alpha" -> Material.ALPHA; case "particles_blend" -> Material.BLEND; default -> Material.OPAQUE; };
        List<Component> parts=new ArrayList<>(); List<Diagnostic> diagnostics=new ArrayList<>(); List<String> skipped=new ArrayList<>();
        for(var entry:required(effect,"components").entrySet()) {
            String id=entry.getKey(); Map<String,ParticleExpression> expressions=new LinkedHashMap<>();
            // The original registry never registers these two Blockbuster declarations.
            boolean ignored=!KNOWN.contains(id);
            if(ignored)skipped.add(id);
            else collect(entry.getValue(),"",expressions);
            if(id.equals("minecraft:particle_motion_collision")&&entry.getValue().isJsonObject()) {
                JsonElement enabled=entry.getValue().getAsJsonObject().get("enabled");
                if(enabled!=null) {
                    if(enabled.isJsonPrimitive()&&enabled.getAsJsonPrimitive().isBoolean())
                        throw new IllegalArgumentException("Original collision enabled expression requires numeric Molang, not a JSON boolean");
                    expressions.put("enabled",ParticleExpression.decode(enabled));
                }
            }
            Component component=new Component(id,entry.getValue(),expressions);
            if(id.equals("minecraft:particle_lifetime_expression")&&component.raw("expiration_expression")==null&&component.raw("max_lifetime")==null)
                throw new IllegalArgumentException("Particle lifetime requires expiration_expression or max_lifetime");
            if(id.startsWith("blockbuster:")&&!ignored&&component.raw("enabled")!=null&&!literalZero(component.raw("enabled")))
                diagnostics.add(new Diagnostic(id,"Enabled Blockbuster renderer is unavailable"));
            parts.add(component);
        }
        // setup() inserts initial speed=1 when absent, independent of the component's original order.
        if(parts.stream().noneMatch(c->c.id.equals("minecraft:particle_initial_speed")))
            parts.add(new Component("minecraft:particle_initial_speed",new com.google.gson.JsonPrimitive(1),Map.of("",ParticleExpression.constant(1))));
        components=List.copyOf(parts);
        ignoredComponents=List.copyOf(skipped);
        Map<String,Curve> decoded=new java.util.HashMap<>();
        if(effect.has("curves")&&effect.get("curves").isJsonObject())for(var entry:effect.getAsJsonObject("curves").entrySet()) {
            if(!entry.getValue().isJsonObject())continue;
            JsonObject curve=entry.getValue().getAsJsonObject(); List<ParticleExpression> nodes=new ArrayList<>();
            if(!curve.has("input")||!curve.has("horizontal_range"))
                diagnostics.add(new Diagnostic("curves/"+entry.getKey(),"Original curve input/horizontal_range is missing; evaluation would dereference null"));
            JsonArray array=curve.has("nodes")?curve.getAsJsonArray("nodes"):JsonParser.parseString("[0,1,0]").getAsJsonArray();
            for(JsonElement node:array)nodes.add(ParticleExpression.decode(node));
            decoded.put(entry.getKey(),new Curve(entry.getKey(),text(curve,"type","linear").equals("catmull_rom"),
                    ParticleExpression.decode(curve.get("input")),ParticleExpression.decode(curve.get("horizontal_range")),nodes));
        }
        curves=List.copyOf(decoded.values()); unsupported=List.copyOf(diagnostics);
    }
    public static ParticleScheme decode(Reader reader) { return decode(JsonParser.parseReader(reader).getAsJsonObject()); }
    public static ParticleScheme decode(JsonObject root) { return new ParticleScheme(root); }
    public String identifier() { return identifier; }
    public String bone() { return bone; }
    public Material material() { return material; }
    public String texture() { return texture; }
    public String texture(boolean modern) {
        if(modern&&modernTexture!=null&&!texture.equals("lunar:particles/textures/default_particles.webp"))return modernTexture;
        String path=texture;
        return modern?path.replace("minecraft:textures/blocks/","minecraft:textures/block/").replace("minecraft:textures/items/","minecraft:textures/item/")
                :path.replace("minecraft:textures/block/","minecraft:textures/blocks/").replace("minecraft:textures/item/","minecraft:textures/items/");
    }
    public List<Component> components() { return components; }
    public List<Curve> curves() { return curves; }
    public List<Diagnostic> unsupported() { return unsupported; }
    /** Retained in source(), skipped just as in the original component registry. */
    public List<String> ignoredComponents() { return ignoredComponents; }
    public boolean portable() { return unsupported.isEmpty(); }
    /** WORLD execution requires a native query unless collision is absent or literally disabled. */
    public boolean requiresWorldQuery() {
        Component collision=component("minecraft:particle_motion_collision");
        return collision!=null&&!literalZero(collision.raw("enabled"));
    }
    public boolean requiresShapeContext() { return component("minecraft:emitter_shape_entity_aabb")!=null; }
    public boolean requiresAngularContext() {
        Component local=component("minecraft:emitter_local_space");
        return local!=null&&local.raw("angular_velocity")!=null&&local.raw("angular_velocity").getAsFloat()!=0;
    }
    public JsonObject source() { return source.deepCopy(); }
    public Component component(String id) { return components.stream().filter(c->c.id.equals(id)).findFirst().orElse(null); }
    List<Component> phase(Set<String> ids) {
        return components.stream().filter(c->ids.contains(c.id)).sorted(Comparator.comparingInt(c->priority(c.id))).toList();
    }
    static int priority(String id) {
        if(id.startsWith("minecraft:emitter_lifetime_")||id.equals("minecraft:particle_appearance_tinting"))return -10;
        return switch(id) { case "minecraft:particle_initial_speed" -> 5; case "minecraft:particle_motion_parametric", "minecraft:emitter_rate_steady" -> 10;
            case "minecraft:particle_motion_collision" -> 50; case "minecraft:particle_kill_plane" -> 100; case "minecraft:emitter_local_space" -> 1000; default -> 0; };
    }
    private static boolean literalZero(JsonElement e) {
        if(e==null||!e.isJsonPrimitive())return false;
        try { return Double.parseDouble(e.getAsString())==0; } catch(NumberFormatException ignored) { return false; }
    }
    private static JsonObject required(JsonObject o,String key) {
        if(!o.has(key)||!o.get(key).isJsonObject())throw new IllegalArgumentException("Missing particle object: "+key); return o.getAsJsonObject(key);
    }
    private static String text(JsonObject o,String key,String fallback) { return o.has(key)?o.get(key).getAsString():fallback; }
    private static void collect(JsonElement e,String path,Map<String,ParticleExpression> result) {
        if(e.isJsonObject()) { for(var child:e.getAsJsonObject().entrySet())collect(child.getValue(),path.isEmpty()?child.getKey():path+"/"+child.getKey(),result); }
        else if(e.isJsonArray()) { int i=0; for(JsonElement child:e.getAsJsonArray())collect(child,path.isEmpty()?Integer.toString(i++):path+"/"+i++,result); }
        else if(e.isJsonPrimitive()&&!e.getAsJsonPrimitive().isBoolean()) {
            String value=e.getAsString();
            boolean literal=path.equals("direction")||path.equals("facing_camera_mode")||path.equals("texture")||path.equals("material")||path.equals("color")||value.startsWith("#");
            if(e.getAsJsonPrimitive().isNumber()||!literal)
                result.put(path,ParticleExpression.decode(e));
        }
    }
    private static final Set<String> KNOWN=Set.of("minecraft:emitter_initialization","minecraft:emitter_local_space",
            "minecraft:emitter_lifetime_looping","minecraft:emitter_lifetime_once","minecraft:emitter_lifetime_expression",
            "minecraft:emitter_rate_instant","minecraft:emitter_rate_steady","minecraft:emitter_shape_point","minecraft:emitter_shape_box",
            "minecraft:emitter_shape_disc","minecraft:emitter_shape_sphere","minecraft:emitter_shape_entity_aabb","minecraft:particle_initial_speed","minecraft:particle_initial_spin",
            "minecraft:particle_lifetime_expression","minecraft:particle_motion_dynamic","minecraft:particle_motion_parametric",
            "minecraft:particle_appearance_billboard","minecraft:particle_appearance_tinting","minecraft:particle_appearance_lighting",
            "minecraft:particle_kill_plane","minecraft:particle_motion_collision","blockbuster:particle_collision_appearance",
            "blockbuster:particle_collision_tinting");
}
