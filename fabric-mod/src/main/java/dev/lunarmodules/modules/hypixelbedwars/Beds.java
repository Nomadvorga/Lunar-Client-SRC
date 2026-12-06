package dev.lunarmodules.modules.hypixelbedwars;

import java.util.*;

/** C_03296 location selection and C_03297 model construction, with native bake primitives. */
public final class Beds {
    public static final String[] COLORS={"yellow","cyan","white","pink","gray","red","blue","green"};
    private static final Map<String,Integer> COLOR_INDEX=Map.of("yellow",0,"cyan",1,"aqua",1,"white",2,"pink",3,"gray",4,"red",5,"blue",6,"green",7);
    public enum Block { BED,WOOL,OTHER }
    /** Original face provider methods are intentionally not guessed into version names. */
    public enum Face { M_02081,M_02082,M_02083,M_02084,M_02085,M_02086 }
    public record State(String nativeStateIdentity,Block block,int horizontalIndex,boolean foot){}
    public record Point(int x,int y,int z){}
    public record Vec(float x,float y,float z){}
    public record Uv(float left,float top,float right,float bottom){}
    public record Quad(Vec from,Vec to,Face face,String texture,Uv uv,int uvRotation,int rotationX,int rotationY,int tint){}
    public interface CameraTransforms {}
    public interface Model {Optional<String> particleTextureName();CameraTransforms transforms();}
    public interface Sprite {}
    public interface Builder {void particle(Sprite sprite);void retextureBreakingFaces(Model original,Sprite sprite);void quad(Quad quad,Sprite sprite);Model build();}
    public interface Backend {Sprite sprite(String resource);Builder builder(boolean ambientOcclusion,boolean gui3d,CameraTransforms transforms);}
    public boolean active,consumed;
    public int[] order={0,1,2,3,4,5,6,7};
    private final HypixelBedwars parent;
    private final Map<State,Model[]> cache=new HashMap<>();
    Beds(HypixelBedwars parent){this.parent=parent;}
    public void recalculate(){active=parent.hypixel&&parent.settings.enabled&&parent.settings.coloredBeds&&parent.location.gametype().equals("BEDWARS")&&parent.location.map()!=null;}
    private int[] order(List<Object> values){int[] out=new int[8];for(int i=0;i<values.size();i++){Object v=values.get(i);out[i]=v instanceof String s?COLOR_INDEX.getOrDefault(s,5):(int)Json.number(v);}return out;}
    private boolean select(Map<String,Object> source,Object value){if(value==null)return false;if(value instanceof List){order=order(Json.array(value));return true;}Object alias=source.get(Json.string(value));if(alias instanceof List){order=order(Json.array(alias));return true;}return false;}
    public void selectOrder(){Map<String,Object> data=parent.bedLocations;if(data!=null){HypixelBedwars.Location l=parent.location;if(l.map()!=null&&select(data,Json.object(data.get("map")).get(l.map())))return;if(l.mode()!=null)for(var e:Json.object(data.get("modes")).entrySet())if(l.mode().contains(e.getKey())&&select(data,e.getValue()))return;order=order(Json.array(data.get("default")));}}
    public static List<String> resources(){List<String> paths=new ArrayList<>();for(String color:COLORS)paths.add("lunar:bedwars_coloured_beds/"+color);for(String color:List.of("black","blue","brown","cyan","gray","green","light_blue","lime","magenta","orange","pink","purple","red","silver","white","yellow"))paths.add("lunar:bedwars_height_limit/wool_colored_"+color);return List.copyOf(paths);}
    public void initialize(int version,List<State> validBedStates,List<State> firstWoolVariantStates){if(version>=1){for(State s:validBedStates)cache.put(s,new Model[8]);for(State s:firstWoolVariantStates)cache.put(s,new Model[1]);}}
    public void reloadModels(){for(Model[] values:cache.values())Arrays.fill(values,null);}
    public int stateCount(){return cache.size();}
    public int color(Point p){int color=-1;if(parent.practice()){String chosen=parent.settings.practiceBedColor.id();for(int i=0;i<COLORS.length;i++)if(Objects.equals(COLORS[i],chosen)){color=i;break;}}if(color==-1){double angle=Math.atan2(p.z,p.x);angle+=Math.PI*4;color=(int)(angle/Math.toRadians(45))%8;color=order[color];}return color;}
    public static List<Quad> quads(State state,String texture){String oak="minecraft:blocks/planks_oak";int y=state.horizontalIndex*90-180,offset=state.foot?16:0;List<Quad> q=new ArrayList<>();q.add(new Quad(new Vec(0,3,0),new Vec(16,3,16),Face.M_02082,oak,new Uv(0,0,16,16),0,0,y,-1));if(!state.foot)q.add(new Quad(new Vec(0,0,0),new Vec(16,9,0),Face.M_02083,texture,new Uv(25*.25f,9*.25f,9*.25f,0*.25f),0,0,y,-1));else q.add(new Quad(new Vec(0,0,16),new Vec(16,9,16),Face.M_02084,texture,new Uv(25*.25f,50*.25f,9*.25f,41*.25f),180,0,y,-1));q.add(new Quad(new Vec(0,9,0),new Vec(16,9,16),Face.M_02081,texture,new Uv(9*.25f,9*.25f+offset*.25f,25*.25f,25*.25f+offset*.25f),0,0,y,-1));q.add(new Quad(new Vec(0,0,0),new Vec(0,9,16),Face.M_02085,texture,new Uv(0*.25f,9*.25f+offset*.25f,9*.25f,25*.25f+offset*.25f),270,0,y,-1));q.add(new Quad(new Vec(16,0,0),new Vec(16,9,16),Face.M_02086,texture,new Uv(25*.25f,9*.25f+offset*.25f,34*.25f,25*.25f+offset*.25f),90,0,y,-1));return List.copyOf(q);}
    /** Hook is specifically @X_00016(1); caller must route only the original version hook. */
    public Model model(Point point,State state,Model original,Backend backend){if(point==null)return original;if(state.block==Block.WOOL){int y=parent.height.limit()-1;if(y<=0||point.y!=y)return original;Model[] variants=cache.get(state);if(variants==null)return original;if(variants[0]!=null)return variants[0];if(original==null)return null;Optional<String> particle=original.particleTextureName();if(particle.isEmpty())return original;String[] path=particle.get().split("/");Sprite sprite=Objects.requireNonNull(backend).sprite("lunar:bedwars_height_limit/"+path[path.length-1]);Builder b=backend.builder(true,false,original.transforms());b.particle(sprite);b.retextureBreakingFaces(original,sprite);return variants[0]=b.build();}
        if(state.block!=Block.BED)return original;consumed=true;if(!active)return original;int color=color(point);Model[] variants=cache.get(state);if(variants==null)return original;if(variants[color]!=null)return variants[color];if(original==null)return null;Backend nativeBackend=Objects.requireNonNull(backend);Builder b=nativeBackend.builder(true,false,original.transforms());String oak="minecraft:blocks/planks_oak",texture="lunar:bedwars_coloured_beds/"+COLORS[color];Sprite wood=nativeBackend.sprite(oak),cloth=nativeBackend.sprite(texture);b.particle(cloth);b.retextureBreakingFaces(original,cloth);for(Quad q:quads(state,texture))b.quad(q,q.texture.equals(oak)?wood:cloth);return variants[color]=b.build();}
}
