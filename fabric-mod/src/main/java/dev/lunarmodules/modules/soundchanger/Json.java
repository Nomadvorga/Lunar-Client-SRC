package dev.lunarmodules.modules.soundchanger;

import java.util.*;

/** Small JDK-only JSON tree codec; keeps object order and numeric source spelling. */
public final class Json {
    private Json() { }
    public static Object parse(String text) { Parser p=new Parser(text);Object v=p.value();p.ws();if(p.i!=text.length())throw p.error();return v; }
    @SuppressWarnings("unchecked") public static Map<String,Object> object(Object v) { if(!(v instanceof Map))throw new IllegalArgumentException("Expected JSON object");return (Map<String,Object>)v; }
    public static String string(Object v) { if(v instanceof String||v instanceof Number||v instanceof Boolean)return v.toString();throw new IllegalArgumentException("Expected JSON primitive"); }
    public static String write(Object v) { StringBuilder b=new StringBuilder();write(v,b);return b.toString(); }
    static void write(Object v,StringBuilder b) {
        if(v==null){b.append("null");return;}
        if(v instanceof String s){quote(s,b);return;}
        if(v instanceof Boolean||v instanceof Number){b.append(v);return;}
        if(v instanceof Map<?,?> m){b.append('{');boolean first=true;for(var e:m.entrySet()){if(!first)b.append(',');first=false;quote((String)e.getKey(),b);b.append(':');write(e.getValue(),b);}b.append('}');return;}
        if(v instanceof Collection<?> c){b.append('[');boolean first=true;for(Object x:c){if(!first)b.append(',');first=false;write(x,b);}b.append(']');return;}
        throw new IllegalArgumentException("Not a JSON value: "+v.getClass());
    }
    static void quote(String s,StringBuilder b){b.append('"');for(int j=0;j<s.length();j++){char c=s.charAt(j);switch(c){case '"'->b.append("\\\"");case '\\'->b.append("\\\\");case '\n'->b.append("\\n");case '\r'->b.append("\\r");case '\t'->b.append("\\t");case '\b'->b.append("\\b");case '\f'->b.append("\\f");default->{if(c<32||c=='\u2028'||c=='\u2029')b.append(String.format(Locale.ROOT,"\\u%04x",(int)c));else b.append(c);}}}b.append('"');}
    static final class Numeric extends Number { final String raw;Numeric(String raw){this.raw=raw;}public int intValue(){return new java.math.BigDecimal(raw).intValue();}public long longValue(){return new java.math.BigDecimal(raw).longValue();}public float floatValue(){return Float.parseFloat(raw);}public double doubleValue(){return Double.parseDouble(raw);}public String toString(){return raw;} }
    static final class Parser {
        final String s;int i;Parser(String s){this.s=Objects.requireNonNull(s);}
        void ws(){while(i<s.length()&&" \r\n\t".indexOf(s.charAt(i))>=0)i++;}
        IllegalArgumentException error(){return new IllegalArgumentException("Invalid JSON at "+i);}
        boolean take(char c){ws();if(i<s.length()&&s.charAt(i)==c){i++;return true;}return false;}
        Object value(){ws();if(i==s.length())throw error();char c=s.charAt(i);if(c=='"')return str();if(c=='{'){i++;Map<String,Object> m=new LinkedHashMap<>();if(take('}'))return m;do{ws();String k=str();if(!take(':'))throw error();m.put(k,value());}while(take(','));if(!take('}'))throw error();return m;}if(c=='['){i++;List<Object> a=new ArrayList<>();if(take(']'))return a;do{a.add(value());}while(take(','));if(!take(']'))throw error();return a;}for(String word:List.of("true","false","null")){if(s.startsWith(word,i)){i+=word.length();return word.equals("null")?null:Boolean.valueOf(word);}}int start=i;while(i<s.length()&&"-+0123456789.eE".indexOf(s.charAt(i))>=0)i++;String n=s.substring(start,i);if(!n.matches("-?(0|[1-9][0-9]*)(\\.[0-9]+)?([eE][+-]?[0-9]+)?"))throw error();return new Numeric(n);}
        String str(){if(i>=s.length()||s.charAt(i++)!='"')throw error();StringBuilder b=new StringBuilder();while(i<s.length()){char c=s.charAt(i++);if(c=='"')return b.toString();if(c=='\\'){if(i==s.length())throw error();char e=s.charAt(i++);switch(e){case '"','\\','/'->b.append(e);case 'b'->b.append('\b');case 'f'->b.append('\f');case 'n'->b.append('\n');case 'r'->b.append('\r');case 't'->b.append('\t');case 'u'->{if(i+4>s.length())throw error();b.append((char)Integer.parseInt(s.substring(i,i+4),16));i+=4;}default->throw error();}}else{if(c<32)throw error();b.append(c);}}throw error();}
    }
}
