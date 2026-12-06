package dev.lunarmodules.modules.packorganizer;

import java.text.Normalizer;
import java.util.*;

/** Pack-owned Boolean/category roots. No foreign feature or editor factory. */
public interface PackSettingView {
    Setting<?> option();
    float x(); float y(); float width(); float height(); boolean halfWidth(); boolean positioned();
    void layout(float x,float y,float width);
    boolean hit(float x,float y);
    default boolean tooltipHit(float x,float y){return hit(x,y);}
    boolean mouseDown(float x,float y,int button);
    boolean mouseUp(float x,float y,int button);
    boolean mouseDrag(float x,float y,int button);
    void render(PackSettingsScreen.Canvas canvas,float x,float y,boolean hover);
    void tooltip(PackSettingsScreen.Canvas canvas,float x,float y);
    void update(); void key(char character,Object key); boolean wheel(int direction); void close();
    default boolean tree(){return false;}
    default boolean categoryGroup(){return false;}
    default boolean categoryLabel(){return false;}
    default boolean search(String query){return false;}
    default List<PackSettingView> visibleChildren(){return List.of();}
    static PackSettingView create(Setting<?> option,SettingControl.Context context){
        if(option instanceof BooleanSetting bool)return new BooleanView(SettingControl.create(bool,context));
        if(option instanceof CategorySetting category)return new CategoryView(category,context);
        throw new UnsupportedOperationException("No Pack settings control for "+option.type());
    }
    static String normalize(String value){return Normalizer.normalize(value,Normalizer.Form.NFD).replaceAll("[^A-Za-z0-9.]","").toLowerCase();}
    static boolean matches(Setting<?> option,String query){
        String normalized=normalize(query),key=option.id()+"Description",description=option.translate(key);
        if(option.name().toLowerCase().contains(query)||option.id().toLowerCase().contains(query))return true;
        if(!key.equals(description)&&description.toLowerCase().contains(query))return true;
        for(String word:option.name().split(" "))if(normalize(word).startsWith(normalized))return true;
        return false;
    }
    static void description(Setting<?> option,PackSettingsScreen.Canvas c,float x,float y){
        String key=option.id()+"Description",text=option.translate(key);if(!text.equals(key)){
            c.translate(0.0,0.0,100.0);boolean clipped=c.scissorActive();int[] saved=clipped?c.saveScissor():null;
            List<String> lines=c.wrap(SettingControl.Font.TINY,text,150.0);float width=lines.size()>1?150.0f:c.width(SettingControl.Font.TOOLTIP,text);
            c.tooltipBackground(x+8.0f,y+6.0f,width+10.0f,8*lines.size()+5,4.0f,-1275068416);
            int line=0;for(String value:lines)c.text(SettingControl.Font.TOOLTIP,value,x+12.5f,y+9.0f+line++*8,-1,false);
            if(c.needsFlush())c.flush();if(clipped)c.restoreScissor(saved);c.translate(0.0,0.0,-100.0);
        }
    }
    final class BooleanView implements PackSettingView {
        private final SettingControl control;
        BooleanView(SettingControl control){this.control=control;}
        public SettingControl control(){return control;}
        public Setting<?> option(){return control.option();}
        public float x(){return control.x();}public float y(){return control.y();}public float width(){return control.width();}public float height(){return control.height();}public boolean halfWidth(){return control.halfWidth();}public boolean positioned(){return control.positioned();}
        public void layout(float x,float y,float width){control.layout(x,y,width);}public boolean hit(float x,float y){return control.hit(x,y);}
        public boolean mouseDown(float x,float y,int button){return control.mouseDown(x,y,button);}public boolean mouseUp(float x,float y,int button){return control.mouseUp(x,y,button);}public boolean mouseDrag(float x,float y,int button){return control.mouseDrag(x,y,button);}
        public void render(PackSettingsScreen.Canvas c,float x,float y,boolean hover){control.render(c,x,y,hover);}public void tooltip(PackSettingsScreen.Canvas c,float x,float y){control.tooltip(c,x,y);}
        public void update(){control.update();}public void key(char ch,Object key){control.key(ch,key);}public boolean wheel(int delta){return control.wheel(delta);}public void close(){control.close();}
        public boolean tree(){return control instanceof SettingControl.Tree;}public boolean search(String query){return control instanceof SettingControl.Tree tree&&tree.search(query);}
    }
    final class CategoryView extends PackWidget implements PackSettingView {
        private final CategorySetting option;
        private final boolean group;
        private final List<PackSettingView> children=new ArrayList<>(),matches=Collections.synchronizedList(new ArrayList<>());
        private String query="";
        private float totalHeight;
        CategoryView(CategorySetting option,SettingControl.Context context){
            super(context);this.option=option;String title=option.name().toUpperCase().replace(""," ").trim();group=!option.children().isEmpty();
            if(group){for(Setting<?> child:option.children())children.add(create(child,context));recalculate();}
        }
        public Setting<?> option(){return option;}
        public float height(){return option.hidden()?0.0f:group?totalHeight+3.0f:12.0f;}
        public boolean halfWidth(){return !group&&option.isSpacer();}
        public boolean tree(){return group;}public boolean categoryGroup(){return group;}public boolean categoryLabel(){return !group;}
        public List<PackSettingView> children(){return children;}
        public List<PackSettingView> visibleChildren(){return query.isBlank()?children:matches;}
        private boolean excluded(PackSettingView child){return !child.positioned()||child.option().hidden();}
        private void recalculate(){
            float first=0.0f,total=0.0f;boolean half=false;
            for(PackSettingView child:visibleChildren()){boolean nextHalf=child.halfWidth();float h=child.height();if(h!=0.0f){if(nextHalf){if(!half){half=true;first=h;}else{half=false;total+=Math.max(first,h);first=0.0f;}}else{if(half){half=false;total+=first;first=0.0f;}total+=h;}}}
            if(half)total+=first;totalHeight=total+8.0f;
        }
        public void layout(float x,float y,float width){
            if(!group){super.layout(x,y,width,height());return;}
            x+=14.0f;super.layout(x,y,width,height());float rowHeight=0.0f;int column=0;float rowY=y+8.0f;
            for(PackSettingView child:children){
                if(!query.isBlank()&&!matches.contains(child))child.layout(x-width,y,width);
                else if(!child.option().hidden()){
                    boolean half=child.halfWidth();float childWidth=half?width/2.0f:width;
                    if(column==2){column=0;rowY+=rowHeight;rowHeight=0.0f;}
                    if(!half){column=0;rowY+=rowHeight;rowHeight=0.0f;}
                    child.layout(x+column*(width/2.0f),rowY+3.0f,childWidth+-4.0f);
                    if(child.height()>rowHeight)rowHeight=child.height();
                    if(!half){rowY+=rowHeight;rowHeight=0.0f;}else column++;
                }
            }recalculate();
        }
        public boolean search(String value){
            if(!group)return false;query=value;value=value.toLowerCase();
            if(value.isBlank()){for(PackSettingView child:children)if(child.tree())child.search(value);return false;}
            matches.clear();if(matches(option,value)){matches.addAll(children);return true;}
            boolean found=false;for(PackSettingView child:children){boolean match=child.tree()?child.search(value):!child.categoryLabel()&&matches(child.option(),value);if(match){matches.add(child);found=true;}}return found;
        }
        private boolean unobstructed(PackSettingView child,float x,float y){for(int i=children.size()-1;i>=0;i--){PackSettingView other=children.get(i);if(other==child)break;if(other.hit(x,y))return false;}return true;}
        public boolean mouseDown(float x,float y,int button){
            if(!group||!enabled.getAsBoolean())return false;
            for(PackSettingView child:children)if(!excluded(child)&&child.hit(x,y)&&child.mouseDown(x,y,button)){context.clickSound();recalculate();return true;}return false;
        }
        public boolean mouseDrag(float x,float y,int button){if(!group||!enabled.getAsBoolean())return false;for(PackSettingView child:children)if(child.hit(x,y)&&unobstructed(child,x,y)&&child.mouseDrag(x,y,button)){context.clickSound();recalculate();return true;}return false;}
        public boolean mouseUp(float x,float y,int button){if(!group||!enabled.getAsBoolean())return false;for(PackSettingView child:children)if(!excluded(child)&&child.mouseUp(x,y,button)&&child.hit(x,y)){recalculate();return true;}return false;}
        public void update(){if(group)for(PackSettingView child:children)if(child.positioned())child.update();}
        public void key(char ch,Object key){if(group)for(PackSettingView child:children)if(child.positioned())child.key(ch,key);}
        public boolean wheel(int delta){if(group)for(PackSettingView child:children)if(child.positioned()&&child.wheel(delta))return true;return false;}
        public void close(){if(group)for(PackSettingView child:children)if(child.positioned())child.close();}
        public void render(PackSettingsScreen.Canvas c,float mouseX,float mouseY,boolean hover){
            if(!group){c.hostText(PackSettingsScreen.Font.CATEGORY,option.get().toUpperCase(),x+(option.isHeading()?0.0f:8.0f),y+3.0f,option.color());return;}
            c.hostText(PackSettingsScreen.Font.CATEGORY,option.get().toUpperCase(),x-6.0f,y+3.0f,1356059603);
            for(PackSettingView child:visibleChildren())if(!excluded(child)){child.render(c,mouseX,mouseY,child.hit(mouseX,mouseY));if(child.tooltipHit(mouseX,mouseY))child.tooltip(c,mouseX,mouseY);}
        }
        public void tooltip(PackSettingsScreen.Canvas c,float mouseX,float mouseY){
            if(!group||mouseX<x+width&&mouseY<y+8.0f)description(option,c,mouseX,mouseY);
            else for(PackSettingView child:visibleChildren())if(!excluded(child)&&child.tooltipHit(mouseX,mouseY))child.tooltip(c,mouseX,mouseY);
        }
    }
}
