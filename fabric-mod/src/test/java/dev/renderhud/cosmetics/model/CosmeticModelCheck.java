package dev.renderhud.cosmetics.model;

import dev.renderhud.cosmetics.model.CosmeticModel.*;
import java.util.List;

/** Standalone pure checks. Fixtures below are synthetic format examples, never catalog cosmetics. */
public final class CosmeticModelCheck {
    private static int assertions;
    private CosmeticModelCheck() {}
    public static void main(String[] args) {
        geometry(); transforms(); animation(); obj();
        System.out.println("CosmeticModelCheck passed: " + assertions + " assertions (synthetic fixtures; no game or real asset validation)");
    }
    private static String geometry(String bones) {
        return "{\"minecraft:geometry\":[{\"description\":{\"identifier\":\"synthetic.test\",\"texture_width\":64,\"texture_height\":32},\"bones\":"+bones+"}]}";
    }
    private static void geometry() {
        CosmeticModel model = GeckoModelDecoder.decode(geometry("""
                [{"name":"child","parent":"root","pivot":[2,4,6],"rotation":[90,45,30],
                  "cubes":[{"origin":[0,0,0],"size":[16,8,4],"uv":[0,0]}]},
                 {"name":"root","inflate":2,"mirror":true}]
                """));
        check(model.roots().size()==1 && model.roots().get(0).name().equals("root"), "root resolution");
        check(model.roots().get(0).children().get(0)==model.bones().get("child"), "shared immutable hierarchy");
        check(model.bones().keySet().stream().toList().equals(List.of("child","root")), "input bone order");
        Bone child = model.bones().get("child");
        vector(child.pivotPixels(),-2,4,6);
        vector(child.rotationRadians(),-Math.PI/2,-Math.PI/4,Math.PI/6);
        Cube cube = child.cubes().get(0);
        close(cube.inflateBlocks(),0); // Parent bone inflate does not leak into child bones.
        check(cube.quads().size()==6,"six box faces");
        Quad west = cube.quads().get(0);
        check(west.face()==Face.WEST,"original face order");
        vector(west.vertices().get(0).position(),-1,.5,.25);
        vector(west.vertices().get(2).position(),-1,0,0);
        close(west.vertices().get(0).u(),24.0/64);
        close(west.vertices().get(0).v(),4.0/32);
        close(west.vertices().get(2).u(),20.0/64);
        close(west.vertices().get(2).v(),12.0/32);
        Quad down=cube.quads().get(5);
        close(down.vertices().get(0).v(),4.0/32);
        close(down.vertices().get(2).v(),0);
        CosmeticModel mirrored=GeckoModelDecoder.decode(geometry("""
                [{"name":"root","inflate":2,"mirror":true,"cubes":[
                 {"size":[16,8,4],"uv":[0,0]},
                 {"size":[16,8,4],"uv":[0,0],"mirror":true,"inflate":1}]}]
                """));
        Cube inherited=mirrored.roots().get(0).cubes().get(0), explicit=mirrored.roots().get(0).cubes().get(1);
        close(inherited.inflateBlocks(),.125);
        close(explicit.inflateBlocks(),.0625);
        vector(inherited.quads().get(0).vertices().get(0).position(),.125,.625,-.125);
        vector(inherited.quads().get(0).normal(),-1,0,0);
        vector(explicit.quads().get(0).normal(),1,0,0);
        close(inherited.quads().get(0).vertices().get(0).u(),24.0/64);
        close(explicit.quads().get(0).vertices().get(0).u(),20.0/64);
        CosmeticModel perFace=GeckoModelDecoder.decode(geometry("""
                [{"name":"root","poly_mesh":{},"cubes":[{"size":[1.9,2.8,3.7],
                 "uv":{"north":{"uv":[8,4],"uv_size":[-4,8]}}}]}]
                """));
        Quad north=perFace.roots().get(0).cubes().get(0).quads().get(0);
        check(north.face()==Face.NORTH && perFace.roots().get(0).cubes().get(0).quads().size()==1,"absent face omitted");
        close(north.vertices().get(0).u(),4.0/64);
        close(north.vertices().get(2).v(),12.0/32);
        check(!perFace.unsupportedFeatures().isEmpty(),"poly_mesh boundary");
        CosmeticModel fractional=GeckoModelDecoder.decode(geometry("""
                [{"name":"root","cubes":[{"size":[1.9,2.8,3.7],"uv":[0,0]}]}]
                """));
        close(fractional.roots().get(0).cubes().get(0).quads().get(0).vertices().get(0).u(),7.0/64);
        CosmeticModel signed=GeckoModelDecoder.decode(geometry("""
                [{"name":"root","cubes":[{"origin":[-4,20,2],"size":[-4,-8,-4],"uv":[0,0]}]}]
                """));
        vector(signed.roots().get(0).cubes().get(0).quads().get(0).vertices().get(0).position(),.5,.75,-.125);
        CosmeticModel rotatedUv=GeckoModelDecoder.decode(geometry("""
                [{"name":"root","cubes":[{"uv":{"north":{"uv":[0,0],"uv_size":[1,1],"uv_rotation":90}}}]}]
                """));
        check(rotatedUv.unsupportedFeatures().stream().anyMatch(s->s.contains("uv_rotation=90")),"ignored source UV rotation is explicit");
        expect(IllegalArgumentException.class,()->GeckoModelDecoder.decode(geometry("[{\"name\":\"a\",\"parent\":\"b\"},{\"name\":\"b\",\"parent\":\"a\"}]")));
        expect(IllegalArgumentException.class,()->GeckoModelDecoder.decode(geometry("[{\"name\":\"a\",\"parent\":\"missing\"}]")));
        expect(IllegalArgumentException.class,()->GeckoModelDecoder.decode(geometry("[{\"name\":\"a\"},{\"name\":\"a\"}]")));
        expect(UnsupportedOperationException.class,()->model.roots().clear());
    }
    private static void transforms() {
        Bone bone=new Bone("b",null,new Vec3(16,0,0),new Vec3(0,0,Math.PI/2),null,null,null,false,List.of(),List.of());
        vector(ModelTransform.bone(bone).position(new Vec3(2,0,0)),1,1,0);
        ModelTransform pose=ModelTransform.bone(bone,new Vec3(16,32,48),new Vec3(0,0,Math.PI/2),new Vec3(2,3,4));
        vector(pose.position(new Vec3(2,0,0)),0,4,3);
        vector(ModelTransform.identity().translate(1,0,0).multiply(ModelTransform.identity().translate(0,2,0)).position(Vec3.ZERO),1,2,0);
        vector(ModelTransform.boneNormal(Vec3.ZERO,new Vec3(-2,3,4)).direction(new Vec3(1,1,1)),-1,1,1);
        double[] snapshot=pose.columnMajor(); snapshot[0]=999;
        vector(pose.position(new Vec3(2,0,0)),0,4,3);
        expect(IllegalArgumentException.class,()->ModelTransform.of(new double[16]));
    }
    private static void animation() {
        var clip=GeckoAnimationDecoder.decode("""
                {"animations":{"synthetic":{"loop":true,"bones":{"root":{
                 "position":{"0":[0,0,0],"1":[20,40,60]},
                 "rotation":{"0":[0,0,0],"1":[90,0,180]},"scale":2}},
                 "sound_effects":{"0.5":{"effect":"synthetic"}}}}}
                """).get("synthetic");
        close(clip.lengthTicks(),20); check(clip.loop(),"loop flag");
        vector(clip.bones().get("root").position().sample(10).orElseThrow(),10,20,30);
        vector(clip.bones().get("root").rotation().sample(10).orElseThrow(),-Math.PI/4,0,Math.PI/2);
        vector(clip.bones().get("root").scale().sample(10).orElseThrow(),2,2,2);
        close(clip.events().get(0).tick(),10);
        var expression=GeckoAnimationDecoder.decode("""
                {"animations":{"test":{"bones":{"b":{"position":["query.life_time",0,0]}}}}}
                """).get("test");
        close(expression.lengthTicks(),Double.MAX_VALUE);
        check(!expression.unsupportedFeatures().isEmpty(),"Molang is reported");
        expect(UnsupportedOperationException.class,()->expression.bones().get("b").position().sample(0));
        var unordered=GeckoAnimationDecoder.decode("""
                {"animations":{"test":{"bones":{"b":{"position":{"1":[1,0,0],"0":[0,0,0]}}}}}}
                """).get("test").bones().get("b").position();
        close(unordered.keyframes().get(0).tick(),20); close(unordered.keyframes().get(1).durationTicks(),-20);
        expect(UnsupportedOperationException.class,()->unordered.sample(10));
        var easing=GeckoAnimationDecoder.decode("""
                {"animations":{"test":{"bones":{"b":{"position":{"0":[0,0,0],"1":{"vector":[10,0,0],"easing":"easeInSine"}}}}}}}
                """).get("test").bones().get("b").position();
        expect(UnsupportedOperationException.class,()->easing.sample(10));
        check(new GeckoAnimationDecoder.Track(List.of()).sample(0).isEmpty(),"absent channel remains absent");
        var shorthand=GeckoAnimationDecoder.decode("""
                {"animations":{"test":{"bones":{"b":{"position":{"vector":[1,2,3]}}}}}}
                """).get("test").bones().get("b").position();
        vector(shorthand.sample(0).orElseThrow(),1,2,3);
        var spline=GeckoAnimationDecoder.decode("""
                {"animations":{"test":{"bones":{"b":{"position":{"0":[0,0,0],"1":{"pre":{"vector":[1,2,3]},"post":{"vector":[1,2,3]},"lerp_mode":"catmullrom"}}}}}}}
                """).get("test");
        close(spline.lengthTicks(),20);
        check(spline.bones().get("b").position().keyframes().get(1).unsupportedJson().contains("catmullrom"),"spline source payload preserved");
        expect(UnsupportedOperationException.class,()->spline.bones().get("b").position().sample(0));
    }
    private static void obj() {
        var mesh=LegacyObjDecoder.decode("""
                # Synthetic parser fixture
                o object
                g group
                usemtl material
                v 0 0 0
                v 1 0 0
                v 0 1 0
                vt 0.25 0.75
                vn 0 0 1
                f -3/1/1 -2/1/1 -1/1/1
                f 1 2 3
                """);
        check(mesh.polygons().size()==2,"two OBJ triangles");
        var face=mesh.polygons().get(0);
        check(face.object().equals("object") && face.group().equals("group") && face.material().equals("material"),"OBJ labels");
        vector(face.vertices().get(1).position(),1,0,0);
        vector(face.vertices().get(2).normal(),0,0,1);
        close(face.vertices().get(0).uv().v(),.75);
        check(mesh.polygons().get(1).vertices().get(0).uv()==null,"missing UV retained");
        check(mesh.polygons().get(1).vertices().get(0).normal()==null,"missing normal retained");
        expect(IllegalArgumentException.class,()->LegacyObjDecoder.decode("v 0 0 0\nf 0 1 1"));
        expect(IllegalArgumentException.class,()->LegacyObjDecoder.decode("v NaN 0 0"));
        check(!LegacyObjDecoder.decode("curv 0 1 1 2").unsupportedFeatures().isEmpty(),"unsupported OBJ directive reported");
        var original=LegacyObjDecoder.decodeOriginal("v 0 0 0\nv 1 0 0\nv 0 1 0\nv 1 1 0\nvt .25 .75\nf 1/1 2/1 3/1 4/1");
        check(original.polygons().get(0).vertices().size()==3,"original first-three face behavior");
        close(original.polygons().get(0).vertices().get(0).uv().v(),.25);
        expect(UnsupportedOperationException.class,()->LegacyObjDecoder.decodeOriginal("arm_name armature"));
    }
    private static void vector(Vec3 actual,double x,double y,double z) { close(actual.x(),x);close(actual.y(),y);close(actual.z(),z); }
    private static void close(double actual,double expected) {
        check(Math.abs(actual-expected)<=1e-7*Math.max(1,Math.abs(expected)),"Expected "+expected+", got "+actual);
    }
    private static void check(boolean condition,String description) {
        assertions++; if(!condition)throw new AssertionError(description);
    }
    private static void expect(Class<? extends Throwable> expected,Runnable action) {
        assertions++;
        try { action.run(); } catch(Throwable ex) {
            if(expected.isInstance(ex))return;
            throw new AssertionError("Expected "+expected.getSimpleName()+", got "+ex,ex);
        }
        throw new AssertionError("Expected "+expected.getSimpleName());
    }
}
