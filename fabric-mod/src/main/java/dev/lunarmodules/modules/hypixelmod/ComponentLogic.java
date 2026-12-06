package dev.lunarmodules.modules.hypixelmod;

import java.util.List;
import java.util.Objects;

/** C_00148 tree traversal. Adventure matching/transformation remains its own engine. */
public final class ComponentLogic implements HypixelMod.Components {
    public interface Access {
        boolean isText(Object node);
        boolean isTranslatable(Object node);
        String text(Object node);
        Integer color(Object node);
        List<?> children(Object node);
        /** Native C_00652.m_01896().m_02100(asBridge(node)), including children. */
        String translatedText(Object node);
        boolean regexMatches(Object node,String regex,int rgb);
        Object replaceRegex(Object node,String regex,String replacement);
        Object replaceLiteral(Object node,String text,String replacement);
        Object levelLine(String prefix,int prefixArgb,String level,int numberArgb);
    }
    private final Access access;
    public ComponentLogic(Access access){this.access=Objects.requireNonNull(access);}
    @Override public String content(Object node){
        if(node==null)return "";
        if(access.isTranslatable(node))return access.translatedText(node).replaceAll("(?i)\u00a7[0-9A-FK-OR]","");
        StringBuilder out=new StringBuilder();
        if(access.isText(node))out.append(access.text(node));
        for(Object child:access.children(node))out.append(content(child));
        return out.toString();
    }
    @Override public Integer rootColor(Object node){return access.color(node);}
    public Object firstText(Object node){
        if(access.isText(node)&&!access.text(node).isEmpty())return node;
        for(Object child:access.children(node)){Object found=firstText(child);if(found!=null)return found;}
        return null;
    }
    @Override public boolean containsColoredText(Object node,int rgb,String... values){
        if(access.isText(node)&&!access.text(node).isEmpty()&&Objects.equals(access.color(node),rgb))
            for(String value:values)if(access.text(node).contains(value))return true;
        for(Object child:access.children(node))if(containsColoredText(child,rgb,values))return true;
        return false;
    }
    @Override public boolean startsWith(Object node,String value,Integer rgb){Object first=firstText(node);return first!=null&&(rgb==null||Objects.equals(access.color(first),rgb))&&access.text(first).startsWith(value);}
    @Override public boolean regexMatches(Object node,String regex,int rgb){return access.regexMatches(node,regex,rgb);}
    @Override public Object replaceRegex(Object node,String regex,String replacement){return access.replaceRegex(node,regex,replacement);}
    @Override public Object replaceLiteral(Object node,String text,String replacement){return access.replaceLiteral(node,text,replacement);}
    @Override public Object levelLine(String prefix,int prefixArgb,String level,int numberArgb){return access.levelLine(prefix,prefixArgb,level,numberArgb);}
}
