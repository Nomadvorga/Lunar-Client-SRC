package dev.lunarmodules.modules.packorganizer;

import java.util.*;
import java.util.function.*;
import java.util.regex.*;

/** C_02296..C_02300 and C_04778.m_26079: positional cached replacements.
 * Numeric placeholder IDs delimit slots in encounter order; they are not
 * indexes into the later argument array. The captured C_02301 has no variables. */
public final class CachedText {
    private static final Pattern PLACEHOLDER=Pattern.compile("(?<raw>[$%](?<id>\\d+)?(?<i18n>\\$[sdf])?(\\{(?<name>[a-zA-Z0-9]+)})?)");
    private final Object[] parts;
    private final boolean constant;
    private CachedText(Object[] parts,boolean constant){this.parts=parts;this.constant=constant;}
    public static CachedText constant(String value){return new CachedText(new Object[]{value},true);}
    public int parameterCount(){return constant?0:parts.length-1;}
    public String render(Object... arguments){
        if(constant)return (String)parts[0];
        StringBuilder output=new StringBuilder();
        for(int index=0;index<parts.length;index++){
            Object part=parts[index];output.append(part instanceof Supplier<?> supplied?supplied.get().toString():part.toString());
            if(index<arguments.length)output.append(arguments[index].toString());
        }
        return output.toString();
    }
    @SafeVarargs public final <T> String renderMapped(Function<T,String> mapper,T... arguments){
        if(constant)return (String)parts[0];
        StringBuilder output=new StringBuilder();
        for(int index=0;index<parts.length;index++){
            Object part=parts[index];output.append(part instanceof Supplier<?> supplied?supplied.get().toString():part.toString());
            if(index<arguments.length)output.append(mapper.apply(arguments[index]));
        }
        return output.toString();
    }
    public record Variable(boolean dynamic,Supplier<?> replacement){ }
    public static CachedText parse(String text){return parse(text,name->null);}
    public static CachedText parse(String text,Function<String,Variable> variables){
        Builder builder=new Builder();Matcher matches=PLACEHOLDER.matcher(text);int previous=0;
        while(matches.find()){
            String id=matches.group("id"),name=matches.group("name");builder.text(text.substring(previous,matches.start()));
            if(name!=null){
                Variable variable=variables.apply(name);
                if(variable==null)builder.text("null");
                else if(variable.dynamic())builder.supplied(variable.replacement());
                else builder.text(variable.replacement().get().toString());
            }else if(id!=null)builder.slot();
            previous=matches.end();
        }
        return builder.text(text.substring(previous)).build();
    }
    public static final class Builder {
        private final List<Object> parts=new ArrayList<>();
        private List<Object> dynamic;
        private String text="";
        private boolean hasDynamic;
        public Builder text(String value){text=text+value;return this;}
        public Builder supplied(Supplier<?> value){
            if(value==null)return this;
            if(dynamic==null)dynamic=new ArrayList<>();
            if(!text.isEmpty()){dynamic.add(text);text="";}
            hasDynamic=true;dynamic.add(value);return this;
        }
        public Builder slot(){
            if(dynamic!=null)flushDynamic();else parts.add(text);
            text="";return this;
        }
        private void flushDynamic(){
            if(!text.isEmpty())dynamic.add(text);
            Object[] captured=dynamic.toArray();
            parts.add((Supplier<String>)()->{
                StringBuilder output=new StringBuilder();
                for(Object part:captured)output.append(part instanceof Supplier<?> supplied?supplied.get().toString():part.toString());
                return output.toString();
            });
            dynamic=null;
        }
        public CachedText build(){
            if(!parts.isEmpty()||dynamic!=null&&!dynamic.isEmpty()){
                if(dynamic!=null)flushDynamic();else if(!text.isEmpty())parts.add(text);
                return new CachedText(hasDynamic?parts.toArray():parts.toArray(new String[0]),false);
            }
            if(text.isEmpty())throw new RuntimeException("CachedReplacement.Builder created with nothing set!");
            return constant(text);
        }
    }
}
