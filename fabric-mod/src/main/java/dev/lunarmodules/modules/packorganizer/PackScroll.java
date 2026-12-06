package dev.lunarmodules.modules.packorganizer;

/** The C_02115 m_09969/m_09973 pair used by C_01981, including its residual
 * inertia test, float intermediates and independently sampled mouse state. */
public final class PackScroll extends PackWidget {
    @FunctionalInterface public interface Parent {boolean hit(float x,float y);}
    public interface Primitives {boolean leftMouseDown();}
    public interface Canvas {
        void push(); void pop(); void translate(double x,double y,double z);
        void fill(float x,float y,float width,float height,int color);
    }
    /** C_04841's shared stencil-emulator translation is local arithmetic. */
    public static final class Offset {
        private float value;
        public float value(){return value;}
        void add(float delta){value+=delta;} void subtract(float delta){value-=delta;}
    }
    private final Parent parent;
    private final Primitives primitives;
    private final Offset sharedOffset;
    private final boolean alwaysEnabled;
    private double velocity;
    private float scroll,contentHeight,previous;
    private boolean paging,clamp,dragging,wheelEnabled;
    public PackScroll(SettingControl.Context context,Parent parent,Primitives primitives,Offset offset){this(context,parent,primitives,offset,false);}
    public PackScroll(SettingControl.Context context,Parent parent,Primitives primitives,Offset offset,boolean alwaysEnabled){super(context);this.parent=parent;this.primitives=primitives;sharedOffset=offset;this.alwaysEnabled=alwaysEnabled;}
    @Override public boolean hit(float mouseX,float mouseY){return mouseX>=x&&mouseX<=x+width&&mouseY>y&&mouseY<y+height;}
    public boolean mouseDown(float mouseX,float mouseY,int button){if(!enabled.getAsBoolean())return false;if(hit(mouseX,mouseY)){dragging=true;return true;}return false;}
    public boolean wheel(int delta){if(delta!=0&&wheelEnabled&&contentHeight>=height){velocity+=delta/3.0f;return true;}return false;}
    public float scroll(){return scroll;} public void scroll(float value){scroll=value;}
    public double velocity(){return velocity;} public void velocity(double value){velocity=value;}
    public float contentHeight(){return contentHeight;} public void contentHeight(float value){contentHeight=value;}
    public boolean dragging(){return dragging;} public boolean paging(){return paging;}
    public boolean scrollable(){return contentHeight>height;}
    public boolean wheelEnabled(){return wheelEnabled;}
    public void begin(Canvas canvas,float mouseX,float mouseY,boolean hover){
        wheelEnabled=alwaysEnabled||parent!=null&&parent.hit(mouseX,mouseY);
        if(parent!=null&&!parent.hit(mouseX,mouseY)&&velocity!=0.0)velocity=0.0;
        double step=Math.round(velocity/5.0);velocity-=step;
        if(velocity!=0.0)scroll=(float)(scroll+step);
        if(clamp){if(scroll<-contentHeight+height){scroll=-contentHeight+height;velocity=0.0;}if(scroll>0.0f){scroll=0.0f;velocity=0.0;}}
        sharedOffset.add(scroll);canvas.push();canvas.translate(0.0,scroll,0.0);
    }
    public void end(Canvas canvas,float mouseX,float mouseY,boolean hover){
        clamp=true;canvas.pop();sharedOffset.subtract(scroll);boolean overflow=scrollable();
        if(paging&&(!primitives.leftMouseDown()||!hit(mouseX,mouseY)||!hover))paging=false;
        if(dragging&&!primitives.leftMouseDown())dragging=false;
        float viewport=height,content=contentHeight,percentage=viewport/content*100.0f;
        float thumb=viewport/100.0f*percentage,translated=scroll/100.0f*percentage;
        if(primitives.leftMouseDown()&&dragging){float relative=mouseY-y,fraction=relative/height;scroll=-(contentHeight*fraction)+thumb/2.0f+fraction;}
        if(overflow){
            float viewportAgain=height;
            boolean overThumb=mouseX>=x&&mouseX<=x+width&&mouseY>y-translated&&mouseY<y+thumb-translated;
            if(paging){
                if(scroll!=previous&&previous!=thumb/2.0f&&previous!=thumb/2.0f+-contentHeight+viewportAgain){if(mouseY>y+thumb-thumb/4.0f-translated)scroll-=content/7.0f;else if(mouseY<y+thumb/4.0f-translated)scroll+=content/7.0f;previous=scroll;}
                else if(mouseY>y+thumb-thumb/4.0f-translated||mouseY<y+thumb/4.0f-translated)previous=1.0f;
            }
            if(scroll<-contentHeight+viewportAgain){scroll=-contentHeight+viewportAgain;velocity=0.0;}
            if(scroll>0.0f){scroll=0.0f;velocity=0.0;}
            canvas.fill(x,y,width,height,540884285);
            canvas.fill(x,y-translated,width,thumb,!hover||!overThumb&&(!primitives.leftMouseDown()||!dragging)?551740130:1625481954);
        }
        if(!overflow&&scroll!=0.0f)scroll=0.0f;
    }
}
