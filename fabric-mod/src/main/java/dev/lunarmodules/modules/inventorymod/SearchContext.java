package dev.lunarmodules.modules.inventorymod;

import java.util.*;
import java.util.function.LongSupplier;

/** C_03879 frame traversal and C_03872/C_03874/C_03875/C_03890 input/state. */
public final class SearchContext {
    public static final class State {
        public boolean source13687=true,mouseEnabled=true,source13689=true;
        public Rect clip;public String source13691;
        public boolean source13692=true,drawText=true,cull=true;
        public double scaleX=1,scaleY=1,scaleZ=1;
        public State(){}
        public State(State old){
            source13687=old.source13687;mouseEnabled=old.mouseEnabled;source13689=old.source13689;clip=old.clip;source13691=old.source13691;
            source13692=old.source13692;drawText=old.drawText;cull=old.source13687; // original f_13694 copies f_13687, not f_13694
            scaleX=old.scaleX;scaleY=old.scaleY;scaleZ=old.scaleZ;
        }
    }
    public record Field(InventorySearch.TextState state,boolean blink,boolean bar,String display){}
    private final LongSupplier clock;private final Deque<State> stack=new ArrayDeque<>();
    private final Map<String,Map<String,InventorySearch.TextState>> fields=new HashMap<>();
    private Map<String,List<InventorySearch.KeyEvent>> readyKeys=new HashMap<>(),pendingKeys=new HashMap<>();
    private Map<String,List<InventorySearch.MousePress>> readyClicks=new HashMap<>(),pendingClicks=new HashMap<>();
    private final Map<String,List<Rect>> regions=new HashMap<>();
    private List<Rect> previousRegions=new ArrayList<>(),currentRegions=new ArrayList<>();
    public final SearchDrag drag;
    public final SearchTooltips<Object,Object> tooltips;
    public final SearchCache cache;
    public final SearchEvents events=new SearchEvents();
    private SearchRuntime runtime;private DepthTree depths;private boolean fullFrame;
    private InventorySearch.Theme theme=InventorySearch.Theme.LIGHT;
    /** Includes the inherited no-op callbacks, in constructor/list source order. */
    public enum Helper {CACHE,CLIP,TOOLTIPS,TEXT,FILLS,FIELDS,ITEMS,SLOTS,PANELS,BUTTONS,MOUSE,KEYS,DEPTH}
    private static final List<Helper> HELPERS=List.of(Helper.CACHE,Helper.CLIP,Helper.TOOLTIPS,Helper.TEXT,Helper.FILLS,Helper.FIELDS,Helper.ITEMS,Helper.SLOTS,Helper.PANELS,Helper.BUTTONS,Helper.MOUSE,Helper.KEYS,Helper.DEPTH);
    public static List<Helper> helperOrder(){return HELPERS;}
    /** Persistent owned C_03877 instances. Passive starts/ends are the source's
     * inherited empty methods; active overrides call the actual local algorithms. */
    public class FrameHelper {
        private final Helper role;private final String source;
        private FrameHelper(Helper role,String source){this.role=role;this.source=source;}
        public final SearchContext owner(){return SearchContext.this;}public final Helper role(){return role;}public final String sourceClass(){return source;}
        void start(){}void end(){}
    }
    private final List<FrameHelper> helpers;
    private final SearchCanvas.FillBuffer fills;
    private boolean clipInstalled;
    public List<FrameHelper> helpers(){return Collections.unmodifiableList(helpers);}
    private String key;private Object screen;private InventorySearch.Canvas canvas;private boolean replacement,pressed,pendingRelease;
    private int mouseX,mouseY;private long lastKey;
    public SearchContext(LongSupplier clock){
        this.clock=Objects.requireNonNull(clock);
        cache=new SearchCache();FrameHelper cacheHelper=new FrameHelper(Helper.CACHE,"C_03882"){@Override void start(){cache.start();}@Override void end(){cache.end(currentKey());}};
        FrameHelper clipHelper=new FrameHelper(Helper.CLIP,"C_03889");
        tooltips=new SearchTooltips<>();FrameHelper tooltipHelper=new FrameHelper(Helper.TOOLTIPS,"C_03884"){@Override void end(){tooltips.end(SearchContext.this);}};
        FrameHelper textHelper=new FrameHelper(Helper.TEXT,"C_03886");
        fills=new SearchCanvas.FillBuffer();FrameHelper fillHelper=new FrameHelper(Helper.FILLS,"C_03887"){@Override void end(){flushFills();}};
        FrameHelper fieldHelper=new FrameHelper(Helper.FIELDS,"C_03890");
        FrameHelper itemHelper=new FrameHelper(Helper.ITEMS,"C_03885");
        drag=new SearchDrag();FrameHelper slotHelper=new FrameHelper(Helper.SLOTS,"C_03888"){@Override void end(){if(drag.releasePending())drag.end(screen,runtime.version,SearchContext.this::physicalPressed);}};
        FrameHelper panelHelper=new FrameHelper(Helper.PANELS,"C_03880");
        FrameHelper buttonHelper=new FrameHelper(Helper.BUTTONS,"C_03881");
        FrameHelper mouseHelper=new FrameHelper(Helper.MOUSE,"C_03875"){@Override void start(){mouseStart();}};
        FrameHelper keyHelper=new FrameHelper(Helper.KEYS,"C_03874"){@Override void start(){keyStart();}};
        FrameHelper depthHelper=new FrameHelper(Helper.DEPTH,"C_03873"){@Override void start(){DepthTree next=new DepthTree(runtime.scaledWidth,runtime.scaledHeight,0.0F);depths=next;if(canvas instanceof SearchCanvas painter){painter.depths(next);painter.logicalState(state());}}};
        helpers=new ArrayList<>(List.of(cacheHelper,clipHelper,tooltipHelper,textHelper,fillHelper,fieldHelper,itemHelper,slotHelper,panelHelper,buttonHelper,mouseHelper,keyHelper,depthHelper));
    }
    public String key(){return key;}public Object screen(){return screen;}public State state(){return stack.peek();}
    public int depth(){return stack.size();}
    public int mouseX(){return mouseX;}public int mouseY(){return mouseY;}
    public InventorySearch.Canvas canvas(){return canvas;}public SearchRuntime runtime(){return runtime;}
    public InventorySearch.Theme theme(){return theme;}public void theme(InventorySearch.Theme value){theme=Objects.requireNonNull(value);}
    public boolean physicalPressed(){return runtime.pressed();}
    public boolean culled(int x,int y,int width,int height){
        syncCanvasState();
        if(!state().cull)return false;
        int left=0,top=0,w=(int)(runtime.scaledWidth/state().scaleX),h=(int)(runtime.scaledHeight/state().scaleY);
        if(state().clip!=null){left=state().clip.left();top=state().clip.top();w=state().clip.width();h=state().clip.height();}
        return x+width<left||y+height<top||x>left+w||y>top+h;
    }
    private void flushFills(){if(fills.filling||canvas!=null)canvas.flush();}
    public void pushState(){flushFills();stack.push(new State(state()));syncCanvasState();}
    public void popState(){flushFills();stack.pop();updateClip();syncCanvasState();}
    public void intersectClip(int x,int y,int width,int height){Rect next=Rect.sized(x,y,width,height);state().clip=state().clip==null?next:state().clip.intersect(next);if(state().clip==null)state().clip=new Rect(-5000,-5000,0,0);updateClip();}
    public void replaceClip(int x,int y,int width,int height){state().clip=Rect.sized(x,y,width,height);updateClip();}
    private void updateClip(){
        if(canvas==null)return; // isolated input/state entry point has no native painter
        flushFills();
        if(clipInstalled){canvas.clearClip();clipInstalled=false;}
        if(cache.nesting()<=0&&state().clip!=null){canvas.clipState(state().clip,state().scaleX,state().scaleY);clipInstalled=true;}
    }
    private void syncCanvasState(){if(state()!=null&&canvas instanceof SearchCanvas painter)painter.logicalState(state());}
    /** C_03879.translate/m_22305 flush the fill helper before raw float matrices. */
    public void translate(double x,double y){flushFills();canvas.matrixTranslate((float)x,(float)y);}
    public void scale(float x,float y){flushFills();canvas.matrixScale(x,y);}
    public void coordinateScale(double x,double y,double z){state().scaleX*=x;state().scaleY*=y;state().scaleZ*=z;syncCanvasState();}
    public void source13691(String text){state().source13691=text==null?null:text.toLowerCase(Locale.ROOT);}
    /** Compatibility entry point for the isolated input-helper tests. Normal UI uses start/end. */
    public void startInput(String key,Object screen,int mouseX,int mouseY,boolean replacement){
        startInput(key,screen,mouseX,mouseY,replacement,null);
    }
    public void startInput(String key,Object screen,int mouseX,int mouseY,boolean replacement,InventorySearch.Canvas canvas){
        begin(key,screen,mouseX,mouseY,replacement,canvas);fullFrame=false;mouseStart();keyStart();
    }
    private void begin(String key,Object screen,int mouseX,int mouseY,boolean replacement,InventorySearch.Canvas canvas){
        if(this.screen!=null)throw new IllegalStateException("Called start twice before calling end!");
        this.screen=screen;this.key=key;this.canvas=canvas;this.replacement=replacement;this.mouseX=mouseX;this.mouseY=mouseY;
        stack.clear();stack.add(new State());
        if(canvas instanceof SearchCanvas painter)painter.attach(fills);
    }
    private void mouseStart(){
        readyClicks=pendingClicks;pendingClicks=new HashMap<>();
        boolean released=pendingRelease;pendingRelease=false;if(released)deferFocusClear();
        previousRegions=regions.get(currentKey());currentRegions=new ArrayList<>();regions.put(currentKey(),currentRegions);
    }
    private void keyStart(){
        readyKeys=pendingKeys;pendingKeys=new HashMap<>();
    }
    /** m_22260: publish identities and mouse first, then run all thirteen starts.
     * No finally cleanup is present in either the original or this implementation. */
    public void start(String key,Object screen,int mouseX,int mouseY,boolean replacement,InventorySearch.Canvas canvas,SearchRuntime runtime){
        begin(key,screen,mouseX,mouseY,replacement,canvas);this.runtime=runtime;fullFrame=true;
        for(FrameHelper helper:helpers)helper.start();
    }
    public void end(){
        if(screen==null)throw new IllegalStateException("Called end without calling start!");
        for(FrameHelper helper:helpers)helper.end();
        clearFrame();
    }
    public String currentKey(){if(key==null)throw new IllegalStateException("Calling getCurrentGuiId when not in a render call");return key;}
    private void clearFrame(){screen=null;key=null;if(canvas instanceof SearchCanvas painter)painter.detach();canvas=null;stack.clear();runtime=null;fullFrame=false;}
    public void endInput(){
        if(screen==null)throw new IllegalStateException("Called end without calling start!");
        if(fullFrame){end();return;}clearFrame();
    }
    public void atDepth(Rect bounds,Runnable paint){
        // C_00396 legacy dispatch has max=29, with no lower version bound.
        if(runtime.version<=29){float z=depths.query(bounds);canvas.translateZ(z);paint.run();canvas.depthBarrier();canvas.translateZ(-z);}else paint.run();
    }
    public void addDepth(Rect bounds,float value){if(runtime.version<=29)depths.add(bounds,depths.query(bounds)+value);}
    public float depthAt(Rect bounds){return depths.query(bounds);}
    public InventorySearch.TextState textState(String type,String context,String id){return fields.computeIfAbsent(context,ignored->new HashMap<>()).computeIfAbsent(type+"-"+id,ignored->new InventorySearch.TextState());}
    public boolean selected(String type,String id){return textState(type,key,id).selected;}
    public void select(String type,String context,String id){textState(type,context,id).selected=true;}
    public void removeTextContext(String context){fields.remove(context);}
    public boolean anySelected(String context){Map<String,InventorySearch.TextState> values=fields.get(context);if(values!=null)for(var state:values.values())if(state.selected)return true;return false;}
    public void deferFocusClear(){Map<String,InventorySearch.TextState> values=fields.get(key);if(values!=null)for(var state:values.values())if(state.selected)state.clearSelectionNextFrame=true;}
    public boolean queueKey(String context,InventorySearch.KeyEvent event){pendingKeys.computeIfAbsent(context,ignored->new ArrayList<>()).add(event);return anySelected(context);}
    /** Missing-context lists are newly allocated, while present-context lists are mutable live queues. */
    public List<InventorySearch.KeyEvent> keys(){return readyKeys.containsKey(key)?readyKeys.get(key):new ArrayList<>();}
    public boolean press(String ignoredContext,int x,int y,int button){
        if(button>1)return false;
        if(!replacement&&!previousRegions.stream().anyMatch(rect->rect.contains(x,y)))return false;
        pressed=true;return true;
    }
    public boolean release(String context,int x,int y,int button){
        if(button>1)return false;
        pendingRelease=true;if(!pressed)return false;pressed=false;
        pendingClicks.computeIfAbsent(context,ignored->new ArrayList<>()).add(new InventorySearch.MousePress(x,y,button));drag.releasePending(true);return true;
    }
    public boolean source13752(){return drag.releasePending();}
    /** Isolated input tests can supply a physical observation without a full frame. */
    public void endDrag(int version,java.util.function.BooleanSupplier physical){drag.end(screen,version,physical);}
    public void endDrag(int version){drag.end(screen,version,this::physicalPressed);}
    public InventorySearch.MousePress click(int x,int y,int width,int height){
        if(!state().mouseEnabled)return null;
        if(!replacement){Rect region=Rect.sized(x,y,width,height);if(state().clip!=null)region=region.intersect(state().clip);if(region!=null)currentRegions.add(region);}
        if(!readyClicks.containsKey(key))return null;
        Iterator<InventorySearch.MousePress> iterator=readyClicks.get(key).iterator();
        while(iterator.hasNext()){
            InventorySearch.MousePress click=iterator.next();
            if(inBounds(click.x(),click.y(),x,y,width,height)&&insideClip(click.x(),click.y())){iterator.remove();return click;}
        }
        return null;
    }
    private static boolean inBounds(int mx,int my,int x,int y,int width,int height){return mx>=x&&mx<=x+width&&my>=y&&my<=y+height;}
    public boolean insideClip(int x,int y){return state().clip==null||state().clip.contains(x,y);}
    public boolean hover(int x,int y,int width,int height){return inBounds(mouseX,mouseY,x,y,width,height)&&insideClip(mouseX,mouseY);}
    public Field prepareTextField(String id,int x,int y,int width,int height,String placeholder,boolean inset,InventorySearch.NativeInput editor){
        InventorySearch.TextState state=textState("textinput",key,id);state.width=width;state.height=height;
        int padding=inset?2:1;
        InventorySearch.MousePress click=click(x-4*padding,y-4*padding,width+8*padding,height+8*padding);
        if(click!=null){
            if(state.selected&&editor!=null)editor.handleMousePressOnState(state,click.button(),click.x()-x+6,click.y()-y);
            state.selected=true;state.clearSelectionNextFrame=false;lastKey=clock.getAsLong();
        }
        if(state.selected){
            for(InventorySearch.KeyEvent event:keys()){
                if(event.firstNativePredicate()&&event.secondNativePredicate())state.selected=false;
                if(editor!=null)editor.handleKeyEventOnState(state,event);
                lastKey=clock.getAsLong();
            }
            keys().clear();
        }
        boolean blink=(clock.getAsLong()-lastKey)%650L<325L;
        boolean bar=(state.cursor<state.text.length()||state.text.length()>=state.maxLength)&&state.selected;
        return new Field(state,blink,bar,display(placeholder,state,blink,bar));
    }
    public void finishTextField(Field field,int x,int y,int width,int height,boolean inset){
        if(field.state().clearSelectionNextFrame){field.state().selected=false;field.state().clearSelectionNextFrame=false;}
        int padding=inset?2:1;if(hover(x-4*padding,y-4*padding,width+8*padding,height+8*padding))tooltips.clear();
    }
    public long lastKey(){return lastKey;}
    static String display(String placeholder,InventorySearch.TextState state,boolean blink,boolean bar){
        String text=state.text;
        if(text.isEmpty()&&!state.selected)text="\u00a77"+placeholder;
        else if(state.selected){
            if(state.selection!=state.cursor){int low=Math.min(state.cursor,state.selection),high=Math.max(state.cursor,state.selection);text=state.text.substring(state.scroll,Math.max(state.scroll,low))+"\u00a79"+state.text.substring(low,high)+"\u00a7r"+state.text.substring(high);}
            else text=state.text.substring(state.scroll);
            if(blink&&!bar)text+="_";
        }
        return text;
    }
}
