package dev.lunarmodules.modules.overlaymod;

import java.util.*;
import java.util.concurrent.CompletionStage;
import java.util.function.Consumer;

/** Portable OverlayMod plus its entire recovered texture-processor closure. */
public final class OverlayMod implements AutoCloseable {
    public static final String ID = "OVERLAY_MOD", BARRIER_TEXTURE = "lunar:barrier_outline";
    public enum Glint { ALL, INVENTORY_ONLY, NONE;
        public String id() { return switch(this) {case ALL -> "all"; case INVENTORY_ONLY -> "inventoryOnly"; case NONE -> "none";}; }
    }
    public enum PortalPolicy { ALWAYS("Always","always"), SKYBLOCK_ONLY("Skyblock Only","skyBlockOnly"), NEVER("Never","never");
        private final String id,translationKey;
        PortalPolicy(String id,String translationKey){this.id=id;this.translationKey=translationKey;}
        public String id(){return id;}
        public String translationKey(){return translationKey;}
    }
    public enum Armor { HELMET, CHEST, LEGGINGS, BOOTS }
    public record Wearer(boolean player, boolean self) {}
    public record Translation(float x, float y, float z) {}
    public record CtmTile(TextureOutlines.Method method, int index) {}
    /** OptiFine metadata is version-owned; the mask lookup itself is portable. */
    public interface ConnectedTextures { Optional<CtmTile> tile(String imageName, String resourcePath); }
    /** Actual atlas upload/chunk invalidation/main-thread submission are native boundaries. */
    public interface Services {
        void updateTextures(Set<String> normalizedTextureNames);
        void reloadChunks();
        void submit(Runnable task);
        boolean clearTurboEntityCacheRequired();
        void clearTurboEntityCache();
        void warning(String message);
    }
    public interface MigrationUi {
        void showConfirmation(String translationKey, Consumer<Boolean> answer);
        void openOverlaySettings();
        void displayNoScreen();
        void restorePreviousScreen();
    }
    public static final class Option<T> {
        public final String key;
        public final T defaultValue, minimum, maximum;
        private T value;
        private final List<Runnable> callbacks = new ArrayList<>();
        Option(String key, T value, T minimum, T maximum) {this.key=key;this.value=value;this.defaultValue=value;this.minimum=minimum;this.maximum=maximum;}
        public T get() { return value; }
        public void set(T value) {
            Objects.requireNonNull(value);
            if (minimum instanceof Number && value instanceof Number number) {
                double n=number.doubleValue();
                if (!Double.isFinite(n) || n < ((Number)minimum).doubleValue() || n > ((Number)maximum).doubleValue()) throw new IllegalArgumentException(key);
            }
            if (!Objects.equals(this.value,value)) {this.value=value;for(Runnable callback:List.copyOf(callbacks))callback.run();}
        }
        void changed(Runnable callback) { callbacks.add(callback); }
    }
    public static final class Settings {
        private final Map<String,Option<?>> all = new LinkedHashMap<>();
        private <T> Option<T> option(String key,T value,T min,T max) {Option<T> o=new Option<>(key,value,min,max);all.put(key,o);return o;}
        private Option<Boolean> bool(String key,boolean value) {return option(key,value,null,null);}
        private Option<Float> scalar(String key,float value,float min,float max){return option(key,value,min,max);}
        private Option<Integer> thickness(String key){return option(key,1,1,3);}
        private Option<Integer> color(String key,int color){return option(key,color,null,null);}
        public final Option<Boolean> clearGlass=bool("clearGlass",false), clearColoredGlass=bool("clearColoredGlass",false), clearGlassOutline=bool("clearGlassOutline",false);
        public final Option<Float> clearGlassTransparency=scalar("clearGlassTransparency",0,0,1), clearGlassOutlineTransparency=scalar("clearGlassOutlineTransparency",1,0,1);
        public final Option<Integer> clearGlassOutlineThickness=thickness("clearGlassOutlineThickness");
        public final Option<Glint> glint=option("glint",Glint.ALL,null,null);
        public final Option<Boolean> hideFoliage=bool("hideFoliage",false), boldString=bool("boldString",false), coloredString=bool("coloredString",false);
        public final Option<Integer> stringColor=color("stringColor",-65536);
        public final Option<Float> fireHeight=scalar("fireHeight",1,0,2), shieldHeight=scalar("shieldHeight",1,0,2);
        public final Option<Boolean> minimalViewBobbing=bool("minimalViewBobbing",false), groundArrows=bool("groundArrows",true), stuckArrows=bool("stuckArrows",true), hideSkulls=bool("hideSkulls",false);
        public final Option<Boolean> hideHelmet=bool("hideHelmet",false), hideChest=bool("hideChest",false), hideLeggings=bool("hideLeggings",false), hideBoots=bool("hideBoots",false), selfOnly=bool("selfOnly",true);
        public final Option<PortalPolicy> hideEndportals=option("hideEndportals",PortalPolicy.NEVER,null,null);
        public final Option<Boolean> entityShadow=bool("entityShadow",true);
        public final Option<Float> pumpkinOverlay=scalar("pumpkinOverlay",1,0,1), spyglassOverlay=scalar("spyglassOverlay",1,0,1), frostOverlay=scalar("frostOverlay",1,0,1);
        public final Option<Boolean> powderedSnowOutline=bool("powderedSnowOutline",false), oreOutlines=bool("oreOutlines",false), smartOutlineColors=bool("smartOutlineColors",true), shinyOreOutlines=bool("shinyOreOutlines",true);
        public final Option<Integer> oreOutlineThickness=thickness("oreOutlineThickness");
        public final Option<Boolean> diamondOreOutline=bool("diamondOreOutline",true), goldOreOutline=bool("goldOreOutline",true), ironOreOutline=bool("ironOreOutline",true), lapisOreOutline=bool("lapisOreOutline",true), redstoneOreOutline=bool("redstoneOreOutline",true), emeraldOreOutline=bool("emeraldOreOutline",true), coalOreOutline=bool("coalOreOutline",true), copperOreOutline=bool("copperOreOutline",true), netherQuartzOreOutline=bool("netherQuartzOreOutline",true), netherGoldOreOutline=bool("netherGoldOreOutline",true), ancientDebrisOutline=bool("ancientDebrisOutline",true);
        public final Option<Boolean> overrideXpOrbColor=bool("overrideXpOrbColor",false), headlessHorses=bool("headlessHorses",false), customFishingLine=bool("customFishingLine",false);
        public final Option<Integer> xpOrbColor=color("xpOrbColor",-2130706433), fishingLineColor=color("fishingLineColor",-16777216);
        public final Option<Float> fishingLineThickness=scalar("fishingLineThickness",1,0.5f,3);
        public final Option<Boolean> disableDeathAnimation=bool("disableDeathAnimation",false), disableDamageOverlay=bool("disableDamageOverlay",false), disableFireOverlay=bool("disableFireOverlay",false), barrierOutlines=bool("barrierOutlines",false);
        public final Option<Integer> barrierOutlineColor=color("barrierOutlineColor",-1073807360), barrierOutlineThickness=thickness("barrierOutlineThickness");
        public Map<String,Option<?>> options() {return Collections.unmodifiableMap(all);}
        /** Flat option payload; the coordinator owns the surrounding profile/config document. */
        public Map<String,Object> save(){Map<String,Object> values=new LinkedHashMap<>();all.forEach((key,o)->values.put(key,o.get() instanceof Glint g?g.id():o.get() instanceof PortalPolicy p?p.id():o.get()));return values;}
        public void load(Map<String,?> values){all.forEach((key,o)->{Object v=values.get(key);if(v!=null)loadOption(o,v);});}
        private static <T> void loadOption(Option<T> option,Object input){
            Object value=input;
            if(option.defaultValue instanceof Glint){value=null;for(Glint g:Glint.values())if(g.id().equals(input))value=g;}
            else if(option.defaultValue instanceof PortalPolicy){value=null;for(PortalPolicy p:PortalPolicy.values())if(p.id().equals(input))value=p;}
            else if(option.defaultValue instanceof Float&&input instanceof Number n)value=n.floatValue();
            else if(option.defaultValue instanceof Integer&&input instanceof Number n)value=n.intValue();
            if(value!=null&&option.defaultValue.getClass().isInstance(value)){
                @SuppressWarnings("unchecked") T typed=(T)value;option.set(typed);
            }
        }
    }
    private abstract class Processor implements TextureProcessorRegistry.Processor {
        final Option<Boolean> toggle; final String texture;
        Processor(Option<Boolean> toggle,String texture) {this.toggle=toggle;this.texture=texture;processors.add(this);toggle.changed(()->{if(enabled)updateState();});}
        boolean active(){return enabled && toggle.get();}
        void updateState(){unregister(this);if(active())register(texture,this);}
        public abstract void process(TextureImage image);
    }
    public final Settings settings = new Settings();
    private final int versionCode;
    private final Services services;
    private final ConnectedTextures connectedTextures;
    private final List<Processor> processors=new ArrayList<>(), ores=new ArrayList<>();
    private final TextureProcessorRegistry registry;
    private final Set<Processor> pending=new HashSet<>();
    private final Processor glass, string, barrier;
    private boolean enabled, reloadPending, sourceFlag;
    private int delay;
    public OverlayMod(int sourceVersionCode,Services services,ConnectedTextures connectedTextures) {
        this.versionCode=sourceVersionCode;this.services=Objects.requireNonNull(services);this.connectedTextures=Objects.requireNonNull(connectedTextures);
        registry=new TextureProcessorRegistry(sourceVersionCode);registry.install(services::updateTextures);
        glass=new Processor(settings.clearGlass,"block/glass") {
            @Override void updateState(){
                super.updateState();if(!active())return;
                register("block/glass_pane_top",this);
                if(versionCode>=8)register("block/tinted_glass",this);
                if(settings.clearColoredGlass.get()) {
                    for(String color:List.of("white","orange","magenta","light_blue","yellow","lime","pink","gray","silver","cyan","purple","blue","brown","green","red","black"))registerGlassColor(color,this);
                    if(versionCode>=6)registerGlassColor("light_gray",this);
                }
            }
            @Override public void process(TextureImage image){processGlass(image);}
        };
        string=new Processor(settings.coloredString,versionCode>5?"block/tripwire":"blocks/trip_wire") {
            @Override public void process(TextureImage image){
                int color=settings.stringColor.get();float alpha=(color>>>24)/255.0f;
                for(int i=0;i<image.width()*image.height();i++) {
                    int x=i%image.width(),y=i/image.width(),old=image.get(x,y);
                    if(!settings.boldString.get() && alpha*((old>>>24)/255.0f)<=0)continue;
                    image.set(x,y,TextureOutlines.sourceOver(old,color));
                }
            }
        };
        if(versionCode>=8)new Processor(settings.powderedSnowOutline,"block/powder_snow") {
            @Override public void process(TextureImage image){TextureOutlines.outline(image,1,-3608326,edgeMask(image),false);}
        };
        ore(settings.diamondOreOutline,"diamond_ore",-9898524,true);
        ore(settings.goldOreOutline,"gold_ore",-596911,true);
        ore(settings.ironOreOutline,"iron_ore",-2511472,true);
        ore(settings.lapisOreOutline,"lapis_ore",-10911263,true);
        ore(settings.redstoneOreOutline,"redstone_ore",-261888,true);
        ore(settings.emeraldOreOutline,"emerald_ore",-14353558,true);
        ore(settings.coalOreOutline,"coal_ore",-13224394,true);
        if(versionCode>=8)ore(settings.copperOreOutline,"copper_ore",-3905962,true);
        ore(settings.netherQuartzOreOutline,versionCode<=5?"quartz_ore":"nether_quartz_ore",-3160651,false);
        if(versionCode>=6) {ore(settings.netherGoldOreOutline,"nether_gold_ore",-596911,false);ore(settings.ancientDebrisOutline,"ancient_debris_side",-5599611,false);}
        barrier=new Processor(settings.barrierOutlines,BARRIER_TEXTURE) {
            @Override public void process(TextureImage image){TextureOutlines.outline(image,settings.barrierOutlineThickness.get(),settings.barrierOutlineColor.get(),240,false);}
        };
        settings.clearColoredGlass.changed(glass::updateState);
        settings.clearGlassTransparency.changed(()->schedule(List.of(glass),false,true));
        settings.clearGlassOutline.changed(()->schedule(List.of(glass),false,false));
        settings.clearGlassOutlineThickness.changed(()->schedule(List.of(glass),false,true));
        settings.clearGlassOutlineTransparency.changed(()->schedule(List.of(glass),false,true));
        settings.oreOutlines.changed(()->ores.forEach(Processor::updateState));
        settings.oreOutlineThickness.changed(()->schedule(ores,false,true));
        settings.smartOutlineColors.changed(()->schedule(ores,false,false));
        settings.shinyOreOutlines.changed(()->schedule(ores,false,false));
        settings.stringColor.changed(()->schedule(List.of(string),false,true));
        settings.boldString.changed(()->schedule(List.of(string),false,false));
        settings.hideFoliage.changed(services::reloadChunks);
        settings.barrierOutlines.changed(services::reloadChunks);
        settings.barrierOutlineThickness.changed(()->schedule(List.of(barrier),true,true));
        settings.barrierOutlineColor.changed(()->schedule(List.of(barrier),true,true));
        settings.groundArrows.changed(()->{if(services.clearTurboEntityCacheRequired())services.clearTurboEntityCache();});
    }
    public boolean isEnabled(){return enabled;}
    public void setEnabled(boolean enabled){if(this.enabled!=enabled){this.enabled=enabled;processors.forEach(Processor::updateState);services.reloadChunks();}}
    public boolean available(boolean sourceRestrictionFlag){return !sourceRestrictionFlag;}
    public static boolean migrationOption(String key){return key.endsWith("Outline");}
    public void showMigration(MigrationUi ui){ui.showConfirmation("overlayModMigration",accepted->{if(accepted)ui.openOverlaySettings();ui.displayNoScreen();ui.restorePreviousScreen();});}
    private void registerGlassColor(String color,Processor p){
        register("block/"+(versionCode<=5?"glass_"+color:color+"_stained_glass"),p);
        register("block/"+(versionCode<=5?"glass_pane_top_"+color:color+"_stained_glass_pane_top"),p);
    }
    public static String normalize(String name,int versionCode){
        if(versionCode==0){int colon=name.indexOf(':');if(colon!=-1)name=name.substring(colon+1);return name.replace("blocks/","").replace("block/","").replace("items/","").replace("item/","");}
        if(!name.contains(":"))name="minecraft:"+name;
        return versionCode>5?name.replace("minecraft:blocks/","minecraft:block/").replace("minecraft:items/","minecraft:item/"):
            name.replace("minecraft:block/","minecraft:blocks/").replace("minecraft:item/","minecraft:items/");
    }
    private void register(String name,Processor p){registry.register(name,p,true);}
    private void unregister(Processor p){registry.unregister(p,true);}
    public Set<String> registeredTextures(){return registry.names();}
    /** Image supplier/loading/upload belongs to the atlas owner. Process in reverse registration order. */
    public boolean process(String registeredName,TextureImage image){return registry.process(registeredName,()->image);}
    public void renderBoundary(boolean sodiumPresent,boolean clientPresent,boolean levelRendererPresent){registry.renderBoundary(sodiumPresent,clientPresent,levelRendererPresent,services::reloadChunks);}
    private void schedule(Collection<Processor> entries,boolean reload,boolean slider){if(enabled){pending.addAll(entries);reloadPending|=reload;if(slider)delay=10;else if(delay<1)delay=1;}}
    public int pendingTicks(){return delay;}
    public void tick(boolean sourceWorldPresent){
        if(sourceWorldPresent&&delay>0&&--delay==0){registry.updateProcessors(pending);pending.clear();if(reloadPending){reloadPending=false;services.reloadChunks();}}
    }
    /** C_04506 priority MIN_VALUE: successful completion then game-thread submission. */
    public void resourceReload(CompletionStage<?> future){future.thenRun(()->services.submit(()->schedule(processors,true,true)));}
    public int edgeMask(TextureImage image){String path=image.resourcePath().toLowerCase(Locale.ROOT);if(path.contains("ctm/")&&(path.contains("optifine")||path.contains("mcpatcher")))return connectedTextures.tile(image.name(),image.resourcePath()).map(t->TextureOutlines.mask(t.method(),t.index())).orElse(240);return 240;}
    private void processGlass(TextureImage image){
        int w=image.width(),h=image.height();
        if(w!=h&&h%w!=0){services.warning("[Overlay] Skipping glass texture "+image.resourcePath()+", invalid size "+w+"x"+h);return;}
        boolean outline=settings.clearGlassOutline.get();
        if(outline&&w<=4){services.warning("[Overlay] Skipping glass texture "+image.resourcePath()+" for outline, invalid size");outline=false;}
        if(outline&&image.name().contains("glass_pane_"))outline=false;
        float transparency=settings.clearGlassTransparency.get(),outlineAlpha=outline?settings.clearGlassOutlineTransparency.get():0;
        int thickness=outline?settings.clearGlassOutlineThickness.get():0,frames=h/w;
        do {
            int r=0,g=0,b=0,count=0,offset=(frames-1)*w;
            for(int i=0;i<w*w;i++){int x=i%w,y=i/w+offset,p=image.get(x,y),a=p>>>24;if(a>25){a=(int)(a*transparency);image.set(x,y,(a&255)<<24|p&0xffffff);if(outline){r+=TextureOutlines.brighten(p>>16&255);g+=TextureOutlines.brighten(p>>8&255);b+=TextureOutlines.brighten(p&255);count++;}}}
            if(outline){if(count==0)r=g=b=238;else{r=TextureOutlines.brighten(r/count);g=TextureOutlines.brighten(g/count);b=TextureOutlines.brighten(b/count);}int color=((int)(255.0f*outlineAlpha)&255)<<24|(r&255)<<16|(g&255)<<8|b&255;TextureOutlines.frame(image,frames-1,w,thickness,color,edgeMask(image),null);}
        }while(--frames>0);
    }
    private void ore(Option<Boolean> toggle,String oreName,int defaultColor,boolean deepslate){
        Processor processor=new Processor(toggle,"block/"+oreName){
            @Override boolean active(){return super.active()&&settings.oreOutlines.get();}
            @Override void updateState(){super.updateState();if(active()){if(deepslate&&versionCode>=8)register("block/deepslate_"+oreName,this);if(versionCode>=6&&oreName.equals("ancient_debris_side"))register("block/ancient_debris_top",this);}}
            @Override public void process(TextureImage image){
                int w=image.width(),h=image.height();
                if(w<=4){services.warning("[Overlay] Skipping ore texture "+image.resourcePath()+", size <=4");return;}
                if(w!=h&&h%w!=0){services.warning("[Overlay] Skipping ore texture "+image.resourcePath()+", invalid size "+w+"x"+h);return;}
                int thickness=settings.oreOutlineThickness.get();boolean shiny=settings.shinyOreOutlines.get();
                if(!settings.smartOutlineColors.get()){TextureOutlines.outline(image,thickness,defaultColor,edgeMask(image),shiny);return;}
                SeededShine noise=shiny?new SeededShine(image.name()):null;
                boolean nether=oreName.startsWith("nether_")||oreName.equals("quartz")||oreName.startsWith("ancient_debris");
                int frames=h/w;
                do{
                    int r=0,g=0,b=0,count=0,offset=(frames-1)*w;
                    for(int i=0;i<w*w;i++){int p=image.get(i%w,i/w+offset),pr=p>>16&255,pg=p>>8&255,pb=p&255;int mean=((nether?pr/2:pr)+pg+pb)/3;
                        boolean stone=mean<=165&&Math.abs((nether?pr/2:pr)-mean)<=15&&Math.abs(pg-mean)<=15&&Math.abs(pb-mean)<=15;
                        if(!stone){r+=TextureOutlines.brighten(pr);g+=TextureOutlines.brighten(pg);b+=TextureOutlines.brighten(pb);count++;}}
                    if(count==0){if(oreName.equals("coal_ore"))r=g=b=32;}else{r=TextureOutlines.brighten(r/count);g=TextureOutlines.brighten(g/count);b=TextureOutlines.brighten(b/count);}
                    int color=0xff000000|(r&255)<<16|(g&255)<<8|b&255;TextureOutlines.frame(image,frames-1,w,thickness,color,edgeMask(image),noise);
                }while(--frames>0);
            }
        };ores.add(processor);
    }
    public Glint glint(){return enabled?settings.glint.get():Glint.ALL;}
    public boolean cancelGlint(boolean gui){return enabled&&(settings.glint.get()==Glint.NONE||settings.glint.get()==Glint.INVENTORY_ONLY&&!gui);}
    public boolean cancelDeathAnimation(boolean living,float deathTime){return enabled&&settings.disableDeathAnimation.get()&&living&&deathTime>0;}
    public Translation shieldTranslation(boolean firstPerson,boolean sourceShieldIdentity){return enabled&&firstPerson&&sourceShieldIdentity?new Translation(0,settings.shieldHeight.get()-1.0f,0):new Translation(0,0,0);}
    public boolean hideFoliage(){return enabled&&settings.hideFoliage.get();}
    public float fireHeight(){return enabled?settings.fireHeight.get():1.0f;}
    public boolean overrideXpOrbColor(){return enabled&&settings.overrideXpOrbColor.get();}
    public boolean headlessHorses(int thirdPersonView){return enabled&&settings.headlessHorses.get()&&thirdPersonView==0;}
    public boolean customFishingLine(){return enabled&&settings.customFishingLine.get();}
    public float fishingLineWidth(int displayWidth){return settings.fishingLineThickness.get()*displayWidth/1920.0f*2.5f;}
    public boolean disableDamageOverlay(){return enabled&&settings.disableDamageOverlay.get();}
    public boolean disableFireOverlay(){return enabled&&settings.disableFireOverlay.get();}
    public boolean entityShadow(){return !enabled||settings.entityShadow.get();}
    public boolean clearGlass(){return enabled&&settings.clearGlass.get();}
    public boolean clearColoredGlass(){return clearGlass()&&settings.clearColoredGlass.get();}
    public boolean hideSkulls(){return enabled&&settings.hideSkulls.get();}
    public boolean hideEndportals(boolean skyblock){return enabled&&(settings.hideEndportals.get()==PortalPolicy.ALWAYS||settings.hideEndportals.get()==PortalPolicy.SKYBLOCK_ONLY&&skyblock);}
    public boolean hideArmor(Armor armor,Wearer wearer){boolean hidden=switch(armor){case HELMET->settings.hideHelmet.get();case CHEST->settings.hideChest.get();case LEGGINGS->settings.hideLeggings.get();case BOOTS->settings.hideBoots.get();};return enabled&&hidden&&(wearer==null||!settings.selfOnly.get()||wearer.player()&&wearer.self());}
    public boolean stuckArrows(){return !enabled||settings.stuckArrows.get();}
    public boolean groundArrows(){return !enabled||settings.groundArrows.get();}
    public boolean minimalViewBobbing(){return enabled&&settings.minimalViewBobbing.get();}
    public boolean barrierOutlines(){return enabled&&settings.barrierOutlines.get();}
    public boolean sourceFlag(){return sourceFlag;}
    public void sourceFlag(boolean value){sourceFlag=value;}
    /** Recovered disable removes this module's atlas processors and requests restoration. */
    @Override public void close(){setEnabled(false);}
}
