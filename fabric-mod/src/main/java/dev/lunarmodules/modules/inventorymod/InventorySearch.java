package dev.lunarmodules.modules.inventorymod;

import java.awt.Color;
import java.util.*;
import java.util.function.LongSupplier;

/** InventorySearch + C_03112 overlay orchestration and recovered widget paint. */
public final class InventorySearch {
    public static final String ID="INVENTORY_SEARCH";
    public enum Theme{LIGHT("defaultLight",-3750202),DARK("defaultDark",-12566464),BLUE("darkBlue",-13617840);public final String id;public final int main;Theme(String id,int main){this.id=id;this.main=main;}}
    public enum Scale{DEFAULT("default",0),SMALL("small",1),NORMAL("normal",2),LARGE("large",3);public final String id;public final int scale;Scale(String id,int scale){this.id=id;this.scale=scale;}}
    public enum Position{BOTTOM_MIDDLE("bottomMiddle"),BOTTOM_LEFT("bottomLeft"),TOP_MIDDLE("topMiddle"),TOP_LEFT("topLeft");public final String id;Position(String id){this.id=id;}}
    public final Options options=new Options();
    public final Options.Value<Theme> theme=options.enumeration("inventorySearchTheme",Theme.LIGHT,t->t.id);
    public final Options.Value<Boolean> onlyOnSkyblock=options.bool("invSearchOnlyOnSkyblock",false);
    public final Options.Value<Scale> scale=options.enumeration("storageOverlayScale",Scale.DEFAULT,s->s.id);
    public final Options.Value<Position> position=options.enumeration("invSearchPosition",Position.BOTTOM_MIDDLE,s->s.id);
    public final Options.Value<Boolean> highlight=options.bool("invSearchHighlightMatching",false);
    public final Options.ColorValue highlightColor=options.color("invSearchHighlightMatchingColor",-16711936);
    public final Options.Value<Boolean> openWithKey=options.bool("invSearchOpenWithKeybind",false);
    public final Options.Value<Input.Binding> key=options.binding("invSearchOpenKeybind",new Input.Binding(false,false,true,Input.Key.KEY_F));
    private final InventoryMod parent;private final int version;private final LongSupplier clock;private InventorySettings.Graph settingGraph;
    private final Animation extraWidth,openness;
    private Calculator calculator;
    private boolean enabled,explicitlyOpen,overlayActive;private String query="";private long lastKey;private int ticks;
    public InventorySearch(InventoryMod parent,int version,LongSupplier clock){this.parent=parent;this.version=version;this.clock=Objects.requireNonNull(clock);extraWidth=new Animation(clock);openness=new Animation(clock);context=new SearchContext(clock);field=context.textState("textinput",CONTEXT,FIELD);}
    public InventorySearch(InventoryMod parent,int version,LongSupplier clock,Calculator calculator){this(parent,version,clock);setCalculator(calculator);}
    /** Connect the actual target cache backend without replacing overlay policy. */
    public void setCalculator(Calculator calculator){this.calculator=Objects.requireNonNull(calculator);}
    private Calculator calculator(){if(calculator==null)calculator=new Calculator();return calculator;}
    public boolean enabled(boolean onSkyblock){return version>=1&&parent.childEnabled(ID,enabled)&&(!onlyOnSkyblock.get()||onSkyblock);}
    public void setEnabled(boolean enabled){if(this.enabled!=enabled){this.enabled=enabled;parent.childChanged(ID);}}
    public boolean rawEnabled(){return enabled;}
    public boolean overlayActive(){return overlayActive;}
    public int ticks(){return ticks;}
    /** C_03870.m_22218: overlays are active only outside a replacement GUI. */
    public void onC04420(boolean onSkyblock,boolean nativeContainerScreen,boolean replacementGuiActive){
        boolean next=enabled(onSkyblock)&&nativeContainerScreen&&!replacementGuiActive;
        if(overlayActive&&!next)onClose();overlayActive=next;
    }
    public void onC04508(boolean onSkyblock,boolean nativeContainerScreen,boolean replacementGuiActive){onC04420(onSkyblock,nativeContainerScreen,replacementGuiActive);if(overlayActive)ticks++;}
    public boolean isOpen(){return !openWithKey.get()||explicitlyOpen;}
    public String query(){return query;}
    public void setQuery(String query){this.query=Objects.requireNonNull(query);field=context.textState("textinput",CONTEXT,FIELD);field.text=query;field.cursor=field.selection=query.length();}
    public static String plain(String value){return value.replaceAll("(?i)\u00a7[0-9A-FK-OR]","");}
    public static boolean matches(String query,InventoryMod.Item item){if(item==null||item.empty())return false;query=query.toLowerCase(Locale.ROOT);boolean lore=query.startsWith("lore:");if(lore)query=query.substring(5);query=query.trim();if(plain(item.displayName()).toLowerCase(Locale.ROOT).contains(query))return true;if(lore)for(String line:item.tooltip())if(plain(line).toLowerCase(Locale.ROOT).contains(query))return true;return false;}
    public Integer slotOverlay(boolean onSkyblock,InventoryMod.Item item,InventoryMod.ColorContext c){if(!enabled(onSkyblock)||query.isBlank()||!isOpen())return null;if(!matches(query,item))return -1442840576;return highlight.get()?highlightColor.sample(0,c.scaledWidth(),c.scaledHeight(),c.sourceNanos()):null;}
    public double effectiveScale(double nativeGuiScale){return scale.get()==Scale.DEFAULT?1.0:(double)scale.get().scale/nativeGuiScale;}
    /** Native C_00521's state, used by the actual absent lunar$handle*OnState bridge. */
    public static final class TextState{public int width=0,height=0,maxLength=1000,scroll,cursor,selection;public String text="";public boolean selected,clearSelectionNextFrame;}
    private static final String CONTEXT="InvSearchOverlay",FIELD="InvSearchOverlay-search";
    public final SearchContext context;public TextState field;
    public void open(){explicitlyOpen=true;openness.target(1.0,100L);context.select("textinput",CONTEXT,FIELD);field=context.textState("textinput",CONTEXT,FIELD);}
    public void onClose(){if(explicitlyOpen&&query.isBlank()){openness.target(0.0,0L);explicitlyOpen=false;}}
    public boolean onKey(boolean onSkyblock,boolean overlayEligible,Input.Key input,boolean press,int modifierMask){if(!enabled(onSkyblock)||!openWithKey.get()||!overlayEligible||!press)return false;if((!isOpen()||key.get().hasModifiers())&&key.get().matches(input,modifierMask)){open();return true;}return false;}
    public interface NativeInput extends SearchRuntime.Input {
        void handleMousePressOnState(TextState state,int button,int x,int y);
        void handleKeyEventOnState(TextState state,KeyEvent event);
    }
    public interface KeyEvent {boolean sourceM01705();boolean firstNativePredicate();boolean secondNativePredicate();}
    public record MousePress(int x,int y,int button){}
    public interface Canvas{
        void push();void pop();void scale(float x,float y);void coordinateScale(double x,double y);void clip(int x,int y,int width,int height,double scale);
        void flush();void clipState(Rect clip,double scaleX,double scaleY);
        default void clearClip(){clipState(null,1.0,1.0);}
        void fill(int x,int y,int width,int height,int argb);
        void panelMask(int x,int y,int width,int height,boolean sourceF16005,boolean sourceF16007,double scale);
        void panelMask(int x,int y,int width,int height,boolean sourceF16005,boolean sourceF16007,double scaleX,double scaleY);
        void resetPanelMask();int textWidth(String value);void text(String text,int x,int y,boolean shadow,float scale);
        default void scale3(float x,float y,float z){if(z!=1.0F)throw new UnsupportedOperationException("native three-axis scale");scale(x,y);}
        default void translateZ(float z){throw new UnsupportedOperationException("native Z translation");}
        default void depthBarrier(){throw new UnsupportedOperationException("native depth barrier");}
        default void tooltip(List<?> lines,int x,int y){throw new UnsupportedOperationException("native tooltip draw");}
        default void deferredTooltipLines(List<?> lines,int x,int y){throw new UnsupportedOperationException("native deferred line tooltip");}
        default void deferredTooltipItem(Object item,int x,int y){throw new UnsupportedOperationException("native deferred item tooltip");}
        default void renderDeferred(int x,int y){throw new UnsupportedOperationException("native deferred element draw");}
        default void item(SearchDrag.Stack stack,int x,int y){throw new UnsupportedOperationException("native item draw");}
        default void legacyItemLighting(){throw new UnsupportedOperationException("native legacy item lighting");}
        default void icon(String resource,int x,int y,int width,int height,int argb){throw new UnsupportedOperationException("native icon draw");}
        default void panelMaskFlags(boolean first,boolean second){throw new UnsupportedOperationException("native panel mask flags");}
        default float fontHeight(){throw new UnsupportedOperationException("native font height");}
        default void glyphs(String text,int x,int y,boolean shadow){throw new UnsupportedOperationException("native glyph draw");}
        /** Raw native matrices, separate from the canvas's convenience frame stack. */
        default void matrixPush(){push();}
        default void matrixPop(){pop();}
        default void matrixScale(float x,float y){scale(x,y);}
        default void matrixTranslate(float x,float y){throw new UnsupportedOperationException("native XY translation");}
    }
    public record Layout(int x,int y,int panelWidth,int panelHeight,double scale,String query,String result){}
    /** Real overlay route through keyed context input; coordinates are scaled by the caller. */
    public final class Events {
        public boolean press(int x,int y,int button,double nativeGuiScale){double s=effectiveScale(nativeGuiScale);return context.press(CONTEXT,(int)(x/s),(int)(y/s),button);}
        public boolean release(int x,int y,int button,double nativeGuiScale){double s=effectiveScale(nativeGuiScale);return context.release(CONTEXT,(int)(x/s),(int)(y/s),button);}
        public boolean key(KeyEvent event){return isOpen()&&context.queueKey(CONTEXT,event);}
    }
    public final Events events=new Events();
    public Layout render(Canvas out,NativeInput nativeInput,int scaledWidth,int scaledHeight,double guiScale,String placeholder){
        return render(out,nativeInput,scaledWidth,scaledHeight,guiScale,placeholder,0,0);
    }
    public Layout render(Canvas out,NativeInput nativeInput,int scaledWidth,int scaledHeight,double guiScale,String placeholder,int mouseX,int mouseY){
        if(!overlayActive)return null;return renderLogical(out,nativeInput,scaledWidth,scaledHeight,guiScale,placeholder,null,null,true,mouseX,mouseY);
    }
    public Layout render(Canvas out,NativeInput nativeInput,int scaledWidth,int scaledHeight,double guiScale,String placeholder,List<MousePress> clicks,List<KeyEvent> keys){
        double s=effectiveScale(guiScale);var logical=new ArrayList<MousePress>();for(var click:clicks)logical.add(new MousePress((int)(click.x()/s),(int)(click.y()/s),click.button()));return renderLogical(out,nativeInput,scaledWidth,scaledHeight,guiScale,placeholder,logical,keys,false,0,0);
    }
    private Layout renderLogical(Canvas out,NativeInput nativeInput,int scaledWidth,int scaledHeight,double guiScale,String placeholder,List<MousePress> clicks,List<KeyEvent> keys,boolean keyed,int mouseX,int mouseY){
        if(version<1)throw new UnsupportedOperationException("InventorySearch C_03112 is only constructed at MC_VERSION>=1");
        double s=effectiveScale(guiScale);
        if(keyed){out.matrixPush();out.matrixScale((float)s,(float)s);context.theme(theme.get());}
        else{out.push();out.scale((float)s,(float)s);out.coordinateScale(s,s);}
        if(keyed){SearchRuntime.Input input=nativeInput!=null?nativeInput:out instanceof SearchRuntime.Input observations?observations:new SearchRuntime.Input(){};
            SearchRuntime runtime=new SearchRuntime(version,scaledWidth,scaledHeight,scaledWidth,scaledHeight,guiScale,input,null,context.events);
            context.start(CONTEXT,nativeInput==null?out:nativeInput,(int)(mouseX/s),(int)(mouseY/s),false,out,runtime);context.pushState();context.coordinateScale(s,s,1.0);}
        double width=scaledWidth/s,height=scaledHeight/s;Position p=position.get();int x=p==Position.TOP_LEFT||p==Position.BOTTOM_LEFT?6:(int)(width/2.0-50.0),y=p==Position.TOP_LEFT||p==Position.TOP_MIDDLE?6:(int)(height-20.0);
        if(openWithKey.get()){int dy=(int)(25.0*(1.0-openness.value()));if(p==Position.TOP_LEFT||p==Position.TOP_MIDDLE)dy*=-1;y+=dy;}
        int panelWidth=104+(int)extraWidth.value();SearchWidgets widgets=keyed?new SearchWidgets(context):null;
        if(keyed)widgets.panel(x-2,y-2,panelWidth,14,false);else panel(out,x-2,y-2,panelWidth,14,s,false);
        // C_03890's text primitive owns focus, blink, clipping and paint. Only native editing is external.
        if(keyed){
            field=context.textState("textinput",CONTEXT,FIELD);
            widgets.textField(FIELD,x,y,100,10,placeholder,false,nativeInput);
            query=field.text;String result=calculator().formatted(query,true);
            if(result!=null){query="";result=" = "+result;int measured=out.textWidth(result);context.pushState();context.intersectClip(x-2,y-2,104+(int)extraWidth.value(),14);widgets.left(result,x+100,y+1,true,1.0F);context.popState();extraWidth.target(measured,100L);}else extraWidth.target(0.0,100L);
            context.popState();context.end();out.matrixPop();return new Layout(x,y,panelWidth,14,s,query,result);
        }
        field.width=100;field.height=10;
        SearchContext.Field frame=null;boolean blink,bar;String display;
        if(keyed){frame=context.prepareTextField(FIELD,x,y,100,10,placeholder,false,nativeInput);blink=frame.blink();bar=frame.bar();display=frame.display();}
        else{
            for(MousePress click:clicks){int mx=click.x(),my=click.y();if(mx>=x-4&&mx<=x+104&&my>=y-4&&my<=y+14){if(field.selected)Objects.requireNonNull(nativeInput,"C_00522.lunar$handleMousePressOnState").handleMousePressOnState(field,click.button(),mx-x+6,my-y);field.selected=true;field.clearSelectionNextFrame=false;lastKey=clock.getAsLong();break;}}
            if(field.selected)for(KeyEvent event:keys){if(event.firstNativePredicate()&&event.secondNativePredicate())field.selected=false;Objects.requireNonNull(nativeInput,"C_00522.lunar$handleKeyEventOnState").handleKeyEventOnState(field,event);lastKey=clock.getAsLong();}
            blink=(clock.getAsLong()-lastKey)%650L<325L;bar=(field.cursor<field.text.length()||field.text.length()>=field.maxLength)&&field.selected;
            display=SearchContext.display(placeholder,field,blink,bar);
        }
        TextState activeField=keyed?frame.state():field;
        if(!keyed||context.state().drawText){
            panel(out,x,y,100,10,s,true);out.push();out.clip(x,y,100,10,s);
            int cursor=(int)(x+out.textWidth(activeField.text.substring(activeField.scroll,Math.max(activeField.scroll,activeField.cursor)))*(10/10.0));
            if(activeField.selected&&activeField.selection!=activeField.cursor){int select=(int)(x+out.textWidth(activeField.text.substring(activeField.scroll,Math.max(activeField.scroll,activeField.selection)))*(10/10.0));out.fill(select+1,y,cursor-select,10,-865704193);}
            out.text(display,x+1,y+1,!activeField.text.isEmpty()||activeField.selected,1.0F);out.pop();if(blink&&bar)out.fill(cursor,y,1,10,-3750202);
        }
        if(keyed)context.finishTextField(frame,x,y,100,10,false);else if(field.clearSelectionNextFrame){field.selected=false;field.clearSelectionNextFrame=false;}
        query=activeField.text;String result=calculator().formatted(query,true);
        if(result!=null){query="";result=" = "+result;int measured=out.textWidth(result);out.push();out.clip(x-2,y-2,104+(int)extraWidth.value(),14,s);out.text(result,x+100,y+1,true,1.0F);out.pop();extraWidth.target(measured,100L);}else extraWidth.target(0.0,100L);
        if(keyed){context.popState();context.endInput();}out.pop();return new Layout(x,y,panelWidth,14,s,query,result);
    }
    private void panel(Canvas out,int x,int y,int w,int h,double scale,boolean inset){if(w< -4||h< -4)return;Color c=new Color(theme.get().main);int light=c.brighter().getRGB(),dark=c.darker().darker().darker().getRGB();
        if(inset){out.panelMask(x-1,y-1,w+2,h+2,true,false,scale);out.fill(x,y,w,h,c.darker().getRGB());out.panelMask(x-1,y-1,w+2,h+2,false,true,scale);out.fill(x-1,y-1,w+2,1,dark);out.fill(x-1,y,1,h+1,dark);out.fill(x+w,y-1,1,h+2,light);out.fill(x-1,y+h,w+1,1,light);}
        else{out.panelMask(x-2,y-2,w+4,h+4,true,false,scale);out.fill(x-2,y-2,w+4,h+4,-16777216);out.panelMask(x-2,y-2,w+4,h+4,false,true,scale);out.fill(x-1,y-1,w+1,1,light);out.fill(x-1,y-1,1,h+1,light);out.fill(x+w,y-1,1,h+1,dark);out.fill(x-1,y+h,w+2,1,dark);out.fill(x,y,w,h,c.getRGB());}out.resetPanelMask();}
    public InventorySettings.Graph settingGraph(){if(settingGraph==null)settingGraph=InventorySettings.search(this);return settingGraph;}
    public List<InventoryMod.UiOption> uiOptions(){return settingGraph().uiOptions();}
    private static final class Animation{private final LongSupplier clock;private double target,from;private long end,duration;Animation(LongSupplier clock){this.clock=clock;}double value(){long now=clock.getAsLong();if(now<end){double p=1.0-((double)end-now)/duration;return from+Math.sin((Math.PI/2)*p)*(target-from);}return target;}void target(double value,long millis){if(target!=value){from=value();duration=millis;end=clock.getAsLong()+millis;target=value;}}}
}
