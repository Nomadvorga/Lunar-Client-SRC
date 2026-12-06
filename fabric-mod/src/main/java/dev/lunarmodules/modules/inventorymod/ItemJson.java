package dev.lunarmodules.modules.inventorymod;

import java.util.*;

/** Module-owned JSON tree reader for item petInfo; accepts Gson's common
 * lenient spelling. No native class, profile or network access is performed. */
final class ItemJson {
    private final String text;private int at;
    private ItemJson(String text){this.text=Objects.requireNonNull(text);if(text.startsWith("\ufeff"))at=1;}
    static Object parse(String text){ItemJson parser=new ItemJson(text);parser.space();if(parser.end())return null;Object result=parser.value();parser.space();if(!parser.end())throw new IllegalArgumentException("trailing JSON");return result;}
    private boolean end(){return at==text.length();}
    private void space(){while(!end()){char c=text.charAt(at);if(Character.isWhitespace(c)){at++;continue;}if(c=='#'){line();continue;}if(c=='/'&&at+1<text.length()){char next=text.charAt(at+1);if(next=='/'){at+=2;line();continue;}if(next=='*'){int close=text.indexOf("*/",at+2);if(close<0)throw new IllegalArgumentException();at=close+2;continue;}}return;}}
    private void line(){while(!end()&&text.charAt(at)!='\r'&&text.charAt(at)!='\n')at++;}
    private boolean take(char c){if(!end()&&text.charAt(at)==c){at++;return true;}return false;}
    private void need(char c){if(!take(c))throw new IllegalArgumentException("expected "+c);}
    private Object value(){
        space();if(end())throw new IllegalArgumentException();char c=text.charAt(at);if(c=='"'||c=='\'')return string();
        if(take('{')){Map<String,Object> result=new LinkedHashMap<>();space();if(take('}'))return result;while(true){space();if(end())throw new IllegalArgumentException();c=text.charAt(at);String key=c=='"'||c=='\''?string():literal();if(key.isEmpty())throw new IllegalArgumentException();space();if(!take(':')){need('=');take('>');}result.put(key,value());space();if(take('}'))return result;if(!take(','))need(';');}}
        if(take('[')){List<Object> result=new ArrayList<>();space();if(take(']'))return result;while(true){space();if(end())throw new IllegalArgumentException();c=text.charAt(at);if(c==','||c==';'||c==']')result.add(null);else result.add(value());space();if(take(']'))return result;if(!take(','))need(';');}}
        String literal=literal();if(literal.isEmpty())throw new IllegalArgumentException();if(literal.equalsIgnoreCase("null"))return null;if(literal.equalsIgnoreCase("true"))return true;if(literal.equalsIgnoreCase("false"))return false;return literal;
    }
    private String literal(){int start=at;while(!end()){char c=text.charAt(at);if(Character.isWhitespace(c)||"{}[]:,;=/\\#".indexOf(c)>=0)break;at++;}return text.substring(start,at);}
    private String string(){char quote=text.charAt(at++);StringBuilder out=new StringBuilder();while(!end()){char c=text.charAt(at++);if(c==quote)return out.toString();if(c!='\\'){out.append(c);continue;}if(end())throw new IllegalArgumentException();switch(c=text.charAt(at++)){
        case '"','\'','\\','/' -> out.append(c);case 'b' -> out.append('\b');case 'f' -> out.append('\f');case 'n' -> out.append('\n');case 'r' -> out.append('\r');case 't' -> out.append('\t');case '\n' -> out.append('\n');
        case 'u' -> {if(at+4>text.length())throw new IllegalArgumentException();out.append((char)Integer.parseInt(text.substring(at,at+4),16));at+=4;}
        default -> throw new IllegalArgumentException();
    }}throw new IllegalArgumentException("unterminated string");}
}
