package dev.lunarmodules.modules.screenshot;

import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.*;

/** C_03697 metadata selection plus the recovered generated-protobuf wire fields used by that producer. */
public final class ScreenshotMetadata {
    private ScreenshotMetadata(){}
    public enum State {UNSPECIFIED,SLEEPING,ELYTRA_FLYING,FLYING,SPRINTING,SNEAKING,SWIMMING,RIDING,JUMPING,FALLING,WALKING,STANDING}
    public record Motion(boolean sleeping,boolean elytra,boolean flying,boolean sprinting,boolean crouching,boolean swimming,boolean riding,boolean jumping,double fallDistance,double source02121){}
    public record Player(UUID id,String name,Motion motion,List<Long> cosmeticIds,Integer emoteId,boolean localIdentity,double sourceDistance02114,boolean visible){}
    /** C_03697.m_19883 walks the supplied catalog in iteration order and selects its first ID match. */
    public static OptionalInt resolveEmote(String controllerEmoteName,Map<Integer,String> emoteCatalog){
        if(controllerEmoteName==null)return OptionalInt.empty();
        for(var entry:Objects.requireNonNull(emoteCatalog).entrySet())
            if(entry.getValue().equals(controllerEmoteName))return OptionalInt.of(entry.getKey());
        return OptionalInt.empty();
    }
    public record Local(Motion motion,float yaw,double pitch,float health,float maxHealth,int food,float saturation,double x,double y,double z,String mappedBiome,String rawBiome){}
    public record World(String dimension,long dayTime,boolean thunder,boolean rain,boolean snow,List<Player> players){}
    /** locationWire is the external Location protobuf from C_04356.m_24597(), copied without interpreting its unrelated schema. */
    public record Snapshot(UUID authenticatedId,String sessionUsername,int thirdPerson,boolean hideGui,Local local,World world,String mcVersionId,String branch,String commit,String semver,byte[] locationWire){}
    public record Message(byte[] screenshot,byte[] extra,byte[] recordScreenshotRequest){}
    public static List<State> states(Motion m){if(m.sleeping)return List.of(State.SLEEPING);if(m.elytra)return List.of(State.ELYTRA_FLYING);List<State>s=new ArrayList<>();if(m.flying)s.add(State.FLYING);else if(m.sprinting)s.add(State.SPRINTING);else if(m.crouching)s.add(State.SNEAKING);else if(m.swimming)s.add(State.SWIMMING);if(m.riding)s.add(State.RIDING);if(m.jumping)s.add(State.JUMPING);else if(m.fallDistance>1.0)s.add(State.FALLING);if(s.isEmpty())s.add(m.source02121>0.25?State.WALKING:State.STANDING);return s;}
    public static int perspective(int input){return switch(input){case 0->1;case 1->2;case 2->3;default->0;};}
    public static Message build(Snapshot s,UUID localId,boolean worldDetails,int width,int height){Wire w=new Wire();w.message(1,identity(s.authenticatedId==null?new UUID(0L,0L):s.authenticatedId,s.sessionUsername==null?"unknown":s.sessionUsername));Local p=s.local;World world=s.world;
        if(p!=null&&world!=null){w.packed(2,states(p.motion).stream().map(State::ordinal).toList());if(worldDetails){for(Player player:world.players){if(player.localIdentity){if(s.thirdPerson!=0)w.message(3,player(player));}else if(player.sourceDistance02114<=100.0&&player.visible)w.message(3,player(player));}w.string(4,world.dimension);w.string(5,p.mappedBiome!=null?"minecraft:"+p.mappedBiome:p.rawBiome);}w.floating(6,p.yaw);w.floating(7,(float)p.pitch);if(worldDetails)w.message(8,vector((float)p.x,(float)p.y,(float)p.z));}
        else {w.string(4,"unknown");w.string(5,"unknown");w.message(8,new byte[0]);}
        byte[] withoutSize=finish(w,s,localId,worldDetails,null);Wire size=new Wire();size.integer(1,width);size.integer(2,height);byte[] withSize=finish(w,s,localId,worldDetails,size.bytes());Wire record=new Wire();record.message(1,withSize);
        Wire mc=new Wire();mc.string(1,s.mcVersionId);Wire lunar=new Wire();lunar.string(1,s.branch);lunar.string(2,s.commit);lunar.string(3,s.semver);Wire extra=new Wire();extra.message(1,mc.bytes());extra.message(2,lunar.bytes());extra.message(3,Objects.requireNonNull(s.locationWire,"source Location message"));return new Message(withoutSize,extra.bytes(),record.bytes());}
    private static byte[] finish(Wire prefix,Snapshot s,UUID id,boolean details,byte[] size){Wire w=new Wire();w.raw(prefix.bytes());if(size!=null)w.message(9,size);w.integer(10,perspective(s.thirdPerson));w.integer(11,s.hideGui?0:1);Local p=s.local;World world=s.world;if(p!=null&&world!=null){if(details){w.integer(12,world.dayTime);w.integer(13,world.thunder?4:world.rain?(world.snow?3:2):1);}w.floating(14,p.health);w.floating(15,p.maxHealth);w.floating(16,(float)p.food);w.floating(17,p.saturation);w.message(18,uuid(id));}return w.bytes();}
    private static byte[] player(Player p){Wire w=new Wire();w.message(1,identity(p.id,p.name));w.packed(2,states(p.motion).stream().map(State::ordinal).toList());if(p.cosmeticIds!=null)w.packed(3,p.cosmeticIds.stream().map(Long::intValue).toList());if(p.emoteId!=null)w.integer(4,p.emoteId);return w.bytes();}
    static byte[] vector(float x,float y,float z){Wire w=new Wire();w.floating(1,x);w.floating(2,y);w.floating(3,z);return w.bytes();}
    static byte[] identity(UUID id,String name){Wire w=new Wire();w.message(1,uuid(id));w.string(2,name);return w.bytes();}
    static byte[] uuid(UUID id){Wire w=new Wire();w.fixed(1,id.getMostSignificantBits());w.fixed(2,id.getLeastSignificantBits());return w.bytes();}
    static final class Wire {
        private final ByteArrayOutputStream out=new ByteArrayOutputStream();byte[] bytes(){return out.toByteArray();}void raw(byte[] b){out.writeBytes(b);}void tag(int f,int type){varint(((long)f<<3)|type);}void varint(long v){while((v&~0x7fL)!=0){out.write(((int)v&127)|128);v>>>=7;}out.write((int)v);}
        void integer(int f,long v){if(v!=0){tag(f,0);varint(v);}}void fixed(int f,long v){if(v!=0){tag(f,1);for(int i=0;i<8;i++)out.write((int)(v>>>(8*i)));}}
        void floating(int f,float v){int bits=Float.floatToRawIntBits(v);if(bits!=0){tag(f,5);for(int i=0;i<4;i++)out.write(bits>>>(8*i));}}
        void message(int f,byte[] b){tag(f,2);varint(b.length);raw(b);}void string(int f,String s){if(!Objects.requireNonNull(s).isEmpty())message(f,s.getBytes(StandardCharsets.UTF_8));}
        void packed(int f,List<Integer> values){if(values.isEmpty())return;Wire p=new Wire();for(int v:values)p.varint(v);message(f,p.bytes());}
    }
}
