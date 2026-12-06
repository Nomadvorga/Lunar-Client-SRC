package dev.lunarmodules.modules.nickhider;

import java.util.*;
import java.util.regex.*;

/** C_03139 and C_00619/20: UTF-16 indexed style redistribution and legacy serialization. */
public final class StyledText {
    public record Style(Integer color,boolean bold,boolean italic,boolean obfuscated,boolean strikethrough,boolean underlined) {
        public static final Style EMPTY=new Style(null,false,false,false,false,false);
        Style decorate(char c){return new Style(color,bold||c=='l',italic||c=='o',obfuscated||c=='k',strikethrough||c=='m',underlined||c=='n');}
    }
    public record Glyph(int index,Style style,int codePoint) {}
    private StringBuilder text=new StringBuilder();private List<Style> styles=new ArrayList<>();
    public StyledText(String plain,List<Style> styles){text.append(plain);this.styles.addAll(styles);check();}
    public static StyledText parse(String legacy){
        StyledText result=new StyledText("",List.of());boolean marker=false;Style style=Style.EMPTY;
        for(int cp:legacy.codePoints().toArray()){
            if(marker){marker=false;if(Character.isBmpCodePoint(cp)){char c=Character.toLowerCase((char)cp);int color="0123456789abcdef".indexOf(c);if(color>=0)style=new Style(color,false,false,false,false,false);else if("klmno".indexOf(c)>=0)style=style.decorate(c);else if(c=='r')style=Style.EMPTY;}}
            else if(cp==167)marker=true;
            else {result.text.appendCodePoint(cp);result.styles.add(style);if(!Character.isBmpCodePoint(cp))result.styles.add(style);}
        }return result;
    }
    public String plain(){return text.toString();}
    public List<Style> styles(){return List.copyOf(styles);}
    public void replace(Pattern pattern,String replacement){
        Matcher matcher=pattern.matcher(text);if(!matcher.find())return;
        int length=replacement.length(),from=0;List<Style> nextStyles=new ArrayList<>();StringBuilder next=new StringBuilder();
        do{int start=matcher.start(),end=matcher.end();for(int i=from;i<start;i++){nextStyles.add(styles.get(i));next.append(text.charAt(i));}
            int matched=end-start;float step=(float)matched/length;float position=start;
            for(int i=0;i<length;i++){next.append(replacement.charAt(i));int index=Math.min((int)position,end);nextStyles.add(styles.get(index));position+=step;}
            from=end;
        }while(matcher.find());
        for(int i=from;i<styles.size();i++){nextStyles.add(styles.get(i));next.append(text.charAt(i));}
        if(nextStyles.size()!=next.length())throw new IllegalStateException("Internal inconsistency while processing "+pattern);
        styles=nextStyles;text=next;
    }
    private void check(){if(styles.size()!=text.length())throw new IllegalStateException("UTF-16 style count mismatch");}
    public List<Glyph> glyphs(){check();List<Glyph> result=new ArrayList<>();for(int i=0;i<text.length();i++){char c=text.charAt(i);int cp=c;if(Character.isHighSurrogate(c)&&i+1<text.length()){i++;cp=Character.toCodePoint(c,text.charAt(i));}result.add(new Glyph(i,styles.get(i),cp));}return List.copyOf(result);}
    public String legacy(){StringBuilder out=new StringBuilder();Style previous=Style.EMPTY;for(Glyph glyph:glyphs()){Style s=glyph.style;if(!s.equals(previous)){out.append('\u00a7').append(s.color==null?'r':"0123456789abcdef".charAt(s.color));if(s.bold)out.append("\u00a7l");if(s.italic)out.append("\u00a7o");if(s.obfuscated)out.append("\u00a7k");if(s.strikethrough)out.append("\u00a7m");if(s.underlined)out.append("\u00a7n");previous=s;}out.appendCodePoint(glyph.codePoint);}return out.toString();}
}
