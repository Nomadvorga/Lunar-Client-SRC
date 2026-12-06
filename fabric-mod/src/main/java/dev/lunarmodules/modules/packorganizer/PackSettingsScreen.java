package dev.lunarmodules.modules.packorganizer;

import java.util.*;

/** Concrete childless, non-HUD Pack specialization of C_01981/C_02045.
 * Raster/font/game bridges are typed primitives; host policy is local. */
public final class PackSettingsScreen extends PackWidget {
    public enum Font { TITLE,DESCRIPTION,CATEGORY,SEARCH }
    public interface Gui {void initGui();default float height(){return 0.0f;}}
    /** Native C_02046 and C_01996 observations used by C_02045.m_09519. */
    public interface MainGui extends Gui {float panelHeight();}
    public interface AlternateGui extends Gui {float alternateHeight();}
    public interface ScreenBridge {Gui gui();}
    public interface Parent {void clearSearch();void showList();void selectPage(int index);}
    /** clickSound uses the shared SettingUiContext.Feedback lifetime. Its sound
     * primitive maps the original version trait true to gui.button.press and
     * false to ui.button.click; the compatibility name is not an era test. */
    public interface Context extends SettingControl.Context,PackScroll.Primitives,PackSearch.Primitives {
        Object currentScreen();
        SettingScale.Source scaleSource();
        List<String> hostWrap(Font font,String text,double width);
    }
    public interface Canvas extends SettingControl.Canvas,PackScroll.Canvas,PackClipStack.Primitives {
        float hostText(Font font,String text,float x,float y,int color);
        float hostWidth(Font font,String text);int hostFontHeight(Font font);
        void hostPanel(float x,float y,float width,float height,float radius,int color,boolean topLeft,boolean topRight,boolean bottomLeft,boolean bottomRight);
        void icon(String location,float scale,float x,float y,int color);
        void searchBackground(float x,float y,float width,float height,float radius,int background,int border,int color);
        void cursorRectangle(float left,float top,float right,float bottom,int color);
        void selectionBegin();void selectionRectangle(float x,float y,float width,float height,int color);void selectionEnd();void ibeam();
    }
    public static final String BACK_ICON="lunar:icons/settings/arrow-left-32x32.png",RESET_ICON="lunar:icons/reset-settings-24x24.png";
    private final PackOrganizer owner;
    private final Context ui;
    private final Parent parent;
    private final PackClipStack clips;
    private final List<PackSettingView> roots=Collections.synchronizedList(new ArrayList<>());
    private final String title;
    private final PackScroll scroll;
    private final PackSearch search;
    private final Reset reset;
    private Set<Setting<?>> hidden=new HashSet<>();
    private boolean first=true,clearActive;
    private PackSettingView pending,active;
    public PackSettingsScreen(PackOrganizer owner,Context context,Parent parent,PackClipStack clips,PackScroll.Offset offset){
        super(context);this.owner=owner;ui=context;this.parent=parent;this.clips=clips;
        OwnerLifecycle.Details details=details();title=(details!=null?details.name().toUpperCase():PackOrganizer.ID.replace("_"," ")).replace(""," ").trim();
        scroll=new PackScroll(context,this::hit,context,offset);
        search=new PackSearch(context,context,()->{for(PackSettingView root:roots)if(root.tree())root.search(searchText());});reset=new Reset();
        construct();PanelState panel=owner.owner().traits().get(OwnerTraits.PANEL);if(panel!=null)panel.reset(true);
    }
    private OwnerLifecycle.Details details(){return owner.owner().traits().get(OwnerTraits.DETAILS);}
    private SettingsRegistry options(){return owner.owner().traits().get(OwnerTraits.OPTIONS);}
    private String searchText(){return search.text();}
    public PackOrganizer owner(){return owner;}public String title(){return title;}
    public List<PackSettingView> roots(){return roots;}public PackScroll scroll(){return scroll;}public PackSearch search(){return search;}
    public boolean hasPositionReset(){return false;}
    public float resetX(){return reset.x();}public float resetY(){return reset.y();}
    public boolean first(){return first;}public Set<Setting<?>> hidden(){return Set.copyOf(hidden);}
    public void pending(PackSettingView target){pending=target;}public PackSettingView pending(){return pending;}
    public void active(PackSettingView value){active=value;}public PackSettingView active(){return active;}public void clearActiveAfterInput(boolean value){clearActive=value;}
    public void construct(){SettingsRegistry settings=options();if(settings!=null)for(Setting<?> option:settings.roots())roots.add(PackSettingView.create(option,ui));}
    private void back(){parent.clearSearch();parent.showList();parent.selectPage(0);}
    public void resetDefaults(){
        SettingsRegistry settings=options();if(settings!=null)for(Setting<?> option:new ArrayList<>(settings.all()))option.reset();
        // C_04277.m_15199 is empty for the concrete Pack owner.
        ((ScreenBridge)ui.currentScreen()).gui().initGui();
    }
    public void refreshChildren(){/* C_01981.m_09263: no C_02090 roots or child trait. */}
    public void refreshSettings(){roots.clear();SettingsRegistry settings=options();if(settings!=null)for(Setting<?> option:settings.roots())roots.add(PackSettingView.create(option,ui));}
    public void opened(){/* Concrete Pack does not implement C_01995. */}
    public void onClose(){/* Concrete Pack does not implement C_01995. */}
    public void update(){for(PackSettingView root:roots)if(root.positioned())root.update();search.update();}
    @Override public void layout(float left,float top,float width,float height){
        super.layout(left,top,width,height);float start=top+27.0f,right=left+width;
        reset.layout(right-4.0f-18.0f,top+6.0f,14.0f,14.0f);search.layout(right-100.0f-8.0f-18.0f,top+6.0f,100.0f,14.0f);
        float descriptionHeight=0.0f;OwnerLifecycle.Details details=details();
        if(details!=null){String description=details.description();if(description!=null&&!description.equalsIgnoreCase("")&&!description.equals("description")){
            descriptionHeight+=ui.hostWrap(Font.DESCRIPTION,description,width-12.0f).size()*8.0f+8.0f;
            boolean authors=details.originalAuthors()!=null&&!details.originalAuthors().isEmpty();if(authors){String text=ui.componentText("originalAuthors")+String.join(", ",details.originalAuthors());descriptionHeight+=ui.hostWrap(Font.DESCRIPTION,text,width-12.0f).size()*8.0f+4.0f;}
        }}
        start+=descriptionHeight;scroll.layout(left+width-6.0f,start,4.0f,height-40.0f-descriptionHeight);
        Set<Setting<?>> nowHidden=new HashSet<>();width-=30.0f;float rowHeight=0.0f,rowY=start;int column=0;List<PackSettingView> filtered=new ArrayList<>();
        if(!search.text().isEmpty()){
            String normalized=PackSettingView.normalize(search.text());for(PackSettingView root:roots)if(matches(normalized,root))filtered.add(root);
            // C_02090 identity dedup has no candidates in this concrete owner.
            filtered.removeIf(root->root.categoryGroup()&&root.visibleChildren().isEmpty());
        }
        for(int index=0;index<roots.size();index++){
            PackSettingView root=roots.get(index);
            if(!search.text().isEmpty()&&!filtered.contains(root))root.layout(left-width,top,width);
            else if(root.option().hidden())nowHidden.add(root.option());
            else {
                boolean half=root.halfWidth(),category=root.option() instanceof CategorySetting;float cell=half?width/2.0f:width;
                if(column==2){column=0;rowY+=rowHeight;rowHeight=0.0f;}
                if(!half){column=0;rowY+=rowHeight;rowHeight=0.0f;}
                root.layout(left+(category?0.0f:15.0f)+column*(width/2.0f),rowY,cell);
                if(root.height()>rowHeight)rowHeight=root.height();
                if(!half){rowY+=rowHeight;rowHeight=0.0f;}else {if(index==roots.size()-1)rowY+=rowHeight;column++;}
            }
        }
        if(!nowHidden.equals(hidden)&&!first){
            roots.removeIf(this::removeHidden);hidden.removeAll(nowHidden);for(Setting<?> option:hidden)roots.add(PackSettingView.create(option,ui));
            SettingsRegistry settings=options();if(settings!=null){List<Setting<?>> order=new ArrayList<>(settings.roots());roots.sort(Comparator.comparingInt(root->order.indexOf(root.option())));}
        }
        if(!first)hidden=nowHidden;first=false;scroll.contentHeight(rowY-start+4.0f);
        if(pending!=null){scroll.scroll(-(pending.y()-start));pending=null;}
    }
    private boolean matches(String query,PackSettingView root){
        if(root.categoryLabel())return false;if(root.tree()&&root.search(query))return true;
        if(root.option().name().toLowerCase().contains(query))return true;
        for(String word:root.option().name().split(" "))if(PackSettingView.normalize(word).startsWith(query))return true;return false;
    }
    private boolean removeHidden(PackSettingView root){Setting<?> option=root.option();if(option.hidden())return true;if(option instanceof CategorySetting){for(Setting<?> child:option.children())if(!child.hidden())return false;return true;}return false;}
    public boolean mouseDown(float mouseX,float mouseY,int button){
        if(!enabled.getAsBoolean())return false;
        for(PackSettingView root:roots)if(root.mouseUp(mouseX,mouseY,button))return true;
        if(reset.hit(mouseX,mouseY)){resetDefaults();return true;}
        if(button==1&&search.hit(mouseX,mouseY)){search.text("");return false;}
        if(search.hit(mouseX,mouseY))return search.mouseDown(mouseX,mouseY,button);
        if(hit(mouseX,mouseY)&&mouseY>=y+3.0f&&mouseY<y+21.0f&&mouseX>=4.0f&&mouseX<=mouseX+25.0f){back();return true;}
        if(mouseY>=scroll.y()-1.0f)for(PackSettingView root:roots)if(!root.option().hidden()&&root.hit(mouseX,mouseY-scroll.scroll()))return root.mouseDown(mouseX,mouseY-scroll.scroll(),button);
        return scroll.hit(mouseX,mouseY)?scroll.mouseDown(mouseX,mouseY,button):false;
    }
    public boolean mouseUp(float mouseX,float mouseY,int button){return enabled.getAsBoolean()&&search.mouseUp(mouseX,mouseY,button);}
    public boolean mouseDrag(float mouseX,float mouseY,int button){
        if(!enabled.getAsBoolean())return false;
        if(active!=null&&active.hit(mouseX,mouseY)&&unobstructed(active,mouseX,mouseY)&&active.mouseDrag(mouseX,mouseY,button)){ui.clickSound();if(clearActive)active=null;return true;}
        for(PackSettingView root:roots)if(root.hit(mouseX,mouseY)&&unobstructed(root,mouseX,mouseY)&&root.mouseDrag(mouseX,mouseY,button)){ui.clickSound();return true;}return false;
    }
    public boolean unobstructed(PackSettingView target,float mouseX,float mouseY){
        if(target==active)return true;
        for(int index=roots.size()-1;index>=0;index--){PackSettingView other=roots.get(index);if(other==target)break;if(active!=null&&active.hit(mouseX,mouseY))return false;if(other.hit(mouseX,mouseY))return false;}return true;
    }
    public void key(char character,PackSearch.Key key){
        if(key==PackSearch.Key.ESCAPE){if(search.editing())search.editing(false);else for(PackSettingView root:roots)root.key(character,key);}
        else if(!search.key(character,key)){
            // Boolean/category families have no C_02039 editor/attention leaf.
            if(key==PackSearch.Key.BACK||key==PackSearch.Key.LEFT){back();return;}
            for(PackSettingView root:roots)if(root.positioned())root.key(character,key);
        }
    }
    public boolean wheel(int delta){for(PackSettingView root:roots)if(root.positioned()&&root.wheel(delta))return true;return scroll.wheel(delta);}
    public boolean editing(){return search.editing();}
    public void close(){for(PackSettingView root:roots)if(root.positioned())root.close();}
    public float screenHeight(){
        float value=0.0f;if(ui.currentScreen() instanceof ScreenBridge bridge){if(bridge.gui() instanceof MainGui gui)value=gui.panelHeight();else if(bridge.gui() instanceof AlternateGui gui)value=gui.alternateHeight();else value=bridge.gui().height();}return value;
    }
    private boolean onscreen(PackSettingView root){boolean above=root.y()+root.height()+scroll.scroll()<scroll.y(),below=root.y()+scroll.scroll()>scroll.y()+scroll.boxHeight();return !above&&!below;}
    public void render(Canvas c,float mouseX,float mouseY,boolean hover){
        c.hostPanel(x,y,width,25.0f,8.0f,889192448,true,true,false,false);c.hostPanel(x,y+25.0f,width,height-25.0f,12.0f,536870912,false,false,true,true);c.fill(x,y+24.0f,width,1.0f,553648127);c.hostText(Font.TITLE,title,x+30.0f,y+7.0f,-1);
        float descriptionHeight=0.0f;OwnerLifecycle.Details details=details();
        if(details!=null){String description=details.description();if(description!=null&&!description.isEmpty()&&!description.equals("description")){
            List<String> lines=ui.hostWrap(Font.DESCRIPTION,description,width-12.0f);int line=0;for(String text:lines)c.hostText(Font.DESCRIPTION,text,x+6.0f,y+28.0f+line++*8.0f+0.5f,-1);
            descriptionHeight+=line*8.0f+8.0f;boolean authors=details.originalAuthors()!=null&&!details.originalAuthors().isEmpty();int authorLine=0;
            if(authors){String text=ui.componentText("originalAuthors")+String.join(", ",details.originalAuthors());for(String value:ui.hostWrap(Font.DESCRIPTION,text,width-12.0f))c.hostText(Font.DESCRIPTION,value,x+6.0f,y+24.0f+descriptionHeight+authorLine++*8.0f+0.5f,-1);descriptionHeight+=authorLine*8.0f+4.0f;}
            c.fill(x,y+24.0f+(authors?2.0f:0.0f),width,descriptionHeight,352321536);c.fill(x,y+25.0f+(authors?3.0f:0.0f)+line*8.0f+authorLine*8.0f+8.0f,width,1.0f,553648127);
        }}
        c.icon(BACK_ICON,8.0f,x+7.0f,y+4.0f,-1);if(hit(mouseX,mouseY)&&mouseY>y+3.0f&&mouseY<y+21.0f&&mouseX>=x+4.0f&&mouseX<=x+25.0f)c.icon(BACK_ICON,8.0f,x+7.0f,y+4.0f,-1);
        reset.render(c,mouseX,mouseY,hover);search.render(c,mouseX,mouseY);
        c.push();float screenHeight=screenHeight();SettingScale.Source source=ui.scaleSource();clips.push(c,(int)x,(int)(y+26.0f+descriptionHeight),(int)(x+width),(int)(y+height),(int)(source.resolution().factor()*SettingScale.scale(source)),(int)screenHeight);
        scroll.begin(c,mouseX,mouseY,hover);
        for(PackSettingView root:roots)if(onscreen(root))root.render(c,mouseX,mouseY-scroll.scroll(),hover&&mouseY>=scroll.y()-1.0f&&unobstructed(root,mouseX,mouseY));
        if(active!=null)active.render(c,mouseX,mouseY-scroll.scroll(),hover&&unobstructed(active,mouseX,mouseY));
        scroll.end(c,mouseX,mouseY,hover);clips.pop(c);c.pop();
        for(PackSettingView root:roots)if(onscreen(root)&&root.tooltipHit(mouseX,mouseY-scroll.scroll()))root.tooltip(c,mouseX,mouseY);
    }
    private final class Reset extends PackWidget {
        private boolean hovered;private long start;
        Reset(){super(ui);}
        private float amount(boolean value){if(value&&!hovered){hovered=true;start=ui.nowMillis();}else if(hovered&&!value){hovered=false;start=ui.nowMillis();}if(start!=0L&&start+125L-ui.nowMillis()>0L){if(start+125L-ui.nowMillis()<=0L)return 1.0f;return (float)(125L-(start+125L-ui.nowMillis()))/125.0f;}return value?1.0f:0.0f;}
        void render(Canvas c,float mouseX,float mouseY,boolean hover){boolean over=hover&&hit(mouseX,mouseY);float alpha=0.65f+0.25f*amount(over);int color=((int)(alpha*255.0f+0.5f)&255)<<24|0xFFFFFF;c.texture(RESET_ICON,x+1.0f,y+1.0f,width-2.0f,height-2.0f,color);if(over){String text=ui.componentText("resetToDefaults");float measured=c.hostWidth(Font.DESCRIPTION,text);c.tooltipBackground(mouseX+8.0f,mouseY+6.0f,measured+10.0f,14.0f,4.0f,-1879048192);c.hostText(Font.DESCRIPTION,text,mouseX+12.5f,mouseY+9.0f,-1);}}
    }
}
