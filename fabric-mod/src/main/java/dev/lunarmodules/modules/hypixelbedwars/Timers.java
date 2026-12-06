package dev.lunarmodules.modules.hypixelbedwars;

import dev.lunarmodules.core.*;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.function.LongSupplier;
import static dev.lunarmodules.modules.hypixelbedwars.Hud.*;

/** Seven BLC timer messages, 15-minute expire-after-write cache, C_04802 tick clock. */
public final class Timers {
    public static final String ID="HYPIXEL_BEDWARS_TIMERS_CHILD_HUD";
    public static final long CACHE_NANOS=900_000_000_000L;
    public static final class Settings extends Options {public boolean showTitle=true,showName=true,showIcons=true,reverseText,reverseOrder;public int timerNameColor=-1,durationColor=-1;Settings(){enabled=false;}}
    public final Settings options=new Settings();
    public final Position position=new Position(0,0,Anchor.TOP_LEFT);
    public final TreeMap<Long,Timer> timers=new TreeMap<>();
    public final Set<Long> sync=new HashSet<>();
    private final Map<String,Cached> cache=new HashMap<>();
    private final Set<Countdown> registered=new LinkedHashSet<>();
    private final HypixelBedwars parent;
    private final int version;
    private long changedWorld;
    private record Cached(long written,Map<Long,Timer> timers){}
    Timers(HypixelBedwars parent,int version){this.parent=parent;this.version=version;}
    public static long ticksToMillis(long ticks){return (long)(ticks/20.0*1000.0);}
    public static final class Countdown {
        public final long created,initial;
        public long lastUpdate,value,firstStep=-1,lastStep=-1,correction;
        public int steps;
        public boolean paused=true,destroyed,tickSynchronized=true;
        Countdown(long duration,long now){created=lastUpdate=now;initial=value=duration;}
        public long get(long now){if(paused)return value;long elapsed=now-lastUpdate;lastUpdate=now;value+=-elapsed+correction;if(!tickSynchronized||lastStep==-1)return value;long partial=Math.min(now-lastStep,50),elapsedTicks=50L*steps+partial+firstStep;value=initial-elapsedTicks+correction;return value;}
        public void start(long now){long old=value;paused=false;get(now);correction+=Math.abs(value-old);value=old;}
        public void step(long now){steps++;if(firstStep==-1)firstStep=now-created;lastStep=now;}
        public void destroy(){paused=true;destroyed=true;}
    }
    public final class Timer {
        public String name,item;
        public boolean repeating;
        public long duration;
        public Countdown clock;
        Timer(String name,Object item,boolean repeating,long duration){this.name=name;item(item);this.repeating=repeating;this.duration=duration;}
        void item(Object json){if(json==null)item="@C_00652.m_01874().m_01013";else{String type=Json.string(required(Json.object(json),"type")).toLowerCase(Locale.ROOT);item=type.equals("bed")&&version>=12?"red_bed":type;}}
        public void restart(long milliseconds,long now){if(clock!=null){clock.destroy();registered.remove(clock);}clock=new Countdown(milliseconds,now);registered.add(clock);clock.start(now);}
        public String display(long now){return duration(clock==null?duration:clock.get(now)+1550);}
    }
    public static String duration(long ms){if(ms<0)return "now";long seconds=ms/1000;long[] values={seconds/86400,seconds/3600%24,seconds/60%60,seconds%60};String[] units={"d","h","m","s"};StringJoiner out=new StringJoiner(" ");boolean nonzero=false;for(int i=0;i<4;i++){nonzero|=values[i]!=0;if(nonzero)out.add(values[i]+units[i]);}String s=out.toString();return s.isEmpty()?"0s":s;}
    private String map(){return parent.inGame()?parent.location.map():null;}
    private static Object required(Map<String,Object>o,String key){Object v=o.get(key);if(v==null)throw new NoSuchElementException("Timers message doesn't have required '"+key+"'");return v;}
    private boolean restore(String map,long ticker){if(map!=null){Cached c=cache.get(map);if(c!=null){cache.remove(map);if(ticker-c.written<CACHE_NANOS){timers.putAll(c.timers);return true;}}}return false;}
    private void invalidate(String map){if(map!=null)cache.remove(map);}
    public int cacheSize(long ticker){cache.entrySet().removeIf(e->ticker-e.getValue().written>=CACHE_NANOS);return cache.size();}
    public int registeredCount(){return registered.size();}
    public void clear(){for(Timer t:timers.values()){t.clock.destroy();registered.remove(t.clock);}timers.clear();sync.clear();}
    public void disconnect(){clear();changedWorld=0;}
    public void localPlayerSpawn(long now,long ticker){if(now-changedWorld>1000){String map=map();if(map!=null&&!timers.isEmpty())cache.put(map,new Cached(ticker,new TreeMap<>(timers)));clear();}}
    public void serverStep(long now){for(Countdown c:List.copyOf(registered))c.step(now);}
    public void interval(long now){for(Iterator<Timer>it=timers.values().iterator();it.hasNext();){Timer t=it.next();if(t.clock.get(now)<=0){if(t.repeating)t.restart(ticksToMillis(t.duration),now);else it.remove();}}}
    public void packet(String channel,byte[] data,LongSupplier clock,LongSupplier ticker){if(channel.equals("BLC|T")||channel.equals("badlion:timers")){String message=new String(data,StandardCharsets.UTF_8);parent.services.submit(()->{try{message(message,clock.getAsLong(),ticker.getAsLong());}catch(Throwable error){parent.services.failure("Failed to process Timer item: "+error.getMessage()+", "+message,error);}});}}
    public void message(String message,long now,long ticker){if(!parent.inGame())return;int separator=message.indexOf('|');if(separator==-1)return;String type=message.substring(0,separator);Object parsed=Json.parse(message.substring(separator+1));if(!(parsed instanceof Map)){parent.services.failure("Invalid timers message "+message.substring(separator+1),null);return;}Map<String,Object> o=Json.object(parsed);String map=map();switch(type){
        case "REGISTER"->{clear();if(map!=null)cache.clear();}
        case "CHANGE_WORLD"->changedWorld=now;
        case "ADD_TIMER"->{invalidate(map);long id=Json.number(required(o,"id"));Timer t=new Timer(Json.string(required(o,"name")),Json.object(required(o,"item")),Json.bool(required(o,"repeating")),Json.number(required(o,"time")));t.restart(ticksToMillis(t.duration),now);timers.put(id,t);}
        case "REMOVE_TIMER"->{invalidate(map);long id=Json.number(required(o,"id"));Timer t=timers.get(id);if(t!=null){t.clock.destroy();registered.remove(t.clock);timers.remove(id);}}
        case "REMOVE_ALL_TIMERS"->{invalidate(map);clear();}
        case "UPDATE_TIMER"->{restore(map,ticker);long id=Json.number(required(o,"id"));Timer t=timers.get(id);if(t!=null){t.name=Json.string(required(o,"name"));t.item(Json.object(required(o,"item")));t.repeating=Json.bool(required(o,"repeating"));t.duration=Json.number(required(o,"time"));t.restart(ticksToMillis(Json.number(required(o,"currentTime"))),now);}}
        case "SYNC_TIMERS"->{if(restore(map,ticker))sync.addAll(timers.keySet());long id=Json.number(required(o,"id")),time=Json.number(required(o,"time"));if(sync.remove(id)){Timer t=timers.get(id);if(t!=null)t.restart(ticksToMillis(time)-550,now);}}
        default->{} }
    }
    private void item(Canvas c,String item,float x,float y,boolean legacy){if(legacy){c.state(State.M_01259);c.state(State.ITEM_LIGHTING_ON);}c.item(item,(int)x,(int)(y+1));if(legacy){c.state(State.ITEM_LIGHTING_OFF);c.state(State.M_01260);c.state(State.M_01247);}}
    public HudPlacement render(Canvas c,int vw,int vh,boolean preview,long now,boolean legacyMatrix,boolean dispatcherGate){if(!parent.gate(options.enabled,dispatcherGate))return null;if(!parent.bedwars||!preview&&timers.isEmpty()){position.size(0,0);return null;}TreeMap<Long,Timer> source=timers;if(preview&&timers.isEmpty()){source=new TreeMap<>();source.put(0L,new Timer("Timer 1",null,false,1500));source.put(1L,new Timer("Timer 2",null,false,1500));}HudPlacement p=position.place(vw,vh);c.push(0,0,p.scale());c.matrixPush();try{c.translate(p.x(),p.y(),0);background(c,options,0,0,position.width,position.height,options.border);float width=16,x=2,y=2;if(options.showTitle){String title="§l"+parent.services.translate(ID,"timers");Hud.text(c,options,"titleColor",title,x,y,options.titleColor,options.textShadow);width=c.textWidth(title)+4;y+=12;}Collection<Timer> ordered=options.reverseOrder?source.descendingMap().values():source.values();for(Timer t:ordered){x=2;float startY=y,extent=x;if(options.showIcons){extent+=14;if(!options.reverseText){item(c,t.item,x-2,y-1,legacyMatrix);x+=16;}}float textWidth=0;if(options.showName){textWidth=c.textWidth(t.name);Hud.text(c,options,"timerNameColor",t.name,x,y,options.timerNameColor,options.textShadow);y+=5;}String value=t.display(now);textWidth=Math.max(textWidth,c.textWidth(value));y+=4;Hud.text(c,options,"durationColor",value,x,y,options.durationColor,options.textShadow);if(options.showIcons&&options.reverseText){x+=textWidth+2;extent++;item(c,t.item,x,startY-1,legacyMatrix);}extent+=textWidth+2;width=Math.max(width,extent+2);y+=12;}position.size(width,y-(options.showName?2:0));}finally{c.pop();c.pop();}return p;}
}
