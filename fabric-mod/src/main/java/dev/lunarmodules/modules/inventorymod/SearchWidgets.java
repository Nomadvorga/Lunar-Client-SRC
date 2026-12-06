package dev.lunarmodules.modules.inventorymod;

import java.awt.Color;
import java.util.Objects;

/** Owned C_03880 panels and C_03890.m_22418/19 variable-size field painting.
 * Logical pushes are C_03879 state operations, not native matrix operations. */
public final class SearchWidgets {
    private final SearchContext context;
    /** Compatibility signature; the helper always resolves the owner's current canvas. */
    public SearchWidgets(SearchContext context,InventorySearch.Canvas canvas,InventorySearch.Theme theme){this(context,theme);Objects.requireNonNull(canvas);}
    /** Persistent C_03877 helpers resolve the owner's current native canvas per call. */
    public SearchWidgets(SearchContext context,InventorySearch.Theme theme){this(context);context.theme(theme);}
    public SearchWidgets(SearchContext context){this.context=Objects.requireNonNull(context);}
    private InventorySearch.Canvas canvas(){return context.canvas();}
    private Color color(){return new Color(context.theme().main);}
    private int light(){return color().brighter().getRGB();}private int dark(){return color().darker().darker().darker().getRGB();}private int inset(){return color().darker().getRGB();}
    public String textField(String id,int x,int y,int width,int height,String placeholder,boolean surround,InventorySearch.NativeInput editor){
        SearchContext.Field field=context.prepareTextField(id,x,y,width,height,placeholder,surround,editor);
        if(context.state().drawText)paintField(x,y,width,height,surround,field);
        context.finishTextField(field,x,y,width,height,surround);return field.state().text;
    }
    private void paintField(int x,int y,int width,int height,boolean surround,SearchContext.Field field){
        InventorySearch.TextState state=field.state();
        if(surround)panel(x-2,y-2,width+4,height+4,false);
        panel(x,y,width,height,true);double textScale=height/10.0;
        context.pushState();context.intersectClip(x,y,width,height);
        int cursor=(int)(x+canvas().textWidth(state.text.substring(state.scroll,Math.max(state.scroll,state.cursor)))*textScale);
        if(state.selected&&state.selection!=state.cursor){int selected=(int)(x+canvas().textWidth(state.text.substring(state.scroll,Math.max(state.scroll,state.selection)))*textScale);fill(selected+1,y,cursor-selected,height,-865704193);}
        left(field.display(),x+1,y+1,!state.text.isEmpty()||state.selected,(float)textScale);
        context.popState();if(field.blink()&&field.bar())fill(cursor,y,1,height,-3750202);
    }
    public void panel(int x,int y,int width,int height,boolean inset){
        if(width< -4||height< -4||!context.state().drawText)return;
        if(inset){
            mask(x-1,y-1,width+2,height+2,true,false);fill(x,y,width,height,inset());mask(x-1,y-1,width+2,height+2,false,true);
            fill(x-1,y-1,width+2,1,dark());fill(x-1,y,1,height+1,dark());fill(x+width,y-1,1,height+2,light());fill(x-1,y+height,width+1,1,light());
        }else{
            mask(x-2,y-2,width+4,height+4,true,false);fill(x-2,y-2,width+4,height+4,-16777216);mask(x-2,y-2,width+4,height+4,false,true);
            fill(x-1,y-1,width+1,1,light());fill(x-1,y-1,1,height+1,light());fill(x+width,y-1,1,height+1,dark());fill(x-1,y+height,width+2,1,dark());fill(x,y,width,height,color().getRGB());
        }
        canvas().resetPanelMask();
    }
    /** m_22335 has the same inset geometry without changing the mask fields. */
    public void slotPanel(int x,int y,int width,int height){
        if(width< -4||height< -4||!context.state().drawText)return;
        fill(x,y,width,height,inset());fill(x-1,y-1,width+2,1,dark());fill(x-1,y,1,height+1,dark());fill(x+width,y-1,1,height+2,light());fill(x-1,y+height,width+1,1,light());
    }
    public void line(int x,int y,int width){if(context.state().drawText)fill(x,y,width,1,dark());}
    private void fill(int x,int y,int width,int height,int argb){if(!context.culled(x,y,width,height)&&context.state().drawText)canvas().fill(x,y,width,height,argb);}
    public int button(String text,int x,int y,int width,int height){return button(text,x,y,width,height,null);}
    /** C_03881.m_22337 and m_22338; non-null inset selects the latter overload. */
    public int button(String text,int x,int y,int width,int height,Integer inset){
        boolean hovered=context.hover(x-2,y-2,width+4,height+4);int offset=0;
        if(context.physicalPressed()&&hovered){
            if(context.state().drawText){
                fill(x-2,y-2,width+4,height+4,-16777216);fill(x+width,y-1,1,height+1,light());fill(x-1,y+height,width+2,1,light());fill(x-1,y-1,width+2,1,dark());fill(x-1,y-1,1,height+2,dark());fill(x,y,width,height,inset());}
            offset=1;
        }else panel(x,y,width,height,false);
        if(text!=null){
            float scale=fit(text,inset==null?width:width-2,height);
            if(inset==null)centered(text,x+width/2+offset-1,y+height/2+offset-1,false,scale);
            else left(text,x+Math.max(2,inset)+offset-1,(int)(y+height/2+offset-2-2.0F*scale),false,scale);
        }
        InventorySearch.MousePress click=context.click(x-2,y-2,width+4,height+4);return click==null?-1:click.button();
    }
    public float fit(String text,int width,int height){return Math.max(0.0F,Math.min((float)width/canvas().textWidth(text),height/10.0F));}
    public void centered(String text,int x,int y,boolean shadow,float scale){
        if(scale<0.001||!context.state().drawText)return;
        canvas().flush();float width=canvas().textWidth(text)*scale;
        int nativeX=(int)((x-width/2.0F+1.0F)/scale),nativeY=(int)((y-5)/scale);
        Runnable paint=()->{canvas().matrixPush();canvas().matrixScale(scale,scale);canvas().glyphs(text,nativeX,nativeY,shadow);canvas().matrixPop();};
        if(context.runtime().version>=6&&context.runtime().version<=29){Rect bounds=Rect.sized((int)(nativeX*scale),(int)(nativeY*scale),(int)Math.ceil(width),(int)Math.ceil(canvas().fontHeight()*scale));context.atDepth(bounds,paint);context.addDepth(bounds,0F);}else paint.run();
    }
    public void left(String text,int x,int y,boolean shadow,float scale){
        if(scale<0.001||!context.state().drawText)return;
        canvas().flush();Runnable paint=()->{canvas().matrixPush();canvas().matrixScale(scale,scale);canvas().glyphs(text,(int)(x/scale),(int)(y/scale),shadow);canvas().matrixPop();};
        if(context.runtime().version>=6&&context.runtime().version<=29){Rect bounds=Rect.sized(x,y,(int)Math.ceil(canvas().textWidth(text)*scale),(int)Math.ceil(canvas().fontHeight()*scale));context.atDepth(bounds,paint);context.addDepth(bounds,0F);}else paint.run();
    }
    private void mask(int x,int y,int width,int height,boolean first,boolean second){canvas().panelMask(x,y,width,height,first,second,context.state().scaleX,context.state().scaleY);}
}
