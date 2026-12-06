package dev.lunarmodules.modules.inventorymod;

import java.awt.Color;
import java.util.Locale;

/** C_03885 item, overlays, count/durability events and cursor rendering. */
public final class SearchItems {
    private final SearchContext context;private final SearchItemFeatures features;
    public SearchItems(SearchContext context,SearchItemFeatures features){this.context=context;this.features=features;}
    public void rarity(SearchDrag.Stack item,int x,int y){
        if(!item.empty()&&context.state().drawText&&features.rarityEnabled){int color=features.rarityColor(item);if(color!=-1)fill(x,y,16,16,color);}
    }
    private void fill(int x,int y,int width,int height,int color){if(!context.culled(x,y,width,height)&&context.state().drawText)context.canvas().fill(x,y,width,height,color);}
    public int item(SearchDrag.Stack item,int x,int y,boolean slot,boolean backgroundAlreadyDrawn){
        if(context.culled(x,y,16,16))return -1;
        InventorySearch.Canvas canvas=context.canvas();SearchRuntime runtime=context.runtime();canvas.flush();int size=16,hitX=x,hitY=y;
        if(slot){size++;hitX--;hitY--;if(!backgroundAlreadyDrawn)rarity(item,x,y);}
        if(item.empty())return button(hitX,hitY,size);
        if(!item.empty()){
            if(context.state().drawText){
                Rect bounds=Rect.sized(x,y,16,16);canvas.flush();context.atDepth(bounds,()->{
                    canvas.translateZ(runtime.version>5?-100F:35F);if(runtime.version<=5)canvas.legacyItemLighting();
                    canvas.item(item,x,y);canvas.translateZ(runtime.version>5?100F:-35F);
                });context.addDepth(bounds,70F);
            }
            if(context.state().source13687&&context.hover(hitX,hitY,size,size))context.tooltips.item(item);
        }
        if(context.state().drawText){
            String original=item.count()==1?null:String.valueOf(item.count());
            SearchEvents.Count event=runtime.events.post(SearchEvents.Count.class,()->new SearchEvents.Count(original,item));
            String text=event!=null&&event.modified()?event.text():original;
            if(text!=null)text("\u00a7f"+text,x+17-canvas.textWidth(text),y+9);
            if(!context.drag.dragging()&&slot&&context.hover(x,y,16,16)&&context.state().source13689)fill(x,y,16,16,-2130706433);
            if(context.state().source13691!=null&&!matches(item,context.state().source13691,context.state().source13692))fill(x,y,16,16,-1728053248);
            if(!item.empty()){
                double health=1.0-(item.damaged()?(double)item.damage()/item.maxDamage():0.0);
                if(runtime.version>=26){double initial=health;SearchEvents.Durability durability=runtime.events.post(SearchEvents.Durability.class,()->new SearchEvents.Durability(item,initial));if(durability!=null)health=durability.value();}
                if(health<1.0){double hue=Math.max(0.0,health)/3.0;int color=Color.HSBtoRGB((float)hue,1F,1F);fill(x+2,y+13,13,2,-16777216);fill(x+2,y+13,(int)(health*13.0),1,color|0xFF000000);}
            }
        }
        return button(hitX,hitY,size);
    }
    private int button(int x,int y,int size){InventorySearch.MousePress click=context.click(x,y,size,size);return click==null?-1:click.button();}
    public static boolean matches(SearchDrag.Stack item,String query,boolean lore){
        if(item.empty())return false;
        if(InventorySearch.plain(item.displayName()).toLowerCase(Locale.ROOT).contains(query))return true;
        if(lore)for(String line:item.tooltip())if(InventorySearch.plain(line).toLowerCase(Locale.ROOT).contains(query))return true;
        return false;
    }
    public void cursor(){
        if(context.screen() instanceof SearchDrag.Screen screen){
            SearchDrag.Stack cursor=screen.cursor();context.pushState();context.state().mouseEnabled=false;context.state().source13687=false;
            String label=null;int remaining=context.drag.remaining();
            if(remaining!=-1){cursor=cursor.copy();cursor.count(remaining);if(remaining==0){cursor.count(1);label="\u00a7e0";}}
            item(cursor,context.mouseX()-8,context.mouseY()-8,false,false);
            if(label!=null)text(label,context.mouseX()+9-context.canvas().textWidth(label),context.mouseY()+1);
            context.popState();
        }
    }
    private void text(String text,int x,int y){new SearchWidgets(context).left(text,x,y,true,1F);}
}
