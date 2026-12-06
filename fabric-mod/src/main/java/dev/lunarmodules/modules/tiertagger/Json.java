package dev.lunarmodules.modules.tiertagger;

import java.math.BigDecimal;
import java.util.*;

/** JDK-only JSON syntax reader; policy callers retain the original field/type decisions. */
final class Json {
    private final String source; private int at;
    private Json(String source) { this.source=Objects.requireNonNull(source); }
    static Object parse(String source) { Json p=new Json(source); Object v=p.value();p.space();if(p.at!=source.length())throw p.error();return v; }
    static boolean primitive(Object v) { return v instanceof String||v instanceof Number||v instanceof Boolean; }
    static String string(Object v) { if(!primitive(v))throw new IllegalArgumentException("Expected primitive");return v.toString(); }
    static int integer(Object v) { return v instanceof Number n?n.intValue():new BigDecimal(string(v)).intValue(); }
    static long longValue(Object v) { return v instanceof Number n?n.longValue():new BigDecimal(string(v)).longValue(); }
    static boolean bool(Object v) { return v instanceof Boolean b?b:Boolean.parseBoolean(string(v)); }
    @SuppressWarnings("unchecked") static Map<String,Object> object(Object v) { if(!(v instanceof Map))throw new IllegalArgumentException("Expected object");return (Map<String,Object>)v; }
    static List<?> array(Object v) { if(!(v instanceof List<?> l))throw new IllegalArgumentException("Expected array");return l; }
    private IllegalArgumentException error() { return new IllegalArgumentException("Invalid JSON at "+at); }
    private void space() { while(at<source.length()&&" \n\r\t".indexOf(source.charAt(at))>=0)at++; }
    private boolean take(char c) {space();if(at<source.length()&&source.charAt(at)==c){at++;return true;}return false;}
    private Object value() {
        space();if(at==source.length())throw error();char c=source.charAt(at);
        if(c=='"')return text();
        if(take('{')) {Map<String,Object> m=new LinkedHashMap<>();if(take('}'))return m;do{space();if(at==source.length()||source.charAt(at)!='"')throw error();String k=text();if(!take(':'))throw error();m.put(k,value());}while(take(','));if(!take('}'))throw error();return m;}
        if(take('[')) {List<Object> l=new ArrayList<>();if(take(']'))return l;do{l.add(value());}while(take(','));if(!take(']'))throw error();return l;}
        for(String literal:List.of("true","false","null"))if(source.startsWith(literal,at)){at+=literal.length();return literal.equals("null")?null:literal.equals("true");}
        int start=at;while(at<source.length()&&"-+0123456789.eE".indexOf(source.charAt(at))>=0)at++;
        String n=source.substring(start,at);if(!n.matches("-?(0|[1-9][0-9]*)(\\.[0-9]+)?([eE][+-]?[0-9]+)?"))throw error();return new BigDecimal(n);
    }
    private String text() {
        at++;StringBuilder out=new StringBuilder();while(at<source.length()){char c=source.charAt(at++);if(c=='"')return out.toString();
            if(c<32)throw error();if(c!='\\'){out.append(c);continue;}if(at==source.length())throw error();char e=source.charAt(at++);
            switch(e){case '"','\\','/'->out.append(e);case 'b'->out.append('\b');case 'f'->out.append('\f');case 'n'->out.append('\n');case 'r'->out.append('\r');case 't'->out.append('\t');case 'u'->{if(at+4>source.length())throw error();out.append((char)Integer.parseInt(source.substring(at,at+4),16));at+=4;}default->throw error();}
        }throw error();
    }
}
