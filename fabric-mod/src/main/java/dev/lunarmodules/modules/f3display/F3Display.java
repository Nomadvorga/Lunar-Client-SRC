package dev.lunarmodules.modules.f3display;

import dev.lunarmodules.api.HudCanvas;
import dev.lunarmodules.core.Anchor;
import dev.lunarmodules.core.HudPlacement;
import dev.lunarmodules.core.HudColor;
import java.awt.Color;
import java.util.*;
import static dev.lunarmodules.modules.f3display.DebugProvider.*;

/** Source-derived configurable F3 children, two-pass painting, debug state and animation. */
public final class F3Display {
    public static final String ID="F3_DISPLAY";
    public enum Alignment { LEFT("alignLeft"), CENTER("alignCenter"), RIGHT("alignRight");public final String id;Alignment(String id){this.id=id;} }
    public enum Element {
        MINECRAFT_VERSION("Minecraft Version",true),FPS("FPS",true),POSITION("Position",false),CHUNK_POSITION("Chunk Position",false),BIOME("Biome",false),
        ENTITIES("Entity Count",true),PARTICLES("Particle Count",true),DAY("Day",false),LIGHT_LEVEL("Light Level",false),SOUNDS("Sound Count",false),
        BANDWIDTH("Bandwidth",true),SERVER_INFO("Server Info",true),POST_EFFECT("Post Effect",false),TARGET_BLOCK("Targeted Block",false),TARGET_FLUID("Targeted Fluid",false),
        TARGET_ENTITY("Targeted Entity",false),RENDER_DISTANCE("Render Distance",true),GPU_UTILIZATION("GPU Utilization",true),MEMORY_USAGE("Memory Usage",true),
        HARDWARE_INFO("System Specs",true),LUNAR_DEBUG("Lunar Debug",true),PIE_CHART("Profiler Pie Chart",false),PING_CHART("Ping Chart",true),RAM_CHART("RAM Chart",true),
        FPS_CHART("FPS Chart",true),GPU_CHART("GPU Chart",true),BANDWIDTH_CHART("Bandwidth Chart",true);
        public final String display;public final boolean reduced;
        Element(String display,boolean reduced){this.display=display;this.reduced=reduced;}
        public String id(){return name().toLowerCase(Locale.ROOT);}
        public boolean allowed(boolean restricted,boolean preview){return !restricted||reduced||(this==PIE_CHART&&preview);}
        public static Optional<Element> fromId(String id){return Arrays.stream(values()).filter(e->e.id().equals(id)).findFirst();}
    }
    public static final class DisplayOptions {
        public boolean textShadow=true,background;
        public int backgroundColor=1426063360,labelColor=-1,valueColor=-1;
        public HudColor backgroundColorEffect,labelColorEffect,valueColorEffect;
        public int background(){return backgroundColorEffect==null?backgroundColor:backgroundColorEffect.at(0);}
        public int label(){return labelColorEffect==null?labelColor:labelColorEffect.at(0);}
        public int value(){return valueColorEffect==null?valueColor:valueColorEffect.at(0);}
        public void matchColors(){Color c=new Color(labelColor);float[] h=Color.RGBtoHSB(c.getRed(),c.getGreen(),c.getBlue(),null);valueColor=Color.HSBtoRGB(h[0]+.03f,h[1]*.625f,Math.min(1,h[2]*1.176f));}
    }
    public static final class Settings {
        public boolean enabled,onlyMoversInF3=true;
        public double enterAnimationDuration=.25,exitAnimationDuration=.05;
        public final DisplayOptions globalDisplayOptions=new DisplayOptions();
    }
    public static final class Child {
        public final String id;
        public String name="New Module";
        public boolean enabled=true,alwaysShow,autoAlign=true,overrideDisplayOptions=true;
        public Alignment alignment=Alignment.LEFT;
        public final EnumSet<Element> elements=EnumSet.noneOf(Element.class);
        public final DisplayOptions display=new DisplayOptions();
        public boolean showClientBrand,showWorldName=true,showRegionFile,showProperties=true,showTags,
            fluidShowProperties=true,fluidShowTags,showEmpty,showSimulationDistance=true,showMood,showGlobalPercent=true,useCustomColor,alignToMaxRam=true,
            showLunarResources=true,showLunarTurbo=true,showLunarJIT=true;
        public float x,y,scale=1;
        public Anchor anchor=Anchor.TOP_LEFT;
        private float width,height,extent;
        private boolean visible;
        private long animationStart,animationDuration;
        private boolean animationStarted;
        public Child(String id){this.id=Objects.requireNonNull(id);}
        public float width(){return width;}public float height(){return height;}
        public boolean debugVisible(){return visible;}
    }
    public record Frame(int width,int height,int version,boolean debug,boolean preview,boolean reduced,long now,float partialTick,float scaleDivisor,double positionGridFactor) {
        public Frame(int width,int height,int version,boolean debug,boolean preview,boolean reduced,long now,float partialTick){this(width,height,version,debug,preview,reduced,now,partialTick,1,0);}
        public Frame { if(!(scaleDivisor>0)||!Float.isFinite(scaleDivisor))throw new IllegalArgumentException("scale divisor"); }
    }
    /** Primitive adapters are required for the original pie and histogram bridge calls. */
    public interface DebugCanvas extends HudCanvas {
        void pie(float centerX,float centerY,float radius,double[] percentages,int[] palette,Integer customFirstColor);
        void histogram(int x,float y,int barWidth,int height,int color,int[] chronologicalValues,int maximum);
    }
    public record Layout(String id,float x,float y,float scale,float width,float height,Alignment alignment) {}
    public record ChartDemand(boolean pie,boolean ping,boolean ram,boolean fps,boolean gpu) {}
    private sealed interface Content permits TextRow,PieContent,GraphContent {}
    private record TextRow(boolean labelFirst,List<String> parts) implements Content {}
    private record PieContent(boolean custom,List<Pie> values) implements Content {}
    private record GraphContent(ChartHistory history,String unavailable) implements Content {}
    private record Prepared(Child child,Layout layout,List<Content> content) {}
    public final Settings settings;
    private final LinkedHashMap<String,Child> children=new LinkedHashMap<>();
    private final EnumMap<ChartHistory.Kind,ChartHistory> histories=new EnumMap<>(ChartHistory.Kind.class);
    private List<Pie> retainedPie=List.of();
    private ChartDemand demand=new ChartDemand(false,false,false,false,false);
    private final int version;
    public F3Display(int version){this(new Settings(),version);}
    public F3Display(Settings settings,int version){this.settings=Objects.requireNonNull(settings);this.version=version;for(ChartHistory.Kind kind:ChartHistory.Kind.values())histories.put(kind,new ChartHistory(kind,version));}
    public List<Child> children(){return List.copyOf(children.values());}
    public boolean add(Child c){return children.putIfAbsent(c.id,c)==null;}
    public void remove(String id){children.remove(id);updateDemand();}
    public ChartHistory history(ChartHistory.Kind kind){return histories.get(kind);}
    public ChartDemand demand(){return demand;}
    public boolean capturesPie(){return settings.enabled&&demand.pie;}
    public boolean capturesPing(){return version>=19&&settings.enabled&&demand.ping;}
    public boolean capturesGpu(){return settings.enabled&&demand.gpu;}
    public void ping(int value){history(ChartHistory.Kind.PING).append(value);}
    public void packetBytes(int count){history(ChartHistory.Kind.BANDWIDTH).addBytes(count);}
    /** Mirrors the load guard: a present addedDefaultModules key suppresses installation even if false. */
    public void loadChildren(List<Child> restored,boolean hasAddedDefaultModules){children.clear();for(Child c:restored)add(c);if(!hasAddedDefaultModules&&children.isEmpty())installDefaults();updateDemand();}
    public void reset(){children.clear();installDefaults();updateDemand();}
    public Child addModule(long now){String id="F3_MODULE_"+now;Child c=new Child(id);float h=new Random(id.hashCode()).nextFloat(1f);c.display.labelColor=Color.HSBtoRGB(h,.8f,.85f);c.display.valueColor=Color.HSBtoRGB(h+.03f,.5f,1);add(c);return c;}
    private void installDefaults() {
        defaults("game_info","Game Info",-1504700,0,Anchor.TOP_LEFT,Element.MINECRAFT_VERSION,Element.FPS,Element.SERVER_INFO);
        defaults("player_info","Player Info",-14036200,36,Anchor.TOP_LEFT,Element.BIOME,Element.POSITION,Element.LIGHT_LEVEL,Element.CHUNK_POSITION);
        defaults("world_info","World Info",-16742145,117,Anchor.TOP_LEFT,Element.ENTITIES,Element.SOUNDS,Element.PARTICLES,Element.DAY,Element.RENDER_DISTANCE);
        defaults("system_specs","System Specs",-7263271,0,Anchor.TOP_RIGHT,Element.GPU_UTILIZATION,Element.MEMORY_USAGE,Element.HARDWARE_INFO);
        defaults("target_info","Target Info",-284416,81,Anchor.TOP_RIGHT,Element.TARGET_BLOCK,Element.TARGET_FLUID,Element.TARGET_ENTITY);
        Child pie=defaults("pie_chart","Pie Chart",-9078785,-67.5f,Anchor.BOTTOM_RIGHT,Element.PIE_CHART);pie.scale=.5f;
    }
    private Child defaults(String id,String name,int color,float y,Anchor anchor,Element... elements){Child c=new Child("default_"+id);c.name=name;c.elements.addAll(Arrays.asList(elements));c.display.background=true;c.display.labelColor=color;c.display.matchColors();c.y=y;c.anchor=anchor;add(c);return c;}
    public boolean moverVisible(Child c,Frame f){return !settings.onlyMoversInF3||c.alwaysShow||f.debug;}
    public List<Layout> render(DebugCanvas canvas,DebugProvider provider,Frame frame) {
        validate(frame);if(!settings.enabled){retainedPie=List.of();for(Child c:children.values()){c.visible=false;c.animationStarted=false;}updateDemand();return List.of();}
        if(demand.fps)history(ChartHistory.Kind.FPS).frame(frame.now);
        Cache cache=new Cache(provider);List<Prepared> prepared=new ArrayList<>();
        for(Child c:children.values()) {
            if(!c.enabled)continue;
            boolean visible=frame.debug||c.alwaysShow;
            if(c.visible!=visible) {
                c.visible=visible;c.animationStarted=false;
                double seconds=visible?settings.enterAnimationDuration:settings.exitAnimationDuration;
                if(seconds>0) {
                    c.animationStart=frame.now;c.animationDuration=(long)(seconds*1000);c.animationStarted=true;
                    float[] dimensions=measure(canvas,content(c,cache,frame,true));c.width=dimensions[0];c.height=dimensions[1];
                    c.extent=horizontalMiddle(c.anchor)?c.height:c.width;
                }
            }
            boolean animating=c.animationStarted&&c.animationStart!=0&&c.animationStart+c.animationDuration-frame.now>0;
            if(!visible&&!animating&&!(frame.preview&&!settings.onlyMoversInF3))continue;
            float[] pos=origin(c,frame);float scale=c.scale/frame.scaleDivisor;
            if(animating) {
                long remaining=c.animationStart+c.animationDuration-frame.now;
                float t=(float)(c.animationDuration-remaining)/(float)c.animationDuration;
                if(!visible)t=1-t;t=(float)Math.pow(t,2);
                if(horizontalMiddle(c.anchor)){float endpoint=c.anchor==Anchor.TOP_CENTER?-c.extent:(float)frame.height/scale;pos[1]=(float)(endpoint+(double)t*((double)pos[1]-endpoint));}
                else {float endpoint=horizontalRight(c.anchor)?(float)frame.width/scale:-c.extent;pos[0]=(float)(endpoint+(double)t*((double)pos[0]-endpoint));}
            }
            prepared.add(new Prepared(c,new Layout(c.id,pos[0],pos[1],scale,c.width,c.height,alignment(c)),content(c,cache,frame,false)));
        }
        updateDemand();
        if(prepared.isEmpty()){retainedPie=List.of();return List.of();}
        // Original first paints backgrounds for all children, then all foregrounds.
        for(Prepared p:prepared)paintBackground(canvas,p,frame.preview);
        for(Prepared p:prepared)paintForeground(canvas,p,frame);
        return prepared.stream().map(p->new Layout(p.child.id,p.layout.x,p.layout.y,p.layout.scale,p.child.width,p.child.height,p.layout.alignment)).toList();
    }
    private void updateDemand() {
        boolean pie=false,ping=false,ram=false,fps=false,gpu=false;
        for(Child c:children.values())if(c.visible){pie|=c.elements.contains(Element.PIE_CHART);ping|=c.elements.contains(Element.PING_CHART);ram|=c.elements.contains(Element.RAM_CHART);fps|=c.elements.contains(Element.FPS_CHART);gpu|=c.elements.contains(Element.GPU_CHART);}
        if(fps&&!demand.fps)history(ChartHistory.Kind.FPS).resetFrameClock();demand=new ChartDemand(pie,ping,ram,fps,gpu);
    }
    private List<Content> content(Child child,Cache cache,Frame f,boolean measuring) {
        List<Content> out=new ArrayList<>();DebugProvider p=cache.provider;
        for(Element e:child.elements) {
            if(!measuring&&!e.allowed(f.reduced,f.preview)){if(f.preview)row(out,e.display+": ","Reduced");continue;}
            switch(e) {
                case MINECRAFT_VERSION->{row(out,"Minecraft ",p.minecraftVersion());if(child.showClientBrand)row(out,p.clientBrand());}
                case FPS->row(out,"FPS: ",Integer.toString(p.fps()));
                case POSITION->{Player a=cache.player();if(a!=null){row(out,"XYZ: ",decimal(a.x(),3)+"  "+decimal(a.y(),5)+"  "+decimal(a.z(),3));row(out,"Block: ",a.blockX()+" "+a.blockY()+" "+a.blockZ());row(out,"Facing: ",facing(a.yaw())+" "+axes(a.yaw())+" ("+decimal(wrap(a.yaw()),1)+" / "+decimal(wrap(a.pitch()),1)+")");if(child.showWorldName)row(out,"World: ",a.world());}}
                case CHUNK_POSITION->{Player a=cache.player();if(a!=null){int x=a.blockX()>>4,y=a.blockY()>>4,z=a.blockZ()>>4;String s=x+" "+y+" "+z;if(child.showRegionFile)s+=" ["+(x&31)+" "+(z&31)+" in r."+(x>>5)+"."+(z>>5)+".mca]";row(out,"Chunk: ",s);row(out,"Section Relative: ",(a.blockX()&15)+" "+(a.blockY()&15)+" "+(a.blockZ()&15));}}
                case BIOME->{Player a=cache.player();if(a!=null)row(out,"Biome: ",a.biome());}
                case ENTITIES->{Counts a=p.entities();if(a!=null)row(out,"Entities: ",a.rendered()+"/"+a.total());}
                case PARTICLES->row(out,"Particles: ",Integer.toString(p.particles()));
                case DAY->{Player a=cache.player();if(a!=null)row(out,"Day: ",Long.toString(a.worldTime()/24000));}
                case LIGHT_LEVEL->{Player a=cache.player();if(a!=null){int block=a.packedLight()>>4&15,sky=a.packedLight()>>20&15;row(out,"Client Light: ",Math.max(block,sky)+" ("+sky+" sky, "+block+" block)");}}
                case SOUNDS->{row(out,"Sounds: ",p.sounds());if(child.showMood){Player a=cache.player();if(a!=null)row(out,"Mood: ",Math.round(a.mood()*100)+"%");}}
                case SERVER_INFO->{Server a=p.server();if(a.listenerPresent())row(out,"Server: ",a.integrated()?"Integrated Server":a.brand()!=null&&!a.brand().isEmpty()?a.brand():null);}
                case POST_EFFECT->{String s=p.postEffect();row(out,"Post: ",s==null&&f.preview?"none":s);}
                case TARGET_BLOCK,TARGET_FLUID->targetRows(out,child,cache,f,e==Element.TARGET_FLUID);
                case TARGET_ENTITY->{if(cache.player()!=null){String s=f.preview?(f.version<=5?"Player":"minecraft:player"):p.targetEntity();row(out,"Target Entity: ",s);}}
                case RENDER_DISTANCE->{Distances a=p.distances();row(out,"Render Distance: ",Integer.toString(a.render()));if(child.showSimulationDistance)row(out,"Simulation Distance: ",Integer.toString(a.simulation()));}
                case GPU_UTILIZATION->{if(f.version>=12){float value=p.gpu();row(out,"GPU: ",value>100?"100%":Math.round(value)+"%");}else unavailable(out,"GPU: ","1.19",f.preview,measuring);}
                case MEMORY_USAGE->{Heap a=cache.heap();long used=a.total()-a.free();row(out,"RAM Usage: ",(int)(100L*used/a.maximum())+"%");row(out,used/1048576L+"/"+a.maximum()/1048576L+" MB");}
                case HARDWARE_INFO->{Hardware a=p.hardware();row(out,"Java ",a.javaVersion());row(out,"CPU: ",a.cpu());row(out,"Display: ",a.width()+"x"+a.height()+(f.version>=29?" ("+a.displayDevice()+")":""));if(f.version>=29){row(out,a.renderer());row(out,a.vendor()+" "+a.version());}}
                case LUNAR_DEBUG->{if(child.showLunarResources)lunarRows(out,p,LunarCategory.RESOURCES);if(child.showLunarTurbo){if(f.version>=8)lunarRows(out,p,LunarCategory.TURBO);else unavailable(out,"[LC Turbo Entities]: ","1.17",f.preview,measuring);}if(child.showLunarJIT)lunarRows(out,p,LunarCategory.JIT);}
                case PIE_CHART->{List<Pie> pie=f.preview?PREVIEW_PIE:cache.profiler();out.add(new PieContent(child.useCustomColor,pie));}
                case PING_CHART->out.add(new GraphContent(history(ChartHistory.Kind.PING),f.version<19?"1.20.2":null));
                case RAM_CHART->{Heap a=cache.heap();ChartHistory h=history(ChartHistory.Kind.RAM);h.sample(f.now,Math.toIntExact((a.total()-a.free())/1048576L));h.alignRam(child.alignToMaxRam,a.maximum());out.add(new GraphContent(h,null));}
                case FPS_CHART->out.add(new GraphContent(history(ChartHistory.Kind.FPS),null));
                case GPU_CHART->{ChartHistory h=history(ChartHistory.Kind.GPU);h.sample(f.now,(int)p.gpu());out.add(new GraphContent(h,f.version<12?"1.19":null));}
                case BANDWIDTH,BANDWIDTH_CHART->{ChartHistory h=history(ChartHistory.Kind.BANDWIDTH);h.bandwidth(f.now);if(e==Element.BANDWIDTH)row(out,"Bandwidth: ",h.format(h.latest()));else out.add(new GraphContent(h,null));}
            }
        }
        return List.copyOf(out);
    }
    private void targetRows(List<Content> out,Child c,Cache cache,Frame f,boolean fluid) {
        String label=fluid?"Target Fluid: ":"Target Block: ";
        if(f.preview){row(out,label,fluid?"0 101 0":"0 100 0");row(out,fluid?"minecraft:water":"minecraft:diamond_block");if(fluid&&f.version>=1&&c.fluidShowProperties)row(out,"level: ","0");return;}
        if(cache.player()==null)return;Target t=cache.target(fluid,f.partialTick,c.showEmpty,f.version);
        if(t==null||(fluid&&f.version<6&&!t.fluid()))return;
        row(out,label,t.x()+" "+t.y()+" "+t.z());row(out,t.registryName());
        if(f.version>=1&&(fluid?c.fluidShowProperties:c.showProperties))t.properties().forEach((k,v)->row(out,k+": ",v));
        if(f.version>=6&&(fluid?c.fluidShowTags:c.showTags))for(String tag:t.tags())row(out,"#"+tag);
    }
    private static void lunarRows(List<Content> out,DebugProvider p,LunarCategory category){for(Row r:p.lunar(category))row(out,r.label(),r.value());}
    private static void unavailable(List<Content> out,String label,String version,boolean preview,boolean measuring){if(preview&&!measuring)row(out,label,"Not Available < "+version);}
    private static void row(List<Content> out,String... parts){for(String s:parts)if(s==null)return;out.add(new TextRow(parts.length>1,List.of(parts)));}
    private float[] measure(HudCanvas canvas,List<Content> content){float w=0,h=0;for(Content c:content){if(c instanceof TextRow r){w=Math.max(w,canvas.textWidth(String.join("",r.parts)));h+=canvas.fontHeight();}else if(c instanceof PieContent){w=Math.max(w,150);h+=150;}else{w=Math.max(w,242);h+=52;}}return new float[]{w,h};}
    private DisplayOptions options(Child c){return c.overrideDisplayOptions?c.display:settings.globalDisplayOptions;}
    private void paintBackground(DebugCanvas canvas,Prepared p,boolean preview) {
        DisplayOptions o=options(p.child);if(!o.background)return;Layout l=p.layout;float y=l.y;
        canvas.push(0,0,l.scale);
        try {for(Content content:p.content) {
            if(content instanceof TextRow r){float w=canvas.textWidth(String.join("",r.parts));float x=aligned(l,w);int left=(int)(x-1),top=(int)(y-1);canvas.fill(left,top,(int)(left+w+2)-left,(int)(top+canvas.fontHeight())-top,o.background());y+=canvas.fontHeight();}
            else if(content instanceof PieContent r){float center=pieCenter(l);float py=y+150+2;int i=0;for(Pie pie:r.values){String label=pieLabel(pie,i,l.alignment);float w=canvas.textWidth(label);float x=legendX(l,center,w,i);int left=(int)(x-1),top=(int)(py-1);canvas.fill(left,top,(int)(left+w+2)-left,(int)(top+canvas.fontHeight())-top,o.background());py+=canvas.fontHeight();if(i++==0)py+=canvas.fontHeight();}y+=150;}
            else if(content instanceof GraphContent g){if(g.unavailable==null||preview){float x=l.x+1,top=y+1;int left=(int)x,t=(int)top;canvas.fill(left,t,Math.round(x+240)-left,Math.round(top+50)-t,o.background());y+=52;}}
        }} finally {canvas.pop();}
    }
    private void paintForeground(DebugCanvas canvas,Prepared p,Frame frame) {
        Layout l=p.layout;DisplayOptions o=options(p.child);float y=l.y,w=0,h=0;canvas.push(0,0,l.scale);
        try {for(Content content:p.content) {
            if(content instanceof TextRow r){float rw=canvas.textWidth(String.join("",r.parts)),x=aligned(l,rw),advance=0;boolean label=r.labelFirst;
                for(String s:r.parts){canvas.text(s,(int)(x+advance),(int)y,label?o.label():o.value(),o.textShadow);advance+=canvas.textWidth(s);label=!label;}w=Math.max(w,advance);h+=canvas.fontHeight();y+=canvas.fontHeight();}
            else if(content instanceof PieContent r){paintPie(canvas,p.child,l,r,y);w=Math.max(w,150);h+=150;y+=150;}
            else if(content instanceof GraphContent g){if(paintGraph(canvas,p.child,l,g,y,frame.preview)){w=Math.max(w,242);h+=52;y+=52;}}
        }} finally {canvas.pop();}
        p.child.width=Math.max(w,40);p.child.height=h==0?canvas.fontHeight():h;
    }
    private static final int[] PALETTE={7698431,9961333,16751733,16545279,7733230,16765060,9078015,16759382};
    private void paintPie(DebugCanvas canvas,Child child,Layout l,PieContent pie,float y) {
        if(pie.values.isEmpty())return;DisplayOptions o=options(child);float center=pieCenter(l);
        double[] percentages=pie.values.size()==1?new double[]{pie.values.get(0).localPercent()}:pie.values.subList(1,pie.values.size()).stream().mapToDouble(Pie::localPercent).toArray();
        canvas.pie(center,y+75,75,percentages,PALETTE.clone(),pie.custom?o.label():null);
        float ty=y+150+2;int i=0;for(Pie slice:pie.values){String text=pieLabel(slice,i,l.alignment);float sw=canvas.textWidth(text),x=legendX(l,center,sw,i);
            int color=pie.values.size()==1?(pie.custom?o.label():PALETTE[0]):i==0?-1:pie.custom&&i==1?o.label():PALETTE[(i-1)%PALETTE.length];
            canvas.text(text,(int)x,(int)ty,color,o.textShadow);
            if(child.showGlobalPercent){String global="("+decimal(slice.globalPercent(),2)+"%)";int faded=(color&0xffffff)|((int)((color>>>24)*.8)<<24);
                float gx=l.alignment==Alignment.RIGHT?x-canvas.textWidth(global)-5:x+sw+5;canvas.text(global,(int)gx,(int)ty,faded,false);}
            ty+=canvas.fontHeight();if(i++==0)ty+=canvas.fontHeight();
        }
    }
    private boolean paintGraph(DebugCanvas canvas,Child child,Layout l,GraphContent g,float y,boolean preview) {
        if(g.unavailable!=null&&!preview)return false;DisplayOptions o=options(child);float x=aligned(l,242)+1,ty=y+1;int left=(int)x-1,top=(int)ty-1;
        int labelColor=o.label(),valueColor=o.value();canvas.fill(left,top,242,1,labelColor);canvas.fill(left,top,1,52,labelColor);canvas.fill(left+241,top,1,52,labelColor);canvas.fill(left,top+51,242,1,labelColor);
        ChartHistory history=g.history;
        if(g.unavailable==null){int[] values=history.chronological();int bw=240/history.capacity();canvas.histogram((int)(x+240-values.length*bw),ty,bw,50,valueColor,values,history.maximum());}
        String label=switch(history.kind){case BANDWIDTH->"";case PING->"Ping";default->history.kind.name();};
        if(!label.isEmpty())canvas.text(label,(int)(x+240-canvas.textWidth(label)-1),(int)(ty+1),labelColor,o.textShadow);
        if(g.unavailable!=null){float center=x+121,cy=ty+26;cy-=canvas.fontHeight()/2+1;center(canvas,"This chart is not available for",center,cy,-43691,o.textShadow);center(canvas,"versions lower than "+g.unavailable,center,cy+canvas.fontHeight(),-43691,o.textShadow);return true;}
        canvas.text(history.format(history.maximum()),(int)x+1,(int)ty+1,labelColor,o.textShadow);
        int[] grid=history.grid();if(grid!=null)for(int v:grid){float line=(float)(ty+50-(double)v/history.maximum()*50);canvas.fill((int)x,(int)line,(int)(x+240)-(int)x,(int)(line+1)-(int)line,labelColor);canvas.text(history.format(v),(int)x+1,(int)line+2,labelColor,o.textShadow);}return true;
    }
    private static float aligned(Layout l,float width){return switch(l.alignment){case LEFT->l.x;case RIGHT->l.x+(l.width-width);case CENTER->l.x+(l.width-width)/2;};}
    private static float pieCenter(Layout l){return switch(l.alignment){case LEFT->l.x+75;case RIGHT->l.x+l.width-75;case CENTER->l.x+l.width/2;};}
    private static float legendX(Layout l,float center,float width,int index){int pad=index==0?0:5;return switch(l.alignment){case LEFT->l.x+pad;case RIGHT->l.x+l.width-width-pad;case CENTER->center-width/2;};}
    private static String pieLabel(Pie pie,int index,Alignment a){String name=index==0?pie.name().replace('\u001e','/'):pie.name();return index==0?(a==Alignment.RIGHT?name+" [0]":"[0] "+name):a==Alignment.RIGHT?decimal(pie.localPercent(),2)+"% "+name+" ["+index+"]":"["+index+"] "+name+" "+decimal(pie.localPercent(),2)+"%";}
    // C_00396.m_01441 receives integer centers, then truncates the centered X again.
    private static void center(HudCanvas canvas,String s,float x,float y,int color,boolean shadow){canvas.text(s,(int)((int)x-canvas.textWidth(s)/2),(int)y,color,shadow);}
    private static boolean horizontalMiddle(Anchor a){return a==Anchor.TOP_CENTER||a==Anchor.MIDDLE_CENTER;}
    private static boolean horizontalRight(Anchor a){return a==Anchor.TOP_RIGHT||a==Anchor.MIDDLE_RIGHT||a==Anchor.BOTTOM_RIGHT||a==Anchor.BOTTOM_CENTER_L;}
    private static Alignment alignment(Child c){return !c.autoAlign?c.alignment:horizontalRight(c.anchor)?Alignment.RIGHT:horizontalMiddle(c.anchor)?Alignment.CENTER:Alignment.LEFT;}
    private static float[] origin(Child c,Frame f){HudPlacement p=HudPlacement.calculate(c.anchor,f.width,f.height,c.width,c.height,c.x,c.y,c.scale/f.scaleDivisor);if(f.positionGridFactor>0)p=p.pixelAligned(f.positionGridFactor);return new float[]{p.x(),p.y()};}
    private void validate(Frame f){if(f.version!=version)throw new IllegalArgumentException("version must match history construction");if(settings.enterAnimationDuration<0||settings.enterAnimationDuration>1||settings.exitAnimationDuration<0||settings.exitAnimationDuration>1)throw new IllegalArgumentException("animation durations 0..1 seconds");for(Child c:children.values())if(c.scale<.25f||c.scale>5)throw new IllegalArgumentException("scale .25..5");}
    public static float wrap(float a){a%=360;if(a>=180)a-=360;if(a< -180)a+=360;return a;}
    private static int sector(float yaw){return (int)Math.floor(((wrap(yaw)+180.0+22.5)%360)/45);}
    public static String facing(float yaw){return new String[]{"North","Northeast","East","Southeast","South","Southwest","West","Northwest"}[sector(yaw)];}
    public static String axes(float yaw){return new String[]{"-Z","+X -Z","+X","+X +Z","+Z","-X +Z","-X","-X -Z"}[sector(yaw)];}
    /** Truncates with long arithmetic, preserves padding and suppresses a negative rounded zero. */
    public static String decimal(double value,int digits){if(digits<=0)return Long.toString((long)value);boolean neg=value<0;if(neg)value=-value;long power=1;for(int i=0;i<digits;i++)power*=10;long scaled=(long)(value*power),whole=scaled/power,fraction=scaled%power;StringBuilder s=new StringBuilder(32);if(neg&&(whole!=0||fraction!=0))s.append('-');s.append(whole).append('.');for(long p=power/10;p>0&&fraction<p;p/=10)s.append('0');if(fraction>0)s.append(fraction);return s.toString();}
    private final class Cache {
        private final DebugProvider provider;private Player player;private boolean playerRead;private Heap heap;
        private final Map<Boolean,Target> targets=new HashMap<>();private List<Pie> pie;
        Cache(DebugProvider provider){this.provider=Objects.requireNonNull(provider,"debug provider");}
        Player player(){if(!playerRead){player=provider.player();playerRead=true;}return player;}
        Heap heap(){if(heap==null)heap=Objects.requireNonNull(provider.heap());return heap;}
        Target target(boolean fluid,float partial,boolean showEmpty,int version){if(!targets.containsKey(fluid)){Target t=provider.target(fluid,20,partial);if(fluid&&version>=6&&t!=null&&t.empty()&&!showEmpty)t=null;targets.put(fluid,t);}return targets.get(fluid);}
        List<Pie> profiler(){if(pie==null){List<Pie> values=provider.profiler();if(values!=null&&!values.isEmpty())retainedPie=List.copyOf(values);pie=retainedPie;}return pie;}
    }
    private static final List<Pie> PREVIEW_PIE=List.of(new Pie(100,100,"root"),new Pie(91.7,91.7,"render"),new Pie(7.19,7.19,"tick"),new Pie(.36,.36,"scheduledPacketProcessing"),new Pie(.26,.26,"scheduledExecutables"),new Pie(.2,.2,"unspecified"),new Pie(.12,.12,"fpsUpdate"),new Pie(.05,.05,"mouse"),new Pie(.05,.05,"sound"),new Pie(.03,.03,"yield"),new Pie(.02,.02,"wait_for_gpu"),new Pie(.01,.01,"toasts"));
}
