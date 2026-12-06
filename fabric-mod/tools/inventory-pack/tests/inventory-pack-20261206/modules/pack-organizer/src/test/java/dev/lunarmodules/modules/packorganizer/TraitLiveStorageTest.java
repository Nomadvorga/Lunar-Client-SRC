package dev.lunarmodules.modules.packorganizer;

import java.util.*;

/** Concrete observations from the pinned reference, without a test dependency on it. */
public final class TraitLiveStorageTest {
    private static int checks;
    private static final class Fixture {
        final TraitMap.Registry registry=new TraitMap.Registry();
        final List<TraitMap.Key<String>> keys=new ArrayList<>();
        final TraitMap map;
        Fixture(int count){for(int id=0;id<180;id++)keys.add(registry.register("k"+id));map=new TraitMap(registry);for(int id=0;id<count;id++)map.put(keys.get(id),"v"+id);}
    }
    private static void eq(Object expected,Object actual){checks++;if(!Objects.equals(expected,actual))throw new AssertionError("expected "+expected+", got "+actual);}
    private static Throwable fails(Class<? extends Throwable> type,Runnable action){checks++;try{action.run();}catch(Throwable error){if(type.isInstance(error))return error;throw new AssertionError("expected "+type+", got "+error,error);}throw new AssertionError("expected "+type);}
    private static final class Checked extends Exception {}
    @SuppressWarnings("unchecked") private static <E extends Throwable> void raise(Throwable error)throws E {throw (E)error;}

    private static void liveIteration(){
        Fixture f=new Fixture(3);Collection<?> view=f.map.values();Iterator<?> it=view.iterator();
        eq("v0",it.next());f.map.put(f.keys.get(1),"updated");eq("updated",it.next());
        f.map.put(f.keys.get(2),null);eq(null,it.next());eq(false,it.hasNext());fails(NoSuchElementException.class,it::next);
        eq(3,view.size());f.map.put(f.keys.get(100),"inserted");eq(4,view.size());

        f=new Fixture(3);it=f.map.values().iterator();f.map.remove(f.keys.get(2));
        eq("v0",it.next());eq("v1",it.next());eq(true,it.hasNext());Iterator<?> exhaustedSlots=it;
        fails(NullPointerException.class,exhaustedSlots::next);eq(false,it.hasNext());

        f=new Fixture(3);it=f.map.values().iterator();f.map.put(f.keys.get(100),"rehash");
        eq("v0",it.next());Iterator<?> rehashed=it;fails(NullPointerException.class,rehashed::next);

        f=new Fixture(60);it=f.map.values().iterator();eq("v0",it.next());
        for(int id=0;id<58;id++)f.map.remove(f.keys.get(id));Iterator<?> shrunk=it;
        fails(ArrayIndexOutOfBoundsException.class,shrunk::next);eq(2,f.map.size());
    }
    private static void iteratorRemoval(){
        Fixture f=new Fixture(0);for(int id:new int[]{1,6,14})f.map.put(f.keys.get(id),"v"+id);
        List<String> events=new ArrayList<>();for(int id:new int[]{1,6,14})f.map.listen(f.keys.get(id),(r,p,n)->events.add(r.toString()));
        Iterator<?> it=f.map.values().iterator();fails(IllegalStateException.class,it::remove);
        List<Object> seen=new ArrayList<>();while(it.hasNext()){seen.add(it.next());it.remove();fails(IllegalStateException.class,it::remove);}
        eq(List.of("v6","v1","v14"),seen);eq(0,f.map.size());eq(List.of(),events);eq(List.of(),f.map.keys());
        fails(NoSuchElementException.class,it::next);

        f=new Fixture(1);f.registry.relation(f.keys.get(0),TraitMap.Relation.REQUIRES,f.keys.get(1));
        it=f.map.values().iterator();eq("v0",it.next());it.remove();eq(0,f.map.size());eq(false,it.hasNext());

        f=new Fixture(60);it=f.map.values().iterator();int removed=0;while(it.hasNext()){it.next();it.remove();removed++;}
        eq(60,removed);eq(0,f.map.size());f.map.put(f.keys.get(1),"after");eq(List.of("after"),new ArrayList<>(f.map.values()));
    }
    private static void remapping(){
        Fixture f=new Fixture(3);Fixture same=f;
        eq("outer",f.map.replacePresent(f.keys.get(1),k->{same.map.remove(k);return "outer";}));
        eq(null,f.map.get(f.keys.get(1)));eq(2,f.map.size());eq(List.of(0,2),f.map.keys());

        f=new Fixture(0);Fixture absent=f;
        fails(NullPointerException.class,()->absent.map.computeIfAbsent(absent.keys.get(0),k->{absent.map.put(k,"nested");return "outer";}));
        eq("outer",f.map.get(0));eq(2,f.map.size());fails(NullPointerException.class,f.map::keys);

        f=new Fixture(60);Fixture shrink=f;
        List<String> events=new ArrayList<>();f.map.listen(f.keys.get(6),(r,p,n)->events.add(p+"->"+n));
        fails(ArrayIndexOutOfBoundsException.class,()->shrink.map.replacePresent(shrink.keys.get(6),k->{for(int id=0;id<80;id++)if(id!=6)shrink.map.remove(shrink.keys.get(id));return null;}));
        eq("v6",f.map.get(6));eq(1,f.map.size());eq(List.of("v6->null"),events);

        f=new Fixture(3);Fixture growth=f;
        eq("outer",f.map.replacePresent(f.keys.get(1),k->{for(int id=80;id<160;id++)growth.map.put(growth.keys.get(id),"grow"+id);return "outer";}));
        eq("v1",f.map.get(1));eq(83,f.map.size());

        f=new Fixture(0);f.map.put(f.keys.get(1),null);Fixture presentNull=f;
        eq(null,f.map.computeIfAbsent(f.keys.get(1),k->{throw new AssertionError("present null must suppress absent factory");}));
        eq(null,presentNull.map.replacePresent(presentNull.keys.get(1),k->{throw new AssertionError("null must suppress present factory");}));

        f=new Fixture(1);Fixture doubleRemove=f;
        eq(null,f.map.replacePresent(f.keys.get(0),k->{doubleRemove.map.remove(k);return null;}));
        eq(-1,f.map.size());fails(NegativeArraySizeException.class,f.map::keys);
        fails(IllegalArgumentException.class,f.map::entries);
    }
    private static void failureOrdering(){
        for(boolean listener:new boolean[]{false,true})for(boolean checked:new boolean[]{false,true}){
            Fixture f=new Fixture(0);f.registry.relation(f.keys.get(1),TraitMap.Relation.REQUIRES,f.keys.get(2));
            Throwable failure=checked?new Checked():new IllegalArgumentException("callback");List<String> events=new ArrayList<>();
            if(listener)f.map.listen(f.keys.get(1),(r,p,n)->{events.add("listener");f.map.put(f.keys.get(0),"nested");TraitLiveStorageTest.<RuntimeException>raise(failure);});
            Throwable actual=fails(failure.getClass(),()->f.map.computeIfAbsent(f.keys.get(1),k->{events.add("factory");if(!listener){f.map.put(f.keys.get(0),"nested");TraitLiveStorageTest.<RuntimeException>raise(failure);}return "new";}));
            eq(failure,actual);eq("nested",f.map.get(0));eq(null,f.map.get(1));eq(1,f.map.size());eq(listener?List.of("factory","listener"):List.of("factory"),events);
        }
        Fixture f=new Fixture(0);f.registry.relation(f.keys.get(1),TraitMap.Relation.REQUIRES,f.keys.get(2));
        fails(TraitMap.RequiredTraitException.class,()->f.map.computeIfAbsent(f.keys.get(1),k->"published"));eq("published",f.map.get(1));
        eq("replacement",f.map.replacePresent(f.keys.get(1),k->"replacement"));eq("replacement",f.map.get(1));
    }
    private static void contributorTraversal(){
        Fixture f=new Fixture(0);List<String> calls=new ArrayList<>();
        for(int id:new int[]{3,7,6,5,12,13,8,11})f.map.set(id,"trait"+id);
        f.map.set(3,(SettingsRegistry.Contributor)graph->{calls.add("contributor");f.map.remove(f.keys.get(5));});
        SettingsRegistry registry=new SettingsRegistry(id->false,false);
        fails(NullPointerException.class,()->registry.rebuild("test",graph->{},f.map.values(),true));
        eq(List.of("contributor"),calls);eq(7,f.map.size());eq(null,f.map.get(5));eq(Set.of(),registry.roots());
    }
    public static void main(String[] args){liveIteration();iteratorRemoval();remapping();failureOrdering();contributorTraversal();System.out.println("TraitLiveStorageTest: "+checks+" checks");}
}
