package dev.lunarmodules.modules.tiertagger;

import java.util.*;
import java.util.function.*;
import static dev.lunarmodules.modules.tiertagger.TierData.*;

/** Source-owned rich-nameplate hooks, options and lifecycle. Native compositor stays external. */
public final class TierTagger {
    public static final String ID="TIER_TAGGER";
    public enum DisplayMode {
        SELECTED_ONLY("selectedOnly"), HIGHEST_FALLBACK("highestFallback"), HIGHEST_ALWAYS("highestAlways");
        public final String id; DisplayMode(String id){this.id=id;}
    }
    public enum Statistic {
        TIER("tier"), RANK("rank");
        public final String id; Statistic(String id){this.id=id;}
    }
    public enum Phase { CONSTRUCTOR,INITIALIZED,OPTIONS_INITIALIZED,CHILDREN_INITIALIZED,LOADING_CONFIG,LOADED_CONFIG,COMPLETE }
    public static final class Settings {
        public DisplayMode tierDisplayMode=DisplayMode.HIGHEST_FALLBACK;
        public Statistic shownStatistic=Statistic.TIER;
        public boolean mcTiersFormat,suffix,separateNametag,showRetired;
        public boolean showGmIcons=true,showRegion=true;
        public String switchTierSource="KEY_NONE",switchGameMode="KEY_NONE";
        public final Map<String,Integer> colors=new LinkedHashMap<>();
        public Settings(){String[] keys={"HT1","LT1","HT2","LT2","HT3","LT3","HT4","LT4","HT5","LT5"};int[] values={-12470,-2772139,-5983289,-7828075,-2258871,-5019600,-10134663,-10134663,-10134663,-10134663};for(int i=0;i<keys.length;i++)colors.put(keys[i],values[i]);}
        private Settings copy(){Settings s=new Settings();s.tierDisplayMode=tierDisplayMode;s.shownStatistic=shownStatistic;s.mcTiersFormat=mcTiersFormat;s.suffix=suffix;s.separateNametag=separateNametag;s.showRetired=showRetired;s.showGmIcons=showGmIcons;s.showRegion=showRegion;s.switchTierSource=switchTierSource;s.switchGameMode=switchGameMode;s.colors.clear();s.colors.putAll(colors);return s;}
    }
    /** Arbitrary existing native style metadata is retained on untouched nameplate nodes. */
    public record Text(String content,Integer rgb,Object nativeStyle,List<Text> children) {
        public Text {Objects.requireNonNull(content);children=List.copyOf(children);if(rgb!=null)rgb&=0xFFFFFF;}
        public static Text text(String s,int color){return new Text(s,color,null,List.of());}
        public static Text text(String s){return new Text(s,null,null,List.of());}
        public static Text empty(){return text("");}
        public Text append(Text child){List<Text> out=new ArrayList<>(children);out.add(Objects.requireNonNull(child));return new Text(content,rgb,nativeStyle,out);}
        public String plain(){StringBuilder out=new StringBuilder(content);for(Text child:children)out.append(child.plain());return out.toString();}
    }
    public record Player(UUID id,String name,boolean self,boolean dummySelf,boolean dummyMannequin,String teamName) {}
    public static final class NametagEvent {
        public boolean cancelled;public final Player player;public final List<Text> lines;private Text current;
        public NametagEvent(Player player,List<Text> lines,Text current){this.player=player;this.lines=Objects.requireNonNull(lines);this.current=current;}
        public Text name(){return lines.isEmpty()?null:current==null?lines.get(0):current;}
        private void replace(Text value){if(!lines.isEmpty()){int i=Math.max(0,lines.indexOf(name()));lines.set(i,value);current=value;}}
    }
    public static final class MultiLineEvent {
        public boolean cancelled;public final boolean worldPresent;public final Player player;public final List<Text> lines;public final List<Text> separate=new ArrayList<>();
        public MultiLineEvent(boolean worldPresent,Player player,List<Text> lines){this.worldPresent=worldPresent;this.player=player;this.lines=Objects.requireNonNull(lines);}
    }
    public record UiPolicy(boolean showTierTestsHint,boolean hideGameModeOptions,boolean hideMcTiersFormat,
                           boolean hideSuffix,boolean hideRetired,boolean sourceKeyBound,boolean colorsBound) {}
    public record LocalMessage(int deleteId,Text body) {}
    private final int version;private final Metadata metadata;private final EnumMap<Source,Provider> providers;
    private final List<Source> sources;private final LongSupplier clock;private final Runnable refreshOptions;
    private Settings settings=new Settings();private boolean enabled;private Source storedSource=Source.MCTIERS_COM;
    private Mode mode;private Phase phase=Phase.CONSTRUCTOR;private final Map<Source,String> modeBySource=new HashMap<>();
    private record Cached(Text value,long accessed) {}
    private final LinkedHashMap<UUID,Cached> display=new LinkedHashMap<>(35,0.75F,true);
    private int messageId;
    public TierTagger(int version,Metadata metadata,Map<Source,Provider> providers,LongSupplier clock,Runnable refreshOptions){
        this.version=version;this.metadata=Objects.requireNonNull(metadata);this.providers=new EnumMap<>(Source.class);this.providers.putAll(providers);this.clock=Objects.requireNonNull(clock);this.refreshOptions=Objects.requireNonNull(refreshOptions,"options refresh service");sources=version==1?List.of(Source.TIERTESTS):List.of(Source.values());for(Source s:sources)Objects.requireNonNull(this.providers.get(s),"provider "+s);mode=provider().modes().stream().findFirst().orElse(Mode.NONE);
    }
    public Settings settings(){return settings.copy();}
    public void configure(Consumer<Settings> edit){Settings next=settings.copy();edit.accept(next);Objects.requireNonNull(next.tierDisplayMode);Objects.requireNonNull(next.shownStatistic);boolean colorsOnly=next.tierDisplayMode==settings.tierDisplayMode&&next.shownStatistic==settings.shownStatistic&&next.mcTiersFormat==settings.mcTiersFormat&&next.suffix==settings.suffix&&next.separateNametag==settings.separateNametag&&next.showRetired==settings.showRetired&&next.showGmIcons==settings.showGmIcons&&next.showRegion==settings.showRegion;settings=next;if(!colorsOnly||version>1)invalidateDisplay();}
    public Source source(){return version==1?Source.TIERTESTS:storedSource;}
    public Mode mode(){return mode;}
    public Provider provider(){return providers.get(source());}
    public List<Source> sources(){return sources;}
    public void setEnabled(boolean enabled){this.enabled=enabled;for(Source source:sources){Provider p=providers.get(source);p.clearTasks();if(enabled)p.modes();}}
    public boolean enabled(){return enabled;}
    public void phase(Phase next){phase=next;if(next==Phase.LOADED_CONFIG)setSource(source());}
    public void setSource(Source value){
        Objects.requireNonNull(value);if(phase.ordinal()<=Phase.LOADING_CONFIG.ordinal()){storedSource=value;return;}
        modeBySource.put(source(),mode.apiName());storedSource=value;
        setMode(provider().modes().stream().findFirst().orElse(Mode.NONE));
        if(phase==Phase.COMPLETE)refreshOptions.run();
        String remembered=modeBySource.get(value);if(remembered!=null)provider().find(remembered).ifPresent(this::setMode);
        clearTasks();invalidateDisplay();
    }
    public void setMode(Mode value){mode=Objects.requireNonNull(value);clearTasks();invalidateDisplay();}
    private void clearTasks(){for(Source s:sources)providers.get(s).clearTasks();}
    public void invalidateDisplay(){display.clear();}
    public void resetSettingsLifecycle(){invalidateDisplay();}
    public void clearCaches(){for(Source s:sources)providers.get(s).clearCache();invalidateDisplay();}
    public void worldReset(){clearCaches();}
    public void pump(){for(Source s:sources)providers.get(s).pump();}
    public int displayCacheSize(){return display.size();}
    public UiPolicy uiPolicy(){return new UiPolicy(version<=1,settings.shownStatistic==Statistic.RANK,source()!=Source.TIERTESTS,settings.separateNametag,settings.shownStatistic==Statistic.RANK||source()==Source.TIERTESTS,version>1,version>1);}
    public boolean effectiveSuffix(){return settings.suffix&&!settings.separateNametag;}
    public static String tierText(int tier,int pos){return (pos==0?"H":"L")+"T"+tier;}
    public int tierColor(int tier,int pos){
        if(tier==-1||pos==-1)return 16777215;
        if(version<=1)return switch(tier){case 1->0xFFFF55;case 2->pos==0?0xFFFFFF:0xAAAAAA;case 3->0xFFAA00;case 4,5->0x555555;default->0;};
        return settings.colors.getOrDefault(tierText(tier,pos),-1);
    }
    /** C_04826.m_26210/12; native player-type and team-name facts are explicit fields. */
    public static boolean filtered(Player p,boolean hypixel){
        if(p.self)return false;if(p.teamName!=null&&(p.teamName.contains("npc")||p.teamName.startsWith("CIT-")))return true;
        if(p.id.version()!=4&&!(hypixel&&p.id.version()==1))return true;
        return p.name.contains(" ")||p.name.isBlank()||p.name.contains("\u00a7");
    }
    public Text decoration(Player player,boolean hypixel){
        if(player==null||!enabled||filtered(player,hypixel))return null;
        long now=clock.getAsLong();Cached cached=display.get(player.id);if(cached!=null){if(now-cached.accessed<120000){display.put(player.id,new Cached(cached.value,now));return cached.value;}display.remove(player.id);}
        Profile profile=provider().get(player.id);if(profile==null)return null;
        Text separator=settings.separateNametag?Text.empty():Text.text(" | ",11184810);Text tag;
        if(settings.shownStatistic==Statistic.RANK){
            if(profile.overall()==-1)return null;tag=Text.text("#"+profile.overall(),0xFFFFFF);
        }else{
            Ranking ranking=profile.rankings().get(mode);
            if(settings.tierDisplayMode==DisplayMode.HIGHEST_ALWAYS||settings.tierDisplayMode==DisplayMode.HIGHEST_FALLBACK&&ranking==null)ranking=profile.highest();
            if(ranking==null)return null;
            if(ranking.retired()&&settings.showRetired&&ranking.peakTier()!=-1&&ranking.peakPos()!=-1){tag=Text.text("R",0x1E2837).append(Text.text(tierText(ranking.peakTier(),ranking.peakPos()),tierColor(ranking.peakTier(),ranking.peakPos())));}
            else {String text=source()==Source.TIERTESTS&&!settings.mcTiersFormat?metadata.display(ranking):null;if(text==null)text=tierText(ranking.tier(),ranking.pos());tag=Text.text(text,tierColor(ranking.tier(),ranking.pos()));}
            if(settings.showGmIcons&&ranking.gameMode().icon()!=null)tag=Text.text(ranking.gameMode().icon()+" ",ranking.gameMode().color()).append(tag);
        }
        if(settings.showRegion&&profile.region()!=null)tag=tag.append(Text.text(" "+profile.region().name(),profile.region().color));
        tag=effectiveSuffix()?separator.append(tag):tag.append(separator);display.put(player.id,new Cached(tag,now));while(display.size()>100)display.remove(display.keySet().iterator().next());return tag;
    }
    private Text join(Text decoration,Text name){return effectiveSuffix()?Text.empty().append(name).append(decoration):Text.empty().append(decoration).append(name);}
    public void onNametag(NametagEvent event,boolean hypixel){
        if(event.cancelled||event.lines.isEmpty()||event.player==null||event.player.dummySelf||event.player.dummyMannequin)return;
        Text tag=decoration(event.player,hypixel);if(tag==null)return;if(settings.separateNametag)event.lines.add(tag);else event.replace(join(tag,event.name()));
    }
    /** Additional multi-line hook is registered only at MC_VERSION >= 16. */
    public void onMultiLine(MultiLineEvent event,boolean hypixel){
        if(version<16||!event.worldPresent||event.cancelled||event.player==null)return;
        Text tag=decoration(event.player,hypixel);if(tag==null)return;
        for(int i=0;i<event.lines.size();i++)if(event.lines.get(i).plain().contains(event.player.name)){if(settings.separateNametag)event.separate.add(tag);else event.lines.set(i,join(tag,event.lines.get(i)));return;}
    }
    /** Returns local UI message commands; caller captures or displays them, never sends network chat. */
    public Optional<LocalMessage> cycleSource(boolean playerPresent,Function<Source,String> sourceName){if(version<=1||sources.size()<=1)return Optional.empty();setSource(sources.get((sources.indexOf(source())+1)%sources.size()));return message(playerPresent,sourceName);}
    public Optional<LocalMessage> cycleMode(boolean playerPresent,Function<Source,String> sourceName){List<Mode> modes=provider().modes();if(modes.size()<=1)return Optional.empty();setMode(modes.get((modes.indexOf(mode)+1)%modes.size()));return message(playerPresent,sourceName);}
    private Optional<LocalMessage> message(boolean playerPresent,Function<Source,String> sourceName){if(!playerPresent)return Optional.empty();Text body=new Text("[TierTagger] Current mode: ",0xAAAAAA,null,List.of(Text.text(mode.niceName(),mode.color()),Text.text(" ("+sourceName.apply(source())+")")));return Optional.of(new LocalMessage(messageId,body));}
    public void recordMessageId(int id){messageId=id;}
    public List<Text> iconExamples(boolean playerPresent,String sourceName){if(!playerPresent)return List.of();List<Text> out=new ArrayList<>();for(Mode m:provider().modes())if(m.icon()!=null)out.add(Text.text(m.niceName()+": "+m.icon(),m.color()));if(!out.isEmpty())out.add(0,Text.text(sourceName+" icons:",5636095));return List.copyOf(out);}
    public List<Text> tierExamples(boolean playerPresent,String sourceName){if(!playerPresent)return List.of();List<Text> out=new ArrayList<>();if(source()==Source.TIERTESTS){metadata.formats().stream().sorted(Comparator.comparingInt(f->f.tier()*2+f.pos())).forEach(f->{int color=tierColor(f.tier(),f.pos());out.add(Text.text(tierText(f.tier(),f.pos()),color).append(Text.text(" (",0xAAAAAA)).append(Text.text(f.displayName(),color)).append(Text.text(")",0xAAAAAA)));});}else for(int t=1;t<=5;t++)for(int p=0;p<=1;p++)out.add(Text.text(tierText(t,p),tierColor(t,p)));if(!out.isEmpty())out.add(0,Text.text(sourceName+" tiers:",5636095));return List.copyOf(out);}
    public String debug(){return String.format("[TierTagger] Display cache: %s, %s",display.size(),provider().info());}
    public Map<String,Object> save(){Map<String,Object> out=new LinkedHashMap<>();out.put("tierSource",storedSource.name());out.put("gameMode",mode.apiName());out.put("tierDisplayMode",settings.tierDisplayMode.name());out.put("shownStatistic",settings.shownStatistic.name());out.put("mcTiersFormat",settings.mcTiersFormat);out.put("suffix",settings.suffix);out.put("separateNametag",settings.separateNametag);out.put("showGmIcons",settings.showGmIcons);out.put("showRegion",settings.showRegion);out.put("showRetired",settings.showRetired);out.put("switchTierSource",settings.switchTierSource);out.put("switchGameMode",settings.switchGameMode);settings.colors.forEach((k,v)->out.put("color"+k,v));if(!modeBySource.isEmpty()){Map<String,Object> remembered=new HashMap<>();modeBySource.forEach((k,v)->remembered.put(k.name(),v));out.put("modeBySource",remembered);}return out;}
    /** Config codecs use enum names and mode API names, not translated option IDs. */
    public void load(Map<String,Object> m){
        if(m.containsKey("tierSource")){Object v=m.get("tierSource");setSource(v instanceof Number?Source.values()[Json.integer(v)]:Source.valueOf(Json.string(v)));}
        modeBySource.clear();if(m.get("modeBySource") instanceof Map<?,?>)for(var e:Json.object(m.get("modeBySource")).entrySet()){Source s=Source.valueOf(e.getKey());if(sources.contains(s)&&Json.primitive(e.getValue()))modeBySource.put(s,Json.string(e.getValue()));}
        if(m.containsKey("gameMode"))setMode(provider().find(Json.string(m.get("gameMode"))).orElse(Mode.NONE));
        configure(s->{if(m.containsKey("tierDisplayMode"))s.tierDisplayMode=DisplayMode.valueOf(Json.string(m.get("tierDisplayMode")));if(m.containsKey("shownStatistic"))s.shownStatistic=Statistic.valueOf(Json.string(m.get("shownStatistic")));if(m.containsKey("mcTiersFormat"))s.mcTiersFormat=Json.bool(m.get("mcTiersFormat"));if(m.containsKey("suffix"))s.suffix=Json.bool(m.get("suffix"));if(m.containsKey("separateNametag"))s.separateNametag=Json.bool(m.get("separateNametag"));if(m.containsKey("showGmIcons"))s.showGmIcons=Json.bool(m.get("showGmIcons"));if(m.containsKey("showRegion"))s.showRegion=Json.bool(m.get("showRegion"));if(m.containsKey("showRetired"))s.showRetired=Json.bool(m.get("showRetired"));if(m.containsKey("switchTierSource"))s.switchTierSource=Json.string(m.get("switchTierSource"));if(m.containsKey("switchGameMode"))s.switchGameMode=Json.string(m.get("switchGameMode"));for(String k:s.colors.keySet())if(m.containsKey("color"+k))s.colors.put(k,Json.integer(m.get("color"+k)));});
    }
}
