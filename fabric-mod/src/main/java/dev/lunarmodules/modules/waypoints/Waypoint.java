package dev.lunarmodules.modules.waypoints;

import java.util.*;

/** Waypoint2, WaypointGroup and C_03038 data. Identity equality and shared default config are intentional. */
public final class Waypoint {
    public record Vec3(double x,double y,double z) {}
    public double distance=-1;
    public String name="",world,server,customDimensionKey;
    public Vec3 location;
    public int dimension=-999,sortIndex=-1,groupIndex=-1;
    public SkyBlock skyBlockLocation=SkyBlock.NONE;
    public boolean skyBlockWaypoint,deathWaypoint,visible=true,forced,handledByServer=true;
    public long addedAtMs;
    public Group group;
    public RenderConfig renderConfig=RenderConfig.DEFAULT;
    public Waypoint(String name,Vec3 location,String world,String server,long addedAtMs){this.name=Objects.requireNonNull(name);this.location=Objects.requireNonNull(location);this.world=Objects.requireNonNull(world);this.server=Objects.requireNonNull(server);this.addedAtMs=addedAtMs;}
    public String label(){return name.isEmpty()?"W":name.substring(0,1).toUpperCase();}
    public void copyEditable(Waypoint other){name=other.name;location=other.location;dimension=other.dimension;customDimensionKey=other.customDimensionKey;skyBlockLocation=other.skyBlockLocation;skyBlockWaypoint=other.skyBlockWaypoint;group=other.group;renderConfig.copy(other.renderConfig);}
    public RenderConfig effectiveConfig(){return group!=null&&group.renderOptionsOverrideMembers?group.renderConfig:renderConfig;}
    public static final class RenderConfig {
        public static final RenderConfig DEFAULT=new RenderConfig();
        public final ColorOption color=new ColorOption(0);
        public boolean showBeam=true,highlightBlock,showText=true,showDistance=true;
        private String icon="PI_MAP_PIN_SOLID";
        public String icon(){return icon;}
        public void icon(String name){if(Arrays.asList(IconNames.NAMES).indexOf(name)<0)throw new IllegalArgumentException("Unknown C_02146 icon "+name);icon=name;}
        public int iconOrdinal(){return Arrays.asList(IconNames.NAMES).indexOf(icon);}
        public void icon(int ordinal){if(ordinal<0||ordinal>=IconNames.NAMES.length)throw new IllegalArgumentException("Unknown waypoint icon");icon=IconNames.NAMES[ordinal];}
        public void copy(RenderConfig other){showBeam=other.showBeam;highlightBlock=other.highlightBlock;showText=other.showText;showDistance=other.showDistance;icon=other.icon;color.copy(other.color);}
        public Map<String,Object> save(){var out=Json.map("showBeam",showBeam,"showText",showText,"showDistance",showDistance,"highlightBlock",highlightBlock,"icon",icon);var c=color.save();if(!c.isEmpty())out.put("color",c);return out;}
        public void load(Map<String,Object> input){if(input.containsKey("color"))color.load(input.get("color"));if(input.containsKey("showBeam"))showBeam=Json.bool(input.get("showBeam"));if(input.containsKey("highlightBlock"))highlightBlock=Json.bool(input.get("highlightBlock"));if(input.containsKey("showText"))showText=Json.bool(input.get("showText"));if(input.containsKey("showDistance"))showDistance=Json.bool(input.get("showDistance"));if(input.containsKey("icon"))icon(Json.text(input.get("icon")));}
    }
    public static final class Group {
        public UUID id;
        public String name="",server;
        public boolean visible=true,isDefault,isOrdered,renderOptionsOverrideMembers;
        public int sortIndex=-1;
        public long addedAtMs;
        public RenderConfig renderConfig=RenderConfig.DEFAULT;
        public Group(UUID id,long addedAtMs){this.id=Objects.requireNonNull(id);this.addedAtMs=addedAtMs;}
        public Map<String,Object> save(){var out=Json.map("id",id.toString(),"name",name,"visible",visible,"sortIndex",sortIndex,"isDefault",isDefault,"addedAtMs",addedAtMs,"renderOptionsOverrideMembers",renderOptionsOverrideMembers);if(server!=null)out.put("server",server);out.put("renderConfig",renderConfig.save());return out;}
        public static Group load(String key,Map<String,Object> input){Group g=new Group(UUID.fromString(key),((Number)input.get("addedAtMs")).longValue());g.name=Json.text(input.get("name"));g.visible=Json.bool(input.get("visible"));g.sortIndex=(int)Json.number(input.get("sortIndex"));g.isDefault=Json.bool(input.get("isDefault"));g.renderOptionsOverrideMembers=Json.bool(input.get("renderOptionsOverrideMembers"));g.renderConfig=new RenderConfig();g.renderConfig.load(Json.object(input.get("renderConfig")));if(input.containsKey("server"))g.server=Json.text(input.get("server"));return g;}
    }
    public enum SkyBlock {
        HUB("Hub","hub"),GOLD_MINE("Gold Mine","mining_1"),DEEP_CAVERNS("Deep Caverns","mining_2"),END("The End","combat_3"),
        CRIMSON_ISLES("Crimson Isle","crimson_isle"),DUNGEON("Dungeon","dungeon"),DWARVEN_MINES("Dwarven Mines","mining_3"),CRYSTAL_HOLLOWS("Crystal Hollows","crystal_hollows"),
        FARMING_ISLANDS("The Farming Islands","farming_1"),DUNGEON_HUB("Dungeon Hub","dungeon_hub"),SPIDERS_DEN("Spider's Den","combat_1"),PARK("The Park","foraging_1"),
        RIFT("The Rift","rift"),ISLAND("Private Island","dynamic"),GARDEN("Garden","garden"),JERRY("Jerry's Workshop","winter"),KUUDRA("Kuudra","kuudra"),MINESHAFT("Mineshaft","mineshaft"),
        BACKWATER_BAYOU("Backwater Bayou","fishing_1"),GALATEA("Galatea","foraging_2"),LOTUS_ATOLL("Lotus Atoll","lotus_atoll"),UNKNOWN("Unknown",""),NONE("None","");
        public final String mapValue,mode;
        SkyBlock(String value,String mode){mapValue=value;this.mode=mode;}
        public static SkyBlock byMapValue(String value){if(value!=null)for(SkyBlock s:values())if(s.mapValue.equals(value))return s;return NONE;}
        public static SkyBlock byMode(String value){if(value!=null)for(SkyBlock s:values())if(s.mode.equals(value))return s;return NONE;}
    }
}
