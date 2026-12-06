package dev.lunarmodules.modules.inventorymod;

import java.util.*;

/** C_03882/C_03883. The original cache is unsupported and its surface methods
 * are empty; bookkeeping and the context/id removal quirk are nevertheless local. */
public final class SearchCache {
    public static final class Surface {
        public final String id;public int width,height;public boolean dirty=true;
        private double scale;private int x,y;
        public Surface(String id,int width,int height){this.id=id;this.width=width;this.height=height;}
        public void position(int x,int y,int width,int height,java.util.function.DoubleSupplier scale){
            this.x=x;this.y=y;
            if(this.width!=width||this.height!=height||scale.getAsDouble()!=this.scale){this.scale=scale.getAsDouble();dirty=true;}
            this.width=width;this.height=height;
        }
        public int x(){return x;}public int y(){return y;}
        public void delete(){} // C_03883.delete is empty, not a native allocation.
    }
    private final Map<String,Map<String,Surface>> contexts=new HashMap<>();
    private final Set<String> used=new HashSet<>();private int nesting;
    public void start(){nesting=0;used.clear();}
    public void end(String context){Map<String,Surface> values=contexts.get(context);if(values!=null){List<String> remove=new ArrayList<>();for(String id:values.keySet())if(!used.contains(id))remove.add(id);for(String id:remove)values.remove(id).delete();}}
    public void remove(String context){Map<String,Surface> values=contexts.get(context);if(values!=null)for(Surface surface:values.values())surface.delete();contexts.remove(context);}
    public void remove(String context,String id){Map<String,Surface> values=contexts.get(context);if(values!=null){Surface surface=values.get(id);if(surface!=null){surface.delete();values.remove(context);}}}
    public Surface get(String context,String id){return contexts.computeIfAbsent(context,ignored->new HashMap<>()).get(id);}
    /** Private m_22342 metadata path, retained even though begin is constant-gated. */
    Surface use(String context,String id,int width,int height){used.add(id);return contexts.computeIfAbsent(context,ignored->new HashMap<>()).computeIfAbsent(id,ignored->new Surface(id,width,height));}
    public void dirty(String context,String id){Map<String,Surface> values=contexts.get(context);if(values!=null){Surface surface=values.get(id);if(surface!=null)surface.dirty=true;}}
    public void dirtyCurrent(String context,String id){Surface surface=get(context,id);if(surface!=null)surface.dirty=true;}
    public boolean supported(){return false;}
    public int nesting(){return nesting;}
    public void begin(String id,int x,int y,int width,int height){} // gated by original constant false
    public void finish(String id){} // gated by original constant false
}
