package dev.lunarmodules.modules.inventorymod;

import java.util.*;
import java.util.function.Consumer;
import java.util.function.Supplier;

/** Owned tooltip/count/durability event values and listener storage. This is the
 * synchronous C_04609 registration/dispatch subset, not the client thread policy. */
public final class SearchEvents {
    public interface TooltipPart {float width();}
    public interface TextPart extends TooltipPart {Object component();}
    public static final class Tooltip {
        public final Object item;public final InventorySearch.Canvas canvas;
        private final List<TooltipPart> original;private List<TooltipPart> replacement;
        public final float width;private boolean modified;
        public Tooltip(Object item,InventorySearch.Canvas canvas,List<TooltipPart> parts){
            this.item=item;this.canvas=canvas;original=new ArrayList<>(parts);float w=0;
            for(TooltipPart part:parts){float value=part.width();if(value>w)w=value;}width=w;
        }
        public List<TooltipPart> original(){return original;}
        public List<TooltipPart> parts(){return modified?replacement:original;}
        public void parts(List<TooltipPart> value){replacement=value;modified=true;}
        public boolean modified(){return modified;}
    }
    public static final class Count {
        public final Object item;private String text;private boolean modified;
        public Count(String text,Object item){this.text=text;this.item=item;}
        public String text(){return text;}public boolean modified(){return modified;}
        public void text(String value){text=value;modified=true;}
    }
    public static final class Durability {
        public final Object item;private double value;
        public Durability(Object item,double value){this.item=item;this.value=value;}
        public double value(){return value;}public void value(double value){this.value=value;}
    }
    private record Listener(int priority,Consumer<Object> consumer){}
    private record Change(boolean add,Class<?> type,Consumer<Object> consumer,int priority){}
    private final Map<Class<?>,List<Listener>> listeners=new HashMap<>();
    private final List<Change> pending=new ArrayList<>();
    private final List<Throwable> failures=new ArrayList<>();private int depth;
    private final boolean sourceF04540;
    /** Keeps the source flag opaque. No client logging or telemetry is invoked. */
    public SearchEvents(){this(true);}
    public SearchEvents(boolean sourceF04540){this.sourceF04540=sourceF04540;}
    @SuppressWarnings("unchecked") public <T> void on(Class<T> type,Consumer<T> listener,int priority){InventoryObservation.locked(()->change(new Change(true,type,(Consumer<Object>)(Consumer<?>)listener,priority)));}
    public <T> void on(Class<T> type,Consumer<T> listener){on(type,listener,100);}
    @SuppressWarnings("unchecked") public <T> void off(Class<T> type,Consumer<T> listener){InventoryObservation.locked(()->change(new Change(false,type,(Consumer<Object>)(Consumer<?>)listener,0)));}
    private void change(Change change){
        if(depth!=0){pending.add(change);return;}
        if(change.add){List<Listener> values=new ArrayList<>(listeners.getOrDefault(change.type,List.of()));values.add(new Listener(change.priority,change.consumer));values.sort(Comparator.comparingInt(value->-value.priority));listeners.put(change.type,values);}
        else{List<Listener> values=new ArrayList<>(listeners.getOrDefault(change.type,List.of()));values.removeIf(value->value.consumer==change.consumer);if(values.isEmpty())listeners.remove(change.type);else listeners.put(change.type,values);}
    }
    /** Lazy event construction and dispatch-time registration match m_25168/25163.
     * Failures are retained locally instead of writing client logs or telemetry. */
    public <T> T post(Class<T> type,Supplier<T> factory){return InventoryObservation.locked(()->dispatch(type,factory));}
    private <T> T dispatch(Class<T> type,Supplier<T> factory){
        List<Listener> snapshot=listeners.get(type);T event=null;
        if(snapshot!=null){event=factory.get();if(event==null)return null;depth++;for(Listener listener:snapshot)try{listener.consumer.accept(event);}catch(Throwable error){failures.add(error);}}
        pending(type,event,factory);
        if(snapshot!=null)leave();
        return event;
    }
    private <T> void pending(Class<T> type,T event,Supplier<T> factory){
        if(pending.isEmpty())return;boolean entered=false;int from=0,size;
        do{size=pending.size();for(int i=from;i<size;i++){Change change=pending.get(i);if(change.add&&change.type==type){try{
            if(event==null){event=factory.get();if(event==null)return;depth++;entered=true;}
            change.consumer.accept(event);
        }catch(Exception|Error error){failures.add(error);if(!sourceF04540||error instanceof AbstractMethodError||error instanceof IllegalAccessError)throw error;}}}from=pending.size();}while(size!=from);
        if(entered)leave();
    }
    private void leave(){if(--depth==0){for(Change change:pending)change(change);pending.clear();}}
    public List<Throwable> drainFailures(){return InventoryObservation.locked(()->{List<Throwable> result=new ArrayList<>(failures);failures.clear();return result;});}
}
