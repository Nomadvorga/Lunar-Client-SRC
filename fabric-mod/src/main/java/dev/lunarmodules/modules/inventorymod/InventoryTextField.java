package dev.lunarmodules.modules.inventorymod;

import java.util.function.Function;
import static dev.lunarmodules.modules.inventorymod.InventoryControls.*;

/** Local C_02052/C_02083 text, selection, scrolling, key and draw orchestration.
 * Font measurements and the selection blend/cursor operations are primitives. */
public class InventoryTextField {
    protected final Context context;private final Font font;private final String placeholder;
    private String text="",icon;private int maximum=256,cursor,selection,scroll,ticks,color,outline,fill;
    private boolean clearRight=true,visible=true,background=true,autoFocus=true,enabled=true,password,editing;
    private Function<String,String> filter=value->value;private Runnable focus,enter,cursorMoved;
    private float x,y,width,height;
    public InventoryTextField(Context context,Font font,String placeholder,int color,int outline){this.context=context;this.font=font;this.placeholder=placeholder;this.color=color;this.outline=outline;}
    public InventoryTextField(Context context,Font font,String placeholder,int color,int outline,String icon){this(context,font,placeholder,color,outline);this.icon=icon;}
    public String text(){return text;}public int cursor(){return cursor;}public int selection(){return selection;}public int scroll(){return scroll;}public int ticks(){return ticks;}public int maximum(){return maximum;}
    public void maximum(int value){maximum=value;}public void scroll(int value){scroll=value;}public void filter(Function<String,String> value){filter=value;}public void onFocus(Runnable value){focus=value;}public void onEnter(Runnable value){enter=value;}public void onCursorMoved(Runnable value){cursorMoved=value;}
    public void enabled(boolean value){enabled=value;}public void visible(boolean value){visible=value;}public void password(boolean value){password=value;}public void clearRight(boolean value){clearRight=value;}
    public void background(boolean value){background=value;}public boolean editing(){return editing;}
    public void fill(int value){fill=value;}public void color(int value){color=value;}
    /** m_09701 invokes the focus callback before assigning editing, even on true/true. */
    public void editing(boolean value){if(value&&!editing)ticks=0;if(value&&focus!=null)focus.run();editing=value;}
    public void x(float value){float scale=context.port().scale();x=Math.round(value*scale)/scale;}public void width(float value){width=value;}
    public float x(){return x;}public float y(){return y;}public float width(){return width;}public float height(){return height;}
    public void layout(float x,float y,float width,float height){float scale=context.port().scale();this.x=Math.round(x*scale)/scale;scale=context.port().scale();this.y=Math.round(y*scale)/scale;this.width=width;this.height=height;}
    public boolean hover(float mx,float my){return mx>x&&mx<x+width&&my>y&&my<y+height;}
    public boolean press(float mx,float my,int button){boolean over=hover(mx,my);if(clearRight&&button==1&&over)set("");if(autoFocus)editing(over);if(editing&&button==0){float relative=mx-x;if(background)relative-=4;if(icon!=null)relative-=12;String shown=trim(text.substring(scroll),available(),false);cursor(trim(shown,relative,false).length()+scroll);}return true;}
    public boolean release(float mx,float my,int button){if(editing)editing(false);return false;}
    public void click(float pixel){String shown=trim(text.substring(scroll),available(),false);cursor(trim(shown,pixel,false).length()+scroll);}
    public float available(){return background?width-8-(icon!=null?12:0):width-6-(icon!=null?18:0);}
    public void update(){ticks++;}
    public void set(String value){text=value.length()>maximum?value.substring(0,maximum):value;cursor(text.length());}
    public String selected(){return text.substring(Math.min(cursor,selection),Math.max(cursor,selection));}
    public static boolean allowed(char value){return value!=167&&value>=32&&value!=127;}
    private static String allowed(String value){StringBuilder out=new StringBuilder();for(char c:value.toCharArray())if(allowed(c))out.append(c);return out.toString();}
    /** Preserve m_09687's asymmetric capacity expression for reverse selections. */
    public void insert(String value){String next="",filtered=filter.apply(allowed(value));int lo=Math.min(cursor,selection),hi=Math.max(cursor,selection),capacity=maximum-text.length()-(lo-selection);if(text.length()>0)next+=text.substring(0,lo);int inserted;if(capacity<filtered.length()){next+=filtered.substring(0,capacity);inserted=capacity;}else{next+=filtered;inserted=filtered.length();}if(text.length()>0&&hi<=text.length())next+=text.substring(hi);text=next;move(lo-selection+inserted);}
    public void deleteWords(int count){if(!text.isEmpty()){if(selection!=cursor)insert("");else delete(word(count,cursor,true)-cursor);}}
    public void delete(int count){if(!text.isEmpty()){if(selection!=cursor)insert("");else{boolean backwards=count<0;int lo=backwards?cursor+count:cursor,hi=backwards?cursor:cursor+count;String next="";if(lo>=0)next=text.substring(0,lo);if(hi<text.length())next+=text.substring(hi);text=next;if(backwards)move(count);}}}
    public int word(int count,int at,boolean spaces){boolean backwards=count<0;for(int n=0;n<Math.abs(count);n++){if(!backwards){int end=text.length();at=text.indexOf(32,at);if(at==-1)at=end;else while(spaces&&at<end&&text.charAt(at)==' ')at++;}else{while(spaces&&at>0&&text.charAt(at-1)==' ')at--;while(at>0&&text.charAt(at-1)!=' ')at--;}}return at;}
    public void move(int amount){cursor(selection+amount);}
    public void cursor(int value){cursor=value;int end=text.length();if(cursor<0)cursor=0;if(cursor>end)cursor=end;selection(cursor);if(cursorMoved!=null)cursorMoved.run();}
    public void selection(int value){int end=text.length();if(value>end)value=end;if(value<0)value=0;selection=value;if(font!=null){if(scroll>end)scroll=end;float available=available();String shown=trim(text.substring(scroll),available,false);int last=shown.length()+scroll;if(value==scroll)scroll-=trim(text,available,true).length();if(value>last)scroll+=value-last;else if(value<=scroll)scroll-=scroll-value;if(scroll<0)scroll=0;if(scroll>end)scroll=end;}}
    private String trim(String value,float max,boolean reverse){return InventoryScalarControls.trim(context.port(),font,value,max,reverse);}
    /** m_09697 tests control characters before key identity, with source short circuits. */
    public boolean handle(char character,Input.Key key){if(!editing)return false;Port p=context.port();switch(character){case 1-> {cursor(text.length());selection(0);return true;}case 3->{p.clipboard(selected());return true;}case 22->{if(enabled)insert(p.clipboard());return true;}case 24->{p.clipboard(selected());if(enabled)insert("");return true;}default->{}}
        switch(key){case KEY_BACK->{if(p.control()){if(enabled)deleteWords(-1);}else if(enabled)delete(-1);return true;}
            case KEY_HOME->{if(p.down(Input.Key.KEY_LSHIFT))selection(0);else cursor(0);return true;}
            case KEY_LEFT->{if(p.down(Input.Key.KEY_LSHIFT)){if(p.control())selection(word(-1,selection,true));else selection(selection-1);}else if(p.control())cursor(word(-1,cursor,true));else move(-1);return true;}
            case KEY_RIGHT->{if(p.down(Input.Key.KEY_LSHIFT)){if(p.control())selection(word(1,selection,true));else selection(selection+1);}else if(p.control())cursor(word(1,cursor,true));else move(1);return true;}
            case KEY_END->{if(p.down(Input.Key.KEY_LSHIFT))selection(text.length());else cursor(text.length());return true;}
            case KEY_DELETE->{if(p.control()){if(enabled)deleteWords(1);}else if(enabled)delete(1);return true;}
            case KEY_RETURN->{if(enter!=null)enter.run();return true;}
            default->{boolean alt=p.down(Input.Key.KEY_LMENU)||p.down(Input.Key.KEY_RMENU);if(p.control()&&!alt&&!(p.down(Input.Key.KEY_LSHIFT)||p.down(Input.Key.KEY_RSHIFT))){switch(key){case KEY_A->{cursor(text.length());selection(0);return true;}case KEY_C->{p.clipboard(selected());return true;}case KEY_X->{p.clipboard(selected());if(enabled)insert("");return true;}case KEY_V->{if(enabled)insert(p.clipboard());return true;}default->{}}}String input=String.valueOf(character),filtered=filter.apply(input);if(!filtered.equals(input)&&!allowed(character))return false;if(enabled)insert(Character.toString(character));return true;}}
    }
    public void key(char character,Input.Key key){if(key==Input.Key.KEY_ESCAPE)editing(false);handle(character,key);}
    public void paint(float x,float y,float width,float height){layout(x,y,width,height);paint();}
    private float draw(String value,float x,float y,int color){return context.port().textEnd(font,value,x,y,color);}
    public void paint(float mx,float my){paint();if(hover(mx,my))context.port().cursorIBeam();}
    public void paint(){if(!visible)return;Port p=context.port();if(background)chrome(p,x,y,width,height,5,fill,553648127,color);int at=cursor-scroll,end=selection-scroll;String shown=trim(text.substring(scroll),available(),false);boolean cursorVisible=at>=0&&at<=shown.length(),blink=editing&&ticks/6%2==0&&cursorVisible;float left=background?x+4+(icon!=null?12:0):x,top=background?y+(height-8)/2:y,drawX=left;if(end>shown.length())end=shown.length();if(icon!=null)p.texture(icon,x+7,y+4.5F,5.5F,5.5F,872415231);if(shown.length()>0){String before=cursorVisible?shown.substring(0,at):shown;drawX=draw(password?"*".repeat(before.length()):before,left,top,-1862270977);}else if(!editing)draw(context.labels().component(placeholder),left,top,822083583);boolean bar=cursor<text.length()||text.length()>=maximum;float cursorX=drawX;if(!cursorVisible)cursorX=at>0?left+width-8:left;else if(bar){cursorX=drawX-1;drawX--;}if(shown.length()>0&&cursorVisible&&at<shown.length()){String after=shown.substring(at);draw(password?"*".repeat(after.length()):after,drawX+2,top,-1862270977);}if(blink){if(bar)p.rectangle(cursorX+1.5F,top+1,0.5F,2+p.fontHeight(font),-3092272);else draw("_",cursorX,top,-1862270977);}if(end!=at){float other=left+p.textWidth(font,shown.substring(0,end));selectionBox(cursorX,top+1,other-1,top+3+p.fontHeight(font));}}
    private void selectionBox(float right,float bottom,float left,float top){if(right<left){float swap=right;right=left;left=swap;}if(bottom<top){float swap=bottom;bottom=top;top=swap;}if(left>x+width)left=x+width;if(right>x+width)right=x+width;Port p=context.port();p.selectionMode(true);p.rectangle(right,bottom,left-right,top-bottom,-16776961);p.selectionMode(false);}
}
