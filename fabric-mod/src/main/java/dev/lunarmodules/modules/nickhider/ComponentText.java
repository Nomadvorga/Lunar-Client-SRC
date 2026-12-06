package dev.lunarmodules.modules.nickhider;

import java.util.*;
import java.util.regex.*;

/** Portable DTO for the recovered replacePattern(String) specialization, not a replacement Adventure engine. */
public record ComponentText(Kind kind,String value,Style style,List<ComponentText> children,List<Object> arguments) {
    /** OTHER represents the renderer's ordinary BuildableComponent fallback. */
    public enum Kind { TEXT,TRANSLATABLE,OTHER }
    /** Native immutable attributes include color/decorations/font/insertion/click; hover is separately traversable. */
    public record Style(Map<String,Object> attributes,Hover hover) {
        public static final Style EMPTY=new Style(Map.of(),null);
        public Style {attributes=Map.copyOf(attributes);}
        public Style hover(Hover h){return new Style(attributes,h);}
    }
    /** SHOW_TEXT value, SHOW_ENTITY name, or null for non-component hover payloads. */
    public record Hover(String action,Object nativePayload,ComponentText text) {}
    public ComponentText {Objects.requireNonNull(kind);Objects.requireNonNull(value);Objects.requireNonNull(style);children=List.copyOf(children);arguments=List.copyOf(arguments);}
    public static ComponentText text(String s){return new ComponentText(Kind.TEXT,s,Style.EMPTY,List.of(),List.of());}
    public ComponentText children(List<ComponentText> c){return new ComponentText(kind,value,style,c,arguments);}
    public ComponentText style(Style s){return new ComponentText(kind,value,s,children,arguments);}
    public String plain(){StringBuilder s=new StringBuilder(kind==Kind.TEXT?value:"");for(Object a:arguments)if(a instanceof ComponentText c)s.append(c.plain());for(ComponentText c:children)s.append(c.plain());return s.toString();}
    /** ComponentTransformer -> AdventureMixins.renderSelfText/Translatable -> renderer. No cross-sibling matching. */
    public ComponentText replace(Pattern pattern,String replacement){
        ComponentText head=this;List<ComponentText> generated=new ArrayList<>();boolean replaced=false;
        boolean preserveOwnHover=false;
        if(kind==Kind.TEXT){
            Matcher m=pattern.matcher(value);int previous=0;boolean first=true;
            while(m.find()){
                if(m.start()==0){
                    if(m.end()==value.length()){head=new ComponentText(Kind.TEXT,replacement,style,List.of(),List.of());replaced=true;preserveOwnHover=style.hover!=null;}
                    else {head=new ComponentText(Kind.TEXT,"",style,List.of(),List.of());replaced=true;generated.add(text(replacement));}
                }else{
                    if(first){head=new ComponentText(Kind.TEXT,value.substring(0,m.start()),style,List.of(),List.of());replaced=true;}
                    else if(previous<m.start())generated.add(text(value.substring(previous,m.start())));
                    generated.add(text(replacement));
                }
                first=false;previous=m.end();
            }
            if(previous<value.length()&&previous>0)generated.add(text(value.substring(previous)));
            head=head.children(List.of());
            if(replaced&&!preserveOwnHover)head=head.style(head.style.hover(null));
        }else if(kind==Kind.TRANSLATABLE){
            // Original specialization transforms component arguments, leaving the translation key intact.
            List<Object> next=null;
            for(int i=0;i<arguments.size();i++){Object arg=arguments.get(i);if(arg instanceof ComponentText c){ComponentText transformed=c.replace(pattern,replacement);if(next==null){next=new ArrayList<>();next.addAll(arguments.subList(0,i));}next.add(transformed);}}
            if(next!=null)head=new ComponentText(kind,value,style,List.of(),next);else head=head.children(List.of());
            replaced=true;
            preserveOwnHover=head.style.hover!=null;
        }else {
            // applyTransformations(COMPONENT) returns the existing builder even when the
            // replaceText transformation has no entry for this component type. The
            // renderer suppresses original hover traversal if that builder has a hover.
            head=head.children(List.of());
            preserveOwnHover=head.style.hover!=null;
        }
        Hover hover=style.hover;
        if(!preserveOwnHover&&hover!=null&&hover.text!=null
                &&(hover.action.equals("SHOW_TEXT")||hover.action.equals("SHOW_ENTITY"))){
            ComponentText rendered=hover.text.replace(pattern,replacement);
            if(rendered!=hover.text)head=head.style(head.style.hover(new Hover(hover.action,hover.nativePayload,rendered)));
        }
        // The source renderer prepends generated text children and recursively visits original children.
        List<ComponentText> out=generated.isEmpty()?null:new ArrayList<>(generated);boolean untouched=true;
        for(int i=0;i<children.size();i++){
            ComponentText child=children.get(i),rendered=child.replace(pattern,replacement);
            if(rendered!=child){if(out==null)out=new ArrayList<>();if(untouched)out.addAll(children.subList(0,i));untouched=false;}
            if(out!=null&&!rendered.equals(text(""))){out.add(rendered);untouched=false;}
        }
        if(untouched){if(out==null)out=new ArrayList<>();out.addAll(children);}
        ComponentText result=head.children(out==null?List.of():out);
        return result.equals(this)?this:result;
    }
}
