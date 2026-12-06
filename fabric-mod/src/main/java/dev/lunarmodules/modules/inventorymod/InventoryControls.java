package dev.lunarmodules.modules.inventorymod;

import java.text.Normalizer;
import java.util.*;
import java.util.function.*;

/** Inventory-owned C_02028/C_02089/C_02105 and Boolean controls. Every control,
 * traversal, hit test and publication is local. Port exposes drawing/physical
 * observations only; it cannot construct, layout or dispatch a control. */
public final class InventoryControls {
    private InventoryControls(){}
    public enum Font { F13891,F13892,F13893,F13894,F13896,F13898,F13900,F13901,F07357,F07358,F07363 }
    public interface Port extends Input.Physical {
        long millis();long nanos();float scale();float partialTick();boolean mouseDown(int button);
        float textWidth(Font font,String text);int fontHeight(Font font);
        void text(Font font,String text,float x,float y,int color,boolean centered);
        float textEnd(Font font,String text,float x,float y,int color);
        void rectangle(float x,float y,float w,float h,int color);
        void rounded(float x,float y,float w,float h,float radius,int color);
        void roundedOutline(float x,float y,float w,float h,float radius,int color);
        void circle(float x,float y,float radius,int color);
        void ring(float x,float y,float outer,float inner,double start,int segments,double end,int color);
        void texture(String resource,float x,float y,float w,float h,int color);
        void textureRegion(String resource,float x,float y,float u,float v,int w,int h,float textureW,float textureH,int color);
        void uploadTexture(String resource,int width,int height,int[] pixels);void deleteTexture(String resource);void triangle(float x,float y,float size,int color);void enableBlend();
        void push();void pop();void translate(double x,double y,double z);void rotate(float angle,float x,float y,float z);
        boolean clipped();int[] suspendClip();void restoreClip(int[] clip);void clip(int left,int top,int right,int bottom);void clearClip();boolean buffered();void flush();
        void sound();void repeatKeys(boolean value);
        void selectionMode(boolean value);void cursorIBeam();
        String clipboard();void clipboard(String text);
        /** C_02089 reset bridge: conditionally reinitialize a supported current screen. */
        default void reinitializeScreen(){}
        /** C_02046.m_09633 observation; null when no supported settings panel is current. */
        default InventorySettingsScreen currentSettingsScreen(){return null;}
    }
    /** Data lookups are deliberately separate from the native renderer. */
    public interface Labels {
        String setting(String key);String component(String key);
        default String component(String key,Object... arguments){return InventoryUiLocalization.format(component(key),arguments);}
        default String name(Options.Setting setting){return setting(setting instanceof Options.Category?"labels."+setting.id():setting.id());}
        default Set<String> originalAuthors(String featureId){return Set.of();}
        default String featureIcon(String featureId){return null;}
    }
    public static final class State {
        public final int version;public float screenWidth,screenHeight;public final List<Options.ColorValue> palette=new ArrayList<>();private int paletteChanges,paletteSaves;
        public State(int version){this.version=version;}public int paletteChanges(){return paletteChanges;}public int paletteSaves(){return paletteSaves;}
        void removedPalette(){paletteChanges++;paletteSaves++;}void addPalette(Options.ColorValue value){Options colors=new Options();Options.ColorValue copy=colors.color("saved",value.get());copy.copyFrom(value);palette.add(copy);paletteChanges++;paletteSaves++;}
    }
    public record Context(Port port,Labels labels,State state){public Context(Port port,Labels labels){this(port,labels,new State(6));}public Context{Objects.requireNonNull(port);Objects.requireNonNull(labels);Objects.requireNonNull(state);}}
    public static String normalize(String value){return Normalizer.normalize(value,Normalizer.Form.NFD).replaceAll("[^A-Za-z0-9.]","").toLowerCase();}
    @FunctionalInterface public interface MouseAction{boolean accept(float x,float y,int button);}
    @FunctionalInterface public interface Factory{Control create(Options.Setting option,Control parent);}
    public static Factory factory(Context context){return (option,parent)->create(context,option,parent);}
    @SuppressWarnings("unchecked") public static Control create(Context context,Options.Setting option,Control parent){
        if(option instanceof Options.Category)return option.children().isEmpty()?new Label(context,option,parent):new CategoryGroup(context,option,parent,factory(context));
        if(option instanceof Options.ColorValue value)return new InventoryColorControl(context,value,parent);
        if(option instanceof Options.Value<?> value){Object effective=value.get();
            if(effective instanceof Boolean)return option.children().isEmpty()?new Toggle(context,(Options.Value<Boolean>)value,parent,null):new BooleanGroup(context,(Options.Value<Boolean>)value,parent,factory(context));
            if(effective instanceof Number)return new InventoryScalarControls.Numeric(context,value,parent);
            if(effective instanceof Input.Binding)return new InventoryScalarControls.Key(context,(Options.Value<Input.Binding>)value,parent);
            if(effective instanceof Enum<?>)return new InventoryScalarControls.Enumeration(context,value,parent,true);
        }
        throw new IllegalArgumentException("No Inventory control for "+option.id());
    }
    public abstract static class Control {
        protected final Context context;protected final Options.Setting option;protected final Control parent;protected final String title;
        protected float x,y,width,boxHeight,offsetX,offsetY;protected boolean laidOut;private BooleanSupplier enabled=()->true;
        protected MouseAction pressAction,releaseAction,secondaryAction;
        protected Control(Context context,Options.Setting option,Control parent){this.context=context;this.option=option;this.parent=parent;title=context.labels.name(option).toUpperCase().replace(""," ").trim();}
        public Options.Setting option(){return option;}public float x(){return x;}public float y(){return y;}public float width(){return width;}public float boxHeight(){return boxHeight;}public boolean laidOut(){return laidOut;}
        protected float snap(float value){float scale=context.port.scale();return Math.round(value*scale)/scale;}
        protected void bounds(float x,float y,float width,float height){this.x=snap(x);this.y=snap(y);this.width=width;boxHeight=height;laidOut=true;}
        public void layout(float x,float y,float width){bounds(x,y,width,height());}
        public void enabled(BooleanSupplier value){enabled=value;}
        public boolean hover(float mx,float my){float left=x+offsetX,top=y+offsetY;return enabled.getAsBoolean()&&mx>left&&mx<left+width&&my>top&&my<top+boxHeight;}
        public boolean press(float mx,float my,int button){return pressAction!=null&&enabled.getAsBoolean()&&pressAction.accept(mx,my,button);}
        public boolean release(float mx,float my,int button){return releaseAction!=null&&enabled.getAsBoolean()&&releaseAction.accept(mx,my,button);}
        public boolean secondary(float mx,float my,int button){return secondaryAction!=null&&enabled.getAsBoolean()&&secondaryAction.accept(mx,my,button);}
        public abstract float height();public abstract boolean half();
        public void update(){}public void key(char character,Input.Key key){}public boolean wheel(int delta){return false;}public void close(){}
        public boolean editing(){return false;}public boolean attention(){return editing();}public boolean tooltipHover(float mx,float my){return hover(mx,my);}
        public abstract void paint(float mx,float my,boolean hovered);
        public void tooltip(float mx,float my){String key=option.id()+"Description",text=context.labels.setting(key);if(!text.equals(key))tooltip(mx,my,text);}
        protected void tooltip(float mx,float my,String text){
            Port p=context.port;p.translate(0,0,100);boolean clipped=p.clipped();int[] clip=null;if(clipped)clip=p.suspendClip();
            List<String> lines=wrap(p,Font.F13893,text,150);float w=lines.size()>1?150:p.textWidth(Font.F13892,text);
            p.rounded(mx+8,my+6,w+10,8*lines.size()+5,4,-1275068416);int line=0;for(String value:lines)p.text(Font.F13892,value,mx+12.5F,my+9+line++*8,-1,false);
            if(p.buffered())p.flush();if(clipped)p.restoreClip(clip);p.translate(0,0,-100);
        }
        protected void reset(){if(!option.isDefault()){option.reset();context.port.reinitializeScreen();}}
    }
    static List<String> wrap(Port port,Font font,String text,float max){List<String> result=new ArrayList<>();String line="";for(String word:text.split(" ")){String next=line.isEmpty()?word:line+" "+word;if(!line.isEmpty()&&port.textWidth(font,next)>max){result.add(line);line=word;}else line=next;}result.add(line);return result;}
    /** C_02046.m_09565 composes three draw primitives in this order. */
    static void chrome(Port p,float x,float y,float width,float height,float radius,int fill,int inner,int border){radius++;p.rounded(x,y,width,height,radius,border);p.roundedOutline(x,y,width,height,radius-1,fill);p.roundedOutline(x+1,y+1,width-2,height-2,radius-2.25F,inner);}
    /** C_02036 interpolates individual ARGB channels; the packed result is also
     * used arithmetically by C_02057, including its signed-int behavior. */
    static final class HoverColor {
        private final Animation animation;private final int from,to;private boolean hovered;
        HoverColor(Context context,int from,int to){animation=new Animation(context.port()::millis,125,1);this.from=from;this.to=to;}
        int value(boolean next){if(next!=hovered){hovered=next;animation.start();}if(!animation.running())return next?to:from;float t=animation.value();int a=hovered?from:to,b=hovered?to:from,result=0;for(int shift:new int[]{16,8,0,24}){int channel=(int)Math.abs(t*((b>>>shift)&255)+(1-t)*((a>>>shift)&255));result|=(channel&255)<<shift;}return result;}
    }
    /** C_02035 deliberately restarts at zero on either hover edge. */
    static final class HoverFloat {
        private final Animation animation;private boolean hovered;
        HoverFloat(Context context){animation=new Animation(context.port()::millis,125,1);}
        float value(boolean next){if(next!=hovered){hovered=next;animation.start();}return animation.running()?animation.value():next?1:0;}
    }
    /** Local C_02116 icon geometry, hover animation and tooltip policy. */
    static final class IconButton {
        private final Context context;private final HoverFloat animation;private final String texture,label;private float x,y,width,height;
        IconButton(Context context,String label,String texture){this.context=context;this.label=label;this.texture=texture;animation=new HoverFloat(context);}
        void layout(float x,float y,float width,float height){float scale=context.port().scale();this.x=Math.round(x*scale)/scale;scale=context.port().scale();this.y=Math.round(y*scale)/scale;this.width=width;this.height=height;}
        boolean hover(float mx,float my){return mx>x&&mx<x+width&&my>y&&my<y+height;}
        void paint(float mx,float my,boolean hovered){Port p=context.port();boolean over=hovered&&hover(mx,my);float alpha=0.65F+0.25F*animation.value(over);p.texture(texture,x+1,y+1,width-2,height-2,((int)(alpha*255+0.5F)&255)<<24|0xFFFFFF);if(over){String text=context.labels().component(label);float w=p.textWidth(Font.F13892,text);p.rounded(mx+8,my+6,w+10,14,4,-1879048192);p.text(Font.F13892,text,mx+12.5F,my+9,-1,false);}}
    }
    /** C_02105's three callbacks intentionally have different visibility,
     * callback/hover order and sound behavior. Do not consolidate them. */
    public abstract static class Group extends Control {
        protected final List<Control> children=new ArrayList<>(),filtered;protected float contentHeight;protected String filter="";
        protected Group(Context context,Options.Setting option,Collection<Options.Setting> settings,Control parent,Factory factory){
            super(context,option,parent);for(Options.Setting setting:settings)children.add(factory.create(setting,this));
            filtered=Collections.synchronizedList(new ArrayList<>());recalculate();
            secondaryAction=(mx,my,button)->{for(Control child:children)if(child.hover(mx,my)&&uncovered(child,mx,my)&&child.secondary(mx,my,button)){if(afterChild(mx,my,button,true)){context.port.sound();recalculate();}return true;}return false;};
            pressAction=(mx,my,button)->{if(headerHit(mx,my,button))return true;for(Control child:children)if(!skip(child)&&child.hover(mx,my)&&child.press(mx,my,button)){if(afterChild(mx,my,button,false)){context.port.sound();recalculate();}return true;}return false;};
            releaseAction=(mx,my,button)->{for(Control child:children)if(!skip(child)&&child.release(mx,my,button)&&child.hover(mx,my)){if(afterChild(mx,my,button,true))recalculate();return true;}return false;};
        }
        protected boolean afterChild(float mx,float my,int button,boolean release){return true;}
        protected float headerWidth(){return width;}protected float headerHeight(){return contentHeight;}protected float insetX(){return 0;}protected float insetY(){return 0;}protected float extraWidth(){return 0;}
        protected boolean headerClick(float mx,float my){recalculate();return true;}
        protected boolean headerHit(float mx,float my,int button){return mx>x&&mx<x+headerWidth()&&my>y&&my<y+headerHeight()?headerClick(mx,my):false;}
        protected final void recalculate(){float pending=0,total=0;boolean paired=false;for(Control child:visible()){boolean half=child.half();float h=child.height();if(h!=0){if(half){if(!paired){paired=true;pending=h;}else{paired=false;total+=Math.max(pending,h);pending=0;}}else{if(paired){paired=false;total+=pending;pending=0;}total+=h;}}}if(paired)total+=pending;contentHeight=total+headerHeight();}
        @Override public void layout(float x,float y,float width){super.layout(x,y,width);float rowHeight=0;int column=0;float top=y+headerHeight();for(Control child:children){if(!filter.isBlank()&&!filtered.contains(child)){child.layout(x-width,y,width);}else if(!child.option.hidden()){boolean half=child.half();float childWidth=half?width/2:width;if(column==2){column=0;top+=rowHeight;rowHeight=0;}if(!half){column=0;top+=rowHeight;rowHeight=0;}child.layout(x+column*(width/2)+insetX(),top+insetY(),childWidth+extraWidth());if(child.height()>rowHeight)rowHeight=child.height();if(!half){top+=rowHeight;rowHeight=0;}else column++;}}recalculate();}
        @Override public void update(){for(Control child:children)if(child.laidOut())child.update();}
        protected void paintChildren(float mx,float my){for(Control child:visible())if(!skip(child)){child.paint(mx,my,child.hover(mx,my));if(child.tooltipHover(mx,my))child.tooltip(mx,my);}}
        @Override public void tooltip(float mx,float my){if(mx<x+headerWidth()&&my<y+headerHeight())super.tooltip(mx,my);else for(Control child:visible())if(!skip(child)&&child.tooltipHover(mx,my))child.tooltip(mx,my);}
        @Override public void key(char character,Input.Key key){for(Control child:children)if(child.laidOut())child.key(character,key);}
        @Override public boolean wheel(int delta){if(super.wheel(delta))return true;for(Control child:children)if(child.laidOut()&&child.wheel(delta))return true;return false;}
        @Override public void close(){for(Control child:children)if(child.laidOut())child.close();}
        public boolean uncovered(Control target,float mx,float my,Control... exclusions){List<Control> except=Arrays.asList(exclusions);for(int at=children.size()-1;at>=0;at--){Control child=children.get(at);if(child==target)break;if(!except.contains(child)&&child.hover(mx,my))return false;}return true;}
        public boolean filter(String query){boolean match=false;filter=query;query=query.toLowerCase();if(query.isBlank()){for(Control child:children)if(child instanceof Group group)group.filter(query);return false;}filtered.clear();if(matches(option,query)){filtered.addAll(children);return true;}for(Control child:children){if(child instanceof Group group){if(group.filter(query)){filtered.add(child);match=true;}}else if(!(child instanceof Label)&&matches(child.option,query)){filtered.add(child);match=true;}}return match;}
        protected boolean matches(Options.Setting value,String query){String normalized=normalize(query),key=value.id()+"Description",description=context.labels.setting(key);if(context.labels.name(value).toLowerCase().contains(query)||value.id().toLowerCase().contains(query))return true;if(!key.equals(description)&&description.toLowerCase().contains(query))return true;for(String word:context.labels.name(value).split(" "))if(normalize(word).startsWith(normalized))return true;return false;}
        public List<Control> children(){return children;}public List<Control> visible(){return filter.isBlank()?children:filtered;}
        @Override public boolean attention(){boolean result=false;for(Control child:children){if(child instanceof Group group&&group.attention())result=true;if(child.editing())result=true;}return result;}
        protected boolean skip(Control child){return !child.laidOut()||child.option.hidden();}
        @Override public boolean editing(){for(Control child:children)if(child.editing())return true;return false;}
        @Override public void paint(float mx,float my,boolean hovered){}
    }
    public static class Toggle extends Control {
        protected final Options.Value<Boolean> value;protected final Animation toggle;private final boolean half;private final Consumer<Options.Value<Boolean>> changed;
        public Toggle(Context context,Options.Value<Boolean> value,Control parent,Consumer<Options.Value<Boolean>> changed){super(context,value,parent);this.value=value;this.changed=changed;half=value.half();toggle=new Animation(context.port::millis,100,2);toggle.start();pressAction=(mx,my,button)->{toggle.start();value.set(!value.get());if(this.changed!=null)this.changed.accept(value);return true;};}
        @Override public float height(){return option.hidden()?0:14;}@Override public boolean half(){return half;}
        @Override public void paint(float mx,float my,boolean hovered){Port p=context.port;p.text(Font.F13898,context.labels.name(option),x+36,y+1.5F,-4079426,false);paintToggle(p,value,toggle,x,y,hovered&&hover(mx,my));float t=value.get()?toggle.value():1-toggle.value();p.text(Font.F13893,context.labels.component(value.get()?"on":"off"),x+10*t+10,y+3,-1,true);}
    }
    public static final class BooleanGroup extends Group {
        private final Options.Value<Boolean> value;private final Animation toggle,expand;
        public BooleanGroup(Context context,Options.Value<Boolean> value,Control parent,Factory factory){super(context,value,value.children(),parent,factory);this.value=value;toggle=new Animation(context.port::millis,100,2);toggle.start();expand=new Animation(context.port::millis,200,1);expand.start();}
        @Override protected boolean headerClick(float mx,float my){if(mx<x+32){toggle.start();boolean next=!value.get();value.set(next);expand.start();value.expanded(next);}else{expand.start();value.expanded(!value.expanded());}return super.headerClick(mx,my);}
        public void expanded(boolean value){this.value.expanded(value);}
        @Override public boolean hover(float mx,float my){return !option.hidden()&&super.hover(mx,my);}
        @Override protected float headerHeight(){return 14;}@Override protected float insetX(){return 4;}@Override protected float insetY(){return 3;}@Override protected float extraWidth(){return -10;}
        @Override public float height(){return option.hidden()?0:((Options.Value<?>)option).expanded()?contentHeight+7:headerHeight();}
        @Override public boolean half(){return !((Options.Value<?>)option).expanded();}
        @Override public void paint(float mx,float my,boolean hovered){Port p=context.port;float available=value.expanded()?width/2:width;String name=context.labels.name(option);float max=available-48;Font font;float dy;if(p.textWidth(Font.F13898,name)>max){if(p.textWidth(Font.F13896,name)>max){font=Font.F13894;dy=2.5F;}else{font=Font.F13896;dy=2;}}else{font=Font.F13898;dy=1.5F;}p.text(font,name,x+36,y+dy,-4079426,false);
            p.rounded(x,y+2,30,10,5,hovered&&hover(mx,my)&&my<y+20&&mx<x+34?1088611042:551740130);p.roundedOutline(x+1,y+3,28,8,2.5F,905969663);
            boolean on=value.get();float t=on?toggle.value():1-toggle.value();p.rounded(x+10*t,y+2,20,10,5,on?-1356212614:-1344396974);p.roundedOutline(x+1+10*t,y+3,18,8,2.5F,905969663);p.text(Font.F13893,context.labels.component(value.get()?"on":"off"),x+10*t+10,y+3,-1,true);
            boolean overArrow=hovered&&hover(mx,my)&&my<y+20&&mx>x+34;float rotation=value.expanded()?expand.value():1-expand.value();p.push();p.translate(x+available-11,y+7,1);p.rotate(90*rotation,0,0,1);p.texture("lunar:icons/settings/arrow-right-18x18.png",-4,-4,8,8,overArrow?-1:-1711276033);p.pop();
            if(value.expanded()){p.rounded(x,y+headerHeight()+1,width-2,contentHeight+6-headerHeight(),6,548450480);paintChildren(mx,my);}super.paint(mx,my,hovered);
        }
    }
    private static void paintToggle(Port p,Options.Value<Boolean> value,Animation animation,float x,float y,boolean hovered){p.rounded(x,y+2,30,10,5,hovered?1088611042:551740130);p.roundedOutline(x+1,y+3,28,8,2.5F,905969663);float t=value.get()?animation.value():1-animation.value();p.rounded(x+10*t,y+2,20,10,5,value.get()?-1356212614:-1344396974);p.roundedOutline(x+1+10*t,y+3,18,8,2.5F,905969663);}
    public static final class CategoryGroup extends Group {
        public CategoryGroup(Context context,Options.Setting option,Control parent,Factory factory){super(context,option,option.children(),parent,factory);}
        protected float headerHeight(){return 8;}protected boolean headerClick(float mx,float my){return false;}protected float extraWidth(){return -4;}protected float insetY(){return 3;}
        public void layout(float x,float y,float width){super.layout(x+14,y,width);}public float height(){return option.hidden()?0:contentHeight+3;}public boolean half(){return false;}
        public void paint(float mx,float my,boolean hovered){context.port.text(Font.F13893,context.labels.name(option).toUpperCase(),x-6,y+3,1356059603,false);paintChildren(mx,my);}
    }
    public static class Label extends Control {
        public Label(Context c,Options.Setting o,Control parent){super(c,o,parent);}
        public float height(){return option.hidden()?0:12;}public boolean half(){return option instanceof Options.Category category&&category.half();}
        public void paint(float mx,float my,boolean hovered){context.port.text(Font.F13893,context.labels.name(option).toUpperCase(),x+(option instanceof Options.Category category&&category.flush()?0:8),y+3,option instanceof Options.Category category?category.color():1356059603,false);}
    }
    /** C_02030/38/33/34 clocks are injectable observations, not native animations. */
    public static final class Animation {
        private final LongSupplier clock;private final long duration;private final float exponent;private long start;private boolean active=true;private float paused;private boolean reversed;private final boolean smooth;
        public Animation(LongSupplier clock,long duration,float exponent){this(clock,duration,exponent,false);}
        public Animation(LongSupplier clock,long duration,float exponent,boolean smooth){this.clock=clock;this.duration=duration;this.exponent=exponent;this.smooth=smooth;}
        public void start(){start=clock.getAsLong();active=true;}public void elapsed(long value){start=clock.getAsLong()-value;active=true;}
        public boolean finished(){return remaining()<=0&&active;}private long remaining(){return start+duration-clock.getAsLong();}
        public boolean active(){return active;}public long started(){return start;}
        public boolean running(){return start!=0&&remaining()>0;}
        private float curve(){float t=(float)(duration-remaining())/(float)duration;if(reversed)t=1-t;if(smooth)return t<0.5?2*t*t:-1+(4-2*t)*t;return (float)Math.pow(t,exponent);}
        public float value(){if(start==0)return 0;if(!finished())return active?curve():paused;return reversed?0:1;}
        public void pause(){active=false;paused=curve();}public void stop(){start=0;active=false;}public void reversed(boolean value){reversed=value;}
    }
}
