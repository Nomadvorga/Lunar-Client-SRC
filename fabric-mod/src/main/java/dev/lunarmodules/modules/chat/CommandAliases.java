package dev.lunarmodules.modules.chat;

import java.util.*;

/** ChatCommandAliasesChild including its two-pass recursion guard and case policy. */
public final class CommandAliases {
    public interface Panel { CommandAliases owner(); void expand(); }
    public interface Ui {
        void rebuildAliasOptions();
        void refreshAliasScreen();
        List<? extends Panel> visibleAliasPanels();
    }
    private final Ui ui;
    public CommandAliases(Ui ui){this.ui=Objects.requireNonNull(ui);}
    public boolean enabled;
    public static final class Alias {
        public String alias="",command="";
        public boolean active=true,caseSensitive=false,expanded;
        public String normalizedAlias(){return normalized(alias);}
        public String normalizedCommand(){return normalized(command);}
        private static String normalized(String value){
            if(value==null)value="";
            if(!value.isEmpty()&&value.charAt(0)!='/')value="/"+value;
            return value.trim();
        }
        public String displayName(String emptyLabel,String caseSensitiveLabel){
            String a=normalizedAlias(),c=normalizedCommand();
            if(a.isEmpty()&&c.isEmpty())return emptyLabel;
            return a+" -> "+c+(caseSensitive?" ("+caseSensitiveLabel+")":"");
        }
        public Map<String,Object> save(){
            Map<String,Object> m=new LinkedHashMap<>();if(!active)m.put("active",false);
            if(!Objects.equals(alias,""))m.put("alias",alias);if(!Objects.equals(command,""))m.put("command",command);
            if(caseSensitive)m.put("caseSensitive",true);return m;
        }
    }
    private final List<Alias> aliases=new ArrayList<>();
    public List<Alias> aliases(){return Collections.unmodifiableList(aliases);}
    public Alias add(){Alias a=new Alias();aliases.add(a);refresh();a.expanded=true;expandPanels();return a;}
    public void remove(Alias a){aliases.remove(a);refresh();expandPanels();}
    private void refresh(){ui.rebuildAliasOptions();ui.refreshAliasScreen();}
    private void expandPanels(){for(Panel panel:ui.visibleAliasPanels())if(panel.owner()==this)panel.expand();}
    public String outgoing(String message,boolean cancelled,boolean playerPresent){
        if(!enabled||cancelled||!playerPresent||!message.startsWith("/"))return message;
        String result=find(message);return result==null||find(result)!=null?message:result;
    }
    private String find(String message){
        for(Alias a:aliases)if(a.active){
            String from=a.normalizedAlias(),to=a.normalizedCommand();
            if(!from.isEmpty()&&!to.isEmpty()){
                String input=message;
                if(!a.caseSensitive){from=from.toLowerCase(Locale.ROOT);to=to.toLowerCase(Locale.ROOT);input=input.toLowerCase(Locale.ROOT);}
                if(input.split("\\s+")[0].equals(from))return to+message.substring(from.length());
            }
        }
        return null;
    }
    public Map<String,Object> save(){Map<String,Object> root=new LinkedHashMap<>();if(enabled)root.put("enabled",true);
        if(!aliases.isEmpty())root.put("aliases",aliases.stream().map(Alias::save).toList());return root;}
    @SuppressWarnings("unchecked") public void load(Map<String,Object> root){
        aliases.clear();enabled=(Boolean)root.getOrDefault(((Number)root.getOrDefault("version",0)).intValue()==0&&root.containsKey("CHAT_COMMAND_ALIASES_CHILD_enabled_bl")?"CHAT_COMMAND_ALIASES_CHILD_enabled_bl":"enabled",false);
        for(Object item:(List<?>)root.getOrDefault("aliases",List.of())){Map<String,Object> m=(Map<String,Object>)item;Alias a=new Alias();
            a.active=(Boolean)m.getOrDefault("active",true);a.caseSensitive=(Boolean)m.getOrDefault("caseSensitive",false);
            a.alias=(String)m.getOrDefault("alias","");a.command=(String)m.getOrDefault("command","");aliases.add(a);}
        refresh();
    }
}
