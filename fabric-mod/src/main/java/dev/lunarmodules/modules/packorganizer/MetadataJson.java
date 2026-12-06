package dev.lunarmodules.modules.packorganizer;

import java.io.*;
import java.util.*;

/** JSON emission for metadata trees; parsing is the injected Gson primitive. */
final class MetadataJson {
    private MetadataJson(){ }
    static void write(Object value,Writer output,boolean pretty) throws IOException {write(value,output,pretty,0);}
    private static void write(Object value,Writer output,boolean pretty,int depth) throws IOException {
        if(value==null){output.write("null");return;}
        if(value instanceof Map<?,?> map){
            output.write('{');boolean first=true;
            for(var entry:map.entrySet()){
                // Gson's default serializeNulls=false omits object nulls, including raw mods.
                if(entry.getValue()==null)continue;
                if(!first)output.write(',');if(pretty){output.write('\n');indent(output,depth+1);}first=false;
                quote(entry.getKey().toString(),output);output.write(pretty?": ":":");write(entry.getValue(),output,pretty,depth+1);
            }
            if(pretty&&!first){output.write('\n');indent(output,depth);}output.write('}');
        }else if(value instanceof Iterable<?> array){
            output.write('[');boolean first=true;for(Object item:array){if(!first)output.write(',');if(pretty){output.write('\n');indent(output,depth+1);}first=false;write(item,output,pretty,depth+1);}
            if(pretty&&!first){output.write('\n');indent(output,depth);}output.write(']');
        }else if(value instanceof Boolean||value instanceof Number)output.write(value.toString());
        else quote(value.toString(),output);
    }
    private static void indent(Writer output,int depth) throws IOException {output.write("  ".repeat(depth));}
    private static void quote(String value,Writer output) throws IOException {
        output.write('"');for(char c:value.toCharArray())switch(c){
            case '"'->output.write("\\\"");case '\\'->output.write("\\\\");case '\n'->output.write("\\n");case '\r'->output.write("\\r");case '\t'->output.write("\\t");case '\b'->output.write("\\b");case '\f'->output.write("\\f");
            default->{if(c<32||c=='<'||c=='>'||c=='&'||c=='='||c=='\''||c=='\u2028'||c=='\u2029')output.write(String.format("\\u%04x",(int)c));else output.write(c);}
        }output.write('"');
    }
}
