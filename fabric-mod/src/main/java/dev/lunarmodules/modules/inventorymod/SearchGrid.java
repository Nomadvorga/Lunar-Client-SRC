package dev.lunarmodules.modules.inventorymod;

import java.util.List;

/** C_03888 item/slot grids. All loops, predicates, geometry and click policy are
 * owned; only native item/slot/input observations and draw/click calls are typed. */
public final class SearchGrid {
    public static final String LOCK="lunar:icons/cosmetics/padlock-32x32.png",PROTECT="lunar:icons/stars/star-12x12.png";
    private final SearchContext context;private final SearchWidgets widgets;private final SearchItems items;
    private final InventoryMod inventory;private final InventoryMod.ColorContext colors;private final SearchItemFeatures features;
    public SearchGrid(SearchContext context,InventorySearch.Theme theme,InventoryMod inventory,InventoryMod.ColorContext colors,SearchItemFeatures features){
        this.context=context;widgets=new SearchWidgets(context,theme);items=new SearchItems(context,features);this.inventory=inventory;this.colors=colors;this.features=features;
    }
    public int items(String title,int x,int y,List<? extends SearchDrag.Stack> values,boolean skipClick){
        int height=18*values.size()/9+2,titleOffset=0;if(title!=null){height+=10;titleOffset=10;}
        if(context.culled(x,y,164,height))return -1;
        int button=-1;if(!skipClick){InventorySearch.MousePress click=context.click(x,y,164,height);button=click==null?-1:click.button();}
        widgets.panel(x,y,164,height,false);context.canvas().panelMaskFlags(false,true);
        if(title!=null)widgets.left("\u00a78"+title,x+2,y+2,false,1F);
        for(int row=0;row<(int)Math.ceil(values.size()/9.0);row++)for(int column=0;column<9;column++){
            int index=column+row*9;if(index<values.size()){
                int sx=x+2+column*18,sy=y+2+row*18+titleOffset;
                if(context.state().drawText){widgets.slotPanel(sx,sy,16,16);SearchDrag.Stack item=values.get(index);items.rarity(item,sx,sy);}
            }
        }
        context.canvas().resetPanelMask();
        for(int row=0;row<(int)Math.ceil(values.size()/9.0);row++)for(int column=0;column<9;column++){
            int index=column+row*9;if(index<values.size()){SearchDrag.Stack item=values.get(index);int sx=x+2+column*18,sy=y+2+row*18+titleOffset;items.item(item,sx,sy,true,true);}
        }
        return button;
    }
    public void slots(String title,int x,int y,List<? extends SearchDrag.Slot> values,boolean interactive,boolean playerSlots){
        int height=18*values.size()/9+2,titleOffset=0;if(title!=null){height+=10;titleOffset=10;}
        if(context.culled(x,y,164,height))return;
        if(context.state().drawText){widgets.panel(x,y,164,height,false);if(title!=null)widgets.left("\u00a78"+title,x+2,y+2,false,1F);}
        SearchDrag drag=context.drag;SearchRuntime runtime=context.runtime();
        for(int row=0;row<(int)Math.ceil(values.size()/9.0);row++)for(int column=0;column<9;column++){
            int index=column+row*9;if(index<values.size()){
                SearchDrag.Slot slot=values.get(index);SearchDrag.Stack item=slot.stack();int sx=x+2+column*18,sy=y+2+row*18+titleOffset;
                if(context.state().drawText)widgets.panel(sx,sy,16,16,true);
                String label=null;if(interactive&&context.screen() instanceof SearchDrag.Screen){SearchDrag.Preview preview=drag.preview(slot,item,context.screen());if(preview.abortGrid())return;item=preview.stack();label=preview.countLabel();}
                int button=items.item(item,sx,sy,true,false);
                // Source uses the grid origin here, not sx/sy.
                if(label!=null)widgets.left(label,x+17-context.canvas().textWidth(label),y+9,true,1F);
                if(interactive){
                    if(context.hover(sx,sy,16,16)&&context.physicalPressed()&&context.screen() instanceof SearchDrag.Screen)drag.hover(slot,context.screen(),()->runtime.input.mouseButtonDown(0),()->runtime.input.mouseButtonDown(1));
                    if(drag.dragging()&&drag.contains(slot))fill(sx,sy,16,16,-2130706434);
                }
                if(interactive&&context.state().drawText&&runtime.input.currentScreen() instanceof SearchDrag.Screen current){
                    int logical=logicalSlot(current,slot,runtime.version);
                    if(features.iconsVisible){
                        if(playerSlots&&inventory.enabled()&&inventory.locking.enabled()&&inventory.locking.locked(logical)){
                            context.canvas().flush();context.canvas().icon(LOCK,sx+10,sy,6,6,inventory.locking.color.sample(0,colors.scaledWidth(),colors.scaledHeight(),colors.sourceNanos()));
                        }
                        if(features.protectionEnabled&&features.protectedItem(item)){
                            context.canvas().flush();context.canvas().icon(PROTECT,sx,sy,6,6,features.protectionColor.sample(0,colors.scaledWidth(),colors.scaledHeight(),colors.sourceNanos()));
                        }
                    }
                }
                if(interactive&&context.hover(sx,sy,16,16)&&context.screen() instanceof SearchDrag.Screen screen)screen.hoveredSlot(slot);
                if(interactive&&button!=-1&&(!drag.dragging()||drag.slotCount()<=1)&&context.screen() instanceof SearchDrag.Screen screen)drag.click(slot,button,index,playerSlots,values,screen,runtime);
            }
        }
    }
    public static int logicalSlot(SearchDrag.Screen screen,SearchDrag.Slot slot,int version){List<? extends SearchDrag.Slot> values=screen.inventorySlots();int logical=values.size()-values.indexOf(slot)-1;if(version>=5&&screen.playerInventory())if(--logical<0)return 999;return logical;}
    private void fill(int x,int y,int width,int height,int color){if(!context.culled(x,y,width,height)&&context.state().drawText)context.canvas().fill(x,y,width,height,color);}
}
