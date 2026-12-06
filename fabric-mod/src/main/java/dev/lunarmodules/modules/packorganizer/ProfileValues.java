package dev.lunarmodules.modules.packorganizer;

import java.util.List;
import java.util.Map;

/** Gson scalar access for the maps/lists/primitives profile representation.
 * Boolean setting codecs deliberately use their separate strict decode path. */
final class ProfileValues {
    private ProfileValues(){ }
    private static Object scalar(Object value){
        if(value instanceof List<?> array){
            if(array.size()!=1)throw new IllegalStateException("Array must have size 1, but has size "+array.size());
            return scalar(array.get(0));
        }
        if(value==null)throw new UnsupportedOperationException("JsonNull");
        if(value instanceof Map<?,?>)throw new UnsupportedOperationException("JsonObject");
        return value;
    }
    static boolean booleanValue(Object input){Object value=scalar(input);return value instanceof Boolean bool?bool:Boolean.parseBoolean(value.toString());}
    static long longValue(Object input){Object value=scalar(input);return value instanceof Number number?number.longValue():Long.parseLong(value.toString());}
    static int intValue(Object input){Object value=scalar(input);return value instanceof Number number?number.intValue():Integer.parseInt(value.toString());}
}
