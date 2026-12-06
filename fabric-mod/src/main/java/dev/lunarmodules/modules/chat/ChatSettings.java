package dev.lunarmodules.modules.chat;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.*;

/** Exact option keys/defaults from Chat.<init>; numeric load follows C_02697. */
public final class ChatSettings {
    public enum Profanity { CUSTOM, OFF, NORMAL, HIGH }
    public enum Color {
        OFF(null), DARK_BLUE(0x0000AA), DARK_GREEN(0x00AA00), DARK_AQUA(0x00AAAA),
        DARK_RED(0xAA0000), DARK_PURPLE(0xAA00AA), GOLD(0xFFAA00), GRAY(0xAAAAAA),
        DARK_GRAY(0x555555), BLUE(0x5555FF), GREEN(0x55FF55), AQUA(0x55FFFF),
        RED(0xFF5555), LIGHT_PURPLE(0xFF55FF), YELLOW(0xFFFF55), WHITE(0xFFFFFF);
        public final Integer rgb; Color(Integer rgb) { this.rgb=rgb; }
    }
    public boolean unlimitedChat=true, stackMessages=false, chatHeight=false, stackMessagesTimeBased=true;
    public int timeBasedStackMessagesTimeframe=10;
    public boolean chatStackIgnoreBlank=false, chatStackIgnoreBreak=false;
    public float chatBackgroundOpacity=1.0F;
    public boolean chatShadow=true, disableChat=false, noCloseMyChat=true;
    public Color chatNameColor=Color.OFF;
    public boolean chatNameBold=false, chatNameItalic=false, chatNameUnderline=false;
    public boolean chatNameStrikethrough=false, chatNameObfuscated=false;
    public Profanity profanity=Profanity.OFF;
    public boolean stopProfaneMessages=false;
    public float inputFieldOpacity=5.0F;
    public boolean chatPingSound=true, chatPingExactMatch=false, smoothChat=true;
    public int smoothChatSpeed=3;
    public boolean chatTimestamps=false;
    public Color timestampColor=Color.GRAY;
    public boolean showBrackets=true;
    public Color bracketsColor=Color.GRAY;
    public boolean twelveHourClock=true, showAmPm=false, showSeconds=false, timestampItalics=true, timestampBold=false;
    public boolean copyChat=false, copyChatRightClick=true;
    public record Binding(String value, boolean alt, boolean shift, boolean control) {
        public Binding { Objects.requireNonNull(value); }
    }
    public Binding copyChatBind=new Binding("KEY_LCONTROL",false,false,false);
    public Binding copyChatDebugBind=new Binding("KEY_NONE",false,false,false);
    public boolean hoverImagePreview=false, fullscreenImage=true;
    public String customWhitelistedDomains="";
    public double minImageSize=0.0, maxImageSize=30.0;
    public boolean longChatSingleplayer=false, modernChatLengthHypixel=false;
    public String chatVisibilityKeybind="KEY_NONE";
    public record Range(double min,double max,int roundingFactor) {}
    public static final Map<String,Range> RANGES=Map.of(
        "timeBasedStackMessagesTimeframe",new Range(1,60,0),
        "chatBackgroundOpacity",new Range(0,1,0),"inputFieldOpacity",new Range(0,10,0),
        "smoothChatSpeed",new Range(1,10,2),"minImageSize",new Range(0,100,1),"maxImageSize",new Range(0,100,1));
    /** Exact subset of assets/conversion/V0toV1/options.json, not suffix guessing. */
    private static final Map<String,String> LEGACY=Map.ofEntries(
        Map.entry("chatBackgroundOpacity","chat_bg_opacity_nr"),Map.entry("chatHeight","chatHeight_bl"),
        Map.entry("chatPingSound","chat_ping_sound_bl"),Map.entry("chatShadow","chat_shadow_bl"),
        Map.entry("chatTimestamps","chatTimestamps_bl"),Map.entry("disableChat","disable_chat_bl"),
        Map.entry("inputFieldOpacity","input_field_opacity_nr"),Map.entry("noCloseMyChat","no_close_my_chat_bl"),
        Map.entry("showAmPm","showAmPm_bl"),Map.entry("showBrackets","showBrackets_bl"),Map.entry("showSeconds","showSeconds_bl"),
        Map.entry("smoothChat","smooth_chat_bl"),Map.entry("smoothChatSpeed","smooth_chat_speed_nr"),
        Map.entry("stackMessages","stackMessages_bl"),Map.entry("stopProfaneMessages","stop_profane_messages_bl"),
        Map.entry("timestampBold","timestampBold_bl"),Map.entry("timestampItalics","timestampItalics_bl"),
        Map.entry("twelveHourClock","twelveHourClock_bl"),Map.entry("unlimitedChat","unlimited_chat_bl"));
    public static Map<String,Object> migrateOptions(Map<String,Object> input,int version){
        Map<String,Object> out=new LinkedHashMap<>(input);
        if(version==0)LEGACY.forEach((key,old)->{if(out.get(old)!=null)out.put(key,out.remove(old));});
        if(version<=23){
            RANGES.keySet().forEach(key->{if(out.get(key) instanceof String value)try{out.put(key,Double.parseDouble(value));}catch(NumberFormatException ignored){}});
            String key="copyChatBind";Map<String,Object> binding=new LinkedHashMap<>();
            // Source m_12912 nests legacy flat bind fields under the option key.
            Map<String,Object> source=out.get(key) instanceof Map<?,?> m?copy(m):out;
            for(String suffix:List.of("","Shift","Alt","Control")){
                String old=key+suffix;if(source.get(old)!=null)binding.put(suffix.isEmpty()?"value":suffix.toLowerCase(Locale.ROOT),source.remove(old));
            }
            if(!binding.isEmpty()){source.put(key,binding);if(source!=out)out.put(key,source);}
            if(out.get("chatVisibilityKeybind") instanceof String text){String value=text.toUpperCase();
                out.put("chatVisibilityKeybind",value.startsWith("KEY_")?value:"KEY_"+value);}
        }
        return out;
    }
    private static Map<String,Object> copy(Map<?,?> value){Map<String,Object> out=new LinkedHashMap<>();value.forEach((k,v)->out.put((String)k,v));return out;}
    /** C_02697.m_12506/m_12509 converts the slider double, then clamps and rounds.
     * Loading a saved value is a different path: its range codec rejects it first. */
    public void setNumber(String key,double number){
        Range range=RANGES.get(key);if(range==null)throw new IllegalArgumentException("Not a numeric Chat option: "+key);
        try{
            Field field=ChatSettings.class.getField(key);
            double value=field.getType()==int.class?(int)Math.round(number):field.getType()==float.class?(float)number:number;
            if(Double.compare(value,range.min())<0)value=range.min();
            if(Double.compare(value,range.max())>0)value=range.max();
            if(field.getType()==int.class)field.setInt(this,(int)value);
            else if(field.getType()==float.class){float f=(float)value;if(range.roundingFactor()!=0)f=(float)Math.round(f*range.roundingFactor())/range.roundingFactor();field.setFloat(this,f);}
            else{if(range.roundingFactor()!=0)value=(double)Math.round(value*range.roundingFactor())/range.roundingFactor();field.setDouble(this,value);}
        }catch(ReflectiveOperationException failure){throw new AssertionError(failure);}
    }
    public Map<String,Object> saveOptions() {
        ChatSettings defaults=new ChatSettings();Map<String,Object> out=new LinkedHashMap<>();
        for(Field f:fields())try{
            Object value=f.get(this);if(!Objects.equals(value,f.get(defaults)))out.put(f.getName(),encode(value));
        }catch(IllegalAccessException ex){throw new AssertionError(ex);}return out;
    }
    private static Object encode(Object value) {
        if(value instanceof Enum<?> e)return e.name();
        if(value instanceof Binding b){Map<String,Object> m=new LinkedHashMap<>();m.put("value",b.value());
            if(b.alt())m.put("alt",true);if(b.shift())m.put("shift",true);if(b.control())m.put("control",true);return m;}
        return value;
    }
    /** Call Chat.optionsChanged() after direct UI mutation to run source callbacks. */
    public void loadOptions(Map<String,Object> options) {
        loadOptions(options,(key,failure)->{});
    }
    public void loadOptions(Map<String,Object> options,java.util.function.BiConsumer<String,Exception> errors) {
        ChatSettings defaults=new ChatSettings();
        for(Field f:fields())try{
            Object value=options.get(f.getName());if(value==null)value=f.get(defaults);
            if(f.getType()==Color.class && value instanceof String s)value=Color.valueOf(s);
            if(f.getType()==Profanity.class && value instanceof String s)value=Profanity.valueOf(s);
            if(f.getType()==Binding.class && value instanceof Map<?,?> m)value=new Binding((String)m.get("value"),
                Boolean.TRUE.equals(m.get("alt")),Boolean.TRUE.equals(m.get("shift")),Boolean.TRUE.equals(m.get("control")));
            if(value instanceof Number n){
                Range r=RANGES.get(f.getName());double d=f.getType()==int.class?n.intValue():f.getType()==float.class?n.floatValue():n.doubleValue();
                // Range codecs reject invalid saved values before the clamping setter is called.
                if(r!=null&&(Double.compare(d,r.min())<0||Double.compare(d,r.max())>0))throw new IllegalArgumentException("Outside range: "+d);
                if(f.getType()==int.class)value=(int)d;
                else if(f.getType()==float.class){float v=(float)d;if(r!=null&&r.roundingFactor()!=0)v=(float)Math.round(v*r.roundingFactor())/r.roundingFactor();value=v;}
                else if(f.getType()==double.class){if(r!=null&&r.roundingFactor()!=0)d=(double)Math.round(d*r.roundingFactor())/r.roundingFactor();value=d;}
            }
            f.set(this,value);
        }catch(ReflectiveOperationException|IllegalArgumentException|ClassCastException|NullPointerException ex){errors.accept(f.getName(),ex);}
    }
    private static List<Field> fields(){return Arrays.stream(ChatSettings.class.getFields())
        .filter(f->!Modifier.isStatic(f.getModifiers())&&!f.getName().equals("copyChatDebugBind")).toList();}
}
