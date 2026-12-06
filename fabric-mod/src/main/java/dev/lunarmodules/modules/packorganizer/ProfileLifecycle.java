package dev.lunarmodules.modules.packorganizer;

import java.io.IOException;
import java.util.*;
import java.util.function.*;

/** C_04270.m_24093/m_24094/m_09395 profile traversal over the owner's current
 * trait values. This implements traversal, not C_04617's separate trait map. */
public final class ProfileLifecycle {
    public interface Component {
        int priority();
        void load(Map<String,?> input) throws IOException;
        void save(Map<String,Object> output) throws IOException;
    }
    private final Supplier<? extends Collection<?>> values;
    private final IntSupplier size;
    private final Consumer<IOException> errors;
    public ProfileLifecycle(Supplier<? extends Collection<?>> values,IntSupplier size,Consumer<IOException> errors){this.values=Objects.requireNonNull(values);this.size=Objects.requireNonNull(size);this.errors=Objects.requireNonNull(errors);}
    public List<Component> components(List<Component> excluded){
        List<Component> result=new ArrayList<>();
        for(Object value:values.get())if(value instanceof Component component&&(excluded==null||!excluded.contains(component)))result.add(component);
        result.sort(Comparator.comparingInt(Component::priority));return result;
    }
    public void save(Map<String,Object> output){for(Component component:components(null))try{component.save(output);}catch(IOException error){errors.accept(error);}}
    public void load(Map<String,?> input){load(input,null);}
    private void load(Map<String,?> input,List<Component> excluded){
        int before=size.getAsInt();List<Component> loaded=components(excluded);
        for(Component component:loaded)try{component.load(input);}catch(IOException error){errors.accept(error);}
        if(before!=size.getAsInt()){if(excluded!=null)loaded.addAll(excluded);load(input,loaded);}
    }
}
