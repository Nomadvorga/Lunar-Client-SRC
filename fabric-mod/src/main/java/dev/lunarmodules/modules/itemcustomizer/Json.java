package dev.lunarmodules.modules.itemcustomizer;

import java.util.*;

/** JDK-only JSON transport for the recovered object codecs; no reference classes are loaded. */
public final class Json {
    private Json() {}
    @SuppressWarnings("unchecked") public static Map<String,Object> object(Object value) {
        if(!(value instanceof Map<?,?>))throw new IllegalArgumentException("Expected JSON object");
        return (Map<String,Object>)value;
    }
    @SuppressWarnings("unchecked") public static List<Object> array(Object value) {
        if(!(value instanceof List<?>))throw new IllegalArgumentException("Expected JSON array");return (List<Object>)value;
    }
    public static Map<String,Object> map(Object... pairs) {
        var result=new LinkedHashMap<String,Object>();for(int i=0;i<pairs.length;i+=2)result.put((String)pairs[i],pairs[i+1]);return result;
    }
    public static String text(Object o){return Objects.requireNonNull(o).toString();}
    public static double number(Object o){return o instanceof Number n?n.doubleValue():Double.parseDouble(text(o));}
    public static boolean bool(Object o){return o instanceof Boolean b?b:Boolean.parseBoolean(text(o));}
    public static Object parse(String source) {Parser p=new Parser(source);Object result=p.value();p.ws();if(p.at!=source.length())throw p.error();return result;}
    public static String write(Object value) {
        StringBuilder out=new StringBuilder();append(out,value);return out.toString();
    }
    private static void append(StringBuilder b,Object v) {
        if(v==null){b.append("null");return;}
        if(v instanceof String s) {
            b.append('"');for(int i=0;i<s.length();i++) {char ch=s.charAt(i);switch(ch) {
                case '"' -> b.append("\\\"");case '\\' -> b.append("\\\\");case '\n' -> b.append("\\n");case '\r' -> b.append("\\r");case '\t' -> b.append("\\t");
                default -> {if(ch<32)b.append(String.format(Locale.ROOT,"\\u%04x",(int)ch));else b.append(ch);}
            }}b.append('"');
        } else if(v instanceof Number n) {
            if(n instanceof Double d&&!Double.isFinite(d)||n instanceof Float f&&!Float.isFinite(f))throw new IllegalArgumentException("Nonfinite JSON number");b.append(n);
        } else if(v instanceof Boolean) b.append(v);
        else if(v instanceof Map<?,?> m) {b.append('{');boolean comma=false;for(var e:m.entrySet()){if(comma)b.append(',');comma=true;append(b,e.getKey().toString());b.append(':');append(b,e.getValue());}b.append('}');}
        else if(v instanceof Iterable<?> list) {b.append('[');boolean comma=false;for(Object item:list){if(comma)b.append(',');comma=true;append(b,item);}b.append(']');}
        else throw new IllegalArgumentException("Unsupported JSON value "+v.getClass());
    }
    private static final class Parser {
        final String source;int at;
        Parser(String source){this.source=Objects.requireNonNull(source);}
        IllegalArgumentException error(){return new IllegalArgumentException("Invalid JSON at "+at);}
        void ws(){while(at<source.length()&&Character.isWhitespace(source.charAt(at)))at++;}
        boolean eat(char ch){ws();if(at<source.length()&&source.charAt(at)==ch){at++;return true;}return false;}
        Object value(){
            ws();if(at==source.length())throw error();char ch=source.charAt(at);
            if(ch=='"')return string();
            if(eat('{')){var map=new LinkedHashMap<String,Object>();if(eat('}'))return map;do{ws();if(at==source.length()||source.charAt(at)!='"')throw error();String key=string();if(!eat(':'))throw error();map.put(key,value());}while(eat(','));if(!eat('}'))throw error();return map;}
            if(eat('[')){var list=new ArrayList<Object>();if(eat(']'))return list;do{list.add(value());}while(eat(','));if(!eat(']'))throw error();return list;}
            for(String word:List.of("true","false","null"))if(source.startsWith(word,at)){at+=word.length();return word.equals("null")?null:word.equals("true");}
            int start=at;if(at<source.length()&&source.charAt(at)=='-')at++;
            if(at>=source.length()||!Character.isDigit(source.charAt(at)))throw error();
            if(source.charAt(at)=='0')at++;else while(at<source.length()&&Character.isDigit(source.charAt(at)))at++;
            if(at<source.length()&&source.charAt(at)=='.'){at++;int before=at;while(at<source.length()&&Character.isDigit(source.charAt(at)))at++;if(at==before)throw error();}
            if(at<source.length()&&(source.charAt(at)=='e'||source.charAt(at)=='E')){at++;if(at<source.length()&&(source.charAt(at)=='+'||source.charAt(at)=='-'))at++;int before=at;while(at<source.length()&&Character.isDigit(source.charAt(at)))at++;if(at==before)throw error();}
            String token=source.substring(start,at);try{if(token.indexOf('.')<0&&token.indexOf('e')<0&&token.indexOf('E')<0)return Long.parseLong(token);return new java.math.BigDecimal(token);}catch(NumberFormatException e){throw error();}
        }
        String string(){
            at++;StringBuilder b=new StringBuilder();while(at<source.length()) {char ch=source.charAt(at++);if(ch=='"')return b.toString();if(ch<32)throw error();if(ch!='\\'){b.append(ch);continue;}
                if(at==source.length())throw error();char escaped=source.charAt(at++);switch(escaped){
                    case '"','\\','/' -> b.append(escaped);case 'b' -> b.append('\b');case 'f' -> b.append('\f');case 'n' -> b.append('\n');case 'r' -> b.append('\r');case 't' -> b.append('\t');
                    case 'u' -> {if(at+4>source.length())throw error();try{b.append((char)Integer.parseInt(source.substring(at,at+4),16));}catch(NumberFormatException e){throw error();}at+=4;}
                    default -> throw error();
                }
            }throw error();
        }
    }
}
