package dev.lunarmodules.modules.packorganizer;

import java.util.*;
import java.util.concurrent.atomic.*;

public final class FeatureMetadataTest {
    private static int checks;
    private static void eq(Object actual,Object expected,String message){checks++;if(!Objects.equals(actual,expected))throw new AssertionError(message+": "+actual+" != "+expected);}
    private static void check(boolean value,String message){checks++;if(!value)throw new AssertionError(message);}
    private static void fails(Class<? extends Throwable> type,Runnable action,String message){checks++;try{action.run();}catch(Throwable error){if(type.isInstance(error))return;throw new AssertionError(message,error);}throw new AssertionError(message);}
    private static final class Runtime implements OwnerLifecycle.Runtime {
        final FeatureMetadata.Categories categories=new FeatureMetadata.Categories(true);
        FeatureMetadata.Entry entry;int lookups;boolean development;
        public FeatureMetadata.Entry metadata(String id){eq(id,PackOrganizer.ID,"default metadata lookup id");lookups++;return entry;}
        public FeatureMetadata.Categories metadataCategories(){return categories;}
        public boolean developmentMetadata(){return development;}
        public String translate(String path,String key,Object... args){return key.equals("name")?"Páck Organizer":path+"/"+key+Arrays.toString(args);}
    }
    public static void main(String[] args){
        Runtime runtime=new Runtime();FeatureMetadata.Categories registry=runtime.categories;
        eq(new ArrayList<>(registry.visible()),List.of(registry.fresh,registry.hud,registry.server,registry.mechanic,registry.dev),"category publication order");
        check(registry.register("none",true)==registry.none&&!registry.visible().contains(registry.none),"existing invisible category never promoted");
        eq(registry.server.languagePath(),"gui.components","category translations");
        Set<FeatureMetadata.Category> mutable=new HashSet<>(Set.of(registry.server));
        FeatureMetadata.Entry entry=new FeatureMetadata.Entry(Set.of("Alias"),new LinkedHashSet<>(List.of("server","custom")),Set.of("Author"),"custom.%s");
        Set<FeatureMetadata.Category> result=entry.categories(mutable,registry);eq(result,Set.of(registry.register("custom",false)),"category changes toggle membership");eq(mutable,result,"category transform mutates caller before immutable copy");fails(UnsupportedOperationException.class,()->result.clear(),"category result immutable");
        eq(entry.languageRoot("PACK"),"custom.PACK","language placeholder");eq(new FeatureMetadata.Entry(null,null,null,"").languageRoot("PACK"),"features.PACK","empty language uses default");eq(new FeatureMetadata.Entry(null,null,null,"fixed").languageRoot("PACK"),"fixed","fixed language root");
        Set<String> aliases=new LinkedHashSet<>(List.of("Alias","Keep"));eq(entry.aliases(aliases),Set.of("Keep"),"nonempty aliases symmetric difference");eq(aliases,Set.of("Keep"),"aliases mutate source");eq(entry.aliases(Set.of()),Set.of("Alias"),"empty aliases replaced without mutation");fails(UnsupportedOperationException.class,()->entry.aliases(Set.of("Other")),"nonempty immutable alias input fails");
        runtime.entry=entry;PackOrganizer pack=new PackOrganizer(runtime,new KeyClashes(()->false,()->{}));pack.initialize();OwnerLifecycle.Details details=pack.owner().traits().get(OwnerTraits.DETAILS);
        eq(runtime.lookups,1,"initialization looks up catalog exactly once");eq(details.languagePath(),"custom.PACK_ORGANIZER.details","catalog path used in actual owner");eq(details.categories(),Set.of(registry.server,registry.register("custom",false)),"Pack default categories transformed from empty");eq(details.originalAuthors(),Set.of("Author"),"catalog authors");eq(details.aliases(),Set.of("Alias"),"catalog aliases");eq(details.info("key",3),"custom.PACK_ORGANIZER.info/key[3]","info translates with forwarded arguments");
        check(pack.owner().traits().get(OwnerTraits.INDEX).matches("alias",false),"catalog aliases feed owner search");
        OwnerLifecycle.Details again=new FeatureMetadata.Builder().hidden().categories(registry.server,registry.dev).build(pack.owner(),runtime);
        eq(again.categories(),Set.of(registry.dev),"hidden features only retain explicitly declared dev category");eq(again.aliases(),Set.of("Alias"),"hidden still loads aliases");
        runtime.development=true;again=new FeatureMetadata.Builder().hidden().developer().build(pack.owner(),runtime);eq(again.categories(),Set.of(registry.dev),"development marker injected before hidden branch");eq(again.aliases(),Set.of(),"generation lookup supplies empty catalog entry");eq(again.languagePath(),"features.PACK_ORGANIZER.details","generation ignores live catalog language changes");runtime.development=false;
        pack.owner().traits().put(OwnerTraits.SUPPORT,new OwnerLifecycle.Support(false,null));again=new FeatureMetadata.Builder().categories(registry.server).build(pack.owner(),runtime);check(again.categories().isEmpty(),"unsupported features skip normal category transform");pack.owner().traits().remove(OwnerTraits.SUPPORT);
        int before=runtime.lookups;pack.owner().traits().put(OwnerTraits.PARENT,()->true);again=new FeatureMetadata.Builder().build(pack.owner(),runtime);eq(runtime.lookups,before,"children skip metadata lookup");eq(again.languagePath(),"features.PACK_ORGANIZER.details","child default root");check(again.aliases().isEmpty(),"child does not inherit catalog aliases");pack.owner().traits().remove(OwnerTraits.PARENT);
        fails(UnsupportedOperationException.class,()->new FeatureMetadata.Builder().aliases("Base").build(pack.owner(),runtime),"builder retains original nonempty immutable alias failure");
        AtomicInteger supplied=new AtomicInteger();OwnerLifecycle.Details suppliedDetails=new FeatureMetadata.Builder().name(()->"N"+supplied.incrementAndGet()).description(()->null).vanilla(true).build(pack.owner(),runtime);
        eq(suppliedDetails.name(),"N1","supplied name");eq(suppliedDetails.name(),"N2","name is reevaluated");eq(suppliedDetails.description(),null,"supplied null description not translated");check(suppliedDetails.vanilla(),"vanilla metadata flag");
        System.out.println("FeatureMetadataTest: "+checks+" checks");
    }
}
