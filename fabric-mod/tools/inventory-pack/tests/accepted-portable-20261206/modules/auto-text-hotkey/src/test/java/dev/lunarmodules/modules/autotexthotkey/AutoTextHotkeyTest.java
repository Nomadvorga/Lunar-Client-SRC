package dev.lunarmodules.modules.autotexthotkey;

import java.util.*;
import static dev.lunarmodules.modules.autotexthotkey.AutoTextHotkey.*;

/** Source-derived checks; every send is captured in a local list. */
public final class AutoTextHotkeyTest {
    private static int checks;
    private static void eq(Object expected,Object actual){checks++;if(!Objects.equals(expected,actual))throw new AssertionError("expected="+expected+", actual="+actual);}
    private static void yes(boolean value){eq(true,value);}
    private static final class Fixture implements BindingRegistry,Ui,Sender {
        long now=10_000;
        final Set<Entry> registered=Collections.newSetFromMap(new IdentityHashMap<>());
        final List<String> effects=new ArrayList<>();
        final AutoTextHotkey module=new AutoTextHotkey(()->now,this,this);
        public void register(Entry entry){yes(registered.add(entry));}
        public void unregister(Entry entry){yes(registered.remove(entry));}
        public void refresh(List<Entry> entries,boolean scroll,String removed){effects.add("refresh:"+scroll+":"+removed);}
        public void resetMinimumRow(String id){effects.add("reset:"+id);}
        public void blockedPopup(String key){effects.add("blocked:"+key);}
        public void optionError(String id,Exception failure){effects.add("option-error:"+id);}
        public void command(String text){effects.add("command:"+text);}
        public void chat(String text){effects.add("chat:"+text);}
        void clear(){effects.clear();}
    }
    private static final Game PLAY=new Game(true,false,false,false);
    private static final ServerPolicy FREE=ServerPolicy.unrestricted();
    public static void main(String[] args){defaultsAndLifecycle();activation();bindingDispatch();persistence();editor();System.out.println("AutoTextHotkeyTest PASS checks="+checks+"; captured senders only; network=0");}
    private static void defaultsAndLifecycle(){
        Fixture f=new Fixture();AutoTextHotkey m=f.module;
        eq(false,m.enabled);yes(m.notifyOnBlockedInput);eq(3,m.entries().size());eq(3,f.registered.size());eq(false,m.rewindSupported());eq(Map.of(),m.save());
        for(int i=0;i<3;i++){Entry e=m.entries().get(i);eq(i+1,e.index());eq((i+1)+"hotkey",e.id());eq("/Command",e.text);eq(Binding.none(),e.binding);}
        for(int i=3;i<50;i++)yes(m.add());eq(false,m.add());eq(50,m.entries().size());eq(50,f.registered.size());
        Entry first=m.entries().get(0);first.text="a";first.binding=new Binding("KEY_A",true,true,true);
        m.remove("2HOTKEY");eq(49,m.entries().size());eq(49,f.registered.size());eq("a",m.entries().get(0).text);eq(first.binding,m.entries().get(0).binding);
        m.notifyOnBlockedInput=false;m.resetBindings();eq(3,m.entries().size());eq(false,m.notifyOnBlockedInput);
        m.entries().get(0).text="changed";f.clear();m.remove("1hotkey");eq("/Command",m.entries().get(0).text);eq(Binding.none(),m.entries().get(0).binding);
        eq(List.of("reset:1hotkey","refresh:true:1hotkey"),f.effects);
        eq(0,scrollRestoreIndex(8,null));eq(27,scrollRestoreIndex(40,null));eq(5,scrollRestoreIndex(40,12));eq(0,scrollRestoreIndex(40,-1));
        m.close();eq(0,f.registered.size());
    }
    private static void activation(){
        Fixture f=new Fixture();AutoTextHotkey m=f.module;Entry e=m.entries().get(0);e.text="/HeLLo X";
        eq(Activation.GATED,m.activate(e,PLAY,FREE,f));m.enabled=true;
        for(Game game:List.of(new Game(false,false,false,false),new Game(true,true,false,false),new Game(true,false,true,false)))eq(Activation.GATED,m.activate(e,game,FREE,f));
        m.tick(new Game(true,false,true,false));eq(10_000L,m.lastBlocking());f.now+=99;eq(Activation.GATED,m.activate(e,PLAY,FREE,f));
        f.now++;f.clear();eq(Activation.COMMAND,m.activate(e,PLAY,FREE,f));eq(List.of("command:/HeLLo X"),f.effects);
        f.now++;eq(Activation.COMMAND,m.activate(e,PLAY,FREE,f));f.now++;eq(Activation.COMMAND,m.activate(e,PLAY,FREE,f));
        f.now++;eq(Activation.RATE_LIMITED,m.activate(e,PLAY,FREE,f));f.now+=999;eq(Activation.COMMAND,m.activate(e,PLAY,FREE,f));
        e=m.entries().get(1);for(String text:List.of("","  ","/cOmMaNd")){e.text=text;eq(Activation.EMPTY,m.activate(e,PLAY,FREE,f));}
        e.text=" hello ";f.clear();eq(Activation.CHAT,m.activate(e,PLAY,FREE,f));eq(List.of("chat: hello "),f.effects);
        Entry blocked=m.entries().get(2);blocked.text="/Admin X";f.clear();ServerPolicy policy=new ServerPolicy(true,List.of("/admin"));
        for(int i=0;i<3;i++)eq(Activation.SERVER_BLOCKED,m.activate(blocked,PLAY,policy,f));
        eq(Activation.RATE_LIMITED,m.activate(blocked,PLAY,FREE,f));eq(3,f.effects.size());yes(f.effects.get(0).contains("hotkeyBlockedByServerPopup"));
        m.remove("2hotkey"); // renumber replaces all Entry identities, including the exhausted third row
        blocked=m.entries().get(2);eq(Activation.COMMAND,m.activate(blocked,PLAY,FREE,f));
        f.now+=1000;blocked.text="plain";m.notifyOnBlockedInput=false;f.clear();eq(Activation.SERVER_BLOCKED,m.activate(blocked,PLAY,policy,f));eq(List.of(),f.effects);
        f.now+=1000;boolean missing=false;try{m.activate(blocked,PLAY,FREE,null);}catch(NullPointerException expected){missing=true;}yes(missing);
        Locale previous=Locale.getDefault();try{Locale.setDefault(Locale.forLanguageTag("tr-TR"));f.now+=1000;blocked.text="INPUT";
            // Default-locale lowercase makes I dotless. A ROOT-locale implementation blocks this incorrectly.
            eq(Activation.CHAT,m.activate(blocked,PLAY,new ServerPolicy(false,List.of("i")),f));
        }finally{Locale.setDefault(previous);}
    }
    private static void bindingDispatch(){
        Fixture f=new Fixture();AutoTextHotkey m=f.module;m.enabled=true;Entry e=m.entries().get(0);e.text="/test";
        e.binding=new Binding("KEY_K",false,true,true);Keys extras=new Keys(true,true,true,true);
        eq(List.of(),m.keyEvent("KEY_X",true,extras,PLAY,FREE,f));eq(List.of(),m.keyEvent("KEY_K",true,new Keys(true,true,false,true),PLAY,FREE,f));
        eq(List.of(),m.keyEvent("KEY_K",true,extras,new Game(true,false,false,true),FREE,f));
        eq(List.of(Activation.COMMAND),m.keyEvent("KEY_K",true,extras,PLAY,FREE,f));yes(e.down());eq(f.now,e.pressedAt());
        eq(List.of(Activation.COMMAND),m.keyEvent("KEY_K",true,extras,PLAY,FREE,f)); // repeated DOWN is not suppressed
        m.keyEvent("KEY_K",false,new Keys(false,false,false,false),PLAY,FREE,f);yes(e.down());
        m.keyEvent("KEY_K",false,new Keys(false,true,true,false),PLAY,FREE,f);eq(false,e.down());
        eq(false,e.binding.exactlyMatches("KEY_K",7));yes(e.binding.exactlyMatches("KEY_K",3));
        e.binding=new Binding("KEY_MOUSE3",false,false,false);f.now+=1000;
        eq(List.of(),m.mouseEvent(-1,true,extras,PLAY,FREE,f));eq(List.of(Activation.COMMAND),m.mouseEvent(2,true,extras,PLAY,FREE,f));
    }
    private static void persistence(){
        Fixture f=new Fixture();AutoTextHotkey m=f.module;
        Map<String,Object> options=new LinkedHashMap<>();
        options.put("9hotkey",Map.of("value","/nine","9hotkey",Map.of("value","KEY_N","shift",true)));
        options.put("2hotkey",Map.of("value","two","2hotkey",Map.of("value","KEY_B","alt",true,"control",true)));
        options.put("notifyOnBlockedInput",false);
        m.load(Map.of("version",26,"enabled",true,"options",options));
        eq(3,m.entries().size());eq("two",m.entries().get(0).text);eq("/nine",m.entries().get(1).text);eq("/Command",m.entries().get(2).text);
        eq(new Binding("KEY_B",true,false,true),m.entries().get(0).binding);
        Map<String,Object> saved=m.save();eq(true,saved.get("enabled"));
        eq(Map.of("notifyOnBlockedInput",false,"1hotkey",Map.of("value","two","1hotkey",Map.of("value","KEY_B","alt",true,"control",true)),
            "2hotkey",Map.of("value","/nine","2hotkey",Map.of("value","KEY_N","shift",true))),saved.get("options"));
        m.load(saved);eq(saved,m.save());
        m.load(Map.of("version",0,"textHotKey_enabled_bl",true,"options",Map.of("7_hk_hk",Map.of("text","/old","7_hk_hk_kblc","KEY_O","7_hk_hk_kblc_shift",true))));
        eq("/old",m.entries().get(0).text);eq(new Binding("KEY_O",false,true,false),m.entries().get(0).binding);yes(m.enabled);
        m.load(Map.of("version",23,"options",Map.of("3hotkey",Map.of("text","v23","3hotkey","KEY_P","3hotkeyControl",true))));
        eq("v23",m.entries().get(0).text);eq(new Binding("KEY_P",false,false,true),m.entries().get(0).binding);
        f.clear();m.load(Map.of("version",23,"options",Map.of("50hotkey",Map.of("text","unmigrated","50hotkey","KEY_Q"))));
        eq("/Command",m.entries().get(0).text);eq(Binding.none(),m.entries().get(0).binding);yes(f.effects.contains("option-error:50hotkey"));
        m.load(Map.of());eq(Map.of(),m.save());eq(3,m.entries().size());
        boolean bad=false;try{m.load(Map.of("options",Map.of("oops_hotkey",Map.of())));}catch(NumberFormatException expected){bad=true;}yes(bad);
    }
    private static void editor(){
        Fixture f=new Fixture();AutoTextHotkey m=f.module;Entry e=m.entries().get(0);HotkeyEditor editor=new HotkeyEditor(m,e,key->key);
        HotkeyEditor.Layout g=editor.layout(10,20,300,false,true,FREE);
        eq(14.0F,g.height());eq(21.5F,g.labelY());eq(new HotkeyEditor.Rect(220,22,70,12),g.binding());eq(new HotkeyEditor.Rect(75,22,140,12),g.text());eq(null,g.remove());eq(null,g.lock());
        e.text="abc";g=editor.layout(10,20,300,false,false,new ServerPolicy(true,List.of()));
        eq(new HotkeyEditor.Rect(295,22,12,12),g.remove());eq(new HotkeyEditor.Rect(310,22,12,12),g.lock());eq(-2538942,g.bindingColor());
        editor.bindingClick(0);yes(editor.capturing());eq("?",editor.label());
        editor.key("KEY_K",new Keys(true,true,true,true));eq(new Binding("KEY_K",false,true,false),e.binding);eq("SHIFT + KEY_K",editor.label());
        editor.bindingClick(1);eq(Binding.none(),e.binding);editor.bindingClick(0);editor.key("KEY_LCONTROL",new Keys(true,false,true,false));
        editor.update(new Keys(false,false,false,false));eq(new Binding("KEY_LCONTROL",false,false,false),e.binding);eq(false,editor.capturing());yes(editor.bindingActive()); // source update omits setActive(false)
        editor.bindingClick(0);yes(editor.extraMouse(5));eq("KEY_MOUSE6",e.binding.value());editor.bindingClick(0);editor.key("KEY_ESCAPE",new Keys(true,false,false,false));eq(Binding.none(),e.binding);
        editor.beginText();yes(editor.isEditing());editor.outsideText();eq(false,editor.isEditing());eq(0.0F,editor.layout(0,0,300,true,true,FREE).height());
    }
}
