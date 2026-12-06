package dev.lunarmodules.modules.packorganizer;

import java.text.Normalizer;
import java.util.*;
import java.util.function.*;

/** C_02097/C_02114 and their used C_02089/C_02105 control paths.
 * All geometry, child layout, searches, animation and event ordering are local.
 * Fonts, texture/shape emission, clipping and screen/sound primitives are typed
 * adapter operations; a command recorder is not a pixel-parity claim. */
public abstract class SettingControl {
    public enum Font { LABEL, MEDIUM_LABEL, SMALL_LABEL, TINY, TOOLTIP }
    public interface Context {
        long nowMillis();
        float pixelRatio();
        String componentText(String key);
        void clickSound();
        void reinitializeScreen();
    }
    public interface Canvas {
        float width(Font font,String text);
        List<String> wrap(Font font,String text,double width);
        void text(Font font,String text,float x,float y,int color,boolean centered);
        void roundedFill(float x,float y,float width,float height,float diameter,int color);
        void roundedOutline(float x,float y,float width,float height,float radius,int color);
        void panel(float x,float y,float width,float height,float radius,int color);
        void tooltipBackground(float x,float y,float width,float height,float radius,int color);
        void push();
        void pop();
        void translate(double x,double y,double z);
        void rotate(float angle,float x,float y,float z);
        void texture(String location,float x,float y,float width,float height,int color);
        boolean scissorActive();
        int[] saveScissor();
        void restoreScissor(int[] state);
        boolean needsFlush();
        void flush();
    }
    protected final BooleanSetting option;
    protected final SettingControl parent;
    protected final Context context;
    protected final String title;
    protected float x,y,width,boxHeight,offsetX,offsetY;
    protected boolean positioned;
    protected BooleanSupplier enabled=()->true;
    protected SettingControl(BooleanSetting option,SettingControl parent,Context context){
        this.option=option;this.parent=parent;this.context=context;title=option.name().toUpperCase().replace(""," ").trim();
    }
    public static SettingControl create(BooleanSetting option,Context context){return create(option,null,context);}
    private static SettingControl create(BooleanSetting option,SettingControl parent,Context context){
        return option.children().isEmpty()?new Checkbox(option,parent,context,null):new Tree(option,parent,context);
    }
    public BooleanSetting option(){return option;}
    public String title(){return title;}
    public SettingControl parent(){return parent;}
    public float x(){return x;}
    public float y(){return y;}
    public float width(){return width;}
    public float boxHeight(){return boxHeight;}
    public boolean positioned(){return positioned;}
    public void enabled(BooleanSupplier value){enabled=value;}
    public void hitOffset(float x,float y){offsetX=x;offsetY=y;}
    public boolean hit(float mouseX,float mouseY){
        float startX=x+offsetX,startY=y+offsetY;
        return enabled.getAsBoolean()&&mouseX>startX&&mouseX<startX+width&&mouseY>startY&&mouseY<startY+boxHeight;
    }
    public void layout(float x,float y,float width){
        float height=height();this.x=round(x);this.y=round(y);this.width=width;boxHeight=height;positioned=true;
    }
    private float round(float value){float ratio=context.pixelRatio();return Math.round(value*ratio)/ratio;}
    public abstract float height();
    public abstract boolean halfWidth();
    public abstract boolean mouseDown(float x,float y,int button);
    public boolean click(float x,float y,int button){return hit(x,y)&&mouseDown(x,y,button);}
    public boolean mouseUp(float x,float y,int button){return false;}
    public boolean mouseDrag(float x,float y,int button){return false;}
    public boolean wheel(int direction){return false;}
    public void key(char character,Object key){ }
    public void update(){ }
    public void close(){ }
    public abstract void render(Canvas canvas,float mouseX,float mouseY,boolean hover);
    public void reset(){if(!option.isDefault()){option.reset();context.reinitializeScreen();}}
    public void tooltip(Canvas canvas,float mouseX,float mouseY){
        String key=option.id()+"Description",text=option.translate(key);
        if(!text.equals(key))tooltip(canvas,mouseX,mouseY,text);
    }
    public void tooltip(Canvas canvas,float mouseX,float mouseY,String text){
        canvas.translate(0.0,0.0,100.0);boolean clipped=canvas.scissorActive();int[] saved=clipped?canvas.saveScissor():null;
        List<String> lines=canvas.wrap(Font.TINY,text,150.0);float width=lines.size()>1?150.0f:canvas.width(Font.TOOLTIP,text);
        canvas.tooltipBackground(mouseX+8.0f,mouseY+6.0f,width+10.0f,8*lines.size()+5,4.0f,-1275068416);
        int line=0;for(String value:lines){canvas.text(Font.TOOLTIP,value,mouseX+12.5f,mouseY+9.0f+line*8,-1,false);line++;}
        if(canvas.needsFlush())canvas.flush();if(clipped)canvas.restoreScissor(saved);canvas.translate(0.0,0.0,-100.0);
    }
    private static final class Animation {
        private final Context context;
        private final long duration;
        private final boolean squared;
        private long start;
        private Animation(Context context,long duration,boolean squared){this.context=context;this.duration=duration;this.squared=squared;}
        private void start(){start=context.nowMillis();}
        private float value(){
            if(start==0L)return 0.0f;
            if(start+duration-context.nowMillis()<=0L)return 1.0f;
            float value=(float)(duration-(start+duration-context.nowMillis()))/(float)duration;
            return squared?(float)Math.pow(value,2.0f):value;
        }
    }
    public static final class Checkbox extends SettingControl {
        private final Animation animation;
        private final boolean halfWidth;
        private final Consumer<BooleanSetting> changed;
        public Checkbox(BooleanSetting option,SettingControl parent,Context context,Consumer<BooleanSetting> changed){
            super(option,parent,context);this.changed=changed;halfWidth=option.spacing();animation=new Animation(context,100L,true);animation.start();
        }
        public float height(){return option.hidden()?0.0f:14.0f;}
        public boolean halfWidth(){return halfWidth;}
        public boolean mouseDown(float x,float y,int button){
            if(!enabled.getAsBoolean())return false;
            animation.start();option.set(!option.get());if(changed!=null)changed.accept(option);return true;
        }
        public void render(Canvas canvas,float mouseX,float mouseY,boolean hover){
            canvas.text(Font.LABEL,option.name(),x+36.0f,y+1.5f,-4079426,false);
            canvas.roundedFill(x,y+2.0f,30.0f,10.0f,5.0f,hover&&hit(mouseX,mouseY)?1088611042:551740130);
            canvas.roundedOutline(x+1.0f,y+3.0f,28.0f,8.0f,2.5f,905969663);
            float distance=10.0f,amount=option.get()?animation.value():1.0f-animation.value();
            canvas.roundedFill(x+distance*amount,y+2.0f,20.0f,10.0f,5.0f,option.get()?-1356212614:-1344396974);
            canvas.roundedOutline(x+1.0f+distance*amount,y+3.0f,18.0f,8.0f,2.5f,905969663);
            canvas.text(Font.TINY,context.componentText(option.get()?"on":"off"),x+distance*amount+10.0f,y+3.0f,-1,true);
        }
    }
    public static final class Tree extends SettingControl {
        public static final String ARROW="lunar:icons/settings/arrow-right-18x18.png";
        private final List<SettingControl> children=new ArrayList<>();
        private final List<SettingControl> matches=Collections.synchronizedList(new ArrayList<>());
        private final Animation toggle,arrow;
        private float contentHeight;
        private String query="";
        public Tree(BooleanSetting option,SettingControl parent,Context context){
            super(option,parent,context);
            for(Setting<?> child:option.children()){
                if(!(child instanceof BooleanSetting bool))throw new UnsupportedOperationException("This Pack control factory has no original control for "+child.type());
                children.add(SettingControl.create(bool,this,context));
            }
            recalculate();toggle=new Animation(context,100L,true);toggle.start();arrow=new Animation(context,200L,false);arrow.start();
        }
        public List<SettingControl> children(){return children;}
        public List<SettingControl> visibleChildren(){return query.isBlank()?children:matches;}
        public float contentHeight(){return contentHeight;}
        public float height(){return option.hidden()?0.0f:option.expanded()?contentHeight+7.0f:14.0f;}
        public boolean halfWidth(){return !option.expanded();}
        @Override public boolean hit(float x,float y){return option.hidden()?false:super.hit(x,y);}
        public void expanded(boolean value){option.expanded(value);}
        private boolean excluded(SettingControl child){return !child.positioned||child.option.hidden();}
        private void recalculate(){
            float first=0.0f,total=0.0f;boolean half=false;
            for(SettingControl child:visibleChildren()){
                boolean nextHalf=child.halfWidth();float height=child.height();
                if(height!=0.0f){
                    if(nextHalf){if(!half){half=true;first=height;}else{half=false;total+=Math.max(first,height);first=0.0f;}}
                    else{if(half){half=false;total+=first;first=0.0f;}total+=height;}
                }
            }
            if(half)total+=first;contentHeight=total+14.0f;
        }
        @Override public void layout(float x,float y,float width){
            super.layout(x,y,width);float rowHeight=0.0f;int column=0;float rowY=y+14.0f;
            for(SettingControl child:children){
                if(!query.isBlank()&&!matches.contains(child))child.layout(x-width,y,width);
                else if(!child.option.hidden()){
                    boolean half=child.halfWidth();float childWidth=half?width/2.0f:width;
                    if(column==2){column=0;rowY+=rowHeight;rowHeight=0.0f;}
                    if(!half){column=0;rowY+=rowHeight;rowHeight=0.0f;}
                    child.layout(x+column*(width/2.0f)+4.0f,rowY+3.0f,childWidth+-10.0f);
                    if(child.height()>rowHeight)rowHeight=child.height();
                    if(!half){rowY+=rowHeight;rowHeight=0.0f;}else column++;
                }
            }
            recalculate();
        }
        public boolean mouseDown(float mouseX,float mouseY,int button){
            if(!enabled.getAsBoolean())return false;
            if(mouseX>x&&mouseX<x+width&&mouseY>y&&mouseY<y+14.0f){
                if(mouseX<x+32.0f){toggle.start();boolean next=!option.get();option.set(next);arrow.start();option.expanded(next);}
                else{arrow.start();option.expanded(!option.expanded());}
                recalculate();return true;
            }
            for(SettingControl child:children)if(!excluded(child)&&child.hit(mouseX,mouseY)&&child.mouseDown(mouseX,mouseY,button)){
                context.clickSound();recalculate();return true;
            }
            return false;
        }
        @Override public boolean mouseDrag(float mouseX,float mouseY,int button){
            if(!enabled.getAsBoolean())return false;
            for(SettingControl child:children)if(child.hit(mouseX,mouseY)&&unobstructed(child,mouseX,mouseY)&&child.mouseDrag(mouseX,mouseY,button)){
                context.clickSound();recalculate();return true;
            }
            return false;
        }
        @Override public boolean mouseUp(float mouseX,float mouseY,int button){
            if(!enabled.getAsBoolean())return false;
            for(SettingControl child:children)if(!excluded(child)&&child.mouseUp(mouseX,mouseY,button)&&child.hit(mouseX,mouseY)){recalculate();return true;}
            return false;
        }
        public boolean unobstructed(SettingControl child,float mouseX,float mouseY,SettingControl... ignored){
            List<SettingControl> exceptions=Arrays.asList(ignored);
            for(int index=children.size()-1;index>=0;index--){SettingControl current=children.get(index);if(current==child)break;if(!exceptions.contains(current)&&current.hit(mouseX,mouseY))return false;}
            return true;
        }
        @Override public void update(){for(SettingControl child:children)if(child.positioned)child.update();}
        @Override public void key(char character,Object key){for(SettingControl child:children)if(child.positioned)child.key(character,key);}
        @Override public boolean wheel(int direction){for(SettingControl child:children)if(child.positioned&&child.wheel(direction))return true;return false;}
        @Override public void close(){for(SettingControl child:children)if(child.positioned)child.close();}
        public boolean search(String query){
            this.query=query;query=query.toLowerCase();
            if(query.isBlank()){for(SettingControl child:children)if(child instanceof Tree tree)tree.search(query);return false;}
            matches.clear();if(matches(option,query)){matches.addAll(children);return true;}
            boolean found=false;for(SettingControl child:children){boolean match=child instanceof Tree tree?tree.search(query):matches(child.option,query);if(match){matches.add(child);found=true;}}
            return found;
        }
        private static String normalize(String value){return Normalizer.normalize(value,Normalizer.Form.NFD).replaceAll("[^A-Za-z0-9.]","").toLowerCase();}
        private static boolean matches(Setting<?> option,String query){
            String normalized=normalize(query),descriptionKey=option.id()+"Description",description=option.translate(descriptionKey);
            if(option.name().toLowerCase().contains(query)||option.id().toLowerCase().contains(query))return true;
            if(!descriptionKey.equals(description)&&description.toLowerCase().contains(query))return true;
            for(String word:option.name().split(" "))if(normalize(word).startsWith(normalized))return true;return false;
        }
        @Override public void tooltip(Canvas canvas,float mouseX,float mouseY){
            if(mouseX<x+width&&mouseY<y+14.0f)super.tooltip(canvas,mouseX,mouseY);
            else for(SettingControl child:visibleChildren())if(!excluded(child)&&child.hit(mouseX,mouseY))child.tooltip(canvas,mouseX,mouseY);
        }
        private void renderChildren(Canvas canvas,float mouseX,float mouseY){
            for(SettingControl child:visibleChildren())if(!excluded(child)){child.render(canvas,mouseX,mouseY,child.hit(mouseX,mouseY));if(child.hit(mouseX,mouseY))child.tooltip(canvas,mouseX,mouseY);}
        }
        public void render(Canvas canvas,float mouseX,float mouseY,boolean hover){
            float labelX=36.0f,arrowWidth=11.0f,headerWidth=option.expanded()?width/2.0f:width;
            String name=option.name();float available=headerWidth-(labelX+arrowWidth+1.0f);
            if(canvas.width(Font.LABEL,name)>available){if(canvas.width(Font.MEDIUM_LABEL,name)>available)canvas.text(Font.SMALL_LABEL,name,x+labelX,y+2.5f,-4079426,false);else canvas.text(Font.MEDIUM_LABEL,name,x+labelX,y+2.0f,-4079426,false);}
            else canvas.text(Font.LABEL,name,x+labelX,y+1.5f,-4079426,false);
            canvas.roundedFill(x,y+2.0f,30.0f,10.0f,5.0f,hover&&hit(mouseX,mouseY)&&mouseY<y+20.0f&&mouseX<x+34.0f?1088611042:551740130);
            canvas.roundedOutline(x+1.0f,y+3.0f,28.0f,8.0f,2.5f,905969663);
            boolean value=option.get();float distance=10.0f,amount=value?toggle.value():1.0f-toggle.value();
            canvas.roundedFill(x+distance*amount,y+2.0f,20.0f,10.0f,5.0f,value?-1356212614:-1344396974);
            canvas.roundedOutline(x+1.0f+distance*amount,y+3.0f,18.0f,8.0f,2.5f,905969663);
            canvas.text(Font.TINY,context.componentText(option.get()?"on":"off"),x+distance*amount+10.0f,y+3.0f,-1,true);
            boolean arrowHover=hover&&hit(mouseX,mouseY)&&mouseY<y+20.0f&&mouseX>x+34.0f;
            float arrowAmount=option.expanded()?arrow.value():1.0f-arrow.value();
            canvas.push();canvas.translate(x+headerWidth-arrowWidth,y+7.0f,1.0);canvas.rotate(90.0f*arrowAmount,0.0f,0.0f,1.0f);
            canvas.texture(ARROW,-4.0f,-4.0f,8.0f,8.0f,arrowHover?-1:-1711276033);canvas.pop();
            if(option.expanded()){canvas.panel(x,y+14.0f+1.0f,width-2.0f,contentHeight+6.0f-14.0f,6.0f,548450480);renderChildren(canvas,mouseX,mouseY);}
        }
    }
}
