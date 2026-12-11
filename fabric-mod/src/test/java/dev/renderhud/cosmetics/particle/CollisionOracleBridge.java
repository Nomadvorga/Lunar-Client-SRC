package dev.renderhud.cosmetics.particle;

import java.lang.reflect.Constructor;
import java.util.List;

/** Only native linkage. Axis clipping methods are supplied by original modern bridge bytecode. */
public final class CollisionOracleBridge {
    static Constructor<?> boxConstructor;
    static Constructor<?> posConstructor;
    static World current;
    static WorldQuery currentQuery;
    public static Factory HIROCRRRRIOROOOCOHRIHICHCIRRIC() { return new Factory(); }
    public static Client RIHIICICOHHCIOICIORRHROOCIRCIR() { return new Client(); }
    public static final class Client { public World bridge$getWorld() { currentQuery.currentWorldIdentity();return current; } }
    public static final class Factory {
        public Pos OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(int x,int y,int z) {
            try { return (Pos)posConstructor.newInstance(x,y,z); }catch(ReflectiveOperationException ex) { throw new AssertionError(ex); }
        }
        public Box CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(double a,double b,double c,double d,double e,double f) { return box(a,b,c,d,e,f); }
    }
    static Box box(double a,double b,double c,double d,double e,double f) {
        try { return (Box)boxConstructor.newInstance(a,b,c,d,e,f); }catch(ReflectiveOperationException ex) { throw new AssertionError(ex); }
    }
    public static class Pos {
        int x,y,z;
        public Pos(int x,int y,int z) { this.x=x;this.y=y;this.z=z; }
        public void bridge$setPos(int x,int y,int z) { this.x=x;this.y=y;this.z=z; }
        public void OCOIRIOIHHHOOIRICRIOCRORIIOROI(double x,double y,double z) { this.x=(int)Math.floor(x);this.y=(int)Math.floor(y);this.z=(int)Math.floor(z); }
    }
    public static final class World {
        final WorldQuery query;
        World(WorldQuery query) { this.query=query; }
        public boolean bridge$isBlockLoaded(Pos pos) { return query.isBlockLoaded(new WorldQuery.BlockPos(pos.x,pos.y,pos.z)); }
        public List<Box> bridge$getCollisionBoxes(Entity entity,Box swept) {
            return query.collisionBoxes(swept.bounds()).stream().map(b->box(b.minX(),b.minY(),b.minZ(),b.maxX(),b.maxY(),b.maxZ())).toList();
        }
    }
    /** Exact scalar native shape inputs; no inferred AABB dimensions. */
    public static final class Entity {
        float width,eyeHeight;
        public Entity(float width,float eyeHeight) { this.width=width;this.eyeHeight=eyeHeight; }
        public float bridge$getWidth() { return width; }
        public float bridge$getEyeHeight() { return eyeHeight; }
    }
    public abstract static class Box {
        public final double minX,minY,minZ,maxX,maxY,maxZ;
        public Box(double x,double y,double z,double a,double b,double c) {
            minX=Math.min(x,a);minY=Math.min(y,b);minZ=Math.min(z,c);maxX=Math.max(x,a);maxY=Math.max(y,b);maxZ=Math.max(z,c);
        }
        Aabb bounds() { return new Aabb(minX,minY,minZ,maxX,maxY,maxZ); }
        public double bridge$getMinX() { return minX; } public double bridge$getMinY() { return minY; } public double bridge$getMinZ() { return minZ; }
        public double bridge$getMaxX() { return maxX; } public double bridge$getMaxY() { return maxY; } public double bridge$getMaxZ() { return maxZ; }
        public Box bridge$expand(double x,double y,double z) {
            double a=minX,b=minY,c=minZ,d=maxX,e=maxY,f=maxZ;
            if(x<0)a+=x;else if(x>0)d+=x;if(y<0)b+=y;else if(y>0)e+=y;if(z<0)c+=z;else if(z>0)f+=z;
            return box(a,b,c,d,e,f);
        }
        public Box bridge$offset(double x,double y,double z) { return box(minX+x,minY+y,minZ+z,maxX+x,maxY+y,maxZ+z); }
        public abstract double bridge$calculateXOffset(Box moving,double amount);
        public abstract double bridge$calculateYOffset(Box moving,double amount);
        public abstract double bridge$calculateZOffset(Box moving,double amount);
    }
}
