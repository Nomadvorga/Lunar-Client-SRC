package dev.lunarmodules.modules.markers;

import java.util.*;
import java.util.function.Function;
import dev.lunarmodules.modules.markers.Markers.*;
import dev.lunarmodules.modules.markers.MarkerMappings.C_03265;

/** C_03269 target policy + reachable C_04866 DDA/entity traversal, no invented game raycast. */
public final class MarkerRaycast {
    private MarkerRaycast(){}
    public record Cell(int x,int y,int z) {Vec3 vector(){return new Vec3(x,y,z);}}
    public record Box(double minX,double minY,double minZ,double maxX,double maxY,double maxZ) {}
    public interface Entity extends MarkerMappings.Entity {
        boolean renderView();boolean alive();boolean invisible();boolean invisibleToPlayer();
        boolean player();boolean npc();boolean itemEntity();boolean collidable();boolean minecart();
        Vec3 eyePosition();Vec3 position();Box boundingBox(float partialTick);
        MarkerMappings.Item pickResult();MarkerMappings.Item itemStack();UUID uuid();
        boolean canSeeName();String displayNameLegacy();boolean showHat();
    }
    public interface Block {
        boolean air();boolean water();boolean foliage();boolean flower();String registryName();
        /** C_00121.bridge$clip world/cell/start/end. Null means miss. */
        Clip clip(Cell cell,Vec3 start,Vec3 end);
        MarkerMappings.Item stack(Cell cell);
    }
    public interface World {
        NativeMath nativeMath();
        int renderDistance();float partialTick();Vec3 eyePosition();Vec3 viewVector();
        boolean chunkLoaded(int x,int z);
        /** Native full-height chunk AABB query, with source query bounds x<<4..+16. */
        List<? extends Entity> entitiesInChunk(int chunkX,int chunkZ);
        Block block(Cell position);
    }
    /** C_00733 native floor/frac and C_00675 Object.equals differ by version. */
    public interface NativeMath {int floor(double value);double fraction(double value);boolean vectorsEqual(Vec3 a,Vec3 b);}
    public record Selection(Vec3 position,Type type,C_03265 key) {}
    public record Clip(boolean successful,Vec3 point) {}
    private record BlockHit(Cell cell,Clip clip) {}
    public static boolean entityAllowed(Entity e){return !e.renderView()&&e.alive()&&!e.invisible()&&!e.invisibleToPlayer()&&(e.player()?!e.npc():e.itemEntity()||e.collidable());}
    public static boolean blockAllowed(Block b,int version){
        if(b.air()||b.water()||b.foliage()||b.flower())return false;
        String name=b.registryName();if(Set.of("minecraft:barrier","minecraft:fire","minecraft:soul_fire","minecraft:end_portal","minecraft:portal","minecraft:nether_portal").contains(name))return false;
        if(version<=5)return !"minecraft:snow_layer".equals(name);
        return !Set.of("minecraft:snow","minecraft:structure_void","minecraft:structure_block","minecraft:light","minecraft:jigsaw").contains(name);
    }
    public static double maximumDistance(int renderDistance){double distance=renderDistance*16.0*Math.sqrt(3.0);return Math.floor(distance/16.0)*16.0;}
    public static Optional<Selection> select(World world,int version,MarkerMappings mappings){
        Objects.requireNonNull(world,"native world/clip/chunk services for C_04866");
        Vec3 start=world.eyePosition(),view=world.viewVector();double distance=maximumDistance(world.renderDistance());
        Vec3 end=new Vec3(start.x()+view.x()*distance,start.y()+view.y()*distance,start.z()+view.z()*distance);
        Entity entity=entityRay(world,start,end);
        BlockHit block=traverse(start,end,1,cell->{Block b=world.block(cell);if(b==null||!blockAllowed(b,version))return null;Clip hit=b.clip(cell,start,end);return hit==null?null:new BlockHit(cell,hit);},world.nativeMath());
        Vec3 ep=entity==null?null:entity.eyePosition(),bp=block==null||!block.clip.successful?null:block.clip.point;
        if(ep!=null&&bp!=null){if(start.distance(ep)<=start.distance(bp))bp=null;else ep=null;}
        Type type;Vec3 position;Optional<C_03265> key=Optional.empty();
        if(ep!=null){position=ep;
            if(entity.minecart()||entity.bridge$isBoat()){position=entity.position();type=Type.ITEM;key=mappings.itemKey(entity.pickResult());}
            else if(entity.itemEntity()){type=Type.ITEM;key=mappings.itemKey(entity.itemStack());}
            else if(entity.player()){type=Type.PLAYER;C_03235State state=playerState(entity);key=Optional.of(new C_03265(entity.uuid().toString(),state.value));}
            else{type=Type.ENTITY;key=mappings.entityKey(entity);}
        }else if(bp!=null){
            position=bp.x()+bp.y()+bp.z()==0.0?block.cell.vector():bp;type=Type.BLOCK;
            Block b=world.block(block.cell);if(b!=null){MarkerMappings.Item item=b.stack(block.cell);
                if(item!=null&&item.bridge$getItem()!=null&&!item.bridge$isEmpty())key=mappings.itemKey(item);
                else{String name=b.registryName();if("minecraft:lava".equals(name)||"minecraft:flowing_lava".equals(name))name="minecraft:lava_bucket";Optional<MarkerMappings.Item> fallback=mappings.registryItem(name);if(fallback.isPresent())key=mappings.itemKey(fallback.get());}
            }
        }else return Optional.empty();
        return Optional.of(new Selection(position,type,key.orElse(null)));
    }
    private record C_03235State(MarkerMappings.C_03235 value){}
    private static C_03235State playerState(Entity entity){return new C_03235State(entity.canSeeName()?MarkerMappings.C_03235.m_17030(entity.displayNameLegacy()+":"+entity.showHat()):MarkerMappings.C_03235.f_09415);}
    private static Entity entityRay(World world,Vec3 start,Vec3 end){
        NativeMath math=Objects.requireNonNull(world.nativeMath(),"C_00733 floor/frac and C_00675 equals native math");
        if(math.vectorsEqual(start,end))return null;
        double length=start.distance(end);Vec3 direction=new Vec3((end.x()-start.x())/length,(end.y()-start.y())/length,(end.z()-start.z())/length);
        // First traversed chunk containing a hit wins; not a global best across chunks.
        record ChunkHit(Entity entity) {}
        ChunkHit result=traverse(start,end,16,cell->{
            if(!world.chunkLoaded(cell.x,cell.z))return new ChunkHit(null);
            Entity selected=null;float nearest=Float.MAX_VALUE;
            for(Entity entity:world.entitiesInChunk(cell.x,cell.z)){
                Box b=expand(entity.boundingBox(world.partialTick()),.2f,true);
                float t=intersection(start,direction,b);
                if(t!=-1f&&t<=length&&entityAllowed(entity)&&t<nearest){nearest=t;selected=entity;}
            }
            return selected==null?null:new ChunkHit(selected);
        },true,math);
        return result==null?null:result.entity;
    }
    /** Native zero-volume workaround expands by max(.5f, .2f), otherwise .2f per side. */
    public static Box expand(Box b,float amount,boolean repairZero){if(repairZero&&b.maxX-b.minX==0&&b.maxY-b.minY==0&&b.maxZ-b.minZ==0)amount=Math.max(.5f,amount);return new Box(b.minX-amount,b.minY-amount,b.minZ-amount,b.maxX+amount,b.maxY+amount,b.maxZ+amount);}
    public static float intersection(Vec3 p,Vec3 d,Box b){
        double ix=1.0/d.x(),iy=1.0/d.y(),iz=1.0/d.z();double x0=(b.minX-p.x())*ix,x1=(b.maxX-p.x())*ix,y0=(b.minY-p.y())*iy,y1=(b.maxY-p.y())*iy,z0=(b.minZ-p.z())*iz,z1=(b.maxZ-p.z())*iz;
        double far=Math.min(Math.min(Math.max(x0,x1),Math.max(y0,y1)),Math.max(z0,z1));if(far<0)return -1f;
        double near=Math.max(Math.max(Math.min(x0,x1),Math.min(y0,y1)),Math.min(z0,z1));return near>far?-1f:(float)(near<0?far:near);
    }
    /** DDA tie ordering: Z beats equal X/Y; at chunk scale Y is deliberately ignored. */
    public static <T> T traverse(Vec3 start,Vec3 end,int cellSize,Function<Cell,T> visit,NativeMath math){return traverse(start,end,cellSize,visit,false,math);}
    private static <T> T traverse(Vec3 start,Vec3 end,int size,Function<Cell,T> visit,boolean chunks,NativeMath math){
        Objects.requireNonNull(math,"C_00733 floor/frac and C_00675 equals native math");
        if(math.vectorsEqual(start,end))return null;
        double ex=end.x()+(start.x()-end.x())*-1e-7,ey=end.y()+(start.y()-end.y())*-1e-7,ez=end.z()+(start.z()-end.z())*-1e-7;
        double sx=start.x()+(end.x()-start.x())*-1e-7,sy=start.y()+(end.y()-start.y())*-1e-7,sz=start.z()+(end.z()-start.z())*-1e-7;
        int x=math.floor(sx/size),y=chunks?0:math.floor(sy/size),z=math.floor(sz/size);
        T hit=visit.apply(new Cell(x,y,z));if(hit!=null)return hit;
        double dx=ex-sx,dy=ey-sy,dz=ez-sz;int signX=sign(dx),signY=sign(dy),signZ=sign(dz);
        double stepX=signX==0?Double.MAX_VALUE:signX*(double)size/dx,stepY=signY==0?Double.MAX_VALUE:signY*(double)size/dy,stepZ=signZ==0?Double.MAX_VALUE:signZ*(double)size/dz;
        double tx=stepX*(signX>0?1.0-math.fraction(sx/size):math.fraction(sx/size)),ty=chunks?Double.MAX_VALUE:stepY*(signY>0?1.0-math.fraction(sy/size):math.fraction(sy/size)),tz=stepZ*(signZ>0?1.0-math.fraction(sz/size):math.fraction(sz/size));
        while(tx<=1||(!chunks&&ty<=1)||tz<=1){
            if(chunks){if(tx<tz){x+=signX;tx+=stepX;}else{z+=signZ;tz+=stepZ;}}
            else if(tx<ty){if(tx<tz){x+=signX;tx+=stepX;}else{z+=signZ;tz+=stepZ;}}
            else if(ty<tz){y+=signY;ty+=stepY;}else{z+=signZ;tz+=stepZ;}
            hit=visit.apply(new Cell(x,y,z));if(hit!=null)return hit;
        }return null;
    }
    private static int sign(double v){return Double.compare(v,0.0);}
}
