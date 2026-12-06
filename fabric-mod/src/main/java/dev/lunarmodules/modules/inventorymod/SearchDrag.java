package dev.lunarmodules.modules.inventorymod;

import java.util.*;
import java.util.function.BooleanSupplier;

/** C_03888 drag mechanics. Native stacks/slots/screens provide observations and
 * actual clickSlot calls; redistribution and release sequencing stay local. */
public final class SearchDrag {
    public interface Stack {
        boolean empty();int count();void count(int value);int maxCount();Stack copy();
        boolean itemEqual(Stack other);Object tag();
        default String displayName(){throw new UnsupportedOperationException("native item display name");}
        default List<String> tooltip(){throw new UnsupportedOperationException("native item tooltip");}
        default boolean damaged(){throw new UnsupportedOperationException("native damaged-item predicate");}
        default int damage(){throw new UnsupportedOperationException("native item damage");}
        default int maxDamage(){throw new UnsupportedOperationException("native item maximum damage");}
    }
    public interface Inventory {int stackLimit();}
    public interface Slot {Stack stack();Inventory inventory();int number();int index();}
    /** Actual C_00733.floor_float/F->I bridge, whose concrete game body is absent. */
    @FunctionalInterface public interface Floor {float apply(float value);}
    public enum Click {QUICK_CRAFT,PICKUP,QUICK_MOVE,PICKUP_ALL}
    public interface Screen {
        Stack cursor();void clickSlot(int slot,int button,Click type);
        default int lowerChestSize(){throw new UnsupportedOperationException("native lower chest size");}
        default List<? extends Slot> inventorySlots(){throw new UnsupportedOperationException("native inventory slots");}
        default boolean playerInventory(){throw new UnsupportedOperationException("native player-inventory screen type");}
        default void hoveredSlot(Slot slot){throw new UnsupportedOperationException("native hovered-slot publication");}
    }
    public record Preview(Stack stack,String countLabel,boolean abortGrid){public Preview(Stack stack,String countLabel){this(stack,countLabel,false);}}
    private final Floor floor;
    private final Set<Slot> slots=new HashSet<>();
    private boolean dragging,releasePending;private int remaining,mode;
    private Stack lastStack;private Slot lastSlot;private long lastClick;
    public SearchDrag(){this(SearchDrag::floor);}
    public SearchDrag(Floor floor){this.floor=Objects.requireNonNull(floor);}
    public boolean dragging(){return dragging;}public boolean releasePending(){return releasePending;}
    public void releasePending(boolean value){releasePending=value;}
    public int slotCount(){return slots.size();}
    public boolean contains(Slot slot){return slots.contains(slot);}
    public int remaining(){return dragging&&slots.size()>1?remaining:-1;}
    /** The click tail of m_22394. Slot identity, signed time subtraction and
     * partial publication before native click failures are retained. */
    public void click(Slot slot,int button,int listIndex,boolean playerSlots,List<? extends Slot> grid,Screen screen,SearchRuntime runtime){
        int number=slot.number();if(runtime.version>=6&&playerSlots){number=listIndex;number+=screen.lowerChestSize();}
        if(lastSlot==slot&&runtime.input.systemTime()-lastClick<250L){
            if(runtime.input.shiftDown()){
                if(slot.inventory()!=null&&lastStack!=null&&!lastStack.empty()){
                    for(int row=0;row<(int)Math.ceil(grid.size()/9.0);row++)for(int column=0;column<9;column++){
                        int index=column+row*9;if(index<grid.size()){
                            Slot other=grid.get(index);int target=other.number();if(runtime.version>=6&&playerSlots){target=index;target+=screen.lowerChestSize();}
                            if(!other.stack().empty()&&accepts(other,lastStack,true))screen.clickSlot(target,button,Click.QUICK_MOVE);
                        }
                    }
                }
            }else screen.clickSlot(number,button,Click.PICKUP_ALL);
            lastClick=0L;
        }else{
            Click type=Click.PICKUP;if(runtime.input.shiftDown())type=Click.QUICK_MOVE;
            Stack cursor=screen.cursor();if(!cursor.empty()){lastStack=slot.stack().copy();lastSlot=slot;}
            screen.clickSlot(number,button,type);lastClick=runtime.input.systemTime();
        }
    }

    /** The hovered/pressed part of m_22394, after caller's draw/hit-region gates. */
    public void hover(Slot slot,Object screen,BooleanSupplier primaryDown,BooleanSupplier secondaryDown){
        if(screen instanceof Screen container){
            Stack cursor=container.cursor();
            if(!dragging&&!cursor.empty()){
                dragging=true;slots.clear();
                if(primaryDown.getAsBoolean())mode=0;
                else if(secondaryDown.getAsBoolean())mode=1;
            }
            if(dragging&&cursor.count()>slots.size()&&accepts(slot,cursor,false)){
                slots.add(slot);recompute(screen);
            }
        }
    }

    /** The preview part of m_22394. Native observations between size>1 and size==1
     * may reenter; preserve the latter's return from the entire grid traversal. */
    public Preview preview(Slot slot,Stack original,Object screen){
        Stack value=original;String label=null;
        if(screen instanceof Screen container){
            Stack cursor=container.cursor();
            if(dragging&&slots.size()>1&&slots.contains(slot)&&!cursor.empty()){
                if(slots.size()==1)return new Preview(value,null,true);
                if(accepts(slot,cursor,false)){
                    value=cursor.copy();distribute(mode,value,slot.stack().empty()?0:slot.stack().count());
                    if(value.count()>value.maxCount()){label="\u00a7e"+value.maxCount();value.count(value.maxCount());}
                    if(value.count()>slot.inventory().stackLimit()){label="\u00a7e"+slot.inventory().stackLimit();value.count(slot.inventory().stackLimit());}
                }else{slots.remove(slot);recompute(screen);}
            }
        }
        return new Preview(value,label);
    }

    /** C_03888.m_22395: empty slots accept even a null cursor; matching
     * occupied slots compare the cursor's maximum and retain int overflow. */
    public boolean accepts(Slot slot,Stack cursor,boolean ignoreCursorCount){
        boolean accepted=slot==null||slot.stack().empty();
        if(slot!=null&&!slot.stack().empty()&&cursor!=null&&cursor.itemEqual(slot.stack())&&tagsEqual(slot.stack(),cursor)){
            accepted|=slot.stack().count()+(ignoreCursorCount?0:cursor.count())<=cursor.maxCount();
        }
        return accepted;
    }
    public boolean tagsEqual(Stack first,Stack second){
        return first==null&&second==null||first!=null&&second!=null&&(first.tag()!=null||second.tag()==null)&&(first.tag()==null||first.tag().equals(second.tag()));
    }
    public void recompute(Object screen){
        if(screen instanceof Screen container){
            Stack cursor=container.cursor();
            if(!cursor.empty()&&dragging){
                remaining=cursor.count();
                for(Slot slot:slots){
                    Stack copy=cursor.copy();int before=slot.stack().count();distribute(mode,copy,before);
                    if(copy.count()>copy.maxCount())copy.count(copy.maxCount());
                    if(copy.count()>slot.inventory().stackLimit())copy.count(slot.inventory().stackLimit());
                    remaining=remaining-(copy.count()-before);
                }
            }
        }
    }
    public void distribute(int mode,Stack stack,int existing){
        switch(mode){
            case 0 -> stack.count((int)floor.apply((float)stack.count()/slots.size()));
            case 1 -> stack.count(1);
        }
        stack.count(stack.count()+existing);
    }
    // Owned compatibility for the original C_00733 floor_float/F->I bridge.
    // Preserve an int->float return before distribute's float->int. The concrete
    // native bridge is not captured; extreme-input parity remains unverified.
    static float floor(float value){int integer=(int)value;return value<integer?integer-1:integer;}

    /** C_03888.end. No finally cleanup: any observation/click failure retains
     * membership, drag state and the pending-release marker. */
    public void end(Object screen,int version,BooleanSupplier mousePressed){
        if(releasePending){
            if(dragging&&slots.size()>1&&screen instanceof Screen container){
                container.clickSlot(-999,(mode&3)<<2,Click.QUICK_CRAFT);
                for(Slot slot:slots){
                    int number=slot.number();if(version>=6)number=slot.index();
                    container.clickSlot(number,1|(mode&3)<<2,Click.QUICK_CRAFT);
                }
                container.clickSlot(-999,2|(mode&3)<<2,Click.QUICK_CRAFT);
            }
            if(!mousePressed.getAsBoolean())releasePending=false;
            dragging=false;slots.clear();
        }
    }
}
