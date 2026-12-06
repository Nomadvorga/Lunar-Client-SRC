package dev.lunarmodules.modules.packorganizer;

import java.util.*;
import java.util.function.Supplier;

/** C_03012/C_03019/C_04343: local catalog transforms and details construction.
 * Catalog transport, profile files and the build's development flag are supplied
 * by the adapter; this class does not start network requests or write files. */
public final class FeatureMetadata {
    private FeatureMetadata(){ }
    public static final class Category {
        private final String name;
        private Category(String name){this.name=name;}
        public String name(){return name;}
        public String languagePath(){return "gui.components";}
        @Override public String toString(){return name;}
    }
    public static final class Categories {
        private final Map<String,Category> entries=new HashMap<>();
        private final List<Category> visible=new ArrayList<>();
        public final Category fresh,hud,server,mechanic,dev,none;
        public Categories(boolean developerVisible){
            fresh=register("new",true);hud=register("hud",true);
            server=register("server",true);mechanic=register("mechanic",true);
            dev=register("dev",developerVisible);none=register("none",false);
        }
        public Category register(String name,boolean shown){
            if(entries.containsKey(name))return entries.get(name);
            Category category=new Category(name);entries.put(name,category);
            if(shown)visible.add(category);return category;
        }
        public Collection<Category> values(){return entries.values();}
        public Collection<Category> visible(){return visible;}
    }
    /** Independent default catalog; adapters can provide a build-specific one. */
    public static final Categories DEFAULT_CATEGORIES=new Categories(false);
    public static final Categories DEVELOPMENT_CATEGORIES=new Categories(true);
    private static final Entry EMPTY_ENTRY=new Entry(null,null,null,null);
    public record Entry(Set<String> aliases,Set<String> categoryChanges,
                        Set<String> originalAuthors,String languagePath) {
        public String languageRoot(String id){
            if(languagePath!=null&&!languagePath.isEmpty())return languagePath.contains("%s")?String.format(languagePath,id):languagePath;
            return "features."+id;
        }
        public Set<Category> categories(Set<Category> existing,Categories registry){
            if(categoryChanges!=null&&!categoryChanges.isEmpty())for(String name:categoryChanges){
                Category category=registry.register(name,false);
                if(existing.contains(category))existing.remove(category);else existing.add(category);
            }
            return immutable(existing);
        }
        public Set<String> aliases(Set<String> existing){return toggle(existing,aliases);}
        public Set<String> authors(Set<String> existing){return toggle(existing,originalAuthors);}
        private static <T> Set<T> toggle(Set<T> existing,Set<T> changes){
            if(changes!=null&&!changes.isEmpty()){
                Set<T> target=existing==null?Set.of():existing;
                if(target.isEmpty())return immutable(changes);
                // Source mutates a nonempty input. Preserve failures for immutable
                // builder sets, rather than silently normalizing them into copies.
                for(T value:changes)if(target.contains(value))target.remove(value);else target.add(value);
                return immutable(target);
            }
            return existing==null?Set.of():immutable(existing);
        }
    }
    private static <T> Set<T> immutable(Collection<T> source){
        LinkedHashSet<T> copy=new LinkedHashSet<>();for(T value:source)copy.add(Objects.requireNonNull(value));
        return Collections.unmodifiableSet(copy);
    }
    /** C_04343.C_04344; Pack uses its default, childless builder. */
    public static final class Builder {
        private String id;
        private Set<Category> categories;
        private Set<String> aliases,authors;
        private Supplier<String> name,description;
        private boolean hidden,developer,vanilla;
        public Builder id(String value){id=value;return this;}
        public Builder categories(Category... values){categories=immutable(Arrays.asList(values));return this;}
        public Builder aliases(String... values){aliases=Set.of(values);return this;}
        public Builder authors(String... values){authors=Set.of(values);return this;}
        public Builder name(Supplier<String> value){name=value;return this;}
        public Builder description(Supplier<String> value){description=value;return this;}
        public Builder hidden(){hidden=true;return this;}
        public Builder developer(){developer=true;return this;}
        public Builder vanilla(boolean value){vanilla=value;return this;}
        public OwnerLifecycle.Details build(OwnerLifecycle owner,OwnerLifecycle.Runtime runtime){
            String key=id==null?PackOrganizer.ID:id;
            Entry entry=null;
            if(!owner.traits().has(OwnerTraits.PARENT)){
                entry=runtime.metadata(key);
                // C_03016.m_14831 supplies its empty entry while generating.
                if(runtime.metadataGeneration())entry=EMPTY_ENTRY;
            }
            Categories registry=runtime.metadataCategories();
            LinkedHashSet<Category> built=new LinkedHashSet<>();
            if(runtime.metadataGeneration()&&developer)built.add(registry.dev);
            OwnerLifecycle.Support support=owner.traits().get(OwnerTraits.SUPPORT);
            if(hidden||support!=null&&!support.supported()){
                if(categories!=null)for(Category category:categories)if(category==registry.dev){built.add(registry.dev);break;}
            }else{
                Set<Category> ordinary=new HashSet<>();if(categories!=null)ordinary.addAll(categories);
                // Pack does not install the HUD trait; no HUD category is invented.
                if(entry!=null)ordinary=entry.categories(ordinary,registry);
                built.addAll(ordinary);
            }
            Set<String> builtAliases,builtAuthors;String root;
            if(entry!=null){builtAliases=entry.aliases(aliases);builtAuthors=entry.authors(authors);root=entry.languageRoot(key);}
            else {builtAliases=aliases==null?Set.of():immutable(aliases);builtAuthors=authors==null?Set.of():immutable(authors);root="features."+key;}
            return new OwnerLifecycle.Details(root,runtime,immutable(built),builtAliases,builtAuthors,vanilla,name,description);
        }
    }
}
