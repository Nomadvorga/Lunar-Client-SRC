package dev.lunarmodules.modules.inventorymod;

import java.io.IOException;
import java.util.*;
import java.util.function.Consumer;

/** C_02709 and C_04270.m_24093/94: fresh priority-sorted trait discovery. */
public interface InventoryConfiguration {
    void load(Map<String,?> input) throws IOException;
    void save(Map<String,Object> output) throws IOException;
    default int priority(){return 1000;}
    private static List<InventoryConfiguration> discover(InventoryTraits traits,List<InventoryConfiguration> previous){
        List<InventoryConfiguration> result=new ArrayList<>();
        for(Object value:traits.values())if(value instanceof InventoryConfiguration config&&(previous==null||!previous.contains(config)))result.add(config);
        result.sort(Comparator.comparingInt(InventoryConfiguration::priority));return result;
    }
    static void load(InventoryTraits traits,Map<String,?> input,Consumer<IOException> failures){load(traits,input,null,failures);}
    private static void load(InventoryTraits traits,Map<String,?> input,List<InventoryConfiguration> previous,Consumer<IOException> failures){
        int count=traits.size();List<InventoryConfiguration> current=discover(traits,previous);
        for(InventoryConfiguration config:current)try{config.load(input);}catch(IOException failure){failures.accept(failure);}
        if(count!=traits.size()){if(previous!=null)current.addAll(previous);load(traits,input,current,failures);}
    }
    static void save(InventoryTraits traits,Map<String,Object> output,Consumer<IOException> failures){for(InventoryConfiguration config:discover(traits,null))try{config.save(output);}catch(IOException failure){failures.accept(failure);}}
}
