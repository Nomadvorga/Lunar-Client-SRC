package dev.lunarmodules.modules.quickplay;

import java.util.*;

/** Small JDK-only JSON tree codec. Objects retain input order; JSON null is Java null. */
public final class Json {
    private Json() {}
    public static Object parse(String text) { Parser p = new Parser(Objects.requireNonNull(text)); Object v=p.value(); p.ws(); if(p.i!=text.length())throw p.error(); return v; }
    @SuppressWarnings("unchecked") public static Map<String,Object> object(Object v) { if(!(v instanceof Map))throw new IllegalArgumentException("Expected object"); return (Map<String,Object>)v; }
    @SuppressWarnings("unchecked") public static List<Object> array(Object v) { if(!(v instanceof List))throw new IllegalArgumentException("Expected array"); return (List<Object>)v; }
    public static String string(Object v) { if(v==null||v instanceof Map||v instanceof List)throw new IllegalArgumentException("Expected primitive"); return v.toString(); }
    public static long number(Object v) { return v instanceof Number n?n.longValue():Long.parseLong(string(v)); }
    public static boolean bool(Object v) { return v instanceof Boolean b?b:Boolean.parseBoolean(string(v)); }
    public static Object required(Map<String,Object> o,String k) { Object v=o.get(k); if(v==null)throw new NoSuchElementException("Missing '"+k+"'"); return v; }
    public static String write(Object v) {
        if(v==null)return "null";
        if(v instanceof String s){StringBuilder b=new StringBuilder("\""); for(char c:s.toCharArray())switch(c){case '"'->b.append("\\\"");case '\\'->b.append("\\\\");case '\n'->b.append("\\n");case '\r'->b.append("\\r");case '\t'->b.append("\\t");default->{if(c<32)b.append(String.format(Locale.ROOT,"\\u%04x",(int)c));else b.append(c);}} return b.append('"').toString();}
        if(v instanceof Map<?,?> m){StringJoiner j=new StringJoiner(",","{","}");m.forEach((k,x)->j.add(write(k.toString())+":"+write(x)));return j.toString();}
        if(v instanceof Iterable<?> a){StringJoiner j=new StringJoiner(",","[","]");for(Object x:a)j.add(write(x));return j.toString();}
        if(v instanceof Boolean||v instanceof Number)return v.toString(); throw new IllegalArgumentException("Not JSON: "+v.getClass());
    }
    private static final class Parser {
        final String s;int i;Parser(String s){this.s=s;}
        IllegalArgumentException error(){return new IllegalArgumentException("Invalid JSON at "+i);}
        void ws(){while(i<s.length()&&Character.isWhitespace(s.charAt(i)))i++;}
        Object value(){ws();if(i>=s.length())throw error();char c=s.charAt(i);if(c=='"')return str();if(c=='{'){i++;Map<String,Object> m=new LinkedHashMap<>();ws();if(take('}'))return m;do{ws();if(i>=s.length()||s.charAt(i)!='"')throw error();String k=str();ws();need(':');m.put(k,value());ws();}while(take(','));need('}');return m;}if(c=='['){i++;List<Object>a=new ArrayList<>();ws();if(take(']'))return a;do{a.add(value());ws();}while(take(','));need(']');return a;}for(String k:List.of("true","false","null"))if(s.startsWith(k,i)){i+=k.length();return k.equals("null")?null:k.equals("true");}int start=i;if(take('-')){}if(take('0')){}else{if(i>=s.length()||!Character.isDigit(s.charAt(i)))throw error();while(i<s.length()&&Character.isDigit(s.charAt(i)))i++;}boolean dec=false;if(take('.')){dec=true;int n=i;while(i<s.length()&&Character.isDigit(s.charAt(i)))i++;if(n==i)throw error();}if(i<s.length()&&(s.charAt(i)=='e'||s.charAt(i)=='E')){dec=true;i++;if(!take('+'))take('-');int n=i;while(i<s.length()&&Character.isDigit(s.charAt(i)))i++;if(n==i)throw error();}try{String n=s.substring(start,i);if(dec)return Double.valueOf(n);return Long.valueOf(n);}catch(NumberFormatException e){throw error();}}
        boolean take(char c){if(i<s.length()&&s.charAt(i)==c){i++;return true;}return false;}
        void need(char c){if(!take(c))throw error();}
        String str(){need('"');StringBuilder b=new StringBuilder();while(i<s.length()){char c=s.charAt(i++);if(c=='"')return b.toString();if(c<32)throw error();if(c!='\\'){b.append(c);continue;}if(i>=s.length())throw error();char e=s.charAt(i++);switch(e){case '"','\\','/'->b.append(e);case 'b'->b.append('\b');case 'f'->b.append('\f');case 'n'->b.append('\n');case 'r'->b.append('\r');case 't'->b.append('\t');case 'u'->{if(i+4>s.length())throw error();try{b.append((char)Integer.parseInt(s.substring(i,i+4),16));}catch(NumberFormatException ex){throw error();}i+=4;}default->throw error();}}throw error();}
    }
}
