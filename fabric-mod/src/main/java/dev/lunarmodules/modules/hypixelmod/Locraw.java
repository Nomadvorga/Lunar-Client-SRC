package dev.lunarmodules.modules.hypixelmod;

import java.util.Map;
import java.util.Objects;

/** C_02673 retry, suppression and location event policy; no command/network execution. */
public final class Locraw {
    public enum Skyblock {
        HUB("Hub"),GOLD_MINE("Gold Mine"),DEEP_CAVERNS("Deep Caverns"),END("The End"),CRIMSON_ISLES("Crimson Isle"),DUNGEON("Dungeon"),
        DWARVEN_MINES("Dwarven Mines"),CRYSTAL_HOLLOWS("Crystal Hollows"),FARMING_ISLANDS("The Farming Islands"),DUNGEON_HUB("Dungeon Hub"),
        SPIDERS_DEN("Spider's Den"),PARK("The Park"),RIFT("The Rift"),ISLAND("Private Island"),GARDEN("Garden"),JERRY("Jerry's Workshop"),
        KUUDRA("Kuudra"),MINESHAFT("Mineshaft"),BACKWATER_BAYOU("Backwater Bayou"),GALATEA("Galatea"),LOTUS_ATOLL("Lotus Atoll"),UNKNOWN("Unknown"),NONE("None");
        public final String map;
        Skyblock(String map){this.map=map;}
        static Skyblock byMap(String map){if(map!=null)for(Skyblock s:values())if(s.map.equals(map))return s;return NONE;}
    }
    public record Value(HypixelMod.Location location,Skyblock skyblock){}
    public record RichStatus(String source,String subServer,String game,String variant,String map){}
    public interface Services {
        void command(String command);
        void enteringSkyblock();
        void leavingSkyblock();
        void locationId(String enumName);
        void changed(Value oldValue,Value newValue);
        void richStatus(RichStatus status);
    }
    public static final Value EMPTY=new Value(new HypixelMod.Location("","",null,null,null),Skyblock.NONE);
    private final Services services;
    private Value value=EMPTY;
    private int initial=50,delay,retries;
    private long automaticAt,manualAt;
    public Locraw(Services services){this.services=Objects.requireNonNull(services);}
    public Value value(){return value;}
    public int delay(){return delay;}
    public int retries(){return retries;}
    public int initial(){return initial;}
    private void empty(){if(!value.location.empty()){Value old=value;value=EMPTY;services.changed(old,value);}}
    public void enable(){empty();retries=3;delay=Math.max(initial,20);}
    public void disable(){empty();}
    public void outgoing(boolean locrawCommand,long systemMillis){if(locrawCommand){manualAt=systemMillis;if(delay>0){if(retries>0){delay=10*(4-retries);retries--;}else delay=0;}}else if(delay>0&&delay<4)delay=4;}
    public void tick(boolean playerPresent,long systemMillis){if(!playerPresent)return;if(initial>0)initial--;if(delay>0&&--delay==0){services.command("/locraw");manualAt=-1;automaticAt=systemMillis;if(retries>0){delay=10*(4-retries);retries--;}}}
    /** Returns whether the cancellable incoming event must be suppressed. */
    public boolean incoming(String text,boolean cancellable,long systemMillis){
        if(text==null)return false;
        boolean cancelled=cancellable&&systemMillis-automaticAt<1000&&text.equalsIgnoreCase("You are sending commands too fast! Please slow down.");
        if(text.startsWith("{\""))try{
            Map<String,Object> object=Json.object(Json.parse(text));
            if(cancellable&&(manualAt<0||systemMillis-manualAt>5000))cancelled=true;
            String server=(String)object.get("server"),game=(String)object.get("gametype");
            HypixelMod.Location location;
            if(server!=null&&game!=null){delay=retries=0;location=new HypixelMod.Location(server,game,(String)object.get("mode"),(String)object.get("map"),(String)object.get("lobbyname"));}
            else{if(value.location.empty())return cancelled;location=EMPTY.location;}
            Skyblock sky=Skyblock.NONE;if(location.gametype().equals("SKYBLOCK")){sky=Skyblock.byMap(location.map());if(sky==Skyblock.NONE)sky=Skyblock.UNKNOWN;}
            set(new Value(location,sky));
        }catch(Exception ignored){/* Original helper deliberately ignores parse/consumer errors. */}
        return cancelled;
    }
    public void set(Value next){Value old=value;if(next.skyblock!=Skyblock.NONE&&old.skyblock==Skyblock.NONE)services.enteringSkyblock();else if(next.skyblock==Skyblock.NONE&&old.skyblock!=Skyblock.NONE)services.leavingSkyblock();value=next;services.locationId(next.skyblock.name());services.changed(old,next);}
    /** Original C_04388 consumer; coordinator invokes this in event-bus order. */
    public void publishStatus(Value next){HypixelMod.Location l=next.location;if(!l.empty())services.richStatus(new RichStatus("SOURCE_LUNAR_CLIENT_PARSED",l.server(),l.gametype(),l.mode(),l.map()));}
}
