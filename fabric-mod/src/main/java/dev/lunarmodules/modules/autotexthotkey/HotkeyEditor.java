package dev.lunarmodules.modules.autotexthotkey;

import java.util.Objects;
import java.util.function.Function;
import static dev.lunarmodules.modules.autotexthotkey.AutoTextHotkey.*;

/** C_02117 option widget policy and exact child rectangles. Shared Lunar text field,
 * button/icon widgets and fonts remain native primitives, not invented substitutes. */
public final class HotkeyEditor {
    public static final String REMOVE_ICON="lunar:icons/assets/deny-16x16.png";
    public static final String LOCK_ICON="lunar:icons/cosmetics/padlock-16x16.png";
    public record Rect(float x,float y,float width,float height) {}
    public record Layout(float height,float labelX,float labelY,int labelColor,Rect binding,
                         int bindingColor,Rect remove,Rect lock,Rect text) {}
    public interface Canvas {
        void label(String text,float x,float y,int color);
        void binding(Rect rectangle,String label,int color,boolean active);
        void icon(Rect rectangle,String resource,int normalColor,int hoverColor);
        void lockTooltip(String translationKey,Rect rectangle);
        void textField(Rect rectangle,String value,boolean editing,boolean enabled);
    }
    private final AutoTextHotkey owner;
    private final Entry entry;
    private final Function<String,String> keyName;
    private boolean capturing;
    private boolean bindingActive;
    private String pendingModifier;
    private String label;
    public HotkeyEditor(AutoTextHotkey owner,Entry entry,Function<String,String> keyName) {
        this.owner=Objects.requireNonNull(owner);this.entry=Objects.requireNonNull(entry);
        this.keyName=Objects.requireNonNull(keyName);label=priorityLabel();
    }
    public boolean capturing(){return capturing;}
    public boolean bindingActive(){return bindingActive;}
    public boolean isEditing(){return capturing||entry.editing;}
    public String label(){return label;}
    private String priorityLabel(){Binding b=entry.binding;
        return(b.control()?"CTRL + ":b.alt()?"ALT + ":b.shift()?"SHIFT + ":"")+keyName.apply(b.value());}
    public void bindingClick(int button) {
        // Original passes entry text here, rather than ID. Preserve this unusual argument.
        owner.selectEditor(entry.text);
        if(button==1&&!capturing){entry.binding=Binding.none();label=keyName.apply("KEY_NONE");}
        else if(button==0){capturing=!capturing;bindingActive=capturing;label=capturing?"?":priorityLabel();}
    }
    public boolean extraMouse(int button){
        if(capturing&&(button==2||button==3||button==4||button==5)){
            capturing=false;bindingActive=false;entry.binding=new Binding("KEY_MOUSE"+(button+1),false,false,false);
            label=keyName.apply(entry.binding.value());return true;
        }return false;
    }
    public void beginText(){owner.selectEditor(entry.id());entry.editing=true;}
    public void outsideText(){entry.editing=false;}
    public void clearBinding(){entry.binding=Binding.none();capturing=false;bindingActive=false;pendingModifier=null;label=keyName.apply("KEY_NONE");}
    /** m_09983 uses shift, then control, then alt priority, even when multiple are held. */
    private static boolean selected(String key,Keys keys){
        if(keys.leftShift())return key.equals("KEY_LSHIFT");
        if(keys.control())return key.equals("KEY_LCONTROL");
        if(keys.leftAlt())return key.equals("KEY_LMENU");return false;
    }
    public boolean key(String key,Keys keys){
        if(!capturing)return false;
        if(key.equals("KEY_ESCAPE"))clearBinding();
        else if(key.equals("KEY_LSHIFT")||key.equals("KEY_LCONTROL")||key.equals("KEY_LMENU"))pendingModifier=key;
        else{
            entry.binding=new Binding(key,selected("KEY_LMENU",keys),selected("KEY_LSHIFT",keys),selected("KEY_LCONTROL",keys));
            capturing=false;bindingActive=false;pendingModifier=null;Binding b=entry.binding;
            label=(b.control()?"CTRL + ":"")+(b.alt()?"ALT + ":"")+(b.shift()?"SHIFT + ":"")+keyName.apply(key);
        }return true;
    }
    public void update(Keys keys){
        if(pendingModifier!=null&&capturing&&!selected(pendingModifier,keys)){
            entry.binding=new Binding(pendingModifier,false,false,false);capturing=false;
            pendingModifier=null;label=keyName.apply(entry.binding.value());
        }
    }
    public Layout layout(float x,float y,float width,boolean hidden,boolean unique,ServerPolicy policy){
        boolean canRemove=entry.index()>MINIMUM||owner.entries().size()>MINIMUM;
        Rect remove=canRemove||!entry.text.equals("/Command")||!entry.binding.value().equals("KEY_NONE")
            ?new Rect(x+width-15.0F,y+2.0F,12.0F,12.0F):null;
        int gap=remove==null?5:0;
        boolean blocked=policy.blockChatMessages()&&!entry.text.startsWith("/")||policy.blockedPrefixes().stream()
            .anyMatch(p->entry.text.toLowerCase().startsWith(p.toLowerCase()));
        return new Layout(hidden?0.0F:14.0F,x,y+1.5F,-4079426,
            new Rect(x+width-90.0F,y+2.0F,70.0F,12.0F),!capturing&&!unique?-2538942:-4275267,
            remove,blocked?new Rect(x+width-gap,y+2.0F,12.0F,12.0F):null,
            new Rect(x+width-235.0F,y+2.0F,140.0F,12.0F));
    }
    public void render(Canvas canvas,Layout geometry,String optionName,boolean lockHovered){
        canvas.label(optionName,geometry.labelX(),geometry.labelY(),geometry.labelColor());
        canvas.binding(geometry.binding(),label,geometry.bindingColor(),bindingActive);
        if(geometry.remove()!=null)canvas.icon(geometry.remove(),REMOVE_ICON,-4644318,-2530718);
        if(geometry.lock()!=null){canvas.icon(geometry.lock(),LOCK_ICON,-7829368,-3355444);
            if(lockHovered)canvas.lockTooltip("hotkeyBtnLocked",geometry.lock());}
        canvas.textField(geometry.text(),entry.text,entry.editing,!capturing);
    }
}
