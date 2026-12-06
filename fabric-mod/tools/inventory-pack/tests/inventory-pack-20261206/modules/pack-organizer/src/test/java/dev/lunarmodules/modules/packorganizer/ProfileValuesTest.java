package dev.lunarmodules.modules.packorganizer;

import java.util.*;

/** Captured Gson scalar access through actual profile components, not codecs. */
public final class ProfileValuesTest {
    private static int checks;
    private static final List<String> failures=new ArrayList<>();
    private static void eq(Object actual,Object expected,String message){checks++;if(!Objects.equals(actual,expected))failures.add(message+": "+actual+" != "+expected);}
    private static void fails(Class<? extends Throwable> type,String detail,Runnable action,String message){
        checks++;try{action.run();failures.add(message+": no exception");}catch(Throwable error){if(error.getClass()!=type||detail!=null&&!detail.equals(error.getMessage()))failures.add(message+": "+error);}
    }
    private static Map<String,Object> field(String key,Object value){Map<String,Object> result=new LinkedHashMap<>();result.put(key,value);return result;}
    private static FeatureDisplay display(){return new FeatureDisplay(null,null,()->"Pack",false,11L);}
    public static void main(String[] args){
        FeatureDisplay display=display();
        display.load(Map.of("seen","TrUe","lastModified",19.75));eq(display.seen(),true,"Boolean string coercion");eq(display.lastModified(),19L,"numeric long truncation");
        display.load(Map.of("seen",1,"lastModified","-42"));eq(display.seen(),false,"numeric Boolean uses parseBoolean, not truthiness");eq(display.lastModified(),-42L,"signed long string");
        try{display.load(Map.of("seen",List.of(List.of("TRUE")),"lastModified",List.of(List.of(123L))));}catch(Exception error){failures.add("nested display singleton arrays: "+error);}
        eq(display.seen(),true,"nested Boolean singleton unwrapped");eq(display.lastModified(),123L,"nested long singleton unwrapped");
        display.load(Map.of());eq(display.seen(),true,"absent seen retains value");eq(display.lastModified(),123L,"absent timestamp retains value");
        for(Object invalid:Arrays.asList(null,Map.of(),Collections.singletonList(null))){
            FeatureDisplay target=display();Map<String,Object> profile=field("seen",invalid);profile.put("lastModified",99L);
            fails(UnsupportedOperationException.class,null,()->target.load(profile),"invalid seen shape "+invalid);
            eq(target.seen(),false,"invalid seen does not publish");eq(target.lastModified(),11L,"seen failure prevents timestamp load");
        }
        for(List<?> invalid:List.of(List.of(),List.of(true,false))){
            FeatureDisplay target=display();fails(IllegalStateException.class,"Array must have size 1, but has size "+invalid.size(),()->target.load(field("seen",invalid)),"seen array cardinality");
        }
        for(Object invalid:Arrays.asList(null,Map.of(),Collections.singletonList(null))){
            FeatureDisplay target=display();Map<String,Object> profile=field("lastModified",invalid);profile.put("seen",true);
            fails(UnsupportedOperationException.class,null,()->target.load(profile),"invalid timestamp shape "+invalid);
            eq(target.seen(),true,"seen publishes before timestamp failure");eq(target.lastModified(),11L,"timestamp failure retains previous value");
        }
        for(List<?> invalid:List.of(List.of(),List.of(1,2))){
            FeatureDisplay target=display();fails(IllegalStateException.class,"Array must have size 1, but has size "+invalid.size(),()->target.load(field("lastModified",invalid)),"timestamp array cardinality");
        }
        FeatureDisplay badLong=display();fails(NumberFormatException.class,null,()->badLong.load(Map.of("seen",true,"lastModified","1.5")),"fractional string is not a numeric primitive");eq(badLong.seen(),true,"earlier publication on numeric parse failure");

        PanelState panel=new PanelState();panel.firstScroll(1.5f);panel.secondScroll(-2.5f);panel.reset(true);
        panel.index(9);panel.load(field("panelIndex",null));eq(panel.index(),0,"explicit panel null resets");panel.index(9);panel.load(Map.of());eq(panel.index(),0,"absent panel resets");
        try{panel.load(field("panelIndex",List.of(List.of("7"))));}catch(Exception error){failures.add("nested panel singleton: "+error);}eq(panel.index(),7,"nested integer singleton unwrapped");
        panel.load(field("panelIndex",4294967297L));eq(panel.index(),1,"number intValue preserves narrowing");
        for(Object invalid:Arrays.asList(Map.of(),Collections.singletonList(null))){panel.index(9);fails(UnsupportedOperationException.class,null,()->panel.load(field("panelIndex",invalid)),"panel unsupported shape");eq(panel.index(),9,"failed panel conversion preserves index");}
        for(List<?> invalid:List.of(List.of(),List.of(1,2))){panel.index(9);fails(IllegalStateException.class,"Array must have size 1, but has size "+invalid.size(),()->panel.load(field("panelIndex",invalid)),"panel array cardinality");eq(panel.index(),9,"array failure preserves index");}
        fails(NumberFormatException.class,null,()->panel.load(field("panelIndex",true)),"Boolean cannot become panel integer");eq(panel.firstScroll(),1.5f,"panel scroll one untouched");eq(panel.secondScroll(),-2.5f,"panel scroll two untouched");eq(panel.reset(),true,"panel reset flag untouched");

        ProfileMigration migration=new ProfileMigration();
        try{eq(migration.migrate(field("version",List.of(List.of("26"))),null),false,"singleton current version skips migration");}catch(Exception error){failures.add("singleton current version: "+error);}eq(migration.steps(),List.of(),"current version runs no steps");
        try{eq(migration.migrate(field("version",List.of(25)),null),true,"singleton old version migrates");}catch(Exception error){failures.add("singleton old version: "+error);}eq(migration.steps(),List.of(25),"singleton old version starts at exact step");
        for(Object invalid:Arrays.asList(null,Map.of(),Collections.singletonList(null))){Map<String,Object> profile=field("version",invalid);profile.put("pack_organizer_enabled_bl",false);fails(UnsupportedOperationException.class,null,()->migration.migrate(profile,null),"unsupported migration version");eq(migration.steps(),List.of(),"version failure clears steps");eq(profile.containsKey("pack_organizer_enabled_bl"),true,"version failure precedes rename");}
        for(List<?> invalid:List.of(List.of(),List.of(0,1))){fails(IllegalStateException.class,"Array must have size 1, but has size "+invalid.size(),()->migration.migrate(field("version",invalid),null),"version array cardinality");}
        fails(IndexOutOfBoundsException.class,null,()->migration.migrate(field("version",List.of(-1)),null),"negative singleton version fails before migration");
        fails(NumberFormatException.class,null,()->migration.migrate(field("version",true),null),"Boolean version remains invalid");

        List<Throwable> caught=new ArrayList<>();PackOrganizer pack=new PackOrganizer(new OwnerLifecycle.Runtime(){public void caught(Throwable error){caught.add(error);}},new KeyClashes(()->false,()->{}));pack.initialize();
        pack.loadRegistered(Map.of("version",26,"enabled",false,"seen",true,"lastModified",List.of(1,2)));
        eq(caught.size(),1,"registered route catches one component failure");if(!caught.isEmpty())eq(caught.get(0).getClass(),IllegalStateException.class,"registered route preserves array failure type");
        eq(pack.owner().stage(),OwnerLifecycle.Stage.COMPLETE,"registration finishes after caught profile failure");eq(pack.owner().traits().get(OwnerTraits.DISPLAY).seen(),true,"registered load retains prior component write");eq(pack.rawEnabled(),false,"priority-100 enabled load precedes display failure");eq(pack.enabled(),false,"registration applies loaded enabled state");
        if(!failures.isEmpty())throw new AssertionError(String.join("\n",failures));
        System.out.println("ProfileValuesTest: "+checks+" checks");
    }
}
