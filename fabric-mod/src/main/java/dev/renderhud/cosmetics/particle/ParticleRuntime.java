package dev.renderhud.cosmetics.particle;

import com.google.gson.JsonElement;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import dev.renderhud.cosmetics.particle.ParticleMath.Matrix;
import dev.renderhud.cosmetics.particle.ParticleMath.Vec3;
import dev.renderhud.cosmetics.particle.ParticleScheme.Component;

/** Caller-owned 20 Hz runtime. Tick, render and post-tick phases are deliberately separate. */
public final class ParticleRuntime {
    /** NO_WORLD is the original collision callback's null-world early return, never an empty fake world. */
    public enum Environment { NO_WORLD, WORLD }
    /** Exact bridge$getWidth / bridge$getEyeHeight values; the original shape never reads box corners. */
    public record ShapeContext(float entityWidth,float entityEyeHeight) {
        /** Explicit original null-entity branch. Missing caller context is distinct from this choice. */
        public static final ShapeContext NO_ENTITY=new ShapeContext(0,0);
    }
    /** Original previous emitter matrix and ROIIIOOCRRRORCCRRCRIOOIOCOOCHR vector. */
    public record AngularContext(Matrix previousRotation,Vec3 rotationOffset) {
        public AngularContext { Objects.requireNonNull(previousRotation);Objects.requireNonNull(rotationOffset); }
    }
    public record Owner(Vec3 position, Vec3 previousPosition, Matrix rotation, float emitterScale,
                        Map<String,Double> variables, Environment environment, WorldQuery worldQuery,
                        ShapeContext shapeContext,AngularContext angularContext) {
        public Owner(Vec3 position,Vec3 previousPosition,Matrix rotation,float emitterScale,
                     Map<String,Double> variables,Environment environment) {
            this(position,previousPosition,rotation,emitterScale,variables,environment,null,null,null);
        }
        public Owner(Vec3 position,Vec3 previousPosition,Matrix rotation,float emitterScale,
                     Map<String,Double> variables,Environment environment,WorldQuery worldQuery) {
            this(position,previousPosition,rotation,emitterScale,variables,environment,worldQuery,null,null);
        }
        public Owner { Objects.requireNonNull(position); Objects.requireNonNull(previousPosition); Objects.requireNonNull(rotation);
            variables=Map.copyOf(variables); Objects.requireNonNull(environment); }
    }
    /** Angles are the original emitter's 180-playerViewY and 180-playerViewX, in degrees. */
    public record View(float partialTick, Vec3 camera, float cameraY, float cameraX, float entityScale,
                       boolean engineOrientation, boolean sortBackToFront, boolean modernTextures, Light light) {
        public View { Objects.requireNonNull(camera); Objects.requireNonNull(light); }
    }
    @FunctionalInterface public interface Light { int packed(Vec3 worldPosition, boolean fullBright); }
    public record Color(float red,float green,float blue,float alpha) { }
    public record Vertex(Vec3 corner,float u,float v) { }
    /** Corners precede the original Y/X/Z billboard matrix. Native code applies this matrix, entity scale,
     * then translation (worldCenter-camera) using float arithmetic, exactly as the original Matrix4f path. */
    public record Quad(long particleId,Vec3 worldCenter,boolean rotateY,boolean rotateX,float cameraY,float cameraX,float rotation,
                       float entityScale,List<Vertex> vertices,Color color,int packedLight) {
        public Quad { vertices=List.copyOf(vertices); }
    }
    public record Frame(String texture,ParticleScheme.Material material,List<Quad> quads) {
        public Frame { quads=List.copyOf(quads); }
    }
    public record State(long id,int ageTicks,int lifetimeTicks,Vec3 previousPosition,Vec3 position,
                        Vec3 velocity,Vec3 acceleration,float rotation,boolean manual) { }
    static final class Particle {
        long id;
        final float[] random=new float[4];
        int age,lifetime;
        boolean dead,localPosition,localRotation,scale,scaleBillboard,direction,localAcceleration,gravity,manual,captured;
        float bounceX=1,bounceY=1,bounceZ=1,collisionDrag;
        float linearVelocity,angularVelocity,vx,vy,vz,ax,ay,az,drag,rotation,previousRotation,initialRotation,spin,spinAcceleration,spinDrag;
        Vec3 position=Vec3.ZERO,previous=Vec3.ZERO,origin=Vec3.ZERO;
        Matrix matrix=Matrix.IDENTITY;
        Color color=new Color(1,1,1,1);
    }
    private static final String M="minecraft:";
    private static final Set<String> EMITTER_UPDATE=Set.of(M+"emitter_initialization",M+"emitter_lifetime_looping",M+"emitter_lifetime_once",M+"emitter_lifetime_expression",M+"emitter_rate_instant");
    private static final Set<String> PARTICLE_INIT=Set.of(M+"emitter_shape_point",M+"emitter_shape_box",M+"emitter_shape_disc",M+"emitter_shape_sphere",M+"emitter_shape_entity_aabb",M+"particle_lifetime_expression",M+"particle_initial_speed",M+"particle_initial_spin",M+"particle_motion_parametric",M+"emitter_local_space");
    private static final Set<String> PARTICLE_UPDATE=Set.of(M+"particle_lifetime_expression",M+"particle_motion_dynamic",M+"particle_motion_parametric",M+"particle_motion_collision",M+"particle_kill_plane");
    private final ParticleScheme scheme;
    private final ParticleRandom random;
    private final Map<String,Double> variables=new LinkedHashMap<>();
    private final ParticleExpression.Context context;
    private final List<Particle> particles=new ArrayList<>();
    private final List<Component> emitterUpdate,particleInit,particleUpdate;
    private final Set<String> referenced;
    private final float[] emitterRandom=new float[4];
    private Owner owner;
    private int age,lifetime;
    private long serial;
    private double spawned;
    private boolean playing=true,running=true,fullBright=true;

    public ParticleRuntime(ParticleScheme scheme,ParticleRandom random,Owner owner) {
        this.scheme=Objects.requireNonNull(scheme); this.random=Objects.requireNonNull(random); this.owner=Objects.requireNonNull(owner);
        verify(owner);
        context=new ParticleExpression.Context(variables,random);
        java.util.LinkedHashSet<String> names=new java.util.LinkedHashSet<>();
        for(Component c:scheme.components())for(ParticleExpression e:c.expressions().values())names.addAll(e.variables());
        for(var c:scheme.curves()) { names.addAll(c.input().variables()); names.addAll(c.range().variables()); for(var n:c.nodes())names.addAll(n.variables()); }
        referenced=Set.copyOf(names); for(String name:names)variables.put(name,0d);
        emitterUpdate=scheme.phase(EMITTER_UPDATE); particleInit=scheme.phase(PARTICLE_INIT); particleUpdate=scheme.phase(PARTICLE_UPDATE);
        drawEmitter(); stop(); start(); // Four field initializer draws, then the scheme setter's four stop draws.
        emitterVariables(0);
        for(Component c:scheme.components()) {
            if(c.id().equals(M+"emitter_initialization")) { eval(c,"creation_expression",0); overrides(); }
            if(c.id().equals(M+"particle_appearance_lighting"))fullBright=false;
        }
    }
    private void verify(Owner value) {
        Objects.requireNonNull(value);
        if(scheme.requiresShapeContext()&&value.shapeContext()==null)
            throw new UnsupportedOperationException(scheme.identifier()+": entity-AABB spawning requires explicit ShapeContext");
        if(scheme.requiresAngularContext()&&value.angularContext()==null)
            throw new UnsupportedOperationException(scheme.identifier()+": angular inheritance requires explicit AngularContext");
        if(value.environment()==Environment.WORLD&&scheme.requiresWorldQuery()) {
            if(value.worldQuery()==null)throw new UnsupportedOperationException(scheme.identifier()+": active WORLD collision requires WorldQuery");
            Objects.requireNonNull(value.worldQuery().worldIdentity(),"WorldQuery emitter world identity");
        }
        for(var d:scheme.unsupported()) {
            throw new UnsupportedOperationException(scheme.identifier()+": "+d.path()+": "+d.reason());
        }
    }
    public void owner(Owner value) { verify(value); owner=Objects.requireNonNull(value); }
    public boolean playing() { return playing; }
    public boolean finished() { return !running&&particles.isEmpty(); }
    public int ageTicks() { return age; }
    public int lifetimeTicks() { return lifetime; }
    public double requestedSpawns() { return spawned; }
    public Map<String,Double> variables() { return Map.copyOf(variables); }
    public List<State> states() { return particles.stream().map(p->new State(p.id,p.age,p.lifetime,p.previous,p.position,new Vec3(p.vx,p.vy,p.vz),new Vec3(p.ax,p.ay,p.az),p.rotation,p.manual)).toList(); }
    public void retire() { running=false; }
    public void reset(boolean retire) { particles.clear(); if(retire)running=false; }
    public void start() { if(playing)return; age=0; spawned=0; playing=true; }
    public void stop() { if(!playing)return; spawned=0; playing=false; drawEmitter(); }
    private void drawEmitter() { for(int i=0;i<4;i++)emitterRandom[i]=random.nextFloat(); }
    private static double seconds(int ticks,float partial) { return (double)((float)ticks+partial)/20.0; }
    private double eval(Component c,String path,double fallback) { return c.eval(path,fallback,context); }
    private void set(String name,double value) { if(referenced.contains(name))variables.put(name,value); }
    private void curves() { for(var c:scheme.curves())if(referenced.contains(c.name()))variables.put(c.name(),c.sample(context)); }
    private void overrides() { for(var e:owner.variables().entrySet())if(referenced.contains(e.getKey()))variables.put(e.getKey(),e.getValue()); }
    private void emitterVariables(float partial) {
        set("variable.emitter_age",seconds(age,partial)); set("variable.emitter_lifetime",lifetime/20.0);
        for(int i=0;i<4;i++)set("variable.emitter_random_"+(i+1),emitterRandom[i]); curves();
    }
    private void particleVariables(Particle p,float partial) {
        set("variable.particle_age",seconds(p.age,partial)); set("variable.particle_lifetime",p.lifetime/20.0);
        for(int i=0;i<4;i++)set("variable.particle_random_"+(i+1),p.random[i]); curves();
    }
    /** Exactly one original base update. Caller determines when 50 ms have elapsed. */
    public void tick() {
        emitterVariables(0);
        for(Component c:emitterUpdate) {
            switch(c.id()) {
                case M+"emitter_initialization" -> { eval(c,"per_update_expression",0); overrides(); }
                case M+"emitter_lifetime_looping" -> {
                    double active=eval(c,"active_time",10),sleep=eval(c,"sleep_time",0),now=seconds(age,0);
                    lifetime=(int)(active*20); if(now>=active&&playing)stop(); if(now>=sleep&&!playing)start();
                }
                case M+"emitter_lifetime_once" -> { lifetime=(int)(eval(c,"active_time",10)*20); if(seconds(age,0)>=lifetime)stop(); }
                case M+"emitter_lifetime_expression" -> { if(ParticleExpression.truth(eval(c,"activation_expression",10)))start(); if(ParticleExpression.truth(eval(c,"expiration_expression",0)))stop(); }
                case M+"emitter_rate_instant" -> { if(playing&&ParticleExpression.equal(seconds(age,0),0)) { emitterVariables(0); int count=(int)eval(c,"num_particles",10); for(int i=0;i<count;i++)emit(); } }
                default -> throw new AssertionError(c.id());
            }
        }
        emitterVariables(0);
        for(Particle p:List.copyOf(particles)) {
            integrate(p); particleVariables(p,0);
            for(Component c:particleUpdate)update(c,p);
        }
        particles.removeIf(p->p.dead); age++;
    }
    /** Called after native tick and after each native render, using the exact owner partial tick. */
    public void postPhase(float partialTick) {
        Component c=scheme.component(M+"emitter_rate_steady"); if(c==null||!playing)return;
        // Rate intentionally sees the last expression context, before emitter refresh.
        double count=Math.ceil(seconds(age,partialTick)*eval(c,"spawn_rate",1)-spawned);
        if(count>0) { emitterVariables(partialTick); for(int i=0;i<count;i++)if(particles.size()<eval(c,"max_particles",50))emit(); spawned+=count; }
    }
    public void emit() {
        if(!running)return;
        Particle p=new Particle(); p.id=serial++;
        for(int i=0;i<4;i++)p.random[i]=random.nextFloat();
        float[] direction=ParticleMath.normalize(random.nextFloat()-.5f,random.nextFloat()-.5f,random.nextFloat()-.5f);
        p.vx=direction[0];p.vy=direction[1];p.vz=direction[2]; particleVariables(p,0);
        for(Component c:particleInit)initialize(c,p);
        if(p.localPosition&&!p.localRotation)p.position=p.matrix.transform(p.position);
        if(!p.localPosition||!p.localRotation) { p.position=p.position.add(owner.position());p.origin=p.origin.add(owner.position()); }
        p.previous=p.position; p.previousRotation=p.rotation=p.initialRotation; particles.add(p);
    }
    private Vec3 vector(Component c,String path,Vec3 fallback) { return new Vec3((float)eval(c,path+"/0",fallback.x()),(float)eval(c,path+"/1",fallback.y()),(float)eval(c,path+"/2",fallback.z())); }
    private void velocity(Particle p,Vec3 v) { p.vx=(float)v.x();p.vy=(float)v.y();p.vz=(float)v.z(); }
    private void initialize(Component c,Particle p) {
        switch(c.id()) {
            case M+"particle_lifetime_expression" -> p.lifetime=c.raw("expiration_expression")!=null?-1:(int)(eval(c,"max_lifetime",0)*20);
            case M+"particle_initial_speed" -> {
                if(c.raw("").isJsonArray()&&c.raw("").getAsJsonArray().size()>=3)velocity(p,new Vec3((float)eval(c,"0",0),(float)eval(c,"1",0),(float)eval(c,"1",0)));
                else { float speed=(float)eval(c,"",1);p.vx*=speed;p.vy*=speed;p.vz*=speed; }
            }
            case M+"particle_initial_spin" -> { p.initialRotation=(float)eval(c,"rotation",0);p.spin=(float)eval(c,"rotation_rate",0)/20f; }
            case M+"particle_motion_parametric" -> { Vec3 v=vector(c,"relative_position",Vec3.ZERO);p.manual=true;p.origin=p.position;p.position=p.origin.add(p.matrix.transform(v));p.rotation=(float)eval(c,"rotation",0); }
            case M+"emitter_local_space" -> {
                p.localPosition=c.flag("position",false);p.localRotation=c.flag("rotation",false);p.scale=c.flag("scale",true);p.scaleBillboard=c.flag("scale_billboard",true);
                p.direction=c.flag("direction",false);p.localAcceleration=c.flag("acceleration",false);p.gravity=c.flag("gravity",false);
                p.linearVelocity=c.raw("linear_velocity")==null?0:c.raw("linear_velocity").getAsFloat();
                p.angularVelocity=c.raw("angular_velocity")==null?0:c.raw("angular_velocity").getAsFloat();matrix(p);
            }
            default -> shape(c,p);
        }
    }
    private void shape(Component c,Particle p) {
        Vec3 center=vector(c,"offset",Vec3.ZERO);
        switch(c.id()) {
            case M+"emitter_shape_point" -> p.position=center;
            case M+"emitter_shape_entity_aabb" -> {
                ShapeContext shape=owner.shapeContext();float width=shape.entityWidth(),height=shape.entityEyeHeight();
                p.position=new Vec3((float)center.x()+(random.nextFloat()-.5f)*width,
                        (float)center.y()+(random.nextFloat()-.5f)*height,(float)center.z()+(random.nextFloat()-.5f)*width);
                if(c.flag("surface_only",false))switch((int)(random.nextDouble()*6*100)%6) {
                    case 0->p.position=new Vec3((float)center.x()+width/2f,p.position.y(),p.position.z());
                    case 1->p.position=new Vec3((float)center.x()-width/2f,p.position.y(),p.position.z());
                    case 2->p.position=new Vec3(p.position.x(),(float)center.y()+height/2f,p.position.z());
                    case 3->p.position=new Vec3(p.position.x(),(float)center.y()-height/2f,p.position.z());
                    case 4->p.position=new Vec3(p.position.x(),p.position.y(),(float)center.z()+width/2f);
                    case 5->p.position=new Vec3(p.position.x(),p.position.y(),(float)center.z()-width/2f);
                }
            }
            case M+"emitter_shape_box" -> {
                Vec3 half=vector(c,"half_dimensions",Vec3.ZERO);
                float x=(float)center.x()+(random.nextFloat()*2-1)*(float)half.x(),y=(float)center.y()+(random.nextFloat()*2-1)*(float)half.y(),z=(float)center.z()+(random.nextFloat()*2-1)*(float)half.z();
                if(c.flag("surface_only",false))switch((int)(random.nextDouble()*6*100)%6) { case 0->x=(float)center.x()+(float)half.x();case 1->x=(float)center.x()-(float)half.x();case 2->y=(float)center.y()+(float)half.y();case 3->y=(float)center.y()-(float)half.y();case 4->z=(float)center.z()+(float)half.z();case 5->z=(float)center.z()-(float)half.z(); }
                p.position=new Vec3(x,y,z);
            }
            case M+"emitter_shape_sphere" -> {
                float radius=(float)eval(c,"radius",0);float[] v=ParticleMath.normalize((float)random.nextDouble()*2-1,(float)random.nextDouble()*2-1,(float)random.nextDouble()*2-1);
                if(!c.flag("surface_only",false))radius=(float)(radius*random.nextDouble());
                p.position=new Vec3((float)center.x()+v[0]*radius,(float)center.y()+v[1]*radius,(float)center.z()+v[2]*radius);
            }
            case M+"emitter_shape_disc" -> {
                Vec3 normal=vector(c,"plane_normal",new Vec3(0,1,0)); float[] n=ParticleMath.normalize((float)normal.x(),(float)normal.y(),(float)normal.z());
                // Quat4f(x,y,z,1) normalizes all four components in its constructor.
                float q=(float)(1.0/Math.sqrt(n[0]*n[0]+n[1]*n[1]+n[2]*n[2]+1f));float x=n[0]*q,y=n[1]*q,z=n[2]*q,w=q;
                Matrix rotation=new Matrix(1-2*y*y-2*z*z,2*(x*y-w*z),2*(x*z+w*y),2*(x*y+w*z),1-2*x*x-2*z*z,2*(y*z-w*x),2*(x*z-w*y),2*(y*z+w*x),1-2*x*x-2*y*y);
                float[] v=ParticleMath.normalize(random.nextFloat()-.5f,0,random.nextFloat()-.5f); Vec3 rotated=rotation.transform(new Vec3(v[0],v[1],v[2]));
                float radius=(float)(eval(c,"radius",0)*(c.flag("surface_only",false)?1:random.nextDouble()));
                p.position=p.position.add(new Vec3((float)rotated.x()*radius+(float)center.x(),(float)rotated.y()*radius+(float)center.y(),(float)rotated.z()*radius+(float)center.z()));
            }
            default -> throw new AssertionError(c.id());
        }
        JsonElement direction=c.raw("direction");
        if(direction!=null&&direction.isJsonArray()) {
            Vec3 v=vector(c,"direction",Vec3.ZERO);float x=(float)v.x(),y=(float)v.y(),z=(float)v.z();
            if((float)Math.sqrt(x*x+y*y+z*z)<=0)velocity(p,Vec3.ZERO);else { float[] n=ParticleMath.normalize(x,y,z);velocity(p,new Vec3(n[0],n[1],n[2])); }
        } else if(!c.id().equals(M+"emitter_shape_point"))velocity(p,ParticleMath.direction(p.position,center,c.text("direction","outwards").equals("inwards")?-1:1));
    }
    private void matrix(Particle p) {
        if(p.localPosition) { if(p.localRotation)p.matrix=Matrix.IDENTITY;else if(!p.captured) { p.matrix=owner.rotation();p.captured=true; } }
        else if(p.localRotation)p.matrix=owner.rotation();
    }
    private void integrate(Particle p) {
        p.previousRotation=p.rotation;p.previous=p.position;matrix(p);
        if(!p.manual) {
            float f=p.spinAcceleration/20f-p.spinDrag*p.spin; p.spin+=f/20f;p.rotation=p.initialRotation+p.spin*p.age;
            if(p.age==0) {
                if(p.direction)velocity(p,owner.rotation().transform(new Vec3(p.vx,p.vy,p.vz)));
                if(p.linearVelocity!=0) { p.vx+=(float)((float)owner.position().x()-owner.previousPosition().x())*p.linearVelocity;p.vy+=(float)((float)owner.position().y()-owner.previousPosition().y())*p.linearVelocity;p.vz+=(float)((float)owner.position().z()-owner.previousPosition().z())*p.linearVelocity; }
                if(p.angularVelocity!=0)inheritAngular(p);
            }
            if(p.localAcceleration) { Vec3 a=owner.rotation().transform(new Vec3(p.ax,p.ay,p.az));p.ax=(float)a.x();p.ay=(float)a.y();p.az=(float)a.z(); }
            float drag=p.drag+p.collisionDrag;
            float dx=p.vx*-drag,dy=p.vy*-drag,dz=p.vz*-drag;
            if(p.gravity)p.ay=(float)(p.ay-9.81);
            p.ax+=dx;p.ay+=dy;p.az+=dz;p.ax*=.05f;p.ay*=.05f;p.az*=.05f;p.vx+=p.ax;p.vy+=p.ay;p.vz+=p.az;
            Vec3 v=new Vec3(p.vx*p.bounceX,p.vy*p.bounceY,p.vz*p.bounceZ);if(p.localPosition||p.localRotation)v=p.matrix.transform(v);
            p.position=p.position.add(new Vec3((float)v.x()/20f,(float)v.y()/20f,(float)v.z()/20f));
        }
        if(p.lifetime>=0&&p.age>=p.lifetime)p.dead=true;p.age++;
    }
    private void inheritAngular(Particle p) {
        AngularContext angular=owner.angularContext();
        Vec3 axis=ParticleMatrices.inheritedAxis(owner.rotation(),angular.previousRotation());
        if(axis==null)return; // Original catches only SingularMatrixException from either inversion.
        Vec3 offset=angular.rotationOffset();
        float x=(float)((double)(float)offset.x()+(p.position.x()-owner.position().x()));
        float y=(float)((double)(float)offset.y()+(p.position.y()-owner.position().y()));
        float z=(float)((double)(float)offset.z()+(p.position.z()-owner.position().z()));
        float cx=(float)axis.y()*z-(float)axis.z()*y;
        float cy=(float)axis.z()*x-(float)axis.x()*z;
        float cz=(float)axis.x()*y-(float)axis.y()*x;
        p.vx+=cx*p.angularVelocity;p.vy+=cy*p.angularVelocity;p.vz+=cz*p.angularVelocity;
    }
    private void update(Component c,Particle p) {
        switch(c.id()) {
            case M+"particle_lifetime_expression" -> { if(c.raw("expiration_expression")!=null&&eval(c,"expiration_expression",0)!=0)p.dead=true; }
            case M+"particle_motion_dynamic" -> { p.ax+=(float)eval(c,"linear_acceleration/0",0);p.ay+=(float)eval(c,"linear_acceleration/1",0);p.az+=(float)eval(c,"linear_acceleration/2",0);p.drag=(float)eval(c,"linear_drag_coefficient",0);p.spinAcceleration+=(float)eval(c,"rotation_acceleration",0)/20f;p.spinDrag=(float)eval(c,"rotation_drag_coefficient",0); }
            case M+"particle_motion_parametric" -> { p.position=p.origin.add(p.matrix.transform(vector(c,"relative_position",Vec3.ZERO)));p.rotation=(float)eval(c,"rotation",0); }
            case M+"particle_motion_collision" -> collision(c,p);
            case M+"particle_kill_plane" -> {
                if(p.dead)return;Vec3 before=p.previous,after=p.position;if(!p.localPosition) { before=before.subtract(owner.position());after=after.subtract(owner.position()); }
                float a=(float)eval(c,"0",0),b=(float)eval(c,"1",0),d=(float)eval(c,"2",0),e=(float)eval(c,"3",0);
                double x=a*before.x()+b*before.y()+d*before.z()+e,y=a*after.x()+b*after.y()+d*after.z()+e;if(x>0&&y<0||x<0&&y>0)p.dead=true;
            }
            default -> throw new AssertionError(c.id());
        }
    }
    private Vec3 worldPosition(Particle p,Vec3 position) {
        return p.localPosition&&p.localRotation?owner.rotation().transform(position).add(owner.position()):position;
    }
    /** Original priority-50 callback; identity comparison intentionally returns for the SAME world. */
    private void collision(Component c,Particle p) {
        if(owner.environment()==Environment.NO_WORLD||p.manual||ParticleExpression.equal(eval(c,"enabled",1),0))return;
        WorldQuery query=Objects.requireNonNull(owner.worldQuery(),"Active WORLD collision requires WorldQuery");
        float radius=c.raw("collision_radius")==null?.01f:c.raw("collision_radius").getAsFloat();
        Vec3 before=worldPosition(p,p.previous),after=worldPosition(p,p.position);
        double x=after.x()-before.x(),y=after.y()-before.y(),z=after.z()-before.z();
        boolean tooFar=Math.abs(x)>10||Math.abs(y)>10||Math.abs(z)>10;
        WorldQuery.BlockPos destination=WorldQuery.BlockPos.floor(after);
        if(query.worldIdentity()==query.currentWorldIdentity())return;
        if(tooFar||!query.isBlockLoaded(destination))return;
        Aabb bounds=new Aabb(before.x()-radius,before.y()-radius,before.z()-radius,
                before.x()+radius,before.y()+radius,before.z()+radius);
        double originalY=y,originalX=x,originalZ=z;
        List<Aabb> boxes=List.copyOf(Objects.requireNonNull(query.collisionBoxes(bounds.expand(x,y,z)),"Native collision list"));
        for(Aabb box:boxes)y=box.calculateYOffset(bounds,y);
        bounds=bounds.offset(0,y,0);
        for(Aabb box:boxes)x=box.calculateXOffset(bounds,x);
        bounds=bounds.offset(x,0,0);
        for(Aabb box:boxes)z=box.calculateZOffset(bounds,z);
        bounds=bounds.offset(0,0,z);
        if(originalY!=y||originalX!=x||originalZ!=z) {
            if(c.flag("expire_on_contact",false)) { p.dead=true;return; }
            if(p.localPosition) { p.localPosition=false;p.previous=before; }
            double px=bounds.minX()+radius,py=bounds.minY()+radius,pz=bounds.minZ()+radius;
            float restitution=c.raw("coefficient_of_restitution")==null?1:c.raw("coefficient_of_restitution").getAsFloat();
            if(originalY!=y) { p.bounceY*=-restitution;py+=originalY<y?(double)radius:(double)-radius; }
            if(originalX!=x) { p.bounceX*=-restitution;px+=originalX<x?(double)radius:(double)-radius; }
            if(originalZ!=z) { p.bounceZ*=-restitution;pz+=originalZ<z?(double)radius:(double)-radius; }
            p.position=new Vec3(px,py,pz);
            p.collisionDrag+=c.raw("collision_drag")==null?0:c.raw("collision_drag").getAsFloat();
        }
    }
    /** Evaluates the original render callbacks and returns an immutable native-ready batch.
     * Call postPhase(view.partialTick()) after consuming the batch to preserve original steady spawning. */
    public Frame frame(View view) {
        if(view.sortBackToFront())particles.sort(Comparator.comparingDouble((Particle p)->distance(p,view.camera())).reversed());
        Component billboard=scheme.component(M+"particle_appearance_billboard"),tint=scheme.component(M+"particle_appearance_tinting");
        List<Quad> result=new ArrayList<>();
        for(Particle p:particles) {
            emitterVariables(view.partialTick());particleVariables(p,view.partialTick());
            if(tint!=null)p.color=ParticleTint.sample(tint,"color",context);
            if(billboard!=null)result.add(quad(billboard,p,view));
        }
        return new Frame(scheme.texture(view.modernTextures()),scheme.material(),result);
    }
    private double distance(Particle p,Vec3 camera) { Vec3 v=p.position;if(p.localPosition&&p.localRotation)v=owner.rotation().transform(v).add(owner.position());v=v.subtract(camera);return v.x()*v.x()+v.y()*v.y()+v.z()*v.z(); }
    private Quad quad(Component c,Particle p,View view) {
        float w=(float)eval(c,"size/0",0)*2.25f,h=(float)eval(c,"size/1",0)*2.25f;
        String uv="uv/",flip="uv/flipbook/";boolean flipbook=c.raw("uv/flipbook")!=null;
        float u=(float)eval(c,flipbook&&c.raw(flip+"base_UV")!=null?flip+"base_UV/0":uv+"uv/0",0),v=(float)eval(c,flipbook&&c.raw(flip+"base_UV")!=null?flip+"base_UV/1":uv+"uv/1",0);
        float du=(float)eval(c,flipbook&&c.raw(flip+"size_UV")!=null?flip+"size_UV/0":uv+"uv_size/0",0),dv=(float)eval(c,flipbook&&c.raw(flip+"size_UV")!=null?flip+"size_UV/1":uv+"uv_size/1",0);
        if(flipbook) {
            int n=(int)(seconds(p.age,view.partialTick())*(float)eval(c,flip+"frames_per_second",0)),max=(int)eval(c,flip+"max_frame",0);
            if(c.flag(flip+"stretch_to_lifetime",false)) { float f=p.lifetime<=0?0:((float)p.age+view.partialTick())/p.lifetime;n=(int)(f*max); }
            if(c.flag(flip+"loop",false)&&max!=0)n%=max;if(n>max)n=max;
            u+=(float)eval(c,flip+"step_UV/0",0)*n;v+=(float)eval(c,flip+"step_UV/1",0)*n;
        }
        float u2=u+du,v2=v+dv,tw=(int)eval(c,uv+"texture_width",128),th=(int)eval(c,uv+"texture_height",128);u/=tw;u2/=tw;v/=th;v2/=th;
        Vec3 center=new Vec3(ParticleMath.lerp(p.previous.x(),p.position.x(),view.partialTick()),ParticleMath.lerp(p.previous.y(),p.position.y(),view.partialTick()),ParticleMath.lerp(p.previous.z(),p.position.z(),view.partialTick()));
        if(p.localPosition&&p.localRotation) { if(p.scale&&owner.emitterScale()!=1)center=center.scale(owner.emitterScale());center=owner.rotation().transform(center).add(owner.position()); }
        else if(p.scale&&owner.emitterScale()!=1)center=center.subtract(owner.position()).scale(owner.emitterScale()).add(owner.position());
        String mode=c.text("facing_camera_mode","lookat_xyz");boolean look=mode.equals("lookat_xyz")||mode.equals("lookat_y");if(view.engineOrientation()!=look)w=-w;
        float halfW=w*.5f,halfH=h*.5f;if(p.scaleBillboard) { halfW*=owner.emitterScale();halfH*=owner.emitterScale(); }
        boolean y=look||mode.equals("rotate_xyz")||mode.equals("rotate_y"),x=mode.equals("lookat_xyz")||mode.equals("rotate_xyz");
        return new Quad(p.id,center,y,x,y?view.cameraY():0,x?view.cameraX():0,ParticleMath.lerp(p.previousRotation,p.rotation,view.partialTick()),view.entityScale(),
            List.of(new Vertex(new Vec3(halfW,-halfH,0),u,v),new Vertex(new Vec3(-halfW,-halfH,0),u2,v),new Vertex(new Vec3(-halfW,halfH,0),u2,v2),new Vertex(new Vec3(halfW,halfH,0),u,v2)),p.color,view.light().packed(center,fullBright));
    }
}
