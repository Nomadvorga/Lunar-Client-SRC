package dev.renderhud.cosmetics.particle;

import com.google.gson.*;
import java.nio.file.*;
import java.util.*;
import dev.renderhud.cosmetics.particle.ParticleMath.*;
import dev.renderhud.cosmetics.particle.ParticleRuntime.*;

public final class ParticleCheck {
    static int assertions;
    static void require(boolean ok,String label) { assertions++;if(!ok)throw new AssertionError(label); }
    static final class Draws implements ParticleRandom {
        final Random source;int floats,doubles,seeds;
        Draws(long seed) { source=new Random(seed); }
        public float nextFloat(){floats++;return source.nextFloat();}
        public double nextDouble(){doubles++;return source.nextDouble();}
        public double seededDouble(long seed){seeds++;return new Random(seed).nextDouble();}
    }
    static Owner owner() { return new Owner(Vec3.ZERO,Vec3.ZERO,Matrix.IDENTITY,1,Map.of(),Environment.NO_WORLD); }
    static View view(float partial) { return new View(partial,Vec3.ZERO,0,0,1,false,false,true,(p,f)->f?0xf000f0:0); }
    static ParticleScheme scheme(String components) { return ParticleScheme.decode(JsonParser.parseString("{\"particle_effect\":{\"description\":{\"basic_render_parameters\":{}},\"components\":"+components+"}}").getAsJsonObject()); }
    public static void main(String[] args)throws Exception {
        Path root=Path.of(args[0]),resources=root.resolve("fabric-mod/src/main/resources");
        JsonObject manifest=JsonParser.parseString(Files.readString(resources.resolve("assets/renderhud/cosmetics/catalog.json"))).getAsJsonObject();
        JsonArray report=new JsonArray();int decoded=0,unconditional=0,quads=0,worldQuads=0,worldQueries=0;
        for(JsonElement asset:manifest.getAsJsonArray("assets")) {
            JsonObject a=asset.getAsJsonObject();if(!a.get("kind").getAsString().equals("particle-scheme"))continue;
            ParticleScheme s;try(var reader=Files.newBufferedReader(resources.resolve(a.get("resourcePath").getAsString()))) { s=ParticleScheme.decode(reader); }
            decoded++;if(s.portable()&&!s.requiresWorldQuery())unconditional++;
            require(!s.requiresShapeContext()&&!s.requiresAngularContext(),"imported scheme needs no shape/angular context "+s.identifier());
            if(!s.requiresWorldQuery())new ParticleRuntime(s,new Draws(93),new Owner(Vec3.ZERO,Vec3.ZERO,Matrix.IDENTITY,1,Map.of(),Environment.WORLD)).tick();
            Draws draws=new Draws(93);ParticleRuntime runtime=new ParticleRuntime(s,draws,owner());
            require(draws.floats==8,"emitter scheme setup draws");
            ParticleRuntime duplicate=new ParticleRuntime(s,new Draws(93),owner());
            int vertices=0;
            for(int tick=0;tick<65;tick++) {
                runtime.tick();duplicate.tick();runtime.postPhase(.25f);duplicate.postPhase(.25f);
                Frame frame=runtime.frame(view(.5f));Frame other=duplicate.frame(view(.5f));
                require(frame.equals(other),"determinism "+s.identifier());
                require(runtime.states().equals(duplicate.states()),"states "+s.identifier());
                for(Quad q:frame.quads()) { require(q.vertices().size()==4,"quad size");require(Double.isFinite(q.worldCenter().x())&&Double.isFinite(q.worldCenter().y())&&Double.isFinite(q.worldCenter().z()),"finite position "+s.identifier());vertices+=4; }
                runtime.postPhase(.5f);duplicate.postPhase(.5f);
            }
            Frame retained=runtime.frame(view(0));List<State> state=runtime.states();runtime.reset(true);
            require(runtime.finished()&&retained.quads().size()==state.size(),"detached snapshots");
            OriginalParticleOracleCheck.Query world=new OriginalParticleOracleCheck.Query(),otherWorld=new OriginalParticleOracleCheck.Query();
            ParticleRuntime withWorld=new ParticleRuntime(s,new Draws(93),OriginalParticleOracleCheck.worldOwner(world)),worldDuplicate=new ParticleRuntime(s,new Draws(93),OriginalParticleOracleCheck.worldOwner(otherWorld));
            int worldVertices=0;
            for(int tick=0;tick<65;tick++) {
                withWorld.tick();worldDuplicate.tick();withWorld.postPhase(.25f);worldDuplicate.postPhase(.25f);
                Frame frame=withWorld.frame(view(.5f)),other=worldDuplicate.frame(view(.5f));
                require(frame.equals(other),"world frame determinism "+s.identifier());require(withWorld.states().equals(worldDuplicate.states()),"world state determinism "+s.identifier());
                for(Quad q:frame.quads()) { require(q.vertices().size()==4&&Double.isFinite(q.worldCenter().x())&&Double.isFinite(q.worldCenter().y())&&Double.isFinite(q.worldCenter().z()),"world finite quad");worldVertices+=4; }
                withWorld.postPhase(.5f);worldDuplicate.postPhase(.5f);world.calls.clear();otherWorld.calls.clear();
            }
            worldQuads+=worldVertices/4;worldQueries+=world.boxCalls;
            JsonObject row=new JsonObject();row.addProperty("asset",a.get("id").getAsString());row.addProperty("identifier",s.identifier());row.addProperty("portableWithWorld",s.portable());row.addProperty("requiresWorldQuery",s.requiresWorldQuery());row.addProperty("portableWithNoWorld",true);row.addProperty("sampledVertices",vertices);
            row.addProperty("worldSampledVertices",worldVertices);row.addProperty("worldCollisionBoxQueries",world.boxCalls);
            JsonArray problems=new JsonArray();for(var d:s.unsupported())problems.add(d.path()+": "+d.reason());row.add("limitations",problems);
            JsonArray ignored=new JsonArray();for(String name:s.ignoredComponents())ignored.add(name);row.add("ignoredAsInOriginalRegistry",ignored);
            report.add(row);quads+=vertices/4;
        }
        require(decoded==79,"all 79 decoded");require(unconditional==64,"64 without native queries");require(worldQueries>0,"active world queries exercised");
        for(int id:new int[]{5596,5594}) {
            JsonObject cosmetic=null;for(var e:manifest.getAsJsonArray("cosmetics"))if(e.getAsJsonObject().get("id").getAsInt()==id)cosmetic=e.getAsJsonObject();
            require(cosmetic!=null,"actual cosmetic "+id);
            Set<String> assets=new HashSet<>();for(var e:cosmetic.getAsJsonObject("availability").getAsJsonArray("assets"))assets.add(e.getAsString());
            for(var e:manifest.getAsJsonArray("assets")) { JsonObject a=e.getAsJsonObject();if(!assets.contains(a.get("id").getAsString()))continue;String file=a.get("resourcePath").getAsString();if(file.endsWith(".json"))require(!hasParticleReference(JsonParser.parseString(Files.readString(resources.resolve(file)))),"no particle attachment "+id+" "+file); }
        }
        ParticleRuntime speed=new ParticleRuntime(scheme("{\"minecraft:particle_initial_speed\":[2,3,9],\"minecraft:particle_lifetime_expression\":{\"max_lifetime\":1}}"),new Draws(1),owner());speed.emit();
        require(speed.states().get(0).velocity().equals(new Vec3(2,3,3)),"original x/y/y initial speed");speed.tick();require(speed.states().get(0).ageTicks()==1,"fixed tick");
        Map<String,Double> vars=new LinkedHashMap<>();var context=new ParticleExpression.Context(vars,new Draws(3));
        require(ParticleExpression.compile("variable.a=2; return variable.a*3; variable.a+7").evaluate(context)==9,"statements continue after return");
        require(ParticleExpression.compile("2+3>4").evaluate(context)==2,"original comparison priority");
        require(ParticleExpression.compile("4/0").evaluate(context)==4,"zero division");
        ParticleScheme collision=scheme("{\"minecraft:particle_motion_collision\":{}}");boolean rejected=false;
        try { new ParticleRuntime(collision,new Draws(0),new Owner(Vec3.ZERO,Vec3.ZERO,Matrix.IDENTITY,1,Map.of(),Environment.WORLD)); }catch(UnsupportedOperationException expected) { rejected=true; }
        require(rejected,"world collision explicit failure");
        ParticleRuntime noWorld=new ParticleRuntime(scheme("{\"minecraft:particle_lifetime_expression\":{\"max_lifetime\":1},\"minecraft:particle_motion_collision\":{\"enabled\":\"variable.probe=9; return 1\"}}"),new Draws(0),owner());noWorld.emit();noWorld.tick();require(noWorld.variables().get("variable.probe")==0,"NO_WORLD returns before enabled assignment");
        boolean transitionRejected=false;try { noWorld.owner(new Owner(Vec3.ZERO,Vec3.ZERO,Matrix.IDENTITY,1,Map.of(),Environment.WORLD)); }catch(UnsupportedOperationException expected) { transitionRejected=true; }require(transitionRejected,"WORLD transition requires query");
        boolean finiteRejected=false;try { new Aabb(0,0,0,Double.POSITIVE_INFINITY,1,1); }catch(IllegalArgumentException expected) { finiteRejected=true; }require(finiteRejected,"nonfinite query bounds explicit rejection");
        require(WorldQuery.BlockPos.floor(new Vec3(-.001,-16.001,-32)).equals(new WorldQuery.BlockPos(-1,-17,-32)),"negative destination floors");
        boolean booleanRejected=false;try { scheme("{\"minecraft:particle_motion_collision\":{\"enabled\":false}}"); }catch(IllegalArgumentException expected) { booleanRejected=true; }require(booleanRejected,"original numeric enabled rejects JSON boolean");
        ParticleRuntime arithmetic=new ParticleRuntime(scheme("{\"minecraft:particle_lifetime_expression\":{\"max_lifetime\":\"1 + 2\"}}"),new Draws(2),owner());arithmetic.emit();require(arithmetic.states().get(0).lifetimeTicks()==60,"bare arithmetic string decoding");
        sourceContextChecks();
        require(scheme("{\"future:unknown\":{\"value\":\"ignored invalid syntax {}\"}}").ignoredComponents().equals(List.of("future:unknown")),"original unknown component skip");
        JsonObject output=new JsonObject();output.addProperty("decoded",decoded);output.addProperty("portableWithWorld",decoded);output.addProperty("worldWithoutQuery",unconditional);output.addProperty("portableWithNoWorld",decoded);output.addProperty("sampledQuads",quads);output.addProperty("worldSampledQuads",worldQuads);output.addProperty("worldCollisionBoxQueries",worldQueries);output.addProperty("assertions",assertions);output.add("schemes",report);
        Path out=root.resolve("fabric-mod/build/particle-check/result.json");Files.createDirectories(out.getParent());Files.writeString(out,new GsonBuilder().setPrettyPrinting().create().toJson(output));
        System.out.println("Particle checks: "+assertions+" assertions; "+decoded+" decoded; 79 WORLD with queries; "+unconditional+" without queries; "+quads+" NO_WORLD quads; "+worldQuads+" WORLD quads; "+out);
    }
    static void sourceContextChecks() {
        Owner legacy=owner(),withQuery=new Owner(Vec3.ZERO,Vec3.ZERO,Matrix.IDENTITY,1,Map.of(),Environment.NO_WORLD,null);
        require(legacy.shapeContext()==null&&legacy.angularContext()==null&&legacy.equals(withQuery),"six/seven argument owner compatibility");
        ParticleScheme entity=scheme("{\"minecraft:emitter_shape_entity_aabb\":{\"offset\":[1.123,-0.731,2.321],\"surface_only\":true},\"minecraft:particle_lifetime_expression\":{\"max_lifetime\":1}}");
        require(entity.portable()&&entity.requiresShapeContext()&&!entity.requiresAngularContext(),"entity shape requires explicit scalar context");
        Draws missing=new Draws(71);boolean rejected=false;
        try { new ParticleRuntime(entity,missing,legacy); }catch(UnsupportedOperationException expected) { rejected=true; }
        require(rejected&&missing.floats==0&&missing.doubles==0,"missing shape rejected before RNG draws");
        Owner absent=new Owner(Vec3.ZERO,Vec3.ZERO,Matrix.IDENTITY,1,Map.of(),Environment.NO_WORLD,null,ShapeContext.NO_ENTITY,null);
        Draws draws=new Draws(71);ParticleRuntime runtime=new ParticleRuntime(entity,draws,absent);runtime.emit();
        Vec3 offset=new Vec3(1.123f,-0.731f,2.321f);
        require(runtime.states().get(0).position().equals(offset)&&runtime.states().get(0).previousPosition().equals(offset),"null entity uses zero width/eye height with float offsets");
        require(draws.floats==18&&draws.doubles==1,"zero dimensions retain original three shape floats and surface double");
        List<State> before=runtime.states();rejected=false;
        try { runtime.owner(legacy); }catch(UnsupportedOperationException expected) { rejected=true; }
        require(rejected&&runtime.states().equals(before)&&draws.floats==18&&draws.doubles==1,"missing shape transition preserves states and RNG");
        runtime.emit();require(runtime.states().get(1).position().equals(offset),"rejected transition retains valid shape context");
        ParticleScheme angular=scheme("{\"minecraft:emitter_local_space\":{\"angular_velocity\":-1.73},\"minecraft:particle_lifetime_expression\":{\"max_lifetime\":1}}");
        require(angular.portable()&&angular.requiresAngularContext()&&!angular.requiresShapeContext(),"nonzero angular inheritance requires previous rotation and offset");
        rejected=false;try { new ParticleRuntime(angular,new Draws(71),legacy); }catch(UnsupportedOperationException expected) { rejected=true; }
        require(rejected,"missing angular context rejected");
        Owner rotation=new Owner(Vec3.ZERO,Vec3.ZERO,Matrix.IDENTITY,1,Map.of(),Environment.NO_WORLD,null,null,new AngularContext(Matrix.IDENTITY,Vec3.ZERO));
        ParticleRuntime inherited=new ParticleRuntime(angular,new Draws(71),rotation);inherited.emit();inherited.tick();
        require(inherited.states().get(0).ageTicks()==1,"explicit angular context runs");
        rejected=false;try { inherited.owner(legacy); }catch(UnsupportedOperationException expected) { rejected=true; }
        require(rejected,"missing angular transition rejected");
        ParticleScheme zero=scheme("{\"minecraft:emitter_local_space\":{\"angular_velocity\":0}}");
        require(!zero.requiresAngularContext(),"literal zero angular inheritance needs no context");new ParticleRuntime(zero,new Draws(71),legacy).tick();
    }
    static boolean hasParticleReference(JsonElement value) {
        if(value.isJsonObject())for(var e:value.getAsJsonObject().entrySet()) {
            if(Set.of("particle_effects","particle_effect","particle_emitters","emitters").contains(e.getKey())||hasParticleReference(e.getValue()))return true;
        }
        else if(value.isJsonArray()) { for(var e:value.getAsJsonArray())if(hasParticleReference(e))return true; }
        else if(value.isJsonPrimitive()&&value.getAsJsonPrimitive().isString()) { String s=value.getAsString();return s.contains(".particle.json")||s.contains("particles/schemes/"); }
        return false;
    }
}
