package dev.lunarmodules.modules.chat;

import java.util.*;
import java.util.function.Function;
import java.util.regex.*;

/** Immutable portable chat tree preserving supplied payload/style fields. Unset decorations differ from false.
 * Native-only component payloads can be preserved in attributes; they are not flattened. */
public record ChatComponent(Kind kind,String value,Style style,List<ChatComponent> children,
                            List<Object> arguments,Map<String,String> attributes) {
    public enum Kind { TEXT, TRANSLATABLE, KEYBIND, SCORE, SELECTOR, NBT, OBJECT }
    public enum Decoration { OBFUSCATED,BOLD,STRIKETHROUGH,UNDERLINED,ITALIC }
    public record Style(Integer rgb,Map<Decoration,Boolean> decorations,String font,
                        String clickAction,String clickValue,String insertion,
                        ChatComponent hoverText,Map<String,String> nativeAttributes) {
        public Style { decorations=Map.copyOf(decorations);nativeAttributes=Map.copyOf(nativeAttributes); }
        public static Style empty(){return new Style(null,Map.of(),null,null,null,null,null,Map.of());}
        public Style color(Integer color){return new Style(color,decorations,font,clickAction,clickValue,insertion,hoverText,nativeAttributes);}
        public Style decorate(Decoration d){Map<Decoration,Boolean> m=new EnumMap<>(Decoration.class);m.putAll(decorations);m.put(d,true);
            return new Style(rgb,m,font,clickAction,clickValue,insertion,hoverText,nativeAttributes);}
        public Style hover(ChatComponent c){return new Style(rgb,decorations,font,clickAction,clickValue,insertion,c,nativeAttributes);}
    }
    public ChatComponent {
        Objects.requireNonNull(kind);Objects.requireNonNull(value);Objects.requireNonNull(style);
        // Adventure AbstractComponent filters Component.empty(), including generated zero-width matches.
        children=children.stream().filter(c->!c.isEmpty()).toList();arguments=List.copyOf(arguments);attributes=Map.copyOf(attributes);
    }
    private boolean isEmpty(){return kind==Kind.TEXT&&value.isEmpty()&&style.equals(Style.empty())&&children.isEmpty()&&arguments.isEmpty()&&attributes.isEmpty();}
    public static ChatComponent text(String s){return new ChatComponent(Kind.TEXT,s,Style.empty(),List.of(),List.of(),Map.of());}
    public ChatComponent style(Style s){return new ChatComponent(kind,value,s,children,arguments,attributes);}
    public ChatComponent children(List<ChatComponent> c){return new ChatComponent(kind,value,style,c,arguments,attributes);}
    public ChatComponent append(ChatComponent c){List<ChatComponent> list=new ArrayList<>(children);list.add(c);return children(list);}
    /** PlainTextComponentSerializer's BASIC flattener. This differs from C_00148 textContent:
     * translations contribute fallback/key, selectors and keybinds their literal payload,
     * scores the optional legacy value, and NBT only its children. */
    public String plainText(){StringBuilder out=new StringBuilder();plainText(out,0);return out.toString();}
    private void plainText(StringBuilder out,int depth){
        if(depth>512)throw new IllegalStateException("Exceeded maximum depth of 512 while attempting to flatten components!");
        out.append(switch(kind){
            case TEXT,KEYBIND,SELECTOR -> value;
            case TRANSLATABLE -> attributes.getOrDefault("fallback",value);
            case SCORE -> attributes.getOrDefault("scoreValue","");
            case NBT -> "";
            case OBJECT -> switch(attributes.getOrDefault("type","")){
                case "sprite" -> "["+minimalKey(value)+(attributes.getOrDefault("atlas","minecraft:blocks").equals("minecraft:blocks")?"":"@"+minimalKey(attributes.get("atlas")))+"]";
                case "player-head" -> "["+attributes.getOrDefault("name","unknown player")+" head]";
                default -> "";
            };
        });
        for(ChatComponent child:children)child.plainText(out,depth+1);
    }
    private static String minimalKey(String key){return key.startsWith("minecraft:")?key.substring(10):key;}
    public String textContent(Function<ChatComponent,String> nativeTranslation) {
        if(kind==Kind.TRANSLATABLE)return Objects.requireNonNull(nativeTranslation,"native translation service required").apply(this);
        StringBuilder out=new StringBuilder(kind==Kind.TEXT?value:"");
        for(ChatComponent c:children)out.append(c.textContent(nativeTranslation));return out.toString();
    }
    /** Source matcher is per TextComponent, including children, not flattened across runs or arguments. */
    public boolean contains(Pattern pattern){
        if(kind==Kind.TEXT&&pattern.matcher(value).find())return true;
        for(ChatComponent c:children)if(c.contains(pattern))return true;return false;
    }
    public boolean containsLiteral(String literal){return literal!=null&&!literal.isEmpty()&&contains(Pattern.compile(literal,Pattern.LITERAL));}
    /** AdventureMixins.renderSelfText + renderer's child/hover orchestration, restricted to
     * the two transformations actually used by Chat: replace text and star textFunctor. */
    public ChatComponent transform(Pattern pattern,Function<ChatComponent,ChatComponent> replacement) {
        List<ChatComponent> generated=new ArrayList<>();
        ChatComponent base=this;boolean changedSelf=false,keepReplacementHover=false;
        if(kind==Kind.TEXT){
            Matcher m=pattern.matcher(value);int end=0;boolean first=true;
            while(m.find()){
                if(m.start()==0&&m.end()==value.length()){
                    base=replacement.apply(text(m.group()).style(style));
                    keepReplacementHover=base.style.hoverText!=null;
                    generated.addAll(base.children);base=base.children(List.of());changedSelf=true;
                }else{
                    if(first){base=new ChatComponent(kind,value.substring(0,m.start()),style,List.of(),arguments,attributes);changedSelf=true;}
                    else if(end<m.start())generated.add(text(value.substring(end,m.start())));
                    generated.add(replacement.apply(text(m.group())));
                }
                first=false;end=m.end();
            }
            if(end<value.length()&&end>0)generated.add(text(value.substring(end)));
        }else if(kind==Kind.TRANSLATABLE){
            List<Object> args=new ArrayList<>();boolean modified=false;
            // Native translation arguments are traversed, rather than replacing the translation key.
            for(Object arg:arguments){
                if(arg instanceof ChatComponent c){args.add(c.transform(pattern,replacement));modified=true;}
                else if(!modified)args.add(arg);
                // Source renderer drops scalar arguments after first rebuilt component argument.
            }
            // renderSelfTranslatable reports replaced=true even if no argument text matched.
            base=new ChatComponent(kind,value,style,List.of(),modified?args:arguments,attributes);
            changedSelf=true;keepReplacementHover=style.hoverText!=null;
        }
        ChatComponent hover=style.hoverText;
        if(changedSelf&&keepReplacementHover)hover=null;
        if(changedSelf&&!keepReplacementHover)base=base.style(base.style.hover(null));
        if(hover!=null)base=base.style(base.style.hover(hover.transform(pattern,replacement)));
        if(!generated.isEmpty())base=base.children(generated);
        List<ChatComponent> all=new ArrayList<>(base.children);
        // base.children still contains original children if no self replacement; avoid duplication.
        if(!changedSelf)all.clear();
        for(ChatComponent child:children)all.add(child.transform(pattern,replacement));
        ChatComponent result=base.children(all);return equals(result)?this:result;
    }
}
