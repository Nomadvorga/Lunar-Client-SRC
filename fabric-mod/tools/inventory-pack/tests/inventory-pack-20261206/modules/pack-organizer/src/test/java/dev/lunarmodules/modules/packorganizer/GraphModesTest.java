package dev.lunarmodules.modules.packorganizer;

import java.util.*;

/** C_02734 threshold and C_04295 generation/production selection fixtures. */
public final class GraphModesTest {
    private static int checks;
    private static void eq(Object actual,Object expected,String message){checks++;if(!Objects.equals(actual,expected))throw new AssertionError(message+": "+actual+" != "+expected);}
    private static Throwable fails(Class<? extends Throwable> type,Runnable action,String message){checks++;try{action.run();}catch(Throwable error){if(type.isInstance(error))return error;throw new AssertionError(message,error);}throw new AssertionError(message);}
    private static SettingsGraph chain(int count){SettingsGraph graph=new SettingsGraph();BooleanSetting parent=null;for(int i=0;i<count;i++){BooleanSetting setting=new BooleanSetting("node"+i,true);var group=graph.add(setting);if(parent!=null)group.parents(parent);parent=setting;}return graph;}
    public static void main(String[] args){
        fails(IllegalAccessError.class,()->new SettingsGraph.Baker("PACK_ORGANIZER",true,true,message->{}),"development baker guard rejects production owner");
        SettingsGraph.Baker test=new SettingsGraph.Baker("test",true,true,message->{});eq(chain(2).build(test,true,null).size(),1,"test ID bypasses production guard");
        List<String> warnings=new ArrayList<>();SettingsGraph.Baker deep=new SettingsGraph.Baker("owner",true,false,warnings::add);
        Throwable error=fails(StackOverflowError.class,()->chain(33).build(deep,true,null),"development depth stops before recursion beyond captured threshold");eq(error.getMessage(),"Found option with hierarchy deeper than 30 for id: owner","depth failure message");
        List<String> expected=new ArrayList<>();for(int i=22;i<=31;i++)expected.add("Depth detection: node"+i);eq(warnings,expected,"diagnostics begin at current depth >20 before increment, stop before >30 failure");
        warnings.clear();fails(StackOverflowError.class,()->chain(2).build(deep,true,null),"failed baker retains source depth for reuse");eq(warnings,List.of(),"depth failure occurs before diagnostics on reuse");
        warnings.clear();eq(chain(32).build(new SettingsGraph.Baker("owner",true,false,warnings::add),false,null).size(),1,"generation mode skips pruning and therefore all depth checks");eq(warnings,List.of(),"generation does not emit prune diagnostics");
        SettingsGraph cycle=new SettingsGraph();BooleanSetting a=new BooleanSetting("a",true),b=new BooleanSetting("b",true);cycle.add(a).parents(b);cycle.add(b).parents(a);fails(StackOverflowError.class,()->cycle.build(new SettingsGraph.Baker("cycle",true,false,message->{}),true,null),"development cycle gets bounded hierarchy failure");

        SettingsRegistry generation=new SettingsRegistry(id->true,false,true);BooleanSetting disabled=new BooleanSetting("disabled",true);generation.rebuild("owner",g->g.add(disabled).disabled(true),List.of(),false,false,message->{});eq(generation.all(),Set.of(disabled),"generation includes nodes disabled by version/module groups");
        generation.load(Map.of("options",Map.of("disabled",false)));eq(disabled.raw(),false,"generation loads known options without retired lookup");
        fails(NullPointerException.class,()->generation.load(Map.of("options",Map.of("unknown",false))),"captured generation null retired-ID set is not silently normalized");
        eq(generation.includingRetired(),Set.of(disabled),"generation has no retained retired-setting instances");
        SettingsRegistry ordinary=new SettingsRegistry(id->false,false);BooleanSetting retired=new BooleanSetting("retired",true);ordinary.rebuild("owner",g->g.add(retired).disabled(true),List.of(),true);eq(ordinary.roots(),Set.of(),"ordinary mode prunes disabled root");eq(ordinary.includingRetired(),Set.of(retired),"ordinary mode retains pruned setting before first config load");
        ordinary.load(Map.of("options",Map.of("retired",false)));Map<String,Object> saved=new LinkedHashMap<>();ordinary.save(saved);eq(saved,Map.of("options",Map.of("retired",false)),"retired key persists despite missing active setting");eq(ordinary.includingRetired(),Set.of(),"load releases retired setting instances");
        OwnerLifecycle.Runtime generationRuntime=new OwnerLifecycle.Runtime(){public int versionOrdinal(){return 0;}public boolean productionBuild(){return false;}public boolean metadataGeneration(){return true;}};
        eq(generationRuntime.metadataCategories().visible().contains(generationRuntime.metadataCategories().dev),true,"development build exposes dev category independently of generation path");eq(new OwnerLifecycle.Runtime(){}.metadataCategories().visible().contains(FeatureMetadata.DEFAULT_CATEGORIES.dev),false,"production build hides dev category");
        PackOrganizer generated=new PackOrganizer(generationRuntime,new KeyClashes(()->false,()->{}));generated.initialize();eq(generated.settings.roots(),Set.of(generated.showIncompatibleSetting),"runtime generation path preserves version-gated Pack option");
        PackOrganizer production=new PackOrganizer(new OwnerLifecycle.Runtime(){public int versionOrdinal(){return 0;}},new KeyClashes(()->false,()->{}));production.initialize();eq(production.owner().traits().has(OwnerTraits.OPTIONS),false,"production path removes pruned empty settings trait");
        System.out.println("GraphModesTest: "+checks+" checks");
    }
}
