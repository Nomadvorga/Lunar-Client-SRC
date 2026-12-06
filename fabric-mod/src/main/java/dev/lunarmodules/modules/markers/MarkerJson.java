package dev.lunarmodules.modules.markers;

import java.util.*;
import dev.lunarmodules.modules.markers.Markers.*;
import dev.lunarmodules.modules.markers.MarkerMappings.C_03235;
import dev.lunarmodules.modules.markers.MarkerMappings.C_03265;

/** JDK-only codec of the recovered Gson field schema (not the protobuf wire encoding). */
public final class MarkerJson {
    private MarkerJson(){}
    public static String description(Description d){
        Map<String,Object> out=new LinkedHashMap<>();
        if(d.type()!=null)out.put("type",d.type().name());
        if(d.typeKey()!=null){Map<String,Object> key=new LinkedHashMap<>();key.put("value",d.typeKey().value());
            // C_03265 serializer bytecode offsets 18..51: != EMPTY && isEmpty(), not !isEmpty().
            if(d.typeKey().state()!=C_03235.f_09415&&d.typeKey().state().isEmpty())key.put("state",d.typeKey().state().value());
            out.put("type_key",key);
        }
        if(d.flag()!=null)out.put("flag",d.flag().name());return encode(out);
    }
    public static Description parseDescription(String input){
        Map<String,Object> map=object(parse(input));C_03265 key=null;
        if(map.get("type_key")!=null){Map<String,Object> k=object(map.get("type_key"));String value=string(k.get("value"));
            C_03235 state=k.containsKey("state")?C_03235.m_17030(string(k.get("state"))):C_03235.f_09415;key=new C_03265(value,state);}
        return new Description(enumeration(Type.class,map.get("type")),key,enumeration(Flag.class,map.get("flag")));
    }
    public static String source(Source s){
        Map<String,Object> out=new LinkedHashMap<>();out.put("teams",s.teams().stream().map(Enum::name).toList());out.put("game_version",s.gameVersion());out.put("dimension",s.dimension());
        if(s.currentInternalServer()!=null)out.put("server",s.currentInternalServer());return encode(out);
    }
    public static Source parseSource(String input){
        Map<String,Object> map=object(parse(input));Set<Team> teams=null;
        if(map.get("teams")!=null){teams=new HashSet<>();for(Object item:(List<?>)map.get("teams"))teams.add(enumeration(Team.class,item));}
        return new Source(teams,integer(map.get("game_version")),integer(map.get("dimension")),map.get("server")==null?null:string(map.get("server")));
    }
    private static int integer(Object value){return value==null?0:((Number)value).intValue();}
    private static String string(Object value){return Objects.requireNonNull(value,"JSON string").toString();}
    private static <E extends Enum<E>> E enumeration(Class<E> type,Object value){if(value==null)return null;try{return Enum.valueOf(type,string(value));}catch(IllegalArgumentException ex){return null;}}
    @SuppressWarnings("unchecked") private static Map<String,Object> object(Object value){return (Map<String,Object>)Objects.requireNonNull(value,"JSON object");}
    public static String encode(Object value){StringBuilder out=new StringBuilder();write(out,value);return out.toString();}
    private static void write(StringBuilder out,Object value){
        if(value==null){out.append("null");return;}if(value instanceof String s){quote(out,s);return;}
        if(value instanceof Number||value instanceof Boolean){out.append(value);return;}
        if(value instanceof Map<?,?> map){out.append('{');boolean comma=false;for(var e:map.entrySet()){if(comma)out.append(',');comma=true;quote(out,e.getKey().toString());out.append(':');write(out,e.getValue());}out.append('}');return;}
        if(value instanceof Iterable<?> list){out.append('[');boolean comma=false;for(Object e:list){if(comma)out.append(',');comma=true;write(out,e);}out.append(']');return;}
        throw new IllegalArgumentException("Unsupported JSON value "+value.getClass().getName());
    }
    private static void quote(StringBuilder out,String value){out.append('"');for(int i=0;i<value.length();i++){char c=value.charAt(i);switch(c){
        case '"'->out.append("\\\"");case '\\'->out.append("\\\\");case '\b'->out.append("\\b");case '\f'->out.append("\\f");case '\n'->out.append("\\n");case '\r'->out.append("\\r");case '\t'->out.append("\\t");
        default->{if(c<32||c=='<'||c=='>'||c=='&'||c=='='||c=='\''||c=='\u2028'||c=='\u2029')out.append(String.format(Locale.ROOT,"\\u%04x",(int)c));else out.append(c);}
    }}out.append('"');}
    public static Object parse(String input){Parser p=new Parser(input);Object value=p.value();p.white();if(p.at!=input.length())throw new IllegalArgumentException("Trailing JSON at "+p.at);return value;}
    private static final class Parser {
        final String text;int at;Parser(String text){this.text=Objects.requireNonNull(text);}
        void white(){while(at<text.length()&&Character.isWhitespace(text.charAt(at)))at++;}
        char next(){if(at>=text.length())throw new IllegalArgumentException("Unexpected JSON end");return text.charAt(at++);}
        void expect(char c){white();if(next()!=c)throw new IllegalArgumentException("Expected "+c+" at "+at);}
        Object value(){white();if(at>=text.length())throw new IllegalArgumentException("Empty JSON");char c=text.charAt(at);
            if(c=='"')return string();if(c=='{'){at++;Map<String,Object> out=new LinkedHashMap<>();white();if(text.charAt(at)=='}'){at++;return out;}while(true){white();String key=string();expect(':');out.put(key,value());white();char end=next();if(end=='}')return out;if(end!=',')throw new IllegalArgumentException("Object separator");}}
            if(c=='['){at++;List<Object> out=new ArrayList<>();white();if(text.charAt(at)==']'){at++;return out;}while(true){out.add(value());white();char end=next();if(end==']')return out;if(end!=',')throw new IllegalArgumentException("Array separator");}}
            if(text.startsWith("null",at)){at+=4;return null;}if(text.startsWith("true",at)){at+=4;return true;}if(text.startsWith("false",at)){at+=5;return false;}
            int start=at;while(at<text.length()&&"-+0123456789.eE".indexOf(text.charAt(at))>=0)at++;if(start==at)throw new IllegalArgumentException("JSON token at "+at);return Double.valueOf(text.substring(start,at));
        }
        String string(){if(next()!='"')throw new IllegalArgumentException("JSON string");StringBuilder out=new StringBuilder();while(true){char c=next();if(c=='"')return out.toString();if(c=='\\'){char escape=next();c=switch(escape){case '"','\\','/'->escape;case 'b'->'\b';case 'f'->'\f';case 'n'->'\n';case 'r'->'\r';case 't'->'\t';case 'u'->{int n=Integer.parseInt(text.substring(at,at+4),16);at+=4;yield (char)n;}default->throw new IllegalArgumentException("JSON escape");};}out.append(c);}}
    }
}
