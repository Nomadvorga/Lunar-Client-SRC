package dev.lunarmodules.modules.inventorymod;

import java.util.List;
import java.util.ArrayList;

/** C_03884 pending-tooltip publication, shared by text fields and item helpers.
 * End-of-frame measurement, event transformation and drawing remain separate. */
public final class SearchTooltips<C,S> {
    private List<? extends C> lines;private S item;
    public List<? extends C> lines(){return lines;}public S item(){return item;}
    public boolean pending(){return lines!=null||item!=null;}
    public void lines(List<? extends C> value){lines=value;item=null;}
    public void item(S value){lines=null;item=value;}
    public void clear(){lines=null;item=null;}
    /** C_03884.end. Legacy clears before measurement/drawing; >=30 clears only
     * after both native deferred calls succeed. Neither path invents cleanup. */
    public void end(SearchContext context){
        if(!pending())return;
        SearchRuntime runtime=context.runtime();InventorySearch.Canvas canvas=context.canvas();
        if(runtime.version>=30){
            int x=(int)(context.mouseX()*context.state().scaleX),y=(int)(context.mouseY()*context.state().scaleY);
            canvas.matrixPush();inverseScale(context);
            if(item!=null)canvas.deferredTooltipItem(item,x,y);else canvas.deferredTooltipLines(lines,x,y);
            canvas.renderDeferred(x,y);canvas.matrixPop();clear();return;
        }
        List<?> resolved=resolve(context);clear();if(resolved==null)return;
        canvas.flush();double x=x(context,resolved),y=y(context,resolved);
        Runnable paint=()->{canvas.matrixPush();inverseScale(context);canvas.tooltip(resolved,(int)x,(int)y);canvas.matrixPop();};
        if(runtime.version>=6&&runtime.version<=29){
            double width=width(context,resolved),height=height(resolved);
            Rect bounds=Rect.sized((int)x+12,(int)y-12,(int)Math.ceil(width),(int)Math.ceil(height));
            context.atDepth(bounds,paint);context.addDepth(bounds,0.0F);
        }else paint.run();
    }
    private void inverseScale(SearchContext context){SearchContext.State state=context.state();context.canvas().scale3((float)(1.0/state.scaleX),(float)(1.0/state.scaleY),(float)(1.0/state.scaleZ));}
    public List<?> resolve(SearchContext context){
        if(lines!=null)return lines;
        SearchRuntime runtime=context.runtime();List<?> original=runtime.components.tooltip(item);
        if(original.isEmpty()||(original.size()==1&&InventorySearch.plain(runtime.components.legacy(original.get(0))).trim().isEmpty()))return null;
        SearchEvents.Tooltip event=runtime.events.post(SearchEvents.Tooltip.class,()->{
            List<SearchEvents.TooltipPart> parts=new ArrayList<>();for(Object component:original)parts.add(runtime.components.tooltipPart(component));
            return new SearchEvents.Tooltip(item,context.canvas(),parts);
        });
        if(event!=null&&event.modified()){List<Object> result=new ArrayList<>();for(SearchEvents.TooltipPart part:event.parts())if(part instanceof SearchEvents.TextPart text)result.add(text.component());return result;}
        return original;
    }
    public double x(SearchContext context,List<?> lines){
        double x=context.mouseX()*context.state().scaleX,screen=context.runtime().screenWidth,width=width(context,lines);
        if(x+width+3.0+12.0>screen)x-=width+24.0;if(x-3.0+12.0<0.0)x=-9.0;return x;
    }
    public double y(SearchContext context,List<?> lines){
        double y=context.mouseY()*context.state().scaleY,screen=context.runtime().screenHeight,height=height(lines);
        if(y+height+3.0-12.0>screen)y=screen-height-3.0+12.0;if(y-3.0-12.0<0.0)y=15.0;return y;
    }
    public double width(SearchContext context,List<?> lines){return lines.stream().mapToDouble(value->context.runtime().components.width(value)).max().orElse(0.0);}
    public double height(List<?> lines){double height=8.0;if(lines.size()>1)height+=2+(lines.size()-1)*10;return height;}
}
